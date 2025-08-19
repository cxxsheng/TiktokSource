package com.ss.android.ugc.aweme.shortvideo.edit.newcover.pick;

import X.AbstractActivityC765790TuA;
import X.AbstractC721320SBb;
import X.AbstractC765770Tu8;
import X.AbstractC770800U5j;
import X.C02XT;
import X.C0S1E;
import X.C0S1H;
import X.C0TJ2;
import X.C0TRM;
import X.C0U0M;
import X.C0U0R;
import X.C0U0X;
import X.C1028980cm5;
import X.C1373670lk2;
import X.C1898770zOy;
import X.C2268221DjV;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C681840Qi3;
import X.C759160TjT;
import X.C765500Tth;
import X.C765610Tts;
import X.C765800TuB;
import X.C769420U0b;
import X.C769440U0d;
import X.C769470U0g;
import X.HandlerC285110Azi;
import X.InterfaceC730860Sev;
import X.InterfaceC765680Ttz;
import X.InterfaceC765860TuH;
import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.app.ComponentActivity;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.ViewModelProviders;
import bytedance.util.BdFileUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.ug.UGFileUtilsKt;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.ugc.aha.util.coroutines.CoroutinesUitlsKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.album.AlbumSelectState;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.port.in.recommend.RecommendCoverBean;
import com.ss.android.ugc.aweme.port.in.recommend.RecommendCoverElementBean;
import com.ss.android.ugc.aweme.port.in.recommend.RecommendCoverTaskFinishEvent;
import com.ss.android.ugc.aweme.property.CoverAutoCutFrameExp;
import com.ss.android.ugc.aweme.property.FixAnrJoinThreadDeadLock;
import com.ss.android.ugc.aweme.property.FixPickFrameLaggingExp;
import com.ss.android.ugc.aweme.property.VideoCoverEditUsePixelTemplateAB;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.composer.EnableComposerMigrationAllAlbum;
import com.ss.android.ugc.aweme.services.composer.IComposerService;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.common.CreationDslKt;
import com.ss.android.ugc.aweme.setting.AlbumImageRatio;
import com.ss.android.ugc.aweme.setting.CoverToolsExperienceRecommendOpt;
import com.ss.android.ugc.aweme.setting.RecommendCoverExperiment2;
import com.ss.android.ugc.aweme.shortvideo.edit.newcover.pick.PickFrameScene;
import com.ss.android.ugc.aweme.shortvideo.edit.newcover.pick.manager.AutoCutManager;
import com.ss.android.ugc.aweme.shortvideo.edit.newcover.pick.view.CoverRecommendIndexView;
import com.ss.android.ugc.aweme.shortvideo.edit.newcover.pick.view.NewChooseVideoCoverView;
import com.ss.android.ugc.aweme.shortvideo.edit.newcover.pick.view.RecommendCoverContainerView;
import com.ss.android.ugc.aweme.shortvideo.edit.newcover.preview.PreviewApiComponent;
import com.ss.android.ugc.aweme.shortvideo.edit.newcover.preview.profile.CoverTitleModificationExperiment;
import com.ss.android.ugc.aweme.shortvideo.edit.newcover.utils.NewCoverMob;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniProjectData;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.newcover.ICoverEditData;
import com.ss.android.ugc.aweme.shortvideo.newcover.InfiniCoverEditData;
import com.ss.android.ugc.aweme.shortvideo.newcover.NCChooseEditActivityParams;
import com.ss.android.ugc.aweme.shortvideo.performance.mgr.AVPerformanceMonitor;
import com.ss.android.ugc.aweme.shortvideo.permission.CreativePermissionManager;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.FileMetaInfoQueryManager;
import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import com.ss.android.ugc.aweme.utils.ViewExKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.vesdk.VECommonCallback;
import com.ss.android.vesdk.VEEditor;
import com.ss.android.vesdk.VESize;
import com.ss.ugc.aweme.creation.album.AlbumComposer;
import com.ss.ugc.aweme.creative.CoverClipParams;
import com.ss.ugc.aweme.creative.NleCoverEditDraftModel;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS316S0000000_18;
import kotlin.jvm.internal.AFLambdaS371S0000000_16;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.AFLambdaS413S0000000_53;
import kotlin.jvm.internal.ALambdaS16S0000100_9;
import kotlin.jvm.internal.ALambdaS207S0101000_18;
import kotlin.jvm.internal.ALambdaS489S0200000_16;
import kotlin.jvm.internal.ALambdaS849S0100000_18;
import kotlin.jvm.internal.ALambdaS902S0100000_18;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import t.TimonTransmit;

/* loaded from: classes11.dex */
public final class PickFrameScene extends AbstractC770800U5j implements C0U0M {
    public static final /* synthetic */ KProperty<Object>[] H0;
    public TextView A;
    public Button B;
    public HandlerC285110Azi C;
    public C0S1H D;
    public C02XT E;
    public NleCoverEditDraftModel F;
    public int G;
    public Bitmap H;
    public boolean I;

    /* renamed from: J, reason: collision with root package name */
    public boolean f12455J;
    public Boolean K;
    public boolean L;
    public boolean M;
    public float N;

    /* renamed from: O, reason: collision with root package name */
    public View f12456O;
    public C769440U0d P;
    public boolean Q;
    public boolean R;
    public boolean S;
    public final MutableStateFlow<Bitmap> T;
    public boolean U;
    public final Lazy V;
    public final Function1<Function0<Unit>, Unit> W;

    /* renamed from: X, reason: collision with root package name */
    public final C0U0R f12457X;

    /* renamed from: Y, reason: collision with root package name */
    public boolean f12458Y;
    public final String Z;
    public final C680150QfK b;
    public final C680150QfK c;
    public final C680150QfK d;
    public final C680150QfK e;
    public final C680150QfK f;
    public final C680160QfL g;
    public final C680150QfK h;
    public final C680150QfK i;
    public final C680150QfK j;
    public NewChooseVideoCoverView k;
    public View l;

    /* renamed from: m, reason: collision with root package name */
    public View f12459m;
    public CoverRecommendIndexView n;
    public RecommendCoverContainerView o;
    public ConstraintLayout p;
    public ConstraintLayout q;
    public ConstraintLayout r;
    public ImageView s;

    /* renamed from: t, reason: collision with root package name */
    public ImageView f12460t;
    public ImageView u;
    public ImageView v;
    public LinearLayout w;
    public FrameLayout x;
    public FrameLayout y;
    public DmtStatusView z;

