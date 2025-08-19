package com.ss.android.ugc.aweme.xsearch.searchstacklist;

import X.AbstractC2288921Ebn;
import X.C0YAO;
import X.C0YD0;
import X.C1181120gjT;
import X.C2288851Ebg;
import X.C2289011Ebw;
import X.C2290181Edp;
import X.C2290211Eds;
import X.C2290561EeR;
import X.C2291071EfG;
import X.C617840O5b;
import X.InterfaceC2290161Edn;
import X.InterfaceC2290201Edr;
import X.InterfaceC2290231Edu;
import X.InterfaceC2290241Edv;
import X.InterfaceC2290251Edw;
import X.InterfaceC2290261Edx;
import Y.AActionS96S0101000_49;
import Y.AConsumerS136S0100000_49;
import Y.AFunctionS480S0100000_49;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.memoryx.StringBuilderCache;
import com.lynx.react.bridge.Dynamic;
import com.lynx.react.bridge.JavaOnlyArray;
import com.lynx.react.bridge.JavaOnlyMap;
import com.lynx.react.bridge.ReadableMap;
import com.lynx.tasm.EventEmitter;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.LynxProp;
import com.lynx.tasm.behavior.LynxUIMethod;
import com.lynx.tasm.behavior.ui.LynxBaseUI;
import com.lynx.tasm.behavior.ui.list.AppearEventCourier;
import com.lynx.tasm.behavior.ui.list.ListViewHolder;
import com.lynx.tasm.behavior.ui.list.UIList;
import com.lynx.tasm.behavior.ui.list.UIListAdapter;
import com.lynx.tasm.behavior.ui.view.UIComponent;
import com.lynx.tasm.event.LynxDetailEvent;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.xsearch.base.list.SearchBaseList;
import com.ss.android.ugc.aweme.xsearch.searchstacklist.ILynxSearchStackList;
import io.reactivex.Flowable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.ALambdaS521S0200000_49;
import kotlin.jvm.internal.ALambdaS903S0100000_19;
import kotlin.jvm.internal.ALambdaS933S0100000_49;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes46.dex */
public final class XSearchStackList extends SearchBaseList implements ILynxSearchStackList {
    public static final C2290211Eds Companion = new Object() { // from class: X.1Eds
    };
    public C2290561EeR mAdapter;
    public AppearEventCourier mAppearEventCourier;
    public SearchStackManager searchStackManager;
    public SearchStackPlayManager searchStackPlayManager;

    @Override // com.lynx.tasm.behavior.ui.list.UIList, com.lynx.tasm.behavior.ui.list.AbsLynxList
    public void setEnableSticky(Dynamic dynamic) {
    }

    public final SearchStackManager getSearchStackManager() {
        return this.searchStackManager;
    }

