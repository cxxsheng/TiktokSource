package com.ss.android.ugc.aweme.im.service;

import X.C0MPA;
import X.C15LP;
import X.C1723450uqC;
import X.C1750190vXK;
import X.C20437114rG;
import X.C20465314vo;
import X.C269890AbA;
import X.InterfaceC1745400vPb;
import X.InterfaceC1856820yJJ;
import X.InterfaceC557060LmH;
import Y.AConsumerS129S0100000_42;
import Y.AOSubscribeS779S0100000_41;
import android.app.Activity;
import android.app.Application;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRouter;
import com.google.gson.Gson;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.app.service.DeepLinkServiceImpl;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.im.ab.GuideMayaMainMangoSetting;
import com.ss.android.ugc.aweme.im.ab.GuideMayaNoticeDialogSetting;
import com.ss.android.ugc.aweme.im.api.GuideMayaApi;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import com.ss.android.ugc.aweme.im.sdk.chat.model.SystemContent;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.sdk.utils.IMKevaConfig;
import com.ss.android.ugc.aweme.im.service.GuideMayaHelper;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.sparktoyguide.GuideCommonKt;
import com.ss.android.ugc.aweme.im.sparktoyguide.GuideRewardPopupKt;
import com.ss.android.ugc.aweme.im.sparktoyguide.IMMayaGuideInfoNoticeSettings;
import com.ss.android.ugc.aweme.im.sparktoyguide.IMMayaGuideRewardPopupSettings;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import com.ss.android.ugc.aweme.services.IMainService;
import com.ss.android.ugc.aweme.services.MainServiceImpl;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.lang.reflect.Type;
import java.util.Map;
import kotlin.Lazy;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS241S1100000_42;
import kotlin.jvm.internal.ALambdaS926S0100000_42;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONObject;

/* loaded from: classes38.dex */
public final class GuideMayaHelper {
    public static C15LP LIZIZ;
    public static C15LP LIZLLL;
    public static final GuideMayaHelper LIZ = new GuideMayaHelper();
    public static boolean LIZJ = true;
    public static boolean LJ = true;

    public static boolean LJ(Activity activity) {
        String name;
        Class mainActivityClass;
        IMainService iMainServiceCreateIMainServicebyMonsterPlugin = MainServiceImpl.createIMainServicebyMonsterPlugin(false);
        if (iMainServiceCreateIMainServicebyMonsterPlugin != null && (mainActivityClass = iMainServiceCreateIMainServicebyMonsterPlugin.getMainActivityClass()) != null) {
            name = mainActivityClass.getName();
        } else {
            name = null;
        }
        return TextUtils.equals(name, activity.getClass().getName());
    }

    public static void LJIIIZ(C15LP c15lp) {
        SmartRouter.buildRoute(AppContextManager.INSTANCE.getApplicationContext(), c15lp.LIZJ()).open();
        LIZ(c15lp);
    }

    public static void LIZIZ(String str) throws NumberFormatException {
        String strLJI;
        String strLJFF;
        String strLIZIZ;
        String strLIZLLL = null;
        if (!LIZJ) {
            IMModuleTag iMModuleTag = IMModuleTag.GuideMaya;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append(" > can not use, skip");
            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
            return;
        }
        String curUserId = PlatformAbility.LIZIZ.getAccount().getCurUserId();
        C15LP c15lp = LIZIZ;
        if (c15lp != null) {
            strLJI = c15lp.LJI();
        } else {
            strLJI = null;
        }
        boolean zAreEqual = Intrinsics.areEqual(curUserId, strLJI);
        C15LP c15lp2 = LIZIZ;
        if (c15lp2 != null) {
            strLJFF = c15lp2.LJFF();
        } else {
            strLJFF = null;
        }
        C15LP c15lp3 = LIZIZ;
        if (c15lp3 != null) {
            strLIZIZ = c15lp3.LIZIZ();
        } else {
            strLIZIZ = null;
        }
        C15LP c15lp4 = LIZIZ;
        if (c15lp4 != null) {
            strLIZLLL = c15lp4.LIZLLL();
        }
        LJII(strLJFF, strLIZIZ, strLIZLLL, zAreEqual);
        C15LP c15lp5 = LIZIZ;
        if (c15lp5 != null) {
            LIZ.getClass();
            LIZJ(str, c15lp5);
        }
    }

