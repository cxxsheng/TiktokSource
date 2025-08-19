package com.ss.android.ugc.aweme.im.sdk.chat.model.plog;

import X.C1754270vdu;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.im.internal.IChatRoomService;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class PlogItemTextContent extends PlogStreamContent {
    public transient String hintText;

    @SerializedName("text")
    public String text;

    public final String getHintText() {
        return this.hintText;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.plog.PlogStreamContent
    public String getStreamString() {
        return this.text;
    }

    public final String getText() {
        return this.text;
    }

    public int hashCode() {
        String str = this.text;
        if (str != null) {
            return str.hashCode();
        }
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.plog.PlogStreamContent
    public String getTextOnly() {
        boolean z;
        String str = this.text;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            return "";
        }
        String str2 = this.hintText;
        if (str2 != null) {
            return str2;
        }
        IChatRoomService iChatRoomServiceLIZIZ = C1754270vdu.LIZIZ();
        String str3 = this.text;
        if (str3 == null) {
            str3 = "";
        }
        String strLLF = iChatRoomServiceLIZIZ.LLF(str3);
        this.hintText = strLLF;
        if (strLLF == null) {
            return "";
        }
        return strLLF;
    }

    public final void setHintText(String str) {
        this.hintText = str;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.plog.PlogStreamContent
    public PlogStreamContent cloneByText(String str) {
        Intrinsics.checkNotNullParameter(str, "str");
        PlogItemTextContent plogItemTextContent = new PlogItemTextContent();
        plogItemTextContent.setText(str);
        return plogItemTextContent;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.plog.PlogStreamContent
    public void setStreamString(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        setText(value);
    }

    public final void setText(String str) {
        if (Intrinsics.areEqual(this.text, str)) {
            return;
        }
        this.text = str;
        this.hintText = null;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PlogItemTextContent)) {
            return false;
        }
        return Intrinsics.areEqual(this.text, ((PlogItemTextContent) obj).text);
    }
}
