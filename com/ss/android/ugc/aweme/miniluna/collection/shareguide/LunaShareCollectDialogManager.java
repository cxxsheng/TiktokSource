package com.ss.android.ugc.aweme.miniluna.collection.shareguide;

import X.C0IIE;
import X.C0W5M;
import X.C1363370lTQ;
import X.C2189431Afi;
import X.C2192441AkZ;
import Y.AConsumerS133S0100000_46;
import Y.AOSubscribeS762S0100000_9;
import android.content.Context;
import android.content.DialogInterface;
import com.GlobalProxyLancet;
import com.bytedance.ies.xbridge.api.INativeStorage;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.dsp.MDPageKey;
import com.ss.android.ugc.aweme.dsp.TabInfo;
import com.ss.android.ugc.aweme.dsp.common.utils.MiniLunaLoggerUtil;
import com.ss.android.ugc.aweme.dsp.common.utils.MusicKVUtils;
import com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil;
import com.ss.android.ugc.aweme.dsp.common.utils.RxJavaExtensionKt;
import com.ss.android.ugc.aweme.dsp.guider.DspTutorialType;
import com.ss.android.ugc.aweme.dsp.luna.EnterMiniMethod;
import com.ss.android.ugc.aweme.dsp.luna.MiniLunaEnterData;
import com.ss.android.ugc.aweme.external.DiversionEntranceParam;
import com.ss.android.ugc.aweme.miniluna.collection.shareguide.LunaShareCollectDialogManager;
import com.ss.android.ugc.aweme.profile.ProfileServiceImpl;
import com.ss.android.ugc.aweme.setting.serverpush.model.PushSettings;
import io.reactivex.Observable;
import io.reactivex.Single;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import kotlin.Lazy;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.ALambdaS111S0110000_46;
import kotlin.jvm.internal.ALambdaS143S0101000_46;
import kotlin.jvm.internal.ALambdaS518S0200000_46;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class LunaShareCollectDialogManager implements C0W5M {
    public static DialogInterface.OnDismissListener j;
    public Context a;
    public MDPageKey b;
    public C1363370lTQ c;
    public TabInfo d;
    public INativeStorage e;
    public MiniLunaEnterData f;
    public DiversionEntranceParam g;
    public Function0<? extends TabInfo> h;
    public MDLunaShareCollectionGuideDialog i;

    @Override // X.C0W5M
    public final void onFailed(Exception exc) {
    }

    public final void LIZ() {
        Observable observableSubscribeOn = Observable.create(new AOSubscribeS762S0100000_9(this, 7)).subscribeOn(Schedulers.io());
        Intrinsics.checkNotNullExpressionValue(observableSubscribeOn, "subscribeOn(...)");
        Disposable disposableLIZ = RxJavaExtensionKt.LIZ(observableSubscribeOn);
        C1363370lTQ c1363370lTQ = this.c;
        if (c1363370lTQ == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mViewModel");
            c1363370lTQ = null;
        }
        C2189431Afi.LIZ(disposableLIZ, c1363370lTQ);
    }

    @Override // X.C0W5M
    public final void onSuccess(PushSettings pushSettings) {
        Single<BaseResponse> singleSubscribeOn;
        Single<BaseResponse> singleObserveOn;
        Disposable disposableSubscribe;
        boolean z = true;
        if (pushSettings.LLLLLLZ() != 1) {
            z = false;
        }
        C1363370lTQ c1363370lTQ = null;
        if (z) {
            Observable observableObserveOn = Observable.create(new AOSubscribeS762S0100000_9(this, 8)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
            Intrinsics.checkNotNullExpressionValue(observableObserveOn, "observeOn(...)");
            Disposable disposableLIZIZ = RxJavaExtensionKt.LIZIZ(observableObserveOn, new ALambdaS518S0200000_46(this, pushSettings, 116));
            C1363370lTQ c1363370lTQ2 = this.c;
            if (c1363370lTQ2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mViewModel");
            } else {
                c1363370lTQ = c1363370lTQ2;
            }
            C2189431Afi.LIZ(disposableLIZIZ, c1363370lTQ);
            return;
        }
        int iLLLLLLZ = pushSettings.LLLLLLZ();
        Single<BaseResponse> singleUpdateSettingItem = ProfileServiceImpl.LIZ().updateSettingItem("default_my_music_visible", iLLLLLLZ);
        if (singleUpdateSettingItem == null || (singleSubscribeOn = singleUpdateSettingItem.subscribeOn(Schedulers.io())) == null || (singleObserveOn = singleSubscribeOn.observeOn(AndroidSchedulers.mainThread())) == null || (disposableSubscribe = singleObserveOn.subscribe(new AConsumerS133S0100000_46((Function1) new ALambdaS143S0101000_46(this, iLLLLLLZ, 7), 85), new AConsumerS133S0100000_46((Function1) AFLambdaS383S0000000_25.get$arr$(441), 85))) == null) {
            return;
        }
        C1363370lTQ c1363370lTQ3 = this.c;
        if (c1363370lTQ3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mViewModel");
        } else {
            c1363370lTQ = c1363370lTQ3;
        }
        C2189431Afi.LIZ(disposableSubscribe, c1363370lTQ);
    }

    public final void LIZIZ(int i, Context context) {
        boolean z;
        String str;
        if (i == 2) {
            z = true;
        } else {
            z = false;
        }
        Lazy lazy = MusicKVUtils.LIZ;
        MusicKVUtils.LJI(1, "KEY_LUNA_PRIVACY_SETTING_FLAG");
        MDLunaShareCollectionGuideDialog mDLunaShareCollectionGuideDialog = this.i;
        if (mDLunaShareCollectionGuideDialog != null && mDLunaShareCollectionGuideDialog.isShowing()) {
            return;
        }
        MDLunaShareCollectionGuideDialog mDLunaShareCollectionGuideDialog2 = new MDLunaShareCollectionGuideDialog(context, i, this.f, this.g, this.h, new ALambdaS111S0110000_46(z, this, 12));
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnDismissListener(mDLunaShareCollectionGuideDialog2, new DialogInterface.OnDismissListener() { // from class: X.1AkI
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                DialogInterface.OnDismissListener onDismissListener = LunaShareCollectDialogManager.j;
                if (onDismissListener != null) {
                    onDismissListener.onDismiss(dialogInterface);
                }
            }
        });
        this.i = mDLunaShareCollectionGuideDialog2;
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(mDLunaShareCollectionGuideDialog2);
        MiniLunaEnterData miniLunaEnterData = this.f;
        EnterMiniMethod enterMiniMethod = null;
        if (miniLunaEnterData != null) {
            str = miniLunaEnterData.a;
            enterMiniMethod = miniLunaEnterData.b;
        } else {
            str = null;
        }
        DiversionEntranceParam diversionEntranceParam = this.g;
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        if (str == null) {
            str = "";
        }
        eventMapBuilder.appendParam("previous_page", str);
        eventMapBuilder.appendParam("guest_switch_show_status", C0IIE.LIZ(z));
        if (enterMiniMethod != null) {
            eventMapBuilder.appendParam("enter_mini_method", enterMiniMethod.getMethod());
        }
        MusicLoggerUtil.LIZLLL(eventMapBuilder);
        MiniLunaLoggerUtil.LIZIZ(eventMapBuilder, diversionEntranceParam);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("upgrade_popup_show", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.dsp.common.utils.MiniLunaLoggerUtil", "com.ss.android.ugc.aweme.dsp.common.utils.MiniLunaLoggerUtil", "logMiniLunaUpgradePopupShow", "(ZLjava/lang/String;Lcom/ss/android/ugc/aweme/dsp/luna/EnterMiniMethod;Lcom/ss/android/ugc/aweme/external/DiversionEntranceParam;)V", "0");
        TabInfo tabInfo = this.d;
        if (tabInfo != null) {
            C2192441AkZ.LIZLLL(tabInfo, DspTutorialType.AUTHORIZE_POPUP);
        }
    }
}
