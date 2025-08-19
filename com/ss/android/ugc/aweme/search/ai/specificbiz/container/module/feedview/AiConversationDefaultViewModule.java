package com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.feedview;

import X.C0Z4V;
import X.C0Z97;
import X.C0ZHL;
import X.C1197070h9C;
import X.C1200420hEb;
import X.C1200530hEm;
import X.C1202560hI3;
import X.C1203310hJG;
import X.C1203720hJv;
import X.C1203740hJx;
import X.C857003Gj;
import X.C898510Z6o;
import X.InterfaceC1200350hEU;
import X.InterfaceC1202020hHB;
import X.InterfaceC1203470hJW;
import X.InterfaceC887880Ylb;
import Y.AObjectS164S0100000_26;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.viewmodel.AiTTSViewModel;
import com.ss.ugc.android.cachalot.core.model.FeedStructModel;
import com.ss.ugc.android.cachalot.core.model.FlatFeedModelToListHelperKt;
import com.ss.ugc.android.cachalot.core.model.RenderInfoItem;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS499S0200000_26;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.ALambdaS910S0100000_26;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes20.dex */
public final class AiConversationDefaultViewModule extends BaseModule implements InterfaceC1202020hHB {
    public final Lazy d = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 695));
    public final Lazy e = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 691));
    public final Lazy f = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 693));
    public final Lazy g = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 694));
    public final Lazy h = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 696));
    public final Lazy i = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 692));

    public final C1203740hJx I0() {
        return (C1203740hJx) this.g.getValue();
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
    public final void onDetach() {
        C1203310hJG c1203310hJG;
        super.onDetach();
        C1203740hJx c1203740hJxI0 = I0();
        if (c1203740hJxI0 != null && (c1203310hJG = c1203740hJxI0.b) != null) {
            c1203310hJG.LIZIZ = null;
            C1197070h9C.LIZIZ("/aweme/v1/search/gpt/aisearch/get_video_summary/", c1203310hJG.LIZ.LIZ.getGroupId());
            C1197070h9C.LIZIZ("/aweme/v1/search/gpt/aisearch/get_feed_rs", c1203310hJG.LIZ.LIZ.getGroupId());
            if (C0Z97.LIZIZ) {
                EventCenter.unregisterJsEventSubscriber("search_ai_feed_rs_render_end", c1203310hJG.LIZLLL);
            }
        }
    }

    @Override // X.InterfaceC1202020hHB
    public final void LJZL() {
        C1203310hJG c1203310hJG;
        InterfaceC1203470hJW interfaceC1203470hJW;
        InterfaceC887880Ylb<Object, C898510Z6o> interfaceC887880YlbLJII;
        C898510Z6o c898510Z6oH;
        List<FeedStructModel> flatList;
        JsonObject jsonObjectLIZ;
        JsonElement jsonElement;
        String asString;
        C1203740hJx c1203740hJxI0 = I0();
        if (c1203740hJxI0 != null && (c1203310hJG = c1203740hJxI0.b) != null && (interfaceC1203470hJW = c1203310hJG.LIZIZ) != null && (interfaceC887880YlbLJII = interfaceC1203470hJW.LJII()) != null && (c898510Z6oH = interfaceC887880YlbLJII.h()) != null && (flatList = c898510Z6oH.getFlatList()) != null) {
            for (FeedStructModel feedStructModel : flatList) {
                RenderInfoItem renderInfoItem = feedStructModel.getRenderInfoItem();
                if (renderInfoItem != null && (jsonObjectLIZ = renderInfoItem.LIZ()) != null && (jsonElement = jsonObjectLIZ.get("schema")) != null && (asString = jsonElement.getAsString()) != null && StringsKt__StringsKt.contains$default((CharSequence) asString, (CharSequence) C1203720hJv.LIZJ, false, 2, (Object) null)) {
                    FlatFeedModelToListHelperKt.LJIIIIZZ(c898510Z6oH).LJIILL(feedStructModel);
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
    public final void LLLLLLLZIL(C0ZHL moduleContext) {
        NextLiveData<Long> nextLiveData;
        MutableLiveData<C1202560hI3> mutableLiveData;
        Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
        super.LLLLLLLZIL(moduleContext);
        C1203740hJx c1203740hJxI0 = I0();
        C1203310hJG c1203310hJG = null;
        if (c1203740hJxI0 != null) {
            c1203310hJG = c1203740hJxI0.b;
        }
        if ((c1203310hJG instanceof C1203310hJG) && c1203310hJG != null) {
            final C0Z4V c0z4v = (C0Z4V) this.e.getValue();
            final AiTTSViewModel aiTTSViewModel = (AiTTSViewModel) this.h.getValue();
            c1203310hJG.LIZIZ = new InterfaceC1203470hJW(c0z4v, aiTTSViewModel) { // from class: X.0hJI
                public final AiTTSViewModel LIZ;
                public final C874120YAt LIZIZ;

                @Override // X.InterfaceC1203470hJW
                public final InterfaceC1204520hLD getAiTTS() {
                    AiTTSViewModel aiTTSViewModel2 = this.LIZ;
                    if (aiTTSViewModel2 != null) {
                        return aiTTSViewModel2.a;
                    }
                    return null;
                }

                @Override // X.InterfaceC1203470hJW
                public final InterfaceC1203810hK4 LIZ() {
                    Object next;
                    C874120YAt c874120YAt = this.LIZIZ;
                    Object obj = null;
                    if (c874120YAt == null) {
                        return null;
                    }
                    Iterator<T> it = c874120YAt.LIZIZ().iterator();
                    while (true) {
                        if (it.hasNext()) {
                            next = it.next();
                            if (next == null || (next instanceof InterfaceC1203810hK4)) {
                                break;
                            }
                        } else {
                            next = null;
                            break;
                        }
                    }
                    if (next instanceof InterfaceC1203810hK4) {
                        obj = next;
                    }
                    return (InterfaceC1203810hK4) obj;
                }

                @Override // X.InterfaceC1203340hJJ
                public final InterfaceC1205100hM9 LIZIZ() {
                    Object next;
                    C874120YAt c874120YAt = this.LIZIZ;
                    Object obj = null;
                    if (c874120YAt == null) {
                        return null;
                    }
                    Iterator<T> it = c874120YAt.LIZIZ().iterator();
                    while (true) {
                        if (it.hasNext()) {
                            next = it.next();
                            if (next == null || (next instanceof InterfaceC1205100hM9)) {
                                break;
                            }
                        } else {
                            next = null;
                            break;
                        }
                    }
                    if (next instanceof InterfaceC1205100hM9) {
                        obj = next;
                    }
                    return (InterfaceC1205100hM9) obj;
                }

                @Override // X.InterfaceC1203340hJJ
                public final InterfaceC1203780hK1 LJ() {
                    Object next;
                    C874120YAt c874120YAt = this.LIZIZ;
                    Object obj = null;
                    if (c874120YAt == null) {
                        return null;
                    }
                    Iterator<T> it = c874120YAt.LIZIZ().iterator();
                    while (true) {
                        if (it.hasNext()) {
                            next = it.next();
                            if (next == null || (next instanceof InterfaceC1203780hK1)) {
                                break;
                            }
                        } else {
                            next = null;
                            break;
                        }
                    }
                    if (next instanceof InterfaceC1203780hK1) {
                        obj = next;
                    }
                    return (InterfaceC1203780hK1) obj;
                }

                @Override // X.InterfaceC1203470hJW
                public final InterfaceC1200350hEU LJFF() {
                    Object next;
                    C874120YAt c874120YAt = this.LIZIZ;
                    Object obj = null;
                    if (c874120YAt == null) {
                        return null;
                    }
                    Iterator<T> it = c874120YAt.LIZIZ().iterator();
                    while (true) {
                        if (it.hasNext()) {
                            next = it.next();
                            if (next == null || (next instanceof InterfaceC1200350hEU)) {
                                break;
                            }
                        } else {
                            next = null;
                            break;
                        }
                    }
                    if (next instanceof InterfaceC1200350hEU) {
                        obj = next;
                    }
                    return (InterfaceC1200350hEU) obj;
                }

                @Override // X.InterfaceC1203340hJJ
                public final InterfaceC887880Ylb<Object, C898510Z6o> LJII() {
                    Object next;
                    C874120YAt c874120YAt = this.LIZIZ;
                    Object obj = null;
                    if (c874120YAt == null) {
                        return null;
                    }
                    Iterator<T> it = c874120YAt.LIZIZ().iterator();
                    while (true) {
                        if (it.hasNext()) {
                            next = it.next();
                            if (next == null || (next instanceof InterfaceC887880Ylb)) {
                                break;
                            }
                        } else {
                            next = null;
                            break;
                        }
                    }
                    if (next instanceof InterfaceC887880Ylb) {
                        obj = next;
                    }
                    return (InterfaceC887880Ylb) obj;
                }

                @Override // X.InterfaceC1203340hJJ
                public final InterfaceC1204180hKf LJIIL() {
                    Object next;
                    C874120YAt c874120YAt = this.LIZIZ;
                    Object obj = null;
                    if (c874120YAt == null) {
                        return null;
                    }
                    Iterator<T> it = c874120YAt.LIZIZ().iterator();
                    while (true) {
                        if (it.hasNext()) {
                            next = it.next();
                            if (next == null || (next instanceof InterfaceC1204180hKf)) {
                                break;
                            }
                        } else {
                            next = null;
                            break;
                        }
                    }
                    if (next instanceof InterfaceC1204180hKf) {
                        obj = next;
                    }
                    return (InterfaceC1204180hKf) obj;
                }

                @Override // X.InterfaceC1203340hJJ
                public final InterfaceC891850Ys0<C898510Z6o> LJIILIIL() {
                    Object next;
                    C874120YAt c874120YAt = this.LIZIZ;
                    Object obj = null;
                    if (c874120YAt == null) {
                        return null;
                    }
                    Iterator<T> it = c874120YAt.LIZIZ().iterator();
                    while (true) {
                        if (it.hasNext()) {
                            next = it.next();
                            if (next == null || (next instanceof InterfaceC891850Ys0)) {
                                break;
                            }
                        } else {
                            next = null;
                            break;
                        }
                    }
                    if (next instanceof InterfaceC891850Ys0) {
                        obj = next;
                    }
                    return (InterfaceC891850Ys0) obj;
                }

                @Override // X.InterfaceC1203340hJJ
                public final InterfaceC1197140h9J LJIILL() {
                    Object next;
                    C874120YAt c874120YAt = this.LIZIZ;
                    Object obj = null;
                    if (c874120YAt == null) {
                        return null;
                    }
                    Iterator<T> it = c874120YAt.LIZIZ().iterator();
                    while (true) {
                        if (it.hasNext()) {
                            next = it.next();
                            if (next == null || (next instanceof InterfaceC1197140h9J)) {
                                break;
                            }
                        } else {
                            next = null;
                            break;
                        }
                    }
                    if (next instanceof InterfaceC1197140h9J) {
                        obj = next;
                    }
                    return (InterfaceC1197140h9J) obj;
                }

                @Override // X.InterfaceC1203470hJW
                public final InterfaceC1204490hLA LJIILLIIL() {
                    Object next;
                    C874120YAt c874120YAt = this.LIZIZ;
                    Object obj = null;
                    if (c874120YAt == null) {
                        return null;
                    }
                    Iterator<T> it = c874120YAt.LIZIZ().iterator();
                    while (true) {
                        if (it.hasNext()) {
                            next = it.next();
                            if (next == null || (next instanceof InterfaceC1204490hLA)) {
                                break;
                            }
                        } else {
                            next = null;
                            break;
                        }
                    }
                    if (next instanceof InterfaceC1204490hLA) {
                        obj = next;
                    }
                    return (InterfaceC1204490hLA) obj;
                }

                @Override // X.InterfaceC1203340hJJ
                public final InterfaceC1194620h5F LJIJ() {
                    Object next;
                    C874120YAt c874120YAt = this.LIZIZ;
                    Object obj = null;
                    if (c874120YAt == null) {
                        return null;
                    }
                    Iterator<T> it = c874120YAt.LIZIZ().iterator();
                    while (true) {
                        if (it.hasNext()) {
                            next = it.next();
                            if (next == null || (next instanceof InterfaceC1194620h5F)) {
                                break;
                            }
                        } else {
                            next = null;
                            break;
                        }
                    }
                    if (next instanceof InterfaceC1194620h5F) {
                        obj = next;
                    }
                    return (InterfaceC1194620h5F) obj;
                }

                @Override // X.InterfaceC1203340hJJ
                public final InterfaceC1204120hKZ LJIJI() {
                    Object next;
                    C874120YAt c874120YAt = this.LIZIZ;
                    Object obj = null;
                    if (c874120YAt == null) {
                        return null;
                    }
                    Iterator<T> it = c874120YAt.LIZIZ().iterator();
                    while (true) {
                        if (it.hasNext()) {
                            next = it.next();
                            if (next == null || (next instanceof InterfaceC1204120hKZ)) {
                                break;
                            }
                        } else {
                            next = null;
                            break;
                        }
                    }
                    if (next instanceof InterfaceC1204120hKZ) {
                        obj = next;
                    }
                    return (InterfaceC1204120hKZ) obj;
                }

                {
                    C874120YAt c874120YAt;
                    this.LIZ = aiTTSViewModel;
                    if (c0z4v != null) {
                        c874120YAt = c0z4v.a;
                    } else {
                        c874120YAt = null;
                    }
                    this.LIZIZ = c874120YAt;
                }
            };
        }
        C1200530hEm c1200530hEm = (C1200530hEm) this.f.getValue();
        if (c1200530hEm != null && (mutableLiveData = c1200530hEm.a) != null) {
            mutableLiveData.observe(moduleContext.LIZIZ, new C857003Gj(new ALambdaS910S0100000_26(this, 344)));
        }
        C1203740hJx c1203740hJxI02 = I0();
        if (c1203740hJxI02 != null && (nextLiveData = c1203740hJxI02.f) != null) {
            nextLiveData.observe(moduleContext.LIZIZ, new C857003Gj(new ALambdaS499S0200000_26(this, moduleContext, 53)));
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, X.C0ZHJ
    public final void onViewCreated(View view, Bundle bundle) {
        Fragment fragment;
        C1203740hJx c1203740hJxI0;
        C1203310hJG c1203310hJG;
        InterfaceC1200350hEU interfaceC1200350hEULJFF;
        Intrinsics.checkNotNullParameter(view, "view");
        boolean zPush = SceneContextTracker.push(this, "onViewCreated", "business");
        super.onViewCreated(view, bundle);
        SceneContextTracker.pop(zPush);
        C0ZHL c0zhlB0 = B0();
        if (c0zhlB0 != null && (fragment = c0zhlB0.LIZIZ) != null && (c1203740hJxI0 = I0()) != null && (c1203310hJG = c1203740hJxI0.b) != null) {
            if (C0Z97.LIZIZ || C1200420hEb.LIZ(c1203310hJG.LIZ.LIZ.getGroupId()).length() > 0) {
                EventCenter.registerJsEventSubscriber("search_ai_feed_rs_render_end", c1203310hJG.LIZLLL);
            }
            InterfaceC1203470hJW interfaceC1203470hJW = c1203310hJG.LIZIZ;
            if (interfaceC1203470hJW != null && (interfaceC1200350hEULJFF = interfaceC1203470hJW.LJFF()) != null) {
                interfaceC1200350hEULJFF.G(fragment, new AObjectS164S0100000_26(c1203310hJG, 105));
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("rounds_rank_");
            sb.append(c1203310hJG.LIZ.LIZ.getGroupId());
            String strRelease = StringBuilderCache.release(sb);
            c1203310hJG.LIZJ.storeInt(strRelease, c1203310hJG.LIZJ.getInt(strRelease, 0) + 1);
        }
    }
}
