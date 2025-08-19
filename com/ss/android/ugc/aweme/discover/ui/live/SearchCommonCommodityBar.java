package com.ss.android.ugc.aweme.discover.ui.live;

import X.C0YFM;
import X.C0YFN;
import X.C874810YDk;
import Y.ACListenerS16S0200000_2;
import android.view.View;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.discover.model.SearchCommodityAwemeExtra;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public abstract class SearchCommonCommodityBar {
    public final FrameLayout LIZ;
    public final View LIZIZ;
    public boolean LIZJ;
    public boolean LIZLLL;
    public final Lazy LJ;
    public final Lazy LJFF;

    public abstract C0YFN LIZJ();

    public abstract C0YFM LIZLLL();

    public SearchCommonCommodityBar(FrameLayout container, View itemView) {
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.LIZ = container;
        this.LIZIZ = itemView;
        this.LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 731));
        this.LJFF = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 732));
    }

    public final void LIZ(Aweme aweme, List<SearchCommodityAwemeExtra> list, C874810YDk c874810YDk, ItemMobParam mobParam, Function2<? super Integer, ? super SearchCommodityAwemeExtra, Unit> onClick, Function3<? super Integer, ? super SearchCommodityAwemeExtra, ? super View, Unit> onBind) {
        boolean z;
        View container;
        View container2;
        C0YFN c0yfn;
        View container3;
        C0YFM c0yfm;
        View container4;
        View container5;
        Intrinsics.checkNotNullParameter(mobParam, "mobParam");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        Intrinsics.checkNotNullParameter(onBind, "onBind");
        if (((ArrayList) list).size() > 1) {
            z = true;
        } else {
            z = false;
        }
        if (z && this.LJ.getValue() != null) {
            C0YFN c0yfn2 = (C0YFN) this.LJ.getValue();
            if (c0yfn2 != null) {
                c0yfn2.LIZ(aweme, list, c874810YDk, mobParam, onClick, onBind);
            }
            this.LIZ.setVisibility(0);
            C0YFN c0yfn3 = (C0YFN) this.LJ.getValue();
            if (c0yfn3 != null && (container5 = c0yfn3.getContainer()) != null) {
                container5.setVisibility(0);
            }
            if (this.LIZLLL && (c0yfm = (C0YFM) this.LJFF.getValue()) != null && (container4 = c0yfm.getContainer()) != null) {
                container4.setVisibility(8);
                return;
            }
            return;
        }
        if (((ArrayList) list).size() == 1 && this.LJFF.getValue() != null) {
            SearchCommodityAwemeExtra searchCommodityAwemeExtra = (SearchCommodityAwemeExtra) ((ArrayList) list).get(0);
            C0YFM c0yfm2 = (C0YFM) this.LJFF.getValue();
            if (c0yfm2 != null) {
                c0yfm2.LIZ(aweme, searchCommodityAwemeExtra, c874810YDk, mobParam, onClick, onBind);
            }
            this.LIZ.setVisibility(0);
            if (this.LIZJ && (c0yfn = (C0YFN) this.LJ.getValue()) != null && (container3 = c0yfn.getContainer()) != null) {
                container3.setVisibility(8);
            }
            C0YFM c0yfm3 = (C0YFM) this.LJFF.getValue();
            if (c0yfm3 != null && (container2 = c0yfm3.getContainer()) != null) {
                container2.setVisibility(0);
            }
            C0YFM c0yfm4 = (C0YFM) this.LJFF.getValue();
            if (c0yfm4 == null || (container = c0yfm4.getContainer()) == null) {
                return;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(container, new ACListenerS16S0200000_2(searchCommodityAwemeExtra, (Function2) onClick, 432));
            return;
        }
        this.LIZ.setVisibility(8);
    }
}
