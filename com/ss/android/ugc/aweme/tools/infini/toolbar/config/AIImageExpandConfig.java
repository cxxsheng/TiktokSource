package com.ss.android.ugc.aweme.tools.infini.toolbar.config;

import X.C0GLT;
import X.C0RDW;
import X.C0U8H;
import X.C0U93;
import X.C0UCM;
import X.C1374920lm3;
import X.C181000g1;
import X.C425560Gff;
import X.C676260QXt;
import X.C677850Qbc;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C694510R5y;
import X.C759160TjT;
import X.C760300TlJ;
import X.C760560Tlj;
import X.C760580Tll;
import X.C768780Tyz;
import X.InterfaceC418310GLq;
import X.InterfaceC419010GOi;
import X.InterfaceC740260Su5;
import X.InterfaceC741680SwN;
import X.InterfaceC756060TeT;
import X.InterfaceC761440Tn9;
import X.InterfaceC761450TnA;
import X.InterfaceC764920Tsl;
import X.InterfaceC767530Twy;
import Y.AObjectS288S0100000_18;
import android.content.Context;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackDataReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.aicommon.InfiniAIEditConflictType;
import com.ss.android.ugc.aweme.shortvideo.infini.utils.InfiniMobUtils;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.sticker.template.TaskStatus;
import com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration;
import com.ss.android.ugc.aweme.tools.biz.render.InfiniPackMode;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.aweme.tools.infini.toolbar.guide.AIImageExpandGuideManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.gamora.editor.effectsticker.EditSlideSlipBottomStickerApi;
import com.ss.android.ugc.gamora.editor.toolbar.optimize.OptimizeEditToolbarLocalPosition;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS902S0100000_18;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import t.TimonTransmit;

/* loaded from: classes11.dex */
public final class AIImageExpandConfig extends AbsToolbarItemConfiguration {
    public static final /* synthetic */ KProperty<Object>[] F;
    public final AObjectS288S0100000_18 A;
    public final AObjectS288S0100000_18 B;
    public final AObjectS288S0100000_18 C;
    public final AObjectS288S0100000_18 D;
    public final AObjectS288S0100000_18 E;

    /* renamed from: m, reason: collision with root package name */
    public final ObjectContainer f13549m;
    public final LifecycleOwner n;
    public final C680150QfK o;
    public final C680160QfL p;
    public final C680150QfK q;
    public final C680160QfL r;
    public final C680160QfL s;

