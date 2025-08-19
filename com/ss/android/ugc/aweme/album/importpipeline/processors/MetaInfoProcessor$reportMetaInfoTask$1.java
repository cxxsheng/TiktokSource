package com.ss.android.ugc.aweme.album.importpipeline.processors;

import X.C1880570yvc;
import X.C756160Ted;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.tools.utils.FileAdapterUtils;
import com.ss.android.vesdk.VEUtils;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS20S1400000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.album.importpipeline.processors.MetaInfoProcessor$reportMetaInfoTask$1", f = "MetaInfoProcessor.kt", i = {0, 0, 0}, l = {78}, m = "invokeSuspend", n = {"mimeType", "imgMimeType", "error"}, s = {"L$0", "L$1", "L$2"})
/* loaded from: classes9.dex */
public final class MetaInfoProcessor$reportMetaInfoTask$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ C1880570yvc $rawResource;
    public final /* synthetic */ C756160Ted $result;
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MetaInfoProcessor$reportMetaInfoTask$1(C1880570yvc c1880570yvc, C756160Ted c756160Ted, Continuation<? super MetaInfoProcessor$reportMetaInfoTask$1> continuation) {
        super(2, continuation);
        this.$rawResource = c1880570yvc;
        this.$result = c756160Ted;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MetaInfoProcessor$reportMetaInfoTask$1(this.$rawResource, this.$result, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String mimeType;
        Ref.ObjectRef objectRef;
        Ref.BooleanRef booleanRef;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                booleanRef = (Ref.BooleanRef) this.L$2;
                objectRef = (Ref.ObjectRef) this.L$1;
                mimeType = (String) this.L$0;
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            C1880570yvc c1880570yvc = this.$rawResource;
            int i2 = c1880570yvc.LIZIZ;
            mimeType = VEUtils.getMimeType(c1880570yvc.toString());
            objectRef = new Ref.ObjectRef();
            objectRef.element = "";
            booleanRef = new Ref.BooleanRef();
            Intrinsics.checkNotNull(mimeType);
            if (StringsKt__StringsJVMKt.startsWith(mimeType, "image", true) && i2 != 1) {
                booleanRef.element = true;
                BitmapFactory.Options options = new BitmapFactory.Options();
                options.inJustDecodeBounds = true;
                Bitmap bitmapLIZLLL = FileAdapterUtils.LIZLLL(this.$rawResource.toString(), options);
                if (bitmapLIZLLL != null) {
                    bitmapLIZLLL.recycle();
                }
                String str = options.outMimeType;
                T t2 = str;
                if (str == null) {
                    t2 = "unknown";
                }
                objectRef.element = t2;
            }
            if (StringsKt__StringsJVMKt.startsWith(mimeType, UGCMonitor.TYPE_VIDEO, true) && i2 != 2) {
                booleanRef.element = true;
            }
        }
        CreativeMonitorExperiment.LJII("tarot_meta_info_task", new ALambdaS20S1400000_16(mimeType, (String) this.$rawResource, (C1880570yvc) booleanRef, (Ref.BooleanRef) objectRef, (Ref.ObjectRef<String>) this.$result, (C756160Ted) 0));
        return Unit.INSTANCE;
    }
}
