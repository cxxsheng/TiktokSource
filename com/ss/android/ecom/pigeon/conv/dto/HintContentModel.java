package com.ss.android.ecom.pigeon.conv.dto;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class HintContentModel {
    public static final /* synthetic */ int LIZLLL = 0;
    public final String LIZ;
    public final RichTextPlaceholderStyle LIZIZ;
    public final boolean LIZJ;

    public final String getHintContent() {
        return this.LIZ;
    }

    public final RichTextPlaceholderStyle getRichTextPlaceholderStyle() {
        return this.LIZIZ;
    }

    public final boolean isLastMsgMatched() {
        return this.LIZJ;
    }

    public HintContentModel(String hintContent, RichTextPlaceholderStyle richTextPlaceholderStyle, boolean z) {
        Intrinsics.checkNotNullParameter(hintContent, "hintContent");
        Intrinsics.checkNotNullParameter(richTextPlaceholderStyle, "richTextPlaceholderStyle");
        this.LIZ = hintContent;
        this.LIZIZ = richTextPlaceholderStyle;
        this.LIZJ = z;
    }
}
