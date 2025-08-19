package com.ss.android.ugc.aweme.feed.long_press_panel.panelconfig.repo;

import X.C1091220eOT;
import X.C1091280eOZ;
import X.InterfaceC1091370eOi;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.feed.long_press_panel.panelconfig.api.LPPConfigResponse;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import kotlinx.coroutines.BuildersKt;

/* loaded from: classes18.dex */
public final class LPPConfigTipsRepo implements InterfaceC1091370eOi {
    public final /* synthetic */ InterfaceC1091370eOi LIZ;
    public volatile boolean LIZIZ;
    public final LPPConfigTipsRepo$tipsMap$1 LIZJ;

    @Override // X.InterfaceC1091370eOi
    public final Keva LIZ() {
        return this.LIZ.LIZ();
    }

    @Override // X.InterfaceC1091370eOi
    public final String LIZIZ(String enterFromWithSubScene) {
        Intrinsics.checkNotNullParameter(enterFromWithSubScene, "enterFromWithSubScene");
        return this.LIZ.LIZIZ(enterFromWithSubScene);
    }

    @Override // X.InterfaceC1091370eOi
    public final Keva LIZJ() {
        return this.LIZ.LIZJ();
    }

    @Override // X.InterfaceC1091370eOi
    public final Keva LIZLLL() {
        return this.LIZ.LIZLLL();
    }

    @Override // X.InterfaceC1091370eOi
    public final Keva LJ() {
        return this.LIZ.LJ();
    }

    @Override // X.InterfaceC1091370eOi
    public final boolean LJFF(String enterFromWithSubScene) {
        Intrinsics.checkNotNullParameter(enterFromWithSubScene, "enterFromWithSubScene");
        return this.LIZ.LJFF(enterFromWithSubScene);
    }

    @Override // X.InterfaceC1091370eOi
    public final boolean LJI(String enterFromWithSubScene) {
        Intrinsics.checkNotNullParameter(enterFromWithSubScene, "enterFromWithSubScene");
        return this.LIZ.LJI(enterFromWithSubScene);
    }

    @Override // X.InterfaceC1091370eOi
    public final Keva LJII() {
        return this.LIZ.LJII();
    }

    @Override // X.InterfaceC1091370eOi
    public final void LJIIIIZZ(LPPConfigResponse response, String requestHash, String requestScene) {
        Intrinsics.checkNotNullParameter(response, "response");
        Intrinsics.checkNotNullParameter(requestHash, "requestHash");
        Intrinsics.checkNotNullParameter(requestScene, "requestScene");
        this.LIZ.LJIIIIZZ(response, requestHash, requestScene);
    }

    @Override // X.InterfaceC1091370eOi
    public final Keva LJIIIZ() {
        return this.LIZ.LJIIIZ();
    }

    @Override // X.InterfaceC1091370eOi
    public final Keva LJIIJ() {
        return this.LIZ.LJIIJ();
    }

    public final boolean LJIILIIL() {
        int i = LIZJ().getInt("lpp_sp_feed_guide_times", 0);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("shouldObserveSharePanelDismiss, curShownTimes:");
        sb.append(i);
        sb.append(", maxShownTimes:");
        sb.append(3);
        C1091280eOZ.LIZ(StringBuilderCache.release(sb));
        if (i >= 3) {
            return false;
        }
        return true;
    }

