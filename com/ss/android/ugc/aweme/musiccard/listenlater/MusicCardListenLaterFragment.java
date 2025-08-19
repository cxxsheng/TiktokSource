package com.ss.android.ugc.aweme.musiccard.listenlater;

import X.AbstractC2194971Aoe;
import X.C12PS;
import X.C1900440zRf;
import X.C2195821Aq1;
import X.C2196271Aqk;
import X.C2196531ArA;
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
public final class MusicCardListenLaterFragment extends BaseMusicCardPlaylistFragment {
    public static final C2196271Aqk Companion = new C2196271Aqk();
    public final C2196531ArA eventParams;
    public final Lazy backgroundListener$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 927));
    public final MiniLunaQueueName queueName = MiniLunaQueueName.LATER_LISTEN_PLAYLIST;
    public final GuideUseLunaScene diversionScene = GuideUseLunaScene.MUSIC_CARD_PLAYLIST_LISTEN_LATER;

    @Override // com.ss.android.ugc.aweme.musiccard.basedialog.BaseMusicCardPlaylistFragment, com.ss.android.ugc.aweme.musiccard.basedialog.BaseMusicCardExtensionDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/musiccard/listenlater/MusicCardListenLaterFragment";
    }

    @Override // com.ss.android.ugc.aweme.musiccard.basedialog.BaseMusicCardPlaylistFragment, com.ss.android.ugc.aweme.musiccard.basedialog.BaseMusicCardExtensionDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "MusicCardListenLaterFragment";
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
    public void initViewModel() {
        setViewModel((AbstractC2194971Aoe) ViewModelProviders.of(this).get(C2195821Aq1.class));
    }

    @Override // com.ss.android.ugc.aweme.musiccard.basedialog.BaseMusicCardExtensionDialogFragment
    public String getPlayerTitle() {
        BaseMusicCardPlaylistViewModel baseMusicCardPlaylistViewModel;
        SongListInfo songListInfo;
        String title;
        AbstractC2194971Aoe viewModel = getViewModel();
        if (!(viewModel instanceof C2195821Aq1) || (baseMusicCardPlaylistViewModel = (BaseMusicCardPlaylistViewModel) viewModel) == null || (songListInfo = baseMusicCardPlaylistViewModel.o) == null || (title = songListInfo.getTitle()) == null) {
            return C1900440zRf.LJFF(R.string.__res_0x7f1156f2);
        }
        return title;
    }

    public MusicCardListenLaterFragment() {
        String page = MusicCardPlaylistPage.PAGE_FEED_LATER_LISTEN_POP.getPage();
        EnterMiniMethod.Companion.getClass();
        this.eventParams = new C2196531ArA(page, EnterMiniMethod.FEED_LATER_LISTEN_POP);
    }

    @Override // com.ss.android.ugc.aweme.musiccard.basedialog.BaseMusicCardPlaylistFragment, com.ss.android.ugc.aweme.musiccard.basedialog.BaseMusicCardExtensionDialogFragment
    public void onDiversion(boolean z) {
        C2196271Aqk c2196271Aqk = Companion;
        MusicCardExtensionDialogContext pageContext = getPageContext();
        c2196271Aqk.getClass();
        C2196271Aqk.LIZ(pageContext, z);
    }
}
