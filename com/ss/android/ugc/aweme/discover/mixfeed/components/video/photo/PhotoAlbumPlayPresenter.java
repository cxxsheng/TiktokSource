package com.ss.android.ugc.aweme.discover.mixfeed.components.video.photo;

import X.AbstractC870630Xys;
import X.C02JM;
import X.C1660070tBy;
import X.C21629519e6;
import X.C850710XIs;
import X.C860140Xhx;
import X.C866620XsP;
import X.C866640XsR;
import X.C866650XsS;
import X.C866660XsT;
import X.C866680XsV;
import X.C868240Xv1;
import X.C868300Xv7;
import X.C870950XzO;
import X.InterfaceC864550Xp4;
import Y.AObjectS159S0100000_21;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.android.horizon.base.model.HorizonScaleType;
import com.bytedance.android.horizon.progress.IHorizonProgressEnable;
import com.bytedance.android.horizon.progress.IProgressCallback;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.photos.mob.PlayFinishObserveParam;
import com.bytedance.ies.ugc.aweme.photos.service.PhotosProgressService;
import com.bytedance.ies.ugc.aweme.photos.service.PhotosService;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.commercialize.utils.SearchAdDataUtils;
import com.ss.android.ugc.aweme.discover.mixfeed.components.video.photo.PhotoAlbumPlayPresenter;
import com.ss.android.ugc.aweme.discover.mixfeed.components.video.viewmodel.VideoPlayState;
import com.ss.android.ugc.aweme.familiar.feed.api.model.PlayMobType;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.horizon.CommonHorizonView;
import com.ss.android.ugc.aweme.horizon.api.IPlayerContext;
import com.ss.android.ugc.aweme.horizon.model.MusicProgressParams;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.search.utils.SearchTools;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.ss.android.ugc.playerkit.model.PlayerEvent;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS319S0000000_21;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.ALambdaS905S0100000_21;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes15.dex */
public final class PhotoAlbumPlayPresenter<S> extends AbstractC870630Xys<S, C866660XsT> {
    public final Lazy d;
    public C1660070tBy e;
    public final Lazy f;
    public final MutableLiveData<MusicProgressParams> g;
    public final AObjectS159S0100000_21 h;
    public final AObjectS159S0100000_21 i;
    public final AObjectS159S0100000_21 j;
    public final AObjectS159S0100000_21 k;
    public final AObjectS159S0100000_21 l;

    /* renamed from: m, reason: collision with root package name */
    public final C866620XsP f9425m;
    public final C866640XsR n;

    public final C866680XsV V() {
        return (C866680XsV) this.d.getValue();
    }

