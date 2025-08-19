package com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.impression;

import X.C0Z4H;
import X.C0Z7F;
import X.C0ZHL;
import X.InterfaceC883590Yeg;
import X.InterfaceC891850Ys0;
import Y.AObjectS77S0200000_21;
import android.os.SystemClock;
import android.view.KeyEvent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.PageConfig;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.impression.SearchImpressionCollectModule;
import com.ss.android.ugc.aweme.search.channelmob.ChannelLogData;
import com.ss.android.ugc.aweme.search.model.card.ISearchData;
import com.ss.android.ugc.aweme.search.utils.SearchTool;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.android.cachalot.core.model.BusinessDataItem;
import com.ss.ugc.android.cachalot.core.model.FeedStructModel;
import com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard;
import java.util.Iterator;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes15.dex */
public final class SearchImpressionCollectModule extends BaseModule {
    public final Lazy d = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 675));

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
    public final void LLLLLLLZIL(C0ZHL moduleContext) {
        KeyEvent.Callback callbackLJJIJL;
        Object next;
        Object next2;
        InterfaceC883590Yeg interfaceC883590Yeg;
        Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
        super.LLLLLLLZIL(moduleContext);
        Iterator<T> it = moduleContext.LIZLLL.LIZIZ().iterator();
        while (true) {
            callbackLJJIJL = null;
            if (it.hasNext()) {
                next = it.next();
                if (next instanceof C0Z4H) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        if (!(next instanceof C0Z4H)) {
            next = null;
        }
        C0Z4H c0z4h = (C0Z4H) next;
        if (c0z4h != null) {
            c0z4h.LJJIIZI(moduleContext.LIZJ, new AObjectS77S0200000_21(this, moduleContext, 18));
        }
        Iterator<T> it2 = moduleContext.LIZLLL.LIZIZ().iterator();
        while (true) {
            if (it2.hasNext()) {
                next2 = it2.next();
                if (next2 instanceof InterfaceC891850Ys0) {
                    break;
                }
            } else {
                next2 = null;
                break;
            }
        }
        if (!(next2 instanceof InterfaceC891850Ys0)) {
            next2 = null;
        }
        InterfaceC891850Ys0 interfaceC891850Ys0 = (InterfaceC891850Ys0) next2;
        if (interfaceC891850Ys0 != null) {
            callbackLJJIJL = interfaceC891850Ys0.LJJIJL();
        }
        if ((callbackLJJIJL instanceof InterfaceC883590Yeg) && (interfaceC883590Yeg = (InterfaceC883590Yeg) callbackLJJIJL) != null) {
            interfaceC883590Yeg.LIZIZ(new C0Z7F() { // from class: X.0Yn2
                @Override // X.C0Z7F
                public final void LIZ(RecyclerView.ViewHolder holder) {
                    Intrinsics.checkNotNullParameter(holder, "holder");
                }

                @Override // X.C0Z7F
                public final void LIZIZ(final RecyclerView.ViewHolder holder) {
                    Intrinsics.checkNotNullParameter(holder, "holder");
                    View view = holder.itemView;
                    final SearchImpressionCollectModule searchImpressionCollectModule = this.LIZ;
                    C1192970h2a.LIZ(view, new Runnable() { // from class: X.0Yn5
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            FeedStructModel model;
                            Object data;
                            ISearchData iSearchData;
                            JsonObject impressionJsonObject;
                            JSONObject jSONObject;
                            String strOptString;
                            PageConfig pageConfig;
                            String str;
                            C0Z2H c0z2h;
                            Map<String, String> mutableMap;
                            C896500YzV c896500YzV;
                            CachalotCard<?> cachalotCard;
                            BusinessDataItem businessDataItem;
                            RecyclerView.ViewHolder viewHolder = holder;
                            C888810Yn6 c888810Yn6 = null;
                            if ((viewHolder instanceof C896500YzV) && (c896500YzV = (C896500YzV) viewHolder) != null && (cachalotCard = c896500YzV.b) != null) {
                                model = cachalotCard.getModel();
                                if (model != null && (businessDataItem = model.getBusinessDataItem()) != null) {
                                    data = businessDataItem.getData();
                                }
                                if ((data instanceof ISearchData) || (iSearchData = (ISearchData) data) == null || (impressionJsonObject = iSearchData.getImpressionJsonObject()) == null) {
                                    return;
                                }
                                ChannelLogData channelLogData = iSearchData.getChannelLogData();
                                if ((channelLogData == null || (mutableMap = channelLogData.toMutableMap()) == null || (strOptString = mutableMap.get("search_id")) == null) && ((jSONObject = (JSONObject) model.store().get("logData").getData()) == null || (strOptString = jSONObject.optString("search_id")) == null)) {
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("card searchId is null: position=");
                                    sb.append(model.getIndexInParent());
                                    String strRelease = StringBuilderCache.release(sb);
                                    SearchTool.LJIILL(strRelease);
                                    SearchTool.LJIIL("SearchCommonCustomCrash", new Exception(strRelease));
                                    return;
                                }
                                C888790Yn4 c888790Yn4 = (C888790Yn4) searchImpressionCollectModule.d.getValue();
                                if (c888790Yn4 == null) {
                                    return;
                                }
                                C0ZHL c0zhlB0 = searchImpressionCollectModule.B0();
                                if (c0zhlB0 != null) {
                                    pageConfig = c0zhlB0.LJ;
                                } else {
                                    pageConfig = null;
                                }
                                if (!(pageConfig instanceof C0Z2H) || (c0z2h = (C0Z2H) pageConfig) == null || (str = c0z2h.LIZLLL) == null) {
                                    str = "";
                                }
                                C888780Yn3 c888780Yn3Zk1 = c888790Yn4.Zk1(str);
                                c888780Yn3Zk1.getClass();
                                Iterator<C888810Yn6> it3 = c888780Yn3Zk1.LIZ.iterator();
                                while (true) {
                                    if (!it3.hasNext()) {
                                        break;
                                    }
                                    C888810Yn6 next3 = it3.next();
                                    if (next3.LIZJ == impressionJsonObject) {
                                        c888810Yn6 = next3;
                                        break;
                                    }
                                }
                                C888810Yn6 c888810Yn62 = c888810Yn6;
                                if (c888810Yn62 == null) {
                                    if (c888780Yn3Zk1.LIZ.size() >= C223800mv.LIZ) {
                                        CollectionsKt__MutableCollectionsKt.removeFirstOrNull(c888780Yn3Zk1.LIZ);
                                    }
                                    c888780Yn3Zk1.LIZ.add(new C888810Yn6(SystemClock.uptimeMillis(), impressionJsonObject, strOptString));
                                    return;
                                } else if (!Intrinsics.areEqual(c888810Yn62.LIZ, strOptString)) {
                                    Lazy lazy = SearchTool.LIZ;
                                    SearchTool.LIZLLL(new Exception("SearchImpressionCollectViewModel: old.id !== id"));
                                    return;
                                } else {
                                    c888780Yn3Zk1.LIZ.remove(c888810Yn62);
                                    c888810Yn62.LIZIZ = SystemClock.uptimeMillis();
                                    c888780Yn3Zk1.LIZ.add(c888810Yn62);
                                    return;
                                }
                            }
                            model = null;
                            data = null;
                            if (data instanceof ISearchData) {
                            }
                        }
                    });
                }
            });
        }
    }
}
