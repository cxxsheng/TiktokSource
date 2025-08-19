package com.bytedance.android.shopping.inflow.compat;

import X.C0D90;
import Y.AUListenerS194S0100000_7;
import android.animation.ValueAnimator;
import android.app.Dialog;
import android.os.Bundle;
import android.view.View;
import com.bytedance.android.shopping.api.IVideoPlayController;
import com.bytedance.android.shopping.api.IVideoZoomController;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import t.TimonTransmit;

/* loaded from: classes53.dex */
public abstract class VideoZoomableToggleBottomSheetFragment extends ToggleBottomSheetFragment {
    public static final C0D90 Companion = new Object() { // from class: X.0D90
    };
    public float curOffsetFactor;
    public ValueAnimator enterZoomVideoAnimator;
    public boolean hasShowEnterAnimation;
    public ValueAnimator outZoomVideoAnimator;
    public IVideoPlayController videoPlayController;
    public IVideoZoomController videoZoomController;

    @Override // com.bytedance.android.shopping.inflow.compat.ToggleBottomSheetFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/bytedance/android/shopping/inflow/compat/VideoZoomableToggleBottomSheetFragment";
    }

    @Override // com.bytedance.android.shopping.inflow.compat.ToggleBottomSheetFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "VideoZoomableToggleBottomSheetFragment";
    }

    public final IVideoPlayController getVideoPlayController() {
        return this.videoPlayController;
    }

    public final IVideoZoomController getVideoZoomController() {
        return this.videoZoomController;
    }

    public int getVideoZoomPeekHeight() {
        return getPeekHeight();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        startOutZoomVideoAnimation();
    }

    private final boolean isZoomVideoAnimatorRunning() {
        ValueAnimator valueAnimator = this.enterZoomVideoAnimator;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            return true;
        }
        ValueAnimator valueAnimator2 = this.outZoomVideoAnimator;
        if (valueAnimator2 != null && valueAnimator2.isRunning()) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.shopping.inflow.compat.ToggleBottomSheetFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        if (!this.hasShowEnterAnimation) {
            this.hasShowEnterAnimation = true;
            View view = getView();
            if (view != null) {
                TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0D8z
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.startEnterZoomVideoAnimation();
                    }
                });
            }
        }
    }

    public final void startEnterZoomVideoAnimation() {
        ValueAnimator valueAnimator = this.enterZoomVideoAnimator;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            return;
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(-1.0f, 0.0f);
        valueAnimatorOfFloat.setDuration(150L);
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS194S0100000_7(this, 12));
        this.enterZoomVideoAnimator = valueAnimatorOfFloat;
        valueAnimatorOfFloat.start();
    }

    public final void startOutZoomVideoAnimation() {
        ValueAnimator valueAnimator = this.outZoomVideoAnimator;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            return;
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(this.curOffsetFactor, -1.0f);
        valueAnimatorOfFloat.setDuration(150L);
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS194S0100000_7(this, 13));
        this.outZoomVideoAnimator = valueAnimatorOfFloat;
        valueAnimatorOfFloat.start();
    }

    public final void setVideoPlayController(IVideoPlayController iVideoPlayController) {
        this.videoPlayController = iVideoPlayController;
    }

    public final void setVideoZoomController(IVideoZoomController iVideoZoomController) {
        this.videoZoomController = iVideoZoomController;
    }

    @Override // com.bytedance.android.shopping.inflow.compat.ToggleBottomSheetFragment
    public void onOffset(float f) {
        super.onOffset(f);
        this.curOffsetFactor = f;
        if (!isZoomVideoAnimatorRunning()) {
            zoomVideo(f);
        }
    }

    @Override // com.bytedance.android.shopping.inflow.compat.ToggleBottomSheetFragment, androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        View viewFindViewById;
        super.onActivityCreated(bundle);
        Dialog dialog = getDialog();
        if (dialog != null && (viewFindViewById = dialog.findViewById(R.id.v9__res_0x7f0a9185)) != null) {
            viewFindViewById.setBackgroundColor(0);
        }
    }

    public void zoomVideo(float f) {
        int videoZoomPeekHeight = getVideoZoomPeekHeight();
        float fMin = Math.min(f, 0.0f);
        IVideoZoomController iVideoZoomController = this.videoZoomController;
        if (iVideoZoomController != null) {
            iVideoZoomController.zoomVideo((int) (videoZoomPeekHeight * (1 + fMin)), videoZoomPeekHeight);
        }
    }
}
