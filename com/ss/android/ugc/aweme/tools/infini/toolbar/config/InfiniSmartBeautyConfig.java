package com.ss.android.ugc.aweme.tools.infini.toolbar.config;

import X.C0RDW;
import X.C0UCM;
import X.C1473905j4;
import X.C207900kM;
import X.C2268221DjV;
import X.C425560Gff;
import X.C429210GlY;
import X.C513120Jxb;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C694510R5y;
import X.C760300TlJ;
import X.InterfaceC419010GOi;
import X.InterfaceC730560SeR;
import X.InterfaceC731710SgI;
import X.InterfaceC760660Tlt;
import X.InterfaceC761440Tn9;
import X.InterfaceC764340Trp;
import X.InterfaceC768240Ty7;
import X.InterfaceC768280TyB;
import Y.AObjectS156S0100000_18;
import Y.AObjectS288S0100000_18;
import android.content.Context;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.keva.Keva;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.property.EditPageSmartBeautyToolbarText;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackDataReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.aicommon.InfiniAIEditConflictType;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration;
import com.ss.android.ugc.aweme.tools.biz.render.InfiniPackMode;
import com.ss.android.ugc.aweme.tools.infini.aienhance.utils.AIEnhanceSupportCheck;
import com.ss.android.ugc.aweme.tools.infini.aienhance.utils.AIEnhanceSwitch;
import com.ss.android.ugc.aweme.tools.infini.aienhance.utils.EnhanceBasicCommonConfig;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.aweme.tools.infini.mob.InfiniEditPageMobKt;
import com.ss.android.ugc.aweme.tools.infini.toolbar.guide.SmartBeautyLeftGuideManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.gamora.editor.toolbar.optimize.OptimizeEditToolbarLocalPosition;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS316S0000000_18;
import kotlin.jvm.internal.ALambdaS849S0100000_18;
import kotlin.jvm.internal.ALambdaS902S0100000_18;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import t.TimonTransmit;

/* loaded from: classes11.dex */
public final class InfiniSmartBeautyConfig extends AbsToolbarItemConfiguration {
    public static final /* synthetic */ KProperty<Object>[] D;
    public final AObjectS156S0100000_18 A;
    public final AObjectS156S0100000_18 B;
    public final AObjectS156S0100000_18 C;

