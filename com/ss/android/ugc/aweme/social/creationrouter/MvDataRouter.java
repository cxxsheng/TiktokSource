package com.ss.android.ugc.aweme.social.creationrouter;

import X.C0LBV;
import X.C500380Jd3;
import android.app.Activity;
import com.ss.android.ugc.aweme.framework.services.dyext.AsyncService;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.common.MVDataConfigCompat;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.ugc.aweme.creation.BizData;
import com.ss.ugc.aweme.creation.DataConfig;
import com.ss.ugc.aweme.creation.MVDataConfig;
import com.ss.ugc.aweme.creation.MVTargetPageType;
import java.util.HashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS16S1400000_9;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class MvDataRouter implements C0LBV {
    @Override // X.C0LBV
    public final boolean LIZ(Creation creation) {
        String shootWay;
        Intrinsics.checkNotNullParameter(creation, "creation");
        BizData bizData = creation.getBizData();
        if (bizData != null && (shootWay = bizData.getShootWay()) != null) {
            int iHashCode = shootWay.hashCode();
            if (iHashCode != -252332853) {
                if (iHashCode != 1402633315) {
                    if (iHashCode != 1770802230 || !shootWay.equals("search_tag_page_inner_bar")) {
                        return false;
                    }
                    return true;
                }
                if (!shootWay.equals("challenge")) {
                    return false;
                }
                return true;
            }
            if (!shootWay.equals("search_tag_page")) {
                return false;
            }
            return true;
        }
        return false;
    }

    @Override // X.C0LBV
    public final boolean LIZIZ(Creation creation) {
        MVTargetPageType targetPageType;
        MVDataConfig mvData;
        MVDataConfig mvData2;
        Intrinsics.checkNotNullParameter(creation, "creation");
        DataConfig dataConfig = creation.getDataConfig();
        String templateId = null;
        if (dataConfig != null && dataConfig.getMvData() != null) {
            DataConfig dataConfig2 = creation.getDataConfig();
            if (dataConfig2 != null && (mvData2 = dataConfig2.getMvData()) != null) {
                targetPageType = mvData2.getTargetPageType();
            } else {
                targetPageType = null;
            }
            if (targetPageType == MVTargetPageType.MVTARGETPAGETYPE_ALBUM) {
                DataConfig dataConfig3 = creation.getDataConfig();
                if (dataConfig3 != null && (mvData = dataConfig3.getMvData()) != null) {
                    templateId = mvData.getTemplateId();
                }
                if (StringExtKt.isNotNullOrEmpty(templateId)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    @Override // X.C0LBV
    public final void LIZJ(Activity activity, Creation creation) {
        String strLIZ;
        String activityMobJson;
        MVDataConfigCompat mVDataConfigCompat;
        Map<String, Object> commenParams;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(creation, "creation");
        BizData bizData = creation.getBizData();
        Intrinsics.checkNotNull(bizData);
        DataConfig dataConfig = creation.getDataConfig();
        Intrinsics.checkNotNull(dataConfig);
        MVDataConfig mvData = dataConfig.getMvData();
        Intrinsics.checkNotNull(mvData);
        String creationId = bizData.getCreationId();
        if (creationId != null && creationId.length() != 0) {
            strLIZ = bizData.getCreationId();
        } else {
            strLIZ = C500380Jd3.LIZ();
            bizData.setCreationId(strLIZ);
        }
        Pair[] pairArr = new Pair[2];
        pairArr[0] = TuplesKt.to("creation", creation);
        com.ss.ugc.aweme.creation.Activity activity2 = bizData.getActivity();
        if (activity2 == null || (activityMobJson = activity2.getActivityMobJson()) == null) {
            activityMobJson = "";
        }
        pairArr[1] = TuplesKt.to("activity_mob_json", activityMobJson);
        HashMap mapHashMapOf = MapsKt__MapsKt.hashMapOf(pairArr);
        if ((mvData instanceof MVDataConfigCompat) && (mVDataConfigCompat = (MVDataConfigCompat) mvData) != null && (commenParams = mVDataConfigCompat.getCommenParams()) != null) {
            mapHashMapOf.putAll(commenParams);
        }
        AsyncService<IExternalService> asyncServiceAsyncSpi = IExternalService.Companion.asyncSpi(null);
        asyncServiceAsyncSpi.withDialog(activity);
        asyncServiceAsyncSpi.execute(new ALambdaS16S1400000_9(activity, (Activity) mvData, (MVDataConfig) bizData, (BizData) strLIZ, (String) mapHashMapOf, (HashMap<String, Object>) 3));
    }
}
