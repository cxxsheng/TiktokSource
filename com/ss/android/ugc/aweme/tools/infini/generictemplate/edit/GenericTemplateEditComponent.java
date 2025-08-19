package com.ss.android.ugc.aweme.tools.infini.generictemplate.edit;

import X.AbstractC1879070ytC;
import X.AbstractC2274651Dts;
import X.C0GPW;
import X.C0GQ0;
import X.C0GQ4;
import X.C0GQ6;
import X.C0QSP;
import X.C0QZN;
import X.C0QZO;
import X.C0QZP;
import X.C0R65;
import X.C0SH7;
import X.C0U7G;
import X.C0U7K;
import X.C0U83;
import X.C0U8B;
import X.C0U93;
import X.C0UC9;
import X.C0UCF;
import X.C0UCT;
import X.C1030460coT;
import X.C1373420ljd;
import X.C1831290xe8;
import X.C1879080ytD;
import X.C1879380yth;
import X.C1DRD;
import X.C2260271DSc;
import X.C2268221DjV;
import X.C2274291DtI;
import X.C2312821FYf;
import X.C501510Jes;
import X.C545170LJo;
import X.C650902Zc;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C694510R5y;
import X.C731310Sfe;
import X.C767190TwQ;
import X.C768780Tyz;
import X.InterfaceC1377290lps;
import X.InterfaceC1876150yoU;
import X.InterfaceC1882870yzK;
import X.InterfaceC429660GmH;
import X.InterfaceC429700GmL;
import X.InterfaceC429780GmT;
import X.InterfaceC680210QfQ;
import X.InterfaceC726790SWc;
import X.InterfaceC740260Su5;
import X.InterfaceC741680SwN;
import X.InterfaceC767380Twj;
import X.InterfaceC767530Twy;
import X.InterfaceC772540UCb;
import Y.ACListenerS559S0100000_37;
import Y.AObjectS289S0100000_29;
import Y.AObjectS290S0100000_36;
import android.app.Activity;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.DialogInterface;
import android.util.TypedValue;
import android.view.KeyEvent;
import androidx.core.app.ComponentActivity;
import androidx.core.view.ViewCompat;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.als.ui.UISlotComponent;
import com.bytedance.creationkit.jni.NPApplyTarget;
import com.bytedance.creationkit.jni.NPDynamicSlotInfo;
import com.bytedance.creationkit.jni.NPError;
import com.bytedance.creationkit.jni.NPFILLMODE;
import com.bytedance.creationkit.jni.NPGenericTemplatePreprocessMaterialCallback;
import com.bytedance.creationkit.jni.NPMaterial;
import com.bytedance.creationkit.jni.NPPreprocessParams;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateModel;
import com.bytedance.ies.nle.editor_jni.INLEMediaRuntime;
import com.bytedance.ies.nle.editor_jni.NLEResType;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.adaptation.singlecreation.ab.SCreationConfig;
import com.ss.android.ugc.aweme.adaptation.singlecreation.util.CallResult;
import com.ss.android.ugc.aweme.adaptation.singlecreation.util.SingleCreativeCallScope;
import com.ss.android.ugc.aweme.log.ToolsLogBusiness;
import com.ss.android.ugc.aweme.pixelplastic.aigc.AigcTemplateCacheManager;
import com.ss.android.ugc.aweme.property.EnableGenericTemplateCustomInfo;
import com.ss.android.ugc.aweme.property.ToolsTemplateLoadingIntervalAigc;
import com.ss.android.ugc.aweme.services.composer.editor.ClipComposer;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.editmodel.SlideGenericTemplateModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.DynamicTemplateInfo;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniClipOriginalData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniEditEffectData;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleDialogFactory;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.sticker.template.GenericTemplate;
import com.ss.android.ugc.aweme.sticker.template.Status;
import com.ss.android.ugc.aweme.sticker.template.TaskStatus;
import com.ss.android.ugc.aweme.sticker.util.GenericTemplateExtKt;
import com.ss.android.ugc.aweme.template.EnableGenericTemplateEditPlayingAnimation;
import com.ss.android.ugc.aweme.template.EnablePreprocessGenericTemplateEdit;
import com.ss.android.ugc.aweme.template.ExtensionKt;
import com.ss.android.ugc.aweme.tools.infini.applytemplate.async.AiTemplateAsyncRecoverConfig;
import com.ss.android.ugc.aweme.tools.infini.core.container.UIAreaManagerReason;
import com.ss.android.ugc.aweme.tools.infini.core.preview.ScaleFrom;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.aweme.tools.infini.effect.slide.apply.OptimizeApplyGenericTemplateActionWithProcessKt;
import com.ss.android.ugc.aweme.tools.infini.effect.slide.apply.OptimizeApplyGenericTemplateActionWithProcessKt$createCustomInfoDelegate$1;
import com.ss.android.ugc.aweme.tools.infini.generictemplatecut.panel.GenericTemplateCutApi;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.gamora.editor.effectsticker.utils.AppGenericTemplateService;
import com.ss.android.ugc.gamora.editor.v2.sticker.core.EditStickerAdaptApi;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import com.ss.android.ugc.tools.sticker.manager.BaseSticker;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;
import kotlin.jvm.internal.AFLambdaS335S0000000_37;
import kotlin.jvm.internal.AFLambdaS371S0000000_16;
import kotlin.jvm.internal.ALambdaS16S0220000_37;
import kotlin.jvm.internal.ALambdaS562S0200000_37;
import kotlin.jvm.internal.ALambdaS849S0100000_18;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.ALambdaS868S0100000_37;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.ALambdaS902S0100000_18;
import kotlin.jvm.internal.ALambdaS921S0100000_37;
import kotlin.jvm.internal.ALambdaS953S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.reflect.KProperty;

