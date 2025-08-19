package com.ss.android.ugc.aweme.feed.bottombar.provider;

import X.C0LTH;
import X.C0WV9;
import X.C1080210e6i;
import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.widget.Toast;
import com.GlobalProxyLancet;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.event.MusicEditStatus;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.BottomBarContent;
import com.ss.android.ugc.aweme.feed.model.BottomBarInfo;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.ui.QUIAction;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.services.IMainService;
import com.ss.android.ugc.aweme.services.MainServiceImpl;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes28.dex */
public final class ProfileULikeChangeBackgroundMusicBarProvider implements IBottomBarProvider {
    public static volatile ProfileULikeChangeBackgroundMusicBarProvider d;
    public final Keva a = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("ulike_change_music_bar", 0);
    public Aweme b;
    public Context c;

    public static ProfileULikeChangeBackgroundMusicBarProvider LJIIIZ() {
        if (d == null) {
            synchronized (ProfileULikeChangeBackgroundMusicBarProvider.class) {
                if (d == null) {
                    d = new ProfileULikeChangeBackgroundMusicBarProvider();
                }
            }
        }
        return d;
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider
    public final List<String> LJIILJJIL() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider
    public final boolean LJIJI() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider
    public final String LJIJJLI() {
        return "ulike_replace_music";
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider
    public final boolean LJIIIIZZ() {
        ULikeSyncPhotoEnableEditMusicExp.LIZ.getClass();
        if (!ULikeSyncPhotoEnableEditMusicExp.LIZLLL) {
            return false;
        }
        return C1080210e6i.LIZJ();
    }

    public final String LJIIZILJ() {
        String aid;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ulike_change_music_bar_aweme_enable_");
        Aweme aweme = this.b;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        return StringBuilderCache.release(sb);
    }

    public final String LJIJJ() {
        String aid;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ulike_change_music_bar_show_times_");
        Aweme aweme = this.b;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        return StringBuilderCache.release(sb);
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider
    public final boolean LIZIZ(VideoItemParams videoItemParams) {
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        return true;
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider
    public final HashMap<String, String> LIZJ(VideoItemParams videoItemParams) {
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        return null;
    }

    public final HashMap<String, String> LJ(VideoItemParams videoItemParams) {
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        return null;
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider
    public final BottomBarContent LJI(BottomBarInfo bottomBarInfo) {
        return C1080210e6i.LJ(bottomBarInfo);
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider
    public final boolean LJIILIIL(VideoItemParams videoItemParams) {
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        return false;
    }

    public final HashMap<String, String> LJJII(VideoItemParams videoItemParams) {
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        return null;
    }

    @Subscribe
    public final void onMusicEditStatusChangeEvent(C0LTH event) {
        Intrinsics.checkNotNullParameter(event, "event");
        int i = event.LIZIZ;
        if (i == MusicEditStatus.REFRESH.getValue()) {
            Aweme aweme = this.b;
            if (aweme != null && Intrinsics.areEqual(event.LIZ, aweme.getAid())) {
                this.a.storeBoolean(LJIIZILJ(), false);
                return;
            }
            return;
        }
        if (i != MusicEditStatus.EDITING.getValue()) {
            return;
        }
        Activity activityLIZ = C0WV9.LIZ(this.c);
        if (activityLIZ != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(activityLIZ, activityLIZ.getString(R.string.__res_0x7f110bfd), 0));
        }
        Aweme aweme2 = this.b;
        if (aweme2 == null || !Intrinsics.areEqual(event.LIZ, aweme2.getAid())) {
            return;
        }
        this.a.storeBoolean(LJIIZILJ(), false);
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider
    public final String LJIILL(VideoItemParams videoItemParams, String str) {
        C1080210e6i.LJI(str, videoItemParams);
        return str;
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider
    public final boolean LJIIJ(BottomBarInfo bottomBarInfo, VideoItemParams videoItemParams) {
        C1080210e6i.LIZ(videoItemParams, bottomBarInfo);
        return true;
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider
    public final BottomBarContent LJIIL(View view, BottomBarInfo bottomBarInfo) {
        return C1080210e6i.LIZLLL(view, bottomBarInfo);
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider
    public final void LJIJ(View view, VideoItemParams videoItemParams) {
        Intrinsics.checkNotNullParameter(view, "view");
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider
    public final int LJIL(int i, VideoItemParams videoItemParams) {
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        return i;
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider
    public final void LJJIFFI(View view, VideoItemParams videoItemParams) {
        Intrinsics.checkNotNullParameter(view, "view");
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider
    public final HashMap LIZ(BottomBarInfo bottomBarInfo, VideoItemParams videoItemParams) {
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        LJJII(videoItemParams);
        return null;
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider
    public final HashMap LJIILLIIL(BottomBarInfo bottomBarInfo, VideoItemParams videoItemParams) {
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        LJ(videoItemParams);
        return null;
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider
    public final void LIZLLL(VideoItemParams videoItemParams, View view, BottomBarInfo bottomBarInfo) {
        C1080210e6i.LJIIJJI(videoItemParams, view);
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider
    public final void LJJ(VideoItemParams videoItemParams, View view, BottomBarInfo bottomBarInfo) {
        C1080210e6i.LJIIL(videoItemParams, view);
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider
    public final void LJJI(ArrayList<QUIModule> arrayList, QModel qModel, QUIAction qUIAction) {
        C1080210e6i.LJFF(arrayList, qUIAction);
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider
    public final HashMap<String, String> LJII(VideoItemParams videoItemParams, Aweme aweme, int i) {
        C1080210e6i.LIZIZ(videoItemParams, aweme);
        return null;
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider
    public final void LJFF(VideoItemParams videoItemParams, View bar, BottomBarInfo barInfo) {
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        Intrinsics.checkNotNullParameter(bar, "bar");
        Intrinsics.checkNotNullParameter(barInfo, "barInfo");
        C1080210e6i.LJIIJ(videoItemParams, bar, barInfo);
        EventBusWrapper.unregister(this);
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider
    public final boolean onBarClick(VideoItemParams videoItemParams, View bar, BottomBarInfo barInfo) {
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        Intrinsics.checkNotNullParameter(bar, "bar");
        Intrinsics.checkNotNullParameter(barInfo, "barInfo");
        IMainService iMainServiceCreateIMainServicebyMonsterPlugin = MainServiceImpl.createIMainServicebyMonsterPlugin(false);
        Aweme aweme = videoItemParams.getAweme();
        Context context = bar.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        iMainServiceCreateIMainServicebyMonsterPlugin.changeBanMusic(aweme, IMExtensionsKt.LIZ(context), true, "ulike_sync_post");
        return true;
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider
    public final void onBarShow(VideoItemParams videoItemParams, View bar, BottomBarInfo barInfo) {
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        Intrinsics.checkNotNullParameter(bar, "bar");
        Intrinsics.checkNotNullParameter(barInfo, "barInfo");
        EventBusWrapper.register(this);
        this.a.storeInt(LJIJJ(), this.a.getInt(LJIJJ(), 1) + 1);
        C1080210e6i.LJIIIZ(videoItemParams, bar, barInfo);
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider
    public final void LJIIJJI(VideoItemParams videoItemParams, View bar, BottomBarInfo barInfo) {
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        Intrinsics.checkNotNullParameter(bar, "bar");
        Intrinsics.checkNotNullParameter(barInfo, "barInfo");
        C1080210e6i.LJII(videoItemParams, bar, barInfo);
        this.b = videoItemParams.getAweme();
        this.c = bar.getContext();
        if (this.b == null) {
            bar.setVisibility(8);
            return;
        }
        int i = this.a.getInt(LJIJJ(), 1);
        boolean z = this.a.getBoolean(LJIIZILJ(), true);
        ULikeSyncPhotoEnableEditMusicExp.LIZ.getClass();
        if (i <= ULikeSyncPhotoEnableEditMusicExp.LJ && z) {
            return;
        }
        bar.setVisibility(8);
    }
}
