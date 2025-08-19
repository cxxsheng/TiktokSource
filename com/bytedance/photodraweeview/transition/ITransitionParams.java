package com.bytedance.photodraweeview.transition;

import android.graphics.Rect;
import com.bytedance.photodraweeview.IRestoreTransitionProvider;

/* loaded from: classes38.dex */
public interface ITransitionParams {
    int getDismissAnimationType();

    Rect getEnterTransitionStartRect();

    float getMaxDragTransitionFactor();

    int getPos();

    IRestoreTransitionProvider getRestoreTransitionProvider();

    long getTransitionAnimationDuration();

    boolean isDragTransitionEnabled();

    boolean isSingleTagDismissEnabled();

    void setDismissAnimationType(int i);

    void setDragTransitionEnabled(boolean z);

    void setEnterTransitionStartRect(Rect rect);

    void setMaxDragTransitionFactor(float f);

    void setPos(int i);

    void setRestoreTransitionProvider(IRestoreTransitionProvider iRestoreTransitionProvider);

    void setSingleTagDismissEnabled(boolean z);

    void setTransitionAnimationDuration(long j);
}
