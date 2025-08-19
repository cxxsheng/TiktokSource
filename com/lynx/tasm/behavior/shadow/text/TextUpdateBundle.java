package com.lynx.tasm.behavior.shadow.text;

import android.graphics.PointF;
import android.text.Layout;
import java.util.Set;

/* loaded from: classes46.dex */
public class TextUpdateBundle {
    public final boolean mHasImages;
    public final boolean mIsJustify;
    public boolean mNeedDrawStroke;
    public CharSequence mOriginText;
    public Layout mTextLayout;
    public PointF mTextTranslateOffset;
    public Set mViewTruncatedSet;

    public boolean getNeedDrawStroke() {
        return this.mNeedDrawStroke;
    }

    public CharSequence getOriginText() {
        return this.mOriginText;
    }

    public Layout getTextLayout() {
        return this.mTextLayout;
    }

    public PointF getTextTranslateOffset() {
        return this.mTextTranslateOffset;
    }

    public Set getViewTruncatedSet() {
        return this.mViewTruncatedSet;
    }

    public boolean hasImages() {
        return this.mHasImages;
    }

    public boolean isJustify() {
        return this.mIsJustify;
    }

    public void setNeedDrawStroke(boolean z) {
        this.mNeedDrawStroke = z;
    }

    public void setOriginText(CharSequence charSequence) {
        this.mOriginText = charSequence;
    }

    public void setTextTranslateOffset(PointF pointF) {
        this.mTextTranslateOffset = pointF;
    }

    public TextUpdateBundle(Layout layout, boolean z, Set set, boolean z2) {
        this.mTextLayout = layout;
        this.mHasImages = z;
        this.mViewTruncatedSet = set;
        this.mIsJustify = z2;
    }
}
