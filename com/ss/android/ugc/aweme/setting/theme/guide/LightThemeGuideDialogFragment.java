package com.ss.android.ugc.aweme.setting.theme.guide;

import X.C0X4Y;
import X.C1109304Fk;
import X.C1273204rn;
import X.C2256591DDy;
import X.C846920X4d;
import X.C847090X4u;
import X.InterfaceC2256481DDn;
import Y.ACListenerS253S0200000_20;
import Y.ACListenerS40S0100000_2;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.fragment.app.FragmentManager;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.infopanel.DuxInfoPanelView;
import com.bytedance.dux.infopanel.action.DuxInfoPanelDoubleBtnActionView;
import com.bytedance.dux.panel.DuxBasicPanelFragment;
import com.bytedance.dux.panel.header.BasicPanelDefaultHeader;
import com.bytedance.ies.dmt.ui.dialog.DmtDialog;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.pad_api.common.custom_view.IPadCustomViewService;
import com.ss.android.ugc.aweme.pad_impl.common.custom_view.PadCustomViewServiceImpl;
import com.ss.android.ugc.aweme.profile.util.extensions.LayoutParamExtensionsKt;
import com.ss.android.ugc.aweme.setting.DyLiteThemeGuideDialogStyle;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.setting.theme.ThemeSwitchActivity;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS545S0200000_20;
import kotlin.jvm.internal.ALambdaS833S0100000_2;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes14.dex */
public final class LightThemeGuideDialogFragment extends DuxBasicPanelFragment implements InterfaceC2256481DDn {
    public static final C846920X4d Companion = new Object() { // from class: X.0X4d
    };
    public static final String TAG = "ATheme_GuideDialog";
    public DuxInfoPanelDoubleBtnActionView infoPanelBtnView;
    public C1109304Fk infoPanelEntranceView;
    public DuxInfoPanelView infoPanelView;
    public final Function0<Unit> doNothingAction = new ALambdaS851S0100000_20(this, 696);
    public final Function0<Unit> jumpToBgSettingPageAction = new ALambdaS851S0100000_20(this, 697);
    public final Function0<Unit> switchToNightAction = new ALambdaS833S0100000_2(this, 385);
    public final Function0<Unit> switchToLightAction = new ALambdaS851S0100000_20(this, 698);

