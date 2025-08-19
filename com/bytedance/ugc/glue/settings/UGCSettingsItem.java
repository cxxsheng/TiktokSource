package com.bytedance.ugc.glue.settings;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.UGCTools;
import com.bytedance.ugc.glue.json.UGCJson;
import java.lang.reflect.Type;
import org.json.JSONObject;

/* loaded from: classes52.dex */
public class UGCSettingsItem<T> {
    public final T defaultValue;
    public final String key;
    public String lastString;
    public final Type type;
    public T value;

    public String getKey() {
        return this.key;
    }

    public T getValue() {
        if (!UGCTools.equal("", this.lastString)) {
            this.value = parse("", this.type);
            this.lastString = "";
        }
        T t2 = this.value;
        if (t2 == null) {
            return this.defaultValue;
        }
        return t2;
    }

    public UGCSettingsItem(String str, T t2) {
        this(str, t2, t2.getClass());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public T parse(String str, Type type) {
        T t2 = null;
        if (UGCTools.isEmpty(str)) {
            return null;
        }
        if (type == String.class) {
            return str;
        }
        if (type == JSONObject.class) {
            return (T) UGCJson.jsonObject(str);
        }
        try {
            t2 = (T) UGCJson.fromJson(str, type);
            return t2;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.u.glue.set1.UGCSettingsItem", "pa", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return t2;
        }
    }

    public UGCSettingsItem(String str, T t2, Type type) {
        this.key = str;
        this.defaultValue = t2;
        this.type = type;
    }
}