    public final SearchStackPlayManager getSearchStackPlayManager() {
        return this.searchStackPlayManager;
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public JSONObject getPlatformCustomInfo() {
        this.searchStackManager.getClass();
        return C2291071EfG.LIZIZ("search-list-stack", null);
    }

    private final SearchStackManager createListManager() {
        C1181120gjT.LIZLLL("Xsearch-list-stack", "createListManager())");
        SearchStackManager searchStackManager = this.searchStackManager;
        if (searchStackManager != null) {
            return searchStackManager;
        }
        return new SearchStackManager(this);
    }

    @LynxUIMethod
    public void becomeactive() {
        C2290181Edp c2290181EdpLIZIZ = this.searchStackManager.LIZIZ();
        c2290181EdpLIZIZ.LJIIIZ = true;
        InterfaceC2290251Edw interfaceC2290251Edw = c2290181EdpLIZIZ.LJIIJ;
        if (interfaceC2290251Edw != null) {
            interfaceC2290251Edw.LIZIZ(true);
        }
    }

    @LynxUIMethod
    public void resignactive() {
        C2290181Edp c2290181EdpLIZIZ = this.searchStackManager.LIZIZ();
        c2290181EdpLIZIZ.LJIIIZ = false;
        InterfaceC2290251Edw interfaceC2290251Edw = c2290181EdpLIZIZ.LJIIJ;
        if (interfaceC2290251Edw != null) {
            interfaceC2290251Edw.LIZIZ(false);
        }
    }

    @Override // com.lynx.tasm.behavior.ui.list.UIList, com.lynx.tasm.behavior.ui.UIGroup, com.lynx.tasm.behavior.ui.LynxUI, com.lynx.tasm.behavior.ui.LynxBaseUI
    public void destroy() {
        C1181120gjT.LIZLLL("Xsearch-list-stack", "destroy()");
        super.destroy();
        SearchStackManager searchStackManager = this.searchStackManager;
        searchStackManager.getClass();
        C1181120gjT.LIZLLL("SearchStackManager", "destroy()");
        for (Disposable disposable : searchStackManager.LIZ()) {
            if (!disposable.isDisposed()) {
                disposable.dispose();
            }
        }
        Iterator<InterfaceC2290231Edu> it = searchStackManager.d.iterator();
        while (it.hasNext()) {
            it.next().destroy();
        }
        searchStackManager.d.clear();
        searchStackManager.LIZ().clear();
        searchStackManager.LIZIZ().getClass();
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [android.view.View] */
    @Override // com.lynx.tasm.behavior.ui.UIGroup, com.lynx.tasm.behavior.ui.LynxUI, com.lynx.tasm.behavior.ui.LynxBaseUI
    public void initialize() {
        super.initialize();
        getView().addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: X.1Edq
            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewAttachedToWindow(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
                this.a.getSearchStackManager().LIZIZ().LIZ(true);
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewDetachedFromWindow(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
                this.a.getSearchStackManager().LIZIZ().LIZ(false);
            }
        });
        ILynxSearchStackList.Q1.getClass();
        setEventChangeListener(new C617840O5b(this, ILynxSearchStackList.Companion.LIZIZ.getValue()));
        SearchStackManager manager = this.searchStackManager;
        Intrinsics.checkNotNullParameter(manager, "manager");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("initAllComponents(");
        sb.append(manager);
        sb.append(')');
        C1181120gjT.LIZLLL("Xsearch-list-stack", StringBuilderCache.release(sb));
        manager.d.add(new SearchStackPlayManager(manager.LIZIZ(), manager.a));
        manager.d.add(new SearchStackStyleManager(manager.LIZIZ(), manager.a));
    }

    @Override // com.ss.android.ugc.aweme.xsearch.base.list.SearchBaseList, com.lynx.tasm.behavior.ui.list.UIList, com.lynx.tasm.behavior.ui.LynxBaseUI
    public void onPropsUpdated() {
        JavaOnlyArray fullSpans;
        JavaOnlyArray stickyTopItems;
        this.mNeedUpdateLayoutManager = false;
        super.onPropsUpdated();
        C2290181Edp c2290181EdpLIZIZ = this.searchStackManager.LIZIZ();
        UIListAdapter adapter = getAdapter();
        JavaOnlyArray stickyBottomItems = null;
        if (adapter != null) {
            fullSpans = adapter.getFullSpans();
        } else {
            fullSpans = null;
        }
        InterfaceC2290201Edr interfaceC2290201Edr = c2290181EdpLIZIZ.LJIIL;
        if (interfaceC2290201Edr != null) {
            interfaceC2290201Edr.LIZIZ(fullSpans);
        }
        C2290181Edp c2290181EdpLIZIZ2 = this.searchStackManager.LIZIZ();
        UIListAdapter adapter2 = getAdapter();
        if (adapter2 != null) {
            stickyTopItems = adapter2.getStickyTopItems();
        } else {
            stickyTopItems = null;
        }
        InterfaceC2290201Edr interfaceC2290201Edr2 = c2290181EdpLIZIZ2.LJIIL;
        if (interfaceC2290201Edr2 != null) {
            interfaceC2290201Edr2.LJFF(stickyTopItems);
        }
        C2290181Edp c2290181EdpLIZIZ3 = this.searchStackManager.LIZIZ();
        UIListAdapter adapter3 = getAdapter();
        if (adapter3 != null) {
            stickyBottomItems = adapter3.getStickyBottomItems();
        }
        InterfaceC2290201Edr interfaceC2290201Edr3 = c2290181EdpLIZIZ3.LJIIL;
        if (interfaceC2290201Edr3 != null) {
            interfaceC2290201Edr3.LJI(stickyBottomItems);
        }
    }

    public final void setSearchStackPlayManager(SearchStackPlayManager searchStackPlayManager) {
        this.searchStackPlayManager = searchStackPlayManager;
    }

    @Override // X.InterfaceC873960YAd
    public void tryBindSessionIdFromParent(LynxContext lynxContext) {
        C0YAO.LIZ(this, lynxContext);
    }

    @Override // com.lynx.tasm.behavior.ui.list.UIList, com.lynx.tasm.behavior.ui.LynxUI
    public /* bridge */ /* synthetic */ View createView(Context context) {
        return createView(context);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XSearchStackList(LynxContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.searchStackManager = createListManager();
    }

    @Override // com.lynx.tasm.behavior.ui.list.UIList
    public RecyclerView createRecyclerView(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new C2288851Ebg(context, this);
    }

    @LynxProp(name = "bounce")
    public void bounceFromLynx(boolean z) {
        SearchStackManager searchStackManager = this.searchStackManager;
        searchStackManager.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("bounceFromLynx(");
        sb.append(z);
        sb.append(')');
        C1181120gjT.LIZLLL("SearchStackManager", StringBuilderCache.release(sb));
        InterfaceC2290241Edv interfaceC2290241Edv = searchStackManager.LIZIZ().LJII;
        if (interfaceC2290241Edv != null) {
            interfaceC2290241Edv.LIZ(z);
        }
    }

    @LynxProp(name = "noviceguidance")
    public void noviceGuidanceFromLynx(boolean z) {
        SearchStackManager searchStackManager = this.searchStackManager;
        searchStackManager.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("noviceGuidanceFromLynx(");
        sb.append(z);
        sb.append(')');
        C1181120gjT.LIZLLL("SearchStackManager", StringBuilderCache.release(sb));
        InterfaceC2290261Edx interfaceC2290261Edx = searchStackManager.LIZIZ().LJIIIIZZ;
        if (interfaceC2290261Edx != null) {
            interfaceC2290261Edx.LJ(z);
        }
    }

    public void setEventChangeListener(C617840O5b c617840O5b) {
        SearchStackManager searchStackManager = this.searchStackManager;
        searchStackManager.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setEventChangeListener(");
        sb.append(c617840O5b);
        sb.append(')');
        C1181120gjT.LIZLLL("SearchStackManager", StringBuilderCache.release(sb));
        searchStackManager.LIZIZ().LJIILIIL = c617840O5b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC873960YAd
    @LynxProp(name = "sessionid")
    public void setSessionId(String str) throws NumberFormatException {
        AbstractC2288921Ebn abstractC2288921Ebn;
        C0YD0 c0yd0;
        Map<Integer, Integer> map;
        if (str != null && str.length() != 0) {
            RecyclerView.Adapter adapter = ((RecyclerView) getView()).getAdapter();
            if ((adapter instanceof C2290561EeR) && (abstractC2288921Ebn = (AbstractC2288921Ebn) adapter) != null && (c0yd0 = abstractC2288921Ebn.a.LIZ) != null && (map = c0yd0.LJIIIZ) != null) {
                ((LinkedHashMap) map).clear();
            }
            this.searchStackManager.setSessionId(str);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [X.1EeR, com.lynx.tasm.behavior.ui.list.UIListAdapter] */
    @Override // com.lynx.tasm.behavior.ui.list.UIList, com.lynx.tasm.behavior.ui.LynxUI
    public RecyclerView createView(Context context) {
        RecyclerView recyclerViewCreateView = super.createView(context);
        recyclerViewCreateView.clearOnScrollListeners();
        this.searchStackManager = createListManager();
        EventEmitter eventEmitter = getLynxContext().getEventEmitter();
        Intrinsics.checkNotNullExpressionValue(eventEmitter, "getEventEmitter(...)");
        Intrinsics.checkNotNull(recyclerViewCreateView);
        AppearEventCourier appearEventCourierLIZ = C2289011Ebw.LIZ(eventEmitter, recyclerViewCreateView, null);
        this.mAppearEventCourier = appearEventCourierLIZ;
        setAppearEventCourier(appearEventCourierLIZ);
        final AppearEventCourier appearEventCourier = this.mAppearEventCourier;
        Intrinsics.checkNotNull(appearEventCourier);
        final C2290181Edp c2290181EdpLIZIZ = this.searchStackManager.LIZIZ();
        ?? r2 = new AbstractC2288921Ebn<C2290181Edp>(this, appearEventCourier, c2290181EdpLIZIZ) { // from class: X.1EeR
            public final UIList b;
            public final C2290181Edp c;

            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            public final void onViewRecycled(RecyclerView.ViewHolder holder) {
                Intrinsics.checkNotNullParameter(holder, "holder");
                super.onViewRecycled(holder);
                holder.itemView.setTag(R.id.xf2, -1);
            }

            public final void LLLLLILLIL(int i) {
                LynxContext lynxContext = this.b.getLynxContext();
                if (lynxContext != null) {
                    if (lynxContext.getContextData() == null) {
                        lynxContext.setContextData(MapsKt__MapsKt.hashMapOf(TuplesKt.to("sessionId", Integer.valueOf(i))));
                        return;
                    }
                    HashMap contextData = lynxContext.getContextData();
                    Intrinsics.checkNotNullExpressionValue(contextData, "getContextData(...)");
                    contextData.put("sessionId", Integer.valueOf(i));
                }
            }

            public final void LLLLLIL(int i) {
                int iLIZLLL;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("setChildSessionIdToComponent(");
                sb.append(i);
                sb.append(')');
                C1181120gjT.LIZLLL("SearchStackAdapter", StringBuilderCache.release(sb));
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("initChildSessionId(");
                sb2.append(i);
                sb2.append(')');
                C1181120gjT.LIZLLL("SearchStackAdapter", StringBuilderCache.release(sb2));
                int i2 = this.c.LJFF;
                C876030YIc c876030YIc = C876030YIc.LIZ;
                C0YD0 c0yd0LIZIZ = c876030YIc.LIZIZ(i2);
                if (c0yd0LIZIZ != null) {
                    Integer num = (Integer) ((LinkedHashMap) c0yd0LIZIZ.LJIIIZ).get(Integer.valueOf(i));
                    if (num != null) {
                        iLIZLLL = num.intValue();
                    } else {
                        iLIZLLL = c876030YIc.LIZLLL(new C0YD0(c0yd0LIZIZ.LIZ));
                    }
                    C0YD0 c0yd0LIZIZ2 = c876030YIc.LIZIZ(iLIZLLL);
                    if (c0yd0LIZIZ2 != null) {
                        Integer numValueOf = Integer.valueOf(i2);
                        c0yd0LIZIZ2.LJII = numValueOf;
                        C0YD0.LJIIJ(numValueOf, c0yd0LIZIZ2.LJIILIIL);
                        if (c0yd0LIZIZ2.LIZLLL == null) {
                            C0YI8 c0yi8 = ItemMobParam.LJLIL;
                            ItemMobParam itemMobParam = c0yd0LIZIZ.LIZLLL;
                            c0yi8.getClass();
                            c0yd0LIZIZ2.LIZLLL = C0YI8.LIZ(itemMobParam);
                        }
                        c0yd0LIZIZ2.LJIIJ = c0yd0LIZIZ.LJIIJ;
                        c0yd0LIZIZ2.LJIIJJI = c0yd0LIZIZ.LJIIJJI;
                        c0yd0LIZIZ2.LJIIL = i;
                        c0yd0LIZIZ2.LJIJ = Integer.valueOf(i);
                        c0yd0LIZIZ2.LJIILL = c0yd0LIZIZ.LJIILL;
                        c0yd0LIZIZ2.LJIJJLI = c0yd0LIZIZ.LJIJJLI;
                    }
                    ((ArrayList) c0yd0LIZIZ.LJIIIIZZ).add(Integer.valueOf(iLIZLLL));
                    c0yd0LIZIZ.LJIIIZ.put(Integer.valueOf(i), Integer.valueOf(iLIZLLL));
                    Integer numValueOf2 = Integer.valueOf(iLIZLLL);
                    if (numValueOf2 != null) {
                        LLLLLILLIL(numValueOf2.intValue());
                    }
                }
            }

            @Override // com.lynx.tasm.behavior.ui.list.UIListAdapter
            public final void bindViewHolderOnNewArch(ListViewHolder listViewHolder, int i) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("bindViewHolderOnNewArch(");
                sb.append(listViewHolder);
                sb.append(", ");
                sb.append(i);
                sb.append(')');
                C1181120gjT.LIZLLL("SearchStackAdapter", StringBuilderCache.release(sb));
                LLLLLIL(i);
                super.bindViewHolderOnNewArch(listViewHolder, i);
                if (listViewHolder != null) {
                    LLLLL(listViewHolder, i);
                }
            }

            @Override // com.lynx.tasm.behavior.ui.list.UIListAdapter
            public final void onBindViewHolder(ListViewHolder holder, int i) {
                Intrinsics.checkNotNullParameter(holder, "holder");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onBindViewHolder(");
                sb.append(holder);
                sb.append(", ");
                sb.append(i);
                sb.append(')');
                C1181120gjT.LIZLLL("SearchStackAdapter", StringBuilderCache.release(sb));
                LLLLLIL(i);
                super.onBindViewHolder(holder, i);
                LLLLL(holder, i);
            }

            public final void LLLLL(ListViewHolder listViewHolder, int i) {
                Object obj;
                int iIntValue;
                UIComponent uIComponent;
                HashMap contextData;
                LynxContext lynxContext = this.b.getLynxContext();
                Integer num = null;
                if (lynxContext != null && (contextData = lynxContext.getContextData()) != null) {
                    obj = contextData.get("sessionId");
                } else {
                    obj = null;
                }
                if (obj instanceof Integer) {
                    num = (Integer) obj;
                }
                if (num != null && (iIntValue = num.intValue()) != -1 && (uIComponent = listViewHolder.getUIComponent()) != null) {
                    listViewHolder.itemView.setTag(R.id.xf2, Integer.valueOf(iIntValue));
                    if (uIComponent.getChildCount() > 0) {
                        LynxBaseUI childAt = uIComponent.getChildAt(0);
                        EventEmitter eventEmitter2 = childAt.getLynxContext().getEventEmitter();
                        LynxDetailEvent lynxDetailEvent = new LynxDetailEvent(childAt.getSign(), "updateSessionId");
                        lynxDetailEvent.addDetail("sessionId", String.valueOf(iIntValue));
                        eventEmitter2.sendCustomEvent(lynxDetailEvent);
                    }
                }
                C1181120gjT.LIZLLL("SearchStackAdapter", "removeTemporarySessionId()");
                LLLLLILLIL(-1);
            }

            @Override // X.AbstractC2288921Ebn, com.lynx.tasm.behavior.ui.list.UIListAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
            public final ListViewHolder onCreateViewHolder(ViewGroup parent, int i) {
                int iLIZ;
                Intrinsics.checkNotNullParameter(parent, "parent");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onCreateViewHolder(");
                sb.append(parent);
                sb.append(", ");
                sb.append(i);
                sb.append(')');
                C1181120gjT.LIZLLL("SearchStackAdapter", StringBuilderCache.release(sb));
                ListViewHolder listViewHolderOnCreateViewHolder = super.onCreateViewHolder(parent, i);
                Intrinsics.checkNotNullExpressionValue(listViewHolderOnCreateViewHolder, "onCreateViewHolder(...)");
                ViewGroup.LayoutParams layoutParams = listViewHolderOnCreateViewHolder.itemView.getLayoutParams();
                if (layoutParams != null) {
                    layoutParams.width = -2;
                }
                ILynxSearchStackList.HorizontalStyle horizontalStyle = this.c.LIZLLL;
                if (horizontalStyle != null) {
                    iLIZ = C1102804Cx.LIZ(parent.getContext(), horizontalStyle.getPreferItemWidth());
                } else {
                    iLIZ = 400;
                }
                listViewHolderOnCreateViewHolder.setEstimatedWidth(iLIZ);
                return listViewHolderOnCreateViewHolder;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(this, appearEventCourier, c2290181EdpLIZIZ);
                Intrinsics.checkNotNullParameter(this, "list");
                Intrinsics.checkNotNullParameter(appearEventCourier, "eventManager");
                Intrinsics.checkNotNullParameter(c2290181EdpLIZIZ, "searchStackData");
                this.b = this;
                this.c = c2290181EdpLIZIZ;
            }
        };
        this.mAdapter = r2;
        setAdapter(r2);
        recyclerViewCreateView.setAdapter(this.mAdapter);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("createView(");
        sb.append(context);
        sb.append("): ");
        sb.append(recyclerViewCreateView);
        C1181120gjT.LIZLLL("Xsearch-list-stack", StringBuilderCache.release(sb));
        return recyclerViewCreateView;
    }

    @LynxProp(name = "horizontalstyle")
    public void horizontalStyleFromLynx(ReadableMap readableMap) {
        SearchStackManager searchStackManager = this.searchStackManager;
        searchStackManager.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("horizontalStyleFromLynx(");
        sb.append(readableMap);
        sb.append(')');
        C1181120gjT.LIZLLL("SearchStackManager", StringBuilderCache.release(sb));
        if (!(readableMap instanceof JavaOnlyMap)) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("activeAreaFromLynx Not JavaOnlyMap! \n");
            sb2.append(readableMap);
            C1181120gjT.LIZJ("SearchStackManager", StringBuilderCache.release(sb2), null);
            return;
        }
        C2290181Edp c2290181EdpLIZIZ = searchStackManager.LIZIZ();
        ILynxSearchStackList.HorizontalStyle horizontalStyle = (ILynxSearchStackList.HorizontalStyle) searchStackManager.LIZJ((JavaOnlyMap) readableMap, ILynxSearchStackList.HorizontalStyle.class);
        c2290181EdpLIZIZ.LIZLLL = horizontalStyle;
        InterfaceC2290161Edn interfaceC2290161Edn = c2290181EdpLIZIZ.LJ;
        if (interfaceC2290161Edn == null) {
            return;
        }
        interfaceC2290161Edn.LIZLLL(horizontalStyle);
    }

    @LynxUIMethod
    public void scrolltoindex(ReadableMap readableMap) {
        SearchStackManager searchStackManager = this.searchStackManager;
        searchStackManager.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("scrolltoindex(");
        sb.append(readableMap);
        sb.append(')');
        C1181120gjT.LIZLLL("SearchStackManager", StringBuilderCache.release(sb));
        if (readableMap instanceof JavaOnlyMap) {
            ALambdaS933S0100000_49 aLambdaS933S0100000_49 = new ALambdaS933S0100000_49(searchStackManager, 290);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("transAsync(");
            sb2.append(readableMap);
            sb2.append(", ");
            sb2.append(ILynxSearchStackList.ScrollAnchorInfo.class);
            sb2.append(", ");
            sb2.append(aLambdaS933S0100000_49);
            sb2.append(')');
            C1181120gjT.LIZLLL("SearchStackManager", StringBuilderCache.release(sb2));
            Disposable disposableLJJIJIIJI = Flowable.LJIL(readableMap).map(new AFunctionS480S0100000_49(new ALambdaS521S0200000_49(searchStackManager, (SearchStackManager) ILynxSearchStackList.ScrollAnchorInfo.class, (Class<Object>) 53), 11)).subscribeOn(Schedulers.computation()).observeOn(AndroidSchedulers.mainThread()).LJJIJIIJI(new AConsumerS136S0100000_49((Function1) new ALambdaS903S0100000_19(aLambdaS933S0100000_49, (Function1<? super Function1<? super Boolean, Boolean>, Unit>) 666), 87), new AConsumerS136S0100000_49((Function1) AFLambdaS356S0000000_4.get$arr$(627), 87), new AActionS96S0101000_49(searchStackManager.LIZ().size(), searchStackManager, 2));
            List<Disposable> listLIZ = searchStackManager.LIZ();
            Intrinsics.checkNotNull(disposableLJJIJIIJI);
            listLIZ.add(disposableLJJIJIIJI);
            return;
        }
        searchStackManager.LIZIZ().LIZIZ(null);
    }
}
