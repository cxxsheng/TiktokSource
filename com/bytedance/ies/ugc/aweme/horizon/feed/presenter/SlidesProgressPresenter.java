package com.bytedance.ies.ugc.aweme.horizon.feed.presenter;

import X.C0W7J;
import X.C1025120cfr;
import X.C1366190lXy;
import X.C14HE;
import X.C1655810t56;
import X.C1657820t8L;
import X.C1657990t8c;
import X.C1658540t9V;
import X.C1660490tCe;
import X.C1681920tlD;
import X.C2337008yz;
import X.C2337208z1;
import X.C2337708z6;
import X.C506510Jmw;
import X.C920003bv;
import X.InterfaceC714370RtQ;
import android.content.Context;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aweme.horizon.feed.presenter.SlidesProgressPresenter;
import com.bytedance.ies.ugc.aweme.horizon.ui.api.FeedListProgressBar;
import com.bytedance.ies.ugc.aweme.photos.vm.IFeedSlidesPhotosVM;
import com.bytedance.ies.ugc.aweme.slides.experiment.SlidesProgressOptExperiment;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.experiment.QContextLifecycleLeakFix;
import com.ss.android.ugc.aweme.feed.experiment.FollowUpPlaybackSequenceExperiment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.horizon.api.ICommonHorizonView;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.tools.utils.UIUtils;
import com.ss.ugc.aweme.ImageUrlStruct;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS506S0200000_33;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import t.TimonTransmit;

/* loaded from: classes28.dex */
public final class SlidesProgressPresenter extends PhotosProgressPresenter {
    public int C;
    public ViewGroup E;
    public C0W7J F;
    public C1681920tlD G;
    public Boolean I;

    /* renamed from: J, reason: collision with root package name */
    public int f7701J;
    public float K;
    public View L;
    public boolean D = true;
    public boolean H = true;
    public final C1658540t9V M = new InterfaceC714370RtQ() { // from class: X.0t9V
        @Override // X.InterfaceC714370RtQ
        public final boolean onKeyDown(int i, KeyEvent keyEvent) {
            boolean z;
            String string;
            if (this.a.v && i == 4) {
                z = true;
            } else {
                z = false;
            }
            Boolean boolValueOf = Boolean.valueOf(z);
            Intrinsics.checkNotNull(boolValueOf, "null cannot be cast to non-null type kotlin.Boolean");
            boolean zBooleanValue = boolValueOf.booleanValue();
            if (zBooleanValue) {
                C0XNK c0xnk = C0XNK.LJII;
                String[] strArr = new String[2];
                strArr[0] = String.valueOf(i);
                if (keyEvent != null) {
                    string = keyEvent.toString();
                } else {
                    string = null;
                }
                strArr[1] = string;
                c0xnk.LJIILIIL("onKeyDown", false, strArr);
            }
            return zBooleanValue;
        }
    };
    public final C1657990t8c N = new C1657990t8c(this);

    public final ICommonHorizonView d0() {
        C1657820t8L c1657820t8LBh0;
        IFeedSlidesPhotosVM iFeedSlidesPhotosVM = this.g;
        if (iFeedSlidesPhotosVM != null && (c1657820t8LBh0 = iFeedSlidesPhotosVM.bh0()) != null) {
            return (ICommonHorizonView) c1657820t8LBh0.getValue();
        }
        return null;
    }

    public final int e0() {
        FeedItemFragmentVM feedItemFragmentVM;
        QLiveData<Integer> qLiveData;
        Integer value;
        QLiveData<Integer> qLiveData2;
        C1655810t56 c1655810t56 = this.f;
        if ((c1655810t56 != null && (qLiveData2 = c1655810t56.z) != null && (value = qLiveData2.getValue()) != null) || ((feedItemFragmentVM = this.e) != null && (qLiveData = feedItemFragmentVM.H3) != null && (value = qLiveData.getValue()) != null)) {
            return value.intValue();
        }
        return 0;
    }

