package com.ss.android.ugc.aweme.sticker.repository.internals.downloader;

import X.InterfaceC1359280lMp;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes24.dex */
public final /* synthetic */ class DefaultStickerDownloaderInternal$downloadMusic$3 extends FunctionReferenceImpl implements Function0<Unit> {
    public DefaultStickerDownloaderInternal$downloadMusic$3(Object obj) {
        super(0, obj, InterfaceC1359280lMp.class, "onFailed", "onFailed()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        ((InterfaceC1359280lMp) this.receiver).onFailed();
    }
}
