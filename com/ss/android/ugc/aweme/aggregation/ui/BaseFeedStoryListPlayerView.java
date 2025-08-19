package com.ss.android.ugc.aweme.aggregation.ui;

import X.C1075890dzk;
import X.C1093450eS4;
import X.C1318760kJT;
import X.C1387970m76;
import X.C1655110t3y;
import X.C1655330t4K;
import X.C1655450t4W;
import X.C1655810t56;
import X.C1657850t8O;
import X.C1658250t92;
import X.C1659560tB9;
import X.C1690660tzJ;
import X.C21629519e6;
import X.C2227308hI;
import X.InterfaceC1658600t9b;
import X.InterfaceC20176913qO;
import X.InterfaceC2238708j8;
import Y.AConsumerS120S0100000_33;
import Y.AObjectS170S0100000_33;
import Y.AObserverS263S0100000_33;
import android.content.Context;
import android.os.Looper;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.Surface;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.aggregation.ui.BaseFeedStoryListPlayerView;
import com.ss.android.ugc.aweme.aggregation.ui.adapter.FamiliarStoryListAdapter;
import com.ss.android.ugc.aweme.aggregation.vm.StoryFeedViewModel;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.familiar.feed.api.FamiliarFeedService;
import com.ss.android.ugc.aweme.familiar.feed.api.FeedPinchService;
import com.ss.android.ugc.aweme.familiar.feed.api.IPinchViewModel;
import com.ss.android.ugc.aweme.feed.adapter.IFeedPlayerView;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder;
import com.ss.android.ugc.aweme.feed.adapter.VideoViewHolderProducerParams;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.ImageInfo;
import com.ss.android.ugc.aweme.feed.model.StoryGroupStruct;
import com.ss.android.ugc.aweme.feed.model.StoryStruct;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.feed.ui.BaseFeedPlayerView;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModelOwner;
import com.ss.android.ugc.aweme.player.base.BaseFeedVideoViewHolder;
import com.ss.android.ugc.aweme.player.sdk.api.IPlayer;
import com.ss.android.ugc.aweme.sticker.data.OptionsBean;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.playerkit.model.MediaError;
import com.ss.android.ugc.playerkit.model.PlayerFirstFrameEvent;
import com.ss.android.ugc.playerkit.videoview.VideoSurfaceHolder;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Action;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS391S0000000_33;
import kotlin.jvm.internal.ALambdaS917S0100000_33;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.flow.MutableSharedFlow;

/* loaded from: classes28.dex */
public abstract class BaseFeedStoryListPlayerView extends BaseFeedPlayerView {
    public final ViewGroup a;
    public final VideoViewHolderProducerParams b;
    public final VideoViewHolder c;
    public final Context d;
    public boolean e;
    public boolean f;
    public boolean g;
    public final C1655330t4K h;
    public final FamiliarStoryListAdapter i;
    public final StoryFeedViewModel j;
    public IPinchViewModel k;
    public Aweme l;

    /* renamed from: m, reason: collision with root package name */
    public C1318760kJT f8536m;
    public int n;
    public IFeedViewHolder o;
    public final CompositeDisposable p;
    public boolean q;
    public FeedItemFragmentVM r;
    public C1655810t56 s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f8537t;
    public boolean u;
    public boolean v;
    public boolean w;
    public final C1655450t4W x;
    public final AObjectS170S0100000_33 y;

    @Override // com.ss.android.ugc.aweme.feed.ui.BaseFeedPlayerView
    public final void LIZ(InterfaceC20176913qO interfaceC20176913qO) {
    }

    @Override // com.ss.android.ugc.aweme.feed.ui.BaseFeedPlayerView
    public final VideoSurfaceHolder LJ() {
        return null;
    }

    @Override // X.InterfaceC1653220t0v
    public final IPlayer.VideoMediaMeta LJFF() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.feed.ui.BaseFeedPlayerView
    public final void LJJIFFI(InterfaceC20176913qO interfaceC20176913qO) {
    }

    public abstract SmartImageView LJJIJIIJI();

    public abstract void LJJIJL();

    public abstract void LJJJ();

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedPlayerView
    public final int getContentType() {
        return 3;
    }

    @Override // X.InterfaceC1653220t0v
    public final long getCurrentPosition() {
        return 0L;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedPlayerView
    public final Surface getSurface() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedPlayerView
    public final boolean isTextureAvailable() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedPlayerView
    public final void makeTexturePaused(boolean z) {
    }

    @Override // com.ss.android.ugc.aweme.feed.ui.BaseFeedPlayerView, com.ss.android.ugc.aweme.feed.adapter.IFeedPlayerView, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onBuffering(boolean z) {
    }

