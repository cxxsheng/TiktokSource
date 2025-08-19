package com.ss.android.ugc.aweme.miniluna.diversion;

import X.C0IIE;
import X.C1098904Bk;
import X.C1900440zRf;
import X.C19902512nE;
import X.C2189261AfR;
import X.C2189291AfU;
import X.C2189971Aga;
import X.C2190521AhT;
import X.C2193121Alf;
import X.C2193131Alg;
import X.C807740Vfd;
import X.InterfaceC21314718Ms;
import android.app.Activity;
import android.content.res.ColorStateList;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.button.DuxButton;
import com.bytedance.dux.popupNotice.DuxPopupNotice;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.abtest.bean.DisableMiniDiversion;
import com.ss.android.ugc.aweme.apibean.miniluna.idl.IPlayable;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.dsp.common.utils.DiversionFromAction;
import com.ss.android.ugc.aweme.dsp.common.utils.MiniLunaLoggerUtil;
import com.ss.android.ugc.aweme.dsp.common.utils.MusicKVUtils;
import com.ss.android.ugc.aweme.dsp.luna.EnterMiniMethod;
import com.ss.android.ugc.aweme.dsp.luna.GuideUseLunaScene;
import com.ss.android.ugc.aweme.dsp.luna.GuideUseLunaUtils;
import com.ss.android.ugc.aweme.dsp.luna.MiniLunaEnterData;
import com.ss.android.ugc.aweme.dsp.luna.event.DirectToLunaClickArea;
import com.ss.android.ugc.aweme.dsp.luna.event.DirectToLunaType;
import com.ss.android.ugc.aweme.external.MiniLunaPageParams;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.miniluna.DspType;
import com.ss.android.ugc.aweme.miniluna.diversion.MiniLunaDiversionPopupCenter;
import com.ss.android.ugc.aweme.miniluna.diversion.MiniLunaGuideUseLunaUtil;
import com.ss.android.ugc.aweme.player.player.PageContext;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.snackbar_control.NoticeBiz;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS252S0300000_29;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes42.dex */
public final class MiniLunaDiversionPopupCenter {
    public static final MiniLunaDiversionPopupCenter LIZ = new MiniLunaDiversionPopupCenter();
    public static final C2189971Aga LIZIZ = C807740Vfd.LIZ();
    public static DuxPopupNotice LIZJ;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class DiversionPopupShowResult {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ DiversionPopupShowResult[] $VALUES;
        public static final DiversionPopupShowResult FAIL_ACTIVITY_NULL;
        public static final DiversionPopupShowResult FAIL_COUNT;
        public static final DiversionPopupShowResult FAIL_DISABLE_BY_ABTEST;
        public static final DiversionPopupShowResult FAIL_INTERVAL;
        public static final DiversionPopupShowResult FAIL_INTERVAL_SAME_TYPE;
        public static final DiversionPopupShowResult FAIL_IN_BACKGROUND;
        public static final DiversionPopupShowResult FAIL_LUNA_INSTALLED;
        public static final DiversionPopupShowResult FAIL_NOT_IN_ABTEST;
        public static final DiversionPopupShowResult FAIL_SHOWING;
        public static final DiversionPopupShowResult FAIL_URL_NULL;
        public static final DiversionPopupShowResult FAIL_VIP_NOTICE_SHOWING;
        public static final DiversionPopupShowResult SUCCESS;
        public final int result;

        public static EnumEntries<DiversionPopupShowResult> getEntries() {
            return $ENTRIES;
        }

        public final int getResult() {
            return this.result;
        }

        public static DiversionPopupShowResult[] values() {
            return (DiversionPopupShowResult[]) $VALUES.clone();
        }

        static {
            DiversionPopupShowResult diversionPopupShowResult = new DiversionPopupShowResult("SUCCESS", 0, 0);
            SUCCESS = diversionPopupShowResult;
            DiversionPopupShowResult diversionPopupShowResult2 = new DiversionPopupShowResult("FAIL_COUNT", 1, 1);
            FAIL_COUNT = diversionPopupShowResult2;
            DiversionPopupShowResult diversionPopupShowResult3 = new DiversionPopupShowResult("FAIL_INTERVAL", 2, 2);
            FAIL_INTERVAL = diversionPopupShowResult3;
            DiversionPopupShowResult diversionPopupShowResult4 = new DiversionPopupShowResult("FAIL_INTERVAL_SAME_TYPE", 3, 3);
            FAIL_INTERVAL_SAME_TYPE = diversionPopupShowResult4;
            DiversionPopupShowResult diversionPopupShowResult5 = new DiversionPopupShowResult("FAIL_SHOWING", 4, 4);
            FAIL_SHOWING = diversionPopupShowResult5;
            DiversionPopupShowResult diversionPopupShowResult6 = new DiversionPopupShowResult("FAIL_URL_NULL", 5, 5);
            FAIL_URL_NULL = diversionPopupShowResult6;
            DiversionPopupShowResult diversionPopupShowResult7 = new DiversionPopupShowResult("FAIL_ACTIVITY_NULL", 6, 6);
            FAIL_ACTIVITY_NULL = diversionPopupShowResult7;
            DiversionPopupShowResult diversionPopupShowResult8 = new DiversionPopupShowResult("FAIL_VIP_NOTICE_SHOWING", 7, 7);
            FAIL_VIP_NOTICE_SHOWING = diversionPopupShowResult8;
            DiversionPopupShowResult diversionPopupShowResult9 = new DiversionPopupShowResult("FAIL_IN_BACKGROUND", 8, 8);
            FAIL_IN_BACKGROUND = diversionPopupShowResult9;
            DiversionPopupShowResult diversionPopupShowResult10 = new DiversionPopupShowResult("FAIL_LUNA_INSTALLED", 9, 9);
            FAIL_LUNA_INSTALLED = diversionPopupShowResult10;
            DiversionPopupShowResult diversionPopupShowResult11 = new DiversionPopupShowResult("FAIL_NOT_IN_ABTEST", 10, 10);
            FAIL_NOT_IN_ABTEST = diversionPopupShowResult11;
            DiversionPopupShowResult diversionPopupShowResult12 = new DiversionPopupShowResult("FAIL_DISABLE_BY_ABTEST", 11, 11);
            FAIL_DISABLE_BY_ABTEST = diversionPopupShowResult12;
            DiversionPopupShowResult[] diversionPopupShowResultArr = {diversionPopupShowResult, diversionPopupShowResult2, diversionPopupShowResult3, diversionPopupShowResult4, diversionPopupShowResult5, diversionPopupShowResult6, diversionPopupShowResult7, diversionPopupShowResult8, diversionPopupShowResult9, diversionPopupShowResult10, diversionPopupShowResult11, diversionPopupShowResult12};
            $VALUES = diversionPopupShowResultArr;
            $ENTRIES = EnumEntriesKt.enumEntries(diversionPopupShowResultArr);
        }

        public static DiversionPopupShowResult valueOf(String str) {
            return (DiversionPopupShowResult) Enum.valueOf(DiversionPopupShowResult.class, str);
        }

        public DiversionPopupShowResult(String str, int i, int i2) {
            this.result = i2;
        }
    }

