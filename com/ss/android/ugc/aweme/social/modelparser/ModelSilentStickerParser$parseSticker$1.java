package com.ss.android.ugc.aweme.social.modelparser;

import com.xiaomi.camera.sdk.BuildConfig;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.social.modelparser.ModelSilentStickerParser", f = "ModelSilentStickerParser.kt", i = {0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2}, l = {106, 115, BuildConfig.VERSION_CODE}, m = "parseSticker", n = {"this", "context", "param", "stickersData", "width", "height", "this", "context", "param", "stickersData", "width", "height", "this", "context", "param", "stickersData", "width", "height"}, s = {"L$0", "L$1", "L$2", "L$3", "I$0", "I$1", "L$0", "L$1", "L$2", "L$3", "I$0", "I$1", "L$0", "L$1", "L$2", "L$3", "I$0", "I$1"})
/* loaded from: classes49.dex */
public final class ModelSilentStickerParser$parseSticker$1 extends ContinuationImpl {
    public int I$0;
    public int I$1;
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public Object L$4;
    public Object L$5;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ ModelSilentStickerParser this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ModelSilentStickerParser$parseSticker$1(ModelSilentStickerParser modelSilentStickerParser, Continuation<? super ModelSilentStickerParser$parseSticker$1> continuation) {
        super(continuation);
        this.this$0 = modelSilentStickerParser;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZ(null, 0, 0, null, this);
    }
}
