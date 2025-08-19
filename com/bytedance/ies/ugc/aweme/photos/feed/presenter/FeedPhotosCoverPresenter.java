package com.bytedance.ies.ugc.aweme.photos.feed.presenter;

import X.C1657820t8L;
import X.C1660490tCe;
import X.C1663300tHB;
import X.C21629519e6;
import X.C818380Vwn;
import X.C851103Ec;
import X.InterfaceC1659530tB6;
import Y.AObserverS254S0100000_24;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.drawable.Animatable;
import android.net.Uri;
import android.os.SystemClock;
import android.util.LruCache;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.horizon.base.model.HorizonScaleType;
import com.bytedance.ies.ugc.aweme.horizon.photo.SlidesPhotosLoader;
import com.bytedance.ies.ugc.aweme.photos.detail.slides.utils.SlidesUtils;
import com.bytedance.ies.ugc.aweme.photos.feed.presenter.FeedPhotosCoverPresenter;
import com.bytedance.ies.ugc.aweme.photos.vm.IFeedSlidesPhotosVM;
import com.bytedance.lighten.core.ImageInfo;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.ScaleType;
import com.bytedance.lighten.core.listener.DummyImageDisplayListener;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.common.widget.VerticalViewPager;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.plato.core.FeedViewPagerContext;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.horizon.utils.HorizonPhotoUrlSelector;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.ugc.aweme.ImageUrlStruct;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS377S0000000_19;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class FeedPhotosCoverPresenter extends C818380Vwn {

    /* renamed from: m, reason: collision with root package name */
    public SmartImageView f7794m;
    public boolean n = true;
    public long o = -1;
    public int p;
    public boolean q;
    public ImageUrlStruct r;

    public final ImageUrlStruct W() {
        ImageUrlStruct imageUrlStruct;
        if (this.r == null) {
            LruCache<String, String> lruCache = HorizonPhotoUrlSelector.LIZ;
            List listLJFF = HorizonPhotoUrlSelector.LJFF(this.j);
            if (listLJFF != null) {
                imageUrlStruct = (ImageUrlStruct) CollectionsKt___CollectionsKt.getOrNull(listLJFF, X());
            } else {
                imageUrlStruct = null;
            }
            this.r = imageUrlStruct;
        }
        return this.r;
    }

    @Override // X.C818380Vwn, X.C818150VwQ, com.ss.android.ugc.aweme.kiwi.presenter.QIMust
    public final void mustUnbind() {
        super.mustUnbind();
        SmartImageView smartImageView = this.f7794m;
        if (smartImageView != null) {
            smartImageView.setImageDrawable(null);
            V(8);
        }
        this.o = -1L;
        this.n = false;
        this.r = null;
        this.q = false;
    }

    public final int X() {
        String aid;
        VideoItemParams videoItemParams;
        Fragment fragment;
        FragmentActivity activity;
        Intent intent;
        FeedParam feedParamLJJ;
        VideoItemParams videoItemParams2 = this.videoItemParams;
        String aid2 = null;
        if (videoItemParams2 != null && (feedParamLJJ = videoItemParams2.LJJ()) != null) {
            aid = feedParamLJJ.getAid();
        } else {
            aid = null;
        }
        if (!this.n || aid == null) {
            return 0;
        }
        Aweme aweme = this.j;
        if (aweme != null) {
            aid2 = aweme.getAid();
        }
        if (!Intrinsics.areEqual(aid, aid2) || (videoItemParams = this.videoItemParams) == null || (fragment = videoItemParams.fragment) == null || (activity = fragment.getActivity()) == null || (intent = activity.getIntent()) == null) {
            return 0;
        }
        return intent.getIntExtra("photos_position", 0);
    }

    public final void V(int i) {
        SmartImageView smartImageView = this.f7794m;
        if (smartImageView != null) {
            smartImageView.setVisibility(i);
        }
    }

    @Override // X.C818380Vwn, X.C818150VwQ
    public final void observeVM(Fragment fragment) {
        C1657820t8L c1657820t8LBh0;
        QLiveData<Boolean> qLiveData;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        super.observeVM(fragment);
        FeedItemFragmentVM feedItemFragmentVM = this.e;
        if (feedItemFragmentVM != null && (qLiveData = feedItemFragmentVM.b) != null) {
            qLiveData.observe(fragment, new AObserverS254S0100000_24(this, 1));
        }
        IFeedSlidesPhotosVM iFeedSlidesPhotosVM = this.g;
        if (iFeedSlidesPhotosVM != null && (c1657820t8LBh0 = iFeedSlidesPhotosVM.bh0()) != null) {
            c1657820t8LBh0.LIZ(fragment, new C851103Ec(new ALambdaS908S0100000_24(this, 95)), true, AFLambdaS377S0000000_19.get$arr$(33));
        }
    }

    public final void Y(int i) {
        String eventType;
        FeedParam feedParamLJJ;
        if (i != X()) {
            return;
        }
        V(8);
        if (!this.q) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            long j = this.o;
            long j2 = jElapsedRealtime - j;
            if (j >= 0) {
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("duration", j2);
                VideoItemParams videoItemParams = this.videoItemParams;
                Integer numValueOf = null;
                if (videoItemParams != null && (feedParamLJJ = videoItemParams.LJJ()) != null) {
                    eventType = feedParamLJJ.getEventType();
                } else {
                    eventType = null;
                }
                eventMapBuilderNewBuilder.appendParam("enter_from", eventType);
                VideoItemParams videoItemParams2 = this.videoItemParams;
                if (videoItemParams2 != null) {
                    numValueOf = Integer.valueOf(videoItemParams2.LJIJ());
                }
                eventMapBuilderNewBuilder.appendParam("position", numValueOf);
                eventMapBuilderNewBuilder.appendParam("cover_image_origin", this.p);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("feed_cover_optimize", eventMapBuilderNewBuilder.builder(), "com.bytedance.ies.ugc.aweme.photos.feed.presenter.FeedPhotosCoverPresenter", "com.bytedance.ies.ugc.aweme.photos.feed.presenter.FeedPhotosCoverPresenter", "mobDuration", "()V", "0");
                this.o = -1L;
            }
        }
        this.q = true;
    }

    @Override // X.C818380Vwn, X.C818150VwQ, com.ss.android.ugc.aweme.kiwi.presenter.QIMust
    public final void mustBind(QModel qModel, QUIManager qUIManager) {
        Aweme aweme;
        String aid;
        Object parent;
        View view;
        SmartImageView smartImageView;
        String nickname;
        InterfaceC1659530tB6 interfaceC1659530tB6;
        FeedViewPagerContext feedViewPagerContext;
        VerticalViewPager verticalViewPagerLJFF;
        View viewRootView;
        String aid2;
        FeedParam feedParamLJJ;
        super.mustBind(qModel, qUIManager);
        VideoItemParams videoItemParams = this.videoItemParams;
        if (videoItemParams != null && (aweme = videoItemParams.getAweme()) != null) {
            String str = null;
            if (this.n && C21629519e6.LJJJIL(aweme) && !C1660490tCe.LJFF(aweme, X())) {
                VideoItemParams videoItemParams2 = this.videoItemParams;
                if (videoItemParams2 != null && (feedParamLJJ = videoItemParams2.LJJ()) != null) {
                    aid = feedParamLJJ.getAid();
                } else {
                    aid = null;
                }
                if (aid != null && aid.length() != 0) {
                    Aweme aweme2 = this.j;
                    if (aweme2 != null) {
                        aid2 = aweme2.getAid();
                    } else {
                        aid2 = null;
                    }
                    if (!Intrinsics.areEqual(aid, aid2)) {
                        return;
                    }
                } else if (this.videoItemParams.LJIJ() != 0) {
                    return;
                }
                if (!this.videoItemParams.LJJJZ()) {
                    if (qUIManager != null && (viewRootView = qUIManager.rootView()) != null) {
                        parent = viewRootView.getParent();
                    } else {
                        parent = null;
                    }
                    if ((parent instanceof ViewGroup) && (view = (View) parent) != null && (smartImageView = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.kqb)) != null) {
                        this.f7794m = smartImageView;
                        ImageUrlStruct imageUrlStructW = W();
                        if (imageUrlStructW != null && !this.q) {
                            V(0);
                            ScaleType scaleTypeLIZ = C1663300tHB.LIZ(imageUrlStructW.width, imageUrlStructW.height, HorizonScaleType.AUTO_MODE);
                            SlidesPhotosLoader slidesPhotosLoader = SlidesPhotosLoader.LIZ;
                            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(SlidesPhotosLoader.LIZ(imageUrlStructW));
                            lightenImageRequestBuilderLoad.callerId("slides");
                            lightenImageRequestBuilderLoad.actualImageScaleType(scaleTypeLIZ);
                            lightenImageRequestBuilderLoad.into(this.f7794m);
                            lightenImageRequestBuilderLoad.bitmapConfig(Bitmap.Config.ARGB_8888);
                            lightenImageRequestBuilderLoad.display(new DummyImageDisplayListener() { // from class: X.0e4x
                                @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                                public final void onFailed(Uri uri, View view2, Throwable th) {
                                    this.LIZIZ.V(8);
                                }

                                @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                                public final void onComplete(Uri uri, View view2, ImageInfo imageInfo, Animatable animatable) {
                                    String nickname2;
                                    int i;
                                    User author;
                                    StringBuilder sb = StringBuilderCache.get();
                                    Aweme aweme3 = this.LIZIZ.j;
                                    Integer numValueOf = null;
                                    if (aweme3 != null && (author = aweme3.getAuthor()) != null) {
                                        nickname2 = author.getNickname();
                                    } else {
                                        nickname2 = null;
                                    }
                                    sb.append(nickname2);
                                    sb.append(" cover_loaded,image_origin:");
                                    if (imageInfo != null) {
                                        numValueOf = Integer.valueOf(imageInfo.LIZJ);
                                    }
                                    sb.append(numValueOf);
                                    StringBuilderCache.release(sb);
                                    this.LIZIZ.o = SystemClock.elapsedRealtime();
                                    FeedPhotosCoverPresenter feedPhotosCoverPresenter = this.LIZIZ;
                                    if (imageInfo != null) {
                                        i = imageInfo.LIZJ;
                                    } else {
                                        i = 0;
                                    }
                                    feedPhotosCoverPresenter.p = i;
                                }
                            });
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("loadCoverStart ");
                            User author = aweme.getAuthor();
                            if (author != null) {
                                nickname = author.getNickname();
                            } else {
                                nickname = null;
                            }
                            sb.append(nickname);
                            sb.append(' ');
                            List<String> list = imageUrlStructW.urlList;
                            if (list != null) {
                                str = (String) CollectionsKt___CollectionsKt.getOrNull(list, 0);
                            }
                            sb.append(str);
                            StringBuilderCache.release(sb);
                            VideoItemParams videoItemParams3 = this.videoItemParams;
                            if (videoItemParams3 != null && (interfaceC1659530tB6 = videoItemParams3.mFeedContext) != null && (feedViewPagerContext = interfaceC1659530tB6.feedViewPagerContext()) != null && (verticalViewPagerLJFF = feedViewPagerContext.LJFF()) != null) {
                                verticalViewPagerLJFF.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: X.0e4y
                                    @Override // android.view.View.OnLayoutChangeListener
                                    public final void onLayoutChange(View view2, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                                        FeedPhotosCoverPresenter feedPhotosCoverPresenter;
                                        SmartImageView smartImageView2;
                                        ImageUrlStruct imageUrlStructW2;
                                        if (i != i5 || i2 != i6 || i3 != i7 || i4 != i8) {
                                            int i9 = i3 - i;
                                            int i10 = i4 - i2;
                                            SmartImageView smartImageView3 = this.a.f7794m;
                                            if (smartImageView3 != null && smartImageView3.getVisibility() == 0 && (smartImageView2 = (feedPhotosCoverPresenter = this.a).f7794m) != null && (imageUrlStructW2 = feedPhotosCoverPresenter.W()) != null) {
                                                SlidesUtils.LJFF(smartImageView2, i10, i9, imageUrlStructW2.height, imageUrlStructW2.width, 0.5625f, HorizonScaleType.AUTO_MODE, 288);
                                            }
                                        }
                                    }
                                });
                            }
                        }
                    }
                }
            }
        }
    }
}
