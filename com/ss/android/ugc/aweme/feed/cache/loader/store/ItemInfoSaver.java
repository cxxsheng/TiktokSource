package com.ss.android.ugc.aweme.feed.cache.loader.store;

import com.GlobalProxyLancet;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.feed.cache.experiment.FeedCachePrePickExp;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.ugc.aweme.ImageUrlStruct;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes21.dex */
public final class ItemInfoSaver {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(835));

    public static Keva LIZ() {
        return (Keva) LIZ.getValue();
    }

    public static void LIZJ(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            LIZIZ((Aweme) it.next());
        }
    }

    public static void LIZIZ(Aweme aweme) {
        ImageUrlStruct imageUrlStruct;
        List<String> list;
        Object objFirstOrNull;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        if (!FeedCachePrePickExp.LIZ() || aweme.getAid() == null) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("type", aweme.getAwemeType());
        jSONObject.put("time", System.currentTimeMillis());
        List<ImageUrlStruct> list2 = aweme.images;
        if (list2 != null && (imageUrlStruct = (ImageUrlStruct) CollectionsKt___CollectionsKt.firstOrNull((List) list2)) != null && (list = imageUrlStruct.urlList) != null && (objFirstOrNull = CollectionsKt___CollectionsKt.firstOrNull((List<? extends Object>) list)) != null) {
            jSONObject.put("image", objFirstOrNull);
        }
        LIZ().storeString(aweme.getAid(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
    }
}
