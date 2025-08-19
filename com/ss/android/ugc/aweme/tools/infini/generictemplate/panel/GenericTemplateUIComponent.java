package com.ss.android.ugc.aweme.tools.infini.generictemplate.panel;

import X.AbstractC2274651Dts;
import X.C0SGT;
import X.C0SHF;
import X.C0SM6;
import X.C0TWZ;
import X.C0U7K;
import X.C0U83;
import X.C0U8C;
import X.C0U8H;
import X.C0U93;
import X.C0UC9;
import X.C0UCF;
import X.C0UCH;
import X.C0UCL;
import X.C0UCM;
import X.C0UCT;
import X.C0UCW;
import X.C0UCX;
import X.C0UCY;
import X.C0UCZ;
import X.C0UD1;
import X.C1098190eZi;
import X.C1373290ljQ;
import X.C1373420ljd;
import X.C1373530ljo;
import X.C1373560ljr;
import X.C1395270mIs;
import X.C1875640ynf;
import X.C1876330yom;
import X.C1DRD;
import X.C2268221DjV;
import X.C2274291DtI;
import X.C2312821FYf;
import X.C2402171Iu4;
import X.C425660Gfp;
import X.C512810Jx6;
import X.C545170LJo;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C694510R5y;
import X.C719500S4b;
import X.C725690SRw;
import X.C731310Sfe;
import X.C736560So7;
import X.C760580Tll;
import X.C767190TwQ;
import X.C768780Tyz;
import X.C769100TzV;
import X.C772590UCg;
import X.C772630UCk;
import X.C772650UCm;
import X.C772680UCp;
import X.C772700UCr;
import X.InterfaceC1373650lk0;
import X.InterfaceC1875680ynj;
import X.InterfaceC1882870yzK;
import X.InterfaceC429700GmL;
import X.InterfaceC429780GmT;
import X.InterfaceC680210QfQ;
import X.InterfaceC726790SWc;
import X.InterfaceC731390Sfm;
import X.InterfaceC732090Sgu;
import X.InterfaceC732660Shp;
import X.InterfaceC740260Su5;
import X.InterfaceC741680SwN;
import X.InterfaceC761440Tn9;
import X.InterfaceC767380Twj;
import X.InterfaceC767530Twy;
import X.InterfaceC768280TyB;
import X.InterfaceC771100U6n;
import X.InterfaceC771110U6o;
import X.InterfaceC771270U7e;
import X.InterfaceC771550U8g;
import X.InterfaceC772540UCb;
import Y.ACListenerS545S0100000_18;
import Y.AObjectS288S0100000_18;
import android.content.Context;
import android.util.TypedValue;
import android.view.KeyEvent;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.als.ui.UISlotComponent;
import com.bytedance.creationkit.domainservice.model.Asset;
import com.bytedance.creationkit.domainservice.model.MaterialFeatureBean;
import com.bytedance.creationkit.jni.NPApplyTarget;
import com.bytedance.creationkit.jni.NPDynamicSlotInfo;
import com.bytedance.creationkit.jni.NPGenericClearType;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateModel;
import com.bytedance.ies.nle.editor_jni.INLEListenerCommon;
import com.bytedance.ies.nle.editor_jni.INLEMediaRuntime;
import com.bytedance.ies.nle.editor_jni.NLEEditor;
import com.bytedance.ies.nle.editor_jni.NLEEditorListener;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.adaptation.AVScreenAdaptPresenter;
import com.ss.android.ugc.aweme.pixelplastic.aigc.AigcTemplateCacheManager;
import com.ss.android.ugc.aweme.property.ClearTemplateMemoryCacheOnDestroy;
import com.ss.android.ugc.aweme.property.EnableOneClickFilmPanelApplyMemoryMonitor;
import com.ss.android.ugc.aweme.property.QuickSwitchEditMultiMaterial;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.shortvideo.editmodel.GenericTemplateScene;
import com.ss.android.ugc.aweme.shortvideo.editmodel.MvMobModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.SlideGenericTemplateModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniEditEffectData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.performance.mgr.AVPerformanceMonitor;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleDialogFactory;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.sticker.template.GenericTemplate;
import com.ss.android.ugc.aweme.sticker.util.GenericTemplateType;
import com.ss.android.ugc.aweme.template.EnablePreprocessGenericTemplateEdit;
import com.ss.android.ugc.aweme.template.ExtensionKt;
import com.ss.android.ugc.aweme.tools.infini.core.container.UIAreaManagerReason;
import com.ss.android.ugc.aweme.tools.infini.core.preview.ScaleFrom;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindow;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.aweme.tools.infini.debugtool.InfiniSaveDraftApi;
import com.ss.android.ugc.aweme.tools.infini.generictemplate.config.EditOneClickFilmSupportFollowTemplate;
import com.ss.android.ugc.aweme.tools.infini.generictemplate.config.EditOneClickInsertTemplate;
import com.ss.android.ugc.aweme.tools.infini.generictemplate.panel.GenericTemplateUIComponent;
import com.ss.android.ugc.aweme.tools.infini.gestures.InfiniGesturesApi;
import com.ss.android.ugc.aweme.tools.infini.music.edit.panel.InfiniMusicPanelComponentApi;
import com.ss.android.ugc.aweme.tools.infini.next.InfiniNextApi;
import com.ss.android.ugc.aweme.tools.infini.progressbar.InfiniProgressBarApi;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import com.ss.android.ugc.gamora.editor.effectsticker.EditSlideSlipBottomStickerApi;
import com.ss.android.ugc.gamora.editor.effectsticker.mob.EditEffectPanelPerfMonitor;
import com.ss.android.ugc.gamora.editor.effectsticker.utils.AppGenericTemplateService;
import com.ss.android.ugc.gamora.editor.toolbar.optimize.OptimizeEditToolbarLocalPosition;
import com.ss.android.ugc.gamora.editor.v2.sticker.core.EditStickerAdaptApi;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import com.ss.android.ugc.tools.sticker.ab.StickerHelpBoxBtnOpt;
import com.ss.android.ugc.tools.sticker.manager.BaseSticker;
import com.ss.android.ugc.tools.view.widget.state.CommonUiState;
import com.ss.ugc.aweme.creation.BizData;
import com.ss.ugc.aweme.creative.LivePhotoDraftModel;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS316S0000000_18;
import kotlin.jvm.internal.AFLambdaS375S0000000_18;
import kotlin.jvm.internal.ALambdaS1S0010100_18;
import kotlin.jvm.internal.ALambdaS28S0010000_18;
import kotlin.jvm.internal.ALambdaS374S0000000_18;
import kotlin.jvm.internal.ALambdaS491S0200000_18;
import kotlin.jvm.internal.ALambdaS543S0200000_18;
import kotlin.jvm.internal.ALambdaS849S0100000_18;
import kotlin.jvm.internal.ALambdaS868S0100000_37;
import kotlin.jvm.internal.ALambdaS88S0110000_18;
import kotlin.jvm.internal.ALambdaS902S0100000_18;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.reflect.KProperty;

/* loaded from: classes11.dex */
public final class GenericTemplateUIComponent extends UISlotComponent<C0UC9, GenericTemplateRootScene, C1373530ljo, C1373560ljr> implements C0UC9, InterfaceC680210QfQ, InterfaceC1882870yzK {
    public static final /* synthetic */ KProperty<Object>[] v2;
    public final int A;
    public final C680160QfL B;
    public boolean C;
    public boolean C1;
    public C772590UCg D;
    public final C680160QfL E;
    public final C680160QfL F;
    public final C680160QfL G;
    public final C680160QfL H;
    public final Lazy H0;
    public boolean H1;
    public final Lazy I;

    /* renamed from: J, reason: collision with root package name */
    public final C680150QfK f13359J;
    public C725690SRw K;
    public boolean L;
    public final Function0<C1373530ljo> L0;
    public boolean L1;
    public final Lazy M;
    public boolean N;

