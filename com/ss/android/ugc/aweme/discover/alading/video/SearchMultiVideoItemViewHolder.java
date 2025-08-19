package com.ss.android.ugc.aweme.discover.alading.video;

import X.C0G0D;
import X.C0Y11;
import X.C0Y82;
import X.C0Y8U;
import X.C10838045p;
import X.C2227308hI;
import X.C865800Xr5;
import X.C869640XxH;
import X.C873060Y6r;
import X.C873560Y8p;
import X.InterfaceC1971307h6;
import X.InterfaceC871950Y2k;
import X.InterfaceC872300Y3t;
import X.InterfaceC873080Y6t;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.discover.alading.video.SearchMultiVideoItemViewHolder;
import com.ss.android.ugc.aweme.discover.mixfeed.player.video.SearchVideoView;
import com.ss.android.ugc.aweme.discover.model.VideoTag;
import com.ss.android.ugc.aweme.feed.adapter.FeedRecallHelper;
import com.ss.android.ugc.aweme.feed.bl.PlayStatusHelper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.ImageInfo;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.flowfeed.utils.a0;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.search.components.media.SearchVideoDataProvider;
import com.ss.android.ugc.aweme.search.utils.SearchTools;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS546S0200000_21;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import t.TimonTransmit;

/* loaded from: classes15.dex */
public abstract class SearchMultiVideoItemViewHolder extends RecyclerView.ViewHolder implements InterfaceC873080Y6t {
    public final InterfaceC872300Y3t a;
    public final a0 b;
    public final C0Y11 c;
    public final C0Y8U d;
    public C865800Xr5 e;
    public final ImageView f;
    public final ImageView g;
    public final ImageView h;
    public final Lazy i;
    public final C873060Y6r j;

    public abstract ImageView j2();

    public abstract SearchVideoView l2();

    public void m2(String clickStatus) {
        Intrinsics.checkNotNullParameter(clickStatus, "clickStatus");
    }

    @Override // X.InterfaceC872110Y3a
    public final void LJIIIIZZ() {
        k2().LJIIIIZZ();
    }

    public void LJIIIZ() {
        k2().LJIIIZ();
    }

    public void LJJLI() {
        k2().LJJLI();
    }

    public void onDestroy() {
        k2().onDestroy();
    }

    @Override // X.InterfaceC873080Y6t
    public final InterfaceC871950Y2k LJJJJL() {
        return k2().LJJJJL();
    }

    @Override // X.InterfaceC873080Y6t
    public final C0Y82 LLJL() {
        return k2().LLJL();
    }

    @Override // X.InterfaceC873080Y6t
    public final SearchVideoDataProvider T0() {
        return k2().T0();
    }

    public InterfaceC873080Y6t k2() {
        return (InterfaceC873080Y6t) this.i.getValue();
    }

