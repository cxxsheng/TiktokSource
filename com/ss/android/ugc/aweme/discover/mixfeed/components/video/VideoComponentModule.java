package com.ss.android.ugc.aweme.discover.mixfeed.components.video;

import X.C864500Xoz;
import X.C864570Xp6;
import X.C866660XsT;
import X.InterfaceC864530Xp2;
import X.InterfaceC864550Xp4;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.mixfeed.components.quick.BaseSearchComponentModule;
import com.ss.android.ugc.aweme.discover.mixfeed.components.video.photo.PhotoAlbumModule;
import com.ss.android.ugc.aweme.discover.mixfeed.components.video.presenter.VideoAlignPositionPresenter;
import com.ss.android.ugc.aweme.discover.mixfeed.components.video.presenter.VideoContainerSizePresenter;
import com.ss.android.ugc.aweme.discover.mixfeed.components.video.presenter.VideoCoverPresenter;
import com.ss.android.ugc.aweme.discover.mixfeed.components.video.presenter.VideoEnterDetailPresenter;
import com.ss.android.ugc.aweme.discover.mixfeed.components.video.presenter.VideoMobPlayEventPresenter;
import com.ss.android.ugc.aweme.discover.mixfeed.components.video.presenter.VideoMobSearchResultEventPresenter;
import com.ss.android.ugc.aweme.discover.mixfeed.components.video.presenter.VideoPlayPresenter;
import com.ss.android.ugc.aweme.discover.mixfeed.components.video.presenter.VideoPressPresenter;
import com.ss.android.ugc.aweme.discover.mixfeed.components.video.presenter.VideoRoundCornerPresenter;
import com.ss.android.ugc.aweme.discover.mixfeed.components.video.presenter.VideoVisibilityPresenter;
import com.ss.android.ugc.aweme.discover.mixfeed.components.video.progress.VideoProgressModule;
import com.ss.android.ugc.aweme.kiwi.presenter.QGroupPresenter2;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class VideoComponentModule<S> extends BaseSearchComponentModule<S, C866660XsT> {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "VideoComponentModule";
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.components.quick.BaseSearchComponentModule, com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final List<QUIModule> subModules() {
        return CollectionsKt__CollectionsKt.listOf((Object[]) new BaseSearchComponentModule[]{new PhotoAlbumModule(this.i, LJJIII()), new VideoProgressModule(this.i, LJJIII())});
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        InterfaceC864550Xp4<S, C866660XsT> interfaceC864550Xp4LJJIII = LJJIII();
        QGroupPresenter2 qGroupPresenter2 = new QGroupPresenter2();
        qGroupPresenter2.add(new VideoCoverPresenter(interfaceC864550Xp4LJJIII));
        qGroupPresenter2.add(new VideoPlayPresenter(interfaceC864550Xp4LJJIII));
        qGroupPresenter2.add(new VideoContainerSizePresenter(interfaceC864550Xp4LJJIII));
        qGroupPresenter2.add(new VideoRoundCornerPresenter(interfaceC864550Xp4LJJIII));
        qGroupPresenter2.add(new VideoAlignPositionPresenter(interfaceC864550Xp4LJJIII));
        qGroupPresenter2.add(new VideoPressPresenter(interfaceC864550Xp4LJJIII));
        qGroupPresenter2.add(new VideoEnterDetailPresenter(interfaceC864550Xp4LJJIII));
        qGroupPresenter2.add(new VideoMobSearchResultEventPresenter(interfaceC864550Xp4LJJIII));
        qGroupPresenter2.add(new VideoMobPlayEventPresenter(interfaceC864550Xp4LJJIII));
        qGroupPresenter2.add(new VideoVisibilityPresenter(interfaceC864550Xp4LJJIII));
        qGroupPresenter2.add(new C864570Xp6(interfaceC864550Xp4LJJIII, (InterfaceC864530Xp2) this.k.getValue()));
        return qGroupPresenter2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoComponentModule(C864500Xoz bizProcessor) {
        super(bizProcessor, null, R.id.i88, null, 58);
        Intrinsics.checkNotNullParameter(bizProcessor, "bizProcessor");
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d2f88, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
