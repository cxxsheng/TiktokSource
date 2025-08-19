package org.bouncycastle.crypto.util;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.HashMap;
import java.util.Map;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.asn1.DERNull;
import org.bouncycastle.asn1.cryptopro.CryptoProObjectIdentifiers;
import org.bouncycastle.asn1.gm.GMObjectIdentifiers;
import org.bouncycastle.asn1.nist.NISTObjectIdentifiers;
import org.bouncycastle.asn1.pkcs.PKCSObjectIdentifiers;
import org.bouncycastle.asn1.rosstandart.RosstandartObjectIdentifiers;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;
import org.bouncycastle.util.Integers;

/* loaded from: classes41.dex */
public class PBKDF2Config extends PBKDFConfig {
    public static final Map PRFS_SALT;
    public static final AlgorithmIdentifier PRF_SHA1;
    public static final AlgorithmIdentifier PRF_SHA256;
    public static final AlgorithmIdentifier PRF_SHA3_256;
    public static final AlgorithmIdentifier PRF_SHA3_512;
    public static final AlgorithmIdentifier PRF_SHA512;
    public final int iterationCount;
    public final AlgorithmIdentifier prf;
    public final int saltLength;

    public static class Builder {
        public int iterationCount = 1024;
        public int saltLength = -1;
        public AlgorithmIdentifier prf = PBKDF2Config.PRF_SHA1;

        public PBKDF2Config build() {
            return new PBKDF2Config(this);
        }

        public Builder withIterationCount(int i) {
            this.iterationCount = i;
            return this;
        }

        public Builder withPRF(AlgorithmIdentifier algorithmIdentifier) {
            this.prf = algorithmIdentifier;
            return this;
        }

        public Builder withSaltLength(int i) {
            this.saltLength = i;
            return this;
        }
    }

    static {
        ASN1ObjectIdentifier aSN1ObjectIdentifier = PKCSObjectIdentifiers.id_hmacWithSHA1;
        DERNull dERNull = DERNull.INSTANCE;
        PRF_SHA1 = new AlgorithmIdentifier(aSN1ObjectIdentifier, dERNull);
        ASN1ObjectIdentifier aSN1ObjectIdentifier2 = PKCSObjectIdentifiers.id_hmacWithSHA256;
        PRF_SHA256 = new AlgorithmIdentifier(aSN1ObjectIdentifier2, dERNull);
        ASN1ObjectIdentifier aSN1ObjectIdentifier3 = PKCSObjectIdentifiers.id_hmacWithSHA512;
        PRF_SHA512 = new AlgorithmIdentifier(aSN1ObjectIdentifier3, dERNull);
        ASN1ObjectIdentifier aSN1ObjectIdentifier4 = NISTObjectIdentifiers.id_hmacWithSHA3_256;
        PRF_SHA3_256 = new AlgorithmIdentifier(aSN1ObjectIdentifier4, dERNull);
        ASN1ObjectIdentifier aSN1ObjectIdentifier5 = NISTObjectIdentifiers.id_hmacWithSHA3_512;
        PRF_SHA3_512 = new AlgorithmIdentifier(aSN1ObjectIdentifier5, dERNull);
        HashMap map = new HashMap();
        PRFS_SALT = map;
        map.put(aSN1ObjectIdentifier, Integers.valueOf(20));
        map.put(aSN1ObjectIdentifier2, Integers.valueOf(32));
        map.put(aSN1ObjectIdentifier3, Integers.valueOf(64));
        map.put(PKCSObjectIdentifiers.id_hmacWithSHA224, Integers.valueOf(28));
        map.put(PKCSObjectIdentifiers.id_hmacWithSHA384, Integers.valueOf(48));
        map.put(NISTObjectIdentifiers.id_hmacWithSHA3_224, Integers.valueOf(28));
        map.put(aSN1ObjectIdentifier4, Integers.valueOf(32));
        map.put(NISTObjectIdentifiers.id_hmacWithSHA3_384, Integers.valueOf(48));
        map.put(aSN1ObjectIdentifier5, Integers.valueOf(64));
        map.put(CryptoProObjectIdentifiers.gostR3411Hmac, Integers.valueOf(32));
        map.put(RosstandartObjectIdentifiers.id_tc26_hmac_gost_3411_12_256, Integers.valueOf(32));
        map.put(RosstandartObjectIdentifiers.id_tc26_hmac_gost_3411_12_512, Integers.valueOf(64));
        map.put(GMObjectIdentifiers.hmac_sm3, Integers.valueOf(32));
    }

    public PBKDF2Config(Builder builder) {
        super(PKCSObjectIdentifiers.id_PBKDF2);
        this.iterationCount = builder.iterationCount;
        AlgorithmIdentifier algorithmIdentifier = builder.prf;
        this.prf = algorithmIdentifier;
        int i = builder.saltLength;
        this.saltLength = i < 0 ? getSaltSize(algorithmIdentifier.getAlgorithm()) : i;
    }

    public static int getSaltSize(ASN1ObjectIdentifier aSN1ObjectIdentifier) {
        Map map = PRFS_SALT;
        if (map.containsKey(aSN1ObjectIdentifier)) {
            return ((Integer) map.get(aSN1ObjectIdentifier)).intValue();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("no salt size for algorithm: ");
        sb.append(aSN1ObjectIdentifier);
        throw new IllegalStateException(StringBuilderCache.release(sb));
    }

    public int getIterationCount() {
        return this.iterationCount;
    }

    public AlgorithmIdentifier getPRF() {
        return this.prf;
    }

    public int getSaltLength() {
        return this.saltLength;
    }
}
