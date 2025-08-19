package com.ss.android.ugc.aweme.xsearch.searchlist;

import X.AbstractC2288921Ebn;
import X.C0YAO;
import X.C0YD0;
import X.C1181120gjT;
import X.C2288861Ebh;
import X.C2289011Ebw;
import X.C2290361Ee7;
import X.C2290461EeH;
import X.C2291071EfG;
import X.C617840O5b;
import X.C873970YAe;
import X.C874150YAw;
import X.InterfaceC2290431EeE;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.memoryx.StringBuilderCache;
import com.lynx.react.bridge.Dynamic;
import com.lynx.react.bridge.JavaOnlyMap;
import com.lynx.react.bridge.ReadableArray;
import com.lynx.react.bridge.ReadableMap;
import com.lynx.tasm.EventEmitter;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.LynxProp;
import com.lynx.tasm.behavior.LynxUIMethod;
import com.lynx.tasm.behavior.ui.list.AppearEventCourier;
import com.lynx.tasm.behavior.ui.list.ListEventManager;
import com.ss.android.ugc.aweme.xsearch.base.list.SearchBaseList;
import com.ss.android.ugc.aweme.xsearch.searchlist.ILynxSearchList;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS159S0110000_49;
import kotlin.jvm.internal.ALambdaS223S1100000_49;
import kotlin.jvm.internal.ALambdaS880S0100000_49;
import kotlin.jvm.internal.ALambdaS933S0100000_49;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import org.json.JSONObject;

/* loaded from: classes46.dex */
public class XSearchList extends SearchBaseList implements ILynxSearchList {
    public static final C2290361Ee7 Companion = new Object() { // from class: X.1Ee7
    };
    public final List<Function0<Unit>> afterPropsUpdateRunables;
    public boolean hasInitialScroll;
    public ReadableArray pendingCardList;
    public SearchListManager searchListManager;
    public SearchListPlayManager searchListPlayManager;
    public boolean shouldInvalidateItemDecorations;

    public final SearchListManager getSearchListManager() {
        return this.searchListManager;
    }

    public final SearchListPlayManager getSearchListPlayManager() {
        return this.searchListPlayManager;
    }

    private final SearchListManager createListManager() {
        C1181120gjT.LIZLLL("Xsearch-list-horizontal", "createListManager())");
        SearchListManager searchListManager = this.searchListManager;
        if (searchListManager != null) {
            return searchListManager;
        }
        return new SearchListManager(this);
    }

    @LynxUIMethod
    public void becomeactive() {
        SearchListManager searchListManager = this.searchListManager;
        searchListManager.getClass();
        C1181120gjT.LIZLLL("SearchListManager", "becomeactive()");
        searchListManager.LIZIZ().LIZIZ(true);
    }

