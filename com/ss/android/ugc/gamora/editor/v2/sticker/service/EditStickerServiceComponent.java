package com.ss.android.ugc.gamora.editor.v2.sticker.service;

import X.AbstractC732600Shj;
import X.C0LLV;
import X.C0S4R;
import X.C0SPT;
import X.C0SZ3;
import X.C0SZ4;
import X.C0TSM;
import X.C1395270mIs;
import X.C1539780q3x;
import X.C2274291DtI;
import X.C2312821FYf;
import X.C2363431HWw;
import X.C680150QfK;
import X.C680170QfM;
import X.C711610Roy;
import X.C731290Sfc;
import X.C731450Sfs;
import X.C732650Sho;
import X.C732670Shq;
import X.C732860Si9;
import X.C733260Sin;
import X.C734710Sl8;
import X.C734720Sl9;
import X.C734790SlG;
import X.C736330Snk;
import X.C736350Snm;
import X.C736370Sno;
import X.C736420Snt;
import X.C736430Snu;
import X.C736440Snv;
import X.C736460Snx;
import X.C736480Snz;
import X.C736500So1;
import X.C736540So5;
import X.C743850Szs;
import X.InterfaceC1882870yzK;
import X.InterfaceC383470Ety;
import X.InterfaceC680210QfQ;
import X.InterfaceC730710Seg;
import X.InterfaceC732660Shp;
import X.InterfaceC732920SiF;
import X.InterfaceC733940Sjt;
import X.InterfaceC733950Sju;
import X.InterfaceC734140SkD;
import X.InterfaceC734300SkT;
import X.InterfaceC734820SlJ;
import X.InterfaceC734850SlM;
import X.InterfaceC736650SoG;
import X.InterfaceC736910Sog;
import X.InterfaceC737810Sq8;
import X.InterfaceC739180SsL;
import X.InterfaceC739320SsZ;
import X.InterfaceC741090SvQ;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.GamoraAlsExtKt;
import com.bytedance.als.LogicComponent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.property.TextTemplateStickerTransformOpt;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxH;
import com.ss.android.ugc.aweme.sticker.container.StickerDisplayView;
import com.ss.android.ugc.aweme.sticker.delegate.IEditPageEventsDelegate;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.model.PreviewRenderInfo;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.gamora.editor.v2.sticker.core.EditStickerAdaptApi;
import com.ss.android.ugc.gamora.editor.v2.sticker.gesture.EditStickerGestureInterceptorApi;
import com.ss.android.ugc.gamora.editor.v2.sticker.interact2.business.sticker.tag.TagPanelApi;
import com.ss.android.ugc.gamora.editor.v2.sticker.service.EditStickerServiceComponent;
import com.ss.android.ugc.gamora.editor.v2.sticker.service.StickerContainerServiceImpl;
import com.ss.android.ugc.gamora.editor.v2.sticker.service.StickerContainerType;
import com.ss.android.ugc.tools.CukaieManifest;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import com.ss.android.ugc.tools.sticker.container.ResponsibleStickerContainer;
import com.ss.android.ugc.tools.sticker.container.StickerContainer;
import com.ss.android.ugc.tools.sticker.manager.BaseSticker;
import com.ss.android.ugc.tools.utils.UIUtils;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.ALambdaS136S0400000_17;
import kotlin.jvm.internal.ALambdaS193S1100000_17;
import kotlin.jvm.internal.ALambdaS291S0300000_17;
import kotlin.jvm.internal.ALambdaS542S0200000_17;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes10.dex */
public final class EditStickerServiceComponent extends LogicComponent<InterfaceC732660Shp> implements InterfaceC732660Shp, InterfaceC680210QfQ, InterfaceC1882870yzK {
    public static final /* synthetic */ KProperty<Object>[] B;
    public final MutableLiveData<Unit> A;
    public final ObjectContainer a;
    public final ViewGroup b;
    public final Function1<C732650Sho, Unit> c;
    public final Lazy d;
    public final Lazy e;
    public final Lazy f;
    public final Lazy g;
    public final Lazy h;
    public final Lazy i;
    public final Lazy j;
    public final Lazy k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f13947m;
    public final Lazy n;
    public final C680150QfK o;
    public final Lazy p;
    public final Lazy q;
    public final Lazy r;
    public final int s;

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f13948t;
    public final Lazy u;
    public final Lazy v;
    public final Map<String, StickerContainerServiceImpl> w;
    public StickerContainerServiceImpl x;
    public final C736330Snk y;
    public final String z;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this;
    }

    @Override // X.InterfaceC732660Shp
    public final MutableLiveData D71() {
        return this.A;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return this.z;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.EDIT_PAGE;
    }

    @Override // X.InterfaceC732660Shp
    public final C736370Sno Lv() {
        return A0();
    }

    public final C736370Sno A0() {
        return (C736370Sno) this.v.getValue();
    }

    public final EditStickerAdaptApi B0() {
        return (EditStickerAdaptApi) this.i.getValue();
    }

    public final InterfaceC730710Seg D0() {
        return (InterfaceC730710Seg) this.o.getValue(this, B[1]);
    }

    public final IEditPageEventsDelegate jy() {
        return (IEditPageEventsDelegate) this.r.getValue();
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
        B0().yL0(new InterfaceC741090SvQ() { // from class: X.0Sng
            @Override // X.InterfaceC741090SvQ
            public final void LIZ() {
            }

            @Override // X.InterfaceC741090SvQ
            public final void LIZIZ() {
            }

            @Override // X.InterfaceC741090SvQ
            public final void LIZJ() {
            }

            @Override // X.InterfaceC741090SvQ
            public final void LJ() {
            }

            @Override // X.InterfaceC741090SvQ
            public final void LIZLLL(C731290Sfc data, StickerContainer stickerDisplayView) {
                Intrinsics.checkNotNullParameter(data, "data");
                Intrinsics.checkNotNullParameter(stickerDisplayView, "stickerDisplayView");
                if (!this.LIZ.x0()) {
                    int iHashCode = stickerDisplayView.hashCode();
                    if (!this.LIZ.y.LIZIZ.contains(Integer.valueOf(iHashCode))) {
                        EditStickerServiceComponent editStickerServiceComponent = this.LIZ;
                        C736350Snm c736350Snm = C736350Snm.LIZ;
                        C732670Shq c732670Shq = editStickerServiceComponent.z0().LIZIZ;
                        if (c732670Shq == null) {
                            c732670Shq = new C732670Shq(editStickerServiceComponent.A0().LIZIZ, editStickerServiceComponent.A0().LJIIIZ);
                        }
                        c736350Snm.getClass();
                        C736350Snm.LJIILL(stickerDisplayView, c732670Shq);
                        C736350Snm.LJIJ(stickerDisplayView, editStickerServiceComponent.z0().LIZIZ);
                        this.LIZ.y.LIZIZ.add(Integer.valueOf(iHashCode));
                    }
                }
                for (Map.Entry entry : ((LinkedHashMap) this.LIZ.w).entrySet()) {
                    if (Intrinsics.areEqual(((StickerContainerServiceImpl) entry.getValue()).LIZ, stickerDisplayView) && !Intrinsics.areEqual(((StickerContainerServiceImpl) entry.getValue()).LIZIZ, data.LIZJ)) {
                        StickerContainerServiceImpl stickerContainerServiceImpl = (StickerContainerServiceImpl) entry.getValue();
                        stickerContainerServiceImpl.LIZ.LIZLLL();
                        C734790SlG c734790SlG = stickerContainerServiceImpl.LJIIL;
                        if (c734790SlG != null) {
                            c734790SlG.c = null;
                        }
                        C735840Smx c735840Smx = stickerContainerServiceImpl.LJIIIZ;
                        c735840Smx.getClass();
                        try {
                            c735840Smx.c.removeObserver(c735840Smx.z);
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.s.a.u.t.st.boundingbox.BoundingBoxView", "removeVisibilityObserver", "java/lang/Throwable", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                        }
                        C735650Sme c735650Sme = stickerContainerServiceImpl.LJIIJ;
                        c735650Sme.getClass();
                        try {
                            c735650Sme.b.removeObserver(c735650Sme.d);
                        } catch (Throwable th2) {
                            CatcherTrace.reportThrowable(th2, "c.s.a.u.t.st.bub.StickerBubbleView", "removeVisibilityObserver", "java/lang/Throwable", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th2);
                        }
                    }
                }
                EditStickerServiceComponent editStickerServiceComponent2 = this.LIZ;
                if (editStickerServiceComponent2.x == null) {
                    editStickerServiceComponent2.pE0();
                }
                InterfaceC733950Sju interfaceC733950SjuM6 = this.LIZ.M6(data.LIZJ);
                Intrinsics.checkNotNull(interfaceC733950SjuM6, "null cannot be cast to non-null type com.ss.android.ugc.gamora.editor.v2.sticker.service.StickerContainerServiceImpl");
                final StickerContainerServiceImpl stickerContainerServiceImpl2 = (StickerContainerServiceImpl) interfaceC733950SjuM6;
                if (this.LIZ.x0()) {
                    this.LIZ.Q0(stickerDisplayView, stickerContainerServiceImpl2, true);
                }
                stickerContainerServiceImpl2.getClass();
                stickerDisplayView.LIZ(stickerContainerServiceImpl2.LJ, stickerContainerServiceImpl2.LJJIIJZLJL);
                Iterator it = ((ArrayList) stickerContainerServiceImpl2.LJLLI()).iterator();
                while (it.hasNext()) {
                    View viewLJJI = ((BaseSticker) it.next()).LJJI();
                    ViewParent parent = viewLJJI.getParent();
                    if (parent instanceof ViewGroup) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView((ViewGroup) parent, viewLJJI);
                    }
                    stickerDisplayView.addView(viewLJJI);
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(stickerContainerServiceImpl2.LJIIIZ, stickerContainerServiceImpl2.LJJJZ());
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(stickerContainerServiceImpl2.LJIIJ, stickerContainerServiceImpl2.LJJJZ());
                stickerContainerServiceImpl2.LIZ = stickerDisplayView;
                C734710Sl8 c734710Sl8 = stickerContainerServiceImpl2.LJFF;
                c734710Sl8.getClass();
                c734710Sl8.LIZ = stickerDisplayView;
                C734790SlG c734790SlG2 = stickerContainerServiceImpl2.LJIIL;
                if (c734790SlG2 != null) {
                    c734790SlG2.c = stickerDisplayView;
                }
                stickerDisplayView.LIZ(stickerContainerServiceImpl2.LJ, stickerContainerServiceImpl2.LJJIIJZLJL);
                stickerDisplayView.LIZJ(stickerContainerServiceImpl2.LJ);
                C735840Smx c735840Smx2 = stickerContainerServiceImpl2.LJIIIZ;
                c735840Smx2.getClass();
                try {
                    c735840Smx2.c.observeForever(c735840Smx2.z);
                } catch (Throwable th3) {
                    CatcherTrace.reportThrowable(th3, "c.s.a.u.t.st.boundingbox.BoundingBoxView", "addVisibilityObserver", "java/lang/Throwable", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th3);
                }
                C735650Sme c735650Sme2 = stickerContainerServiceImpl2.LJIIJ;
                c735650Sme2.getClass();
                try {
                    c735650Sme2.b.observeForever(c735650Sme2.d);
                } catch (Throwable th4) {
                    CatcherTrace.reportThrowable(th4, "c.s.a.u.t.st.bub.StickerBubbleView", "addVisibilityObserver", "java/lang/Throwable", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th4);
                }
                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler, "EditStickerServiceComponent$onCreate$1_onBindData");
                final EditStickerServiceComponent editStickerServiceComponent3 = this.LIZ;
                transmitHandler.post(new Runnable() { // from class: X.0Sni
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        editStickerServiceComponent3.jy().LJIIJJI().Hd(stickerContainerServiceImpl2.LIZIZ);
                        editStickerServiceComponent3.B0().AX();
                    }
                });
            }
        });
    }

    public final boolean x0() {
        return B0().F41().LIZJ();
    }

    public final C732650Sho z0() {
        return (C732650Sho) this.p.getValue();
    }

    public final boolean isPlaying() {
        return B0().jy().getEditor().isPlaying();
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(EditStickerServiceComponent.class, "editRatioApi", "getEditRatioApi()Lcom/ss/android/ugc/gamora/editor/ratio/EditRatioApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(EditStickerServiceComponent.class, "editStickerApiV2", "getEditStickerApiV2()Lcom/ss/android/ugc/gamora/editor/v2/sticker/core/EditStickerApiV2;", 0);
        Reflection.property1(propertyReference1Impl2);
        B = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    @Override // X.InterfaceC732660Shp
    public final List<InterfaceC733950Sju> AM() {
        Collection collectionValues = ((LinkedHashMap) this.w).values();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(collectionValues, 10));
        Iterator it = collectionValues.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        return arrayList;
    }

    public final void t0() {
        if (!Intrinsics.areEqual(ThreadMethodProxy.currentThread(), ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()))) {
            C743850Szs.LIZJ.LJI("EditStickerServiceComponent", new RuntimeException("init must call on main thread"));
        }
    }

    @Override // X.InterfaceC732660Shp
    public final boolean VK0() {
        List<BaseSticker> listLJLLI;
        Iterator it = ((LinkedHashMap) this.w).entrySet().iterator();
        while (it.hasNext()) {
            List<BaseSticker> listLJLLI2 = ((StickerContainerServiceImpl) ((Map.Entry) it.next()).getValue()).LJLLI();
            if (!(listLJLLI2 instanceof Collection) || !((ArrayList) listLJLLI2).isEmpty()) {
                Iterator it2 = ((ArrayList) listLJLLI2).iterator();
                while (it2.hasNext()) {
                    if (((BaseSticker) it2.next()).LJJLI() == 2001) {
                        return true;
                    }
                }
            }
        }
        StickerContainerServiceImpl stickerContainerServiceImplPE0 = pE0();
        if (stickerContainerServiceImplPE0 != null && (listLJLLI = stickerContainerServiceImplPE0.LJLLI()) != null && !listLJLLI.isEmpty()) {
            Iterator<BaseSticker> it3 = listLJLLI.iterator();
            while (it3.hasNext()) {
                if (it3.next().LJJLI() == 2001) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onDestroy() {
        StickerContainer stickerContainer;
        FrameLayout mStickerLayer;
        FrameLayout mStickerLayer2;
        super.onDestroy();
        Iterator it = ((LinkedHashMap) this.w).entrySet().iterator();
        while (it.hasNext()) {
            StickerContainer stickerContainer2 = ((StickerContainerServiceImpl) ((Map.Entry) it.next()).getValue()).LIZ;
            if (stickerContainer2 != null && (mStickerLayer2 = stickerContainer2.getMStickerLayer()) != null) {
                C736350Snm.LIZ.getClass();
                C736350Snm.LJIIZILJ(mStickerLayer2);
            }
        }
        ((LinkedHashMap) this.w).clear();
        StickerContainerServiceImpl stickerContainerServiceImpl = this.x;
        if (stickerContainerServiceImpl != null && (stickerContainer = stickerContainerServiceImpl.LIZ) != null && (mStickerLayer = stickerContainer.getMStickerLayer()) != null) {
            C736350Snm.LIZ.getClass();
            C736350Snm.LJIIZILJ(mStickerLayer);
        }
        this.x = null;
    }

    public final boolean u0() {
        Iterator it = ((LinkedHashMap) this.w).entrySet().iterator();
        int size = 0;
        while (it.hasNext()) {
            List<BaseSticker> listLJLLI = ((StickerContainerServiceImpl) ((Map.Entry) it.next()).getValue()).LJLLI();
            ArrayList arrayList = new ArrayList();
            for (BaseSticker baseSticker : listLJLLI) {
                BaseSticker baseSticker2 = baseSticker;
                if (baseSticker2.LJJLI() != 5 && !baseSticker2.LJJIJIIJIL()) {
                    arrayList.add(baseSticker);
                }
            }
            size += arrayList.size();
        }
        if (size >= ABManager.getInstance().getIntValue(true, "sticker_max_count", 31744, 30)) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC732660Shp
    public final InterfaceC733950Sju Xw0() {
        ViewGroup viewGroup;
        StickerContainer stickerContainerS0;
        String str;
        C731290Sfc c731290Sfc;
        Function0 function0;
        Pair pair = (Pair) B0().Ak().getValue();
        if (pair == null || (function0 = (Function0) pair.getSecond()) == null || (viewGroup = (StickerContainer) function0.invoke()) == null) {
            viewGroup = this.b;
        }
        if (viewGroup instanceof StickerContainer) {
            stickerContainerS0 = viewGroup;
        } else {
            stickerContainerS0 = null;
        }
        if (stickerContainerS0 == null && (stickerContainerS0 = (StickerContainer) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.rn4)) == null) {
            stickerContainerS0 = s0(viewGroup);
        }
        stickerContainerS0.setId(R.id.rn4);
        SceneContextHookUtil.setViewInvokePoint(stickerContainerS0, "com.ss.android.ugc.gamora.editor.v2.sticker.service.EditStickerServiceComponent.projectStickerService()");
        if (!x0() && !C0S4R.LIZ()) {
            E0(stickerContainerS0);
        }
        if (pair == null || (c731290Sfc = (C731290Sfc) pair.getFirst()) == null || (str = c731290Sfc.LIZJ) == null) {
            str = z0().LIZ;
        }
        if (!this.w.containsKey(str)) {
            t0();
            StickerContainerServiceImpl stickerContainerServiceImpl = new StickerContainerServiceImpl(stickerContainerS0, str, (C736540So5) this.f13948t.getValue(), ((C732860Si9) this.q.getValue()).LJIIJJI);
            stickerContainerServiceImpl.LJIIZILJ = new EditStickerServiceComponent$stickerService$service$1$1(B0().jy().LJIIJJI());
            stickerContainerServiceImpl.LJIJ = new ALambdaS193S1100000_17(this, str, 5);
            stickerContainerServiceImpl.LJIJJLI = new ALambdaS848S0100000_17(this, 1284);
            stickerContainerServiceImpl.LJIJJ = new ALambdaS848S0100000_17(this, 1285);
            new ALambdaS848S0100000_17(this, 1286);
            stickerContainerServiceImpl.LJIJI = new ALambdaS848S0100000_17(this, 1287);
            stickerContainerServiceImpl.LJJIFFI = new ALambdaS848S0100000_17(this, 1288);
            stickerContainerServiceImpl.LJIL = new ALambdaS901S0100000_17(this, 946);
            stickerContainerServiceImpl.LJJ = new ALambdaS848S0100000_17(this, 1289);
            C743850Szs c743850Szs = C743850Szs.LIZJ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("create sticker service, uuid:");
            sb.append(str);
            sb.append(" parent:");
            sb.append(Integer.toHexString(viewGroup.hashCode()));
            c743850Szs.LJIILIIL("EditStickerServiceComponent", "stickerService", StringBuilderCache.release(sb));
            F0(stickerContainerServiceImpl, new ALambdaS901S0100000_17(this, 944));
            if (x0()) {
                Q0(stickerContainerS0, stickerContainerServiceImpl, true);
                N0(stickerContainerServiceImpl);
            } else if (C0S4R.LIZ()) {
                I0(stickerContainerServiceImpl, stickerContainerS0);
            }
            jy().getGestureService().LIZLLL(str, new C2312821FYf(CameraPositionSearchWaitTime.DEFAULT, stickerContainerServiceImpl.LJJIZ()));
            this.w.put(str, stickerContainerServiceImpl);
        }
        Object obj = ((LinkedHashMap) this.w).get(str);
        Intrinsics.checkNotNull(obj);
        return (InterfaceC733950Sju) obj;
    }

    @Override // X.InterfaceC732660Shp
    public final StickerContainerServiceImpl pE0() {
        C711610Roy c711610RoyF9;
        if (this.x == null) {
            StickerContainer stickerContainer = (StickerContainer) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.b, R.id.u3z);
            if (stickerContainer == null) {
                return null;
            }
            stickerContainer.setTag("project");
            stickerContainer.setId(R.id.u3z);
            SceneContextHookUtil.setViewInvokePoint(stickerContainer, "com.ss.android.ugc.gamora.editor.v2.sticker.service.EditStickerServiceComponent.projectStickerService()");
            if (((EditStickerAdaptApi) this.a.LJII(null, EditStickerAdaptApi.class)).F41().LIZ == EditStickerAdaptApi.StickerEnvironmentConfig.PageType.INFINI_EDIT_PAGE) {
                ViewGroup.LayoutParams layoutParams = stickerContainer.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
                if (!x0() && (c711610RoyF9 = jy().LJFF().f9()) != null) {
                    layoutParams2.topMargin = c711610RoyF9.LIZ;
                    layoutParams2.bottomMargin = c711610RoyF9.LIZIZ;
                    layoutParams2.height = c711610RoyF9.LIZLLL;
                }
            }
            if (!x0() && !C0S4R.LIZ()) {
                E0(stickerContainer);
            }
            StickerContainerServiceImpl stickerContainerServiceImpl = new StickerContainerServiceImpl(stickerContainer, "project", (C736540So5) this.f13948t.getValue(), ((C732860Si9) this.q.getValue()).LJIIJJI);
            stickerContainerServiceImpl.LJIIZILJ = new EditStickerServiceComponent$projectStickerService$3$1(B0().jy().LJIIJJI());
            stickerContainerServiceImpl.LJIJJLI = new ALambdaS848S0100000_17(this, 1275);
            stickerContainerServiceImpl.LJIJJ = new ALambdaS848S0100000_17(this, 1276);
            stickerContainerServiceImpl.LJIJ = new ALambdaS848S0100000_17(this, 1277);
            new ALambdaS848S0100000_17(this, 1278);
            stickerContainerServiceImpl.LJIJI = new ALambdaS848S0100000_17(this, 1279);
            stickerContainerServiceImpl.LJJIFFI = new ALambdaS848S0100000_17(this, OpenOptimizeTakePhotoMaxH.OPTION_H);
            stickerContainerServiceImpl.LJIL = new ALambdaS901S0100000_17(this, 943);
            stickerContainerServiceImpl.LJJ = new ALambdaS848S0100000_17(this, 1281);
            this.x = stickerContainerServiceImpl;
            stickerContainerServiceImpl.LJIILLIIL = true;
            StickerContainerServiceImpl stickerContainerServiceImpl2 = this.x;
            Intrinsics.checkNotNull(stickerContainerServiceImpl2);
            F0(stickerContainerServiceImpl2, AFLambdaS356S0000000_4.get$arr$(657));
            if (x0()) {
                StickerContainerServiceImpl stickerContainerServiceImpl3 = this.x;
                Intrinsics.checkNotNull(stickerContainerServiceImpl3);
                Q0(stickerContainer, stickerContainerServiceImpl3, true);
                StickerContainerServiceImpl stickerContainerServiceImpl4 = this.x;
                Intrinsics.checkNotNull(stickerContainerServiceImpl4);
                O0(stickerContainerServiceImpl4);
            } else if (C0S4R.LIZ()) {
                StickerContainerServiceImpl stickerContainerServiceImpl5 = this.x;
                Intrinsics.checkNotNull(stickerContainerServiceImpl5);
                I0(stickerContainerServiceImpl5, stickerContainer);
            }
            C0SPT gestureService = jy().getGestureService();
            StickerContainerServiceImpl stickerContainerServiceImpl6 = this.x;
            Intrinsics.checkNotNull(stickerContainerServiceImpl6);
            gestureService.LIZJ(new C0SZ3((AbstractC732600Shj) stickerContainerServiceImpl6.LJJIZ(), this.a));
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "EditStickerServiceComponent_projectStickerService");
            transmitHandler.post(new Runnable() { // from class: X.0Snj
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    EditStickerServiceComponent editStickerServiceComponent = this.a;
                    StickerContainerServiceImpl stickerContainerServiceImpl7 = editStickerServiceComponent.x;
                    if (stickerContainerServiceImpl7 != null) {
                        editStickerServiceComponent.jy().LJIIJJI().Hd(stickerContainerServiceImpl7.LIZIZ);
                    }
                }
            });
        }
        return this.x;
    }

    public final void P0(boolean z) {
        if (z) {
            B0().jy().getEditor().LIZ(100);
        } else {
            B0().jy().getEditor().pause();
        }
    }

    public final StickerContainer s0(ViewGroup viewGroup) {
        StickerContainer stickerDisplayView;
        if (C0S4R.LIZ()) {
            stickerDisplayView = new ResponsibleStickerContainer(C2274291DtI.LJ(this), null, 6);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(stickerDisplayView, new FrameLayout.LayoutParams(-1, -1));
            stickerDisplayView.setTag("pack");
        } else {
            stickerDisplayView = new StickerDisplayView(C2274291DtI.LJ(this), null, 6);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(stickerDisplayView, new FrameLayout.LayoutParams(-1, -1));
        }
        viewGroup.addView(stickerDisplayView, 0);
        return stickerDisplayView;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC732660Shp
    public final InterfaceC733950Sju M6(String curPackUuid) {
        String str;
        ViewGroup viewGroup;
        StickerContainer stickerContainerS0;
        Function0 function0;
        C731290Sfc c731290Sfc;
        Intrinsics.checkNotNullParameter(curPackUuid, "curPackUuid");
        if (curPackUuid.length() != 0) {
            Pair pair = (Pair) B0().Ak().getValue();
            if (pair == null || (c731290Sfc = (C731290Sfc) pair.getFirst()) == null || (str = c731290Sfc.LIZJ) == null) {
                str = z0().LIZ;
            }
            if (!Intrinsics.areEqual(curPackUuid, str)) {
                if (!this.w.containsKey(curPackUuid)) {
                    t0();
                    C743850Szs c743850Szs = C743850Szs.LIZJ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("cur pack:");
                    sb.append(curPackUuid);
                    sb.append(" not create sticker service!!!!");
                    c743850Szs.LJIILJJIL("EditStickerServiceComponent", "stickerService", StringBuilderCache.release(sb));
                    Function1<? super String, ? extends StickerContainer> function1 = z0().LIZJ;
                    if (function1 == null || (stickerContainerS0 = function1.invoke(curPackUuid)) == null) {
                        Pair pair2 = (Pair) B0().Ak().getValue();
                        if (pair2 == null || (function0 = (Function0) pair2.getSecond()) == null || (viewGroup = (StickerContainer) function0.invoke()) == null) {
                            viewGroup = this.b;
                        }
                        if ((!(viewGroup instanceof StickerContainer) || (stickerContainerS0 = viewGroup) == null) && (stickerContainerS0 = (StickerContainer) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.rn4)) == null) {
                            stickerContainerS0 = s0(viewGroup);
                        }
                    }
                    StickerContainerServiceImpl stickerContainerServiceImpl = new StickerContainerServiceImpl(stickerContainerS0, curPackUuid, (C736540So5) this.f13948t.getValue(), ((C732860Si9) this.q.getValue()).LJIIJJI);
                    stickerContainerServiceImpl.LJIIZILJ = new EditStickerServiceComponent$stickerService$service$2$1(B0().jy().LJIIJJI());
                    stickerContainerServiceImpl.LJIJ = new ALambdaS193S1100000_17(this, curPackUuid, 6);
                    stickerContainerServiceImpl.LJIJJLI = new ALambdaS848S0100000_17(this, 1290);
                    stickerContainerServiceImpl.LJIJJ = new ALambdaS848S0100000_17(this, 1291);
                    new ALambdaS848S0100000_17(this, 1292);
                    stickerContainerServiceImpl.LJIJI = new ALambdaS848S0100000_17(this, 1293);
                    stickerContainerServiceImpl.LJJIFFI = new ALambdaS848S0100000_17(this, 1294);
                    stickerContainerServiceImpl.LJIL = new ALambdaS901S0100000_17(this, 947);
                    stickerContainerServiceImpl.LJJ = new ALambdaS848S0100000_17(this, 1295);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("create sticker service, uuid:");
                    sb2.append(curPackUuid);
                    c743850Szs.LJIILIIL("EditStickerServiceComponent", "stickerService", StringBuilderCache.release(sb2));
                    N0(stickerContainerServiceImpl);
                    F0(stickerContainerServiceImpl, new ALambdaS901S0100000_17(this, 945));
                    jy().getGestureService().LIZLLL(curPackUuid, new C2312821FYf(CameraPositionSearchWaitTime.DEFAULT, stickerContainerServiceImpl.LJJIZ()));
                    this.w.put(curPackUuid, stickerContainerServiceImpl);
                }
                Object obj = ((LinkedHashMap) this.w).get(curPackUuid);
                Intrinsics.checkNotNull(obj);
                return (InterfaceC733950Sju) obj;
            }
        }
        return Xw0();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void E0(final StickerContainer stickerContainer) {
        String str;
        boolean zLIZIZ;
        int i;
        Long l;
        C731290Sfc c731290Sfc;
        if (this.y.LIZIZ.contains(Integer.valueOf(stickerContainer.hashCode()))) {
            return;
        }
        Pair<Integer, Integer> pairDd = jy().LJIIJJI().Dd();
        int iIntValue = pairDd.getFirst().intValue();
        int iIntValue2 = pairDd.getSecond().intValue();
        Pair pair = (Pair) B0().Ak().getValue();
        if (pair == null || (c731290Sfc = (C731290Sfc) pair.getFirst()) == null || (str = c731290Sfc.LIZJ) == null) {
            str = z0().LIZ;
        }
        InterfaceC733940Sjt interfaceC733940SjtLJLJLLL = jy().LIZLLL().LJLJLLL();
        if (interfaceC733940SjtLJLJLLL != null) {
            zLIZIZ = interfaceC733940SjtLJLJLLL.LIZIZ(str);
        } else {
            zLIZIZ = false;
        }
        int iIntValue3 = C0LLV.LIZIZ().getSecond().intValue();
        if (!zLIZIZ) {
            iIntValue3 = iIntValue2;
        }
        if (iIntValue > 0 && iIntValue2 > 0) {
            ViewGroup.LayoutParams layoutParams = stickerContainer.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
            layoutParams2.width = iIntValue;
            layoutParams2.height = iIntValue3;
            int i2 = 17;
            if (zLIZIZ) {
                i = 17;
            } else {
                i = 1;
            }
            layoutParams2.gravity = i;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(stickerContainer, layoutParams2);
            Object parent = stickerContainer.getParent();
            Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.ViewGroup");
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((View) parent, R.id.lva);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                ViewGroup.LayoutParams layoutParams3 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams3, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
                FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) layoutParams3;
                layoutParams4.width = iIntValue;
                layoutParams4.height = iIntValue3;
                if (!zLIZIZ) {
                    i2 = 1;
                }
                layoutParams4.gravity = i2;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, layoutParams4);
            }
            C736420Snt c736420SntPd = jy().LJIIJJI().Pd();
            if (c736420SntPd != null && (l = c736420SntPd.LJIIL) != null && l.longValue() == 0) {
                C1395270mIs.LIZJ(0L, new ALambdaS136S0400000_17(this, c736420SntPd, stickerContainer, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, 5));
            }
            C736350Snm c736350Snm = C736350Snm.LIZ;
            boolean zLIZ = TextTemplateStickerTransformOpt.LIZ();
            c736350Snm.getClass();
            ConcurrentHashMap<WeakReference<ViewGroup>, C736430Snu> concurrentHashMap = C736350Snm.LJ;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry<WeakReference<ViewGroup>, C736430Snu> entry : concurrentHashMap.entrySet()) {
                if (Intrinsics.areEqual(entry.getKey().get(), stickerContainer)) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
            if (linkedHashMap.isEmpty()) {
                if (zLIZ) {
                    C736350Snm.LJIILL(stickerContainer, new C732670Shq(3, (Function1) null));
                    C736350Snm.LIZIZ(stickerContainer);
                    ConcurrentHashMap<WeakReference<ViewGroup>, C736430Snu> concurrentHashMap2 = C736350Snm.LJ;
                    LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                    for (Map.Entry<WeakReference<ViewGroup>, C736430Snu> entry2 : concurrentHashMap2.entrySet()) {
                        if (Intrinsics.areEqual(entry2.getKey().get(), stickerContainer)) {
                            linkedHashMap2.put(entry2.getKey(), entry2.getValue());
                        }
                    }
                    if (!linkedHashMap2.isEmpty()) {
                        for (Map.Entry entry3 : linkedHashMap2.entrySet()) {
                            C736350Snm.LJ.put(entry3.getKey(), C736430Snu.LIZ((C736430Snu) entry3.getValue(), iIntValue, iIntValue3, 0, 0, iIntValue, iIntValue3, 0, 76));
                        }
                    }
                } else {
                    C736350Snm.LIZIZ(stickerContainer);
                }
            } else {
                for (Map.Entry entry4 : linkedHashMap.entrySet()) {
                    if (zLIZ) {
                        C736350Snm.LJ.put(entry4.getKey(), C736430Snu.LIZ((C736430Snu) entry4.getValue(), iIntValue, iIntValue3, 0, 0, iIntValue, iIntValue3, 0, 76));
                    } else {
                        C736350Snm.LJ.put(entry4.getKey(), C736430Snu.LIZ((C736430Snu) entry4.getValue(), iIntValue, iIntValue3, 0, 0, 0, 0, 0, 124));
                    }
                }
            }
            C736350Snm.LIZ(stickerContainer, "updateContainerSize");
            jy().LJFF().LIZIZ(iIntValue, iIntValue3, stickerContainer);
            ((EditStickerGestureInterceptorApi) this.l.getValue()).nv0(iIntValue, iIntValue3);
            C743850Szs c743850Szs = C743850Szs.LIZJ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[EditStickerServiceComponent:initStickerContainer] ve init width:");
            sb.append(iIntValue);
            sb.append(" height:");
            sb.append(iIntValue3);
            c743850Szs.LJIIJ(StringBuilderCache.release(sb));
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(stickerContainer.getViewTreeObserver(), new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.0Snh
            public int a;

            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                int i3;
                if ((stickerContainer.getWidth() == 0 || stickerContainer.getHeight() == 0) && (i3 = this.a) < 3) {
                    this.a = i3 + 1;
                    C743850Szs c743850Szs2 = C743850Szs.LIZJ;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("retry width: ");
                    sb2.append(stickerContainer.getWidth());
                    sb2.append(", height: ");
                    sb2.append(stickerContainer.getHeight());
                    sb2.append(" retry count:");
                    sb2.append(this.a);
                    c743850Szs2.LJIILLIIL("EditStickerServiceComponent", "onGlobalLayout", StringBuilderCache.release(sb2));
                    return;
                }
                if (!this.y.LIZ) {
                    C736350Snm.LIZ.getClass();
                    C736350Snm.LIZIZ(null);
                    this.y.LIZ = true;
                }
                C736350Snm c736350Snm2 = C736350Snm.LIZ;
                StickerContainer stickerContainer2 = stickerContainer;
                C732670Shq c732670Shq = this.z0().LIZIZ;
                if (c732670Shq == null) {
                    c732670Shq = new C732670Shq(this.A0().LIZIZ, this.A0().LJIIIZ);
                }
                c736350Snm2.getClass();
                C736350Snm.LJIILL(stickerContainer2, c732670Shq);
                if (TextTemplateStickerTransformOpt.LIZ()) {
                    int iLJ = C736350Snm.LJ(stickerContainer);
                    int iLIZJ = C736350Snm.LIZJ(stickerContainer);
                    if (iLJ <= 1 || iLIZJ <= 1) {
                        C736350Snm.LJIJ(stickerContainer, this.z0().LIZIZ);
                    }
                } else {
                    C736350Snm.LJIJ(stickerContainer, this.z0().LIZIZ);
                }
                C743850Szs c743850Szs3 = C743850Szs.LIZJ;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("width: ");
                sb3.append(stickerContainer.getWidth());
                sb3.append(", height: ");
                sb3.append(stickerContainer.getHeight());
                sb3.append(" coordinateConfig:");
                sb3.append(this.z0().LIZIZ);
                c743850Szs3.LJIILLIIL("EditStickerServiceComponent", "onGlobalLayout", StringBuilderCache.release(sb3));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(stickerContainer.getViewTreeObserver(), this);
            }
        });
        this.y.LIZIZ.add(Integer.valueOf(stickerContainer.hashCode()));
        C1395270mIs.LIZJ(0L, new ALambdaS848S0100000_17(this, 1274));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void N0(StickerContainerServiceImpl stickerContainerServiceImpl) {
        int canvasWidthOnSurface;
        PreviewRenderInfo previewRenderInfoInvoke;
        PreviewRenderInfo previewRenderInfoInvoke2;
        if (C0S4R.LIZ()) {
            ((EditStickerAdaptApi) this.a.LJII(null, EditStickerAdaptApi.class)).F41();
            if (jy().LIZLLL().LJLLL().LJIIJ()) {
                Function0<PreviewRenderInfo> function0 = stickerContainerServiceImpl.LJIJ;
                int canvasHeightOnSurface = 0;
                if (function0 != null && (previewRenderInfoInvoke2 = function0.invoke()) != null) {
                    canvasWidthOnSurface = previewRenderInfoInvoke2.getCanvasWidthOnSurface();
                } else {
                    canvasWidthOnSurface = 0;
                }
                Integer numValueOf = Integer.valueOf(canvasWidthOnSurface);
                Function0<PreviewRenderInfo> function02 = stickerContainerServiceImpl.LJIJ;
                if (function02 != null && (previewRenderInfoInvoke = function02.invoke()) != null) {
                    canvasHeightOnSurface = previewRenderInfoInvoke.getCanvasHeightOnSurface();
                }
                Pair pair = TuplesKt.to(numValueOf, Integer.valueOf(canvasHeightOnSurface));
                int iIntValue = ((Number) pair.getFirst()).intValue();
                int iIntValue2 = ((Number) pair.getSecond()).intValue();
                Pair pair2 = TuplesKt.to(Integer.valueOf(((C736440Snv) stickerContainerServiceImpl.LJJI.LIZIZ.getValue()).LIZJ.LIZ), Integer.valueOf(((C736440Snv) stickerContainerServiceImpl.LJJI.LIZIZ.getValue()).LIZJ.LIZIZ));
                int iIntValue3 = ((Number) pair2.getFirst()).intValue();
                int iIntValue4 = ((Number) pair2.getSecond()).intValue();
                Pair pair3 = TuplesKt.to(Integer.valueOf(((C736440Snv) stickerContainerServiceImpl.LJJI.LIZIZ.getValue()).LIZLLL.LIZ), Integer.valueOf(((C736440Snv) stickerContainerServiceImpl.LJJI.LIZIZ.getValue()).LIZLLL.LIZIZ));
                int iIntValue5 = ((Number) pair3.getFirst()).intValue();
                int iIntValue6 = ((Number) pair3.getSecond()).intValue();
                int iLIZLLL = (C1539780q3x.LIZLLL(C2274291DtI.LJ(this)) - iIntValue) / 2;
                int i = ((C736440Snv) stickerContainerServiceImpl.LJJI.LIZIZ.getValue()).LIZJ.LIZLLL;
                float f = iLIZLLL;
                float f2 = i;
                stickerContainerServiceImpl.LJJLIIIIJ(new C734720Sl9(iIntValue3, iIntValue4, iIntValue, iIntValue2, f, f2, f, f2, 0.0f, 0.0f, iIntValue5, iIntValue6));
                stickerContainerServiceImpl.LJIIJJI = true;
                stickerContainerServiceImpl.LJJLIIIJ();
                C743850Szs c743850Szs = C743850Szs.LIZJ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("setPackCoordinateSystemParams(");
                sb.append(stickerContainerServiceImpl.LIZIZ);
                sb.append(')');
                c743850Szs.LJIILLIIL("EditStickerServiceComponent", StringBuilderCache.release(sb), "===========笔记链路 START ==============");
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("setPackCoordinateSystemParams(");
                sb2.append(stickerContainerServiceImpl.LIZIZ);
                sb2.append(')');
                String strRelease = StringBuilderCache.release(sb2);
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("canvas width: ");
                sb3.append(iIntValue);
                sb3.append(", canvas height: ");
                sb3.append(iIntValue2);
                c743850Szs.LJIILLIIL("EditStickerServiceComponent", strRelease, StringBuilderCache.release(sb3));
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("setPackCoordinateSystemParams(");
                sb4.append(stickerContainerServiceImpl.LIZIZ);
                sb4.append(')');
                String strRelease2 = StringBuilderCache.release(sb4);
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("surface width: ");
                sb5.append(iIntValue3);
                sb5.append(", surface height: ");
                sb5.append(iIntValue4);
                c743850Szs.LJIILLIIL("EditStickerServiceComponent", strRelease2, StringBuilderCache.release(sb5));
                StringBuilder sb6 = StringBuilderCache.get();
                sb6.append("setPackCoordinateSystemParams(");
                sb6.append(stickerContainerServiceImpl.LIZIZ);
                sb6.append(')');
                String strRelease3 = StringBuilderCache.release(sb6);
                StringBuilder sb7 = StringBuilderCache.get();
                sb7.append("touch layer width: ");
                sb7.append(iIntValue5);
                sb7.append(", touch layer height: ");
                sb7.append(iIntValue6);
                c743850Szs.LJIILLIIL("EditStickerServiceComponent", strRelease3, StringBuilderCache.release(sb7));
                StringBuilder sb8 = StringBuilderCache.get();
                sb8.append("setPackCoordinateSystemParams(");
                sb8.append(stickerContainerServiceImpl.LIZIZ);
                sb8.append(')');
                String strRelease4 = StringBuilderCache.release(sb8);
                StringBuilder sb9 = StringBuilderCache.get();
                sb9.append("offset x of screen: ");
                sb9.append(iLIZLLL);
                sb9.append(", offset y of screen: ");
                sb9.append(i);
                c743850Szs.LJIILLIIL("EditStickerServiceComponent", strRelease4, StringBuilderCache.release(sb9));
                StringBuilder sb10 = StringBuilderCache.get();
                sb10.append("setPackCoordinateSystemParams(");
                sb10.append(stickerContainerServiceImpl.LIZIZ);
                sb10.append(')');
                c743850Szs.LJIILLIIL("EditStickerServiceComponent", StringBuilderCache.release(sb10), "===========笔记链路 END ==============");
                return;
            }
            Pair<Integer, Integer> pairDd = jy().LJIIJJI().Dd();
            int iIntValue7 = pairDd.getFirst().intValue();
            int iIntValue8 = pairDd.getSecond().intValue();
            int iLIZLLL2 = (C1539780q3x.LIZLLL(C2274291DtI.LJ(this)) - iIntValue7) / 2;
            int i2 = ((C736440Snv) stickerContainerServiceImpl.LJJI.LIZIZ.getValue()).LIZJ.LIZLLL;
            Pair pair4 = TuplesKt.to(Integer.valueOf(((C736440Snv) stickerContainerServiceImpl.LJJI.LIZIZ.getValue()).LIZLLL.LIZ), Integer.valueOf(((C736440Snv) stickerContainerServiceImpl.LJJI.LIZIZ.getValue()).LIZLLL.LIZIZ));
            int iIntValue9 = ((Number) pair4.getFirst()).intValue();
            int iIntValue10 = ((Number) pair4.getSecond()).intValue();
            float f3 = iIntValue7;
            float f4 = iIntValue8;
            float f5 = iLIZLLL2;
            float f6 = i2;
            stickerContainerServiceImpl.LJJLIIIIJ(new C734720Sl9(f3, f4, f3, f4, f5, f6, f5, f6, 0.0f, 0.0f, iIntValue9, iIntValue10));
            stickerContainerServiceImpl.LJJLIIIJ();
            C743850Szs c743850Szs2 = C743850Szs.LIZJ;
            StringBuilder sb11 = StringBuilderCache.get();
            sb11.append("setPackCoordinateSystemParams(");
            sb11.append(stickerContainerServiceImpl.LIZIZ);
            sb11.append(')');
            c743850Szs2.LJIILLIIL("EditStickerServiceComponent", StringBuilderCache.release(sb11), "===========非笔记链路 START ==============");
            StringBuilder sb12 = StringBuilderCache.get();
            sb12.append("setPackCoordinateSystemParams(");
            sb12.append(stickerContainerServiceImpl.LIZIZ);
            sb12.append(')');
            String strRelease5 = StringBuilderCache.release(sb12);
            StringBuilder sb13 = StringBuilderCache.get();
            sb13.append("canvas width: ");
            sb13.append(iIntValue7);
            sb13.append(", canvas height: ");
            sb13.append(iIntValue8);
            c743850Szs2.LJIILLIIL("EditStickerServiceComponent", strRelease5, StringBuilderCache.release(sb13));
            StringBuilder sb14 = StringBuilderCache.get();
            sb14.append("setPackCoordinateSystemParams(");
            sb14.append(stickerContainerServiceImpl.LIZIZ);
            sb14.append(')');
            String strRelease6 = StringBuilderCache.release(sb14);
            StringBuilder sb15 = StringBuilderCache.get();
            sb15.append("offset x of screen: ");
            sb15.append(iLIZLLL2);
            sb15.append(", offset y of screen: ");
            sb15.append(i2);
            c743850Szs2.LJIILLIIL("EditStickerServiceComponent", strRelease6, StringBuilderCache.release(sb15));
            StringBuilder sb16 = StringBuilderCache.get();
            sb16.append("setPackCoordinateSystemParams(");
            sb16.append(stickerContainerServiceImpl.LIZIZ);
            sb16.append(')');
            c743850Szs2.LJIILLIIL("EditStickerServiceComponent", StringBuilderCache.release(sb16), "===========非笔记链路 END ==============");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void O0(StickerContainerServiceImpl stickerContainerServiceImpl) {
        int i;
        C736460Snx c736460SnxLJ;
        int i2;
        if (C0S4R.LIZ()) {
            EditStickerAdaptApi.StickerEnvironmentConfig stickerEnvironmentConfigF41 = ((EditStickerAdaptApi) this.a.LJII(null, EditStickerAdaptApi.class)).F41();
            if (jy().LIZLLL().LJLLL().LJIIJ()) {
                Pair<Integer, Integer> pairDd = jy().LJIIJJI().Dd();
                int iIntValue = pairDd.getFirst().intValue();
                int iIntValue2 = pairDd.getSecond().intValue();
                Pair pair = TuplesKt.to(Integer.valueOf(((C736440Snv) stickerContainerServiceImpl.LJJI.LIZIZ.getValue()).LIZJ.LIZ), Integer.valueOf(((C736440Snv) stickerContainerServiceImpl.LJJI.LIZIZ.getValue()).LIZJ.LIZIZ));
                int iIntValue3 = ((Number) pair.getFirst()).intValue();
                int iIntValue4 = ((Number) pair.getSecond()).intValue();
                Pair pair2 = TuplesKt.to(Integer.valueOf(((C736440Snv) stickerContainerServiceImpl.LJJI.LIZIZ.getValue()).LIZLLL.LIZ), Integer.valueOf(((C736440Snv) stickerContainerServiceImpl.LJJI.LIZIZ.getValue()).LIZLLL.LIZIZ));
                int iIntValue5 = ((Number) pair2.getFirst()).intValue();
                int iIntValue6 = ((Number) pair2.getSecond()).intValue();
                int iLIZLLL = (C1539780q3x.LIZLLL(C2274291DtI.LJ(this)) - iIntValue) / 2;
                C736460Snx c736460SnxLJ2 = B0().jy().LJIIJJI().LJ();
                if (c736460SnxLJ2 != null) {
                    i2 = c736460SnxLJ2.LJFF;
                } else {
                    i2 = 0;
                }
                float f = iLIZLLL;
                float f2 = i2;
                stickerContainerServiceImpl.LJJLIIIIJ(new C734720Sl9(iIntValue3, iIntValue4, iIntValue, iIntValue2, f, f2, f, f2, f, f2, iIntValue5, iIntValue6));
                C743850Szs c743850Szs = C743850Szs.LIZJ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("setProjectCoordinateSystemParams(");
                sb.append(stickerContainerServiceImpl.LIZIZ);
                sb.append(')');
                c743850Szs.LJIILLIIL("EditStickerServiceComponent", StringBuilderCache.release(sb), "===========笔记链路 START ==============");
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("setProjectCoordinateSystemParams(");
                sb2.append(stickerContainerServiceImpl.LIZIZ);
                sb2.append(')');
                String strRelease = StringBuilderCache.release(sb2);
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("canvas width: ");
                sb3.append(iIntValue);
                sb3.append(", canvas height: ");
                sb3.append(iIntValue2);
                c743850Szs.LJIILLIIL("EditStickerServiceComponent", strRelease, StringBuilderCache.release(sb3));
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("setProjectCoordinateSystemParams(");
                sb4.append(stickerContainerServiceImpl.LIZIZ);
                sb4.append(')');
                String strRelease2 = StringBuilderCache.release(sb4);
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("surface width: ");
                sb5.append(iIntValue3);
                sb5.append(", surface height: ");
                sb5.append(iIntValue4);
                c743850Szs.LJIILLIIL("EditStickerServiceComponent", strRelease2, StringBuilderCache.release(sb5));
                StringBuilder sb6 = StringBuilderCache.get();
                sb6.append("setProjectCoordinateSystemParams(");
                sb6.append(stickerContainerServiceImpl.LIZIZ);
                sb6.append(')');
                String strRelease3 = StringBuilderCache.release(sb6);
                StringBuilder sb7 = StringBuilderCache.get();
                sb7.append("touch layer width: ");
                sb7.append(iIntValue5);
                sb7.append(", touch layer height: ");
                sb7.append(iIntValue6);
                c743850Szs.LJIILLIIL("EditStickerServiceComponent", strRelease3, StringBuilderCache.release(sb7));
                StringBuilder sb8 = StringBuilderCache.get();
                sb8.append("setProjectCoordinateSystemParams(");
                sb8.append(stickerContainerServiceImpl.LIZIZ);
                sb8.append(')');
                String strRelease4 = StringBuilderCache.release(sb8);
                StringBuilder sb9 = StringBuilderCache.get();
                sb9.append("offset x of screen: ");
                sb9.append(iLIZLLL);
                sb9.append(", offset y of screen: ");
                sb9.append(i2);
                c743850Szs.LJIILLIIL("EditStickerServiceComponent", strRelease4, StringBuilderCache.release(sb9));
                StringBuilder sb10 = StringBuilderCache.get();
                sb10.append("setProjectCoordinateSystemParams(");
                sb10.append(stickerContainerServiceImpl.LIZIZ);
                sb10.append(')');
                c743850Szs.LJIILLIIL("EditStickerServiceComponent", StringBuilderCache.release(sb10), "===========笔记链路 END ==============");
                return;
            }
            Pair<Integer, Integer> pairDd2 = jy().LJIIJJI().Dd();
            int iIntValue7 = pairDd2.getFirst().intValue();
            int iIntValue8 = pairDd2.getSecond().intValue();
            int iLIZLLL2 = (C1539780q3x.LIZLLL(C2274291DtI.LJ(this)) - iIntValue7) / 2;
            if (stickerEnvironmentConfigF41.LIZ != EditStickerAdaptApi.StickerEnvironmentConfig.PageType.INFINI_PUBLISH_PREVIEW_PAGE && (c736460SnxLJ = B0().jy().LJIIJJI().LJ()) != null) {
                i = c736460SnxLJ.LJFF;
            } else {
                i = 0;
            }
            Pair pair3 = TuplesKt.to(Integer.valueOf(((C736440Snv) stickerContainerServiceImpl.LJJI.LIZIZ.getValue()).LIZLLL.LIZ), Integer.valueOf(((C736440Snv) stickerContainerServiceImpl.LJJI.LIZIZ.getValue()).LIZLLL.LIZIZ));
            int iIntValue9 = ((Number) pair3.getFirst()).intValue();
            int iIntValue10 = ((Number) pair3.getSecond()).intValue();
            float f3 = iIntValue7;
            float f4 = iIntValue8;
            float f5 = iLIZLLL2;
            float f6 = i;
            stickerContainerServiceImpl.LJJLIIIIJ(new C734720Sl9(f3, f4, f3, f4, f5, f6, f5, f6, f5, f6, iIntValue9, iIntValue10));
            C743850Szs c743850Szs2 = C743850Szs.LIZJ;
            StringBuilder sb11 = StringBuilderCache.get();
            sb11.append("setProjectCoordinateSystemParams(");
            sb11.append(stickerContainerServiceImpl.LIZIZ);
            sb11.append(')');
            c743850Szs2.LJIILLIIL("EditStickerServiceComponent", StringBuilderCache.release(sb11), "===========非笔记链路 START ==============");
            StringBuilder sb12 = StringBuilderCache.get();
            sb12.append("setProjectCoordinateSystemParams(");
            sb12.append(stickerContainerServiceImpl.LIZIZ);
            sb12.append(')');
            String strRelease5 = StringBuilderCache.release(sb12);
            StringBuilder sb13 = StringBuilderCache.get();
            sb13.append("canvas width: ");
            sb13.append(iIntValue7);
            sb13.append(", canvas height: ");
            sb13.append(iIntValue8);
            c743850Szs2.LJIILLIIL("EditStickerServiceComponent", strRelease5, StringBuilderCache.release(sb13));
            StringBuilder sb14 = StringBuilderCache.get();
            sb14.append("setProjectCoordinateSystemParams(");
            sb14.append(stickerContainerServiceImpl.LIZIZ);
            sb14.append(')');
            String strRelease6 = StringBuilderCache.release(sb14);
            StringBuilder sb15 = StringBuilderCache.get();
            sb15.append("offset x of screen: ");
            sb15.append(iLIZLLL2);
            sb15.append(", offset y of screen: ");
            sb15.append(i);
            c743850Szs2.LJIILLIIL("EditStickerServiceComponent", strRelease6, StringBuilderCache.release(sb15));
            StringBuilder sb16 = StringBuilderCache.get();
            sb16.append("setProjectCoordinateSystemParams(");
            sb16.append(stickerContainerServiceImpl.LIZIZ);
            sb16.append(')');
            c743850Szs2.LJIILLIIL("EditStickerServiceComponent", StringBuilderCache.release(sb16), "===========非笔记链路 END ==============");
        }
    }

    @Override // X.InterfaceC732660Shp
    public final void e50(StickerContainer stickerContainer, InterfaceC733950Sju stickerContainerService) {
        Intrinsics.checkNotNullParameter(stickerContainer, "stickerContainer");
        Intrinsics.checkNotNullParameter(stickerContainerService, "stickerContainerService");
        if (stickerContainerService instanceof StickerContainerServiceImpl) {
            Q0(stickerContainer, (StickerContainerServiceImpl) stickerContainerService, false);
        }
    }

    public final void F0(StickerContainerServiceImpl stickerContainerServiceImpl, Function1<? super String, Integer> function1) {
        boolean z;
        InterfaceC734850SlM defaultBoundingBoxScene;
        EditStickerAdaptApi.StickerEnvironmentConfig stickerEnvironmentConfigF41;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.b, R.id.u3z);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        StickerContainer stickerContainer = (StickerContainer) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        C736370Sno c736370SnoA0 = A0();
        List<InterfaceC734820SlJ> listVo0 = ((EditStickerGestureInterceptorApi) this.l.getValue()).Vo0();
        if (jy().LIZLLL().LJZ().LJFF() || ((stickerEnvironmentConfigF41 = ((EditStickerAdaptApi) this.a.LJII(null, EditStickerAdaptApi.class)).F41()) != null && stickerEnvironmentConfigF41.LIZ())) {
            z = true;
        } else {
            z = false;
        }
        boolean z2 = !((EditStickerAdaptApi) this.a.LJII(null, EditStickerAdaptApi.class)).F41().LIZ();
        if (((EditStickerAdaptApi) this.a.LJII(null, EditStickerAdaptApi.class)).F41().LIZ()) {
            defaultBoundingBoxScene = C733260Sin.LIZ;
        } else {
            defaultBoundingBoxScene = C731450Sfs.LIZ;
        }
        ALambdaS542S0200000_17 aLambdaS542S0200000_17 = new ALambdaS542S0200000_17(this, stickerContainerServiceImpl, 131);
        Function1<View, Pair<Integer, Integer>> function12 = c736370SnoA0.LIZIZ;
        Function1<BaseSticker, Unit> function13 = c736370SnoA0.LIZJ;
        FrameLayout frameLayout = c736370SnoA0.LIZLLL;
        boolean z3 = c736370SnoA0.LJ;
        Function2<BaseSticker, Integer, RectF> function2 = c736370SnoA0.LJIIIIZZ;
        Function0<RectF> function0 = c736370SnoA0.LJIIIZ;
        Float f = c736370SnoA0.LJIIJ;
        Float f2 = c736370SnoA0.LJIIJJI;
        Float f3 = c736370SnoA0.LJIIL;
        Float f4 = c736370SnoA0.LJIILIIL;
        boolean z4 = c736370SnoA0.LJIILJJIL;
        C2363431HWw c2363431HWw = c736370SnoA0.LJIILL;
        Function0<Float> stickerContainerScale = c736370SnoA0.LJIILLIIL;
        Intrinsics.checkNotNullParameter(stickerContainerScale, "stickerContainerScale");
        Intrinsics.checkNotNullParameter(defaultBoundingBoxScene, "defaultBoundingBoxScene");
        C736370Sno c736370Sno = new C736370Sno(listVo0, function12, function13, frameLayout, z3, z, aLambdaS542S0200000_17, function1, function2, function0, f, f2, f3, f4, z4, c2363431HWw, stickerContainerScale, z2, defaultBoundingBoxScene);
        if (((EditStickerAdaptApi) this.a.LJII(null, EditStickerAdaptApi.class)).F41().LIZ != EditStickerAdaptApi.StickerEnvironmentConfig.PageType.INFINI_EDIT_PAGE) {
            stickerContainer = null;
        }
        stickerContainerServiceImpl.LJJIJIIJIL(c736370Sno, stickerContainer);
        Iterator<T> it = ((EditStickerGestureInterceptorApi) this.l.getValue()).Vo0().iterator();
        while (it.hasNext()) {
            ((InterfaceC734820SlJ) it.next()).setCoordinateTransformer(stickerContainerServiceImpl.LJFF);
        }
        function1.invoke(stickerContainerServiceImpl.LIZIZ).intValue();
        boolean z5 = ((C732860Si9) this.q.getValue()).LJIIL;
        C734790SlG c734790SlG = stickerContainerServiceImpl.LJIIL;
        if (c734790SlG != null) {
            c734790SlG.u = z5;
        }
        if (((EditStickerAdaptApi) this.a.LJII(null, EditStickerAdaptApi.class)).F41().LIZ == EditStickerAdaptApi.StickerEnvironmentConfig.PageType.INFINI_EDIT_PAGE) {
            stickerContainerServiceImpl.LJJL(C736480Snz.LIZ);
        } else {
            stickerContainerServiceImpl.LJJL(new InterfaceC736650SoG() { // from class: X.0So0
                @Override // X.InterfaceC736650SoG
                public final String LIZIZ(C736470Sny context) {
                    Intrinsics.checkNotNullParameter(context, "context");
                    return "NormalWYSIWYGStickerSizeStrategy";
                }

                @Override // X.InterfaceC736650SoG
                public final C736500So1 LIZ(C736470Sny context) {
                    Intrinsics.checkNotNullParameter(context, "context");
                    C736460Snx c736460Snx = context.LIZLLL;
                    return new C736500So1(c736460Snx.LIZJ, c736460Snx.LIZLLL, 0, 0, 0, 0);
                }

                @Override // X.InterfaceC736650SoG
                public final C736500So1 LIZJ(C736470Sny context) {
                    Intrinsics.checkNotNullParameter(context, "context");
                    C736460Snx c736460Snx = context.LIZLLL;
                    int i = c736460Snx.LIZJ;
                    int i2 = c736460Snx.LIZLLL;
                    if (context.LIZIZ == StickerContainerType.PROJECT) {
                        C736460Snx c736460Snx2 = context.LIZJ;
                        return new C736500So1(i, i2, c736460Snx2.LJ, 0, c736460Snx2.LJI, 0);
                    }
                    return new C736500So1(i, i2, 0, 0, 0, 0);
                }
            });
        }
    }

    public final void I0(StickerContainerServiceImpl stickerContainerServiceImpl, StickerContainer stickerContainer) {
        Long l;
        Pair<Integer, Integer> pairDd = jy().LJIIJJI().Dd();
        int iIntValue = pairDd.getFirst().intValue();
        int iIntValue2 = pairDd.getSecond().intValue();
        int iLIZLLL = (C1539780q3x.LIZLLL(C2274291DtI.LJ(this)) - iIntValue) / 2;
        float f = iIntValue;
        float f2 = iIntValue2;
        float f3 = iLIZLLL;
        float f4 = 0;
        stickerContainerServiceImpl.LJJLIIIIJ(new C734720Sl9(f, f2, f, f2, f3, f4, f3, f4, 0.0f, 0.0f, f, f2));
        C736420Snt c736420SntPd = jy().LJIIJJI().Pd();
        if (c736420SntPd != null && (l = c736420SntPd.LJIIL) != null && l.longValue() == 0) {
            C1395270mIs.LIZJ(0L, new ALambdaS291S0300000_17(this, c736420SntPd, stickerContainer, 32));
        }
        jy().LJFF().LIZIZ(iIntValue, iIntValue2, stickerContainer);
        ((EditStickerGestureInterceptorApi) this.l.getValue()).nv0(iIntValue, iIntValue2);
        C743850Szs c743850Szs = C743850Szs.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setNleCoordinateSystemParams(");
        sb.append(stickerContainerServiceImpl.LIZIZ);
        sb.append(')');
        c743850Szs.LJIILLIIL("EditStickerServiceComponent", StringBuilderCache.release(sb), "===========setNleCoordinateSystemParams START ==============");
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("setNleCoordinateSystemParams(");
        sb2.append(stickerContainerServiceImpl.LIZIZ);
        sb2.append(')');
        String strRelease = StringBuilderCache.release(sb2);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("canvas width: ");
        sb3.append(iIntValue);
        sb3.append(", canvas height: ");
        sb3.append(iIntValue2);
        c743850Szs.LJIILLIIL("EditStickerServiceComponent", strRelease, StringBuilderCache.release(sb3));
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("setNleCoordinateSystemParams(");
        sb4.append(stickerContainerServiceImpl.LIZIZ);
        sb4.append(')');
        String strRelease2 = StringBuilderCache.release(sb4);
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("offset x of screen: ");
        sb5.append(iLIZLLL);
        sb5.append(", offset y of screen: ");
        sb5.append(0);
        c743850Szs.LJIILLIIL("EditStickerServiceComponent", strRelease2, StringBuilderCache.release(sb5));
        StringBuilder sb6 = StringBuilderCache.get();
        sb6.append("setNleCoordinateSystemParams(");
        sb6.append(stickerContainerServiceImpl.LIZIZ);
        sb6.append(')');
        c743850Szs.LJIILLIIL("EditStickerServiceComponent", StringBuilderCache.release(sb6), "===========setNleCoordinateSystemParams END ==============");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public EditStickerServiceComponent(ObjectContainer diContainer, ViewGroup parentScene, Function1<? super C732650Sho, Unit> initConfig) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(initConfig, "initConfig");
        this.a = diContainer;
        this.b = parentScene;
        this.c = initConfig;
        this.d = GamoraAlsExtKt.LIZ(this, C0SZ4.class);
        this.e = GamoraAlsExtKt.LIZ(this, InterfaceC737810Sq8.class);
        this.f = GamoraAlsExtKt.LIZ(this, InterfaceC734140SkD.class);
        this.g = GamoraAlsExtKt.LIZ(this, InterfaceC739320SsZ.class);
        this.h = GamoraAlsExtKt.LIZIZ(this, InterfaceC739180SsL.class);
        this.i = GamoraAlsExtKt.LIZ(this, EditStickerAdaptApi.class);
        this.j = GamoraAlsExtKt.LIZIZ(this, InterfaceC734300SkT.class);
        this.k = GamoraAlsExtKt.LIZ(this, InterfaceC732920SiF.class);
        this.l = GamoraAlsExtKt.LIZ(this, EditStickerGestureInterceptorApi.class);
        this.f13947m = GamoraAlsExtKt.LIZIZ(this, TagPanelApi.class);
        this.n = GamoraAlsExtKt.LIZIZ(this, InterfaceC736910Sog.class);
        C680170QfM.LIZIZ(diContainer, C0TSM.class);
        this.o = C680170QfM.LIZ(diContainer, InterfaceC730710Seg.class);
        this.p = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 1270));
        this.q = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 1269));
        this.r = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 1273));
        this.s = (int) UIUtils.dip2Px(CukaieManifest.LIZ(), 2.0f);
        this.f13948t = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 1283));
        this.u = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 1282));
        this.v = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 1272));
        this.w = new LinkedHashMap();
        this.y = new C736330Snk(null);
        this.z = "EditStickerServiceComponent";
        this.A = new MutableLiveData<>();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void Q0(StickerContainer stickerContainer, StickerContainerServiceImpl stickerContainerServiceImpl, boolean z) {
        PreviewRenderInfo previewRenderInfoInvoke;
        C736460Snx c736460SnxInvoke;
        C736460Snx c736460SnxInvoke2;
        int i;
        C736420Snt c736420SntPd;
        Long l;
        C736440Snv c736440Snv = (C736440Snv) stickerContainerServiceImpl.LJJI.LIZIZ.getValue();
        if (Intrinsics.areEqual(c736440Snv.LIZ, "empty")) {
            return;
        }
        C736500So1 c736500So1 = c736440Snv.LIZJ;
        C736500So1 c736500So12 = c736440Snv.LIZLLL;
        Object parent = stickerContainer.getParent();
        Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.ViewGroup");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((View) parent, R.id.lva);
        ViewGroup.LayoutParams layoutParams = stickerContainer.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        marginLayoutParams.topMargin = c736500So1.LIZLLL;
        marginLayoutParams.bottomMargin = c736500So1.LJFF;
        marginLayoutParams.width = c736500So1.LIZ;
        marginLayoutParams.height = c736500So1.LIZIZ;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(stickerContainer, marginLayoutParams);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            ViewGroup.LayoutParams layoutParams2 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            marginLayoutParams.topMargin = c736500So12.LIZLLL;
            marginLayoutParams.bottomMargin = c736500So12.LJFF;
            marginLayoutParams.width = c736500So12.LIZ;
            marginLayoutParams.height = c736500So12.LIZIZ;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, layoutParams2);
        }
        C743850Szs c743850Szs = C743850Szs.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[EditStickerServiceComponent:updateStickerContainer](sticker container) uuid: ");
        sb.append(stickerContainerServiceImpl.LIZIZ);
        c743850Szs.LJIIJ(StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("[EditStickerServiceComponent:updateStickerContainer](display view size) width:");
        sb2.append(c736500So1.LIZ);
        sb2.append(" height:");
        sb2.append(c736500So1.LIZIZ);
        c743850Szs.LJIIJ(StringBuilderCache.release(sb2));
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("[EditStickerServiceComponent:updateStickerContainer](touch view size) width:");
        sb3.append(c736500So12.LIZ);
        sb3.append(" height:");
        sb3.append(c736500So12.LIZIZ);
        c743850Szs.LJIIJ(StringBuilderCache.release(sb3));
        if (C0S4R.LIZ()) {
            stickerContainerServiceImpl.LIZ = stickerContainer;
            C734710Sl8 c734710Sl8 = stickerContainerServiceImpl.LJFF;
            c734710Sl8.getClass();
            c734710Sl8.LIZ = stickerContainer;
            if (stickerContainerServiceImpl.LJIILLIIL) {
                O0(stickerContainerServiceImpl);
                return;
            } else {
                N0(stickerContainerServiceImpl);
                return;
            }
        }
        if (z && (c736420SntPd = jy().LJIIJJI().Pd()) != null && (l = c736420SntPd.LJIIL) != null && l.longValue() == 0) {
            C1395270mIs.LIZJ(0L, new ALambdaS136S0400000_17(this, c736420SntPd, stickerContainer, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, 6));
        }
        jy().LJFF().LIZIZ(c736500So1.LIZ, c736500So1.LIZIZ, stickerContainer);
        ((EditStickerGestureInterceptorApi) this.l.getValue()).nv0(c736500So1.LIZ, c736500So1.LIZIZ);
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("[EditStickerServiceComponent:initStickerContainer] ve init width:");
        sb4.append(c736500So1.LIZ);
        sb4.append(" height:");
        sb4.append(c736500So1.LIZIZ);
        c743850Szs.LJIIJ(StringBuilderCache.release(sb4));
        C736460Snx c736460Snx = null;
        if (!C0S4R.LIZ()) {
            if (!this.y.LIZ) {
                C736350Snm.LIZ.getClass();
                C736350Snm.LIZIZ(null);
                this.y.LIZ = true;
            }
            C736350Snm c736350Snm = C736350Snm.LIZ;
            C732670Shq c732670Shq = z0().LIZIZ;
            if (c732670Shq == null) {
                c732670Shq = new C732670Shq(A0().LIZIZ, A0().LJIIIZ);
            }
            c736350Snm.getClass();
            C736350Snm.LJIILL(stickerContainer, c732670Shq);
        }
        Function0<PreviewRenderInfo> function0 = stickerContainerServiceImpl.LJIJ;
        if (function0 != null) {
            previewRenderInfoInvoke = function0.invoke();
        } else {
            previewRenderInfoInvoke = null;
        }
        Function0<C736460Snx> function02 = stickerContainerServiceImpl.LJIJJLI;
        if (function02 != null) {
            c736460SnxInvoke = function02.invoke();
        } else {
            c736460SnxInvoke = null;
        }
        Function0<C736460Snx> function03 = stickerContainerServiceImpl.LJIJJ;
        if (function03 != null && (c736460SnxInvoke2 = function03.invoke()) != null) {
            int i2 = c736460SnxInvoke2.LJFF;
            if (c736460SnxInvoke != null) {
                i = c736460SnxInvoke.LJFF;
            } else {
                i = 0;
            }
            String from = c736460SnxInvoke2.LIZ;
            String style = c736460SnxInvoke2.LIZIZ;
            int i3 = c736460SnxInvoke2.LIZJ;
            int i4 = c736460SnxInvoke2.LIZLLL;
            int i5 = c736460SnxInvoke2.LJ;
            int i6 = c736460SnxInvoke2.LJI;
            int i7 = c736460SnxInvoke2.LJII;
            Intrinsics.checkNotNullParameter(from, "from");
            Intrinsics.checkNotNullParameter(style, "style");
            c736460Snx = new C736460Snx(i3, i4, i5, i2 + i, i6, from, style, i7);
        }
        C736440Snv c736440Snv2 = (C736440Snv) stickerContainerServiceImpl.LJJI.LIZIZ.getValue();
        if (previewRenderInfoInvoke != null && c736460Snx != null) {
            int iIntValue = (c736460Snx.LIZLLL - ((Number) TuplesKt.to(Integer.valueOf(previewRenderInfoInvoke.getCanvasWidthOnSurface()), Integer.valueOf(previewRenderInfoInvoke.getCanvasHeightOnSurface())).getSecond()).intValue()) / 2;
            C736350Snm c736350Snm2 = C736350Snm.LIZ;
            C732670Shq c732670Shq2 = new C732670Shq(new ALambdaS901S0100000_17(stickerContainerServiceImpl, 948), new ALambdaS542S0200000_17(stickerContainerServiceImpl, previewRenderInfoInvoke, 132));
            int i8 = c736460Snx.LJ;
            int i9 = c736460Snx.LJFF;
            C736500So1 c736500So13 = c736440Snv2.LIZJ;
            int i10 = c736500So13.LIZ;
            int i11 = c736500So13.LIZIZ;
            int canvasWidthOnSurface = previewRenderInfoInvoke.getCanvasWidthOnSurface();
            int canvasHeightOnSurface = previewRenderInfoInvoke.getCanvasHeightOnSurface();
            c736350Snm2.getClass();
            ConcurrentHashMap<WeakReference<ViewGroup>, C736430Snu> concurrentHashMap = C736350Snm.LJ;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry<WeakReference<ViewGroup>, C736430Snu> entry : concurrentHashMap.entrySet()) {
                if (Intrinsics.areEqual(entry.getKey().get(), stickerContainer)) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
            for (Map.Entry entry2 : linkedHashMap.entrySet()) {
                ConcurrentHashMap<WeakReference<ViewGroup>, C736430Snu> concurrentHashMap2 = C736350Snm.LJ;
                Object key = entry2.getKey();
                entry2.getValue().getClass();
                int i12 = canvasHeightOnSurface;
                concurrentHashMap2.put(key, new C736430Snu(i10, i11, i8, i9, canvasWidthOnSurface, i12, iIntValue));
                C736350Snm.LIZLLL.put(entry2.getKey(), c732670Shq2);
                canvasHeightOnSurface = i12;
            }
            C736350Snm.LIZ(stickerContainer, "updateStickerContainer");
        }
        C743850Szs.LIZJ.LJIILLIIL("EditStickerServiceComponent", "updateStickerContainer(" + stickerContainerServiceImpl.LIZIZ + ')', "width: " + stickerContainer.getWidth() + ", height: " + stickerContainer.getHeight());
    }
}
