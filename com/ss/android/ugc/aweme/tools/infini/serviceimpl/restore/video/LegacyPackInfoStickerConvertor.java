package com.ss.android.ugc.aweme.tools.infini.serviceimpl.restore.video;

import X.AbstractC429590GmA;
import X.InterfaceC739810StM;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.editSticker.model.InfoStickerModel;
import com.ss.android.ugc.aweme.editSticker.model.StickerItemModel;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS315S0000000_17;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class LegacyPackInfoStickerConvertor extends AbstractC429590GmA<InfoStickerModel> {
    public final Function1<InfoStickerModel, Object> LIZ;
    public final Lazy LIZIZ;

    @Override // X.AbstractC429590GmA
    public final Function1<InfoStickerModel, Object> LIZIZ() {
        return this.LIZ;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public LegacyPackInfoStickerConvertor(Function1<? super InfoStickerModel, ? extends Object> impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        this.LIZ = impl;
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS315S0000000_17.get$arr$(315));
    }

    @Override // X.AbstractC429590GmA
    public final InfoStickerModel LIZ(AwemeDraft draft) {
        List<StickerItemModel> arrayList;
        Intrinsics.checkNotNullParameter(draft, "draft");
        InfoStickerModel infoStickerModelLJJLIIIJ = draft.LJJLIIIJ();
        if (infoStickerModelLJJLIIIJ == null || (arrayList = infoStickerModelLJJLIIIJ.stickers) == null) {
            arrayList = new ArrayList<>();
        }
        for (StickerItemModel stickerItemModel : arrayList) {
            for (InterfaceC739810StM interfaceC739810StM : (List) this.LIZIZ.getValue()) {
                Intrinsics.checkNotNull(stickerItemModel);
                if (interfaceC739810StM.LIZIZ(stickerItemModel)) {
                    interfaceC739810StM.LIZ(stickerItemModel);
                }
            }
        }
        InfoStickerModel infoStickerModelLJJLIIIJ2 = draft.LJJLIIIJ();
        if (infoStickerModelLJJLIIIJ2 != null) {
            infoStickerModelLJJLIIIJ2.stickers = arrayList;
        }
        return draft.LJJLIIIJ();
    }
}
