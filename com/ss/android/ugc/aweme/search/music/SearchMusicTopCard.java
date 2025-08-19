package com.ss.android.ugc.aweme.search.music;

import X.C08LE;
import X.C08MI;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.discover.adapter.AbsSearchViewHolder;
import com.ss.android.ugc.aweme.discover.adapter.music.SearchMusicPlayAllViewHolder;
import com.ss.android.ugc.aweme.discover.mob.MobUtilsKt;
import com.ss.android.ugc.aweme.discover.model.SearchMusic;
import com.ss.android.ugc.aweme.discover.model.SearchMusicHeaderInfoItem;
import com.ss.ugc.android.cachalot.common.renderpipeline.AbstractCachalotCard;
import com.ss.ugc.android.cachalot.core.CachalotContext;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes15.dex */
public final class SearchMusicTopCard extends AbstractCachalotCard<SearchMusic> {
    public final View e;
    public final Lazy f;
    public final Lazy g;

    @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard
    public final View getView() {
        return this.e;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchMusicTopCard(CachalotContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        FrameLayout frameLayout = new FrameLayout(context.LIZJ);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, new ViewGroup.LayoutParams(-1, -2));
        this.e = frameLayout;
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 991));
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 992));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.lang.Object, java.util.List, java.util.List<com.ss.android.ugc.aweme.discover.model.SearchMusicHeaderInfoItem>] */
    /* JADX WARN: Type inference failed for: r2v4, types: [java.util.ArrayList] */
    @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard
    public final void onBindData(Object obj, JSONObject jSONObject) {
        ViewGroup viewGroup;
        ?? items;
        ViewGroup viewGroup2;
        SearchMusic searchMusic = (SearchMusic) obj;
        if (searchMusic != null) {
            int i = searchMusic.cardType;
            if (i != 157) {
                if (i == 158) {
                    C08LE c08le = new C08LE(getContext().LIZJ);
                    c08le.setOnFilterChangeListener(new C08MI() { // from class: X.0YpY
                        @Override // X.C08MI
                        public final void LIZ(String it) {
                            Intrinsics.checkNotNullParameter(it, "it");
                            InterfaceC890350Ypa interfaceC890350Ypa = (InterfaceC890350Ypa) this.LIZ.g.getValue();
                            if (interfaceC890350Ypa != null) {
                                interfaceC890350Ypa.t(it);
                            }
                        }
                    });
                    List<SearchMusicHeaderInfoItem> items2 = searchMusic.getItems();
                    if (items2 != null) {
                        items = new ArrayList();
                        Iterator<SearchMusicHeaderInfoItem> it = items2.iterator();
                        while (it.hasNext()) {
                            items.add(it.next().copy());
                        }
                    } else {
                        items = CollectionsKt__CollectionsKt.emptyList();
                    }
                    Intrinsics.checkNotNullParameter(items, "items");
                    if (items.size() == 2) {
                        c08le.b = items;
                        c08le.LIZJ();
                    }
                    View view = this.e;
                    if ((view instanceof ViewGroup) && (viewGroup2 = (ViewGroup) view) != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup2);
                        viewGroup2.addView(c08le);
                        return;
                    }
                    return;
                }
                return;
            }
            ((AbsSearchViewHolder) this.f.getValue()).a = getHost();
            try {
                ((SearchMusicPlayAllViewHolder) this.f.getValue()).LJJII(MobUtilsKt.LIZIZ(getContext(), getBindPosition(), jSONObject, getModel().getFeedModel().getLogPb()));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.mu.SearchMusicTopCard", "obid", "java/lang/Exception", ProfileManager.VERSION);
            }
            ((SearchMusicPlayAllViewHolder) this.f.getValue()).s2(searchMusic);
            View view2 = this.e;
            if ((view2 instanceof ViewGroup) && (viewGroup = (ViewGroup) view2) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup);
                viewGroup.addView(((RecyclerView.ViewHolder) this.f.getValue()).itemView);
            }
        }
    }
}
