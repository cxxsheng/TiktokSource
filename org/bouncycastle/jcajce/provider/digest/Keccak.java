package org.bouncycastle.jcajce.provider.digest;

import com.bytedance.memoryx.StringBuilderCache;
import org.bouncycastle.crypto.CipherKeyGenerator;
import org.bouncycastle.crypto.digests.KeccakDigest;
import org.bouncycastle.crypto.macs.HMac;
import org.bouncycastle.jcajce.provider.config.ConfigurableProvider;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseKeyGenerator;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseMac;

/* loaded from: classes41.dex */
public class Keccak {

    public static class Digest224 extends DigestKeccak {
        public Digest224() {
            super(224);
        }
    }

    public static class Digest256 extends DigestKeccak {
        public Digest256() {
            super(256);
        }
    }

    public static class Digest288 extends DigestKeccak {
        public Digest288() {
            super(288);
        }
    }

    public static class Digest384 extends DigestKeccak {
        public Digest384() {
            super(384);
        }
    }

    public static class Digest512 extends DigestKeccak {
        public Digest512() {
            super(512);
        }
    }

    public static class DigestKeccak extends BCMessageDigest implements Cloneable {
        public DigestKeccak(int i) {
            super(new KeccakDigest(i));
        }

        @Override // java.security.MessageDigest, java.security.MessageDigestSpi
        public Object clone() {
            BCMessageDigest bCMessageDigest = (BCMessageDigest) super.clone();
            bCMessageDigest.digest = new KeccakDigest((KeccakDigest) this.digest);
            return bCMessageDigest;
        }
    }

    public static class HashMac224 extends BaseMac {
        public HashMac224() {
            super(new HMac(new KeccakDigest(224)));
        }
    }

    public static class HashMac256 extends BaseMac {
        public HashMac256() {
            super(new HMac(new KeccakDigest(256)));
        }
    }

    public static class HashMac288 extends BaseMac {
        public HashMac288() {
            super(new HMac(new KeccakDigest(288)));
        }
    }

    public static class HashMac384 extends BaseMac {
        public HashMac384() {
            super(new HMac(new KeccakDigest(384)));
        }
    }

    public static class HashMac512 extends BaseMac {
        public HashMac512() {
            super(new HMac(new KeccakDigest(512)));
        }
    }

    public static class KeyGenerator224 extends BaseKeyGenerator {
        public KeyGenerator224() {
            super("HMACKECCAK224", 224, new CipherKeyGenerator());
        }
    }

    public static class KeyGenerator256 extends BaseKeyGenerator {
        public KeyGenerator256() {
            super("HMACKECCAK256", 256, new CipherKeyGenerator());
        }
    }

    public static class KeyGenerator288 extends BaseKeyGenerator {
        public KeyGenerator288() {
            super("HMACKECCAK288", 288, new CipherKeyGenerator());
        }
    }

    public static class KeyGenerator384 extends BaseKeyGenerator {
        public KeyGenerator384() {
            super("HMACKECCAK384", 384, new CipherKeyGenerator());
        }
    }

    public static class KeyGenerator512 extends BaseKeyGenerator {
        public KeyGenerator512() {
            super("HMACKECCAK512", 512, new CipherKeyGenerator());
        }
    }

    public static class Mappings extends DigestAlgorithmProvider {
        public static final String PREFIX = Keccak.class.getName();

        @Override // org.bouncycastle.jcajce.provider.util.AlgorithmProvider
        public void configure(ConfigurableProvider configurableProvider) {
            StringBuilder sb = StringBuilderCache.get();
            String str = PREFIX;
            sb.append(str);
            sb.append("$Digest224");
            configurableProvider.addAlgorithm("MessageDigest.KECCAK-224", StringBuilderCache.release(sb));
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(str);
            sb2.append("$Digest288");
            configurableProvider.addAlgorithm("MessageDigest.KECCAK-288", StringBuilderCache.release(sb2));
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(str);
            sb3.append("$Digest256");
            configurableProvider.addAlgorithm("MessageDigest.KECCAK-256", StringBuilderCache.release(sb3));
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append(str);
            sb4.append("$Digest384");
            configurableProvider.addAlgorithm("MessageDigest.KECCAK-384", StringBuilderCache.release(sb4));
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append(str);
            sb5.append("$Digest512");
            configurableProvider.addAlgorithm("MessageDigest.KECCAK-512", StringBuilderCache.release(sb5));
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append(str);
            sb6.append("$HashMac224");
            String strRelease = StringBuilderCache.release(sb6);
            StringBuilder sb7 = StringBuilderCache.get();
            sb7.append(str);
            sb7.append("$KeyGenerator224");
            addHMACAlgorithm(configurableProvider, "KECCAK224", strRelease, StringBuilderCache.release(sb7));
            StringBuilder sb8 = StringBuilderCache.get();
            sb8.append(str);
            sb8.append("$HashMac256");
            String strRelease2 = StringBuilderCache.release(sb8);
            StringBuilder sb9 = StringBuilderCache.get();
            sb9.append(str);
            sb9.append("$KeyGenerator256");
            addHMACAlgorithm(configurableProvider, "KECCAK256", strRelease2, StringBuilderCache.release(sb9));
            StringBuilder sb10 = StringBuilderCache.get();
            sb10.append(str);
            sb10.append("$HashMac288");
            String strRelease3 = StringBuilderCache.release(sb10);
            StringBuilder sb11 = StringBuilderCache.get();
            sb11.append(str);
            sb11.append("$KeyGenerator288");
            addHMACAlgorithm(configurableProvider, "KECCAK288", strRelease3, StringBuilderCache.release(sb11));
            StringBuilder sb12 = StringBuilderCache.get();
            sb12.append(str);
            sb12.append("$HashMac384");
            String strRelease4 = StringBuilderCache.release(sb12);
            StringBuilder sb13 = StringBuilderCache.get();
            sb13.append(str);
            sb13.append("$KeyGenerator384");
            addHMACAlgorithm(configurableProvider, "KECCAK384", strRelease4, StringBuilderCache.release(sb13));
            StringBuilder sb14 = StringBuilderCache.get();
            sb14.append(str);
            sb14.append("$HashMac512");
            String strRelease5 = StringBuilderCache.release(sb14);
            StringBuilder sb15 = StringBuilderCache.get();
            sb15.append(str);
            sb15.append("$KeyGenerator512");
            addHMACAlgorithm(configurableProvider, "KECCAK512", strRelease5, StringBuilderCache.release(sb15));
        }
    }
}
