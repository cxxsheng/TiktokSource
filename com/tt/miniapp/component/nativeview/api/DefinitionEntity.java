package com.tt.miniapp.component.nativeview.api;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapp.video.utils.VideoLogger;
import java.util.Objects;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public class DefinitionEntity {
    public boolean adaptiveBitrate;
    public String defaultDefinition;
    public long duration;
    public String format;
    public boolean hasAdaptiveBitrate;
    public boolean hasDefaultDefinition;
    public boolean hasDuration;
    public boolean hasFormat;
    public JSONArray list;

    public int hashCode() {
        return Objects.hash(this.list, Boolean.valueOf(this.hasDefaultDefinition), this.defaultDefinition, Boolean.valueOf(this.hasAdaptiveBitrate), Boolean.valueOf(this.adaptiveBitrate), Boolean.valueOf(this.hasFormat), this.format, Boolean.valueOf(this.hasDuration), Long.valueOf(this.duration));
    }

    public JSONObject toJSONObject() throws JSONException {
        JSONObject jSONObject;
        try {
            jSONObject = new JSONObject();
        } catch (Exception e) {
            e = e;
            jSONObject = null;
        }
        try {
            JSONArray jSONArray = this.list;
            if (jSONArray != null) {
                jSONObject.put("list", jSONArray);
            }
            if (this.hasDefaultDefinition) {
                jSONObject.put("defaultDefinition", this.defaultDefinition);
            }
            if (this.hasAdaptiveBitrate) {
                jSONObject.put("adaptiveBitrate", this.adaptiveBitrate);
            }
            if (this.hasFormat) {
                jSONObject.put("format", this.format);
            }
            if (this.hasDuration) {
                jSONObject.put("duration", this.duration);
                return jSONObject;
            }
        } catch (Exception e2) {
            e = e2;
            CatcherTrace.reportThrowable(e, "c.tt.m.com3.na.api.DefinitionEntity", "tjsonob", "java/lang/Exception", ProfileManager.VERSION);
            VideoLogger.e("DefinitionEntity", e.getMessage());
            return jSONObject;
        }
        return jSONObject;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("{list=");
        sb.append(this.list);
        sb.append(", hasDefaultDefinition=");
        sb.append(this.hasDefaultDefinition);
        sb.append(", defaultDefinition='");
        sb.append(this.defaultDefinition);
        sb.append('\'');
        sb.append(", hasAdaptiveBitrate=");
        sb.append(this.hasAdaptiveBitrate);
        sb.append(", adaptiveBitrate=");
        sb.append(this.adaptiveBitrate);
        sb.append(", hasFormat=");
        sb.append(this.hasFormat);
        sb.append(", format='");
        sb.append(this.format);
        sb.append('\'');
        sb.append(", hasDuration=");
        sb.append(this.hasDuration);
        sb.append(", duration=");
        sb.append(this.duration);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public boolean equals(Object obj) {
        String string;
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        DefinitionEntity definitionEntity = (DefinitionEntity) obj;
        JSONArray jSONArray = this.list;
        String string2 = "";
        if (jSONArray == null) {
            string = "";
        } else {
            string = jSONArray.toString();
        }
        JSONArray jSONArray2 = definitionEntity.list;
        if (jSONArray2 != null) {
            string2 = jSONArray2.toString();
        }
        if (Objects.equals(string, string2) && this.hasDefaultDefinition == definitionEntity.hasDefaultDefinition && Objects.equals(this.defaultDefinition, definitionEntity.defaultDefinition) && this.hasAdaptiveBitrate == definitionEntity.hasAdaptiveBitrate && this.adaptiveBitrate == definitionEntity.adaptiveBitrate && this.hasFormat == definitionEntity.hasFormat && Objects.equals(this.format, definitionEntity.format) && this.hasDuration == definitionEntity.hasDuration && this.duration == definitionEntity.duration) {
            return true;
        }
        return false;
    }
}
