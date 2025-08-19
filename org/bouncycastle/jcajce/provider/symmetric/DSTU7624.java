package org.bouncycastle.jcajce.provider.symmetric;

import com.bytedance.memoryx.StringBuilderCache;
import java.security.AlgorithmParameters;
import java.security.InvalidAlgorithmParameterException;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
import java.security.spec.InvalidParameterSpecException;
import javax.crypto.spec.IvParameterSpec;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.asn1.ua.UAObjectIdentifiers;
import org.bouncycastle.crypto.BlockCipher;
import org.bouncycastle.crypto.BufferedBlockCipher;
import org.bouncycastle.crypto.CipherKeyGenerator;
import org.bouncycastle.crypto.CryptoServicesRegistrar;
import org.bouncycastle.crypto.engines.DSTU7624Engine;
import org.bouncycastle.crypto.engines.DSTU7624WrapEngine;
import org.bouncycastle.crypto.macs.KGMac;
import org.bouncycastle.crypto.modes.CBCBlockCipher;
import org.bouncycastle.crypto.modes.CFBBlockCipher;
import org.bouncycastle.crypto.modes.KCCMBlockCipher;
import org.bouncycastle.crypto.modes.KCTRBlockCipher;
import org.bouncycastle.crypto.modes.KGCMBlockCipher;
import org.bouncycastle.crypto.modes.OFBBlockCipher;
import org.bouncycastle.jcajce.provider.config.ConfigurableProvider;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseAlgorithmParameterGenerator;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseBlockCipher;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseKeyGenerator;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseMac;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseWrapCipher;
import org.bouncycastle.jcajce.provider.symmetric.util.BlockCipherProvider;
import org.bouncycastle.jcajce.provider.symmetric.util.IvAlgorithmParameters;

/* loaded from: classes41.dex */
public class DSTU7624 {

    public static class AlgParamGen extends BaseAlgorithmParameterGenerator {
        public final int ivLength;

        public AlgParamGen(int i) {
            this.ivLength = i / 8;
        }

        @Override // java.security.AlgorithmParameterGeneratorSpi
        public AlgorithmParameters engineGenerateParameters() throws InvalidParameterSpecException {
            byte[] bArr = new byte[this.ivLength];
            if (this.random == null) {
                this.random = CryptoServicesRegistrar.getSecureRandom();
            }
            this.random.nextBytes(bArr);
            try {
                AlgorithmParameters algorithmParametersCreateParametersInstance = createParametersInstance("DSTU7624");
                algorithmParametersCreateParametersInstance.init(new IvParameterSpec(bArr));
                return algorithmParametersCreateParametersInstance;
            } catch (Exception e) {
                throw new RuntimeException(e.getMessage());
            }
        }

        @Override // java.security.AlgorithmParameterGeneratorSpi
        public void engineInit(AlgorithmParameterSpec algorithmParameterSpec, SecureRandom secureRandom) throws InvalidAlgorithmParameterException {
            throw new InvalidAlgorithmParameterException("No supported AlgorithmParameterSpec for DSTU7624 parameter generation.");
        }
    }

    public static class AlgParamGen128 extends AlgParamGen {
        public AlgParamGen128() {
            super(128);
        }
    }

    public static class AlgParamGen256 extends AlgParamGen {
        public AlgParamGen256() {
            super(256);
        }
    }

    public static class AlgParamGen512 extends AlgParamGen {
        public AlgParamGen512() {
            super(512);
        }
    }

    public static class AlgParams extends IvAlgorithmParameters {
        @Override // org.bouncycastle.jcajce.provider.symmetric.util.IvAlgorithmParameters, java.security.AlgorithmParametersSpi
        public String engineToString() {
            return "DSTU7624 IV";
        }
    }

    public static class CBC128 extends BaseBlockCipher {
        public CBC128() {
            super(new CBCBlockCipher(new DSTU7624Engine(128)), 128);
        }
    }

