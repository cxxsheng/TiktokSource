package com.ss.android.ugc.gamora.editor.v2.sticker.gesture;

import X.C743850Szs;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes10.dex */
public /* synthetic */ class EditStickerGestureInterceptorComponent$sceneActions$1$8 extends FunctionReferenceImpl implements Function0<Boolean> {
    public EditStickerGestureInterceptorComponent$sceneActions$1$8(Object obj) {
        super(0, obj, EditStickerGestureInterceptorComponent.class, "canPauseVideo", "canPauseVideo()Z", 0);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    public final Boolean invoke() {
        EditStickerGestureInterceptorComponent editStickerGestureInterceptorComponent = (EditStickerGestureInterceptorComponent) this.receiver;
        boolean zIsEmpty = editStickerGestureInterceptorComponent.i.isEmpty();
        C743850Szs c743850Szs = C743850Szs.LIZJ;
        StringBuilder sb = new StringBuilder("result:");
        sb.append(zIsEmpty);
        sb.append(" reason:");
        HashSet<String> hashSet = editStickerGestureInterceptorComponent.i;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(hashSet, 10));
        Iterator<String> it = hashSet.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        sb.append(arrayList);
        c743850Szs.LJIILIIL("StickerGestureInterceptor", "canPause", sb.toString());
        return Boolean.valueOf(zIsEmpty);
    }
}
