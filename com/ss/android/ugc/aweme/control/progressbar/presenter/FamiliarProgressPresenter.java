package com.ss.android.ugc.aweme.control.progressbar.presenter;

import X.C0W7K;
import X.C1366190lXy;
import X.C1400160mQl;
import X.C1655810t56;
import X.C1659250tAe;
import X.C1681930tlE;
import X.C2248551Css;
import X.C2337208z1;
import X.C2337708z6;
import X.C818380Vwn;
import X.InterfaceC1076310e0Q;
import X.InterfaceC1657860t8P;
import X.InterfaceC714370RtQ;
import Y.AObjectS170S0100000_33;
import android.content.Context;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewPropertyAnimator;
import android.widget.RelativeLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aweme.photos.vm.IFeedSlidesPhotosVM;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.control.progressbar.presenter.FamiliarProgressPresenter;
import com.ss.android.ugc.aweme.familiar.feed.api.IPinchViewModel;
import com.ss.android.ugc.aweme.familiar.feed.api.ui.StoryListProgressBar;
import com.ss.android.ugc.aweme.feed.cleanmode.CleanModeCommand;
import com.ss.android.ugc.aweme.feed.cleanmode.CleanModeService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.ml.video.chapter.ChapterService;
import com.ss.android.ugc.aweme.o.oseekbar.uimodule.OSeekbarContainerUIModule;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.tools.utils.UIUtils;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import t.TimonTransmit;

/* loaded from: classes28.dex */
public abstract class FamiliarProgressPresenter extends C818380Vwn implements InterfaceC1076310e0Q {
    public IPinchViewModel A;
    public Boolean D;

    /* renamed from: m, reason: collision with root package name */
    public StoryListProgressBar f9278m;
    public C1659250tAe n;
    public InterfaceC1657860t8P o;
    public ViewGroup p;
    public C0W7K q;
    public C1681930tlE r;
    public int s;

