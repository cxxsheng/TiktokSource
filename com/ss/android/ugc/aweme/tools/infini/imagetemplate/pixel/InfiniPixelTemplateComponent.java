package com.ss.android.ugc.aweme.tools.infini.imagetemplate.pixel;

import X.AbstractC2274651Dts;
import X.AbstractC2401761ItP;
import X.C0SPT;
import X.C0U02;
import X.C0U6A;
import X.C0U7M;
import X.C0U7V;
import X.C0U81;
import X.C0U83;
import X.C0U87;
import X.C0U89;
import X.C0U93;
import X.C0U95;
import X.C0U9G;
import X.C0U9H;
import X.C0UCH;
import X.C1373290ljQ;
import X.C1373420ljd;
import X.C1DRD;
import X.C1G59;
import X.C2274291DtI;
import X.C2282908qG;
import X.C2312821FYf;
import X.C425660Gfp;
import X.C500380Jd3;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C694510R5y;
import X.C706770RhA;
import X.C714730Ru0;
import X.C729760Sd9;
import X.C731830SgU;
import X.C733480Sj9;
import X.C733600SjL;
import X.C734810SlI;
import X.C736360Snn;
import X.C736460Snx;
import X.C736560So7;
import X.C736570So8;
import X.C736770SoS;
import X.C739390Ssg;
import X.C760580Tll;
import X.C761940Tnx;
import X.C767150TwM;
import X.C767190TwQ;
import X.C768780Tyz;
import X.C771720U8x;
import X.C771820U9h;
import X.C772210UAu;
import X.InterfaceC1882870yzK;
import X.InterfaceC429660GmH;
import X.InterfaceC429780GmT;
import X.InterfaceC679930Qey;
import X.InterfaceC680210QfQ;
import X.InterfaceC726790SWc;
import X.InterfaceC731710SgI;
import X.InterfaceC732660Shp;
import X.InterfaceC733950Sju;
import X.InterfaceC741680SwN;
import X.InterfaceC756950Tfu;
import X.InterfaceC767530Twy;
import X.InterfaceC771440U7v;
import X.InterfaceC771610U8m;
import X.InterfaceC771670U8s;
import Y.ACListenerS251S0200000_18;
import Y.ACListenerS42S0100000_4;
import Y.AObjectS288S0100000_18;
import android.app.Activity;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.LiveData;
import com.GlobalProxyLancet;
import com.bytedance.als.ui.UIStateComponent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.adaptation.AVScreenAdaptPresenter;
import com.ss.android.ugc.aweme.editSticker.model.StickerMobParams;
import com.ss.android.ugc.aweme.note.NoteMobUtils;
import com.ss.android.ugc.aweme.note.TemplateStage;
import com.ss.android.ugc.aweme.property.CreateEnablePrefetchNumber;
import com.ss.android.ugc.aweme.property.CreateEnablePrefetchTabNumber;
import com.ss.android.ugc.aweme.property.NoteUseMultiSlotPixelImageTemplate;
import com.ss.android.ugc.aweme.services.component.InfiniBusinessRootApi;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxW;
import com.ss.android.ugc.aweme.shortvideo.editmodel.SlideGenericTemplateModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniEditEffectData;
import com.ss.android.ugc.aweme.shortvideo.uikit.CreativeStyleProgressBuilder;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleDialogFactory;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleProgressFactory;
import com.ss.android.ugc.aweme.sticker.template.GenericTemplate;
import com.ss.android.ugc.aweme.sticker.util.GenericTemplateExtKt;
import com.ss.android.ugc.aweme.tools.infini.core.container.UIAreaManagerReason;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniPreviewWindowSizeManager;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindow;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.aweme.tools.infini.debugtool.InfiniSaveDraftApi;
import com.ss.android.ugc.aweme.tools.infini.gestures.InfiniGesturesApi;
import com.ss.android.ugc.aweme.tools.infini.imagetemplate.business.InfiniNoteTemplateManager;
import com.ss.android.ugc.aweme.tools.infini.imagetemplate.pixel.InfiniPixelTemplateComponent;
import com.ss.android.ugc.aweme.tools.infini.imagetemplate.ui.InfiniTemplateListScene;
import com.ss.android.ugc.aweme.tools.infini.imagetemplate.utils.InfiniProductPackCoverTask;
import com.ss.android.ugc.aweme.tools.infini.progressbar.InfiniProgressBarApi;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.gamora.editor.effectsticker.EditSlideSlipBottomStickerApi;
import com.ss.android.ugc.gamora.editor.effectsticker.mob.EditEffectPanelPerfMonitor;
import com.ss.android.ugc.gamora.editor.v2.sticker.core.EditStickerAdaptApi;
import com.ss.android.ugc.gamora.editor.v2.sticker.service.StickerContainerServiceImpl;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import com.ss.android.ugc.tools.sticker.ab.StickerHelpBoxBtnOpt;
import com.ss.android.ugc.tools.sticker.manager.BaseSticker;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS316S0000000_18;
import kotlin.jvm.internal.AFLambdaS375S0000000_18;
import kotlin.jvm.internal.ALambdaS491S0200000_18;
import kotlin.jvm.internal.ALambdaS543S0200000_18;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.ALambdaS849S0100000_18;
import kotlin.jvm.internal.ALambdaS88S0110000_18;
import kotlin.jvm.internal.ALambdaS902S0100000_18;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.reflect.KProperty;

/* loaded from: classes11.dex */
public final class InfiniPixelTemplateComponent extends UIStateComponent<C0U02, C771820U9h, C0U95> implements C0U02, InterfaceC680210QfQ, InterfaceC1882870yzK {
    public static final /* synthetic */ KProperty<Object>[] L0;
    public C0U9G A;
    public boolean B;
    public final String C;
    public long D;
    public Long E;
    public C2312821FYf F;
    public float G;
    public float H;
    public final Function0<C0U95> H0;
    public float I;

    /* renamed from: J, reason: collision with root package name */
    public int f13396J;
    public int K;
    public boolean L;
    public InterfaceC679930Qey M;
    public boolean N;

    /* renamed from: O, reason: collision with root package name */
    public boolean f13397O;
    public String P;
    public final Lazy Q;
    public final Lazy R;
    public final AObjectS288S0100000_18 S;
    public final Lazy T;
    public int U;
    public final Lazy V;
    public final AObjectS288S0100000_18 W;

    /* renamed from: X, reason: collision with root package name */
    public final Lazy f13398X;

    /* renamed from: Y, reason: collision with root package name */
    public final Lazy f13399Y;
    public final Function0<C771820U9h> Z;
    public final int a;
    public final AbstractC2274651Dts b;
    public final ObjectContainer c;
    public final String d;
    public final String e;
    public final C680150QfK f;
    public final C680150QfK g;
    public final C680160QfL h;
    public final C680150QfK i;
    public final C680150QfK j;
    public final C680150QfK k;
    public final C680150QfK l;

    /* renamed from: m, reason: collision with root package name */
    public final C680150QfK f13400m;
    public final C680150QfK n;
    public final C680150QfK o;
    public final C680150QfK p;
    public final C680160QfL q;
    public final C680160QfL r;
    public final C680160QfL s;

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f13401t;
    public final C680160QfL u;
    public final C680160QfL v;
    public final List<Integer> w;
    public List<C0U87> x;
    public List<C0U87> y;
    public C771720U8x z;

