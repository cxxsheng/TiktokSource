package com.bytedance.ies.ugc.aweme.interest.utils;

import androidx.core.view.MotionEventCompat;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.bytedance.ies.ugc.aweme.interest.utils.ImageUploadUtils", f = "ImageUploadUtils.kt", i = {}, l = {MotionEventCompat.AXIS_GENERIC_5}, m = "uploadImages", n = {}, s = {})
/* loaded from: classes6.dex */
public final class ImageUploadUtils$uploadImages$1 extends ContinuationImpl {
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ ImageUploadUtils this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImageUploadUtils$uploadImages$1(ImageUploadUtils imageUploadUtils, Continuation<? super ImageUploadUtils$uploadImages$1> continuation) {
        super(continuation);
        this.this$0 = imageUploadUtils;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZ(null, this);
    }
}
