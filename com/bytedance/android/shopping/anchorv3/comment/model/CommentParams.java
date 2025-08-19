package com.bytedance.android.shopping.anchorv3.comment.model;

import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.core.utils.StringExtensionsKt;
import com.bytedance.android.ec.hybrid.list.util.ECHybridGsonUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.Serializable;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes38.dex */
public final class CommentParams implements Serializable {
    public final String authorId;
    public final Map<String, Object> baseLogParams;
    public BottomProductCardInfo bottomProductCardInfo;
    public String btmId;
    public final String businessType;
    public CommentExtras commentExtras;
    public final String commentPreloadDataJson;
    public int dataType;
    public StatTagItem enterClickTagItem;
    public Map<String, ? extends Object> extraParams;
    public List<String> highlightReplyCid;
    public final boolean isLuban;
    public boolean isStoreComment;
    public final CommentLogParams logParams;
    public int marginBottom;
    public String pageName;
    public String pageTitle;
    public Map<?, ?> passedAbParams;
    public Map<?, ?> passedCommentCommonAb;
    public final String productId;
    public final Long productMinPrice;
    public final String referKolId;
    public Long replyCid;
    public final String searchId;
    public final String shopId;
    public int showOrderStat;
    public String sourceBtmToken;
    public List<String> topCommentIds;
    public final String userId;

    public final String getAuthorId() {
        return this.authorId;
    }

    public final Map<String, Object> getBaseLogParams() {
        return this.baseLogParams;
    }

    public final BottomProductCardInfo getBottomProductCardInfo() {
        return this.bottomProductCardInfo;
    }

    public final String getBtmId() {
        return this.btmId;
    }

    public final String getBusinessType() {
        return this.businessType;
    }

    public final CommentExtras getCommentExtras() {
        return this.commentExtras;
    }

    public final String getCommentPreloadDataJson() {
        return this.commentPreloadDataJson;
    }

    public final int getDataType() {
        return this.dataType;
    }

    public final StatTagItem getEnterClickTagItem() {
        return this.enterClickTagItem;
    }

    public final Map<String, Object> getExtraParams() {
        return this.extraParams;
    }

    public final List<String> getHighlightReplyCid() {
        return this.highlightReplyCid;
    }

    public final CommentLogParams getLogParams() {
        return this.logParams;
    }

    public final int getMarginBottom() {
        return this.marginBottom;
    }

    public final String getPageName() {
        return this.pageName;
    }

    public final String getPageTitle() {
        return this.pageTitle;
    }

    public final String getProductId() {
        return this.productId;
    }

    public final Long getProductMinPrice() {
        return this.productMinPrice;
    }

    public final String getReferKolId() {
        return this.referKolId;
    }

    public final Long getReplyCid() {
        return this.replyCid;
    }

    public final String getSearchId() {
        return this.searchId;
    }

    public final String getShopId() {
        return this.shopId;
    }

    public final int getShowOrderStat() {
        return this.showOrderStat;
    }

    public final String getSourceBtmToken() {
        return this.sourceBtmToken;
    }

    public final List<String> getTopCommentIds() {
        return this.topCommentIds;
    }

    public final String getUserId() {
        return this.userId;
    }

    public final boolean isLuban() {
        return this.isLuban;
    }

    public final boolean isStoreComment() {
        return this.isStoreComment;
    }

    public final boolean enableTagRevision() {
        String strLIZ = LIZ();
        if ((strLIZ.length() > 0 && !Intrinsics.areEqual(strLIZ, "0")) || isTagRevisionPlusExpGroup()) {
            return true;
        }
        return false;
    }

    public final Map<?, ?> getPassedAbParams() {
        Object obj;
        Map<?, ?> map = this.passedAbParams;
        if (map != null) {
            return map;
        }
        Map<String, ? extends Object> map2 = this.extraParams;
        if (map2 != null) {
            obj = map2.get("ab_params");
        } else {
            obj = null;
        }
        if (obj instanceof Map) {
            this.passedAbParams = (Map) obj;
        }
        return this.passedAbParams;
    }

    public final boolean isFromProductDetail() {
        String commentEntrance;
        CommentLogParams commentLogParams = this.logParams;
        if (commentLogParams != null) {
            commentEntrance = commentLogParams.getCommentEntrance();
        } else {
            commentEntrance = null;
        }
        return Intrinsics.areEqual(commentEntrance, "product_detail");
    }

    public CommentParams() {
        this(false, null, null, null, null, null, null, null, null, null, null, null, null, false, 0, 0, null, null, null, null, null, null, null);
    }

    public final String LIZ() {
        boolean z;
        String str;
        Map<?, ?> passedAbParams = getPassedAbParams();
        if (passedAbParams != null && !passedAbParams.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            return "0";
        }
        Object obj = passedAbParams.get("ecom_comment_ab_namespace_comment_v2");
        if (!(obj instanceof String) || (str = (String) obj) == null || str.length() == 0) {
            return "0";
        }
        return str;
    }

    public final int getMaxFoldLines() {
        String strLIZ = LIZ();
        if (strLIZ.length() == 0) {
            return 0;
        }
        if (Intrinsics.areEqual(strLIZ, ProfileManager.VERSION) || Intrinsics.areEqual(strLIZ, "2") || Intrinsics.areEqual(strLIZ, "3")) {
            return 3;
        }
        if (!Intrinsics.areEqual(strLIZ, "4") && !Intrinsics.areEqual(strLIZ, "5") && !Intrinsics.areEqual(strLIZ, "6")) {
            return 3;
        }
        return 4;
    }

