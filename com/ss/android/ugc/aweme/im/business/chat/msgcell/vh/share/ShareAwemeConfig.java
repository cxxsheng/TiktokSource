package com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.share;

import X.C1732680v55;
import android.content.Context;
import com.ss.android.ugc.aweme.im.zoom.ZoomUtils;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class ShareAwemeConfig {
    public static final C1732680v55 Companion = new Object() { // from class: X.0v55
    };
    public boolean autoPlay;
    public int borderRadius;
    public boolean enablePlayControl;
    public float height;
    public boolean isLoop;
    public boolean isMute;
    public boolean needResize;
    public boolean showMuteBtn;
    public boolean showTitle;
    public float width;

    public final boolean getAutoPlay() {
        return this.autoPlay;
    }

    public final int getBorderRadius() {
        return this.borderRadius;
    }

    public final boolean getEnablePlayControl() {
        return this.enablePlayControl;
    }

    public final float getHeight() {
        return this.height;
    }

    public final boolean getNeedResize() {
        return this.needResize;
    }

    public final boolean getShowMuteBtn() {
        return this.showMuteBtn;
    }

    public final boolean getShowTitle() {
        return this.showTitle;
    }

    public final float getWidth() {
        return this.width;
    }

    public final boolean isLoop() {
        return this.isLoop;
    }

    public final boolean isMute() {
        return this.isMute;
    }

    public final void setAutoPlay(boolean z) {
        this.autoPlay = z;
    }

    public final void setBorderRadius(int i) {
        this.borderRadius = i;
    }

    public final void setEnablePlayControl(boolean z) {
        this.enablePlayControl = z;
    }

    public final void setHeight(float f) {
        this.height = f;
    }

    public final void setLoop(boolean z) {
        this.isLoop = z;
    }

    public final void setMute(boolean z) {
        this.isMute = z;
    }

    public final void setNeedResize(boolean z) {
        this.needResize = z;
    }

    public final void setShowMuteBtn(boolean z) {
        this.showMuteBtn = z;
    }

    public final void setShowTitle(boolean z) {
        this.showTitle = z;
    }

    public final void setWidth(float f) {
        this.width = f;
    }

    public ShareAwemeConfig(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.isMute = true;
        this.width = ZoomUtils.LJ(context, 158.0d);
        this.height = ZoomUtils.LJ(context, 252.0d);
        this.showTitle = true;
        this.borderRadius = ZoomUtils.LJ(context, 4.0d);
    }
}
