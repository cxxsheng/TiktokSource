package com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.second_page;

import X.C0CVW;
import X.C1202310hHe;
import X.C1202320hHf;
import X.C1202330hHg;
import Y.ACListenerS1S0201000_2;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class NewUserSecondPageAdapter extends RecyclerView.Adapter<C1202320hHf> {
    public final FragmentActivity a;
    public final C1202310hHe b;
    public final List<C0CVW> c;
    public final Function2<Integer, C0CVW, Unit> d;
    public int e;
    public final Lazy f;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.c.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d2f10, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new C1202320hHf(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        C0CVW c0cvw;
        C1202320hHf holder = (C1202320hHf) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        C0CVW c0cvw2 = this.c.get(i);
        holder.a.setText(c0cvw2.LIZ);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("新用户教育onBindViewHolder:");
        sb.append(c0cvw2.LIZ);
        System.out.println((Object) StringBuilderCache.release(sb));
        C1202310hHe searchAiAcrosticPoemInfo = this.b;
        Intrinsics.checkNotNullParameter(searchAiAcrosticPoemInfo, "searchAiAcrosticPoemInfo");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("btm", "a1128.b91781.c536179");
        C1202330hHg c1202330hHg = searchAiAcrosticPoemInfo.LJIIIZ;
        String str8 = "";
        if (c1202330hHg == null || (str = c1202330hHg.LIZ) == null) {
            str = "";
        }
        eventMapBuilderNewBuilder.appendParam("enter_group_id", str);
        C1202330hHg c1202330hHg2 = searchAiAcrosticPoemInfo.LJIIIZ;
        if (c1202330hHg2 == null || (str2 = c1202330hHg2.LIZIZ) == null) {
            str2 = "";
        }
        eventMapBuilderNewBuilder.appendParam("impr_id", str2);
        C1202330hHg c1202330hHg3 = searchAiAcrosticPoemInfo.LJIIIZ;
        if (c1202330hHg3 == null || (str3 = c1202330hHg3.LIZJ) == null) {
            str3 = "";
        }
        eventMapBuilderNewBuilder.appendParam("log_pb", str3);
        C1202330hHg c1202330hHg4 = searchAiAcrosticPoemInfo.LJIIIZ;
        if (c1202330hHg4 == null || (str4 = c1202330hHg4.LIZLLL) == null) {
            str4 = "";
        }
        eventMapBuilderNewBuilder.appendParam("search_position", str4);
        C1202330hHg c1202330hHg5 = searchAiAcrosticPoemInfo.LJIIIZ;
        if (c1202330hHg5 == null || (str5 = c1202330hHg5.LJFF) == null) {
            str5 = "";
        }
        eventMapBuilderNewBuilder.appendParam("words_source", str5);
        List<C0CVW> list = searchAiAcrosticPoemInfo.LJIIIIZZ;
        if (list == null || (c0cvw = (C0CVW) CollectionsKt___CollectionsKt.getOrNull(list, i)) == null || (str6 = c0cvw.LIZ) == null) {
            str6 = "";
        }
        eventMapBuilderNewBuilder.appendParam("words_content", str6);
        eventMapBuilderNewBuilder.appendParam("words_position", String.valueOf(i));
        C1202330hHg c1202330hHg6 = searchAiAcrosticPoemInfo.LJIIIZ;
        if (c1202330hHg6 != null && (str7 = c1202330hHg6.LJI) != null) {
            str8 = str7;
        }
        eventMapBuilderNewBuilder.appendParam("trending_name", str8);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("trending_words_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.search.ai.specificbiz.mob.AiSearchNewUserSecondPageEvent", "com.ss.android.ugc.aweme.search.ai.specificbiz.mob.AiSearchNewUserSecondPageEvent", "mobItemShow", "(Lcom/ss/android/ugc/aweme/search/component/ui/data/SearchAiAcrosticPoemInfo;I)V", "0");
        if (i == this.c.size() - 1) {
            holder.c.setVisibility(4);
        } else {
            holder.c.setVisibility(0);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(holder.itemView, new ACListenerS1S0201000_2(i, this, c0cvw2, 47));
        View itemView = holder.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        if (i > this.e) {
            itemView.setAlpha(0.0f);
            itemView.animate().alpha(1.0f).setDuration(300L).setStartDelay(i * 70).start();
            this.e = i;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public NewUserSecondPageAdapter(FragmentActivity activity, C1202310hHe searchAiAcrosticPoemInfo, List<C0CVW> newUserSecondPageList, Function2<? super Integer, ? super C0CVW, Unit> onItemClick) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(searchAiAcrosticPoemInfo, "searchAiAcrosticPoemInfo");
        Intrinsics.checkNotNullParameter(newUserSecondPageList, "newUserSecondPageList");
        Intrinsics.checkNotNullParameter(onItemClick, "onItemClick");
        this.a = activity;
        this.b = searchAiAcrosticPoemInfo;
        this.c = newUserSecondPageList;
        this.d = onItemClick;
        this.e = -1;
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 525));
    }
}
