package com.bytedance.ies.ugc.aweme.dito.lynx;

import O.O;
import X.C0XNL;
import X.C1002980c69;
import X.C1279410jI0;
import X.C16WN;
import X.C16WP;
import X.C1908080zdz;
import X.C1909810zgm;
import X.C1911460zjR;
import X.C1911940zkD;
import X.C1911970zkG;
import X.C1912970zls;
import X.C1913020zlx;
import X.C1913120zm7;
import X.C1913180zmD;
import X.C1916030zqo;
import X.C1916670zrq;
import X.C1GFB;
import X.C439930H6u;
import X.C506320Jmd;
import X.InterfaceC1912050zkO;
import X.InterfaceC1912950zlq;
import X.InterfaceC1913140zm9;
import X.InterfaceC1913240zmJ;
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
import com.bytedance.ies.ugc.aweme.cube.api.config.CubeContext;
import com.bytedance.ies.ugc.aweme.cube.api.i.IPoiLynxKitDelegate;
import com.bytedance.ies.ugc.aweme.cube.api.model.CubeInternalSchemaModel;
import com.bytedance.ies.ugc.aweme.dito.baseview.DitoStickLayout;
import com.bytedance.ies.ugc.aweme.dito.config.AwemeDitoSettings;
import com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView;
import com.bytedance.ies.ugc.aweme.dito.core.DitoFragment;
import com.bytedance.ies.ugc.aweme.dito.core.viewmodel.DitoViewModel;
import com.bytedance.ies.ugc.aweme.dito.data.ChildViewStick;
import com.bytedance.ies.ugc.aweme.dito.data.DitoNode;
import com.bytedance.ies.ugc.aweme.dito.data.DitoPageInfo;
import com.bytedance.ies.ugc.aweme.dito.data.DitoStyle;
import com.bytedance.ies.ugc.aweme.dito.lynx.AbsDitoBaseLynxView;
import com.bytedance.ies.ugc.aweme.dito.model.BaseDitoModel;
import com.bytedance.ies.ugc.aweme.dito.model.LynxDitoModel;
import com.bytedance.ies.ugc.aweme.dito.utils.DimensUtilKt;
import com.bytedance.ies.ugc.aweme.dito.utils.DitoUIUtils;
import com.bytedance.ies.ugc.aweme.dito.view.DitoStickyDragItemType;
import com.bytedance.ies.ugc.aweme.dito.view.ListEdge;
import com.bytedance.ies.ugc.aweme.dito.view.NestedJudgmentEdge;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import com.lynx.react.bridge.JavaOnlyMap;
import com.lynx.tasm.behavior.ui.LynxBaseUI;
import com.lynx.tasm.behavior.ui.LynxUI;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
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
import kotlin.jvm.internal.ALambdaS921S0100000_37;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes32.dex */
public abstract class AbsDitoBaseLynxView<T extends LynxDitoModel> extends BaseDitoView<T> implements InterfaceC1912950zlq, C16WP, JsEventSubscriber, InterfaceC1912050zkO, InterfaceC1913240zmJ {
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
    public NestedJudgmentEdge f7670J;
    public Boolean K;
    public Boolean L;
    public List<C16WN> M;
    public final Lazy N;

    /* renamed from: O, reason: collision with root package name */
    public C1913020zlx f7671O;
    public final AtomicInteger P;
    public PthreadTimer Q;
    public C1913120zm7 R;
    public final boolean S;
    public final Lazy T;
    public C1912970zls U;
    public final Lazy V;
    public final String v;
    public boolean w;
    public boolean x;
    public volatile boolean y;
    public final boolean z;

    @Override // X.C16WP
    public final void LJIJ() {
    }

    public Map<String, Object> LJJJZ(C1909810zgm listScrollMessage) {
        Intrinsics.checkNotNullParameter(listScrollMessage, "listScrollMessage");
        return null;
    }

    public abstract IPoiLynxKitDelegate LJJLIIIJ();

    public void LJJLIL() {
    }

