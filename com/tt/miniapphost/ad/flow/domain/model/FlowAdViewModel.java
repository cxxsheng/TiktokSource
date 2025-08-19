package com.tt.miniapphost.ad.flow.domain.model;

import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.base.utils.NativeDimenUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapp.component.nativeview.ParamsProvider;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class FlowAdViewModel {
    public String backgroundColor;
    public String embedId;
    public JSONObject globalProps;
    public boolean hasFixed;
    public boolean hasPosition;
    public boolean hasZIndex;
    public int height;
    public JSONObject initParams;
    public boolean isFixed;
    public boolean isInScrollView;
    public int left;
    public String schemaId;
    public int top;
    public String unitId;
    public int width;
    public int zIndex;

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FlowAdViewModel{unitId='");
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
        sb.append(", zIndex=");
        sb.append(this.zIndex);
        sb.append(", hasZIndex=");
        sb.append(this.hasZIndex);
        sb.append(", isFixed=");
        sb.append(this.isFixed);
        sb.append(", hasFixed=");
        sb.append(this.hasFixed);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public FlowAdViewModel(ParamsProvider paramsProvider) {
        try {
            JSONObject jSONObjectAsJsonObj = paramsProvider.asJsonObj();
            this.schemaId = jSONObjectAsJsonObj.optString("schemaId");
            this.initParams = jSONObjectAsJsonObj.optJSONObject("initialParams");
            this.globalProps = jSONObjectAsJsonObj.optJSONObject("globalProps");
            this.embedId = jSONObjectAsJsonObj.optString("embedId");
            JSONObject jSONObjectOptJSONObject = jSONObjectAsJsonObj.optJSONObject("position");
            this.unitId = jSONObjectAsJsonObj.optString("unitId");
            if (jSONObjectOptJSONObject != null) {
                this.hasPosition = true;
                this.left = NativeDimenUtil.convertRxToPx(jSONObjectOptJSONObject.optInt("left", 0));
                this.top = NativeDimenUtil.convertRxToPx(jSONObjectOptJSONObject.optInt("top", 0));
                this.width = NativeDimenUtil.convertRxToPx(jSONObjectOptJSONObject.optInt("width", 0));
                this.height = NativeDimenUtil.convertRxToPx(jSONObjectOptJSONObject.optInt("height", 0));
            }
            if (jSONObjectAsJsonObj.has("zIndex")) {
                this.hasZIndex = true;
                this.zIndex = jSONObjectAsJsonObj.optInt("zIndex");
            }
            if (jSONObjectAsJsonObj.has("fixed")) {
                this.hasFixed = true;
                this.isFixed = jSONObjectAsJsonObj.optBoolean("fixed");
            }
            this.isInScrollView = jSONObjectAsJsonObj.optBoolean("isInScrollView");
            this.backgroundColor = jSONObjectAsJsonObj.optString("backgroundColor", "#FFFFFF");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.tt.min1.ad.flo.dom.mo.FlowAdViewModel", "<i", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e("FlowAdViewModel", e);
        }
    }

    public boolean update(ParamsProvider paramsProvider) {
        try {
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
            if (!jSONObjectAsJsonObj.has("backgroundColor")) {
                return true;
            }
            this.backgroundColor = jSONObjectAsJsonObj.optString("backgroundColor", "#FFFFFF");
            return true;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.tt.min1.ad.flo.dom.mo.FlowAdViewModel", "u", "java/lang/Throwable", ProfileManager.VERSION);
            BdpLogger.e("FlowAdViewModel", th);
            return false;
        }
    }
}