    public final void LJIIL() {
        boolean z;
        Object objCreateFailure;
        List listEmptyList;
        Object obj;
        String string = LIZJ().getString("lpp_tips_list", "");
        if (string != null && string.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        Object obj2 = null;
        if (z) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        } else {
            try {
                objCreateFailure = (List) GsonUtil.getGson().fromJson(string, new TypeToken<List<? extends C1091220eOT>>() { // from class: X.0WoL
                }.getType());
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.lon1.pan1.rep3.lpp1", "loloctipli", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = null;
            }
            listEmptyList = (List) objCreateFailure;
            if (listEmptyList == null) {
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
        }
        this.LIZJ.clear();
        try {
            LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(listEmptyList, 10)), 16));
            for (Object obj3 : listEmptyList) {
                linkedHashMap.put(((C1091220eOT) obj3).LIZ, obj3);
            }
            Result.m1866constructorimpl(linkedHashMap);
            obj = linkedHashMap;
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.f.lon1.pan1.rep3.lpp1", "loloctipli", "java/lang/Throwable", ProfileManager.VERSION);
            Object objCreateFailure2 = ResultKt.createFailure(th2);
            Result.m1866constructorimpl(objCreateFailure2);
            obj = objCreateFailure2;
        }
        if (!Result.m1872isFailureimpl(obj)) {
            obj2 = obj;
        }
        Map map = (Map) obj2;
        if (map != null) {
            this.LIZJ.putAll(map);
            this.LIZIZ = true;
        }
    }

    public LPPConfigTipsRepo(LPPConfigBaseRepo baseRepo) {
        Intrinsics.checkNotNullParameter(baseRepo, "baseRepo");
        this.LIZ = baseRepo;
        this.LIZJ = new LPPConfigTipsRepo$tipsMap$1();
    }

    public final C1091220eOT LJIIJJI(String str) {
        LPPConfigTipsRepo$tipsMap$1 lPPConfigTipsRepo$tipsMap$1 = this.LIZJ;
        Object obj = lPPConfigTipsRepo$tipsMap$1.get((Object) str);
        Object obj2 = obj;
        if (obj == null) {
            C1091220eOT c1091220eOT = new C1091220eOT();
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            c1091220eOT.LIZ = str;
            lPPConfigTipsRepo$tipsMap$1.put(str, c1091220eOT);
            obj2 = c1091220eOT;
        }
        return (C1091220eOT) obj2;
    }

    public final Object LJIILL(C1091220eOT c1091220eOT, Continuation<? super Unit> continuation) {
        this.LIZJ.put(c1091220eOT.LIZ, c1091220eOT);
        Object objWithContext = BuildersKt.withContext(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), new LPPConfigTipsRepo$storeTipsModel$2(this, null), continuation);
        if (objWithContext == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return objWithContext;
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x006c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJIILJJIL(java.lang.String r10, kotlin.coroutines.Continuation<? super kotlin.Unit> r11) {
        /*
            r9 = this;
            boolean r0 = r11 instanceof com.ss.android.ugc.aweme.feed.long_press_panel.panelconfig.repo.LPPConfigTipsRepo$storeShownTips$1
            if (r0 == 0) goto L6c
            r8 = r11
            com.ss.android.ugc.aweme.feed.long_press_panel.panelconfig.repo.LPPConfigTipsRepo$storeShownTips$1 r8 = (com.ss.android.ugc.aweme.feed.long_press_panel.panelconfig.repo.LPPConfigTipsRepo$storeShownTips$1) r8
            int r2 = r8.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L6c
            int r2 = r2 - r1
            r8.label = r2
        L12:
            java.lang.Object r1 = r8.result
            java.lang.Object r7 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r8.label
            r6 = 1
            if (r0 == 0) goto L4a
            if (r0 != r6) goto L72
            java.lang.Object r5 = r8.L$1
            X.0eOT r5 = (X.C1091220eOT) r5
            java.lang.Object r10 = r8.L$0
            java.lang.String r10 = (java.lang.String) r10
            kotlin.ResultKt.throwOnFailure(r1)
        L2a:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "storeLatestTipsId initialDisplayTime 0, tipsId: "
            r1.append(r0)
            java.lang.String r0 = r5.LIZ
            r1.append(r0)
            java.lang.String r0 = ", "
            r1.append(r0)
            r1.append(r10)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            X.C1091280eOZ.LIZ(r0)
        L47:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L4a:
            kotlin.ResultKt.throwOnFailure(r1)
            X.0eOT r5 = r9.LJIIJJI(r10)
            long r3 = r5.LJ
            r1 = 0
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 != 0) goto L47
            long r0 = java.lang.System.currentTimeMillis()
            r5.LJ = r0
            r8.L$0 = r10
            r8.L$1 = r5
            r8.label = r6
            java.lang.Object r0 = r9.LJIILL(r5, r8)
            if (r0 != r7) goto L2a
            return r7
        L6c:
            com.ss.android.ugc.aweme.feed.long_press_panel.panelconfig.repo.LPPConfigTipsRepo$storeShownTips$1 r8 = new com.ss.android.ugc.aweme.feed.long_press_panel.panelconfig.repo.LPPConfigTipsRepo$storeShownTips$1
            r8.<init>(r9, r11)
            goto L12
        L72:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.long_press_panel.panelconfig.repo.LPPConfigTipsRepo.LJIILJJIL(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
