package com.ss.android.ugc.closefriends.camera.ui.imcamera;

import X.C015Z;
import X.C0XNL;
import X.C1373670lk2;
import X.C1389660m9p;
import X.C1771020w4v;
import X.C1771140w57;
import X.C1771160w59;
import X.C1771170w5A;
import X.C1771280w5L;
import X.C1771290w5M;
import X.C1771420w5Z;
import X.C1771530w5k;
import X.C1771850w6G;
import X.C1771910w6M;
import X.C1772470w7G;
import X.C1772870w7u;
import X.C1773040w8B;
import X.C1775560wCF;
import X.C1795780wir;
import X.C512700Jwv;
import X.C706770RhA;
import X.C730180Sdp;
import X.C730230Sdu;
import X.C959230axa;
import X.C959240axb;
import X.C967803jd;
import X.InterfaceC1771070w50;
import X.InterfaceC1771430w5a;
import X.InterfaceC1804520wwx;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.RectF;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import android.view.animation.RotateAnimation;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.app.ComponentActivity;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.nle.editor_jni.NLEEditor;
import com.bytedance.ies.nle.editor_jni.NLEEditorListener;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.closefriends.api.model.IMomentUser;
import com.ss.android.ugc.aweme.closefriends.publish.location.IMLocationConstraintLayout;
import com.ss.android.ugc.aweme.closefriends.runtime.ab.MomentCameraRemoteSettings;
import com.ss.android.ugc.aweme.closefriends.runtime.ab.abtest.ABIMMapDestroyFixSetting;
import com.ss.android.ugc.aweme.closefriends.runtime.ab.abtest.ABIMRandomBtnFixSetting;
import com.ss.android.ugc.aweme.closefriends.runtime.publish.MomentPublishManager;
import com.ss.android.ugc.aweme.closefriends.runtime.textsticker.MomentTextStickerMaterialFactory;
import com.ss.android.ugc.aweme.closefriends.runtime.widget.PinchImageView;
import com.ss.android.ugc.aweme.closefriends.runtime.widget.RoundedFrameLayout;
import com.ss.android.ugc.aweme.services.camera.ExchangeLocationModel;
import com.ss.android.ugc.aweme.services.camera.IMomentCameraImCallback;
import com.ss.android.ugc.aweme.services.camera.MomentCameraRatio;
import com.ss.android.ugc.aweme.services.camera.MomentShootContext;
import com.ss.android.ugc.aweme.services.camera.MomentShootInfo;
import com.ss.android.ugc.aweme.services.camera.PublishMediaType;
import com.ss.android.ugc.aweme.services.social.closefriends.MomentPageStage;
import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import com.ss.android.ugc.closefriends.camera.publish.MomentPublishViewModel;
import com.ss.android.ugc.closefriends.camera.ui.PublishBottomActionLayout;
import com.ss.android.ugc.closefriends.camera.ui.imcamera.ImPublishView;
import com.ss.android.ugc.closefriends.camera.utils.CloseUtils;
import com.ss.android.ugc.closefriends.camera.viewmodel.MomentCameraStageViewModel;
import com.ss.android.ugc.closefriends.editor.MomentEdit;
import com.ss.android.ugc.closefriends.editor.brush.BrushEditViewModel;
import com.ss.android.ugc.tools.view.widget.DoubleColorBallAnimationView;
import com.ss.ugc.android.editor.preview.gesture.GestureScene;
import defpackage.v2;
import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.Triple;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS333S0000000_35;
import kotlin.jvm.internal.AFLambdaS393S0000000_35;
import kotlin.jvm.internal.ALambdaS103S0110000_35;
import kotlin.jvm.internal.ALambdaS211S1100000_35;
import kotlin.jvm.internal.ALambdaS258S0300000_35;
import kotlin.jvm.internal.ALambdaS508S0200000_35;
import kotlin.jvm.internal.ALambdaS560S0200000_35;
import kotlin.jvm.internal.ALambdaS866S0100000_35;
import kotlin.jvm.internal.ALambdaS919S0100000_35;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;
import t.TimonTransmit;

/* loaded from: classes30.dex */
public final class ImPublishView extends FrameLayout implements LifecycleOwner, SurfaceHolder.Callback, InterfaceC1771070w50 {
    public static final /* synthetic */ int V = 0;
    public final Integer A;
    public String B;
    public BrushEditViewModel C;
    public MomentCameraStageViewModel D;
    public MomentPublishViewModel E;
    public C1771280w5L F;
    public Fragment G;
    public boolean H;
    public boolean I;

    /* renamed from: J, reason: collision with root package name */
    public C1389660m9p f13783J;
    public final Lazy K;
    public Integer L;
    public Integer M;
    public AlphaAnimation N;

    /* renamed from: O, reason: collision with root package name */
    public RotateAnimation f13784O;
    public C1771530w5k P;
    public int Q;
    public int R;
    public final Lazy S;
    public boolean T;
    public final boolean U;
    public AsyncContext _async_context;
    public final IMomentCameraImCallback a;
    public int b;
    public Map<Integer, View> c;
    public final Lazy d;
    public final Lazy e;
    public final Lazy f;
    public final Lazy g;
    public final Lazy h;
    public final Lazy i;
    public C730180Sdp j;
    public InterfaceC1771430w5a k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f13785m;
    public final Lazy n;
    public final Lazy o;
    public final Lazy p;
    public final Lazy q;
    public final Lazy r;
    public ViewGroup s;

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f13786t;
    public final Lazy u;
    public IMLocationConstraintLayout v;
    public SimpleDraweeView w;
    public TextView x;
    public ViewGroup y;
    public final PublishBottomActionLayout z;

    @Override // X.InterfaceC1770920w4l
    public View getRootContainerView() {
        return this;
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
        Intrinsics.checkNotNullParameter(surfaceHolder, "surfaceHolder");
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        Intrinsics.checkNotNullParameter(surfaceHolder, "surfaceHolder");
    }

    public final IMomentCameraImCallback getCallback() {
        return this.a;
    }

    public final int getFromMode() {
        return this.b;
    }

    public final MomentPublishViewModel getViewModel() {
        return this.E;
    }

    public View getBottomActionView() {
        return this.z.LIZ;
    }

    private final FrameLayout getBottomContainer() {
        return (FrameLayout) this.r.getValue();
    }

    private final ImageView getIvAlbumLoading() {
        return (ImageView) this.d.getValue();
    }

    private final ImageView getIvPermissionView() {
        return (ImageView) this.o.getValue();
    }

    private final ViewStub getLocationContainerViewStub() {
        return (ViewStub) this.u.getValue();
    }

    private final ViewStub getMapContainerViewStub() {
        return (ViewStub) this.f13786t.getValue();
    }

    private final SimpleDraweeView getPhotoEditHintAnimationView() {
        return (SimpleDraweeView) this.h.getValue();
    }

    private final View getPhotoEditHintView() {
        return (View) this.g.getValue();
    }

    private final TextView getTvPermissionView() {
        return (TextView) this.p.getValue();
    }

    private final TextView getTvTipsPrefix() {
        return (TextView) this.l.getValue();
    }

    public final RandomAnimViewModel getBitmapDataViewModel() {
        return (RandomAnimViewModel) this.S.getValue();
    }

    public final boolean getEnablePassiveSendLocation() {
        return ((Boolean) this.K.getValue()).booleanValue();
    }

    public final View getIvPermissionContainer() {
        return (View) this.n.getValue();
    }

    public final PinchImageView getIvPhotoEditPreview() {
        return (PinchImageView) this.f.getValue();
    }

    public final SimpleDraweeView getIvPublishPreview() {
        return (SimpleDraweeView) this.e.getValue();
    }

    public final SurfaceView getIvPublishPreviewSurface() {
        return (SurfaceView) this.i.getValue();
    }

    public final ViewGroup getPublishTitleContainer() {
        return (ViewGroup) this.f13785m.getValue();
    }

    public final DoubleColorBallAnimationView getVideoCompileLoadView() {
        return (DoubleColorBallAnimationView) this.q.getValue();
    }

    public final void LJIILJJIL() {
        getIvAlbumLoading().clearAnimation();
        getIvAlbumLoading().setVisibility(8);
    }

    public final void LJJI() {
        String publishTitle$default;
        LJIJ();
        TextView tvTipsPrefix = getTvTipsPrefix();
        IMomentCameraImCallback iMomentCameraImCallback = this.a;
        if (iMomentCameraImCallback == null || (publishTitle$default = IMomentCameraImCallback.DefaultImpls.getPublishTitle$default(iMomentCameraImCallback, this.I, false, 2, null)) == null) {
            publishTitle$default = "";
        }
        tvTipsPrefix.setText(publishTitle$default);
    }