    public static int LIZJ() {
        Lazy lazy = MusicKVUtils.LIZ;
        return ((Number) MusicKVUtils.LIZLLL("mini_luna_diversion_collect_count", 0)).intValue();
    }

    public static int LIZLLL() {
        Lazy lazy = MusicKVUtils.LIZ;
        return ((Number) MusicKVUtils.LIZLLL("mini_luna_diversion_collect_count_threshold", Integer.valueOf(LIZIZ.LIZ()))).intValue();
    }

    public static C2193121Alf LIZ(IPlayable iPlayable, DirectToLunaClickArea directToLunaClickArea) {
        return new C2193121Alf(DiversionFromAction.VIP_SONG, DirectToLunaType.POPUP, directToLunaClickArea, C2190521AhT.LIZ(iPlayable), 8);
    }

    public static void LJFF(JSONObject jSONObject, C2193131Alg c2193131Alg) throws JSONException {
        String str = c2193131Alg.LIZ;
        if (str == null) {
            str = "";
        }
        jSONObject.put("group_id", str);
        jSONObject.put("media_type", c2193131Alg.LIZIZ);
        jSONObject.put("group_payment_level", c2193131Alg.LIZJ);
        jSONObject.put("is_red_collected", C0IIE.LIZ(c2193131Alg.LIZLLL));
    }

    public static void LJI(JSONObject jSONObject, MiniLunaEnterData miniLunaEnterData) throws JSONException {
        String method;
        if (miniLunaEnterData == null) {
            return;
        }
        String str = miniLunaEnterData.a;
        String str2 = "";
        if (str == null) {
            str = "";
        }
        jSONObject.put("previous_page", str);
        EnterMiniMethod enterMiniMethod = miniLunaEnterData.b;
        if (enterMiniMethod == null || (method = enterMiniMethod.getMethod()) == null) {
            method = "";
        }
        jSONObject.put("enter_mini_method", method);
        String str3 = miniLunaEnterData.c;
        if (str3 == null) {
            str3 = "";
        }
        jSONObject.put("from_meta_song_id", str3);
        String str4 = miniLunaEnterData.d;
        if (str4 != null) {
            str2 = str4;
        }
        jSONObject.put("from_item_id", str2);
    }

