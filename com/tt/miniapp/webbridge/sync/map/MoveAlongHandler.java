package com.tt.miniapp.webbridge.sync.map;

import X.AbstractC1803600wvT;
import X.C1803590wvS;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.bdp.service.plug.map.listener.BdpMapCallback;
import com.bytedance.bdp.service.plug.map.model.BdpLatLng;
import com.bytedance.bdp.service.plug.map.model.BdpMarkerAction;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapp.component.nativeview.BaseAppComponent;
import com.tt.miniapp.component.nativeview.NativeComponentService;
import com.tt.miniapp.component.nativeview.map.Map;
import com.tt.miniapp.component.nativeview.map.MapUtil;
import com.tt.miniapphost.AppbrandHostConstants;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public final class MoveAlongHandler extends AbstractC1803600wvT {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MoveAlongHandler(IApiRuntime sandboxAppApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(sandboxAppApiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(sandboxAppApiRuntime, "sandboxAppApiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
    }

    @Override // X.AbstractC1803600wvT
    public void handleApi(final C1803590wvS paramParser, ApiInvokeInfo apiInvokeInfo) {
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
            Double d = paramParser.LJI;
            Intrinsics.checkNotNullExpressionValue(d, "paramParser.animationCallbackId");
            final double dDoubleValue = d.doubleValue();
            ArrayList arrayList = new ArrayList();
            int length = paramParser.LIZLLL.length();
            for (int i = 0; i < length; i++) {
                JSONObject jSONObject = JSONArrayProtectorUtils.getJSONObject(paramParser.LIZLLL, i);
                double dOptDouble = jSONObject.optDouble("latitude");
                double d2 = JSONObjectProtectorUtils.getDouble(jSONObject, "longitude");
                if (MapUtil.isValidLatLng(dOptDouble, d2)) {
                    arrayList.add(new BdpLatLng(dOptDouble, d2));
                }
            }
            if (arrayList.isEmpty()) {
                callbackParamsInvalid(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH);
            }
            BdpMarkerAction bdpMarkerAction = new BdpMarkerAction();
            bdpMarkerAction.id(String.valueOf(paramParser.LIZJ));
            bdpMarkerAction.path(arrayList);
            Boolean bool = paramParser.LJ;
            if (bool == null) {
                bool = Boolean.FALSE;
            }
            Intrinsics.checkNotNullExpressionValue(bool, "paramParser.autoRotate ?: false");
            bdpMarkerAction.autoRotate(bool.booleanValue());
            bdpMarkerAction.moveWithRotate(true);
            Integer num2 = paramParser.LJFF;
            Intrinsics.checkNotNullExpressionValue(num2, "paramParser.duration");
            bdpMarkerAction.duration(num2.intValue());
            if (!map.getMapContext().moveMarker(bdpMarkerAction, new BdpMapCallback() { // from class: com.tt.miniapp.webbridge.sync.map.MoveAlongHandler$handleApi$support$1

                public /* synthetic */ class WhenMappings {
                    public static final /* synthetic */ int[] $EnumSwitchMapping$0;

                    static {
                        int[] iArr = new int[BdpMapCallback.Fail.values().length];
                        try {
                            iArr[BdpMapCallback.Fail.MARKER_ID_INVALID.ordinal()] = 1;
                        } catch (NoSuchFieldError e) {
                            CatcherTrace.reportThrowable(e, "c.tt.m.web1.sy.map.MoveAlongHandler$handleApi$support$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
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
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("mapId", paramParser.LIZIZ);
                    jSONObject2.put("markerId", num);
                    jSONObject2.put("type", "moveAlong");
                    jSONObject2.put("animationCallbackId", dDoubleValue);
                    BaseAppComponent baseAppComponent = component;
                    String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2);
                    Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "args.toString()");
                    baseAppComponent.publishEventToJsc("markerAnimationEnd", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                }

                @Override // com.bytedance.bdp.service.plug.map.listener.BdpMapCallback
                public void onFail(BdpMapCallback.Fail scene) {
                    Intrinsics.checkNotNullParameter(scene, "scene");
                    if (WhenMappings.$EnumSwitchMapping$0[scene.ordinal()] == 1) {
                        MoveAlongHandler moveAlongHandler = this.this$0;
                        moveAlongHandler.callbackData(AbsApiHandler.Companion.buildParamInvalid(moveAlongHandler.getApiName(), "markerId"));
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
