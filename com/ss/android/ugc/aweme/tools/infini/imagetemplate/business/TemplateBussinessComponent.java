package com.ss.android.ugc.aweme.tools.infini.imagetemplate.business;

import X.C0R66;
import X.C0RVP;
import X.C0SPM;
import X.C0U63;
import X.C0U6F;
import X.C0U7G;
import X.C0U7M;
import X.C0U7U;
import X.C0U7V;
import X.C0U7W;
import X.C0U7Z;
import X.C0U9G;
import X.C0UCM;
import X.C2268221DjV;
import X.C2274291DtI;
import X.C512870JxC;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C712070Rpi;
import X.C731830SgU;
import X.C759160TjT;
import X.C760580Tll;
import X.InterfaceC1882870yzK;
import X.InterfaceC383470Ety;
import X.InterfaceC680210QfQ;
import X.InterfaceC730710Seg;
import X.InterfaceC731710SgI;
import X.InterfaceC741680SwN;
import X.InterfaceC756950Tfu;
import X.InterfaceC771180U6v;
import X.InterfaceC771440U7v;
import android.app.Activity;
import android.os.Bundle;
import android.ss.com.vboost.CapabilityScheduler;
import androidx.activity.ComponentActivity;
import com.bytedance.als.LogicComponent;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.note.NoteMobUtils;
import com.ss.android.ugc.aweme.note.TemplateStage;
import com.ss.android.ugc.aweme.property.CreateEnableMockApplyFail;
import com.ss.android.ugc.aweme.property.EnableVBoostForPixelImageTemplate;
import com.ss.android.ugc.aweme.property.FixNewSegmentSwitchEffectBug;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditImageTemplateModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.SlideGenericTemplateModel;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniEditEffectData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.net.NetUtils;
import com.ss.android.ugc.aweme.sticker.template.GenericTemplate;
import com.ss.android.ugc.aweme.sticker.util.GenericTemplateExtKt;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.PackEditorRuntime;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.effect.INLEEffectEditorRuntime;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.aweme.tools.infini.effect.control.PixelApplyException;
import com.ss.android.ugc.aweme.tools.infini.imagetemplate.business.TemplateBussinessComponent;
import com.ss.android.ugc.aweme.tools.infini.imagetemplate.pixel.InfiniPixelTemplateComponent$useAllPack$2;
import com.ss.android.ugc.aweme.tools.infini.imagetemplate.utils.InfiniProductPackCoverTask;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.gamora.editor.effectsticker.fetcher.DefaultGenericTemplateResourceDownloader;
import com.ss.android.ugc.gamora.editor.effectsticker.mob.EditEffectPanelPerfMonitor;
import com.ss.android.ugc.gamora.editor.toolbar.optimize.OptimizeEditToolbarLocalPosition;
import com.ss.android.ugc.gamora.editor.v2.sticker.core.EditStickerAdaptApi;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS543S0200000_18;
import kotlin.jvm.internal.ALambdaS849S0100000_18;
import kotlin.jvm.internal.ALambdaS902S0100000_18;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import org.json.JSONException;

/* loaded from: classes11.dex */
public final class TemplateBussinessComponent extends LogicComponent<InterfaceC771440U7v> implements InterfaceC771440U7v, InterfaceC680210QfQ, InterfaceC1882870yzK {