    public static class CBC256 extends BaseBlockCipher {
        public CBC256() {
            super(new CBCBlockCipher(new DSTU7624Engine(256)), 256);
        }
    }

    public static class CBC512 extends BaseBlockCipher {
        public CBC512() {
            super(new CBCBlockCipher(new DSTU7624Engine(512)), 512);
        }
    }

    public static class CCM128 extends BaseBlockCipher {
        public CCM128() {
            super(new KCCMBlockCipher(new DSTU7624Engine(128)));
        }
    }

    public static class CCM256 extends BaseBlockCipher {
        public CCM256() {
            super(new KCCMBlockCipher(new DSTU7624Engine(256)));
        }
    }

    public static class CCM512 extends BaseBlockCipher {
        public CCM512() {
            super(new KCCMBlockCipher(new DSTU7624Engine(512)));
        }
    }

    public static class CFB128 extends BaseBlockCipher {
        public CFB128() {
            super(new BufferedBlockCipher(new CFBBlockCipher(new DSTU7624Engine(128), 128)), 128);
        }
    }

    public static class CFB256 extends BaseBlockCipher {
        public CFB256() {
            super(new BufferedBlockCipher(new CFBBlockCipher(new DSTU7624Engine(256), 256)), 256);
        }
    }

    public static class CFB512 extends BaseBlockCipher {
        public CFB512() {
            super(new BufferedBlockCipher(new CFBBlockCipher(new DSTU7624Engine(512), 512)), 512);
        }
    }

    public static class CTR128 extends BaseBlockCipher {
        public CTR128() {
            super(new BufferedBlockCipher(new KCTRBlockCipher(new DSTU7624Engine(128))), 128);
        }
    }

    public static class CTR256 extends BaseBlockCipher {
        public CTR256() {
            super(new BufferedBlockCipher(new KCTRBlockCipher(new DSTU7624Engine(256))), 256);
        }
    }

    public static class CTR512 extends BaseBlockCipher {
        public CTR512() {
            super(new BufferedBlockCipher(new KCTRBlockCipher(new DSTU7624Engine(512))), 512);
        }
    }

    public static class ECB extends BaseBlockCipher {
        public ECB() {
            super(new BlockCipherProvider() { // from class: org.bouncycastle.jcajce.provider.symmetric.DSTU7624.ECB.1
                @Override // org.bouncycastle.jcajce.provider.symmetric.util.BlockCipherProvider
                public BlockCipher get() {
                    return new DSTU7624Engine(128);
                }
            });
        }
    }

    public static class ECB128 extends BaseBlockCipher {
        public ECB128() {
            super(new DSTU7624Engine(128));
        }
    }

    public static class ECB256 extends BaseBlockCipher {
        public ECB256() {
            super(new DSTU7624Engine(256));
        }
    }

    public static class ECB512 extends BaseBlockCipher {
        public ECB512() {
            super(new DSTU7624Engine(512));
        }
    }

    public static class ECB_128 extends BaseBlockCipher {
        public ECB_128() {
            super(new DSTU7624Engine(128));
        }
    }

    public static class ECB_256 extends BaseBlockCipher {
        public ECB_256() {
            super(new DSTU7624Engine(256));
        }
    }

    public static class ECB_512 extends BaseBlockCipher {
        public ECB_512() {
            super(new DSTU7624Engine(512));
        }
    }

    public static class GCM128 extends BaseBlockCipher {
        public GCM128() {
            super(new KGCMBlockCipher(new DSTU7624Engine(128)));
        }
    }

    public static class GCM256 extends BaseBlockCipher {
        public GCM256() {
            super(new KGCMBlockCipher(new DSTU7624Engine(256)));
        }
    }

    public static class GCM512 extends BaseBlockCipher {
        public GCM512() {
            super(new KGCMBlockCipher(new DSTU7624Engine(512)));
        }
    }

    public static class GMAC extends BaseMac {
        public GMAC() {
            super(new KGMac(new KGCMBlockCipher(new DSTU7624Engine(128)), 128));
        }
    }