    @Override // X.C0U02
    public final void tj0() {
        this.B = true;
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C771820U9h> getDefaultStates() {
        return this.Z;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.c;
    }

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return this.C;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.EDIT_PAGE;
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C0U95> getSceneActions() {
        return this.H0;
    }

    @Override // X.C0U02
    public final Float getScale() {
        return Float.valueOf(this.G);
    }

    public final EditEffectPanelPerfMonitor D0() {
        return (EditEffectPanelPerfMonitor) this.p.getValue(this, L0[10]);
    }

    public final EditStickerAdaptApi E0() {
        return (EditStickerAdaptApi) this.n.getValue(this, L0[8]);
    }

    public final InterfaceC731710SgI F0() {
        return (InterfaceC731710SgI) this.o.getValue(this, L0[9]);
    }

    public final InfiniProgressBarApi I0() {
        return (InfiniProgressBarApi) this.r.getValue(this, L0[12]);
    }

    @Override // X.C0U02
    public final void LJIILL() {
        setState(AFLambdaS375S0000000_18.get$arr$(255));
    }

    @Override // X.C0U02
    public final void LJJIFFI() {
        setState(AFLambdaS375S0000000_18.get$arr$(259));
    }

    public final C0UCH N0() {
        return (C0UCH) this.q.getValue(this, L0[11]);
    }

    public final InfiniTemplateListScene Q0() {
        return (InfiniTemplateListScene) this.Q.getValue();
    }

    public final InterfaceC771440U7v T0() {
        return (InterfaceC771440U7v) this.g.getValue(this, L0[1]);
    }

    @Override // X.C0U02
    public final boolean U() {
        return this.b.isShowing(Q0());
    }

    public final InfiniWindowsPreviewApi U0() {
        return (InfiniWindowsPreviewApi) this.f.getValue(this, L0[0]);
    }

    public final int dc() {
        return ((Number) this.V.getValue()).intValue();
    }

    public final CreationData getCreationData() {
        return (CreationData) this.j.getValue(this, L0[4]);
    }

    public final InterfaceC756950Tfu vd0() {
        return (InterfaceC756950Tfu) this.f13400m.getValue(this, L0[7]);
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onDestroy() {
        super.onDestroy();
        F0().FZ0().LIZ(this.S);
        if (CreationReviewerExtKt.LLLLLJIL(getCreationData())) {
            C0U7M.LIZ();
        }
    }

    public final void B0() {
        D0().LJII.put("time_stamp_fetch_default_list_data_start", String.valueOf(System.currentTimeMillis()));
        Lazy lazy = InfiniNoteTemplateManager.LIZ;
        CreationData creationData = getCreationData();
        String creationId = getCreationData().getEditContextModel().getCreationId();
        if (creationId == null) {
            creationId = C500380Jd3.LIZ();
        }
        InfiniNoteTemplateManager.LIZ(creationData, creationId, new InterfaceC771670U8s() { // from class: X.0U8t
            @Override // X.InterfaceC771670U8s
            public final void onFail() {
            }

            /* JADX WARN: Removed duplicated region for block: B:27:0x0072 A[PHI: r7
              0x0072: PHI (r7v3 com.ss.android.ugc.aweme.sticker.template.GenericTemplate) = 
              (r7v1 com.ss.android.ugc.aweme.sticker.template.GenericTemplate)
              (r7v4 com.ss.android.ugc.aweme.sticker.template.GenericTemplate)
             binds: [B:46:0x00cb, B:26:0x0070] A[DONT_GENERATE, DONT_INLINE]] */
            /* JADX WARN: Removed duplicated region for block: B:31:0x0086  */
            /* JADX WARN: Removed duplicated region for block: B:35:0x009b  */
            /* JADX WARN: Removed duplicated region for block: B:55:0x00c8 A[SYNTHETIC] */
            @Override // X.InterfaceC771670U8s
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void onSuccess(java.util.List<X.C771710U8w> r11) {
                /*
                    r10 = this;
                    r4 = 1
                    if (r11 == 0) goto Ld0
                    boolean r0 = r11.isEmpty()
                    if (r0 != 0) goto Ld0
                    com.ss.android.ugc.aweme.tools.infini.imagetemplate.pixel.InfiniPixelTemplateComponent r8 = r10.LIZ
                    r8.getClass()
                    java.util.ArrayList r7 = new java.util.ArrayList
                    r7.<init>()
                    if (r11 == 0) goto L3f
                    java.util.Iterator r6 = r11.iterator()
                    r5 = 0
                L1a:
                    boolean r0 = r6.hasNext()
                    if (r0 == 0) goto L3f
                    java.lang.Object r0 = r6.next()
                    int r3 = r5 + 1
                    if (r5 >= 0) goto L2b
                    kotlin.collections.CollectionsKt.throwIndexOverflow()
                L2b:
                    X.0U8w r0 = (X.C771710U8w) r0
                    X.0U9H r2 = new X.0U9H
                    java.lang.String r1 = r0.LIZ()
                    java.lang.String r0 = r0.LIZIZ()
                    r2.<init>(r1, r0, r5)
                    r7.add(r2)
                    r5 = r3
                    goto L1a
                L3f:
                    X.0U8x r0 = new X.0U8x
                    r0.<init>(r7)
                    r8.z = r0
                    com.ss.android.ugc.aweme.tools.infini.imagetemplate.pixel.InfiniPixelTemplateComponent r5 = r10.LIZ
                    X.0U7v r0 = r5.T0()
                    X.0SwN r0 = r0.RA()
                    com.ss.android.ugc.aweme.shortvideo.editmodel.SlideGenericTemplateModel r6 = X.C760580Tll.LJIIL(r0)
                    if (r6 == 0) goto Lce
                    com.ss.android.ugc.effectmanager.effect.model.Effect r0 = r6.getEffect()
                    if (r0 == 0) goto Lce
                    boolean r0 = com.ss.android.ugc.aweme.sticker.util.GenericTemplateExtKt.isPixelImageTemplateTypeOfGeneric(r0)
                    if (r0 != r4) goto Lce
                    r0 = 1
                L63:
                    r9 = 0
                    if (r0 == 0) goto Lca
                    com.ss.android.ugc.effectmanager.effect.model.Effect r7 = r6.getEffect()
                    com.ss.android.ugc.aweme.sticker.template.GenericTemplate r7 = (com.ss.android.ugc.aweme.sticker.template.GenericTemplate) r7
                L6c:
                    java.lang.String r8 = r6.getCategoryId()
                    if (r8 != 0) goto L7c
                L72:
                    java.lang.Object r0 = kotlin.collections.CollectionsKt.first(r11)
                    X.0U8w r0 = (X.C771710U8w) r0
                    java.lang.String r8 = r0.LIZ()
                L7c:
                    java.util.Iterator r2 = r11.iterator()
                L80:
                    boolean r0 = r2.hasNext()
                    if (r0 == 0) goto Lc8
                    java.lang.Object r1 = r2.next()
                    r0 = r1
                    X.0U8w r0 = (X.C771710U8w) r0
                    java.lang.String r0 = r0.LIZ()
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r8)
                    if (r0 == 0) goto L80
                L97:
                    X.0U8w r1 = (X.C771710U8w) r1
                    if (r1 == 0) goto L9f
                    java.lang.String r9 = r1.LIZIZ()
                L9f:
                    if (r8 == 0) goto Lc7
                    int r0 = r8.length()
                    if (r0 == 0) goto Lc7
                    kotlin.Lazy r0 = com.ss.android.ugc.aweme.tools.infini.imagetemplate.business.InfiniNoteTemplateManager.LIZ
                    com.ss.android.ugc.aweme.shortvideo.infini.CreationData r1 = r5.getCreationData()
                    com.ss.android.ugc.aweme.shortvideo.infini.CreationData r0 = r5.getCreationData()
                    com.ss.android.ugc.aweme.shortvideo.editmodel.EditContextModel r0 = r0.getEditContextModel()
                    java.lang.String r0 = r0.getCreationId()
                    if (r0 != 0) goto Lbf
                    java.lang.String r0 = X.C500380Jd3.LIZ()
                Lbf:
                    com.ss.android.ugc.aweme.tools.infini.imagetemplate.pixel.InfiniPixelTemplateComponent$fetchTemplateByCateory$1 r4 = new com.ss.android.ugc.aweme.tools.infini.imagetemplate.pixel.InfiniPixelTemplateComponent$fetchTemplateByCateory$1
                    r4.<init>()
                    com.ss.android.ugc.aweme.tools.infini.imagetemplate.business.InfiniNoteTemplateManager.LIZIZ(r1, r8, r9, r0, r4)
                Lc7:
                    return
                Lc8:
                    r1 = r9
                    goto L97
                Lca:
                    r7 = r9
                    if (r6 == 0) goto L72
                    goto L6c
                Lce:
                    r0 = 0
                    goto L63
                Ld0:
                    com.ss.android.ugc.aweme.tools.infini.imagetemplate.pixel.InfiniPixelTemplateComponent r1 = r10.LIZ
                    r1.getClass()
                    r0 = 256(0x100, float:3.59E-43)
                    kotlin.jvm.internal.AFLambdaS375S0000000_18 r0 = kotlin.jvm.internal.AFLambdaS375S0000000_18.get$arr$(r0)
                    kotlin.jvm.internal.AFLambdaS375S0000000_18 r0 = (kotlin.jvm.internal.AFLambdaS375S0000000_18) r0
                    r1.setState(r0)
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C771680U8t.onSuccess(java.util.List):void");
            }
        });
    }

    @Override // X.C0U02
    public final void EO0() {
        Lazy lazy = InfiniNoteTemplateManager.LIZ;
        CreationData creationData = getCreationData();
        String creationId = getCreationData().getEditContextModel().getCreationId();
        if (creationId == null) {
            creationId = C500380Jd3.LIZ();
        }
        InfiniNoteTemplateManager.LIZ(creationData, creationId, new InterfaceC771670U8s() { // from class: X.0U8v
            @Override // X.InterfaceC771670U8s
            public final void onFail() {
            }

            @Override // X.InterfaceC771670U8s
            public final void onSuccess(List<C771710U8w> list) {
                final InfiniPixelTemplateComponent infiniPixelTemplateComponent = this.LIZ;
                infiniPixelTemplateComponent.getClass();
                if (list != null && !list.isEmpty()) {
                    Lazy lazy2 = CreateEnablePrefetchTabNumber.LIZ;
                    if (((Number) lazy2.getValue()).intValue() == 0 && ((Number) CreateEnablePrefetchNumber.LIZ.getValue()).intValue() == 0) {
                        return;
                    }
                    List<C771710U8w> listSubList = list.subList(0, RangesKt___RangesKt.coerceAtLeast(RangesKt___RangesKt.coerceAtMost(((Number) lazy2.getValue()).intValue(), list.size()), 0));
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : listSubList) {
                        if (StringExtKt.isNotNullOrEmpty(((C771710U8w) obj).LIZ())) {
                            arrayList.add(obj);
                        }
                    }
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        final C771710U8w c771710U8w = (C771710U8w) it.next();
                        Lazy lazy3 = InfiniNoteTemplateManager.LIZ;
                        CreationData creationData2 = infiniPixelTemplateComponent.getCreationData();
                        String strLIZ = c771710U8w.LIZ();
                        Intrinsics.checkNotNull(strLIZ);
                        String strLIZIZ = c771710U8w.LIZIZ();
                        String creationId2 = infiniPixelTemplateComponent.getCreationData().getEditContextModel().getCreationId();
                        if (creationId2 == null) {
                            creationId2 = C500380Jd3.LIZ();
                        }
                        InfiniNoteTemplateManager.LIZIZ(creationData2, strLIZ, strLIZIZ, creationId2, new InterfaceC771610U8m() { // from class: X.0U8u
                            @Override // X.InterfaceC771610U8m
                            public final void onFail(ExceptionResult exceptionResult) {
                            }

                            @Override // X.InterfaceC771610U8m
                            public final void onSuccess(List<CKGenericTemplateModel> list2) {
                                int i;
                                if (list2 != null && !list2.isEmpty()) {
                                    int iIntValue = ((Number) CreateEnablePrefetchNumber.LIZ.getValue()).intValue();
                                    List<CKGenericTemplateModel> listSubList2 = list2.subList(0, iIntValue);
                                    InfiniPixelTemplateComponent infiniPixelTemplateComponent2 = infiniPixelTemplateComponent;
                                    if ((listSubList2 instanceof Collection) && listSubList2.isEmpty()) {
                                        i = 0;
                                    } else {
                                        Iterator<T> it2 = listSubList2.iterator();
                                        i = 0;
                                        while (it2.hasNext()) {
                                            if (infiniPixelTemplateComponent2.T0().Z11(new GenericTemplate((CKGenericTemplateModel) it2.next())) && (i = i + 1) < 0) {
                                                CollectionsKt__CollectionsKt.throwCountOverflow();
                                            }
                                        }
                                    }
                                    List<CKGenericTemplateModel> listSubList3 = list2.subList(0, RangesKt___RangesKt.coerceAtLeast(RangesKt___RangesKt.coerceAtMost(iIntValue + i, list2.size()), 0));
                                    InfiniPixelTemplateComponent infiniPixelTemplateComponent3 = infiniPixelTemplateComponent;
                                    C771710U8w c771710U8w2 = c771710U8w;
                                    for (final CKGenericTemplateModel cKGenericTemplateModel : listSubList3) {
                                        NoteMobUtils.LJJJJLL(TemplateStage.START_DOWNLOAD_TEMPLATE, cKGenericTemplateModel.getTemplate_id(), true, 0, false, true, null, 440);
                                        if (infiniPixelTemplateComponent3.T0().Z11(new GenericTemplate(cKGenericTemplateModel))) {
                                            NoteMobUtils.LJJJJLL(TemplateStage.DOWNLOAD_TEMPLATE_FINISH, cKGenericTemplateModel.getTemplate_id(), true, 1, true, true, cKGenericTemplateModel.getTitle(), 288);
                                        } else {
                                            infiniPixelTemplateComponent3.T0().zh1(new C0U9G(c771710U8w2.LIZ(), c771710U8w2.LIZIZ(), false, new GenericTemplate(cKGenericTemplateModel), 0.0f, 0, null, null, 1012), new C0U7W() { // from class: X.0U8y
                                                @Override // X.C0U7W
                                                public final void onProgress(float f) {
                                                }

                                                @Override // X.C0U7W
                                                public final void onSuccess() {
                                                    NoteMobUtils.LJJJJLL(TemplateStage.DOWNLOAD_TEMPLATE_FINISH, cKGenericTemplateModel.getTemplate_id(), true, 0, true, true, cKGenericTemplateModel.getTitle(), 288);
                                                }

                                                @Override // X.C0U7W
                                                public final void onFail(String msg, int i2) {
                                                    Intrinsics.checkNotNullParameter(msg, "msg");
                                                    NoteMobUtils.LJJJJLL(TemplateStage.DOWNLOAD_TEMPLATE_FINISH, cKGenericTemplateModel.getTemplate_id(), true, 0, false, true, cKGenericTemplateModel.getTitle(), 288);
                                                }
                                            }, true);
                                        }
                                    }
                                }
                            }
                        });
                    }
                }
            }
        });
    }

    @Override // X.C0U02
    public final C734810SlI Xr() {
        int iDc;
        float f = this.G;
        if (f == 1.0f) {
            return null;
        }
        float f2 = this.I;
        float f3 = this.H;
        int iLJIILIIL = C706770RhA.LJIILIIL(C2274291DtI.LJ(this));
        int i = this.K;
        if (CreationReviewerExtKt.LLLZ(getCreationData())) {
            iDc = 0;
        } else {
            iDc = dc();
        }
        Pair<Integer, Integer> pairP0 = P0();
        return new C734810SlI(f2, f3, f, iLJIILIIL, i, iDc, (C706770RhA.LIZJ(C2274291DtI.LJ(this)) - pairP0.getFirst().intValue()) - pairP0.getSecond().intValue(), false, 128);
    }

    public final void cancel() {
        final C0U6A c0u6aX0 = X0();
        NoteMobUtils.LIZLLL(getCreationData(), c0u6aX0.LIZ, c0u6aX0.LIZIZ, c0u6aX0.LIZJ, c0u6aX0.LIZLLL, c0u6aX0.LJ);
        T0().aM0();
        if (V0()) {
            Activity activityLJ = C2274291DtI.LJ(this);
            C1DRD c1drd = new C1DRD();
            c1drd.LIZ.LIZIZ = C739390Ssg.LIZJ(R.string.__res_0x7f118aac);
            c1drd.LIZIZ(C739390Ssg.LIZJ(R.string.__res_0x7f111e60), new DialogInterface.OnClickListener() { // from class: com.ss.android.ugc.aweme.tools.infini.imagetemplate.pixel.InfiniPixelTemplateComponent$showConfirmDialog$1$1
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    List listEmptyList;
                    InfiniPixelTemplateComponent.c1(this.a, true, 1);
                    final InfiniPixelTemplateComponent infiniPixelTemplateComponent = this.a;
                    final ALambdaS543S0200000_18 aLambdaS543S0200000_18 = new ALambdaS543S0200000_18(infiniPixelTemplateComponent, c0u6aX0, 73);
                    infiniPixelTemplateComponent.N = true;
                    List<C0U87> list = infiniPixelTemplateComponent.x;
                    if (list == null || (listEmptyList = CollectionsKt___CollectionsKt.toMutableList((Collection) list)) == null) {
                        listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                    }
                    final AtomicInteger atomicInteger = new AtomicInteger(listEmptyList.size());
                    int i2 = 0;
                    for (Object obj : listEmptyList) {
                        int i3 = i2 + 1;
                        if (i2 < 0) {
                            CollectionsKt__CollectionsKt.throwIndexOverflow();
                        }
                        C0U87 c0u87 = (C0U87) obj;
                        final SlideGenericTemplateModel slideGenericTemplateModelLJIIL = C760580Tll.LJIIL(c0u87.LIZ);
                        if (slideGenericTemplateModelLJIIL != null) {
                            if (slideGenericTemplateModelLJIIL.getPreEffect() != null) {
                                infiniPixelTemplateComponent.T0().ee1(c0u87.LIZ, slideGenericTemplateModelLJIIL.getPreEffect(), slideGenericTemplateModelLJIIL.getEffect(), new C0U7V() { // from class: X.0ToD
                                    @Override // X.C0U7V
                                    public final void LIZ(InterfaceC741680SwN interfaceC741680SwN) {
                                        SlideGenericTemplateModel slideGenericTemplateModel = slideGenericTemplateModelLJIIL;
                                        slideGenericTemplateModel.setCategoryId(slideGenericTemplateModel.getPreCategoryId());
                                        SlideGenericTemplateModel slideGenericTemplateModel2 = slideGenericTemplateModelLJIIL;
                                        slideGenericTemplateModel2.setEffect(slideGenericTemplateModel2.getPreEffect());
                                        slideGenericTemplateModelLJIIL.setPreEffect(null);
                                        slideGenericTemplateModelLJIIL.setPreCategoryId(null);
                                        InfiniPixelTemplateComponent.a1(atomicInteger, aLambdaS543S0200000_18);
                                    }

                                    @Override // X.C0U7V
                                    public final void onFail(Integer num, String msg) {
                                        Intrinsics.checkNotNullParameter(msg, "msg");
                                        InfiniPixelTemplateComponent.a1(atomicInteger, aLambdaS543S0200000_18);
                                    }
                                });
                            } else if (slideGenericTemplateModelLJIIL.getEffect() != null) {
                                infiniPixelTemplateComponent.T0().dl(c0u87.LIZ, new C0U7V() { // from class: X.0U69
                                    @Override // X.C0U7V
                                    public final void LIZ(InterfaceC741680SwN interfaceC741680SwN) {
                                        slideGenericTemplateModelLJIIL.setEffect(null);
                                        infiniPixelTemplateComponent.z0(interfaceC741680SwN);
                                        InfiniPixelTemplateComponent.a1(atomicInteger, aLambdaS543S0200000_18);
                                    }

                                    @Override // X.C0U7V
                                    public final void onFail(Integer num, String msg) {
                                        Intrinsics.checkNotNullParameter(msg, "msg");
                                        InfiniPixelTemplateComponent.a1(atomicInteger, aLambdaS543S0200000_18);
                                    }
                                });
                            } else {
                                InfiniPixelTemplateComponent.a1(atomicInteger, aLambdaS543S0200000_18);
                            }
                        } else {
                            InfiniPixelTemplateComponent.a1(atomicInteger, aLambdaS543S0200000_18);
                        }
                        i2 = i3;
                    }
                }
            });
            c1drd.LIZ(C739390Ssg.LIZJ(R.string.__res_0x7f110cca), new ACListenerS251S0200000_18(c0u6aX0, this, 5));
            c1drd.LIZ.LJIIZILJ = false;
            CreativeStyleDialogFactory.LIZ(activityLJ, 1308, c1drd).show();
            return;
        }
        A0();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final int O0() {
        int i;
        int i2;
        InfiniPreviewWindowSizeManager infiniPreviewWindowSizeManager;
        C736570So8 c736570So8;
        C736460Snx c736460Snx;
        if (CreationReviewerExtKt.LLLZ(getCreationData())) {
            float fIntValue = ((InfiniBusinessRootApi) this.i.getValue(this, L0[3])).getRootSize().getSecond().intValue();
            Intrinsics.checkNotNull(U0().f9().getValue());
            float fDc = ((fIntValue - ((C736770SoS) r0).LIZLLL) - this.U) - dc();
            C736560So7 fullScreenHelper = U0().FW0().getFullScreenHelper();
            if (fullScreenHelper != null && (infiniPreviewWindowSizeManager = fullScreenHelper.LIZJ) != null && (c736570So8 = infiniPreviewWindowSizeManager.LIZLLL) != null && (c736460Snx = (C736460Snx) c736570So8.getValue()) != null) {
                i = c736460Snx.LIZLLL;
            } else {
                i = (int) fDc;
            }
            int i3 = (int) (i - fDc);
            C736770SoS c736770SoS = (C736770SoS) U0().f9().getValue();
            if (c736770SoS != null) {
                i2 = c736770SoS.LIZJ;
            } else {
                i2 = 0;
            }
            return i3 + i2;
        }
        return this.U;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Pair<Integer, Integer> P0() {
        float f;
        int iDc;
        float fLJIIIZ = (C706770RhA.LJIIIZ(C2274291DtI.LJ(this)) / 9) * 16;
        float fIntValue = ((InfiniBusinessRootApi) this.i.getValue(this, L0[3])).getRootSize().getSecond().intValue();
        Intrinsics.checkNotNull(U0().f9().getValue());
        float fDc = ((fIntValue - ((C736770SoS) r0).LIZLLL) - this.U) - dc();
        if (fDc > fLJIIIZ) {
            f = 1.0f;
        } else {
            f = fDc / fLJIIIZ;
        }
        float f2 = (fDc - (fLJIIIZ * f)) / 2.0f;
        if (CreationReviewerExtKt.LLLZ(getCreationData())) {
            iDc = 0;
        } else {
            iDc = dc();
        }
        float f3 = iDc + f2;
        float fO0 = f2 + O0();
        C731830SgU c731830SgU = C731830SgU.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getPreviewMargin previewTop=");
        sb.append(f3);
        sb.append(" previewBottom=");
        sb.append(fO0);
        c731830SgU.LIZ(StringBuilderCache.release(sb));
        return TuplesKt.to(Integer.valueOf((int) f3), Integer.valueOf((int) fO0));
    }

    public final boolean V0() {
        Integer numValueOf;
        Integer numValueOf2;
        String template_id;
        String preCategoryId;
        String categoryId;
        String templateId;
        Effect preEffect;
        GenericTemplate genericTemplate;
        CKGenericTemplateModel genericTemplateModel;
        List<C0U87> list = this.y;
        if (list != null) {
            numValueOf = Integer.valueOf(list.size());
        } else {
            numValueOf = null;
        }
        List<C0U87> list2 = this.x;
        if (list2 != null) {
            numValueOf2 = Integer.valueOf(list2.size());
        } else {
            numValueOf2 = null;
        }
        if (!Intrinsics.areEqual(numValueOf, numValueOf2)) {
            return true;
        }
        List<C0U87> list3 = this.x;
        if (list3 == null) {
            return false;
        }
        if (!(list3 instanceof Collection) || !list3.isEmpty()) {
            for (C0U87 c0u87 : list3) {
                SlideGenericTemplateModel slideGenericTemplateModelLJIIL = C760580Tll.LJIIL(c0u87.LIZ);
                if (slideGenericTemplateModelLJIIL != null && (preEffect = slideGenericTemplateModelLJIIL.getPreEffect()) != null && (genericTemplate = GenericTemplateExtKt.toGenericTemplate(preEffect)) != null && (genericTemplateModel = genericTemplate.getGenericTemplateModel()) != null) {
                    template_id = genericTemplateModel.getTemplate_id();
                } else {
                    template_id = null;
                }
                SlideGenericTemplateModel slideGenericTemplateModelLJIIL2 = C760580Tll.LJIIL(c0u87.LIZ);
                if (slideGenericTemplateModelLJIIL2 != null) {
                    preCategoryId = slideGenericTemplateModelLJIIL2.getPreCategoryId();
                } else {
                    preCategoryId = null;
                }
                SlideGenericTemplateModel slideGenericTemplateModelLJIIL3 = C760580Tll.LJIIL(c0u87.LIZ);
                if (slideGenericTemplateModelLJIIL3 != null) {
                    categoryId = slideGenericTemplateModelLJIIL3.getCategoryId();
                } else {
                    categoryId = null;
                }
                SlideGenericTemplateModel slideGenericTemplateModelLJIIL4 = C760580Tll.LJIIL(c0u87.LIZ);
                if (slideGenericTemplateModelLJIIL4 != null) {
                    templateId = slideGenericTemplateModelLJIIL4.getTemplateId();
                } else {
                    templateId = null;
                }
                if (!Intrinsics.areEqual(templateId, template_id) || !Intrinsics.areEqual(preCategoryId, categoryId)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final C0U6A X0() {
        Effect effect;
        GenericTemplate genericTemplate;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        ArrayList arrayList5 = new ArrayList();
        ArrayList arrayList6 = new ArrayList();
        List<C0U87> list = this.x;
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                SlideGenericTemplateModel slideGenericTemplateModelLJIIL = C760580Tll.LJIIL(((C0U87) it.next()).LIZ);
                if (slideGenericTemplateModelLJIIL != null && (effect = slideGenericTemplateModelLJIIL.getEffect()) != null && (genericTemplate = GenericTemplateExtKt.toGenericTemplate(effect)) != null) {
                    boolean zLIZJ = C0U83.LIZJ(genericTemplate);
                    String str = ProfileManager.VERSION;
                    if (zLIZJ) {
                        arrayList5.add(ProfileManager.VERSION);
                    } else {
                        arrayList5.add("0");
                    }
                    CKGenericTemplateModel genericTemplateModel = genericTemplate.getGenericTemplateModel();
                    if (genericTemplateModel != null) {
                        String template_id = genericTemplateModel.getTemplate_id();
                        Intrinsics.checkNotNull(template_id);
                        arrayList.add(template_id);
                        String title = genericTemplateModel.getTitle();
                        Intrinsics.checkNotNull(title);
                        arrayList3.add(title);
                        arrayList4.add("0");
                        if (!C0U81.LIZJ(genericTemplateModel)) {
                            str = "0";
                        }
                        arrayList6.add(str);
                    }
                    String categoryName = slideGenericTemplateModelLJIIL.getCategoryName();
                    if (categoryName != null && categoryName.length() != 0) {
                        String categoryName2 = slideGenericTemplateModelLJIIL.getCategoryName();
                        Intrinsics.checkNotNull(categoryName2);
                        arrayList2.add(categoryName2);
                    }
                }
            }
        }
        return new C0U6A(CollectionsKt___CollectionsKt.joinToString$default(arrayList, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null), CollectionsKt___CollectionsKt.joinToString$default(arrayList2, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null), CollectionsKt___CollectionsKt.joinToString$default(arrayList3, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null), CollectionsKt___CollectionsKt.joinToString$default(arrayList4, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null), CollectionsKt___CollectionsKt.joinToString$default(arrayList5, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void b1() {
        Number numberValueOf;
        Pair<Integer, Integer> pairP0 = P0();
        if (CreationReviewerExtKt.LLLZ(getCreationData())) {
            C736770SoS c736770SoS = (C736770SoS) U0().f9().getValue();
            if (c736770SoS != null) {
                numberValueOf = Integer.valueOf(c736770SoS.LIZJ);
            } else {
                numberValueOf = Float.valueOf(0.0f);
            }
        } else {
            numberValueOf = Integer.valueOf(AVScreenAdaptPresenter.LIZ.LJIILJJIL(null));
        }
        for (InfiniWindow infiniWindow : U0().Ky()) {
            float f = 0.0f;
            boolean z = false;
            Object[] objArr = 0;
            Object[] objArr2 = 0;
            Object[] objArr3 = 0;
            Object[] objArr4 = 0;
            Object[] objArr5 = 0;
            Object[] objArr6 = 0;
            infiniWindow.LJIL(new C767190TwQ(false, pairP0.getFirst().intValue(), pairP0.getSecond().floatValue() - numberValueOf.floatValue(), 0L, null, 0 == true ? 1 : 0, f, 0 == true ? 1 : 0, f, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 262136));
            if (Intrinsics.areEqual(infiniWindow.k, T0().RA())) {
                InterfaceC741680SwN interfaceC741680SwN = infiniWindow.k;
                Pair<Integer, Integer> pairP02 = P0();
                float f2 = 0.0f;
                U0().rL(interfaceC741680SwN, new C767190TwQ(z, pairP02.getFirst().intValue(), pairP02.getSecond().intValue(), 300L, null, objArr6 == true ? 1 : 0, f2, objArr5 == true ? 1 : 0, f2, C767150TwM.LIZ(getCreationData()), true, objArr4 == true ? 1 : 0, objArr3 == true ? 1 : 0, objArr2 == true ? 1 : 0, objArr == true ? 1 : 0, 0 == true ? 1 : 0, 258544), true, null);
            }
            infiniWindow.LJIJJLI();
        }
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(InfiniPixelTemplateComponent.class, "windowPreviewApi", "getWindowPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(InfiniPixelTemplateComponent.class, "tempalteBussinessApi", "getTempalteBussinessApi()Lcom/ss/android/ugc/aweme/tools/infini/imagetemplate/business/TemplateBussinessApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(InfiniPixelTemplateComponent.class, "uiAreaManager", "getUiAreaManager()Lcom/ss/android/ugc/aweme/tools/infini/core/container/UIAreaManagerApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(InfiniPixelTemplateComponent.class, "rootApi", "getRootApi()Lcom/ss/android/ugc/aweme/services/component/InfiniBusinessRootApi;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(InfiniPixelTemplateComponent.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(InfiniPixelTemplateComponent.class, "activityEventApi", "getActivityEventApi()Lcom/ss/android/ugc/aweme/tools/infini/core/eventdispatch/ActivityEventApi;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(InfiniPixelTemplateComponent.class, "gesturesApi", "getGesturesApi()Lcom/ss/android/ugc/aweme/tools/infini/gestures/InfiniGesturesApi;", 0);
        Reflection.property1(propertyReference1Impl7);
        PropertyReference1Impl propertyReference1Impl8 = new PropertyReference1Impl(InfiniPixelTemplateComponent.class, "infProject", "getInfProject()Lcom/ss/android/ugc/aweme/tools/infini/core/InfiniProject;", 0);
        Reflection.property1(propertyReference1Impl8);
        PropertyReference1Impl propertyReference1Impl9 = new PropertyReference1Impl(InfiniPixelTemplateComponent.class, "editStickerApi", "getEditStickerApi()Lcom/ss/android/ugc/gamora/editor/v2/sticker/core/EditStickerAdaptApi;", 0);
        Reflection.property1(propertyReference1Impl9);
        PropertyReference1Impl propertyReference1Impl10 = new PropertyReference1Impl(InfiniPixelTemplateComponent.class, "imageTemplateApi", "getImageTemplateApi()Lcom/ss/android/ugc/aweme/tools/infini/imagetemplate/InfiniImageTemplateApi;", 0);
        Reflection.property1(propertyReference1Impl10);
        PropertyReference1Impl propertyReference1Impl11 = new PropertyReference1Impl(InfiniPixelTemplateComponent.class, "editEffectPanelPerfMonitor", "getEditEffectPanelPerfMonitor()Lcom/ss/android/ugc/gamora/editor/effectsticker/mob/EditEffectPanelPerfMonitor;", 0);
        Reflection.property1(propertyReference1Impl11);
        PropertyReference1Impl propertyReference1Impl12 = new PropertyReference1Impl(InfiniPixelTemplateComponent.class, "infiniThumpApi", "getInfiniThumpApi()Lcom/ss/android/ugc/aweme/tools/infini/thumb/InfiniThumbsApi;", 0);
        Reflection.property1(propertyReference1Impl12);
        PropertyReference1Impl propertyReference1Impl13 = new PropertyReference1Impl(InfiniPixelTemplateComponent.class, "infiniProgressBarApi", "getInfiniProgressBarApi()Lcom/ss/android/ugc/aweme/tools/infini/progressbar/InfiniProgressBarApi;", 0);
        Reflection.property1(propertyReference1Impl13);
        PropertyReference1Impl propertyReference1Impl14 = new PropertyReference1Impl(InfiniPixelTemplateComponent.class, "editSlideSlipBottomStickerApi", "getEditSlideSlipBottomStickerApi()Lcom/ss/android/ugc/gamora/editor/effectsticker/EditSlideSlipBottomStickerApi;", 0);
        Reflection.property1(propertyReference1Impl14);
        PropertyReference1Impl propertyReference1Impl15 = new PropertyReference1Impl(InfiniPixelTemplateComponent.class, "saveDraftApi", "getSaveDraftApi()Lcom/ss/android/ugc/aweme/tools/infini/debugtool/InfiniSaveDraftApi;", 0);
        Reflection.property1(propertyReference1Impl15);
        PropertyReference1Impl propertyReference1Impl16 = new PropertyReference1Impl(InfiniPixelTemplateComponent.class, "templateFirstFrameApi", "getTemplateFirstFrameApi()Lcom/ss/android/ugc/aweme/tools/infini/imagetemplate/business/TemplateFirstFrameApi;", 0);
        Reflection.property1(propertyReference1Impl16);
        L0 = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7, propertyReference1Impl8, propertyReference1Impl9, propertyReference1Impl10, propertyReference1Impl11, propertyReference1Impl12, propertyReference1Impl13, propertyReference1Impl14, propertyReference1Impl15, propertyReference1Impl16};
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void A0() {
        C0UCH c0uchN0;
        InfiniProgressBarApi infiniProgressBarApiI0;
        C0UCH c0uchN02;
        InterfaceC733950Sju interfaceC733950SjuInvoke;
        C736360Snn c736360SnnLJIIIZ;
        List<BaseSticker> list;
        StickerMobParams stickerMobParams;
        StickerMobParams stickerMobParams2;
        StickerContainerServiceImpl stickerContainerServiceImplPE0;
        List<BaseSticker> listLJLLI;
        InterfaceC726790SWc interfaceC726790SWc;
        C0U93 c0u93LIZLLL;
        InterfaceC733950Sju interfaceC733950SjuInvoke2;
        C736360Snn c736360SnnLJIIIZ2;
        List<BaseSticker> list2;
        long j;
        for (InfiniWindow infiniWindow : U0().Ky()) {
            float f = 0.0f;
            float f2 = 0.0f;
            boolean z = false;
            Object[] objArr = 0;
            Object[] objArr2 = 0;
            Object[] objArr3 = 0;
            Object[] objArr4 = 0;
            infiniWindow.LJIL(new C767190TwQ(true, f, f, 0L, null, false, f, 0 == true ? 1 : 0, f, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 262136));
            boolean zLIZ = C767150TwM.LIZ(getCreationData());
            if (Intrinsics.areEqual(infiniWindow.k, T0().RA())) {
                InfiniWindowsPreviewApi infiniWindowsPreviewApiU0 = U0();
                InterfaceC741680SwN interfaceC741680SwN = infiniWindow.k;
                if (C767150TwM.LIZIZ(getCreationData())) {
                    j = 0;
                } else {
                    j = 300;
                }
                boolean z2 = true;
                infiniWindowsPreviewApiU0.rL(interfaceC741680SwN, new C767190TwQ(z2, f2, f2, j, null, z, f2, objArr4 == true ? 1 : 0, f2, zLIZ, objArr3 == true ? 1 : 0, z2, this.f13396J, objArr2 == true ? 1 : 0, objArr == true ? 1 : 0, 0 == true ? 1 : 0, 248304), true, null);
            }
            infiniWindow.LJIJJLI();
        }
        ((InfiniGesturesApi) this.l.getValue(this, L0[6])).Kv(InfiniGesturesApi.GesturesMode.NORMAL);
        Function0<InterfaceC733950Sju> value = E0().ce().getValue();
        if (value != null && (interfaceC733950SjuInvoke2 = value.invoke()) != null && (c736360SnnLJIIIZ2 = interfaceC733950SjuInvoke2.LJIIIZ()) != null && (list2 = c736360SnnLJIIIZ2.LIZLLL.LIZJ) != null) {
            Iterator<BaseSticker> it = list2.iterator();
            while (it.hasNext()) {
                it.next().LJLIIL();
            }
        }
        List<C0U87> list3 = this.x;
        if (list3 != null) {
            Iterator<T> it2 = list3.iterator();
            while (it2.hasNext()) {
                SlideGenericTemplateModel slideGenericTemplateModelLJIIL = C760580Tll.LJIIL(((C0U87) it2.next()).LIZ);
                if (slideGenericTemplateModelLJIIL != null) {
                    slideGenericTemplateModelLJIIL.setPreEffect(null);
                    slideGenericTemplateModelLJIIL.setPreCategoryId(null);
                }
            }
        }
        C731830SgU.LIZJ.LIZ("**[VESDK] hide Pixel Template panel resume edit page**");
        getCreationData().getUiConfigData().setShowImageTemplatePanel(false);
        if (this.b.isAdded(Q0())) {
            this.b.hide(Q0());
            if (!StickerHelpBoxBtnOpt.LIZ()) {
                BaseSticker.I = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, BaseSticker.H, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            }
            InfiniSaveDraftApi infiniSaveDraftApi = (InfiniSaveDraftApi) this.u.getValue(this, L0[14]);
            if (infiniSaveDraftApi != null) {
                infiniSaveDraftApi.xi0(InfiniSaveDraftApi.SaveDraftThrottleModule.IMAGE_TEMPLATE, "hide_panel", new ALambdaS849S0100000_18(this, 712), null, C425660Gfp.LIZ(getCreationData()));
            }
        }
        F0().cancel();
        setState(new ALambdaS902S0100000_18(this, 687));
        C680160QfL c680160QfL = this.h;
        KProperty<?>[] kPropertyArr = L0;
        InterfaceC767530Twy interfaceC767530Twy = (InterfaceC767530Twy) c680160QfL.getValue(this, kPropertyArr[2]);
        if (interfaceC767530Twy != null && (c0u93LIZLLL = C768780Tyz.LIZLLL(interfaceC767530Twy)) != null) {
            c0u93LIZLLL.LJFF(C1373420ljd.LIZ, UIAreaManagerReason.ImageTemplate);
        }
        U0().rV(this.e, false);
        ((InterfaceC429780GmT) this.k.getValue(this, kPropertyArr[5])).zo0().LIZJ((InterfaceC429660GmH) this.T.getValue());
        T0().close();
        C2312821FYf c2312821FYf = this.F;
        if (c2312821FYf != null && (interfaceC726790SWc = (InterfaceC726790SWc) this.f13401t.getValue()) != null) {
            interfaceC726790SWc.LIZ(c2312821FYf);
        }
        this.F = null;
        InterfaceC741680SwN interfaceC741680SwNRA = T0().RA();
        if (interfaceC741680SwNRA != null) {
            interfaceC741680SwNRA.getEditor().LJI().LIZ().LIZJ();
        }
        InterfaceC732660Shp editStickerServiceApi = E0().hf0().getEditStickerServiceApi();
        if (editStickerServiceApi != null && (stickerContainerServiceImplPE0 = editStickerServiceApi.pE0()) != null && (listLJLLI = stickerContainerServiceImplPE0.LJLLI()) != null) {
            for (BaseSticker baseSticker : listLJLLI) {
                if (this.w.contains(Integer.valueOf(baseSticker.LJJLI()))) {
                    baseSticker.LLIIIZ(true);
                }
            }
        }
        Function0<InterfaceC733950Sju> value2 = E0().ce().getValue();
        if (value2 != null && (interfaceC733950SjuInvoke = value2.invoke()) != null && (c736360SnnLJIIIZ = interfaceC733950SjuInvoke.LJIIIZ()) != null && (list = c736360SnnLJIIIZ.LIZLLL.LIZJ) != null) {
            for (BaseSticker baseSticker2 : list) {
                if (this.w.contains(Integer.valueOf(baseSticker2.LJJLI()))) {
                    baseSticker2.LLIIIZ(true);
                }
                if ((baseSticker2 instanceof C733480Sj9) && ((C733480Sj9) baseSticker2).L.LIZIZ.getInPixelTemplate() && (stickerMobParams2 = baseSticker2.i) != null) {
                    stickerMobParams2.setInTemplateListPage(false);
                }
                if ((baseSticker2 instanceof C733600SjL) && ((C733600SjL) baseSticker2).L.LIZIZ.getInPixelTemplate() && (stickerMobParams = baseSticker2.i) != null) {
                    stickerMobParams.setInTemplateListPage(false);
                }
            }
        }
        C0UCH c0uchN03 = N0();
        if (c0uchN03 != null) {
            c0uchN03.Ne();
        }
        if (vd0().LJJIJLIJ().size() > 1 && (c0uchN02 = N0()) != null && !c0uchN02.isShowing()) {
            InfiniProgressBarApi infiniProgressBarApiI02 = I0();
            if (infiniProgressBarApiI02 != null) {
                infiniProgressBarApiI02.show();
                return;
            }
            return;
        }
        if (vd0().LJJIJLIJ().size() != 1 || (c0uchN0 = N0()) == null || c0uchN0.isShowing() || (infiniProgressBarApiI0 = I0()) == null) {
            return;
        }
        infiniProgressBarApiI0.hide();
    }

    @Override // X.C0U02
    public final void sn0(InterfaceC741680SwN interfaceC741680SwN) {
        if (interfaceC741680SwN == null) {
            return;
        }
        new InfiniProductPackCoverTask(C2274291DtI.LJ(this), vd0(), interfaceC741680SwN, new ALambdaS543S0200000_18(this, interfaceC741680SwN, 74)).LIZ();
    }

    public final void s0(InterfaceC741680SwN interfaceC741680SwN) {
        if (interfaceC741680SwN == null) {
            return;
        }
        interfaceC741680SwN.getEditor().LJI().LIZ().LIZLLL();
        LiveData<C714730Ru0> liveDataLIZIZ = interfaceC741680SwN.getEditor().LJI().LIZ().LIZIZ(17);
        if (liveDataLIZIZ != null) {
            liveDataLIZIZ.observe(this, new C2282908qG(new ALambdaS491S0200000_18(this, interfaceC741680SwN, 238)));
        }
    }

    public final void t0(InterfaceC741680SwN interfaceC741680SwN) {
        C0SPT c0spt;
        if (this.F == null) {
            E0().hf0().waitWhenReady(InterfaceC732660Shp.class, new ALambdaS902S0100000_18(this, 682));
        }
        C2312821FYf c2312821FYf = this.F;
        if (c2312821FYf != null && (c0spt = (C0SPT) this.f13401t.getValue()) != null) {
            c0spt.LIZLLL(interfaceC741680SwN.getData().getUuid(), c2312821FYf);
        }
    }

    public final void z0(InterfaceC741680SwN interfaceC741680SwN) {
        SlideGenericTemplateModel slideGenericTemplateModelLJIIL;
        int i;
        C0U87 c0u87;
        List<C0U87> list;
        if (C760580Tll.LJII(interfaceC741680SwN)) {
            List<C0U87> list2 = this.x;
            if (list2 != null && list2.size() == 1) {
                sn0(interfaceC741680SwN);
            } else {
                List<C0U87> list3 = this.x;
                Intrinsics.checkNotNull(list3);
                Iterator<C0U87> it = list3.iterator();
                int i2 = 0;
                while (true) {
                    i = -1;
                    if (it.hasNext()) {
                        if (Intrinsics.areEqual(it.next().LIZ, interfaceC741680SwN)) {
                            break;
                        } else {
                            i2++;
                        }
                    } else {
                        i2 = -1;
                        break;
                    }
                }
                List<C0U87> list4 = this.x;
                Intrinsics.checkNotNull(list4);
                if (i2 != list4.size() - 1) {
                    i = i2;
                }
                List<C0U87> list5 = this.x;
                if (list5 != null) {
                    c0u87 = (C0U87) CollectionsKt___CollectionsKt.getOrNull(list5, i + 1);
                } else {
                    c0u87 = null;
                }
                List<C0U87> list6 = this.x;
                if (list6 != null) {
                    Iterator<T> it2 = list6.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            break;
                        }
                        Object next = it2.next();
                        if (Intrinsics.areEqual(((C0U87) next).LIZ, interfaceC741680SwN)) {
                            if (next != null && (list = this.x) != null) {
                                list.remove(next);
                            }
                        }
                    }
                }
                setState(new ALambdaS902S0100000_18(this, 685));
                if (c0u87 != null) {
                    c0u87.LIZIZ = true;
                    T0().hq(c0u87.LIZ, false);
                }
            }
        }
        if (interfaceC741680SwN != null && (slideGenericTemplateModelLJIIL = C760580Tll.LJIIL(interfaceC741680SwN)) != null) {
            slideGenericTemplateModelLJIIL.setCategoryId(null);
            slideGenericTemplateModelLJIIL.setCategoryName(null);
            slideGenericTemplateModelLJIIL.setLastSelectCategoryId(null);
            slideGenericTemplateModelLJIIL.setLastSelectCategoryName(null);
            slideGenericTemplateModelLJIIL.setLastSelectTemplateId(null);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C0U02
    public final void jl0(C729760Sd9 mobParams) throws Resources.NotFoundException {
        ViewGroup.LayoutParams layoutParams;
        float fDip2Px;
        boolean z;
        InterfaceC733950Sju interfaceC733950SjuInvoke;
        C736360Snn c736360SnnLJIIIZ;
        List<BaseSticker> list;
        StickerMobParams stickerMobParams;
        StickerMobParams stickerMobParams2;
        StickerContainerServiceImpl stickerContainerServiceImplPE0;
        List<BaseSticker> listLJLLI;
        SlideGenericTemplateModel slideGenericTemplateModel;
        String templateId;
        C694510R5y c694510R5yQh0;
        C0U93 c0u93LIZLLL;
        Intrinsics.checkNotNullParameter(mobParams, "mobParams");
        this.E = Long.valueOf(mobParams.LIZ);
        C0UCH c0uchN0 = N0();
        if (c0uchN0 != null) {
            c0uchN0.Qg1(false);
        }
        C680160QfL c680160QfL = this.h;
        KProperty<?>[] kPropertyArr = L0;
        InterfaceC767530Twy interfaceC767530Twy = (InterfaceC767530Twy) c680160QfL.getValue(this, kPropertyArr[2]);
        if (interfaceC767530Twy != null && (c0u93LIZLLL = C768780Tyz.LIZLLL(interfaceC767530Twy)) != null) {
            c0u93LIZLLL.LJFF(C1373290ljQ.LIZ, UIAreaManagerReason.ImageTemplate);
        }
        U0().Q10().LIZ(this.W);
        U0().Q10().observe(this, this.W);
        F0().FZ0().LIZ(this.S);
        F0().FZ0().observe(this, this.S);
        C0U89 c0u89 = (C0U89) this.v.getValue(this, kPropertyArr[15]);
        if (c0u89 != null && (c694510R5yQh0 = c0u89.qh0()) != null) {
            c694510R5yQh0.observe(this, new AObjectS288S0100000_18(this, 116));
        }
        View viewFindViewById = this.b.findViewById(this.a);
        List<C0U87> mutableList = null;
        if (viewFindViewById != null) {
            layoutParams = viewFindViewById.getLayoutParams();
        } else {
            layoutParams = null;
        }
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        T value = U0().f9().getValue();
        Intrinsics.checkNotNull(value);
        ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = ((C736770SoS) value).LIZLLL;
        U0().rV(this.e, true);
        ((InterfaceC429780GmT) this.k.getValue(this, kPropertyArr[5])).zo0().LIZIZ((InterfaceC429660GmH) this.T.getValue());
        T0().open();
        s0(T0().RA());
        float dimension = C2274291DtI.LJFF(this).getResources().getDimension(R.dimen.__res_0x7f070aa7);
        if (!CreationReviewerExtKt.LLLLLJIL(getCreationData()) && !((Boolean) NoteUseMultiSlotPixelImageTemplate.LIZ.getValue()).booleanValue()) {
            fDip2Px = UIUtils.dip2Px(C2274291DtI.LJFF(this), 81.0f);
        } else {
            fDip2Px = UIUtils.dip2Px(C2274291DtI.LJFF(this), 143.0f);
        }
        this.U = ((int) fDip2Px) + ((int) dimension);
        b1();
        ((InfiniGesturesApi) this.l.getValue(this, kPropertyArr[6])).Kv(InfiniGesturesApi.GesturesMode.STICKER_ONLY);
        List<InterfaceC741680SwN> listLJJIJLIJ = vd0().LJJIJLIJ();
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
            arrayList.add(new C0U87(interfaceC741680SwN, Intrinsics.areEqual(interfaceC741680SwN, T0().RA())));
        }
        List<C0U87> mutableList2 = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList);
        this.x = mutableList2;
        if (mutableList2 != null) {
            mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) mutableList2);
        }
        this.y = mutableList;
        this.N = false;
        List<InterfaceC741680SwN> listLJJIJLIJ2 = vd0().LJJIJLIJ();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : listLJJIJLIJ2) {
            if (!C760580Tll.LJII((InterfaceC741680SwN) obj)) {
                arrayList2.add(obj);
            }
        }
        if (arrayList2.size() > 1) {
            z = true;
        } else {
            z = false;
        }
        setState(new ALambdaS88S0110000_18(this, z, 29));
        if (!StickerHelpBoxBtnOpt.LIZ()) {
            int i = BaseSticker.H;
            BaseSticker.I = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 32, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        }
        getCreationData().getUiConfigData().setShowImageTemplatePanel(true);
        if (!this.b.isAdded(Q0())) {
            this.b.add(this.a, Q0(), this.d);
        } else if (!this.b.isShowing(Q0())) {
            this.b.show(Q0());
        }
        InfiniSaveDraftApi infiniSaveDraftApi = (InfiniSaveDraftApi) this.u.getValue(this, L0[14]);
        if (infiniSaveDraftApi != null) {
            infiniSaveDraftApi.xi0(InfiniSaveDraftApi.SaveDraftThrottleModule.IMAGE_TEMPLATE, "show_panel", new ALambdaS849S0100000_18(this, 718), null, C425660Gfp.LIZ(getCreationData()));
        }
        D0().LJIIJ(System.currentTimeMillis(), "", this.L);
        if (this.L) {
            this.L = false;
        }
        setState(new ALambdaS902S0100000_18(this, 690));
        setState(AFLambdaS375S0000000_18.get$arr$(258));
        B0();
        t0(T0().RA());
        InterfaceC732660Shp editStickerServiceApi = E0().hf0().getEditStickerServiceApi();
        if (editStickerServiceApi != null && (stickerContainerServiceImplPE0 = editStickerServiceApi.pE0()) != null && (listLJLLI = stickerContainerServiceImplPE0.LJLLI()) != null) {
            for (BaseSticker baseSticker : listLJLLI) {
                if (this.w.contains(Integer.valueOf(baseSticker.LJJLI()))) {
                    baseSticker.LLIIIZ(false);
                }
            }
        }
        Function0<InterfaceC733950Sju> value2 = E0().ce().getValue();
        if (value2 != null && (interfaceC733950SjuInvoke = value2.invoke()) != null && (c736360SnnLJIIIZ = interfaceC733950SjuInvoke.LJIIIZ()) != null && (list = c736360SnnLJIIIZ.LIZLLL.LIZJ) != null) {
            for (BaseSticker baseSticker2 : list) {
                if (this.w.contains(Integer.valueOf(baseSticker2.LJJLI()))) {
                    baseSticker2.LLIIIZ(false);
                }
                if ((baseSticker2 instanceof C733480Sj9) && ((C733480Sj9) baseSticker2).L.LIZIZ.getInPixelTemplate() && (stickerMobParams2 = baseSticker2.i) != null) {
                    stickerMobParams2.setInTemplateListPage(true);
                }
                if ((baseSticker2 instanceof C733600SjL) && ((C733600SjL) baseSticker2).L.LIZIZ.getInPixelTemplate() && (stickerMobParams = baseSticker2.i) != null) {
                    stickerMobParams.setInTemplateListPage(true);
                }
            }
        }
    }

    public static final void a1(AtomicInteger atomicInteger, Function0<Unit> function0) {
        if (atomicInteger.decrementAndGet() == 0) {
            ThreadExtensionKt.LIZLLL(500L, new ALambdaS849S0100000_18(function0, (Function0<Unit>) 715));
        }
    }

    @Override // X.C0U02
    public final void Ge(GenericTemplate genericTemplate, InterfaceC741680SwN interfaceC741680SwN) {
        String strLIZIZ;
        String strLIZJ;
        Intrinsics.checkNotNullParameter(genericTemplate, "genericTemplate");
        if (interfaceC741680SwN != null) {
            strLIZIZ = C760580Tll.LIZIZ(interfaceC741680SwN);
            strLIZJ = C760580Tll.LIZJ(interfaceC741680SwN);
        } else {
            strLIZIZ = null;
            strLIZJ = null;
        }
        Pair<Integer, Integer> pairU0 = u0(strLIZIZ, strLIZJ, true);
        InfiniTemplateListScene infiniTemplateListSceneQ0 = Q0();
        int iIntValue = pairU0.getSecond().intValue();
        if (iIntValue >= 0) {
            C772210UAu c772210UAu = infiniTemplateListSceneQ0.f13404t;
            if (c772210UAu != null) {
                c772210UAu.notifyItemChanged(iIntValue);
            }
        } else {
            infiniTemplateListSceneQ0.getClass();
        }
        setState(new ALambdaS902S0100000_18(pairU0, (Pair<? extends AbstractC2401761ItP, Boolean>) 684));
        if (interfaceC741680SwN != null) {
            SlideGenericTemplateModel slideGenericTemplateModelLJIIL = C760580Tll.LJIIL(interfaceC741680SwN);
            if (slideGenericTemplateModelLJIIL != null) {
                slideGenericTemplateModelLJIIL.setLastSelectCategoryId(null);
                slideGenericTemplateModelLJIIL.setLastSelectCategoryName(null);
                slideGenericTemplateModelLJIIL.setLastSelectTemplateId(null);
                slideGenericTemplateModelLJIIL.setCategoryId(null);
                slideGenericTemplateModelLJIIL.setCategoryName(null);
            }
            InfiniEditEffectData editPageEffectData = interfaceC741680SwN.getData().getEditPageEffectData();
            if (editPageEffectData != null) {
                editPageEffectData.setPreprocessingImageTemplate(null);
            }
            InfiniEditEffectData editPageEffectData2 = interfaceC741680SwN.getData().getEditPageEffectData();
            if (editPageEffectData2 != null) {
                editPageEffectData2.setDownloadingImageTemplate(null);
            }
        }
    }

    public final void Z0(final C0U9H c0u9h, final SlideGenericTemplateModel slideGenericTemplateModel) {
        final String str = c0u9h.LIZ;
        List<C0U9G> list = c0u9h.LIZJ;
        if (list != null && !list.isEmpty()) {
            setState(new ALambdaS902S0100000_18(c0u9h, 688));
            return;
        }
        if (str != null && str.length() != 0) {
            List<C0U9G> list2 = c0u9h.LIZJ;
            if (list2 == null || list2.isEmpty()) {
                Lazy lazy = InfiniNoteTemplateManager.LIZ;
                CreationData creationData = getCreationData();
                String str2 = c0u9h.LIZIZ;
                String creationId = getCreationData().getEditContextModel().getCreationId();
                if (creationId == null) {
                    creationId = C500380Jd3.LIZ();
                }
                InfiniNoteTemplateManager.LIZIZ(creationData, str, str2, creationId, new InterfaceC771610U8m() { // from class: com.ss.android.ugc.aweme.tools.infini.imagetemplate.pixel.InfiniPixelTemplateComponent$requestTemplateListWithKey$2
                    @Override // X.InterfaceC771610U8m
                    public final void onFail(ExceptionResult exceptionResult) {
                        C1G59.LJI(C761940Tnx.LIZIZ, exceptionResult.getMsg());
                        this.setState(new ALambdaS902S0100000_18(c0u9h, 689));
                    }

                    /* JADX WARN: Removed duplicated region for block: B:33:0x008f  */
                    @Override // X.InterfaceC771610U8m
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final void onSuccess(java.util.List<com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateModel> r23) {
                        /*
                            r22 = this;
                            kotlin.jvm.internal.Ref$IntRef r5 = new kotlin.jvm.internal.Ref$IntRef
                            r5.<init>()
                            r0 = -1
                            r5.element = r0
                            r3 = 1
                            r2 = r23
                            r1 = r22
                            if (r2 == 0) goto L71
                            com.ss.android.ugc.aweme.shortvideo.editmodel.SlideGenericTemplateModel r7 = r2
                            X.0U9H r6 = r1
                            java.lang.String r13 = r4
                            java.util.ArrayList r4 = new java.util.ArrayList
                            r0 = 10
                            int r0 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r2, r0)
                            r4.<init>(r0)
                            java.util.Iterator r11 = r2.iterator()
                            r2 = 0
                        L25:
                            boolean r0 = r11.hasNext()
                            if (r0 == 0) goto L73
                            java.lang.Object r10 = r11.next()
                            int r9 = r2 + 1
                            if (r2 >= 0) goto L36
                            kotlin.collections.CollectionsKt.throwIndexOverflow()
                        L36:
                            com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateModel r10 = (com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateModel) r10
                            java.lang.String r8 = r10.getTemplate_id()
                            if (r7 == 0) goto L6f
                            java.lang.String r0 = r7.getTemplateId()
                        L42:
                            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r8, r0)
                            if (r0 == 0) goto L6d
                            r5.element = r2
                            r15 = 1
                        L4b:
                            java.lang.String r14 = r6.LIZIZ
                            com.ss.android.ugc.aweme.sticker.template.GenericTemplate r0 = new com.ss.android.ugc.aweme.sticker.template.GenericTemplate
                            r0.<init>(r10)
                            if (r15 == 0) goto L6a
                            r17 = 1120403456(0x42c80000, float:100.0)
                        L56:
                            X.0U9G r12 = new X.0U9G
                            r19 = 0
                            r21 = 960(0x3c0, float:1.345E-42)
                            r18 = r2
                            r20 = r19
                            r16 = r0
                            r12.<init>(r13, r14, r15, r16, r17, r18, r19, r20, r21)
                            r4.add(r12)
                            r2 = r9
                            goto L25
                        L6a:
                            r17 = 0
                            goto L56
                        L6d:
                            r15 = 0
                            goto L4b
                        L6f:
                            r0 = 0
                            goto L42
                        L71:
                            r2 = 0
                            goto L77
                        L73:
                            java.util.List r2 = kotlin.collections.CollectionsKt.toMutableList(r4)
                        L77:
                            X.0U9H r0 = r1
                            r0.LIZJ = r2
                            int r0 = r5.element
                            if (r0 < 0) goto L8f
                            com.ss.android.ugc.aweme.shortvideo.editmodel.SlideGenericTemplateModel r0 = r2
                            if (r0 == 0) goto L9e
                            com.ss.android.ugc.effectmanager.effect.model.Effect r0 = r0.getEffect()
                            if (r0 == 0) goto L9e
                            boolean r0 = X.C0U83.LJFF(r0)
                            if (r0 != r3) goto L9e
                        L8f:
                            r4 = 0
                        L90:
                            com.ss.android.ugc.aweme.tools.infini.imagetemplate.pixel.InfiniPixelTemplateComponent r3 = r3
                            kotlin.jvm.internal.ALambdaS46S0210000_18 r2 = new kotlin.jvm.internal.ALambdaS46S0210000_18
                            X.0U9H r1 = r1
                            r0 = 6
                            r2.<init>(r1, r5, r4, r0)
                            r3.setState(r2)
                            return
                        L9e:
                            com.ss.android.ugc.aweme.shortvideo.editmodel.SlideGenericTemplateModel r0 = r2
                            if (r0 == 0) goto Lae
                            com.ss.android.ugc.effectmanager.effect.model.Effect r0 = r0.getEffect()
                        La6:
                            boolean r0 = X.C0U81.LIZLLL(r0)
                            if (r0 != 0) goto L8f
                            r4 = 1
                            goto L90
                        Lae:
                            r0 = 0
                            goto La6
                        */
                        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.imagetemplate.pixel.InfiniPixelTemplateComponent$requestTemplateListWithKey$2.onSuccess(java.util.List):void");
                    }
                });
            }
        }
    }

    public InfiniPixelTemplateComponent(ObjectContainer diContainer, AbstractC2274651Dts parentScene) {
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = R.id.te4;
        this.b = parentScene;
        this.c = diContainer;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UIStateComponent#");
        sb.append(InfiniPixelTemplateComponent.class.getName());
        sb.append('#');
        sb.append(UUID.randomUUID());
        this.d = StringBuilderCache.release(sb);
        this.e = "INFINI_TEMPLATE_FOCUS";
        this.f = C680170QfM.LIZ(diContainer, InfiniWindowsPreviewApi.class);
        this.g = C680170QfM.LIZ(diContainer, InterfaceC771440U7v.class);
        this.h = C680170QfM.LIZIZ(diContainer, InterfaceC767530Twy.class);
        this.i = C680170QfM.LIZ(diContainer, InfiniBusinessRootApi.class);
        this.j = C680170QfM.LIZ(diContainer, CreationData.class);
        this.k = C680170QfM.LIZ(diContainer, InterfaceC429780GmT.class);
        this.l = C680170QfM.LIZ(diContainer, InfiniGesturesApi.class);
        this.f13400m = C680170QfM.LIZ(diContainer, InterfaceC756950Tfu.class);
        this.n = C680170QfM.LIZ(diContainer, EditStickerAdaptApi.class);
        this.o = C680170QfM.LIZ(diContainer, InterfaceC731710SgI.class);
        this.p = C680170QfM.LIZ(diContainer, EditEffectPanelPerfMonitor.class);
        this.q = C680170QfM.LIZIZ(diContainer, C0UCH.class);
        this.r = C680170QfM.LIZIZ(diContainer, InfiniProgressBarApi.class);
        this.s = C680170QfM.LIZIZ(diContainer, EditSlideSlipBottomStickerApi.class);
        this.f13401t = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 711));
        this.u = C680170QfM.LIZIZ(diContainer, InfiniSaveDraftApi.class);
        this.v = C680170QfM.LIZIZ(diContainer, C0U89.class);
        this.w = CollectionsKt__CollectionsJVMKt.listOf(24);
        this.C = "InfiniPixelTemplateComponent";
        this.G = 1.0f;
        this.L = true;
        this.Q = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 716));
        this.R = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 714));
        this.S = new AObjectS288S0100000_18(this, 118);
        this.T = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 713));
        this.V = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 1046));
        this.W = new AObjectS288S0100000_18(this, 117);
        this.f13398X = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 719));
        this.f13399Y = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, OpenOptimizeTakePhotoMaxW.OPTION_W));
        this.Z = AFLambdaS316S0000000_18.get$arr$(638);
        this.H0 = new ALambdaS849S0100000_18(this, 717);
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00a7 A[PHI: r1
      0x00a7: PHI (r1v11 X.0U9H) = (r1v8 X.0U9H), (r1v15 X.0U9H) binds: [B:56:0x00a6, B:40:0x0065] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void W0(com.ss.android.ugc.effectmanager.effect.model.Effect r14, java.lang.String r15) {
        /*
            Method dump skipped, instructions count: 358
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.imagetemplate.pixel.InfiniPixelTemplateComponent.W0(com.ss.android.ugc.effectmanager.effect.model.Effect, java.lang.String):void");
    }

    public static void c1(InfiniPixelTemplateComponent infiniPixelTemplateComponent, boolean z, int i) {
        String string;
        if ((i & 2) != 0) {
            z = false;
        }
        if (infiniPixelTemplateComponent.M == null) {
            if (z) {
                string = "";
            } else {
                string = C2274291DtI.LJ(infiniPixelTemplateComponent).getString(R.string.__res_0x7f114e4a);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            }
            Activity activityLJ = C2274291DtI.LJ(infiniPixelTemplateComponent);
            CreativeStyleProgressBuilder creativeStyleProgressBuilder = new CreativeStyleProgressBuilder();
            creativeStyleProgressBuilder.LIZ.LIZJ = string;
            creativeStyleProgressBuilder.LIZ(CreativeStyleProgressBuilder.CancelType.GONE);
            creativeStyleProgressBuilder.LIZ.LJII = new ACListenerS42S0100000_4(infiniPixelTemplateComponent, 572);
            infiniPixelTemplateComponent.M = CreativeStyleProgressFactory.LIZ(activityLJ, 1606, creativeStyleProgressBuilder);
        }
        InterfaceC679930Qey interfaceC679930Qey = infiniPixelTemplateComponent.M;
        if (interfaceC679930Qey != null) {
            interfaceC679930Qey.show();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final kotlin.Pair<java.lang.Integer, java.lang.Integer> u0(java.lang.String r8, java.lang.String r9, boolean r10) {
        /*
            r7 = this;
            X.0U8x r0 = r7.z
            r6 = 0
            if (r0 == 0) goto L26
            java.util.List<X.0U9H> r0 = r0.LIZ
            if (r0 == 0) goto L26
            java.util.Iterator r2 = r0.iterator()
        Ld:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L8e
            java.lang.Object r1 = r2.next()
            r0 = r1
            X.0U9H r0 = (X.C0U9H) r0
            java.lang.String r0 = r0.LIZ
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r8)
            if (r0 == 0) goto Ld
        L22:
            X.0U9H r1 = (X.C0U9H) r1
            if (r1 != 0) goto L34
        L26:
            X.0U8x r0 = r7.z
            if (r0 == 0) goto L8c
            java.util.List<X.0U9H> r0 = r0.LIZ
            if (r0 == 0) goto L8c
            java.lang.Object r1 = kotlin.collections.CollectionsKt.first(r0)
            X.0U9H r1 = (X.C0U9H) r1
        L34:
            r5 = -1
            if (r1 == 0) goto L90
            X.0U8x r0 = r7.z
            if (r0 == 0) goto L8a
            java.util.List<X.0U9H> r0 = r0.LIZ
            if (r0 == 0) goto L8a
            int r4 = r0.indexOf(r1)
        L43:
            java.util.List<X.0U9G> r0 = r1.LIZJ
            if (r0 == 0) goto L77
            java.util.Iterator r3 = r0.iterator()
            r2 = 0
        L4c:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L77
            java.lang.Object r1 = r3.next()
            X.0U9G r1 = (X.C0U9G) r1
            com.ss.android.ugc.effectmanager.effect.model.Effect r0 = r1.LIZLLL
            if (r0 == 0) goto L88
            com.ss.android.ugc.aweme.sticker.template.GenericTemplate r0 = com.ss.android.ugc.aweme.sticker.util.GenericTemplateExtKt.toGenericTemplate(r0)
            if (r0 == 0) goto L88
            com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateModel r0 = r0.getGenericTemplateModel()
            if (r0 == 0) goto L88
            java.lang.String r0 = r0.getTemplate_id()
        L6c:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r9)
            if (r0 == 0) goto L85
            r0 = r10 ^ 1
            r1.LIZJ = r0
            r5 = r2
        L77:
            kotlin.Pair r2 = new kotlin.Pair
            java.lang.Integer r1 = java.lang.Integer.valueOf(r4)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r5)
            r2.<init>(r1, r0)
            return r2
        L85:
            int r2 = r2 + 1
            goto L4c
        L88:
            r0 = r6
            goto L6c
        L8a:
            r4 = -1
            goto L43
        L8c:
            r1 = r6
            goto L34
        L8e:
            r1 = r6
            goto L22
        L90:
            kotlin.Pair r2 = new kotlin.Pair
            java.lang.Integer r1 = java.lang.Integer.valueOf(r5)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r5)
            r2.<init>(r1, r0)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.imagetemplate.pixel.InfiniPixelTemplateComponent.u0(java.lang.String, java.lang.String, boolean):kotlin.Pair");
    }

    /* JADX WARN: Removed duplicated region for block: B:73:0x018a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void x0(X.C0U87 r19, boolean r20, X.InterfaceC741680SwN r21) {
        /*
            Method dump skipped, instructions count: 554
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.imagetemplate.pixel.InfiniPixelTemplateComponent.x0(X.0U87, boolean, X.0SwN):void");
    }
}
