package com.ss.android.ugc.aweme.im.service.model;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class FloatingBarItemEvent {
    public final GeneralFloatingBar barModel;
    public final String cid;
    public final int opt;

    public final FloatingBarItemEvent copy(String str, int i, GeneralFloatingBar barModel) {
        Intrinsics.checkNotNullParameter(barModel, "barModel");
        return new FloatingBarItemEvent(str, i, barModel);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FloatingBarItemEvent)) {
            return false;
        }
        FloatingBarItemEvent floatingBarItemEvent = (FloatingBarItemEvent) obj;
        return Intrinsics.areEqual(this.cid, floatingBarItemEvent.cid) && this.opt == floatingBarItemEvent.opt && Intrinsics.areEqual(this.barModel, floatingBarItemEvent.barModel);
    }

    public int hashCode() {
        String str = this.cid;
        return ((((str == null ? 0 : str.hashCode()) * 31) + this.opt) * 31) + this.barModel.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FloatingBarItemEvent(cid=");
        sb.append(this.cid);
        sb.append(", opt=");
        sb.append(this.opt);
        sb.append(", barModel=");
        sb.append(this.barModel);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final GeneralFloatingBar getBarModel() {
        return this.barModel;
    }

    public final String getCid() {
        return this.cid;
    }

    public final int getOpt() {
        return this.opt;
    }

    public FloatingBarItemEvent(String str, int i, GeneralFloatingBar barModel) {
        Intrinsics.checkNotNullParameter(barModel, "barModel");
        this.cid = str;
        this.opt = i;
        this.barModel = barModel;
    }
}
