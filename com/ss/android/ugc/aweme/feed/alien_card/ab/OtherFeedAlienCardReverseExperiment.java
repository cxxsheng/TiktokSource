package com.ss.android.ugc.aweme.feed.alien_card.ab;

import X.InterfaceC1023710cda;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.local_test.LocalTest;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;

@ABKey("other_feed_card_reverse_config")
/* loaded from: classes.dex */
public final class OtherFeedAlienCardReverseExperiment implements InterfaceC1023710cda {
    public static final OtherFeedAlienCardReverseExperiment LIZ = new OtherFeedAlienCardReverseExperiment();

    @Group(isDefault = true, value = "空白")
    public static final Map<String, Boolean> LIZIZ = MapsKt__MapsKt.emptyMap();

    @Group("反转关注 Feed")
    public static final Map<String, Boolean> LIZJ = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("homepage_follow", Boolean.TRUE));
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy((OtherFeedAlienCardReverseExperiment$value$2) new Function0<Map<String, ? extends Boolean>>() { // from class: com.ss.android.ugc.aweme.feed.alien_card.ab.OtherFeedAlienCardReverseExperiment$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Map<String, ? extends Boolean> invoke() {
            Object objCreateFailure;
            OtherFeedAlienCardReverseExperiment otherFeedAlienCardReverseExperiment = OtherFeedAlienCardReverseExperiment.LIZ;
            try {
                ABManager aBManager = ABManager.getInstance();
                objCreateFailure = OtherFeedAlienCardReverseExperiment.LIZIZ;
                Map map = (Map) aBManager.getValueSafely(true, "other_feed_card_reverse_config", 31744, Map.class, objCreateFailure);
                if (map != null) {
                    objCreateFailure = map;
                }
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.ali.ab.OtherFeedAlienCardReverseExperiment$value$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = null;
            }
            Map<String, ? extends Boolean> map2 = (Map) objCreateFailure;
            if (map2 == null) {
                OtherFeedAlienCardReverseExperiment otherFeedAlienCardReverseExperiment2 = OtherFeedAlienCardReverseExperiment.LIZ;
                return OtherFeedAlienCardReverseExperiment.LIZIZ;
            }
            return map2;
        }
    });

    @Override // X.InterfaceC1023710cda
    public final boolean enable(String str) {
        Boolean bool = (Boolean) ((Map) LIZLLL.getValue()).get(str);
        if (bool == null || !bool.booleanValue() || LocalTest.get().isCloseAlienCardControl()) {
            return false;
        }
        return true;
    }
}
