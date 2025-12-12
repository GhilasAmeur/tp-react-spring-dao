import { Button, StyleSheet, View, Text } from "react-native";
import {useState} from 'react';

const Compteur = () => {
const [valeur, setValeur] = useState(0)

  return (
    <View style={styles.container}>
      <Text style={styles.compteur}>{valeur}</Text>
      <View style ={styles.bouttons}>
        <Button title="-" onPress={() => setValeur(valeur - 1)}/>
        <Button title="Réinitialiser" onPress={() => setValeur(0)} />
        <Button title="+" onPress={() => setValeur(valeur + 1)} />
      </View>
    </View>
  );
};

export default Compteur;

const styles = StyleSheet.create({
  container: {
    flex: 1,
    alignContent: "center",
    justifyContent: "center",
    alignItems: "center",
  },
  compteur: {
    fontSize: 50,
    marginBottom: 20,
  },
  bouttons: {
    flexDirection: "row",
    justifyContent: "space-between",
    width: 250,
  },
});