    /* renamed from: t, reason: collision with root package name */
    public float f9279t;
    public View u;
    public boolean v;
    public int w;
    public boolean x = true;
    public boolean y = true;
    public boolean z = true;
    public final C1400160mQl B = new InterfaceC714370RtQ() { // from class: X.0mQl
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
    public final Function4<Boolean, String, Object, Function4<? super String, ? super Boolean, ? super Boolean, ? super Integer, Unit>, Unit> C = C2248551Css.LIZIZ.LJIIL(0);

    public boolean V() {
        return false;
    }

    public void Z(MotionEvent motionEvent) {
    }

    public abstract String b0();

    public boolean c0() {
        return false;
    }

    public int getCurrentPosition() {
        return 0;
    }

    @Override // X.InterfaceC1076310e0Q
    public final void onLongPress() {
    }

    @Override // X.C818380Vwn
    public void unBind() throws JSONException {
        C1681930tlE c1681930tlE = this.r;
        if (c1681930tlE != null) {
            EventBusWrapper.unregister(c1681930tlE);
            c1681930tlE.LIZ.unbind(OSeekbarContainerUIModule.class);
        }
    }

    public final int a0() {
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

    public void W() {
        ViewParent parent;
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt;
        Set<Integer> exposureItemSet;
        QLiveData<Boolean> qLiveData;
        C1655810t56 c1655810t56 = this.f;
        if (c1655810t56 != null && (qLiveData = c1655810t56.F) != null) {
            qLiveData.setValue(Boolean.FALSE);
        }
        IFeedSlidesPhotosVM iFeedSlidesPhotosVM = this.g;
        String aid = null;
        if (iFeedSlidesPhotosVM != null) {
            C1659250tAe c1659250tAe = this.n;
            if (c1659250tAe != null) {
                exposureItemSet = c1659250tAe.getExposureItemSet();
            } else {
                exposureItemSet = null;
            }
            iFeedSlidesPhotosVM.EW0(exposureItemSet, false);
        }
        C1659250tAe c1659250tAe2 = this.n;
        if (c1659250tAe2 != null) {
            c1659250tAe2.o = 0.0f;
            c1659250tAe2.p = 0.0f;
            View view = c1659250tAe2.j;
            if ((view instanceof ViewGroup) && (viewGroup2 = (ViewGroup) view) != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup2, 0)) != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.setBackgroundDrawable(null);
                ViewPropertyAnimator viewPropertyAnimatorAnimate = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.animate();
                if (viewPropertyAnimatorAnimate != null) {
                    viewPropertyAnimatorAnimate.scaleX(1.0f);
                    viewPropertyAnimatorAnimate.scaleY(1.0f);
                    viewPropertyAnimatorAnimate.setDuration(200L);
                    viewPropertyAnimatorAnimate.start();
                }
            }
            c1659250tAe2.j = null;
            c1659250tAe2.k = 0;
            c1659250tAe2.f.setText("");
            c1659250tAe2.q = null;
            c1659250tAe2.b.setPadding(0, 0, 0, 0);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(c1659250tAe2.b);
            c1659250tAe2.f3579t = null;
            c1659250tAe2.i.c.clear();
        }
        C1659250tAe c1659250tAe3 = this.n;
        if (c1659250tAe3 != null) {
            c1659250tAe3.setVisibility(8);
        }
        C1659250tAe c1659250tAe4 = this.n;
        if (c1659250tAe4 != null) {
            parent = c1659250tAe4.getParent();
        } else {
            parent = null;
        }
        if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, this.n);
        }
        StoryListProgressBar storyListProgressBar = this.f9278m;
        if (storyListProgressBar != null) {
            storyListProgressBar.requestDisallowInterceptTouchEvent(false);
        }
        StoryListProgressBar storyListProgressBar2 = this.f9278m;
        if (storyListProgressBar2 != null) {
            storyListProgressBar2.setIsTouchable(true);
        }
        StoryListProgressBar storyListProgressBar3 = this.f9278m;
        if (storyListProgressBar3 != null) {
            storyListProgressBar3.setVisibility(0);
        }
        IPinchViewModel iPinchViewModel = this.A;
        if (iPinchViewModel != null) {
            Aweme aweme = this.j;
            if (aweme != null) {
                aid = aweme.getAid();
            }
            iPinchViewModel.NR(aid, false);
        }
    }

    @Override // X.C818380Vwn, X.C818150VwQ
    public void observeVM(Fragment fragment) {
        QLiveData<Integer> doAdaptation;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        super.observeVM(fragment);
        FeedItemFragmentVM feedItemFragmentVM = this.e;
        if (feedItemFragmentVM != null && (doAdaptation = feedItemFragmentVM.getDoAdaptation()) != null) {
            doAdaptation.observe(fragment, new AObjectS170S0100000_33(this, 119));
        }
    }

    public void Y(boolean z) {
        FragmentActivity activity;
        if (this.v == z) {
            return;
        }
        this.v = z;
        CleanModeCommand cleanModeCommand = new CleanModeCommand(z, "slides_gallery");
        cleanModeCommand.LJII |= 16;
        CleanModeService cleanModeService = CleanModeService.INSTANCE;
        Fragment fragment = this.c;
        if (fragment != null) {
            activity = fragment.getActivity();
        } else {
            activity = null;
        }
        cleanModeService.toggleCleanMode(activity, this.h, cleanModeCommand);
    }

    @Override // X.InterfaceC1076310e0Q
    public final void onDown(MotionEvent ev) {
        C2337208z1 c2337208z1LIZIZ;
        NextLiveData<C2337708z6> nextLiveData;
        C2337208z1 c2337208z1LIZIZ2;
        NextLiveData<C1366190lXy> nextLiveData2;
        Intrinsics.checkNotNullParameter(ev, "ev");
        this.z = c0();
        if (V()) {
            this.w++;
            int currentPosition = getCurrentPosition();
            C1681930tlE c1681930tlE = this.r;
            if (c1681930tlE != null && (c2337208z1LIZIZ2 = c1681930tlE.LIZIZ()) != null && (nextLiveData2 = c2337208z1LIZIZ2.d) != null) {
                C1366190lXy c1366190lXy = new C1366190lXy();
                c1366190lXy.LIZ = currentPosition;
                c1366190lXy.LIZIZ = false;
                nextLiveData2.setValue(c1366190lXy);
            }
            C1681930tlE c1681930tlE2 = this.r;
            if (c1681930tlE2 != null && (c2337208z1LIZIZ = c1681930tlE2.LIZIZ()) != null && (nextLiveData = c2337208z1LIZIZ.e) != null) {
                C2337708z6 c2337708z6 = new C2337708z6(null);
                c2337708z6.LIZ = ev;
                nextLiveData.setValue(c2337708z6);
            }
        }
    }

    public void onMove(MotionEvent motionEvent) {
        C2337208z1 c2337208z1LIZIZ;
        NextLiveData<C2337708z6> nextLiveData;
        QLiveData<Boolean> qLiveData;
        QLiveData<Boolean> qLiveData2;
        if (V()) {
            C0W7K c0w7k = this.q;
            if (c0w7k != null && c0w7k.getParent() == null && this.f9278m != null) {
                C1655810t56 c1655810t56 = this.f;
                if (c1655810t56 != null && (qLiveData2 = c1655810t56.G) != null) {
                    qLiveData2.setValue(Boolean.TRUE);
                }
                ViewGroup viewGroup = this.p;
                if (viewGroup != null) {
                    viewGroup.addView(this.q);
                    C1655810t56 c1655810t562 = this.f;
                    if (c1655810t562 != null && (qLiveData = c1655810t562.F) != null) {
                        qLiveData.setValue(Boolean.TRUE);
                    }
                    TimonTransmit.android_view_View_post(viewGroup, new Runnable() { // from class: X.0mQk
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            C2337208z1 c2337208z1LIZIZ2;
                            NextLiveData<C1366190lXy> nextLiveData2;
                            FamiliarProgressPresenter familiarProgressPresenter = this.a;
                            if (familiarProgressPresenter.x) {
                                familiarProgressPresenter.x = false;
                                int currentPosition = familiarProgressPresenter.getCurrentPosition();
                                C1681930tlE c1681930tlE = familiarProgressPresenter.r;
                                if (c1681930tlE != null && (c2337208z1LIZIZ2 = c1681930tlE.LIZIZ()) != null && (nextLiveData2 = c2337208z1LIZIZ2.d) != null) {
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
            C0W7K c0w7k2 = this.q;
            if (c0w7k2 != null && c0w7k2.getVisibility() == 8) {
                C0W7K c0w7k3 = this.q;
                if (c0w7k3 != null) {
                    c0w7k3.setVisibility(0);
                }
                StoryListProgressBar storyListProgressBar = this.f9278m;
                if (storyListProgressBar != null) {
                    storyListProgressBar.requestDisallowInterceptTouchEvent(true);
                }
            }
            C1681930tlE c1681930tlE = this.r;
            if (c1681930tlE != null && (c2337208z1LIZIZ = c1681930tlE.LIZIZ()) != null && (nextLiveData = c2337208z1LIZIZ.e) != null) {
                C2337708z6 c2337708z6 = new C2337708z6(null);
                c2337708z6.LIZ = motionEvent;
                nextLiveData.setValue(c2337708z6);
            }
            Y(true);
            return;
        }
        Z(motionEvent);
    }

    @Override // X.InterfaceC1076310e0Q
    public final void LJIILIIL(MotionEvent motionEvent) {
        Integer numValueOf;
        long eventTime;
        QLiveData<Boolean> qLiveData;
        QLiveData<Boolean> qLiveData2;
        ViewGroup viewGroup;
        C2337208z1 c2337208z1LIZIZ;
        NextLiveData<C1366190lXy> nextLiveData;
        C2337208z1 c2337208z1LIZIZ2;
        NextLiveData<C2337708z6> nextLiveData2;
        QLiveData<Boolean> qLiveData3;
        if (V()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onUpOrCancel: ");
            C1366190lXy value = null;
            if (motionEvent != null) {
                numValueOf = Integer.valueOf(motionEvent.getActionMasked());
            } else {
                numValueOf = null;
            }
            sb.append(numValueOf);
            sb.append(" downCount: ");
            sb.append(this.w);
            ALog.e("StoryProgressPtr", StringBuilderCache.release(sb));
            int i = -1;
            this.w--;
            C1655810t56 c1655810t56 = this.f;
            if (c1655810t56 != null && (qLiveData3 = c1655810t56.F) != null) {
                qLiveData3.setValue(Boolean.FALSE);
            }
            if (motionEvent != null) {
                eventTime = motionEvent.getEventTime() - motionEvent.getDownTime();
            } else {
                eventTime = 0;
            }
            if (this.w <= 0 || ((motionEvent != null && motionEvent.getActionMasked() == 1) || eventTime > 500)) {
                this.w = 0;
                ALog.e("StoryProgressPtr", "onUpOrCancel: reset OSeekbar");
                C1681930tlE c1681930tlE = this.r;
                if (c1681930tlE != null && (c2337208z1LIZIZ2 = c1681930tlE.LIZIZ()) != null && (nextLiveData2 = c2337208z1LIZIZ2.e) != null) {
                    C2337708z6 c2337708z6 = new C2337708z6(null);
                    c2337708z6.LIZ = motionEvent;
                    nextLiveData2.setValue(c2337708z6);
                }
                C1681930tlE c1681930tlE2 = this.r;
                if (c1681930tlE2 != null && (c2337208z1LIZIZ = c1681930tlE2.LIZIZ()) != null && (nextLiveData = c2337208z1LIZIZ.d) != null) {
                    value = nextLiveData.getValue();
                }
                ChapterService.Companion companion = ChapterService.Companion;
                ChapterService chapterService = companion.get();
                if (value != null) {
                    i = value.LIZ;
                }
                if (!chapterService.LJIIL(i)) {
                    companion.get().LIZJ("drag_bar");
                }
                C0W7K c0w7k = this.q;
                if (c0w7k != null) {
                    c0w7k.setVisibility(8);
                }
                C0W7K c0w7k2 = this.q;
                if (c0w7k2 != null) {
                    ViewParent parent = c0w7k2.getParent();
                    if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, this.q);
                    }
                }
                C1655810t56 c1655810t562 = this.f;
                if (c1655810t562 != null && (qLiveData2 = c1655810t562.F) != null) {
                    qLiveData2.setValue(Boolean.FALSE);
                }
                C1655810t56 c1655810t563 = this.f;
                if (c1655810t563 != null && (qLiveData = c1655810t563.G) != null) {
                    qLiveData.setValue(Boolean.FALSE);
                }
                StoryListProgressBar storyListProgressBar = this.f9278m;
                if (storyListProgressBar != null) {
                    storyListProgressBar.requestDisallowInterceptTouchEvent(false);
                }
            }
        } else {
            W();
        }
        Y(false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void X(final Boolean bool) {
        RelativeLayout.LayoutParams layoutParams;
        RelativeLayout.LayoutParams layoutParams2;
        ViewGroup.LayoutParams layoutParams3;
        final RelativeLayout.LayoutParams layoutParams4;
        Aweme aweme;
        if (bool != null) {
            bool.booleanValue();
            Object layoutParams5 = null;
            if (C2248551Css.LIZIZ.LJ()) {
                final Context context = this.a;
                if (context != null) {
                    ViewGroup viewGroup = this.p;
                    if (viewGroup != null) {
                        layoutParams3 = viewGroup.getLayoutParams();
                    } else {
                        layoutParams3 = null;
                    }
                    if ((layoutParams3 instanceof RelativeLayout.LayoutParams) && (layoutParams4 = (RelativeLayout.LayoutParams) layoutParams3) != null) {
                        Function4<Boolean, String, Object, Function4<? super String, ? super Boolean, ? super Boolean, ? super Integer, Unit>, Unit> function4 = this.C;
                        VideoItemParams videoItemParams = this.videoItemParams;
                        if (videoItemParams != null && (aweme = videoItemParams.getAweme()) != null) {
                            layoutParams5 = aweme.getAid();
                        }
                        function4.invoke(bool, layoutParams5, this.videoItemParams, new Function4<String, Boolean, Boolean, Integer, Unit>() { // from class: com.ss.android.ugc.aweme.control.progressbar.presenter.FamiliarProgressPresenter$doAdaptingBottom$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(4);
                            }

                            @Override // kotlin.jvm.functions.Function4
                            public /* bridge */ /* synthetic */ Unit invoke(String str, Boolean bool2, Boolean bool3, Integer num) {
                                String aid;
                                float fDip2Px;
                                Aweme aweme2;
                                String str2 = str;
                                int iIntValue = num.intValue();
                                VideoItemParams videoItemParams2 = this.this$0.videoItemParams;
                                if (videoItemParams2 != null && (aweme2 = videoItemParams2.getAweme()) != null) {
                                    aid = aweme2.getAid();
                                } else {
                                    aid = null;
                                }
                                if (Intrinsics.areEqual(str2, aid)) {
                                    RelativeLayout.LayoutParams layoutParams6 = layoutParams4;
                                    if (!bool.booleanValue()) {
                                        fDip2Px = UIUtils.dip2Px(context, 51.0f);
                                    } else {
                                        fDip2Px = UIUtils.dip2Px(context, 1.0f);
                                    }
                                    layoutParams6.bottomMargin = ((int) fDip2Px) + iIntValue;
                                    ViewGroup viewGroup2 = this.this$0.p;
                                    if (viewGroup2 != null) {
                                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewGroup2, layoutParams4);
                                    }
                                }
                                return Unit.INSTANCE;
                            }
                        });
                        return;
                    }
                    return;
                }
                return;
            }
            if (Intrinsics.areEqual(this.D, bool)) {
                return;
            }
            this.D = bool;
            if (!bool.booleanValue()) {
                Context context2 = this.a;
                if (context2 == null) {
                    return;
                }
                ViewGroup viewGroup2 = this.p;
                if (viewGroup2 != null) {
                    layoutParams5 = viewGroup2.getLayoutParams();
                }
                if (!(layoutParams5 instanceof RelativeLayout.LayoutParams) || (layoutParams2 = (RelativeLayout.LayoutParams) layoutParams5) == null) {
                    return;
                }
                layoutParams2.bottomMargin = (int) UIUtils.dip2Px(context2, 51.0f);
                ViewGroup viewGroup3 = this.p;
                if (viewGroup3 == null) {
                    return;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewGroup3, layoutParams2);
                return;
            }
            Context context3 = this.a;
            if (context3 == null) {
                return;
            }
            ViewGroup viewGroup4 = this.p;
            if (viewGroup4 != null) {
                layoutParams5 = viewGroup4.getLayoutParams();
            }
            if (!(layoutParams5 instanceof RelativeLayout.LayoutParams) || (layoutParams = (RelativeLayout.LayoutParams) layoutParams5) == null) {
                return;
            }
            layoutParams.bottomMargin = (int) UIUtils.dip2Px(context3, 1.0f);
            ViewGroup viewGroup5 = this.p;
            if (viewGroup5 == null) {
                return;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewGroup5, layoutParams);
        }
    }
}
