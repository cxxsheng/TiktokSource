package com.ss.android.ugc.aweme.ml.video.panel.presenter;

import X.AbstractC850240XGx;
import X.C0XIK;
import X.C1227850hwq;
import X.C1I11;
import X.C290820BLh;
import X.C847730X7g;
import X.C850470XHu;
import X.C850490XHw;
import X.InterfaceC1297170jke;
import X.InterfaceC850420XHp;
import android.util.Size;
import android.util.TypedValue;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.window.DuxWindowAdaptManager;
import com.bytedance.dux.window.bean.AvailableWindowSize;
import com.bytedance.ies.ezlist.EzListConfig;
import com.bytedance.ies.ezlist.EzListPerformanceConfig;
import com.bytedance.ies.ezlist.adapter.EzListAdapter;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.lvideo.EpisodeInfoList;
import com.ss.android.ugc.aweme.lvideo.MetaInfo2;
import com.ss.android.ugc.aweme.ml.video.panel.model.AlbumQModel;
import com.ss.android.ugc.aweme.ml.video.panel.viewholder.FooterViewHolder;
import com.ss.android.ugc.aweme.ml.video.panel.viewholder.SeqViewHolder;
import com.ss.android.ugc.aweme.ml.video.panel.viewmodel.SeqViewModel;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;
import com.ss.ugc.aweme.EpisodeInfoStructNew;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS279S0300000_4;
import kotlin.jvm.internal.ALambdaS529S0200000_4;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes14.dex */
public class EpisodeSeqListPresenter extends BaseEzListPresenter {
    public Observer<C1I11> f;
    public final Lazy g;

    @Override // com.ss.android.ugc.aweme.ml.video.panel.presenter.BaseEzListPresenter
    public final AbstractC850240XGx<?, ?> LLJJL() {
        return LLLFFI();
    }

    public final SeqViewModel LLLFFI() {
        return (SeqViewModel) this.g.getValue();
    }

