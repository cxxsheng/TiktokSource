package com.ss.android.ugc.closefriends.camera.shoot.album;

import X.C1770980w4r;
import X.C1771140w57;
import X.C1771160w59;
import X.C1772870w7u;
import X.C1795780wir;
import X.InterfaceC1771610w5s;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.OvalShape;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.facebook.drawee.controller.BaseControllerListener;
import com.facebook.drawee.generic.RoundingParams;
import com.facebook.imagepipeline.image.ImageInfo;
import com.facebook.imagepipeline.request.Postprocessor;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.services.camera.MomentCameraRatio;
import com.ss.android.ugc.aweme.services.social.closefriends.MomentPageStage;
import com.ss.android.ugc.aweme.views.CircleDraweeView;
import com.ss.android.ugc.closefriends.camera.shoot.MomentShootViewModel;
import com.ss.android.ugc.closefriends.camera.shoot.album.MomentAlbumWidget;
import com.ss.android.ugc.closefriends.camera.viewmodel.MomentCameraStageViewModel;
import com.ss.android.ugc.tools.image.AVFrescoHelper;
import com.ss.android.ugc.tools.utils.FileAdapterUtils;
import com.ss.android.ugc.tools.utils.UIUtils;
import java.util.Calendar;
import java.util.Date;
import kotlin.jvm.internal.ALambdaS258S0300000_35;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes30.dex */
public class MomentAlbumWidget implements ByteXGenericLifecycleObserver {
    public static final /* synthetic */ int g = 0;
    public CircleDraweeView a;
    public Context b;
    public String c;
    public MomentCameraStageViewModel d;
    public MomentShootViewModel e;
    public boolean f;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_RESUME) {
            onResume();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public final void onResume() throws Resources.NotFoundException {
        MomentPageStage momentPageStage;
        MomentCameraStageViewModel momentCameraStageViewModel = this.d;
        if (momentCameraStageViewModel != null) {
            momentPageStage = momentCameraStageViewModel.b;
        } else {
            momentPageStage = null;
        }
        if (momentPageStage == MomentPageStage.SHOOT) {
            LIZLLL();
        }
        this.f = false;
    }

    public void LIZLLL() throws Resources.NotFoundException {
        final CircleDraweeView circleDraweeView;
        final Context context = this.b;
        if (context != null && (circleDraweeView = this.a) != null && !Intrinsics.areEqual((Object) null, this.c)) {
            this.c = null;
            CircleDraweeView circleDraweeView2 = this.a;
            if (circleDraweeView2 != null) {
                circleDraweeView2.setBackground(null);
            }
            Animation animationLoadAnimation = AnimationUtils.loadAnimation(context, R.anim.__res_0x7f01014e);
            final Animation animationLoadAnimation2 = AnimationUtils.loadAnimation(context, R.anim.__res_0x7f01014d);
            animationLoadAnimation.setAnimationListener(new Animation.AnimationListener() { // from class: X.0w5u
                public final /* synthetic */ String a = null;

                @Override // android.view.animation.Animation.AnimationListener
                public final void onAnimationRepeat(Animation animation) {
                }

                @Override // android.view.animation.Animation.AnimationListener
                public final void onAnimationStart(Animation animation) {
                }

                @Override // android.view.animation.Animation.AnimationListener
                public final void onAnimationEnd(Animation animation) {
                    String str = this.a;
                    if (str != null && str.length() != 0) {
                        CircleDraweeView circleDraweeView3 = this.b.a;
                        if (circleDraweeView3 != null) {
                            C1772870w7u.LJIIIZ(circleDraweeView3, MathKt__MathJVMKt.roundToInt(UIUtils.dip2Px(context, 50.0f)));
                        }
                        CircleDraweeView circleDraweeView4 = this.b.a;
                        if (circleDraweeView4 != null) {
                            C1772870w7u.LJIIJJI(circleDraweeView4, MathKt__MathJVMKt.roundToInt(UIUtils.dip2Px(context, 50.0f)));
                        }
                        final MomentAlbumWidget momentAlbumWidget = this.b;
                        CircleDraweeView circleDraweeView5 = momentAlbumWidget.a;
                        if (circleDraweeView5 != null) {
                            Context context2 = context;
                            String str2 = this.a;
                            final ImageView imageView = circleDraweeView;
                            final Animation animation2 = animationLoadAnimation2;
                            RoundingParams roundingParams = circleDraweeView5.getHierarchy().getRoundingParams();
                            if (roundingParams != null) {
                                roundingParams.setCornersRadius(UIUtils.dip2Px(context2, 12.0f));
                            }
                            AVFrescoHelper.bindImage(circleDraweeView5, FileAdapterUtils.LJII(str2), MathKt__MathJVMKt.roundToInt(UIUtils.dip2Px(context2, 50.0f)), MathKt__MathJVMKt.roundToInt(UIUtils.dip2Px(context2, 50.0f)), (Postprocessor) null, Bitmap.Config.ARGB_8888, new BaseControllerListener<ImageInfo>() { // from class: X.0w5v
                                @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
                                public final void onFailure(String str3, Throwable th) {
                                    MomentAlbumWidget momentAlbumWidget2 = momentAlbumWidget;
                                    momentAlbumWidget2.LIZJ(momentAlbumWidget2.a);
                                    imageView.startAnimation(animation2);
                                }

                                @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
                                public final void onFinalImageSet(String str3, Object obj, Animatable animatable) {
                                    imageView.startAnimation(animation2);
                                }
                            });
                            return;
                        }
                        return;
                    }
                    MomentAlbumWidget momentAlbumWidget2 = this.b;
                    momentAlbumWidget2.LIZJ(momentAlbumWidget2.a);
                    circleDraweeView.startAnimation(animationLoadAnimation2);
                }
            });
            circleDraweeView.startAnimation(animationLoadAnimation);
        }
    }

    public final void LIZJ(CircleDraweeView circleDraweeView) {
        Context context;
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2;
        MomentCameraRatio momentCameraRatioBl1;
        if (circleDraweeView == null || (context = this.b) == null) {
            return;
        }
        C1772870w7u.LJIIIZ(circleDraweeView, MathKt__MathJVMKt.roundToInt(UIUtils.dip2Px(context, 56.0f)));
        C1772870w7u.LJIIJJI(circleDraweeView, MathKt__MathJVMKt.roundToInt(UIUtils.dip2Px(context, 56.0f)));
        circleDraweeView.setImageResource(R.drawable.__res_0x7f081ddd);
        ShapeDrawable shapeDrawable = new ShapeDrawable() { // from class: X.0hE2
            {
                new OvalShape();
            }
        };
        MomentShootViewModel momentShootViewModel = this.e;
        if (momentShootViewModel != null && (momentCameraRatioBl1 = momentShootViewModel.bl1()) != null && C1770980w4r.LIZ[momentCameraRatioBl1.ordinal()] == 1) {
            iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060183);
        } else {
            iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060080);
        }
        shapeDrawable.getPaint().setColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
        shapeDrawable.invalidateSelf();
        circleDraweeView.setBackground(shapeDrawable);
    }

    public void LIZIZ(Context context, Fragment fragment, boolean z) {
        if (context != null && fragment != null) {
            InterfaceC1771610w5s interfaceC1771610w5sLIZJ = C1795780wir.LIZ().LIZJ();
            InterfaceC1771610w5s interfaceC1771610w5sLIZJ2 = C1795780wir.LIZ().LIZJ();
            Calendar calendar = Calendar.getInstance();
            calendar.setTime(new Date());
            calendar.set(11, 5);
            calendar.set(12, 0);
            calendar.set(13, 0);
            interfaceC1771610w5sLIZJ.LIZLLL(fragment, interfaceC1771610w5sLIZJ2.LIZIZ(calendar.getTimeInMillis(), context, z, false));
        }
    }

    public void LIZ(ImageView imageView, Context context, Fragment fragment) {
        CircleDraweeView circleDraweeView;
        FragmentActivity fragmentActivity;
        FragmentActivity fragmentActivity2;
        if (context == null || fragment == null) {
            return;
        }
        MomentShootViewModel momentShootViewModelLIZ = null;
        if (imageView instanceof CircleDraweeView) {
            circleDraweeView = (CircleDraweeView) imageView;
        } else {
            circleDraweeView = null;
        }
        this.a = circleDraweeView;
        if (circleDraweeView != null) {
            RoundingParams roundingParams = new RoundingParams();
            Context context2 = circleDraweeView.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            roundingParams.setCornersRadius(UIUtils.dip2Px(context2, 4.0f));
            circleDraweeView.getHierarchy().setRoundingParams(roundingParams);
            circleDraweeView.getHierarchy().setPlaceholderImage(R.color.__res_0x7f060040);
            circleDraweeView.setContentDescription(context.getString(R.string.__res_0x7f112e25));
        }
        this.b = context;
        boolean z = context instanceof FragmentActivity;
        if (z) {
            fragmentActivity = (FragmentActivity) context;
        } else {
            fragmentActivity = null;
        }
        this.d = C1771160w59.LIZ(fragmentActivity);
        if (z && (fragmentActivity2 = (FragmentActivity) context) != null) {
            momentShootViewModelLIZ = C1771140w57.LIZ(fragmentActivity2);
        }
        this.e = momentShootViewModelLIZ;
        fragment.getLifecycle().addObserver(this);
        C1772870w7u.LJI(imageView, new ALambdaS258S0300000_35(this, fragment, context, 9));
    }
}
