package com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.strangerbigcard;

import X.C05I4;
import android.graphics.drawable.Drawable;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class StrangerHomePageState extends C05I4 {
    public final Drawable backGroundDrawable;
    public final Function0<Unit> onClickListener;

    public final StrangerHomePageState copy(Function0<Unit> function0, Drawable drawable) {
        return new StrangerHomePageState(function0, drawable);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof StrangerHomePageState)) {
            return false;
        }
        StrangerHomePageState strangerHomePageState = (StrangerHomePageState) obj;
        return Intrinsics.areEqual(this.onClickListener, strangerHomePageState.onClickListener) && Intrinsics.areEqual(this.backGroundDrawable, strangerHomePageState.backGroundDrawable);
    }

    public int hashCode() {
        Function0<Unit> function0 = this.onClickListener;
        int iHashCode = (function0 == null ? 0 : function0.hashCode()) * 31;
        Drawable drawable = this.backGroundDrawable;
        return iHashCode + (drawable != null ? drawable.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("StrangerHomePageState(onClickListener=");
        sb.append(this.onClickListener);
        sb.append(", backGroundDrawable=");
        sb.append(this.backGroundDrawable);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Drawable getBackGroundDrawable() {
        return this.backGroundDrawable;
    }

    public final Function0<Unit> getOnClickListener() {
        return this.onClickListener;
    }

    public StrangerHomePageState() {
        this(null, null);
    }

    public StrangerHomePageState(Function0<Unit> function0, Drawable drawable) {
        this.onClickListener = function0;
        this.backGroundDrawable = drawable;
    }
}
