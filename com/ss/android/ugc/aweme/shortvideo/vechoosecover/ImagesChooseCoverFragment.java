package com.ss.android.ugc.aweme.shortvideo.vechoosecover;

import X.AbstractC2312831FYg;
import X.AbstractViewOnClickListenerC693200R0x;
import X.C0SD8;
import X.C0SDQ;
import X.C0SZY;
import X.C0T0S;
import X.C0T0X;
import X.C0T1S;
import X.C0TEN;
import X.C2268221DjV;
import X.C540660L2f;
import X.C545560LLb;
import X.C706770RhA;
import X.C718210Rzc;
import X.C728380Sav;
import X.C744020T0j;
import X.C744080T0p;
import X.GestureDetectorOnGestureListenerC2312791FYc;
import X.HandlerC285110Azi;
import X.InterfaceC1370605Hx;
import X.InterfaceC2312851FYi;
import X.InterfaceC679930Qey;
import X.InterfaceC718180RzZ;
import X.InterfaceC721330SBc;
import X.InterfaceC727720SZr;
import android.content.Context;
import android.graphics.Point;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.facebook.drawee.view.SimpleDraweeView;
import com.facebook.imagepipeline.core.ImagePipelineFactory;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.editSticker.model.CoverPublishModel;
import com.ss.android.ugc.aweme.editSticker.model.EffectTextModel;
import com.ss.android.ugc.aweme.editSticker.text.effect.EffectTextStickerInputLayout;
import com.ss.android.ugc.aweme.images.ImageEditBean;
import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.VideoPublishEditModelExtKt;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditContextModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniClipOriginalData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.PublishData;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.impl.CreationDataPublishData;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.impl.EditModelPublishData;
import com.ss.android.ugc.aweme.shortvideo.util.PublishMobHelper;
import com.ss.android.ugc.aweme.shortvideo.vechoosecover.ImagesChooseCoverFragment;
import com.ss.android.ugc.aweme.shortvideo.vechoosecover.ImagesChooseCoverFragment$generatorVideoCover$2$1;
import com.ss.android.ugc.aweme.shortvideo.vechoosecover.widget.images.ImageCoverSeekContainer;
import com.ss.android.ugc.aweme.utils.FileMetaInfoQueryManager;
import com.ss.android.ugc.aweme.utils.FileUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.gamora.editor.image.VEImagePublishEditPresenter;
import com.ss.android.ugc.tools.image.AVFrescoHelper;
import com.ss.android.ugc.tools.utils.UIUtils;
import io.reactivex.disposables.CompositeDisposable;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS310S0000000_13;
import kotlin.jvm.internal.ALambdaS45S0100100_17;
import kotlin.jvm.internal.ALambdaS490S0200000_17;
import kotlin.jvm.internal.ALambdaS5S0120000_9;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.ALambdaS954S0100000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.JobKt;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;
import t.TimonTransmit;

/* loaded from: classes10.dex */
public final class ImagesChooseCoverFragment extends Fragment implements InterfaceC718180RzZ, SceneInterface {

    /* renamed from: O, reason: collision with root package name */
    public static final /* synthetic */ int f12630O = 0;
    public int A;
    public boolean B;
    public float G;
    public float H;
    public float I;

    /* renamed from: J, reason: collision with root package name */
    public float f12631J;
    public VEImagePublishEditPresenter c;
    public C0T1S d;
    public HandlerC285110Azi e;
    public ImageCoverSeekContainer f;
    public DmtTextView g;
    public View h;
    public ViewGroup j;
    public FrameLayout k;
    public FrameLayout l;

    /* renamed from: m, reason: collision with root package name */
    public ViewGroup f12632m;
    public SimpleDraweeView n;
    public C728380Sav o;
    public InterfaceC679930Qey p;
    public EffectTextStickerInputLayout q;
    public int r;
    public boolean s;
    public PublishData u;
    public GestureDetectorOnGestureListenerC2312791FYc w;
    public List<C0SDQ> y;
    public int z;

