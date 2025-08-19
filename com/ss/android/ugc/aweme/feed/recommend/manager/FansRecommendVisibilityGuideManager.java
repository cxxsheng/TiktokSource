package com.ss.android.ugc.aweme.feed.recommend.manager;

import X.AnonymousClass1164;
import X.C18FJ;
import X.C1D3J;
import X.C1D3K;
import X.C1D5L;
import X.C2236131CXg;
import X.C2240381Cfh;
import X.C430401f9;
import X.C831970Wdc;
import X.InterfaceC2285111EPq;
import Y.ACListenerS40S0100000_2;
import Y.ADListenerS727S0100000_48;
import android.view.View;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.dux.panel.DuxBasicPanel;
import com.bytedance.dux.panel.header.BasicPanelDefaultHeader;
import com.bytedance.dux.popupNotice.DuxPopupNotice;
import com.bytedance.ies.abmock.ABManager;
import com.im.infra.utils.NullableExtensionsKt;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.model.AccountListenerParam;
import com.ss.android.ugc.aweme.account.service.AccountService;
import com.ss.android.ugc.aweme.account.service.IAccountService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.recommend.experiment.FansRecommendVisibilityGuideSettings;
import com.ss.android.ugc.aweme.feed.recommend.manager.FansRecommendVisibilityGuideManager;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.service.IIMService;
import com.ss.android.ugc.aweme.im.service.service.IExternalUtilService;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.snackbar_control.NoticeBiz;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS353S0000000_1;
import kotlin.jvm.internal.ALambdaS511S0200000_38;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.ALambdaS984S0100000_48;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes44.dex */
public final class FansRecommendVisibilityGuideManager {
    public static final FansRecommendVisibilityGuideManager LIZ = new FansRecommendVisibilityGuideManager();
    public static final CopyOnWriteArraySet<String> LIZIZ = new CopyOnWriteArraySet<>();
    public static boolean LIZJ;
    public static boolean LIZLLL;

