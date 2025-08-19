package com.ss.android.ugc.aweme.longervideo.landscape.split.module;

import android.content.Context;
import android.graphics.Rect;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.dux.button.DuxButton;
import com.bytedance.ies.ezlist.EzListConfig;
import com.bytedance.ies.ezlist.EzListPerformanceConfig;
import com.bytedance.ies.ezlist.adapter.EzListAdapter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.presenter.QGroupPresenter2;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.lvideo.MetaInfo2;
import com.ss.android.ugc.aweme.ml.video.ab.LongVideoPanelExp;
import com.ss.android.ugc.aweme.ml.video.panel.presenter.AlbumCollectPresenter;
import com.ss.android.ugc.aweme.ml.video.panel.presenter.EpisodeFrameListPresenter;
import com.ss.android.ugc.aweme.ml.video.panel.presenter.EpisodeSeqListPresenter;
import com.ss.android.ugc.aweme.ml.video.panel.presenter.PanelListLoadingPresenter;
import com.ss.android.ugc.aweme.ml.video.panel.presenter.PanelListMetaPresenter;
import com.ss.android.ugc.aweme.ml.video.panel.presenter.PayBtnPresenter;
import com.ss.android.ugc.aweme.ml.video.panel.segment.PanelSegmentPresenter;
import com.ss.android.ugc.aweme.ml.video.panel.viewholder.EzListFooterViewHolderConst;
import com.ss.android.ugc.aweme.ml.video.panel.viewholder.LandscapeFrameViewHolder;
import com.ss.ugc.aweme.EpisodeInfoStructNew;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes14.dex */
public final class LandscapeEpiSplitListModule extends QUIModule {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "LandscapeEpiSplitListModule";
    }

    public LandscapeEpiSplitListModule() {
        super(-1, null);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        QGroupPresenter2 qGroupPresenter2 = new QGroupPresenter2();
        final Fragment fragment = getUiManager().getFragment();
        if (fragment != null) {
            qGroupPresenter2.add(new PanelListLoadingPresenter(fragment));
            qGroupPresenter2.add(R.id.yme, new EpisodeSeqListPresenter(fragment) { // from class: X.0XHf
                @Override // com.ss.android.ugc.aweme.ml.video.panel.presenter.EpisodeSeqListPresenter, com.ss.android.ugc.aweme.ml.video.panel.presenter.BaseEzListPresenter
                public final boolean LLLFF() {
                    return false;
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(fragment);
                    Intrinsics.checkNotNullParameter(fragment, "fragment");
                }

                @Override // com.ss.android.ugc.aweme.ml.video.panel.presenter.EpisodeSeqListPresenter, com.ss.android.ugc.aweme.ml.video.panel.presenter.BaseEzListPresenter
                public final void LLJLIL(RecyclerView recyclerView, MetaInfo2 metaInfo) {
                    Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
                    Intrinsics.checkNotNullParameter(metaInfo, "metaInfo");
                    EzListAdapter<C850470XHu, ?> ezListAdapter = new EzListAdapter<>(new EzListConfig(new C847730X7g(8), null, EzListFooterViewHolderConst.class, null, new EzListPerformanceConfig(Boolean.TRUE, false, 59), null, null, 106), getQContext().lifecycleOwner());
                    ezListAdapter.getTypePool().getRealPool().register(EpisodeInfoStructNew.class, C0WR0.class, null);
                    ezListAdapter.observeViewModel(LLLFFI());
                    ezListAdapter.LLLLLL(true, true);
                    this.c = ezListAdapter;
                    recyclerView.setLayoutManager(new GridLayoutManager(recyclerView.getContext(), 4));
                    float f = 14;
                    recyclerView.addItemDecoration(new C290820BLh(4, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))));
                    recyclerView.setAdapter(this.c);
                    recyclerView.setPadding(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 24, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0);
                    LLLFFI().cl1(getQContext().activity(), false);
                }
            });
            qGroupPresenter2.add(R.id.yme, new EpisodeFrameListPresenter(fragment) { // from class: X.0XHk
                @Override // com.ss.android.ugc.aweme.ml.video.panel.presenter.EpisodeFrameListPresenter, com.ss.android.ugc.aweme.ml.video.panel.presenter.BaseEzListPresenter
                public final boolean LLLFF() {
                    return false;
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(fragment);
                    Intrinsics.checkNotNullParameter(fragment, "fragment");
                }

                @Override // com.ss.android.ugc.aweme.ml.video.panel.presenter.EpisodeFrameListPresenter, com.ss.android.ugc.aweme.ml.video.panel.presenter.BaseEzListPresenter
                public final void LLJLIL(RecyclerView recyclerView, MetaInfo2 metaInfo) {
                    Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
                    Intrinsics.checkNotNullParameter(metaInfo, "metaInfo");
                    EzListAdapter<C850470XHu, ?> ezListAdapter = new EzListAdapter<>(new EzListConfig(new C847730X7g(1), null, EzListFooterViewHolderConst.class, null, new EzListPerformanceConfig(Boolean.TRUE, false, 59), null, null, 106), getQContext().lifecycleOwner());
                    ezListAdapter.getTypePool().getRealPool().register(Aweme.class, LandscapeFrameViewHolder.class, null);
                    ezListAdapter.observeViewModel(LLLFFI());
                    ezListAdapter.LLLLLL(true, true);
                    this.c = ezListAdapter;
                    recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext()));
                    recyclerView.setAdapter(this.c);
                    if (LongVideoPanelExp.LIZ()) {
                        recyclerView.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: X.05RY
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
            });
            qGroupPresenter2.add(new PanelListMetaPresenter(fragment));
            qGroupPresenter2.add(new AlbumCollectPresenter(fragment) { // from class: X.0XI4
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(fragment);
                    Intrinsics.checkNotNullParameter(fragment, "fragment");
                }

                @Override // com.ss.android.ugc.aweme.ml.video.panel.presenter.AlbumCollectPresenter
                public final void LLJL(boolean z) {
                    if (z) {
                        DuxButton duxButton = this.a;
                        if (duxButton != null) {
                            duxButton.setText(C817760Vvn.LJFF(R.string.__res_0x7f111a19));
                        }
                        DuxButton duxButton2 = this.a;
                        if (duxButton2 != null) {
                            duxButton2.setIconTintResource(R.color.Secondary);
                            return;
                        }
                        return;
                    }
                    DuxButton duxButton3 = this.a;
                    if (duxButton3 != null) {
                        duxButton3.setText(C817760Vvn.LJFF(R.string.__res_0x7f1154fc));
                    }
                    DuxButton duxButton4 = this.a;
                    if (duxButton4 == null) {
                        return;
                    }
                    duxButton4.setIconTintResource(R.color.ConstTextInverse);
                }
            });
            qGroupPresenter2.add(new PayBtnPresenter(fragment, true));
            if (LongVideoPanelExp.LIZIZ() == 2) {
                qGroupPresenter2.add(new PanelSegmentPresenter(fragment));
            }
        }
        return qGroupPresenter2;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d2347, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
