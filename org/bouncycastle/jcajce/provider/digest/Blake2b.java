package org.bouncycastle.jcajce.provider.digest;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import org.bouncycastle.asn1.misc.MiscObjectIdentifiers;
import org.bouncycastle.crypto.digests.Blake2bDigest;
import org.bouncycastle.jcajce.provider.config.ConfigurableProvider;

/* loaded from: classes41.dex */
public class Blake2b {

    public static class Blake2b160 extends BCMessageDigest implements Cloneable {
        public Blake2b160() {
            super(new Blake2bDigest(BalanceExecutionNormalLow.ID));
        }

        @Override // java.security.MessageDigest, java.security.MessageDigestSpi
        public Object clone() {
            BCMessageDigest bCMessageDigest = (BCMessageDigest) super.clone();
            bCMessageDigest.digest = new Blake2bDigest((Blake2bDigest) this.digest);
            return bCMessageDigest;
        }
    }

    public static class Blake2b256 extends BCMessageDigest implements Cloneable {
        public Blake2b256() {
            super(new Blake2bDigest(256));
        }

        @Override // java.security.MessageDigest, java.security.MessageDigestSpi
        public Object clone() {
            BCMessageDigest bCMessageDigest = (BCMessageDigest) super.clone();
            bCMessageDigest.digest = new Blake2bDigest((Blake2bDigest) this.digest);
            return bCMessageDigest;
        }
    }

    public static class Blake2b384 extends BCMessageDigest implements Cloneable {
        public Blake2b384() {
            super(new Blake2bDigest(384));
        }

        @Override // java.security.MessageDigest, java.security.MessageDigestSpi
        public Object clone() {
            BCMessageDigest bCMessageDigest = (BCMessageDigest) super.clone();
            bCMessageDigest.digest = new Blake2bDigest((Blake2bDigest) this.digest);
            return bCMessageDigest;
        }
    }

    public static class Blake2b512 extends BCMessageDigest implements Cloneable {
        public Blake2b512() {
            super(new Blake2bDigest(512));
        }

        @Override // java.security.MessageDigest, java.security.MessageDigestSpi
        public Object clone() {
            BCMessageDigest bCMessageDigest = (BCMessageDigest) super.clone();
            bCMessageDigest.digest = new Blake2bDigest((Blake2bDigest) this.digest);
            return bCMessageDigest;
        }
    }

    public static class Mappings extends DigestAlgorithmProvider {
        public static final String PREFIX = Blake2b.class.getName();

        @Override // org.bouncycastle.jcajce.provider.util.AlgorithmProvider
        public void configure(ConfigurableProvider configurableProvider) {
            StringBuilder sb = StringBuilderCache.get();
            String str = PREFIX;
            sb.append(str);
            sb.append("$Blake2b512");
            configurableProvider.addAlgorithm("MessageDigest.BLAKE2B-512", StringBuilderCache.release(sb));
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("Alg.Alias.MessageDigest.");
            sb2.append(MiscObjectIdentifiers.id_blake2b512);
            configurableProvider.addAlgorithm(StringBuilderCache.release(sb2), "BLAKE2B-512");
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(str);
            sb3.append("$Blake2b384");
            configurableProvider.addAlgorithm("MessageDigest.BLAKE2B-384", StringBuilderCache.release(sb3));
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("Alg.Alias.MessageDigest.");
            sb4.append(MiscObjectIdentifiers.id_blake2b384);
            configurableProvider.addAlgorithm(StringBuilderCache.release(sb4), "BLAKE2B-384");
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append(str);
            sb5.append("$Blake2b256");
            configurableProvider.addAlgorithm("MessageDigest.BLAKE2B-256", StringBuilderCache.release(sb5));
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append("Alg.Alias.MessageDigest.");
            sb6.append(MiscObjectIdentifiers.id_blake2b256);
            configurableProvider.addAlgorithm(StringBuilderCache.release(sb6), "BLAKE2B-256");
            StringBuilder sb7 = StringBuilderCache.get();
            sb7.append(str);
            sb7.append("$Blake2b160");
            configurableProvider.addAlgorithm("MessageDigest.BLAKE2B-160", StringBuilderCache.release(sb7));
            StringBuilder sb8 = StringBuilderCache.get();
            sb8.append("Alg.Alias.MessageDigest.");
            sb8.append(MiscObjectIdentifiers.id_blake2b160);
            configurableProvider.addAlgorithm(StringBuilderCache.release(sb8), "BLAKE2B-160");
        }
    }
}
