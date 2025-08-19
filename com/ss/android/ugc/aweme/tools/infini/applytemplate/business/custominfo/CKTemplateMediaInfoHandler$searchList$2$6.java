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
import kotlin.math.MathKt__MathJVMKt;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.infini.applytemplate.business.custominfo.CKTemplateMediaInfoHandler$searchList$2$6", f = "CKTemplateMediaInfoHandler.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class CKTemplateMediaInfoHandler$searchList$2$6 extends SuspendLambda implements Function2<NPCustomSlotInfo, Continuation<? super String>, Object> {
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ CKTemplateMediaInfoHandler this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CKTemplateMediaInfoHandler$searchList$2$6(CKTemplateMediaInfoHandler cKTemplateMediaInfoHandler, Continuation<? super CKTemplateMediaInfoHandler$searchList$2$6> continuation) {
        super(2, continuation);
        this.this$0 = cKTemplateMediaInfoHandler;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        CKTemplateMediaInfoHandler$searchList$2$6 cKTemplateMediaInfoHandler$searchList$2$6 = new CKTemplateMediaInfoHandler$searchList$2$6(this.this$0, continuation);
        cKTemplateMediaInfoHandler$searchList$2$6.L$0 = obj;
        return cKTemplateMediaInfoHandler$searchList$2$6;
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
            if (compatibleExifInterfaceLJI != null && compatibleExifInterfaceLJI.LJIJI("ExposureTime")) {
                double d = -MathKt__MathJVMKt.log2(compatibleExifInterfaceLJI.LJ("ExposureTime"));
                if (d > 0.0d) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("1/");
                    sb.append(MathKt__MathJVMKt.roundToLong(Math.pow(2.0d, d)));
                    sb.append('s');
                    return StringBuilderCache.release(sb);
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(MathKt__MathJVMKt.roundToLong(Math.pow(2.0d, -d)));
                sb2.append('s');
                return StringBuilderCache.release(sb2);
            }
            return "";
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
