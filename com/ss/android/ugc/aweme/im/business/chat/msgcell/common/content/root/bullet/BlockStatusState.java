package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.bullet;

import X.C05I4;
import android.graphics.drawable.Drawable;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class BlockStatusState extends C05I4 {
    public final Integer aweType;
    public final Function1<Integer, Unit> clickListener;
    public final Drawable drawable;
    public final boolean show;
    public final String text;

    public final BlockStatusState copy(Integer num, String str, Drawable drawable, boolean z, Function1<? super Integer, Unit> function1) {
        return new BlockStatusState(num, str, drawable, z, function1);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BlockStatusState)) {
            return false;
        }
        BlockStatusState blockStatusState = (BlockStatusState) obj;
        return Intrinsics.areEqual(this.aweType, blockStatusState.aweType) && Intrinsics.areEqual(this.text, blockStatusState.text) && Intrinsics.areEqual(this.drawable, blockStatusState.drawable) && this.show == blockStatusState.show && Intrinsics.areEqual(this.clickListener, blockStatusState.clickListener);
    }

    public int hashCode() {
        Integer num = this.aweType;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.text;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Drawable drawable = this.drawable;
        int iHashCode3 = (((iHashCode2 + (drawable == null ? 0 : drawable.hashCode())) * 31) + (this.show ? 1231 : 1237)) * 31;
        Function1<Integer, Unit> function1 = this.clickListener;
        return iHashCode3 + (function1 != null ? function1.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BlockStatusState(aweType=");
        sb.append(this.aweType);
        sb.append(", text=");
        sb.append(this.text);
        sb.append(", drawable=");
        sb.append(this.drawable);
        sb.append(", show=");
        sb.append(this.show);
        sb.append(", clickListener=");
        sb.append(this.clickListener);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer getAweType() {
        return this.aweType;
    }

    public final Function1<Integer, Unit> getClickListener() {
        return this.clickListener;
    }

    public final Drawable getDrawable() {
        return this.drawable;
    }

    public final boolean getShow() {
        return this.show;
    }

    public final String getText() {
        return this.text;
    }

    public BlockStatusState() {
        this(null, null, null, false, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public BlockStatusState(Integer num, String str, Drawable drawable, boolean z, Function1<? super Integer, Unit> function1) {
        this.aweType = num;
        this.text = str;
        this.drawable = drawable;
        this.show = z;
        this.clickListener = function1;
    }
}
