package com.ss.android.ugc.aweme.poi.anchor.poi.publish;

import X.C16YH;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.services.composer.flow.result.LocalLifePoinInfoResult;
import com.ss.android.ugc.aweme.services.publish.AnchorTransData;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import org.json.JSONObject;

@DebugMetadata(c = "com.ss.android.ugc.aweme.poi.anchor.poi.publish.PoiPublishExtension$initPreAudit$2$1", f = "PoiPublishExtension.kt", i = {}, l = {992}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes38.dex */
public final class PoiPublishExtension$initPreAudit$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ LocalLifePoinInfoResult $composerPassData;
    public final /* synthetic */ String $this_apply;
    public int label;
    public final /* synthetic */ PoiPublishExtension this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PoiPublishExtension$initPreAudit$2$1(String str, PoiPublishExtension poiPublishExtension, LocalLifePoinInfoResult localLifePoinInfoResult, Continuation<? super PoiPublishExtension$initPreAudit$2$1> continuation) {
        super(2, continuation);
        this.$this_apply = str;
        this.this$0 = poiPublishExtension;
        this.$composerPassData = localLifePoinInfoResult;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PoiPublishExtension$initPreAudit$2$1(this.$this_apply, this.this$0, this.$composerPassData, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2;
        int iOptInt;
        UrlModel urlModel;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString3;
        Object objWithContext = obj;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(objWithContext);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(objWithContext);
            CoroutineDispatcher coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO();
            PoiPublishExtension$initPreAudit$2$1$productMap$1 poiPublishExtension$initPreAudit$2$1$productMap$1 = new PoiPublishExtension$initPreAudit$2$1$productMap$1(this.$this_apply, null);
            this.label = 1;
            objWithContext = BuildersKt.withContext(coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO, poiPublishExtension$initPreAudit$2$1$productMap$1, this);
            if (objWithContext == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        JSONObject jSONObject = (JSONObject) objWithContext;
        if (jSONObject != null) {
            PoiPublishExtension poiPublishExtension = this.this$0;
            LocalLifePoinInfoResult localLifePoinInfoResult = this.$composerPassData;
            poiPublishExtension.E = true;
            poiPublishExtension.w.getClass();
            int iOptInt2 = jSONObject.optInt("type");
            String str = "";
            String strOptString = jSONObject.optString("anchor_title", "");
            String strOptString2 = jSONObject.optString("anchor_icon", "");
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(MiPushMessage.KEY_CONTENT);
            if (jSONObjectOptJSONObject == null || (strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectOptJSONObject)) == null) {
                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = "";
            }
            String strOptString3 = jSONObject.optString("anchor_id", "");
            JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("spu_info");
            if (jSONObjectOptJSONObject2 == null || (strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectOptJSONObject2)) == null) {
                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2 = "";
            }
            if (jSONObject.optInt("source_type", 0) == 0) {
                iOptInt = 1;
            } else {
                iOptInt = jSONObject.optInt("source_type", 0);
            }
            String strOptString4 = jSONObject.optString("anchor_publish_param", "");
            String strOptString5 = jSONObject.optString("life_publish_finish_params", "");
            JSONObject jSONObjectOptJSONObject3 = jSONObject.optJSONObject("life_add_anchor_mob_params");
            if (jSONObjectOptJSONObject3 != null && (strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectOptJSONObject3)) != null) {
                str = strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString3;
            }
            Intrinsics.checkNotNull(strOptString5);
            Map<String, String> mapLJIIIIZZ = POISearchLynxPlatform.LJIIIIZZ(strOptString5);
            mapLJIIIIZZ.put("anchor_add_method", "add_poi");
            if (!TextUtils.isEmpty(strOptString2)) {
                urlModel = new UrlModel();
                urlModel.setUrlList(new ArrayList());
                List<String> urlList = urlModel.getUrlList();
                if (urlList != null) {
                    urlList.add(strOptString2);
                }
            } else {
                urlModel = null;
            }
            HashMap<String, Object> map = new HashMap<>();
            map.put("spu_info", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2);
            map.put("life_add_anchor_mob_params", str);
            Integer numValueOf = Integer.valueOf(iOptInt);
            Intrinsics.checkNotNull(strOptString4);
            AnchorTransData anchorTransData = new AnchorTransData("unknown", iOptInt2, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, strOptString, "", numValueOf, strOptString3, urlModel, POISearchLynxPlatform.LJIIIIZZ(strOptString4));
            anchorTransData.setLynxCacheMap(map);
            anchorTransData.setFinishEventParams(mapLJIIIIZZ);
            anchorTransData.setAddFromPoiExtension(true);
            EventBusWrapper.post(new C16YH(anchorTransData));
            poiPublishExtension.LJIIIZ(localLifePoinInfoResult);
        }
        return Unit.INSTANCE;
    }
}
