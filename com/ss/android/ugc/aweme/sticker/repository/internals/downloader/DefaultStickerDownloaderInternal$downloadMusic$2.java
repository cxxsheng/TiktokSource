package com.ss.android.ugc.aweme.sticker.repository.internals.downloader;

import X.InterfaceC1357850lKW;
import X.InterfaceC1359280lMp;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final /* synthetic */ class DefaultStickerDownloaderInternal$downloadMusic$2 extends FunctionReferenceImpl implements Function2<InterfaceC1357850lKW, String, Unit> {
    public DefaultStickerDownloaderInternal$downloadMusic$2(Object obj) {
        super(2, obj, InterfaceC1359280lMp.class, "onSuccess", "onSuccess(Lcom/ss/android/ugc/aweme/sticker/IStickerMusic;Ljava/lang/String;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(InterfaceC1357850lKW interfaceC1357850lKW, String str) {
        invoke2(interfaceC1357850lKW, str);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(InterfaceC1357850lKW p0, String str) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        ((InterfaceC1359280lMp) this.receiver).LIZ(p0, str);
    }
}
