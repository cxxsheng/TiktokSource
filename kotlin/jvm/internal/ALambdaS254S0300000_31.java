package kotlin.jvm.internal;

import O.O;
import X.AbstractC1523690pe0;
import X.C1430480nDf;
import X.C1492200opD;
import X.C1494830otS;
import X.C1522580pcD;
import X.C1523790peA;
import X.C1523800peB;
import X.C1526100pht;
import X.C1528460plh;
import X.C1529640pnb;
import X.C1530670ppG;
import X.C1531150pq2;
import X.C1531470pqY;
import X.C1534570pvY;
import X.C1534580pvZ;
import X.C1535480px1;
import X.C1561090qcK;
import X.C1561100qcL;
import X.C1561110qcM;
import X.C1561120qcN;
import X.C1561180qcT;
import X.C1561200qcV;
import X.C524630Kb4;
import X.C553401yz;
import X.C967470bAs;
import X.InterfaceC1491710ooQ;
import X.InterfaceC1492190opC;
import X.InterfaceC1494820otR;
import X.InterfaceC1525420pgn;
import X.InterfaceC1526160phz;
import X.InterfaceC1537990q14;
import X.InterfaceC1544980qCL;
import X.InterfaceC1545140qCb;
import X.InterfaceC1561190qcU;
import X.InterfaceC889010YnQ;
import Y.ACallableS30S0400000_31;
import android.content.Context;
import android.net.Uri;
import android.view.View;
import android.webkit.ValueCallback;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.FragmentActivity;
import bolts.Task;
import com.GlobalProxyLancet;
import com.android.ttcjpaysdk.base.ktextension.ICJTagKt;
import com.android.ttcjpaysdk.base.ktextension.KtSafeMethodExtensionKt;
import com.android.ttcjpaysdk.ktextension.CJSchemaExtensionKt;
import com.bytedance.android.annie.api.card.IHybridComponent;
import com.bytedance.android.annie.api.resource.AnnieResType;
import com.bytedance.android.annie.lynx.resource.LynxExternalJSProvider;
import com.bytedance.android.anniex.assemble.AnnieX;
import com.bytedance.android.anniex.base.monitor.MonitorCenter;
import com.bytedance.android.anniex.engine.AnnieXLynxEngine;
import com.bytedance.android.anniex.model.AnnieXLynxModel;
import com.bytedance.android.anniex.ui.AnnieXLynxView;
import com.bytedance.caijing.sdk.infra.base.api.applog.AppLogService;
import com.bytedance.caijing.sdk.infra.base.core.di.CJServiceManager;
import com.bytedance.caijing.sdk.infra.base.impl.container.annie_container.extension.CJPayAnnieWebGlobalConfigService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.ResourceFetcherChain;
import com.bytedance.forest.chain.fetchers.GeckoFetcher;
import com.bytedance.forest.chain.fetchers.ResourceFetcher;
import com.bytedance.forest.model.ErrorInfo;
import com.bytedance.forest.model.GeckoConfig;
import com.bytedance.forest.model.RequestParams;
import com.bytedance.forest.model.Response;
import com.bytedance.forest.postprocessor.ProcessedData;
import com.bytedance.forest.postprocessor.ResourceProcessChain;
import com.bytedance.ies.android.loki_component.resource.ResourceFrom;
import com.bytedance.ies.android.loki_component.resource.ResourceLoader;
import com.bytedance.ies.android.loki_component.resource.ResourceType;
import com.bytedance.ies.argus.api.params.BaseAspectParams;
import com.bytedance.ies.argus.api.params.LoaderName;
import com.bytedance.ies.argus.base.ArgusEnv;
import com.bytedance.ies.bullet.base.utils.logger.HybridLogger;
import com.bytedance.ies.bullet.core.BulletContext;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.kit.resourceloader.config.TaskContext;
import com.bytedance.ies.bullet.lynx.LynxKitView;
import com.bytedance.ies.bullet.lynx.resource.DefaultLynxGenericResourceProvider;
import com.bytedance.ies.bullet.lynx.resource.forest.ForestLynxGenericResourceProvider;
import com.bytedance.ies.bullet.service.base.BulletLogger;
import com.bytedance.ies.bullet.service.base.ResourceInfo;
import com.bytedance.ies.bullet.service.base.api.LogLevel;
import com.bytedance.ies.bullet.service.base.resourceloader.config.TaskConfig;
import com.bytedance.ies.bullet.service.schema.ISchemaData;
import com.bytedance.ies.bullet.ui.common.BulletCardView;
import com.bytedance.ies.bullet.ui.common.BulletContainerView;
import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.exception.IllegalInputParamException;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;
import com.bytedance.ies.xbridge.utils.XBridgeResultModelArguments;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.pia.core.api.resource.LoadFrom;
import com.bytedance.pia.core.utils.GsonUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckycat.lynx.service.LuckyCatResourceLoaderService;
import com.google.gson.reflect.TypeToken;
import com.lynx.tasm.LynxLoadMode;
import com.lynx.tasm.LynxViewClient;
import com.lynx.tasm.TemplateData;
import com.lynx.tasm.provider.LynxResCallback;
import com.lynx.tasm.provider.LynxResRequest;
import com.lynx.tasm.provider.LynxResResponse;
import com.lynx.tasm.provider.LynxResourceCallback;
import com.lynx.tasm.provider.LynxResourceRequest;
import com.lynx.tasm.provider.LynxResourceResponse;
import com.lynx.tasm.resourceprovider.LynxResourceRequest;
import com.ss.android.ugc.aweme.bullet.initialize.DefaultAnnieXActionService;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.share.bullet.BulletContentModel;
import com.ss.android.ugc.aweme.playlet.uimodule.PlayletOutDescCardPresenter;
import com.ss.android.ugc.aweme.search.dynamic.core.DynamicCardContext;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.lang.reflect.Method;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public class ALambdaS254S0300000_31 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS254S0300000_31(AppCompatActivity appCompatActivity, AppCompatActivity appCompatActivity2, ValueCallback<Uri[]> valueCallback, String[] strArr) {
        super(1);
        this.$t = strArr;
        this.l2 = appCompatActivity;
        this.l1 = appCompatActivity2;
        this.l0 = valueCallback;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS254S0300000_31(FragmentActivity fragmentActivity, FragmentActivity fragmentActivity2, Map<String, ? extends Object> map, PlayletOutDescCardPresenter playletOutDescCardPresenter) {
        super(1);
        this.$t = playletOutDescCardPresenter;
        this.l0 = fragmentActivity;
        this.l1 = fragmentActivity2;
        this.l2 = map;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS254S0300000_31(LynxExternalJSProvider lynxExternalJSProvider, LynxExternalJSProvider lynxExternalJSProvider2, LynxResourceRequest<Object> lynxResourceRequest, LynxResourceCallback<byte[]> lynxResourceCallback) {
        super(1);
        this.$t = lynxResourceCallback;
        this.l2 = lynxExternalJSProvider;
        this.l1 = lynxExternalJSProvider2;
        this.l0 = lynxResourceRequest;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS254S0300000_31(ResourceFetcherChain resourceFetcherChain, Function1 function1, ResourceFetcher resourceFetcher, int i) {
        super(1);
        this.$t = i;
        this.l2 = resourceFetcherChain;
        this.l0 = function1;
        this.l1 = resourceFetcher;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS254S0300000_31(ResourceProcessChain resourceProcessChain, Response response, Function1 function1, int i) {
        super(1);
        this.$t = i;
        this.l2 = resourceProcessChain;
        this.l1 = response;
        this.l0 = function1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS254S0300000_31(ResourceLoader resourceLoader, C1561180qcT c1561180qcT, InterfaceC1561190qcU interfaceC1561190qcU, int i) {
        super(1);
        this.$t = i;
        this.l2 = resourceLoader;
        this.l1 = c1561180qcT;
        this.l0 = interfaceC1561190qcU;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS254S0300000_31(ResourceLoader resourceLoader, Function1 function1, Function1 function12, int i) {
        super(1);
        this.$t = i;
        this.l2 = resourceLoader;
        this.l0 = function1;
        this.l1 = function12;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS254S0300000_31(BaseAspectParams baseAspectParams, BaseAspectParams<?> baseAspectParams2, LoaderName loaderName, AbstractC1523690pe0 abstractC1523690pe0) {
        super(1);
        this.$t = abstractC1523690pe0;
        this.l0 = baseAspectParams;
        this.l1 = baseAspectParams2;
        this.l2 = loaderName;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS254S0300000_31(LoadFrom loadFrom, InterfaceC1526160phz interfaceC1526160phz, C1526100pht c1526100pht, int i) {
        super(1);
        this.$t = i;
        this.l0 = loadFrom;
        this.l1 = interfaceC1526160phz;
        this.l2 = c1526100pht;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS254S0300000_31(LuckyCatResourceLoaderService luckyCatResourceLoaderService, TaskConfig taskConfig, Function1 function1, int i) {
        super(1);
        this.$t = i;
        this.l2 = luckyCatResourceLoaderService;
        this.l0 = taskConfig;
        this.l1 = function1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS254S0300000_31(LynxResRequest lynxResRequest, LynxResCallback lynxResCallback, LynxResResponse lynxResResponse, int i) {
        super(1);
        this.$t = i;
        this.l1 = lynxResRequest;
        this.l0 = lynxResCallback;
        this.l2 = lynxResResponse;
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public ALambdaS254S0300000_31(com.lynx.tasm.provider.LynxResResponse r3, com.lynx.tasm.provider.LynxResCallback r4, com.lynx.tasm.provider.LynxResRequest r5, int r6) {
        /*
            r2 = this;
            r2.$t = r6
            int r6 = 14 - r6
            if (r6 == 0) goto L12
            r1 = r2
            r1.l2 = r3
            r1.l0 = r4
            r1.l1 = r5
            r0 = 1
        Le:
            r1.<init>(r0)
            return
        L12:
            r1 = r2
            r1.l1 = r3
            r1.l0 = r4
            r1.l2 = r5
            r0 = 1
            goto Le
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS254S0300000_31.<init>(com.lynx.tasm.provider.LynxResResponse, com.lynx.tasm.provider.LynxResCallback, com.lynx.tasm.provider.LynxResRequest, int):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS254S0300000_31(DefaultAnnieXActionService defaultAnnieXActionService, Context context, C1430480nDf c1430480nDf, int i) {
        super(1);
        this.$t = i;
        this.l2 = defaultAnnieXActionService;
        this.l1 = context;
        this.l0 = c1430480nDf;
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public ALambdaS254S0300000_31(java.util.List r3, java.util.List<java.lang.String> r4, java.util.Map.Entry<java.lang.String, X.C1507910pEY> r5, java.lang.Object r6) {
        /*
            r2 = this;
            r2.$t = r6
            switch(r6) {
                case 17: goto L11;
                case 22: goto L11;
                default: goto L5;
            }
        L5:
            r1 = r2
            r1.l0 = r3
            r1.l1 = r4
            r1.l2 = r5
            r0 = 1
        Ld:
            r1.<init>(r0)
            return
        L11:
            r1 = r2
            r1.l1 = r3
            r1.l0 = r4
            r1.l2 = r5
            r0 = 1
            goto Ld
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS254S0300000_31.<init>(java.util.List, java.util.Map$Entry, java.lang.Object, int):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS254S0300000_31(String[] strArr, String[] strArr2, Map.Entry<String, ? extends Pair<Method, ? extends XBridgeParamField>> entry, Object obj) {
        super(1);
        this.$t = obj;
        this.l1 = strArr;
        this.l0 = strArr2;
        this.l2 = entry;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            case 5:
                return invoke$5(this, obj);
            case 6:
                return invoke$6(this, obj);
            case 7:
                return invoke$7(this, obj);
            case 8:
                return invoke$8(this, obj);
            case 9:
                return invoke$9(this, obj);
            case 10:
                return invoke$10(this, obj);
            case 11:
                return invoke$11(this, obj);
            case 12:
                return invoke$12(this, obj);
            case 13:
                return invoke$13(this, obj);
            case 14:
                return invoke$14(this, obj);
            case 15:
                return invoke$15(this, obj);
            case 16:
                return invoke$16(this, obj);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return invoke$17(this, obj);
            case 18:
                return invoke$18(this, obj);
            case 19:
                return invoke$19(this, obj);
            case 20:
                return invoke$20(this, obj);
            case 21:
                return invoke$21(this, obj);
            case MotionEventCompat.AXIS_GAS /* 22 */:
                return invoke$22(this, obj);
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                return invoke$23(this, obj);
            case 24:
                return invoke$24(this, obj);
            case MotionEventCompat.AXIS_TILT /* 25 */:
                return invoke$25(this, obj);
            case 26:
                return invoke$26(this, obj);
            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                return invoke$27(this, obj);
            case 28:
                return invoke$28(this, obj);
            case 29:
                return invoke$29(this, obj);
            case 30:
                return invoke$30(this, obj);
            case 31:
                return invoke$31(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(ALambdaS254S0300000_31 aLambdaS254S0300000_31, Object obj) {
        InterfaceC1544980qCL it = (InterfaceC1544980qCL) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.gv((AppCompatActivity) aLambdaS254S0300000_31.l2, (ValueCallback) aLambdaS254S0300000_31.l1, (String[]) aLambdaS254S0300000_31.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(ALambdaS254S0300000_31 aLambdaS254S0300000_31, Object obj) {
        InterfaceC1544980qCL fileFragment = (InterfaceC1544980qCL) obj;
        Intrinsics.checkNotNullParameter(fileFragment, "fileFragment");
        fileFragment.gv((AppCompatActivity) aLambdaS254S0300000_31.l2, (ValueCallback) aLambdaS254S0300000_31.l1, ((InterfaceC1545140qCb) aLambdaS254S0300000_31.l0).LIZIZ());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS254S0300000_31 aLambdaS254S0300000_31, Object obj) {
        ResourceInfo it = (ResourceInfo) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Task.call(new ACallableS30S0400000_31(it, (com.lynx.tasm.resourceprovider.LynxResourceCallback) aLambdaS254S0300000_31.l0, (DefaultLynxGenericResourceProvider) aLambdaS254S0300000_31.l2, (LynxResourceRequest.LynxResourceType) aLambdaS254S0300000_31.l1, 0), Task.BACKGROUND_EXECUTOR);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(ALambdaS254S0300000_31 aLambdaS254S0300000_31, Object obj) {
        InterfaceC1525420pgn interfaceC1525420pgn;
        ResourceInfo resourceInfo = (ResourceInfo) obj;
        LuckyCatResourceLoaderService luckyCatResourceLoaderService = (LuckyCatResourceLoaderService) aLambdaS254S0300000_31.l2;
        TaskConfig taskConfig = (TaskConfig) aLambdaS254S0300000_31.l0;
        luckyCatResourceLoaderService.getClass();
        TaskContext taskContext = taskConfig.getTaskContext();
        if (taskContext != null && (interfaceC1525420pgn = (InterfaceC1525420pgn) taskContext.LIZ(InterfaceC1525420pgn.class)) != null) {
            interfaceC1525420pgn.LIZ(resourceInfo);
        }
        ((Function1) aLambdaS254S0300000_31.l1).invoke(resourceInfo);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(ALambdaS254S0300000_31 aLambdaS254S0300000_31, Object obj) {
        C1535480px1 createDialogHolder = (C1535480px1) obj;
        Intrinsics.checkNotNullParameter(createDialogHolder, "$this$createDialogHolder");
        createDialogHolder.LJ((FragmentActivity) aLambdaS254S0300000_31.l0);
        final Map map = (Map) aLambdaS254S0300000_31.l1;
        final PlayletOutDescCardPresenter playletOutDescCardPresenter = (PlayletOutDescCardPresenter) aLambdaS254S0300000_31.l2;
        createDialogHolder.LJII = new LynxViewClient() { // from class: X.0pyj
            @Override // com.lynx.tasm.LynxViewClient
            public final void onDestroy() {
                super.onDestroy();
                EventCenter.unregisterJsEventSubscriber("dismissSeriesPanel", (C1536550pyk) playletOutDescCardPresenter.c.getValue());
            }

            @Override // com.lynx.tasm.LynxViewClient
            public final void onFirstScreen() {
                super.onFirstScreen();
                Map<String, ? extends Object> map2 = map;
                if (map2 != null) {
                    C1535710pxO c1535710pxO = playletOutDescCardPresenter.a;
                    if (c1535710pxO != null) {
                        c1535710pxO.LIZ().updateData(map2);
                    }
                    EventCenter.registerJsEventSubscriber("dismissSeriesPanel", (C1536550pyk) playletOutDescCardPresenter.c.getValue());
                }
            }
        };
        Map map2 = (Map) aLambdaS254S0300000_31.l1;
        if (map2 != null) {
            TemplateData templateDataFromMap = TemplateData.fromMap(map2);
            Intrinsics.checkNotNullExpressionValue(templateDataFromMap, "fromMap(...)");
            createDialogHolder.LJIIIIZZ = templateDataFromMap;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS254S0300000_31 aLambdaS254S0300000_31, Object obj) {
        ProcessedData processedData = (ProcessedData) obj;
        Response response = (Response) aLambdaS254S0300000_31.l1;
        if (response != null) {
            C1529640pnb c1529640pnb = (C1529640pnb) response;
            c1529640pnb.LJIJI(processedData);
            ((ResourceProcessChain) aLambdaS254S0300000_31.l2).LIZ(c1529640pnb, (Function1) aLambdaS254S0300000_31.l0);
            return Unit.INSTANCE;
        }
        throw new TypeCastException("null cannot be cast to non-null type com.bytedance.forest.postprocessor.ProcessedResponse<kotlin.Any>");
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS254S0300000_31 aLambdaS254S0300000_31, Object obj) {
        Throwable throwable = (Throwable) obj;
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        ((InterfaceC1561190qcU) aLambdaS254S0300000_31.l0).LIZ(throwable.getMessage());
        ((InterfaceC1561190qcU) aLambdaS254S0300000_31.l0).LJFF(new C1561200qcV(null, null, null, ResourceType.DISK, ResourceFrom.UNKNOWN, throwable));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS254S0300000_31 aLambdaS254S0300000_31, Object obj) {
        C1531470pqY it = (C1531470pqY) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((LynxExternalJSProvider) aLambdaS254S0300000_31.l2).c.remove(((com.lynx.tasm.provider.LynxResourceRequest) aLambdaS254S0300000_31.l1).getUrl());
        if (!((LynxExternalJSProvider) aLambdaS254S0300000_31.l2).b) {
            byte[] bArrLIZ = it.LIZ();
            InterfaceC1537990q14 interfaceC1537990q14 = ((LynxExternalJSProvider) aLambdaS254S0300000_31.l2).d;
            if (interfaceC1537990q14 != null) {
                String url = ((com.lynx.tasm.provider.LynxResourceRequest) aLambdaS254S0300000_31.l1).getUrl();
                Intrinsics.checkNotNullExpressionValue(url, "request.url");
                interfaceC1537990q14.LIZ(url, AnnieResType.LYNX_CHILD_RESOURCE, IHybridComponent.HybridType.LYNX, it.LIZLLL());
            }
            if (bArrLIZ != null) {
                ((LynxResourceCallback) aLambdaS254S0300000_31.l0).onResponse(LynxResourceResponse.success(bArrLIZ));
            } else {
                LynxResourceCallback lynxResourceCallback = (LynxResourceCallback) aLambdaS254S0300000_31.l0;
                LynxResourceResponse lynxResourceResponseFailed = LynxResourceResponse.failed(-1, new Throwable(it.LIZIZ));
                Intrinsics.checkNotNull(lynxResourceResponseFailed, "null cannot be cast to non-null type com.lynx.tasm.provider.LynxResourceResponse<kotlin.ByteArray>");
                lynxResourceCallback.onResponse(lynxResourceResponseFailed);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS254S0300000_31 aLambdaS254S0300000_31, Object obj) {
        Object obj2;
        String str;
        String str2 = ((C1523790peA) ((BaseAspectParams) aLambdaS254S0300000_31.l0)).LIZLLL;
        Lazy<ArgusEnv> lazy = ArgusEnv.LIZLLL;
        C967470bAs c967470bAsLIZ = C1523800peB.LIZ().LIZ();
        if (c967470bAsLIZ == null || (obj2 = c967470bAsLIZ.LIZ) == null) {
            obj2 = 0;
        }
        C967470bAs c967470bAsLIZ2 = C1523800peB.LIZ().LIZ();
        if (c967470bAsLIZ2 == null || (str = c967470bAsLIZ2.LJ) == null) {
            str = "unknown";
        }
        String value = ((LoaderName) aLambdaS254S0300000_31.l1).getValue();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("StaticResource/");
        sb.append(str2);
        sb.append('/');
        sb.append(value);
        sb.append(" aid/");
        sb.append(obj2);
        sb.append('/');
        sb.append(str);
        sb.append("/Android");
        String strRelease = StringBuilderCache.release(sb);
        C1522580pcD c1522580pcD = (C1522580pcD) ((AbstractC1523690pe0) aLambdaS254S0300000_31.l2);
        Map<String, String> mapMapOf = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("x-security-argus", strRelease));
        c1522580pcD.getClass();
        Intrinsics.checkNotNullParameter(mapMapOf, "<set-?>");
        c1522580pcD.LIZIZ = mapMapOf;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS254S0300000_31 aLambdaS254S0300000_31, Object obj) {
        String strName;
        Throwable err = (Throwable) obj;
        Intrinsics.checkNotNullParameter(err, "err");
        com.lynx.tasm.resourceprovider.LynxResourceCallback lynxResourceCallback = (com.lynx.tasm.resourceprovider.LynxResourceCallback) aLambdaS254S0300000_31.l0;
        if (lynxResourceCallback != null) {
            com.lynx.tasm.resourceprovider.LynxResourceResponse lynxResourceResponseOnFailed = com.lynx.tasm.resourceprovider.LynxResourceResponse.onFailed(err);
            Intrinsics.checkNotNull(lynxResourceResponseOnFailed, "null cannot be cast to non-null type com.lynx.tasm.resourceprovider.LynxResourceResponse<kotlin.ByteArray>");
            lynxResourceCallback.onResponse(lynxResourceResponseOnFailed);
        }
        HybridLogger hybridLogger = HybridLogger.INSTANCE;
        String str = ((DefaultLynxGenericResourceProvider) aLambdaS254S0300000_31.l2).b;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("get ");
        LynxResourceRequest.LynxResourceType lynxResourceType = (LynxResourceRequest.LynxResourceType) aLambdaS254S0300000_31.l1;
        if (lynxResourceType != null) {
            strName = lynxResourceType.name();
        } else {
            strName = null;
        }
        sb.append(strName);
        sb.append(" resource failed: ");
        sb.append(err.getMessage());
        hybridLogger.e(str, StringBuilderCache.release(sb), null, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS254S0300000_31 aLambdaS254S0300000_31, Object obj) throws IllegalInputParamException {
        Pair item = (Pair) obj;
        Intrinsics.checkNotNullParameter(item, "item");
        if (ArraysKt___ArraysKt.contains((String[]) aLambdaS254S0300000_31.l1, item.getSecond())) {
            return Unit.INSTANCE;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append((String) ((Map.Entry) aLambdaS254S0300000_31.l0).getKey());
        sb.append(" has wrong value.should be one of ");
        sb.append(ArraysKt___ArraysJvmKt.asList((String[]) aLambdaS254S0300000_31.l1));
        sb.append(" but got ");
        sb.append(aLambdaS254S0300000_31.l2);
        throw new IllegalInputParamException(StringBuilderCache.release(sb));
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS254S0300000_31 aLambdaS254S0300000_31, Object obj) throws IllegalInputParamException {
        Pair item = (Pair) obj;
        Intrinsics.checkNotNullParameter(item, "item");
        if (CollectionsKt___CollectionsKt.contains((List) aLambdaS254S0300000_31.l1, item.getSecond())) {
            return Unit.INSTANCE;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append((String) ((Map.Entry) aLambdaS254S0300000_31.l0).getKey());
        sb.append(" has wrong value.should be one of ");
        sb.append((List) aLambdaS254S0300000_31.l1);
        sb.append(" but got ");
        sb.append(aLambdaS254S0300000_31.l2);
        throw new IllegalInputParamException(StringBuilderCache.release(sb));
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS254S0300000_31 aLambdaS254S0300000_31, Object obj) throws IllegalInputParamException {
        Pair item = (Pair) obj;
        Intrinsics.checkNotNullParameter(item, "item");
        if (CollectionsKt___CollectionsKt.contains((List) aLambdaS254S0300000_31.l0, item.getSecond())) {
            return Unit.INSTANCE;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append((String) ((Map.Entry) aLambdaS254S0300000_31.l1).getKey());
        sb.append(" has wrong value.should be one of ");
        sb.append((List) aLambdaS254S0300000_31.l0);
        sb.append(" but got ");
        sb.append(aLambdaS254S0300000_31.l2);
        throw new IllegalInputParamException(StringBuilderCache.release(sb));
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS254S0300000_31 aLambdaS254S0300000_31, Object obj) {
        ResourceInfo it = (ResourceInfo) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        try {
            ((LynxResResponse) aLambdaS254S0300000_31.l2).setInputStream(it.provideInputStream());
            LynxResCallback lynxResCallback = (LynxResCallback) aLambdaS254S0300000_31.l0;
            if (lynxResCallback != null) {
                lynxResCallback.onSuccess((LynxResResponse) aLambdaS254S0300000_31.l2);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ki.ngl.res2.DefaultLynxRequestProvider$request$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            BulletLogger.INSTANCE.printLog(O.C("request ", ((LynxResRequest) aLambdaS254S0300000_31.l1).getUrl(), " failed, ", th.getMessage()), LogLevel.E, "DefaultLynxRequestProvider");
            LynxResCallback lynxResCallback2 = (LynxResCallback) aLambdaS254S0300000_31.l0;
            if (lynxResCallback2 != null) {
                lynxResCallback2.onFailed((LynxResResponse) aLambdaS254S0300000_31.l2);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS254S0300000_31 aLambdaS254S0300000_31, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        BulletLogger bulletLogger = BulletLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("request ");
        sb.append(((LynxResRequest) aLambdaS254S0300000_31.l1).getUrl());
        sb.append(" failed, ");
        sb.append(it.getMessage());
        bulletLogger.printLog(StringBuilderCache.release(sb), LogLevel.E, "DefaultLynxRequestProvider");
        LynxResCallback lynxResCallback = (LynxResCallback) aLambdaS254S0300000_31.l0;
        if (lynxResCallback != null) {
            lynxResCallback.onFailed((LynxResResponse) aLambdaS254S0300000_31.l2);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS254S0300000_31 aLambdaS254S0300000_31, Object obj) throws com.bytedance.sdk.xbridge.cn.registry.core.exception.IllegalInputParamException {
        Pair item = (Pair) obj;
        Intrinsics.checkNotNullParameter(item, "item");
        if (ArraysKt___ArraysKt.contains((String[]) aLambdaS254S0300000_31.l1, item.getSecond())) {
            return Unit.INSTANCE;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append((String) ((Map.Entry) aLambdaS254S0300000_31.l0).getKey());
        sb.append(" has wrong value.should be one of ");
        sb.append(ArraysKt___ArraysJvmKt.asList((String[]) aLambdaS254S0300000_31.l1));
        sb.append(" but got ");
        sb.append(aLambdaS254S0300000_31.l2);
        throw new com.bytedance.sdk.xbridge.cn.registry.core.exception.IllegalInputParamException(StringBuilderCache.release(sb));
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS254S0300000_31 aLambdaS254S0300000_31, Object obj) throws com.bytedance.sdk.xbridge.cn.registry.core.exception.IllegalInputParamException {
        Pair item = (Pair) obj;
        Intrinsics.checkNotNullParameter(item, "item");
        if (CollectionsKt___CollectionsKt.contains((List) aLambdaS254S0300000_31.l1, item.getSecond())) {
            return Unit.INSTANCE;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append((String) ((Map.Entry) aLambdaS254S0300000_31.l0).getKey());
        sb.append(" has wrong value.should be one of ");
        sb.append((List) aLambdaS254S0300000_31.l1);
        sb.append(" but got ");
        sb.append(aLambdaS254S0300000_31.l2);
        throw new com.bytedance.sdk.xbridge.cn.registry.core.exception.IllegalInputParamException(StringBuilderCache.release(sb));
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(ALambdaS254S0300000_31 aLambdaS254S0300000_31, Object obj) throws com.bytedance.sdk.xbridge.cn.registry.core.exception.IllegalInputParamException {
        Pair item = (Pair) obj;
        Intrinsics.checkNotNullParameter(item, "item");
        if (CollectionsKt___CollectionsKt.contains((List) aLambdaS254S0300000_31.l0, item.getSecond())) {
            return Unit.INSTANCE;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append((String) ((Map.Entry) aLambdaS254S0300000_31.l1).getKey());
        sb.append(" has wrong value.should be one of ");
        sb.append((List) aLambdaS254S0300000_31.l0);
        sb.append(" but got ");
        sb.append(aLambdaS254S0300000_31.l2);
        throw new com.bytedance.sdk.xbridge.cn.registry.core.exception.IllegalInputParamException(StringBuilderCache.release(sb));
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(ALambdaS254S0300000_31 aLambdaS254S0300000_31, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        DefaultAnnieXActionService defaultAnnieXActionService = (DefaultAnnieXActionService) aLambdaS254S0300000_31.l2;
        Context context = (Context) aLambdaS254S0300000_31.l1;
        C1534570pvY c1534570pvY = new C1534580pvZ().LIZ;
        c1534570pvY.LIZ = it;
        defaultAnnieXActionService.LJJLIIIJLLLLLLLZ(context, c1534570pvY);
        AnnieX.INSTANCE.getClass();
        MonitorCenter monitorCenter = MonitorCenter.LIZJ;
        monitorCenter.onEvent(((C1430480nDf) aLambdaS254S0300000_31.l0).LIZ, MapsKt__MapsKt.mapOf(TuplesKt.to("event_type", "event_type_click"), TuplesKt.to("event_source", "event_source_press_text_panel"), TuplesKt.to("button_name", "copy")), null);
        monitorCenter.onEvent(((C1430480nDf) aLambdaS254S0300000_31.l0).LIZ, MapsKt__MapsKt.mapOf(TuplesKt.to("event_type", "event_type_result"), TuplesKt.to("event_source", "event_source_press_text_panel"), TuplesKt.to("action_result", "can_copy")), null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(ALambdaS254S0300000_31 aLambdaS254S0300000_31, Object obj) throws JSONException {
        Object objLIZLLL;
        InterfaceC889010YnQ interfaceC889010YnQ;
        AnnieXLynxView annieXLynxView;
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        JSONObject jSONObject = new JSONObject();
        InterfaceC1494820otR interfaceC1494820otR = (InterfaceC1494820otR) aLambdaS254S0300000_31.l0;
        jSONObject.put("type", it);
        jSONObject.put("uniqueKey", interfaceC1494820otR.getUniqueKey());
        BulletCardView bulletCardView = (BulletCardView) C524630Kb4.LIZ(((C1494830otS) aLambdaS254S0300000_31.l2).getContextProviderFactory(), BulletContainerView.class);
        if (bulletCardView == null || (objLIZLLL = bulletCardView.getKitView()) == null) {
            DynamicCardContext dynamicCardContext = (DynamicCardContext) C524630Kb4.LIZ(((C1494830otS) aLambdaS254S0300000_31.l2).getContextProviderFactory(), DynamicCardContext.class);
            if (dynamicCardContext != null && (interfaceC889010YnQ = dynamicCardContext.o) != null) {
                objLIZLLL = interfaceC889010YnQ.LIZLLL();
            } else {
                objLIZLLL = null;
            }
        }
        if (objLIZLLL instanceof LynxKitView) {
            ((LynxKitView) objLIZLLL).sendEvent("idleTask", jSONObject);
        } else if (objLIZLLL instanceof AnnieXLynxView) {
            View view = (View) aLambdaS254S0300000_31.l1;
            if ((view instanceof AnnieXLynxView) && (annieXLynxView = (AnnieXLynxView) view) != null) {
                annieXLynxView.sendEvent("idleTask", jSONObject, true);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(ALambdaS254S0300000_31 aLambdaS254S0300000_31, Object obj) {
        Throwable th = (Throwable) obj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("fetchBulletContent exception is ");
        sb.append(th.getMessage());
        IMLog.LIZ(StringBuilderCache.release(sb));
        CompletionBlock completionBlock = (CompletionBlock) aLambdaS254S0300000_31.l0;
        String message = th.getMessage();
        if (message == null) {
            message = "";
        }
        CompletionBlock.DefaultImpls.onFailure$default(completionBlock, 0, message, null, 4, null);
        C553401yz.LIZ(2, ((C1492200opD) aLambdaS254S0300000_31.l2).a, System.currentTimeMillis() - ((C1492200opD) aLambdaS254S0300000_31.l2).d, String.valueOf(((InterfaceC1492190opC) aLambdaS254S0300000_31.l1).toJSON()), th.getMessage(), null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS254S0300000_31 aLambdaS254S0300000_31, Object obj) {
        C1531150pq2 c1531150pq2 = (C1531150pq2) obj;
        C1530670ppG c1530670ppG = ((GeckoFetcher) aLambdaS254S0300000_31.l2).getContext$forest_release().LJI;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("using gecko info [accessKey=");
        sb.append(((GeckoConfig) aLambdaS254S0300000_31.l1).getAccessKey());
        sb.append(",path=");
        sb.append(c1531150pq2.LIZLLL);
        sb.append(']');
        C1530670ppG.LIZ(c1530670ppG, 3, GeckoFetcher.TAG, StringBuilderCache.release(sb), true, null, "gecko_load_offline_file", 16);
        ((Function1) aLambdaS254S0300000_31.l0).invoke(c1531150pq2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS254S0300000_31 aLambdaS254S0300000_31, Object obj) {
        String message;
        C1561200qcV it = (C1561200qcV) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (!it.LIZ()) {
            Throwable th = it.LJ;
            if (th == null || (message = th.getMessage()) == null) {
                message = "";
            }
            ((InterfaceC1561190qcU) aLambdaS254S0300000_31.l0).onFailGetResultFromGecko(message);
            ResourceLoader resourceLoader = (ResourceLoader) aLambdaS254S0300000_31.l2;
            Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("msg", message));
            resourceLoader.getClass();
            ResourceLoader.LJII("loadAsync_from_gecko_fail", mapMutableMapOf);
            ((InterfaceC1561190qcU) aLambdaS254S0300000_31.l0).LIZIZ();
            ((ResourceLoader) aLambdaS254S0300000_31.l2).LIZLLL((C1561180qcT) aLambdaS254S0300000_31.l1, (InterfaceC1561190qcU) aLambdaS254S0300000_31.l0);
        } else {
            ((InterfaceC1561190qcU) aLambdaS254S0300000_31.l0).onSuccessGetResultFromGecko();
            ((ResourceLoader) aLambdaS254S0300000_31.l2).getClass();
            ResourceLoader.LJII("loadAsync_from_gecko_success", null);
            ((InterfaceC1561190qcU) aLambdaS254S0300000_31.l0).LJFF(it);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS254S0300000_31 aLambdaS254S0300000_31, Object obj) {
        Response response = (Response) obj;
        Intrinsics.checkNotNullParameter(response, "response");
        String strName = null;
        if (response.isSucceed()) {
            byte[] bArrProvideBytes = response.provideBytes();
            if (bArrProvideBytes != null && bArrProvideBytes.length != 0) {
                com.lynx.tasm.resourceprovider.LynxResourceCallback lynxResourceCallback = (com.lynx.tasm.resourceprovider.LynxResourceCallback) aLambdaS254S0300000_31.l0;
                if (lynxResourceCallback != null) {
                    lynxResourceCallback.onResponse(com.lynx.tasm.resourceprovider.LynxResourceResponse.onSuccess(bArrProvideBytes));
                }
                HybridLogger hybridLogger = HybridLogger.INSTANCE;
                String str = ((ForestLynxGenericResourceProvider) aLambdaS254S0300000_31.l2).c;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Forest get ");
                LynxResourceRequest.LynxResourceType lynxResourceType = (LynxResourceRequest.LynxResourceType) aLambdaS254S0300000_31.l1;
                if (lynxResourceType != null) {
                    strName = lynxResourceType.name();
                }
                sb.append(strName);
                sb.append(" resource success");
                hybridLogger.i(str, StringBuilderCache.release(sb), null, null);
            } else {
                com.lynx.tasm.resourceprovider.LynxResourceCallback lynxResourceCallback2 = (com.lynx.tasm.resourceprovider.LynxResourceCallback) aLambdaS254S0300000_31.l0;
                if (lynxResourceCallback2 != null) {
                    lynxResourceCallback2.onResponse(com.lynx.tasm.resourceprovider.LynxResourceResponse.onFailed(new Error("Bytes is empty")));
                }
                HybridLogger hybridLogger2 = HybridLogger.INSTANCE;
                String str2 = ((ForestLynxGenericResourceProvider) aLambdaS254S0300000_31.l2).c;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("Forest get ");
                LynxResourceRequest.LynxResourceType lynxResourceType2 = (LynxResourceRequest.LynxResourceType) aLambdaS254S0300000_31.l1;
                if (lynxResourceType2 != null) {
                    strName = lynxResourceType2.name();
                }
                sb2.append(strName);
                sb2.append(" resource failed: bytes is empty");
                hybridLogger2.e(str2, StringBuilderCache.release(sb2), null, null);
            }
        } else {
            com.lynx.tasm.resourceprovider.LynxResourceCallback lynxResourceCallback3 = (com.lynx.tasm.resourceprovider.LynxResourceCallback) aLambdaS254S0300000_31.l0;
            if (lynxResourceCallback3 != null) {
                com.lynx.tasm.resourceprovider.LynxResourceResponse lynxResourceResponseOnFailed = com.lynx.tasm.resourceprovider.LynxResourceResponse.onFailed(new IllegalStateException(response.getErrorInfo().toString()));
                Intrinsics.checkNotNull(lynxResourceResponseOnFailed, "null cannot be cast to non-null type com.lynx.tasm.resourceprovider.LynxResourceResponse<kotlin.ByteArray>");
                lynxResourceCallback3.onResponse(lynxResourceResponseOnFailed);
            }
            HybridLogger hybridLogger3 = HybridLogger.INSTANCE;
            String str3 = ((ForestLynxGenericResourceProvider) aLambdaS254S0300000_31.l2).c;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("Forest get ");
            LynxResourceRequest.LynxResourceType lynxResourceType3 = (LynxResourceRequest.LynxResourceType) aLambdaS254S0300000_31.l1;
            if (lynxResourceType3 != null) {
                strName = lynxResourceType3.name();
            }
            sb3.append(strName);
            sb3.append(" resource failed: ");
            sb3.append(response.getErrorInfo());
            hybridLogger3.e(str3, StringBuilderCache.release(sb3), null, null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS254S0300000_31 aLambdaS254S0300000_31, Object obj) {
        Response response = (Response) obj;
        Intrinsics.checkNotNullParameter(response, "response");
        if (response.isSucceed()) {
            try {
                ((LynxResResponse) aLambdaS254S0300000_31.l1).setInputStream(response.provideInputStream());
                LynxResCallback lynxResCallback = (LynxResCallback) aLambdaS254S0300000_31.l0;
                if (lynxResCallback != null) {
                    lynxResCallback.onSuccess((LynxResResponse) aLambdaS254S0300000_31.l1);
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ie.bul.ly.res2.for2.ForestLynxRequestProvider$request$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                BulletLogger.INSTANCE.printLog("Forest request " + ((LynxResRequest) aLambdaS254S0300000_31.l2).getUrl() + " failed, " + th.getMessage(), LogLevel.E, "ForestLynxRequestProvider");
                LynxResCallback lynxResCallback2 = (LynxResCallback) aLambdaS254S0300000_31.l0;
                if (lynxResCallback2 != null) {
                    lynxResCallback2.onFailed((LynxResResponse) aLambdaS254S0300000_31.l1);
                }
            }
        } else {
            BulletLogger.INSTANCE.printLog("Forest request " + ((LynxResRequest) aLambdaS254S0300000_31.l2).getUrl() + " failed, " + response.getErrorInfo(), LogLevel.E, "ForestLynxRequestProvider");
            LynxResCallback lynxResCallback3 = (LynxResCallback) aLambdaS254S0300000_31.l0;
            if (lynxResCallback3 != null) {
                lynxResCallback3.onFailed((LynxResResponse) aLambdaS254S0300000_31.l1);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS254S0300000_31 aLambdaS254S0300000_31, Object obj) {
        Object objCreateFailure;
        Boolean boolValueOf;
        int iIntValue;
        Integer intOrNull;
        RequestParams params = (RequestParams) obj;
        Intrinsics.checkNotNullParameter(params, "params");
        int i = C1528460plh.LIZ[((LoadFrom) aLambdaS254S0300000_31.l0).ordinal()];
        if (i != 1) {
            if (i == 2) {
                params.setOnlyLocal(true);
            }
        } else {
            params.setOnlyOnline(true);
        }
        if (((InterfaceC1526160phz) aLambdaS254S0300000_31.l1).getOptions() != null && ((InterfaceC1526160phz) aLambdaS254S0300000_31.l1).getOptions().containsKey("customHttpMaxAge")) {
            String str = ((InterfaceC1526160phz) aLambdaS254S0300000_31.l1).getOptions().get("customHttpMaxAge");
            if (str != null && (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(str)) != null) {
                iIntValue = intOrNull.intValue();
            } else {
                iIntValue = 0;
            }
            params.LJIJ = iIntValue;
        }
        Object obj2 = null;
        if (((InterfaceC1526160phz) aLambdaS254S0300000_31.l1).getOptions() != null && ((InterfaceC1526160phz) aLambdaS254S0300000_31.l1).getOptions().containsKey("enableMemoryCache")) {
            String str2 = ((InterfaceC1526160phz) aLambdaS254S0300000_31.l1).getOptions().get("enableMemoryCache");
            if (str2 != null) {
                boolValueOf = Boolean.valueOf(Boolean.parseBoolean(str2));
            } else {
                boolValueOf = null;
            }
            params.setEnableMemoryCache(boolValueOf);
        }
        if (((InterfaceC1526160phz) aLambdaS254S0300000_31.l1).getOptions() != null && ((InterfaceC1526160phz) aLambdaS254S0300000_31.l1).getOptions().containsKey("cacheKeySensitiveQueries")) {
            try {
                objCreateFailure = (Set) GsonUtils.LIZIZ().fromJson(((InterfaceC1526160phz) aLambdaS254S0300000_31.l1).getOptions().get("cacheKeySensitiveQueries"), new TypeToken<Set<? extends String>>() { // from class: X.01lZ
                }.getType());
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ie.bul.web.pi.PiaResourceLoader$loadAsync$3", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (!Result.m1872isFailureimpl(objCreateFailure)) {
                obj2 = objCreateFailure;
            }
            Set<String> set = (Set) obj2;
            if (set != null) {
                params.LJIJJLI = set;
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS254S0300000_31 aLambdaS254S0300000_31, Object obj) {
        String queryParameter;
        ISchemaData schemaData;
        Uri originUrl;
        String string;
        JSONObject jSONObject = (JSONObject) obj;
        CJPayAnnieWebGlobalConfigService cJPayAnnieWebGlobalConfigService = (CJPayAnnieWebGlobalConfigService) aLambdaS254S0300000_31.l2;
        ContextProviderFactory contextProviderFactory = (ContextProviderFactory) aLambdaS254S0300000_31.l0;
        Unit unit = null;
        if (jSONObject != null) {
            try {
                JSONObject jSONObject2 = new JSONObject();
                KtSafeMethodExtensionKt.safePut(jSONObject2, "stage", "TTWebViewSslError");
                cJPayAnnieWebGlobalConfigService.getClass();
                BulletContext bulletContext = (BulletContext) contextProviderFactory.provideInstance(BulletContext.class);
                if (bulletContext == null || (schemaData = bulletContext.getSchemaData()) == null || (originUrl = schemaData.getOriginUrl()) == null || (string = originUrl.toString()) == null || (queryParameter = CJSchemaExtensionKt.getQueryParameter(string, "url")) == null) {
                    queryParameter = "";
                }
                KtSafeMethodExtensionKt.safePut(jSONObject2, "url", queryParameter);
                KtSafeMethodExtensionKt.safePut(jSONObject2, "error_msg", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                AppLogService appLogService = (AppLogService) CJServiceManager.INSTANCE.getService(AppLogService.class);
                if (appLogService != null) {
                    appLogService.onEventV3("wallet_rd_hybrid_error", jSONObject2);
                }
                ICJTagKt.i(cJPayAnnieWebGlobalConfigService, "TTWebViewSslError: " + jSONObject2);
                unit = Unit.INSTANCE;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.cai.sd.inf1.ba.im.con.ann10.ext1.CJPayAnnieWebGlobalConfigService$createKitViewLifecycleDelegate$1$listener$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
        Result.m1866constructorimpl(unit);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(ALambdaS254S0300000_31 aLambdaS254S0300000_31, Object obj) {
        BulletContentModel bulletContentModel = (BulletContentModel) obj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("fetchBulletContent rsp.status_code=");
        sb.append(bulletContentModel.status_code);
        IMLog.LIZ(StringBuilderCache.release(sb));
        if (bulletContentModel.status_code == 0) {
            CompletionBlock completionBlock = (CompletionBlock) aLambdaS254S0300000_31.l0;
            XBaseModel xBaseModelCreateModel = XBridgeResultModelArguments.INSTANCE.createModel(InterfaceC1491710ooQ.class);
            InterfaceC1491710ooQ interfaceC1491710ooQ = (InterfaceC1491710ooQ) xBaseModelCreateModel;
            interfaceC1491710ooQ.setMsgType(bulletContentModel.LJJLIIIJLLLLLLLZ());
            interfaceC1491710ooQ.setMsgContent(bulletContentModel.LJJLIIIJLJLI());
            CompletionBlock.DefaultImpls.onSuccess$default(completionBlock, (XBaseResultModel) xBaseModelCreateModel, null, 2, null);
            C553401yz.LIZ(0, ((C1492200opD) aLambdaS254S0300000_31.l2).a, System.currentTimeMillis() - ((C1492200opD) aLambdaS254S0300000_31.l2).d, String.valueOf(((InterfaceC1492190opC) aLambdaS254S0300000_31.l1).toJSON()), null, null);
        } else {
            CompletionBlock completionBlock2 = (CompletionBlock) aLambdaS254S0300000_31.l0;
            String str = bulletContentModel.status_msg;
            if (str == null) {
                str = "";
            }
            CompletionBlock.DefaultImpls.onFailure$default(completionBlock2, 0, str, null, 4, null);
            C553401yz.LIZ(1, ((C1492200opD) aLambdaS254S0300000_31.l2).a, System.currentTimeMillis() - ((C1492200opD) aLambdaS254S0300000_31.l2).d, String.valueOf(((InterfaceC1492190opC) aLambdaS254S0300000_31.l1).toJSON()), bulletContentModel.status_msg, null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS254S0300000_31 aLambdaS254S0300000_31, Object obj) {
        Response response = (Response) obj;
        if (((ResourceFetcherChain) aLambdaS254S0300000_31.l2).LIZIZ) {
            Response response2 = ((ResourceFetcherChain) aLambdaS254S0300000_31.l2).LIZLLL;
            response2.LIZ = true;
            response2.getErrorInfo().LIZJ(ErrorInfo.Type.Pipeline, 2, "ResourceLoaderChain# on cancel load");
            C1530670ppG.LIZ(((ResourceFetcherChain) aLambdaS254S0300000_31.l2).LJI.LJI, 3, "ResourceFetcherChain", "ResourceLoaderChain# on cancel load", false, null, null, 56);
            ((Function1) aLambdaS254S0300000_31.l0).invoke(((ResourceFetcherChain) aLambdaS254S0300000_31.l2).LIZLLL);
        } else if (response.isSucceed()) {
            String simpleName = ((ResourceFetcher) aLambdaS254S0300000_31.l1).getClass().getSimpleName();
            Intrinsics.checkExpressionValueIsNotNull(simpleName, "fetcher.javaClass.simpleName");
            response.LJIJI = simpleName;
            ((Function1) aLambdaS254S0300000_31.l0).invoke(((ResourceFetcherChain) aLambdaS254S0300000_31.l2).LIZLLL);
        } else {
            C1530670ppG c1530670ppG = ((ResourceFetcherChain) aLambdaS254S0300000_31.l2).LJI.LJI;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("fetchAsync error:");
            sb.append(response.getErrorInfo());
            C1530670ppG.LIZ(c1530670ppG, 6, "ResourceFetcherChain", StringBuilderCache.release(sb), true, null, "fetcher_load_error", 16);
            if (!((ResourceFetcherChain) aLambdaS254S0300000_31.l2).LJ.isEmpty()) {
                ((ResourceFetcherChain) aLambdaS254S0300000_31.l2).LIZJ((Function1) aLambdaS254S0300000_31.l0);
            } else {
                ((Function1) aLambdaS254S0300000_31.l0).invoke(response);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS254S0300000_31 aLambdaS254S0300000_31, Object obj) {
        C1561090qcK c1561090qcK;
        ResourceFrom resourceFrom;
        ResourceFrom resourceFrom2;
        C1561110qcM resourceMetaData = (C1561110qcM) obj;
        Intrinsics.checkNotNullParameter(resourceMetaData, "resourceMetaData");
        C1561120qcN c1561120qcN = resourceMetaData.LIZ;
        C1561100qcL c1561100qcL = null;
        if ((c1561120qcN instanceof C1561090qcK) && c1561120qcN != null) {
            c1561090qcK = (C1561090qcK) c1561120qcN;
        } else {
            c1561090qcK = null;
        }
        if ((c1561120qcN instanceof C1561100qcL) && c1561120qcN != null) {
            c1561100qcL = (C1561100qcL) c1561120qcN;
        }
        if (c1561090qcK != null) {
            if (c1561090qcK.LIZIZ == com.bytedance.forest.model.ResourceFrom.GECKO) {
                resourceFrom2 = ResourceFrom.GECKO;
            } else {
                resourceFrom2 = ResourceFrom.CDN;
            }
            ((InterfaceC1561190qcU) aLambdaS254S0300000_31.l0).LJFF(new C1561200qcV(c1561090qcK.LIZ, null, null, ResourceType.DISK, resourceFrom2, null));
            if (resourceFrom2 == ResourceFrom.GECKO) {
                ((InterfaceC1561190qcU) aLambdaS254S0300000_31.l0).LIZLLL();
            } else {
                ((InterfaceC1561190qcU) aLambdaS254S0300000_31.l0).LIZJ();
            }
        } else if (c1561100qcL != null) {
            if (c1561100qcL.LIZIZ == com.bytedance.forest.model.ResourceFrom.GECKO) {
                resourceFrom = ResourceFrom.GECKO;
            } else {
                resourceFrom = ResourceFrom.CDN;
            }
            ((InterfaceC1561190qcU) aLambdaS254S0300000_31.l0).LJFF(new C1561200qcV(null, c1561100qcL.LIZ, ((C1561180qcT) aLambdaS254S0300000_31.l1).LIZLLL, ResourceType.DISK, resourceFrom, null));
            if (resourceFrom == ResourceFrom.GECKO) {
                ((InterfaceC1561190qcU) aLambdaS254S0300000_31.l0).LIZLLL();
            } else {
                ((InterfaceC1561190qcU) aLambdaS254S0300000_31.l0).LIZJ();
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS254S0300000_31 aLambdaS254S0300000_31, Object obj) {
        boolean z;
        String sourceType;
        com.bytedance.forest.model.ResourceFrom from;
        com.bytedance.forest.model.ResourceFrom from2;
        Response res = (Response) obj;
        Intrinsics.checkNotNullParameter(res, "res");
        if (res.isSucceed()) {
            byte[] bArrProvideBytes = res.provideBytes();
            if (bArrProvideBytes == null) {
                ((Function1) aLambdaS254S0300000_31.l0).invoke(new Throwable("forest load success, but null bytes"));
            } else {
                if (res.getFrom() == com.bytedance.forest.model.ResourceFrom.MEMORY) {
                    z = true;
                } else {
                    z = false;
                }
                ResourceLoader resourceLoader = (ResourceLoader) aLambdaS254S0300000_31.l2;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("loadWithForest: isMemory = ");
                sb.append(z);
                String strRelease = StringBuilderCache.release(sb);
                resourceLoader.getClass();
                ResourceLoader.LJII(strRelease, null);
                ResourceLoader resourceLoader2 = (ResourceLoader) aLambdaS254S0300000_31.l2;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("loadWithForest: filePath = ");
                sb2.append(res.getFilePath());
                String strRelease2 = StringBuilderCache.release(sb2);
                resourceLoader2.getClass();
                ResourceLoader.LJII(strRelease2, null);
                if (!z) {
                    sourceType = res.getSourceType(res.from);
                } else {
                    sourceType = res.getSourceType(res.getOriginFrom());
                }
                ResourceLoader resourceLoader3 = (ResourceLoader) aLambdaS254S0300000_31.l2;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("loadWithForest: resFrom = ");
                sb3.append(sourceType);
                String strRelease3 = StringBuilderCache.release(sb3);
                resourceLoader3.getClass();
                ResourceLoader.LJII(strRelease3, null);
                String filePath = res.getFilePath();
                if (filePath != null && filePath.length() != 0) {
                    ((ResourceLoader) aLambdaS254S0300000_31.l2).getClass();
                    ResourceLoader.LJII("get_load_result", null);
                    Function1 function1 = (Function1) aLambdaS254S0300000_31.l1;
                    C1561110qcM c1561110qcM = new C1561110qcM();
                    File file = new File(res.getFilePath());
                    if (z) {
                        from2 = res.getOriginFrom();
                    } else {
                        from2 = res.getFrom();
                    }
                    C1561090qcK c1561090qcK = new C1561090qcK(file, from2);
                    res.isCache();
                    Uri.parse(res.getFilePath());
                    c1561110qcM.LIZ = c1561090qcK;
                    function1.invoke(c1561110qcM);
                } else {
                    ((ResourceLoader) aLambdaS254S0300000_31.l2).getClass();
                    ResourceLoader.LJII("get_resource_meta_data", null);
                    Function1 function12 = (Function1) aLambdaS254S0300000_31.l1;
                    C1561110qcM c1561110qcM2 = new C1561110qcM();
                    ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArrProvideBytes);
                    if (z) {
                        from = res.getOriginFrom();
                    } else {
                        from = res.getFrom();
                    }
                    c1561110qcM2.LIZ = new C1561100qcL(byteArrayInputStream, from);
                    function12.invoke(c1561110qcM2);
                }
            }
        } else {
            Function1 function13 = (Function1) aLambdaS254S0300000_31.l0;
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("forest load failed, error msg: ");
            sb4.append(res.getErrorInfo());
            function13.invoke(new Throwable(StringBuilderCache.release(sb4)));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x0218  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$1(kotlin.jvm.internal.ALambdaS254S0300000_31 r16, java.lang.Object r17) {
        /*
            Method dump skipped, instructions count: 594
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS254S0300000_31.invoke$1(kotlin.jvm.internal.ALambdaS254S0300000_31, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS254S0300000_31(CJPayAnnieWebGlobalConfigService.AnonymousClass1 anonymousClass1, CJPayAnnieWebGlobalConfigService cJPayAnnieWebGlobalConfigService, ContextProviderFactory contextProviderFactory, int i) {
        super(1);
        this.$t = i;
        this.l1 = anonymousClass1;
        this.l2 = cJPayAnnieWebGlobalConfigService;
        this.l0 = contextProviderFactory;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS254S0300000_31(AnnieXLynxModel annieXLynxModel, AnnieXLynxEngine annieXLynxEngine, LynxLoadMode lynxLoadMode, int i) {
        super(1);
        this.$t = i;
        this.l0 = annieXLynxModel;
        this.l2 = annieXLynxEngine;
        this.l1 = lynxLoadMode;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS254S0300000_31(com.lynx.tasm.resourceprovider.LynxResourceCallback lynxResourceCallback, com.lynx.tasm.resourceprovider.LynxResourceCallback<byte[]> lynxResourceCallback2, ForestLynxGenericResourceProvider forestLynxGenericResourceProvider, LynxResourceRequest.LynxResourceType lynxResourceType) {
        super(1);
        this.$t = lynxResourceType;
        this.l0 = lynxResourceCallback;
        this.l2 = lynxResourceCallback2;
        this.l1 = forestLynxGenericResourceProvider;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS254S0300000_31(com.lynx.tasm.resourceprovider.LynxResourceCallback lynxResourceCallback, com.lynx.tasm.resourceprovider.LynxResourceCallback<byte[]> lynxResourceCallback2, DefaultLynxGenericResourceProvider defaultLynxGenericResourceProvider, LynxResourceRequest.LynxResourceType lynxResourceType) {
        super(1);
        this.$t = lynxResourceType;
        this.l0 = lynxResourceCallback;
        this.l2 = lynxResourceCallback2;
        this.l1 = defaultLynxGenericResourceProvider;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS254S0300000_31(CompletionBlock completionBlock, CompletionBlock<InterfaceC1491710ooQ> completionBlock2, C1492200opD c1492200opD, InterfaceC1492190opC interfaceC1492190opC) {
        super(1);
        this.$t = interfaceC1492190opC;
        this.l0 = completionBlock;
        this.l2 = completionBlock2;
        this.l1 = c1492200opD;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS254S0300000_31(GeckoFetcher geckoFetcher, GeckoConfig geckoConfig, Function1 function1, int i) {
        super(1);
        this.$t = i;
        this.l2 = geckoFetcher;
        this.l1 = geckoConfig;
        this.l0 = function1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS254S0300000_31(AppCompatActivity appCompatActivity, AppCompatActivity appCompatActivity2, ValueCallback<Uri[]> valueCallback, InterfaceC1545140qCb interfaceC1545140qCb) {
        super(1);
        this.$t = interfaceC1545140qCb;
        this.l2 = appCompatActivity;
        this.l1 = appCompatActivity2;
        this.l0 = valueCallback;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS254S0300000_31(C1494830otS c1494830otS, View view, InterfaceC1494820otR interfaceC1494820otR, int i) {
        super(1);
        this.$t = i;
        this.l2 = c1494830otS;
        this.l1 = view;
        this.l0 = interfaceC1494820otR;
    }
}
