package com.ss.android.ugc.aweme.im.rips.slot;

import X.C1720900um5;
import X.C1720910um6;
import X.C1720940um9;
import X.InterfaceC1720920um7;
import X.InterfaceC1728110uxi;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.FrameLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ugc.aweme.im.rips.slot.BaseSlotRipsUI;
import com.ss.android.ugc.aweme.im.zoom.ZoomUtils;
import com.ss.android.ugc.aweme.rips.BasicRipsLogic;
import com.ss.android.ugc.aweme.rips.DisplayTiming;
import com.ss.android.ugc.aweme.rips.NestedRipsLogic;
import com.ss.android.ugc.aweme.rips.NestedRipsUI;
import com.ss.android.ugc.aweme.rips.RipsUI;
import com.ss.android.ugc.aweme.rips.State;
import com.ss.android.ugc.aweme.rips.TaskPriority;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes29.dex */
public abstract class BaseSlotRipsUI<logic extends NestedRipsLogic<state>, state extends State> extends NestedRipsUI<logic, state> {
    public final Map<Integer, InterfaceC1720920um7> displayingMap;
    public final Map<Integer, List<C1720900um5>> slotMap;

    public static void android_view_ViewStub_fork_by_sceneContext_setId(ViewStub viewStub, int i) {
        viewStub.setId(i);
        SceneContextHookUtil.setViewInvokePoint(viewStub, "com.ss.android.ugc.aweme.im.rips.slot.BaseSlotRipsUI.onCreateView()");
    }