    public final ICoverEditData LLJJJIL() {
        return (ICoverEditData) this.b.getValue(this, H0[0]);
    }

    public final C0S1E LLJJL() {
        return (C0S1E) this.c.getValue(this, H0[1]);
    }

    public final NewCoverMob LLJLIL() {
        return (NewCoverMob) this.i.getValue(this, H0[7]);
    }

    public final C765800TuB LLJLLIL() {
        return (C765800TuB) this.h.getValue(this, H0[6]);
    }

    public final NCChooseEditActivityParams LLJLLL() {
        return (NCChooseEditActivityParams) this.j.getValue(this, H0[8]);
    }

    public final PreviewApiComponent LLJZIJLIL() {
        return (PreviewApiComponent) this.f.getValue(this, H0[4]);
    }

    public final InterfaceC765860TuH LLL() {
        return (InterfaceC765860TuH) this.d.getValue(this, H0[2]);
    }

    public final void LLLIIL() {
        Activity activity = getActivity();
        if (activity == null) {
            return;
        }
        CreativePermissionManager.LIZIZ(activity, 2, new ALambdaS849S0100000_18(this, 64), new ALambdaS489S0200000_16(activity, this, 188));
    }

    public final CreationData LLLJL() {
        InfiniCoverEditData infiniCoverEditData;
        ICoverEditData iCoverEditDataLLJJJIL = LLJJJIL();
        if (!(iCoverEditDataLLJJJIL instanceof InfiniCoverEditData) || (infiniCoverEditData = (InfiniCoverEditData) iCoverEditDataLLJJJIL) == null) {
            return null;
        }
        return infiniCoverEditData.getCreationData();
    }

    @Override // com.bytedance.scene.Scene
    public final void onDestroyView() {
        if (LLLJIL()) {
            EventBus.getDefault().unregister(this);
        }
        AutoCutManager autoCutManager = AutoCutManager.LIZ;
        AutoCutManager.LJFF.setEmpty();
        super.onDestroyView();
    }

    public final void LLLIZZ() {
        View view;
        View view2 = this.l;
        if (view2 != null) {
            view2.setVisibility(0);
        }
        ConstraintLayout constraintLayout = this.p;
        if (constraintLayout != null) {
            constraintLayout.setVisibility(8);
        }
        ConstraintLayout constraintLayout2 = this.q;
        if (constraintLayout2 != null) {
            constraintLayout2.setVisibility(8);
        }
        if (this.R && (view = this.f12459m) != null) {
            view.setVisibility(0);
        }
        DmtStatusView dmtStatusView = this.z;
        if (dmtStatusView != null) {
            dmtStatusView.setVisibility(8);
        }
        this.f12455J = false;
    }

    public final boolean LLLJIL() {
        if (C0TRM.LJI() && ComplianceServiceProvider.businessService().isPersonalRecommendOn() && CoverToolsExperienceRecommendOpt.INSTANCE.enable() && RecommendCoverExperiment2.getValue() == 2 && LLJJJIL().getShowRecommendCover()) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.scene.Scene
    public final void onDestroy() {
        NewChooseVideoCoverView newChooseVideoCoverView = this.k;
        Intrinsics.checkNotNull(newChooseVideoCoverView);
        if (newChooseVideoCoverView.getAdapter() instanceof AbstractC721320SBb) {
            NewChooseVideoCoverView newChooseVideoCoverView2 = this.k;
            Intrinsics.checkNotNull(newChooseVideoCoverView2);
            AbstractC721320SBb abstractC721320SBb = (AbstractC721320SBb) newChooseVideoCoverView2.getAdapter();
            if (abstractC721320SBb != null) {
                abstractC721320SBb.release();
            }
        }
        super.onDestroy();
    }

    public final void LLJJJ() {
        this.M = true;
        RecommendCoverBean recommendCoverBeanQueryRecommendResult2 = IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).recommendFrameService().queryRecommendResult2(LLJJJIL().getEditContextModel().getCreationId());
        if (recommendCoverBeanQueryRecommendResult2 != null) {
            C0S1H c0s1h = this.D;
            if (c0s1h != null && c0s1h.getDuration() != 0) {
                List<RecommendCoverElementBean> coverList = recommendCoverBeanQueryRecommendResult2.getCoverList();
                if (coverList != null && (true ^ coverList.isEmpty())) {
                    LLLLIILL(coverList);
                    return;
                } else {
                    LLLLIILL(null);
                    return;
                }
            }
            LLLLIILL(null);
            return;
        }
        LLLLIILL(null);
    }