    /* renamed from: t, reason: collision with root package name */
    public final CompositeDisposable f12633t = new CompositeDisposable();
    public final Lazy v = LazyKt__LazyJVMKt.lazy(AFLambdaS310S0000000_13.get$arr$(404));
    public final Mutex x = MutexKt.Mutex$default(false, 1, null);
    public float C = 1.0f;
    public boolean D = true;
    public float E = 1.0f;
    public float F = 1.0f;
    public final Lazy K = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(this, 413));
    public final Lazy L = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(this, 410));
    public final Lazy M = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(this, 411));
    public final Lazy N = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(this, 412));

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/shortvideo/vechoosecover/ImagesChooseCoverFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "ImagesChooseCoverFragment";
    }

    public final View AV() {
        return (View) this.M.getValue();
    }

    public final View BV() {
        return (View) this.N.getValue();
    }

    public final View EV() {
        return (View) this.K.getValue();
    }

    public final View vV() {
        return (View) this.L.getValue();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        JobKt.cancelChildren(((CoroutineScope) this.v.getValue()).getCoroutineContext(), new CancellationException("onDestroy"));
        finish();
    }

    public final void HV() {
        C744020T0j c744020T0jXV = xV();
        if (c744020T0jXV != null) {
            this.E = ((c744020T0jXV.getCenterX() * this.C) - this.G) / this.I;
            this.F = ((c744020T0jXV.getCenterY() * this.C) - this.H) / this.f12631J;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("updateEffectTextPosition unifyX=");
            sb.append(this.E);
            sb.append(" unifyY=");
            sb.append(this.F);
            StringBuilderCache.release(sb);
        }
    }

    public final C744020T0j xV() {
        GestureDetectorOnGestureListenerC2312791FYc gestureDetectorOnGestureListenerC2312791FYc = this.w;
        if (gestureDetectorOnGestureListenerC2312791FYc == null) {
            return null;
        }
        int childCount = gestureDetectorOnGestureListenerC2312791FYc.getChildCount();
        for (int i = 0; i < childCount; i++) {
            if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(gestureDetectorOnGestureListenerC2312791FYc, i) instanceof C744020T0j) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(gestureDetectorOnGestureListenerC2312791FYc, i);
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, "null cannot be cast to non-null type com.ss.android.ugc.aweme.editSticker.text.effect.EffectTextStickerView");
                return (C744020T0j) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt;
            }
        }
        return null;
    }

    public final void finish() {
        if (this.s) {
            return;
        }
        this.s = true;
        VEImagePublishEditPresenter vEImagePublishEditPresenter = this.c;
        if (vEImagePublishEditPresenter != null) {
            synchronized (vEImagePublishEditPresenter.LJFF()) {
                Iterator<Runnable> it = C0SZY.LIZLLL.iterator();
                Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                while (it.hasNext()) {
                    Runnable next = it.next();
                    if (next instanceof C0SD8) {
                        C0SD8 c0sd8 = (C0SD8) next;
                        if (!c0sd8.d) {
                            c0sd8.d = true;
                        }
                    }
                }
                Iterator<Runnable> it2 = C0SZY.LJ.iterator();
                Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
                while (it2.hasNext()) {
                    Runnable next2 = it2.next();
                    if (next2 instanceof C0SD8) {
                        C0SD8 c0sd82 = (C0SD8) next2;
                        if (!c0sd82.d) {
                            c0sd82.d = true;
                        }
                    }
                }
            }
        }
        this.f12633t.dispose();
    }

    public final void FV() {
        if (getContext() == null) {
            return;
        }
        int iLJIIIZ = C706770RhA.LJIIIZ(getContext());
        FrameLayout frameLayout = this.k;
        final Point editInputScreenCenterPoint = null;
        if (frameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mVideoSurfaceContainer");
            frameLayout = null;
        }
        int measuredHeight = frameLayout.getMeasuredHeight();
        this.C = 1.0f;
        FrameLayout frameLayout2 = this.l;
        if (frameLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mEffectTextPreviewContainer");
            frameLayout2 = null;
        }
        ViewGroup.LayoutParams layoutParams = frameLayout2.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        final FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
        if (this.B) {
            float f = this.z;
            float f2 = this.C;
            layoutParams2.width = (int) (f / f2);
            layoutParams2.height = (int) (measuredHeight / f2);
        } else {
            this.C = 1.0f;
            layoutParams2.width = iLJIIIZ;
            layoutParams2.height = (int) (((this.A * iLJIIIZ) / this.z) * 1.0f);
        }
        FrameLayout frameLayout3 = this.l;
        if (frameLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mEffectTextPreviewContainer");
            frameLayout3 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout3, layoutParams2);
        FrameLayout frameLayout4 = this.l;
        if (frameLayout4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mEffectTextPreviewContainer");
            frameLayout4 = null;
        }
        frameLayout4.setScaleX(this.C);
        FrameLayout frameLayout5 = this.l;
        if (frameLayout5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mEffectTextPreviewContainer");
            frameLayout5 = null;
        }
        frameLayout5.setScaleY(this.C);
        FrameLayout frameLayout6 = this.l;
        if (frameLayout6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mEffectTextPreviewContainer");
            frameLayout6 = null;
        }
        frameLayout6.setTag(new C0T0X(this.C, this.B, iLJIIIZ, true));
        FrameLayout frameLayout7 = this.l;
        if (frameLayout7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mEffectTextPreviewContainer");
            frameLayout7 = null;
        }
        TimonTransmit.android_view_View_postDelayed(frameLayout7, new Runnable() { // from class: X.0T1H
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C728380Sav c728380Sav = this.a.o;
                if (c728380Sav != null) {
                    Intrinsics.checkNotNull(c728380Sav);
                    ViewGroup.LayoutParams layoutParams3 = c728380Sav.getLayoutParams();
                    if (layoutParams3 != null) {
                        FrameLayout.LayoutParams layoutParams4 = layoutParams2;
                        layoutParams3.width = layoutParams4.width;
                        layoutParams3.height = layoutParams4.height;
                    }
                }
            }
        }, 100L);
        try {
            int iLJIIIZ2 = C706770RhA.LJIIIZ(getContext());
            FrameLayout frameLayout8 = this.k;
            if (frameLayout8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mVideoSurfaceContainer");
                frameLayout8 = null;
            }
            int measuredHeight2 = frameLayout8.getMeasuredHeight();
            if (this.B) {
                int i = (this.z * measuredHeight2) / this.A;
                int i2 = (i * 4) / 3;
                int i3 = (measuredHeight2 - i2) / 2;
                ViewGroup.LayoutParams layoutParams3 = EV().getLayoutParams();
                layoutParams3.width = i;
                layoutParams3.height = i3;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(EV(), layoutParams3);
                float f3 = (iLJIIIZ2 - i) / 2.0f;
                EV().setTranslationX(f3);
                ViewGroup.LayoutParams layoutParams4 = vV().getLayoutParams();
                layoutParams4.width = i;
                layoutParams4.height = i3;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(vV(), layoutParams4);
                vV().setTranslationX(f3);
                this.I = i;
                this.f12631J = i2;
                this.G = 0.0f;
                this.H = i3;
            } else {
                int i4 = (this.A * iLJIIIZ2) / this.z;
                int i5 = (i4 * 3) / 4;
                int i6 = (iLJIIIZ2 - i5) / 2;
                ViewGroup.LayoutParams layoutParams5 = AV().getLayoutParams();
                layoutParams5.width = i6;
                layoutParams5.height = i4;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(AV(), layoutParams5);
                float f4 = (measuredHeight2 - i4) / 2.0f;
                AV().setTranslationY(f4);
                ViewGroup.LayoutParams layoutParams6 = BV().getLayoutParams();
                layoutParams6.width = i6;
                layoutParams6.height = i4;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(BV(), layoutParams6);
                BV().setTranslationY(f4);
                this.I = i5;
                this.f12631J = i4;
                this.G = i6;
                this.H = 0.0f;
            }
            Result.m1866constructorimpl(0);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sho.vec1.ima31", "umasvie5j4", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        PublishData publishData = this.u;
        if (publishData == null) {
            Intrinsics.throwUninitializedPropertyAccessException("publishData");
            publishData = null;
        }
        if (wV(publishData).getEffectTextModel().getHasCoverText() && this.D) {
            this.D = false;
            HV();
        }
        final C744020T0j c744020T0jXV = xV();
        C0T0S c0t0sLJII = C2268221DjV.LIZ().LJIIZILJ().LJII();
        int iLJIIIZ3 = C706770RhA.LJIIIZ(getContext());
        if (c0t0sLJII != null) {
            c0t0sLJII.P = 0;
            c0t0sLJII.LJIIJ(new C0T0X(this.C, this.B, iLJIIIZ3, true));
            EffectTextStickerInputLayout effectTextStickerInputLayout = this.q;
            if (effectTextStickerInputLayout != null) {
                editInputScreenCenterPoint = effectTextStickerInputLayout.getEditInputScreenCenterPoint();
            }
            if (c744020T0jXV != null) {
                float f5 = (this.E * this.I) + this.G;
                float f6 = this.C;
                float f7 = ((this.F * this.f12631J) + this.H) / f6;
                c744020T0jXV.setCenterX(f5 / f6);
                c744020T0jXV.setCenterY(f7);
                c744020T0jXV.setVisibility(0);
                c744020T0jXV.setFontSize((int) (28 / this.C));
                TimonTransmit.android_view_View_post(c744020T0jXV, new Runnable() { // from class: X.0T19
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        c744020T0jXV.setAnimXY(editInputScreenCenterPoint);
                    }
                });
                StringBuilder sb = StringBuilderCache.get();
                sb.append("effectTextStickerView x=");
                sb.append(c744020T0jXV.getCenterX());
                sb.append(" y=");
                sb.append(c744020T0jXV.getCenterY());
                sb.append(" scale=");
                sb.append(this.C);
                StringBuilderCache.release(sb);
            }
        }
    }

    public static CoverPublishModel wV(PublishData publishData) {
        CoverPublishModel coverPublishModel = publishData.getPublishModel().getCoverPublishModel();
        if (coverPublishModel == null) {
            CoverPublishModel coverPublishModel2 = new CoverPublishModel(new EffectTextModel(false, null, null, null, null), -1.0f, 0.0f, 0.0f, null, false, 0.0f, -1, false, null, null, 0, -1.0f, -1.0f, false);
            publishData.getPublishModel().setCoverPublishModel(coverPublishModel2);
            return coverPublishModel2;
        }
        return coverPublishModel;
    }

    public static int zV(PublishData publishData) {
        if (publishData instanceof EditModelPublishData) {
            return ((EditModelPublishData) publishData).getEditModel().getImageAlbumData().getImageAlbumItems().size();
        }
        if (publishData instanceof CreationDataPublishData) {
            return ((CreationDataPublishData) publishData).getCreationData().getEditorData().getPackData().size();
        }
        throw new IllegalStateException();
    }

    @Override // X.InterfaceC718180RzZ
    public final void kw(Function1<? super Boolean, Unit> function) {
        boolean z;
        Intrinsics.checkNotNullParameter(function, "function");
        InterfaceC721330SBc interfaceC721330SBcLJJJLIIL = C2268221DjV.LIZ().LJJJLIIL();
        int i = this.r;
        PublishData publishData = this.u;
        if (publishData == null) {
            Intrinsics.throwUninitializedPropertyAccessException("publishData");
            publishData = null;
        }
        if (i != wV(publishData).getImageCurrentIndex()) {
            z = true;
        } else {
            z = false;
        }
        interfaceC721330SBcLJJJLIIL.LJI(new ALambdaS490S0200000_17(this, (ImagesChooseCoverFragment) function, (Function1<? super Boolean, Unit>) 87), z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.fragment.app.Fragment
    public final void onAttach(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        if (context instanceof C0T1S) {
            C0T1S c0t1s = (C0T1S) context;
            this.d = c0t1s;
            if (c0t1s == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mDependency");
                c0t1s = null;
            }
            this.u = c0t1s.LLLLIILLL();
            return;
        }
        "context must implement ArgumentsDependency".toString();
        throw new IllegalStateException("context must implement ArgumentsDependency");
    }

    public final String CV(int i) {
        C0SDQ c0sdq;
        String str;
        List<C0SDQ> list = this.y;
        if (list == null || (c0sdq = list.get(i)) == null || (str = c0sdq.LIZ) == null) {
            PublishData publishData = this.u;
            if (publishData == null) {
                Intrinsics.throwUninitializedPropertyAccessException("publishData");
                publishData = null;
            }
            if (publishData instanceof EditModelPublishData) {
                return ((EditModelPublishData) publishData).getEditModel().getImageAlbumData().getImageAlbumItems().get(i).getEditPath();
            }
            if (publishData instanceof CreationDataPublishData) {
                InfiniPackData infiniPackData = ((CreationDataPublishData) publishData).getCreationData().getEditorData().getPackData().get(i);
                String coverUrl = infiniPackData.getCoverUrl();
                if (coverUrl != null && coverUrl.length() > 0) {
                    return coverUrl;
                }
                return ((InfiniClipOriginalData) CollectionsKt___CollectionsKt.first((List) infiniPackData.getOriginDataList())).getDraftDirFilePath();
            }
            throw new IllegalStateException();
        }
        return str;
    }

    public final void GV(boolean z) {
        if (z) {
            if (this.B) {
                EV().setVisibility(0);
                vV().setVisibility(0);
                AV().setVisibility(4);
                BV().setVisibility(4);
                return;
            }
            EV().setVisibility(4);
            vV().setVisibility(4);
            AV().setVisibility(0);
            BV().setVisibility(0);
            return;
        }
        EV().setVisibility(4);
        vV().setVisibility(4);
        AV().setVisibility(4);
        BV().setVisibility(4);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        HandlerC285110Azi handlerC285110Azi = new HandlerC285110Azi(this);
        QmiHandler.setName2(handlerC285110Azi, "ImagesChooseCoverFragment_onActivityCreated_mSafeHandler");
        this.e = handlerC285110Azi;
        PublishData publishData = this.u;
        FrameLayout frameLayout = null;
        if (publishData == null) {
            Intrinsics.throwUninitializedPropertyAccessException("publishData");
            publishData = null;
        }
        if (publishData instanceof EditModelPublishData) {
            ((EditModelPublishData) publishData).getEditModel();
            this.c = new VEImagePublishEditPresenter(this, false, false, 14);
        } else if (publishData instanceof CreationDataPublishData) {
            ((CreationDataPublishData) publishData).getCreationData();
        } else {
            throw new IllegalStateException();
        }
        DmtTextView dmtTextView = this.g;
        if (dmtTextView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mSaveText");
            dmtTextView = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextView, new AbstractViewOnClickListenerC693200R0x() { // from class: com.ss.android.ugc.aweme.shortvideo.vechoosecover.ImagesChooseCoverFragment.onActivityCreated.1
            @Override // X.AbstractViewOnClickListenerC693200R0x
            public final void LIZ(View v) {
                boolean z;
                Intrinsics.checkNotNullParameter(v, "v");
                ImagesChooseCoverFragment.this.getClass();
                long jCurrentTimeMillis = System.currentTimeMillis();
                List<C0SDQ> list = ImagesChooseCoverFragment.this.y;
                if (list != null) {
                    Intrinsics.checkNotNull(list);
                    int size = list.size();
                    ImagesChooseCoverFragment imagesChooseCoverFragment = ImagesChooseCoverFragment.this;
                    if (size > imagesChooseCoverFragment.r) {
                        List<C0SDQ> list2 = imagesChooseCoverFragment.y;
                        Intrinsics.checkNotNull(list2);
                        int i = (int) list2.get(ImagesChooseCoverFragment.this.r).LIZIZ;
                        List<C0SDQ> list3 = ImagesChooseCoverFragment.this.y;
                        Intrinsics.checkNotNull(list3);
                        int i2 = (int) list3.get(ImagesChooseCoverFragment.this.r).LIZJ;
                        InterfaceC721330SBc interfaceC721330SBcLJJJLIIL = C2268221DjV.LIZ().LJJJLIIL();
                        PublishData publishData2 = ImagesChooseCoverFragment.this.u;
                        if (publishData2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("publishData");
                            publishData2 = null;
                        }
                        BaseShortVideoContext baseShortVideoContextLIZ = C718210Rzc.LIZ(publishData2);
                        ImagesChooseCoverFragment imagesChooseCoverFragment2 = ImagesChooseCoverFragment.this;
                        if (imagesChooseCoverFragment2.r != 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        interfaceC721330SBcLJJJLIIL.LJFF(baseShortVideoContextLIZ, i, i2, z, new ALambdaS45S0100100_17(imagesChooseCoverFragment2, jCurrentTimeMillis, 3));
                    }
                }
            }
        });
        View view = this.h;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mCancelText");
            view = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new AbstractViewOnClickListenerC693200R0x() { // from class: com.ss.android.ugc.aweme.shortvideo.vechoosecover.ImagesChooseCoverFragment.onActivityCreated.2
            @Override // X.AbstractViewOnClickListenerC693200R0x
            public final void LIZ(View v) {
                boolean z;
                Intrinsics.checkNotNullParameter(v, "v");
                ImagesChooseCoverFragment.this.getClass();
                InterfaceC721330SBc interfaceC721330SBcLJJJLIIL = C2268221DjV.LIZ().LJJJLIIL();
                ImagesChooseCoverFragment imagesChooseCoverFragment = ImagesChooseCoverFragment.this;
                int i = imagesChooseCoverFragment.r;
                PublishData publishData2 = imagesChooseCoverFragment.u;
                if (publishData2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("publishData");
                    publishData2 = null;
                }
                if (i != ImagesChooseCoverFragment.wV(publishData2).getImageCurrentIndex()) {
                    z = true;
                } else {
                    z = false;
                }
                interfaceC721330SBcLJJJLIIL.LJI(new ALambdaS901S0100000_17(ImagesChooseCoverFragment.this, 210), z);
            }
        });
        FrameLayout frameLayout2 = this.k;
        if (frameLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mVideoSurfaceContainer");
        } else {
            frameLayout = frameLayout2;
        }
        frameLayout.addView(EV());
        frameLayout.addView(vV());
        frameLayout.addView(AV());
        frameLayout.addView(BV());
        View view2 = getView();
        if (view2 != null) {
            TimonTransmit.android_view_View_post(view2, new Runnable() { // from class: X.0T1F
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C0SDQ c0sdq;
                    FragmentActivity activity = this.a.getActivity();
                    if (!this.a.isDetached() && activity != null && !activity.isFinishing()) {
                        ImagesChooseCoverFragment imagesChooseCoverFragment = this.a;
                        int i = imagesChooseCoverFragment.r;
                        List<C0SDQ> list = imagesChooseCoverFragment.y;
                        if (list != null) {
                            c0sdq = list.get(i);
                        } else {
                            c0sdq = null;
                        }
                        imagesChooseCoverFragment.uV(i, c0sdq);
                        ImagesChooseCoverFragment imagesChooseCoverFragment2 = this.a;
                        Context context = imagesChooseCoverFragment2.getContext();
                        Intrinsics.checkNotNull(context);
                        int iDip2Px = (int) UIUtils.dip2Px(context, 34.0f);
                        PublishData publishData2 = imagesChooseCoverFragment2.u;
                        if (publishData2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("publishData");
                            publishData2 = null;
                        }
                        if (publishData2 instanceof EditModelPublishData) {
                            VideoPublishEditModel editModel = ((EditModelPublishData) publishData2).getEditModel();
                            VEImagePublishEditPresenter vEImagePublishEditPresenter = imagesChooseCoverFragment2.c;
                            if (vEImagePublishEditPresenter != null) {
                                VEImagePublishEditPresenter.LIZLLL(vEImagePublishEditPresenter, editModel, imagesChooseCoverFragment2.z, iDip2Px, new ALambdaS901S0100000_17(imagesChooseCoverFragment2, 206), new ALambdaS901S0100000_17(imagesChooseCoverFragment2, 207), new ALambdaS901S0100000_17(imagesChooseCoverFragment2, 208), new ALambdaS901S0100000_17(imagesChooseCoverFragment2, 209), new ALambdaS954S0100000_17(imagesChooseCoverFragment2, 48));
                                return;
                            }
                            return;
                        }
                        if (publishData2 instanceof CreationDataPublishData) {
                            CreationData creationData = ((CreationDataPublishData) publishData2).getCreationData();
                            List<InfiniPackData> packData = creationData.getEditorData().getPackData();
                            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(packData, 10));
                            for (InfiniPackData infiniPackData : packData) {
                                String coverUrl = infiniPackData.getCoverUrl();
                                if (coverUrl == null || coverUrl.length() <= 0) {
                                    coverUrl = ((InfiniClipOriginalData) CollectionsKt___CollectionsKt.first((List) infiniPackData.getOriginDataList())).getDraftDirFilePath();
                                }
                                arrayList.add(coverUrl);
                            }
                            PublishData publishData3 = imagesChooseCoverFragment2.u;
                            if (publishData3 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("publishData");
                                publishData3 = null;
                            }
                            imagesChooseCoverFragment2.IV(ImagesChooseCoverFragment.wV(publishData3).getImageCurrentIndex(), false);
                            ImageCoverSeekContainer imageCoverSeekContainer = imagesChooseCoverFragment2.f;
                            if (imageCoverSeekContainer == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("mCoverSeekBar");
                                imageCoverSeekContainer = null;
                            }
                            imageCoverSeekContainer.setCoverThumbData(arrayList);
                            ImageCoverSeekContainer imageCoverSeekContainer2 = imagesChooseCoverFragment2.f;
                            if (imageCoverSeekContainer2 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("mCoverSeekBar");
                                imageCoverSeekContainer2 = null;
                            }
                            imageCoverSeekContainer2.setCurrentIndex(imagesChooseCoverFragment2.r);
                            BuildersKt__Builders_commonKt.launch$default((CoroutineScope) imagesChooseCoverFragment2.v.getValue(), null, null, new ImagesChooseCoverFragment$generatorVideoCover$2$1(imagesChooseCoverFragment2, creationData, null), 3, null);
                            return;
                        }
                        throw new IllegalStateException();
                    }
                }
            });
        }
    }

    public final void IV(int i, boolean z) {
        C0SDQ c0sdq;
        List<C0SDQ> list = this.y;
        PublishData publishData = null;
        if (list != null) {
            c0sdq = list.get(i);
        } else {
            c0sdq = null;
        }
        uV(i, c0sdq);
        this.r = i;
        FV();
        String strCV = CV(i);
        SimpleDraweeView simpleDraweeView = this.n;
        if (simpleDraweeView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mImagePreviewView");
            simpleDraweeView = null;
        }
        if (!Intrinsics.areEqual(strCV, simpleDraweeView.getTag())) {
            SimpleDraweeView simpleDraweeView2 = this.n;
            if (simpleDraweeView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mImagePreviewView");
                simpleDraweeView2 = null;
            }
            simpleDraweeView2.setTag(strCV);
            SimpleDraweeView simpleDraweeView3 = this.n;
            if (simpleDraweeView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mImagePreviewView");
                simpleDraweeView3 = null;
            }
            AVFrescoHelper.bindImage(simpleDraweeView3, Uri.fromFile(new File(strCV)).toString(), this.z, this.A);
        }
        if (z) {
            PublishData publishData2 = this.u;
            if (publishData2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("publishData");
            } else {
                publishData = publishData2;
            }
            if (publishData instanceof EditModelPublishData) {
                VideoPublishEditModel editModel = ((EditModelPublishData) publishData).getEditModel();
                editModel.setHasUserSelectCover(Boolean.TRUE);
                PublishMobHelper.LJ(editModel);
            } else {
                if (publishData instanceof CreationDataPublishData) {
                    PublishMobHelper.LJ(((CreationDataPublishData) publishData).getCreationData());
                    return;
                }
                throw new IllegalStateException();
            }
        }
    }

    public final C0SDQ JV(String str, Pair<Integer, Integer> pair) {
        if (pair == null) {
            try {
                int[] iArrLIZLLL = C540660L2f.LIZLLL(str);
                pair = TuplesKt.to(Integer.valueOf(iArrLIZLLL[0]), Integer.valueOf(iArrLIZLLL[1]));
            } catch (NullPointerException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.vec1.ima31", "wraasimsynres", "java/lang/NullPointerException", ProfileManager.VERSION);
                C545560LLb c545560LLb = C545560LLb.LIZJ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("DEBUG_EXCEPTION, path: ");
                sb.append(str);
                sb.append(", exists: ");
                sb.append(FileUtils.LIZ(str));
                sb.append(", creationId: ");
                PublishData publishData = this.u;
                PublishData publishData2 = null;
                if (publishData == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("publishData");
                    publishData = null;
                }
                sb.append(publishData.getCreationId());
                sb.append(", fromDraft: ");
                PublishData publishData3 = this.u;
                if (publishData3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("publishData");
                    publishData3 = null;
                }
                sb.append(publishData3.getFromData().isFromDraft());
                c545560LLb.LJ(StringBuilderCache.release(sb));
                PublishData publishData4 = this.u;
                if (publishData4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("publishData");
                    publishData4 = null;
                }
                boolean zLIZ = FileUtils.LIZ(str);
                PublishData publishData5 = this.u;
                if (publishData5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("publishData");
                } else {
                    publishData2 = publishData5;
                }
                CreativeMonitorExperiment.LJII("choose_cover_path_error", new ALambdaS5S0120000_9(publishData4, zLIZ, publishData2.getFromData().isFromDraft(), 1));
                return new C0SDQ(str, 0.0f, 0.0f, 0.0f, 0.0f, 62);
            }
        }
        return new C0SDQ(str, pair.getFirst().intValue(), pair.getSecond().intValue(), 0.0f, 0.0f, 56);
    }

    public final void uV(int i, C0SDQ c0sdq) {
        int i2;
        int i3;
        if (getContext() == null) {
            return;
        }
        FrameLayout frameLayout = this.k;
        PublishData publishData = null;
        if (frameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mVideoSurfaceContainer");
            frameLayout = null;
        }
        int measuredHeight = frameLayout.getMeasuredHeight();
        int iLJIIIZ = C706770RhA.LJIIIZ(getContext());
        boolean z = false;
        if (c0sdq == null) {
            String strCV = CV(i);
            int[] iArrLIZLLL = C540660L2f.LIZLLL(strCV);
            if (iArrLIZLLL == null || iArrLIZLLL[0] == 0 || iArrLIZLLL[1] == 0) {
                iArrLIZLLL = new int[2];
                PublishData publishData2 = this.u;
                if (publishData2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("publishData");
                } else {
                    publishData = publishData2;
                }
                if (publishData instanceof EditModelPublishData) {
                    ImageEditBean imageEditBean = ((EditModelPublishData) publishData).getEditModel().getImageAlbumData().getImageAlbumItems().get(i);
                    iArrLIZLLL[0] = imageEditBean.getWidth();
                    iArrLIZLLL[1] = imageEditBean.getHeight();
                } else if (publishData instanceof CreationDataPublishData) {
                    InfiniClipOriginalData infiniClipOriginalData = (InfiniClipOriginalData) CollectionsKt___CollectionsKt.first((List) ((CreationDataPublishData) publishData).getCreationData().getEditorData().getPackData().get(i).getOriginDataList());
                    iArrLIZLLL[0] = infiniClipOriginalData.getOriginWidth();
                    iArrLIZLLL[1] = infiniClipOriginalData.getOriginHeight();
                } else {
                    throw new IllegalStateException();
                }
            }
            int iLJ = FileMetaInfoQueryManager.LJ(1, strCV);
            if (iLJ == 0 || (iLJ != 90 && (iLJ == 180 || iLJ != 270))) {
                i2 = iArrLIZLLL[0];
                i3 = iArrLIZLLL[1];
            } else {
                i2 = iArrLIZLLL[1];
                i3 = iArrLIZLLL[0];
            }
        } else {
            i2 = (int) c0sdq.LIZIZ;
            i3 = (int) c0sdq.LIZJ;
        }
        float f = i2;
        float f2 = i3;
        if (f < f2) {
            z = true;
        }
        this.B = z;
        if (!z) {
            this.z = iLJIIIZ;
            this.A = (int) (((iLJIIIZ * i3) * 1.0f) / f);
        } else {
            this.z = (int) (((i2 * measuredHeight) * 1.0f) / f2);
            this.A = measuredHeight;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        String strLJJIL;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        ImagePipelineFactory.getInstance().getImagePipeline().clearMemoryCaches();
        View viewRequireViewById = ViewCompat.requireViewById(view, R.id.djx);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById, "requireViewById(...)");
        this.f = (ImageCoverSeekContainer) viewRequireViewById;
        View viewRequireViewById2 = ViewCompat.requireViewById(view, R.id._1xg_res_0x7f0ab573);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById2, "requireViewById(...)");
        this.g = (DmtTextView) viewRequireViewById2;
        View viewRequireViewById3 = ViewCompat.requireViewById(view, R.id._1xf_res_0x7f0ab572);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById3, "requireViewById(...)");
        this.h = viewRequireViewById3;
        View viewRequireViewById4 = ViewCompat.requireViewById(view, R.id._4jh_res_0x7f0ac628);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById4, "requireViewById(...)");
        this.k = (FrameLayout) viewRequireViewById4;
        View viewRequireViewById5 = ViewCompat.requireViewById(view, R.id.hte);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById5, "requireViewById(...)");
        this.j = (ViewGroup) viewRequireViewById5;
        View viewRequireViewById6 = ViewCompat.requireViewById(view, R.id.vqf);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById6, "requireViewById(...)");
        this.f12632m = (ViewGroup) viewRequireViewById6;
        View viewRequireViewById7 = ViewCompat.requireViewById(view, R.id.uim);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById7, "requireViewById(...)");
        this.n = (SimpleDraweeView) viewRequireViewById7;
        View viewRequireViewById8 = ViewCompat.requireViewById(view, R.id.iwr);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById8, "requireViewById(...)");
        this.l = (FrameLayout) viewRequireViewById8;
        ImageCoverSeekContainer imageCoverSeekContainer = this.f;
        FrameLayout frameLayout = null;
        if (imageCoverSeekContainer == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mCoverSeekBar");
            imageCoverSeekContainer = null;
        }
        imageCoverSeekContainer.setOnCoverItemClickListener(new InterfaceC1370605Hx() { // from class: X.0T1O
            @Override // X.InterfaceC1370605Hx
            public final void LIZ(SimpleDraweeView view2, int i) {
                Intrinsics.checkNotNullParameter(view2, "view");
                this.LIZ.IV(i, true);
            }
        });
        InterfaceC721330SBc interfaceC721330SBcLJJJLIIL = C2268221DjV.LIZ().LJJJLIIL();
        FragmentActivity activity = getActivity();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
        AppCompatActivity appCompatActivity = (AppCompatActivity) activity;
        String string = "video_post_page";
        if (getArguments() != null) {
            Bundle arguments = getArguments();
            Intrinsics.checkNotNull(arguments);
            string = arguments.getString("enter_from", "video_post_page");
        }
        View viewRequireViewById9 = ViewCompat.requireViewById(view, R.id.iwq);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById9, "requireViewById(...)");
        FrameLayout frameLayout2 = (FrameLayout) viewRequireViewById9;
        View viewRequireViewById10 = ViewCompat.requireViewById(view, R.id.iwp);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById10, "requireViewById(...)");
        FrameLayout frameLayout3 = (FrameLayout) viewRequireViewById10;
        FrameLayout frameLayout4 = this.l;
        if (frameLayout4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mEffectTextPreviewContainer");
            frameLayout4 = null;
        }
        Intrinsics.checkNotNull(string);
        C744080T0p c744080T0p = new C744080T0p(frameLayout2, frameLayout3, frameLayout4, string);
        PublishData publishData = this.u;
        if (publishData == null) {
            Intrinsics.throwUninitializedPropertyAccessException("publishData");
            publishData = null;
        }
        c744080T0p.LJII = wV(publishData).getEffectTextModel();
        PublishData publishData2 = this.u;
        if (publishData2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("publishData");
            publishData2 = null;
        }
        c744080T0p.LJIIIIZZ = publishData2.getMobData().getEditReportModel();
        PublishData publishData3 = this.u;
        if (publishData3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("publishData");
            publishData3 = null;
        }
        EditContextModel editContextModel = C718210Rzc.LIZ(publishData3).getEditContextModel();
        Intrinsics.checkNotNullExpressionValue(editContextModel, "getEditContextModel(...)");
        c744080T0p.LJIIIZ = editContextModel;
        PublishData publishData4 = this.u;
        if (publishData4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("publishData");
            publishData4 = null;
        }
        c744080T0p.LJIIJ = C0TEN.LJIIIZ(publishData4).getUploadPath();
        PublishData publishData5 = this.u;
        if (publishData5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("publishData");
            publishData5 = null;
        }
        if (publishData5 instanceof EditModelPublishData) {
            strLJJIL = VideoPublishEditModelExtKt.LJIL(((EditModelPublishData) publishData5).getEditModel());
        } else if (publishData5 instanceof CreationDataPublishData) {
            strLJJIL = CreationReviewerExtKt.LJJIL(((CreationDataPublishData) publishData5).getCreationData());
        } else {
            throw new IllegalStateException();
        }
        Intrinsics.checkNotNullParameter(strLJJIL, "<set-?>");
        c744080T0p.LJIILL = strLJJIL;
        PublishData publishData6 = this.u;
        if (publishData6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("publishData");
            publishData6 = null;
        }
        c744080T0p.LJIILLIIL = Integer.valueOf(publishData6.getMobData().isMultiContent());
        int i = 0;
        c744080T0p.LJIILIIL = false;
        c744080T0p.LJIILJJIL = false;
        c744080T0p.LJI = new ALambdaS901S0100000_17(this, 205);
        interfaceC721330SBcLJJJLIIL.LIZLLL(appCompatActivity, c744080T0p);
        FrameLayout frameLayout5 = this.l;
        if (frameLayout5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mEffectTextPreviewContainer");
            frameLayout5 = null;
        }
        int childCount = frameLayout5.getChildCount();
        int i2 = 0;
        while (true) {
            if (i2 >= childCount) {
                break;
            }
            FrameLayout frameLayout6 = this.l;
            if (frameLayout6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mEffectTextPreviewContainer");
                frameLayout6 = null;
            }
            if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(frameLayout6, i2) instanceof GestureDetectorOnGestureListenerC2312791FYc) {
                FrameLayout frameLayout7 = this.l;
                if (frameLayout7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mEffectTextPreviewContainer");
                } else {
                    frameLayout = frameLayout7;
                }
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(frameLayout, i2);
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, "null cannot be cast to non-null type com.bytedance.createx.editor.gesture.GestureLayout");
                this.w = (GestureDetectorOnGestureListenerC2312791FYc) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt;
            } else {
                i2++;
            }
        }
        GestureDetectorOnGestureListenerC2312791FYc gestureDetectorOnGestureListenerC2312791FYc = this.w;
        if (gestureDetectorOnGestureListenerC2312791FYc != null) {
            int childCount2 = gestureDetectorOnGestureListenerC2312791FYc.getChildCount();
            while (true) {
                if (i >= childCount2) {
                    break;
                }
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(gestureDetectorOnGestureListenerC2312791FYc, i);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2 instanceof C728380Sav) {
                    this.o = (C728380Sav) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2;
                    break;
                }
                i++;
            }
            final InterfaceC2312851FYi onGestureListener = gestureDetectorOnGestureListenerC2312791FYc.getOnGestureListener();
            Intrinsics.checkNotNullExpressionValue(onGestureListener, "getOnGestureListener(...)");
            gestureDetectorOnGestureListenerC2312791FYc.setOnGestureListener(new AbstractC2312831FYg(onGestureListener) { // from class: X.0T1K
                @Override // X.AbstractC2312831FYg, X.InterfaceC2312851FYi
                public final boolean onUp(MotionEvent event) {
                    Intrinsics.checkNotNullParameter(event, "event");
                    this.GV(false);
                    return super.onUp(event);
                }

                @Override // X.AbstractC2312831FYg, X.InterfaceC2312851FYi
                public final boolean onMove(C1FYK detector) {
                    Intrinsics.checkNotNullParameter(detector, "detector");
                    boolean zOnMove = super.onMove(detector);
                    if (zOnMove) {
                        this.GV(true);
                        this.HV();
                    }
                    return zOnMove;
                }
            });
        }
        C0T0S c0t0sLJII = C2268221DjV.LIZ().LJIIZILJ().LJII();
        if (c0t0sLJII != null) {
            c0t0sLJII.P = 4;
            c0t0sLJII.n = new InterfaceC727720SZr() { // from class: X.0T1I
                @Override // X.InterfaceC727720SZr
                public final void LIZ(C744010T0i view2, FrameLayout previewLayout) {
                    Intrinsics.checkNotNullParameter(view2, "view");
                    Intrinsics.checkNotNullParameter(previewLayout, "previewLayout");
                }

                @Override // X.InterfaceC727720SZr
                public final void LIZIZ(C744010T0i view2, C727320SYd event) {
                    Intrinsics.checkNotNullParameter(view2, "view");
                    Intrinsics.checkNotNullParameter(event, "event");
                }

                @Override // X.InterfaceC727720SZr
                public final void LIZLLL(C744010T0i view2) {
                    Intrinsics.checkNotNullParameter(view2, "view");
                }

                @Override // X.InterfaceC727720SZr
                public final void LIZJ(C744020T0j view2) {
                    Intrinsics.checkNotNullParameter(view2, "view");
                    final ImagesChooseCoverFragment imagesChooseCoverFragment = this.LIZ;
                    TimonTransmit.android_view_View_post(view2, new Runnable() { // from class: X.0T1P
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            imagesChooseCoverFragment.HV();
                        }
                    });
                }
            };
        }
        this.q = (EffectTextStickerInputLayout) ViewCompat.requireViewById(view, R.id.iyr);
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d0293, viewGroup, false);
    }
}
