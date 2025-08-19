package com.ss.android.ugc.aweme.tools.infini.applytemplate.business.custominfo;

import com.bytedance.creationkit.jni.NPCustomSlotInfo;
import com.bytedance.memoryx.StringBuilderCache;
import java.com.ss.android.ugc.aweme.utils.CompatibleExifInterface;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.infini.applytemplate.business.custominfo.CKTemplateMediaInfoHandler$searchList$2$4", f = "CKTemplateMediaInfoHandler.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class CKTemplateMediaInfoHandler$searchList$2$4 extends SuspendLambda implements Function2<NPCustomSlotInfo, Continuation<? super String>, Object> {
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ CKTemplateMediaInfoHandler this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CKTemplateMediaInfoHandler$searchList$2$4(CKTemplateMediaInfoHandler cKTemplateMediaInfoHandler, Continuation<? super CKTemplateMediaInfoHandler$searchList$2$4> continuation) {
        super(2, continuation);
        this.this$0 = cKTemplateMediaInfoHandler;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        CKTemplateMediaInfoHandler$searchList$2$4 cKTemplateMediaInfoHandler$searchList$2$4 = new CKTemplateMediaInfoHandler$searchList$2$4(this.this$0, continuation);
        cKTemplateMediaInfoHandler$searchList$2$4.L$0 = obj;
        return cKTemplateMediaInfoHandler$searchList$2$4;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(NPCustomSlotInfo nPCustomSlotInfo, Continuation<? super String> continuation) {
        return ((BaseContinuationImpl) create(nPCustomSlotInfo, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            CompatibleExifInterface compatibleExifInterfaceLJI = this.this$0.LJI((NPCustomSlotInfo) this.L$0);
            if (compatibleExifInterfaceLJI != null && compatibleExifInterfaceLJI.LJIJI("PhotographicSensitivity")) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("ISO");
                sb.append(compatibleExifInterfaceLJI.LIZJ("PhotographicSensitivity"));
                return StringBuilderCache.release(sb);
            }
            return "";
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
