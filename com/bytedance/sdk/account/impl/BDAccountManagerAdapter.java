package com.bytedance.sdk.account.impl;

import X.C810020VjJ;
import X.C810070VjO;
import java.util.ArrayList;
import java.util.Arrays;

/* loaded from: classes13.dex */
public class BDAccountManagerAdapter {
    public static volatile boolean hadInit;

    public static void init() {
        if (hadInit) {
            return;
        }
        synchronized (BDAccountManagerAdapter.class) {
            if (hadInit) {
                return;
            }
            ArrayList arrayList = new ArrayList(Arrays.asList(C810020VjJ.u1));
            arrayList.add(new C810070VjO("weixin"));
            arrayList.add(new C810070VjO("huawei"));
            arrayList.add(new C810070VjO("xiaomi"));
            arrayList.add(new C810070VjO("flyme"));
            arrayList.add(new C810070VjO("qq_weibo"));
            arrayList.add(new C810070VjO("sina_weibo"));
            arrayList.add(new C810070VjO("qzone_sns"));
            arrayList.add(new C810070VjO("toutiao"));
            arrayList.add(new C810070VjO("toutiao_v2"));
            arrayList.add(new C810070VjO("aweme"));
            arrayList.add(new C810070VjO("aweme_v2"));
            arrayList.add(new C810070VjO("live_stream"));
            arrayList.add(new C810070VjO("telecom"));
            arrayList.add(new C810070VjO("renren_sns"));
            arrayList.add(new C810070VjO("kaixin_sns"));
            arrayList.add(new C810070VjO("flipchat"));
            arrayList.add(new C810070VjO("gogokid"));
            arrayList.add(new C810070VjO("cn_internet_id_auth"));
            C810020VjJ.u1 = (C810070VjO[]) arrayList.toArray(new C810070VjO[0]);
            hadInit = true;
        }
    }
}
