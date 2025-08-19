package com.ss.android.ugc.aweme.music.v2.ui;

import X.AbstractC1336940kmn;
import X.C1335870kl4;
import X.C1336880kmh;
import X.C1336910kmk;
import X.C345130DYe;
import android.content.Context;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.music.ab.MusicMultiCardSlideOpt;
import com.ss.android.ugc.aweme.music.model.MusicDetail;
import com.ss.android.ugc.aweme.music.model.MusicMultiDetail;
import com.ss.android.ugc.aweme.music.pagedata.MusicDetailFragmentData;
import com.ss.android.ugc.aweme.music.v2.ui.MusicDetailHeaderScrollViewHolder;
import com.ss.android.ugc.aweme.music.v2.viewmodel.MusicDetailViewModel;
import com.ss.android.ugc.aweme.music.viewmodel.MusicDetailCollectBubbleDismissEvent;
import com.ss.android.ugc.aweme.music.viewmodel.MusicDetailPlayerVM;
import com.ss.android.ugc.aweme.musicdsp.MDMusic;
import com.ss.android.ugc.aweme.musicdsp.MusicDetailHeaderPageData;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;
import java.util.ArrayList;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS302S0300000_28;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class MusicDetailHeaderScrollViewHolder extends AbstractC1336940kmn {
    public final LifecycleOwner a;
    public final RecyclerView b;
    public final C345130DYe c;
    public final MusicDetailViewModel d;
    public final MusicDetailPlayerVM e;
    public final C1336910kmk f;
    public boolean g;

    @Override // X.AbstractC1336940kmn
    public final void i2() {
        if (this.a.getLifecycle().getCurrentState() == Lifecycle.State.DESTROYED) {
            this.b.setAdapter(null);
        }
    }

    public final void j2(MusicMultiDetail multiData) {
        C1336880kmh c1336880kmh;
        Intrinsics.checkNotNullParameter(multiData, "multiData");
        List<MusicDetail> data = multiData.getMusicList();
        if (data != null && !data.isEmpty()) {
            RecyclerView.Adapter adapter = this.b.getAdapter();
            if ((adapter instanceof C1336880kmh) && (c1336880kmh = (C1336880kmh) adapter) != null) {
                Intrinsics.checkNotNullParameter(data, "data");
                DiffUtil.DiffResult diffResultCalculateDiff = DiffUtil.calculateDiff(new C1335870kl4(c1336880kmh.e, data));
                Intrinsics.checkNotNullExpressionValue(diffResultCalculateDiff, "calculateDiff(...)");
                ((ArrayList) c1336880kmh.e).clear();
                ((ArrayList) c1336880kmh.e).addAll(data);
                diffResultCalculateDiff.dispatchUpdatesTo(c1336880kmh);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MusicDetailHeaderScrollViewHolder(View rootView, final MusicDetailFragmentData pageData, MusicDetailHeaderPageData headerPageData, LifecycleOwner lifecycleOwner, ViewModelProvider viewModelProvider) {
        super(rootView);
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(pageData, "pageData");
        Intrinsics.checkNotNullParameter(headerPageData, "headerPageData");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(viewModelProvider, "viewModelProvider");
        this.a = lifecycleOwner;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.rrt);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        RecyclerView recyclerView = (RecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.b = recyclerView;
        C345130DYe c345130DYe = new C345130DYe();
        this.c = c345130DYe;
        this.d = (MusicDetailViewModel) viewModelProvider.get(MusicDetailViewModel.class);
        this.e = (MusicDetailPlayerVM) viewModelProvider.get(MusicDetailPlayerVM.class);
        this.f = (C1336910kmk) viewModelProvider.get(C1336910kmk.class);
        recyclerView.setAdapter(new C1336880kmh(pageData, headerPageData, lifecycleOwner, viewModelProvider));
        recyclerView.setLayoutManager(new LinearLayoutManager(rootView.getContext()) { // from class: com.ss.android.ugc.aweme.music.v2.ui.MusicDetailHeaderScrollViewHolder.1
            @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
            public final boolean canScrollHorizontally() {
                if (super.canScrollHorizontally() && getItemCount() > 1) {
                    return true;
                }
                return false;
            }
        });
        try {
            c345130DYe.attachToRecyclerView(recyclerView);
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.mu.v2.ui.MusicDetailHeaderScrollViewHolder", "<i", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        this.b.addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: X.0kmi
            @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
            public final void onScrollStateChanged(RecyclerView recyclerView2, int i) {
                C1336880kmh c1336880kmh;
                MDMusic mDMusicLJJLIIIJLJLI;
                Intrinsics.checkNotNullParameter(recyclerView2, "recyclerView");
                super.onScrollStateChanged(recyclerView2, i);
                FragmentActivity fragmentActivity = null;
                String strLJJLIIJ = null;
                if (i != 0) {
                    if (i == 1) {
                        MusicDetailViewModel musicDetailViewModel = this.a.d;
                        musicDetailViewModel.getClass();
                        if (((Boolean) MusicMultiCardSlideOpt.LIZ.getValue()).booleanValue()) {
                            musicDetailViewModel.i.setValue(Boolean.TRUE);
                        }
                        MusicDetailHeaderScrollViewHolder musicDetailHeaderScrollViewHolder = this.a;
                        if (!musicDetailHeaderScrollViewHolder.g) {
                            musicDetailHeaderScrollViewHolder.g = true;
                            MusicDetail value = musicDetailHeaderScrollViewHolder.d.f.getValue();
                            MusicDetailFragmentData pageData2 = pageData;
                            Intrinsics.checkNotNullParameter(pageData2, "pageData");
                            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                            eventMapBuilderNewBuilder.appendParam("page_name", "music_detail");
                            eventMapBuilderNewBuilder.appendParam("group_id", pageData2.getAwemeId());
                            eventMapBuilderNewBuilder.appendParam("cell_type", "music");
                            if (value != null && (mDMusicLJJLIIIJLJLI = value.LJJLIIIJLJLI()) != null) {
                                Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
                                C781850Uey.LIZ(eventMapBuilderNewBuilder, "material_id", Long.valueOf(mDMusicLJJLIIIJLJLI.clipMaterialId));
                                eventMapBuilderNewBuilder.appendParam("music_id", mDMusicLJJLIIIJLJLI.getMid());
                            }
                            eventMapBuilderNewBuilder.appendParam("not_available_reason", pageData2.getMusicUnavailableReason());
                            eventMapBuilderNewBuilder.appendParam("enter_from", pageData2.getFrom());
                            eventMapBuilderNewBuilder.appendParam("single_song_enter_from", C1336800kmZ.LIZIZ(pageData2));
                            if (value != null) {
                                strLJJLIIJ = value.LJJLIIJ();
                            }
                            eventMapBuilderNewBuilder.appendParam("recall_source", strLJJLIIJ);
                            TrackerAttributionWrapper.mobClickHelperOnEventV3("trends_page_cell_slide", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.music.utils.MusicDetailHeaderUtils", "com.ss.android.ugc.aweme.music.utils.MusicDetailHeaderUtils", "mobMusicDetailCellSlide", "(Lcom/ss/android/ugc/aweme/music/model/MusicDetail;Lcom/ss/android/ugc/aweme/music/pagedata/MusicDetailFragmentData;)V", "0");
                            return;
                        }
                        return;
                    }
                    return;
                }
                MusicDetailViewModel musicDetailViewModel2 = this.a.d;
                musicDetailViewModel2.getClass();
                if (((Boolean) MusicMultiCardSlideOpt.LIZ.getValue()).booleanValue()) {
                    musicDetailViewModel2.i.setValue(Boolean.FALSE);
                }
                RecyclerView.Adapter adapter = this.a.b.getAdapter();
                if (!(adapter instanceof C1336880kmh) || (c1336880kmh = (C1336880kmh) adapter) == null) {
                    return;
                }
                MusicDetail musicDetail = (MusicDetail) CollectionsKt___CollectionsKt.getOrNull(c1336880kmh.e, this.a.c.LIZ);
                if (musicDetail == null) {
                    return;
                }
                MusicDetailHeaderScrollViewHolder musicDetailHeaderScrollViewHolder2 = this.a;
                MusicDetailViewModel musicDetailViewModel3 = musicDetailHeaderScrollViewHolder2.d;
                musicDetailViewModel3.getClass();
                musicDetailViewModel3.f.setValue(musicDetail);
                MDMusic mDMusicLJJLIIIJLJLI2 = musicDetail.LJJLIIIJLJLI();
                Context context = musicDetailHeaderScrollViewHolder2.itemView.getContext();
                if (context instanceof FragmentActivity) {
                    fragmentActivity = (FragmentActivity) context;
                }
                IPadCommonServiceDelegate.INSTANCE.LJJIJIIJI(new ALambdaS302S0300000_28(musicDetailHeaderScrollViewHolder2, fragmentActivity, mDMusicLJJLIIIJLJLI2, 5), new ALambdaS302S0300000_28(musicDetailHeaderScrollViewHolder2, fragmentActivity, mDMusicLJJLIIIJLJLI2, 6));
            }

            @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
            public final void onScrolled(RecyclerView recyclerView2, int i, int i2) {
                Intrinsics.checkNotNullParameter(recyclerView2, "recyclerView");
                super.onScrolled(recyclerView2, i, i2);
                this.a.f.bl1(MusicDetailCollectBubbleDismissEvent.Scroll);
            }
        });
    }
}
