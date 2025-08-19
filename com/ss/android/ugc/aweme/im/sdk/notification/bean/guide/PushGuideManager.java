package com.ss.android.ugc.aweme.im.sdk.notification.bean.guide;

import X.C01P0;
import X.C03DK;
import X.C0HDD;
import X.C14UL;
import X.C15IB;
import X.C15IC;
import X.C15KC;
import X.C15KD;
import X.C1740710vI2;
import X.C1747360vSl;
import X.C1754050vdY;
import X.C1754270vdu;
import X.C1848800y6N;
import X.C1849320y7D;
import X.C1866710yZG;
import X.C20536115Hg;
import X.C20536515Hk;
import X.C447300HZd;
import X.C555440Ljf;
import X.C559630LqQ;
import Y.AConsumerS99S0100000_12;
import Y.AFunctionS445S0100000_12;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.TextUtils;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.push.PushBody;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.view.SimpleDraweeView;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.im.sdk.common.FrescoLoadParams;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.PushGuideManager;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.service.experiment.ImPushGuideUnificationExp;
import com.ss.android.ugc.aweme.im.service.experiment.PushGuideReverseExperiment;
import com.ss.android.ugc.aweme.im.service.openpush.DefaultIMOpenPushService;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.awemepushapi.BannerStruct;
import com.ss.android.ugc.awemepushapi.PushGuideSelection;
import com.ss.android.ugc.route_monitor.impl.route_out.control.RouteOutCertDataHelper;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.AFLambdaS377S0000000_19;
import kotlin.jvm.internal.AFLambdaS401S0000000_42;
import kotlin.jvm.internal.ALambdaS485S0200000_12;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes38.dex */
public final class PushGuideManager {
    public static PushGuide LIZIZ;
    public static LifecycleOwner LIZJ;
    public static C1747360vSl LIZLLL;
    public static List<Long> LJFF;
    public static final PushGuideManager LIZ = new PushGuideManager();
    public static final HashMap<String, Boolean> LJ = new LinkedHashMap();
    public static final C20536115Hg LJI = new C20536115Hg();

    public static void LJIILLIIL() {
        Lifecycle lifecycle;
        C1747360vSl c1747360vSl = LIZLLL;
        if (c1747360vSl != null) {
            LifecycleOwner lifecycleOwner = LIZJ;
            if (lifecycleOwner != null && (lifecycle = lifecycleOwner.getLifecycle()) != null) {
                lifecycle.removeObserver(c1747360vSl);
            }
            LIZJ = null;
        }
    }

    public static void LJI(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        LJ.put(key, Boolean.FALSE);
    }

