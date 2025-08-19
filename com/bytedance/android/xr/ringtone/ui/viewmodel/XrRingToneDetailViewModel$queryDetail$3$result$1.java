package com.bytedance.android.xr.ringtone.ui.viewmodel;

import X.C09E0;
import X.C533380KpB;
import com.bytedance.android.xr.ringtone.net.IXrRingToneApi;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.ss.android.ugc.aweme.music.model.MusicDetailList;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.bytedance.android.xr.ringtone.ui.viewmodel.XrRingToneDetailViewModel$queryDetail$3$result$1", f = "XrRingToneDetailViewModel.kt", i = {}, l = {40}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class XrRingToneDetailViewModel$queryDetail$3$result$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super MusicDetailList>, Object> {
    public final /* synthetic */ String $musicId;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XrRingToneDetailViewModel$queryDetail$3$result$1(String str, Continuation<? super XrRingToneDetailViewModel$queryDetail$3$result$1> continuation) {
        super(2, continuation);
        this.$musicId = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new XrRingToneDetailViewModel$queryDetail$3$result$1(this.$musicId, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super MusicDetailList> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            IXrRingToneApi iXrRingToneApi = C533380KpB.LIZ;
            IXrRingToneApi iXrRingToneApi2 = C533380KpB.LIZ;
            Map<String, String> mapMapOf = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("music_ids", GsonProtectorUtils.toJson(C09E0.LIZ(), CollectionsKt__CollectionsJVMKt.listOf(this.$musicId))));
            this.label = 1;
            obj = iXrRingToneApi2.queryMusicList(mapMapOf, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return obj;
    }
}
