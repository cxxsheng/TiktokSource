package com.bytedance.ies.bullet.service.monitor.deviceperf;

import android.view.View;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class ScrollInfo {
    public final View LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;

    public final String getMScrollMonitorTag() {
        return this.LIZJ;
    }

    public final String getMTagName() {
        return this.LIZIZ;
    }

    public final View getMView() {
        return this.LIZ;
    }

    public final String getUrl() {
        return this.LIZLLL;
    }

    public final String toString() {
        String str = String.format("ViewInfo @%d view %s, name %s, monitor-name %s", Arrays.copyOf(new Object[]{Integer.valueOf(hashCode()), this.LIZ.getClass().getSimpleName(), this.LIZIZ, this.LIZJ}, 4));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    public ScrollInfo(View mView, String mTagName, String str, String url) {
        Intrinsics.checkNotNullParameter(mView, "mView");
        Intrinsics.checkNotNullParameter(mTagName, "mTagName");
        Intrinsics.checkNotNullParameter(url, "url");
        this.LIZ = mView;
        this.LIZIZ = mTagName;
        this.LIZJ = str;
        this.LIZLLL = url;
    }
}
