package com.ss.android.ugc.aweme.tools.infini.cover.template;

import X.AbstractC2274651Dts;
import X.C0S5E;
import X.C0TEI;
import X.C0TRM;
import X.C0U7M;
import X.C0U87;
import X.C0U9G;
import X.C0U9H;
import X.C0U9I;
import X.C0U9J;
import X.C0U9L;
import X.C0U9M;
import X.C0U9O;
import X.C0U9R;
import X.C0U9U;
import X.C1G59;
import X.C20786516Fo;
import X.C2268221DjV;
import X.C500380Jd3;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C712030Rpe;
import X.C738060SqX;
import X.C760580Tll;
import X.C761940Tnx;
import X.C762060To9;
import X.C765500Tth;
import X.C771720U8x;
import X.InterfaceC679930Qey;
import X.InterfaceC680210QfQ;
import X.InterfaceC732680Shr;
import X.InterfaceC741680SwN;
import X.InterfaceC756950Tfu;
import X.InterfaceC766270Tuw;
import X.InterfaceC769390Tzy;
import X.InterfaceC771440U7v;
import X.InterfaceC771610U8m;
import Y.AConsumerS105S0100000_18;
import android.graphics.Rect;
import android.os.Build;
import androidx.lifecycle.MutableLiveData;
import com.bef.effectsdk.BuildConfig;
import com.bytedance.als.ui.UISlotComponent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateModel;
import com.bytedance.ies.nle.editor_jni.NLETemplateJNI;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.common.applog.TeaAgent;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.note.NoteMobUtils;
import com.ss.android.ugc.aweme.property.VideoCoverEditCoverTemplateHistoryAB;
import com.ss.android.ugc.aweme.publish.settingsmanager.bean.RequestToken;
import com.ss.android.ugc.aweme.setting.CoverDiagnoseExperienceKt;
import com.ss.android.ugc.aweme.setting.CoverFusionExperiment;
import com.ss.android.ugc.aweme.setting.CoverTemplateRecommendExperience;
import com.ss.android.ugc.aweme.shortvideo.editmodel.SlideGenericTemplateModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniEditEffectData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackCoverModel;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.sticker.repository.params.TemplateRequestModel;
import com.ss.android.ugc.aweme.sticker.template.GenericTemplate;
import com.ss.android.ugc.aweme.sticker.util.GenericTemplateExtKt;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.aweme.tools.infini.cover.template.CoverTemplateComponent;
import com.ss.android.ugc.aweme.tools.infini.cover.template.InfiniCoverTemplateManager;
import com.ss.android.ugc.aweme.tools.infini.imagetemplate.business.InfiniNoteTemplateManager;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.gamora.editor.effectsticker.mob.EditEffectPanelPerfMonitor;
import com.ss.android.ugc.gamora.editor.effectsticker.utils.AppCoverGenericTemplateService;
import com.ss.ugc.aweme.creative.CoverClipParams;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS316S0000000_18;
import kotlin.jvm.internal.AFLambdaS375S0000000_18;
import kotlin.jvm.internal.ALambdaS122S0101000_18;
import kotlin.jvm.internal.ALambdaS33S0001000_18;
import kotlin.jvm.internal.ALambdaS491S0200000_18;
import kotlin.jvm.internal.ALambdaS68S2100000_18;
import kotlin.jvm.internal.ALambdaS7S0002000_18;
import kotlin.jvm.internal.ALambdaS849S0100000_18;
import kotlin.jvm.internal.ALambdaS902S0100000_18;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes11.dex */
public final class CoverTemplateComponent extends UISlotComponent<C0U9O, CoverTemplateScene, C0U9R, C0U9J> implements InterfaceC680210QfQ, C0U9O {
    public static final /* synthetic */ KProperty<Object>[] z;
    public final AbstractC2274651Dts a;
    public final ObjectContainer b;
    public final int c;
    public final C680150QfK d;
    public final C680150QfK e;
    public final C680160QfL f;
    public final C680150QfK g;
    public final C680160QfL h;
    public final C680160QfL i;
    public final C680150QfK j;
    public final C680150QfK k;
    public final C680150QfK l;

    /* renamed from: m, reason: collision with root package name */
    public C771720U8x f13254m;
    public C0U9G n;
    public final List<Function0<Unit>> o;
    public final List<Function0<Unit>> p;
    public InterfaceC679930Qey q;
    public List<C0U9G> r;
    public List<C0U9G> s;