    /* renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ KProperty<Object>[] f13395m;
    public final ObjectContainer a;
    public final C680150QfK b;
    public final C680150QfK c;
    public final C680160QfL d;
    public final C680150QfK e;
    public final C680160QfL f;
    public final C680160QfL g;
    public final C680160QfL h;
    public final TemplateBussinessComponent i;
    public final C680150QfK j;
    public final Lazy k;
    public final String l;

    @Override // X.InterfaceC771440U7v
    public final void close() {
    }

    @Override // X.InterfaceC771440U7v
    public final void ek0() {
    }

    @Override // X.InterfaceC771440U7v
    public final void open() {
    }

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this.i;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return this.l;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.EDIT_PAGE;
    }

    @Override // X.InterfaceC771440U7v
    public final InterfaceC741680SwN RA() {
        return u0().r5();
    }

    public final EditEffectPanelPerfMonitor s0() {
        return (EditEffectPanelPerfMonitor) this.j.getValue(this, f13395m[7]);
    }

    public final DefaultGenericTemplateResourceDownloader t0() {
        return (DefaultGenericTemplateResourceDownloader) this.k.getValue();
    }

    public final InfiniWindowsPreviewApi u0() {
        return (InfiniWindowsPreviewApi) this.b.getValue(this, f13395m[0]);
    }

    public final InterfaceC756950Tfu vd0() {
        return (InterfaceC756950Tfu) this.c.getValue(this, f13395m[1]);
    }

    @Override // X.InterfaceC771440U7v
    public final void aM0() {
        InterfaceC741680SwN interfaceC741680SwNRA = RA();
        if (interfaceC741680SwNRA != null) {
            ObjectContainer objectContainer = this.a;
            Activity activityLJ = C2274291DtI.LJ(this);
            Intrinsics.checkNotNull(activityLJ, "null cannot be cast to non-null type androidx.activity.ComponentActivity");
            C0U7M.LIZIZ(C0R66.LJ(objectContainer, (ComponentActivity) activityLJ, false), interfaceC741680SwNRA, this.a).cancel();
        }
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() throws JSONException {
        super.onCreate();
        u0().Yh().observe(this, new C512870JxC(new ALambdaS902S0100000_18(this, 681)));
        if (((Boolean) EnableVBoostForPixelImageTemplate.LIZ.getValue()).booleanValue()) {
            CapabilityScheduler.switchVboost(true);
            CapabilityScheduler.registerApplication(C2268221DjV.LIZIZ());
        }
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(TemplateBussinessComponent.class, "windowPreviewApi", "getWindowPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(TemplateBussinessComponent.class, "infProject", "getInfProject()Lcom/ss/android/ugc/aweme/tools/infini/core/InfiniProject;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(TemplateBussinessComponent.class, "editStickerApi", "getEditStickerApi()Lcom/ss/android/ugc/gamora/editor/v2/sticker/core/EditStickerApiV2;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(TemplateBussinessComponent.class, "editStickerAdaptApi", "getEditStickerAdaptApi()Lcom/ss/android/ugc/gamora/editor/v2/sticker/core/EditStickerAdaptApi;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(TemplateBussinessComponent.class, "cKTemplateApplyApi", "getCKTemplateApplyApi()Lcom/ss/android/ugc/aweme/tools/infini/applytemplate/component/ICKTemplateApplyApi;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(TemplateBussinessComponent.class, "toolbarApi", "getToolbarApi()Lcom/ss/android/ugc/aweme/toolbar/ToolbarApi;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(TemplateBussinessComponent.class, "infiniPixelTemplateApi", "getInfiniPixelTemplateApi()Lcom/ss/android/ugc/aweme/tools/infini/imagetemplate/InfiniImageTemplateApi;", 0);
        Reflection.property1(propertyReference1Impl7);
        PropertyReference1Impl propertyReference1Impl8 = new PropertyReference1Impl(TemplateBussinessComponent.class, "editEffectPanelPerfMonitor", "getEditEffectPanelPerfMonitor()Lcom/ss/android/ugc/gamora/editor/effectsticker/mob/EditEffectPanelPerfMonitor;", 0);
        Reflection.property1(propertyReference1Impl8);
        f13395m = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7, propertyReference1Impl8};
    }

    @Override // X.InterfaceC771440U7v
    public final boolean Z11(GenericTemplate template) {
        Intrinsics.checkNotNullParameter(template, "template");
        return t0().isGenericTemplateReady(template);
    }

    @Override // X.InterfaceC771440U7v
    public final void Ka0(C0U9G template) {
        Intrinsics.checkNotNullParameter(template, "template");
        Effect effect = template.LIZLLL;
        if (effect != null) {
            t0().LIZJ(effect);
        }
    }

    @Override // X.InterfaceC771440U7v
    public final void OG0(InterfaceC741680SwN pack) {
        Intrinsics.checkNotNullParameter(pack, "pack");
        ObjectContainer objectContainer = this.a;
        Activity activityLJ = C2274291DtI.LJ(this);
        Intrinsics.checkNotNull(activityLJ, "null cannot be cast to non-null type androidx.activity.ComponentActivity");
        C0U7M.LIZIZ(C0R66.LJ(objectContainer, (ComponentActivity) activityLJ, false), pack, this.a).cancel();
    }

    public TemplateBussinessComponent(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = C680170QfM.LIZ(diContainer, InfiniWindowsPreviewApi.class);
        this.c = C680170QfM.LIZ(diContainer, InterfaceC756950Tfu.class);
        this.d = C680170QfM.LIZIZ(diContainer, InterfaceC730710Seg.class);
        this.e = C680170QfM.LIZ(diContainer, EditStickerAdaptApi.class);
        this.f = C680170QfM.LIZIZ(diContainer, C0U7G.class);
        this.g = C680170QfM.LIZIZ(diContainer, C0UCM.class);
        this.h = C680170QfM.LIZIZ(diContainer, InterfaceC731710SgI.class);
        this.i = this;
        this.j = C680170QfM.LIZ(diContainer, EditEffectPanelPerfMonitor.class);
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 707));
        this.l = "TemplateBussinessComponent";
    }

    @Override // X.InterfaceC771440U7v
    public final void preload(List<? extends Effect> loadList) {
        String template_id;
        CKGenericTemplateModel genericTemplateModel;
        String template_id2;
        CKGenericTemplateModel genericTemplateModel2;
        CKGenericTemplateModel genericTemplateModel3;
        CKGenericTemplateModel genericTemplateModel4;
        Intrinsics.checkNotNullParameter(loadList, "loadList");
        if (!NetUtils.LIZJ(C2274291DtI.LJ(this))) {
            return;
        }
        for (final Effect effect : loadList) {
            C731830SgU c731830SgU = C731830SgU.LIZJ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("preload template ");
            GenericTemplate genericTemplate = GenericTemplateExtKt.toGenericTemplate(effect);
            String template_id3 = null;
            if (genericTemplate != null && (genericTemplateModel4 = genericTemplate.getGenericTemplateModel()) != null) {
                template_id = genericTemplateModel4.getTemplate_id();
            } else {
                template_id = null;
            }
            sb.append(template_id);
            c731830SgU.LIZ(StringBuilderCache.release(sb));
            GenericTemplate genericTemplate2 = GenericTemplateExtKt.toGenericTemplate(effect);
            if (genericTemplate2 != null && genericTemplate2.getGenericTemplateModel() != null) {
                DefaultGenericTemplateResourceDownloader defaultGenericTemplateResourceDownloaderT0 = t0();
                GenericTemplate genericTemplate3 = GenericTemplateExtKt.toGenericTemplate(effect);
                Intrinsics.checkNotNull(genericTemplate3);
                if (!defaultGenericTemplateResourceDownloaderT0.isGenericTemplateReady(genericTemplate3)) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("preload template need download ");
                    GenericTemplate genericTemplate4 = GenericTemplateExtKt.toGenericTemplate(effect);
                    if (genericTemplate4 != null && (genericTemplateModel3 = genericTemplate4.getGenericTemplateModel()) != null) {
                        template_id2 = genericTemplateModel3.getTemplate_id();
                    } else {
                        template_id2 = null;
                    }
                    sb2.append(template_id2);
                    c731830SgU.LIZ(StringBuilderCache.release(sb2));
                    Map<String, C0U63> map = NoteMobUtils.LIZ.LJIIJJI;
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    for (Map.Entry<String, C0U63> entry : map.entrySet()) {
                        Long l = entry.getValue().LIZJ;
                        if ((l != null && l.longValue() > 0) || entry.getValue().LIZLLL > 0) {
                            linkedHashMap.put(entry.getKey(), entry.getValue());
                        }
                    }
                    ArrayList arrayList = new ArrayList(linkedHashMap.size());
                    Iterator it = linkedHashMap.entrySet().iterator();
                    while (it.hasNext()) {
                        arrayList.add(((Map.Entry) it.next()).getKey());
                    }
                    GenericTemplate genericTemplate5 = GenericTemplateExtKt.toGenericTemplate(effect);
                    if (genericTemplate5 != null && (genericTemplateModel2 = genericTemplate5.getGenericTemplateModel()) != null) {
                        template_id3 = genericTemplateModel2.getTemplate_id();
                    }
                    if (CollectionsKt___CollectionsKt.contains(arrayList, template_id3)) {
                        C731830SgU.LIZJ.LIZ("preload template is downloading return");
                        return;
                    }
                    t0().LIZ(effect, new IFetchEffectListener() { // from class: X.0Sgi
                        @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
                        public final void onStart(Effect effect2) {
                        }

                        @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
                        public final void onSuccess(Effect effect2) {
                            String template_id4;
                            GenericTemplate genericTemplate6;
                            CKGenericTemplateModel genericTemplateModel5;
                            C731830SgU c731830SgU2 = C731830SgU.LIZJ;
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("preload template success ");
                            Effect effect3 = effect;
                            if (effect3 != null && (genericTemplate6 = GenericTemplateExtKt.toGenericTemplate(effect3)) != null && (genericTemplateModel5 = genericTemplate6.getGenericTemplateModel()) != null) {
                                template_id4 = genericTemplateModel5.getTemplate_id();
                            } else {
                                template_id4 = null;
                            }
                            sb3.append(template_id4);
                            c731830SgU2.LIZ(StringBuilderCache.release(sb3));
                        }

                        @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
                        public final void onFail(Effect effect2, ExceptionResult e) {
                            String template_id4;
                            GenericTemplate genericTemplate6;
                            CKGenericTemplateModel genericTemplateModel5;
                            Intrinsics.checkNotNullParameter(e, "e");
                            C731830SgU c731830SgU2 = C731830SgU.LIZJ;
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("preload template error ");
                            if (effect2 != null && (genericTemplate6 = GenericTemplateExtKt.toGenericTemplate(effect2)) != null && (genericTemplateModel5 = genericTemplate6.getGenericTemplateModel()) != null) {
                                template_id4 = genericTemplateModel5.getTemplate_id();
                            } else {
                                template_id4 = null;
                            }
                            sb3.append(template_id4);
                            c731830SgU2.LJ(StringBuilderCache.release(sb3));
                        }
                    });
                }
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("preload template has cache ");
            GenericTemplate genericTemplate6 = GenericTemplateExtKt.toGenericTemplate(effect);
            if (genericTemplate6 != null && (genericTemplateModel = genericTemplate6.getGenericTemplateModel()) != null) {
                template_id3 = genericTemplateModel.getTemplate_id();
            }
            sb3.append(template_id3);
            c731830SgU.LIZ(StringBuilderCache.release(sb3));
        }
    }

    @Override // X.InterfaceC771440U7v
    public final void dl(InterfaceC741680SwN pack, final C0U7V callback) {
        GenericTemplate genericTemplate;
        Intrinsics.checkNotNullParameter(pack, "pack");
        Intrinsics.checkNotNullParameter(callback, "callback");
        GenericTemplate genericTemplateLJIILLIIL = C760580Tll.LJIILLIIL(pack);
        ObjectContainer objectContainer = this.a;
        Activity activityLJ = C2274291DtI.LJ(this);
        Intrinsics.checkNotNull(activityLJ, "null cannot be cast to non-null type androidx.activity.ComponentActivity");
        C0U7U c0u7uLIZIZ = C0U7M.LIZIZ(C0R66.LJ(objectContainer, (ComponentActivity) activityLJ, false), pack, this.a);
        if (genericTemplateLJIILLIIL != null) {
            genericTemplate = GenericTemplateExtKt.toGenericTemplate(genericTemplateLJIILLIIL);
        } else {
            genericTemplate = null;
        }
        c0u7uLIZIZ.LIZ(genericTemplate, null, new InterfaceC771180U6v() { // from class: X.0U7T
            @Override // X.InterfaceC771180U6v
            public final void LIZ() {
            }

            @Override // X.InterfaceC771180U6v
            public final void LIZIZ() {
            }

            @Override // X.InterfaceC771180U6v
            public final void LIZJ() {
            }

            @Override // X.InterfaceC771180U6v
            public final void LJFF() {
            }

            @Override // X.InterfaceC771180U6v
            public final void LJI() {
            }

            @Override // X.InterfaceC771180U6v
            public final void LIZLLL(PixelApplyException pixelApplyException) {
                C0U7V c0u7v = callback;
                Integer code = pixelApplyException.getCode();
                String msg = pixelApplyException.getMsg();
                if (msg == null) {
                    msg = "";
                }
                c0u7v.onFail(code, msg);
            }

            @Override // X.InterfaceC771180U6v
            public final void LJ(InterfaceC741680SwN interfaceC741680SwN, boolean z) {
                callback.LIZ(interfaceC741680SwN);
            }
        }, false);
    }

    public static final void x0(TemplateBussinessComponent templateBussinessComponent, C0U7Z c0u7z) {
        AtomicInteger atomicInteger = new AtomicInteger(templateBussinessComponent.vd0().LJJIJLIJ().size() - 1);
        Iterator<T> it = templateBussinessComponent.vd0().LJJIJLIJ().iterator();
        while (it.hasNext()) {
            new InfiniProductPackCoverTask(C2274291DtI.LJ(templateBussinessComponent), templateBussinessComponent.vd0(), (InterfaceC741680SwN) it.next(), new ALambdaS543S0200000_18(atomicInteger, c0u7z, 71)).LIZ();
        }
    }

    @Override // X.InterfaceC771440U7v
    public final void XM(C0U9G c0u9g, final InfiniPixelTemplateComponent$useAllPack$2 callBack) {
        Intrinsics.checkNotNullParameter(callBack, "callBack");
        if (c0u9g == null) {
            return;
        }
        List<InterfaceC741680SwN> listLJJIJLIJ = vd0().LJJIJLIJ();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listLJJIJLIJ) {
            if (!C760580Tll.LJII((InterfaceC741680SwN) obj)) {
                arrayList.add(obj);
            }
        }
        final AtomicInteger atomicInteger = new AtomicInteger(arrayList.size() - 1);
        Iterator it = arrayList.iterator();
        final int i = 0;
        while (it.hasNext()) {
            Object next = it.next();
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            final InterfaceC741680SwN interfaceC741680SwN = (InterfaceC741680SwN) next;
            Eo(interfaceC741680SwN, c0u9g, new C0U7V() { // from class: X.0U7N
                @Override // X.C0U7V
                public final void LIZ(InterfaceC741680SwN interfaceC741680SwN2) {
                    C731830SgU c731830SgU = C731830SgU.LIZJ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("apply success ");
                    sb.append(i);
                    c731830SgU.LIZIZ("NLEMainTrackManagerImpl", StringBuilderCache.release(sb));
                    interfaceC741680SwN.getEditor().LJIIJ().LJJJLL("useAllPixelPack");
                    if (atomicInteger.decrementAndGet() == 0) {
                        TemplateBussinessComponent.x0(this, callBack);
                    }
                }

                @Override // X.C0U7V
                public final void onFail(Integer num, String msg) {
                    Intrinsics.checkNotNullParameter(msg, "msg");
                    if (atomicInteger.decrementAndGet() == 0) {
                        TemplateBussinessComponent.x0(this, callBack);
                    }
                }
            });
            i = i2;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC771440U7v
    public final void hq(InterfaceC741680SwN pack, boolean z) {
        Boolean boolValueOf;
        Set<String> set;
        Intrinsics.checkNotNullParameter(pack, "pack");
        if (!z) {
            C0SPM c0spm = (C0SPM) u0().WL().getValue();
            if (c0spm != null && (set = c0spm.LIZIZ) != null) {
                boolValueOf = Boolean.valueOf(set.contains("INFINI_TEMPLATE_FOCUS"));
            } else {
                boolValueOf = null;
            }
            boolean zLIZLLL = C759160TjT.LIZLLL(boolValueOf);
            if (zLIZLLL) {
                u0().rV("INFINI_TEMPLATE_FOCUS", false);
            }
            u0().j70(pack, true, true, true, true, zLIZLLL, "INFINI_TEMPLATE_FOCUS", InfiniWindowsPreviewApi.PackFrom.INFINI_TEMPLATE_CHANGE_PACK);
        }
    }

    @Override // X.InterfaceC771440U7v
    public final void OU0(InterfaceC741680SwN pack, Effect effect) {
        String effect_id;
        String effect_id2;
        String effect_id3;
        String unzipPath;
        String extra_tag;
        String effect_id4;
        String effectUUidInNle;
        INLEEffectEditorRuntime iNLEEffectEditorRuntimeLJI;
        EditImageTemplateModel imageTemplateModel;
        EditImageTemplateModel imageTemplateModel2;
        EditImageTemplateModel imageTemplateModel3;
        EditImageTemplateModel imageTemplateModel4;
        InfiniEditEffectData editPageEffectData;
        EditImageTemplateModel imageTemplateModel5;
        Effect effect2;
        Intrinsics.checkNotNullParameter(pack, "pack");
        String effect_id5 = null;
        InfiniPackData data = pack.getData();
        if (data != null && (editPageEffectData = data.getEditPageEffectData()) != null && (imageTemplateModel5 = editPageEffectData.getImageTemplateModel()) != null && (effect2 = imageTemplateModel5.getEffect()) != null) {
            effect_id = effect2.getEffect_id();
        } else {
            effect_id = null;
        }
        if (effect != null) {
            effect_id2 = effect.getEffect_id();
        } else {
            effect_id2 = null;
        }
        if (Intrinsics.areEqual(effect_id, effect_id2)) {
            return;
        }
        TemplateStage templateStage = TemplateStage.START_APPLY;
        if (effect != null) {
            effect_id3 = effect.getEffect_id();
        } else {
            effect_id3 = null;
        }
        NoteMobUtils.LJJJJLL(templateStage, effect_id3, false, 0, false, false, null, 508);
        C712070Rpi c712070Rpi = new C712070Rpi();
        c712070Rpi.LIZJ = 0L;
        c712070Rpi.LIZLLL = -2L;
        if (effect != null) {
            unzipPath = effect.getUnzipPath();
        } else {
            unzipPath = null;
        }
        c712070Rpi.LJ = unzipPath;
        if (effect != null) {
            extra_tag = effect.getExtra_tag();
        } else {
            extra_tag = null;
        }
        c712070Rpi.LJFF = extra_tag;
        if (effect != null) {
            effect_id4 = effect.getEffect_id();
        } else {
            effect_id4 = null;
        }
        c712070Rpi.LJI = effect_id4;
        pack.getEditor().LJIJI();
        InfiniPackData data2 = pack.getData();
        InfiniEditEffectData editPageEffectData2 = data2.getEditPageEffectData();
        if (editPageEffectData2 != null && (imageTemplateModel4 = editPageEffectData2.getImageTemplateModel()) != null) {
            effectUUidInNle = imageTemplateModel4.getEffectUUidInNle();
        } else {
            effectUUidInNle = null;
        }
        PackEditorRuntime editor = pack.getEditor();
        if (editor != null && (iNLEEffectEditorRuntimeLJI = editor.LJI()) != null) {
            if (effectUUidInNle != null && effectUUidInNle.length() != 0) {
                if (FixNewSegmentSwitchEffectBug.LIZ()) {
                    Intrinsics.checkNotNull(effectUUidInNle);
                    iNLEEffectEditorRuntimeLJI.y5(effectUUidInNle);
                    c712070Rpi.LJIIJJI = Boolean.FALSE;
                    c712070Rpi.LJIJI = true;
                    String strB5 = iNLEEffectEditorRuntimeLJI.b5(c712070Rpi);
                    InfiniEditEffectData editPageEffectData3 = data2.getEditPageEffectData();
                    if (editPageEffectData3 != null && (imageTemplateModel3 = editPageEffectData3.getImageTemplateModel()) != null) {
                        imageTemplateModel3.setEffectUUidInNle(strB5);
                    }
                } else {
                    Intrinsics.checkNotNull(effectUUidInNle);
                    c712070Rpi.LIZIZ(effectUUidInNle);
                    iNLEEffectEditorRuntimeLJI.G5(c712070Rpi);
                }
            } else {
                c712070Rpi.LJIIJJI = Boolean.FALSE;
                if (FixNewSegmentSwitchEffectBug.LIZ()) {
                    c712070Rpi.LJIJI = true;
                }
                String strB52 = iNLEEffectEditorRuntimeLJI.b5(c712070Rpi);
                InfiniEditEffectData editPageEffectData4 = data2.getEditPageEffectData();
                if (editPageEffectData4 != null && (imageTemplateModel = editPageEffectData4.getImageTemplateModel()) != null) {
                    imageTemplateModel.setEffectUUidInNle(strB52);
                }
            }
            InfiniEditEffectData editPageEffectData5 = data2.getEditPageEffectData();
            if (editPageEffectData5 != null && (imageTemplateModel2 = editPageEffectData5.getImageTemplateModel()) != null) {
                imageTemplateModel2.setEffect(effect);
            }
        }
        TemplateStage templateStage2 = TemplateStage.APPLY_FINISH;
        if (effect != null) {
            effect_id5 = effect.getEffect_id();
        }
        NoteMobUtils.LJJJJLL(templateStage2, effect_id5, false, 0, true, false, null, 492);
    }

    @Override // X.InterfaceC771440U7v
    public final void M11(InterfaceC741680SwN pack, final GenericTemplate genericTemplate, final C0U6F callback) {
        Intrinsics.checkNotNullParameter(pack, "pack");
        Intrinsics.checkNotNullParameter(callback, "callback");
        ObjectContainer objectContainer = this.a;
        Activity activityLJ = C2274291DtI.LJ(this);
        Intrinsics.checkNotNull(activityLJ, "null cannot be cast to non-null type androidx.activity.ComponentActivity");
        C0U7M.LIZIZ(C0R66.LJ(objectContainer, (ComponentActivity) activityLJ, false), pack, this.a).LIZ(null, GenericTemplateExtKt.toGenericTemplate(genericTemplate), new InterfaceC771180U6v() { // from class: X.0U7O
            @Override // X.InterfaceC771180U6v
            public final void LJI() {
            }

            @Override // X.InterfaceC771180U6v
            public final void LIZ() {
                this.s0().LJJI(genericTemplate, System.currentTimeMillis());
            }

            @Override // X.InterfaceC771180U6v
            public final void LIZIZ() {
                this.s0().LJJIJ(genericTemplate, System.currentTimeMillis());
            }

            @Override // X.InterfaceC771180U6v
            public final void LIZJ() {
                this.s0().LJJIII(genericTemplate, System.currentTimeMillis());
            }

            @Override // X.InterfaceC771180U6v
            public final void LJFF() {
                this.s0().LJJIIJ(genericTemplate, System.currentTimeMillis());
            }

            @Override // X.InterfaceC771180U6v
            public final void LIZLLL(PixelApplyException pixelApplyException) {
                EditEffectPanelPerfMonitor.LJIILL(this.s0(), genericTemplate, System.currentTimeMillis(), pixelApplyException.getCode(), pixelApplyException.getMsg(), null, 48);
            }

            @Override // X.InterfaceC771180U6v
            public final void LJ(InterfaceC741680SwN interfaceC741680SwN, boolean z) {
                if (!z) {
                    callback.LIZ(null);
                }
            }
        }, true);
    }

    @Override // X.InterfaceC771440U7v
    public final void zh1(C0U9G template, final C0U7W downloadCallback, boolean z) {
        CKGenericTemplateModel genericTemplateModel;
        GenericTemplate genericTemplate;
        Intrinsics.checkNotNullParameter(template, "template");
        Intrinsics.checkNotNullParameter(downloadCallback, "downloadCallback");
        Effect effect = template.LIZLLL;
        GenericTemplate genericTemplate2 = null;
        if (effect != null && (genericTemplate = GenericTemplateExtKt.toGenericTemplate(effect)) != null) {
            genericTemplateModel = genericTemplate.getGenericTemplateModel();
        } else {
            genericTemplateModel = null;
        }
        if (genericTemplateModel == null) {
            downloadCallback.onFail("模版不存在", 0);
            return;
        }
        DefaultGenericTemplateResourceDownloader defaultGenericTemplateResourceDownloaderT0 = t0();
        Effect effect2 = template.LIZLLL;
        if (effect2 != null) {
            genericTemplate2 = GenericTemplateExtKt.toGenericTemplate(effect2);
        }
        Intrinsics.checkNotNull(genericTemplate2);
        if (defaultGenericTemplateResourceDownloaderT0.isGenericTemplateReady(genericTemplate2)) {
            downloadCallback.onProgress(100.0f);
            downloadCallback.onSuccess();
        } else {
            DefaultGenericTemplateResourceDownloader defaultGenericTemplateResourceDownloaderT02 = t0();
            Effect effect3 = template.LIZLLL;
            Intrinsics.checkNotNull(effect3);
            defaultGenericTemplateResourceDownloaderT02.LIZIZ(effect3, new C0RVP() { // from class: X.0U7P
                @Override // X.C0RVP
                public final void onDownloading(Effect effect4, Bundle bundle) {
                }

                @Override // X.C0RVP
                public final void onSuccess(Effect effect4, Bundle bundle) {
                    C731830SgU.LIZJ.LIZ("down load success");
                    downloadCallback.onProgress(100.0f);
                    downloadCallback.onSuccess();
                }

                @Override // X.C0RVP
                public final void onProgress(Effect effect4, int i, Bundle bundle) {
                    C731830SgU c731830SgU = C731830SgU.LIZJ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("down load onProgress ");
                    sb.append(i);
                    c731830SgU.LJ(StringBuilderCache.release(sb));
                    downloadCallback.onProgress(i);
                }

                /* JADX WARN: Removed duplicated region for block: B:14:0x0035 A[PHI: r1
                  0x0035: PHI (r1v4 java.lang.String) = (r1v2 java.lang.String), (r1v5 java.lang.String) binds: [B:10:0x002e, B:8:0x002a] A[DONT_GENERATE, DONT_INLINE]] */
                @Override // X.C0RVP
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void onFailed(com.ss.android.ugc.effectmanager.effect.model.Effect r4, com.ss.android.ugc.effectmanager.common.task.ExceptionResult r5, android.os.Bundle r6) {
                    /*
                        r3 = this;
                        X.0SgU r2 = X.C731830SgU.LIZJ
                        java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                        java.lang.String r0 = "down load onFailed "
                        r1.append(r0)
                        if (r5 == 0) goto L3a
                        java.lang.String r0 = r5.getMsg()
                    L11:
                        r1.append(r0)
                        java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                        r2.LJ(r0)
                        X.0U7W r1 = r1
                        r0 = 1120403456(0x42c80000, float:100.0)
                        r1.onProgress(r0)
                        X.0U7W r2 = r1
                        if (r5 == 0) goto L2c
                        java.lang.String r1 = r5.getMsg()
                        if (r1 != 0) goto L35
                    L2c:
                        java.lang.String r1 = ""
                        if (r5 != 0) goto L35
                        r0 = -1
                    L31:
                        r2.onFail(r1, r0)
                        return
                    L35:
                        int r0 = r5.getErrorCode()
                        goto L31
                    L3a:
                        r0 = 0
                        goto L11
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C0U7P.onFailed(com.ss.android.ugc.effectmanager.effect.model.Effect, com.ss.android.ugc.effectmanager.common.task.ExceptionResult, android.os.Bundle):void");
                }
            }, false, z);
        }
    }

    @Override // X.InterfaceC771440U7v
    public final void Eo(final InterfaceC741680SwN pack, final C0U9G c0u9g, final C0U7V callback) {
        String preprocessingImageTemplate;
        String template_id;
        String template_id2;
        String template_id3;
        GenericTemplate genericTemplate;
        Effect effect;
        SlideGenericTemplateModel slideGenericTemplateModelLJIIL;
        Effect effect2;
        GenericTemplate genericTemplate2;
        GenericTemplate genericTemplate3;
        CKGenericTemplateModel genericTemplateModel;
        Effect effect3;
        GenericTemplate genericTemplate4;
        CKGenericTemplateModel genericTemplateModel2;
        GenericTemplate genericTemplate5;
        CKGenericTemplateModel genericTemplateModel3;
        Intrinsics.checkNotNullParameter(pack, "pack");
        Intrinsics.checkNotNullParameter(callback, "callback");
        GenericTemplate genericTemplate6 = null;
        if (c0u9g == null) {
            callback.onFail(null, "template not exit");
            return;
        }
        InfiniEditEffectData editPageEffectData = pack.getData().getEditPageEffectData();
        if (editPageEffectData != null) {
            preprocessingImageTemplate = editPageEffectData.getPreprocessingImageTemplate();
        } else {
            preprocessingImageTemplate = null;
        }
        Effect effect4 = c0u9g.LIZLLL;
        if (effect4 != null && (genericTemplate5 = GenericTemplateExtKt.toGenericTemplate(effect4)) != null && (genericTemplateModel3 = genericTemplate5.getGenericTemplateModel()) != null) {
            template_id = genericTemplateModel3.getTemplate_id();
        } else {
            template_id = null;
        }
        if (Intrinsics.areEqual(preprocessingImageTemplate, template_id)) {
            return;
        }
        SlideGenericTemplateModel slideGenericTemplateModelLJIIL2 = C760580Tll.LJIIL(pack);
        if (slideGenericTemplateModelLJIIL2 != null && (effect3 = slideGenericTemplateModelLJIIL2.getEffect()) != null && (genericTemplate4 = GenericTemplateExtKt.toGenericTemplate(effect3)) != null && (genericTemplateModel2 = genericTemplate4.getGenericTemplateModel()) != null) {
            template_id2 = genericTemplateModel2.getTemplate_id();
        } else {
            template_id2 = null;
        }
        Effect effect5 = c0u9g.LIZLLL;
        if (effect5 != null && (genericTemplate3 = GenericTemplateExtKt.toGenericTemplate(effect5)) != null && (genericTemplateModel = genericTemplate3.getGenericTemplateModel()) != null) {
            template_id3 = genericTemplateModel.getTemplate_id();
        } else {
            template_id3 = null;
        }
        if (!Intrinsics.areEqual(template_id2, template_id3) || ((slideGenericTemplateModelLJIIL = C760580Tll.LJIIL(pack)) != null && (effect2 = slideGenericTemplateModelLJIIL.getEffect()) != null && (genericTemplate2 = GenericTemplateExtKt.toGenericTemplate(effect2)) != null && genericTemplate2.preprocessFailed())) {
            if (((Boolean) CreateEnableMockApplyFail.LIZ.getValue()).booleanValue()) {
                callback.onFail(null, "mock fail");
                return;
            }
            ObjectContainer objectContainer = this.a;
            Activity activityLJ = C2274291DtI.LJ(this);
            Intrinsics.checkNotNull(activityLJ, "null cannot be cast to non-null type androidx.activity.ComponentActivity");
            C0U7U c0u7uLIZIZ = C0U7M.LIZIZ(C0R66.LJ(objectContainer, (ComponentActivity) activityLJ, false), pack, this.a);
            SlideGenericTemplateModel slideGenericTemplateModelLJIIL3 = C760580Tll.LJIIL(pack);
            if (slideGenericTemplateModelLJIIL3 != null && (effect = slideGenericTemplateModelLJIIL3.getEffect()) != null) {
                genericTemplate = GenericTemplateExtKt.toGenericTemplate(effect);
            } else {
                genericTemplate = null;
            }
            Effect effect6 = c0u9g.LIZLLL;
            if (effect6 != null) {
                genericTemplate6 = GenericTemplateExtKt.toGenericTemplate(effect6);
            }
            c0u7uLIZIZ.LIZ(genericTemplate, genericTemplate6, new InterfaceC771180U6v() { // from class: X.0U7L
                @Override // X.InterfaceC771180U6v
                public final void LIZ() {
                    this.LIZ.s0().LJJI(c0u9g.LIZLLL, System.currentTimeMillis());
                }

                @Override // X.InterfaceC771180U6v
                public final void LIZIZ() {
                    this.LIZ.s0().LJJIJ(c0u9g.LIZLLL, System.currentTimeMillis());
                }

                @Override // X.InterfaceC771180U6v
                public final void LIZJ() {
                    this.LIZ.s0().LJJIII(c0u9g.LIZLLL, System.currentTimeMillis());
                }

                @Override // X.InterfaceC771180U6v
                public final void LJFF() {
                    this.LIZ.s0().LJJIIJ(c0u9g.LIZLLL, System.currentTimeMillis());
                }

                @Override // X.InterfaceC771180U6v
                public final void LJI() {
                    String template_id4;
                    CKGenericTemplateModel genericTemplateModel4;
                    SlideGenericTemplateModel slideGenericTemplateModelLJIIL4 = C760580Tll.LJIIL(pack);
                    if (slideGenericTemplateModelLJIIL4 != null) {
                        slideGenericTemplateModelLJIIL4.setLastSelectCategoryId(c0u9g.LIZ);
                    }
                    SlideGenericTemplateModel slideGenericTemplateModelLJIIL5 = C760580Tll.LJIIL(pack);
                    if (slideGenericTemplateModelLJIIL5 != null) {
                        slideGenericTemplateModelLJIIL5.setLastSelectCategoryName(c0u9g.LIZIZ);
                    }
                    SlideGenericTemplateModel slideGenericTemplateModelLJIIL6 = C760580Tll.LJIIL(pack);
                    if (slideGenericTemplateModelLJIIL6 != null) {
                        GenericTemplate genericTemplate7 = (GenericTemplate) c0u9g.LIZLLL;
                        if (genericTemplate7 != null && (genericTemplateModel4 = genericTemplate7.getGenericTemplateModel()) != null) {
                            template_id4 = genericTemplateModel4.getTemplate_id();
                        } else {
                            template_id4 = null;
                        }
                        slideGenericTemplateModelLJIIL6.setLastSelectTemplateId(template_id4);
                    }
                }

                @Override // X.InterfaceC771180U6v
                public final void LIZLLL(PixelApplyException pixelApplyException) {
                    EditEffectPanelPerfMonitor.LJIILL(this.LIZ.s0(), c0u9g.LIZLLL, System.currentTimeMillis(), pixelApplyException.getCode(), pixelApplyException.getMsg(), null, 48);
                    C0U7V c0u7v = callback;
                    Integer code = pixelApplyException.getCode();
                    String msg = pixelApplyException.getMsg();
                    if (msg == null) {
                        msg = "apply error";
                    }
                    c0u7v.onFail(code, msg);
                }

                @Override // X.InterfaceC771180U6v
                public final void LJ(InterfaceC741680SwN interfaceC741680SwN, boolean z) {
                    InterfaceC741680SwN interfaceC741680SwN2;
                    CKGenericTemplateModel genericTemplateModel4;
                    TemplateBussinessComponent templateBussinessComponent = this.LIZ;
                    InterfaceC741680SwN interfaceC741680SwN3 = pack;
                    C0U9G c0u9g2 = c0u9g;
                    C0U7V c0u7v = callback;
                    templateBussinessComponent.getClass();
                    if (c0u9g2 != null) {
                        if (interfaceC741680SwN == null) {
                            interfaceC741680SwN2 = interfaceC741680SwN3;
                        } else {
                            interfaceC741680SwN2 = interfaceC741680SwN;
                        }
                        String template_id4 = null;
                        if (z) {
                            SlideGenericTemplateModel slideGenericTemplateModelLJIIL4 = C760580Tll.LJIIL(interfaceC741680SwN2);
                            if (slideGenericTemplateModelLJIIL4 != null) {
                                slideGenericTemplateModelLJIIL4.setCategoryId(null);
                            }
                            SlideGenericTemplateModel slideGenericTemplateModelLJIIL5 = C760580Tll.LJIIL(interfaceC741680SwN2);
                            if (slideGenericTemplateModelLJIIL5 != null) {
                                slideGenericTemplateModelLJIIL5.setCategoryName(null);
                            }
                            if (interfaceC741680SwN != null) {
                                SlideGenericTemplateModel slideGenericTemplateModelLJIIL6 = C760580Tll.LJIIL(interfaceC741680SwN3);
                                if (slideGenericTemplateModelLJIIL6 != null) {
                                    slideGenericTemplateModelLJIIL6.setLastSelectCategoryId(null);
                                }
                                SlideGenericTemplateModel slideGenericTemplateModelLJIIL7 = C760580Tll.LJIIL(interfaceC741680SwN3);
                                if (slideGenericTemplateModelLJIIL7 != null) {
                                    slideGenericTemplateModelLJIIL7.setLastSelectCategoryName(null);
                                }
                                SlideGenericTemplateModel slideGenericTemplateModelLJIIL8 = C760580Tll.LJIIL(interfaceC741680SwN3);
                                if (slideGenericTemplateModelLJIIL8 != null) {
                                    slideGenericTemplateModelLJIIL8.setLastSelectTemplateId(null);
                                }
                                C0UCM c0ucm = (C0UCM) templateBussinessComponent.g.getValue(templateBussinessComponent, TemplateBussinessComponent.f13395m[5]);
                                if (c0ucm != null) {
                                    c0ucm.jI(OptimizeEditToolbarLocalPosition.CROP, true);
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        SlideGenericTemplateModel slideGenericTemplateModelLJIIL9 = C760580Tll.LJIIL(interfaceC741680SwN2);
                        if (slideGenericTemplateModelLJIIL9 != null) {
                            slideGenericTemplateModelLJIIL9.setCategoryId(c0u9g2.LIZ);
                        }
                        SlideGenericTemplateModel slideGenericTemplateModelLJIIL10 = C760580Tll.LJIIL(interfaceC741680SwN2);
                        if (slideGenericTemplateModelLJIIL10 != null) {
                            slideGenericTemplateModelLJIIL10.setCategoryName(c0u9g2.LIZIZ);
                        }
                        if (interfaceC741680SwN != null) {
                            SlideGenericTemplateModel slideGenericTemplateModelLJIIL11 = C760580Tll.LJIIL(interfaceC741680SwN3);
                            if (slideGenericTemplateModelLJIIL11 != null) {
                                slideGenericTemplateModelLJIIL11.setLastSelectCategoryId(null);
                            }
                            SlideGenericTemplateModel slideGenericTemplateModelLJIIL12 = C760580Tll.LJIIL(interfaceC741680SwN3);
                            if (slideGenericTemplateModelLJIIL12 != null) {
                                slideGenericTemplateModelLJIIL12.setLastSelectCategoryName(null);
                            }
                            SlideGenericTemplateModel slideGenericTemplateModelLJIIL13 = C760580Tll.LJIIL(interfaceC741680SwN3);
                            if (slideGenericTemplateModelLJIIL13 != null) {
                                slideGenericTemplateModelLJIIL13.setLastSelectTemplateId(null);
                            }
                            SlideGenericTemplateModel slideGenericTemplateModelLJIIL14 = C760580Tll.LJIIL(interfaceC741680SwN);
                            if (slideGenericTemplateModelLJIIL14 != null) {
                                slideGenericTemplateModelLJIIL14.setLastSelectCategoryId(c0u9g2.LIZ);
                            }
                            SlideGenericTemplateModel slideGenericTemplateModelLJIIL15 = C760580Tll.LJIIL(interfaceC741680SwN);
                            if (slideGenericTemplateModelLJIIL15 != null) {
                                slideGenericTemplateModelLJIIL15.setLastSelectCategoryName(c0u9g2.LIZIZ);
                            }
                            SlideGenericTemplateModel slideGenericTemplateModelLJIIL16 = C760580Tll.LJIIL(interfaceC741680SwN);
                            if (slideGenericTemplateModelLJIIL16 != null) {
                                GenericTemplate genericTemplate7 = (GenericTemplate) c0u9g2.LIZLLL;
                                if (genericTemplate7 != null && (genericTemplateModel4 = genericTemplate7.getGenericTemplateModel()) != null) {
                                    template_id4 = genericTemplateModel4.getTemplate_id();
                                }
                                slideGenericTemplateModelLJIIL16.setLastSelectTemplateId(template_id4);
                            }
                        }
                        c0u7v.LIZ(interfaceC741680SwN);
                    }
                }
            }, false);
            return;
        }
        callback.LIZ(null);
    }

    @Override // X.InterfaceC771440U7v
    public final void ee1(InterfaceC741680SwN pack, Effect effect, final Effect effect2, final C0U7V callback) {
        String template_id;
        String template_id2;
        CKGenericTemplateModel genericTemplateModel;
        GenericTemplate genericTemplate;
        GenericTemplate genericTemplate2;
        CKGenericTemplateModel genericTemplateModel2;
        Intrinsics.checkNotNullParameter(pack, "pack");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (effect == null) {
            return;
        }
        GenericTemplate genericTemplate3 = null;
        if (effect2 != null && (genericTemplate = GenericTemplateExtKt.toGenericTemplate(effect2)) != null && (genericTemplate2 = GenericTemplateExtKt.toGenericTemplate(genericTemplate)) != null && (genericTemplateModel2 = genericTemplate2.getGenericTemplateModel()) != null) {
            template_id = genericTemplateModel2.getTemplate_id();
        } else {
            template_id = null;
        }
        GenericTemplate genericTemplate4 = GenericTemplateExtKt.toGenericTemplate(effect);
        if (genericTemplate4 != null && (genericTemplateModel = genericTemplate4.getGenericTemplateModel()) != null) {
            template_id2 = genericTemplateModel.getTemplate_id();
        } else {
            template_id2 = null;
        }
        if (Intrinsics.areEqual(template_id, template_id2)) {
            callback.LIZ(null);
            return;
        }
        ObjectContainer objectContainer = this.a;
        Activity activityLJ = C2274291DtI.LJ(this);
        Intrinsics.checkNotNull(activityLJ, "null cannot be cast to non-null type androidx.activity.ComponentActivity");
        C0U7U c0u7uLIZIZ = C0U7M.LIZIZ(C0R66.LJ(objectContainer, (ComponentActivity) activityLJ, false), pack, this.a);
        if (effect2 != null) {
            genericTemplate3 = GenericTemplateExtKt.toGenericTemplate(effect2);
        }
        c0u7uLIZIZ.LIZ(genericTemplate3, GenericTemplateExtKt.toGenericTemplate(effect), new InterfaceC771180U6v() { // from class: X.0U7Q
            @Override // X.InterfaceC771180U6v
            public final void LJI() {
            }

            @Override // X.InterfaceC771180U6v
            public final void LIZ() {
                this.s0().LJJI(effect2, System.currentTimeMillis());
            }

            @Override // X.InterfaceC771180U6v
            public final void LIZIZ() {
                this.s0().LJJIJ(effect2, System.currentTimeMillis());
            }

            @Override // X.InterfaceC771180U6v
            public final void LIZJ() {
                this.s0().LJJIII(effect2, System.currentTimeMillis());
            }

            @Override // X.InterfaceC771180U6v
            public final void LJFF() {
                this.s0().LJJIIJ(effect2, System.currentTimeMillis());
            }

            @Override // X.InterfaceC771180U6v
            public final void LIZLLL(PixelApplyException pixelApplyException) {
                EditEffectPanelPerfMonitor.LJIILL(this.s0(), effect2, System.currentTimeMillis(), pixelApplyException.getCode(), pixelApplyException.getMsg(), null, 48);
            }

            @Override // X.InterfaceC771180U6v
            public final void LJ(InterfaceC741680SwN interfaceC741680SwN, boolean z) {
                if (!z) {
                    callback.LIZ(null);
                }
            }
        }, false);
    }
}
