package com.ss.android.ugc.aweme.minilunaplayer.views.lyrics.longlyrics.indicatorlyrics;

import X.AbstractC1363360lTP;
import X.AbstractC2194381Anh;
import X.AbstractC2198771Aum;
import X.C1900440zRf;
import X.C2198441AuF;
import X.C2198581AuT;
import X.C2198591AuU;
import X.C2198641AuZ;
import X.C2198661Aub;
import X.C2198751Auk;
import X.C2198801Aup;
import X.C2198831Aus;
import X.C2198861Auv;
import X.C2255808lt;
import X.C510070Jsg;
import X.InterfaceC1363350lTO;
import X.InterfaceC2198901Auz;
import X.InterfaceC2255908lu;
import X.InterfaceC675090QTg;
import Y.ASListenerS32S0100000_46;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.dsp.common.arch.MDBaseFragment;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.minilunaplayer.views.base.FadingEdgeFrameLayout;
import com.ss.android.ugc.aweme.minilunaplayer.views.lyrics.SentenceType;
import com.ss.android.ugc.aweme.minilunaplayer.views.lyrics.longlyrics.indicatorlyrics.IndicatorAndLyricsDelegate;
import com.ss.android.ugc.aweme.minilunaplayer.views.lyrics.longlyrics.indicatorlyrics.IndicatorAndLyricsViewModel;
import com.ss.android.ugc.aweme.minilunaplayer.views.lyrics.longlyrics.indicatorlyrics.indicator.IndicatorView;
import com.ss.android.ugc.aweme.minilunaplayer.views.lyrics.longlyrics.indicatorlyrics.indicator.IndicatorViewController;
import com.ss.android.ugc.aweme.minilunaplayer.views.lyrics.longlyrics.indicatorlyrics.indicator.UpdateIndicatorViewType;
import com.ss.android.ugc.aweme.minilunaplayer.views.lyrics.longlyrics.indicatorlyrics.lyrics.LyricsLiveDataController;
import com.ss.android.ugc.aweme.minilunaplayer.views.lyrics.longlyrics.indicatorlyrics.lyrics.LyricsViewController;
import com.ss.android.ugc.aweme.minilunaplayer.views.lyrics.longlyrics.indicatorlyrics.lyrics.data.UpdateLyricsMethod;
import com.ss.android.ugc.aweme.minilunaplayer.views.lyrics.longlyrics.indicatorlyrics.lyrics.view.LongLyricsRecyclerView;
import com.ss.android.ugc.aweme.minilunaplayer.views.lyrics.longlyrics.indicatorlyrics.lyrics.view.viewholder.LyricView;
import com.ss.android.ugc.aweme.minilunaplayer.views.lyrics.longlyrics.theme.LongLyricsTheme;
import java.lang.reflect.Field;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS930S0100000_46;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class IndicatorAndLyricsDelegate extends AbstractC1363360lTP<IndicatorAndLyricsViewModel> {
    public final InterfaceC1363350lTO LIZLLL;
    public C2198751Auk LJ;

    @Override // X.AbstractC1363360lTP, X.InterfaceC2193721Amd
    public final void onPause() {
        IndicatorAndLyricsViewModel indicatorAndLyricsViewModel = (IndicatorAndLyricsViewModel) this.LIZJ;
        if (indicatorAndLyricsViewModel != null) {
            LyricsLiveDataController lyricsLiveDataControllerZk1 = indicatorAndLyricsViewModel.Zk1();
            lyricsLiveDataControllerZk1.h = lyricsLiveDataControllerZk1.g;
        }
    }

    @Override // X.AbstractC1363360lTP
    public final void LIZ() {
        AbstractC2194381Anh abstractC2194381AnhLJLLLL;
        IndicatorAndLyricsViewModel indicatorAndLyricsViewModel = (IndicatorAndLyricsViewModel) this.LIZJ;
        if (indicatorAndLyricsViewModel != null) {
            LongLyricsTheme lyricsTheme = C2198441AuF.LIZ(this.LIZIZ);
            InterfaceC1363350lTO interfaceC1363350lTO = this.LIZLLL;
            if (interfaceC1363350lTO != null) {
                abstractC2194381AnhLJLLLL = interfaceC1363350lTO.LJLLLL();
            } else {
                abstractC2194381AnhLJLLLL = null;
            }
            Intrinsics.checkNotNullParameter(lyricsTheme, "lyricsTheme");
            indicatorAndLyricsViewModel.k = abstractC2194381AnhLJLLLL;
            LyricsLiveDataController lyricsLiveDataControllerZk1 = indicatorAndLyricsViewModel.Zk1();
            lyricsLiveDataControllerZk1.getClass();
            lyricsLiveDataControllerZk1.d = abstractC2194381AnhLJLLLL;
            if (abstractC2194381AnhLJLLLL != null) {
                abstractC2194381AnhLJLLLL.LJIJ(lyricsLiveDataControllerZk1.e);
            }
            lyricsLiveDataControllerZk1.f11284m = lyricsTheme;
            C2198591AuU c2198591AuU = (C2198591AuU) indicatorAndLyricsViewModel.g.getValue();
            c2198591AuU.getClass();
            c2198591AuU.d = lyricsTheme;
        }
    }

    @Override // X.AbstractC1363360lTP, X.InterfaceC2193721Amd
    public final void onResume() {
        AbstractC2194381Anh abstractC2194381Anh;
        int iLongValue;
        IndicatorAndLyricsViewModel indicatorAndLyricsViewModel = (IndicatorAndLyricsViewModel) this.LIZJ;
        if (indicatorAndLyricsViewModel != null) {
            LyricsLiveDataController lyricsLiveDataControllerZk1 = indicatorAndLyricsViewModel.Zk1();
            Integer num = lyricsLiveDataControllerZk1.h;
            lyricsLiveDataControllerZk1.h = null;
            if (!Intrinsics.areEqual(num, lyricsLiveDataControllerZk1.g) && num != null && (abstractC2194381Anh = lyricsLiveDataControllerZk1.d) != null) {
                Long lLJIIIIZZ = abstractC2194381Anh.LJIIIIZZ();
                if (lLJIIIIZZ != null) {
                    iLongValue = (int) lLJIIIIZZ.longValue();
                } else {
                    iLongValue = 0;
                }
                lyricsLiveDataControllerZk1.LJII(iLongValue + ((int) lyricsLiveDataControllerZk1.LJI()), UpdateLyricsMethod.PLAYING_LYRIC_VIEW_INDEX_CHANGED);
            }
        }
    }

    @Override // X.AbstractC1363360lTP
    public final void LIZJ() {
        MutableLiveData<C2198831Aus> mutableLiveData;
        MutableLiveData<C2198861Auv> mutableLiveData2;
        MutableLiveData mutableLiveData3;
        MutableLiveData mutableLiveData4;
        IndicatorAndLyricsViewModel indicatorAndLyricsViewModel = (IndicatorAndLyricsViewModel) this.LIZJ;
        if (indicatorAndLyricsViewModel != null && (mutableLiveData4 = indicatorAndLyricsViewModel.e) != null) {
            C510070Jsg.LIZ(this.LIZIZ, mutableLiveData4, new ALambdaS930S0100000_46(this, 562));
        }
        IndicatorAndLyricsViewModel indicatorAndLyricsViewModel2 = (IndicatorAndLyricsViewModel) this.LIZJ;
        if (indicatorAndLyricsViewModel2 != null && (mutableLiveData3 = indicatorAndLyricsViewModel2.h) != null) {
            C510070Jsg.LIZ(this.LIZIZ, mutableLiveData3, new ALambdaS930S0100000_46(this, 563));
        }
        IndicatorAndLyricsViewModel indicatorAndLyricsViewModel3 = (IndicatorAndLyricsViewModel) this.LIZJ;
        if (indicatorAndLyricsViewModel3 != null && (mutableLiveData2 = indicatorAndLyricsViewModel3.i) != null) {
            C510070Jsg.LIZ(this.LIZIZ, mutableLiveData2, new ALambdaS930S0100000_46(this, 564));
        }
        IndicatorAndLyricsViewModel indicatorAndLyricsViewModel4 = (IndicatorAndLyricsViewModel) this.LIZJ;
        if (indicatorAndLyricsViewModel4 != null && (mutableLiveData = indicatorAndLyricsViewModel4.j) != null) {
            C510070Jsg.LIZ(this.LIZIZ, mutableLiveData, new ALambdaS930S0100000_46(this, 565));
        }
    }

    public final void LIZLLL(Integer num) {
        boolean z;
        Integer numLIZIZ;
        Long lYk1;
        AbstractC2198771Aum abstractC2198771Aum;
        LongLyricsRecyclerView longLyricsRecyclerView;
        C2198751Auk c2198751Auk;
        LyricsViewController lyricsViewController;
        LongLyricsRecyclerView longLyricsRecyclerView2;
        SentenceType sentenceType = null;
        if (num != null || ((c2198751Auk = this.LJ) != null && (lyricsViewController = c2198751Auk.LIZ) != null && (longLyricsRecyclerView2 = lyricsViewController.LIZJ) != null && (num = Integer.valueOf(longLyricsRecyclerView2.getScrollState())) != null)) {
            int iIntValue = num.intValue();
            C2198751Auk c2198751Auk2 = this.LJ;
            if (c2198751Auk2 != null) {
                LyricsViewController lyricsViewController2 = c2198751Auk2.LIZ;
                if (lyricsViewController2 != null && (longLyricsRecyclerView = lyricsViewController2.LIZJ) != null) {
                    z = longLyricsRecyclerView.c;
                } else {
                    z = false;
                }
                C2198751Auk c2198751Auk3 = this.LJ;
                if (c2198751Auk3 != null && (numLIZIZ = c2198751Auk3.LIZIZ()) != null) {
                    int iIntValue2 = numLIZIZ.intValue();
                    IndicatorAndLyricsViewModel indicatorAndLyricsViewModel = (IndicatorAndLyricsViewModel) this.LIZJ;
                    if (indicatorAndLyricsViewModel != null && (lYk1 = indicatorAndLyricsViewModel.Yk1(iIntValue2)) != null) {
                        long jLongValue = lYk1.longValue();
                        IndicatorAndLyricsViewModel indicatorAndLyricsViewModel2 = (IndicatorAndLyricsViewModel) this.LIZJ;
                        if (indicatorAndLyricsViewModel2 != null) {
                            CopyOnWriteArrayList<AbstractC2198771Aum> copyOnWriteArrayList = indicatorAndLyricsViewModel2.Zk1().f;
                            if (copyOnWriteArrayList != null) {
                                abstractC2198771Aum = (AbstractC2198771Aum) CollectionsKt___CollectionsKt.getOrNull(copyOnWriteArrayList, iIntValue2);
                            } else {
                                abstractC2198771Aum = null;
                            }
                            if (abstractC2198771Aum instanceof C2198641AuZ) {
                                sentenceType = ((C2198641AuZ) abstractC2198771Aum).LJFF;
                            }
                        }
                        if (sentenceType == SentenceType.LYRIC_CONTRIBUTOR) {
                            IndicatorAndLyricsViewModel indicatorAndLyricsViewModel3 = (IndicatorAndLyricsViewModel) this.LIZJ;
                            if (indicatorAndLyricsViewModel3 != null) {
                                indicatorAndLyricsViewModel3.cl1(null, z, iIntValue, jLongValue, false, UpdateIndicatorViewType.SCROLL_CONTRIBUTOR_SENTENCES);
                                return;
                            }
                            return;
                        }
                        IndicatorAndLyricsViewModel indicatorAndLyricsViewModel4 = (IndicatorAndLyricsViewModel) this.LIZJ;
                        if (indicatorAndLyricsViewModel4 != null) {
                            indicatorAndLyricsViewModel4.cl1(null, z, iIntValue, jLongValue, true, UpdateIndicatorViewType.SCROLL);
                        }
                    }
                }
            }
        }
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [X.1Auh] */
    /* JADX WARN: Type inference failed for: r8v0, types: [X.1AuY] */
    @Override // X.AbstractC1363360lTP
    public final void LIZIZ(View parentView) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        ViewGroup.LayoutParams layoutParams2;
        Intrinsics.checkNotNullParameter(parentView, "parentView");
        C2198751Auk c2198751Auk = new C2198751Auk();
        LongLyricsTheme longLyricsTheme = C2198441AuF.LIZ(this.LIZIZ);
        final ?? r2 = new InterfaceC675090QTg() { // from class: X.1Auh
            @Override // X.InterfaceC675090QTg
            public final void ko0(LyricView lyricView) {
                Intrinsics.checkNotNullParameter(lyricView, "lyricView");
            }

            @Override // X.InterfaceC675080QTf
            public final void em(Boolean bool, Integer num) {
                IndicatorAndLyricsViewModel indicatorAndLyricsViewModel = (IndicatorAndLyricsViewModel) this.a.LIZJ;
                if (indicatorAndLyricsViewModel != null) {
                    indicatorAndLyricsViewModel.em(bool, num);
                }
            }
        };
        final ?? r8 = new InterfaceC2255908lu() { // from class: X.1AuY
            @Override // X.InterfaceC2255908lu
            public void onReceiveFirstMoveEvent() {
                IndicatorAndLyricsViewModel indicatorAndLyricsViewModel = (IndicatorAndLyricsViewModel) this.a.LIZJ;
                if (indicatorAndLyricsViewModel != null) {
                    indicatorAndLyricsViewModel.onReceiveFirstMoveEvent();
                }
                this.a.LIZLLL(null);
            }

            @Override // X.InterfaceC2255908lu
            public void onReceiveUpEvent() {
                LyricsViewController lyricsViewController;
                LongLyricsRecyclerView longLyricsRecyclerView;
                Integer numLIZ;
                IndicatorAndLyricsViewModel indicatorAndLyricsViewModel = (IndicatorAndLyricsViewModel) this.a.LIZJ;
                if (indicatorAndLyricsViewModel != null) {
                    indicatorAndLyricsViewModel.onReceiveUpEvent();
                }
                IndicatorAndLyricsDelegate indicatorAndLyricsDelegate = this.a;
                indicatorAndLyricsDelegate.LIZLLL(null);
                C2198751Auk c2198751Auk2 = indicatorAndLyricsDelegate.LJ;
                if (c2198751Auk2 != null && (lyricsViewController = c2198751Auk2.LIZ) != null) {
                    LongLyricsRecyclerView longLyricsRecyclerView2 = lyricsViewController.LIZJ;
                    if ((longLyricsRecyclerView2 == null || !longLyricsRecyclerView2.c) && (longLyricsRecyclerView = lyricsViewController.LIZJ) != null && longLyricsRecyclerView.getScrollState() == 0 && (numLIZ = lyricsViewController.LIZ()) != null) {
                        lyricsViewController.LJ(numLIZ.intValue(), false);
                    }
                }
            }

            @Override // X.InterfaceC2255908lu
            public final void y70(Integer num, Integer num2) {
                IndicatorAndLyricsViewModel indicatorAndLyricsViewModel = (IndicatorAndLyricsViewModel) this.a.LIZJ;
                if (indicatorAndLyricsViewModel != null) {
                    indicatorAndLyricsViewModel.y70(num, num2);
                }
            }
        };
        ASListenerS32S0100000_46 aSListenerS32S0100000_46 = new ASListenerS32S0100000_46(this, 9);
        InterfaceC2198901Auz interfaceC2198901Auz = new InterfaceC2198901Auz() { // from class: X.1Aug
            @Override // X.InterfaceC2198901Auz
            public final void Vr0() {
                IndicatorAndLyricsViewModel indicatorAndLyricsViewModel = (IndicatorAndLyricsViewModel) this.a.LIZJ;
                if (indicatorAndLyricsViewModel != null) {
                    indicatorAndLyricsViewModel.Vr0();
                }
            }

            @Override // X.InterfaceC2198901Auz
            public final void BB0(UpdateIndicatorViewType updateIndicatorViewType) {
                Intrinsics.checkNotNullParameter(updateIndicatorViewType, "updateIndicatorViewType");
                IndicatorAndLyricsViewModel indicatorAndLyricsViewModel = (IndicatorAndLyricsViewModel) this.a.LIZJ;
                if (indicatorAndLyricsViewModel != null) {
                    indicatorAndLyricsViewModel.BB0(updateIndicatorViewType);
                }
            }
        };
        Intrinsics.checkNotNullParameter(longLyricsTheme, "longLyricsTheme");
        C2198801Aup c2198801Aup = new C2198801Aup();
        LongLyricsRecyclerView longLyricsRecyclerView = (LongLyricsRecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parentView, R.id.tlt);
        if (longLyricsRecyclerView != null) {
            C2198661Aub listener = c2198801Aup.LIZJ;
            Intrinsics.checkNotNullParameter(listener, "listener");
            C2255808lt c2255808lt = longLyricsRecyclerView.a;
            c2255808lt.getClass();
            if (!c2255808lt.a.contains(listener)) {
                c2255808lt.a.add(listener);
            }
        }
        c2198801Aup.LIZIZ = longLyricsTheme;
        FadingEdgeFrameLayout fadingEdgeFrameLayout = (FadingEdgeFrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parentView, R.id.tlj);
        c2198801Aup.LIZ = fadingEdgeFrameLayout;
        if (fadingEdgeFrameLayout != null) {
            layoutParams = fadingEdgeFrameLayout.getLayoutParams();
        } else {
            layoutParams = null;
        }
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        } else {
            marginLayoutParams = null;
        }
        int iLIZLLL = longLyricsTheme.a + C1900440zRf.LIZLLL(R.dimen.__res_0x7f0708fd) + C1900440zRf.LIZLLL(R.dimen.__res_0x7f0708f8);
        int i = longLyricsTheme.c;
        if (marginLayoutParams != null) {
            marginLayoutParams.topMargin = iLIZLLL;
            marginLayoutParams.bottomMargin = i;
            FadingEdgeFrameLayout fadingEdgeFrameLayout2 = c2198801Aup.LIZ;
            if (fadingEdgeFrameLayout2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(fadingEdgeFrameLayout2, marginLayoutParams);
            }
        }
        FadingEdgeFrameLayout fadingEdgeFrameLayout3 = c2198801Aup.LIZ;
        if (fadingEdgeFrameLayout3 != null) {
            fadingEdgeFrameLayout3.setEdgeWidth(longLyricsTheme.B);
        }
        IndicatorViewController indicatorViewController = new IndicatorViewController(longLyricsTheme);
        IndicatorView indicatorView = (IndicatorView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parentView, R.id.tlm);
        indicatorViewController.LIZIZ = indicatorView;
        if (indicatorView != null) {
            layoutParams2 = indicatorView.getLayoutParams();
            if (layoutParams2 != null) {
                layoutParams2.height = indicatorViewController.LIZ.w;
            }
        } else {
            layoutParams2 = null;
        }
        IndicatorView indicatorView2 = indicatorViewController.LIZIZ;
        if (indicatorView2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(indicatorView2, layoutParams2);
        }
        indicatorViewController.LIZJ = interfaceC2198901Auz;
        IndicatorView indicatorView3 = indicatorViewController.LIZIZ;
        if (indicatorView3 != null) {
            indicatorView3.setListener(interfaceC2198901Auz);
        }
        c2198751Auk.LIZIZ = indicatorViewController;
        final LyricsViewController lyricsViewController = new LyricsViewController(indicatorViewController, longLyricsTheme);
        LongLyricsRecyclerView longLyricsRecyclerView2 = (LongLyricsRecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parentView, R.id.tlt);
        lyricsViewController.LIZJ = longLyricsRecyclerView2;
        if (longLyricsRecyclerView2 != null) {
            longLyricsRecyclerView2.setAdapter(lyricsViewController.LIZIZ());
        }
        C2198581AuT c2198581AuTLIZIZ = lyricsViewController.LIZIZ();
        InterfaceC675090QTg interfaceC675090QTg = new InterfaceC675090QTg() { // from class: X.1Aui
            @Override // X.InterfaceC675090QTg
            public final void ko0(LyricView lyricView) {
                Intrinsics.checkNotNullParameter(lyricView, "lyricView");
                lyricsViewController.LJ = lyricView;
                r2.ko0(lyricView);
            }

            @Override // X.InterfaceC675080QTf
            public final void em(Boolean bool, Integer num) {
                r2.em(bool, num);
            }
        };
        c2198581AuTLIZIZ.getClass();
        c2198581AuTLIZIZ.c = interfaceC675090QTg;
        LongLyricsRecyclerView longLyricsRecyclerView3 = lyricsViewController.LIZJ;
        if (longLyricsRecyclerView3 != null) {
            longLyricsRecyclerView3.setLayoutManager(new LinearLayoutManager(parentView.getContext(), 1, false));
        }
        LongLyricsRecyclerView longLyricsRecyclerView4 = lyricsViewController.LIZJ;
        if (longLyricsRecyclerView4 != null) {
            try {
                Field declaredField = RecyclerView.class.getDeclaredField("mMaxFlingVelocity");
                declaredField.setAccessible(true);
                declaredField.set(longLyricsRecyclerView4, Integer.valueOf(ReportExperiment.REPORT_RANDOM_MAX));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min7.vie3.rec155.RecyclerViewExtKt", "setMaxFlingVelocity", "java/lang/Exception", ProfileManager.VERSION);
                EnsureManager.ensureNotReachHere(e, "RecyclerView -> setMaxFlingVelocity velocity: 4000 error");
            }
        }
        LongLyricsRecyclerView longLyricsRecyclerView5 = lyricsViewController.LIZJ;
        if (longLyricsRecyclerView5 != null) {
            InterfaceC2255908lu interfaceC2255908lu = new InterfaceC2255908lu() { // from class: X.08lv
                @Override // X.InterfaceC2255908lu
                public void onReceiveFirstMoveEvent() {
                    r8.onReceiveFirstMoveEvent();
                }

                @Override // X.InterfaceC2255908lu
                public void onReceiveUpEvent() {
                    r8.onReceiveUpEvent();
                }

                @Override // X.InterfaceC2255908lu
                public final void y70(Integer num, Integer num2) {
                    lyricsViewController.LJFF = num2;
                    r8.y70(num, num2);
                }
            };
            C2255808lt c2255808lt2 = longLyricsRecyclerView5.a;
            c2255808lt2.getClass();
            if (!c2255808lt2.a.contains(interfaceC2255908lu)) {
                c2255808lt2.a.add(interfaceC2255908lu);
            }
        }
        LongLyricsRecyclerView longLyricsRecyclerView6 = lyricsViewController.LIZJ;
        if (longLyricsRecyclerView6 != null) {
            longLyricsRecyclerView6.addOnScrollListener(aSListenerS32S0100000_46);
        }
        LongLyricsRecyclerView longLyricsRecyclerView7 = lyricsViewController.LIZJ;
        if (longLyricsRecyclerView7 != null) {
            longLyricsRecyclerView7.setItemAnimator(null);
        }
        c2198751Auk.LIZ = lyricsViewController;
        this.LJ = c2198751Auk;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IndicatorAndLyricsDelegate(MDBaseFragment hostFragment, InterfaceC1363350lTO interfaceC1363350lTO) {
        super(IndicatorAndLyricsViewModel.class, hostFragment);
        Intrinsics.checkNotNullParameter(hostFragment, "hostFragment");
        this.LIZLLL = interfaceC1363350lTO;
    }
}
