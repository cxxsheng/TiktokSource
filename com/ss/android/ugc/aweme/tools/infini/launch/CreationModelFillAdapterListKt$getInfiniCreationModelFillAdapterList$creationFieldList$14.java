package com.ss.android.ugc.aweme.tools.infini.launch;

import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.sticker.StickerInfo;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes11.dex */
public /* synthetic */ class CreationModelFillAdapterListKt$getInfiniCreationModelFillAdapterList$creationFieldList$14 extends FunctionReferenceImpl implements Function1<StickerInfo, Unit> {
    public CreationModelFillAdapterListKt$getInfiniCreationModelFillAdapterList$creationFieldList$14(Object obj) {
        super(1, obj, CreationData.class, "setStickerInfo", "setStickerInfo(Lcom/ss/android/ugc/aweme/sticker/StickerInfo;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(StickerInfo stickerInfo) {
        invoke2(stickerInfo);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(StickerInfo stickerInfo) {
        ((BaseShortVideoContext) this.receiver).setStickerInfo(stickerInfo);
    }
}
