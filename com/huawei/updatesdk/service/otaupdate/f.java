package com.huawei.updatesdk.service.otaupdate;

import com.huawei.updatesdk.service.appmgr.bean.ApkUpgradeInfo;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes3.dex */
public class f {
    public static String a = "com.huawei.appmarket";
    public static b b;

    public static class a implements com.huawei.updatesdk.a.b.d.a.a {
        public a() {
        }

        @Override // com.huawei.updatesdk.a.b.d.a.a
        public void a(com.huawei.updatesdk.a.b.d.a.c cVar, com.huawei.updatesdk.a.b.d.a.d dVar) {
        }

        @Override // com.huawei.updatesdk.a.b.d.a.a
        public void b(com.huawei.updatesdk.a.b.d.a.c cVar, com.huawei.updatesdk.a.b.d.a.d dVar) {
            List<ApkUpgradeInfo> list;
            if (!(dVar instanceof com.huawei.updatesdk.service.appmgr.bean.b)) {
                if (f.b != null) {
                    f.b.a(dVar.a());
                    return;
                }
                return;
            }
            com.huawei.updatesdk.service.appmgr.bean.b bVar = (com.huawei.updatesdk.service.appmgr.bean.b) dVar;
            if (dVar.a() != 0 || dVar.c() != 0) {
                if (f.b != null) {
                    f.b.b(dVar.a());
                    return;
                }
                return;
            }
            ArrayList<ApkUpgradeInfo> arrayList = bVar.list_;
            if ((arrayList == null || arrayList.size() == 0) && ((list = bVar.notRcmList_) == null || list.size() == 0)) {
                if (f.b != null) {
                    f.b.a(dVar.a());
                }
            } else {
                ApkUpgradeInfo apkUpgradeInfoB = f.b(bVar.list_);
                if (f.b != null) {
                    f.b.a(apkUpgradeInfoB);
                }
            }
        }
    }

    public static void a(b bVar) {
        b = bVar;
    }

    public static void a(String str) {
        a = str;
        com.huawei.updatesdk.service.d.a.b.a(com.huawei.updatesdk.service.appmgr.bean.a.d(str), new a());
    }

    public static ApkUpgradeInfo b(List<ApkUpgradeInfo> list) {
        if (list == null) {
            return null;
        }
        for (ApkUpgradeInfo apkUpgradeInfo : list) {
            String str = a;
            if (str != null && str.equals(apkUpgradeInfo.getPackage_())) {
                return apkUpgradeInfo;
            }
        }
        return null;
    }
}
