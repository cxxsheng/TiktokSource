package com.ss.android.ugc.aweme.tools.infini.generictemplate.slide;

import X.AbstractC1373430lje;
import X.AbstractC2274651Dts;
import X.C03MB;
import X.C0GOD;
import X.C0GYI;
import X.C0SGT;
import X.C0SH7;
import X.C0SHF;
import X.C0SM6;
import X.C0U7K;
import X.C0U83;
import X.C0U8H;
import X.C0U93;
import X.C0UAZ;
import X.C0UCE;
import X.C0UCH;
import X.C0UCM;
import X.C0UCO;
import X.C0UCP;
import X.C0UCR;
import X.C0UCT;
import X.C0UCW;
import X.C0UCX;
import X.C0UCY;
import X.C0UCZ;
import X.C0UD0;
import X.C1098190eZi;
import X.C1373250ljM;
import X.C1373390lja;
import X.C1831280xe7;
import X.C1875650yng;
import X.C2268221DjV;
import X.C2274291DtI;
import X.C2301191Eva;
import X.C2306301F9d;
import X.C425660Gfp;
import X.C545170LJo;
import X.C679470QeE;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C694510R5y;
import X.C700680RTr;
import X.C707180Rhp;
import X.C707230Rhu;
import X.C707430RiE;
import X.C722780SGr;
import X.C725690SRw;
import X.C759160TjT;
import X.C761040TmV;
import X.C768780Tyz;
import X.C769280Tzn;
import X.C772090UAi;
import X.C772590UCg;
import X.C772610UCi;
import X.C772660UCn;
import X.C772670UCo;
import X.C772700UCr;
import X.InterfaceC1373650lk0;
import X.InterfaceC1875680ynj;
import X.InterfaceC1882870yzK;
import X.InterfaceC383470Ety;
import X.InterfaceC429700GmL;
import X.InterfaceC429780GmT;
import X.InterfaceC680210QfQ;
import X.InterfaceC707270Rhy;
import X.InterfaceC732090Sgu;
import X.InterfaceC740260Su5;
import X.InterfaceC740850Sv2;
import X.InterfaceC761440Tn9;
import X.InterfaceC762870TpS;
import X.InterfaceC767530Twy;
import X.InterfaceC768280TyB;
import X.InterfaceC771100U6n;
import X.InterfaceC771110U6o;
import X.InterfaceC771270U7e;
import X.InterfaceC771550U8g;
import X.InterfaceC772540UCb;
import Y.AComparatorS69S0000000_16;
import Y.AObjectS287S0100000_17;
import Y.AObjectS288S0100000_18;
import android.view.KeyEvent;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.als.LogicComponent;
import com.bytedance.creationkit.domainservice.model.Asset;
import com.bytedance.creationkit.domainservice.model.MaterialFeatureBean;
import com.bytedance.creationkit.jni.NPApplyTarget;
import com.bytedance.creationkit.jni.NPDynamicSlotInfo;
import com.bytedance.creationkit.jni.NPGenericClearType;
import com.bytedance.ies.ckresource_combined_impl.gson.GsonUtils;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateIdRequest;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateList;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateModel;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.ies.nle.editor_jni.INLEListenerCommon;
import com.bytedance.ies.nle.editor_jni.NLETemplateJNI;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.pixelplastic.aigc.AigcTemplateCacheManager;
import com.ss.android.ugc.aweme.property.ClearTemplateMemoryCacheOnDestroy;
import com.ss.android.ugc.aweme.property.EnableOneClickFilmPanelApplyMemoryMonitor;
import com.ss.android.ugc.aweme.property.QuickSwitchEditMultiMaterial;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.editmodel.GenericTemplateScene;
import com.ss.android.ugc.aweme.shortvideo.editmodel.MvMobModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.SlideGenericTemplateModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.DynamicTemplateInfo;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniAlbumAutoFilmData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniClipOriginalData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniEditEffectData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.infini.music.InfiniAudioModel;
import com.ss.android.ugc.aweme.shortvideo.performance.mgr.AVPerformanceMonitor;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.sticker.slideslip.refactor.SlideDataProcessSession;
import com.ss.android.ugc.aweme.sticker.slideslip.rv.SlipBottomStatus;
import com.ss.android.ugc.aweme.sticker.slideslip.rv.SlipEffect;
import com.ss.android.ugc.aweme.sticker.template.GenericTemplate;
import com.ss.android.ugc.aweme.sticker.util.GenericTemplateExtKt;
import com.ss.android.ugc.aweme.template.EnablePreprocessGenericTemplateEdit;
import com.ss.android.ugc.aweme.template.ExtensionKt;
import com.ss.android.ugc.aweme.template.MultiMaterialMusicBeatTemplateOptiLoading;
import com.ss.android.ugc.aweme.tools.infini.core.container.AreaPriority;
import com.ss.android.ugc.aweme.tools.infini.core.container.AreaType;
import com.ss.android.ugc.aweme.tools.infini.core.container.PermanentType;
import com.ss.android.ugc.aweme.tools.infini.core.container.UIAreaManagerReason;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.aweme.tools.infini.debugtool.InfiniSaveDraftApi;
import com.ss.android.ugc.aweme.tools.infini.effect.panel.mob.GenericEffectPanelMob;
import com.ss.android.ugc.aweme.tools.infini.generictemplate.config.EditOneClickFilmSupportFollowTemplate;
import com.ss.android.ugc.aweme.tools.infini.generictemplate.config.EditOneClickInsertTemplate;
import com.ss.android.ugc.aweme.tools.infini.generictemplate.panel.HideMusicBeatFrom;
import com.ss.android.ugc.aweme.tools.infini.generictemplate.slide.OneClickFilmSlideComponent;
import com.ss.android.ugc.aweme.tools.infini.generictemplate.slide.processor.TemplateRecommendListProcessor;
import com.ss.android.ugc.aweme.tools.infini.music.InfiniMusicPreloadApi;
import com.ss.android.ugc.aweme.tools.infini.music.edit.panel.InfiniMusicPanelComponentApi;
import com.ss.android.ugc.aweme.tools.infini.next.InfiniNextApi;
import com.ss.android.ugc.aweme.tools.infini.progressbar.InfiniProgressBarApi;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import com.ss.android.ugc.aweme.xray.feature.CreativeNPInjectParams;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.gamora.editor.effectsticker.EditSlideSlipBottomStickerApi;
import com.ss.android.ugc.gamora.editor.effectsticker.mob.EditEffectPanelPerfMonitor;
import com.ss.android.ugc.gamora.editor.effectsticker.mob.EditSlideGenericPerfMonitor;
import com.ss.android.ugc.gamora.editor.effectsticker.utils.AppGenericTemplateService;
import com.ss.android.ugc.gamora.editor.toolbar.optimize.OptimizeEditToolbarLocalPosition;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import com.ss.android.ugc.tools.view.widget.state.CommonUiState;
import com.ss.ugc.aweme.creation.BizData;
import com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener;
import com.ss.ugc.effectplatform.model.ExceptionResult;
import io.reactivex.disposables.CompositeDisposable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AFLambdaS316S0000000_18;
import kotlin.jvm.internal.AFLambdaS375S0000000_18;
import kotlin.jvm.internal.ALambdaS374S0000000_18;
import kotlin.jvm.internal.ALambdaS543S0200000_18;
import kotlin.jvm.internal.ALambdaS849S0100000_18;
import kotlin.jvm.internal.ALambdaS868S0100000_37;
import kotlin.jvm.internal.ALambdaS881S0100000_50;
import kotlin.jvm.internal.ALambdaS88S0110000_18;
import kotlin.jvm.internal.ALambdaS902S0100000_18;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes11.dex */
public final class OneClickFilmSlideComponent extends LogicComponent<C0UD0> implements C0UD0, InterfaceC680210QfQ, InterfaceC762870TpS, InterfaceC1882870yzK {
    public static final /* synthetic */ KProperty<Object>[] x2;
    public final C680160QfL A;
    public final C680160QfL B;
    public AVMusic C;
    public final Lazy C1;
    public final CompositeDisposable D;
    public boolean E;
    public final C694510R5y<Boolean> F;
    public final C772610UCi G;
    public final Lazy H;
    public boolean H0;
    public final boolean H1;
    public final Lazy I;

    /* renamed from: J, reason: collision with root package name */
    public final Lazy f13366J;
    public final Map<String, Boolean> K;
    public final Lazy L;
    public boolean L0;
    public final Lazy L1;
    public final Lazy M;
    public final Lazy N;

    /* renamed from: O, reason: collision with root package name */
    public final C694510R5y<InterfaceC1373650lk0> f13367O;
    public final MutableLiveData<InterfaceC1373650lk0> P;
    public C772590UCg P0;
    public final Lazy P1;
    public InterfaceC1373650lk0 Q;
    public final MutableLiveData<Boolean> R;
    public final C694510R5y<C772090UAi> S;
    public final C694510R5y<C707180Rhp> T;
    public final Lazy T1;
    public Boolean U;
    public List<? extends Asset> V;
    public final List<InterfaceC707270Rhy<SlipEffect>> V0;
    public final Lazy V1;
    public C725690SRw W;

    /* renamed from: X, reason: collision with root package name */
    public boolean f13368X;

    /* renamed from: Y, reason: collision with root package name */
    public boolean f13369Y;
    public boolean Z;
    public final AbstractC2274651Dts a;
    public final ObjectContainer b;
    public SlipEffect b1;
    public boolean b2;
    public final int c;
    public final C680150QfK d;
    public final C680160QfL e;
    public final C680150QfK f;
    public final C680150QfK g;
    public C700680RTr g1;
    public boolean g2;
    public final C680160QfL h;
    public final C680160QfL i;
    public final C680160QfL j;
    public final C680160QfL k;
    public final C680160QfL l;

    /* renamed from: m, reason: collision with root package name */
    public final C680150QfK f13370m;
    public final C680160QfL n;
    public final C680160QfL o;
    public final C680160QfL p;
    public boolean p1;
    public boolean p2;
    public final C680160QfL q;
    public final C680160QfL r;
    public final C680160QfL s;

    /* renamed from: t, reason: collision with root package name */
    public final C680160QfL f13371t;
    public final C680160QfL u;
    public boolean u1;
    public boolean u2;
    public final C680160QfL v;
    public final Lazy v1;
    public final C679470QeE v2;
    public final C680160QfL w;
    public final C680150QfK x;
    public final C1875650yng x1;
    public final C680150QfK y;
    public ArrayList<Asset> y1;
    public final C680150QfK z;

    @Override // X.C0UC9
    public final void LJIILL() {
    }

    @Override // X.C0UC9
    public final void LJJIFFI() {
    }

    @Override // X.InterfaceC762870TpS
    public final boolean LLLLIILLL(AbstractC1373430lje action, UIAreaManagerReason reason) {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(reason, "reason");
        return false;
    }

