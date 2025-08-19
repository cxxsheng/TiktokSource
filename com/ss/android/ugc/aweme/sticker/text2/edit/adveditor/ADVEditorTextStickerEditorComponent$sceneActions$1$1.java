package com.ss.android.ugc.aweme.sticker.text2.edit.adveditor;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes10.dex */
public /* synthetic */ class ADVEditorTextStickerEditorComponent$sceneActions$1$1 extends FunctionReferenceImpl implements Function0<Unit> {
    public ADVEditorTextStickerEditorComponent$sceneActions$1$1(Object obj) {
        super(0, obj, ADVEditorTextStickerEditorComponent.class, "onStickerContentChange", "onStickerContentChange()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0092  */
    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void invoke2() {
        /*
            r7 = this;
            java.lang.Object r3 = r7.receiver
            com.ss.android.ugc.aweme.sticker.text2.edit.adveditor.ADVEditorTextStickerEditorComponent r3 = (com.ss.android.ugc.aweme.sticker.text2.edit.adveditor.ADVEditorTextStickerEditorComponent) r3
            com.ss.android.ugc.tools.sticker.text.v2.TextStickerV2 r2 = r3.c
            if (r2 == 0) goto L91
            com.ss.android.ugc.aweme.sticker.text2.edit.adveditor.ADVEditorTextStickerEditorScene r0 = r3.t0()
            X.0Sl5 r4 = r0.LLJJIJIIJIL()
            r6 = 0
            if (r4 == 0) goto L92
            r0 = 84
            kotlin.jvm.internal.AFLambdaS373S0000000_17 r5 = kotlin.jvm.internal.AFLambdaS373S0000000_17.get$arr$(r0)
            kotlin.jvm.internal.AFLambdaS373S0000000_17 r5 = (kotlin.jvm.internal.AFLambdaS373S0000000_17) r5
            kotlin.jvm.internal.ALambdaS901S0100000_17 r1 = new kotlin.jvm.internal.ALambdaS901S0100000_17
            r0 = 231(0xe7, float:3.24E-43)
            r1.<init>(r3, r0)
            java.lang.Object r0 = r5.invoke(r4)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 != 0) goto L32
            java.lang.Object r4 = r1.invoke(r4)
        L32:
            X.0Sl5 r4 = (X.C734680Sl5) r4
            if (r4 == 0) goto L92
        L36:
            X.0SFP r0 = r2.LLIILII()
            com.ss.android.ugc.tools.sticker.text.TextStickerModel r5 = r0.LIZIZ
            int r1 = r5.getTextMode()
            X.0Skc r0 = r4.LIZIZ
            com.ss.android.ugc.aweme.editSticker.text.view.TextStickerEditText$FillMode r0 = r0.LIZ
            int r0 = r0.getFlag()
            if (r1 != r0) goto L9f
            int r1 = r5.getTextColor()
            X.0Skc r0 = r4.LIZIZ
            int r0 = r0.LIZIZ
            if (r1 != r0) goto L9f
            java.lang.String r1 = r5.getFontType()
            X.0Sl6 r0 = r4.LIZJ
            java.lang.String r0 = r0.LIZ
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L9f
            float r1 = r5.getFontSize()
            X.0Sl6 r0 = r4.LIZJ
            int r0 = r0.LIZIZ
            float r0 = (float) r0
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r0 != 0) goto L9f
            int r1 = r5.getAlignMode()
            X.0Skc r0 = r4.LIZIZ
            int r0 = r0.LIZJ
            if (r1 != r0) goto L9f
            java.util.List r1 = r5.getTextList()
            java.util.List<java.lang.String> r0 = r4.LIZ
            boolean r0 = X.C02JH.LIZ(r1, r0)
            if (r0 == 0) goto L9f
            float r1 = r5.getAlpha()
            X.0Skc r0 = r4.LIZIZ
            float r0 = r0.LIZLLL
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r0 != 0) goto L9f
        L91:
            return
        L92:
            com.ss.android.ugc.aweme.sticker.ADVEditorTextStickerAbilityApi r0 = r3.u0()
            X.0Sl5 r0 = r0.ha0(r6)
            X.0Sl5 r4 = com.ss.android.ugc.aweme.sticker.text2.edit.adveditor.ADVEditorTextStickerEditorComponent.A0(r0)
            goto L36
        L9f:
            com.ss.android.ugc.aweme.sticker.ADVEditorTextStickerAbilityApi r0 = r3.u0()
            r0.ap0(r2, r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.sticker.text2.edit.adveditor.ADVEditorTextStickerEditorComponent$sceneActions$1$1.invoke2():void");
    }
}