    public final void o2() {
        int i;
        View view = this.itemView;
        if (view instanceof ViewGroup) {
            Intrinsics.checkNotNull(view, "null cannot be cast to non-null type android.view.ViewGroup");
            final ViewGroup viewGroup = (ViewGroup) view;
            if (this instanceof C873560Y8p) {
                i = R.layout.__res_0x7f0d11a0;
            } else {
                i = R.layout.__res_0x7f0d11a2;
            }
            final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(viewGroup.getContext()), i, viewGroup, false);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate == null) {
                return;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, new View.OnClickListener() { // from class: X.04g5
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    ViewEventTracker.onViewClick(view2);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view2);
                    } else {
                        OperateMonitor.onClick(view2, ViewOnClickListenerC1200604g5.class.getName());
                        LIZ(this, view2);
                    }
                }

                public static void LIZ(ViewOnClickListenerC1200604g5 viewOnClickListenerC1200604g5, View view2) {
                    String simpleName;
                    viewOnClickListenerC1200604g5.getClass();
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(viewOnClickListenerC1200604g5.toString());
                            sb.append(',');
                            if (view2 == null) {
                                simpleName = null;
                            } else {
                                simpleName = view2.getClass().getSimpleName();
                            }
                            sb.append(simpleName);
                            sb.append(',');
                            sb.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.ala.vi.SearchMultiVideoItemViewHolder$showRecallVideoView$1", "com_ss_android_ugc_aweme_discover_alading_video_SearchMultiVideoItemViewHolder$showRecallVideoView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
            TimonTransmit.android_view_View_post(viewGroup, new Runnable() { // from class: X.03XZ
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.getLayoutParams();
                    layoutParams.width = viewGroup.getWidth();
                    layoutParams.height = viewGroup.getHeight();
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, layoutParams);
                    viewGroup.addView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                }
            });
            setIsRecyclable(false);
        }
    }

    @Override // X.InterfaceC873080Y6t
    public final void LJJLL(InterfaceC871950Y2k interfaceC871950Y2k) {
        k2().LJJLL(interfaceC871950Y2k);
    }

    public void LJLJLLL(long j) {
        k2().LJLJLLL(j);
    }

    @Subscribe
    public final void recallVideo(C869640XxH event) {
        Aweme aweme;
        Intrinsics.checkNotNullParameter(event, "event");
        SearchVideoDataProvider searchVideoDataProviderT0 = T0();
        String aid = null;
        if (searchVideoDataProviderT0 != null && (aweme = searchVideoDataProviderT0.d) != null) {
            aid = aweme.getAid();
        }
        if (Intrinsics.areEqual(aid, event.LIZ)) {
            o2();
        }
    }

    public final void i2(Aweme aweme) {
        List<VideoTag> videoTags;
        ViewGroup viewGroup;
        C865800Xr5 c865800Xr5 = this.e;
        if (c865800Xr5 == null) {
            View view = this.itemView;
            if ((view instanceof ConstraintLayout) && (viewGroup = (ViewGroup) view) != null) {
                c865800Xr5 = new C865800Xr5(viewGroup, null, null, null);
                ConstraintLayout.LayoutParams layoutParams = new ConstraintLayout.LayoutParams(-2, -2);
                layoutParams.startToStart = 0;
                layoutParams.topToTop = 0;
                c865800Xr5.LJ = layoutParams;
                this.e = c865800Xr5;
            } else {
                return;
            }
        }
        Video video = aweme.getVideo();
        if (video != null) {
            videoTags = video.getVideoTags();
        } else {
            videoTags = null;
        }
        c865800Xr5.LIZIZ(videoTags, null);
    }

    public /* synthetic */ SearchMultiVideoItemViewHolder(View view, InterfaceC872300Y3t interfaceC872300Y3t, a0 a0Var, C0Y11 c0y11) {
        this(view, interfaceC872300Y3t, a0Var, c0y11, null);
    }

    public final void h2(Aweme item, SmartImageView coverView, Video video, String callerId) {
        Integer numValueOf;
        Float fValueOf;
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(coverView, "coverView");
        Intrinsics.checkNotNullParameter(callerId, "callerId");
        if (item.getSearchRecalled()) {
            o2();
            return;
        }
        coverView.setPlaceholderImage(R.drawable.__res_0x7f08423b);
        Lazy lazy = SearchTools.LIZ;
        UrlModel urlModelLIZJ = SearchTools.LIZJ(video);
        UrlModel labelThumb = null;
        if (urlModelLIZJ != null) {
            Video video2 = item.getVideo();
            if (video2 != null) {
                numValueOf = Integer.valueOf(video2.getHeight());
            } else {
                numValueOf = null;
            }
            float fLJI = C0G0D.LJI(numValueOf);
            if (item.getVideo() != null) {
                fValueOf = Float.valueOf(r0.getWidth());
            } else {
                fValueOf = null;
            }
            float fLJFF = fLJI / C0G0D.LJFF(fValueOf);
            if (fLJFF < 1.0f) {
                ViewGroup.LayoutParams layoutParams = coverView.getLayoutParams();
                int i = layoutParams.width;
                int i2 = (int) (i * fLJFF);
                layoutParams.width = i;
                layoutParams.height = i2;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(coverView, layoutParams);
                FrescoHelper.LIZLLL(coverView, urlModelLIZJ, i, i2, null);
                return;
            }
            FrescoHelper.LIZLLL(coverView, urlModelLIZJ, 0, 0, null);
            return;
        }
        if ((video == null || (labelThumb = video.getCover()) == null) && item.getImageInfos() != null) {
            List<ImageInfo> imageInfos = item.getImageInfos();
            Intrinsics.checkNotNull(imageInfos);
            if (imageInfos.size() > 1) {
                List<ImageInfo> imageInfos2 = item.getImageInfos();
                Intrinsics.checkNotNull(imageInfos2);
                labelThumb = imageInfos2.get(0).getLabelThumb();
            }
        }
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(labelThumb));
        lightenImageRequestBuilderLoad.callerId(callerId);
        lightenImageRequestBuilderLoad.into(coverView);
        lightenImageRequestBuilderLoad.display();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v19, types: [X.0Y6r] */
    public SearchMultiVideoItemViewHolder(View itemView, InterfaceC872300Y3t mContainerStatusProvider, a0 scrollManager, C0Y11 mPlayVideoObserver, C0Y8U c0y8u) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(mContainerStatusProvider, "mContainerStatusProvider");
        Intrinsics.checkNotNullParameter(scrollManager, "scrollManager");
        Intrinsics.checkNotNullParameter(mPlayVideoObserver, "mPlayVideoObserver");
        this.a = mContainerStatusProvider;
        this.b = scrollManager;
        this.c = mPlayVideoObserver;
        this.d = c0y8u;
        this.f = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.nbf);
        this.g = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.nad);
        this.h = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.m9n);
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS546S0200000_21(this, itemView, 21));
        itemView.setOutlineProvider(new C10838045p(itemView.getResources().getDimensionPixelOffset(R.dimen.__res_0x7f0709fc)));
        itemView.setClipToOutline(true);
        itemView.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: X.0Y6s
            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewDetachedFromWindow(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
                FeedRecallHelper feedRecallHelper = FeedRecallHelper.LIZ;
                C873060Y6r c873060Y6r = this.a.j;
                feedRecallHelper.getClass();
                FeedRecallHelper.LJIIIZ(c873060Y6r);
                EventBusWrapper.unregister(this.a);
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewAttachedToWindow(View v) {
                Aweme aweme;
                Intrinsics.checkNotNullParameter(v, "v");
                SearchVideoDataProvider searchVideoDataProviderT0 = this.a.T0();
                if (searchVideoDataProviderT0 == null || (aweme = searchVideoDataProviderT0.d) == null || !aweme.getSearchRecalled()) {
                    FeedRecallHelper feedRecallHelper = FeedRecallHelper.LIZ;
                    C873060Y6r c873060Y6r = this.a.j;
                    feedRecallHelper.getClass();
                    FeedRecallHelper.LJII(c873060Y6r);
                }
                EventBusWrapper.register(this.a);
            }
        });
        this.j = new InterfaceC1971307h6() { // from class: X.0Y6r
            @Override // X.InterfaceC1971307h6
            public final void LLLLLJLJLL(Set<String> aidSet) {
                String aid;
                Aweme aweme;
                PlayStatusHelper playStatusHelper;
                int i;
                Aweme aweme2;
                Intrinsics.checkNotNullParameter(aidSet, "aidSet");
                SearchMultiVideoItemViewHolder searchMultiVideoItemViewHolder = this.a;
                searchMultiVideoItemViewHolder.getClass();
                if (!CollectionUtils.isEmpty(aidSet)) {
                    SearchVideoDataProvider searchVideoDataProviderT0 = searchMultiVideoItemViewHolder.T0();
                    if (searchVideoDataProviderT0 != null && (aweme2 = searchVideoDataProviderT0.d) != null) {
                        aid = aweme2.getAid();
                    } else {
                        aid = null;
                    }
                    if (CollectionsKt___CollectionsKt.contains(aidSet, aid)) {
                        SearchVideoDataProvider searchVideoDataProviderT02 = searchMultiVideoItemViewHolder.T0();
                        if (searchVideoDataProviderT02 != null && (playStatusHelper = (PlayStatusHelper) searchVideoDataProviderT02.h.getValue()) != null && ((i = playStatusHelper.LIZ) == 1 || i == 2 || i == 4)) {
                            searchMultiVideoItemViewHolder.LJIIIZ();
                            searchMultiVideoItemViewHolder.o2();
                        }
                        SearchVideoDataProvider searchVideoDataProviderT03 = searchMultiVideoItemViewHolder.T0();
                        if (searchVideoDataProviderT03 != null && (aweme = searchVideoDataProviderT03.d) != null) {
                            aweme.setSearchRecalled(true);
                        }
                    }
                }
            }
        };
    }
}
