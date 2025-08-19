package com.ss.android.ugc.aweme.tools.infini.nativetext;

import X.AbstractC2274651Dts;
import X.AbstractC767230TwU;
import X.C05XZ;
import X.C0T61;
import X.C0U93;
import X.C1373290ljQ;
import X.C1373420ljd;
import X.C1410105Xc;
import X.C1EHI;
import X.C680150QfK;
import X.C680170QfM;
import X.C736770SoS;
import X.C738390Sr4;
import X.C738400Sr5;
import X.C739720StD;
import X.C739740StF;
import X.C744300T1l;
import X.C761400Tn5;
import X.C768780Tyz;
import X.InterfaceC429780GmT;
import X.InterfaceC730710Seg;
import X.InterfaceC732660Shp;
import X.InterfaceC739710StC;
import X.InterfaceC739780StJ;
import X.InterfaceC741680SwN;
import X.InterfaceC767530Twy;
import Y.AObjectS287S0100000_17;
import android.view.SurfaceView;
import android.view.ViewGroup;
import androidx.core.view.ViewCompat;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.editSticker.text.view.TextStickerEditText;
import com.ss.android.ugc.aweme.nativetext.BaseNativeTextInputScene;
import com.ss.android.ugc.aweme.nativetext.BaseNativeTextInputUIComponent;
import com.ss.android.ugc.aweme.nativetext.NativeStylePanelTab;
import com.ss.android.ugc.aweme.nativetext.NativeTextContentData;
import com.ss.android.ugc.aweme.services.composer.track.TrackingContext;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditContextModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniNativeTextData;
import com.ss.android.ugc.aweme.tools.infini.core.container.UIAreaManagerReason;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindow;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.aweme.tools.infini.text.util.TextMobUtilKt;
import com.ss.android.ugc.gamora.editor.v2.sticker.core.EditStickerAdaptApi;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS315S0000000_17;
import kotlin.jvm.internal.AFLambdaS373S0000000_17;
import kotlin.jvm.internal.ALambdaS27S0010000_17;
import kotlin.jvm.internal.ALambdaS32S0001000_17;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes10.dex */
public final class EditTextInputUIComponent extends BaseNativeTextInputUIComponent<InterfaceC739780StJ, C1EHI> implements InterfaceC739780StJ {
    public static final Long[] A;
    public static final C05XZ x;
    public static final /* synthetic */ KProperty<Object>[] y;
    public static final Long[] z;
    public final AbstractC2274651Dts k;
    public final int l;

    /* renamed from: m, reason: collision with root package name */
    public final C680150QfK f13436m;
    public final C680150QfK n;
    public final C680150QfK o;
    public final C680150QfK p;
    public final C680150QfK q;
    public final C680150QfK r;
    public InfiniNativeTextData s;

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f13437t;
    public final Lazy u;
    public final Function0<C1EHI> v;
    public boolean w;

    @Override // com.ss.android.ugc.aweme.nativetext.BaseNativeTextInputUIComponent
    public final void Q0() {
    }

    @Override // com.ss.android.ugc.aweme.nativetext.BaseNativeTextInputUIComponent
    public final void d1() {
    }

    @Override // com.ss.android.ugc.aweme.nativetext.BaseNativeTextInputUIComponent
    public final void g1() {
    }

    @Override // com.ss.android.ugc.aweme.nativetext.BaseNativeTextInputUIComponent
    public final String getContentType() {
        return "native_text";
    }

    @Override // com.ss.android.ugc.aweme.nativetext.BaseNativeTextInputUIComponent
    public final String getEnterFrom() {
        return "rich_text_editor_page";
    }

    @Override // com.ss.android.ugc.aweme.nativetext.BaseNativeTextInputUIComponent
    public final String n1() {
        return "EditTextInputUIComponent";
    }

