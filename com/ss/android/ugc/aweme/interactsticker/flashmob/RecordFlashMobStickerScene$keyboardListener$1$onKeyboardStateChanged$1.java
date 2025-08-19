package com.ss.android.ugc.aweme.interactsticker.flashmob;

import X.C2306101F8j;
import X.C23661098u;
import android.text.Editable;
import androidx.appcompat.widget.AppCompatEditText;
import com.ss.android.ugc.aweme.sticker.flash.FlashMobInteractCommonStickerView;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final /* synthetic */ class RecordFlashMobStickerScene$keyboardListener$1$onKeyboardStateChanged$1 extends FunctionReferenceImpl implements Function1<List<? extends C2306101F8j>, Unit> {
    public RecordFlashMobStickerScene$keyboardListener$1$onKeyboardStateChanged$1(Object obj) {
        super(1, obj, RecordFlashMobStickerScene.class, "setFlashMobRecListDefaultData", "setFlashMobRecListDefaultData(Ljava/util/List;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(List<? extends C2306101F8j> list) {
        invoke2((List<C2306101F8j>) list);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(List<C2306101F8j> p0) {
        String string;
        boolean z;
        AppCompatEditText titleEt;
        Editable text;
        Intrinsics.checkNotNullParameter(p0, "p0");
        RecordFlashMobStickerScene recordFlashMobStickerScene = (RecordFlashMobStickerScene) this.receiver;
        FlashMobInteractCommonStickerView flashMobView = recordFlashMobStickerScene.LLLFF().getFlashMobView();
        if (flashMobView == null || (titleEt = flashMobView.getTitleEt()) == null || (text = titleEt.getText()) == null || (string = text.toString()) == null) {
            string = "";
        }
        if (string.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(p0);
        if (recordFlashMobStickerScene.D != null) {
            C23661098u.LLLLJI(arrayList);
        }
        C23661098u c23661098u = recordFlashMobStickerScene.D;
        if (c23661098u != null) {
            c23661098u.LLLLLIL(arrayList, false, z);
        }
        recordFlashMobStickerScene.b8();
    }
}
