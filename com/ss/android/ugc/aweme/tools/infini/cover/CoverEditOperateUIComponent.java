package com.ss.android.ugc.aweme.tools.infini.cover;

import X.AbstractC2274651Dts;
import X.AbstractC758270Ti2;
import X.C03NC;
import X.C0S6T;
import X.C0SG4;
import X.C0SM9;
import X.C0U2P;
import X.C0U7V;
import X.C1DRD;
import X.C1G59;
import X.C2268221DjV;
import X.C2274291DtI;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C694510R5y;
import X.C712820Rqv;
import X.C717730Ryq;
import X.C731410Sfo;
import X.C732690Shs;
import X.C733600SjL;
import X.C735530SmS;
import X.C738060SqX;
import X.C756760Tfb;
import X.C761230Tmo;
import X.C761400Tn5;
import X.C762020To5;
import X.C762030To6;
import X.C762060To9;
import X.C762070ToA;
import X.C762170ToK;
import X.C762390Tog;
import X.C762410Toi;
import X.InterfaceC1372730liW;
import X.InterfaceC428000Gjb;
import X.InterfaceC429660GmH;
import X.InterfaceC429780GmT;
import X.InterfaceC680210QfQ;
import X.InterfaceC730710Seg;
import X.InterfaceC731620Sg9;
import X.InterfaceC732090Sgu;
import X.InterfaceC732680Shr;
import X.InterfaceC733950Sju;
import X.InterfaceC737140Sp3;
import X.InterfaceC739850StQ;
import X.InterfaceC741680SwN;
import X.InterfaceC756950Tfu;
import X.InterfaceC758280Ti3;
import X.InterfaceC762110ToE;
import X.InterfaceC766270Tuw;
import X.InterfaceC769370Tzw;
import X.InterfaceC771440U7v;
import Y.ACListenerS250S0200000_17;
import Y.ACListenerS544S0100000_17;
import Y.AObjectS288S0100000_18;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Parcelable;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.als.ui.UISlotComponent;
import com.bytedance.als.ui.UIStateComponent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.nle.editor_jni.NLEStyText;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.port.in.edit.DataDiff$Stage;
import com.ss.android.ugc.aweme.property.EnableLargeTransaction;
import com.ss.android.ugc.aweme.property.VideoCoverEditCoverTemplateHistoryAB;
import com.ss.android.ugc.aweme.property.VideoCoverEditTextTemplateHistoryAB;
import com.ss.android.ugc.aweme.publish.settingsmanager.bean.RequestToken;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.setting.CoverDiagnoseExperience;
import com.ss.android.ugc.aweme.setting.CoverFusionExperiment;
import com.ss.android.ugc.aweme.shortvideo.edit.newcover.diagnose.helper.GenerateCoverDiagnoseWithHelper;
import com.ss.android.ugc.aweme.shortvideo.edit.newcover.pick.manager.AutoCutManager;
import com.ss.android.ugc.aweme.shortvideo.edit.newcover.preview.ratio.AspectRatio;
import com.ss.android.ugc.aweme.shortvideo.edit.newcover.utils.NewCoverEditResUtils;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackCoverModel;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniProjectDataBackup;
import com.ss.android.ugc.aweme.shortvideo.infini.PackDataList;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleDialogFactory;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.tools.biz.render.RenderBuz;
import com.ss.android.ugc.aweme.tools.biz.render.RenderOp;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.sticker.bean.BaseStickerParams;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.sticker.bean.InfoStickerParams;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.sticker.bean.TextTemplateParams;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.sticker.INLEStickerEditor;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.sticker.NLEStickerEditorImpl;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.sticker.NLEStickerEditorImplRuntime;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.decoration.clip.ClipTransformDecoration;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.model.PreviewRenderInfo;
import com.ss.android.ugc.aweme.tools.infini.core.undo.UndoRedoApi;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.aweme.tools.infini.cover.CoverEditOperateUIComponent;
import com.ss.android.ugc.aweme.tools.infini.cover.CoverExtKt;
import com.ss.android.ugc.aweme.tools.infini.cover.util.KeyboardWatcher;
import com.ss.android.ugc.aweme.video.FileHelper;
import com.ss.android.ugc.gamora.editor.v2.sticker.core.EditStickerAdaptApi;
import com.ss.android.ugc.tools.large.transaction.LargeTransaction;
import com.ss.android.ugc.tools.sticker.manager.BaseSticker;
import com.ss.ugc.aweme.creative.CoverClipParams;
import com.ss.ugc.aweme.creative.CoverImgModel;
import com.ss.ugc.aweme.creative.FusionCoverImgModel;
import com.ss.ugc.aweme.creative.PublishModel;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.io.FilesKt__UtilsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS375S0000000_18;
import kotlin.jvm.internal.ALambdaS28S0010000_18;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.ALambdaS849S0100000_18;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.ALambdaS902S0100000_18;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CompletableJob;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;

