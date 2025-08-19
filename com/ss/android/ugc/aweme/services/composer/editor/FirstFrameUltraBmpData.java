package com.ss.android.ugc.aweme.services.composer.editor;

import android.graphics.Bitmap;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class FirstFrameUltraBmpData {
    public final Bitmap bitmap;
    public final CtrlFirstFrameUltraBmpAction lastAction;

    public final FirstFrameUltraBmpData copy(CtrlFirstFrameUltraBmpAction lastAction, Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(lastAction, "lastAction");
        return new FirstFrameUltraBmpData(lastAction, bitmap);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FirstFrameUltraBmpData)) {
            return false;
        }
        FirstFrameUltraBmpData firstFrameUltraBmpData = (FirstFrameUltraBmpData) obj;
        return Intrinsics.areEqual(this.lastAction, firstFrameUltraBmpData.lastAction) && Intrinsics.areEqual(this.bitmap, firstFrameUltraBmpData.bitmap);
    }

    public int hashCode() {
        int iHashCode = this.lastAction.hashCode() * 31;
        Bitmap bitmap = this.bitmap;
        return iHashCode + (bitmap == null ? 0 : bitmap.hashCode());
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FirstFrameUltraBmpData(lastAction=");
        sb.append(this.lastAction);
        sb.append(", bitmap=");
        sb.append(this.bitmap);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Bitmap getBitmap() {
        return this.bitmap;
    }

    public final CtrlFirstFrameUltraBmpAction getLastAction() {
        return this.lastAction;
    }

    public FirstFrameUltraBmpData(CtrlFirstFrameUltraBmpAction lastAction, Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(lastAction, "lastAction");
        this.lastAction = lastAction;
        this.bitmap = bitmap;
    }
}
