package com.ss.android.ugc.gamora.editor.v2.sticker.service;

import com.ss.android.ugc.aweme.sticker.delegate.IPreviewApiDelegate;
import kotlin.Triple;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes10.dex */
public final /* synthetic */ class EditStickerServiceComponent$projectStickerService$3$1 extends FunctionReferenceImpl implements Function0<Triple<? extends Integer, ? extends Integer, ? extends int[]>> {
    public EditStickerServiceComponent$projectStickerService$3$1(Object obj) {
        super(0, obj, IPreviewApiDelegate.class, "getPreviewInfo", "getPreviewInfo()Lkotlin/Triple;", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final Triple<? extends Integer, ? extends Integer, ? extends int[]> invoke() {
        return ((IPreviewApiDelegate) this.receiver).getPreviewInfo();
    }
}