    public final Lifecycle.State getCurrentLifeCycleState() {
        LifecycleOwner lifecycleOwner;
        Lifecycle lifecycle;
        ComponentCallbacks2 activity = this.mContext.getActivity();
        if (!(activity instanceof LifecycleOwner) || (lifecycleOwner = (LifecycleOwner) activity) == null || (lifecycle = lifecycleOwner.getLifecycle()) == null) {
            return null;
        }
        return lifecycle.getCurrentState();
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public JSONObject getPlatformCustomInfo() {
        C1181120gjT.LIZLLL("Xsearch-list-horizontal", "getPlatformCustomInfo()");
        this.searchListManager.getClass();
        C1181120gjT.LIZLLL("SearchListManager", "customInfo()");
        return C2291071EfG.LIZIZ("search-list-horizontal", null);
    }

    @LynxUIMethod
    public void resignactive() {
        SearchListManager searchListManager = this.searchListManager;
        searchListManager.getClass();
        C1181120gjT.LIZLLL("SearchListManager", "resignactive()");
        searchListManager.LIZIZ().LIZIZ(false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void resetData() {
        AbstractC2288921Ebn abstractC2288921Ebn;
        C0YD0 c0yd0;
        Map<Integer, Integer> map;
        this.hasInitialScroll = false;
        this.searchListManager.LIZIZ().LJIIJ = null;
        RecyclerView.Adapter adapter = ((RecyclerView) getView()).getAdapter();
        if ((adapter instanceof SearchListAdapter) && (abstractC2288921Ebn = (AbstractC2288921Ebn) adapter) != null && (c0yd0 = abstractC2288921Ebn.a.LIZ) != null && (map = c0yd0.LJIIIZ) != null) {
            ((LinkedHashMap) map).clear();
        }
    }

    @Override // com.lynx.tasm.behavior.ui.list.UIList, com.lynx.tasm.behavior.ui.UIGroup, com.lynx.tasm.behavior.ui.LynxUI, com.lynx.tasm.behavior.ui.LynxBaseUI
    public void destroy() {
        C1181120gjT.LIZLLL("Xsearch-list-horizontal", "destroy()");
        super.destroy();
        SearchListManager searchListManager = this.searchListManager;
        searchListManager.getClass();
        C1181120gjT.LIZLLL("SearchListManager", "destroy()");
        for (Disposable disposable : searchListManager.LIZ()) {
            if (!disposable.isDisposed()) {
                disposable.dispose();
            }
        }
        Iterator<InterfaceC2290431EeE> it = searchListManager.d.iterator();
        while (it.hasNext()) {
            it.next().destroy();
        }
        searchListManager.d.clear();
        searchListManager.LIZ().clear();
        searchListManager.LIZIZ().LIZ();
        C874150YAw.LIZ.remove(Integer.valueOf(hashCode()));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [android.view.View] */
    @Override // com.lynx.tasm.behavior.ui.UIGroup, com.lynx.tasm.behavior.ui.LynxUI, com.lynx.tasm.behavior.ui.LynxBaseUI
    public void initialize() {
        super.initialize();
        getView().addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: X.1Ee4
            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewAttachedToWindow(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
                this.a.getSearchListManager().LIZIZ().LJ(true);
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewDetachedFromWindow(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
                this.a.getSearchListManager().LIZIZ().LJ(false);
            }
        });
        ((RecyclerView) getView()).addOnChildAttachStateChangeListener(new RecyclerView.OnChildAttachStateChangeListener() { // from class: X.1Eci
            @Override // androidx.recyclerview.widget.RecyclerView.OnChildAttachStateChangeListener
            public final void onChildViewAttachedToWindow(View view) {
                Intrinsics.checkNotNullParameter(view, "view");
                RecyclerView.OnChildAttachStateChangeListener onChildAttachStateChangeListener = this.a.getSearchListManager().LIZIZ().LJIIIZ;
                if (onChildAttachStateChangeListener != null) {
                    onChildAttachStateChangeListener.onChildViewAttachedToWindow(view);
                }
            }

            @Override // androidx.recyclerview.widget.RecyclerView.OnChildAttachStateChangeListener
            public final void onChildViewDetachedFromWindow(View view) {
                Intrinsics.checkNotNullParameter(view, "view");
                RecyclerView.OnChildAttachStateChangeListener onChildAttachStateChangeListener = this.a.getSearchListManager().LIZIZ().LJIIIZ;
                if (onChildAttachStateChangeListener != null) {
                    onChildAttachStateChangeListener.onChildViewDetachedFromWindow(view);
                }
            }
        });
        ILynxSearchList.O1.getClass();
        setEventChangeListener(new C617840O5b(this, ILynxSearchList.Companion.LIZIZ.getValue()));
        SearchListManager horizontalManager = this.searchListManager;
        Intrinsics.checkNotNullParameter(horizontalManager, "horizontalManager");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("initAllComponentsListNeeds(");
        sb.append(horizontalManager);
        sb.append(')');
        C1181120gjT.LIZLLL("SearchListComponents", StringBuilderCache.release(sb));
        horizontalManager.LIZJ(new SearchListPlayManager(horizontalManager.LIZIZ(), horizontalManager.a));
        horizontalManager.LIZJ(new SearchListStyleManager(horizontalManager.LIZIZ(), horizontalManager.a));
        horizontalManager.LIZJ(new C2290461EeH(horizontalManager.LIZIZ(), horizontalManager.a));
        horizontalManager.LIZJ(new SearchListBounceManager(horizontalManager.LIZIZ(), horizontalManager.a));
        horizontalManager.LIZJ(new SearchListFluencyMonitor(horizontalManager.LIZIZ(), horizontalManager.a));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:23:0x006f  */
    @Override // com.ss.android.ugc.aweme.xsearch.base.list.SearchBaseList, com.lynx.tasm.behavior.ui.list.UIList, com.lynx.tasm.behavior.ui.LynxBaseUI
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onPropsUpdated() {
        /*
            Method dump skipped, instructions count: 334
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.xsearch.searchlist.XSearchList.onPropsUpdated():void");
    }

    @LynxProp(name = "card-list")
    public void cardListFromLynx(ReadableArray readableArray) {
        this.pendingCardList = readableArray;
    }

    @LynxProp(name = "android-invalidate-item-decorations")
    public final void setInvalidateItemDecorations(boolean z) {
        this.shouldInvalidateItemDecorations = z;
    }

    public final void setSearchListPlayManager(SearchListPlayManager searchListPlayManager) {
        this.searchListPlayManager = searchListPlayManager;
    }

    @Override // X.InterfaceC873960YAd
    public void tryBindSessionIdFromParent(LynxContext lynxContext) {
        C0YAO.LIZ(this, lynxContext);
    }

    private final void afterPropsUpdate(Function0<Unit> function0) {
        this.afterPropsUpdateRunables.add(function0);
    }

    @Override // com.lynx.tasm.behavior.ui.list.UIList, com.lynx.tasm.behavior.ui.LynxUI
    public /* bridge */ /* synthetic */ View createView(Context context) {
        return createView(context);
    }

    @Override // com.lynx.tasm.behavior.ui.list.UIList
    public RecyclerView createRecyclerView(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new C2288861Ebh(context, this);
    }

    @LynxProp(name = "android-anchor-ignore-item-space")
    public void setAnchorIgnoreItemSpace(boolean z) {
        afterPropsUpdate(new ALambdaS159S0110000_49(this, z, 4));
    }

    @LynxProp(name = "android-init-scroll-index-fix")
    public final void setInitScrollIndexFix(boolean z) {
        this.searchListManager.LIZIZ().LJJIJL = z;
    }

    @Override // com.lynx.tasm.behavior.ui.list.UIList, com.lynx.tasm.behavior.ui.list.AbsLynxList
    public void setInitialScrollIndex(Dynamic dynamic) {
        this.searchListManager.LIZIZ().LJJIJIIJI = ListEventManager.dynamicToInt(dynamic, 0);
    }

    @LynxProp(name = "android-inner-anchor-fix")
    public final void setInnerAnchorFix(boolean z) {
        this.searchListManager.LIZIZ().LJJIJIIJIL = z;
    }

    @LynxProp(name = "no-scroll-when-find-fail")
    public final void setNoScrollWhenFindFail(boolean z) {
        this.searchListManager.LIZIZ().LJJIJLIJ = z;
    }

    @LynxProp(name = "android-scroll-left-fix")
    public final void setScrollLeftFix(boolean z) {
        this.searchListManager.LIZIZ().LJJIJIL = z;
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void setScrollMonitorTag(String str) {
        afterPropsUpdate(new ALambdaS223S1100000_49(str, this, 8));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XSearchList(LynxContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.searchListManager = createListManager();
        this.afterPropsUpdateRunables = new ArrayList();
    }

    public SearchListAdapter getAdapter(AppearEventCourier courier) {
        Intrinsics.checkNotNullParameter(courier, "courier");
        return new SearchListAdapter(this, courier, this.searchListManager.LIZIZ());
    }

    @LynxProp(name = "anchormargin")
    public void anchorMarginFromLynx(String str) throws NumberFormatException {
        int i;
        SearchListManager searchListManager = this.searchListManager;
        searchListManager.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("anchorMarginFromLynx(");
        sb.append(str);
        sb.append(')');
        C1181120gjT.LIZLLL("SearchListManager", StringBuilderCache.release(sb));
        SearchListData searchListDataLIZIZ = searchListManager.LIZIZ();
        if (str != null) {
            i = Integer.parseInt(str);
        } else {
            i = 0;
        }
        searchListDataLIZIZ.LIZJ(i);
    }

    @LynxProp(name = "anchortype")
    public void anchorTypeFromLynx(String str) {
        SearchListManager searchListManager = this.searchListManager;
        searchListManager.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("anchorTypeFromLynx(");
        sb.append(str);
        sb.append(')');
        C1181120gjT.LIZLLL("SearchListManager", StringBuilderCache.release(sb));
        SearchListData searchListDataLIZIZ = searchListManager.LIZIZ();
        if (str == null) {
            str = "left";
        }
        searchListDataLIZIZ.LIZLLL(str);
    }

    @LynxProp(name = "bounce")
    public void bounceFromLynx(boolean z) {
        SearchListManager searchListManager = this.searchListManager;
        searchListManager.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("bounceFromLynx(");
        sb.append(z);
        sb.append(')');
        C1181120gjT.LIZLLL("SearchListManager", StringBuilderCache.release(sb));
        searchListManager.LIZIZ().LJFF(z);
    }

    @LynxUIMethod
    public void scrolltoindex(ReadableMap readableMap) {
        SearchListManager searchListManager = this.searchListManager;
        searchListManager.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("scrolltoindex(");
        sb.append(readableMap);
        sb.append(')');
        C1181120gjT.LIZLLL("SearchListManager", StringBuilderCache.release(sb));
        if (readableMap instanceof JavaOnlyMap) {
            searchListManager.LIZLLL((JavaOnlyMap) readableMap, ILynxSearchList.ScrollAnchorInfo.class, new ALambdaS933S0100000_49(searchListManager, 289));
        } else {
            searchListManager.LIZIZ().LJII(null);
        }
    }

    public void setEventChangeListener(C617840O5b c617840O5b) {
        SearchListManager searchListManager = this.searchListManager;
        searchListManager.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setEventChangeListener(");
        sb.append(c617840O5b);
        sb.append(')');
        C1181120gjT.LIZLLL("SearchListManager", StringBuilderCache.release(sb));
        searchListManager.LIZIZ().LJIJJ = c617840O5b;
    }

    @Override // X.InterfaceC873960YAd
    @LynxProp(name = "sessionid")
    public void setSessionId(String str) throws NumberFormatException {
        if (str != null && str.length() != 0) {
            resetData();
            this.searchListManager.setSessionId(str);
            C873970YAe c873970YAeLIZJ = C874150YAw.LIZJ(hashCode());
            if (c873970YAeLIZJ != null) {
                c873970YAeLIZJ.LIZIZ = "search-list-horizontal";
            }
            C873970YAe c873970YAeLIZJ2 = C874150YAw.LIZJ(hashCode());
            if (c873970YAeLIZJ2 != null) {
                int intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(str);
                if (intOrNull == null) {
                    intOrNull = -1;
                }
                c873970YAeLIZJ2.LIZJ = intOrNull;
            }
        }
    }

    @LynxProp(name = "activearea")
    public void activeAreaFromLynx(ReadableMap readableMap) {
        SearchListManager searchListManager = this.searchListManager;
        searchListManager.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("activeAreaFromLynx(");
        sb.append(readableMap);
        sb.append(')');
        C1181120gjT.LIZLLL("SearchListManager", StringBuilderCache.release(sb));
        if (!(readableMap instanceof JavaOnlyMap)) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("activeAreaFromLynx Not JavaOnlyMap! \n");
            sb2.append(readableMap);
            C1181120gjT.LIZJ("SearchListManager", StringBuilderCache.release(sb2), null);
            return;
        }
        searchListManager.LIZLLL((JavaOnlyMap) readableMap, ILynxSearchList.ActiveArea.class, new ALambdaS933S0100000_49(searchListManager, 288));
    }

    @Override // com.lynx.tasm.behavior.ui.list.UIList, com.lynx.tasm.behavior.ui.LynxUI
    public RecyclerView createView(Context context) {
        C873970YAe c873970YAeLIZJ = C874150YAw.LIZJ(hashCode());
        if (c873970YAeLIZJ != null) {
            ((LinkedHashMap) c873970YAeLIZJ.LIZ).clear();
        }
        RecyclerView recyclerViewCreateView = super.createView(context);
        recyclerViewCreateView.clearOnScrollListeners();
        this.searchListManager = createListManager();
        EventEmitter eventEmitter = getLynxContext().getEventEmitter();
        Intrinsics.checkNotNullExpressionValue(eventEmitter, "getEventEmitter(...)");
        Intrinsics.checkNotNull(recyclerViewCreateView);
        AppearEventCourier appearEventCourierLIZ = C2289011Ebw.LIZ(eventEmitter, recyclerViewCreateView, new ALambdaS880S0100000_49(this, 255));
        setAppearEventCourier(appearEventCourierLIZ);
        SearchListAdapter adapter = getAdapter(appearEventCourierLIZ);
        setAdapter(adapter);
        recyclerViewCreateView.setAdapter(adapter);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("createView(");
        sb.append(context);
        sb.append("): ");
        sb.append(recyclerViewCreateView);
        C1181120gjT.LIZLLL("Xsearch-list-horizontal", StringBuilderCache.release(sb));
        recyclerViewCreateView.setNestedScrollingEnabled(false);
        return recyclerViewCreateView;
    }

    @LynxProp(name = "horizontalstyle")
    public void horizontalStyleFromLynx(ReadableMap readableMap) {
        SearchListManager searchListManager = this.searchListManager;
        searchListManager.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("horizontalStyleFromLynx(");
        sb.append(readableMap);
        sb.append(')');
        C1181120gjT.LIZLLL("SearchListManager", StringBuilderCache.release(sb));
        if (!(readableMap instanceof JavaOnlyMap)) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("activeAreaFromLynx Not JavaOnlyMap! \n");
            sb2.append(readableMap);
            C1181120gjT.LIZJ("SearchListManager", StringBuilderCache.release(sb2), null);
            return;
        }
        searchListManager.LIZIZ().LJI((ILynxSearchList.HorizontalStyle) searchListManager.LJ((JavaOnlyMap) readableMap, ILynxSearchList.HorizontalStyle.class));
    }
}
