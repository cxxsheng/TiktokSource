package com.ss.android.ugc.aweme.tools.imagetemplate.utils;

import X.C0UBK;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.imagetemplate.utils.ImageTemplateUtils$serialLoadTemplateResources$2", f = "ImageTemplateUtils.kt", i = {0, 1, 1, 1}, l = {133, 153}, m = "invokeSuspend", n = {"startTime", "templateDir", "template", "startTime"}, s = {"J$0", "L$0", "L$1", "J$0"})
/* loaded from: classes11.dex */
public final class ImageTemplateUtils$serialLoadTemplateResources$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super C0UBK>, Object> {
    public final /* synthetic */ ResourceManager $mResourceManager;
    public final /* synthetic */ String $templateId;
    public long J$0;
    public /* synthetic */ Object L$0;
    public Object L$1;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImageTemplateUtils$serialLoadTemplateResources$2(ResourceManager resourceManager, String str, Continuation<? super ImageTemplateUtils$serialLoadTemplateResources$2> continuation) {
        super(2, continuation);
        this.$mResourceManager = resourceManager;
        this.$templateId = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        ImageTemplateUtils$serialLoadTemplateResources$2 imageTemplateUtils$serialLoadTemplateResources$2 = new ImageTemplateUtils$serialLoadTemplateResources$2(this.$mResourceManager, this.$templateId, continuation);
        imageTemplateUtils$serialLoadTemplateResources$2.L$0 = obj;
        return imageTemplateUtils$serialLoadTemplateResources$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super C0UBK> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x010d A[Catch: Exception -> 0x013b, TryCatch #2 {Exception -> 0x013b, blocks: (B:36:0x00e8, B:37:0x00eb, B:39:0x010d, B:14:0x0056, B:15:0x0059, B:18:0x0066, B:20:0x006f, B:25:0x007a, B:27:0x0095, B:29:0x00aa, B:31:0x00b3, B:33:0x00ce, B:49:0x0137, B:50:0x013a, B:11:0x003e, B:28:0x00a6), top: B:58:0x0013, inners: #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x012b A[RETURN] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r16) {
        /*
            Method dump skipped, instructions count: 353
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.imagetemplate.utils.ImageTemplateUtils$serialLoadTemplateResources$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
