package com.ss.android.ugc.aweme.feed.adapter.snapshot;

import X.C1673990tYQ;
import X.C1EYW;
import X.C21629419e5;
import X.InterfaceC1659530tB6;
import X.InterfaceC20176913qO;
import X.InterfaceC2238708j8;
import X.InterfaceC928600aAB;
import android.content.Context;
import android.graphics.SurfaceTexture;
import android.view.LayoutInflater;
import android.view.Surface;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.common.widget.VerticalViewPager;
import com.ss.android.ugc.aweme.experiment.VideoSnapshotTimeoutExp;
import com.ss.android.ugc.aweme.experiment.ViewPagerPopulateOptAB;
import com.ss.android.ugc.aweme.feed.adapter.ForwardSupportedFullFeedPagerAdapter;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.adapter.snapshot.VideoSnapshotAbility;
import com.ss.android.ugc.aweme.feed.controller.FeedPlayerWrapperV3;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.BaseFeedPageParams;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.video.IPlayerManager;
import com.ss.android.ugc.aweme.video.resolution.ResolutionWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.playerkit.videoview.VideoSurfaceHolder;
import com.ss.android.ugc.playerkit.videoview.VideoSurfaceHolderImpl;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS122S0201000_33;
import kotlin.jvm.internal.ALambdaS917S0100000_33;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes28.dex */
public final class VideoSnapshotAdapter extends ForwardSupportedFullFeedPagerAdapter {
    public boolean Q;
    public final VideoSnapshotAbility R;

