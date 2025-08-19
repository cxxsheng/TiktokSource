package com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.desclayermaskv2;

import X.C0G0D;
import X.C1025120cfr;
import X.C1229520hzX;
import X.C1229530hzY;
import X.C1230400i0x;
import X.C1230410i0y;
import X.C1230660i1N;
import X.C1230680i1P;
import X.C1230700i1R;
import X.C1230720i1T;
import X.C1311590k7u;
import X.C1667410tNo;
import X.C1690690tzM;
import X.C20222813xn;
import X.C21629519e6;
import X.C857520Xdj;
import X.InterfaceC20176913qO;
import Y.AObserverS393S0200000_24;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.SurfaceTexture;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.LayoutInflater;
import android.view.Surface;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.ies.popviewmanager.PopViewManagerDelegate;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.controller.FeedPlayerWrapperV3;
import com.ss.android.ugc.aweme.feed.detail_page_panel.model.DetailPagePanelFlow;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.desclayermaskv2.experiment.ClickDescLayerMaskRelatedCommendExp;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.desclayermaskv2.floatview.FloatViewVideoPlayer;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.desclayermaskv2.quick.module.ClickDescFeedLayerMaskRootModule;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.desclayermaskv2.quick.module.ClickDescFeedLayerMaskSingleRootModule;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.desclayermaskv2.utils.UtilsKt;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayerContext;
import com.ss.android.ugc.aweme.feed.play.QPlayVM;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModelOwner;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.video.IPlayerManager;
import com.ss.android.ugc.aweme.video.simplayer.ISimPlayer;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import com.ss.android.ugc.playerkit.videoview.VideoSurfaceHolder;
import com.ss.ugc.aweme.ImageAlbumMusicInfo;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS910S0100000_26;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONException;
import t.TimonTransmit;

/* loaded from: classes20.dex */
public final class ClickDescLayerMaskPopViewFragment extends DialogFragment implements QViewModelOwner, SceneInterface {
    public static final C1230660i1N Companion = new C1230660i1N();
    public String aid;
    public Aweme aweme;
    public C1230400i0x feedLayerMaskActivityVM;
    public C1229530hzY feedLayerMaskVM;
    public FeedPlayerContext feedPlayerContext;
    public FloatViewVideoPlayer floatViewVideoPlayer;
    public boolean isAddView;
    public QPlayVM qPlayVM;
    public String secAuthorUid;
    public VideoItemParams videoItemParams;
    public final QUIManager quiManager = new QUIManager();
    public String enterMethod = "";
    public String eventType = "";

    @JvmStatic
    public static final ClickDescLayerMaskPopViewFragment show(FragmentManager fragmentManager, VideoItemParams videoItemParams, QPlayVM qPlayVM, FeedPlayerContext feedPlayerContext, Function1<? super Bundle, Unit> function1) {
        Companion.getClass();
        return C1230660i1N.LIZ(fragmentManager, videoItemParams, qPlayVM, feedPlayerContext, function1);
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/feed/plato/business/contentconsumption/desclayermaskv2/ClickDescLayerMaskPopViewFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "ClickDescLayerMaskPopViewFragment";
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
    }

    @Override // com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModelOwner
    public ViewModelProvider.Factory getFactory() {
        return new C1229520hzX();
    }

    private final void removeObservers() {
        C1229530hzY c1229530hzY = this.feedLayerMaskVM;
        if (c1229530hzY != null) {
            c1229530hzY.b.removeObservers(this);
        }
    }

    private final void setDismissObserver() {
        C1229530hzY c1229530hzY = this.feedLayerMaskVM;
        if (c1229530hzY != null) {
            c1229530hzY.b.observe(this, new AObserverS393S0200000_24(this, c1229530hzY, 2));
        }
    }

    @Override // androidx.fragment.app.DialogFragment
    public void dismiss() {
        if (getFragmentManager() != null) {
            super.dismiss();
        }
    }

