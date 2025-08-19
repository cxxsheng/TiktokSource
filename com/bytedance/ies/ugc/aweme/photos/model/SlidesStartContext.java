package com.bytedance.ies.ugc.aweme.photos.model;

import X.InterfaceC1662920tGZ;
import android.content.Context;
import android.os.Bundle;
import android.view.Surface;
import android.view.View;
import com.bytedance.ies.ugc.aweme.photos.model.SlidesDetailParamsProxy;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.video.IPlayerManager;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class SlidesStartContext {
    public final Context LIZ;
    public final Aweme LIZIZ;
    public final String LIZJ;
    public final SlidesDetailParamsProxy.Builder LIZLLL;
    public boolean LJ;
    public InterfaceC1662920tGZ LJFF;
    public IPlayerManager LJI;
    public Surface LJII;
    public View LJIIIIZZ;
    public View LJIIIZ;
    public Bundle LJIIJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SlidesStartContext)) {
            return false;
        }
        SlidesStartContext slidesStartContext = (SlidesStartContext) obj;
        return Intrinsics.areEqual(this.LIZ, slidesStartContext.LIZ) && Intrinsics.areEqual(this.LIZIZ, slidesStartContext.LIZIZ) && Intrinsics.areEqual(this.LIZJ, slidesStartContext.LIZJ) && Intrinsics.areEqual(this.LIZLLL, slidesStartContext.LIZLLL);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        Aweme aweme = this.LIZIZ;
        return ((((iHashCode + (aweme == null ? 0 : aweme.hashCode())) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SlidesStartContext(activityContext=");
        sb.append(this.LIZ);
        sb.append(", aweme=");
        sb.append(this.LIZIZ);
        sb.append(", eventType=");
        sb.append(this.LIZJ);
        sb.append(", paramBuilder=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final void setSurface(Surface surface) {
        this.LJII = surface;
    }

    public SlidesStartContext(Context activityContext, Aweme aweme, String eventType, SlidesDetailParamsProxy.Builder paramBuilder) {
        Intrinsics.checkNotNullParameter(activityContext, "activityContext");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(paramBuilder, "paramBuilder");
        this.LIZ = activityContext;
        this.LIZIZ = aweme;
        this.LIZJ = eventType;
        this.LIZLLL = paramBuilder;
    }
}
