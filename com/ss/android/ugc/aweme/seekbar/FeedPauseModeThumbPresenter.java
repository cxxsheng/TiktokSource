package com.ss.android.ugc.aweme.seekbar;

import X.AnonymousClass1454;
import X.C1025120cfr;
import X.C138E;
import X.C1657890t8S;
import X.C1671460tUL;
import X.C1671470tUM;
import X.C1679780thl;
import X.C1693360u3f;
import X.C20081113aw;
import X.InterfaceC1659530tB6;
import X.InterfaceC1681720tkt;
import X.RunnableC1671430tUI;
import Y.ASListenerS22S0100000_33;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.graphics.Bitmap;
import android.util.TypedValue;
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
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.common.references.CloseableReference;
import com.facebook.datasource.DataSource;
import com.facebook.imagepipeline.image.CloseableImage;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.pause_mode.framework.service.AbsFeedPauseModePresenter;
import com.ss.android.ugc.aweme.feed.pause_mode.framework.service.IFeedPauseModeBizModule;
import com.ss.android.ugc.aweme.feed.pause_mode.framework.util.FeedPauseModeMobHelper;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayerContext;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.feed.ui.seekbar.CustomizedUISeekBar;
import com.ss.android.ugc.aweme.feed.ui.seekbar.ui.RoundImageView;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.seekbar.FeedPauseModeThumbPresenter;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import t.TimonTransmit;

