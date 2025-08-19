package com.tt.miniapp.webbridge.sync.map;

import X.AbstractC1803610wvU;
import X.C1803580wvR;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.bdp.service.plug.map.listener.BdpMapCallback;
import com.bytedance.bdp.service.plug.map.model.BdpLatLng;
import com.bytedance.bdp.service.plug.map.model.BdpMarkerAction;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapp.component.nativeview.BaseAppComponent;
import com.tt.miniapp.component.nativeview.NativeComponentService;
import com.tt.miniapp.component.nativeview.map.Map;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public final class TranslateMarkerHandler extends AbstractC1803610wvU {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TranslateMarkerHandler(IApiRuntime sandboxAppApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(sandboxAppApiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(sandboxAppApiRuntime, "sandboxAppApiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
    }

    @Override // X.AbstractC1803610wvU
    public void handleApi(final C1803580wvR paramParser, ApiInvokeInfo apiInvokeInfo) {
        final BaseAppComponent component;
        Map map;
        Intrinsics.checkNotNullParameter(paramParser, "paramParser");
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        NativeComponentService nativeComponentService = (NativeComponentService) getContext().getService(NativeComponentService.class);
        if (nativeComponentService.isComponentExperiment(NativeComponentService.NativeComponent.MAP)) {
            String str = paramParser.LIZIZ;
            Intrinsics.checkNotNullExpressionValue(str, "paramParser.mapId");
            component = nativeComponentService.getComponentV1(str);
        } else {
            String str2 = paramParser.LIZIZ;
            Intrinsics.checkNotNullExpressionValue(str2, "paramParser.mapId");
            Integer numMapToViewId = nativeComponentService.mapToViewId(str2);
            if (numMapToViewId == null) {
                callbackInternalError("mapId invalid");
                return;
            }
            component = nativeComponentService.getComponent(numMapToViewId.intValue());
        }
        View view = null;
        if (component != null) {
            view = component.getView();
        }
        if ((view instanceof Map) && (map = (Map) view) != null) {
            final Integer num = paramParser.LIZJ;
            BdpLatLng bdpLatLng = new BdpLatLng(JSONObjectProtectorUtils.getDouble(paramParser.LIZLLL, "latitude"), JSONObjectProtectorUtils.getDouble(paramParser.LIZLLL, "longitude"));
            Double d = paramParser.LJIIIIZZ;
            Intrinsics.checkNotNullExpressionValue(d, "paramParser.animationCallbackId");
            final double dDoubleValue = d.doubleValue();
            BdpMarkerAction bdpMarkerAction = new BdpMarkerAction();
            bdpMarkerAction.id(String.valueOf(num));
            bdpMarkerAction.path(CollectionsKt__CollectionsJVMKt.listOf(bdpLatLng));
            Boolean bool = paramParser.LJ;
            if (bool == null) {
                bool = Boolean.FALSE;
            }
            Intrinsics.checkNotNullExpressionValue(bool, "paramParser.autoRotate ?: false");
            bdpMarkerAction.autoRotate(bool.booleanValue());
            Float fValueOf = paramParser.LJFF;
            if (fValueOf == null) {
                fValueOf = Float.valueOf(0.0f);
            }
            Intrinsics.checkNotNullExpressionValue(fValueOf, "paramParser.rotate ?: 0f");
            bdpMarkerAction.rotate(fValueOf.floatValue());
            Boolean bool2 = paramParser.LJI;
            if (bool2 == null) {
                bool2 = Boolean.FALSE;
            }
            Intrinsics.checkNotNullExpressionValue(bool2, "paramParser.moveWithRotate ?: false");
            bdpMarkerAction.moveWithRotate(bool2.booleanValue());
            Integer num2 = paramParser.LJII;
            Intrinsics.checkNotNullExpressionValue(num2, "paramParser.duration");
            bdpMarkerAction.duration(num2.intValue());
            if (!map.getMapContext().translateMarker(bdpMarkerAction, new BdpMapCallback() { // from class: com.tt.miniapp.webbridge.sync.map.TranslateMarkerHandler$handleApi$support$1

                public /* synthetic */ class WhenMappings {
                    public static final /* synthetic */ int[] $EnumSwitchMapping$0;

                    static {
                        int[] iArr = new int[BdpMapCallback.Fail.values().length];
                        try {
                            iArr[BdpMapCallback.Fail.MARKER_ID_INVALID.ordinal()] = 1;
                        } catch (NoSuchFieldError e) {
                            CatcherTrace.reportThrowable(e, "c.tt.m.web1.sy.map.TranslateMarkerHandler$handleApi$support$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
                        }
                        $EnumSwitchMapping$0 = iArr;
                    }
                }

                @Override // com.bytedance.bdp.service.plug.map.listener.BdpMapCallback
                public void onSuccess() {
                    this.this$0.callbackOk();
                }

                @Override // com.bytedance.bdp.service.plug.map.listener.BdpMapCallback
                public void animationEnd() throws JSONException {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("mapId", paramParser.LIZIZ);
                    jSONObject.put("markerId", num);
                    jSONObject.put("type", "translateMarker");
                    jSONObject.put("animationCallbackId", dDoubleValue);
                    BaseAppComponent baseAppComponent = component;
                    String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                    Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "args.toString()");
                    baseAppComponent.publishEventToJsc("markerAnimationEnd", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                }

                @Override // com.bytedance.bdp.service.plug.map.listener.BdpMapCallback
                public void onFail(BdpMapCallback.Fail scene) {
                    Intrinsics.checkNotNullParameter(scene, "scene");
                    if (WhenMappings.$EnumSwitchMapping$0[scene.ordinal()] == 1) {
                        this.this$0.callbackParamsInvalid("markerId");
                    }
                }
            })) {
                callbackFeatureNotSupport();
                return;
            }
            return;
        }
        callbackParamsInvalid("mapId");
    }
}
