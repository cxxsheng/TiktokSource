package com.bytedance.bdp.serviceapi.defaults.ui.model;

import android.view.View;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class BdpBottomMenuItem {
    public final Integer backgroundColor;
    public final boolean hideAfterClick;
    public final View.OnClickListener onClickListener;
    public final String text;
    public final Integer textColor;
    public final Float textSize;

    public final Integer getBackgroundColor() {
        return this.backgroundColor;
    }

    public final boolean getHideAfterClick() {
        return this.hideAfterClick;
    }

    public final View.OnClickListener getOnClickListener() {
        return this.onClickListener;
    }

    public final String getText() {
        return this.text;
    }

    public final Integer getTextColor() {
        return this.textColor;
    }

    public final Float getTextSize() {
        return this.textSize;
    }

    public static final class Builder {
        public Integer backgroundColor;
        public View.OnClickListener onClickListener;
        public Integer textColor;
        public Float textSize;
        public String text = "";
        public boolean hideAfterClick = true;

        public final BdpBottomMenuItem build() {
            return new BdpBottomMenuItem(this.text, this.textSize, this.textColor, this.backgroundColor, this.onClickListener, this.hideAfterClick);
        }

        public final Builder setHideAfterClick(boolean z) {
            this.hideAfterClick = z;
            return this;
        }

        public final Builder setBackgroundColor(int i) {
            this.backgroundColor = Integer.valueOf(i);
            return this;
        }

        public final Builder setOnClickListener(View.OnClickListener listener) {
            Intrinsics.checkNotNullParameter(listener, "listener");
            this.onClickListener = listener;
            return this;
        }

        public final Builder setText(String content) {
            Intrinsics.checkNotNullParameter(content, "content");
            this.text = content;
            return this;
        }

        public final Builder setTextColor(int i) {
            this.textColor = Integer.valueOf(i);
            return this;
        }

        public final Builder setTextSize(float f) {
            if (f > 0.0f) {
                this.textSize = Float.valueOf(f);
            }
            return this;
        }
    }

    public BdpBottomMenuItem(String str, Float f, Integer num, Integer num2, View.OnClickListener onClickListener, boolean z) {
        this.text = str;
        this.textSize = f;
        this.textColor = num;
        this.backgroundColor = num2;
        this.onClickListener = onClickListener;
        this.hideAfterClick = z;
    }
}
