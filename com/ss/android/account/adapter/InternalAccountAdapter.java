package com.ss.android.account.adapter;

import X.AbstractC2395131Iii;
import X.C0VYC;
import android.content.Context;
import com.bytedance.sdk.account.impl.BDAccountManagerAdapter;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes50.dex */
public class InternalAccountAdapter {
    public static void init(Context context) {
        BDAccountManagerAdapter.init();
        Map<String, Object> map = AbstractC2395131Iii.LIZ;
        ((HashMap) map).put("weixin", new Object() { // from class: X.1Iix
        });
        ((HashMap) map).put("qzone_sns", new Object() { // from class: X.1Iit
        });
        ((HashMap) map).put("sina_weibo", new Object() { // from class: X.1Iiw
        });
        ((HashMap) map).put("aweme", new Object() { // from class: X.1Iir
        });
        ((HashMap) map).put("toutiao", new Object() { // from class: X.1Iiv
        });
        ((HashMap) map).put("aweme_v2", new Object() { // from class: X.1Iir
        });
        ((HashMap) map).put("toutiao_v2", new Object() { // from class: X.1Iiv
        });
        ((HashMap) map).put("taptap", new Object() { // from class: X.1Iiu
        });
        ((HashMap) map).put("live_stream", new Object() { // from class: X.1Iis
        });
        ((HashMap) map).put("video_article", new Object() { // from class: X.1Iiy
        });
        ((HashMap) map).put("cn_internet_id_auth", new Object() { // from class: X.1Iiq
        });
        C0VYC.LIZ("InternalAccountAdapter", "call init");
    }
}