    /* renamed from: O, reason: collision with root package name */
    public final AObjectS288S0100000_18 f13360O;
    public volatile C731310Sfe P;
    public boolean P0;
    public final Lazy P1;
    public final C0U8C Q;
    public final AObjectS288S0100000_18 R;
    public final AObjectS288S0100000_18 S;
    public final Lazy T;
    public boolean T1;
    public final String U;
    public final Lazy V;
    public final Lazy V0;
    public final Lazy V1;
    public final C694510R5y<InterfaceC1373650lk0> W;

    /* renamed from: X, reason: collision with root package name */
    public final Lazy f13361X;

    /* renamed from: Y, reason: collision with root package name */
    public final Lazy f13362Y;
    public final MutableLiveData<InterfaceC1373650lk0> Z;
    public final AbstractC2274651Dts a;
    public final ObjectContainer b;
    public final C772630UCk b1;
    public List<? extends Asset> b2;
    public final C680160QfL c;
    public final C680150QfK d;
    public final C680150QfK e;
    public final C680150QfK f;
    public final C680160QfL g;
    public final Lazy g1;
    public final C772650UCm g2;
    public final C680150QfK h;
    public final C680160QfL i;
    public final C680160QfL j;
    public final C680160QfL k;
    public final C680150QfK l;

    /* renamed from: m, reason: collision with root package name */
    public final C680160QfL f13363m;
    public final C680160QfL n;
    public final C680160QfL o;
    public final C680160QfL p;
    public final Lazy p1;
    public Boolean p2;
    public final C680160QfL q;
    public final C680160QfL r;
    public final C680150QfK s;

    /* renamed from: t, reason: collision with root package name */
    public final C680150QfK f13364t;
    public final C680160QfL u;
    public final Function0<C1373560ljr> u1;
    public final C1875640ynf u2;
    public boolean v;
    public final Lazy v1;
    public boolean w;
    public InterfaceC1373650lk0 x;
    public boolean x1;
    public C767190TwQ y;
    public boolean y1;
    public C2312821FYf z;

    @Override // X.C0UC9
    public final void BR() {
    }

    @Override // X.C0UC9
    public final void dy(String str) {
    }

    @Override // X.C0UC9
    public final void fU(boolean z) {
    }

    @Override // X.C0UC9
    public final C694510R5y Sz0() {
        return this.W;
    }

    @Override // X.C0UC9
    public final MutableLiveData Zm() {
        return this.Z;
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C1373530ljo> getDefaultStates() {
        return this.L0;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.b;
    }

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return this.U;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.EDIT_PAGE;
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C1373560ljr> getSceneActions() {
        return this.u1;
    }

    @Override // com.bytedance.als.ui.UISlotComponent
    public final Function0<GenericTemplateRootScene> getSceneInstance() {
        return new ALambdaS849S0100000_18(this, 677);
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes32.dex */
    public static final class AutoUseTemplateStrategy {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ AutoUseTemplateStrategy[] $VALUES;
        public static final AutoUseTemplateStrategy ALWAYS_LANDING_FIRST;
        public static final AutoUseTemplateStrategy ALWAYS_LANDING_NONE;
        public static final AutoUseTemplateStrategy ONLY_FIRST_LANDING_FIRST;

        public static EnumEntries<AutoUseTemplateStrategy> getEntries() {
            return $ENTRIES;
        }

        public static AutoUseTemplateStrategy[] values() {
            return (AutoUseTemplateStrategy[]) $VALUES.clone();
        }

        static {
            AutoUseTemplateStrategy autoUseTemplateStrategy = new AutoUseTemplateStrategy("ALWAYS_LANDING_NONE", 0);
            ALWAYS_LANDING_NONE = autoUseTemplateStrategy;
            AutoUseTemplateStrategy autoUseTemplateStrategy2 = new AutoUseTemplateStrategy("ONLY_FIRST_LANDING_FIRST", 1);
            ONLY_FIRST_LANDING_FIRST = autoUseTemplateStrategy2;
            AutoUseTemplateStrategy autoUseTemplateStrategy3 = new AutoUseTemplateStrategy("ALWAYS_LANDING_FIRST", 2);
            ALWAYS_LANDING_FIRST = autoUseTemplateStrategy3;
            AutoUseTemplateStrategy[] autoUseTemplateStrategyArr = {autoUseTemplateStrategy, autoUseTemplateStrategy2, autoUseTemplateStrategy3};
            $VALUES = autoUseTemplateStrategyArr;
            $ENTRIES = EnumEntriesKt.enumEntries(autoUseTemplateStrategyArr);
        }

        public static AutoUseTemplateStrategy valueOf(String str) {
            return (AutoUseTemplateStrategy) Enum.valueOf(AutoUseTemplateStrategy.class, str);
        }

        public AutoUseTemplateStrategy(String str, int i) {
        }
    }

    public final InterfaceC771270U7e A0() {
        return (InterfaceC771270U7e) this.h.getValue(this, v2[5]);
    }

    public final C0UCZ B0() {
        return (C0UCZ) this.T.getValue();
    }

    public final InfiniGesturesApi D0() {
        return (InfiniGesturesApi) this.l.getValue(this, v2[9]);
    }

    public final boolean E0() {
        return ((Boolean) this.H0.getValue()).booleanValue();
    }

    public final C0U7K F0() {
        return (C0U7K) this.j.getValue(this, v2[7]);
    }

    public final InfiniProgressBarApi I0() {
        return (InfiniProgressBarApi) this.g.getValue(this, v2[4]);
    }

    @Override // X.C0UC9
    public final void LJIILL() {
        setState(AFLambdaS375S0000000_18.get$arr$(242));
    }

    @Override // X.C0UC9
    public final boolean LJJII() {
        return getState().LIZ;
    }

    @Override // X.C0UC9
    public final ArrayList<Asset> M01() {
        return (ArrayList) this.V1.getValue();
    }

    public final C0UCH Q0() {
        return (C0UCH) this.f13363m.getValue(this, v2[10]);
    }

    public final C0UCM T0() {
        return (C0UCM) this.s.getValue(this, v2[17]);
    }

    @Override // X.C0UC9
    public final boolean U() {
        return this.a.isShowing((Scene) this.V0.getValue());
    }

    @Override // X.C0UC9
    public final EditEffectPanelPerfMonitor Wd1() {
        return (EditEffectPanelPerfMonitor) this.f13362Y.getValue();
    }

    public final CreationData getCreationData() {
        return (CreationData) this.f.getValue(this, v2[3]);
    }

    @Override // X.C0UC9
    public final C0UCX hZ0() {
        return (C0UCX) this.V.getValue();
    }

    public final InfiniWindowsPreviewApi ik() {
        return (InfiniWindowsPreviewApi) this.e.getValue(this, v2[2]);
    }

    public final SlideGenericTemplateModel P0() {
        InfiniEditEffectData editPageEffectData = ik().r5().getData().getEditPageEffectData();
        if (editPageEffectData != null) {
            return editPageEffectData.getSlideGenericTemplateModel();
        }
        return null;
    }

    @Override // X.C0UC9
    public final void LJJIFFI() {
        C694510R5y c694510R5yLIZLLL;
        InterfaceC772540UCb interfaceC772540UCb = (InterfaceC772540UCb) findReadyComponent(this, InterfaceC772540UCb.class);
        if (interfaceC772540UCb != null && (c694510R5yLIZLLL = interfaceC772540UCb.LIZLLL()) != null && Intrinsics.areEqual(c694510R5yLIZLLL.LIZLLL(), Boolean.TRUE)) {
            return;
        }
        setState(AFLambdaS375S0000000_18.get$arr$(249));
    }

    public final void Z0() {
        if (!d1(ik().r5())) {
            return;
        }
        boolean zIsPlaying = ik().isPlaying();
        if (zIsPlaying) {
            ik().mj(C2402171Iu4.LIZIZ);
        } else {
            ik().rW(C2402171Iu4.LIZIZ);
        }
        setState(new ALambdaS28S0010000_18(zIsPlaying, 11));
    }

    public final void b1() {
        boolean zA1 = a1();
        if (this.P0 && getCreationData().getEditorData().isSingleVideo()) {
            zA1 = true;
        }
        setState(new ALambdaS1S0010100_18(ik().Op0() / 1000, zA1, 0));
    }

    public final void z0() {
        if (!StickerHelpBoxBtnOpt.LIZ() && ExtensionKt.LJIIJ()) {
            int i = BaseSticker.H;
            BaseSticker.I = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 32, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        }
    }

    public final InterfaceC1373650lk0 O0() {
        Object next;
        Iterator<T> it = getState().LIZIZ.LIZ.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (next instanceof C0UCT) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        InterfaceC1373650lk0 interfaceC1373650lk0 = (InterfaceC1373650lk0) next;
        if (interfaceC1373650lk0 != null) {
            int i = C1876330yom.LIZ[((AutoUseTemplateStrategy) this.I.getValue()).ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        if (this.x1) {
                        }
                    } else {
                        throw new NoWhenBranchMatchedException();
                    }
                }
            } else {
                List<InterfaceC1373650lk0> list = getState().LIZIZ.LIZ;
                C772700UCr c772700UCr = C772700UCr.LIZ;
                if (list.contains(c772700UCr)) {
                    return c772700UCr;
                }
            }
            return interfaceC1373650lk0;
        }
        return null;
    }

