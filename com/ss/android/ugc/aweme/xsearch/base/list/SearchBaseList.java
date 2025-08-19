package com.ss.android.ugc.aweme.xsearch.base.list;

import X.AbstractC2288921Ebn;
import X.C0YD0;
import X.C2288951Ebq;
import X.C2288971Ebs;
import X.InterfaceC873960YAd;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.react.bridge.JavaOnlyArray;
import com.lynx.react.bridge.JavaOnlyMap;
import com.lynx.react.bridge.ReadableArray;
import com.lynx.react.bridge.ReadableMap;
import com.lynx.tasm.EventEmitter;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.ui.LynxBaseUI;
import com.lynx.tasm.behavior.ui.list.ListViewHolder;
import com.lynx.tasm.behavior.ui.list.UIList;
import com.lynx.tasm.behavior.ui.list.UIListAdapter;
import com.lynx.tasm.behavior.ui.view.AndroidView;
import com.lynx.tasm.behavior.ui.view.UIComponent;
import com.lynx.tasm.event.LynxDetailEvent;
import com.ss.android.ugc.aweme.R;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public abstract class SearchBaseList extends UIList {
    public static final C2288951Ebq Companion = new Object() { // from class: X.1Ebq
    };
    public JavaOnlyArray itemKeys;
    public JavaOnlyMap listActionInfo;
    public JavaOnlyMap listPlatformInfo;

    @Override // com.lynx.tasm.behavior.ui.list.UIList, com.lynx.tasm.behavior.ui.LynxBaseUI
    public void onPropsUpdated() {
        AbstractC2288921Ebn abstractC2288921Ebn;
        LynxContext lynxContext = getLynxContext();
        Intrinsics.checkNotNullExpressionValue(lynxContext, "getLynxContext(...)");
        if (C2288971Ebs.LIZ(lynxContext)) {
            setEnableAsyncList(true);
        }
        super.onPropsUpdated();
        if (!getAdapter().getNewArch()) {
            this.mContext.handleException(new Exception("search-list must enable new architecture"));
        }
        UIListAdapter adapter = getAdapter();
        if ((adapter instanceof AbstractC2288921Ebn) && (abstractC2288921Ebn = (AbstractC2288921Ebn) adapter) != null) {
            if (getAdapter().getNewArch()) {
                JavaOnlyMap javaOnlyMap = this.listPlatformInfo;
                if (javaOnlyMap != null) {
                    Intrinsics.checkNotNull(javaOnlyMap);
                    abstractC2288921Ebn.LLLLJI(javaOnlyMap);
                    this.listPlatformInfo = null;
                    return;
                }
                JavaOnlyMap javaOnlyMap2 = this.listActionInfo;
                if (javaOnlyMap2 == null) {
                    return;
                }
                Intrinsics.checkNotNull(javaOnlyMap2);
                ReadableArray array = javaOnlyMap2.getArray("updateAction");
                ReadableArray array2 = javaOnlyMap2.getArray("insertAction");
                ReadableArray array3 = javaOnlyMap2.getArray("removeAction");
                if (array3 != null) {
                    for (int size = array3.size() - 1; -1 < size; size--) {
                        abstractC2288921Ebn.a.LIZIZ.remove(Integer.valueOf(array3.getInt(size)));
                    }
                }
                if (array2 != null) {
                    int size2 = array2.size();
                    for (int i = 0; i < size2; i++) {
                        ReadableMap map = array2.getMap(i);
                        abstractC2288921Ebn.a.LIZIZ.add(map.getInt("position"), map.getString("item-key"));
                    }
                }
                if (array != null) {
                    int size3 = array.size();
                    for (int i2 = 0; i2 < size3; i2++) {
                        ReadableMap map2 = array.getMap(i2);
                        abstractC2288921Ebn.a.LIZIZ.set(map2.getInt("from"), map2.getString("item-key"));
                    }
                }
                this.listActionInfo = null;
                return;
            }
            JavaOnlyMap platformInfo = getPlatformInfo();
            Intrinsics.checkNotNullExpressionValue(platformInfo, "getPlatformInfo(...)");
            abstractC2288921Ebn.LLLLJI(platformInfo);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchBaseList(LynxContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.itemKeys = new JavaOnlyArray();
    }

    @Override // com.lynx.tasm.behavior.ui.list.UIList
    public void setListPlatformInfo(ReadableMap map) {
        Intrinsics.checkNotNullParameter(map, "map");
        super.setListPlatformInfo(map);
        this.listPlatformInfo = (JavaOnlyMap) map;
        this.listActionInfo = null;
        LynxContext lynxContext = getLynxContext();
        Intrinsics.checkNotNullExpressionValue(lynxContext, "getLynxContext(...)");
        C2288971Ebs.LIZIZ(false, lynxContext);
    }

    @Override // com.lynx.tasm.behavior.ui.list.UIList
    public void updateListActionInfo(ReadableMap map) {
        Intrinsics.checkNotNullParameter(map, "map");
        super.updateListActionInfo(map);
        this.listPlatformInfo = null;
        this.listActionInfo = (JavaOnlyMap) map;
        LynxContext lynxContext = getLynxContext();
        Intrinsics.checkNotNullExpressionValue(lynxContext, "getLynxContext(...)");
        C2288971Ebs.LIZIZ(true, lynxContext);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final ListViewHolder getViewHolder(UIComponent uIComponent) {
        Object parent;
        View view;
        RecyclerView.ViewHolder childViewHolder;
        Object obj = null;
        try {
            AndroidView androidView = (AndroidView) uIComponent.getView();
            if (androidView != null) {
                parent = androidView.getParent();
            } else {
                parent = null;
            }
            if (!(parent instanceof View) || (view = (View) parent) == null) {
                return null;
            }
            RecyclerView recyclerView = getRecyclerView();
            if (recyclerView != null) {
                childViewHolder = recyclerView.getChildViewHolder(view);
            } else {
                childViewHolder = null;
            }
            if (!(childViewHolder instanceof ListViewHolder)) {
                return null;
            }
            return (ListViewHolder) childViewHolder;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.xs.ba.lis.sea297", "gvhol", "java/lang/Throwable", ProfileManager.VERSION);
            Object objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
            if (!Result.m1872isFailureimpl(objCreateFailure)) {
                obj = objCreateFailure;
            }
            return (ListViewHolder) obj;
        }
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r0v6, types: [android.view.View] */
    @Override // com.lynx.tasm.behavior.ui.list.UIList, com.lynx.tasm.behavior.ui.LynxBaseUI
    public void onLayoutFinish(long j, LynxBaseUI lynxBaseUI) {
        InterfaceC873960YAd interfaceC873960YAd;
        AbstractC2288921Ebn abstractC2288921Ebn;
        C0YD0 c0yd0;
        Map<Integer, Integer> map;
        AbstractC2288921Ebn abstractC2288921Ebn2;
        super.onLayoutFinish(j, lynxBaseUI);
        LynxContext lynxContext = getLynxContext();
        Intrinsics.checkNotNullExpressionValue(lynxContext, "getLynxContext(...)");
        if (C2288971Ebs.LIZ(lynxContext) && (lynxBaseUI instanceof UIComponent)) {
            UIListAdapter adapter = getAdapter();
            if ((adapter instanceof AbstractC2288921Ebn) && (abstractC2288921Ebn2 = (AbstractC2288921Ebn) adapter) != null) {
                abstractC2288921Ebn2.LLLLIL(getViewHolder((UIComponent) lynxBaseUI));
            }
            UIComponent uIComponent = (UIComponent) lynxBaseUI;
            String itemKey = uIComponent.getItemKey();
            Object tag = uIComponent.getView().getTag(R.id.w8f);
            if ((tag instanceof InterfaceC873960YAd) && (interfaceC873960YAd = (InterfaceC873960YAd) tag) != null) {
                uIComponent.getView().setTag(R.id.w8f, null);
                UIListAdapter adapter2 = getAdapter();
                if ((adapter2 instanceof AbstractC2288921Ebn) && (abstractC2288921Ebn = (AbstractC2288921Ebn) adapter2) != null) {
                    Intrinsics.checkNotNull(itemKey);
                    Intrinsics.checkNotNullParameter(itemKey, "itemKey");
                    int iIndexOf = abstractC2288921Ebn.a.LIZIZ.indexOf(itemKey);
                    if (iIndexOf != -1 && (c0yd0 = abstractC2288921Ebn.a.LIZ) != null && (map = c0yd0.LJIIIZ) != null) {
                        Integer num = (Integer) ((LinkedHashMap) map).get(Integer.valueOf(iIndexOf));
                        if (num != null) {
                            interfaceC873960YAd.setSessionId(num.toString());
                            if (uIComponent.getChildCount() > 0) {
                                LynxBaseUI childAt = uIComponent.getChildAt(0);
                                EventEmitter eventEmitter = childAt.getLynxContext().getEventEmitter();
                                LynxDetailEvent lynxDetailEvent = new LynxDetailEvent(childAt.getSign(), "updateSessionId");
                                lynxDetailEvent.addDetail("sessionId", num.toString());
                                eventEmitter.sendCustomEvent(lynxDetailEvent);
                            }
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("onLayoutFinish: itemKey=");
                            sb.append(itemKey);
                            sb.append(", sessionId=");
                            sb.append(num);
                            sb.append(" search_element=");
                            sb.append(interfaceC873960YAd);
                            StringBuilderCache.release(sb);
                            return;
                        }
                    }
                    LynxContext lynxContext2 = this.mContext;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("Cannot find sessionid for itemKey=");
                    sb2.append(itemKey);
                    lynxContext2.handleException(new Exception(StringBuilderCache.release(sb2)));
                }
            }
        }
    }
}