    /* renamed from: t, reason: collision with root package name */
    public final String f13255t;
    public final String u;
    public final Function0<C0U9R> v;
    public final Function0<C0U9J> w;
    public final Lazy x;
    public final Function0<CoverTemplateScene> y;

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C0U9R> getDefaultStates() {
        return this.v;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.b;
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C0U9J> getSceneActions() {
        return this.w;
    }

    @Override // com.bytedance.als.ui.UISlotComponent
    public final Function0<CoverTemplateScene> getSceneInstance() {
        return this.y;
    }

    public final InfiniWindowsPreviewApi A0() {
        return (InfiniWindowsPreviewApi) this.d.getValue(this, z[0]);
    }

    public final CoverTemplateScene B0() {
        return (CoverTemplateScene) this.x.getValue();
    }

    public final InterfaceC771440U7v D0() {
        return (InterfaceC771440U7v) this.g.getValue(this, z[3]);
    }

    public final CreationData getCreationData() {
        return (CreationData) this.j.getValue(this, z[6]);
    }

    public final EditEffectPanelPerfMonitor z0() {
        return (EditEffectPanelPerfMonitor) this.l.getValue(this, z[8]);
    }

    public final boolean I0() {
        Integer requestCode = getCreationData().getEditReportModel().getRequestCode();
        int uniqueCode = RequestToken.MIDDLE_VIDEO_CHOOSE_COVER_NEW.getUniqueCode();
        if (requestCode != null && requestCode.intValue() == uniqueCode) {
            return true;
        }
        return false;
    }

    public final boolean N0() {
        Integer requestCode = getCreationData().getEditReportModel().getRequestCode();
        int uniqueCode = RequestToken.MIDDLE_VIDEO_CHOOSE_COVER_NEW.getUniqueCode();
        if (requestCode != null && requestCode.intValue() == uniqueCode) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onDestroy() {
        super.onDestroy();
        ((ArrayList) this.o).clear();
        ((ArrayList) this.p).clear();
        C0U7M.LIZ();
    }

    public final void tu0() {
        C0U9G c0u9g = this.n;
        if (c0u9g != null) {
            c0u9g.LIZJ = false;
        }
        this.n = null;
        setState(AFLambdaS375S0000000_18.get$arr$(217));
        x0(this, null, true, 1);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(CoverTemplateComponent.class, "previewApi", "getPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(CoverTemplateComponent.class, "coverPanelRootApi", "getCoverPanelRootApi()Lcom/ss/android/ugc/aweme/tools/infini/cover/CoverPanelRootApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(CoverTemplateComponent.class, "textStickerKeva", "getTextStickerKeva()Lcom/ss/android/ugc/aweme/editSticker/TextStickerKeva;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(CoverTemplateComponent.class, "tempalteBussinessApi", "getTempalteBussinessApi()Lcom/ss/android/ugc/aweme/tools/infini/imagetemplate/business/TemplateBussinessApi;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(CoverTemplateComponent.class, "coverTextRootApi", "getCoverTextRootApi()Lcom/ss/android/ugc/aweme/tools/infini/cover/text/CoverTextRootApi;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(CoverTemplateComponent.class, "fusionRenderBorderApi", "getFusionRenderBorderApi()Lcom/ss/android/ugc/aweme/tools/infini/cover/FusionRenderBorderApi;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(CoverTemplateComponent.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl7);
        PropertyReference1Impl propertyReference1Impl8 = new PropertyReference1Impl(CoverTemplateComponent.class, "infProject", "getInfProject()Lcom/ss/android/ugc/aweme/tools/infini/core/InfiniProject;", 0);
        Reflection.property1(propertyReference1Impl8);
        PropertyReference1Impl propertyReference1Impl9 = new PropertyReference1Impl(CoverTemplateComponent.class, "editEffectPanelPerfMonitor", "getEditEffectPanelPerfMonitor()Lcom/ss/android/ugc/gamora/editor/effectsticker/mob/EditEffectPanelPerfMonitor;", 0);
        Reflection.property1(propertyReference1Impl9);
        z = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7, propertyReference1Impl8, propertyReference1Impl9};
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean O0() {
        CoverClipParams pickFrameInfo;
        InfiniPackCoverModel coverModel;
        InterfaceC732680Shr interfaceC732680Shr;
        MutableLiveData mutableLiveDataIB0;
        C762060To9 c762060To9;
        Rect rect;
        if (CoverFusionExperiment.INSTANCE.coverEditEnable()) {
            Integer requestCode = getCreationData().getEditReportModel().getRequestCode();
            int uniqueCode = RequestToken.MIDDLE_VIDEO_CHOOSE_COVER_NEW.getUniqueCode();
            if (requestCode == null || requestCode.intValue() != uniqueCode || ((interfaceC732680Shr = (InterfaceC732680Shr) this.i.getValue(this, z[5])) != null && (mutableLiveDataIB0 = interfaceC732680Shr.iB0()) != null && (c762060To9 = (C762060To9) mutableLiveDataIB0.getValue()) != null && (rect = c762060To9.LIZ) != null && rect.height() >= rect.width())) {
                return true;
            }
            return false;
        }
        Integer requestCode2 = getCreationData().getEditReportModel().getRequestCode();
        int uniqueCode2 = RequestToken.MIDDLE_VIDEO_CHOOSE_COVER_NEW.getUniqueCode();
        if (requestCode2 == null || requestCode2.intValue() != uniqueCode2) {
            return true;
        }
        InfiniPackData infiniPackData = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) getCreationData().getEditorData().getPackData());
        if (infiniPackData != null && (coverModel = infiniPackData.getCoverModel()) != null) {
            pickFrameInfo = coverModel.getPickFrameInfo();
        } else {
            pickFrameInfo = null;
        }
        if (!C0TEI.LJFF(pickFrameInfo)) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.als.ui.UISlotComponent, com.bytedance.als.LogicComponent
    public final void onCreate() {
        SlideGenericTemplateModel slideGenericTemplateModel;
        String templateId;
        super.onCreate();
        show();
        List<InterfaceC741680SwN> listLJJIJLIJ = ((InterfaceC756950Tfu) this.k.getValue(this, z[7])).LJJIJLIJ();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLJJIJLIJ, 10));
        for (InterfaceC741680SwN interfaceC741680SwN : listLJJIJLIJ) {
            InfiniEditEffectData editPageEffectData = interfaceC741680SwN.getData().getEditPageEffectData();
            if (editPageEffectData != null && (slideGenericTemplateModel = editPageEffectData.getSlideGenericTemplateModel()) != null && (templateId = slideGenericTemplateModel.getTemplateId()) != null && templateId.length() != 0) {
                slideGenericTemplateModel.setPreCategoryId(slideGenericTemplateModel.getCategoryId());
                if (slideGenericTemplateModel.getEffect() != null) {
                    slideGenericTemplateModel.setPreEffect(slideGenericTemplateModel.getEffect());
                } else {
                    slideGenericTemplateModel.setEffect(new GenericTemplate((CKGenericTemplateModel) GsonUtil.fromJson(slideGenericTemplateModel.getGenericTemplateStr(), CKGenericTemplateModel.class)));
                    slideGenericTemplateModel.setPreEffect(slideGenericTemplateModel.getEffect());
                }
            }
            arrayList.add(new C0U87(interfaceC741680SwN, Intrinsics.areEqual(interfaceC741680SwN, D0().RA())));
        }
    }

    public final void E0() {
        List<C0U9H> list;
        GenericTemplate genericTemplate;
        int iIndexOf;
        String template_id;
        GenericTemplate genericTemplate2;
        CKGenericTemplateModel genericTemplateModel;
        List<C0U9H> list2;
        InterfaceC741680SwN interfaceC741680SwNR5 = A0().r5();
        ArrayList<NLETrack> arrayListLJJLIIIJL = A0().r5().getEditor().LIZ.LJIIIZ().LJJLIIIJL();
        Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJL, "getTracks(...)");
        Iterator<NLETrack> it = arrayListLJJLIIIJL.iterator();
        String str = null;
        while (it.hasNext()) {
            NLETrack next = it.next();
            Intrinsics.checkNotNull(next);
            String strLJIILLIIL = C712030Rpe.LJIILLIIL(next);
            if (strLJIILLIIL != null && strLJIILLIIL.length() != 0 && str == null) {
                str = strLJIILLIIL;
            }
        }
        if (str != null && str.length() != 0) {
            C771720U8x c771720U8x = this.f13254m;
            if (c771720U8x != null && (list = c771720U8x.LIZ) != null) {
                for (C0U9H c0u9h : list) {
                    List<C0U9G> list3 = c0u9h.LIZJ;
                    if (list3 != null) {
                        for (C0U9G c0u9g : list3) {
                            Effect effect = c0u9g.LIZLLL;
                            if (effect != null && (genericTemplate = GenericTemplateExtKt.toGenericTemplate(effect)) != null && Intrinsics.areEqual(genericTemplate.getEffectId(), str)) {
                                C771720U8x c771720U8x2 = this.f13254m;
                                if (c771720U8x2 != null && (list2 = c771720U8x2.LIZ) != null) {
                                    ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
                                    Iterator<T> it2 = list2.iterator();
                                    while (it2.hasNext()) {
                                        arrayList.add(((C0U9H) it2.next()).LIZ);
                                    }
                                    iIndexOf = arrayList.indexOf(c0u9g.LIZ);
                                } else {
                                    iIndexOf = -1;
                                }
                                C0U9G c0u9g2 = this.n;
                                if (c0u9g2 != null) {
                                    c0u9g2.LIZJ = false;
                                }
                                this.n = c0u9g;
                                c0u9g.LIZJ = true;
                                setState(new ALambdaS122S0101000_18(iIndexOf, c0u9g, 7));
                                CreationData creationData = getCreationData();
                                Effect effect2 = c0u9g.LIZLLL;
                                if (effect2 == null || (genericTemplate2 = GenericTemplateExtKt.toGenericTemplate(effect2)) == null || (genericTemplateModel = genericTemplate2.getGenericTemplateModel()) == null || (template_id = genericTemplateModel.getTemplate_id()) == null) {
                                    template_id = GeckoXAdapter.INVALID_BUCKET_ID;
                                }
                                String str2 = c0u9h.LIZIZ;
                                if (str2 == null) {
                                    str2 = "";
                                }
                                NoteMobUtils.LJJIJL(creationData, template_id, str2, Intrinsics.areEqual(c0u9g.LJIIIIZZ, "recommend"));
                                T0(genericTemplate, interfaceC741680SwNR5);
                                SlideGenericTemplateModel slideGenericTemplateModelLJIIL = C760580Tll.LJIIL(interfaceC741680SwNR5);
                                if (slideGenericTemplateModelLJIIL != null) {
                                    slideGenericTemplateModelLJIIL.setCategoryId(c0u9g.LIZ);
                                }
                                SlideGenericTemplateModel slideGenericTemplateModelLJIIL2 = C760580Tll.LJIIL(interfaceC741680SwNR5);
                                if (slideGenericTemplateModelLJIIL2 != null) {
                                    slideGenericTemplateModelLJIIL2.setCategoryName(c0u9g.LIZIZ);
                                }
                            }
                        }
                    }
                }
                return;
            }
            return;
        }
        C0U9G c0u9g3 = this.n;
        if (c0u9g3 != null) {
            c0u9g3.LIZJ = false;
        }
        this.n = null;
        setState(AFLambdaS375S0000000_18.get$arr$(215));
        T0(null, A0().r5());
        SlideGenericTemplateModel slideGenericTemplateModelLJIIL3 = C760580Tll.LJIIL(interfaceC741680SwNR5);
        if (slideGenericTemplateModelLJIIL3 != null) {
            slideGenericTemplateModelLJIIL3.setCategoryId(null);
        }
        SlideGenericTemplateModel slideGenericTemplateModelLJIIL4 = C760580Tll.LJIIL(interfaceC741680SwNR5);
        if (slideGenericTemplateModelLJIIL4 != null) {
            slideGenericTemplateModelLJIIL4.setCategoryName(null);
        }
    }

    public final void F0() {
        List<C0U9H> list;
        GenericTemplate genericTemplate;
        int iIndexOf;
        String template_id;
        GenericTemplate genericTemplate2;
        CKGenericTemplateModel genericTemplateModel;
        List<C0U9H> list2;
        InterfaceC741680SwN interfaceC741680SwNR5 = A0().r5();
        ArrayList<NLETrack> arrayListLJJLIIIJL = A0().r5().getEditor().LIZ.LJIIIZ().LJJLIIIJL();
        Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJL, "getTracks(...)");
        Iterator<NLETrack> it = arrayListLJJLIIIJL.iterator();
        String str = null;
        while (it.hasNext()) {
            NLETrack next = it.next();
            Intrinsics.checkNotNull(next);
            String strLJIILLIIL = C712030Rpe.LJIILLIIL(next);
            if (strLJIILLIIL != null && strLJIILLIIL.length() != 0 && str == null) {
                str = strLJIILLIIL;
            }
        }
        if (str != null && str.length() != 0) {
            C771720U8x c771720U8x = this.f13254m;
            if (c771720U8x != null && (list = c771720U8x.LIZ) != null) {
                for (C0U9H c0u9h : list) {
                    List<C0U9G> list3 = c0u9h.LIZJ;
                    if (list3 != null) {
                        for (C0U9G c0u9g : list3) {
                            Effect effect = c0u9g.LIZLLL;
                            if (effect != null && (genericTemplate = GenericTemplateExtKt.toGenericTemplate(effect)) != null && Intrinsics.areEqual(genericTemplate.getEffectId(), str)) {
                                C771720U8x c771720U8x2 = this.f13254m;
                                if (c771720U8x2 != null && (list2 = c771720U8x2.LIZ) != null) {
                                    ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
                                    Iterator<T> it2 = list2.iterator();
                                    while (it2.hasNext()) {
                                        arrayList.add(((C0U9H) it2.next()).LIZ);
                                    }
                                    iIndexOf = arrayList.indexOf(c0u9g.LIZ);
                                } else {
                                    iIndexOf = -1;
                                }
                                C0U9G c0u9g2 = this.n;
                                if (c0u9g2 != null) {
                                    c0u9g2.LIZJ = false;
                                }
                                this.n = c0u9g;
                                c0u9g.LIZJ = true;
                                setState(new ALambdaS122S0101000_18(iIndexOf, c0u9g, 8));
                                CreationData creationData = getCreationData();
                                Effect effect2 = c0u9g.LIZLLL;
                                if (effect2 == null || (genericTemplate2 = GenericTemplateExtKt.toGenericTemplate(effect2)) == null || (genericTemplateModel = genericTemplate2.getGenericTemplateModel()) == null || (template_id = genericTemplateModel.getTemplate_id()) == null) {
                                    template_id = GeckoXAdapter.INVALID_BUCKET_ID;
                                }
                                String str2 = c0u9h.LIZIZ;
                                if (str2 == null) {
                                    str2 = "";
                                }
                                NoteMobUtils.LJJIJL(creationData, template_id, str2, Intrinsics.areEqual(c0u9g.LJIIIIZZ, "recommend"));
                                T0(genericTemplate, interfaceC741680SwNR5);
                                SlideGenericTemplateModel slideGenericTemplateModelLJIIL = C760580Tll.LJIIL(interfaceC741680SwNR5);
                                if (slideGenericTemplateModelLJIIL != null) {
                                    slideGenericTemplateModelLJIIL.setCategoryId(c0u9g.LIZ);
                                }
                                SlideGenericTemplateModel slideGenericTemplateModelLJIIL2 = C760580Tll.LJIIL(interfaceC741680SwNR5);
                                if (slideGenericTemplateModelLJIIL2 != null) {
                                    slideGenericTemplateModelLJIIL2.setCategoryName(c0u9g.LIZIZ);
                                }
                            }
                        }
                    }
                }
                return;
            }
            return;
        }
        C0U9G c0u9g3 = this.n;
        if (c0u9g3 != null) {
            c0u9g3.LIZJ = false;
        }
        this.n = null;
        setState(AFLambdaS375S0000000_18.get$arr$(216));
        T0(null, A0().r5());
        SlideGenericTemplateModel slideGenericTemplateModelLJIIL3 = C760580Tll.LJIIL(interfaceC741680SwNR5);
        if (slideGenericTemplateModelLJIIL3 != null) {
            slideGenericTemplateModelLJIIL3.setCategoryId(null);
        }
        SlideGenericTemplateModel slideGenericTemplateModelLJIIL4 = C760580Tll.LJIIL(interfaceC741680SwNR5);
        if (slideGenericTemplateModelLJIIL4 != null) {
            slideGenericTemplateModelLJIIL4.setCategoryName(null);
        }
    }

