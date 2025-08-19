package com.ss.android.ugc.aweme.poi.bridge.xbridge;

import X.C0K5R;
import X.C0KKQ;
import X.C0KKR;
import X.C0KKS;
import X.C0KKT;
import X.C1002310c54;
import X.C519890KKi;
import android.app.Activity;
import com.bytedance.scene.Scene;
import com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import com.ss.android.ugc.aweme.framework.services.dyext.AsyncService;
import com.ss.android.ugc.aweme.poi.bridge.helper.PoiImageDownloadHelper;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.common.CreationDslKt;
import com.ss.android.ugc.aweme.services.composer.feature.EnableMode;
import com.ss.android.ugc.aweme.views.DmtLoadingDialog;
import com.ss.ugc.aweme.EditorResource;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS235S0300000_12;
import kotlin.jvm.internal.ALambdaS90S0400000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import org.json.JSONObject;

/* loaded from: classes5.dex */
public final class XPoiCreationEditMethod extends C0KKR implements StatefulMethod {
    public DmtLoadingDialog d;
    public C0KKS e;
    public long f;

    @Override // com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod
    public final void release() {
    }

    public static EnableMode LIZ(Boolean bool) {
        if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
            return EnableMode.ENABLEMOEE_FORCE_OPEN;
        }
        return EnableMode.ENABLEMOEE_FORCE_CLOSE;
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.poi.bridge.xbridge.XPoiCreationEditMethod$handle$1", f = "XPoiCreationEditMethod.kt", i = {}, l = {82}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.poi.bridge.xbridge.XPoiCreationEditMethod$handle$1, reason: invalid class name */
    public final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ Activity $activity;
        public final /* synthetic */ IBDXBridgeContext $bridgeContext;
        public final /* synthetic */ CompletionBlock<C0K5R> $callback;
        public final /* synthetic */ C0KKS $params;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(C0KKS c0kks, IBDXBridgeContext iBDXBridgeContext, CompletionBlock<C0K5R> completionBlock, Activity activity, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$params = c0kks;
            this.$bridgeContext = iBDXBridgeContext;
            this.$callback = completionBlock;
            this.$activity = activity;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return XPoiCreationEditMethod.this.new AnonymousClass1(this.$params, this.$bridgeContext, this.$callback, this.$activity, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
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
                XPoiCreationEditMethod xPoiCreationEditMethod = XPoiCreationEditMethod.this;
                C0KKS c0kks = this.$params;
                IBDXBridgeContext iBDXBridgeContext = this.$bridgeContext;
                this.label = 1;
                obj = xPoiCreationEditMethod.LIZIZ(c0kks, iBDXBridgeContext, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            List list = (List) obj;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    if (Intrinsics.areEqual(((EditorResource) it.next()).isLocal(), Boxing.boxBoolean(false))) {
                        XPoiCreationEditMethod.LJ(XPoiCreationEditMethod.this, this.$callback, 103, "图片下载失败", 24);
                        return Unit.INSTANCE;
                    }
                }
            }
            XPoiCreationEditMethod xPoiCreationEditMethod2 = XPoiCreationEditMethod.this;
            Activity activity = this.$activity;
            C0KKS c0kks2 = this.$params;
            CompletionBlock<C0K5R> completionBlock = this.$callback;
            xPoiCreationEditMethod2.getClass();
            Creation creation = CreationDslKt.creation(new ALambdaS235S0300000_12(c0kks2, (C0KKS) list, (List<? extends EditorResource>) xPoiCreationEditMethod2, (XPoiCreationEditMethod) 49));
            AsyncService<IExternalService> asyncServiceAsyncSpi = IExternalService.Companion.asyncSpi(null);
            asyncServiceAsyncSpi.withDialog(activity);
            asyncServiceAsyncSpi.execute(new ALambdaS90S0400000_12(activity, (Activity) creation, (Creation) completionBlock, (CompletionBlock<C0K5R>) xPoiCreationEditMethod2, (XPoiCreationEditMethod) 11));
            return Unit.INSTANCE;
        }
    }

    public final void LIZLLL(int i, Integer num, String str) {
        String enterFrom;
        C0KKQ track;
        String shootWay;
        C0KKQ track2;
        Pair[] pairArr = new Pair[4];
        pairArr[0] = TuplesKt.to(Scene.SCENE_SERVICE, 1);
        pairArr[1] = TuplesKt.to("code", Integer.valueOf(i));
        C0KKS c0kks = this.e;
        String str2 = "";
        if (c0kks == null || (track2 = c0kks.getTrack()) == null || (enterFrom = track2.getEnterFrom()) == null) {
            enterFrom = "";
        }
        pairArr[2] = TuplesKt.to("enter_from", enterFrom);
        C0KKS c0kks2 = this.e;
        if (c0kks2 != null && (track = c0kks2.getTrack()) != null && (shootWay = track.getShootWay()) != null) {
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
        C0KKS params = (C0KKS) xBaseParamModel;
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.e = params;
        this.f = System.currentTimeMillis();
        List<C0KKT> instances = params.getInstances();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(instances, 10));
        for (C0KKT c0kkt : instances) {
            arrayList.add(new C519890KKi(c0kkt.getResource().getUrl(), c0kkt.getResource().isLocal(), c0kkt.getResource().getFileType().intValue()));
        }
        if (!PoiImageDownloadHelper.LIZ(arrayList)) {
            LIZLLL(100, 103, "图片资源错误");
            LJ(this, callback, 100, "参数错误", 24);
            return;
        }
        Activity ownerActivity = bridgeContext.getOwnerActivity();
        if (ownerActivity == null) {
            LJ(this, callback, 101, "activity is null", 56);
        } else {
            this.d = new DmtLoadingDialog(ownerActivity);
            BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.MainScope(), null, null, new AnonymousClass1(params, bridgeContext, callback, ownerActivity, null), 3, null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x012f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZIZ(X.C0KKS r23, com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext r24, kotlin.coroutines.Continuation<? super java.util.List<? extends com.ss.ugc.aweme.EditorResource>> r25) {
        /*
            Method dump skipped, instructions count: 318
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.poi.bridge.xbridge.XPoiCreationEditMethod.LIZIZ(X.0KKS, com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static void LJ(XPoiCreationEditMethod xPoiCreationEditMethod, CompletionBlock completionBlock, int i, String str, int i2) {
        boolean z;
        if ((i2 & 32) != 0) {
            z = true;
        } else {
            z = false;
        }
        xPoiCreationEditMethod.getClass();
        XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((KClass<XBaseModel>) Reflection.getOrCreateKotlinClass(C0K5R.class));
        C0K5R c0k5r = (C0K5R) xBaseModelCreateXModel;
        c0k5r.setErrorCode(Integer.valueOf(i));
        c0k5r.setErrorMsg(str);
        CompletionBlock.DefaultImpls.onFailure$default(completionBlock, 1, null, (XBaseResultModel) xBaseModelCreateXModel, 2, null);
        if (z) {
            xPoiCreationEditMethod.LIZLLL(i, null, null);
        }
    }

    public static void LIZJ(XPoiCreationEditMethod xPoiCreationEditMethod, int i, String str, Long l, Long l2, int i2) {
        String enterFrom;
        C0KKQ track;
        String shootWay;
        C0KKQ track2;
        if ((i2 & 2) != 0) {
            str = null;
        }
        if ((i2 & 4) != 0) {
            l = null;
        }
        if ((i2 & 8) != 0) {
            l2 = null;
        }
        xPoiCreationEditMethod.getClass();
        Pair[] pairArr = new Pair[4];
        pairArr[0] = TuplesKt.to(Scene.SCENE_SERVICE, 1);
        C0KKS c0kks = xPoiCreationEditMethod.e;
        String str2 = "";
        if (c0kks == null || (track2 = c0kks.getTrack()) == null || (enterFrom = track2.getEnterFrom()) == null) {
            enterFrom = "";
        }
        pairArr[1] = TuplesKt.to("enter_from", enterFrom);
        C0KKS c0kks2 = xPoiCreationEditMethod.e;
        if (c0kks2 != null && (track = c0kks2.getTrack()) != null && (shootWay = track.getShootWay()) != null) {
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
}