    public void LJJLJ() {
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

    @Override // X.C16WP
    public final boolean LJI() {
        return getSupportNestScroll();
    }

    @Override // X.C16WP
    public final boolean LJIIJ() {
        return getFixedNestV2ScrollError();
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView
    public void LJJIL() {
        super.LJJIL();
        LJLILLLLZI();
    }

    @Override // X.InterfaceC1912050zkO
    public String getName() {
        return C1911970zkG.LIZ(this);
    }

    private final View getCheckCompleteShowViewTarget() {
        if (this.S) {
            return getRealView();
        }
        return this;
    }

    private final int getContentHeight() {
        return ((Number) this.T.getValue()).intValue();
    }

    private final boolean getFixedNestV2ScrollError() {
        return ((Boolean) this.G.getValue()).booleanValue();
    }

    private final Observer<C1909810zgm> getListScrollObserver() {
        return (Observer) this.C.getValue();
    }

    private final int getStatusBarHeight() {
        return ((Number) this.N.getValue()).intValue();
    }

    private final Observer<C1908080zdz> getStickStateObserver() {
        return (Observer) this.V.getValue();
    }

    private final boolean getSupportNestScroll() {
        return ((Boolean) this.F.getValue()).booleanValue();
    }

    @Override // X.C16WP
    public View getNestedContainerView() {
        return (View) this.E.getValue();
    }

    @Override // X.C16WP
    public String getNodeTagWhenNestedScroll() {
        T model = getModel();
        if (model != null) {
            return model.LIZIZ.LIZIZ;
        }
        return null;
    }

    public void LJJLIIIJLLLLLLLZ() {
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
        LJJLJLI(false, false);
    }

    public void LJJLL() {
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
        LJJLJLI(true, true);
    }

    public int getBottomAreaHeight() {
        int contentHeight = getContentHeight();
        DitoFragment ditoFragment = getDitoViewModel().a;
        Intrinsics.checkNotNullParameter(ditoFragment, "<this>");
        return contentHeight - ditoFragment.UV().getHeight();
    }

    @Override // X.C16WP
    public View getNestedScrollTarget() {
        getNestedContainerView();
        RecyclerView recyclerViewLJJJLL = LJJJLL();
        if (recyclerViewLJJJLL == null) {
            return LJIILL(getNestedContainerView());
        }
        return recyclerViewLJJJLL;
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView
    public final boolean LJJJ() {
        View realView = getRealView();
        if (realView == null) {
            realView = (View) CollectionsKt___CollectionsKt.firstOrNull((List) DitoUIUtils.INSTANCE.getChildren(this));
        }
        if (realView == null || realView.getWidth() <= 1 || realView.getHeight() <= 1) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView
    public void LJJJJI() {
        String str;
        super.LJJJJI();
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
        Observer<C1909810zgm> listScrollObserver = getListScrollObserver();
        if (listScrollObserver != null) {
            getDitoViewModel().g.LJIJJLI().observe(this, listScrollObserver);
        }
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView
    public void LJJJJJL() {
        String str;
        super.LJJJJJL();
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
        Observer<C1909810zgm> listScrollObserver = getListScrollObserver();
        if (listScrollObserver != null) {
            getDitoViewModel().g.LJIJJLI().removeObserver(listScrollObserver);
        }
    }

    public final RecyclerView LJJJLL() {
        KeyEvent.Callback view;
        LynxUI lynxUI;
        if (this.H == null) {
            LynxBaseUI lynxBaseUILJJJLIIL = LJJJLIIL("dito_nested_scroll");
            RecyclerView recyclerView = null;
            if ((lynxBaseUILJJJLIIL instanceof LynxUI) && (lynxUI = (LynxUI) lynxBaseUILJJJLIIL) != null) {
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

    public final void LJJLIIJ() {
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
        LJLILLLLZI();
    }

    public void LJJZ() {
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
        LJJLJLI(true, false);
    }

    public final Activity LJL() {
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

    public int getTopAreaHeight() {
        int realHeight;
        int height = getDitoViewModel().a.WV().getHeight();
        DitoStickLayout ditoStickLayoutLIZIZ = C1911460zjR.LIZIZ(getDitoViewModel().a);
        if (ditoStickLayoutLIZIZ != null) {
            realHeight = ditoStickLayoutLIZIZ.getRealHeight();
        } else {
            realHeight = 0;
        }
        return height + realHeight;
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView
    public void onResume() {
        DitoNode ditoNode;
        super.onResume();
        T model = getModel();
        if (model != null && (ditoNode = model.LIZIZ.LIZ) != null && ditoNode.isStickNode()) {
            getDataCenter().LJLIL().observe(this, getStickStateObserver());
        }
    }

    private final void LJLILLLLZI() {
        String str;
        if (!this.w && LJJLIIIJJIZ(getCheckCompleteShowViewTarget())) {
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
                LJJLJ();
            }
        }
    }

    @Override // X.C16WP
    public final boolean LIZLLL() {
        Object objCreateFailure;
        Boolean boolLIZ;
        JavaOnlyMap props;
        Object obj;
        if (this.L == null) {
            try {
                LynxBaseUI lynxBaseUILJJJLIIL = LJJJLIIL("dito_nested_scroll");
                if (lynxBaseUILJJJLIIL != null && (props = lynxBaseUILJJJLIIL.getProps()) != null && (obj = props.get("android-allow-reset-to-bottom-when-fling")) != null) {
                    boolLIZ = C439930H6u.LIZ(obj);
                } else {
                    boolLIZ = null;
                }
                this.L = boolLIZ;
                if (boolLIZ == null) {
                    this.L = Boolean.FALSE;
                }
                objCreateFailure = Unit.INSTANCE;
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.dit.ly.abs12", "allowResetToBottomEdgeWhenFling", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
            if (thM1869exceptionOrNullimpl != null) {
                C1916670zrq.LIZ.e("dito_component", O.C("allowResetToBottomEdgeWhenFling异常：", thM1869exceptionOrNullimpl.getMessage()));
                this.L = Boolean.FALSE;
            }
        }
        return Intrinsics.areEqual(this.L, Boolean.TRUE);
    }

    @Override // X.C16WP
    public final boolean LJFF() {
        Object objCreateFailure;
        Boolean boolLIZ;
        JavaOnlyMap props;
        Object obj;
        if (this.K == null) {
            try {
                LynxBaseUI lynxBaseUILJJJLIIL = LJJJLIIL("dito_nested_scroll");
                if (lynxBaseUILJJJLIIL != null && (props = lynxBaseUILJJJLIIL.getProps()) != null && (obj = props.get("reset-to-eden-when-locate")) != null) {
                    boolLIZ = C439930H6u.LIZ(obj);
                } else {
                    boolLIZ = null;
                }
                this.K = boolLIZ;
                if (boolLIZ == null) {
                    this.K = Boolean.FALSE;
                }
                objCreateFailure = Unit.INSTANCE;
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.dit.ly.abs12", "neeres6tedewhloc3", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
            if (thM1869exceptionOrNullimpl != null) {
                C1916670zrq.LIZ.e("dito_component", O.C("needResetToEdenWhenLocate异常：", thM1869exceptionOrNullimpl.getMessage()));
                this.K = Boolean.FALSE;
            }
        }
        return Intrinsics.areEqual(this.K, Boolean.TRUE);
    }

    @Override // X.C16WP
    public final boolean LJIILIIL() {
        Object objCreateFailure;
        Boolean boolLIZ;
        JavaOnlyMap props;
        Object obj;
        if (this.I == null) {
            try {
                LynxBaseUI lynxBaseUILJJJLIIL = LJJJLIIL("dito_nested_scroll");
                if (lynxBaseUILJJJLIIL != null && (props = lynxBaseUILJJJLIIL.getProps()) != null && (obj = props.get("boundary-docking-when-fling")) != null) {
                    boolLIZ = C439930H6u.LIZ(obj);
                } else {
                    boolLIZ = null;
                }
                this.I = boolLIZ;
                if (boolLIZ == null) {
                    this.I = Boolean.FALSE;
                }
                objCreateFailure = Unit.INSTANCE;
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.dit.ly.abs12", "isbou2doc1", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
            if (thM1869exceptionOrNullimpl != null) {
                C1916670zrq.LIZ.e("dito_component", O.C("isBoundaryDocking异常：", thM1869exceptionOrNullimpl.getMessage()));
                this.I = Boolean.FALSE;
            }
        }
        return Intrinsics.areEqual(this.I, Boolean.TRUE);
    }

    @Override // X.C16WP
    public final NestedJudgmentEdge LJIILJJIL() {
        Object objCreateFailure;
        JavaOnlyMap props;
        Object obj;
        String string;
        if (this.f7670J == null) {
            try {
                LynxBaseUI lynxBaseUILJJJLIIL = LJJJLIIL("dito_nested_scroll");
                NestedJudgmentEdge nestedJudgmentEdge = null;
                if (lynxBaseUILJJJLIIL != null && (props = lynxBaseUILJJJLIIL.getProps()) != null && (obj = props.get("nested-judgment-edge")) != null && (string = obj.toString()) != null) {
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
                    this.f7670J = nestedJudgmentEdge;
                }
                if (this.f7670J == null) {
                    this.f7670J = NestedJudgmentEdge.Both;
                }
                objCreateFailure = Unit.INSTANCE;
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.dit.ly.abs12", "nesjud1edg1", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
            if (thM1869exceptionOrNullimpl != null) {
                C1916670zrq.LIZ.e("dito_component", O.C("nestedJudgmentEdge异常：", thM1869exceptionOrNullimpl.getMessage()));
                this.f7670J = NestedJudgmentEdge.Both;
            }
        }
        NestedJudgmentEdge nestedJudgmentEdge3 = this.f7670J;
        if (nestedJudgmentEdge3 == null) {
            return NestedJudgmentEdge.Both;
        }
        return nestedJudgmentEdge3;
    }

    public final void LJJJJZI() {
        InterfaceC1913140zm9 interfaceC1913140zm9;
        if (this.P.compareAndSet(1, 2)) {
            C1913020zlx c1913020zlx = this.f7671O;
            if (c1913020zlx != null) {
                c1913020zlx.LJIIIZ = false;
                if (c1913020zlx.LIZJ > 0 && (interfaceC1913140zm9 = c1913020zlx.LJIIJ) != null) {
                    interfaceC1913140zm9.LIZ((int) (System.currentTimeMillis() - c1913020zlx.LIZJ));
                }
            }
            postInvalidate();
            this.f7671O = null;
            PthreadTimer pthreadTimer = this.Q;
            if (pthreadTimer != null) {
                pthreadTimer.cancel();
            }
            PthreadTimer pthreadTimer2 = this.Q;
            if (pthreadTimer2 != null) {
                pthreadTimer2.purge();
            }
            this.Q = null;
            C1913120zm7 c1913120zm7 = this.R;
            if (c1913120zm7 != null) {
                c1913120zm7.cancel();
            }
            this.R = null;
        }
    }

    public final void LJLIL() {
        String str;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("selfCompleteHide ");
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
            return;
        }
        this.w = false;
        this.x = false;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("onCompleteHide ");
        T model2 = getModel();
        if (model2 != null) {
            str2 = model2.LIZIZ.LIZIZ;
        }
        sb2.append(str2);
        StringBuilderCache.release(sb2);
        ah("onCompleteHide", getCompleteHideExtraParams());
        LJJLIL();
    }

    public final String getStickViewId() {
        DitoNode ditoNode;
        C1279410jI0 data;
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

    @Override // com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView
    public void onDestroy() {
        String str;
        super.onDestroy();
        LJJJJZI();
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
        Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
        while (it2.hasNext()) {
            String next = it2.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            getDitoViewModel().i.LIZIZ(next, this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x008b A[PHI: r2
      0x008b: PHI (r2v4 java.lang.String) = (r2v2 java.lang.String), (r2v8 java.lang.String), (r2v8 java.lang.String) binds: [B:40:0x0082, B:14:0x0027, B:16:0x002d] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public kotlin.Pair<android.view.View, android.view.ViewGroup> getStickViewPair() {
        /*
            r5 = this;
            com.bytedance.ies.ugc.aweme.dito.model.BaseDitoModel r0 = r5.getModel()
            r4 = 0
            if (r0 == 0) goto L90
            X.0zhb r0 = r0.LIZIZ
            com.bytedance.ies.ugc.aweme.dito.data.DitoNode r1 = r0.LIZ
            if (r1 == 0) goto L90
            boolean r0 = r1.isChildViewStick()
            if (r0 == 0) goto L5a
            com.bytedance.ies.ugc.aweme.dito.data.DitoStyle r0 = r1.getStyle()
            if (r0 == 0) goto L58
            com.bytedance.ies.ugc.aweme.dito.data.ChildViewStick r0 = r0.getChildViewStick()
            if (r0 == 0) goto L58
            java.lang.String r2 = r0.getStickNodeId()
        L23:
            com.bytedance.ies.ugc.aweme.dito.data.DitoStyle r0 = r1.getStyle()
            if (r0 == 0) goto L8b
            com.bytedance.ies.ugc.aweme.dito.data.ChildViewStick r0 = r0.getChildViewStick()
            if (r0 == 0) goto L8b
            java.lang.String r1 = r0.getStickNodeContainerId()
        L33:
            boolean r0 = com.bytedance.commerce.base.string.StringUtilKt.isNotNullOrEmpty(r2)
            if (r0 == 0) goto L90
            boolean r0 = com.bytedance.commerce.base.string.StringUtilKt.isNotNullOrEmpty(r1)
            if (r0 == 0) goto L90
            kotlin.Pair r3 = new kotlin.Pair
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2)
            android.view.View r2 = r5.LJJJLZIJ(r2)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
            android.view.View r1 = r5.LJJJLZIJ(r1)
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
            com.bytedance.ies.ugc.aweme.dito.model.BaseDitoModel r0 = r5.getModel()
            if (r0 == 0) goto L8d
            X.0zhb r0 = r0.LIZIZ
            com.bytedance.ies.ugc.aweme.dito.data.DitoNode r0 = r0.LIZ
            if (r0 == 0) goto L8d
            X.0jI0 r0 = r0.getData()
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
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.ugc.aweme.dito.lynx.AbsDitoBaseLynxView.getStickViewPair():kotlin.Pair");
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView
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
        for (String eventName : getJsEventList()) {
            Intrinsics.checkNotNullParameter(eventName, "eventName");
            EventCenter.registerJsEventSubscriber(eventName, this);
        }
        getDataCenter().LJJLIIIJL().observe(this, new C506320Jmd(new ALambdaS921S0100000_37((AbsDitoBaseLynxView) this, 143)));
        getDataCenter().LJJLIIIJJIZ().observe(this, new C506320Jmd(new ALambdaS921S0100000_37((AbsDitoBaseLynxView) this, 144)));
        getDataCenter().LJJJLL().observe(this, new C506320Jmd(new ALambdaS921S0100000_37((AbsDitoBaseLynxView) this, 145)));
    }

    @Override // X.C16WP
    public final List<C16WN> LJIIZILJ() {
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
        List<C16WN> list = this.M;
        if (list != null && !list.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            List<C16WN> list2 = this.M;
            if (list2 == null) {
                this.M = new ArrayList();
            } else {
                ((ArrayList) list2).clear();
            }
            LynxBaseUI lynxBaseUILJJJLIIL = LJJJLIIL("dito_viscous_drag");
            if (lynxBaseUILJJJLIIL != null && (props = lynxBaseUILJJJLIIL.getProps()) != null && (string = props.getString("ditoViscousDragIdList")) != null) {
                listSplit$default = StringsKt__StringsKt.split$default((CharSequence) string, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null);
            } else {
                listSplit$default = null;
            }
            if (listSplit$default != null) {
                for (String str2 : listSplit$default) {
                    String string2 = StringsKt__StringsKt.trim((CharSequence) str2).toString();
                    LynxBaseUI lynxBaseUILJJJLIIL2 = LJJJLIIL(string2);
                    View viewLJJJLZIJ = LJJJLZIJ(string2);
                    if (lynxBaseUILJJJLIIL2 != null && viewLJJJLZIJ != null) {
                        try {
                            String string3 = lynxBaseUILJJJLIIL2.getProps().getString("ditoViscousDragType");
                            if (string3 != null) {
                                objCreateFailure = Integer.valueOf(Integer.parseInt(string3));
                            } else {
                                objCreateFailure = null;
                            }
                            Result.m1866constructorimpl(objCreateFailure);
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.dit.ly.abs12", "ditvis7dra2ite", "java/lang/Throwable", ProfileManager.VERSION);
                            objCreateFailure = ResultKt.createFailure(th);
                            Result.m1866constructorimpl(objCreateFailure);
                        }
                        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                        if (thM1869exceptionOrNullimpl != null) {
                            C1916670zrq c1916670zrq = C1916670zrq.LIZ;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("ditoViscousDragItems not config type:");
                            sb.append(thM1869exceptionOrNullimpl.getMessage());
                            c1916670zrq.e("dito_component", StringBuilderCache.release(sb));
                            objCreateFailure = null;
                        }
                        Integer num = (Integer) objCreateFailure;
                        if (num != null) {
                            code = num.intValue();
                        } else {
                            code = DitoStickyDragItemType.DitoStickyDragItemTypeIllegal.getCode();
                        }
                        try {
                            objCreateFailure2 = Boolean.valueOf(lynxBaseUILJJJLIIL2.getProps().getBoolean("dito-android-not-reset-page-during-scroll"));
                            Result.m1866constructorimpl(objCreateFailure2);
                        } catch (Throwable th2) {
                            CatcherTrace.reportThrowable(th2, "c.b.ie.u.aw.dit.ly.abs12", "ditvis7dra2ite", "java/lang/Throwable", ProfileManager.VERSION);
                            objCreateFailure2 = ResultKt.createFailure(th2);
                            Result.m1866constructorimpl(objCreateFailure2);
                        }
                        Throwable thM1869exceptionOrNullimpl2 = Result.m1869exceptionOrNullimpl(objCreateFailure2);
                        if (thM1869exceptionOrNullimpl2 != null) {
                            C1916670zrq c1916670zrq2 = C1916670zrq.LIZ;
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("ditoViscousDragItems not config notResetPageDuringScroll:");
                            sb2.append(thM1869exceptionOrNullimpl2.getMessage());
                            c1916670zrq2.e("dito_component", StringBuilderCache.release(sb2));
                            objCreateFailure2 = Boolean.FALSE;
                        }
                        boolean zBooleanValue = ((Boolean) objCreateFailure2).booleanValue();
                        try {
                            objCreateFailure3 = Boolean.valueOf(lynxBaseUILJJJLIIL2.getProps().getBoolean("dito-android-ignore-sub-stick-height"));
                            Result.m1866constructorimpl(objCreateFailure3);
                        } catch (Throwable th3) {
                            CatcherTrace.reportThrowable(th3, "c.b.ie.u.aw.dit.ly.abs12", "ditvis7dra2ite", "java/lang/Throwable", ProfileManager.VERSION);
                            objCreateFailure3 = ResultKt.createFailure(th3);
                            Result.m1866constructorimpl(objCreateFailure3);
                        }
                        Throwable thM1869exceptionOrNullimpl3 = Result.m1869exceptionOrNullimpl(objCreateFailure3);
                        if (thM1869exceptionOrNullimpl3 != null) {
                            C1916670zrq c1916670zrq3 = C1916670zrq.LIZ;
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("ditoViscousDragItems not config ignoreSubStickHeight:");
                            sb3.append(thM1869exceptionOrNullimpl3.getMessage());
                            c1916670zrq3.e("dito_component", StringBuilderCache.release(sb3));
                            objCreateFailure3 = Boolean.FALSE;
                        }
                        boolean zBooleanValue2 = ((Boolean) objCreateFailure3).booleanValue();
                        List<C16WN> list3 = this.M;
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
                            WeakReference weakReference = new WeakReference(viewLJJJLZIJ);
                            Boolean boolValueOf = Boolean.valueOf(zBooleanValue);
                            Boolean boolValueOf2 = Boolean.valueOf(zBooleanValue2);
                            T model = getModel();
                            if (model != null) {
                                str = model.LIZIZ.LIZIZ;
                            } else {
                                str = null;
                            }
                            ((ArrayList) list3).add(new C16WN(ditoStickyDragItemType, weakReference, boolValueOf, boolValueOf2, str, 4));
                        }
                    } else {
                        C1916670zrq c1916670zrq4 = C1916670zrq.LIZ;
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("no find sticky drag item:");
                        sb4.append(str2);
                        sb4.append(',');
                        sb4.append(lynxBaseUILJJJLIIL2);
                        sb4.append(',');
                        sb4.append(viewLJJJLZIJ);
                        c1916670zrq4.e("dito_component", StringBuilderCache.release(sb4));
                    }
                }
            }
        }
        return this.M;
    }

    public final void setHasSubStick(boolean z) {
        this.y = z;
    }

    @Override // X.C16WP
    public final RecyclerView LJIILL(View view) {
        return C1002980c69.LIZ(this, view);
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView
    public final void LJJIJL(boolean z) {
        super.LJJIJL(z);
        LJJJJZI();
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView
    public void LJJJJL(int i) {
        super.LJJJJL(i);
        LJLIIL(i);
    }

    public void LJJLIIIIJ(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        IPoiLynxKitDelegate iPoiLynxKitDelegateLJJLIIIJ = LJJLIIIJ();
        if (iPoiLynxKitDelegateLJJLIIIJ != null) {
            iPoiLynxKitDelegateLJJLIIIJ.layoutLynxUI(id);
        }
    }

    public void LJJLIIIJILLIZJL(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        IPoiLynxKitDelegate iPoiLynxKitDelegateLJJLIIIJ = LJJLIIIJ();
        if (iPoiLynxKitDelegateLJJLIIIJ != null) {
            iPoiLynxKitDelegateLJJLIIIJ.measureLynxUI(id);
        }
    }

    @Override // X.InterfaceC1913240zmJ
    public final void LJJI(C1916030zqo ditoComponentTimingInfo) {
        String strLIZIZ;
        CubeContext cubeContext;
        Intrinsics.checkNotNullParameter(ditoComponentTimingInfo, "ditoComponentTimingInfo");
        IPoiLynxKitDelegate iPoiLynxKitDelegateLJJLIIIJ = LJJLIIIJ();
        if (iPoiLynxKitDelegateLJJLIIIJ == null || (cubeContext = iPoiLynxKitDelegateLJJLIIIJ.getCubeContext()) == null || (strLIZIZ = cubeContext.LIZIZ(true)) == null) {
            strLIZIZ = GeckoXAdapter.INVALID_BUCKET_ID;
        }
        ditoComponentTimingInfo.LIZLLL(strLIZIZ);
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView
    public final void LJJIJLIJ(MotionEvent ev) {
        IPoiLynxKitDelegate iPoiLynxKitDelegateLJJLIIIJ;
        Intrinsics.checkNotNullParameter(ev, "ev");
        String stickViewId = getStickViewId();
        if (stickViewId != null && (iPoiLynxKitDelegateLJJLIIIJ = LJJLIIIJ()) != null) {
            iPoiLynxKitDelegateLJJLIIIJ.hitTestV2(stickViewId, ev);
        }
    }

    public LynxBaseUI LJJJLIIL(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        IPoiLynxKitDelegate iPoiLynxKitDelegateLJJLIIIJ = LJJLIIIJ();
        if (iPoiLynxKitDelegateLJJLIIIJ != null) {
            return iPoiLynxKitDelegateLJJLIIIJ.findLynxUIById(id);
        }
        return null;
    }

    public View LJJJLZIJ(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        IPoiLynxKitDelegate iPoiLynxKitDelegateLJJLIIIJ = LJJLIIIJ();
        if (iPoiLynxKitDelegateLJJLIIIJ != null) {
            return iPoiLynxKitDelegateLJJLIIIJ.findViewByIdSelector(id);
        }
        return null;
    }

    public boolean LJJLIIIJJI(View view) {
        if (view == null) {
            return false;
        }
        return !LJLJJL(view, getTopAreaHeight(), getBottomAreaHeight(), false);
    }

    public boolean LJJLIIIJJIZ(View view) {
        if (view == null) {
            return false;
        }
        return LJLJJL(view, getTopAreaHeight(), getBottomAreaHeight(), true);
    }

    public boolean LJJLIIIJLJLI(C1909810zgm message) {
        DitoNode ditoNode;
        Intrinsics.checkNotNullParameter(message, "message");
        T model = getModel();
        if (model == null || (ditoNode = model.LIZIZ.LIZ) == null || !ditoNode.getReceivePageScroll()) {
            return false;
        }
        return true;
    }

    public static CubeInternalSchemaModel LJJL(AbsDitoBaseLynxView absDitoBaseLynxView) {
        absDitoBaseLynxView.getClass();
        String strLJLJJI = absDitoBaseLynxView.LJLJJI("");
        CubeInternalSchemaModel cubeInternalSchemaModel = absDitoBaseLynxView.D;
        if (cubeInternalSchemaModel != null && Intrinsics.areEqual(cubeInternalSchemaModel.originSchema, strLJLJJI)) {
            return cubeInternalSchemaModel;
        }
        C1GFB c1gfb = C1GFB.LIZ;
        long jCurrentTimeMillis = System.currentTimeMillis();
        c1gfb.getClass();
        CubeInternalSchemaModel cubeInternalSchemaModelLIZLLL = C1GFB.LIZLLL(jCurrentTimeMillis, strLJLJJI);
        absDitoBaseLynxView.D = cubeInternalSchemaModelLIZLLL;
        return cubeInternalSchemaModelLIZLLL;
    }

    public final void LJJZZI(C1909810zgm c1909810zgm) {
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
        if (LJJLIIIJLJLI(c1909810zgm)) {
            LJLJI(c1909810zgm);
        }
        LJLILLLLZI();
        if (this.w && LJJLIIIJJI(getCheckCompleteShowViewTarget())) {
            LJLIL();
        }
    }

    public final void LJLIIL(int i) {
        View realView;
        if (!this.x && (realView = getRealView()) != null && LJLJJL(realView, getTopAreaHeight(), getBottomAreaHeight(), false)) {
            this.x = true;
            if (i <= 0) {
                Rect rect = new Rect();
                View realView2 = getRealView();
                if (realView2 != null) {
                    realView2.getGlobalVisibleRect(rect);
                }
                rect.height();
                LJJLIIJ();
                return;
            }
            LJJLIIJ();
        }
    }

    public String LJLJJI(String defaultUrl) {
        Map<String, String> template;
        String str;
        Intrinsics.checkNotNullParameter(defaultUrl, "defaultUrl");
        T model = getModel();
        if (model != null) {
            defaultUrl = "";
            DitoNode ditoNode = model.LIZIZ.LIZ;
            if (ditoNode != null && (template = ditoNode.getTemplate()) != null && (str = template.get("url")) != null) {
                return str;
            }
        }
        return defaultUrl;
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView, com.bytedance.ies.ugc.aweme.dito.baseview.RoundFrameLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.dit.ly.abs12", "com_bytedance_ies_ugc_aweme_dito_lynx_AbsDitoBaseLynxView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public void LJLJI(C1909810zgm listScrollMessage) {
        String str;
        Intrinsics.checkNotNullParameter(listScrollMessage, "listScrollMessage");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("send scroll event ");
        BaseDitoModel model = getModel();
        if (model != null) {
            str = model.LIZIZ.LIZIZ;
        } else {
            str = null;
        }
        sb.append(str);
        StringBuilderCache.release(sb);
        boolean z = this.z;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("contentOffset", Integer.valueOf(DimensUtilKt.LIZ(Integer.valueOf(listScrollMessage.LIZLLL)) + DimensUtilKt.LIZ(Integer.valueOf(listScrollMessage.LJII))));
        linkedHashMap.put("fixedTotalScrollY", Integer.valueOf(DimensUtilKt.LIZ(Integer.valueOf(listScrollMessage.LIZLLL))));
        if (z) {
            linkedHashMap.put("ditoBodyScrollDy", Integer.valueOf(DimensUtilKt.LIZ(Integer.valueOf(listScrollMessage.LIZIZ))));
        }
        Map<String, Object> mapLJJJZ = LJJJZ(listScrollMessage);
        if (mapLJJJZ != null) {
            linkedHashMap.putAll(mapLJJJZ);
        }
        ah("poi_d_event_scroll", linkedHashMap);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.dispatchDraw(canvas);
        C1913020zlx c1913020zlx = this.f7671O;
        if (c1913020zlx != null && c1913020zlx.LJIIIZ && c1913020zlx.LIZLLL > 0 && c1913020zlx.LJ > 0) {
            try {
                c1913020zlx.LIZJ(canvas);
                if (c1913020zlx.LIZJ == 0) {
                    c1913020zlx.LIZJ = System.currentTimeMillis();
                    InterfaceC1913140zm9 interfaceC1913140zm9 = c1913020zlx.LJIIJ;
                    if (interfaceC1913140zm9 != null) {
                        interfaceC1913140zm9.LIZIZ((int) c1913020zlx.LIZIZ);
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.dit.ske.ske1", "odra", "java/lang/Exception", ProfileManager.VERSION);
                InterfaceC1913140zm9 interfaceC1913140zm92 = c1913020zlx.LJIIJ;
                if (interfaceC1913140zm92 != null) {
                    interfaceC1913140zm92.onFail("draw_error", e.getMessage());
                }
            }
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:24:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00d3  */
    /* JADX WARN: Type inference failed for: r0v39, types: [X.01d5] */
    /* JADX WARN: Type inference failed for: r0v46, types: [X.01d5] */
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
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.ugc.aweme.dito.lynx.AbsDitoBaseLynxView.onReceiveJsEvent(com.bytedance.ies.xbridge.event.Js2NativeEvent):void");
    }

    public void LJJLI(String id, MotionEvent ev) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(ev, "ev");
        IPoiLynxKitDelegate iPoiLynxKitDelegateLJJLIIIJ = LJJLIIIJ();
        if (iPoiLynxKitDelegateLJJLIIIJ != null) {
            iPoiLynxKitDelegateLJJLIIIJ.hitTest(id, ev);
        }
    }

    public static boolean LJJZZIII(CubeInternalSchemaModel cubeInternalSchemaModel, String queryKey) {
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
            CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.dit.ly.abs12", "qvafsc", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
            objCreateFailure = Boolean.FALSE;
        }
        return ((Boolean) objCreateFailure).booleanValue();
    }

    @Override // X.InterfaceC1912050zkO
    public final boolean LJJIIZ(DitoViewModel viewModel, C1911940zkD ditoAction) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(ditoAction, "ditoAction");
        String str = ditoAction.LJFF;
        if (str != null) {
            ah(str, MapsKt__MapsKt.mutableMapOf(TuplesKt.to("action_type", str), TuplesKt.to("action_params", ditoAction.LJII), TuplesKt.to("action_dito_params", ditoAction.LJI)));
            C1916670zrq c1916670zrq = C1916670zrq.LIZ;
            String str2 = this.v;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("==>onJsbSubscribeAction handleAction callback:");
            sb.append(str);
            c1916670zrq.d(str2, StringBuilderCache.release(sb));
            return false;
        }
        C1916670zrq.LIZ.e(this.v, "==>onJsbSubscribeAction handleAction callback no actionType");
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [X.0zm7, java.util.TimerTask] */
    @Override // com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView
    public final void LJJJJIZL(int i, int i2) {
        String asString;
        DitoNode ditoNode;
        C1279410jI0 data;
        JsonObject jsonObject;
        JsonPrimitive asJsonPrimitive;
        super.LJJJJIZL(i, i2);
        T model = getModel();
        if (model != null && (ditoNode = model.LIZIZ.LIZ) != null && (data = ditoNode.getData()) != null && (jsonObject = data.LIZ) != null && (asJsonPrimitive = jsonObject.getAsJsonPrimitive("skeleton_data")) != null) {
            asString = asJsonPrimitive.getAsString();
        } else {
            asString = null;
        }
        if (this.P.compareAndSet(0, 1)) {
            this.Q = new PthreadTimer("AbsDitoBaseLynxView");
            ?? r3 = new TransmitTimerTask(this) { // from class: X.0zm7
                public CallbackRunnable _d_p;
                public final /* synthetic */ AbsDitoBaseLynxView<T> b;

                @Override // java.util.TimerTask, java.lang.Runnable
                public final void run() {
                    try {
                        StackCarrier.replay(this);
                        this.b.LJJIJL(true);
                    } finally {
                        StackCarrier.restore(this);
                    }
                }

                {
                    this.b = this;
                }
            };
            this.R = r3;
            PthreadTimer pthreadTimer = this.Q;
            if (pthreadTimer != 0) {
                pthreadTimer.schedule((TimerTask) r3, PageSessionHandleDelay.DEFAULT);
            }
            if (C1913180zmD.LIZ(getContext()) >= 2 && !TextUtils.isEmpty(asString)) {
                Context context = getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                Intrinsics.checkNotNull(asString);
                C1913020zlx c1913020zlx = new C1913020zlx(context, asString);
                this.f7671O = c1913020zlx;
                c1913020zlx.LJIIJ = new InterfaceC1913140zm9(this) { // from class: X.0ztI
                    public final /* synthetic */ AbsDitoBaseLynxView<T> LIZ;

                    {
                        this.LIZ = this;
                    }

                    @Override // X.InterfaceC1913140zm9
                    public final void LIZ(int i3) {
                        CubeInternalSchemaModel cubeInternalSchemaModelLJJL = AbsDitoBaseLynxView.LJJL(this.LIZ);
                        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                        eventMapBuilderNewBuilder.appendParam("channel_name", cubeInternalSchemaModelLJJL.getLynxChannel());
                        eventMapBuilderNewBuilder.appendParam("bundle_name", cubeInternalSchemaModelLJJL.getLynxBundle());
                        eventMapBuilderNewBuilder.appendParam("enter_method", "disappear");
                        eventMapBuilderNewBuilder.appendParam("appear_duration", i3);
                        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
                        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
                        C1002310c54.LIZJ("poi_skeleton_view", mapBuilder);
                    }

                    @Override // X.InterfaceC1913140zm9
                    public final void LIZIZ(int i3) {
                        CubeInternalSchemaModel cubeInternalSchemaModelLJJL = AbsDitoBaseLynxView.LJJL(this.LIZ);
                        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                        eventMapBuilderNewBuilder.appendParam("channel_name", cubeInternalSchemaModelLJJL.getLynxChannel());
                        eventMapBuilderNewBuilder.appendParam("bundle_name", cubeInternalSchemaModelLJJL.getLynxBundle());
                        eventMapBuilderNewBuilder.appendParam("enter_method", "appear");
                        eventMapBuilderNewBuilder.appendParam("parse_duration", i3);
                        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
                        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
                        C1002310c54.LIZJ("poi_skeleton_view", mapBuilder);
                    }

                    @Override // X.InterfaceC1913140zm9
                    public final void onFail(String failReason, String str) {
                        Intrinsics.checkNotNullParameter(failReason, "failReason");
                        CubeInternalSchemaModel cubeInternalSchemaModelLJJL = AbsDitoBaseLynxView.LJJL(this.LIZ);
                        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                        eventMapBuilderNewBuilder.appendParam("channel_name", cubeInternalSchemaModelLJJL.getLynxChannel());
                        eventMapBuilderNewBuilder.appendParam("bundle_name", cubeInternalSchemaModelLJJL.getLynxBundle());
                        eventMapBuilderNewBuilder.appendParam("enter_method", "error");
                        eventMapBuilderNewBuilder.appendParam("error_description", failReason);
                        eventMapBuilderNewBuilder.appendParam("exception_msg", str);
                        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
                        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
                        C1002310c54.LIZJ("poi_skeleton_view", mapBuilder);
                    }
                };
                invalidate();
            }
        }
    }

    public final void LJJLJLI(boolean z, boolean z2) {
        String sessionId;
        String str;
        String str2;
        if (z) {
            if (z2) {
                LJLILLLLZI();
                LJLIIL(-1);
            } else {
                LJLIL();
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

    @Override // X.C16WP
    public final void LJJIIJZLJL(RecyclerView rv, ListEdge listEdge, int i) {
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
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        this.v = simpleName;
        this.z = AwemeDitoSettings.LIZ().getSendDitoBodyScrollDy();
        List<String> listSynchronizedList = Collections.synchronizedList(CollectionsKt__CollectionsKt.mutableListOf("dito_lynx_dispatch_action", "dito_lynx_invoke_event", "dito_lynx_subscribe_action", "dito_lynx_unsubscribe_action"));
        Intrinsics.checkNotNullExpressionValue(listSynchronizedList, "synchronizedList(...)");
        this.A = listSynchronizedList;
        this.B = new HashSet<>();
        this.C = LazyKt__LazyJVMKt.lazy(new ALambdaS868S0100000_37((AbsDitoBaseLynxView) this, 96));
        this.E = LazyKt__LazyJVMKt.lazy(new ALambdaS868S0100000_37((AbsDitoBaseLynxView) this, 97));
        this.F = LazyKt__LazyJVMKt.lazy(new ALambdaS868S0100000_37((AbsDitoBaseLynxView) this, 99));
        this.G = LazyKt__LazyJVMKt.lazy(new ALambdaS868S0100000_37((AbsDitoBaseLynxView) this, 95));
        this.N = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(context, 206));
        this.P = new AtomicInteger(0);
        this.S = AwemeDitoSettings.LIZ().getUseLynxSelfCheckCompleteShow();
        this.T = LazyKt__LazyJVMKt.lazy(new ALambdaS562S0200000_37(context, (Context) this, 40));
        this.V = LazyKt__LazyJVMKt.lazy(new ALambdaS868S0100000_37((AbsDitoBaseLynxView) this, 98));
    }

    public final boolean LJLJJL(View view, int i, int i2, boolean z) {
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

    @Override // com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView, com.bytedance.ies.ugc.aweme.dito.baseview.RoundFrameLayout, android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        C1913020zlx c1913020zlx = this.f7671O;
        if (c1913020zlx != null) {
            if (i != c1913020zlx.LIZLLL || i2 != c1913020zlx.LJ) {
                c1913020zlx.LIZLLL = i;
                c1913020zlx.LJ = i2;
                if (c1913020zlx.LJIIIZ && i > 0 && i2 > 0) {
                    ((ArrayList) c1913020zlx.LJFF).clear();
                    ((LinkedHashMap) c1913020zlx.LJII).clear();
                    try {
                        long jNanoTime = System.nanoTime();
                        c1913020zlx.LIZIZ(c1913020zlx.LIZLLL, c1913020zlx.LJ, c1913020zlx.LIZ);
                        c1913020zlx.LIZIZ = System.nanoTime() - jNanoTime;
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.dit.ske.ske1", "budraiteifdsandsival", "java/lang/Exception", ProfileManager.VERSION);
                        c1913020zlx.LJIIIZ = false;
                        InterfaceC1913140zm9 interfaceC1913140zm9 = c1913020zlx.LJIIJ;
                        if (interfaceC1913140zm9 != null) {
                            interfaceC1913140zm9.onFail("expression_error", e.getMessage());
                        }
                    }
                }
            }
        }
    }
}
