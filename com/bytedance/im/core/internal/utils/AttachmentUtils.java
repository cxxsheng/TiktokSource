package com.bytedance.im.core.internal.utils;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.mi.MultiInstanceBaseObject;
import com.bytedance.im.core.model.Attachment;
import com.bytedance.im.core.model.Message;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes37.dex */
public class AttachmentUtils extends MultiInstanceBaseObject {
    public AttachmentUtils(IMSdkContext iMSdkContext) {
        super(iMSdkContext);
    }

    public final Message g3(Message message) {
        JSONObject jSONObjectOptJSONObject;
        if (!TextUtils.isEmpty(message.getContent())) {
            ArrayList arrayList = new ArrayList();
            try {
                jSONObjectOptJSONObject = new JSONObject(message.getContent()).optJSONObject("__files");
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.i.co.in.ut.att", "extatt4fcon2", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            if (jSONObjectOptJSONObject == null) {
                return message;
            }
            Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
            int i = 0;
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                JSONObject jSONObject = JSONObjectProtectorUtils.getJSONObject(jSONObjectOptJSONObject, next);
                Attachment attachment = new Attachment();
                attachment.setMsgUuid(message.getUuid());
                attachment.setDisplayType(next);
                attachment.setLength(jSONObject.optLong("length"));
                attachment.setHash(jSONObject.optString("md5"));
                attachment.setMimeType(jSONObject.optString("mime"));
                attachment.setRemoteUrl(jSONObject.optString("remoteURL"));
                attachment.setType(jSONObject.optString("type"));
                attachment.setIndex(i);
                attachment.setStatus(1);
                ConvertUtils convertUtils = getConvertUtils();
                JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("ext");
                convertUtils.getClass();
                attachment.setExt(ConvertUtils.r3(jSONObjectOptJSONObject2));
                arrayList.add(attachment);
                i++;
            }
            if (!arrayList.isEmpty()) {
                message.setAttachments(arrayList);
            }
        }
        return message;
    }

    public final Message h3(Message message) {
        JSONObject jSONObject;
        if (message != null && message.getAttachments() != null && !message.getAttachments().isEmpty()) {
            JSONObject jSONObject2 = new JSONObject();
            for (Attachment attachment : message.getAttachments()) {
                if (!TextUtils.isEmpty(attachment.getDisplayType())) {
                    try {
                        JSONObject jSONObject3 = new JSONObject();
                        jSONObject3.put("length", attachment.getLength());
                        jSONObject3.put("md5", attachment.getHash());
                        jSONObject3.put("mime", attachment.getMimeType());
                        jSONObject3.put("remoteURL", attachment.getRemoteUrl());
                        jSONObject3.put("displayType", attachment.getDisplayType());
                        jSONObject3.put("type", attachment.getType());
                        ConvertUtils convertUtils = getConvertUtils();
                        Map<String, String> ext = attachment.getExt();
                        convertUtils.getClass();
                        jSONObject3.put("ext", ConvertUtils.t3(ext));
                        jSONObject2.put(attachment.getDisplayType(), jSONObject3);
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.b.i.co.in.ut.att", "meratt4int7con2", "org/json/JSONException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                }
            }
            try {
                if (TextUtils.isEmpty(message.getContent())) {
                    jSONObject = new JSONObject();
                } else {
                    jSONObject = new JSONObject(message.getContent());
                }
                jSONObject.put("__files", jSONObject2);
                message.setContent(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                return message;
            } catch (JSONException e2) {
                CatcherTrace.reportThrowable(e2, "c.b.i.co.in.ut.att", "meratt4int7con2", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
            }
        }
        return message;
    }
}
