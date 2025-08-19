package com.ss.android.ugc.aweme.feed.adapter;

import X.C09EF;
import X.C1081320e8V;
import X.C21629419e5;
import X.C21629519e6;
import X.InterfaceC1659530tB6;
import X.InterfaceC2238708j8;
import X.InterfaceC8236033n;
import X.InterfaceC8237033o;
import X.InterfaceC928600aAB;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.familiar.feed.api.FamiliarFeedService;
import com.ss.android.ugc.aweme.feed.feedtypeconfig.LiveDetailAdPreviewConfig;
import com.ss.android.ugc.aweme.feed.feedtypeconfig.LiveFeedTreasureBoxConfig;
import com.ss.android.ugc.aweme.feed.feedtypeconfig.LiveViewHolderTypeConfig;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.BaseFeedPageParams;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.model.VideoUrlModel;
import com.ss.android.ugc.aweme.feed.quick.uimodule.extension.FeedConfigExt;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.im.sdk.providedservices.ExternalIMServiceImpl;
import com.ss.android.ugc.aweme.im.sdk.service.IMMsgViewHolderTypeConfig;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.share.ShareDependService;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS353S0000000_1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class ReversionForwardFeedDetailPagerAdapter extends AbstractFeedAdapter {

    /* renamed from: O, reason: collision with root package name */
    public final ArrayList<Aweme> f9778O;
    public final boolean P;

    @Override // com.ss.android.ugc.aweme.feed.adapter.AbstractFeedAdapter
    public final List<Aweme> LJJJLIIL() {
        return this.f9778O;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.AbstractFeedAdapter
    public final boolean LJJLIIIJJIZ() {
        return this.P;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.AbstractFeedAdapter
    public final ImageViewHolderTypeConfig LJJJJZ() {
        return new ImageViewHolderTypeConfig(AFLambdaS353S0000000_1.get$arr$(207));
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.AbstractFeedAdapter
    public final VideoViewHolderTypeConfig LJJJLZIJ() {
        return new VideoViewHolderTypeConfig(AFLambdaS353S0000000_1.get$arr$(208));
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.AbstractFeedAdapter
    public final List<FeedTypeConfig> LJJJ() {
        List<FeedTypeConfig> listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(DongCheDiVideoViewHolderTypeConfig.LJFF, LJJJLL());
        listMutableListOf.addAll(LJJJJIZL());
        if (ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false).getFeedExtensionService() != null) {
            IMMsgViewHolderTypeConfig iMMsgViewHolderTypeConfig = IMMsgViewHolderTypeConfig.LJFF;
            if ((iMMsgViewHolderTypeConfig instanceof FeedTypeConfig) && iMMsgViewHolderTypeConfig != null) {
                listMutableListOf.add(iMMsgViewHolderTypeConfig);
            }
        }
        if (LiveOuterService.LLLLLLIL().LJJJJI() != null) {
            LiveViewHolderTypeConfig liveViewHolderTypeConfig = LiveViewHolderTypeConfig.LJFF;
            if ((liveViewHolderTypeConfig instanceof FeedTypeConfig) && liveViewHolderTypeConfig != null) {
                listMutableListOf.add(liveViewHolderTypeConfig);
            }
            LiveDetailAdPreviewConfig liveDetailAdPreviewConfig = LiveDetailAdPreviewConfig.LJFF;
            if ((liveDetailAdPreviewConfig instanceof FeedTypeConfig) && liveDetailAdPreviewConfig != null) {
                listMutableListOf.add(liveDetailAdPreviewConfig);
            }
            LiveFeedTreasureBoxConfig liveFeedTreasureBoxConfig = LiveFeedTreasureBoxConfig.LJFF;
            if ((liveFeedTreasureBoxConfig instanceof FeedTypeConfig) && liveFeedTreasureBoxConfig != null) {
                listMutableListOf.add(liveFeedTreasureBoxConfig);
            }
        }
        return listMutableListOf;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.AbstractFeedAdapter, X.AbstractC1674020tYT
    public final Object LJJ(int i) {
        if (Intrinsics.areEqual(this.o.LIZIZ(), "chat")) {
            Aweme aweme = this.f9778O.get(i);
            Intrinsics.checkNotNullExpressionValue(aweme, "get(...)");
            return aweme;
        }
        return super.LJJ(i);
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.AbstractFeedAdapter
    public final void LJJJJI(int i) {
        if (i >= 0 && i < getCount()) {
            this.f9778O.remove(i);
            super.LJJJJI(i);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.AbstractFeedAdapter
    public final FeedImageViewHolder LJJJJJL(VideoViewHolderProducerParams params) {
        IFeedViewHolder iFeedViewHolderCreateViewHolder;
        Object next;
        FeedImageViewHolder feedImageViewHolder;
        Intrinsics.checkNotNullParameter(params, "params");
        ServiceManager.get();
        Set setCom_ss_android_ugc_aweme_feed_quick_uimodule_extension_FeedConfigExt = MonsterSingleTon.com_ss_android_ugc_aweme_feed_quick_uimodule_extension_FeedConfigExt(true);
        Intrinsics.checkNotNullExpressionValue(setCom_ss_android_ugc_aweme_feed_quick_uimodule_extension_FeedConfigExt, "getServices(...)");
        Iterator it = setCom_ss_android_ugc_aweme_feed_quick_uimodule_extension_FeedConfigExt.iterator();
        while (true) {
            iFeedViewHolderCreateViewHolder = null;
            if (it.hasNext()) {
                next = it.next();
                if (next instanceof InterfaceC8236033n) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        FeedConfigExt feedConfigExt = (FeedConfigExt) next;
        if (feedConfigExt != null) {
            iFeedViewHolderCreateViewHolder = feedConfigExt.createViewHolder(params);
        }
        if (!(iFeedViewHolderCreateViewHolder instanceof FeedImageViewHolder) || (feedImageViewHolder = (FeedImageViewHolder) iFeedViewHolderCreateViewHolder) == null) {
            return new FeedImageViewHolder(params);
        }
        return feedImageViewHolder;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.AbstractFeedAdapter
    public final VideoViewHolder LJJJJL(VideoViewHolderProducerParams params) {
        IFeedViewHolder iFeedViewHolderCreateViewHolder;
        Object next;
        VideoViewHolder videoViewHolder;
        Intrinsics.checkNotNullParameter(params, "params");
        ServiceManager.get();
        Set setCom_ss_android_ugc_aweme_feed_quick_uimodule_extension_FeedConfigExt = MonsterSingleTon.com_ss_android_ugc_aweme_feed_quick_uimodule_extension_FeedConfigExt(true);
        Intrinsics.checkNotNullExpressionValue(setCom_ss_android_ugc_aweme_feed_quick_uimodule_extension_FeedConfigExt, "getServices(...)");
        Iterator it = setCom_ss_android_ugc_aweme_feed_quick_uimodule_extension_FeedConfigExt.iterator();
        while (true) {
            iFeedViewHolderCreateViewHolder = null;
            if (it.hasNext()) {
                next = it.next();
                if (next instanceof InterfaceC8237033o) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        FeedConfigExt feedConfigExt = (FeedConfigExt) next;
        if (feedConfigExt != null) {
            iFeedViewHolderCreateViewHolder = feedConfigExt.createViewHolder(params);
        }
        if (!(iFeedViewHolderCreateViewHolder instanceof VideoViewHolder) || (videoViewHolder = (VideoViewHolder) iFeedViewHolderCreateViewHolder) == null) {
            return new VideoViewHolder(params);
        }
        return videoViewHolder;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.AbstractFeedAdapter
    public final Aweme LJJJJZI(int i) {
        Aweme aweme;
        if (i >= 0 && i < getCount() && i < this.f9778O.size()) {
            aweme = this.f9778O.get(i);
        } else {
            aweme = null;
        }
        if (this.P && C21629519e6.LJJLIIIJLJLI(aweme)) {
            return this.f9768J.sw(aweme);
        }
        return aweme;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.AbstractFeedAdapter
    public final Aweme LJJL(int i) {
        Aweme awemeLJJLI;
        if (i >= 0 && i < getCount() && i < this.f9778O.size()) {
            ShareDependService.LIZ.getClass();
            ShareDependService shareDependServiceLIZ = C1081320e8V.LIZ();
            Aweme aweme = this.f9778O.get(i);
            Intrinsics.checkNotNullExpressionValue(aweme, "get(...)");
            awemeLJJLI = shareDependServiceLIZ.LJJLI(aweme);
        } else {
            awemeLJJLI = null;
        }
        if (this.P && C21629519e6.LJJLIIIJLJLI(awemeLJJLI)) {
            return awemeLJJLI;
        }
        return LJJJJZI(i);
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.AbstractFeedAdapter, androidx.viewpager.widget.PagerAdapter
    public final int getItemPosition(Object any) {
        Intrinsics.checkNotNullParameter(any, "any");
        IFeedViewHolder iFeedViewHolderLJJJZ = LJJJZ(any);
        int count = getCount();
        for (int i = 0; i < count; i++) {
            Aweme awemeLJJL = LJJL(i);
            if (awemeLJJL != null && iFeedViewHolderLJJJZ != null && AbstractFeedAdapter.LJJLIIIJJI(iFeedViewHolderLJJJZ, awemeLJJL) && LJJJI(iFeedViewHolderLJJJZ, awemeLJJL)) {
                return i;
            }
        }
        return -2;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.AbstractFeedAdapter, X.C1EYU
    public final int getItemViewType(int i) {
        Aweme forwardItem;
        Integer numValueOf;
        Aweme forwardItem2;
        Aweme item = getItem(i);
        if (item != null) {
            if (C09EF.LIZIZ(this.o.LIZIZ()) && (forwardItem2 = item.getForwardItem()) != null && forwardItem2.getForwardItem() != null) {
                forwardItem = item.getForwardItem();
                Intrinsics.checkNotNull(forwardItem);
            } else {
                forwardItem = item;
            }
            if (forwardItem.isForwardAweme() && forwardItem.getForwardItem() != null) {
                Aweme forwardItem3 = item.getForwardItem();
                if (forwardItem3 != null && (numValueOf = Integer.valueOf(forwardItem3.getAwemeType())) != null && numValueOf.intValue() == 2) {
                    return 1;
                }
                return 0;
            }
        }
        return super.getItemViewType(i);
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x00ff  */
    @Override // com.ss.android.ugc.aweme.feed.adapter.AbstractFeedAdapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void setData(java.util.List<? extends com.ss.android.ugc.aweme.feed.model.Aweme> r8) {
        /*
            Method dump skipped, instructions count: 294
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.adapter.ReversionForwardFeedDetailPagerAdapter.setData(java.util.List):void");
    }

    public static void LJJLJ(Aweme aweme, boolean z) {
        String str;
        Aweme forwardItem;
        if (z) {
            str = "OriginAweme";
        } else {
            str = "CopyAweme";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("im_video_play: aweme can't play, ");
        sb.append(str);
        sb.append("_Info: ");
        sb.append(LJJLJLI(aweme, "o"));
        sb.append(' ');
        sb.append(LJJLJLI(aweme.getForwardItem(), "f"));
        sb.append(' ');
        Aweme forwardItem2 = aweme.getForwardItem();
        if (forwardItem2 != null) {
            forwardItem = forwardItem2.getForwardItem();
        } else {
            forwardItem = null;
        }
        sb.append(LJJLJLI(forwardItem, "ff"));
        CrashlyticsWrapper.log(StringBuilderCache.release(sb));
    }

    public static final String LJJLJLI(Aweme aweme, String str) {
        boolean z;
        String aid;
        boolean z2;
        String nickname;
        String authorUid;
        Video video;
        VideoUrlModel playAddr;
        List<String> urlList;
        User author;
        StringBuilder sb = StringBuilderCache.get();
        sb.append('(');
        sb.append(str);
        sb.append(") null?: ");
        boolean z3 = true;
        if (aweme == null) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        sb.append(", id: ");
        String str2 = null;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        sb.append(", u: ");
        if (aweme != null && aweme.getAuthor() != null) {
            z2 = false;
        } else {
            z2 = true;
        }
        sb.append(z2);
        sb.append(", un: ");
        if (aweme != null && (author = aweme.getAuthor()) != null) {
            nickname = author.getNickname();
        } else {
            nickname = null;
        }
        sb.append(nickname);
        sb.append(", uid: ");
        if (aweme != null) {
            authorUid = aweme.getAuthorUid();
        } else {
            authorUid = null;
        }
        sb.append(authorUid);
        sb.append(", pl: ");
        if (aweme != null && aweme.getVideo() != null) {
            z3 = false;
        }
        sb.append(z3);
        sb.append(", pladrr: ");
        if (aweme != null && (video = aweme.getVideo()) != null && (playAddr = video.getPlayAddr()) != null && (urlList = playAddr.getUrlList()) != null) {
            str2 = (String) CollectionsKt___CollectionsKt.getOrNull(urlList, 0);
        }
        sb.append(str2);
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0079  */
    @Override // com.ss.android.ugc.aweme.feed.adapter.AbstractFeedAdapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int LJJLIIJ(int r10, boolean r11) {
        /*
            Method dump skipped, instructions count: 256
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.adapter.ReversionForwardFeedDetailPagerAdapter.LJJLIIJ(int, boolean):int");
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.AbstractFeedAdapter, X.AbstractC1674020tYT
    public final boolean LJJI(int i, Object obj, int i2, Object obj2) {
        String aid;
        Aweme aweme;
        Aweme aweme2;
        boolean zLJJI = super.LJJI(i, obj, i2, obj2);
        if (zLJJI && Intrinsics.areEqual(this.o.LIZIZ(), "chat")) {
            String aid2 = null;
            if ((obj instanceof Aweme) && (aweme2 = (Aweme) obj) != null) {
                aid = aweme2.getAid();
            } else {
                aid = null;
            }
            if ((obj2 instanceof Aweme) && (aweme = (Aweme) obj2) != null) {
                aid2 = aweme.getAid();
            }
            return Intrinsics.areEqual(aid, aid2);
        }
        return zLJJI;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReversionForwardFeedDetailPagerAdapter(Context context, LayoutInflater inflater, InterfaceC2238708j8<C21629419e5> listener, InterfaceC1659530tB6 feedContext, Fragment fragment, View.OnTouchListener tapTouchListener, BaseFeedPageParams baseFeedPageParams, InterfaceC928600aAB iHandlePlay) {
        super(context, inflater, listener, feedContext, fragment, tapTouchListener, baseFeedPageParams, iHandlePlay);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(listener, "listener");
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(tapTouchListener, "tapTouchListener");
        Intrinsics.checkNotNullParameter(baseFeedPageParams, "baseFeedPageParams");
        Intrinsics.checkNotNullParameter(iHandlePlay, "iHandlePlay");
        this.f9778O = new ArrayList<>();
        this.P = FamiliarFeedService.INSTANCE.getFamiliarStoryService().LJIIIIZZ(baseFeedPageParams.LIZIZ());
    }
}
