package com.ss.android.ugc.aweme.sticker.text2.edit.adveditor;

import com.ss.android.ugc.aweme.sticker.ADVEditorTextStickerEditorApi;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes10.dex */
public /* synthetic */ class ADVEditorTextStickerEditorComponent$sceneActions$1$2 extends FunctionReferenceImpl implements Function0<Unit> {
    public ADVEditorTextStickerEditorComponent$sceneActions$1$2(Object obj) {
        super(0, obj, ADVEditorTextStickerEditorComponent.class, "onCompleteClick", "onCompleteClick()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        ADVEditorTextStickerEditorComponent aDVEditorTextStickerEditorComponent = (ADVEditorTextStickerEditorComponent) this.receiver;
        aDVEditorTextStickerEditorComponent.getClass();
        aDVEditorTextStickerEditorComponent.Tu0(ADVEditorTextStickerEditorApi.HideEditorFrom.CLICK_COMPLETE);
    }
}
