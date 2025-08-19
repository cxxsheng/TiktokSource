package org.bouncycastle.jcajce.provider.digest;

import com.bytedance.memoryx.StringBuilderCache;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.asn1.cryptopro.CryptoProObjectIdentifiers;
import org.bouncycastle.asn1.rosstandart.RosstandartObjectIdentifiers;
import org.bouncycastle.crypto.CipherKeyGenerator;
import org.bouncycastle.crypto.digests.GOST3411Digest;
import org.bouncycastle.crypto.digests.GOST3411_2012_256Digest;
import org.bouncycastle.crypto.digests.GOST3411_2012_512Digest;
import org.bouncycastle.crypto.macs.HMac;
import org.bouncycastle.jcajce.provider.config.ConfigurableProvider;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseKeyGenerator;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseMac;
import org.bouncycastle.jcajce.provider.symmetric.util.PBESecretKeyFactory;

/* loaded from: classes41.dex */
public class GOST3411 {

    public static class Digest extends BCMessageDigest implements Cloneable {
        public Digest() {
            super(new GOST3411Digest());
        }

        @Override // java.security.MessageDigest, java.security.MessageDigestSpi
        public Object clone() {
            BCMessageDigest bCMessageDigest = (BCMessageDigest) super.clone();
            bCMessageDigest.digest = new GOST3411Digest((GOST3411Digest) this.digest);
            return bCMessageDigest;
        }
    }

    public static class Digest2012_256 extends BCMessageDigest implements Cloneable {
        public Digest2012_256() {
            super(new GOST3411_2012_256Digest());
        }

        @Override // java.security.MessageDigest, java.security.MessageDigestSpi
        public Object clone() {
            BCMessageDigest bCMessageDigest = (BCMessageDigest) super.clone();
            bCMessageDigest.digest = new GOST3411_2012_256Digest((GOST3411_2012_256Digest) this.digest);
            return bCMessageDigest;
        }
    }

    public static class Digest2012_512 extends BCMessageDigest implements Cloneable {
        public Digest2012_512() {
            super(new GOST3411_2012_512Digest());
        }

        @Override // java.security.MessageDigest, java.security.MessageDigestSpi
        public Object clone() {
            BCMessageDigest bCMessageDigest = (BCMessageDigest) super.clone();
            bCMessageDigest.digest = new GOST3411_2012_512Digest((GOST3411_2012_512Digest) this.digest);
            return bCMessageDigest;
        }
    }

    public static class HashMac extends BaseMac {
        public HashMac() {
            super(new HMac(new GOST3411Digest()));
        }
    }

    public static class HashMac2012_256 extends BaseMac {
        public HashMac2012_256() {
            super(new HMac(new GOST3411_2012_256Digest()));
        }
    }

    public static class HashMac2012_512 extends BaseMac {
        public HashMac2012_512() {
            super(new HMac(new GOST3411_2012_512Digest()));
        }
    }

    public static class KeyGenerator extends BaseKeyGenerator {
        public KeyGenerator() {
            super("HMACGOST3411", 256, new CipherKeyGenerator());
        }
    }

    public static class KeyGenerator2012_256 extends BaseKeyGenerator {
        public KeyGenerator2012_256() {
            super("HMACGOST3411", 256, new CipherKeyGenerator());
        }
    }

    public static class KeyGenerator2012_512 extends BaseKeyGenerator {
        public KeyGenerator2012_512() {
            super("HMACGOST3411", 512, new CipherKeyGenerator());
        }
    }

    public static class Mappings extends DigestAlgorithmProvider {
        public static final String PREFIX = GOST3411.class.getName();