    @Override // com.bytedance.ies.ugc.aweme.horizon.feed.presenter.PhotosProgressPresenter
    public final void a0(int i) throws JSONException {
        C1681920tlD c1681920tlD;
        super.a0(i);
        if (c0(e0(), this.j) && (c1681920tlD = this.G) != null) {
            c1681920tlD.LIZ(this.N.getSeekbarModel(), this.N.getSeekbarPlayerModel());
        }
    }

    @Override // com.bytedance.ies.ugc.aweme.horizon.feed.presenter.PhotosProgressPresenter, X.C818380Vwn
    public final void bind(VideoItemParams videoItemParams) throws JSONException {
        C1681920tlD c1681920tlD;
        super.bind(videoItemParams);
        if (c0(e0(), this.j) && (c1681920tlD = this.G) != null) {
            c1681920tlD.LIZ(this.N.getSeekbarModel(), this.N.getSeekbarPlayerModel());
        }
    }

    @Override // com.bytedance.ies.ugc.aweme.horizon.feed.presenter.PhotosProgressPresenter, X.C818380Vwn, X.C818150VwQ
    public final void observeVM(Fragment fragment) {
        C2337208z1 c2337208z1LIZJ;
        NextLiveData<C2337008yz> nextLiveData;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        super.observeVM(fragment);
        C1681920tlD c1681920tlD = this.G;
        if (c1681920tlD != null && (c2337208z1LIZJ = c1681920tlD.LIZJ()) != null && (nextLiveData = c2337208z1LIZJ.a) != null) {
            nextLiveData.observe(fragment, new C506510Jmw(new ALambdaS506S0200000_33(this, fragment, 1)));
        }
    }

