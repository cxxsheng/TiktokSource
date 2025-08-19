package com.bytedance.livesdk.preview.base;

import X.AbstractC916820ZrB;
import X.C06LN;
import X.C187Q;
import X.C1909907Ti;
import X.C1EWF;
import X.C916860ZrF;
import X.C920680ZxP;
import X.C925590a5K;
import X.C925720a5X;
import X.InterfaceC924720a3v;
import X.InterfaceC925580a5J;
import X.InterfaceC925780a5d;
import android.content.Context;
import android.content.res.Configuration;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.asynclayoutinflater.view.AsyncLayoutInflater;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget;
import com.bytedance.android.live.core.tetris.widgets.LiveWidget;
import com.bytedance.android.livesdk.preview.merge.IPreviewDynamicWidget;
import com.bytedance.android.livesdkapi.depend.model.live.ClientComponent;
import com.bytedance.android.livesdkapi.depend.model.live.ClientComponentInfo;
import com.bytedance.android.livesdkapi.depend.model.live.PreviewExposeData;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.livesdk.preview.LivePreviewVHMonitor;
import com.bytedance.livesdk.preview.base.VHWidget;
import com.bytedance.livesdk.preview.base.VHWidgetManager;
import com.bytedance.livesdk.preview.merge.AbsMergeWidget;
import com.bytedance.livesdk.preview.viewmodel.VHPreviewContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.common.ServiceCache;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.ALambdaS83S0210000_22;
import kotlin.jvm.internal.ALambdaS853S0100000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public class VHWidgetManager extends Fragment implements C06LN {

    /* renamed from: t, reason: collision with root package name */
    public static final /* synthetic */ int f7898t = 0;
    public final C920680ZxP c;
    public final Lazy d;
    public final List<C925720a5X> e;
    public int f;
    public View g;
    public Context h;
    public AsyncLayoutInflater j;
    public LayoutInflater k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f7899m;
    public InterfaceC924720a3v n;
    public DataCenter o;
    public VHPreviewContext p;
    public InterfaceC925780a5d q;
    public Function1<? super Integer, Unit> r;
    public final Lazy s;

    public VHWidgetManager() {
        this(0);
    }

    public final VHPreviewContext xV() {
        VHPreviewContext vHPreviewContext = this.p;
        if (vHPreviewContext != null) {
            return vHPreviewContext;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mVHPreviewContext");
        return null;
    }

    @Override // X.C06LN
    public final void KI(AbsMergeWidget absMergeWidget) {
        if (absMergeWidget != null) {
            HV(absMergeWidget);
        }
    }

    @Override // X.C06LN
    public final void vp(AbsMergeWidget absMergeWidget) throws Throwable {
        wV(null, absMergeWidget, false);
    }

    public final void setDataCenter(DataCenter dataCenter) {
        this.o = dataCenter;
        Iterator<AbsMergeWidget> it = this.c.LIZ.iterator();
        while (it.hasNext()) {
            AbsMergeWidget next = it.next();
            if (next instanceof LiveWidget) {
                next.dataCenter = dataCenter;
            }
        }
    }

    @Override // X.C06LN
    public final <T extends C187Q> T tp(Class<T> widgetClazz) throws IllegalAccessException, InstantiationException {
        Intrinsics.checkNotNullParameter(widgetClazz, "widgetClazz");
        T tNewInstance = widgetClazz.newInstance();
        Intrinsics.checkNotNullExpressionValue(tNewInstance, "newInstance(...)");
        return tNewInstance;
    }

    public final boolean IV(AbsMergeWidget absMergeWidget) {
        PreviewWidgetState mergeStatus;
        if (!isRemoving() && !isDetached() && getLifecycle().getCurrentState() != Lifecycle.State.DESTROYED) {
            if (absMergeWidget != null) {
                mergeStatus = absMergeWidget.getMergeStatus();
            } else {
                mergeStatus = null;
            }
            if (mergeStatus != PreviewWidgetState.UNLOAD) {
                return false;
            }
            return true;
        }
        return true;
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        Iterator<AbsMergeWidget> it = this.c.LIZ.iterator();
        while (it.hasNext()) {
            it.next().onConfigurationChanged(newConfig);
        }
    }

    public final VHWidget zV(Class<? extends VHWidget> widgetClass) throws IllegalAccessException, InstantiationException {
        VHWidget vHWidgetNewInstance;
        VHWidget vHWidgetP71;
        Intrinsics.checkNotNullParameter(widgetClass, "widgetClass");
        InterfaceC925780a5d interfaceC925780a5d = this.q;
        if (interfaceC925780a5d != null && (vHWidgetP71 = interfaceC925780a5d.P71(widgetClass)) != null) {
            return vHWidgetP71;
        }
        InterfaceC925780a5d interfaceC925780a5d2 = this.q;
        if (interfaceC925780a5d2 == null || (vHWidgetNewInstance = interfaceC925780a5d2.D41(widgetClass)) == null) {
            vHWidgetNewInstance = widgetClass.newInstance();
        }
        Intrinsics.checkNotNull(vHWidgetNewInstance);
        return vHWidgetNewInstance;
    }

    public VHWidgetManager(int i) {
        this.c = new C920680ZxP();
        this.d = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(618));
        this.e = new ArrayList();
        this.l = LazyKt__LazyJVMKt.lazy(new ALambdaS853S0100000_22(this, 485));
        this.f7899m = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(622));
        this.r = AFLambdaS365S0000000_12.get$arr$(109);
        this.s = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) AFLambdaS320S0000000_22.get$arr$(620));
    }

    public final void HV(AbsMergeWidget widget) {
        ViewGroup viewGroup;
        Intrinsics.checkNotNullParameter(widget, "widget");
        if (widget.getMergeStatus() == PreviewWidgetState.UNLOAD) {
            return;
        }
        FV(widget, "unload");
        boolean z = widget instanceof VHWidget;
        if (z) {
            Iterator it = ((Map) ((VHWidget) widget).g.getValue()).values().iterator();
            while (it.hasNext()) {
                HV((AbsMergeWidget) it.next());
            }
        }
        PreviewWidgetState mergeStatus = widget.getMergeStatus();
        PreviewWidgetState previewWidgetState = PreviewWidgetState.UNLOAD;
        if (mergeStatus != previewWidgetState) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("unLoad widget ");
            sb.append(widget.getMergeTag());
            C916860ZrF.LIZ(StringBuilderCache.release(sb));
            widget.setMergeStatus(previewWidgetState);
            getLifecycle().removeObserver(widget);
            int i = C1909907Ti.LIZ[getLifecycle().getCurrentState().ordinal()];
            if (i != 3) {
                if (i != 4) {
                    if (i == 5) {
                        widget.onPause();
                        widget.onStop();
                        widget.onDestroy();
                    }
                } else {
                    widget.onStop();
                    widget.onDestroy();
                }
            } else {
                widget.onDestroy();
            }
            View view = widget.contentView;
            ViewParent parent = null;
            if (view != null) {
                parent = view.getParent();
            }
            if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null && Intrinsics.areEqual(viewGroup, widget.containerView)) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, widget.contentView);
            }
            C920680ZxP c920680ZxP = this.c;
            c920680ZxP.getClass();
            c920680ZxP.LIZ.remove(widget);
            if (widget instanceof AbstractC916820ZrB) {
                c920680ZxP.LIZIZ.remove(widget);
            }
            if (z) {
                ((VHWidget) widget).unLoad();
            }
            widget.onMergeUnLoad();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void uV(Room room) {
        PreviewExposeData previewExposeData;
        ClientComponent clientComponent;
        Map<String, ClientComponentInfo> landscapeComponentMap;
        Boolean boolIsOpen;
        StringBuilder sb = new StringBuilder("checkAndLoadDynamicWidget  ");
        String string = null;
        if (room != null && (previewExposeData = room.exposeData) != null && (clientComponent = previewExposeData.getClientComponent()) != null && (landscapeComponentMap = clientComponent.getLandscapeComponentMap()) != null) {
            ArrayList arrayList = new ArrayList(landscapeComponentMap.size());
            for (Map.Entry<String, ClientComponentInfo> entry : landscapeComponentMap.entrySet()) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(entry.getKey());
                sb2.append(' ');
                ClientComponentInfo value = entry.getValue();
                if (value != null) {
                    boolIsOpen = value.isOpen();
                } else {
                    boolIsOpen = null;
                }
                sb2.append(boolIsOpen);
                arrayList.add(StringBuilderCache.release(sb2));
            }
            string = arrayList.toString();
        }
        sb.append(string);
        C1EWF.LIZIZ(4, "PreviewMergeInteract", sb.toString());
        Iterator it = ((ArrayList) this.e).iterator();
        while (it.hasNext()) {
            GV(((C925720a5X) it.next()).LIZ, room);
        }
        Iterator it2 = ((ArrayList) this.e).iterator();
        while (it2.hasNext()) {
            C925720a5X c925720a5X = (C925720a5X) it2.next();
            IPreviewDynamicWidget iPreviewDynamicWidget = c925720a5X.LIZ;
            if (iPreviewDynamicWidget instanceof VHWidget) {
                BV((VHWidget) iPreviewDynamicWidget, c925720a5X.LIZIZ, room);
            } else if (iPreviewDynamicWidget instanceof LiveWidget) {
                ViewGroup viewGroup = c925720a5X.LIZIZ;
                if ((iPreviewDynamicWidget instanceof AbsMergeWidget) && ((AbsMergeWidget) iPreviewDynamicWidget).getMergeStatus() == PreviewWidgetState.UNLOAD) {
                    if (C925590a5K.LIZ(room, iPreviewDynamicWidget.getPreviewClientComponentKey(), xV().B, iPreviewDynamicWidget.isDefaultPreviewClientComponentOpen(xV(), room))) {
                        AbsMergeWidget absMergeWidget = (AbsMergeWidget) iPreviewDynamicWidget;
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("loadDynamicLiveWidget  ");
                        sb3.append(absMergeWidget.getMergeTag());
                        sb3.append("   ");
                        sb3.append(absMergeWidget.getMergeStatus());
                        FV(absMergeWidget, StringBuilderCache.release(sb3));
                        absMergeWidget.setMergeStatus(PreviewWidgetState.LOADING);
                        CV(viewGroup, absMergeWidget, false, AFLambdaS320S0000000_22.get$arr$(621));
                    }
                }
            }
        }
    }

    public static void FV(AbsMergeWidget absMergeWidget, String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(absMergeWidget.getMergeTag());
        sb.append(": ");
        sb.append(str);
        C1EWF.LIZIZ(4, "VHWidgetManager", StringBuilderCache.release(sb));
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0036, code lost:
    
        if (X.C925590a5K.LIZ(r7, r4.getPreviewClientComponentKey(), xV().B, r6.isDefaultPreviewClientComponentOpen(xV(), r7)) == false) goto L13;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void GV(com.bytedance.android.livesdk.preview.merge.IPreviewDynamicWidget r6, com.bytedance.android.livesdkapi.depend.model.live.Room r7) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof com.bytedance.livesdk.preview.merge.AbsMergeWidget
            if (r0 != 0) goto L5
            return
        L5:
            boolean r0 = r6 instanceof X.AbstractC925730a5Y
            java.lang.String r3 = "unloadDynamicWidget  "
            if (r0 == 0) goto L85
            r4 = r6
            X.0a5Y r4 = (X.AbstractC925730a5Y) r4
            com.bytedance.livesdk.preview.base.PreviewWidgetState r1 = r4.getMergeStatus()
            com.bytedance.livesdk.preview.base.PreviewWidgetState r0 = com.bytedance.livesdk.preview.base.PreviewWidgetState.UNLOAD
            if (r1 == r0) goto L58
            com.bytedance.livesdk.preview.viewmodel.VHPreviewContext r0 = r5.xV()
            boolean r0 = r4.r2(r7, r0)
            if (r0 == 0) goto L38
            com.bytedance.livesdk.preview.viewmodel.VHPreviewContext r0 = r5.xV()
            boolean r2 = r0.B
            java.lang.String r1 = r4.getPreviewClientComponentKey()
            com.bytedance.livesdk.preview.viewmodel.VHPreviewContext r0 = r5.xV()
            boolean r0 = r6.isDefaultPreviewClientComponentOpen(r0, r7)
            boolean r0 = X.C925590a5K.LIZ(r7, r1, r2, r0)
            if (r0 != 0) goto L58
        L38:
            com.bytedance.livesdk.preview.merge.AbsMergeWidget r6 = (com.bytedance.livesdk.preview.merge.AbsMergeWidget) r6
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            r1.append(r3)
            java.lang.String r0 = r4.getMergeTag()
            r1.append(r0)
            java.lang.String r0 = "   DynamicWidget"
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            FV(r6, r0)
            r5.HV(r6)
            return
        L58:
            com.bytedance.livesdk.preview.merge.AbsMergeWidget r6 = (com.bytedance.livesdk.preview.merge.AbsMergeWidget) r6
            java.lang.String r0 = "unload dynamic sub widget"
            FV(r6, r0)
            kotlin.Lazy r0 = r4.g
            java.lang.Object r0 = r0.getValue()
            java.util.Map r0 = (java.util.Map) r0
            java.util.Collection r0 = r0.values()
            java.util.Iterator r2 = r0.iterator()
        L6f:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto Lbc
            java.lang.Object r1 = r2.next()
            com.bytedance.livesdk.preview.base.VHWidget r1 = (com.bytedance.livesdk.preview.base.VHWidget) r1
            boolean r0 = r1 instanceof X.AbstractC925730a5Y
            if (r0 == 0) goto L6f
            com.bytedance.android.livesdk.preview.merge.IPreviewDynamicWidget r1 = (com.bytedance.android.livesdk.preview.merge.IPreviewDynamicWidget) r1
            r5.GV(r1, r7)
            goto L6f
        L85:
            com.bytedance.livesdk.preview.viewmodel.VHPreviewContext r0 = r5.xV()
            boolean r2 = r0.B
            java.lang.String r1 = r6.getPreviewClientComponentKey()
            com.bytedance.livesdk.preview.viewmodel.VHPreviewContext r0 = r5.xV()
            boolean r0 = r6.isDefaultPreviewClientComponentOpen(r0, r7)
            boolean r0 = X.C925590a5K.LIZ(r7, r1, r2, r0)
            if (r0 != 0) goto Lbc
            com.bytedance.livesdk.preview.merge.AbsMergeWidget r6 = (com.bytedance.livesdk.preview.merge.AbsMergeWidget) r6
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            r1.append(r3)
            java.lang.String r0 = r6.getMergeTag()
            r1.append(r0)
            java.lang.String r0 = "   !checkClientCompnent"
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            FV(r6, r0)
            r5.HV(r6)
        Lbc:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.livesdk.preview.base.VHWidgetManager.GV(com.bytedance.android.livesdk.preview.merge.IPreviewDynamicWidget, com.bytedance.android.livesdkapi.depend.model.live.Room):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void EV(VHWidget widget, boolean z, ViewGroup viewGroup) throws Throwable {
        Intrinsics.checkNotNullParameter(widget, "widget");
        System.currentTimeMillis();
        if (!(widget instanceof IPreviewDynamicWidget)) {
            this.f++;
            AV(widget.zh(), widget, z, new ALambdaS83S0210000_22(this, widget, z, 27), viewGroup);
        } else {
            ((ArrayList) this.e).add(new C925720a5X((IPreviewDynamicWidget) widget, viewGroup));
        }
        Lazy<LivePreviewVHMonitor> lazy = LivePreviewVHMonitor.LIZJ;
        this.r.invoke(Integer.valueOf(this.f));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final AbsMergeWidget wV(ViewGroup viewGroup, AbsMergeWidget absMergeWidget, boolean z) throws Throwable {
        if (absMergeWidget instanceof VHWidget) {
            VHWidget vHWidget = (VHWidget) absMergeWidget;
            EV(vHWidget, z, viewGroup);
            return vHWidget;
        }
        if (!(absMergeWidget instanceof IPreviewDynamicWidget)) {
            if (absMergeWidget != 0) {
                absMergeWidget.setMergeStatus(PreviewWidgetState.LOADING);
            }
            CV(viewGroup, absMergeWidget, z, AFLambdaS320S0000000_22.get$arr$(619));
            return absMergeWidget;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("doLoadMergeWidget  ");
        sb.append(absMergeWidget.getMergeTag());
        sb.append("   is IPreviewDynamicWidget");
        C1EWF.LIZIZ(4, "VHWidgetManager", StringBuilderCache.release(sb));
        ((ArrayList) this.e).add(new C925720a5X((IPreviewDynamicWidget) absMergeWidget, viewGroup));
        return absMergeWidget;
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x0031, code lost:
    
        if (X.C925590a5K.LIZ(r13, r3.getPreviewClientComponentKey(), xV().B, r3.isDefaultPreviewClientComponentOpen(xV(), r13)) == false) goto L10;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void BV(com.bytedance.livesdk.preview.base.VHWidget r11, android.view.ViewGroup r12, com.bytedance.android.livesdkapi.depend.model.live.Room r13) throws java.lang.Throwable {
        /*
            r10 = this;
            r6 = r11
            com.bytedance.livesdk.preview.base.PreviewWidgetState r1 = r6.getMergeStatus()
            com.bytedance.livesdk.preview.base.PreviewWidgetState r0 = com.bytedance.livesdk.preview.base.PreviewWidgetState.UNLOAD
            r4 = r10
            if (r1 != r0) goto L33
            boolean r0 = r6 instanceof X.AbstractC925730a5Y
            if (r0 == 0) goto L6f
            r3 = r6
            X.0a5Y r3 = (X.AbstractC925730a5Y) r3
            com.bytedance.livesdk.preview.viewmodel.VHPreviewContext r0 = r4.xV()
            boolean r0 = r3.r2(r13, r0)
            if (r0 == 0) goto L33
            com.bytedance.livesdk.preview.viewmodel.VHPreviewContext r0 = r4.xV()
            boolean r2 = r0.B
            java.lang.String r1 = r3.getPreviewClientComponentKey()
            com.bytedance.livesdk.preview.viewmodel.VHPreviewContext r0 = r4.xV()
            boolean r0 = r3.isDefaultPreviewClientComponentOpen(r0, r13)
            boolean r0 = X.C925590a5K.LIZ(r13, r1, r2, r0)
            if (r0 != 0) goto L6f
        L33:
            com.bytedance.livesdk.preview.base.PreviewWidgetState r1 = r6.getMergeStatus()
            com.bytedance.livesdk.preview.base.PreviewWidgetState r0 = com.bytedance.livesdk.preview.base.PreviewWidgetState.LOADED
            if (r1 != r0) goto L61
            java.lang.String r0 = "load subWidget"
            FV(r6, r0)
            kotlin.Lazy r0 = r6.g
            java.lang.Object r0 = r0.getValue()
            java.util.Map r0 = (java.util.Map) r0
            java.util.Collection r0 = r0.values()
            java.util.Iterator r2 = r0.iterator()
        L50:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto La2
            java.lang.Object r1 = r2.next()
            com.bytedance.livesdk.preview.base.VHWidget r1 = (com.bytedance.livesdk.preview.base.VHWidget) r1
            r0 = 0
            r4.BV(r1, r0, r13)
            goto L50
        L61:
            com.bytedance.livesdk.preview.base.PreviewWidgetState r1 = r6.getMergeStatus()
            com.bytedance.livesdk.preview.base.PreviewWidgetState r0 = com.bytedance.livesdk.preview.base.PreviewWidgetState.LOADING
            if (r1 != r0) goto La2
            java.lang.IllegalAccessException r0 = new java.lang.IllegalAccessException
            r0.<init>()
            throw r0
        L6f:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "loadDynamicVHWidget  "
            r1.append(r0)
            java.lang.String r0 = r6.getMergeTag()
            r1.append(r0)
            java.lang.String r0 = "   "
            r1.append(r0)
            com.bytedance.livesdk.preview.base.PreviewWidgetState r0 = r6.getMergeStatus()
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            FV(r6, r0)
            int r5 = r6.zh()
            r7 = 0
            kotlin.jvm.internal.ALambdaS296S0300000_22 r8 = new kotlin.jvm.internal.ALambdaS296S0300000_22
            r0 = 45
            r8.<init>(r6, r4, r13, r0)
            r9 = r12
            r4.AV(r5, r6, r7, r8, r9)
        La2:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.livesdk.preview.base.VHWidgetManager.BV(com.bytedance.livesdk.preview.base.VHWidget, android.view.ViewGroup, com.bytedance.android.livesdkapi.depend.model.live.Room):void");
    }

    @Override // X.C06LN
    public final void Ay(ViewGroup viewGroup, AbsMergeWidget absMergeWidget, boolean z, boolean z2) throws Throwable {
        wV(viewGroup, absMergeWidget, z);
    }

    public final void vV(AbsMergeWidget absMergeWidget, ViewParent viewParent, View view, View view2) {
        ViewGroup viewGroup;
        if ((viewParent instanceof ViewGroup) && (viewGroup = (ViewGroup) viewParent) != null && view != null) {
            viewGroup.addView(view);
        }
        absMergeWidget.contentView = view;
        absMergeWidget.setMergeStatus(PreviewWidgetState.LOADED);
        absMergeWidget.setLoadedEnvironment(AbsMergeWidget.MergeWidgetEnvironment.PREVIEW);
        C920680ZxP c920680ZxP = this.c;
        c920680ZxP.getClass();
        c920680ZxP.LIZ.add(absMergeWidget);
        if (absMergeWidget instanceof AbstractC916820ZrB) {
            c920680ZxP.LIZIZ.add(absMergeWidget);
        }
        if (absMergeWidget instanceof VHWidget) {
            getLifecycle().addObserver(absMergeWidget);
            VHWidget vHWidget = (VHWidget) absMergeWidget;
            vHWidget.ai(view2);
            vHWidget.Wh();
        }
        absMergeWidget.onMergeLoad();
    }

    public final void CV(ViewGroup viewGroup, final AbsMergeWidget absMergeWidget, boolean z, final Function0 function0) throws Throwable {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        if (absMergeWidget == null) {
            return;
        }
        absMergeWidget.context = getContext();
        absMergeWidget.setMergeWidgetManager(this);
        absMergeWidget.setMergeContext(xV());
        absMergeWidget.containerView = viewGroup;
        absMergeWidget.dataCenter = this.o;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("load widget ");
        sb.append(absMergeWidget.getMergeTag());
        C916860ZrF.LIZ(StringBuilderCache.release(sb));
        ViewGroup viewGroup2 = null;
        int iJh = 0;
        if (absMergeWidget.getLayoutId() == 0) {
            if (absMergeWidget instanceof VHWidget) {
                iJh = ((VHWidget) absMergeWidget).Jh();
            }
            if (z && iJh != 0 && getContext() != null) {
                AsyncLayoutInflater asyncLayoutInflater = this.j;
                if (asyncLayoutInflater != null) {
                    Context context = getContext();
                    Intrinsics.checkNotNull(context);
                    asyncLayoutInflater.LIZ(iJh, new FrameLayout(context), new AsyncLayoutInflater.OnInflateFinishedListener() { // from class: X.0a5S
                        @Override // androidx.asynclayoutinflater.view.AsyncLayoutInflater.OnInflateFinishedListener
                        public final /* synthetic */ void onCancel(int i) {
                            AsyncLayoutInflater.OnInflateFinishedListener.CC.$default$onCancel(this, i);
                        }

                        @Override // androidx.asynclayoutinflater.view.AsyncLayoutInflater.OnInflateFinishedListener
                        public final void onInflateFinished(View subView, int i, ViewGroup viewGroup3) {
                            boolean z2;
                            Intrinsics.checkNotNullParameter(subView, "subView");
                            if (this.LIZ.IV(absMergeWidget)) {
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append(this.LIZ.isRemoving());
                                sb2.append(" ,");
                                sb2.append(this.LIZ.isDetached());
                                sb2.append(" ,");
                                if (this.LIZ.getLifecycle().getCurrentState() == Lifecycle.State.DESTROYED) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                sb2.append(z2);
                                sb2.append(',');
                                sb2.append(this.LIZ.c.LIZ.isEmpty());
                                C1EWF.LIZIZ(4, "VHPreLoader", StringBuilderCache.release(sb2));
                                return;
                            }
                            VHWidgetManager vHWidgetManager = this.LIZ;
                            AbsMergeWidget absMergeWidget2 = absMergeWidget;
                            ViewGroup viewGroup4 = absMergeWidget2.containerView;
                            if (!(viewGroup4 instanceof ViewGroup)) {
                                viewGroup4 = null;
                            }
                            vHWidgetManager.vV(absMergeWidget2, viewGroup4, null, subView);
                            function0.invoke();
                        }
                    });
                    return;
                }
                return;
            }
            ViewGroup viewGroup3 = absMergeWidget.containerView;
            if (!(viewGroup3 instanceof ViewGroup)) {
                viewGroup3 = null;
            }
            vV(absMergeWidget, viewGroup3, null, null);
            function0.invoke();
            return;
        }
        if (absMergeWidget instanceof VHWidget) {
            VHWidget vHWidget = (VHWidget) absMergeWidget;
            if (vHWidget.k && ((Boolean) this.s.getValue()).booleanValue()) {
                Lazy lazy = ServiceCache.LIZ;
                if (((InterfaceC925580a5J) ServiceCache.LIZIZ(InterfaceC925580a5J.class)).isWidgetInPreloadList(absMergeWidget.getClass())) {
                    View viewCreateWidgetNitaView = ((InterfaceC925580a5J) ServiceCache.LIZIZ(InterfaceC925580a5J.class)).createWidgetNitaView(this.h, vHWidget);
                    vHWidget.contentView = viewCreateWidgetNitaView;
                    if (viewCreateWidgetNitaView != null) {
                        ViewGroup viewGroup4 = vHWidget.containerView;
                        if (!(viewGroup4 instanceof ViewGroup)) {
                            viewGroup4 = null;
                        }
                        vV(absMergeWidget, viewGroup4, viewCreateWidgetNitaView, null);
                        function0.invoke();
                        return;
                    }
                }
            }
        }
        if (z) {
            AsyncLayoutInflater asyncLayoutInflater2 = this.j;
            if (asyncLayoutInflater2 != null) {
                int layoutId = absMergeWidget.getLayoutId();
                ViewGroup viewGroup5 = absMergeWidget.containerView;
                if (viewGroup5 instanceof ViewGroup) {
                    viewGroup2 = viewGroup5;
                }
                asyncLayoutInflater2.LIZ(layoutId, viewGroup2, new AsyncLayoutInflater.OnInflateFinishedListener() { // from class: X.0a5T
                    @Override // androidx.asynclayoutinflater.view.AsyncLayoutInflater.OnInflateFinishedListener
                    public final /* synthetic */ void onCancel(int i) {
                        AsyncLayoutInflater.OnInflateFinishedListener.CC.$default$onCancel(this, i);
                    }

                    @Override // androidx.asynclayoutinflater.view.AsyncLayoutInflater.OnInflateFinishedListener
                    public final void onInflateFinished(final View view, int i, final ViewGroup viewGroup6) throws InterruptedException {
                        int iJh2;
                        Intrinsics.checkNotNullParameter(view, "view");
                        if (this.LIZ.IV(absMergeWidget)) {
                            return;
                        }
                        AbsMergeWidget absMergeWidget2 = absMergeWidget;
                        if ((absMergeWidget2 instanceof VHWidget) && (iJh2 = ((VHWidget) absMergeWidget2).Jh()) != 0 && this.LIZ.getContext() != null) {
                            AsyncLayoutInflater asyncLayoutInflater3 = this.LIZ.j;
                            if (asyncLayoutInflater3 != null) {
                                Context context2 = this.LIZ.getContext();
                                Intrinsics.checkNotNull(context2);
                                FrameLayout frameLayout = new FrameLayout(context2);
                                final VHWidgetManager vHWidgetManager = this.LIZ;
                                final AbsMergeWidget absMergeWidget3 = absMergeWidget;
                                final Function0<Unit> function02 = function0;
                                asyncLayoutInflater3.LIZ(iJh2, frameLayout, new AsyncLayoutInflater.OnInflateFinishedListener() { // from class: X.0a5V
                                    @Override // androidx.asynclayoutinflater.view.AsyncLayoutInflater.OnInflateFinishedListener
                                    public final /* synthetic */ void onCancel(int i2) {
                                        AsyncLayoutInflater.OnInflateFinishedListener.CC.$default$onCancel(this, i2);
                                    }

                                    @Override // androidx.asynclayoutinflater.view.AsyncLayoutInflater.OnInflateFinishedListener
                                    public final void onInflateFinished(View subView, int i2, ViewGroup viewGroup7) {
                                        Intrinsics.checkNotNullParameter(subView, "subView");
                                        if (vHWidgetManager.IV(absMergeWidget3)) {
                                            C1EWF.LIZIZ(4, "VHPreLoader", "State.DESTROYED");
                                        } else {
                                            vHWidgetManager.vV(absMergeWidget3, viewGroup6, view, subView);
                                            function02.invoke();
                                        }
                                    }
                                });
                                return;
                            }
                            return;
                        }
                        this.LIZ.vV(absMergeWidget, viewGroup6, view, null);
                        function0.invoke();
                    }
                });
                return;
            }
            return;
        }
        LayoutInflater layoutInflater = this.k;
        if (layoutInflater != null) {
            int layoutId2 = absMergeWidget.getLayoutId();
            ViewGroup viewGroup6 = absMergeWidget.containerView;
            if (!(viewGroup6 instanceof ViewGroup)) {
                viewGroup6 = null;
            }
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflater, layoutId2, viewGroup6, false);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = null;
        }
        ViewGroup viewGroup7 = absMergeWidget.containerView;
        if (!(viewGroup7 instanceof ViewGroup)) {
            viewGroup7 = null;
        }
        vV(absMergeWidget, viewGroup7, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, null);
        function0.invoke();
    }

    @Override // X.C06LN
    public final AbsMergeWidget sb(ViewGroup viewGroup, LiveRecyclableWidget liveRecyclableWidget, boolean z, boolean z2, Object[] objArr) throws Throwable {
        wV(viewGroup, liveRecyclableWidget, z);
        return liveRecyclableWidget;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0072  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void AV(int r4, com.bytedance.livesdk.preview.base.VHWidget r5, boolean r6, kotlin.jvm.functions.Function0 r7, android.view.ViewGroup r8) throws java.lang.Throwable {
        /*
            r3 = this;
            java.lang.String r0 = "onViewLoadedFinishedAction"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            if (r5 == 0) goto L66
            com.bytedance.livesdk.preview.base.PreviewWidgetState r1 = r5.getMergeStatus()
            com.bytedance.livesdk.preview.base.PreviewWidgetState r0 = com.bytedance.livesdk.preview.base.PreviewWidgetState.UNLOAD
            if (r1 != r0) goto L66
            com.bytedance.livesdk.preview.base.PreviewWidgetState r0 = com.bytedance.livesdk.preview.base.PreviewWidgetState.LOADING
            r5.setMergeStatus(r0)
            X.0a3v r0 = r3.n
            r2 = 0
            if (r0 != 0) goto L1f
            java.lang.String r0 = "mVMManager"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
            r0 = r2
        L1f:
            java.lang.String r1 = "<set-?>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r0, r1)
            r5.c = r0
            com.bytedance.livesdk.preview.viewmodel.VHPreviewContext r0 = r3.xV()
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r0, r1)
            r5.d = r0
            kotlin.Lazy r0 = r3.l
            java.lang.Object r0 = r0.getValue()
            X.0ZrA r0 = (X.C916810ZrA) r0
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r0, r1)
            r5.e = r0
            kotlin.Lazy r0 = r3.f7899m
            java.lang.Object r0 = r0.getValue()
            X.0ZrO r0 = (X.C916950ZrO) r0
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r0, r1)
            r5.f = r0
            if (r8 != 0) goto L5f
            int r0 = r5.zh()
            if (r0 == 0) goto L72
            com.bytedance.livesdk.preview.base.VHWidget r0 = r5.h
            if (r0 == 0) goto L67
            android.view.ViewGroup r0 = r0.containerView
            if (r0 == 0) goto L72
            android.view.View r8 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r0, r4)
            android.view.ViewGroup r8 = (android.view.ViewGroup) r8
        L5f:
            android.view.View r0 = r3.g
            r5.i = r0
            r3.CV(r8, r5, r6, r7)
        L66:
            return
        L67:
            android.view.View r0 = r3.g
            if (r0 == 0) goto L72
            android.view.View r8 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r0, r4)
            android.view.ViewGroup r8 = (android.view.ViewGroup) r8
            goto L5f
        L72:
            r8 = r2
            goto L5f
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.livesdk.preview.base.VHWidgetManager.AV(int, com.bytedance.livesdk.preview.base.VHWidget, boolean, kotlin.jvm.functions.Function0, android.view.ViewGroup):void");
    }
}
