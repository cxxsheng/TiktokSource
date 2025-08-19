package com.ss.android.ugc.aweme.tag.controller;

import X.AbstractC740430SuM;
import X.C1375690lnI;
import X.C1385200m2d;
import X.C2311471FTa;
import X.C2318551FiU;
import X.C676810QZw;
import X.C696830REw;
import X.C709940RmH;
import X.C719950S5u;
import X.C728380Sav;
import X.C728390Saw;
import X.C739590St0;
import X.C742760Sy7;
import X.C742870SyI;
import X.C743150Syk;
import X.InterfaceC716520Rwt;
import X.InterfaceC742690Sy0;
import android.app.Activity;
import android.content.Context;
import android.graphics.PointF;
import android.graphics.RectF;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.inputmethod.InputMethodManager;
import android.widget.FrameLayout;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.aweme.sticker.data.NormalTrackTimeStamp;
import com.ss.android.ugc.aweme.tag.widget.panel.TagStickerPanel;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class TagStickerController extends AbstractC740430SuM {
    public static final /* synthetic */ int C = 0;
    public final Lazy A;
    public boolean B;
    public final Context r;
    public final LifecycleOwner s;

    /* renamed from: t, reason: collision with root package name */
    public final VideoPublishEditModel f12886t;
    public final C743150Syk u;
    public InterfaceC716520Rwt v;
    public InterfaceC742690Sy0<C1385200m2d, C2318551FiU> w;
    public boolean x;
    public final Lazy y;
    public final HashMap<String, C2318551FiU> z;

    @Override // X.InterfaceC2308961FJj
    public final InteractStickerStruct LLD() {
        return LJIIIZ(19);
    }

    public final Integer LJIJI() {
        InterfaceC742690Sy0<C1385200m2d, C2318551FiU> interfaceC742690Sy0 = this.w;
        if (interfaceC742690Sy0 != null) {
            return Integer.valueOf(interfaceC742690Sy0.LJJJJLI());
        }
        return null;
    }

    public final TagStickerPanel LJIJJLI() {
        return (TagStickerPanel) this.y.getValue();
    }

    public final int LJIJJ() {
        List<C742870SyI> mStickerViewList = this.j;
        Intrinsics.checkNotNullExpressionValue(mStickerViewList, "mStickerViewList");
        Iterator<C742870SyI> it = mStickerViewList.iterator();
        int i = 0;
        while (it.hasNext()) {
            if (it.next() instanceof C742760Sy7) {
                i++;
            }
        }
        return i;
    }

    public final List<C742760Sy7> LJIL() {
        List<C742870SyI> list = this.j;
        Intrinsics.checkNotNullExpressionValue(list, "getStickerViewList(...)");
        List<C742760Sy7> list2 = CollectionsKt___CollectionsKt.toList(list);
        if (!(list2 instanceof List)) {
            return null;
        }
        return list2;
    }

    public final int LJIIZILJ() {
        List<C742870SyI> mStickerViewList = this.j;
        Intrinsics.checkNotNullExpressionValue(mStickerViewList, "mStickerViewList");
        Iterator it = ((ArrayList) mStickerViewList).iterator();
        int i = 1;
        while (it.hasNext()) {
            C742870SyI c742870SyI = (C742870SyI) it.next();
            if ((c742870SyI instanceof C742760Sy7) && Intrinsics.areEqual(c742870SyI.getInteractStickerStruct().imageIndex, LJIJI())) {
                i++;
            }
        }
        return i;
    }

    public final String LJIJ() {
        Integer numLJIJI;
        List<C719950S5u> value = ((C709940RmH) this.A.getValue()).a.getValue();
        if (C676810QZw.LIZ(value) || (numLJIJI = LJIJI()) == null) {
            return "";
        }
        int iIntValue = numLJIJI.intValue();
        Intrinsics.checkNotNull(value);
        if (iIntValue >= value.size()) {
            return "";
        }
        return value.get(iIntValue).LIZ;
    }

    public final void LJJ() {
        Object systemService = this.r.getSystemService("input_method");
        Intrinsics.checkNotNullExpressionValue(systemService, "getSystemService(...)");
        if (systemService instanceof InputMethodManager) {
            Context context = this.r;
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
            ((InputMethodManager) systemService).hideSoftInputFromWindow(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(((Activity) context).getWindow()).getWindowToken(), 0);
        }
    }

    public final void LJJI() {
        if (!this.B) {
            this.B = true;
            InterfaceC716520Rwt interfaceC716520Rwt = this.v;
            if (interfaceC716520Rwt != null) {
                interfaceC716520Rwt.tc(true, false, true);
            }
        }
        TagStickerPanel tagStickerPanelLJIJJLI = LJIJJLI();
        tagStickerPanelLJIJJLI.f12887m = true;
        tagStickerPanelLJIJJLI.a.LJJ();
        C2311471FTa c2311471FTa = tagStickerPanelLJIJJLI.g;
        if (c2311471FTa != null) {
            c2311471FTa.endTransition(new C696830REw());
        }
        C1375690lnI c1375690lnI = tagStickerPanelLJIJJLI.j;
        if (c1375690lnI != null) {
            c1375690lnI.LIZ(false);
        }
    }

    public final void LJJJJZ() {
        List<C742870SyI> mStickerViewList = this.j;
        Intrinsics.checkNotNullExpressionValue(mStickerViewList, "mStickerViewList");
        for (C742870SyI c742870SyI : mStickerViewList) {
            if (c742870SyI != null && c742870SyI.getParent() != null) {
                ViewParent parent = c742870SyI.getParent();
                Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.widget.FrameLayout");
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView((ViewGroup) parent, c742870SyI);
            }
        }
        ((ArrayList) this.j).clear();
    }

    @Override // X.AbstractC740430SuM
    public final C742870SyI LJIIJ(Context context) {
        return new C742760Sy7(context, this, this.f12886t);
    }

    public final boolean LJJIFFI(C742870SyI c742870SyI) {
        C742760Sy7 c742760Sy7;
        Integer numLJIJI = LJIJI();
        Integer position = null;
        if ((c742870SyI instanceof C742760Sy7) && (c742760Sy7 = (C742760Sy7) c742870SyI) != null) {
            position = c742760Sy7.getPosition();
        }
        return Intrinsics.areEqual(numLJIJI, position);
    }

    public final void LJJII(C2318551FiU resp) {
        Intrinsics.checkNotNullParameter(resp, "resp");
        String strLJIJ = LJIJ();
        if (!TextUtils.isEmpty(strLJIJ) && !resp.LIZ().isEmpty() && !this.z.containsKey(strLJIJ)) {
            this.z.put(strLJIJ, resp);
        }
    }

    public final void LJJIII(RectF rectF, boolean z) {
        Intrinsics.checkNotNullParameter(rectF, "rectF");
        LJJIJLIJ();
        InterfaceC742690Sy0<C1385200m2d, C2318551FiU> interfaceC742690Sy0 = this.w;
        View viewPf = null;
        if (interfaceC742690Sy0 != null && interfaceC742690Sy0.pf() != null) {
            InterfaceC742690Sy0<C1385200m2d, C2318551FiU> interfaceC742690Sy02 = this.w;
            if (interfaceC742690Sy02 != null) {
                viewPf = interfaceC742690Sy02.pf();
            }
            Intrinsics.checkNotNull(viewPf, "null cannot be cast to non-null type android.widget.FrameLayout");
            this.b = (FrameLayout) viewPf;
            Context mActivity = this.p;
            Intrinsics.checkNotNullExpressionValue(mActivity, "mActivity");
            this.l = new C728390Saw(mActivity, rectF, this.f);
            List<C742870SyI> mStickerViewList = this.j;
            Intrinsics.checkNotNullExpressionValue(mStickerViewList, "mStickerViewList");
            for (C742870SyI c742870SyI : mStickerViewList) {
                Intrinsics.checkNotNull(c742870SyI, "null cannot be cast to non-null type com.ss.android.ugc.aweme.tag.widget.tagView.TagStickerView");
                C728380Sav mBorderLineView = this.l;
                Intrinsics.checkNotNullExpressionValue(mBorderLineView, "mBorderLineView");
                ((C742760Sy7) c742870SyI).setBorderLine(mBorderLineView);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(this.b, this.l);
            this.b.addView(this.l);
        }
    }

    public final void LJJIIJ(C742870SyI view, InteractStickerStruct struct) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(struct, "struct");
        LinkedList linkedList = new LinkedList();
        NormalTrackTimeStamp normalTrackTimeStamp = new NormalTrackTimeStamp();
        C742760Sy7 c742760Sy7 = (C742760Sy7) view;
        PointF tagAnchorPoint = c742760Sy7.getTagAnchorPoint();
        PointF pointFLJJIIJZLJL = LJJIIJZLJL(new PointF(this.i.getContentView().getX() + tagAnchorPoint.x, this.i.getContentView().getY() + tagAnchorPoint.y), c742760Sy7);
        normalTrackTimeStamp.setX(pointFLJJIIJZLJL.x);
        normalTrackTimeStamp.setY(pointFLJJIIJZLJL.y);
        PointF pointFLJJIIJZLJL2 = LJJIIJZLJL(new PointF(c742760Sy7.getContentViewWidth(), c742760Sy7.getContentViewHeight()), c742760Sy7);
        normalTrackTimeStamp.setWidth(pointFLJJIIJZLJL2.x);
        normalTrackTimeStamp.setHeight(pointFLJJIIJZLJL2.y);
        linkedList.add(normalTrackTimeStamp);
        C739590St0.LIZLLL(struct, linkedList);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.graphics.PointF LJJIIJZLJL(android.graphics.PointF r8, X.C742760Sy7 r9) {
        /*
            r7 = this;
            java.lang.String r0 = "point"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            java.lang.String r0 = "view"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            android.graphics.PointF r5 = new android.graphics.PointF
            r5.<init>()
            X.0Sy0<X.0m2d, X.1FiU> r0 = r7.w
            if (r0 == 0) goto L40
            com.ss.android.ugc.aweme.graphics.ScaleRectF r6 = r0.c90()
            if (r6 == 0) goto L41
            float r4 = r6.width()
            float r3 = r6.height()
        L21:
            float r2 = r8.x
            r1 = 0
            if (r6 == 0) goto L3e
            float r0 = r6.left
        L28:
            float r2 = r2 - r0
            float r2 = r2 / r4
            float r0 = r8.y
            if (r6 == 0) goto L30
            float r1 = r6.top
        L30:
            float r0 = r0 - r1
            float r0 = r0 / r3
            float r1 = X.C0TRM.LJIIIZ(r2)
            float r0 = X.C0TRM.LJIIIZ(r0)
            r5.set(r1, r0)
            return r5
        L3e:
            r0 = 0
            goto L28
        L40:
            r6 = 0
        L41:
            android.content.Context r0 = r9.getContext()
            int r0 = X.C706770RhA.LJIIIZ(r0)
            float r4 = (float) r0
            android.content.Context r0 = r9.getContext()
            int r0 = X.C706770RhA.LJI(r0)
            float r3 = (float) r0
            goto L21
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tag.controller.TagStickerController.LJJIIJZLJL(android.graphics.PointF, X.0Sy7):android.graphics.PointF");
    }

    public TagStickerController(Context context, LifecycleOwner lifecycleOwner, VideoPublishEditModel mModel, C743150Syk config) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(mModel, "mModel");
        Intrinsics.checkNotNullParameter(config, "config");
        this.r = context;
        this.s = lifecycleOwner;
        this.f12886t = mModel;
        this.u = config;
        this.y = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 325));
        this.z = new HashMap<>();
        this.A = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 324));
        this.B = true;
    }
}
