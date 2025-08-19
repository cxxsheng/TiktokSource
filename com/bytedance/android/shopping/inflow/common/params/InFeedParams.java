package com.bytedance.android.shopping.inflow.common.params;

import X.C0DQR;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.util.BtmExtKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.Constants;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class InFeedParams implements Serializable {
    public static final C0DQR Companion = new Object() { // from class: X.0DQR
    };
    public static final long serialVersionUID = -1;
    public final String activityBg;
    public final String activitySubtitle;
    public final String activitySubtitleColor;
    public final String activityTitle;
    public final String bgColor;
    public final int display;
    public final String eSceneId;
    public final String firstCardData;
    public final long generatedTime;
    public final String imageUrl;
    public final int inFeedType;
    public final HashMap<String, String> logExtraObj;
    public final String logExtraProductId;
    public final String metaData;
    public final Integer outerCardType;
    public final Integer outerEntranceType;
    public final String productId;
    public final List<String> recFilterList;
    public final Map<String, Object> requestAddition;
    public final String sourceBtmToken;
    public final String themeBg;
    public final String themeLabel;
    public final Map<String, Object> tracker;
    public final String transitionId;
    public final String transitionName;
    public final long uid;

    public final String getActivityBg() {
        return this.activityBg;
    }

    public final String getActivitySubtitle() {
        return this.activitySubtitle;
    }

    public final String getActivitySubtitleColor() {
        return this.activitySubtitleColor;
    }

    public final String getActivityTitle() {
        return this.activityTitle;
    }

    public final String getBgColor() {
        return this.bgColor;
    }

    public final int getDisplay() {
        return this.display;
    }

    public final String getESceneId() {
        return this.eSceneId;
    }

    public final String getFirstCardData() {
        return this.firstCardData;
    }

    public final String getImageUrl() {
        return this.imageUrl;
    }

    public final int getInFeedType() {
        return this.inFeedType;
    }

    public final String getMetaData() {
        return this.metaData;
    }

    public final Integer getOuterCardType() {
        return this.outerCardType;
    }

    public final Integer getOuterEntranceType() {
        return this.outerEntranceType;
    }

    public final String getProductId() {
        return this.productId;
    }

    public final Map<String, Object> getRequestAddition() {
        return this.requestAddition;
    }

    public final String getSourceBtmToken() {
        return this.sourceBtmToken;
    }

    public final String getThemeBg() {
        return this.themeBg;
    }

    public final String getThemeLabel() {
        return this.themeLabel;
    }

    public final Map<String, Object> getTracker() {
        return this.tracker;
    }

    public final String getTransitionId() {
        return this.transitionId;
    }

    public final String getTransitionName() {
        return this.transitionName;
    }

    public final long getUid() {
        return this.uid;
    }

    public final String getActivityBlockName() {
        String string;
        Object obj = this.requestAddition.get("activity_block_name");
        if (obj != null) {
            string = obj.toString();
        } else {
            string = null;
        }
        if (string == null) {
            return "product_inner_activity_header";
        }
        return string;
    }

    public final String getBlockName() {
        String string;
        Object obj = this.requestAddition.get("block_name");
        if (obj == null || (string = obj.toString()) == null) {
            return "";
        }
        return string;
    }

    public final String getCarrierSource() {
        Object obj = this.tracker.get("carrier_source");
        if (obj != null) {
            return obj.toString();
        }
        return null;
    }

    public final String getEnterFrom() {
        Object obj = this.tracker.get("enter_from");
        if (obj != null) {
            return obj.toString();
        }
        return null;
    }

    public final String getEnterFromMerge() {
        Object obj = this.tracker.get("enter_from_merge");
        if (obj != null) {
            return obj.toString();
        }
        return null;
    }

    public final Integer getOutflowRank() {
        Object obj = this.tracker.get("outflow_order");
        if (obj instanceof Integer) {
            return (Integer) obj;
        }
        return null;
    }

    public final String getPackBlockName() {
        String string;
        Object obj = this.requestAddition.get("pack_block_name");
        if (obj != null) {
            string = obj.toString();
        } else {
            string = null;
        }
        if (string == null) {
            return "product_inner_head";
        }
        return string;
    }

    public final String getPageName() {
        Object obj = this.tracker.get("page_name");
        if (obj != null) {
            return obj.toString();
        }
        return null;
    }

    public final String getPrevPage() {
        Object obj = this.tracker.get("previous_page");
        if (obj != null) {
            return obj.toString();
        }
        return null;
    }

    public final String getProductSourcePage() {
        Object obj = this.tracker.get("product_source_page");
        if (obj != null) {
            return obj.toString();
        }
        return null;
    }

    public final String getRecRelated() {
        String string;
        Object obj = this.requestAddition.get("rec_related");
        if (obj == null || (string = obj.toString()) == null) {
            return "";
        }
        return string;
    }

    public final String getRecTopicId() {
        Object obj = this.requestAddition.get("topic_rec_id");
        if (obj != null) {
            return obj.toString();
        }
        return null;
    }

    public final String getRecTopicSchemeType() {
        Object obj = this.requestAddition.get("topic_schema_type");
        if (obj != null) {
            return obj.toString();
        }
        return null;
    }

    public final String getRecTopicTag() {
        Object obj = this.requestAddition.get("topic_tag");
        if (obj != null) {
            return obj.toString();
        }
        return null;
    }

    public final String getRecTopicText() {
        Object obj = this.requestAddition.get("topic_rec_text");
        if (obj != null) {
            return obj.toString();
        }
        return null;
    }

    public final String getRecommendInfo() {
        Object obj = this.tracker.get("recommend_info");
        if (obj != null) {
            return obj.toString();
        }
        return null;
    }

    public final String getSceneId() {
        String string;
        Object obj = this.requestAddition.get("scene_id");
        if (obj == null || (string = obj.toString()) == null) {
            return "";
        }
        return string;
    }

    public final String getSourcePage() {
        Object obj = this.tracker.get("source_page");
        if (obj != null) {
            return obj.toString();
        }
        return null;
    }

    public final String getTabId() {
        Object obj = this.tracker.get("tab_id");
        if (obj != null) {
            return obj.toString();
        }
        return null;
    }

    public final String getTabName() {
        Object obj = this.tracker.get("tab_name");
        if (obj != null) {
            return obj.toString();
        }
        return null;
    }

    public final String getOriginLogExtra() {
        Object objCreateFailure;
        boolean z;
        Object obj = null;
        try {
            if (this.logExtraObj != null) {
                String str = this.logExtraProductId;
                if (str != null && str.length() != 0) {
                    z = false;
                } else {
                    z = true;
                }
                if (!z) {
                    this.logExtraObj.put("product_id", this.logExtraProductId);
                }
                objCreateFailure = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(BtmExtKt.toJSONObject(this.logExtraObj));
            } else {
                objCreateFailure = null;
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.sh.inf6.com.par2.inf21", "gorilex", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (!Result.m1872isFailureimpl(objCreateFailure)) {
            obj = objCreateFailure;
        }
        return (String) obj;
    }

    public final String getRecFilters() {
        String string;
        if (this.inFeedType == 1) {
            Object obj = this.requestAddition.get("rec_filters");
            if (obj == null || (string = obj.toString()) == null) {
                return "";
            }
            return string;
        }
        StringBuilder sb = new StringBuilder();
        Iterator<T> it = this.recFilterList.iterator();
        while (it.hasNext()) {
            sb.append((String) it.next());
            sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        }
        sb.delete(sb.length() - 1, sb.length());
        String string2 = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
        return string2;
    }

    public final void appendRecFilters(List<String> ids) {
        Intrinsics.checkNotNullParameter(ids, "ids");
        int i = this.inFeedType;
        if (i == 2 || i == 3 || i == 4) {
            this.recFilterList.addAll(ids);
        }
    }

    public final String getUpdateProductIdLogExtra(String productId) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(productId, "productId");
        Object obj = null;
        try {
            HashMap<String, String> map = this.logExtraObj;
            if (map != null) {
                map.put("product_id", productId);
                objCreateFailure = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(BtmExtKt.toJSONObject(this.logExtraObj));
            } else {
                objCreateFailure = null;
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.sh.inf6.com.par2.inf21", "gupro5idlex", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (!Result.m1872isFailureimpl(objCreateFailure)) {
            obj = objCreateFailure;
        }
        return (String) obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x00c8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public InFeedParams(java.lang.Integer r19, java.lang.Integer r20, int r21, int r22, java.lang.String r23, java.lang.String r24, java.lang.String r25, java.util.Map<java.lang.String, ? extends java.lang.Object> r26, java.lang.String r27, java.util.Map<java.lang.String, ? extends java.lang.Object> r28, java.lang.String r29, java.lang.String r30, java.lang.String r31, java.lang.String r32, java.lang.String r33, java.lang.String r34, java.lang.String r35, java.lang.String r36, java.lang.String r37, java.lang.String r38, java.lang.String r39) {
        /*
            Method dump skipped, instructions count: 351
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.inflow.common.params.InFeedParams.<init>(java.lang.Integer, java.lang.Integer, int, int, java.lang.String, java.lang.String, java.lang.String, java.util.Map, java.lang.String, java.util.Map, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String):void");
    }
}
