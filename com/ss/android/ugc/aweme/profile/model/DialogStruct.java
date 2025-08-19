package com.ss.android.ugc.aweme.profile.model;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;

/* loaded from: classes33.dex */
public class DialogStruct {

    @SerializedName("dialog_buttons")
    public List<DialogButtonStruct> buttons;

    @SerializedName("dialog_content")
    public DialogContentStruct dialogContent;

    @SerializedName("dialog_reason")
    public String dialogReason;

    @SerializedName("style")
    public int style;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String title;

    public final List<DialogButtonStruct> LIZ() {
        return this.buttons;
    }

    public final DialogContentStruct LIZIZ() {
        return this.dialogContent;
    }

    public final String LIZJ() {
        return this.dialogReason;
    }

    public final int LIZLLL() {
        return this.style;
    }

    public final String LJ() {
        return this.title;
    }
}
