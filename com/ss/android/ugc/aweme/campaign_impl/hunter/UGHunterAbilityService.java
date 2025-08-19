package com.ss.android.ugc.aweme.campaign_impl.hunter;

import android.app.Activity;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import com.bytedance.android.anniex.ui.IAnnieXLifeCycle;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.IBulletLifeCycle;
import com.bytedance.ies.bullet.core.IBulletPerfClient;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.hunter.ability.IHunterAbility;
import com.bytedance.ies.hunter.ability.IHunterAbilityService;
import com.bytedance.ies.hunter.base.HunterContext;
import com.bytedance.ies.hunter.base.IHunterUri;
import com.bytedance.ies.hunter.model.HunterBindParams;
import com.bytedance.ies.hunter.model.HunterCreateViewParams;
import com.bytedance.ies.hunter.model.HunterLoadParams;
import com.bytedance.ies.hunter.model.HunterProcessParams;
import com.bytedance.ies.lynx.lynx_adapter.wrapper.LynxInitDataWrapper;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.PlatformType;
import com.bytedance.sdk.xbridge.cn.protocol.entity.BaseBridgeCall;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.IDLJSONUtils;
import com.bytedance.sdk.xbridge.cn.service.JSEventDelegate;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes12.dex */
public final class UGHunterAbilityService implements IHunterAbilityService {
    public static volatile UGHunterAbilityService LIZ;

    public static UGHunterAbilityService LIZIZ() {
        if (LIZ == null) {
            synchronized (UGHunterAbilityService.class) {
                if (LIZ == null) {
                    LIZ = new UGHunterAbilityService();
                }
            }
        }
        return LIZ;
    }