    @Override // com.ss.android.ugc.aweme.feed.adapter.AbstractFeedAdapter, androidx.viewpager.widget.PagerAdapter
    public final int getCount() {
        int count = super.getCount();
        VideoSnapshotAbility videoSnapshotAbility = this.R;
        if (videoSnapshotAbility != null && videoSnapshotAbility.LIZLLL == 2) {
            return RangesKt___RangesKt.coerceAtMost(count, 1);
        }
        return count;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.AbstractFeedAdapter, androidx.viewpager.widget.PagerAdapter
    public final void notifyDataSetChanged() {
        VideoSnapshotAbility videoSnapshotAbility = this.R;
        if (videoSnapshotAbility != null && videoSnapshotAbility.LIZLLL == 2) {
            View view = videoSnapshotAbility.LIZJ.K;
            Intrinsics.checkNotNull(view, "null cannot be cast to non-null type com.ss.android.ugc.aweme.common.widget.VerticalViewPager");
            ((VerticalViewPager) view).u4 = new C1673990tYQ(videoSnapshotAbility);
        }
        super.notifyDataSetChanged();
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.AbstractFeedAdapter, X.C1EYY
    public final void LJIJJ(C1EYW<Aweme, IFeedViewHolder> lazyItem) {
        Intrinsics.checkNotNullParameter(lazyItem, "lazyItem");
        if (lazyItem.LIZ == 0) {
            this.Q = true;
        }
        super.LJIJJ(lazyItem);
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.ForwardSupportedFullFeedPagerAdapter, com.ss.android.ugc.aweme.feed.adapter.AbstractFeedAdapter, androidx.viewpager.widget.PagerAdapter
    public final int getItemPosition(Object any) {
        View view;
        Intrinsics.checkNotNullParameter(any, "any");
        if (this.R != null && LJJJZ(any) == null && (any instanceof View) && (view = (View) any) != null && view.getTag(R.id.iig) != null) {
            return -1;
        }
        return super.getItemPosition(any);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00c2  */
    @Override // com.ss.android.ugc.aweme.feed.adapter.ForwardSupportedFullFeedPagerAdapter, com.ss.android.ugc.aweme.feed.adapter.AbstractFeedAdapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void setData(java.util.List<? extends com.ss.android.ugc.aweme.feed.model.Aweme> r8) {
        /*
            r7 = this;
            com.ss.android.ugc.aweme.feed.adapter.snapshot.VideoSnapshotAbility r3 = r7.R
            if (r3 == 0) goto L44
            boolean r1 = com.ss.android.ugc.aweme.feed.adapter.snapshot.VideoSnapshotAbility.LJII
            r0 = 0
            r4 = 1
            if (r1 == 0) goto L3d
            com.ss.android.ugc.aweme.feed.adapter.snapshot.VideoSnapshotAbility.LJII = r0
            if (r8 == 0) goto L3d
            boolean r0 = r8.isEmpty()
            r0 = r0 ^ 1
            if (r0 != r4) goto L3d
            int r0 = r3.LIZLLL
            if (r0 != 0) goto L3d
            java.lang.Object r2 = kotlin.collections.CollectionsKt.firstOrNull(r8)
            com.ss.android.ugc.aweme.feed.model.Aweme r2 = (com.ss.android.ugc.aweme.feed.model.Aweme) r2
            if (r2 == 0) goto L3d
            int r1 = r2.getAwemeType()
            if (r1 == 0) goto L2b
            r0 = 4
            if (r1 != r0) goto L3d
        L2b:
            com.ss.android.ugc.aweme.feed.model.AwemeSplashInfo r0 = com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils.LJIILLIIL(r2)
            if (r0 == 0) goto L48
            java.lang.String r0 = r0.getAwesomeSplashId()
            if (r0 == 0) goto L48
            int r0 = r0.length()
            if (r0 <= 0) goto L48
        L3d:
            int r0 = r3.LIZLLL
            if (r0 != 0) goto L44
            r3.LIZ(r4)
        L44:
            super.setData(r8)
            return
        L48:
            java.lang.Object r5 = kotlin.collections.CollectionsKt.firstOrNull(r8)
            com.ss.android.ugc.aweme.feed.model.Aweme r5 = (com.ss.android.ugc.aweme.feed.model.Aweme) r5
            if (r5 == 0) goto L66
            com.bytedance.ies.ugc.aweme.commercialize.splash.service.ISplashAdService r2 = com.bytedance.ies.ugc.aweme.commercialize.splash.service.SplashAdServices.getSplashAdService()
            androidx.fragment.app.Fragment r0 = r3.LIZ
            androidx.fragment.app.FragmentActivity r1 = r0.getActivity()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
            java.lang.String r0 = r3.LIZIZ
            boolean r0 = r2.LJJI(r1, r5, r0, r4)
            if (r0 == 0) goto L66
            goto L3d
        L66:
            kotlin.Lazy r0 = r3.LJFF
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L3d
            int r0 = r8.size()
            java.lang.String r2 = "XXCP"
            r6 = 0
            r1 = 2
            if (r0 != r4) goto Lc2
            java.lang.Object r0 = kotlin.collections.CollectionsKt.firstOrNull(r8)
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = (com.ss.android.ugc.aweme.feed.model.Aweme) r0
            if (r0 == 0) goto Lc0
            java.lang.String r5 = r0.getAid()
        L8a:
            com.ss.android.ugc.aweme.feed.cache.FeedCacheLoader r0 = com.ss.android.ugc.aweme.feed.cache.FeedCacheLoader.LIZ
            r0.getClass()
            java.lang.String r0 = com.ss.android.ugc.aweme.feed.cache.FeedCacheLoader.LJFF()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r0)
            if (r0 == 0) goto Lc2
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.experiment.VideoSnapshotExp.LIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            r0 = r0 & 1
            if (r0 != r4) goto Lc2
            java.lang.String r0 = "缓存场景开启"
            com.bytedance.android.ug.Log.d(r2, r0)
            java.lang.Object r0 = kotlin.collections.CollectionsKt.firstOrNull(r8)
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = (com.ss.android.ugc.aweme.feed.model.Aweme) r0
            if (r0 == 0) goto Lba
            java.lang.String r6 = r0.getAid()
        Lba:
            com.ss.android.ugc.aweme.experiment.VideoSnapshotExp.LIZIZ = r6
            r3.LIZ(r1)
            goto L44
        Lc0:
            r5 = r6
            goto L8a
        Lc2:
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.experiment.VideoSnapshotExp.LIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            r0 = r0 & 2
            if (r0 != r1) goto L3d
            java.lang.Object r0 = kotlin.collections.CollectionsKt.firstOrNull(r8)
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = (com.ss.android.ugc.aweme.feed.model.Aweme) r0
            if (r0 == 0) goto Lde
            java.lang.String r6 = r0.getAid()
        Lde:
            com.ss.android.ugc.aweme.experiment.VideoSnapshotExp.LIZIZ = r6
            r3.LIZ(r1)
            java.lang.String r0 = "首刷请求场景开启"
            com.bytedance.android.ug.Log.d(r2, r0)
            goto L44
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.adapter.snapshot.VideoSnapshotAdapter.setData(java.util.List):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [T, java.lang.Object] */
    @Override // com.ss.android.ugc.aweme.feed.adapter.AbstractFeedAdapter, X.C1EYU
    public final View LJJIJIIJI(final int i, final int i2, View view, final ViewGroup parent) {
        int itemViewType;
        Intrinsics.checkNotNullParameter(parent, "parent");
        final VideoSnapshotAbility videoSnapshotAbility = this.R;
        if (videoSnapshotAbility != null && videoSnapshotAbility.LIZLLL == 2) {
            if (ViewPagerPopulateOptAB.LIZJ) {
                itemViewType = i2;
            } else {
                itemViewType = getItemViewType(i);
            }
            final Aweme item = getItem(i);
            ALambdaS122S0201000_33 aLambdaS122S0201000_33 = new ALambdaS122S0201000_33(this, itemViewType, parent, 1);
            final Function1<View, Unit> function1 = new Function1<View, Unit>() { // from class: com.ss.android.ugc.aweme.feed.adapter.snapshot.VideoSnapshotAdapter$getView$1$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(View view2) {
                    View itemView = view2;
                    Intrinsics.checkNotNullParameter(itemView, "itemView");
                    if (this.this$0.f9769m.isAdded()) {
                        VideoSnapshotAdapter videoSnapshotAdapter = this.this$0;
                        if (!videoSnapshotAdapter.Q) {
                            super/*com.ss.android.ugc.aweme.feed.adapter.AbstractFeedAdapter*/.LJJIJIIJI(i, i2, itemView, parent);
                        }
                    }
                    return Unit.INSTANCE;
                }
            };
            ThreadUtils.LIZJ(((Number) VideoSnapshotTimeoutExp.LIZ.getValue()).longValue(), new Runnable() { // from class: X.0tYP
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    videoSnapshotAbility.LIZ(1);
                }
            });
            if (item != null && itemViewType == 0) {
                final Ref.ObjectRef objectRef = new Ref.ObjectRef();
                objectRef.element = view;
                if (!videoSnapshotAbility.LJ) {
                    videoSnapshotAbility.LJ = true;
                    ?? Invoke = aLambdaS122S0201000_33.invoke();
                    objectRef.element = Invoke;
                    ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((View) Invoke, R.id.pr2);
                    if (viewGroup.getTag(R.id.iil) == null) {
                        final VideoSurfaceHolderImpl videoSurfaceHolderImplLJIIJ = VideoSurfaceHolderImpl.LJIIJ(viewGroup, true);
                        viewGroup.setTag(R.id.iil, videoSurfaceHolderImplLJIIJ);
                        videoSurfaceHolderImplLJIIJ.a.LJ(new InterfaceC20176913qO() { // from class: X.0tYZ
                            @Override // X.InterfaceC20176913qO
                            public final void onSurfaceDestroyed() {
                            }

                            @Override // X.InterfaceC20176913qO
                            public final void onSurfaceDestroyed(InterfaceC20093313cu interfaceC20093313cu, Surface surface) {
                            }

                            @Override // X.InterfaceC20176913qO
                            public final /* synthetic */ void onSurfaceTextureSizeChanged(int i3, int i4) {
                            }

                            @Override // X.InterfaceC20176913qO
                            public final void onSurfaceTextureSizeChanged(InterfaceC20093313cu interfaceC20093313cu, Surface surface, int i3, int i4) {
                            }

                            @Override // X.InterfaceC20176913qO
                            public final void onSurfaceTextureUpdated(InterfaceC20093313cu interfaceC20093313cu, SurfaceTexture surfaceTexture) {
                            }

                            @Override // X.InterfaceC20176913qO
                            public final /* synthetic */ void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
                            }

                            @Override // X.InterfaceC20176913qO
                            public final void onSurfaceAvailable(int i3, int i4) {
                                VideoSnapshotAbility videoSnapshotAbility2 = videoSnapshotAbility;
                                Aweme aweme = item;
                                VideoSurfaceHolder videoSurfaceHolder = videoSurfaceHolderImplLJIIJ.a;
                                Intrinsics.checkNotNullExpressionValue(videoSurfaceHolder, "getWrapper(...)");
                                videoSnapshotAbility2.getClass();
                                if (aweme != null) {
                                    Object parent2 = videoSurfaceHolder.getView().getParent();
                                    Intrinsics.checkNotNull(parent2, "null cannot be cast to non-null type android.view.View");
                                    View view2 = (View) parent2;
                                    new C20279914Gs().LJIJJ(videoSurfaceHolder.getView().getContext(), aweme, videoSurfaceHolder.getView(), null, view2.getHeight(), view2.getWidth(), "");
                                    IPlayerManager iPlayerManagerLIZJ = C1690690tzM.LIZJ();
                                    C20077613aN c20077613aN = new C20077613aN(aweme.getVideo(), ResolutionWrapper.SuperHigh, 0, C1674090tYa.LIZ(), aweme.isMeteor());
                                    Video video = aweme.getVideo();
                                    if (video != null) {
                                        video.setSourceId(aweme.getAid());
                                    }
                                    FeedPlayerWrapperV3 feedPlayerWrapperV3 = (FeedPlayerWrapperV3) iPlayerManagerLIZJ;
                                    feedPlayerWrapperV3.setOnUIPlayListener(C2399771IqC.a);
                                    C2399771IqC.d = new ALambdaS917S0100000_33(videoSnapshotAbility2, 251);
                                    feedPlayerWrapperV3.LJLJJLL(c20077613aN);
                                    feedPlayerWrapperV3.setSurface(videoSurfaceHolder.getSurface());
                                }
                                videoSurfaceHolderImplLJIIJ.a.LJII(this);
                            }

                            @Override // X.InterfaceC20176913qO
                            public final void onSurfaceAvailable(InterfaceC20093313cu interfaceC20093313cu, Surface surface, int i3, int i4) {
                                onSurfaceAvailable(i3, i4);
                            }
                        });
                    }
                    ((View) objectRef.element).setTag(R.id.iig, new Object());
                    ((ArrayList) videoSnapshotAbility.LJI).add(new Runnable() { // from class: X.0tYN
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            function1.invoke(objectRef.element);
                            objectRef.element.setTag(R.id.iig, null);
                            View view2 = videoSnapshotAbility.LIZJ.K;
                            Intrinsics.checkNotNull(view2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.common.widget.VerticalViewPager");
                            ((VerticalViewPager) view2).u4 = null;
                        }
                    });
                }
                View view2 = (View) objectRef.element;
                if (view2 != null) {
                    return view2;
                }
            }
        }
        return super.LJJIJIIJI(i, i2, view, parent);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoSnapshotAdapter(Context context, LayoutInflater inflater, InterfaceC2238708j8<C21629419e5> listener, InterfaceC1659530tB6 feedContext, Fragment fragment, View.OnTouchListener tapTouchListener, BaseFeedPageParams baseFeedPageParams, InterfaceC928600aAB iHandlePlay) {
        super(context, inflater, listener, feedContext, fragment, tapTouchListener, baseFeedPageParams, iHandlePlay);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(listener, "listener");
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(tapTouchListener, "tapTouchListener");
        Intrinsics.checkNotNullParameter(baseFeedPageParams, "baseFeedPageParams");
        Intrinsics.checkNotNullParameter(iHandlePlay, "iHandlePlay");
        String strLIZIZ = baseFeedPageParams.LIZIZ();
        Intrinsics.checkNotNullExpressionValue(strLIZIZ, "getEventType(...)");
        this.R = new VideoSnapshotAbility(fragment, strLIZIZ, this);
    }
}