    static {
        AccountService.LIZLLL().addLoginOrLogoutListener(new IAccountService.ILoginOrLogoutListener() { // from class: X.1D3I
            @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
            public final /* synthetic */ AccountListenerParam getListenerParam() {
                return IAccountService.ILoginOrLogoutListener.CC.$default$getListenerParam(this);
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
            public final String getListenerTag() {
                return "FansRecommendVisibilityGuideManager";
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
            public final void onAccountResult(int i, boolean z, int i2, User user) {
                if (!z) {
                    return;
                }
                if (i != 1 && i != 2 && i != 3) {
                    return;
                }
                FansRecommendVisibilityGuideManager.LIZ.getClass();
                FansRecommendVisibilityGuideManager.LIZJ("账号切换事件");
                FansRecommendVisibilityGuideManager.LIZIZ.clear();
            }
        });
    }

    public static boolean LIZ() {
        Boolean boolValueOf;
        Integer value;
        IExternalUtilService utilService;
        if (!ABManager.getInstance().getBooleanValue(true, "fans_recommend_visibility_guide_exp", 31744, false)) {
            LIZJ("guideCommonCondition false: 未命中实验");
            return false;
        }
        IIMService iIMService = IMProxy.get();
        if (iIMService != null && (utilService = iIMService.getUtilService()) != null) {
            boolValueOf = Boolean.valueOf(utilService.LJIILJJIL());
        } else {
            boolValueOf = null;
        }
        if (!NullableExtensionsKt.LIZ(boolValueOf)) {
            LIZJ("guideCommonCondition false: 非万粉");
            return false;
        }
        MutableLiveData<Integer> mutableLiveDataLJIJ = AnonymousClass1164.LIZIZ.LJIIJJI().LJIJ();
        if (mutableLiveDataLJIJ != null && (value = mutableLiveDataLJIJ.getValue()) != null && value.intValue() == 1) {
            LIZJ("guideCommonCondition false: 已开启粉丝可见");
            return false;
        }
        if (!C430401f9.LIZ().getBoolean("key_boolean_ever_set", false)) {
            return true;
        }
        LIZJ("guideCommonCondition false: 曾经开启过粉丝可见");
        return false;
    }

    public static void LIZJ(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        ALog.i("FansRecommendVisibilityGuideManager", msg);
    }

    public static boolean LIZIZ(Aweme aweme) {
        if (aweme == null) {
            LIZJ("isShowEducationTextAweme false: aweme 为空");
            return false;
        }
        if (!LIZIZ.contains(aweme.getAid())) {
            LIZJ("isShowEducationTextAweme false: 不包含该 aid");
            return false;
        }
        return true;
    }

    public static void LIZLLL(String str) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("action_type", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("recommend_to_fans_popup", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.recommend.manager.FansRecommendVisibilityGuideManager", "com.ss.android.ugc.aweme.feed.recommend.manager.FansRecommendVisibilityGuideManager", "mobDialog", "(Ljava/lang/String;)V", "0");
    }

    public static void LJ(String str) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("action_type", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("recommend_to_fans_snackbar", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.recommend.manager.FansRecommendVisibilityGuideManager", "com.ss.android.ugc.aweme.feed.recommend.manager.FansRecommendVisibilityGuideManager", "mobSnackBar", "(Ljava/lang/String;)V", "0");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v5, types: [T, androidx.fragment.app.DialogFragment, com.bytedance.dux.panel.DuxBasicPanel] */
    public static DialogFragment LJFF(FragmentActivity fragmentActivity, Function0 function0) {
        FragmentManager supportFragmentManager;
        boolean z;
        BasicPanelDefaultHeader basicPanelDefaultHeader;
        if (fragmentActivity != null && (supportFragmentManager = fragmentActivity.getSupportFragmentManager()) != null) {
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            LIZLLL = false;
            if (C2236131CXg.LIZ().LIZLLL() == 1) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                C831970Wdc c831970Wdc = new C831970Wdc(fragmentActivity, false);
                View view = c831970Wdc.LJII;
                view.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(view.getContext(), R.color.__res_0x7f060167));
                basicPanelDefaultHeader = c831970Wdc;
            } else {
                BasicPanelDefaultHeader basicPanelDefaultHeader2 = new BasicPanelDefaultHeader(fragmentActivity, null, null, false, false, 30, null);
                basicPanelDefaultHeader2.setOnCloseClickListener(new ACListenerS40S0100000_2(objectRef, 2122));
                basicPanelDefaultHeader2.LJFF(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(basicPanelDefaultHeader2.LIZ, R.color.__res_0x7f060167));
                basicPanelDefaultHeader = basicPanelDefaultHeader2;
            }
            DuxBasicPanel.Builder builder = new DuxBasicPanel.Builder(0, false, false, null, null, false, false, false, null, false, null, null, false, false, null, false, false, null, false, 524287, null);
            builder.maxPanelHeight(ScreenUtils.getScreenHeight(fragmentActivity));
            builder.adaptNavBarColor(true, Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(fragmentActivity, R.color.__res_0x7f060167)));
            builder.header(basicPanelDefaultHeader);
            C2240381Cfh c2240381Cfh = new C2240381Cfh(fragmentActivity);
            c2240381Cfh.setConfirmListener(new ALambdaS984S0100000_48(objectRef, (Ref.ObjectRef<DuxBasicPanel>) 16));
            c2240381Cfh.setCancelListener(new ALambdaS847S0100000_16(objectRef, (Ref.ObjectRef<DuxBasicPanel>) 308));
            builder.content(c2240381Cfh);
            ADListenerS727S0100000_48 aDListenerS727S0100000_48 = new ADListenerS727S0100000_48(function0, 4);
            builder.getClass();
            builder.LJIIJJI = aDListenerS727S0100000_48;
            ?? Build = builder.build();
            objectRef.element = Build;
            Build.show(supportFragmentManager, "familiar_recommend_dialog");
            ((C1D5L) C1D3J.LJII.LJI.getValue()).trigger();
            ((C1D5L) C1D3K.LJII.LJI.getValue()).trigger();
            LIZLLL("show");
            return (DialogFragment) objectRef.element;
        }
        return null;
    }

    public static void LJI(final FragmentActivity activity, final Function0 dismissCallback) {
        String strLJ;
        String strLJFF;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(dismissCallback, "dismissCallback");
        C1D3K c1d3k = C1D3K.LJII;
        ((C1D5L) c1d3k.LJ.getValue()).trigger();
        ((C1D5L) c1d3k.LJFF.getValue()).trigger();
        LIZJ = false;
        DuxPopupNotice.Companion companion = DuxPopupNotice.Companion;
        final DuxPopupNotice.Builder builder = new DuxPopupNotice.Builder(activity, new NoticeBiz() { // from class: X.19DO
        });
        C18FJ c18fjLIZIZ = FansRecommendVisibilityGuideSettings.LIZ().LIZIZ();
        if (c18fjLIZIZ == null || (strLJ = c18fjLIZIZ.LJ()) == null) {
            strLJ = "让粉丝也能看到你的推荐";
        }
        builder.setLeftTitle(strLJ);
        builder.setLeftIcon(R.drawable.__res_0x7f081e9a);
        C18FJ c18fjLIZIZ2 = FansRecommendVisibilityGuideSettings.LIZ().LIZIZ();
        if (c18fjLIZIZ2 == null || (strLJFF = c18fjLIZIZ2.LJFF()) == null) {
            strLJFF = "去设置";
        }
        builder.setRightTitle(strLJFF);
        builder.setRightIconAttrs(AFLambdaS353S0000000_1.get$arr$(274));
        builder.setPopViewClickAction(new ALambdaS511S0200000_38(activity, (FragmentActivity) dismissCallback, (Function0<Unit>) 41));
        builder.setDuration(5000L);
        builder.setCallback(new InterfaceC2285111EPq() { // from class: X.11AT
            @Override // X.InterfaceC2285111EPq
            public final void LIZ(DuxPopupNotice obj) {
                Intrinsics.checkNotNullParameter(obj, "obj");
            }

            @Override // X.InterfaceC2285111EPq
            public final void LIZIZ(DuxPopupNotice obj) {
                Intrinsics.checkNotNullParameter(obj, "obj");
            }

            @Override // X.InterfaceC2285111EPq
            public final void LIZJ(DuxPopupNotice obj) {
                Intrinsics.checkNotNullParameter(obj, "obj");
                if (!FansRecommendVisibilityGuideManager.LIZJ) {
                    dismissCallback.invoke();
                }
                FansRecommendVisibilityGuideManager.LIZJ = false;
            }

            @Override // X.InterfaceC2285111EPq
            public final void LIZLLL(DuxPopupNotice obj) {
                Intrinsics.checkNotNullParameter(obj, "obj");
                FansRecommendVisibilityGuideManager.LIZ.getClass();
                FansRecommendVisibilityGuideManager.LJ("show");
                InterfaceC19335410dx interfaceC19335410dxLJIILL = C2264311DdC.LIZIZ.LJIILL();
                final DuxPopupNotice.Builder builder2 = builder;
                final FragmentActivity fragmentActivity = activity;
                interfaceC19335410dxLJIILL.LIZIZ(new C11AN() { // from class: X.11AS
                    @Override // X.C11AN
                    public final boolean LIZIZ() {
                        return true;
                    }

                    @Override // X.C11AN
                    public final LifecycleOwner getLifecycleOwner() {
                        return fragmentActivity;
                    }

                    @Override // X.C11AN
                    public final Object LIZ() {
                        return builder2.getPopupNoticeDelegate();
                    }

                    @Override // X.C11AN
                    public final void hide() {
                        DuxPopupNotice popupNoticeDelegate = builder2.getPopupNoticeDelegate();
                        if (popupNoticeDelegate != null) {
                            popupNoticeDelegate.hide(DuxPopupNotice.HideReason.HIDE_MANUAL);
                        }
                    }
                });
            }
        });
        builder.setOutsideTouchable(true);
        builder.setCloseLastNotice(true);
        builder.build().show();
    }
}
