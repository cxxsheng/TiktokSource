package com.bytedance.ug.sdk.tools.debug.api.model;

import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.core.view.ViewCompat;

/* loaded from: classes43.dex */
public class SimpleEntity {
    public View.OnClickListener LIZ;
    public Drawable icon;
    public int iconId;
    public CharSequence title;
    public int titleColor = ViewCompat.MEASURED_STATE_MASK;

    public View.OnClickListener getOnClickListener() {
        return this.LIZ;
    }

    public CharSequence getTitle() {
        return this.title;
    }

    public int getTitleColor() {
        return this.titleColor;
    }

    public SimpleEntity setOnClickListener(View.OnClickListener onClickListener) {
        this.LIZ = onClickListener;
        return this;
    }

    public SimpleEntity setTitle(CharSequence charSequence) {
        this.title = charSequence;
        return this;
    }
}
