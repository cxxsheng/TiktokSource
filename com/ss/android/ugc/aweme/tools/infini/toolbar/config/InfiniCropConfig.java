package com.ss.android.ugc.aweme.tools.infini.toolbar.config;

import X.AbstractC2274651Dts;
import X.C0RDW;
import X.C676260QXt;
import X.C677850Qbc;
import X.C680160QfL;
import X.C680170QfM;
import X.C694510R5y;
import X.C759160TjT;
import X.C760300TlJ;
import X.InterfaceC418310GLq;
import X.InterfaceC419010GOi;
import X.InterfaceC731710SgI;
import X.InterfaceC740260Su5;
import X.InterfaceC761440Tn9;
import Y.AObjectS288S0100000_18;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.aicommon.InfiniAIEditConflictType;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.sticker.template.TaskStatus;
import com.ss.android.ugc.aweme.tools.infini.unifyeditor.UnifyEditorApi;
import com.ss.android.ugc.aweme.tools.infini.unifyeditor.UnifyEditorMobHelper;
import com.ss.android.ugc.gamora.editor.toolbar.optimize.OptimizeEditToolbarLocalPosition;
import kotlin.jvm.internal.ALambdaS902S0100000_18;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes11.dex */
public final class InfiniCropConfig extends UnifyEditorConfig {
    public static final /* synthetic */ KProperty<Object>[] C;
    public final C680160QfL A;
    public final AObjectS288S0100000_18 B;
    public final C680160QfL y;
    public final C680160QfL z;