    @Override // androidx.lifecycle.LifecycleOwner
    public Lifecycle getLifecycle() {
        Lifecycle lifecycle;
        Fragment fragment = this.G;
        if (fragment == null || (lifecycle = fragment.getLifecycle()) == null) {
            Context context = getContext();
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            Lifecycle lifecycle2 = ((ComponentActivity) context).getLifecycle();
            Intrinsics.checkNotNullExpressionValue(lifecycle2, "<get-lifecycle>(...)");
            return lifecycle2;
        }
        return lifecycle;
    }

    public final void LJIIL() {
        int bottomViewBlockedHeight;
        Integer num;
        IMomentCameraImCallback iMomentCameraImCallback = this.a;
        if (iMomentCameraImCallback != null) {
            bottomViewBlockedHeight = iMomentCameraImCallback.getBottomViewBlockedHeight();
        } else {
            bottomViewBlockedHeight = 0;
        }
        this.z.LIZ.setVisibility(0);
        getBottomContainer().setVisibility(0);
        if (bottomViewBlockedHeight != 0 && (num = this.A) != null) {
            C1772870w7u.LJIIJ(this.z.LIZ, num.intValue() - bottomViewBlockedHeight);
            this.z.LIZ.requestLayout();
        }
    }

    public final void LJIJJ() {
        ImageView imageViewLIZJ = this.z.LIZJ();
        if (imageViewLIZJ != null) {
            C1373670lk2.LIZJ(imageViewLIZJ);
        }
        View viewLIZ = this.z.LIZ();
        if (viewLIZ != null) {
            C1373670lk2.LIZJ(viewLIZ);
        }
        View viewLIZIZ = this.z.LIZIZ();
        if (viewLIZIZ != null) {
            C1373670lk2.LIZJ(viewLIZIZ);
        }
    }

    public final void LJJIII() {
        FragmentActivity fragmentActivity;
        MomentPublishViewModel momentPublishViewModel;
        MomentEdit momentEdit;
        Context context = getContext();
        PublishMediaType sourceType = null;
        if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null) {
            Result<MomentShootInfo> value = C1771140w57.LIZ(fragmentActivity).i.getValue();
            if (value != null) {
                Object objM1875unboximpl = value.m1875unboximpl();
                if (Result.m1872isFailureimpl(objM1875unboximpl)) {
                    objM1875unboximpl = null;
                }
                MomentShootInfo momentShootInfo = (MomentShootInfo) objM1875unboximpl;
                if (momentShootInfo != null) {
                    sourceType = momentShootInfo.getSourceType();
                }
            }
            if (sourceType == PublishMediaType.CONTENT_TYPE_NORMAL && (momentPublishViewModel = this.E) != null && (momentEdit = momentPublishViewModel.p) != null) {
                momentEdit.stop();
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        IMLocationConstraintLayout iMLocationConstraintLayout;
        super.onDetachedFromWindow();
        AlphaAnimation alphaAnimation = this.N;
        if (alphaAnimation != null) {
            alphaAnimation.cancel();
        }
        RotateAnimation rotateAnimation = this.f13784O;
        if (rotateAnimation != null) {
            rotateAnimation.cancel();
        }
        C1771530w5k c1771530w5k = this.P;
        if (c1771530w5k != null) {
            Animator animator = c1771530w5k.LIZ;
            if (animator != null) {
                animator.cancel();
            }
            c1771530w5k.LIZ = null;
        }
        if (getEnablePassiveSendLocation() && (iMLocationConstraintLayout = this.v) != null) {
            iMLocationConstraintLayout.setWillNotDraw(true);
            iMLocationConstraintLayout.a = false;
            iMLocationConstraintLayout.H1();
            iMLocationConstraintLayout.invalidate();
        }
    }

    private final RectF getDeleteArea() throws Resources.NotFoundException {
        int dimensionPixelSize = getContext().getResources().getDimensionPixelSize(R.dimen.__res_0x7f0705ac);
        int dimensionPixelSize2 = getContext().getResources().getDimensionPixelSize(R.dimen.__res_0x7f0705a9);
        int dimensionPixelSize3 = getContext().getResources().getDimensionPixelSize(R.dimen.__res_0x7f0705aa);
        float screenWidth = UIUtils.getScreenWidth(getContext());
        float f = 2;
        RectF rectF = new RectF((-dimensionPixelSize) / screenWidth, ((dimensionPixelSize3 / screenWidth) * f) - 1, dimensionPixelSize / screenWidth, (-1) - ((dimensionPixelSize2 / screenWidth) * f));
        rectF.left -= 0.1f;
        rectF.right += 0.1f;
        rectF.top += 0.1f;
        rectF.bottom -= 0.1f;
        return rectF;
    }

    public final void LJIJ() {
        View viewLIZ;
        if (!this.U && (viewLIZ = this.z.LIZ()) != null) {
            C1772870w7u.LIZ(viewLIZ);
            C1772870w7u.LJI(viewLIZ, new ImPublishView$initBtnDeleteAction$1$1(this, 1, viewLIZ));
        }
        if (getEnablePassiveSendLocation() && this.I) {
            View viewLIZIZ = this.z.LIZIZ();
            if (viewLIZIZ != null) {
                viewLIZIZ.setVisibility(4);
            }
        } else {
            View viewLIZIZ2 = this.z.LIZIZ();
            if (viewLIZIZ2 != null) {
                viewLIZIZ2.setVisibility(0);
            }
            View viewLIZIZ3 = this.z.LIZIZ();
            if (viewLIZIZ3 != null) {
                C1772870w7u.LIZ(viewLIZIZ3);
                C1772870w7u.LJI(viewLIZIZ3, new ALambdaS919S0100000_35(this, 191));
            }
        }
        ImageView imageViewLIZJ = this.z.LIZJ();
        if (imageViewLIZJ != null) {
            C1772870w7u.LJI(imageViewLIZJ, new ALambdaS919S0100000_35(this, 192));
        }
    }

    public final void LJJIFFI() {
        ImageView imageView;
        if (this.T) {
            View viewLIZ = this.z.LIZ();
            if ((viewLIZ instanceof ImageView) && (imageView = (ImageView) viewLIZ) != null) {
                imageView.setEnabled(false);
                imageView.setImageResource(R.drawable.__res_0x7f081ded);
                RotateAnimation rotateAnimation = new RotateAnimation(0.0f, 360.0f, 1, 0.5f, 1, 0.5f);
                rotateAnimation.setDuration(1000L);
                rotateAnimation.setInterpolator(new LinearInterpolator());
                rotateAnimation.setRepeatMode(1);
                rotateAnimation.setRepeatCount(-1);
                imageView.startAnimation(rotateAnimation);
            }
        }
    }

    public final void LJJIIJ() {
        MomentPageStage momentPageStage;
        MomentShootInfo momentShootInfo;
        if (!C1795780wir.LIZ().LJIIIIZZ().LJIILL()) {
            return;
        }
        MomentPublishViewModel momentPublishViewModel = this.E;
        if (momentPublishViewModel != null && (momentShootInfo = momentPublishViewModel.d) != null) {
            momentShootInfo.setPermissionType(Integer.valueOf(C1771420w5Z.LIZ()));
            momentShootInfo.setPartSeeUserList(CollectionsKt___CollectionsKt.toMutableList((Collection) C1795780wir.LIZ().getRelationService().getPartSeeUserList()));
        }
        LJIIJ(C1771420w5Z.LIZ());
        Keva keva = C1771420w5Z.LIZ;
        if (keva.getBoolean("is_first_enter_publish", true)) {
            MomentCameraStageViewModel momentCameraStageViewModel = this.D;
            if (momentCameraStageViewModel != null) {
                momentPageStage = momentCameraStageViewModel.b;
            } else {
                momentPageStage = null;
            }
            if (momentPageStage != MomentPageStage.EDIT_TEXT_STICKER) {
                keva.storeBoolean("is_first_enter_publish", false);
            }
        }
    }

    public final void LJIILIIL() {
        getTvTipsPrefix().setText(R.string.__res_0x7f111148);
        LJIJJ();
        SimpleDraweeView ivPublishPreview = getIvPublishPreview();
        if (ivPublishPreview != null) {
            C1772870w7u.LIZJ(ivPublishPreview);
        }
        SurfaceView ivPublishPreviewSurface = getIvPublishPreviewSurface();
        if (ivPublishPreviewSurface != null) {
            C1772870w7u.LIZJ(ivPublishPreviewSurface);
        }
        PinchImageView ivPhotoEditPreview = getIvPhotoEditPreview();
        if (ivPhotoEditPreview != null) {
            C1772870w7u.LJIIL(ivPhotoEditPreview);
        }
        PinchImageView ivPhotoEditPreview2 = getIvPhotoEditPreview();
        if (ivPhotoEditPreview2 != null) {
            ivPhotoEditPreview2.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#26FFFFFF"));
        }
        getIvAlbumLoading().setVisibility(0);
        getIvAlbumLoading().setImageResource(R.drawable.__res_0x7f0803fd);
        ImageView ivAlbumLoading = getIvAlbumLoading();
        if (ivAlbumLoading != null) {
            RotateAnimation rotateAnimation = new RotateAnimation(0.0f, 360.0f, 1, 0.5f, 1, 0.5f);
            rotateAnimation.setDuration(1000L);
            rotateAnimation.setInterpolator(new LinearInterpolator());
            rotateAnimation.setRepeatMode(1);
            rotateAnimation.setRepeatCount(-1);
            ivAlbumLoading.startAnimation(rotateAnimation);
        }
        ImageView ivAlbumLoading2 = getIvAlbumLoading();
        if (ivAlbumLoading2 != null) {
            TimonTransmit.android_view_View_post(ivAlbumLoading2, new Runnable() { // from class: X.0w5T
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    IMomentCameraImCallback callback = this.a.getCallback();
                    if (callback != null) {
                        callback.randomAnim(true);
                    }
                }
            });
        }
    }

