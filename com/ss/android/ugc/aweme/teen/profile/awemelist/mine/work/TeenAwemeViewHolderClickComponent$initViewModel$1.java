package com.ss.android.ugc.aweme.teen.profile.awemelist.mine.work;

import X.AbstractC1304410jwK;
import X.C1298460jmj;
import X.C1304370jwG;
import X.C442601h7;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.teen.detailfeed.api.TeenDetailFeedServiceProxy;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final /* synthetic */ class TeenAwemeViewHolderClickComponent$initViewModel$1 extends FunctionReferenceImpl implements Function1<Integer, Unit> {
    public TeenAwemeViewHolderClickComponent$initViewModel$1(Object obj) {
        super(1, obj, C1304370jwG.class, "handleItemPositionClick", "handleItemPositionClick(I)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
        invoke(num.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(int i) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewFindViewByPosition;
        AbstractC1304410jwK abstractC1304410jwK;
        AbstractC1304410jwK abstractC1304410jwK2;
        Aweme aweme;
        String aid;
        Aweme aweme2;
        String aid2;
        View view;
        C1304370jwG c1304370jwG = (C1304370jwG) this.receiver;
        Fragment fragment = c1304370jwG.getFragment();
        RecyclerView.LayoutManager layoutManager = null;
        if (fragment != null && (view = fragment.getView()) != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.z25);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        RecyclerView recyclerView = (RecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (recyclerView != null) {
            layoutManager = recyclerView.getLayoutManager();
        }
        if ((layoutManager instanceof LinearLayoutManager) && layoutManager != null && (viewFindViewByPosition = layoutManager.findViewByPosition(i)) != null && (abstractC1304410jwK = (AbstractC1304410jwK) c1304370jwG.c.getValue()) != null && (abstractC1304410jwK2 = (AbstractC1304410jwK) c1304370jwG.c.getValue()) != null && (aweme = (Aweme) CollectionsKt___CollectionsKt.getOrNull(abstractC1304410jwK2.Yk1(), i)) != null && (aid = aweme.getAid()) != null) {
            MutableLiveData<List<Aweme>> mutableLiveData = abstractC1304410jwK.a;
            if (mutableLiveData != null) {
                mutableLiveData.setValue(abstractC1304410jwK.Yk1());
            }
            TeenDetailFeedServiceProxy teenDetailFeedServiceProxy = TeenDetailFeedServiceProxy.INSTANCE;
            String strLIZ = ((C442601h7) c1304370jwG.b.getValue()).LIZ();
            if (strLIZ == null) {
                strLIZ = "";
            }
            teenDetailFeedServiceProxy.openMineWorkDetailFeed(viewFindViewByPosition, strLIZ, aid, abstractC1304410jwK);
            AbstractC1304410jwK abstractC1304410jwK3 = (AbstractC1304410jwK) c1304370jwG.c.getValue();
            if (abstractC1304410jwK3 != null && (aweme2 = (Aweme) CollectionsKt___CollectionsKt.getOrNull(abstractC1304410jwK3.Yk1(), i)) != null && (aid2 = aweme2.getAid()) != null) {
                C1298460jmj c1298460jmj = C1298460jmj.LIZ;
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("group_id", aid2);
                eventMapBuilderNewBuilder.appendParam("rank", i);
                Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
                Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
                c1298460jmj.onEvent("teen_personal_work_card_click", mapBuilder);
            }
        }
    }
}