        @Override // org.bouncycastle.jcajce.provider.util.AlgorithmProvider
        public void configure(ConfigurableProvider configurableProvider) {
            StringBuilder sb = StringBuilderCache.get();
            String str = PREFIX;
            sb.append(str);
            sb.append("$Digest");
            configurableProvider.addAlgorithm("MessageDigest.GOST3411", StringBuilderCache.release(sb));
            configurableProvider.addAlgorithm("Alg.Alias.MessageDigest.GOST", "GOST3411");
            configurableProvider.addAlgorithm("Alg.Alias.MessageDigest.GOST-3411", "GOST3411");
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("Alg.Alias.MessageDigest.");
            ASN1ObjectIdentifier aSN1ObjectIdentifier = CryptoProObjectIdentifiers.gostR3411;
            sb2.append(aSN1ObjectIdentifier);
            configurableProvider.addAlgorithm(StringBuilderCache.release(sb2), "GOST3411");
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(str);
            sb3.append("$HashMac");
            String strRelease = StringBuilderCache.release(sb3);
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append(str);
            sb4.append("$KeyGenerator");
            addHMACAlgorithm(configurableProvider, "GOST3411", strRelease, StringBuilderCache.release(sb4));
            addHMACAlias(configurableProvider, "GOST3411", aSN1ObjectIdentifier);
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append(str);
            sb5.append("$Digest2012_256");
            configurableProvider.addAlgorithm("MessageDigest.GOST3411-2012-256", StringBuilderCache.release(sb5));
            configurableProvider.addAlgorithm("Alg.Alias.MessageDigest.GOST-2012-256", "GOST3411-2012-256");
            configurableProvider.addAlgorithm("Alg.Alias.MessageDigest.GOST-3411-2012-256", "GOST3411-2012-256");
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append("Alg.Alias.MessageDigest.");
            sb6.append(RosstandartObjectIdentifiers.id_tc26_gost_3411_12_256);
            configurableProvider.addAlgorithm(StringBuilderCache.release(sb6), "GOST3411-2012-256");
            StringBuilder sb7 = StringBuilderCache.get();
            sb7.append(str);
            sb7.append("$HashMac2012_256");
            String strRelease2 = StringBuilderCache.release(sb7);
            StringBuilder sb8 = StringBuilderCache.get();
            sb8.append(str);
            sb8.append("$KeyGenerator2012_256");
            addHMACAlgorithm(configurableProvider, "GOST3411-2012-256", strRelease2, StringBuilderCache.release(sb8));
            addHMACAlias(configurableProvider, "GOST3411-2012-256", RosstandartObjectIdentifiers.id_tc26_hmac_gost_3411_12_256);
            StringBuilder sb9 = StringBuilderCache.get();
            sb9.append(str);
            sb9.append("$Digest2012_512");
            configurableProvider.addAlgorithm("MessageDigest.GOST3411-2012-512", StringBuilderCache.release(sb9));
            configurableProvider.addAlgorithm("Alg.Alias.MessageDigest.GOST-2012-512", "GOST3411-2012-512");
            configurableProvider.addAlgorithm("Alg.Alias.MessageDigest.GOST-3411-2012-512", "GOST3411-2012-512");
            StringBuilder sb10 = StringBuilderCache.get();
            sb10.append("Alg.Alias.MessageDigest.");
            sb10.append(RosstandartObjectIdentifiers.id_tc26_gost_3411_12_512);
            configurableProvider.addAlgorithm(StringBuilderCache.release(sb10), "GOST3411-2012-512");
            StringBuilder sb11 = StringBuilderCache.get();
            sb11.append(str);
            sb11.append("$HashMac2012_512");
            String strRelease3 = StringBuilderCache.release(sb11);
            StringBuilder sb12 = StringBuilderCache.get();
            sb12.append(str);
            sb12.append("$KeyGenerator2012_512");
            addHMACAlgorithm(configurableProvider, "GOST3411-2012-512", strRelease3, StringBuilderCache.release(sb12));
            addHMACAlias(configurableProvider, "GOST3411-2012-512", RosstandartObjectIdentifiers.id_tc26_hmac_gost_3411_12_512);
            StringBuilder sb13 = StringBuilderCache.get();
            sb13.append(str);
            sb13.append("$PBEWithMacKeyFactory");
            configurableProvider.addAlgorithm("SecretKeyFactory.PBEWITHHMACGOST3411", StringBuilderCache.release(sb13));
            StringBuilder sb14 = StringBuilderCache.get();
            sb14.append("Alg.Alias.SecretKeyFactory.");
            sb14.append(aSN1ObjectIdentifier);
            configurableProvider.addAlgorithm(StringBuilderCache.release(sb14), "PBEWITHHMACGOST3411");
        }
    }

    public static class PBEWithMacKeyFactory extends PBESecretKeyFactory {
        public PBEWithMacKeyFactory() {
            super("PBEwithHmacGOST3411", null, false, 2, 6, 256, 0);
        }
    }
}
