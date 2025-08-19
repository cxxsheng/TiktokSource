package org.bouncycastle.jcajce.provider.symmetric;

import com.bytedance.memoryx.StringBuilderCache;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.asn1.pkcs.PKCSObjectIdentifiers;
import org.bouncycastle.crypto.CipherKeyGenerator;
import org.bouncycastle.crypto.engines.ChaCha7539Engine;
import org.bouncycastle.crypto.engines.ChaChaEngine;
import org.bouncycastle.crypto.modes.AEADCipher;
import org.bouncycastle.crypto.modes.ChaCha20Poly1305;
import org.bouncycastle.jcajce.provider.config.ConfigurableProvider;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseBlockCipher;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseKeyGenerator;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseStreamCipher;
import org.bouncycastle.jcajce.provider.symmetric.util.IvAlgorithmParameters;
import org.bouncycastle.jcajce.provider.util.AlgorithmProvider;

/* loaded from: classes41.dex */
public final class ChaCha {

    public static class AlgParams extends IvAlgorithmParameters {
        @Override // org.bouncycastle.jcajce.provider.symmetric.util.IvAlgorithmParameters, java.security.AlgorithmParametersSpi
        public String engineToString() {
            return "ChaCha7539 IV";
        }
    }

    public static class AlgParamsCC1305 extends IvAlgorithmParameters {
        @Override // org.bouncycastle.jcajce.provider.symmetric.util.IvAlgorithmParameters, java.security.AlgorithmParametersSpi
        public String engineToString() {
            return "ChaCha20-Poly1305 IV";
        }
    }

    public static class Base extends BaseStreamCipher {
        public Base() {
            super(new ChaChaEngine(), 8);
        }
    }

    public static class Base7539 extends BaseStreamCipher {
        public Base7539() {
            super(new ChaCha7539Engine(), 12);
        }
    }

    public static class BaseCC20P1305 extends BaseBlockCipher {
        public BaseCC20P1305() {
            super((AEADCipher) new ChaCha20Poly1305(), true, 12);
        }
    }

    public static class KeyGen extends BaseKeyGenerator {
        public KeyGen() {
            super("ChaCha", 128, new CipherKeyGenerator());
        }
    }

    public static class KeyGen7539 extends BaseKeyGenerator {
        public KeyGen7539() {
            super("ChaCha7539", 256, new CipherKeyGenerator());
        }
    }

    public static class Mappings extends AlgorithmProvider {
        public static final String PREFIX = ChaCha.class.getName();

        @Override // org.bouncycastle.jcajce.provider.util.AlgorithmProvider
        public void configure(ConfigurableProvider configurableProvider) {
            StringBuilder sb = StringBuilderCache.get();
            String str = PREFIX;
            sb.append(str);
            sb.append("$Base");
            configurableProvider.addAlgorithm("Cipher.CHACHA", StringBuilderCache.release(sb));
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(str);
            sb2.append("$KeyGen");
            configurableProvider.addAlgorithm("KeyGenerator.CHACHA", StringBuilderCache.release(sb2));
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(str);
            sb3.append("$Base7539");
            configurableProvider.addAlgorithm("Cipher.CHACHA7539", StringBuilderCache.release(sb3));
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append(str);
            sb4.append("$KeyGen7539");
            configurableProvider.addAlgorithm("KeyGenerator.CHACHA7539", StringBuilderCache.release(sb4));
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append(str);
            sb5.append("$AlgParams");
            configurableProvider.addAlgorithm("AlgorithmParameters.CHACHA7539", StringBuilderCache.release(sb5));
            configurableProvider.addAlgorithm("Alg.Alias.Cipher.CHACHA20", "CHACHA7539");
            configurableProvider.addAlgorithm("Alg.Alias.KeyGenerator.CHACHA20", "CHACHA7539");
            configurableProvider.addAlgorithm("Alg.Alias.AlgorithmParameters.CHACHA20", "CHACHA7539");
            configurableProvider.addAlgorithm("Alg.Alias.KeyGenerator.CHACHA20-POLY1305", "CHACHA7539");
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append("Alg.Alias.KeyGenerator.");
            ASN1ObjectIdentifier aSN1ObjectIdentifier = PKCSObjectIdentifiers.id_alg_AEADChaCha20Poly1305;
            sb6.append(aSN1ObjectIdentifier);
            configurableProvider.addAlgorithm(StringBuilderCache.release(sb6), "CHACHA7539");
            StringBuilder sb7 = StringBuilderCache.get();
            sb7.append(str);
            sb7.append("$BaseCC20P1305");
            configurableProvider.addAlgorithm("Cipher.CHACHA20-POLY1305", StringBuilderCache.release(sb7));
            StringBuilder sb8 = StringBuilderCache.get();
            sb8.append(str);
            sb8.append("$AlgParamsCC1305");
            configurableProvider.addAlgorithm("AlgorithmParameters.CHACHA20-POLY1305", StringBuilderCache.release(sb8));
            StringBuilder sb9 = StringBuilderCache.get();
            sb9.append("Alg.Alias.Cipher.");
            sb9.append(aSN1ObjectIdentifier);
            configurableProvider.addAlgorithm(StringBuilderCache.release(sb9), "CHACHA20-POLY1305");
            StringBuilder sb10 = StringBuilderCache.get();
            sb10.append("Alg.Alias.AlgorithmParameters.");
            sb10.append(aSN1ObjectIdentifier);
            configurableProvider.addAlgorithm(StringBuilderCache.release(sb10), "CHACHA20-POLY1305");
            StringBuilder sb11 = StringBuilderCache.get();
            sb11.append("Alg.Alias.Cipher.OID.");
            sb11.append(aSN1ObjectIdentifier);
            configurableProvider.addAlgorithm(StringBuilderCache.release(sb11), "CHACHA20-POLY1305");
            StringBuilder sb12 = StringBuilderCache.get();
            sb12.append("Alg.Alias.AlgorithmParameters.OID.");
            sb12.append(aSN1ObjectIdentifier);
            configurableProvider.addAlgorithm(StringBuilderCache.release(sb12), "CHACHA20-POLY1305");
        }
    }
}
