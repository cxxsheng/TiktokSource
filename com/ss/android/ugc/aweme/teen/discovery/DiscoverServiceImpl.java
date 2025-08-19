package com.ss.android.ugc.aweme.teen.discovery;

import X.AnonymousClass0171;
import X.C1305620jyH;
import X.InterfaceC1306350jzS;
import Y.AConsumerS115S0100000_28;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.teen.discovery.adapter.TeenAlbumViewHolder;
import com.ss.android.ugc.aweme.teen.discovery.api.ChannelListApi;
import com.ss.android.ugc.aweme.teen.discovery.api.IDiscoverService;
import com.ss.android.ugc.aweme.teen.discovery.api.ITeenAlbumViewHolder;
import com.ss.android.ugc.aweme.teen.discovery.api.RecentWatchApi;
import com.ss.android.ugc.aweme.teen.discovery.ui.TeenDiscoveryFragment;
import io.reactivex.schedulers.Schedulers;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.AFLambdaS386S0000000_28;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class DiscoverServiceImpl implements IDiscoverService {
    public static volatile DiscoverServiceImpl LIZIZ;
    public boolean LIZ = true;

    public static DiscoverServiceImpl LIZ() {
        if (LIZIZ == null) {
            synchronized (DiscoverServiceImpl.class) {
                if (LIZIZ == null) {
                    LIZIZ = new DiscoverServiceImpl();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.teen.discovery.api.IDiscoverService
    public final Class<? extends Fragment> provideDiscoverFragmentClass() {
        return TeenDiscoveryFragment.class;
    }

    @Override // com.ss.android.ugc.aweme.teen.discovery.api.IDiscoverService
    public final void tryPreloadDiscoverData() {
        if (AnonymousClass0171.LIZ && this.LIZ) {
            this.LIZ = false;
            Object value = ChannelListApi.LIZIZ.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            ((ChannelListApi.IChannelListApi) value).getChannelListV2(C1305620jyH.LIZIZ.getAge()).subscribeOn(Schedulers.io()).subscribe(new AConsumerS115S0100000_28((Function1) AFLambdaS386S0000000_28.get$arr$(165), 110), new AConsumerS115S0100000_28((Function1) AFLambdaS383S0000000_25.get$arr$(565), 110));
            Object value2 = RecentWatchApi.LIZIZ.getValue();
            Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
            ((RecentWatchApi.IRecentWatchApi) value2).getRecentWatch().subscribeOn(Schedulers.io()).subscribe(new AConsumerS115S0100000_28((Function1) AFLambdaS386S0000000_28.get$arr$(166), 110), new AConsumerS115S0100000_28((Function1) AFLambdaS383S0000000_25.get$arr$(566), 110));
        }
    }

    @Override // com.ss.android.ugc.aweme.teen.discovery.api.IDiscoverService
    public final ITeenAlbumViewHolder provideTeenAlbumViewHolder(Context context, Function1<? super String, Boolean> isItemHaveRunGif, InterfaceC1306350jzS fragmentContext, boolean z) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(isItemHaveRunGif, "isItemHaveRunGif");
        Intrinsics.checkNotNullParameter(fragmentContext, "fragmentContext");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d360c, null, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new TeenAlbumViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, isItemHaveRunGif, fragmentContext, z);
    }
}
