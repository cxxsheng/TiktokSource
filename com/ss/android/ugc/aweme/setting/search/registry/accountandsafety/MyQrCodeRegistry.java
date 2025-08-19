package com.ss.android.ugc.aweme.setting.search.registry.accountandsafety;

import X.AbstractC776102to;
import X.C808840VhP;

/* loaded from: classes13.dex */
public final class MyQrCodeRegistry extends AbstractC776102to {
    public static volatile MyQrCodeRegistry LIZLLL;
    public final String LIZJ = "my_qr_code";

    public static MyQrCodeRegistry LJI() {
        if (LIZLLL == null) {
            synchronized (MyQrCodeRegistry.class) {
                if (LIZLLL == null) {
                    LIZLLL = new MyQrCodeRegistry();
                }
            }
        }
        return LIZLLL;
    }

    @Override // com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final String getId() {
        return this.LIZJ;
    }

    @Override // com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final String getTitle() {
        return C808840VhP.LIZ("my_qr_code");
    }

    @Override // X.AbstractC776102to, com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final boolean LIZIZ() {
        if (C808840VhP.LIZIZ(this.LIZJ) != SateAccountItemVisibleType.GONE_BY_SETTINGS) {
            return true;
        }
        return false;
    }
}
