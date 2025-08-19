package com.bytedance.xbridge.cn.gen;

import X.AbstractC1495090ots;
import android.content.Context;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.model.context.XContextProviderFactory;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.awemeservice.api.IAwemeService;
import com.ss.android.ugc.aweme.detail.arch.DetailFeedRouter;
import com.ss.android.ugc.aweme.detail.extensions.data.FixedFeedDataExtension;
import com.ss.android.ugc.aweme.detail.param.DetailFeedParam;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.xiaomi.mipush.sdk.Constants;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public class xbridge2_Creator_pda_openVideoDetail {
    public static IDLXBridgeMethod create() {
        return new AbstractC1495090ots() { // from class: X.0pOX
            @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
            public final <T> T provideContext(Class<T> clz) {
                C1546360qEZ c1546360qEZ;
                T t2;
                Intrinsics.checkNotNullParameter(clz, "clz");
                XContextProviderFactory contextProviderFactory = getContextProviderFactory();
                if (contextProviderFactory != null && (c1546360qEZ = (C1546360qEZ) contextProviderFactory.provideInstance(C1546360qEZ.class)) != null && (t2 = (T) c1546360qEZ.LIZ(clz)) != null) {
                    return t2;
                }
                XContextProviderFactory contextProviderFactory2 = getContextProviderFactory();
                if (contextProviderFactory2 == null) {
                    return null;
                }
                return (T) contextProviderFactory2.provideInstance(clz);
            }

            public final int LIZJ(InterfaceC1495100ott params) throws UnsupportedEncodingException {
                boolean z;
                boolean z2;
                boolean zAreEqual;
                int iIndexOf;
                Object obj;
                Object obj2;
                Context context = (Context) provideContext(Context.class);
                if (context == null) {
                    return -1;
                }
                Intrinsics.checkNotNullParameter(params, "params");
                String domain = params.getDomain();
                String containerID = params.getContainerID();
                Intrinsics.checkNotNullParameter(domain, "domain");
                Intrinsics.checkNotNullParameter(containerID, "containerID");
                Map mapLIZ = C0KO1.LIZ(containerID, domain);
                int i = 0;
                if (mapLIZ != null && !mapLIZ.isEmpty()) {
                    z = false;
                } else {
                    z = true;
                }
                List listListOf = null;
                if (!z) {
                    if (Intrinsics.areEqual("single_video", params.getType())) {
                        String currentAwemeId = params.getCurrentAwemeId();
                        if (mapLIZ.containsKey(currentAwemeId) && (obj2 = mapLIZ.get(currentAwemeId)) != null) {
                            listListOf = CollectionsKt__CollectionsJVMKt.listOf(obj2);
                        }
                    } else if (Intrinsics.areEqual("video_list", params.getType())) {
                        List<String> awemeIdList = params.getAwemeIdList();
                        ArrayList arrayList = new ArrayList();
                        if (awemeIdList != null) {
                            for (Object obj3 : awemeIdList) {
                                if (!mapLIZ.containsKey(obj3) || (obj = mapLIZ.get(obj3)) == null) {
                                    break;
                                }
                                arrayList.add(obj);
                            }
                            listListOf = arrayList;
                        } else {
                            listListOf = arrayList;
                        }
                    }
                }
                if (listListOf != null && !listListOf.isEmpty()) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                if (!z2) {
                    DetailFeedRouter detailFeedRouterBuildRoute = DetailFeedRouter.Companion.buildRoute(context);
                    DetailFeedParam detailFeedParam = new DetailFeedParam();
                    Map<String, Object> extraParam = params.getExtraParam();
                    if (extraParam != null) {
                        if (extraParam instanceof HashMap) {
                            detailFeedParam.extra = (HashMap) extraParam;
                        }
                        Object obj4 = extraParam.get("video_from");
                        if (obj4 != null) {
                            detailFeedParam.setFrom((String) obj4);
                        }
                        Object obj5 = extraParam.get("event_type");
                        if (obj5 != null) {
                            detailFeedParam.setEventType((String) obj5);
                        }
                        Object obj6 = extraParam.get("page_type");
                        if (obj6 != null) {
                            detailFeedParam.setPageType(((Integer) obj6).intValue());
                        }
                        zAreEqual = Intrinsics.areEqual(extraParam.get("is_long_video"), ProfileManager.VERSION);
                        if (zAreEqual) {
                            Object obj7 = extraParam.get("previous_page");
                            if (obj7 != null) {
                                Intrinsics.checkNotNull(obj7, "null cannot be cast to non-null type kotlin.String");
                                detailFeedParam.setPreviousPage((String) obj7);
                            }
                            Object obj8 = extraParam.get("enter_from");
                            if (obj8 != null && (obj8 instanceof String) && ((CharSequence) obj8).length() > 0) {
                                detailFeedParam.setEventType((String) obj8);
                            }
                        }
                    } else {
                        zAreEqual = false;
                    }
                    if (StringUtilsKt.isNonNullOrEmpty(params.getEnterFrom())) {
                        detailFeedParam.setEnterFrom(params.getEnterFrom());
                    }
                    Map<String, Object> extraLog = params.getExtraLog();
                    if (extraLog != null) {
                        detailFeedParam.logExtra = (HashMap) extraLog;
                    }
                    String serverInnerJumpParams = params.getServerInnerJumpParams();
                    if (serverInnerJumpParams != null) {
                        detailFeedParam.setServerInnerJumpParams(serverInnerJumpParams);
                    }
                    if (zAreEqual) {
                        IAwemeService iAwemeServiceLJIJI = AwemeService.LJIJI();
                        Iterator it = listListOf.iterator();
                        while (it.hasNext()) {
                            iAwemeServiceLJIJI.LLIIIZ((Aweme) it.next());
                        }
                    }
                    detailFeedParam.setAid(params.getCurrentAwemeId());
                    detailFeedRouterBuildRoute.dataExtension(FixedFeedDataExtension.class, listListOf);
                    List<String> awemeIdList2 = params.getAwemeIdList();
                    if (awemeIdList2 != null) {
                        iIndexOf = awemeIdList2.indexOf(params.getCurrentAwemeId());
                    } else {
                        iIndexOf = 0;
                    }
                    detailFeedParam.setInitIndex(iIndexOf);
                    detailFeedRouterBuildRoute.feedParam(detailFeedParam);
                    detailFeedRouterBuildRoute.open();
                } else {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("aweme://aweme/detaillist/");
                    sb.append(params.getCurrentAwemeId());
                    sb.append("?enter_from=");
                    sb.append(params.getEnterFrom());
                    String strRelease = StringBuilderCache.release(sb);
                    List<String> awemeIdList3 = params.getAwemeIdList();
                    if (awemeIdList3 != null) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append(strRelease);
                        sb2.append("&ids=");
                        sb2.append(CollectionsKt___CollectionsKt.joinToString$default(awemeIdList3, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
                        strRelease = StringBuilderCache.release(sb2);
                    }
                    Map<String, Object> extraLog2 = params.getExtraLog();
                    if (extraLog2 != null) {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append(strRelease);
                        sb3.append("&feed_param_log_extra=");
                        sb3.append(GsonUtil.toJson(extraLog2));
                        strRelease = StringBuilderCache.release(sb3);
                    }
                    Map<String, Object> extraParam2 = params.getExtraParam();
                    if (extraParam2 != null) {
                        for (Map.Entry<String, Object> entry : extraParam2.entrySet()) {
                            StringBuilder sb4 = StringBuilderCache.get();
                            sb4.append(strRelease);
                            sb4.append('&');
                            sb4.append(entry.getKey());
                            sb4.append('=');
                            Object value = entry.getValue();
                            Intrinsics.checkNotNull(value, "null cannot be cast to non-null type kotlin.String");
                            sb4.append((String) value);
                            strRelease = StringBuilderCache.release(sb4);
                        }
                    }
                    String serverInnerJumpParams2 = params.getServerInnerJumpParams();
                    if (serverInnerJumpParams2 != null) {
                        String strEncode = URLEncoder.encode(serverInnerJumpParams2, StandardCharsets.UTF_8.toString());
                        StringBuilder sb5 = StringBuilderCache.get();
                        sb5.append(strRelease);
                        sb5.append("&server_inner_jump_params=");
                        sb5.append(strEncode);
                        strRelease = StringBuilderCache.release(sb5);
                    }
                    SmartRouter.buildRoute(context, strRelease).open();
                }
                if (listListOf == null || listListOf.isEmpty()) {
                    i = 1;
                }
                return i ^ 1;
            }

            @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(XBaseParamModel xBaseParamModel, CompletionBlock callback, XBridgePlatformType type) {
                InterfaceC1495100ott params = (InterfaceC1495100ott) xBaseParamModel;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Intrinsics.checkNotNullParameter(type, "type");
                try {
                    int iLIZJ = LIZJ(params);
                    if (iLIZJ != -1) {
                        CompletionBlock.DefaultImpls.onSuccess$default(callback, new InterfaceC1495070otq(Integer.valueOf(iLIZJ)) { // from class: X.0IFP
                            public Number LIZ;

                            @Override // X.InterfaceC1495070otq
                            public final Number getUseCache() {
                                return this.LIZ;
                            }

                            @Override // com.bytedance.ies.xbridge.model.idl.XBaseModel
                            public final JSONObject toJSON() {
                                return FormatExtensionKtKt.toJSONObject(this);
                            }

                            @Override // com.bytedance.ies.xbridge.model.idl.XBaseModel
                            public final Map<String, Object> convert() {
                                LinkedHashMap linkedHashMap = new LinkedHashMap();
                                Number number = this.LIZ;
                                if (number != null) {
                                    linkedHashMap.put("useCache", number);
                                }
                                return linkedHashMap;
                            }

                            @Override // X.InterfaceC1495070otq
                            public final void setUseCache(Number number) {
                                this.LIZ = number;
                            }

                            {
                                this.LIZ = number;
                            }
                        }, null, 2, null);
                        return;
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("failed to open video detail: ");
                    sb.append(iLIZJ);
                    CompletionBlock.DefaultImpls.onFailure$default(callback, -1, StringBuilderCache.release(sb), null, 4, null);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fol.hy.js.ope111.pda1", "h", "java/lang/Exception", ProfileManager.VERSION);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("failed to open video detail: ");
                    sb2.append(e.getMessage());
                    CompletionBlock.DefaultImpls.onFailure$default(callback, -2, StringBuilderCache.release(sb2), null, 4, null);
                }
            }
        };
    }
}
