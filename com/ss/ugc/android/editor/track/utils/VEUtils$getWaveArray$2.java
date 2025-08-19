package com.ss.ugc.android.editor.track.utils;

import X.C522840KVr;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ttve.model.VEMusicWaveBean;
import com.ss.android.vesdk.VEUtils;
import java.util.HashMap;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.ugc.android.editor.track.utils.VEUtils$getWaveArray$2", f = "VEUtils.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class VEUtils$getWaveArray$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super float[]>, Object> {
    public final /* synthetic */ String $path;
    public final /* synthetic */ int $pointCount;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VEUtils$getWaveArray$2(String str, int i, Continuation<? super VEUtils$getWaveArray$2> continuation) {
        super(2, continuation);
        this.$path = str;
        this.$pointCount = i;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new VEUtils$getWaveArray$2(this.$path, this.$pointCount, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super float[]> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        float[] waveBean;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.$path);
            sb.append(this.$pointCount);
            String strRelease = StringBuilderCache.release(sb);
            HashMap<String, float[]> map = C522840KVr.LIZ;
            if (map.get(strRelease) != null) {
                float[] fArr = map.get(strRelease);
                Intrinsics.checkNotNull(fArr);
                return fArr;
            }
            VEMusicWaveBean musicWaveData = VEUtils.getMusicWaveData(this.$path, 2, this.$pointCount);
            if (musicWaveData == null || (waveBean = musicWaveData.getWaveBean()) == null) {
                waveBean = new float[0];
            }
            map.put(strRelease, waveBean);
            return waveBean;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