    public static class GMAC128 extends BaseMac {
        public GMAC128() {
            super(new KGMac(new KGCMBlockCipher(new DSTU7624Engine(128)), 128));
        }
    }

    public static class GMAC256 extends BaseMac {
        public GMAC256() {
            super(new KGMac(new KGCMBlockCipher(new DSTU7624Engine(256)), 256));
        }
    }

    public static class GMAC512 extends BaseMac {
        public GMAC512() {
            super(new KGMac(new KGCMBlockCipher(new DSTU7624Engine(512)), 512));
        }
    }

    public static class KeyGen extends BaseKeyGenerator {
        public KeyGen() {
            this(256);
        }

        public KeyGen(int i) {
            super("DSTU7624", i, new CipherKeyGenerator());
        }
    }

    public static class KeyGen128 extends KeyGen {
        public KeyGen128() {
            super(128);
        }
    }

    public static class KeyGen256 extends KeyGen {
        public KeyGen256() {
            super(256);
        }
    }

    public static class KeyGen512 extends KeyGen {
        public KeyGen512() {
            super(512);
        }
    }

    public static class Mappings extends SymmetricAlgorithmProvider {
        public static final String PREFIX = DSTU7624.class.getName();

        @Override // org.bouncycastle.jcajce.provider.util.AlgorithmProvider
        public void configure(ConfigurableProvider configurableProvider) {
            StringBuilder sb = StringBuilderCache.get();
            String str = PREFIX;
            sb.append(str);
            sb.append("$AlgParams");
            configurableProvider.addAlgorithm("AlgorithmParameters.DSTU7624", StringBuilderCache.release(sb));
            ASN1ObjectIdentifier aSN1ObjectIdentifier = UAObjectIdentifiers.dstu7624cbc_128;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(str);
            sb2.append("$AlgParams");
            configurableProvider.addAlgorithm("AlgorithmParameters", aSN1ObjectIdentifier, StringBuilderCache.release(sb2));
            ASN1ObjectIdentifier aSN1ObjectIdentifier2 = UAObjectIdentifiers.dstu7624cbc_256;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(str);
            sb3.append("$AlgParams");
            configurableProvider.addAlgorithm("AlgorithmParameters", aSN1ObjectIdentifier2, StringBuilderCache.release(sb3));
            ASN1ObjectIdentifier aSN1ObjectIdentifier3 = UAObjectIdentifiers.dstu7624cbc_512;
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append(str);
            sb4.append("$AlgParams");
            configurableProvider.addAlgorithm("AlgorithmParameters", aSN1ObjectIdentifier3, StringBuilderCache.release(sb4));
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append(str);
            sb5.append("$AlgParamGen128");
            configurableProvider.addAlgorithm("AlgorithmParameterGenerator.DSTU7624", StringBuilderCache.release(sb5));
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append(str);
            sb6.append("$AlgParamGen128");
            configurableProvider.addAlgorithm("AlgorithmParameterGenerator", aSN1ObjectIdentifier, StringBuilderCache.release(sb6));
            StringBuilder sb7 = StringBuilderCache.get();
            sb7.append(str);
            sb7.append("$AlgParamGen256");
            configurableProvider.addAlgorithm("AlgorithmParameterGenerator", aSN1ObjectIdentifier2, StringBuilderCache.release(sb7));
            StringBuilder sb8 = StringBuilderCache.get();
            sb8.append(str);
            sb8.append("$AlgParamGen512");
            configurableProvider.addAlgorithm("AlgorithmParameterGenerator", aSN1ObjectIdentifier3, StringBuilderCache.release(sb8));
            StringBuilder sb9 = StringBuilderCache.get();
            sb9.append(str);
            sb9.append("$ECB_128");
            configurableProvider.addAlgorithm("Cipher.DSTU7624", StringBuilderCache.release(sb9));
            StringBuilder sb10 = StringBuilderCache.get();
            sb10.append(str);
            sb10.append("$ECB_128");
            configurableProvider.addAlgorithm("Cipher.DSTU7624-128", StringBuilderCache.release(sb10));
            StringBuilder sb11 = StringBuilderCache.get();
            sb11.append(str);
            sb11.append("$ECB_256");
            configurableProvider.addAlgorithm("Cipher.DSTU7624-256", StringBuilderCache.release(sb11));
            StringBuilder sb12 = StringBuilderCache.get();
            sb12.append(str);
            sb12.append("$ECB_512");
            configurableProvider.addAlgorithm("Cipher.DSTU7624-512", StringBuilderCache.release(sb12));
            ASN1ObjectIdentifier aSN1ObjectIdentifier4 = UAObjectIdentifiers.dstu7624ecb_128;
            StringBuilder sb13 = StringBuilderCache.get();
            sb13.append(str);
            sb13.append("$ECB128");
            configurableProvider.addAlgorithm("Cipher", aSN1ObjectIdentifier4, StringBuilderCache.release(sb13));
            ASN1ObjectIdentifier aSN1ObjectIdentifier5 = UAObjectIdentifiers.dstu7624ecb_256;
            StringBuilder sb14 = StringBuilderCache.get();
            sb14.append(str);
            sb14.append("$ECB256");
            configurableProvider.addAlgorithm("Cipher", aSN1ObjectIdentifier5, StringBuilderCache.release(sb14));
            ASN1ObjectIdentifier aSN1ObjectIdentifier6 = UAObjectIdentifiers.dstu7624ecb_512;
            StringBuilder sb15 = StringBuilderCache.get();
            sb15.append(str);
            sb15.append("$ECB512");
            configurableProvider.addAlgorithm("Cipher", aSN1ObjectIdentifier6, StringBuilderCache.release(sb15));
            StringBuilder sb16 = StringBuilderCache.get();
            sb16.append(str);
            sb16.append("$CBC128");
            configurableProvider.addAlgorithm("Cipher", aSN1ObjectIdentifier, StringBuilderCache.release(sb16));
            StringBuilder sb17 = StringBuilderCache.get();
            sb17.append(str);
            sb17.append("$CBC256");
            configurableProvider.addAlgorithm("Cipher", aSN1ObjectIdentifier2, StringBuilderCache.release(sb17));
            StringBuilder sb18 = StringBuilderCache.get();
            sb18.append(str);
            sb18.append("$CBC512");
            configurableProvider.addAlgorithm("Cipher", aSN1ObjectIdentifier3, StringBuilderCache.release(sb18));
            ASN1ObjectIdentifier aSN1ObjectIdentifier7 = UAObjectIdentifiers.dstu7624ofb_128;
            StringBuilder sb19 = StringBuilderCache.get();
            sb19.append(str);
            sb19.append("$OFB128");
            configurableProvider.addAlgorithm("Cipher", aSN1ObjectIdentifier7, StringBuilderCache.release(sb19));
            ASN1ObjectIdentifier aSN1ObjectIdentifier8 = UAObjectIdentifiers.dstu7624ofb_256;
            StringBuilder sb20 = StringBuilderCache.get();
            sb20.append(str);
            sb20.append("$OFB256");
            configurableProvider.addAlgorithm("Cipher", aSN1ObjectIdentifier8, StringBuilderCache.release(sb20));
            ASN1ObjectIdentifier aSN1ObjectIdentifier9 = UAObjectIdentifiers.dstu7624ofb_512;
            StringBuilder sb21 = StringBuilderCache.get();
            sb21.append(str);
            sb21.append("$OFB512");
            configurableProvider.addAlgorithm("Cipher", aSN1ObjectIdentifier9, StringBuilderCache.release(sb21));
            ASN1ObjectIdentifier aSN1ObjectIdentifier10 = UAObjectIdentifiers.dstu7624cfb_128;
            StringBuilder sb22 = StringBuilderCache.get();
            sb22.append(str);
            sb22.append("$CFB128");
            configurableProvider.addAlgorithm("Cipher", aSN1ObjectIdentifier10, StringBuilderCache.release(sb22));
            ASN1ObjectIdentifier aSN1ObjectIdentifier11 = UAObjectIdentifiers.dstu7624cfb_256;
            StringBuilder sb23 = StringBuilderCache.get();
            sb23.append(str);
            sb23.append("$CFB256");
            configurableProvider.addAlgorithm("Cipher", aSN1ObjectIdentifier11, StringBuilderCache.release(sb23));
            ASN1ObjectIdentifier aSN1ObjectIdentifier12 = UAObjectIdentifiers.dstu7624cfb_512;
            StringBuilder sb24 = StringBuilderCache.get();
            sb24.append(str);
            sb24.append("$CFB512");
            configurableProvider.addAlgorithm("Cipher", aSN1ObjectIdentifier12, StringBuilderCache.release(sb24));
            ASN1ObjectIdentifier aSN1ObjectIdentifier13 = UAObjectIdentifiers.dstu7624ctr_128;
            StringBuilder sb25 = StringBuilderCache.get();
            sb25.append(str);
            sb25.append("$CTR128");
            configurableProvider.addAlgorithm("Cipher", aSN1ObjectIdentifier13, StringBuilderCache.release(sb25));
            ASN1ObjectIdentifier aSN1ObjectIdentifier14 = UAObjectIdentifiers.dstu7624ctr_256;
            StringBuilder sb26 = StringBuilderCache.get();
            sb26.append(str);
            sb26.append("$CTR256");
            configurableProvider.addAlgorithm("Cipher", aSN1ObjectIdentifier14, StringBuilderCache.release(sb26));
            ASN1ObjectIdentifier aSN1ObjectIdentifier15 = UAObjectIdentifiers.dstu7624ctr_512;
            StringBuilder sb27 = StringBuilderCache.get();
            sb27.append(str);
            sb27.append("$CTR512");
            configurableProvider.addAlgorithm("Cipher", aSN1ObjectIdentifier15, StringBuilderCache.release(sb27));
            ASN1ObjectIdentifier aSN1ObjectIdentifier16 = UAObjectIdentifiers.dstu7624ccm_128;
            StringBuilder sb28 = StringBuilderCache.get();
            sb28.append(str);
            sb28.append("$CCM128");
            configurableProvider.addAlgorithm("Cipher", aSN1ObjectIdentifier16, StringBuilderCache.release(sb28));
            ASN1ObjectIdentifier aSN1ObjectIdentifier17 = UAObjectIdentifiers.dstu7624ccm_256;
            StringBuilder sb29 = StringBuilderCache.get();
            sb29.append(str);
            sb29.append("$CCM256");
            configurableProvider.addAlgorithm("Cipher", aSN1ObjectIdentifier17, StringBuilderCache.release(sb29));
            ASN1ObjectIdentifier aSN1ObjectIdentifier18 = UAObjectIdentifiers.dstu7624ccm_512;
            StringBuilder sb30 = StringBuilderCache.get();
            sb30.append(str);
            sb30.append("$CCM512");
            configurableProvider.addAlgorithm("Cipher", aSN1ObjectIdentifier18, StringBuilderCache.release(sb30));
            StringBuilder sb31 = StringBuilderCache.get();
            sb31.append(str);
            sb31.append("$Wrap");
            configurableProvider.addAlgorithm("Cipher.DSTU7624KW", StringBuilderCache.release(sb31));
            configurableProvider.addAlgorithm("Alg.Alias.Cipher.DSTU7624WRAP", "DSTU7624KW");
            StringBuilder sb32 = StringBuilderCache.get();
            sb32.append(str);
            sb32.append("$Wrap128");
            configurableProvider.addAlgorithm("Cipher.DSTU7624-128KW", StringBuilderCache.release(sb32));
            StringBuilder sb33 = StringBuilderCache.get();
            sb33.append("Alg.Alias.Cipher.");
            ASN1ObjectIdentifier aSN1ObjectIdentifier19 = UAObjectIdentifiers.dstu7624kw_128;
            sb33.append(aSN1ObjectIdentifier19.getId());
            configurableProvider.addAlgorithm(StringBuilderCache.release(sb33), "DSTU7624-128KW");
            configurableProvider.addAlgorithm("Alg.Alias.Cipher.DSTU7624-128WRAP", "DSTU7624-128KW");
            StringBuilder sb34 = StringBuilderCache.get();
            sb34.append(str);
            sb34.append("$Wrap256");
            configurableProvider.addAlgorithm("Cipher.DSTU7624-256KW", StringBuilderCache.release(sb34));
            StringBuilder sb35 = StringBuilderCache.get();
            sb35.append("Alg.Alias.Cipher.");
            ASN1ObjectIdentifier aSN1ObjectIdentifier20 = UAObjectIdentifiers.dstu7624kw_256;
            sb35.append(aSN1ObjectIdentifier20.getId());
            configurableProvider.addAlgorithm(StringBuilderCache.release(sb35), "DSTU7624-256KW");
            configurableProvider.addAlgorithm("Alg.Alias.Cipher.DSTU7624-256WRAP", "DSTU7624-256KW");
            StringBuilder sb36 = StringBuilderCache.get();
            sb36.append(str);
            sb36.append("$Wrap512");
            configurableProvider.addAlgorithm("Cipher.DSTU7624-512KW", StringBuilderCache.release(sb36));
            StringBuilder sb37 = StringBuilderCache.get();
            sb37.append("Alg.Alias.Cipher.");
            ASN1ObjectIdentifier aSN1ObjectIdentifier21 = UAObjectIdentifiers.dstu7624kw_512;
            sb37.append(aSN1ObjectIdentifier21.getId());
            configurableProvider.addAlgorithm(StringBuilderCache.release(sb37), "DSTU7624-512KW");
            configurableProvider.addAlgorithm("Alg.Alias.Cipher.DSTU7624-512WRAP", "DSTU7624-512KW");
            StringBuilder sb38 = StringBuilderCache.get();
            sb38.append(str);
            sb38.append("$GMAC");
            configurableProvider.addAlgorithm("Mac.DSTU7624GMAC", StringBuilderCache.release(sb38));
            StringBuilder sb39 = StringBuilderCache.get();
            sb39.append(str);
            sb39.append("$GMAC128");
            configurableProvider.addAlgorithm("Mac.DSTU7624-128GMAC", StringBuilderCache.release(sb39));
            StringBuilder sb40 = StringBuilderCache.get();
            sb40.append("Alg.Alias.Mac.");
            ASN1ObjectIdentifier aSN1ObjectIdentifier22 = UAObjectIdentifiers.dstu7624gmac_128;
            sb40.append(aSN1ObjectIdentifier22.getId());
            configurableProvider.addAlgorithm(StringBuilderCache.release(sb40), "DSTU7624-128GMAC");
            StringBuilder sb41 = StringBuilderCache.get();
            sb41.append(str);
            sb41.append("$GMAC256");
            configurableProvider.addAlgorithm("Mac.DSTU7624-256GMAC", StringBuilderCache.release(sb41));
            StringBuilder sb42 = StringBuilderCache.get();
            sb42.append("Alg.Alias.Mac.");
            ASN1ObjectIdentifier aSN1ObjectIdentifier23 = UAObjectIdentifiers.dstu7624gmac_256;
            sb42.append(aSN1ObjectIdentifier23.getId());
            configurableProvider.addAlgorithm(StringBuilderCache.release(sb42), "DSTU7624-256GMAC");
            StringBuilder sb43 = StringBuilderCache.get();
            sb43.append(str);
            sb43.append("$GMAC512");
            configurableProvider.addAlgorithm("Mac.DSTU7624-512GMAC", StringBuilderCache.release(sb43));
            StringBuilder sb44 = StringBuilderCache.get();
            sb44.append("Alg.Alias.Mac.");
            ASN1ObjectIdentifier aSN1ObjectIdentifier24 = UAObjectIdentifiers.dstu7624gmac_512;
            sb44.append(aSN1ObjectIdentifier24.getId());
            configurableProvider.addAlgorithm(StringBuilderCache.release(sb44), "DSTU7624-512GMAC");
            StringBuilder sb45 = StringBuilderCache.get();
            sb45.append(str);
            sb45.append("$KeyGen");
            configurableProvider.addAlgorithm("KeyGenerator.DSTU7624", StringBuilderCache.release(sb45));
            StringBuilder sb46 = StringBuilderCache.get();
            sb46.append(str);
            sb46.append("$KeyGen128");
            configurableProvider.addAlgorithm("KeyGenerator", aSN1ObjectIdentifier19, StringBuilderCache.release(sb46));
            StringBuilder sb47 = StringBuilderCache.get();
            sb47.append(str);
            sb47.append("$KeyGen256");
            configurableProvider.addAlgorithm("KeyGenerator", aSN1ObjectIdentifier20, StringBuilderCache.release(sb47));
            StringBuilder sb48 = StringBuilderCache.get();
            sb48.append(str);
            sb48.append("$KeyGen512");
            configurableProvider.addAlgorithm("KeyGenerator", aSN1ObjectIdentifier21, StringBuilderCache.release(sb48));
            StringBuilder sb49 = StringBuilderCache.get();
            sb49.append(str);
            sb49.append("$KeyGen128");
            configurableProvider.addAlgorithm("KeyGenerator", aSN1ObjectIdentifier4, StringBuilderCache.release(sb49));
            StringBuilder sb50 = StringBuilderCache.get();
            sb50.append(str);
            sb50.append("$KeyGen256");
            configurableProvider.addAlgorithm("KeyGenerator", aSN1ObjectIdentifier5, StringBuilderCache.release(sb50));
            StringBuilder sb51 = StringBuilderCache.get();
            sb51.append(str);
            sb51.append("$KeyGen512");
            configurableProvider.addAlgorithm("KeyGenerator", aSN1ObjectIdentifier6, StringBuilderCache.release(sb51));
            StringBuilder sb52 = StringBuilderCache.get();
            sb52.append(str);
            sb52.append("$KeyGen128");
            configurableProvider.addAlgorithm("KeyGenerator", aSN1ObjectIdentifier, StringBuilderCache.release(sb52));
            StringBuilder sb53 = StringBuilderCache.get();
            sb53.append(str);
            sb53.append("$KeyGen256");
            configurableProvider.addAlgorithm("KeyGenerator", aSN1ObjectIdentifier2, StringBuilderCache.release(sb53));
            StringBuilder sb54 = StringBuilderCache.get();
            sb54.append(str);
            sb54.append("$KeyGen512");
            configurableProvider.addAlgorithm("KeyGenerator", aSN1ObjectIdentifier3, StringBuilderCache.release(sb54));
            StringBuilder sb55 = StringBuilderCache.get();
            sb55.append(str);
            sb55.append("$KeyGen128");
            configurableProvider.addAlgorithm("KeyGenerator", aSN1ObjectIdentifier7, StringBuilderCache.release(sb55));
            StringBuilder sb56 = StringBuilderCache.get();
            sb56.append(str);
            sb56.append("$KeyGen256");
            configurableProvider.addAlgorithm("KeyGenerator", aSN1ObjectIdentifier8, StringBuilderCache.release(sb56));
            StringBuilder sb57 = StringBuilderCache.get();
            sb57.append(str);
            sb57.append("$KeyGen512");
            configurableProvider.addAlgorithm("KeyGenerator", aSN1ObjectIdentifier9, StringBuilderCache.release(sb57));
            StringBuilder sb58 = StringBuilderCache.get();
            sb58.append(str);
            sb58.append("$KeyGen128");
            configurableProvider.addAlgorithm("KeyGenerator", aSN1ObjectIdentifier10, StringBuilderCache.release(sb58));
            StringBuilder sb59 = StringBuilderCache.get();
            sb59.append(str);
            sb59.append("$KeyGen256");
            configurableProvider.addAlgorithm("KeyGenerator", aSN1ObjectIdentifier11, StringBuilderCache.release(sb59));
            StringBuilder sb60 = StringBuilderCache.get();
            sb60.append(str);
            sb60.append("$KeyGen512");
            configurableProvider.addAlgorithm("KeyGenerator", aSN1ObjectIdentifier12, StringBuilderCache.release(sb60));
            StringBuilder sb61 = StringBuilderCache.get();
            sb61.append(str);
            sb61.append("$KeyGen128");
            configurableProvider.addAlgorithm("KeyGenerator", aSN1ObjectIdentifier13, StringBuilderCache.release(sb61));
            StringBuilder sb62 = StringBuilderCache.get();
            sb62.append(str);
            sb62.append("$KeyGen256");
            configurableProvider.addAlgorithm("KeyGenerator", aSN1ObjectIdentifier14, StringBuilderCache.release(sb62));
            StringBuilder sb63 = StringBuilderCache.get();
            sb63.append(str);
            sb63.append("$KeyGen512");
            configurableProvider.addAlgorithm("KeyGenerator", aSN1ObjectIdentifier15, StringBuilderCache.release(sb63));
            StringBuilder sb64 = StringBuilderCache.get();
            sb64.append(str);
            sb64.append("$KeyGen128");
            configurableProvider.addAlgorithm("KeyGenerator", aSN1ObjectIdentifier16, StringBuilderCache.release(sb64));
            StringBuilder sb65 = StringBuilderCache.get();
            sb65.append(str);
            sb65.append("$KeyGen256");
            configurableProvider.addAlgorithm("KeyGenerator", aSN1ObjectIdentifier17, StringBuilderCache.release(sb65));
            StringBuilder sb66 = StringBuilderCache.get();
            sb66.append(str);
            sb66.append("$KeyGen512");
            configurableProvider.addAlgorithm("KeyGenerator", aSN1ObjectIdentifier18, StringBuilderCache.release(sb66));
            StringBuilder sb67 = StringBuilderCache.get();
            sb67.append(str);
            sb67.append("$KeyGen128");
            configurableProvider.addAlgorithm("KeyGenerator", aSN1ObjectIdentifier22, StringBuilderCache.release(sb67));
            StringBuilder sb68 = StringBuilderCache.get();
            sb68.append(str);
            sb68.append("$KeyGen256");
            configurableProvider.addAlgorithm("KeyGenerator", aSN1ObjectIdentifier23, StringBuilderCache.release(sb68));
            StringBuilder sb69 = StringBuilderCache.get();
            sb69.append(str);
            sb69.append("$KeyGen512");
            configurableProvider.addAlgorithm("KeyGenerator", aSN1ObjectIdentifier24, StringBuilderCache.release(sb69));
        }
    }

    public static class OFB128 extends BaseBlockCipher {
        public OFB128() {
            super(new BufferedBlockCipher(new OFBBlockCipher(new DSTU7624Engine(128), 128)), 128);
        }
    }

    public static class OFB256 extends BaseBlockCipher {
        public OFB256() {
            super(new BufferedBlockCipher(new OFBBlockCipher(new DSTU7624Engine(256), 256)), 256);
        }
    }

    public static class OFB512 extends BaseBlockCipher {
        public OFB512() {
            super(new BufferedBlockCipher(new OFBBlockCipher(new DSTU7624Engine(512), 512)), 512);
        }
    }

    public static class Wrap extends BaseWrapCipher {
        public Wrap() {
            super(new DSTU7624WrapEngine(128));
        }
    }

    public static class Wrap128 extends BaseWrapCipher {
        public Wrap128() {
            super(new DSTU7624WrapEngine(128));
        }
    }

    public static class Wrap256 extends BaseWrapCipher {
        public Wrap256() {
            super(new DSTU7624WrapEngine(256));
        }
    }

    public static class Wrap512 extends BaseWrapCipher {
        public Wrap512() {
            super(new DSTU7624WrapEngine(512));
        }
    }
}
