package com.ss.android.ugc.aweme.refactor.douyin.share.improve.pkg;

import X.AbstractC20673315oG;
import android.content.Context;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.familiar.service.BrandService;
import com.ss.android.ugc.aweme.share.improve.channel.PureLogicChannel;
import com.ss.android.ugc.aweme.sharePlatformApi.ChannelKey;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class MicroAppShareToDailyChannel extends PureLogicChannel {
    public static final String a = ChannelKey.miniapp_share_to_daily.getValue();

    @Override // com.ss.android.ugc.aweme.share.improve.channel.PureLogicChannel, X.InterfaceC1094210eTI
    public final int LIZLLL() {
        return R.drawable.__res_0x7f0830a5;
    }

    @Override // X.InterfaceC1094210eTI
    public final boolean LJI(Context context, AbstractC20673315oG content) {
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(context, "context");
        return true;
    }

    @Override // X.InterfaceC1094210eTI
    public final int LJIIJ() {
        return R.drawable.__res_0x7f0830a5;
    }

    @Override // X.InterfaceC1094210eTI
    public final String key() {
        return a;
    }

    @Override // X.InterfaceC1094210eTI
    public final String label() {
        return BrandService.INSTANCE.getString(R.string.__res_0x7f115b6f);
    }
}
