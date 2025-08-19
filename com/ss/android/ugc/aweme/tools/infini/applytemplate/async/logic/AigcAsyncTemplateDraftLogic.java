package com.ss.android.ugc.aweme.tools.infini.applytemplate.async.logic;

import X.C0GOD;
import X.C0GQE;
import X.C0U7K;
import X.C1920960zyl;
import X.C428420GkH;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.InterfaceC417940GKf;
import X.InterfaceC428450GkK;
import X.InterfaceC680210QfQ;
import android.app.Activity;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.aigc.model.monitor.AigcClickType;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AigcAsyncTemplateInfo;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AigcInfoModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniEditEffectData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.tools.infini.applytemplate.async.ToolsUtilKt;
import com.ss.android.ugc.aweme.tools.infini.debugtool.InfiniSaveDraftApi;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes2.dex */
public final class AigcAsyncTemplateDraftLogic implements InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] l;
    public final ObjectContainer a;
    public final Activity b;
    public final Function0<C0GQE> c;
    public final C428420GkH d;
    public final C680160QfL e;
    public final C680160QfL f;
    public final C680160QfL g;
    public final C680150QfK h;
    public final C680160QfL i;
    public final C680150QfK j;
    public final Lazy k;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    public final CreationData LIZ() {
        return (CreationData) this.j.getValue(this, l[5]);
    }

    public final InfiniEditEffectData LIZIZ() {
        InfiniPackData infiniPackData = (InfiniPackData) CollectionsKt___CollectionsKt.getOrNull(LIZ().getEditorData().getPackData(), 0);
        if (infiniPackData != null) {
            return infiniPackData.getEditPageEffectData();
        }
        return null;
    }

    public final boolean LIZLLL() {
        String strLJ;
        C0GQE c0gqeInvoke = this.c.invoke();
        if (c0gqeInvoke != null) {
            strLJ = c0gqeInvoke.LJ();
        } else {
            strLJ = null;
        }
        if (StringExtKt.isNotNullOrEmpty(strLJ) && !C1920960zyl.LIZ(LIZ())) {
            return true;
        }
        return false;
    }

    public final void LJI() {
        AigcAsyncTemplateInfo aigcAsyncTemplateInfo;
        String templateId;
        ToolsUtilKt.LJI("[AigcTemplateAsyncComponent] clearAigcModelForSaveDraftFail");
        InfiniEditEffectData infiniEditEffectDataLIZIZ = LIZIZ();
        if (infiniEditEffectDataLIZIZ != null) {
            AigcInfoModel aigcInfoModel = infiniEditEffectDataLIZIZ.getAigcInfoModel();
            if (aigcInfoModel != null && (aigcAsyncTemplateInfo = aigcInfoModel.getAigcAsyncTemplateInfo()) != null && (templateId = aigcAsyncTemplateInfo.getTemplateId()) != null && templateId.length() != 0) {
                ToolsUtilKt.LJI("[AigcTemplateAsyncComponent] slideGenericTemplateModel clear");
                infiniEditEffectDataLIZIZ.getSlideGenericTemplateModel().clear();
            }
            AigcInfoModel aigcInfoModel2 = infiniEditEffectDataLIZIZ.getAigcInfoModel();
            if (aigcInfoModel2 != null) {
                aigcInfoModel2.setAigcAsyncTemplateInfo(null);
            }
        }
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(AigcAsyncTemplateDraftLogic.class, "infiniSaveDraftApi", "getInfiniSaveDraftApi()Lcom/ss/android/ugc/aweme/tools/infini/debugtool/InfiniSaveDraftApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(AigcAsyncTemplateDraftLogic.class, "infiniExitStateDialogApi", "getInfiniExitStateDialogApi()Lcom/ss/android/ugc/aweme/tools/infini/exit/v2/InfiniExitStateDialogApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(AigcAsyncTemplateDraftLogic.class, "packsClipsChangeApi", "getPacksClipsChangeApi()Lcom/ss/android/ugc/aweme/tools/infini/generictemplate/packsclipschange/PacksClipsChangeApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(AigcAsyncTemplateDraftLogic.class, "aigcTemplateAsyncApi", "getAigcTemplateAsyncApi()Lcom/ss/android/ugc/aweme/tools/infini/applytemplate/async/AigcTemplateAsyncApi;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(AigcAsyncTemplateDraftLogic.class, "unifyLoadingApi", "getUnifyLoadingApi()Lcom/ss/android/ugc/aweme/tools/infini/effect/ai/UnifyAIGCEditLoadingApiComponent;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(AigcAsyncTemplateDraftLogic.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl6);
        l = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6};
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x0098, code lost:
    
        if (r0.ZO() == true) goto L30;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJ(com.ss.android.ugc.aweme.aigc.model.monitor.AigcClickType r29, kotlin.jvm.functions.Function0<kotlin.Unit> r30) {
        /*
            Method dump skipped, instructions count: 606
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.applytemplate.async.logic.AigcAsyncTemplateDraftLogic.LJ(com.ss.android.ugc.aweme.aigc.model.monitor.AigcClickType, kotlin.jvm.functions.Function0):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x000d A[PHI: r1
      0x000d: PHI (r1v2 java.lang.String) = (r1v0 java.lang.String), (r1v3 java.lang.String) binds: [B:7:0x000b, B:5:0x0008] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ(X.C0GQE r9, int r10, java.lang.String r11) {
        /*
            r8 = this;
            java.lang.String r2 = "null"
            if (r9 == 0) goto La
            java.lang.String r1 = r9.LJFF()
            if (r1 != 0) goto Ld
        La:
            r1 = r2
            if (r9 == 0) goto L14
        Ld:
            java.lang.String r0 = r9.LJ()
            if (r0 == 0) goto L14
            r2 = r0
        L14:
            X.0GkH r0 = r8.d
            java.lang.String r3 = r0.LIZ()
            X.0GkH r0 = r8.d
            int r4 = r0.LIZIZ()
            com.ss.android.ugc.aweme.shortvideo.infini.CreationData r6 = r8.LIZ()
            com.ss.android.ugc.aweme.aigc.model.monitor.AigcTypeMobEnum r0 = com.ss.android.ugc.aweme.aigc.model.monitor.AigcTypeMobEnum.AiMv
            java.lang.String r7 = r0.getValue()
            r5 = r11
            r0 = r10
            com.ss.android.ugc.aweme.tools.infini.applytemplate.async.MobExtensionKt.LIZIZ(r0, r1, r2, r3, r4, r5, r6, r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.applytemplate.async.logic.AigcAsyncTemplateDraftLogic.LIZJ(X.0GQE, int, java.lang.String):void");
    }

    public static final void LJFF(AigcClickType aigcClickType, AigcAsyncTemplateDraftLogic aigcAsyncTemplateDraftLogic, String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("asyncDraftFail type:");
        sb.append(aigcClickType);
        sb.append(" msg:");
        sb.append(str);
        ToolsUtilKt.LJI(StringBuilderCache.release(sb));
        if (aigcClickType == AigcClickType.EXIT_TO_ASYNC) {
            C0GQE c0gqeInvoke = aigcAsyncTemplateDraftLogic.c.invoke();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("[AigcTemplateAsyncComponent] transferToAsyncAiProcessFail fail msg:");
            sb2.append(str);
            ToolsUtilKt.LJI(StringBuilderCache.release(sb2));
            Activity activity = aigcAsyncTemplateDraftLogic.b;
            CreativeStyleToastFactory.LIZJ(activity, activity.getString(R.string.__res_0x7f117745));
            C0GOD c0god = (C0GOD) aigcAsyncTemplateDraftLogic.f.getValue(aigcAsyncTemplateDraftLogic, l[1]);
            if (c0god != null) {
                c0god.z60();
            }
            aigcAsyncTemplateDraftLogic.LIZJ(c0gqeInvoke, 0, str);
            return;
        }
        ToolsUtilKt.LIZ(aigcAsyncTemplateDraftLogic.a);
    }

    public AigcAsyncTemplateDraftLogic(ObjectContainer diContainer, Activity activity, Function0<C0GQE> currentTemplateAigcRequestModelForAsyncFun, C428420GkH aigcAsyncTemplateMobLogic) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(currentTemplateAigcRequestModelForAsyncFun, "currentTemplateAigcRequestModelForAsyncFun");
        Intrinsics.checkNotNullParameter(aigcAsyncTemplateMobLogic, "aigcAsyncTemplateMobLogic");
        this.a = diContainer;
        this.b = activity;
        this.c = currentTemplateAigcRequestModelForAsyncFun;
        this.d = aigcAsyncTemplateMobLogic;
        this.e = C680170QfM.LIZIZ(diContainer, InfiniSaveDraftApi.class);
        this.f = C680170QfM.LIZIZ(diContainer, C0GOD.class);
        this.g = C680170QfM.LIZIZ(diContainer, C0U7K.class);
        this.h = C680170QfM.LIZ(diContainer, InterfaceC428450GkK.class);
        this.i = C680170QfM.LIZIZ(diContainer, InterfaceC417940GKf.class);
        this.j = C680170QfM.LIZ(diContainer, CreationData.class);
        this.k = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(730));
    }
}
