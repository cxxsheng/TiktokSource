package com.ss.android.ugc.aweme.framework.services.dyext.impl;

import X.C1281390jLC;
import android.os.Handler;
import android.util.Log;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aweme.plugin.service.IPluginService;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.framework.services.dyext.DeferredJob;
import com.ss.android.ugc.aweme.framework.services.dyext.LoadPluginFuture;
import com.ss.android.ugc.aweme.framework.services.dyext.api.ILoadPlugin;
import com.ss.android.ugc.aweme.framework.services.dyext.utils.CoroutineExtKt;
import com.ss.android.ugc.aweme.framework.services.dyext.utils.PluginUtils;
import com.ss.android.ugc.aweme.framework.services.dyext.utils.SpiExtLogger;
import com.ss.android.ugc.aweme.plugin.OldPluginService;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes47.dex */
public final class LoadPluginImpl implements ILoadPlugin {
    public static final Companion Companion = new Companion();
    public final Lazy coroutineScope$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(157));

    public static final class Companion {
    }

    public static LoadPluginImpl createNewServiceImplInstanceForSPI() {
        return new LoadPluginImpl();
    }

    private final CoroutineScope getCoroutineScope() {
        return (CoroutineScope) this.coroutineScope$delegate.getValue();
    }

    public static ILoadPlugin createILoadPluginbyMonsterPlugin(boolean z) {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ILoadPlugin.class, z);
        if (serviceFromMap != null) {
            return (ILoadPlugin) serviceFromMap;
        }
        return createNewServiceImplInstanceForSPI();
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.framework.services.dyext.impl.LoadPluginImpl$loadPlugin$1", f = "LoadPluginImpl.kt", i = {}, l = {BaseNotice.CREATOR, 74}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.framework.services.dyext.impl.LoadPluginImpl$loadPlugin$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Result<? extends Boolean>>, Object> {
        public final /* synthetic */ String $pluginPackageName;
        public final /* synthetic */ IPluginService $pluginService;
        public final /* synthetic */ C1281390jLC $snapshot;
        public final /* synthetic */ Boolean $withDialog;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(String str, IPluginService iPluginService, Boolean bool, C1281390jLC c1281390jLC, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$pluginPackageName = str;
            this.$pluginService = iPluginService;
            this.$withDialog = bool;
            this.$snapshot = c1281390jLC;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$pluginPackageName, this.$pluginService, this.$withDialog, this.$snapshot, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Result<? extends Boolean>> continuation) {
            return invoke2(coroutineScope, (Continuation<? super Result<Boolean>>) continuation);
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super Result<Boolean>> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Removed duplicated region for block: B:12:0x002c  */
        /* JADX WARN: Removed duplicated region for block: B:9:0x001b  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r10) {
            /*
                r9 = this;
                java.lang.Object r5 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r0 = r9.label
                r8 = 6
                r4 = 2
                r7 = 0
                r3 = 1
                if (r0 == 0) goto L39
                if (r0 == r3) goto L9a
                if (r0 != r4) goto Lf2
                kotlin.ResultKt.throwOnFailure(r10)
            L13:
                java.lang.Number r10 = (java.lang.Number) r10
                int r1 = r10.intValue()
                if (r1 != 0) goto L2c
                java.lang.String r0 = r9.$pluginPackageName
                com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt.ensurePluginInit(r0)
                java.lang.Boolean r0 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r3)
                kotlin.Result.m1866constructorimpl(r0)
            L27:
                kotlin.Result r0 = kotlin.Result.m1865boximpl(r0)
                return r0
            L2c:
                com.ss.android.ugc.aweme.framework.services.dyext.exception.LoadPluginException r0 = new com.ss.android.ugc.aweme.framework.services.dyext.exception.LoadPluginException
                r0.<init>(r1)
                java.lang.Object r0 = kotlin.ResultKt.createFailure(r0)
                kotlin.Result.m1866constructorimpl(r0)
                goto L27
            L39:
                kotlin.ResultKt.throwOnFailure(r10)
                com.ss.android.ugc.aweme.framework.services.dyext.utils.SpiExtLogger r6 = com.ss.android.ugc.aweme.framework.services.dyext.utils.SpiExtLogger.INSTANCE
                java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                java.lang.String r0 = "start to load plugin '"
                r1.append(r0)
                java.lang.String r0 = r9.$pluginPackageName
                r1.append(r0)
                r0 = 39
                r1.append(r0)
                java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                java.lang.String r0 = "LoadPluginImpl"
                r6.d(r0, r1, r3)
                com.bytedance.ies.ugc.aweme.plugin.service.IPluginService r1 = r9.$pluginService
                java.lang.String r0 = r9.$pluginPackageName
                boolean r0 = r1.checkPluginInstalled(r0)
                if (r0 != 0) goto L9d
                java.lang.String r2 = "LoadPluginImpl"
                java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                java.lang.String r0 = "plugin '"
                r1.append(r0)
                java.lang.String r0 = r9.$pluginPackageName
                r1.append(r0)
                java.lang.String r0 = "' load Plugin job start"
                r1.append(r0)
                java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                r0 = 0
                r6.i(r2, r1, r0)
                kotlinx.coroutines.channels.Channel r6 = kotlinx.coroutines.channels.ChannelKt.Channel$default(r3, r7, r7, r8, r7)
                com.bytedance.ies.ugc.aweme.plugin.service.IPluginService r2 = r9.$pluginService
                java.lang.String r1 = r9.$pluginPackageName
                com.ss.android.ugc.aweme.framework.services.dyext.impl.LoadPluginImpl$loadPlugin$1$1 r0 = new com.ss.android.ugc.aweme.framework.services.dyext.impl.LoadPluginImpl$loadPlugin$1$1
                r0.<init>()
                r2.doOnReadyOrWaitForRelease(r1, r0)
                r9.label = r3
                java.lang.Object r0 = r6.receive(r9)
                if (r0 != r5) goto L9d
                return r5
            L9a:
                kotlin.ResultKt.throwOnFailure(r10)
            L9d:
                kotlinx.coroutines.channels.Channel r6 = kotlinx.coroutines.channels.ChannelKt.Channel$default(r3, r7, r7, r8, r7)
                com.bytedance.ies.ugc.aweme.plugin.v2.ext.Hive r1 = com.bytedance.ies.ugc.aweme.plugin.v2.ext.Hive.INSTANCE
                java.lang.String r0 = r9.$pluginPackageName
                com.bytedance.ies.ugc.aweme.plugin.v2.PluginLoadTask r1 = r1.getPlugin(r0)
                com.ss.android.ugc.aweme.framework.services.dyext.impl.LoadPluginImpl$loadPlugin$1$pluginTask$1 r0 = new com.ss.android.ugc.aweme.framework.services.dyext.impl.LoadPluginImpl$loadPlugin$1$pluginTask$1
                r0.<init>()
                com.bytedance.ies.ugc.aweme.plugin.v2.PluginLoadTask r1 = r1.addOnSuccess(r0)
                com.ss.android.ugc.aweme.framework.services.dyext.impl.LoadPluginImpl$loadPlugin$1$pluginTask$2 r0 = new com.ss.android.ugc.aweme.framework.services.dyext.impl.LoadPluginImpl$loadPlugin$1$pluginTask$2
                r0.<init>()
                com.bytedance.ies.ugc.aweme.plugin.v2.PluginLoadTask r2 = r1.addOnFail(r0)
                java.lang.Boolean r1 = r9.$withDialog
                java.lang.Boolean r0 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r3)
                boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
                if (r0 != 0) goto Lca
                r2.LJFF(r7)
            Lca:
                X.0jLC r0 = r9.$snapshot
                if (r0 == 0) goto Ld4
                java.lang.String r0 = r0.toString()
                if (r0 != 0) goto Le6
            Ld4:
                java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                java.lang.String r0 = r9.$pluginPackageName
                r1.append(r0)
                java.lang.String r0 = "_from_spi_load_plugin"
                r1.append(r0)
                java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            Le6:
                r2.requireByUser(r0)
                r9.label = r4
                java.lang.Object r10 = r6.receive(r9)
                if (r10 != r5) goto L13
                return r5
            Lf2:
                java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r1.<init>(r0)
                throw r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.framework.services.dyext.impl.LoadPluginImpl.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    @Override // com.ss.android.ugc.aweme.framework.services.dyext.api.ILoadPlugin
    public boolean loadPluginIfInstalled(String pluginPackageName, C1281390jLC c1281390jLC) {
        boolean z;
        Intrinsics.checkNotNullParameter(pluginPackageName, "pluginPackageName");
        SpiExtLogger spiExtLogger = SpiExtLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("loadPluginIfInstalled() is invoked for '");
        sb.append(pluginPackageName);
        sb.append('\'');
        spiExtLogger.d("LoadPluginImpl", StringBuilderCache.release(sb), true);
        IPluginService iPluginServiceCreateIPluginServicebyMonsterPlugin = OldPluginService.createIPluginServicebyMonsterPlugin(false);
        PluginUtils pluginUtils = PluginUtils.INSTANCE;
        if (!pluginUtils.isReady(pluginPackageName)) {
            if (iPluginServiceCreateIPluginServicebyMonsterPlugin.checkPluginInstalled(pluginPackageName)) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("start to load plugin '");
                sb2.append(pluginPackageName);
                sb2.append('\'');
                spiExtLogger.d("LoadPluginImpl", StringBuilderCache.release(sb2), false);
                if (pluginUtils.loadAndInitPlugin(pluginPackageName, c1281390jLC)) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("plugin '");
                    sb3.append(pluginPackageName);
                    sb3.append("' load success");
                    spiExtLogger.d("LoadPluginImpl", StringBuilderCache.release(sb3), false);
                    z = true;
                } else {
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("plugin '");
                    sb4.append(pluginPackageName);
                    sb4.append("' load failed");
                    spiExtLogger.d("LoadPluginImpl", StringBuilderCache.release(sb4), false);
                }
            }
            z = false;
        } else {
            z = true;
        }
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("loadPluginIfInstalled() for '");
        sb5.append(pluginPackageName);
        sb5.append("' return: ");
        sb5.append(z);
        spiExtLogger.d("LoadPluginImpl", StringBuilderCache.release(sb5), true);
        iPluginServiceCreateIPluginServicebyMonsterPlugin.reportPluginsEvent(new String[]{pluginPackageName}, c1281390jLC, 1, Boolean.valueOf(z));
        return z;
    }

    @Override // com.ss.android.ugc.aweme.framework.services.dyext.api.ILoadPlugin
    public LoadPluginFuture loadPlugin(String pluginPackageName, Handler handler, C1281390jLC c1281390jLC, Boolean bool) {
        Intrinsics.checkNotNullParameter(pluginPackageName, "pluginPackageName");
        SpiExtLogger spiExtLogger = SpiExtLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("loadPlugin() is invoked for '");
        sb.append(pluginPackageName);
        sb.append("', stacktrace: ");
        sb.append(Log.getStackTraceString(new RuntimeException()));
        spiExtLogger.d("LoadPluginImpl", StringBuilderCache.release(sb), true);
        IPluginService iPluginServiceCreateIPluginServicebyMonsterPlugin = OldPluginService.createIPluginServicebyMonsterPlugin(false);
        if (PluginUtils.INSTANCE.isReady(pluginPackageName)) {
            iPluginServiceCreateIPluginServicebyMonsterPlugin.reportPluginsEvent(new String[]{pluginPackageName}, c1281390jLC, 1, Boolean.TRUE);
            return new ImmediateLoadPluginFutureImpl();
        }
        CoroutineContext callCoroutineContext = CoroutineExtKt.getCallCoroutineContext(getCoroutineScope(), handler);
        DeferredJob deferredJob = new DeferredJob();
        deferredJob.setDeferred(BuildersKt__Builders_commonKt.async$default(getCoroutineScope(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new AnonymousClass1(pluginPackageName, iPluginServiceCreateIPluginServicebyMonsterPlugin, bool, c1281390jLC, null), 2, null));
        return new LoadPluginFutureImpl(pluginPackageName, deferredJob, getCoroutineScope(), callCoroutineContext, false);
    }
}
