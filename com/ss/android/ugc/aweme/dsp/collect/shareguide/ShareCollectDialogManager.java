package com.ss.android.ugc.aweme.dsp.collect.shareguide;

import X.C0W5M;
import X.C1358210lL6;
import X.C1363370lTQ;
import X.C2189431Afi;
import X.C2190121Agp;
import X.C2191621AjF;
import X.C2192441AkZ;
import X.InterfaceC1358230lL8;
import Y.AConsumerS133S0100000_46;
import Y.AOSubscribeS762S0100000_9;
import android.content.Context;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.ies.xbridge.api.INativeStorage;
import com.bytedance.ies.xbridge.base.utils.NativeProviderFactory;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.dsp.MDPageKey;
import com.ss.android.ugc.aweme.dsp.TabInfo;
import com.ss.android.ugc.aweme.dsp.collect.CollectViewModel;
import com.ss.android.ugc.aweme.dsp.common.utils.MusicKVUtils;
import com.ss.android.ugc.aweme.dsp.common.utils.RxJavaExtensionKt;
import com.ss.android.ugc.aweme.dsp.guider.DspTutorialType;
import com.ss.android.ugc.aweme.dsp.guider.background.ExpGuideRepository;
import com.ss.android.ugc.aweme.dsp.guider.background.LunaGuideRepository;
import com.ss.android.ugc.aweme.profile.ProfileServiceImpl;
import com.ss.android.ugc.aweme.setting.serverpush.model.PushSettings;
import io.reactivex.Observable;
import io.reactivex.Single;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import kotlin.Lazy;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.ALambdaS518S0200000_46;
import kotlin.jvm.internal.ALambdaS928S0100000_44;
import kotlin.jvm.internal.ALambdaS930S0100000_46;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class ShareCollectDialogManager implements C0W5M {
    public Context a;
    public MDPageKey b;
    public C1363370lTQ c;
    public TabInfo d;
    public final InterfaceC1358230lL8 e;
    public INativeStorage f;

    @Override // X.C0W5M
    public final void onFailed(Exception exc) {
    }

    public ShareCollectDialogManager() {
        InterfaceC1358230lL8 expGuideRepository;
        if (C2190121Agp.LIZ()) {
            expGuideRepository = new LunaGuideRepository(new C1358210lL6(true));
        } else {
            expGuideRepository = new ExpGuideRepository(new C1358210lL6(true));
        }
        this.e = expGuideRepository;
    }

    public final void LIZIZ() {
        Observable observableSubscribeOn = Observable.create(new AOSubscribeS762S0100000_9(this, 0)).subscribeOn(Schedulers.io());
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
            Observable observableObserveOn = Observable.create(new AOSubscribeS762S0100000_9(this, 1)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
            Intrinsics.checkNotNullExpressionValue(observableObserveOn, "observeOn(...)");
            Disposable disposableLIZIZ = RxJavaExtensionKt.LIZIZ(observableObserveOn, new ALambdaS518S0200000_46(pushSettings, this, 43));
            C1363370lTQ c1363370lTQ2 = this.c;
            if (c1363370lTQ2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mViewModel");
            } else {
                c1363370lTQ = c1363370lTQ2;
            }
            C2189431Afi.LIZ(disposableLIZIZ, c1363370lTQ);
            return;
        }
        Single<BaseResponse> singleUpdateSettingItem = ProfileServiceImpl.LIZ().updateSettingItem("default_my_music_visible", 2);
        if (singleUpdateSettingItem == null || (singleSubscribeOn = singleUpdateSettingItem.subscribeOn(Schedulers.io())) == null || (singleObserveOn = singleSubscribeOn.observeOn(AndroidSchedulers.mainThread())) == null || (disposableSubscribe = singleObserveOn.subscribe(new AConsumerS133S0100000_46((Function1) new ALambdaS930S0100000_46(this, 236), 39), new AConsumerS133S0100000_46((Function1) AFLambdaS383S0000000_25.get$arr$(305), 39))) == null) {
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

    public final void LIZJ(int i, Context context) {
        Lazy lazy = MusicKVUtils.LIZ;
        MusicKVUtils.LJI(1, "KEY_DSP_PRIVACY_SETTING_FLAG");
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new MDShareCollectionGuideDialog(context, i));
        TabInfo tabInfo = this.d;
        if (tabInfo != null) {
            C2192441AkZ.LIZLLL(tabInfo, DspTutorialType.AUTHORIZE_POPUP);
        }
    }

    public final void LIZ(Context context, MDPageKey mDPageKey, CollectViewModel viewModel, TabInfo tabInfo) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.a = context;
        this.b = mDPageKey;
        this.c = viewModel;
        this.d = tabInfo;
        if (context != null) {
            Context applicationContext = context.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
            this.f = NativeProviderFactory.providerNativeStorage(applicationContext);
        }
        MDPageKey mDPageKey2 = this.b;
        if (mDPageKey2 != null) {
            Intrinsics.checkNotNull(mDPageKey2);
            if (TextUtils.equals(C2191621AjF.LIZJ(mDPageKey2).LJ, AccountProxyService.userService().getCurSecUserId())) {
                Disposable disposableLIZIZ = RxJavaExtensionKt.LIZIZ(this.e.LIZ(), new ALambdaS928S0100000_44(this, 89));
                C1363370lTQ c1363370lTQ = this.c;
                if (c1363370lTQ == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mViewModel");
                    c1363370lTQ = null;
                }
                C2189431Afi.LIZ(disposableLIZIZ, c1363370lTQ);
            }
        }
    }
}
