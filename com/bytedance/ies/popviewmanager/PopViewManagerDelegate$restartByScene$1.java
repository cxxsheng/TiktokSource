package com.bytedance.ies.popviewmanager;

import X.AbstractC792390Uvy;
import X.C19527511Li;
import X.C792380Uvx;
import X.InterfaceC792330Uvs;
import com.bytedance.ies.popviewmanager.persistence.PopViewMobRepoHelper;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import java.util.HashMap;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS850S0100000_19;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.bytedance.ies.popviewmanager.PopViewManagerDelegate$restartByScene$1", f = "PopViewManagerDelegate.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes13.dex */
public final class PopViewManagerDelegate$restartByScene$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ InterfaceC792330Uvs $scene;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PopViewManagerDelegate$restartByScene$1(InterfaceC792330Uvs interfaceC792330Uvs, Continuation<? super PopViewManagerDelegate$restartByScene$1> continuation) {
        super(2, continuation);
        this.$scene = interfaceC792330Uvs;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PopViewManagerDelegate$restartByScene$1(this.$scene, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        long jCurrentTimeMillis;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            if (PopViewManagerDelegate.LJIILLIIL.compareAndSet(true, false)) {
                C19527511Li.LIZ(new ALambdaS850S0100000_19(this.$scene, 63));
                MobHelper mobHelper = MobHelper.LIZ;
                InterfaceC792330Uvs scene = this.$scene;
                StopMobType type = StopMobType.END;
                mobHelper.getClass();
                Intrinsics.checkNotNullParameter(scene, "scene");
                Intrinsics.checkNotNullParameter(type, "type");
                PopViewManager.LIZ.getClass();
                Function2<String, HashMap<String, String>, Unit> function2 = PopViewManager.LIZIZ().LJIILIIL;
                if (function2 != null) {
                    String key = scene.getSceneId();
                    Long l = (Long) ((ConcurrentHashMap) MobHelper.LIZJ.getValue()).remove(key);
                    if (l != null) {
                        jCurrentTimeMillis = System.currentTimeMillis() - l.longValue();
                    } else {
                        jCurrentTimeMillis = -1;
                    }
                    HashMap<String, String> map = new HashMap<>();
                    map.put(Scene.SCENE_SERVICE, key);
                    map.put("type", type.getValue());
                    map.put("duration", String.valueOf(jCurrentTimeMillis));
                    function2.invoke("popview_stop", map);
                    PopViewMobRepoHelper.LIZ.getClass();
                    Intrinsics.checkNotNullParameter(key, "key");
                    AbstractC792390Uvy abstractC792390Uvy = PopViewMobRepoHelper.LJ;
                    if (abstractC792390Uvy != null) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("stop_");
                        sb.append(key);
                        String key2 = StringBuilderCache.release(sb);
                        Intrinsics.checkNotNullParameter(key2, "key");
                        ((C792380Uvx) abstractC792390Uvy).LIZ.erase(key2);
                    }
                }
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
