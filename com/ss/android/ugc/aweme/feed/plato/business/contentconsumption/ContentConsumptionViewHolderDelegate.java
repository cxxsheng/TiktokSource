package com.ss.android.ugc.aweme.feed.plato.business.contentconsumption;

import X.C1025120cfr;
import X.C1700300uEr;
import X.C21588719Uc;
import X.C21589719Um;
import X.InterfaceC1058130dX6;
import X.InterfaceC1058140dX7;
import X.InterfaceC1970007gt;
import X.InterfaceC2209508eQ;
import android.view.View;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.OnShowHeightChangeListener;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.generalvideoscaling.VideoScaleServiceImpl;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.videoscaling.VideoScalingParams;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import java.lang.ref.WeakReference;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class ContentConsumptionViewHolderDelegate implements InterfaceC1970007gt {
    public final WeakReference<VideoItemParams> LIZ;
    public final WeakReference<View> LIZIZ;
    public final WeakReference<View> LIZJ;

    public final void disableVideoPlayForMeteor() {
        QLiveData<Boolean> qLiveData;
        FeedItemFragmentVM feedItemVM = getFeedItemVM();
        if (feedItemVM != null && (qLiveData = feedItemVM.m4) != null) {
            qLiveData.postValue(Boolean.TRUE);
        }
    }

    public final View getRootView() {
        return this.LIZJ.get();
    }

    public final VideoItemParams getVideoItemParams() {
        return this.LIZ.get();
    }

    public final View getVideoView() {
        return this.LIZIZ.get();
    }

    public final FeedItemFragmentVM getFeedItemVM() {
        C1025120cfr c1025120cfr;
        VideoItemParams videoItemParams = getVideoItemParams();
        if (videoItemParams != null && (c1025120cfr = videoItemParams.feedItemFragment) != null && !c1025120cfr.isDetached() && c1025120cfr.getActivity() != null) {
            return (FeedItemFragmentVM) ViewModelProviders.of(c1025120cfr).get(FeedItemFragmentVM.class);
        }
        return null;
    }

    public final InterfaceC1058130dX6 getOnPanelHeightChangeListener(final Function1<? super C21588719Uc, Unit> function1) {
        return new InterfaceC1058130dX6() { // from class: X.19Uk
            @Override // X.InterfaceC1058130dX6
            public final void LIZ(C21588719Uc config) {
                String aid;
                Aweme aweme;
                Intrinsics.checkNotNullParameter(config, "config");
                config.LIZLLL = C14HE.LJIJ;
                Function1<C21588719Uc, Unit> function12 = function1;
                if (function12 != null) {
                    function12.invoke(config);
                }
                VideoItemParams videoItemParams = this.getVideoItemParams();
                if (videoItemParams != null && (aweme = videoItemParams.getAweme()) != null) {
                    aid = aweme.getAid();
                } else {
                    aid = null;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("getOnPanelHeightChangeListener onPanelHeightChange from: ");
                sb.append(config.LIZ);
                sb.append(", to: ");
                sb.append(config.LIZIZ);
                sb.append(", startHeight:");
                sb.append(config.LJIIIIZZ);
                sb.append(", headerHeight: ");
                sb.append(config.LIZLLL);
                sb.append(", panelType: ");
                sb.append(config.LIZJ);
                sb.append(", isScaleForPhoto: ");
                sb.append(config.LJ);
                C19MZ.LIZ(aid, StringBuilderCache.release(sb));
                VideoItemParams videoItemParams2 = this.getVideoItemParams();
                if (videoItemParams2 != null) {
                    VideoScaleServiceImpl.LIZ().startScaleVideo(videoItemParams2, config);
                } else {
                    CrashlyticsWrapper.log(6, "ContentConsumptionViewHolderDelegate", "videoItemParams is null");
                }
            }
        };
    }

    public final InterfaceC1058140dX7 getOnPanelTransYStartListener(final Function1<? super C21589719Um, Unit> function1) {
        return new InterfaceC1058140dX7() { // from class: X.19Ul
            @Override // X.InterfaceC1058140dX7
            public final boolean LIZ(C21589719Um transYParams) {
                String aid;
                Aweme aweme;
                Intrinsics.checkNotNullParameter(transYParams, "transYParams");
                Function1<C21589719Um, Unit> function12 = function1;
                if (function12 != null) {
                    function12.invoke(transYParams);
                }
                VideoItemParams videoItemParams = this.getVideoItemParams();
                if (videoItemParams != null && (aweme = videoItemParams.getAweme()) != null) {
                    aid = aweme.getAid();
                } else {
                    aid = null;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("getOnPanelTransYStartListener onPanelTransYStart from: ");
                sb.append(transYParams.LIZ);
                sb.append(", to: ");
                sb.append(transYParams.LIZIZ);
                sb.append(", headerHeight: ");
                sb.append(transYParams.LIZJ);
                sb.append(", panelType: ");
                sb.append(transYParams.LIZLLL);
                sb.append(", isScaleForPhoto: ");
                sb.append(transYParams.LJ);
                C19MZ.LIZ(aid, StringBuilderCache.release(sb));
                VideoItemParams videoItemParams2 = this.getVideoItemParams();
                if (videoItemParams2 != null) {
                    VideoScaleServiceImpl.LIZ().setPanelTransYParams(videoItemParams2, transYParams);
                    return true;
                }
                CrashlyticsWrapper.log(6, "ContentConsumptionViewHolderDelegate", "videoItemParams is null");
                return true;
            }
        };
    }

    public final InterfaceC2209508eQ getOnCommentTransYStartListener(final Function1<? super C1700300uEr, Unit> function1) {
        final C1700300uEr c1700300uEr = new C1700300uEr(0.0f, 0.0f);
        return new InterfaceC2209508eQ() { // from class: X.0uG8
            @Override // X.InterfaceC2209508eQ
            public final boolean LIZIZ(float f, float f2, int i) {
                Aweme aweme;
                String str;
                Aweme aweme2;
                MutableLiveData<C1700300uEr> mutableLiveData;
                C1700300uEr c1700300uEr2 = c1700300uEr;
                c1700300uEr2.LIZ = f;
                c1700300uEr2.LIZIZ = f2;
                c1700300uEr2.LIZJ = i;
                c1700300uEr2.LIZLLL = this.getVideoView();
                Function1<C1700300uEr, Unit> function12 = function1;
                if (function12 != null) {
                    function12.invoke(c1700300uEr);
                }
                FeedItemFragmentVM feedItemVM = this.getFeedItemVM();
                if (feedItemVM != null && (mutableLiveData = feedItemVM.c5) != null) {
                    mutableLiveData.setValue(c1700300uEr);
                }
                VideoItemParams videoItemParams = this.getVideoItemParams();
                String aid = null;
                if (videoItemParams != null) {
                    aweme = videoItemParams.getAweme();
                } else {
                    aweme = null;
                }
                View rootView = this.getRootView();
                int i2 = C14HE.LJIJ;
                int i3 = C2387591IRu.LIZ;
                boolean z = false;
                if (aweme != null && aweme.getVideo() != null && !aweme.isMeteor() && !C2387591IRu.LIZLLL(aweme, rootView, C2387591IRu.LIZ + i, i2)) {
                    Video video = aweme.getVideo();
                    double fakeHorizontalInfoTop = aweme.getFakeHorizontalInfoTop();
                    double fakeHorizontalInfoBottom = aweme.getFakeHorizontalInfoBottom();
                    if ((video.getWidth() * 1.0f) / video.getHeight() > 1.0d || fakeHorizontalInfoBottom - fakeHorizontalInfoTop != 1.0d) {
                        z = true;
                    }
                }
                if (f > f2) {
                    str = "TransUpStart";
                } else {
                    str = "TransDownStart";
                }
                VideoItemParams videoItemParams2 = this.getVideoItemParams();
                if (videoItemParams2 != null && (aweme2 = videoItemParams2.getAweme()) != null) {
                    aid = aweme2.getAid();
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("canVideoShrink: ");
                sb.append(z);
                C391501Xi.LIZ(str, aid, StringBuilderCache.release(sb));
                return z;
            }
        };
    }

    public final OnShowHeightChangeListener getOnShowHeightChangeListener(final Function1<? super VideoScalingParams, Unit> function1) {
        final VideoScalingParams videoScalingParams = new VideoScalingParams(0.0f, 0.0f, 0, null, 96);
        return new OnShowHeightChangeListener() { // from class: X.0uG7
            @Override // com.ss.android.ugc.aweme.feed.OnShowHeightChangeListener
            public final void XH(boolean z) {
                OnShowHeightChangeListener.DefaultImpls.onFullScreenChange(this, z);
            }

            @Override // com.ss.android.ugc.aweme.feed.OnShowHeightChangeListener
            public final void onShowHeightChange(float f, float f2) {
                MutableLiveData<VideoScalingParams> mutableLiveData;
                MutableLiveData<VideoScalingParams> mutableLiveData2;
                VideoScalingParams videoScalingParams2 = videoScalingParams;
                videoScalingParams2.LIZ = f;
                videoScalingParams2.LIZIZ = f2;
                videoScalingParams2.LJIJ = 0.0f;
                videoScalingParams2.LIZJ = C14HE.LJIJ;
                videoScalingParams2.LIZLLL = this.getVideoView();
                Function1<VideoScalingParams, Unit> function12 = function1;
                if (function12 != null) {
                    function12.invoke(videoScalingParams);
                }
                if (videoScalingParams.LJIILIIL) {
                    FeedItemFragmentVM feedItemVM = this.getFeedItemVM();
                    if (feedItemVM != null && (mutableLiveData2 = feedItemVM.d5) != null) {
                        mutableLiveData2.setValue(videoScalingParams);
                        return;
                    }
                    return;
                }
                FeedItemFragmentVM feedItemVM2 = this.getFeedItemVM();
                if (feedItemVM2 == null || (mutableLiveData = feedItemVM2.d5) == null) {
                    return;
                }
                mutableLiveData.postValue(videoScalingParams);
            }

            @Override // com.ss.android.ugc.aweme.feed.OnShowHeightChangeListener
            public final void ps(float f, float f2, float f3) {
                MutableLiveData<VideoScalingParams> mutableLiveData;
                VideoScalingParams videoScalingParams2 = videoScalingParams;
                videoScalingParams2.LIZ = f;
                videoScalingParams2.LIZIZ = f2;
                videoScalingParams2.LJIJ = f3;
                videoScalingParams2.LIZJ = C14HE.LJIJ;
                videoScalingParams2.LIZLLL = this.getVideoView();
                Function1<VideoScalingParams, Unit> function12 = function1;
                if (function12 != null) {
                    function12.invoke(videoScalingParams);
                }
                FeedItemFragmentVM feedItemVM = this.getFeedItemVM();
                if (feedItemVM != null && (mutableLiveData = feedItemVM.d5) != null) {
                    mutableLiveData.postValue(videoScalingParams);
                }
            }
        };
    }

    public final void hideCover(String source) {
        QLiveData<String> hideCover;
        Intrinsics.checkNotNullParameter(source, "source");
        FeedItemFragmentVM feedItemVM = getFeedItemVM();
        if (feedItemVM != null && (hideCover = feedItemVM.getHideCover()) != null) {
            hideCover.postValue(source);
        }
    }

    public ContentConsumptionViewHolderDelegate(VideoItemParams videoItemParams, View view, View rootView) {
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        this.LIZ = new WeakReference<>(videoItemParams);
        this.LIZIZ = new WeakReference<>(view);
        this.LIZJ = new WeakReference<>(rootView);
    }
}