    /* renamed from: t, reason: collision with root package name */
    public final C680160QfL f13550t;
    public final C680160QfL u;
    public boolean v;
    public boolean w;
    public boolean x;
    public final AObjectS288S0100000_18 y;
    public final AObjectS288S0100000_18 z;

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final int LJJIIZI() {
        return R.string.__res_0x7f114e49;
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final int LJJJ() {
        return R.string.__res_0x7f114e49;
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final C0RDW LJJIJIL() {
        return OptimizeEditToolbarLocalPosition.AI_IMAGE_EXPAND;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.f13549m;
    }

    public final CreationData LJJJJ() {
        return (CreationData) this.q.getValue(this, F[4]);
    }

    public final InterfaceC761450TnA LJJJJIZL() {
        return (InterfaceC761450TnA) this.p.getValue(this, F[1]);
    }

    public final InfiniWindowsPreviewApi LJJJJJ() {
        return (InfiniWindowsPreviewApi) this.o.getValue(this, F[0]);
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final int LJJIJIIJI() {
        if (C760580Tll.LJIILL(LJJJJJ().r5())) {
            return R.drawable.__res_0x7f08326e;
        }
        return R.drawable.__res_0x7f08326d;
    }

    public final int LJJJJI() {
        if (C760580Tll.LJIILL(LJJJJJ().r5())) {
            return 2;
        }
        return 3;
    }

    public final void LJJJJJL() {
        if (this.x) {
            Lazy lazy = AIImageExpandGuideManager.LIZ;
            C425560Gff c425560Gff = AIImageExpandGuideManager.LIZIZ;
            if (c425560Gff != null) {
                c425560Gff.LIZIZ();
            }
            this.x = false;
        }
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final boolean LJFF() {
        if (((Keva) AIImageExpandGuideManager.LIZ.getValue()).getBoolean("key_show", false) || LJJJJJ().r5().getMode() != InfiniPackMode.SINGLE_IMAGE) {
            return false;
        }
        return true;
    }

    public final void LJJJJLI() {
        InterfaceC761440Tn9 interfaceC761440Tn9 = (InterfaceC761440Tn9) this.u.getValue(this, F[8]);
        if (interfaceC761440Tn9 != null && interfaceC761440Tn9.YH(LJJJJJ().r5(), InfiniAIEditConflictType.AI_EXPAND)) {
            LIZJ(0, true);
            return;
        }
        if (!C760560Tlj.LIZLLL(LJJJJ(), LJJJJJ().r5())) {
            LIZJ(0, true);
        } else {
            LIZJ(LJJJJI(), true);
        }
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(AIImageExpandConfig.class, "previewApi", "getPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(AIImageExpandConfig.class, "imageExpandApi", "getImageExpandApi()Lcom/ss/android/ugc/aweme/tools/infini/aiediting/AIImageExpandApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(AIImageExpandConfig.class, "slideEffectApi", "getSlideEffectApi()Lcom/ss/android/ugc/gamora/editor/effectsticker/EditSlideSlipBottomStickerApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(AIImageExpandConfig.class, "infiniSlideGroupApi", "getInfiniSlideGroupApi()Lcom/ss/android/ugc/gamora/editor/effectsticker/InfiniSlideGroupApi;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(AIImageExpandConfig.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(AIImageExpandConfig.class, "uiAreaManager", "getUiAreaManager()Lcom/ss/android/ugc/aweme/tools/infini/core/container/UIAreaManagerApi;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(AIImageExpandConfig.class, "templateLoadingApi", "getTemplateLoadingApi()Lcom/ss/android/ugc/aweme/tools/infini/imagetemplate/ui/TemplateLoadingApi;", 0);
        Reflection.property1(propertyReference1Impl7);
        PropertyReference1Impl propertyReference1Impl8 = new PropertyReference1Impl(AIImageExpandConfig.class, "syncAICreationApi", "getSyncAICreationApi()Lcom/ss/android/ugc/aweme/tools/infini/effect/ai/InfiniAICreationNewApi;", 0);
        Reflection.property1(propertyReference1Impl8);
        PropertyReference1Impl propertyReference1Impl9 = new PropertyReference1Impl(AIImageExpandConfig.class, "infiniAiEditConflictApi", "getInfiniAiEditConflictApi()Lcom/ss/android/ugc/aweme/tools/infini/aiediting/InfiniAIEditConflictApi;", 0);
        Reflection.property1(propertyReference1Impl9);
        F = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7, propertyReference1Impl8, propertyReference1Impl9};
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final void LJIIL() {
        C0U93 c0u93LIZLLL;
        C1374920lm3 c1374920lm3LJ;
        MutableLiveData mutableLiveDataE61;
        InterfaceC761450TnA interfaceC761450TnALJJJJIZL = LJJJJIZL();
        if (interfaceC761450TnALJJJJIZL != null && (mutableLiveDataE61 = interfaceC761450TnALJJJJIZL.e61()) != null) {
            mutableLiveDataE61.observe(this.n, this.y);
        }
        LJIIJ().K40().observe(this.n, this.C);
        InterfaceC767530Twy interfaceC767530Twy = (InterfaceC767530Twy) this.r.getValue(this, F[5]);
        if (interfaceC767530Twy != null && (c0u93LIZLLL = C768780Tyz.LIZLLL(interfaceC767530Twy)) != null && (c1374920lm3LJ = c0u93LIZLLL.LJ()) != null) {
            C768780Tyz.LIZ(c1374920lm3LJ, this.n, this.D);
        }
        C0UCM c0ucmLJIIJ = LJIIJ();
        OptimizeEditToolbarLocalPosition optimizeEditToolbarLocalPosition = OptimizeEditToolbarLocalPosition.AI_IMAGE_EXPAND;
        MutableLiveData mutableLiveDataSK0 = c0ucmLJIIJ.SK0(optimizeEditToolbarLocalPosition);
        if (mutableLiveDataSK0 != null) {
            mutableLiveDataSK0.observe(this.n, this.E);
        }
        Object objLJII = this.f13549m.LJII(null, InterfaceC419010GOi.class);
        Intrinsics.checkNotNullExpressionValue(objLJII, "this.get(ALSInternalLazy…ApiComponent::class.java)");
        ((InterfaceC419010GOi) objLJII).IE0(InterfaceC764920Tsl.class, new ALambdaS902S0100000_18(this, 798));
        Object objLJII2 = this.f13549m.LJII(null, InterfaceC419010GOi.class);
        Intrinsics.checkNotNullExpressionValue(objLJII2, "this.get(ALSInternalLazy…ApiComponent::class.java)");
        ((InterfaceC419010GOi) objLJII2).IE0(InterfaceC761440Tn9.class, new ALambdaS902S0100000_18(this, 799));
        MutableLiveData mutableLiveDataBf1 = LJIIJ().Bf1(optimizeEditToolbarLocalPosition);
        if (mutableLiveDataBf1 != null) {
            mutableLiveDataBf1.observe(this.n, this.B);
        }
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final boolean LJJJI() {
        if (!C181000g1.LIZ()) {
            LJJJJJL();
            return false;
        }
        Object objLJII = this.f13549m.LJII(null, InterfaceC419010GOi.class);
        Intrinsics.checkNotNullExpressionValue(objLJII, "this.get(ALSInternalLazy…ApiComponent::class.java)");
        ((InterfaceC419010GOi) objLJII).B41(C0GLT.class);
        Object objLJII2 = this.f13549m.LJII(null, InterfaceC419010GOi.class);
        Intrinsics.checkNotNullExpressionValue(objLJII2, "this.get(ALSInternalLazy…ApiComponent::class.java)");
        InterfaceC756060TeT interfaceC756060TeT = (InterfaceC756060TeT) ((InterfaceC419010GOi) objLJII2).B41(InterfaceC756060TeT.class);
        if (interfaceC756060TeT != null) {
            interfaceC756060TeT.N91();
        }
        boolean zLIZIZ = C760300TlJ.LIZIZ(LJJJJJ().r5().getData());
        if (this.v) {
            if (C760560Tlj.LIZJ(LJJJJ(), LJJJJJ().r5())) {
                if (C760560Tlj.LIZLLL(LJJJJ(), LJJJJJ().r5()) && ((interfaceC756060TeT == null || (!interfaceC756060TeT.N91())) && C760560Tlj.LJ(LJJJJ()) && !CreationReviewerExtKt.LLLZ(LJJJJ()) && !CreationReviewerExtKt.LLJLILLLLZIIL(LJJJJ()) && !zLIZIZ)) {
                    return true;
                }
            }
        }
        LJJJJJL();
        return false;
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final void LJIIJJI(int i) {
        LJJJJJL();
    }

    public final boolean LJJJJL(InterfaceC741680SwN interfaceC741680SwN) {
        boolean z;
        boolean z2;
        if ((interfaceC741680SwN.getMode() == InfiniPackMode.SINGLE_IMAGE || InfiniPackDataReviewerExtKt.LJJLIIIIJ(interfaceC741680SwN.getData())) && !CreationReviewerExtKt.LLIILII(LJJJJ())) {
            z = true;
        } else {
            z = false;
        }
        if (interfaceC741680SwN.getData().getEraseData().getClickEraseSure() && C760580Tll.LJIILL(interfaceC741680SwN)) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (z && z2) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final void onClick(View view) {
        boolean z;
        String str;
        String strJx;
        C694510R5y<TaskStatus> c694510R5yEO;
        TaskStatus taskStatusLIZLLL;
        super.onClick(view);
        C680160QfL c680160QfL = this.f13550t;
        KProperty<?>[] kPropertyArr = F;
        InterfaceC418310GLq interfaceC418310GLq = (InterfaceC418310GLq) c680160QfL.getValue(this, kPropertyArr[7]);
        boolean z2 = false;
        if (interfaceC418310GLq != null && interfaceC418310GLq.Jk()) {
            z = true;
        } else {
            z = false;
        }
        Boolean boolValueOf = null;
        String strUz0 = null;
        Context context = null;
        boolValueOf = null;
        boolValueOf = null;
        if (z) {
            FragmentActivity fragmentActivityLJI = LJI();
            C677850Qbc c677850Qbc = new C677850Qbc();
            InterfaceC418310GLq interfaceC418310GLq2 = (InterfaceC418310GLq) this.f13550t.getValue(this, kPropertyArr[7]);
            if (interfaceC418310GLq2 != null) {
                strUz0 = interfaceC418310GLq2.uz0();
            }
            c677850Qbc.LIZ.LIZ = strUz0;
            c677850Qbc.LIZ.LIZJ = new C676260QXt(17, 0.0d, 6);
            CreativeStyleToastFactory.LIZ(fragmentActivityLJI, c677850Qbc).show();
            return;
        }
        if (CreationReviewerExtKt.LJLLJ(LJJJJ())) {
            if (view != null) {
                context = view.getContext();
            }
            CreativeStyleToastFactory.LIZJ(context, "当前效果暂不支持使用AI扩图功能");
            return;
        }
        InterfaceC740260Su5 interfaceC740260Su5 = (InterfaceC740260Su5) this.s.getValue(this, kPropertyArr[6]);
        if (interfaceC740260Su5 != null && (c694510R5yEO = interfaceC740260Su5.eO()) != null && (taskStatusLIZLLL = c694510R5yEO.LIZLLL()) != null) {
            boolValueOf = Boolean.valueOf(taskStatusLIZLLL.isGenericPreprocessing());
        }
        if (C759160TjT.LIZLLL(boolValueOf)) {
            CreativeStyleToastFactory.LIZJ(LJI(), "模板应用中，此功能不可使用");
            return;
        }
        if (LJJJJIZL() == null) {
            return;
        }
        InterfaceC761450TnA interfaceC761450TnALJJJJIZL = LJJJJIZL();
        Intrinsics.checkNotNull(interfaceC761450TnALJJJJIZL);
        Integer num = (Integer) interfaceC761450TnALJJJJIZL.e61().getValue();
        if (num != null && num.intValue() == 1) {
            z2 = true;
        }
        InfiniMobUtils.Companion.EventBuilder eventBuilderLIZ = InfiniMobUtils.Companion.LIZ(LJJJJ());
        eventBuilderLIZ.LIZJ();
        eventBuilderLIZ.LIZ();
        eventBuilderLIZ.LIZIZ();
        InfiniMobUtils.Companion.EventBuilder.LIZLLL(eventBuilderLIZ);
        InfiniMobUtils.Companion.EventBuilder.LJIIIZ(eventBuilderLIZ);
        eventBuilderLIZ.LJ();
        if (z2) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        eventBuilderLIZ.LJII("status", str);
        eventBuilderLIZ.LJFF("click_ai_expand_entrance");
        Integer num2 = (Integer) this.b.getValue();
        if (num2 != null && num2.intValue() == 0) {
            InterfaceC761440Tn9 interfaceC761440Tn9 = (InterfaceC761440Tn9) this.u.getValue(this, kPropertyArr[8]);
            if (interfaceC761440Tn9 != null && (strJx = interfaceC761440Tn9.Jx(LJJJJJ().r5(), InfiniAIEditConflictType.AI_EXPAND)) != null) {
                CreativeStyleToastFactory.LIZJ(LJI(), strJx);
                return;
            }
            return;
        }
        InterfaceC761450TnA interfaceC761450TnALJJJJIZL2 = LJJJJIZL();
        Intrinsics.checkNotNull(interfaceC761450TnALJJJJIZL2);
        Integer num3 = (Integer) interfaceC761450TnALJJJJIZL2.e61().getValue();
        if (num3 != null && num3.intValue() == 1) {
            InterfaceC761450TnA interfaceC761450TnALJJJJIZL3 = LJJJJIZL();
            if (interfaceC761450TnALJJJJIZL3 != null) {
                interfaceC761450TnALJJJJIZL3.zy();
                return;
            }
            return;
        }
        InterfaceC761450TnA interfaceC761450TnALJJJJIZL4 = LJJJJIZL();
        if (interfaceC761450TnALJJJJIZL4 == null) {
            return;
        }
        interfaceC761450TnALJJJJIZL4.DT0();
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final boolean LJJ(SmartImageView smartImageView, View view) {
        if (this.w) {
            return false;
        }
        Lazy lazy = AIImageExpandGuideManager.LIZ;
        if (!((Keva) lazy.getValue()).getBoolean("key_show", false) && smartImageView != null) {
            FragmentActivity activity = LJI();
            Intrinsics.checkNotNullParameter(activity, "activity");
            if (!((Keva) lazy.getValue()).getBoolean("key_show", false)) {
                C425560Gff c425560Gff = AIImageExpandGuideManager.LIZIZ;
                if (c425560Gff != null) {
                    c425560Gff.LIZ();
                }
                C425560Gff c425560Gff2 = new C425560Gff(1031);
                AIImageExpandGuideManager.LIZIZ = c425560Gff2;
                c425560Gff2.LIZJ(activity, smartImageView, null, "AI扩图");
                ((Keva) lazy.getValue()).storeBoolean("key_show", true);
                this.x = true;
                TimonTransmit.android_view_View_postDelayed(smartImageView, new Runnable() { // from class: X.0Ty1
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.LJJJJJL();
                    }
                }, PageSessionHandleDelay.DEFAULT);
            }
        }
        return this.x;
    }

    public AIImageExpandConfig(LifecycleOwner lifecycleOwner, ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        this.f13549m = diContainer;
        this.n = lifecycleOwner;
        this.o = C680170QfM.LIZ(diContainer, InfiniWindowsPreviewApi.class);
        this.p = C680170QfM.LIZIZ(diContainer, InterfaceC761450TnA.class);
        C680170QfM.LIZIZ(diContainer, EditSlideSlipBottomStickerApi.class);
        C680170QfM.LIZIZ(diContainer, C0U8H.class);
        this.q = C680170QfM.LIZ(diContainer, CreationData.class);
        this.r = C680170QfM.LIZIZ(diContainer, InterfaceC767530Twy.class);
        this.s = C680170QfM.LIZIZ(diContainer, InterfaceC740260Su5.class);
        this.f13550t = C680170QfM.LIZIZ(diContainer, InterfaceC418310GLq.class);
        this.u = C680170QfM.LIZIZ(diContainer, InterfaceC761440Tn9.class);
        this.v = true;
        this.y = new AObjectS288S0100000_18(this, 159);
        new AObjectS288S0100000_18(this, 157);
        this.z = new AObjectS288S0100000_18(this, 156);
        this.A = new AObjectS288S0100000_18(this, 154);
        this.B = new AObjectS288S0100000_18(this, BalanceExecutionNormalLow.ID);
        this.C = new AObjectS288S0100000_18(this, 161);
        this.D = new AObjectS288S0100000_18(this, 153);
        this.E = new AObjectS288S0100000_18(this, 158);
    }
}
