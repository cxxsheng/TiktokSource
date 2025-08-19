package com.ss.android.ugc.aweme.feed.danmaku.utils;

import X.C0X8C;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.util.ArrayList;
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

@DebugMetadata(c = "com.ss.android.ugc.aweme.feed.danmaku.utils.DanmakuRemoteGuideUtil$tryLoadGuide$1", f = "DanmakuRemoteGuideUtil.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class DanmakuRemoteGuideUtil$tryLoadGuide$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;

    public DanmakuRemoteGuideUtil$tryLoadGuide$1(Continuation<? super DanmakuRemoteGuideUtil$tryLoadGuide$1> continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DanmakuRemoteGuideUtil$tryLoadGuide$1(continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            if (DanmakuRemoteGuideUtil.LIZJ != null) {
                return Unit.INSTANCE;
            }
            String[] stringArrayJustDisk = DanmakuRemoteGuideUtil.LIZ.getStringArrayJustDisk("key_guide_list", new String[0]);
            Intrinsics.checkNotNullExpressionValue(stringArrayJustDisk, "getStringArrayJustDisk(...)");
            ArrayList arrayList = new ArrayList(stringArrayJustDisk.length);
            for (String str : stringArrayJustDisk) {
                Gson gson = GsonUtil.getGson();
                Intrinsics.checkNotNullExpressionValue(gson, "getGson(...)");
                Intrinsics.checkNotNull(str);
                Object objFromJson = GsonProtectorUtils.fromJson(gson, str, (Class<Object>) C0X8C.class);
                Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
                arrayList.add(objFromJson);
            }
            DanmakuRemoteGuideUtil.LIZJ(DanmakuRemoteGuideUtil.LIZ(arrayList));
            DanmakuRemoteGuideUtil.LJII = null;
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
