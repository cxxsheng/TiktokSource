package com.ss.android.ugc.aweme.share;

import X.AbstractC1082920eB5;
import X.InterfaceC1094210eTI;
import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.refactor.douyin.share.improve.channel.SyncToBeautyMeChannel;
import com.ss.android.ugc.aweme.share.improve.strategy.LinkShareChannel;
import com.ss.android.ugc.aweme.sharer.IntentChannel;
import com.ss.android.ugc.aweme.sharer.ext.InstagramChannel;
import com.ss.android.ugc.aweme.sharer.ext.WechatChannel;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;

/* loaded from: classes18.dex */
public interface AllSceneShareChannelService {
    InterfaceC1094210eTI LIZ(int i, Aweme aweme, SharePackage sharePackage, String str);

    LinkShareChannel LIZIZ(WechatChannel wechatChannel, AbstractC1082920eB5 abstractC1082920eB5, String str);

    InterfaceC1094210eTI LIZJ(AbstractC1082920eB5 abstractC1082920eB5, String str);

    InterfaceC1094210eTI LIZLLL(AbstractC1082920eB5 abstractC1082920eB5, String str);

    InterfaceC1094210eTI LJ(AbstractC1082920eB5 abstractC1082920eB5, String str);

    InterfaceC1094210eTI LJFF(int i, Aweme aweme, SharePackage sharePackage, String str);

    VideoOutWrapChannel LJI(Activity activity, InstagramChannel instagramChannel, SharePackage sharePackage, Aweme aweme, String str);

    InterfaceC1094210eTI LJII(AbstractC1082920eB5 abstractC1082920eB5, String str);

    InterfaceC1094210eTI LJIIIIZZ(AbstractC1082920eB5 abstractC1082920eB5, String str);

    InterfaceC1094210eTI LJIIIZ(int i, Aweme aweme, SharePackage sharePackage, String str);

    LinkOutWrapChannel LJIIJ(IntentChannel intentChannel, int i, SharePackage sharePackage, String str);

    InterfaceC1094210eTI LJIIJJI(Activity activity, Aweme aweme, SharePackage sharePackage, String str, int i);

    InterfaceC1094210eTI LJIIL(boolean z, String str, SharePackage sharePackage, Aweme aweme, int i);

    SyncToBeautyMeChannel LJIILIIL(AbstractC1082920eB5 abstractC1082920eB5);

    InterfaceC1094210eTI LJIILJJIL(FragmentActivity fragmentActivity, AbstractC1082920eB5 abstractC1082920eB5, String str);

    InterfaceC1094210eTI LJIILL(int i, Aweme aweme, SharePackage sharePackage, String str);
}
