package com.bytedance.android.shopping.anchorv4.components;

import X.AbstractC331090Crg;
import X.AbstractC333690Cvs;
import X.C0BRI;
import X.C0CQY;
import X.C0CSQ;
import X.C0CWW;
import X.C0CWZ;
import X.C0CXH;
import X.C0CZX;
import X.C0CZY;
import X.C0D3Q;
import X.C0E24;
import X.C291270BNa;
import X.C319280CWt;
import X.C320900CbF;
import X.C324500Ch3;
import X.C325450Cia;
import X.C326070Cja;
import X.C326790Ckk;
import X.C326810Ckm;
import X.C327330Clc;
import X.C327490Cls;
import X.C327560Clz;
import X.C327710CmE;
import X.C328290CnA;
import X.C331740Csj;
import X.C331970Ct6;
import X.C332100CtJ;
import X.C333640Cvn;
import X.C334320Cwt;
import X.C334970Cxw;
import X.C336040Czf;
import X.C336430D0s;
import X.C337140D3l;
import X.C337620D5h;
import X.C357840Dtj;
import X.InterfaceC325800Cj9;
import X.RunnableC327040Cl9;
import X.ViewTreeObserverOnGlobalLayoutListenerC326990Cl4;
import Y.ASListenerS3S0100000_7;
import android.net.Uri;
import android.os.Handler;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.bcm.api.model.BcmParams;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.BtmItemBuilder;
import com.bytedance.android.ec.ab.opt.OptSettingManager;
import com.bytedance.android.ec.core.abtest.ECExperiments;
import com.bytedance.android.ec.core.anchorv3.BasePdpMessageOptWorker;
import com.bytedance.android.ec.core.anchorv3.PdpMessageOpt;
import com.bytedance.android.ec.core.anchorv3.PdpTaskManager;
import com.bytedance.android.ec.core.hybrid.utils.ECLiveHybridUtil;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.core.monitor.MonitorSceneWrapper;
import com.bytedance.android.ec.core.monitor.MonitorScenes;
import com.bytedance.android.ec.core.monitor.fps.FpsMonitorFactory;
import com.bytedance.android.ec.core.utils.GsonUtil;
import com.bytedance.android.ec.core.utils.StringUtilsKt;
import com.bytedance.android.ec.host.api.opt.IFpsMonitorService;
import com.bytedance.android.ec.hybrid.list.util.ECHybridGsonUtilKt;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.ec.sdk.helper.ECRouterService;
import com.bytedance.android.ecom.arch.slice.ISlice;
import com.bytedance.android.ecom.arch.slice.SliceGroup;
import com.bytedance.android.ecom.arch.slice.action.ActionContext;
import com.bytedance.android.ecom.arch.slice.action.ActionExtensionKt;
import com.bytedance.android.ecom.arch.slice.action.ActionUIContext;
import com.bytedance.android.ecom.arch.slice.action.CheckParamResult;
import com.bytedance.android.ecom.arch.slice.action.CommonActionHandler;
import com.bytedance.android.ecom.arch.slice.action.IAction;
import com.bytedance.android.ecom.arch.slice.action.IActionHandler;
import com.bytedance.android.ecom.arch.slice.action.IActionKt;
import com.bytedance.android.ecom.arch.slice.action.SlcCommonAction;
import com.bytedance.android.ecom.arch.slice.adapter.ISlcAdapterItem;
import com.bytedance.android.ecom.arch.slice.adapter.SlcAdapterHelper;
import com.bytedance.android.ecom.arch.slice.lifecycle.LifecycleFullObserver;
import com.bytedance.android.ecom.arch.slice.render.SlcElement;
import com.bytedance.android.ecom.arch.slice.slices.template.TemplateSlice;
import com.bytedance.android.ecom.slice.ext.template.gecko.ISlcTemplateLoader;
import com.bytedance.android.shopping.anchorv3.AnchorV3GridLayoutManager;
import com.bytedance.android.shopping.anchorv3.repository.dto.PromotionReInShopProductStruct;
import com.bytedance.android.shopping.anchorv3.repository.dto.PromotionRecommendResponse;
import com.bytedance.android.shopping.anchorv3.repository.dto.RecommendInShopProductStruct;
import com.bytedance.android.shopping.anchorv4.bottom.BottomButtonVO;
import com.bytedance.android.shopping.anchorv4.components.ConfigPageAdapterComponent;
import com.bytedance.android.shopping.anchorv4.components.PdpPendantHandler;
import com.bytedance.android.shopping.anchorv4.containers.page.PdContext;
import com.bytedance.android.shopping.anchorv4.data.AnchorV4DataManager;
import com.bytedance.android.shopping.anchorv4.dto.business.ComponentDTO;
import com.bytedance.android.shopping.anchorv4.dto.business.FindSameGoodsStruct;
import com.bytedance.android.shopping.anchorv4.dto.business.SameGoodsItem;
import com.bytedance.android.shopping.anchorv4.dto.meta.CommonMeta;
import com.bytedance.android.shopping.anchorv4.log.GULShowManager;
import com.bytedance.android.shopping.anchorv4.log.VisibleLogManager;
import com.bytedance.android.shopping.anchorv4.monitor.ImageMonitorMeta;
import com.bytedance.android.shopping.anchorv4.params.AnchorV4Param;
import com.bytedance.android.shopping.anchorv4.params.V4NativeParams;
import com.bytedance.android.shopping.anchorv4.tracker.AnchorV4TrackerImpl;
import com.bytedance.android.shopping.anchorv4.vm.AnchorV4VM;
import com.bytedance.android.shopping.anchorv4.voavhs.AnchorV4Adapter;
import com.bytedance.android.shopping.anchorv4.voavhs.ComponentIDs;
import com.bytedance.android.shopping.anchorv4.voavhs.VOIdentifier;
import com.bytedance.android.shopping.anchorv4.voavhs.head.AnchorV4HeadVO;
import com.bytedance.android.shopping.anchorv4.voavhs.headv2.AnchorV4HeadV2VO;
import com.bytedance.android.shopping.anchorv4.widgets.ECCoordinatorRecyclerView;
import com.bytedance.android.shopping.slice.action.SchemaUltimateBuyActionHandler;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.dataplatform.config.ExperimentEntityUtiilKt;
import com.bytedance.dataplatform.config.Setting;
import com.bytedance.fastgjson.FastJSONObject;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.JsonUtils;
import com.bytedance.services.apm.api.EnsureManager;
import com.google.gson.internal.LinkedTreeMap;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS303S0000000_7;
import kotlin.jvm.internal.AFLambdaS359S0000000_7;
import kotlin.jvm.internal.ALambdaS230S0300000_7;
import kotlin.jvm.internal.ALambdaS281S0300000_7;
import kotlin.jvm.internal.ALambdaS480S0200000_7;
import kotlin.jvm.internal.ALambdaS532S0200000_7;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsJVMKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes53.dex */
public final class ConfigPageAdapterComponent extends AbstractC333690Cvs implements InterfaceC325800Cj9, C0CQY {
    public final RecyclerView c;
    public final Window d;
    public final LifecycleOwner e;
    public final AnchorV4VM f;
    public final FragmentActivity g;
    public final FragmentManager h;
    public final View i;
    public final View j;
    public final FrameLayout k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f7035m;
    public boolean n;
    public final C327710CmE o;
    public C336430D0s p;
    public Function0<Unit> q;
    public final Lazy r;
    public final Lazy s;

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f7036t;
    public final Lazy u;
    public final ASListenerS3S0100000_7 v;
    public boolean w;
    public float x;

    @Override // X.C0CQY
    public final void LJIJ() {
    }

    static {
        new Object() { // from class: X.0CSU
        };
    }

    @Override // X.InterfaceC325800Cj9
    public final AnchorV4Adapter LJIIL() {
        return (AnchorV4Adapter) this.s.getValue();
    }

    public final AnchorV3GridLayoutManager LJJLIIIIJ() {
        return (AnchorV3GridLayoutManager) this.f7036t.getValue();
    }

    @Override // X.C0CQY
    public final void LJIIZILJ() {
        AbstractC331090Crg abstractC331090Crg;
        RecyclerView recyclerView = this.c;
        if ((recyclerView instanceof AbstractC331090Crg) && (abstractC331090Crg = (AbstractC331090Crg) recyclerView) != null) {
            Boolean boolValueOf = Boolean.valueOf(abstractC331090Crg.LJIJJLI());
            if (boolValueOf.booleanValue()) {
                boolValueOf.booleanValue();
                C326810Ckm c326810Ckm = C326810Ckm.LIZ;
                AnchorV4VM anchorV4VM = this.f;
                c326810Ckm.getClass();
                AnchorV4TrackerImpl anchorV4TrackerImplLIZIZ = C326810Ckm.LIZIZ(anchorV4VM);
                if (anchorV4TrackerImplLIZIZ != null) {
                    anchorV4TrackerImplLIZIZ.LIZ("product_detail_refresh", false, "", false, null);
                }
            }
        }
    }

    public final int LJJLI() {
        RecyclerView recyclerView;
        ViewGroup viewGroupLJJL = LJJL(this.c);
        if (viewGroupLJJL == null || (recyclerView = this.c) == null) {
            return 0;
        }
        int height = viewGroupLJJL.getHeight() - viewGroupLJJL.getPaddingBottom();
        if (recyclerView.getChildCount() > 0) {
            return height - recyclerView.getChildAt(recyclerView.getChildCount() - 1).getBottom();
        }
        return height;
    }

