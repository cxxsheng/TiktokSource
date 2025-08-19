package com.bytedance.xbridge.cn.gen;

import X.AbstractC1014450cOe;
import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.os.SystemClock;
import android.view.View;
import android.view.Window;
import com.bytedance.ies.bullet.core.BulletContext;
import com.bytedance.ies.bullet.core.BulletContextManager;
import com.bytedance.ies.bullet.core.BulletRLContext;
import com.bytedance.ies.bullet.core.container.IBulletContainer;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.bullet.service.monitor.AbsBulletMonitorCallback;
import com.bytedance.ies.bullet.service.schema.ISchemaData;
import com.bytedance.ies.bullet.service.schema.SchemaModelUnion;
import com.bytedance.ies.ugc.aweme.fmp.core.FmpCallback;
import com.bytedance.ies.ugc.aweme.fmp.core.diff.DiffResult;
import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.model.context.XContextProviderFactory;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;
import com.bytedance.ies.xbridge.utils.XBridgeKTXKt;
import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import com.bytedance.locallife.cube.api.model.GeckoInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.lynx.tasm.LynxView;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.ReplaceWith;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public class xbridge2_Creator_calculateFmp {
    public static IDLXBridgeMethod create() {
        return new AbstractC1014450cOe() { // from class: X.0pHb
            @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
            public final boolean canRunInBackground() {
                return true;
            }

            /* JADX WARN: Type inference failed for: r1v4, types: [X.0pHc, com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod] */
            @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(XBaseParamModel xBaseParamModel, final CompletionBlock callback, XBridgePlatformType type) {
                ContextProviderFactory contextProviderFactory;
                final IBulletContainer iBulletContainer;
                final Uri currentUri;
                final boolean zBooleanValue;
                ISchemaData iSchemaData;
                final InterfaceC1014470cOg params = (InterfaceC1014470cOg) xBaseParamModel;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Intrinsics.checkNotNullParameter(type, "type");
                if (C1491220ond.LIZ()) {
                    ?? r1 = new AbstractC1014450cOe() { // from class: X.0pHc
                        @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
                        public final boolean canRunInBackground() {
                            return true;
                        }

                        @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
                        /* renamed from: LIZJ, reason: merged with bridge method [inline-methods] */
                        public final void handle(final InterfaceC1014470cOg params2, final CompletionBlock<InterfaceC1014440cOd> callback2, XBridgePlatformType type2) {
                            ContextProviderFactory contextProviderFactory2;
                            final IBulletContainer iBulletContainer2;
                            final Uri currentUri2;
                            final boolean zBooleanValue2;
                            ISchemaData iSchemaData2;
                            Intrinsics.checkNotNullParameter(params2, "params");
                            Intrinsics.checkNotNullParameter(callback2, "callback");
                            Intrinsics.checkNotNullParameter(type2, "type");
                            XContextProviderFactory contextProviderFactory3 = getContextProviderFactory();
                            if (contextProviderFactory3 != null && (contextProviderFactory2 = (ContextProviderFactory) contextProviderFactory3.provideInstance(ContextProviderFactory.class)) != null && (iBulletContainer2 = (IBulletContainer) contextProviderFactory2.provideInstance(IBulletContainer.class)) != null) {
                                SchemaModelUnion schemaModelUnion = iBulletContainer2.getSchemaModelUnion();
                                if ((schemaModelUnion == null || (iSchemaData2 = schemaModelUnion.LIZ) == null || (currentUri2 = iSchemaData2.getOriginUrl()) == null) && (currentUri2 = iBulletContainer2.getCurrentUri()) == null) {
                                    CompletionBlock.DefaultImpls.onFailure$default(callback2, 0, "get uri fail", null, 4, null);
                                    return;
                                }
                                final IKitViewService kitView = iBulletContainer2.getKitView();
                                if (kitView == null) {
                                    CompletionBlock.DefaultImpls.onFailure$default(callback2, 0, "kitView is null", null, 4, null);
                                    return;
                                }
                                Boolean autoReport = params2.getAutoReport();
                                if (autoReport != null) {
                                    zBooleanValue2 = autoReport.booleanValue();
                                } else {
                                    zBooleanValue2 = true;
                                }
                                C952350amU.LIZLLL(new Runnable() { // from class: X.0puG
                                    public CallbackRunnable _d_p;

                                    /* JADX WARN: Multi-variable type inference failed */
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        InterfaceC1015610cQW interfaceC1015610cQW;
                                        final Long lValueOf;
                                        String channel;
                                        BulletRLContext resourceContext;
                                        String sessionId;
                                        BulletContext context;
                                        AbsBulletMonitorCallback monitorCallback;
                                        Map<String, Long> mapLIZ;
                                        C1015620cQX c1015620cQX = new Object() { // from class: X.0cQX
                                        };
                                        String page = params2.getPage();
                                        Uri uri = currentUri2;
                                        Long lValueOf2 = Long.valueOf(params2.getContainerInitTime().longValue());
                                        final boolean z = zBooleanValue2;
                                        final Map<String, Object> extraTrackParams = params2.getExtraTrackParams();
                                        BulletContext bulletContext = iBulletContainer2.getBulletContext();
                                        IKitViewService kitViewService = kitView;
                                        String bundle = null;
                                        if (zBooleanValue2) {
                                            interfaceC1015610cQW = null;
                                        } else {
                                            final CompletionBlock<InterfaceC1014440cOd> completionBlock = callback2;
                                            interfaceC1015610cQW = new InterfaceC1015610cQW() { // from class: X.0cOc
                                                @Override // X.InterfaceC1015610cQW
                                                public final void LIZ(FmpCallback.Type fmpType, long j) {
                                                    Intrinsics.checkNotNullParameter(fmpType, "fmpType");
                                                    InterfaceC1014440cOd interfaceC1014440cOd = (InterfaceC1014440cOd) XBridgeKTXKt.createXModel(InterfaceC1014440cOd.class);
                                                    interfaceC1014440cOd.setFmp(Long.valueOf(j));
                                                    interfaceC1014440cOd.setType(Integer.valueOf(fmpType.ordinal()));
                                                    CompletionBlock.DefaultImpls.onSuccess$default(completionBlock, interfaceC1014440cOd, null, 2, null);
                                                }
                                            };
                                        }
                                        c1015620cQX.getClass();
                                        Intrinsics.checkNotNullParameter(uri, "uri");
                                        Intrinsics.checkNotNullParameter(kitViewService, "kitViewService");
                                        Context context2 = kitViewService.getContext().getServiceContext().getContext();
                                        if (!(context2 instanceof Activity)) {
                                            HostServiceUtilsKt.LJIIIIZZ().e("BulletLifeServiceFmpManager", "androidContext !is Activity");
                                            return;
                                        }
                                        View lynxView = kitViewService.realView();
                                        if (!(lynxView instanceof LynxView)) {
                                            HostServiceUtilsKt.LJIIIIZZ().e("BulletLifeServiceFmpManager", "targetView !is LynxView");
                                            return;
                                        }
                                        if (lValueOf2 == null && ((sessionId = kitViewService.getSessionId()) == null || (context = BulletContextManager.Companion.getInstance().getContext(sessionId)) == null || (monitorCallback = context.getMonitorCallback()) == null || (mapLIZ = monitorCallback.LIZ()) == null || (lValueOf2 = mapLIZ.get("containerInitTime")) == null)) {
                                            HostServiceUtilsKt.LJIIIIZZ().i("BulletLifeServiceFmpManager", "containerInitTime == null use currentTime");
                                            lValueOf2 = Long.valueOf(System.currentTimeMillis());
                                        }
                                        final long jLongValue = lValueOf2.longValue();
                                        if (bulletContext != null && (resourceContext = bulletContext.getResourceContext()) != null) {
                                            lValueOf = Long.valueOf(resourceContext.LIZJ);
                                        } else {
                                            lValueOf = null;
                                        }
                                        Activity activity = (Activity) context2;
                                        Intrinsics.checkNotNullParameter(lynxView, "lynxView");
                                        Intrinsics.checkNotNullParameter(activity, "activity");
                                        final long jElapsedRealtime = SystemClock.elapsedRealtime() - (System.currentTimeMillis() - jLongValue);
                                        if (page == null) {
                                            GeckoInfo uri2 = GeckoInfo.Companion.parseUri(uri);
                                            if (uri2 != null) {
                                                channel = uri2.getChannel();
                                                bundle = uri2.getBundle();
                                            } else {
                                                channel = null;
                                            }
                                            if (C028N.LIZ(channel) && C028N.LIZ(bundle)) {
                                                StringBuilder sb = StringBuilderCache.get();
                                                sb.append(channel);
                                                sb.append('/');
                                                sb.append(bundle);
                                                page = StringBuilderCache.release(sb);
                                            } else {
                                                page = uri.getQueryParameter("url");
                                                if (page == null) {
                                                    page = uri.getQueryParameter("surl");
                                                }
                                                if (page == null) {
                                                    page = uri.toString();
                                                    Intrinsics.checkNotNullExpressionValue(page, "uri.toString()");
                                                }
                                            }
                                        }
                                        Window window = activity.getWindow();
                                        Intrinsics.checkNotNullExpressionValue(window, "activity.window");
                                        final C1907580zdB c1907580zdB = new C1907580zdB(page, lynxView, window, 0L, 2.0f, true, null, false, 1880);
                                        HostServiceUtilsKt.LJJJIL().LIZJ();
                                        final String str = page;
                                        final C1014430cOc c1014430cOc = interfaceC1015610cQW;
                                        c1907580zdB.LIZIZ(new FmpCallback() { // from class: X.0cQV
                                            @Override // com.bytedance.ies.ugc.aweme.fmp.core.FmpCallback
                                            public final boolean canStartCalculate() {
                                                return FmpCallback.DefaultImpls.canStartCalculate(this);
                                            }

                                            @Override // com.bytedance.ies.ugc.aweme.fmp.core.FmpCallback
                                            public final String getViewGroupName(View view) {
                                                return FmpCallback.DefaultImpls.getViewGroupName(this, view);
                                            }

                                            @Override // com.bytedance.ies.ugc.aweme.fmp.core.FmpCallback
                                            @Deprecated(level = DeprecationLevel.WARNING, message = "not recommend", replaceWith = @ReplaceWith(expression = "View#setTag(R.id.poi_dynamic_fmp_invalid_view_mark,true)", imports = {}))
                                            public final boolean isViewValid(View view) {
                                                return FmpCallback.DefaultImpls.isViewValid(this, view);
                                            }

                                            @Override // com.bytedance.ies.ugc.aweme.fmp.core.FmpCallback
                                            public final boolean needCalculateCardFmp(View view) {
                                                return FmpCallback.DefaultImpls.needCalculateCardFmp(this, view);
                                            }

                                            @Override // com.bytedance.ies.ugc.aweme.fmp.core.FmpCallback
                                            public final void onFmpResult(FmpCallback.Type type3, long j, long j2, FmpCallback.Metrics metrics) {
                                                Intrinsics.checkNotNullParameter(type3, "type");
                                                Intrinsics.checkNotNullParameter(metrics, "metrics");
                                                c1907580zdB.LIZLLL();
                                                long j3 = j2 - jElapsedRealtime;
                                                HostServiceUtilsKt.LJIIZILJ().LJIILLIIL();
                                                if (z) {
                                                    C1909230zfq c1909230zfq = new C1909230zfq();
                                                    c1909230zfq.LJ("type", String.valueOf(type3.ordinal()));
                                                    c1909230zfq.LIZIZ(metrics.LIZ, "total_cost");
                                                    c1909230zfq.LIZIZ(metrics.LIZIZ, "total_count");
                                                    c1909230zfq.LJ("page", str);
                                                    c1909230zfq.LIZIZ(j3, "total_duration");
                                                    c1909230zfq.LIZJ(lValueOf, "geckoId");
                                                    c1909230zfq.LJ("page_type", "full_page");
                                                    Map<String, Object> map = extraTrackParams;
                                                    if (map != null) {
                                                        for (Map.Entry<String, Object> entry : map.entrySet()) {
                                                            c1909230zfq.LIZJ(entry.getValue(), entry.getKey());
                                                        }
                                                    }
                                                    Map<String, String> map2 = c1909230zfq.LIZ;
                                                    Intrinsics.checkNotNullExpressionValue(map2, "newBuilder()\n           …               .builder()");
                                                    C1015280cPz.LIZJ("poi_fmp_complete", map2);
                                                }
                                                InterfaceC1015610cQW interfaceC1015610cQW2 = c1014430cOc;
                                                if (interfaceC1015610cQW2 != null) {
                                                    interfaceC1015610cQW2.LIZ(type3, j3);
                                                }
                                                InterfaceC1912620zlJ interfaceC1912620zlJLJIIIIZZ = HostServiceUtilsKt.LJIIIIZZ();
                                                StringBuilder sb2 = StringBuilderCache.get();
                                                sb2.append("bullet onFmpResult page:");
                                                sb2.append(str);
                                                sb2.append(" type:");
                                                sb2.append(type3);
                                                sb2.append(" duration:");
                                                sb2.append(j);
                                                sb2.append(" totalCost:");
                                                sb2.append(metrics.LIZ);
                                                sb2.append(" totalCount:");
                                                sb2.append(metrics.LIZIZ);
                                                sb2.append(" containerInitTime:");
                                                sb2.append(jLongValue);
                                                sb2.append(" fmp:");
                                                sb2.append(j3);
                                                interfaceC1912620zlJLJIIIIZZ.d("BulletLifeServiceFmpManager", StringBuilderCache.release(sb2));
                                            }

                                            @Override // com.bytedance.ies.ugc.aweme.fmp.core.FmpCallback
                                            public final void onCardStateChange(View view, boolean z2, boolean z3, long j, long j2) {
                                                FmpCallback.DefaultImpls.onCardStateChange(this, view, z2, z3, j, j2);
                                            }

                                            @Override // com.bytedance.ies.ugc.aweme.fmp.core.FmpCallback
                                            public final void onCalculateLayoutChange(long j, long j2, int i, int i2, int i3, int i4, float f, float f2, boolean z2) {
                                                FmpCallback.DefaultImpls.onCalculateLayoutChange(this, j, j2, i, i2, i3, i4, f, f2, z2);
                                            }

                                            @Override // com.bytedance.ies.ugc.aweme.fmp.core.FmpCallback
                                            public final void onCalculateLayoutChange(long j, long j2, byte[] bArr, byte[] bArr2, int i, int i2, int i3, int i4, float f, float f2, boolean z2, DiffResult diffResult) {
                                                FmpCallback.DefaultImpls.onCalculateLayoutChange(this, j, j2, bArr, bArr2, i, i2, i3, i4, f, f2, z2, diffResult);
                                            }
                                        });
                                        c1907580zdB.LIZJ();
                                        c1907580zdB.LIZ.LJIL();
                                    }
                                });
                                if (zBooleanValue2) {
                                    CompletionBlock.DefaultImpls.onSuccess$default(callback2, (XBaseResultModel) XBridgeKTXKt.createXModel(InterfaceC1014440cOd.class), null, 2, null);
                                    return;
                                }
                                return;
                            }
                            CompletionBlock.DefaultImpls.onFailure$default(callback2, 0, "bulletContainer is null", null, 4, null);
                        }
                    };
                    r1.setProviderFactory(getContextProviderFactory());
                    r1.handle(params, callback, type);
                    return;
                }
                XContextProviderFactory contextProviderFactory2 = getContextProviderFactory();
                if (contextProviderFactory2 != null && (contextProviderFactory = (ContextProviderFactory) contextProviderFactory2.provideInstance(ContextProviderFactory.class)) != null && (iBulletContainer = (IBulletContainer) contextProviderFactory.provideInstance(IBulletContainer.class)) != null) {
                    SchemaModelUnion schemaModelUnion = iBulletContainer.getSchemaModelUnion();
                    if ((schemaModelUnion == null || (iSchemaData = schemaModelUnion.LIZ) == null || (currentUri = iSchemaData.getOriginUrl()) == null) && (currentUri = iBulletContainer.getCurrentUri()) == null) {
                        CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "get uri fail", null, 4, null);
                        return;
                    }
                    final IKitViewService kitView = iBulletContainer.getKitView();
                    if (kitView == null) {
                        CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "kitView is null", null, 4, null);
                        return;
                    }
                    Boolean autoReport = params.getAutoReport();
                    if (autoReport != null) {
                        zBooleanValue = autoReport.booleanValue();
                    } else {
                        zBooleanValue = true;
                    }
                    ThreadUtils.runOnUiThread(new Runnable() { // from class: X.0puF
                        public CallbackRunnable _d_p;

                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // java.lang.Runnable
                        public final void run() {
                            InterfaceC1014400cOZ interfaceC1014400cOZ;
                            final Long lValueOf;
                            String channel;
                            BulletRLContext resourceContext;
                            String sessionId;
                            BulletContext context;
                            AbsBulletMonitorCallback monitorCallback;
                            Map<String, Long> mapLIZ;
                            C1014410cOa c1014410cOa = new Object() { // from class: X.0cOa
                            };
                            String page = params.getPage();
                            Uri uri = currentUri;
                            Long lValueOf2 = Long.valueOf(params.getContainerInitTime().longValue());
                            final boolean z = zBooleanValue;
                            final Map<String, Object> extraTrackParams = params.getExtraTrackParams();
                            BulletContext bulletContext = iBulletContainer.getBulletContext();
                            IKitViewService kitViewService = kitView;
                            String bundle = null;
                            if (zBooleanValue) {
                                interfaceC1014400cOZ = null;
                            } else {
                                final CompletionBlock<InterfaceC1014440cOd> completionBlock = callback;
                                interfaceC1014400cOZ = new InterfaceC1014400cOZ() { // from class: X.0cOb
                                    @Override // X.InterfaceC1014400cOZ
                                    public final void LIZ(FmpCallback.Type fmpType, long j) {
                                        Intrinsics.checkNotNullParameter(fmpType, "fmpType");
                                        InterfaceC1014440cOd interfaceC1014440cOd = (InterfaceC1014440cOd) XBridgeKTXKt.createXModel(InterfaceC1014440cOd.class);
                                        interfaceC1014440cOd.setFmp(Long.valueOf(j));
                                        interfaceC1014440cOd.setType(Integer.valueOf(fmpType.ordinal()));
                                        CompletionBlock.DefaultImpls.onSuccess$default(completionBlock, interfaceC1014440cOd, null, 2, null);
                                    }
                                };
                            }
                            c1014410cOa.getClass();
                            Intrinsics.checkNotNullParameter(uri, "uri");
                            Intrinsics.checkNotNullParameter(kitViewService, "kitViewService");
                            Context context2 = kitViewService.getContext().getServiceContext().getContext();
                            if (!(context2 instanceof Activity)) {
                                ALog.e("BulletLifeServiceFmpManager", "androidContext !is Activity");
                                return;
                            }
                            View lynxView = kitViewService.realView();
                            if (!(lynxView instanceof LynxView)) {
                                ALog.e("BulletLifeServiceFmpManager", "targetView !is LynxView");
                                return;
                            }
                            if (lValueOf2 == null && ((sessionId = kitViewService.getSessionId()) == null || (context = BulletContextManager.Companion.getInstance().getContext(sessionId)) == null || (monitorCallback = context.getMonitorCallback()) == null || (mapLIZ = monitorCallback.LIZ()) == null || (lValueOf2 = mapLIZ.get("containerInitTime")) == null)) {
                                ALog.i("BulletLifeServiceFmpManager", "containerInitTime == null use currentTime");
                                lValueOf2 = Long.valueOf(System.currentTimeMillis());
                            }
                            final long jLongValue = lValueOf2.longValue();
                            if (bulletContext != null && (resourceContext = bulletContext.getResourceContext()) != null) {
                                lValueOf = Long.valueOf(resourceContext.LIZJ);
                            } else {
                                lValueOf = null;
                            }
                            Activity activity = (Activity) context2;
                            Intrinsics.checkNotNullParameter(lynxView, "lynxView");
                            Intrinsics.checkNotNullParameter(activity, "activity");
                            final long jElapsedRealtime = SystemClock.elapsedRealtime() - (System.currentTimeMillis() - jLongValue);
                            if (page == null) {
                                com.bytedance.ies.ugc.aweme.cube.api.model.GeckoInfo uri2 = com.bytedance.ies.ugc.aweme.cube.api.model.GeckoInfo.Companion.parseUri(uri);
                                if (uri2 != null) {
                                    channel = uri2.getChannel();
                                    bundle = uri2.getBundle();
                                } else {
                                    channel = null;
                                }
                                if (C041T.LIZ(channel) && C041T.LIZ(bundle)) {
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append(channel);
                                    sb.append('/');
                                    sb.append(bundle);
                                    page = StringBuilderCache.release(sb);
                                } else {
                                    page = uri.getQueryParameter("url");
                                    if (page == null && (page = uri.getQueryParameter("surl")) == null) {
                                        page = uri.toString();
                                        Intrinsics.checkNotNullExpressionValue(page, "toString(...)");
                                    }
                                }
                            }
                            Window window = activity.getWindow();
                            Intrinsics.checkNotNullExpressionValue(window, "getWindow(...)");
                            final C1907590zdC c1907590zdC = new C1907590zdC(page, lynxView, window, 0L, 0, 2.0f, true, null, false, 1880);
                            final String str = page;
                            final C1014420cOb c1014420cOb = interfaceC1014400cOZ;
                            c1907590zdC.LIZ(new FmpCallback() { // from class: X.0cOY
                                @Override // com.bytedance.ies.ugc.aweme.fmp.core.FmpCallback
                                public final boolean canStartCalculate() {
                                    return FmpCallback.DefaultImpls.canStartCalculate(this);
                                }

                                @Override // com.bytedance.ies.ugc.aweme.fmp.core.FmpCallback
                                public final String getViewGroupName(View view) {
                                    return FmpCallback.DefaultImpls.getViewGroupName(this, view);
                                }

                                @Override // com.bytedance.ies.ugc.aweme.fmp.core.FmpCallback
                                @Deprecated(level = DeprecationLevel.WARNING, message = "not recommend", replaceWith = @ReplaceWith(expression = "View#setTag(R.id.poi_dynamic_fmp_invalid_view_mark,true)", imports = {}))
                                public final boolean isViewValid(View view) {
                                    return FmpCallback.DefaultImpls.isViewValid(this, view);
                                }

                                @Override // com.bytedance.ies.ugc.aweme.fmp.core.FmpCallback
                                public final boolean needCalculateCardFmp(View view) {
                                    return FmpCallback.DefaultImpls.needCalculateCardFmp(this, view);
                                }

                                @Override // com.bytedance.ies.ugc.aweme.fmp.core.FmpCallback
                                public final void onFmpResult(FmpCallback.Type type2, long j, long j2, FmpCallback.Metrics metrics) {
                                    Intrinsics.checkNotNullParameter(type2, "type");
                                    Intrinsics.checkNotNullParameter(metrics, "metrics");
                                    c1907590zdC.LIZJ();
                                    long j3 = j2 - jElapsedRealtime;
                                    if (z) {
                                        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                                        eventMapBuilderNewBuilder.appendParam("type", String.valueOf(type2.ordinal()));
                                        eventMapBuilderNewBuilder.appendParam("total_cost", metrics.LIZ);
                                        eventMapBuilderNewBuilder.appendParam("total_count", metrics.LIZIZ);
                                        eventMapBuilderNewBuilder.appendParam("page", str);
                                        eventMapBuilderNewBuilder.appendParam("total_duration", j3);
                                        eventMapBuilderNewBuilder.appendParam("geckoId", lValueOf);
                                        eventMapBuilderNewBuilder.appendParam("page_type", "full_page");
                                        Map<String, Object> map = extraTrackParams;
                                        if (map != null) {
                                            for (Map.Entry<String, Object> entry : map.entrySet()) {
                                                eventMapBuilderNewBuilder.appendParam(entry.getKey(), entry.getValue());
                                            }
                                        }
                                        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
                                        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
                                        C1002310c54.LIZJ("poi_fmp_complete", mapBuilder);
                                    }
                                    InterfaceC1014400cOZ interfaceC1014400cOZ2 = c1014420cOb;
                                    if (interfaceC1014400cOZ2 != null) {
                                        interfaceC1014400cOZ2.LIZ(type2, j3);
                                    }
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append("bullet onFmpResult page:");
                                    sb2.append(str);
                                    sb2.append(" type:");
                                    sb2.append(type2);
                                    sb2.append(" duration:");
                                    sb2.append(j);
                                    sb2.append(" totalCost:");
                                    sb2.append(metrics.LIZ);
                                    sb2.append(" totalCount:");
                                    sb2.append(metrics.LIZIZ);
                                    sb2.append(" containerInitTime:");
                                    sb2.append(jLongValue);
                                    sb2.append(" fmp:");
                                    sb2.append(j3);
                                    ALog.d("BulletLifeServiceFmpManager", StringBuilderCache.release(sb2));
                                }

                                @Override // com.bytedance.ies.ugc.aweme.fmp.core.FmpCallback
                                public final void onCardStateChange(View view, boolean z2, boolean z3, long j, long j2) {
                                    FmpCallback.DefaultImpls.onCardStateChange(this, view, z2, z3, j, j2);
                                }

                                @Override // com.bytedance.ies.ugc.aweme.fmp.core.FmpCallback
                                public final void onCalculateLayoutChange(long j, long j2, int i, int i2, int i3, int i4, float f, float f2, boolean z2) {
                                    FmpCallback.DefaultImpls.onCalculateLayoutChange(this, j, j2, i, i2, i3, i4, f, f2, z2);
                                }

                                @Override // com.bytedance.ies.ugc.aweme.fmp.core.FmpCallback
                                public final void onCalculateLayoutChange(long j, long j2, byte[] bArr, byte[] bArr2, int i, int i2, int i3, int i4, float f, float f2, boolean z2, DiffResult diffResult) {
                                    FmpCallback.DefaultImpls.onCalculateLayoutChange(this, j, j2, bArr, bArr2, i, i2, i3, i4, f, f2, z2, diffResult);
                                }
                            });
                            c1907590zdC.LIZIZ();
                            c1907590zdC.LIZ.LJIL();
                        }
                    });
                    if (!zBooleanValue) {
                        return;
                    }
                    CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) XBridgeKTXKt.createXModel(InterfaceC1014440cOd.class), null, 2, null);
                    return;
                }
                CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "bulletContainer is null", null, 4, null);
            }
        };
    }
}
