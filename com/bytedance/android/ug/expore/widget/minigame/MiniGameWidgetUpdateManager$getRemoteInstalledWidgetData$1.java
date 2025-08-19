package com.bytedance.android.ug.expore.widget.minigame;

import X.C529310Kic;
import X.C537910KwU;
import com.bytedance.android.ug.expore.widget.minigame.CommonKVStorageResp;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.ies.ugc.statisticlogger.DeviceidManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.example.ug.explore.api.keva.MiniGameWidgetKevaManager;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Deferred;

@DebugMetadata(c = "com.bytedance.android.ug.expore.widget.minigame.MiniGameWidgetUpdateManager$getRemoteInstalledWidgetData$1", f = "MiniGameWidgetUpdateManager.kt", i = {}, l = {97}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class MiniGameWidgetUpdateManager$getRemoteInstalledWidgetData$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Ref.ObjectRef<C537910KwU> $data;
    public final /* synthetic */ int $widgetId;
    public /* synthetic */ Object L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MiniGameWidgetUpdateManager$getRemoteInstalledWidgetData$1(Ref.ObjectRef<C537910KwU> objectRef, int i, Continuation<? super MiniGameWidgetUpdateManager$getRemoteInstalledWidgetData$1> continuation) {
        super(2, continuation);
        this.$data = objectRef;
        this.$widgetId = i;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        MiniGameWidgetUpdateManager$getRemoteInstalledWidgetData$1 miniGameWidgetUpdateManager$getRemoteInstalledWidgetData$1 = new MiniGameWidgetUpdateManager$getRemoteInstalledWidgetData$1(this.$data, this.$widgetId, continuation);
        miniGameWidgetUpdateManager$getRemoteInstalledWidgetData$1.L$0 = obj;
        return miniGameWidgetUpdateManager$getRemoteInstalledWidgetData$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Ref.ObjectRef<C537910KwU> objectRef;
        T t2;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                objectRef = (Ref.ObjectRef) this.L$0;
                ResultKt.throwOnFailure(obj);
                t2 = obj;
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            objectRef = this.$data;
            Deferred deferredAsync$default = BuildersKt__Builders_commonKt.async$default(coroutineScope, null, null, new AnonymousClass1(this.$widgetId, null), 3, null);
            this.L$0 = objectRef;
            this.label = 1;
            Object objAwait = deferredAsync$default.await(this);
            t2 = objAwait;
            if (objAwait == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        objectRef.element = t2;
        return Unit.INSTANCE;
    }

    @DebugMetadata(c = "com.bytedance.android.ug.expore.widget.minigame.MiniGameWidgetUpdateManager$getRemoteInstalledWidgetData$1$1", f = "MiniGameWidgetUpdateManager.kt", i = {}, l = {97}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.bytedance.android.ug.expore.widget.minigame.MiniGameWidgetUpdateManager$getRemoteInstalledWidgetData$1$1, reason: invalid class name */
    /* loaded from: classes5.dex */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super C537910KwU>, Object> {
        public final /* synthetic */ int $widgetId;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(int i, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$widgetId = i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$widgetId, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super C537910KwU> continuation) {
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
                int i2 = this.$widgetId;
                this.label = 1;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("getInstalledWidgetDataSync widgetId:");
                sb.append(i2);
                ALog.i("DesktopIconMiniGameAction", StringBuilderCache.release(sb));
                String strTryGetDeviceId = DeviceidManager.INSTANCE.tryGetDeviceId();
                String strValueOf = String.valueOf(AppContextManager.INSTANCE.getAppId());
                if (strTryGetDeviceId != null && strTryGetDeviceId.length() != 0 && strValueOf.length() != 0 && i2 != 0) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(strTryGetDeviceId);
                    sb2.append('_');
                    sb2.append(strValueOf);
                    sb2.append('_');
                    sb2.append(i2);
                    String strRelease = StringBuilderCache.release(sb2);
                    MiniGameWidgetApi miniGameWidgetApi = (MiniGameWidgetApi) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder("https://minigame.zijieapi.com").build().create(MiniGameWidgetApi.class);
                    final SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt__IntrinsicsJvmKt.intercepted(this));
                    miniGameWidgetApi.remoteKVStorage(new C529310Kic("android_bubble", "GET", strRelease, "")).subscribe(new Observer<CommonKVStorageResp>() { // from class: X.0Kid
                        @Override // io.reactivex.Observer
                        public final void onComplete() {
                            ALog.i("DesktopIconMiniGameAction", "getInstalledWidgetDataSync onComplete");
                        }

                        @Override // io.reactivex.Observer
                        public final void onSubscribe(Disposable d) {
                            Intrinsics.checkNotNullParameter(d, "d");
                            ALog.i("DesktopIconMiniGameAction", "getInstalledWidgetDataSync onSubscribe");
                        }

                        @Override // io.reactivex.Observer
                        public final void onError(Throwable e) {
                            Intrinsics.checkNotNullParameter(e, "e");
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("getInstalledWidgetDataSync failed，error: ");
                            sb3.append(e.getMessage());
                            ALog.i("DesktopIconMiniGameAction", StringBuilderCache.release(sb3));
                            Continuation<C537910KwU> continuation = safeContinuation;
                            Result.m1866constructorimpl(null);
                            continuation.resumeWith(null);
                        }

                        @Override // io.reactivex.Observer
                        public final void onNext(CommonKVStorageResp commonKVStorageResp) {
                            String value;
                            boolean z;
                            CommonKVStorageResp t2 = commonKVStorageResp;
                            Intrinsics.checkNotNullParameter(t2, "t");
                            String values = t2.getValues();
                            if (values != null) {
                                value = StringsKt__StringsJVMKt.replace$default(values, "\\\"", "\"", false, 4, (Object) null);
                            } else {
                                value = null;
                            }
                            if (value != null && value.length() != 0) {
                                z = false;
                            } else {
                                z = true;
                            }
                            if (z) {
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append("getInstalledWidgetDataSync failed，");
                                sb3.append(t2.getErrorNo());
                                sb3.append(' ');
                                sb3.append(t2.getErrorMsg());
                                ALog.i("DesktopIconMiniGameAction", StringBuilderCache.release(sb3));
                                Continuation<C537910KwU> continuation = safeContinuation;
                                Result.m1866constructorimpl(null);
                                continuation.resumeWith(null);
                                return;
                            }
                            Lazy lazy = MiniGameWidgetKevaManager.LIZ;
                            Intrinsics.checkNotNullParameter(value, "value");
                            C537910KwU c537910KwU = (C537910KwU) GsonUtil.fromJson(value, C537910KwU.class);
                            String strLIZJ = c537910KwU.LIZJ();
                            if (strLIZJ != null && strLIZJ.length() != 0) {
                                MiniGameWidgetKevaManager.LIZIZ().storeString(c537910KwU.LIZJ(), value);
                                StringBuilder sb4 = StringBuilderCache.get();
                                sb4.append("getInstalledWidgetDataSync success， widget id: ");
                                sb4.append(c537910KwU.LJFF());
                                sb4.append(" mpId: ");
                                sb4.append(c537910KwU.LIZJ());
                                ALog.i("DesktopIconMiniGameAction", StringBuilderCache.release(sb4));
                                Continuation<C537910KwU> continuation2 = safeContinuation;
                                Result.m1866constructorimpl(c537910KwU);
                                continuation2.resumeWith(c537910KwU);
                                return;
                            }
                            StringBuilder sb5 = StringBuilderCache.get();
                            sb5.append("getInstalledWidgetDataSync failed， data is null value:");
                            sb5.append(value);
                            ALog.i("DesktopIconMiniGameAction", StringBuilderCache.release(sb5));
                            Continuation<C537910KwU> continuation3 = safeContinuation;
                            Result.m1866constructorimpl(null);
                            continuation3.resumeWith(null);
                        }
                    });
                    obj = safeContinuation.getOrThrow();
                    if (obj == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                        DebugProbesKt.probeCoroutineSuspended(this);
                    }
                } else {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("getInstalledWidgetDataSync failed deviceId:");
                    sb3.append(strTryGetDeviceId);
                    sb3.append(", appId:");
                    sb3.append(strValueOf);
                    sb3.append(", widgetId:");
                    sb3.append(i2);
                    ALog.i("DesktopIconMiniGameAction", StringBuilderCache.release(sb3));
                    obj = null;
                }
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return obj;
        }
    }
}
