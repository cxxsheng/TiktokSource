package com.ss.android.ugc.aweme.ml.video.panel.presenter;

import X.AbstractC850240XGx;
import X.C0XIK;
import X.C1695730u7U;
import X.C847730X7g;
import X.C850470XHu;
import X.C850490XHw;
import X.InterfaceC850420XHp;
import android.graphics.Rect;
import android.util.TypedValue;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ezlist.EzListConfig;
import com.bytedance.ies.ezlist.EzListPerformanceConfig;
import com.bytedance.ies.ezlist.adapter.EzListAdapter;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.lvideo.AwemeListResp;
import com.ss.android.ugc.aweme.lvideo.MetaInfo2;
import com.ss.android.ugc.aweme.ml.video.ab.LongVideoPanelExp;
import com.ss.android.ugc.aweme.ml.video.panel.model.AlbumQModel;
import com.ss.android.ugc.aweme.ml.video.panel.viewholder.FooterViewHolder;
import com.ss.android.ugc.aweme.ml.video.panel.viewholder.FrameViewHolder;
import com.ss.android.ugc.aweme.ml.video.panel.viewmodel.FrameViewModel;
import com.ss.ugc.aweme.EpisodeInfoStructNew;
import com.ss.ugc.aweme.LVideoBriefStruct;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes14.dex */
public class EpisodeFrameListPresenter extends BaseEzListPresenter {
    public final Lazy f;

    @Override // com.ss.android.ugc.aweme.ml.video.panel.presenter.BaseEzListPresenter
    public final AbstractC850240XGx<?, ?> LLJJL() {
        return LLLFFI();
    }

    public final FrameViewModel LLLFFI() {
        return (FrameViewModel) this.f.getValue();
    }

    @Override // com.ss.android.ugc.aweme.ml.video.panel.presenter.BaseEzListPresenter
    public boolean LLLFF() {
        return LLLFFI().dl1(getQContext().activity(), false);
    }

    @Override // com.ss.android.ugc.aweme.ml.video.panel.presenter.BaseEzListPresenter
    public final void LLJLLL() {
        EzListAdapter<C850470XHu, ?> ezListAdapter;
        EzListAdapter<C850470XHu, ?> ezListAdapter2;
        int i = LLLFFI().h;
        if (i >= 0 && (ezListAdapter2 = this.c) != null) {
            ezListAdapter2.notifyItemChanged(i, "payload");
        }
        String str = C850490XHw.LJIIIZ(this).a;
        Iterator<Aweme> it = LLLFFI().getData().getData().iterator();
        int i2 = 0;
        while (it.hasNext()) {
            if (Intrinsics.areEqual(str, C1695730u7U.LJIJJ(it.next()))) {
                if (i2 >= 0 && (ezListAdapter = this.c) != null) {
                    ezListAdapter.notifyItemChanged(i2, "payload");
                    return;
                }
                return;
            }
            i2++;
        }
    }

