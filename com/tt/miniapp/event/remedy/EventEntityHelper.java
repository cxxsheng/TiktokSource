package com.tt.miniapp.event.remedy;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.bdp.bdpbase.util.CharacterUtils;
import com.bytedance.memoryx.StringBuilderCache;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class EventEntityHelper {
    public static String getSaveVal(EventEntity eventEntity) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(eventEntity.eventData);
    }

    public static String getEventNameFromSaveKey(String str) {
        if (TextUtils.isEmpty(str)) {
            return CharacterUtils.empty();
        }
        String[] strArrSplit = str.split("@");
        if (strArrSplit.length != 2) {
            return CharacterUtils.empty();
        }
        return strArrSplit[0];
    }

    public static String getSaveKey(String str, EventEntity eventEntity) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(eventEntity.eventName);
        sb.append("@");
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(str);
        sb2.append(eventEntity.uniqueKey);
        sb.append(CharacterUtils.md5Hex(StringBuilderCache.release(sb2)));
        return StringBuilderCache.release(sb);
    }

    public static String getUniqueKey(String str, JSONObject jSONObject) {
        if (TextUtils.isEmpty(str)) {
            return CharacterUtils.empty();
        }
        if (!"mp_page_load_start".equals(str) && !"mp_page_load_result".equals(str)) {
            return CharacterUtils.empty();
        }
        return jSONObject.optString("page_path", CharacterUtils.empty());
    }
}
