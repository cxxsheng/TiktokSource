package com.ss.android.ugc.aweme.search.dynamic.business.ecommerce;

import X.C889670YoU;
import X.C893960YvP;
import X.C895310Yxa;
import X.InterfaceC893620Yur;
import android.app.Activity;
import android.content.Context;
import com.bytedance.ies.abmock.SettingsManager;
import com.lynx.tasm.TemplateData;
import com.ss.android.ugc.aweme.discover.mixfeed.SearchCardUiInfo;
import com.ss.android.ugc.aweme.search.dynamic.base.model.DynamicCardData;
import com.ss.android.ugc.aweme.search.ecommerce.api.EcommerceService;
import com.ss.android.ugc.aweme.search.model.SearchDynamicPatch;
import com.ss.android.ugc.aweme.search.utils.SearchDynamicTools;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class ECGenericDynamicDataProvider implements InterfaceC893620Yur {
    @Override // X.InterfaceC893620Yur
    public final TemplateData LIZ(Context context, C893960YvP dynamicData) {
        String rawData;
        SearchDynamicPatch dynamicPatch;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dynamicData, "dynamicData");
        DynamicCardData dynamicCardData = (DynamicCardData) C889670YoU.LIZ(dynamicData);
        Activity activity = null;
        if (dynamicCardData == null || (dynamicPatch = dynamicCardData.getDynamicPatch()) == null || (rawData = dynamicPatch.getRawData()) == null) {
            rawData = "";
        }
        TemplateData templateDataFromString = TemplateData.fromString(rawData);
        Intrinsics.checkNotNullExpressionValue(templateDataFromString, "fromString(...)");
        templateDataFromString.markConcurrent();
        if (dynamicCardData != null) {
            SearchDynamicTools searchDynamicTools = SearchDynamicTools.LIZ;
            SearchDynamicPatch dynamicPatch2 = dynamicCardData.getDynamicPatch();
            if (context instanceof Activity) {
                activity = (Activity) context;
            }
            SearchDynamicTools.LJIJ(templateDataFromString, dynamicPatch2, activity);
            templateDataFromString.put("__isPreload", Boolean.FALSE);
            templateDataFromString.put("preIndex", -1);
            templateDataFromString.put("scrollIndex", -1);
            templateDataFromString.flush();
        }
        return templateDataFromString;
    }

    @Override // X.InterfaceC893620Yur
    public final Map<String, Object> LIZIZ(Context context, C893960YvP dynamicData) {
        SearchCardUiInfo uiInfo;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dynamicData, "dynamicData");
        DynamicCardData dynamicCardData = (DynamicCardData) C889670YoU.LIZ(dynamicData);
        if (SettingsManager.getInstance().getIntValue("ecom_search_lynx_apptheme_enabled", 1) == 1) {
            EcommerceService.LIZ.getClass();
            EcommerceService ecommerceServiceLIZIZ = C895310Yxa.LIZIZ();
            if (ecommerceServiceLIZIZ != null && ecommerceServiceLIZIZ.LJJIIZ(context)) {
                if (dynamicCardData == null) {
                    dynamicCardData = new DynamicCardData();
                }
                if (dynamicCardData.getUiInfo() == null) {
                    dynamicCardData.setUiInfo(new SearchCardUiInfo());
                }
                SearchCardUiInfo uiInfo2 = dynamicCardData.getUiInfo();
                if (uiInfo2 != null) {
                    uiInfo2.setDarkThemeStyle(2);
                }
            }
        }
        SearchDynamicTools searchDynamicTools = SearchDynamicTools.LIZ;
        if (dynamicCardData != null) {
            uiInfo = dynamicCardData.getUiInfo();
        } else {
            uiInfo = null;
        }
        return SearchDynamicTools.LJII(context, uiInfo);
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x01e3  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x01f7  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x020b  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x020f  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0217  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x021b  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0223  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0227  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0233  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x023e  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0246  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x025e  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0260  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0262  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0264  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x0266  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0268  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x026a  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x026d  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x02ae  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x02cb  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x02d7  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x02e6  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x02f9  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x0308  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x0314  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x031d  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x0328  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x0334  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x033d  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x0348  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x0353  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x0374  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x038a  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x03c7  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x03cb  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x03f5  */
    /* JADX WARN: Removed duplicated region for block: B:232:0x0407  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x0443  */
    /* JADX WARN: Removed duplicated region for block: B:254:0x0445  */
    /* JADX WARN: Removed duplicated region for block: B:257:0x0456  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x0459  */
    /* JADX WARN: Removed duplicated region for block: B:259:0x0465  */
    /* JADX WARN: Removed duplicated region for block: B:260:0x0471  */
    /* JADX WARN: Removed duplicated region for block: B:261:0x0474  */
    /* JADX WARN: Removed duplicated region for block: B:262:0x0477  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0149 A[Catch: Exception -> 0x0165, TryCatch #3 {Exception -> 0x0165, blocks: (B:66:0x012c, B:71:0x013c, B:72:0x0149, B:74:0x014d, B:76:0x0156), top: B:270:0x012c }] */
    /* JADX WARN: Removed duplicated region for block: B:85:0x01ac  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x01b4  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x01b7  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x01be  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x01d1  */
    @Override // X.InterfaceC893620Yur
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.Map<java.lang.String, java.lang.Object> LIZJ(com.ss.android.ugc.aweme.search.dynamic.core.DynamicCardContext r20, X.C893960YvP r21) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 1155
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.dynamic.business.ecommerce.ECGenericDynamicDataProvider.LIZJ(com.ss.android.ugc.aweme.search.dynamic.core.DynamicCardContext, X.0YvP):java.util.Map");
    }
}
