package com.ss.android.ugc.aweme.tools.infini.text;

import X.InterfaceC734140SkD;
import X.InterfaceC738150Sqg;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import com.ss.android.ugc.gamora.editor.v2.sticker.interact2.runtime.sticker.hashtag.HashTagSticker;
import com.ss.android.ugc.tools.sticker.text.v2.TextStickerV2;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public /* synthetic */ class InfiniEditTextPanelTopAreaComponent$sceneActions$1$4 extends FunctionReferenceImpl implements Function0<Integer> {
    public InfiniEditTextPanelTopAreaComponent$sceneActions$1$4(Object obj) {
        super(0, obj, InfiniEditTextPanelTopAreaComponent.class, "getHashTagStickerCount", "getHashTagStickerCount()I", 0);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    public final Integer invoke() {
        int i;
        List<HashTagSticker> listLJLLI;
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
                            if (((TextExtraStruct) it.next()).getType() == 1 && (i2 = i2 + 1) < 0) {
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
        InterfaceC738150Sqg interfaceC738150Sqg = (InterfaceC738150Sqg) infiniEditTextPanelTopAreaComponent.g.getValue(infiniEditTextPanelTopAreaComponent, InfiniEditTextPanelTopAreaComponent.f13537t[4]);
        if (interfaceC738150Sqg != null && (listLJLLI = interfaceC738150Sqg.LJLLI()) != null) {
            size = listLJLLI.size();
        }
        return Integer.valueOf(i + size);
    }
}