    public final void P0(int i, boolean z2) {
        int size;
        C0U9H c0u9h;
        String str;
        List<C0U9H> list;
        List<C0U9H> list2;
        C771720U8x c771720U8x = this.f13254m;
        if (c771720U8x != null && (list2 = c771720U8x.LIZ) != null) {
            size = list2.size();
        } else {
            size = 0;
        }
        if (i < size) {
            C771720U8x c771720U8x2 = this.f13254m;
            String str2 = null;
            if (c771720U8x2 != null && (list = c771720U8x2.LIZ) != null) {
                c0u9h = list.get(i);
            } else {
                c0u9h = null;
            }
            if (I0()) {
                CreationData creationData = getCreationData();
                if (c0u9h == null || (str = c0u9h.LIZIZ) == null) {
                    str = "";
                }
                NoteMobUtils.LJJIIZ(creationData, str);
                return;
            }
            if (z2) {
                return;
            }
            CreationData creationData2 = getCreationData();
            if (c0u9h != null) {
                str2 = c0u9h.LIZIZ;
            }
            NoteMobUtils.LJIILLIIL(creationData2, str2);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CoverTemplateComponent(ObjectContainer diContainer, C0U9U parentScene) {
        super(parentScene);
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = parentScene;
        this.b = diContainer;
        this.c = R.id.fcr;
        this.d = C680170QfM.LIZ(diContainer, InfiniWindowsPreviewApi.class);
        this.e = C680170QfM.LIZ(diContainer, InterfaceC766270Tuw.class);
        this.f = C680170QfM.LIZIZ(diContainer, C738060SqX.class);
        this.g = C680170QfM.LIZ(diContainer, InterfaceC771440U7v.class);
        this.h = C680170QfM.LIZIZ(diContainer, InterfaceC769390Tzy.class);
        this.i = C680170QfM.LIZIZ(diContainer, InterfaceC732680Shr.class);
        this.j = C680170QfM.LIZ(diContainer, CreationData.class);
        this.k = C680170QfM.LIZ(diContainer, InterfaceC756950Tfu.class);
        this.l = C680170QfM.LIZ(diContainer, EditEffectPanelPerfMonitor.class);
        this.o = new ArrayList();
        this.p = new ArrayList();
        this.f13255t = "recent_used_tab_id_const";
        this.u = "最近用过";
        this.v = new ALambdaS849S0100000_18(this, 489);
        this.w = new ALambdaS849S0100000_18(this, 490);
        this.x = LazyKt__LazyJVMKt.lazy(AFLambdaS316S0000000_18.get$arr$(570));
        this.y = new ALambdaS849S0100000_18(this, 491);
    }

    /* JADX WARN: Removed duplicated region for block: B:62:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00d1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void T0(com.ss.android.ugc.aweme.sticker.template.GenericTemplate r5, X.InterfaceC741680SwN r6) {
        /*
            com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData r0 = r6.getData()
            com.ss.android.ugc.aweme.shortvideo.infini.InfiniEditEffectData r0 = r0.getEditPageEffectData()
            if (r0 == 0) goto Lb4
            com.ss.android.ugc.aweme.shortvideo.editmodel.SlideGenericTemplateModel r1 = r0.getSlideGenericTemplateModel()
            if (r1 == 0) goto Lb4
            r2 = 0
            if (r5 == 0) goto Lf3
            com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateModel r0 = r5.getGenericTemplateModel()
            if (r0 == 0) goto Lf3
            java.lang.String r0 = r0.getTemplate_id()
        L1d:
            r1.setTemplateId(r0)
            if (r5 == 0) goto Lf0
            com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateModel r0 = r5.getGenericTemplateModel()
            if (r0 == 0) goto Lf0
            java.lang.String r0 = r0.getTitle()
        L2c:
            r1.setTemplateName(r0)
            if (r5 == 0) goto Lec
            com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateModel r0 = r5.getGenericTemplateModel()
            if (r0 == 0) goto Lec
            long r3 = r0.getType()
        L3b:
            java.lang.Long r0 = java.lang.Long.valueOf(r3)
            r1.setType(r0)
            r4 = 1
            if (r5 == 0) goto Le9
            r0 = 1
        L46:
            r1.setUseGenericTemplate(r0)
            if (r5 == 0) goto Le6
            com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateModel r0 = r5.getGenericTemplateModel()
        L4f:
            java.lang.String r0 = com.ss.android.ugc.aweme.utils.GsonUtil.toJson(r0)
            r1.setGenericTemplateStr(r0)
            if (r5 == 0) goto Le4
            com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateModel r0 = r5.getGenericTemplateModel()
            if (r0 == 0) goto Le4
            java.util.Map r3 = r0.getBusiness_data()
            if (r3 == 0) goto Le4
            java.lang.String r0 = "music_id"
            java.lang.Object r3 = r3.get(r0)
        L6a:
            boolean r0 = r3 instanceof java.lang.String
            if (r0 == 0) goto Le2
            java.lang.String r3 = (java.lang.String) r3
        L70:
            r1.setMusicId(r3)
            if (r5 == 0) goto Le0
            com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateModel r0 = r5.getGenericTemplateModel()
            if (r0 == 0) goto Le0
            java.lang.String r0 = r0.getReq_id()
        L7f:
            r1.setRequestId(r0)
            if (r5 != 0) goto Ld9
            r0 = -1
        L85:
            r1.setScene(r0)
            if (r5 == 0) goto Ld7
            com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateModel r0 = r5.getGenericTemplateModel()
            if (r0 == 0) goto Ld7
            java.lang.String r0 = r0.getLoki_id()
        L94:
            r1.setTemplateLokiId(r0)
            if (r5 == 0) goto Lc4
            boolean r0 = X.C0U83.LIZJ(r5)
            if (r0 != r4) goto Lb5
            com.ss.android.ugc.aweme.shortvideo.editmodel.GenericTemplateSubType r0 = com.ss.android.ugc.aweme.shortvideo.editmodel.GenericTemplateSubType.AiMatting
            r1.setTemplateSubType(r0)
        La4:
            if (r5 == 0) goto Lae
            boolean r0 = X.C0U81.LIZLLL(r5)
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r0)
        Lae:
            r1.setMulti_template(r2)
            r1.setEffect(r5)
        Lb4:
            return
        Lb5:
            com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateModel r0 = r5.getGenericTemplateModel()
            if (r0 == 0) goto Lc4
            boolean r0 = com.ss.android.ugc.aweme.template.ExtensionKt.LIZIZ(r0)
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            goto Lc5
        Lc4:
            r0 = r2
        Lc5:
            boolean r0 = X.C098S.LIZIZ(r0)
            if (r0 == 0) goto Ld1
            com.ss.android.ugc.aweme.shortvideo.editmodel.GenericTemplateSubType r0 = com.ss.android.ugc.aweme.shortvideo.editmodel.GenericTemplateSubType.MusicBeat
            r1.setTemplateSubType(r0)
            goto La4
        Ld1:
            com.ss.android.ugc.aweme.shortvideo.editmodel.GenericTemplateSubType r0 = com.ss.android.ugc.aweme.shortvideo.editmodel.GenericTemplateSubType.Normal
            r1.setTemplateSubType(r0)
            goto La4
        Ld7:
            r0 = r2
            goto L94
        Ld9:
            com.ss.android.ugc.aweme.shortvideo.editmodel.GenericTemplateScene r0 = com.ss.android.ugc.aweme.shortvideo.editmodel.GenericTemplateScene.Single
            int r0 = r0.getIndex()
            goto L85
        Le0:
            r0 = r2
            goto L7f
        Le2:
            r3 = r2
            goto L70
        Le4:
            r3 = r2
            goto L6a
        Le6:
            r0 = r2
            goto L4f
        Le9:
            r0 = 0
            goto L46
        Lec:
            r3 = -1
            goto L3b
        Lf0:
            r0 = r2
            goto L2c
        Lf3:
            r0 = r2
            goto L1d
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.cover.template.CoverTemplateComponent.T0(com.ss.android.ugc.aweme.sticker.template.GenericTemplate, X.0SwN):void");
    }

    public final void s0(String str, final String str2) {
        List<C0U9H> list;
        List<C0U9H> list2;
        Object next;
        C771720U8x c771720U8x;
        List<C0U9H> list3;
        final int iIndexOf;
        List<C0U9G> list4;
        int iIndexOf2;
        String template_id;
        GenericTemplate genericTemplate;
        CKGenericTemplateModel genericTemplateModel;
        C771720U8x c771720U8x2 = this.f13254m;
        Object obj = null;
        if (c771720U8x2 != null && (list = c771720U8x2.LIZ) != null && !list.isEmpty()) {
            C771720U8x c771720U8x3 = this.f13254m;
            if (c771720U8x3 != null && (list2 = c771720U8x3.LIZ) != null) {
                Iterator<T> it = list2.iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        if (Intrinsics.areEqual(((C0U9H) next).LIZ, str)) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                final C0U9H c0u9h = (C0U9H) next;
                if (c0u9h != null && (c771720U8x = this.f13254m) != null && (list3 = c771720U8x.LIZ) != null && (iIndexOf = list3.indexOf(c0u9h)) >= 0) {
                    if (c0u9h.LIZJ != null && (!r0.isEmpty())) {
                        List<C0U9G> list5 = c0u9h.LIZJ;
                        if (list5 != null) {
                            Iterator<T> it2 = list5.iterator();
                            while (true) {
                                if (!it2.hasNext()) {
                                    break;
                                }
                                Object next2 = it2.next();
                                Effect effect = ((C0U9G) next2).LIZLLL;
                                if ((effect instanceof GenericTemplate) && (genericTemplate = (GenericTemplate) effect) != null && (genericTemplateModel = genericTemplate.getGenericTemplateModel()) != null) {
                                    template_id = genericTemplateModel.getTemplate_id();
                                } else {
                                    template_id = null;
                                }
                                if (Intrinsics.areEqual(template_id, str2)) {
                                    obj = next2;
                                    break;
                                }
                            }
                            C0U9G c0u9g = (C0U9G) obj;
                            if (c0u9g != null && (list4 = c0u9h.LIZJ) != null && (iIndexOf2 = list4.indexOf(c0u9g)) >= 0) {
                                this.n = c0u9g;
                                setState(new ALambdaS7S0002000_18(iIndexOf, iIndexOf2, 0));
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    setState(new ALambdaS33S0001000_18(iIndexOf, 3));
                    Q0(c0u9h, null, null);
                    ((ArrayList) this.p).add(new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.tools.infini.cover.template.CoverTemplateComponent$doAutoSelect$4
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ Unit invoke() {
                            List<C0U9G> list6;
                            Object template_id2;
                            C0U9H c0u9h2;
                            List<C0U9G> list7;
                            int iIndexOf3;
                            GenericTemplate genericTemplate2;
                            CKGenericTemplateModel genericTemplateModel2;
                            C0U9H c0u9h3 = c0u9h;
                            if (c0u9h3 != null && (list6 = c0u9h3.LIZJ) != null) {
                                String str3 = str2;
                                Iterator<T> it3 = list6.iterator();
                                while (true) {
                                    template_id2 = null;
                                    if (!it3.hasNext()) {
                                        break;
                                    }
                                    Object next3 = it3.next();
                                    Effect effect2 = ((C0U9G) next3).LIZLLL;
                                    if ((effect2 instanceof GenericTemplate) && (genericTemplate2 = (GenericTemplate) effect2) != null && (genericTemplateModel2 = genericTemplate2.getGenericTemplateModel()) != null) {
                                        template_id2 = genericTemplateModel2.getTemplate_id();
                                    }
                                    if (Intrinsics.areEqual(template_id2, str3)) {
                                        template_id2 = next3;
                                        break;
                                    }
                                }
                                C0U9G c0u9g2 = (C0U9G) template_id2;
                                if (c0u9g2 != null && (c0u9h2 = c0u9h) != null && (list7 = c0u9h2.LIZJ) != null && (iIndexOf3 = list7.indexOf(c0u9g2)) >= 0) {
                                    CoverTemplateComponent coverTemplateComponent = this;
                                    if (coverTemplateComponent.n == null) {
                                        coverTemplateComponent.n = c0u9g2;
                                        coverTemplateComponent.setState(new ALambdaS7S0002000_18(iIndexOf, iIndexOf3, 1));
                                    }
                                }
                            }
                            return Unit.INSTANCE;
                        }
                    });
                    return;
                }
                return;
            }
            return;
        }
        ((ArrayList) this.o).add(new ALambdaS68S2100000_18(this, str, str2, 1));
    }

    public final void Q0(final C0U9H c0u9h, final SlideGenericTemplateModel slideGenericTemplateModel, String str) {
        final String str2 = c0u9h.LIZ;
        List<C0U9G> list = c0u9h.LIZJ;
        boolean z2 = false;
        if (list != null && !list.isEmpty()) {
            setState(new ALambdaS902S0100000_18(c0u9h, 525));
            return;
        }
        if (str2 != null) {
            if (str2.length() != 0) {
                if (Intrinsics.areEqual(str2, this.f13255t)) {
                    t0(slideGenericTemplateModel, str, false);
                    return;
                } else if (str2 == null) {
                    return;
                }
            }
            if (str2.length() == 0) {
                return;
            }
            List<C0U9G> list2 = c0u9h.LIZJ;
            if (list2 != null && !list2.isEmpty()) {
                return;
            }
            String creationId = getCreationData().getEditContextModel().getCreationId();
            if (creationId == null) {
                creationId = C500380Jd3.LIZ();
            }
            boolean zO0 = O0();
            Integer requestCode = getCreationData().getEditReportModel().getRequestCode();
            int uniqueCode = RequestToken.MIDDLE_VIDEO_CHOOSE_COVER_NEW.getUniqueCode();
            if (requestCode != null && requestCode.intValue() == uniqueCode) {
                z2 = true;
            }
            InfiniCoverTemplateManager.LIZ(str2, creationId, zO0, z2, str, new InterfaceC771610U8m() { // from class: com.ss.android.ugc.aweme.tools.infini.cover.template.CoverTemplateComponent$requestTemplateListWithKey$2
                @Override // X.InterfaceC771610U8m
                public final void onFail(ExceptionResult exceptionResult) {
                    C1G59.LJI(C761940Tnx.LIZIZ, exceptionResult.getMsg());
                    this.setState(new ALambdaS902S0100000_18(c0u9h, 526));
                }

                @Override // X.InterfaceC771610U8m
                public final void onSuccess(List<CKGenericTemplateModel> list3) {
                    List<C0U9G> mutableList;
                    String templateId;
                    if (list3 != null) {
                        SlideGenericTemplateModel slideGenericTemplateModel2 = slideGenericTemplateModel;
                        C0U9H c0u9h2 = c0u9h;
                        String str3 = str2;
                        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list3, 10));
                        int i = 0;
                        for (Object obj : list3) {
                            int i2 = i + 1;
                            if (i < 0) {
                                CollectionsKt__CollectionsKt.throwIndexOverflow();
                            }
                            CKGenericTemplateModel cKGenericTemplateModel = (CKGenericTemplateModel) obj;
                            String template_id = cKGenericTemplateModel.getTemplate_id();
                            if (slideGenericTemplateModel2 != null) {
                                templateId = slideGenericTemplateModel2.getTemplateId();
                            } else {
                                templateId = null;
                            }
                            arrayList.add(new C0U9G(str3, c0u9h2.LIZIZ, Intrinsics.areEqual(template_id, templateId), new GenericTemplate(cKGenericTemplateModel), 0.0f, i, null, null, 976));
                            i = i2;
                        }
                        mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList);
                    } else {
                        mutableList = null;
                    }
                    C0U9H c0u9h3 = c0u9h;
                    c0u9h3.LIZJ = mutableList;
                    this.setState(new ALambdaS902S0100000_18(c0u9h3, 527));
                    Iterator it = ((ArrayList) this.p).iterator();
                    while (it.hasNext()) {
                        ((Function0) it.next()).invoke();
                    }
                    ((ArrayList) this.p).clear();
                }
            });
        }
    }

    /* JADX WARN: Type inference failed for: r3v2, types: [X.0U9r] */
    public final void t0(final SlideGenericTemplateModel slideGenericTemplateModel, String str, final boolean z2) {
        List<C0U9H> list;
        C0U9H c0u9h;
        String str2;
        final Ref.IntRef intRef = new Ref.IntRef();
        intRef.element = 2;
        C0U9L c0u9l = new C0U9L() { // from class: X.0U9q
            @Override // X.C0U9L
            public final void LIZ(ExceptionResult exceptionResult) {
                C20437814rN.LIZLLL();
                C20437914rO c20437914rO = C20437914rO.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Error fetching recent used templates: ");
                sb.append(exceptionResult.getMsg());
                c20437914rO.LIZIZ("CoverTemplateComponent", StringBuilderCache.release(sb));
                CoverTemplateComponent.u0(this.LIZ, intRef, z2);
            }

            @Override // X.C0U9L
            public final void onSuccess(List<C0U9G> list2) {
                List<C0U9G> mutableList;
                CoverTemplateComponent coverTemplateComponent = this.LIZ;
                if (list2 != null) {
                    ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
                    for (C0U9G c0u9g : list2) {
                        c0u9g.LJIIIIZZ = "recent";
                        arrayList.add(c0u9g);
                    }
                    mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList);
                } else {
                    mutableList = null;
                }
                coverTemplateComponent.r = mutableList;
                CoverTemplateComponent.u0(this.LIZ, intRef, z2);
            }
        };
        C0U9I.LIZ();
        String str3 = C0U9I.LIZ;
        boolean z3 = true;
        int i = !O0() ? 1 : 0;
        C2268221DjV.LIZ().LJIIJ();
        AppCoverGenericTemplateService.LIZ.LJIJJ(i, BuildConfig.VERSION_NAME, str3).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS105S0100000_18((Function1) new ALambdaS491S0200000_18(c0u9l, this, 203), 52), new AConsumerS105S0100000_18((Function1) new ALambdaS902S0100000_18(c0u9l, 524), 52));
        final ?? r3 = new C0U9L() { // from class: X.0U9r
            @Override // X.C0U9L
            public final void LIZ(ExceptionResult exceptionResult) {
                C20437814rN.LIZLLL();
                C20437914rO c20437914rO = C20437914rO.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Error fetching templates: ");
                sb.append(exceptionResult.getMsg());
                c20437914rO.LIZIZ("MyCaller", StringBuilderCache.release(sb));
                CoverTemplateComponent.u0(this.LIZ, intRef, z2);
            }

            @Override // X.C0U9L
            public final void onSuccess(List<C0U9G> list2) {
                List<C0U9G> mutableList;
                CoverTemplateComponent coverTemplateComponent = this.LIZ;
                if (list2 != null) {
                    ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
                    for (C0U9G c0u9g : list2) {
                        c0u9g.LJIIIIZZ = "recommend";
                        arrayList.add(c0u9g);
                    }
                    mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList);
                } else {
                    mutableList = null;
                }
                coverTemplateComponent.s = mutableList;
                CoverTemplateComponent.u0(this.LIZ, intRef, z2);
            }
        };
        C771720U8x c771720U8x = this.f13254m;
        if (c771720U8x != null && (list = c771720U8x.LIZ) != null && (c0u9h = (C0U9H) CollectionsKt___CollectionsKt.getOrNull(list, 1)) != null && (str2 = c0u9h.LIZ) != null) {
            if (C0TRM.LJIJI()) {
                str2 = GeckoXAdapter.INVALID_BUCKET_ID;
            }
            String creationId = getCreationData().getEditContextModel().getCreationId();
            if (creationId == null) {
                creationId = C500380Jd3.LIZ();
            }
            boolean zO0 = O0();
            Integer requestCode = getCreationData().getEditReportModel().getRequestCode();
            int uniqueCode = RequestToken.MIDDLE_VIDEO_CHOOSE_COVER_NEW.getUniqueCode();
            if (requestCode == null || requestCode.intValue() != uniqueCode) {
                z3 = false;
            }
            InfiniCoverTemplateManager.LIZ(str2, creationId, zO0, z3, str, new InterfaceC771610U8m() { // from class: X.0U9F
                @Override // X.InterfaceC771610U8m
                public final void onFail(ExceptionResult exceptionResult) {
                    C1G59.LJI(C761940Tnx.LIZIZ, exceptionResult.getMsg());
                    r3.LIZ(exceptionResult);
                }

                @Override // X.InterfaceC771610U8m
                public final void onSuccess(List<CKGenericTemplateModel> list2) {
                    String templateId;
                    List<C0U9G> mutableList = null;
                    if (list2 != null) {
                        SlideGenericTemplateModel slideGenericTemplateModel2 = slideGenericTemplateModel;
                        CoverTemplateComponent coverTemplateComponent = this;
                        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
                        int i2 = 0;
                        for (Object obj : list2) {
                            int i3 = i2 + 1;
                            if (i2 < 0) {
                                CollectionsKt__CollectionsKt.throwIndexOverflow();
                            }
                            CKGenericTemplateModel cKGenericTemplateModel = (CKGenericTemplateModel) obj;
                            String template_id = cKGenericTemplateModel.getTemplate_id();
                            if (slideGenericTemplateModel2 != null) {
                                templateId = slideGenericTemplateModel2.getTemplateId();
                            } else {
                                templateId = null;
                            }
                            arrayList.add(new C0U9G(coverTemplateComponent.f13255t, coverTemplateComponent.u, Intrinsics.areEqual(template_id, templateId), new GenericTemplate(cKGenericTemplateModel), 0.0f, i2, null, null, 976));
                            i2 = i3;
                        }
                        mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList);
                    }
                    r3.onSuccess(mutableList);
                }
            });
        }
    }

    public static final void u0(CoverTemplateComponent coverTemplateComponent, Ref.IntRef intRef, boolean z2) {
        C771720U8x c771720U8x;
        List<C0U9H> list;
        Object obj;
        Object next;
        List<C0U9H> list2;
        C771720U8x c771720U8x2;
        List<C0U9H> list3;
        C0U9H c0u9h;
        List<C0U9H> list4;
        int i = intRef.element - 1;
        intRef.element = i;
        if (i == 0 && (c771720U8x = coverTemplateComponent.f13254m) != null && (list = c771720U8x.LIZ) != null) {
            Iterator<T> it = list.iterator();
            while (true) {
                obj = null;
                if (it.hasNext()) {
                    next = it.next();
                    if (Intrinsics.areEqual(((C0U9H) next).LIZ, coverTemplateComponent.f13255t)) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            C0U9H c0u9h2 = (C0U9H) next;
            if (c0u9h2 != null) {
                ArrayList arrayList = new ArrayList();
                List<C0U9G> list5 = coverTemplateComponent.r;
                int i2 = 0;
                if (list5 != null && !list5.isEmpty()) {
                    List<C0U9G> list6 = coverTemplateComponent.r;
                    if (list6 != null) {
                        arrayList.addAll(list6);
                    }
                    List<C0U9G> list7 = coverTemplateComponent.s;
                    if (list7 != null && !list7.isEmpty()) {
                        if (C0TRM.LJIJI()) {
                            arrayList.add(new C0U9G(null, null, false, null, 0.0f, 0, "recommend_separator", "为你推荐更多模板", 255));
                        } else {
                            arrayList.add(new C0U9G(null, null, false, null, 0.0f, 0, "recommend_separator", "更多热门模板", 255));
                        }
                        List<C0U9G> list8 = coverTemplateComponent.s;
                        if (list8 != null) {
                            arrayList.addAll(list8);
                        }
                    }
                } else {
                    if (C0TRM.LJIJI()) {
                        arrayList.add(new C0U9G(null, null, false, null, 0.0f, 0, "empty_recent_placeholder", "暂无最近用过的模板，已为你推荐以下热门模板：", 255));
                    } else {
                        arrayList.add(new C0U9G(null, null, false, null, 0.0f, 0, "empty_recent_placeholder", "暂无最近用过的模板，可以使用以下热门模板：", 255));
                    }
                    List<C0U9G> list9 = coverTemplateComponent.s;
                    if (list9 != null) {
                        arrayList.addAll(list9);
                    }
                }
                c0u9h2.LIZJ = arrayList;
                if (z2) {
                    C771720U8x c771720U8x3 = coverTemplateComponent.f13254m;
                    if (c771720U8x3 != null && (list4 = c771720U8x3.LIZ) != null) {
                        Iterator<T> it2 = list4.iterator();
                        while (true) {
                            if (!it2.hasNext()) {
                                break;
                            }
                            Object next2 = it2.next();
                            if (Intrinsics.areEqual(((C0U9H) next2).LIZ, coverTemplateComponent.f13255t)) {
                                obj = next2;
                                break;
                            }
                        }
                        C0U9H c0u9h3 = (C0U9H) obj;
                        if (c0u9h3 != null) {
                            c0u9h3.LIZJ = arrayList;
                        }
                    }
                    C771720U8x c771720U8x4 = coverTemplateComponent.f13254m;
                    if (c771720U8x4 != null && (list2 = c771720U8x4.LIZ) != null) {
                        Iterator<C0U9H> it3 = list2.iterator();
                        while (true) {
                            if (!it3.hasNext()) {
                                break;
                            }
                            if (Intrinsics.areEqual(it3.next().LIZ, coverTemplateComponent.f13255t)) {
                                if (i2 >= 0 && (c771720U8x2 = coverTemplateComponent.f13254m) != null && (list3 = c771720U8x2.LIZ) != null && (c0u9h = list3.get(i2)) != null) {
                                    c0u9h.LJ = true;
                                }
                            } else {
                                i2++;
                            }
                        }
                    }
                    coverTemplateComponent.setState(new ALambdaS902S0100000_18(coverTemplateComponent, 528));
                    return;
                }
                coverTemplateComponent.setState(new ALambdaS902S0100000_18(c0u9h2, 529));
            }
        }
    }

    public static void x0(final CoverTemplateComponent coverTemplateComponent, String str, boolean z2, int i) {
        String str2;
        String str3;
        final boolean z3 = z2;
        final String str4 = str;
        if ((i & 1) != 0) {
            str4 = null;
        }
        boolean z4 = false;
        if ((i & 2) != 0) {
            z3 = false;
        }
        coverTemplateComponent.getClass();
        String creationId = coverTemplateComponent.getCreationData().getEditContextModel().getCreationId();
        if (creationId == null) {
            creationId = C500380Jd3.LIZ();
        }
        boolean zO0 = coverTemplateComponent.O0();
        Integer requestCode = coverTemplateComponent.getCreationData().getEditReportModel().getRequestCode();
        int uniqueCode = RequestToken.MIDDLE_VIDEO_CHOOSE_COVER_NEW.getUniqueCode();
        if (requestCode != null && requestCode.intValue() == uniqueCode) {
            z4 = true;
        }
        C0U9M c0u9m = new C0U9M() { // from class: X.0U9D
            @Override // X.C0U9M
            public final void onFail() {
            }

            @Override // X.C0U9M
            public final void onSuccess(List<C771710U8w> list) {
                String categoryId;
                final String strLIZ;
                C771710U8w next;
                boolean z5;
                if (list != null && !list.isEmpty()) {
                    CoverTemplateComponent coverTemplateComponent2 = this.LIZ;
                    coverTemplateComponent2.getClass();
                    ArrayList arrayList = new ArrayList();
                    if (VideoCoverEditCoverTemplateHistoryAB.LIZ() && coverTemplateComponent2.N0()) {
                        arrayList.add(new C0U9H(coverTemplateComponent2.f13255t, coverTemplateComponent2.u, 0));
                        if (list != null) {
                            int i2 = 0;
                            for (C771710U8w c771710U8w : list) {
                                int i3 = i2 + 1;
                                if (i2 < 0) {
                                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                                }
                                C771710U8w c771710U8w2 = c771710U8w;
                                arrayList.add(new C0U9H(c771710U8w2.LIZ(), c771710U8w2.LIZIZ(), i3));
                                i2 = i3;
                            }
                        }
                    } else if (list != null) {
                        int i4 = 0;
                        for (C771710U8w c771710U8w3 : list) {
                            int i5 = i4 + 1;
                            if (i4 < 0) {
                                CollectionsKt__CollectionsKt.throwIndexOverflow();
                            }
                            C771710U8w c771710U8w4 = c771710U8w3;
                            arrayList.add(new C0U9H(c771710U8w4.LIZ(), c771710U8w4.LIZIZ(), i4));
                            i4 = i5;
                        }
                    }
                    coverTemplateComponent2.f13254m = new C771720U8x(arrayList);
                    SlideGenericTemplateModel slideGenericTemplateModelLJIIL = C760580Tll.LJIIL(this.LIZ.D0().RA());
                    final String strLIZIZ = null;
                    if (slideGenericTemplateModelLJIIL != null) {
                        categoryId = slideGenericTemplateModelLJIIL.getCategoryId();
                    } else {
                        categoryId = null;
                    }
                    if (Intrinsics.areEqual(categoryId, this.LIZ.f13255t) && !z3) {
                        this.LIZ.t0(null, str4, true);
                        return;
                    }
                    final CoverTemplateComponent coverTemplateComponent3 = this.LIZ;
                    boolean z6 = z3;
                    String str5 = str4;
                    final SlideGenericTemplateModel slideGenericTemplateModelLJIIL2 = C760580Tll.LJIIL(coverTemplateComponent3.D0().RA());
                    if (slideGenericTemplateModelLJIIL2 != null) {
                        strLIZ = slideGenericTemplateModelLJIIL2.getCategoryId();
                    } else {
                        strLIZ = null;
                    }
                    if (z6 || strLIZ == null) {
                        strLIZ = ((C771710U8w) CollectionsKt___CollectionsKt.first((List) list)).LIZ();
                    }
                    Iterator<C771710U8w> it = list.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            next = it.next();
                            if (Intrinsics.areEqual(next.LIZ(), strLIZ)) {
                                break;
                            }
                        } else {
                            next = null;
                            break;
                        }
                    }
                    C771710U8w c771710U8w5 = next;
                    if (c771710U8w5 != null) {
                        strLIZIZ = c771710U8w5.LIZIZ();
                    }
                    if (strLIZ == null || strLIZ.length() == 0) {
                        return;
                    }
                    if (StringExtKt.isNotNullOrEmpty(str5) && CoverTemplateRecommendExperience.INSTANCE.enable()) {
                        CoverDiagnoseExperienceKt.recommendCoverTemplateLog("CoverTemplateComponent >>> fit recommend cover template");
                        String creationId2 = coverTemplateComponent3.getCreationData().getEditContextModel().getCreationId();
                        if (creationId2 == null) {
                            creationId2 = C500380Jd3.LIZ();
                        }
                        boolean zO02 = coverTemplateComponent3.O0();
                        Integer requestCode2 = coverTemplateComponent3.getCreationData().getEditReportModel().getRequestCode();
                        int uniqueCode2 = RequestToken.MIDDLE_VIDEO_CHOOSE_COVER_NEW.getUniqueCode();
                        if (requestCode2 != null && requestCode2.intValue() == uniqueCode2) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        InfiniCoverTemplateManager.LIZ(strLIZ, creationId2, zO02, z5, str5, new InterfaceC771610U8m() { // from class: com.ss.android.ugc.aweme.tools.infini.cover.template.CoverTemplateComponent$fetchTemplateByCategory$1
                            @Override // X.InterfaceC771610U8m
                            public final void onFail(ExceptionResult exceptionResult) {
                                C0S5E.LIZJ.LJ(exceptionResult.getMsg());
                                coverTemplateComponent3.setState(AFLambdaS375S0000000_18.get$arr$(213));
                            }

                            @Override // X.InterfaceC771610U8m
                            public final void onSuccess(List<CKGenericTemplateModel> list2) {
                                List<C0U9G> mutableList;
                                List<C0U9H> list3;
                                List<C0U9H> list4;
                                C771720U8x c771720U8x;
                                List<C0U9H> list5;
                                C0U9H c0u9h;
                                List<C0U9H> list6;
                                Object next2;
                                String templateId;
                                float f;
                                if (list2 != null) {
                                    SlideGenericTemplateModel slideGenericTemplateModel = slideGenericTemplateModelLJIIL2;
                                    String str6 = strLIZ;
                                    String str7 = strLIZIZ;
                                    ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
                                    int i6 = 0;
                                    for (Object obj : list2) {
                                        int i7 = i6 + 1;
                                        if (i6 < 0) {
                                            CollectionsKt__CollectionsKt.throwIndexOverflow();
                                        }
                                        CKGenericTemplateModel cKGenericTemplateModel = (CKGenericTemplateModel) obj;
                                        if (slideGenericTemplateModel != null) {
                                            templateId = slideGenericTemplateModel.getTemplateId();
                                        } else {
                                            templateId = null;
                                        }
                                        boolean zAreEqual = Intrinsics.areEqual(templateId, cKGenericTemplateModel.getTemplate_id());
                                        GenericTemplate genericTemplate = new GenericTemplate(cKGenericTemplateModel);
                                        if (zAreEqual) {
                                            f = 100.0f;
                                        } else {
                                            f = 0.0f;
                                        }
                                        arrayList2.add(new C0U9G(str6, str7, zAreEqual, genericTemplate, f, i6, null, null, 960));
                                        i6 = i7;
                                    }
                                    mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList2);
                                } else {
                                    mutableList = null;
                                }
                                C771720U8x c771720U8x2 = coverTemplateComponent3.f13254m;
                                if (c771720U8x2 != null && (list6 = c771720U8x2.LIZ) != null) {
                                    String str8 = strLIZ;
                                    Iterator<T> it2 = list6.iterator();
                                    while (true) {
                                        if (it2.hasNext()) {
                                            next2 = it2.next();
                                            if (Intrinsics.areEqual(((C0U9H) next2).LIZ, str8)) {
                                                break;
                                            }
                                        } else {
                                            next2 = null;
                                            break;
                                        }
                                    }
                                    C0U9H c0u9h2 = (C0U9H) next2;
                                    if (c0u9h2 != null) {
                                        c0u9h2.LIZJ = mutableList;
                                    }
                                }
                                C771720U8x c771720U8x3 = coverTemplateComponent3.f13254m;
                                if (c771720U8x3 != null && (list4 = c771720U8x3.LIZ) != null) {
                                    String str9 = strLIZ;
                                    Iterator<C0U9H> it3 = list4.iterator();
                                    int i8 = 0;
                                    while (true) {
                                        if (!it3.hasNext()) {
                                            break;
                                        }
                                        if (Intrinsics.areEqual(it3.next().LIZ, str9)) {
                                            if (i8 >= 0 && (c771720U8x = coverTemplateComponent3.f13254m) != null && (list5 = c771720U8x.LIZ) != null && (c0u9h = list5.get(i8)) != null) {
                                                c0u9h.LJ = true;
                                            }
                                        } else {
                                            i8++;
                                        }
                                    }
                                }
                                C771720U8x c771720U8x4 = coverTemplateComponent3.f13254m;
                                if (c771720U8x4 != null && (list3 = c771720U8x4.LIZ) != null) {
                                    String str10 = strLIZ;
                                    Iterator<T> it4 = list3.iterator();
                                    while (it4.hasNext() && !Intrinsics.areEqual(((C0U9H) it4.next()).LIZ, str10)) {
                                    }
                                }
                                CoverTemplateComponent coverTemplateComponent4 = coverTemplateComponent3;
                                coverTemplateComponent4.setState(new ALambdaS902S0100000_18(coverTemplateComponent4, 522));
                                Iterator it5 = ((ArrayList) coverTemplateComponent3.o).iterator();
                                while (it5.hasNext()) {
                                    ((Function0) it5.next()).invoke();
                                }
                                ((ArrayList) coverTemplateComponent3.o).clear();
                            }
                        });
                        return;
                    }
                    CoverDiagnoseExperienceKt.recommendCoverTemplateLog("CoverTemplateComponent >>> normal resource request");
                    Lazy lazy = InfiniNoteTemplateManager.LIZ;
                    CreationData creationData = coverTemplateComponent3.getCreationData();
                    String creationId3 = coverTemplateComponent3.getCreationData().getEditContextModel().getCreationId();
                    if (creationId3 == null) {
                        creationId3 = C500380Jd3.LIZ();
                    }
                    InfiniNoteTemplateManager.LIZIZ(creationData, strLIZ, strLIZIZ, creationId3, new InterfaceC771610U8m() { // from class: com.ss.android.ugc.aweme.tools.infini.cover.template.CoverTemplateComponent$fetchTemplateByCategory$2
                        @Override // X.InterfaceC771610U8m
                        public final void onFail(ExceptionResult exceptionResult) {
                            C0S5E.LIZJ.LJ(exceptionResult.getMsg());
                            coverTemplateComponent3.setState(AFLambdaS375S0000000_18.get$arr$(214));
                        }

                        @Override // X.InterfaceC771610U8m
                        public final void onSuccess(List<CKGenericTemplateModel> list2) {
                            List<C0U9G> mutableList;
                            List<C0U9H> list3;
                            List<C0U9H> list4;
                            C771720U8x c771720U8x;
                            List<C0U9H> list5;
                            C0U9H c0u9h;
                            List<C0U9H> list6;
                            Object next2;
                            String templateId;
                            float f;
                            if (list2 != null) {
                                SlideGenericTemplateModel slideGenericTemplateModel = slideGenericTemplateModelLJIIL2;
                                String str6 = strLIZ;
                                String str7 = strLIZIZ;
                                ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
                                int i6 = 0;
                                for (Object obj : list2) {
                                    int i7 = i6 + 1;
                                    if (i6 < 0) {
                                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                                    }
                                    CKGenericTemplateModel cKGenericTemplateModel = (CKGenericTemplateModel) obj;
                                    if (slideGenericTemplateModel != null) {
                                        templateId = slideGenericTemplateModel.getTemplateId();
                                    } else {
                                        templateId = null;
                                    }
                                    boolean zAreEqual = Intrinsics.areEqual(templateId, cKGenericTemplateModel.getTemplate_id());
                                    GenericTemplate genericTemplate = new GenericTemplate(cKGenericTemplateModel);
                                    if (zAreEqual) {
                                        f = 100.0f;
                                    } else {
                                        f = 0.0f;
                                    }
                                    arrayList2.add(new C0U9G(str6, str7, zAreEqual, genericTemplate, f, i6, null, null, 960));
                                    i6 = i7;
                                }
                                mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList2);
                            } else {
                                mutableList = null;
                            }
                            C771720U8x c771720U8x2 = coverTemplateComponent3.f13254m;
                            if (c771720U8x2 != null && (list6 = c771720U8x2.LIZ) != null) {
                                String str8 = strLIZ;
                                Iterator<T> it2 = list6.iterator();
                                while (true) {
                                    if (it2.hasNext()) {
                                        next2 = it2.next();
                                        if (Intrinsics.areEqual(((C0U9H) next2).LIZ, str8)) {
                                            break;
                                        }
                                    } else {
                                        next2 = null;
                                        break;
                                    }
                                }
                                C0U9H c0u9h2 = (C0U9H) next2;
                                if (c0u9h2 != null) {
                                    c0u9h2.LIZJ = mutableList;
                                }
                            }
                            C771720U8x c771720U8x3 = coverTemplateComponent3.f13254m;
                            if (c771720U8x3 != null && (list4 = c771720U8x3.LIZ) != null) {
                                String str9 = strLIZ;
                                Iterator<C0U9H> it3 = list4.iterator();
                                int i8 = 0;
                                while (true) {
                                    if (!it3.hasNext()) {
                                        break;
                                    }
                                    if (Intrinsics.areEqual(it3.next().LIZ, str9)) {
                                        if (i8 >= 0 && (c771720U8x = coverTemplateComponent3.f13254m) != null && (list5 = c771720U8x.LIZ) != null && (c0u9h = list5.get(i8)) != null) {
                                            c0u9h.LJ = true;
                                        }
                                    } else {
                                        i8++;
                                    }
                                }
                            }
                            C771720U8x c771720U8x4 = coverTemplateComponent3.f13254m;
                            if (c771720U8x4 != null && (list3 = c771720U8x4.LIZ) != null) {
                                String str10 = strLIZ;
                                Iterator<T> it4 = list3.iterator();
                                while (it4.hasNext() && !Intrinsics.areEqual(((C0U9H) it4.next()).LIZ, str10)) {
                                }
                            }
                            CoverTemplateComponent coverTemplateComponent4 = coverTemplateComponent3;
                            coverTemplateComponent4.setState(new ALambdaS902S0100000_18(coverTemplateComponent4, 523));
                            Iterator it5 = ((ArrayList) coverTemplateComponent3.o).iterator();
                            while (it5.hasNext()) {
                                ((Function0) it5.next()).invoke();
                            }
                            ((ArrayList) coverTemplateComponent3.o).clear();
                        }
                    });
                }
            }
        };
        if (z4) {
            if (zO0) {
                str2 = "videocover_template";
            } else {
                str2 = "videocover_template_pc";
            }
        } else {
            str2 = "picture_cover_template";
        }
        C0U9I.LIZ();
        String strNLETemplateModel_getSupportFeatureList = NLETemplateJNI.NLETemplateModel_getSupportFeatureList();
        String strLIZIZ = ((C20786516Fo) C2268221DjV.LIZ().getApplicationService()).LIZIZ();
        String str5 = Build.VERSION.RELEASE;
        String strLIZJ = C765500Tth.LIZJ();
        String str6 = Build.MODEL;
        C2268221DjV.LIZ().getApplicationService().getClass();
        String serverDeviceId = TeaAgent.getServerDeviceId();
        int iLIZ = ((C20786516Fo) C2268221DjV.LIZ().getApplicationService()).LIZ();
        boolean zLJIJI = C0TRM.LJIJI();
        String str7 = ProfileManager.VERSION;
        if (!zLJIJI) {
            str3 = "0";
        } else {
            str3 = ProfileManager.VERSION;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (!C0TRM.LJIJI()) {
            str7 = "0";
        }
        TemplateRequestModel templateRequestModel = new TemplateRequestModel("79.0.0", "loki", str2, "142710f02c3a11e8b42429f14557854a", BuildConfig.VERSION_NAME, 0, 0, strNLETemplateModel_getSupportFeatureList, null, null, strLIZIZ, "cn", str5, strLIZJ, str6, "android", serverDeviceId, Integer.valueOf(iLIZ), creationId, str3, false, false, false, null, "cn", null, null, null, str7, jCurrentTimeMillis, false);
        C2268221DjV.LIZ().LJIIJ();
        AppCoverGenericTemplateService.LIZ.LJIIZILJ(templateRequestModel).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS105S0100000_18(c0u9m, 54), new AConsumerS105S0100000_18(c0u9m, 55));
    }
}
