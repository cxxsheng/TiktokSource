package com.ss.android.ugc.aweme.seekbar;

import X.AbstractC21647719h2;
import X.C1025120cfr;
import X.C1365930lXY;
import X.C1366200lXz;
import X.C1397910mN8;
import X.C1671500tUP;
import X.C1671510tUQ;
import X.C1671620tUb;
import X.C1679780thl;
import X.C1693360u3f;
import X.C511230JuY;
import X.C565630M0g;
import X.InterfaceC1659530tB6;
import X.InterfaceC1671530tUS;
import X.InterfaceC1671600tUZ;
import X.RunnableC1671560tUV;
import X.ViewOnTouchListenerC1671520tUR;
import Y.ASListenerS22S0100000_33;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.hybrid.list.util.ECDensityUtil;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.dmt.ui.utils.ScreenUtils;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.common.references.CloseableReference;
import com.facebook.datasource.DataSource;
import com.facebook.imagepipeline.image.CloseableImage;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.cleanmode.CleanModeCommand;
import com.ss.android.ugc.aweme.feed.cleanmode.CleanModeService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayerContext;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.seekbar.SeekBarThumbPreviewPresenter;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.TreeMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.ALambdaS917S0100000_33;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import t.TimonTransmit;

/* loaded from: classes28.dex */
public final class SeekBarThumbPreviewPresenter {
    public static final int LJJIIJ;
    public static final int LJJIIJZLJL;
    public static final int LJJIIZ;
    public static final int LJJIIZI;
    public final FrameLayout LIZ;
    public final RecyclerView LIZIZ;
    public final C1671620tUb LIZJ;
    public final C1365930lXY LIZLLL;
    public int LJ;
    public InterfaceC1659530tB6 LJFF;
    public C1366200lXz LJI;
    public InterfaceC1671600tUZ LJII;
    public final TreeMap<Integer, String> LJIIIIZZ;
    public final C1679780thl LJIIIZ;
    public boolean LJIIJ;
    public Aweme LJIIJJI;
    public int LJIIL;
    public long LJIILIIL;
    public long LJIILJJIL;
    public float LJIILL;
    public RunnableC1671560tUV LJIILLIIL;
    public final View LJIIZILJ;
    public final View LJIJ;
    public final View LJIJI;
    public final View LJIJJ;
    public int LJIJJLI;
    public int LJIL;
    public int LJJ;
    public final LinearLayoutManager LJJI;
    public final C1671510tUQ LJJIFFI;
    public final Lazy LJJII;
    public final Lazy LJJIII;

    public final int LIZLLL() {
        return (this.LJIIIIZZ.size() * LJJIIJZLJL) + ((this.LJJ - this.LJIIIIZZ.size()) * LJJIIZ);
    }

    static {
        ECDensityUtil eCDensityUtil = ECDensityUtil.INSTANCE;
        LJJIIJ = eCDensityUtil.getDp(10);
        LJJIIJZLJL = eCDensityUtil.getDp(107);
        LJJIIZ = eCDensityUtil.getDp(60);
        LJJIIZI = eCDensityUtil.getDp(60);
    }

