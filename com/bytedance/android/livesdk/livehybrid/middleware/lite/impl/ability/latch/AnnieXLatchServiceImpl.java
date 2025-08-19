package com.bytedance.android.livesdk.livehybrid.middleware.lite.impl.ability.latch;

import X.C1536760pz5;
import X.InterfaceC1527610pkK;
import android.net.Uri;
import android.os.SystemClock;
import com.bytedance.android.anniex.utils.IAnnieXLatchService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.base.utils.logger.HybridLogger;
import com.bytedance.ies.bullet.service.base.settings.CommonConfig;
import com.bytedance.ies.bullet.service.base.settings.IBulletSettingsService;
import com.bytedance.ies.bullet.service.base.standard.StandardServiceManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.ALambdaS862S0100000_31;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes26.dex */
public final class AnnieXLatchServiceImpl implements IAnnieXLatchService {
    public final String a = "host";
    public final Lazy b = LazyKt__LazyJVMKt.lazy(new ALambdaS862S0100000_31(this, 72));
    public final Map<String, Pair<Boolean, Long>> c = new LinkedHashMap();
    public final C1536760pz5 d = new C1536760pz5();
    public final List<String> e;
    public String f;

    @Override // com.bytedance.android.anniex.utils.IAnnieXLatchService
    public final void LJ(String sessionId) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        HybridLogger.INSTANCE.getClass();
        HybridLogger.LIZIZ("AnnieXLatchService", "============releaseLatchProcess================", null, null);
        C1536760pz5 c1536760pz5 = this.d;
        synchronized (c1536760pz5) {
            c1536760pz5.LIZ.remove(sessionId);
        }
    }

    @Override // com.bytedance.android.anniex.utils.IAnnieXLatchService
    public final InterfaceC1527610pkK LJJIIZI(String sessionId) {
        InterfaceC1527610pkK first;
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        C1536760pz5 c1536760pz5 = this.d;
        synchronized (c1536760pz5) {
            Pair<InterfaceC1527610pkK, String> pair = c1536760pz5.LIZ.get(sessionId);
            if (pair != null) {
                first = pair.getFirst();
            } else {
                first = null;
            }
        }
        if (first == null) {
            return null;
        }
        return first;
    }

    public AnnieXLatchServiceImpl(int i) {
        List<String> listLJI;
        CommonConfig commonConfig;
        IBulletSettingsService iBulletSettingsService = (IBulletSettingsService) StandardServiceManager.INSTANCE.get(IBulletSettingsService.class);
        if (iBulletSettingsService != null && (commonConfig = (CommonConfig) iBulletSettingsService.obtainSettings(CommonConfig.class)) != null) {
            listLJI = commonConfig.LJI();
        } else {
            listLJI = null;
        }
        this.e = listLJI;
        this.f = "webcast";
    }

    @Override // com.bytedance.android.anniex.utils.IAnnieXLatchService
    public final boolean LJJJLZIJ(Uri schema) {
        boolean z;
        Intrinsics.checkNotNullParameter(schema, "schema");
        String queryParameter = schema.getQueryParameter("enable_prefetch");
        String queryParameter2 = schema.getQueryParameter("enable_latch");
        String queryParameter3 = schema.getQueryParameter("use_latch_ng");
        if (queryParameter != null && !StringsKt__StringsKt.isBlank(queryParameter)) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            return Intrinsics.areEqual(queryParameter, ProfileManager.VERSION);
        }
        if (queryParameter2 != null && !StringsKt__StringsKt.isBlank(queryParameter2)) {
            return Intrinsics.areEqual(queryParameter2, ProfileManager.VERSION);
        }
        if (queryParameter3 == null || StringsKt__StringsKt.isBlank(queryParameter3)) {
            return false;
        }
        return Intrinsics.areEqual(queryParameter3, ProfileManager.VERSION);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.android.anniex.utils.IAnnieXLatchService
    public final void LJJLIIIJILLIZJL(String url) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(url, "url");
        try {
            objCreateFailure = Uri.parse(url).getPath();
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.li.livehybrid.mid9.lit.im.abi.lat.AnnieXLatchServiceImpl", "rcom2st", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (!Result.m1872isFailureimpl(objCreateFailure) && objCreateFailure != null) {
            this.c.put(objCreateFailure, new Pair(Boolean.TRUE, Long.valueOf(SystemClock.elapsedRealtime())));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x00f0  */
    @Override // com.bytedance.android.anniex.utils.IAnnieXLatchService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIJJ(android.net.Uri r22, java.lang.String r23, android.content.Context r24) throws org.json.JSONException, java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 566
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.livehybrid.middleware.lite.impl.ability.latch.AnnieXLatchServiceImpl.LJIJJ(android.net.Uri, java.lang.String, android.content.Context):void");
    }
}
