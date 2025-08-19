package com.ss.android.ugc.aweme.share.utils;

import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class Wrapper {
    public final View target;

    public final View getTarget() {
        return this.target;
    }

    public final int getHeight() {
        return this.target.getLayoutParams().height;
    }

    public final int getWidth() {
        return this.target.getLayoutParams().width;
    }

    public Wrapper(View target) {
        Intrinsics.checkNotNullParameter(target, "target");
        this.target = target;
    }

    public final void setHeight(int i) {
        ViewGroup.LayoutParams layoutParams = this.target.getLayoutParams();
        layoutParams.height = i;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.target, layoutParams);
    }

    public final void setWidth(int i) {
        ViewGroup.LayoutParams layoutParams = this.target.getLayoutParams();
        layoutParams.width = i;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.target, layoutParams);
    }
}
