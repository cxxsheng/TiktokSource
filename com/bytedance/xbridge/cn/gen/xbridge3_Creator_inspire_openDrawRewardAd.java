package com.bytedance.xbridge.cn.gen;

import X.AbstractC519820KKb;
import android.app.Activity;
import com.GlobalProxyLancet;
import com.bytedance.android.ad.rewarded.settings.BDARSettingsManager;
import com.bytedance.android.ad.rewarded.settings.BDARSettingsModel;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import com.google.gson.Gson;
import com.google.gson.JsonSyntaxException;
import com.google.gson.reflect.TypeToken;
import com.ss.android.excitingvideo.ExcitingVideoAd;
import com.ss.android.excitingvideo.model.ExcitingAdParamsModel;
import com.ss.android.excitingvideo.utils.GsonUtil;
import com.ss.android.excitingvideo.utils.GsonUtilKt;
import com.ss.android.excitingvideo.utils.RewardLogUtils;
import com.ss.android.excitingvideo.view.LoadingDialogStyle;
import java.lang.reflect.Type;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public class xbridge3_Creator_inspire_openDrawRewardAd {
    public static IDLXBridgeMethod create() {
        return new AbstractC519820KKb() { // from class: X.18r6
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, final CompletionBlock callback) {
                JSONObject jSONObjectOptJSONObject;
                JSONObject jSONObjectOptJSONObject2;
                int style;
                int iLIZIZ;
                LoadingDialogStyle loadingDialogStyle;
                C21455518r8 c21455518r8LIZJ;
                C21455518r8 c21455518r8LIZJ2;
                JSONObject jSONObjectLIZJ;
                InterfaceC519840KKd params = (InterfaceC519840KKd) xBaseParamModel;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                final Activity ownerActivity = bridgeContext.getOwnerActivity();
                if (ownerActivity == null) {
                    CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "context is null", null, 4, null);
                    return;
                }
                final int iIntValue = params.getRit().intValue();
                if (iIntValue <= 0) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("invalid rit: ");
                    sb.append(iIntValue);
                    CompletionBlock.DefaultImpls.onFailure$default(callback, 0, StringBuilderCache.release(sb), null, 4, null);
                    return;
                }
                final String adFrom = String.valueOf(iIntValue);
                final String creatorId = params.getCreatorId();
                Intrinsics.checkNotNullParameter(adFrom, "adFrom");
                Intrinsics.checkNotNullParameter(creatorId, "creatorId");
                if (C19527811Ll.LIZ.containsKey(C19527811Ll.LIZ(adFrom, creatorId))) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("position ");
                    sb2.append(C19527811Ll.LIZ(adFrom, creatorId));
                    sb2.append(" is on going.");
                    CompletionBlock.DefaultImpls.onFailure$default(callback, 0, StringBuilderCache.release(sb2), null, 4, null);
                    return;
                }
                Map<String, Object> extra = params.getExtra();
                if (extra != null && (jSONObjectLIZJ = GsonUtilKt.LIZJ(extra)) != null) {
                    jSONObjectOptJSONObject = jSONObjectLIZJ.optJSONObject("business_extra");
                    jSONObjectOptJSONObject2 = jSONObjectLIZJ.optJSONObject("custom_event_extra");
                } else {
                    jSONObjectOptJSONObject = null;
                    jSONObjectOptJSONObject2 = null;
                }
                BDARSettingsManager bDARSettingsManager = BDARSettingsManager.INSTANCE;
                BDARSettingsModel bDARSettingsModel = bDARSettingsManager.get();
                if (bDARSettingsModel != null && (c21455518r8LIZJ2 = bDARSettingsModel.LIZJ()) != null) {
                    style = c21455518r8LIZJ2.LIZJ();
                } else {
                    style = LoadingDialogStyle.NO_LOADING.getStyle();
                }
                ExcitingAdParamsModel.Builder builder = new ExcitingAdParamsModel.Builder();
                builder.setEnableRewardOneMore(true);
                builder.setRitIdentity(iIntValue);
                builder.setAdFrom(adFrom);
                builder.setCreatorId(creatorId);
                builder.setBusinessExtraData(jSONObjectOptJSONObject);
                builder.setCustomerEventExtra(jSONObjectOptJSONObject2);
                BDARSettingsModel bDARSettingsModel2 = bDARSettingsManager.get();
                if (bDARSettingsModel2 != null && (c21455518r8LIZJ = bDARSettingsModel2.LIZJ()) != null) {
                    iLIZIZ = c21455518r8LIZJ.LIZIZ();
                } else {
                    iLIZIZ = 4;
                }
                builder.setRequestDataCount(iLIZIZ);
                builder.setCreatorScene("3");
                builder.setShowRequestLoading(true);
                LoadingDialogStyle.Companion.getClass();
                LoadingDialogStyle[] loadingDialogStyleArrValues = LoadingDialogStyle.values();
                int length = loadingDialogStyleArrValues.length;
                int i = 0;
                while (true) {
                    if (i < length) {
                        loadingDialogStyle = loadingDialogStyleArrValues[i];
                        if (loadingDialogStyle.getStyle() == style) {
                            break;
                        } else {
                            i++;
                        }
                    } else {
                        loadingDialogStyle = LoadingDialogStyle.NO_LOADING;
                        break;
                    }
                }
                builder.setRequestLoadingDialogStyle(loadingDialogStyle);
                final ExcitingAdParamsModel excitingAdParamsModelBuild = builder.build();
                C19527811Ll.LIZ.put(C19527811Ll.LIZ(adFrom, creatorId), Boolean.TRUE);
                ExcitingVideoAd.loadDrawRewardAd(excitingAdParamsModelBuild, new InterfaceC21452518qe() { // from class: X.12Xf
                    /* JADX WARN: Type inference failed for: r2v1, types: [X.0CVg] */
                    @Override // X.InterfaceC21452518qe
                    public final void onSuccess() {
                        String adFrom2 = adFrom;
                        String creatorId2 = creatorId;
                        Intrinsics.checkNotNullParameter(adFrom2, "adFrom");
                        Intrinsics.checkNotNullParameter(creatorId2, "creatorId");
                        C19527811Ll.LIZ.remove(C19527811Ll.LIZ(adFrom2, creatorId2));
                        ExcitingAdParamsModel paramsModel = excitingAdParamsModelBuild;
                        Intrinsics.checkNotNullExpressionValue(paramsModel, "paramsModel");
                        C19813312Xg c19813312Xg = new C19813312Xg(paramsModel, new Object(iIntValue, creatorId) { // from class: X.0CVg
                            public final int LIZ;
                            public final String LIZIZ;

                            public final boolean equals(Object obj) {
                                if (this == obj) {
                                    return true;
                                }
                                if (!(obj instanceof C318890CVg)) {
                                    return false;
                                }
                                C318890CVg c318890CVg = (C318890CVg) obj;
                                return this.LIZ == c318890CVg.LIZ && Intrinsics.areEqual(this.LIZIZ, c318890CVg.LIZIZ);
                            }

                            public final int hashCode() {
                                int i2 = this.LIZ * 31;
                                String str = this.LIZIZ;
                                return i2 + (str == null ? 0 : str.hashCode());
                            }

                            public final String toString() {
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append("DrawBizInfo(rit=");
                                sb3.append(this.LIZ);
                                sb3.append(", creatorId=");
                                sb3.append(this.LIZIZ);
                                sb3.append(')');
                                return StringBuilderCache.release(sb3);
                            }

                            {
                                this.LIZ = i;
                                this.LIZIZ = str;
                            }
                        }, ownerActivity);
                        final CompletionBlock<InterfaceC519810KKa> completionBlock = callback;
                        ExcitingVideoAd.showDrawRewardAd(c19813312Xg, new InterfaceC19874012id() { // from class: X.12Xc
                            @Override // X.InterfaceC19874012id
                            public final void LIZ(C19813012Xd params2) {
                                Object objFromJson;
                                Intrinsics.checkNotNullParameter(params2, "params");
                                CompletionBlock<InterfaceC519810KKa> completionBlock2 = completionBlock;
                                XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((Class<XBaseModel>) InterfaceC519810KKa.class);
                                InterfaceC519810KKa interfaceC519810KKa = (InterfaceC519810KKa) xBaseModelCreateXModel;
                                interfaceC519810KKa.setStatus(params2.LIZ);
                                JSONObject jSONObject = params2.LIZIZ;
                                if (jSONObject != null) {
                                    Gson gson = GsonUtil.INSTANCE.getGson();
                                    String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                                    Type type = new TypeToken<Map<String, ? extends Object>>() { // from class: X.01TA
                                    }.getType();
                                    Intrinsics.checkNotNullExpressionValue(type, "object : TypeToken<Map<String, Any>?>(){}.type");
                                    Intrinsics.checkNotNullParameter(gson, "<this>");
                                    try {
                                        objFromJson = GsonProtectorUtils.fromJson(gson, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, type);
                                    } catch (JsonSyntaxException e) {
                                        CatcherTrace.reportThrowable(e, "c.s.a.exc.ut.gso5", "fromJsonGenericOrNull", "com/google/gson/JsonSyntaxException", ProfileManager.VERSION);
                                        RewardLogUtils.error("GsonUtil fromJsonOrNull error: typeOfT = &=" + type, e);
                                        objFromJson = null;
                                    }
                                    interfaceC519810KKa.setDoneRewardInfo((Map) objFromJson);
                                }
                                CompletionBlock.DefaultImpls.onSuccess$default(completionBlock2, (XBaseResultModel) xBaseModelCreateXModel, null, 2, null);
                            }

                            @Override // X.InterfaceC19874012id
                            public final void onError(int i2, String str, JSONObject jSONObject) {
                                CompletionBlock<InterfaceC519810KKa> completionBlock2 = completionBlock;
                                XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((Class<XBaseModel>) InterfaceC519810KKa.class);
                                ((InterfaceC519810KKa) xBaseModelCreateXModel).setStatus(GeckoXAdapter.INVALID_BUCKET_ID);
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append("show draw reward ad error: code = ");
                                sb3.append(i2);
                                sb3.append(", msg = ");
                                sb3.append(str);
                                sb3.append(", extra = ");
                                sb3.append(jSONObject);
                                completionBlock2.onSuccess((XBaseResultModel) xBaseModelCreateXModel, StringBuilderCache.release(sb3));
                            }
                        });
                    }

                    @Override // X.InterfaceC21452518qe
                    public final void onError(int i2, String str) {
                        String adFrom2 = adFrom;
                        String creatorId2 = creatorId;
                        Intrinsics.checkNotNullParameter(adFrom2, "adFrom");
                        Intrinsics.checkNotNullParameter(creatorId2, "creatorId");
                        C19527811Ll.LIZ.remove(C19527811Ll.LIZ(adFrom2, creatorId2));
                        CompletionBlock<InterfaceC519810KKa> completionBlock = callback;
                        XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((Class<XBaseModel>) InterfaceC519810KKa.class);
                        ((InterfaceC519810KKa) xBaseModelCreateXModel).setStatus(GeckoXAdapter.INVALID_BUCKET_ID);
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("load draw reward ad error: code = ");
                        sb3.append(i2);
                        sb3.append(", msg = ");
                        sb3.append(str);
                        completionBlock.onSuccess((XBaseResultModel) xBaseModelCreateXModel, StringBuilderCache.release(sb3));
                    }
                });
            }
        };
    }
}
