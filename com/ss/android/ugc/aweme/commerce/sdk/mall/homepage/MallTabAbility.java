package com.ss.android.ugc.aweme.commerce.sdk.mall.homepage;

import X.AbstractC1022410cbU;
import X.C0OEE;
import X.C1022180cb7;
import X.C1022190cb8;
import X.C1D5G;
import X.C2306601FAh;
import X.C2306731FAu;
import X.C2306751FAw;
import X.C2306761FAx;
import X.C594960NFb;
import X.C595150NFu;
import X.InterfaceC1005100c9Z;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xbridge.event.Event;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility;
import com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.commerce.sdk.mall.homepage.MallTabAbility;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.homepage.bubble.ability.listener.FailType;
import com.ss.android.ugc.aweme.main.IMainActivity;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS59S2100000_50;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class MallTabAbility {
    public static C595150NFu LIZ;
    public static final C2306601FAh LIZIZ = new C2306601FAh();
    public static String LIZJ;
    public static C594960NFb LIZLLL;

    /* JADX WARN: Removed duplicated region for block: B:32:0x004c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZIZ(int r5) {
        /*
            r0 = 0
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
            java.lang.Integer r0 = X.C0NA8.LIZIZ()     // Catch: java.lang.Exception -> L65
            if (r0 == 0) goto L12
            int r0 = r0.intValue()     // Catch: java.lang.Exception -> L65
            if (r0 != 0) goto L12
            return
        L12:
            X.C0NA8.LIZJ(r1)     // Catch: java.lang.Exception -> L65
            X.0NFu r0 = com.ss.android.ugc.aweme.commerce.sdk.mall.homepage.MallTabAbility.LIZ     // Catch: java.lang.Exception -> L65
            r4 = 2
            java.lang.String r3 = ""
            if (r0 == 0) goto L4c
            java.lang.Integer r0 = r0.LIZLLL     // Catch: java.lang.Exception -> L65
            if (r0 == 0) goto L4c
            int r1 = r0.intValue()     // Catch: java.lang.Exception -> L65
            r0 = 1
            if (r1 == r0) goto L48
            if (r1 == r4) goto L37
            r0 = 3
            if (r1 != r0) goto L4c
            java.lang.String r2 = "text"
            X.0NFu r0 = com.ss.android.ugc.aweme.commerce.sdk.mall.homepage.MallTabAbility.LIZ     // Catch: java.lang.Exception -> L65
            if (r0 == 0) goto L4a
            java.lang.String r1 = r0.LIZJ     // Catch: java.lang.Exception -> L65
            if (r1 != 0) goto L4e
            goto L4a
        L37:
            java.lang.String r2 = "number"
            X.0NFu r0 = com.ss.android.ugc.aweme.commerce.sdk.mall.homepage.MallTabAbility.LIZ     // Catch: java.lang.Exception -> L65
            if (r0 == 0) goto L4a
            java.lang.Integer r0 = r0.LIZIZ     // Catch: java.lang.Exception -> L65
            if (r0 == 0) goto L4a
            java.lang.String r1 = r0.toString()     // Catch: java.lang.Exception -> L65
            if (r1 != 0) goto L4e
            goto L4a
        L48:
            java.lang.String r2 = "red_dot"
        L4a:
            r1 = r3
            goto L4e
        L4c:
            r2 = r3
            r1 = r3
        L4e:
            X.0NFu r0 = com.ss.android.ugc.aweme.commerce.sdk.mall.homepage.MallTabAbility.LIZ     // Catch: java.lang.Exception -> L65
            if (r0 == 0) goto L57
            java.lang.String r0 = r0.LJ     // Catch: java.lang.Exception -> L65
            if (r0 == 0) goto L57
            r3 = r0
        L57:
            X.C2306731FAu.LJFF(r3, r2, r1)     // Catch: java.lang.Exception -> L65
            if (r5 != r4) goto L5f
            r0 = 0
            com.ss.android.ugc.aweme.commerce.sdk.mall.homepage.MallTabAbility.LIZ = r0     // Catch: java.lang.Exception -> L65
        L5f:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: java.lang.Exception -> L65
            kotlin.Result.m1866constructorimpl(r0)     // Catch: java.lang.Exception -> L65
            return
        L65:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.com2.sd.ma.ho.mal6"
            java.lang.String r0 = "hiredpoi1orbad"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            com.bytedance.services.apm.api.EnsureManager.ensureNotReachHere(r4)
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commerce.sdk.mall.homepage.MallTabAbility.LIZIZ(int):void");
    }

    public static void LIZJ(C2306751FAw request) {
        boolean z;
        String str;
        Intrinsics.checkNotNullParameter(request, "request");
        try {
            String strValueOf = request.LIZIZ;
            if (strValueOf != null) {
                z = true;
            } else {
                z = false;
            }
            Integer num = request.LIZ;
            if (z) {
                str = "text";
                if (strValueOf == null) {
                    strValueOf = "";
                }
            } else if (num != null && num.intValue() > 0) {
                str = "number";
                strValueOf = num.toString();
            } else {
                str = "red_dot";
                strValueOf = String.valueOf(num);
            }
            if (request.LJIIIZ) {
                C2306731FAu.LJI(request, str, strValueOf);
            }
            String strLIZ = request.LIZ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("MallTabAbility try to show badge, ");
            sb.append(strLIZ);
            ALog.i("mall_message", StringBuilderCache.release(sb));
            ALambdaS59S2100000_50 aLambdaS59S2100000_50 = new ALambdaS59S2100000_50(request, str, strValueOf, 2);
            if (!z) {
                Integer num2 = request.LIZ;
                String bizId = request.LIZLLL;
                String componentId = request.LIZJ;
                Intrinsics.checkNotNullParameter(bizId, "bizId");
                Intrinsics.checkNotNullParameter(componentId, "componentId");
                if (C0OEE.LIZ()) {
                    IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
                    if (bottomTabAbility != null) {
                        bottomTabAbility.showRedPoint("homepage_mall", num2, bizId, componentId, aLambdaS59S2100000_50, null, null, null);
                    }
                } else {
                    ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
                    if (topTabAbility != null) {
                        topTabAbility.showRedPoint("homepage_mall", num2, bizId, componentId, aLambdaS59S2100000_50, null, null, null);
                    }
                }
            } else {
                String str2 = request.LIZIZ;
                String bizId2 = request.LIZLLL;
                String componentId2 = request.LIZJ;
                Intrinsics.checkNotNullParameter(bizId2, "bizId");
                Intrinsics.checkNotNullParameter(componentId2, "componentId");
                if (C0OEE.LIZ()) {
                    IHomeBottomTabAbility bottomTabAbility2 = EzHomePage.getBottomTabAbility();
                    if (bottomTabAbility2 != null) {
                        bottomTabAbility2.showBadgeText("homepage_mall", str2, bizId2, componentId2, aLambdaS59S2100000_50, null, null, null);
                    }
                } else {
                    ITopTabAbility topTabAbility2 = EzHomePage.getTopTabAbility();
                    if (topTabAbility2 != null) {
                        topTabAbility2.showBadgeText("homepage_mall", str2, bizId2, componentId2, aLambdaS59S2100000_50, null, null, null);
                    }
                }
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.ma.ho.mal6", "sbad", "java/lang/Exception", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere(e);
            Result.m1866constructorimpl(ResultKt.createFailure(e));
        }
    }

    public static void LIZLLL(final C2306761FAx request) {
        Unit unit;
        Intrinsics.checkNotNullParameter(request, "request");
        try {
            String strLIZ = request.LIZ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("bubbleId=");
            sb.append(request.LIZ.hashCode());
            sb.append(", requestId=");
            sb.append(request.LJI);
            final String strRelease = StringBuilderCache.release(sb);
            ALog.i("mall_message", "MallTabAbility try to show bubble, mainActivityAtTop=" + (ActivityStack.getTopActivity() instanceof IMainActivity) + ", isAppBackGround=" + ActivityStack.isAppBackGround() + ", " + strLIZ);
            InterfaceC1005100c9Z interfaceC1005100c9Z = new InterfaceC1005100c9Z() { // from class: X.1FAv
                @Override // X.InterfaceC1005100c9Z
                public final void LIZ() {
                    InterfaceC1005100c9Z interfaceC1005100c9Z2 = request.LIZJ;
                    if (interfaceC1005100c9Z2 != null) {
                        interfaceC1005100c9Z2.LIZ();
                    }
                    C2306761FAx showRequest = request;
                    Intrinsics.checkNotNullParameter(showRequest, "showRequest");
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    linkedHashMap.put("EVENT_ORIGIN_FEATURE", "TMEAI");
                    linkedHashMap.put("source", showRequest.LJFF.getSource());
                    linkedHashMap.putAll(C2306731FAu.LIZ(showRequest.LIZ));
                    linkedHashMap.put("compensation_source", showRequest.LIZLLL.getSource());
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("ecom_mall_click_bubble", linkedHashMap, "com.ss.android.ugc.aweme.commerce.sdk.mall.homepage.MallTabMobHelper", "com.ss.android.ugc.aweme.commerce.sdk.mall.homepage.MallTabMobHelper", "reportMallBubbleClick", "(Lcom/ss/android/ugc/aweme/commerce/mall/homepage/model/BubbleShowRequest;)V", "0");
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("MallTabAbility on click bubble, ");
                    sb2.append(strRelease);
                    ALog.i("mall_message", StringBuilderCache.release(sb2));
                }

                @Override // X.InterfaceC1005100c9Z
                public final void onDismiss() {
                    InterfaceC1005100c9Z interfaceC1005100c9Z2 = request.LIZJ;
                    if (interfaceC1005100c9Z2 != null) {
                        interfaceC1005100c9Z2.onDismiss();
                    }
                    C2306761FAx showRequest = request;
                    Intrinsics.checkNotNullParameter(showRequest, "showRequest");
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    linkedHashMap.put("EVENT_ORIGIN_FEATURE", "TMEAI");
                    linkedHashMap.put("source", showRequest.LJFF.getSource());
                    linkedHashMap.put(MiPushCommandMessage.KEY_REASON, "");
                    linkedHashMap.putAll(C2306731FAu.LIZ(showRequest.LIZ));
                    linkedHashMap.put("compensation_source", showRequest.LIZLLL.getSource());
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("ecom_mall_dismiss_bubble", linkedHashMap, "com.ss.android.ugc.aweme.commerce.sdk.mall.homepage.MallTabMobHelper", "com.ss.android.ugc.aweme.commerce.sdk.mall.homepage.MallTabMobHelper", "reportMallBubbleDismiss", "(Lcom/ss/android/ugc/aweme/commerce/mall/homepage/model/BubbleShowRequest;)V", "0");
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("MallTabAbility bubble dismiss, ");
                    sb2.append(strRelease);
                    ALog.i("mall_message", StringBuilderCache.release(sb2));
                }

                @Override // X.InterfaceC1005100c9Z
                public final void onShow() {
                    String str;
                    InterfaceC1005100c9Z interfaceC1005100c9Z2 = request.LIZJ;
                    if (interfaceC1005100c9Z2 != null) {
                        interfaceC1005100c9Z2.onShow();
                    }
                    MallTabAbility.LIZLLL = new C594960NFb(request.LIZ, System.currentTimeMillis());
                    C2306761FAx showRequest = request;
                    Intrinsics.checkNotNullParameter(showRequest, "showRequest");
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    linkedHashMap.put("EVENT_ORIGIN_FEATURE", "TMEAI");
                    linkedHashMap.put("source", showRequest.LJFF.getSource());
                    linkedHashMap.putAll(C2306731FAu.LIZ(showRequest.LIZ));
                    linkedHashMap.put("compensation_source", showRequest.LIZLLL.getSource());
                    String launchCctId = showRequest.LIZ.getLaunchCctId();
                    if (launchCctId != null) {
                        linkedHashMap.put("notice_label_launch_id", launchCctId);
                    }
                    if (C0OEE.LIZ()) {
                        str = "bottom";
                    } else {
                        str = "top";
                    }
                    linkedHashMap.put("xtab_position", str);
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("ecom_mall_did_show_bubble", linkedHashMap, "com.ss.android.ugc.aweme.commerce.sdk.mall.homepage.MallTabMobHelper", "com.ss.android.ugc.aweme.commerce.sdk.mall.homepage.MallTabMobHelper", "reportMallBubbleDidShow", "(Lcom/ss/android/ugc/aweme/commerce/mall/homepage/model/BubbleShowRequest;)V", "0");
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("MallTabAbility show bubble success, ");
                    sb2.append(strRelease);
                    ALog.i("mall_message", StringBuilderCache.release(sb2));
                }

                @Override // X.InterfaceC1005100c9Z
                public final void onFail(String failMessage) {
                    Intrinsics.checkNotNullParameter(failMessage, "failMessage");
                    InterfaceC1005100c9Z interfaceC1005100c9Z2 = request.LIZJ;
                    if (interfaceC1005100c9Z2 != null) {
                        interfaceC1005100c9Z2.onFail(failMessage);
                    }
                    if (Intrinsics.areEqual(failMessage, FailType.TAB_IS_HIDE.getMessage())) {
                        final C2306601FAh c2306601FAh = MallTabAbility.LIZIZ;
                        final C2306761FAx request2 = request;
                        c2306601FAh.getClass();
                        Intrinsics.checkNotNullParameter(request2, "request");
                        if (request2.LJ != null) {
                            ThreadUtils.LIZIZ(new Runnable() { // from class: X.1FAg
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    int iIntValue;
                                    C2306601FAh c2306601FAh2 = c2306601FAh;
                                    C2306761FAx c2306761FAx = request2;
                                    try {
                                        c2306601FAh2.getClass();
                                        if (C2306601FAh.LIZLLL(c2306761FAx)) {
                                            StringBuilder sb2 = new StringBuilder();
                                            sb2.append(c2306761FAx.LIZ.getMsgType());
                                            sb2.append('_');
                                            sb2.append(c2306761FAx.LIZ.getMsgSubType());
                                            Integer num = (Integer) ((LinkedHashMap) c2306601FAh2.d).get(sb2.toString());
                                            if (num != null) {
                                                iIntValue = num.intValue();
                                            } else {
                                                iIntValue = UserPublishActiveness.INVALID_VALUE;
                                            }
                                            c2306761FAx.LJII = iIntValue;
                                            ((ArrayList) c2306601FAh2.c).add(c2306761FAx);
                                        }
                                        Result.m1866constructorimpl(Unit.INSTANCE);
                                    } catch (Exception e) {
                                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.ma.ho.BubbleBadgeCompensator$addCompensableBubble$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                                        EnsureManager.ensureNotReachHere(e);
                                        Result.m1866constructorimpl(ResultKt.createFailure(e));
                                    }
                                }
                            });
                        }
                    }
                    C2306761FAx showRequest = request;
                    Intrinsics.checkNotNullParameter(showRequest, "showRequest");
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    linkedHashMap.put("EVENT_ORIGIN_FEATURE", "TMEAI");
                    linkedHashMap.put("source", showRequest.LJFF.getSource());
                    linkedHashMap.putAll(C2306731FAu.LIZ(showRequest.LIZ));
                    linkedHashMap.put(MiPushCommandMessage.KEY_REASON, failMessage);
                    linkedHashMap.put("compensation_source", showRequest.LIZLLL.getSource());
                    linkedHashMap.put("interceptor", "main_framework");
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("ecom_mall_fail_show_bubble", linkedHashMap, "com.ss.android.ugc.aweme.commerce.sdk.mall.homepage.MallTabMobHelper", "com.ss.android.ugc.aweme.commerce.sdk.mall.homepage.MallTabMobHelper", "reportMallBubbleFailShow", "(Lcom/ss/android/ugc/aweme/commerce/mall/homepage/model/BubbleShowRequest;Ljava/lang/String;Ljava/lang/String;)V", "0");
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("MallTabAbility show bubble fail, reason=");
                    sb2.append(failMessage);
                    sb2.append(", ");
                    sb2.append(strRelease);
                    ALog.i("mall_message", StringBuilderCache.release(sb2));
                }
            };
            C1D5G mPFHomeTabBubbleAbility = EzHomePage.getMPFHomeTabBubbleAbility();
            if (mPFHomeTabBubbleAbility != null) {
                mPFHomeTabBubbleAbility.Cb0(request.LIZIZ, interfaceC1005100c9Z);
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            Result.m1866constructorimpl(unit);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.ma.ho.mal6", "sbub", "java/lang/Exception", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere(e);
            Result.m1866constructorimpl(ResultKt.createFailure(e));
        }
    }

    public static void LIZ(boolean z, final String bubbleComponentID, String bubbleIcon, String bubbleText, int i, final Function0 onSuccess, final Function1 onFail) {
        boolean z2;
        AbstractC1022410cbU c1022180cb7;
        Intrinsics.checkNotNullParameter(bubbleComponentID, "bubbleComponentID");
        Intrinsics.checkNotNullParameter(bubbleIcon, "bubbleIcon");
        Intrinsics.checkNotNullParameter(bubbleText, "bubbleText");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onFail, "onFail");
        final C1D5G mPFHomeTabBubbleAbility = EzHomePage.getMPFHomeTabBubbleAbility();
        if (mPFHomeTabBubbleAbility == null) {
            return;
        }
        if (!z) {
            mPFHomeTabBubbleAbility.Bh1("homepage_mall");
            return;
        }
        if (bubbleIcon.length() > 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            c1022180cb7 = new C1022190cb8("homepage_mall", i, null, bubbleIcon, null, bubbleText, 20);
            c1022180cb7.LIZIZ = bubbleComponentID;
            c1022180cb7.LIZLLL = false;
        } else {
            c1022180cb7 = new C1022180cb7("homepage_mall", bubbleText, 5);
            c1022180cb7.LIZIZ = bubbleComponentID;
            c1022180cb7.LIZJ = i;
            c1022180cb7.LIZLLL = false;
        }
        mPFHomeTabBubbleAbility.Cb0(c1022180cb7, new InterfaceC1005100c9Z() { // from class: X.0cTk
            @Override // X.InterfaceC1005100c9Z
            public final void LIZ() {
                mPFHomeTabBubbleAbility.Bh1("homepage_mall");
            }

            @Override // X.InterfaceC1005100c9Z
            public final void onShow() {
                onSuccess.invoke();
            }

            @Override // X.InterfaceC1005100c9Z
            public final void onDismiss() {
                Event event = new Event("ec.event.mallTabBubbleDismissed", System.currentTimeMillis(), null);
                event.setMapParams(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("bubbleComponentID", bubbleComponentID)));
                EventCenter.enqueueEvent(event);
            }

            @Override // X.InterfaceC1005100c9Z
            public final void onFail(String failMessage) {
                Intrinsics.checkNotNullParameter(failMessage, "failMessage");
                onFail.invoke(failMessage);
            }
        });
    }
}
