package com.ss.android.ugc.aweme.tools.infini.sticker.panel;

import X.C1379050lsi;
import com.ss.android.ugc.gamora.editor.sticker.panel.data.InfoStickerRepositoryImpl;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes24.dex */
public /* synthetic */ class InfiniStickerPanelComponent$sceneActions$1$4 extends FunctionReferenceImpl implements Function0<List<? extends C1379050lsi>> {
    public InfiniStickerPanelComponent$sceneActions$1$4(Object obj) {
        super(0, obj, InfiniStickerPanelComponent.class, "getPanelPages", "getPanelPages()Ljava/util/List;", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final List<? extends C1379050lsi> invoke() {
        List<C1379050lsi> list = ((InfoStickerRepositoryImpl) ((InfiniStickerPanelComponent) this.receiver).r.getValue()).LIZIZ;
        if (list == null) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        return list;
    }
}