    @Override // com.ss.android.ugc.aweme.feed.ui.BaseFeedPlayerView, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onDecoderBuffering(boolean z) {
    }

    @Override // com.ss.android.ugc.aweme.feed.ui.BaseFeedPlayerView, com.ss.android.ugc.aweme.feed.adapter.IFeedPlayerView
    public final void onFeedResumePlay() {
    }

    @Override // com.ss.android.ugc.aweme.feed.ui.BaseFeedPlayerView, com.ss.android.ugc.aweme.feed.adapter.IFeedPlayerView, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPausePlay(String str) {
    }

    @Override // com.ss.android.ugc.aweme.feed.ui.BaseFeedPlayerView, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayCompleted(String str) {
    }

    @Override // com.ss.android.ugc.aweme.feed.ui.BaseFeedPlayerView, com.ss.android.ugc.aweme.feed.adapter.IFeedPlayerView, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayCompletedFirstTime(String str) {
    }

    @Override // com.ss.android.ugc.aweme.feed.ui.BaseFeedPlayerView, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayFailed(MediaError mediaError) {
    }

    @Override // com.ss.android.ugc.aweme.feed.ui.BaseFeedPlayerView, com.ss.android.ugc.aweme.feed.adapter.IFeedPlayerView, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayProgressChange(float f) {
    }

    @Override // com.ss.android.ugc.aweme.feed.ui.BaseFeedPlayerView, com.ss.android.ugc.aweme.feed.adapter.IFeedPlayerView, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPreparePlay(String str) {
    }

    @Override // com.ss.android.ugc.aweme.feed.ui.BaseFeedPlayerView, com.ss.android.ugc.aweme.feed.adapter.IFeedPlayerView, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onResumePlay(String str) {
    }

    @Override // com.ss.android.ugc.aweme.feed.ui.BaseFeedPlayerView, com.ss.android.ugc.aweme.feed.adapter.IFeedPlayerView, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onRetryOnError(MediaError mediaError) {
    }

    @Override // X.InterfaceC1653220t0v
    public final void pause() {
    }

    @Override // X.InterfaceC1653220t0v
    public final void release() {
    }

    @Override // X.InterfaceC1653220t0v
    public final void resume() {
    }

    @Override // com.ss.android.ugc.aweme.feed.ui.BaseFeedPlayerView, com.ss.android.ugc.aweme.feed.adapter.IFeedPlayerView
    public final void resumeFeedPlay(Aweme aweme) {
    }

    @Override // X.InterfaceC1653220t0v
    public final void stopSamplePlayProgress() {
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedPlayerView
    public final View getVideoView() {
        IFeedPlayerView feedPlayerView;
        IFeedViewHolder iFeedViewHolderLIZJ = LIZJ();
        if (iFeedViewHolderLIZJ != null && (feedPlayerView = iFeedViewHolderLIZJ.getFeedPlayerView()) != null) {
            return feedPlayerView.getVideoView();
        }
        return null;
    }

    public final void LJJIJLIJ() {
        this.p.add(this.j.kl1(this.l).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS120S0100000_33((Function1) new ALambdaS917S0100000_33(this, 151), 27), new AConsumerS120S0100000_33((Function1) AFLambdaS391S0000000_33.get$arr$(47), 27)));
    }

    @Override // com.ss.android.ugc.aweme.feed.ui.BaseFeedPlayerView
    public final void unBind() {
        String aid;
        C1658250t92 c1658250t92 = C1658250t92.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this);
        sb.append(" unbind called ");
        c1658250t92.log(" StoryListPlayerView", StringBuilderCache.release(sb));
        StoryFeedViewModel storyFeedViewModel = this.j;
        Aweme aweme = this.l;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        C1655450t4W callback = this.x;
        storyFeedViewModel.getClass();
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (aid != null) {
            storyFeedViewModel.p.remove(aid);
        }
        this.p.dispose();
        this.i.reset();
    }

    @Override // com.ss.android.ugc.aweme.feed.ui.BaseFeedPlayerView
    public final void LJIILIIL() {
        boolean z;
        Aweme story;
        Aweme forwardItem;
        Video video;
        ImageInfo imageInfo;
        UrlModel labelLarge;
        StoryGroupStruct storyGroup;
        List<StoryStruct> storyList;
        StoryStruct storyStruct;
        IPinchViewModel iPinchViewModel;
        SmartImageView smartImageViewLJJIJIIJI;
        IPinchViewModel iPinchViewModel2 = this.k;
        if (iPinchViewModel2 != null && iPinchViewModel2.qr()) {
            z = true;
        } else {
            z = false;
        }
        String aid = null;
        originCover = null;
        UrlModel originCover = null;
        if (!z && (iPinchViewModel = this.k) != null && iPinchViewModel.We0() != null && (smartImageViewLJJIJIIJI = LJJIJIIJI()) != null) {
            smartImageViewLJJIJIIJI.setVisibility(8);
        }
        if (!this.j.il1(this.l, this.b.LJIIIIZZ)) {
            final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
            Aweme aweme = this.l;
            if (aweme != null && (storyGroup = aweme.getStoryGroup()) != null && (storyList = storyGroup.getStoryList()) != null && (storyStruct = (StoryStruct) CollectionsKt___CollectionsKt.firstOrNull((List) storyList)) != null && (story = storyStruct.getStory()) != null) {
                this.c.bind(story);
            } else {
                story = this.l;
                if (story != null) {
                }
                this.j.jl1(this.l).observeOn(AndroidSchedulers.mainThread()).doOnTerminate(new Action() { // from class: X.0t4j
                    @Override // io.reactivex.functions.Action
                    public final void run() {
                        SmartImageView smartImageViewLJJIJIIJI2;
                        if (booleanRef.element && (smartImageViewLJJIJIIJI2 = this.LJJIJIIJI()) != null) {
                            smartImageViewLJJIJIIJI2.setVisibility(8);
                        }
                    }
                }).subscribe(new AConsumerS120S0100000_33((Function1) new ALambdaS917S0100000_33(this, 150), 27), new AConsumerS120S0100000_33((Function1) AFLambdaS391S0000000_33.get$arr$(46), 27), new Action() { // from class: X.0t4c
                    @Override // io.reactivex.functions.Action
                    public final void run() {
                        C1658250t92.LIZ.log(" StoryListPlayerView", "loadProfileStoryList complete");
                    }
                });
                return;
            }
            SmartImageView smartImageViewLJJIJIIJI2 = LJJIJIIJI();
            if (smartImageViewLJJIJIIJI2 != null) {
                smartImageViewLJJIJIIJI2.setVisibility(0);
            }
            if (C21629519e6.LJJIJ(story)) {
                booleanRef.element = true;
                List<ImageInfo> imageInfos = story.getImageInfos();
                if (imageInfos != null && (imageInfo = (ImageInfo) CollectionsKt___CollectionsKt.firstOrNull((List) imageInfos)) != null && (labelLarge = imageInfo.getLabelLarge()) != null) {
                    LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(labelLarge));
                    lightenImageRequestBuilderLoad.into(LJJIJIIJI());
                    lightenImageRequestBuilderLoad.display();
                }
            } else {
                Video video2 = story.getVideo();
                if (video2 != null) {
                    C1659560tB9.LIZJ(story, LJJIJIIJI(), this.a);
                    LightenImageRequestBuilder lightenImageRequestBuilderLoad2 = Lighten.load(C2227308hI.LIZ(video2.getOriginCover()));
                    lightenImageRequestBuilderLoad2.into(LJJIJIIJI());
                    lightenImageRequestBuilderLoad2.display();
                } else if (story.isForwardAweme() && story.getForwardItem() != null && (forwardItem = story.getForwardItem()) != null && forwardItem.getVideo() != null) {
                    C1659560tB9.LIZJ(story.getForwardItem(), LJJIJIIJI(), this.a);
                    Aweme forwardItem2 = story.getForwardItem();
                    if (forwardItem2 != null && (video = forwardItem2.getVideo()) != null) {
                        originCover = video.getOriginCover();
                    }
                    LightenImageRequestBuilder lightenImageRequestBuilderLoad3 = Lighten.load(C2227308hI.LIZ(originCover));
                    lightenImageRequestBuilderLoad3.into(LJJIJIIJI());
                    lightenImageRequestBuilderLoad3.display();
                }
            }
            this.j.jl1(this.l).observeOn(AndroidSchedulers.mainThread()).doOnTerminate(new Action() { // from class: X.0t4j
                @Override // io.reactivex.functions.Action
                public final void run() {
                    SmartImageView smartImageViewLJJIJIIJI22;
                    if (booleanRef.element && (smartImageViewLJJIJIIJI22 = this.LJJIJIIJI()) != null) {
                        smartImageViewLJJIJIIJI22.setVisibility(8);
                    }
                }
            }).subscribe(new AConsumerS120S0100000_33((Function1) new ALambdaS917S0100000_33(this, 150), 27), new AConsumerS120S0100000_33((Function1) AFLambdaS391S0000000_33.get$arr$(46), 27), new Action() { // from class: X.0t4c
                @Override // io.reactivex.functions.Action
                public final void run() {
                    C1658250t92.LIZ.log(" StoryListPlayerView", "loadProfileStoryList complete");
                }
            });
            return;
        }
        int iVq = this.j.Vq(this.l);
        List<Aweme> listMG = this.j.MG(this.l);
        C1658250t92 c1658250t92 = C1658250t92.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("bind  wrappedAweme ");
        Aweme aweme2 = this.l;
        if (aweme2 != null) {
            aid = aweme2.getAid();
        }
        sb.append(aid);
        sb.append(" currentPosition ");
        sb.append(iVq);
        sb.append(" count ");
        sb.append(listMG.size());
        c1658250t92.log(" StoryListPlayerView", StringBuilderCache.release(sb));
        LJJJIL(listMG);
        LJJJI(this, listMG.size(), iVq);
        LJJII(iVq, false, false);
        LJJIJLIJ();
    }

    @Override // com.ss.android.ugc.aweme.feed.ui.BaseFeedPlayerView
    public final void LJIL(int i) {
        this.j.P = false;
    }

    @Override // com.ss.android.ugc.aweme.feed.ui.BaseFeedPlayerView
    public final void LJJIII(C1318760kJT dataCenter) {
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        this.f8536m = dataCenter;
    }

    public final void LJJJIL(List<? extends Aweme> list) {
        this.o = null;
        this.i.setData(list);
    }

    @Override // com.ss.android.ugc.aweme.feed.ui.BaseFeedPlayerView, com.ss.android.ugc.aweme.feed.adapter.IFeedPlayerView, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onRenderFirstFrame(PlayerFirstFrameEvent playerFirstFrameEvent) {
        SmartImageView smartImageViewLJJIJIIJI = LJJIJIIJI();
        if (smartImageViewLJJIJIIJI != null) {
            smartImageViewLJJIJIIJI.setVisibility(8);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.ui.BaseFeedPlayerView
    public final void onSelected(boolean z) {
        BaseFeedPlayerView baseFeedPlayerViewLJIILIIL;
        IFeedViewHolder iFeedViewHolderLIZJ = LIZJ();
        if ((iFeedViewHolderLIZJ instanceof VideoViewHolder) && (baseFeedPlayerViewLJIILIIL = ((BaseFeedVideoViewHolder) iFeedViewHolderLIZJ).LJIILIIL()) != null) {
            baseFeedPlayerViewLJIILIIL.onSelected(z);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.feed.ui.BaseFeedPlayerView
    public final void LJJIIJ(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        if (fragment.isAdded()) {
            QViewModelOwner qViewModelOwner = (QViewModelOwner) fragment;
            this.r = (FeedItemFragmentVM) ViewModelProviders.of(fragment, qViewModelOwner.getFactory()).get(FeedItemFragmentVM.class);
            this.s = (C1655810t56) ViewModelProviders.of(fragment, qViewModelOwner.getFactory()).get(C1655810t56.class);
            LJJIL(fragment);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x004e, code lost:
    
        if (r1 == (r0 - 1)) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x006c, code lost:
    
        if (r1 == 0) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x006f, code lost:
    
        r2 = r6.j;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0071, code lost:
    
        if (r2 == null) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0073, code lost:
    
        r0 = r6.l;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0075, code lost:
    
        if (r0 == null) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0077, code lost:
    
        r4 = r0.getAid();
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x007b, code lost:
    
        r1 = kotlin.TuplesKt.to(r4, java.lang.Boolean.valueOf(r7));
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, "params");
        r2.F.setValue(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x008d, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:?, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJIJ(boolean r7) {
        /*
            r6 = this;
            com.ss.android.ugc.aweme.aggregation.ui.adapter.FamiliarStoryListAdapter r1 = r6.i
            int r0 = r6.n
            com.ss.android.ugc.aweme.feed.model.Aweme r5 = r1.getItem(r0)
            com.bytedance.ies.ugc.aweme.photos.service.PhotosService r0 = com.bytedance.ies.ugc.aweme.photos.service.PhotosService.LIZIZ
            boolean r0 = r0.LIZ()
            r4 = 0
            r3 = 0
            r2 = 1
            if (r0 == 0) goto L50
            boolean r0 = X.C21629519e6.LJJJJI(r5)
            if (r0 == 0) goto L50
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r6.l
            if (r0 == 0) goto L90
            com.ss.android.ugc.aweme.feed.model.StoryGroupStruct r0 = r0.getStoryGroup()
        L21:
            boolean r0 = r0 instanceof com.ss.android.ugc.aweme.familiar.feed.api.model.MixGroupStruct
            if (r0 != 0) goto L50
            com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder r0 = r6.LIZJ()
            if (r0 == 0) goto L8e
            X.0t56 r0 = r0.getFeedFamiliarVM()
            if (r0 == 0) goto L8e
            com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData<java.lang.Integer> r0 = r0.z
            if (r0 == 0) goto L8e
            java.lang.Object r0 = r0.getValue()
            java.lang.Integer r0 = (java.lang.Integer) r0
            if (r0 == 0) goto L8e
            int r1 = r0.intValue()
        L41:
            if (r7 == 0) goto L6c
            if (r5 == 0) goto L6a
            java.util.List<com.ss.ugc.aweme.ImageUrlStruct> r0 = r5.images
            if (r0 == 0) goto L6a
            int r0 = r0.size()
        L4d:
            int r0 = r0 - r2
            if (r1 != r0) goto L6f
        L50:
            com.ss.android.ugc.aweme.aggregation.ui.adapter.FamiliarStoryListAdapter r0 = r6.i
            int r1 = r0.R
            if (r7 == 0) goto L60
            int r0 = r6.n
            int r0 = r0 + 1
            if (r0 >= r1) goto L5f
            r6.LJJII(r0, r2, r3)
        L5f:
            return
        L60:
            int r0 = r6.n
            if (r0 < r2) goto L5f
            int r0 = r0 + (-1)
            r6.LJJII(r0, r2, r3)
            return
        L6a:
            r0 = 0
            goto L4d
        L6c:
            if (r1 != 0) goto L6f
            goto L50
        L6f:
            com.ss.android.ugc.aweme.aggregation.vm.StoryFeedViewModel r2 = r6.j
            if (r2 == 0) goto L5f
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r6.l
            if (r0 == 0) goto L7b
            java.lang.String r4 = r0.getAid()
        L7b:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r7)
            kotlin.Pair r1 = kotlin.TuplesKt.to(r4, r0)
            java.lang.String r0 = "params"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            androidx.lifecycle.MutableLiveData<kotlin.Pair<java.lang.String, java.lang.Boolean>> r0 = r2.F
            r0.setValue(r1)
            return
        L8e:
            r1 = 0
            goto L41
        L90:
            r0 = r4
            goto L21
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.aggregation.ui.BaseFeedStoryListPlayerView.LJJIJ(boolean):void");
    }

    public void LJJIL(Fragment fragment) {
        QLiveData<C1690660tzJ> qLiveData;
        QLiveData<Boolean> qLiveData2;
        QLiveData<Boolean> qLiveData3;
        QLiveData<Boolean> qLiveData4;
        QLiveData<Boolean> qLiveData5;
        QLiveData<Boolean> qLiveData6;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        if (this.f8537t) {
            return;
        }
        this.f8537t = true;
        C1655810t56 c1655810t56 = this.s;
        if (c1655810t56 != null && (qLiveData6 = c1655810t56.g) != null) {
            qLiveData6.observe(fragment, new AObjectS170S0100000_33(this, 61));
        }
        C1655810t56 c1655810t562 = this.s;
        if (c1655810t562 != null && (qLiveData5 = c1655810t562.i) != null) {
            qLiveData5.observe(fragment, new AObjectS170S0100000_33(this, 62));
        }
        C1655810t56 c1655810t563 = this.s;
        if (c1655810t563 != null && (qLiveData4 = c1655810t563.E) != null) {
            qLiveData4.observe(fragment, new AObjectS170S0100000_33(this, 63));
        }
        C1655810t56 c1655810t564 = this.s;
        if (c1655810t564 != null && (qLiveData3 = c1655810t564.F) != null) {
            qLiveData3.observe(fragment, new AObserverS263S0100000_33(this, 68));
        }
        FeedItemFragmentVM feedItemFragmentVM = this.r;
        if (feedItemFragmentVM != null && (qLiveData2 = feedItemFragmentVM.c6) != null) {
            qLiveData2.observe(fragment, new AObserverS263S0100000_33(this, 69));
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("observe onHandleResumeP here and fragment hash is ");
        sb.append(fragment.hashCode());
        CrashlyticsWrapper.log("Moment_BaseFeedStoryListPlayerView", StringBuilderCache.release(sb));
        FeedItemFragmentVM feedItemFragmentVM2 = this.r;
        if (feedItemFragmentVM2 != null && (qLiveData = feedItemFragmentVM2.K4) != null) {
            qLiveData.observe(fragment, new AObserverS263S0100000_33(this, 70));
        }
        FragmentActivity activity = fragment.getActivity();
        if (activity != null) {
            this.k = FeedPinchService.INSTANCE.getPinchViewModel(activity, this.b.LJIIIIZZ);
            C1093450eS4.LIZ(activity);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x01b2  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x01be  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0180  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x019b  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x019d  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x01a0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJIJIIJIL(boolean r14) {
        /*
            Method dump skipped, instructions count: 494
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.aggregation.ui.BaseFeedStoryListPlayerView.LJJIJIIJIL(boolean):void");
    }

    @Override // com.ss.android.ugc.aweme.feed.ui.BaseFeedPlayerView
    public void LIZIZ(Aweme aweme, int i) {
        if (aweme == null) {
            return;
        }
        this.l = aweme;
        IPinchViewModel iPinchViewModel = this.k;
        if (iPinchViewModel != null) {
            iPinchViewModel.ft0();
        }
        String aid = null;
        this.j.px(this.l, false, null);
        this.i.Q = this.l;
        FamiliarFeedService.INSTANCE.getFamiliarStoryService().LIZLLL(false);
        this.o = null;
        StoryFeedViewModel storyFeedViewModel = this.j;
        Aweme aweme2 = this.l;
        if (aweme2 != null) {
            aid = aweme2.getAid();
        }
        C1655450t4W callback = this.x;
        storyFeedViewModel.getClass();
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (aid != null) {
            storyFeedViewModel.p.put(aid, callback);
            storyFeedViewModel.j.get(aid);
        }
        FeedPinchService feedPinchService = FeedPinchService.INSTANCE;
        feedPinchService.getPIPService().obsStoryEvent(this.b.LJ.getActivity(), this.y);
        IPinchViewModel pinchViewModel = feedPinchService.getPinchViewModel(this.b.LJ.getActivity(), this.b.LJIIIIZZ);
        if (pinchViewModel != null) {
            pinchViewModel.Md0(this.y);
        }
    }

    public final boolean LJJIIZ(int i, final IFeedViewHolder iFeedViewHolder) {
        final Aweme item;
        String aid;
        if (iFeedViewHolder == null || (item = this.i.getItem(i)) == null) {
            return false;
        }
        String aid2 = item.getAid();
        if (aid2 != null && aid2.length() > 4) {
            String aid3 = item.getAid();
            Aweme originalAweme = iFeedViewHolder.getOriginalAweme();
            if (originalAweme != null) {
                aid = originalAweme.getAid();
            } else {
                aid = null;
            }
            if (TextUtils.equals(aid3, aid) && item != iFeedViewHolder.getOriginalAweme()) {
                if (!Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
                    CrashlyticsWrapper.logExcludePoorDevice(4, " StoryListPlayerView", "adapterItemEqualHolderAweme bind view holder in child thread");
                }
                ThreadUtils.LIZIZ(new Runnable() { // from class: X.07lO
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        iFeedViewHolder.bind(item);
                    }
                });
            }
        }
        if (!Intrinsics.areEqual(item, iFeedViewHolder.getOriginalAweme()) && !C1657850t8O.LJ(i, iFeedViewHolder.getOriginalAweme())) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00d2 A[PHI: r9
      0x00d2: PHI (r9v4 boolean) = (r9v3 boolean), (r9v3 boolean), (r9v6 boolean) binds: [B:50:0x0178, B:29:0x00b0, B:31:0x00b4] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00d6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJJIIZI(int r11, boolean r12) {
        /*
            Method dump skipped, instructions count: 380
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.aggregation.ui.BaseFeedStoryListPlayerView.LJJIIZI(int, boolean):boolean");
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    public final void LJJIZ(Object obj, String key) {
        FeedItemFragmentVM feedItemFragmentVM;
        QLiveData<Integer> qLiveData;
        FeedItemFragmentVM feedItemFragmentVM2;
        QLiveData<Boolean> qLiveData2;
        QLiveData<String> qLiveData3;
        FeedItemFragmentVM feedItemFragmentVM3;
        QLiveData<String> qLiveData4;
        QArchLiveData<C1075890dzk> qArchLiveData;
        QLiveData<Integer> qLiveData5;
        C1655110t3y c1655110t3y;
        QLiveData<C1075890dzk> qLiveData6;
        FeedItemFragmentVM feedItemFragmentVM4;
        QLiveData<String> qLiveData7;
        FeedItemFragmentVM feedItemFragmentVM5;
        MutableSharedFlow<OptionsBean> mutableSharedFlow;
        FeedItemFragmentVM feedItemFragmentVM6;
        QLiveData<Boolean> qLiveData8;
        FeedItemFragmentVM feedItemFragmentVM7;
        QLiveData<Boolean> qLiveData9;
        C1655810t56 c1655810t56;
        QLiveData<Boolean> qLiveData10;
        FeedItemFragmentVM feedItemFragmentVM8;
        QLiveData<String> qLiveData11;
        FeedItemFragmentVM feedItemFragmentVM9;
        QLiveData<Aweme> qLiveData12;
        FeedItemFragmentVM feedItemFragmentVM10;
        QLiveData<Integer> qLiveData13;
        FeedItemFragmentVM feedItemFragmentVM11;
        QLiveData<String> qLiveData14;
        FeedItemFragmentVM feedItemFragmentVM12;
        QLiveData<String> qLiveData15;
        Intrinsics.checkNotNullParameter(key, "key");
        Object objValueOf = null;
        switch (key.hashCode()) {
            case -2058685350:
                if (key.equals("pausePlayAnimation") && (feedItemFragmentVM12 = this.r) != null && (qLiveData15 = feedItemFragmentVM12.f10066m) != null) {
                    qLiveData15.postValue("pausePlayAnimation");
                    break;
                }
                break;
            case -1661876786:
                if (key.equals("stopPlayAnimation") && (feedItemFragmentVM11 = this.r) != null && (qLiveData14 = feedItemFragmentVM11.f10066m) != null) {
                    qLiveData14.postValue("stopPlayAnimation");
                    break;
                }
                break;
            case -1634719923:
                if (key.equals("key_photos_current_position") && obj != null && (feedItemFragmentVM10 = this.r) != null && (qLiveData13 = feedItemFragmentVM10.H3) != null) {
                    qLiveData13.postValue(obj);
                    break;
                }
                break;
            case -1475411887:
                if (key.equals("handle_double_click") && obj != null && (feedItemFragmentVM9 = this.r) != null && (qLiveData12 = feedItemFragmentVM9.B) != null) {
                    qLiveData12.setValue(obj);
                    break;
                }
                break;
            case -1410821767:
                if (key.equals("video_on_pause_play") && obj != null && (feedItemFragmentVM8 = this.r) != null && (qLiveData11 = feedItemFragmentVM8.i) != 0) {
                    if (obj instanceof String) {
                        objValueOf = obj;
                    }
                    qLiveData11.postValue(objValueOf);
                    break;
                }
                break;
            case -1146665443:
                if (key.equals("show_familiar_follow_btn_widget") && obj != null && (c1655810t56 = this.s) != null && (qLiveData10 = c1655810t56.a) != null) {
                    qLiveData10.postValue(obj);
                    break;
                }
                break;
            case -904341062:
                if (key.equals("load_progress_bar") && obj != null && (feedItemFragmentVM7 = this.r) != null && (qLiveData9 = feedItemFragmentVM7.U) != null) {
                    qLiveData9.setValue(obj);
                    break;
                }
                break;
            case -11536432:
                if (key.equals("show_recommend_follow_btn_widget") && obj != null && (feedItemFragmentVM6 = this.r) != null && (qLiveData8 = feedItemFragmentVM6.V2) != null) {
                    qLiveData8.postValue(obj);
                    break;
                }
                break;
            case 117350960:
                if (key.equals("on_vote_option_selected") && (feedItemFragmentVM5 = this.r) != null && (mutableSharedFlow = feedItemFragmentVM5.d6) != 0) {
                    if (obj instanceof OptionsBean) {
                        objValueOf = obj;
                    }
                    mutableSharedFlow.tryEmit(objValueOf);
                    break;
                }
                break;
            case 175757201:
                if (key.equals("video_on_render_first_frame") && obj != null && (feedItemFragmentVM4 = this.r) != null && (qLiveData7 = feedItemFragmentVM4.k) != null) {
                    qLiveData7.setValue(obj);
                    break;
                }
                break;
            case 180021488:
                if (key.equals("key_story_event") && obj != null) {
                    C1075890dzk c1075890dzk = (C1075890dzk) obj;
                    if (!Intrinsics.areEqual(c1075890dzk.LIZ, "on_page_selected") && !Intrinsics.areEqual(c1075890dzk.LIZ, "on_page_unselected")) {
                        C1655810t56 c1655810t562 = this.s;
                        if (c1655810t562 != null && (qLiveData6 = c1655810t562.b) != null) {
                            qLiveData6.setValue(c1075890dzk);
                        }
                    } else {
                        C1655810t56 c1655810t563 = this.s;
                        if (c1655810t563 != null && (qArchLiveData = c1655810t563.s) != null) {
                            qArchLiveData.postValue(c1075890dzk);
                        }
                    }
                    if (Intrinsics.areEqual(c1075890dzk.LIZ, "on_page_selected")) {
                        Aweme aweme = this.l;
                        if (C21629519e6.LJIJI(aweme) && C21629519e6.LJIL(this.j.sw(aweme))) {
                            Object obj2 = c1075890dzk.LIZIZ;
                            if ((obj2 instanceof C1655110t3y) && (c1655110t3y = (C1655110t3y) obj2) != null) {
                                objValueOf = Integer.valueOf(c1655110t3y.LIZIZ);
                            }
                            C1655810t56 c1655810t564 = this.s;
                            if (c1655810t564 != null && (qLiveData5 = c1655810t564.x) != 0) {
                                qLiveData5.postValue(objValueOf);
                                break;
                            }
                        }
                    }
                }
                break;
            case 307897710:
                if (key.equals("startPlayAnimation") && (feedItemFragmentVM3 = this.r) != null && (qLiveData4 = feedItemFragmentVM3.f10066m) != null) {
                    qLiveData4.postValue("startPlayAnimation");
                    break;
                }
                break;
            case 601070058:
                if (key.equals("video_on_resume_play") && obj != null) {
                    FeedItemFragmentVM feedItemFragmentVM13 = this.r;
                    if (feedItemFragmentVM13 != null && (qLiveData3 = feedItemFragmentVM13.h) != 0) {
                        if (obj instanceof String) {
                            objValueOf = obj;
                        }
                        qLiveData3.postValue(objValueOf);
                    }
                    LJJIJL();
                    break;
                }
                break;
            case 800761863:
                if (key.equals("on_image_page_selected") && obj != null && (feedItemFragmentVM2 = this.r) != null && (qLiveData2 = feedItemFragmentVM2.T) != null) {
                    qLiveData2.setValue(obj);
                    break;
                }
                break;
            case 1712777270:
                if (key.equals("key_photos_download_count") && obj != null && (feedItemFragmentVM = this.r) != null && (qLiveData = feedItemFragmentVM.L0) != null) {
                    qLiveData.postValue(obj);
                    break;
                }
                break;
        }
        C1318760kJT c1318760kJT = this.f8536m;
        if (c1318760kJT != null) {
            c1318760kJT.bl1(obj, key);
        }
    }

    public static void LJJJI(BaseFeedStoryListPlayerView baseFeedStoryListPlayerView, int i, int i2) {
        baseFeedStoryListPlayerView.getClass();
        if (i > i2) {
            baseFeedStoryListPlayerView.LJJIZ(new C1075890dzk("on_total_count_change", new C1387970m76(i, i2, true)), "key_story_event");
        }
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [X.0t4K] */
    /* JADX WARN: Type inference failed for: r0v9, types: [X.0t4W] */
    public BaseFeedStoryListPlayerView(ViewGroup rootView, VideoViewHolderProducerParams params, VideoViewHolder wrapViewHolder) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(wrapViewHolder, "wrapViewHolder");
        this.a = rootView;
        this.b = params;
        this.c = wrapViewHolder;
        Context context = rootView.getContext();
        this.d = context;
        this.h = new InterfaceC2238708j8() { // from class: X.0t4K
            /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
            /* JADX WARN: Code restructure failed: missing block: B:11:0x002d, code lost:
            
                if (r1.equals("key_close_photos_safety_check") == false) goto L8;
             */
            /* JADX WARN: Code restructure failed: missing block: B:30:0x0071, code lost:
            
                if (r1.equals("on_play_completed") == false) goto L8;
             */
            /* JADX WARN: Code restructure failed: missing block: B:33:0x007a, code lost:
            
                if (r1.equals("key_photos_play_completed") == false) goto L8;
             */
            /* JADX WARN: Code restructure failed: missing block: B:40:0x0090, code lost:
            
                if (r1.equals("simulate_video_status") == false) goto L8;
             */
            /* JADX WARN: Code restructure failed: missing block: B:42:0x0093, code lost:
            
                r0 = r5.s;
             */
            /* JADX WARN: Code restructure failed: missing block: B:43:0x0095, code lost:
            
                if (r0 == null) goto L67;
             */
            /* JADX WARN: Code restructure failed: missing block: B:44:0x0097, code lost:
            
                r0 = r0.b;
             */
            /* JADX WARN: Code restructure failed: missing block: B:45:0x0099, code lost:
            
                if (r0 == null) goto L68;
             */
            /* JADX WARN: Code restructure failed: missing block: B:46:0x009b, code lost:
            
                r0.postValue(r4);
             */
            /* JADX WARN: Code restructure failed: missing block: B:48:0x009f, code lost:
            
                r2 = r5.i.getItem(r5.n);
             */
            /* JADX WARN: Code restructure failed: missing block: B:49:0x00a7, code lost:
            
                if (r2 == null) goto L58;
             */
            /* JADX WARN: Code restructure failed: missing block: B:50:0x00a9, code lost:
            
                r0 = X.C1ISK.LIZIZ.LJIILIIL();
             */
            /* JADX WARN: Code restructure failed: missing block: B:51:0x00af, code lost:
            
                if (r0 == null) goto L58;
             */
            /* JADX WARN: Code restructure failed: missing block: B:53:0x00b6, code lost:
            
                if (r0.LJI(r2) != true) goto L58;
             */
            /* JADX WARN: Code restructure failed: missing block: B:55:0x00be, code lost:
            
                if (com.ss.android.ugc.aweme.closefriends.service.MomentService.INSTANCE.LJIIIZ(r2) != false) goto L58;
             */
            /* JADX WARN: Code restructure failed: missing block: B:56:0x00c0, code lost:
            
                r5.LJJIJIIJIL(r5.e);
             */
            /* JADX WARN: Code restructure failed: missing block: B:58:0x00c6, code lost:
            
                r5.LJJIJIIJIL(true);
             */
            @Override // X.InterfaceC2238708j8
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void onInternalEvent(X.C21629419e5 r7) {
                /*
                    r6 = this;
                    int r1 = r7.LIZ
                    r0 = 56
                    if (r1 != r0) goto Lcb
                    java.lang.Object r4 = r7.LIZIZ
                    java.lang.String r0 = "null cannot be cast to non-null type com.ss.android.ugc.aweme.feed.event.StoryEvent"
                    kotlin.jvm.internal.Intrinsics.checkNotNull(r4, r0)
                    X.0dzk r4 = (X.C1075890dzk) r4
                    com.ss.android.ugc.aweme.aggregation.ui.BaseFeedStoryListPlayerView r5 = r6.a
                    r5.getClass()
                    if (r4 == 0) goto L26
                    java.lang.String r1 = r4.LIZ
                    int r0 = r1.hashCode()
                    switch(r0) {
                        case -385234319: goto L8a;
                        case 523745687: goto L7d;
                        case 980941982: goto L74;
                        case 1293554016: goto L6b;
                        case 1687280827: goto L30;
                        case 1734994354: goto L27;
                        default: goto L1f;
                    }
                L1f:
                    java.lang.String r1 = r4.LIZ
                    java.lang.Object r0 = r4.LIZIZ
                    r5.LJJIZ(r0, r1)
                L26:
                    return
                L27:
                    java.lang.String r0 = "key_close_photos_safety_check"
                    boolean r0 = r1.equals(r0)
                    if (r0 != 0) goto L93
                    goto L1f
                L30:
                    java.lang.String r0 = "on_progress_update"
                    boolean r0 = r1.equals(r0)
                    if (r0 == 0) goto L1f
                    java.lang.Object r3 = r4.LIZIZ
                    boolean r0 = r3 instanceof X.C1076240e0J
                    if (r0 == 0) goto L26
                    java.lang.String r0 = "null cannot be cast to non-null type com.ss.android.ugc.aweme.familiar.feed.api.story.model.StoryProgressParams"
                    kotlin.jvm.internal.Intrinsics.checkNotNull(r3, r0)
                    X.0e0J r3 = (X.C1076240e0J) r3
                    com.ss.android.ugc.aweme.aggregation.vm.StoryFeedViewModel r2 = r5.j
                    com.ss.android.ugc.aweme.feed.model.Aweme r1 = r5.l
                    int r0 = r3.LIZ
                    com.ss.android.ugc.aweme.feed.model.Aweme r0 = r2.hk(r0, r1)
                    if (r0 == 0) goto L69
                    java.lang.String r1 = r0.getAid()
                L55:
                    java.lang.String r0 = r3.LIZJ
                    boolean r0 = android.text.TextUtils.equals(r1, r0)
                    if (r0 == 0) goto L26
                    X.0t56 r0 = r5.s
                    if (r0 == 0) goto L26
                    com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData<X.0dzk> r0 = r0.b
                    if (r0 == 0) goto L26
                    r0.setValue(r4)
                    return
                L69:
                    r1 = 0
                    goto L55
                L6b:
                    java.lang.String r0 = "on_play_completed"
                    boolean r0 = r1.equals(r0)
                    if (r0 != 0) goto L9f
                    goto L1f
                L74:
                    java.lang.String r0 = "key_photos_play_completed"
                    boolean r0 = r1.equals(r0)
                    if (r0 != 0) goto L9f
                    goto L1f
                L7d:
                    java.lang.String r0 = "key_close_photos_play_completed"
                    boolean r0 = r1.equals(r0)
                    if (r0 == 0) goto L1f
                    r0 = 0
                    r5.LJJIJIIJIL(r0)
                    return
                L8a:
                    java.lang.String r0 = "simulate_video_status"
                    boolean r0 = r1.equals(r0)
                    if (r0 != 0) goto L93
                    goto L1f
                L93:
                    X.0t56 r0 = r5.s
                    if (r0 == 0) goto L26
                    com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData<X.0dzk> r0 = r0.b
                    if (r0 == 0) goto L26
                    r0.postValue(r4)
                    return
                L9f:
                    com.ss.android.ugc.aweme.aggregation.ui.adapter.FamiliarStoryListAdapter r1 = r5.i
                    int r0 = r5.n
                    com.ss.android.ugc.aweme.feed.model.Aweme r2 = r1.getItem(r0)
                    if (r2 == 0) goto Lc6
                    X.1ISK r0 = X.C1ISK.LIZIZ
                    X.0t9g r0 = r0.LJIILIIL()
                    if (r0 == 0) goto Lc6
                    boolean r1 = r0.LJI(r2)
                    r0 = 1
                    if (r1 != r0) goto Lc6
                    com.ss.android.ugc.aweme.closefriends.service.MomentService r0 = com.ss.android.ugc.aweme.closefriends.service.MomentService.INSTANCE
                    boolean r0 = r0.LJIIIZ(r2)
                    if (r0 != 0) goto Lc6
                    boolean r0 = r5.e
                    r5.LJJIJIIJIL(r0)
                    return
                Lc6:
                    r0 = 1
                    r5.LJJIJIIJIL(r0)
                    return
                Lcb:
                    com.ss.android.ugc.aweme.aggregation.ui.BaseFeedStoryListPlayerView r0 = r6.a
                    com.ss.android.ugc.aweme.feed.adapter.VideoViewHolderProducerParams r0 = r0.b
                    X.08j8<X.19e5> r0 = r0.LIZJ
                    r0.onInternalEvent(r7)
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1655330t4K.onInternalEvent(X.19e5):void");
            }
        };
        Context mContext = this.d;
        Intrinsics.checkNotNullExpressionValue(mContext, "mContext");
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        Intrinsics.checkNotNullExpressionValue(layoutInflaterFrom, "from(...)");
        this.i = new FamiliarStoryListAdapter(mContext, layoutInflaterFrom, this.h, params.LIZLLL, params.LJ, params.LJFF, params.LJI, params.LJII, false);
        Fragment fragment = params.LJ;
        this.j = C1657850t8O.LIZ(fragment, fragment, params.LJIIIIZZ);
        this.p = new CompositeDisposable();
        this.x = new InterfaceC1658600t9b() { // from class: X.0t4W
            @Override // X.InterfaceC1658600t9b
            public final void LIZJ() {
                BaseFeedStoryListPlayerView baseFeedStoryListPlayerView = this.LIZ;
                baseFeedStoryListPlayerView.LJJIIZI(baseFeedStoryListPlayerView.j.Vq(baseFeedStoryListPlayerView.l), false);
            }

            @Override // X.InterfaceC1658600t9b
            public final void LIZIZ(String str) {
                String aid;
                int i;
                BaseFeedStoryListPlayerView baseFeedStoryListPlayerView = this.LIZ;
                Aweme aweme = baseFeedStoryListPlayerView.l;
                if (aweme != null) {
                    aid = aweme.getAid();
                } else {
                    aid = null;
                }
                if (TextUtils.equals(str, aid)) {
                    int i2 = baseFeedStoryListPlayerView.n;
                    if (i2 >= 0 && i2 < baseFeedStoryListPlayerView.j.o90(baseFeedStoryListPlayerView.l)) {
                        i = baseFeedStoryListPlayerView.n;
                    } else {
                        i = 0;
                    }
                    baseFeedStoryListPlayerView.j.XV0(i, baseFeedStoryListPlayerView.l);
                    baseFeedStoryListPlayerView.LJJJIL(baseFeedStoryListPlayerView.j.MG(baseFeedStoryListPlayerView.l));
                    baseFeedStoryListPlayerView.LJJII(i, false, false);
                }
            }

            @Override // X.InterfaceC1658600t9b
            public final void LIZ(int i) {
                BaseFeedStoryListPlayerView baseFeedStoryListPlayerView = this.LIZ;
                baseFeedStoryListPlayerView.LJJJIL(baseFeedStoryListPlayerView.j.MG(baseFeedStoryListPlayerView.l));
                EventBusWrapper.post(new C985903mY());
                BaseFeedStoryListPlayerView baseFeedStoryListPlayerView2 = this.LIZ;
                baseFeedStoryListPlayerView2.j.hk(i, baseFeedStoryListPlayerView2.l);
                BaseFeedStoryListPlayerView baseFeedStoryListPlayerView3 = this.LIZ;
                List<Aweme> listMG = baseFeedStoryListPlayerView3.j.MG(baseFeedStoryListPlayerView3.l);
                BaseFeedStoryListPlayerView baseFeedStoryListPlayerView4 = this.LIZ;
                int size = listMG.size();
                int i2 = this.LIZ.n;
                baseFeedStoryListPlayerView4.getClass();
                if (size > i2) {
                    baseFeedStoryListPlayerView4.LJJIZ(new C1075890dzk("on_total_count_change", new C1387970m76(size, i2, false)), "key_story_event");
                }
            }
        };
        this.y = new AObjectS170S0100000_33(this, 64);
    }
}
