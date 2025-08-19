package com.ss.android.ugc.aweme.im.business.chat.feature.quickalbum;

import X.C0K0W;
import X.C1728150uxm;
import X.C568850MCq;
import X.C568870MCs;
import X.C568890MCu;
import X.InterfaceC1728110uxi;
import android.content.Intent;
import android.view.View;
import android.view.ViewStub;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContract;
import androidx.activity.result.contract.ActivityResultContracts$StartActivityForResult;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.chat.feature.bottomarea.RefPanelApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.SubDraftTitleComponent;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.old.InputApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.quickalbum.AlbumQuickSendLogic;
import com.ss.android.ugc.aweme.im.business.chat.feature.quickalbum.AlbumQuickSendUI;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.choose.model.MediaChooseResult;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.choose.viewmodel.MediaChooseViewModel2;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.media.choose.model.ImConversationParam;
import com.ss.android.ugc.aweme.im.service.model.MediaModel;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.rips.DisplayTiming;
import com.ss.android.ugc.aweme.rips.RipsDslKt;
import com.ss.android.ugc.aweme.rips.RipsLiveDataDslKt;
import com.ss.android.ugc.aweme.rips.RipsUI;
import com.ss.android.ugc.aweme.rips.TaskPriority;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import java.io.Serializable;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS363S0000000_10;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.AFLambdaS392S0000000_34;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.ALambdaS897S0100000_13;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes29.dex */
public final class AlbumQuickSendUI extends RipsUI<AlbumQuickSendLogic, C1728150uxm> {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public C568850MCq albumQuickSendBar;
    public final ReadOnlyProperty inputApi$delegate;
    public ActivityResultLauncher<Intent> launcher;
    public final ReadOnlyProperty refPanelApi$delegate;
    public final SessionInfo sessionInfo;

