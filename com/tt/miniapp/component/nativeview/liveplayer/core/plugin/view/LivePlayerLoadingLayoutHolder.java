package com.tt.miniapp.component.nativeview.liveplayer.core.plugin.view;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.tt.miniapp.video.view.widget.RotateImageView;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class LivePlayerLoadingLayoutHolder {
    public final Context context;
    public RotateImageView mLoadingView;
    public View mRootView;

    public final Context getContext() {
        return this.context;
    }

    public final View getRootView() {
        return this.mRootView;
    }

    public final void showLoading(boolean z) {
        int i;
        RotateImageView rotateImageView = this.mLoadingView;
        if (z) {
            rotateImageView.startAnimation();
            i = 0;
        } else {
            rotateImageView.stopAnimation();
            i = 8;
        }
        rotateImageView.setVisibility(i);
    }

    public LivePlayerLoadingLayoutHolder(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d2507, (ViewGroup) null);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "from(context).inflate(R.…_lp_loading_layout, null)");
        this.mRootView = viewInflate;
        ViewGroup.LayoutParams layoutParams = viewInflate.getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new RelativeLayout.LayoutParams(-1, -1);
        } else {
            layoutParams.width = -1;
            layoutParams.height = -1;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.mRootView, layoutParams);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.mRootView, R.id.q4v);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "mRootView.findViewById(R…pp_m_lp_loading_progress)");
        this.mLoadingView = (RotateImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }
}
