package com.ss.android.ugc.aweme.wallet;

import X.C2249061Cth;
import X.C818910Vxe;
import android.content.Context;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.sdk.IWalletMainProxy;

/* loaded from: classes44.dex */
public class WalletMainProxy implements IWalletMainProxy {
    public static volatile WalletMainProxy singletonServiceImplInstanceOfSPI;

    public static WalletMainProxy createNewServiceImplInstanceForSPI() {
        if (singletonServiceImplInstanceOfSPI == null) {
            synchronized (WalletMainProxy.class) {
                if (singletonServiceImplInstanceOfSPI == null) {
                    singletonServiceImplInstanceOfSPI = new WalletMainProxy();
                }
            }
        }
        return singletonServiceImplInstanceOfSPI;
    }

    public int getDiamondType() {
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.sdk.IWalletMainProxy
    public String getHost() {
        return "aweme.snssdk.com";
    }

    public String getIapKey() {
        return "";
    }

    public boolean enableShoppingTotal() {
        return C818910Vxe.LIZ.LJ().getCache().booleanValue();
    }

    public static IWalletMainProxy createIWalletMainProxybyMonsterPlugin(boolean z) {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IWalletMainProxy.class, z);
        if (serviceFromMap != null) {
            return (IWalletMainProxy) serviceFromMap;
        }
        return createNewServiceImplInstanceForSPI();
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0042  */
    @Override // com.ss.android.ugc.aweme.sdk.IWalletMainProxy
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.String getSchema(java.lang.String r4) {
        /*
            r3 = this;
            X.1CXe r1 = X.C2236101CXd.LIZ
            java.lang.String r0 = ""
            if (r1 != 0) goto L19
            com.ss.android.ugc.aweme.app.SharePrefCache r1 = com.ss.android.ugc.aweme.app.SharePrefCache.inst()
            android.content.SharedPreferences r1 = r1.getSharePref()
            java.lang.String r0 = r1.getString(r4, r0)
        L12:
            boolean r1 = android.text.TextUtils.isEmpty(r0)
            if (r1 != 0) goto L6b
            return r0
        L19:
            java.lang.String r1 = "page_charge"
            boolean r1 = android.text.TextUtils.equals(r4, r1)
            if (r1 == 0) goto L42
            X.1CXe r2 = X.C2236101CXd.LIZ
            java.lang.String r1 = r2.LIZ
            boolean r1 = android.text.TextUtils.isEmpty(r1)
            if (r1 == 0) goto L3f
            r1 = r0
        L2c:
            boolean r1 = android.text.TextUtils.isEmpty(r1)
            if (r1 != 0) goto L42
            X.1CXe r2 = X.C2236101CXd.LIZ
            java.lang.String r1 = r2.LIZ
            boolean r1 = android.text.TextUtils.isEmpty(r1)
            if (r1 != 0) goto L12
            java.lang.String r0 = r2.LIZ
            goto L12
        L3f:
            java.lang.String r1 = r2.LIZ
            goto L2c
        L42:
            java.lang.String r1 = "page_index"
            boolean r1 = android.text.TextUtils.equals(r4, r1)
            if (r1 == 0) goto L12
            X.1CXe r2 = X.C2236101CXd.LIZ
            java.lang.String r1 = r2.LIZIZ
            boolean r1 = android.text.TextUtils.isEmpty(r1)
            if (r1 == 0) goto L68
            r1 = r0
        L55:
            boolean r1 = android.text.TextUtils.isEmpty(r1)
            if (r1 != 0) goto L12
            X.1CXe r2 = X.C2236101CXd.LIZ
            java.lang.String r1 = r2.LIZIZ
            boolean r1 = android.text.TextUtils.isEmpty(r1)
            if (r1 != 0) goto L12
            java.lang.String r0 = r2.LIZIZ
            goto L12
        L68:
            java.lang.String r1 = r2.LIZIZ
            goto L55
        L6b:
            java.lang.String r0 = "aweme://webview/?url=https%3A%2F%2Fwallet.snssdk.com%2Fdouyin%2Fpay%3Fhide_nav_bar%3D1"
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.wallet.WalletMainProxy.getSchema(java.lang.String):java.lang.String");
    }

    @Override // com.ss.android.ugc.aweme.sdk.IWalletMainProxy
    public void openSchema(Context context, String str) {
        C2249061Cth.LIZLLL();
        C2249061Cth.LJFF.LJIIIZ(str);
    }
}