    public static ActivityResultLauncher androidx_fragment_app_Fragment_fork_by_transmit_registerForActivityResult(Fragment fragment, ActivityResultContract activityResultContract, ActivityResultCallback activityResultCallback) {
        if (activityResultCallback != null) {
            CallbackContextCarrier.captureAndSet(activityResultCallback);
        }
        return fragment.registerForActivityResult(activityResultContract, activityResultCallback);
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public int layoutResource() {
        return R.layout.__res_0x7f0d1a79;
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onAttach() {
        super.onAttach();
        observeInstall();
    }

    private final RefPanelApi getRefPanelApi() {
        return (RefPanelApi) this.refPanelApi$delegate.getValue(this, $$delegatedProperties[1]);
    }

    public final InputApi getInputApi() {
        return (InputApi) this.inputApi$delegate.getValue(this, $$delegatedProperties[0]);
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public C1728150uxm initialState() {
        return new C1728150uxm(true, 20);
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onDestroy() {
        super.onDestroy();
        C568850MCq c568850MCq = this.albumQuickSendBar;
        if (c568850MCq != null) {
            c568850MCq.LIZJ();
        }
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(AlbumQuickSendUI.class, "inputApi", "getInputApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/input/old/InputApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(AlbumQuickSendUI.class, "refPanelApi", "getRefPanelApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/bottomarea/RefPanelApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    private final void observeInstall() {
        RipsLiveDataDslKt.LJFF(RipsLiveDataDslKt.LIZIZ(getUiState(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.im.business.chat.feature.quickalbum.AlbumQuickSendUI.observeInstall.1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C1728150uxm) obj).b);
            }
        }), AFLambdaS365S0000000_12.get$arr$(336)).observe(getLifecycleOwner(), new C0K0W(new ALambdaS918S0100000_34(this, 402)));
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onCreate() {
        super.onCreate();
        ActivityResultLauncher<Intent> activityResultLauncherAndroidx_fragment_app_Fragment_fork_by_transmit_registerForActivityResult = androidx_fragment_app_Fragment_fork_by_transmit_registerForActivityResult((Fragment) getInjectionAware().get(Fragment.class, null), new ActivityResultContracts$StartActivityForResult(), new ActivityResultCallback() { // from class: X.0uxY
            public AsyncContext _async_context;

            @Override // androidx.activity.result.ActivityResultCallback
            public final void onActivityResult(Object obj) {
                ActivityResult activityResult = (ActivityResult) obj;
                boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                try {
                    LIZ(activityResult);
                } finally {
                    CallbackContextCarrier.restore(zReplay);
                }
            }

            public final void LIZ(ActivityResult activityResult) {
                Serializable serializableExtra;
                MediaChooseResult mediaChooseResult;
                boolean zIsSendRaw;
                Integer numValueOf;
                Boolean boolValueOf;
                InputApi inputApi;
                SubDraftTitleComponent subDraftTitleManager;
                InputApi inputApi2;
                ImConversationParam imConversationParam;
                ImConversationParam imConversationParam2;
                ArrayList<MediaModel> selectedList;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("SendUIonActivityResult new code = ");
                sb.append(activityResult.getResultCode());
                IMLog.i("AlbumQuickSendUI", StringBuilderCache.release(sb));
                Intent data = activityResult.getData();
                if (data != null) {
                    serializableExtra = data.getSerializableExtra("extra_choose_result");
                } else {
                    serializableExtra = null;
                }
                if (serializableExtra instanceof MediaChooseResult) {
                    mediaChooseResult = (MediaChooseResult) serializableExtra;
                } else {
                    mediaChooseResult = null;
                }
                AlbumQuickSendLogic logic = this.LIZ.getLogic();
                if (mediaChooseResult != null) {
                    zIsSendRaw = mediaChooseResult.getSendRaw();
                } else {
                    zIsSendRaw = this.LIZ.getLogic().isSendRaw();
                }
                logic.setSendRaw(zIsSendRaw);
                if (activityResult.getResultCode() == 2011) {
                    if (mediaChooseResult != null) {
                        MediaChooseViewModel2 mediaChooseViewModel = this.LIZ.getLogic().getMediaChooseViewModel();
                        mediaChooseViewModel.h = mediaChooseResult.getSendRaw();
                        mediaChooseViewModel.ul1().setValue(mediaChooseResult.getSelectedList());
                        return;
                    }
                    return;
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("SendUIonActivityResult new real send size = ");
                if (mediaChooseResult != null && (selectedList = mediaChooseResult.getSelectedList()) != null) {
                    numValueOf = Integer.valueOf(selectedList.size());
                } else {
                    numValueOf = null;
                }
                sb2.append(numValueOf);
                sb2.append(", ");
                if (mediaChooseResult != null && (imConversationParam2 = mediaChooseResult.getImConversationParam()) != null) {
                    boolValueOf = Boolean.valueOf(imConversationParam2.isDirectSendWhenChoose());
                } else {
                    boolValueOf = null;
                }
                sb2.append(boolValueOf);
                IMLog.i("AlbumQuickSendUI", StringBuilderCache.release(sb2));
                if (mediaChooseResult != null && (imConversationParam = mediaChooseResult.getImConversationParam()) != null) {
                    AlbumQuickSendUI albumQuickSendUI = this.LIZ;
                    imConversationParam.setConversationId(albumQuickSendUI.sessionInfo.getConversationId());
                    imConversationParam.setPageId(albumQuickSendUI.sessionInfo.getSessionPageId());
                    imConversationParam.setConsultChat(albumQuickSendUI.sessionInfo.isConsultChat());
                    imConversationParam.setEnterMethodForMob(albumQuickSendUI.sessionInfo.getEnterMethodForMob());
                    imConversationParam.setLogExtras(albumQuickSendUI.sessionInfo.getLogExtras());
                }
                C1738890vF6 c1738890vF6 = C1738890vF6.LIZ;
                FragmentActivity fragmentActivity = (FragmentActivity) this.LIZ.getInjectionAware().get(FragmentActivity.class, null);
                c1738890vF6.getClass();
                C1738890vF6.LJI(mediaChooseResult, fragmentActivity, "message_top_bar", "message_top_bar");
                if (mediaChooseResult != null) {
                    AlbumQuickSendUI albumQuickSendUI2 = this.LIZ;
                    if (!mediaChooseResult.isExchangeImage() && (inputApi = albumQuickSendUI2.getInputApi()) != null && (subDraftTitleManager = inputApi.getSubDraftTitleManager()) != null && subDraftTitleManager.LJJI() && (inputApi2 = albumQuickSendUI2.getInputApi()) != null) {
                        inputApi2.tryClearRefMsg();
                    }
                }
                this.LIZ.getLogic().setSendRaw(false);
                this.LIZ.getLogic().getMediaChooseViewModel().ul1().setValue(new ArrayList());
                this.LIZ.getLogic().getMediaChooseViewModel().v.clear();
            }
        });
        Intrinsics.checkNotNullExpressionValue(activityResultLauncherAndroidx_fragment_app_Fragment_fork_by_transmit_registerForActivityResult, "registerForActivityResult(...)");
        this.launcher = activityResultLauncherAndroidx_fragment_app_Fragment_fork_by_transmit_registerForActivityResult;
        RipsDslKt.scopedData(this, new ALambdaS918S0100000_34(this, 405));
    }

    private final void initView() {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getMyView(), R.id.ah5);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        ViewStub viewStub = (ViewStub) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        ActivityResultLauncher<Intent> activityResultLauncher = null;
        SessionInfo sessionInfo = (SessionInfo) getInjectionAware().get(SessionInfo.class, null);
        ActivityResultLauncher<Intent> activityResultLauncher2 = this.launcher;
        if (activityResultLauncher2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("launcher");
        } else {
            activityResultLauncher = activityResultLauncher2;
        }
        C568850MCq c568850MCq = new C568850MCq(viewStub, sessionInfo, activityResultLauncher);
        this.albumQuickSendBar = c568850MCq;
        MediaChooseViewModel2 viewModel = getLogic().getMediaChooseViewModel();
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        c568850MCq.e = viewModel;
        C568850MCq c568850MCq2 = this.albumQuickSendBar;
        if (c568850MCq2 != null) {
            c568850MCq2.f = new ALambdaS865S0100000_34(this, 321);
        }
        C568850MCq c568850MCq3 = this.albumQuickSendBar;
        if (c568850MCq3 != null) {
            c568850MCq3.tryInflate();
        }
    }

    private final void observeUIState() {
        RipsLiveDataDslKt.LIZIZ(getUiState(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.im.business.chat.feature.quickalbum.AlbumQuickSendUI.observeUIState.1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C1728150uxm) obj).b);
            }
        }).observe(getLifecycleOwner(), new C0K0W(new ALambdaS918S0100000_34(this, 403)));
        RipsLiveDataDslKt.LIZIZ(getUiState(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.im.business.chat.feature.quickalbum.AlbumQuickSendUI.observeUIState.3
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C1728150uxm) obj).e);
            }
        }).observe(getLifecycleOwner(), new C0K0W(new ALambdaS897S0100000_13(this, 199)));
        RipsLiveDataDslKt.LIZIZ(getUiState(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.im.business.chat.feature.quickalbum.AlbumQuickSendUI.observeUIState.5
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C1728150uxm) obj).f);
            }
        }).observe(getLifecycleOwner(), new C0K0W(new ALambdaS918S0100000_34(this, 404)));
        RipsLiveDataDslKt.LIZIZ(getUiState(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.im.business.chat.feature.quickalbum.AlbumQuickSendUI.observeUIState.7
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C1728150uxm) obj).c;
            }
        }).observe(getLifecycleOwner(), new C0K0W(new ALambdaS897S0100000_13(this, CameraPositionSearchWaitTime.DEFAULT)));
        RipsLiveDataDslKt.LJFF(RipsLiveDataDslKt.LJI(getUiState(), AFLambdaS392S0000000_34.get$arr$(102)), AFLambdaS363S0000000_10.get$arr$(37)).observe(getLifecycleOwner(), new C0K0W(new ALambdaS897S0100000_13(this, 196)));
        getLogic().getScrollToPositionEvent().observe(getLifecycleOwner(), new C0K0W(new ALambdaS897S0100000_13(this, 197)));
        getLogic().getRefreshAllEvent().observe(getLifecycleOwner(), new C0K0W(new ALambdaS897S0100000_13(this, 198)));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AlbumQuickSendUI(InterfaceC1728110uxi ripsContext) {
        super(ripsContext, false, false, TaskPriority.Low, TaskPriority.Low, DisplayTiming.Lazy, false);
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        this.inputApi$delegate = getInjectionAware().LJI(this, InputApi.class, null);
        this.sessionInfo = (SessionInfo) getInjectionAware().get(SessionInfo.class, null);
        this.refPanelApi$delegate = getInjectionAware().LJI(this, RefPanelApi.class, null);
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onViewCreated(View myView) {
        RefPanelApi refPanelApi;
        LiveData<C568890MCu> refPanelShowLiveData;
        Intrinsics.checkNotNullParameter(myView, "myView");
        super.onViewCreated(myView);
        initView();
        observeUIState();
        boolean z = C568870MCs.LIZ;
        if (C568870MCs.LIZ && (refPanelApi = getRefPanelApi()) != null && (refPanelShowLiveData = refPanelApi.getRefPanelShowLiveData()) != null) {
            refPanelShowLiveData.observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C0K0W(new ALambdaS897S0100000_13(this, 201)));
        }
    }
}
