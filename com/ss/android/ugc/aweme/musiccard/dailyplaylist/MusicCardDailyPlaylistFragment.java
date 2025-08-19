package com.ss.android.ugc.aweme.musiccard.dailyplaylist;

import X.AbstractC2194971Aoe;
import X.C12PS;
import X.C12Y1;
import X.C1900440zRf;
import X.C2196291Aqm;
import X.C2196531ArA;
import X.C963250b44;
import Y.ASListenerS15S0200000_46;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.abtest.bean.DownloadComplianceKeysButtonTextChange;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.dsp.luna.EnterMiniMethod;
import com.ss.android.ugc.aweme.dsp.luna.GuideUseLunaScene;
import com.ss.android.ugc.aweme.dsp.luna.MusicCardExtensionDialogContext;
import com.ss.android.ugc.aweme.dsp.playpage.widget.MDErrorView;
import com.ss.android.ugc.aweme.external.ShowFeedDiversionBottomBarScene;
import com.ss.android.ugc.aweme.miniluna.idl.media.NetMedia;
import com.ss.android.ugc.aweme.miniluna.idl.media.NetMediaType;
import com.ss.android.ugc.aweme.miniluna.playlist.MiniLunaQueueName;
import com.ss.android.ugc.aweme.musiccard.MusicCardPlaylistPage;
import com.ss.android.ugc.aweme.musiccard.basedialog.BaseMusicCardPlaylistFragment;
import com.ss.android.ugc.aweme.musiccard.basedialog.data.MusicCardExtensionDialogItemType;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.aweme.ui.DspLargeFontUtils;
import com.ss.android.ugc.aweme.userservice.api.UserNameUtils;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class MusicCardDailyPlaylistFragment extends BaseMusicCardPlaylistFragment {
    public static final C2196291Aqm Companion = new C2196291Aqm();
    public final Lazy backgroundListener$delegate;
    public final C2196531ArA eventParams;
    public final Lazy scrollMobListener$delegate;
    public MusicCardDailyPlaylistInfo playlistInfo = new MusicCardDailyPlaylistInfo(null, null, null, null, null, NitaOptAB.OPEN_ALL);
    public final ShowFeedDiversionBottomBarScene showFeedDiversionBottomBarScene = ShowFeedDiversionBottomBarScene.DAILY_PLAYLIST;
    public final MusicCardExtensionDialogItemType songItemType = MusicCardExtensionDialogItemType.ITEM_DAILY_PLAYLIST_MUSIC;
    public final MiniLunaQueueName queueName = MiniLunaQueueName.FEED_TODAY_PLAYLIST;
    public final GuideUseLunaScene diversionScene = GuideUseLunaScene.MUSIC_CARD_DAILY_PLAYLIST;

    @Override // com.ss.android.ugc.aweme.musiccard.basedialog.BaseMusicCardPlaylistFragment, com.ss.android.ugc.aweme.musiccard.basedialog.BaseMusicCardExtensionDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/musiccard/dailyplaylist/MusicCardDailyPlaylistFragment";
    }

    @Override // com.ss.android.ugc.aweme.musiccard.basedialog.BaseMusicCardPlaylistFragment, com.ss.android.ugc.aweme.musiccard.basedialog.BaseMusicCardExtensionDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "MusicCardDailyPlaylistFragment";
    }

    @Override // com.ss.android.ugc.aweme.musiccard.basedialog.BaseMusicCardPlaylistFragment, com.ss.android.ugc.aweme.musiccard.basedialog.BaseMusicCardExtensionDialogFragment
    public GuideUseLunaScene getDiversionScene() {
        return this.diversionScene;
    }

    @Override // com.ss.android.ugc.aweme.musiccard.basedialog.BaseMusicCardExtensionDialogFragment
    public C2196531ArA getEventParams() {
        return this.eventParams;
    }

    @Override // com.ss.android.ugc.aweme.musiccard.basedialog.BaseMusicCardPlaylistFragment
    public MiniLunaQueueName getQueueName() {
        return this.queueName;
    }

    @Override // com.ss.android.ugc.aweme.musiccard.basedialog.BaseMusicCardExtensionDialogFragment
    public ShowFeedDiversionBottomBarScene getShowFeedDiversionBottomBarScene() {
        return this.showFeedDiversionBottomBarScene;
    }

    @Override // com.ss.android.ugc.aweme.musiccard.basedialog.BaseMusicCardPlaylistFragment
    public MusicCardExtensionDialogItemType getSongItemType() {
        return this.songItemType;
    }

    private final ASListenerS15S0200000_46 getScrollMobListener() {
        return (ASListenerS15S0200000_46) this.scrollMobListener$delegate.getValue();
    }

    private final void initScrollMobListener() {
        RecyclerView recyclerView = getRecyclerView();
        if (recyclerView != null) {
            recyclerView.setOnScrollListener(getScrollMobListener());
        }
    }

    @Override // com.ss.android.ugc.aweme.musiccard.basedialog.BaseMusicCardExtensionDialogFragment
    public C12PS getBackgroundListener() {
        return (C12PS) this.backgroundListener$delegate.getValue();
    }

    @Override // com.ss.android.ugc.aweme.musiccard.basedialog.BaseMusicCardExtensionDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        RecyclerView recyclerView = getRecyclerView();
        if (recyclerView != null) {
            recyclerView.setOnScrollListener(null);
        }
        super.onDestroyView();
    }

    public static final String getPlayerTitle$getDefaultName() {
        return C1900440zRf.LJI(R.string.__res_0x7f116813, C1900440zRf.LJFF(R.string.__res_0x7f1156f1));
    }

    private final void initGradientMaskView() {
        showGradientMaskView(new int[]{C963250b44.LIZ(this.playlistInfo.b, "#EDFEF6"), 0});
    }

    @Override // com.ss.android.ugc.aweme.musiccard.basedialog.BaseMusicCardExtensionDialogFragment
    public void initData() {
        MusicCardDailyPlaylistInfo musicCardDailyPlaylistInfo;
        super.initData();
        Bundle arguments = getArguments();
        if (arguments != null && (musicCardDailyPlaylistInfo = (MusicCardDailyPlaylistInfo) arguments.getParcelable("playlist_info")) != null) {
            this.playlistInfo = musicCardDailyPlaylistInfo;
        }
    }

    @Override // com.ss.android.ugc.aweme.musiccard.basedialog.BaseMusicCardExtensionDialogFragment
    public String getPlayerTitle() {
        String strLJI;
        User curUser = AccountProxyService.userService().getCurUser();
        if (curUser == null) {
            return getPlayerTitle$getDefaultName();
        }
        String strLIZIZ = UserNameUtils.LIZIZ(curUser, "");
        if (strLIZIZ.length() <= 0 || (strLJI = C1900440zRf.LJI(R.string.__res_0x7f116813, strLIZIZ)) == null) {
            return getPlayerTitle$getDefaultName();
        }
        return strLJI;
    }

    @Override // com.ss.android.ugc.aweme.musiccard.basedialog.BaseMusicCardExtensionDialogFragment
    public void initViewModel() {
        String str;
        ViewModel viewModel = ViewModelProviders.of(this).get((Class<ViewModel>) MusicCardDailyPlaylistViewModel.class);
        MusicCardDailyPlaylistViewModel musicCardDailyPlaylistViewModel = (MusicCardDailyPlaylistViewModel) viewModel;
        musicCardDailyPlaylistViewModel.w = this.playlistInfo;
        MusicCardExtensionDialogContext pageContext = getPageContext();
        if (pageContext != null && (str = pageContext.c) != null && str.length() > 0) {
            musicCardDailyPlaylistViewModel.u = CollectionsKt__CollectionsJVMKt.listOf(new NetMedia(str, NetMediaType.TRACK));
        }
        setViewModel((AbstractC2194971Aoe) viewModel);
    }

    public MusicCardDailyPlaylistFragment() {
        String page = MusicCardPlaylistPage.PAGE_FEED_TODAY_PLAYLIST.getPage();
        EnterMiniMethod.Companion.getClass();
        this.eventParams = new C2196531ArA(page, EnterMiniMethod.FEED_TODAY_PLAYLIST);
        this.backgroundListener$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 925));
        this.scrollMobListener$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 926));
    }

    @Override // com.ss.android.ugc.aweme.musiccard.basedialog.BaseMusicCardPlaylistFragment, com.ss.android.ugc.aweme.musiccard.basedialog.BaseMusicCardExtensionDialogFragment
    public C12Y1 getGuideUseLunaDialogDownLoadButtonConfig() {
        if (DownloadComplianceKeysButtonTextChange.LIZ()) {
            return new C12Y1(C1900440zRf.LJFF(R.string.__res_0x7f115fa9), C1900440zRf.LJFF(R.string.__res_0x7f115fa9), 12);
        }
        if (DownloadComplianceKeysButtonTextChange.LIZIZ()) {
            return new C12Y1(C1900440zRf.LJFF(R.string.__res_0x7f115faa), C1900440zRf.LJFF(R.string.__res_0x7f115faa), 12);
        }
        return new C12Y1(C1900440zRf.LJFF(R.string.__res_0x7f115fa8), C1900440zRf.LJFF(R.string.__res_0x7f115fa8), 12);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:29:0x005b  */
    @Override // com.ss.android.ugc.aweme.musiccard.basedialog.BaseMusicCardExtensionDialogFragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.util.List<java.lang.String> getTrackIdList() {
        /*
            r6 = this;
            X.1Aoe r1 = r6.getViewModel()
            boolean r0 = r1 instanceof com.ss.android.ugc.aweme.musiccard.dailyplaylist.MusicCardDailyPlaylistViewModel
            r5 = 0
            if (r0 == 0) goto L5b
            com.ss.android.ugc.aweme.musiccard.basedialog.BaseMusicCardPlaylistViewModel r1 = (com.ss.android.ugc.aweme.musiccard.basedialog.BaseMusicCardPlaylistViewModel) r1
            if (r1 == 0) goto L5b
            androidx.lifecycle.MutableLiveData r0 = r1.s
            if (r0 == 0) goto L5b
            java.lang.Object r0 = r0.getValue()
            X.1AnZ r0 = (X.C2194301AnZ) r0
            if (r0 == 0) goto L5b
            java.util.List<X.1Ap7> r0 = r0.LIZ
            if (r0 == 0) goto L5b
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            java.util.Iterator r4 = r0.iterator()
        L26:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto L52
            java.lang.Object r2 = r4.next()
            X.1Ap7 r2 = (X.C2195261Ap7) r2
            com.ss.android.ugc.aweme.musiccard.basedialog.data.MusicCardExtensionDialogItemType r1 = r2.LIZ
            com.ss.android.ugc.aweme.musiccard.basedialog.data.MusicCardExtensionDialogItemType r0 = com.ss.android.ugc.aweme.musiccard.basedialog.data.MusicCardExtensionDialogItemType.ITEM_DAILY_PLAYLIST_MUSIC
            if (r1 != r0) goto L26
            java.lang.Object r1 = r2.LIZ()
            boolean r0 = r1 instanceof X.C2194731AoG
            if (r0 == 0) goto L26
            X.1AoG r1 = (X.C2194731AoG) r1
            if (r1 == 0) goto L26
            com.ss.android.ugc.aweme.dsp.playerservice.datasource.MDLunaDataSource r0 = r1.LIZ
            if (r0 == 0) goto L26
            java.lang.String r0 = r0.getId()
            if (r0 == 0) goto L26
            r3.add(r0)
            goto L26
        L52:
            boolean r0 = r3.isEmpty()
            r0 = r0 ^ 1
            if (r0 == 0) goto L5b
            goto L5c
        L5b:
            r3 = r5
        L5c:
            int r1 = com.ss.android.ugc.aweme.feed.plato.business.music.card.viewHolder.MusicCardConfig.LIZ()
            if (r3 == 0) goto L71
            int r0 = r3.size()
            int r0 = r0 + (-1)
            int r1 = kotlin.ranges.RangesKt.coerceAtMost(r0, r1)
            r0 = 0
            java.util.List r5 = r3.subList(r0, r1)
        L71:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.musiccard.dailyplaylist.MusicCardDailyPlaylistFragment.getTrackIdList():java.util.List");
    }

    private final void adaptForLargeFont(View view) {
        ViewGroup viewGroup;
        if ((view instanceof ViewGroup) && (viewGroup = (ViewGroup) view) != null) {
            Lazy lazy = DspLargeFontUtils.LIZ;
            DspLargeFontUtils.LIZ(viewGroup, getComplianceView());
        }
        MDErrorView errorView = getErrorView();
        if (errorView != null) {
            errorView.LIZ();
        }
    }

    @Override // com.ss.android.ugc.aweme.musiccard.basedialog.BaseMusicCardExtensionDialogFragment
    public void initView(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.initView(view);
        initGradientMaskView();
        initScrollMobListener();
        adaptForLargeFont(view);
    }

    @Override // com.ss.android.ugc.aweme.musiccard.basedialog.BaseMusicCardPlaylistFragment, com.ss.android.ugc.aweme.musiccard.basedialog.BaseMusicCardExtensionDialogFragment
    public void onDiversion(boolean z) {
        C2196291Aqm c2196291Aqm = Companion;
        List<String> trackIdList = getTrackIdList();
        MusicCardExtensionDialogContext pageContext = getPageContext();
        c2196291Aqm.getClass();
        C2196291Aqm.LIZ(trackIdList, pageContext, z);
    }
}
