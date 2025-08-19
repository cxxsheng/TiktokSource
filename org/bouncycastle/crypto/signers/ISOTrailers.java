package org.bouncycastle.crypto.signers;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import org.bouncycastle.crypto.Digest;
import org.bouncycastle.util.Integers;

/* loaded from: classes41.dex */
public class ISOTrailers {
    public static final Map<String, Integer> trailerMap;

    static {
        HashMap map = new HashMap();
        map.put("RIPEMD128", Integers.valueOf(13004));
        map.put("RIPEMD160", Integers.valueOf(12748));
        map.put("SHA-1", Integers.valueOf(13260));
        map.put("SHA-224", Integers.valueOf(14540));
        map.put("SHA-256", Integers.valueOf(13516));
        map.put("SHA-384", Integers.valueOf(14028));
        map.put("SHA-512", Integers.valueOf(13772));
        map.put("SHA-512/224", Integers.valueOf(14796));
        map.put("SHA-512/256", Integers.valueOf(15052));
        map.put("Whirlpool", Integers.valueOf(14284));
        trailerMap = Collections.unmodifiableMap(map);
    }

    public static Integer getTrailer(Digest digest) {
        return trailerMap.get(digest.getAlgorithmName());
    }

    public static boolean noTrailerAvailable(Digest digest) {
        return !trailerMap.containsKey(digest.getAlgorithmName());
    }
}