    @Override // com.ss.android.ugc.aweme.ml.video.panel.presenter.BaseEzListPresenter
    public final void LLJLILLLLZIIL() {
        int i;
        LVideoBriefStruct lVideoBriefStruct;
        EpisodeInfoStructNew episodeInfoStructNew;
        int i2;
        LVideoBriefStruct lVideoBriefStruct2;
        EpisodeInfoStructNew episodeInfoStructNew2;
        String str = LLLFFI().d;
        if (str == null) {
            return;
        }
        InterfaceC850420XHp interfaceC850420XHpLIZ = C0XIK.LIZ(getQContext().activity());
        try {
            List<Aweme> data = LLLFFI().getData().getData();
            int i3 = LLLFFI().g;
            if (i3 != 1) {
                if (i3 == 2) {
                    for (Aweme aweme : data) {
                        interfaceC850420XHpLIZ.zA(aweme, C1695730u7U.LJIJJ(aweme));
                    }
                }
            } else {
                Aweme aweme2 = (Aweme) CollectionsKt___CollectionsKt.lastOrNull((List) data);
                if (aweme2 != null && (lVideoBriefStruct2 = aweme2.lvideoBrief) != null && (episodeInfoStructNew2 = lVideoBriefStruct2.episodeInfo) != null) {
                    i = episodeInfoStructNew2.rank;
                } else {
                    i = 0;
                }
                int i4 = i - 1;
                Aweme aweme3 = (Aweme) CollectionsKt___CollectionsKt.firstOrNull((List) data);
                if (aweme3 != null && (lVideoBriefStruct = aweme3.lvideoBrief) != null && (episodeInfoStructNew = lVideoBriefStruct.episodeInfo) != null && (i2 = episodeInfoStructNew.rank - 1) >= 0 && i4 >= 0 && i2 <= i4) {
                    AwemeListResp awemeListResp = new AwemeListResp();
                    awemeListResp.setAwemeList(new ArrayList(data));
                    awemeListResp.setMinCursor(i2);
                    awemeListResp.setCursor(i4);
                    awemeListResp.setHasMore(LLLFFI().hasNext());
                    interfaceC850420XHpLIZ.ku0(str, awemeListResp);
                } else {
                    return;
                }
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ml.vi.pa.pre.epi4", "lofin1", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EpisodeFrameListPresenter(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(fragment, 519));
    }

    @Override // com.ss.android.ugc.aweme.ml.video.panel.presenter.BaseEzListPresenter
    public final void LLJZIJLIL(RecyclerView recyclerView) {
        LinearLayoutManager linearLayoutManager;
        String str;
        EpisodeInfoStructNew episodeInfoStructNew;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        if ((layoutManager instanceof LinearLayoutManager) && (linearLayoutManager = (LinearLayoutManager) layoutManager) != null) {
            String str2 = C850490XHw.LJIIIZ(this).a;
            Iterator<Aweme> it = LLLFFI().getData().getData().iterator();
            int i = 0;
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                LVideoBriefStruct lVideoBriefStruct = it.next().lvideoBrief;
                if (lVideoBriefStruct != null && (episodeInfoStructNew = lVideoBriefStruct.episodeInfo) != null) {
                    str = episodeInfoStructNew.awemeId;
                } else {
                    str = null;
                }
                if (Intrinsics.areEqual(str2, str)) {
                    if (i >= 0) {
                        linearLayoutManager.scrollToPositionWithOffset(i, (recyclerView.getHeight() / 2) - MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 48, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                        return;
                    }
                } else {
                    i++;
                }
            }
            if (!(!r6.isEmpty())) {
                return;
            }
            linearLayoutManager.scrollToPosition(0);
        }
    }

    @Override // com.ss.android.ugc.aweme.ml.video.panel.presenter.BaseEzListPresenter
    public final void LLJZ(MetaInfo2 metaInfo, AlbumQModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(metaInfo, "metaInfo");
        if (metaInfo.getEpisodePageType() != 1 && metaInfo.getEpisodePageType() != 2) {
            return;
        }
        super.LLJZ(metaInfo, model);
    }

    @Override // com.ss.android.ugc.aweme.ml.video.panel.presenter.BaseEzListPresenter
    public final void LLL(RecyclerView recyclerView, int i) {
        LinearLayoutManager linearLayoutManager;
        EpisodeInfoStructNew episodeInfoStructNew;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        if ((layoutManager instanceof LinearLayoutManager) && (linearLayoutManager = (LinearLayoutManager) layoutManager) != null) {
            Iterator<Aweme> it = LLLFFI().getData().getData().iterator();
            int i2 = 0;
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                LVideoBriefStruct lVideoBriefStruct = it.next().lvideoBrief;
                if (lVideoBriefStruct != null && (episodeInfoStructNew = lVideoBriefStruct.episodeInfo) != null && i == episodeInfoStructNew.rank) {
                    if (i2 >= 0) {
                        linearLayoutManager.scrollToPositionWithOffset(i2, 0);
                        return;
                    }
                } else {
                    i2++;
                }
            }
            if (!(!r4.isEmpty())) {
                return;
            }
            linearLayoutManager.scrollToPosition(0);
        }
    }

    @Override // com.ss.android.ugc.aweme.ml.video.panel.presenter.BaseEzListPresenter
    public void LLJLIL(RecyclerView recyclerView, MetaInfo2 metaInfo) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        Intrinsics.checkNotNullParameter(metaInfo, "metaInfo");
        EzListAdapter<C850470XHu, ?> ezListAdapter = new EzListAdapter<>(new EzListConfig(new C847730X7g(1), null, FooterViewHolder.class, null, new EzListPerformanceConfig(Boolean.TRUE, false, 59), null, null, 106), getQContext().lifecycleOwner());
        ezListAdapter.getTypePool().getRealPool().register(Aweme.class, FrameViewHolder.class, null);
        ezListAdapter.observeViewModel(LLLFFI());
        ezListAdapter.LLLLLL(true, true);
        this.c = ezListAdapter;
        recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext()));
        recyclerView.setAdapter(this.c);
        if (LongVideoPanelExp.LIZ()) {
            recyclerView.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: X.05RX
                @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
                public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
                    Intrinsics.checkNotNullParameter(outRect, "outRect");
                    Intrinsics.checkNotNullParameter(view, "view");
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    Intrinsics.checkNotNullParameter(state, "state");
                    super.getItemOffsets(outRect, view, parent, state);
                    float f = 6;
                    outRect.top = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    outRect.bottom = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    float f2 = 8;
                    outRect.left = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    outRect.right = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    if (parent.getChildAdapterPosition(view) == 0) {
                        outRect.top = 0;
                    }
                }
            });
        }
        LLLFFI().cl1(getQContext().activity(), false);
    }
}
