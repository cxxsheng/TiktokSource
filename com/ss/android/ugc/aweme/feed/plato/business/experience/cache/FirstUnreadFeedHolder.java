package com.ss.android.ugc.aweme.feed.plato.business.experience.cache;

import X.C02E8;
import X.C1240590iHO;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class FirstUnreadFeedHolder {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((FirstUnreadFeedHolder$infoLoader$2) new Function0<C02E8>() { // from class: com.ss.android.ugc.aweme.feed.plato.business.experience.cache.FirstUnreadFeedHolder$infoLoader$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ C02E8 invoke() {
            return new C02E8(MapsKt__MapsKt.mapOf(TuplesKt.to("id", (AnonymousClass1) new Function1<Aweme, String>() { // from class: com.ss.android.ugc.aweme.feed.plato.business.experience.cache.FirstUnreadFeedHolder$infoLoader$2.1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ String invoke(Aweme aweme) {
                    Aweme it = aweme;
                    Intrinsics.checkNotNullParameter(it, "it");
                    String aid = it.getAid();
                    if (aid == null) {
                        return "";
                    }
                    return aid;
                }
            }), TuplesKt.to("save_time", (AnonymousClass2) new Function1<Aweme, Long>() { // from class: com.ss.android.ugc.aweme.feed.plato.business.experience.cache.FirstUnreadFeedHolder$infoLoader$2.2
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Long invoke(Aweme aweme) {
                    Aweme it = aweme;
                    Intrinsics.checkNotNullParameter(it, "it");
                    return Long.valueOf(System.currentTimeMillis());
                }
            })));
        }
    });
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((FirstUnreadFeedHolder$feedLoader$2) new Function0<C1240590iHO>() { // from class: com.ss.android.ugc.aweme.feed.plato.business.experience.cache.FirstUnreadFeedHolder$feedLoader$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ C1240590iHO invoke() {
            return new C1240590iHO();
        }
    });

    public static void LIZ() {
        ((C1240590iHO) LIZIZ.getValue()).LIZIZ();
        C02E8 c02e8 = (C02E8) LIZ.getValue();
        c02e8.getClass();
        try {
            Iterator<T> it = c02e8.LIZIZ.keySet().iterator();
            while (it.hasNext()) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo(c02e8.LIZ, 1).erase(c02e8.LIZIZ((String) it.next()));
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.pla1.bu.exp2.loa.BaseFeedInfoLoader", "cle", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }
}