    @Override // com.ss.android.ugc.aweme.nativetext.BaseNativeTextInputUIComponent
    public final int D0() {
        return this.l;
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C1EHI> getSceneActions() {
        return this.v;
    }

    @Override // com.ss.android.ugc.aweme.nativetext.BaseNativeTextInputUIComponent
    public final NativeStylePanelTab h1() {
        return NativeStylePanelTab.KEYBOARD;
    }

    @Override // com.ss.android.ugc.aweme.nativetext.BaseNativeTextInputUIComponent
    public final AbstractC2274651Dts x0() {
        return this.k;
    }

    @Override // com.ss.android.ugc.aweme.nativetext.BaseNativeTextInputUIComponent
    public final TrackingContext B0() {
        return C0T61.LIZJ(getCreationData());
    }

    @Override // com.ss.android.ugc.aweme.nativetext.BaseNativeTextInputUIComponent
    public final int E0() {
        return p1().fV0();
    }

    @Override // com.ss.android.ugc.aweme.nativetext.BaseNativeTextInputUIComponent
    public final int F0() {
        return p1().VQ();
    }

    @Override // com.ss.android.ugc.aweme.nativetext.BaseNativeTextInputUIComponent
    public final int T0() {
        if (s1()) {
            return R.drawable.__res_0x7f080dbd;
        }
        return R.drawable.__res_0x7f085f4e;
    }

    public final CreationData getCreationData() {
        return (CreationData) this.p.getValue(this, y[3]);
    }

    public final InterfaceC739710StC p1() {
        return (InterfaceC739710StC) this.f13436m.getValue(this, y[0]);
    }

    public final InfiniWindowsPreviewApi q1() {
        return (InfiniWindowsPreviewApi) this.n.getValue(this, y[1]);
    }

    @Override // com.ss.android.ugc.aweme.nativetext.BaseNativeTextInputUIComponent
    public final C738400Sr5 u0() {
        return C738390Sr4.LIZLLL(getCreationData());
    }

    @Override // com.ss.android.ugc.aweme.nativetext.BaseNativeTextInputUIComponent
    public final BaseNativeTextInputScene<C1EHI> z0() {
        return (BaseNativeTextInputScene) this.u.getValue();
    }

    @Override // com.ss.android.ugc.aweme.nativetext.BaseNativeTextInputUIComponent
    public final String A0() {
        String shootWay;
        EditReportModel editReportModel = getCreationData().getEditReportModel();
        if (editReportModel == null || (shootWay = editReportModel.getShootWay()) == null) {
            return "";
        }
        return shootWay;
    }

    @Override // com.ss.android.ugc.aweme.nativetext.BaseNativeTextInputUIComponent
    public final int U0() {
        Integer numBR0;
        if (!s1() && (numBR0 = p1().bR0()) != null) {
            return numBR0.intValue();
        }
        return 1;
    }

    @Override // com.ss.android.ugc.aweme.nativetext.BaseNativeTextInputUIComponent
    public final int V0() {
        Integer numIj;
        if (!s1() && (numIj = p1().Ij()) != null) {
            return numIj.intValue();
        }
        return -197380;
    }

    @Override // com.ss.android.ugc.aweme.nativetext.BaseNativeTextInputUIComponent
    public final TextStickerEditText.FillMode W0() {
        if (s1()) {
            return BaseNativeTextInputScene.w;
        }
        TextStickerEditText.FillMode fillModeA40 = p1().a40();
        if (fillModeA40 != null) {
            return fillModeA40;
        }
        return BaseNativeTextInputScene.w;
    }

    @Override // com.ss.android.ugc.aweme.nativetext.BaseNativeTextInputUIComponent
    public final float X0() {
        Float fQj1;
        if (!s1() && (fQj1 = p1().Qj1()) != null) {
            return fQj1.floatValue();
        }
        return 28.0f;
    }

    @Override // com.ss.android.ugc.aweme.nativetext.BaseNativeTextInputUIComponent
    public final String Z0() {
        String strD70;
        if (s1() || (strD70 = p1().d70()) == null) {
            return "default";
        }
        return strD70;
    }

    @Override // com.ss.android.ugc.aweme.nativetext.BaseNativeTextInputUIComponent
    public final String a1() {
        List<String> contentOfEachLine;
        NativeTextContentData nativeTextContentDataOy = p1().Oy();
        if (nativeTextContentDataOy != null) {
            contentOfEachLine = nativeTextContentDataOy.getContentOfEachLine();
        } else {
            contentOfEachLine = null;
        }
        return C744300T1l.LJIIZILJ(contentOfEachLine);
    }

    @Override // com.ss.android.ugc.aweme.nativetext.BaseNativeTextInputUIComponent
    public final int b1() {
        if (s1()) {
            return ViewCompat.MEASURED_STATE_MASK;
        }
        return p1().fW0();
    }

    @Override // com.ss.android.ugc.aweme.nativetext.BaseNativeTextInputUIComponent
    public final String getContentSource() {
        String contentSource;
        EditReportModel editReportModel = getCreationData().getEditReportModel();
        if (editReportModel == null || (contentSource = editReportModel.getContentSource()) == null) {
            return "";
        }
        return contentSource;
    }

    @Override // com.ss.android.ugc.aweme.nativetext.BaseNativeTextInputUIComponent
    public final List<NativeStylePanelTab> i1() {
        return CollectionsKt__CollectionsKt.listOf((Object[]) new NativeStylePanelTab[]{NativeStylePanelTab.KEYBOARD, NativeStylePanelTab.FONT, NativeStylePanelTab.STYLE});
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.nativetext.BaseNativeTextInputUIComponent
    public final int k1() {
        C736770SoS c736770SoS = (C736770SoS) q1().f9().getValue();
        if (c736770SoS != null) {
            return c736770SoS.LIZLLL;
        }
        return 0;
    }

    public final boolean s1() {
        InfiniNativeTextData nativeTextData = q1().r5().getData().getNativeTextData();
        if (nativeTextData != null) {
            return nativeTextData.isUsingTemplate();
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.nativetext.BaseNativeTextInputUIComponent
    public final String t0() {
        String creationId;
        EditContextModel editContextModel = getCreationData().getEditContextModel();
        if (editContextModel == null || (creationId = editContextModel.getCreationId()) == null) {
            return "";
        }
        return creationId;
    }

    @Override // com.ss.android.ugc.aweme.nativetext.BaseNativeTextInputUIComponent
    public final void I0() {
        C0U93 c0u93LIZLLL;
        this.s = null;
        C680150QfK c680150QfK = this.o;
        KProperty<?>[] kPropertyArr = y;
        InterfaceC767530Twy interfaceC767530Twy = (InterfaceC767530Twy) c680150QfK.getValue(this, kPropertyArr[2]);
        if (interfaceC767530Twy != null && (c0u93LIZLLL = C768780Tyz.LIZLLL(interfaceC767530Twy)) != null) {
            c0u93LIZLLL.LJFF(C1373420ljd.LIZ, UIAreaManagerReason.NATIVE_TEXT_INPUT);
        }
        setState(AFLambdaS373S0000000_17.get$arr$(233));
        o1(false);
        this.g = true;
        ((InterfaceC429780GmT) this.q.getValue(this, kPropertyArr[4])).zo0().LIZJ((C739740StF) this.f13437t.getValue());
        super.I0();
    }

    @Override // com.ss.android.ugc.aweme.nativetext.BaseNativeTextInputUIComponent
    public final int c1() {
        Object next;
        SurfaceView surfaceView;
        int i;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        InterfaceC741680SwN interfaceC741680SwNR5 = q1().r5();
        Iterator<T> it = q1().Ky().iterator();
        do {
            next = null;
            if (!it.hasNext()) {
                break;
            }
            next = it.next();
        } while (!Intrinsics.areEqual(((AbstractC767230TwU) next).k, interfaceC741680SwNR5));
        InfiniWindow infiniWindow = (InfiniWindow) next;
        if (infiniWindow == null || (surfaceView = infiniWindow.p) == null) {
            return 0;
        }
        ViewGroup.LayoutParams layoutParams = surfaceView.getLayoutParams();
        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
            i = marginLayoutParams.leftMargin;
        } else {
            i = 0;
        }
        return Math.max(i, 0);
    }

    @Override // com.ss.android.ugc.aweme.nativetext.BaseNativeTextInputUIComponent, com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
        C761400Tn5.LIZ.observe(this, new C1410105Xc(new ALambdaS901S0100000_17(this, 620)));
        p1().jn0().observe(this, new AObjectS287S0100000_17(this, 115));
        p1().WW().observe(this, new AObjectS287S0100000_17(this, 116));
        p1().Kh0().observe(this, new AObjectS287S0100000_17(this, 117));
        p1().pw().observe(this, new AObjectS287S0100000_17(this, 118));
        p1().tR0().observe(this, new AObjectS287S0100000_17(this, 119));
    }

    @Override // com.ss.android.ugc.aweme.nativetext.BaseNativeTextInputUIComponent
    public final void O0() {
        InfiniNativeTextData infiniNativeTextDataCopy;
        C0U93 c0u93LIZLLL;
        super.O0();
        C680150QfK c680150QfK = this.q;
        KProperty<?>[] kPropertyArr = y;
        ((InterfaceC429780GmT) c680150QfK.getValue(this, kPropertyArr[4])).zo0().LIZIZ((C739740StF) this.f13437t.getValue());
        ((InterfaceC730710Seg) this.r.getValue(this, kPropertyArr[5])).hf0().waitWhenReady(InterfaceC732660Shp.class, AFLambdaS373S0000000_17.get$arr$(234));
        InterfaceC767530Twy interfaceC767530Twy = (InterfaceC767530Twy) this.o.getValue(this, kPropertyArr[2]);
        if (interfaceC767530Twy != null && (c0u93LIZLLL = C768780Tyz.LIZLLL(interfaceC767530Twy)) != null) {
            c0u93LIZLLL.LJFF(C1373290ljQ.LIZ, UIAreaManagerReason.NATIVE_TEXT_INPUT);
        }
        InfiniNativeTextData infiniNativeTextDataR10 = p1().R10();
        if (infiniNativeTextDataR10 != null) {
            infiniNativeTextDataCopy = infiniNativeTextDataR10.copy(infiniNativeTextDataR10.textContent, infiniNativeTextDataR10.uuid, infiniNativeTextDataR10.templateItem, infiniNativeTextDataR10.fontSize, infiniNativeTextDataR10.fontType, infiniNativeTextDataR10.fontColor, infiniNativeTextDataR10.fontBgColor, infiniNativeTextDataR10.backgroundColor, infiniNativeTextDataR10.fontMode, infiniNativeTextDataR10.fontAlignType, infiniNativeTextDataR10.tempCoverPathWithNoTemplate, infiniNativeTextDataR10.publishInteractStruct);
        } else {
            infiniNativeTextDataCopy = null;
        }
        this.s = infiniNativeTextDataCopy;
        o1(true);
        TextMobUtilKt.LIZIZ(getCreationData(), t1(NativeStylePanelTab.KEYBOARD), false);
        setState(new ALambdaS32S0001000_17(c1(), 12));
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [X.05XZ] */
    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(EditTextInputUIComponent.class, "nativeTextEditApi", "getNativeTextEditApi()Lcom/ss/android/ugc/aweme/tools/infini/nativetext/NativeTextEditApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(EditTextInputUIComponent.class, "previewApi", "getPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(EditTextInputUIComponent.class, "uiAreaManager", "getUiAreaManager()Lcom/ss/android/ugc/aweme/tools/infini/core/container/UIAreaManagerApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(EditTextInputUIComponent.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(EditTextInputUIComponent.class, "activityEventApi", "getActivityEventApi()Lcom/ss/android/ugc/aweme/tools/infini/core/eventdispatch/ActivityEventApi;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(EditTextInputUIComponent.class, "editStickerApi", "getEditStickerApi()Lcom/ss/android/ugc/gamora/editor/v2/sticker/core/EditStickerAdaptApi;", 0);
        Reflection.property1(propertyReference1Impl6);
        y = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6};
        x = new Object() { // from class: X.05XZ
        };
        z = new Long[]{4279571733L, 4286874784L, 4288516260L, 4286941823L, 4292327809L, 4289706673L, 4292072629L, 4292601555L, 4292135911L, 4293447891L, 4293642942L, 4293386452L, 4293848550L, 4284966768L, 4291875800L, 4294967295L};
        A = new Long[]{4294769916L, 4294704124L, 4294835709L, 4294901501L, 4294967038L, 4294901502L, 4284506702L, 4284639581L, 4284373098L, 4285160285L, 4285421649L, 4285163102L, 4285295718L, 4294638331L, 4281216558L, 4281545523L};
    }

    @Override // com.ss.android.ugc.aweme.nativetext.BaseNativeTextInputUIComponent, X.InterfaceC740680Sul
    public final void LJII(int i) {
        super.LJII(i);
        setState(AFLambdaS373S0000000_17.get$arr$(230));
    }

    @Override // com.ss.android.ugc.aweme.nativetext.BaseNativeTextInputUIComponent
    public final void N0(float f) {
        if (s1()) {
            super.N0(f);
        }
    }

    public static String t1(NativeStylePanelTab nativeStylePanelTab) {
        int i = C739720StD.LIZ[nativeStylePanelTab.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    return "change_text_font_tab";
                }
                throw new NoWhenBranchMatchedException();
            }
            return "change_text_style_tab";
        }
        return "change_text_keyboard_tab";
    }

    @Override // com.ss.android.ugc.aweme.nativetext.BaseNativeTextInputUIComponent, X.InterfaceC740690Sum
    public final void LJIIJJI(int i) {
        super.LJIIJJI(i);
        if (getState().LIZLLL) {
            setState(AFLambdaS373S0000000_17.get$arr$(230));
        }
    }

    @Override // com.ss.android.ugc.aweme.nativetext.BaseNativeTextInputUIComponent, X.InterfaceC740680Sul
    public final void onKeyboardShow(int i) {
        super.onKeyboardShow(i);
        if (!s1()) {
            setState(AFLambdaS373S0000000_17.get$arr$(230));
            setState(new ALambdaS901S0100000_17(this, 625));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EditTextInputUIComponent(ObjectContainer diContainer, AbstractC2274651Dts parentScene) {
        super(diContainer);
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        this.k = parentScene;
        this.l = R.id.i2m;
        this.f13436m = C680170QfM.LIZ(this.a, InterfaceC739710StC.class);
        this.n = C680170QfM.LIZ(this.a, InfiniWindowsPreviewApi.class);
        this.o = C680170QfM.LIZ(this.a, InterfaceC767530Twy.class);
        this.p = C680170QfM.LIZ(this.a, CreationData.class);
        this.q = C680170QfM.LIZ(this.a, InterfaceC429780GmT.class);
        this.r = C680170QfM.LIZ(this.a, EditStickerAdaptApi.class);
        this.f13437t = LazyKt__LazyJVMKt.lazy(AFLambdaS315S0000000_17.get$arr$(305));
        this.u = LazyKt__LazyJVMKt.lazy(AFLambdaS315S0000000_17.get$arr$(306));
        this.v = new ALambdaS848S0100000_17(this, 655);
    }

    @Override // com.ss.android.ugc.aweme.nativetext.BaseNativeTextInputUIComponent
    public final void P0(int i, int i2, int i3, CharSequence charSequence) {
        boolean z2;
        if (charSequence != null && !StringsKt__StringsKt.isBlank(charSequence)) {
            z2 = false;
        } else {
            z2 = true;
        }
        setState(new ALambdaS27S0010000_17(true ^ z2, 16));
        if (s1()) {
            super.P0(i, i2, i3, charSequence);
        } else {
            if (charSequence == null) {
                return;
            }
            setState(new ALambdaS901S0100000_17(charSequence, 627));
        }
    }
}