    @Override // com.ss.android.ugc.aweme.tools.infini.toolbar.config.UnifyEditorConfig, com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final int LJJIIZI() {
        return R.string.__res_0x7f1107be;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.toolbar.config.UnifyEditorConfig, com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final int LJJIJIIJI() {
        return R.drawable.__res_0x7f083310;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.toolbar.config.UnifyEditorConfig, com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final int LJJJ() {
        return R.string.__res_0x7f1107be;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.toolbar.config.UnifyEditorConfig, com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final C0RDW LJJIJIL() {
        return OptimizeEditToolbarLocalPosition.CROP;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.toolbar.config.UnifyEditorConfig
    public final UnifyEditorApi.Function LJJJJL() {
        return UnifyEditorApi.Function.CROP;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.toolbar.config.UnifyEditorConfig
    public final void LJJJJIZL() {
        UnifyEditorMobHelper.LJII("video_edit_page", UnifyEditorApi.Function.CROP, LJJJJJL());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.tools.infini.toolbar.config.UnifyEditorConfig, com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final Float LJJIIJZLJL() {
        float f;
        Integer num = (Integer) this.b.getValue();
        if (num != null && num.intValue() == 0) {
            f = 0.3f;
        } else {
            f = 1.0f;
        }
        return Float.valueOf(f);
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.toolbar.config.UnifyEditorConfig, com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final void LJIIL() {
        super.LJIIL();
        Object objLJII = getDiContainer().LJII(null, InterfaceC419010GOi.class);
        Intrinsics.checkNotNullExpressionValue(objLJII, "this.get(ALSInternalLazy…ApiComponent::class.java)");
        ((InterfaceC419010GOi) objLJII).IE0(InterfaceC761440Tn9.class, new ALambdaS902S0100000_18(this, 802));
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.toolbar.config.UnifyEditorConfig, com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final boolean LJJJI() {
        if (super.LJJJI() && !CreationReviewerExtKt.LLZLL(LJJJJJL())) {
            if ((!CreationReviewerExtKt.LLLLIL(LJJJJJL()) || !LJJJJJL().getPublishMobData().isUpgradeFromLegacy()) && !C760300TlJ.LIZIZ(LJJJJLI().r5().getData())) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.toolbar.config.UnifyEditorConfig
    public final boolean LJJJJJ() {
        InterfaceC761440Tn9 interfaceC761440Tn9 = (InterfaceC761440Tn9) this.A.getValue(this, C[3]);
        if ((interfaceC761440Tn9 == null || !interfaceC761440Tn9.YH(LJJJJLI().r5(), InfiniAIEditConflictType.CROP)) && !CreationReviewerExtKt.LJLLJ(LJJJJJL()) && !CreationReviewerExtKt.LLJJ(LJJJJJL())) {
            return false;
        }
        return true;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(InfiniCropConfig.class, "imageTemplateApi", "getImageTemplateApi()Lcom/ss/android/ugc/aweme/tools/infini/imagetemplate/InfiniImageTemplateApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(InfiniCropConfig.class, "templateLoadingApi", "getTemplateLoadingApi()Lcom/ss/android/ugc/aweme/tools/infini/imagetemplate/ui/TemplateLoadingApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(InfiniCropConfig.class, "syncAICreationApi", "getSyncAICreationApi()Lcom/ss/android/ugc/aweme/tools/infini/effect/ai/InfiniAICreationNewApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(InfiniCropConfig.class, "infiniAiEditConflictApi", "getInfiniAiEditConflictApi()Lcom/ss/android/ugc/aweme/tools/infini/aiediting/InfiniAIEditConflictApi;", 0);
        Reflection.property1(propertyReference1Impl4);
        C = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4};
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.tools.infini.toolbar.config.UnifyEditorConfig, com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final void onClick(View view) {
        boolean z;
        String strJx;
        C694510R5y<TaskStatus> c694510R5yEO;
        TaskStatus taskStatusLIZLLL;
        C680160QfL c680160QfL = this.z;
        KProperty<?>[] kPropertyArr = C;
        InterfaceC418310GLq interfaceC418310GLq = (InterfaceC418310GLq) c680160QfL.getValue(this, kPropertyArr[2]);
        if (interfaceC418310GLq != null && interfaceC418310GLq.Jk()) {
            z = true;
        } else {
            z = false;
        }
        Boolean boolValueOf = null;
        String strUz0 = null;
        boolValueOf = null;
        boolValueOf = null;
        if (z) {
            FragmentActivity fragmentActivityLJI = LJI();
            C677850Qbc c677850Qbc = new C677850Qbc();
            InterfaceC418310GLq interfaceC418310GLq2 = (InterfaceC418310GLq) this.z.getValue(this, kPropertyArr[2]);
            if (interfaceC418310GLq2 != null) {
                strUz0 = interfaceC418310GLq2.uz0();
            }
            c677850Qbc.LIZ.LIZ = strUz0;
            c677850Qbc.LIZ.LIZJ = new C676260QXt(17, 0.0d, 6);
            CreativeStyleToastFactory.LIZ(fragmentActivityLJI, c677850Qbc).show();
            return;
        }
        InterfaceC740260Su5 interfaceC740260Su5 = (InterfaceC740260Su5) this.y.getValue(this, kPropertyArr[1]);
        if (interfaceC740260Su5 != null && (c694510R5yEO = interfaceC740260Su5.eO()) != null && (taskStatusLIZLLL = c694510R5yEO.LIZLLL()) != null) {
            boolValueOf = Boolean.valueOf(taskStatusLIZLLL.isGenericPreprocessing());
        }
        if (C759160TjT.LIZLLL(boolValueOf)) {
            CreativeStyleToastFactory.LIZJ(LJI(), "模板应用中，此功能不可使用");
            return;
        }
        Integer num = (Integer) this.b.getValue();
        if (num != null && num.intValue() == 0) {
            InterfaceC761440Tn9 interfaceC761440Tn9 = (InterfaceC761440Tn9) this.A.getValue(this, kPropertyArr[3]);
            if (interfaceC761440Tn9 != null && (strJx = interfaceC761440Tn9.Jx(LJJJJLI().r5(), InfiniAIEditConflictType.CROP)) != null) {
                CreativeStyleToastFactory.LIZJ(LJI(), strJx);
                return;
            }
            return;
        }
        super.onClick(view);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InfiniCropConfig(ObjectContainer diContainer, AbstractC2274651Dts parentScene, boolean z) {
        super(diContainer, parentScene, z);
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        C680170QfM.LIZIZ(this.f13570m, InterfaceC731710SgI.class);
        this.y = C680170QfM.LIZIZ(this.f13570m, InterfaceC740260Su5.class);
        this.z = C680170QfM.LIZIZ(this.f13570m, InterfaceC418310GLq.class);
        this.A = C680170QfM.LIZIZ(this.f13570m, InterfaceC761440Tn9.class);
        this.B = new AObjectS288S0100000_18(this, 149);
    }
}
