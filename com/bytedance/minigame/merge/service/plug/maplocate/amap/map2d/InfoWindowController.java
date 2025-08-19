package com.bytedance.minigame.merge.service.plug.maplocate.amap.map2d;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.amap.api.maps2d.AMap;
import com.amap.api.maps2d.model.LatLng;
import com.amap.api.maps2d.model.Marker;
import com.byted.mgl.merge.service.model.BdpCubicBezierInterpolator;
import com.bytedance.bdp.bdpbase.util.UIUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import t.TimonTransmit;

/* loaded from: classes30.dex */
public class InfoWindowController implements AMap.InfoWindowAdapter, AMap.OnMarkerClickListener, AMap.OnMapClickListener {
    public AnimatorSet dismissAnimatorSet;
    public Context mContext;
    public TextView mInfoWindowView;
    public Marker mLastClickedMarker;
    public AnimatorSet showAnimatorSet;

    @Override // com.amap.api.maps2d.AMap.InfoWindowAdapter
    public View getInfoContents(Marker marker) {
        return null;
    }

    private void initInfoWindowView() {
        TextView textView = new TextView(this.mContext);
        this.mInfoWindowView = textView;
        textView.setMaxLines(3);
        this.mInfoWindowView.setTextSize(12.0f);
        this.mInfoWindowView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#222222"));
        this.mInfoWindowView.setEllipsize(TextUtils.TruncateAt.END);
        this.mInfoWindowView.setMaxWidth((int) UIUtils.dip2Px(this.mContext, 164.0f));
        this.mInfoWindowView.setGravity(17);
        this.mInfoWindowView.setBackgroundResource(R.drawable.__res_0x7f0809aa);
        ObjectAnimator duration = ObjectAnimator.ofFloat(this.mInfoWindowView, "translationY", 0.0f, -10.0f).setDuration(300L);
        ObjectAnimator duration2 = ObjectAnimator.ofFloat(this.mInfoWindowView, "alpha", 0.0f, 1.0f).setDuration(300L);
        AnimatorSet animatorSet = new AnimatorSet();
        this.showAnimatorSet = animatorSet;
        animatorSet.setInterpolator(new BdpCubicBezierInterpolator(0.39d, 0.57d, 0.56d, 1.0d));
        this.showAnimatorSet.play(duration).with(duration2);
        ObjectAnimator duration3 = ObjectAnimator.ofFloat(this.mInfoWindowView, "alpha", 1.0f, 0.0f).setDuration(300L);
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.dismissAnimatorSet = animatorSet2;
        animatorSet2.play(duration3);
        this.dismissAnimatorSet.setInterpolator(new BdpCubicBezierInterpolator(0.39d, 0.57d, 0.56d, 1.0d));
    }

    public InfoWindowController(Context context) {
        this.mContext = context;
        initInfoWindowView();
    }

    @Override // com.amap.api.maps2d.AMap.InfoWindowAdapter
    public View getInfoWindow(Marker marker) {
        this.mInfoWindowView.setText(marker.getTitle());
        return this.mInfoWindowView;
    }

    @Override // com.amap.api.maps2d.AMap.OnMapClickListener
    public void onMapClick(LatLng latLng) {
        if (this.mLastClickedMarker != null) {
            this.dismissAnimatorSet.removeAllListeners();
            TimonTransmit.android_animation_Animator_addListener(this.dismissAnimatorSet, new AnimatorListenerAdapter() { // from class: com.bytedance.minigame.merge.service.plug.maplocate.amap.map2d.InfoWindowController.3
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    super.onAnimationEnd(animator);
                    InfoWindowController.this.mLastClickedMarker.hideInfoWindow();
                }
            });
            this.dismissAnimatorSet.start();
        }
    }

    @Override // com.amap.api.maps2d.AMap.OnMarkerClickListener
    public boolean onMarkerClick(final Marker marker) {
        if (TextUtils.isEmpty(marker.getTitle())) {
            return true;
        }
        if (marker.isInfoWindowShown()) {
            this.dismissAnimatorSet.removeAllListeners();
            TimonTransmit.android_animation_Animator_addListener(this.dismissAnimatorSet, new AnimatorListenerAdapter() { // from class: com.bytedance.minigame.merge.service.plug.maplocate.amap.map2d.InfoWindowController.1
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    super.onAnimationEnd(animator);
                    marker.hideInfoWindow();
                    InfoWindowController.this.mLastClickedMarker = marker;
                }
            });
            this.dismissAnimatorSet.start();
            return true;
        }
        if (!this.mInfoWindowView.isShown()) {
            marker.showInfoWindow();
            this.showAnimatorSet.start();
            this.mLastClickedMarker = marker;
            return true;
        }
        this.dismissAnimatorSet.removeAllListeners();
        TimonTransmit.android_animation_Animator_addListener(this.dismissAnimatorSet, new AnimatorListenerAdapter() { // from class: com.bytedance.minigame.merge.service.plug.maplocate.amap.map2d.InfoWindowController.2
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                super.onAnimationEnd(animator);
                if (TextUtils.isEmpty(marker.getTitle())) {
                    Marker marker2 = InfoWindowController.this.mLastClickedMarker;
                    if (marker2 != null) {
                        marker2.hideInfoWindow();
                    }
                } else {
                    marker.showInfoWindow();
                    InfoWindowController.this.showAnimatorSet.start();
                }
                InfoWindowController.this.mLastClickedMarker = marker;
            }
        });
        this.dismissAnimatorSet.start();
        return true;
    }
}