    @Override // X.InterfaceC762870TpS
    public final boolean LLLLLZIL(AbstractC1373430lje action, UIAreaManagerReason reason) {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(reason, "reason");
        return false;
    }

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this;
    }

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return "OneClickFilmSlideComponent";
    }

    @Override // X.C0UD0
    public final C694510R5y K20() {
        return this.F;
    }

    @Override // X.InterfaceC762870TpS
    public final C679470QeE LLIFFJFJJ() {
        return this.v2;
    }

    @Override // X.C0UD0
    public final MutableLiveData LLLIL() {
        return this.R;
    }

    @Override // X.C0UC9
    public final ArrayList<Asset> M01() {
        return this.y1;
    }

    @Override // X.C0UC9
    public final C694510R5y Sz0() {
        return this.f13367O;
    }

    @Override // X.C0UC9
    public final MutableLiveData Zm() {
        return this.P;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.b;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.EDIT_PAGE;
    }

    @Override // X.C0UC9
    public final boolean U() {
        return LJJII();
    }

    public final C0SH7 B0() {
        return (C0SH7) this.v.getValue(this, x2[18]);
    }

    public final InterfaceC771270U7e E0() {
        return (InterfaceC771270U7e) this.g.getValue(this, x2[3]);
    }

    public final C0UCZ F0() {
        return (C0UCZ) this.v1.getValue();
    }

    public final boolean I0() {
        return ((Boolean) this.C1.getValue()).booleanValue();
    }

    @Override // X.C0UD0
    public final void LJJ() {
        ((C0UCO) this.T1.getValue()).LJJ();
    }

    @Override // X.C0UC9
    public final boolean LJJII() {
        if (U0().f12821t == SlipBottomStatus.HORIZONTAL) {
            return true;
        }
        return false;
    }

    public final C0SM6 N0() {
        return (C0SM6) this.y.getValue(this, x2[22]);
    }

    public final InfiniMusicPanelComponentApi O0() {
        return (InfiniMusicPanelComponentApi) this.u.getValue(this, x2[17]);
    }

    public final C0U7K P0() {
        return (C0U7K) this.k.getValue(this, x2[7]);
    }

    public final InfiniProgressBarApi Q0() {
        return (InfiniProgressBarApi) this.s.getValue(this, x2[15]);
    }

    public final InfiniSaveDraftApi T0() {
        return (InfiniSaveDraftApi) this.p.getValue(this, x2[12]);
    }

    public final C2306301F9d U0() {
        return (C2306301F9d) this.V1.getValue();
    }

    public final C0UCH W0() {
        return (C0UCH) this.l.getValue(this, x2[8]);
    }

    @Override // X.C0UC9
    public final EditEffectPanelPerfMonitor Wd1() {
        return (EditEffectPanelPerfMonitor) this.N.getValue();
    }

    public final C0UCM X0() {
        return (C0UCM) this.f13370m.getValue(this, x2[9]);
    }

    public final InterfaceC767530Twy Z0() {
        return (InterfaceC767530Twy) this.i.getValue(this, x2[5]);
    }

    public final CreationData getCreationData() {
        return (CreationData) this.d.getValue(this, x2[0]);
    }

    @Override // X.C0UC9
    public final C0UCX hZ0() {
        return (C0UCX) this.M.getValue();
    }

    public final InfiniWindowsPreviewApi ik() {
        return (InfiniWindowsPreviewApi) this.f.getValue(this, x2[2]);
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onStop() {
        super.onStop();
        Tm(HideMusicBeatFrom.Cancel);
    }

    public final SlideGenericTemplateModel V0() {
        InfiniEditEffectData editPageEffectData = ik().r5().getData().getEditPageEffectData();
        if (editPageEffectData != null) {
            return editPageEffectData.getSlideGenericTemplateModel();
        }
        return null;
    }

    public final void t0() {
        if (this.E) {
            this.E = false;
            return;
        }
        AVMusic aVMusic = this.C;
        if (aVMusic != null) {
            InfiniMusicPanelComponentApi infiniMusicPanelComponentApiO0 = O0();
            if (infiniMusicPanelComponentApiO0 != null) {
                infiniMusicPanelComponentApiO0.xV(aVMusic, C722780SGr.LIZ, null);
            }
            if (!N0().Th()) {
                N0().zg("music_auto_film_click", null);
            }
        }
    }

    @Override // X.C0UC9
    public final void BR() {
        InfiniEditEffectData editPageEffectData;
        DynamicTemplateInfo dynamicTemplateInfo;
        if (!CreationReviewerExtKt.w0(getCreationData())) {
            return;
        }
        ThreadExtensionKt.LIZLLL(0L, new ALambdaS849S0100000_18(this, 693));
        InfiniPackData infiniPackData = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) getCreationData().getEditorData().getPackData());
        if (infiniPackData != null && (editPageEffectData = infiniPackData.getEditPageEffectData()) != null && (dynamicTemplateInfo = editPageEffectData.getDynamicTemplateInfo()) != null) {
            dynamicTemplateInfo.setUsingDynamicTemplate(true);
        }
        ThreadExtensionKt.LIZLLL(ImSdkSlowDbOpCostLimitSettings.DEFAULT, new ALambdaS849S0100000_18(this, 694));
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onDestroy() {
        super.onDestroy();
        Tm(HideMusicBeatFrom.DestroyPage);
        C2268221DjV.LIZ().LJJJLZIJ();
        AppGenericTemplateService appGenericTemplateService = AppGenericTemplateService.LIZ;
        appGenericTemplateService.LJJIL();
        if (ClearTemplateMemoryCacheOnDestroy.LIZ()) {
            C2268221DjV.LIZ().LJJJLZIJ();
            appGenericTemplateService.LJIJI(NPGenericClearType.Memory);
        }
        AigcTemplateCacheManager.LIZ().clear();
        if (ExtensionKt.LJIIJ()) {
            ik().r5().getEditor().LJIJJ.invoke().LJIIJ().L0((INLEListenerCommon) this.I.getValue());
        }
        ((InterfaceC429780GmT) this.z.getValue(this, x2[23])).zo0().LIZJ(this.G);
    }

    public final void d1() {
        MvMobModel mvMobModel;
        SlideGenericTemplateModel slideGenericTemplateModelV0;
        String str;
        List<String> list;
        BizData bizData;
        Map<String, String> coreTrackParams;
        SlideGenericTemplateModel slideGenericTemplateModelV02 = V0();
        if (slideGenericTemplateModelV02 != null && (mvMobModel = slideGenericTemplateModelV02.getMvMobModel()) != null) {
            if (((Boolean) EditOneClickInsertTemplate.LIZ.getValue()).booleanValue() && (list = (List) this.L.getValue()) != null) {
                String str2 = null;
                if (!list.isEmpty()) {
                    mvMobModel.setFromSoftMvIds(list);
                    Creation creation = getCreationData().getCreation();
                    if (creation != null && (bizData = creation.getBizData()) != null && (coreTrackParams = bizData.getCoreTrackParams()) != null) {
                        str2 = coreTrackParams.get("from_soft_mv_source");
                    }
                    mvMobModel.setFromSoftMvSource(str2);
                    return;
                }
            }
            mvMobModel.setPortrait(this.U);
            mvMobModel.setMultiWithVideoFilming(I0());
            mvMobModel.setMvScene(C0UCW.LIZ(getCreationData()));
            SlideGenericTemplateModel slideGenericTemplateModelV03 = V0();
            if ((slideGenericTemplateModelV03 != null && slideGenericTemplateModelV03.isInsertMV()) || (slideGenericTemplateModelV0 = V0()) == null || !slideGenericTemplateModelV0.getUseGenericTemplate()) {
                return;
            }
            CreationData creationData = getCreationData();
            C700680RTr c700680RTr = this.g1;
            if (c700680RTr == null || (str = c700680RTr.LJIIIIZZ) == null) {
                str = "";
            }
            String strLIZIZ = C0UCW.LIZIZ(creationData, str);
            SlideGenericTemplateModel slideGenericTemplateModelV04 = V0();
            if (slideGenericTemplateModelV04 != null) {
                slideGenericTemplateModelV04.setMvSource(strLIZIZ);
            }
            mvMobModel.setMvSource(strLIZIZ);
        }
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(OneClickFilmSlideComponent.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(OneClickFilmSlideComponent.class, "recommendFrameApi", "getRecommendFrameApi()Lcom/ss/android/ugc/aweme/tools/infini/recommend/InfiniRecommendFrameApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(OneClickFilmSlideComponent.class, "windowsPreviewApi", "getWindowsPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(OneClickFilmSlideComponent.class, "genericTemplateCoreApi", "getGenericTemplateCoreApi()Lcom/ss/android/ugc/aweme/tools/infini/generictemplate/logic/GenericTemplateCoreApi;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(OneClickFilmSlideComponent.class, "genericTemplateMusicApi", "getGenericTemplateMusicApi()Lcom/ss/android/ugc/aweme/tools/infini/music/IGenericTemplateMusicApi;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(OneClickFilmSlideComponent.class, "uiAreaManager", "getUiAreaManager()Lcom/ss/android/ugc/aweme/tools/infini/core/container/UIAreaManagerApi;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(OneClickFilmSlideComponent.class, "oneClickFilmPanelApi", "getOneClickFilmPanelApi()Lcom/ss/android/ugc/aweme/tools/infini/generictemplate/bigpanel/oneclickfilm/OneClickFilmPanelApi;", 0);
        Reflection.property1(propertyReference1Impl7);
        PropertyReference1Impl propertyReference1Impl8 = new PropertyReference1Impl(OneClickFilmSlideComponent.class, "packsClipsChangeApi", "getPacksClipsChangeApi()Lcom/ss/android/ugc/aweme/tools/infini/generictemplate/packsclipschange/PacksClipsChangeApi;", 0);
        Reflection.property1(propertyReference1Impl8);
        PropertyReference1Impl propertyReference1Impl9 = new PropertyReference1Impl(OneClickFilmSlideComponent.class, "thumbsApi", "getThumbsApi()Lcom/ss/android/ugc/aweme/tools/infini/thumb/InfiniThumbsApi;", 0);
        Reflection.property1(propertyReference1Impl9);
        PropertyReference1Impl propertyReference1Impl10 = new PropertyReference1Impl(OneClickFilmSlideComponent.class, "toolbarApi", "getToolbarApi()Lcom/ss/android/ugc/aweme/toolbar/ToolbarApi;", 0);
        Reflection.property1(propertyReference1Impl10);
        PropertyReference1Impl propertyReference1Impl11 = new PropertyReference1Impl(OneClickFilmSlideComponent.class, "slotEditApi", "getSlotEditApi()Lcom/ss/android/ugc/aweme/tools/infini/slotedit/SlotEditApi;", 0);
        Reflection.property1(propertyReference1Impl11);
        PropertyReference1Impl propertyReference1Impl12 = new PropertyReference1Impl(OneClickFilmSlideComponent.class, "effectApplyFeatureAdaptApi", "getEffectApplyFeatureAdaptApi()Lcom/ss/android/ugc/aweme/tools/infini/effect/adapt/EffectApplyFeatureAdaptApi;", 0);
        Reflection.property1(propertyReference1Impl12);
        PropertyReference1Impl propertyReference1Impl13 = new PropertyReference1Impl(OneClickFilmSlideComponent.class, "saveDraftApi", "getSaveDraftApi()Lcom/ss/android/ugc/aweme/tools/infini/debugtool/InfiniSaveDraftApi;", 0);
        Reflection.property1(propertyReference1Impl13);
        PropertyReference1Impl propertyReference1Impl14 = new PropertyReference1Impl(OneClickFilmSlideComponent.class, "conflictApi", "getConflictApi()Lcom/ss/android/ugc/aweme/tools/infini/aiediting/InfiniAIEditConflictApi;", 0);
        Reflection.property1(propertyReference1Impl14);
        PropertyReference1Impl propertyReference1Impl15 = new PropertyReference1Impl(OneClickFilmSlideComponent.class, "templateLoadingApi", "getTemplateLoadingApi()Lcom/ss/android/ugc/aweme/tools/infini/imagetemplate/ui/TemplateLoadingApi;", 0);
        Reflection.property1(propertyReference1Impl15);
        PropertyReference1Impl propertyReference1Impl16 = new PropertyReference1Impl(OneClickFilmSlideComponent.class, "progressBarApi", "getProgressBarApi()Lcom/ss/android/ugc/aweme/tools/infini/progressbar/InfiniProgressBarApi;", 0);
        Reflection.property1(propertyReference1Impl16);
        PropertyReference1Impl propertyReference1Impl17 = new PropertyReference1Impl(OneClickFilmSlideComponent.class, "effectMusicConsumeApi", "getEffectMusicConsumeApi()Lcom/ss/android/ugc/aweme/tools/infini/effect/music/EffectMusicConsumeApi;", 0);
        Reflection.property1(propertyReference1Impl17);
        PropertyReference1Impl propertyReference1Impl18 = new PropertyReference1Impl(OneClickFilmSlideComponent.class, "musicPanelApi", "getMusicPanelApi()Lcom/ss/android/ugc/aweme/tools/infini/music/edit/panel/InfiniMusicPanelComponentApi;", 0);
        Reflection.property1(propertyReference1Impl18);
        PropertyReference1Impl propertyReference1Impl19 = new PropertyReference1Impl(OneClickFilmSlideComponent.class, "audioPlayApi", "getAudioPlayApi()Lcom/ss/android/ugc/aweme/tools/infini/music/InfiniAudioPlayApi;", 0);
        Reflection.property1(propertyReference1Impl19);
        PropertyReference1Impl propertyReference1Impl20 = new PropertyReference1Impl(OneClickFilmSlideComponent.class, "musicPreloadApi", "getMusicPreloadApi()Lcom/ss/android/ugc/aweme/tools/infini/music/InfiniMusicPreloadApi;", 0);
        Reflection.property1(propertyReference1Impl20);
        PropertyReference1Impl propertyReference1Impl21 = new PropertyReference1Impl(OneClickFilmSlideComponent.class, "infiniNextApi", "getInfiniNextApi()Lcom/ss/android/ugc/aweme/tools/infini/next/InfiniNextApi;", 0);
        Reflection.property1(propertyReference1Impl21);
        PropertyReference1Impl propertyReference1Impl22 = new PropertyReference1Impl(OneClickFilmSlideComponent.class, "infiniExitStateDialogApi", "getInfiniExitStateDialogApi()Lcom/ss/android/ugc/aweme/tools/infini/exit/v2/InfiniExitStateDialogApi;", 0);
        Reflection.property1(propertyReference1Impl22);
        PropertyReference1Impl propertyReference1Impl23 = new PropertyReference1Impl(OneClickFilmSlideComponent.class, "musicBeatLogicApi", "getMusicBeatLogicApi()Lcom/ss/android/ugc/aweme/tools/infini/music/beat/InfiniMusicBeatLogicApi;", 0);
        Reflection.property1(propertyReference1Impl23);
        PropertyReference1Impl propertyReference1Impl24 = new PropertyReference1Impl(OneClickFilmSlideComponent.class, "activityEventApi", "getActivityEventApi()Lcom/ss/android/ugc/aweme/tools/infini/core/eventdispatch/ActivityEventApi;", 0);
        Reflection.property1(propertyReference1Impl24);
        PropertyReference1Impl propertyReference1Impl25 = new PropertyReference1Impl(OneClickFilmSlideComponent.class, "infiniSmartBeautyApi", "getInfiniSmartBeautyApi()Lcom/ss/android/ugc/aweme/tools/infini/smartbeauty/InfiniSmartBeautyApi;", 0);
        Reflection.property1(propertyReference1Impl25);
        PropertyReference1Impl propertyReference1Impl26 = new PropertyReference1Impl(OneClickFilmSlideComponent.class, "genericTemplateEditApi", "getGenericTemplateEditApi()Lcom/ss/android/ugc/aweme/tools/infini/generictemplate/edit/GenericTemplateEditApi;", 0);
        Reflection.property1(propertyReference1Impl26);
        PropertyReference1Impl propertyReference1Impl27 = new PropertyReference1Impl(OneClickFilmSlideComponent.class, "infiniThumbsApi", "getInfiniThumbsApi()Lcom/ss/android/ugc/aweme/tools/infini/thumb/InfiniThumbsApi;", 0);
        Reflection.property1(propertyReference1Impl27);
        x2 = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7, propertyReference1Impl8, propertyReference1Impl9, propertyReference1Impl10, propertyReference1Impl11, propertyReference1Impl12, propertyReference1Impl13, propertyReference1Impl14, propertyReference1Impl15, propertyReference1Impl16, propertyReference1Impl17, propertyReference1Impl18, propertyReference1Impl19, propertyReference1Impl20, propertyReference1Impl21, propertyReference1Impl22, propertyReference1Impl23, propertyReference1Impl24, propertyReference1Impl25, propertyReference1Impl26, propertyReference1Impl27};
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x001d  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0116 A[Catch: Exception -> 0x017e, TryCatch #0 {Exception -> 0x017e, blocks: (B:3:0x0005, B:5:0x000f, B:7:0x0015, B:12:0x0020, B:13:0x0034, B:15:0x003a, B:16:0x005f, B:18:0x0065, B:19:0x0078, B:21:0x007e, B:23:0x008a, B:25:0x0090, B:27:0x0096, B:28:0x009a, B:30:0x00a4, B:32:0x00ae, B:34:0x00ca, B:37:0x00d6, B:36:0x00d0, B:39:0x0116, B:40:0x0126, B:42:0x012c, B:44:0x0138, B:46:0x0144, B:48:0x0150, B:49:0x0157, B:50:0x015f, B:52:0x0165, B:54:0x0177), top: B:58:0x0005 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.ArrayList<com.bytedance.creationkit.domainservice.model.Asset> A0() {
        /*
            Method dump skipped, instructions count: 420
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.generictemplate.slide.OneClickFilmSlideComponent.A0():java.util.ArrayList");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r14v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r14v2, types: [java.util.ArrayList] */
    @Override // X.C0UD0
    public final void TY() {
        ?? EmptyList;
        List<InterfaceC1373650lk0> list;
        List<InterfaceC1373650lk0> list2;
        Effect effectPH;
        GenericTemplate genericTemplate;
        CKGenericTemplateModel genericTemplateModel;
        InterfaceC740850Sv2 interfaceC740850Sv2 = (InterfaceC740850Sv2) findReadyComponent(this, InterfaceC740850Sv2.class);
        if (interfaceC740850Sv2 != null && (effectPH = interfaceC740850Sv2.PH()) != null && (genericTemplate = GenericTemplateExtKt.toGenericTemplate(effectPH)) != null && (genericTemplateModel = genericTemplate.getGenericTemplateModel()) != null) {
            C0UCT c0uct = new C0UCT(genericTemplateModel);
            F0().LJI(c0uct);
            C0SGT c0sgt = (C0SGT) this.h.getValue(this, x2[4]);
            if (c0sgt != null) {
                c0sgt.ZH(c0uct.LIZ);
            }
        }
        C2301191Eva c2301191Eva = (C2301191Eva) this.L1.getValue();
        C772670UCo c772670UCo = (C772670UCo) F0().getDataSource().getValue();
        if (c772670UCo != null && (list2 = c772670UCo.LIZ) != null) {
            EmptyList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                EmptyList.add(C0UCR.LIZIZ((InterfaceC1373650lk0) it.next(), "one_click_film"));
            }
        } else {
            EmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        SlideDataProcessSession slideDataProcessSession = new SlideDataProcessSession(c2301191Eva, "", false, true, null, EmptyList, null, null, null, 8148);
        ArrayList arrayList = (ArrayList) this.V0;
        arrayList.add(new TemplateRecommendListProcessor());
        final C694510R5y<C772090UAi> c694510R5y = this.S;
        arrayList.add(new InterfaceC707270Rhy<SlipEffect>(c694510R5y) { // from class: X.0UAh
            public final C694510R5y<C772090UAi> LIZ;
            public boolean LIZIZ;

            @Override // X.InterfaceC707270Rhy
            public final int getPriority() {
                return C707490RiK.LIZ();
            }

            {
                Intrinsics.checkNotNullParameter(c694510R5y, "oneClickFilmPanelRecommendEvent");
                this.LIZ = c694510R5y;
                this.LIZIZ = true;
            }

            /* JADX WARN: Removed duplicated region for block: B:19:0x0061  */
            /* JADX WARN: Removed duplicated region for block: B:33:0x0097  */
            /* JADX WARN: Removed duplicated region for block: B:55:0x010f  */
            @Override // X.InterfaceC707270Rhy
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final X.C707430RiE LIZ(com.ss.android.ugc.aweme.sticker.slideslip.refactor.SlideDataProcessSession r9, X.C707230Rhu r10) {
                /*
                    Method dump skipped, instructions count: 318
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C772080UAh.LIZ(com.ss.android.ugc.aweme.sticker.slideslip.refactor.SlideDataProcessSession, X.0Rhu):X.0RiE");
            }
        });
        Integer numValueOf = null;
        final boolean zLLLLLLJ = CreationReviewerExtKt.LLLLLLJ(getCreationData(), null);
        final String strLJJLIIIJL = CreationReviewerExtKt.LJJLIIIJL(getCreationData(), ik().r5().getData());
        if (strLJJLIIIJL == null) {
            strLJJLIIIJL = "";
        }
        arrayList.add(new InterfaceC707270Rhy<SlipEffect>(zLLLLLLJ, strLJJLIIIJL) { // from class: X.0UAj
            public final boolean LIZ;
            public final String LIZIZ;

            @Override // X.InterfaceC707270Rhy
            public final int getPriority() {
                return C707490RiK.LIZ();
            }

            {
                Intrinsics.checkNotNullParameter(strLJJLIIIJL, "musicId");
                this.LIZ = zLLLLLLJ;
                this.LIZIZ = strLJJLIIIJL;
            }

            @Override // X.InterfaceC707270Rhy
            public final C707430RiE LIZ(SlideDataProcessSession session, C707230Rhu chain) {
                Intrinsics.checkNotNullParameter(session, "session");
                Intrinsics.checkNotNullParameter(chain, "chain");
                if (this.LIZ) {
                    boolean zContains = session.LJII.contains(C0UAZ.LIZ);
                    session.LJII.add(zContains ? 1 : 0, new C772600UCh(this.LIZIZ, C772110UAk.LIZ()));
                }
                return new C707430RiE(session.LJII, null);
            }
        });
        C707430RiE c707430RiELIZ = new C707230Rhu(CollectionsKt___CollectionsKt.sortedWith(this.V0, new AComparatorS69S0000000_16(25)), 0).LIZ(slideDataProcessSession);
        this.T.LJI(new C707180Rhp(c707430RiELIZ, "", false, false, false, false, 108));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("refreshSlideData:");
        C772670UCo c772670UCo2 = (C772670UCo) F0().getDataSource().getValue();
        if (c772670UCo2 != null && (list = c772670UCo2.LIZ) != null) {
            numValueOf = Integer.valueOf(list.size());
        }
        sb.append(numValueOf);
        sb.append(", showList:");
        sb.append(c707430RiELIZ.LIZ.size());
        StringBuilderCache.release(sb);
    }

    public final void x0() {
        Boolean boolValueOf;
        String localId;
        ToolsLogUtil.i(C1098190eZi.LIZIZ, "GenericTemplateRepo bindMaterialId in OneClickFilmSlideComponent");
        int i = 0;
        for (Object obj : ik().r5().getEditor().LJIIJ().LLJ()) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            InterfaceC732090Sgu interfaceC732090Sgu = (InterfaceC732090Sgu) obj;
            InfiniClipOriginalData infiniClipOriginalData = (InfiniClipOriginalData) CollectionsKt___CollectionsKt.getOrNull(ik().r5().getData().getOriginDataList(), i);
            C1098190eZi c1098190eZi = C1098190eZi.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("OneClickFilmSlideComponent GenericTemplateRepo ");
            sb.append(interfaceC732090Sgu.LJJIJIIJI());
            sb.append(" bindMaterialId[");
            sb.append(i);
            sb.append("] isLive:");
            String originResourcePath = null;
            if (infiniClipOriginalData != null) {
                boolValueOf = Boolean.valueOf(infiniClipOriginalData.getLivePhoto());
            } else {
                boolValueOf = null;
            }
            sb.append(C759160TjT.LIZLLL(boolValueOf));
            sb.append(' ');
            if (infiniClipOriginalData != null) {
                originResourcePath = infiniClipOriginalData.getOriginResourcePath();
            }
            sb.append(originResourcePath);
            ToolsLogUtil.i(c1098190eZi, StringBuilderCache.release(sb));
            String first = interfaceC732090Sgu.getResourceInfo().getFirst();
            C2268221DjV.LIZ().LJJJLZIJ();
            AppGenericTemplateService appGenericTemplateService = AppGenericTemplateService.LIZ;
            if (!StringsKt__StringsJVMKt.startsWith(first, CreativeNPInjectParams.LJIIIZ, true)) {
                CreationData creationData = getCreationData();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("OneClickFilmSlideComponent");
                sb2.append("_bindRecommendMaterialsId");
                Asset assetLIZ = C761040TmV.LIZ(creationData, infiniClipOriginalData, StringBuilderCache.release(sb2));
                if (assetLIZ != null && (localId = assetLIZ.getLocalId()) != null) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("OneClickFilmSlideComponent");
                    sb3.append("_bindRecommendMaterialsId");
                    interfaceC732090Sgu.LJIJI(localId, StringBuilderCache.release(sb3));
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("OneClickFilmSlideComponent GenericTemplateRepo ");
                    sb4.append(interfaceC732090Sgu.LJJIJIIJI());
                    sb4.append(" bindMaterialId[");
                    sb4.append(i);
                    sb4.append("] = ");
                    sb4.append(localId);
                    ToolsLogUtil.i(c1098190eZi, StringBuilderCache.release(sb4));
                }
            }
            i = i2;
        }
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() {
        InfiniAlbumAutoFilmData albumAutoFilmData;
        super.onCreate();
        C2268221DjV.LIZ().LJJJLZIJ();
        AppGenericTemplateService.LIZ.LJJIJL();
        if (CreationReviewerExtKt.LLLLLLJ(getCreationData(), null)) {
            String strLJJLIIIJL = CreationReviewerExtKt.LJJLIIIJL(getCreationData(), ik().r5().getData());
            if (strLJJLIIIJL != null) {
                this.P.setValue(new C772660UCn(strLJJLIIIJL));
            }
        } else {
            SlideGenericTemplateModel slideGenericTemplateModelV0 = V0();
            if (slideGenericTemplateModelV0 != null && ((slideGenericTemplateModelV0.getUseGenericTemplate() && slideGenericTemplateModelV0.getScene() == GenericTemplateScene.MultiToOne.getIndex()) || ((CreationReviewerExtKt.LLII(getCreationData()) && EditOneClickFilmSupportFollowTemplate.LIZ() && I0()) || CreationReviewerExtKt.Q(getCreationData()) || ((albumAutoFilmData = getCreationData().getAlbumAutoFilmData()) != null && albumAutoFilmData.isFromMemorise())))) {
                CKGenericTemplateModel cKGenericTemplateModel = (CKGenericTemplateModel) GsonUtil.fromJson(slideGenericTemplateModelV0.getGenericTemplateStr(), CKGenericTemplateModel.class);
                if (cKGenericTemplateModel != null) {
                    a1(false);
                    if (!slideGenericTemplateModelV0.isApplied()) {
                        this.H0 = true;
                    }
                    C0UCT c0uct = new C0UCT(cKGenericTemplateModel);
                    F0().LJI(c0uct);
                    C0SGT c0sgt = (C0SGT) this.h.getValue(this, x2[4]);
                    if (c0sgt != null) {
                        c0sgt.ZH(c0uct.LIZ);
                    }
                    E0().Jc0(cKGenericTemplateModel);
                    this.Q = this.P.getValue();
                    this.P.setValue(new C0UCT(cKGenericTemplateModel));
                } else {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("WTF OneClickFilmSlideApi shouldRecoverTemplate currentTemplate is null ");
                    sb.append(slideGenericTemplateModelV0.getGenericTemplateStr());
                    C545170LJo.LIZ(StringBuilderCache.release(sb));
                }
            }
        }
        ik().Yh().observe(this, new C03MB(new ALambdaS902S0100000_18(this, 665)));
        F0().LIZLLL().observe(this, new C03MB(new ALambdaS902S0100000_18(this, 666)));
        ik().Ec().observe(this, new C03MB(AFLambdaS375S0000000_18.get$arr$(250)));
        ik().L40().observe(this, new C03MB(new ALambdaS902S0100000_18(this, 667)));
        ik().R9().observe(this, new C03MB(AFLambdaS375S0000000_18.get$arr$(251)));
        ik().Ph().observe(this, new AObjectS288S0100000_18(this, 107));
        if (this.b.LIZLLL(EditSlideSlipBottomStickerApi.class)) {
            whenReadyOrThrowInternal(this.b, EditSlideSlipBottomStickerApi.class, new ALambdaS374S0000000_18(9));
        }
        if (this.b.LIZLLL(C0U8H.class)) {
            whenReadyOrThrowInternal(this.b, C0U8H.class, new ALambdaS374S0000000_18(10));
        }
        if (this.b.LIZLLL(InterfaceC772540UCb.class)) {
            whenReadyOrThrowInternal(this.b, InterfaceC772540UCb.class, new ALambdaS902S0100000_18(this, 662));
        }
        C680150QfK c680150QfK = this.x;
        KProperty<?>[] kPropertyArr = x2;
        ((InfiniNextApi) c680150QfK.getValue(this, kPropertyArr[20])).e5().observe(this, new AObjectS288S0100000_18(this, 104));
        if (this.b.LIZLLL(C0GOD.class)) {
            whenReadyOrThrowInternal(this.b, C0GOD.class, new ALambdaS902S0100000_18(this, 663));
        }
        this.T.observe(this, new AObjectS288S0100000_18(this, 106));
        this.S.observe(this, new AObjectS287S0100000_17(this, 97));
        if (I0()) {
            this.P.observe(this, new C03MB(new ALambdaS902S0100000_18(this, 664)));
        }
        if (ExtensionKt.LJIIJ()) {
            ik().r5().getEditor().LJIJJ.invoke().LJIIJ().P0((INLEListenerCommon) this.I.getValue());
        }
        ((InterfaceC429780GmT) this.z.getValue(this, kPropertyArr[23])).zo0().LIZIZ(this.G);
        d1();
        E0().Vh1(new InterfaceC771100U6n() { // from class: X.0UCd
            @Override // X.InterfaceC771100U6n
            public final void onRemove() {
                if (!this.LIZ.getCreationData().fromDraft()) {
                    OneClickFilmSlideComponent oneClickFilmSlideComponent = this.LIZ;
                    if (!CreationReviewerExtKt.LLII(oneClickFilmSlideComponent.getCreationData()) || !EditOneClickFilmSupportFollowTemplate.LIZ() || !oneClickFilmSlideComponent.I0()) {
                        return;
                    }
                }
                OneClickFilmSlideComponent oneClickFilmSlideComponent2 = this.LIZ;
                if (oneClickFilmSlideComponent2.L0) {
                    oneClickFilmSlideComponent2.x0();
                    this.LIZ.L0 = false;
                }
            }
        });
    }

    @Override // X.C0UD0
    public final void zQ(boolean z) {
        U0().switchSticker(z);
    }

    @Override // X.C0UC9
    public final void fU(boolean z) {
        Tm(HideMusicBeatFrom.Cancel);
        this.u2 = true;
        if (!z) {
            CreativeStyleToastFactory.LIZJ(C2274291DtI.LJ(this), C2274291DtI.LJ(this).getResources().getString(R.string.__res_0x7f115f9f));
        }
    }

    @Override // X.C0UC9
    public final void Tm(HideMusicBeatFrom from) {
        InfiniEditEffectData editPageEffectData;
        DynamicTemplateInfo dynamicTemplateInfo;
        Intrinsics.checkNotNullParameter(from, "from");
        if (!CreationReviewerExtKt.w0(getCreationData())) {
            return;
        }
        if (from != HideMusicBeatFrom.MusicLoadFailed) {
            this.F.LJI(Boolean.TRUE);
        }
        ThreadExtensionKt.LIZLLL(0L, new ALambdaS849S0100000_18(this, 687));
        InfiniPackData infiniPackData = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) getCreationData().getEditorData().getPackData());
        if (infiniPackData != null && (editPageEffectData = infiniPackData.getEditPageEffectData()) != null && (dynamicTemplateInfo = editPageEffectData.getDynamicTemplateInfo()) != null) {
            dynamicTemplateInfo.setUsingDynamicTemplate(false);
        }
    }

    public final void b1(CKGenericTemplateModel cKGenericTemplateModel) {
        String template_id;
        C1098190eZi c1098190eZi = C1098190eZi.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("prefetchMusicBeatTemplate preDownloadDynamicTemplate, template id: ");
        if (cKGenericTemplateModel != null) {
            template_id = cKGenericTemplateModel.getTemplate_id();
        } else {
            template_id = null;
        }
        sb.append(template_id);
        sb.append(" isPrefetchingDynamicTemplate:");
        sb.append(this.g2);
        sb.append(" isMusicTemplateCanceled:");
        sb.append(this.u2);
        ToolsLogUtil.d(c1098190eZi, StringBuilderCache.release(sb));
        if (!this.g2 && !this.u2 && cKGenericTemplateModel != null) {
            this.g2 = true;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("prefetchMusicBeatTemplate start fetch template detail id: ");
            sb2.append(cKGenericTemplateModel.getTemplate_id());
            sb2.append(' ');
            ToolsLogUtil.e(c1098190eZi, StringBuilderCache.release(sb2));
            E0().cR(cKGenericTemplateModel, new C0UCP(cKGenericTemplateModel, this));
            return;
        }
        Tm(HideMusicBeatFrom.ConditionFailed);
    }

    public final void c1(String str) {
        C1098190eZi c1098190eZi = C1098190eZi.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("prefetchMusicBeatTemplate [tryFetchDataForPanel] musicId:");
        sb.append(str);
        ToolsLogUtil.d(c1098190eZi, StringBuilderCache.release(sb));
        if (F0().LIZLLL().getValue() != 0 && (!QuickSwitchEditMultiMaterial.LIZ() || !this.u1)) {
            return;
        }
        TY();
        ik().r5().getEditor().LJIJJ.invoke().LJIIJ().P0((INLEListenerCommon) this.H.getValue());
        F0().LIZJ(str).observe(this, new C03MB(new ALambdaS902S0100000_18(this, 669)));
    }

    public final C0UCY s0(InterfaceC1373650lk0 interfaceC1373650lk0) {
        List list;
        boolean z;
        CKGenericTemplateModel genericTemplateModel;
        if (interfaceC1373650lk0 instanceof C0UCT) {
            C0UCT c0uct = (C0UCT) interfaceC1373650lk0;
            GenericTemplate genericTemplate = new GenericTemplate(c0uct.LIZ);
            NPApplyTarget nPApplyTarget = new NPApplyTarget(ik().r5().getEditor().LIZ.LJIIIZ());
            C2268221DjV.LIZ().LJJJLZIJ();
            boolean z2 = true;
            ArrayList<NPDynamicSlotInfo> arrayListLJJIIJZLJL = AppGenericTemplateService.LIZ.LJJIIJZLJL(nPApplyTarget, genericTemplate, true);
            if (arrayListLJJIIJZLJL != null && (list = CollectionsKt___CollectionsKt.toList(arrayListLJJIIJZLJL)) != null) {
                if ((list instanceof Collection) && list.isEmpty()) {
                    genericTemplateModel = genericTemplate.getGenericTemplateModel();
                    if (genericTemplateModel == null) {
                    }
                    z = false;
                } else {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        if (((NPDynamicSlotInfo) it.next()).getNeedPreprocess()) {
                            break;
                        }
                    }
                    genericTemplateModel = genericTemplate.getGenericTemplateModel();
                    if (genericTemplateModel == null && C0U83.LJII(genericTemplateModel)) {
                        z = true;
                        if (!EnablePreprocessGenericTemplateEdit.LIZ()) {
                            z2 = false;
                        }
                    } else {
                        z = false;
                    }
                }
                return new C0UCY(c0uct.getId(), z, z2, list);
            }
            return null;
        }
        return null;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0046  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.ss.android.ugc.aweme.sticker.slideslip.rv.SlipEffect D0(java.lang.String r5) {
        /*
            r4 = this;
            androidx.lifecycle.MutableLiveData<X.0lk0> r0 = r4.P
            java.lang.Object r1 = r0.getValue()
            X.0lk0 r1 = (X.InterfaceC1373650lk0) r1
            if (r1 == 0) goto L15
            boolean r0 = r1 instanceof X.C772700UCr
            if (r0 != 0) goto L15
            java.lang.String r0 = "one_click_film"
            com.ss.android.ugc.aweme.sticker.slideslip.rv.SlipEffect r0 = X.C0UCR.LIZIZ(r1, r0)
            return r0
        L15:
            X.0R5y<X.0Rhp> r0 = r4.T
            java.lang.Object r0 = r0.LIZLLL()
            X.0Rhp r0 = (X.C707180Rhp) r0
            r1 = 0
            if (r0 == 0) goto L3d
            X.0RiE<com.ss.android.ugc.aweme.sticker.slideslip.rv.SlipEffect> r0 = r0.LIZ
            if (r0 == 0) goto L3d
            java.util.List<T> r0 = r0.LIZ
            if (r0 == 0) goto L3d
            java.util.Iterator r3 = r0.iterator()
        L2c:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L3b
            java.lang.Object r2 = r3.next()
            boolean r0 = r2 instanceof com.ss.android.ugc.aweme.sticker.slideslip.rv.SlipEffect.SlipHotEffect
            if (r0 == 0) goto L2c
            r1 = r2
        L3b:
            com.ss.android.ugc.aweme.sticker.slideslip.rv.SlipEffect r1 = (com.ss.android.ugc.aweme.sticker.slideslip.rv.SlipEffect) r1
        L3d:
            com.ss.android.ugc.aweme.sticker.slideslip.refactor.processor.DefaultSelectType r3 = com.ss.android.ugc.aweme.sticker.slideslip.refactor.processor.DefaultSelectType.DEFAULT_SELECT_TYPE_RIGHT
            int r0 = r5.hashCode()
            switch(r0) {
                case -1387977540: goto Lae;
                case -1089741740: goto La5;
                case -584541682: goto L9a;
                case 205620271: goto L91;
                case 1089339861: goto L86;
                case 1469820813: goto L7d;
                case 1661155034: goto L74;
                default: goto L46;
            }
        L46:
            com.ss.android.ugc.aweme.sticker.slideslip.refactor.processor.DefaultSelectType r3 = com.ss.android.ugc.aweme.sticker.slideslip.refactor.processor.DefaultSelectType.DEFAULT_SELECT_TYPE_NONE
        L48:
            int[] r2 = X.C707420RiD.LIZ
            int r0 = r3.ordinal()
            r2 = r2[r0]
            r0 = 2
            if (r2 == r0) goto L71
            r2 = r1
        L54:
            boolean r0 = r2 instanceof X.C0UAZ
            if (r0 == 0) goto Lb7
            kotlin.Lazy r0 = r4.L1
            java.lang.Object r0 = r0.getValue()
            X.1Eva r0 = (X.C2301191Eva) r0
            X.1EvU r0 = r0.LIZIZ
            kotlin.jvm.functions.Function0<java.lang.Boolean> r0 = r0.LIZJ
            java.lang.Object r0 = r0.invoke()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 != 0) goto Lb7
            return r1
        L71:
            X.0UAZ r2 = X.C0UAZ.LIZ
            goto L54
        L74:
            java.lang.String r0 = "auto_open"
            boolean r0 = r5.equals(r0)
            if (r0 != 0) goto L48
            goto L46
        L7d:
            java.lang.String r0 = "click_entrance"
            boolean r0 = r5.equals(r0)
            if (r0 != 0) goto L48
            goto L46
        L86:
            java.lang.String r0 = "slide_left"
            boolean r0 = r5.equals(r0)
            if (r0 == 0) goto L46
            com.ss.android.ugc.aweme.sticker.slideslip.refactor.processor.DefaultSelectType r3 = com.ss.android.ugc.aweme.sticker.slideslip.refactor.processor.DefaultSelectType.DEFAULT_SELECT_TYPE_CANCEL
            goto L48
        L91:
            java.lang.String r0 = "btm_bar"
            boolean r0 = r5.equals(r0)
            if (r0 != 0) goto L48
            goto L46
        L9a:
            java.lang.String r0 = "slide_right"
            boolean r0 = r5.equals(r0)
            if (r0 == 0) goto L46
            com.ss.android.ugc.aweme.sticker.slideslip.refactor.processor.DefaultSelectType r3 = com.ss.android.ugc.aweme.sticker.slideslip.refactor.processor.DefaultSelectType.DEFAULT_SELECT_TYPE_CANCEL
            goto L48
        La5:
            java.lang.String r0 = "auto_open_for_album"
            boolean r0 = r5.equals(r0)
            if (r0 != 0) goto L48
            goto L46
        Lae:
            java.lang.String r0 = "right_icon"
            boolean r0 = r5.equals(r0)
            if (r0 != 0) goto L48
            goto L46
        Lb7:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.generictemplate.slide.OneClickFilmSlideComponent.D0(java.lang.String):com.ss.android.ugc.aweme.sticker.slideslip.rv.SlipEffect");
    }

    public final void a1(boolean z) {
        X0().cl(OptimizeEditToolbarLocalPosition.IMAGE_ADJUST, z);
        X0().cl(OptimizeEditToolbarLocalPosition.UNIFY_EDITOR, z);
        X0().cl(OptimizeEditToolbarLocalPosition.CUT_OPTIMIZED, z);
        X0().cl(OptimizeEditToolbarLocalPosition.TRIM, z);
        C0UCM c0ucmX0 = X0();
        OptimizeEditToolbarLocalPosition optimizeEditToolbarLocalPosition = OptimizeEditToolbarLocalPosition.TAG_STICKER;
        c0ucmX0.cl(optimizeEditToolbarLocalPosition, z);
        X0().cl(OptimizeEditToolbarLocalPosition.IMAGE_BEAT, z);
        if (this.b.LIZLLL(InterfaceC761440Tn9.class)) {
            whenReadyOrThrowInternal(this.b, InterfaceC761440Tn9.class, new ALambdaS88S0110000_18(this, z, 26));
        }
        if (I0()) {
            X0().cl(OptimizeEditToolbarLocalPosition.VOICE, z);
            InterfaceC771110U6o interfaceC771110U6o = (InterfaceC771110U6o) this.o.getValue(this, x2[11]);
            if (interfaceC771110U6o != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("OneClickFilmSlideComponent");
                sb.append(" handleToolbarFeatures");
                interfaceC771110U6o.hI(StringBuilderCache.release(sb), z);
                return;
            }
            return;
        }
        X0().jI(optimizeEditToolbarLocalPosition, !z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void u0(C772590UCg c772590UCg) {
        boolean zBooleanValue;
        C707180Rhp c707180RhpLIZLLL = this.T.LIZLLL();
        if (c707180RhpLIZLLL != null) {
            U0().scrollGeneralEntrance(c707180RhpLIZLLL.LIZ.LIZ, this.b1, null, -1, false, false, c772590UCg.LIZ, false);
        }
        hZ0().LJIIJ(Long.valueOf(System.currentTimeMillis()));
        C0UCX c0ucxHZ0 = hZ0();
        Boolean value = this.R.getValue();
        boolean z = false;
        if (value != null) {
            zBooleanValue = value.booleanValue();
        } else {
            zBooleanValue = false;
        }
        c0ucxHZ0.LJIJ(zBooleanValue);
        C0UCX c0ucxHZ02 = hZ0();
        String str = c772590UCg.LIZ;
        if (F0().LIZLLL().getValue() == CommonUiState.NONE) {
            z = true;
        }
        c0ucxHZ02.LJIIIZ(str, z);
        InterfaceC768280TyB interfaceC768280TyB = (InterfaceC768280TyB) this.A.getValue(this, x2[24]);
        if (interfaceC768280TyB != null) {
            interfaceC768280TyB.Ay();
        }
        InfiniSaveDraftApi infiniSaveDraftApiT0 = T0();
        if (infiniSaveDraftApiT0 != null) {
            infiniSaveDraftApiT0.xi0(InfiniSaveDraftApi.SaveDraftThrottleModule.GENERIC_TEMPLATE, "show_panel", new ALambdaS849S0100000_18(this, 682), null, C425660Gfp.LIZ(getCreationData()));
        }
        CommonUiState commonUiState = (CommonUiState) F0().LIZLLL().getValue();
        if (commonUiState != null && commonUiState == CommonUiState.ERROR) {
            U0().LLJJIJIIJIL(commonUiState, null);
        }
        GenericEffectPanelMob.LJIIIZ(getCreationData(), c772590UCg.LIZ, "slide_bar ", "");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v34, types: [X.0UCU] */
    @Override // X.C0UC9
    public final void dy(String str) {
        InfiniEditEffectData editPageEffectData;
        DynamicTemplateInfo dynamicTemplateInfo;
        C1098190eZi c1098190eZi = C1098190eZi.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("prefetchMusicBeatTemplate music id: ");
        sb.append(str);
        sb.append(" owner:");
        sb.append(CreationReviewerExtKt.w0(getCreationData()));
        sb.append(" template follow:");
        sb.append(CreationReviewerExtKt.v0(getCreationData()));
        sb.append(" music:");
        sb.append(CreationReviewerExtKt.u0(getCreationData()));
        ToolsLogUtil.d(c1098190eZi, StringBuilderCache.release(sb));
        if (!CreationReviewerExtKt.w0(getCreationData()) || getCreationData().fromDraft()) {
            return;
        }
        if (str != null && str.length() != 0) {
            if (!((Boolean) MultiMaterialMusicBeatTemplateOptiLoading.LIZ.getValue()).booleanValue()) {
                BR();
            }
            if (CreationReviewerExtKt.w0(getCreationData())) {
                c1(str);
            }
            GsonUtils gsonUtils = GsonUtils.LIZIZ;
            String json = GsonProtectorUtils.toJson(gsonUtils.getINSTANCE(), new String[]{str});
            String strLJIILL = C2268221DjV.LIZ().LJLJJL().LJIILL();
            String json2 = GsonProtectorUtils.toJson(gsonUtils.getINSTANCE(), NLETemplateJNI.NLETemplateModel_getSupportFeatureList());
            Intrinsics.checkNotNullExpressionValue(json2, "toJson(...)");
            AVMusic dynamicTemplateMusic = null;
            Pair pair = TuplesKt.to(new CKGenericTemplateIdRequest("[]", strLJIILL, json2, json, 24), null);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("prefetchMusicBeatTemplate start music id: ");
            sb2.append(str);
            sb2.append(" music:");
            InfiniPackData infiniPackData = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) getCreationData().getEditorData().getPackData());
            if (infiniPackData != null && (editPageEffectData = infiniPackData.getEditPageEffectData()) != null && (dynamicTemplateInfo = editPageEffectData.getDynamicTemplateInfo()) != null) {
                dynamicTemplateMusic = dynamicTemplateInfo.getDynamicTemplateMusic();
            }
            sb2.append(dynamicTemplateMusic);
            ToolsLogUtil.d(c1098190eZi, StringBuilderCache.release(sb2));
            E0().Ij0((CKGenericTemplateIdRequest) pair.getFirst(), (HashMap) pair.getSecond(), new IEffectPlatformBaseListener<CKGenericTemplateList>() { // from class: X.0UCU
                @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener
                public final void onSuccess(CKGenericTemplateList cKGenericTemplateList) {
                    CKGenericTemplateModel cKGenericTemplateModel;
                    CKGenericTemplateList response = cKGenericTemplateList;
                    Intrinsics.checkNotNullParameter(response, "response");
                    OneClickFilmSlideComponent oneClickFilmSlideComponent = this.LIZ;
                    oneClickFilmSlideComponent.getClass();
                    List<CKGenericTemplateModel> template_list = response.getTemplate_list();
                    String template_id = null;
                    if (template_list != null) {
                        cKGenericTemplateModel = (CKGenericTemplateModel) CollectionsKt___CollectionsKt.firstOrNull((List) template_list);
                    } else {
                        cKGenericTemplateModel = null;
                    }
                    C1098190eZi c1098190eZi2 = C1098190eZi.LIZIZ;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("fetchGenericTemplate music beat template fetch success, template id: ");
                    if (cKGenericTemplateModel != null) {
                        template_id = cKGenericTemplateModel.getTemplate_id();
                    }
                    sb3.append(template_id);
                    sb3.append(" isDynamicTemplate:");
                    sb3.append(ExtensionKt.LIZIZ(cKGenericTemplateModel));
                    ToolsLogUtil.e(c1098190eZi2, StringBuilderCache.release(sb3));
                    if (ExtensionKt.LIZIZ(cKGenericTemplateModel)) {
                        oneClickFilmSlideComponent.b1(cKGenericTemplateModel);
                    }
                }

                @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener
                public final void onFail(CKGenericTemplateList cKGenericTemplateList, ExceptionResult exception) {
                    Intrinsics.checkNotNullParameter(exception, "exception");
                    C1098190eZi c1098190eZi2 = C1098190eZi.LIZIZ;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("prefetchMusicBeatTemplate fetchGenericTemplateById failed：");
                    sb3.append(exception);
                    ToolsLogUtil.i(c1098190eZi2, StringBuilderCache.release(sb3));
                }
            });
            return;
        }
        ToolsLogUtil.d(c1098190eZi, "prefetchMusicBeatTemplate music id is empty");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void z0(Effect effect) {
        boolean z;
        Boolean boolValueOf;
        AVMusic dynamicTemplateMusic;
        String str;
        String str2;
        DynamicTemplateInfo dynamicTemplateInfo;
        C725690SRw c725690SRw;
        Boolean boolValueOf2;
        long jCurrentTimeMillis = System.currentTimeMillis();
        final Ref.LongRef longRef = new Ref.LongRef();
        final Ref.LongRef longRef2 = new Ref.LongRef();
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = "";
        E0().FL0(new Function3<String, Long, Long, Unit>() { // from class: com.ss.android.ugc.aweme.tools.infini.generictemplate.slide.OneClickFilmSlideComponent$cancelGenericTemplate$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(3);
            }

            /* JADX WARN: Type inference failed for: r6v1, types: [T, java.lang.Object, java.lang.String] */
            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(String str3, Long l, Long l2) {
                String id = str3;
                long jLongValue = l.longValue();
                long jLongValue2 = l2.longValue();
                Intrinsics.checkNotNullParameter(id, "id");
                objectRef.element = id;
                longRef.element = jLongValue;
                longRef2.element = jLongValue2;
                return Unit.INSTANCE;
            }
        });
        if (I0() && (c725690SRw = this.W) != null && (effect instanceof GenericTemplate)) {
            CKGenericTemplateModel genericTemplateModel = ((GenericTemplate) effect).getGenericTemplateModel();
            if (genericTemplateModel != null) {
                boolValueOf2 = Boolean.valueOf(ExtensionKt.LIZIZ(genericTemplateModel));
            } else {
                boolValueOf2 = null;
            }
            if (!C759160TjT.LIZLLL(boolValueOf2)) {
                N0().dy0(c725690SRw);
            } else {
                C1098190eZi c1098190eZi = C1098190eZi.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("cancelGenericTemplate musicBeat.musicBeatState = ");
                sb.append(c725690SRw.LIZIZ);
                ToolsLogUtil.d(c1098190eZi, StringBuilderCache.release(sb));
                if (c725690SRw.LIZIZ == 3) {
                    N0().dy0(c725690SRw);
                } else {
                    N0().sh(true);
                }
            }
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        C680160QfL c680160QfL = this.f13371t;
        KProperty<?>[] kPropertyArr = x2;
        InterfaceC771550U8g interfaceC771550U8g = (InterfaceC771550U8g) c680160QfL.getValue(this, kPropertyArr[16]);
        if (interfaceC771550U8g != null && interfaceC771550U8g.gZ("generic_template_panel")) {
            if (effect instanceof GenericTemplate) {
                CKGenericTemplateModel genericTemplateModel2 = ((GenericTemplate) effect).getGenericTemplateModel();
                if (genericTemplateModel2 != null) {
                    boolValueOf = Boolean.valueOf(ExtensionKt.LIZIZ(genericTemplateModel2));
                } else {
                    boolValueOf = null;
                }
                boolean zLIZLLL = C759160TjT.LIZLLL(boolValueOf);
                InfiniEditEffectData editPageEffectData = ik().r5().getData().getEditPageEffectData();
                if (editPageEffectData != null && (dynamicTemplateInfo = editPageEffectData.getDynamicTemplateInfo()) != null) {
                    dynamicTemplateMusic = dynamicTemplateInfo.getDynamicTemplateMusic();
                } else {
                    dynamicTemplateMusic = null;
                }
                C1098190eZi c1098190eZi2 = C1098190eZi.LIZIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("cancelGenericTemplate lastUsedIsDynamicTemplate = ");
                sb2.append(zLIZLLL);
                sb2.append(" dynamicMusic:");
                if (dynamicTemplateMusic != null) {
                    str = dynamicTemplateMusic.musicName;
                } else {
                    str = null;
                }
                sb2.append(str);
                ToolsLogUtil.d(c1098190eZi2, StringBuilderCache.release(sb2));
                if (zLIZLLL) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("cancelGenericTemplate setMusic = ");
                    if (dynamicTemplateMusic != null) {
                        str2 = dynamicTemplateMusic.musicName;
                    } else {
                        str2 = null;
                    }
                    sb3.append(str2);
                    ToolsLogUtil.d(c1098190eZi2, StringBuilderCache.release(sb3));
                    getCreationData().getEditorData().getAudioData().setMusic(dynamicTemplateMusic, C0GYI.LIZ, "musicBeatTemplate");
                    InfiniAudioModel audioData = getCreationData().getEditorData().getAudioData();
                    C0U7K c0u7kP0 = P0();
                    if (c0u7kP0 != null) {
                        c0u7kP0.wc1(audioData);
                    }
                } else {
                    InfiniAudioModel audioData2 = getCreationData().getEditorData().getAudioData();
                    C0U7K c0u7kP02 = P0();
                    if (c0u7kP02 != null) {
                        c0u7kP02.wc1(audioData2);
                    }
                    InterfaceC771550U8g interfaceC771550U8g2 = (InterfaceC771550U8g) this.f13371t.getValue(this, kPropertyArr[16]);
                    if (interfaceC771550U8g2 != null) {
                        interfaceC771550U8g2.E91(audioData2.getMusicInfo(), "generic_template_panel");
                    }
                }
            }
        } else {
            C0U7K c0u7kP03 = P0();
            if (c0u7kP03 != null) {
                c0u7kP03.wc1(null);
            }
            InfiniMusicPanelComponentApi infiniMusicPanelComponentApiO0 = O0();
            if (infiniMusicPanelComponentApiO0 != null) {
                infiniMusicPanelComponentApiO0.xV(getCreationData().getEditorData().getAudioData().getMusic(), C722780SGr.LIZ, null);
            }
        }
        long jCurrentTimeMillis3 = System.currentTimeMillis() - jCurrentTimeMillis2;
        InfiniProgressBarApi infiniProgressBarApiQ0 = Q0();
        if (infiniProgressBarApiQ0 != null) {
            infiniProgressBarApiQ0.SI(C769280Tzn.LIZ);
        }
        C0UCH c0uchW0 = W0();
        if (c0uchW0 != null) {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("OneClickFilmSlideComponent");
            sb4.append(" cancel generic template");
            z = true;
            c0uchW0.qs0(StringBuilderCache.release(sb4), true);
        } else {
            z = true;
        }
        I0();
        a1(z);
        EditSlideGenericPerfMonitor.LJIIL(longRef.element, longRef2.element, jCurrentTimeMillis3, System.currentTimeMillis() - jCurrentTimeMillis, (String) objectRef.element);
    }

    @Override // X.C0UC9
    public final void z51(C772590UCg params) {
        C0U93 c0u93LIZIZ;
        Intrinsics.checkNotNullParameter(params, "params");
        Integer numValueOf = null;
        AVPerformanceMonitor.LJIILL("edit_one_click_template_panel", "action_start", null, 12);
        if (!this.a.isAdded(U0())) {
            this.a.add(this.c, U0(), "OneClickFilmSlideComponent");
        }
        Boolean value = this.R.getValue();
        Boolean bool = Boolean.TRUE;
        if (Intrinsics.areEqual(value, bool)) {
            return;
        }
        if (QuickSwitchEditMultiMaterial.LIZ() && this.u1) {
            this.y1 = A0();
            F0().LIZ(this.y1);
            F0().LJFF();
            this.Z = false;
        }
        C0UCH c0uchW0 = W0();
        if (c0uchW0 != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("OneClickFilmSlideComponent");
            sb.append(" showPanel");
            c0uchW0.qs0(StringBuilderCache.release(sb), false);
        }
        this.P0 = params;
        c1(null);
        this.W = N0().so();
        C1098190eZi c1098190eZi = C1098190eZi.LIZIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("cancelGenericTemplate showPanel snapshot.musicBeatState: ");
        C725690SRw c725690SRw = this.W;
        if (c725690SRw != null) {
            numValueOf = Integer.valueOf(c725690SRw.LIZIZ);
        }
        sb2.append(numValueOf);
        ToolsLogUtil.d(c1098190eZi, StringBuilderCache.release(sb2));
        if ((I0() && (F0().LJ() instanceof C772700UCr)) || (QuickSwitchEditMultiMaterial.LIZ() && this.u1)) {
            x0();
        }
        this.u1 = false;
        if (EnableOneClickFilmPanelApplyMemoryMonitor.LIZ()) {
            ThreadExtensionKt.LIZIZ(new ALambdaS868S0100000_37(this, 471));
        }
        InterfaceC767530Twy interfaceC767530TwyZ0 = Z0();
        if (interfaceC767530TwyZ0 != null && (c0u93LIZIZ = C768780Tyz.LIZIZ(interfaceC767530TwyZ0)) != null) {
            c0u93LIZIZ.LJFF(new C1373390lja(C0UD0.class), UIAreaManagerReason.OneClickFilmSlide);
        }
        this.b1 = D0(params.LIZ);
        this.R.setValue(bool);
        U0().showSlideSlip(false, 1, SlipBottomStatus.HORIZONTAL, false, !QuickSwitchEditMultiMaterial.LIZ(), new ALambdaS543S0200000_18(this, params, 66));
        if (!QuickSwitchEditMultiMaterial.LIZ()) {
            u0(params);
        }
        InfiniProgressBarApi infiniProgressBarApiQ0 = Q0();
        if (infiniProgressBarApiQ0 != null) {
            infiniProgressBarApiQ0.hide();
        }
    }

    /* JADX WARN: Type inference failed for: r0v57, types: [X.0UCi] */
    /* JADX WARN: Type inference failed for: r0v82, types: [X.0yng] */
    public OneClickFilmSlideComponent(ObjectContainer diContainer, AbstractC2274651Dts parentScene) {
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = parentScene;
        this.b = diContainer;
        this.c = R.id.siu;
        this.d = C680170QfM.LIZ(diContainer, CreationData.class);
        this.e = C680170QfM.LIZIZ(diContainer, C0SHF.class);
        this.f = C680170QfM.LIZ(diContainer, InfiniWindowsPreviewApi.class);
        this.g = C680170QfM.LIZ(diContainer, InterfaceC771270U7e.class);
        this.h = C680170QfM.LIZIZ(diContainer, C0SGT.class);
        this.i = C680170QfM.LIZIZ(diContainer, InterfaceC767530Twy.class);
        this.j = C680170QfM.LIZIZ(diContainer, InterfaceC740850Sv2.class);
        this.k = C680170QfM.LIZIZ(diContainer, C0U7K.class);
        this.l = C680170QfM.LIZIZ(diContainer, C0UCH.class);
        this.f13370m = C680170QfM.LIZ(diContainer, C0UCM.class);
        this.n = C680170QfM.LIZIZ(diContainer, C0UCE.class);
        this.o = C680170QfM.LIZIZ(diContainer, InterfaceC771110U6o.class);
        this.p = C680170QfM.LIZIZ(diContainer, InfiniSaveDraftApi.class);
        this.q = C680170QfM.LIZIZ(diContainer, InterfaceC761440Tn9.class);
        this.r = C680170QfM.LIZIZ(diContainer, InterfaceC740260Su5.class);
        this.s = C680170QfM.LIZIZ(diContainer, InfiniProgressBarApi.class);
        this.f13371t = C680170QfM.LIZIZ(diContainer, InterfaceC771550U8g.class);
        this.u = C680170QfM.LIZIZ(diContainer, InfiniMusicPanelComponentApi.class);
        this.v = C680170QfM.LIZIZ(diContainer, C0SH7.class);
        this.w = C680170QfM.LIZIZ(diContainer, InfiniMusicPreloadApi.class);
        this.x = C680170QfM.LIZ(diContainer, InfiniNextApi.class);
        C680170QfM.LIZIZ(diContainer, C0GOD.class);
        this.y = C680170QfM.LIZ(diContainer, C0SM6.class);
        this.z = C680170QfM.LIZ(diContainer, InterfaceC429780GmT.class);
        this.A = C680170QfM.LIZIZ(diContainer, InterfaceC768280TyB.class);
        this.B = C680170QfM.LIZIZ(diContainer, InterfaceC772540UCb.class);
        C680170QfM.LIZIZ(diContainer, C0UCH.class);
        this.D = new CompositeDisposable();
        this.E = true;
        this.F = new C694510R5y<>();
        this.G = new InterfaceC429700GmL() { // from class: X.0UCi
            @Override // X.InterfaceC429660GmH
            public final void LLIIII() {
            }

            @Override // X.InterfaceC429660GmH
            public final AbstractC694000R3z getPriority() {
                return C0R40.LIZIZ;
            }

            @Override // X.InterfaceC429700GmL
            public final boolean onKeyDown(int i, KeyEvent keyEvent) {
                if (i != 4 || !this.a.LJJII()) {
                    return false;
                }
                this.a.bC("back_button", false, true);
                return true;
            }
        };
        this.H = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 681));
        this.I = LazyKt__LazyJVMKt.lazy(AFLambdaS316S0000000_18.get$arr$(627));
        this.f13366J = LazyKt__LazyJVMKt.lazy(new ALambdaS868S0100000_37(this, 468));
        this.K = new LinkedHashMap();
        this.L = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 685));
        this.M = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 686));
        this.N = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 691));
        this.f13367O = new C694510R5y<>();
        this.P = new MutableLiveData<>();
        this.R = new MutableLiveData<>(Boolean.FALSE);
        this.S = new C694510R5y<>();
        this.T = new C694510R5y<>();
        new ArrayList();
        this.L0 = true;
        this.V0 = new ArrayList();
        this.v1 = LazyKt__LazyJVMKt.lazy(new ALambdaS868S0100000_37(this, 470));
        this.x1 = new InterfaceC1875680ynj() { // from class: X.0yng
            @Override // X.InterfaceC1875680ynj
            public final void LIZIZ(List<? extends Asset> list) {
                Intrinsics.checkNotNullParameter(list, "list");
                this.LIZ.V = list;
            }

            @Override // X.InterfaceC1875680ynj
            public final void LIZ(List<MaterialFeatureBean> featureList) {
                Intrinsics.checkNotNullParameter(featureList, "featureList");
                int i = C1875620ynd.LIZ[C1875580ynZ.LIZJ(featureList).ordinal()];
                if (i != 1) {
                    if (i == 2) {
                        OneClickFilmSlideComponent oneClickFilmSlideComponent = this.LIZ;
                        Boolean bool = Boolean.FALSE;
                        oneClickFilmSlideComponent.U = bool;
                        MvMobModel mvMobModelLJJLIIIJLLLLLLLZ = CreationReviewerExtKt.LJJLIIIJLLLLLLLZ(oneClickFilmSlideComponent.getCreationData());
                        if (mvMobModelLJJLIIIJLLLLLLLZ != null) {
                            mvMobModelLJJLIIIJLLLLLLLZ.setPortrait(bool);
                            return;
                        }
                        return;
                    }
                    return;
                }
                OneClickFilmSlideComponent oneClickFilmSlideComponent2 = this.LIZ;
                Boolean bool2 = Boolean.TRUE;
                oneClickFilmSlideComponent2.U = bool2;
                MvMobModel mvMobModelLJJLIIIJLLLLLLLZ2 = CreationReviewerExtKt.LJJLIIIJLLLLLLLZ(oneClickFilmSlideComponent2.getCreationData());
                if (mvMobModelLJJLIIIJLLLLLLLZ2 == null) {
                    return;
                }
                mvMobModelLJJLIIIJLLLLLLLZ2.setPortrait(bool2);
            }
        };
        this.y1 = A0();
        this.C1 = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 690));
        this.H1 = C1831280xe7.LIZ(getCreationData());
        this.L1 = LazyKt__LazyJVMKt.lazy(new ALambdaS881S0100000_50(this, 345));
        this.P1 = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 684));
        this.T1 = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 680));
        this.V1 = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 692));
        this.v2 = new C679470QeE(AreaType.EDITOR_BOTTOM, PermanentType.DISABLE, AreaPriority.DEFAULT);
    }

    @Override // X.C0UC9
    public final void bC(String from, boolean z, boolean z2) {
        int i;
        InfiniProgressBarApi infiniProgressBarApiQ0;
        C0U93 c0u93LIZIZ;
        Intrinsics.checkNotNullParameter(from, "from");
        Boolean value = this.R.getValue();
        Boolean bool = Boolean.FALSE;
        if (Intrinsics.areEqual(value, bool)) {
            return;
        }
        boolean zBooleanValue = false;
        if (z) {
            bi1(C0UAZ.LIZ, 0, null);
        }
        this.R.setValue(bool);
        InterfaceC767530Twy interfaceC767530TwyZ0 = Z0();
        if (interfaceC767530TwyZ0 != null && (c0u93LIZIZ = C768780Tyz.LIZIZ(interfaceC767530TwyZ0)) != null) {
            c0u93LIZIZ.LJFF(new C1373250ljM(C0UD0.class), UIAreaManagerReason.OneClickFilmSlide);
        }
        C0UCH c0uchW0 = W0();
        if (c0uchW0 != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("OneClickFilmSlideComponent");
            sb.append(" hidePanel");
            c0uchW0.qs0(StringBuilderCache.release(sb), true);
        }
        C2306301F9d c2306301F9dU0 = U0();
        if (z2) {
            i = 1;
        } else {
            i = -1;
        }
        c2306301F9dU0.closeSlideSlip(i, SlipBottomStatus.GONE, new ALambdaS849S0100000_18(this, 688), z, true);
        C0UCX c0ucxHZ0 = hZ0();
        Boolean value2 = this.R.getValue();
        if (value2 != null) {
            zBooleanValue = value2.booleanValue();
        }
        c0ucxHZ0.LJIJ(zBooleanValue);
        AVPerformanceMonitor.LJIJJ("edit_one_click_template_panel", "action_end", "monitor-perf", AFLambdaS375S0000000_18.get$arr$(73));
        InfiniSaveDraftApi infiniSaveDraftApiT0 = T0();
        if (infiniSaveDraftApiT0 != null) {
            infiniSaveDraftApiT0.xi0(InfiniSaveDraftApi.SaveDraftThrottleModule.GENERIC_TEMPLATE, "hide_panel", new ALambdaS849S0100000_18(this, 689), null, C425660Gfp.LIZ(getCreationData()));
        }
        if (!QuickSwitchEditMultiMaterial.LIZ() && getCreationData().getEditorData().getPackData().size() != 1 && (infiniProgressBarApiQ0 = Q0()) != null) {
            infiniProgressBarApiQ0.show();
        }
        hZ0().LIZ(null, "");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0311  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0326  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x03aa  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0419  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x0421  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x043a  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0452  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0464  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x049f  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x04c2  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x04c4  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x04c8  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x04fa  */
    @Override // X.C0UD0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void bi1(com.ss.android.ugc.aweme.sticker.slideslip.rv.SlipEffect r50, final int r51, X.C700680RTr r52) {
        /*
            Method dump skipped, instructions count: 1327
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.generictemplate.slide.OneClickFilmSlideComponent.bi1(com.ss.android.ugc.aweme.sticker.slideslip.rv.SlipEffect, int, X.0RTr):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0052  */
    @Override // X.C0UD0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean bL(int r9, com.ss.android.ugc.aweme.sticker.slideslip.rv.SlipEffect r10, X.C767190TwQ r11, com.ss.android.ugc.aweme.tools.infini.generictemplate.edit.TemplateEditPanelEnterFrom r12) {
        /*
            r8 = this;
            java.lang.String r0 = "data"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            java.lang.String r0 = "from"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r0)
            X.0UCZ r0 = r8.F0()
            androidx.lifecycle.MutableLiveData r0 = r0.getDataSource()
            java.lang.Object r0 = r0.getValue()
            X.0UCo r0 = (X.C772670UCo) r0
            r1 = 0
            r3 = 1
            r2 = 0
            if (r0 == 0) goto L52
            java.util.List<X.0lk0> r0 = r0.LIZ
            if (r0 == 0) goto L52
            java.util.Iterator r7 = r0.iterator()
        L25:
            boolean r0 = r7.hasNext()
            if (r0 == 0) goto Ld8
            java.lang.Object r4 = r7.next()
            r6 = r4
            X.0lk0 r6 = (X.InterfaceC1373650lk0) r6
            java.lang.String r5 = r6.getId()
            com.ss.android.ugc.effectmanager.effect.model.Effect r0 = X.C2306291F9c.LIZ(r10)
            java.lang.String r0 = com.ss.android.ugc.aweme.sticker.generic.model.GenericEffectPanelModelKt.getModelId(r0)
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r0)
            if (r0 == 0) goto L25
            boolean r0 = r6 instanceof X.C0UCT
            if (r0 == 0) goto L25
            X.0UCT r6 = (X.C0UCT) r6
            java.util.List<? extends com.bytedance.creationkit.jni.NPDynamicSlotInfo> r0 = r6.LJFF
            if (r0 == 0) goto L25
        L4e:
            X.0lk0 r4 = (X.InterfaceC1373650lk0) r4
            if (r4 != 0) goto L6f
        L52:
            X.0lk0 r4 = X.C0UCR.LIZ(r10)
            java.lang.String r0 = "null cannot be cast to non-null type com.ss.android.ugc.aweme.tools.infini.generictemplate.data.GenericTemplateCKModel"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r4, r0)
            X.0UCT r4 = (X.C0UCT) r4
            X.0UCY r5 = r8.s0(r4)
            if (r5 == 0) goto L6f
            boolean r0 = r5.LIZJ
            r4.LJ = r0
            boolean r0 = r5.LIZIZ
            r4.LJI = r0
            java.util.List<com.bytedance.creationkit.jni.NPDynamicSlotInfo> r0 = r5.LIZLLL
            r4.LJFF = r0
        L6f:
            boolean r0 = r4 instanceof X.C0UCT
            if (r0 == 0) goto Lee
            X.0UCT r4 = (X.C0UCT) r4
            boolean r0 = r4.LJ
            if (r0 == 0) goto Le5
            com.ss.android.ugc.aweme.shortvideo.editmodel.SlideGenericTemplateModel r0 = r8.V0()
            if (r0 == 0) goto Ldb
            boolean r0 = r0.getUseGenericTemplate()
            if (r0 != r3) goto Ldb
            com.ss.android.ugc.aweme.shortvideo.editmodel.SlideGenericTemplateModel r0 = r8.V0()
            if (r0 == 0) goto Ldb
            boolean r0 = r0.isApplied()
            if (r0 != r3) goto Ldb
            com.ss.android.ugc.aweme.shortvideo.editmodel.SlideGenericTemplateModel r0 = r8.V0()
            if (r0 == 0) goto L9b
            java.lang.String r1 = r0.getTemplateId()
        L9b:
            java.lang.String r0 = r4.getId()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto Ldb
            java.lang.String r1 = "click_edit_panel"
            r0 = 0
            r8.bC(r1, r2, r0)
            X.0QfL r2 = r8.B
            kotlin.reflect.KProperty<java.lang.Object>[] r1 = com.ss.android.ugc.aweme.tools.infini.generictemplate.slide.OneClickFilmSlideComponent.x2
            r0 = 25
            r0 = r1[r0]
            java.lang.Object r0 = r2.getValue(r8, r0)
            X.0UCb r0 = (X.InterfaceC772540UCb) r0
            if (r0 == 0) goto Lbe
            r0.uV0(r4, r11, r12)
        Lbe:
            com.ss.android.ugc.aweme.tools.infini.generictemplate.edit.TemplateEditPanelEnterFrom r0 = com.ss.android.ugc.aweme.tools.infini.generictemplate.edit.TemplateEditPanelEnterFrom.ONE_CLICK_FILM_SLIDE
            if (r12 != r0) goto Ld7
            X.0Twy r0 = r8.Z0()
            if (r0 == 0) goto Ld5
            X.0U93 r2 = X.C768780Tyz.LIZLLL(r0)
            if (r2 == 0) goto Ld5
            X.0ljQ r1 = X.C1373290ljQ.LIZ
            com.ss.android.ugc.aweme.tools.infini.core.container.UIAreaManagerReason r0 = com.ss.android.ugc.aweme.tools.infini.core.container.UIAreaManagerReason.TemplateEditPanel
            r2.LJFF(r1, r0)
        Ld5:
            r8.p1 = r3
        Ld7:
            return r3
        Ld8:
            r4 = r1
            goto L4e
        Ldb:
            android.app.Activity r1 = X.C2274291DtI.LJ(r8)
            java.lang.String r0 = "效果生成中"
            com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory.LIZJ(r1, r0)
            return r2
        Le5:
            android.app.Activity r1 = X.C2274291DtI.LJ(r8)
            java.lang.String r0 = "该模板不支持编辑"
            com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory.LIZJ(r1, r0)
        Lee:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.generictemplate.slide.OneClickFilmSlideComponent.bL(int, com.ss.android.ugc.aweme.sticker.slideslip.rv.SlipEffect, X.0TwQ, com.ss.android.ugc.aweme.tools.infini.generictemplate.edit.TemplateEditPanelEnterFrom):boolean");
    }
}
