package com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.sticker.operation;

import X.C711440Roh;
import X.C713370Rro;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.BaseOperation;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes10.dex */
public final class TextStickerPlaceHolderUpdateOperation extends BaseOperation {
    public final C713370Rro LIZLLL;

    public TextStickerPlaceHolderUpdateOperation(C713370Rro params) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.LIZLLL = params;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(" 0.init ");
        sb.append(params);
        LJFF(StringBuilderCache.release(sb));
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.BaseOperation
    public final void LIZJ(NLEModel nleModel) {
        Intrinsics.checkNotNullParameter(nleModel, "nleModel");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(" 1.executeNLE ");
        sb.append(this.LIZLLL);
        LJFF(StringBuilderCache.release(sb));
        String uuid = this.LIZLLL.getUuid();
        if (uuid != null && !StringsKt__StringsKt.isBlank(uuid)) {
            if (this.LIZLLL.getSlot() == null) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(" 1.executeNLE ");
                sb2.append(this.LIZLLL);
                sb2.append(" no cache");
                LJFF(StringBuilderCache.release(sb2));
                C713370Rro c713370Rro = this.LIZLLL;
                String uuid2 = c713370Rro.getUuid();
                Intrinsics.checkNotNull(uuid2);
                c713370Rro.setSlot(C711440Roh.LIZ(nleModel, uuid2));
            }
            NLETrackSlot slot = this.LIZLLL.getSlot();
            if (slot != null) {
                new BaseStickerUpdateOperation(this.LIZLLL).LJIIIIZZ(slot);
                return;
            }
            return;
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(" 1.executeNLE ");
        sb3.append(this.LIZLLL);
        sb3.append(" uuid null");
        LJFF(StringBuilderCache.release(sb3));
    }
}