    public final void LJI() {
        int iIntValue;
        String eventType;
        FeedPlayerContext feedPlayerContext;
        FeedParam feedParamP;
        Integer num;
        float fLIZLLL = this.LJIJJLI / LIZLLL();
        Aweme aweme = this.LJIIJJI;
        if (aweme != null && (num = aweme.duration) != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        float f = fLIZLLL * iIntValue;
        Aweme aweme2 = this.LJIIJJI;
        InterfaceC1659530tB6 interfaceC1659530tB6 = this.LJFF;
        String strLJIIIZ = null;
        if (interfaceC1659530tB6 != null && (feedParamP = interfaceC1659530tB6.getFeedParamP()) != null) {
            eventType = feedParamP.getEventType();
        } else {
            eventType = null;
        }
        long j = (long) f;
        InterfaceC1659530tB6 interfaceC1659530tB62 = this.LJFF;
        if (interfaceC1659530tB62 != null && (feedPlayerContext = interfaceC1659530tB62.feedPlayerContext()) != null) {
            strLJIIIZ = feedPlayerContext.LJIIIZ();
        }
        C1693360u3f.LJIIJ(eventType, aweme2, strLJIIIZ, j);
    }

    public final int LIZJ(int i) {
        Set<Integer> setKeySet = this.LJIIIIZZ.keySet();
        Intrinsics.checkNotNullExpressionValue(setKeySet, "<get-keys>(...)");
        Iterator<T> it = setKeySet.iterator();
        int i2 = 0;
        while (it.hasNext()) {
            if (((Integer) it.next()).intValue() < i) {
                i2++;
            }
        }
        return (LJJIIJZLJL * i2) + (((i - 1) - i2) * LJJIIZ);
    }

    /* JADX WARN: Type inference failed for: r3v2, types: [X.0tUV, java.lang.Runnable] */
    public final void LJFF(float f) {
        FeedPlayerContext feedPlayerContext;
        if (this.LJIILLIIL != null) {
            this.LJIILL = f;
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j = jCurrentTimeMillis - this.LJIILJJIL;
        if (j > 500) {
            InterfaceC1659530tB6 interfaceC1659530tB6 = this.LJFF;
            if (interfaceC1659530tB6 != null && (feedPlayerContext = interfaceC1659530tB6.feedPlayerContext()) != null) {
                feedPlayerContext.LJJIIZ(f);
            }
            this.LJIILJJIL = jCurrentTimeMillis;
            return;
        }
        this.LJIILL = f;
        ?? r3 = new Runnable() { // from class: X.0tUV
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                FeedPlayerContext feedPlayerContext2;
                InterfaceC1659530tB6 interfaceC1659530tB62 = this.a.LJFF;
                if (interfaceC1659530tB62 != null && (feedPlayerContext2 = interfaceC1659530tB62.feedPlayerContext()) != null) {
                    feedPlayerContext2.LJJIIZ(this.a.LJIILL);
                }
                SeekBarThumbPreviewPresenter seekBarThumbPreviewPresenter = this.a;
                seekBarThumbPreviewPresenter.LJIILLIIL = null;
                seekBarThumbPreviewPresenter.LJIILL = -1.0f;
                seekBarThumbPreviewPresenter.LJIILJJIL = System.currentTimeMillis();
            }
        };
        this.LJIILLIIL = r3;
        TimonTransmit.android_view_View_postDelayed(this.LIZJ.LIZ, r3, LivePhotoEditExperiments.DEFAULT - j);
    }

    public final void LJIIIIZZ(float f) {
        MutableLiveData<Float> mutableLiveData;
        float f2 = f * 100;
        this.LIZJ.LIZ.setProgress(f2);
        this.LIZJ.LIZ.setCachedProgress(Float.valueOf(f2));
        LJFF(f2);
        C1679780thl c1679780thl = this.LJIIIZ;
        if (c1679780thl != null && (mutableLiveData = c1679780thl.n) != null) {
            mutableLiveData.setValue(Float.valueOf(f2));
        }
    }

    public final void LJ(boolean z) {
        IFeedViewHolder currentViewHolderP;
        VideoItemParams videoItemParams;
        C1025120cfr c1025120cfr;
        InterfaceC1659530tB6 interfaceC1659530tB6 = this.LJFF;
        if (interfaceC1659530tB6 != null && (currentViewHolderP = interfaceC1659530tB6.getCurrentViewHolderP()) != null && (videoItemParams = currentViewHolderP.getVideoItemParams()) != null && (c1025120cfr = videoItemParams.feedItemFragment) != null && c1025120cfr.isAdded()) {
            FeedItemFragmentVM feedItemFragmentVM = (FeedItemFragmentVM) new ViewModelProvider(c1025120cfr, c1025120cfr.getFactory()).get(FeedItemFragmentVM.class);
            if (z) {
                feedItemFragmentVM.getDoAdaptation().observe(c1025120cfr, (Observer) this.LJJII.getValue());
            } else {
                feedItemFragmentVM.getDoAdaptation().removeObserver((Observer) this.LJJII.getValue());
            }
        }
    }

    public final void LIZ(String str) {
        Fragment fragmentP;
        String eventType;
        int iIntValue;
        String eventType2;
        String aid;
        String authorUid;
        FeedParam feedParamP;
        Integer num;
        FeedParam feedParamP2;
        FeedPlayerContext feedPlayerContext;
        InterfaceC1671600tUZ interfaceC1671600tUZ = this.LJII;
        if (interfaceC1671600tUZ != null) {
            interfaceC1671600tUZ.LIZ();
        }
        this.LIZJ.LIZIZ.setVisibility(8);
        ViewGroup viewGroup = this.LIZJ.LIZLLL;
        if (viewGroup != null) {
            viewGroup.setVisibility(8);
        }
        this.LIZ.setVisibility(8);
        View view = this.LJIIZILJ;
        if (view != null) {
            view.setVisibility(8);
        }
        View view2 = this.LJIJ;
        if (view2 != null) {
            view2.setVisibility(8);
        }
        View view3 = this.LJIJI;
        if (view3 != null) {
            view3.setVisibility(8);
        }
        FrameLayout frameLayout = this.LIZ;
        frameLayout.setTranslationY(frameLayout.getTranslationY() - LJJIIZI);
        this.LIZIZ.scrollBy(-this.LJIJJLI, 0);
        InterfaceC1659530tB6 interfaceC1659530tB6 = this.LJFF;
        if (interfaceC1659530tB6 != null && (feedPlayerContext = interfaceC1659530tB6.feedPlayerContext()) != null) {
            feedPlayerContext.LJJIZ();
        }
        CleanModeService cleanModeService = CleanModeService.INSTANCE;
        InterfaceC1659530tB6 interfaceC1659530tB62 = this.LJFF;
        if (interfaceC1659530tB62 != null) {
            fragmentP = interfaceC1659530tB62.getFragmentP();
        } else {
            fragmentP = null;
        }
        InterfaceC1659530tB6 interfaceC1659530tB63 = this.LJFF;
        if (interfaceC1659530tB63 != null && (feedParamP2 = interfaceC1659530tB63.getFeedParamP()) != null) {
            eventType = feedParamP2.getEventType();
        } else {
            eventType = null;
        }
        CleanModeCommand cleanModeCommand = new CleanModeCommand(false, "seek_bar_preview");
        cleanModeCommand.LIZJ();
        cleanModeCommand.LIZIZ();
        cleanModeService.toggleCleanMode(fragmentP, eventType, cleanModeCommand);
        float progress = this.LIZJ.LIZ.getProgress() / 10000;
        Aweme aweme = this.LJIIJJI;
        if (aweme != null && (num = aweme.duration) != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        int i = (int) (progress * iIntValue);
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        InterfaceC1659530tB6 interfaceC1659530tB64 = this.LJFF;
        if (interfaceC1659530tB64 != null && (feedParamP = interfaceC1659530tB64.getFeedParamP()) != null) {
            eventType2 = feedParamP.getEventType();
        } else {
            eventType2 = null;
        }
        eventMapBuilderNewBuilder.appendParam("enter_from", eventType2);
        Aweme aweme2 = this.LJIIJJI;
        if (aweme2 != null) {
            aid = aweme2.getAid();
        } else {
            aid = null;
        }
        eventMapBuilderNewBuilder.appendParam("group_id", aid);
        Aweme aweme3 = this.LJIIJJI;
        if (aweme3 != null) {
            authorUid = aweme3.getAuthorUid();
        } else {
            authorUid = null;
        }
        eventMapBuilderNewBuilder.appendParam("author_id", authorUid);
        eventMapBuilderNewBuilder.appendParam("exit_method", str);
        eventMapBuilderNewBuilder.appendParam("start_moment", this.LJIIL);
        eventMapBuilderNewBuilder.appendParam("end_moment", i);
        eventMapBuilderNewBuilder.appendParam("slide_moment", i - this.LJIIL);
        eventMapBuilderNewBuilder.appendParam("duration", System.currentTimeMillis() - this.LJIILIIL);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("exit_frame_select_mode", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.seekbar.SeekBarThumbPreviewPresenter", "com.ss.android.ugc.aweme.seekbar.SeekBarThumbPreviewPresenter", "mobExitPreviewMode", "(Ljava/lang/String;)V", "0");
        this.LJIIJJI = null;
        this.LJIIL = 0;
        this.LJIILIIL = 0L;
    }

    public final void LJII(float f, boolean z) {
        MutableLiveData<Float> mutableLiveData;
        float f2 = f / 100.0f;
        LJFF(f2);
        C1679780thl c1679780thl = this.LJIIIZ;
        if (c1679780thl != null && (mutableLiveData = c1679780thl.n) != null) {
            mutableLiveData.setValue(Float.valueOf(f2));
        }
        float f3 = f / 10000;
        if (z) {
            this.LIZIZ.scrollBy(((int) (LIZLLL() * f3)) - this.LJIJJLI, 0);
            return;
        }
        int iRoundToInt = MathKt__MathJVMKt.roundToInt(f3 * this.LJJ);
        if (iRoundToInt == this.LJJ || iRoundToInt == 0) {
            iRoundToInt++;
        }
        this.LJJI.scrollToPositionWithOffset(iRoundToInt, this.LJ / 2);
        this.LJIJJLI = LIZJ(iRoundToInt);
    }

    public final void LIZIZ(final String str, boolean z) {
        FragmentActivity fragmentActivity;
        FeedPlayerContext feedPlayerContext;
        if (this.LIZJ.LIZ.getThumbPreviewMode() && !this.LJIIJ) {
            int i = 0;
            LJ(false);
            InterfaceC1659530tB6 interfaceC1659530tB6 = this.LJFF;
            if (interfaceC1659530tB6 != null && (feedPlayerContext = interfaceC1659530tB6.feedPlayerContext()) != null) {
                feedPlayerContext.removeObserverForever((C1397910mN8) this.LJJIII.getValue());
            }
            InterfaceC1659530tB6 interfaceC1659530tB62 = this.LJFF;
            Activity activityP = null;
            if (interfaceC1659530tB62 != null) {
                activityP = interfaceC1659530tB62.getActivityP();
            }
            if ((activityP instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) activityP) != null) {
                AbstractC21647719h2.w.getClass();
                C565630M0g.LIZ(fragmentActivity).Ol1("seek_bar_preview", false);
            }
            View[] viewArr = {this.LJIJJ, this.LIZJ.LIZJ};
            int i2 = 0;
            do {
                View view = viewArr[i2];
                if (view != null) {
                    view.setTranslationY(view.getTranslationY() + LJJIIZI);
                    view.setAlpha(1.0f);
                }
                i2++;
            } while (i2 < 2);
            if (z) {
                this.LJIIJ = true;
                ArrayList arrayList = new ArrayList();
                C1671620tUb c1671620tUb = this.LIZJ;
                List<View> listFilterNotNull = ArraysKt___ArraysKt.filterNotNull(new View[]{c1671620tUb.LIZ, c1671620tUb.LIZIZ, c1671620tUb.LIZLLL, this.LIZ, this.LJIIZILJ});
                ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listFilterNotNull, 10));
                for (View view2 : listFilterNotNull) {
                    arrayList2.add(ObjectAnimator.ofFloat(view2, "translationY", view2.getTranslationY(), view2.getTranslationY() + LJJIIZI));
                }
                arrayList.addAll(arrayList2);
                AnimatorSet animatorSet = new AnimatorSet();
                animatorSet.playTogether(arrayList);
                animatorSet.setDuration(200L);
                animatorSet.start();
                TimonTransmit.android_animation_Animator_addListener(animatorSet, new AnimatorListenerAdapter() { // from class: X.0tUW
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        SeekBarThumbPreviewPresenter seekBarThumbPreviewPresenter = this.a;
                        seekBarThumbPreviewPresenter.LJIIJ = false;
                        seekBarThumbPreviewPresenter.LIZ(str);
                    }
                });
                return;
            }
            C1671620tUb c1671620tUb2 = this.LIZJ;
            View[] viewArr2 = {c1671620tUb2.LIZ, c1671620tUb2.LIZIZ, c1671620tUb2.LIZLLL, this.LIZ};
            do {
                View view3 = viewArr2[i];
                if (view3 != null) {
                    view3.setTranslationY(view3.getTranslationY() + LJJIIZI);
                }
                i++;
            } while (i < 4);
            LIZ(str);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [X.0tUQ, androidx.recyclerview.widget.RecyclerView$Adapter] */
    public SeekBarThumbPreviewPresenter(FrameLayout thumbListContainer, RecyclerView thumbListView, C1671620tUb p, C1365930lXY c1365930lXY) {
        FragmentActivity fragmentActivity;
        MutableLiveData<Boolean> mutableLiveData;
        View view;
        Intrinsics.checkNotNullParameter(thumbListContainer, "thumbListContainer");
        Intrinsics.checkNotNullParameter(thumbListView, "thumbListView");
        Intrinsics.checkNotNullParameter(p, "p");
        this.LIZ = thumbListContainer;
        this.LIZIZ = thumbListView;
        this.LIZJ = p;
        this.LIZLLL = c1365930lXY;
        this.LJ = ScreenUtils.getScreenWidth(thumbListContainer.getContext()) - (LJJIIJ * 2);
        this.LJIIIIZZ = new TreeMap<>();
        this.LJIILL = -1.0f;
        ?? r5 = new RecyclerView.Adapter<C1671500tUP>() { // from class: X.0tUQ
            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            public final int getItemCount() {
                return this.a.LJJ + 2;
            }

            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            public final int getItemViewType(int i) {
                if (i != 0 && i != getItemCount() - 1) {
                    if (this.a.LJIIIIZZ.keySet().contains(Integer.valueOf(i))) {
                        return 1;
                    }
                    return 2;
                }
                return 0;
            }

            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            public final void onViewRecycled(RecyclerView.ViewHolder viewHolder) {
                C1671500tUP holder = (C1671500tUP) viewHolder;
                Intrinsics.checkNotNullParameter(holder, "holder");
                AbstractC1630430sQA<Bitmap> abstractC1630430sQA = holder.f;
                if (abstractC1630430sQA != null) {
                    abstractC1630430sQA.dispose();
                }
                holder.f = null;
                DataSource<CloseableReference<CloseableImage>> dataSource = holder.d;
                if (dataSource != null) {
                    dataSource.close();
                }
                holder.d = null;
                CloseableReference.closeSafely(holder.e);
                holder.e = null;
                holder.a.setImageBitmap(null);
            }

            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
                Intrinsics.checkNotNullParameter(parent, "parent");
                SeekBarThumbPreviewPresenter seekBarThumbPreviewPresenter = this.a;
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(seekBarThumbPreviewPresenter.LIZ.getContext()), R.layout.__res_0x7f0d09bf, parent, false);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
                return new C1671500tUP(seekBarThumbPreviewPresenter, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, i);
            }

            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, final int i) {
                InterfaceC1659530tB6 interfaceC1659530tB6;
                FeedPlayerContext feedPlayerContext;
                C20081113aw c20081113awLJIIL;
                C1671500tUP holder = (C1671500tUP) viewHolder;
                Intrinsics.checkNotNullParameter(holder, "holder");
                if (i != 0 && i != getItemCount() - 1) {
                    if (this.a.LJIIIIZZ.keySet().contains(Integer.valueOf(i))) {
                        DuxTextView duxTextView = holder.c;
                        String str = this.a.LJIIIIZZ.get(Integer.valueOf(i));
                        if (str == null) {
                            str = "";
                        }
                        duxTextView.setText(str);
                    }
                    DuxImageView duxImageView = holder.a;
                    final SeekBarThumbPreviewPresenter seekBarThumbPreviewPresenter = this.a;
                    GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(duxImageView, new ViewOnTouchListenerC1671520tUR(seekBarThumbPreviewPresenter, new InterfaceC1671530tUS() { // from class: X.0tUT
                        @Override // X.InterfaceC1671530tUS
                        public final void LIZIZ() {
                            seekBarThumbPreviewPresenter.LIZIZ("slide", true);
                        }

                        @Override // X.InterfaceC1671530tUS
                        public final void LIZ() {
                            int i2;
                            SeekBarThumbPreviewPresenter seekBarThumbPreviewPresenter2 = seekBarThumbPreviewPresenter;
                            int i3 = i;
                            if (i3 != 0) {
                                if (i3 != seekBarThumbPreviewPresenter2.LJJ + 1) {
                                    if (seekBarThumbPreviewPresenter2.LJIIIIZZ.keySet().contains(Integer.valueOf(i3))) {
                                        i2 = SeekBarThumbPreviewPresenter.LJJIIJZLJL;
                                    } else {
                                        i2 = SeekBarThumbPreviewPresenter.LJJIIZ;
                                    }
                                    int iLIZJ = seekBarThumbPreviewPresenter2.LIZJ(i3) + (i2 / 2);
                                    seekBarThumbPreviewPresenter2.LIZIZ.smoothScrollBy(iLIZJ - seekBarThumbPreviewPresenter2.LJIJJLI, 0);
                                    seekBarThumbPreviewPresenter2.LJIIIIZZ(iLIZJ / seekBarThumbPreviewPresenter2.LIZLLL());
                                    seekBarThumbPreviewPresenter2.LJI();
                                    return;
                                }
                                return;
                            }
                            seekBarThumbPreviewPresenter2.getClass();
                        }
                    }));
                    if (holder.h.LIZJ.LIZ.getThumbPreviewMode() && (interfaceC1659530tB6 = holder.h.LJFF) != null && (feedPlayerContext = interfaceC1659530tB6.feedPlayerContext()) != null && (c20081113awLJIIL = feedPlayerContext.LJIIL()) != null) {
                        holder.g = 0;
                        holder.h2(i, c20081113awLJIIL);
                        return;
                    }
                    return;
                }
                holder.a.getLayoutParams().width = this.a.LJ / 2;
            }
        };
        this.LJJIFFI = r5;
        this.LJJII = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 989));
        this.LJJIII = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 667));
        ViewOnTouchListenerC1671520tUR viewOnTouchListenerC1671520tUR = new ViewOnTouchListenerC1671520tUR(this, new InterfaceC1671530tUS() { // from class: X.0tUX
            @Override // X.InterfaceC1671530tUS
            public final void LIZ() {
                this.LIZ.LIZIZ("click_button", false);
            }

            @Override // X.InterfaceC1671530tUS
            public final void LIZIZ() {
                this.LIZ.LIZIZ("slide", true);
            }
        });
        ViewOnTouchListenerC1671520tUR viewOnTouchListenerC1671520tUR2 = new ViewOnTouchListenerC1671520tUR(this, new InterfaceC1671530tUS() { // from class: X.0tUY
            @Override // X.InterfaceC1671530tUS
            public final void LIZ() {
                this.LIZ.LIZIZ("feed_auto", false);
            }

            @Override // X.InterfaceC1671530tUS
            public final void LIZIZ() {
                this.LIZ.LIZIZ("slide", true);
            }
        });
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(thumbListView.getContext(), 0, false);
        this.LJJI = linearLayoutManager;
        thumbListView.setLayoutManager(linearLayoutManager);
        thumbListView.setAdapter(r5);
        thumbListView.addOnScrollListener(new ASListenerS22S0100000_33(this, 8));
        Object parent = p.LIZ.getParent();
        if ((parent instanceof ViewGroup) && (view = (View) parent) != null) {
            this.LJIIZILJ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.th3);
            this.LJIJ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.qju);
            this.LJIJI = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.b9l);
            this.LJIJJ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.eru);
        }
        View view2 = this.LJIIZILJ;
        if (view2 != null) {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(view2, viewOnTouchListenerC1671520tUR);
        }
        View view3 = this.LJIJI;
        if (view3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view3, new View.OnClickListener() { // from class: X.04hj
                @Override // android.view.View.OnClickListener
                public final void onClick(View view4) {
                    ViewEventTracker.onViewClick(view4);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view4);
                    } else {
                        OperateMonitor.onClick(view4, ViewOnClickListenerC1210804hj.class.getName());
                        LIZ(this, view4);
                    }
                }

                public static void LIZ(ViewOnClickListenerC1210804hj viewOnClickListenerC1210804hj, View view4) {
                    String simpleName;
                    viewOnClickListenerC1210804hj.getClass();
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(viewOnClickListenerC1210804hj.toString());
                            sb.append(',');
                            if (view4 == null) {
                                simpleName = null;
                            } else {
                                simpleName = view4.getClass().getSimpleName();
                            }
                            sb.append(simpleName);
                            sb.append(',');
                            sb.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.see.SeekBarThumbPreviewPresenter$3", "com_ss_android_ugc_aweme_seekbar_SeekBarThumbPreviewPresenter$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        }
        View view4 = this.LJIJ;
        if (view4 != null) {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(view4, viewOnTouchListenerC1671520tUR2);
        }
        Context context = p.LIZ.getContext();
        if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null) {
            C1679780thl c1679780thl = (C1679780thl) ViewModelProviders.of(fragmentActivity).get(C1679780thl.class);
            this.LJIIIZ = c1679780thl;
            if (c1679780thl != null && (mutableLiveData = c1679780thl.r) != null) {
                mutableLiveData.observe(fragmentActivity, new C511230JuY(new ALambdaS917S0100000_33(this, 605)));
            }
        }
    }
}
