package com.ss.android.ugc.aweme.ad.search.experiment;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

@ABKey("search_counsel_pre_control")
/* loaded from: classes.dex */
public final class SearchAdConsultExperiment {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((SearchAdConsultExperiment$value$2) new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.ad.search.experiment.SearchAdConsultExperiment$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            Object objCreateFailure;
            try {
                objCreateFailure = Integer.valueOf(ABManager.getInstance().getIntValue(true, "search_counsel_pre_control", 31744, 0));
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ad.sea.ex.SearchAdConsultExperiment$value$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
                objCreateFailure = 0;
            }
            return (Integer) objCreateFailure;
        }
    });
    public static final Map<Integer, List<String>> LIZIZ;

    static {
        Pair[] pairArr = new Pair[2];
        List listListOf = CollectionsKt__CollectionsKt.listOf(MiPushMessage.KEY_TITLE, 34, "bg_name", "bg_title", "bg_photo", 28, 27, 30);
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listListOf, 10));
        Iterator it = listListOf.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().toString());
        }
        pairArr[0] = TuplesKt.to(1, arrayList);
        List listListOf2 = CollectionsKt__CollectionsKt.listOf(UGCMonitor.TYPE_PHOTO, "name", MiPushMessage.KEY_TITLE, 22, 23, 24, "click_title", "click_avatar", "slide", 34, "bg_name", "bg_title", "bg_photo", 28, 27, 30);
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listListOf2, 10));
        Iterator it2 = listListOf2.iterator();
        while (it2.hasNext()) {
            arrayList2.add(it2.next().toString());
        }
        pairArr[1] = TuplesKt.to(2, arrayList2);
        LIZIZ = MapsKt__MapsKt.mutableMapOf(pairArr);
    }

    public static boolean LIZ(Aweme aweme, Object obj) {
        String type;
        List<String> list;
        AwemeRawAd awemeRawAdLIZIZ;
        Lazy lazy = LIZ;
        if (((Number) lazy.getValue()).intValue() == 0) {
            return false;
        }
        if (aweme != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null) {
            type = awemeRawAdLIZIZ.getType();
        } else {
            type = null;
        }
        if (!Intrinsics.areEqual(type, "counsel") || (list = LIZIZ.get(Integer.valueOf(((Number) lazy.getValue()).intValue()))) == null || list.isEmpty() || obj == null) {
            return false;
        }
        return list.contains(obj.toString());
    }
}
