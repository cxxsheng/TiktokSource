package org.bouncycastle.jcajce.provider.digest;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import org.bouncycastle.asn1.misc.MiscObjectIdentifiers;
import org.bouncycastle.crypto.digests.Blake2sDigest;
import org.bouncycastle.jcajce.provider.config.ConfigurableProvider;

/* loaded from: classes41.dex */
public class Blake2s {

    public static class Blake2s128 extends BCMessageDigest implements Cloneable {
        public Blake2s128() {
            super(new Blake2sDigest(128));
        }

        @Override // java.security.MessageDigest, java.security.MessageDigestSpi
        public Object clone() {
            BCMessageDigest bCMessageDigest = (BCMessageDigest) super.clone();
            bCMessageDigest.digest = new Blake2sDigest((Blake2sDigest) this.digest);
            return bCMessageDigest;
        }
    }

    public static class Blake2s160 extends BCMessageDigest implements Cloneable {
        public Blake2s160() {
            super(new Blake2sDigest(BalanceExecutionNormalLow.ID));
        }

        @Override // java.security.MessageDigest, java.security.MessageDigestSpi
        public Object clone() {
            BCMessageDigest bCMessageDigest = (BCMessageDigest) super.clone();
            bCMessageDigest.digest = new Blake2sDigest((Blake2sDigest) this.digest);
            return bCMessageDigest;
        }
    }

    public static class Blake2s224 extends BCMessageDigest implements Cloneable {
        public Blake2s224() {
            super(new Blake2sDigest(224));
        }

        @Override // java.security.MessageDigest, java.security.MessageDigestSpi
        public Object clone() {
            BCMessageDigest bCMessageDigest = (BCMessageDigest) super.clone();
            bCMessageDigest.digest = new Blake2sDigest((Blake2sDigest) this.digest);
            return bCMessageDigest;
        }
    }

    public static class Blake2s256 extends BCMessageDigest implements Cloneable {
        public Blake2s256() {
            super(new Blake2sDigest(256));
        }

        @Override // java.security.MessageDigest, java.security.MessageDigestSpi
        public Object clone() {
            BCMessageDigest bCMessageDigest = (BCMessageDigest) super.clone();
            bCMessageDigest.digest = new Blake2sDigest((Blake2sDigest) this.digest);
            return bCMessageDigest;
        }
    }

    public static class Mappings extends DigestAlgorithmProvider {
        public static final String PREFIX = Blake2s.class.getName();

        @Override // org.bouncycastle.jcajce.provider.util.AlgorithmProvider
        public void configure(ConfigurableProvider configurableProvider) {
            StringBuilder sb = StringBuilderCache.get();
            String str = PREFIX;
            sb.append(str);
            sb.append("$Blake2s256");
            configurableProvider.addAlgorithm("MessageDigest.BLAKE2S-256", StringBuilderCache.release(sb));
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("Alg.Alias.MessageDigest.");
            sb2.append(MiscObjectIdentifiers.id_blake2s256);
            configurableProvider.addAlgorithm(StringBuilderCache.release(sb2), "BLAKE2S-256");
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(str);
            sb3.append("$Blake2s224");
            configurableProvider.addAlgorithm("MessageDigest.BLAKE2S-224", StringBuilderCache.release(sb3));
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("Alg.Alias.MessageDigest.");
            sb4.append(MiscObjectIdentifiers.id_blake2s224);
            configurableProvider.addAlgorithm(StringBuilderCache.release(sb4), "BLAKE2S-224");
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append(str);
            sb5.append("$Blake2s160");
            configurableProvider.addAlgorithm("MessageDigest.BLAKE2S-160", StringBuilderCache.release(sb5));
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append("Alg.Alias.MessageDigest.");
            sb6.append(MiscObjectIdentifiers.id_blake2s160);
            configurableProvider.addAlgorithm(StringBuilderCache.release(sb6), "BLAKE2S-160");
            StringBuilder sb7 = StringBuilderCache.get();
            sb7.append(str);
            sb7.append("$Blake2s128");
            configurableProvider.addAlgorithm("MessageDigest.BLAKE2S-128", StringBuilderCache.release(sb7));
            StringBuilder sb8 = StringBuilderCache.get();
            sb8.append("Alg.Alias.MessageDigest.");
            sb8.append(MiscObjectIdentifiers.id_blake2s128);
            configurableProvider.addAlgorithm(StringBuilderCache.release(sb8), "BLAKE2S-128");
        }
    }
}
