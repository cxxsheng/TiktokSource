package com.ss.android.ugc.aweme.notmaintenance.bottomtab;

import X.InterfaceC1021410cZs;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.popviewmanager.PopViewManager;
import com.bytedance.locallife.aweme.groupon.bizmodule.undertake.manager.NewNearbyUndertakeManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.bizmodule.guide.bubble.generalbubble.NearbyDotCacheManager;
import com.ss.android.ugc.aweme.bizmodule.guide.bubble.generalbubble.NearbyGeneralBubbleManager;
import com.ss.android.ugc.aweme.bizmodule.guide.bubble.generalbubble.NearbyGeneralDotManager;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.homepage.api.data.NearbyGeneralBubbleAction;
import com.ss.android.ugc.aweme.homepage.api.data.NearbyGeneralBubbleStruct;
import com.ss.android.ugc.aweme.homepage.api.data.NearbyTabDotInfo;
import com.ss.android.ugc.aweme.homepage.touch.ClientEnableTabType;
import com.ss.android.ugc.aweme.homepage.touch.DismissReason;
import com.ss.android.ugc.aweme.homepage.touch.IMsgReachClientFactory;
import com.ss.android.ugc.aweme.homepage.touch.MsgReachGlobalContext;
import com.ss.ugc.aweme.NearbyBubbleStruct;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes12.dex */
public final class GroupBuyMsgReachClientFactory implements IMsgReachClientFactory {
    public static volatile GroupBuyMsgReachClientFactory LIZIZ;

