package com.ss.android.ugc.aweme.closefriends.moment3.feed.view;

import X.C1300080jpL;
import X.C1EYW;
import X.C21629419e5;
import X.InterfaceC1023300ccv;
import X.InterfaceC1403140mVZ;
import X.InterfaceC1404590mXu;
import X.InterfaceC1659530tB6;
import X.InterfaceC2238708j8;
import X.InterfaceC8236033n;
import X.InterfaceC8237033o;
import X.InterfaceC928600aAB;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.closefriends.moment3.item.typeconfig.CloseFriendsMomentEmptyViewHolderTypeConfig;
import com.ss.android.ugc.aweme.closefriends.moment3.item.typeconfig.CloseFriendsTutorialViewHolderTypeConfig;
import com.ss.android.ugc.aweme.closefriends.moment3.item.typeconfig.MomentAudioTypeConfig;
import com.ss.android.ugc.aweme.closefriends.moment3.item.typeconfig.MomentLivePhotoViewHolderTypeConfig;
import com.ss.android.ugc.aweme.closefriends.moment3.item.typeconfig.NewMomentPhotosViewHolderTypeConfig;
import com.ss.android.ugc.aweme.closefriends.moment3.item.typeconfig.NewMomentVideoViewHolderTypeConfig;
import com.ss.android.ugc.aweme.feed.adapter.AbstractFeedAdapter;
import com.ss.android.ugc.aweme.feed.adapter.FeedImageViewHolder;
import com.ss.android.ugc.aweme.feed.adapter.FeedTypeConfig;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.adapter.ImageViewHolderTypeConfig;
import com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder;
import com.ss.android.ugc.aweme.feed.adapter.VideoViewHolderProducerParams;
import com.ss.android.ugc.aweme.feed.adapter.VideoViewHolderTypeConfig;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.BaseFeedPageParams;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.uimodule.extension.FeedConfigExt;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.closefriends.ICloseFriendsExternalService;
import com.ss.android.ugc.aweme.services.social.closefriends.INowCameraMobService;
import com.ss.android.ugc.aweme.utils.ObjectExtKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS353S0000000_1;
import kotlin.jvm.internal.ALambdaS502S0200000_29;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class MomentFeedPagerAdapter extends AbstractFeedAdapter {

    /* renamed from: O, reason: collision with root package name */
    public final InterfaceC1404590mXu f8929O;
    public final InterfaceC1403140mVZ P;
    public final List<InterfaceC1023300ccv> Q;

    @Override // com.ss.android.ugc.aweme.feed.adapter.AbstractFeedAdapter
    public final boolean LJJLIIIJILLIZJL() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.AbstractFeedAdapter
    public final List<InterfaceC1023300ccv> LJJJJLI() {
        return this.Q;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.AbstractFeedAdapter
    public final boolean LJJLIIIJJIZ() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.AbstractFeedAdapter
    public final ImageViewHolderTypeConfig LJJJJZ() {
        return new ImageViewHolderTypeConfig(AFLambdaS353S0000000_1.get$arr$(102));
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.AbstractFeedAdapter
    public final VideoViewHolderTypeConfig LJJJLZIJ() {
        return new VideoViewHolderTypeConfig(AFLambdaS353S0000000_1.get$arr$(103));
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.AbstractFeedAdapter
    public final List<FeedTypeConfig> LJJJ() {
        List<FeedTypeConfig> listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new FeedTypeConfig[]{new NewMomentPhotosViewHolderTypeConfig(), new NewMomentVideoViewHolderTypeConfig(), new MomentLivePhotoViewHolderTypeConfig(), new MomentAudioTypeConfig(), new CloseFriendsMomentEmptyViewHolderTypeConfig(new ALambdaS864S0100000_33(this, 179)), new CloseFriendsTutorialViewHolderTypeConfig(new ALambdaS864S0100000_33(this, 180))});
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listListOf, 10));
        for (FeedTypeConfig feedTypeConfig : listListOf) {
            arrayList.add(new FeedTypeConfig(feedTypeConfig.LIZ, feedTypeConfig.LIZIZ, feedTypeConfig.LIZJ, new ALambdaS502S0200000_29(feedTypeConfig, this, 17), feedTypeConfig.LJ));
        }
        return CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList);
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.AbstractFeedAdapter, X.C1EYY
    public final void LJIJJ(C1EYW<Aweme, IFeedViewHolder> lazyItem) {
        Intrinsics.checkNotNullParameter(lazyItem, "lazyItem");
        super.LJIJJ(lazyItem);
        IFeedViewHolder iFeedViewHolderLJJJZ = LJJJZ(lazyItem.LIZ());
        if (iFeedViewHolderLJJJZ == null) {
            Object obj = lazyItem.LJI;
            if (obj == null) {
                Intrinsics.throwUninitializedPropertyAccessException("holder");
                obj = Unit.INSTANCE;
            }
            iFeedViewHolderLJJJZ = (IFeedViewHolder) obj;
        }
        VideoItemParams videoItemParams = iFeedViewHolderLJJJZ.getVideoItemParams();
        InterfaceC1403140mVZ interfaceC1403140mVZ = this.P;
        if (interfaceC1403140mVZ != null) {
            interfaceC1403140mVZ.lr(new ALambdaS913S0100000_29(videoItemParams, 162));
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

    /* JADX WARN: Removed duplicated region for block: B:31:0x007b  */
    @Override // com.ss.android.ugc.aweme.feed.adapter.AbstractFeedAdapter, androidx.viewpager.widget.PagerAdapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int getItemPosition(java.lang.Object r8) {
        /*
            r7 = this;
            java.lang.String r0 = "any"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder r5 = r7.LJJJZ(r8)
            if (r5 == 0) goto L96
            int r6 = r7.getCount()
            r2 = 0
        L10:
            if (r2 >= r6) goto L96
            com.ss.android.ugc.aweme.feed.model.Aweme r3 = r7.LJJL(r2)
            if (r3 == 0) goto L4b
            boolean r0 = com.ss.android.ugc.aweme.feed.adapter.AbstractFeedAdapter.LJJLIIIJJI(r5, r3)
            if (r0 == 0) goto L4b
            java.lang.String r1 = r3.getSpotAid()
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r5.getWrappedOriginalAweme()
            r4 = 0
            if (r0 == 0) goto L5e
            java.lang.String r0 = r0.getSpotAid()
        L2d:
            boolean r0 = android.text.TextUtils.equals(r1, r0)
            if (r0 == 0) goto L4b
            boolean r0 = r7.LJJJI(r5, r3)
            if (r0 == 0) goto L4b
            boolean r0 = r5 instanceof com.ss.android.ugc.aweme.closefriends.moment3.base.BaseMomentFeedHolder
            r1 = -1
            if (r0 == 0) goto L4e
            r0 = r5
            com.ss.android.ugc.aweme.closefriends.moment3.base.BaseMomentFeedHolder r0 = (com.ss.android.ugc.aweme.closefriends.moment3.base.BaseMomentFeedHolder) r0
            com.ss.android.ugc.aweme.feed.model.VideoItemParams r0 = r0.o
            int r0 = r0.LJIJ()
        L47:
            if (r0 == r1) goto L60
            if (r2 == r0) goto L60
        L4b:
            int r2 = r2 + 1
            goto L10
        L4e:
            boolean r0 = r5 instanceof com.ss.android.ugc.aweme.player.base.BasicPlayerViewHolder
            if (r0 == 0) goto L60
            r0 = r5
            com.ss.android.ugc.aweme.player.base.BasicPlayerViewHolder r0 = (com.ss.android.ugc.aweme.player.base.BasicPlayerViewHolder) r0
            com.ss.android.ugc.aweme.feed.model.VideoItemParams r0 = r0.w
            if (r0 == 0) goto L60
            int r0 = r0.LJIJ()
            goto L47
        L5e:
            r0 = r4
            goto L2d
        L60:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "AbstractFeedAdapter aweme.aid = "
            r1.append(r0)
            java.lang.String r0 = r3.getAid()
            r1.append(r0)
            java.lang.String r0 = "  holder.aweme.aid = "
            r1.append(r0)
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r5.getWrappedOriginalAweme()
            if (r0 == 0) goto L7f
            java.lang.String r4 = r0.getAid()
        L7f:
            r1.append(r4)
            java.lang.String r0 = " aweme.requestId = "
            r1.append(r0)
            java.lang.String r0 = r3.getRequestId()
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            X.C1700920uFr.LIZ(r0)
            return r2
        L96:
            r0 = -2
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.closefriends.moment3.feed.view.MomentFeedPagerAdapter.getItemPosition(java.lang.Object):int");
    }

    @Override // X.C1EYU, androidx.viewpager.widget.PagerAdapter
    public final Object instantiateItem(ViewGroup container, int i) throws IllegalAccessException, IllegalArgumentException {
        ICloseFriendsExternalService iCloseFriendsExternalServiceCloseFriendsExternalService;
        INowCameraMobService nowCameraMobService;
        Intrinsics.checkNotNullParameter(container, "container");
        long jCurrentTimeMillis = System.currentTimeMillis();
        Object objInstantiateItem = super.instantiateItem(container, i);
        Intrinsics.checkNotNullExpressionValue(objInstantiateItem, "instantiateItem(...)");
        IExternalService orNull = IExternalService.Companion.getOrNull();
        if (orNull != null && (iCloseFriendsExternalServiceCloseFriendsExternalService = orNull.closeFriendsExternalService()) != null && (nowCameraMobService = iCloseFriendsExternalServiceCloseFriendsExternalService.getNowCameraMobService()) != null) {
            nowCameraMobService.mobSocialInstantiateItem(System.currentTimeMillis() - jCurrentTimeMillis);
        }
        return objInstantiateItem;
    }

    @Override // X.C1EYU, androidx.viewpager.widget.PagerAdapter
    public final void destroyItem(ViewGroup container, int i, Object object) {
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(object, "object");
        InterfaceC1403140mVZ interfaceC1403140mVZ = this.P;
        if (interfaceC1403140mVZ != null) {
            interfaceC1403140mVZ.lr(new ALambdaS502S0200000_29(this, object, 15));
        }
        super.destroyItem(container, i, object);
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.AbstractFeedAdapter, X.C1EYU
    public final View LJJIJIIJI(int i, int i2, View view, ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewLJJIJIIJI = super.LJJIJIIJI(i, i2, view, parent);
        InterfaceC1403140mVZ interfaceC1403140mVZ = this.P;
        if (interfaceC1403140mVZ != null) {
            interfaceC1403140mVZ.lr(new ALambdaS502S0200000_29(this, viewLJJIJIIJI, 16));
        }
        return viewLJJIJIIJI;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MomentFeedPagerAdapter(Context context, LayoutInflater inflater, InterfaceC2238708j8<C21629419e5> listener, InterfaceC1659530tB6 feedContext, Fragment fragment, View.OnTouchListener tapTouchListener, BaseFeedPageParams baseFeedPageParams, InterfaceC928600aAB iHandlePlay, InterfaceC1404590mXu momentFeedUnionContext) {
        InterfaceC1403140mVZ interfaceC1403140mVZ;
        super(context, inflater, listener, feedContext, fragment, tapTouchListener, baseFeedPageParams, iHandlePlay);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(listener, "listener");
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(tapTouchListener, "tapTouchListener");
        Intrinsics.checkNotNullParameter(baseFeedPageParams, "baseFeedPageParams");
        Intrinsics.checkNotNullParameter(iHandlePlay, "iHandlePlay");
        Intrinsics.checkNotNullParameter(momentFeedUnionContext, "momentFeedUnionContext");
        this.f8929O = momentFeedUnionContext;
        FragmentActivity fragmentActivityTryAsFragmentActivity = ObjectExtKt.tryAsFragmentActivity(context);
        if (fragmentActivityTryAsFragmentActivity != null) {
            interfaceC1403140mVZ = C1300080jpL.LIZ(fragmentActivityTryAsFragmentActivity).a;
        } else {
            interfaceC1403140mVZ = null;
        }
        this.P = interfaceC1403140mVZ;
        ArrayList arrayList = new ArrayList();
        arrayList.add(new InterfaceC1023300ccv() { // from class: X.0tLZ
            public static final /* synthetic */ int LIZ = 0;

            @Override // X.InterfaceC1023300ccv
            public final Aweme LIZ(C1023970ce0 params, Aweme aweme) {
                Intrinsics.checkNotNullParameter(params, "params");
                return aweme;
            }
        });
        this.Q = arrayList;
    }
}
