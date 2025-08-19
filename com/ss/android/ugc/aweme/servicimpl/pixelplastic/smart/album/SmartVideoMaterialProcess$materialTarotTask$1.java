package com.ss.android.ugc.aweme.servicimpl.pixelplastic.smart.album;

import X.C756170Tee;
import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.servicimpl.pixelplastic.smart.album.SmartVideoMaterialProcess$materialTarotTask$1", f = "AlbumAutoFilmMaterialProcess.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes9.dex */
public final class SmartVideoMaterialProcess$materialTarotTask$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Function2<List<C756170Tee>, String, Unit> $callBack;
    public final /* synthetic */ List<MediaModel> $selectMediaModel;
    public int label;
    public final /* synthetic */ SmartVideoMaterialProcess this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public SmartVideoMaterialProcess$materialTarotTask$1(List<? extends MediaModel> list, SmartVideoMaterialProcess smartVideoMaterialProcess, Function2<? super List<C756170Tee>, ? super String, Unit> function2, Continuation<? super SmartVideoMaterialProcess$materialTarotTask$1> continuation) {
        super(2, continuation);
        this.$selectMediaModel = list;
        this.this$0 = smartVideoMaterialProcess;
        this.$callBack = function2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SmartVideoMaterialProcess$materialTarotTask$1(this.$selectMediaModel, this.this$0, this.$callBack, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x00b3 A[Catch: Exception -> 0x0157, TryCatch #0 {Exception -> 0x0157, blocks: (B:5:0x000a, B:6:0x0017, B:8:0x001e, B:11:0x002a, B:15:0x003e, B:16:0x0041, B:18:0x0045, B:21:0x0057, B:22:0x005b, B:24:0x0061, B:25:0x0065, B:27:0x0072, B:28:0x0082, B:30:0x0088, B:35:0x00a9, B:78:0x014f, B:37:0x00b3, B:38:0x00bb, B:40:0x00c1, B:42:0x00c9, B:43:0x00cc, B:44:0x00d2, B:46:0x00d9, B:48:0x00f2, B:50:0x00fa, B:53:0x0102, B:55:0x0108, B:57:0x010d, B:60:0x0113, B:62:0x011a, B:64:0x0126, B:66:0x012c, B:68:0x0132, B:70:0x0136, B:72:0x013a, B:74:0x013e, B:75:0x0140, B:59:0x0111, B:31:0x009b, B:33:0x009f, B:34:0x00a4), top: B:85:0x000a }] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0126 A[Catch: Exception -> 0x0157, TryCatch #0 {Exception -> 0x0157, blocks: (B:5:0x000a, B:6:0x0017, B:8:0x001e, B:11:0x002a, B:15:0x003e, B:16:0x0041, B:18:0x0045, B:21:0x0057, B:22:0x005b, B:24:0x0061, B:25:0x0065, B:27:0x0072, B:28:0x0082, B:30:0x0088, B:35:0x00a9, B:78:0x014f, B:37:0x00b3, B:38:0x00bb, B:40:0x00c1, B:42:0x00c9, B:43:0x00cc, B:44:0x00d2, B:46:0x00d9, B:48:0x00f2, B:50:0x00fa, B:53:0x0102, B:55:0x0108, B:57:0x010d, B:60:0x0113, B:62:0x011a, B:64:0x0126, B:66:0x012c, B:68:0x0132, B:70:0x0136, B:72:0x013a, B:74:0x013e, B:75:0x0140, B:59:0x0111, B:31:0x009b, B:33:0x009f, B:34:0x00a4), top: B:85:0x000a }] */
    /* JADX WARN: Removed duplicated region for block: B:97:0x014a A[SYNTHETIC] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r12) {
        /*
            Method dump skipped, instructions count: 395
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.servicimpl.pixelplastic.smart.album.SmartVideoMaterialProcess$materialTarotTask$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
