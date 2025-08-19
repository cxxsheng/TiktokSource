package com.bytedance.im.mangguo.answer;

import X.C0FF8;
import X.C0K52;
import X.C0K54;
import X.C0KVA;
import X.C1306104x6;
import X.C1866710yZG;
import X.C2201271Ayo;
import X.C2249341Cu9;
import X.C525130Kbs;
import X.C533330Kp6;
import X.C555440Ljf;
import X.C693502gU;
import X.C960400azT;
import X.InterfaceC2351151Gty;
import X.InterfaceC497750JXe;
import X.InterfaceC558330LoK;
import X.RunnableC2249321Cu7;
import X.RunnableC2249331Cu8;
import X.RunnableC504580Jjp;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS49S0100000_12;
import Y.AConsumerS99S0100000_12;
import Y.AFunctionS445S0100000_12;
import Y.AObjectS150S0100000_12;
import android.animation.ValueAnimator;
import android.graphics.SurfaceTexture;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.os.VibrationEffect;
import android.os.Vibrator;
import android.view.LayoutInflater;
import android.view.SurfaceView;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.Group;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.dialog.alert.DuxAlertDialogBuilder;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.popover.DuxPopover;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.uikit.statusbar.StatusBarUtils;
import com.bytedance.im.mangguo.answer.IMGuessFacialFragment;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.drawable.ScalingUtils;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.im.ChooseFeature;
import com.ss.android.ugc.aweme.im.FaceFeatureData;
import com.ss.android.ugc.aweme.im.FaceFeaturePickMessage;
import com.ss.android.ugc.aweme.im.FacialGuessShootInfo;
import com.ss.android.ugc.aweme.im.FeatureStruct;
import com.ss.android.ugc.aweme.im.SenseEnum;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.spring.facial.net.IMFacialRequestViewModel;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.sender.uploader.ttupload.UploadManager;
import com.ss.android.ugc.aweme.im.sdk.chat.media.EncryptUrlModel;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ImResCacheModel;
import com.ss.android.ugc.aweme.im.sdk.common.FrescoLoadParams;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.sdk.videofileplay.TTVideoPlayerManager;
import com.ss.android.ugc.aweme.im.sdk.videofileplay.widget.KeepSurfaceTextureView;
import com.ss.android.ugc.aweme.im.service.model.ExerciseGetSourceTypeEnum;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.rips.NoticeSessionUtilsKt;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.setting.FacialGuessGameData;
import com.ss.android.ugc.aweme.im.setting.SpringFacialSettings;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.exview.ImAvatarImageView;
import com.ss.android.ugc.exview.ImImageView;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Action;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS141S1200000_12;
import kotlin.jvm.internal.ALambdaS172S1200000_48;
import kotlin.jvm.internal.ALambdaS190S0101000_48;
import kotlin.jvm.internal.ALambdaS27S1110000_12;
import kotlin.jvm.internal.ALambdaS40S0100100_12;
import kotlin.jvm.internal.ALambdaS5S0110100_12;
import kotlin.jvm.internal.ALambdaS833S0100000_2;
import kotlin.jvm.internal.ALambdaS843S0100000_12;
import kotlin.jvm.internal.ALambdaS873S0100000_42;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.ALambdaS879S0100000_48;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.ALambdaS932S0100000_48;
import kotlin.jvm.internal.ALambdaS949S0100000_12;
import kotlin.jvm.internal.ALambdaS984S0100000_48;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsKt;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes44.dex */
public final class IMGuessFacialFragment extends AmeBaseFragment implements ActivityStack.OnAppBackGroundListener, TextureView.SurfaceTextureListener {
    public final Lazy A;
    public final Lazy B;
    public final Lazy C;
    public DuxTextView C1;
    public IMUser C2;
    public final float C3;
    public final MutableLiveData<Boolean> D;
    public boolean E;
    public View F;
    public DuxTextView G;
    public float G2;
    public float G3;
    public Group H;
    public View H0;
    public LottieAnimationView H1;
    public final MutableLiveData<Integer> H2;
    public final C0K52 H3;
    public RemoteImageView I;

    /* renamed from: J, reason: collision with root package name */
    public RemoteImageView f7870J;
    public DuxPopover K;
    public DuxTextView L;
    public View L0;
    public ValueAnimator L1;
    public GradientTextView M;
    public GradientTextView N;

    /* renamed from: O, reason: collision with root package name */
    public GradientTextView f7871O;
    public GradientTextView P;
    public View P0;
    public DuxTextView P1;
    public int P2;
    public final RunnableC504580Jjp P3;
    public View Q;
    public View R;
    public ImAvatarImageView S;
    public DuxTextView T;
    public DuxTextView T1;
    public boolean T2;
    public DuxTextView U;
    public DuxTextView V;
    public View V0;
    public DmtStatusView V1;
    public final CompositeDisposable V2;
    public boolean V3;
    public ImImageView W;

    /* renamed from: X, reason: collision with root package name */
    public ImImageView f7872X;

    /* renamed from: Y, reason: collision with root package name */
    public ImImageView f7873Y;
    public ImImageView Z;
    public boolean b1;
    public Group b2;
    public long b4;
    public View c;
    public View d;
    public RemoteImageView e;
    public C533330Kp6 f;
    public final Lazy g = LazyKt__LazyJVMKt.lazy(new ALambdaS843S0100000_12(this, 22));
    public RemoteImageView g1;
    public Group g2;
    public boolean h;
    public final MutableLiveData<Boolean> j;
    public DuxImageView k;
    public long k4;
    public SurfaceView l;
    public long l4;

    /* renamed from: m, reason: collision with root package name */
    public Group f7874m;
    public final RunnableC2249321Cu7 m4;
    public DuxImageView n;
    public final RunnableC2249331Cu8 n4;
    public RemoteImageView o;
    public final TransmitHandler o3;
    public final AObjectS150S0100000_12 o4;
    public ImAvatarImageView p;
    public RemoteImageView p1;
    public final MutableLiveData<Map<String, List<Integer>>> p2;
    public final IMGuessFacialFragment$recognizeSenseMsgCallback$1 p4;
    public DuxTextView q;
    public Function1<? super FaceFeaturePickMessage, Unit> q4;
    public DuxTextView r;
    public int r4;
    public DuxTextView s;
    public int s4;

