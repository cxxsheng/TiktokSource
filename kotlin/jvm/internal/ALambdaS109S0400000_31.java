package kotlin.jvm.internal;

import X.AbstractC1523690pe0;
import X.C0WA3;
import X.C0WAR;
import X.C1495910ovC;
import X.C1495960ovH;
import X.C1501120p3b;
import X.C1524210peq;
import X.C1524950pg2;
import X.C1525000pg7;
import X.C1526030phm;
import X.C1526580pif;
import X.C1529640pnb;
import X.C1530850ppY;
import X.C1567360qmR;
import X.C1723450uqC;
import X.C1747460vSv;
import X.C1747680vTH;
import X.C1747810vTU;
import X.C1747820vTV;
import X.C1748600vUl;
import X.C2380191Hzi;
import X.C970260bFN;
import X.InterfaceC1495880ov9;
import X.InterfaceC1495900ovB;
import X.InterfaceC1495930ovE;
import X.InterfaceC1495950ovG;
import X.InterfaceC1508420pFN;
import X.InterfaceC1526160phz;
import X.InterfaceC1561080qcJ;
import android.app.Activity;
import android.net.Uri;
import android.os.Bundle;
import android.util.LruCache;
import android.webkit.WebResourceResponse;
import com.bytedance.android.ad.sheo.resource.ResourceLoadCallback;
import com.bytedance.android.ad.sheo.resource.ResourceResult;
import com.bytedance.android.ad.sheo.resource.SHDefaultResourceLoader;
import com.bytedance.forest.Forest;
import com.bytedance.forest.model.RequestOperation;
import com.bytedance.forest.model.Response;
import com.bytedance.forest.model.Status;
import com.bytedance.forest.pollyfill.ForestNetAPI;
import com.bytedance.ies.argus.strategy.provider.client.WebMainFrameScriptInjectStrategyProvider;
import com.bytedance.ies.bullet.core.BulletContext;
import com.bytedance.ies.bullet.core.BulletRLContext;
import com.bytedance.ies.bullet.forest.ForestResourceInfo;
import com.bytedance.ies.bullet.kit.resourceloader.loader.AssetsLoader;
import com.bytedance.ies.bullet.lynx.LynxKitView;
import com.bytedance.ies.bullet.service.base.ResourceInfo;
import com.bytedance.ies.ugc.aweme.cube.api.model.CubeInternalSchemaModel;
import com.bytedance.ies.ugc.aweme.cube.impl.CubeInstance;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.exception.IllegalInputParamException;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.platform.web.WebPlatformDataProcessor;
import com.bytedance.ies.xbridge.utils.XBridgeResultModelArguments;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.pia.core.api.resource.LoadFrom;
import com.lynx.tasm.LynxUpdateMeta;
import com.lynx.tasm.LynxView;
import com.lynx.tasm.TemplateData;
import com.ss.android.ugc.aweme.commercialize.feed.halfpage.AdPhoneNumberHalfPageComponent;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.streak.pet.cache.FlameAchieveCache;
import com.ss.android.ugc.aweme.im.streak.pet.cache.PetInviteCache;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import java.lang.reflect.Method;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public class ALambdaS109S0400000_31 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS109S0400000_31(C1495910ovC c1495910ovC, C1495910ovC c1495910ovC2, InterfaceC1495900ovB interfaceC1495900ovB, CompletionBlock<InterfaceC1495880ov9> completionBlock, XBridgePlatformType xBridgePlatformType) {
        super(1);
        this.$t = xBridgePlatformType;
        this.l3 = c1495910ovC;
        this.l1 = c1495910ovC2;
        this.l0 = interfaceC1495900ovB;
        this.l2 = completionBlock;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS109S0400000_31(C1495960ovH c1495960ovH, C1495960ovH c1495960ovH2, InterfaceC1495950ovG interfaceC1495950ovG, CompletionBlock<InterfaceC1495930ovE> completionBlock, XBridgePlatformType xBridgePlatformType) {
        super(1);
        this.$t = xBridgePlatformType;
        this.l3 = c1495960ovH;
        this.l1 = c1495960ovH2;
        this.l0 = interfaceC1495950ovG;
        this.l2 = completionBlock;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS109S0400000_31(ResourceLoadCallback resourceLoadCallback, SHDefaultResourceLoader sHDefaultResourceLoader, InterfaceC1561080qcJ interfaceC1561080qcJ, SHDefaultResourceLoader.LynxResourceConfig lynxResourceConfig, int i) {
        super(1);
        this.$t = i;
        this.l0 = resourceLoadCallback;
        this.l3 = sHDefaultResourceLoader;
        this.l2 = interfaceC1561080qcJ;
        this.l1 = lynxResourceConfig;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS109S0400000_31(Forest forest, C1530850ppY c1530850ppY, RequestOperation requestOperation, Function1 function1, int i) {
        super(1);
        this.$t = i;
        this.l3 = forest;
        this.l1 = c1530850ppY;
        this.l2 = requestOperation;
        this.l0 = function1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS109S0400000_31(WebMainFrameScriptInjectStrategyProvider webMainFrameScriptInjectStrategyProvider, WebMainFrameScriptInjectStrategyProvider webMainFrameScriptInjectStrategyProvider2, WebResourceResponse webResourceResponse, List<C1525000pg7> list, AbstractC1523690pe0 abstractC1523690pe0) {
        super(1);
        this.$t = abstractC1523690pe0;
        this.l3 = webMainFrameScriptInjectStrategyProvider;
        this.l0 = webMainFrameScriptInjectStrategyProvider2;
        this.l1 = webResourceResponse;
        this.l2 = list;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS109S0400000_31(Ref.ObjectRef objectRef, Ref.ObjectRef<ResourceInfo> objectRef2, ResourceInfo resourceInfo, CountDownLatch countDownLatch, AssetsLoader assetsLoader) {
        super(1);
        this.$t = assetsLoader;
        this.l2 = objectRef;
        this.l1 = objectRef2;
        this.l0 = resourceInfo;
        this.l3 = countDownLatch;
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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS109S0400000_31 aLambdaS109S0400000_31, Object obj) {
        ((C1524210peq) ((AbstractC1523690pe0) aLambdaS109S0400000_31.l2)).LIZIZ = ((WebMainFrameScriptInjectStrategyProvider) aLambdaS109S0400000_31.l3).LIZJ((WebResourceResponse) aLambdaS109S0400000_31.l0, (List) aLambdaS109S0400000_31.l1, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS109S0400000_31 aLambdaS109S0400000_31, Object obj) {
        ((C1530850ppY) aLambdaS109S0400000_31.l1).LIZIZ(null, new String[]{"res_load_internal_finish", "res_pipeline_finish"});
        ((RequestOperation) aLambdaS109S0400000_31.l2).LJ = Status.FINISHED;
        ((Forest) aLambdaS109S0400000_31.l3).finishWithCallback((Response) obj, (C1530850ppY) aLambdaS109S0400000_31.l1, (Function1) aLambdaS109S0400000_31.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS109S0400000_31 aLambdaS109S0400000_31, Object obj) {
        C1524950pg2.LIZJ("WebMainFrameScriptInjectStrategyProvider", "inject script success with handle csp, no script directive, not modify csp header");
        ((C1524210peq) ((AbstractC1523690pe0) aLambdaS109S0400000_31.l2)).LIZIZ = ((WebMainFrameScriptInjectStrategyProvider) aLambdaS109S0400000_31.l3).LIZJ((WebResourceResponse) aLambdaS109S0400000_31.l0, (List) aLambdaS109S0400000_31.l1, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS109S0400000_31 aLambdaS109S0400000_31, Object obj) {
        C1524950pg2.LIZJ("WebMainFrameScriptInjectStrategyProvider", "inject script success with handle csp, unsafe inline enable, not modify csp header");
        ((C1524210peq) ((AbstractC1523690pe0) aLambdaS109S0400000_31.l2)).LIZIZ = ((WebMainFrameScriptInjectStrategyProvider) aLambdaS109S0400000_31.l3).LIZJ((WebResourceResponse) aLambdaS109S0400000_31.l0, (List) aLambdaS109S0400000_31.l1, null);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r5v1, types: [T, com.bytedance.ies.bullet.service.base.ResourceInfo, java.lang.Object] */
    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS109S0400000_31 aLambdaS109S0400000_31, Object obj) throws JSONException {
        ?? it = (ResourceInfo) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((Ref.ObjectRef) aLambdaS109S0400000_31.l2).element = it;
        JSONArray pipelineStatus = ((ResourceInfo) aLambdaS109S0400000_31.l1).getPipelineStatus();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("name", ((AssetsLoader) aLambdaS109S0400000_31.l3).LIZ);
        jSONObject.put("status", "success");
        pipelineStatus.put(jSONObject);
        ((CountDownLatch) aLambdaS109S0400000_31.l0).countDown();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS109S0400000_31 aLambdaS109S0400000_31, Object obj) {
        String message;
        ResourceResult it = (ResourceResult) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (!it.isSuccess()) {
            Throwable throwable = it.getThrowable();
            if (throwable == null || (message = throwable.getMessage()) == null) {
                message = "";
            }
            ((ResourceLoadCallback) aLambdaS109S0400000_31.l0).onFailGetResultFromGecko(message);
            ((ResourceLoadCallback) aLambdaS109S0400000_31.l0).onFailGetFromGeckoThenTryCdn();
            ((SHDefaultResourceLoader) aLambdaS109S0400000_31.l3).fromCDN((InterfaceC1561080qcJ) aLambdaS109S0400000_31.l2, (SHDefaultResourceLoader.LynxResourceConfig) aLambdaS109S0400000_31.l1, (ResourceLoadCallback) aLambdaS109S0400000_31.l0);
        } else {
            ((ResourceLoadCallback) aLambdaS109S0400000_31.l0).onSuccessGetResultFromGecko();
            ((ResourceLoadCallback) aLambdaS109S0400000_31.l0).onResult(it);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS109S0400000_31 aLambdaS109S0400000_31, Object obj) {
        LynxKitView updateData = (LynxKitView) obj;
        Intrinsics.checkNotNullParameter(updateData, "$this$updateData");
        LynxView lynxViewRealView = updateData.realView();
        if (lynxViewRealView != null) {
            LynxUpdateMeta.Builder builder = new LynxUpdateMeta.Builder();
            CubeInstance cubeInstance = (CubeInstance) aLambdaS109S0400000_31.l3;
            Map<String, ? extends Object> map = (Map) aLambdaS109S0400000_31.l1;
            CubeInternalSchemaModel cubeInternalSchemaModel = (CubeInternalSchemaModel) aLambdaS109S0400000_31.l2;
            Map map2 = (Map) aLambdaS109S0400000_31.l0;
            cubeInstance.LIZLLL(map, cubeInternalSchemaModel);
            builder.setUpdatedGlobalProps(TemplateData.fromMap(cubeInstance.LJI));
            TemplateData templateDataFromMap = TemplateData.fromMap(map2);
            templateDataFromMap.put("bullet_update_type", 1);
            builder.setUpdatedData(templateDataFromMap);
            lynxViewRealView.updateMetaData(builder.build());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS109S0400000_31 aLambdaS109S0400000_31, Object obj) throws IllegalInputParamException {
        Pair item = (Pair) obj;
        Intrinsics.checkNotNullParameter(item, "item");
        if (ArraysKt___ArraysKt.contains((int[]) aLambdaS109S0400000_31.l1, ((WebPlatformDataProcessor) aLambdaS109S0400000_31.l3).getInt(item.getSecond()))) {
            return Unit.INSTANCE;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append((String) ((Map.Entry) aLambdaS109S0400000_31.l0).getKey());
        sb.append(" has wrong value.should be one of ");
        sb.append(ArraysKt___ArraysJvmKt.asList((int[]) aLambdaS109S0400000_31.l1));
        sb.append(" but got ");
        sb.append(aLambdaS109S0400000_31.l2);
        throw new IllegalInputParamException(StringBuilderCache.release(sb));
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS109S0400000_31 aLambdaS109S0400000_31, Object obj) {
        LynxKitView updateData = (LynxKitView) obj;
        Intrinsics.checkNotNullParameter(updateData, "$this$updateData");
        LynxView lynxViewRealView = updateData.realView();
        if (lynxViewRealView != null) {
            LynxUpdateMeta.Builder builder = new LynxUpdateMeta.Builder();
            com.bytedance.locallife.cube.impl.CubeInstance cubeInstance = (com.bytedance.locallife.cube.impl.CubeInstance) aLambdaS109S0400000_31.l3;
            Map<String, ? extends Object> map = (Map) aLambdaS109S0400000_31.l1;
            com.bytedance.locallife.cube.api.model.CubeInternalSchemaModel cubeInternalSchemaModel = (com.bytedance.locallife.cube.api.model.CubeInternalSchemaModel) aLambdaS109S0400000_31.l2;
            Map map2 = (Map) aLambdaS109S0400000_31.l0;
            cubeInstance.LIZLLL(map, cubeInternalSchemaModel);
            builder.setUpdatedGlobalProps(TemplateData.fromMap(cubeInstance.LJI));
            TemplateData templateDataFromMap = TemplateData.fromMap(map2);
            templateDataFromMap.put("bullet_update_type", 1);
            builder.setUpdatedData(templateDataFromMap);
            lynxViewRealView.updateMetaData(builder.build());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS109S0400000_31 aLambdaS109S0400000_31, Object obj) throws com.bytedance.sdk.xbridge.cn.registry.core.exception.IllegalInputParamException {
        Pair item = (Pair) obj;
        Intrinsics.checkNotNullParameter(item, "item");
        if (ArraysKt___ArraysKt.contains((int[]) aLambdaS109S0400000_31.l1, ((com.bytedance.sdk.xbridge.cn.platform.web.WebPlatformDataProcessor) aLambdaS109S0400000_31.l3).LJ(item.getSecond()))) {
            return Unit.INSTANCE;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append((String) ((Map.Entry) aLambdaS109S0400000_31.l0).getKey());
        sb.append(" has wrong value.should be one of ");
        sb.append(ArraysKt___ArraysJvmKt.asList((int[]) aLambdaS109S0400000_31.l1));
        sb.append(" but got ");
        sb.append(aLambdaS109S0400000_31.l2);
        throw new com.bytedance.sdk.xbridge.cn.registry.core.exception.IllegalInputParamException(StringBuilderCache.release(sb));
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS109S0400000_31 aLambdaS109S0400000_31, Object obj) throws NumberFormatException {
        C970260bFN it = (C970260bFN) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C1495960ovH c1495960ovH = (C1495960ovH) aLambdaS109S0400000_31.l3;
        InterfaceC1495950ovG interfaceC1495950ovG = (InterfaceC1495950ovG) aLambdaS109S0400000_31.l1;
        CompletionBlock completionBlock = (CompletionBlock) aLambdaS109S0400000_31.l0;
        c1495960ovH.getClass();
        C1748600vUl c1748600vUl = C1748600vUl.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(" 准备刷新数据拉  ");
        sb.append(interfaceC1495950ovG.getScene());
        sb.append(' ');
        sb.append(interfaceC1495950ovG.getConversationID());
        sb.append(' ');
        sb.append(interfaceC1495950ovG.getConversationShortID());
        C1748600vUl.LJFF(c1748600vUl, StringBuilderCache.release(sb), null, 6);
        String scene = interfaceC1495950ovG.getScene();
        if (Intrinsics.areEqual(scene, "invite")) {
            LruCache<Long, C1501120p3b> lruCache = PetInviteCache.LIZ;
            PetInviteCache.LJ(it);
        } else if (Intrinsics.areEqual(scene, "achieve")) {
            FlameAchieveCache.LIZ.LJI(it);
        }
        InterfaceC1495930ovE interfaceC1495930ovE = (InterfaceC1495930ovE) XBridgeResultModelArguments.INSTANCE.createModel(InterfaceC1495930ovE.class);
        interfaceC1495930ovE.setSuccess(1);
        CompletionBlock.DefaultImpls.onSuccess$default(completionBlock, interfaceC1495930ovE, null, 2, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS109S0400000_31 aLambdaS109S0400000_31, Object obj) throws JSONException {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        JSONArray pipelineStatus = ((ResourceInfo) aLambdaS109S0400000_31.l1).getPipelineStatus();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("name", ((AssetsLoader) aLambdaS109S0400000_31.l3).LIZ);
        jSONObject.put("status", "fail");
        jSONObject.put("message", String.valueOf(it.getMessage()));
        pipelineStatus.put(jSONObject);
        ((Ref.BooleanRef) aLambdaS109S0400000_31.l2).element = false;
        ((CountDownLatch) aLambdaS109S0400000_31.l0).countDown();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS109S0400000_31 aLambdaS109S0400000_31, Object obj) {
        boolean z;
        BulletRLContext resourceContext;
        Response response = (Response) obj;
        Intrinsics.checkNotNullParameter(response, "response");
        if (response.isSucceed()) {
            BulletContext context = ((LynxKitView) aLambdaS109S0400000_31.l3).getDelegate().getContext();
            if (context != null && (resourceContext = context.getResourceContext()) != null) {
                resourceContext.setResFrom(response.getSourceType(response.getFrom()));
            }
            Function2 function2 = (Function2) aLambdaS109S0400000_31.l1;
            ForestResourceInfo forestResourceInfo = new ForestResourceInfo((Uri) aLambdaS109S0400000_31.l2, response);
            C1526580pif c1526580pif = ((LynxKitView) aLambdaS109S0400000_31.l3).k;
            if (c1526580pif != null) {
                z = c1526580pif.LJIILLIIL;
            } else {
                z = true;
            }
            function2.invoke(forestResourceInfo, Boolean.valueOf(z));
        } else {
            Function1 function1 = (Function1) aLambdaS109S0400000_31.l0;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Forest load template failed, msg=");
            sb.append(response.getErrorInfo());
            function1.invoke(new IllegalStateException(StringBuilderCache.release(sb)));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS109S0400000_31 aLambdaS109S0400000_31, Object obj) {
        C0WA3 c0wa3LIZLLL;
        Map<String, String> map;
        Response it = (Response) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.isSucceed()) {
            ForestNetAPI.HttpResponse httpResponse = it.LJ;
            if (httpResponse != null && (map = httpResponse.LIZJ) != null) {
                map.put("x-ttwebview-response-update-time", String.valueOf(it.getVersion()));
            }
            InterfaceC1508420pFN interfaceC1508420pFN = (InterfaceC1508420pFN) aLambdaS109S0400000_31.l3;
            WebResourceResponse webResourceResponseProvideWebResourceResponse = it.provideWebResourceResponse();
            if (webResourceResponseProvideWebResourceResponse != null) {
                InterfaceC1526160phz interfaceC1526160phz = (InterfaceC1526160phz) aLambdaS109S0400000_31.l2;
                LoadFrom loadFrom = (LoadFrom) aLambdaS109S0400000_31.l0;
                if (interfaceC1526160phz.getOptions() != null && interfaceC1526160phz.getOptions().containsKey("copyResponse")) {
                    webResourceResponseProvideWebResourceResponse.setData(new C2380191Hzi(webResourceResponseProvideWebResourceResponse.getData()));
                }
                c0wa3LIZLLL = C1526030phm.LIZLLL(webResourceResponseProvideWebResourceResponse, loadFrom);
            } else {
                c0wa3LIZLLL = null;
            }
            interfaceC1508420pFN.accept(c0wa3LIZLLL);
        } else {
            ((InterfaceC1508420pFN) aLambdaS109S0400000_31.l1).accept(new Throwable("anniex pia load resource error"));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x00a6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$14(kotlin.jvm.internal.ALambdaS109S0400000_31 r7, java.lang.Object r8) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 250
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS109S0400000_31.invoke$14(kotlin.jvm.internal.ALambdaS109S0400000_31, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS109S0400000_31 aLambdaS109S0400000_31, Object obj) throws JSONException {
        C1747810vTU c1747810vTU;
        C970260bFN it = (C970260bFN) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C1495910ovC c1495910ovC = (C1495910ovC) aLambdaS109S0400000_31.l3;
        InterfaceC1495900ovB interfaceC1495900ovB = (InterfaceC1495900ovB) aLambdaS109S0400000_31.l1;
        CompletionBlock completionBlock = (CompletionBlock) aLambdaS109S0400000_31.l0;
        c1495910ovC.getClass();
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(interfaceC1495900ovB.getConversationID());
        C1747820vTV c1747820vTV = it.LIZIZ.i;
        boolean z = true;
        if (c1747820vTV == null || (c1747810vTU = c1747820vTV.LIZ) == null || !c1747810vTU.LJ()) {
            z = false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("zyh ttt 准备养新精灵 ");
        sb.append(interfaceC1495900ovB.getConversationID());
        sb.append(' ');
        sb.append(interfaceC1495900ovB.getScene());
        sb.append(" isMax");
        sb.append(z);
        IMLog.i(StringBuilderCache.release(sb));
        InterfaceC1495880ov9 interfaceC1495880ov9 = (InterfaceC1495880ov9) XBridgeResultModelArguments.INSTANCE.createModel(InterfaceC1495880ov9.class);
        if (conversationLJII == null) {
            IMLog.i("zyh ttt 准备养新精灵 conversation是null");
            interfaceC1495880ov9.setSuccess(-1);
            completionBlock.onFailure(-2, "找不到conversation信息", interfaceC1495880ov9);
        }
        if (Intrinsics.areEqual(interfaceC1495900ovB.getScene(), "achieve")) {
            C1747460vSv.LIZJ(null, it.LIZ, null, null, interfaceC1495900ovB.getBizExt(), null, 45);
            interfaceC1495880ov9.setSuccess(1);
            CompletionBlock.DefaultImpls.onSuccess$default(completionBlock, interfaceC1495880ov9, null, 2, null);
        } else {
            Activity topActivity = ActivityStack.getTopActivity();
            Intrinsics.checkNotNullExpressionValue(topActivity, "getTopActivity(...)");
            C1747680vTH.LIZLLL(topActivity, ConversationExtKt.LJIJJLI(conversationLJII, "OpenImAchievePageMethod"), it, null, Boolean.valueOf(z), Boolean.TRUE, "", interfaceC1495900ovB.getBizExt());
            interfaceC1495880ov9.setSuccess(1);
            CompletionBlock.DefaultImpls.onSuccess$default(completionBlock, interfaceC1495880ov9, null, 2, null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS109S0400000_31 aLambdaS109S0400000_31, Object obj) {
        BulletRLContext resourceContext;
        C1529640pnb response = (C1529640pnb) obj;
        Intrinsics.checkNotNullParameter(response, "response");
        if (response.isSucceed()) {
            BulletContext context = ((LynxKitView) aLambdaS109S0400000_31.l3).getDelegate().getContext();
            if (context != null && (resourceContext = context.getResourceContext()) != null) {
                resourceContext.setResFrom(response.getSourceType(response.getFrom()));
            }
            ((LynxKitView) aLambdaS109S0400000_31.l3).getClass();
            boolean z = true;
            if (response.LJIL && response.LJIJ() != null) {
                Function2 function2 = (Function2) aLambdaS109S0400000_31.l1;
                ForestResourceInfo forestResourceInfo = new ForestResourceInfo((Uri) aLambdaS109S0400000_31.l2, response);
                C1526580pif c1526580pif = ((LynxKitView) aLambdaS109S0400000_31.l3).k;
                if (c1526580pif != null) {
                    z = c1526580pif.LJIILLIIL;
                }
                function2.invoke(forestResourceInfo, Boolean.valueOf(z));
            } else {
                Function2 function22 = (Function2) aLambdaS109S0400000_31.l1;
                ForestResourceInfo forestResourceInfo2 = new ForestResourceInfo((Uri) aLambdaS109S0400000_31.l2, response);
                C1526580pif c1526580pif2 = ((LynxKitView) aLambdaS109S0400000_31.l3).k;
                if (c1526580pif2 != null) {
                    z = c1526580pif2.LJIILLIIL;
                }
                function22.invoke(forestResourceInfo2, Boolean.valueOf(z));
            }
        } else {
            Function1 function1 = (Function1) aLambdaS109S0400000_31.l0;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Forest load template failed, msg=");
            sb.append(response.getErrorInfo());
            function1.invoke(new IllegalStateException(StringBuilderCache.release(sb)));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS109S0400000_31(AdPhoneNumberHalfPageComponent adPhoneNumberHalfPageComponent, AdPhoneNumberHalfPageComponent adPhoneNumberHalfPageComponent2, Aweme aweme, Bundle bundle, Ref.ObjectRef<C1567360qmR> objectRef) {
        super(1);
        this.$t = objectRef;
        this.l3 = adPhoneNumberHalfPageComponent;
        this.l0 = adPhoneNumberHalfPageComponent2;
        this.l2 = aweme;
        this.l1 = bundle;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS109S0400000_31(ResourceInfo resourceInfo, Ref.BooleanRef booleanRef, CountDownLatch countDownLatch, AssetsLoader assetsLoader, int i) {
        super(1);
        this.$t = i;
        this.l1 = resourceInfo;
        this.l2 = booleanRef;
        this.l0 = countDownLatch;
        this.l3 = assetsLoader;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS109S0400000_31(int[] iArr, int[] iArr2, WebPlatformDataProcessor webPlatformDataProcessor, Map.Entry<String, ? extends Pair<Method, ? extends XBridgeParamField>> entry, Object obj) {
        super(1);
        this.$t = obj;
        this.l1 = iArr;
        this.l3 = iArr2;
        this.l0 = webPlatformDataProcessor;
        this.l2 = entry;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS109S0400000_31(int[] iArr, int[] iArr2, com.bytedance.sdk.xbridge.cn.platform.web.WebPlatformDataProcessor webPlatformDataProcessor, Map.Entry<String, ? extends Pair<Method, ? extends com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField>> entry, Object obj) {
        super(1);
        this.$t = obj;
        this.l1 = iArr;
        this.l3 = iArr2;
        this.l0 = webPlatformDataProcessor;
        this.l2 = entry;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS109S0400000_31(InterfaceC1508420pFN interfaceC1508420pFN, InterfaceC1508420pFN<C0WAR> interfaceC1508420pFN2, InterfaceC1508420pFN<Throwable> interfaceC1508420pFN3, InterfaceC1526160phz interfaceC1526160phz, LoadFrom loadFrom) {
        super(1);
        this.$t = loadFrom;
        this.l3 = interfaceC1508420pFN;
        this.l1 = interfaceC1508420pFN2;
        this.l2 = interfaceC1508420pFN3;
        this.l0 = interfaceC1526160phz;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS109S0400000_31(LynxKitView lynxKitView, LynxKitView lynxKitView2, Function2<? super ResourceInfo, ? super Boolean, Unit> function2, Uri uri, Function1<? super Throwable, Unit> function1) {
        super(1);
        this.$t = function1;
        this.l3 = lynxKitView;
        this.l1 = lynxKitView2;
        this.l2 = function2;
        this.l0 = uri;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS109S0400000_31(com.bytedance.locallife.cube.impl.CubeInstance cubeInstance, com.bytedance.locallife.cube.impl.CubeInstance cubeInstance2, Map<String, Object> map, com.bytedance.locallife.cube.api.model.CubeInternalSchemaModel cubeInternalSchemaModel, Map<String, Object> map2) {
        super(1);
        this.$t = map2;
        this.l3 = cubeInstance;
        this.l1 = cubeInstance2;
        this.l2 = map;
        this.l0 = cubeInternalSchemaModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS109S0400000_31(CubeInstance cubeInstance, CubeInstance cubeInstance2, Map<String, Object> map, CubeInternalSchemaModel cubeInternalSchemaModel, Map<String, Object> map2) {
        super(1);
        this.$t = map2;
        this.l3 = cubeInstance;
        this.l1 = cubeInstance2;
        this.l2 = map;
        this.l0 = cubeInternalSchemaModel;
    }
}
