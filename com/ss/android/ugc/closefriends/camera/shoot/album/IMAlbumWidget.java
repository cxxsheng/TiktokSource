package com.ss.android.ugc.closefriends.camera.shoot.album;

import X.C1771330w5Q;
import X.C1772870w7u;
import android.content.Context;
import android.view.animation.LinearInterpolator;
import android.view.animation.RotateAnimation;
import android.widget.ImageView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.views.CircleDraweeView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.closefriends.camera.ui.imcamera.RandomAnimViewModel;
import kotlin.jvm.internal.ALambdaS258S0300000_35;
import t.TimonTransmit;

/* loaded from: classes30.dex */
public final class IMAlbumWidget extends MomentAlbumWidget {
    public static final /* synthetic */ int k = 0;
    public boolean h;
    public RandomAnimViewModel i;
    public RotateAnimation j;

    @Override // com.ss.android.ugc.closefriends.camera.shoot.album.MomentAlbumWidget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.ss.android.ugc.closefriends.camera.shoot.album.MomentAlbumWidget
    public final void LIZLLL() {
        CircleDraweeView circleDraweeView = this.a;
        if (circleDraweeView != null) {
            circleDraweeView.setImageResource(R.drawable.im_random_change_pic);
        }
        LJ(false);
    }

    public final void LJ(boolean z) {
        RotateAnimation rotateAnimation = this.j;
        if (rotateAnimation != null) {
            rotateAnimation.cancel();
        }
        this.j = null;
        CircleDraweeView circleDraweeView = this.a;
        if (circleDraweeView != null) {
            circleDraweeView.setEnabled(true);
        }
        if (z) {
            CircleDraweeView circleDraweeView2 = this.a;
            if (circleDraweeView2 != null) {
                TimonTransmit.android_view_View_post(circleDraweeView2, new Runnable() { // from class: X.0w5q
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        CircleDraweeView circleDraweeView3 = this.a.a;
                        if (circleDraweeView3 != null) {
                            circleDraweeView3.setImageResource(R.drawable.im_random_change_pic);
                        }
                    }
                });
                return;
            }
            return;
        }
        CircleDraweeView circleDraweeView3 = this.a;
        if (circleDraweeView3 == null) {
            return;
        }
        circleDraweeView3.setImageResource(R.drawable.im_random_change_pic);
    }

    public final void LJFF(CircleDraweeView circleDraweeView) {
        if (circleDraweeView != null) {
            circleDraweeView.setEnabled(false);
            circleDraweeView.setImageResource(R.drawable.__res_0x7f081ded);
        }
        RotateAnimation rotateAnimation = new RotateAnimation(0.0f, 360.0f, 1, 0.5f, 1, 0.5f);
        this.j = rotateAnimation;
        rotateAnimation.setDuration(1000L);
        RotateAnimation rotateAnimation2 = this.j;
        if (rotateAnimation2 != null) {
            rotateAnimation2.setFillAfter(true);
        }
        RotateAnimation rotateAnimation3 = this.j;
        if (rotateAnimation3 != null) {
            rotateAnimation3.setInterpolator(new LinearInterpolator());
        }
        RotateAnimation rotateAnimation4 = this.j;
        if (rotateAnimation4 != null) {
            rotateAnimation4.setRepeatMode(1);
        }
        RotateAnimation rotateAnimation5 = this.j;
        if (rotateAnimation5 != null) {
            rotateAnimation5.setRepeatCount(-1);
        }
        if (circleDraweeView != null) {
            circleDraweeView.startAnimation(this.j);
        }
    }

    @Override // com.ss.android.ugc.closefriends.camera.shoot.album.MomentAlbumWidget
    public final void LIZ(ImageView imageView, Context context, Fragment fragment) {
        FragmentActivity fragmentActivity;
        super.LIZ(imageView, context, fragment);
        C1772870w7u.LJI(imageView, new ALambdaS258S0300000_35(this, context, fragment, 8));
        if (context instanceof FragmentActivity) {
            fragmentActivity = (FragmentActivity) context;
        } else {
            fragmentActivity = null;
        }
        this.i = C1771330w5Q.LIZ(fragmentActivity);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0027  */
    /* JADX WARN: Removed duplicated region for block: B:31:? A[RETURN, SYNTHETIC] */
    @Override // com.ss.android.ugc.closefriends.camera.shoot.album.MomentAlbumWidget
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(android.content.Context r5, androidx.fragment.app.Fragment r6, boolean r7) {
        /*
            r4 = this;
            if (r5 == 0) goto L31
            if (r6 == 0) goto L31
            boolean r0 = r4.h
            if (r0 == 0) goto L31
            com.ss.android.ugc.closefriends.camera.ui.imcamera.RandomAnimViewModel r0 = r4.i
            r2 = 1
            if (r0 == 0) goto L32
            boolean r0 = r0.Yk1()
            if (r0 != r2) goto L32
            com.ss.android.ugc.closefriends.camera.ui.imcamera.RandomAnimViewModel r0 = r4.i
            if (r0 == 0) goto L22
            androidx.lifecycle.MutableLiveData<java.lang.Integer> r1 = r0.g
            if (r1 == 0) goto L22
            java.lang.Integer r0 = java.lang.Integer.valueOf(r2)
            r1.setValue(r0)
        L22:
            r3 = 0
        L23:
            com.ss.android.ugc.closefriends.camera.ui.imcamera.RandomAnimViewModel r2 = r4.i
            if (r2 == 0) goto L31
            kotlin.jvm.internal.ALambdaS866S0100000_35 r1 = new kotlin.jvm.internal.ALambdaS866S0100000_35
            r0 = 321(0x141, float:4.5E-43)
            r1.<init>(r4, r0)
            r2.fl1(r5, r1, r3)
        L31:
            return
        L32:
            com.ss.android.ugc.closefriends.camera.ui.imcamera.RandomAnimViewModel r0 = r4.i
            if (r0 == 0) goto L4d
            boolean r0 = r0.j
            if (r0 != r2) goto L4d
            com.ss.android.ugc.aweme.views.CircleDraweeView r0 = r4.a
            r4.LJFF(r0)
            com.ss.android.ugc.closefriends.camera.ui.imcamera.RandomAnimViewModel r2 = r4.i
            if (r2 == 0) goto L22
            kotlin.jvm.internal.ALambdaS866S0100000_35 r1 = new kotlin.jvm.internal.ALambdaS866S0100000_35
            r0 = 319(0x13f, float:4.47E-43)
            r1.<init>(r4, r0)
            r2.k = r1
            goto L22
        L4d:
            kotlin.jvm.internal.ALambdaS866S0100000_35 r3 = new kotlin.jvm.internal.ALambdaS866S0100000_35
            r0 = 320(0x140, float:4.48E-43)
            r3.<init>(r4, r0)
            goto L23
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.closefriends.camera.shoot.album.IMAlbumWidget.LIZIZ(android.content.Context, androidx.fragment.app.Fragment, boolean):void");
    }
}