    public final void c1() {
        int iLIZ;
        this.y = C767190TwQ.LIZ(N0(), false, 0.0f, 0L, 262135);
        ik().rL(null, N0(), false, null);
        for (InfiniWindow infiniWindow : ik().Ky()) {
            C767190TwQ c767190TwQ = this.y;
            if (c767190TwQ != null) {
                float f = c767190TwQ.LIZJ;
                C736560So7 fullScreenHelper = ik().FW0().getFullScreenHelper();
                if (fullScreenHelper != null) {
                    iLIZ = fullScreenHelper.LIZ();
                } else {
                    iLIZ = 0;
                }
                infiniWindow.LJIL(C767190TwQ.LIZ(c767190TwQ, false, f - iLIZ, 0L, 262139));
            }
            if (!Intrinsics.areEqual(infiniWindow.k, ik().r5())) {
                infiniWindow.LJIIL();
            }
        }
        setState(new ALambdaS902S0100000_18(this, 658));
    }

    public final void i1() {
        SlideGenericTemplateModel slideGenericTemplateModel;
        MvMobModel mvMobModel;
        List<String> list;
        BizData bizData;
        Map<String, String> coreTrackParams;
        InfiniEditEffectData editPageEffectData = ik().r5().getData().getEditPageEffectData();
        if (editPageEffectData != null && (slideGenericTemplateModel = editPageEffectData.getSlideGenericTemplateModel()) != null && (mvMobModel = slideGenericTemplateModel.getMvMobModel()) != null) {
            if (((Boolean) EditOneClickInsertTemplate.LIZ.getValue()).booleanValue() && (list = (List) this.M.getValue()) != null) {
                String str = null;
                if (!list.isEmpty()) {
                    mvMobModel.setFromSoftMvIds(list);
                    Creation creation = getCreationData().getCreation();
                    if (creation != null && (bizData = creation.getBizData()) != null && (coreTrackParams = bizData.getCoreTrackParams()) != null) {
                        str = coreTrackParams.get("from_soft_mv_source");
                    }
                    mvMobModel.setFromSoftMvSource(str);
                    return;
                }
            }
            mvMobModel.setPortrait(this.p2);
            mvMobModel.setMultiWithVideoFilming(E0());
            mvMobModel.setMvScene(C0UCW.LIZ(getCreationData()));
        }
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onDestroy() {
        super.onDestroy();
        C2268221DjV.LIZ().LJJJLZIJ();
        AppGenericTemplateService appGenericTemplateService = AppGenericTemplateService.LIZ;
        appGenericTemplateService.LJJIL();
        if (ClearTemplateMemoryCacheOnDestroy.LIZ()) {
            C2268221DjV.LIZ().LJJJLZIJ();
            appGenericTemplateService.LJIJI(NPGenericClearType.Memory);
        }
        AigcTemplateCacheManager.LIZ().clear();
        if (ExtensionKt.LJIIJ()) {
            ik().r5().getEditor().LJIJJ.invoke().LJIIJ().L0((INLEListenerCommon) this.p1.getValue());
        }
    }

    public final void x0() {
        String localId;
        ToolsLogUtil.i(C1098190eZi.LIZIZ, "bindMaterialId in GenericTemplateComponent");
        int i = 0;
        for (Object obj : ik().r5().getEditor().LJIIJ().LLJ()) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            InterfaceC732090Sgu interfaceC732090Sgu = (InterfaceC732090Sgu) obj;
            Asset asset = (Asset) CollectionsKt___CollectionsKt.getOrNull(this.b2, i);
            if (asset == null || (localId = asset.getLocalId()) == null) {
                localId = "";
            }
            C1098190eZi c1098190eZi = C1098190eZi.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("GenericTemplateComponent bindMaterialId[");
            sb.append(i);
            sb.append("] = ");
            sb.append(localId);
            ToolsLogUtil.i(c1098190eZi, StringBuilderCache.release(sb));
            interfaceC732090Sgu.LJIJI(localId, this.U);
            i = i2;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final C767190TwQ N0() {
        int i;
        if (C0UD1.LIZ(getCreationData())) {
            float f = 0.0f;
            return new C767190TwQ(false, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 44, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), GenericTemplateRootScene.g, 300L, null, 0 == true ? 1 : 0, f, 0 == true ? 1 : 0, f, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, ScaleFrom.GENERIC_TEMPLATE, 196592);
        }
        if (C769100TzV.LIZ(getCreationData())) {
            boolean z = false;
            Object[] objArr = 0;
            Object[] objArr2 = 0;
            Object[] objArr3 = 0;
            Object[] objArr4 = 0;
            Object[] objArr5 = 0;
            Object[] objArr6 = 0;
            Object[] objArr7 = 0;
            Object[] objArr8 = 0;
            float fRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 44, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            if (C772680UCp.LIZ(getCreationData())) {
                i = GenericTemplateRootScene.f;
            } else {
                i = GenericTemplateRootScene.e;
            }
            float f2 = 0.0f;
            return new C767190TwQ(z, fRoundToInt, i, 300L, null, objArr8 == true ? 1 : 0, f2, objArr7 == true ? 1 : 0, f2, objArr6 == true ? 1 : 0, objArr5 == true ? 1 : 0, objArr4 == true ? 1 : 0, objArr3 == true ? 1 : 0, objArr2 == true ? 1 : 0, objArr == true ? 1 : 0, ScaleFrom.GENERIC_TEMPLATE, 196592);
        }
        float f3 = 0.0f;
        return new C767190TwQ(false, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), GenericTemplateRootScene.d, 300L, null, 0 == true ? 1 : 0, f3, 0 == true ? 1 : 0, f3, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, ScaleFrom.GENERIC_TEMPLATE, 196592);
    }

