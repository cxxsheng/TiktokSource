package com.tt.miniapp.titlemenu;

import android.view.View;
import com.bytedance.bdp.appbase.util.ResUtils;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class BdpMenuDialogBottomButtonConfig {
    public String backgroundColor;
    public boolean isVisible;
    public View.OnClickListener onClickListener;
    public String text;
    public String textColor;

    public final String getBackgroundColor() {
        return this.backgroundColor;
    }

    public final View.OnClickListener getOnClickListener() {
        return this.onClickListener;
    }

    public final String getText() {
        return this.text;
    }

    public final String getTextColor() {
        return this.textColor;
    }

    public final boolean isVisible() {
        return this.isVisible;
    }

    public static final class Builder {
        public String backgroundColor;
        public boolean isVisible;
        public View.OnClickListener onClickListener;
        public String text;
        public String textColor;

        public final BdpMenuDialogBottomButtonConfig build() {
            return new BdpMenuDialogBottomButtonConfig(this.text, this.textColor, this.backgroundColor, this.isVisible, this.onClickListener);
        }

        public Builder() {
            String string = ResUtils.getString(R.string.__res_0x7f115a29);
            Intrinsics.checkNotNullExpressionValue(string, "getString(R.string.microapp_m_more_menu_cancel)");
            this.text = string;
            this.textColor = "#000000";
            this.backgroundColor = "#FFFFFF";
        }

        public final Builder setVisible(boolean z) {
            this.isVisible = z;
            return this;
        }

        public final Builder setBackgroundColor(String backgroundColor) {
            Intrinsics.checkNotNullParameter(backgroundColor, "backgroundColor");
            this.backgroundColor = backgroundColor;
            return this;
        }

        public final Builder setOnClickListener(View.OnClickListener listener) {
            Intrinsics.checkNotNullParameter(listener, "listener");
            this.onClickListener = listener;
            return this;
        }

        public final Builder setText(String text) {
            Intrinsics.checkNotNullParameter(text, "text");
            this.text = text;
            return this;
        }

        public final Builder setTextColor(String textColor) {
            Intrinsics.checkNotNullParameter(textColor, "textColor");
            this.textColor = textColor;
            return this;
        }
    }

    public BdpMenuDialogBottomButtonConfig(String str, String str2, String str3, boolean z, View.OnClickListener onClickListener) {
        this.text = str;
        this.textColor = str2;
        this.backgroundColor = str3;
        this.isVisible = z;
        this.onClickListener = onClickListener;
    }
}