    public final void LJIJI() {
        String publishTitle$default;
        View viewInflate;
        IMLocationConstraintLayout iMLocationConstraintLayout;
        SimpleDraweeView simpleDraweeView;
        TextView textView;
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        View viewInflate2;
        if (!getEnablePassiveSendLocation()) {
            return;
        }
        this.I = true;
        if (this.v == null) {
            ViewStub locationContainerViewStub = getLocationContainerViewStub();
            if (locationContainerViewStub != null) {
                viewInflate = locationContainerViewStub.inflate();
            } else {
                viewInflate = null;
            }
            if (viewInflate instanceof IMLocationConstraintLayout) {
                iMLocationConstraintLayout = (IMLocationConstraintLayout) viewInflate;
            } else {
                iMLocationConstraintLayout = null;
            }
            this.v = iMLocationConstraintLayout;
            if (iMLocationConstraintLayout != null) {
                simpleDraweeView = (SimpleDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(iMLocationConstraintLayout, R.id.a8z);
            } else {
                simpleDraweeView = null;
            }
            this.w = simpleDraweeView;
            IMLocationConstraintLayout iMLocationConstraintLayout2 = this.v;
            if (iMLocationConstraintLayout2 != null) {
                textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(iMLocationConstraintLayout2, R.id.xz9);
            } else {
                textView = null;
            }
            this.x = textView;
            IMLocationConstraintLayout iMLocationConstraintLayout3 = this.v;
            if (iMLocationConstraintLayout3 != null) {
                viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(iMLocationConstraintLayout3, R.id.t66);
            } else {
                viewGroup = null;
            }
            this.y = viewGroup;
            ViewStub mapContainerViewStub = getMapContainerViewStub();
            if (mapContainerViewStub != null && (viewInflate2 = mapContainerViewStub.inflate()) != null) {
                viewGroup2 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate2, R.id.qhl);
            } else {
                viewGroup2 = null;
            }
            this.s = viewGroup2;
        }
        IMLocationConstraintLayout iMLocationConstraintLayout4 = this.v;
        if (iMLocationConstraintLayout4 != null) {
            iMLocationConstraintLayout4.I1();
        }
        TextView tvTipsPrefix = getTvTipsPrefix();
        IMomentCameraImCallback iMomentCameraImCallback = this.a;
        if (iMomentCameraImCallback == null || (publishTitle$default = IMomentCameraImCallback.DefaultImpls.getPublishTitle$default(iMomentCameraImCallback, this.I, false, 2, null)) == null) {
            publishTitle$default = "";
        }
        tvTipsPrefix.setText(publishTitle$default);
        SimpleDraweeView ivPublishPreview = getIvPublishPreview();
        if (ivPublishPreview != null) {
            ivPublishPreview.setImageResource(android.R.color.transparent);
        }
        SurfaceView ivPublishPreviewSurface = getIvPublishPreviewSurface();
        if (ivPublishPreviewSurface != null) {
            C1772870w7u.LIZJ(ivPublishPreviewSurface);
        }
        LJJIII();
        PinchImageView ivPhotoEditPreview = getIvPhotoEditPreview();
        Intrinsics.checkNotNullExpressionValue(ivPhotoEditPreview, "<get-ivPhotoEditPreview>(...)");
        C1772870w7u.LJIIL(ivPhotoEditPreview);
        getIvPhotoEditPreview().setImageDrawable(new ColorDrawable(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f060084)));
        View viewLIZIZ = this.z.LIZIZ();
        if (viewLIZIZ != null) {
            C1373670lk2.LIZJ(viewLIZIZ);
        }
    }

    public final void LJJII() {
        final Triple<Pair<String, String>, ? extends List<String>, ? extends List<Bitmap>> triple;
        Set<String> set;
        String str;
        Set<String> set2;
        RandomAnimViewModel bitmapDataViewModel = getBitmapDataViewModel();
        if (bitmapDataViewModel != null && (triple = bitmapDataViewModel.c) != null) {
            if (!triple.getThird().isEmpty()) {
                RandomAnimViewModel bitmapDataViewModel2 = getBitmapDataViewModel();
                if (bitmapDataViewModel2 != null && (set2 = bitmapDataViewModel2.l) != null) {
                    set2.add(triple.getFirst().getFirst());
                }
                final String second = triple.getFirst().getSecond();
                HashMap map = new HashMap();
                if (this.T) {
                    str = ProfileManager.VERSION;
                } else {
                    str = "0";
                }
                map.put("is_random", str);
                IMomentCameraImCallback iMomentCameraImCallback = this.a;
                if (iMomentCameraImCallback != null) {
                    IMomentCameraImCallback.DefaultImpls.tryMob$default(iMomentCameraImCallback, "im_click_upload_entrance", map, false, 4, null);
                }
                SimpleDraweeView ivPublishPreview = getIvPublishPreview();
                if (ivPublishPreview != null) {
                    ivPublishPreview.setImageResource(android.R.color.transparent);
                }
                TimonTransmit.android_view_View_post(getIvPhotoEditPreview(), new Runnable() { // from class: com.ss.android.ugc.closefriends.camera.ui.imcamera.ImPublishView$startRandomAnim$1
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.LJJIIJZLJL(true);
                        SurfaceView ivPublishPreviewSurface = this.a.getIvPublishPreviewSurface();
                        if (ivPublishPreviewSurface != null) {
                            C1772870w7u.LIZJ(ivPublishPreviewSurface);
                        }
                        this.a.LJJIII();
                        PinchImageView ivPhotoEditPreview = this.a.getIvPhotoEditPreview();
                        Intrinsics.checkNotNullExpressionValue(ivPhotoEditPreview, "access$getIvPhotoEditPreview(...)");
                        C1772870w7u.LJIIL(ivPhotoEditPreview);
                        ImPublishView imPublishView = this.a;
                        C1771530w5k c1771530w5k = new C1771530w5k();
                        Triple<Pair<String, String>, List<String>, List<Bitmap>> triple2 = triple;
                        String str2 = second;
                        final PinchImageView ivPhotoEditPreview2 = imPublishView.getIvPhotoEditPreview();
                        Intrinsics.checkNotNullExpressionValue(ivPhotoEditPreview2, "access$getIvPhotoEditPreview(...)");
                        final List bitmapList = CollectionsKt___CollectionsKt.toMutableList((Collection) triple2.getThird());
                        final ALambdaS211S1100000_35 aLambdaS211S1100000_35 = new ALambdaS211S1100000_35(imPublishView, str2, 11);
                        final ALambdaS866S0100000_35 aLambdaS866S0100000_35 = new ALambdaS866S0100000_35(imPublishView, 360);
                        Intrinsics.checkNotNullParameter(bitmapList, "bitmapList");
                        final int size = bitmapList.size();
                        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(0, size);
                        C959230axa c959230axa = C959240axb.LIZ;
                        valueAnimatorOfInt.setDuration(c959230axa.LIZ());
                        valueAnimatorOfInt.setInterpolator(new LinearInterpolator());
                        final long jLIZ = c959230axa.LIZ() / size;
                        final Ref.LongRef longRef = new Ref.LongRef();
                        final Ref.IntRef intRef = new Ref.IntRef();
                        intRef.element = -1;
                        valueAnimatorOfInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: X.0w5p
                            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                            public final void onAnimationUpdate(ValueAnimator it) {
                                Intrinsics.checkNotNullParameter(it, "it");
                                Object animatedValue = it.getAnimatedValue();
                                Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
                                int iIntValue = ((Integer) animatedValue).intValue();
                                if (iIntValue >= 0 && iIntValue < size) {
                                    if (intRef.element != iIntValue) {
                                        ivPhotoEditPreview2.setImageBitmap(bitmapList.get(iIntValue));
                                        intRef.element = iIntValue;
                                    }
                                    Ref.LongRef longRef2 = longRef;
                                    if (longRef2.element == 0) {
                                        longRef2.element = System.currentTimeMillis();
                                    }
                                    if (System.currentTimeMillis() >= longRef.element) {
                                        C1773040w8B.LIZIZ();
                                        longRef.element += jLIZ;
                                    }
                                }
                            }
                        });
                        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfInt, new AnimatorListenerAdapter() { // from class: X.045Y
                            public DelegateAnimatorListener _d_p;

                            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                            public final void onAnimationCancel(Animator animation) {
                                Intrinsics.checkNotNullParameter(animation, "animation");
                                super.onAnimationCancel(animation);
                            }

                            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                            public final void onAnimationEnd(Animator animation) {
                                Intrinsics.checkNotNullParameter(animation, "animation");
                                super.onAnimationEnd(animation);
                                aLambdaS211S1100000_35.invoke();
                                aLambdaS866S0100000_35.invoke();
                                bitmapList.clear();
                            }
                        });
                        valueAnimatorOfInt.start();
                        c1771530w5k.LIZ = valueAnimatorOfInt;
                        imPublishView.P = c1771530w5k;
                    }
                });
                IMomentCameraImCallback iMomentCameraImCallback2 = this.a;
                if (iMomentCameraImCallback2 != null) {
                    int i = this.R + 1;
                    this.R = i;
                    iMomentCameraImCallback2.randomClick(i);
                    return;
                }
                return;
            }
            if (!triple.getThird().isEmpty()) {
                return;
            }
            LJJIIJZLJL(false);
            RandomAnimViewModel bitmapDataViewModel3 = getBitmapDataViewModel();
            if (bitmapDataViewModel3 != null && (set = bitmapDataViewModel3.l) != null) {
                set.add(triple.getFirst().getFirst());
            }
            LJFF(null, triple.getFirst().getSecond());
            IMomentCameraImCallback iMomentCameraImCallback3 = this.a;
            if (iMomentCameraImCallback3 == null) {
                return;
            }
            iMomentCameraImCallback3.send(triple.getFirst().getSecond(), null, false, this.Q, false);
        }
    }

    public final void setFromMode(int i) {
        this.b = i;
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceCreated(SurfaceHolder surfaceHolder) {
        boolean zReplay = CallbackContextCarrier.replay(this._async_context);
        try {
            Intrinsics.checkNotNullParameter(surfaceHolder, "surfaceHolder");
        } finally {
            CallbackContextCarrier.restore(zReplay);
        }
    }

    @Override // X.InterfaceC1771070w50
    public final void LIZ(boolean z) {
        C730180Sdp c730180Sdp = this.j;
        if (c730180Sdp != null) {
            c730180Sdp.LIZ(z);
        }
        if (C1795780wir.LIZ().LJIIIIZZ().LJIILL()) {
            C967803jd.LIZ(z, this.z, getIvPermissionContainer());
        } else {
            C967803jd.LIZ(z, this.z, getPublishTitleContainer());
        }
    }

    @Override // X.InterfaceC1771070w50
    public final void LIZLLL(MomentShootInfo shootInfo) throws JSONException {
        Intrinsics.checkNotNullParameter(shootInfo, "shootInfo");
        Bitmap photoBitmap = shootInfo.getPhotoBitmap();
        if (photoBitmap != null) {
            getIvPhotoEditPreview().setVisibility(4);
            SimpleDraweeView ivPublishPreview = getIvPublishPreview();
            if (ivPublishPreview != null) {
                C1772870w7u.LJIIL(ivPublishPreview);
            }
            getIvPublishPreview().setImageBitmap(photoBitmap);
        }
        MomentPublishViewModel momentPublishViewModel = this.E;
        if (momentPublishViewModel != null) {
            List<String> list = MomentPublishViewModel.q;
            momentPublishViewModel.bl1(false, shootInfo);
        }
        LJJIIJ();
    }

    public final View LJIIJJI(int i) {
        if (this.c == null) {
            this.c = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = (View) ((LinkedHashMap) this.c).get(Integer.valueOf(R.id.iw2));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.iw2);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                this.c.put(Integer.valueOf(R.id.iw2), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.clo.cam1.ui.imc24.ImPublishView", "com_ss_android_ugc_closefriends_camera_ui_imcamera_ImPublishView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // X.InterfaceC1771070w50
    public final void LJ(MomentShootInfo shootInfo) throws JSONException {
        Intrinsics.checkNotNullParameter(shootInfo, "shootInfo");
        SurfaceView ivPublishPreviewSurface = getIvPublishPreviewSurface();
        if (ivPublishPreviewSurface != null) {
            C1772870w7u.LJIIL(ivPublishPreviewSurface);
        }
        SurfaceHolder holder = getIvPublishPreviewSurface().getHolder();
        CallbackContextCarrier.captureAndSet(this);
        holder.addCallback(this);
        MomentPublishViewModel momentPublishViewModel = this.E;
        if (momentPublishViewModel != null) {
            MomentEdit momentEdit = momentPublishViewModel.p;
            if (momentEdit != null) {
                SurfaceView ivPublishPreviewSurface2 = getIvPublishPreviewSurface();
                Intrinsics.checkNotNullExpressionValue(ivPublishPreviewSurface2, "<get-ivPublishPreviewSurface>(...)");
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.iw2);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
                momentEdit.play(shootInfo, ivPublishPreviewSurface2, (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, null, new ALambdaS258S0300000_35(this, shootInfo, momentPublishViewModel, 10));
            }
            momentPublishViewModel.bl1(false, shootInfo);
            LJJIIJ();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0027  */
    /* JADX WARN: Removed duplicated region for block: B:26:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJ(boolean r6) {
        /*
            r5 = this;
            android.content.Context r0 = r5.getContext()
            if (r0 != 0) goto L7
            return
        L7:
            com.ss.android.ugc.closefriends.camera.ui.imcamera.RandomAnimViewModel r0 = r5.getBitmapDataViewModel()
            if (r0 == 0) goto L10
            r5.getContext()
        L10:
            com.ss.android.ugc.closefriends.camera.ui.imcamera.RandomAnimViewModel r0 = r5.getBitmapDataViewModel()
            r1 = 1
            if (r0 == 0) goto L36
            boolean r0 = r0.Yk1()
            if (r0 != r1) goto L36
            r5.LJJII()
        L20:
            r1 = 0
        L21:
            com.ss.android.ugc.closefriends.camera.ui.imcamera.RandomAnimViewModel r4 = r5.getBitmapDataViewModel()
            if (r4 == 0) goto L35
            android.content.Context r3 = r5.getContext()
            kotlin.jvm.internal.ALambdaS866S0100000_35 r2 = new kotlin.jvm.internal.ALambdaS866S0100000_35
            r0 = 359(0x167, float:5.03E-43)
            r2.<init>(r5, r0)
            r4.fl1(r3, r2, r1)
        L35:
            return
        L36:
            com.ss.android.ugc.closefriends.camera.ui.imcamera.RandomAnimViewModel r0 = r5.getBitmapDataViewModel()
            if (r0 == 0) goto L53
            boolean r0 = r0.j
            if (r0 != r1) goto L53
            r5.LJJIFFI()
            com.ss.android.ugc.closefriends.camera.ui.imcamera.RandomAnimViewModel r2 = r5.getBitmapDataViewModel()
            if (r2 == 0) goto L20
            kotlin.jvm.internal.ALambdaS866S0100000_35 r1 = new kotlin.jvm.internal.ALambdaS866S0100000_35
            r0 = 358(0x166, float:5.02E-43)
            r1.<init>(r5, r0)
            r2.k = r1
            goto L20
        L53:
            kotlin.jvm.internal.ALambdaS146S0110000_35 r1 = new kotlin.jvm.internal.ALambdaS146S0110000_35
            r0 = 2
            r1.<init>(r6, r5, r0)
            goto L21
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.closefriends.camera.ui.imcamera.ImPublishView.LJJ(boolean):void");
    }

    public final void LJJIIJZLJL(boolean z) {
        String publishTitle$default;
        if (z) {
            getTvTipsPrefix().setText(R.string.__res_0x7f111149);
            LJIJJ();
        } else {
            ImageView imageViewLIZJ = this.z.LIZJ();
            if (imageViewLIZJ != null) {
                C1772870w7u.LJIIL(imageViewLIZJ);
            }
            View viewLIZ = this.z.LIZ();
            if (viewLIZ != null) {
                C1772870w7u.LJIIL(viewLIZ);
            }
            View viewLIZIZ = this.z.LIZIZ();
            if (viewLIZIZ != null) {
                C1772870w7u.LJIIL(viewLIZIZ);
            }
            TextView tvTipsPrefix = getTvTipsPrefix();
            IMomentCameraImCallback iMomentCameraImCallback = this.a;
            if (iMomentCameraImCallback == null || (publishTitle$default = IMomentCameraImCallback.DefaultImpls.getPublishTitle$default(iMomentCameraImCallback, false, false, 2, null)) == null) {
                publishTitle$default = "";
            }
            tvTipsPrefix.setText(publishTitle$default);
        }
        IMomentCameraImCallback iMomentCameraImCallback2 = this.a;
        if (iMomentCameraImCallback2 != null) {
            iMomentCameraImCallback2.randomAnim(z);
        }
    }

    @Override // X.InterfaceC1771070w50
    public final void LIZIZ(Fragment fragment) {
        FragmentActivity fragmentActivity;
        MutableLiveData<MomentShootInfo> mutableLiveData;
        MutableLiveData<Boolean> mutableLiveData2;
        MutableLiveData<Boolean> mutableLiveData3;
        FragmentActivity activity;
        MomentPublishViewModel momentPublishViewModel;
        final NLEEditor nLEEditorZk1;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.G = fragment;
        Context context = getContext();
        ImPublishView$initObservers$6$1 imPublishView$initObservers$6$1 = null;
        if (context instanceof FragmentActivity) {
            fragmentActivity = (FragmentActivity) context;
        } else {
            fragmentActivity = null;
        }
        this.D = C1771160w59.LIZ(fragmentActivity);
        List<String> list = MomentPublishViewModel.q;
        this.E = C1771170w5A.LIZ(fragment.getActivity());
        FragmentActivity fragmentActivityRequireActivity = fragment.requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        C1771140w57.LIZ(fragmentActivityRequireActivity);
        this.C = (BrushEditViewModel) ViewModelProviders.of(fragment.requireActivity()).get(BrushEditViewModel.class);
        this.F = C1771290w5M.LIZ(fragment.getActivity());
        MomentPublishViewModel momentPublishViewModel2 = this.E;
        if (momentPublishViewModel2 != null) {
            Context context2 = getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            MomentEdit momentEdit = new MomentEdit();
            momentPublishViewModel2.p = momentEdit;
            momentEdit.init(context2);
        }
        if (C015Z.LIZ() && (activity = fragment.getActivity()) != null && (momentPublishViewModel = this.E) != null && (nLEEditorZk1 = momentPublishViewModel.Zk1()) != null) {
            nLEEditorZk1.LJIIIZ().LJJLIIJ(1.0f);
            nLEEditorZk1.LIZJ();
            InterfaceC1771430w5a interfaceC1771430w5aCreateTextStickerMaterial = new MomentTextStickerMaterialFactory().createTextStickerMaterial(new ALambdaS508S0200000_35(activity, this, 37));
            interfaceC1771430w5aCreateTextStickerMaterial.LJIILL(getDeleteArea());
            interfaceC1771430w5aCreateTextStickerMaterial.LJI(new ALambdaS866S0100000_35(this, 344), new ALambdaS919S0100000_35(this, 187), new ALambdaS919S0100000_35(this, 188));
            interfaceC1771430w5aCreateTextStickerMaterial.LJFF(AFLambdaS333S0000000_35.get$arr$(131), new ALambdaS919S0100000_35(this, 189));
            this.k = interfaceC1771430w5aCreateTextStickerMaterial;
            C730230Sdu c730230Sdu = new C730230Sdu();
            c730230Sdu.LJ = nLEEditorZk1;
            c730230Sdu.LIZIZ("text_sticker_material", interfaceC1771430w5aCreateTextStickerMaterial);
            c730230Sdu.LIZIZ = false;
            c730230Sdu.LIZJ = activity;
            c730230Sdu.LIZLLL = fragment;
            GestureScene scene = GestureScene.IM;
            Intrinsics.checkNotNullParameter(scene, "scene");
            c730230Sdu.LJI = scene;
            C730180Sdp c730180SdpLIZ = c730230Sdu.LIZ();
            this.j = c730180SdpLIZ;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.uho);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
            c730180SdpLIZ.LJ((ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            C730180Sdp c730180Sdp = this.j;
            if (c730180Sdp != null) {
                c730180Sdp.LIZIZ("text_sticker_material");
            }
            nLEEditorZk1.addConsumer(new NLEEditorListener() { // from class: com.ss.android.ugc.closefriends.camera.ui.imcamera.ImPublishView$initPreview$1
                @Override // com.bytedance.ies.nle.editor_jni.NLEEditorListener
                public final void onChanged() {
                    ThreadExtensionKt.LIZLLL(0L, new ALambdaS560S0200000_35(this.LIZ, nLEEditorZk1, 61));
                }
            });
        }
        MomentPublishViewModel momentPublishViewModel3 = this.E;
        if (momentPublishViewModel3 != null && (mutableLiveData3 = momentPublishViewModel3.b) != null) {
            mutableLiveData3.observe(this, new C512700Jwv(new ALambdaS919S0100000_35(this, 193)));
        }
        MomentPublishViewModel momentPublishViewModel4 = this.E;
        if (momentPublishViewModel4 != null && (mutableLiveData2 = momentPublishViewModel4.a) != null) {
            mutableLiveData2.observe(this, new C512700Jwv(new ALambdaS919S0100000_35(this, 194)));
        }
        MomentCameraStageViewModel momentCameraStageViewModel = this.D;
        if (momentCameraStageViewModel != null) {
            momentCameraStageViewModel.Zk1(this, new ALambdaS919S0100000_35(this, 195));
        }
        getIvPhotoEditPreview().setScaleListener(new InterfaceC1804520wwx() { // from class: X.0w5d
            @Override // X.InterfaceC1804520wwx
            public final void LIZ() {
                ImageView imageViewLIZJ;
                if ((!this.LIZ.getEnablePassiveSendLocation() || !this.LIZ.I) && (imageViewLIZJ = this.LIZ.z.LIZJ()) != null) {
                    imageViewLIZJ.setClickable(false);
                }
            }

            @Override // X.InterfaceC1804520wwx
            public final void LLILIL() {
                ImageView imageViewLIZJ;
                if ((!this.LIZ.getEnablePassiveSendLocation() || !this.LIZ.I) && (imageViewLIZJ = this.LIZ.z.LIZJ()) != null) {
                    imageViewLIZJ.setClickable(true);
                }
            }
        });
        BrushEditViewModel brushEditViewModel = this.C;
        if (brushEditViewModel != null && (mutableLiveData = brushEditViewModel.c) != null) {
            mutableLiveData.observe(this, new C512700Jwv(new ALambdaS919S0100000_35(this, 196)));
        }
        MomentPublishManager momentPublishManager = MomentPublishManager.LIZ;
        IMomentCameraImCallback iMomentCameraImCallback = this.a;
        if (iMomentCameraImCallback != null) {
            imPublishView$initObservers$6$1 = new ImPublishView$initObservers$6$1(iMomentCameraImCallback);
        }
        MomentPublishManager.LJ = imPublishView$initObservers$6$1;
    }

    @Override // X.InterfaceC1771070w50
    public final void LJIIJ(int i) {
        String string;
        String string2;
        MomentShootInfo momentShootInfo;
        List<IMomentUser> partSeeUserList;
        int size;
        MomentShootInfo momentShootInfo2;
        List<IMomentUser> partSeeUserList2;
        String string3;
        if (i == C1772470w7G.LIZIZ) {
            getIvPermissionView().setBackground(ContextCompat.getDrawable(getContext(), R.drawable.__res_0x7f081e08));
            TextView tvPermissionView = getTvPermissionView();
            C1775560wCF curUser = C1795780wir.LIZ().getAccountService().getCurUser();
            if (curUser != null && curUser.LIZLLL()) {
                string3 = getContext().getString(R.string.__res_0x7f112f11);
            } else {
                string3 = getContext().getString(R.string.__res_0x7f1171af);
            }
            tvPermissionView.setText(string3);
        } else if (i == C1772470w7G.LIZLLL) {
            getIvPermissionView().setBackground(ContextCompat.getDrawable(getContext(), R.drawable.__res_0x7f081e07));
            TextView tvPermissionView2 = getTvPermissionView();
            MomentPublishViewModel momentPublishViewModel = this.E;
            if (momentPublishViewModel != null && (momentShootInfo = momentPublishViewModel.d) != null && (partSeeUserList = momentShootInfo.getPartSeeUserList()) != null && !partSeeUserList.isEmpty()) {
                Context context = getContext();
                Object[] objArr = new Object[1];
                MomentPublishViewModel momentPublishViewModel2 = this.E;
                if (momentPublishViewModel2 != null && (momentShootInfo2 = momentPublishViewModel2.d) != null && (partSeeUserList2 = momentShootInfo2.getPartSeeUserList()) != null) {
                    size = partSeeUserList2.size();
                } else {
                    size = 0;
                }
                objArr[0] = Integer.valueOf(size);
                string2 = context.getString(R.string.__res_0x7f112e35, objArr);
            } else {
                string2 = getContext().getString(R.string.__res_0x7f11721b);
            }
            tvPermissionView2.setText(string2);
        } else if (i == C1772470w7G.LJ) {
            getIvPermissionView().setBackground(ContextCompat.getDrawable(getContext(), R.drawable.__res_0x7f081e05));
            TextView tvPermissionView3 = getTvPermissionView();
            if (C1795780wir.LIZ().getRelationService().LIZIZ() > 0) {
                string = getContext().getString(R.string.__res_0x7f112e39, Integer.valueOf(C1795780wir.LIZ().getRelationService().LIZIZ()));
            } else {
                string = getContext().getString(R.string.__res_0x7f112d8b);
            }
            tvPermissionView3.setText(string);
        }
        View ivPermissionContainer = getIvPermissionContainer();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(getContext().getString(R.string.__res_0x7f112e36));
        sb.append((Object) getTvPermissionView().getText());
        ivPermissionContainer.setContentDescription(StringBuilderCache.release(sb));
    }

    public final void LJIILLIIL(boolean z) {
        int iIntValue;
        String strLIZJ;
        Object value;
        boolean zBooleanValue;
        boolean z2;
        Activity activity;
        Intent intent;
        Bundle extras;
        MomentShootInfo momentShootInfo;
        Boolean bool;
        MomentShootInfo momentShootInfo2;
        Integer permissionType;
        MomentShootInfo momentShootInfo3;
        MomentShootContext shootContext;
        LJIILL(false, false);
        C1773040w8B.LIZIZ();
        MomentPublishViewModel momentPublishViewModel = this.E;
        if (momentPublishViewModel != null && (momentShootInfo3 = momentPublishViewModel.d) != null && (shootContext = momentShootInfo3.getShootContext()) != null) {
            if (MomentCameraRemoteSettings.LIZ().LJI()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("save saveCameraDirection, front=");
                sb.append(momentShootInfo3.getFacingFront());
                C1771850w6G.LJII(StringBuilderCache.release(sb));
                Keva keva = C1771910w6M.LIZ;
                C1771910w6M.LIZ.storeBoolean("camera_facing_front_v2", momentShootInfo3.getFacingFront());
            }
            if (MomentCameraRemoteSettings.LIZ().LJFF()) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("save beauty toggle, front=");
                sb2.append(shootContext.getBeautyToggle());
                C1771850w6G.LJII(StringBuilderCache.release(sb2));
                Keva keva2 = C1771910w6M.LIZ;
                C1771910w6M.LIZ.storeBoolean("beauty_toggle", shootContext.getBeautyToggle());
            }
        }
        C1771850w6G.LJIIIIZZ("publish action, click");
        this.z.getClass();
        Keva keva3 = C1771420w5Z.LIZ;
        MomentPublishViewModel momentPublishViewModel2 = this.E;
        if (momentPublishViewModel2 != null && (momentShootInfo2 = momentPublishViewModel2.d) != null && (permissionType = momentShootInfo2.getPermissionType()) != null) {
            iIntValue = permissionType.intValue();
        } else {
            iIntValue = C1772470w7G.LJ;
        }
        Keva keva4 = C1771420w5Z.LIZ;
        StringBuilder sb3 = StringBuilderCache.get();
        C1775560wCF curUser = C1795780wir.LIZ().getAccountService().getCurUser();
        PublishMediaType sourceType = null;
        if (curUser != null) {
            strLIZJ = curUser.LIZJ();
        } else {
            strLIZJ = null;
        }
        sb3.append(strLIZJ);
        sb3.append("last_time_publish_permission");
        keva4.storeInt(StringBuilderCache.release(sb3), iIntValue);
        IMomentCameraImCallback iMomentCameraImCallback = this.a;
        if (iMomentCameraImCallback != null) {
            value = iMomentCameraImCallback.getValue("im_exchange_image_animation_optimize");
        } else {
            value = null;
        }
        if ((value instanceof Boolean) && (bool = (Boolean) value) != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = false;
        }
        MomentPublishViewModel momentPublishViewModel3 = this.E;
        if (momentPublishViewModel3 != null && (momentShootInfo = momentPublishViewModel3.d) != null) {
            sourceType = momentShootInfo.getSourceType();
        }
        if (sourceType == PublishMediaType.CONTENT_TYPE_NORMAL && z) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!zBooleanValue || z2) {
            Context context = getContext();
            if ((context instanceof Activity) && (activity = (Activity) context) != null && (intent = activity.getIntent()) != null && (extras = intent.getExtras()) != null && extras.getLong("msg_id") != 0) {
                AlphaAnimation alphaAnimation = this.N;
                if (alphaAnimation != null) {
                    alphaAnimation.cancel();
                }
                RotateAnimation rotateAnimation = this.f13784O;
                if (rotateAnimation != null) {
                    rotateAnimation.cancel();
                }
                ImageView imageViewLIZJ = this.z.LIZJ();
                if (imageViewLIZJ != null) {
                    imageViewLIZJ.setEnabled(false);
                }
                ImageView imageViewLIZJ2 = this.z.LIZJ();
                if (imageViewLIZJ2 != null) {
                    imageViewLIZJ2.setImageResource(R.drawable.__res_0x7f081ded);
                }
                AlphaAnimation alphaAnimation2 = new AlphaAnimation(1.0f, 0.0f);
                this.N = alphaAnimation2;
                alphaAnimation2.setDuration(300L);
                AlphaAnimation alphaAnimation3 = this.N;
                if (alphaAnimation3 != null) {
                    alphaAnimation3.setFillAfter(true);
                }
                AlphaAnimation alphaAnimation4 = this.N;
                if (alphaAnimation4 != null) {
                    alphaAnimation4.setInterpolator(new LinearInterpolator());
                }
                AlphaAnimation alphaAnimation5 = this.N;
                if (alphaAnimation5 != null) {
                    alphaAnimation5.setAnimationListener(new Animation.AnimationListener() { // from class: X.0w5b
                        @Override // android.view.animation.Animation.AnimationListener
                        public final void onAnimationRepeat(Animation animation) {
                        }

                        @Override // android.view.animation.Animation.AnimationListener
                        public final void onAnimationStart(Animation animation) {
                            IMomentCameraImCallback callback = this.a.getCallback();
                            if (callback != null) {
                                callback.randomAnim(true);
                            }
                        }

                        @Override // android.view.animation.Animation.AnimationListener
                        public final void onAnimationEnd(Animation animation) {
                            View viewLIZ = this.a.z.LIZ();
                            if (viewLIZ != null) {
                                viewLIZ.setEnabled(false);
                            }
                            View viewLIZIZ = this.a.z.LIZIZ();
                            if (viewLIZIZ != null) {
                                viewLIZIZ.setEnabled(false);
                            }
                        }
                    });
                }
                RotateAnimation rotateAnimation2 = new RotateAnimation(0.0f, 360.0f, 1, 0.5f, 1, 0.5f);
                this.f13784O = rotateAnimation2;
                rotateAnimation2.setDuration(1000L);
                RotateAnimation rotateAnimation3 = this.f13784O;
                if (rotateAnimation3 != null) {
                    rotateAnimation3.setFillAfter(true);
                }
                RotateAnimation rotateAnimation4 = this.f13784O;
                if (rotateAnimation4 != null) {
                    rotateAnimation4.setInterpolator(new LinearInterpolator());
                }
                RotateAnimation rotateAnimation5 = this.f13784O;
                if (rotateAnimation5 != null) {
                    rotateAnimation5.setRepeatMode(1);
                }
                RotateAnimation rotateAnimation6 = this.f13784O;
                if (rotateAnimation6 != null) {
                    rotateAnimation6.setRepeatCount(-1);
                }
                ImageView imageViewLIZJ3 = this.z.LIZJ();
                if (imageViewLIZJ3 != null) {
                    imageViewLIZJ3.startAnimation(this.f13784O);
                }
                View viewLIZ = this.z.LIZ();
                if (viewLIZ != null) {
                    viewLIZ.startAnimation(this.N);
                }
                View viewLIZIZ = this.z.LIZIZ();
                if (viewLIZIZ != null) {
                    viewLIZIZ.startAnimation(this.N);
                }
            }
        }
    }

    public final void LJIJJLI(ExchangeLocationModel exchangeLocationModel) {
        MutableLiveData<Integer> mutableLiveData;
        Bitmap locationSnapshot;
        String publishTitle;
        AnimatorSet animatorSet;
        C1771280w5L c1771280w5L;
        MutableLiveData<Integer> mutableLiveData2;
        if (exchangeLocationModel != null && (locationSnapshot = exchangeLocationModel.getLocationSnapshot()) != null) {
            TextView tvTipsPrefix = getTvTipsPrefix();
            IMomentCameraImCallback iMomentCameraImCallback = this.a;
            if (iMomentCameraImCallback == null || (publishTitle = iMomentCameraImCallback.getPublishTitle(this.I, true)) == null) {
                publishTitle = "";
            }
            tvTipsPrefix.setText(publishTitle);
            TextView textView = this.x;
            if (textView != null) {
                textView.setText(exchangeLocationModel.getPoiName());
            }
            SimpleDraweeView simpleDraweeView = this.w;
            if (simpleDraweeView != null) {
                simpleDraweeView.setImageURI(exchangeLocationModel.getAvatarUrl());
            }
            SimpleDraweeView simpleDraweeView2 = this.w;
            ObjectAnimator objectAnimatorOfFloat = null;
            if (simpleDraweeView2 == null) {
                animatorSet = null;
            } else {
                simpleDraweeView2.setPivotX(UIUtils.dip2Px(simpleDraweeView2.getContext(), 100.21f) / 2.0f);
                simpleDraweeView2.setPivotY(UIUtils.dip2Px(simpleDraweeView2.getContext(), 113.0f));
                ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(simpleDraweeView2, "scaleX", 0.0f, 1.0f);
                ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(simpleDraweeView2, "scaleY", 0.0f, 1.0f);
                animatorSet = new AnimatorSet();
                animatorSet.setDuration(650L);
                animatorSet.setInterpolator(new Interpolator() { // from class: X.0w5g
                    @Override // android.animation.TimeInterpolator
                    public final float getInterpolation(float f) {
                        if (f == 0.0f) {
                            return 0.0f;
                        }
                        if (f == 1.0f) {
                            return 1.0f;
                        }
                        return 1.0f + ((float) (Math.pow(2.0d, f * (-10.0d)) * Math.sin(((f * 10) - 0.75d) * 0.20943951023931953d)));
                    }
                });
                animatorSet.playTogether(objectAnimatorOfFloat2, objectAnimatorOfFloat3);
            }
            ViewGroup viewGroup = this.y;
            if (viewGroup != null) {
                objectAnimatorOfFloat = ObjectAnimator.ofFloat(viewGroup, "alpha", 0.0f, 1.0f);
                objectAnimatorOfFloat.setDuration(350L);
                objectAnimatorOfFloat.setInterpolator(new Interpolator() { // from class: X.0w5h
                    @Override // android.animation.TimeInterpolator
                    public final float getInterpolation(float f) {
                        return 1 - ((float) Math.pow(1.0d - f, 3.0d));
                    }
                });
            }
            if (animatorSet != null) {
                if (objectAnimatorOfFloat != null) {
                    animatorSet.playTogether(objectAnimatorOfFloat);
                }
                TimonTransmit.android_animation_Animator_addListener(animatorSet, new Animator.AnimatorListener() { // from class: X.0w5c
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationCancel(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationRepeat(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationStart(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        SimpleDraweeView simpleDraweeView3 = this.a.w;
                        if (simpleDraweeView3 != null) {
                            C1772870w7u.LJIIL(simpleDraweeView3);
                        }
                        ViewGroup viewGroup2 = this.a.y;
                        if (viewGroup2 != null) {
                            C1772870w7u.LJIIL(viewGroup2);
                        }
                    }
                });
                animatorSet.start();
            }
            MomentPublishViewModel momentPublishViewModel = this.E;
            if (momentPublishViewModel != null) {
                MomentShootInfo momentShootInfo = new MomentShootInfo();
                momentShootInfo.setPhotoBitmap(locationSnapshot);
                momentShootInfo.setOriginPhotoBitmap(locationSnapshot);
                momentShootInfo.setSourceType(PublishMediaType.CONTENT_TYPE_LOCATION);
                momentShootInfo.setVideoType(25);
                momentShootInfo.setExchangeLocationModel(exchangeLocationModel);
                momentPublishViewModel.d = momentShootInfo;
            }
            LJFF(locationSnapshot, "");
            IMLocationConstraintLayout iMLocationConstraintLayout = this.v;
            if (iMLocationConstraintLayout != null) {
                iMLocationConstraintLayout.setWillNotDraw(true);
                iMLocationConstraintLayout.a = false;
                iMLocationConstraintLayout.H1();
                iMLocationConstraintLayout.invalidate();
            }
            if (((Boolean) ABIMMapDestroyFixSetting.LIZ.getValue()).booleanValue() && (c1771280w5L = this.F) != null && (mutableLiveData2 = c1771280w5L.a) != null) {
                mutableLiveData2.setValue(2);
                return;
            }
            return;
        }
        C1771280w5L c1771280w5L2 = this.F;
        if (c1771280w5L2 != null && (mutableLiveData = c1771280w5L2.a) != null) {
            mutableLiveData.setValue(3);
        }
    }

    @Override // X.InterfaceC1771070w50
    public final void LJI(boolean z, MomentShootInfo shootInfo) throws JSONException {
        Intrinsics.checkNotNullParameter(shootInfo, "shootInfo");
        SurfaceView ivPublishPreviewSurface = getIvPublishPreviewSurface();
        if (ivPublishPreviewSurface != null) {
            C1772870w7u.LIZJ(ivPublishPreviewSurface);
        }
        Bitmap photoBitmap = shootInfo.getPhotoBitmap();
        if (photoBitmap != null) {
            getIvPhotoEditPreview().setVisibility(4);
            SimpleDraweeView ivPublishPreview = getIvPublishPreview();
            if (ivPublishPreview != null) {
                C1772870w7u.LJIIL(ivPublishPreview);
            }
            getIvPublishPreview().setImageBitmap(photoBitmap);
        }
        MomentPublishViewModel momentPublishViewModel = this.E;
        if (momentPublishViewModel != null) {
            momentPublishViewModel.bl1(z, shootInfo);
        }
        LJJIIJ();
    }

    public final void LJIILL(boolean z, boolean z2) {
        ImageView imageView;
        if (this.T) {
            View viewLIZ = this.z.LIZ();
            if (viewLIZ != null) {
                viewLIZ.clearAnimation();
            }
            if (!z2) {
                return;
            }
            View viewLIZ2 = this.z.LIZ();
            if (viewLIZ2 != null) {
                viewLIZ2.setEnabled(true);
            }
            if (z) {
                View viewLIZ3 = this.z.LIZ();
                if (viewLIZ3 != null) {
                    TimonTransmit.android_view_View_post(viewLIZ3, new Runnable() { // from class: X.0w5f
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            ImageView imageView2;
                            View viewLIZ4 = this.a.z.LIZ();
                            if ((viewLIZ4 instanceof ImageView) && (imageView2 = (ImageView) viewLIZ4) != null) {
                                imageView2.setImageResource(R.drawable.im_random_change_pic);
                            }
                        }
                    });
                    return;
                }
                return;
            }
            View viewLIZ4 = this.z.LIZ();
            if (!(viewLIZ4 instanceof ImageView) || (imageView = (ImageView) viewLIZ4) == null) {
                return;
            }
            imageView.setImageResource(R.drawable.im_random_change_pic);
        }
    }

    public final void LJIIZILJ(PublishMediaType publishMediaType, boolean z) {
        if (publishMediaType == null) {
            C1771850w6G.LJII("mediaType is null when handleSendMedia!");
            return;
        }
        int i = C1771020w4v.LIZIZ[publishMediaType.ordinal()];
        if (i != 1) {
            if (i != 3) {
                if (i != 5) {
                    if (i != 6) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("mediaType->");
                        sb.append(publishMediaType);
                        sb.append(" is illegal when handleSendMedia!");
                        C1771850w6G.LJII(StringBuilderCache.release(sb));
                        return;
                    }
                    MomentPublishViewModel momentPublishViewModel = this.E;
                    if (momentPublishViewModel == null) {
                        return;
                    }
                    momentPublishViewModel.el1(this.a);
                    return;
                }
            } else {
                PinchImageView ivPhotoEditPreview = getIvPhotoEditPreview();
                if (ivPhotoEditPreview == null) {
                    return;
                }
                ivPhotoEditPreview.LJIIIIZZ(new ALambdaS103S0110000_35(this, z, 2), AFLambdaS393S0000000_35.get$arr$(75));
                return;
            }
        }
        MomentPublishViewModel momentPublishViewModel2 = this.E;
        if (momentPublishViewModel2 == null) {
            return;
        }
        momentPublishViewModel2.fl1(this.a, z);
    }

    @Override // X.InterfaceC1771070w50
    public final void LJII(MomentCameraRatio ratio, int i) {
        ImageView imageView;
        ImageView imageView2;
        View bottomView;
        Boolean bool;
        ImageView imageViewLIZJ;
        Intrinsics.checkNotNullParameter(ratio, "ratio");
        InterfaceC1771430w5a interfaceC1771430w5a = this.k;
        if (interfaceC1771430w5a != null) {
            interfaceC1771430w5a.setVisibility(0);
        }
        IMomentCameraImCallback iMomentCameraImCallback = this.a;
        Object value = null;
        if (iMomentCameraImCallback != null) {
            value = iMomentCameraImCallback.getValue("im_support_choose_send_more");
        }
        if ((value instanceof Boolean) && (bool = (Boolean) value) != null && bool.booleanValue() && (imageViewLIZJ = this.z.LIZJ()) != null) {
            TimonTransmit.android_view_View_post(imageViewLIZJ, new Runnable() { // from class: X.0w5X
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    PublishMediaType sourceType;
                    MomentShootInfo momentShootInfo;
                    this.a.LJIILLIIL(false);
                    ImPublishView imPublishView = this.a;
                    MomentPublishViewModel viewModel = imPublishView.getViewModel();
                    if (viewModel != null && (momentShootInfo = viewModel.d) != null) {
                        sourceType = momentShootInfo.getSourceType();
                    } else {
                        sourceType = null;
                    }
                    imPublishView.LJIIZILJ(sourceType, false);
                }
            });
        }
        if (getBottomContainer().getChildCount() <= 0) {
            IMomentCameraImCallback iMomentCameraImCallback2 = this.a;
            if (iMomentCameraImCallback2 != null && (bottomView = iMomentCameraImCallback2.getBottomView(3)) != null) {
                getBottomContainer().addView(bottomView);
            }
            IMomentCameraImCallback iMomentCameraImCallback3 = this.a;
            if (iMomentCameraImCallback3 != null && Intrinsics.areEqual(iMomentCameraImCallback3.getValue("im_support_choose_send_more"), Boolean.TRUE)) {
                this.z.LIZ.setVisibility(4);
                getBottomContainer().setVisibility(4);
                TimonTransmit.android_view_View_post(this.z.LIZ, new Runnable() { // from class: X.0w5i
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.LJIIL();
                    }
                });
            }
        }
        if (this.U) {
            View viewLIZ = this.z.LIZ();
            if (viewLIZ != null) {
                C1772870w7u.LIZ(viewLIZ);
                C1772870w7u.LJI(viewLIZ, new ImPublishView$initBtnDeleteAction$1$1(this, i, viewLIZ));
            }
            if (i == 2) {
                if (this.T) {
                    View viewLIZ2 = this.z.LIZ();
                    if ((viewLIZ2 instanceof ImageView) && (imageView2 = (ImageView) viewLIZ2) != null) {
                        imageView2.setImageResource(R.drawable.im_random_change_pic);
                        return;
                    }
                    return;
                }
                return;
            }
            View viewLIZ3 = this.z.LIZ();
            if (!(viewLIZ3 instanceof ImageView) || (imageView = (ImageView) viewLIZ3) == null) {
                return;
            }
            imageView.setImageResource(R.drawable.__res_0x7f081d3b);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0181  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x01cf  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0203  */
    @Override // X.InterfaceC1771070w50
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJFF(android.graphics.Bitmap r22, java.lang.String r23) {
        /*
            Method dump skipped, instructions count: 525
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.closefriends.camera.ui.imcamera.ImPublishView.LJFF(android.graphics.Bitmap, java.lang.String):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImPublishView(Context context, IMomentCameraImCallback iMomentCameraImCallback, int i) {
        int i2;
        boolean z;
        boolean zBooleanValue;
        ConstraintLayout.LayoutParams layoutParams;
        ImageView imageView;
        Boolean bool;
        String publishTitle$default;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = iMomentCameraImCallback;
        this.b = i;
        this.c = new LinkedHashMap();
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS866S0100000_35(this, 347));
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS866S0100000_35(this, 351));
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS866S0100000_35(this, 350));
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS866S0100000_35(this, 356));
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS866S0100000_35(this, 355));
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS866S0100000_35(this, 352));
        this.l = LazyKt__LazyJVMKt.lazy(new ALambdaS866S0100000_35(this, 362));
        this.f13785m = LazyKt__LazyJVMKt.lazy(new ALambdaS866S0100000_35(this, 357));
        this.n = LazyKt__LazyJVMKt.lazy(new ALambdaS866S0100000_35(this, 348));
        this.o = LazyKt__LazyJVMKt.lazy(new ALambdaS866S0100000_35(this, 349));
        this.p = LazyKt__LazyJVMKt.lazy(new ALambdaS866S0100000_35(this, 361));
        this.q = LazyKt__LazyJVMKt.lazy(new ALambdaS866S0100000_35(this, 363));
        this.r = LazyKt__LazyJVMKt.lazy(new ALambdaS866S0100000_35(this, 343));
        this.f13786t = LazyKt__LazyJVMKt.lazy(new ALambdaS866S0100000_35(this, 354));
        this.u = LazyKt__LazyJVMKt.lazy(new ALambdaS866S0100000_35(this, 353));
        String str = "";
        this.B = "";
        this.K = LazyKt__LazyJVMKt.lazy(new ALambdaS866S0100000_35(this, 345));
        View.inflate(context, R.layout.__res_0x7f0d1043, this);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.y_w_res_0x7f0aa4e9);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        PublishBottomActionLayout publishBottomActionLayout = new PublishBottomActionLayout(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        this.z = publishBottomActionLayout;
        View view = publishBottomActionLayout.LIZ;
        Intrinsics.checkNotNullParameter(view, "<this>");
        ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
        if ((layoutParams2 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams2) != null) {
            i2 = marginLayoutParams.topMargin;
        } else {
            i2 = 0;
        }
        this.A = Integer.valueOf(i2);
        if (this.b == 3) {
            z = true;
        } else {
            z = false;
        }
        this.I = z;
        LJIJ();
        CloseUtils.LJIIIIZZ((RoundedFrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.iw2));
        ThreadExtensionKt.LIZLLL(0L, new ALambdaS866S0100000_35(this, 341));
        SimpleDraweeView photoEditHintAnimationView = getPhotoEditHintAnimationView();
        PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setUri("http://p6-social-nearby.byteimg.com/tos-cn-i-i8dyor1tzj/48e87a4e3349d050d267566a73c48167.webp~tplv-i8dyor1tzj-1.image");
        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setAutoPlayAnimations(true);
        photoEditHintAnimationView.setController(pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build());
        getTvTipsPrefix().setText((iMomentCameraImCallback == null || (publishTitle$default = IMomentCameraImCallback.DefaultImpls.getPublishTitle$default(iMomentCameraImCallback, this.I, false, 2, null)) == null) ? "" : publishTitle$default);
        if (C706770RhA.LJI(context) / C706770RhA.LJIIIZ(context) <= 1.8f) {
            getTvTipsPrefix().setVisibility(8);
        }
        Object value = iMomentCameraImCallback != null ? iMomentCameraImCallback.getValue("random_experiment_value") : null;
        if ((value instanceof Boolean) && (bool = (Boolean) value) != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = false;
        }
        this.T = zBooleanValue;
        if (zBooleanValue && !this.U) {
            View viewLIZ = publishBottomActionLayout.LIZ();
            if ((viewLIZ instanceof ImageView) && (imageView = (ImageView) viewLIZ) != null) {
                imageView.setImageResource(R.drawable.im_random_change_pic);
            }
        }
        ImageView imageViewLIZJ = publishBottomActionLayout.LIZJ();
        if (imageViewLIZJ != null) {
            imageViewLIZJ.setImageResource(R.drawable.__res_0x7f081d41);
        }
        int i3 = C1771020w4v.LIZ[MomentCameraRatio.One2One.ordinal()];
        if (i3 != 1) {
            if (i3 != 2) {
                if (i3 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
            } else {
                str = "w,4:3";
            }
        } else {
            str = "w,1:1";
        }
        if (str.length() > 0) {
            ViewGroup.LayoutParams layoutParams3 = LJIIJJI(R.id.iw2).getLayoutParams();
            if ((layoutParams3 instanceof ConstraintLayout.LayoutParams) && (layoutParams = (ConstraintLayout.LayoutParams) layoutParams3) != null) {
                layoutParams.dimensionRatio = str;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(LJIIJJI(R.id.iw2), layoutParams);
            }
        }
        this.S = LazyKt__LazyJVMKt.lazy(new ALambdaS866S0100000_35(context, 342));
        this.U = ((Boolean) ABIMRandomBtnFixSetting.LIZ.getValue()).booleanValue();
    }
}
