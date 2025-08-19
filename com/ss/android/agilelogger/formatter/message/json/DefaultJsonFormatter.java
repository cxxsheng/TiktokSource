package com.ss.android.agilelogger.formatter.message.json;

import X.InterfaceC472860IZl;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.formatter.FormatException;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes41.dex */
public class DefaultJsonFormatter implements InterfaceC472860IZl {
    @Override // X.InterfaceC472860IZl
    /* renamed from: format, reason: merged with bridge method [inline-methods] */
    public String LIZ(String str) {
        if (str != null && str.trim().length() != 0) {
            try {
                if (str.startsWith("{")) {
                    return new JSONObject(str).toString(4);
                }
                if (str.startsWith("[")) {
                    return new JSONArray(str).toString(4);
                }
                throw new FormatException("JSON should start with { or [, but found ".concat(str));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.agilelogger.formatter.mes.jso.DefaultJsonFormatter", "for", "java/lang/Exception", ProfileManager.VERSION);
                throw new FormatException("Parse JSON error. JSON string:".concat(str), e);
            }
        }
        throw new FormatException("JSON empty.");
    }
}
