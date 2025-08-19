package com.bytedance.locallife.dito.common.lynx;

import O.O;
import X.C0XNL;
import X.C1007100cCn;
import X.C1279420jI1;
import X.C16WO;
import X.C16WQ;
import X.C1905550zZu;
import X.C1905570zZw;
import X.C1907990zdq;
import X.C1908100ze1;
import X.C1909630zgU;
import X.C1910470zhq;
import X.C1911360zjH;
import X.C1911980zkH;
import X.C1912680zlP;
import X.C1912980zlt;
import X.C1913010zlw;
import X.C1913130zm8;
import X.C1916020zqn;
import X.C1916390zrO;
import X.C1GFA;
import X.InterfaceC1905620za1;
import X.InterfaceC1906030zag;
import X.InterfaceC1912060zkP;
import X.InterfaceC1912960zlr;
import X.InterfaceC1913190zmE;
import Y.AObserverS267S0100000_37;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.bytedance.locallife.cube.api.config.CubeContext;
import com.bytedance.locallife.cube.api.i.IPoiLynxKitDelegate;
import com.bytedance.locallife.cube.api.model.CubeInternalSchemaModel;
import com.bytedance.locallife.dito.Dito;
import com.bytedance.locallife.dito.baseview.DitoStickLayout;
import com.bytedance.locallife.dito.common.lynx.AbsDitoBaseLynxView;
import com.bytedance.locallife.dito.common.model.LynxDitoModel;
import com.bytedance.locallife.dito.common.settings.DitoCommonSettings;
import com.bytedance.locallife.dito.core.BaseDitoView;
import com.bytedance.locallife.dito.core.DitoFragment;
import com.bytedance.locallife.dito.core.manager.DitoActionManager;
import com.bytedance.locallife.dito.data.ChildViewStick;
import com.bytedance.locallife.dito.data.DitoNode;
import com.bytedance.locallife.dito.data.DitoPageInfo;
import com.bytedance.locallife.dito.data.DitoStyle;
import com.bytedance.locallife.dito.host.perf.PerfStandard;
import com.bytedance.locallife.dito.model.BaseDitoModel;
import com.bytedance.locallife.dito.view.DitoStickyDragItemType;
import com.bytedance.locallife.dito.view.ListEdge;
import com.bytedance.locallife.dito.view.NestedJudgmentEdge;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import com.lynx.react.bridge.JavaOnlyMap;
import com.lynx.tasm.behavior.ui.LynxBaseUI;
import com.lynx.tasm.behavior.ui.LynxUI;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitTimerTask;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadTimer;
import com.xiaomi.mipush.sdk.Constants;
import defpackage.v2;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.TimerTask;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS562S0200000_37;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.ALambdaS868S0100000_37;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes32.dex */
public abstract class AbsDitoBaseLynxView<T extends LynxDitoModel> extends BaseDitoView<T> implements InterfaceC1912960zlr, C16WQ, JsEventSubscriber, InterfaceC1912060zkP, InterfaceC1913190zmE {
    public static NestedJudgmentEdge V;
    public final List<String> A;
    public final HashSet<String> B;
    public final Lazy C;
    public CubeInternalSchemaModel D;
    public final Lazy E;
    public final Lazy F;
    public final Lazy G;
    public RecyclerView H;
    public Boolean I;

    /* renamed from: J, reason: collision with root package name */
    public Boolean f7967J;
    public Boolean K;
    public List<C16WO> L;
    public final Lazy M;
    public C1913010zlw N;

    /* renamed from: O, reason: collision with root package name */
    public final AtomicInteger f7968O;
    public PthreadTimer P;
    public C1913130zm8 Q;
    public final boolean R;
    public final Lazy S;
    public C1912980zlt T;
    public final Lazy U;
    public final String v;
    public boolean w;
    public boolean x;
    public volatile boolean y;
    public final boolean z;

    @Override // X.C16WQ
    public final void LJIJ() {
    }

    public Map<String, Object> LJJJJLI(C1907990zdq listScrollMessage) {
        Intrinsics.checkNotNullParameter(listScrollMessage, "listScrollMessage");
        return null;
    }

    public abstract IPoiLynxKitDelegate LJJJLL();

    public void LJJLIIIJJI() {
    }

    public void LJJLIIIJJIZ() {
    }

    public Map<String, Object> getCardHideExtraParams() {
        return null;
    }

    public Map<String, Object> getCardShowExtraParams() {
        return null;
    }

    public Map<String, Object> getCompleteHideExtraParams() {
        return null;
    }

    public Map<String, Object> getCompleteShowExtraParams() {
        return null;
    }

    public abstract /* synthetic */ String getContainerID();

    public Map<String, Object> getDitoPageAppearParams() {
        return null;
    }

    public Map<String, Object> getDitoPageDisappearParams() {
        return null;
    }

    public abstract /* synthetic */ View getRealView();

    public final boolean getHasSubStick() {
        return this.y;
    }

    public List<String> getJsEventList() {
        return this.A;
    }

    public final String getLogTag() {
        return this.v;
    }

    @Override // X.C16WQ
    public final boolean LJI() {
        return getSupportNestScroll();
    }

    @Override // X.C16WQ
    public final boolean LJIIJ() {
        return getFixedNestV2ScrollError();
    }

    @Override // com.bytedance.locallife.dito.core.BaseDitoView
    public void LJJIJ() {
        super.LJJIJ();
        LJJZZIII();
    }

    @Override // X.InterfaceC1912060zkP
    public String getName() {
        return C1911980zkH.LIZ(this);
    }

    private final View getCheckCompleteShowViewTarget() {
        if (this.R) {
            return getRealView();
        }
        return this;
    }

    private final int getContentHeight() {
        return ((Number) this.S.getValue()).intValue();
    }

    private final boolean getFixedNestV2ScrollError() {
        return ((Boolean) this.G.getValue()).booleanValue();
    }

    private final Observer<C1907990zdq> getListScrollObserver() {
        return (Observer) this.C.getValue();
    }

    private final int getStatusBarHeight() {
        return ((Number) this.M.getValue()).intValue();
    }

    private final Observer<C1908100ze1> getStickStateObserver() {
        return (Observer) this.U.getValue();
    }

    private final boolean getSupportNestScroll() {
        return ((Boolean) this.F.getValue()).booleanValue();
    }

    @Override // X.C16WQ
    public View getNestedContainerView() {
        return (View) this.E.getValue();
    }

    @Override // X.C16WQ
    public String getNodeTagWhenNestedScroll() {
        T model = getModel();
        if (model != null) {
            return model.LIZIZ.LIZIZ;
        }
        return null;
    }

    public void LJJLIIIIJ() {
        String str;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onAppEnterBackground ");
        T model = getModel();
        if (model != null) {
            str = model.LIZIZ.LIZIZ;
        } else {
            str = null;
        }
        sb.append(str);
        StringBuilderCache.release(sb);
        LJJLIIIJLJLI(false, false);
    }

    public void LJJLIIIJLLLLLLLZ() {
        String str;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onPageAppear ");
        T model = getModel();
        if (model != null) {
            str = model.LIZIZ.LIZIZ;
        } else {
            str = null;
        }
        sb.append(str);
        StringBuilderCache.release(sb);
        LJJLIIIJLJLI(true, true);
    }

