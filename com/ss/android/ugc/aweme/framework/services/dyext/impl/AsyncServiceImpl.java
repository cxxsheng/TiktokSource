package com.ss.android.ugc.aweme.framework.services.dyext.impl;

import X.C1281390jLC;
import android.os.Handler;
import android.util.Log;
import com.bytedance.ies.ugc.aweme.plugin.monitor.PluginMonitorEntrance;
import com.bytedance.ies.ugc.aweme.plugin.service.IPluginService;
import com.bytedance.ies.ugc.aweme.plugin.v2.PluginLoadTask;
import com.bytedance.ies.ugc.aweme.plugin.v2.abs.PluginLoadFailCallback;
import com.bytedance.ies.ugc.aweme.plugin.v2.abs.PluginLoadSuccessCallback;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.Hive;
import com.bytedance.ies.ugc.aweme.plugin.v2.service.IPluginInternalService;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.framework.services.dyext.AsyncResult;
import com.ss.android.ugc.aweme.framework.services.dyext.DeferredJob;
import com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt;
import com.ss.android.ugc.aweme.framework.services.dyext.api.IAsyncService;
import com.ss.android.ugc.aweme.framework.services.dyext.config.PluginLoadConfig;
import com.ss.android.ugc.aweme.framework.services.dyext.exception.LoadPluginException;
import com.ss.android.ugc.aweme.framework.services.dyext.utils.CoroutineExtKt;
import com.ss.android.ugc.aweme.framework.services.dyext.utils.PluginUtils;
import com.ss.android.ugc.aweme.framework.services.dyext.utils.SpiExtLogger;
import com.ss.android.ugc.aweme.plugin.OldPluginService;
import com.ss.android.ugc.aweme.plugin.v2.service.MiraPluginInternalServiceImpl;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__IndentKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.NonCancellable;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.ChannelKt;
import kotlinx.coroutines.channels.ChannelResult;

