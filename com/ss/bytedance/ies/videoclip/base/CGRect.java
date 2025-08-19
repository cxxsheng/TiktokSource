package com.ss.bytedance.ies.videoclip.base;

import android.graphics.PointF;
import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.Constants;

/* loaded from: classes8.dex */
public class CGRect implements Cloneable {
    public final PointF origin;
    public final CGSize size;

    public CGRect() {
        this.origin = new PointF();
        this.size = new CGSize();
    }

    /* renamed from: clone, reason: merged with bridge method [inline-methods] */
    public CGRect m1012clone() {
        PointF pointF = this.origin;
        float f = pointF.x;
        float f2 = pointF.y;
        CGSize cGSize = this.size;
        return new CGRect(f, f2, cGSize.width, cGSize.height);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[");
        sb.append(this.origin);
        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        sb.append(this.size);
        sb.append("]");
        return StringBuilderCache.release(sb);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        CGRect cGRect = (CGRect) obj;
        if (this.origin.equals(cGRect.origin) && this.size.equals(cGRect.size)) {
            return true;
        }
        return false;
    }

    public CGRect(PointF pointF, CGSize cGSize) {
        pointF = pointF == null ? new PointF() : pointF;
        cGSize = cGSize == null ? new CGSize() : cGSize;
        this.origin = pointF;
        this.size = cGSize;
    }

    public CGRect(float f, float f2, float f3, float f4) {
        this(new PointF(f, f2), new CGSize(f3, f4));
    }
}