    /* renamed from: t, reason: collision with root package name */
    public DuxTextView f7875t;
    public int t4;
    public KeepSurfaceTextureView u;
    public DuxTextView u1;
    public Map<String, ? extends List<FeatureStruct>> u2;
    public DuxTextView v;
    public DuxTextView v1;
    public final Map<String, Integer> v2;
    public DmtStatusView w;
    public DuxTextView x;
    public DuxTextView x1;
    public final List<ChooseFeature> x2;
    public Group y;
    public DuxTextView y1;
    public C0KVA y2;
    public final Lazy z;

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/bytedance/im/mangguo/answer/IMGuessFacialFragment";
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "IMGuessFacialFragment";
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surface, int i, int i2) {
        Intrinsics.checkNotNullParameter(surface, "surface");
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureUpdated(SurfaceTexture surface) {
        Intrinsics.checkNotNullParameter(surface, "surface");
    }

    public final TTVideoPlayerManager GV() {
        return (TTVideoPlayerManager) this.A.getValue();
    }

    public final TTVideoPlayerManager HV() {
        return (TTVideoPlayerManager) this.B.getValue();
    }

    public final TTVideoPlayerManager IV() {
        return (TTVideoPlayerManager) this.C.getValue();
    }

    public final TTVideoPlayerManager MV() {
        return (TTVideoPlayerManager) this.z.getValue();
    }

    @Override // com.ss.android.ugc.aweme.utils.ActivityStack.OnAppBackGroundListener
    public final void onAppBackground() {
        IMLog2.LJIIJ(IMModuleTag.RECOGNIZE_SENSE, "onAppBackground", null);
    }

    @Override // com.ss.android.ugc.aweme.utils.ActivityStack.OnAppBackGroundListener
    public final void onAppForeground() {
        IMLog2.LJIIJ(IMModuleTag.RECOGNIZE_SENSE, "onAppForeground", null);
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onPause() {
        super.onPause();
        C693502gU.LIZ("onPause", new ALambdaS879S0100000_48(this, 17));
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        C693502gU.LIZ("onResume", new ALambdaS879S0100000_48(this, 18));
    }

    public final boolean xV() {
        Group group = this.f7874m;
        if (group == null || group.getVisibility() != 8) {
            return false;
        }
        return true;
    }

    public final void NV() {
        Group group = this.f7874m;
        if (group != null) {
            group.setVisibility(8);
        }
        Group group2 = this.y;
        if (group2 != null) {
            group2.setVisibility(8);
        }
        DuxImageView duxImageView = this.n;
        if (duxImageView != null) {
            duxImageView.setVisibility(8);
        }
        Group group3 = this.H;
        if (group3 != null) {
            group3.setVisibility(8);
        }
    }

    public final boolean uV() {
        Group group = this.f7874m;
        if (group != null && group.getVisibility() == 8 && GV().LJIIIZ()) {
            return true;
        }
        return false;
    }

    public final boolean vV() {
        Group group = this.f7874m;
        if (group != null && group.getVisibility() == 8 && !GV().LJIIIZ()) {
            return true;
        }
        return false;
    }

    public final boolean zV() {
        Group group;
        KeepSurfaceTextureView keepSurfaceTextureView = this.u;
        if (keepSurfaceTextureView != null && keepSurfaceTextureView.c && (group = this.f7874m) != null && group.getVisibility() == 0 && MV().LJIIIZ()) {
            return true;
        }
        return false;
    }

    public final boolean AV() {
        Group group;
        KeepSurfaceTextureView keepSurfaceTextureView = this.u;
        if (keepSurfaceTextureView != null && keepSurfaceTextureView.c && (group = this.f7874m) != null && group.getVisibility() == 0 && !MV().LJIIIZ() && !this.h) {
            return true;
        }
        return false;
    }

    public final void ZV() {
        IMModuleTag iMModuleTag = IMModuleTag.CHAT_MANGGUO_CARD;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("switchToNextTopic, currentTopic = ");
        sb.append(this.P2);
        Integer numValueOf = null;
        IMLog2.LIZ(iMModuleTag, StringBuilderCache.release(sb), null);
        this.V2.clear();
        MutableLiveData<Integer> mutableLiveData = this.H2;
        Integer value = mutableLiveData.getValue();
        if (value != null) {
            numValueOf = Integer.valueOf(value.intValue() + 1);
        }
        mutableLiveData.postValue(numValueOf);
    }

    public final void dW() {
        Object systemService = requireActivity().getSystemService("vibrator");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.os.Vibrator");
        Vibrator vibrator = (Vibrator) systemService;
        if (vibrator.hasVibrator() && Build.VERSION.SDK_INT >= 26) {
            vibrator.vibrate(VibrationEffect.createOneShot(100L, -1));
        }
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        KeepSurfaceTextureView keepSurfaceTextureView = this.u;
        if (keepSurfaceTextureView != null) {
            keepSurfaceTextureView.setSurfaceTextureListener(null);
        }
        MV().LJJII();
        MV().LJJI(null);
        GV().LJJII();
        this.h = true;
    }

    public final boolean wV() {
        int facialGuessExitDialogMaxCount;
        Group group;
        Group group2;
        int i = this.r4;
        FacialGuessGameData facialGuessGameData = SpringFacialSettings.LIZ().getFacialGuessGameData();
        if (facialGuessGameData != null) {
            facialGuessExitDialogMaxCount = facialGuessGameData.getFacialGuessExitDialogMaxCount();
        } else {
            facialGuessExitDialogMaxCount = 1;
        }
        if (i <= facialGuessExitDialogMaxCount && (((group = this.H) == null || group.getVisibility() != 0) && ((group2 = this.f7874m) == null || group2.getVisibility() != 0))) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void RV() {
        String clickAudioUrl;
        FacialGuessGameData facialGuessGameData = SpringFacialSettings.LIZ().getFacialGuessGameData();
        if (facialGuessGameData != null && (clickAudioUrl = facialGuessGameData.getClickAudioUrl()) != null && !HV().LJIIIZ()) {
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            objectRef.element = "facial_click_audio";
            C693502gU.LIZ("playClickAudio", new ALambdaS172S1200000_48(objectRef, (Ref.ObjectRef<String>) this, (IMGuessFacialFragment) clickAudioUrl, (String) 0));
            HV().LJIJ((String) objectRef.element, clickAudioUrl);
            HV().LJJ(false);
            HV().LJIIJJI();
        }
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        IMLog2.LJIIJ(IMModuleTag.RECOGNIZE_SENSE, "onDestroy", null);
        EventBusWrapper.unregister(this);
        C2249341Cu9.LIZ.getClass();
        this.H2.removeObserver(this.o4);
        LottieAnimationView lottieAnimationView = this.H1;
        if (lottieAnimationView != null) {
            lottieAnimationView.pauseAnimation();
        }
        MV().LJIILJJIL();
        GV().LJIILJJIL();
        this.V2.clear();
        ValueAnimator valueAnimator = this.L1;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        QmiHandler.removeCallbacks2(this.o3, this.n4);
        QmiHandler.removeCallbacks2(this.o3, this.H3);
        QmiHandler.removeCallbacks2(this.o3, this.P3);
    }

    /* JADX WARN: Type inference failed for: r0v20, types: [X.0K52] */
    /* JADX WARN: Type inference failed for: r0v21, types: [X.0Jjp] */
    /* JADX WARN: Type inference failed for: r0v23, types: [X.1Cu8] */
    /* JADX WARN: Type inference failed for: r0v25, types: [com.bytedance.im.mangguo.answer.IMGuessFacialFragment$recognizeSenseMsgCallback$1] */
    public IMGuessFacialFragment() {
        Boolean bool = Boolean.FALSE;
        this.j = new MutableLiveData<>(bool);
        this.z = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 89));
        this.A = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 86));
        this.B = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 87));
        this.C = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 88));
        this.D = new MutableLiveData<>(bool);
        this.p2 = new MutableLiveData<>();
        this.v2 = new LinkedHashMap();
        this.x2 = new ArrayList();
        this.H2 = new MutableLiveData<>(1);
        this.P2 = 1;
        this.V2 = new CompositeDisposable();
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "IMGuessFacialFragment_<init>_mainHandler");
        this.o3 = transmitHandler;
        this.C3 = 10.0f;
        this.G3 = 10.0f;
        this.H3 = new Runnable() { // from class: X.0K52
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.getClass();
                IMGuessFacialFragment iMGuessFacialFragment = this.a;
                iMGuessFacialFragment.getClass();
                C693502gU.LIZ("IMGuessFacialFragment-showErrorDialog", new ALambdaS879S0100000_48(iMGuessFacialFragment, 21));
            }
        };
        this.P3 = new Runnable() { // from class: X.0Jjp
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                IMLog2.LIZJ(IMModuleTag.RECOGNIZE_SENSE, "merge pic timeout");
                IMGuessFacialFragment iMGuessFacialFragment = this.a;
                iMGuessFacialFragment.V3 = true;
                IMGuessFacialFragment.XV(iMGuessFacialFragment);
                C2201271Ayo.LIZJ("merge", "answering", "timeout", null, null, null, 56);
            }
        };
        this.m4 = new RunnableC2249321Cu7(this);
        this.n4 = new Runnable() { // from class: X.1Cu8
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.ZV();
            }
        };
        this.o4 = new AObjectS150S0100000_12(this, 0);
        this.p4 = new InterfaceC497750JXe() { // from class: com.bytedance.im.mangguo.answer.IMGuessFacialFragment$recognizeSenseMsgCallback$1
            @Override // X.InterfaceC497750JXe
            public final void LIZ(FaceFeaturePickMessage faceFeaturePickMessage) {
                String status;
                String status2;
                String status3;
                Integer errorCode;
                final String mergedPicPath;
                EncryptUrlModel encryptUrlModel;
                FaceFeatureData data;
                FaceFeatureData data2;
                FaceFeatureData data3;
                IMModuleTag iMModuleTag = IMModuleTag.RECOGNIZE_SENSE;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("startRunNleEffect onMessageReceived, response: ");
                sb.append(faceFeaturePickMessage);
                Integer errorCode2 = null;
                IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
                if (faceFeaturePickMessage != null && (data3 = faceFeaturePickMessage.getData()) != null) {
                    status = data3.getStatus();
                } else {
                    status = null;
                }
                if (Intrinsics.areEqual(status, "mergeFacialFeaturesReady")) {
                    Function1<? super FaceFeaturePickMessage, Unit> function1 = this.LIZ.q4;
                    if (function1 != null) {
                        function1.invoke(faceFeaturePickMessage);
                        return;
                    }
                    return;
                }
                if (faceFeaturePickMessage != null && (data2 = faceFeaturePickMessage.getData()) != null) {
                    status2 = data2.getStatus();
                } else {
                    status2 = null;
                }
                if (Intrinsics.areEqual(status2, "splitOptionCollection")) {
                    IMGuessFacialFragment iMGuessFacialFragment = this.LIZ;
                    Function1<? super FaceFeaturePickMessage, Unit> function12 = iMGuessFacialFragment.q4;
                    iMGuessFacialFragment.q4 = null;
                    if (function12 == null) {
                        return;
                    }
                    function12.invoke(faceFeaturePickMessage);
                    return;
                }
                if (faceFeaturePickMessage != null && (data = faceFeaturePickMessage.getData()) != null) {
                    status3 = data.getStatus();
                } else {
                    status3 = null;
                }
                if (Intrinsics.areEqual(status3, "mergeFacialFeatures")) {
                    IMGuessFacialFragment iMGuessFacialFragment2 = this.LIZ;
                    QmiHandler.removeCallbacks2(iMGuessFacialFragment2.o3, iMGuessFacialFragment2.P3);
                    if (this.LIZ.V3) {
                        return;
                    }
                    FaceFeatureData data4 = faceFeaturePickMessage.getData();
                    if (data4 != null && (errorCode = data4.getErrorCode()) != null && errorCode.intValue() == 0) {
                        FaceFeatureData data5 = faceFeaturePickMessage.getData();
                        if (data5 != null && (mergedPicPath = data5.getMergedPicPath()) != null) {
                            final IMGuessFacialFragment iMGuessFacialFragment3 = this.LIZ;
                            iMGuessFacialFragment3.updateProgress(30);
                            final long jCurrentTimeMillis = System.currentTimeMillis();
                            InterfaceC558330LoK interfaceC558330LoK = new InterfaceC558330LoK() { // from class: X.0Kp2
                                @Override // X.InterfaceC558370LoO
                                public final void LIZIZ(double d) {
                                }

                                @Override // X.InterfaceC558370LoO
                                public final void LIZJ(C558620Lon c558620Lon) {
                                    IMGuessFacialFragment.XV(iMGuessFacialFragment3);
                                    CopyOnWriteArrayList<Long> copyOnWriteArrayList = C2201271Ayo.LIZ;
                                    C2201271Ayo.LIZJ("upload_image", "answering", "fail", null, null, Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis), 24);
                                }

                                @Override // X.InterfaceC558330LoK
                                public final void LJIILL(UrlModel urlModel, String str, boolean z) {
                                    String str2;
                                    String string;
                                    long j;
                                    long j2;
                                    boolean zBooleanValue;
                                    Boolean bool2;
                                    iMGuessFacialFragment3.updateProgress(60);
                                    IMModuleTag iMModuleTag2 = IMModuleTag.RECOGNIZE_SENSE;
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append("uploadImage onComplete, uploadImagePath: ");
                                    sb2.append(str);
                                    sb2.append(", urlModel: ");
                                    sb2.append(urlModel);
                                    sb2.append(", realUpload: ");
                                    sb2.append(z);
                                    String strLIZ = null;
                                    IMLog2.LJIIJ(iMModuleTag2, StringBuilderCache.release(sb2), null);
                                    if (!(urlModel instanceof EncryptUrlModel)) {
                                        IMGuessFacialFragment.XV(iMGuessFacialFragment3);
                                        CopyOnWriteArrayList<Long> copyOnWriteArrayList = C2201271Ayo.LIZ;
                                        C2201271Ayo.LIZJ("upload_image", "answering", "fail", null, null, Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis), 24);
                                        return;
                                    }
                                    CopyOnWriteArrayList<Long> copyOnWriteArrayList2 = C2201271Ayo.LIZ;
                                    String str3 = null;
                                    C2201271Ayo.LIZJ("upload_image", "answering", "success", null, null, Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis), 24);
                                    IMGuessFacialFragment iMGuessFacialFragment4 = iMGuessFacialFragment3;
                                    C533330Kp6 c533330Kp6 = iMGuessFacialFragment4.f;
                                    if (c533330Kp6 != null) {
                                        str2 = c533330Kp6.LIZIZ;
                                        str3 = c533330Kp6.LIZ;
                                    } else {
                                        str2 = null;
                                    }
                                    long j3 = (long) (iMGuessFacialFragment4.G2 * 1000);
                                    Map<String, Integer> map = iMGuessFacialFragment4.v2;
                                    EncryptUrlModel encryptUrlModel2 = (EncryptUrlModel) urlModel;
                                    String oid = encryptUrlModel2.getOid();
                                    String skey = encryptUrlModel2.getSkey();
                                    String md5 = encryptUrlModel2.getMd5();
                                    C0KVA c0kva = iMGuessFacialFragment3.y2;
                                    if (c0kva != null) {
                                        strLIZ = c0kva.LIZ();
                                    }
                                    C0KVC c0kvc = new C0KVC(oid, skey, md5, null, C0HNO.LIZIZ(strLIZ, encryptUrlModel2.getMd5()));
                                    Bundle arguments = iMGuessFacialFragment3.getArguments();
                                    if (arguments == null || (string = arguments.getString("reflow_cid")) == null) {
                                        string = "";
                                    }
                                    Bundle arguments2 = iMGuessFacialFragment3.getArguments();
                                    long j4 = 0;
                                    if (arguments2 != null) {
                                        j = arguments2.getInt("conversation_type");
                                    } else {
                                        j = 0;
                                    }
                                    Bundle arguments3 = iMGuessFacialFragment3.getArguments();
                                    if (arguments3 != null) {
                                        j2 = arguments3.getLong("conversation_short_id");
                                    } else {
                                        j2 = 0;
                                    }
                                    Bundle arguments4 = iMGuessFacialFragment3.getArguments();
                                    if (arguments4 != null) {
                                        j4 = arguments4.getLong("message_id");
                                    }
                                    C533330Kp6 c533330Kp62 = iMGuessFacialFragment3.f;
                                    if (c533330Kp62 != null && (bool2 = c533330Kp62.LJIIIIZZ) != null) {
                                        zBooleanValue = bool2.booleanValue();
                                    } else {
                                        zBooleanValue = false;
                                    }
                                    C0K53 c0k53 = new C0K53(str2, str3, j3, map, c0kvc, j2, string, j, j4, zBooleanValue);
                                    IMGuessFacialFragment iMGuessFacialFragment5 = iMGuessFacialFragment3;
                                    String str4 = mergedPicPath;
                                    iMGuessFacialFragment5.updateProgress(90);
                                    if (!iMGuessFacialFragment5.isDetached()) {
                                        C693502gU.LIZ("IMGuessFacialFragment-commitAnswer", new ALambdaS141S1200000_12(iMGuessFacialFragment5, c0k53, str4, 3));
                                    }
                                }
                            };
                            ConcurrentHashMap<String, ImResCacheModel> concurrentHashMap = C525130Kbs.LIZ;
                            ImResCacheModel imResCacheModelLIZJ = C525130Kbs.LIZJ(3, Boolean.TRUE, mergedPicPath);
                            if (imResCacheModelLIZJ != null && (encryptUrlModel = imResCacheModelLIZJ.getEncryptUrlModel()) != null) {
                                interfaceC558330LoK.LJIILL(encryptUrlModel, mergedPicPath, false);
                            } else {
                                UploadManager.LIZJ().LJI(mergedPicPath, 1, 3, interfaceC558330LoK, mergedPicPath, true, false);
                            }
                        }
                        CopyOnWriteArrayList<Long> copyOnWriteArrayList = C2201271Ayo.LIZ;
                        FaceFeatureData data6 = faceFeaturePickMessage.getData();
                        if (data6 != null) {
                            errorCode2 = data6.getErrorCode();
                        }
                        C2201271Ayo.LIZJ("merge", "answering", "success", null, errorCode2, Long.valueOf(System.currentTimeMillis() - this.LIZ.k4), 8);
                        return;
                    }
                    IMGuessFacialFragment.XV(this.LIZ);
                    CopyOnWriteArrayList<Long> copyOnWriteArrayList2 = C2201271Ayo.LIZ;
                    FaceFeatureData data7 = faceFeaturePickMessage.getData();
                    if (data7 != null) {
                        errorCode2 = data7.getErrorCode();
                    }
                    C2201271Ayo.LIZJ("merge", "answering", "fail", null, errorCode2, Long.valueOf(System.currentTimeMillis() - this.LIZ.k4), 8);
                    return;
                }
                NoticeSessionUtilsKt.runOnMain(this, new ALambdaS833S0100000_2(this.LIZ, 162));
            }
        };
        this.s4 = -1;
        this.t4 = -1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void BV() {
        String audioUrl;
        IMLog2.LIZ(IMModuleTag.CHAT_MANGGUO_CARD, "closeVideoAndStartGame", null);
        KeepSurfaceTextureView keepSurfaceTextureView = this.u;
        if (keepSurfaceTextureView != null) {
            keepSurfaceTextureView.setSurfaceTextureListener(null);
        }
        MV().LJJII();
        MV().LJJI(null);
        MV().LJIILJJIL();
        if (SpringFacialSettings.LIZ().getRetryFixEnable()) {
            this.h = true;
        }
        FacialGuessGameData facialGuessGameData = SpringFacialSettings.LIZ().getFacialGuessGameData();
        if (facialGuessGameData != null && (audioUrl = facialGuessGameData.getAudioUrl()) != null && !GV().LJIIIZ()) {
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            objectRef.element = "facial_audio";
            C693502gU.LIZ("playRemoteAudio", new ALambdaS172S1200000_48(objectRef, (Ref.ObjectRef<String>) this, (IMGuessFacialFragment) audioUrl, (String) 2));
            GV().LJIJ((String) objectRef.element, audioUrl);
            GV().LJJ(true);
            GV().LJIIJJI();
        }
        NV();
        TV((int) (this.C3 * 101));
    }

    public final void FV() {
        IMModuleTag iMModuleTag = IMModuleTag.CHAT_MANGGUO_CARD;
        IMLog2.LIZ(iMModuleTag, " start fetchData", null);
        long jCurrentTimeMillis = System.currentTimeMillis();
        C2249341Cu9 c2249341Cu9 = C2249341Cu9.LIZ;
        C533330Kp6 c533330Kp6 = this.f;
        ALambdaS40S0100100_12 aLambdaS40S0100100_12 = new ALambdaS40S0100100_12(this, jCurrentTimeMillis, 1);
        final ALambdaS896S0100000_12 aLambdaS896S0100000_12 = new ALambdaS896S0100000_12(this, 79);
        c2249341Cu9.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("fetchData, facialInfo = ");
        sb.append(c533330Kp6);
        IMLog2.LIZ(iMModuleTag, StringBuilderCache.release(sb), null);
        if (c533330Kp6 == null) {
            aLambdaS896S0100000_12.invoke(new Throwable("facialInfo is null"));
            return;
        }
        try {
            IMFacialRequestViewModel iMFacialRequestViewModelLIZ = C0K54.LIZ(this);
            if (iMFacialRequestViewModelLIZ != null) {
                iMFacialRequestViewModelLIZ.dl1(c533330Kp6, ExerciseGetSourceTypeEnum.ExerciseGetSourceOnClick.getValue(), new ALambdaS896S0100000_12((Function1) aLambdaS40S0100100_12, (Function1<? super Long, Unit>) 76), new Function1<Throwable, Unit>() { // from class: com.bytedance.im.mangguo.answer.IMGuessFacialDataManager$fetchData$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                        Throwable it = th;
                        Intrinsics.checkNotNullParameter(it, "it");
                        aLambdaS896S0100000_12.invoke(it);
                        return Unit.INSTANCE;
                    }
                });
            } else {
                aLambdaS896S0100000_12.invoke(new Throwable("viewModel is null"));
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.i.man3.ans.img5", "fetd", "java/lang/Exception", ProfileManager.VERSION);
            IMModuleTag iMModuleTag2 = IMModuleTag.CHAT_MANGGUO_CARD;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("fetchData, error = ");
            sb2.append(e);
            IMLog2.LIZJ(iMModuleTag2, StringBuilderCache.release(sb2));
            aLambdaS896S0100000_12.invoke(e);
        }
    }

    public final void SV() {
        Number faceMergeTimeOutThreshold;
        FaceFeaturePickMessage faceFeaturePickMessage = new FaceFeaturePickMessage("messageExchange", "NewYearFeaturePicking", new FaceFeatureData("mergeFacialFeatures", null, "", "", null, this.x2, ""));
        FragmentActivity activity = getActivity();
        if (activity != null) {
            QmiHandler.removeCallbacks2(this.o3, this.P3);
            FacialGuessShootInfo facialGuessShootInfo = SpringFacialSettings.LIZ().getFacialGuessShootInfo();
            if (facialGuessShootInfo == null || (faceMergeTimeOutThreshold = facialGuessShootInfo.getFaceMergeTimeOutThreshold()) == null) {
                faceMergeTimeOutThreshold = 20;
            }
            this.o3.postDelayed(this.P3, faceMergeTimeOutThreshold.longValue() * 1000);
            this.V3 = false;
            IMModuleTag iMModuleTag = IMModuleTag.RECOGNIZE_SENSE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("sendMsgToEffect message = ");
            sb.append(FormatExtensionKtKt.toJSONString(faceFeaturePickMessage));
            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
            this.k4 = System.currentTimeMillis();
            C2201271Ayo.LIZJ("merge", "answering", "invoke", null, null, null, 56);
            PlatformAbility.LIZIZ.getAvTools().LJJJ(activity, this, faceFeaturePickMessage);
        }
    }

    public final void aW() {
        String facialGuessResultSubTitle;
        String facialGuessResultTitle;
        String facialGuessLoadingSubTitle;
        String facialGuessLoadingTitle;
        IMLog2.LIZ(IMModuleTag.CHAT_MANGGUO_CARD, "switchToResult", null);
        Group group = this.b2;
        if (group != null) {
            group.setVisibility(8);
        }
        View view = this.H0;
        if (view != null) {
            view.setVisibility(8);
        }
        View view2 = this.L0;
        if (view2 != null) {
            view2.setVisibility(8);
        }
        View view3 = this.P0;
        if (view3 != null) {
            view3.setVisibility(8);
        }
        View view4 = this.V0;
        if (view4 != null) {
            view4.setVisibility(8);
        }
        DuxTextView duxTextView = this.u1;
        if (duxTextView != null) {
            duxTextView.setVisibility(8);
        }
        DuxTextView duxTextView2 = this.v1;
        if (duxTextView2 != null) {
            duxTextView2.setVisibility(8);
        }
        Group group2 = this.g2;
        if (group2 != null) {
            group2.setVisibility(0);
        }
        DuxTextView duxTextView3 = this.u1;
        if (duxTextView3 != null) {
            FacialGuessGameData facialGuessGameData = SpringFacialSettings.LIZ().getFacialGuessGameData();
            if (facialGuessGameData == null || (facialGuessLoadingTitle = facialGuessGameData.getFacialGuessLoadingTitle()) == null) {
                facialGuessLoadingTitle = "一眼认出我";
            }
            duxTextView3.setText(facialGuessLoadingTitle);
        }
        DuxTextView duxTextView4 = this.v1;
        if (duxTextView4 != null) {
            FacialGuessGameData facialGuessGameData2 = SpringFacialSettings.LIZ().getFacialGuessGameData();
            if (facialGuessGameData2 == null || (facialGuessLoadingSubTitle = facialGuessGameData2.getFacialGuessLoadingSubTitle()) == null) {
                facialGuessLoadingSubTitle = "是否真朋友，找出五官见分晓";
            }
            duxTextView4.setText(facialGuessLoadingSubTitle);
        }
        DuxTextView duxTextView5 = this.x1;
        if (duxTextView5 != null) {
            FacialGuessGameData facialGuessGameData3 = SpringFacialSettings.LIZ().getFacialGuessGameData();
            if (facialGuessGameData3 == null || (facialGuessResultTitle = facialGuessGameData3.getFacialGuessResultTitle()) == null) {
                facialGuessResultTitle = "题目已完成";
            }
            duxTextView5.setText(facialGuessResultTitle);
        }
        DuxTextView duxTextView6 = this.y1;
        if (duxTextView6 != null) {
            FacialGuessGameData facialGuessGameData4 = SpringFacialSettings.LIZ().getFacialGuessGameData();
            if (facialGuessGameData4 == null || (facialGuessResultSubTitle = facialGuessGameData4.getFacialGuessResultSubTitle()) == null) {
                facialGuessResultSubTitle = "测试结果火速生成中";
            }
            duxTextView6.setText(facialGuessResultSubTitle);
        }
        DuxTextView duxTextView7 = this.C1;
        if (duxTextView7 != null) {
            duxTextView7.setText("0%");
        }
        LottieAnimationView lottieAnimationView = this.H1;
        if (lottieAnimationView != null) {
            lottieAnimationView.setVisibility(0);
        }
        LottieAnimationView lottieAnimationView2 = this.H1;
        if (lottieAnimationView2 != null) {
            lottieAnimationView2.setAnimation("3_testcompleted_vector_red.json");
        }
        LottieAnimationView lottieAnimationView3 = this.H1;
        if (lottieAnimationView3 != null) {
            lottieAnimationView3.setProgress(0.0f);
        }
    }

    public final void WV() {
        Boolean boolValueOf;
        String string;
        String closeAlertMessage;
        String closeAlertTitle;
        this.r4++;
        IMModuleTag iMModuleTag = IMModuleTag.CHAT_MANGGUO_CARD;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("showAlertDialog videoPlayView?.isTextureAvailable: ");
        KeepSurfaceTextureView keepSurfaceTextureView = this.u;
        String string2 = null;
        if (keepSurfaceTextureView != null) {
            boolValueOf = Boolean.valueOf(keepSurfaceTextureView.c);
        } else {
            boolValueOf = null;
        }
        sb.append(boolValueOf);
        sb.append(", exitDialogClickCount = ");
        sb.append(this.r4);
        sb.append(", canShowAlertDialog = ");
        sb.append(wV());
        sb.append(", ");
        IMLog2.LIZ(iMModuleTag, StringBuilderCache.release(sb), null);
        if (!wV()) {
            FragmentActivity activity = getActivity();
            if (activity != null) {
                activity.finish();
                return;
            }
            return;
        }
        if (zV()) {
            MV().LJIIJ();
        }
        if (uV()) {
            GV().LJIIJ();
        }
        if (xV()) {
            this.V2.clear();
            if (!this.T2) {
                C693502gU.LIZ("showBlurView", new ALambdaS879S0100000_48(this, 19));
            }
        }
        FacialGuessGameData facialGuessGameData = SpringFacialSettings.LIZ().getFacialGuessGameData();
        if (facialGuessGameData != null && (closeAlertTitle = facialGuessGameData.getCloseAlertTitle()) != null && closeAlertTitle.length() != 0) {
            FacialGuessGameData facialGuessGameData2 = SpringFacialSettings.LIZ().getFacialGuessGameData();
            if (facialGuessGameData2 != null) {
                string = facialGuessGameData2.getCloseAlertTitle();
            } else {
                string = null;
            }
        } else {
            string = requireContext().getString(R.string.__res_0x7f113f0a);
        }
        FacialGuessGameData facialGuessGameData3 = SpringFacialSettings.LIZ().getFacialGuessGameData();
        if (facialGuessGameData3 != null && (closeAlertMessage = facialGuessGameData3.getCloseAlertMessage()) != null && closeAlertMessage.length() != 0) {
            FacialGuessGameData facialGuessGameData4 = SpringFacialSettings.LIZ().getFacialGuessGameData();
            if (facialGuessGameData4 != null) {
                string2 = facialGuessGameData4.getCloseAlertMessage();
            }
        } else {
            string2 = requireContext().getString(R.string.__res_0x7f113f09);
        }
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        DuxAlertDialogBuilder duxAlertDialogBuilder = new DuxAlertDialogBuilder(fragmentActivityRequireActivity);
        duxAlertDialogBuilder.message(string2);
        duxAlertDialogBuilder.title(string);
        duxAlertDialogBuilder.horizontalButton();
        String string3 = requireContext().getString(R.string.__res_0x7f113f07);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        duxAlertDialogBuilder.negativeButton(string3, new ALambdaS984S0100000_48(this, 6));
        String string4 = requireContext().getString(R.string.__res_0x7f113f08);
        Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
        duxAlertDialogBuilder.positiveButton(string4, new ALambdaS949S0100000_12(this, 8));
        duxAlertDialogBuilder.show();
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceview) {
        Intrinsics.checkNotNullParameter(surfaceview, "surfaceview");
        this.E = false;
        return true;
    }

    public final void updateProgress(int i) {
        if (i > 0 && i <= 100) {
            NoticeSessionUtilsKt.runOnMain(this, new ALambdaS190S0101000_48(this, i, 0));
        }
    }

    public static String EV(String str) {
        return StringsKt__StringsKt.substringBeforeLast$default((String) CollectionsKt___CollectionsKt.last(StringsKt__StringsKt.split$default((CharSequence) str, new String[]{"/"}, false, 0, 6, (Object) null)), ".", (String) null, 2, (Object) null);
    }

    public static void XV(IMGuessFacialFragment iMGuessFacialFragment) {
        String facialGuessErrorText;
        FacialGuessGameData facialGuessGameData = SpringFacialSettings.LIZ().getFacialGuessGameData();
        if (facialGuessGameData == null || (facialGuessErrorText = facialGuessGameData.getFacialGuessErrorText()) == null) {
            facialGuessErrorText = "服务器出小差，请点击重试";
        }
        iMGuessFacialFragment.getClass();
        NoticeSessionUtilsKt.runOnMain(iMGuessFacialFragment, new ALambdaS27S1110000_12(iMGuessFacialFragment, facialGuessErrorText, true, 0));
    }

    @Subscribe(sticky = true, threadMode = ThreadMode.MAIN)
    public final void onMuteRemindEvent(C960400azT event) {
        Intrinsics.checkNotNullParameter(event, "event");
        IMModuleTag iMModuleTag = IMModuleTag.CHAT_MANGGUO_CARD;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onMuteRemindEvent: ");
        sb.append(event.LIZ);
        sb.append(", showAnimation: ");
        sb.append(event.LIZIZ);
        IMLog2.LIZ(iMModuleTag, StringBuilderCache.release(sb), null);
        this.D.postValue(Boolean.TRUE);
    }

    public static String JV(int i) {
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        if (i != 5) {
                            return String.valueOf(SenseEnum.Unknown.getValue());
                        }
                        return String.valueOf(SenseEnum.SenseFaceFeature.getValue());
                    }
                    return String.valueOf(SenseEnum.SenseEyebrow.getValue());
                }
                return String.valueOf(SenseEnum.SenseNose.getValue());
            }
            return String.valueOf(SenseEnum.SenseEye.getValue());
        }
        return String.valueOf(SenseEnum.SenseMouth.getValue());
    }

    public static String KV(String str) {
        switch (str.hashCode()) {
            case 49:
                if (!str.equals(ProfileManager.VERSION)) {
                    return "";
                }
                return "eyes";
            case 50:
                if (!str.equals("2")) {
                    return "";
                }
                return "eyebrows";
            case 51:
                if (!str.equals("3")) {
                    return "";
                }
                return "nose";
            case 52:
                if (!str.equals("4")) {
                    return "";
                }
                return "mouth";
            case 53:
                if (!str.equals("5")) {
                    return "";
                }
                return "face";
            default:
                return "";
        }
    }

    public final void OV(String actionType) {
        String str;
        String uid;
        CopyOnWriteArrayList<Long> copyOnWriteArrayList = C2201271Ayo.LIZ;
        C533330Kp6 c533330Kp6 = this.f;
        if (c533330Kp6 == null || (str = c533330Kp6.LIZ) == null) {
            str = "";
        }
        Intrinsics.checkNotNullParameter(actionType, "actionType");
        C0FF8 c0ff8 = new C0FF8();
        c0ff8.LIZ.LIZIZ = str;
        c0ff8.LIZ.LJ = "facial_result";
        c0ff8.LIZIZ(UserRequestParam.Scene.CACHE);
        IMUser iMUserLJJ = IMUserRepository.LJJ(c0ff8.LIZ);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("action_type", actionType);
        if (iMUserLJJ != null) {
            uid = iMUserLJJ.getUid();
        } else {
            uid = null;
        }
        linkedHashMap.put("from_user_id", String.valueOf(uid));
        C1866710yZG.LJFF("facial_features_challenge_answering_exit_popup_click", linkedHashMap);
    }

    public final void PV(String actionType) {
        String str;
        String uid;
        CopyOnWriteArrayList<Long> copyOnWriteArrayList = C2201271Ayo.LIZ;
        C533330Kp6 c533330Kp6 = this.f;
        if (c533330Kp6 == null || (str = c533330Kp6.LIZ) == null) {
            str = "";
        }
        Intrinsics.checkNotNullParameter(actionType, "actionType");
        C0FF8 c0ff8 = new C0FF8();
        c0ff8.LIZ.LIZIZ = str;
        c0ff8.LIZ.LJ = "facial_result";
        c0ff8.LIZIZ(UserRequestParam.Scene.CACHE);
        IMUser iMUserLJJ = IMUserRepository.LJJ(c0ff8.LIZ);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (iMUserLJJ != null) {
            uid = iMUserLJJ.getUid();
        } else {
            uid = null;
        }
        linkedHashMap.put("from_user_id", String.valueOf(uid));
        linkedHashMap.put("action_type", actionType);
        C1866710yZG.LJFF("facial_features_challenge_answering_page_click", linkedHashMap);
    }

    public final void TV(final int i) {
        IMLog2.LIZ(IMModuleTag.CHAT_MANGGUO_CARD, "resetClockAndStart", null);
        Observable observableTake = Observable.interval(0L, 10L, TimeUnit.MILLISECONDS).map(new AFunctionS445S0100000_12((Function1) new Function1<Long, Integer>() { // from class: com.bytedance.im.mangguo.answer.IMGuessFacialFragment$countdown$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Integer invoke(Long l) {
                Long it = l;
                Intrinsics.checkNotNullParameter(it, "it");
                return Integer.valueOf(i - ((int) it.longValue()));
            }
        }, 4)).take(i);
        Intrinsics.checkNotNullExpressionValue(observableTake, "take(...)");
        this.V2.add(observableTake.subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS99S0100000_12((Function1) new ALambdaS932S0100000_48(this, 41), 9), new AConsumerS99S0100000_12(new Function1<Throwable, Unit>() { // from class: com.bytedance.im.mangguo.answer.IMGuessFacialFragment$resetClockAndStart$disposable$2
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                IMModuleTag iMModuleTag = IMModuleTag.CHAT_MANGGUO_CARD;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("resetClockAndStart, error = ");
                sb.append(th);
                IMLog2.LIZJ(iMModuleTag, StringBuilderCache.release(sb));
                return Unit.INSTANCE;
            }
        }, 9), new Action() { // from class: X.0Jge
            @Override // io.reactivex.functions.Action
            public final void run() {
                IMLog2.LIZJ(IMModuleTag.CHAT_MANGGUO_CARD, "resetClockAndStart, compelete");
            }
        }));
    }

    public final void YV(Typeface typeface) {
        DuxTextView duxTextView = this.s;
        if (duxTextView != null) {
            duxTextView.setTypeface(typeface);
        }
        DuxTextView duxTextView2 = this.f7875t;
        if (duxTextView2 != null) {
            duxTextView2.setTypeface(typeface);
        }
        DuxTextView duxTextView3 = this.L;
        if (duxTextView3 != null) {
            duxTextView3.setTypeface(typeface);
        }
        GradientTextView gradientTextView = this.M;
        if (gradientTextView != null) {
            gradientTextView.setTypeface(typeface);
        }
        GradientTextView gradientTextView2 = this.f7871O;
        if (gradientTextView2 != null) {
            gradientTextView2.setTypeface(typeface);
        }
        GradientTextView gradientTextView3 = this.N;
        if (gradientTextView3 != null) {
            gradientTextView3.setTypeface(typeface);
        }
        GradientTextView gradientTextView4 = this.P;
        if (gradientTextView4 != null) {
            gradientTextView4.setTypeface(typeface);
        }
        DuxTextView duxTextView4 = this.U;
        if (duxTextView4 != null) {
            duxTextView4.setTypeface(typeface);
        }
        DuxTextView duxTextView5 = this.V;
        if (duxTextView5 != null) {
            duxTextView5.setTypeface(typeface);
        }
        DuxTextView duxTextView6 = this.u1;
        if (duxTextView6 != null) {
            duxTextView6.setTypeface(typeface);
        }
        DuxTextView duxTextView7 = this.v1;
        if (duxTextView7 != null) {
            duxTextView7.setTypeface(typeface);
        }
        DuxTextView duxTextView8 = this.x1;
        if (duxTextView8 != null) {
            duxTextView8.setTypeface(typeface);
        }
        DuxTextView duxTextView9 = this.y1;
        if (duxTextView9 != null) {
            duxTextView9.setTypeface(typeface);
        }
        DuxTextView duxTextView10 = this.C1;
        if (duxTextView10 != null) {
            duxTextView10.setTypeface(typeface);
        }
    }

    public final void cW(boolean z) {
        String strValueOf;
        if (z) {
            GradientTextView gradientTextView = this.M;
            if (gradientTextView != null) {
                gradientTextView.LJIJJLI();
            }
            GradientTextView gradientTextView2 = this.N;
            if (gradientTextView2 != null) {
                gradientTextView2.LJIJJLI();
            }
            GradientTextView gradientTextView3 = this.f7871O;
            if (gradientTextView3 != null) {
                gradientTextView3.LJIJJLI();
            }
            GradientTextView gradientTextView4 = this.P;
            if (gradientTextView4 != null) {
                gradientTextView4.LJIJJLI();
            }
        } else {
            GradientTextView gradientTextView5 = this.M;
            if (gradientTextView5 != null) {
                gradientTextView5.LJIL();
            }
            GradientTextView gradientTextView6 = this.N;
            if (gradientTextView6 != null) {
                gradientTextView6.LJIL();
            }
            GradientTextView gradientTextView7 = this.f7871O;
            if (gradientTextView7 != null) {
                gradientTextView7.LJIL();
            }
            GradientTextView gradientTextView8 = this.P;
            if (gradientTextView8 != null) {
                gradientTextView8.LJIL();
            }
        }
        float f = this.G3 - 0.01f;
        this.G3 = f;
        if (f >= 0.0f) {
            int i = (int) f;
            int i2 = (int) ((f - i) * 100);
            if (i2 < 10) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append('0');
                sb.append(i2);
                strValueOf = StringBuilderCache.release(sb);
            } else {
                strValueOf = String.valueOf(i2);
            }
            GradientTextView gradientTextView9 = this.M;
            if (gradientTextView9 != null) {
                gradientTextView9.setText(String.valueOf(i));
            }
            GradientTextView gradientTextView10 = this.N;
            if (gradientTextView10 != null) {
                gradientTextView10.setText(strValueOf);
            }
        }
    }

    public final void VV(int i) {
        int iIntValue;
        List<Integer> list;
        Integer num;
        List<Integer> list2;
        Integer num2;
        if (this.v2.containsKey(JV(this.P2))) {
            return;
        }
        this.G2 += this.C3 - this.G3;
        IMModuleTag iMModuleTag = IMModuleTag.RECOGNIZE_SENSE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("choose cost time: ");
        sb.append(this.G2);
        sb.append(", secondsRemaining: ");
        sb.append(this.G3);
        IMLog2.LIZ(iMModuleTag, StringBuilderCache.release(sb), null);
        Map<String, Integer> map = this.v2;
        String strJV = JV(this.P2);
        Map<String, List<Integer>> value = this.p2.getValue();
        int iIntValue2 = -1;
        if (value != null && (list2 = value.get(JV(this.P2))) != null && (num2 = (Integer) CollectionsKt___CollectionsKt.getOrNull(list2, i - 1)) != null) {
            iIntValue = num2.intValue();
        } else {
            iIntValue = -1;
        }
        map.put(strJV, Integer.valueOf(iIntValue));
        List<ChooseFeature> list3 = this.x2;
        String strKV = KV(JV(this.P2));
        Map<String, List<Integer>> value2 = this.p2.getValue();
        if (value2 != null && (list = value2.get(JV(this.P2))) != null && (num = (Integer) CollectionsKt___CollectionsKt.getOrNull(list, i - 1)) != null) {
            iIntValue2 = num.intValue();
        }
        ((ArrayList) list3).add(new ChooseFeature(strKV, Integer.valueOf(iIntValue2)));
        this.o3.postDelayed(this.n4, 300L);
    }

    /* JADX WARN: Removed duplicated region for block: B:111:0x01f0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void UV(int r12) {
        /*
            Method dump skipped, instructions count: 500
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.im.mangguo.answer.IMGuessFacialFragment.UV(int):void");
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        SurfaceView surfaceView;
        RemoteImageView remoteImageView;
        RemoteImageView remoteImageView2;
        Group group;
        DuxImageView duxImageView;
        RemoteImageView remoteImageView3;
        ImAvatarImageView imAvatarImageView;
        DuxTextView duxTextView;
        DuxTextView duxTextView2;
        DuxTextView duxTextView3;
        DuxTextView duxTextView4;
        KeepSurfaceTextureView keepSurfaceTextureView;
        DuxTextView duxTextView5;
        DmtStatusView dmtStatusView;
        DuxTextView duxTextView6;
        Group group2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        DuxTextView duxTextView7;
        Group group3;
        RemoteImageView remoteImageView4;
        DuxImageView duxImageView2;
        RemoteImageView remoteImageView5;
        RemoteImageView remoteImageView6;
        DuxTextView duxTextView8;
        GradientTextView gradientTextView;
        GradientTextView gradientTextView2;
        GradientTextView gradientTextView3;
        GradientTextView gradientTextView4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        ImAvatarImageView imAvatarImageView2;
        DuxTextView duxTextView9;
        DuxTextView duxTextView10;
        DuxTextView duxTextView11;
        ImImageView imImageView;
        ImImageView imImageView2;
        ImImageView imImageView3;
        ImImageView imImageView4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8;
        Group group4;
        Group group5;
        DuxTextView duxTextView12;
        DuxTextView duxTextView13;
        DuxTextView duxTextView14;
        DuxTextView duxTextView15;
        DuxTextView duxTextView16;
        LottieAnimationView lottieAnimationView;
        DuxTextView duxTextView17;
        DuxTextView duxTextView18;
        DmtStatusView dmtStatusView2;
        String str;
        String facialGuessContentBg;
        String facialGuessVideoCloseView;
        String facialGuessAnswerCloseView;
        String facialGuessTitle;
        String facialGuessTitle2;
        String facialGuessVideoBottomTips;
        String facialGuessVideoContent2;
        String facialGuessVideoContent22;
        String facialGuessVideoContent1;
        String facialGuessVideoContent12;
        String facialGuessVideoTitle;
        String facialGuessVideoTitle2;
        Integer num;
        ViewGroup.LayoutParams layoutParams;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        long jCurrentTimeMillis = System.currentTimeMillis();
        View view2 = this.c;
        String facialGuessAnswerMoreView = null;
        if (view2 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.status_bar);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        this.d = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View view3 = this.c;
        if (view3 != null) {
            surfaceView = (SurfaceView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.k7o);
        } else {
            surfaceView = null;
        }
        this.l = surfaceView;
        View view4 = this.c;
        if (view4 != null) {
            remoteImageView = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id.k7b);
        } else {
            remoteImageView = null;
        }
        this.g1 = remoteImageView;
        View view5 = this.c;
        if (view5 != null) {
            remoteImageView2 = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view5, R.id.k7c);
        } else {
            remoteImageView2 = null;
        }
        this.p1 = remoteImageView2;
        View view6 = this.c;
        if (view6 != null) {
            group = (Group) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view6, R.id.k7v);
        } else {
            group = null;
        }
        this.f7874m = group;
        View view7 = this.c;
        if (view7 != null) {
            duxImageView = (DuxImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view7, R.id.k7u);
        } else {
            duxImageView = null;
        }
        this.n = duxImageView;
        View view8 = this.c;
        if (view8 != null) {
            remoteImageView3 = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view8, R.id.im_facial_guess_video_close);
        } else {
            remoteImageView3 = null;
        }
        this.o = remoteImageView3;
        View view9 = this.c;
        if (view9 != null) {
            imAvatarImageView = (ImAvatarImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view9, R.id.im_facial_guess_video_avatar);
        } else {
            imAvatarImageView = null;
        }
        this.p = imAvatarImageView;
        View view10 = this.c;
        if (view10 != null) {
            duxTextView = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view10, R.id.im_facial_guess_video_name);
        } else {
            duxTextView = null;
        }
        this.q = duxTextView;
        View view11 = this.c;
        if (view11 != null) {
            duxTextView2 = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view11, R.id.im_facial_guess_video_title);
        } else {
            duxTextView2 = null;
        }
        this.r = duxTextView2;
        View view12 = this.c;
        if (view12 != null) {
            duxTextView3 = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view12, R.id.im_facial_guess_video_content_1);
        } else {
            duxTextView3 = null;
        }
        this.s = duxTextView3;
        View view13 = this.c;
        if (view13 != null) {
            duxTextView4 = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view13, R.id.im_facial_guess_video_content_2);
        } else {
            duxTextView4 = null;
        }
        this.f7875t = duxTextView4;
        View view14 = this.c;
        if (view14 != null) {
            keepSurfaceTextureView = (KeepSurfaceTextureView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view14, R.id.im_facial_guess_video);
        } else {
            keepSurfaceTextureView = null;
        }
        this.u = keepSurfaceTextureView;
        View view15 = this.c;
        if (view15 != null) {
            duxTextView5 = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view15, R.id.im_facial_guess_video_tips);
        } else {
            duxTextView5 = null;
        }
        this.v = duxTextView5;
        View view16 = this.c;
        if (view16 != null) {
            dmtStatusView = (DmtStatusView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view16, R.id.im_facial_guess_video_loading_view);
        } else {
            dmtStatusView = null;
        }
        this.w = dmtStatusView;
        View view17 = this.c;
        if (view17 != null) {
            duxTextView6 = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view17, R.id.im_facial_guess_video_loading_text);
        } else {
            duxTextView6 = null;
        }
        this.x = duxTextView6;
        View view18 = this.c;
        if (view18 != null) {
            group2 = (Group) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view18, R.id.k7w);
        } else {
            group2 = null;
        }
        this.y = group2;
        View view19 = this.c;
        if (view19 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view19, R.id.im_facial_guess_video_delete_icon);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = null;
        }
        this.F = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View view20 = this.c;
        if (view20 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view20, R.id.im_facial_guess_video_delete_text);
        }
        View view21 = this.c;
        if (view21 != null) {
            duxTextView7 = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view21, R.id.im_facial_guess_video_delete_button);
        } else {
            duxTextView7 = null;
        }
        this.G = duxTextView7;
        View view22 = this.c;
        if (view22 != null) {
            group3 = (Group) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view22, R.id.k7t);
        } else {
            group3 = null;
        }
        this.H = group3;
        View view23 = this.c;
        if (view23 != null) {
            remoteImageView4 = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view23, R.id.k7p);
        } else {
            remoteImageView4 = null;
        }
        this.e = remoteImageView4;
        View view24 = this.c;
        if (view24 != null) {
            duxImageView2 = (DuxImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view24, R.id.k6__res_0x7f0a4ba4);
        } else {
            duxImageView2 = null;
        }
        this.k = duxImageView2;
        View view25 = this.c;
        if (view25 != null) {
            remoteImageView5 = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view25, R.id.k6_);
        } else {
            remoteImageView5 = null;
        }
        this.I = remoteImageView5;
        View view26 = this.c;
        if (view26 != null) {
            remoteImageView6 = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view26, R.id.k7f);
        } else {
            remoteImageView6 = null;
        }
        this.f7870J = remoteImageView6;
        View view27 = this.c;
        if (view27 != null) {
            duxTextView8 = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view27, R.id.im_facial_guess_title);
        } else {
            duxTextView8 = null;
        }
        this.L = duxTextView8;
        View view28 = this.c;
        if (view28 != null) {
            gradientTextView = (GradientTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view28, R.id.im_facial_guess_time_second);
        } else {
            gradientTextView = null;
        }
        this.M = gradientTextView;
        View view29 = this.c;
        if (view29 != null) {
            gradientTextView2 = (GradientTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view29, R.id.im_facial_guess_time_millisecond);
        } else {
            gradientTextView2 = null;
        }
        this.N = gradientTextView2;
        View view30 = this.c;
        if (view30 != null) {
            gradientTextView3 = (GradientTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view30, R.id.im_facial_guess_time_pot);
        } else {
            gradientTextView3 = null;
        }
        this.f7871O = gradientTextView3;
        View view31 = this.c;
        if (view31 != null) {
            gradientTextView4 = (GradientTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view31, R.id.im_facial_guess_time_desc);
        } else {
            gradientTextView4 = null;
        }
        this.P = gradientTextView4;
        View view32 = this.c;
        if (view32 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view32, R.id.k7q);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = null;
        }
        this.R = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View view33 = this.c;
        if (view33 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view33, R.id.k7r);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = null;
        }
        this.Q = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View view34 = this.c;
        if (view34 != null) {
            imAvatarImageView2 = (ImAvatarImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view34, R.id.im_facial_guess_avatar);
        } else {
            imAvatarImageView2 = null;
        }
        this.S = imAvatarImageView2;
        View view35 = this.c;
        if (view35 != null) {
            duxTextView9 = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view35, R.id.im_facial_guess_name);
        } else {
            duxTextView9 = null;
        }
        this.T = duxTextView9;
        View view36 = this.c;
        if (view36 != null) {
            duxTextView10 = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view36, R.id.im_facial_guess_topic);
        } else {
            duxTextView10 = null;
        }
        this.U = duxTextView10;
        View view37 = this.c;
        if (view37 != null) {
            duxTextView11 = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view37, R.id.im_facial_guess_desc);
        } else {
            duxTextView11 = null;
        }
        this.V = duxTextView11;
        View view38 = this.c;
        if (view38 != null) {
            imImageView = (ImImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view38, R.id.im_facial_guess_pic_a);
        } else {
            imImageView = null;
        }
        this.W = imImageView;
        View view39 = this.c;
        if (view39 != null) {
            imImageView2 = (ImImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view39, R.id.im_facial_guess_pic_b);
        } else {
            imImageView2 = null;
        }
        this.f7872X = imImageView2;
        View view40 = this.c;
        if (view40 != null) {
            imImageView3 = (ImImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view40, R.id.im_facial_guess_pic_c);
        } else {
            imImageView3 = null;
        }
        this.f7873Y = imImageView3;
        View view41 = this.c;
        if (view41 != null) {
            imImageView4 = (ImImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view41, R.id.im_facial_guess_pic_d);
        } else {
            imImageView4 = null;
        }
        this.Z = imImageView4;
        View view42 = this.c;
        if (view42 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view42, R.id.k7g);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = null;
        }
        this.H0 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        View view43 = this.c;
        if (view43 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view43, R.id.k7h);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = null;
        }
        this.L0 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        View view44 = this.c;
        if (view44 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view44, R.id.k7i);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = null;
        }
        this.P0 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
        View view45 = this.c;
        if (view45 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view45, R.id.k7j);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = null;
        }
        this.V0 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8;
        View view46 = this.c;
        if (view46 != null) {
            group4 = (Group) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view46, R.id.k7s);
        } else {
            group4 = null;
        }
        this.b2 = group4;
        View view47 = this.c;
        if (view47 != null) {
            group5 = (Group) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view47, R.id.k7l);
        } else {
            group5 = null;
        }
        this.g2 = group5;
        View view48 = this.c;
        if (view48 != null) {
            duxTextView12 = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view48, R.id.k7e);
        } else {
            duxTextView12 = null;
        }
        this.u1 = duxTextView12;
        View view49 = this.c;
        if (view49 != null) {
            duxTextView13 = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view49, R.id.k7d);
        } else {
            duxTextView13 = null;
        }
        this.v1 = duxTextView13;
        View view50 = this.c;
        if (view50 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view50, R.id.im_facial_guess_ret_icon);
        }
        View view51 = this.c;
        if (view51 != null) {
            duxTextView14 = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view51, R.id.im_facial_guess_ret_title);
        } else {
            duxTextView14 = null;
        }
        this.x1 = duxTextView14;
        View view52 = this.c;
        if (view52 != null) {
            duxTextView15 = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view52, R.id.im_facial_guess_ret_desc);
        } else {
            duxTextView15 = null;
        }
        this.y1 = duxTextView15;
        View view53 = this.c;
        if (view53 != null) {
            duxTextView16 = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view53, R.id.im_facial_guess_ret_desc_progress);
        } else {
            duxTextView16 = null;
        }
        this.C1 = duxTextView16;
        View view54 = this.c;
        if (view54 != null) {
            lottieAnimationView = (LottieAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view54, R.id.im_facial_guess_ret_loading_bar);
        } else {
            lottieAnimationView = null;
        }
        this.H1 = lottieAnimationView;
        View view55 = this.c;
        if (view55 != null) {
            duxTextView17 = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view55, R.id.k7a);
        } else {
            duxTextView17 = null;
        }
        this.P1 = duxTextView17;
        View view56 = this.c;
        if (view56 != null) {
            duxTextView18 = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view56, R.id.k6__res_0x7f0a4ba7);
        } else {
            duxTextView18 = null;
        }
        this.T1 = duxTextView18;
        View view57 = this.c;
        if (view57 != null) {
            dmtStatusView2 = (DmtStatusView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view57, R.id.k6__res_0x7f0a4ba8);
        } else {
            dmtStatusView2 = null;
        }
        this.V1 = dmtStatusView2;
        View view58 = this.d;
        if (view58 != null && (layoutParams = view58.getLayoutParams()) != null) {
            layoutParams.height = StatusBarUtils.getStatusBarHeight(requireContext());
        }
        DuxTextView duxTextView19 = this.G;
        if (duxTextView19 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView19, new ACListenerS40S0100000_2(this, 1134));
        }
        DuxTextView duxTextView20 = this.T1;
        if (duxTextView20 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView20, new ACListenerS40S0100000_2(this, 1135));
        }
        RemoteImageView remoteImageView7 = this.o;
        if (remoteImageView7 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(remoteImageView7, new ACListenerS40S0100000_2(this, 1136));
        }
        RemoteImageView remoteImageView8 = this.I;
        if (remoteImageView8 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(remoteImageView8, new ACListenerS40S0100000_2(this, 1137));
        }
        RemoteImageView remoteImageView9 = this.f7870J;
        if (remoteImageView9 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(remoteImageView9, new ACListenerS40S0100000_2(this, 1138));
        }
        ImImageView imImageView5 = this.W;
        if (imImageView5 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imImageView5, new ACListenerS49S0100000_12(this, 6));
        }
        ImImageView imImageView6 = this.f7872X;
        if (imImageView6 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imImageView6, new ACListenerS49S0100000_12(this, 7));
        }
        ImImageView imImageView7 = this.f7873Y;
        if (imImageView7 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imImageView7, new ACListenerS49S0100000_12(this, 8));
        }
        ImImageView imImageView8 = this.Z;
        if (imImageView8 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imImageView8, new ACListenerS49S0100000_12(this, 9));
        }
        this.D.observe(getViewLifecycleOwner(), new C1306104x6(new ALambdaS932S0100000_48(this, 40)));
        MV().d = new InterfaceC2351151Gty() { // from class: X.0Jjz
            @Override // X.InterfaceC2351151Gty
            public final void LLD(boolean z) {
            }

            @Override // X.InterfaceC2351151Gty
            public final void m(boolean z) {
            }

            @Override // X.InterfaceC2351151Gty
            public final void onPrepare() {
            }

            @Override // X.InterfaceC2351151Gty
            public final void onProgressUpdate(int i, int i2) {
            }

            @Override // X.InterfaceC2351151Gty
            public final void onRenderStart() {
            }

            @Override // X.InterfaceC2351151Gty
            public final void onVideoSizeChanged(int i, int i2) {
            }

            @Override // X.InterfaceC2351151Gty
            public final void onPrepared() {
                CopyOnWriteArrayList<Long> copyOnWriteArrayList = C2201271Ayo.LIZ;
                C2201271Ayo.LIZJ("fetch_answering_asset", "before_answering", "success", null, null, Long.valueOf(System.currentTimeMillis() - this.a.l4), 24);
            }

            @Override // X.InterfaceC2351151Gty
            public final void onPlayComplete() {
                IMModuleTag iMModuleTag = IMModuleTag.CHAT_MANGGUO_CARD;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onPlayComplete, ready = ");
                sb.append(this.a.j.getValue());
                IMLog2.LIZ(iMModuleTag, StringBuilderCache.release(sb), null);
                IMGuessFacialFragment iMGuessFacialFragment = this.a;
                iMGuessFacialFragment.h = true;
                if (Intrinsics.areEqual(iMGuessFacialFragment.j.getValue(), Boolean.TRUE)) {
                    this.a.BV();
                    return;
                }
                Group group6 = this.a.H;
                if (group6 == null || group6.getVisibility() != 8) {
                    return;
                }
                Group group7 = this.a.y;
                if (group7 != null) {
                    group7.setVisibility(0);
                }
                DuxTextView duxTextView21 = this.a.x;
                if (duxTextView21 != null) {
                    duxTextView21.setText("加载中");
                }
                IMGuessFacialFragment iMGuessFacialFragment2 = this.a;
                DmtStatusView dmtStatusView3 = iMGuessFacialFragment2.w;
                if (dmtStatusView3 != null) {
                    dmtStatusView3.setBuilder(DmtStatusView.Builder.createDefaultBuilder(iMGuessFacialFragment2.getContext()));
                }
                DmtStatusView dmtStatusView4 = this.a.w;
                if (dmtStatusView4 == null) {
                    return;
                }
                dmtStatusView4.showLoading();
            }

            @Override // X.InterfaceC2351151Gty
            public final void onError(String str2) {
                this.a.h = true;
                CopyOnWriteArrayList<Long> copyOnWriteArrayList = C2201271Ayo.LIZ;
                C2201271Ayo.LIZJ("fetch_answering_asset", "before_answering", "fail", null, null, Long.valueOf(System.currentTimeMillis() - this.a.l4), 24);
            }
        };
        KeepSurfaceTextureView keepSurfaceTextureView2 = this.u;
        if (keepSurfaceTextureView2 != null) {
            keepSurfaceTextureView2.setSurfaceTextureListener(this);
        }
        C533330Kp6 c533330Kp6 = this.f;
        if (c533330Kp6 != null && (num = c533330Kp6.LJIIJ) != null && num.intValue() == 1) {
            MV().LJIJJ(true);
            GV().LJIJJ(true);
            HV().LJIJJ(true);
            IV().LJIJJ(true);
        }
        FV();
        this.H2.observe(getViewLifecycleOwner(), this.o4);
        this.j.observe(getViewLifecycleOwner(), new C1306104x6(new ALambdaS896S0100000_12(this, 81)));
        this.p2.observe(getViewLifecycleOwner(), new C1306104x6(new ALambdaS40S0100100_12(jCurrentTimeMillis, this, 2)));
        C0FF8 c0ff8 = new C0FF8();
        C533330Kp6 c533330Kp62 = this.f;
        if (c533330Kp62 != null) {
            str = c533330Kp62.LIZ;
        } else {
            str = null;
        }
        c0ff8.LIZ.LIZIZ = str;
        c0ff8.LIZIZ(UserRequestParam.Scene.CACHE_DB);
        UserRequestParam userRequestParam = c0ff8.LIZ;
        userRequestParam.LJ = "IMGuessFacialFragment-setupStatusBar";
        IMUserRepository.LJIILJJIL(userRequestParam, new ALambdaS918S0100000_34(this, 9));
        FacialGuessGameData facialGuessGameData = SpringFacialSettings.LIZ().getFacialGuessGameData();
        if (facialGuessGameData != null && (facialGuessVideoTitle = facialGuessGameData.getFacialGuessVideoTitle()) != null && facialGuessVideoTitle.length() != 0) {
            DuxTextView duxTextView21 = this.r;
            if (duxTextView21 != null) {
                FacialGuessGameData facialGuessGameData2 = SpringFacialSettings.LIZ().getFacialGuessGameData();
                if (facialGuessGameData2 != null) {
                    facialGuessVideoTitle2 = facialGuessGameData2.getFacialGuessVideoTitle();
                } else {
                    facialGuessVideoTitle2 = null;
                }
                duxTextView21.setText(facialGuessVideoTitle2);
            }
        } else {
            DuxTextView duxTextView22 = this.r;
            if (duxTextView22 != null) {
                duxTextView22.setText("邀请你参与挑战");
            }
        }
        FacialGuessGameData facialGuessGameData3 = SpringFacialSettings.LIZ().getFacialGuessGameData();
        if (facialGuessGameData3 != null && (facialGuessVideoContent1 = facialGuessGameData3.getFacialGuessVideoContent1()) != null && facialGuessVideoContent1.length() != 0) {
            DuxTextView duxTextView23 = this.s;
            if (duxTextView23 != null) {
                FacialGuessGameData facialGuessGameData4 = SpringFacialSettings.LIZ().getFacialGuessGameData();
                if (facialGuessGameData4 != null) {
                    facialGuessVideoContent12 = facialGuessGameData4.getFacialGuessVideoContent1();
                } else {
                    facialGuessVideoContent12 = null;
                }
                duxTextView23.setText(facialGuessVideoContent12);
            }
        } else {
            DuxTextView duxTextView24 = this.s;
            if (duxTextView24 != null) {
                duxTextView24.setText("限时找五官");
            }
        }
        FacialGuessGameData facialGuessGameData5 = SpringFacialSettings.LIZ().getFacialGuessGameData();
        if (facialGuessGameData5 != null && (facialGuessVideoContent2 = facialGuessGameData5.getFacialGuessVideoContent2()) != null && facialGuessVideoContent2.length() != 0) {
            DuxTextView duxTextView25 = this.f7875t;
            if (duxTextView25 != null) {
                FacialGuessGameData facialGuessGameData6 = SpringFacialSettings.LIZ().getFacialGuessGameData();
                if (facialGuessGameData6 != null) {
                    facialGuessVideoContent22 = facialGuessGameData6.getFacialGuessVideoContent2();
                } else {
                    facialGuessVideoContent22 = null;
                }
                duxTextView25.setText(facialGuessVideoContent22);
            }
        } else {
            DuxTextView duxTextView26 = this.f7875t;
            if (duxTextView26 != null) {
                duxTextView26.setText("一眼认出我");
            }
        }
        C693502gU.LIZ("initData", new ALambdaS877S0100000_46(this, 143));
        DuxTextView duxTextView27 = this.v;
        if (duxTextView27 != null) {
            FacialGuessGameData facialGuessGameData7 = SpringFacialSettings.LIZ().getFacialGuessGameData();
            if (facialGuessGameData7 != null) {
                facialGuessVideoBottomTips = facialGuessGameData7.getFacialGuessVideoBottomTips();
            } else {
                facialGuessVideoBottomTips = null;
            }
            duxTextView27.setText(facialGuessVideoBottomTips);
        }
        FacialGuessGameData facialGuessGameData8 = SpringFacialSettings.LIZ().getFacialGuessGameData();
        if (facialGuessGameData8 != null && (facialGuessTitle = facialGuessGameData8.getFacialGuessTitle()) != null && facialGuessTitle.length() != 0) {
            DuxTextView duxTextView28 = this.L;
            if (duxTextView28 != null) {
                FacialGuessGameData facialGuessGameData9 = SpringFacialSettings.LIZ().getFacialGuessGameData();
                if (facialGuessGameData9 != null) {
                    facialGuessTitle2 = facialGuessGameData9.getFacialGuessTitle();
                } else {
                    facialGuessTitle2 = null;
                }
                duxTextView28.setText(facialGuessTitle2);
            }
        } else {
            DuxTextView duxTextView29 = this.L;
            if (duxTextView29 != null) {
                duxTextView29.setText("当前题目 剩余时间");
            }
        }
        C693502gU.LIZ("set-videoFirstFrameBg", new ALambdaS879S0100000_48(this, 16));
        C555440Ljf c555440Ljf = new C555440Ljf(this.e);
        c555440Ljf.LIZ("IMGuessFacialFragment_bg");
        FacialGuessGameData facialGuessGameData10 = SpringFacialSettings.LIZ().getFacialGuessGameData();
        if (facialGuessGameData10 != null) {
            facialGuessContentBg = facialGuessGameData10.getFacialGuessContentBg();
        } else {
            facialGuessContentBg = null;
        }
        FrescoLoadParams frescoLoadParams = c555440Ljf.LIZ;
        frescoLoadParams.LIZLLL = facialGuessContentBg;
        frescoLoadParams.LJJIJIIJIL = ScalingUtils.ScaleType.FIT_XY;
        Drawable drawable = ContextCompat.getDrawable(requireContext(), R.drawable.im_ic_face_guess_game_bg_3);
        FrescoLoadParams frescoLoadParams2 = c555440Ljf.LIZ;
        frescoLoadParams2.LJJIIZ = drawable;
        ImFrescoHelper.loadFresco(frescoLoadParams2);
        C555440Ljf c555440Ljf2 = new C555440Ljf(this.o);
        c555440Ljf2.LIZ("IMGuessFacialFragment_video_close_view");
        FacialGuessGameData facialGuessGameData11 = SpringFacialSettings.LIZ().getFacialGuessGameData();
        if (facialGuessGameData11 != null) {
            facialGuessVideoCloseView = facialGuessGameData11.getFacialGuessVideoCloseView();
        } else {
            facialGuessVideoCloseView = null;
        }
        FrescoLoadParams frescoLoadParams3 = c555440Ljf2.LIZ;
        frescoLoadParams3.LIZLLL = facialGuessVideoCloseView;
        ScalingUtils.ScaleType scaleType = ScalingUtils.ScaleType.CENTER_INSIDE;
        frescoLoadParams3.LJJIJIIJIL = scaleType;
        c555440Ljf2.LIZ.LJJIIJ = ContextCompat.getDrawable(requireContext(), R.drawable.im_ic_facial_guess_video_left_icon);
        Drawable drawable2 = ContextCompat.getDrawable(requireContext(), R.drawable.im_ic_facial_guess_video_left_icon);
        FrescoLoadParams frescoLoadParams4 = c555440Ljf2.LIZ;
        frescoLoadParams4.LJJIIZ = drawable2;
        ImFrescoHelper.loadFresco(frescoLoadParams4);
        C555440Ljf c555440Ljf3 = new C555440Ljf(this.I);
        c555440Ljf3.LIZ("IMGuessFacialFragment_close_view");
        FacialGuessGameData facialGuessGameData12 = SpringFacialSettings.LIZ().getFacialGuessGameData();
        if (facialGuessGameData12 != null) {
            facialGuessAnswerCloseView = facialGuessGameData12.getFacialGuessAnswerCloseView();
        } else {
            facialGuessAnswerCloseView = null;
        }
        FrescoLoadParams frescoLoadParams5 = c555440Ljf3.LIZ;
        frescoLoadParams5.LIZLLL = facialGuessAnswerCloseView;
        frescoLoadParams5.LJJIJIIJIL = scaleType;
        c555440Ljf3.LIZ.LJJIIJ = ContextCompat.getDrawable(requireContext(), R.drawable.im_ic_facial_guess_left_icon);
        Drawable drawable3 = ContextCompat.getDrawable(requireContext(), R.drawable.im_ic_facial_guess_left_icon);
        FrescoLoadParams frescoLoadParams6 = c555440Ljf3.LIZ;
        frescoLoadParams6.LJJIIZ = drawable3;
        ImFrescoHelper.loadFresco(frescoLoadParams6);
        C555440Ljf c555440Ljf4 = new C555440Ljf(this.f7870J);
        c555440Ljf4.LIZ("IMGuessFacialFragment_more_view");
        FacialGuessGameData facialGuessGameData13 = SpringFacialSettings.LIZ().getFacialGuessGameData();
        if (facialGuessGameData13 != null) {
            facialGuessAnswerMoreView = facialGuessGameData13.getFacialGuessAnswerMoreView();
        }
        FrescoLoadParams frescoLoadParams7 = c555440Ljf4.LIZ;
        frescoLoadParams7.LIZLLL = facialGuessAnswerMoreView;
        frescoLoadParams7.LJJIJIIJIL = scaleType;
        c555440Ljf4.LIZ.LJJIIJ = ContextCompat.getDrawable(requireContext(), R.drawable.im_ic_facial_guess_right_icon);
        Drawable drawable4 = ContextCompat.getDrawable(requireContext(), R.drawable.im_ic_facial_guess_right_icon);
        FrescoLoadParams frescoLoadParams8 = c555440Ljf4.LIZ;
        frescoLoadParams8.LJJIIZ = drawable4;
        ImFrescoHelper.loadFresco(frescoLoadParams8);
        ActivityStack.addAppBackGroundListener(this);
        EventBusWrapper.register(this);
        C2201271Ayo.LIZJ("start_answering", "", "", null, null, null, 56);
        IMFacialPicDownloadViewModel2 iMFacialPicDownloadViewModel2 = (IMFacialPicDownloadViewModel2) this.g.getValue();
        if (iMFacialPicDownloadViewModel2 != null) {
            iMFacialPicDownloadViewModel2.Yk1();
        }
    }

    public final Observable<String> CV(final C0KVA c0kva, final RemoteImageView remoteImageView, final boolean z) {
        IMModuleTag iMModuleTag = IMModuleTag.CHAT_MANGGUO_CARD;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("decryptPic， pic = ");
        sb.append(c0kva.LIZJ());
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        Observable<String> observableSubscribeOn = Observable.create(new ObservableOnSubscribe(remoteImageView, c0kva, z) { // from class: com.bytedance.im.mangguo.answer.IMGuessFacialFragment$decryptPic$1
            public final /* synthetic */ C0KVA LIZIZ;
            public final /* synthetic */ boolean LIZJ;

            {
                this.LIZIZ = c0kva;
                this.LIZJ = z;
            }

            @Override // io.reactivex.ObservableOnSubscribe
            public final void subscribe(ObservableEmitter<String> emitter) {
                Intrinsics.checkNotNullParameter(emitter, "emitter");
                long jCurrentTimeMillis = System.currentTimeMillis();
                IMFacialPicDownloadViewModel2 iMFacialPicDownloadViewModel2 = (IMFacialPicDownloadViewModel2) this.LIZ.g.getValue();
                if (iMFacialPicDownloadViewModel2 != null) {
                    iMFacialPicDownloadViewModel2.Zk1(this.LIZIZ, new ALambdaS5S0110100_12((ObservableEmitter) emitter, (ObservableEmitter<String>) this.LIZJ, (boolean) jCurrentTimeMillis, 1L));
                } else {
                    emitter.onError(new IllegalArgumentException("downloadViewModel is null"));
                }
            }
        }).onErrorReturn(new AFunctionS445S0100000_12(new Function1<Throwable, String>() { // from class: com.bytedance.im.mangguo.answer.IMGuessFacialFragment$decryptPic$2
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ String invoke(Throwable th) {
                Throwable it = th;
                Intrinsics.checkNotNullParameter(it, "it");
                String message = it.getMessage();
                if (message == null) {
                    return "";
                }
                return message;
            }
        }, 4)).subscribeOn(ImThreadManager.LIZLLL());
        Intrinsics.checkNotNullExpressionValue(observableSubscribeOn, "subscribeOn(...)");
        return observableSubscribeOn;
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        String string;
        String string2;
        String string3;
        Long lValueOf;
        Long lValueOf2;
        long j;
        String string4;
        int i;
        String string5;
        String string6;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        boolean z = false;
        this.c = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d180e, viewGroup, false);
        Bundle arguments = getArguments();
        String str = "";
        if (arguments == null || (string = arguments.getString("uid")) == null) {
            string = "";
        }
        Bundle arguments2 = getArguments();
        if (arguments2 == null || (string2 = arguments2.getString("topic_id")) == null) {
            string2 = "";
        }
        Bundle arguments3 = getArguments();
        if (arguments3 == null || (string3 = arguments3.getString("reflow_cid")) == null) {
            string3 = "";
        }
        Bundle arguments4 = getArguments();
        Integer numValueOf = null;
        if (arguments4 != null) {
            lValueOf = Long.valueOf(arguments4.getLong("conversation_short_id"));
        } else {
            lValueOf = null;
        }
        Bundle arguments5 = getArguments();
        if (arguments5 != null) {
            lValueOf2 = Long.valueOf(arguments5.getLong("exercise_conversation_short_id"));
        } else {
            lValueOf2 = null;
        }
        Bundle arguments6 = getArguments();
        if (arguments6 != null) {
            numValueOf = Integer.valueOf(arguments6.getInt("conversation_type"));
        }
        Bundle arguments7 = getArguments();
        if (arguments7 != null) {
            j = arguments7.getLong("message_id");
        } else {
            j = 0;
        }
        Bundle arguments8 = getArguments();
        if (arguments8 == null || (string4 = arguments8.getString("reflow_msg_id")) == null) {
            string4 = "";
        }
        Bundle arguments9 = getArguments();
        if (arguments9 != null) {
            z = arguments9.getBoolean("is_from_back_flow");
        }
        Bundle arguments10 = getArguments();
        if (arguments10 != null) {
            i = arguments10.getInt("is_mute");
        } else {
            i = -1;
        }
        Bundle arguments11 = getArguments();
        if (arguments11 == null || (string5 = arguments11.getString("activity_enter_from")) == null) {
            string5 = "";
        }
        Bundle arguments12 = getArguments();
        if (arguments12 != null && (string6 = arguments12.getString("mango_reflow_channel")) != null) {
            str = string6;
        }
        this.f = new C533330Kp6(string, string2, string3, lValueOf, lValueOf2, numValueOf, Long.valueOf(j), string4, Boolean.valueOf(z), string5, Integer.valueOf(i), str);
        return this.c;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0093  */
    @Override // android.view.TextureView.SurfaceTextureListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onSurfaceTextureAvailable(android.graphics.SurfaceTexture r7, int r8, int r9) {
        /*
            r6 = this;
            java.lang.String r0 = "surfaceview"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            com.ss.android.ugc.aweme.im.sdk.videofileplay.widget.KeepSurfaceTextureView r0 = r6.u
            r5 = 1
            r3 = 0
            if (r0 == 0) goto L82
            boolean r0 = r0.c
            if (r0 != r5) goto L82
            com.ss.android.ugc.aweme.im.sdk.videofileplay.TTVideoPlayerManager r1 = r6.MV()
            com.ss.android.ugc.aweme.im.sdk.videofileplay.widget.KeepSurfaceTextureView r0 = r6.u
            r4 = 0
            if (r0 == 0) goto La2
            android.view.Surface r0 = r0.getSurface()
        L1c:
            r1.LJJI(r0)
            r6.E = r5
            long r0 = java.lang.System.currentTimeMillis()
            r6.l4 = r0
            android.content.Context r2 = r6.requireContext()
            java.lang.String r0 = "requireContext(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r0)
            int r1 = r6.s4
            r0 = -1
            if (r1 == r0) goto L83
            if (r1 != r5) goto L93
        L37:
            com.ss.android.ugc.aweme.im.setting.FacialData r0 = com.ss.android.ugc.aweme.im.setting.SpringFacialSettings.LIZ()
            com.ss.android.ugc.aweme.im.setting.FacialGuessGameData r0 = r0.getFacialGuessGameData()
            if (r0 == 0) goto L45
            java.lang.String r4 = r0.getVideoWideScreenUrl()
        L45:
            boolean r0 = r6.E
            if (r0 == 0) goto L82
            if (r4 == 0) goto L82
            com.ss.android.ugc.aweme.im.sdk.videofileplay.TTVideoPlayerManager r0 = r6.MV()
            boolean r0 = r0.LJIIIZ()
            if (r0 != 0) goto L82
            kotlin.jvm.internal.Ref$ObjectRef r2 = new kotlin.jvm.internal.Ref$ObjectRef
            r2.<init>()
            java.lang.String r0 = "facial_video"
            r2.element = r0
            kotlin.jvm.internal.ALambdaS172S1200000_48 r1 = new kotlin.jvm.internal.ALambdaS172S1200000_48
            r0 = 3
            r1.<init>(r2, r6, r4, r0)
            java.lang.String r0 = "playRemoteVideo"
            X.C693502gU.LIZ(r0, r1)
            com.ss.android.ugc.aweme.im.sdk.videofileplay.TTVideoPlayerManager r1 = r6.MV()
            T r0 = r2.element
            java.lang.String r0 = (java.lang.String) r0
            r1.LJIJ(r0, r4)
            com.ss.android.ugc.aweme.im.sdk.videofileplay.TTVideoPlayerManager r0 = r6.MV()
            r0.LJJ(r3)
            com.ss.android.ugc.aweme.im.sdk.videofileplay.TTVideoPlayerManager r0 = r6.MV()
            r0.LJIIJJI()
        L82:
            return
        L83:
            kotlin.jvm.internal.ALambdaS573S0200000_48 r1 = new kotlin.jvm.internal.ALambdaS573S0200000_48
            r0 = 2
            r1.<init>(r2, r6, r0)
            java.lang.String r0 = "isWideScreen"
            X.C693502gU.LIZ(r0, r1)
            int r0 = r6.s4
            if (r0 != r5) goto L93
            goto L37
        L93:
            com.ss.android.ugc.aweme.im.setting.FacialData r0 = com.ss.android.ugc.aweme.im.setting.SpringFacialSettings.LIZ()
            com.ss.android.ugc.aweme.im.setting.FacialGuessGameData r0 = r0.getFacialGuessGameData()
            if (r0 == 0) goto L45
            java.lang.String r4 = r0.getVideoUrl()
            goto L45
        La2:
            r0 = r4
            goto L1c
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.im.mangguo.answer.IMGuessFacialFragment.onSurfaceTextureAvailable(android.graphics.SurfaceTexture, int, int):void");
    }
}