    public final long getPassedTagVersion() {
        Object obj;
        Long longOrNull;
        Map<String, ? extends Object> map = this.extraParams;
        if (map != null) {
            obj = map.get("tag_version");
        } else {
            obj = null;
        }
        if (obj instanceof Long) {
            return ((Number) obj).longValue();
        }
        if (obj instanceof Double) {
            return (long) ((Number) obj).doubleValue();
        }
        if ((obj instanceof String) && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull((String) obj)) != null) {
            return longOrNull.longValue();
        }
        return 0L;
    }

    public final boolean isTagRevisionPlusExpGroup() {
        String string;
        Map<?, ?> passedAbParams = getPassedAbParams();
        if (passedAbParams == null || passedAbParams.isEmpty()) {
            return false;
        }
        Object obj = passedAbParams.get("comment_impres_show_style");
        if (obj == null || (string = obj.toString()) == null) {
            string = "";
        }
        if (string.length() > 0 && !Intrinsics.areEqual(string, "0")) {
            return true;
        }
        return false;
    }

    public final boolean isTagRevisionPlusStyle3() {
        String string;
        Map<?, ?> passedAbParams = getPassedAbParams();
        if (passedAbParams == null || passedAbParams.isEmpty()) {
            return false;
        }
        Object obj = passedAbParams.get("comment_impres_show_style");
        if (obj == null || (string = obj.toString()) == null) {
            string = "";
        }
        if (Intrinsics.areEqual(string, "3") || Intrinsics.areEqual(string, "4")) {
            return true;
        }
        return false;
    }

    public final Map<?, ?> getPassedCommentCommonAb() {
        String str;
        boolean z;
        Map<?, ?> map = this.passedCommentCommonAb;
        if (map != null) {
            return map;
        }
        Map<?, ?> passedAbParams = getPassedAbParams();
        if (passedAbParams != null) {
            Object obj = passedAbParams.get("comment_common_ab");
            if (obj instanceof String) {
                str = (String) obj;
            } else {
                str = null;
            }
            if (str != null && str.length() != 0) {
                z = false;
            } else {
                z = true;
            }
            if (!z) {
                try {
                    this.passedCommentCommonAb = StringExtensionsKt.LJFF(new JSONObject(str));
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.sh.anc.com4.mo.CommentParams", "getPassedCommentCommonAb", "org/json/JSONException", ProfileManager.VERSION);
                    ECExceptionMonitor.ensureNotReachHere(e);
                }
            }
        }
        return this.passedCommentCommonAb;
    }

    public final void setBottomProductCardInfo(BottomProductCardInfo bottomProductCardInfo) {
        this.bottomProductCardInfo = bottomProductCardInfo;
    }

    public final void setBtmId(String str) {
        this.btmId = str;
    }

    public final void setCommentExtras(CommentExtras commentExtras) {
        this.commentExtras = commentExtras;
    }

    public final void setDataType(int i) {
        this.dataType = i;
    }

    public final void setExtraParams(Map<String, ? extends Object> map) {
        this.extraParams = map;
    }

    public final void setHighlightReplyCid(List<String> list) {
        this.highlightReplyCid = list;
    }

    public final void setMarginBottom(int i) {
        this.marginBottom = i;
    }

    public final void setPageName(String str) {
        this.pageName = str;
    }

    public final void setPageTitle(String str) {
        this.pageTitle = str;
    }

    public final void setReplyCid(Long l) {
        this.replyCid = l;
    }

    public final void setShowOrderStat(int i) {
        this.showOrderStat = i;
    }

    public final void setSourceBtmToken(String str) {
        this.sourceBtmToken = str;
    }

    public final void setStoreComment(boolean z) {
        this.isStoreComment = z;
    }

    public final void setTopCommentIds(List<String> list) {
        this.topCommentIds = list;
    }

    public final void setEnterClickTagItem(StatTagItem statTagItem) {
        Intrinsics.checkNotNullParameter(statTagItem, "<set-?>");
        this.enterClickTagItem = statTagItem;
    }

    public final String getExtraStr(Map<String, ? extends Object> map) {
        String jSONString;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("data_type", Integer.valueOf(this.dataType));
        Map<?, ?> passedAbParams = getPassedAbParams();
        if (passedAbParams == null || (jSONString = ECHybridGsonUtilKt.toJSONString(passedAbParams)) == null) {
            jSONString = "";
        }
        linkedHashMap.put("ab_params", jSONString);
        if (map != null) {
            linkedHashMap.putAll(map);
        }
        return ECHybridGsonUtilKt.toJSONString(linkedHashMap);
    }

    public CommentParams(boolean z, String str, String str2, String str3, String str4, String str5, String str6, String str7, CommentLogParams commentLogParams, CommentExtras commentExtras, Map<String, ? extends Object> map, List<String> list, String str8, boolean z2, int i, int i2, String str9, Map<String, ? extends Object> map2, String str10, Long l, BottomProductCardInfo bottomProductCardInfo, Long l2, List<String> list2) {
        this.isLuban = z;
        this.productId = str;
        this.referKolId = str2;
        this.userId = str3;
        this.authorId = str4;
        this.shopId = str5;
        this.searchId = str6;
        this.businessType = str7;
        this.logParams = commentLogParams;
        this.commentExtras = commentExtras;
        this.baseLogParams = map;
        this.topCommentIds = list;
        this.pageTitle = str8;
        this.isStoreComment = z2;
        this.showOrderStat = i;
        this.dataType = i2;
        this.pageName = str9;
        this.extraParams = map2;
        this.commentPreloadDataJson = str10;
        this.productMinPrice = l;
        this.bottomProductCardInfo = bottomProductCardInfo;
        this.replyCid = l2;
        this.highlightReplyCid = list2;
        this.enterClickTagItem = new StatTagItem(-1L, -1L, "", "", -2L, true, "", 0L);
        this.btmId = "";
    }
}