    /* renamed from: m, reason: collision with root package name */
    public final ObjectContainer f13568m;
    public final LifecycleOwner n;
    public final C680160QfL o;
    public final C680160QfL p;
    public final C680160QfL q;
    public final C680160QfL r;
    public final C680150QfK s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f13569t;
    public boolean u;
    public final C680150QfK v;
    public final C680160QfL w;
    public final C680150QfK x;
    public final Lazy y;
    public final AObjectS156S0100000_18 z;

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final int LJJIIZI() {
        return R.string.__res_0x7f11846f;
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final C0RDW LJJIJIL() {
        return OptimizeEditToolbarLocalPosition.SMART_BEAUTY;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.f13568m;
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final int LJJJ() {
        if (!C207900kM.LIZ()) {
            return R.string.__res_0x7f11846f;
        }
        return R.string.__res_0x7f110760;
    }

    public final CreationData LJJJJIZL() {
        return (CreationData) this.s.getValue(this, D[4]);
    }

    public final InterfaceC768240Ty7 LJJJJJ() {
        return (InterfaceC768240Ty7) this.r.getValue(this, D[3]);
    }

    public final InfiniWindowsPreviewApi LJJJJJL() {
        return (InfiniWindowsPreviewApi) this.x.getValue(this, D[7]);
    }

    public final InterfaceC768280TyB LJJJJL() {
        return (InterfaceC768280TyB) this.p.getValue(this, D[1]);
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final boolean LJFF() {
        return !((Keva) SmartBeautyLeftGuideManager.LIZ.getValue()).getBoolean("key_show", false);
    }

    public final void LJJJJLI() {
        if (this.u) {
            Lazy lazy = SmartBeautyLeftGuideManager.LIZ;
            C425560Gff c425560Gff = SmartBeautyLeftGuideManager.LIZIZ;
            if (c425560Gff != null) {
                c425560Gff.LIZIZ();
            }
            this.u = false;
        }
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final int LJJIJIIJI() {
        if (!LJJJJJL().r5().getData().getSmartBeautyData().isSmartBeauty() && !LJJJJLL()) {
            return R.drawable.__res_0x7f083313;
        }
        return R.drawable.__res_0x7f083315;
    }

    public final boolean LJJJJLL() {
        InterfaceC768280TyB interfaceC768280TyBLJJJJL;
        InterfaceC768240Ty7 interfaceC768240Ty7LJJJJJ;
        if ((((EnhanceBasicCommonConfig) LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 808)).getValue()).getEnable() && AIEnhanceSwitch.LJ()) || (((interfaceC768280TyBLJJJJL = LJJJJL()) != null && interfaceC768280TyBLJJJJL.Lh0()) || (interfaceC768240Ty7LJJJJJ = LJJJJJ()) == null || !interfaceC768240Ty7LJJJJJ.Zv())) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final void LJIIL() {
        LiveData<C429210GlY> liveDataEc;
        C0UCM c0ucmLJIIJ = LJIIJ();
        OptimizeEditToolbarLocalPosition optimizeEditToolbarLocalPosition = OptimizeEditToolbarLocalPosition.SMART_BEAUTY;
        MutableLiveData mutableLiveDataBd1 = c0ucmLJIIJ.bd1(optimizeEditToolbarLocalPosition);
        if (mutableLiveDataBd1 != null) {
            mutableLiveDataBd1.observe(this.n, this.A);
        }
        MutableLiveData mutableLiveDataBf1 = LJIIJ().Bf1(optimizeEditToolbarLocalPosition);
        if (mutableLiveDataBf1 != null) {
            mutableLiveDataBf1.observe(this.n, this.B);
        }
        MutableLiveData mutableLiveDataSK0 = LJIIJ().SK0(optimizeEditToolbarLocalPosition);
        if (mutableLiveDataSK0 != null) {
            mutableLiveDataSK0.observe(this.n, this.C);
        }
        InfiniWindowsPreviewApi infiniWindowsPreviewApi = (InfiniWindowsPreviewApi) this.v.getValue(this, D[5]);
        if (infiniWindowsPreviewApi != null && (liveDataEc = infiniWindowsPreviewApi.Ec()) != null) {
            liveDataEc.observe(this.n, new C513120Jxb(new ALambdaS902S0100000_18(this, 809)));
        }
        Object objLJII = this.f13568m.LJII(null, InterfaceC419010GOi.class);
        Intrinsics.checkNotNullExpressionValue(objLJII, "this.get(ALSInternalLazy…ApiComponent::class.java)");
        ((InterfaceC419010GOi) objLJII).IE0(InterfaceC761440Tn9.class, new ALambdaS902S0100000_18(this, 808));
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final boolean LJJJI() {
        InterfaceC730560SeR interfaceC730560SeR;
        if (AIEnhanceSupportCheck.LIZ(LJJJJIZL(), LJJJJJL().r5()) || !this.f13569t || ((CreationReviewerExtKt.LLJJI(LJJJJIZL()) && !CreationReviewerExtKt.LLJILLL(LJJJJIZL())) || (((interfaceC730560SeR = (InterfaceC730560SeR) this.o.getValue(this, D[0])) != null && interfaceC730560SeR.xs()) || C760300TlJ.LIZIZ(LJJJJJL().r5().getData())))) {
            return false;
        }
        return true;
    }

    public final void LJJJJZ() {
        if (!LJJJJLL()) {
            LJJJJI(false);
            return;
        }
        InterfaceC761440Tn9 interfaceC761440Tn9 = (InterfaceC761440Tn9) this.q.getValue(this, D[2]);
        if (interfaceC761440Tn9 != null && interfaceC761440Tn9.YH(LJJJJJL().r5(), InfiniAIEditConflictType.AI_ENHANCE)) {
            LJJJJI(true);
        } else if (LJJJJJL().r5().getMode() != InfiniPackMode.SINGLE_IMAGE && !InfiniPackDataReviewerExtKt.LJJLIIIIJ(LJJJJJL().r5().getData())) {
            LJJJJI(true);
        } else {
            LJJJJI(false);
        }
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(InfiniSmartBeautyConfig.class, "enhanceApi", "getEnhanceApi()Lcom/ss/android/ugc/aweme/tools/infini/enhancehdr/InfiniEnhanceHDRApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(InfiniSmartBeautyConfig.class, "smartBeautyApi", "getSmartBeautyApi()Lcom/ss/android/ugc/aweme/tools/infini/smartbeauty/InfiniSmartBeautyApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(InfiniSmartBeautyConfig.class, "infiniAiEditConflictApi", "getInfiniAiEditConflictApi()Lcom/ss/android/ugc/aweme/tools/infini/aiediting/InfiniAIEditConflictApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(InfiniSmartBeautyConfig.class, "enhanceCompatDraftApi", "getEnhanceCompatDraftApi()Lcom/ss/android/ugc/aweme/tools/infini/aienhance/draft/EditAiEnhanceCompatDraftApi;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(InfiniSmartBeautyConfig.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(InfiniSmartBeautyConfig.class, "infiniWindowsPreviewApi", "getInfiniWindowsPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(InfiniSmartBeautyConfig.class, "globalGestureApi", "getGlobalGestureApi()Lcom/ss/android/ugc/aweme/tools/infini/core/root/GlobalGestureApi;", 0);
        Reflection.property1(propertyReference1Impl7);
        PropertyReference1Impl propertyReference1Impl8 = new PropertyReference1Impl(InfiniSmartBeautyConfig.class, "previewApi", "getPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl8);
        PropertyReference1Impl propertyReference1Impl9 = new PropertyReference1Impl(InfiniSmartBeautyConfig.class, "imageTemplateApi", "getImageTemplateApi()Lcom/ss/android/ugc/aweme/tools/infini/imagetemplate/InfiniImageTemplateApi;", 0);
        Reflection.property1(propertyReference1Impl9);
        PropertyReference1Impl propertyReference1Impl10 = new PropertyReference1Impl(InfiniSmartBeautyConfig.class, "cropSupportDataApi", "getCropSupportDataApi()Lcom/ss/android/ugc/aweme/tools/infini/aienhance/utils/CropSupportDataApi;", 0);
        Reflection.property1(propertyReference1Impl10);
        D = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7, propertyReference1Impl8, propertyReference1Impl9, propertyReference1Impl10};
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final void LJIIJJI(int i) {
        LJJJJLI();
    }

    public final void LJJJJI(boolean z) {
        int i;
        if (z) {
            i = 0;
        } else if (!LJJJJJL().r5().getData().getSmartBeautyData().isSmartBeauty() && !LJJJJLL()) {
            i = 3;
        } else {
            i = 2;
        }
        LIZJ(i, true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final void onClick(View view) {
        int i;
        int i2;
        Integer num;
        InterfaceC761440Tn9 interfaceC761440Tn9;
        String strJx;
        super.onClick(view);
        if (LJJJJL() != null && (num = (Integer) this.b.getValue()) != null && num.intValue() == 0) {
            if (LJJJJLL() && (interfaceC761440Tn9 = (InterfaceC761440Tn9) this.q.getValue(this, D[2])) != null && (strJx = interfaceC761440Tn9.Jx(LJJJJJL().r5(), InfiniAIEditConflictType.AI_ENHANCE)) != null) {
                CreativeStyleToastFactory.LIZJ(LJI(), strJx);
                return;
            }
            return;
        }
        InterfaceC768280TyB interfaceC768280TyBLJJJJL = LJJJJL();
        Intrinsics.checkNotNull(interfaceC768280TyBLJJJJL);
        boolean z = !interfaceC768280TyBLJJJJL.Lh0();
        if (LJJJJLL()) {
            InterfaceC768240Ty7 interfaceC768240Ty7LJJJJJ = LJJJJJ();
            if (interfaceC768240Ty7LJJJJJ != null) {
                interfaceC768240Ty7LJJJJJ.KZ();
                return;
            }
            return;
        }
        if (z) {
            if (view != null) {
                Context context = view.getContext();
                if (!C207900kM.LIZ()) {
                    i2 = R.string.__res_0x7f118472;
                } else {
                    i2 = R.string.__res_0x7f110762;
                }
                C1473905j4.LIZ(view, context.getString(i2));
            }
        } else if (view != null) {
            Context context2 = view.getContext();
            if (!C207900kM.LIZ()) {
                i = R.string.__res_0x7f118471;
            } else {
                i = R.string.__res_0x7f110761;
            }
            C1473905j4.LIZ(view, context2.getString(i));
        }
        LJJJJ(z, true);
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final CharSequence LJJIZ(int i, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return (String) EditPageSmartBeautyToolbarText.LIZ.getValue();
    }

    public final void LJJJJ(boolean z, boolean z2) {
        int i;
        InterfaceC768280TyB interfaceC768280TyBLJJJJL = LJJJJL();
        if (interfaceC768280TyBLJJJJL != null) {
            interfaceC768280TyBLJJJJL.Ko0(z);
        }
        if (z) {
            i = 2;
        } else {
            i = 3;
        }
        LIZJ(i, true);
        if (z2) {
            InfiniEditPageMobKt.LIZJ(C2268221DjV.LIZ().LJJIIJ().LJJJI(null, LJJJJIZL()), false);
        }
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final boolean LJJ(SmartImageView smartImageView, View view) {
        C694510R5y c694510R5yF21;
        if (smartImageView != null) {
            Lazy lazy = SmartBeautyLeftGuideManager.LIZ;
            FragmentActivity activity = LJI();
            Intrinsics.checkNotNullParameter(activity, "activity");
            Lazy lazy2 = SmartBeautyLeftGuideManager.LIZ;
            if (!((Keva) lazy2.getValue()).getBoolean("key_show", false)) {
                C425560Gff c425560Gff = SmartBeautyLeftGuideManager.LIZIZ;
                if (c425560Gff != null) {
                    c425560Gff.LIZ();
                }
                C425560Gff c425560Gff2 = new C425560Gff(1030);
                SmartBeautyLeftGuideManager.LIZIZ = c425560Gff2;
                c425560Gff2.LIZJ(activity, smartImageView, view, "画质增强");
                ((Keva) lazy2.getValue()).storeBoolean("key_show", true);
                this.u = true;
                CreativeMonitorExperiment.LJII("new_button_notice_show", new ALambdaS902S0100000_18(this, 810));
                TimonTransmit.android_view_View_postDelayed(smartImageView, new Runnable() { // from class: X.0TyA
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.LJJJJLI();
                    }
                }, PageSessionHandleDelay.DEFAULT);
                InterfaceC760660Tlt interfaceC760660Tlt = (InterfaceC760660Tlt) this.w.getValue(this, D[6]);
                if (interfaceC760660Tlt != null && (c694510R5yF21 = interfaceC760660Tlt.f21()) != null) {
                    c694510R5yF21.observe(this.n, new AObjectS288S0100000_18(this, 163));
                }
            }
        }
        return this.u;
    }

    public InfiniSmartBeautyConfig(LifecycleOwner lifecycleOwner, ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        this.f13568m = diContainer;
        this.n = lifecycleOwner;
        this.o = C680170QfM.LIZIZ(diContainer, InterfaceC730560SeR.class);
        this.p = C680170QfM.LIZIZ(diContainer, InterfaceC768280TyB.class);
        this.q = C680170QfM.LIZIZ(diContainer, InterfaceC761440Tn9.class);
        this.r = C680170QfM.LIZIZ(diContainer, InterfaceC768240Ty7.class);
        this.s = C680170QfM.LIZ(diContainer, CreationData.class);
        this.f13569t = true;
        this.v = C680170QfM.LIZ(diContainer, InfiniWindowsPreviewApi.class);
        this.w = C680170QfM.LIZIZ(diContainer, InterfaceC760660Tlt.class);
        this.x = C680170QfM.LIZ(diContainer, InfiniWindowsPreviewApi.class);
        C680170QfM.LIZIZ(diContainer, InterfaceC731710SgI.class);
        C680170QfM.LIZIZ(diContainer, InterfaceC764340Trp.class);
        this.y = LazyKt__LazyJVMKt.lazy(AFLambdaS316S0000000_18.get$arr$(670));
        this.z = new AObjectS156S0100000_18(this, 39);
        this.A = new AObjectS156S0100000_18(this, 42);
        this.B = new AObjectS156S0100000_18(this, 48);
        this.C = new AObjectS156S0100000_18(this, 45);
    }
}
