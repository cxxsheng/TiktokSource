package com.ss.android.ugc.aweme.miniluna.collection.shareguide;

import X.C0W6B;
import X.C2189971Aga;
import X.C2191401Ait;
import X.C2192441AkZ;
import X.C2193121Alf;
import X.C807740Vfd;
import Y.ACListenerS16S0200000_2;
import Y.ACListenerS57S0200000_46;
import Y.AConsumerS133S0100000_46;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.DeviceUtils;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.widget.setting.checkable.DmtSettingSwitch;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.drawee.view.SimpleDraweeView;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.abtest.bean.DisableMiniDiversion;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.dsp.TabInfo;
import com.ss.android.ugc.aweme.dsp.common.utils.DiversionFromAction;
import com.ss.android.ugc.aweme.dsp.common.utils.MiniLunaCommonParams;
import com.ss.android.ugc.aweme.dsp.common.utils.MiniLunaLoggerUtil;
import com.ss.android.ugc.aweme.dsp.guider.CompleteMethod;
import com.ss.android.ugc.aweme.dsp.guider.DspTutorialType;
import com.ss.android.ugc.aweme.dsp.guider.OpenType;
import com.ss.android.ugc.aweme.dsp.luna.GuideUseLunaUtils;
import com.ss.android.ugc.aweme.dsp.luna.MiniLunaEnterData;
import com.ss.android.ugc.aweme.dsp.luna.MiniLunaPage;
import com.ss.android.ugc.aweme.dsp.luna.MiniLunaSceneName;
import com.ss.android.ugc.aweme.dsp.luna.event.DirectToLunaClickArea;
import com.ss.android.ugc.aweme.dsp.luna.event.DirectToLunaType;
import com.ss.android.ugc.aweme.external.DiversionEntranceParam;
import com.ss.android.ugc.aweme.miniluna.DspType;
import com.ss.android.ugc.aweme.profile.ProfileServiceImpl;
import io.reactivex.Single;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.Arrays;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS886S0100000_2;
import kotlin.jvm.internal.ALambdaS930S0100000_46;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class MDLunaShareCollectionGuideDialog extends BottomSheetDialog implements C0W6B {
    public DirectToLunaClickArea clickArea;
    public final DiversionEntranceParam diversionEntranceParam;
    public final Function0<TabInfo> getCurrentTab;
    public boolean mClickConfirmToClose;
    public Disposable mDisposable;
    public int mInitPrivacyStatus;
    public DmtSettingSwitch mSwitchBtn;
    public final MiniLunaEnterData miniLunaEnterData;
    public final Function1<DirectToLunaClickArea, Unit> onDialogClick;
    public int privacyStatus;

    public final int getPrivacyStatus() {
        return this.privacyStatus;
    }

    private final MiniLunaCommonParams buildCommonParams() {
        Pair<MiniLunaSceneName, MiniLunaPage> sceneAndPageName = getSceneAndPageName();
        MiniLunaSceneName first = sceneAndPageName.getFirst();
        MiniLunaPage second = sceneAndPageName.getSecond();
        return new MiniLunaCommonParams(this.miniLunaEnterData, first, second, null, this.diversionEntranceParam, DspType.MINI);
    }

    private final void logToLunaShow() {
        if (GuideUseLunaUtils.LJIL(false)) {
            return;
        }
        MiniLunaLoggerUtil.LJIJJ(buildCommonParams(), buildDiversionParams(null), null);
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

    private final Pair<MiniLunaSceneName, MiniLunaPage> getSceneAndPageName() {
        TabInfo tabInfoInvoke;
        Function0<TabInfo> function0 = this.getCurrentTab;
        if (function0 != null && (tabInfoInvoke = function0.invoke()) != null && C2191401Ait.LIZ[tabInfoInvoke.ordinal()] == 1) {
            MiniLunaSceneName.Companion.getClass();
            MiniLunaSceneName miniLunaSceneName = MiniLunaSceneName.LIBRARY;
            MiniLunaPage.Companion.getClass();
            return TuplesKt.to(miniLunaSceneName, MiniLunaPage.LIBRARY);
        }
        MiniLunaSceneName.Companion.getClass();
        MiniLunaSceneName miniLunaSceneName2 = MiniLunaSceneName.TRACK_RECOMMEND;
        MiniLunaPage.Companion.getClass();
        return TuplesKt.to(miniLunaSceneName2, MiniLunaPage.TRACK_RECOMMEND);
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
        DirectToLunaClickArea directToLunaClickArea = this.clickArea;
        DirectToLunaClickArea directToLunaClickArea2 = DirectToLunaClickArea.CONFIRM;
        if (directToLunaClickArea == directToLunaClickArea2) {
            directToLunaClickArea = directToLunaClickArea2;
        }
        this.onDialogClick.invoke(directToLunaClickArea);
        logToLunaClick(this.clickArea);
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

    @Override // X.C0W6B
    public void onChangeSuccess() {
        int i;
        DirectToLunaClickArea directToLunaClickArea;
        DmtSettingSwitch dmtSettingSwitch = this.mSwitchBtn;
        if (dmtSettingSwitch != null && dmtSettingSwitch.isChecked()) {
            i = 0;
        } else {
            i = 2;
        }
        setSwitchBtnStatus(i, false);
        Function1<DirectToLunaClickArea, Unit> function1 = this.onDialogClick;
        DmtSettingSwitch dmtSettingSwitch2 = this.mSwitchBtn;
        if (dmtSettingSwitch2 != null && dmtSettingSwitch2.isChecked()) {
            directToLunaClickArea = DirectToLunaClickArea.GUEST_ON;
        } else {
            directToLunaClickArea = DirectToLunaClickArea.GUEST_OFF;
        }
        function1.invoke(directToLunaClickArea);
    }

    private final void initView() {
        TextView textView;
        TextView textView2;
        SimpleDraweeView simpleDraweeView;
        C2189971Aga c2189971AgaLIZ = C807740Vfd.LIZ();
        String strLJIJ = c2189971AgaLIZ.LJIJ();
        if (strLJIJ != null && strLJIJ.length() > 0 && (simpleDraweeView = (SimpleDraweeView) findViewById(R.id.mvf)) != null) {
            simpleDraweeView.setImageURI(strLJIJ);
        }
        String strLJIJI = c2189971AgaLIZ.LJIJI();
        if (strLJIJI != null && strLJIJI.length() > 0 && (textView2 = (TextView) findViewById(R.id.tv_title)) != null) {
            textView2.setText(strLJIJI);
        }
        String strLJIIZILJ = c2189971AgaLIZ.LJIIZILJ();
        if (strLJIIZILJ != null && strLJIIZILJ.length() > 0 && (textView = (TextView) findViewById(R.id.tv_content)) != null) {
            textView.setText(strLJIIZILJ);
        }
        View viewFindViewById = findViewById(R.id.mrc);
        if (viewFindViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById, new ACListenerS16S0200000_2(viewFindViewById, this, 791));
        }
        View viewFindViewById2 = findViewById(R.id._10l_res_0x7f0ab5f0);
        if (viewFindViewById2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById2, new ACListenerS16S0200000_2(viewFindViewById2, this, 792));
        }
        View viewFindViewById3 = findViewById(R.id.znv);
        if (viewFindViewById3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById3, new ACListenerS16S0200000_2(viewFindViewById3, this, 793));
        }
        DmtSettingSwitch dmtSettingSwitch = (DmtSettingSwitch) findViewById(R.id._0nw_res_0x7f0aad94);
        if (dmtSettingSwitch != null) {
            this.mSwitchBtn = dmtSettingSwitch;
            dmtSettingSwitch.setEnableTouch(false);
            dmtSettingSwitch.setThumbDrawable(dmtSettingSwitch.getResources().getDrawable(R.drawable.__res_0x7f08458b));
            dmtSettingSwitch.setTrackTintList(dmtSettingSwitch.getResources().getColorStateList(R.color.__res_0x7f0612d7));
        }
        View viewFindViewById4 = findViewById(R.id._2kv_res_0x7f0ab9c1);
        if (viewFindViewById4 != null) {
            if (!GuideUseLunaUtils.LJIL(false) && !DisableMiniDiversion.LIZIZ()) {
                viewFindViewById4.setVisibility(0);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById4, new ACListenerS57S0200000_46(viewFindViewById4, this, 14));
            } else {
                viewFindViewById4.setVisibility(8);
            }
        }
    }

    public final void setPrivacyStatus(int i) {
        this.privacyStatus = i;
    }

    private final C2193121Alf buildDiversionParams(DirectToLunaClickArea directToLunaClickArea) {
        return new C2193121Alf(DiversionFromAction.TO_LUNA, DirectToLunaType.POPUP, directToLunaClickArea, null, 24);
    }

    private final void logToLunaClick(DirectToLunaClickArea directToLunaClickArea) {
        if (GuideUseLunaUtils.LJIL(false)) {
            return;
        }
        MiniLunaLoggerUtil.LJIJI(buildCommonParams(), buildDiversionParams(directToLunaClickArea), null);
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
        setContentView(R.layout.__res_0x7f0d23f4);
        setDialogStyle();
        initView();
        setSwitchBtnStatus(this.privacyStatus, false);
        logToLunaShow();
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
            disposableSubscribe = singleObserveOn.subscribe(new AConsumerS133S0100000_46((Function1) new ALambdaS930S0100000_46(this, 531), 86), new AConsumerS133S0100000_46((Function1) new ALambdaS886S0100000_2(this, 293), 86));
        } else {
            disposableSubscribe = null;
        }
        this.mDisposable = disposableSubscribe;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public MDLunaShareCollectionGuideDialog(Context context, int i, MiniLunaEnterData miniLunaEnterData, DiversionEntranceParam diversionEntranceParam, Function0<? extends TabInfo> function0, Function1<? super DirectToLunaClickArea, Unit> onDialogClick) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(onDialogClick, "onDialogClick");
        this.privacyStatus = i;
        this.miniLunaEnterData = miniLunaEnterData;
        this.diversionEntranceParam = diversionEntranceParam;
        this.getCurrentTab = function0;
        this.onDialogClick = onDialogClick;
        this.mInitPrivacyStatus = -1;
        this.clickArea = DirectToLunaClickArea.CLOSE;
        this.mInitPrivacyStatus = i;
    }
}