    public final boolean a1() {
        SlideGenericTemplateModel slideGenericTemplateModel;
        LivePhotoDraftModel livePhotoModel;
        LivePhotoDraftModel livePhotoModel2;
        if (!getCreationData().getEditorData().isSingleVideo() && (!C0TWZ.LIZJ(getCreationData().getLivePhotoModel()) || (((livePhotoModel = getCreationData().getLivePhotoModel()) == null || livePhotoModel.getMode() != 2) && ((livePhotoModel2 = getCreationData().getLivePhotoModel()) == null || livePhotoModel2.getMode() != 1)))) {
            List<InfiniPackData> packData = getCreationData().getEditorData().getPackData();
            if ((packData instanceof Collection) && packData.isEmpty()) {
                return false;
            }
            Iterator<T> it = packData.iterator();
            while (it.hasNext()) {
                InfiniEditEffectData editPageEffectData = ((InfiniPackData) it.next()).getEditPageEffectData();
                if (editPageEffectData != null && (slideGenericTemplateModel = editPageEffectData.getSlideGenericTemplateModel()) != null && slideGenericTemplateModel.getUseGenericTemplate()) {
                    Long type = slideGenericTemplateModel.getType();
                    long index = GenericTemplateType.Vimo.getIndex();
                    if (type == null || type.longValue() != index) {
                        Long type2 = slideGenericTemplateModel.getType();
                        long index2 = GenericTemplateType.PixelPlastic.getIndex();
                        if (type2 == null || type2.longValue() != index2) {
                        }
                    }
                    if (!getCreationData().getEditorData().isSingleImage()) {
                        return false;
                    }
                }
            }
            return false;
        }
        if (ExtensionKt.LJIIJ()) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00ce  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void g1() {
        /*
            r6 = this;
            java.lang.Object r0 = r6.getState()
            X.0ljo r0 = (X.C1373530ljo) r0
            boolean r1 = r0.LIZ
            X.0UCZ r0 = r6.B0()
            X.0lk0 r0 = r0.LJ()
            boolean r0 = r0 instanceof X.C0UCT
            r4 = 1
            r2 = 0
            if (r0 == 0) goto L6a
            r6.x1 = r2
        L18:
            boolean r0 = r6.y1
            if (r0 != 0) goto Lcd
            com.ss.android.ugc.aweme.shortvideo.infini.CreationData r0 = r6.getCreationData()
            boolean r0 = com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt.LIZIZ(r0)
            if (r0 != 0) goto L30
            com.ss.android.ugc.aweme.shortvideo.infini.CreationData r0 = r6.getCreationData()
            boolean r0 = com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt.LLLILZJ(r0)
            if (r0 == 0) goto Lcd
        L30:
            com.ss.android.ugc.aweme.shortvideo.infini.CreationData r0 = r6.getCreationData()
            boolean r0 = r0.fromDraft()
            if (r0 != 0) goto Lcd
        L3a:
            com.ss.android.ugc.aweme.shortvideo.editmodel.SlideGenericTemplateModel r0 = r6.P0()
            if (r0 == 0) goto La8
            boolean r0 = r0.getUseGenericTemplate()
            if (r0 != r4) goto La8
            com.ss.android.ugc.aweme.shortvideo.editmodel.SlideGenericTemplateModel r0 = r6.P0()
            if (r0 == 0) goto La8
            boolean r0 = r0.isApplied()
            if (r0 != r4) goto La8
            X.0UCZ r0 = r6.B0()
            X.0lk0 r0 = r0.LJ()
            boolean r0 = r0 instanceof X.C0UCT
            if (r0 == 0) goto La0
            X.0UCZ r0 = r6.B0()
            X.0lk0 r0 = r0.LJ()
            r6.u0(r0)
            return
        L6a:
            if (r1 != 0) goto L3a
            java.lang.Object r0 = r6.getState()
            X.0ljo r0 = (X.C1373530ljo) r0
            X.0UCo r0 = r0.LIZIZ
            java.util.List<X.0lk0> r0 = r0.LIZ
            java.util.Iterator r1 = r0.iterator()
        L7a:
            boolean r0 = r1.hasNext()
            r5 = 0
            if (r0 == 0) goto L9e
            java.lang.Object r3 = r1.next()
            boolean r0 = r3 instanceof X.C0UCT
            if (r0 == 0) goto L7a
        L89:
            X.0lk0 r3 = (X.InterfaceC1373650lk0) r3
            if (r3 == 0) goto L18
            boolean r0 = r3 instanceof X.C0UCT
            if (r0 == 0) goto L18
            X.0U7e r1 = r6.A0()
            X.0UCT r3 = (X.C0UCT) r3
            com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateModel r0 = r3.LIZ
            r1.cR(r0, r5)
            goto L18
        L9e:
            r3 = r5
            goto L89
        La0:
            X.0lk0 r0 = r6.O0()
            r6.u0(r0)
            return
        La8:
            X.0UCZ r0 = r6.B0()
            X.0lk0 r0 = r0.LJ()
            boolean r0 = r0 instanceof X.C0UCT
            if (r0 == 0) goto Lce
            X.0UCZ r0 = r6.B0()
            X.0lk0 r1 = r0.LJ()
            java.lang.Object r0 = r6.getState()
            X.0ljo r0 = (X.C1373530ljo) r0
            X.0UCo r0 = r0.LIZIZ
            java.util.List<X.0lk0> r0 = r0.LIZ
            int r0 = r0.indexOf(r1)
            r6.W0(r1, r0, r2)
        Lcd:
            return
        Lce:
            X.0lk0 r1 = r6.O0()
            if (r1 == 0) goto Lcd
            java.lang.Object r0 = r6.getState()
            X.0ljo r0 = (X.C1373530ljo) r0
            X.0UCo r0 = r0.LIZIZ
            java.util.List<X.0lk0> r0 = r0.LIZ
            int r0 = r0.indexOf(r1)
            r6.W0(r1, r0, r4)
            r6.x1 = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.generictemplate.panel.GenericTemplateUIComponent.g1():void");
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(GenericTemplateUIComponent.class, "uiAreaManager", "getUiAreaManager()Lcom/ss/android/ugc/aweme/tools/infini/core/container/UIAreaManagerApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(GenericTemplateUIComponent.class, "activityEventApi", "getActivityEventApi()Lcom/ss/android/ugc/aweme/tools/infini/core/eventdispatch/ActivityEventApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(GenericTemplateUIComponent.class, "windowsPreviewApi", "getWindowsPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(GenericTemplateUIComponent.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(GenericTemplateUIComponent.class, "progressBarApi", "getProgressBarApi()Lcom/ss/android/ugc/aweme/tools/infini/progressbar/InfiniProgressBarApi;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(GenericTemplateUIComponent.class, "genericTemplateCoreApi", "getGenericTemplateCoreApi()Lcom/ss/android/ugc/aweme/tools/infini/generictemplate/logic/GenericTemplateCoreApi;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(GenericTemplateUIComponent.class, "effectMusicConsumeApi", "getEffectMusicConsumeApi()Lcom/ss/android/ugc/aweme/tools/infini/effect/music/EffectMusicConsumeApi;", 0);
        Reflection.property1(propertyReference1Impl7);
        PropertyReference1Impl propertyReference1Impl8 = new PropertyReference1Impl(GenericTemplateUIComponent.class, "packsClipsChangeApi", "getPacksClipsChangeApi()Lcom/ss/android/ugc/aweme/tools/infini/generictemplate/packsclipschange/PacksClipsChangeApi;", 0);
        Reflection.property1(propertyReference1Impl8);
        PropertyReference1Impl propertyReference1Impl9 = new PropertyReference1Impl(GenericTemplateUIComponent.class, "genericTemplateGesturesApi", "getGenericTemplateGesturesApi()Lcom/ss/android/ugc/aweme/tools/infini/generictemplate/gesture/GenericTemplateGestureApi;", 0);
        Reflection.property1(propertyReference1Impl9);
        PropertyReference1Impl propertyReference1Impl10 = new PropertyReference1Impl(GenericTemplateUIComponent.class, "gestureApi", "getGestureApi()Lcom/ss/android/ugc/aweme/tools/infini/gestures/InfiniGesturesApi;", 0);
        Reflection.property1(propertyReference1Impl10);
        PropertyReference1Impl propertyReference1Impl11 = new PropertyReference1Impl(GenericTemplateUIComponent.class, "thumbsApi", "getThumbsApi()Lcom/ss/android/ugc/aweme/tools/infini/thumb/InfiniThumbsApi;", 0);
        Reflection.property1(propertyReference1Impl11);
        PropertyReference1Impl propertyReference1Impl12 = new PropertyReference1Impl(GenericTemplateUIComponent.class, "musicPanelApi", "getMusicPanelApi()Lcom/ss/android/ugc/aweme/tools/infini/music/edit/panel/InfiniMusicPanelComponentApi;", 0);
        Reflection.property1(propertyReference1Impl12);
        PropertyReference1Impl propertyReference1Impl13 = new PropertyReference1Impl(GenericTemplateUIComponent.class, "playControlApi", "getPlayControlApi()Lcom/ss/android/ugc/aweme/tools/infini/progressbar/InfiniPlayControlApi;", 0);
        Reflection.property1(propertyReference1Impl13);
        PropertyReference1Impl propertyReference1Impl14 = new PropertyReference1Impl(GenericTemplateUIComponent.class, "recommendFrameApi", "getRecommendFrameApi()Lcom/ss/android/ugc/aweme/tools/infini/recommend/InfiniRecommendFrameApi;", 0);
        Reflection.property1(propertyReference1Impl14);
        PropertyReference1Impl propertyReference1Impl15 = new PropertyReference1Impl(GenericTemplateUIComponent.class, "infiniSmartBeautyApi", "getInfiniSmartBeautyApi()Lcom/ss/android/ugc/aweme/tools/infini/smartbeauty/InfiniSmartBeautyApi;", 0);
        Reflection.property1(propertyReference1Impl15);
        PropertyReference1Impl propertyReference1Impl16 = new PropertyReference1Impl(GenericTemplateUIComponent.class, "genericTemplateEditApi", "getGenericTemplateEditApi()Lcom/ss/android/ugc/aweme/tools/infini/generictemplate/edit/GenericTemplateEditApi;", 0);
        Reflection.property1(propertyReference1Impl16);
        PropertyReference1Impl propertyReference1Impl17 = new PropertyReference1Impl(GenericTemplateUIComponent.class, "templateLoadingApi", "getTemplateLoadingApi()Lcom/ss/android/ugc/aweme/tools/infini/imagetemplate/ui/TemplateLoadingApi;", 0);
        Reflection.property1(propertyReference1Impl17);
        PropertyReference1Impl propertyReference1Impl18 = new PropertyReference1Impl(GenericTemplateUIComponent.class, "toolbarApi", "getToolbarApi()Lcom/ss/android/ugc/aweme/toolbar/ToolbarApi;", 0);
        Reflection.property1(propertyReference1Impl18);
        PropertyReference1Impl propertyReference1Impl19 = new PropertyReference1Impl(GenericTemplateUIComponent.class, "infiniNextApi", "getInfiniNextApi()Lcom/ss/android/ugc/aweme/tools/infini/next/InfiniNextApi;", 0);
        Reflection.property1(propertyReference1Impl19);
        PropertyReference1Impl propertyReference1Impl20 = new PropertyReference1Impl(GenericTemplateUIComponent.class, "editStickerApi", "getEditStickerApi()Lcom/ss/android/ugc/gamora/editor/v2/sticker/core/EditStickerAdaptApi;", 0);
        Reflection.property1(propertyReference1Impl20);
        PropertyReference1Impl propertyReference1Impl21 = new PropertyReference1Impl(GenericTemplateUIComponent.class, "effectApplyFeatureAdaptApi", "getEffectApplyFeatureAdaptApi()Lcom/ss/android/ugc/aweme/tools/infini/effect/adapt/EffectApplyFeatureAdaptApi;", 0);
        Reflection.property1(propertyReference1Impl21);
        PropertyReference1Impl propertyReference1Impl22 = new PropertyReference1Impl(GenericTemplateUIComponent.class, "saveDraftApi", "getSaveDraftApi()Lcom/ss/android/ugc/aweme/tools/infini/debugtool/InfiniSaveDraftApi;", 0);
        Reflection.property1(propertyReference1Impl22);
        PropertyReference1Impl propertyReference1Impl23 = new PropertyReference1Impl(GenericTemplateUIComponent.class, "conflictApi", "getConflictApi()Lcom/ss/android/ugc/aweme/tools/infini/aiediting/InfiniAIEditConflictApi;", 0);
        Reflection.property1(propertyReference1Impl23);
        PropertyReference1Impl propertyReference1Impl24 = new PropertyReference1Impl(GenericTemplateUIComponent.class, "genericTemplateMusicApi", "getGenericTemplateMusicApi()Lcom/ss/android/ugc/aweme/tools/infini/music/IGenericTemplateMusicApi;", 0);
        Reflection.property1(propertyReference1Impl24);
        PropertyReference1Impl propertyReference1Impl25 = new PropertyReference1Impl(GenericTemplateUIComponent.class, "genericTemplateEntranceApi", "getGenericTemplateEntranceApi()Lcom/ss/android/ugc/aweme/tools/infini/generictemplate/entrance/GenericTemplateEntranceApi;", 0);
        Reflection.property1(propertyReference1Impl25);
        PropertyReference1Impl propertyReference1Impl26 = new PropertyReference1Impl(GenericTemplateUIComponent.class, "musicBeatLogicApi", "getMusicBeatLogicApi()Lcom/ss/android/ugc/aweme/tools/infini/music/beat/InfiniMusicBeatLogicApi;", 0);
        Reflection.property1(propertyReference1Impl26);
        v2 = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7, propertyReference1Impl8, propertyReference1Impl9, propertyReference1Impl10, propertyReference1Impl11, propertyReference1Impl12, propertyReference1Impl13, propertyReference1Impl14, propertyReference1Impl15, propertyReference1Impl16, propertyReference1Impl17, propertyReference1Impl18, propertyReference1Impl19, propertyReference1Impl20, propertyReference1Impl21, propertyReference1Impl22, propertyReference1Impl23, propertyReference1Impl24, propertyReference1Impl25, propertyReference1Impl26};
    }

    @Override // com.bytedance.als.ui.UISlotComponent, com.bytedance.als.LogicComponent
    public final void onCreate() {
        SlideGenericTemplateModel slideGenericTemplateModel;
        super.onCreate();
        this.P0 = a1();
        C2268221DjV.LIZ().LJJJLZIJ();
        AppGenericTemplateService.LIZ.LJJIJL();
        InfiniEditEffectData editPageEffectData = ik().r5().getData().getEditPageEffectData();
        if (editPageEffectData != null && (slideGenericTemplateModel = editPageEffectData.getSlideGenericTemplateModel()) != null && ((slideGenericTemplateModel.getUseGenericTemplate() && slideGenericTemplateModel.getScene() == GenericTemplateScene.MultiToOne.getIndex()) || ((CreationReviewerExtKt.LLII(getCreationData()) && EditOneClickFilmSupportFollowTemplate.LIZ() && E0()) || CreationReviewerExtKt.Q(getCreationData())))) {
            CKGenericTemplateModel cKGenericTemplateModel = (CKGenericTemplateModel) GsonUtil.fromJson(slideGenericTemplateModel.getGenericTemplateStr(), CKGenericTemplateModel.class);
            if (cKGenericTemplateModel != null) {
                if (E0()) {
                    U0(false);
                }
                if ((E0() || CreationReviewerExtKt.Q(getCreationData())) && !slideGenericTemplateModel.isApplied()) {
                    this.H1 = true;
                }
                C0UCT c0uct = new C0UCT(cKGenericTemplateModel);
                B0().LJI(c0uct);
                C0SGT c0sgt = (C0SGT) this.G.getValue(this, v2[23]);
                if (c0sgt != null) {
                    c0sgt.ZH(c0uct.LIZ);
                }
                A0().Jc0(cKGenericTemplateModel);
                this.Z.setValue(new C0UCT(cKGenericTemplateModel));
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("WTF GenericTemplateApi shouldRecoverTemplate currentTemplate is null ");
                sb.append(slideGenericTemplateModel.getGenericTemplateStr());
                C545170LJo.LIZ(StringBuilderCache.release(sb));
            }
        }
        if (ExtensionKt.LJIIJ()) {
            ik().r5().getEditor().LJIJJ.invoke().LJIIJ().P0((INLEListenerCommon) this.p1.getValue());
        }
        i1();
        ik().Yh().observe(this, new C512810Jx6(new ALambdaS902S0100000_18(this, 646)));
        B0().LIZLLL().observe(this, new C512810Jx6(new ALambdaS902S0100000_18(this, 648)));
        ik().Ec().observe(this, new C512810Jx6(new ALambdaS902S0100000_18(this, 649)));
        ik().L40().observe(this, new C512810Jx6(new ALambdaS902S0100000_18(this, 650)));
        ik().R9().observe(this, new C512810Jx6(new ALambdaS902S0100000_18(this, 652)));
        ik().L40().observe(this, new AObjectS288S0100000_18(this, 99));
        final NLEEditor nLEEditor = ik().r5().getEditor().LIZ;
        nLEEditor.addConsumer(new NLEEditorListener() { // from class: com.ss.android.ugc.aweme.tools.infini.generictemplate.panel.GenericTemplateUIComponent$onCreate$8$1
            @Override // com.bytedance.ies.nle.editor_jni.NLEEditorListener
            public final void onChanged() {
                C1395270mIs.LIZJ(0L, new ALambdaS543S0200000_18(nLEEditor, this, 65));
            }
        });
        ik().Ph().observe(this, new AObjectS288S0100000_18(this, 100));
        ik().f9().observe(this, new AObjectS288S0100000_18(this, 94));
        if (this.b.LIZLLL(EditSlideSlipBottomStickerApi.class)) {
            whenReadyOrThrowInternal(this.b, EditSlideSlipBottomStickerApi.class, new ALambdaS374S0000000_18(3));
        }
        if (this.b.LIZLLL(C0U8H.class)) {
            whenReadyOrThrowInternal(this.b, C0U8H.class, new ALambdaS374S0000000_18(4));
        }
        if (this.b.LIZLLL(InterfaceC772540UCb.class)) {
            whenReadyOrThrowInternal(this.b, InterfaceC772540UCb.class, new ALambdaS902S0100000_18(this, 642));
        }
        A0().Vh1(new InterfaceC771100U6n() { // from class: X.0UCc
            @Override // X.InterfaceC771100U6n
            public final void onRemove() {
                if (!this.LIZ.getCreationData().fromDraft()) {
                    GenericTemplateUIComponent genericTemplateUIComponent = this.LIZ;
                    if (!CreationReviewerExtKt.LLII(genericTemplateUIComponent.getCreationData()) || !EditOneClickFilmSupportFollowTemplate.LIZ() || !genericTemplateUIComponent.E0()) {
                        return;
                    }
                }
                GenericTemplateUIComponent genericTemplateUIComponent2 = this.LIZ;
                if (genericTemplateUIComponent2.T1) {
                    genericTemplateUIComponent2.x0();
                    this.LIZ.T1 = false;
                }
            }
        });
        ((InfiniNextApi) this.f13364t.getValue(this, v2[18])).e5().observe(this, new AObjectS288S0100000_18(this, 98));
        if (E0()) {
            this.Z.observe(this, new C512810Jx6(new ALambdaS902S0100000_18(this, 645)));
        }
    }

    @Override // X.C0UC9
    public final void Tm(HideMusicBeatFrom from) {
        Intrinsics.checkNotNullParameter(from, "from");
    }

    public final boolean d1(InterfaceC741680SwN interfaceC741680SwN) {
        C0U7K c0u7kF0 = F0();
        if (c0u7kF0 == null || c0u7kF0.zM() || C760580Tll.LJIIJJI(interfaceC741680SwN)) {
            return true;
        }
        return false;
    }

    public final void k1(boolean z) {
        if (z) {
            if (!getState().LJIILIIL) {
                b1();
            }
        } else {
            if (!getState().LJIILIIL) {
                return;
            }
            b1();
        }
    }

    public static void h1(GenericTemplateUIComponent genericTemplateUIComponent) {
        if (genericTemplateUIComponent.B0().LIZLLL().getValue() == 0) {
            genericTemplateUIComponent.B0().LIZJ(null).observe(genericTemplateUIComponent, new C512810Jx6(new ALambdaS902S0100000_18(genericTemplateUIComponent, 660)));
        }
    }

    public final void u0(InterfaceC1373650lk0 interfaceC1373650lk0) {
        if (interfaceC1373650lk0 != null) {
            hZ0().LJ(interfaceC1373650lk0, getState().LIZIZ.LIZ.indexOf(interfaceC1373650lk0), ik().r5().getPlayDuration(), "");
        }
    }

    public final void V0(boolean z) {
        hZ0().LJII(z);
        if (!Intrinsics.areEqual(B0().LJ(), this.x)) {
            Context contextLJFF = C2274291DtI.LJFF(this);
            C1DRD c1drd = new C1DRD();
            c1drd.LIZ.LIZIZ = "您的编辑操作将被清除";
            c1drd.LIZIZ("继续", new ACListenerS545S0100000_18(this, 18));
            c1drd.LIZ("取消", new ACListenerS545S0100000_18(this, 19));
            CreativeStyleDialogFactory.LIZ(contextLJFF, 4005, c1drd).show();
            hZ0().LIZJ();
            return;
        }
        bC("physical_button", false, true);
        hZ0().LIZ(null, "");
    }

    public final void s0(Map<String, Object> map) {
        InfiniEditEffectData editPageEffectData;
        SlideGenericTemplateModel slideGenericTemplateModel;
        MvMobModel mvMobModel;
        if (!getCreationData().fromDraft() && (editPageEffectData = ik().r5().getData().getEditPageEffectData()) != null && (slideGenericTemplateModel = editPageEffectData.getSlideGenericTemplateModel()) != null && (mvMobModel = slideGenericTemplateModel.getMvMobModel()) != null) {
            List<String> fromSoftMvIds = mvMobModel.getFromSoftMvIds();
            if (fromSoftMvIds != null && !fromSoftMvIds.isEmpty()) {
                map.put("template_ids", fromSoftMvIds);
            }
            C1098190eZi c1098190eZi = C1098190eZi.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("try insert templates,fromSoftMvId:");
            sb.append(mvMobModel.getFromSoftMvIds());
            sb.append(",fromSoftMvSource:");
            sb.append(mvMobModel.getFromSoftMvSource());
            sb.append(",scene:edit_ai_upload");
            ToolsLogUtil.d(c1098190eZi, StringBuilderCache.release(sb));
        }
    }

    public final C0UCY t0(InterfaceC1373650lk0 interfaceC1373650lk0) {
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

    public final void U0(boolean z) {
        T0().cl(OptimizeEditToolbarLocalPosition.IMAGE_ADJUST, z);
        T0().cl(OptimizeEditToolbarLocalPosition.UNIFY_EDITOR, z);
        T0().cl(OptimizeEditToolbarLocalPosition.CUT_OPTIMIZED, z);
        T0().cl(OptimizeEditToolbarLocalPosition.TRIM, z);
        T0().cl(OptimizeEditToolbarLocalPosition.TAG_STICKER, z);
        T0().cl(OptimizeEditToolbarLocalPosition.IMAGE_BEAT, z);
        if (this.b.LIZLLL(InterfaceC761440Tn9.class)) {
            whenReadyOrThrowInternal(this.b, InterfaceC761440Tn9.class, new ALambdaS88S0110000_18(this, z, 24));
        }
        if (E0()) {
            T0().cl(OptimizeEditToolbarLocalPosition.VOICE, z);
            InterfaceC771110U6o interfaceC771110U6o = (InterfaceC771110U6o) this.B.getValue(this, v2[20]);
            if (interfaceC771110U6o != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(this.U);
                sb.append(" handleToolbarFeatures");
                interfaceC771110U6o.hI(StringBuilderCache.release(sb), z);
            }
        }
    }

    @Override // X.C0UC9
    public final void z51(C772590UCg params) {
        boolean z;
        boolean z2;
        EditStickerAdaptApi editStickerAdaptApi;
        C0U93 c0u93LIZLLL;
        Intrinsics.checkNotNullParameter(params, "params");
        AVPerformanceMonitor.LJIILL("edit_one_click_template_panel", "action_start", null, 12);
        this.D = params;
        C680150QfK c680150QfK = this.f13359J;
        KProperty<?>[] kPropertyArr = v2;
        this.K = ((C0SM6) c680150QfK.getValue(this, kPropertyArr[25])).so();
        if (E0() && (B0().LJ() instanceof C772700UCr)) {
            x0();
        }
        if (EnableOneClickFilmPanelApplyMemoryMonitor.LIZ()) {
            ThreadExtensionKt.LIZIZ(new ALambdaS868S0100000_37(this, 467));
        }
        if (!this.L1) {
            h1(this);
        }
        b1();
        C0UCH c0uchQ0 = Q0();
        boolean z3 = false;
        if (c0uchQ0 != null && c0uchQ0.isShowing()) {
            z = true;
        } else {
            z = false;
        }
        this.w = z;
        if (getCreationData().getEditorData().getPackData().size() != 1) {
            InfiniProgressBarApi infiniProgressBarApiI0 = I0();
            if (infiniProgressBarApiI0 != null) {
                infiniProgressBarApiI0.qc1(true, InfiniProgressBarApi.InterceptReason.GenericTemplate);
            }
            InfiniProgressBarApi infiniProgressBarApiI02 = I0();
            if (infiniProgressBarApiI02 != null) {
                infiniProgressBarApiI02.show();
            }
        }
        InfiniProgressBarApi infiniProgressBarApiI03 = I0();
        if (infiniProgressBarApiI03 != null) {
            infiniProgressBarApiI03.dP0();
        }
        InterfaceC767530Twy interfaceC767530Twy = (InterfaceC767530Twy) this.c.getValue(this, kPropertyArr[0]);
        if (interfaceC767530Twy != null && (c0u93LIZLLL = C768780Tyz.LIZLLL(interfaceC767530Twy)) != null) {
            c0u93LIZLLL.LJFF(C1373290ljQ.LIZ, UIAreaManagerReason.GenericTemplate);
        }
        if (ExtensionKt.LJIIJ()) {
            D0().Kv(InfiniGesturesApi.GesturesMode.NORMAL);
        } else {
            D0().Kv(InfiniGesturesApi.GesturesMode.DEALER_VIEW_ONLY);
        }
        if (getCreationData().getEditorData().getPackData().size() == 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.v = z2;
        show();
        hZ0().LJIIJ(Long.valueOf(System.currentTimeMillis()));
        ((InterfaceC429780GmT) this.d.getValue(this, kPropertyArr[1])).zo0().LIZIZ(this.g2);
        ik().Q10().LIZ(this.S);
        ik().YR0().LIZ(this.R);
        ik().Q10().observe(this, this.S);
        ik().YR0().observe(this, this.R);
        ik().kP().observe(this, this.f13360O);
        ik().yT(this.Q);
        ik().xd("generic_template", true, false);
        c1();
        setState(AFLambdaS375S0000000_18.get$arr$(248));
        this.x = B0().LJ();
        g1();
        if (ExtensionKt.LJIIJ() && (editStickerAdaptApi = (EditStickerAdaptApi) this.u.getValue(this, kPropertyArr[19])) != null) {
            C2312821FYf c2312821FYf = this.z;
            if (c2312821FYf == null) {
                editStickerAdaptApi.hf0().waitWhenReady(InterfaceC732660Shp.class, new ALambdaS491S0200000_18(this, editStickerAdaptApi, 230));
            } else {
                InterfaceC726790SWc interfaceC726790SWc = (InterfaceC726790SWc) this.g1.getValue();
                if (interfaceC726790SWc != null) {
                    interfaceC726790SWc.LJ(c2312821FYf);
                }
            }
        }
        getCreationData().getUiConfigData().setShowGenericTemplatePanel(true);
        z0();
        hZ0().LJIJ(getState().LIZ);
        C0UCX c0ucxHZ0 = hZ0();
        String str = params.LIZ;
        if (B0().LIZLLL().getValue() == CommonUiState.NONE) {
            z3 = true;
        }
        c0ucxHZ0.LJIIIZ(str, z3);
        InterfaceC768280TyB interfaceC768280TyB = (InterfaceC768280TyB) this.p.getValue(this, kPropertyArr[14]);
        if (interfaceC768280TyB != null) {
            interfaceC768280TyB.Ay();
        }
        InfiniSaveDraftApi infiniSaveDraftApi = (InfiniSaveDraftApi) this.E.getValue(this, kPropertyArr[21]);
        if (infiniSaveDraftApi != null) {
            infiniSaveDraftApi.xi0(InfiniSaveDraftApi.SaveDraftThrottleModule.GENERIC_TEMPLATE, "show_panel", new ALambdaS849S0100000_18(this, 678), null, C425660Gfp.LIZ(getCreationData()));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v61, types: [X.0U8C] */
    /* JADX WARN: Type inference failed for: r0v95, types: [X.0UCm] */
    /* JADX WARN: Type inference failed for: r0v96, types: [X.0ynf] */
    public GenericTemplateUIComponent(AbstractC2274651Dts parentScene, ObjectContainer diContainer) {
        super(parentScene);
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = parentScene;
        this.b = diContainer;
        this.c = C680170QfM.LIZIZ(diContainer, InterfaceC767530Twy.class);
        this.d = C680170QfM.LIZ(diContainer, InterfaceC429780GmT.class);
        this.e = C680170QfM.LIZ(diContainer, InfiniWindowsPreviewApi.class);
        this.f = C680170QfM.LIZ(diContainer, CreationData.class);
        this.g = C680170QfM.LIZIZ(diContainer, InfiniProgressBarApi.class);
        this.h = C680170QfM.LIZ(diContainer, InterfaceC771270U7e.class);
        this.i = C680170QfM.LIZIZ(diContainer, InterfaceC771550U8g.class);
        this.j = C680170QfM.LIZIZ(diContainer, C0U7K.class);
        this.k = C680170QfM.LIZIZ(diContainer, C0UCL.class);
        this.l = C680170QfM.LIZ(diContainer, InfiniGesturesApi.class);
        this.f13363m = C680170QfM.LIZIZ(diContainer, C0UCH.class);
        this.n = C680170QfM.LIZIZ(diContainer, InfiniMusicPanelComponentApi.class);
        C680170QfM.LIZIZ(diContainer, InterfaceC731390Sfm.class);
        this.o = C680170QfM.LIZIZ(diContainer, C0SHF.class);
        this.p = C680170QfM.LIZIZ(diContainer, InterfaceC768280TyB.class);
        this.q = C680170QfM.LIZIZ(diContainer, InterfaceC772540UCb.class);
        this.r = C680170QfM.LIZIZ(diContainer, InterfaceC740260Su5.class);
        this.s = C680170QfM.LIZ(diContainer, C0UCM.class);
        this.f13364t = C680170QfM.LIZ(diContainer, InfiniNextApi.class);
        this.u = C680170QfM.LIZIZ(diContainer, EditStickerAdaptApi.class);
        this.v = true;
        this.A = AVScreenAdaptPresenter.LIZ.LJIILJJIL(null) - C719500S4b.LIZ(2);
        this.B = C680170QfM.LIZIZ(diContainer, InterfaceC771110U6o.class);
        this.E = C680170QfM.LIZIZ(diContainer, InfiniSaveDraftApi.class);
        this.F = C680170QfM.LIZIZ(diContainer, InterfaceC761440Tn9.class);
        this.G = C680170QfM.LIZIZ(diContainer, C0SGT.class);
        this.H = C680170QfM.LIZIZ(diContainer, C0UCF.class);
        this.I = LazyKt__LazyJVMKt.lazy(new ALambdaS868S0100000_37(this, 465));
        this.f13359J = C680170QfM.LIZ(diContainer, C0SM6.class);
        this.M = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 662));
        this.N = true;
        this.f13360O = new AObjectS288S0100000_18(this, 101);
        this.Q = new InterfaceC767380Twj() { // from class: X.0U8C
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
                C731310Sfe c731310Sfe = this.a.P;
                if (c731310Sfe != null) {
                    INLEMediaRuntime iNLEMediaRuntimeLJ = pack.getEditor().LJIJJ.invoke().LJ();
                    float f = c731310Sfe.LIZLLL;
                    iNLEMediaRuntimeLJ.LJJIIZ(f, f, 0.0f, 0, c731310Sfe.LJIIJ);
                }
            }
        };
        this.R = new AObjectS288S0100000_18(this, 102);
        this.S = new AObjectS288S0100000_18(this, 103);
        this.T = LazyKt__LazyJVMKt.lazy(new ALambdaS868S0100000_37(this, 466));
        this.U = "GenericTemplateUIComponent";
        this.V = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 664));
        this.W = new C694510R5y<>();
        this.f13361X = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 660));
        this.f13362Y = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 671));
        this.Z = new MutableLiveData<>();
        this.H0 = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 668));
        this.L0 = AFLambdaS316S0000000_18.get$arr$(624);
        this.V0 = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 672));
        this.b1 = new C772630UCk(new ALambdaS849S0100000_18(this, 679));
        this.g1 = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 666));
        this.p1 = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 670));
        this.u1 = new ALambdaS849S0100000_18(this, 676);
        this.v1 = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 665));
        this.x1 = true;
        this.P1 = LazyKt__LazyJVMKt.lazy(new ALambdaS868S0100000_37(this, 464));
        this.T1 = true;
        this.V1 = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 663));
        this.b2 = new ArrayList();
        this.g2 = new InterfaceC429700GmL() { // from class: X.0UCm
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
                    this.a.V0(true);
                    return true;
                }
                return false;
            }
        };
        this.u2 = new InterfaceC1875680ynj() { // from class: X.0ynf
            @Override // X.InterfaceC1875680ynj
            public final void LIZIZ(List<? extends Asset> list) {
                Intrinsics.checkNotNullParameter(list, "list");
                this.LIZ.b2 = list;
            }

            @Override // X.InterfaceC1875680ynj
            public final void LIZ(List<MaterialFeatureBean> featureList) {
                Intrinsics.checkNotNullParameter(featureList, "featureList");
                int i = C1875610ync.LIZ[C1875580ynZ.LIZJ(featureList).ordinal()];
                if (i != 1) {
                    if (i == 2) {
                        GenericTemplateUIComponent genericTemplateUIComponent = this.LIZ;
                        Boolean bool = Boolean.FALSE;
                        genericTemplateUIComponent.p2 = bool;
                        MvMobModel mvMobModelLJJLIIIJLLLLLLLZ = CreationReviewerExtKt.LJJLIIIJLLLLLLLZ(genericTemplateUIComponent.getCreationData());
                        if (mvMobModelLJJLIIIJLLLLLLLZ != null) {
                            mvMobModelLJJLIIIJLLLLLLLZ.setPortrait(bool);
                            return;
                        }
                        return;
                    }
                    return;
                }
                GenericTemplateUIComponent genericTemplateUIComponent2 = this.LIZ;
                Boolean bool2 = Boolean.TRUE;
                genericTemplateUIComponent2.p2 = bool2;
                MvMobModel mvMobModelLJJLIIIJLLLLLLLZ2 = CreationReviewerExtKt.LJJLIIIJLLLLLLLZ(genericTemplateUIComponent2.getCreationData());
                if (mvMobModelLJJLIIIJLLLLLLLZ2 == null) {
                    return;
                }
                mvMobModelLJJLIIIJLLLLLLLZ2.setPortrait(bool2);
            }
        };
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0331  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x033c  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0347  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0352  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x036c  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0379  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0395  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x03ad  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x03b1  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0228  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0293  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x029b  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x02e0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void W0(X.InterfaceC1373650lk0 r28, final int r29, boolean r30) {
        /*
            Method dump skipped, instructions count: 975
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.generictemplate.panel.GenericTemplateUIComponent.W0(X.0lk0, int, boolean):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C0UC9
    public final void bC(String from, boolean z, boolean z2) {
        InterfaceC726790SWc interfaceC726790SWc;
        C0U93 c0u93LIZLLL;
        C0UCF c0ucf;
        InfiniProgressBarApi infiniProgressBarApiI0;
        Intrinsics.checkNotNullParameter(from, "from");
        InfiniProgressBarApi infiniProgressBarApiI02 = I0();
        boolean z3 = false;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Object[] objArr3 = 0;
        Object[] objArr4 = 0;
        Object[] objArr5 = 0;
        Object[] objArr6 = 0;
        Object[] objArr7 = 0;
        if (infiniProgressBarApiI02 != null) {
            infiniProgressBarApiI02.qc1(false, InfiniProgressBarApi.InterceptReason.GenericTemplate);
        }
        if (this.w && (infiniProgressBarApiI0 = I0()) != null) {
            infiniProgressBarApiI0.hide();
        }
        InfiniProgressBarApi infiniProgressBarApiI03 = I0();
        if (infiniProgressBarApiI03 != null) {
            infiniProgressBarApiI03.aA0();
        }
        if (((Boolean) FixQuickSwitchStory.LIZ.getValue()).booleanValue() && QuickSwitchEditMultiMaterial.LIZ() && (c0ucf = (C0UCF) this.H.getValue(this, v2[24])) != null) {
            c0ucf.Cv0();
        }
        C680160QfL c680160QfL = this.c;
        KProperty<?>[] kPropertyArr = v2;
        InterfaceC767530Twy interfaceC767530Twy = (InterfaceC767530Twy) c680160QfL.getValue(this, kPropertyArr[0]);
        if (interfaceC767530Twy != null && (c0u93LIZLLL = C768780Tyz.LIZLLL(interfaceC767530Twy)) != null) {
            c0u93LIZLLL.LJFF(C1373420ljd.LIZ, UIAreaManagerReason.GenericTemplate);
        }
        if (A0().O91() == null) {
            D0().Kv(InfiniGesturesApi.GesturesMode.NORMAL);
        } else {
            D0().Kv(InfiniGesturesApi.GesturesMode.STICKER_ONLY);
        }
        InterfaceC772540UCb interfaceC772540UCb = (InterfaceC772540UCb) this.q.getValue(this, kPropertyArr[15]);
        if (interfaceC772540UCb != null) {
            interfaceC772540UCb.hidePanel();
        }
        hide();
        ((InterfaceC429780GmT) this.d.getValue(this, kPropertyArr[1])).zo0().LIZJ(this.g2);
        ik().kP().removeObserver(this.f13360O);
        ik().h90(this.Q);
        this.P = null;
        ik().xd("generic_template", false, false);
        float f = 0.0f;
        ik().rL(null, new C767190TwQ(true, f, f, 300L, null, z3, f, objArr7 == true ? 1 : 0, f, objArr6 == true ? 1 : 0, objArr5 == true ? 1 : 0, objArr4 == true ? 1 : 0, objArr3 == true ? 1 : 0, objArr2 == true ? 1 : 0, objArr == true ? 1 : 0, ScaleFrom.GENERIC_TEMPLATE, 196592), false, null);
        for (InfiniWindow infiniWindow : ik().Ky()) {
            infiniWindow.LJIL(null);
            InterfaceC741680SwN interfaceC741680SwN = infiniWindow.k;
            if (interfaceC741680SwN != null && !Intrinsics.areEqual(interfaceC741680SwN, ik().r5())) {
                infiniWindow.LJIIL();
            }
        }
        setState(AFLambdaS375S0000000_18.get$arr$(241));
        C2312821FYf c2312821FYf = this.z;
        if (c2312821FYf != null && (interfaceC726790SWc = (InterfaceC726790SWc) this.g1.getValue()) != null) {
            interfaceC726790SWc.LIZ(c2312821FYf);
        }
        this.z = null;
        getCreationData().getUiConfigData().setShowGenericTemplatePanel(false);
        if (!StickerHelpBoxBtnOpt.LIZ() && ExtensionKt.LJIIJ()) {
            BaseSticker.I = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, BaseSticker.H, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        }
        hZ0().LJIJ(getState().LIZ);
        AVPerformanceMonitor.LJIJJ("edit_one_click_template_panel", "action_end", "monitor-perf", AFLambdaS375S0000000_18.get$arr$(73));
        InfiniSaveDraftApi infiniSaveDraftApi = (InfiniSaveDraftApi) this.E.getValue(this, v2[21]);
        if (infiniSaveDraftApi != null) {
            infiniSaveDraftApi.xi0(InfiniSaveDraftApi.SaveDraftThrottleModule.GENERIC_TEMPLATE, "hide_panel", new ALambdaS849S0100000_18(this, 667), null, C425660Gfp.LIZ(getCreationData()));
        }
        if (((Boolean) FixQuickSwitchStory.LIZ.getValue()).booleanValue() && QuickSwitchEditMultiMaterial.LIZ()) {
            if (this.Z.getValue() != null && !(this.Z.getValue() instanceof C772700UCr)) {
                if (this.b.LIZLLL(C0UCH.class)) {
                    whenReadyOrThrowInternal(this.b, C0UCH.class, new ALambdaS374S0000000_18(2));
                }
            } else {
                if (!this.b.LIZLLL(C0UCH.class)) {
                    return;
                }
                whenReadyOrThrowInternal(this.b, C0UCH.class, new ALambdaS902S0100000_18(this, 641));
            }
        }
    }
}