    public static GroupBuyMsgReachClientFactory LIZIZ() {
        if (LIZIZ == null) {
            synchronized (GroupBuyMsgReachClientFactory.class) {
                if (LIZIZ == null) {
                    LIZIZ = new GroupBuyMsgReachClientFactory();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.homepage.touch.IMsgReachClientFactory
    public final InterfaceC1021410cZs LIZ() {
        return new InterfaceC1021410cZs() { // from class: X.0c8z
            public static final /* synthetic */ int LJFF = 0;
            public final NearbyPageType LIZ = NearbyPageType.TAB_GROUP_BUY;
            public final String LIZIZ = "homepage_groupon";
            public final C1004680c8t LIZJ = new C1004680c8t();
            public final C1004690c8u LIZLLL = new InterfaceC1005020c9R() { // from class: X.0c8u
                @Override // X.InterfaceC1005020c9R
                public final void LIZ(C1021060cZJ entity, NearbyGeneralBubbleStruct dslStruct) {
                    Intrinsics.checkNotNullParameter(entity, "entity");
                    Intrinsics.checkNotNullParameter(dslStruct, "dslStruct");
                    C1004650c8q.LJI(dslStruct);
                }

                /* JADX WARN: Removed duplicated region for block: B:24:0x006a  */
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public static kotlin.Pair LJ(X.C1021060cZJ r17, com.ss.android.ugc.aweme.homepage.api.data.NearbyGeneralBubbleStruct r18) {
                    /*
                        com.ss.ugc.aweme.NearbyBubbleStruct r2 = new com.ss.ugc.aweme.NearbyBubbleStruct
                        r2.<init>()
                        r3 = r18
                        java.lang.String r0 = r3.getBubbleText()
                        r2.nearbyTabBubbleText = r0
                        java.lang.Integer r0 = r3.getType()
                        r2.nearbyTabBubbleType = r0
                        java.lang.Integer r0 = r3.getStyle()
                        if (r0 == 0) goto Ldd
                        int r0 = r0.intValue()
                    L1d:
                        r2.style = r0
                        r2.nearbyGeneralBubbleStruct = r3
                        java.lang.String r0 = r3.getDotText()
                        r2.dotText = r0
                        java.lang.Integer r6 = r3.getDotStyle()
                        com.ss.android.ugc.aweme.homepage.api.data.NearbyGeneralDotStyle r7 = com.ss.android.ugc.aweme.homepage.api.data.NearbyGeneralDotStyle.STYLE_COUNT
                        int r1 = r7.getValue()
                        r5 = 2
                        r9 = 0
                        r4 = 1
                        if (r6 == 0) goto Lc9
                        int r0 = r6.intValue()
                        if (r0 != r1) goto Lc9
                        r0 = 1
                    L3d:
                        r2.dotStyle = r0
                        r1 = r17
                        if (r1 == 0) goto L6a
                        X.0c9L r0 = X.C1004780c93.LIZIZ(r1)
                        if (r0 == 0) goto L54
                        com.ss.android.ugc.aweme.homepage.api.data.NearbyTabDotInfo r8 = r0.LIZJ()
                        if (r8 == 0) goto L54
                    L4f:
                        kotlin.Pair r0 = kotlin.TuplesKt.to(r2, r8)
                        return r0
                    L54:
                        java.util.Map<java.lang.String, java.lang.Object> r1 = r1.LJIIIIZZ
                        java.lang.String r0 = "CLIENT_PARAMS_KEY_DOT_INFO"
                        java.util.LinkedHashMap r1 = (java.util.LinkedHashMap) r1
                        java.lang.Object r1 = r1.get(r0)
                        boolean r0 = r1 instanceof X.C1004990c9O
                        if (r0 == 0) goto L6a
                        X.0c9O r1 = (X.C1004990c9O) r1
                        if (r1 == 0) goto L6a
                        com.ss.android.ugc.aweme.homepage.api.data.NearbyTabDotInfo r8 = r1.LIZ
                        if (r8 != 0) goto L4f
                    L6a:
                        com.ss.android.ugc.aweme.homepage.api.data.NearbyTabDotInfo r8 = new com.ss.android.ugc.aweme.homepage.api.data.NearbyTabDotInfo
                        r10 = 0
                        java.lang.String r12 = ""
                        r13 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
                        r11 = r9
                        r15 = r10
                        r16 = r9
                        r17 = r9
                        r18 = r10
                        r8.<init>(r9, r10, r11, r12, r13, r15, r16, r17, r18)
                        r0 = 8
                        r8.setDotScene(r0)
                        int r0 = r2.getAttributeSafety()
                        r8.setDotAttribute(r0)
                        java.lang.Integer r6 = r3.getDotStyle()
                        int r1 = r7.getValue()
                        if (r6 == 0) goto Lb8
                        int r0 = r6.intValue()
                        if (r0 != r1) goto Lb8
                        r5 = 1
                    L9c:
                        r8.setDotType(r5)
                        java.lang.String r0 = r3.getDotText()
                        if (r0 != 0) goto La7
                        java.lang.String r0 = ""
                    La7:
                        r8.setDotText(r0)
                        int r0 = r3.getRemoveDotUserChange()
                        if (r0 != r4) goto Lb1
                        r9 = 1
                    Lb1:
                        r8.setNeedClearWhenUserChange(r9)
                        r8.setNearbyGeneralBubble(r3)
                        goto L4f
                    Lb8:
                        com.ss.android.ugc.aweme.homepage.api.data.NearbyGeneralDotStyle r0 = com.ss.android.ugc.aweme.homepage.api.data.NearbyGeneralDotStyle.STYLE_TEXT
                        int r1 = r0.getValue()
                        if (r6 == 0) goto Lc7
                        int r0 = r6.intValue()
                        if (r0 != r1) goto Lc7
                        goto L9c
                    Lc7:
                        r5 = 0
                        goto L9c
                    Lc9:
                        com.ss.android.ugc.aweme.homepage.api.data.NearbyGeneralDotStyle r0 = com.ss.android.ugc.aweme.homepage.api.data.NearbyGeneralDotStyle.STYLE_TEXT
                        int r1 = r0.getValue()
                        if (r6 == 0) goto Lda
                        int r0 = r6.intValue()
                        if (r0 != r1) goto Lda
                        r0 = 2
                        goto L3d
                    Lda:
                        r0 = 0
                        goto L3d
                    Ldd:
                        com.ss.android.ugc.aweme.homepage.api.data.NearbyGeneralBubbleStyle r0 = com.ss.android.ugc.aweme.homepage.api.data.NearbyGeneralBubbleStyle.STYLE_DEFAULT
                        int r0 = r0.getValue()
                        goto L1d
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1004690c8u.LJ(X.0cZJ, com.ss.android.ugc.aweme.homepage.api.data.NearbyGeneralBubbleStruct):kotlin.Pair");
                }

                @Override // X.InterfaceC1005020c9R
                public final void LIZJ(C1021060cZJ entity, NearbyGeneralBubbleStruct dslStruct, int i) {
                    Intrinsics.checkNotNullParameter(entity, "entity");
                    Intrinsics.checkNotNullParameter(dslStruct, "dslStruct");
                    C1004650c8q.LJFF((NearbyTabDotInfo) LJ(entity, dslStruct).getSecond());
                }

                @Override // X.InterfaceC1005020c9R
                public final void LIZIZ(C1021060cZJ entity, NearbyGeneralBubbleStruct dslStruct, AbstractC1007290cD6 reason) {
                    C1005950cAw c1005950cAw;
                    Integer numValueOf;
                    Intrinsics.checkNotNullParameter(entity, "entity");
                    Intrinsics.checkNotNullParameter(dslStruct, "dslStruct");
                    Intrinsics.checkNotNullParameter(reason, "reason");
                    Integer bubbleAction = dslStruct.getBubbleAction();
                    int value = NearbyGeneralBubbleAction.ACTION_SHOW_BUBBLE.getValue();
                    if (bubbleAction != null && bubbleAction.intValue() == value && dslStruct.getNotDotUndertake() != 1 && C1021550ca6.LIZ(entity)) {
                        Pair pairLJ = LJ(entity, dslStruct);
                        NearbyBubbleStruct nearbyBubbleStruct = (NearbyBubbleStruct) pairLJ.getFirst();
                        NearbyTabDotInfo nearbyTabDotInfo = (NearbyTabDotInfo) pairLJ.getSecond();
                        if ((reason instanceof C1005950cAw) && (c1005950cAw = (C1005950cAw) reason) != null && (numValueOf = Integer.valueOf(c1005950cAw.LIZIZ)) != null) {
                            if (numValueOf.intValue() == 3) {
                                NearbyGeneralBubbleStruct nearbyGeneralBubbleStruct = NearbyDotCacheManager.LIZ;
                                NearbyDotCacheManager.LIZJ(nearbyTabDotInfo.getNearbyGeneralBubble());
                            }
                            if (numValueOf.intValue() == 2 || numValueOf.intValue() == 3) {
                                C1004650c8q.LIZIZ(nearbyBubbleStruct, false, "reason_dot_not_show_for_frame");
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    C1004650c8q.LJII(dslStruct, entity.LJI instanceof C1013910cNm, reason);
                }

                @Override // X.InterfaceC1005020c9R
                public final void LIZLLL(C1021060cZJ entity, NearbyGeneralBubbleStruct dslStruct, AbstractC1005910cAs result) {
                    boolean z;
                    Intrinsics.checkNotNullParameter(entity, "entity");
                    Intrinsics.checkNotNullParameter(dslStruct, "dslStruct");
                    Intrinsics.checkNotNullParameter(result, "result");
                    Integer bubbleAction = dslStruct.getBubbleAction();
                    int value = NearbyGeneralBubbleAction.ACTION_SHOW_BUBBLE.getValue();
                    if (bubbleAction != null && bubbleAction.intValue() == value && dslStruct.getNotDotUndertake() != 1 && C1021550ca6.LIZ(entity)) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (entity.LJI instanceof C1013910cNm) {
                        Pair pairLJ = LJ(entity, dslStruct);
                        C1004650c8q.LJIIIIZZ((NearbyTabDotInfo) pairLJ.getSecond(), (NearbyBubbleStruct) pairLJ.getFirst(), dslStruct, true, result);
                        return;
                    }
                    if (z) {
                        Pair pairLJ2 = LJ(entity, dslStruct);
                        NearbyBubbleStruct nearbyBubbleStruct = (NearbyBubbleStruct) pairLJ2.getFirst();
                        NearbyTabDotInfo nearbyTabDotInfo = (NearbyTabDotInfo) pairLJ2.getSecond();
                        C1004650c8q.LIZ(nearbyTabDotInfo);
                        if ((result instanceof C1005900cAr) && ((C1005900cAr) result).LIZ == 1) {
                            nearbyTabDotInfo.setDotType(0);
                        }
                        NearbyPageType pageType = C1004650c8q.LIZLLL(dslStruct);
                        Intrinsics.checkNotNullParameter(pageType, "pageType");
                        if (dslStruct.getRebootRecoverDot() == 1) {
                            NearbyDotCacheManager.LIZIZ(pageType, dslStruct);
                        }
                        nearbyBubbleStruct.nearbyDotInfo = nearbyTabDotInfo;
                        C972480bIx c972480bIx = NewNearbyUndertakeManager.Companion;
                        NearbyPageType nearbyPageTypeLIZLLL = C1004650c8q.LIZLLL(dslStruct);
                        c972480bIx.getClass();
                        NewNearbyUndertakeManager newNearbyUndertakeManagerLIZ = C972480bIx.LIZ(nearbyPageTypeLIZLLL);
                        if (newNearbyUndertakeManagerLIZ != null) {
                            newNearbyUndertakeManagerLIZ.setUndertakeParams(nearbyBubbleStruct);
                        }
                        C1004650c8q.LIZIZ(nearbyBubbleStruct, true, null);
                        return;
                    }
                    Pair pairLJ3 = LJ(entity, dslStruct);
                    C1004650c8q.LJIIIIZZ((NearbyTabDotInfo) pairLJ3.getSecond(), (NearbyBubbleStruct) pairLJ3.getFirst(), dslStruct, false, result);
                    Object obj = C983070ba2.LIZ;
                    C983070ba2.LIZ(dslStruct.getFreqKeyArray());
                    NearbyGeneralBubbleManager nearbyGeneralBubbleManager = NearbyGeneralBubbleManager.LIZ;
                    PopViewManager.LIZ.getClass();
                    NearbyGeneralBubbleManager.LJJI(PopViewManager.LIZJ(), dslStruct, dslStruct.getExposeUploadType());
                }
            };
            public final C1004760c91 LJ = new C1004760c91();

            @Override // X.InterfaceC1021410cZs
            public final ClientEnableTabType LJIIZILJ() {
                return ClientEnableTabType.TOP_AND_BOTTOM_BAR;
            }

            @Override // X.InterfaceC1021410cZs
            public final String getTabId() {
                return this.LIZIZ;
            }

            @Override // X.InterfaceC1021410cZs
            public final void LIZ(C1021510ca2 data) {
                Intrinsics.checkNotNullParameter(data, "data");
            }

            @Override // X.InterfaceC1021410cZs
            public final boolean LJIIJ(AbstractC1021500ca1 trigger) {
                Intrinsics.checkNotNullParameter(trigger, "trigger");
                return false;
            }

            @Override // X.InterfaceC1021410cZs
            public final void LJIILIIL(C1021060cZJ entity) {
                Intrinsics.checkNotNullParameter(entity, "entity");
            }

            @Override // X.InterfaceC1021410cZs
            public final Map<String, String> LJI(C1021060cZJ entity) {
                Intrinsics.checkNotNullParameter(entity, "entity");
                return MapsKt__MapsKt.emptyMap();
            }

            @Override // X.InterfaceC1021410cZs
            public final Map<String, Object> LJIIIIZZ(C1006820cCL context) {
                Intrinsics.checkNotNullParameter(context, "context");
                return MapsKt__MapsKt.emptyMap();
            }

            public final InterfaceC1005020c9R LJIJI(C1021060cZJ c1021060cZJ) {
                InterfaceC1004960c9L interfaceC1004960c9L;
                InterfaceC1005020c9R interfaceC1005020c9RLIZIZ;
                C1013470cN4 c1013470cN4;
                MsgReachGlobalContext msgReachGlobalContextLIZ = C1007780cDt.LIZ(c1021060cZJ);
                InterfaceC1005380cA1 interfaceC1005380cA1 = null;
                if (msgReachGlobalContextLIZ != null && (c1013470cN4 = msgReachGlobalContextLIZ.LIZIZ) != null) {
                    interfaceC1005380cA1 = c1013470cN4.LJII;
                }
                if (!(interfaceC1005380cA1 instanceof InterfaceC1004960c9L) || (interfaceC1004960c9L = (InterfaceC1004960c9L) interfaceC1005380cA1) == null || (interfaceC1005020c9RLIZIZ = interfaceC1004960c9L.LIZIZ()) == null) {
                    return this.LIZLLL;
                }
                return interfaceC1005020c9RLIZIZ;
            }

            public final InterfaceC1005030c9S LJIJJ(C1021060cZJ c1021060cZJ) {
                InterfaceC1004960c9L interfaceC1004960c9L;
                InterfaceC1005030c9S interfaceC1005030c9SLJ;
                C1013470cN4 c1013470cN4;
                MsgReachGlobalContext msgReachGlobalContextLIZ = C1007780cDt.LIZ(c1021060cZJ);
                InterfaceC1005380cA1 interfaceC1005380cA1 = null;
                if (msgReachGlobalContextLIZ != null && (c1013470cN4 = msgReachGlobalContextLIZ.LIZIZ) != null) {
                    interfaceC1005380cA1 = c1013470cN4.LJII;
                }
                if (!(interfaceC1005380cA1 instanceof InterfaceC1004960c9L) || (interfaceC1004960c9L = (InterfaceC1004960c9L) interfaceC1005380cA1) == null || (interfaceC1005030c9SLJ = interfaceC1004960c9L.LJ()) == null) {
                    return this.LJ;
                }
                return interfaceC1005030c9SLJ;
            }

            @Override // X.InterfaceC1021410cZs
            public final boolean LJIILJJIL(C1021060cZJ entity) {
                Intrinsics.checkNotNullParameter(entity, "entity");
                NearbyGeneralBubbleStruct nearbyGeneralBubbleStructLIZ = C1004780c93.LIZ(entity);
                if (nearbyGeneralBubbleStructLIZ == null) {
                    return false;
                }
                String strLJIJ = entity.LJFF.LJIJ();
                if (Intrinsics.areEqual(strLJIJ, "bubble")) {
                    LJIJJ(entity).LIZLLL(nearbyGeneralBubbleStructLIZ);
                    return true;
                }
                Intrinsics.areEqual(strLJIJ, "badge");
                return false;
            }

            /* JADX WARN: Removed duplicated region for block: B:122:0x0259  */
            /* JADX WARN: Removed duplicated region for block: B:153:0x032a  */
            /* JADX WARN: Removed duplicated region for block: B:66:0x014c  */
            /* JADX WARN: Removed duplicated region for block: B:85:0x019e  */
            @Override // X.InterfaceC1021410cZs
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object LJIIIZ(X.C1021060cZJ r12) {
                /*
                    Method dump skipped, instructions count: 1214
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1004740c8z.LJIIIZ(X.0cZJ):java.lang.Object");
            }

            @Override // X.InterfaceC1021410cZs
            public final Map<String, Object> LIZLLL(C1021060cZJ entity, boolean z) {
                Intrinsics.checkNotNullParameter(entity, "entity");
                NearbyGeneralBubbleStruct nearbyGeneralBubbleStructLIZ = C1004780c93.LIZ(entity);
                String strLJIJ = entity.LJFF.LJIJ();
                if (Intrinsics.areEqual(strLJIJ, "bubble")) {
                    return C1004770c92.LIZIZ(nearbyGeneralBubbleStructLIZ);
                }
                if (Intrinsics.areEqual(strLJIJ, "badge")) {
                    return C1004770c92.LIZJ(nearbyGeneralBubbleStructLIZ, z, entity.LJI instanceof C1013910cNm);
                }
                return MapsKt__MapsKt.emptyMap();
            }

            @Override // X.InterfaceC1021410cZs
            public final void LJFF(C1021060cZJ entity, AbstractC1007290cD6 reason) {
                NearbyGeneralBubbleStruct nearbyGeneralBubbleStructLIZ;
                Intrinsics.checkNotNullParameter(entity, "entity");
                Intrinsics.checkNotNullParameter(reason, "reason");
                if ((!(reason instanceof C1005950cAw) && !(reason instanceof C1005960cAx)) || (nearbyGeneralBubbleStructLIZ = C1004780c93.LIZ(entity)) == null) {
                    return;
                }
                String strLJIJ = entity.LJFF.LJIJ();
                if (Intrinsics.areEqual(strLJIJ, "bubble")) {
                    LJIJJ(entity).LIZJ(entity, nearbyGeneralBubbleStructLIZ, reason);
                } else {
                    if (!Intrinsics.areEqual(strLJIJ, "badge")) {
                        return;
                    }
                    LJIJI(entity).LIZIZ(entity, nearbyGeneralBubbleStructLIZ, reason);
                }
            }

            @Override // X.InterfaceC1021410cZs
            public final void LJIIJJI(C1021060cZJ entity, AbstractC1005910cAs result) {
                Intrinsics.checkNotNullParameter(entity, "entity");
                Intrinsics.checkNotNullParameter(result, "result");
                NearbyGeneralBubbleStruct nearbyGeneralBubbleStructLIZ = C1004780c93.LIZ(entity);
                if (nearbyGeneralBubbleStructLIZ == null) {
                    return;
                }
                String strLJIJ = entity.LJFF.LJIJ();
                if (Intrinsics.areEqual(strLJIJ, "bubble")) {
                    LJIJJ(entity).LIZIZ(entity, nearbyGeneralBubbleStructLIZ);
                } else {
                    if (!Intrinsics.areEqual(strLJIJ, "badge")) {
                        return;
                    }
                    LJIJI(entity).LIZLLL(entity, nearbyGeneralBubbleStructLIZ, result);
                }
            }

            @Override // X.InterfaceC1021410cZs
            public final void LJIILL(C1013470cN4 c1013470cN4, Object mrContext) {
                InterfaceC1004960c9L interfaceC1004960c9L;
                NearbyGeneralBubbleStruct nearbyGeneralBubbleStructLIZLLL;
                Intrinsics.checkNotNullParameter(mrContext, "mrContext");
                InterfaceC1005380cA1 interfaceC1005380cA1 = null;
                if (c1013470cN4 != null) {
                    interfaceC1005380cA1 = c1013470cN4.LJII;
                }
                if ((interfaceC1005380cA1 instanceof InterfaceC1004960c9L) && (interfaceC1004960c9L = (InterfaceC1004960c9L) interfaceC1005380cA1) != null && (nearbyGeneralBubbleStructLIZLLL = interfaceC1004960c9L.LIZLLL()) != null) {
                    nearbyGeneralBubbleStructLIZLLL.setBlockStage(1);
                    LJIJJLI(c1013470cN4, interfaceC1004960c9L, "reason_msg_reach_request_intercepted");
                }
            }

            @Override // X.InterfaceC1021410cZs
            public final void LJIILLIIL(C1021060cZJ entity, DismissReason reason) {
                Intrinsics.checkNotNullParameter(entity, "entity");
                Intrinsics.checkNotNullParameter(reason, "reason");
                NearbyGeneralBubbleStruct nearbyGeneralBubbleStructLIZ = C1004780c93.LIZ(entity);
                if (nearbyGeneralBubbleStructLIZ == null) {
                    return;
                }
                String strLJIJ = entity.LJFF.LJIJ();
                if (Intrinsics.areEqual(strLJIJ, "bubble")) {
                    LJIJJ(entity).LIZ(entity, nearbyGeneralBubbleStructLIZ, reason);
                } else {
                    if (!Intrinsics.areEqual(strLJIJ, "badge")) {
                        return;
                    }
                    LJIJI(entity).LIZ(entity, nearbyGeneralBubbleStructLIZ);
                }
            }

            @Override // X.InterfaceC1021410cZs
            public final void LJIJ(C1021060cZJ entity, int i) {
                Intrinsics.checkNotNullParameter(entity, "entity");
                NearbyGeneralBubbleStruct nearbyGeneralBubbleStructLIZ = C1004780c93.LIZ(entity);
                if (nearbyGeneralBubbleStructLIZ == null) {
                    return;
                }
                String strLJIJ = entity.LJFF.LJIJ();
                if (!Intrinsics.areEqual(strLJIJ, "bubble") && Intrinsics.areEqual(strLJIJ, "badge")) {
                    LJIJI(entity).LIZJ(entity, nearbyGeneralBubbleStructLIZ, i);
                }
            }

            @Override // X.InterfaceC1021410cZs
            public final String LIZIZ(AbstractC1021500ca1 trigger, C964830b6c params) {
                Intrinsics.checkNotNullParameter(trigger, "trigger");
                Intrinsics.checkNotNullParameter(params, "params");
                String strLIZJ = params.LIZJ();
                if (Intrinsics.areEqual(strLIZJ, "badge")) {
                    if (AnonymousClass0184.LIZ == 0) {
                        if (!C1004880c9D.LIZLLL(this.LIZ)) {
                            return "dot common frequency failed";
                        }
                        return null;
                    }
                    return "badge reverse";
                }
                if (Intrinsics.areEqual(strLIZJ, "bubble")) {
                    if (AnonymousClass0184.LIZ == 2) {
                        return "bubble reverse";
                    }
                    if (!C1004880c9D.LIZJ(this.LIZ)) {
                        return "bubble common frequency failed";
                    }
                    return null;
                }
                return null;
            }

            @Override // X.InterfaceC1021410cZs
            public final Map<String, Object> LIZJ(C1021350cZm component, C1013470cN4 c1013470cN4) {
                InterfaceC1005380cA1 interfaceC1005380cA1;
                InterfaceC1004960c9L interfaceC1004960c9L;
                Object obj;
                NearbyGeneralBubbleStruct nearbyGeneralBubbleStructLIZLLL;
                String strOptString;
                String str;
                String source;
                int i;
                String bubbleId;
                String migrateExtra;
                Intrinsics.checkNotNullParameter(component, "component");
                Object obj2 = null;
                if (c1013470cN4 != null) {
                    interfaceC1005380cA1 = c1013470cN4.LJII;
                } else {
                    interfaceC1005380cA1 = null;
                }
                if (interfaceC1005380cA1 instanceof InterfaceC1004960c9L) {
                    interfaceC1004960c9L = (InterfaceC1004960c9L) interfaceC1005380cA1;
                } else {
                    interfaceC1004960c9L = null;
                }
                if (interfaceC1004960c9L == null || (nearbyGeneralBubbleStructLIZLLL = interfaceC1004960c9L.LIZLLL()) == null) {
                    try {
                        String strLJ = component.LJ();
                        if (strLJ != null) {
                            strOptString = new JSONObject(strLJ).optString("dsl");
                        } else {
                            strOptString = null;
                        }
                        NearbyGeneralBubbleStruct nearbyGeneralBubbleStruct = (NearbyGeneralBubbleStruct) C1005190c9i.LIZ().fromJson(strOptString, NearbyGeneralBubbleStruct.class);
                        if (c1013470cN4 != null && (str = c1013470cN4.LJIIIZ) != null && nearbyGeneralBubbleStruct != null) {
                            nearbyGeneralBubbleStruct.setSource(str);
                        }
                        Result.m1866constructorimpl(nearbyGeneralBubbleStruct);
                        obj = nearbyGeneralBubbleStruct;
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.not1.bot34.GroupBuyMsgReachClient", "getDslStruct", "java/lang/Throwable", ProfileManager.VERSION);
                        Object objCreateFailure = ResultKt.createFailure(th);
                        Result.m1866constructorimpl(objCreateFailure);
                        obj = objCreateFailure;
                    }
                    if (!Result.m1872isFailureimpl(obj)) {
                        obj2 = obj;
                    }
                    nearbyGeneralBubbleStructLIZLLL = (NearbyGeneralBubbleStruct) obj2;
                }
                boolean zAreEqual = Intrinsics.areEqual(component.LJIJ(), "badge");
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                if (nearbyGeneralBubbleStructLIZLLL == null || (source = nearbyGeneralBubbleStructLIZLLL.getSource()) == null) {
                    source = "unknown";
                }
                linkedHashMap.put("biz_source", source);
                if (C1004770c92.LIZ(nearbyGeneralBubbleStructLIZLLL) && zAreEqual) {
                    i = 1;
                } else {
                    i = 0;
                }
                linkedHashMap.put("from_undertake", Integer.valueOf(i));
                linkedHashMap.put("has_undertake_dot", Integer.valueOf(C1004770c92.LIZ(nearbyGeneralBubbleStructLIZLLL) ? 1 : 0));
                String str2 = "";
                if (nearbyGeneralBubbleStructLIZLLL == null || (bubbleId = nearbyGeneralBubbleStructLIZLLL.getBubbleId()) == null) {
                    bubbleId = "";
                }
                linkedHashMap.put("groupon_bubble_id", bubbleId);
                if (nearbyGeneralBubbleStructLIZLLL != null && (migrateExtra = nearbyGeneralBubbleStructLIZLLL.getMigrateExtra()) != null) {
                    str2 = migrateExtra;
                }
                linkedHashMap.put("migrate_extra", str2);
                return linkedHashMap;
            }

            @Override // X.InterfaceC1021410cZs
            public final void LJ(C1021060cZJ oldEntity, C1021060cZJ newEntity, AbstractC1005910cAs result) {
                Intrinsics.checkNotNullParameter(oldEntity, "oldEntity");
                Intrinsics.checkNotNullParameter(newEntity, "newEntity");
                Intrinsics.checkNotNullParameter(result, "result");
                NearbyGeneralBubbleStruct nearbyGeneralBubbleStructLIZ = C1004780c93.LIZ(newEntity);
                if (nearbyGeneralBubbleStructLIZ == null) {
                    return;
                }
                String strLJIJ = newEntity.LJFF.LJIJ();
                if (Intrinsics.areEqual(strLJIJ, "bubble")) {
                    LJIJJ(newEntity).LIZIZ(newEntity, nearbyGeneralBubbleStructLIZ);
                } else {
                    if (!Intrinsics.areEqual(strLJIJ, "badge")) {
                        return;
                    }
                    LJIJI(newEntity).LIZLLL(newEntity, nearbyGeneralBubbleStructLIZ, result);
                }
            }

            @Override // X.InterfaceC1021410cZs
            public final void LJIIL(List<String> fetchTabs, C1013470cN4 c1013470cN4, Object mrContext) {
                InterfaceC1004960c9L interfaceC1004960c9L;
                Intrinsics.checkNotNullParameter(fetchTabs, "fetchTabs");
                Intrinsics.checkNotNullParameter(mrContext, "mrContext");
                InterfaceC1005380cA1 interfaceC1005380cA1 = null;
                if (c1013470cN4 != null) {
                    interfaceC1005380cA1 = c1013470cN4.LJII;
                }
                if ((interfaceC1005380cA1 instanceof InterfaceC1004960c9L) && (interfaceC1004960c9L = (InterfaceC1004960c9L) interfaceC1005380cA1) != null) {
                    NearbyGeneralBubbleStruct nearbyGeneralBubbleStructLIZLLL = interfaceC1004960c9L.LIZLLL();
                    if (nearbyGeneralBubbleStructLIZLLL != null) {
                        nearbyGeneralBubbleStructLIZLLL.setBlockStage(2);
                    }
                    if (!fetchTabs.contains("homepage_groupon")) {
                        LJIJJLI(c1013470cN4, interfaceC1004960c9L, "reason_msg_reach_request_empty");
                    }
                }
            }

            public static void LJIJJLI(C1013470cN4 c1013470cN4, InterfaceC1004960c9L interfaceC1004960c9L, String str) {
                Object obj;
                Map<String, Object> map = c1013470cN4.LIZJ;
                if (map != null) {
                    obj = map.get("groupon_component_type");
                } else {
                    obj = null;
                }
                NearbyBubbleStruct nearbyBubbleStructLIZ = interfaceC1004960c9L.LIZ();
                NearbyGeneralBubbleStruct nearbyGeneralBubbleStructLIZLLL = interfaceC1004960c9L.LIZLLL();
                if (nearbyGeneralBubbleStructLIZLLL == null) {
                    return;
                }
                int iIntValue = 0;
                if (Intrinsics.areEqual(obj, "bubble")) {
                    C1004650c8q.LJ(nearbyBubbleStructLIZ, nearbyGeneralBubbleStructLIZLLL, false, str);
                    return;
                }
                if (!Intrinsics.areEqual(obj, "badge")) {
                    return;
                }
                NearbyGeneralDotManager nearbyGeneralDotManager = NearbyGeneralDotManager.a;
                Integer type = nearbyGeneralBubbleStructLIZLLL.getType();
                if (type != null) {
                    iIntValue = type.intValue();
                }
                boolean zIsRebootDot = nearbyGeneralBubbleStructLIZLLL.isRebootDot();
                int attribute = nearbyGeneralBubbleStructLIZLLL.getAttribute();
                nearbyGeneralDotManager.getClass();
                NearbyGeneralDotManager.LJ(iIntValue, false, str, zIsRebootDot, attribute, nearbyGeneralBubbleStructLIZLLL);
            }

            @Override // X.InterfaceC1021410cZs
            public final void LJII(C1021060cZJ entity, int i, C1021070cZK blocked) {
                NearbyGeneralBubbleStruct nearbyGeneralBubbleStructLIZ;
                int iIntValue;
                NearbyGeneralBubbleStruct nearbyGeneralBubbleStructLIZ2;
                int iIntValue2;
                Intrinsics.checkNotNullParameter(entity, "entity");
                Intrinsics.checkNotNullParameter(blocked, "blocked");
                switch (i) {
                    case 12:
                    case 13:
                    case 14:
                        break;
                    default:
                        if (C1021550ca6.LIZ(entity) && (nearbyGeneralBubbleStructLIZ2 = C1004780c93.LIZ(entity)) != null) {
                            NearbyGeneralDotManager nearbyGeneralDotManager = NearbyGeneralDotManager.a;
                            Integer type = nearbyGeneralBubbleStructLIZ2.getType();
                            if (type != null) {
                                iIntValue2 = type.intValue();
                            } else {
                                iIntValue2 = 0;
                            }
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("reason_msg_reach_framework_blocked_");
                            sb.append(i);
                            String strRelease = StringBuilderCache.release(sb);
                            boolean zIsRebootDot = nearbyGeneralBubbleStructLIZ2.isRebootDot();
                            int attribute = nearbyGeneralBubbleStructLIZ2.getAttribute();
                            nearbyGeneralDotManager.getClass();
                            NearbyGeneralDotManager.LJ(iIntValue2, false, strRelease, zIsRebootDot, attribute, nearbyGeneralBubbleStructLIZ2);
                        }
                        if (C1021550ca6.LIZIZ(entity) && (nearbyGeneralBubbleStructLIZ = C1004780c93.LIZ(entity)) != null) {
                            C1004930c9I c1004930c9I = new C1004930c9I();
                            Integer type2 = nearbyGeneralBubbleStructLIZ.getType();
                            if (type2 != null) {
                                iIntValue = type2.intValue();
                            } else {
                                iIntValue = -1;
                            }
                            c1004930c9I.LIZ = iIntValue;
                            c1004930c9I.LIZIZ = false;
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("reason_msg_reach_framework_blocked_");
                            sb2.append(i);
                            c1004930c9I.LIZJ = StringBuilderCache.release(sb2);
                            c1004930c9I.LJFF = Integer.valueOf(nearbyGeneralBubbleStructLIZ.getAttribute());
                            c1004930c9I.LJIIIZ = nearbyGeneralBubbleStructLIZ;
                            C1004750c90.LIZIZ(c1004930c9I.LIZ());
                            break;
                        }
                        break;
                }
            }
        };
    }
}
