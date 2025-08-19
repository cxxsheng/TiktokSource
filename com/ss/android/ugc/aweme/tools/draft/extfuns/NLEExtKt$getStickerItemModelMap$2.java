package com.ss.android.ugc.aweme.tools.draft.extfuns;

import X.C0TXF;
import com.ss.android.ugc.aweme.editSticker.model.StickerItemModel;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes11.dex */
public final /* synthetic */ class NLEExtKt$getStickerItemModelMap$2 extends FunctionReferenceImpl implements Function1<Pair<? extends StickerItemModel, ? extends InteractStickerStruct>, Boolean> {
    public static final NLEExtKt$getStickerItemModelMap$2 INSTANCE = new NLEExtKt$getStickerItemModelMap$2();

    public NLEExtKt$getStickerItemModelMap$2() {
        super(1, C0TXF.class, "isAssociated", "isAssociated(Lkotlin/Pair;)Z", 1);
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00b8  */
    @Override // kotlin.jvm.functions.Function1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Boolean invoke(kotlin.Pair<? extends com.ss.android.ugc.aweme.editSticker.model.StickerItemModel, ? extends com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct> r4) {
        /*
            r3 = this;
            java.lang.String r0 = "p0"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            java.lang.Object r0 = r4.getSecond()
            com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct r0 = (com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct) r0
            int r2 = r0.getType()
            r1 = 4
            if (r2 == r1) goto L9f
            r0 = 8
            if (r2 == r0) goto L72
            r0 = 9
            if (r2 == r0) goto L72
            r0 = 13
            if (r2 == r0) goto L52
            r0 = 14
            if (r2 == r0) goto L72
            r0 = 16
            if (r2 == r0) goto Laa
            r0 = 17
            if (r2 == r0) goto L45
            java.lang.Object r0 = r4.getFirst()
            com.ss.android.ugc.aweme.editSticker.model.StickerItemModel r0 = (com.ss.android.ugc.aweme.editSticker.model.StickerItemModel) r0
            java.lang.String r1 = r0.stickerId
            java.lang.Object r0 = r4.getSecond()
            com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct r0 = (com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct) r0
            java.lang.String r0 = X.C0TXF.LIZ(r0)
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
        L40:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            return r0
        L45:
            java.lang.Object r0 = r4.getFirst()
            com.ss.android.ugc.aweme.editSticker.model.StickerItemModel r0 = (com.ss.android.ugc.aweme.editSticker.model.StickerItemModel) r0
            int r1 = r0.type
            r0 = 22
            if (r1 != r0) goto Lb8
            goto Lb6
        L52:
            java.lang.Object r0 = r4.getFirst()
            com.ss.android.ugc.aweme.editSticker.model.StickerItemModel r0 = (com.ss.android.ugc.aweme.editSticker.model.StickerItemModel) r0
            int r1 = r0.type
            r0 = 2
            if (r1 != r0) goto Lb8
            java.lang.Object r0 = r4.getFirst()
            com.ss.android.ugc.aweme.editSticker.model.StickerItemModel r0 = (com.ss.android.ugc.aweme.editSticker.model.StickerItemModel) r0
            int r1 = r0.layerWeight
            java.lang.Object r0 = r4.getSecond()
            com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct r0 = (com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct) r0
            int r0 = r0.getIndex()
            if (r1 != r0) goto Lb8
            goto Lb6
        L72:
            java.lang.Object r0 = r4.getFirst()
            com.ss.android.ugc.aweme.editSticker.model.StickerItemModel r0 = (com.ss.android.ugc.aweme.editSticker.model.StickerItemModel) r0
            java.lang.String r1 = r0.stickerId
            java.lang.Object r0 = r4.getSecond()
            com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct r0 = (com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct) r0
            java.lang.String r0 = X.C0TXF.LIZ(r0)
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto Lb8
            java.lang.Object r0 = r4.getFirst()
            com.ss.android.ugc.aweme.editSticker.model.StickerItemModel r0 = (com.ss.android.ugc.aweme.editSticker.model.StickerItemModel) r0
            int r1 = r0.layerWeight
            java.lang.Object r0 = r4.getSecond()
            com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct r0 = (com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct) r0
            int r0 = r0.getIndex()
            if (r1 != r0) goto Lb8
            goto Lb6
        L9f:
            java.lang.Object r0 = r4.getFirst()
            com.ss.android.ugc.aweme.editSticker.model.StickerItemModel r0 = (com.ss.android.ugc.aweme.editSticker.model.StickerItemModel) r0
            int r0 = r0.type
            if (r0 != r1) goto Lb8
            goto Lb6
        Laa:
            java.lang.Object r0 = r4.getFirst()
            com.ss.android.ugc.aweme.editSticker.model.StickerItemModel r0 = (com.ss.android.ugc.aweme.editSticker.model.StickerItemModel) r0
            int r1 = r0.type
            r0 = 21
            if (r1 != r0) goto Lb8
        Lb6:
            r0 = 1
            goto L40
        Lb8:
            r0 = 0
            goto L40
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.draft.extfuns.NLEExtKt$getStickerItemModelMap$2.invoke(kotlin.Pair):java.lang.Boolean");
    }
}
