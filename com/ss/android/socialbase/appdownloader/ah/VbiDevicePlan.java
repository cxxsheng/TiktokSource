package com.ss.android.socialbase.appdownloader.ah;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.socialbase.appdownloader.util.DecryptUtils;
import com.ss.android.socialbase.downloader.setting.DownloadSetting;
import com.xiaomi.mipush.sdk.Constants;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes35.dex */
public class VbiDevicePlan extends AbsDevicePlan {
    @Override // com.ss.android.socialbase.appdownloader.ah.IAhDevicePlan
    public Intent getJumpIntent() {
        String strOptString = this.mSetting.optString("s");
        String strDecrypt = DecryptUtils.decrypt(this.mSetting.optString("bb"), strOptString);
        if (!TextUtils.isEmpty(strDecrypt) && strDecrypt.split(Constants.ACCEPT_TIME_SEPARATOR_SP).length == 2) {
            String strDecrypt2 = DecryptUtils.decrypt(this.mSetting.optString("bc"), strOptString);
            if (!TextUtils.isEmpty(strDecrypt2) && strDecrypt2.split(Constants.ACCEPT_TIME_SEPARATOR_SP).length == 2) {
                String[] strArrSplit = strDecrypt.split(Constants.ACCEPT_TIME_SEPARATOR_SP);
                String[] strArrSplit2 = strDecrypt2.split(Constants.ACCEPT_TIME_SEPARATOR_SP);
                String strDecrypt3 = DecryptUtils.decrypt(this.mSetting.optString("bd"), strOptString);
                String strDecrypt4 = DecryptUtils.decrypt(this.mSetting.optString("be"), strOptString);
                String strDecrypt5 = DecryptUtils.decrypt(this.mSetting.optString("bf"), strOptString);
                HashMap map = new HashMap();
                map.put(strArrSplit[0], strArrSplit[1]);
                map.put(strArrSplit2[0], strArrSplit2[1]);
                map.put(strDecrypt3, this.mJumpPath);
                Intent intent = new Intent();
                intent.setAction(strDecrypt5);
                StringBuilder sb = StringBuilderCache.get();
                sb.append(strDecrypt4);
                sb.append(getUrlParamsByMap(map));
                intent.setData(Uri.parse(StringBuilderCache.release(sb)));
                intent.addFlags(268468224);
                return intent;
            }
        }
        return null;
    }

    public static String getUrlParamsByMap(Map<String, String> map) {
        if (map == null) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        for (Map.Entry<String, String> entry : map.entrySet()) {
            sb.append(entry.getKey());
            sb.append("=");
            sb.append(URLEncoder.encode(entry.getValue()));
            sb.append("&");
        }
        String string = sb.toString();
        if (string.endsWith("&")) {
            return string.substring(0, string.length() - 1);
        }
        return string;
    }

    public VbiDevicePlan(Context context, DownloadSetting downloadSetting, String str) {
        super(context, downloadSetting, str);
    }
}