    public static void LIZLLL(final C15LP c15lp) {
        final String queryParameter;
        Activity validTopActivity = ActivityStack.getValidTopActivity();
        if ((validTopActivity instanceof FragmentActivity) && validTopActivity != null) {
            final String strLJFF = c15lp.LJFF();
            if (strLJFF == null) {
                IMLog2.LJIIJ(IMModuleTag.GuideMaya, "(intercept) source is null", null);
                LJIIIZ(c15lp);
                return;
            }
            String strLIZJ = c15lp.LIZJ();
            if (strLIZJ != null && (queryParameter = Uri.parse(strLIZJ).getQueryParameter("uid")) != null) {
                IMMayaGuideRewardPopupSettings.LIZ.getClass();
                if (GuideCommonKt.LIZJ(c15lp.LJFF(), c15lp.LIZJ(), (Map) IMMayaGuideRewardPopupSettings.LIZJ.getValue(), true)) {
                    IMLog2.LJIIJ(IMModuleTag.GuideMaya, "(intercept) send request", null);
                    GuideCommonKt.LJ(c15lp, new Function1<Boolean, Unit>() { // from class: com.ss.android.ugc.aweme.im.service.GuideMayaHelper$interceptOrLand$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                            if (bool.booleanValue()) {
                                IMLog2.LJIIJ(IMModuleTag.GuideMaya, "(intercept) request task status success, show...", null);
                                GuideRewardPopupKt.LIZ(strLJFF, queryParameter, new ALambdaS926S0100000_42(c15lp, 290));
                            } else {
                                IMLog2.LJIIJ(IMModuleTag.GuideMaya, "(intercept) request task status failed", null);
                                GuideMayaHelper guideMayaHelper = GuideMayaHelper.LIZ;
                                C15LP c15lp2 = c15lp;
                                guideMayaHelper.getClass();
                                GuideMayaHelper.LJIIIZ(c15lp2);
                            }
                            return Unit.INSTANCE;
                        }
                    });
                    return;
                } else {
                    IMLog2.LJIIJ(IMModuleTag.GuideMaya, "(intercept) can not show guide dialog", null);
                    LJIIIZ(c15lp);
                    return;
                }
            }
            IMModuleTag iMModuleTag = IMModuleTag.GuideMaya;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("(intercept) target uid not found in landingScheme: ");
            String strLIZJ2 = c15lp.LIZJ();
            if (strLIZJ2 == null) {
                strLIZJ2 = "null";
            }
            sb.append(strLIZJ2);
            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
            LJIIIZ(c15lp);
            return;
        }
        IMLog2.LJIIJ(IMModuleTag.GuideMaya, "(intercept) top activity is null, or not fragmentActivity", null);
        LJIIIZ(c15lp);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v5, types: [X.0yJJ, X.15LM] */
    public static void LJFF(final C15LP c15lp) {
        String strLJI;
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        String curUserId = platformAbility.getAccount().getCurUserId();
        if (c15lp != null) {
            strLJI = c15lp.LJI();
        } else {
            strLJI = null;
        }
        if (!Intrinsics.areEqual(curUserId, strLJI)) {
            IMLog2.LJIIJ(IMModuleTag.GuideMaya, "not target uid, can not go route", null);
            return;
        }
        if (!((Boolean) GuideMayaNoticeDialogSetting.LIZ.getValue()).booleanValue() || (platformAbility.getGuidePopupWindow().LIZIZ() && !platformAbility.getGuidePopupWindow().LJFF())) {
            if (Intrinsics.areEqual(LIZLLL, c15lp)) {
                IMModuleTag iMModuleTag = IMModuleTag.GuideMaya;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("can not show notice dialog, go route > ");
                sb.append(c15lp.LIZJ());
                IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
                LIZLLL(c15lp);
                return;
            }
            IMModuleTag iMModuleTag2 = IMModuleTag.GuideMaya;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(c15lp.LJFF());
            sb2.append(" not latest guide data, not go route");
            IMLog2.LJIIJ(iMModuleTag2, StringBuilderCache.release(sb2), null);
            LJI("failed", c15lp.LIZ(), c15lp.LJFF(), "last_landing_cancel");
            return;
        }
        if (platformAbility.getGuidePopupWindow().LJFF()) {
            IMLog2.LJIIJ(IMModuleTag.GuideMaya, "push guide dialog is showing, wait user action..", null);
            platformAbility.getGuidePopupWindow().LIZJ(new InterfaceC1856820yJJ() { // from class: X.15LN
                @Override // X.InterfaceC1856820yJJ
                public final void onStateChange(int i) {
                    IMModuleTag iMModuleTag3 = IMModuleTag.GuideMaya;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("push guide dialog is showing state change: ");
                    sb3.append(i);
                    IMLog2.LJIIJ(iMModuleTag3, StringBuilderCache.release(sb3), null);
                    if (i != 1 && i != 3 && i != 4) {
                        return;
                    }
                    PlatformAbility.LIZIZ.getGuidePopupWindow().LIZLLL(this);
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("push guide dialog is dismiss, state: ");
                    sb4.append(i);
                    IMLog2.LJIIJ(iMModuleTag3, StringBuilderCache.release(sb4), null);
                    if (Intrinsics.areEqual(GuideMayaHelper.LIZLLL, c15lp)) {
                        final C15LP c15lp2 = c15lp;
                        ThreadUtils.LIZJ(100L, new Runnable() { // from class: X.15LH
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                String strLIZJ;
                                IMModuleTag iMModuleTag4 = IMModuleTag.GuideMaya;
                                StringBuilder sb5 = StringBuilderCache.get();
                                sb5.append("go route > ");
                                C15LP c15lp3 = c15lp2;
                                if (c15lp3 != null) {
                                    strLIZJ = c15lp3.LIZJ();
                                } else {
                                    strLIZJ = null;
                                }
                                sb5.append(strLIZJ);
                                IMLog2.LJIIJ(iMModuleTag4, StringBuilderCache.release(sb5), null);
                                GuideMayaHelper guideMayaHelper = GuideMayaHelper.LIZ;
                                C15LP c15lp4 = c15lp2;
                                guideMayaHelper.getClass();
                                GuideMayaHelper.LIZLLL(c15lp4);
                            }
                        });
                        return;
                    }
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append(c15lp.LJFF());
                    sb5.append(" not latest guide data, not go route");
                    IMLog2.LJIIJ(iMModuleTag3, StringBuilderCache.release(sb5), null);
                    GuideMayaHelper guideMayaHelper = GuideMayaHelper.LIZ;
                    String strLIZ = c15lp.LIZ();
                    String strLJFF = c15lp.LJFF();
                    guideMayaHelper.getClass();
                    GuideMayaHelper.LJI("failed", strLIZ, strLJFF, "last_landing_cancel");
                }
            });
            return;
        }
        IMLog2.LJIIJ(IMModuleTag.GuideMaya, "push guide dialog will show, wait user action..", null);
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        final ?? r1 = new InterfaceC1856820yJJ() { // from class: X.15LM
            @Override // X.InterfaceC1856820yJJ
            public final void onStateChange(int i) {
                IMModuleTag iMModuleTag3 = IMModuleTag.GuideMaya;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("push guide dialog will show state change: ");
                sb3.append(i);
                IMLog2.LJIIJ(iMModuleTag3, StringBuilderCache.release(sb3), null);
                if (i != 1 && i != 3 && i != 4) {
                    return;
                }
                Ref.BooleanRef booleanRef2 = booleanRef;
                if (booleanRef2.element) {
                    IMLog2.LJIIJ(iMModuleTag3, "delay action has go route, skip", null);
                    return;
                }
                booleanRef2.element = true;
                PlatformAbility.LIZIZ.getGuidePopupWindow().LIZLLL(this);
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("push guide dialog is dismiss, state: ");
                sb4.append(i);
                IMLog2.LJIIJ(iMModuleTag3, StringBuilderCache.release(sb4), null);
                if (Intrinsics.areEqual(GuideMayaHelper.LIZLLL, c15lp)) {
                    final C15LP c15lp2 = c15lp;
                    ThreadUtils.LIZJ(100L, new Runnable() { // from class: X.15LI
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            IMModuleTag iMModuleTag4 = IMModuleTag.GuideMaya;
                            StringBuilder sb5 = StringBuilderCache.get();
                            sb5.append("go route > ");
                            sb5.append(c15lp2.LIZJ());
                            IMLog2.LJIIJ(iMModuleTag4, StringBuilderCache.release(sb5), null);
                            GuideMayaHelper guideMayaHelper = GuideMayaHelper.LIZ;
                            C15LP c15lp3 = c15lp2;
                            guideMayaHelper.getClass();
                            GuideMayaHelper.LIZLLL(c15lp3);
                        }
                    });
                    return;
                }
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append(c15lp.LJFF());
                sb5.append(" not latest guide data, not go route");
                IMLog2.LJIIJ(iMModuleTag3, StringBuilderCache.release(sb5), null);
                GuideMayaHelper guideMayaHelper = GuideMayaHelper.LIZ;
                String strLIZ = c15lp.LIZ();
                String strLJFF = c15lp.LJFF();
                guideMayaHelper.getClass();
                GuideMayaHelper.LJI("failed", strLIZ, strLJFF, "last_landing_cancel");
            }
        };
        platformAbility.getGuidePopupWindow().LIZJ(r1);
        ThreadUtils.LIZJ(1000L, new Runnable() { // from class: X.15LO
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                IMModuleTag iMModuleTag3 = IMModuleTag.GuideMaya;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("after delay hasAction: ");
                sb3.append(booleanRef.element);
                sb3.append(", hasPusDialog: ");
                PlatformAbility platformAbility2 = PlatformAbility.LIZIZ;
                sb3.append(platformAbility2.getGuidePopupWindow().LJFF());
                IMLog2.LJIIJ(iMModuleTag3, StringBuilderCache.release(sb3), null);
                if (!booleanRef.element && !platformAbility2.getGuidePopupWindow().LJFF()) {
                    booleanRef.element = true;
                    platformAbility2.getGuidePopupWindow().LIZLLL(r1);
                    if (Intrinsics.areEqual(GuideMayaHelper.LIZLLL, c15lp)) {
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("after delay has no action, go route > ");
                        sb4.append(c15lp.LIZJ());
                        IMLog2.LJIIJ(iMModuleTag3, StringBuilderCache.release(sb4), null);
                        GuideMayaHelper guideMayaHelper = GuideMayaHelper.LIZ;
                        C15LP c15lp2 = c15lp;
                        guideMayaHelper.getClass();
                        GuideMayaHelper.LIZLLL(c15lp2);
                        return;
                    }
                    IMLog2.LJIIJ(iMModuleTag3, "after delay not latest guide data, not go route", null);
                    return;
                }
                IMLog2.LJIIJ(iMModuleTag3, "after delay dialog is showing or has action", null);
            }
        });
    }

    public static void LJIIJ(C15LP c15lp) {
        if (c15lp != null && !Intrinsics.areEqual(c15lp.LJ(), Boolean.FALSE)) {
            if (!Intrinsics.areEqual(PlatformAbility.LIZIZ.getAccount().getCurUserId(), c15lp.LJI())) {
                IMLog2.LJIIJ(IMModuleTag.GuideMaya, "not target uid, can not report task", null);
                return;
            }
            IMLog2.LJIIJ(IMModuleTag.GuideMaya, "report task >>>", null);
            String strLJFF = c15lp.LJFF();
            String str = "";
            if (strLJFF == null) {
                strLJFF = "";
            }
            String strLJII = c15lp.LJII();
            if (strLJII != null) {
                str = strLJII;
            }
            C269890AbA c269890AbA = new C269890AbA("finish", strLJFF, str);
            GuideMayaApi.LIZ.getClass();
            GuideMayaApi.Companion.LIZIZ.getValue().uploadTask(c269890AbA).subscribeOn(ImThreadManager.LIZLLL()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS129S0100000_42(new Function1<BaseResponse, Unit>() { // from class: com.ss.android.ugc.aweme.im.service.GuideMayaHelper$reportTask$1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(BaseResponse baseResponse) {
                    IMLog2.LJIIJ(IMModuleTag.GuideMaya, "report task done <<<", null);
                    return Unit.INSTANCE;
                }
            }, 62), new AConsumerS129S0100000_42(new Function1<Throwable, Unit>() { // from class: com.ss.android.ugc.aweme.im.service.GuideMayaHelper$reportTask$2
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                    IMModuleTag iMModuleTag = IMModuleTag.GuideMaya;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("report task fail ");
                    sb.append(th);
                    sb.append(" <<<");
                    IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
                    return Unit.INSTANCE;
                }
            }, 62));
            return;
        }
        IMLog2.LJIIJ(IMModuleTag.GuideMaya, "no need report task", null);
    }

    public static void LIZ(C15LP c15lp) {
        String strOptString;
        Conversation conversationLJII;
        IMMayaGuideInfoNoticeSettings.LIZ.getClass();
        Lazy lazy = IMMayaGuideInfoNoticeSettings.LIZJ;
        if (GuideCommonKt.LIZJ(c15lp.LJFF(), c15lp.LIZJ(), (Map) lazy.getValue(), false)) {
            String strLJFF = c15lp.LJFF();
            String strLIZJ = c15lp.LIZJ();
            if (strLJFF != null && strLIZJ != null) {
                JSONObject jSONObjectLIZ = GuideCommonKt.LIZ(strLIZJ);
                if (jSONObjectLIZ != null && (strOptString = jSONObjectLIZ.optString("open_schema_v2")) != null) {
                    try {
                        C20465314vo c20465314vo = (C20465314vo) GsonUtil.LJ(C20465314vo.class, GsonUtil.LJIIL(((Map) lazy.getValue()).get(strLJFF)));
                        if (c20465314vo == null) {
                            IMLog2.LJIIJ(IMModuleTag.GuideMaya, "landingScheme - config is null", null);
                        } else {
                            String strLIZJ2 = c20465314vo.LIZJ();
                            if (strLIZJ2 == null) {
                                strLIZJ2 = "请合养小火人后再查看任务";
                            }
                            String queryParameter = Uri.parse(strOptString).getQueryParameter("conversation_id");
                            if (queryParameter != null && (conversationLJII = C1723450uqC.LIZ().LJII(queryParameter)) != null) {
                                InterfaceC557060LmH.LIZ.getClass();
                                C0MPA.LIZ();
                                Message.Builder builderLIZ = C20437114rG.LIZIZ.LIZ();
                                builderLIZ.conversation(conversationLJII);
                                builderLIZ.msgType(1);
                                SystemContent systemContent = new SystemContent();
                                systemContent.setType(267);
                                String strLIZIZ = c20465314vo.LIZIZ();
                                if (strLIZIZ == null) {
                                    strLIZIZ = "可在多闪完成两次「互发10条消息」任务 {{0}}";
                                }
                                systemContent.setTips(strLIZIZ);
                                SystemContent.Key[] keyArr = new SystemContent.Key[1];
                                SystemContent.Key key = new SystemContent.Key();
                                key.setKey("0");
                                String strLIZ = c20465314vo.LIZ();
                                if (strLIZ == null) {
                                    strLIZ = "去看看";
                                }
                                key.setName(strLIZ);
                                key.setAction(100004);
                                key.setExtra(MapsKt__MapsKt.mapOf(TuplesKt.to("conversation_id", queryParameter), TuplesKt.to("schema", strOptString), TuplesKt.to("toast", strLIZJ2), TuplesKt.to("source", "streak_double_education_task")));
                                keyArr[0] = key;
                                systemContent.setTemplate(keyArr);
                                systemContent.setScene("streak_double_education_task");
                                builderLIZ.content(GsonUtil.LJIIJJI(systemContent));
                                Message messageBuild = builderLIZ.build();
                                messageBuild.setMsgStatus(5);
                                CommonExtKt.addMessage(messageBuild, null);
                                String strLIZIZ2 = GuideCommonKt.LIZIZ(strLJFF, strLIZJ, false);
                                IMKevaConfig.Companion.getClass();
                                C1750190vXK.LIZ().setSparkToyGuide(strLIZIZ2);
                            }
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sparktoyguide.GuideInfoNoticeKt", "insertGuideInfoNotice", "java/lang/Exception", ProfileManager.VERSION);
                        IMLog2.LIZLLL(IMModuleTag.GuideMaya, "parse error", e);
                    }
                } else {
                    IMLog2.LJIIJ(IMModuleTag.GuideMaya, "landingScheme - schemaV2 is null", null);
                }
            }
        }
        String[] strArr = GuideMayaMainMangoSetting.LIZ;
        if (ArraysKt___ArraysKt.contains((String[]) GuideMayaMainMangoSetting.LIZIZ.getValue(), c15lp.LJFF())) {
            IMModuleTag iMModuleTag = IMModuleTag.GuideMaya;
            IMLog2.LJIIJ(iMModuleTag, "main source wait need report task", null);
            if (TextUtils.isEmpty(c15lp.LJII())) {
                IMLog2.LJIIJ(iMModuleTag, "main source wait report task failed: no params", null);
                LJI("failed", c15lp.LIZ(), c15lp.LJFF(), "main_activity_no_param");
                return;
            }
            try {
                Observable.create(new AOSubscribeS779S0100000_41(c15lp, 2)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS129S0100000_42((Function1) new ALambdaS926S0100000_42(c15lp, 289), 62), new AConsumerS129S0100000_42(new Function1<Throwable, Unit>() { // from class: com.ss.android.ugc.aweme.im.service.GuideMayaHelper$afterLanding$observable$3
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                        IMModuleTag iMModuleTag2 = IMModuleTag.GuideMaya;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("main source wait report task failed: ");
                        sb.append(th);
                        IMLog2.LJIIJ(iMModuleTag2, StringBuilderCache.release(sb), null);
                        return Unit.INSTANCE;
                    }
                }, 62));
                return;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.se.GuideMayaHelper", "afterLanding", "java/lang/Throwable", ProfileManager.VERSION);
                IMModuleTag iMModuleTag2 = IMModuleTag.GuideMaya;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("main source wait report task failed: ");
                sb.append(th);
                IMLog2.LJIIJ(iMModuleTag2, StringBuilderCache.release(sb), null);
                return;
            }
        }
        LJI("end", c15lp.LIZ(), c15lp.LJFF(), null);
    }

    public static C15LP LJIIIIZZ(Uri uri, String str) {
        String queryParameter = uri.getQueryParameter("from_app_id");
        String queryParameter2 = uri.getQueryParameter("source");
        boolean zAreEqual = Intrinsics.areEqual(uri.getQueryParameter("need_upload_task"), ProfileManager.VERSION);
        String queryParameter3 = uri.getQueryParameter("landing_schema");
        String queryParameter4 = uri.getQueryParameter("task_params");
        String queryParameter5 = uri.getQueryParameter("target_uid");
        long jCurrentTimeMillis = System.currentTimeMillis();
        return new C15LP(queryParameter, queryParameter2, Boolean.valueOf(zAreEqual), queryParameter3, queryParameter4, queryParameter5, str, Long.valueOf(jCurrentTimeMillis), uri.getQueryParameter("log_extra"));
    }

    public static void LIZJ(final String str, final C15LP c15lp) throws NumberFormatException {
        int i;
        LIZLLL = c15lp;
        IMModuleTag iMModuleTag = IMModuleTag.GuideMaya;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append(" > handleLoginAndLanding: ");
        sb.append(c15lp);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        if (!platformAbility.getAccount().isLogin()) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(str);
            sb2.append(" > user not login, waiting login..");
            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb2), null);
            ApplicationHolder.getApplication().registerActivityLifecycleCallbacks(new Application.ActivityLifecycleCallbacks() { // from class: X.15LL
                @Override // android.app.Application.ActivityLifecycleCallbacks
                public final void onActivityCreated(Activity activity, Bundle bundle) {
                    Intrinsics.checkNotNullParameter(activity, "activity");
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public final void onActivityDestroyed(Activity activity) {
                    Intrinsics.checkNotNullParameter(activity, "activity");
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public final void onActivityPaused(Activity activity) {
                    Intrinsics.checkNotNullParameter(activity, "activity");
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public final void onActivitySaveInstanceState(Activity activity, Bundle outState) {
                    Intrinsics.checkNotNullParameter(activity, "activity");
                    Intrinsics.checkNotNullParameter(outState, "outState");
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public final void onActivityStarted(Activity activity) {
                    Intrinsics.checkNotNullParameter(activity, "activity");
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public final void onActivityStopped(Activity activity) {
                    Intrinsics.checkNotNullParameter(activity, "activity");
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public final void onActivityResumed(Activity activity) {
                    Intrinsics.checkNotNullParameter(activity, "activity");
                    GuideMayaHelper.LIZ.getClass();
                    if (GuideMayaHelper.LJ(activity)) {
                        PlatformAbility platformAbility2 = PlatformAbility.LIZIZ;
                        if (platformAbility2.getAccount().isLogin()) {
                            IMModuleTag iMModuleTag2 = IMModuleTag.GuideMaya;
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append(str);
                            sb3.append(" > has login, check uid, canUseZlink: ");
                            sb3.append(GuideMayaHelper.LIZJ);
                            IMLog2.LJIIJ(iMModuleTag2, StringBuilderCache.release(sb3), null);
                            if (Intrinsics.areEqual(platformAbility2.getAccount().getCurUserId(), c15lp.LJI()) && (Intrinsics.areEqual(str, "deeplink") || GuideMayaHelper.LIZJ)) {
                                StringBuilder sb4 = StringBuilderCache.get();
                                sb4.append(str);
                                sb4.append(" > main page resume and target uid, goto route");
                                IMLog2.LJIIJ(iMModuleTag2, StringBuilderCache.release(sb4), null);
                                GuideMayaHelper.LJIIJ(c15lp);
                                GuideMayaHelper.LJFF(c15lp);
                            } else {
                                StringBuilder sb5 = StringBuilderCache.get();
                                sb5.append(str);
                                sb5.append(" > main page resume but not target uid, skip");
                                IMLog2.LJIIJ(iMModuleTag2, StringBuilderCache.release(sb5), null);
                                GuideMayaHelper.LJI("failed", str, c15lp.LJFF(), "account_switch_failed");
                            }
                            GuideMayaHelper.LIZJ = false;
                            ApplicationHolder.getApplication().unregisterActivityLifecycleCallbacks(this);
                        }
                    }
                }
            });
            return;
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(str);
        sb3.append(" > has login, wait switch account dialog callback");
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb3), null);
        if (Intrinsics.areEqual(str, "cold_server")) {
            AppMonitor appMonitor = AppMonitor.INSTANCE;
            if (appMonitor.getCurrentActivity() != null) {
                Activity currentActivity = appMonitor.getCurrentActivity();
                Intrinsics.checkNotNull(currentActivity);
                if (LJ(currentActivity) && (appMonitor.getCurrentActivity() instanceof FragmentActivity)) {
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append(str);
                    sb4.append(" > request show account dialog");
                    IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb4), null);
                    InterfaceC1745400vPb account = platformAbility.getAccount();
                    Activity currentActivity2 = appMonitor.getCurrentActivity();
                    Intrinsics.checkNotNull(currentActivity2, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
                    FragmentActivity fragmentActivity = (FragmentActivity) currentActivity2;
                    String strLIZIZ = c15lp.LIZIZ();
                    if (strLIZIZ != null) {
                        i = Integer.parseInt(strLIZIZ);
                    } else {
                        i = 1128;
                    }
                    String strLJI = c15lp.LJI();
                    Intrinsics.checkNotNull(strLJI);
                    account.LJIILIIL(fragmentActivity, i, strLJI, new ALambdaS241S1100000_42(str, c15lp, 1));
                    return;
                }
            }
        }
        ApplicationHolder.getApplication().registerActivityLifecycleCallbacks(new Application.ActivityLifecycleCallbacks() { // from class: com.ss.android.ugc.aweme.im.service.GuideMayaHelper$handleLoginColdDeeplink$1
            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityCreated(Activity activity, Bundle bundle) {
                Intrinsics.checkNotNullParameter(activity, "activity");
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityDestroyed(Activity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityPaused(Activity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivitySaveInstanceState(Activity activity, Bundle outState) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                Intrinsics.checkNotNullParameter(outState, "outState");
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityStarted(Activity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityStopped(Activity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityResumed(Activity activity) throws NumberFormatException {
                String name;
                IMainService iMainServiceCreateIMainServicebyMonsterPlugin;
                int i2;
                Intrinsics.checkNotNullParameter(activity, "activity");
                IMModuleTag iMModuleTag2 = IMModuleTag.GuideMaya;
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append(str);
                sb5.append(" > current activity: ");
                sb5.append(activity.getLocalClassName());
                IMLog2.LJIIJ(iMModuleTag2, StringBuilderCache.release(sb5), null);
                GuideMayaHelper.LIZ.getClass();
                Class<?> clsDeepLinkHandlerActivity_class = DeepLinkServiceImpl.LIZ().DeepLinkHandlerActivity_class();
                String name2 = activity.getClass().getName();
                if (clsDeepLinkHandlerActivity_class != null) {
                    name = clsDeepLinkHandlerActivity_class.getName();
                } else {
                    name = null;
                }
                if (Intrinsics.areEqual(name2, name) || (((iMainServiceCreateIMainServicebyMonsterPlugin = MainServiceImpl.createIMainServicebyMonsterPlugin(false)) != null && iMainServiceCreateIMainServicebyMonsterPlugin.isSplashAdActivity(activity)) || !(activity instanceof FragmentActivity))) {
                    StringBuilder sb6 = StringBuilderCache.get();
                    sb6.append(str);
                    sb6.append(" > not FragmentActivity: ");
                    sb6.append(activity.getLocalClassName());
                    IMLog2.LJIIJ(iMModuleTag2, StringBuilderCache.release(sb6), null);
                    return;
                }
                ApplicationHolder.getApplication().unregisterActivityLifecycleCallbacks(this);
                StringBuilder sb7 = StringBuilderCache.get();
                sb7.append(str);
                sb7.append(" > request show account dialog: ");
                FragmentActivity fragmentActivity2 = (FragmentActivity) activity;
                sb7.append(fragmentActivity2.getLocalClassName());
                IMLog2.LJIIJ(iMModuleTag2, StringBuilderCache.release(sb7), null);
                InterfaceC1745400vPb account2 = PlatformAbility.LIZIZ.getAccount();
                String strLIZIZ2 = c15lp.LIZIZ();
                if (strLIZIZ2 != null) {
                    i2 = Integer.parseInt(strLIZIZ2);
                } else {
                    i2 = 1128;
                }
                String strLJI2 = c15lp.LJI();
                Intrinsics.checkNotNull(strLJI2);
                account2.LJIILIIL(fragmentActivity2, i2, strLJI2, new ALambdaS241S1100000_42(str, c15lp, 0));
            }
        });
    }

    public static void LJI(String str, String str2, String str3, String str4) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("status", str);
        eventMapBuilderNewBuilder.appendParam("from", str2);
        eventMapBuilderNewBuilder.appendParam("source", str3);
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        if (str4 != null) {
            Intrinsics.checkNotNull(mapBuilder);
            mapBuilder.put(MiPushCommandMessage.KEY_REASON, str4);
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("guide_maya", mapBuilder, "com.ss.android.ugc.aweme.im.service.GuideMayaHelper", "com.ss.android.ugc.aweme.im.service.GuideMayaHelper", "mobGuideMaya", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0");
    }

    public static void LJII(String str, String str2, String str3, boolean z) {
        int i;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        if (z) {
            i = 1;
        } else {
            i = 0;
        }
        eventMapBuilderNewBuilder.appendParam("is_login", i);
        eventMapBuilderNewBuilder.appendParam("landing_channel", str);
        eventMapBuilderNewBuilder.appendParam("from_app_id", str2);
        if (!TextUtils.isEmpty(str3)) {
            try {
                eventMapBuilderNewBuilder.appendParam((Map<? extends String, ? extends String>) new Gson().fromJson(str3, (Type) Map.class));
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.se.GuideMayaHelper", "mobLanding", "java/lang/Throwable", ProfileManager.VERSION);
                IMLog2.LJIIJ(IMModuleTag.GuideMaya, "logExt parse failed: " + th, null);
            }
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("maya_app_landing", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.im.service.GuideMayaHelper", "com.ss.android.ugc.aweme.im.service.GuideMayaHelper", "mobLanding", "(ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0");
    }
}
