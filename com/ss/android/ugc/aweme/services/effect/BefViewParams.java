package com.ss.android.ugc.aweme.services.effect;

import android.content.Context;
import android.view.ViewGroup;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class BefViewParams {
    public final Context context;
    public final double fps;
    public final int height;
    public final boolean isOpaque;
    public final ViewGroup.LayoutParams layoutParams;
    public final LifecycleOwner lifecycleOwner;
    public final IBefViewMessageListener messageListener;
    public final String stickerPath;
    public final int width;

    private Object[] getObjects() {
        return new Object[]{this.lifecycleOwner, this.context, this.stickerPath, this.layoutParams, this.messageListener, Double.valueOf(this.fps), Integer.valueOf(this.height), Integer.valueOf(this.width), Boolean.valueOf(this.isOpaque)};
    }

    public final BefViewParams copy(LifecycleOwner lifecycleOwner, Context context, String stickerPath, ViewGroup.LayoutParams layoutParams, IBefViewMessageListener messageListener, double d, int i, int i2, boolean z) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(stickerPath, "stickerPath");
        Intrinsics.checkNotNullParameter(layoutParams, "layoutParams");
        Intrinsics.checkNotNullParameter(messageListener, "messageListener");
        return new BefViewParams(lifecycleOwner, context, stickerPath, layoutParams, messageListener, d, i, i2, z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof BefViewParams) {
            return CheckNpe.checkEqual(((BefViewParams) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("BefViewParams:%s,%s,%s,%s,%s,%s,%s,%s,%s", getObjects());
    }

    public final Context getContext() {
        return this.context;
    }

    public final double getFps() {
        return this.fps;
    }

    public final int getHeight() {
        return this.height;
    }

    public final ViewGroup.LayoutParams getLayoutParams() {
        return this.layoutParams;
    }

    public final LifecycleOwner getLifecycleOwner() {
        return this.lifecycleOwner;
    }

    public final IBefViewMessageListener getMessageListener() {
        return this.messageListener;
    }

    public final String getStickerPath() {
        return this.stickerPath;
    }

    public final int getWidth() {
        return this.width;
    }

    public final boolean isOpaque() {
        return this.isOpaque;
    }

    public BefViewParams(LifecycleOwner lifecycleOwner, Context context, String stickerPath, ViewGroup.LayoutParams layoutParams, IBefViewMessageListener messageListener, double d, int i, int i2, boolean z) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(stickerPath, "stickerPath");
        Intrinsics.checkNotNullParameter(layoutParams, "layoutParams");
        Intrinsics.checkNotNullParameter(messageListener, "messageListener");
        this.lifecycleOwner = lifecycleOwner;
        this.context = context;
        this.stickerPath = stickerPath;
        this.layoutParams = layoutParams;
        this.messageListener = messageListener;
        this.fps = d;
        this.height = i;
        this.width = i2;
        this.isOpaque = z;
    }
}
