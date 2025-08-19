package com.ss.android.ugc.aweme.feed.cache.offlinemode.feedinsert;

import X.C1297560jlH;
import X.C13T3;
import X.C1690600tzD;
import X.C20187213s3;
import X.C793202wZ;
import X.InterfaceC1659530tB6;
import X.InterfaceC1676750tcs;
import X.InterfaceC19892912lg;
import X.InterfaceC20129413ij;
import X.InterfaceC20134313jW;
import Y.AConsumerS127S0100000_40;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.os.Looper;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.model.AccountListenerParam;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import com.ss.android.ugc.aweme.feed.cache.goldhouse.monitor.BlockType;
import com.ss.android.ugc.aweme.feed.cache.offlinemode.download_center.manager.OfflineActiveDownloadManager;
import com.ss.android.ugc.aweme.feed.cache.offlinemode.feedinsert.OfflineModeFeedInsertManager;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedFirstFrameFromResumeParam;
import com.ss.android.ugc.aweme.feed.model.FeedFirstFrameParam;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import com.ss.android.ugc.aweme.feed.model.FeedPausePlayParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayBaseParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayBufferingParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayCompletedParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayFailedParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayPrepareParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayProgressParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayReadyParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayStopParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayingParam;
import com.ss.android.ugc.aweme.feed.model.FeedResumeParam;
import com.ss.android.ugc.aweme.feed.model.FeedResumePlayParam;
import com.ss.android.ugc.aweme.feed.model.FeedSeekEndParam;
import com.ss.android.ugc.aweme.feed.model.FeedSeekStartParam;
import com.ss.android.ugc.aweme.feed.model.FeedSpeedChangedParam;
import com.ss.android.ugc.aweme.feed.model.FeedSubtitleInfoParam;
import com.ss.android.ugc.aweme.feed.model.FeedTryPreRenderParam;
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayContextObserver;
import com.ss.android.ugc.aweme.main.IMainActivity;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.disposables.Disposable;
import java.util.Collection;
import java.util.List;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS398S0000000_40;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes36.dex */
public final class OfflineModeComponent extends AbsFeedComponent {
    public ActivityStack.OnAppBackGroundListener j;
    public final C1690600tzD k;

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "OfflineModeComponent";
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onDestroy() {
        int i;
        if (this.a.getActivityP() instanceof IMainActivity) {
            Lazy lazy = OfflineModeFeedInsertManager.LIZ;
            InterfaceC1659530tB6 feedContext = this.a;
            Intrinsics.checkNotNullParameter(feedContext, "feedContext");
            Disposable disposable = OfflineModeFeedInsertManager.LIZJ;
            if (disposable != null) {
                disposable.dispose();
            }
            int i2 = C13T3.LIZ;
            if (OfflineModeFeedInsertManager.LJ()) {
                i = 3;
            } else {
                i = 1;
            }
            C13T3.LJFF(i, "feed", "session_end");
            EventBusWrapper.unregister(this);
            Disposable disposable2 = OfflineActiveDownloadManager.LJIIZILJ;
            if (disposable2 != null) {
                disposable2.dispose();
            }
            this.a.feedMobContext().LJIILLIIL(this.k);
            ActivityStack.OnAppBackGroundListener onAppBackGroundListener = this.j;
            if (onAppBackGroundListener != null) {
                ActivityStack.removeAppBackGroundListener(onAppBackGroundListener);
            }
            this.j = null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v1, types: [X.0tzD] */
    public OfflineModeComponent(InterfaceC1659530tB6 feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        this.k = new InterfaceC20129413ij() { // from class: X.0tzD
            @Override // X.InterfaceC20129413ij
            public final void LIZJ(long j, String str) {
            }
        };
    }

    @Subscribe
    public final void onNetStateChangeEvent(C1297560jlH event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.LIZ != 0) {
            OfflineActiveDownloadManager offlineActiveDownloadManager = OfflineActiveDownloadManager.LIZ;
            OfflineActiveDownloadManager.LJJIJIIJIL();
            OfflineActiveDownloadManager.LJJIIZI();
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (this.a.getActivityP() instanceof IMainActivity) {
            Lazy lazy = OfflineModeFeedInsertManager.LIZ;
            InterfaceC1659530tB6 feedContext = this.a;
            Intrinsics.checkNotNullParameter(feedContext, "feedContext");
            OfflineModeFeedInsertManager.LIZJ = AppMonitor.INSTANCE.getActivityStoppedOb().subscribe(new AConsumerS127S0100000_40((Function1) AFLambdaS398S0000000_40.get$arr$(42), 26));
            EventBusWrapper.register(this);
        }
        AccountProxyService.userService().addUserChangeListener(new IAccountUserService.IAccountUserChangeListener() { // from class: X.13jD
            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final /* synthetic */ AccountListenerParam getListenerParam() {
                return IAccountUserService.IAccountUserChangeListener.CC.$default$getListenerParam(this);
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final String getListenerTag() {
                return "OfflineModeComponent";
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final void onUserInfoUpdate(User user, User newUser) {
                Intrinsics.checkNotNullParameter(newUser, "newUser");
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final void onUserLogout(User user) {
                Intrinsics.checkNotNullParameter(user, "user");
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final void onUserLogin(User user) {
                OfflineActiveDownloadManager offlineActiveDownloadManager = OfflineActiveDownloadManager.LIZ;
                OfflineActiveDownloadManager.LJJIJIIJIL();
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final void onUserSwitched(User oldUser, User newUser) {
                Intrinsics.checkNotNullParameter(oldUser, "oldUser");
                Intrinsics.checkNotNullParameter(newUser, "newUser");
                OfflineActiveDownloadManager offlineActiveDownloadManager = OfflineActiveDownloadManager.LIZ;
                OfflineActiveDownloadManager.LJJIJIIJIL();
                OfflineActiveDownloadManager.LJIJJLI(3);
            }
        });
        this.a.feedPlayerContext().observerForever(new FeedPlayContextObserver() { // from class: X.0mOr
            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayContextObserver
            public final long getFeedPlayerContextFlags() {
                return 433414L;
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void onManualResolutionChanged(String str, ManualResolution manualResolution, int i) {
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void onVideoBitrateChanged(String str, IResolution iResolution, int i) {
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void Ao(FeedFirstFrameFromResumeParam feedFirstFrameFromResumeParam) {
                FeedPlayContextObserver.DefaultImpls.onRenderFirstFrameFromResume(this, feedFirstFrameFromResumeParam);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void LI(FeedPausePlayParam feedPausePlayParam) {
                FeedPlayContextObserver.DefaultImpls.onPausePlay(this, feedPausePlayParam);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void LLLJ(FeedPlayReadyParam feedPlayReadyParam) {
                FeedPlayContextObserver.DefaultImpls.onRenderReady(this, feedPlayReadyParam);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void Na(FeedResumePlayParam feedResumePlayParam) {
                FeedPlayContextObserver.DefaultImpls.onResumePlay(this, feedResumePlayParam);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void Pz(FeedPlayProgressParam feedPlayProgressParam) {
                FeedPlayContextObserver.DefaultImpls.onPlayProgressChanged(this, feedPlayProgressParam);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void eN(FeedPlayingParam feedPlayingParam) {
                FeedPlayContextObserver.DefaultImpls.onPlaying(this, feedPlayingParam);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void ip(FeedPlayCompletedParam feedPlayCompletedParam) {
                FeedPlayContextObserver.DefaultImpls.onPlayCompleted(this, feedPlayCompletedParam);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void k4(FeedPlayBaseParam feedPlayBaseParam) {
                FeedPlayContextObserver.DefaultImpls.onPlayRelease(this, feedPlayBaseParam);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void nj(FeedPlayBufferingParam feedPlayBufferingParam) {
                FeedPlayContextObserver.DefaultImpls.onBuffering(this, feedPlayBufferingParam);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void nm(FeedPlayCompletedParam feedPlayCompletedParam) {
                FeedPlayContextObserver.DefaultImpls.beforeNotifyCompletedPlay(this, feedPlayCompletedParam);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void onSpeedChanged(FeedSpeedChangedParam feedSpeedChangedParam) {
                FeedPlayContextObserver.DefaultImpls.onSpeedChanged(this, feedSpeedChangedParam);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void wm(FeedResumeParam feedResumeParam) {
                FeedPlayContextObserver.DefaultImpls.onResumeByUser(this, feedResumeParam);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void yF(boolean z) {
                FeedPlayContextObserver.DefaultImpls.onHandlePlay(this, z);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void I1(FeedTryPreRenderParam param) {
                Intrinsics.checkNotNullParameter(param, "param");
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void In(FeedPlayReadyParam param) {
                Intrinsics.checkNotNullParameter(param, "param");
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void Ks(FeedSeekStartParam param) {
                Intrinsics.checkNotNullParameter(param, "param");
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void OG(FeedPlayReadyParam param) {
                Intrinsics.checkNotNullParameter(param, "param");
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void PJ(FeedSeekEndParam param) {
                Intrinsics.checkNotNullParameter(param, "param");
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void SL(FeedSubtitleInfoParam param) {
                Intrinsics.checkNotNullParameter(param, "param");
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void a4(FeedPlayStopParam param) {
                Intrinsics.checkNotNullParameter(param, "param");
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void yD(FeedResumePlayParam param) {
                Intrinsics.checkNotNullParameter(param, "param");
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void cI(FeedPlayFailedParam param) {
                Intrinsics.checkNotNullParameter(param, "param");
                FeedPlayContextObserver.DefaultImpls.onPlayFailed(this, param);
                Aweme item = this.a.a.feedDataContext().getItem(this.a.a.feedDataContext().getAwemePosition(param.getId()));
                if (item != null) {
                    int i = C13T3.LIZ;
                    C13T3.LJIIJ(item, param.LIZJ());
                }
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void j9(FeedFirstFrameParam param) {
                Intrinsics.checkNotNullParameter(param, "param");
                FeedPlayContextObserver.DefaultImpls.onRenderFirstFrame(this, param);
                OfflineModeFeedInsertManager.LIZIZ().onRenderFirstFrame(param.getId());
                Aweme item = this.a.a.feedDataContext().getItem(this.a.a.feedDataContext().getAwemePosition(param.getId()));
                if (item != null) {
                    C13T3.LJIIJJI(item);
                }
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void pz(FeedPlayCompletedParam param) {
                Intrinsics.checkNotNullParameter(param, "param");
                C13T3.LJI(this.a.a.feedDataContext().getItem(this.a.a.feedDataContext().getAwemePosition(param.getId())));
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void qe(FeedPlayPrepareParam param) {
                Intrinsics.checkNotNullParameter(param, "param");
                OfflineModeFeedInsertManager.LIZIZ().onPlayPrepare(param.getId());
                C13T3.LJIIIIZZ(this.a.a.feedDataContext().getItem(this.a.a.feedDataContext().getAwemePosition(param.getId())));
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void VC(FeedPlayProgressParam feedPlayProgressParam, String str) {
                FeedPlayContextObserver.DefaultImpls.onPlayProgressChanged(this, feedPlayProgressParam, str);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void Xu(FeedPlayProgressParam param, String str, boolean z) {
                Intrinsics.checkNotNullParameter(param, "param");
            }
        });
        this.a.feedMobContext().LJI(this.k);
        ActivityStack.OnAppBackGroundListener onAppBackGroundListener = this.j;
        if (onAppBackGroundListener != null) {
            ActivityStack.removeAppBackGroundListener(onAppBackGroundListener);
        }
        ActivityStack.OnAppBackGroundListener onAppBackGroundListener2 = new ActivityStack.OnAppBackGroundListener() { // from class: X.13j7
            @Override // com.ss.android.ugc.aweme.utils.ActivityStack.OnAppBackGroundListener
            public final void onAppBackground() {
                int i;
                Aweme currentItem = this.a.a.feedDataContext().getCurrentItem();
                Lazy lazy2 = OfflineModeFeedInsertManager.LIZ;
                if (currentItem != null && OfflineModeFeedInsertManager.LJ && CollectionsKt___CollectionsKt.contains(OfflineModeFeedInsertManager.LIZLLL, currentItem.getAid())) {
                    int i2 = C13T3.LIZ;
                    if (OfflineModeFeedInsertManager.LJ()) {
                        i = 3;
                    } else {
                        i = 1;
                    }
                    C13T3.LJFF(i, "feed", "session_end");
                }
            }

            @Override // com.ss.android.ugc.aweme.utils.ActivityStack.OnAppBackGroundListener
            public final void onAppForeground() {
                Aweme currentItem = this.a.a.feedDataContext().getCurrentItem();
                Lazy lazy2 = OfflineModeFeedInsertManager.LIZ;
                if (currentItem != null && OfflineModeFeedInsertManager.LJ && CollectionsKt___CollectionsKt.contains(OfflineModeFeedInsertManager.LIZLLL, currentItem.getAid())) {
                    C13T3.LJ("feed_auto");
                }
            }
        };
        this.j = onAppBackGroundListener2;
        ActivityStack.addAppBackGroundListener(onAppBackGroundListener2);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onRefreshResult(List<? extends Aweme> list) {
        FeedItemList feedItemListLJI;
        List<Aweme> items;
        List listTake;
        List mutableList;
        Intrinsics.checkNotNullParameter(list, "list");
        if (list.isEmpty() && (feedItemListLJI = C20187213s3.LJI()) != null && (items = feedItemListLJI.getItems()) != null && (listTake = CollectionsKt___CollectionsKt.take(items, 2)) != null && (mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) listTake)) != null && !mutableList.isEmpty()) {
            this.a.feedDataContext().LJ(this.a.feedDataContext().getCurrentPosition(), "offline_mode", mutableList);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onPageSelected(int i) {
        String str;
        super.onPageSelected(i);
        Aweme item = this.a.feedDataContext().getItem(i);
        if (item != null) {
            OfflineModeFeedInsertManager.LIZIZ().LIZIZ(i, this.a.feedDataContext().getItemCount(), item, this.a.feedDataContext().getItem(i + 1));
            int i2 = 1;
            if (!OfflineModeFeedInsertManager.LJ && CollectionsKt___CollectionsKt.contains(OfflineModeFeedInsertManager.LIZLLL, item.getAid())) {
                OfflineModeFeedInsertManager.LJ = true;
                if (!OfflineModeFeedInsertManager.LJFF) {
                    DuxToastV2 duxToastV2 = DuxToastV2.INSTANCE;
                    AppContextManager appContextManager = AppContextManager.INSTANCE;
                    Context applicationContext = appContextManager.getApplicationContext();
                    if (NetworkUtils.isNetworkAvailable(appContextManager.getApplicationContext())) {
                        str = "当前网络环境差，自动播放已缓存视频";
                    } else {
                        str = "当前无网络，自动播放已缓存视频";
                    }
                    DuxToastV2.makeShowSystemToast$default(duxToastV2, applicationContext, str, null, null, 0, false, null, false, 252, null);
                    OfflineModeFeedInsertManager.LJFF = true;
                }
                C13T3.LJ("feed_auto");
            } else if (OfflineModeFeedInsertManager.LJ && !CollectionsKt___CollectionsKt.contains(OfflineModeFeedInsertManager.LIZLLL, item.getAid())) {
                OfflineModeFeedInsertManager.LJ = false;
                if (!OfflineModeFeedInsertManager.LJI) {
                    AppContextManager appContextManager2 = AppContextManager.INSTANCE;
                    if (NetworkUtils.isNetworkAvailable(appContextManager2.getApplicationContext())) {
                        DuxToastV2.makeShowSystemToast$default(DuxToastV2.INSTANCE, appContextManager2.getApplicationContext(), "网络恢复 为你展示最新内容", null, null, 0, false, null, false, 252, null);
                        OfflineModeFeedInsertManager.LJI = true;
                    }
                }
                int i3 = C13T3.LIZ;
                if (OfflineModeFeedInsertManager.LJ()) {
                    i2 = 3;
                }
                C13T3.LJFF(i2, "feed", "return_online");
            }
        }
        if (i == 0) {
            OfflineActiveDownloadManager offlineActiveDownloadManager = OfflineActiveDownloadManager.LIZ;
            OfflineActiveDownloadManager.LJJIJIIJIL();
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onAttach(Activity activity, Fragment lifecycleOwner) {
        if (lifecycleOwner instanceof InterfaceC1676750tcs) {
            final InterfaceC1659530tB6 feedContext = this.a;
            Lazy lazy = OfflineModeFeedInsertManager.LIZ;
            Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
            Intrinsics.checkNotNullParameter(feedContext, "feedContext");
            if (C793202wZ.LIZ && ((Boolean) OfflineModeInsertToRecommend.LIZ.getValue()).booleanValue()) {
                ((InterfaceC19892912lg) OfflineModeFeedInsertManager.LIZ.getValue()).LJIIIIZZ(new InterfaceC20134313jW() { // from class: X.13j8
                    @Override // X.InterfaceC20134313jW
                    public final void LJFF(final BlockType blockType, boolean z) {
                        Intrinsics.checkNotNullParameter(blockType, "blockType");
                        if (Intrinsics.areEqual(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), Looper.myLooper())) {
                            Lazy lazy2 = OfflineModeFeedInsertManager.LIZ;
                            OfflineModeFeedInsertManager.LJI(feedContext, blockType);
                        } else {
                            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                            QmiHandler.setName2(transmitHandler, "OfflineModeFeedInsertManager$observeDataInsert$1_onLongBlock");
                            final InterfaceC1659530tB6 interfaceC1659530tB6 = feedContext;
                            transmitHandler.post(new Runnable() { // from class: X.13j9
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    Lazy lazy3 = OfflineModeFeedInsertManager.LIZ;
                                    OfflineModeFeedInsertManager.LJI(interfaceC1659530tB6, blockType);
                                }
                            });
                        }
                    }
                });
            }
        }
    }
}
