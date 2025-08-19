package com.ss.android.ugc.aweme.tools.infini.sticker.delegate;

import X.AbstractC1373430lje;
import X.C0S1H;
import X.C0U8O;
import X.C0U93;
import X.C0UC9;
import X.C0UD0;
import X.C1177304cK;
import X.C1373290ljQ;
import X.C1373420ljd;
import X.C1831270xe6;
import X.C2268221DjV;
import X.C2276551Dww;
import X.C2276571Dwy;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C694510R5y;
import X.C718260Rzh;
import X.C731310Sfe;
import X.C735380SmD;
import X.C736190SnW;
import X.C736420Snt;
import X.C736460Snx;
import X.C736520So3;
import X.C736560So7;
import X.C736570So8;
import X.C743850Szs;
import X.C760580Tll;
import X.C767190TwQ;
import X.C768780Tyz;
import X.C901003Xh;
import X.InterfaceC419010GOi;
import X.InterfaceC680210QfQ;
import X.InterfaceC731710SgI;
import X.InterfaceC736130SnQ;
import X.InterfaceC736660SoH;
import X.InterfaceC740850Sv2;
import X.InterfaceC741680SwN;
import X.InterfaceC767530Twy;
import X.InterfaceC772540UCb;
import Y.AObjectS155S0100000_17;
import Y.AObjectS287S0100000_17;
import android.app.Application;
import android.graphics.Rect;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackDataReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackLivePhotoData;
import com.ss.android.ugc.aweme.sticker.delegate.IPreviewApiDelegate;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.model.PreviewRenderInfo;
import com.ss.android.ugc.aweme.tools.infini.core.InfiniScenario;
import com.ss.android.ugc.aweme.tools.infini.core.container.UIAreaManagerReason;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniPreviewWindowSizeManager;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.aweme.tools.infini.gestures.InfiniGesturesApi;
import com.ss.android.ugc.aweme.tools.infini.renderinfo.InfiniRenderInfoComponent;
import com.ss.android.ugc.gamora.editor.effectsticker.ab.GenericEffectPanelSupportTemplateEdit;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ReplaceWith;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.ALambdaS840S0100000_9;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes10.dex */
public final class InfiniPreviewApiDelegate implements IPreviewApiDelegate, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] l;
    public final ObjectContainer a;
    public final C680160QfL b;
    public final C680160QfL c;
    public final C680150QfK d;
    public final C680160QfL e;
    public final C680160QfL f;
    public final C680160QfL g;
    public final C680160QfL h;
    public final C680150QfK i;
    public final C680150QfK j;
    public final Lazy k;

    @Override // com.ss.android.ugc.aweme.sticker.delegate.IPreviewApiDelegate
    @Deprecated(message = "请不要使用这个接口，在infini环境下一定返回空，只是为了兼容cx导致增加了这个接口", replaceWith = @ReplaceWith(expression = "IStickerASVEEditorDelegate", imports = {}))
    public final C0S1H getEditor() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.sticker.delegate.IPreviewApiDelegate
    public final void t3(boolean z) {
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // com.ss.android.ugc.aweme.sticker.delegate.IPreviewApiDelegate
    public final int Ud() {
        return (int) C901003Xh.LIZ(216.0f);
    }

    @Override // com.ss.android.ugc.aweme.sticker.delegate.IPreviewApiDelegate
    public final InterfaceC736130SnQ Bd() {
        return (InterfaceC736130SnQ) this.k.getValue();
    }

    public final InfiniGesturesApi LIZIZ() {
        return (InfiniGesturesApi) this.e.getValue(this, l[3]);
    }

    public final InfiniWindowsPreviewApi LIZJ() {
        return (InfiniWindowsPreviewApi) this.d.getValue(this, l[2]);
    }

    @Override // com.ss.android.ugc.aweme.sticker.delegate.IPreviewApiDelegate
    public final boolean Wd() {
        return C760580Tll.LJIIJ(LIZJ().r5());
    }

    @Override // com.ss.android.ugc.aweme.sticker.delegate.IPreviewApiDelegate
    public final int getDuration() {
        return (int) (LIZJ().Op0() / 1000);
    }

    @Override // com.ss.android.ugc.aweme.sticker.delegate.IPreviewApiDelegate
    public final int getPlayProgress() {
        return (int) (LIZJ().fc1() / 1000);
    }

    @Override // com.ss.android.ugc.aweme.sticker.delegate.IPreviewApiDelegate
    public final boolean isPlaying() {
        return LIZJ().isPlaying();
    }

    @Override // com.ss.android.ugc.aweme.sticker.delegate.IPreviewApiDelegate
    public final int Fd() {
        return LIZJ().Ae().LJJIJLIJ().size();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.sticker.delegate.IPreviewApiDelegate
    public final C736460Snx LIZ() {
        InfiniPreviewWindowSizeManager infiniPreviewWindowSizeManager;
        C736570So8 c736570So8;
        C736560So7 fullScreenHelper = LIZJ().FW0().getFullScreenHelper();
        if (fullScreenHelper != null && (infiniPreviewWindowSizeManager = fullScreenHelper.LIZJ) != null && (c736570So8 = infiniPreviewWindowSizeManager.LIZLLL) != null) {
            return (C736460Snx) c736570So8.getValue();
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.sticker.delegate.IPreviewApiDelegate
    public final C736460Snx LJ() {
        InfiniPreviewWindowSizeManager infiniPreviewWindowSizeManager;
        C736570So8 c736570So8;
        C736560So7 fullScreenHelper = LIZJ().FW0().getFullScreenHelper();
        if (fullScreenHelper != null && (infiniPreviewWindowSizeManager = fullScreenHelper.LIZJ) != null && (c736570So8 = infiniPreviewWindowSizeManager.LIZJ) != null) {
            return (C736460Snx) c736570So8.getValue();
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.sticker.delegate.IPreviewApiDelegate
    public final boolean Nd() {
        if (this.j.getValue(this, l[8]) == InfiniScenario.PUBLISH_PREVIEW) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.sticker.delegate.IPreviewApiDelegate
    public final Pair<Integer, Integer> Dd() {
        PreviewRenderInfo previewInfo = LIZJ().r5().getEditor().LJIIJ().LJJIII().getPreviewInfo();
        return new Pair<>(Integer.valueOf(previewInfo.getCanvasWidthOnSurface()), Integer.valueOf(previewInfo.getCanvasHeightOnSurface()));
    }

    @Override // com.ss.android.ugc.aweme.sticker.delegate.IPreviewApiDelegate
    public final C736190SnW Ed() {
        Rect rectK20 = LIZJ().k20();
        int iWidth = rectK20.width();
        int iHeight = rectK20.height();
        int i = rectK20.left;
        return new C736190SnW(iWidth, iHeight, i, new int[]{i, rectK20.top});
    }

    @Override // com.ss.android.ugc.aweme.sticker.delegate.IPreviewApiDelegate
    public final Triple<Integer, Integer, int[]> getPreviewInfo() {
        Rect rectK20 = LIZJ().k20();
        return new Triple<>(Integer.valueOf(rectK20.width()), Integer.valueOf(rectK20.height()), new int[]{rectK20.left, rectK20.top});
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.sticker.delegate.IPreviewApiDelegate
    public final C736420Snt Pd() {
        C731310Sfe c731310Sfe;
        Pair pair = (Pair) LIZJ().Q10().LIZLLL();
        if (pair == null || (c731310Sfe = (C731310Sfe) pair.getSecond()) == null) {
            return null;
        }
        return new C736420Snt(null, Boolean.valueOf(c731310Sfe.LIZ), Boolean.valueOf(c731310Sfe.LIZIZ), Float.valueOf(c731310Sfe.LIZJ), Float.valueOf(c731310Sfe.LIZLLL), Float.valueOf(c731310Sfe.LJ), Float.valueOf(c731310Sfe.LJFF), Float.valueOf(c731310Sfe.LJI), Float.valueOf(c731310Sfe.LJII), Float.valueOf(c731310Sfe.LJIIIIZZ), Float.valueOf(c731310Sfe.LJIIIZ), Integer.valueOf(c731310Sfe.LJIIJ), Long.valueOf(c731310Sfe.LJIIJJI), 1);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(InfiniPreviewApiDelegate.class, "uiAreaManager", "getUiAreaManager()Lcom/ss/android/ugc/aweme/tools/infini/core/container/UIAreaManagerApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(InfiniPreviewApiDelegate.class, "renderInfoComponent", "getRenderInfoComponent()Lcom/ss/android/ugc/aweme/tools/infini/renderinfo/InfiniRenderInfoComponent;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(InfiniPreviewApiDelegate.class, "previewApi", "getPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(InfiniPreviewApiDelegate.class, "gestureApi", "getGestureApi()Lcom/ss/android/ugc/aweme/tools/infini/gestures/InfiniGesturesApi;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(InfiniPreviewApiDelegate.class, "imageTemplateApi", "getImageTemplateApi()Lcom/ss/android/ugc/aweme/tools/infini/imagetemplate/InfiniImageTemplateApi;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(InfiniPreviewApiDelegate.class, "genericTemplateEditApi", "getGenericTemplateEditApi()Lcom/ss/android/ugc/aweme/tools/infini/generictemplate/edit/GenericTemplateEditApi;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(InfiniPreviewApiDelegate.class, "oneClickFilmPanelApi", "getOneClickFilmPanelApi()Lcom/ss/android/ugc/aweme/tools/infini/generictemplate/bigpanel/oneclickfilm/OneClickFilmPanelApi;", 0);
        Reflection.property1(propertyReference1Impl7);
        PropertyReference1Impl propertyReference1Impl8 = new PropertyReference1Impl(InfiniPreviewApiDelegate.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl8);
        PropertyReference1Impl propertyReference1Impl9 = new PropertyReference1Impl(InfiniPreviewApiDelegate.class, "scenario", "getScenario()Lcom/ss/android/ugc/aweme/tools/infini/core/InfiniScenario;", 0);
        Reflection.property1(propertyReference1Impl9);
        l = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7, propertyReference1Impl8, propertyReference1Impl9};
    }

    @Override // com.ss.android.ugc.aweme.sticker.delegate.IPreviewApiDelegate
    public final Pair<Integer, Integer> Xd() {
        List<InterfaceC741680SwN> listLJJIJLIJ = LIZJ().Ae().LJJIJLIJ();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLJJIJLIJ, 10));
        Iterator<T> it = listLJJIJLIJ.iterator();
        while (it.hasNext()) {
            arrayList.add(((InterfaceC741680SwN) it.next()).getEditor().LJIIJ().LJJIII().getPreviewInfo());
        }
        Iterator it2 = arrayList.iterator();
        int i = 0;
        float f = 0.0f;
        int i2 = 0;
        while (it2.hasNext()) {
            Object next = it2.next();
            int i3 = i2 + 1;
            if (i2 < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            PreviewRenderInfo previewRenderInfo = (PreviewRenderInfo) next;
            float canvasHeightOnSurface = (previewRenderInfo.getCanvasHeightOnSurface() * 1.0f) / previewRenderInfo.getCanvasWidthOnSurface();
            if (canvasHeightOnSurface > f) {
                i = i2;
                f = canvasHeightOnSurface;
            }
            i2 = i3;
        }
        return new Pair<>(Integer.valueOf(((PreviewRenderInfo) arrayList.get(i)).getCanvasWidthOnSurface()), Integer.valueOf(((PreviewRenderInfo) arrayList.get(i)).getCanvasHeightOnSurface()));
    }

    @Override // com.ss.android.ugc.aweme.sticker.delegate.IPreviewApiDelegate
    public final void Vd(boolean z) {
        LIZJ().rV("previewDelegate", z);
    }

    @Override // com.ss.android.ugc.aweme.sticker.delegate.IPreviewApiDelegate
    public final boolean Ad(String str) {
        C718260Rzh c718260Rzh = InfiniASVEEditorDelegate.f;
        InfiniWindowsPreviewApi infiniWindowsPreviewApiLIZJ = LIZJ();
        c718260Rzh.getClass();
        return InfiniPackDataReviewerExtKt.LJJLIIIIJ(C718260Rzh.LIZ(infiniWindowsPreviewApiLIZJ, str).getData());
    }

    @Override // com.ss.android.ugc.aweme.sticker.delegate.IPreviewApiDelegate
    public final boolean Cd(String str) {
        C718260Rzh c718260Rzh = InfiniASVEEditorDelegate.f;
        InfiniWindowsPreviewApi infiniWindowsPreviewApiLIZJ = LIZJ();
        c718260Rzh.getClass();
        return InfiniPackDataReviewerExtKt.LJJIJ(C718260Rzh.LIZ(infiniWindowsPreviewApiLIZJ, str).getData());
    }

    @Override // com.ss.android.ugc.aweme.sticker.delegate.IPreviewApiDelegate
    public final void Hd(String uuid) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        InfiniRenderInfoComponent infiniRenderInfoComponent = (InfiniRenderInfoComponent) this.c.getValue(this, l[1]);
        if (infiniRenderInfoComponent != null) {
            infiniRenderInfoComponent.x0(uuid);
        }
    }

    @Override // com.ss.android.ugc.aweme.sticker.delegate.IPreviewApiDelegate
    public final boolean Qd(String str) {
        C718260Rzh c718260Rzh = InfiniASVEEditorDelegate.f;
        InfiniWindowsPreviewApi infiniWindowsPreviewApiLIZJ = LIZJ();
        c718260Rzh.getClass();
        return InfiniPackDataReviewerExtKt.LJJIJ(C718260Rzh.LIZ(infiniWindowsPreviewApiLIZJ, str).getData());
    }

    @Override // com.ss.android.ugc.aweme.sticker.delegate.IPreviewApiDelegate
    public final LiveData Td(String str) {
        InfiniWindowsPreviewApi infiniWindowsPreviewApiLIZJ = LIZJ();
        C718260Rzh c718260Rzh = InfiniASVEEditorDelegate.f;
        InfiniWindowsPreviewApi infiniWindowsPreviewApiLIZJ2 = LIZJ();
        c718260Rzh.getClass();
        return infiniWindowsPreviewApiLIZJ.FR(C718260Rzh.LIZ(infiniWindowsPreviewApiLIZJ2, str));
    }

    @Override // com.ss.android.ugc.aweme.sticker.delegate.IPreviewApiDelegate
    public final boolean yd(String str) {
        C718260Rzh c718260Rzh = InfiniASVEEditorDelegate.f;
        InfiniWindowsPreviewApi infiniWindowsPreviewApiLIZJ = LIZJ();
        c718260Rzh.getClass();
        return InfiniPackDataReviewerExtKt.LJJJLZIJ(C718260Rzh.LIZ(infiniWindowsPreviewApiLIZJ, str).getData());
    }

    @Override // com.ss.android.ugc.aweme.sticker.delegate.IPreviewApiDelegate
    public final C736460Snx Jd(IPreviewApiDelegate.WindowSizeStrategy strategy) {
        InterfaceC736660SoH interfaceC736660SoH;
        Intrinsics.checkNotNullParameter(strategy, "strategy");
        Application applicationLIZIZ = C2268221DjV.LIZIZ();
        Intrinsics.checkNotNullExpressionValue(applicationLIZIZ, "getApplication(...)");
        int i = C735380SmD.LIZ[strategy.ordinal()];
        if (i != 1) {
            if (i == 2) {
                interfaceC736660SoH = C2276551Dww.LIZ;
            } else {
                throw new NoWhenBranchMatchedException();
            }
        } else {
            interfaceC736660SoH = C2276571Dwy.LIZ;
        }
        return C736520So3.LIZ("calculateSurfaceViewSize", applicationLIZIZ, interfaceC736660SoH).LIZLLL;
    }

    @Override // com.ss.android.ugc.aweme.sticker.delegate.IPreviewApiDelegate
    public final void Kd(IPreviewApiDelegate.GestureStatus status) {
        Intrinsics.checkNotNullParameter(status, "status");
        int i = C735380SmD.LIZIZ[status.ordinal()];
        if (i != 1) {
            if (i == 2) {
                InfiniGesturesApi infiniGesturesApiLIZIZ = LIZIZ();
                if (infiniGesturesApiLIZIZ != null) {
                    infiniGesturesApiLIZIZ.Kv(InfiniGesturesApi.GesturesMode.STICKER_ONLY);
                    return;
                }
                return;
            }
            throw new NoWhenBranchMatchedException();
        }
        InfiniGesturesApi infiniGesturesApiLIZIZ2 = LIZIZ();
        if (infiniGesturesApiLIZIZ2 == null) {
            return;
        }
        infiniGesturesApiLIZIZ2.Kv(InfiniGesturesApi.GesturesMode.NORMAL);
    }

    @Override // com.ss.android.ugc.aweme.sticker.delegate.IPreviewApiDelegate
    public final Integer Md(String str) {
        C718260Rzh c718260Rzh = InfiniASVEEditorDelegate.f;
        InfiniWindowsPreviewApi infiniWindowsPreviewApiLIZJ = LIZJ();
        c718260Rzh.getClass();
        InfiniPackLivePhotoData livePhotoData = C718260Rzh.LIZ(infiniWindowsPreviewApiLIZJ, str).getData().getLivePhotoData();
        if (livePhotoData != null) {
            return Integer.valueOf(livePhotoData.getMode());
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.sticker.delegate.IPreviewApiDelegate
    public final Long Od(String str) {
        C718260Rzh c718260Rzh = InfiniASVEEditorDelegate.f;
        InfiniWindowsPreviewApi infiniWindowsPreviewApiLIZJ = LIZJ();
        c718260Rzh.getClass();
        InfiniPackLivePhotoData livePhotoData = C718260Rzh.LIZ(infiniWindowsPreviewApiLIZJ, str).getData().getLivePhotoData();
        if (livePhotoData != null) {
            return Long.valueOf(livePhotoData.getVideoDuration());
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.sticker.delegate.IPreviewApiDelegate
    public final PreviewRenderInfo Rd(String packUuid) {
        Intrinsics.checkNotNullParameter(packUuid, "packUuid");
        if (Intrinsics.areEqual(packUuid, "project")) {
            return null;
        }
        C718260Rzh c718260Rzh = InfiniASVEEditorDelegate.f;
        InfiniWindowsPreviewApi infiniWindowsPreviewApiLIZJ = LIZJ();
        c718260Rzh.getClass();
        return C718260Rzh.LIZ(infiniWindowsPreviewApiLIZJ, packUuid).getEditor().LJIIJ().LJJIII().getPreviewInfo();
    }

    public InfiniPreviewApiDelegate(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = C680170QfM.LIZIZ(diContainer, InterfaceC767530Twy.class);
        this.c = C680170QfM.LIZIZ(diContainer, InfiniRenderInfoComponent.class);
        this.d = C680170QfM.LIZ(diContainer, InfiniWindowsPreviewApi.class);
        this.e = C680170QfM.LIZIZ(diContainer, InfiniGesturesApi.class);
        this.f = C680170QfM.LIZIZ(diContainer, InterfaceC731710SgI.class);
        this.g = C680170QfM.LIZIZ(diContainer, InterfaceC772540UCb.class);
        this.h = C680170QfM.LIZIZ(diContainer, InterfaceC740850Sv2.class);
        this.i = C680170QfM.LIZ(diContainer, CreationData.class);
        this.j = C680170QfM.LIZ(diContainer, InfiniScenario.class);
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS840S0100000_9(this, 492));
    }

    @Override // com.ss.android.ugc.aweme.sticker.delegate.IPreviewApiDelegate
    public final void Gd(LifecycleOwner owner, AObjectS155S0100000_17 observer) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(observer, "observer");
        LIZJ().Q10().observe(owner, new AObjectS287S0100000_17(observer, 134));
    }

    @Override // com.ss.android.ugc.aweme.sticker.delegate.IPreviewApiDelegate
    public final void Id(LifecycleOwner owner, AObjectS155S0100000_17 observer) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(observer, "observer");
        LIZJ().Q10().observe(owner, new AObjectS287S0100000_17(observer, 135));
    }

    @Override // com.ss.android.ugc.aweme.sticker.delegate.IPreviewApiDelegate
    public final void Yd(LifecycleOwner owner, AObjectS155S0100000_17 observer) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(observer, "observer");
        LIZJ().f9().observe(owner, new C1177304cK(new ALambdaS901S0100000_17(observer, (Observer<Unit>) 649)));
    }

    @Override // com.ss.android.ugc.aweme.sticker.delegate.IPreviewApiDelegate
    public final void xd(String str, boolean z, boolean z2) {
        LIZJ().xd("StickerPinScene", z, true);
    }

    @Override // com.ss.android.ugc.aweme.sticker.delegate.IPreviewApiDelegate
    public final void tc(boolean z, boolean z2, boolean z3) {
        C0U93 c0u93LIZLLL;
        AbstractC1373430lje abstractC1373430lje;
        C694510R5y c694510R5yLIZLLL;
        InterfaceC731710SgI interfaceC731710SgI;
        if (!z && z2 && (interfaceC731710SgI = (InterfaceC731710SgI) this.f.getValue(this, l[4])) != null && interfaceC731710SgI.U()) {
            return;
        }
        if (!z) {
            Object objLJII = this.a.LJII(null, InterfaceC419010GOi.class);
            Intrinsics.checkNotNullExpressionValue(objLJII, "this.get(ALSInternalLazy…ApiComponent::class.java)");
            C0UC9 c0uc9 = (C0UC9) ((InterfaceC419010GOi) objLJII).B41(C0UC9.class);
            if (c0uc9 != null && c0uc9.U()) {
                Object objLJII2 = this.a.LJII(null, InterfaceC419010GOi.class);
                Intrinsics.checkNotNullExpressionValue(objLJII2, "this.get(ALSInternalLazy…ApiComponent::class.java)");
                if (!(((InterfaceC419010GOi) objLJII2).B41(C0UC9.class) instanceof C0UD0)) {
                    return;
                }
            }
        }
        C680150QfK c680150QfK = this.i;
        KProperty<?>[] kPropertyArr = l;
        if (C1831270xe6.LIZ((CreationData) c680150QfK.getValue(this, kPropertyArr[7])) && !z) {
            InterfaceC772540UCb interfaceC772540UCb = (InterfaceC772540UCb) this.g.getValue(this, kPropertyArr[5]);
            if (interfaceC772540UCb == null || (c694510R5yLIZLLL = interfaceC772540UCb.LIZLLL()) == null || !Intrinsics.areEqual(c694510R5yLIZLLL.LIZLLL(), Boolean.TRUE)) {
                InterfaceC740850Sv2 interfaceC740850Sv2 = (InterfaceC740850Sv2) this.h.getValue(this, kPropertyArr[6]);
                if (interfaceC740850Sv2 != null && interfaceC740850Sv2.LJIIIIZZ()) {
                    return;
                }
            } else {
                return;
            }
        }
        if (GenericEffectPanelSupportTemplateEdit.LIZ() && !z) {
            Object objLJII3 = this.a.LJII(null, InterfaceC419010GOi.class);
            Intrinsics.checkNotNullExpressionValue(objLJII3, "this.get(ALSInternalLazy…ApiComponent::class.java)");
            C0U8O c0u8o = (C0U8O) ((InterfaceC419010GOi) objLJII3).B41(C0U8O.class);
            if (c0u8o != null && c0u8o.LJIIIIZZ()) {
                return;
            }
        }
        LIZJ().rV("previewDelegate", !z);
        InterfaceC767530Twy interfaceC767530Twy = (InterfaceC767530Twy) this.b.getValue(this, kPropertyArr[0]);
        if (interfaceC767530Twy != null && (c0u93LIZLLL = C768780Tyz.LIZLLL(interfaceC767530Twy)) != null) {
            if (z) {
                abstractC1373430lje = C1373420ljd.LIZ;
            } else {
                abstractC1373430lje = C1373290ljQ.LIZ;
            }
            c0u93LIZLLL.LJFF(abstractC1373430lje, UIAreaManagerReason.StickerPreviewDelegate);
        }
        C743850Szs c743850Szs = C743850Szs.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isShow:");
        sb.append(z);
        sb.append(" isMove:");
        sb.append(z2);
        sb.append(" enableEdit:");
        sb.append(z3);
        c743850Szs.LJIILIIL("previewDelegate", "showSetting", StringBuilderCache.release(sb));
    }

    @Override // com.ss.android.ugc.aweme.sticker.delegate.IPreviewApiDelegate
    public final void Ld(int i, int i2, int i3, int i4, int i5) {
        InfiniGesturesApi infiniGesturesApiLIZIZ = LIZIZ();
        if (infiniGesturesApiLIZIZ != null) {
            infiniGesturesApiLIZIZ.Kv(InfiniGesturesApi.GesturesMode.NORMAL);
        }
        LIZJ().rL(null, new C767190TwQ(true, 0.0f, 0.0f, 0L, null, false, 0.0f, 0, 0.0f, false, false, false, 0, false, false, null, 262136), true, null);
    }

    @Override // com.ss.android.ugc.aweme.sticker.delegate.IPreviewApiDelegate
    public final void zd(int i, int i2, int i3, int i4, int i5, boolean z) {
        InfiniGesturesApi infiniGesturesApiLIZIZ = LIZIZ();
        if (infiniGesturesApiLIZIZ != null) {
            infiniGesturesApiLIZIZ.Kv(InfiniGesturesApi.GesturesMode.NORMAL);
        }
        LIZJ().rL(null, new C767190TwQ(true, 0.0f, 0.0f, 0L, null, false, 0.0f, 0, 0.0f, false, false, false, 0, false, false, null, 262136), true, null);
    }

    @Override // com.ss.android.ugc.aweme.sticker.delegate.IPreviewApiDelegate
    public final void Sd(boolean z, int i, boolean z2, boolean z3, boolean z4, int i2, int i3, int i4, int i5, int i6, boolean z5) {
        int iLIZ = i3;
        InfiniGesturesApi infiniGesturesApiLIZIZ = LIZIZ();
        if (infiniGesturesApiLIZIZ != null) {
            infiniGesturesApiLIZIZ.Kv(InfiniGesturesApi.GesturesMode.STICKER_ONLY);
        }
        if (!z5) {
            iLIZ = (int) C901003Xh.LIZ(216.0f);
        }
        LIZJ().rL(null, new C767190TwQ(false, C901003Xh.LIZ(8.0f), iLIZ, 0L, null, false, 0.0f, 0, 0.0f, false, false, false, 0, false, false, null, 262136), true, null);
    }
}