    public final boolean LJJLIIIJ() {
        float fFloatValue;
        int height;
        int height2;
        Float bottomValidHeightRatio;
        BottomButtonVO bottomButtonVO = (BottomButtonVO) this.f.xl1(AFLambdaS359S0000000_7.get$arr$(84));
        if (bottomButtonVO != null && (bottomValidHeightRatio = bottomButtonVO.getBottomValidHeightRatio()) != null) {
            fFloatValue = bottomValidHeightRatio.floatValue();
        } else {
            fFloatValue = 0.5f;
        }
        View view = this.j;
        if (view != null) {
            height = view.getHeight();
        } else {
            height = 0;
        }
        RecyclerView recyclerView = this.c;
        if (recyclerView != null) {
            height2 = recyclerView.getHeight();
        } else {
            height2 = 0;
        }
        if (height != 0 && height >= fFloatValue * height2) {
            return false;
        }
        return true;
    }

    public final void LJJLIIIJLJLI() {
        int height;
        View view = this.j;
        int paddingBottom = 0;
        if (view != null) {
            height = view.getHeight();
        } else {
            height = 0;
        }
        ViewGroup viewGroupLJJL = LJJL(this.c);
        if (viewGroupLJJL != null) {
            paddingBottom = viewGroupLJJL.getPaddingBottom();
        }
        if (Math.abs(height - paddingBottom) > 1 && LJJLIIIJ()) {
            LJJLIIIJL(height);
        }
    }

    @Override // X.AbstractC333690Cvs, X.InterfaceC333860Cw9
    public final void onDestroy() {
        clearDisposable();
        try {
            ISlcTemplateLoader iSlcTemplateLoader = LJIIL().G;
            if (iSlcTemplateLoader != null) {
                iSlcTemplateLoader.release();
            }
            LJIIL().I.destroy();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.sh.anc1.com7.con88", "odes", "java/lang/Throwable", ProfileManager.VERSION);
            ECExceptionMonitor.ensureNotReachHere(th);
        }
    }

