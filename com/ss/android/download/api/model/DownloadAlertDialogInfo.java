package com.ss.android.download.api.model;

import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.view.View;

/* loaded from: classes35.dex */
public class DownloadAlertDialogInfo {
    public boolean mCancelableOnTouchOutside;
    public Context mContext;
    public OnDialogStatusChangedListener mDialogStatusChangedListener;
    public Drawable mIcon;
    public String mMessage;
    public String mNegativeBtnText;
    public String mPositiveBtnText;
    public int mScene;
    public String mTitle;
    public View mView;

    public interface OnDialogStatusChangedListener {
        void onCancel(DialogInterface dialogInterface);

        void onNegativeBtnClick(DialogInterface dialogInterface);

        void onPositiveBtnClick(DialogInterface dialogInterface);
    }

    public static final class Builder {
        public boolean mCancelableOnTouchOutside;
        public Context mContext;
        public OnDialogStatusChangedListener mDialogStatusChangedListener;
        public Drawable mIcon;
        public String mMessage;
        public String mNegativeBtnText;
        public String mPositiveBtnText;
        public int mScene;
        public String mTitle;
        public View mView;

        public DownloadAlertDialogInfo build() {
            return new DownloadAlertDialogInfo(this);
        }

        public Builder setCancelableOnTouchOutside(boolean z) {
            this.mCancelableOnTouchOutside = z;
            return this;
        }

        public Builder setDialogStatusChangedListener(OnDialogStatusChangedListener onDialogStatusChangedListener) {
            this.mDialogStatusChangedListener = onDialogStatusChangedListener;
            return this;
        }

        public Builder setIcon(Drawable drawable) {
            this.mIcon = drawable;
            return this;
        }

        public Builder setMessage(String str) {
            this.mMessage = str;
            return this;
        }

        public Builder setNegativeBtnText(String str) {
            this.mNegativeBtnText = str;
            return this;
        }

        public Builder setPositiveBtnText(String str) {
            this.mPositiveBtnText = str;
            return this;
        }

        public Builder setScene(int i) {
            this.mScene = i;
            return this;
        }

        public Builder setTitle(String str) {
            this.mTitle = str;
            return this;
        }

        public Builder setView(View view) {
            this.mView = view;
            return this;
        }

        public Builder(Context context) {
            this.mContext = context;
        }
    }

    public DownloadAlertDialogInfo(Builder builder) {
        this.mCancelableOnTouchOutside = true;
        this.mContext = builder.mContext;
        this.mTitle = builder.mTitle;
        this.mMessage = builder.mMessage;
        this.mPositiveBtnText = builder.mPositiveBtnText;
        this.mNegativeBtnText = builder.mNegativeBtnText;
        this.mCancelableOnTouchOutside = builder.mCancelableOnTouchOutside;
        this.mIcon = builder.mIcon;
        this.mDialogStatusChangedListener = builder.mDialogStatusChangedListener;
        this.mView = builder.mView;
        this.mScene = builder.mScene;
    }
}