    @Override // com.bytedance.ies.ugc.aweme.horizon.feed.presenter.PhotosProgressPresenter, X.InterfaceC1076310e0Q
    public final void onMove(MotionEvent motionEvent) {
        C2337208z1 c2337208z1LIZJ;
        NextLiveData<C2337708z6> nextLiveData;
        QLiveData<Boolean> qLiveData;
        QLiveData<Boolean> qLiveData2;
        if (this.H) {
            C0W7J c0w7j = this.F;
            if (c0w7j != null && c0w7j.getParent() == null && Z() != null) {
                C1655810t56 c1655810t56 = this.f;
                if (c1655810t56 != null && (qLiveData2 = c1655810t56.G) != null) {
                    qLiveData2.setValue(Boolean.TRUE);
                }
                ViewGroup viewGroup = this.E;
                if (viewGroup != null) {
                    viewGroup.addView(this.F);
                    C1655810t56 c1655810t562 = this.f;
                    if (c1655810t562 != null && (qLiveData = c1655810t562.F) != null) {
                        qLiveData.setValue(Boolean.TRUE);
                    }
                    TimonTransmit.android_view_View_post(viewGroup, new Runnable() { // from class: X.0t8b
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            int currentPosition;
                            C2337208z1 c2337208z1LIZJ2;
                            NextLiveData<C1366190lXy> nextLiveData2;
                            SlidesProgressPresenter slidesProgressPresenter = this.a;
                            if (slidesProgressPresenter.D) {
                                slidesProgressPresenter.D = false;
                                ICommonHorizonView iCommonHorizonViewD0 = slidesProgressPresenter.d0();
                                if (iCommonHorizonViewD0 != null) {
                                    currentPosition = iCommonHorizonViewD0.getCurrentPosition();
                                } else {
                                    currentPosition = 0;
                                }
                                C1681920tlD c1681920tlD = slidesProgressPresenter.G;
                                if (c1681920tlD != null && (c2337208z1LIZJ2 = c1681920tlD.LIZJ()) != null && (nextLiveData2 = c2337208z1LIZJ2.d) != null) {
                                    C1366190lXy c1366190lXy = new C1366190lXy();
                                    c1366190lXy.LIZ = currentPosition;
                                    c1366190lXy.LIZIZ = false;
                                    nextLiveData2.setValue(c1366190lXy);
                                }
                            }
                        }
                    });
                }
            }
            C0W7J c0w7j2 = this.F;
            if (c0w7j2 != null && c0w7j2.getVisibility() == 8) {
                C0W7J c0w7j3 = this.F;
                if (c0w7j3 != null) {
                    c0w7j3.setVisibility(0);
                }
                FeedListProgressBar feedListProgressBarZ = Z();
                if (feedListProgressBarZ != null) {
                    feedListProgressBarZ.requestDisallowInterceptTouchEvent(true);
                }
            }
            C1681920tlD c1681920tlD = this.G;
            if (c1681920tlD != null && (c2337208z1LIZJ = c1681920tlD.LIZJ()) != null && (nextLiveData = c2337208z1LIZJ.e) != null) {
                C2337708z6 c2337708z6 = new C2337708z6(null);
                c2337708z6.LIZ = motionEvent;
                nextLiveData.setValue(c2337708z6);
            }
            X(true);
            return;
        }
        Y(motionEvent);
    }

    @Override // com.bytedance.ies.ugc.aweme.horizon.feed.presenter.PhotosProgressPresenter, X.InterfaceC1076310e0Q
    public final void LJIILIIL(MotionEvent motionEvent) {
        Integer numValueOf;
        long eventTime;
        QLiveData<Boolean> qLiveData;
        QLiveData<Boolean> qLiveData2;
        ViewGroup viewGroup;
        C2337208z1 c2337208z1LIZJ;
        NextLiveData<C1366190lXy> nextLiveData;
        C2337208z1 c2337208z1LIZJ2;
        NextLiveData<C2337708z6> nextLiveData2;
        QLiveData<Boolean> qLiveData3;
        if (this.w) {
            return;
        }
        if (this.H) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onUpOrCancel: ");
            if (motionEvent != null) {
                numValueOf = Integer.valueOf(motionEvent.getActionMasked());
            } else {
                numValueOf = null;
            }
            sb.append(numValueOf);
            sb.append(" downCount: ");
            sb.append(this.C);
            ALog.e("", StringBuilderCache.release(sb));
            this.C--;
            C1655810t56 c1655810t56 = this.f;
            if (c1655810t56 != null && (qLiveData3 = c1655810t56.F) != null) {
                qLiveData3.setValue(Boolean.FALSE);
            }
            if (motionEvent != null) {
                eventTime = motionEvent.getEventTime() - motionEvent.getDownTime();
            } else {
                eventTime = 0;
            }
            if (this.C <= 0 || ((motionEvent != null && motionEvent.getActionMasked() == 1) || eventTime > 500)) {
                this.C = 0;
                ALog.e("", "onUpOrCancel: reset OSeekbar");
                C1681920tlD c1681920tlD = this.G;
                if (c1681920tlD != null && (c2337208z1LIZJ2 = c1681920tlD.LIZJ()) != null && (nextLiveData2 = c2337208z1LIZJ2.e) != null) {
                    C2337708z6 c2337708z6 = new C2337708z6(null);
                    c2337708z6.LIZ = motionEvent;
                    nextLiveData2.setValue(c2337708z6);
                }
                C1681920tlD c1681920tlD2 = this.G;
                if (c1681920tlD2 != null && (c2337208z1LIZJ = c1681920tlD2.LIZJ()) != null && (nextLiveData = c2337208z1LIZJ.d) != null) {
                    nextLiveData.getValue();
                }
                C0W7J c0w7j = this.F;
                if (c0w7j != null) {
                    c0w7j.setVisibility(8);
                }
                C0W7J c0w7j2 = this.F;
                if (c0w7j2 != null) {
                    ViewParent parent = c0w7j2.getParent();
                    if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, this.F);
                    }
                }
                FeedListProgressBar feedListProgressBarZ = Z();
                if (feedListProgressBarZ != null) {
                    feedListProgressBarZ.requestDisallowInterceptTouchEvent(false);
                }
                C1655810t56 c1655810t562 = this.f;
                if (c1655810t562 != null && (qLiveData2 = c1655810t562.F) != null) {
                    qLiveData2.setValue(Boolean.FALSE);
                }
                C1655810t56 c1655810t563 = this.f;
                if (c1655810t563 != null && (qLiveData = c1655810t563.G) != null) {
                    qLiveData.setValue(Boolean.FALSE);
                }
            }
        } else {
            V();
        }
        X(false);
    }

    @Override // com.bytedance.ies.ugc.aweme.horizon.feed.presenter.PhotosProgressPresenter, X.C818380Vwn
    public final void initView(View rootView) {
        C1681920tlD c1681920tlD;
        C1681920tlD c1681920tlD2;
        QUIManager qUIManager;
        ViewGroup.LayoutParams layoutParams;
        RelativeLayout.LayoutParams layoutParams2;
        ViewGroup.LayoutParams layoutParams3;
        RelativeLayout.LayoutParams layoutParams4;
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        super.initView(rootView);
        this.E = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getQContext().getUiManager().rootView(), R.id.y91);
        int i = C14HE.LJIIL;
        Boolean boolValueOf = Boolean.valueOf(C920003bv.LIZ.LJIIIIZZ);
        C1025120cfr c1025120cfr = null;
        if (boolValueOf != null) {
            boolValueOf.booleanValue();
            if (!Intrinsics.areEqual(this.I, boolValueOf)) {
                this.I = boolValueOf;
                if (!boolValueOf.booleanValue()) {
                    Context context = this.a;
                    if (context != null) {
                        ViewGroup viewGroup = this.E;
                        if (viewGroup != null) {
                            layoutParams3 = viewGroup.getLayoutParams();
                        } else {
                            layoutParams3 = null;
                        }
                        if ((layoutParams3 instanceof RelativeLayout.LayoutParams) && (layoutParams4 = (RelativeLayout.LayoutParams) layoutParams3) != null) {
                            layoutParams4.bottomMargin = (int) UIUtils.dip2Px(context, 51.0f);
                            ViewGroup viewGroup2 = this.E;
                            if (viewGroup2 != null) {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewGroup2, layoutParams4);
                            }
                        }
                    }
                } else {
                    Context context2 = this.a;
                    if (context2 != null) {
                        ViewGroup viewGroup3 = this.E;
                        if (viewGroup3 != null) {
                            layoutParams = viewGroup3.getLayoutParams();
                        } else {
                            layoutParams = null;
                        }
                        if ((layoutParams instanceof RelativeLayout.LayoutParams) && (layoutParams2 = (RelativeLayout.LayoutParams) layoutParams) != null) {
                            layoutParams2.bottomMargin = (int) UIUtils.dip2Px(context2, 1.0f);
                            ViewGroup viewGroup4 = this.E;
                            if (viewGroup4 != null) {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewGroup4, layoutParams2);
                            }
                        }
                    }
                }
            }
        }
        Context context3 = rootView.getContext();
        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
        C0W7J c0w7j = new C0W7J(context3);
        this.F = c0w7j;
        if (FollowUpPlaybackSequenceExperiment.LIZIZ()) {
            c1681920tlD = new C1681920tlD(c0w7j, this.h, 2);
        } else {
            c1681920tlD = new C1681920tlD(c0w7j, null, 6);
        }
        this.G = c1681920tlD;
        C0W7J c0w7j2 = this.F;
        if (c0w7j2 != null) {
            FrameLayout.LayoutParams layoutParams5 = new FrameLayout.LayoutParams(-1, -2);
            layoutParams5.gravity = 80;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c0w7j2, layoutParams5);
        }
        C0W7J c0w7j3 = this.F;
        if (c0w7j3 != null) {
            c0w7j3.setVisibility(8);
        }
        C0W7J c0w7j4 = this.F;
        if (c0w7j4 != null) {
            c0w7j4.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: X.0EeF
                @Override // android.view.View.OnFocusChangeListener
                public final void onFocusChange(View view, boolean z) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onFocusChangeListener: hasFocus ");
                    sb.append(z);
                    sb.append(' ');
                    sb.append(view);
                    ALog.e("", StringBuilderCache.release(sb));
                }
            });
        }
        if (((Number) QContextLifecycleLeakFix.LIZ.getValue()).intValue() == 2 && (c1681920tlD2 = this.G) != null && (qUIManager = c1681920tlD2.LIZ) != null) {
            VideoItemParams videoItemParams = this.videoItemParams;
            if (videoItemParams != null) {
                c1025120cfr = videoItemParams.feedItemFragment;
            }
            qUIManager.setFragment(c1025120cfr);
        }
    }

    @Override // com.bytedance.ies.ugc.aweme.horizon.feed.presenter.PhotosProgressPresenter, X.InterfaceC1076310e0Q
    public final void onDown(MotionEvent ev) {
        boolean zC0;
        int currentPosition;
        C2337208z1 c2337208z1LIZJ;
        NextLiveData<C2337708z6> nextLiveData;
        C2337208z1 c2337208z1LIZJ2;
        NextLiveData<C1366190lXy> nextLiveData2;
        Intrinsics.checkNotNullParameter(ev, "ev");
        super.onDown(ev);
        if (SlidesProgressOptExperiment.LIZ()) {
            zC0 = c0(e0(), this.j);
        } else if (c0(e0(), this.j) && this.videoItemParams.mFeedContext.feedPlayerContext().LJIJI(this.j)) {
            zC0 = true;
        } else {
            zC0 = false;
        }
        this.H = zC0;
        if (zC0) {
            this.C++;
            ICommonHorizonView iCommonHorizonViewD0 = d0();
            if (iCommonHorizonViewD0 != null) {
                currentPosition = iCommonHorizonViewD0.getCurrentPosition();
            } else {
                currentPosition = 0;
            }
            C1681920tlD c1681920tlD = this.G;
            if (c1681920tlD != null && (c2337208z1LIZJ2 = c1681920tlD.LIZJ()) != null && (nextLiveData2 = c2337208z1LIZJ2.d) != null) {
                C1366190lXy c1366190lXy = new C1366190lXy();
                c1366190lXy.LIZ = currentPosition;
                c1366190lXy.LIZIZ = false;
                nextLiveData2.setValue(c1366190lXy);
            }
            C1681920tlD c1681920tlD2 = this.G;
            if (c1681920tlD2 != null && (c2337208z1LIZJ = c1681920tlD2.LIZJ()) != null && (nextLiveData = c2337208z1LIZJ.e) != null) {
                C2337708z6 c2337708z6 = new C2337708z6(null);
                c2337708z6.LIZ = ev;
                nextLiveData.setValue(c2337708z6);
            }
        }
    }

    public static boolean c0(int i, Aweme aweme) {
        List<ImageUrlStruct> list;
        ImageUrlStruct imageUrlStruct;
        int i2;
        List<ImageUrlStruct> list2;
        ImageUrlStruct imageUrlStruct2;
        Video video;
        if (!C1660490tCe.LJIIJJI(aweme) || aweme == null || (list = aweme.images) == null || (imageUrlStruct = (ImageUrlStruct) CollectionsKt___CollectionsKt.getOrNull(list, i)) == null || imageUrlStruct.clipType != 4 || CommonAdDataBaseUtils.LJL(aweme)) {
            return false;
        }
        if (SlidesProgressOptExperiment.LIZ()) {
            i2 = 6000;
        } else {
            i2 = 15000;
        }
        if (aweme != null && (list2 = aweme.images) != null && (imageUrlStruct2 = (ImageUrlStruct) CollectionsKt___CollectionsKt.getOrNull(list2, i)) != null && (video = imageUrlStruct2.video) != null && video.getDuration() > i2) {
            return true;
        }
        return false;
    }
}
