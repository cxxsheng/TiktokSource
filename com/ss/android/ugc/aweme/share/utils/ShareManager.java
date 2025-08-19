package com.ss.android.ugc.aweme.share.utils;

import X.C20670715nq;
import X.InterfaceC1147480frD;
import android.content.Context;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.setting.ShareItemOrderBean;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes48.dex */
public class ShareManager {
    public static final Map<String, InterfaceC1147480frD> LIZJ;
    public static final ShareManager LIZLLL;
    public List<C20670715nq> LIZ;
    public List<ShareItemOrderBean> LIZIZ;

    public static ShareManager inst() {
        return LIZLLL;
    }

    static {
        HashMap map = new HashMap();
        LIZJ = map;
        map.put("weixin", new InterfaceC1147480frD() { // from class: X.1HMU
            @Override // X.InterfaceC1147480frD
            public final String getDisplayName() {
                return "微信";
            }

            @Override // X.InterfaceC1147480frD
            public final String getPackageName() {
                return "com.tencent.mm";
            }

            @Override // X.InterfaceC1147480frD
            public final String LIZ(Context context) {
                return context.getString(R.string.__res_0x7f11b8a4);
            }
        });
        map.put("weixin_moments", new InterfaceC1147480frD() { // from class: X.1HMT
            @Override // X.InterfaceC1147480frD
            public final String getDisplayName() {
                return "微信朋友圈";
            }

            @Override // X.InterfaceC1147480frD
            public final String getPackageName() {
                return "com.tencent.mm";
            }

            @Override // X.InterfaceC1147480frD
            public final String LIZ(Context context) {
                return context.getString(R.string.__res_0x7f11b8a4);
            }
        });
        map.put("toutiao", new InterfaceC1147480frD() { // from class: X.1HMP
            @Override // X.InterfaceC1147480frD
            public final String getDisplayName() {
                return "今日头条";
            }

            @Override // X.InterfaceC1147480frD
            public final String getPackageName() {
                return "com.ss.android.article.news";
            }

            @Override // X.InterfaceC1147480frD
            public final String LIZ(Context context) {
                return context.getString(R.string.__res_0x7f118d0b);
            }
        });
        map.put("qq", new InterfaceC1147480frD() { // from class: X.1HMQ
            @Override // X.InterfaceC1147480frD
            public final String getDisplayName() {
                return "QQ";
            }

            @Override // X.InterfaceC1147480frD
            public final String getPackageName() {
                return "com.tencent.mobileqq";
            }

            @Override // X.InterfaceC1147480frD
            public final String LIZ(Context context) {
                return context.getString(R.string.__res_0x7f1172b8);
            }
        });
        map.put("qzone", new InterfaceC1147480frD() { // from class: X.1HMR
            @Override // X.InterfaceC1147480frD
            public final String getDisplayName() {
                return "QQ空间";
            }

            @Override // X.InterfaceC1147480frD
            public final String getPackageName() {
                return "com.tencent.mobileqq";
            }

            @Override // X.InterfaceC1147480frD
            public final String LIZ(Context context) {
                return context.getString(R.string.__res_0x7f1172b8);
            }
        });
        map.put("weibo", new InterfaceC1147480frD() { // from class: X.1HMS
            @Override // X.InterfaceC1147480frD
            public final String getDisplayName() {
                return "微博";
            }

            @Override // X.InterfaceC1147480frD
            public final String getPackageName() {
                return "com.sina.weibo";
            }

            @Override // X.InterfaceC1147480frD
            public final String LIZ(Context context) {
                return context.getString(R.string.__res_0x7f11b898);
            }
        });
        LIZLLL = new ShareManager();
    }

    public InterfaceC1147480frD getShareItem(String str) {
        return (InterfaceC1147480frD) ((HashMap) LIZJ).get(str);
    }
}
