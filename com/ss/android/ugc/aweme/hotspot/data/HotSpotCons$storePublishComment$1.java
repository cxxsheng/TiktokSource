package com.ss.android.ugc.aweme.hotspot.data;

import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.hotspot.data.HotSpotCons$storePublishComment$1", f = "HotSpotCons.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class HotSpotCons$storePublishComment$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $hotspotId;
    public final /* synthetic */ Comment $item;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HotSpotCons$storePublishComment$1(String str, Comment comment, Continuation<? super HotSpotCons$storePublishComment$1> continuation) {
        super(2, continuation);
        this.$hotspotId = str;
        this.$item = comment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new HotSpotCons$storePublishComment$1(this.$hotspotId, this.$item, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String jSONString;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            Keva kevaLIZIZ = HotSpotCons.LIZIZ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("hotspot_search_publish_comments_");
            sb.append(this.$hotspotId);
            String[] stringArray = kevaLIZIZ.getStringArray(StringBuilderCache.release(sb), new String[0]);
            Keva kevaLIZIZ2 = HotSpotCons.LIZIZ();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("hotspot_search_publish_comments_");
            sb2.append(this.$hotspotId);
            String strRelease = StringBuilderCache.release(sb2);
            Intrinsics.checkNotNull(stringArray);
            Comment comment = this.$item;
            if (comment != null) {
                jSONString = FormatExtensionKtKt.toJSONString(comment);
            } else {
                jSONString = null;
            }
            kevaLIZIZ2.storeStringArray(strRelease, (String[]) ArraysKt___ArraysJvmKt.plus(stringArray, jSONString));
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
