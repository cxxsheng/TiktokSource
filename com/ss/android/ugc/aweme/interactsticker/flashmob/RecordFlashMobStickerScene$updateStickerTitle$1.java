package com.ss.android.ugc.aweme.interactsticker.flashmob;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public /* synthetic */ class RecordFlashMobStickerScene$updateStickerTitle$1 extends FunctionReferenceImpl implements Function0<Unit> {
    public final /* synthetic */ String $newTitle;
    public final /* synthetic */ RecordFlashMobStickerScene this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecordFlashMobStickerScene$updateStickerTitle$1(RecordFlashMobStickerScene recordFlashMobStickerScene, String str) {
        super(0, Intrinsics.Kotlin.class, "innerUpdateStickerTitle", "updateStickerTitle$innerUpdateStickerTitle(Lcom/ss/android/ugc/aweme/interactsticker/flashmob/RecordFlashMobStickerScene;Ljava/lang/String;)V", 0);
        this.this$0 = recordFlashMobStickerScene;
        this.$newTitle = str;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        RecordFlashMobStickerScene.LLLLZI(this.this$0, this.$newTitle);
    }
}
