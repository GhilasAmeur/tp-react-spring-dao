import { View, StyleSheet, Text, Button } from "react-native";
import Compteur from "../components/Compteur";

export default function HomeScreen() {
  return (
    <View style={styles.container}>
      <Compteur />
    </View>
  );
}

const styles = StyleSheet.create({
  container: {
    flex: 1,
    
  },
});
