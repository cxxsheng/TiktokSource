package com.ss.android.ugc.aweme.setting;

import android.view.View;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class ItemData {
    public String dec;
    public boolean isGrey;
    public View.OnClickListener itemOnClickListener;
    public int itemValue;
    public String title;
    public int viewId;

    public static class Builder {
        public boolean isGrey;
        public View.OnClickListener itemOnClickListener;
        public int viewId;
        public String dec = "";
        public String title = "";
        public int itemValue = -1;

        public final String getDec() {
            return this.dec;
        }

        public final View.OnClickListener getItemOnClickListener() {
            return this.itemOnClickListener;
        }

        public final int getItemValue() {
            return this.itemValue;
        }

        public final String getTitle() {
            return this.title;
        }

        public final int getViewId() {
            return this.viewId;
        }

        public final boolean isGrey() {
            return this.isGrey;
        }

        public final ItemData build() {
            return new ItemData(this);
        }

        public final void setGrey(boolean z) {
            this.isGrey = z;
        }

        public final void setItemOnClickListener(View.OnClickListener onClickListener) {
            this.itemOnClickListener = onClickListener;
        }

        public final void setItemValue(int i) {
            this.itemValue = i;
        }

        public final void setViewId(int i) {
            this.viewId = i;
        }

        public final Builder withGrey(boolean z) {
            this.isGrey = z;
            return this;
        }

        public final Builder withItemValue(int i) {
            this.itemValue = i;
            return this;
        }

        public final Builder withViewId(int i) {
            this.viewId = i;
            return this;
        }

        public final void setDec(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.dec = str;
        }

        public final void setTitle(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.title = str;
        }

        public final Builder withDec(String dec) {
            Intrinsics.checkNotNullParameter(dec, "dec");
            this.dec = dec;
            return this;
        }

        public final Builder withItemOnClickListener(View.OnClickListener listener) {
            Intrinsics.checkNotNullParameter(listener, "listener");
            this.itemOnClickListener = listener;
            return this;
        }

        public final Builder withTitle(String title) {
            Intrinsics.checkNotNullParameter(title, "title");
            this.title = title;
            return this;
        }
    }

    public final String getDec() {
        return this.dec;
    }

    public final View.OnClickListener getItemOnClickListener() {
        return this.itemOnClickListener;
    }

    public final int getItemValue() {
        return this.itemValue;
    }

    public final String getTitle() {
        return this.title;
    }

    public final int getViewId() {
        return this.viewId;
    }

    public final boolean isGrey() {
        return this.isGrey;
    }

    public final void setGrey(boolean z) {
        this.isGrey = z;
    }

    public final void setItemOnClickListener(View.OnClickListener onClickListener) {
        this.itemOnClickListener = onClickListener;
    }

    public final void setItemValue(int i) {
        this.itemValue = i;
    }

    public final void setViewId(int i) {
        this.viewId = i;
    }

    public final void setDec(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.dec = str;
    }

    public final void setTitle(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.title = str;
    }

    public ItemData(Builder builder) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        this.dec = "";
        this.title = "";
        this.itemValue = -1;
        this.dec = builder.getDec();
        this.title = builder.getTitle();
        this.isGrey = builder.isGrey();
        this.viewId = builder.getViewId();
        this.itemValue = builder.getItemValue();
        this.itemOnClickListener = builder.getItemOnClickListener();
    }
}
