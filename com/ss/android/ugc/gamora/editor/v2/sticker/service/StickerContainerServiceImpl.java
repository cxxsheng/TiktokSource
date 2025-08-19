package com.ss.android.ugc.gamora.editor.v2.sticker.service;

import X.AbstractC735080Slj;
import X.C0S4R;
import X.C0SEH;
import X.C0SFO;
import X.C1G59;
import X.C2268221DjV;
import X.C418520GMl;
import X.C727440SYp;
import X.C733480Sj9;
import X.C733910Sjq;
import X.C733920Sjr;
import X.C734710Sl8;
import X.C734720Sl9;
import X.C734790SlG;
import X.C735650Sme;
import X.C735840Smx;
import X.C736210SnY;
import X.C736350Snm;
import X.C736360Snn;
import X.C736370Sno;
import X.C736440Snv;
import X.C736460Snx;
import X.C736470Sny;
import X.C736510So2;
import X.C736540So5;
import X.C736640SoF;
import X.C736670SoI;
import X.C736840SoZ;
import X.C739020Ss5;
import X.C743850Szs;
import X.InterfaceC2312851FYi;
import X.InterfaceC733950Sju;
import X.InterfaceC734450Ski;
import X.InterfaceC734850SlM;
import X.InterfaceC736600SoB;
import X.InterfaceC736610SoC;
import X.InterfaceC736650SoG;
import android.content.Context;
import android.graphics.RectF;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewTreeLifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.mapmode.utils.MapModeKtxKt;
import com.ss.android.ugc.aweme.property.TextPanelAndAdvanceSupportNewTextTemplate;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.model.PreviewRenderInfo;
import com.ss.android.ugc.tools.sticker.container.StickerContainer;
import com.ss.android.ugc.tools.sticker.info.InfoStickerBizModel;
import com.ss.android.ugc.tools.sticker.manager.BaseSticker;
import com.ss.android.ugc.tools.sticker.state.BoundingViewState;
import com.ss.android.ugc.tools.sticker.text.v2.TextStickerV2;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS315S0000000_17;
import kotlin.jvm.internal.ALambdaS291S0300000_17;
import kotlin.jvm.internal.ALambdaS537S0200000_12;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.ALambdaS954S0100000_17;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class StickerContainerServiceImpl implements InterfaceC733950Sju {
    public static final Lazy<C736670SoI> LJJIIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS315S0000000_17.get$arr$(405));
    public StickerContainer LIZ;
    public final String LIZIZ;
    public final InterfaceC736610SoC LIZJ;
    public final int LIZLLL;
    public final C736360Snn LJ;
    public final C734710Sl8 LJFF;
    public final MutableLiveData<Integer> LJI;
    public final MutableLiveData<BoundingViewState> LJII;
    public final MutableLiveData<C727440SYp> LJIIIIZZ;
    public final C735840Smx LJIIIZ;
    public final C735650Sme LJIIJ;
    public boolean LJIIJJI;
    public C734790SlG LJIIL;
    public final Set<Class<? extends AbstractC735080Slj<?>>> LJIILIIL;
    public final Lazy LJIILJJIL;
    public boolean LJIILL;
    public boolean LJIILLIIL;
    public Function0<Triple<Integer, Integer, int[]>> LJIIZILJ;
    public Function0<PreviewRenderInfo> LJIJ;
    public Function0<Boolean> LJIJI;
    public Function0<C736460Snx> LJIJJ;
    public Function0<C736460Snx> LJIJJLI;
    public Function1<? super Boolean, Unit> LJIL;
    public Function0<Boolean> LJJ;
    public final C736510So2 LJJI;
    public Function0<Boolean> LJJIFFI;
    public boolean LJJII;
    public final Function2<BaseSticker, String, Unit> LJJIII;
    public final Function2<BaseSticker, String, Unit> LJJIIJ;
    public C736370Sno LJJIIJZLJL;

    @Override // X.InterfaceC733950Sju
    public final void LJJJJLL() {
    }

    @Override // X.InterfaceC733950Sju
    public final C736360Snn LJIIIZ() {
        return this.LJ;
    }

    @Override // X.InterfaceC733950Sju
    public final boolean LJIIL() {
        return this.LJIILL;
    }

    @Override // X.InterfaceC733950Sju
    public final C734710Sl8 LJJIIZI() {
        return this.LJFF;
    }

    @Override // X.InterfaceC733950Sju
    public final MutableLiveData LJJJJL() {
        return this.LJIIIIZZ;
    }

    @Override // X.InterfaceC733950Sju
    public final C736370Sno getConfig() {
        return this.LJJIIJZLJL;
    }

    @Override // X.InterfaceC733950Sju
    public final StickerContainer getContainer() {
        return this.LIZ;
    }

    @Override // X.InterfaceC733950Sju
    public final List<InterfaceC734450Ski> LJFF() {
        return this.LJ.LJ;
    }

    @Override // X.InterfaceC733950Sju
    public final boolean LJIILLIIL() {
        return this.LJ.LJIIIZ;
    }

    @Override // X.InterfaceC733950Sju
    public final InterfaceC734850SlM LJJIFFI() {
        return this.LJIIIZ.getBoundingBoxScene();
    }

    @Override // X.InterfaceC733950Sju
    public final boolean LJJJIL() {
        return this.LJ.LJIIJ;
    }

    @Override // X.InterfaceC733950Sju
    public final void LJJJJIZL() {
        this.LJ.LJIIJ = true;
    }

    @Override // X.InterfaceC733950Sju
    public final void LJJJJZ() {
        this.LJ.LJ();
    }

    @Override // X.InterfaceC733950Sju
    public final List<BaseSticker> LJLLI() {
        return this.LJ.LIZLLL.LIZJ;
    }

    @Override // X.InterfaceC733950Sju
    public final Boolean LIZIZ() {
        return Boolean.valueOf(this.LJ.LJI);
    }

    @Override // X.InterfaceC733950Sju
    public final Boolean LIZJ() {
        return Boolean.valueOf(this.LJ.LJII);
    }

    @Override // X.InterfaceC733950Sju
    public final Boolean LJIIIIZZ() {
        return Boolean.valueOf(this.LJ.LJIIIIZZ);
    }

    @Override // X.InterfaceC733950Sju
    public final ViewGroup LJIJJ() {
        StickerContainer stickerContainer = this.LIZ;
        if (stickerContainer != null) {
            return stickerContainer.getMStickerLayer();
        }
        return null;
    }

    @Override // X.InterfaceC733950Sju
    public final boolean LJIJJLI() {
        C734790SlG c734790SlG = this.LJIIL;
        if (c734790SlG == null) {
            return false;
        }
        if (!c734790SlG.u && !c734790SlG.v) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC733950Sju
    public final InterfaceC2312851FYi LJJIZ() {
        LJJLI();
        C734790SlG c734790SlG = this.LJIIL;
        if (c734790SlG == null) {
            return LJJIIZ.getValue();
        }
        return c734790SlG;
    }

    @Override // X.InterfaceC733950Sju
    public final BaseSticker LJJJI() {
        if (C0S4R.LIZ()) {
            return this.LJIIIZ.getSelectedSticker();
        }
        return null;
    }

    @Override // X.InterfaceC733950Sju
    public final boolean Qe() {
        C734790SlG c734790SlG = this.LJIIL;
        if (c734790SlG != null) {
            return c734790SlG.k;
        }
        return false;
    }

    @Override // X.InterfaceC733950Sju
    public final void LJIIJ() {
        Iterator it = ((ArrayList) this.LJ.LJ).iterator();
        while (it.hasNext()) {
            ((InterfaceC734450Ski) it.next()).LJIIJ();
        }
    }

    @Override // X.InterfaceC733950Sju
    public final boolean LJJIIJ() {
        Intrinsics.checkNotNullExpressionValue(this.LJIILJJIL.getValue(), "getValue(...)");
        return !((Keva) r2).getBoolean("has_show_template_edit_guide", false);
    }

    @Override // X.InterfaceC733950Sju
    public final void LJJJLIIL() {
        Iterator it = ((ArrayList) this.LJ.LIZLLL.LIZJ).iterator();
        while (it.hasNext()) {
            ((BaseSticker) it.next()).LLF(1.0f);
        }
    }

    public final FrameLayout.LayoutParams LJJJZ() {
        FrameLayout.LayoutParams layoutParams;
        if (this.LJIIJJI) {
            layoutParams = new FrameLayout.LayoutParams(-1, -1);
        } else {
            layoutParams = new FrameLayout.LayoutParams(this.LJFF.LIZJ(), this.LJFF.LIZ());
        }
        layoutParams.gravity = 1;
        return layoutParams;
    }

    public final void LJJLI() {
        if (this.LJIIL == null) {
            C743850Szs.LIZJ.LJI("StickerContainerServiceImpl", new NullPointerException("gestureDispatcher not init!"));
        }
    }

    public final void LJJLIIIJ() {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.LJIIIZ, LJJJZ());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.LJIIJ, LJJJZ());
    }

    @Override // X.InterfaceC733950Sju
    public final void destroy() {
        FrameLayout mStickerLayer;
        StickerContainer stickerContainer = this.LIZ;
        if (stickerContainer != null && (mStickerLayer = stickerContainer.getMStickerLayer()) != null) {
            C736350Snm.LIZ.getClass();
            C736350Snm.LJIIZILJ(mStickerLayer);
        }
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(super.toString());
        sb.append("pack uuid: ");
        sb.append(this.LIZIZ);
        return StringBuilderCache.release(sb);
    }

    @Override // X.InterfaceC733950Sju
    public final C733920Sjr LIZ() {
        C736460Snx c736460SnxInvoke;
        Function0<C736460Snx> function0 = this.LJIJJ;
        if (function0 != null && (c736460SnxInvoke = function0.invoke()) != null) {
            return new C733920Sjr(c736460SnxInvoke.LIZJ, c736460SnxInvoke.LIZLLL, c736460SnxInvoke.LJ, c736460SnxInvoke.LJFF, c736460SnxInvoke.LJI, c736460SnxInvoke.LIZ, c736460SnxInvoke.LIZIZ, c736460SnxInvoke.LJII);
        }
        return null;
    }

    @Override // X.InterfaceC733950Sju
    public final C733910Sjq LIZLLL() {
        PreviewRenderInfo previewRenderInfoInvoke;
        Function0<PreviewRenderInfo> function0 = this.LJIJ;
        if (function0 != null && (previewRenderInfoInvoke = function0.invoke()) != null) {
            return new C733910Sjq(previewRenderInfoInvoke.getCanvasWidthOnSurface(), previewRenderInfoInvoke.getCanvasHeightOnSurface(), previewRenderInfoInvoke.getOriginWidthOnSurface(), previewRenderInfoInvoke.getOriginalHeightOnSurface(), previewRenderInfoInvoke.getRenderCanvasWidth(), previewRenderInfoInvoke.getFrom(), previewRenderInfoInvoke.getStyle(), previewRenderInfoInvoke.getRenderCanvasHeight());
        }
        return null;
    }

    @Override // X.InterfaceC733950Sju
    public final C733920Sjr LJ() {
        C736460Snx c736460SnxInvoke;
        Function0<C736460Snx> function0 = this.LJIJJLI;
        if (function0 != null && (c736460SnxInvoke = function0.invoke()) != null) {
            return new C733920Sjr(c736460SnxInvoke.LIZJ, c736460SnxInvoke.LIZLLL, c736460SnxInvoke.LJ, c736460SnxInvoke.LJFF, c736460SnxInvoke.LJI, c736460SnxInvoke.LIZ, c736460SnxInvoke.LIZIZ, c736460SnxInvoke.LJII);
        }
        return null;
    }

    @Override // X.InterfaceC733950Sju
    public final boolean LJII() {
        boolean z;
        if (C0S4R.LIZ()) {
            C735650Sme c735650Sme = this.LJIIJ;
            c735650Sme.getClass();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(c735650Sme);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(c735650Sme.g);
            QmiHandler.removeCallbacks2(c735650Sme.e, c735650Sme.f);
            C735840Smx c735840Smx = this.LJIIIZ;
            BaseSticker baseSticker = c735840Smx.q;
            if (baseSticker != null) {
                z = true;
                baseSticker.LLFF(false);
            } else {
                z = false;
            }
            c735840Smx.q = null;
            c735840Smx.invalidate();
            QmiHandler.removeCallbacks2(c735840Smx.s, c735840Smx.f2243t);
            return z;
        }
        return Ed(null);
    }

    @Override // X.InterfaceC733950Sju
    public final C736210SnY LJJ() {
        Triple<Integer, Integer, int[]> tripleInvoke;
        Function0<Triple<Integer, Integer, int[]>> function0 = this.LJIIZILJ;
        if (function0 != null && (tripleInvoke = function0.invoke()) != null) {
            return new C736210SnY(tripleInvoke.getFirst().intValue(), tripleInvoke.getSecond().intValue(), tripleInvoke.getThird());
        }
        return new C736210SnY(0, 0, new int[2]);
    }

    @Override // X.InterfaceC733950Sju
    public final boolean LJJJJJ() {
        C733480Sj9 c733480Sj9;
        C0SFO c0sfo;
        InfoStickerBizModel infoStickerBizModel;
        List<BaseSticker> listLJLLI = LJLLI();
        if (!(listLJLLI instanceof Collection) || !listLJLLI.isEmpty()) {
            for (BaseSticker baseSticker : listLJLLI) {
                if ((baseSticker instanceof C733480Sj9) && (c733480Sj9 = (C733480Sj9) baseSticker) != null && (c0sfo = c733480Sj9.L) != null && (infoStickerBizModel = c0sfo.LIZIZ) != null && infoStickerBizModel.getInPixelTemplate() && baseSticker.F) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00c4 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00f2 A[PHI: r4
      0x00f2: PHI (r4v5 int) = (r4v2 int), (r4v8 int) binds: [B:42:0x00ee, B:24:0x006e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:67:? A[RETURN, SYNTHETIC] */
    @Override // X.InterfaceC733950Sju
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJIILL() {
        /*
            Method dump skipped, instructions count: 270
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.gamora.editor.v2.sticker.service.StickerContainerServiceImpl.LJIILL():boolean");
    }

    @Override // X.InterfaceC733950Sju
    public final void LJIJI() {
        int iIntValue;
        BaseSticker selectedSticker;
        boolean z;
        boolean z2;
        Function0<Integer> function0 = this.LJJIIJZLJL.LJI;
        if (function0 != null) {
            iIntValue = function0.invoke().intValue();
        } else {
            iIntValue = Integer.MIN_VALUE;
        }
        Iterator it = ((ArrayList) this.LJ.LIZLLL.LIZJ).iterator();
        while (true) {
            boolean z3 = false;
            if (!it.hasNext()) {
                break;
            }
            BaseSticker baseSticker = (BaseSticker) it.next();
            if (!baseSticker.a.LJJIJLIJ) {
                if (baseSticker.w && baseSticker.LJJIIZ() && !CollectionsKt___CollectionsKt.contains(this.LJIILIIL, baseSticker.getClass())) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (baseSticker.LJJJLZIJ() <= iIntValue && (baseSticker.LJJIIZI() == 0 || baseSticker.LJJIIZI() == -2 || iIntValue < baseSticker.LJJIIZI() + 1)) {
                    z3 = true;
                }
                if (!baseSticker.LJJJJL() && z2 && baseSticker.LJLJI() != z3) {
                    baseSticker.LLIIIZ(z3);
                }
                if (baseSticker.v && baseSticker.LJLIL() && z2 && baseSticker.LJLIL() != z3) {
                    baseSticker.LLFF(z3);
                    if (!z3) {
                        baseSticker.LJJJJJL().hideBubble();
                    }
                }
            }
        }
        if (!C0S4R.LIZ() && this.LJJIIJZLJL.LJIILJJIL && TextPanelAndAdvanceSupportNewTextTemplate.LIZ()) {
            Iterator it2 = ((ArrayList) this.LJ.LIZLLL.LIZJ).iterator();
            while (it2.hasNext()) {
                BaseSticker baseSticker2 = (BaseSticker) it2.next();
                if (!TextPanelAndAdvanceSupportNewTextTemplate.LIZ() || !baseSticker2.a.LJJIJLIJ) {
                    if (baseSticker2.LJJJLZIJ() <= iIntValue && (baseSticker2.LJJIIZI() == 0 || baseSticker2.LJJIIZI() == -2 || iIntValue <= baseSticker2.LJJIIZI() + 1)) {
                        z = true;
                    } else {
                        z = false;
                    }
                    baseSticker2.LLIFFJFJJ(Boolean.valueOf(z));
                }
            }
        }
        if (C0S4R.LIZ() && (selectedSticker = this.LJIIIZ.getSelectedSticker()) != null) {
            if (selectedSticker.LJJJLZIJ() <= iIntValue && (selectedSticker.LJJIIZI() == 0 || selectedSticker.LJJIIZI() == -2 || iIntValue <= selectedSticker.LJJIIZI() + 1)) {
                return;
            }
            this.LJII.postValue(BoundingViewState.HIDE_BUBBLE_AND_BOUNDING_BOX);
        }
    }

    @Override // X.InterfaceC733950Sju
    public final void LJIILIIL(BaseSticker baseSticker) {
        this.LJ.LJI(baseSticker);
    }

    @Override // X.InterfaceC733950Sju
    public final void LJIL(boolean z) {
        this.LJ.LJI = z;
    }

    @Override // X.InterfaceC733950Sju
    public final List<BaseSticker> LJJIIJZLJL(int i) {
        return this.LJ.LIZLLL(i);
    }

    @Override // X.InterfaceC733950Sju
    public final void LJJIJIIJI(boolean z) {
        C734790SlG c734790SlG = this.LJIIL;
        if (c734790SlG != null) {
            c734790SlG.v = z;
        }
    }

    @Override // X.InterfaceC733950Sju
    public final void LJJIJLIJ(boolean z) {
        this.LJ.LJIIIZ = z;
    }

    @Override // X.InterfaceC733950Sju
    public final void LJJJJJL(boolean z) {
        this.LJ.LJII = z;
    }

    @Override // X.InterfaceC733950Sju
    public final void LJJJJZI(boolean z) {
        this.LJIILL = z;
        this.LJ.LJFF = z;
    }

    @Override // X.InterfaceC733950Sju
    public final void LJJJLL(boolean z) {
        this.LJ.LJIIIIZZ = z;
    }

    @Override // X.InterfaceC733950Sju
    public final void LJI(InterfaceC736600SoB listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LIZJ.LJI(listener);
    }

    @Override // X.InterfaceC733950Sju
    public final void LJIIJJI(InterfaceC736600SoB listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LIZJ.LJIIJJI(listener);
    }

    @Override // X.InterfaceC733950Sju
    public final void LJIJ(BaseSticker sticker) {
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        this.LJ.LIZ(sticker, this.LJJIII, this.LJJIIJ);
    }

    @Override // X.InterfaceC733950Sju
    public final void LJJIII(boolean z) {
        LJJLI();
        C734790SlG c734790SlG = this.LJIIL;
        if (c734790SlG != null) {
            c734790SlG.g = z;
        }
    }

    @Override // X.InterfaceC733950Sju
    public final void LJJIJ(Function0<? extends RectF> canvasRect) {
        Intrinsics.checkNotNullParameter(canvasRect, "canvasRect");
        StickerContainer stickerContainer = this.LIZ;
        if (stickerContainer != null) {
            stickerContainer.LJ(canvasRect);
        }
    }

    @Override // X.InterfaceC733950Sju
    public final void LJJIJIL(boolean z) {
        LJJLI();
        C734790SlG c734790SlG = this.LJIIL;
        if (c734790SlG != null) {
            c734790SlG.h = z;
        }
        LJII();
    }

    @Override // X.InterfaceC733950Sju
    public final void LJIILJJIL(InterfaceC734850SlM scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        this.LJIIIZ.setBoundingBoxScene(scene);
        C734790SlG c734790SlG = this.LJIIL;
        if (c734790SlG != null) {
            c734790SlG.w = scene;
        }
    }

    @Override // X.InterfaceC733950Sju
    public final void LJJIIZ(TextStickerV2 sticker) {
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        this.LJIIIZ.setSticker(sticker);
        this.LJII.postValue(BoundingViewState.SHOW_BOUNDING_BOX);
    }

    @Override // X.InterfaceC733950Sju
    public final void LJJIJL(int i) {
        Iterator<BaseSticker> it = this.LJ.LIZLLL(i).iterator();
        while (it.hasNext()) {
            LJIIZILJ(it.next());
        }
    }

    @Override // X.InterfaceC733950Sju
    public final void LJJJJI(InterfaceC734450Ski listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        C736360Snn c736360Snn = this.LJ;
        c736360Snn.getClass();
        ((ArrayList) c736360Snn.LJ).remove(listener);
    }

    @Override // X.InterfaceC733950Sju
    public final void LJJJJLI(InterfaceC734450Ski listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        C736360Snn c736360Snn = this.LJ;
        c736360Snn.getClass();
        if (!((ArrayList) c736360Snn.LJ).contains(listener)) {
            ((ArrayList) c736360Snn.LJ).add(listener);
        }
    }

    @Override // X.InterfaceC733950Sju
    public final boolean Ed(BaseSticker baseSticker) {
        boolean zLJIILJJIL = this.LJ.LJIILJJIL(baseSticker);
        Iterator<T> it = this.LIZJ.getListeners().iterator();
        while (it.hasNext()) {
            ((InterfaceC736600SoB) it.next()).LJLLLLLL();
        }
        return zLJIILJJIL;
    }

    @Override // X.InterfaceC733950Sju
    public final void LJIIZILJ(BaseSticker baseSticker) {
        if (this.LJ.LJI(baseSticker)) {
            Iterator<T> it = this.LIZJ.getListeners().iterator();
            while (it.hasNext()) {
                ((InterfaceC736600SoB) it.next()).LJZL(0, baseSticker, this.LIZIZ);
            }
        }
    }

    @Override // X.InterfaceC733950Sju
    public final boolean LJJI(List<Integer> types) {
        Intrinsics.checkNotNullParameter(types, "types");
        List<BaseSticker> list = this.LJ.LIZLLL.LIZJ;
        if ((list instanceof Collection) && ((ArrayList) list).isEmpty()) {
            return false;
        }
        Iterator it = ((ArrayList) list).iterator();
        while (it.hasNext()) {
            if (types.contains(Integer.valueOf(((BaseSticker) it.next()).LJJLI()))) {
                return true;
            }
        }
        return false;
    }

    @Override // X.InterfaceC733950Sju
    public final boolean LJJII(int i) {
        List<BaseSticker> list = this.LJ.LIZLLL.LIZJ;
        if (!(list instanceof Collection) || !((ArrayList) list).isEmpty()) {
            Iterator it = ((ArrayList) list).iterator();
            while (it.hasNext()) {
                if (((BaseSticker) it.next()).LJJLI() == i) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // X.InterfaceC733950Sju
    public final void LJJJ(BaseSticker baseSticker) {
        if (!C0S4R.LIZ()) {
            Object value = this.LJIILJJIL.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            ((Keva) value).storeBoolean("has_show_template_edit_guide", true);
            this.LJ.LJIIIZ(baseSticker);
        }
        if (C0S4R.LIZ()) {
            this.LJIIIZ.setSticker(baseSticker);
            this.LJII.setValue(BoundingViewState.SHOW_BOUNDING_BOX);
        }
    }

    @Override // X.InterfaceC733950Sju
    public final List<BaseSticker> LJJJJ(Set<Integer> types) {
        Intrinsics.checkNotNullParameter(types, "types");
        List<BaseSticker> list = this.LJ.LIZLLL.LIZJ;
        ArrayList arrayList = new ArrayList();
        Iterator it = ((ArrayList) list).iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if (types.contains(Integer.valueOf(((BaseSticker) next).LJJLI()))) {
                arrayList.add(next);
            }
        }
        return arrayList;
    }

    @Override // X.InterfaceC733950Sju
    public final void LJJJLZIJ(BaseSticker baseSticker) {
        Iterator it = ((ArrayList) this.LJ.LIZLLL.LIZJ).iterator();
        while (it.hasNext()) {
            BaseSticker baseSticker2 = (BaseSticker) it.next();
            if (Intrinsics.areEqual(baseSticker2, baseSticker)) {
                baseSticker2.LLF(1.0f);
            } else {
                baseSticker2.LLF(0.5f);
            }
        }
    }

    public final void LJJL(InterfaceC736650SoG strategy) {
        C736460Snx c736460SnxInvoke;
        PreviewRenderInfo previewRenderInfoInvoke;
        StickerContainerType stickerContainerType;
        Intrinsics.checkNotNullParameter(strategy, "strategy");
        Function0<C736460Snx> function0 = this.LJIJJ;
        C736460Snx c736460SnxInvoke2 = null;
        if (function0 != null) {
            c736460SnxInvoke = function0.invoke();
        } else {
            c736460SnxInvoke = null;
        }
        Function0<PreviewRenderInfo> function02 = this.LJIJ;
        if (function02 != null) {
            previewRenderInfoInvoke = function02.invoke();
        } else {
            previewRenderInfoInvoke = null;
        }
        Function0<C736460Snx> function03 = this.LJIJJLI;
        if (function03 != null) {
            c736460SnxInvoke2 = function03.invoke();
        }
        if (c736460SnxInvoke != null && c736460SnxInvoke2 != null) {
            if (Intrinsics.areEqual(this.LIZIZ, "project")) {
                stickerContainerType = StickerContainerType.PROJECT;
            } else {
                stickerContainerType = StickerContainerType.PACK;
            }
            C736510So2 c736510So2 = this.LJJI;
            c736510So2.getClass();
            c736510So2.LIZ = strategy;
            C736510So2 c736510So22 = this.LJJI;
            C736470Sny c736470Sny = new C736470Sny(stickerContainerType, c736460SnxInvoke2, c736460SnxInvoke, previewRenderInfoInvoke);
            c736510So22.getClass();
            c736510So22.LIZIZ.LIZ(new C736440Snv(c736470Sny.LIZ, c736510So22.LIZ.LIZIZ(c736470Sny), c736510So22.LIZ.LIZJ(c736470Sny), c736510So22.LIZ.LIZ(c736470Sny)));
        }
    }

    public final void LJJLIIIIJ(C734720Sl9 params) {
        int i;
        int i2;
        Intrinsics.checkNotNullParameter(params, "params");
        C734710Sl8 c734710Sl8 = this.LJFF;
        c734710Sl8.getClass();
        c734710Sl8.LIZIZ = params;
        if (c734710Sl8.LIZ.getLayoutParams() != null && (c734710Sl8.LIZ.getParent() instanceof ViewGroup)) {
            C734720Sl9 c734720Sl9 = c734710Sl8.LIZIZ;
            int i3 = 0;
            if (c734720Sl9 != null) {
                i = (int) c734720Sl9.LIZ;
                i2 = (int) c734720Sl9.LIZIZ;
            } else {
                i = 0;
                i2 = 0;
            }
            ViewGroup.LayoutParams layoutParams = c734710Sl8.LIZ.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
            layoutParams2.width = i;
            layoutParams2.height = i2;
            C734720Sl9 c734720Sl92 = c734710Sl8.LIZIZ;
            if (c734720Sl92 != null) {
                i3 = (int) c734720Sl92.LJIIIZ;
            }
            layoutParams2.topMargin = i3;
            layoutParams2.gravity = 1;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c734710Sl8.LIZ, layoutParams2);
        }
    }

    @Override // X.InterfaceC733950Sju
    public final void LJJIL(BaseSticker baseSticker, int i) {
        if (this.LJ.LJI(baseSticker)) {
            Iterator<T> it = this.LIZJ.getListeners().iterator();
            while (it.hasNext()) {
                ((InterfaceC736600SoB) it.next()).LJZL(i, baseSticker, this.LIZIZ);
            }
        }
    }

    @Override // X.InterfaceC733950Sju
    public final void LJJIJIIJIL(C736370Sno config, StickerContainer stickerContainer) {
        C0SEH c0seh;
        LifecycleOwner lifecycleOwner;
        Intrinsics.checkNotNullParameter(config, "config");
        this.LJJIIJZLJL = config;
        StickerContainer stickerContainer2 = this.LIZ;
        if (stickerContainer2 != null) {
            stickerContainer2.LIZ(this.LJ, config);
        }
        try {
            MapModeKtxKt.runOnUiThread(this, 0L, new ALambdaS291S0300000_17(stickerContainer, this, config, 33));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.ga.ed.v2.st.se.StickerContainerServiceImpl", "in", "java/lang/Throwable", ProfileManager.VERSION);
            C1G59.LJIIIIZZ(C418520GMl.LIZIZ, "StickerContainerServiceImpl init", th);
        }
        C734790SlG c734790SlG = new C734790SlG(this.LJ, config, this.LIZ, this.LJFF, this.LJIIIZ, this.LJII);
        c734790SlG.i = config.LIZJ;
        c734790SlG.j = new ALambdaS901S0100000_17(this, 949);
        this.LJIIL = c734790SlG;
        StickerContainer stickerContainer3 = this.LIZ;
        if (stickerContainer3 != null) {
            stickerContainer3.LIZJ(this.LJ);
        }
        C736360Snn c736360Snn = this.LJ;
        final StickerContainerServiceImpl$init$3 stickerContainerServiceImpl$init$3 = new StickerContainerServiceImpl$init$3(this);
        C0SEH c0seh2 = new C0SEH(stickerContainerServiceImpl$init$3) { // from class: X.0SIP
            public final Function0<Boolean> LIZIZ;

            {
                Intrinsics.checkNotNullParameter(stickerContainerServiceImpl$init$3, "canAdd");
                this.LIZIZ = stickerContainerServiceImpl$init$3;
            }

            @Override // X.C0SEH
            public final int LIZ(BaseSticker sticker, List<? extends BaseSticker> stickers) {
                boolean z;
                Intrinsics.checkNotNullParameter(sticker, "sticker");
                Intrinsics.checkNotNullParameter(stickers, "stickers");
                int iLIZ = super.LIZ(sticker, stickers);
                if (iLIZ == -2) {
                    return iLIZ;
                }
                if (!sticker.LJJIJIIJIL() && !this.LIZIZ.invoke().booleanValue()) {
                    if (((sticker instanceof TextStickerV2) || (sticker instanceof C733600SjL)) && C0SIO.LIZ()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    C0SXE.LIZ(Boolean.valueOf(z), "StickerCountInterceptor");
                    return -2;
                }
                return -1;
            }
        };
        c736360Snn.getClass();
        C736640SoF c736640SoF = c736360Snn.LIZIZ;
        c736640SoF.getClass();
        C0SEH c0seh3 = c736640SoF.LIZIZ;
        if (c0seh3 != null) {
            c0seh3.LIZ = c0seh2;
            c0seh = c0seh3.LIZ;
        } else {
            c0seh = null;
        }
        c736640SoF.LIZIZ = c0seh;
        StickerContainer stickerContainer4 = this.LIZ;
        if (stickerContainer4 != null && (lifecycleOwner = ViewTreeLifecycleOwner.get(stickerContainer4)) != null) {
            try {
                MapModeKtxKt.runOnUiThread(this, 0L, new ALambdaS537S0200000_12(this, lifecycleOwner, 103));
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.s.a.u.ga.ed.v2.st.se.StickerContainerServiceImpl", "in", "java/lang/Throwable", ProfileManager.VERSION);
                C1G59.LJIIIIZZ(C418520GMl.LIZIZ, "StickerContainerServiceImpl init", th2);
            }
        }
        LJIILJJIL(config.LJIJ);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public StickerContainerServiceImpl(StickerContainer container, String packUuid, C736540So5 listenerDelegate, int i) {
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(packUuid, "packUuid");
        Intrinsics.checkNotNullParameter(listenerDelegate, "listenerDelegate");
        this.LIZ = container;
        this.LIZIZ = packUuid;
        this.LIZJ = listenerDelegate;
        this.LIZLLL = i;
        this.LJ = new C736360Snn(packUuid);
        C734710Sl8 c734710Sl8 = new C734710Sl8(this.LIZ);
        this.LJFF = c734710Sl8;
        MutableLiveData<Integer> mutableLiveData = new MutableLiveData<>();
        this.LJI = mutableLiveData;
        MutableLiveData<BoundingViewState> mutableLiveData2 = new MutableLiveData<>();
        this.LJII = mutableLiveData2;
        MutableLiveData<C727440SYp> mutableLiveData3 = new MutableLiveData<>();
        this.LJIIIIZZ = mutableLiveData3;
        Context context = this.LIZ.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        this.LJIIIZ = new C735840Smx(context, this, c734710Sl8, mutableLiveData2, mutableLiveData3, mutableLiveData);
        Context context2 = this.LIZ.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        this.LJIIJ = new C735650Sme(context2, c734710Sl8, mutableLiveData2, C2268221DjV.LIZ().LJJLIIIJLJLI().enableFontScaleModeInCamera());
        this.LJIILIIL = SetsKt__SetsKt.setOf((Object[]) new Class[]{C739020Ss5.class, C736840SoZ.class});
        this.LJIILJJIL = LazyKt__LazyJVMKt.lazy(AFLambdaS315S0000000_17.get$arr$(409));
        AFLambdaS315S0000000_17.get$arr$(407);
        this.LJIJI = AFLambdaS315S0000000_17.get$arr$(408);
        this.LJJI = new C736510So2(packUuid);
        this.LJJIFFI = AFLambdaS315S0000000_17.get$arr$(406);
        this.LJJII = true;
        this.LJJIII = new ALambdaS954S0100000_17(this, 170);
        this.LJJIIJ = new ALambdaS954S0100000_17(this, 169);
        boolean z = false;
        this.LJJIIJZLJL = new C736370Sno(null, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, z, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, z, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 524287);
    }
}
