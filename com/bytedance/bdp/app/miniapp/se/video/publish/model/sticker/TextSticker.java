package com.bytedance.bdp.app.miniapp.se.video.publish.model.sticker;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class TextSticker extends Sticker {

    @SerializedName("text")
    public String text = "";

    @SerializedName("color")
    public String color = "#FFFFFFFF";

    @SerializedName("fontSize")
    public int fontSize = 28;

    public final String getColor() {
        return this.color;
    }

    public final int getFontSize() {
        return this.fontSize;
    }

    public final String getText() {
        return this.text;
    }

    public final void setFontSize(int i) {
        this.fontSize = i;
    }

    public final void setText(String str) {
        this.text = str;
    }

    public final void setColor(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.color = str;
    }

    @Override // com.bytedance.bdp.app.miniapp.se.video.publish.model.sticker.Sticker
    public boolean checkValid(int i) {
        String strValueOf;
        try {
            strValueOf = String.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(this.color));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.se.vi.pu.mo.st.TextSticker", "chval", "java/lang/Exception", ProfileManager.VERSION);
            strValueOf = GeckoXAdapter.INVALID_BUCKET_ID;
        }
        this.color = strValueOf;
        if (this.fontSize <= 0) {
            this.fontSize = 28;
        }
        if (!TextUtils.isEmpty(this.text) && super.checkValid(i)) {
            return true;
        }
        return false;
    }
}
