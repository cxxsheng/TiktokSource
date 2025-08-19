package com.ss.android.ugc.gamora.editor.v2.sticker.gesture;

import com.ss.android.ugc.gamora.editor.v2.sticker.core.EditStickerAdaptApi;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes10.dex */
public /* synthetic */ class EditStickerGestureInterceptorComponent$sceneActions$1$6 extends FunctionReferenceImpl implements Function0<Boolean> {
    public EditStickerGestureInterceptorComponent$sceneActions$1$6(Object obj) {
        super(0, obj, EditStickerAdaptApi.class, "isRealNoteStructUpdateWithoutSkip", "isRealNoteStructUpdateWithoutSkip()Z", 0);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    public final Boolean invoke() {
        return Boolean.valueOf(((EditStickerAdaptApi) this.receiver).Mf0());
    }
}
