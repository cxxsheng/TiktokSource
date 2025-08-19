package com.ss.android.ugc.aweme.album.importpipeline.processors;

import X.C1879610yu4;
import X.C1879630yu6;
import X.C1879650yu8;
import X.C1880220yv3;
import X.C1880290yvA;
import X.C2255171D8m;
import X.C756160Ted;
import X.InterfaceC1880350yvG;
import android.graphics.Bitmap;
import android.graphics.Color;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.initializer.AVServiceProxyImpl;
import com.ss.android.ugc.aweme.serviceimpl.FamiliarToolsToolsServiceImpl;
import java.util.ArrayList;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.album.importpipeline.processors.FilePickColorProcessor$doSyncAfter$2", f = "FilePickColorProcessor.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes32.dex */
public final class FilePickColorProcessor$doSyncAfter$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ C1879630yu6 $output;
    public final /* synthetic */ C1880220yv3 $pipelineContext;
    public final /* synthetic */ C1880290yvA $taskContext;
    public int label;
    public final /* synthetic */ FilePickColorProcessor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FilePickColorProcessor$doSyncAfter$2(FilePickColorProcessor filePickColorProcessor, C1880290yvA c1880290yvA, C1879630yu6 c1879630yu6, C1880220yv3 c1880220yv3, Continuation<? super FilePickColorProcessor$doSyncAfter$2> continuation) {
        super(2, continuation);
        this.this$0 = filePickColorProcessor;
        this.$taskContext = c1880290yvA;
        this.$output = c1879630yu6;
        this.$pipelineContext = c1880220yv3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FilePickColorProcessor$doSyncAfter$2(this.this$0, this.$taskContext, this.$output, this.$pipelineContext, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean z;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            this.this$0.LIZIZ().LIZJ(this.$taskContext);
            try {
                String string = this.$taskContext.LIZ.LIZ.toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                C756160Ted c756160Ted = this.$output.LIZIZ;
                C1879610yu4 c1879610yu4 = C1879610yu4.LIZ;
                if (!c756160Ted.LJIIL) {
                    z = true;
                } else {
                    z = false;
                }
                Bitmap bitmapLIZIZ = C1879610yu4.LIZIZ(c756160Ted.LIZ, string, c756160Ted.LIZIZ, c756160Ted.LIZLLL, z, c756160Ted.LJIILIIL);
                if (bitmapLIZIZ == null) {
                    bitmapLIZIZ = c1879610yu4.LIZ(string);
                }
                ((C1879650yu8) AVServiceProxyImpl.createIAVServiceProxybyMonsterPlugin(false).getStoryPublishService()).getClass();
                FamiliarToolsToolsServiceImpl.LJIIIZ().LJFF();
                C2255171D8m c2255171D8m = C2255171D8m.LIZ;
                Intrinsics.checkNotNull(bitmapLIZIZ);
                int[] iArrLJII = c2255171D8m.LJII(bitmapLIZIZ, false);
                FilePickColorProcessor filePickColorProcessor = this.this$0;
                ArrayList arrayList = new ArrayList(iArrLJII.length);
                for (int i : iArrLJII) {
                    float[] fArr = new float[3];
                    Color.colorToHSV(i, fArr);
                    filePickColorProcessor.getClass();
                    if (fArr[2] > 0.8f || fArr[1] <= 0.0f) {
                        float f = fArr[1];
                        if (f == 0.0f) {
                            fArr[2] = 0.5f;
                        } else if (f > 0.0f) {
                            fArr[1] = f + 0.3f;
                            fArr[2] = 0.8f;
                        }
                    }
                    fArr[1] = Math.min(fArr[1], 0.6f);
                    fArr[2] = Math.min(fArr[2], 0.4f);
                    arrayList.add(Boxing.boxInt(Color.HSVToColor(fArr)));
                }
                this.$output.LJIIIZ(TuplesKt.to(arrayList.get(0), arrayList.get(1)));
                this.this$0.LIZIZ().LIZLLL(this.$taskContext);
                C1880220yv3 c1880220yv3 = this.$pipelineContext;
                InterfaceC1880350yvG interfaceC1880350yvG = c1880220yv3.LJFF;
                if (interfaceC1880350yvG != null) {
                    interfaceC1880350yvG.LIZ(c1880220yv3, this.this$0.LJ);
                    return Unit.INSTANCE;
                }
                return null;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.al.imp2.processors.FilePickColorProcessor$doSyncAfter$2", "invokeSuspend", "java/lang/Exception", ProfileManager.VERSION);
                this.this$0.LIZIZ().LIZIZ(this.$taskContext, e);
                return Unit.INSTANCE;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
