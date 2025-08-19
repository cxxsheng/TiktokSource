package com.ss.android.ugc.aweme.im.sdk.module.session.rips.list;

import X.C1754050vdY;
import X.C1857650yKe;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.sdk.core.SessionCacheManager;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public /* synthetic */ class SessionListLogicPreloader$cacheRepository$1 extends FunctionReferenceImpl implements Function0<List<? extends C1857650yKe>> {
    public SessionListLogicPreloader$cacheRepository$1(Object obj) {
        super(0, obj, SessionCacheManager.class, "syncLoadCacheRips", "syncLoadCacheRips()Ljava/util/List;", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final List<? extends C1857650yKe> invoke() {
        this.receiver.getClass();
        try {
            C1754050vdY c1754050vdYLJ = C1754050vdY.LJ();
            String strLIZIZ = SessionCacheManager.LIZIZ(0);
            IMLog.i("ripsSession/snapshot", "syncLoadCacheRips key = " + strLIZIZ);
            String[] stringArray = c1754050vdYLJ.LIZ.getStringArray(strLIZIZ, new String[0]);
            Intrinsics.checkNotNullExpressionValue(stringArray, "getStringArray(...)");
            return SessionCacheManager.LJIIJ(stringArray);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.co.ses1", "sylocarip", "java/lang/Exception", ProfileManager.VERSION);
            IMLog.i("ripsSession/snapshot", "loadCacheRips ex " + e);
            return CollectionsKt__CollectionsKt.emptyList();
        }
    }
}