    @Override // com.bytedance.dux.panel.DuxBasicPanelFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/setting/theme/guide/LightThemeGuideDialogFragment";
    }

    @Override // com.bytedance.dux.panel.DuxBasicPanelFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "LightThemeGuideDialogFragment";
    }

    public final Function0<Unit> getDoNothingAction() {
        return this.doNothingAction;
    }

    public final Function0<Unit> getJumpToBgSettingPageAction() {
        return this.jumpToBgSettingPageAction;
    }

    public final Function0<Unit> getSwitchToLightAction() {
        return this.switchToLightAction;
    }

    public final Function0<Unit> getSwitchToNightAction() {
        return this.switchToNightAction;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
    }

    @Override // X.InterfaceC2256481DDn
    public C2256591DDy getPadAdaptDialogConfig() {
        return C1273204rn.LIZ();
    }

    @Override // X.InterfaceC2256481DDn
    public void executePadAdaptOperation() {
        try {
            DuxInfoPanelView duxInfoPanelView = this.infoPanelView;
            if (duxInfoPanelView != null) {
                ViewGroup customContainer = duxInfoPanelView.getCustomContainer();
                if (customContainer != null) {
                    LayoutParamExtensionsKt.setLayoutMarginBottom(customContainer, (int) UIUtils.dip2Px(getContext(), 20.0f));
                }
                DuxInfoPanelDoubleBtnActionView duxInfoPanelDoubleBtnActionView = this.infoPanelBtnView;
                if (duxInfoPanelDoubleBtnActionView != null) {
                    LayoutParamExtensionsKt.setLayoutMarginBottom(duxInfoPanelDoubleBtnActionView, (int) UIUtils.dip2Px(getContext(), 20.0f));
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.set.the.gu.lig15", "exepadada1ope1", "java/lang/Exception", ProfileManager.VERSION);
            CrashlyticsWrapper.log(TAG, "executePadAdaptOperation failed.");
        }
    }

    public final void jumpToBgSettingPage() {
        String string;
        String str;
        Bundle arguments = getArguments();
        if (arguments == null || (string = arguments.getString("enter_from")) == null) {
            string = "";
        }
        Intent intent = new Intent(requireContext(), (Class<?>) ThemeSwitchActivity.class);
        intent.putExtra("previousPage", string);
        startActivity(intent);
        dismiss();
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        eventMapBuilder.appendParam("enter_from", string);
        if (TiktokSkinHelper.isNightMode()) {
            str = "dark";
        } else {
            str = "light";
        }
        eventMapBuilder.appendParam("current_theme", str);
        C0X4Y.LIZIZ("click_theme_popup", eventMapBuilder.builder());
    }

    public final Function0<Unit> getActionRunnable(DyLiteThemeGuideDialogStyle.BtnAction btnAction) {
        int i = C847090X4u.LIZ[btnAction.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i == 4) {
                        return this.jumpToBgSettingPageAction;
                    }
                    throw new NoWhenBranchMatchedException();
                }
                return this.switchToLightAction;
            }
            return this.switchToNightAction;
        }
        return this.doNothingAction;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Context context = getContext();
        Intrinsics.checkNotNull(context);
        BasicPanelDefaultHeader basicPanelDefaultHeader = new BasicPanelDefaultHeader(context, null, null, false, false, 30, null);
        basicPanelDefaultHeader.LJIIIZ();
        basicPanelDefaultHeader.setOnCloseClickListener(new ACListenerS40S0100000_2(this, 3766));
        setPanelHeader(basicPanelDefaultHeader);
        setFloatHeader(true);
    }

    @Override // com.bytedance.dux.panel.DuxBasicPanelFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        if (PadCustomViewServiceImpl.LIZIZ().LJI()) {
            IPadCustomViewService iPadCustomViewServiceLIZIZ = PadCustomViewServiceImpl.LIZIZ();
            Context contextRequireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            return iPadCustomViewServiceLIZIZ.LJIIZILJ(this, contextRequireContext, R.style.__res_0x7f120ab5, new ALambdaS545S0200000_20(this, bundle, 85));
        }
        return super.onCreateDialog(bundle);
    }

    public final void trySaveSetting(int i) {
        C0X4Y.LIZ("try save setting");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setting current: ");
        sb.append(i);
        C0X4Y.LIZ(StringBuilderCache.release(sb));
        if (i == 0) {
            TiktokSkinHelper.goToNightMode();
        } else {
            TiktokSkinHelper.goToDayMode();
        }
    }

    public final void useLightMode(Context context) {
        if (context == null || !TiktokSkinHelper.isNightMode()) {
            return;
        }
        DmtDialog.Builder builder = new DmtDialog.Builder(getContext());
        builder.setTitle(R.string.__res_0x7f117f67);
        builder.setMessage(R.string.__res_0x7f117f66);
        builder.setPositiveButton(R.string.__res_0x7f117bbd, new ACListenerS253S0200000_20(this, context, 8));
        builder.setNegativeButton(R.string.__res_0x7f110cca, new DialogInterface.OnClickListener() { // from class: X.0X4s
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                dialogInterface.dismiss();
            }
        });
        builder.create().showDmtDialog();
    }

    public final void useTraditionalMode(Context context) {
        if (context == null || TiktokSkinHelper.isNightMode()) {
            return;
        }
        DmtDialog.Builder builder = new DmtDialog.Builder(getContext());
        builder.setTitle(R.string.__res_0x7f117f67);
        builder.setMessage(R.string.__res_0x7f117f66);
        builder.setPositiveButton(R.string.__res_0x7f117bbd, new ACListenerS253S0200000_20(this, context, 9));
        builder.setNegativeButton(R.string.__res_0x7f110cca, new DialogInterface.OnClickListener() { // from class: X.0X4t
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                dialogInterface.dismiss();
            }
        });
        builder.create().showDmtDialog();
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [T, kotlin.Unit] */
    @Override // com.bytedance.dux.panel.DuxBasicPanelFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        C1109304Fk c1109304Fk = this.infoPanelEntranceView;
        if (c1109304Fk != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c1109304Fk, new ACListenerS40S0100000_2(this, 3767));
        }
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            CallResult callResult = callScope.getCallResult();
            DuxInfoPanelDoubleBtnActionView duxInfoPanelDoubleBtnActionView = this.infoPanelBtnView;
            if (duxInfoPanelDoubleBtnActionView != null) {
                duxInfoPanelDoubleBtnActionView.configLeftBtn("使用经典模式", new ACListenerS40S0100000_2(this, 3768));
            }
            DuxInfoPanelDoubleBtnActionView duxInfoPanelDoubleBtnActionView2 = this.infoPanelBtnView;
            if (duxInfoPanelDoubleBtnActionView2 != null) {
                duxInfoPanelDoubleBtnActionView2.configRightBtn("好的", new ACListenerS40S0100000_2(this, 3769));
            }
            callResult.value = Unit.INSTANCE;
        }
        callScope.getCallResult();
    }

    @Override // androidx.fragment.app.DialogFragment
    public void show(FragmentManager manager, String str) {
        String string;
        String str2;
        Intrinsics.checkNotNullParameter(manager, "manager");
        if (!manager.isStateSaved()) {
            super.show(manager, str);
            Keva.getRepo("setting").storeBoolean("shown_theme_guide", true);
            EventMapBuilder eventMapBuilder = new EventMapBuilder();
            Bundle arguments = getArguments();
            if (arguments == null || (string = arguments.getString("enter_from")) == null) {
                string = "";
            }
            eventMapBuilder.appendParam("enter_from", string);
            if (TiktokSkinHelper.isNightMode()) {
                str2 = "dark";
            } else {
                str2 = "light";
            }
            eventMapBuilder.appendParam("current_theme", str2);
            C0X4Y.LIZIZ("show_theme_popup", eventMapBuilder.builder());
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Context context = getContext();
        Intrinsics.checkNotNull(context);
        DuxInfoPanelView duxInfoPanelView = new DuxInfoPanelView(context, 0);
        this.infoPanelView = duxInfoPanelView;
        Context context2 = duxInfoPanelView.getContext();
        Intrinsics.checkNotNull(context2);
        DuxInfoPanelDoubleBtnActionView duxInfoPanelDoubleBtnActionView = new DuxInfoPanelDoubleBtnActionView(context2, DuxInfoPanelDoubleBtnActionView.Style.PRIMARY_SECONDARY, false, 12);
        this.infoPanelBtnView = duxInfoPanelDoubleBtnActionView;
        duxInfoPanelView.setBottomActionView(duxInfoPanelDoubleBtnActionView, false);
        duxInfoPanelView.getTopImgView().setImageResource(R.drawable.__res_0x7f0858a4);
        ImageView topImgView = duxInfoPanelView.getTopImgView();
        ViewGroup.LayoutParams layoutParams = duxInfoPanelView.getTopImgView().getLayoutParams();
        float f = 169;
        layoutParams.width = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        layoutParams.height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(topImgView, layoutParams);
        duxInfoPanelView.setTitle("欢迎体验抖音浅色模式");
        duxInfoPanelView.setDesc("您也可以在背景设置中进行更多操作");
        Context context3 = duxInfoPanelView.getContext();
        Intrinsics.checkNotNull(context3);
        C1109304Fk c1109304Fk = new C1109304Fk(context3);
        c1109304Fk.setEntranceText("背景设置");
        this.infoPanelEntranceView = c1109304Fk;
        DuxInfoPanelView.D1(duxInfoPanelView, c1109304Fk);
        return duxInfoPanelView;
    }
}
