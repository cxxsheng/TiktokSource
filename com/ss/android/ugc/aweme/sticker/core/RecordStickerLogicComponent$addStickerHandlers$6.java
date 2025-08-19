package com.ss.android.ugc.aweme.sticker.core;

import com.ss.android.vesdk.VESDK;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes9.dex */
public /* synthetic */ class RecordStickerLogicComponent$addStickerHandlers$6 extends FunctionReferenceImpl implements Function0<String> {
    public static final RecordStickerLogicComponent$addStickerHandlers$6 INSTANCE = new RecordStickerLogicComponent$addStickerHandlers$6();

    public RecordStickerLogicComponent$addStickerHandlers$6() {
        super(0, VESDK.class, "getEffectSDKVer", "getEffectSDKVer()Ljava/lang/String;", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return VESDK.getEffectSDKVer();
    }
}
