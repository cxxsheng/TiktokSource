package com.ss.android.ugc.aweme.musiccard.album;

import X.AbstractC2194971Aoe;
import X.C03GS;
import X.C12PS;
import X.C12Y1;
import X.C1900440zRf;
import X.C1EDQ;
import X.C21618819cN;
import X.C21618919cO;
import X.C2189241AfP;
import X.C2194581Ao1;
import X.C2194881AoV;
import X.C2195261Ap7;
import X.C2196161AqZ;
import X.C2196391Aqw;
import X.C2196491Ar6;
import X.C2196531ArA;
import X.C2199171AvQ;
import X.C840610WrY;
import X.C963250b44;
import Y.ACListenerS40S0100000_2;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.dux.panel.DuxBasicPanel;
import com.bytedance.dux.panel.header.BasicPanelDefaultHeader;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.abtest.bean.DownloadComplianceKeysButtonTextChange;
import com.ss.android.ugc.aweme.dsp.luna.EnterMiniMethod;
import com.ss.android.ugc.aweme.dsp.luna.GuideUseLunaScene;
import com.ss.android.ugc.aweme.dsp.luna.MusicCardExtensionDialogContext;
import com.ss.android.ugc.aweme.dsp.luna.event.DirectToLunaClickArea;
import com.ss.android.ugc.aweme.dsp.playpage.widget.MDErrorView;
import com.ss.android.ugc.aweme.miniluna.idl.album.NetAlbum;
import com.ss.android.ugc.aweme.miniluna.idl.artist.NetArtistLink;
import com.ss.android.ugc.aweme.miniluna.idl.artist.NetMyArtistState;
import com.ss.android.ugc.aweme.miniluna.idl.media.Track;
import com.ss.android.ugc.aweme.miniluna.idl.user.UserBrief;
import com.ss.android.ugc.aweme.miniluna.playlist.MiniLunaQueueName;
import com.ss.android.ugc.aweme.musiccard.MusicCardPlaylistPage;
import com.ss.android.ugc.aweme.musiccard.basedialog.BaseMusicCardExtensionDialogFragment;
import com.ss.android.ugc.aweme.musiccard.basedialog.data.MusicCardExtensionDialogItemType;
import com.ss.android.ugc.aweme.musiclist.IMusicListPlayerController;
import com.ss.android.ugc.aweme.profile.model.FollowStatus;
import com.ss.android.ugc.aweme.ui.DspLargeFontUtils;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.ALambdaS930S0100000_46;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes42.dex */
public final class MusicCardAlbumFragment extends BaseMusicCardExtensionDialogFragment {
    public static final C2196391Aqw Companion = new C2196391Aqw();
    public final Lazy backgroundListener$delegate;
    public final GuideUseLunaScene diversionScene = C2199171AvQ.LIZ(GuideUseLunaScene.MUSIC_CARD_ALBUM);
    public final C2196531ArA eventParams;
    public String maskColor;
    public C21618819cN multiArtistContentView;
    public DuxBasicPanel multiArtistPanel;
    public String openAlbumId;

