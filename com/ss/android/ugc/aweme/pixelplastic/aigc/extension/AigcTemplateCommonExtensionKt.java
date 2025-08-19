package com.ss.android.ugc.aweme.pixelplastic.aigc.extension;

import X.C0GFD;
import X.C0GJ4;
import X.C0GYJ;
import X.C425050Geq;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcProcessResponse;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcResource;
import com.ss.android.ugc.aweme.log.ToolsLogBusiness;
import com.ss.android.ugc.aweme.pixelplastic.config.AigcVideoTemplateToastWhiteList;
import com.ss.android.ugc.aweme.share.command.UrlStruct;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.ALambdaS12S1110000_9;
import kotlin.jvm.internal.ALambdaS3S0201100_9;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public final class AigcTemplateCommonExtensionKt {
    public static final String LIZIZ(String tipMsg, C0GYJ c0gyj) {
        Intrinsics.checkNotNullParameter(tipMsg, "tipMsg");
        String[] strArr = AigcVideoTemplateToastWhiteList.LIZ;
        boolean z = true;
        if (tipMsg.length() != 0) {
            for (String str : (String[]) AigcVideoTemplateToastWhiteList.LIZIZ.getValue()) {
                if (str.length() > 0 && Intrinsics.areEqual(tipMsg, str)) {
                    break;
                }
            }
            z = false;
        } else {
            z = false;
        }
        if (c0gyj != null) {
            CreativeMonitorExperiment.LJII("tools_aigc_video_template_error_status_msg", new ALambdaS12S1110000_9(c0gyj, tipMsg, z, 0));
        }
        if (!z) {
            return "生成失败，请稍后再试";
        }
        return tipMsg;
    }

    public static final List<C0GJ4> LIZJ(AigcProcessResponse aigcResponse, List<C425050Geq> aigcRequestResource) {
        List<AigcResource> list;
        boolean z;
        boolean z2;
        List<AigcResource> list2;
        String str;
        boolean z3;
        boolean z4;
        boolean z5;
        List<String> urlListImpl;
        List<AigcResource> list3;
        String str2;
        boolean z6;
        boolean z7;
        boolean z8;
        List<String> urlListImpl2;
        Intrinsics.checkNotNullParameter(aigcResponse, "aigcResponse");
        Intrinsics.checkNotNullParameter(aigcRequestResource, "aigcRequestResource");
        ArrayList arrayList = new ArrayList();
        try {
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(aigcRequestResource, 10));
            Iterator<T> it = aigcRequestResource.iterator();
            while (it.hasNext()) {
                arrayList2.add(((C425050Geq) it.next()).LJFF());
            }
            Map<String, List<AigcResource>> resourceMapImpl = aigcResponse.getResourceMapImpl();
            if (resourceMapImpl != null && (list3 = resourceMapImpl.get("images")) != null) {
                for (AigcResource aigcResource : list3) {
                    String extraImpl = aigcResource.getExtraImpl();
                    if (extraImpl == null) {
                        extraImpl = "";
                    }
                    String strOptString = new JSONObject(extraImpl).optString("node_id");
                    UrlStruct urlImpl = aigcResource.getUrlImpl();
                    if (urlImpl != null && (urlListImpl2 = urlImpl.getUrlListImpl()) != null) {
                        str2 = urlListImpl2.get(0);
                    } else {
                        str2 = null;
                    }
                    if (strOptString == null || strOptString.length() == 0) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    if (!z6) {
                        if (str2 == null || str2.length() == 0) {
                            z8 = true;
                        } else {
                            z8 = false;
                        }
                        if (!z8 && arrayList2.contains(strOptString)) {
                            arrayList.add(new C0GJ4(strOptString, str2, "", "", ""));
                        }
                    }
                    if (str2 == null || str2.length() == 0) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    if (z7) {
                        ToolsLogBusiness.AigcCore aigcCore = ToolsLogBusiness.AigcCore.INSTANCE;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("[WTF] parseAigcResult images ");
                        sb.append(aigcResponse);
                        ToolsLogUtil.e(aigcCore, StringBuilderCache.release(sb));
                    }
                }
            }
            Map<String, List<AigcResource>> resourceMapImpl2 = aigcResponse.getResourceMapImpl();
            if (resourceMapImpl2 != null && (list2 = resourceMapImpl2.get("videos")) != null) {
                for (AigcResource aigcResource2 : list2) {
                    String extraImpl2 = aigcResource2.getExtraImpl();
                    if (extraImpl2 == null) {
                        extraImpl2 = "";
                    }
                    JSONObject jSONObject = new JSONObject(extraImpl2);
                    String strOptString2 = jSONObject.optString("node_id");
                    UrlStruct urlImpl2 = aigcResource2.getUrlImpl();
                    if (urlImpl2 != null && (urlListImpl = urlImpl2.getUrlListImpl()) != null) {
                        str = urlListImpl.get(0);
                    } else {
                        str = null;
                    }
                    if (strOptString2 == null || strOptString2.length() == 0) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (!z3) {
                        if (str == null || str.length() == 0) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        if (!z5 && arrayList2.contains(strOptString2)) {
                            String strOptString3 = jSONObject.optString("format", "");
                            Intrinsics.checkNotNullExpressionValue(strOptString3, "optString(...)");
                            arrayList.add(new C0GJ4(strOptString2, "", str, strOptString3, ""));
                        }
                    }
                    if (str == null || str.length() == 0) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    if (z4) {
                        ToolsLogBusiness.AigcCore aigcCore2 = ToolsLogBusiness.AigcCore.INSTANCE;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("[WTF] parseAigcResult videos ");
                        sb2.append(aigcResponse);
                        ToolsLogUtil.e(aigcCore2, StringBuilderCache.release(sb2));
                    }
                }
            }
            Map<String, List<AigcResource>> resourceMapImpl3 = aigcResponse.getResourceMapImpl();
            if (resourceMapImpl3 != null && (list = resourceMapImpl3.get("texts")) != null) {
                for (AigcResource aigcResource3 : list) {
                    String extraImpl3 = aigcResource3.getExtraImpl();
                    if (extraImpl3 == null) {
                        extraImpl3 = "";
                    }
                    String strOptString4 = new JSONObject(extraImpl3).optString("node_id");
                    String textImpl = aigcResource3.getTextImpl();
                    if (textImpl == null) {
                        textImpl = "";
                    }
                    if (strOptString4 == null || strOptString4.length() == 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (!z && StringExtKt.isNotNullOrEmpty(textImpl) && arrayList2.contains(strOptString4)) {
                        arrayList.add(new C0GJ4(strOptString4, "", "", "", textImpl));
                    } else {
                        if (textImpl.length() != 0) {
                            z2 = false;
                        } else {
                            z2 = true;
                        }
                        if (z2) {
                            ToolsLogBusiness.AigcCore aigcCore3 = ToolsLogBusiness.AigcCore.INSTANCE;
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("[WTF] parseAigcResult texts ");
                            sb3.append(aigcResponse);
                            ToolsLogUtil.e(aigcCore3, StringBuilderCache.release(sb3));
                        }
                    }
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pix.aig.ext1.AigcTemplateCommonExtensionKt", "paaigres", "java/lang/Exception", ProfileManager.VERSION);
            ToolsLogBusiness.AigcCore aigcCore4 = ToolsLogBusiness.AigcCore.INSTANCE;
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("parseAigcResult exception ");
            sb4.append(e);
            ToolsLogUtil.e(aigcCore4, StringBuilderCache.release(sb4));
        }
        return arrayList;
    }

    public static final void LIZ(C0GFD config, int i, long j, Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(map, "map");
        CreativeMonitorExperiment.LJII("tools_aigc_video_template_performance", new ALambdaS3S0201100_9(config, (C0GFD) i, (int) j, (long) map, (Map<String, ? extends Object>) 0));
    }
}