    /* JADX WARN: Type inference failed for: r2v5, types: [X.0Cl4, android.view.ViewTreeObserver$OnGlobalLayoutListener] */
    /* JADX WARN: Type inference failed for: r4v4, types: [X.0Cja] */
    @Override // X.InterfaceC325800Cj9
    public final AnchorV4Adapter LJJIJLIJ() {
        Boolean boolValueOf;
        float f;
        final int paddingBottom;
        this.e.getLifecycle().addObserver(new LifecycleFullObserver() { // from class: X.0CmF
            @Override // com.bytedance.android.ecom.arch.slice.lifecycle.LifecycleFullObserver
            public final void onCreate(LifecycleOwner lifecycleOwner) {
                LifecycleFullObserver.DefaultImpls.onCreate(this, lifecycleOwner);
            }

            @Override // com.bytedance.android.ecom.arch.slice.lifecycle.LifecycleFullObserver
            public final void onDestroy(LifecycleOwner lifecycleOwner) {
                LifecycleFullObserver.DefaultImpls.onDestroy(this, lifecycleOwner);
            }

            @Override // com.bytedance.android.ecom.arch.slice.lifecycle.LifecycleFullObserver
            public final void onPause(LifecycleOwner lifecycleOwner) {
                LifecycleFullObserver.DefaultImpls.onPause(this, lifecycleOwner);
            }

            @Override // com.bytedance.android.ecom.arch.slice.lifecycle.LifecycleFullObserver
            public final void onResume(LifecycleOwner lifecycleOwner) {
                LifecycleFullObserver.DefaultImpls.onResume(this, lifecycleOwner);
            }

            @Override // com.bytedance.android.ecom.arch.slice.lifecycle.LifecycleFullObserver
            public final void onStart(LifecycleOwner owner) {
                Intrinsics.checkNotNullParameter(owner, "owner");
                LifecycleFullObserver.DefaultImpls.onStart(this, owner);
                C327710CmE c327710CmE = this.a.o;
                c327710CmE.LIZIZ = true;
                c327710CmE.LIZ(c327710CmE.LIZ);
            }

            @Override // com.bytedance.android.ecom.arch.slice.lifecycle.LifecycleFullObserver
            public final void onStop(LifecycleOwner owner) {
                Intrinsics.checkNotNullParameter(owner, "owner");
                LifecycleFullObserver.DefaultImpls.onStop(this, owner);
                C327710CmE c327710CmE = this.a.o;
                c327710CmE.LIZIZ = false;
                QmiHandler.removeCallbacks2(c327710CmE.LIZJ, c327710CmE.LIZLLL);
            }

            @Override // com.bytedance.android.ecom.arch.slice.lifecycle.LifecycleFullObserver, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                LifecycleFullObserver.DefaultImpls.onStateChanged(this, lifecycleOwner, event);
            }
        });
        AnchorV4Adapter anchorV4AdapterLJIIL = LJIIL();
        CommonMeta commonMetaBl1 = this.f.bl1();
        if (commonMetaBl1 != null) {
            boolValueOf = Boolean.valueOf(commonMetaBl1.getEnablePDPOptimize());
        } else {
            boolValueOf = null;
        }
        if (C337620D5h.LJIIIIZZ(boolValueOf)) {
            f = 12.0f;
        } else {
            f = 8.0f;
        }
        anchorV4AdapterLJIIL.y.setAdapter(anchorV4AdapterLJIIL);
        anchorV4AdapterLJIIL.y.setLayoutManager(LJJLIIIIJ());
        anchorV4AdapterLJIIL.y.addItemDecoration(new C291270BNa(8.0f, f, 8.0f, 8.0f, 8.0f, new ConfigPageAdapterComponent$setupUIAndConfigAdapter$1$1(C291270BNa.g)));
        final RecyclerView recyclerView = anchorV4AdapterLJIIL.y;
        if (C337140D3l.LIZJ()) {
            LJJLIIIIJ().setItemPrefetchEnabled(false);
            recyclerView.setClipToPadding(true);
            if (!this.f.sl1().LIZ && C337140D3l.LIZ.LJ()) {
                ViewGroup viewGroupLJJL = LJJL(recyclerView);
                if (viewGroupLJJL != null) {
                    paddingBottom = viewGroupLJJL.getPaddingBottom();
                } else {
                    paddingBottom = 0;
                }
                ?? r2 = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.0Cl4
                    /* JADX WARN: Removed duplicated region for block: B:21:0x0057  */
                    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final void onGlobalLayout() {
                        /*
                            r5 = this;
                            com.bytedance.android.shopping.anchorv4.components.ConfigPageAdapterComponent r0 = r5.a
                            android.view.View r0 = r0.j
                            r4 = 0
                            if (r0 == 0) goto L57
                            int r0 = r0.getHeight()
                            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
                            int r0 = r1.intValue()
                            if (r0 <= 0) goto L57
                            int r1 = r1.intValue()
                        L19:
                            com.bytedance.android.shopping.anchorv4.components.ConfigPageAdapterComponent r0 = r5.a
                            com.bytedance.android.shopping.anchorv4.vm.AnchorV4VM r0 = r0.f
                            X.0Cn3 r0 = r0.pl1()
                            int r3 = r0.LJIIJ
                            int r3 = r3 - r1
                            com.bytedance.android.shopping.anchorv4.components.ConfigPageAdapterComponent r1 = r5.a
                            androidx.recyclerview.widget.RecyclerView r0 = r3
                            android.view.ViewGroup r0 = r1.LJJL(r0)
                            if (r0 == 0) goto L55
                            int r2 = r0.getHeight()
                        L32:
                            int r2 = r2 - r3
                            com.bytedance.android.shopping.anchorv4.components.ConfigPageAdapterComponent r1 = r5.a
                            androidx.recyclerview.widget.RecyclerView r0 = r3
                            android.view.ViewGroup r0 = r1.LJJL(r0)
                            if (r0 == 0) goto L41
                            int r4 = r0.getPaddingBottom()
                        L41:
                            if (r3 <= 0) goto L54
                            if (r2 <= 0) goto L54
                            com.bytedance.android.shopping.anchorv4.components.ConfigPageAdapterComponent r0 = r5.a
                            boolean r0 = r0.LJJLIIIJ()
                            if (r0 == 0) goto L54
                            if (r2 == r4) goto L54
                            com.bytedance.android.shopping.anchorv4.components.ConfigPageAdapterComponent r0 = r5.a
                            r0.LJJLIIIJL(r2)
                        L54:
                            return
                        L55:
                            r2 = 0
                            goto L32
                        L57:
                            int r1 = r2
                            goto L19
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.ViewTreeObserverOnGlobalLayoutListenerC326990Cl4.onGlobalLayout():void");
                    }
                };
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(recyclerView.getViewTreeObserver(), r2);
                this.q = new ALambdaS281S0300000_7(this, recyclerView, (ViewTreeObserverOnGlobalLayoutListenerC326990Cl4) r2, 16);
                PdpTaskManager pdpTaskManager = this.f.P2;
                C0D3Q c0d3q = new C0D3Q() { // from class: X.0Cl7
                    @Override // X.C0D3Q
                    public final void LIZLLL() {
                        Function0<Unit> function0 = this.LJ.q;
                        if (function0 != null) {
                            function0.invoke();
                        }
                    }

                    {
                        super(3);
                    }
                };
                TransmitHandler transmitHandler = PdpTaskManager.LJIIJ;
                pdpTaskManager.LJII(c0d3q, false);
            } else {
                PdpTaskManager pdpTaskManager2 = this.f.P2;
                C0D3Q c0d3q2 = new C0D3Q() { // from class: X.0Cl5
                    @Override // X.C0D3Q
                    public final void LIZLLL() {
                        this.LJ.LJJLIIIIJ().setItemPrefetchEnabled(true);
                        ConfigPageAdapterComponent configPageAdapterComponent = this.LJ;
                        configPageAdapterComponent.LJJLIIIJLJLI();
                        View view = configPageAdapterComponent.j;
                        if (view != null) {
                            view.addOnLayoutChangeListener(new ViewOnLayoutChangeListenerC327030Cl8(configPageAdapterComponent));
                        }
                    }

                    {
                        super(3);
                    }
                };
                TransmitHandler transmitHandler2 = PdpTaskManager.LJIIJ;
                pdpTaskManager2.LJII(c0d3q2, false);
            }
        } else if (ECCoordinatorRecyclerView.f7076t) {
            PdpTaskManager pdpTaskManager3 = this.f.P2;
            C0D3Q c0d3q3 = new C0D3Q() { // from class: X.0Cl6
                @Override // X.C0D3Q
                public final void LIZLLL() {
                    ConfigPageAdapterComponent configPageAdapterComponent = this.LJ;
                    configPageAdapterComponent.LJJLIIIJLJLI();
                    View view = configPageAdapterComponent.j;
                    if (view != null) {
                        view.addOnLayoutChangeListener(new ViewOnLayoutChangeListenerC327030Cl8(configPageAdapterComponent));
                    }
                }

                {
                    super(3);
                }
            };
            TransmitHandler transmitHandler3 = PdpTaskManager.LJIIJ;
            pdpTaskManager3.LJII(c0d3q3, false);
        }
        anchorV4AdapterLJIIL.y.addItemDecoration(new C0BRI());
        anchorV4AdapterLJIIL.y.addOnScrollListener(this.v);
        AnchorV3GridLayoutManager anchorV3GridLayoutManagerLJJLIIIIJ = LJJLIIIIJ();
        anchorV3GridLayoutManagerLJJLIIIIJ.getClass();
        anchorV3GridLayoutManagerLJJLIIIIJ.a.add(this);
        RecyclerView recyclerView2 = anchorV4AdapterLJIIL.y;
        C327710CmE timer = this.o;
        Intrinsics.checkNotNullParameter(recyclerView2, "<this>");
        Intrinsics.checkNotNullParameter(timer, "timer");
        recyclerView2.setTag(R.id.s9q, timer);
        anchorV4AdapterLJIIL.I.registerService(AnchorV4VM.class, this.f);
        ActionContext actionContext = anchorV4AdapterLJIIL.I.getActionContext();
        if (actionContext != null) {
            actionContext.registerCustomActionHandler("Sku", new ALambdaS838S0100000_7(this, ReportExperiment.MASK_REPORT));
            actionContext.registerCustomActionHandler("PDPSkuPreviewClick", new ALambdaS838S0100000_7(this, 251));
            actionContext.registerCustomActionHandler("SchemaSKU", new ALambdaS838S0100000_7(this, 260));
            actionContext.registerCustomActionHandler("CustomSchemaSKU", new ALambdaS838S0100000_7(this, 266));
            actionContext.registerCustomActionHandler("SchemaUltimateBuy", new Function0<IActionHandler<SlcCommonAction>>() { // from class: com.bytedance.android.shopping.anchorv4.components.ConfigPageAdapterComponent$setupUIAndConfigAdapter$1$2$5
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ IActionHandler<SlcCommonAction> invoke() {
                    return new SchemaUltimateBuyActionHandler(this.this$0.f, false);
                }
            });
            actionContext.registerCustomActionHandler("StandardOpenUltimateBuy", new ALambdaS838S0100000_7(this, 285));
            actionContext.registerCustomActionHandler("PrefetchSchemaUltimateBuy", new ALambdaS838S0100000_7(this, 286));
            actionContext.registerCustomActionHandler("HybridDialog", new Function0<IActionHandler<SlcCommonAction>>() { // from class: com.bytedance.android.shopping.anchorv4.components.ConfigPageAdapterComponent$setupUIAndConfigAdapter$1$2$8
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ IActionHandler<SlcCommonAction> invoke() {
                    return new CommonActionHandler<C332100CtJ>(this.this$0.f) { // from class: X.0CtI
                        public final AnchorV4VM a;

                        {
                            Intrinsics.checkNotNullParameter(anchorV4Vm, "anchorV4Vm");
                            this.a = anchorV4Vm;
                        }

                        @Override // com.bytedance.android.ecom.arch.slice.action.CommonActionHandler
                        public final CheckParamResult<C332100CtJ> checkParam(SlcCommonAction action, Map<String, ? extends Object> map, ActionUIContext actionUIContext) {
                            String str;
                            String str2;
                            Map map2;
                            Map map3;
                            Map map4;
                            Map map5;
                            Intrinsics.checkNotNullParameter(action, "action");
                            C330710Cr4 c330710Cr4LJII = null;
                            if (map != null) {
                                Object obj = map.get("url");
                                if (obj instanceof String) {
                                    str = (String) obj;
                                } else {
                                    str = null;
                                }
                                Object obj2 = map.get("setting_key");
                                if (obj2 instanceof String) {
                                    str2 = (String) obj2;
                                } else {
                                    str2 = null;
                                }
                                Object obj3 = map.get("init_data");
                                if (obj3 instanceof Map) {
                                    map2 = (Map) obj3;
                                } else {
                                    map2 = null;
                                }
                                Object obj4 = map.get("log_data");
                                if (obj4 instanceof Map) {
                                    map3 = (Map) obj4;
                                } else {
                                    map3 = null;
                                }
                                Object obj5 = map.get("extra_data");
                                if (obj5 instanceof Map) {
                                    map4 = (Map) obj5;
                                } else {
                                    map4 = null;
                                }
                                Object obj6 = map.get("btm_fields");
                                if ((obj6 instanceof Map) && (map5 = (Map) obj6) != null) {
                                    c330710Cr4LJII = C0D0O.LJII(map5);
                                }
                                C332100CtJ c332100CtJ = new C332100CtJ(str, str2, map2, map3, map4, c330710Cr4LJII);
                                String strLJ = c332100CtJ.LJ();
                                if (strLJ != null && strLJ.length() != 0) {
                                    return CheckParamResult.Companion.normalResult(c332100CtJ);
                                }
                            }
                            return CheckParamResult.Companion.errorResult("url is empty");
                        }

                        @Override // com.bytedance.android.ecom.arch.slice.action.CommonActionHandler
                        public final void onHandle(ActionContext actionContext2, SlcCommonAction action, C332100CtJ c332100CtJ, ActionUIContext actionUIContext) throws JSONException {
                            JSONObject jSONObjectLIZ;
                            String strLJ;
                            int iFloatValue;
                            String strLIZIZ;
                            C334710CxW c334710CxW;
                            String strLIZ;
                            View view;
                            Map<String, Object> mapLIZ;
                            Object obj;
                            String string;
                            Float floatOrNull;
                            Object shopSetting;
                            C332100CtJ c332100CtJ2 = c332100CtJ;
                            Intrinsics.checkNotNullParameter(actionContext2, "actionContext");
                            Intrinsics.checkNotNullParameter(action, "action");
                            if (c332100CtJ2 != null) {
                                if (c332100CtJ2.LIZJ() != null) {
                                    jSONObjectLIZ = C280700Asb.LIZ(new JSONObject(c332100CtJ2.LIZJ()));
                                    jSONObjectLIZ.put("identifier", this.a.c);
                                } else {
                                    jSONObjectLIZ = C280700Asb.LIZ(new JSONObject());
                                    jSONObjectLIZ.put("identifier", this.a.c);
                                }
                                C334650CxQ c334650CxQ = C334650CxQ.LIZ;
                                CommonMeta commonMetaBl12 = this.a.bl1();
                                LinkedTreeMap<String, Object> linkedTreeMapIm1 = this.a.im1();
                                c334650CxQ.getClass();
                                JSONObject jSONObjectLIZ2 = C334650CxQ.LIZ(commonMetaBl12, linkedTreeMapIm1);
                                Map<String, Object> mapLIZLLL = c332100CtJ2.LIZLLL();
                                if (mapLIZLLL != null) {
                                    for (Map.Entry<String, Object> entry : mapLIZLLL.entrySet()) {
                                        jSONObjectLIZ2.put(entry.getKey(), entry.getValue());
                                    }
                                }
                                jSONObjectLIZ.put("log_data", jSONObjectLIZ2);
                                String str = c332100CtJ2.LIZIZ;
                                if (str != null) {
                                    Object objLJ = c332100CtJ2.LJ();
                                    if (objLJ == null) {
                                        objLJ = "";
                                    }
                                    try {
                                        if (OptSettingManager.autoAnalysisChangedConfig()) {
                                            Object obj2 = ExperimentEntityUtiilKt.setting(str, String.class, objLJ, Setting.INSTANCE.isSticky());
                                            if (obj2 == null) {
                                                Intrinsics.throwNpe();
                                            }
                                            shopSetting = OptSettingManager.getShopSetting(str, obj2, objLJ);
                                        } else {
                                            Object obj3 = ExperimentEntityUtiilKt.setting(str, String.class, objLJ, Setting.INSTANCE.isSticky());
                                            shopSetting = obj3;
                                            if (obj3 == null) {
                                                Intrinsics.throwNpe();
                                                shopSetting = obj3;
                                            }
                                        }
                                        objLJ = shopSetting;
                                    } catch (Throwable th) {
                                        CatcherTrace.reportThrowable(th, "c.b.a.sh.sl.act1.hyb17.hyb18", "oh", "java/lang/Throwable", ProfileManager.VERSION);
                                    }
                                    strLJ = (String) objLJ;
                                } else {
                                    strLJ = c332100CtJ2.LJ();
                                }
                                Map<String, Object> mapLIZIZ = c332100CtJ2.LIZIZ();
                                if (mapLIZIZ != null && (obj = mapLIZIZ.get("height_percent")) != null && (string = obj.toString()) != null && (floatOrNull = StringsKt__StringNumberConversionsJVMKt.toFloatOrNull(string)) != null) {
                                    iFloatValue = (int) floatOrNull.floatValue();
                                } else {
                                    iFloatValue = 0;
                                }
                                String strLIZIZ2 = null;
                                if (iFloatValue > 0) {
                                    if (strLJ != null) {
                                        strLJ = C5804027z.LIZ(strLJ, "height_percent", String.valueOf(iFloatValue));
                                    } else {
                                        strLJ = null;
                                    }
                                }
                                try {
                                    Map<String, Object> mapLIZIZ2 = c332100CtJ2.LIZIZ();
                                    if (mapLIZIZ2 != null) {
                                        for (Map.Entry<String, Object> entry2 : mapLIZIZ2.entrySet()) {
                                            String key = entry2.getKey();
                                            Object value = entry2.getValue();
                                            if (!Intrinsics.areEqual(key, "height_percent")) {
                                                if (strLJ != null) {
                                                    strLJ = C5804027z.LIZ(strLJ, key, value.toString());
                                                } else {
                                                    strLJ = null;
                                                }
                                            }
                                        }
                                    }
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.b.a.sh.sl.act1.hyb17.hyb18", "oh", "java/lang/Exception", ProfileManager.VERSION);
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("HybridDialogAction put schema params by kaisong ");
                                    sb.append(e);
                                    EnsureManager.ensureNotReachHere(StringBuilderCache.release(sb));
                                }
                                BcmParams bcmParams = new BcmParams();
                                C330710Cr4 c330710Cr4LIZ = c332100CtJ2.LIZ();
                                if (c330710Cr4LIZ != null && (mapLIZ = c330710Cr4LIZ.LIZ()) != null) {
                                    for (Map.Entry<String, Object> entry3 : mapLIZ.entrySet()) {
                                        bcmParams.put(entry3.getKey(), entry3.getValue());
                                    }
                                }
                                C330710Cr4 c330710Cr4LIZ2 = c332100CtJ2.LIZ();
                                if (c330710Cr4LIZ2 != null) {
                                    strLIZIZ = c330710Cr4LIZ2.LIZIZ();
                                } else {
                                    strLIZIZ = null;
                                }
                                if (StringUtilsKt.isNonNullOrEmpty(strLIZIZ)) {
                                    if (strLJ != null) {
                                        if (actionUIContext != null) {
                                            view = actionUIContext.getView();
                                        } else {
                                            view = null;
                                        }
                                        C330710Cr4 c330710Cr4LIZ3 = c332100CtJ2.LIZ();
                                        if (c330710Cr4LIZ3 != null) {
                                            strLIZIZ2 = c330710Cr4LIZ3.LIZIZ();
                                        }
                                        strLJ = C0D0O.LIZIZ(strLJ, view, strLIZIZ2, bcmParams);
                                    } else {
                                        return;
                                    }
                                }
                                if (strLJ != null) {
                                    boolean z = C335980CzZ.LIZ;
                                    String strLIZ2 = C335980CzZ.LIZ(this.a, strLJ);
                                    PdContext pdContext = this.a.L;
                                    if (pdContext != null && (c334710CxW = pdContext.LJIIJ) != null && (strLIZ = c334710CxW.LIZ(strLJ)) != null) {
                                        strLIZ2 = strLIZ;
                                    } else if (strLIZ2 == null) {
                                        return;
                                    }
                                    if (!TextUtils.isEmpty(strLIZ2) && !ECLiveHybridUtil.INSTANCE.isLiveHybridSchema(strLIZ2)) {
                                        ECRouterService.INSTANCE.openSchema(actionContext2.getActivity(), strLIZ2);
                                    } else {
                                        C334650CxQ.LIZIZ(actionContext2.getActivity(), strLIZ2, jSONObjectLIZ);
                                    }
                                }
                            }
                        }
                    };
                }
            });
            actionContext.registerCustomActionHandler("Pay", (ConfigPageAdapterComponent$setupUIAndConfigAdapter$1$2$9) new Function0<IActionHandler<SlcCommonAction>>() { // from class: com.bytedance.android.shopping.anchorv4.components.ConfigPageAdapterComponent$setupUIAndConfigAdapter$1$2$9
                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ IActionHandler<SlcCommonAction> invoke() {
                    return new CommonActionHandler<C325450Cia>() { // from class: X.0CiZ
                        @Override // com.bytedance.android.ecom.arch.slice.action.CommonActionHandler
                        public final CheckParamResult<C325450Cia> checkParam(SlcCommonAction action, Map<String, ? extends Object> map, ActionUIContext actionUIContext) {
                            String str;
                            String str2;
                            Intrinsics.checkNotNullParameter(action, "action");
                            if (map != null) {
                                Object obj = map.get("url");
                                if (obj instanceof String) {
                                    str = (String) obj;
                                } else {
                                    str = null;
                                }
                                Object obj2 = map.get("btm_id");
                                if (obj2 instanceof String) {
                                    str2 = (String) obj2;
                                } else {
                                    str2 = null;
                                }
                                C325450Cia c325450Cia = new C325450Cia(str, str2, IActionKt.asSlcAction(map.get("callback")));
                                String strLIZJ = c325450Cia.LIZJ();
                                if (strLIZJ != null && strLIZJ.length() != 0) {
                                    return CheckParamResult.Companion.normalResult(c325450Cia);
                                }
                            }
                            return CheckParamResult.Companion.errorResult("url is empty");
                        }

                        @Override // com.bytedance.android.ecom.arch.slice.action.CommonActionHandler
                        public final void onHandle(ActionContext actionContext2, SlcCommonAction action, C325450Cia c325450Cia, ActionUIContext actionUIContext) {
                            View view;
                            C325450Cia c325450Cia2 = c325450Cia;
                            Intrinsics.checkNotNullParameter(actionContext2, "actionContext");
                            Intrinsics.checkNotNullParameter(action, "action");
                            if (c325450Cia2 != null) {
                                String strLIZ = c325450Cia2.LIZ();
                                if (strLIZ != null && strLIZ.length() != 0) {
                                    BtmSDK btmSDK = BtmSDK.INSTANCE;
                                    BtmItemBuilder btmItemBuilder = new BtmItemBuilder(c325450Cia2.LIZ(), Boolean.TRUE);
                                    if (actionUIContext != null) {
                                        view = actionUIContext.getView();
                                    } else {
                                        view = null;
                                    }
                                    btmItemBuilder.withView(view);
                                    btmSDK.createBtmId(btmItemBuilder.build());
                                }
                                C2399551Ipq.LIZIZ.openPayLaterLynxDialog(actionContext2.getActivity(), c325450Cia2.LIZJ(), new ALambdaS230S0300000_7(c325450Cia2, actionContext2, actionUIContext, 40));
                            }
                        }
                    };
                }
            });
            actionContext.registerCustomActionHandler("PDPPublishEvent", AFLambdaS303S0000000_7.get$arr$(278));
            actionContext.registerCustomActionHandler("PDPJumpToDetailImagePageAction", new ALambdaS838S0100000_7(this, 231));
            actionContext.registerCustomActionHandler("PDPJumpToImagePageAction", new ALambdaS838S0100000_7(this, 232));
            actionContext.registerCustomActionHandler("Refresh", new ALambdaS838S0100000_7(this, 233));
            actionContext.registerCustomActionHandler("ReportActionRate", new ALambdaS838S0100000_7(this, 234));
            actionContext.registerCustomActionHandler("PdpMarketingService", new ALambdaS838S0100000_7(this, 235));
            actionContext.registerCustomActionHandler("StopCollapseDetail", new ALambdaS838S0100000_7(this, 236));
            actionContext.registerCustomActionHandler("Index", new ALambdaS838S0100000_7(this, 237));
            actionContext.registerCustomActionHandler("PDPSliceUpdate", new ALambdaS838S0100000_7(this, 238));
            actionContext.registerCustomActionHandler("PDPReturnToPdpShouldRefresh", new ALambdaS838S0100000_7(this, 239));
            actionContext.registerCustomActionHandler("PDPJumpToProductCommentPage", new ALambdaS838S0100000_7(this, 241));
            actionContext.registerCustomActionHandler("PDPOpenCommentItemPreview", new ALambdaS838S0100000_7(this, 242));
            actionContext.registerCustomActionHandler("PDPTakeoutLynxListener", new ALambdaS838S0100000_7(this, 243));
            actionContext.registerCustomActionHandler("PDPTakeoutRecommendMergeData", new ALambdaS838S0100000_7(this, 244));
            actionContext.registerCustomActionHandler("PDPInstantShopRecommendMergeData", new ALambdaS838S0100000_7(this, 245));
            actionContext.registerCustomActionHandler("PDPTakeoutLynxAddCart", new ALambdaS838S0100000_7(this, 246));
            actionContext.registerCustomActionHandler("PDPInstantHomeJumpBall", new ALambdaS838S0100000_7(this, 247));
            actionContext.registerCustomActionHandler("PDPJumpToBuyerShowWaterfallPage", new ALambdaS838S0100000_7(this, 248));
            actionContext.registerCustomActionHandler("PDPJumpToShopCommentPage", new ALambdaS838S0100000_7(this, 249));
            actionContext.registerCustomActionHandler("PDPRecommendGoodsClick", new ALambdaS838S0100000_7(this, 250));
            actionContext.registerCustomActionHandler("PDPRecommendGoodsShow", new ALambdaS838S0100000_7(this, 252));
            actionContext.registerCustomActionHandler("PDPRecommendGoodsScrollEvent", new ALambdaS838S0100000_7(this, 253));
            actionContext.registerCustomActionHandler("PDPRecommendGoodsScrollEvent", new ALambdaS838S0100000_7(this, 254));
            actionContext.registerCustomActionHandler("IESECUserTrackerServiceTrack", new ALambdaS838S0100000_7(this, 255));
            actionContext.registerCustomActionHandler("AdLabelTrack", new ALambdaS838S0100000_7(this, 256));
            actionContext.registerCustomActionHandler("PDPPopoverMask", new ALambdaS532S0200000_7(this, new C336430D0s(this.f), 43));
            actionContext.registerCustomActionHandler("AsyncFetchData", new ALambdaS838S0100000_7(this, 257));
            actionContext.registerCustomActionHandler("PDPTradeIn", new ALambdaS838S0100000_7(this, 258));
            actionContext.registerCustomActionHandler("PDPCheckLogin", AFLambdaS303S0000000_7.get$arr$(279));
            actionContext.registerCustomActionHandler("Fetch", new ALambdaS838S0100000_7(this, 259));
            actionContext.registerCustomActionHandler("PdpLawHint", AFLambdaS303S0000000_7.get$arr$(280));
            actionContext.registerCustomActionHandler("PdpOpenThird", new ALambdaS838S0100000_7(this, 261));
            actionContext.registerCustomActionHandler("PdpBuyWithoutCheck", new ALambdaS838S0100000_7(this, 262));
            actionContext.registerCustomActionHandler("PdpOpenSku", new ALambdaS838S0100000_7(this, 263));
            actionContext.registerCustomActionHandler("PdpOpenMiniApp", AFLambdaS303S0000000_7.get$arr$(281));
            actionContext.registerCustomActionHandler("PdpAppoint", AFLambdaS303S0000000_7.get$arr$(282));
            actionContext.registerCustomActionHandler("PDPUpdateGlobalDataAction", new ALambdaS838S0100000_7(this, 264));
            actionContext.registerCustomActionHandler("PdpDepositAppoint", new ALambdaS838S0100000_7(this, 265));
            actionContext.registerCustomActionHandler("SendClosePdpEvent", AFLambdaS303S0000000_7.get$arr$(283));
            actionContext.registerCustomActionHandler("PdpDrill", AFLambdaS303S0000000_7.get$arr$(284));
            final AnchorV4VM anchorV4VM = this.f;
            ?? r4 = new CommonActionHandler<Map<String, ? extends Object>>(anchorV4VM) { // from class: X.0Cja
                public final AnchorV4VM a;

                {
                    Intrinsics.checkNotNullParameter(anchorV4VM, "anchorV4VM");
                    this.a = anchorV4VM;
                }

                @Override // com.bytedance.android.ecom.arch.slice.action.CommonActionHandler
                public final CheckParamResult<Map<String, ? extends Object>> checkParam(SlcCommonAction action, Map<String, ? extends Object> map, ActionUIContext actionUIContext) {
                    String str;
                    String str2;
                    Intrinsics.checkNotNullParameter(action, "action");
                    Object obj = null;
                    if (Intrinsics.areEqual(action.getType(), "HeadJump")) {
                        if (map != null) {
                            obj = map.get("url");
                        }
                        if ((obj instanceof String) && (str2 = (String) obj) != null && str2.length() != 0) {
                            if (map == null || map.get("btm_fields") == null) {
                                return CheckParamResult.Companion.warningResult("btm_fields is nil", map);
                            }
                        } else {
                            return CheckParamResult.Companion.errorResult("url is nil");
                        }
                    } else if (Intrinsics.areEqual(action.getType(), "HeadTrack")) {
                        if (map != null) {
                            obj = map.get("event_name");
                        }
                        if (!(obj instanceof String) || (str = (String) obj) == null || str.length() == 0) {
                            return CheckParamResult.Companion.errorResult("event_name is nil");
                        }
                    }
                    return CheckParamResult.Companion.normalResult(map);
                }

                @Override // com.bytedance.android.ecom.arch.slice.action.CommonActionHandler
                public final void onHandle(ActionContext actionContext2, SlcCommonAction action, Map<String, ? extends Object> map, ActionUIContext actionUIContext) {
                    View view;
                    Map<String, ? extends Object> map2 = map;
                    Intrinsics.checkNotNullParameter(actionContext2, "actionContext");
                    Intrinsics.checkNotNullParameter(action, "action");
                    InterfaceC330420Cqb interfaceC330420CqbMl1 = this.a.ml1();
                    if (interfaceC330420CqbMl1 != null) {
                        Map<String, ? extends Object> extraTrackParams = null;
                        if (actionUIContext != null) {
                            view = actionUIContext.getView();
                        } else {
                            view = null;
                        }
                        String type = action.getType();
                        if (actionUIContext != null) {
                            extraTrackParams = actionUIContext.getExtraTrackParams();
                        }
                        interfaceC330420CqbMl1.ny(view, type, map2, extraTrackParams);
                    }
                }
            };
            actionContext.registerCustomActionHandler("HeadJump", new ALambdaS838S0100000_7((C326070Cja) r4, 267));
            actionContext.registerCustomActionHandler("HeadTrack", new ALambdaS838S0100000_7((C326070Cja) r4, 268));
            actionContext.registerCustomActionHandler("HeadPreview", new ALambdaS838S0100000_7((C326070Cja) r4, 269));
            actionContext.registerCustomActionHandler("HeadScrollToIndex", new ALambdaS838S0100000_7((C326070Cja) r4, 270));
            actionContext.registerCustomActionHandler("PdpAddCart", new ALambdaS838S0100000_7(this, 271));
            actionContext.registerCustomActionHandler("PdpAddCartAnimation", AFLambdaS303S0000000_7.get$arr$(285));
            actionContext.registerCustomActionHandler("PdpToast", new ALambdaS838S0100000_7(this, 272));
            actionContext.registerCustomActionHandler("PdpUpdateCartNum", AFLambdaS303S0000000_7.get$arr$(286));
            actionContext.registerCustomActionHandler("PdpDelayAction", AFLambdaS303S0000000_7.get$arr$(287));
            actionContext.registerCustomActionHandler("PdpAddCartSuccessPopup", AFLambdaS303S0000000_7.get$arr$(288));
            actionContext.registerCustomActionHandler("toast", AFLambdaS303S0000000_7.get$arr$(289));
            actionContext.registerCustomActionHandler("PDPPreloadLynxCards", new ALambdaS838S0100000_7(this, 273));
            actionContext.registerCustomActionHandler("PdpClickNavTab", new ALambdaS838S0100000_7(this, 274));
            actionContext.registerCustomActionHandler("PdpClose", new ALambdaS838S0100000_7(this, 275));
            actionContext.registerCustomActionHandler("PdpClickCollect", new ALambdaS838S0100000_7(this, 276));
            actionContext.registerCustomActionHandler("PdpClickSearch", new ALambdaS838S0100000_7(this, 277));
            actionContext.registerCustomActionHandler("PdpClickSearchBar", new ALambdaS838S0100000_7(this, 278));
            actionContext.registerCustomActionHandler("PdpTitleToTwoLines", new ALambdaS838S0100000_7(this, 279));
            actionContext.registerCustomActionHandler("PdpClickShare", new ALambdaS838S0100000_7(this, 280));
            actionContext.registerCustomActionHandler("PdpCountDown", new ALambdaS838S0100000_7(this, 281));
            actionContext.registerCustomActionHandler("PdpClickReturnToTop", new ALambdaS838S0100000_7(this, 282));
            actionContext.registerCustomActionHandler("PdpLongPressReturnToTop", new ALambdaS838S0100000_7(this, 283));
            actionContext.registerCustomActionHandler("PdpClickShopEntry", new ALambdaS838S0100000_7(this, 284));
        }
        return anchorV4AdapterLJIIL;
    }

    @Override // X.InterfaceC325800Cj9
    public final void LJIL(Map<String, SlcElement> map) {
        if (map != null) {
            LJIIL().I.getTemplateStore().addTemplate(map);
        }
    }

    public final ViewGroup LJJL(RecyclerView recyclerView) {
        C331740Csj c331740Csj;
        C327560Clz c327560Clz;
        PdContext pdContext = this.f.L;
        if (pdContext != null && (c331740Csj = pdContext.LJFF) != null && (c327560Clz = c331740Csj.LJIIIIZZ) != null) {
            return c327560Clz;
        }
        return recyclerView;
    }

    public static boolean LJJLIIIJILLIZJL(ISlcAdapterItem iSlcAdapterItem) {
        if (!(iSlcAdapterItem instanceof VOIdentifier)) {
            return false;
        }
        return Intrinsics.areEqual(((VOIdentifier) iSlcAdapterItem).identifier(), ComponentIDs.SHOP_CONFIGURED_GOODS.getId());
    }

    public static boolean LJJLIIIJJI(ISlcAdapterItem iSlcAdapterItem) {
        if ((iSlcAdapterItem instanceof VOIdentifier) && Intrinsics.areEqual(((VOIdentifier) iSlcAdapterItem).identifier(), ComponentIDs.SHOP_COUPONS.getId())) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC325800Cj9
    public final void LJJIIJ(int i) {
        VisibleLogManager visibleLogManager = LJIIL().A;
        visibleLogManager.LJ = i;
        if (i != -1) {
            ((Handler) visibleLogManager.LIZIZ.getValue()).post(new RunnableC327040Cl9(visibleLogManager));
        }
    }

    public static boolean LJJLIIIJJIZ(ISlcAdapterItem iSlcAdapterItem) {
        if (!(iSlcAdapterItem instanceof VOIdentifier)) {
            return true;
        }
        if ((!(iSlcAdapterItem instanceof C0CZY) || iSlcAdapterItem == null) && (!(iSlcAdapterItem instanceof C0CZX) || iSlcAdapterItem == null)) {
            return true;
        }
        String strIdentifier = ((VOIdentifier) iSlcAdapterItem).identifier();
        if (!Intrinsics.areEqual(strIdentifier, ComponentIDs.EP_REGISTER.getId()) && !Intrinsics.areEqual(strIdentifier, ComponentIDs.ABOVE_GUL.getId())) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC325800Cj9
    public final void LJJIIJZLJL(Map<String, ? extends Object> map) {
        ActionContext actionContext;
        if (map != null && (!map.isEmpty()) && (actionContext = LJIIL().I.getActionContext()) != null) {
            C0CXH.LIZLLL.getClass();
            SlcCommonAction slcCommonActionLIZ = C324500Ch3.LIZ("SupermarketPopSellPointHighlight", null, map);
            ActionUIContext actionUIContext = new ActionUIContext(null, null, null, 4, null);
            ActionExtensionKt.setSlcContext(actionUIContext, LJIIL().I);
            actionContext.handleAction(slcCommonActionLIZ, actionUIContext, null);
        }
    }

    @Override // X.InterfaceC325800Cj9
    public final void LJJIJIIJIL(float f) {
        Function0<Unit> function0;
        if (f < 0.0f) {
            return;
        }
        if (this.x != f) {
            ActionContext actionContext = LJIIL().I.getActionContext();
            if (actionContext != null) {
                C324500Ch3 c324500Ch3 = C0CXH.LIZLLL;
                Map mapMapOf = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("offset", Float.valueOf(f)));
                c324500Ch3.getClass();
                SlcCommonAction slcCommonActionLIZ = C324500Ch3.LIZ("BaseInfoOffset", null, mapMapOf);
                ActionUIContext actionUIContext = new ActionUIContext(null, null, null, 4, null);
                ActionExtensionKt.setSlcContext(actionUIContext, LJIIL().I);
                actionContext.handleAction(slcCommonActionLIZ, actionUIContext, null);
            }
            this.x = f;
        }
        if (f > 0.0f && (function0 = this.q) != null) {
            function0.invoke();
        }
    }

    @Override // X.InterfaceC325800Cj9
    public final void LJIJI(List<SameGoodsItem> list) {
        String findSameSchema;
        FindSameGoodsStruct fullScreenFindSame;
        if (list == null) {
            return;
        }
        AnchorV4VM anchorV4VM = this.f;
        if (anchorV4VM.u1) {
            this.f7035m = false;
            anchorV4VM.u1 = false;
        }
        if (this.f7035m) {
            return;
        }
        CommonMeta commonMetaBl1 = anchorV4VM.bl1();
        if (commonMetaBl1 == null || (fullScreenFindSame = commonMetaBl1.getFullScreenFindSame()) == null || (findSameSchema = fullScreenFindSame.getFindSameSchema()) == null) {
            findSameSchema = "";
        }
        if (findSameSchema.length() != 0 && list.size() > 3) {
            Uri.Builder builderBuildUpon = Uri.parse(findSameSchema).buildUpon();
            JSONArray jSONArray = new JSONArray();
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                jSONArray.put(FastJSONObject.anyToJSONObject(GsonUtil.LIZ(), it.next()));
            }
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("products", jSONArray);
            AnchorV4DataManager.LIZ.getClass();
            jSONObject.put("identifier", AnchorV4DataManager.LJ);
            builderBuildUpon.appendQueryParameter("mega_object", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject)).appendQueryParameter("click_lynx_time_stamp", String.valueOf(System.currentTimeMillis()));
            FragmentActivity fragmentActivity = this.g;
            String string = builderBuildUpon.build().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            ECLiveHybridUtil.LIZLLL(fragmentActivity, string, null, false, false);
            this.f7035m = true;
        }
    }

    public final void LJJJZ(List<? extends ISlice> list) {
        IAction iAction;
        ActionContext actionContext;
        IAction iAction2;
        String sliceId;
        if (list != null) {
            for (ISlice iSlice : list) {
                if (iSlice instanceof TemplateSlice) {
                    TemplateSlice templateSlice = (TemplateSlice) iSlice;
                    HashMap<String, IAction> actionMap = templateSlice.getActionMap();
                    if (actionMap != null && (iAction2 = actionMap.get("async_fetch_data_action")) != null && (sliceId = templateSlice.getSliceId()) != null) {
                        Map<String, Object> config = templateSlice.getConfig();
                        if (config != null && Intrinsics.areEqual(config.get("ban_refresh"), Boolean.TRUE) && Intrinsics.areEqual(this.f.P3.get(sliceId), Boolean.TRUE)) {
                            return;
                        }
                        AnchorV4VM anchorV4VM = this.f;
                        if (!anchorV4VM.x1 && !anchorV4VM.V3.add(sliceId)) {
                            return;
                        }
                        ActionContext actionContext2 = LJIIL().I.getActionContext();
                        if (actionContext2 != null) {
                            ActionUIContext actionUIContext = new ActionUIContext(null, null, null, 4, null);
                            ActionExtensionKt.setSlcContext(actionUIContext, LJIIL().I);
                            ActionExtensionKt.setSlice(actionUIContext, iSlice);
                            actionContext2.handleAction(iAction2, actionUIContext, null);
                        }
                    }
                    HashMap<String, IAction> actionMap2 = templateSlice.getActionMap();
                    if (actionMap2 != null && (iAction = actionMap2.get("takeout_lynx_listener")) != null && (actionContext = LJIIL().I.getActionContext()) != null) {
                        ActionUIContext actionUIContext2 = new ActionUIContext(null, null, null, 4, null);
                        ActionExtensionKt.setSlcContext(actionUIContext2, LJIIL().I);
                        ActionExtensionKt.setSlice(actionUIContext2, iSlice);
                        actionContext.handleAction(iAction, actionUIContext2, null);
                    }
                } else if (iSlice instanceof SliceGroup) {
                    LJJJZ(((SliceGroup) iSlice).getSlices());
                }
            }
        }
    }

    public final void LJJLIIIJL(int i) {
        Object shopSetting;
        ViewGroup viewGroupLJJL = LJJL(this.c);
        if (viewGroupLJJL != null) {
            viewGroupLJJL.setPadding(viewGroupLJJL.getPaddingLeft(), viewGroupLJJL.getPaddingTop(), viewGroupLJJL.getPaddingRight(), i);
            if (viewGroupLJJL instanceof C327560Clz) {
                Object shopSetting2 = Boolean.TRUE;
                if (!C336040Czf.LIZ()) {
                    try {
                        if (OptSettingManager.autoAnalysisChangedConfig()) {
                            Object obj = ExperimentEntityUtiilKt.setting("ec_pdp_fix_scroll_view_padding_issue", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                            if (obj == null) {
                                Intrinsics.throwNpe();
                            }
                            shopSetting2 = OptSettingManager.getShopSetting("ec_pdp_fix_scroll_view_padding_issue", obj, shopSetting2);
                        } else {
                            shopSetting = ExperimentEntityUtiilKt.setting("ec_pdp_fix_scroll_view_padding_issue", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                            if (shopSetting == null) {
                                Intrinsics.throwNpe();
                            }
                            shopSetting2 = shopSetting;
                        }
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ece", "getEC_PDP_FIX_SCROLL_LAYOUT_ISSUE", "java/lang/Throwable", ProfileManager.VERSION);
                    }
                } else {
                    try {
                        shopSetting = C336040Czf.LIZLLL.get("ec_pdp_fix_scroll_view_padding_issue");
                        if (shopSetting == null || !(shopSetting instanceof Boolean)) {
                            try {
                                if (OptSettingManager.autoAnalysisChangedConfig()) {
                                    Object obj2 = ExperimentEntityUtiilKt.setting("ec_pdp_fix_scroll_view_padding_issue", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                                    if (obj2 == null) {
                                        Intrinsics.throwNpe();
                                    }
                                    shopSetting = OptSettingManager.getShopSetting("ec_pdp_fix_scroll_view_padding_issue", obj2, shopSetting2);
                                } else {
                                    shopSetting = ExperimentEntityUtiilKt.setting("ec_pdp_fix_scroll_view_padding_issue", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                                    if (shopSetting == null) {
                                        Intrinsics.throwNpe();
                                    }
                                }
                            } catch (Throwable th2) {
                                CatcherTrace.reportThrowable(th2, "c.b.a.e.co.ab.ece", "getEC_PDP_FIX_SCROLL_LAYOUT_ISSUE", "java/lang/Throwable", ProfileManager.VERSION);
                                shopSetting = shopSetting2;
                            }
                            C336040Czf.LIZLLL.put("ec_pdp_fix_scroll_view_padding_issue", shopSetting);
                        }
                        shopSetting2 = shopSetting;
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.e.co.ab.ece", "getEC_PDP_FIX_SCROLL_LAYOUT_ISSUE", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
                if (((Boolean) shopSetting2).booleanValue()) {
                    ((C331970Ct6) viewGroupLJJL).a.requestLayout();
                }
            }
        }
    }

    public /* synthetic */ ConfigPageAdapterComponent(RecyclerView recyclerView, LifecycleOwner lifecycleOwner, AnchorV4VM anchorV4VM, FragmentActivity fragmentActivity, FragmentManager fragmentManager, View view, View view2, FrameLayout frameLayout) {
        this(recyclerView, null, lifecycleOwner, anchorV4VM, fragmentActivity, fragmentManager, view, view2, frameLayout);
    }

    public ConfigPageAdapterComponent(RecyclerView recyclerView, Window window, LifecycleOwner lifecycleOwner, AnchorV4VM anchorV4VM, FragmentActivity context, FragmentManager fragmentManager, View view, View view2, FrameLayout frameLayout) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(anchorV4VM, "anchorV4VM");
        Intrinsics.checkNotNullParameter(context, "context");
        this.c = recyclerView;
        this.d = window;
        this.e = lifecycleOwner;
        this.f = anchorV4VM;
        this.g = context;
        this.h = fragmentManager;
        this.i = view;
        this.j = view2;
        this.k = frameLayout;
        this.l = LazyKt__LazyJVMKt.lazy(AFLambdaS303S0000000_7.get$arr$(277));
        this.o = new C327710CmE(0);
        this.r = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 230));
        this.s = LazyKt__LazyJVMKt.lazy(new Function0<AnchorV4Adapter>() { // from class: com.bytedance.android.shopping.anchorv4.components.ConfigPageAdapterComponent$theAdapter$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ AnchorV4Adapter invoke() {
                String sceneName;
                V4NativeParams nativeParams;
                ConfigPageAdapterComponent configPageAdapterComponent = this.this$0;
                LifecycleOwner lifecycleOwner2 = configPageAdapterComponent.e;
                RecyclerView recyclerView2 = configPageAdapterComponent.c;
                if (recyclerView2 != null) {
                    FragmentActivity fragmentActivity = configPageAdapterComponent.g;
                    VisibleLogManager visibleLogManagerTm1 = configPageAdapterComponent.f.tm1();
                    GULShowManager gULShowManagerLl1 = this.this$0.f.ll1();
                    ConfigPageAdapterComponent configPageAdapterComponent2 = this.this$0;
                    AnchorV4Adapter anchorV4Adapter = new AnchorV4Adapter(lifecycleOwner2, configPageAdapterComponent, recyclerView2, fragmentActivity, visibleLogManagerTm1, gULShowManagerLl1, configPageAdapterComponent2.h, configPageAdapterComponent2.f);
                    final ConfigPageAdapterComponent configPageAdapterComponent3 = this.this$0;
                    configPageAdapterComponent3.getClass();
                    anchorV4Adapter.setShowFooter(true);
                    anchorV4Adapter.c = C333640Cvn.LIZIZ(R.color.TextReverse3);
                    anchorV4Adapter.b = C333640Cvn.LIZIZ(R.color.TextReverse3);
                    anchorV4Adapter.g = C357840Dtj.LIZIZ(50);
                    anchorV4Adapter.L = new Function1<RecyclerView.ViewHolder, Unit>() { // from class: com.bytedance.android.shopping.anchorv4.components.ConfigPageAdapterComponent$monitorRecyclerView$1
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(RecyclerView.ViewHolder viewHolder) {
                            BasePdpMessageOptWorker basePdpMessageOptWorker;
                            RecyclerView.ViewHolder it = viewHolder;
                            Intrinsics.checkNotNullParameter(it, "it");
                            boolean z = PdpMessageOpt.LIZ;
                            AnchorV4VM anchorV4VM2 = configPageAdapterComponent3.f;
                            String str = anchorV4VM2.c;
                            boolean z2 = !anchorV4VM2.pl1().LJJIIJ;
                            if (Intrinsics.areEqual(str, PdpMessageOpt.LIZJ) && (basePdpMessageOptWorker = PdpMessageOpt.LIZLLL) != null) {
                                basePdpMessageOptWorker.LIZJ(z2);
                            }
                            PdpTaskManager pdpTaskManager = configPageAdapterComponent3.f.P2;
                            synchronized (pdpTaskManager) {
                                pdpTaskManager.LIZJ(0, null, null);
                                pdpTaskManager.LIZIZ = true;
                            }
                            return Unit.INSTANCE;
                        }
                    };
                    anchorV4Adapter.M = new ALambdaS480S0200000_7(configPageAdapterComponent3, anchorV4Adapter, 29);
                    RecyclerView recyclerView3 = configPageAdapterComponent3.c;
                    if (recyclerView3 != null) {
                        if (configPageAdapterComponent3.f.sl1().LIZ) {
                            sceneName = MonitorScenes.FPS_SCENE_EC_PRODUCT_DETAIL_FULL_SCREEN.getSceneName();
                        } else {
                            AnchorV4Param anchorV4Param = configPageAdapterComponent3.f.e;
                            if (anchorV4Param != null && (nativeParams = anchorV4Param.getNativeParams()) != null && nativeParams.getFromLive()) {
                                sceneName = MonitorScenes.FPS_SCENE_EC_PRODUCT_DETAIL_HALF_SCREEN_LIVE.getSceneName();
                            } else {
                                sceneName = MonitorScenes.FPS_SCENE_EC_PRODUCT_DETAIL_HALF_SCREEN.getSceneName();
                            }
                        }
                        FpsMonitorFactory.Companion companion = FpsMonitorFactory.Companion;
                        MonitorSceneWrapper monitorSceneWrapper = new MonitorSceneWrapper(sceneName, null);
                        companion.getClass();
                        FpsMonitorFactory.Companion.LIZJ(monitorSceneWrapper).startRecyclerView(recyclerView3);
                        Window window2 = configPageAdapterComponent3.d;
                        if (window2 != null) {
                            C0E24 c0e24LIZJ = FpsMonitorFactory.Companion.LIZJ(new MonitorSceneWrapper(sceneName, null));
                            IFpsMonitorService iFpsMonitorService = (IFpsMonitorService) ECSdk.INSTANCE.getService(IFpsMonitorService.class);
                            if (iFpsMonitorService != null) {
                                iFpsMonitorService.setWindow(c0e24LIZJ.LIZ.getSceneName(), window2);
                            }
                        }
                    }
                    anchorV4Adapter.showLoadMoreLoading();
                    return anchorV4Adapter;
                }
                "Required value was null.".toString();
                throw new IllegalStateException("Required value was null.");
            }
        });
        this.f7036t = LazyKt__LazyJVMKt.lazy(new Function0<AnchorV3GridLayoutManager>() { // from class: com.bytedance.android.shopping.anchorv4.components.ConfigPageAdapterComponent$theLayoutManager$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ AnchorV3GridLayoutManager invoke() {
                AnchorV3GridLayoutManager anchorV3GridLayoutManager = new AnchorV3GridLayoutManager();
                anchorV3GridLayoutManager.b = this.this$0.f.v2;
                return anchorV3GridLayoutManager;
            }
        });
        this.u = LazyKt__LazyJVMKt.lazy((ConfigPageAdapterComponent$theGULTitleVO$2) new Function0<C320900CbF>() { // from class: com.bytedance.android.shopping.anchorv4.components.ConfigPageAdapterComponent$theGULTitleVO$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ C320900CbF invoke() {
                return new C320900CbF(C0CSQ.LIZ, true);
            }
        });
        this.v = new ASListenerS3S0100000_7(this, 5);
        PdpTaskManager pdpTaskManager = anchorV4VM.P2;
        C0D3Q c0d3q = new C0D3Q() { // from class: X.0ClK
            @Override // X.C0D3Q
            public final void LIZLLL() {
                try {
                    JSONObject jSONObjectLIZIZ = C327200ClP.LIZIZ(this.LJ.f);
                    if (jSONObjectLIZIZ != null) {
                        ConfigPageAdapterComponent configPageAdapterComponent = this.LJ;
                        new PdpPendantHandler(configPageAdapterComponent.f, configPageAdapterComponent.g, configPageAdapterComponent.i).LIZ(jSONObjectLIZIZ);
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.sh.anc1.com7.ConfigPageAdapterComponent$1", "oexe", "java/lang/Throwable", ProfileManager.VERSION);
                    ECExceptionMonitor.ensureNotReachHere(th);
                }
            }

            {
                super(3);
            }
        };
        TransmitHandler transmitHandler = PdpTaskManager.LJIIJ;
        pdpTaskManager.LJII(c0d3q, false);
        this.w = true;
    }

    @Override // X.InterfaceC325800Cj9
    public final void LJJIJIL(C327490Cls c327490Cls, PromotionRecommendResponse promotionRecommendResponse, C326790Ckk c326790Ckk, C0CWZ c0cwz, List list, List list2, List list3, List list4, List list5) {
        List listFilterNotNull;
        boolean z;
        List<RecommendInShopProductStruct> products;
        PromotionReInShopProductStruct baseInfo;
        C319280CWt c319280CWt;
        String componentId;
        ComponentDTO componentDTO;
        C334970Cxw c334970CxwLIZ;
        C0CZY c0czy;
        ComponentDTO componentDTO2;
        boolean z2;
        boolean z3;
        String sliceId;
        ISlice iSlice;
        Object next;
        AnchorV4HeadV2VO anchorV4HeadV2VO;
        boolean z4;
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            listFilterNotNull = CollectionsKt___CollectionsKt.filterNotNull(list);
        } else {
            listFilterNotNull = null;
        }
        if (C337140D3l.LJI() && list != null) {
            Iterator it = list.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (next instanceof AnchorV4HeadV2VO) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            ISlcAdapterItem iSlcAdapterItem = (ISlcAdapterItem) next;
            if (iSlcAdapterItem != null && (iSlcAdapterItem instanceof AnchorV4HeadV2VO) && (anchorV4HeadV2VO = (AnchorV4HeadV2VO) iSlcAdapterItem) != null) {
                C327330Clc c327330Clc = TabBindAndScrollReactComponent.H;
                if (anchorV4HeadV2VO.getSizeType() == 1) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                RecyclerView recyclerView = this.c;
                AnchorV4VM anchorV4VM = this.f;
                boolean z5 = anchorV4VM.M;
                c327330Clc.getClass();
                C327330Clc.LIZ(z4, recyclerView, z5, anchorV4VM);
            }
        }
        if (c326790Ckk != null && c326790Ckk.LIZ) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            if (listFilterNotNull != null) {
                ArrayList arrayList2 = new ArrayList();
                for (Object obj : listFilterNotNull) {
                    ISlcAdapterItem iSlcAdapterItem2 = (ISlcAdapterItem) obj;
                    List<String> list6 = c326790Ckk.LIZIZ;
                    if (!(iSlcAdapterItem2 instanceof AnchorV4HeadVO) && !(iSlcAdapterItem2 instanceof C0CWW) && !(iSlcAdapterItem2 instanceof AnchorV4HeadV2VO)) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    if (list6 == null || ((list6 instanceof Collection) && list6.isEmpty())) {
                        z3 = false;
                    } else {
                        for (Object obj2 : list6) {
                            if ((iSlcAdapterItem2 instanceof ISlice) && (iSlice = (ISlice) iSlcAdapterItem2) != null) {
                                sliceId = iSlice.getSliceId();
                            } else {
                                sliceId = null;
                            }
                            if (Intrinsics.areEqual(obj2, sliceId)) {
                                z3 = true;
                                break;
                            }
                        }
                        z3 = false;
                    }
                    if (z2 || z3) {
                        arrayList2.add(obj);
                    }
                }
                Iterator it2 = arrayList2.iterator();
                while (it2.hasNext()) {
                    arrayList.add(it2.next());
                }
            }
        } else {
            if (listFilterNotNull != null) {
                ArrayList arrayList3 = new ArrayList();
                for (Object obj3 : listFilterNotNull) {
                    ISlcAdapterItem iSlcAdapterItem3 = (ISlcAdapterItem) obj3;
                    if (LJJLIIIJJIZ(iSlcAdapterItem3) && !LJJLIIIJILLIZJL(iSlcAdapterItem3) && !LJJLIIIJJI(iSlcAdapterItem3)) {
                        arrayList3.add(obj3);
                    }
                }
                Iterator it3 = arrayList3.iterator();
                while (it3.hasNext()) {
                    arrayList.add(it3.next());
                }
            }
            if (c0cwz != null) {
                arrayList.add(c0cwz);
            }
            if (listFilterNotNull != null) {
                Iterator it4 = listFilterNotNull.iterator();
                while (true) {
                    if (!it4.hasNext()) {
                        break;
                    }
                    Object next2 = it4.next();
                    if (LJJLIIIJJI((ISlcAdapterItem) next2)) {
                        if (next2 != null) {
                            arrayList.add(next2);
                        }
                    }
                }
                Iterator it5 = listFilterNotNull.iterator();
                while (true) {
                    if (!it5.hasNext()) {
                        break;
                    }
                    Object next3 = it5.next();
                    if (LJJLIIIJILLIZJL((ISlcAdapterItem) next3)) {
                        if (next3 != null) {
                            arrayList.add(next3);
                        }
                    }
                }
            }
            if (list2 != null) {
                Iterator it6 = list2.iterator();
                while (it6.hasNext()) {
                    arrayList.add(it6.next());
                }
            }
            if (list3 != null) {
                Iterator it7 = list3.iterator();
                while (it7.hasNext()) {
                    arrayList.add(it7.next());
                }
            }
            if (listFilterNotNull != null) {
                ArrayList arrayList4 = new ArrayList();
                for (Object obj4 : listFilterNotNull) {
                    ISlcAdapterItem iSlcAdapterItem4 = (ISlcAdapterItem) obj4;
                    if (!LJJLIIIJJIZ(iSlcAdapterItem4) && !LJJLIIIJILLIZJL(iSlcAdapterItem4) && !LJJLIIIJJI(iSlcAdapterItem4)) {
                        arrayList4.add(obj4);
                    }
                }
                Iterator it8 = arrayList4.iterator();
                while (it8.hasNext()) {
                    arrayList.add(it8.next());
                }
            }
            if (promotionRecommendResponse != null && (products = promotionRecommendResponse.getProducts()) != null && !products.isEmpty()) {
                Iterator it9 = arrayList.iterator();
                int i = 0;
                while (true) {
                    if (!it9.hasNext()) {
                        break;
                    }
                    if (it9.next() instanceof C319280CWt) {
                        if (i >= 0) {
                            Object orNull = CollectionsKt___CollectionsKt.getOrNull(arrayList, i);
                            if ((orNull instanceof C319280CWt) && (c319280CWt = (C319280CWt) orNull) != null) {
                                arrayList.set(i, new C319280CWt(c319280CWt.b, c319280CWt.c, products, c319280CWt.e));
                            }
                            if (products != null) {
                                for (RecommendInShopProductStruct recommendInShopProductStruct : products) {
                                    if (recommendInShopProductStruct != null && (baseInfo = recommendInShopProductStruct.getBaseInfo()) != null) {
                                        baseInfo.setImageMonitorMeta(new ImageMonitorMeta("ec_detail", "ec_store_recommend_image"));
                                    }
                                }
                            }
                        }
                    } else {
                        i++;
                    }
                }
                JsonUtils jsonUtils = JsonUtils.INSTANCE;
                Pair[] pairArr = new Pair[2];
                pairArr[0] = TuplesKt.to("products", products);
                String shopUrl = promotionRecommendResponse.getShopUrl();
                if (shopUrl == null) {
                    shopUrl = "";
                }
                pairArr[1] = TuplesKt.to("shop_url", shopUrl);
                Map<String, Object> mapJsonToMap = jsonUtils.jsonToMap(ECHybridGsonUtilKt.toJSONObject(MapsKt__MapsKt.mapOf(pairArr)));
                ActionContext actionContext = LJIIL().I.getActionContext();
                if (actionContext != null) {
                    C0CXH.LIZLLL.getClass();
                    SlcCommonAction slcCommonActionLIZ = C324500Ch3.LIZ("shop_recommend", listFilterNotNull, mapJsonToMap);
                    ActionUIContext actionUIContext = new ActionUIContext(null, null, null, 4, null);
                    ActionExtensionKt.setSlcContext(actionUIContext, LJIIL().I);
                    actionContext.handleAction(slcCommonActionLIZ, actionUIContext, null);
                }
            }
        }
        if ((list4 != null && (!list4.isEmpty())) || (c327490Cls != null && c327490Cls.b)) {
            arrayList.add(this.u.getValue());
        }
        if (!C334320Cwt.LIZLLL) {
            if (list4 != null) {
                Iterator it10 = list4.iterator();
                while (it10.hasNext()) {
                    arrayList.add(it10.next());
                }
            }
        } else if (c327490Cls != null && c327490Cls.b) {
            arrayList.add(c327490Cls);
        }
        if (list5 != null && (!list5.isEmpty())) {
            Iterator it11 = list5.iterator();
            while (it11.hasNext()) {
                arrayList.add(it11.next());
            }
        }
        AnchorV4Adapter anchorV4AdapterLJIIL = LJIIL();
        List<ISlcAdapterItem> listGenAdapterList = SlcAdapterHelper.Companion.genAdapterList(arrayList);
        ArrayList arrayList5 = new ArrayList();
        if (ECExperiments.LJJIIZI() == 1) {
            ArrayList arrayList6 = new ArrayList();
            for (Object obj5 : listGenAdapterList) {
                ISlcAdapterItem iSlcAdapterItem5 = (ISlcAdapterItem) obj5;
                if (!(iSlcAdapterItem5 instanceof C0CZY) || (c0czy = (C0CZY) iSlcAdapterItem5) == null || (componentDTO2 = c0czy.f) == null || (!Intrinsics.areEqual(componentDTO2.isHide(), Boolean.TRUE))) {
                    arrayList6.add(obj5);
                }
            }
            Iterator it12 = arrayList6.iterator();
            while (it12.hasNext()) {
                arrayList5.add(it12.next());
            }
        } else {
            for (ISlcAdapterItem iSlcAdapterItem6 : listGenAdapterList) {
                if (iSlcAdapterItem6 instanceof C0CZY) {
                    ComponentDTO componentDTO3 = ((C0CZY) iSlcAdapterItem6).f;
                    if (componentDTO3 != null) {
                        componentId = componentDTO3.getComponentId();
                    } else {
                        componentId = null;
                    }
                    if (Intrinsics.areEqual(componentId, "id_above_pd") && this.f.pl1().LJIL) {
                        arrayList5.add(iSlcAdapterItem6);
                    } else {
                        C0CZY c0czy2 = (C0CZY) iSlcAdapterItem6;
                        if (c0czy2 == null || (componentDTO = c0czy2.f) == null || !Intrinsics.areEqual(componentDTO.isHide(), Boolean.TRUE)) {
                        }
                    }
                }
                arrayList5.add(iSlcAdapterItem6);
            }
        }
        anchorV4AdapterLJIIL.submitList(arrayList5, new ALambdaS281S0300000_7(this, (ConfigPageAdapterComponent) arrayList, (List<ISlcAdapterItem>) c327490Cls, (C327490Cls) 17));
        if (CollectionUtils.isEmpty(list5)) {
            LJJJZ(LJIIL().I.getFlattenSlices());
        }
        if (LJIIL().getItemCount() > 0 && (c334970CxwLIZ = C328290CnA.LIZ(this.f)) != null && c334970CxwLIZ.LJII < 2) {
            if (c334970CxwLIZ.LJI) {
                c334970CxwLIZ.LJII = 2;
                c334970CxwLIZ.LJII();
            } else {
                if (c334970CxwLIZ.LIZIZ.LJIILJJIL == null) {
                    return;
                }
                c334970CxwLIZ.LJII = 1;
                c334970CxwLIZ.LJII();
            }
        }
    }
}
