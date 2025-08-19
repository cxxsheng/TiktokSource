package org.bouncycastle.crypto;

import java.security.SecureRandom;

/* loaded from: classes41.dex */
public class KeyGenerationParameters {
    public SecureRandom random;
    public int strength;

    public KeyGenerationParameters(SecureRandom secureRandom, int i) {
        this.random = CryptoServicesRegistrar.getSecureRandom(secureRandom);
        this.strength = i;
    }

    public SecureRandom getRandom() {
        return this.random;
    }

    public int getStrength() {
        return this.strength;
    }
}
