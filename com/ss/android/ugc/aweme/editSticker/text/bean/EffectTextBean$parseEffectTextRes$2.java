package com.ss.android.ugc.aweme.editSticker.text.bean;

import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.editSticker.text.bean.EffectTextBean$parseEffectTextRes$2", f = "EffectTextBean.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class EffectTextBean$parseEffectTextRes$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ List<EffectTextFontBean> $fontBeanList;
    public int label;
    public final /* synthetic */ EffectTextBean this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EffectTextBean$parseEffectTextRes$2(EffectTextBean effectTextBean, List<EffectTextFontBean> list, Continuation<? super EffectTextBean$parseEffectTextRes$2> continuation) {
        super(2, continuation);
        this.this$0 = effectTextBean;
        this.$fontBeanList = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new EffectTextBean$parseEffectTextRes$2(this.this$0, this.$fontBeanList, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00ea A[Catch: Exception -> 0x00f9, TryCatch #0 {Exception -> 0x00f9, blocks: (B:5:0x0013, B:7:0x001b, B:9:0x0043, B:10:0x0050, B:12:0x0056, B:13:0x006f, B:14:0x0089, B:16:0x008d, B:18:0x0093, B:19:0x00a0, B:21:0x00a6, B:23:0x00b2, B:24:0x00b8, B:28:0x00c4, B:29:0x00cd, B:31:0x00d3, B:33:0x00e6, B:35:0x00f0, B:37:0x00f6, B:34:0x00ea, B:26:0x00be), top: B:46:0x0013 }] */
    /* JADX WARN: Type inference failed for: r5v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.util.ArrayList] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r11) {
        /*
            Method dump skipped, instructions count: 281
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.editSticker.text.bean.EffectTextBean$parseEffectTextRes$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
