package com.ss.android.ugc.aweme.comment.keyboard.refactor.image;

import X.C0X0P;
import X.C1044620dBJ;
import X.C1052020dNF;
import X.C1055690dTA;
import X.C1056400dUJ;
import X.C1058730dY4;
import X.C1058750dY6;
import X.C10752042h;
import X.C840730Wrk;
import X.C842030Wtq;
import X.InterfaceC840750Wrm;
import Y.ACListenerS33S0200000_20;
import android.animation.AnimatorSet;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Message;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class ImageIconEntity extends C0X0P {
    public String LIZJ;
    public C10752042h LIZLLL;
    public AnimatorSet LJ;
    public Drawable LJFF;
    public final Lazy LJI = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 288));
    public final Lazy LJII = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 286));
    public final Lazy LJIIIIZZ = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 287));

    @Override // X.C0X0Q
    public final int LIZIZ() {
        return R.drawable.__res_0x7f082d36;
    }

    @Override // X.C0X0Q
    public final String LIZ() {
        return C1044620dBJ.LJJJJZ(R.string.__res_0x7f1109a0);
    }

    @Override // X.C0X0P
    public final void LJFF() {
        C842030Wtq c842030Wtq = C842030Wtq.LIZ;
        ImageIconEntity$onDestroy$1 imageIconEntity$onDestroy$1 = new ImageIconEntity$onDestroy$1(this);
        c842030Wtq.getClass();
        C842030Wtq.LIZLLL.remove(imageIconEntity$onDestroy$1);
    }

    public final Handler LJIIIIZZ() {
        return (Handler) this.LJI.getValue();
    }

    @Override // X.C0X0P
    public final void LJI() {
        if (LJIIJ(this.LIZIZ)) {
            QmiHandler.removeMessages2(LJIIIIZZ(), 100);
        }
    }

    public final void LJIIIZ() {
        ImageView imageView;
        Drawable drawable = this.LJFF;
        if (drawable != null) {
            View view = this.LIZ;
            if ((view instanceof ImageView) && (imageView = (ImageView) view) != null) {
                imageView.setImageDrawable(drawable);
            }
            this.LJFF = null;
        }
    }

    @Override // X.C0X0P
    public final void LJII() {
        if (LJIIJ(this.LIZIZ)) {
            C1055690dTA c1055690dTA = this.LIZIZ;
            if ((c1055690dTA == null || !Intrinsics.areEqual(c1055690dTA.v, Boolean.TRUE)) && !QmiHandler.hasMessages2(LJIIIIZZ(), 100)) {
                LJIIIIZZ().sendMessageDelayed(LJIIIIZZ().obtainMessage(100), PageSessionHandleDelay.DEFAULT);
            }
        }
    }

    @Override // X.C0X0Q
    public final View LIZJ(View rootView) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.iv_image);
    }

    @Override // X.C0X0P
    public final boolean LJ(C1055690dTA inputContext) {
        Intrinsics.checkNotNullParameter(inputContext, "inputContext");
        InterfaceC840750Wrm.LLZZZIL.getClass();
        InterfaceC840750Wrm interfaceC840750WrmLIZ = C840730Wrk.LIZ(inputContext);
        if (interfaceC840750WrmLIZ != null && interfaceC840750WrmLIZ.ZJ()) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x003c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJIIJ(X.C1055690dTA r5) {
        /*
            r4 = this;
            r3 = 0
            if (r5 == 0) goto L4c
            com.ss.android.ugc.aweme.comment.param.CommentPublishScene r1 = r5.r
        L5:
            com.ss.android.ugc.aweme.comment.param.CommentPublishScene r0 = com.ss.android.ugc.aweme.comment.param.CommentPublishScene.COMMENT_LIST
            r2 = 0
            if (r1 != r0) goto L4b
            com.ss.android.ugc.aweme.comment.root.CommentRoot<?> r0 = r5.d
            if (r0 == 0) goto L12
            java.lang.String r3 = X.C1052020dNF.LJIIJ(r0)
        L12:
            boolean r0 = com.ss.android.ugc.aweme.utils.StringUtilsKt.isNonNullOrEmpty(r3)
            if (r0 == 0) goto L4b
            X.0dTA r0 = r4.LIZIZ
            if (r0 == 0) goto L3c
            java.lang.Boolean r1 = r0.w
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L3c
            X.0Wtq r1 = X.C842030Wtq.LIZ
            X.0dTA r0 = r4.LIZIZ
            if (r0 == 0) goto L33
            com.ss.android.ugc.aweme.comment.root.CommentRoot<?> r0 = r0.d
            if (r0 == 0) goto L33
            X.C1052020dNF.LIZIZ(r0)
        L33:
            r1.getClass()
            boolean r0 = X.C842030Wtq.LIZLLL()
            if (r0 != 0) goto L4a
        L3c:
            X.0dTA r0 = r4.LIZIZ
            if (r0 == 0) goto L4b
            java.lang.Boolean r1 = r0.v
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L4b
        L4a:
            r2 = 1
        L4b:
            return r2
        L4c:
            r1 = r3
            goto L5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.comment.keyboard.refactor.image.ImageIconEntity.LJIIJ(X.0dTA):boolean");
    }

    @Override // X.C0X0P
    public final View LIZLLL(View rootView, C1055690dTA inputContext) {
        Video video;
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(inputContext, "inputContext");
        C10752042h c10752042h = this.LIZLLL;
        if (c10752042h != null) {
            return c10752042h;
        }
        View viewLIZLLL = super.LIZLLL(rootView, inputContext);
        if (LJIIJ(inputContext)) {
            Fragment fragment = inputContext.e;
            Intrinsics.checkNotNull(fragment);
            C1056400dUJ.LIZJ(C1058730dY4.class, fragment, (Observer) this.LJII.getValue());
            Fragment fragment2 = inputContext.e;
            Intrinsics.checkNotNull(fragment2);
            C1056400dUJ.LIZJ(C1058750dY6.class, fragment2, (Observer) this.LJIIIIZZ.getValue());
            UrlModel cover = null;
            if (!(viewLIZLLL instanceof ImageView)) {
                return null;
            }
            ImageView imageView = (ImageView) viewLIZLLL;
            if (imageView != null) {
                if (this.LIZLLL == null) {
                    Context context = viewLIZLLL.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    C10752042h c10752042h2 = new C10752042h(context);
                    this.LIZLLL = c10752042h2;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c10752042h2, new LinearLayout.LayoutParams(imageView.getLayoutParams()));
                    ViewExtensionsKt.LJIIIZ(imageView);
                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(imageView.getLayoutParams());
                    layoutParams.gravity = 17;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView, layoutParams);
                    ViewExtensionsKt.LJIIIIZZ(imageView);
                    C10752042h c10752042h3 = this.LIZLLL;
                    if (c10752042h3 != null) {
                        c10752042h3.addView(imageView);
                    }
                    C10752042h c10752042h4 = this.LIZLLL;
                    if (c10752042h4 != null) {
                        c10752042h4.a.add(new ACListenerS33S0200000_20(inputContext, this, 34));
                    }
                    C842030Wtq c842030Wtq = C842030Wtq.LIZ;
                    ImageIconEntity$getImageChallengeFlipContainerView$3 imageIconEntity$getImageChallengeFlipContainerView$3 = new ImageIconEntity$getImageChallengeFlipContainerView$3(this);
                    c842030Wtq.getClass();
                    C842030Wtq.LIZLLL.add(imageIconEntity$getImageChallengeFlipContainerView$3);
                    Aweme awemeLIZIZ = C1052020dNF.LIZIZ(inputContext.d);
                    if (awemeLIZIZ != null && (video = awemeLIZIZ.getVideo()) != null) {
                        cover = video.getCover();
                    }
                    this.LJ = C842030Wtq.LIZ(imageView, cover);
                    if (Intrinsics.areEqual(inputContext.v, Boolean.TRUE)) {
                        Handler handlerLJIIIIZZ = LJIIIIZZ();
                        Message messageObtainMessage = LJIIIIZZ().obtainMessage(101);
                        Intrinsics.checkNotNullExpressionValue(messageObtainMessage, "obtainMessage(...)");
                        if (!QmiHandler.hasMessages2(handlerLJIIIIZZ, messageObtainMessage.what)) {
                            handlerLJIIIIZZ.sendMessageDelayed(messageObtainMessage, 0L);
                        }
                    } else {
                        Handler handlerLJIIIIZZ2 = LJIIIIZZ();
                        Message messageObtainMessage2 = LJIIIIZZ().obtainMessage(100);
                        Intrinsics.checkNotNullExpressionValue(messageObtainMessage2, "obtainMessage(...)");
                        if (!QmiHandler.hasMessages2(handlerLJIIIIZZ2, messageObtainMessage2.what)) {
                            handlerLJIIIIZZ2.sendMessageDelayed(messageObtainMessage2, PageSessionHandleDelay.DEFAULT);
                        }
                    }
                    C10752042h c10752042h5 = this.LIZLLL;
                    if (c10752042h5 != null) {
                        ViewExtensionsKt.makeGone(c10752042h5);
                    }
                }
                return this.LIZLLL;
            }
            return imageView;
        }
        return viewLIZLLL;
    }
}
