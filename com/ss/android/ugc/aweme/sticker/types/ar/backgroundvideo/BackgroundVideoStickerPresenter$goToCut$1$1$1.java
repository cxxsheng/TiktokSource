package com.ss.android.ugc.aweme.sticker.types.ar.backgroundvideo;

import X.C0RL9;
import X.C1FDA;
import android.content.Intent;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public /* synthetic */ class BackgroundVideoStickerPresenter$goToCut$1$1$1 extends FunctionReferenceImpl implements Function1<Intent, C0RL9> {
    public BackgroundVideoStickerPresenter$goToCut$1$1$1(Object obj) {
        super(1, obj, C1FDA.class, "handleResponse", "handleResponse(Landroid/content/Intent;)Lcom/ss/android/ugc/aweme/sticker/types/ar/backgroundvideo/BackgroundMediaData;", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final C0RL9 invoke(Intent p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        return ((C1FDA) this.receiver).LIZ(p0);
    }
}