/* loaded from: classes11.dex */
public final class CoverEditOperateUIComponent extends UISlotComponent<InterfaceC762110ToE, CoverEditOperateScene, C0U2P, C762020To5> implements InterfaceC762110ToE, InterfaceC1372730liW, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] L;
    public final Pair<C735530SmS, PreviewRenderInfo> A;
    public boolean B;
    public Pair<Integer, Integer> C;
    public final MutableLiveData<C762030To6> D;
    public InterfaceC428000Gjb E;
    public final Lazy F;
    public final Lazy G;
    public final AObjectS288S0100000_18 H;
    public final AObjectS288S0100000_18 I;

    /* renamed from: J, reason: collision with root package name */
    public final AObjectS288S0100000_18 f13240J;
    public final Lazy K;
    public final AbstractC2274651Dts a;
    public final ObjectContainer b;
    public Map<String, ? extends Map<String, ? extends Object>> c;
    public final Function0<C0U2P> d;
    public final Function0<C762020To5> e;
    public final C680150QfK f;
    public final C680150QfK g;
    public final C680150QfK h;
    public final C680150QfK i;
    public final C680150QfK j;
    public final C680160QfL k;
    public final C680160QfL l;

    /* renamed from: m, reason: collision with root package name */
    public final C680160QfL f13241m;
    public final C680160QfL n;
    public final C680160QfL o;
    public final C680160QfL p;
    public final C680160QfL q;
    public final C680160QfL r;
    public final C680160QfL s;

    /* renamed from: t, reason: collision with root package name */
    public final C680160QfL f13242t;
    public final C680160QfL u;
    public AbstractC758270Ti2 v;
    public String w;
    public GenerateCoverDiagnoseWithHelper x;
    public final CompletableJob y;
    public final CoroutineScope z;

    @Override // X.InterfaceC762110ToE
    public final MutableLiveData Yc() {
        return this.D;
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C0U2P> getDefaultStates() {
        return this.d;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.b;
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C762020To5> getSceneActions() {
        return this.e;
    }

    public final InterfaceC766270Tuw A0() {
        return (InterfaceC766270Tuw) this.o.getValue(this, L[9]);
    }

    public final InterfaceC739850StQ B0() {
        return (InterfaceC739850StQ) this.s.getValue(this, L[13]);
    }

    public final C0SG4 D0() {
        return (C0SG4) this.j.getValue(this, L[4]);
    }

    public final InterfaceC732680Shr E0() {
        return (InterfaceC732680Shr) this.f13242t.getValue(this, L[14]);
    }

    public final InfiniWindowsPreviewApi I0() {
        return (InfiniWindowsPreviewApi) this.h.getValue(this, L[2]);
    }

    public final InterfaceC730710Seg O0() {
        return (InterfaceC730710Seg) this.p.getValue(this, L[10]);
    }

    public final UndoRedoApi P0() {
        return (UndoRedoApi) this.f13241m.getValue(this, L[7]);
    }

    public final CreationData getCreationData() {
        return (CreationData) this.f.getValue(this, L[0]);
    }

    public final InterfaceC756950Tfu vd0() {
        return (InterfaceC756950Tfu) this.i.getValue(this, L[3]);
    }

    public final InterfaceC429780GmT z0() {
        return (InterfaceC429780GmT) this.g.getValue(this, L[1]);
    }

    public final boolean T0() {
        Integer requestCode = getCreationData().getEditReportModel().getRequestCode();
        int uniqueCode = RequestToken.MIDDLE_VIDEO_CHOOSE_COVER_NEW.getUniqueCode();
        if (requestCode != null && requestCode.intValue() == uniqueCode) {
            return true;
        }
        return false;
    }

    public final boolean Q0() {
        if (getCreationData().getPublishModel().isCoverImageEdited()) {
            Integer requestCode = getCreationData().getEditReportModel().getRequestCode();
            int uniqueCode = RequestToken.MIDDLE_VIDEO_CHOOSE_COVER_NEW.getUniqueCode();
            if (requestCode != null && requestCode.intValue() == uniqueCode) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void W0() {
        AbstractC758270Ti2 abstractC758270Ti2 = this.v;
        if (abstractC758270Ti2 != null) {
            C2268221DjV.LIZ().LJIIJJI().LIZJ(abstractC758270Ti2);
        }
        vd0().LIZ(false);
        final InfiniPackData data = I0().r5().getData();
        data.getEditedData().setEditTwiceWhenBackToEditPageFromPublishPage(D0().LIZIZ(data, DataDiff$Stage.COVER_PREVIEW, C756760Tfb.LIZIZ));
        C0S6T c0s6t = C0S6T.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("preview:hasEdited:");
        sb.append(data.getEditedData().getEditTwiceWhenBackToEditPageFromPublishPage());
        C1G59.LJIILIIL(c0s6t, StringBuilderCache.release(sb));
        this.v = C2268221DjV.LIZ().LJIIJJI().LJJIII(getCreationData(), CollectionsKt__CollectionsKt.mutableListOf(data), new InterfaceC758280Ti3() { // from class: com.ss.android.ugc.aweme.tools.infini.cover.CoverEditOperateUIComponent$saveCoverByVideoCoverDiagnose$2
            @Override // X.InterfaceC758280Ti3
            public final void LIZ(String coverPath) {
                Intrinsics.checkNotNullParameter(coverPath, "coverPath");
            }

            @Override // X.InterfaceC758280Ti3
            public final void start(String uuid) {
                Intrinsics.checkNotNullParameter(uuid, "uuid");
            }

            @Override // X.InterfaceC758280Ti3
            public final void onComplete() {
                String strLJIIIZ = this.LIZ.w;
                if (strLJIIIZ == null) {
                    strLJIIIZ = CoverExtKt.LJIIIZ(data);
                }
                CoverEditOperateUIComponent coverEditOperateUIComponent = this.LIZ;
                BuildersKt__Builders_commonKt.launch$default(coverEditOperateUIComponent.z, null, null, new CoverEditOperateUIComponent$saveCoverByVideoCoverDiagnose$2$onComplete$1$1(coverEditOperateUIComponent, strLJIIIZ, null), 3, null);
                this.LIZ.D0().LIZ(data, DataDiff$Stage.COVER_PREVIEW);
            }

            @Override // X.InterfaceC758280Ti3
            public final void failed(Throwable t2) {
                Intrinsics.checkNotNullParameter(t2, "t");
                CreativeStyleToastFactory.LIZIZ(R.string.__res_0x7f1186a5, C2274291DtI.LJFF(this.LIZ));
            }

            @Override // X.InterfaceC758280Ti3
            public final void LIZIZ(String uuid, String coverPath, boolean z) {
                Intrinsics.checkNotNullParameter(uuid, "uuid");
                Intrinsics.checkNotNullParameter(coverPath, "coverPath");
                this.LIZ.w = coverPath;
            }
        }, true);
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onDestroy() {
        MutableLiveData mutableLiveDataIB0;
        MutableLiveData mutableLiveDataZg0;
        z0().ii1().LIZJ((InterfaceC429660GmH) this.F.getValue());
        z0().SY().LIZJ((InterfaceC429660GmH) this.G.getValue());
        AbstractC758270Ti2 abstractC758270Ti2 = this.v;
        if (abstractC758270Ti2 != null) {
            C2268221DjV.LIZ().LJIIJJI().LIZJ(abstractC758270Ti2);
        }
        I0().Q10().LIZ(this.H);
        InterfaceC739850StQ interfaceC739850StQB0 = B0();
        if (interfaceC739850StQB0 != null && (mutableLiveDataZg0 = interfaceC739850StQB0.zg0()) != null) {
            mutableLiveDataZg0.removeObserver(this.I);
        }
        InterfaceC732680Shr interfaceC732680ShrE0 = E0();
        if (interfaceC732680ShrE0 != null && (mutableLiveDataIB0 = interfaceC732680ShrE0.iB0()) != null) {
            mutableLiveDataIB0.removeObserver(this.f13240J);
        }
        KeyboardWatcher keyboardWatcher = (KeyboardWatcher) this.l.getValue(this, L[6]);
        if (keyboardWatcher != null) {
            keyboardWatcher.LIZLLL.remove(this);
        }
        UndoRedoApi undoRedoApiP0 = P0();
        if (undoRedoApiP0 != null) {
            undoRedoApiP0.yX((C0SM9) this.K.getValue());
        }
        try {
            InterfaceC428000Gjb interfaceC428000Gjb = this.E;
            if (interfaceC428000Gjb != null) {
                interfaceC428000Gjb.dismiss();
            }
            this.E = null;
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.inf.cov.cov13", "dismissCreativeStyleDialog", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        AutoCutManager autoCutManager = AutoCutManager.LIZ;
        AutoCutManager.LJFF.setEmpty();
        AutoCutManager.LJII.setEmpty();
        ((HashMap) AutoCutManager.LJIIL.getValue()).clear();
        AutoCutManager.LIZLLL = false;
        AutoCutManager.LJIIIIZZ = null;
        AutoCutManager.LIZJ = false;
        super.onDestroy();
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(CoverEditOperateUIComponent.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(CoverEditOperateUIComponent.class, "activityEventDispatchApi", "getActivityEventDispatchApi()Lcom/ss/android/ugc/aweme/tools/infini/core/eventdispatch/ActivityEventApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(CoverEditOperateUIComponent.class, "previewApi", "getPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(CoverEditOperateUIComponent.class, "infProject", "getInfProject()Lcom/ss/android/ugc/aweme/tools/infini/core/InfiniProject;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(CoverEditOperateUIComponent.class, "diffService", "getDiffService()Lcom/ss/android/ugc/aweme/port/in/edit/InfiniDataDiffService;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(CoverEditOperateUIComponent.class, "textStickerKeva", "getTextStickerKeva()Lcom/ss/android/ugc/aweme/editSticker/TextStickerKeva;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(CoverEditOperateUIComponent.class, "keyboardWatcher", "getKeyboardWatcher()Lcom/ss/android/ugc/aweme/tools/infini/cover/util/KeyboardWatcher;", 0);
        Reflection.property1(propertyReference1Impl7);
        PropertyReference1Impl propertyReference1Impl8 = new PropertyReference1Impl(CoverEditOperateUIComponent.class, "undoRedoComponentApi", "getUndoRedoComponentApi()Lcom/ss/android/ugc/aweme/tools/infini/core/undo/UndoRedoApi;", 0);
        Reflection.property1(propertyReference1Impl8);
        PropertyReference1Impl propertyReference1Impl9 = new PropertyReference1Impl(CoverEditOperateUIComponent.class, "tempalteBussinessApi", "getTempalteBussinessApi()Lcom/ss/android/ugc/aweme/tools/infini/imagetemplate/business/TemplateBussinessApi;", 0);
        Reflection.property1(propertyReference1Impl9);
        PropertyReference1Impl propertyReference1Impl10 = new PropertyReference1Impl(CoverEditOperateUIComponent.class, "coverPanelRootApi", "getCoverPanelRootApi()Lcom/ss/android/ugc/aweme/tools/infini/cover/CoverPanelRootApi;", 0);
        Reflection.property1(propertyReference1Impl10);
        PropertyReference1Impl propertyReference1Impl11 = new PropertyReference1Impl(CoverEditOperateUIComponent.class, "stickerApi", "getStickerApi()Lcom/ss/android/ugc/gamora/editor/v2/sticker/core/EditStickerApiV2;", 0);
        Reflection.property1(propertyReference1Impl11);
        PropertyReference1Impl propertyReference1Impl12 = new PropertyReference1Impl(CoverEditOperateUIComponent.class, "adapterApi", "getAdapterApi()Lcom/ss/android/ugc/aweme/tools/infini/cover/CoverAdapterApi;", 0);
        Reflection.property1(propertyReference1Impl12);
        PropertyReference1Impl propertyReference1Impl13 = new PropertyReference1Impl(CoverEditOperateUIComponent.class, "coverPanelApi", "getCoverPanelApi()Lcom/ss/android/ugc/aweme/tools/infini/cover/CoverPanelRootApi;", 0);
        Reflection.property1(propertyReference1Impl13);
        PropertyReference1Impl propertyReference1Impl14 = new PropertyReference1Impl(CoverEditOperateUIComponent.class, "coverSelectorOperateApi", "getCoverSelectorOperateApi()Lcom/ss/android/ugc/aweme/tools/infini/cover/selector/CoverSelectorOperateApi;", 0);
        Reflection.property1(propertyReference1Impl14);
        PropertyReference1Impl propertyReference1Impl15 = new PropertyReference1Impl(CoverEditOperateUIComponent.class, "fusionRenderBorderApi", "getFusionRenderBorderApi()Lcom/ss/android/ugc/aweme/tools/infini/cover/FusionRenderBorderApi;", 0);
        Reflection.property1(propertyReference1Impl15);
        PropertyReference1Impl propertyReference1Impl16 = new PropertyReference1Impl(CoverEditOperateUIComponent.class, "editStickerAdaptApi", "getEditStickerAdaptApi()Lcom/ss/android/ugc/gamora/editor/v2/sticker/core/EditStickerAdaptApi;", 0);
        Reflection.property1(propertyReference1Impl16);
        L = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7, propertyReference1Impl8, propertyReference1Impl9, propertyReference1Impl10, propertyReference1Impl11, propertyReference1Impl12, propertyReference1Impl13, propertyReference1Impl14, propertyReference1Impl15, propertyReference1Impl16};
    }

    public final Map<String, Map<String, Object>> F0() {
        LiveData<Function0<InterfaceC733950Sju>> liveDataCe;
        Function0<InterfaceC733950Sju> value;
        InterfaceC733950Sju interfaceC733950SjuInvoke;
        List<BaseSticker> listLJLLI;
        Long lValueOf;
        String hexString;
        String hexString2;
        Boolean boolValueOf;
        boolean zBooleanValue;
        float fFloatValue;
        Long lValueOf2;
        Float fValueOf;
        Integer numValueOf;
        Long lValueOf3;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        InterfaceC730710Seg interfaceC730710SegO0 = O0();
        if (interfaceC730710SegO0 != null && (liveDataCe = interfaceC730710SegO0.ce()) != null && (value = liveDataCe.getValue()) != null && (interfaceC733950SjuInvoke = value.invoke()) != null && (listLJLLI = interfaceC733950SjuInvoke.LJLLI()) != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : listLJLLI) {
                if (obj instanceof C733600SjL) {
                    arrayList.add(obj);
                }
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                C733600SjL c733600SjL = (C733600SjL) it.next();
                BaseStickerParams baseStickerParamsLJIJI = C717730Ryq.LIZ(I0(), c733600SjL.j).LJIILJJIL().LJIJI(c733600SjL.L.LIZIZ.getUuid());
                if (baseStickerParamsLJIJI instanceof TextTemplateParams) {
                    TextTemplateParams textTemplateParams = (TextTemplateParams) baseStickerParamsLJIJI;
                    String str = textTemplateParams.f;
                    NLEStyText nLEStyText = (NLEStyText) CollectionsKt___CollectionsKt.firstOrNull((List) textTemplateParams.j);
                    HashMap map = new HashMap();
                    if (nLEStyText != null) {
                        lValueOf = Long.valueOf(nLEStyText.LIZJ());
                    } else {
                        lValueOf = null;
                    }
                    String hexString3 = "00000000";
                    if (lValueOf == null || lValueOf.longValue() == 0) {
                        hexString = "00000000";
                    } else {
                        hexString = Long.toHexString(lValueOf.longValue());
                    }
                    map.put("background_color", hexString);
                    if (nLEStyText == null || (lValueOf3 = Long.valueOf(nLEStyText.LJIJ())) == null || lValueOf3.longValue() == 0) {
                        hexString2 = "00000000";
                    } else {
                        hexString2 = Long.toHexString(lValueOf3.longValue());
                    }
                    map.put("foreground_color", hexString2);
                    if (nLEStyText != null) {
                        boolValueOf = Boolean.valueOf(nLEStyText.LJIIJJI());
                    } else {
                        boolValueOf = null;
                    }
                    int iIntValue = 0;
                    if (boolValueOf != null) {
                        zBooleanValue = boolValueOf.booleanValue();
                    } else {
                        zBooleanValue = false;
                    }
                    map.put("outline", Boolean.valueOf(zBooleanValue));
                    if (nLEStyText != null && (numValueOf = Integer.valueOf(nLEStyText.LIZ())) != null) {
                        iIntValue = numValueOf.intValue();
                    }
                    map.put("align_type", Integer.valueOf(iIntValue));
                    if (nLEStyText != null && (fValueOf = Float.valueOf(nLEStyText.LJIILIIL())) != null) {
                        fFloatValue = fValueOf.floatValue();
                    } else {
                        fFloatValue = 0.0f;
                    }
                    map.put("outline_width", Float.valueOf(fFloatValue));
                    if (nLEStyText != null && (lValueOf2 = Long.valueOf(nLEStyText.LJIIL())) != null && lValueOf2.longValue() != 0) {
                        hexString3 = Long.toHexString(lValueOf2.longValue());
                    }
                    map.put("outline_color", hexString3);
                    new LinkedHashMap();
                    if (str != null) {
                        linkedHashMap.put(str, map);
                    }
                }
            }
        }
        return linkedHashMap;
    }

    public final void U0() {
        boolean z;
        String draftClipImageFilePath;
        InfiniPackCoverModel coverModel;
        CoverClipParams pickFrameInfo;
        InfiniPackCoverModel coverModel2;
        CoverClipParams pickFrameInfo2;
        InfiniPackData infiniPackData;
        InfiniPackCoverModel coverModel3;
        CoverClipParams pickFrameInfo3;
        boolean zIsEditAwemeAfterPublishFromBottomBar = getCreationData().getPublishMobData().isEditAwemeAfterPublishFromBottomBar();
        if (T0() && CoverDiagnoseExperience.INSTANCE.enable() == 1 && zIsEditAwemeAfterPublishFromBottomBar) {
            z = true;
        } else {
            z = false;
        }
        X0();
        if (z) {
            W0();
            return;
        }
        if (CoverFusionExperiment.INSTANCE.coverEditEnable()) {
            RectF rectFN0 = N0();
            if (rectFN0 != null && (infiniPackData = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) getCreationData().getEditorData().getPackData())) != null && (coverModel3 = infiniPackData.getCoverModel()) != null && (pickFrameInfo3 = coverModel3.getPickFrameInfo()) != null) {
                pickFrameInfo3.setPreviewClipRect(CollectionsKt__CollectionsKt.mutableListOf(Float.valueOf(rectFN0.left), Float.valueOf(rectFN0.top), Float.valueOf(rectFN0.right), Float.valueOf(rectFN0.bottom)));
            }
            InfiniPackData infiniPackData2 = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) getCreationData().getEditorData().getPackData());
            if (infiniPackData2 != null && (coverModel2 = infiniPackData2.getCoverModel()) != null && (pickFrameInfo2 = coverModel2.getPickFrameInfo()) != null) {
                draftClipImageFilePath = pickFrameInfo2.getDraftClipImageFilePath();
            } else {
                draftClipImageFilePath = null;
            }
            String creationId = getCreationData().getEditContextModel().getCreationId();
            if (creationId == null) {
                creationId = "";
            }
            File fileLJFF = NewCoverEditResUtils.LJFF(creationId);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("copy_new_clip_");
            sb.append(System.currentTimeMillis());
            sb.append("_cover.jpeg");
            String absolutePath = FilesKt__UtilsKt.resolve(fileLJFF, StringBuilderCache.release(sb)).getAbsolutePath();
            FileHelper.LIZIZ(draftClipImageFilePath, absolutePath);
            InfiniPackData infiniPackData3 = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) getCreationData().getEditorData().getPackData());
            if (infiniPackData3 != null && (coverModel = infiniPackData3.getCoverModel()) != null && (pickFrameInfo = coverModel.getPickFrameInfo()) != null) {
                pickFrameInfo.setDraftClipImageFilePath(absolutePath);
            }
        }
        V0();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void X0() {
        MutableLiveData mutableLiveDataIB0;
        C762060To9 c762060To9;
        Rect rect;
        PublishModel publishModel;
        CoverImgModel coverImgModel;
        InterfaceC732090Sgu interfaceC732090Sgu;
        List arrayList;
        ClipTransformDecoration clipTransformDecorationLJIL;
        C694510R5y c694510R5yBr0;
        C731410Sfo c731410Sfo;
        InfiniPackData infiniPackData;
        InfiniPackCoverModel coverModel;
        CoverClipParams pickFrameInfo;
        if (CoverFusionExperiment.INSTANCE.coverEditEnable()) {
            RectF rectFN0 = N0();
            if (rectFN0 != null && (infiniPackData = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) getCreationData().getEditorData().getPackData())) != null && (coverModel = infiniPackData.getCoverModel()) != null && (pickFrameInfo = coverModel.getPickFrameInfo()) != null) {
                pickFrameInfo.setPreviewClipRect(CollectionsKt__CollectionsKt.mutableListOf(Float.valueOf(rectFN0.left), Float.valueOf(rectFN0.top), Float.valueOf(rectFN0.right), Float.valueOf(rectFN0.bottom)));
            }
            InterfaceC732680Shr interfaceC732680ShrE0 = E0();
            if (interfaceC732680ShrE0 != null && (mutableLiveDataIB0 = interfaceC732680ShrE0.iB0()) != null && (c762060To9 = (C762060To9) mutableLiveDataIB0.getValue()) != null && (rect = c762060To9.LIZ) != null) {
                PublishModel publishModel2 = getCreationData().getPublishModel();
                if ((publishModel2 == null || publishModel2.getCoverImgModel() == null) && (publishModel = getCreationData().getPublishModel()) != null) {
                    publishModel.setCoverImgModel(new CoverImgModel(null, null, null, null));
                }
                PublishModel publishModel3 = getCreationData().getPublishModel();
                if (publishModel3 != null && (coverImgModel = publishModel3.getCoverImgModel()) != null) {
                    Pair<Integer, Integer> pairLIZIZ = C732690Shs.LIZIZ(I0());
                    int iIntValue = pairLIZIZ.getFirst().intValue();
                    int iIntValue2 = pairLIZIZ.getSecond().intValue();
                    List listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(Integer.valueOf(iIntValue), Integer.valueOf(iIntValue2));
                    float f = iIntValue;
                    float f2 = iIntValue2;
                    List listMutableListOf2 = CollectionsKt__CollectionsKt.mutableListOf(Float.valueOf(rect.left / f), Float.valueOf(rect.top / f2), Float.valueOf(rect.right / f), Float.valueOf(rect.bottom / f2));
                    EditStickerAdaptApi editStickerAdaptApi = (EditStickerAdaptApi) this.u.getValue(this, L[15]);
                    if ((editStickerAdaptApi == null || (c694510R5yBr0 = editStickerAdaptApi.Br0()) == null || (c731410Sfo = (C731410Sfo) c694510R5yBr0.LIZLLL()) == null || (arrayList = CollectionsKt__CollectionsKt.mutableListOf(Float.valueOf(c731410Sfo.LIZ), Float.valueOf(c731410Sfo.LIZIZ), Float.valueOf(c731410Sfo.LIZJ))) == null) && ((interfaceC732090Sgu = (InterfaceC732090Sgu) CollectionsKt___CollectionsKt.firstOrNull((List) I0().r5().getEditor().LJIIJ().LLJ())) == null || (clipTransformDecorationLJIL = interfaceC732090Sgu.LJIL()) == null || (arrayList = CollectionsKt__CollectionsKt.mutableListOf(Float.valueOf(clipTransformDecorationLJIL.getScale()), Float.valueOf(clipTransformDecorationLJIL.getTransX()), Float.valueOf(clipTransformDecorationLJIL.getTransY()))) == null)) {
                        arrayList = new ArrayList();
                    }
                    coverImgModel.setFusionCoverImgInfo(new FusionCoverImgModel(listMutableListOf2, arrayList, listMutableListOf));
                }
            }
        }
    }

    @Override // com.bytedance.als.ui.UISlotComponent, com.bytedance.als.LogicComponent
    public final void onCreate() {
        InterfaceC730710Seg interfaceC730710SegO0;
        MutableLiveData<Boolean> mutableLiveDataN51;
        MutableLiveData mutableLiveDataIB0;
        MutableLiveData mutableLiveDataIB02;
        MutableLiveData mutableLiveDataZg0;
        MutableLiveData mutableLiveDataZg02;
        super.onCreate();
        z0().ii1().LIZIZ((InterfaceC429660GmH) this.F.getValue());
        z0().SY().LIZIZ((InterfaceC429660GmH) this.G.getValue());
        I0().Q10().LIZ(this.H);
        I0().Q10().observe(this, this.H);
        if (CoverFusionExperiment.INSTANCE.coverEditEnable()) {
            InterfaceC739850StQ interfaceC739850StQB0 = B0();
            if (interfaceC739850StQB0 != null && (mutableLiveDataZg02 = interfaceC739850StQB0.zg0()) != null) {
                mutableLiveDataZg02.removeObserver(this.I);
            }
            InterfaceC739850StQ interfaceC739850StQB02 = B0();
            if (interfaceC739850StQB02 != null && (mutableLiveDataZg0 = interfaceC739850StQB02.zg0()) != null) {
                mutableLiveDataZg0.observe(this, this.I);
            }
            InterfaceC732680Shr interfaceC732680ShrE0 = E0();
            if (interfaceC732680ShrE0 != null && (mutableLiveDataIB02 = interfaceC732680ShrE0.iB0()) != null) {
                mutableLiveDataIB02.removeObserver(this.f13240J);
            }
            InterfaceC732680Shr interfaceC732680ShrE02 = E0();
            if (interfaceC732680ShrE02 != null && (mutableLiveDataIB0 = interfaceC732680ShrE02.iB0()) != null) {
                mutableLiveDataIB0.observe(this, this.f13240J);
            }
        }
        KeyboardWatcher keyboardWatcher = (KeyboardWatcher) this.l.getValue(this, L[6]);
        if (keyboardWatcher != null) {
            keyboardWatcher.LIZ(this);
        }
        I0().r5().getEditor().LJIIZILJ().LJLLI(new AnonymousClass1(this));
        UndoRedoApi undoRedoApiP0 = P0();
        if (undoRedoApiP0 != null) {
            undoRedoApiP0.zb0((C0SM9) this.K.getValue());
        }
        if (T0()) {
            D0().LIZ(I0().r5().getData(), DataDiff$Stage.COVER_PREVIEW);
        }
        getCreationData().getEditReportModel().setToPickFrameStartTime(0L);
        if (VideoCoverEditCoverTemplateHistoryAB.LIZ() && VideoCoverEditTextTemplateHistoryAB.LIZ()) {
            Integer requestCode = getCreationData().getEditReportModel().getRequestCode();
            int uniqueCode = RequestToken.MIDDLE_VIDEO_CHOOSE_COVER_NEW.getUniqueCode();
            if (requestCode != null && requestCode.intValue() == uniqueCode && (interfaceC730710SegO0 = O0()) != null && (mutableLiveDataN51 = interfaceC730710SegO0.n51()) != null) {
                mutableLiveDataN51.observe(this, new C03NC(new ALambdaS902S0100000_18(this, 489)));
            }
        }
    }

    public final void t0() {
        NLEStickerEditorImpl nLEStickerEditorImpl;
        HashMap<String, TextTemplateParams> map;
        HashMap<String, InfoStickerParams> map2;
        PackDataList packData;
        List<InfiniPackData> list;
        InterfaceC739850StQ interfaceC739850StQB0;
        Integer requestCode = getCreationData().getEditReportModel().getRequestCode();
        int uniqueCode = RequestToken.MIDDLE_VIDEO_CHOOSE_COVER_NEW.getUniqueCode();
        if (requestCode != null && requestCode.intValue() == uniqueCode) {
            boolean z = false;
            boolean z2 = true;
            if (CoverFusionExperiment.INSTANCE.coverEditEnable()) {
                if (D0().LIZIZ(I0().r5().getData(), DataDiff$Stage.COVER_EDIT, C756760Tfb.LIZIZ) || ((interfaceC739850StQB0 = B0()) != null && interfaceC739850StQB0.xH0())) {
                    z = true;
                }
                vd0().LIZ(false);
                Activity activity = this.a.getActivity();
                if (activity != null) {
                    x0(activity, z);
                    return;
                }
                return;
            }
            vd0().LIZ(false);
            C712820Rqv.LIZIZ(getCreationData());
            InfiniProjectDataBackup projectDataBackup = getCreationData().getEditorData().getProjectDataBackup();
            if (projectDataBackup != null && (packData = projectDataBackup.getPackData()) != null && (list = CollectionsKt___CollectionsKt.toList(packData)) != null) {
                getCreationData().getEditorData().syncPackData(list);
            }
            if (Q0()) {
                C761400Tn5.LIZ.LIZ(this.A);
            }
            INLEStickerEditor iNLEStickerEditorLJIILJJIL = I0().r5().getEditor().LJIILJJIL();
            if (!(iNLEStickerEditorLJIILJJIL instanceof NLEStickerEditorImplRuntime) || (nLEStickerEditorImpl = (NLEStickerEditorImpl) iNLEStickerEditorLJIILJJIL) == null || (((map = nLEStickerEditorImpl.LJI) == null || !(!map.isEmpty())) && ((map2 = nLEStickerEditorImpl.LIZIZ) == null || !(!map2.isEmpty())))) {
                z2 = false;
            }
            Intent intent = new Intent();
            CreationData creationData = getCreationData();
            Intrinsics.checkNotNull(creationData, "null cannot be cast to non-null type android.os.Parcelable");
            intent.putExtra("KEY_IMAGE_COVER_CHOOSE_RESULT", (Parcelable) creationData);
            intent.putExtra("has_sticker", z2);
            if (EnableLargeTransaction.LIZ()) {
                LargeTransaction largeTransaction = LargeTransaction.LIZ;
                Activity activityLJ = C2274291DtI.LJ(this);
                largeTransaction.getClass();
                LargeTransaction.LJII(activityLJ, 0, intent);
            } else {
                C2274291DtI.LJ(this).setResult(0, intent);
            }
            C2274291DtI.LJ(this).finish();
            return;
        }
        vd0().LIZ(false);
        Activity activity2 = this.a.getActivity();
        if (activity2 == null) {
            return;
        }
        boolean zLIZIZ = D0().LIZIZ(I0().r5().getData(), DataDiff$Stage.COVER_EDIT, C756760Tfb.LIZIZ);
        C0S6T c0s6t = C0S6T.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("back:hasEdited:");
        sb.append(zLIZIZ);
        C1G59.LJIILIIL(c0s6t, StringBuilderCache.release(sb));
        x0(activity2, zLIZIZ);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final RectF N0() {
        Object next;
        MutableLiveData mutableLiveDataIB0;
        C762060To9 c762060To9;
        Rect rect;
        Pair pair;
        Triple triple;
        C694510R5y c694510R5yBr0;
        C731410Sfo c731410Sfo;
        Pair<Integer, Integer> pairLIZIZ = C732690Shs.LIZIZ(I0());
        if (pairLIZIZ == null) {
            return null;
        }
        int iIntValue = pairLIZIZ.getFirst().intValue();
        int iIntValue2 = pairLIZIZ.getSecond().intValue();
        List<InterfaceC732090Sgu> listLLJ = I0().r5().getEditor().LJIIJ().LLJ();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLLJ, 10));
        for (InterfaceC732090Sgu interfaceC732090Sgu : listLLJ) {
            arrayList.add(TuplesKt.to(Float.valueOf(interfaceC732090Sgu.LJFF(false).getFirst().intValue()), Float.valueOf(interfaceC732090Sgu.LJFF(false).getSecond().intValue())));
        }
        Iterator it = arrayList.iterator();
        if (!it.hasNext()) {
            next = null;
        } else {
            next = it.next();
            if (it.hasNext()) {
                Pair pair2 = (Pair) next;
                float fFloatValue = ((Number) pair2.getFirst()).floatValue() / ((Number) pair2.getSecond()).floatValue();
                do {
                    Object next2 = it.next();
                    Pair pair3 = (Pair) next2;
                    float fFloatValue2 = ((Number) pair3.getFirst()).floatValue() / ((Number) pair3.getSecond()).floatValue();
                    if (Float.compare(fFloatValue, fFloatValue2) < 0) {
                        next = next2;
                        fFloatValue = fFloatValue2;
                    }
                } while (it.hasNext());
            }
        }
        Intrinsics.checkNotNull(next);
        Pair pair4 = (Pair) next;
        Pair pair5 = TuplesKt.to(pair4.getFirst(), pair4.getSecond());
        float fFloatValue3 = ((Number) pair5.getFirst()).floatValue() / ((Number) pair5.getSecond()).floatValue();
        InterfaceC732680Shr interfaceC732680ShrE0 = E0();
        if (interfaceC732680ShrE0 == null || (mutableLiveDataIB0 = interfaceC732680ShrE0.iB0()) == null || (c762060To9 = (C762060To9) mutableLiveDataIB0.getValue()) == null || (rect = c762060To9.LIZ) == null) {
            return null;
        }
        if (fFloatValue3 < rect.width() / rect.height()) {
            pair = TuplesKt.to(Integer.valueOf((int) (iIntValue2 * fFloatValue3)), Integer.valueOf(iIntValue2));
        } else {
            pair = TuplesKt.to(Integer.valueOf(iIntValue), Integer.valueOf((int) (iIntValue / fFloatValue3)));
        }
        int iIntValue3 = ((Number) pair.getFirst()).intValue();
        int iIntValue4 = ((Number) pair.getSecond()).intValue();
        EditStickerAdaptApi editStickerAdaptApi = (EditStickerAdaptApi) this.u.getValue(this, L[15]);
        if (editStickerAdaptApi != null && (c694510R5yBr0 = editStickerAdaptApi.Br0()) != null && (c731410Sfo = (C731410Sfo) c694510R5yBr0.LIZLLL()) != null) {
            triple = new Triple(Float.valueOf(c731410Sfo.LIZ), Float.valueOf(c731410Sfo.LIZIZ), Float.valueOf(c731410Sfo.LIZJ));
        } else {
            triple = new Triple(Float.valueOf(1.0f), Float.valueOf(0.0f), Float.valueOf(0.0f));
        }
        float fFloatValue4 = ((Number) triple.getFirst()).floatValue();
        float fFloatValue5 = ((Number) triple.getSecond()).floatValue();
        float fFloatValue6 = ((Number) triple.getThird()).floatValue();
        float f = iIntValue;
        float f2 = iIntValue2;
        float f3 = iIntValue3;
        float f4 = iIntValue4;
        float fWidth = rect.width();
        float fHeight = rect.height();
        float f5 = (f - f3) / 2.0f;
        float f6 = (f2 - f4) / 2.0f;
        float f7 = f / 2.0f;
        float f8 = f2 / 2.0f;
        float f9 = f3 * fFloatValue4;
        float f10 = f4 * fFloatValue4;
        float f11 = f7 + ((f5 - f7) * fFloatValue4) + (fFloatValue5 * f);
        float f12 = f8 + ((f6 - f8) * fFloatValue4) + (fFloatValue6 * f2);
        float f13 = (f - fWidth) / 2.0f;
        float f14 = (f2 - fHeight) / 2.0f;
        float fMax = Math.max(f11, f13);
        float fMax2 = Math.max(f12, f14);
        float fMin = Math.min(f11 + f9, fWidth + f13);
        float fMin2 = Math.min(f12 + f10, fHeight + f14);
        if (fMax < fMin && fMax2 < fMin2) {
            return new RectF(RangesKt___RangesKt.coerceIn((fMax - f11) / f9, 0.0f, 1.0f), RangesKt___RangesKt.coerceIn((fMax2 - f12) / f10, 0.0f, 1.0f), RangesKt___RangesKt.coerceIn((fMin - f11) / f9, 0.0f, 1.0f), RangesKt___RangesKt.coerceIn((fMin2 - f12) / f10, 0.0f, 1.0f));
        }
        return new RectF(0.0f, 0.0f, 0.0f, 0.0f);
    }

    /* JADX WARN: Removed duplicated region for block: B:116:0x02e4 A[Catch: all -> 0x058c, TryCatch #7 {all -> 0x058c, blocks: (B:81:0x0246, B:83:0x024e, B:85:0x0258, B:87:0x025e, B:89:0x0266, B:91:0x0278, B:93:0x0286, B:94:0x028b, B:118:0x02f3, B:120:0x02f9, B:135:0x0318, B:137:0x031e, B:138:0x0322, B:141:0x032c, B:143:0x0332, B:145:0x0338, B:146:0x0345, B:148:0x034b, B:140:0x0328, B:123:0x0302, B:97:0x0296, B:99:0x02a0, B:101:0x02a6, B:103:0x02ac, B:105:0x02b8, B:107:0x02c2, B:108:0x02c6, B:110:0x02cc, B:112:0x02d6, B:114:0x02dc, B:116:0x02e4), top: B:352:0x0246 }] */
    /* JADX WARN: Removed duplicated region for block: B:126:0x030b  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0310  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0313  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0317  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x0384 A[Catch: all -> 0x054d, TryCatch #8 {all -> 0x054d, blocks: (B:149:0x0358, B:151:0x037a, B:153:0x0384, B:155:0x038a, B:157:0x0390, B:159:0x0396), top: B:354:0x0358 }] */
    /* JADX WARN: Removed duplicated region for block: B:188:0x043f  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x049b A[Catch: all -> 0x054b, TryCatch #5 {all -> 0x054b, blocks: (B:189:0x0443, B:191:0x046f, B:193:0x0477, B:194:0x0489, B:196:0x049b, B:197:0x04a3, B:199:0x04ae, B:200:0x04b2, B:202:0x04c1, B:206:0x04cd, B:208:0x04d3, B:209:0x04d7, B:210:0x04e0, B:212:0x04ea, B:214:0x04f0), top: B:348:0x0443 }] */
    /* JADX WARN: Removed duplicated region for block: B:199:0x04ae A[Catch: all -> 0x054b, TryCatch #5 {all -> 0x054b, blocks: (B:189:0x0443, B:191:0x046f, B:193:0x0477, B:194:0x0489, B:196:0x049b, B:197:0x04a3, B:199:0x04ae, B:200:0x04b2, B:202:0x04c1, B:206:0x04cd, B:208:0x04d3, B:209:0x04d7, B:210:0x04e0, B:212:0x04ea, B:214:0x04f0), top: B:348:0x0443 }] */
    /* JADX WARN: Removed duplicated region for block: B:202:0x04c1 A[Catch: all -> 0x054b, TryCatch #5 {all -> 0x054b, blocks: (B:189:0x0443, B:191:0x046f, B:193:0x0477, B:194:0x0489, B:196:0x049b, B:197:0x04a3, B:199:0x04ae, B:200:0x04b2, B:202:0x04c1, B:206:0x04cd, B:208:0x04d3, B:209:0x04d7, B:210:0x04e0, B:212:0x04ea, B:214:0x04f0), top: B:348:0x0443 }] */
    /* JADX WARN: Removed duplicated region for block: B:203:0x04c7  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x04c9  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x0501  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x0512  */
    /* JADX WARN: Removed duplicated region for block: B:260:0x05e2 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:264:0x0607  */
    /* JADX WARN: Removed duplicated region for block: B:267:0x0610  */
    /* JADX WARN: Removed duplicated region for block: B:270:0x0619  */
    /* JADX WARN: Removed duplicated region for block: B:278:0x0631  */
    /* JADX WARN: Removed duplicated region for block: B:322:0x076e  */
    /* JADX WARN: Removed duplicated region for block: B:323:0x0775  */
    /* JADX WARN: Removed duplicated region for block: B:324:0x077c  */
    /* JADX WARN: Removed duplicated region for block: B:325:0x077f  */
    /* JADX WARN: Removed duplicated region for block: B:326:0x0782  */
    /* JADX WARN: Removed duplicated region for block: B:327:0x0785  */
    /* JADX WARN: Removed duplicated region for block: B:328:0x0788  */
    /* JADX WARN: Removed duplicated region for block: B:329:0x078b  */
    /* JADX WARN: Removed duplicated region for block: B:332:0x079d  */
    /* JADX WARN: Removed duplicated region for block: B:334:0x07c0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void V0() {
        /*
            Method dump skipped, instructions count: 2015
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.cover.CoverEditOperateUIComponent.V0():void");
    }

    /* renamed from: com.ss.android.ugc.aweme.tools.infini.cover.CoverEditOperateUIComponent$onCreate$1, reason: invalid class name */
    /* loaded from: classes10.dex */
    public /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1<Boolean, Unit> {
        public AnonymousClass1(Object obj) {
            super(1, obj, CoverEditOperateUIComponent.class, "onUndoEnableChange", "onUndoEnableChange(Z)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            invoke(bool.booleanValue());
            return Unit.INSTANCE;
        }

        public final void invoke(boolean z) {
            UIStateComponent uIStateComponent = (UIStateComponent) this.receiver;
            uIStateComponent.getClass();
            uIStateComponent.setState(new ALambdaS28S0010000_18(z, 6));
        }
    }

    @Override // X.InterfaceC1372730liW
    public final void LJII(int i) {
        setState(AFLambdaS375S0000000_18.get$arr$(199));
    }

    @Override // X.InterfaceC1372730liW
    public final void onKeyboardShow(int i) {
        setState(AFLambdaS375S0000000_18.get$arr$(CameraPositionSearchWaitTime.DEFAULT));
    }

    public final void u0(final boolean z) {
        InterfaceC737140Sp3 interfaceC737140Sp3Hf0;
        InterfaceC771440U7v interfaceC771440U7v = (InterfaceC771440U7v) this.n.getValue(this, L[8]);
        if (interfaceC771440U7v == null) {
            return;
        }
        InterfaceC730710Seg interfaceC730710SegO0 = O0();
        if (interfaceC730710SegO0 != null && (interfaceC737140Sp3Hf0 = interfaceC730710SegO0.hf0()) != null) {
            interfaceC737140Sp3Hf0.waitWhenReady(InterfaceC731620Sg9.class, new ALambdaS901S0100000_17(this, 438));
        }
        final InterfaceC741680SwN interfaceC741680SwNRA = interfaceC771440U7v.RA();
        interfaceC771440U7v.dl(interfaceC741680SwNRA, new C0U7V() { // from class: X.0To4
            @Override // X.C0U7V
            public final void onFail(Integer num, String msg) {
                Intrinsics.checkNotNullParameter(msg, "msg");
            }

            @Override // X.C0U7V
            public final void LIZ(InterfaceC741680SwN interfaceC741680SwN) {
                InterfaceC766270Tuw interfaceC766270TuwA0;
                Context contextLJFF = C2274291DtI.LJFF(this.LIZ);
                CreationData creationData = this.LIZ.getCreationData();
                InterfaceC741680SwN interfaceC741680SwNR5 = this.LIZ.I0().r5();
                CoverEditOperateUIComponent coverEditOperateUIComponent = this.LIZ;
                C767190TwQ c767190TwQLIZIZ = CoverExtKt.LIZIZ(contextLJFF, creationData, interfaceC741680SwNR5, (C738060SqX) coverEditOperateUIComponent.k.getValue(coverEditOperateUIComponent, CoverEditOperateUIComponent.L[5]));
                if (c767190TwQLIZIZ != null) {
                    this.LIZ.I0().rL(null, c767190TwQLIZIZ, true, null);
                }
                interfaceC741680SwNRA.getEditor().LJIILJJIL().i5();
                if (z && (interfaceC766270TuwA0 = this.LIZ.A0()) != null) {
                    interfaceC766270TuwA0.tu0();
                }
            }
        });
    }

    public final void x0(Activity activity, boolean z) {
        if (!z) {
            activity.finish();
            CreationData creationData = getCreationData();
            Intrinsics.checkNotNullParameter(creationData, "creationData");
            CreativeMonitorExperiment.LJII("cancel_cover_edit", new ALambdaS901S0100000_17(creationData, 439));
            return;
        }
        C1DRD c1drd = new C1DRD();
        c1drd.LIZ.LIZIZ = "你的编辑效果将不被保存";
        c1drd.LIZIZ("确认", new ACListenerS250S0200000_17(activity, this, 0));
        c1drd.LIZ("取消", new ACListenerS544S0100000_17(this, 23));
        CreativeStyleDialogFactory.LIZ(activity, 1309, c1drd).show();
        CreationData creationData2 = getCreationData();
        Intrinsics.checkNotNullParameter(creationData2, "creationData");
        CreativeMonitorExperiment.LJII("cover_exit_toast_show", new ALambdaS901S0100000_17(creationData2, 443));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public CoverEditOperateUIComponent(AbstractC2274651Dts parentScene, ObjectContainer diContainer) {
        AspectRatio aspectRatio;
        super(parentScene);
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = parentScene;
        this.b = diContainer;
        this.d = new ALambdaS849S0100000_18(this, 473);
        this.e = new ALambdaS849S0100000_18(this, 477);
        this.f = C680170QfM.LIZ(diContainer, CreationData.class);
        this.g = C680170QfM.LIZ(diContainer, InterfaceC429780GmT.class);
        this.h = C680170QfM.LIZ(diContainer, InfiniWindowsPreviewApi.class);
        this.i = C680170QfM.LIZ(diContainer, InterfaceC756950Tfu.class);
        this.j = C680170QfM.LIZ(diContainer, C0SG4.class);
        this.k = C680170QfM.LIZIZ(diContainer, C738060SqX.class);
        this.l = C680170QfM.LIZIZ(diContainer, KeyboardWatcher.class);
        this.f13241m = C680170QfM.LIZIZ(diContainer, UndoRedoApi.class);
        this.n = C680170QfM.LIZIZ(diContainer, InterfaceC771440U7v.class);
        this.o = C680170QfM.LIZIZ(diContainer, InterfaceC766270Tuw.class);
        this.p = C680170QfM.LIZIZ(diContainer, InterfaceC730710Seg.class);
        this.q = C680170QfM.LIZIZ(diContainer, InterfaceC769370Tzw.class);
        this.r = C680170QfM.LIZIZ(diContainer, InterfaceC766270Tuw.class);
        this.s = C680170QfM.LIZIZ(diContainer, InterfaceC739850StQ.class);
        this.f13242t = C680170QfM.LIZIZ(diContainer, InterfaceC732680Shr.class);
        this.u = C680170QfM.LIZIZ(diContainer, EditStickerAdaptApi.class);
        CompletableJob completableJobSupervisorJob$default = SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null);
        this.y = completableJobSupervisorJob$default;
        this.z = CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO().plus(completableJobSupervisorJob$default));
        this.A = (Pair) C761400Tn5.LIZ.getValue();
        if (getState().LJIIIZ) {
            aspectRatio = AspectRatio.Ratio3_4.INSTANCE;
        } else {
            aspectRatio = AspectRatio.Ratio16_10.INSTANCE;
        }
        this.D = new MutableLiveData<>(new C762030To6(aspectRatio, false));
        new MutableLiveData(Boolean.valueOf(getState().LJIIIZ));
        this.F = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 474));
        this.G = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 475));
        this.H = new AObjectS288S0100000_18(this, 41);
        this.I = new AObjectS288S0100000_18(this, 39);
        this.f13240J = new AObjectS288S0100000_18(this, 40);
        this.K = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 529));
    }

    public final void s0(Rect rect, Pair<Integer, Integer> pair) {
        Pair pair2;
        float f;
        Object next;
        boolean z = false;
        if (pair == null) {
            List<InterfaceC732090Sgu> listLLJ = I0().r5().getEditor().LJIIJ().LLJ();
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLLJ, 10));
            for (InterfaceC732090Sgu interfaceC732090Sgu : listLLJ) {
                arrayList.add(TuplesKt.to(Float.valueOf(interfaceC732090Sgu.LJFF(false).getFirst().intValue()), Float.valueOf(interfaceC732090Sgu.LJFF(false).getSecond().intValue())));
            }
            Iterator it = arrayList.iterator();
            if (!it.hasNext()) {
                next = null;
            } else {
                next = it.next();
                if (it.hasNext()) {
                    Pair pair3 = (Pair) next;
                    float fFloatValue = ((Number) pair3.getFirst()).floatValue() / ((Number) pair3.getSecond()).floatValue();
                    do {
                        Object next2 = it.next();
                        Pair pair4 = (Pair) next2;
                        float fFloatValue2 = ((Number) pair4.getFirst()).floatValue() / ((Number) pair4.getSecond()).floatValue();
                        if (Float.compare(fFloatValue, fFloatValue2) < 0) {
                            next = next2;
                            fFloatValue = fFloatValue2;
                        }
                    } while (it.hasNext());
                }
            }
            Intrinsics.checkNotNull(next);
            Pair pair5 = (Pair) next;
            pair = TuplesKt.to(Integer.valueOf((int) ((Number) pair5.getFirst()).floatValue()), Integer.valueOf((int) ((Number) pair5.getSecond()).floatValue()));
        }
        Pair<Integer, Integer> pairLIZIZ = C732690Shs.LIZIZ(I0());
        C762070ToA c762070ToA = C761400Tn5.LIZ;
        PreviewRenderInfo previewRenderInfoLIZ = C761400Tn5.LIZ(new C762410Toi("CoverEditOperateUIComponent.changeRatio", C761230Tmo.LIZ(RenderBuz.COVER_EDIT, RenderOp.UPDATE), new C762170ToK(rect, pair, pairLIZIZ), z, 24), C762390Tog.LIZIZ);
        previewRenderInfoLIZ.updateRenderSize(previewRenderInfoLIZ);
        I0().r5().getEditor().LJIIJ().LJJIII().LIZIZ(previewRenderInfoLIZ, false, false);
        Pair pair6 = TuplesKt.to(Integer.valueOf(rect.width()), Integer.valueOf(rect.height()));
        int iIntValue = ((Number) pair6.getFirst()).intValue();
        int iIntValue2 = ((Number) pair6.getSecond()).intValue();
        int iIntValue3 = pairLIZIZ.getFirst().intValue();
        int iIntValue4 = pairLIZIZ.getSecond().intValue();
        float f2 = iIntValue;
        float f3 = iIntValue2;
        float f4 = f2 / f3;
        float f5 = iIntValue3;
        float f6 = iIntValue4;
        float fIntValue = pair.getFirst().intValue() / pair.getSecond().intValue();
        if (fIntValue < f4) {
            pair2 = TuplesKt.to(Integer.valueOf((int) (f6 * fIntValue)), Integer.valueOf(iIntValue4));
        } else {
            pair2 = TuplesKt.to(Integer.valueOf(iIntValue3), Integer.valueOf((int) (f5 / fIntValue)));
        }
        int iIntValue5 = ((Number) pair2.getFirst()).intValue();
        int iIntValue6 = ((Number) pair2.getSecond()).intValue();
        if (fIntValue < f4) {
            f = f2 / iIntValue5;
        } else {
            f = f3 / iIntValue6;
        }
        for (InterfaceC732090Sgu interfaceC732090Sgu2 : I0().r5().getEditor().LJIIJ().LLJ()) {
            interfaceC732090Sgu2.LIZ(f, f);
            interfaceC732090Sgu2.LIZJ(0.0f, 0.0f);
        }
    }
}
