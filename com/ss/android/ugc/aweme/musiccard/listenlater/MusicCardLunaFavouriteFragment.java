package com.ss.android.ugc.aweme.musiccard.listenlater;

import X.AbstractC2194971Aoe;
import X.C12PS;
import X.C1900440zRf;
import X.C2194871AoU;
import X.C2196151AqY;
import X.C2196531ArA;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProviders;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.apibean.SongListInfo;
import com.ss.android.ugc.aweme.dsp.luna.EnterMiniMethod;
import com.ss.android.ugc.aweme.dsp.luna.GuideUseLunaScene;
import com.ss.android.ugc.aweme.dsp.luna.MusicCardExtensionDialogContext;
import com.ss.android.ugc.aweme.miniluna.playlist.MiniLunaQueueName;
import com.ss.android.ugc.aweme.musiccard.MusicCardPlaylistPage;
import com.ss.android.ugc.aweme.musiccard.basedialog.BaseMusicCardPlaylistFragment;
import com.ss.android.ugc.aweme.musiccard.basedialog.BaseMusicCardPlaylistViewModel;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS877S0100000_46;

/* loaded from: classes42.dex */
public final class MusicCardLunaFavouriteFragment extends BaseMusicCardPlaylistFragment {
    public static final C2196151AqY Companion = new C2196151AqY();
    public final Lazy backgroundListener$delegate;
    public final C2196531ArA eventParams;
    public final MiniLunaQueueName queueName = MiniLunaQueueName.FAVORITE_TRACK_PLAYLIST;
    public final GuideUseLunaScene diversionScene = GuideUseLunaScene.MUSIC_CARD_PLAYLIST_LUNA_FAVOURITE;

    @Override // com.ss.android.ugc.aweme.musiccard.basedialog.BaseMusicCardPlaylistFragment, com.ss.android.ugc.aweme.musiccard.basedialog.BaseMusicCardExtensionDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/musiccard/listenlater/MusicCardLunaFavouriteFragment";
    }

    @Override // com.ss.android.ugc.aweme.musiccard.basedialog.BaseMusicCardPlaylistFragment, com.ss.android.ugc.aweme.musiccard.basedialog.BaseMusicCardExtensionDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "MusicCardLunaFavouriteFragment";
    }

    @Override // com.ss.android.ugc.aweme.musiccard.basedialog.BaseMusicCardExtensionDialogFragment
    public int layoutId() {
        return R.layout.__res_0x7f0d2439;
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
    public C12PS getBackgroundListener() {
        return (C12PS) this.backgroundListener$delegate.getValue();
    }

    @Override // com.ss.android.ugc.aweme.musiccard.basedialog.BaseMusicCardExtensionDialogFragment
    public String getPlayerTitle() {
        BaseMusicCardPlaylistViewModel baseMusicCardPlaylistViewModel;
        SongListInfo songListInfo;
        String title;
        AbstractC2194971Aoe viewModel = getViewModel();
        if (!(viewModel instanceof C2194871AoU) || (baseMusicCardPlaylistViewModel = (BaseMusicCardPlaylistViewModel) viewModel) == null || (songListInfo = baseMusicCardPlaylistViewModel.o) == null || (title = songListInfo.getTitle()) == null) {
            return C1900440zRf.LJFF(R.string.__res_0x7f1156f2);
        }
        return title;
    }

    public final String getPlaylistId() {
        BaseMusicCardPlaylistViewModel baseMusicCardPlaylistViewModel;
        SongListInfo songListInfo;
        AbstractC2194971Aoe viewModel = getViewModel();
        if (!(viewModel instanceof BaseMusicCardPlaylistViewModel) || (baseMusicCardPlaylistViewModel = (BaseMusicCardPlaylistViewModel) viewModel) == null || (songListInfo = baseMusicCardPlaylistViewModel.o) == null) {
            return null;
        }
        return songListInfo.getId();
    }

    @Override // com.ss.android.ugc.aweme.musiccard.basedialog.BaseMusicCardExtensionDialogFragment
    public void initViewModel() {
        String str;
        ViewModel viewModel = ViewModelProviders.of(this).get((Class<ViewModel>) C2194871AoU.class);
        C2194871AoU c2194871AoU = (C2194871AoU) viewModel;
        MusicCardExtensionDialogContext pageContext = getPageContext();
        if (pageContext != null) {
            str = pageContext.c;
        } else {
            str = null;
        }
        c2194871AoU.w = str;
        setViewModel((AbstractC2194971Aoe) viewModel);
    }

    public MusicCardLunaFavouriteFragment() {
        String page = MusicCardPlaylistPage.PAGE_FEED_LIKE_POP.getPage();
        EnterMiniMethod.Companion.getClass();
        this.eventParams = new C2196531ArA(page, EnterMiniMethod.FEED_LIKE_POP);
        this.backgroundListener$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 928));
    }

    @Override // com.ss.android.ugc.aweme.musiccard.basedialog.BaseMusicCardPlaylistFragment, com.ss.android.ugc.aweme.musiccard.basedialog.BaseMusicCardExtensionDialogFragment
    public void onDiversion(boolean z) {
        C2196151AqY c2196151AqY = Companion;
        String playlistId = getPlaylistId();
        MusicCardExtensionDialogContext pageContext = getPageContext();
        c2196151AqY.getClass();
        C2196151AqY.LIZ(playlistId, pageContext, z);
    }
}