    public int getBottomAreaHeight() {
        int contentHeight = getContentHeight();
        DitoFragment ditoFragment = getDitoViewModel().a;
        Intrinsics.checkNotNullParameter(ditoFragment, "<this>");
        return contentHeight - ditoFragment.WV().getHeight();
    }

    @Override // X.C16WQ
    public View getNestedScrollTarget() {
        getNestedContainerView();
        RecyclerView recyclerViewLJJJJJL = LJJJJJL();
        if (recyclerViewLJJJJJL == null) {
            return LJIILL(getNestedContainerView());
        }
        return recyclerViewLJJJJJL;
    }

    @Override // com.bytedance.locallife.dito.core.BaseDitoView
    public final boolean LJJIJIIJIL() {
        View realView = getRealView();
        if (realView == null) {
            boolean z = C1910470zhq.LIZ;
            realView = (View) CollectionsKt___CollectionsKt.firstOrNull(C1910470zhq.LJ(this));
            if (realView == null) {
                return false;
            }
        }
        if (realView.getWidth() > 1 && realView.getHeight() > 1) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.locallife.dito.core.BaseDitoView
    public void LJJIL() {
        String str;
        super.LJJIL();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onBindData ");
        T model = getModel();
        if (model != null) {
            str = model.LIZIZ.LIZIZ;
        } else {
            str = null;
        }
        sb.append(str);
        StringBuilderCache.release(sb);
        Observer<C1907990zdq> listScrollObserver = getListScrollObserver();
        if (listScrollObserver != null) {
            getDitoViewModel().g.LJIJJLI().observe(this, listScrollObserver);
        }
    }

    @Override // com.bytedance.locallife.dito.core.BaseDitoView
    public void LJJJI() {
        String str;
        super.LJJJI();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onUnBindData ");
        T model = getModel();
        if (model != null) {
            str = model.LIZIZ.LIZIZ;
        } else {
            str = null;
        }
        sb.append(str);
        StringBuilderCache.release(sb);
        Observer<C1907990zdq> listScrollObserver = getListScrollObserver();
        if (listScrollObserver != null) {
            getDitoViewModel().g.LJIJJLI().removeObserver(listScrollObserver);
        }
    }

    public final RecyclerView LJJJJJL() {
        KeyEvent.Callback view;
        LynxUI lynxUI;
        if (this.H == null) {
            LynxBaseUI lynxBaseUILJJJJJ = LJJJJJ("dito_nested_scroll");
            RecyclerView recyclerView = null;
            if ((lynxBaseUILJJJJJ instanceof LynxUI) && (lynxUI = (LynxUI) lynxBaseUILJJJJJ) != null) {
                view = lynxUI.getView();
            } else {
                view = null;
            }
            if (view instanceof RecyclerView) {
                recyclerView = (RecyclerView) view;
            }
            this.H = recyclerView;
        }
        return this.H;
    }

    public final void LJJLIIIJ() {
        String str;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onCardShow ");
        T model = getModel();
        if (model != null) {
            str = model.LIZIZ.LIZIZ;
        } else {
            str = null;
        }
        sb.append(str);
        StringBuilderCache.release(sb);
        ah("onShow", getCardShowExtraParams());
        LJJZZIII();
    }

    public final void LJJLIIIJILLIZJL() {
        String str;
        this.w = false;
        this.x = false;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onCompleteHide ");
        T model = getModel();
        if (model != null) {
            str = model.LIZIZ.LIZIZ;
        } else {
            str = null;
        }
        sb.append(str);
        StringBuilderCache.release(sb);
        ah("onCompleteHide", getCompleteHideExtraParams());
        LJJLIIIJJI();
    }

    public void LJJLIIJ() {
        String str;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onPageDisappear ");
        T model = getModel();
        if (model != null) {
            str = model.LIZIZ.LIZIZ;
        } else {
            str = null;
        }
        sb.append(str);
        StringBuilderCache.release(sb);
        LJJLIIIJLJLI(true, false);
    }

    public final Activity LJJLL() {
        Context baseContext;
        ContextWrapper contextWrapper;
        Activity activity;
        Context context = getContext();
        if (!(context instanceof Activity) || (activity = (Activity) context) == null) {
            Context context2 = getContext();
            if ((context2 instanceof ContextThemeWrapper) && (contextWrapper = (ContextWrapper) context2) != null) {
                baseContext = contextWrapper.getBaseContext();
            } else {
                baseContext = null;
            }
            if (!(baseContext instanceof Activity)) {
                return null;
            }
            return (Activity) baseContext;
        }
        return activity;
    }

    public final void LJJZZI() {
        String str;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("selfCompleteHide ");
        T model = getModel();
        if (model != null) {
            str = model.LIZIZ.LIZIZ;
        } else {
            str = null;
        }
        sb.append(str);
        sb.append(" called");
        StringBuilderCache.release(sb);
        if (!this.w) {
            return;
        }
        LJJLIIIJILLIZJL();
    }

    public int getTopAreaHeight() {
        int realHeight;
        int height = getDitoViewModel().a.YV().getHeight();
        DitoStickLayout ditoStickLayoutLIZIZ = C1911360zjH.LIZIZ(getDitoViewModel().a);
        if (ditoStickLayoutLIZIZ != null) {
            realHeight = ditoStickLayoutLIZIZ.getRealHeight();
        } else {
            realHeight = 0;
        }
        return height + realHeight;
    }

    @Override // com.bytedance.locallife.dito.core.BaseDitoView
    public void onResume() {
        DitoNode ditoNode;
        super.onResume();
        T model = getModel();
        if (model != null && (ditoNode = model.LIZIZ.LIZ) != null && ditoNode.isStickNode()) {
            getDataCenter().LJLILLLLZI().observe(this, getStickStateObserver());
        }
    }

    @Override // X.C16WQ
    public final boolean LIZLLL() {
        Object objCreateFailure;
        Boolean boolLIZLLL;
        JavaOnlyMap props;
        Object obj;
        if (this.K == null) {
            try {
                LynxBaseUI lynxBaseUILJJJJJ = LJJJJJ("dito_nested_scroll");
                if (lynxBaseUILJJJJJ != null && (props = lynxBaseUILJJJJJ.getProps()) != null && (obj = props.get("android-allow-reset-to-bottom-when-fling")) != null) {
                    boolLIZLLL = C1909630zgU.LIZLLL(obj);
                } else {
                    boolLIZLLL = null;
                }
                this.K = boolLIZLLL;
                if (boolLIZLLL == null) {
                    this.K = Boolean.FALSE;
                }
                objCreateFailure = Unit.INSTANCE;
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.lo.dit.com.ly.abs12", "allowResetToBottomEdgeWhenFling", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
            if (thM1869exceptionOrNullimpl != null) {
                C1916390zrO.LIZ.e("dito_component", O.C("allowResetToBottomEdgeWhenFling异常：", thM1869exceptionOrNullimpl.getMessage()));
                this.K = Boolean.FALSE;
            }
        }
        return Intrinsics.areEqual(this.K, Boolean.TRUE);
    }

    @Override // X.C16WQ
    public final boolean LJFF() {
        Object objCreateFailure;
        Boolean boolLIZLLL;
        JavaOnlyMap props;
        Object obj;
        if (this.f7967J == null) {
            try {
                LynxBaseUI lynxBaseUILJJJJJ = LJJJJJ("dito_nested_scroll");
                if (lynxBaseUILJJJJJ != null && (props = lynxBaseUILJJJJJ.getProps()) != null && (obj = props.get("reset-to-eden-when-locate")) != null) {
                    boolLIZLLL = C1909630zgU.LIZLLL(obj);
                } else {
                    boolLIZLLL = null;
                }
                this.f7967J = boolLIZLLL;
                if (boolLIZLLL == null) {
                    this.f7967J = Boolean.FALSE;
                }
                objCreateFailure = Unit.INSTANCE;
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.lo.dit.com.ly.abs12", "neeres6tedewhloc3", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
            if (thM1869exceptionOrNullimpl != null) {
                C1916390zrO.LIZ.e("dito_component", O.C("needResetToEdenWhenLocate异常：", thM1869exceptionOrNullimpl.getMessage()));
                this.f7967J = Boolean.FALSE;
            }
        }
        return Intrinsics.areEqual(this.f7967J, Boolean.TRUE);
    }

    @Override // X.C16WQ
    public final boolean LJIILIIL() {
        Object objCreateFailure;
        Boolean boolLIZLLL;
        JavaOnlyMap props;
        Object obj;
        if (this.I == null) {
            try {
                LynxBaseUI lynxBaseUILJJJJJ = LJJJJJ("dito_nested_scroll");
                if (lynxBaseUILJJJJJ != null && (props = lynxBaseUILJJJJJ.getProps()) != null && (obj = props.get("boundary-docking-when-fling")) != null) {
                    boolLIZLLL = C1909630zgU.LIZLLL(obj);
                } else {
                    boolLIZLLL = null;
                }
                this.I = boolLIZLLL;
                if (boolLIZLLL == null) {
                    this.I = Boolean.FALSE;
                }
                objCreateFailure = Unit.INSTANCE;
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.lo.dit.com.ly.abs12", "isbou2doc1", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
            if (thM1869exceptionOrNullimpl != null) {
                C1916390zrO.LIZ.e("dito_component", O.C("isBoundaryDocking异常：", thM1869exceptionOrNullimpl.getMessage()));
                this.I = Boolean.FALSE;
            }
        }
        return Intrinsics.areEqual(this.I, Boolean.TRUE);
    }

    @Override // X.C16WQ
    public final NestedJudgmentEdge LJIILJJIL() {
        Object objCreateFailure;
        JavaOnlyMap props;
        Object obj;
        String string;
        if (V == null) {
            try {
                LynxBaseUI lynxBaseUILJJJJJ = LJJJJJ("dito_nested_scroll");
                NestedJudgmentEdge nestedJudgmentEdge = null;
                if (lynxBaseUILJJJJJ != null && (props = lynxBaseUILJJJJJ.getProps()) != null && (obj = props.get("nested-judgment-edge")) != null && (string = obj.toString()) != null) {
                    NestedJudgmentEdge[] nestedJudgmentEdgeArrValues = NestedJudgmentEdge.values();
                    int length = nestedJudgmentEdgeArrValues.length;
                    int i = 0;
                    while (true) {
                        if (i >= length) {
                            break;
                        }
                        NestedJudgmentEdge nestedJudgmentEdge2 = nestedJudgmentEdgeArrValues[i];
                        if (!StringsKt__StringsJVMKt.equals(nestedJudgmentEdge2.getEdge(), string, true)) {
                            i++;
                        } else {
                            nestedJudgmentEdge = nestedJudgmentEdge2;
                            break;
                        }
                    }
                    V = nestedJudgmentEdge;
                }
                if (V == null) {
                    V = NestedJudgmentEdge.Both;
                }
                objCreateFailure = Unit.INSTANCE;
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.lo.dit.com.ly.abs12", "nesjud1edg1", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
            if (thM1869exceptionOrNullimpl != null) {
                C1916390zrO.LIZ.e("dito_component", O.C("nestedJudgmentEdge异常：", thM1869exceptionOrNullimpl.getMessage()));
                V = NestedJudgmentEdge.Both;
            }
        }
        NestedJudgmentEdge nestedJudgmentEdge3 = V;
        if (nestedJudgmentEdge3 == null) {
            return NestedJudgmentEdge.Both;
        }
        return nestedJudgmentEdge3;
    }

    public final void LJJJJIZL() {
        InterfaceC1906030zag interfaceC1906030zag;
        if (this.f7968O.compareAndSet(1, 2)) {
            C1913010zlw c1913010zlw = this.N;
            if (c1913010zlw != null) {
                c1913010zlw.LJIIIZ = false;
                if (c1913010zlw.LIZJ > 0 && (interfaceC1906030zag = c1913010zlw.LJIIJ) != null) {
                    interfaceC1906030zag.LIZ((int) (System.currentTimeMillis() - c1913010zlw.LIZJ));
                }
            }
            postInvalidate();
            this.N = null;
            PthreadTimer pthreadTimer = this.P;
            if (pthreadTimer != null) {
                pthreadTimer.cancel();
            }
            PthreadTimer pthreadTimer2 = this.P;
            if (pthreadTimer2 != null) {
                pthreadTimer2.purge();
            }
            this.P = null;
            C1913130zm8 c1913130zm8 = this.Q;
            if (c1913130zm8 != null) {
                c1913130zm8.cancel();
            }
            this.Q = null;
        }
    }

    public final void LJJZZIII() {
        String str;
        if (!this.w && LJJL(getCheckCompleteShowViewTarget())) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("selfCompleteShow ");
            T model = getModel();
            String str2 = null;
            if (model != null) {
                str = model.LIZIZ.LIZIZ;
            } else {
                str = null;
            }
            sb.append(str);
            sb.append(" called");
            StringBuilderCache.release(sb);
            if (!this.w) {
                this.w = true;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("onCompleteShow ");
                T model2 = getModel();
                if (model2 != null) {
                    str2 = model2.LIZIZ.LIZIZ;
                }
                sb2.append(str2);
                StringBuilderCache.release(sb2);
                ah("onCompleteShow", getCompleteShowExtraParams());
                LJJLIIIJJIZ();
            }
        }
    }

    public final String getStickViewId() {
        DitoNode ditoNode;
        C1279420jI1 data;
        JsonObject jsonObject;
        JsonElement jsonElement;
        DitoNode ditoNode2;
        DitoStyle style;
        ChildViewStick childViewStick;
        DitoNode ditoNode3;
        T model = getModel();
        boolean z = false;
        if (model != null && (ditoNode3 = model.LIZIZ.LIZ) != null && ditoNode3.isChildViewStick()) {
            z = true;
        }
        if (z) {
            T model2 = getModel();
            if (model2 == null || (ditoNode2 = model2.LIZIZ.LIZ) == null || (style = ditoNode2.getStyle()) == null || (childViewStick = style.getChildViewStick()) == null) {
                return null;
            }
            return childViewStick.getStickNodeId();
        }
        T model3 = getModel();
        if (model3 == null || (ditoNode = model3.LIZIZ.LIZ) == null || (data = ditoNode.getData()) == null || (jsonObject = data.LIZ) == null || (jsonElement = jsonObject.get("stick_node_id")) == null) {
            return null;
        }
        return jsonElement.getAsString();
    }

    @Override // com.bytedance.locallife.dito.core.BaseDitoView
    public void onCreate() {
        String str;
        super.onCreate();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onCreate ");
        T model = getModel();
        if (model != null) {
            str = model.LIZIZ.LIZIZ;
        } else {
            str = null;
        }
        sb.append(str);
        StringBuilderCache.release(sb);
        Iterator<T> it = getJsEventList().iterator();
        while (it.hasNext()) {
            LJJLJLI((String) it.next(), this);
        }
        getDataCenter().LJJLIIIJLJLI().observe(this, new AObserverS267S0100000_37(this, 11));
        getDataCenter().LJJLIIIJL().observe(this, new AObserverS267S0100000_37(this, 12));
        getDataCenter().LJJJLZIJ().observe(this, new AObserverS267S0100000_37(this, 13));
    }

    @Override // com.bytedance.locallife.dito.core.BaseDitoView
    public void onDestroy() {
        String str;
        super.onDestroy();
        LJJJJIZL();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onDestroy ");
        T model = getModel();
        if (model != null) {
            str = model.LIZIZ.LIZIZ;
        } else {
            str = null;
        }
        sb.append(str);
        StringBuilderCache.release(sb);
        Iterator<T> it = getJsEventList().iterator();
        while (it.hasNext()) {
            EventCenter.unregisterJsEventSubscriber((String) it.next(), this);
        }
        Iterator<String> it2 = this.B.iterator();
        while (it2.hasNext()) {
            String actionType = it2.next();
            DitoActionManager ditoActionManager = getDitoViewModel().i;
            Intrinsics.checkNotNullExpressionValue(actionType, "actionType");
            ditoActionManager.LIZJ(actionType, this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x008b A[PHI: r2
      0x008b: PHI (r2v4 java.lang.String) = (r2v2 java.lang.String), (r2v8 java.lang.String), (r2v8 java.lang.String) binds: [B:40:0x0082, B:14:0x0027, B:16:0x002d] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.bytedance.locallife.dito.core.BaseDitoView
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public kotlin.Pair<android.view.View, android.view.ViewGroup> getStickViewPair() {
        /*
            r5 = this;
            com.bytedance.locallife.dito.model.BaseDitoModel r0 = r5.getModel()
            r4 = 0
            if (r0 == 0) goto L90
            X.0zhc r0 = r0.LIZIZ
            com.bytedance.locallife.dito.data.DitoNode r1 = r0.LIZ
            if (r1 == 0) goto L90
            boolean r0 = r1.isChildViewStick()
            if (r0 == 0) goto L5a
            com.bytedance.locallife.dito.data.DitoStyle r0 = r1.getStyle()
            if (r0 == 0) goto L58
            com.bytedance.locallife.dito.data.ChildViewStick r0 = r0.getChildViewStick()
            if (r0 == 0) goto L58
            java.lang.String r2 = r0.getStickNodeId()
        L23:
            com.bytedance.locallife.dito.data.DitoStyle r0 = r1.getStyle()
            if (r0 == 0) goto L8b
            com.bytedance.locallife.dito.data.ChildViewStick r0 = r0.getChildViewStick()
            if (r0 == 0) goto L8b
            java.lang.String r1 = r0.getStickNodeContainerId()
        L33:
            boolean r0 = X.C1912220zkf.LJIIIZ(r2)
            if (r0 == 0) goto L90
            boolean r0 = X.C1912220zkf.LJIIIZ(r1)
            if (r0 == 0) goto L90
            kotlin.Pair r3 = new kotlin.Pair
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2)
            android.view.View r2 = r5.LJJJJL(r2)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
            android.view.View r1 = r5.LJJJJL(r1)
            boolean r0 = r1 instanceof android.view.ViewGroup
            if (r0 == 0) goto L54
            r4 = r1
        L54:
            r3.<init>(r2, r4)
            return r3
        L58:
            r2 = r4
            goto L23
        L5a:
            com.bytedance.locallife.dito.model.BaseDitoModel r0 = r5.getModel()
            if (r0 == 0) goto L8d
            X.0zhc r0 = r0.LIZIZ
            com.bytedance.locallife.dito.data.DitoNode r0 = r0.LIZ
            if (r0 == 0) goto L8d
            X.0jI1 r0 = r0.getData()
            if (r0 == 0) goto L8d
            com.google.gson.JsonObject r1 = r0.LIZ
            if (r1 == 0) goto L8d
            java.lang.String r0 = "stick_node_id"
            com.google.gson.JsonElement r0 = r1.get(r0)
            if (r0 == 0) goto L89
            java.lang.String r2 = r0.getAsString()
        L7c:
            java.lang.String r0 = "stick_node_container_id"
            com.google.gson.JsonElement r0 = r1.get(r0)
            if (r0 == 0) goto L8b
            java.lang.String r1 = r0.getAsString()
            goto L33
        L89:
            r2 = r4
            goto L7c
        L8b:
            r1 = r4
            goto L33
        L8d:
            r1 = r4
            r2 = r4
            goto L33
        L90:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.locallife.dito.common.lynx.AbsDitoBaseLynxView.getStickViewPair():kotlin.Pair");
    }

    @Override // X.C16WQ
    public final List<C16WO> LJIIZILJ() {
        boolean z;
        List<String> listSplit$default;
        Object objCreateFailure;
        int code;
        Object objCreateFailure2;
        Object objCreateFailure3;
        DitoStickyDragItemType ditoStickyDragItemType;
        String str;
        boolean z2;
        JavaOnlyMap props;
        String string;
        List<C16WO> list = this.L;
        if (list != null && !list.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            List<C16WO> list2 = this.L;
            if (list2 == null) {
                this.L = new ArrayList();
            } else {
                ((ArrayList) list2).clear();
            }
            LynxBaseUI lynxBaseUILJJJJJ = LJJJJJ("dito_viscous_drag");
            if (lynxBaseUILJJJJJ != null && (props = lynxBaseUILJJJJJ.getProps()) != null && (string = props.getString("ditoViscousDragIdList")) != null) {
                listSplit$default = StringsKt__StringsKt.split$default((CharSequence) string, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null);
            } else {
                listSplit$default = null;
            }
            if (listSplit$default != null) {
                for (String str2 : listSplit$default) {
                    String string2 = StringsKt__StringsKt.trim((CharSequence) str2).toString();
                    LynxBaseUI lynxBaseUILJJJJJ2 = LJJJJJ(string2);
                    View viewLJJJJL = LJJJJL(string2);
                    if (lynxBaseUILJJJJJ2 != null && viewLJJJJL != null) {
                        try {
                            String string3 = lynxBaseUILJJJJJ2.getProps().getString("ditoViscousDragType");
                            if (string3 != null) {
                                objCreateFailure = Integer.valueOf(Integer.parseInt(string3));
                            } else {
                                objCreateFailure = null;
                            }
                            Result.m1866constructorimpl(objCreateFailure);
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.lo.dit.com.ly.abs12", "ditvis7dra2ite", "java/lang/Throwable", ProfileManager.VERSION);
                            objCreateFailure = ResultKt.createFailure(th);
                            Result.m1866constructorimpl(objCreateFailure);
                        }
                        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                        if (thM1869exceptionOrNullimpl != null) {
                            C1916390zrO c1916390zrO = C1916390zrO.LIZ;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("ditoViscousDragItems not config type:");
                            sb.append(thM1869exceptionOrNullimpl.getMessage());
                            c1916390zrO.e("dito_component", StringBuilderCache.release(sb));
                            objCreateFailure = null;
                        }
                        Integer num = (Integer) objCreateFailure;
                        if (num != null) {
                            code = num.intValue();
                        } else {
                            code = DitoStickyDragItemType.DitoStickyDragItemTypeIllegal.getCode();
                        }
                        try {
                            objCreateFailure2 = Boolean.valueOf(lynxBaseUILJJJJJ2.getProps().getBoolean("dito-android-not-reset-page-during-scroll"));
                            Result.m1866constructorimpl(objCreateFailure2);
                        } catch (Throwable th2) {
                            CatcherTrace.reportThrowable(th2, "c.b.lo.dit.com.ly.abs12", "ditvis7dra2ite", "java/lang/Throwable", ProfileManager.VERSION);
                            objCreateFailure2 = ResultKt.createFailure(th2);
                            Result.m1866constructorimpl(objCreateFailure2);
                        }
                        Throwable thM1869exceptionOrNullimpl2 = Result.m1869exceptionOrNullimpl(objCreateFailure2);
                        if (thM1869exceptionOrNullimpl2 != null) {
                            C1916390zrO c1916390zrO2 = C1916390zrO.LIZ;
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("ditoViscousDragItems not config notResetPageDuringScroll:");
                            sb2.append(thM1869exceptionOrNullimpl2.getMessage());
                            c1916390zrO2.e("dito_component", StringBuilderCache.release(sb2));
                            objCreateFailure2 = Boolean.FALSE;
                        }
                        boolean zBooleanValue = ((Boolean) objCreateFailure2).booleanValue();
                        try {
                            objCreateFailure3 = Boolean.valueOf(lynxBaseUILJJJJJ2.getProps().getBoolean("dito-android-ignore-sub-stick-height"));
                            Result.m1866constructorimpl(objCreateFailure3);
                        } catch (Throwable th3) {
                            CatcherTrace.reportThrowable(th3, "c.b.lo.dit.com.ly.abs12", "ditvis7dra2ite", "java/lang/Throwable", ProfileManager.VERSION);
                            objCreateFailure3 = ResultKt.createFailure(th3);
                            Result.m1866constructorimpl(objCreateFailure3);
                        }
                        Throwable thM1869exceptionOrNullimpl3 = Result.m1869exceptionOrNullimpl(objCreateFailure3);
                        if (thM1869exceptionOrNullimpl3 != null) {
                            C1916390zrO c1916390zrO3 = C1916390zrO.LIZ;
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("ditoViscousDragItems not config ignoreSubStickHeight:");
                            sb3.append(thM1869exceptionOrNullimpl3.getMessage());
                            c1916390zrO3.e("dito_component", StringBuilderCache.release(sb3));
                            objCreateFailure3 = Boolean.FALSE;
                        }
                        boolean zBooleanValue2 = ((Boolean) objCreateFailure3).booleanValue();
                        List<C16WO> list3 = this.L;
                        if (list3 != null) {
                            DitoStickyDragItemType.Companion.getClass();
                            DitoStickyDragItemType[] ditoStickyDragItemTypeArrValues = DitoStickyDragItemType.values();
                            int length = ditoStickyDragItemTypeArrValues.length;
                            int i = 0;
                            while (true) {
                                if (i < length) {
                                    ditoStickyDragItemType = ditoStickyDragItemTypeArrValues[i];
                                    if (ditoStickyDragItemType.getCode() == code) {
                                        z2 = true;
                                    } else {
                                        z2 = false;
                                    }
                                    if (z2) {
                                        break;
                                    }
                                    i++;
                                } else {
                                    ditoStickyDragItemType = null;
                                    break;
                                }
                            }
                            if (ditoStickyDragItemType == null) {
                                ditoStickyDragItemType = DitoStickyDragItemType.DitoStickyDragItemTypeIllegal;
                            }
                            WeakReference weakReference = new WeakReference(viewLJJJJL);
                            Boolean boolValueOf = Boolean.valueOf(zBooleanValue);
                            Boolean boolValueOf2 = Boolean.valueOf(zBooleanValue2);
                            T model = getModel();
                            if (model != null) {
                                str = model.LIZIZ.LIZIZ;
                            } else {
                                str = null;
                            }
                            ((ArrayList) list3).add(new C16WO(ditoStickyDragItemType, weakReference, boolValueOf, boolValueOf2, str, 4));
                        }
                    } else {
                        C1916390zrO c1916390zrO4 = C1916390zrO.LIZ;
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("no find sticky drag item:");
                        sb4.append(str2);
                        sb4.append(',');
                        sb4.append(lynxBaseUILJJJJJ2);
                        sb4.append(',');
                        sb4.append(viewLJJJJL);
                        c1916390zrO4.e("dito_component", StringBuilderCache.release(sb4));
                    }
                }
            }
        }
        return this.L;
    }

    public final void setHasSubStick(boolean z) {
        this.y = z;
    }

    @Override // X.C16WQ
    public final RecyclerView LJIILL(View view) {
        return C1007100cCn.LIZ(this, view);
    }

    @Override // com.bytedance.locallife.dito.core.BaseDitoView
    public final void LJJIIZ(boolean z) {
        super.LJJIIZ(z);
        LJJJJIZL();
    }

    @Override // com.bytedance.locallife.dito.core.BaseDitoView
    public void LJJJIL(int i) {
        super.LJJJIL(i);
        LJJZ(i);
    }

    public void LJJJLIIL(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        IPoiLynxKitDelegate iPoiLynxKitDelegateLJJJLL = LJJJLL();
        if (iPoiLynxKitDelegateLJJJLL != null) {
            iPoiLynxKitDelegateLJJJLL.layoutLynxUI(id);
        }
    }

    public void LJJJLZIJ(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        IPoiLynxKitDelegate iPoiLynxKitDelegateLJJJLL = LJJJLL();
        if (iPoiLynxKitDelegateLJJJLL != null) {
            iPoiLynxKitDelegateLJJJLL.measureLynxUI(id);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.dispatchDraw(canvas);
        C1913010zlw c1913010zlw = this.N;
        if (c1913010zlw != null) {
            c1913010zlw.LJ(canvas);
        }
    }

    @Override // X.InterfaceC1913190zmE
    public final void LIZ(C1916020zqn ditoComponentTimingInfo) {
        String strLIZIZ;
        CubeContext cubeContext;
        Intrinsics.checkNotNullParameter(ditoComponentTimingInfo, "ditoComponentTimingInfo");
        IPoiLynxKitDelegate iPoiLynxKitDelegateLJJJLL = LJJJLL();
        if (iPoiLynxKitDelegateLJJJLL == null || (cubeContext = iPoiLynxKitDelegateLJJJLL.getCubeContext()) == null || (strLIZIZ = cubeContext.LIZIZ(true)) == null) {
            strLIZIZ = GeckoXAdapter.INVALID_BUCKET_ID;
        }
        ditoComponentTimingInfo.LIZLLL(strLIZIZ);
    }

    @Override // com.bytedance.locallife.dito.core.BaseDitoView
    public final void LJJIIZI(MotionEvent ev) {
        IPoiLynxKitDelegate iPoiLynxKitDelegateLJJJLL;
        Intrinsics.checkNotNullParameter(ev, "ev");
        String stickViewId = getStickViewId();
        if (stickViewId != null && (iPoiLynxKitDelegateLJJJLL = LJJJLL()) != null) {
            iPoiLynxKitDelegateLJJJLL.hitTestV2(stickViewId, ev);
        }
    }

    public LynxBaseUI LJJJJJ(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        IPoiLynxKitDelegate iPoiLynxKitDelegateLJJJLL = LJJJLL();
        if (iPoiLynxKitDelegateLJJJLL != null) {
            return iPoiLynxKitDelegateLJJJLL.findLynxUIById(id);
        }
        return null;
    }

    public View LJJJJL(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        IPoiLynxKitDelegate iPoiLynxKitDelegateLJJJLL = LJJJLL();
        if (iPoiLynxKitDelegateLJJJLL != null) {
            return iPoiLynxKitDelegateLJJJLL.findViewByIdSelector(id);
        }
        return null;
    }

    public final boolean LJJJJZI(String str) {
        Intrinsics.checkNotNullParameter(str, "str");
        return StringsKt__StringsKt.contains$default((CharSequence) LJLIIL(""), (CharSequence) str, false, 2, (Object) null);
    }

    public boolean LJJJZ(View view) {
        if (view == null) {
            return false;
        }
        return !LJLILLLLZI(view, getTopAreaHeight(), getBottomAreaHeight(), false);
    }

    public boolean LJJL(View view) {
        if (view == null) {
            return false;
        }
        return LJLILLLLZI(view, getTopAreaHeight(), getBottomAreaHeight(), true);
    }

    public boolean LJJLI(C1907990zdq message) {
        DitoNode ditoNode;
        Intrinsics.checkNotNullParameter(message, "message");
        T model = getModel();
        if (model == null || (ditoNode = model.LIZIZ.LIZ) == null || !ditoNode.getReceivePageScroll()) {
            return false;
        }
        return true;
    }

    public String LJLIIL(String defaultUrl) {
        Intrinsics.checkNotNullParameter(defaultUrl, "defaultUrl");
        T model = getModel();
        if (model != null) {
            return LynxDitoModel.LJIIJJI(model);
        }
        return defaultUrl;
    }

    public static CubeInternalSchemaModel LJJJJLL(AbsDitoBaseLynxView absDitoBaseLynxView) {
        absDitoBaseLynxView.getClass();
        String strLJLIIL = absDitoBaseLynxView.LJLIIL("");
        CubeInternalSchemaModel cubeInternalSchemaModel = absDitoBaseLynxView.D;
        if (cubeInternalSchemaModel != null && Intrinsics.areEqual(cubeInternalSchemaModel.originSchema, strLJLIIL)) {
            return cubeInternalSchemaModel;
        }
        C1GFA c1gfa = C1GFA.LIZ;
        long jCurrentTimeMillis = System.currentTimeMillis();
        c1gfa.getClass();
        CubeInternalSchemaModel cubeInternalSchemaModelLIZLLL = C1GFA.LIZLLL(jCurrentTimeMillis, strLJLIIL);
        absDitoBaseLynxView.D = cubeInternalSchemaModelLIZLLL;
        return cubeInternalSchemaModelLIZLLL;
    }

    public final void LJJLIL(C1907990zdq c1907990zdq) {
        String str;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onScrollChange ");
        T model = getModel();
        if (model != null) {
            str = model.LIZIZ.LIZIZ;
        } else {
            str = null;
        }
        sb.append(str);
        StringBuilderCache.release(sb);
        if (LJJLI(c1907990zdq)) {
            LJL(c1907990zdq);
        }
        LJJZZIII();
        if (this.w && LJJJZ(getCheckCompleteShowViewTarget())) {
            LJJZZI();
        }
    }

    public final void LJJZ(int i) {
        View realView;
        if (!this.x && (realView = getRealView()) != null && LJLILLLLZI(realView, getTopAreaHeight(), getBottomAreaHeight(), false)) {
            this.x = true;
            if (i <= 0) {
                Rect rect = new Rect();
                View realView2 = getRealView();
                if (realView2 != null) {
                    realView2.getGlobalVisibleRect(rect);
                }
                rect.height();
                LJJLIIIJ();
                return;
            }
            LJJLIIIJ();
        }
    }

    public void LJL(C1907990zdq listScrollMessage) {
        String str;
        Intrinsics.checkNotNullParameter(listScrollMessage, "listScrollMessage");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("send scroll event ");
        T model = getModel();
        if (model != null) {
            str = model.LIZIZ.LIZIZ;
        } else {
            str = null;
        }
        sb.append(str);
        StringBuilderCache.release(sb);
        Map<String, ? extends Object> mapLJ = C1909630zgU.LJ(listScrollMessage, this.z);
        Map<String, Object> mapLJJJJLI = LJJJJLI(listScrollMessage);
        if (mapLJJJJLI != null) {
            mapLJ.putAll(mapLJJJJLI);
        }
        ah("poi_d_event_scroll", mapLJ);
    }

    @Override // com.bytedance.locallife.dito.core.BaseDitoView, com.bytedance.locallife.dito.baseview.RoundFrameLayout, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.lo.dit.com.ly.abs12", "com_bytedance_locallife_dito_common_lynx_AbsDitoBaseLynxView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:24:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00d3  */
    @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onReceiveJsEvent(com.bytedance.ies.xbridge.event.Js2NativeEvent r15) {
        /*
            Method dump skipped, instructions count: 730
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.locallife.dito.common.lynx.AbsDitoBaseLynxView.onReceiveJsEvent(com.bytedance.ies.xbridge.event.Js2NativeEvent):void");
    }

    public final void LJJLJLI(String eventName, JsEventSubscriber jsEventSubscriber) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(jsEventSubscriber, "jsEventSubscriber");
        EventCenter.registerJsEventSubscriber(eventName, jsEventSubscriber);
    }

    public final void LJLIL(String eventName, JsEventSubscriber jsEventSubscriber) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(jsEventSubscriber, "jsEventSubscriber");
        EventCenter.unregisterJsEventSubscriber(eventName, jsEventSubscriber);
    }

    public void LJJJJZ(String id, MotionEvent ev) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(ev, "ev");
        IPoiLynxKitDelegate iPoiLynxKitDelegateLJJJLL = LJJJLL();
        if (iPoiLynxKitDelegateLJJJLL != null) {
            iPoiLynxKitDelegateLJJJLL.hitTest(id, ev);
        }
    }

    public static boolean LJJLJ(CubeInternalSchemaModel cubeInternalSchemaModel, String queryKey) {
        Object objCreateFailure;
        String string;
        Intrinsics.checkNotNullParameter(queryKey, "queryKey");
        try {
            String queryParameter = cubeInternalSchemaModel.schemaUri.getQueryParameter(queryKey);
            if (queryParameter != null) {
                string = StringsKt__StringsKt.trim((CharSequence) queryParameter).toString();
            } else {
                string = null;
            }
            objCreateFailure = Boolean.valueOf(Intrinsics.areEqual(string, ProfileManager.VERSION));
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.lo.dit.com.ly.abs12", "qvafsc", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
            objCreateFailure = Boolean.FALSE;
        }
        return ((Boolean) objCreateFailure).booleanValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0052  */
    @Override // X.InterfaceC1912060zkP
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJJIFFI(com.bytedance.locallife.dito.core.viewmodel.DitoViewModel r7, X.C1911960zkF r8) {
        /*
            r6 = this;
            java.lang.String r0 = "viewModel"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.lang.String r0 = "ditoAction"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            java.lang.String r4 = r8.LJFF
            r5 = 0
            if (r4 == 0) goto L52
            r0 = 3
            kotlin.Pair[] r2 = new kotlin.Pair[r0]
            java.lang.String r0 = "action_type"
            kotlin.Pair r0 = kotlin.TuplesKt.to(r0, r4)
            r2[r5] = r0
            java.util.Map<java.lang.String, java.lang.Object> r1 = r8.LJII
            java.lang.String r0 = "action_params"
            kotlin.Pair r1 = kotlin.TuplesKt.to(r0, r1)
            r0 = 1
            r2[r0] = r1
            java.util.Map<java.lang.String, java.lang.Object> r1 = r8.LJI
            java.lang.String r0 = "action_dito_params"
            kotlin.Pair r1 = kotlin.TuplesKt.to(r0, r1)
            r0 = 2
            r2[r0] = r1
            java.util.Map r0 = kotlin.collections.MapsKt.mutableMapOf(r2)
            r6.ah(r4, r0)
            X.0zrO r3 = X.C1916390zrO.LIZ
            java.lang.String r2 = r6.v
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "==>onJsbSubscribeAction handleAction callback:"
            r1.append(r0)
            r1.append(r4)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r3.d(r2, r0)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            if (r0 != 0) goto L5b
        L52:
            X.0zrO r2 = X.C1916390zrO.LIZ
            java.lang.String r1 = r6.v
            java.lang.String r0 = "==>onJsbSubscribeAction handleAction callback no actionType"
            r2.e(r1, r0)
        L5b:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.locallife.dito.common.lynx.AbsDitoBaseLynxView.LJJIFFI(com.bytedance.locallife.dito.core.viewmodel.DitoViewModel, X.0zkF):boolean");
    }

    public final void LJJLIIIJLJLI(boolean z, boolean z2) {
        String sessionId;
        String str;
        String str2;
        if (z) {
            if (z2) {
                LJJZZIII();
                LJJZ(-1);
            } else {
                LJJZZI();
            }
        }
        Pair[] pairArr = new Pair[3];
        DitoPageInfo ditoPageInfo = getDitoViewModel().f;
        if (ditoPageInfo != null) {
            sessionId = ditoPageInfo.getSessionId();
        } else {
            sessionId = null;
        }
        pairArr[0] = TuplesKt.to("session_id", sessionId);
        if (z2) {
            str = "onAppear";
        } else {
            str = "onDisappear";
        }
        pairArr[1] = TuplesKt.to("event", str);
        if (z) {
            str2 = "page_lifecycle";
        } else {
            str2 = "app_lifecycle";
        }
        pairArr[2] = TuplesKt.to("type", str2);
        Map<String, ? extends Object> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
        if (z2) {
            Map<String, Object> ditoPageAppearParams = getDitoPageAppearParams();
            if (ditoPageAppearParams != null) {
                mapMutableMapOf.putAll(ditoPageAppearParams);
            }
        } else {
            Map<String, Object> ditoPageDisappearParams = getDitoPageDisappearParams();
            if (ditoPageDisappearParams != null) {
                mapMutableMapOf.putAll(ditoPageDisappearParams);
            }
        }
        ah("dito_lifecycle_event", mapMutableMapOf);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [X.0zm8, java.util.TimerTask] */
    @Override // com.bytedance.locallife.dito.core.BaseDitoView
    public final void LJJJ(int i, int i2) {
        String asString;
        DitoNode ditoNode;
        C1279420jI1 data;
        JsonObject jsonObject;
        JsonPrimitive asJsonPrimitive;
        super.LJJJ(i, i2);
        T model = getModel();
        if (model != null && (ditoNode = model.LIZIZ.LIZ) != null && (data = ditoNode.getData()) != null && (jsonObject = data.LIZ) != null && (asJsonPrimitive = jsonObject.getAsJsonPrimitive("skeleton_data")) != null) {
            asString = asJsonPrimitive.getAsString();
        } else {
            asString = null;
        }
        int iLIZIZ = 0;
        if (this.f7968O.compareAndSet(0, 1)) {
            this.P = new PthreadTimer("AbsDitoBaseLynxView");
            ?? r3 = new TransmitTimerTask(this) { // from class: X.0zm8
                public CallbackRunnable _d_p;
                public final /* synthetic */ AbsDitoBaseLynxView<T> b;

                @Override // java.util.TimerTask, java.lang.Runnable
                public final void run() {
                    try {
                        StackCarrier.replay(this);
                        this.b.LJJIIZ(true);
                    } finally {
                        StackCarrier.restore(this);
                    }
                }

                {
                    this.b = this;
                }
            };
            this.Q = r3;
            PthreadTimer pthreadTimer = this.P;
            if (pthreadTimer != 0) {
                pthreadTimer.schedule((TimerTask) r3, PageSessionHandleDelay.DEFAULT);
            }
            Dito dito = Dito.LIZ;
            InterfaceC1905620za1 interfaceC1905620za1LJIIIIZZ = C1912680zlP.LJIIIIZZ();
            if (interfaceC1905620za1LJIIIIZZ != null) {
                iLIZIZ = ((C1905570zZw) interfaceC1905620za1LJIIIIZZ).LIZIZ(PerfStandard.MEDIUM);
            }
            int i3 = C1905550zZu.LIZ;
            int iLIZ = C1905550zZu.LIZ(getContext());
            if (iLIZIZ > 0 && iLIZ >= iLIZIZ && !TextUtils.isEmpty(asString)) {
                Context context = getContext();
                Intrinsics.checkNotNullExpressionValue(context, "context");
                Intrinsics.checkNotNull(asString);
                C1913010zlw c1913010zlw = new C1913010zlw(context, asString);
                this.N = c1913010zlw;
                c1913010zlw.LJIIJ = new InterfaceC1906030zag(this) { // from class: X.0ztH
                    public final /* synthetic */ AbsDitoBaseLynxView<T> LIZ;

                    {
                        this.LIZ = this;
                    }

                    @Override // X.InterfaceC1906030zag
                    public final void LIZ(int i4) {
                        CubeInternalSchemaModel cubeInternalSchemaModelLJJJJLL = AbsDitoBaseLynxView.LJJJJLL(this.LIZ);
                        Dito dito2 = Dito.LIZ;
                        InterfaceC1293750jf8 interfaceC1293750jf8LJII = C1912680zlP.LJII();
                        if (interfaceC1293750jf8LJII != null) {
                            C1909230zfq c1909230zfq = new C1909230zfq();
                            c1909230zfq.LJ("channel_name", cubeInternalSchemaModelLJJJJLL.getLynxChannel());
                            c1909230zfq.LJ("bundle_name", cubeInternalSchemaModelLJJJJLL.getLynxBundle());
                            c1909230zfq.LJ("enter_method", "disappear");
                            c1909230zfq.LIZ(i4, "appear_duration");
                            Map<String, String> map = c1909230zfq.LIZ;
                            Intrinsics.checkNotNullExpressionValue(map, "newBuilder()\n           …               .builder()");
                            ((C1906390zbG) interfaceC1293750jf8LJII).LIZIZ("poi_skeleton_view", map);
                        }
                    }

                    @Override // X.InterfaceC1906030zag
                    public final void LIZIZ(int i4) {
                        CubeInternalSchemaModel cubeInternalSchemaModelLJJJJLL = AbsDitoBaseLynxView.LJJJJLL(this.LIZ);
                        Dito dito2 = Dito.LIZ;
                        InterfaceC1293750jf8 interfaceC1293750jf8LJII = C1912680zlP.LJII();
                        if (interfaceC1293750jf8LJII != null) {
                            C1909230zfq c1909230zfq = new C1909230zfq();
                            c1909230zfq.LJ("channel_name", cubeInternalSchemaModelLJJJJLL.getLynxChannel());
                            c1909230zfq.LJ("bundle_name", cubeInternalSchemaModelLJJJJLL.getLynxBundle());
                            c1909230zfq.LJ("enter_method", "appear");
                            c1909230zfq.LIZ(i4, "parse_duration");
                            Map<String, String> map = c1909230zfq.LIZ;
                            Intrinsics.checkNotNullExpressionValue(map, "newBuilder()\n           …               .builder()");
                            ((C1906390zbG) interfaceC1293750jf8LJII).LIZIZ("poi_skeleton_view", map);
                        }
                    }

                    @Override // X.InterfaceC1906030zag
                    public final void onFail(String failReason, String str) {
                        Intrinsics.checkNotNullParameter(failReason, "failReason");
                        CubeInternalSchemaModel cubeInternalSchemaModelLJJJJLL = AbsDitoBaseLynxView.LJJJJLL(this.LIZ);
                        Dito dito2 = Dito.LIZ;
                        InterfaceC1293750jf8 interfaceC1293750jf8LJII = C1912680zlP.LJII();
                        if (interfaceC1293750jf8LJII != null) {
                            C1909230zfq c1909230zfq = new C1909230zfq();
                            c1909230zfq.LJ("channel_name", cubeInternalSchemaModelLJJJJLL.getLynxChannel());
                            c1909230zfq.LJ("bundle_name", cubeInternalSchemaModelLJJJJLL.getLynxBundle());
                            c1909230zfq.LJ("enter_method", "error");
                            c1909230zfq.LJ("error_description", failReason);
                            c1909230zfq.LJ("exception_msg", str);
                            Map<String, String> map = c1909230zfq.LIZ;
                            Intrinsics.checkNotNullExpressionValue(map, "newBuilder()\n           …               .builder()");
                            ((C1906390zbG) interfaceC1293750jf8LJII).LIZIZ("poi_skeleton_view", map);
                        }
                    }
                };
                invalidate();
            }
        }
    }

    @Override // X.C16WQ
    public final void LJJI(RecyclerView rv, ListEdge listEdge, int i) {
        String str;
        Intrinsics.checkNotNullParameter(rv, "rv");
        Intrinsics.checkNotNullParameter(listEdge, "listEdge");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("containerID", getContainerID());
        BaseDitoModel model = getModel();
        if (model != null) {
            str = model.LIZIZ.LIZIZ;
        } else {
            str = null;
        }
        linkedHashMap.put("nodeTag", str);
        linkedHashMap.put("edge", listEdge.getEdge());
        linkedHashMap.put("position", Integer.valueOf(i));
        ah("dito_event_nested_list_reset_to_edge", linkedHashMap);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbsDitoBaseLynxView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        String simpleName = getClass().getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "this::class.java.simpleName");
        this.v = simpleName;
        this.z = DitoCommonSettings.LIZ().getSendDitoBodyScrollDy();
        List<String> listSynchronizedList = Collections.synchronizedList(CollectionsKt__CollectionsKt.mutableListOf("dito_lynx_dispatch_action", "dito_lynx_invoke_event", "dito_lynx_subscribe_action", "dito_lynx_unsubscribe_action"));
        Intrinsics.checkNotNullExpressionValue(listSynchronizedList, "synchronizedList(\n      …BE_ACTION\n        )\n    )");
        this.A = listSynchronizedList;
        this.B = new HashSet<>();
        this.C = LazyKt__LazyJVMKt.lazy(new ALambdaS868S0100000_37((AbsDitoBaseLynxView) this, 152));
        this.E = LazyKt__LazyJVMKt.lazy(new ALambdaS868S0100000_37((AbsDitoBaseLynxView) this, 153));
        this.F = LazyKt__LazyJVMKt.lazy(new ALambdaS868S0100000_37((AbsDitoBaseLynxView) this, 155));
        this.G = LazyKt__LazyJVMKt.lazy(new ALambdaS868S0100000_37((AbsDitoBaseLynxView) this, 151));
        this.M = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(context, 210));
        this.f7968O = new AtomicInteger(0);
        this.R = DitoCommonSettings.LIZ().getUseLynxSelfCheckCompleteShow();
        this.S = LazyKt__LazyJVMKt.lazy(new ALambdaS562S0200000_37(context, (Context) this, 58));
        this.U = LazyKt__LazyJVMKt.lazy(new ALambdaS868S0100000_37((AbsDitoBaseLynxView) this, 154));
    }

    @Override // com.bytedance.locallife.dito.core.BaseDitoView, com.bytedance.locallife.dito.baseview.RoundFrameLayout, android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        C1913010zlw c1913010zlw = this.N;
        if (c1913010zlw != null) {
            c1913010zlw.LJFF(i, i2);
        }
    }

    public final boolean LJLILLLLZI(View view, int i, int i2, boolean z) {
        String str;
        int i3;
        Intrinsics.checkNotNullParameter(view, "view");
        Rect rect = new Rect();
        boolean globalVisibleRect = view.getGlobalVisibleRect(rect);
        StringBuilder sb = StringBuilderCache.get();
        T model = getModel();
        if (model != null) {
            str = model.LIZIZ.LIZIZ;
        } else {
            str = null;
        }
        sb.append(str);
        sb.append(" topLimit:");
        sb.append(i);
        sb.append(" top:");
        sb.append(rect.top);
        sb.append(",bottomLimit:");
        sb.append(i2);
        sb.append("  bottom:");
        sb.append(rect.bottom);
        sb.append(' ');
        StringBuilderCache.release(sb);
        if (!globalVisibleRect) {
            return false;
        }
        if (z) {
            if (rect.top < i || rect.bottom > i2) {
                return false;
            }
        } else {
            int i4 = rect.top;
            if ((i > i4 || i4 > i2) && (i > (i3 = rect.bottom) || i3 > i2)) {
                return false;
            }
        }
        return true;
    }
}