    @Override // com.ss.android.ugc.aweme.musiccard.basedialog.BaseMusicCardExtensionDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/musiccard/album/MusicCardAlbumFragment";
    }

    @Override // com.ss.android.ugc.aweme.musiccard.basedialog.BaseMusicCardExtensionDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "MusicCardAlbumFragment";
    }

    @Override // com.ss.android.ugc.aweme.musiccard.basedialog.BaseMusicCardExtensionDialogFragment
    public GuideUseLunaScene getDiversionScene() {
        return this.diversionScene;
    }

    @Override // com.ss.android.ugc.aweme.musiccard.basedialog.BaseMusicCardExtensionDialogFragment
    public C2196531ArA getEventParams() {
        return this.eventParams;
    }

    @Override // com.ss.android.ugc.aweme.musiccard.basedialog.BaseMusicCardExtensionDialogFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        EventBusWrapper.unregister(this);
    }

    @Override // com.ss.android.ugc.aweme.musiccard.basedialog.BaseMusicCardExtensionDialogFragment
    public C12PS getBackgroundListener() {
        return (C12PS) this.backgroundListener$delegate.getValue();
    }

    private final void initGradientMaskView() {
        showGradientMaskView(new int[]{C963250b44.LIZ(this.maskColor, "#EDFEF6"), 0});
    }

    @Override // com.ss.android.ugc.aweme.musiccard.basedialog.BaseMusicCardExtensionDialogFragment
    public String getPlayerTitle() {
        C2194881AoV c2194881AoV;
        NetAlbum netAlbum;
        String name;
        AbstractC2194971Aoe viewModel = getViewModel();
        if (!(viewModel instanceof C2194881AoV) || (c2194881AoV = (C2194881AoV) viewModel) == null || (netAlbum = c2194881AoV.p) == null || (name = netAlbum.getName()) == null) {
            return C1900440zRf.LJFF(R.string.__res_0x7f115fa7);
        }
        return name;
    }

    @Override // com.ss.android.ugc.aweme.musiccard.basedialog.BaseMusicCardExtensionDialogFragment
    public void initData() {
        super.initData();
        Bundle arguments = getArguments();
        if (arguments != null) {
            String string = arguments.getString("album_id");
            if (string != null) {
                this.openAlbumId = string;
            }
            String string2 = arguments.getString("mask_color");
            if (string2 != null) {
                this.maskColor = string2;
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.musiccard.basedialog.BaseMusicCardExtensionDialogFragment
    public void initViewModel() {
        ViewModel viewModel = ViewModelProviders.of(this).get((Class<ViewModel>) C2194881AoV.class);
        ((C2194881AoV) viewModel).o = this.openAlbumId;
        setViewModel((AbstractC2194971Aoe) viewModel);
    }

    public MusicCardAlbumFragment() {
        String page = MusicCardPlaylistPage.PAGE_FEED_ALBUM.getPage();
        EnterMiniMethod.Companion.getClass();
        this.eventParams = new C2196531ArA(page, EnterMiniMethod.FEED_LISTEN_ALBUM);
        this.backgroundListener$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 922));
    }

    @Override // com.ss.android.ugc.aweme.musiccard.basedialog.BaseMusicCardExtensionDialogFragment
    public C12Y1 getGuideUseLunaDialogDownLoadButtonConfig() {
        String strLJFF;
        if (DownloadComplianceKeysButtonTextChange.LIZ()) {
            strLJFF = C1900440zRf.LJFF(R.string.__res_0x7f115fa4);
        } else if (DownloadComplianceKeysButtonTextChange.LIZIZ()) {
            strLJFF = C1900440zRf.LJFF(R.string.__res_0x7f115fa5);
        } else {
            strLJFF = C1900440zRf.LJFF(R.string.__res_0x7f115fa3);
        }
        return new C12Y1(strLJFF, strLJFF, 12);
    }

    @Override // com.ss.android.ugc.aweme.musiccard.basedialog.BaseMusicCardExtensionDialogFragment
    public void observeLiveData() {
        C2194881AoV c2194881AoV;
        super.observeLiveData();
        AbstractC2194971Aoe viewModel = getViewModel();
        if ((viewModel instanceof C2194881AoV) && (c2194881AoV = (C2194881AoV) viewModel) != null) {
            c2194881AoV.r.observe(this, new C03GS(new ALambdaS930S0100000_46(this, 667)));
        }
    }

    @Override // com.ss.android.ugc.aweme.musiccard.basedialog.BaseMusicCardExtensionDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        EventBusWrapper.register(this);
    }

    @Override // com.ss.android.ugc.aweme.musiccard.basedialog.BaseMusicCardExtensionDialogFragment
    public void initView(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.initView(view);
        initGradientMaskView();
        adaptForLargeFont(view);
    }

    @Override // com.ss.android.ugc.aweme.musiccard.basedialog.BaseMusicCardExtensionDialogFragment
    public void onDiversion(boolean z) {
        C2196391Aqw c2196391Aqw = Companion;
        String str = this.openAlbumId;
        c2196391Aqw.getClass();
        C2196391Aqw.LIZ(str, z);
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

    @Override // com.ss.android.ugc.aweme.musiccard.basedialog.BaseMusicCardExtensionDialogFragment, X.C05C6
    public void onArtistClick(List<NetArtistLink> artistList) {
        FragmentActivity activity;
        String str;
        Intrinsics.checkNotNullParameter(artistList, "artistList");
        BaseMusicCardExtensionDialogFragment.logDirectToLunaClick$default(this, DirectToLunaClickArea.ARTIST_LIST, null, 2, null);
        if (artistList.isEmpty() || (activity = getActivity()) == null) {
            return;
        }
        if (artistList.size() == 1) {
            NetArtistLink netArtistLink = (NetArtistLink) CollectionsKt___CollectionsKt.firstOrNull((List) artistList);
            if (netArtistLink == null) {
                return;
            }
            C21618919cO c21618919cO = C21618819cN.d;
            MusicCardExtensionDialogContext pageContext = getPageContext();
            if (pageContext == null || (str = pageContext.b) == null) {
                str = "homepage_hot";
            }
            c21618919cO.getClass();
            C21618919cO.LIZ(netArtistLink, activity, str);
            return;
        }
        showMultiArtistPanel(activity, artistList);
    }

    @Subscribe
    public final void onFollowStatusChanged(FollowStatus followStatus) {
        C21618819cN c21618819cN;
        String userId;
        List<NetArtistLink> list;
        Object id;
        if (followStatus != null && (c21618819cN = this.multiArtistContentView) != null && (userId = followStatus.getUserId()) != null && (list = c21618819cN.a) != null) {
            Iterator<T> it = list.iterator();
            while (true) {
                id = null;
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                UserBrief userInfo = ((NetArtistLink) next).getUserInfo();
                if (userInfo != null) {
                    id = userInfo.getId();
                }
                if (Intrinsics.areEqual(id, userId)) {
                    id = next;
                    break;
                }
            }
            NetArtistLink netArtistLink = (NetArtistLink) id;
            if (netArtistLink != null) {
                NetMyArtistState state = netArtistLink.getState();
                if (state != null) {
                    state.setFollowStatus(followStatus.getFollowStatus());
                }
                c21618819cN.c.notifyDataSetChanged();
            }
        }
    }

    public final void handleAlbumDataReceive(List<? extends C2195261Ap7> list) {
        C2194581Ao1 current;
        C2196491Ar6 c2196491Ar6;
        Track track;
        int status;
        RecyclerView recyclerView = getRecyclerView();
        if (recyclerView != null) {
            recyclerView.setVisibility(0);
        }
        LinearLayout diversionArea = getDiversionArea();
        if (diversionArea != null) {
            diversionArea.setVisibility(0);
        }
        C2196161AqZ adapter = getAdapter();
        if (adapter != null) {
            adapter.LLLLZI(list);
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((C2195261Ap7) obj).LIZ == MusicCardExtensionDialogItemType.ITEM_ALBUM_MUSIC) {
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
            if ((objLIZ instanceof C2196491Ar6) && (c2196491Ar6 = (C2196491Ar6) objLIZ) != null && (track = c2196491Ar6.LIZ) != null && (status = track.getStatus()) != 10 && status != 20 && status != 30) {
                fillCoverLunaAnchorScene(track);
                arrayList2.add(track);
            }
        }
        IMusicListPlayerController playerController = getPlayerController();
        if (playerController != null) {
            current = playerController.getCurrent();
        }
        String value = MiniLunaQueueName.FEED_LISTEN_ALBUM.getValue();
        IMusicListPlayerController playerController2 = getPlayerController();
        if (playerController2 != null) {
            playerController2.LJJIFFI(arrayList2, C2189241AfP.LJI, current, value, Boolean.FALSE);
        }
    }

    private final void showMultiArtistPanel(FragmentActivity fragmentActivity, List<NetArtistLink> list) {
        DuxBasicPanel duxBasicPanelBuildMultiArtistPanel = this.multiArtistPanel;
        if (duxBasicPanelBuildMultiArtistPanel == null) {
            duxBasicPanelBuildMultiArtistPanel = buildMultiArtistPanel(fragmentActivity, list);
            this.multiArtistPanel = duxBasicPanelBuildMultiArtistPanel;
        }
        duxBasicPanelBuildMultiArtistPanel.show(fragmentActivity.getSupportFragmentManager(), "MusicCardAlbumFragment");
    }

    private final DuxBasicPanel buildMultiArtistPanel(FragmentActivity fragmentActivity, List<NetArtistLink> list) {
        BasicPanelDefaultHeader basicPanelDefaultHeader = new BasicPanelDefaultHeader(fragmentActivity, null, null, false, false, 30, null);
        basicPanelDefaultHeader.setTitle(C1900440zRf.LJI(R.string.__res_0x7f116036, String.valueOf(list.size())), 8388611);
        basicPanelDefaultHeader.switchToBlackIconStyle();
        basicPanelDefaultHeader.setOnCloseClickListener(new ACListenerS40S0100000_2(this, 3237));
        C21618819cN c21618819cN = new C21618819cN(fragmentActivity);
        this.multiArtistContentView = c21618819cN;
        c21618819cN.setDataList(list);
        c21618819cN.setDialogContext(getPageContext());
        DuxBasicPanel.Builder builder = new DuxBasicPanel.Builder(0, false, false, null, null, false, false, false, null, false, null, null, false, false, null, false, false, null, false, 524287, null);
        builder.header(basicPanelDefaultHeader);
        builder.content(c21618819cN);
        builder.LJIIL = true;
        builder.backgroundDimEnable(true);
        builder.adaptNavBarColor(true, 0);
        builder.isExpandable(true);
        C1EDQ c1edq = new C1EDQ() { // from class: X.03gw
            public final Activity LIZ = AppMonitor.INSTANCE.getCurrentActivity();

            @Override // X.C1EDQ
            public final ObjectAnimator LIZ(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
                if (this.LIZ == null) {
                    return null;
                }
                ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(v, "alpha", 0.97f, 1.0f);
                objectAnimatorOfFloat.setDuration(150L);
                return objectAnimatorOfFloat;
            }

            @Override // X.C1EDQ
            public final ObjectAnimator LIZIZ(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
                if (this.LIZ == null) {
                    return null;
                }
                ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(v, "alpha", 1.0f, 0.97f);
                objectAnimatorOfFloat.setDuration(150L);
                return objectAnimatorOfFloat;
            }
        };
        builder.getClass();
        builder.LJJIFFI = c1edq;
        builder.LIZ(new C840610WrY(basicPanelDefaultHeader, false));
        builder.LJJII = R.style.__res_0x7f1204bd;
        return builder.build();
    }
}
