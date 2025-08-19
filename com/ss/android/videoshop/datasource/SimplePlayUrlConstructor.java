package com.ss.android.videoshop.datasource;

import X.C19829812bV;
import android.os.Build;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.DigestUtils;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.videoshop.api.IPlayUrlConstructor;
import com.ss.android.videoshop.entity.PlayEntity;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.TreeSet;

/* loaded from: classes35.dex */
public class SimplePlayUrlConstructor implements IPlayUrlConstructor {
    @Override // com.ss.android.videoshop.api.IPlayUrlConstructor
    public String apiForFetcher(PlayEntity playEntity, Map<String, String> map, int i) {
        String strSubstring = "";
        if (playEntity == null) {
            return "";
        }
        String videoId = playEntity.getVideoId();
        long itemId = playEntity.getItemId();
        String category = playEntity.getCategory();
        long adId = playEntity.getAdId();
        String ptoken = playEntity.getPtoken();
        String str = C19829812bV.LIZ;
        if (i != 0) {
            if (i == 1) {
                StringBuilder sb = new StringBuilder();
                sb.append(C19829812bV.LIZIZ);
                sb.append("?action=GetPlayInfo&video_id=");
                sb.append(videoId);
                if (!TextUtils.isEmpty(ptoken)) {
                    sb.append("&ptoken=");
                    sb.append(ptoken);
                }
                strSubstring = sb.toString();
            }
        } else {
            HashMap map2 = new HashMap();
            map2.put("version", ProfileManager.VERSION);
            map2.put("user", "toutiao");
            map2.put(UGCMonitor.TYPE_VIDEO, videoId);
            map2.put("vtype", "mp4");
            String strValueOf = String.valueOf(System.currentTimeMillis() / 1000);
            map2.put("ts", strValueOf);
            TreeSet treeSet = new TreeSet(map2.keySet());
            StringBuilder sb2 = new StringBuilder();
            Iterator it = treeSet.iterator();
            while (it.hasNext()) {
                String str2 = (String) it.next();
                String str3 = (String) map2.get(str2);
                sb2.append(str2);
                sb2.append(str3);
            }
            sb2.append("17601e2231500d8c3389dd5d6afd08de");
            String strMd5Hex = DigestUtils.md5Hex(sb2.toString());
            ArrayList arrayList = new ArrayList();
            arrayList.add(ProfileManager.VERSION);
            arrayList.add("toutiao");
            arrayList.add(strValueOf);
            arrayList.add(strMd5Hex);
            arrayList.add("mp4");
            arrayList.add(videoId);
            sb2.delete(0, sb2.length());
            sb2.append(C19829812bV.LIZ);
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                sb2.append((String) it2.next());
                sb2.append("/");
            }
            strSubstring = sb2.substring(0, sb2.length() - 1);
            if (!StringUtils.isEmpty(strSubstring)) {
                StringBuilder sb3 = new StringBuilder();
                sb3.append(strSubstring);
                sb3.append("?play_type=1");
                if (itemId > 0) {
                    sb3.append("&item_id=");
                    sb3.append(String.valueOf(itemId));
                }
                if (!StringUtils.isEmpty(category)) {
                    sb3.append("&category=");
                    sb3.append(category);
                }
                if (adId > 0) {
                    sb3.append("&ad_id=");
                    sb3.append(String.valueOf(adId));
                }
                strSubstring = sb3.toString();
            }
        }
        if (!TextUtils.isEmpty(strSubstring)) {
            StringBuilder sb4 = new StringBuilder();
            sb4.append(strSubstring);
            if (map != null) {
                for (Map.Entry<String, String> entry : map.entrySet()) {
                    try {
                        sb4.append(String.format("&%s=%s", entry.getKey(), URLEncoder.encode(entry.getValue(), "UTF-8")));
                    } catch (UnsupportedEncodingException e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.videoshop.dat3.vid155", "urwviid", "java/io/UnsupportedEncodingException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                }
            }
            try {
                sb4.append(String.format("&device_type=%s", URLEncoder.encode(Build.MODEL, "UTF-8")));
            } catch (UnsupportedEncodingException e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.videoshop.dat3.vid155", "urwviid", "java/io/UnsupportedEncodingException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
            }
            return sb4.toString();
        }
        return strSubstring;
    }
}
