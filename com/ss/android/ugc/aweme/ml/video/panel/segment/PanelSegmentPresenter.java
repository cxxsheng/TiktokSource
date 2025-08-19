package com.ss.android.ugc.aweme.ml.video.panel.segment;

import X.C0XIK;
import X.C1374005Jf;
import X.C1374105Jg;
import X.C1374605Jl;
import X.C1697090u9g;
import X.C2384121IEl;
import X.C850300XHd;
import X.C850490XHw;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter;
import com.ss.android.ugc.aweme.lvideo.MetaInfo2;
import com.ss.android.ugc.aweme.ml.video.panel.model.AlbumQModel;
import com.ss.ugc.aweme.EpisodeInfoStructNew;
import com.ss.ugc.aweme.LVideoBriefStruct;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS493S0200000_20;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class PanelSegmentPresenter extends QFragmentPresenter {
    public final Lazy a;
    public final Lazy b;
    public AlbumQModel c;
    public RecyclerView d;
    public final List<C1374105Jg> e;
    public C1374005Jf f;
    public Aweme g;

    public final C850300XHd LLJJL() {
        return (C850300XHd) this.a.getValue();
    }

    public final void LLJL() {
        Integer numValueOf;
        LVideoBriefStruct lVideoBriefStruct;
        EpisodeInfoStructNew episodeInfoStructNew;
        C2384121IEl albumInfo;
        HashMap map = new HashMap();
        map.putAll(C850490XHw.LJII(this));
        MetaInfo2 value = LLJJL().d.getValue();
        Integer numValueOf2 = null;
        if (value != null && (albumInfo = value.getAlbumInfo()) != null) {
            numValueOf = Integer.valueOf(albumInfo.LIZLLL);
        } else {
            numValueOf = null;
        }
        map.put("total_episodes", String.valueOf(numValueOf));
        Aweme aweme = this.g;
        if (aweme != null && (lVideoBriefStruct = aweme.lvideoBrief) != null && (episodeInfoStructNew = lVideoBriefStruct.episodeInfo) != null) {
            numValueOf2 = Integer.valueOf(episodeInfoStructNew.rank);
        }
        map.put("current_episode", String.valueOf(numValueOf2));
        String str = (String) map.get("enter_from");
        if (str == null) {
            str = "";
        }
        Aweme aweme2 = this.g;
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        eventMapBuilder.appendParam((Map<? extends String, ? extends String>) map);
        C1697090u9g.LJIILJJIL(str, "selection_panel_filter_show", eventMapBuilder.builder(), aweme2, null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PanelSegmentPresenter(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.a = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 533));
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 534));
        this.e = new ArrayList();
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public final void onBind(QModel qModel) {
        if (!hasBind() && (qModel instanceof AlbumQModel)) {
            AlbumQModel albumQModel = (AlbumQModel) qModel;
            this.c = albumQModel;
            this.g = C0XIK.LIZ(getQContext().activity()).sv(albumQModel.a);
            LLJJL().d.observe(getQContext().lifecycleOwner(), new C1374605Jl(new ALambdaS493S0200000_20(this, qModel, 69)));
        }
    }

    public final void LLJLIL(int i, String str) {
        Integer numValueOf;
        LVideoBriefStruct lVideoBriefStruct;
        EpisodeInfoStructNew episodeInfoStructNew;
        C2384121IEl albumInfo;
        LLJJL().f.postValue(Integer.valueOf(i));
        HashMap map = new HashMap();
        map.putAll(C850490XHw.LJII(this));
        MetaInfo2 value = LLJJL().d.getValue();
        Integer numValueOf2 = null;
        if (value != null && (albumInfo = value.getAlbumInfo()) != null) {
            numValueOf = Integer.valueOf(albumInfo.LIZLLL);
        } else {
            numValueOf = null;
        }
        map.put("total_episodes", String.valueOf(numValueOf));
        Aweme aweme = this.g;
        if (aweme != null && (lVideoBriefStruct = aweme.lvideoBrief) != null && (episodeInfoStructNew = lVideoBriefStruct.episodeInfo) != null) {
            numValueOf2 = Integer.valueOf(episodeInfoStructNew.rank);
        }
        map.put("current_episode", String.valueOf(numValueOf2));
        if (str != null) {
            map.put("episode_range", str);
        }
        String str2 = (String) map.get("enter_from");
        if (str2 == null) {
            str2 = "";
        }
        Aweme aweme2 = this.g;
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        eventMapBuilder.appendParam((Map<? extends String, ? extends String>) map);
        C1697090u9g.LJIILJJIL(str2, "selection_panel_filter_click", eventMapBuilder.builder(), aweme2, null);
    }
}