    @Override // com.ss.android.ugc.aweme.rips.NestedRipsUI, com.ss.android.ugc.aweme.rips.RipsUI, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public final Map<Integer, List<C1720900um5>> getSlotMap() {
        return this.slotMap;
    }

    public final InterfaceC1720920um7 getSlotElement(int i) {
        return this.displayingMap.get(Integer.valueOf(i));
    }

    public final void requestSlotRefresh(final InterfaceC1720920um7 slotElement) {
        Intrinsics.checkNotNullParameter(slotElement, "slotElement");
        TimonTransmit.android_view_View_post(getMyView(), new Runnable(this) { // from class: X.0um4
            public CallbackRunnable _d_p;
            public final /* synthetic */ BaseSlotRipsUI<logic, state> a;

            {
                this.a = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                Object next;
                Set<Map.Entry<Integer, List<C1720900um5>>> setEntrySet = this.a.getSlotMap().entrySet();
                InterfaceC1720920um7 interfaceC1720920um7 = slotElement;
                Iterator<T> it = setEntrySet.iterator();
                loop0: while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        Iterable iterable = (Iterable) ((Map.Entry) next).getValue();
                        if (!(iterable instanceof Collection) || !((Collection) iterable).isEmpty()) {
                            Iterator it2 = iterable.iterator();
                            while (it2.hasNext()) {
                                if (((C1720900um5) it2.next()).LIZ == interfaceC1720920um7) {
                                    break loop0;
                                }
                            }
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                Map.Entry entry = (Map.Entry) next;
                if (entry != null) {
                    this.a.refreshSlot(((Number) entry.getKey()).intValue());
                }
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onViewCreated(View myView) {
        Intrinsics.checkNotNullParameter(myView, "myView");
        super.onViewCreated(myView);
        Iterator<T> it = this.slotMap.keySet().iterator();
        while (it.hasNext()) {
            refreshSlot(((Number) it.next()).intValue());
        }
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public View onCreateView(ViewGroup parent) {
        View viewOnCreateView;
        Intrinsics.checkNotNullParameter(parent, "parent");
        Context context = (Context) getInjectionAware().LIZ(Context.class, "title_zoom_context");
        if (context == null || (viewOnCreateView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), layoutResource(), parent, false)) == null) {
            viewOnCreateView = super.onCreateView(parent);
        }
        for (Map.Entry<Integer, List<C1720900um5>> entry : this.slotMap.entrySet()) {
            int iIntValue = entry.getKey().intValue();
            List<C1720900um5> value = entry.getValue();
            ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewOnCreateView, iIntValue);
            for (C1720900um5 c1720900um5 : value) {
                C1720910um6 c1720910um6ProvideSize = c1720900um5.LIZ.provideSize();
                int iLJI = c1720910um6ProvideSize.LIZ;
                int iLJI2 = c1720910um6ProvideSize.LIZIZ;
                ViewStub viewStub = new ViewStub(viewGroup.getContext());
                android_view_ViewStub_fork_by_sceneContext_setId(viewStub, c1720900um5.LIZIZ);
                if (iLJI >= 0) {
                    Context context2 = viewGroup.getContext();
                    Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                    iLJI = ZoomUtils.LJI(context2, iLJI);
                }
                if (iLJI2 >= 0) {
                    Context context3 = viewGroup.getContext();
                    Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                    iLJI2 = ZoomUtils.LJI(context3, iLJI2);
                }
                viewGroup.addView(viewStub, new FrameLayout.LayoutParams(iLJI, iLJI2));
            }
        }
        return viewOnCreateView;
    }

    public final void refreshSlot(int i) {
        SlotView slotView;
        Object next;
        C1720900um5 c1720900um5;
        Object next2;
        InterfaceC1720920um7 interfaceC1720920um7;
        List<C1720900um5> list = this.slotMap.get(Integer.valueOf(i));
        if (list == null || (slotView = (SlotView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getMyView(), i)) == null) {
            return;
        }
        int showViewId = slotView.getShowViewId();
        int i2 = -1;
        InterfaceC1720920um7 interfaceC1720920um72 = null;
        if (showViewId == -1) {
            c1720900um5 = null;
        } else {
            Iterator<T> it = list.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (((C1720900um5) next).LIZIZ == showViewId) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            c1720900um5 = (C1720900um5) next;
        }
        Iterator<T> it2 = list.iterator();
        while (true) {
            if (it2.hasNext()) {
                next2 = it2.next();
                if (((C1720900um5) next2).LIZ.needShow()) {
                    break;
                }
            } else {
                next2 = null;
                break;
            }
        }
        C1720900um5 c1720900um52 = (C1720900um5) next2;
        if (!Intrinsics.areEqual(c1720900um52, c1720900um5)) {
            if (c1720900um5 != null && (interfaceC1720920um7 = c1720900um5.LIZ) != null) {
                interfaceC1720920um7.onHide();
            }
            if (c1720900um52 != null) {
                InterfaceC1720920um7 interfaceC1720920um73 = c1720900um52.LIZ;
                if (interfaceC1720920um73 != null) {
                    interfaceC1720920um73.onShow();
                }
                i2 = c1720900um52.LIZIZ;
            }
            slotView.setShowViewId(i2);
            Integer numValueOf = Integer.valueOf(i);
            Map<Integer, InterfaceC1720920um7> map = this.displayingMap;
            if (c1720900um52 != null) {
                interfaceC1720920um72 = c1720900um52.LIZ;
            }
            map.put(numValueOf, interfaceC1720920um72);
        }
        slotView.LIZ();
    }

    public final /* synthetic */ <S extends State, L extends BasicRipsLogic<S>, T extends RipsUI<L, S>> void bindSlot(T ui, int i) {
        Intrinsics.checkNotNullParameter(ui, "ui");
        if (ui instanceof InterfaceC1720920um7) {
            linkToParent(ui);
            int iGenerateViewId = View.generateViewId();
            InterfaceC1728110uxi ripsContext = getRipsContext();
            C1720940um9 c1720940um9 = new C1720940um9(this, iGenerateViewId);
            Intrinsics.reifiedOperationMarker(4, "T");
            Intrinsics.reifiedOperationMarker(4, "L");
            Intrinsics.reifiedOperationMarker(4, "S");
            ripsContext.LJFF(c1720940um9, ui, RipsUI.class, BasicRipsLogic.class, State.class);
            Map<Integer, List<C1720900um5>> slotMap = getSlotMap();
            Integer numValueOf = Integer.valueOf(i);
            List<C1720900um5> arrayList = slotMap.get(numValueOf);
            if (arrayList == null) {
                arrayList = new ArrayList<>();
                slotMap.put(numValueOf, arrayList);
            }
            arrayList.add(new C1720900um5((InterfaceC1720920um7) ui, iGenerateViewId));
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(ui);
        sb.append(" must implement SlotElement to bind a slot");
        throw new RuntimeException(StringBuilderCache.release(sb));
    }

    public final View createZoomedView(RipsUI<?, ?> ripsUI, ViewGroup parent, Function0<? extends View> superCreator) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        Intrinsics.checkNotNullParameter(ripsUI, "<this>");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(superCreator, "superCreator");
        Context context = (Context) ripsUI.getInjectionAware().LIZ(Context.class, "title_zoom_context");
        if (context == null || (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), ripsUI.layoutResource(), parent, false)) == null) {
            return superCreator.invoke();
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    public final /* synthetic */ <S extends State, L extends BasicRipsLogic<S>, T extends RipsUI<L, S>> void bindSlot(T ui, int i, Class<T> uiClazz, Class<L> logicClazz, Class<S> stateClazz) {
        Intrinsics.checkNotNullParameter(ui, "ui");
        Intrinsics.checkNotNullParameter(uiClazz, "uiClazz");
        Intrinsics.checkNotNullParameter(logicClazz, "logicClazz");
        Intrinsics.checkNotNullParameter(stateClazz, "stateClazz");
        if (ui instanceof InterfaceC1720920um7) {
            linkToParent(ui);
            int iGenerateViewId = View.generateViewId();
            getRipsContext().LJFF(new C1720940um9(this, iGenerateViewId), ui, uiClazz, logicClazz, stateClazz);
            Map<Integer, List<C1720900um5>> slotMap = getSlotMap();
            Integer numValueOf = Integer.valueOf(i);
            List<C1720900um5> arrayList = slotMap.get(numValueOf);
            if (arrayList == null) {
                arrayList = new ArrayList<>();
                slotMap.put(numValueOf, arrayList);
            }
            arrayList.add(new C1720900um5((InterfaceC1720920um7) ui, iGenerateViewId));
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(ui);
        sb.append(" must implement SlotElement to bind a slot");
        throw new RuntimeException(StringBuilderCache.release(sb));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseSlotRipsUI(InterfaceC1728110uxi ripsContext, boolean z, boolean z2, TaskPriority logicPriority, TaskPriority uiPriority, DisplayTiming displayTiming) {
        super(ripsContext, z, z2, logicPriority, uiPriority, displayTiming);
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        Intrinsics.checkNotNullParameter(logicPriority, "logicPriority");
        Intrinsics.checkNotNullParameter(uiPriority, "uiPriority");
        Intrinsics.checkNotNullParameter(displayTiming, "displayTiming");
        this.displayingMap = new LinkedHashMap();
        this.slotMap = new LinkedHashMap();
    }
}