    @Override // X.AbstractC870630Xys, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        QLiveData<C870950XzO> qLiveData;
        QLiveData<C868240Xv1> qLiveData2;
        QLiveData<PlayerEvent> qLiveData3;
        QLiveData<C868300Xv7> qLiveData4;
        QLiveData<C866650XsS> qLiveData5;
        super.onUnBind();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.yk4).setVisibility(8);
        C866680XsV c866680XsVV = V();
        if (c866680XsVV != null && (qLiveData5 = c866680XsVV.c) != null) {
            qLiveData5.removeObserver(this.h);
        }
        C866680XsV c866680XsVV2 = V();
        if (c866680XsVV2 != null && (qLiveData4 = c866680XsVV2.e) != null) {
            qLiveData4.removeObserver(this.i);
        }
        C866680XsV c866680XsVV3 = V();
        if (c866680XsVV3 != null && (qLiveData3 = c866680XsVV3.g) != null) {
            qLiveData3.removeObserver(this.k);
        }
        C866680XsV c866680XsVV4 = V();
        if (c866680XsVV4 != null && (qLiveData2 = c866680XsVV4.i) != null) {
            qLiveData2.removeObserver(this.l);
        }
        C866680XsV c866680XsVV5 = V();
        if (c866680XsVV5 != null && (qLiveData = c866680XsVV5.p) != null) {
            qLiveData.removeObserver(this.j);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v11, types: [X.0XsP] */
    /* JADX WARN: Type inference failed for: r0v12, types: [X.0XsR] */
    public PhotoAlbumPlayPresenter(InterfaceC864550Xp4<S, C866660XsT> modelProvider) {
        super(modelProvider);
        Intrinsics.checkNotNullParameter(modelProvider, "modelProvider");
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 343));
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 342));
        this.g = new MutableLiveData<>();
        this.h = new AObjectS159S0100000_21(this, 174);
        this.i = new AObjectS159S0100000_21(this, 176);
        this.j = new AObjectS159S0100000_21(this, 172);
        this.k = new AObjectS159S0100000_21(this, 175);
        this.l = new AObjectS159S0100000_21(this, 173);
        this.f9425m = new IProgressCallback(this) { // from class: X.0XsP
            public final /* synthetic */ PhotoAlbumPlayPresenter<S> a;

            @Override // com.bytedance.android.horizon.progress.IProgressCallback
            public final void onPlayCompleted(int i) {
            }

            {
                this.a = this;
            }

            @Override // com.bytedance.android.horizon.progress.IProgressCallback
            public final void onProgressChanged(int i, float f, float f2, long j, boolean z, long j2) {
                C866630XsQ c866630XsQ = (C866630XsQ) this.a.f.getValue();
                if (c866630XsQ != null) {
                    c866630XsQ.d.setValue(new Object(i, f, f2, j, z, j2) { // from class: X.01G5
                        public final int LIZ;
                        public final float LIZIZ;
                        public final float LIZJ;
                        public final long LIZLLL;
                        public final boolean LJ;
                        public final long LJFF;

                        public final Object[] LIZ() {
                            return new Object[]{Integer.valueOf(this.LIZ), Float.valueOf(this.LIZIZ), Float.valueOf(this.LIZJ), Long.valueOf(this.LIZLLL), Boolean.valueOf(this.LJ), Long.valueOf(this.LJFF)};
                        }

                        public final boolean equals(Object obj) {
                            if (this == obj) {
                                return true;
                            }
                            if (obj instanceof C01G5) {
                                return CheckNpe.checkEqual(((C01G5) obj).LIZ(), LIZ());
                            }
                            return false;
                        }

                        public final int hashCode() {
                            return Objects.hash(LIZ());
                        }

                        public final String toString() {
                            return CheckNpe.toStringFormat("ProgressChangedParams:%s,%s,%s,%s,%s,%s", LIZ());
                        }

                        {
                            this.LIZ = i;
                            this.LIZIZ = f;
                            this.LIZJ = f2;
                            this.LIZLLL = j;
                            this.LJ = z;
                            this.LJFF = j2;
                        }
                    });
                }
            }
        };
        this.n = new IHorizonProgressEnable() { // from class: X.0XsR
            @Override // com.bytedance.android.horizon.progress.IHorizonProgressEnable
            public final boolean checkRepeatEnabled() {
                return true;
            }

            @Override // com.bytedance.android.horizon.progress.IHorizonProgressEnable
            public final boolean checkTaskEnable() {
                return true;
            }

            @Override // com.bytedance.android.horizon.progress.IHorizonProgressEnable
            public final Boolean checkNextEnabled() {
                return Boolean.TRUE;
            }
        };
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC870630Xys
    public final void T(C866660XsT moduleModel) {
        final Aweme aweme;
        Object obj;
        HashMap<String, String> map;
        Aweme aweme2;
        String str;
        Map<String, Object> map2;
        Integer numValueOf;
        QLiveData<C870950XzO> qLiveData;
        QLiveData<C868240Xv1> qLiveData2;
        QLiveData<PlayerEvent> qLiveData3;
        QLiveData<C868300Xv7> qLiveData4;
        QLiveData<C866650XsS> qLiveData5;
        Intrinsics.checkNotNullParameter(moduleModel, "moduleModel");
        C866680XsV c866680XsVV = V();
        if (c866680XsVV != null && (qLiveData5 = c866680XsVV.c) != null) {
            qLiveData5.observe(getQContext().lifecycleOwner(), this.h);
        }
        C866680XsV c866680XsVV2 = V();
        if (c866680XsVV2 != null && (qLiveData4 = c866680XsVV2.e) != null) {
            qLiveData4.observe(getQContext().lifecycleOwner(), this.i);
        }
        C866680XsV c866680XsVV3 = V();
        if (c866680XsVV3 != null && (qLiveData3 = c866680XsVV3.g) != null) {
            qLiveData3.observe(getQContext().lifecycleOwner(), this.k);
        }
        C866680XsV c866680XsVV4 = V();
        if (c866680XsVV4 != null && (qLiveData2 = c866680XsVV4.i) != null) {
            qLiveData2.observe(getQContext().lifecycleOwner(), this.l);
        }
        C866680XsV c866680XsVV5 = V();
        if (c866680XsVV5 != null && (qLiveData = c866680XsVV5.p) != null) {
            qLiveData.observeForever(this.j);
        }
        C866660XsT c866660XsT = (C866660XsT) this.b;
        if (c866660XsT != null && (aweme = c866660XsT.a) != null && C21629519e6.LJJJIL(aweme)) {
            C866660XsT c866660XsT2 = (C866660XsT) this.b;
            ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.yk4);
            viewGroup.setVisibility(0);
            Aweme aweme3 = null;
            if (this.e == null) {
                Intrinsics.checkNotNull(viewGroup);
                Fragment fragment = getQContext().getUiManager().getFragment();
                if (c866660XsT2 != null) {
                    numValueOf = Integer.valueOf(c866660XsT2.c);
                } else {
                    numValueOf = null;
                }
                this.e = new C1660070tBy(viewGroup, fragment, numValueOf, PlayMobType.DRIVEN, null, "search_result", 16);
                PhotosService.LIZIZ.LJJLIIIJLJLI(new PlayFinishObserveParam(getQContext().context(), getQContext().getUiManager().getFragment(), new ALambdaS905S0100000_21(this, (PhotoAlbumPlayPresenter<Object>) 49), AFLambdaS319S0000000_21.get$arr$(254), null, false));
                C1660070tBy c1660070tBy = this.e;
                if (c1660070tBy != null) {
                    c1660070tBy.LIZ(new ViewPager.OnPageChangeListener(this) { // from class: X.0XsO
                        public final /* synthetic */ PhotoAlbumPlayPresenter<Object> a;

                        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                        public final void onPageSelected(int i) {
                            C866630XsQ c866630XsQ = (C866630XsQ) this.a.f.getValue();
                            if (c866630XsQ != null) {
                                c866630XsQ.b.postValue(Integer.valueOf(i));
                            }
                            aweme.photosCurPos = i;
                        }

                        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                        public final void onPageScrollStateChanged(int i) {
                            C866630XsQ c866630XsQ = (C866630XsQ) this.a.f.getValue();
                            if (c866630XsQ != null) {
                                c866630XsQ.c.setValue(Integer.valueOf(i));
                            }
                            if (aweme.isAd() && i == 1) {
                                SearchAdDataUtils.INSTANCE.logAd(aweme, "slide", "image", false, 0L, null, true);
                            }
                        }

                        {
                            this.a = this;
                        }

                        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                        public final void onPageScrolled(int i, float f, int i2) {
                            C866630XsQ c866630XsQ = (C866630XsQ) this.a.f.getValue();
                            if (c866630XsQ != null) {
                                c866630XsQ.a.setValue(new Object(i, f, i2) { // from class: X.01JM
                                    public final int LIZ;
                                    public final float LIZIZ;
                                    public final int LIZJ;

                                    public final Object[] LIZ() {
                                        return new Object[]{Integer.valueOf(this.LIZ), Float.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ)};
                                    }

                                    public final boolean equals(Object obj2) {
                                        if (this == obj2) {
                                            return true;
                                        }
                                        if (obj2 instanceof C01JM) {
                                            return CheckNpe.checkEqual(((C01JM) obj2).LIZ(), LIZ());
                                        }
                                        return false;
                                    }

                                    public final int hashCode() {
                                        return Objects.hash(LIZ());
                                    }

                                    public final String toString() {
                                        return CheckNpe.toStringFormat("PageScrolledParams:%s,%s,%s", LIZ());
                                    }

                                    {
                                        this.LIZ = i;
                                        this.LIZIZ = f;
                                        this.LIZJ = i2;
                                    }
                                });
                            }
                        }
                    });
                }
                C1660070tBy c1660070tBy2 = this.e;
                if (c1660070tBy2 != null) {
                    c1660070tBy2.LJI = new IPlayerContext(this) { // from class: X.0XsN
                        public final /* synthetic */ PhotoAlbumPlayPresenter<Object> a;

                        @Override // com.ss.android.ugc.aweme.horizon.api.IPlayerContext
                        public final LiveData<MusicProgressParams> getProgressLiveData() {
                            return this.a.g;
                        }

                        @Override // com.ss.android.ugc.aweme.horizon.api.IPlayerContext
                        public final boolean isInFastSpeedMode() {
                            return IPlayerContext.DefaultImpls.isInFastSpeedMode(this);
                        }

                        @Override // com.ss.android.ugc.aweme.horizon.api.IPlayerContext
                        public final LifecycleOwner getLifeCycleOwner() {
                            Fragment fragment2 = this.a.getQContext().getUiManager().getFragment();
                            if (fragment2 != null) {
                                return fragment2.getViewLifecycleOwner();
                            }
                            return null;
                        }

                        @Override // com.ss.android.ugc.aweme.horizon.api.IPlayerContext
                        public final boolean isPlaying() {
                            VideoPlayState value;
                            C1184770gpM<VideoPlayState> c1184770gpM;
                            C866680XsV c866680XsVV6 = this.a.V();
                            if (c866680XsVV6 != null && (c1184770gpM = c866680XsVV6.b) != null) {
                                value = c1184770gpM.getValue();
                            } else {
                                value = null;
                            }
                            if (value == VideoPlayState.PLAY) {
                                return true;
                            }
                            return false;
                        }

                        {
                            this.a = this;
                        }
                    };
                }
            }
            if (!PhotosService.LIZIZ.LJJJ().isSlides(aweme) && !aweme.isImageBeat) {
                C1660070tBy c1660070tBy3 = this.e;
                if (c1660070tBy3 != null) {
                    C866620XsP c866620XsP = this.f9425m;
                    CommonHorizonView commonHorizonView = c1660070tBy3.LIZLLL;
                    if (commonHorizonView != null) {
                        commonHorizonView.removeProgressCallback(c866620XsP);
                    }
                }
                C1660070tBy c1660070tBy4 = this.e;
                if (c1660070tBy4 != null) {
                    c1660070tBy4.LJIILIIL(null);
                }
            } else {
                C1660070tBy c1660070tBy5 = this.e;
                if (c1660070tBy5 != null) {
                    C866620XsP c866620XsP2 = this.f9425m;
                    CommonHorizonView commonHorizonView2 = c1660070tBy5.LIZLLL;
                    if (commonHorizonView2 != null) {
                        commonHorizonView2.addProgressCallback(c866620XsP2);
                    }
                }
                C1660070tBy c1660070tBy6 = this.e;
                if (c1660070tBy6 != null) {
                    c1660070tBy6.LJIILIIL(this.n);
                }
            }
            C866660XsT c866660XsT3 = (C866660XsT) this.b;
            if (c866660XsT3 != null && (map2 = c866660XsT3.i) != null) {
                obj = map2.get("search_params");
            } else {
                obj = null;
            }
            if ((obj instanceof String) && (str = (String) obj) != null) {
                try {
                    map = C02JM.LIZIZ(new JSONObject(str));
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.mix.com7.vi.pho.pho65", "bisli1pho1ne", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            } else {
                map = null;
            }
            C1660070tBy c1660070tBy7 = this.e;
            if (c1660070tBy7 != null) {
                if (map == null) {
                    map = new HashMap<>();
                }
                c1660070tBy7.LIZIZ(aweme, map, HorizonScaleType.AUTO_MODE, false, false, 300L, true, 0);
            }
            AppCompatImageView appCompatImageView = (AppCompatImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.xds);
            C866660XsT c866660XsT4 = (C866660XsT) this.b;
            if (c866660XsT4 != null) {
                aweme2 = c866660XsT4.a;
            } else {
                aweme2 = null;
            }
            if (C21629519e6.LJJJIL(aweme2)) {
                PhotosProgressService photosProgressService = PhotosProgressService.INSTANCE;
                C866660XsT c866660XsT5 = (C866660XsT) this.b;
                if (c866660XsT5 != null) {
                    aweme3 = c866660XsT5.a;
                }
                if (!photosProgressService.checkShowNotesDotLineIndicator(aweme3)) {
                    if (C860140Xhx.LIZ()) {
                        if (appCompatImageView != null) {
                            Lazy lazy = SearchTools.LIZ;
                            appCompatImageView.setImageDrawable(SearchTools.LJFF(R.drawable.__res_0x7f08567f));
                            ViewGroup.LayoutParams layoutParams = appCompatImageView.getLayoutParams();
                            if (layoutParams != null) {
                                layoutParams.height = (int) C850710XIs.LIZIZ(18);
                            }
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(appCompatImageView, layoutParams);
                        } else {
                            return;
                        }
                    } else if (appCompatImageView != null) {
                        Lazy lazy2 = SearchTools.LIZ;
                        appCompatImageView.setImageDrawable(SearchTools.LJFF(R.drawable.__res_0x7f081fa0));
                        ViewGroup.LayoutParams layoutParams2 = appCompatImageView.getLayoutParams();
                        if (layoutParams2 != null) {
                            layoutParams2.height = (int) C850710XIs.LIZIZ(26);
                        }
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(appCompatImageView, layoutParams2);
                    } else {
                        return;
                    }
                    appCompatImageView.setVisibility(0);
                    return;
                }
            }
            if (appCompatImageView != null) {
                appCompatImageView.setVisibility(8);
            }
        }
    }
}
