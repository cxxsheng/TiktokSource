package com.bytedance.common.utility.android;

import android.util.Pair;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Lists;
import com.bytedance.common.utility.StringEncryptUtils;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes52.dex */
public final class ContactsUtil {
    public static final Pattern S_TRIM_PATTERN = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("[^+0-9]");

    public static class PhoneContacts {
        public String contactId;
        public String contactName;
        public List<String> phoneNumbers = new ArrayList();

        public PhoneContacts() {
        }

        public JSONObject toJson() throws JSONException {
            if (!StringUtils.isEmpty(this.contactName) && !Lists.isEmpty(this.phoneNumbers) && !StringUtils.isEmpty(this.contactId)) {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("contact_name", this.contactName);
                    jSONObject.put("contact_id", this.contactId);
                    JSONArray jSONArray = new JSONArray();
                    Iterator<String> it = this.phoneNumbers.iterator();
                    while (it.hasNext()) {
                        jSONArray.put(it.next());
                    }
                    jSONObject.put("contact_number", jSONArray);
                    return jSONObject;
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.b.com.uti1.a.ContactsUtil$PhoneContacts", "tj", "org/json/JSONException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    return jSONObject;
                }
            }
            return null;
        }

        public JSONObject toNumberJsonWithEncrypt() throws JSONException {
            if (!StringUtils.isEmpty(this.contactName) && !this.phoneNumbers.isEmpty() && this.phoneNumbers.size() != 0 && !StringUtils.isEmpty(this.contactId)) {
                JSONObject jSONObject = new JSONObject();
                try {
                    JSONArray jSONArray = new JSONArray();
                    Iterator<String> it = this.phoneNumbers.iterator();
                    while (it.hasNext()) {
                        String strEncryptBySHA256 = StringEncryptUtils.encryptBySHA256(it.next());
                        if (!StringUtils.isEmpty(strEncryptBySHA256)) {
                            jSONArray.put(strEncryptBySHA256);
                        }
                    }
                    jSONObject.put("mobiles", jSONArray);
                    return jSONObject;
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.b.com.uti1.a.ContactsUtil$PhoneContacts", "toNumberJsonWithEncrypt", "org/json/JSONException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    return jSONObject;
                }
            }
            return null;
        }

        public PhoneContacts(String str, String str2) {
            this.contactId = str;
            this.contactName = str2;
        }
    }

    public static String filterPhoneNumber(String str, List<Pair<Pattern, String>> list) {
        if (list != null && list.size() != 0 && !StringUtils.isEmpty(str)) {
            String strReplaceAll = S_TRIM_PATTERN.matcher(str).replaceAll("");
            for (Pair<Pattern, String> pair : list) {
                Matcher matcher = ((Pattern) pair.first).matcher(strReplaceAll);
                if (matcher.matches()) {
                    return matcher.replaceAll((String) pair.second);
                }
            }
        }
        return null;
    }
}
