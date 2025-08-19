package com.bytedance.ies.popviewmanager;

import X.AbstractC792390Uvy;
import X.C11DC;
import X.C19527511Li;
import X.C792340Uvt;
import X.C792380Uvx;
import X.InterfaceC792330Uvs;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.popviewmanager.persistence.LastLaunchMobScene;
import com.bytedance.ies.popviewmanager.persistence.PopViewMobRepoHelper;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Result;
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

@DebugMetadata(c = "com.bytedance.ies.popviewmanager.PopViewManagerDelegate$stopByScene$1", f = "PopViewManagerDelegate.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes13.dex */
public final class PopViewManagerDelegate$stopByScene$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ InterfaceC792330Uvs $scene;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PopViewManagerDelegate$stopByScene$1(InterfaceC792330Uvs interfaceC792330Uvs, Continuation<? super PopViewManagerDelegate$stopByScene$1> continuation) {
        super(2, continuation);
        this.$scene = interfaceC792330Uvs;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PopViewManagerDelegate$stopByScene$1(this.$scene, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objCreateFailure;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            if (PopViewManagerDelegate.LJIILLIIL.compareAndSet(false, true)) {
                C19527511Li.LIZ(new ALambdaS850S0100000_19(this.$scene, 64));
                PopViewManager.LIZ.getClass();
                if (PopViewManager.LIZIZ().LJJIII) {
                    ConcurrentHashMap<Class<? super Trigger>, C11DC> concurrentHashMap = PopViewManagerDelegate.LJ;
                    InterfaceC792330Uvs interfaceC792330Uvs = this.$scene;
                    for (Map.Entry<Class<? super Trigger>, C11DC> entry : concurrentHashMap.entrySet()) {
                        PopViewManager.LIZ.getClass();
                        if (PopViewManager.LIZIZ().LJJ && interfaceC792330Uvs.LIZ()) {
                            entry.getValue().aG(C792340Uvt.LIZJ);
                        }
                        C11DC value = entry.getValue();
                        C792340Uvt c792340Uvt = C792340Uvt.LIZJ;
                        value.T8(c792340Uvt);
                        PopViewManagerDelegate popViewManagerDelegate = PopViewManagerDelegate.LIZ;
                        Trigger trigger = entry.getValue().getTrigger();
                        popViewManagerDelegate.getClass();
                        PopViewManagerDelegate.LJIJJ(trigger, false, c792340Uvt);
                        PopViewManagerDelegate.LJII.remove(entry.getValue().getTrigger());
                    }
                } else {
                    Collection<Trigger> collectionValues = PopViewManagerDelegate.LIZLLL.values();
                    Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
                    InterfaceC792330Uvs interfaceC792330Uvs2 = this.$scene;
                    for (Trigger trigger2 : collectionValues) {
                        C11DC c11dc = PopViewManagerDelegate.LJ.get(trigger2.getClass());
                        if (c11dc != null) {
                            PopViewManager.LIZ.getClass();
                            if (PopViewManager.LIZIZ().LJJ && interfaceC792330Uvs2.LIZ()) {
                                c11dc.aG(C792340Uvt.LIZJ);
                            }
                            c11dc.T8(C792340Uvt.LIZJ);
                        }
                        PopViewManagerDelegate popViewManagerDelegate2 = PopViewManagerDelegate.LIZ;
                        Intrinsics.checkNotNull(trigger2);
                        C792340Uvt c792340Uvt2 = C792340Uvt.LIZJ;
                        popViewManagerDelegate2.getClass();
                        PopViewManagerDelegate.LJIJJ(trigger2, false, c792340Uvt2);
                        PopViewManagerDelegate.LJII.remove(trigger2);
                    }
                }
                MobHelper mobHelper = MobHelper.LIZ;
                InterfaceC792330Uvs scene = this.$scene;
                mobHelper.getClass();
                Intrinsics.checkNotNullParameter(scene, "scene");
                PopViewManager.LIZ.getClass();
                Function2<String, HashMap<String, String>, Unit> function2 = PopViewManager.LIZIZ().LJIILIIL;
                if (function2 != null) {
                    String key = scene.getSceneId();
                    ((ConcurrentHashMap) MobHelper.LIZJ.getValue()).put(key, Long.valueOf(System.currentTimeMillis()));
                    HashMap<String, String> map = new HashMap<>();
                    map.put(Scene.SCENE_SERVICE, key);
                    map.put("type", StopMobType.BEGIN.getValue());
                    function2.invoke("popview_stop", map);
                    PopViewMobRepoHelper.LIZ.getClass();
                    Intrinsics.checkNotNullParameter(key, "key");
                    PopViewMobRepoHelper.LIZIZ(LastLaunchMobScene.FirstStore);
                    try {
                        AbstractC792390Uvy abstractC792390Uvy = PopViewMobRepoHelper.LJ;
                        if (abstractC792390Uvy != null) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("stop_");
                            sb.append(key);
                            String key2 = StringBuilderCache.release(sb);
                            String json = PopViewMobRepoHelper.LIZJ.toJson(map);
                            Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
                            Intrinsics.checkNotNullParameter(key2, "key");
                            ((C792380Uvx) abstractC792390Uvy).LIZ.storeString(key2, json);
                            objCreateFailure = Unit.INSTANCE;
                        } else {
                            objCreateFailure = null;
                        }
                        Result.m1866constructorimpl(objCreateFailure);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.ie.popviewmanager.per2.PopViewMobRepoHelper", "storePopViewStopMsg", "java/lang/Throwable", ProfileManager.VERSION);
                        objCreateFailure = ResultKt.createFailure(th);
                        Result.m1866constructorimpl(objCreateFailure);
                    }
                    Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                    if (thM1869exceptionOrNullimpl != null) {
                        IExceptionHandlerKt.LIZIZ("storePopViewStopMsg", thM1869exceptionOrNullimpl, true);
                    }
                }
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
