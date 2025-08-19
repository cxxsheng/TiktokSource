package com.bytedance.ies.web.jsbridge;

import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public class JsMsg {
    public String LIZ;
    public String LIZIZ;
    public String callback_id;
    public String func;
    public String iFrameUrl;
    public boolean needCallback = true;
    public JSONObject params;
    public String permissionGroup;
    public String type;
    public int version;

    public final String toString() {
        String str;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("JsMsg{type='");
        sb.append(this.type);
        sb.append('\'');
        sb.append(", callback_id='");
        sb.append(this.callback_id);
        sb.append('\'');
        sb.append(", func='");
        sb.append(this.func);
        sb.append('\'');
        sb.append(", params=");
        sb.append(this.params);
        sb.append(", version=");
        sb.append(this.version);
        sb.append(", namespace=");
        sb.append(this.LIZ);
        sb.append(", iFrameUrl=");
        sb.append(this.iFrameUrl);
        sb.append(", safeV1AuthUrl=");
        sb.append(this.LIZIZ);
        sb.append(", permissionGroup=");
        if (TextUtils.isEmpty(this.permissionGroup)) {
            str = "";
        } else {
            str = this.permissionGroup;
        }
        sb.append(str);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }
}