    public static PushGuide LJIIJ(String enterFrom) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        return C1754270vdu.LJII().LIZIZ(enterFrom);
    }

    public static void LJIJJ(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        LJ.put(key, Boolean.TRUE);
    }

    public static boolean LJIIL(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        Boolean bool = LJ.get(key);
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public final boolean LIZJ(String enterFrom) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        PushGuideScene pushGuideScene = PushGuideScene.DEFAULT;
        getClass();
        return LIZLLL(enterFrom, true, pushGuideScene, false);
    }

    public static boolean LJFF(String enterFrom) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        if (!LIZIZ(false)) {
            return false;
        }
        if (Intrinsics.areEqual(enterFrom, "homepage_familiar") && ImPushGuideUnificationExp.LIZ()) {
            PushGuide pushGuideLJIIJ = LJIIJ(enterFrom);
            if (pushGuideLJIIJ == null) {
                return false;
            }
            return pushGuideLJIIJ.LIZ(enterFrom);
        }
        return true;
    }

    public static void LIZ(Long l) {
        String strLJIIJJI;
        if (l != null) {
            l.longValue();
            C1754050vdY c1754050vdYLJ = C1754050vdY.LJ();
            long jLongValue = l.longValue();
            ArrayList<Long> arrayListLJIILJJIL = c1754050vdYLJ.LJIILJJIL();
            if (!arrayListLJIILJJIL.contains(Long.valueOf(jLongValue))) {
                arrayListLJIILJJIL.add(Long.valueOf(jLongValue));
                try {
                    if (arrayListLJIILJJIL.size() > 30) {
                        arrayListLJIILJJIL.remove(0);
                    }
                    strLJIIJJI = GsonUtil.LJIIJJI(arrayListLJIILJJIL);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.ut.ims", "sto1filpusnomsid", "java/lang/Exception", ProfileManager.VERSION);
                    C559630LqQ.LJ(e);
                    strLJIIJJI = null;
                }
                c1754050vdYLJ.LIZIZ.storeString("filter_push_notify_msg_queue", strLJIIJJI);
            }
            LJFF = arrayListLJIILJJIL;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("addFilteredMsgId: ");
            sb.append(l);
            IMLog.i(StringBuilderCache.release(sb));
        }
    }

    public static boolean LIZIZ(boolean z) {
        boolean z2;
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        if (platformAbility.getSecurityCompliance().isTeenModeON() || !platformAbility.getAccount().isLogin()) {
            return false;
        }
        if (z && !DefaultIMOpenPushService.LJIILIIL().LIZLLL()) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (C0HDD.LIZJ(C1740710vI2.LIZJ()) && z2) {
            IMShowPushGuideSetting.LIZ.getClass();
            C15IC c15icLIZ = ((C15IB) IMShowPushGuideSetting.LIZJ.getValue()).LIZ();
            if (c15icLIZ != null && !c15icLIZ.LIZ()) {
                return false;
            }
        }
        return true;
    }

    public static Observable LJIIJJI(String permissionScene) {
        Intrinsics.checkNotNullParameter(permissionScene, "permissionScene");
        boolean zLJIIIIZZ = C1754270vdu.LJI().LJIIIIZZ();
        PlatformAbility.LIZIZ.getAwemePush().LJII();
        PushPermissionApi.LIZ.getClass();
        return C15KC.LIZIZ.getPushPermissionDialogGuideData("pull_permission", permissionScene, "customized", GsonUtil.LJIIIZ(new C03DK(permissionScene, null, GsonUtil.LJIIIZ(new C01P0(Integer.valueOf(zLJIIIIZZ ? 1 : 0), 0, 0)))));
    }

    public static void LJIIZILJ(Map map) {
        if (map != null) {
            Observable.fromIterable(map.entrySet()).observeOn(ImThreadManager.LIZLLL()).flatMap(new AFunctionS445S0100000_12((Function1) AFLambdaS365S0000000_12.get$arr$(432), 20)).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS99S0100000_12((Function1) AFLambdaS401S0000000_42.get$arr$(70), 54), new AConsumerS99S0100000_12((Function1) AFLambdaS377S0000000_19.get$arr$(382), 54));
        }
    }

    public static void LJII(PushGuideManager pushGuideManager, Map map) {
        pushGuideManager.getClass();
        if (map != null) {
            UserSettingApi.LIZ.getClass();
            C15KD.LIZIZ.setItem("receive_push_range", 0).subscribeOn(ImThreadManager.LIZLLL()).retry(3L).subscribe(new AConsumerS99S0100000_12((Function1) new ALambdaS485S0200000_12(map, (Map<String, Integer>) null, (Function2<? super BaseResponse, ? super Throwable, Unit>) 139), 54), new AConsumerS99S0100000_12((Function1) AFLambdaS377S0000000_19.get$arr$(381), 54));
        }
    }

    public static void LJIIIZ(Context context, String showReason) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(showReason, "showReason");
        RouteOutCertDataHelper.INSTANCE.notifyRouteOutCertId("54236930", MapsKt__MapsKt.hashMapOf(TuplesKt.to("show_reason", showReason)), ActivityStack.getValidTopActivity(), (Map<String, ? extends Object>) null);
        if (Build.VERSION.SDK_INT >= 26) {
            if (PlatformAbility.LIZIZ.getAwemePush().LJIILJJIL()) {
                return;
            }
            Intent intent = new Intent();
            intent.setAction("android.settings.APP_NOTIFICATION_SETTINGS");
            intent.putExtra("android.provider.extra.APP_PACKAGE", context.getPackageName());
            intent.putExtra("android.provider.extra.CHANNEL_ID", context.getApplicationInfo().uid);
            GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
            return;
        }
        try {
            C0HDD.LIZLLL(context);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.no.be.gu.pus17", "dooppusgu", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, new Intent("android.settings.SETTINGS"));
        }
    }

    public static void LJIILIIL(PushGuide pushGuide, Context context) throws JSONException {
        Object objOptJSONObject;
        Intrinsics.checkNotNullParameter(context, "context");
        if (pushGuide != null) {
            double d = pushGuide.LIZ;
            if (d == 0.0d) {
                return;
            }
            JSONObject jSONObject = new JSONObject();
            long j = (long) d;
            jSONObject.put("id", j);
            jSONObject.put("rid64", j);
            jSONObject.put("group_id_str", String.valueOf(j));
            jSONObject.put("push_show_type", 1);
            if (TextUtils.isEmpty(pushGuide.LIZJ)) {
                objOptJSONObject = new JSONObject();
            } else {
                try {
                    objOptJSONObject = new JSONObject(pushGuide.LIZJ).optJSONObject("ttpush_event_extra");
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.no.be.gu.pus17", "lclebpussdk", "org/json/JSONException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    objOptJSONObject = Unit.INSTANCE;
                }
            }
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("sender", 2);
            jSONObject2.put("ttpush_event_extra", objOptJSONObject);
            jSONObject2.put("biz_type", "pull_push_guide");
            C447300HZd.LIZ.LJIIL(context, new PushBody(jSONObject), false, jSONObject2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v6, types: [X.0vSl, androidx.lifecycle.LifecycleObserver] */
    public static void LJIILL(PushGuide pushGuide, Context context, LifecycleOwner lifecycleOwner) {
        String strLJIIJJI;
        Lifecycle lifecycle;
        Intrinsics.checkNotNullParameter(context, "context");
        if (!C0HDD.LIZJ(C1740710vI2.LIZJ())) {
            if (lifecycleOwner != null && (lifecycle = lifecycleOwner.getLifecycle()) != 0) {
                LIZJ = lifecycleOwner;
                ?? r0 = new ByteXGenericLifecycleObserver() { // from class: X.0vSl
                    @Override // androidx.lifecycle.LifecycleEventObserver
                    public final void onStateChanged(LifecycleOwner lifecycleOwner2, Lifecycle.Event event) {
                        if (event == Lifecycle.Event.ON_START) {
                            onStart();
                        } else if (event == Lifecycle.Event.ON_DESTROY) {
                            onDestroy();
                        }
                    }

                    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
                    public final void onDestroy() {
                        PushGuideManager.LIZ.getClass();
                        PushGuideManager.LJIILLIIL();
                    }

                    @OnLifecycleEvent(Lifecycle.Event.ON_START)
                    public final void onStart() {
                        PushGuideManager.LIZ.getClass();
                        C1754270vdu.LJII().LIZ();
                    }
                };
                lifecycle.addObserver(r0);
                LIZLLL = r0;
            }
            LIZIZ = pushGuide;
        }
        if (pushGuide == null || (strLJIIJJI = pushGuide.LJIIJJI()) == null) {
            strLJIIJJI = "";
        }
        LJIIIZ(context, strLJIIJJI);
    }

    public static void LJIJ(String scene, C20536515Hk c20536515Hk, Map map) {
        double d;
        String selectionType;
        String incentiveType;
        BannerStruct bannerStruct;
        PushGuideSelection pushGuideSelection;
        Intrinsics.checkNotNullParameter(scene, "scene");
        PushGuide pushGuideLJIIJ = LJIIJ(scene);
        if (pushGuideLJIIJ != null) {
            if (c20536515Hk != null) {
                d = c20536515Hk.LIZJ;
            } else {
                d = 0.0d;
            }
            pushGuideLJIIJ.LIZ = d;
            if (c20536515Hk == null || (pushGuideSelection = c20536515Hk.LIZIZ) == null || (selectionType = pushGuideSelection.getSelectionType()) == null) {
                selectionType = "Default";
            }
            pushGuideLJIIJ.LJIILL(selectionType);
            pushGuideLJIIJ.LJIILLIIL();
            PushGuideManager pushGuideManager = LIZ;
            String strLJFF = pushGuideLJIIJ.LJFF();
            pushGuideManager.getClass();
            LJIJJ(strLJFF);
            if (c20536515Hk != null && (bannerStruct = c20536515Hk.LJ) != null) {
                incentiveType = bannerStruct.getIncentiveType();
            } else {
                incentiveType = null;
            }
            String str = "cash";
            if (!Intrinsics.areEqual(incentiveType, "cash")) {
                str = "";
            }
            LJIILJJIL(pushGuideManager, pushGuideLJIIJ, "show", null, null, null, str, map, 28);
        }
    }

    public static void LJIJI(SimpleDraweeView simpleDraweeView, String str, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (simpleDraweeView == null) {
            return;
        }
        if (TextUtils.isEmpty(str)) {
            simpleDraweeView.setActualImageResource(R.drawable.__res_0x7f082893);
            return;
        }
        Drawable drawable = ContextCompat.getDrawable(context, R.drawable.__res_0x7f082893);
        C555440Ljf c555440Ljf = new C555440Ljf(simpleDraweeView);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("cause_");
        sb.append("PushGuideManager");
        c555440Ljf.LIZ(StringBuilderCache.release(sb));
        c555440Ljf.LIZ.setConfig(Bitmap.Config.ARGB_8888);
        c555440Ljf.LIZ.setUsePrivate(C1754270vdu.LIZ().getProxy().userFrescoImPrivateCache());
        FrescoLoadParams frescoLoadParams = c555440Ljf.LIZ;
        frescoLoadParams.LJIJJ = true;
        frescoLoadParams.LJJIIZ = drawable;
        frescoLoadParams.LJJI = true;
        frescoLoadParams.LIZLLL = str;
        ImFrescoHelper.loadFresco(frescoLoadParams);
    }

    public static boolean LIZLLL(String enterFrom, boolean z, PushGuideScene scene, boolean z2) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(scene, "scene");
        if (!LIZIZ(z2)) {
            IMLog.i("ImLog_[AUTH_GUIDE] !canShowInCommonCondition()");
            return false;
        }
        if (PushGuideReverseExperiment.LIZ()) {
            return false;
        }
        if (z && !C14UL.LIZ(scene)) {
            IMLog.i("ImLog_[AUTH_GUIDE] GuideDialogController not pass");
            return false;
        }
        PushGuide pushGuideLJIIJ = LJIIJ(enterFrom);
        if (pushGuideLJIIJ == null) {
            return false;
        }
        return pushGuideLJIIJ.LIZIZ(enterFrom);
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x007e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJIIIIZZ(com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.PushGuideManager r11, java.lang.String r12, android.content.Context r13, androidx.lifecycle.LifecycleOwner r14, X.C20536515Hk r15) {
        /*
            r7 = 0
            r4 = r11
            r4.getClass()
            java.lang.String r0 = "enterFrom"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r0)
            java.lang.String r0 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r13, r0)
            com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.PushGuide r5 = LJIIJ(r12)
            r3 = 0
            java.lang.String r2 = ""
            if (r5 == 0) goto L91
            if (r15 == 0) goto L8e
            double r0 = r15.LIZJ
        L1c:
            r5.LIZ = r0
            if (r15 == 0) goto L2a
            com.ss.android.ugc.awemepushapi.PushGuideSelection r0 = r15.LIZIZ
            if (r0 == 0) goto L2a
            java.lang.String r0 = r0.getSelectionType()
            if (r0 != 0) goto L2c
        L2a:
            java.lang.String r0 = "Default"
        L2c:
            r5.LJIILL(r0)
            if (r15 == 0) goto L35
            java.lang.String r0 = r15.LIZLLL
            if (r0 != 0) goto L36
        L35:
            r0 = r2
        L36:
            r5.LIZJ = r0
        L38:
            if (r15 == 0) goto L42
            com.ss.android.ugc.awemepushapi.BannerStruct r0 = r15.LJ
            if (r0 == 0) goto L42
            java.lang.String r3 = r0.getIncentiveType()
        L42:
            java.lang.String r10 = "cash"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r10)
            if (r0 != 0) goto L4b
            r10 = r2
        L4b:
            boolean r0 = com.ss.android.ugc.aweme.im.service.experiment.PushGuideMigrateExperiment.LIZ()
            if (r0 == 0) goto L93
            java.util.HashMap r11 = new java.util.HashMap
            r11.<init>()
            java.lang.String r0 = "incentive_type"
            r11.put(r0, r10)
            if (r5 == 0) goto L7e
            java.lang.String r1 = "enter_from"
            java.lang.String r0 = r5.LJI()
            r11.put(r1, r0)
            double r0 = r5.LIZ
            java.lang.Double r1 = java.lang.Double.valueOf(r0)
            java.lang.String r0 = "group_id"
            r11.put(r0, r1)
            java.lang.String r1 = r5.LJ
            java.lang.String r0 = "rule_id"
            r11.put(r0, r1)
            java.lang.String r8 = r5.LJIIJJI()
            if (r8 != 0) goto L80
        L7e:
            java.lang.String r8 = "clickMessageBanner"
        L80:
            com.im.platform.PlatformAbility r0 = com.im.platform.PlatformAbility.LIZIZ
            X.0yYy r6 = r0.getAwemePush()
            java.lang.String r9 = "banner"
            java.lang.String r10 = "default"
            r6.LIZJ(r7, r8, r9, r10, r11)
            return
        L8e:
            r0 = 0
            goto L1c
        L91:
            r5 = r7
            goto L38
        L93:
            LJIILL(r5, r13, r14)
            java.lang.String r6 = "click"
            r12 = 28
            r8 = r7
            r9 = r7
            r11 = r7
            LJIILJJIL(r4, r5, r6, r7, r8, r9, r10, r11, r12)
            LJIILIIL(r5, r13)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.PushGuideManager.LJIIIIZZ(com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.PushGuideManager, java.lang.String, android.content.Context, androidx.lifecycle.LifecycleOwner, X.15Hk):void");
    }

    public static void LJIILJJIL(PushGuideManager pushGuideManager, PushGuide pushGuide, String str, Integer num, String str2, String str3, String str4, Map map, int i) {
        if ((i & 4) != 0) {
            num = null;
        }
        if ((i & 8) != 0) {
            str2 = null;
        }
        if ((i & 16) != 0) {
            str3 = null;
        }
        if ((i & 32) != 0) {
            str4 = null;
        }
        if ((i & 64) != 0) {
            map = null;
        }
        pushGuideManager.getClass();
        if (pushGuide != null) {
            String str5 = C1848800y6N.LIZ;
            String strLJI = pushGuide.LJI();
            String strLJIIIIZZ = pushGuide.LJIIIIZZ();
            String strLJIIJ = pushGuide.LJIIJ();
            double d = pushGuide.LIZ;
            String strLJIIJJI = pushGuide.LJIIJJI();
            String str6 = pushGuide.LJ;
            C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
            c1849320y7D.LJJIFFI("enter_from", strLJI);
            c1849320y7D.LJJIFFI("event_type", str);
            c1849320y7D.LJJIFFI("selection_type", strLJIIJ);
            c1849320y7D.LJI(BigDecimal.valueOf(d), "group_id");
            c1849320y7D.LJJIFFI("guide_type", strLJIIIIZZ);
            c1849320y7D.LJI(num, "self_video");
            c1849320y7D.LJJIFFI("show_reason", strLJIIJJI);
            c1849320y7D.LJJIFFI("rule_id", str6);
            c1849320y7D.LJJIFFI("incentive_type", str4);
            if (str2 != null) {
                c1849320y7D.LJJIFFI("close_method", str2);
            }
            if (str3 != null) {
                c1849320y7D.LJJIFFI("related_action", str3);
            }
            if (map != null) {
                for (Map.Entry entry : map.entrySet()) {
                    c1849320y7D.LJJIFFI((String) entry.getKey(), (String) entry.getValue());
                }
            }
            C1866710yZG.LJFF("out_app_notify_guide", c1849320y7D.builder());
        }
    }
}
