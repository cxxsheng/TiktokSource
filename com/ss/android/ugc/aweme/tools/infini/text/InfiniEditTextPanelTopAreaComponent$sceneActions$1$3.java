package com.ss.android.ugc.aweme.tools.infini.text;

import X.C737040Sot;
import X.InterfaceC734140SkD;
import X.InterfaceC738680SrX;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import com.ss.android.ugc.tools.sticker.text.v2.TextStickerV2;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public /* synthetic */ class InfiniEditTextPanelTopAreaComponent$sceneActions$1$3 extends FunctionReferenceImpl implements Function0<Integer> {
    public InfiniEditTextPanelTopAreaComponent$sceneActions$1$3(Object obj) {
        super(0, obj, InfiniEditTextPanelTopAreaComponent.class, "getMentionStickerCount", "getMentionStickerCount()I", 0);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    public final Integer invoke() {
        int i;
        List<C737040Sot> listLJLLI;
        List<TextStickerV2> listBu0;
        int i2;
        InfiniEditTextPanelTopAreaComponent infiniEditTextPanelTopAreaComponent = (InfiniEditTextPanelTopAreaComponent) this.receiver;
        InterfaceC734140SkD interfaceC734140SkD = (InterfaceC734140SkD) infiniEditTextPanelTopAreaComponent.f.getValue(infiniEditTextPanelTopAreaComponent, InfiniEditTextPanelTopAreaComponent.f13537t[3]);
        int size = 0;
        if (interfaceC734140SkD != null && (listBu0 = interfaceC734140SkD.Bu0(null)) != null) {
            i = 0;
            for (TextStickerV2 textStickerV2 : listBu0) {
                if (!Intrinsics.areEqual(textStickerV2, infiniEditTextPanelTopAreaComponent.x0().qG0())) {
                    List<TextExtraStruct> textExtraList = textStickerV2.LLIILII().LIZIZ.getTextExtraList();
                    if (textExtraList == null || ((textExtraList instanceof Collection) && textExtraList.isEmpty())) {
                        i2 = 0;
                    } else {
                        Iterator<T> it = textExtraList.iterator();
                        i2 = 0;
                        while (it.hasNext()) {
                            if (((TextExtraStruct) it.next()).getType() == 0 && (i2 = i2 + 1) < 0) {
                                CollectionsKt__CollectionsKt.throwCountOverflow();
                            }
                        }
                    }
                    i += i2;
                }
            }
        } else {
            i = 0;
        }
        InterfaceC738680SrX interfaceC738680SrX = (InterfaceC738680SrX) infiniEditTextPanelTopAreaComponent.h.getValue(infiniEditTextPanelTopAreaComponent, InfiniEditTextPanelTopAreaComponent.f13537t[5]);
        if (interfaceC738680SrX != null && (listLJLLI = interfaceC738680SrX.LJLLI()) != null) {
            size = listLJLLI.size();
        }
        return Integer.valueOf(i + size);
    }
}
