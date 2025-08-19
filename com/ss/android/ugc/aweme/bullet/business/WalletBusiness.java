package com.ss.android.ugc.aweme.bullet.business;

import com.ss.android.ugc.aweme.zhima.BulletBusinessService;
import com.ss.android.ugc.aweme.zhima.IBulletBusiness;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class WalletBusiness extends BulletBusinessService.Business {
    public boolean LIZIZ;
    public final String LIZJ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WalletBusiness(IBulletBusiness bulletBusiness) {
        super(bulletBusiness);
        Intrinsics.checkNotNullParameter(bulletBusiness, "bulletBusiness");
        this.LIZJ = "https://wallet.snssdk.com/douyin/withdraw";
    }
}
