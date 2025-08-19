package com.ss.android.ugc.aweme.notmaintenance.bottomtab;

import X.C1004770c92;
import X.C2401111IsM;
import X.C853280XSp;
import X.C984150bbm;
import X.InterfaceC1005260c9p;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.homepage.api.data.NearbyGeneralBubbleStruct;
import com.ss.android.ugc.aweme.homepage.api.data.NearbyGeneralBubbleUploadImpressionScene;
import com.ss.android.ugc.aweme.homepage.api.data.NearbyTabDotInfo;
import com.ss.android.ugc.aweme.homepage.touch.ab.MsgReachGrouponConfig;
import com.ss.android.ugc.aweme.nearby.ImpressionData;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.internal.ALambdaS246S0300000_23;
import kotlin.jvm.internal.ALambdaS49S0210000_23;
import kotlin.jvm.internal.ALambdaS840S0100000_9;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class NearbyDotManager {
    public final String LIZ;
    public final NearbyPageType LIZIZ;
    public NearbyTabDotInfo LIZJ;
    public final TransmitHandler LIZLLL;
    public boolean LJ;
    public final Lazy LJFF;
    public final String LJI;
    public String LJII;

    /* JADX WARN: Removed duplicated region for block: B:13:0x0027  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C853280XSp LIZ(boolean r10) {
        /*
            r9 = this;
            X.0XSp r3 = new X.0XSp
            r4 = 0
            com.ss.android.ugc.aweme.homepage.api.data.NearbyTabDotInfo r0 = r9.LIZJ
            if (r0 == 0) goto L29
            com.ss.android.ugc.aweme.homepage.api.data.NearbyGeneralBubbleStruct r2 = r0.getNearbyGeneralBubble()
        Lb:
            com.ss.android.ugc.aweme.homepage.api.data.NearbyTabDotInfo r0 = r9.LIZJ
            if (r0 == 0) goto L27
            com.ss.android.ugc.aweme.homepage.api.data.NearbyGeneralBubbleStruct r0 = r0.getNearbyGeneralBubble()
            if (r0 == 0) goto L27
            boolean r1 = r0.isRebootDot()
            r0 = 1
            if (r1 != r0) goto L27
        L1c:
            java.util.Map r7 = X.C1004770c92.LIZJ(r2, r10, r0)
            r8 = 7
            r5 = r4
            r6 = r4
            r3.<init>(r4, r5, r6, r7, r8)
            return r3
        L27:
            r0 = 0
            goto L1c
        L29:
            r2 = 0
            goto Lb
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.notmaintenance.bottomtab.NearbyDotManager.LIZ(boolean):X.0XSp");
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0032 A[PHI: r0
      0x0032: PHI (r0v4 java.lang.String) = (r0v3 java.lang.String), (r0v7 java.lang.String) binds: [B:19:0x002f, B:12:0x001e] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZLLL(com.ss.android.ugc.aweme.homepage.api.data.NearbyTabDotInfo r4) {
        /*
            r3 = this;
            com.ss.android.ugc.aweme.homepage.api.data.NearbyTabDotInfo r0 = r3.LIZJ
            if (r0 != r4) goto L5
            return
        L5:
            r3.LIZJ = r4
            com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType r2 = r3.LIZIZ
            com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType r0 = com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType.TAB_GROUP_BUY
            java.lang.String r1 = ""
            if (r2 != r0) goto L23
            r0 = 1
            r3.LJ = r0
            if (r4 == 0) goto L20
            com.ss.android.ugc.aweme.homepage.api.data.NearbyGeneralBubbleStruct r0 = r4.getNearbyGeneralBubble()
            if (r0 == 0) goto L20
            java.lang.String r0 = r0.getGrouponDotComponentId()
            if (r0 != 0) goto L32
        L20:
            r3.LJII = r1
            return
        L23:
            if (r4 == 0) goto L20
            com.ss.android.ugc.aweme.homepage.api.data.NearbyGeneralBubbleStruct r0 = r4.getNearbyGeneralBubble()
            if (r0 == 0) goto L20
            java.lang.String r0 = r0.getNearbyDotComponentId()
            if (r0 != 0) goto L32
            goto L20
        L32:
            r1 = r0
            goto L20
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.notmaintenance.bottomtab.NearbyDotManager.LIZLLL(com.ss.android.ugc.aweme.homepage.api.data.NearbyTabDotInfo):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x006e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZIZ(kotlin.coroutines.Continuation<? super kotlin.Unit> r7) {
        /*
            r6 = this;
            boolean r0 = r7 instanceof com.ss.android.ugc.aweme.notmaintenance.bottomtab.NearbyDotManager$degradeNearbyDot$1
            if (r0 == 0) goto L6e
            r5 = r7
            com.ss.android.ugc.aweme.notmaintenance.bottomtab.NearbyDotManager$degradeNearbyDot$1 r5 = (com.ss.android.ugc.aweme.notmaintenance.bottomtab.NearbyDotManager$degradeNearbyDot$1) r5
            int r2 = r5.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L6e
            int r2 = r2 - r1
            r5.label = r2
        L12:
            java.lang.Object r1 = r5.result
            java.lang.Object r4 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r5.label
            r3 = 1
            if (r0 == 0) goto L47
            if (r0 != r3) goto L74
            java.lang.Object r3 = r5.L$0
            com.ss.android.ugc.aweme.notmaintenance.bottomtab.NearbyDotManager r3 = (com.ss.android.ugc.aweme.notmaintenance.bottomtab.NearbyDotManager) r3
            kotlin.ResultKt.throwOnFailure(r1)
        L26:
            java.lang.Number r1 = (java.lang.Number) r1
            int r0 = r1.intValue()
            X.0cAG r1 = com.ss.android.ugc.aweme.homepage.api.constant.TabConstant$ShowBadgeResult.Companion
            java.lang.Integer r0 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r0)
            r1.getClass()
            boolean r0 = X.C1005530cAG.LIZ(r0)
            if (r0 == 0) goto L44
            X.1IsM r2 = X.C2401111IsM.LIZIZ
            r1 = 999(0x3e7, float:1.4E-42)
            com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType r0 = r3.LIZIZ
            r2.LLF(r1, r0)
        L44:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L47:
            kotlin.ResultKt.throwOnFailure(r1)
            com.ss.android.ugc.aweme.homepage.api.data.NearbyTabDotInfo r0 = r6.LIZJ
            r2 = 0
            if (r0 == 0) goto L60
            int r0 = r0.getDotType()
            if (r0 != r3) goto L60
        L55:
            r5.L$0 = r6
            r5.label = r3
            java.lang.Object r1 = r6.LJFF(r2, r5)
            if (r1 != r4) goto L6c
            return r4
        L60:
            com.ss.android.ugc.aweme.homepage.api.data.NearbyTabDotInfo r0 = r6.LIZJ
            if (r0 == 0) goto L44
            int r1 = r0.getDotType()
            r0 = 2
            if (r1 != r0) goto L44
            goto L55
        L6c:
            r3 = r6
            goto L26
        L6e:
            com.ss.android.ugc.aweme.notmaintenance.bottomtab.NearbyDotManager$degradeNearbyDot$1 r5 = new com.ss.android.ugc.aweme.notmaintenance.bottomtab.NearbyDotManager$degradeNearbyDot$1
            r5.<init>(r6, r7)
            goto L12
        L74:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.notmaintenance.bottomtab.NearbyDotManager.LIZIZ(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public NearbyDotManager(NearbyPageType pageType, String tabId) {
        String str;
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        this.LIZ = tabId;
        this.LIZIZ = pageType;
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "NearbyDotManager_<init>_handler");
        this.LIZLLL = transmitHandler;
        this.LJFF = LazyKt__LazyJVMKt.lazy(new ALambdaS840S0100000_9(this, 69));
        if (pageType == NearbyPageType.TAB_GROUP_BUY) {
            str = "homepage_groupon";
        } else {
            str = "homepage_nearby";
        }
        this.LJI = str;
        this.LJII = "";
    }

    public final Object LJFF(boolean z, ContinuationImpl continuationImpl) {
        SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuationImpl));
        NearbyTabDotInfo nearbyTabDotInfo = this.LIZJ;
        if (nearbyTabDotInfo != null) {
            Intrinsics.checkNotNull(nearbyTabDotInfo);
            if (nearbyTabDotInfo.getDotType() != 0) {
                NearbyTabDotInfo nearbyTabDotInfo2 = this.LIZJ;
                Intrinsics.checkNotNull(nearbyTabDotInfo2);
                nearbyTabDotInfo2.setDotType(0);
            }
        }
        C853280XSp c853280XSpLIZ = LIZ(!z);
        ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
        if (topTabAbility != null) {
            topTabAbility.showRedPoint(this.LIZ, null, this.LJI, this.LJII, new ALambdaS49S0210000_23((Continuation) safeContinuation, (Continuation<? super Integer>) this, (NearbyDotManager) z, true), c853280XSpLIZ, null, null);
        }
        Object orThrow = safeContinuation.getOrThrow();
        if (orThrow == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuationImpl);
        }
        return orThrow;
    }

    public final Object LJI(NearbyTabDotInfo nearbyTabDotInfo, Continuation<? super Integer> continuation) {
        SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation));
        C853280XSp c853280XSpLIZ = LIZ(false);
        if (nearbyTabDotInfo.getDotType() == 1) {
            Integer numBoxInt = Boxing.boxInt(0);
            try {
                String dotText = nearbyTabDotInfo.getDotText();
                if (dotText != null) {
                    numBoxInt = Boxing.boxInt(Integer.parseInt(dotText));
                } else {
                    numBoxInt = null;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.not1.bot34.nea128", "sneadotte", "java/lang/Exception", ProfileManager.VERSION);
            }
            ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
            if (topTabAbility != null) {
                topTabAbility.showRedPoint(this.LIZ, numBoxInt, this.LJI, this.LJII, new ALambdaS246S0300000_23((Continuation) safeContinuation, (Continuation<? super Integer>) this, (NearbyDotManager) nearbyTabDotInfo, (NearbyTabDotInfo) 36), c853280XSpLIZ, null, null);
            }
        } else {
            ITopTabAbility topTabAbility2 = EzHomePage.getTopTabAbility();
            if (topTabAbility2 != null) {
                topTabAbility2.showBadgeText(this.LIZ, nearbyTabDotInfo.getDotText(), this.LJI, this.LJII, new ALambdaS246S0300000_23((Continuation) safeContinuation, (Continuation<? super Integer>) this, (NearbyDotManager) nearbyTabDotInfo, (NearbyTabDotInfo) 37), c853280XSpLIZ, null, null);
            }
        }
        Object orThrow = safeContinuation.getOrThrow();
        if (orThrow == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return orThrow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0285  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x02b9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJ(final com.ss.android.ugc.aweme.homepage.api.data.NearbyTabDotInfo r26, final X.AbstractC1004940c9J r27, kotlin.coroutines.Continuation<? super java.lang.Integer> r28) {
        /*
            Method dump skipped, instructions count: 712
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.notmaintenance.bottomtab.NearbyDotManager.LJ(com.ss.android.ugc.aweme.homepage.api.data.NearbyTabDotInfo, X.0c9J, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void LIZJ(boolean z, NearbyGeneralBubbleStruct nearbyGeneralBubbleStruct, boolean z2, int i) {
        NearbyGeneralBubbleStruct nearbyGeneralBubble;
        int uploadImpressionScene;
        String exposeMsg;
        String impressionSvrData;
        NearbyGeneralBubbleStruct nearbyGeneralBubble2;
        NearbyGeneralBubbleStruct nearbyGeneralBubble3;
        NearbyGeneralBubbleStruct nearbyGeneralBubble4;
        int uploadImpressionScene2;
        String exposeMsg2;
        String impressionSvrData2;
        NearbyGeneralBubbleStruct nearbyGeneralBubble5;
        NearbyGeneralBubbleStruct nearbyGeneralBubble6;
        NearbyGeneralBubbleStruct nearbyGeneralBubble7;
        NearbyTabDotInfo nearbyTabDotInfo = this.LIZJ;
        if (nearbyTabDotInfo != null) {
            nearbyGeneralBubble = nearbyTabDotInfo.getNearbyGeneralBubble();
        } else {
            nearbyGeneralBubble = null;
        }
        String str = "";
        if (!z) {
            LIZLLL(null);
            C2401111IsM c2401111IsM = C2401111IsM.LIZIZ;
            c2401111IsM.LLLLLILLIL().LJIIIZ();
            if (c2401111IsM.LJJIJLIJ(this.LIZIZ) != -1) {
                if (c2401111IsM.LJJIJLIJ(this.LIZIZ) != 2) {
                    NearbyPageType nearbyPageType = this.LIZIZ;
                    c2401111IsM.LJJ(nearbyPageType, c2401111IsM.LJJIJLIJ(nearbyPageType), null);
                }
                c2401111IsM.LJLLL(this.LIZIZ);
            }
            NearbyTabDotInfo nearbyTabDotInfo2 = this.LIZJ;
            if (nearbyTabDotInfo2 != null && (nearbyGeneralBubble7 = nearbyTabDotInfo2.getNearbyGeneralBubble()) != null) {
                uploadImpressionScene2 = nearbyGeneralBubble7.getUploadImpressionScene();
            } else {
                uploadImpressionScene2 = 0;
            }
            if (uploadImpressionScene2 == NearbyGeneralBubbleUploadImpressionScene.DISAPPEAR.getValue() || uploadImpressionScene2 == NearbyGeneralBubbleUploadImpressionScene.DISAPPEAR_OR_CLICK.getValue()) {
                ImpressionData.Type type = ImpressionData.Type.AUTO_DISAPPEAR;
                NearbyTabDotInfo nearbyTabDotInfo3 = this.LIZJ;
                if (nearbyTabDotInfo3 == null || (nearbyGeneralBubble6 = nearbyTabDotInfo3.getNearbyGeneralBubble()) == null || (exposeMsg2 = nearbyGeneralBubble6.getExposeMsg()) == null) {
                    exposeMsg2 = "";
                }
                NearbyTabDotInfo nearbyTabDotInfo4 = this.LIZJ;
                if (nearbyTabDotInfo4 != null && (nearbyGeneralBubble5 = nearbyTabDotInfo4.getNearbyGeneralBubble()) != null) {
                    impressionSvrData2 = nearbyGeneralBubble5.getImpressionSvrData();
                } else {
                    impressionSvrData2 = null;
                }
                c2401111IsM.LLLLII(C984150bbm.LIZ(new ImpressionData(type, "nearby#bubble", exposeMsg2, impressionSvrData2), 7));
            }
        } else {
            if (this.LJ) {
                C2401111IsM.LIZIZ.LLLLLILLIL().LJIIJJI(false, this.LIZJ, this.LIZIZ);
            }
            NearbyTabDotInfo nearbyTabDotInfo5 = this.LIZJ;
            if (nearbyTabDotInfo5 != null && (nearbyGeneralBubble4 = nearbyTabDotInfo5.getNearbyGeneralBubble()) != null) {
                uploadImpressionScene = nearbyGeneralBubble4.getUploadImpressionScene();
            } else {
                uploadImpressionScene = 0;
            }
            if (uploadImpressionScene == NearbyGeneralBubbleUploadImpressionScene.CLICK.getValue() || uploadImpressionScene == NearbyGeneralBubbleUploadImpressionScene.DISAPPEAR_OR_CLICK.getValue()) {
                C2401111IsM c2401111IsM2 = C2401111IsM.LIZIZ;
                ImpressionData.Type type2 = ImpressionData.Type.CLICK;
                NearbyTabDotInfo nearbyTabDotInfo6 = this.LIZJ;
                if (nearbyTabDotInfo6 == null || (nearbyGeneralBubble3 = nearbyTabDotInfo6.getNearbyGeneralBubble()) == null || (exposeMsg = nearbyGeneralBubble3.getExposeMsg()) == null) {
                    exposeMsg = "";
                }
                NearbyTabDotInfo nearbyTabDotInfo7 = this.LIZJ;
                if (nearbyTabDotInfo7 != null && (nearbyGeneralBubble2 = nearbyTabDotInfo7.getNearbyGeneralBubble()) != null) {
                    impressionSvrData = nearbyGeneralBubble2.getImpressionSvrData();
                } else {
                    impressionSvrData = null;
                }
                c2401111IsM2.LLLLII(C984150bbm.LIZ(new ImpressionData(type2, "nearby#bubble", exposeMsg, impressionSvrData), 7));
            }
        }
        C2401111IsM.LIZIZ.LLIIZ(this.LIZIZ);
        if (Intrinsics.areEqual(this.LIZ, "homepage_groupon") && MsgReachGrouponConfig.LIZIZ()) {
            if (!z2) {
                String tabId = this.LIZ;
                Intrinsics.checkNotNullParameter(tabId, "tabId");
                InterfaceC1005260c9p msgReachFrameworkAbility = EzHomePage.getMsgReachFrameworkAbility();
                if (msgReachFrameworkAbility != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("group_buy hide action, ");
                    sb.append(nearbyGeneralBubbleStruct);
                    msgReachFrameworkAbility.cf(tabId, StringBuilderCache.release(sb));
                }
            }
        } else {
            ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
            if (topTabAbility != null) {
                topTabAbility.hideRedPointOrBadge(this.LIZ, 0, false);
            }
        }
        if (Intrinsics.areEqual(this.LIZ, "homepage_groupon") && nearbyGeneralBubble != null) {
            String grouponDotComponentId = nearbyGeneralBubble.getGrouponDotComponentId();
            if (grouponDotComponentId != null) {
                str = grouponDotComponentId;
            }
            C1004770c92.LIZLLL(str, nearbyGeneralBubble, true, Integer.valueOf(i));
        }
        QmiHandler.removeCallbacksAndMessages2(this.LIZLLL, null);
        this.LJ = false;
    }
}
