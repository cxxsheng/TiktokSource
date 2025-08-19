package com.ss.android.ugc.aweme.music.collect;

import X.C538950KyA;
import android.content.SharedPreferences;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.music.model.CollectedMusicList;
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

@DebugMetadata(c = "com.ss.android.ugc.aweme.music.collect.CollectMusicManager$cacheCollectMusic$1", f = "CollectMusicManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class CollectMusicManager$cacheCollectMusic$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ CollectedMusicList $collectMusicList;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CollectMusicManager$cacheCollectMusic$1(CollectedMusicList collectedMusicList, Continuation<? super CollectMusicManager$cacheCollectMusic$1> continuation) {
        super(2, continuation);
        this.$collectMusicList = collectedMusicList;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CollectMusicManager$cacheCollectMusic$1(this.$collectMusicList, continuation);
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
            C538950KyA c538950KyA = C538950KyA.LIZIZ;
            C538950KyA c538950KyA2 = C538950KyA.LIZIZ;
            String json = GsonProtectorUtils.toJson(new Gson(), this.$collectMusicList);
            Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
            c538950KyA2.getClass();
            SharedPreferences.Editor editorEdit = c538950KyA2.LIZ.edit();
            editorEdit.putString("collect_music_list", json);
            editorEdit.apply();
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