    @Override // com.ss.android.ugc.aweme.ml.video.panel.presenter.BaseEzListPresenter
    public boolean LLLFF() {
        return SeqViewModel.dl1(LLLFFI(), getQContext().activity());
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public final void onUnBind() {
        super.onUnBind();
        DuxWindowAdaptManager duxWindowAdaptManager = DuxWindowAdaptManager.INSTANCE;
        Observer<C1I11> observer = this.f;
        duxWindowAdaptManager.getClass();
        DuxWindowAdaptManager.LJIJJ(observer);
        this.f = null;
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
        Iterator<EpisodeInfoStructNew> it = LLLFFI().getData().getData().iterator();
        int i2 = 0;
        while (it.hasNext()) {
            String str2 = it.next().awemeId;
            if (str2 == null) {
                str2 = "";
            }
            if (Intrinsics.areEqual(str, str2)) {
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
        int i2;
        String str = LLLFFI().d;
        if (str == null || LLLFFI().g != 0) {
            return;
        }
        InterfaceC850420XHp interfaceC850420XHpLIZ = C0XIK.LIZ(getQContext().activity());
        try {
            List<EpisodeInfoStructNew> data = LLLFFI().getData().getData();
            EpisodeInfoStructNew episodeInfoStructNew = (EpisodeInfoStructNew) CollectionsKt___CollectionsKt.lastOrNull((List) data);
            if (episodeInfoStructNew != null) {
                i = episodeInfoStructNew.rank;
            } else {
                i = 0;
            }
            int i3 = i - 1;
            if (((EpisodeInfoStructNew) CollectionsKt___CollectionsKt.firstOrNull((List) data)) != null && r0.rank - 1 >= 0 && i3 >= 0 && i2 <= i3) {
                EpisodeInfoList episodeInfoList = new EpisodeInfoList();
                episodeInfoList.setEpisodeList(new ArrayList(data));
                episodeInfoList.setMinCursor(i2);
                episodeInfoList.setCursor(i3);
                episodeInfoList.setHasMore(LLLFFI().hasNext());
                interfaceC850420XHpLIZ.tP(str, episodeInfoList);
                Result.m1866constructorimpl(Unit.INSTANCE);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ml.vi.pa.pre.epi2", "lofin1", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EpisodeSeqListPresenter(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(fragment, 520));
    }

    @Override // com.ss.android.ugc.aweme.ml.video.panel.presenter.BaseEzListPresenter
    public final void LLJZIJLIL(RecyclerView recyclerView) {
        LinearLayoutManager linearLayoutManager;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        if ((layoutManager instanceof LinearLayoutManager) && (linearLayoutManager = (LinearLayoutManager) layoutManager) != null) {
            String str = C850490XHw.LJIIIZ(this).a;
            Iterator<EpisodeInfoStructNew> it = LLLFFI().getData().getData().iterator();
            int i = 0;
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                String str2 = it.next().awemeId;
                if (str2 == null) {
                    str2 = "";
                }
                if (Intrinsics.areEqual(str, str2)) {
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
        if (metaInfo.getEpisodePageType() != 0) {
            return;
        }
        super.LLJZ(metaInfo, model);
    }

    @Override // com.ss.android.ugc.aweme.ml.video.panel.presenter.BaseEzListPresenter
    public final void LLL(RecyclerView recyclerView, int i) {
        LinearLayoutManager linearLayoutManager;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        if ((layoutManager instanceof LinearLayoutManager) && (linearLayoutManager = (LinearLayoutManager) layoutManager) != null) {
            Iterator<EpisodeInfoStructNew> it = LLLFFI().getData().getData().iterator();
            int i2 = 0;
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                if (i == it.next().rank) {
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
    public void LLJLIL(final RecyclerView recyclerView, MetaInfo2 metaInfo) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        Intrinsics.checkNotNullParameter(metaInfo, "metaInfo");
        EzListAdapter<C850470XHu, ?> ezListAdapter = new EzListAdapter<>(new EzListConfig(new C847730X7g(12), null, FooterViewHolder.class, null, new EzListPerformanceConfig(Boolean.TRUE, false, 59), null, null, 106), getQContext().lifecycleOwner());
        ezListAdapter.getTypePool().getRealPool().register(EpisodeInfoStructNew.class, SeqViewHolder.class, null);
        ezListAdapter.observeViewModel(LLLFFI());
        ezListAdapter.LLLLLL(true, true);
        this.c = ezListAdapter;
        final Ref.IntRef intRef = new Ref.IntRef();
        final Ref.IntRef intRef2 = new Ref.IntRef();
        Size sizeLJIIL = C850490XHw.LJIIL(getQContext().context());
        IPadCommonServiceDelegate iPadCommonServiceDelegate = IPadCommonServiceDelegate.INSTANCE;
        iPadCommonServiceDelegate.LJJIIJ(new ALambdaS529S0200000_4(intRef, intRef2, 86), new ALambdaS279S0300000_4(sizeLJIIL, intRef, intRef2, 34));
        final GridLayoutManager gridLayoutManager = new GridLayoutManager(getQContext().context(), intRef.element);
        int i = intRef.element;
        int i2 = intRef2.element;
        final C290820BLh c290820BLh = new C290820BLh(i, i2, i2);
        recyclerView.setLayoutManager(gridLayoutManager);
        recyclerView.addItemDecoration(c290820BLh);
        recyclerView.setAdapter(this.c);
        float f = 16;
        recyclerView.setPadding(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0);
        if (iPadCommonServiceDelegate.isPad()) {
            DuxWindowAdaptManager duxWindowAdaptManager = DuxWindowAdaptManager.INSTANCE;
            Observer<C1I11> observer = this.f;
            duxWindowAdaptManager.getClass();
            DuxWindowAdaptManager.LJIJJ(observer);
            this.f = DuxWindowAdaptManager.LJ(new C1227850hwq(getFragment()), false, new InterfaceC1297170jke() { // from class: X.0XHi
                @Override // X.InterfaceC1297170jke
                public final void onChange(C1I11 windowSizeUpdate) {
                    Intrinsics.checkNotNullParameter(windowSizeUpdate, "windowSizeUpdate");
                    Ref.IntRef intRef3 = intRef;
                    Ref.IntRef intRef4 = intRef2;
                    AvailableWindowSize availableWindowSize = windowSizeUpdate.LIZIZ;
                    IPadCommonServiceDelegate.INSTANCE.LJJIIJ(new ALambdaS529S0200000_4(intRef3, intRef4, 86), new ALambdaS279S0300000_4(new Size(availableWindowSize.LIZJ, availableWindowSize.LIZLLL), intRef3, intRef4, 34));
                    C290820BLh c290820BLh2 = c290820BLh;
                    int i3 = intRef2.element;
                    c290820BLh2.b = i3;
                    c290820BLh2.c = i3;
                    int i4 = intRef.element;
                    c290820BLh2.a = i4;
                    gridLayoutManager.setSpanCount(i4);
                    recyclerView.invalidateItemDecorations();
                }
            });
        }
        LLLFFI().cl1(getQContext().activity(), false);
    }
}