/* loaded from: classes32.dex */
public final class GenericTemplateEditComponent extends UISlotComponent<InterfaceC772540UCb, GenericTemplateEditScene, C0QZO, C0QZN> implements InterfaceC772540UCb, InterfaceC680210QfQ, InterfaceC1882870yzK {
    public static final /* synthetic */ KProperty<Object>[] P0;
    public static final int V0;
    public boolean A;
    public boolean B;
    public final Map<String, ClipComposer> C;
    public volatile Status D;
    public Long E;
    public Long F;
    public int G;
    public C767190TwQ H;
    public final AObjectS290S0100000_36 H0;
    public C731310Sfe I;

    /* renamed from: J, reason: collision with root package name */
    public C767190TwQ f13348J;
    public final Lazy K;
    public final Lazy L;
    public String L0;
    public C2312821FYf M;
    public boolean N;

    /* renamed from: O, reason: collision with root package name */
    public C650902Zc f13349O;
    public TemplateEditPanelEnterFrom P;
    public final Lazy Q;
    public final Lazy R;
    public final Lazy S;
    public final Lazy T;
    public final Function0<C0QZO> U;
    public final Function0<C0QZN> V;
    public final C1831290xe8 W;

    /* renamed from: X, reason: collision with root package name */
    public final Lazy f13350X;

    /* renamed from: Y, reason: collision with root package name */
    public final C0U8B f13351Y;
    public final AObjectS289S0100000_29 Z;
    public final ObjectContainer a;
    public final String b;
    public final C694510R5y<Boolean> c;
    public final C694510R5y<Pair<String, Boolean>> d;
    public final C694510R5y<Long> e;
    public final C694510R5y<Boolean> f;
    public final C680150QfK g;
    public final C680160QfL h;
    public final C680150QfK i;
    public final C680150QfK j;
    public final C680150QfK k;
    public final C680160QfL l;

    /* renamed from: m, reason: collision with root package name */
    public final C680160QfL f13352m;
    public final C680160QfL n;
    public final C680160QfL o;
    public final C680160QfL p;
    public final C680160QfL q;
    public final C680160QfL r;
    public final List<C0QSP> s;

    /* renamed from: t, reason: collision with root package name */
    public final List<NPDynamicSlotInfo> f13353t;
    public C0QSP u;
    public NPDynamicSlotInfo v;
    public List<InfiniClipOriginalData> w;
    public List<NPDynamicSlotInfo> x;
    public String y;
    public C0UCT z;

    @Override // X.InterfaceC772540UCb
    public final C694510R5y C5() {
        return this.e;
    }

    @Override // X.InterfaceC772540UCb
    public final C694510R5y LIZLLL() {
        return this.c;
    }

