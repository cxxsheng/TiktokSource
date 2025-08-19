package com.ss.android.ugc.aweme.dsp.collect.shareguide;

import X.C0W6B;
import X.C2192441AkZ;
import Y.ACListenerS40S0100000_2;
import Y.AConsumerS90S0100000_2;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.DeviceUtils;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.widget.setting.checkable.DmtSettingSwitch;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.dsp.guider.CompleteMethod;
import com.ss.android.ugc.aweme.dsp.guider.DspTutorialType;
import com.ss.android.ugc.aweme.dsp.guider.OpenType;
import com.ss.android.ugc.aweme.profile.ProfileServiceImpl;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import io.reactivex.Single;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.Arrays;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS886S0100000_2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class MDShareCollectionGuideDialog extends BottomSheetDialog implements C0W6B {
    public boolean mClickConfirmToClose;
    public Disposable mDisposable;
    public int mInitPrivacyStatus;
    public DmtSettingSwitch mSwitchBtn;
    public View mSwitchBtnLy;
    public int privacyStatus;

    public final int getPrivacyStatus() {
        return this.privacyStatus;
    }

    @Override // X.C0W6B
    public void onChangeFailed() throws Resources.NotFoundException {
        String string;
        Context context = getContext();
        Resources resources = getContext().getResources();
        if (resources != null) {
            string = resources.getString(R.string.__res_0x7f115739);
        } else {
            string = null;
        }
        UIUtils.displayToast(context, string);
    }

    @Override // X.C0W6B
    public void onChangeSuccess() {
        int i;
        DmtSettingSwitch dmtSettingSwitch = this.mSwitchBtn;
        if (dmtSettingSwitch != null && dmtSettingSwitch.isChecked()) {
            i = 0;
        } else {
            i = 2;
        }
        setSwitchBtnStatus(i, false);
    }

    private final void setDialogStyle() {
        View viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById;
        Window window = getWindow();
        if (window != null && (viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById(window, R.id.ehu)) != null) {
            viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getContext().getResources(), R.color.transparent));
            BottomSheetBehavior bottomSheetBehaviorFrom = BottomSheetBehavior.from(viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById);
            bottomSheetBehaviorFrom.setSkipCollapsed(true);
            bottomSheetBehaviorFrom.setState(3);
        }
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        CompleteMethod completeMethod;
        Disposable disposable = this.mDisposable;
        if (disposable != null) {
            disposable.dispose();
        }
        DspTutorialType dspTutorialType = DspTutorialType.AUTHORIZE_POPUP;
        if (this.mClickConfirmToClose) {
            completeMethod = CompleteMethod.ACTION_COMPLETE;
        } else {
            completeMethod = CompleteMethod.CLICK_PAGE;
        }
        C2192441AkZ.LIZJ("my_music", dspTutorialType, completeMethod);
        int i = this.mInitPrivacyStatus;
        int i2 = this.privacyStatus;
        if (i != i2) {
            C2192441AkZ.LIZ(i, i2, OpenType.AUTHORIZE_POPUP);
        }
        super.dismiss();
    }

    private final void initView() {
        View viewFindViewById = findViewById(R.id.c_x_res_0x7f0a19ab);
        if (viewFindViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById, new ACListenerS40S0100000_2(this, 1912));
        }
        View viewFindViewById2 = findViewById(R.id.c_b);
        if (viewFindViewById2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById2, new ACListenerS40S0100000_2(this, 1913));
        }
        View viewFindViewById3 = findViewById(R.id.znv);
        if (viewFindViewById3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById3, new ACListenerS40S0100000_2(this, 1914));
        } else {
            viewFindViewById3 = null;
        }
        this.mSwitchBtnLy = viewFindViewById3;
        DmtSettingSwitch dmtSettingSwitch = (DmtSettingSwitch) findViewById(R.id._0nw_res_0x7f0aad94);
        if (dmtSettingSwitch != null) {
            this.mSwitchBtn = dmtSettingSwitch;
            dmtSettingSwitch.setEnableTouch(false);
            dmtSettingSwitch.setThumbDrawable(dmtSettingSwitch.getResources().getDrawable(R.drawable.__res_0x7f087c17));
            dmtSettingSwitch.setTrackTintList(dmtSettingSwitch.getResources().getColorStateList(R.color.__res_0x7f0607ee));
        }
    }

    public final void setPrivacyStatus(int i) {
        this.privacyStatus = i;
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        WindowManager.LayoutParams attributes;
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        super.onCreate(bundle);
        Window window = getWindow();
        if (window != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window)) != null) {
            viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.setPadding(0, 0, 0, 0);
        }
        Window window2 = getWindow();
        if (window2 != null) {
            attributes = window2.getAttributes();
            if (attributes != null) {
                attributes.width = DeviceUtils.getScreenWidth(getContext());
                attributes.height = -1;
            }
        } else {
            attributes = null;
        }
        Window window3 = getWindow();
        if (window3 != null) {
            window3.setAttributes(attributes);
        }
        setContentView(R.layout.__res_0x7f0d23f9);
        setDialogStyle();
        initView();
        setSwitchBtnStatus(this.privacyStatus, false);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MDShareCollectionGuideDialog(Context context, int i) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.privacyStatus = i;
        this.mInitPrivacyStatus = i;
    }

    private final void setSwitchBtnStatus(int i, boolean z) {
        boolean z2;
        String str;
        this.privacyStatus = i;
        if (i == 2) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z) {
            DmtSettingSwitch dmtSettingSwitch = this.mSwitchBtn;
            if (dmtSettingSwitch != null) {
                dmtSettingSwitch.setCheckedWithoutAnimator(z2);
            }
        } else {
            DmtSettingSwitch dmtSettingSwitch2 = this.mSwitchBtn;
            if (dmtSettingSwitch2 != null) {
                dmtSettingSwitch2.setChecked(z2);
            }
        }
        DmtSettingSwitch dmtSettingSwitch3 = this.mSwitchBtn;
        if (dmtSettingSwitch3 != null && dmtSettingSwitch3.isChecked()) {
            str = "已开启";
        } else {
            str = "已关闭";
        }
        DmtSettingSwitch dmtSettingSwitch4 = this.mSwitchBtn;
        if (dmtSettingSwitch4 != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("%s");
            sb.append(getContext().getString(R.string.__res_0x7f1156dd));
            String str2 = String.format(StringBuilderCache.release(sb), Arrays.copyOf(new Object[]{str}, 1));
            Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
            dmtSettingSwitch4.setContentDescription(str2);
        }
    }

    public final void changeUserSetting(String str, int i) {
        Disposable disposableSubscribe;
        Single<BaseResponse> singleSubscribeOn;
        Single<BaseResponse> singleObserveOn;
        Single<BaseResponse> singleUpdateSettingItem = ProfileServiceImpl.LIZ().updateSettingItem(str, i);
        if (singleUpdateSettingItem != null && (singleSubscribeOn = singleUpdateSettingItem.subscribeOn(Schedulers.io())) != null && (singleObserveOn = singleSubscribeOn.observeOn(AndroidSchedulers.mainThread())) != null) {
            disposableSubscribe = singleObserveOn.subscribe(new AConsumerS90S0100000_2((Function1) new ALambdaS886S0100000_2(this, 199), 77), new AConsumerS90S0100000_2((Function1) new ALambdaS886S0100000_2(this, CameraPositionSearchWaitTime.DEFAULT), 77));
        } else {
            disposableSubscribe = null;
        }
        this.mDisposable = disposableSubscribe;
    }
}