    @Override // androidx.fragment.app.DialogFragment
    public void dismissAllowingStateLoss() {
        if (getFragmentManager() != null) {
            super.dismissAllowingStateLoss();
        }
    }

    private final void initFloatViewVideoPlayer() {
        this.floatViewVideoPlayer = new FloatViewVideoPlayer(this, this.feedPlayerContext, C1690690tzM.LIZJ(), this.qPlayVM, this.feedLayerMaskActivityVM);
    }

    private final void initParams() {
        Aweme aweme;
        VideoItemParams videoItemParams = this.videoItemParams;
        if (videoItemParams != null) {
            aweme = videoItemParams.getAweme();
        } else {
            aweme = null;
        }
        this.aweme = aweme;
        if (aweme != null) {
            this.aid = aweme.getAid();
            this.secAuthorUid = aweme.getSecAuthorUid();
        }
    }

    private final void initFeedFragmentVM() {
        C1025120cfr c1025120cfr;
        FeedItemFragmentVM feedItemFragmentVM;
        QLiveData<VideoItemParams> qLiveData;
        VideoItemParams value;
        VideoItemParams videoItemParams = this.videoItemParams;
        C1025120cfr c1025120cfr2 = null;
        if (videoItemParams != null) {
            c1025120cfr = videoItemParams.feedItemFragment;
        } else {
            c1025120cfr = null;
        }
        if (c1025120cfr instanceof QViewModelOwner) {
            c1025120cfr2 = c1025120cfr;
        }
        if (c1025120cfr != null && c1025120cfr2 != null && (feedItemFragmentVM = (FeedItemFragmentVM) new ViewModelProvider(c1025120cfr, c1025120cfr2.getFactory()).get(FeedItemFragmentVM.class)) != null && (qLiveData = feedItemFragmentVM.H0) != null && (value = qLiveData.getValue()) != null) {
            value.LJLJLJ(this);
        }
        VideoItemParams videoItemParams2 = this.videoItemParams;
        if (videoItemParams2 != null) {
            videoItemParams2.LJLJLJ(this);
        }
    }

