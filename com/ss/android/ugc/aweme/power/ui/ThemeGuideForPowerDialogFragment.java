package com.ss.android.ugc.aweme.power.ui;

import X.C0X4Y;
import X.C0X56;
import X.C1109304Fk;
import X.C189400hN;
import X.C20038213Lt;
import Y.ACListenerS253S0200000_20;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.dux.infopanel.DuxInfoPanelView;
import com.bytedance.dux.infopanel.action.DuxInfoPanelDoubleBtnActionView;
import com.bytedance.dux.panel.DuxBasicPanelFragment;
import com.bytedance.dux.panel.header.BasicPanelDefaultHeader;
import com.bytedance.ies.dmt.ui.dialog.DmtDialog;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.setting.theme.ThemeSwitchActivity;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes14.dex */
public final class ThemeGuideForPowerDialogFragment extends DuxBasicPanelFragment {
    public boolean enterConfirm;
    public DuxInfoPanelDoubleBtnActionView infoPanelBtnView;
    public C1109304Fk infoPanelEntranceView;
    public DuxInfoPanelView infoPanelView;

    @Override // com.bytedance.dux.panel.DuxBasicPanelFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/power/ui/ThemeGuideForPowerDialogFragment";
    }

    @Override // com.bytedance.dux.panel.DuxBasicPanelFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "ThemeGuideForPowerDialogFragment";
    }

    @Override // com.bytedance.dux.panel.DuxBasicPanelFragment, androidx.fragment.app.DialogFragment
    public void dismiss() {
        super.dismiss();
        Keva keva = C0X56.b;
        if (!C0X56.n && !this.enterConfirm) {
            C20038213Lt.LIZ().LIZIZ(0L, new Runnable() { // from class: X.0X4w
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Keva keva2 = C0X56.b;
                    C0X55.LIZ();
                }
            });
        }
    }

    public final void jumpToBgSettingPage() {
        String string;
        Bundle arguments = getArguments();
        if (arguments == null || (string = arguments.getString("enter_from")) == null) {
            string = "";
        }
        Intent intent = new Intent(requireContext(), (Class<?>) ThemeSwitchActivity.class);
        intent.putExtra("previousPage", string);
        startActivity(intent);
        C0X56.n = true;
        C0X56.b.storeBoolean(C0X56.g, C0X56.n);
        dismiss();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Context context = getContext();
        Intrinsics.checkNotNull(context);
        BasicPanelDefaultHeader basicPanelDefaultHeader = new BasicPanelDefaultHeader(context, null, null, false, false, 30, null);
        basicPanelDefaultHeader.LJIIIZ();
        basicPanelDefaultHeader.setOnCloseClickListener(new ACListenerS40S0100000_2(this, 3439));
        setPanelHeader(basicPanelDefaultHeader);
        setFloatHeader(true);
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

    public final void useTraditionalMode(Context context) {
        if (context == null || TiktokSkinHelper.isNightMode()) {
            return;
        }
        DmtDialog.Builder builder = new DmtDialog.Builder(getContext());
        builder.setTitle(R.string.__res_0x7f117f67);
        builder.setMessage(R.string.__res_0x7f117f66);
        builder.setPositiveButton(R.string.__res_0x7f117bbd, new ACListenerS253S0200000_20(this, context, 7));
        builder.setNegativeButton(R.string.__res_0x7f110cca, new DialogInterface.OnClickListener() { // from class: X.0X4v
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                C20038213Lt.LIZ().LIZIZ(0L, new Runnable() { // from class: X.0X4y
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        Keva keva = C0X56.b;
                        C0X55.LIZ();
                    }
                });
                dialogInterface.dismiss();
            }
        });
        builder.create().showDmtDialog();
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [T, kotlin.Unit] */
    @Override // com.bytedance.dux.panel.DuxBasicPanelFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        C1109304Fk c1109304Fk = this.infoPanelEntranceView;
        if (c1109304Fk != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c1109304Fk, new ACListenerS40S0100000_2(this, 3440));
        }
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        CallResult callResult = callScope.getCallResult();
        DuxInfoPanelDoubleBtnActionView duxInfoPanelDoubleBtnActionView = this.infoPanelBtnView;
        if (duxInfoPanelDoubleBtnActionView != null) {
            duxInfoPanelDoubleBtnActionView.configLeftBtn("暂不切换", new ACListenerS40S0100000_2(this, 3441));
        }
        DuxInfoPanelDoubleBtnActionView duxInfoPanelDoubleBtnActionView2 = this.infoPanelBtnView;
        if (duxInfoPanelDoubleBtnActionView2 != null) {
            duxInfoPanelDoubleBtnActionView2.configRightBtn("好的", new ACListenerS40S0100000_2(this, 3442));
        }
        ?? r1 = Unit.INSTANCE;
        callResult.value = r1;
        callScope.setHasMatched(true);
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = r1;
        }
        callScope.getCallResult();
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
        duxInfoPanelView.setTitle("建议使用抖音经典模式");
        duxInfoPanelView.setDesc("可以降低手机发热，延长电量使用时间");
        int i = C189400hN.LIZ;
        if (i == 2 || i == 3) {
            Context context3 = duxInfoPanelView.getContext();
            Intrinsics.checkNotNull(context3);
            C1109304Fk c1109304Fk = new C1109304Fk(context3);
            c1109304Fk.setEntranceText("背景设置");
            this.infoPanelEntranceView = c1109304Fk;
            DuxInfoPanelView.D1(duxInfoPanelView, c1109304Fk);
        }
        return duxInfoPanelView;
    }
}
