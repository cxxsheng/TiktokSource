package com.ss.android.ugc.aweme.search.dynamic.business;

import X.C888350YmM;
import X.C889670YoU;
import X.C893960YvP;
import X.InterfaceC893620Yur;
import android.app.Activity;
import android.content.Context;
import com.lynx.tasm.TemplateData;
import com.ss.android.ugc.aweme.discover.mixfeed.SearchCardUiInfo;
import com.ss.android.ugc.aweme.search.dynamic.base.model.DynamicCardData;
import com.ss.android.ugc.aweme.search.dynamic.core.DynamicCardContext;
import com.ss.android.ugc.aweme.search.dynamic.core.DynamicDocument;
import com.ss.android.ugc.aweme.search.dynamic.experiment.SearchDynamicEnableInjectInitTime;
import com.ss.android.ugc.aweme.search.model.SearchDynamicPatch;
import com.ss.android.ugc.aweme.search.utils.SearchDynamicTools;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public class GenericDynamicDataProvider implements InterfaceC893620Yur {
    public int LJFF(DynamicCardContext cardContext, C893960YvP dynamicData) {
        Intrinsics.checkNotNullParameter(cardContext, "cardContext");
        Intrinsics.checkNotNullParameter(dynamicData, "dynamicData");
        DynamicDocument dynamicDocument = cardContext.c;
        Integer num = dynamicDocument.c.LJIJI;
        if (num != null) {
            return num.intValue();
        }
        return dynamicDocument.g.LIZIZ(cardContext);
    }

    @Override // X.InterfaceC893620Yur
    public Map<String, Object> LIZIZ(Context context, C893960YvP dynamicData) {
        SearchCardUiInfo uiInfo;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dynamicData, "dynamicData");
        DynamicCardData dynamicCardData = (DynamicCardData) C889670YoU.LIZ(dynamicData);
        SearchDynamicTools searchDynamicTools = SearchDynamicTools.LIZ;
        if (dynamicCardData != null) {
            uiInfo = dynamicCardData.getUiInfo();
        } else {
            uiInfo = null;
        }
        Map<String, Object> mapLJII = SearchDynamicTools.LJII(context, uiInfo);
        if (((Boolean) SearchDynamicEnableInjectInitTime.LIZ.getValue()).booleanValue()) {
            mapLJII.put("containerInitTime", String.valueOf(System.currentTimeMillis()));
        }
        return mapLJII;
    }

    public Object LJII(C893960YvP dynamicData, DynamicCardData dynamicCardData) {
        Intrinsics.checkNotNullParameter(dynamicData, "dynamicData");
        Object objLIZIZ = C889670YoU.LIZIZ(dynamicData, "logData");
        if (objLIZIZ == null) {
            if (dynamicCardData == null) {
                return null;
            }
            if (dynamicCardData.getChannelLogData() != null) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                C888350YmM.LIZ(linkedHashMap, dynamicCardData.getChannelLogData());
                return linkedHashMap;
            }
            if (dynamicCardData == null) {
                return null;
            }
            return dynamicCardData.getServerLogData();
        }
        return objLIZIZ;
    }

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

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:103:0x01df  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x021f  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x022e  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0241  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x025c  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0265  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x027c  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0285  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0290  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x02ba  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x02c2  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x02c6  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x02e0  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x02f6  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x0337  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x0360  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x0392  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x03a8  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x03ab  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x03ae  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x03b1  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x03b4  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x03c0  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x03cc  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x03cf  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x03d2  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x03de  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x03e1  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0146 A[Catch: Exception -> 0x0162, TryCatch #1 {Exception -> 0x0162, blocks: (B:69:0x0129, B:74:0x0139, B:75:0x0146, B:77:0x014a, B:79:0x0153), top: B:210:0x0129 }] */
    /* JADX WARN: Removed duplicated region for block: B:86:0x01a8  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x01b0  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x01b3  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x01ba  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x01cd  */
    /* JADX WARN: Type inference failed for: r19v0 */
    /* JADX WARN: Type inference failed for: r19v1, types: [int] */
    /* JADX WARN: Type inference failed for: r19v3 */
    @Override // X.InterfaceC893620Yur
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.util.Map<java.lang.String, java.lang.Object> LIZJ(com.ss.android.ugc.aweme.search.dynamic.core.DynamicCardContext r21, X.C893960YvP r22) {
        /*
            Method dump skipped, instructions count: 996
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.dynamic.business.GenericDynamicDataProvider.LIZJ(com.ss.android.ugc.aweme.search.dynamic.core.DynamicCardContext, X.0YvP):java.util.Map");
    }

    public Object LJI(DynamicCardContext cardContext, C893960YvP dynamicData, DynamicCardData dynamicCardData) {
        Intrinsics.checkNotNullParameter(cardContext, "cardContext");
        Intrinsics.checkNotNullParameter(dynamicData, "dynamicData");
        return LJII(dynamicData, dynamicCardData);
    }
}
