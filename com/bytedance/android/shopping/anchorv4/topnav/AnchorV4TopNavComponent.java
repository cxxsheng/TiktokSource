package com.bytedance.android.shopping.anchorv4.topnav;

import X.C0CWV;
import X.C325960CjP;
import X.C327350Cle;
import X.C327440Cln;
import X.C327450Clo;
import X.C327540Clx;
import X.C327960Cmd;
import X.InterfaceC325990CjS;
import X.InterfaceC327280ClX;
import X.InterfaceC327470Clq;
import X.InterfaceC327940Cmb;
import android.view.View;
import android.widget.FrameLayout;
import com.bytedance.android.ec.core.anchorv3.PdpTaskManager;
import com.bytedance.android.ec.core.imagex.ImageHelper;
import com.bytedance.android.ecom.arch.slice.BaseSlice;
import com.bytedance.android.ecom.arch.slice.ISlice;
import com.bytedance.android.ecom.arch.slice.SlcContext;
import com.bytedance.android.ecom.arch.slice.action.IAction;
import com.bytedance.android.ecom.arch.slice.action.IActionKt;
import com.bytedance.android.ecom.arch.slice.adapter.ISlcAdapterItem;
import com.bytedance.android.ecom.arch.slice.slices.SlcBaseViewHolderKt;
import com.bytedance.android.ecom.arch.slice.slices.template.TemplateSlice;
import com.bytedance.android.shopping.anchorv4.dto.meta.CommonMeta;
import com.bytedance.android.shopping.anchorv4.topnav.AnchorV4TopNavComponent;
import com.bytedance.android.shopping.anchorv4.vm.AnchorV4VM;
import com.bytedance.android.shopping.anchorv4.voavhs.ComponentIDs;
import com.bytedance.android.shopping.anchorv4.voavhs.VOIdentifier;
import com.bytedance.android.ui.ec.widget.ecdraweeview.ECDraweeView;
import com.facebook.drawee.view.GenericDraweeView;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS891S0100000_7;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class AnchorV4TopNavComponent implements InterfaceC327940Cmb {
    public static final /* synthetic */ int LJIILL = 0;
    public final AnchorV4VM LIZ;
    public final C325960CjP LIZIZ;
    public final SlcContext LIZJ;
    public final InterfaceC327280ClX LIZLLL;
    public final Map<String, Object> LJ;
    public TopNavVO LJFF;
    public Float LJI;
    public float LJII;
    public int LJIIIIZZ;
    public List<InterfaceC327470Clq> LJIIIZ;
    public List<C327450Clo> LJIIJ;
    public C327350Cle LJIIJJI;
    public boolean LJIIL;
    public C327960Cmd LJIILIIL;
    public C327540Clx LJIILJJIL;

    public static float LIZIZ(float f) {
        if (f <= 0.0f) {
            return 0.0f;
        }
        return f >= 1.0f ? 1.0f : 0.5f;
    }

    @Override // X.InterfaceC327940Cmb
    public final C327960Cmd LIZLLL() {
        return this.LJIILIIL;
    }

    @Override // X.InterfaceC327940Cmb
    public final InterfaceC327280ClX LJIIJJI() {
        return this.LIZLLL;
    }

    @Override // X.InterfaceC327940Cmb
    public final C327540Clx getSearchParams() {
        return this.LJIILJJIL;
    }

    @Override // X.InterfaceC327940Cmb
    public final Boolean LJFF() {
        TopNavVO topNavVO = this.LJFF;
        if (topNavVO != null) {
            return topNavVO.isDisplayShareTouchPoint();
        }
        return null;
    }

    @Override // X.InterfaceC327940Cmb
    public final void LJIIIZ() {
        Object obj = this.LJ.get("closed_sku");
        Boolean bool = Boolean.TRUE;
        if (Intrinsics.areEqual(obj, bool)) {
            return;
        }
        this.LJ.put("closed_sku", bool);
        LIZ(null);
    }

    public final void LJIILL() {
        IAction showAction;
        SlcContext slcContext;
        ISlice topSlice;
        TopNavVO topNavVO = this.LJFF;
        if (topNavVO != null && (topSlice = topNavVO.getTopSlice()) != null) {
            showAction = topSlice.getShowAction();
        } else {
            showAction = null;
        }
        C325960CjP c325960CjP = this.LIZIZ;
        if (showAction != null && c325960CjP != null && (slcContext = this.LIZJ) != null) {
            SlcBaseViewHolderKt.handleAction(slcContext, null, showAction, c325960CjP, null);
        }
    }

    @Override // X.InterfaceC327940Cmb
    public final boolean isCollected() {
        Boolean bool;
        Object obj = this.LJ.get("collected");
        if ((obj instanceof Boolean) && (bool = (Boolean) obj) != null) {
            return bool.booleanValue();
        }
        return false;
    }

    @Override // X.InterfaceC327940Cmb
    public final boolean LJ() {
        ISlice topSlice;
        TopNavVO topNavVO = this.LJFF;
        Map<String, Object> data = null;
        if (topNavVO != null && (topSlice = topNavVO.getTopSlice()) != null) {
            data = topSlice.getData();
        }
        List listLIZ = C327440Cln.LIZ(data);
        if (listLIZ != null) {
            for (Object obj : listLIZ) {
                if (Intrinsics.areEqual(((Map) obj).get("btn_id"), "share_btn")) {
                    if (obj != null) {
                        return true;
                    }
                    return false;
                }
            }
            return false;
        }
        return false;
    }

    @Override // X.InterfaceC327940Cmb
    public final void LJIIJ(String groupId) {
        Intrinsics.checkNotNullParameter(groupId, "groupId");
        LJIILLIIL(groupId, true);
    }

    @Override // X.InterfaceC327940Cmb
    public final void LJIIIIZZ(boolean z) {
        if (z) {
            C325960CjP c325960CjP = this.LIZIZ;
            if (c325960CjP != null) {
                c325960CjP.setVisibility(0);
            }
        } else {
            C325960CjP c325960CjP2 = this.LIZIZ;
            if (c325960CjP2 != null) {
                c325960CjP2.setVisibility(8);
            }
        }
        C325960CjP c325960CjP3 = this.LIZIZ;
        if (c325960CjP3 != null) {
            c325960CjP3.setDisableTouchEvent(!z);
        }
    }

    public final void LIZJ(ISlcAdapterItem item) {
        String str;
        Intrinsics.checkNotNullParameter(item, "item");
        if (item instanceof VOIdentifier) {
            str = ((VOIdentifier) item).config().LIZ;
        } else {
            Object obj = null;
            if (item instanceof TemplateSlice) {
                Map<String, Object> config = ((BaseSlice) item).getConfig();
                if (config != null) {
                    obj = config.get("scroll_id");
                }
                if (obj instanceof String) {
                    str = (String) obj;
                } else {
                    return;
                }
            } else {
                return;
            }
        }
        if (str != null) {
            LJIILLIIL(str, false);
        }
    }

    @Override // X.InterfaceC327940Cmb
    public final void LJII(boolean z) {
        GenericDraweeView genericDraweeView;
        String str;
        this.LJIIL = true;
        this.LJ.put("collected", Boolean.valueOf(z));
        View childAt = null;
        LIZ(null);
        C327350Cle c327350Cle = this.LJIIJJI;
        if (c327350Cle != null) {
            FrameLayout frameLayout = c327350Cle.LJ;
            if (frameLayout != null && frameLayout.getChildCount() > 0) {
                childAt = frameLayout.getChildAt(0);
            }
            if ((childAt instanceof ECDraweeView) && (genericDraweeView = (GenericDraweeView) childAt) != null) {
                if (z) {
                    str = c327350Cle.LJI;
                } else {
                    str = c327350Cle.LJFF;
                }
                if (str != null) {
                    ImageHelper.LJ(genericDraweeView, str, null, null, null, 120);
                }
            }
        }
    }

    public final void LIZ(TopNavVO topNavVO) {
        ISlice topSlice;
        boolean zIsCollected;
        if (topNavVO != null) {
            if (this.LJFF == null) {
                this.LIZ.yl1(new ALambdaS891S0100000_7(this, 182));
            }
            this.LJFF = topNavVO;
        }
        if (!this.LJIIL) {
            Map<String, Object> map = this.LJ;
            CommonMeta commonMetaBl1 = this.LIZ.bl1();
            if (commonMetaBl1 != null) {
                zIsCollected = commonMetaBl1.isCollected();
            } else {
                zIsCollected = false;
            }
            map.put("collected", Boolean.valueOf(zIsCollected));
        }
        C325960CjP c325960CjP = this.LIZIZ;
        if (c325960CjP != null) {
            TopNavVO topNavVO2 = this.LJFF;
            if (topNavVO2 != null) {
                topSlice = topNavVO2.getTopSlice();
            } else {
                topSlice = null;
            }
            c325960CjP.LIZ(topSlice, this.LJ);
        }
    }

    @Override // X.InterfaceC327940Cmb
    public final void LJI(View view) {
        Map<String, Object> data;
        Object next;
        Object obj;
        IAction iActionAsSlcAction;
        SlcContext slcContext;
        ISlice topSlice;
        Intrinsics.checkNotNullParameter(view, "view");
        SlcContext slcContext2 = this.LIZJ;
        TopNavVO topNavVO = this.LJFF;
        if (topNavVO != null && (topSlice = topNavVO.getTopSlice()) != null) {
            data = topSlice.getData();
        } else {
            data = null;
        }
        C0CWV c0cwv = new C0CWV(slcContext2, data);
        List listLIZ = C327440Cln.LIZ(data);
        if (listLIZ != null) {
            Iterator it = listLIZ.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    Object obj2 = ((Map) next).get("btn_id");
                    if (!(obj2 instanceof String)) {
                        obj2 = null;
                    }
                    if (Intrinsics.areEqual(obj2, "share_btn")) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            Map map = (Map) next;
            if (map != null && (obj = map.get("click_action")) != null && (iActionAsSlcAction = IActionKt.asSlcAction(obj)) != null && (slcContext = c0cwv.LIZ) != null) {
                SlcBaseViewHolderKt.handleAction(slcContext, null, iActionAsSlcAction, view, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("location", "gallery")));
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x007b  */
    @Override // X.InterfaceC327940Cmb
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIL(int r7) {
        /*
            r6 = this;
            com.bytedance.android.shopping.anchorv4.topnav.TopNavVO r0 = r6.LJFF
            r4 = 0
            if (r0 == 0) goto L18
            com.bytedance.android.ecom.arch.slice.ISlice r0 = r0.getTopSlice()
            if (r0 == 0) goto L18
            java.lang.String r1 = r0.getSliceId()
        Lf:
            java.lang.String r0 = "supermarket_pop_top_nav"
            boolean r0 = android.text.TextUtils.equals(r1, r0)
            if (r0 != 0) goto L1a
            return
        L18:
            r1 = r4
            goto Lf
        L1a:
            com.bytedance.android.shopping.anchorv4.topnav.TopNavVO r0 = r6.LJFF
            r3 = 0
            java.lang.String r5 = "cart_num"
            if (r0 == 0) goto L47
            com.bytedance.android.ecom.arch.slice.ISlice r0 = r0.getTopSlice()
            if (r0 == 0) goto L47
            java.util.Map r0 = r0.getData()
            if (r0 == 0) goto L47
            java.lang.Object r0 = r0.get(r5)
            if (r0 == 0) goto L47
            java.lang.String r0 = r0.toString()
            if (r0 == 0) goto L47
            java.lang.Double r0 = kotlin.text.StringsKt.toDoubleOrNull(r0)
            if (r0 == 0) goto L47
            double r1 = r0.doubleValue()
            int r0 = (int) r1
        L44:
            if (r7 != r0) goto L49
            return
        L47:
            r0 = 0
            goto L44
        L49:
            java.util.LinkedHashMap r2 = new java.util.LinkedHashMap
            r2.<init>()
            if (r0 != 0) goto L75
            if (r7 <= 0) goto L7b
            r1 = 1
        L53:
            java.lang.Integer r0 = java.lang.Integer.valueOf(r7)
            r2.put(r5, r0)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            java.lang.String r0 = "animation_type"
            r2.put(r0, r1)
            com.bytedance.android.shopping.anchorv4.topnav.TopNavVO r0 = r6.LJFF
            if (r0 == 0) goto L71
            com.bytedance.android.ecom.arch.slice.ISlice r1 = r0.getTopSlice()
            if (r1 == 0) goto L71
            r0 = 1
            r1.updateData(r2, r3, r0)
        L71:
            r6.LIZ(r4)
            return
        L75:
            if (r0 <= 0) goto L7b
            if (r7 != 0) goto L7b
            r1 = 2
            goto L53
        L7b:
            r1 = 0
            goto L53
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.anchorv4.topnav.AnchorV4TopNavComponent.LJIIL(int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0051 A[PHI: r5
      0x0051: PHI (r5v1 float) = (r5v0 float), (r5v2 float) binds: [B:21:0x0049, B:23:0x004f] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIILJJIL(float r7) {
        /*
            r6 = this;
            java.lang.Float r0 = java.lang.Float.valueOf(r7)
            r6.LJI = r0
            com.bytedance.android.shopping.anchorv4.topnav.TopNavVO r0 = r6.LJFF
            r4 = 0
            if (r0 == 0) goto L61
            com.bytedance.android.shopping.anchorv4.topnav.Config r0 = r0.getConfig()
            if (r0 == 0) goto L61
            java.util.List r0 = r0.getTransitionNodes()
        L15:
            r6.LJIIZILJ(r7, r0)
            X.0CjP r1 = r6.LIZIZ
            r5 = 0
            if (r1 == 0) goto L25
            int r0 = (r7 > r5 ? 1 : (r7 == r5 ? 0 : -1))
            if (r0 != 0) goto L5f
            r0 = 1
        L22:
            r1.setDisableTouchEvent(r0)
        L25:
            float r3 = LIZIZ(r7)
            java.util.Map<java.lang.String, java.lang.Object> r0 = r6.LJ
            java.lang.String r2 = "trans_fraction"
            java.lang.Object r1 = r0.get(r2)
            boolean r0 = r1 instanceof java.lang.Float
            if (r0 == 0) goto L5d
            java.lang.Float r1 = (java.lang.Float) r1
            if (r1 == 0) goto L5d
            float r0 = r1.floatValue()
        L3d:
            float r0 = LIZIZ(r0)
            int r0 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r0 == 0) goto L5c
            java.util.Map<java.lang.String, java.lang.Object> r1 = r6.LJ
            int r0 = (r7 > r5 ? 1 : (r7 == r5 ? 0 : -1))
            if (r0 <= 0) goto L51
            r5 = 1065353216(0x3f800000, float:1.0)
            int r0 = (r7 > r5 ? 1 : (r7 == r5 ? 0 : -1))
            if (r0 < 0) goto L52
        L51:
            r7 = r5
        L52:
            java.lang.Float r0 = java.lang.Float.valueOf(r7)
            r1.put(r2, r0)
            r6.LIZ(r4)
        L5c:
            return
        L5d:
            r0 = 0
            goto L3d
        L5f:
            r0 = 0
            goto L22
        L61:
            r0 = r4
            goto L15
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.anchorv4.topnav.AnchorV4TopNavComponent.LJIILJJIL(float):void");
    }

    public final void LJIIZILJ(float f, List list) {
        View viewLIZIZ;
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                TransitionNode transitionNode = (TransitionNode) it.next();
                C325960CjP c325960CjP = this.LIZIZ;
                if (c325960CjP != null && (viewLIZIZ = c325960CjP.LIZIZ(transitionNode.getSliceKey())) != null) {
                    float start = 0.0f;
                    if (transitionNode.getEnd() - transitionNode.getStart() <= 0.0f) {
                        start = f;
                    } else if (f >= transitionNode.getStart()) {
                        if (f > transitionNode.getEnd()) {
                            start = 1.0f;
                        } else {
                            start = (f - transitionNode.getStart()) / (transitionNode.getEnd() - transitionNode.getStart());
                        }
                    }
                    if (transitionNode.getReverse()) {
                        viewLIZIZ.setAlpha(1 - start);
                    } else {
                        viewLIZIZ.setAlpha(start);
                    }
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0092  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIILLIIL(java.lang.String r10, boolean r11) {
        /*
            Method dump skipped, instructions count: 242
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.anchorv4.topnav.AnchorV4TopNavComponent.LJIILLIIL(java.lang.String, boolean):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:68:0x0141  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIILIIL(float r10, int r11) {
        /*
            Method dump skipped, instructions count: 323
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.anchorv4.topnav.AnchorV4TopNavComponent.LJIILIIL(float, int):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v26, types: [X.0Cld] */
    public AnchorV4TopNavComponent(AnchorV4VM anchorV4VM, C325960CjP c325960CjP, SlcContext slcContext, InterfaceC327280ClX interfaceC327280ClX) {
        Intrinsics.checkNotNullParameter(anchorV4VM, "anchorV4VM");
        this.LIZ = anchorV4VM;
        this.LIZIZ = c325960CjP;
        this.LIZJ = slcContext;
        this.LIZLLL = interfaceC327280ClX;
        ComponentIDs componentIDs = ComponentIDs.HEAD_SLIDES;
        Pair[] pairArr = new Pair[9];
        Boolean bool = Boolean.FALSE;
        pairArr[0] = TuplesKt.to("collapsed", bool);
        pairArr[1] = TuplesKt.to("current_group_id", componentIDs);
        pairArr[2] = TuplesKt.to("current_tab_index", 0);
        pairArr[3] = TuplesKt.to("closed_sku", bool);
        pairArr[4] = TuplesKt.to("collected", bool);
        pairArr[5] = TuplesKt.to("is_android", Boolean.TRUE);
        pairArr[6] = TuplesKt.to("tab_visible", bool);
        boolean z = anchorV4VM.sl1().LIZ;
        Float fValueOf = Float.valueOf(0.0f);
        pairArr[7] = TuplesKt.to("trans_fraction", Float.valueOf(z ? 1.0f : 0.0f));
        pairArr[8] = TuplesKt.to("scroll_fraction", fValueOf);
        this.LJ = MapsKt__MapsKt.mutableMapOf(pairArr);
        anchorV4VM.P1 = this;
        if (!anchorV4VM.sl1().LIZ) {
            this.LJI = fValueOf;
        }
        if (c325960CjP != 0) {
            c325960CjP.LIZJ(slcContext, new InterfaceC325990CjS() { // from class: X.0Cld
                @Override // X.InterfaceC325990CjS
                public final void LIZ() {
                    AnchorV4TopNavComponent anchorV4TopNavComponent = this.LIZ;
                    Float f = anchorV4TopNavComponent.LJI;
                    if (f != null) {
                        anchorV4TopNavComponent.LJIILJJIL(f.floatValue());
                    }
                    AnchorV4TopNavComponent anchorV4TopNavComponent2 = this.LIZ;
                    anchorV4TopNavComponent2.LJIILIIL(anchorV4TopNavComponent2.LJII, anchorV4TopNavComponent2.LJIIIIZZ);
                    C337150D3m c337150D3m = C337140D3l.LIZ;
                    if (C337140D3l.LIZIZ.LJFF()) {
                        PdpTaskManager pdpTaskManager = this.LIZ.LIZ.P2;
                        final AnchorV4TopNavComponent anchorV4TopNavComponent3 = this.LIZ;
                        C0D3Q c0d3q = new C0D3Q() { // from class: X.0Clm
                            @Override // X.C0D3Q
                            public final void LIZLLL() {
                                anchorV4TopNavComponent3.LJIILL();
                            }

                            {
                                super(3);
                            }
                        };
                        TransmitHandler transmitHandler = PdpTaskManager.LJIIJ;
                        pdpTaskManager.LJII(c0d3q, false);
                        return;
                    }
                    this.LIZ.LJIILL();
                }
            });
        }
    }
}