    @Override // com.bytedance.ies.hunter.ability.IHunterAbilityService
    public final List<IHunterAbility> LIZ() {
        return CollectionsKt__CollectionsJVMKt.listOf(new IHunterAbility() { // from class: X.1Fp3
            @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
            public final IAnnieXLifeCycle getAnnieXLifecycle() {
                return null;
            }

            @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
            public final void onLoadFail(Throwable th) {
            }

            @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
            public final void onDestroy() {
                IHunterAbility.DefaultImpls.onDestroy(this);
            }

            @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
            public final void onJSRuntimeReady() {
                IHunterAbility.DefaultImpls.onJSRuntimeReady(this);
            }

            @Override // com.bytedance.ies.hunter.ability.IHunterAbility
            public final String getAbilityId() {
                return IHunterAbility.DefaultImpls.getAbilityId(this);
            }

            @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
            public final IBulletLifeCycle getBulletLifecycle() {
                return IHunterAbility.DefaultImpls.getBulletLifecycle(this);
            }

            @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
            public final IBulletPerfClient getBulletPerfClient() {
                return IHunterAbility.DefaultImpls.getBulletPerfClient(this);
            }

            @Override // com.bytedance.ies.hunter.ability.IHunterAbility
            public final List<View> getChildViews() {
                return IHunterAbility.DefaultImpls.getChildViews(this);
            }

            @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
            public final void onHunterBindEnd(HunterBindParams hunterBindParams) {
                IHunterAbility.DefaultImpls.onHunterBindEnd(this, hunterBindParams);
            }

            @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
            public final void onHunterBindStart(HunterBindParams hunterBindParams) {
                IHunterAbility.DefaultImpls.onHunterBindStart(this, hunterBindParams);
            }

            @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
            public final void onHunterCreateViewEnd(HunterCreateViewParams hunterCreateViewParams) {
                IHunterAbility.DefaultImpls.onHunterCreateViewEnd(this, hunterCreateViewParams);
            }

            @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
            public final void onHunterCreateViewStart(HunterCreateViewParams hunterCreateViewParams) {
                IHunterAbility.DefaultImpls.onHunterCreateViewStart(this, hunterCreateViewParams);
            }

            @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
            public final void onHunterLoadEnd(HunterLoadParams hunterLoadParams) {
                IHunterAbility.DefaultImpls.onHunterLoadEnd(this, hunterLoadParams);
            }

            @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
            public final void onHunterLoadStart(HunterLoadParams hunterLoadParams) {
                IHunterAbility.DefaultImpls.onHunterLoadStart(this, hunterLoadParams);
            }

            @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
            @Deprecated(message = "废弃，不建议使用")
            public final void onHunterProcessContextProviderFactory(ContextProviderFactory contextProviderFactory) {
                IHunterAbility.DefaultImpls.onHunterProcessContextProviderFactory(this, contextProviderFactory);
            }

            @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
            public final void onHunterProcessEnd(HunterProcessParams hunterProcessParams) {
                IHunterAbility.DefaultImpls.onHunterProcessEnd(this, hunterProcessParams);
            }

            @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
            public final void onHunterProcessStart(HunterProcessParams hunterProcessParams) {
                IHunterAbility.DefaultImpls.onHunterProcessStart(this, hunterProcessParams);
            }

            @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
            public final void onHunterProcessTemplateData(LynxInitDataWrapper lynxInitDataWrapper) {
                IHunterAbility.DefaultImpls.onHunterProcessTemplateData(this, lynxInitDataWrapper);
            }

            @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
            public final void onHunterProcessUri(IHunterUri iHunterUri) {
                IHunterAbility.DefaultImpls.onHunterProcessUri(this, iHunterUri);
            }

            @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
            public final void onLoadSuccess(String str) {
                IHunterAbility.DefaultImpls.onLoadSuccess(this, str);
            }

            @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
            @Deprecated(message = "废弃，不建议使用")
            public final void LLIZ(Bundle bundle) {
                Intrinsics.checkNotNullParameter(bundle, "bundle");
            }

            @Override // com.bytedance.ies.hunter.ability.IHunterAbility
            public final boolean matchRules(HunterContext hunterContext) {
                Uri uri;
                String queryParameter;
                if (hunterContext == null || (uri = hunterContext.LIZIZ) == null || (queryParameter = uri.getQueryParameter("is_aug_page")) == null || !Intrinsics.areEqual(queryParameter, ProfileManager.VERSION)) {
                    return false;
                }
                return true;
            }

            @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
            public final void onHunterBind(HunterContext hunterContext) {
                IHunterAbility.DefaultImpls.onHunterBind(this, hunterContext);
                if (hunterContext == null) {
                    return;
                }
                try {
                    LIZ(hunterContext);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.cam2.hu.aug", "ohubi", "java/lang/Exception", ProfileManager.VERSION);
                }
            }

            @Override // com.bytedance.ies.hunter.ability.IHunterAbility
            public final void processRawSchema(IHunterUri rawUri) {
                String strLIZJ;
                Intrinsics.checkNotNullParameter(rawUri, "rawUri");
                String strLIZJ2 = rawUri.LIZJ("is_aug_page");
                if (strLIZJ2 != null && Intrinsics.areEqual(strLIZJ2, ProfileManager.VERSION) && ((strLIZJ = rawUri.LIZJ("template_bundle_strategy")) == null || strLIZJ.length() == 0)) {
                    rawUri.LJ("template_bundle_strategy", "async_thread_decode");
                }
                IHunterAbility.DefaultImpls.processRawSchema(this, rawUri);
            }

            public final void LIZ(final HunterContext hunterContext) throws JSONException {
                JSONArray jSONArray;
                JSONObject jSONObject;
                JSONObject jSONObjectOptJSONObject;
                String queryParameter = hunterContext.LIZIZ.getQueryParameter("hunter_client_data_processors");
                if (queryParameter != null && queryParameter.length() > 0 && 1 != 0 && (jSONArray = JSONObjectProtectorUtils.getJSONArray(JSONObjectProtectorUtils.getJSONObject(new JSONObject(queryParameter), "client_data_processors"), "task_list")) != null) {
                    int length = jSONArray.length();
                    for (int i = 0; i < length; i++) {
                        Object obj = jSONArray.get(i);
                        if ((obj instanceof JSONObject) && (jSONObject = (JSONObject) obj) != null && Intrinsics.areEqual(jSONObject.opt("jsb_name"), "x.checkAppsInfo") && (jSONObjectOptJSONObject = jSONObject.optJSONObject("jsb_params")) != null) {
                            JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("pkg_list");
                            final ArrayList arrayList = new ArrayList();
                            int length2 = jSONArrayOptJSONArray.length();
                            for (int i2 = 0; i2 < length2; i2++) {
                                if (jSONArrayOptJSONArray.get(i2) instanceof String) {
                                    Object obj2 = jSONArrayOptJSONArray.get(i2);
                                    Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.String");
                                    arrayList.add(obj2);
                                }
                            }
                            if (!arrayList.isEmpty()) {
                                new C1149650fui();
                                C1149650fui.LIZ(new IBDXBridgeContext() { // from class: X.0KVv
                                    public final PlatformType LIZ = PlatformType.LYNX;
                                    public final C518920KGp LIZIZ = new C518920KGp();
                                    public final String LIZJ = "bridgeCall.id";
                                    public final C522900KVx LIZLLL = new C522900KVx();

                                    @Override // com.bytedance.sdk.xbridge.cn.registry.core.IBDXContainerContext
                                    public final String getContainerID() {
                                        return "containerContext.containerID";
                                    }

                                    @Override // com.bytedance.sdk.xbridge.cn.registry.core.IBDXContainerContext
                                    public final View getEngineView() {
                                        return null;
                                    }

                                    @Override // com.bytedance.sdk.xbridge.cn.registry.core.IBDXContainerContext
                                    public final String getNamespace() {
                                        return "containerContext.namespace";
                                    }

                                    @Override // com.bytedance.sdk.xbridge.cn.registry.core.IBDXContainerContext
                                    public final <T> T getService(Class<T> clazz) {
                                        Intrinsics.checkNotNullParameter(clazz, "clazz");
                                        return null;
                                    }

                                    @Override // com.bytedance.sdk.xbridge.cn.registry.core.IBDXContainerContext
                                    public final void sendEvent(String eventName, Map<String, ? extends Object> map) {
                                        Intrinsics.checkNotNullParameter(eventName, "eventName");
                                    }

                                    @Override // com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext
                                    public final BaseBridgeCall<?> getBridgeCall() {
                                        return this.LIZLLL;
                                    }

                                    @Override // com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext
                                    public final String getCallId() {
                                        return this.LIZJ;
                                    }

                                    @Override // com.bytedance.sdk.xbridge.cn.registry.core.IBDXContainerContext
                                    public final JSEventDelegate getJsEventDelegate() {
                                        return this.LIZIZ;
                                    }

                                    @Override // com.bytedance.sdk.xbridge.cn.registry.core.IBDXContainerContext
                                    public final PlatformType getPlatformType() {
                                        return this.LIZ;
                                    }

                                    @Override // com.bytedance.sdk.xbridge.cn.registry.core.IBDXContainerContext
                                    public final Activity getOwnerActivity() {
                                        return ActivityStack.getTopActivity();
                                    }
                                }, new InterfaceC520801tj() { // from class: X.01bE
                                    @Override // X.InterfaceC520801tj
                                    public final List<String> getPkg_list() {
                                        return arrayList;
                                    }

                                    @Override // com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel
                                    public final Map<String, Object> convert() {
                                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                                        linkedHashMap.put("pkg_list", arrayList);
                                        return linkedHashMap;
                                    }

                                    @Override // com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel
                                    public final JSONObject toJSON() throws JSONException {
                                        JSONObject jSONObject2 = new JSONObject();
                                        jSONObject2.put("pkg_list", IDLJSONUtils.toJSONArray(arrayList));
                                        return jSONObject2;
                                    }
                                }, new CompletionBlock<InterfaceC1149680ful>() { // from class: X.19Cr
                                    @Override // com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock
                                    public final /* bridge */ /* synthetic */ void onRawSuccess(XBaseResultModel xBaseResultModel) {
                                    }

                                    @Override // com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock
                                    public final void onSuccess(XBaseResultModel result, String msg) throws JSONException {
                                        JSONObject jSONObject2;
                                        Intrinsics.checkNotNullParameter(result, "result");
                                        Intrinsics.checkNotNullParameter(msg, "msg");
                                        C2322621Fp3 c2322621Fp3 = this.LIZ;
                                        HunterContext hunterContext2 = hunterContext;
                                        JSONObject jSONObject3 = new JSONObject(result.convert());
                                        c2322621Fp3.getClass();
                                        C2322911FpW c2322911FpW = hunterContext2.LIZJ;
                                        if (c2322911FpW != null && (jSONObject2 = c2322911FpW.LIZ) != null) {
                                            if (jSONObject2.has("__augPageData")) {
                                                JSONObjectProtectorUtils.getJSONObject(jSONObject2, "__augPageData").put("x.checkAppsInfo", jSONObject3);
                                                return;
                                            }
                                            JSONObject jSONObject4 = new JSONObject();
                                            jSONObject4.put("x.checkAppsInfo", jSONObject3);
                                            jSONObject2.put("__augPageData", jSONObject4);
                                        }
                                    }

                                    @Override // com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock
                                    public final void onFailure(int i3, String msg, XBaseResultModel xBaseResultModel) {
                                        Intrinsics.checkNotNullParameter(msg, "msg");
                                    }
                                });
                            }
                        }
                    }
                }
            }
        });
    }
}