    /* JADX WARN: Removed duplicated region for block: B:69:0x022d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJ(com.ss.android.ugc.aweme.player.player.PageContext r22, com.ss.android.ugc.aweme.apibean.miniluna.idl.IPlayable r23) {
        /*
            Method dump skipped, instructions count: 561
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.miniluna.diversion.MiniLunaDiversionPopupCenter.LJ(com.ss.android.ugc.aweme.player.player.PageContext, com.ss.android.ugc.aweme.apibean.miniluna.idl.IPlayable):void");
    }

    public static DiversionPopupShowResult LIZIZ(final IPlayable playable, final PageContext pageContext, final Function0 function0) {
        String strLJFF;
        DiversionPopupShowResult diversionPopupShowResult;
        MiniLunaPageParams miniLunaPageParams;
        Intrinsics.checkNotNullParameter(playable, "playable");
        if (DisableMiniDiversion.LIZIZ()) {
            diversionPopupShowResult = DiversionPopupShowResult.FAIL_DISABLE_BY_ABTEST;
        } else if (ActivityStack.isAppBackGround()) {
            diversionPopupShowResult = DiversionPopupShowResult.FAIL_IN_BACKGROUND;
        } else {
            DuxPopupNotice duxPopupNotice = LIZJ;
            if (duxPopupNotice != null && duxPopupNotice.isShowing()) {
                diversionPopupShowResult = DiversionPopupShowResult.FAIL_VIP_NOTICE_SHOWING;
            } else {
                String miniPage = null;
                LIZJ = null;
                Activity topActivity = ActivityStack.getTopActivity();
                if (topActivity == null) {
                    diversionPopupShowResult = DiversionPopupShowResult.FAIL_ACTIVITY_NULL;
                } else {
                    final String playableId = playable.getPlayableId();
                    DuxPopupNotice.Companion companion = DuxPopupNotice.Companion;
                    final DuxPopupNotice.Builder builder = new DuxPopupNotice.Builder(topActivity, new NoticeBiz() { // from class: X.19DY
                    });
                    builder.setUseButtonStyleAtEnd(true);
                    final boolean zLJIL = GuideUseLunaUtils.LJIL(false);
                    View view = new View(topActivity);
                    view.setVisibility(8);
                    builder.setLeftView(view);
                    if (zLJIL) {
                        strLJFF = C1900440zRf.LJFF(R.string.__res_0x7f115728);
                    } else {
                        strLJFF = C1900440zRf.LJFF(R.string.__res_0x7f115729);
                    }
                    builder.setLeftTitle(strLJFF);
                    final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
                    builder.setRightTextAttrs(new Function1<DuxButton, Unit>() { // from class: com.ss.android.ugc.aweme.miniluna.diversion.MiniLunaDiversionPopupCenter$showVipDiversionNotice$1$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(DuxButton duxButton) {
                            String strLJFF2;
                            DuxButton duxButton2 = duxButton;
                            Intrinsics.checkNotNullParameter(duxButton2, "<this>");
                            if (zLJIL) {
                                strLJFF2 = C1900440zRf.LJFF(R.string.__res_0x7f115726);
                            } else {
                                strLJFF2 = C1900440zRf.LJFF(R.string.__res_0x7f115727);
                            }
                            duxButton2.setText(strLJFF2);
                            duxButton2.setTextColor(C1900440zRf.LIZ(R.color.ConstTextInverse, null));
                            duxButton2.setBackgroundTintList(ColorStateList.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#121212")));
                            final Ref.BooleanRef booleanRef2 = booleanRef;
                            final DuxPopupNotice.Builder builder2 = builder;
                            final String str = playableId;
                            final IPlayable iPlayable = playable;
                            final PageContext pageContext2 = pageContext;
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxButton2, new View.OnClickListener() { // from class: X.1Aiu
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view2) {
                                    ViewEventTracker.onViewClick(view2);
                                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                                        LIZ(this, view2);
                                    } else {
                                        OperateMonitor.onClick(view2, ViewOnClickListenerC2191411Aiu.class.getName());
                                        LIZ(this, view2);
                                    }
                                }

                                public static void LIZ(ViewOnClickListenerC2191411Aiu viewOnClickListenerC2191411Aiu, View view2) {
                                    booleanRef2.element = true;
                                    DuxPopupNotice popupNoticeDelegate = builder2.getPopupNoticeDelegate();
                                    String simpleName = null;
                                    if (popupNoticeDelegate != null) {
                                        popupNoticeDelegate.hide(DuxPopupNotice.HideReason.HIDE_MANUAL);
                                    }
                                    MiniLunaGuideUseLunaUtil miniLunaGuideUseLunaUtil = MiniLunaGuideUseLunaUtil.LIZ;
                                    String str2 = str;
                                    GuideUseLunaScene guideUseLunaSceneLIZ = C2199171AvQ.LIZ(GuideUseLunaScene.MINI_LUNA_VIP_AUDITION_POPUP);
                                    String str3 = str;
                                    MiniLunaGuideUseLunaUtil.LIZ(miniLunaGuideUseLunaUtil, str2, null, guideUseLunaSceneLIZ, new C2196381Aqv(str3, "", null, null, null, str3, DiversionFromAction.VIP_SONG.getFrom(), null, null, null, 924), null, false, null, null, null, null, 8176);
                                    MiniLunaDiversionPopupCenter miniLunaDiversionPopupCenter = MiniLunaDiversionPopupCenter.LIZ;
                                    IPlayable iPlayable2 = iPlayable;
                                    DirectToLunaClickArea directToLunaClickArea = DirectToLunaClickArea.CONFIRM;
                                    miniLunaDiversionPopupCenter.getClass();
                                    MiniLunaLoggerUtil.LJIJI(C2189291AfU.LIZ(pageContext2, DspType.MINI), MiniLunaDiversionPopupCenter.LIZ(iPlayable2, directToLunaClickArea), null);
                                    try {
                                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                            String strLIZ = v2.LIZ();
                                            StringBuilder sb = new StringBuilder();
                                            sb.append(System.currentTimeMillis());
                                            sb.append(",2,");
                                            sb.append(viewOnClickListenerC2191411Aiu.toString());
                                            sb.append(',');
                                            if (view2 != null) {
                                                simpleName = view2.getClass().getSimpleName();
                                            }
                                            sb.append(simpleName);
                                            sb.append(',');
                                            sb.append(strLIZ);
                                            C0XNL.LIZJ.LIZ(sb.toString());
                                        }
                                    } catch (Exception e) {
                                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min4.div.MiniLunaDiversionPopupCenter$showVipDiversionNotice$1$2$1", "com_ss_android_ugc_aweme_miniluna_diversion_MiniLunaDiversionPopupCenter$showVipDiversionNotice$1$2$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                                    }
                                }
                            });
                            return Unit.INSTANCE;
                        }
                    });
                    builder.setRightIconAttrs(new ALambdaS252S0300000_29(builder, playable, pageContext, 15));
                    builder.setDuration(ImSdkSlowDbOpCostLimitSettings.DEFAULT);
                    builder.setHideCallback(new InterfaceC21314718Ms() { // from class: X.18Mt
                        @Override // X.InterfaceC21314718Ms
                        public final void LIZIZ(DuxPopupNotice duxPopupNotice2, DuxPopupNotice.HideReason hideReason) {
                            C1460505gu.LIZ(duxPopupNotice2, hideReason);
                        }

                        @Override // X.InterfaceC21314718Ms
                        public final void LIZ(DuxPopupNotice obj, DuxPopupNotice.HideReason reason) {
                            Function0<Unit> function02;
                            Intrinsics.checkNotNullParameter(obj, "obj");
                            Intrinsics.checkNotNullParameter(reason, "reason");
                            MiniLunaDiversionPopupCenter.LIZJ = null;
                            if (!booleanRef.element && (function02 = function0) != null) {
                                function02.invoke();
                            }
                        }
                    });
                    builder.setYOffset(C1098904Bk.LIZIZ(-46));
                    DuxPopupNotice duxPopupNoticeBuild = builder.build();
                    LIZJ = duxPopupNoticeBuild;
                    if (duxPopupNoticeBuild != null) {
                        duxPopupNoticeBuild.show();
                    }
                    MiniLunaLoggerUtil.LJIJJ(C2189291AfU.LIZ(pageContext, DspType.MINI), LIZ(playable, null), null);
                    DiversionFromAction diversionFromAction = DiversionFromAction.VIP_SONG;
                    if (pageContext != null && (miniLunaPageParams = pageContext.f) != null) {
                        miniPage = miniLunaPageParams.getMiniPage();
                    }
                    C2189261AfR.LIZIZ.LIZIZ(new C19902512nE(diversionFromAction, miniPage));
                    diversionPopupShowResult = DiversionPopupShowResult.SUCCESS;
                }
            }
        }
        int result = diversionPopupShowResult.getResult();
        String trackId = playable.getPlayableId();
        Intrinsics.checkNotNullParameter(trackId, "trackId");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("result", result);
        eventMapBuilderNewBuilder.appendParam("track_id", trackId);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("mini_luna_vip_diversion_popup_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil", "com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil", "logMiniLunaVipDiversionShowResult", "(ILjava/lang/String;)V", "0");
        return diversionPopupShowResult;
    }
}
