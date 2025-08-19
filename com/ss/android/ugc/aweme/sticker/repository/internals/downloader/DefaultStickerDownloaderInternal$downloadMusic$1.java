package com.ss.android.ugc.aweme.sticker.repository.internals.downloader;

import X.InterfaceC1359280lMp;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes24.dex */
public final /* synthetic */ class DefaultStickerDownloaderInternal$downloadMusic$1 extends FunctionReferenceImpl implements Function1<Integer, Unit> {
    public DefaultStickerDownloaderInternal$downloadMusic$1(Object obj) {
        super(1, obj, InterfaceC1359280lMp.class, "onProgress", "onProgress(I)V", 0);
    }

    public final void invoke(int i) {
        ((InterfaceC1359280lMp) this.receiver).onProgress(i);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
        invoke(num.intValue());
        return Unit.INSTANCE;
    }
}
