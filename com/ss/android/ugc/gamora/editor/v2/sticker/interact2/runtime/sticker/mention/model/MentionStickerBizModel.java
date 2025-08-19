package com.ss.android.ugc.gamora.editor.v2.sticker.interact2.runtime.sticker.mention.model;

import X.C1384540m1Z;
import com.ss.android.ugc.aweme.sticker.data.MentionStruct;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class MentionStickerBizModel {
    public MentionStruct content;
    public String effectId;
    public C1384540m1Z extraStyle;

    public final MentionStruct getContent() {
        return this.content;
    }

    public final String getEffectId() {
        return this.effectId;
    }

    public final C1384540m1Z getExtraStyle() {
        return this.extraStyle;
    }

    public final void setEffectId(String str) {
        this.effectId = str;
    }

    public final void setExtraStyle(C1384540m1Z c1384540m1Z) {
        this.extraStyle = c1384540m1Z;
    }

    public final void setContent(MentionStruct mentionStruct) {
        Intrinsics.checkNotNullParameter(mentionStruct, "<set-?>");
        this.content = mentionStruct;
    }

    public MentionStickerBizModel(MentionStruct content, C1384540m1Z c1384540m1Z, String str) {
        Intrinsics.checkNotNullParameter(content, "content");
        this.content = content;
        this.extraStyle = c1384540m1Z;
        this.effectId = str;
    }
}
