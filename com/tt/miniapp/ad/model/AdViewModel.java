package com.tt.miniapp.ad.model;

import android.text.TextUtils;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.base.utils.NativeDimenUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapp.component.nativeview.ParamsProvider;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public class AdViewModel {
    public int adIntervals;
    public int bannerType;
    public int correctedHeight;
    public int correctedWidth;
    public List<Feed> feedList;
    public boolean hasFixed;
    public boolean hasPosition;
    public boolean hasZIndex;
    public int height;
    public boolean isFixed;
    public boolean isHide;
    public boolean isInScrollView;
    public int left;
    public int top;
    public String unitId;
    public int width;
    public int zIndex;

    public static class Feed {
        public float scale;
        public String type;
    }

    public boolean isPangleBanner() {
        if (this.bannerType == 1) {
            return true;
        }
        return false;
    }

    public String getType() {
        if (isFeed()) {
            return "feed";
        }
        return "banner";
    }

    public boolean isFeed() {
        List<Feed> list = this.feedList;
        if (list != null && list.size() > 0) {
            return true;
        }
        return false;
    }

    public boolean isValid() {
        return !TextUtils.isEmpty(this.unitId);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AdViewModel{unitId='");
        sb.append(this.unitId);
        sb.append('\'');
        sb.append(", hasPosition=");
        sb.append(this.hasPosition);
        sb.append(", left=");
        sb.append(this.left);
        sb.append(", top=");
        sb.append(this.top);
        sb.append(", width=");
        sb.append(this.width);
        sb.append(", height=");
        sb.append(this.height);
        sb.append(", isHide=");
        sb.append(this.isHide);
        sb.append(", zIndex=");
        sb.append(this.zIndex);
        sb.append(", hasZIndex=");
        sb.append(this.hasZIndex);
        sb.append(", isFixed=");
        sb.append(this.isFixed);
        sb.append(", hasFixed=");
        sb.append(this.hasFixed);
        sb.append(", adIntervals=");
        sb.append(this.adIntervals);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    private List<Feed> parseFeedList(JSONObject jSONObject) {
        if (jSONObject != null && jSONObject.has("feedList")) {
            try {
                JSONArray jSONArray = JSONObjectProtectorUtils.getJSONArray(jSONObject, "feedList");
                ArrayList arrayList = new ArrayList();
                int length = jSONArray.length();
                for (int i = 0; i < length; i++) {
                    JSONObject jSONObject2 = JSONArrayProtectorUtils.getJSONObject(jSONArray, i);
                    Feed feed = new Feed();
                    feed.type = jSONObject2.optString("type");
                    feed.scale = (float) jSONObject2.optDouble("scale", 1.0d);
                    arrayList.add(feed);
                }
                return arrayList;
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.tt.m.ad.mo.adv7", "pafeli", "org/json/JSONException", ProfileManager.VERSION);
            }
        }
        return null;
    }

    public boolean update(ParamsProvider paramsProvider) {
        JSONObject jSONObjectAsJsonObj = paramsProvider.asJsonObj();
        JSONObject jSONObjectOptJSONObject = jSONObjectAsJsonObj.optJSONObject("position");
        if (jSONObjectOptJSONObject != null) {
            if (jSONObjectOptJSONObject.has("left")) {
                this.left = NativeDimenUtil.convertRxToPx(jSONObjectOptJSONObject.optInt("left"));
            }
            if (jSONObjectOptJSONObject.has("top")) {
                this.top = NativeDimenUtil.convertRxToPx(jSONObjectOptJSONObject.optInt("top"));
            }
        } else {
            this.hasPosition = false;
        }
        this.isHide = jSONObjectAsJsonObj.optBoolean("hide", this.isHide);
        if (jSONObjectAsJsonObj.has("zIndex")) {
            this.hasZIndex = true;
            this.zIndex = jSONObjectAsJsonObj.optInt("zIndex");
        } else {
            this.hasZIndex = false;
        }
        if (jSONObjectAsJsonObj.has("fixed")) {
            this.hasFixed = true;
            this.isFixed = jSONObjectAsJsonObj.optBoolean("fixed");
        } else {
            this.hasFixed = false;
        }
        if (jSONObjectAsJsonObj.has("isInScrollView")) {
            this.isInScrollView = jSONObjectAsJsonObj.optBoolean("isInScrollView");
        }
        return true;
    }

    public AdViewModel(ParamsProvider paramsProvider) {
        try {
            JSONObject jSONObjectAsJsonObj = paramsProvider.asJsonObj();
            this.bannerType = jSONObjectAsJsonObj.optInt("bannerType");
            this.unitId = jSONObjectAsJsonObj.optString("unitId");
            if (jSONObjectAsJsonObj.optJSONObject("position") != null) {
                this.hasPosition = true;
                this.left = NativeDimenUtil.convertRxToPx(r8.optInt("left", 0));
                this.top = NativeDimenUtil.convertRxToPx(r8.optInt("top", 0));
                this.width = NativeDimenUtil.convertRxToPx(r8.optInt("width", 0));
                this.height = NativeDimenUtil.convertRxToPx(r8.optInt("height", 0));
            }
            this.isHide = jSONObjectAsJsonObj.optBoolean("hide");
            if (jSONObjectAsJsonObj.has("hidden")) {
                this.isHide = jSONObjectAsJsonObj.optBoolean("hidden");
            }
            if (jSONObjectAsJsonObj.has("zIndex")) {
                this.hasZIndex = true;
                this.zIndex = jSONObjectAsJsonObj.optInt("zIndex");
            }
            if (jSONObjectAsJsonObj.has("fixed")) {
                this.hasFixed = true;
                this.isFixed = jSONObjectAsJsonObj.optBoolean("fixed");
            }
            this.adIntervals = jSONObjectAsJsonObj.optInt("adIntervals");
            this.isInScrollView = jSONObjectAsJsonObj.optBoolean("isInScrollView");
            this.feedList = parseFeedList(jSONObjectAsJsonObj);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.ad.mo.adv7", "<i", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e("AdViewModel", e);
        }
    }
}
