package com.ss.android.ugc.aweme.musiccard.basedialog;

import X.AbstractC2194971Aoe;
import X.C12Y1;
import X.C1900440zRf;
import X.C2189241AfP;
import X.C2194301AnZ;
import X.C2194581Ao1;
import X.C2194731AoG;
import X.C2195261Ap7;
import X.C2196161AqZ;
import X.C510320Jt5;
import android.view.View;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.apibean.miniluna.idl.IPlayable;
import com.ss.android.ugc.aweme.dsp.common.api.bean.dsp.CopyrightStatus;
import com.ss.android.ugc.aweme.dsp.luna.GuideUseLunaScene;
import com.ss.android.ugc.aweme.dsp.playerservice.datasource.MDLunaDataSource;
import com.ss.android.ugc.aweme.miniluna.idl.media.Track;
import com.ss.android.ugc.aweme.miniluna.idl.media.TrackPlayable;
import com.ss.android.ugc.aweme.miniluna.playlist.MiniLunaQueueName;
import com.ss.android.ugc.aweme.musiccard.basedialog.data.MusicCardExtensionDialogItemType;
import com.ss.android.ugc.aweme.musiclist.IMusicListPlayerController;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.ALambdaS930S0100000_46;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public abstract class BaseMusicCardPlaylistFragment extends BaseMusicCardExtensionDialogFragment {
    public final MusicCardExtensionDialogItemType songItemType = MusicCardExtensionDialogItemType.ITEM_PLAYLIST_MUSIC;

    @Override // com.ss.android.ugc.aweme.musiccard.basedialog.BaseMusicCardExtensionDialogFragment
    public abstract /* synthetic */ GuideUseLunaScene getDiversionScene();

    public abstract MiniLunaQueueName getQueueName();

    @Override // com.ss.android.ugc.aweme.musiccard.basedialog.BaseMusicCardExtensionDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/musiccard/basedialog/BaseMusicCardPlaylistFragment";
    }

    @Override // com.ss.android.ugc.aweme.musiccard.basedialog.BaseMusicCardExtensionDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "BaseMusicCardPlaylistFragment";
    }

    @Override // com.ss.android.ugc.aweme.musiccard.basedialog.BaseMusicCardExtensionDialogFragment
    public abstract /* synthetic */ void onDiversion(boolean z);

    public MusicCardExtensionDialogItemType getSongItemType() {
        return this.songItemType;
    }

    @Override // com.ss.android.ugc.aweme.musiccard.basedialog.BaseMusicCardExtensionDialogFragment
    public C12Y1 getGuideUseLunaDialogDownLoadButtonConfig() {
        return new C12Y1(C1900440zRf.LJFF(R.string.__res_0x7f115fae), C1900440zRf.LJFF(R.string.__res_0x7f115fae), 12);
    }

    @Override // com.ss.android.ugc.aweme.musiccard.basedialog.BaseMusicCardExtensionDialogFragment
    public void observeLiveData() {
        BaseMusicCardPlaylistViewModel baseMusicCardPlaylistViewModel;
        super.observeLiveData();
        AbstractC2194971Aoe viewModel = getViewModel();
        if ((viewModel instanceof BaseMusicCardPlaylistViewModel) && (baseMusicCardPlaylistViewModel = (BaseMusicCardPlaylistViewModel) viewModel) != null) {
            baseMusicCardPlaylistViewModel.s.observe(this, new C510320Jt5(new ALambdaS930S0100000_46(this, 678)));
        }
    }

    public final void fillCoverLunaAnchorScene(MDLunaDataSource mDLunaDataSource) {
        TrackPlayable trackPlayable;
        Track track;
        Intrinsics.checkNotNullParameter(mDLunaDataSource, "<this>");
        IPlayable lunaOriginData = mDLunaDataSource.getLunaOriginData();
        if ((lunaOriginData instanceof TrackPlayable) && (trackPlayable = (TrackPlayable) lunaOriginData) != null && (track = trackPlayable.getTrack()) != null) {
            fillCoverLunaAnchorScene(track);
        }
    }

    public void updateUICheckFakeData(boolean z) {
        if (z) {
            LinearLayout diversionArea = getDiversionArea();
            if (diversionArea != null) {
                diversionArea.setVisibility(4);
            }
            View diversionAreaPlaceholder = getDiversionAreaPlaceholder();
            if (diversionAreaPlaceholder != null) {
                diversionAreaPlaceholder.setVisibility(0);
            }
            C2196161AqZ adapter = getAdapter();
            if (adapter != null) {
                adapter.setShowFooter(false);
                return;
            }
            return;
        }
        LinearLayout diversionArea2 = getDiversionArea();
        if (diversionArea2 != null) {
            diversionArea2.setVisibility(0);
        }
        View diversionAreaPlaceholder2 = getDiversionAreaPlaceholder();
        if (diversionAreaPlaceholder2 != null) {
            diversionAreaPlaceholder2.setVisibility(8);
        }
        C2196161AqZ adapter2 = getAdapter();
        if (adapter2 == null) {
            return;
        }
        adapter2.setShowFooter(true);
    }

    public final void handlePlaylistDataReceive(C2194301AnZ c2194301AnZ) {
        C2194581Ao1 current;
        C2194731AoG c2194731AoG;
        MDLunaDataSource mDLunaDataSource;
        CopyrightStatus copyrightStatus;
        RecyclerView recyclerView = getRecyclerView();
        if (recyclerView != null) {
            recyclerView.setVisibility(0);
        }
        updateUICheckFakeData(c2194301AnZ.LIZJ);
        List<C2195261Ap7> list = c2194301AnZ.LIZ;
        onDatalistSendToRV(list, c2194301AnZ.LIZJ);
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((C2195261Ap7) obj).LIZ == getSongItemType()) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (true) {
            current = null;
            if (!it.hasNext()) {
                break;
            }
            Object objLIZ = ((C2195261Ap7) it.next()).LIZ();
            if ((objLIZ instanceof C2194731AoG) && (c2194731AoG = (C2194731AoG) objLIZ) != null && (mDLunaDataSource = c2194731AoG.LIZ) != null && (copyrightStatus = mDLunaDataSource.LJIJ) != null && copyrightStatus.canPlay()) {
                fillCoverLunaAnchorScene(mDLunaDataSource);
                arrayList2.add(mDLunaDataSource);
            }
        }
        IMusicListPlayerController playerController = getPlayerController();
        if (playerController != null) {
            current = playerController.getCurrent();
        }
        IMusicListPlayerController playerController2 = getPlayerController();
        if (playerController2 != null) {
            C2189241AfP c2189241AfP = C2189241AfP.LIZJ;
            playerController2.LJJIFFI(arrayList2, C2189241AfP.LJI, current, getQueueName().getValue(), Boolean.valueOf(c2194301AnZ.LIZIZ));
        }
    }

    public void onDatalistSendToRV(List<? extends C2195261Ap7> dataList, boolean z) {
        Intrinsics.checkNotNullParameter(dataList, "dataList");
        C2196161AqZ adapter = getAdapter();
        if (adapter != null) {
            adapter.LLLLZI(dataList);
        }
    }
}
