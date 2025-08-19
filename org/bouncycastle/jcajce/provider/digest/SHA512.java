package org.bouncycastle.jcajce.provider.digest;

import com.bytedance.memoryx.StringBuilderCache;
import org.bouncycastle.asn1.nist.NISTObjectIdentifiers;
import org.bouncycastle.asn1.pkcs.PKCSObjectIdentifiers;
import org.bouncycastle.crypto.CipherKeyGenerator;
import org.bouncycastle.crypto.digests.SHA512Digest;
import org.bouncycastle.crypto.digests.SHA512tDigest;
import org.bouncycastle.crypto.macs.HMac;
import org.bouncycastle.crypto.macs.OldHMac;
import org.bouncycastle.jcajce.provider.config.ConfigurableProvider;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseKeyGenerator;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseMac;

/* loaded from: classes41.dex */
public class SHA512 {

    public static class Digest extends BCMessageDigest implements Cloneable {
        public Digest() {
            super(new SHA512Digest());
        }

        @Override // java.security.MessageDigest, java.security.MessageDigestSpi
        public Object clone() {
            BCMessageDigest bCMessageDigest = (BCMessageDigest) super.clone();
            bCMessageDigest.digest = new SHA512Digest((SHA512Digest) this.digest);
            return bCMessageDigest;
        }
    }

    public static class DigestT extends BCMessageDigest implements Cloneable {
        public DigestT(int i) {
            super(new SHA512tDigest(i));
        }

        @Override // java.security.MessageDigest, java.security.MessageDigestSpi
        public Object clone() {
            BCMessageDigest bCMessageDigest = (BCMessageDigest) super.clone();
            bCMessageDigest.digest = new SHA512tDigest((SHA512tDigest) this.digest);
            return bCMessageDigest;
        }
    }

    public static class DigestT224 extends DigestT {
        public DigestT224() {
            super(224);
        }
    }

    public static class DigestT256 extends DigestT {
        public DigestT256() {
            super(256);
        }
    }

    public static class HashMac extends BaseMac {
        public HashMac() {
            super(new HMac(new SHA512Digest()));
        }
    }

    public static class HashMacT224 extends BaseMac {
        public HashMacT224() {
            super(new HMac(new SHA512tDigest(224)));
        }
    }

    public static class HashMacT256 extends BaseMac {
        public HashMacT256() {
            super(new HMac(new SHA512tDigest(256)));
        }
    }

    public static class KeyGenerator extends BaseKeyGenerator {
        public KeyGenerator() {
            super("HMACSHA512", 512, new CipherKeyGenerator());
        }
    }

    public static class KeyGeneratorT224 extends BaseKeyGenerator {
        public KeyGeneratorT224() {
            super("HMACSHA512/224", 224, new CipherKeyGenerator());
        }
    }

    public static class KeyGeneratorT256 extends BaseKeyGenerator {
        public KeyGeneratorT256() {
            super("HMACSHA512/256", 256, new CipherKeyGenerator());
        }
    }

    public static class Mappings extends DigestAlgorithmProvider {
        public static final String PREFIX = SHA512.class.getName();

        @Override // org.bouncycastle.jcajce.provider.util.AlgorithmProvider
        public void configure(ConfigurableProvider configurableProvider) {
            StringBuilder sb = StringBuilderCache.get();
            String str = PREFIX;
            sb.append(str);
            sb.append("$Digest");
            configurableProvider.addAlgorithm("MessageDigest.SHA-512", StringBuilderCache.release(sb));
            configurableProvider.addAlgorithm("Alg.Alias.MessageDigest.SHA512", "SHA-512");
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("Alg.Alias.MessageDigest.");
            sb2.append(NISTObjectIdentifiers.id_sha512);
            configurableProvider.addAlgorithm(StringBuilderCache.release(sb2), "SHA-512");
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(str);
            sb3.append("$DigestT224");
            configurableProvider.addAlgorithm("MessageDigest.SHA-512/224", StringBuilderCache.release(sb3));
            configurableProvider.addAlgorithm("Alg.Alias.MessageDigest.SHA512/224", "SHA-512/224");
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("Alg.Alias.MessageDigest.");
            sb4.append(NISTObjectIdentifiers.id_sha512_224);
            configurableProvider.addAlgorithm(StringBuilderCache.release(sb4), "SHA-512/224");
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append(str);
            sb5.append("$DigestT256");
            configurableProvider.addAlgorithm("MessageDigest.SHA-512/256", StringBuilderCache.release(sb5));
            configurableProvider.addAlgorithm("Alg.Alias.MessageDigest.SHA512256", "SHA-512/256");
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append("Alg.Alias.MessageDigest.");
            sb6.append(NISTObjectIdentifiers.id_sha512_256);
            configurableProvider.addAlgorithm(StringBuilderCache.release(sb6), "SHA-512/256");
            StringBuilder sb7 = StringBuilderCache.get();
            sb7.append(str);
            sb7.append("$OldSHA512");
            configurableProvider.addAlgorithm("Mac.OLDHMACSHA512", StringBuilderCache.release(sb7));
            StringBuilder sb8 = StringBuilderCache.get();
            sb8.append(str);
            sb8.append("$HashMac");
            configurableProvider.addAlgorithm("Mac.PBEWITHHMACSHA512", StringBuilderCache.release(sb8));
            StringBuilder sb9 = StringBuilderCache.get();
            sb9.append(str);
            sb9.append("$HashMac");
            String strRelease = StringBuilderCache.release(sb9);
            StringBuilder sb10 = StringBuilderCache.get();
            sb10.append(str);
            sb10.append("$KeyGenerator");
            addHMACAlgorithm(configurableProvider, "SHA512", strRelease, StringBuilderCache.release(sb10));
            addHMACAlias(configurableProvider, "SHA512", PKCSObjectIdentifiers.id_hmacWithSHA512);
            StringBuilder sb11 = StringBuilderCache.get();
            sb11.append(str);
            sb11.append("$HashMacT224");
            String strRelease2 = StringBuilderCache.release(sb11);
            StringBuilder sb12 = StringBuilderCache.get();
            sb12.append(str);
            sb12.append("$KeyGeneratorT224");
            addHMACAlgorithm(configurableProvider, "SHA512/224", strRelease2, StringBuilderCache.release(sb12));
            StringBuilder sb13 = StringBuilderCache.get();
            sb13.append(str);
            sb13.append("$HashMacT256");
            String strRelease3 = StringBuilderCache.release(sb13);
            StringBuilder sb14 = StringBuilderCache.get();
            sb14.append(str);
            sb14.append("$KeyGeneratorT256");
            addHMACAlgorithm(configurableProvider, "SHA512/256", strRelease3, StringBuilderCache.release(sb14));
        }
    }

    public static class OldSHA512 extends BaseMac {
        public OldSHA512() {
            super(new OldHMac(new SHA512Digest()));
        }
    }
}
