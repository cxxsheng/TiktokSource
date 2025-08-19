package com.bytedance.android.shopping.sku.common.ability;

import X.C0E62;
import X.C0E63;
import X.C0E68;
import X.C0E6Y;
import X.C337620D5h;
import X.C349060DfZ;
import X.C349130Dfg;
import X.C349900Dgv;
import X.C349920Dgx;
import X.C350250DhU;
import X.C351390DjK;
import X.C352930Dlo;
import X.C352940Dlp;
import X.C352960Dlr;
import X.C352970Dls;
import X.C353050Dm0;
import X.C353070Dm2;
import X.C353100Dm5;
import X.C353120Dm7;
import X.C353140Dm9;
import X.C353200DmF;
import X.C356890DsC;
import X.C358600Dux;
import X.C358760DvD;
import X.InterfaceC291580BOf;
import X.InterfaceC350000Dh5;
import X.InterfaceC351540DjZ;
import X.InterfaceC351700Djp;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.core.async.IDisposableScope;
import com.bytedance.android.ec.core.hybrid.utils.ECLiveHybridUtil;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.core.utils.EventBusWrapper;
import com.bytedance.android.ec.host.api.hybrid.IECJsEventSubscriber;
import com.bytedance.android.ec.model.sku.SkuPageState;
import com.bytedance.android.ec.model.sku.SkuParams;
import com.bytedance.android.ec.yata.YaTaInstance;
import com.bytedance.android.ec.yata.event.common.AbsYataEventCenter;
import com.bytedance.android.ecom.arch.slice.render.context.SlcRenderContext;
import com.bytedance.android.shopping.abscontainer.commonbiz.platform.SliceTemplateManager;
import com.bytedance.android.shopping.buynow.cache.UltimateBuyCacheHelper;
import com.bytedance.android.shopping.buynow.cache.UltimateBuyCacheQueryHelper;
import com.bytedance.android.shopping.sku.common.controller.SkuHandleEventOpportunity;
import com.bytedance.android.shopping.sku.common.controller.uplink.SkuCommonUplinkController;
import com.bytedance.android.shopping.sku.common.function.SkuCommonCalCurSkuIdResultFunction;
import com.bytedance.android.shopping.sku.common.function.SkuCommonHandleEventWhenAppearFunction;
import com.bytedance.android.shopping.sku.common.function.SkuCommonPreviewImgFunction;
import com.bytedance.android.shopping.sku.common.function.SkuCommonScrollToViewFunction;
import com.bytedance.android.shopping.sku.common.function.SkuCommonSelfOpenSchema;
import com.bytedance.android.shopping.sku.common.jsb.SkuCommonEventCenter;
import com.bytedance.android.shopping.sku.common.utils.SkuCommonLog;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;