    public final void LLLILZ() {
        C0S1H c0s1h = this.D;
        if (c0s1h == null) {
            return;
        }
        Intrinsics.checkNotNull(c0s1h);
        VESize vESizeLJII = c0s1h.LJII();
        if (vESizeLJII.width != 0 && vESizeLJII.height != 0) {
            this.W.invoke(new ALambdaS849S0100000_18(this, 65));
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("shit happens, video resolution is ");
        sb.append(vESizeLJII.width);
        sb.append('x');
        sb.append(vESizeLJII.height);
        C765610Tts.LIZ("PickFrameScene", StringBuilderCache.release(sb));
    }

    public final void LLLILZLLLI() {
        int height;
        View view = this.l;
        if (view != null) {
            view.setVisibility(4);
        }
        if (this.R) {
            ConstraintLayout constraintLayout = this.q;
            if (constraintLayout != null) {
                View view2 = this.f12456O;
                if (view2 != null) {
                    height = view2.getHeight();
                } else {
                    height = 0;
                }
                ViewExKt.updateLayout(constraintLayout, -100, height);
            }
            ConstraintLayout constraintLayout2 = this.q;
            if (constraintLayout2 != null) {
                constraintLayout2.setVisibility(0);
            }
            ConstraintLayout constraintLayout3 = this.p;
            if (constraintLayout3 != null) {
                constraintLayout3.setVisibility(8);
            }
            View view3 = this.f12459m;
            if (view3 != null) {
                view3.setVisibility(4);
            }
        } else {
            ConstraintLayout constraintLayout4 = this.q;
            if (constraintLayout4 != null) {
                constraintLayout4.setVisibility(8);
            }
            ConstraintLayout constraintLayout5 = this.p;
            if (constraintLayout5 != null) {
                constraintLayout5.setVisibility(0);
            }
        }
        DmtStatusView dmtStatusView = this.z;
        if (dmtStatusView != null) {
            dmtStatusView.setVisibility(8);
        }
        this.f12455J = true;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(PickFrameScene.class, "editModel", "getEditModel()Lcom/ss/android/ugc/aweme/shortvideo/newcover/ICoverEditData;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(PickFrameScene.class, "editPresenter", "getEditPresenter()Ldmt/av/video/VEVideoPublishEditPresenter;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(PickFrameScene.class, "videoPlayerController", "getVideoPlayerController()Lcom/ss/android/ugc/aweme/shortvideo/vechoosecover/IChooseCoverVideoPlayerController;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(PickFrameScene.class, "owner", "getOwner()Lcom/ss/android/ugc/aweme/shortvideo/edit/newcover/BaseNewCoverActivity;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(PickFrameScene.class, "previewApiComponent", "getPreviewApiComponent()Lcom/ss/android/ugc/aweme/shortvideo/edit/newcover/preview/PreviewApiComponent;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(PickFrameScene.class, "featureTabApiComponent", "getFeatureTabApiComponent()Lcom/ss/android/ugc/aweme/shortvideo/edit/newcover/feature/FeatureTabApiComponent;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(PickFrameScene.class, "newCoverEditContext", "getNewCoverEditContext()Lcom/ss/android/ugc/aweme/shortvideo/edit/newcover/NewCoverEditContext;", 0);
        Reflection.property1(propertyReference1Impl7);
        PropertyReference1Impl propertyReference1Impl8 = new PropertyReference1Impl(PickFrameScene.class, "mobHelper", "getMobHelper()Lcom/ss/android/ugc/aweme/shortvideo/edit/newcover/utils/NewCoverMob;", 0);
        Reflection.property1(propertyReference1Impl8);
        PropertyReference1Impl propertyReference1Impl9 = new PropertyReference1Impl(PickFrameScene.class, "params", "getParams()Lcom/ss/android/ugc/aweme/shortvideo/newcover/NCChooseEditActivityParams;", 0);
        Reflection.property1(propertyReference1Impl9);
        PropertyReference1Impl propertyReference1Impl10 = new PropertyReference1Impl(PickFrameScene.class, "naviApiComponent", "getNaviApiComponent()Lcom/ss/android/ugc/aweme/shortvideo/edit/newcover/navi/NaviApiComponent;", 0);
        Reflection.property1(propertyReference1Impl10);
        PropertyReference1Impl propertyReference1Impl11 = new PropertyReference1Impl(PickFrameScene.class, "config", "getConfig()Lcom/ss/android/ugc/aweme/shortvideo/edit/newcover/Config;", 0);
        Reflection.property1(propertyReference1Impl11);
        H0 = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7, propertyReference1Impl8, propertyReference1Impl9, propertyReference1Impl10, propertyReference1Impl11};
    }

    public final void LLLIILIL() {
        if (EnableComposerMigrationAllAlbum.INSTANCE.enable()) {
            Creation creation = CreationDslKt.creation(AFLambdaS413S0000000_53.get$arr$(332));
            Activity activity = getActivity();
            if (activity != null) {
                IComposerService iComposerServiceComposerService = IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).composerService();
                AlbumComposer album = creation.getAlbum();
                Intrinsics.checkNotNull(album);
                iComposerServiceComposerService.startAlbum(activity, album, creation.getInfiniEditor(), creation.getPublish(), creation.getBizData(), creation.getDataConfig(), creation.getFeatureConfig(), creation.getFlowConfig(), creation.getCallback());
                return;
            }
            return;
        }
        C681840Qi3 c681840Qi3 = new C681840Qi3(15);
        c681840Qi3.LJIILJJIL(AlbumImageRatio.INSTANCE.getRatioValue(), null);
        c681840Qi3.LJ(3);
        c681840Qi3.LJJIIJ(AlbumSelectState.ONLY_SINGLE_PHOTO);
        c681840Qi3.LJIJ("upload_entrance");
        c681840Qi3.LJFF(0, 1);
        Bundle bundleLIZLLL = c681840Qi3.LIZLLL();
        bundleLIZLLL.putBoolean("key_photo_select_show_gif", false);
        bundleLIZLLL.putBoolean("key_choose_cover_distinguish_direction", true);
        bundleLIZLLL.putInt("key_choose_cover_landscape_min_w", 800);
        bundleLIZLLL.putInt("key_choose_cover_landscape_min_h", 448);
        bundleLIZLLL.putInt("key_choose_cover_portrait_min_w", 640);
        bundleLIZLLL.putInt("key_choose_cover_portrait_min_h", 854);
        Activity activity2 = getActivity();
        if (activity2 == null) {
            return;
        }
        C2268221DjV.LIZ().LJJLIIIIJ().startChooseMediaActivityForResult(activity2, bundleLIZLLL, 1);
    }

    public final void jN0() {
        CoverClipParams coverClipParams;
        this.I = true;
        LLLIZZ();
        Boolean boolValueOf = null;
        if (LLLJIL() && !this.M && IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).recommendFrameService().queryRecommendTaskState(LLJJJIL().getEditContextModel().getCreationId())) {
            LLJJJ();
        }
        LLJZIJLIL().rA(LLJJJIL().videoWidth(LLJLLL().getPackIndex()), LLJJJIL().videoHeight(LLJLLL().getPackIndex()));
        float duration = this.G / LLJJL().LJIJJ.getDuration();
        NleCoverEditDraftModel nleCoverEditDraftModel = this.F;
        if (nleCoverEditDraftModel != null && (coverClipParams = nleCoverEditDraftModel.getCoverClipParams()) != null) {
            boolValueOf = Boolean.valueOf(coverClipParams.getPreviewCoverFromAlbum());
        }
        if (!C759160TjT.LIZLLL(boolValueOf) && Math.abs(duration - this.N) <= 0.01f) {
            LLJLLIL().LJ = false;
        } else {
            LLJLLIL().LJ = true;
            LLJLLIL().LIZIZ = true;
            LLJLLIL().LIZLLL = false;
        }
        AutoCutManager autoCutManager = AutoCutManager.LIZ;
        AutoCutManager.LJII.setEmpty();
        Lazy lazy = CoverAutoCutFrameExp.LIZ;
        if (((Number) lazy.getValue()).intValue() == 1) {
            AutoCutManager.LIZ(autoCutManager, false, 3);
        }
        if (((Number) lazy.getValue()).intValue() == 2) {
            EventBusWrapper.post(new C769420U0b(false));
            AutoCutManager.LIZLLL = false;
        }
        LLLIIIIL(this, true, 0.0f, false, null, false, false, 62);
    }

    /* JADX WARN: Removed duplicated region for block: B:139:0x01f3  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0132  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LLLFF() {
        /*
            Method dump skipped, instructions count: 513
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.edit.newcover.pick.PickFrameScene.LLLFF():boolean");
    }

    @Override // X.C0U0M
    public final void LJII(float f) {
        this.L = true;
        this.K = Boolean.FALSE;
        this.I = true;
        HandlerC285110Azi handlerC285110Azi = this.C;
        if (handlerC285110Azi != null) {
            QmiHandler.removeCallbacksAndMessages2(handlerC285110Azi, null);
        }
        LLL().LJII();
    }

    public final void LLLII(float f) {
        if (this.Q) {
            return;
        }
        LLLILZJ(this, f, true, false, false, false, false, 60);
        NewChooseVideoCoverView newChooseVideoCoverView = this.k;
        if (newChooseVideoCoverView != null) {
            newChooseVideoCoverView.LJ(f, 0);
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.shortvideo.edit.newcover.pick.PickFrameScene$onViewCreated$8", f = "PickFrameScene.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.shortvideo.edit.newcover.pick.PickFrameScene$onViewCreated$8, reason: invalid class name */
    public static final class AnonymousClass8 extends SuspendLambda implements Function2<Bitmap, Continuation<? super Unit>, Object> {
        public /* synthetic */ Object L$0;
        public int label;

        public AnonymousClass8(Continuation<? super AnonymousClass8> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass8 anonymousClass8 = PickFrameScene.this.new AnonymousClass8(continuation);
            anonymousClass8.L$0 = obj;
            return anonymousClass8;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Bitmap bitmap, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(bitmap, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                Bitmap bitmap = (Bitmap) this.L$0;
                if (bitmap != null) {
                    PickFrameScene pickFrameScene = PickFrameScene.this;
                    pickFrameScene.LLJZIJLIL().MX(bitmap);
                    NewChooseVideoCoverView newChooseVideoCoverView = pickFrameScene.k;
                    if (newChooseVideoCoverView != null) {
                        newChooseVideoCoverView.setVideoCoverFrameView(bitmap);
                    }
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    public final Bitmap LLJJIJIIJIL(String str) {
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(str);
        if (bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile == null) {
            return null;
        }
        Matrix matrix = new Matrix();
        matrix.postRotate(FileMetaInfoQueryManager.LJ(35, str));
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile, 0, 0, bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile.getWidth(), bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile.getHeight(), matrix, true);
    }

    @Subscribe
    public final void onEvent(RecommendCoverTaskFinishEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (Intrinsics.areEqual(event.getCreateId(), LLJJJIL().getEditContextModel().getCreationId()) && !this.f12455J && getActivity() != null) {
            ThreadExtensionKt.LIZLLL(0L, new ALambdaS849S0100000_18(this, 56));
        }
    }

    public final void LLLL(Uri uri) {
        C769440U0d c769440U0d;
        NextLiveData<Pair<String, Bitmap>> nextLiveData;
        String strConvertUriToPath = BdFileUtils.convertUriToPath(getActivity(), uri);
        if (StringUtils.isEmpty(strConvertUriToPath)) {
            return;
        }
        Intrinsics.checkNotNull(strConvertUriToPath);
        File fileLIZ = C1898770zOy.LIZ(strConvertUriToPath, false);
        if (fileLIZ.exists() && uri != null) {
            String path = fileLIZ.getPath();
            Intrinsics.checkNotNullExpressionValue(path, "getPath(...)");
            Bitmap bitmapLLJJIJIIJIL = LLJJIJIIJIL(path);
            if (bitmapLLJJIJIIJIL != null && (c769440U0d = this.P) != null && (nextLiveData = c769440U0d.a) != null) {
                nextLiveData.setValue(new Pair<>("AI_cover", bitmapLLJJIJIIJIL));
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v34, types: [X.0U0R] */
    public PickFrameScene(ObjectContainer objectContainer) {
        super(objectContainer);
        Intrinsics.checkNotNullParameter(objectContainer, "objectContainer");
        this.b = C680170QfM.LIZ(this.a, ICoverEditData.class);
        this.c = C680170QfM.LIZ(this.a, C0S1E.class);
        this.d = C680170QfM.LIZ(this.a, InterfaceC765860TuH.class);
        this.e = C680170QfM.LIZ(this.a, AbstractActivityC765790TuA.class);
        this.f = C680170QfM.LIZ(this.a, PreviewApiComponent.class);
        this.g = C680170QfM.LIZIZ(this.a, C0U0X.class);
        this.h = C680170QfM.LIZ(this.a, C765800TuB.class);
        this.i = C680170QfM.LIZ(this.a, NewCoverMob.class);
        this.j = C680170QfM.LIZ(this.a, NCChooseEditActivityParams.class);
        C680170QfM.LIZIZ(this.a, InterfaceC765680Ttz.class);
        this.G = -1;
        this.N = -1.0f;
        this.T = StateFlowKt.MutableStateFlow(null);
        Intrinsics.checkNotNullExpressionValue(C765500Tth.LIZIZ().getString(R.string.__res_0x7f11718d), "getString(...)");
        this.U = true;
        this.V = LazyKt__LazyJVMKt.lazy(AFLambdaS316S0000000_18.get$arr$(406));
        this.W = AFLambdaS383S0000000_25.get$arr$(532);
        this.f12457X = new VECommonCallback() { // from class: X.0U0R
            @Override // com.ss.android.vesdk.VECommonCallback
            public final /* synthetic */ void onCallBackForTrack(int i, int i2, float f, long j) {
                VECommonCallback.CC.$default$onCallBackForTrack(this, i, i2, f, j);
            }

            @Override // com.ss.android.vesdk.VECommonCallback
            public final void onCallback(int i, int i2, float f, String str) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("VECommonCallback type=");
                sb.append(Integer.toHexString(i));
                sb.append(",ext=");
                sb.append(i2);
                sb.append(",msg=");
                sb.append(str);
                C765610Tts.LIZ("PickFrameScene", StringBuilderCache.release(sb));
                if (i != 4101) {
                    return;
                }
                if (((Boolean) FixAnrJoinThreadDeadLock.LIZ.getValue()).booleanValue()) {
                    ExecutorService executorService = (ExecutorService) this.LIZ.V.getValue();
                    final PickFrameScene pickFrameScene = this.LIZ;
                    executorService.submit(new Runnable() { // from class: X.0U0V
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            pickFrameScene.LLLILZ();
                        }
                    });
                    return;
                }
                this.LIZ.LLLILZ();
            }
        };
        C680170QfM.LIZ(this.a, AbstractC765770Tu8.class);
        this.Z = "new_video_cover_choose_view_controller_page";
    }

    @Override // X.C0U0M
    public final void LJ(float f) {
        C769470U0g c769470U0g;
        this.K = Boolean.FALSE;
        LLJJIJIL(f, VEEditor.SEEK_MODE.EDITOR_SEEK_FLAG_OnGoing, "", false, false);
        C0S1H c0s1h = this.D;
        Intrinsics.checkNotNull(c0s1h);
        VESize vESizeLJII = c0s1h.LJII();
        if (vESizeLJII.width != 0 && vESizeLJII.height != 0) {
            LLLIIIIL(this, false, f, false, "move", false, false, 52);
            RecommendCoverContainerView recommendCoverContainerView = this.o;
            if (recommendCoverContainerView != null) {
                int childCount = recommendCoverContainerView.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(recommendCoverContainerView, i);
                    if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt instanceof C769470U0g) && (c769470U0g = (C769470U0g) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt) != null) {
                        c769470U0g.setMShowStroke(false);
                    }
                }
            }
            if (RecommendCoverExperiment2.INSTANCE.isOpen() && this.S) {
                TextView textView = this.A;
                if (textView != null) {
                    textView.setText(getResources().getString(R.string.__res_0x7f11718f));
                }
            } else {
                TextView textView2 = this.A;
                if (textView2 != null) {
                    textView2.setText(getResources().getString(R.string.__res_0x7f11718d));
                }
            }
            if (!this.f12458Y) {
                this.f12458Y = true;
                AVPerformanceMonitor aVPerformanceMonitor = AVPerformanceMonitor.a;
                AVPerformanceMonitor.LJIILIIL(this.Z, "scroll", null, null, 12);
                return;
            }
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("shit happens, video resolution is ");
        sb.append(vESizeLJII.width);
        sb.append('x');
        sb.append(vESizeLJII.height);
        C765610Tts.LIZ("PickFrameScene", StringBuilderCache.release(sb));
    }

    public final void LLLLIILL(List<RecommendCoverElementBean> coverList) {
        int duration;
        if (getActivity() == null) {
            return;
        }
        C0S1H c0s1h = this.D;
        int duration2 = 0;
        if (c0s1h != null) {
            duration = c0s1h.getDuration();
        } else {
            duration = 0;
        }
        if (RecommendCoverExperiment2.INSTANCE.isOpen() && coverList != null && !coverList.isEmpty() && duration > 0) {
            if (RecommendCoverExperiment2.getValue() == 2) {
                TextView textView = this.A;
                if (textView != null) {
                    textView.setText(getResources().getString(R.string.__res_0x7f11718f));
                }
                this.S = true;
                LLLLIILLL(true, false);
                RecommendCoverContainerView recommendCoverContainerView = this.o;
                if (recommendCoverContainerView != null) {
                    recommendCoverContainerView.LIZIZ(coverList, new ALambdaS849S0100000_18(this, 66), new ALambdaS207S0101000_18(duration, this, 1));
                }
                CoverRecommendIndexView coverRecommendIndexView = this.n;
                if (coverRecommendIndexView != null) {
                    C0S1H c0s1h2 = this.D;
                    if (c0s1h2 != null) {
                        duration2 = c0s1h2.getDuration();
                    }
                    ALambdaS849S0100000_18 aLambdaS849S0100000_18 = new ALambdaS849S0100000_18(this, 67);
                    Intrinsics.checkNotNullParameter(coverList, "coverList");
                    if (!coverList.isEmpty() && duration2 != 0) {
                        C759160TjT.LJ(coverRecommendIndexView);
                        coverRecommendIndexView.e = aLambdaS849S0100000_18;
                        ((ArrayList) coverRecommendIndexView.c).clear();
                        for (RecommendCoverElementBean recommendCoverElementBean : coverList) {
                            if (recommendCoverElementBean.getTimeStampMs() >= 0 && recommendCoverElementBean.getTimeStampMs() <= duration2) {
                                ((ArrayList) coverRecommendIndexView.c).add(Float.valueOf(recommendCoverElementBean.getTimeStampMs() / duration2));
                            }
                        }
                        if (((ArrayList) coverRecommendIndexView.c).isEmpty()) {
                            C759160TjT.LIZ(coverRecommendIndexView);
                        }
                    } else {
                        C759160TjT.LIZ(coverRecommendIndexView);
                    }
                }
                LLJLIL().LJJII(coverList.size(), "", "");
                return;
            }
            return;
        }
        if (((Boolean) CoverTitleModificationExperiment.LIZ.getValue()).booleanValue()) {
            TextView textView2 = this.A;
            if (textView2 != null) {
                textView2.setText(getResources().getString(R.string.__res_0x7f117190));
            }
        } else {
            TextView textView3 = this.A;
            if (textView3 != null) {
                textView3.setText(getResources().getString(R.string.__res_0x7f11718d));
            }
        }
        LLLLIILLL(false, false);
    }

    @Override // X.C0U0M
    public final void LJJLI(float f, boolean z) {
        this.K = Boolean.TRUE;
        LLJLLIL().LIZLLL = false;
        C765800TuB c765800TuBLLJLLIL = LLJLLIL();
        c765800TuBLLJLLIL.getClass();
        c765800TuBLLJLLIL.LJFF = "pic_adjust";
        LLJLLIL().LJII = -1;
        LLLILZJ(this, f, false, z, true, false, false, 48);
        LLJLIL().LJIIL();
        if (this.f12458Y) {
            this.f12458Y = false;
            AVPerformanceMonitor aVPerformanceMonitor = AVPerformanceMonitor.a;
            AVPerformanceMonitor.LJIIZILJ(this.Z, "touch_up", "monitor-fps", AFLambdaS371S0000000_16.get$arr$(215));
        }
        AutoCutManager.LIZJ = false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:48:0x00ae, code lost:
    
        if (r6 != false) goto L44;
     */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:62:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LLLLIILLL(boolean r8, boolean r9) {
        /*
            r7 = this;
            com.ss.android.ugc.aweme.shortvideo.infini.CreationData r0 = r7.LLLJL()
            r3 = 0
            if (r0 == 0) goto Le5
            com.ss.android.ugc.aweme.shortvideo.infini.InfiniProjectData r0 = r0.getEditorData()
            if (r0 == 0) goto Le5
            java.util.List r1 = r0.getPackData()
            if (r1 == 0) goto Le5
            com.ss.android.ugc.aweme.shortvideo.newcover.NCChooseEditActivityParams r0 = r7.LLJLLL()
            int r0 = r0.getPackIndex()
            java.lang.Object r0 = kotlin.collections.CollectionsKt.getOrNull(r1, r0)
            com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData r0 = (com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData) r0
            if (r0 == 0) goto Le5
            boolean r0 = com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackDataReviewerExtKt.LJJJLL(r0)
        L27:
            r2 = 1
            r6 = r0 ^ 1
            if (r8 == 0) goto Ld4
            if (r6 == 0) goto L35
            android.view.View r0 = r7.f12459m
            if (r0 == 0) goto L35
            X.C1373670lk2.LJI(r0)
        L35:
            if (r9 != 0) goto L3e
            com.ss.android.ugc.aweme.shortvideo.edit.newcover.pick.view.CoverRecommendIndexView r0 = r7.n
            if (r0 == 0) goto L3e
            X.C1373670lk2.LJI(r0)
        L3e:
            if (r6 == 0) goto Le2
            r0 = 1
        L41:
            r7.R = r0
            com.ss.android.ugc.aweme.shortvideo.edit.newcover.preview.PreviewApiComponent r1 = r7.LLJZIJLIL()
            if (r8 == 0) goto Ld1
            if (r6 == 0) goto Ld1
            r0 = 1
        L4c:
            r1.gN(r0)
            android.widget.TextView r4 = r7.A
            r5 = 20
            if (r4 == 0) goto L6f
            if (r8 == 0) goto Lc7
            if (r6 == 0) goto Lc7
            r0 = 16
            float r1 = (float) r0
            android.content.res.Resources r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem()
            android.util.DisplayMetrics r0 = r0.getDisplayMetrics()
        L64:
            float r0 = android.util.TypedValue.applyDimension(r2, r1, r0)
            int r0 = kotlin.math.MathKt__MathJVMKt.roundToInt(r0)
            com.ss.android.ugc.aweme.utils.ViewExKt.LIZJ(r0, r4)
        L6f:
            com.ss.android.ugc.aweme.shortvideo.edit.newcover.pick.view.NewChooseVideoCoverView r4 = r7.k
            if (r4 == 0) goto L8d
            if (r8 == 0) goto Lbd
            if (r6 == 0) goto Lbd
            r0 = 12
            float r1 = (float) r0
            android.content.res.Resources r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem()
            android.util.DisplayMetrics r0 = r0.getDisplayMetrics()
        L82:
            float r0 = android.util.TypedValue.applyDimension(r2, r1, r0)
            int r0 = kotlin.math.MathKt__MathJVMKt.roundToInt(r0)
            com.ss.android.ugc.aweme.utils.ViewExKt.LIZJ(r0, r4)
        L8d:
            if (r8 == 0) goto Lb1
            if (r9 == 0) goto Lae
            if (r6 == 0) goto Lb1
            r0 = 14
            float r1 = (float) r0
            android.content.res.Resources r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem()
            android.util.DisplayMetrics r0 = r0.getDisplayMetrics()
        L9e:
            float r0 = android.util.TypedValue.applyDimension(r2, r1, r0)
            int r3 = kotlin.math.MathKt__MathJVMKt.roundToInt(r0)
        La6:
            com.ss.android.ugc.aweme.shortvideo.edit.newcover.pick.view.NewChooseVideoCoverView r0 = r7.k
            if (r0 == 0) goto Lad
            com.ss.android.ugc.aweme.utils.ViewExKt.LIZ(r3, r0)
        Lad:
            return
        Lae:
            if (r6 == 0) goto Lb1
            goto La6
        Lb1:
            r0 = 24
            float r1 = (float) r0
            android.content.res.Resources r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem()
            android.util.DisplayMetrics r0 = r0.getDisplayMetrics()
            goto L9e
        Lbd:
            float r1 = (float) r5
            android.content.res.Resources r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem()
            android.util.DisplayMetrics r0 = r0.getDisplayMetrics()
            goto L82
        Lc7:
            float r1 = (float) r5
            android.content.res.Resources r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem()
            android.util.DisplayMetrics r0 = r0.getDisplayMetrics()
            goto L64
        Ld1:
            r0 = 0
            goto L4c
        Ld4:
            android.view.View r0 = r7.f12459m
            if (r0 == 0) goto Ldb
            X.C759160TjT.LIZ(r0)
        Ldb:
            com.ss.android.ugc.aweme.shortvideo.edit.newcover.pick.view.CoverRecommendIndexView r0 = r7.n
            if (r0 == 0) goto Le2
            X.C759160TjT.LIZ(r0)
        Le2:
            r0 = 0
            goto L41
        Le5:
            r0 = 0
            goto L27
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.edit.newcover.pick.PickFrameScene.LLLLIILLL(boolean, boolean):void");
    }

    @Override // com.bytedance.scene.Scene
    public final void onViewCreated(View view, Bundle bundle) {
        ConstraintLayout constraintLayout;
        NextLiveData<Pair<String, Bitmap>> nextLiveData;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        this.f12456O = view;
        this.A = (TextView) requireViewById(R.id.tcp);
        this.w = (LinearLayout) requireViewById(R.id.ych);
        this.x = (FrameLayout) findViewById(R.id.z_v);
        this.y = (FrameLayout) findViewById(R.id.z_5_res_0x7f0aab67);
        this.r = (ConstraintLayout) requireViewById(R.id.djw);
        this.s = (ImageView) requireViewById(R.id.ahm);
        this.f12460t = (ImageView) requireViewById(R.id.ahn);
        this.u = (ImageView) requireViewById(R.id.agf);
        this.v = (ImageView) requireViewById(R.id.agg);
        this.k = (NewChooseVideoCoverView) requireViewById(R.id.dkh);
        this.l = requireViewById(R.id.vqf);
        this.o = (RecommendCoverContainerView) requireViewById(R.id.pcg);
        this.f12459m = requireViewById(R.id.dmy);
        this.n = (CoverRecommendIndexView) requireViewById(R.id.vls);
        this.p = (ConstraintLayout) requireViewById(R.id.djk);
        this.q = (ConstraintLayout) requireViewById(R.id.djm);
        this.z = (DmtStatusView) requireViewById(R.id.tco);
        this.B = (Button) requireViewById(R.id.tcn);
        if (LLLJIL()) {
            TextView textView = this.A;
            if (textView != null) {
                textView.setText(getResources().getString(R.string.__res_0x7f11718f));
            }
            LLLLIILLL(true, true);
        }
        FrameLayout frameLayout = this.x;
        if (frameLayout != null) {
            frameLayout.setVisibility(8);
        }
        FrameLayout frameLayout2 = this.y;
        if (frameLayout2 != null) {
            frameLayout2.setVisibility(8);
        }
        FrameLayout frameLayout3 = this.x;
        if (frameLayout3 != null) {
            C1373670lk2.LJ(frameLayout3, 300, new ALambdaS849S0100000_18(this, 57));
        }
        FrameLayout frameLayout4 = this.y;
        if (frameLayout4 != null) {
            C1373670lk2.LJ(frameLayout4, 300, new ALambdaS849S0100000_18(this, 58));
        }
        ConstraintLayout constraintLayout2 = this.r;
        if (constraintLayout2 != null) {
            C1373670lk2.LJ(constraintLayout2, 300, new ALambdaS849S0100000_18(this, 59));
        }
        ImageView imageView = this.u;
        if (imageView != null) {
            C1373670lk2.LJ(imageView, 300, new ALambdaS849S0100000_18(this, 60));
        }
        ImageView imageView2 = this.v;
        if (imageView2 != null) {
            C1373670lk2.LJ(imageView2, 300, new ALambdaS849S0100000_18(this, 61));
        }
        ImageView imageView3 = this.s;
        if (imageView3 != null) {
            C1373670lk2.LJ(imageView3, 300, new ALambdaS849S0100000_18(this, 62));
        }
        ImageView imageView4 = this.f12460t;
        if (imageView4 != null) {
            C1373670lk2.LJ(imageView4, 300, new ALambdaS849S0100000_18(this, 63));
        }
        LinearLayout linearLayout = this.w;
        if (linearLayout != null) {
            linearLayout.setVisibility(8);
        }
        Flow flowOnEach = FlowKt.onEach(this.T, new AnonymousClass8(null));
        Activity activity = getActivity();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
        CoroutinesUitlsKt.LIZIZ(flowOnEach, LifecycleOwnerKt.getLifecycleScope((ComponentActivity) activity));
        if (getActivity() != null && (getActivity() instanceof FragmentActivity)) {
            Activity activity2 = getActivity();
            Intrinsics.checkNotNull(activity2, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            FragmentActivity activity3 = (FragmentActivity) activity2;
            Intrinsics.checkNotNullParameter(activity3, "activity");
            C769440U0d c769440U0d = (C769440U0d) ViewModelProviders.of(activity3).get(C769440U0d.class);
            this.P = c769440U0d;
            if (c769440U0d != null && (nextLiveData = c769440U0d.a) != null) {
                Activity activity4 = getActivity();
                Intrinsics.checkNotNull(activity4, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
                nextLiveData.observe((ComponentActivity) activity4, new C1028980cm5(new ALambdaS902S0100000_18(this, 126)));
            }
        }
        DmtStatusView dmtStatusView = this.z;
        if (dmtStatusView != null) {
            dmtStatusView.setVisibility(0);
        }
        DmtStatusView dmtStatusView2 = this.z;
        if (dmtStatusView2 != null) {
            DmtStatusView.Builder builder = new DmtStatusView.Builder(onGetSceneContext());
            builder.useDefaultLoadingView();
            dmtStatusView2.setBuilder(builder);
        }
        DmtStatusView dmtStatusView3 = this.z;
        if (dmtStatusView3 != null) {
            dmtStatusView3.showLoading();
        }
        View view2 = this.l;
        if (view2 != null) {
            view2.setVisibility(4);
        }
        ConstraintLayout constraintLayout3 = this.p;
        if (constraintLayout3 != null) {
            constraintLayout3.setVisibility(8);
        }
        ConstraintLayout constraintLayout4 = this.q;
        if (constraintLayout4 != null) {
            constraintLayout4.setVisibility(8);
        }
        LLJZIJLIL().Bv0().observe(this, new C1028980cm5(new ALambdaS902S0100000_18(this, 125)));
        Button button = this.B;
        if (button != null) {
            button.setVisibility(8);
        }
        if (VideoCoverEditUsePixelTemplateAB.LIZ() && (constraintLayout = this.r) != null) {
            constraintLayout.setBackground(UGFileUtilsKt.getContext().getDrawable(R.drawable.__res_0x7f080f21));
        }
        AutoCutManager autoCutManager = AutoCutManager.LIZ;
        AutoCutManager.LJIIJ = new WeakReference<>(this);
        long toPickFrameStartTime = LLJJJIL().getEditReportModel().getToPickFrameStartTime();
        if (toPickFrameStartTime > 0) {
            CreativeMonitorExperiment.LJII("video_cover_choose_page_load", new ALambdaS16S0000100_9(toPickFrameStartTime, 5));
            LLJJJIL().getEditReportModel().setToPickFrameStartTime(0L);
        }
    }

    @Override // com.bytedance.scene.Scene
    public final View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d0130, container, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    public final void LLJJIJIL(final float f, VEEditor.SEEK_MODE seek_mode, final String str, final boolean z, final boolean z2) {
        int duration = (int) (LLJJL().LJIJJ.getDuration() * f);
        C765800TuB c765800TuBLLJLLIL = LLJLLIL();
        String strValueOf = String.valueOf(duration);
        c765800TuBLLJLLIL.getClass();
        Intrinsics.checkNotNullParameter(strValueOf, "<set-?>");
        c765800TuBLLJLLIL.LJI = strValueOf;
        LLJJL().LJIJJ.LLIZLLLIL(duration, seek_mode, new InterfaceC730860Sev() { // from class: X.0U0W
            @Override // X.InterfaceC730860Sev
            public final void LIZ(int i) {
                PickFrameScene.LLLIIIIL(this.LIZ, false, f, false, str, z, z2, 4);
            }
        });
        if (((Boolean) FixPickFrameLaggingExp.LIZ.getValue()).booleanValue() && Intrinsics.areEqual(str, "up") && !z) {
            LLLIIIIL(this, false, f, false, str, z, z2, 4);
        }
    }

    public static void LLLIIIIL(final PickFrameScene pickFrameScene, final boolean z, float f, boolean z2, String str, boolean z3, boolean z4, int i) {
        final Bitmap bitmapLJJIFFI;
        final boolean z5 = z3;
        final boolean z6 = z4;
        final float f2 = f;
        final String str2 = str;
        final boolean z7 = z2;
        if ((i & 2) != 0) {
            f2 = -1.0f;
        }
        if ((i & 4) != 0) {
            z7 = false;
        }
        if ((i & 8) != 0) {
            str2 = "";
        }
        if ((i & 16) != 0) {
            z5 = false;
        }
        if ((i & 32) != 0) {
            z6 = false;
        }
        C0S1H c0s1h = pickFrameScene.D;
        if (c0s1h != null) {
            c0s1h.LLIL();
        }
        System.currentTimeMillis();
        C0S1H c0s1h2 = pickFrameScene.D;
        if (c0s1h2 != null) {
            c0s1h2.getCurPosition();
        }
        C0S1H c0s1h3 = pickFrameScene.D;
        if (c0s1h3 != null) {
            bitmapLJJIFFI = c0s1h3.LJJIFFI(pickFrameScene.LLJZIJLIL().Ym0());
        } else {
            bitmapLJJIFFI = null;
        }
        System.currentTimeMillis();
        if (bitmapLJJIFFI != null) {
            ThreadUtils.LIZIZ(new Runnable() { // from class: X.0U0P
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    boolean z8;
                    boolean zIsCoverUsedAutoCut;
                    InfiniCoverEditData infiniCoverEditData;
                    CreationData creationData;
                    InfiniProjectData editorData;
                    C769480U0h videoCoverStrokeView;
                    NewChooseVideoCoverView newChooseVideoCoverView = this.a.k;
                    if (newChooseVideoCoverView != null && (videoCoverStrokeView = newChooseVideoCoverView.getVideoCoverStrokeView()) != null) {
                        final PickFrameScene pickFrameScene2 = this.a;
                        final Bitmap bitmap = bitmapLJJIFFI;
                        TimonTransmit.android_view_View_post(videoCoverStrokeView, new Runnable() { // from class: X.0U0U
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                NewChooseVideoCoverView newChooseVideoCoverView2 = pickFrameScene2.k;
                                if (newChooseVideoCoverView2 != null) {
                                    newChooseVideoCoverView2.setVideoCoverFrameView(bitmap);
                                }
                            }
                        });
                    }
                    if (f2 >= 0.0f && (!z7 || this.a.U)) {
                        if (((Number) CoverAutoCutFrameExp.LIZ.getValue()).intValue() == 1) {
                            z8 = true;
                        } else {
                            z8 = false;
                        }
                        ICoverEditData iCoverEditDataLLJJJIL = this.a.LLJJJIL();
                        if ((iCoverEditDataLLJJJIL instanceof InfiniCoverEditData) && (infiniCoverEditData = (InfiniCoverEditData) iCoverEditDataLLJJJIL) != null && (creationData = infiniCoverEditData.getCreationData()) != null && (editorData = creationData.getEditorData()) != null) {
                            zIsCoverUsedAutoCut = editorData.isCoverUsedAutoCut();
                        } else {
                            zIsCoverUsedAutoCut = false;
                        }
                        PickFrameScene pickFrameScene3 = this.a;
                        if ((pickFrameScene3.U && Intrinsics.areEqual(pickFrameScene3.LLJLLL().getEnterFrom(), "edit_page") && !zIsCoverUsedAutoCut) || Intrinsics.areEqual(str2, "move")) {
                            z8 = false;
                        }
                        if (z6 && z5) {
                            z8 = true;
                        }
                        AutoCutManager autoCutManager = AutoCutManager.LIZ;
                        AutoCutManager.LIZ.LJII(bitmapLJJIFFI, f2, z8, this.a.U, z5, true, "", null);
                        this.a.U = false;
                    }
                    PickFrameScene pickFrameScene4 = this.a;
                    if (pickFrameScene4.I) {
                        if (z) {
                            pickFrameScene4.LLJZIJLIL().Tq(bitmapLJJIFFI);
                        } else {
                            pickFrameScene4.LLJZIJLIL().MX(bitmapLJJIFFI);
                        }
                    }
                }
            });
        }
    }

    public static void LLLILZJ(PickFrameScene pickFrameScene, float f, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, int i) {
        boolean z6;
        boolean z7 = z5;
        boolean z8 = z4;
        boolean z9 = z2;
        if ((i & 4) != 0) {
            z9 = true;
        }
        if ((i & 8) != 0) {
            z3 = false;
        }
        if ((i & 16) != 0) {
            z8 = false;
        }
        if ((i & 32) != 0) {
            z7 = false;
        }
        CreationData creationDataLLLJL = pickFrameScene.LLLJL();
        if ((creationDataLLLJL != null && C0TJ2.LJ(creationDataLLLJL) && z) || pickFrameScene.LLLFF()) {
            z6 = pickFrameScene.I;
        } else if (z && pickFrameScene.F != null && !pickFrameScene.I) {
            z6 = false;
        } else {
            z6 = true;
        }
        pickFrameScene.I = z6;
        if (Math.abs(f - pickFrameScene.N) > 0.01f) {
            pickFrameScene.LLJLLIL().LIZIZ = true;
            pickFrameScene.LLJLLIL().LJ = true;
        } else {
            pickFrameScene.LLJLLIL().LJ = false;
        }
        if (z) {
            pickFrameScene.LLL().LIZLLL(f);
            String strValueOf = String.valueOf(pickFrameScene.LLJJL().LJIJJ.getDuration() * f);
            C765800TuB c765800TuBLLJLLIL = pickFrameScene.LLJLLIL();
            c765800TuBLLJLLIL.getClass();
            Intrinsics.checkNotNullParameter(strValueOf, "<set-?>");
            c765800TuBLLJLLIL.LJI = strValueOf;
        } else {
            String str = "up";
            if (z9) {
                VEEditor.SEEK_MODE seek_mode = VEEditor.SEEK_MODE.EDITOR_SEEK_FLAG_LastSeek;
                if (!z3) {
                    str = "move";
                }
                pickFrameScene.LLJJIJIL(f, seek_mode, str, z8, z9);
            } else {
                VEEditor.SEEK_MODE seek_mode2 = VEEditor.SEEK_MODE.EDITOR_SEEK_FLAG_OnGoing;
                if (!z3) {
                    str = "move";
                }
                pickFrameScene.LLJJIJIL(f, seek_mode2, str, z8, z7);
            }
        }
        C0S1H c0s1h = pickFrameScene.D;
        Intrinsics.checkNotNull(c0s1h);
        pickFrameScene.G = c0s1h.getCurPosition();
        if (pickFrameScene.E != null) {
            HandlerC285110Azi handlerC285110Azi = pickFrameScene.C;
            Intrinsics.checkNotNull(handlerC285110Azi);
            QmiHandler.removeCallbacksAndMessages2(handlerC285110Azi, null);
        }
    }
}
