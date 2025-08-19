package com.ss.android.ugc.aweme.tools.infini.subtitle.ui.v2;

import X.C732290ShE;
import X.C733610SjM;
import X.InterfaceC732900SiD;
import com.ss.android.ugc.aweme.editSticker.text.template.TextContent;
import com.ss.android.ugc.aweme.shortvideo.subtitle.Highlight;
import com.ss.android.ugc.aweme.shortvideo.subtitle.UtteranceWithWords;
import com.ss.android.ugc.aweme.tools.infini.subtitle.InfiniSubtitlesStickerComponent;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public /* synthetic */ class NewInfiniSubtitleViewComponent$sceneActions$1$30 extends FunctionReferenceImpl implements Function1<UtteranceWithWords, Unit> {
    public NewInfiniSubtitleViewComponent$sceneActions$1$30(Object obj) {
        super(1, obj, NewInfiniSubtitleViewComponent.class, "updateItemSubtitle", "updateItemSubtitle(Lcom/ss/android/ugc/aweme/shortvideo/subtitle/UtteranceWithWords;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(UtteranceWithWords utteranceWithWords) {
        invoke2(utteranceWithWords);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(UtteranceWithWords p0) {
        List<C732290ShE> list;
        ArrayList arrayList;
        Object next;
        Intrinsics.checkNotNullParameter(p0, "p0");
        NewInfiniSubtitleViewComponent newInfiniSubtitleViewComponent = (NewInfiniSubtitleViewComponent) this.receiver;
        newInfiniSubtitleViewComponent.g = true;
        InfiniSubtitlesStickerComponent infiniSubtitlesStickerComponentI0 = newInfiniSubtitleViewComponent.I0();
        infiniSubtitlesStickerComponentI0.getClass();
        C733610SjM c733610SjMZ0 = infiniSubtitlesStickerComponentI0.z0();
        if (c733610SjMZ0 != null && (list = c733610SjMZ0.V0) != null) {
            Iterator<T> it = list.iterator();
            while (true) {
                arrayList = null;
                if (it.hasNext()) {
                    next = it.next();
                    C732290ShE c732290ShE = (C732290ShE) next;
                    if (p0.getStickerUUID() != null && Intrinsics.areEqual(c732290ShE.LIZIZ.getUuid(), p0.getStickerUUID())) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            C732290ShE c732290ShE2 = (C732290ShE) next;
            if (c732290ShE2 != null) {
                TextContent textContent = (TextContent) CollectionsKt___CollectionsKt.firstOrNull((List) c732290ShE2.LIZIZ.getTextList());
                if (textContent != null) {
                    textContent.setValue(p0.getText());
                }
                c732290ShE2.LIZIZ.setStartTime(p0.getStartTime());
                c732290ShE2.LIZIZ.setEndTime(p0.getEndTime());
                InterfaceC732900SiD editor = infiniSubtitlesStickerComponentI0.B0().jy().getEditor();
                String uuid = c732290ShE2.LIZIZ.getUuid();
                String str = c733610SjMZ0.j;
                String text = p0.getText();
                if (text == null) {
                    text = "";
                }
                ArrayList<Highlight> highlight = p0.getHighlight();
                if (highlight != null) {
                    arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(highlight, 10));
                    Iterator<Highlight> it2 = highlight.iterator();
                    while (it2.hasNext()) {
                        Highlight next2 = it2.next();
                        arrayList.add(new Pair(Integer.valueOf(next2.getStartIndex()), Integer.valueOf(next2.getStartIndex() + next2.getLength())));
                    }
                }
                editor.LJIJJLI(p0.getStartTime(), p0.getEndTime(), uuid, str, text, arrayList);
            }
        }
    }
}
