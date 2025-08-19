package com.ss.android.ugc.aweme.services.composer.edit;

import com.ss.ugc.aweme.EditorInstance;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class InfiniDSLKt {
    public static final EditorInstanceCompat toEditorInstanceCompat(EditorInstance editorInstance) {
        Intrinsics.checkNotNullParameter(editorInstance, "<this>");
        EditorInstanceCompat editorInstanceCompat = new EditorInstanceCompat();
        editorInstanceCompat.setResource(editorInstance.getResource());
        editorInstanceCompat.setStickerConfig(editorInstance.getStickerConfig());
        editorInstanceCompat.setFilterConfig(editorInstance.getFilterConfig());
        editorInstanceCompat.setRichText(editorInstance.getRichText());
        return editorInstanceCompat;
    }
}