/* loaded from: classes28.dex */
public final class FeedPauseModeThumbPresenter extends AbsFeedPauseModePresenter {
    public static final int LJJIFFI;
    public static final int LJJII;
    public boolean LIZLLL;
    public C1679780thl LJ;
    public CustomizedUISeekBar LJFF;
    public FrameLayout LJI;
    public RecyclerView LJII;
    public RoundImageView LJIIIIZZ;
    public Bitmap LJIIIZ;
    public int LJIIJJI;
    public int LJIIL;
    public int LJIILIIL;
    public int LJIILJJIL;
    public int LJIILL;
    public LinearLayoutManager LJIILLIIL;
    public long LJIJ;
    public RunnableC1671430tUI LJIJJ;
    public final Lazy LJIIJ = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 985));
    public final C1671460tUL LJIIZILJ = new RecyclerView.Adapter<C1671470tUM>() { // from class: X.0tUL
        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public final int getItemCount() {
            return this.a.LJIILL + 2;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public final int getItemViewType(int i) {
            if (i != 0 && i != getItemCount() - 1) {
                return 1;
            }
            return 0;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public final void onViewRecycled(RecyclerView.ViewHolder viewHolder) {
            C1671470tUM holder = (C1671470tUM) viewHolder;
            Intrinsics.checkNotNullParameter(holder, "holder");
            AbstractC1630430sQA<Bitmap> abstractC1630430sQA = holder.d;
            if (abstractC1630430sQA != null) {
                abstractC1630430sQA.dispose();
            }
            holder.d = null;
            DataSource<CloseableReference<CloseableImage>> dataSource = holder.b;
            if (dataSource != null) {
                dataSource.close();
            }
            holder.b = null;
            CloseableReference.closeSafely(holder.c);
            holder.c = null;
            holder.a.setImageBitmap(null);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
            Intrinsics.checkNotNullParameter(parent, "parent");
            FeedPauseModeThumbPresenter feedPauseModeThumbPresenter = this.a;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d0978, parent, false);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
            return new C1671470tUM(feedPauseModeThumbPresenter, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, i);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, final int i) {
            FeedPlayerContext feedPlayerContext;
            C20081113aw c20081113awLJIIL;
            C1671470tUM holder = (C1671470tUM) viewHolder;
            Intrinsics.checkNotNullParameter(holder, "holder");
            if (i != 0 && i != getItemCount() - 1) {
                float fApplyDimension = TypedValue.applyDimension(1, 4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
                if (i == 1) {
                    holder.a.updateRadius(null, Float.valueOf(fApplyDimension), null, Float.valueOf(fApplyDimension), null);
                } else if (i == getItemCount() - 2) {
                    holder.a.updateRadius(null, null, Float.valueOf(fApplyDimension), null, Float.valueOf(fApplyDimension));
                } else {
                    holder.a.clearRadius();
                }
                RoundImageView roundImageView = holder.a;
                final FeedPauseModeThumbPresenter feedPauseModeThumbPresenter = this.a;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(roundImageView, new View.OnClickListener() { // from class: X.0tUK
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        ViewEventTracker.onViewClick(view);
                        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                            LIZ(this, view);
                        } else {
                            OperateMonitor.onClick(view, ViewOnClickListenerC1671450tUK.class.getName());
                            LIZ(this, view);
                        }
                    }

                    public static void LIZ(ViewOnClickListenerC1671450tUK viewOnClickListenerC1671450tUK, View view) {
                        String eventType;
                        Aweme aweme;
                        FeedPauseModeThumbPresenter feedPauseModeThumbPresenter2 = feedPauseModeThumbPresenter;
                        int i2 = i;
                        if (i2 != 0) {
                            if (i2 != feedPauseModeThumbPresenter2.LJIILL + 1) {
                                int i3 = FeedPauseModeThumbPresenter.LJJII;
                                int i4 = ((i2 - 1) * i3) + (i3 / 2);
                                int i5 = i4 - feedPauseModeThumbPresenter2.LJIILIIL;
                                RecyclerView recyclerView = feedPauseModeThumbPresenter2.LJII;
                                if (recyclerView != null) {
                                    recyclerView.smoothScrollBy(i5, 0);
                                }
                                feedPauseModeThumbPresenter2.LJIIJ(i4 / (feedPauseModeThumbPresenter2.LJIILL * i3));
                                feedPauseModeThumbPresenter2.LJIIIIZZ();
                            }
                        } else {
                            feedPauseModeThumbPresenter2.getClass();
                        }
                        VideoItemParams videoItemParams = feedPauseModeThumbPresenter.LIZIZ;
                        String simpleName = null;
                        if (videoItemParams != null) {
                            eventType = videoItemParams.getEventType();
                        } else {
                            eventType = null;
                        }
                        VideoItemParams videoItemParams2 = feedPauseModeThumbPresenter.LIZIZ;
                        if (videoItemParams2 != null) {
                            aweme = videoItemParams2.getAweme();
                        } else {
                            aweme = null;
                        }
                        FeedPauseModeMobHelper.LIZIZ(eventType, aweme, IFeedPauseModeBizModule.ModuleName.KEY_FRAMES.getValue(), null);
                        try {
                            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                String strLIZ = v2.LIZ();
                                StringBuilder sb = new StringBuilder();
                                sb.append(System.currentTimeMillis());
                                sb.append(",2,");
                                sb.append(viewOnClickListenerC1671450tUK.toString());
                                sb.append(',');
                                if (view != null) {
                                    simpleName = view.getClass().getSimpleName();
                                }
                                sb.append(simpleName);
                                sb.append(',');
                                sb.append(strLIZ);
                                C0XNL.LIZJ.LIZ(sb.toString());
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.see.FeedPauseModeThumbPresenter$ThumbAdapter$onBindViewHolder$2", "com_ss_android_ugc_aweme_seekbar_FeedPauseModeThumbPresenter$ThumbAdapter$onBindViewHolder$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    }
                });
                InterfaceC1659530tB6 interfaceC1659530tB6LJFF = holder.f.LJFF();
                if (interfaceC1659530tB6LJFF != null && (feedPlayerContext = interfaceC1659530tB6LJFF.feedPlayerContext()) != null && (c20081113awLJIIL = feedPlayerContext.LJIIL()) != null) {
                    holder.e = 0;
                    holder.a.setImageBitmap(null);
                    holder.h2(i, c20081113awLJIIL);
                    return;
                }
                return;
            }
            holder.a.getLayoutParams().width = this.a.LJIIL;
        }
    };
    public float LJIJI = -1.0f;
    public final Lazy LJIJJLI = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 988));
    public final Lazy LJIL = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 984));
    public final Lazy LJJ = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 987));
    public final Lazy LJJI = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 986));

    @Override // com.ss.android.ugc.aweme.feed.pause_mode.framework.service.AbsFeedPauseModePresenter, X.C03XX
    public final void onUnBind() {
    }

    static {
        ECDensityUtil eCDensityUtil = ECDensityUtil.INSTANCE;
        LJJIFFI = eCDensityUtil.getDp(10);
        LJJII = eCDensityUtil.getDp(36);
    }

    public final void LJIIIIZZ() {
        int iIntValue;
        Aweme aweme;
        String eventType;
        FeedPlayerContext feedPlayerContext;
        FeedParam feedParamP;
        Aweme aweme2;
        Integer num;
        float f = this.LJIILIIL / (this.LJIILL * LJJII);
        VideoItemParams videoItemParams = this.LIZIZ;
        if (videoItemParams != null && (aweme2 = videoItemParams.getAweme()) != null && (num = aweme2.duration) != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        float f2 = f * iIntValue;
        VideoItemParams videoItemParams2 = this.LIZIZ;
        String strLJIIIZ = null;
        if (videoItemParams2 != null) {
            aweme = videoItemParams2.getAweme();
        } else {
            aweme = null;
        }
        InterfaceC1659530tB6 interfaceC1659530tB6LJFF = LJFF();
        if (interfaceC1659530tB6LJFF != null && (feedParamP = interfaceC1659530tB6LJFF.getFeedParamP()) != null) {
            eventType = feedParamP.getEventType();
        } else {
            eventType = null;
        }
        long j = (long) f2;
        InterfaceC1659530tB6 interfaceC1659530tB6LJFF2 = LJFF();
        if (interfaceC1659530tB6LJFF2 != null && (feedPlayerContext = interfaceC1659530tB6LJFF2.feedPlayerContext()) != null) {
            strLJIIIZ = feedPlayerContext.LJIIIZ();
        }
        C1693360u3f.LJIIJ(eventType, aweme, strLJIIIZ, j);
    }

    @Override // com.ss.android.ugc.aweme.feed.pause_mode.framework.service.AbsFeedPauseModePresenter, X.C03XX
    public final void onShow() {
        int i;
        String eventType;
        Aweme aweme;
        float progress;
        Object parent;
        View view;
        ViewGroup viewGroup;
        Fragment fragment;
        FragmentActivity activity;
        QArchLiveData<Float> qArchLiveData;
        String aid;
        Aweme aweme2;
        FeedPlayerContext feedPlayerContext;
        C20081113aw c20081113awLJIIL;
        InterfaceC1659530tB6 interfaceC1659530tB6LJFF = LJFF();
        if (interfaceC1659530tB6LJFF != null && (feedPlayerContext = interfaceC1659530tB6LJFF.feedPlayerContext()) != null && (c20081113awLJIIL = feedPlayerContext.LJIIL()) != null) {
            i = c20081113awLJIIL.LIZ;
        } else {
            i = 0;
        }
        AnonymousClass1454 anonymousClass1454 = AnonymousClass1454.LIZIZ;
        FragmentActivity fragmentActivityLJ = LJ();
        VideoItemParams videoItemParams = this.LIZIZ;
        if (videoItemParams != null) {
            eventType = videoItemParams.getEventType();
        } else {
            eventType = null;
        }
        VideoItemParams videoItemParams2 = this.LIZIZ;
        if (videoItemParams2 != null) {
            aweme = videoItemParams2.getAweme();
        } else {
            aweme = null;
        }
        this.LJIILL = i + anonymousClass1454.LJIILIIL(fragmentActivityLJ, eventType, aweme, i);
        notifyDataSetChanged();
        CustomizedUISeekBar customizedUISeekBar = this.LJFF;
        if (customizedUISeekBar != null) {
            progress = customizedUISeekBar.getProgress();
        } else {
            progress = 0.0f;
        }
        LJIIIZ(progress, false, false);
        RoundImageView roundImageView = this.LJIIIIZZ;
        if (roundImageView != null) {
            roundImageView.setVisibility(8);
        }
        ArrayList arrayList = new ArrayList();
        View view2 = this.LIZ;
        if (view2 != null) {
            view2.setTranslationY(view2.getTranslationY() + ECDensityUtil.INSTANCE.getDp(58));
            view2.setVisibility(0);
            view2.setAlpha(0.0f);
            List<View> listFilterNotNull = ArraysKt___ArraysKt.filterNotNull(new View[]{view2});
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listFilterNotNull, 10));
            for (View view3 : listFilterNotNull) {
                arrayList2.add(ObjectAnimator.ofFloat(view3, "translationY", view3.getTranslationY(), view3.getTranslationY() - ECDensityUtil.INSTANCE.getDp(58)));
            }
            arrayList.addAll(arrayList2);
            List listFilterNotNull2 = ArraysKt___ArraysKt.filterNotNull(new View[]{view2});
            ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listFilterNotNull2, 10));
            Iterator it = listFilterNotNull2.iterator();
            while (it.hasNext()) {
                arrayList3.add(ObjectAnimator.ofFloat(it.next(), "alpha", 0.0f, 1.0f));
            }
            arrayList.addAll(arrayList3);
        }
        View view4 = this.LIZ;
        if (view4 != null) {
            parent = view4.getParent();
        } else {
            parent = null;
        }
        if (parent instanceof View) {
            view = (View) parent;
        } else {
            view = null;
        }
        if (view != null) {
            view.setTranslationY(0.0f);
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "translationY", view.getTranslationY(), view.getTranslationY() - ECDensityUtil.INSTANCE.getDp(6));
            Intrinsics.checkNotNullExpressionValue(objectAnimatorOfFloat, "ofFloat(...)");
            arrayList.add(objectAnimatorOfFloat);
        }
        CustomizedUISeekBar customizedUISeekBar2 = this.LJFF;
        if (customizedUISeekBar2 != null) {
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(customizedUISeekBar2, "translationY", customizedUISeekBar2.getTranslationY(), customizedUISeekBar2.getTranslationY() - ECDensityUtil.INSTANCE.getDp(4));
            Intrinsics.checkNotNullExpressionValue(objectAnimatorOfFloat2, "ofFloat(...)");
            arrayList.add(objectAnimatorOfFloat2);
        }
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(arrayList);
        animatorSet.setDuration(200L);
        animatorSet.start();
        C138E.LIZLLL("precisely_seek_start");
        C1679780thl c1679780thl = this.LJ;
        if (c1679780thl != null) {
            VideoItemParams videoItemParams3 = this.LIZIZ;
            if (videoItemParams3 != null && (aweme2 = videoItemParams3.getAweme()) != null) {
                aid = aweme2.getAid();
            } else {
                aid = null;
            }
            c1679780thl.p = aid;
        }
        C1679780thl c1679780thl2 = this.LJ;
        if (c1679780thl2 != null && (qArchLiveData = c1679780thl2.f3634m) != null) {
            qArchLiveData.observeForever((Observer) this.LJIJJLI.getValue(), false);
        }
        LJI(true);
        View view5 = (View) this.LJIIJ.getValue();
        if (view5 != null) {
            VideoItemParams videoItemParams4 = this.LIZIZ;
            if (videoItemParams4 != null && (fragment = videoItemParams4.fragment) != null && (activity = fragment.getActivity()) != null) {
                viewGroup = (ViewGroup) activity.findViewById(R.id.qd__res_0x7f0a6d04);
            } else {
                viewGroup = null;
            }
            if ((viewGroup instanceof ViewGroup) && viewGroup != null) {
                viewGroup.addView(view5);
            }
        }
    }

    /* JADX WARN: Type inference failed for: r3v2, types: [X.0tUI, java.lang.Runnable] */
    public final void LJII(float f) {
        FeedPlayerContext feedPlayerContext;
        if (this.LJIJJ != null) {
            this.LJIJI = f;
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j = jCurrentTimeMillis - this.LJIJ;
        if (j > 500) {
            InterfaceC1659530tB6 interfaceC1659530tB6LJFF = LJFF();
            if (interfaceC1659530tB6LJFF != null && (feedPlayerContext = interfaceC1659530tB6LJFF.feedPlayerContext()) != null) {
                feedPlayerContext.LJJIIZ(f);
            }
            this.LJIJ = jCurrentTimeMillis;
            return;
        }
        this.LJIJI = f;
        ?? r3 = new Runnable() { // from class: X.0tUI
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                FeedPlayerContext feedPlayerContext2;
                InterfaceC1659530tB6 interfaceC1659530tB6LJFF2 = this.a.LJFF();
                if (interfaceC1659530tB6LJFF2 != null && (feedPlayerContext2 = interfaceC1659530tB6LJFF2.feedPlayerContext()) != null) {
                    feedPlayerContext2.LJJIIZ(this.a.LJIJI);
                }
                FeedPauseModeThumbPresenter feedPauseModeThumbPresenter = this.a;
                feedPauseModeThumbPresenter.LJIJJ = null;
                feedPauseModeThumbPresenter.LJIJI = -1.0f;
                feedPauseModeThumbPresenter.LJIJ = System.currentTimeMillis();
            }
        };
        this.LJIJJ = r3;
        CustomizedUISeekBar customizedUISeekBar = this.LJFF;
        if (customizedUISeekBar == null) {
            return;
        }
        TimonTransmit.android_view_View_postDelayed(customizedUISeekBar, r3, LivePhotoEditExperiments.DEFAULT - j);
    }

    public final void LJIIJ(float f) {
        MutableLiveData<Float> mutableLiveData;
        float f2 = f * 100;
        CustomizedUISeekBar customizedUISeekBar = this.LJFF;
        if (customizedUISeekBar != null) {
            customizedUISeekBar.setProgress(f2);
        }
        CustomizedUISeekBar customizedUISeekBar2 = this.LJFF;
        if (customizedUISeekBar2 != null) {
            customizedUISeekBar2.setCachedProgress(Float.valueOf(f2));
        }
        LJII(f2);
        C1679780thl c1679780thl = this.LJ;
        if (c1679780thl != null && (mutableLiveData = c1679780thl.n) != null) {
            mutableLiveData.setValue(Float.valueOf(f2));
        }
    }

    public final void LJI(boolean z) {
        IFeedViewHolder currentViewHolderP;
        VideoItemParams videoItemParams;
        C1025120cfr c1025120cfr;
        InterfaceC1659530tB6 interfaceC1659530tB6LJFF = LJFF();
        if (interfaceC1659530tB6LJFF != null && (currentViewHolderP = interfaceC1659530tB6LJFF.getCurrentViewHolderP()) != null && (videoItemParams = currentViewHolderP.getVideoItemParams()) != null && (c1025120cfr = videoItemParams.feedItemFragment) != null && c1025120cfr.isAdded()) {
            FeedItemFragmentVM feedItemFragmentVM = (FeedItemFragmentVM) new ViewModelProvider(c1025120cfr, c1025120cfr.getFactory()).get(FeedItemFragmentVM.class);
            if (z) {
                feedItemFragmentVM.getDoAdaptation().observe(c1025120cfr, (Observer) this.LJIL.getValue());
            } else {
                feedItemFragmentVM.getDoAdaptation().removeObserver((Observer) this.LJIL.getValue());
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.pause_mode.framework.service.AbsFeedPauseModePresenter, X.C03XX
    public final void LIZIZ(String str) {
        boolean z;
        Fragment fragment;
        FragmentActivity activity;
        C138E.LIZLLL("precisely_seek_end");
        View view = this.LIZ;
        if (view != null && view.getVisibility() == 8) {
            z = true;
        } else {
            z = false;
        }
        ViewGroup viewGroup = null;
        if (!z && !Intrinsics.areEqual(str, "page_select")) {
            ArrayList arrayList = new ArrayList();
            View view2 = this.LIZ;
            if (view2 != null) {
                List<View> listFilterNotNull = ArraysKt___ArraysKt.filterNotNull(new View[]{view2});
                ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listFilterNotNull, 10));
                for (View view3 : listFilterNotNull) {
                    arrayList2.add(ObjectAnimator.ofFloat(view3, "translationY", view3.getTranslationY(), view3.getTranslationY() + ECDensityUtil.INSTANCE.getDp(58)));
                }
                arrayList.addAll(arrayList2);
                List listFilterNotNull2 = ArraysKt___ArraysKt.filterNotNull(new View[]{view2});
                ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listFilterNotNull2, 10));
                Iterator it = listFilterNotNull2.iterator();
                while (it.hasNext()) {
                    arrayList3.add(ObjectAnimator.ofFloat(it.next(), "alpha", 1.0f, 0.0f));
                }
                arrayList.addAll(arrayList3);
            }
            CustomizedUISeekBar customizedUISeekBar = this.LJFF;
            if (customizedUISeekBar != null) {
                ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(customizedUISeekBar, "translationY", customizedUISeekBar.getTranslationY(), customizedUISeekBar.getTranslationY() + ECDensityUtil.INSTANCE.getDp(4));
                Intrinsics.checkNotNullExpressionValue(objectAnimatorOfFloat, "ofFloat(...)");
                arrayList.add(objectAnimatorOfFloat);
            }
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.playTogether(arrayList);
            animatorSet.setDuration(200L);
            TimonTransmit.android_animation_Animator_addListener(animatorSet, new AnimatorListenerAdapter() { // from class: X.0tUH
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    RoundImageView roundImageView = this.a.LJIIIIZZ;
                    if (roundImageView != null) {
                        roundImageView.setVisibility(8);
                    }
                    RoundImageView roundImageView2 = this.a.LJIIIIZZ;
                    if (roundImageView2 != null) {
                        roundImageView2.setImageDrawable(null);
                    }
                    FeedPauseModeThumbPresenter feedPauseModeThumbPresenter = this.a;
                    RecyclerView recyclerView = feedPauseModeThumbPresenter.LJII;
                    if (recyclerView != null) {
                        recyclerView.scrollBy(-feedPauseModeThumbPresenter.LJIILIIL, 0);
                    }
                    View view4 = this.a.LIZ;
                    if (view4 != null) {
                        view4.setVisibility(8);
                    }
                    View view5 = this.a.LIZ;
                    if (view5 != null) {
                        view5.setTranslationY(0.0f);
                    }
                }
            });
            animatorSet.start();
        } else {
            RoundImageView roundImageView = this.LJIIIIZZ;
            if (roundImageView != null) {
                roundImageView.setVisibility(8);
            }
            RoundImageView roundImageView2 = this.LJIIIIZZ;
            if (roundImageView2 != null) {
                roundImageView2.setImageDrawable(null);
            }
            RecyclerView recyclerView = this.LJII;
            if (recyclerView != null) {
                recyclerView.scrollBy(-this.LJIILIIL, 0);
            }
            View view4 = this.LIZ;
            if (view4 != null) {
                view4.setVisibility(8);
            }
            View view5 = this.LIZ;
            if (view5 != null) {
                view5.setTranslationY(0.0f);
            }
        }
        C1679780thl c1679780thl = this.LJ;
        if (c1679780thl != null) {
            c1679780thl.p = null;
            QArchLiveData<Float> qArchLiveData = c1679780thl.f3634m;
            if (qArchLiveData != null) {
                qArchLiveData.removeObserver((Observer) this.LJIJJLI.getValue());
            }
        }
        LJI(false);
        View view6 = (View) this.LJIIJ.getValue();
        if (view6 != null) {
            VideoItemParams videoItemParams = this.LIZIZ;
            if (videoItemParams != null && (fragment = videoItemParams.fragment) != null && (activity = fragment.getActivity()) != null) {
                viewGroup = (ViewGroup) activity.findViewById(R.id.qd__res_0x7f0a6d04);
            }
            if ((viewGroup instanceof ViewGroup) && viewGroup != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, view6);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.pause_mode.framework.service.AbsFeedPauseModePresenter, X.C03XX
    public final void LIZLLL(View view, VideoItemParams params) {
        FrameLayout frameLayout;
        RecyclerView recyclerView;
        RoundImageView roundImageView;
        InterfaceC1659530tB6 interfaceC1659530tB6;
        Fragment fragmentP;
        CustomizedUISeekBar customizedUISeekBar;
        QLiveData<Boolean> qLiveData;
        MutableLiveData<Integer> mutableLiveData;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(params, "params");
        super.LIZLLL(view, params);
        Object parent = null;
        if (!this.LIZLLL) {
            FragmentActivity fragmentActivityLJ = LJ();
            if (fragmentActivityLJ != null) {
                this.LJ = (C1679780thl) ViewModelProviders.of(fragmentActivityLJ).get(C1679780thl.class);
            }
            VideoItemParams videoItemParams = this.LIZIZ;
            if (videoItemParams != null && (interfaceC1659530tB6 = videoItemParams.mFeedContext) != null && (fragmentP = interfaceC1659530tB6.getFragmentP()) != null) {
                InterfaceC1681720tkt interfaceC1681720tkt = ((C1657890t8S) ViewModelProviders.of(fragmentP).get(C1657890t8S.class)).a;
                if (interfaceC1681720tkt instanceof CustomizedUISeekBar) {
                    customizedUISeekBar = (CustomizedUISeekBar) interfaceC1681720tkt;
                } else {
                    customizedUISeekBar = null;
                }
                this.LJFF = customizedUISeekBar;
                C1679780thl c1679780thl = this.LJ;
                if (c1679780thl != null && (mutableLiveData = c1679780thl.u) != null) {
                    mutableLiveData.observe(fragmentP, (Observer) this.LJJ.getValue());
                }
                FeedItemFragmentVM feedItemFragmentVM = (FeedItemFragmentVM) this.LIZJ.getValue();
                if (feedItemFragmentVM != null && (qLiveData = feedItemFragmentVM.b) != null) {
                    qLiveData.observe(fragmentP, (Observer) this.LJJI.getValue());
                }
            }
            View view2 = this.LIZ;
            if (view2 != null) {
                frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.s5i);
            } else {
                frameLayout = null;
            }
            this.LJI = frameLayout;
            View view3 = this.LIZ;
            if (view3 != null) {
                recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.s5h);
            } else {
                recyclerView = null;
            }
            this.LJII = recyclerView;
            View view4 = this.LIZ;
            if (view4 != null) {
                roundImageView = (RoundImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id.s5j);
            } else {
                roundImageView = null;
            }
            this.LJIIIIZZ = roundImageView;
            RecyclerView recyclerView2 = this.LJII;
            if (recyclerView2 != null) {
                LinearLayoutManager linearLayoutManager = new LinearLayoutManager(recyclerView2.getContext(), 0, false);
                this.LJIILLIIL = linearLayoutManager;
                recyclerView2.setLayoutManager(linearLayoutManager);
                recyclerView2.setAdapter(this.LJIIZILJ);
                recyclerView2.addOnScrollListener(new ASListenerS22S0100000_33(this, 9));
            }
            this.LIZLLL = true;
        }
        CustomizedUISeekBar customizedUISeekBar2 = this.LJFF;
        if (customizedUISeekBar2 != null) {
            parent = customizedUISeekBar2.getParent();
        }
        Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.View");
        int width = ((View) parent).getWidth() - (LJJIFFI * 2);
        this.LJIIJJI = width;
        this.LJIIL = (width / 2) - (LJJII / 2);
    }

    public final void LJIIIZ(float f, boolean z, boolean z2) {
        MutableLiveData<Float> mutableLiveData;
        if (z) {
            float f2 = f / 100.0f;
            LJII(f2);
            C1679780thl c1679780thl = this.LJ;
            if (c1679780thl != null && (mutableLiveData = c1679780thl.n) != null) {
                mutableLiveData.setValue(Float.valueOf(f2));
            }
        }
        float f3 = f / 10000;
        if (z2) {
            int i = (int) (this.LJIILL * LJJII * f3);
            RecyclerView recyclerView = this.LJII;
            if (recyclerView != null) {
                recyclerView.scrollBy(i - this.LJIILIIL, 0);
                return;
            }
            return;
        }
        int iRoundToInt = MathKt__MathJVMKt.roundToInt(f3 * this.LJIILL);
        if (iRoundToInt == this.LJIILL || iRoundToInt == 0) {
            iRoundToInt++;
        }
        LinearLayoutManager linearLayoutManager = this.LJIILLIIL;
        if (linearLayoutManager != null) {
            linearLayoutManager.scrollToPositionWithOffset(iRoundToInt, this.LJIIL);
        }
        int i2 = LJJII;
        this.LJIILIIL = ((iRoundToInt - 1) * i2) + (i2 / 2);
    }
}