    private final void setBackgroundColor() {
        Window window;
        View view;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null && !ClickDescLayerMaskRelatedCommendExp.LIZIZ() && (view = getView()) != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.content_layout)) != null) {
            UtilsKt.LIZLLL(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ALambdaS910S0100000_26(window, 170));
        }
    }

    private final void showEvent() {
        String eventType;
        String aid;
        String authorUid;
        Aweme aweme;
        QLiveData<String> qLiveData;
        String value;
        Aweme aweme2;
        Aweme aweme3;
        if (!ClickDescLayerMaskRelatedCommendExp.LIZIZ()) {
            VideoItemParams videoItemParams = this.videoItemParams;
            Long lValueOf = null;
            if (videoItemParams != null) {
                eventType = videoItemParams.getEventType();
            } else {
                eventType = null;
            }
            String str = "";
            if (eventType == null) {
                eventType = "";
            }
            VideoItemParams videoItemParams2 = this.videoItemParams;
            if (videoItemParams2 == null || (aweme3 = videoItemParams2.getAweme()) == null || (aid = aweme3.getAid()) == null) {
                aid = "";
            }
            VideoItemParams videoItemParams3 = this.videoItemParams;
            if (videoItemParams3 == null || (aweme2 = videoItemParams3.getAweme()) == null || (authorUid = aweme2.getAuthorUid()) == null) {
                authorUid = "";
            }
            C1229530hzY c1229530hzY = this.feedLayerMaskVM;
            if (c1229530hzY != null && (qLiveData = c1229530hzY.g) != null && (value = qLiveData.getValue()) != null) {
                str = value;
            }
            VideoItemParams videoItemParams4 = this.videoItemParams;
            if (videoItemParams4 != null && (aweme = videoItemParams4.getAweme()) != null) {
                lValueOf = Long.valueOf(C1667410tNo.LIZJ(aweme));
            }
            C1230410i0y.LIZIZ(C0G0D.LJII(lValueOf), eventType, aid, authorUid, str, null);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() throws JSONException {
        C1025120cfr c1025120cfr;
        C1025120cfr c1025120cfr2;
        FeedItemFragmentVM feedItemFragmentVM;
        QLiveData<VideoItemParams> qLiveData;
        VideoItemParams value;
        super.onDestroy();
        EventBusWrapper.unregister(this);
        this.feedLayerMaskActivityVM = null;
        if (ClickDescLayerMaskRelatedCommendExp.LIZIZ()) {
            this.quiManager.unbind(ClickDescFeedLayerMaskSingleRootModule.class);
        } else {
            this.quiManager.unbind(ClickDescFeedLayerMaskRootModule.class);
        }
        this.feedPlayerContext = null;
        VideoItemParams videoItemParams = this.videoItemParams;
        if (videoItemParams != null) {
            c1025120cfr = videoItemParams.feedItemFragment;
        } else {
            c1025120cfr = null;
        }
        if (c1025120cfr instanceof QViewModelOwner) {
            c1025120cfr2 = c1025120cfr;
        } else {
            c1025120cfr2 = null;
        }
        if (c1025120cfr != null && c1025120cfr2 != null && (feedItemFragmentVM = (FeedItemFragmentVM) new ViewModelProvider(c1025120cfr, c1025120cfr2.getFactory()).get(FeedItemFragmentVM.class)) != null && (qLiveData = feedItemFragmentVM.H0) != null && (value = qLiveData.getValue()) != null) {
            value.LJLJLJ(null);
        }
        VideoItemParams videoItemParams2 = this.videoItemParams;
        if (videoItemParams2 != null) {
            videoItemParams2.LJLJLJ(null);
        }
        this.videoItemParams = null;
        removeObservers();
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() throws NoSuchMethodException, SecurityException {
        C1230400i0x c1230400i0x;
        QLiveData<Boolean> qLiveData;
        FloatViewVideoPlayer floatViewVideoPlayer;
        super.onPause();
        C1230720i1T scene = C1230720i1T.LIZ;
        Intrinsics.checkNotNullParameter(scene, "scene");
        PopViewManagerDelegate.LJIILL(scene);
        if (ClickDescLayerMaskRelatedCommendExp.LIZ() && (c1230400i0x = this.feedLayerMaskActivityVM) != null && (qLiveData = c1230400i0x.e) != null && Intrinsics.areEqual(qLiveData.getValue(), Boolean.TRUE) && (floatViewVideoPlayer = this.floatViewVideoPlayer) != null && Intrinsics.areEqual(floatViewVideoPlayer.LJII, C1230700i1R.LIZ)) {
            floatViewVideoPlayer.LJII = C1230680i1P.LIZ;
            ISimPlayer iSimPlayer = floatViewVideoPlayer.LJFF;
            if (iSimPlayer != null) {
                iSimPlayer.pause();
            }
        }
    }

    private final void setFeedLayerMaskVM() {
        C1229530hzY c1229530hzY;
        QLiveData<DetailPagePanelFlow> qLiveData;
        DetailPagePanelFlow value;
        List<Aweme> listNl1;
        C1229530hzY c1229530hzY2;
        QLiveData<DetailPagePanelFlow> qLiveData2;
        DetailPagePanelFlow value2;
        C1025120cfr c1025120cfr;
        VideoItemParams videoItemParams = this.videoItemParams;
        if (videoItemParams != null && (c1025120cfr = videoItemParams.feedItemFragment) != null) {
            new ViewModelProvider(c1025120cfr, getFactory()).get(C1229530hzY.class);
        }
        C1229530hzY c1229530hzY3 = this.feedLayerMaskVM;
        if (c1229530hzY3 == null) {
            C857520Xdj c857520Xdj = C857520Xdj.LIZ;
            ViewModelProvider.Factory factory = getFactory();
            c857520Xdj.getClass();
            c1229530hzY3 = (C1229530hzY) C857520Xdj.LIZLLL(this, factory, true).get(C1229530hzY.class);
            c1229530hzY3.g.setValue(this.enterMethod);
            c1229530hzY3.h.setValue(this.eventType);
            c1229530hzY3.k.setValue(Long.valueOf(SystemClock.elapsedRealtime()));
            c1229530hzY3.a.setValue(this.videoItemParams);
        }
        this.feedLayerMaskVM = c1229530hzY3;
        C1230400i0x c1230400i0x = this.feedLayerMaskActivityVM;
        if (c1230400i0x == null) {
            FragmentActivity activity = getActivity();
            if (activity != null && (c1230400i0x = (C1230400i0x) ViewModelProviders.of(activity, getFactory()).get(C1230400i0x.class)) != null) {
                c1230400i0x.a.setValue(Boolean.TRUE);
                c1230400i0x.b.setValue(Boolean.valueOf(((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).isPlaying()));
                c1230400i0x.c.setValue(Boolean.valueOf(((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).isPlaying()));
                QLiveData<Boolean> qLiveData3 = c1230400i0x.d;
                Boolean bool = Boolean.FALSE;
                qLiveData3.setValue(bool);
                c1230400i0x.e.setValue(bool);
            } else {
                c1230400i0x = null;
            }
        }
        this.feedLayerMaskActivityVM = c1230400i0x;
        if (Intrinsics.areEqual(this.eventType, "homepage_hot") && (c1229530hzY = this.feedLayerMaskVM) != null && (qLiveData = c1229530hzY.l) != null && (value = qLiveData.getValue()) != null && (listNl1 = value.nl1()) != null && ((ArrayList) listNl1).isEmpty() && (c1229530hzY2 = this.feedLayerMaskVM) != null && (qLiveData2 = c1229530hzY2.l) != null && (value2 = qLiveData2.getValue()) != null) {
            value2.qU(null);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() throws NoSuchMethodException, SecurityException {
        C1230400i0x c1230400i0x;
        QLiveData<Boolean> qLiveData;
        final Aweme aweme;
        final FloatViewVideoPlayer floatViewVideoPlayer;
        int i;
        int i2;
        ImageAlbumMusicInfo imageAlbumMusicInfo;
        ImageAlbumMusicInfo imageAlbumMusicInfo2;
        Surface surface;
        QLiveData<Boolean> qLiveData2;
        super.onResume();
        C1230400i0x c1230400i0x2 = this.feedLayerMaskActivityVM;
        if (c1230400i0x2 != null && (qLiveData2 = c1230400i0x2.a) != null) {
            qLiveData2.setValue(Boolean.TRUE);
        }
        if (ClickDescLayerMaskRelatedCommendExp.LIZ() && (c1230400i0x = this.feedLayerMaskActivityVM) != null && (qLiveData = c1230400i0x.e) != null && Intrinsics.areEqual(qLiveData.getValue(), Boolean.TRUE) && (aweme = this.aweme) != null && (floatViewVideoPlayer = this.floatViewVideoPlayer) != null && aweme.getVideo() != null && Intrinsics.areEqual(floatViewVideoPlayer.LJII, C1230680i1P.LIZ)) {
            C1230700i1R c1230700i1R = C1230700i1R.LIZ;
            floatViewVideoPlayer.LJII = c1230700i1R;
            VideoSurfaceHolder videoSurfaceHolder = floatViewVideoPlayer.LJI;
            if (videoSurfaceHolder != null && videoSurfaceHolder.isTextureAvailable()) {
                floatViewVideoPlayer.LJII = c1230700i1R;
                IPlayerManager iPlayerManager = floatViewVideoPlayer.LIZIZ;
                if (iPlayerManager != null) {
                    VideoSurfaceHolder videoSurfaceHolder2 = floatViewVideoPlayer.LJI;
                    if (videoSurfaceHolder2 != null) {
                        surface = videoSurfaceHolder2.getSurface();
                    } else {
                        surface = null;
                    }
                    iPlayerManager.setSurface(surface);
                }
                IPlayerManager iPlayerManager2 = floatViewVideoPlayer.LIZIZ;
                if (iPlayerManager2 != null) {
                    Video video = aweme.getVideo();
                    C1311590k7u c1311590k7u = floatViewVideoPlayer.LJIIIIZZ;
                    boolean zIsMeteor = aweme.isMeteor();
                    boolean openSrForAllScene = PlayerSettingCenter.INSTANCE.getOpenSrForAllScene();
                    if (aweme.isMultiImage() && (imageAlbumMusicInfo2 = aweme.imageAlbumMusicInfo) != null) {
                        Intrinsics.checkNotNull(imageAlbumMusicInfo2);
                        i = imageAlbumMusicInfo2.beginTime;
                    } else {
                        i = -1;
                    }
                    if (aweme.isMultiImage() && (imageAlbumMusicInfo = aweme.imageAlbumMusicInfo) != null) {
                        Intrinsics.checkNotNull(imageAlbumMusicInfo);
                        i2 = imageAlbumMusicInfo.endTime;
                    } else {
                        i2 = -1;
                    }
                    iPlayerManager2.LJLLJ(video, c1311590k7u, 0, "homepage_hot", zIsMeteor, "", openSrForAllScene, false, i, i2);
                }
            } else {
                InterfaceC20176913qO interfaceC20176913qO = new InterfaceC20176913qO() { // from class: X.0i1M
                    @Override // X.InterfaceC20176913qO
                    public final void onSurfaceDestroyed() {
                    }

                    @Override // X.InterfaceC20176913qO
                    public final void onSurfaceDestroyed(InterfaceC20093313cu interfaceC20093313cu, Surface surface2) {
                    }

                    @Override // X.InterfaceC20176913qO
                    public final /* synthetic */ void onSurfaceTextureSizeChanged(int i3, int i4) {
                    }

                    @Override // X.InterfaceC20176913qO
                    public final void onSurfaceTextureSizeChanged(InterfaceC20093313cu interfaceC20093313cu, Surface surface2, int i3, int i4) {
                    }

                    @Override // X.InterfaceC20176913qO
                    public final void onSurfaceTextureUpdated(InterfaceC20093313cu interfaceC20093313cu, SurfaceTexture surfaceTexture) {
                    }

                    @Override // X.InterfaceC20176913qO
                    public final /* synthetic */ void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
                    }

                    @Override // X.InterfaceC20176913qO
                    public final void onSurfaceAvailable(int i3, int i4) {
                        int i5;
                        int i6;
                        ImageAlbumMusicInfo imageAlbumMusicInfo3;
                        ImageAlbumMusicInfo imageAlbumMusicInfo4;
                        Surface surface2;
                        FloatViewVideoPlayer floatViewVideoPlayer2 = floatViewVideoPlayer;
                        floatViewVideoPlayer2.LJII = C1230700i1R.LIZ;
                        IPlayerManager iPlayerManager3 = floatViewVideoPlayer2.LIZIZ;
                        if (iPlayerManager3 != null) {
                            VideoSurfaceHolder videoSurfaceHolder3 = floatViewVideoPlayer2.LJI;
                            if (videoSurfaceHolder3 != null) {
                                surface2 = videoSurfaceHolder3.getSurface();
                            } else {
                                surface2 = null;
                            }
                            iPlayerManager3.setSurface(surface2);
                        }
                        IPlayerManager iPlayerManager4 = floatViewVideoPlayer.LIZIZ;
                        if (iPlayerManager4 != null) {
                            Video video2 = aweme.getVideo();
                            C1311590k7u c1311590k7u2 = floatViewVideoPlayer.LJIIIIZZ;
                            boolean zIsMeteor2 = aweme.isMeteor();
                            boolean openSrForAllScene2 = PlayerSettingCenter.INSTANCE.getOpenSrForAllScene();
                            FloatViewVideoPlayer floatViewVideoPlayer3 = floatViewVideoPlayer;
                            Aweme aweme2 = aweme;
                            floatViewVideoPlayer3.getClass();
                            if (aweme2.isMultiImage() && (imageAlbumMusicInfo4 = aweme2.imageAlbumMusicInfo) != null) {
                                Intrinsics.checkNotNull(imageAlbumMusicInfo4);
                                i5 = imageAlbumMusicInfo4.beginTime;
                            } else {
                                i5 = -1;
                            }
                            FloatViewVideoPlayer floatViewVideoPlayer4 = floatViewVideoPlayer;
                            Aweme aweme3 = aweme;
                            floatViewVideoPlayer4.getClass();
                            if (aweme3.isMultiImage() && (imageAlbumMusicInfo3 = aweme3.imageAlbumMusicInfo) != null) {
                                Intrinsics.checkNotNull(imageAlbumMusicInfo3);
                                i6 = imageAlbumMusicInfo3.endTime;
                            } else {
                                i6 = -1;
                            }
                            iPlayerManager4.LJLLJ(video2, c1311590k7u2, 0, "homepage_hot", zIsMeteor2, "", openSrForAllScene2, false, i5, i6);
                        }
                    }

                    @Override // X.InterfaceC20176913qO
                    public final void onSurfaceAvailable(InterfaceC20093313cu interfaceC20093313cu, Surface surface2, int i3, int i4) {
                        onSurfaceAvailable(i3, i4);
                    }
                };
                floatViewVideoPlayer.LJ = interfaceC20176913qO;
                VideoSurfaceHolder videoSurfaceHolder3 = floatViewVideoPlayer.LJI;
                if (videoSurfaceHolder3 != null) {
                    videoSurfaceHolder3.LJ(interfaceC20176913qO);
                }
            }
        }
        triggerCleanMode(true);
        C1230720i1T scene = C1230720i1T.LIZ;
        Intrinsics.checkNotNullParameter(scene, "scene");
        PopViewManagerDelegate.LJIJI(scene);
    }

    private final void addQuickView(View view) {
        ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ubj);
        if (viewGroup != null) {
            viewGroup.addView(this.quiManager.rootView());
        }
    }

    @Subscribe
    public final void onRefreshEnd(C20222813xn event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (isAdded() && !isDetached() && Intrinsics.areEqual(event.LIZIZ, "refresh")) {
            dismissAllowingStateLoss();
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onViewStateRestored(Bundle bundle) {
        View view;
        super.onViewStateRestored(bundle);
        if (bundle != null && (view = getView()) != null) {
            TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0i1O
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.dismissAllowingStateLoss();
                }
            });
        }
    }

    private final void initQuick(Context context) {
        if (context == null) {
            return;
        }
        if (ClickDescLayerMaskRelatedCommendExp.LIZIZ()) {
            this.quiManager.init(new ClickDescFeedLayerMaskSingleRootModule(-1, this.eventType, this.floatViewVideoPlayer), context, this);
        } else {
            this.quiManager.init(new ClickDescFeedLayerMaskRootModule(-1, this.eventType, this.floatViewVideoPlayer), context, this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x002e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void triggerCleanMode(boolean r5) {
        /*
            r4 = this;
            X.0lAD r3 = new X.0lAD
            androidx.fragment.app.FragmentActivity r1 = r4.getActivity()
            if (r1 == 0) goto L2e
            boolean r0 = r1 instanceof com.ss.android.ugc.aweme.main.IMainActivity
            if (r0 == 0) goto L22
            r2 = 1
        Ld:
            androidx.fragment.app.FragmentActivity r0 = r4.getActivity()
            if (r0 == 0) goto L20
            int r1 = r0.hashCode()
        L17:
            r0 = 8
            r3.<init>(r5, r2, r0, r1)
            com.ss.android.ugc.aweme.utils.EventBusWrapper.post(r3)
            return
        L20:
            r1 = 0
            goto L17
        L22:
            boolean r0 = r1 instanceof X.AnonymousClass1463
            if (r0 == 0) goto L28
            r2 = 2
            goto Ld
        L28:
            boolean r0 = r1 instanceof X.InterfaceC1969107gk
            if (r0 == 0) goto L2e
            r2 = 3
            goto Ld
        L2e:
            r2 = -1
            goto Ld
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.desclayermaskv2.ClickDescLayerMaskPopViewFragment.triggerCleanMode(boolean):void");
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        String string;
        String string2;
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        Bundle arguments = getArguments();
        String str = "";
        if (arguments == null || (string = arguments.getString("enter_method")) == null) {
            string = "";
        }
        this.enterMethod = string;
        Bundle arguments2 = getArguments();
        if (arguments2 != null && (string2 = arguments2.getString("event_type")) != null) {
            str = string2;
        }
        this.eventType = str;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(1, R.style.__res_0x7f1206ed);
        initParams();
        setFeedLayerMaskVM();
        initFloatViewVideoPlayer();
        initQuick(getContext());
        setDismissObserver();
        this.isAddView = false;
        initFeedFragmentVM();
        if (ClickDescLayerMaskRelatedCommendExp.LIZIZ()) {
            this.quiManager.bind(ClickDescFeedLayerMaskSingleRootModule.class, this.videoItemParams);
        } else {
            this.quiManager.bind(ClickDescFeedLayerMaskRootModule.class, this.videoItemParams);
        }
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        boolean zAreEqual;
        Aweme aweme;
        QLiveData<Boolean> qLiveData;
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onDismiss(dialog);
        C1230400i0x c1230400i0x = this.feedLayerMaskActivityVM;
        if (c1230400i0x != null && (qLiveData = c1230400i0x.c) != null) {
            zAreEqual = Intrinsics.areEqual(qLiveData.getValue(), Boolean.TRUE);
        } else {
            zAreEqual = false;
        }
        if (zAreEqual) {
            if (!ClickDescLayerMaskRelatedCommendExp.LIZ() || C21629519e6.LJJJIL(this.aweme)) {
                ((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).resumePlay();
            } else {
                FloatViewVideoPlayer floatViewVideoPlayer = this.floatViewVideoPlayer;
                if (floatViewVideoPlayer != null) {
                    VideoItemParams videoItemParams = this.videoItemParams;
                    if (videoItemParams != null) {
                        aweme = videoItemParams.getAweme();
                    } else {
                        aweme = null;
                    }
                    floatViewVideoPlayer.LIZIZ(aweme);
                }
            }
        }
        triggerCleanMode(false);
        C1230400i0x c1230400i0x2 = this.feedLayerMaskActivityVM;
        if (c1230400i0x2 != null) {
            c1230400i0x2.a.setValue(null);
            c1230400i0x2.b.setValue(null);
            c1230400i0x2.d.setValue(null);
            c1230400i0x2.e.setValue(null);
            c1230400i0x2.c.setValue(null);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        if (!this.isAddView) {
            addQuickView(view);
            setBackgroundColor();
            this.isAddView = true;
            EventBusWrapper.register(this);
            showEvent();
        }
    }

    @JvmStatic
    public static final ClickDescLayerMaskPopViewFragment show(FragmentManager manager, QPlayVM qPlayVM) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(manager, "manager");
        return C1230660i1N.LIZ(manager, null, qPlayVM, null, null);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Window window;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            window.setWindowAnimations(R.style.__res_0x7f1206ee);
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d086f, viewGroup, false);
    }

    @JvmStatic
    public static final ClickDescLayerMaskPopViewFragment show(FragmentManager manager, VideoItemParams videoItemParams, QPlayVM qPlayVM) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(manager, "manager");
        return C1230660i1N.LIZ(manager, videoItemParams, qPlayVM, null, null);
    }

    @JvmStatic
    public static final ClickDescLayerMaskPopViewFragment show(FragmentManager manager, VideoItemParams videoItemParams, QPlayVM qPlayVM, FeedPlayerContext feedPlayerContext) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(manager, "manager");
        return C1230660i1N.LIZ(manager, videoItemParams, qPlayVM, feedPlayerContext, null);
    }
}
