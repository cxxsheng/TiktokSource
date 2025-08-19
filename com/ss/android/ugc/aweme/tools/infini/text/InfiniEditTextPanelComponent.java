package com.ss.android.ugc.aweme.tools.infini.text;

import X.AbstractC2274651Dts;
import X.AbstractC727430SYo;
import X.AbstractC734420Skf;
import X.AbstractC740720Sup;
import X.C098S;
import X.C0GR3;
import X.C0S0N;
import X.C0SPH;
import X.C0U8H;
import X.C0U8O;
import X.C1372400lhz;
import X.C1G59;
import X.C2274291DtI;
import X.C2325508x8;
import X.C238300pG;
import X.C433200Grz;
import X.C470660IQz;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C692300Qyv;
import X.C694510R5y;
import X.C731310Sfe;
import X.C731450Sfs;
import X.C731840SgV;
import X.C733280Sip;
import X.C733600SjL;
import X.C734480Skl;
import X.C734490Skm;
import X.C734500Skn;
import X.C734510Sko;
import X.C734520Skp;
import X.C734540Skr;
import X.C734550Sks;
import X.C737920SqJ;
import X.C738060SqX;
import X.C739640St5;
import X.C740510SuU;
import X.C740570Sua;
import X.C740600Sud;
import X.C740620Suf;
import X.C740730Suq;
import X.C740740Sur;
import X.C740800Sux;
import X.C740950SvC;
import X.C767190TwQ;
import X.InterfaceC1882870yzK;
import X.InterfaceC680210QfQ;
import X.InterfaceC727360SYh;
import X.InterfaceC729650Scy;
import X.InterfaceC730710Seg;
import X.InterfaceC731710SgI;
import X.InterfaceC733950Sju;
import X.InterfaceC734850SlM;
import X.InterfaceC737140Sp3;
import X.InterfaceC737250SpE;
import X.InterfaceC737490Spc;
import X.InterfaceC738050SqW;
import X.InterfaceC740660Suj;
import X.InterfaceC740850Sv2;
import X.InterfaceC772540UCb;
import android.content.Context;
import android.content.res.Resources;
import android.os.SystemClock;
import android.view.KeyEvent;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import bytekn.foundation.logger.Log;
import com.bytedance.als.ui.UISlotComponent;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.adveditor.ADVEditorExtKt;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoEditPageMobHelper;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.infini.sticker.ReadTextModel;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.sticker.ADVEditorTextStickerAbilityApi;
import com.ss.android.ugc.aweme.sticker.delegate.IEditPageEventsDelegate;
import com.ss.android.ugc.aweme.template.ExtensionKt;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.aweme.tools.infini.generictemplate.panel.GenericTemplateUIComponent;
import com.ss.android.ugc.aweme.tools.infini.gestures.InfiniGesturesApi;
import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import com.ss.android.ugc.gamora.editor.effectsticker.ab.GenericEffectPanelSupportTemplateEdit;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import com.ss.android.ugc.tools.sticker.manager.BaseSticker;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS315S0000000_17;
import kotlin.jvm.internal.ALambdaS13S0300100_17;
import kotlin.jvm.internal.ALambdaS542S0200000_17;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes10.dex */
public final class InfiniEditTextPanelComponent extends UISlotComponent<InterfaceC727360SYh, C740510SuU, C740800Sux, C470660IQz> implements InterfaceC680210QfQ, InterfaceC727360SYh, InterfaceC1882870yzK {
    public static final /* synthetic */ KProperty<Object>[] G;
    public final C692300Qyv<Boolean> A;
    public final C694510R5y<AbstractC727430SYo> B;
    public final C692300Qyv<Boolean> C;
    public boolean D;
    public InterfaceC734850SlM E;
    public C731310Sfe F;
    public final AbstractC2274651Dts a;
    public final ObjectContainer b;
    public final C680150QfK c;
    public final C680160QfL d;
    public final C680160QfL e;
    public final C680160QfL f;
    public final C738060SqX g;
    public final C680150QfK h;
    public final C680160QfL i;
    public final C680160QfL j;
    public final C680160QfL k;
    public final C680160QfL l;

    /* renamed from: m, reason: collision with root package name */
    public final MutableLiveData<Boolean> f13535m;
    public final C680160QfL n;
    public final C680160QfL o;
    public final C740570Sua p;
    public final C680160QfL q;
    public AbstractC740720Sup r;
    public final Lazy s;

