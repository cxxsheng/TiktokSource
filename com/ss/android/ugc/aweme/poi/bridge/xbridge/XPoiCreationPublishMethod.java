package com.ss.android.ugc.aweme.poi.bridge.xbridge;

import X.AbstractC519950KKo;
import X.C1002310c54;
import X.C519890KKi;
import X.InterfaceC519920KKl;
import X.InterfaceC519930KKm;
import X.InterfaceC519940KKn;
import X.InterfaceC519960KKp;
import android.app.Activity;
import com.bytedance.scene.Scene;
import com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import com.ss.android.ugc.aweme.poi.bridge.helper.PoiImageDownloadHelper;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import org.json.JSONObject;

/* loaded from: classes5.dex */
public final class XPoiCreationPublishMethod extends AbstractC519950KKo implements StatefulMethod {
    public static final /* synthetic */ int f = 0;
    public InterfaceC519960KKp d;
    public long e;

    @Override // com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod
    public final void release() {
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.poi.bridge.xbridge.XPoiCreationPublishMethod$handle$1", f = "XPoiCreationPublishMethod.kt", i = {1}, l = {79, 85, 91}, m = "invokeSuspend", n = {"challengeInfo"}, s = {"L$0"})
    /* renamed from: com.ss.android.ugc.aweme.poi.bridge.xbridge.XPoiCreationPublishMethod$handle$1, reason: invalid class name */
    public final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ Activity $activity;
        public final /* synthetic */ IBDXBridgeContext $bridgeContext;
        public final /* synthetic */ CompletionBlock<InterfaceC519920KKl> $callback;
        public final /* synthetic */ InterfaceC519960KKp $params;
        public Object L$0;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(InterfaceC519960KKp interfaceC519960KKp, CompletionBlock<InterfaceC519920KKl> completionBlock, IBDXBridgeContext iBDXBridgeContext, Activity activity, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$params = interfaceC519960KKp;
            this.$callback = completionBlock;
            this.$bridgeContext = iBDXBridgeContext;
            this.$activity = activity;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return XPoiCreationPublishMethod.this.new AnonymousClass1(this.$params, this.$callback, this.$bridgeContext, this.$activity, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Removed duplicated region for block: B:33:0x00cf  */
        /* JADX WARN: Removed duplicated region for block: B:36:0x00e1  */
        /* JADX WARN: Removed duplicated region for block: B:39:0x00fb  */
        /* JADX WARN: Removed duplicated region for block: B:41:0x00ff A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:42:0x0100  */
        /* JADX WARN: Removed duplicated region for block: B:45:0x010a  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r23) {
            /*
                Method dump skipped, instructions count: 311
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.poi.bridge.xbridge.XPoiCreationPublishMethod.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public final void LIZJ(int i, Integer num, String str) {
        String enterFrom;
        InterfaceC519930KKm bizData;
        String shootWay;
        InterfaceC519930KKm bizData2;
        Pair[] pairArr = new Pair[4];
        pairArr[0] = TuplesKt.to(Scene.SCENE_SERVICE, 2);
        pairArr[1] = TuplesKt.to("code", Integer.valueOf(i));
        InterfaceC519960KKp interfaceC519960KKp = this.d;
        String str2 = "";
        if (interfaceC519960KKp == null || (bizData2 = interfaceC519960KKp.getBizData()) == null || (enterFrom = bizData2.getEnterFrom()) == null) {
            enterFrom = "";
        }
        pairArr[2] = TuplesKt.to("enter_from", enterFrom);
        InterfaceC519960KKp interfaceC519960KKp2 = this.d;
        if (interfaceC519960KKp2 != null && (bizData = interfaceC519960KKp2.getBizData()) != null && (shootWay = bizData.getShootWay()) != null) {
            str2 = shootWay;
        }
        pairArr[3] = TuplesKt.to("shoot_way", str2);
        Map params = MapsKt__MapsKt.mutableMapOf(pairArr);
        if (num != null) {
            params.put("sub_code", Integer.valueOf(num.intValue()));
        }
        if (str != null) {
            params.put("sub_code_msg", str);
        }
        Intrinsics.checkNotNullParameter(params, "params");
        C1002310c54.LIZLLL("poi_creation_stability", new JSONObject(params));
    }

    @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
    public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, CompletionBlock callback) {
        InterfaceC519960KKp params = (InterfaceC519960KKp) xBaseParamModel;
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.d = params;
        this.e = System.currentTimeMillis();
        List<InterfaceC519940KKn> instances = params.getInstances();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(instances, 10));
        for (InterfaceC519940KKn interfaceC519940KKn : instances) {
            arrayList.add(new C519890KKi(interfaceC519940KKn.getResource().getUrl(), interfaceC519940KKn.getResource().isLocal(), interfaceC519940KKn.getResource().getFileType().intValue()));
        }
        if (!PoiImageDownloadHelper.LIZ(arrayList)) {
            LIZJ(100, 103, "图片资源错误");
            LIZLLL(this, callback, 100, "参数错误", null, null, 24);
            return;
        }
        Activity ownerActivity = bridgeContext.getOwnerActivity();
        if (ownerActivity == null) {
            LIZLLL(this, callback, 101, "上下文环境错误", null, null, 56);
        } else {
            BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.MainScope(), null, null, new AnonymousClass1(params, callback, bridgeContext, ownerActivity, null), 3, null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x011a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZ(X.InterfaceC519960KKp r23, com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext r24, kotlin.coroutines.Continuation<? super java.util.List<? extends com.ss.ugc.aweme.EditorResource>> r25) {
        /*
            Method dump skipped, instructions count: 297
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.poi.bridge.xbridge.XPoiCreationPublishMethod.LIZ(X.0KKp, com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static void LIZIZ(XPoiCreationPublishMethod xPoiCreationPublishMethod, int i, String str, Long l, Long l2, int i2) {
        String enterFrom;
        InterfaceC519930KKm bizData;
        String shootWay;
        InterfaceC519930KKm bizData2;
        if ((i2 & 2) != 0) {
            str = null;
        }
        if ((i2 & 4) != 0) {
            l = null;
        }
        if ((i2 & 8) != 0) {
            l2 = null;
        }
        xPoiCreationPublishMethod.getClass();
        Pair[] pairArr = new Pair[4];
        pairArr[0] = TuplesKt.to(Scene.SCENE_SERVICE, 2);
        InterfaceC519960KKp interfaceC519960KKp = xPoiCreationPublishMethod.d;
        String str2 = "";
        if (interfaceC519960KKp == null || (bizData2 = interfaceC519960KKp.getBizData()) == null || (enterFrom = bizData2.getEnterFrom()) == null) {
            enterFrom = "";
        }
        pairArr[1] = TuplesKt.to("enter_from", enterFrom);
        InterfaceC519960KKp interfaceC519960KKp2 = xPoiCreationPublishMethod.d;
        if (interfaceC519960KKp2 != null && (bizData = interfaceC519960KKp2.getBizData()) != null && (shootWay = bizData.getShootWay()) != null) {
            str2 = shootWay;
        }
        pairArr[2] = TuplesKt.to("shoot_way", str2);
        pairArr[3] = TuplesKt.to("image_count", Integer.valueOf(i));
        Map params = MapsKt__MapsKt.mutableMapOf(pairArr);
        if (str != null) {
            params.put("url", str);
        }
        if (l != null) {
            params.put("duration", Long.valueOf(l.longValue()));
        }
        if (l2 != null) {
            params.put("total_duration", Long.valueOf(l2.longValue()));
        }
        Intrinsics.checkNotNullParameter(params, "params");
        C1002310c54.LIZLLL("poi_creation_image_monitor", new JSONObject(params));
    }

    public static void LIZLLL(XPoiCreationPublishMethod xPoiCreationPublishMethod, CompletionBlock completionBlock, int i, String str, Integer num, String str2, int i2) {
        boolean z;
        if ((i2 & 8) != 0) {
            num = null;
        }
        if ((i2 & 16) != 0) {
            str2 = null;
        }
        if ((i2 & 32) != 0) {
            z = true;
        } else {
            z = false;
        }
        xPoiCreationPublishMethod.getClass();
        XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((KClass<XBaseModel>) Reflection.getOrCreateKotlinClass(InterfaceC519920KKl.class));
        InterfaceC519920KKl interfaceC519920KKl = (InterfaceC519920KKl) xBaseModelCreateXModel;
        interfaceC519920KKl.setErrorCode(Integer.valueOf(i));
        interfaceC519920KKl.setErrorMsg(str);
        CompletionBlock.DefaultImpls.onFailure$default(completionBlock, 1, null, (XBaseResultModel) xBaseModelCreateXModel, 2, null);
        if (z) {
            xPoiCreationPublishMethod.LIZJ(i, num, str2);
        }
    }
}