    @Override // X.InterfaceC772540UCb
    public final C694510R5y<Pair<String, Boolean>> LO0() {
        return this.d;
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C0QZO> getDefaultStates() {
        return this.U;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return this.b;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.EDIT_PAGE;
    }

    @Override // X.InterfaceC772540UCb
    public final C694510R5y getPlayState() {
        return this.f;
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C0QZN> getSceneActions() {
        return this.V;
    }

    public final GenericTemplateCutApi D0() {
        return (GenericTemplateCutApi) this.h.getValue(this, P0[1]);
    }

    public final InterfaceC1377290lps E0() {
        return (InterfaceC1377290lps) this.n.getValue(this, P0[8]);
    }

    public final InterfaceC740260Su5 I0() {
        return (InterfaceC740260Su5) this.l.getValue(this, P0[6]);
    }

    @Override // X.InterfaceC772540UCb
    public final void LJLJI() {
        this.N = true;
        ik().xd("template_edit_panel", false, false);
    }

    public final CreationData getCreationData() {
        return (CreationData) this.i.getValue(this, P0[3]);
    }

    public final InfiniWindowsPreviewApi ik() {
        return (InfiniWindowsPreviewApi) this.j.getValue(this, P0[4]);
    }

    public final SlideGenericTemplateModel F0() {
        InfiniEditEffectData editPageEffectData = ik().r5().getData().getEditPageEffectData();
        if (editPageEffectData != null) {
            return editPageEffectData.getSlideGenericTemplateModel();
        }
        return null;
    }

    public final void u0() {
        if (ExtensionKt.LJIIJ()) {
            int i = BaseSticker.H;
            BaseSticker.I = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 32, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        }
    }

    @Override // X.InterfaceC772540UCb
    public final void zu0() {
        if (this.w.isEmpty()) {
            return;
        }
        ik().RC(InfiniWindowsPreviewApi.PackFrom.GENERIC_TEMPLATE_MATERIAL_REPLACE, new ALambdaS902S0100000_18(this, 619));
        this.w.clear();
    }

    public final boolean N0() {
        CKGenericTemplateModel cKGenericTemplateModel;
        C0UCT c0uct = this.z;
        if (c0uct == null || !c0uct.LJI) {
            C0UCT c0uct2 = this.z;
            if (c0uct2 != null) {
                cKGenericTemplateModel = c0uct2.LIZ;
            } else {
                cKGenericTemplateModel = null;
            }
            if (!ExtensionKt.LIZIZ(new GenericTemplate(cKGenericTemplateModel).getGenericTemplateModel())) {
                return false;
            }
        }
        if (EnablePreprocessGenericTemplateEdit.LIZ()) {
            return true;
        }
        return false;
    }

    public final boolean Q0() {
        if (!((Boolean) EnableGenericTemplateEditPlayingAnimation.LIZ.getValue()).booleanValue()) {
            return false;
        }
        Iterator it = ((ArrayList) this.s).iterator();
        long j = 0;
        while (it.hasNext()) {
            C0QSP c0qsp = (C0QSP) it.next();
            long endTime = c0qsp.getEndTime();
            if (c0qsp.getStartTime() < j) {
                return false;
            }
            j = endTime;
        }
        return true;
    }

    public final void onCancel() {
        if (!this.B) {
            s0();
            return;
        }
        Context contextLJFF = C2274291DtI.LJFF(this);
        C1DRD c1drd = new C1DRD();
        C2260271DSc c2260271DSc = c1drd.LIZ;
        c2260271DSc.LJFF = 1;
        c2260271DSc.LIZIZ = "返回上一步会丢失当前效果，是否返回？";
        c1drd.LIZIZ("确认", new ACListenerS559S0100000_37(this, 4));
        c1drd.LIZ("取消", new DialogInterface.OnClickListener() { // from class: X.0yti
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
            }
        });
        CreativeStyleDialogFactory.LIZ(contextLJFF, 4012, c1drd).show();
    }

    public final boolean x0() {
        C0UCT c0uct = this.z;
        if (c0uct == null || !c0uct.LJI || this.D != Status.PREPROCESS_START || !EnablePreprocessGenericTemplateEdit.LIZ()) {
            return false;
        }
        CreativeStyleToastFactory.LIZJ(C2274291DtI.LJFF(this), "AI生成中，请稍后");
        return true;
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onResume() {
        boolean z;
        super.onResume();
        if (this.A) {
            ComponentCallbacks2 componentCallbacks2LJ = C2274291DtI.LJ(this);
            Lazy lazy = SCreationConfig.LIZ;
            if (SCreationConfig.LIZLLL() && (componentCallbacks2LJ instanceof C0R65) && ((C0R65) componentCallbacks2LJ).LJJJJZI()) {
                z = true;
            } else {
                z = false;
            }
            SingleCreativeCallScope singleCreativeCallScope = new SingleCreativeCallScope(z);
            if (singleCreativeCallScope.getEnable()) {
                CallResult callResult = singleCreativeCallScope.getCallResult();
                if (((Boolean) SCreationConfig.LJIIIZ.getValue()).booleanValue() && this.e.LIZLLL() != null) {
                    C694510R5y<Long> c694510R5y = this.e;
                    c694510R5y.LJI(c694510R5y.LIZLLL());
                }
                callResult.setValue(Unit.INSTANCE);
            }
            if (!singleCreativeCallScope.getEnable()) {
                singleCreativeCallScope.getCallResult().setValue(Unit.INSTANCE);
            }
            singleCreativeCallScope.getCallResult().getValue();
            this.f.LJI(Boolean.TRUE);
            this.A = false;
        }
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(GenericTemplateEditComponent.class, "activityEventDispatchApi", "getActivityEventDispatchApi()Lcom/ss/android/ugc/aweme/tools/infini/core/eventdispatch/ActivityEventApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(GenericTemplateEditComponent.class, "genericTemplateCutApi", "getGenericTemplateCutApi()Lcom/ss/android/ugc/aweme/tools/infini/generictemplatecut/panel/GenericTemplateCutApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(GenericTemplateEditComponent.class, "genericTemplateApi", "getGenericTemplateApi()Lcom/ss/android/ugc/aweme/tools/infini/generictemplate/panel/GenericTemplateApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(GenericTemplateEditComponent.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(GenericTemplateEditComponent.class, "windowsPreviewApi", "getWindowsPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(GenericTemplateEditComponent.class, "activityEventApi", "getActivityEventApi()Lcom/ss/android/ugc/aweme/tools/infini/core/eventdispatch/ActivityEventApi;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(GenericTemplateEditComponent.class, "templateLoadingApi", "getTemplateLoadingApi()Lcom/ss/android/ugc/aweme/tools/infini/imagetemplate/ui/TemplateLoadingApi;", 0);
        Reflection.property1(propertyReference1Impl7);
        PropertyReference1Impl propertyReference1Impl8 = new PropertyReference1Impl(GenericTemplateEditComponent.class, "cKTemplateApplyApi", "getCKTemplateApplyApi()Lcom/ss/android/ugc/aweme/tools/infini/applytemplate/component/ICKTemplateApplyApi;", 0);
        Reflection.property1(propertyReference1Impl8);
        PropertyReference1Impl propertyReference1Impl9 = new PropertyReference1Impl(GenericTemplateEditComponent.class, "oneClickFilmProgressBarApi", "getOneClickFilmProgressBarApi()Lcom/ss/android/ugc/aweme/tools/infini/generictemplate/slide/progressbar/OneClickFilmProgressBarApi;", 0);
        Reflection.property1(propertyReference1Impl9);
        PropertyReference1Impl propertyReference1Impl10 = new PropertyReference1Impl(GenericTemplateEditComponent.class, "genericTemplateEntranceApi", "getGenericTemplateEntranceApi()Lcom/ss/android/ugc/aweme/tools/infini/generictemplate/entrance/GenericTemplateEntranceApi;", 0);
        Reflection.property1(propertyReference1Impl10);
        PropertyReference1Impl propertyReference1Impl11 = new PropertyReference1Impl(GenericTemplateEditComponent.class, "editStickerApi", "getEditStickerApi()Lcom/ss/android/ugc/gamora/editor/v2/sticker/core/EditStickerAdaptApi;", 0);
        Reflection.property1(propertyReference1Impl11);
        PropertyReference1Impl propertyReference1Impl12 = new PropertyReference1Impl(GenericTemplateEditComponent.class, "uiAreaManager", "getUiAreaManager()Lcom/ss/android/ugc/aweme/tools/infini/core/container/UIAreaManagerApi;", 0);
        Reflection.property1(propertyReference1Impl12);
        PropertyReference1Impl propertyReference1Impl13 = new PropertyReference1Impl(GenericTemplateEditComponent.class, "packsClipsChangeApi", "getPacksClipsChangeApi()Lcom/ss/android/ugc/aweme/tools/infini/generictemplate/packsclipschange/PacksClipsChangeApi;", 0);
        Reflection.property1(propertyReference1Impl13);
        P0 = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7, propertyReference1Impl8, propertyReference1Impl9, propertyReference1Impl10, propertyReference1Impl11, propertyReference1Impl12, propertyReference1Impl13};
        V0 = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 232, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void O0() {
        boolean zP0 = P0(false);
        float fApplyDimension = TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
        int i = V0;
        float f = 0.0f;
        C767190TwQ c767190TwQ = new C767190TwQ(zP0, fApplyDimension, i + MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 300L, null, false, f, 0 == true ? 1 : 0, f, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, ScaleFrom.GENERIC_TEMPLATE, 196592);
        this.f13348J = C767190TwQ.LIZ(c767190TwQ, false, 0.0f, 0L, 262143);
        ik().rL(null, c767190TwQ, false, null);
        InterfaceC1377290lps interfaceC1377290lpsE0 = E0();
        if (interfaceC1377290lpsE0 != null) {
            interfaceC1377290lpsE0.cj1(i + MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 14, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        }
    }

    @Override // com.bytedance.als.ui.UISlotComponent, com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
        ((InterfaceC429780GmT) this.g.getValue(this, P0[0])).h80().LIZIZ((InterfaceC429660GmH) this.f13350X.getValue());
        if (this.a.LIZLLL(GenericTemplateCutApi.class)) {
            whenReadyOrThrowInternal(this.a, GenericTemplateCutApi.class, new ALambdaS902S0100000_18(this, 615));
        }
        if (this.a.LIZLLL(C0SH7.class)) {
            whenReadyOrThrowInternal(this.a, C0SH7.class, new ALambdaS902S0100000_18(this, 616));
        }
        ik().R9().observe(this, new C1030460coT(new ALambdaS900S0100000_16(this, 1042)));
        if (((Boolean) EnableGenericTemplateEditPlayingAnimation.LIZ.getValue()).booleanValue()) {
            ik().L40().observe(this, new C1030460coT(new ALambdaS900S0100000_16(this, 1044)));
        }
        if (((Boolean) this.K.getValue()).booleanValue()) {
            this.e.observe(this, new AObjectS289S0100000_29(this, 51));
            this.f.observe(this, new AObjectS289S0100000_29(this, 52));
        }
    }

    public final void s0() {
        Long l;
        CKGenericTemplateModel cKGenericTemplateModel;
        String template_id;
        CKGenericTemplateModel cKGenericTemplateModel2;
        C694510R5y<TaskStatus> c694510R5yEO;
        CKGenericTemplateModel cKGenericTemplateModel3;
        this.c.LJI(Boolean.FALSE);
        CreationData creationData = getCreationData();
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        CreativeMonitorExperiment.LJII("cancel_mv_port_edit", new ALambdaS921S0100000_37(creationData, 532));
        C0UCT c0uct = this.z;
        if (c0uct != null && c0uct.LJI && EnablePreprocessGenericTemplateEdit.LIZ() && (l = this.E) != null) {
            long jLongValue = l.longValue();
            C0UCT c0uct2 = this.z;
            CKGenericTemplateModel cKGenericTemplateModel4 = null;
            if (c0uct2 != null) {
                cKGenericTemplateModel = c0uct2.LIZ;
            } else {
                cKGenericTemplateModel = null;
            }
            GenericTemplate genericTemplate = new GenericTemplate(cKGenericTemplateModel);
            if (this.D == Status.PREPROCESS_START) {
                C2268221DjV.LIZ().LJJJLZIJ();
                AppGenericTemplateService.LIZ.LJFF(jLongValue, genericTemplate, false);
            }
            C0UCT c0uct3 = this.z;
            if (c0uct3 != null && (cKGenericTemplateModel3 = c0uct3.LIZ) != null) {
                template_id = cKGenericTemplateModel3.getTemplate_id();
            } else {
                template_id = null;
            }
            Status status = Status.REMOVE_SUCCESS;
            C0UCT c0uct4 = this.z;
            if (c0uct4 != null) {
                cKGenericTemplateModel2 = c0uct4.LIZ;
            } else {
                cKGenericTemplateModel2 = null;
            }
            boolean zLIZLLL = C0U83.LIZLLL(new GenericTemplate(cKGenericTemplateModel2));
            C0UCT c0uct5 = this.z;
            if (c0uct5 != null) {
                cKGenericTemplateModel4 = c0uct5.LIZ;
            }
            TaskStatus taskStatus = new TaskStatus(0L, template_id, false, status, false, false, null, 0L, true, null, zLIZLLL, C0U83.LIZ(new GenericTemplate(cKGenericTemplateModel4)), true, false, 0);
            genericTemplate.setTask(taskStatus);
            InterfaceC740260Su5 interfaceC740260Su5I0 = I0();
            if (interfaceC740260Su5I0 != null && (c694510R5yEO = interfaceC740260Su5I0.eO()) != null) {
                c694510R5yEO.LJI(taskStatus);
            }
        }
        hidePanel();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC772540UCb
    public final void hidePanel() {
        C767190TwQ c767190TwQ;
        InterfaceC726790SWc interfaceC726790SWc;
        InterfaceC1377290lps interfaceC1377290lpsE0;
        boolean z = false;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Object[] objArr3 = 0;
        Object[] objArr4 = 0;
        Object[] objArr5 = 0;
        Object[] objArr6 = 0;
        Object[] objArr7 = 0;
        t0(false);
        setState(AFLambdaS371S0000000_16.get$arr$(448));
        UIAreaManagerReason uIAreaManagerReason = null;
        this.u = null;
        this.v = null;
        this.D = null;
        this.E = null;
        GenericTemplateCutApi genericTemplateCutApiD0 = D0();
        if (genericTemplateCutApiD0 != null) {
            genericTemplateCutApiD0.tq0("");
        }
        C680150QfK c680150QfK = this.k;
        KProperty<?>[] kPropertyArr = P0;
        ((InterfaceC429780GmT) c680150QfK.getValue(this, kPropertyArr[5])).zo0().LIZJ(this.W);
        hide();
        if (((Boolean) this.K.getValue()).booleanValue()) {
            C767190TwQ c767190TwQ2 = this.H;
            if (c767190TwQ2 != null) {
                c767190TwQ = C767190TwQ.LIZ(c767190TwQ2, P0(true), 0.0f, 0L, 262142);
            } else {
                float f = 0.0f;
                c767190TwQ = new C767190TwQ(P0(true), f, f, 0L, uIAreaManagerReason, z, f, objArr7 == true ? 1 : 0, f, objArr6 == true ? 1 : 0, objArr5 == true ? 1 : 0, objArr4 == true ? 1 : 0, objArr3 == true ? 1 : 0, objArr2 == true ? 1 : 0, objArr == true ? 1 : 0, ScaleFrom.GENERIC_TEMPLATE, 196600);
            }
            ik().rL(null, c767190TwQ, false, null);
            this.f13348J = null;
            this.I = null;
            this.H = null;
            TemplateEditPanelEnterFrom templateEditPanelEnterFrom = this.P;
            TemplateEditPanelEnterFrom templateEditPanelEnterFrom2 = TemplateEditPanelEnterFrom.ONE_CLICK_FILM_SLIDE;
            if (templateEditPanelEnterFrom == templateEditPanelEnterFrom2 && (interfaceC1377290lpsE0 = E0()) != null) {
                interfaceC1377290lpsE0.resetState();
            }
            ik().xd("template_edit_panel", false, false);
            ik().kP().removeObserver(this.H0);
            ik().h90(this.f13351Y);
            C2312821FYf c2312821FYf = this.M;
            if (c2312821FYf != null && (interfaceC726790SWc = (InterfaceC726790SWc) this.L.getValue()) != null) {
                interfaceC726790SWc.LIZ(c2312821FYf);
            }
            this.M = null;
            if (this.P == templateEditPanelEnterFrom2) {
                getCreationData().getUiConfigData().setShowGenericTemplatePanel(false);
                C0UCF c0ucf = (C0UCF) this.o.getValue(this, kPropertyArr[9]);
                if (c0ucf != null) {
                    c0ucf.LLJJ(true);
                }
                if (ExtensionKt.LJIIJ()) {
                    BaseSticker.I = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, BaseSticker.H, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                }
                InterfaceC1377290lps interfaceC1377290lpsE02 = E0();
                if (interfaceC1377290lpsE02 != null) {
                    interfaceC1377290lpsE02.xw0(false);
                }
            }
        }
        this.P = TemplateEditPanelEnterFrom.DEFAULT;
    }

    public static C1879380yth z0(NPDynamicSlotInfo nPDynamicSlotInfo) {
        long resourceDuration = nPDynamicSlotInfo.getResourceDuration();
        int resourceWidth = nPDynamicSlotInfo.getResourceWidth();
        int resourceHeight = nPDynamicSlotInfo.getResourceHeight();
        NLEResType resourceType = nPDynamicSlotInfo.getResourceType();
        Intrinsics.checkNotNullExpressionValue(resourceType, "getResourceType(...)");
        String resourcePath = nPDynamicSlotInfo.getResourcePath();
        Intrinsics.checkNotNullExpressionValue(resourcePath, "getResourcePath(...)");
        return new C1879380yth(resourceType, resourceDuration, resourcePath, resourceWidth, resourceHeight, nPDynamicSlotInfo.getResourceClipStart(), nPDynamicSlotInfo.getResourceClipEnd(), nPDynamicSlotInfo.getClip());
    }

    public final boolean P0(boolean z) {
        C767190TwQ c767190TwQ = this.H;
        if (c767190TwQ == null) {
            return z;
        }
        Float fValueOf = Float.valueOf(c767190TwQ.LIZJ);
        Intrinsics.checkNotNull(fValueOf);
        if (fValueOf.floatValue() < V0 + MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC772540UCb
    public final void bG(UIAreaManagerReason uIAreaManagerReason) {
        InterfaceC767530Twy interfaceC767530Twy;
        C0U93 c0u93LIZLLL;
        this.N = false;
        if (uIAreaManagerReason != null && (interfaceC767530Twy = (InterfaceC767530Twy) this.q.getValue(this, P0[11])) != null && (c0u93LIZLLL = C768780Tyz.LIZLLL(interfaceC767530Twy)) != null) {
            c0u93LIZLLL.LJFF(C1373420ljd.LIZ, uIAreaManagerReason);
        }
        ik().xd("template_edit_panel", true, false);
        u0();
    }

    public final void t0(boolean z) {
        if (z) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setNavigationBarColor(C2274291DtI.LJ(this).getWindow(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#1F1F1F"));
        } else {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setNavigationBarColor(C2274291DtI.LJ(this).getWindow(), this.G);
        }
    }

    public final C0QZP B0(long j) {
        Iterator it = ((ArrayList) this.s).iterator();
        C0QZP c0qzp = null;
        while (it.hasNext()) {
            C0QSP c0qsp = (C0QSP) it.next();
            if (c0qsp.getStartTime() <= j && j < c0qsp.getEndTime() && !c0qsp.getPlayState()) {
                c0qzp = new C0QZP(c0qsp.getId(), false, c0qsp.getDuration(), c0qsp.getStartTime(), c0qsp.getEndTime(), true, c0qsp.LJ(), c0qsp.LIZJ());
            }
        }
        return c0qzp;
    }

    public final NPPreprocessParams A0(GenericTemplate genericTemplate) {
        C0GPW c0gpw;
        CKGenericTemplateModel cKGenericTemplateModel;
        GenericTemplate genericTemplate2 = genericTemplate;
        NPPreprocessParams nPPreprocessParams = new NPPreprocessParams();
        nPPreprocessParams.setNeedPreprocess(true);
        nPPreprocessParams.setContinueApplyWithPreprocessFail(true);
        nPPreprocessParams.setPreprocessPath((String) this.Q.getValue());
        if (genericTemplate2 == null) {
            C0UCT c0uct = this.z;
            if (c0uct != null) {
                cKGenericTemplateModel = c0uct.LIZ;
            } else {
                cKGenericTemplateModel = null;
            }
            genericTemplate2 = new GenericTemplate(cKGenericTemplateModel);
        }
        if (EnableGenericTemplateCustomInfo.LIZ()) {
            ComponentCallbacks2 componentCallbacks2LJ = C2274291DtI.LJ(this);
            Intrinsics.checkNotNull(componentCallbacks2LJ, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
            CreationData creationData = getCreationData();
            Intrinsics.checkNotNullParameter(creationData, "creationData");
            nPPreprocessParams.setCustomInfoPreprocessDelegate(new OptimizeApplyGenericTemplateActionWithProcessKt$createCustomInfoDelegate$1((LifecycleOwner) componentCallbacks2LJ, creationData));
        }
        Intrinsics.checkNotNull(C2274291DtI.LJ(this), "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
        nPPreprocessParams.setTTSDelegate(OptimizeApplyGenericTemplateActionWithProcessKt.LIZLLL(getCreationData()));
        Intrinsics.checkNotNull(C2274291DtI.LJ(this), "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
        nPPreprocessParams.setDynamicTemplateDelegate(OptimizeApplyGenericTemplateActionWithProcessKt.LIZJ(getCreationData(), genericTemplate2));
        Activity activityLJ = C2274291DtI.LJ(this);
        Intrinsics.checkNotNull(activityLJ, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
        ComponentActivity componentActivity = (ComponentActivity) activityLJ;
        if (Intrinsics.areEqual(this.R.getValue(), "album_ai_upload")) {
            c0gpw = C0GQ4.LIZIZ;
        } else if (Intrinsics.areEqual(this.R.getValue(), "edit_ai_upload")) {
            c0gpw = C0GQ6.LIZIZ;
        } else {
            c0gpw = C0GQ0.LIZIZ;
        }
        nPPreprocessParams.setAIGCPreprocessDelegate(OptimizeApplyGenericTemplateActionWithProcessKt.LIZ(componentActivity, c0gpw, getCreationData(), genericTemplate2, (InterfaceC1876150yoU) this.T.getValue(), new ALambdaS953S0100000_16(this, 77), true, C0U83.LIZLLL(genericTemplate2), C0U83.LIZ(genericTemplate2), null));
        if (CreationReviewerExtKt.P(getCreationData()) && ((Boolean) AiTemplateAsyncRecoverConfig.LIZ.getValue()).booleanValue()) {
            nPPreprocessParams.setApplyFromAIGCAsyncRecovery(true);
        }
        return nPPreprocessParams;
    }

    public final void T0(boolean z) {
        C650902Zc c650902Zc;
        CKGenericTemplateModel genericTemplateModel;
        DynamicTemplateInfo dynamicTemplateInfo;
        GenericTemplate genericTemplate;
        DynamicTemplateInfo dynamicTemplateInfo2;
        String musicId;
        if (!CreationReviewerExtKt.LJLZ(getCreationData())) {
            return;
        }
        InfiniEditEffectData editPageEffectData = ik().r5().getData().getEditPageEffectData();
        C650902Zc c650902Zc2 = null;
        String musicId2 = null;
        c650902Zc2 = null;
        if (editPageEffectData != null && (dynamicTemplateInfo2 = editPageEffectData.getDynamicTemplateInfo()) != null) {
            AVMusic dynamicTemplateMusic = dynamicTemplateInfo2.getDynamicTemplateMusic();
            if (dynamicTemplateMusic != null) {
                musicId = dynamicTemplateMusic.getMusicId();
            } else {
                musicId = null;
            }
            c650902Zc = new C650902Zc(musicId, dynamicTemplateInfo2.getMusicStartTime(), dynamicTemplateInfo2.getMusicDuration());
        } else {
            c650902Zc = null;
        }
        C650902Zc c650902Zc3 = this.f13349O;
        if (c650902Zc3 != null && Intrinsics.areEqual(c650902Zc3, c650902Zc)) {
            return;
        }
        final InterfaceC741680SwN interfaceC741680SwNR5 = ik().r5();
        SlideGenericTemplateModel slideGenericTemplateModelF0 = F0();
        if (slideGenericTemplateModelF0 == null) {
            return;
        }
        Effect effect = slideGenericTemplateModelF0.getEffect();
        if ((effect == null || (genericTemplate = GenericTemplateExtKt.toGenericTemplate(effect)) == null || (genericTemplateModel = genericTemplate.getGenericTemplateModel()) == null) && (genericTemplateModel = (CKGenericTemplateModel) GsonUtil.fromJson(slideGenericTemplateModelF0.getGenericTemplateStr(), CKGenericTemplateModel.class)) == null) {
            return;
        }
        NPApplyTarget nPApplyTarget = new NPApplyTarget(interfaceC741680SwNR5.getEditor().LIZ.LJIIIZ());
        nPApplyTarget.setNPFillMode(NPFILLMODE.NPCrop);
        if (ExtensionKt.LJIIJ()) {
            nPApplyTarget.setEnableMattingSlotAdapt(true);
        }
        if (z && this.F != null) {
            C2268221DjV.LIZ().LJJJLZIJ();
            AppGenericTemplateService appGenericTemplateService = AppGenericTemplateService.LIZ;
            Long l = this.F;
            Intrinsics.checkNotNull(l);
            appGenericTemplateService.LJIIZILJ(l.longValue(), genericTemplateModel);
        }
        NPPreprocessParams nPPreprocessParamsA0 = A0(new GenericTemplate(genericTemplateModel));
        nPPreprocessParamsA0.setCallback(new NPGenericTemplatePreprocessMaterialCallback() { // from class: X.0ytY
            @Override // com.bytedance.creationkit.jni.NPGenericTemplatePreprocessMaterialCallback
            public final void onSuccess(boolean z2, ArrayList<NPMaterial> arrayList) {
                interfaceC741680SwNR5.getEditor().LIZ.LIZJ();
                interfaceC741680SwNR5.getEditor().LJIJI();
            }
        });
        InfiniEditEffectData editPageEffectData2 = ik().r5().getData().getEditPageEffectData();
        if (editPageEffectData2 != null && (dynamicTemplateInfo = editPageEffectData2.getDynamicTemplateInfo()) != null) {
            AVMusic dynamicTemplateMusic2 = dynamicTemplateInfo.getDynamicTemplateMusic();
            if (dynamicTemplateMusic2 != null) {
                musicId2 = dynamicTemplateMusic2.getMusicId();
            }
            c650902Zc2 = new C650902Zc(musicId2, dynamicTemplateInfo.getMusicStartTime(), dynamicTemplateInfo.getMusicDuration());
        }
        this.f13349O = c650902Zc2;
        C2268221DjV.LIZ().LJJJLZIJ();
        this.F = Long.valueOf(AppGenericTemplateService.LIZ.LJJJJ(genericTemplateModel, nPApplyTarget, nPPreprocessParamsA0));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v57, types: [X.0xe8] */
    /* JADX WARN: Type inference failed for: r0v60, types: [X.0U8B] */
    public GenericTemplateEditComponent(AbstractC2274651Dts parentScene, ObjectContainer diContainer) {
        super(parentScene);
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = "GenericTemplateEditComponent";
        this.c = new C694510R5y<>();
        this.d = new C694510R5y<>();
        this.e = new C694510R5y<>();
        this.f = new C694510R5y<>();
        this.g = C680170QfM.LIZ(diContainer, InterfaceC429780GmT.class);
        this.h = C680170QfM.LIZIZ(diContainer, GenericTemplateCutApi.class);
        C680170QfM.LIZIZ(diContainer, C0UC9.class);
        this.i = C680170QfM.LIZ(diContainer, CreationData.class);
        this.j = C680170QfM.LIZ(diContainer, InfiniWindowsPreviewApi.class);
        this.k = C680170QfM.LIZ(diContainer, InterfaceC429780GmT.class);
        this.l = C680170QfM.LIZIZ(diContainer, InterfaceC740260Su5.class);
        this.f13352m = C680170QfM.LIZIZ(diContainer, C0U7G.class);
        this.n = C680170QfM.LIZIZ(diContainer, InterfaceC1377290lps.class);
        this.o = C680170QfM.LIZIZ(diContainer, C0UCF.class);
        this.p = C680170QfM.LIZIZ(diContainer, EditStickerAdaptApi.class);
        this.q = C680170QfM.LIZIZ(diContainer, InterfaceC767530Twy.class);
        this.r = C680170QfM.LIZIZ(diContainer, C0U7K.class);
        this.s = new ArrayList();
        this.f13353t = new ArrayList();
        this.w = new ArrayList();
        this.x = new ArrayList();
        this.C = new LinkedHashMap();
        this.G = ViewCompat.MEASURED_STATE_MASK;
        this.K = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 941));
        this.L = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 641));
        this.P = TemplateEditPanelEnterFrom.DEFAULT;
        this.Q = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 642));
        this.R = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 643));
        this.S = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 940));
        this.T = LazyKt__LazyJVMKt.lazy(AFLambdaS335S0000000_37.get$arr$(701));
        this.U = AFLambdaS314S0000000_16.get$arr$(776);
        this.V = new ALambdaS868S0100000_37(this, 463);
        this.W = new InterfaceC429700GmL() { // from class: X.0xe8
            @Override // X.InterfaceC429660GmH
            public final void LLIIII() {
            }

            @Override // X.InterfaceC429660GmH
            public final AbstractC694000R3z getPriority() {
                return C0R40.LIZIZ;
            }

            @Override // X.InterfaceC429700GmL
            public final boolean onKeyDown(int i, KeyEvent keyEvent) {
                if (i == 4) {
                    this.a.onCancel();
                    return true;
                }
                return false;
            }
        };
        this.f13350X = LazyKt__LazyJVMKt.lazy(new ALambdaS868S0100000_37(this, 458));
        this.f13351Y = new InterfaceC767380Twj() { // from class: X.0U8B
            @Override // X.InterfaceC767380Twj
            public final void onPlayerEnd(InterfaceC741680SwN pack) {
                Intrinsics.checkNotNullParameter(pack, "pack");
            }

            @Override // X.InterfaceC767380Twj
            public final void onPlayerPause(InterfaceC741680SwN pack) {
                Intrinsics.checkNotNullParameter(pack, "pack");
            }

            @Override // X.InterfaceC767380Twj
            public final void onPlayerReleased(InterfaceC741680SwN pack) {
                Intrinsics.checkNotNullParameter(pack, "pack");
            }

            @Override // X.InterfaceC767380Twj
            public final void onPlayerStart(InterfaceC741680SwN pack) {
                Intrinsics.checkNotNullParameter(pack, "pack");
            }

            @Override // X.InterfaceC767380Twj
            public final void onPlayerPrepared(InterfaceC741680SwN pack) {
                Intrinsics.checkNotNullParameter(pack, "pack");
                C731310Sfe c731310Sfe = this.a.I;
                if (c731310Sfe != null) {
                    INLEMediaRuntime iNLEMediaRuntimeLJ = pack.getEditor().LJIJJ.invoke().LJ();
                    float f = c731310Sfe.LIZLLL;
                    iNLEMediaRuntimeLJ.LJJIIZ(f, f, 0.0f, 0, c731310Sfe.LJIIJ);
                }
            }
        };
        this.Z = new AObjectS289S0100000_29(this, 53);
        this.H0 = new AObjectS290S0100000_36(this, 6);
    }

    public final void U0(NPApplyTarget nPApplyTarget, CKGenericTemplateModel cKGenericTemplateModel, List<? extends NPDynamicSlotInfo> list) {
        CKGenericTemplateModel cKGenericTemplateModel2;
        CKGenericTemplateModel cKGenericTemplateModel3;
        boolean z;
        NPPreprocessParams nPPreprocessParamsDb;
        boolean zN0 = N0();
        C0UCT c0uct = this.z;
        if (c0uct != null) {
            cKGenericTemplateModel2 = c0uct.LIZ;
        } else {
            cKGenericTemplateModel2 = null;
        }
        final boolean zLIZLLL = C0U83.LIZLLL(new GenericTemplate(cKGenericTemplateModel2));
        C0UCT c0uct2 = this.z;
        if (c0uct2 != null) {
            cKGenericTemplateModel3 = c0uct2.LIZ;
        } else {
            cKGenericTemplateModel3 = null;
        }
        final boolean zLIZ = C0U83.LIZ(new GenericTemplate(cKGenericTemplateModel3));
        if (zN0) {
            Status status = Status.PREPROCESS_START;
            this.D = status;
            setState(AFLambdaS371S0000000_16.get$arr$(445));
            C501510Jes.LIZ(600L, new ALambdaS562S0200000_37(this, new TaskStatus(0L, cKGenericTemplateModel.getTemplate_id(), false, status, false, false, Float.valueOf(0.02f), ToolsTemplateLoadingIntervalAigc.LIZ(), true, null, zLIZLLL, zLIZ, true, false, 0), 120));
            z = true;
            nPApplyTarget.setEnableAIGCTask(true);
            final InterfaceC741680SwN interfaceC741680SwNR5 = ik().r5();
            AbstractC1879070ytC abstractC1879070ytC = C1879080ytD.LIZ;
            if (abstractC1879070ytC == null || (nPPreprocessParamsDb = abstractC1879070ytC.LIZJ()) == null) {
                C0U7G c0u7g = (C0U7G) this.f13352m.getValue(this, P0[7]);
                if (c0u7g != null) {
                    nPPreprocessParamsDb = c0u7g.Db(interfaceC741680SwNR5.getData().getUuid());
                } else {
                    nPPreprocessParamsDb = null;
                }
            }
            if (nPPreprocessParamsDb == null) {
                nPPreprocessParamsDb = A0(null);
            }
            AigcTemplateCacheManager.LIZIZ = false;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getPreprocessParams, ");
            sb.append(nPPreprocessParamsDb);
            C545170LJo.LIZ(StringBuilderCache.release(sb));
            nPPreprocessParamsDb.setCallback(new NPGenericTemplatePreprocessMaterialCallback() { // from class: com.ss.android.ugc.aweme.tools.infini.generictemplate.edit.GenericTemplateEditComponent$getPreprocessParams$1$1
                @Override // com.bytedance.creationkit.jni.NPGenericTemplatePreprocessMaterialCallback
                public final void onSuccess(boolean z2, ArrayList<NPMaterial> arrayList) {
                    super.onSuccess(z2, arrayList);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("getPreprocessParams, onSuccess ");
                    sb2.append(arrayList);
                    C545170LJo.LIZ(StringBuilderCache.release(sb2));
                    this.LIZ.D = Status.PREPROCESS_SUCCESS;
                    ThreadExtensionKt.LIZLLL(0L, new ALambdaS16S0220000_37(this.LIZ, zLIZLLL, zLIZ, interfaceC741680SwNR5, 1));
                }

                @Override // com.bytedance.creationkit.jni.NPGenericTemplatePreprocessMaterialCallback
                public final void onFailure(ArrayList<NPMaterial> arrayList, NPError nPError) {
                    Integer numValueOf;
                    super.onFailure(arrayList, nPError);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("getPreprocessParams, onFailure code:");
                    String msg = null;
                    if (nPError != null) {
                        numValueOf = Integer.valueOf(nPError.getCode());
                    } else {
                        numValueOf = null;
                    }
                    sb2.append(numValueOf);
                    sb2.append(" msg:");
                    if (nPError != null) {
                        msg = nPError.getMsg();
                    }
                    sb2.append(msg);
                    String msg2 = StringBuilderCache.release(sb2);
                    Intrinsics.checkNotNullParameter(msg2, "msg");
                    ToolsLogUtil.e(ToolsLogBusiness.PixelPlastic.INSTANCE, msg2);
                    this.LIZ.D = Status.PREPROCESS_FAIL;
                    ThreadExtensionKt.LIZLLL(0L, new ALambdaS16S0220000_37(this.LIZ, zLIZLLL, zLIZ, interfaceC741680SwNR5, 0));
                }
            });
        } else {
            z = true;
            nPPreprocessParamsDb = null;
        }
        InterfaceC741680SwN interfaceC741680SwNR52 = ik().r5();
        C2268221DjV.LIZ().LJJJLZIJ();
        Long lLJII = AppGenericTemplateService.LIZ.LJII(nPApplyTarget, cKGenericTemplateModel, new ArrayList(list), nPPreprocessParamsDb, false, z);
        this.E = lLJII;
        if (lLJII != null) {
            lLJII.longValue();
            if (!N0()) {
                lLJII.longValue();
                interfaceC741680SwNR52.getEditor().LIZ.LIZJ();
                interfaceC741680SwNR52.getEditor().LJIJI();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x00db  */
    @Override // X.InterfaceC772540UCb
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void uV0(X.C0UCT r22, X.C767190TwQ r23, com.ss.android.ugc.aweme.tools.infini.generictemplate.edit.TemplateEditPanelEnterFrom r24) {
        /*
            Method dump skipped, instructions count: 723
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.generictemplate.edit.GenericTemplateEditComponent.uV0(X.0UCT, X.0TwQ, com.ss.android.ugc.aweme.tools.infini.generictemplate.edit.TemplateEditPanelEnterFrom):void");
    }
}