/* loaded from: classes47.dex */
public final class AsyncServiceImpl implements IAsyncService {
    public static final Companion Companion = new Companion();
    public final Lazy coroutineScope$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(156));
    public final IPluginInternalService pluginService = MiraPluginInternalServiceImpl.LJIIL();

    public static final class Companion {
    }

    public static AsyncServiceImpl createNewServiceImplInstanceForSPI() {
        return new AsyncServiceImpl();
    }

    private final CoroutineScope getCoroutineScope() {
        return (CoroutineScope) this.coroutineScope$delegate.getValue();
    }

    public static IAsyncService createIAsyncServicebyMonsterPlugin(boolean z) {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IAsyncService.class, z);
        if (serviceFromMap != null) {
            return (IAsyncService) serviceFromMap;
        }
        return createNewServiceImplInstanceForSPI();
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    @DebugMetadata(c = "com.ss.android.ugc.aweme.framework.services.dyext.impl.AsyncServiceImpl$asyncExecute$1", f = "AsyncServiceImpl.kt", i = {}, l = {85, 89}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.framework.services.dyext.impl.AsyncServiceImpl$asyncExecute$1, reason: invalid class name */
    public static final class AnonymousClass1<R> extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Result<? extends R>>, Object> {
        public final /* synthetic */ Function1<T, R> $block;
        public final /* synthetic */ CoroutineContext $callCoroutineContext;
        public final /* synthetic */ Class<T> $clz;
        public final /* synthetic */ PluginLoadConfig $pluginLoadConfig;
        public final /* synthetic */ String $pluginPackageName;
        public int label;
        public final /* synthetic */ AsyncServiceImpl this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass1(String str, PluginLoadConfig pluginLoadConfig, CoroutineContext coroutineContext, AsyncServiceImpl asyncServiceImpl, Class<T> cls, Function1<? super T, ? extends R> function1, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$pluginPackageName = str;
            this.$pluginLoadConfig = pluginLoadConfig;
            this.$callCoroutineContext = coroutineContext;
            this.this$0 = asyncServiceImpl;
            this.$clz = cls;
            this.$block = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$pluginPackageName, this.$pluginLoadConfig, this.$callCoroutineContext, this.this$0, this.$clz, this.$block, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Result<? extends R>> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @DebugMetadata(c = "com.ss.android.ugc.aweme.framework.services.dyext.impl.AsyncServiceImpl$asyncExecute$1$2", f = "AsyncServiceImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: com.ss.android.ugc.aweme.framework.services.dyext.impl.AsyncServiceImpl$asyncExecute$1$2, reason: invalid class name */
        /* loaded from: classes6.dex */
        public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super R>, Object> {
            public final /* synthetic */ Function1<T, R> $block;
            public final /* synthetic */ Class<T> $clz;
            public final /* synthetic */ String $pluginPackageName;
            public int label;
            public final /* synthetic */ AsyncServiceImpl this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public AnonymousClass2(String str, AsyncServiceImpl asyncServiceImpl, Class<T> cls, Function1<? super T, ? extends R> function1, Continuation<? super AnonymousClass2> continuation) {
                super(2, continuation);
                this.$pluginPackageName = str;
                this.this$0 = asyncServiceImpl;
                this.$clz = cls;
                this.$block = function1;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass2(this.$pluginPackageName, this.this$0, this.$clz, this.$block, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super R> continuation) {
                return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    ServiceManagerExt.ensurePluginInit(this.$pluginPackageName);
                    return this.this$0.doExecute(this.$clz, this.$block);
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            String strRelease;
            String string;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i != 1) {
                    if (i == 2) {
                        ResultKt.throwOnFailure(obj);
                        Result.m1866constructorimpl(obj);
                        return Result.m1865boximpl(obj);
                    }
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            } else {
                ResultKt.throwOnFailure(obj);
                final Channel channelChannel$default = ChannelKt.Channel$default(1, null, null, 6, null);
                PluginLoadTask plugin = Hive.INSTANCE.getPlugin(this.$pluginPackageName);
                final String str = this.$pluginPackageName;
                PluginLoadTask pluginLoadTaskAddOnSuccess = plugin.addOnSuccess(new PluginLoadSuccessCallback() { // from class: com.ss.android.ugc.aweme.framework.services.dyext.impl.AsyncServiceImpl$asyncExecute$1$task$1
                    @Override // com.bytedance.ies.ugc.aweme.plugin.v2.abs.PluginLoadSuccessCallback
                    public final void onSuccess(String str2) {
                        ChannelResult.m3534isSuccessimpl(channelChannel$default.mo3514trySendJP2dKIU(0));
                        SpiExtLogger spiExtLogger = SpiExtLogger.INSTANCE;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("plugin '");
                        sb.append(str);
                        sb.append("' is ready, offer Success");
                        spiExtLogger.i("AsyncServiceImpl", StringBuilderCache.release(sb), false);
                    }
                });
                final String str2 = this.$pluginPackageName;
                PluginLoadTask pluginLoadTaskAddOnFail = pluginLoadTaskAddOnSuccess.addOnFail(new PluginLoadFailCallback() { // from class: com.ss.android.ugc.aweme.framework.services.dyext.impl.AsyncServiceImpl$asyncExecute$1$task$2
                    @Override // com.bytedance.ies.ugc.aweme.plugin.v2.abs.PluginLoadFailCallback
                    public final /* synthetic */ void onInternalFail(String str3, Integer num, Throwable th) {
                        PluginLoadFailCallback.CC.$default$onInternalFail(this, str3, num, th);
                    }

                    @Override // com.bytedance.ies.ugc.aweme.plugin.v2.abs.PluginLoadFailCallback
                    public final void onFail(String str3, int i2) {
                        ChannelResult.m3534isSuccessimpl(channelChannel$default.mo3514trySendJP2dKIU(Integer.valueOf(i2)));
                        SpiExtLogger spiExtLogger = SpiExtLogger.INSTANCE;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("plugin '");
                        sb.append(str2);
                        sb.append("' load failed, typeCode: ");
                        sb.append(i2);
                        spiExtLogger.i("AsyncServiceImpl", StringBuilderCache.release(sb), false);
                    }
                });
                if (!this.$pluginLoadConfig.getWithDialog()) {
                    pluginLoadTaskAddOnFail.LJFF(null);
                }
                if (this.$pluginLoadConfig.delayable()) {
                    C1281390jLC snapshot = this.$pluginLoadConfig.getSnapshot();
                    if (snapshot != null && (string = snapshot.toString()) != null) {
                        pluginLoadTaskAddOnFail.justPrepare(string);
                    } else {
                        pluginLoadTaskAddOnFail.LIZJ();
                    }
                } else {
                    C1281390jLC snapshot2 = this.$pluginLoadConfig.getSnapshot();
                    if (snapshot2 == null || (strRelease = snapshot2.toString()) == null) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("asyncExecute without snapshot: ");
                        sb.append(this.$pluginPackageName);
                        strRelease = StringBuilderCache.release(sb);
                    }
                    pluginLoadTaskAddOnFail.requireByUser(strRelease);
                }
                this.label = 1;
                obj = channelChannel$default.receive(this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            int iIntValue = ((Number) obj).intValue();
            SpiExtLogger spiExtLogger = SpiExtLogger.INSTANCE;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("result received: ");
            sb2.append(iIntValue);
            spiExtLogger.i("AsyncServiceImpl", StringBuilderCache.release(sb2), false);
            if (iIntValue == 0) {
                CoroutineContext coroutineContextPlus = NonCancellable.INSTANCE.plus(this.$callCoroutineContext);
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$pluginPackageName, this.this$0, this.$clz, this.$block, null);
                this.label = 2;
                obj = BuildersKt.withContext(coroutineContextPlus, anonymousClass2, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
                Result.m1866constructorimpl(obj);
                return Result.m1865boximpl(obj);
            }
            obj = ResultKt.createFailure(new LoadPluginException(iIntValue));
            Result.m1866constructorimpl(obj);
            return Result.m1865boximpl(obj);
        }
    }

    @Override // com.ss.android.ugc.aweme.framework.services.dyext.api.IAsyncService
    @Deprecated(message = "replace with loadService")
    public <T> T ensureReady(Class<T> clz) throws Exception {
        Intrinsics.checkNotNullParameter(clz, "clz");
        T t2 = (T) com.bytedance.ies.ugc.aweme.plugin.v2.ext.ServiceManagerExt.getOrNull(clz);
        if (t2 != null) {
            return t2;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("real service of ");
        sb.append(clz.getSimpleName());
        sb.append(" in plugin isn't ready");
        throw new Exception(StringBuilderCache.release(sb));
    }

    public final <T, R> R doExecute(Class<T> cls, Function1<? super T, ? extends R> function1) {
        String strRelease;
        Object serviceForReal = ServiceManager.get().getServiceForReal(cls);
        if (serviceForReal == null) {
            if (SpiExtLogger.INSTANCE.isLocalTest()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("\n                           Service 加载失败了. Service(");
                sb.append(cls.getCanonicalName());
                sb.append("):\n                           1. 生成的是：");
                sb.append(this.pluginService.LIZ(cls));
                sb.append("\n                    ");
                strRelease = StringsKt__IndentKt.trimIndent(StringBuilderCache.release(sb));
            } else {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("Can't find implementation of service '");
                sb2.append(cls.getSimpleName());
                sb2.append('\'');
                strRelease = StringBuilderCache.release(sb2);
            }
            strRelease.toString();
            throw new IllegalStateException(strRelease);
        }
        PluginMonitorEntrance.LIZIZ(cls, "async_service");
        SpiExtLogger spiExtLogger = SpiExtLogger.INSTANCE;
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("find real service of ");
        sb3.append(cls.getSimpleName());
        sb3.append(": ");
        sb3.append(serviceForReal);
        spiExtLogger.i("AsyncServiceImpl", StringBuilderCache.release(sb3), false);
        return function1.invoke(serviceForReal);
    }

    @Override // com.ss.android.ugc.aweme.framework.services.dyext.api.IAsyncService
    public <T, R> AsyncResult<R> asyncExecute(Class<T> clz, Handler handler, PluginLoadConfig pluginLoadConfig, Function1<? super T, ? extends R> block) {
        Intrinsics.checkNotNullParameter(clz, "clz");
        Intrinsics.checkNotNullParameter(pluginLoadConfig, "pluginLoadConfig");
        Intrinsics.checkNotNullParameter(block, "block");
        SpiExtLogger spiExtLogger = SpiExtLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("asyncExecute() is invoked for ");
        sb.append(clz.getSimpleName());
        sb.append(", stacktrace: ");
        sb.append(Log.getStackTraceString(new RuntimeException()));
        spiExtLogger.d("AsyncServiceImpl", StringBuilderCache.release(sb), true);
        String strLIZ = this.pluginService.LIZ(clz);
        IPluginService iPluginServiceCreateIPluginServicebyMonsterPlugin = OldPluginService.createIPluginServicebyMonsterPlugin(false);
        if (strLIZ != null && !PluginUtils.INSTANCE.isReady(strLIZ)) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("real service of ");
            sb2.append(clz.getSimpleName());
            sb2.append(" in plugin '");
            sb2.append(strLIZ);
            sb2.append("' isn't ready");
            spiExtLogger.i("AsyncServiceImpl", StringBuilderCache.release(sb2), false);
            CoroutineContext callCoroutineContext = CoroutineExtKt.getCallCoroutineContext(getCoroutineScope(), handler);
            DeferredJob deferredJob = new DeferredJob();
            deferredJob.setDeferred(BuildersKt__Builders_commonKt.async$default(getCoroutineScope(), null, null, new AnonymousClass1(strLIZ, pluginLoadConfig, callCoroutineContext, this, clz, block, null), 3, null));
            return new AsyncResultImpl(deferredJob, getCoroutineScope(), callCoroutineContext);
        }
        Object objDoExecute = doExecute(clz, block);
        iPluginServiceCreateIPluginServicebyMonsterPlugin.reportPluginsEvent(new String[]{strLIZ}, pluginLoadConfig.getSnapshot(), 1, Boolean.TRUE);
        return new ImmediateAsyncResult(objDoExecute);
    }
}