/* loaded from: classes53.dex */
public final class SkuCommonAbility implements InterfaceC351700Djp {
    public static final /* synthetic */ int LJIIIZ = 0;
    public final SkuAbilityType LIZ;
    public Function0<YaTaInstance> LIZIZ;
    public Function0<? extends InterfaceC351540DjZ> LIZJ;
    public SkuCommonEventCenter LIZLLL;
    public C352970Dls LJFF;
    public Map<String, ? extends Object> LJ = MapsKt__MapsKt.emptyMap();
    public final C353070Dm2 LJI = new C353070Dm2();
    public final Lazy LJII = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 934));
    public final Lazy LJIIIIZZ = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 933));

    @Override // X.InterfaceC351700Djp
    public final void LJJIFFI() {
        SliceTemplateManager.LIZ();
    }

    @Override // X.InterfaceC351700Djp
    public final void onResume() {
        LJJ(SkuHandleEventOpportunity.PAGE_APPEAR_RESUME, null);
    }

    @Override // X.InterfaceC351700Djp
    public final long LJ() {
        return LJJII().LIZJ();
    }

    public final SkuCommonUplinkController LJJII() {
        return (SkuCommonUplinkController) this.LJII.getValue();
    }

    public final C349920Dgx LIZJ() {
        String monitorId;
        InterfaceC351540DjZ interfaceC351540DjZInvoke;
        SkuParams skuParamsLIZ;
        Function0<? extends InterfaceC351540DjZ> function0 = this.LIZJ;
        if (function0 != null && (interfaceC351540DjZInvoke = function0.invoke()) != null && (skuParamsLIZ = interfaceC351540DjZInvoke.LIZ()) != null) {
            monitorId = skuParamsLIZ.getMonitorId();
        } else {
            monitorId = null;
        }
        return C349900Dgv.LIZIZ(monitorId);
    }

    @Override // X.InterfaceC351700Djp
    public final void LJIIIIZZ() {
        YaTaInstance yaTaInstanceInvoke;
        Function0<YaTaInstance> function0 = this.LIZIZ;
        if (function0 != null && (yaTaInstanceInvoke = function0.invoke()) != null) {
            new SkuCommonCalCurSkuIdResultFunction(LIZJ(), yaTaInstanceInvoke).LIZIZ();
        }
    }

    @Override // X.InterfaceC351700Djp
    public final void onStop() {
        C352970Dls c352970Dls = this.LJFF;
        if (c352970Dls != null) {
            try {
                Window window = c352970Dls.LIZIZ;
                if (window != null) {
                    window.setSoftInputMode(c352970Dls.LJ);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.sh.sk.com.con2.SkuBuyKeyBoardController", "osto", "java/lang/Exception", ProfileManager.VERSION);
                ECExceptionMonitor.ensureNotReachHere(e);
            }
        }
    }

    @Override // X.InterfaceC351700Djp
    public final void LIZLLL() {
        SkuCommonEventCenter skuCommonEventCenter = this.LIZLLL;
        if (skuCommonEventCenter != null) {
            EventBusWrapper.unregister(skuCommonEventCenter);
            Iterator<T> it = skuCommonEventCenter.LIZJ.iterator();
            while (it.hasNext()) {
                Pair pair = (Pair) it.next();
                ECLiveHybridUtil.unregisterJsEventSubscriber((String) pair.getFirst(), (IECJsEventSubscriber) pair.getSecond());
            }
            C349130Dfg.LIZ = null;
            C349060DfZ c349060DfZ = C349130Dfg.LIZIZ;
            ECLiveHybridUtil.unregisterJsEventSubscriber("prescribeIMPageClose", c349060DfZ);
            ECLiveHybridUtil.unregisterJsEventSubscriber("reloadSKUPanel", c349060DfZ);
        }
    }

    @Override // X.InterfaceC351700Djp
    public final void onStart() {
        LJJ(SkuHandleEventOpportunity.PAGE_APPEAR_START, null);
        C352970Dls c352970Dls = this.LJFF;
        if (c352970Dls != null) {
            try {
                Window window = c352970Dls.LIZIZ;
                if (window != null) {
                    window.setSoftInputMode(48);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.sh.sk.com.con2.SkuBuyKeyBoardController", "ost", "java/lang/Exception", ProfileManager.VERSION);
                ECExceptionMonitor.ensureNotReachHere(e);
            }
        }
    }

    @Override // X.InterfaceC351700Djp
    public final boolean LJIIZILJ(C358600Dux model) {
        Intrinsics.checkNotNullParameter(model, "model");
        return LJJII().LIZIZ(model);
    }

    @Override // X.InterfaceC351700Djp
    public final void LJIJJ(C351390DjK queryResponse) {
        Intrinsics.checkNotNullParameter(queryResponse, "queryResponse");
        LJJII().LJI(queryResponse);
    }

    @Override // X.InterfaceC351700Djp
    public final void LJIJJLI(C0E62 input) {
        Intrinsics.checkNotNullParameter(input, "input");
        LJJII().LIZ();
    }

    @Override // X.InterfaceC351700Djp
    public final C358760DvD LIZ(C0E68 eventTriggerInfo) {
        YaTaInstance yaTaInstanceInvoke;
        Intrinsics.checkNotNullParameter(eventTriggerInfo, "eventTriggerInfo");
        SkuCommonUplinkController skuCommonUplinkControllerLJJII = LJJII();
        Function0<YaTaInstance> function0 = this.LIZIZ;
        if (function0 != null) {
            yaTaInstanceInvoke = function0.invoke();
        } else {
            yaTaInstanceInvoke = null;
        }
        return skuCommonUplinkControllerLJJII.LJ(eventTriggerInfo, yaTaInstanceInvoke);
    }

    @Override // X.InterfaceC351700Djp
    public final void LJIL(C0E62 input) {
        Intrinsics.checkNotNullParameter(input, "input");
        new SkuCommonHandleEventWhenAppearFunction(this.LJI, input, LIZJ()).LIZ();
    }

    public SkuCommonAbility(SkuAbilityType skuAbilityType) {
        this.LIZ = skuAbilityType;
    }

    @Override // X.InterfaceC351700Djp
    public final C353200DmF LIZIZ(C356890DsC info) {
        YaTaInstance yaTaInstanceInvoke;
        Intrinsics.checkNotNullParameter(info, "info");
        Function0<YaTaInstance> function0 = this.LIZIZ;
        if (function0 != null && (yaTaInstanceInvoke = function0.invoke()) != null) {
            return LJJII().LIZLLL(yaTaInstanceInvoke, info);
        }
        return new C353200DmF(true);
    }

    @Override // X.InterfaceC351700Djp
    public final void LJIILIIL(C0E62 input) {
        Object obj;
        List listEmptyList;
        List<Map> listEmptyList2;
        String str;
        List<String> list;
        String str2;
        Intrinsics.checkNotNullParameter(input, "input");
        C353120Dm7 c353120Dm7 = new C353120Dm7(input, LJJII());
        Map<String, Object> mapLJJII = c353120Dm7.LIZ.LJJII();
        Object obj2 = null;
        if (mapLJJII != null) {
            obj = mapLJJII.get("global_triggers");
        } else {
            obj = null;
        }
        if (!(obj instanceof List) || (listEmptyList = (List) obj) == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        Map<String, Object> mapLJJII2 = c353120Dm7.LIZ.LJJII();
        if (mapLJJII2 != null) {
            obj2 = mapLJJII2.get("module_infos");
        }
        if (!(obj2 instanceof List) || (listEmptyList2 = (List) obj2) == null) {
            listEmptyList2 = CollectionsKt__CollectionsKt.emptyList();
        }
        for (Map map : listEmptyList2) {
            Object obj3 = map.get("module_key");
            if ((obj3 instanceof String) && (str = (String) obj3) != null && !StringsKt__StringsKt.isBlank(str)) {
                Object obj4 = map.get("triggers");
                if ((obj4 instanceof List) && (list = (List) obj4) != null) {
                    for (String str3 : list) {
                        if (str == null) {
                            str2 = "";
                        } else {
                            str2 = str;
                        }
                        arrayList.add(new C353140Dm9(str2, str3));
                    }
                }
            }
        }
        c353120Dm7.LIZIZ.LJII(new C353100Dm5(listEmptyList, arrayList));
    }

    @Override // X.InterfaceC351700Djp
    public final void LJIILL(Function0<YaTaInstance> yataInstance, Function0<? extends InterfaceC351540DjZ> skuPanelAction) {
        Intrinsics.checkNotNullParameter(yataInstance, "yataInstance");
        Intrinsics.checkNotNullParameter(skuPanelAction, "skuPanelAction");
        this.LIZIZ = yataInstance;
        this.LIZJ = skuPanelAction;
    }

    @Override // X.InterfaceC351700Djp
    public final void LJIILJJIL(IDisposableScope disposableScope, InterfaceC350000Dh5 callback) {
        Intrinsics.checkNotNullParameter(disposableScope, "disposableScope");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (this.LIZLLL == null) {
            this.LIZLLL = new SkuCommonEventCenter(disposableScope, callback);
        }
        SkuCommonEventCenter skuCommonEventCenter = this.LIZLLL;
        if (skuCommonEventCenter != null) {
            skuCommonEventCenter.LIZ();
        }
    }

    @Override // X.InterfaceC351700Djp
    public final void LJIIJJI(Context context, C0E62 input) {
        InterfaceC351540DjZ interfaceC351540DjZInvoke;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(input, "input");
        Map<String, ? extends Object> mapLJJII = input.LJJII();
        if (mapLJJII == null) {
            mapLJJII = MapsKt__MapsKt.emptyMap();
        }
        this.LJ = mapLJJII;
        Function0<? extends InterfaceC351540DjZ> function0 = this.LIZJ;
        if (function0 != null && (interfaceC351540DjZInvoke = function0.invoke()) != null) {
            interfaceC351540DjZInvoke.LJFF(context, this.LJ);
        }
    }

    @Override // X.InterfaceC351700Djp
    public final void LJIIL(Context context, SkuPageState skuPageState) {
        C353050Dm0 c353050Dm0;
        InterfaceC351540DjZ interfaceC351540DjZInvoke;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(skuPageState, "skuPageState");
        Function0<? extends InterfaceC351540DjZ> function0 = this.LIZJ;
        if (function0 != null && (interfaceC351540DjZInvoke = function0.invoke()) != null) {
            interfaceC351540DjZInvoke.LJIIIIZZ(context, this.LJ, skuPageState, this.LIZ);
        }
        C352970Dls c352970Dls = this.LJFF;
        if (c352970Dls != null && (c353050Dm0 = c352970Dls.LJFF) != null) {
            SlcRenderContext slcRenderContext = c352970Dls.LIZ;
            if (slcRenderContext != null) {
                slcRenderContext.unRegisterKeyboardListener(c353050Dm0);
            }
            c352970Dls.LJFF = null;
        }
        this.LJFF = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x003f A[PHI: r3
      0x003f: PHI (r3v8 java.lang.String) = (r3v4 java.lang.String), (r3v9 java.lang.String) binds: [B:13:0x003d, B:8:0x0028] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0045 A[PHI: r3
      0x0045: PHI (r3v7 java.lang.String) = (r3v4 java.lang.String), (r3v8 java.lang.String) binds: [B:13:0x003d, B:15:0x0043] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // X.InterfaceC351700Djp
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJI(X.C0E62 r7, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r8) {
        /*
            r6 = this;
            java.lang.String r0 = "input"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.lang.String r0 = "toastAction"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            X.0Dly r5 = new X.0Dly
            X.0Dgx r0 = r6.LIZJ()
            r5.<init>(r7, r8, r0)
            X.0E62 r0 = r5.LIZ
            java.util.Map r0 = r0.LJIIIIZZ()
            java.lang.String r2 = "toast_message"
            r4 = 0
            if (r0 == 0) goto L5a
            java.lang.Object r3 = r0.get(r2)
        L22:
            boolean r0 = r3 instanceof java.lang.String
            if (r0 == 0) goto L2a
            java.lang.String r3 = (java.lang.String) r3
            if (r3 != 0) goto L3f
        L2a:
            X.0E62 r1 = r5.LIZ
            java.lang.Class<java.lang.String> r0 = java.lang.String.class
            kotlin.reflect.KClass r0 = kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(r0)
            java.lang.Object r3 = r1.LJJIFFI(r2, r0)
            boolean r0 = r3 instanceof java.lang.String
            if (r0 != 0) goto L3b
            r3 = r4
        L3b:
            java.lang.String r3 = (java.lang.String) r3
            if (r3 == 0) goto L45
        L3f:
            boolean r0 = kotlin.text.StringsKt.isBlank(r3)
            if (r0 == 0) goto L54
        L45:
            X.0Dgx r0 = r5.LIZJ
            if (r0 == 0) goto L54
            X.0Dgw r2 = r0.LIZLLL
            if (r2 == 0) goto L54
            com.bytedance.android.shopping.sku.common.monitor.error.SkuErrorMonitorType r1 = com.bytedance.android.shopping.sku.common.monitor.error.SkuErrorMonitorType.SELF_FUN_ERROR
            java.lang.String r0 = "selfToast  toastMsg is null"
            r2.LIZ(r1, r0, r4)
        L54:
            kotlin.jvm.functions.Function1<java.lang.String, kotlin.Unit> r0 = r5.LIZIZ
            r0.invoke(r3)
            return
        L5a:
            r3 = r4
            goto L22
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.sku.common.ability.SkuCommonAbility.LJI(X.0E62, kotlin.jvm.functions.Function1):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x00c7  */
    @Override // X.InterfaceC351700Djp
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJFF(X.C0E62 r7, kotlin.jvm.functions.Function1<? super X.C350250DhU, kotlin.Unit> r8) {
        /*
            r6 = this;
            java.lang.String r0 = "input"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.lang.String r0 = "nextData"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            kotlin.jvm.functions.Function0<com.bytedance.android.ec.yata.YaTaInstance> r0 = r6.LIZIZ
            if (r0 == 0) goto Lc2
            java.lang.Object r1 = r0.invoke()
            com.bytedance.android.ec.yata.YaTaInstance r1 = (com.bytedance.android.ec.yata.YaTaInstance) r1
            if (r1 == 0) goto Lc2
            X.0Dm1 r2 = new X.0Dm1
            kotlin.jvm.functions.Function0<? extends X.0DjZ> r0 = r6.LIZJ
            if (r0 == 0) goto L30
            java.lang.Object r0 = r0.invoke()
            X.0DjZ r0 = (X.InterfaceC351540DjZ) r0
            if (r0 == 0) goto L30
            com.bytedance.android.ec.model.sku.SkuParams r0 = r0.LIZ()
            if (r0 == 0) goto L30
            java.lang.String r0 = r0.getProductId()
            if (r0 != 0) goto L32
        L30:
            java.lang.String r0 = ""
        L32:
            r2.<init>(r0, r1, r7)
            java.util.Map<java.lang.String, com.bytedance.android.shopping.buynow.cache.UltimateBuyCacheQueryHelper> r0 = com.bytedance.android.shopping.buynow.cache.UltimateBuyCacheHelper.LIZIZ
            com.bytedance.android.ec.yata.YaTaInstance r1 = r2.LIZIZ
            X.0E62 r0 = r2.LIZJ
            boolean r5 = com.bytedance.android.shopping.buynow.cache.UltimateBuyCacheHelper.LJ(r1, r0)
            X.0E62 r0 = r2.LIZJ
            X.0E6Y r0 = r0.LJIJI()
            r3 = 0
            if (r0 == 0) goto Lc7
            X.0E6m r0 = r0.getNodeInfo()
            com.bytedance.android.ec.yata.common.protocol.data.NodeData r4 = r0.getNodeData()
            if (r4 == 0) goto Lc7
            java.lang.Class<java.util.Map> r0 = java.util.Map.class
            kotlin.reflect.KClass r1 = kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(r0)
            java.lang.String r0 = "specs_state"
            java.lang.Object r1 = r4.LJIIIZ(r0, r1)
            boolean r0 = r1 instanceof java.util.Map
            if (r0 != 0) goto L63
            r1 = r3
        L63:
            java.util.Map r1 = (java.util.Map) r1
            if (r1 == 0) goto Lc7
            java.lang.String r0 = "0"
            java.lang.Object r1 = r1.get(r0)
        L6d:
            boolean r0 = r1 instanceof java.util.Map
            if (r0 == 0) goto Lc5
            java.util.Map r1 = (java.util.Map) r1
            if (r1 == 0) goto Lc5
            java.lang.String r0 = "cur_show_mode"
            java.lang.Object r4 = r1.get(r0)
        L7b:
            boolean r0 = r4 instanceof java.lang.String
            if (r0 == 0) goto Lc3
            java.lang.String r4 = (java.lang.String) r4
        L81:
            kotlin.Lazy r0 = com.bytedance.android.shopping.sku.common.utils.SkuCommonLog.LIZ
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "doAction key:"
            r1.append(r0)
            java.lang.String r0 = r2.LIZ
            r1.append(r0)
            java.lang.String r0 = "     curShowMode:"
            r1.append(r0)
            r1.append(r4)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "SkuCommonSelfSaveSpecShowMode"
            com.bytedance.android.shopping.sku.common.utils.SkuCommonLog.LIZJ(r0, r1)
            X.0DgK r0 = com.bytedance.android.shopping.sku.common.controller.SkuCommonBigPicCacheController.LIZ
            java.lang.String r2 = r2.LIZ
            java.lang.String r1 = "big_pic"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r1)
            com.bytedance.android.shopping.sku.common.controller.SkuCommonBigPicCacheController.LIZIZ(r2, r0)
            if (r5 == 0) goto Lc2
            X.0DhU r2 = new X.0DhU
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r1)
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r0)
            r0 = 3
            r2.<init>(r3, r3, r1, r0)
            r8.invoke(r2)
        Lc2:
            return
        Lc3:
            r4 = r3
            goto L81
        Lc5:
            r4 = r3
            goto L7b
        Lc7:
            r1 = r3
            goto L6d
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.sku.common.ability.SkuCommonAbility.LJFF(X.0E62, kotlin.jvm.functions.Function1):void");
    }

    @Override // X.InterfaceC351700Djp
    public final void LJIILLIIL(C0E62 input, Function1<? super C350250DhU, Unit> nextData) {
        YaTaInstance yaTaInstanceInvoke;
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(nextData, "nextData");
        Function0<YaTaInstance> function0 = this.LIZIZ;
        if (function0 != null && (yaTaInstanceInvoke = function0.invoke()) != null) {
            SkuCommonCalCurSkuIdResultFunction skuCommonCalCurSkuIdResultFunction = new SkuCommonCalCurSkuIdResultFunction(LIZJ(), yaTaInstanceInvoke);
            Map<String, UltimateBuyCacheQueryHelper> map = UltimateBuyCacheHelper.LIZIZ;
            boolean zLJ = UltimateBuyCacheHelper.LJ(skuCommonCalCurSkuIdResultFunction.LIZIZ, input);
            Object objLJJIFFI = input.LJJIFFI("next_event", Reflection.getOrCreateKotlinClass(String.class));
            String key = null;
            if (!(objLJJIFFI instanceof String)) {
                objLJJIFFI = null;
            }
            String str = (String) objLJJIFFI;
            C352940Dlp c352940DlpLIZ = skuCommonCalCurSkuIdResultFunction.LIZ(input.LJIJI());
            Map<String, ? extends Object> mapMapOf = MapsKt__MapsKt.mapOf(TuplesKt.to("next_sku_id", c352940DlpLIZ.LIZ), TuplesKt.to("next_specs_content", c352940DlpLIZ.LIZIZ), TuplesKt.to("next_pic_spec_item_id", c352940DlpLIZ.LIZJ), TuplesKt.to("next_head_img", c352940DlpLIZ.LIZLLL), TuplesKt.to("spec_items_state", c352940DlpLIZ.LJ));
            Lazy lazy = SkuCommonLog.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("doAction  nextSkuId:");
            sb.append(c352940DlpLIZ.LIZ);
            SkuCommonLog.LIZJ("SkuCommonSelfCalCurSkuIdToUpdate", StringBuilderCache.release(sb));
            if (zLJ) {
                nextData.invoke(new C350250DhU(c352940DlpLIZ.LIZ, null, null, 6));
                return;
            }
            AbsYataEventCenter absYataEventCenterLJIIJJI = skuCommonCalCurSkuIdResultFunction.LIZIZ.LJIIJJI();
            C0E63 c0e63 = C0E62.LIZIZ;
            YaTaInstance yaTaInstance = skuCommonCalCurSkuIdResultFunction.LIZIZ;
            View viewLJIJJLI = input.LJIJJLI();
            C0E6Y c0e6yLJIJI = input.LJIJI();
            if (c0e6yLJIJI != null) {
                key = c0e6yLJIJI.getKey();
            }
            absYataEventCenterLJIIJJI.LJII(c0e63.LIZ(yaTaInstance, viewLJIJJLI, key, str, mapMapOf, "SkuCommonCalCurSkuIdResultFunction"));
        }
    }

    @Override // X.InterfaceC351700Djp
    public final void LJJ(SkuHandleEventOpportunity opportunity, Object obj) {
        YaTaInstance yaTaInstanceInvoke;
        Intrinsics.checkNotNullParameter(opportunity, "opportunity");
        Function0<YaTaInstance> function0 = this.LIZIZ;
        if (function0 != null && (yaTaInstanceInvoke = function0.invoke()) != null) {
            C353070Dm2 c353070Dm2 = this.LJI;
            c353070Dm2.getClass();
            if (opportunity == SkuHandleEventOpportunity.PAY_FOR_FIX_NEXT_PAGE_EVENT) {
                if (obj instanceof C352930Dlo) {
                    Lazy lazy = SkuCommonLog.LIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("handleEvent nextPageEventData    info:");
                    sb.append(obj);
                    SkuCommonLog.LIZJ("SkuHandleEventController", StringBuilderCache.release(sb));
                    C352930Dlo c352930Dlo = (C352930Dlo) obj;
                    if (C337620D5h.LIZJ(c352930Dlo.LIZ)) {
                        yaTaInstanceInvoke.LJIIJJI().LJII(C0E62.LIZIZ.LIZ(yaTaInstanceInvoke, null, c352930Dlo.LIZIZ, c352930Dlo.LIZJ, c352930Dlo.LIZLLL, "handleSkuPayForFixEvent"));
                        return;
                    }
                    return;
                }
                return;
            }
            C352960Dlr c352960Dlr = c353070Dm2.LIZ.get(opportunity.getValue());
            Lazy lazy2 = SkuCommonLog.LIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("handleEvent  opportunity:");
            sb2.append(opportunity);
            sb2.append("    info:");
            sb2.append(c352960Dlr);
            SkuCommonLog.LIZJ("SkuHandleEventController", StringBuilderCache.release(sb2));
            if (c352960Dlr == null) {
                return;
            }
            AbsYataEventCenter absYataEventCenterLJIIJJI = yaTaInstanceInvoke.LJIIJJI();
            C0E63 c0e63 = C0E62.LIZIZ;
            String str = c352960Dlr.LIZLLL;
            String str2 = c352960Dlr.LIZ;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("handleEvent_");
            sb3.append(c352960Dlr.LIZIZ);
            absYataEventCenterLJIIJJI.LJII(c0e63.LIZ(yaTaInstanceInvoke, null, str, str2, null, StringBuilderCache.release(sb3)));
            if (c352960Dlr.LIZJ) {
                return;
            }
            c353070Dm2.LIZ.remove(opportunity.getValue());
        }
    }

    @Override // X.InterfaceC351700Djp
    public final void LJII(FragmentActivity activity, PageFinder btmPageFinder, C0E62 input) {
        InterfaceC351540DjZ interfaceC351540DjZInvoke;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(btmPageFinder, "btmPageFinder");
        Intrinsics.checkNotNullParameter(input, "input");
        Map<String, Object> mapLJJII = input.LJJII();
        if (mapLJJII == null) {
            mapLJJII = MapsKt__MapsKt.emptyMap();
        }
        Function0<? extends InterfaceC351540DjZ> function0 = this.LIZJ;
        if (function0 != null && (interfaceC351540DjZInvoke = function0.invoke()) != null) {
            interfaceC351540DjZInvoke.LIZIZ(activity, btmPageFinder, mapLJJII);
        }
    }

    @Override // X.InterfaceC351700Djp
    public final void LJIIJ(C0E62 input, RecyclerView bodyRecyclerView, SlcRenderContext slcRenderContext) {
        YaTaInstance yaTaInstanceInvoke;
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(bodyRecyclerView, "bodyRecyclerView");
        Intrinsics.checkNotNullParameter(slcRenderContext, "slcRenderContext");
        Function0<YaTaInstance> function0 = this.LIZIZ;
        if (function0 != null && (yaTaInstanceInvoke = function0.invoke()) != null) {
            new SkuCommonScrollToViewFunction(yaTaInstanceInvoke, input, bodyRecyclerView, slcRenderContext, LIZJ()).LIZ();
        }
    }

    @Override // X.InterfaceC351700Djp
    public final void LJIIIZ(SlcRenderContext slcRenderContext, Window window, RecyclerView recyclerView, ViewGroup footerView) {
        Intrinsics.checkNotNullParameter(footerView, "footerView");
        this.LJFF = new C352970Dls(slcRenderContext, window, recyclerView, footerView);
    }

    @Override // X.InterfaceC351700Djp
    public final void LJIJI(FragmentActivity activity, C0E62 input, PageFinder btmPageFinder, int i) throws JSONException {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(btmPageFinder, "btmPageFinder");
        new SkuCommonSelfOpenSchema(activity, input, btmPageFinder, LIZJ(), i).LIZ();
    }

    @Override // X.InterfaceC351700Djp
    public final void LJIJ(FragmentActivity activity, PageFinder btmPageFinder, C0E62 input, Map logData) {
        InterfaceC351540DjZ interfaceC351540DjZInvoke;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(btmPageFinder, "btmPageFinder");
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(logData, "logData");
        Object objLJJIFFI = input.LJJIFFI("schema", Reflection.getOrCreateKotlinClass(String.class));
        Object obj = null;
        if (!(objLJJIFFI instanceof String)) {
            objLJJIFFI = null;
        }
        String str = (String) objLJJIFFI;
        if (str == null) {
            str = "";
        }
        Object objLJJIFFI2 = input.LJJIFFI("btm", Reflection.getOrCreateKotlinClass(String.class));
        if (objLJJIFFI2 instanceof String) {
            obj = objLJJIFFI2;
        }
        String str2 = (String) obj;
        Function0<? extends InterfaceC351540DjZ> function0 = this.LIZJ;
        if (function0 != null && (interfaceC351540DjZInvoke = function0.invoke()) != null) {
            interfaceC351540DjZInvoke.LJII(activity, btmPageFinder, str, str2, logData);
        }
    }

    @Override // X.InterfaceC351700Djp
    public final void LJJI(FragmentActivity activity, InterfaceC291580BOf galleryAbilityProvider, IDisposableScope disposableScope, C0E62 input, View anchorView, Function1 onPageSelectedListener) {
        YaTaInstance yaTaInstanceInvoke;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(galleryAbilityProvider, "galleryAbilityProvider");
        Intrinsics.checkNotNullParameter(disposableScope, "disposableScope");
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(anchorView, "anchorView");
        Intrinsics.checkNotNullParameter(onPageSelectedListener, "onPageSelectedListener");
        Function0<YaTaInstance> function0 = this.LIZIZ;
        if (function0 != null && (yaTaInstanceInvoke = function0.invoke()) != null) {
            new SkuCommonPreviewImgFunction(disposableScope, activity, galleryAbilityProvider, yaTaInstanceInvoke, input, anchorView, onPageSelectedListener, this).LIZ();
        }
    }
}