    /* renamed from: t, reason: collision with root package name */
    public final C740620Suf f13536t;
    public final Lazy u;
    public final Function0<C740510SuU> v;
    public final Function0<C740800Sux> w;
    public final Function0<C470660IQz> x;
    public final MutableLiveData<InterfaceC738050SqW> y;
    public final C694510R5y<C740600Sud> z;

    @Override // X.InterfaceC727360SYh
    public final void Hv(InterfaceC738050SqW interfaceC738050SqW) {
    }

    @Override // X.InterfaceC727360SYh
    public final void P91(C737920SqJ params) {
        Intrinsics.checkNotNullParameter(params, "params");
    }

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return "InfiniEditTextPanelComponent";
    }

    @Override // X.InterfaceC727360SYh
    public final void lK(boolean z) {
    }

    @Override // X.InterfaceC727360SYh
    public final void o51() {
    }

    @Override // X.InterfaceC727360SYh
    public final C694510R5y Ic0() {
        return this.B;
    }

    @Override // X.InterfaceC727360SYh
    public final C692300Qyv df1() {
        return this.A;
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C740800Sux> getDefaultStates() {
        return this.w;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.b;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.EDIT_PAGE;
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C470660IQz> getSceneActions() {
        return this.x;
    }

    @Override // com.bytedance.als.ui.UISlotComponent
    public final Function0<C740510SuU> getSceneInstance() {
        return this.v;
    }

    @Override // X.InterfaceC727360SYh
    public final MutableLiveData zv() {
        return this.f13535m;
    }

    public final InterfaceC731710SgI A0() {
        return (InterfaceC731710SgI) this.j.getValue(this, G[6]);
    }

    public final InterfaceC740850Sv2 B0() {
        return (InterfaceC740850Sv2) this.o.getValue(this, G[10]);
    }

    public final InfiniWindowsPreviewApi D0() {
        return (InfiniWindowsPreviewApi) this.d.getValue(this, G[1]);
    }

    public final C740510SuU E0() {
        return (C740510SuU) this.s.getValue();
    }

    @Override // X.InterfaceC727360SYh
    public final boolean Uc() {
        return this.a.isShowing(E0());
    }

    public final CreationData getCreationData() {
        return (CreationData) this.h.getValue(this, G[4]);
    }

    public final IEditPageEventsDelegate jy() {
        return (IEditPageEventsDelegate) this.c.getValue(this, G[0]);
    }

    public final C0SPH s0() {
        return (C0SPH) this.k.getValue(this, G[7]);
    }

    public final InterfaceC730710Seg t0() {
        return (InterfaceC730710Seg) this.e.getValue(this, G[2]);
    }

    public final InterfaceC772540UCb u0() {
        return (InterfaceC772540UCb) this.n.getValue(this, G[9]);
    }

    public final GenericTemplateUIComponent x0() {
        return (GenericTemplateUIComponent) this.i.getValue(this, G[5]);
    }

    public final C0U8O z0() {
        return (C0U8O) this.p.getValue(this, G[11]);
    }

    @Override // X.InterfaceC727360SYh
    public final int kz0() {
        InfiniEditTextPanelBottomAreaComponent infiniEditTextPanelBottomAreaComponent = E0().f;
        if (infiniEditTextPanelBottomAreaComponent != null) {
            int i = C740950SvC.LIZ;
            return C740950SvC.LIZIZ(C2274291DtI.LJFF(infiniEditTextPanelBottomAreaComponent), infiniEditTextPanelBottomAreaComponent.i, true);
        }
        return 0;
    }

    @Override // com.bytedance.als.ui.UISlotComponent, com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
        InterfaceC740660Suj interfaceC740660Suj = (InterfaceC740660Suj) findReadyComponent(this, InterfaceC740660Suj.class);
        if (interfaceC740660Suj != null) {
            interfaceC740660Suj.Pp();
        }
    }

    @Override // com.bytedance.als.ui.UISlotComponent
    public final void hide() {
        LiveData<Function0<InterfaceC733950Sju>> liveDataCe;
        Function0<InterfaceC733950Sju> value;
        InterfaceC733950Sju interfaceC733950SjuInvoke;
        super.hide();
        this.A.LJFF(Boolean.FALSE);
        InterfaceC730710Seg interfaceC730710SegT0 = t0();
        if (interfaceC730710SegT0 != null && (liveDataCe = interfaceC730710SegT0.ce()) != null && (value = liveDataCe.getValue()) != null && (interfaceC733950SjuInvoke = value.invoke()) != null) {
            InterfaceC734850SlM interfaceC734850SlM = this.E;
            if (interfaceC734850SlM != null) {
                Intrinsics.checkNotNull(interfaceC734850SlM);
                interfaceC733950SjuInvoke.LJIILJJIL(interfaceC734850SlM);
            } else {
                interfaceC733950SjuInvoke.LJIILJJIL(C731450Sfs.LIZ);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.als.ui.UISlotComponent
    public final void show() {
        LiveData<Function0<InterfaceC733950Sju>> liveDataCe;
        Function0<InterfaceC733950Sju> value;
        InterfaceC733950Sju interfaceC733950SjuInvoke;
        float f;
        C694510R5y c694510R5yQ10;
        Pair pair;
        C731310Sfe c731310Sfe;
        super.show();
        this.A.LJFF(Boolean.TRUE);
        InterfaceC730710Seg interfaceC730710SegT0 = t0();
        if (interfaceC730710SegT0 != null && (liveDataCe = interfaceC730710SegT0.ce()) != null && (value = liveDataCe.getValue()) != null && (interfaceC733950SjuInvoke = value.invoke()) != null) {
            this.E = interfaceC733950SjuInvoke.LJJIFFI();
            C733280Sip c733280Sip = C733280Sip.LIZ;
            InfiniWindowsPreviewApi infiniWindowsPreviewApiD0 = D0();
            if (infiniWindowsPreviewApiD0 != null && (c694510R5yQ10 = infiniWindowsPreviewApiD0.Q10()) != null && (pair = (Pair) c694510R5yQ10.LIZLLL()) != null && (c731310Sfe = (C731310Sfe) pair.getSecond()) != null) {
                f = c731310Sfe.LIZLLL;
            } else {
                f = 1.0f;
            }
            C733280Sip.LIZJ = f;
            interfaceC733950SjuInvoke.LJIILJJIL(c733280Sip);
        }
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(InfiniEditTextPanelComponent.class, "eventsDelegate", "getEventsDelegate()Lcom/ss/android/ugc/aweme/sticker/delegate/IEditPageEventsDelegate;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(InfiniEditTextPanelComponent.class, "previewApi", "getPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(InfiniEditTextPanelComponent.class, "editStickerApi", "getEditStickerApi()Lcom/ss/android/ugc/gamora/editor/v2/sticker/core/EditStickerApiV2;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(InfiniEditTextPanelComponent.class, "gesturesApi", "getGesturesApi()Lcom/ss/android/ugc/aweme/tools/infini/gestures/InfiniGesturesApi;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(InfiniEditTextPanelComponent.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(InfiniEditTextPanelComponent.class, "genericTemplateUIComponent", "getGenericTemplateUIComponent()Lcom/ss/android/ugc/aweme/tools/infini/generictemplate/panel/GenericTemplateUIComponent;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(InfiniEditTextPanelComponent.class, "infiniImageTemplateApi", "getInfiniImageTemplateApi()Lcom/ss/android/ugc/aweme/tools/infini/imagetemplate/InfiniImageTemplateApi;", 0);
        Reflection.property1(propertyReference1Impl7);
        PropertyReference1Impl propertyReference1Impl8 = new PropertyReference1Impl(InfiniEditTextPanelComponent.class, "advanceEditorApi", "getAdvanceEditorApi()Lcom/ss/android/ugc/aweme/tools/infini/advanceeditor/InfiniAdvanceEditorApi;", 0);
        Reflection.property1(propertyReference1Impl8);
        PropertyReference1Impl propertyReference1Impl9 = new PropertyReference1Impl(InfiniEditTextPanelComponent.class, "openConfigApi", "getOpenConfigApi()Lcom/ss/android/ugc/aweme/tools/infini/core/config/InfiniOpenConfigApi;", 0);
        Reflection.property1(propertyReference1Impl9);
        PropertyReference1Impl propertyReference1Impl10 = new PropertyReference1Impl(InfiniEditTextPanelComponent.class, "genericTemplateEditApi", "getGenericTemplateEditApi()Lcom/ss/android/ugc/aweme/tools/infini/generictemplate/edit/GenericTemplateEditApi;", 0);
        Reflection.property1(propertyReference1Impl10);
        PropertyReference1Impl propertyReference1Impl11 = new PropertyReference1Impl(InfiniEditTextPanelComponent.class, "oneClickFilmPanelApi", "getOneClickFilmPanelApi()Lcom/ss/android/ugc/aweme/tools/infini/generictemplate/bigpanel/oneclickfilm/OneClickFilmPanelApi;", 0);
        Reflection.property1(propertyReference1Impl11);
        PropertyReference1Impl propertyReference1Impl12 = new PropertyReference1Impl(InfiniEditTextPanelComponent.class, "infiniGenericEffectApi", "getInfiniGenericEffectApi()Lcom/ss/android/ugc/aweme/tools/infini/effect/panel/InfiniGenericEffectApi;", 0);
        Reflection.property1(propertyReference1Impl12);
        PropertyReference1Impl propertyReference1Impl13 = new PropertyReference1Impl(InfiniEditTextPanelComponent.class, "infiniSlideGroupApi", "getInfiniSlideGroupApi()Lcom/ss/android/ugc/gamora/editor/effectsticker/InfiniSlideGroupApi;", 0);
        Reflection.property1(propertyReference1Impl13);
        PropertyReference1Impl propertyReference1Impl14 = new PropertyReference1Impl(InfiniEditTextPanelComponent.class, "readTextEffectApi", "getReadTextEffectApi()Lcom/ss/android/ugc/aweme/sticker/ReadTextEffectApi;", 0);
        Reflection.property1(propertyReference1Impl14);
        G = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7, propertyReference1Impl8, propertyReference1Impl9, propertyReference1Impl10, propertyReference1Impl11, propertyReference1Impl12, propertyReference1Impl13, propertyReference1Impl14};
    }

    @Override // X.InterfaceC727360SYh
    public final void e11(boolean z) {
        this.C.LJFF(Boolean.valueOf(z));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void F0(InterfaceC738050SqW interfaceC738050SqW) {
        Boolean bool;
        C692300Qyv c692300QyvY6;
        C692300Qyv c692300QyvY62;
        CreationData creationData = getCreationData();
        C0SPH c0sphS0 = s0();
        if (c0sphS0 != null && (c692300QyvY62 = c0sphS0.Y6()) != null) {
            bool = (Boolean) c692300QyvY62.getValue();
        } else {
            bool = null;
        }
        if (C739640St5.LIZ(creationData, C098S.LIZIZ(bool)) && D0() != null && this.g.LIZLLL() > 0) {
            C0SPH c0sphS02 = s0();
            if (c0sphS02 == null || (c692300QyvY6 = c0sphS02.Y6()) == null || !Intrinsics.areEqual(c692300QyvY6.getValue(), Boolean.TRUE)) {
                int i = C740950SvC.LIZ;
                Context contextLJFF = C2274291DtI.LJFF(this);
                InfiniWindowsPreviewApi infiniWindowsPreviewApiD0 = D0();
                Intrinsics.checkNotNull(infiniWindowsPreviewApiD0);
                C767190TwQ c767190TwQLIZJ = C740950SvC.LIZJ(contextLJFF, infiniWindowsPreviewApiD0, getCreationData(), this.g);
                C733280Sip c733280Sip = C733280Sip.LIZ;
                C733280Sip.LIZJ = c767190TwQLIZJ.LJI;
                InfiniWindowsPreviewApi infiniWindowsPreviewApiD02 = D0();
                if (infiniWindowsPreviewApiD02 != null) {
                    infiniWindowsPreviewApiD02.rL(null, c767190TwQLIZJ, true, new ALambdaS542S0200000_17(interfaceC738050SqW, this, 98));
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:103:0x01c7  */
    /* JADX WARN: Removed duplicated region for block: B:306:0x05b7  */
    /* JADX WARN: Type inference failed for: r0v43, types: [com.ss.android.ugc.aweme.sticker.delegate.IPreviewApiDelegate] */
    /* JADX WARN: Type inference failed for: r14v0 */
    /* JADX WARN: Type inference failed for: r14v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r14v2 */
    /* JADX WARN: Type inference failed for: r14v3 */
    /* JADX WARN: Type inference failed for: r14v4 */
    /* JADX WARN: Type inference failed for: r14v5 */
    /* JADX WARN: Type inference failed for: r14v6 */
    /* JADX WARN: Type inference failed for: r14v7 */
    /* JADX WARN: Type inference failed for: r14v8 */
    /* JADX WARN: Type inference failed for: r14v9 */
    /* JADX WARN: Type inference failed for: r4v15, types: [com.ss.android.ugc.tools.sticker.manager.BaseSticker, com.ss.android.ugc.tools.sticker.text.v2.TextStickerV2] */
    /* JADX WARN: Type inference failed for: r4v16, types: [X.0SjL, com.ss.android.ugc.tools.sticker.manager.BaseSticker] */
    /* JADX WARN: Type inference failed for: r7v0, types: [com.ss.android.ugc.tools.sticker.text.v2.TextStickerV2] */
    /* JADX WARN: Type inference failed for: r9v42, types: [X.0SqW, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v44, types: [X.0SqW] */
    @Override // X.InterfaceC727360SYh
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void Vz0(X.AbstractC740640Suh r34) {
        /*
            Method dump skipped, instructions count: 1880
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.text.InfiniEditTextPanelComponent.Vz0(X.0Suh):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v34, types: [X.0Suf] */
    public InfiniEditTextPanelComponent(ObjectContainer diContainer, AbstractC2274651Dts parentScene) {
        super(parentScene);
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = parentScene;
        this.b = diContainer;
        Log.INSTANCE.d("InfiniEditTextPanelComponent", "init call");
        this.c = C680170QfM.LIZ(diContainer, IEditPageEventsDelegate.class);
        this.d = C680170QfM.LIZIZ(diContainer, InfiniWindowsPreviewApi.class);
        this.e = C680170QfM.LIZIZ(diContainer, InterfaceC730710Seg.class);
        this.f = C680170QfM.LIZIZ(diContainer, InfiniGesturesApi.class);
        this.g = new C738060SqX();
        this.h = C680170QfM.LIZ(diContainer, CreationData.class);
        this.i = C680170QfM.LIZIZ(diContainer, GenericTemplateUIComponent.class);
        this.j = C680170QfM.LIZIZ(diContainer, InterfaceC731710SgI.class);
        this.k = C680170QfM.LIZIZ(diContainer, C0SPH.class);
        this.l = C680170QfM.LIZIZ(diContainer, InterfaceC729650Scy.class);
        this.f13535m = new MutableLiveData<>();
        this.n = C680170QfM.LIZIZ(diContainer, InterfaceC772540UCb.class);
        this.o = C680170QfM.LIZIZ(diContainer, InterfaceC740850Sv2.class);
        this.p = new C740570Sua(diContainer);
        C680170QfM.LIZIZ(diContainer, C0U8H.class);
        this.q = C680170QfM.LIZIZ(diContainer, InterfaceC737250SpE.class);
        this.r = C740740Sur.LIZ;
        this.s = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 837));
        this.f13536t = new C0GR3() { // from class: X.0Suf
            @Override // X.C0GR3
            public final boolean onKeyDown(int i, KeyEvent keyEvent) {
                if (i == 4) {
                    this.a.Vz0(C740700Sun.LIZIZ);
                    return true;
                }
                return false;
            }
        };
        this.u = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 836));
        this.v = new ALambdaS848S0100000_17(this, 840);
        this.w = AFLambdaS315S0000000_17.get$arr$(339);
        this.x = new ALambdaS848S0100000_17(this, 839);
        this.y = new MutableLiveData<>();
        this.z = new C694510R5y<>();
        this.A = new C692300Qyv<>(Boolean.FALSE);
        this.B = new C694510R5y<>();
        this.C = new C692300Qyv<>(Boolean.TRUE);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC727360SYh
    public final void cw0(InterfaceC738050SqW interfaceC738050SqW, C737920SqJ params, String str) throws Resources.NotFoundException {
        boolean zIsPlaying;
        Boolean bool;
        BaseSticker baseSticker;
        InfiniWindowsPreviewApi infiniWindowsPreviewApiD0;
        C694510R5y c694510R5yLIZLLL;
        boolean z;
        C0SPH c0sphS0;
        C692300Qyv c692300QyvY6;
        C692300Qyv c692300QyvY62;
        C731310Sfe c731310Sfe;
        C694510R5y c694510R5yQ10;
        Pair pair;
        Object second;
        BaseSticker baseSticker2;
        C692300Qyv c692300QyvY63;
        Boolean bool2;
        InfiniEditTextPanelBottomAreaComponent infiniEditTextPanelBottomAreaComponent;
        C692300Qyv c692300QyvY64;
        LiveData<Function0<InterfaceC733950Sju>> liveDataCe;
        Function0<InterfaceC733950Sju> value;
        InterfaceC733950Sju interfaceC733950SjuInvoke;
        InterfaceC737140Sp3 interfaceC737140Sp3Hf0;
        ADVEditorTextStickerAbilityApi advEditorTextStickerAbilityApi;
        Intrinsics.checkNotNullParameter(params, "params");
        boolean zLJ = false;
        if (Intrinsics.areEqual(params.LIZIZ, C734480Skl.LIZIZ)) {
            InterfaceC730710Seg interfaceC730710SegT0 = t0();
            if (interfaceC730710SegT0 != null && (interfaceC737140Sp3Hf0 = interfaceC730710SegT0.hf0()) != null && (advEditorTextStickerAbilityApi = interfaceC737140Sp3Hf0.getAdvEditorTextStickerAbilityApi()) != null && advEditorTextStickerAbilityApi.PN() == null) {
                CreativeStyleToastFactory.LIZJ(C2274291DtI.LJ(this), "当前位置无法添加");
                return;
            }
            InterfaceC730710Seg interfaceC730710SegT02 = t0();
            if (interfaceC730710SegT02 == null || (liveDataCe = interfaceC730710SegT02.ce()) == null || (value = liveDataCe.getValue()) == null || (interfaceC733950SjuInvoke = value.invoke()) == null || !interfaceC733950SjuInvoke.LJIILL()) {
                CreativeStyleToastFactory.LIZIZ(R.string.__res_0x7f114e59, C2274291DtI.LJ(this));
                return;
            }
        }
        Integer numValueOf = null;
        if (this.a.isShowing(E0())) {
            CreationData creationData = getCreationData();
            C0SPH c0sphS02 = s0();
            if (c0sphS02 != null && (c692300QyvY64 = c0sphS02.Y6()) != null) {
                bool2 = (Boolean) c692300QyvY64.getValue();
            } else {
                bool2 = null;
            }
            if (C739640St5.LIZ(creationData, C098S.LIZIZ(bool2)) && interfaceC738050SqW != 0 && (infiniEditTextPanelBottomAreaComponent = E0().f) != null) {
                infiniEditTextPanelBottomAreaComponent.A1(interfaceC738050SqW, true, null, null, null);
                return;
            }
            return;
        }
        InfiniWindowsPreviewApi infiniWindowsPreviewApiD02 = D0();
        if (infiniWindowsPreviewApiD02 != null) {
            zIsPlaying = infiniWindowsPreviewApiD02.isPlaying();
        } else {
            zIsPlaying = false;
        }
        this.D = zIsPlaying;
        Set<ReadTextModel> setLL = jy().LIZLLL().LL();
        if (setLL != null) {
            for (ReadTextModel readTextModel : setLL) {
                C433200Grz c433200Grz = C433200Grz.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("ReadTextBinding text ：");
                sb.append(readTextModel.getText());
                sb.append(" speakId: ");
                sb.append(readTextModel.getSpeakerId());
                sb.append(" filePath:");
                sb.append(readTextModel.getFile());
                C1G59.LIZJ(c433200Grz, StringBuilderCache.release(sb));
                InterfaceC737250SpE interfaceC737250SpE = (InterfaceC737250SpE) this.q.getValue(this, G[13]);
                if (interfaceC737250SpE != null) {
                    String text = readTextModel.getText();
                    String speakerId = readTextModel.getSpeakerId();
                    String file = readTextModel.getFile();
                    if (file == null) {
                        file = "";
                    }
                    interfaceC737250SpE.tC0(text, speakerId, file);
                }
            }
        }
        InfiniWindowsPreviewApi infiniWindowsPreviewApiD03 = D0();
        if (infiniWindowsPreviewApiD03 != null) {
            infiniWindowsPreviewApiD03.rV("InfiniEditTextPanelComponent", true);
        }
        C680160QfL c680160QfL = this.f;
        KProperty<?>[] kPropertyArr = G;
        InfiniGesturesApi infiniGesturesApi = (InfiniGesturesApi) c680160QfL.getValue(this, kPropertyArr[3]);
        if (infiniGesturesApi != null) {
            infiniGesturesApi.Kv(InfiniGesturesApi.GesturesMode.STICKER_ONLY);
        }
        CreationData creationData2 = getCreationData();
        C0SPH c0sphS03 = s0();
        if (c0sphS03 != null && (c692300QyvY63 = c0sphS03.Y6()) != null) {
            bool = (Boolean) c692300QyvY63.getValue();
        } else {
            bool = null;
        }
        if (C739640St5.LIZ(creationData2, C098S.LIZIZ(bool))) {
            InfiniWindowsPreviewApi infiniWindowsPreviewApiD04 = D0();
            if (infiniWindowsPreviewApiD04 != null) {
                infiniWindowsPreviewApiD04.mj(C1372400lhz.LIZIZ);
            }
            if (interfaceC738050SqW instanceof BaseSticker) {
                baseSticker2 = (BaseSticker) interfaceC738050SqW;
            } else {
                baseSticker2 = null;
            }
            InterfaceC730710Seg interfaceC730710SegT03 = t0();
            if (interfaceC730710SegT03 != null) {
                interfaceC730710SegT03.Ed(baseSticker2);
            }
        } else {
            if (interfaceC738050SqW instanceof BaseSticker) {
                ((BaseSticker) interfaceC738050SqW).G = true;
            }
            if ((interfaceC738050SqW instanceof C733600SjL) && (baseSticker = (BaseSticker) interfaceC738050SqW) != null && C731840SgV.LIZ(baseSticker) && C238300pG.LIZ && (infiniWindowsPreviewApiD0 = D0()) != null) {
                infiniWindowsPreviewApiD0.mj(C1372400lhz.LIZIZ);
            }
        }
        jy().LJIIJJI().tc(false, false, false);
        jy().LIZIZ().LJJLIL(this.f13536t);
        GenericTemplateUIComponent genericTemplateUIComponentX0 = x0();
        if (genericTemplateUIComponentX0 != null && genericTemplateUIComponentX0.U()) {
            this.r = C740730Suq.LIZ;
            GenericTemplateUIComponent genericTemplateUIComponentX02 = x0();
            if (genericTemplateUIComponentX02 != null) {
                genericTemplateUIComponentX02.L = true;
                genericTemplateUIComponentX02.LJIILL();
                genericTemplateUIComponentX02.ik().xd("generic_template", false, false);
            }
        } else {
            InterfaceC731710SgI interfaceC731710SgIA0 = A0();
            if (interfaceC731710SgIA0 != null && interfaceC731710SgIA0.U()) {
                InterfaceC731710SgI interfaceC731710SgIA02 = A0();
                if (interfaceC731710SgIA02 != null) {
                    interfaceC731710SgIA02.LJIILL();
                }
                this.r = C740740Sur.LIZ;
            } else {
                InterfaceC772540UCb interfaceC772540UCbU0 = u0();
                if (interfaceC772540UCbU0 != null && (c694510R5yLIZLLL = interfaceC772540UCbU0.LIZLLL()) != null && Intrinsics.areEqual(c694510R5yLIZLLL.LIZLLL(), Boolean.TRUE) && ((Boolean) this.u.getValue()).booleanValue()) {
                    this.r = C740730Suq.LIZ;
                    InterfaceC772540UCb interfaceC772540UCbU02 = u0();
                    if (interfaceC772540UCbU02 != null) {
                        interfaceC772540UCbU02.LJLJI();
                    }
                } else {
                    InterfaceC740850Sv2 interfaceC740850Sv2B0 = B0();
                    if (interfaceC740850Sv2B0 != null && interfaceC740850Sv2B0.LJIIIIZZ()) {
                        this.r = C740730Suq.LIZ;
                        InterfaceC740850Sv2 interfaceC740850Sv2B02 = B0();
                        if (interfaceC740850Sv2B02 != null) {
                            interfaceC740850Sv2B02.LJLJI();
                        }
                    } else {
                        C0U8O c0u8oZ0 = z0();
                        if (c0u8oZ0 != null && c0u8oZ0.LJIIIIZZ() && GenericEffectPanelSupportTemplateEdit.LIZ()) {
                            this.r = C740730Suq.LIZ;
                            C0U8O c0u8oZ02 = z0();
                            if (c0u8oZ02 != null) {
                                c0u8oZ02.LJLJI();
                            }
                        } else {
                            this.r = C740740Sur.LIZ;
                        }
                    }
                }
            }
        }
        InterfaceC737490Spc interfaceC737490SpcLJIIJ = jy().LJIIJ();
        if (interfaceC737490SpcLJIIJ != null && interfaceC737490SpcLJIIJ.LIZJ()) {
            InfiniWindowsPreviewApi infiniWindowsPreviewApiD05 = D0();
            if (infiniWindowsPreviewApiD05 != null && (c694510R5yQ10 = infiniWindowsPreviewApiD05.Q10()) != null && (pair = (Pair) c694510R5yQ10.LIZLLL()) != null && (second = pair.getSecond()) != null) {
                c731310Sfe = (C731310Sfe) C2325508x8.LIZ(C2325508x8.LIZJ(second), C731310Sfe.class);
            } else {
                c731310Sfe = null;
            }
            this.F = c731310Sfe;
        }
        if (ExtensionKt.LJIIJ()) {
            ThreadExtensionKt.postOnUIThread(100L, new ALambdaS542S0200000_17(this, interfaceC738050SqW, 97));
        } else {
            F0(interfaceC738050SqW);
        }
        show();
        C740510SuU c740510SuUE0 = E0();
        AbstractC734420Skf abstractC734420Skf = params.LIZIZ;
        AbstractC740720Sup abstractC740720Sup = this.r;
        if (str != null) {
            switch (str.hashCode()) {
                case -1750846060:
                    if (str.equals("PAGE_TAG_TEXT_STYLE")) {
                        List<String> list = C0S0N.LIZ;
                        numValueOf = Integer.valueOf(C0S0N.LIZ("STYLE", CreationReviewerExtKt.q0(getCreationData())));
                        break;
                    }
                    break;
                case -1000348849:
                    if (str.equals("PAGE_TAG_TEMPLATE")) {
                        List<String> list2 = C0S0N.LIZ;
                        numValueOf = Integer.valueOf(C0S0N.LIZ("TEXT_TEMPLATE", CreationReviewerExtKt.q0(getCreationData())));
                        break;
                    }
                    break;
                case -142566602:
                    if (str.equals("PAGE_TAG_FONT_STYLE")) {
                        List<String> list3 = C0S0N.LIZ;
                        numValueOf = Integer.valueOf(C0S0N.LIZ("FONT", CreationReviewerExtKt.q0(getCreationData())));
                        break;
                    }
                    break;
                case 824937148:
                    if (str.equals("PAGE_TAG_KEYBOARD")) {
                        List<String> list4 = C0S0N.LIZ;
                        numValueOf = Integer.valueOf(C0S0N.LIZ("KEYBOARD", CreationReviewerExtKt.q0(getCreationData())));
                        break;
                    }
                    break;
            }
        }
        InterfaceC729650Scy interfaceC729650Scy = (InterfaceC729650Scy) this.l.getValue(this, kPropertyArr[8]);
        if (interfaceC729650Scy != null && interfaceC729650Scy.ip0()) {
            z = true;
        } else {
            z = false;
        }
        c740510SuUE0.LLJJIJIIJIL(interfaceC738050SqW, abstractC734420Skf, abstractC740720Sup, numValueOf, z);
        MutableLiveData<Boolean> mutableLiveData = this.f13535m;
        Boolean bool3 = Boolean.TRUE;
        mutableLiveData.setValue(bool3);
        AbstractC734420Skf abstractC734420Skf2 = params.LIZIZ;
        if (!Intrinsics.areEqual(abstractC734420Skf2, C734490Skm.LIZIZ)) {
            if (!Intrinsics.areEqual(abstractC734420Skf2, C734480Skl.LIZIZ) && !Intrinsics.areEqual(abstractC734420Skf2, C734500Skn.LIZIZ) && !Intrinsics.areEqual(abstractC734420Skf2, C734510Sko.LIZIZ)) {
                if (Intrinsics.areEqual(abstractC734420Skf2, C734520Skp.LIZIZ)) {
                    CreationData creationData3 = getCreationData();
                    if (interfaceC738050SqW instanceof C733600SjL) {
                        zLJ = ADVEditorExtKt.LJ((BaseSticker) interfaceC738050SqW);
                    }
                    VideoEditPageMobHelper.LJJJJZ(creationData3, "double_click_track", true, zLJ);
                } else if (Intrinsics.areEqual(abstractC734420Skf2, C734550Sks.LIZIZ)) {
                    C0SPH c0sphS04 = s0();
                    if (c0sphS04 != null && (c692300QyvY62 = c0sphS04.Y6()) != null && Intrinsics.areEqual(c692300QyvY62.getValue(), bool3)) {
                        CreationData creationData4 = getCreationData();
                        if (interfaceC738050SqW instanceof C733600SjL) {
                            zLJ = ADVEditorExtKt.LJ((BaseSticker) interfaceC738050SqW);
                        }
                        VideoEditPageMobHelper.LJJJJZ(creationData4, "click_edit", true, zLJ);
                    }
                } else if (Intrinsics.areEqual(abstractC734420Skf2, C734540Skr.LIZIZ) && (c0sphS0 = s0()) != null && (c692300QyvY6 = c0sphS0.Y6()) != null && Intrinsics.areEqual(c692300QyvY6.getValue(), bool3)) {
                    CreationData creationData5 = getCreationData();
                    if (interfaceC738050SqW instanceof C733600SjL) {
                        zLJ = ADVEditorExtKt.LJ((BaseSticker) interfaceC738050SqW);
                    }
                    VideoEditPageMobHelper.LJJJJZ(creationData5, "double_tap_sticker", true, zLJ);
                }
            } else {
                CreationData creationData6 = getCreationData();
                if (interfaceC738050SqW instanceof C733600SjL) {
                    zLJ = ADVEditorExtKt.LJ((BaseSticker) interfaceC738050SqW);
                }
                VideoEditPageMobHelper.LJJJJZ(creationData6, "click_button", true, zLJ);
            }
        }
        CreativeMonitorExperiment.LJII("tool_performance_text_editor_enter", new ALambdaS13S0300100_17(SystemClock.elapsedRealtime(), params, interfaceC738050SqW, this, 2));
    }
}
