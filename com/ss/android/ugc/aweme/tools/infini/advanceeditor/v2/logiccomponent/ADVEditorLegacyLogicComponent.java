package com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.logiccomponent;

import X.AbstractC694000R3z;
import X.C014V;
import X.C0CZA;
import X.C0GNE;
import X.C0R40;
import X.C0S73;
import X.C0S7W;
import X.C0SG4;
import X.C0SLP;
import X.C0SLS;
import X.C0SM0;
import X.C0SM1;
import X.C0SM6;
import X.C0SM7;
import X.C0SM9;
import X.C0SMD;
import X.C0SMM;
import X.C0SN4;
import X.C0SN5;
import X.C0SNI;
import X.C0SOB;
import X.C0SPE;
import X.C0SPH;
import X.C0TXP;
import X.C0U8H;
import X.C1879590yu2;
import X.C1G59;
import X.C2311121FRr;
import X.C2325508x8;
import X.C501510Jes;
import X.C505120Jkh;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C692300Qyv;
import X.C701690RXo;
import X.C709860Rm9;
import X.C712030Rpe;
import X.C712140Rpp;
import X.C718060RzN;
import X.C721230SAs;
import X.C721520SBv;
import X.C722850SGy;
import X.C722920SHf;
import X.C723950SLe;
import X.C724030SLm;
import X.C724080SLr;
import X.C724550SNm;
import X.C724940SOz;
import X.C730180Sdp;
import X.InterfaceC1369110lcg;
import X.InterfaceC1882870yzK;
import X.InterfaceC383470Ety;
import X.InterfaceC429680GmJ;
import X.InterfaceC429780GmT;
import X.InterfaceC680210QfQ;
import X.InterfaceC723850SKu;
import X.InterfaceC724060SLp;
import X.InterfaceC725620SRp;
import X.InterfaceC732090Sgu;
import X.InterfaceC741680SwN;
import X.InterfaceC744940T3x;
import X.InterfaceC756950Tfu;
import android.content.Intent;
import android.os.SystemClock;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelStore;
import com.bytedance.als.LogicComponent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.nle.editor_jni.NLEEditorListener;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLENode;
import com.bytedance.ies.nle.editor_jni.NLESegmentAudio;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.ies.nle.editor_jni.NLETrackType;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.davinci.mob.AdvancedEditMobHelperKt;
import com.ss.android.ugc.aweme.davinci.mob.AdvancedMobEventService;
import com.ss.android.ugc.aweme.davinci.stickpoint.AdvancedStickPointNLEHandler;
import com.ss.android.ugc.aweme.draft.DraftMonitorLog;
import com.ss.android.ugc.aweme.editframe.btc.EditByteBenchHelper;
import com.ss.android.ugc.aweme.effectplatform.EffectPlatformExtension;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.services.composer.editor.ClipComposer;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.edit.multiedit.data.MultiEditVideoStatusRecordData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniClipOriginalData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackDataKt;
import com.ss.android.ugc.aweme.shortvideo.performance.mgr.AVPerformanceMonitor;
import com.ss.android.ugc.aweme.shortvideo.ui.TimeSpeedModelExtension;
import com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.uicomponents.ADVEditorBottomBarComponentV2;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.audio.AudioParams;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.sticker.bean.BaseStickerParams;
import com.ss.android.ugc.aweme.tools.infini.core.undo.UndoRedoApi;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.aweme.tools.infini.debugtool.InfiniSaveDraftApi;
import com.ss.android.ugc.aweme.tools.infini.effect.slide.InfiniSlideSlipBottomStickerComponent;
import com.ss.android.ugc.aweme.tools.infini.filter.InfiniFilterApi;
import com.ss.android.ugc.aweme.tools.infini.music.edit.panel.InfiniMusicPanelComponentApi;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import com.ss.ugc.android.editor.components.base.EditorPlayground;
import com.ss.ugc.android.editor.core.NLEEditorContext;
import com.ss.ugc.android.editor.track.TrackPanel;
import com.ss.ugc.aweme.creative.AdvanceEditorModel;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.subjects.BehaviorSubject;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS362S0000000_9;
import kotlin.jvm.internal.AFLambdaS373S0000000_17;
import kotlin.jvm.internal.ALambdaS490S0200000_17;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes10.dex */
public final class ADVEditorLegacyLogicComponent extends LogicComponent<ADVEditorLegacyApi> implements InterfaceC1882870yzK, InterfaceC429680GmJ, ADVEditorLegacyApi, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] b1;
    public InterfaceC744940T3x A;
    public final ArrayList<AVMusic> B;
    public boolean C;
    public int D;
    public String E;
    public String F;
    public AdvancedStickPointNLEHandler G;
    public final Lazy H;
    public final BehaviorSubject<Unit> H0;
    public TrackPanel I;

    /* renamed from: J, reason: collision with root package name */
    public C0SNI f13143J;
    public C0SN4 K;
    public WeakReference<FrameLayout> L;
    public final ViewModelStore L0;
    public boolean M;
    public NLEModel N;

    /* renamed from: O, reason: collision with root package name */
    public AdvanceEditorModel f13144O;
    public long P;
    public final ADVEditorLegacyLogicComponent$operationListener$1 P0;
    public EditorPlayground Q;
    public final C709860Rm9 R;
    public final Lazy S;
    public TextView T;
    public boolean U;
    public final Lazy V;
    public C724030SLm V0;
    public final BehaviorSubject<Unit> W;

    /* renamed from: X, reason: collision with root package name */
    public final BehaviorSubject<Unit> f13145X;

    /* renamed from: Y, reason: collision with root package name */
    public final BehaviorSubject<Unit> f13146Y;
    public final BehaviorSubject<Unit> Z;
    public final ObjectContainer a;
    public final C692300Qyv<Boolean> b;
    public final C692300Qyv<Boolean> c;
    public final C692300Qyv<Boolean> d;
    public final C680150QfK e;
    public final C680150QfK f;
    public final C680150QfK g;
    public final C680150QfK h;
    public final C680150QfK i;
    public final C680150QfK j;
    public final C680150QfK k;
    public final C680150QfK l;

    /* renamed from: m, reason: collision with root package name */
    public final C680160QfL f13147m;
    public final C680160QfL n;
    public final C680150QfK o;
    public final C680160QfL p;
    public final C680160QfL q;
    public final C680150QfK r;
    public final C680160QfL s;

    /* renamed from: t, reason: collision with root package name */
    public final C680160QfL f13148t;
    public final C680160QfL u;
    public final C680160QfL v;
    public final C680160QfL w;
    public final C680160QfL x;
    public final C680160QfL y;
    public NLEEditorContext z;

    @Override // X.InterfaceC429660GmH
    public final void LLIIII() {
    }

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this;
    }

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return "ADVEditorLegacyLogicComponent";
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.logiccomponent.ADVEditorLegacyApi
    public final String Be1() {
        return this.E;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.logiccomponent.ADVEditorLegacyApi
    public final C692300Qyv NY0() {
        return this.d;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.logiccomponent.ADVEditorLegacyApi
    public final C692300Qyv Sf1() {
        return this.c;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.logiccomponent.ADVEditorLegacyApi
    public final InterfaceC744940T3x getEditModel() {
        return this.A;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.ADV_EDITOR_PAGE;
    }

    @Override // X.InterfaceC429660GmH
    public final AbstractC694000R3z getPriority() {
        return C0R40.LIZIZ;
    }

    @Override // androidx.lifecycle.ViewModelStoreOwner
    public final ViewModelStore getViewModelStore() {
        return this.L0;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.logiccomponent.ADVEditorLegacyApi
    public final C692300Qyv mC() {
        return this.b;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.logiccomponent.ADVEditorLegacyApi
    public final int o81() {
        return this.D;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.logiccomponent.ADVEditorLegacyApi
    public final String to() {
        return this.F;
    }

    /* JADX WARN: Code restructure failed: missing block: B:432:0x0bbb, code lost:
    
        r1 = ((java.util.ArrayList) X.C721230SAs.LJIIJ).iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:434:0x0bc7, code lost:
    
        if (r1.hasNext() == false) goto L519;
     */
    /* JADX WARN: Code restructure failed: missing block: B:435:0x0bc9, code lost:
    
        r2 = r1.next();
     */
    /* JADX WARN: Code restructure failed: missing block: B:436:0x0bd8, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(((com.ss.android.ugc.aweme.shortvideo.infini.InfiniClipOriginalData) r2).getClipUUID(), r6) == false) goto L524;
     */
    /* JADX WARN: Code restructure failed: missing block: B:437:0x0bda, code lost:
    
        if (r2 == null) goto L520;
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.als.LogicComponent
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onCreate() {
        /*
            Method dump skipped, instructions count: 3365
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.logiccomponent.ADVEditorLegacyLogicComponent.onCreate():void");
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.logiccomponent.ADVEditorLegacyApi
    public final boolean kk0() {
        if (this.z != null) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.logiccomponent.ADVEditorLegacyApi
    public final void pX() {
        this.H0.onNext(Unit.INSTANCE);
    }

    public final InfiniWindowsPreviewApi A0() {
        return (InfiniWindowsPreviewApi) this.h.getValue(this, b1[3]);
    }

    public final InterfaceC723850SKu B0() {
        return (InterfaceC723850SKu) this.o.getValue(this, b1[11]);
    }

    public final C0SM6 D0() {
        return (C0SM6) this.f13147m.getValue(this, b1[9]);
    }

    public final UndoRedoApi E0() {
        return (UndoRedoApi) this.p.getValue(this, b1[12]);
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.logiccomponent.ADVEditorLegacyApi
    public final AdvancedMobEventService Fy() {
        return (AdvancedMobEventService) this.H.getValue();
    }

    public final C724940SOz Qe0() {
        return (C724940SOz) this.r.getValue(this, b1[14]);
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.logiccomponent.ADVEditorLegacyApi
    public final NLEEditorContext f40() {
        NLEEditorContext nLEEditorContext = this.z;
        if (nLEEditorContext != null) {
            return nLEEditorContext;
        }
        Intrinsics.throwUninitializedPropertyAccessException("editorContext");
        return null;
    }

    public final CreationData getCreationData() {
        return (CreationData) this.f.getValue(this, b1[1]);
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.logiccomponent.ADVEditorLegacyApi
    public final void ja1() {
        EditorPlayground editorPlayground = this.Q;
        if (editorPlayground != null) {
            editorPlayground.LJFF(0L, 0L);
        }
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onStop() {
        C718060RzN tag = C718060RzN.LIZIZ;
        int i = C1G59.LIZ;
        Intrinsics.checkNotNullParameter(tag, "tag");
        super.onStop();
    }

    public final C0SPH s0() {
        return (C0SPH) this.j.getValue(this, b1[6]);
    }

    public final InterfaceC725620SRp t0() {
        return (InterfaceC725620SRp) this.y.getValue(this, b1[23]);
    }

    public final C0SMM u0() {
        return (C0SMM) this.i.getValue(this, b1[4]);
    }

    public final C0SLS x0() {
        return (C0SLS) this.V.getValue();
    }

    public final FragmentActivity z0() {
        return (FragmentActivity) this.e.getValue(this, b1[0]);
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onPause() {
        C718060RzN tag = C718060RzN.LIZIZ;
        int i = C1G59.LIZ;
        Intrinsics.checkNotNullParameter(tag, "tag");
        super.onPause();
        C2311121FRr.LIZIZ(getCreationData(), "on_pause");
        AVPerformanceMonitor.LJIL("tool_advance_clip");
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onStart() {
        C718060RzN tag = C718060RzN.LIZIZ;
        int i = C1G59.LIZ;
        Intrinsics.checkNotNullParameter(tag, "tag");
        super.onStart();
        Qe0().LIZJ.LIZLLL = Long.valueOf(SystemClock.elapsedRealtime());
    }

    public final void I0() {
        NLETrack next;
        ArrayList<NLETrack> arrayListLJJLIIIJL = C722920SHf.LJIIJ(f40()).LJJLIIIJL();
        Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJL, "getTracks(...)");
        Iterator<NLETrack> it = arrayListLJJLIIIJL.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                NLETrack nLETrack = next;
                Intrinsics.checkNotNull(nLETrack);
                if (C721520SBv.LJIIL(nLETrack)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        NLETrack nLETrack2 = next;
        if (nLETrack2 != null && nLETrack2.LJJLIIJ().size() > 1) {
            ArrayList<NLETrackSlot> arrayListLJJLIIJ = nLETrack2.LJJLIIJ();
            Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIJ, "getSortedSlots(...)");
            Iterator<NLETrackSlot> it2 = arrayListLJJLIIJ.iterator();
            int i = 0;
            while (it2.hasNext()) {
                NLETrackSlot next2 = it2.next();
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                NLETrackSlot nLETrackSlot = next2;
                if (i == 0) {
                    NLESegmentAudio nLESegmentAudioDynamicCast = NLESegmentAudio.dynamicCast((NLENode) nLETrackSlot.LJJLIIIJILLIZJL());
                    if (nLESegmentAudioDynamicCast != null) {
                        nLESegmentAudioDynamicCast.setRepeatCount(NLESegmentAudio.getREPEAT_INFINITE());
                    }
                } else {
                    nLETrack2.LJL(nLETrackSlot);
                }
                i = i2;
            }
        }
    }

    public final void N0() {
        C501510Jes.LIZ(0L, new ALambdaS848S0100000_17(this, 402));
        Boolean value = this.d.getValue();
        Boolean bool = Boolean.TRUE;
        if (!Intrinsics.areEqual(value, bool)) {
            this.d.LJ(bool);
        }
        if (Qe0().LIZJ.LJIIJJI != null) {
            return;
        }
        Qe0().LIZJ.LJIIJJI = Long.valueOf(SystemClock.elapsedRealtime());
        getCreationData();
        AdvancedEditMobHelperKt.LJJIZ(new ALambdaS901S0100000_17(this, 294));
        if (C014V.LIZ()) {
            EffectPlatformExtension.LJ("advance_edit");
        }
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onResume() {
        C718060RzN tag = C718060RzN.LIZIZ;
        int i = C1G59.LIZ;
        Intrinsics.checkNotNullParameter(tag, "tag");
        super.onResume();
        C722920SHf.LJIJI(f40(), "is_showing_album_page", Boolean.FALSE);
        C723950SLe.LIZ(z0());
        C2311121FRr.LIZIZ(getCreationData(), "on_resume");
        C2311121FRr.LJ(getCreationData());
        InterfaceC744940T3x interfaceC744940T3x = this.A;
        if (interfaceC744940T3x != null && interfaceC744940T3x.getEditReportModel() != null) {
            InterfaceC744940T3x interfaceC744940T3x2 = this.A;
            Intrinsics.checkNotNull(interfaceC744940T3x2);
            if (interfaceC744940T3x2.getEditReportModel().getDraftId() > 0) {
                InterfaceC744940T3x interfaceC744940T3x3 = this.A;
                Intrinsics.checkNotNull(interfaceC744940T3x3);
                DraftMonitorLog.LJIILL(interfaceC744940T3x3.getEditContextModel().getCreationId(), "EP");
            }
        }
        Qe0().LIZJ.LJ = Long.valueOf(SystemClock.elapsedRealtime());
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onDestroy() {
        C718060RzN tag = C718060RzN.LIZIZ;
        int i = C1G59.LIZ;
        Intrinsics.checkNotNullParameter(tag, "tag");
        super.onDestroy();
        EditByteBenchHelper.LJFF();
        AdvancedStickPointNLEHandler advancedStickPointNLEHandler = null;
        C724080SLr.LIZ = null;
        ((InterfaceC429780GmT) this.k.getValue(this, b1[7])).ii1().LIZJ(this);
        if (kk0()) {
            getLifecycle().removeObserver(f40());
            C722920SHf.LJIIIZ(f40()).removeConsumer(this.V0);
        }
        f40().getEditor().LJJIIZI().LJIILJJIL();
        this.V0 = null;
        UndoRedoApi undoRedoApiE0 = E0();
        if (undoRedoApiE0 != null) {
            undoRedoApiE0.yX(this.P0);
        }
        UndoRedoApi undoRedoApiE02 = E0();
        if (undoRedoApiE02 != null) {
            undoRedoApiE02.clear();
        }
        EditorPlayground editorPlayground = this.Q;
        if (editorPlayground != null) {
            editorPlayground.onDestroy();
        }
        this.Q = null;
        this.L = null;
        this.K = null;
        this.I = null;
        this.f13143J = null;
        C724550SNm.LIZ = null;
        if (!C721230SAs.LJIIL) {
            C0S7W.LIZIZ = null;
            C0S7W.LIZ = null;
            C0S7W.LIZJ = null;
            C0S7W.LIZLLL = null;
            C0S7W.LJ = null;
            C0S7W.LJIIJJI = false;
            C0S7W.LJII = null;
        } else {
            C0S7W.LIZIZ = null;
        }
        if (this.G == null) {
            Intrinsics.throwUninitializedPropertyAccessException("advancedStickPointNLEHandler");
        } else {
            AdvancedStickPointNLEHandler advancedStickPointNLEHandler2 = this.G;
            if (advancedStickPointNLEHandler2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("advancedStickPointNLEHandler");
            } else {
                advancedStickPointNLEHandler = advancedStickPointNLEHandler2;
            }
            advancedStickPointNLEHandler.getClass();
            CompositeDisposable compositeDisposable = C1879590yu2.LIZ;
            C1879590yu2.LJI(advancedStickPointNLEHandler.LIZ);
        }
        AVPerformanceMonitor aVPerformanceMonitor = AVPerformanceMonitor.a;
        AVPerformanceMonitor.LJIIJJI("tool_advance_clip");
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(ADVEditorLegacyLogicComponent.class, "fragmentActivity", "getFragmentActivity()Landroidx/fragment/app/FragmentActivity;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(ADVEditorLegacyLogicComponent.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(ADVEditorLegacyLogicComponent.class, "infiniProject", "getInfiniProject()Lcom/ss/android/ugc/aweme/tools/infini/core/InfiniProject;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(ADVEditorLegacyLogicComponent.class, "infiniPreviewApi", "getInfiniPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(ADVEditorLegacyLogicComponent.class, "dataBindingApi", "getDataBindingApi()Lcom/ss/android/ugc/aweme/tools/infini/core/databinding/InfiniDataBindingApi;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(ADVEditorLegacyLogicComponent.class, "infiniPerfApi", "getInfiniPerfApi()Lcom/ss/android/ugc/aweme/tools/infini/perf/InfiniPerfComponentApi;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(ADVEditorLegacyLogicComponent.class, "advanceEditorApi", "getAdvanceEditorApi()Lcom/ss/android/ugc/aweme/tools/infini/advanceeditor/InfiniAdvanceEditorApi;", 0);
        Reflection.property1(propertyReference1Impl7);
        PropertyReference1Impl propertyReference1Impl8 = new PropertyReference1Impl(ADVEditorLegacyLogicComponent.class, "activityEventApi", "getActivityEventApi()Lcom/ss/android/ugc/aweme/tools/infini/core/eventdispatch/ActivityEventApi;", 0);
        Reflection.property1(propertyReference1Impl8);
        PropertyReference1Impl propertyReference1Impl9 = new PropertyReference1Impl(ADVEditorLegacyLogicComponent.class, "dataDiffService", "getDataDiffService()Lcom/ss/android/ugc/aweme/port/in/edit/InfiniDataDiffService;", 0);
        Reflection.property1(propertyReference1Impl9);
        PropertyReference1Impl propertyReference1Impl10 = new PropertyReference1Impl(ADVEditorLegacyLogicComponent.class, "musicBeatApi", "getMusicBeatApi()Lcom/ss/android/ugc/aweme/tools/infini/music/beat/InfiniMusicBeatLogicApi;", 0);
        Reflection.property1(propertyReference1Impl10);
        PropertyReference1Impl propertyReference1Impl11 = new PropertyReference1Impl(ADVEditorLegacyLogicComponent.class, "saveDraftApi", "getSaveDraftApi()Lcom/ss/android/ugc/aweme/tools/infini/debugtool/InfiniSaveDraftApi;", 0);
        Reflection.property1(propertyReference1Impl11);
        PropertyReference1Impl propertyReference1Impl12 = new PropertyReference1Impl(ADVEditorLegacyLogicComponent.class, "mainTrackLinkageApi", "getMainTrackLinkageApi()Lcom/ss/android/ugc/aweme/tools/infini/core/linkage/InfiniNLEMainTrackLinkageApi;", 0);
        Reflection.property1(propertyReference1Impl12);
        PropertyReference1Impl propertyReference1Impl13 = new PropertyReference1Impl(ADVEditorLegacyLogicComponent.class, "undoApi", "getUndoApi()Lcom/ss/android/ugc/aweme/tools/infini/core/undo/UndoRedoApi;", 0);
        Reflection.property1(propertyReference1Impl13);
        PropertyReference1Impl propertyReference1Impl14 = new PropertyReference1Impl(ADVEditorLegacyLogicComponent.class, "slideSlipBottomStickerComponent", "getSlideSlipBottomStickerComponent()Lcom/ss/android/ugc/aweme/tools/infini/effect/slide/InfiniSlideSlipBottomStickerComponent;", 0);
        Reflection.property1(propertyReference1Impl14);
        PropertyReference1Impl propertyReference1Impl15 = new PropertyReference1Impl(ADVEditorLegacyLogicComponent.class, "advEditorMobData", "getAdvEditorMobData()Lcom/ss/android/ugc/aweme/tools/infini/advanceeditor/v2/bean/AdvEditorMobData;", 0);
        Reflection.property1(propertyReference1Impl15);
        PropertyReference1Impl propertyReference1Impl16 = new PropertyReference1Impl(ADVEditorLegacyLogicComponent.class, "infiniSlideGroupApi", "getInfiniSlideGroupApi()Lcom/ss/android/ugc/gamora/editor/effectsticker/InfiniSlideGroupApi;", 0);
        Reflection.property1(propertyReference1Impl16);
        PropertyReference1Impl propertyReference1Impl17 = new PropertyReference1Impl(ADVEditorLegacyLogicComponent.class, "infiniModeChangeApi", "getInfiniModeChangeApi()Lcom/ss/android/ugc/aweme/tools/infini/maintrack/InfiniModeChangeApi;", 0);
        Reflection.property1(propertyReference1Impl17);
        PropertyReference1Impl propertyReference1Impl18 = new PropertyReference1Impl(ADVEditorLegacyLogicComponent.class, "musicPanelApi", "getMusicPanelApi()Lcom/ss/android/ugc/aweme/tools/infini/music/edit/panel/InfiniMusicPanelComponentApi;", 0);
        Reflection.property1(propertyReference1Impl18);
        PropertyReference1Impl propertyReference1Impl19 = new PropertyReference1Impl(ADVEditorLegacyLogicComponent.class, "trackPanelApi", "getTrackPanelApi()Lcom/ss/android/ugc/aweme/tools/infini/advanceeditor/v2/uicomponents/ADVEditorTrackPanelAPI;", 0);
        Reflection.property1(propertyReference1Impl19);
        PropertyReference1Impl propertyReference1Impl20 = new PropertyReference1Impl(ADVEditorLegacyLogicComponent.class, "filtetApi", "getFiltetApi()Lcom/ss/android/ugc/aweme/tools/infini/filter/InfiniFilterApi;", 0);
        Reflection.property1(propertyReference1Impl20);
        PropertyReference1Impl propertyReference1Impl21 = new PropertyReference1Impl(ADVEditorLegacyLogicComponent.class, "advCacheData", "getAdvCacheData()Lcom/ss/android/ugc/aweme/tools/infini/advanceeditor/v2/ADVCacheData;", 0);
        Reflection.property1(propertyReference1Impl21);
        PropertyReference1Impl propertyReference1Impl22 = new PropertyReference1Impl(ADVEditorLegacyLogicComponent.class, "adjustmentApi", "getAdjustmentApi()Lcom/ss/android/ugc/aweme/tools/infini/adjust/InfiniAdjustmentApi;", 0);
        Reflection.property1(propertyReference1Impl22);
        PropertyReference1Impl propertyReference1Impl23 = new PropertyReference1Impl(ADVEditorLegacyLogicComponent.class, "payloadApi", "getPayloadApi()Lcom/ss/android/ugc/aweme/payload/PayloadApi;", 0);
        Reflection.property1(propertyReference1Impl23);
        PropertyReference1Impl propertyReference1Impl24 = new PropertyReference1Impl(ADVEditorLegacyLogicComponent.class, "audioPlayApi", "getAudioPlayApi()Lcom/ss/android/ugc/aweme/tools/infini/core/audio/AudioPlayApi;", 0);
        Reflection.property1(propertyReference1Impl24);
        PropertyReference1Impl propertyReference1Impl25 = new PropertyReference1Impl(ADVEditorLegacyLogicComponent.class, "filterApi", "getFilterApi()Lcom/ss/android/ugc/aweme/tools/infini/filter/InfiniFilterApi;", 0);
        Reflection.property1(propertyReference1Impl25);
        b1 = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7, propertyReference1Impl8, propertyReference1Impl9, propertyReference1Impl10, propertyReference1Impl11, propertyReference1Impl12, propertyReference1Impl13, propertyReference1Impl14, propertyReference1Impl15, propertyReference1Impl16, propertyReference1Impl17, propertyReference1Impl18, propertyReference1Impl19, propertyReference1Impl20, propertyReference1Impl21, propertyReference1Impl22, propertyReference1Impl23, propertyReference1Impl24, propertyReference1Impl25};
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.logiccomponent.ADVEditorLegacyApi
    public final void TB0(TrackPanel trackPanel) {
        Intrinsics.checkNotNullParameter(trackPanel, "trackPanel");
        x0().LIZJ = trackPanel;
        this.I = trackPanel;
        Qe0().LIZJ.LJI = Long.valueOf(SystemClock.elapsedRealtime());
        this.f13145X.onNext(Unit.INSTANCE);
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.logiccomponent.ADVEditorLegacyApi
    public final void pC0(C0SNI bottomBar) {
        Intrinsics.checkNotNullParameter(bottomBar, "bottomBar");
        x0().LIZLLL = bottomBar;
        this.f13143J = bottomBar;
        Qe0().LIZJ.LJFF = Long.valueOf(SystemClock.elapsedRealtime());
        this.W.onNext(Unit.INSTANCE);
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.logiccomponent.ADVEditorLegacyApi
    public final void qP0(C0SN4 console) {
        Intrinsics.checkNotNullParameter(console, "console");
        x0().LJFF = console;
        this.K = console;
        Qe0().LIZJ.LJII = Long.valueOf(SystemClock.elapsedRealtime());
        this.f13146Y.onNext(Unit.INSTANCE);
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.logiccomponent.ADVEditorLegacyApi
    public final void wA(ADVEditorBottomBarComponentV2 bottomBar) {
        Intrinsics.checkNotNullParameter(bottomBar, "bottomBar");
        x0().LJ = bottomBar;
        Qe0().LIZJ.LJFF = Long.valueOf(SystemClock.elapsedRealtime());
        this.W.onNext(Unit.INSTANCE);
    }

    public final void P0(String str) {
        boolean z;
        f40().getMainTrack().setExtra("track_extra_is_user_edit_video", "");
        ArrayList<NLETrack> arrayListLJJLIIIJL = C722920SHf.LJIIIZ(f40()).LJIIIZ().LJJLIIIJL();
        Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJL, "getTracks(...)");
        Iterator<NLETrack> it = arrayListLJJLIIIJL.iterator();
        while (true) {
            z = true;
            boolean z2 = false;
            if (!it.hasNext()) {
                break;
            }
            NLETrack next = it.next();
            Intrinsics.checkNotNull(next);
            if (C722920SHf.LJIILJJIL(next) == NLETrackType.AUDIO) {
                ArrayList<NLETrackSlot> arrayListLJJLIIIJLLLLLLLZ = next.LJJLIIIJLLLLLLLZ();
                Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJLLLLLLLZ, "getSlots(...)");
                Iterator<NLETrackSlot> it2 = arrayListLJJLIIIJLLLLLLLZ.iterator();
                while (it2.hasNext()) {
                    if (it2.next().hasExtra("audio_stick_points")) {
                        z2 = true;
                    }
                }
                if (z2) {
                    next.setExtra("track_extra_is_user_edit_video", "");
                }
            }
        }
        if (str.length() != 0) {
            z = false;
        }
        if (z) {
            C722920SHf.LJIIJ(f40()).removeExtraWithKey("stick_point_on_off_key");
        } else {
            C722920SHf.LJIIJ(f40()).setExtra("stick_point_on_off_key", str);
        }
    }

    /* JADX WARN: Type inference failed for: r0v65, types: [com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.logiccomponent.ADVEditorLegacyLogicComponent$operationListener$1] */
    /* JADX WARN: Type inference failed for: r0v66, types: [X.0SLm] */
    public ADVEditorLegacyLogicComponent(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        Boolean bool = Boolean.FALSE;
        this.b = new C692300Qyv<>(bool);
        this.c = new C692300Qyv<>(bool);
        this.d = new C692300Qyv<>(bool);
        this.e = C680170QfM.LIZ(diContainer, FragmentActivity.class);
        this.f = C680170QfM.LIZ(diContainer, CreationData.class);
        this.g = C680170QfM.LIZ(diContainer, InterfaceC756950Tfu.class);
        this.h = C680170QfM.LIZ(diContainer, InfiniWindowsPreviewApi.class);
        this.i = C680170QfM.LIZ(diContainer, C0SMM.class);
        C680170QfM.LIZ(diContainer, C0SOB.class);
        this.j = C680170QfM.LIZ(diContainer, C0SPH.class);
        this.k = C680170QfM.LIZ(diContainer, InterfaceC429780GmT.class);
        this.l = C680170QfM.LIZ(diContainer, C0SG4.class);
        this.f13147m = C680170QfM.LIZIZ(diContainer, C0SM6.class);
        this.n = C680170QfM.LIZIZ(diContainer, InfiniSaveDraftApi.class);
        this.o = C680170QfM.LIZ(diContainer, InterfaceC723850SKu.class);
        this.p = C680170QfM.LIZIZ(diContainer, UndoRedoApi.class);
        this.q = C680170QfM.LIZIZ(diContainer, InfiniSlideSlipBottomStickerComponent.class);
        this.r = C680170QfM.LIZ(diContainer, C724940SOz.class);
        this.s = C680170QfM.LIZIZ(diContainer, C0U8H.class);
        this.f13148t = C680170QfM.LIZIZ(diContainer, C0GNE.class);
        this.u = C680170QfM.LIZIZ(diContainer, InfiniMusicPanelComponentApi.class);
        C680170QfM.LIZ(diContainer, C0SPE.class);
        this.v = C680170QfM.LIZIZ(diContainer, InfiniFilterApi.class);
        this.w = C680170QfM.LIZIZ(diContainer, C0CZA.class);
        C680170QfM.LIZIZ(diContainer, InterfaceC1369110lcg.class);
        this.x = C680170QfM.LIZIZ(diContainer, C0TXP.class);
        this.y = C680170QfM.LIZIZ(diContainer, InterfaceC725620SRp.class);
        C680170QfM.LIZIZ(diContainer, InfiniFilterApi.class);
        this.B = new ArrayList<>();
        this.H = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 401));
        this.M = true;
        this.R = new C709860Rm9();
        this.S = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 399));
        this.V = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 398));
        BehaviorSubject<Unit> behaviorSubjectCreate = BehaviorSubject.create();
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreate, "create(...)");
        this.W = behaviorSubjectCreate;
        BehaviorSubject<Unit> behaviorSubjectCreate2 = BehaviorSubject.create();
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreate2, "create(...)");
        this.f13145X = behaviorSubjectCreate2;
        BehaviorSubject<Unit> behaviorSubjectCreate3 = BehaviorSubject.create();
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreate3, "create(...)");
        this.f13146Y = behaviorSubjectCreate3;
        BehaviorSubject<Unit> behaviorSubjectCreate4 = BehaviorSubject.create();
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreate4, "create(...)");
        this.Z = behaviorSubjectCreate4;
        BehaviorSubject<Unit> behaviorSubjectCreate5 = BehaviorSubject.create();
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreate5, "create(...)");
        this.H0 = behaviorSubjectCreate5;
        this.L0 = new ViewModelStore();
        this.P0 = new C0SM9() { // from class: com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.logiccomponent.ADVEditorLegacyLogicComponent$operationListener$1
            @Override // X.C0SM9
            public final void LIZIZ(String action, Map<String, String> map) {
                Intrinsics.checkNotNullParameter(action, "action");
                Intrinsics.checkNotNullParameter(map, "map");
            }

            @Override // X.C0SM9
            public final String getName() {
                return "ADVEditorLegacyLogicComponent.operationListener";
            }

            @Override // X.C0SM9
            public final String LJLL() {
                return C0SM1.LIZ(this);
            }

            @Override // X.C0SM9
            public final void LIZ(UndoRedoApi.OperationType type, String str) {
                C0SN5 c0sn5;
                C0SN5 c0sn52;
                Intrinsics.checkNotNullParameter(type, "type");
                ADVEditorLegacyLogicComponent aDVEditorLegacyLogicComponent = this.LIZ;
                C0SN4 c0sn4 = aDVEditorLegacyLogicComponent.K;
                if (c0sn4 != null && (c0sn52 = c0sn4.p) != null) {
                    boolean zLIZLLL = C722920SHf.LIZLLL(aDVEditorLegacyLogicComponent.f40());
                    ImageView imageView = c0sn52.LIZ.d;
                    Intrinsics.checkNotNull(imageView);
                    C0SN4.LIZIZ(imageView, zLIZLLL);
                }
                ADVEditorLegacyLogicComponent aDVEditorLegacyLogicComponent2 = this.LIZ;
                C0SN4 c0sn42 = aDVEditorLegacyLogicComponent2.K;
                if (c0sn42 != null && (c0sn5 = c0sn42.p) != null) {
                    boolean zLIZJ = C722920SHf.LIZJ(aDVEditorLegacyLogicComponent2.f40());
                    ImageView imageView2 = c0sn5.LIZ.e;
                    Intrinsics.checkNotNull(imageView2);
                    C0SN4.LIZIZ(imageView2, zLIZJ);
                }
                this.LIZ.O0("operate_update");
                ADVEditorLegacyLogicComponent aDVEditorLegacyLogicComponent3 = this.LIZ;
                InfiniSaveDraftApi infiniSaveDraftApi = (InfiniSaveDraftApi) aDVEditorLegacyLogicComponent3.n.getValue(aDVEditorLegacyLogicComponent3, ADVEditorLegacyLogicComponent.b1[10]);
                if (infiniSaveDraftApi != null) {
                    infiniSaveDraftApi.ML0(type.toString(), new ALambdaS848S0100000_17(this.LIZ, 403), new ALambdaS848S0100000_17(this.LIZ, 404), this.LIZ.Qe0().LIZLLL);
                }
                this.LIZ.getClass();
            }
        };
        this.V0 = new NLEEditorListener() { // from class: X.0SLm
            @Override // com.bytedance.ies.nle.editor_jni.NLEEditorListener
            public final void onChanged() {
            }
        };
    }

    public final void O0(String str) {
        boolean z = Boolean.parseBoolean(f40().getMainTrack().getExtra("track_extra_is_user_edit_video"));
        ArrayList<NLETrack> arrayListLJJLIIIJL = C722920SHf.LJIIIZ(f40()).LJIIIZ().LJJLIIIJL();
        Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJL, "getTracks(...)");
        Iterator<NLETrack> it = arrayListLJJLIIIJL.iterator();
        boolean z2 = false;
        while (it.hasNext()) {
            NLETrack next = it.next();
            Intrinsics.checkNotNull(next);
            if (C722920SHf.LJIILJJIL(next) == NLETrackType.AUDIO) {
                ArrayList<NLETrackSlot> arrayListLJJLIIIJLLLLLLLZ = next.LJJLIIIJLLLLLLLZ();
                Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJLLLLLLLZ, "getSlots(...)");
                Iterator<NLETrackSlot> it2 = arrayListLJJLIIIJLLLLLLLZ.iterator();
                boolean z3 = false;
                while (it2.hasNext()) {
                    if (it2.next().hasExtra("audio_stick_points")) {
                        z3 = true;
                    }
                }
                if (z3) {
                    z2 = Boolean.parseBoolean(next.getExtra("track_extra_is_user_edit_video"));
                }
            }
        }
        boolean z4 = Boolean.parseBoolean(C722920SHf.LJIIJ(f40()).getExtra("stick_point_on_off_key"));
        if (Intrinsics.areEqual(str, "init")) {
            if (!z && !z2) {
                this.c.LJFF(Boolean.valueOf(z4));
            } else {
                C722920SHf.LJIIJ(f40()).setExtra("stick_point_on_off_key", "false");
                this.c.LJFF(Boolean.FALSE);
                z4 = false;
            }
            C718060RzN.LIZIZ.getValue();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("stickpoint refresh | from(");
            sb.append(str);
            sb.append(") | stickPointStatus(");
            sb.append(z4);
            sb.append("), mainTrackIsEdited(");
            sb.append(z);
            sb.append("), stickPointTrackIsEdited(");
            sb.append(z2);
            sb.append("))");
            StringBuilderCache.release(sb);
            return;
        }
        ArrayList<NLETrack> arrayListLJJLIIIJL2 = C722920SHf.LJIIIZ(f40()).LJIIIZ().LJJLIIIJL();
        Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJL2, "getTracks(...)");
        Iterator<NLETrack> it3 = arrayListLJJLIIIJL2.iterator();
        boolean z5 = false;
        while (it3.hasNext()) {
            NLETrack next2 = it3.next();
            Intrinsics.checkNotNull(next2);
            if (C722920SHf.LJIILJJIL(next2) == NLETrackType.AUDIO) {
                ArrayList<NLETrackSlot> arrayListLJJLIIIJLLLLLLLZ2 = next2.LJJLIIIJLLLLLLLZ();
                Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJLLLLLLLZ2, "getSlots(...)");
                Iterator<NLETrackSlot> it4 = arrayListLJJLIIIJLLLLLLLZ2.iterator();
                boolean z6 = false;
                while (it4.hasNext()) {
                    if (it4.next().hasExtra("audio_stick_points")) {
                        z6 = true;
                    }
                }
                if (z6) {
                    z5 = true;
                }
            }
        }
        if (!z && !z2 && z5) {
            this.c.LJFF(Boolean.valueOf(z4));
        } else {
            C722920SHf.LJIIJ(f40()).setExtra("stick_point_on_off_key", "false");
            this.c.LJFF(Boolean.FALSE);
            z4 = false;
        }
        C718060RzN.LIZIZ.getValue();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("stickpoint refresh | from(");
        sb2.append(str);
        sb2.append(") | stickPointStatus(");
        sb2.append(z4);
        sb2.append("), mainTrackIsEdited(");
        sb2.append(z);
        sb2.append("), stickPointTrackIsEdited(");
        sb2.append(z2);
        sb2.append("), hasStickPointTrack(");
        sb2.append(z5);
        sb2.append(')');
        StringBuilderCache.release(sb2);
    }

    public final Map<String, String> F0(boolean z) {
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        Object obj5;
        Object obj6;
        Object obj7;
        Object obj8;
        Object obj9;
        Object obj10;
        int i;
        InfiniFilterApi.ShowPanelFrom showPanelFromLJJLIIIJLJLI;
        boolean z2;
        List listFilterNotNull;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Boolean boolIsAdvancedEditVideo = getCreationData().getAdvanceEditorModel().isAdvancedEditVideo();
        Boolean bool = Boolean.TRUE;
        String str = "0";
        if (!Intrinsics.areEqual(boolIsAdvancedEditVideo, bool)) {
            obj = "0";
        } else {
            obj = ProfileManager.VERSION;
        }
        linkedHashMap.put("is_advanced_edit_video", obj);
        if (!Intrinsics.areEqual(getCreationData().getAdvanceEditorModel().isAdvancedEditAudio(), bool)) {
            obj2 = "0";
        } else {
            obj2 = ProfileManager.VERSION;
        }
        linkedHashMap.put("is_advanced_edit_music", obj2);
        if (!Intrinsics.areEqual(getCreationData().getAdvanceEditorModel().isAdvancedEditSoundEffect(), bool)) {
            obj3 = "0";
        } else {
            obj3 = ProfileManager.VERSION;
        }
        linkedHashMap.put("is_advanced_edit_sound_effect", obj3);
        if (!Intrinsics.areEqual(getCreationData().getAdvanceEditorModel().isAdvancedEditText(), bool)) {
            obj4 = "0";
        } else {
            obj4 = ProfileManager.VERSION;
        }
        linkedHashMap.put("is_advanced_edit_text", obj4);
        if (!Intrinsics.areEqual(getCreationData().getAdvanceEditorModel().isAdvancedEditSubtitle(), bool)) {
            obj5 = "0";
        } else {
            obj5 = ProfileManager.VERSION;
        }
        linkedHashMap.put("is_advanced_edit_subtitle", obj5);
        if (!Intrinsics.areEqual(getCreationData().getAdvanceEditorModel().isAdvancedEditSticker(), bool)) {
            obj6 = "0";
        } else {
            obj6 = ProfileManager.VERSION;
        }
        linkedHashMap.put("is_advanced_edit_sticker", obj6);
        if (!Intrinsics.areEqual(getCreationData().getAdvanceEditorModel().isAdvancedEditFilter(), bool)) {
            obj7 = "0";
        } else {
            obj7 = ProfileManager.VERSION;
        }
        linkedHashMap.put("is_advanced_edit_filter", obj7);
        if (!Intrinsics.areEqual(getCreationData().getAdvanceEditorModel().isAdvancedEditAdjustment(), bool)) {
            obj8 = "0";
        } else {
            obj8 = ProfileManager.VERSION;
        }
        linkedHashMap.put("is_advanced_edit_adjustment", obj8);
        if (!Intrinsics.areEqual(getCreationData().getAdvanceEditorModel().isAdvancedEditNew(), bool)) {
            obj9 = "0";
        } else {
            obj9 = ProfileManager.VERSION;
        }
        linkedHashMap.put("is_advanced_edit_new", obj9);
        if (!getCreationData().getAdvanceEditorModel().isAdvancedEdit() && !Intrinsics.areEqual(getCreationData().getAdvanceEditorModel().isAdvancedEditNew(), bool)) {
            obj10 = "0";
        } else {
            obj10 = ProfileManager.VERSION;
        }
        linkedHashMap.put("is_advanced_edit", obj10);
        if (Intrinsics.areEqual(getCreationData().getAdvanceEditorModel().isAdvancedEditEffect(), bool)) {
            str = ProfileManager.VERSION;
        }
        linkedHashMap.put("is_advanced_edit_effect", str);
        NLEModel nLEModel = this.N;
        if (nLEModel != null) {
            NLEModel nLEModelLJJJJ = NLEModel.LJJJJ(C722920SHf.LJIIJ(f40()).getStage());
            Intrinsics.checkNotNullExpressionValue(nLEModelLJJJJ, "dynamicCast(...)");
            List<C0SM7> listLIZ = C0SM0.LIZ(C0SMD.LIZ(nLEModel, nLEModelLJJJJ));
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLIZ, 10));
            for (C0SM7 c0sm7 : listLIZ) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(c0sm7.LIZJ.name());
                sb.append(' ');
                sb.append(c0sm7.LIZ.name());
                arrayList.add(StringBuilderCache.release(sb));
            }
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            for (Object obj11 : listLIZ) {
                NLETrackType nLETrackTypeLJJLJ = NLETrack.LJJJJLI(((C0SM7) obj11).LIZLLL).LJJLJ();
                Object arrayList2 = linkedHashMap2.get(nLETrackTypeLJJLJ);
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList();
                    linkedHashMap2.put(nLETrackTypeLJJLJ, arrayList2);
                }
                ((List) arrayList2).add(obj11);
            }
            for (NLETrackType nLETrackType : linkedHashMap2.keySet()) {
                if (nLETrackType == null) {
                    i = -1;
                } else {
                    i = C0SLP.LIZJ[nLETrackType.ordinal()];
                }
                if (i != 1) {
                    if (i != 2) {
                        if (i != 3) {
                            if (i == 4) {
                                List<C0SM7> listEmptyList = (List) linkedHashMap2.get(nLETrackType);
                                if (listEmptyList == null) {
                                    listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                                }
                                for (C0SM7 c0sm72 : listEmptyList) {
                                    if (Intrinsics.areEqual(C712030Rpe.LJIIL(c0sm72.LJ), "NORMAL_ADV") || Intrinsics.areEqual(C712030Rpe.LJIIL(c0sm72.LIZLLL), "NORMAL_ADV")) {
                                        if (!z) {
                                            getCreationData().getAdvanceEditorModel().setAdvancedEditEffect(Boolean.TRUE);
                                        }
                                        linkedHashMap.put("is_advanced_edit_effect", ProfileManager.VERSION);
                                    }
                                }
                            }
                        } else {
                            UndoRedoApi undoRedoApiE0 = E0();
                            if (undoRedoApiE0 != null && undoRedoApiE0.MV0((List) linkedHashMap2.get(nLETrackType))) {
                                if (!z) {
                                    getCreationData().getAdvanceEditorModel().setAdvancedEditVideo(Boolean.TRUE);
                                }
                                linkedHashMap.put("is_advanced_edit_video", ProfileManager.VERSION);
                            }
                            InfiniFilterApi infiniFilterApi = (InfiniFilterApi) this.v.getValue(this, b1[19]);
                            if (infiniFilterApi != null) {
                                showPanelFromLJJLIIIJLJLI = infiniFilterApi.LJJLIIIJLJLI();
                            } else {
                                showPanelFromLJJLIIIJLJLI = null;
                            }
                            if (showPanelFromLJJLIIIJLJLI == InfiniFilterApi.ShowPanelFrom.ADVANCE_EDITOR) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            UndoRedoApi undoRedoApiE02 = E0();
                            if (undoRedoApiE02 != null && undoRedoApiE02.EL((List) linkedHashMap2.get(nLETrackType)) && z2) {
                                if (!z) {
                                    getCreationData().getAdvanceEditorModel().setAdvancedEditFilter(Boolean.TRUE);
                                }
                                linkedHashMap.put("is_advanced_edit_filter", ProfileManager.VERSION);
                            }
                            UndoRedoApi undoRedoApiE03 = E0();
                            if (undoRedoApiE03 != null && undoRedoApiE03.gc0((List) linkedHashMap2.get(nLETrackType)) && z2) {
                                if (!z) {
                                    getCreationData().getAdvanceEditorModel().setAdvancedEditAdjustment(Boolean.TRUE);
                                }
                                linkedHashMap.put("is_advanced_edit_adjustment", ProfileManager.VERSION);
                            }
                        }
                    } else {
                        List<C0SM7> list = (List) linkedHashMap2.get(nLETrackType);
                        ArrayList arrayList3 = new ArrayList();
                        ArrayList arrayList4 = new ArrayList();
                        ArrayList arrayList5 = new ArrayList();
                        ArrayList arrayList6 = new ArrayList();
                        if (list != null) {
                            for (C0SM7 c0sm73 : list) {
                                int i2 = C0SLP.LIZLLL[c0sm73.LIZ.ordinal()];
                                if (i2 != 1 && i2 != 2) {
                                    if (i2 == 3) {
                                        ArrayList<NLETrackSlot> arrayListLJJLIIIJLLLLLLLZ = c0sm73.LJ.LJJLIIIJLLLLLLLZ();
                                        Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJLLLLLLLZ, "getSlots(...)");
                                        Iterator<NLETrackSlot> it = arrayListLJJLIIIJLLLLLLLZ.iterator();
                                        while (it.hasNext()) {
                                            NLETrackSlot next = it.next();
                                            Intrinsics.checkNotNull(next);
                                            if (C721520SBv.LJIIZILJ(next)) {
                                                arrayList4.add(next);
                                            } else {
                                                arrayList3.add(next);
                                            }
                                        }
                                        ArrayList<NLETrackSlot> arrayListLJJLIIIJLLLLLLLZ2 = c0sm73.LIZLLL.LJJLIIIJLLLLLLLZ();
                                        Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJLLLLLLLZ2, "getSlots(...)");
                                        Iterator<NLETrackSlot> it2 = arrayListLJJLIIIJLLLLLLLZ2.iterator();
                                        while (it2.hasNext()) {
                                            NLETrackSlot next2 = it2.next();
                                            Intrinsics.checkNotNull(next2);
                                            if (C721520SBv.LJIIZILJ(next2)) {
                                                arrayList6.add(next2);
                                            } else {
                                                arrayList5.add(next2);
                                            }
                                        }
                                    } else {
                                        throw new NoWhenBranchMatchedException();
                                    }
                                } else {
                                    ArrayList<NLETrackSlot> arrayListLJJLIIIJLLLLLLLZ3 = c0sm73.LJ.LJJLIIIJLLLLLLLZ();
                                    Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJLLLLLLLZ3, "getSlots(...)");
                                    Iterator<NLETrackSlot> it3 = arrayListLJJLIIIJLLLLLLLZ3.iterator();
                                    while (it3.hasNext()) {
                                        NLETrackSlot next3 = it3.next();
                                        Intrinsics.checkNotNull(next3);
                                        if (!C721520SBv.LJIIZILJ(next3)) {
                                            if (!z) {
                                                getCreationData().getAdvanceEditorModel().setAdvancedEditAudio(Boolean.TRUE);
                                            }
                                            linkedHashMap.put("is_advanced_edit_music", ProfileManager.VERSION);
                                        } else {
                                            if (!z) {
                                                getCreationData().getAdvanceEditorModel().setAdvancedEditSoundEffect(Boolean.TRUE);
                                            }
                                            linkedHashMap.put("is_advanced_edit_sound_effect", ProfileManager.VERSION);
                                        }
                                    }
                                }
                            }
                        }
                        if (!C0SMD.LIZIZ(new ArrayList(arrayList3), new ArrayList(arrayList5)).isEmpty()) {
                            if (!z) {
                                getCreationData().getAdvanceEditorModel().setAdvancedEditAudio(Boolean.TRUE);
                            }
                            linkedHashMap.put("is_advanced_edit_music", ProfileManager.VERSION);
                        }
                        if (!C0SMD.LIZIZ(new ArrayList(arrayList4), new ArrayList(arrayList6)).isEmpty()) {
                            if (!z) {
                                getCreationData().getAdvanceEditorModel().setAdvancedEditSoundEffect(Boolean.TRUE);
                            }
                            linkedHashMap.put("is_advanced_edit_sound_effect", ProfileManager.VERSION);
                        }
                    }
                } else {
                    List list2 = (List) linkedHashMap2.get(nLETrackType);
                    if (list2 != null) {
                        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                        for (Object obj12 : list2) {
                            String str2 = ((C0SM7) obj12).LJFF;
                            Object arrayList7 = linkedHashMap3.get(str2);
                            if (arrayList7 == null) {
                                arrayList7 = new ArrayList();
                                linkedHashMap3.put(str2, arrayList7);
                            }
                            ((List) arrayList7).add(obj12);
                        }
                        Set setKeySet = linkedHashMap3.keySet();
                        if (setKeySet != null && (listFilterNotNull = CollectionsKt___CollectionsKt.filterNotNull(setKeySet)) != null) {
                            Iterator it4 = listFilterNotNull.iterator();
                            while (it4.hasNext()) {
                                int i3 = C0SLP.LIZIZ[BaseStickerParams.Type.valueOf((String) it4.next()).ordinal()];
                                if (i3 != 1) {
                                    if (i3 != 2) {
                                        if (i3 != 3) {
                                            if (i3 != 4) {
                                                if (i3 == 5) {
                                                    if (!z) {
                                                        getCreationData().getAdvanceEditorModel().setAdvancedEditSticker(Boolean.TRUE);
                                                    }
                                                    linkedHashMap.put("is_advanced_edit_sticker", ProfileManager.VERSION);
                                                }
                                            } else {
                                                if (!z) {
                                                    getCreationData().getAdvanceEditorModel().setAdvancedEditText(Boolean.TRUE);
                                                }
                                                linkedHashMap.put("is_advanced_edit_text", ProfileManager.VERSION);
                                            }
                                        } else {
                                            if (!z) {
                                                getCreationData().getAdvanceEditorModel().setAdvancedEditText(Boolean.TRUE);
                                            }
                                            linkedHashMap.put("is_advanced_edit_text", ProfileManager.VERSION);
                                        }
                                    } else {
                                        if (!z) {
                                            getCreationData().getAdvanceEditorModel().setAdvancedEditSubtitle(Boolean.TRUE);
                                        }
                                        linkedHashMap.put("is_advanced_edit_subtitle", ProfileManager.VERSION);
                                    }
                                } else {
                                    if (!z) {
                                        getCreationData().getAdvanceEditorModel().setAdvancedEditSticker(Boolean.TRUE);
                                    }
                                    linkedHashMap.put("is_advanced_edit_sticker", ProfileManager.VERSION);
                                }
                            }
                        }
                    }
                }
            }
        }
        if (!Intrinsics.areEqual(linkedHashMap.get("is_advanced_edit_new"), ProfileManager.VERSION)) {
            Iterator it5 = linkedHashMap.values().iterator();
            while (it5.hasNext()) {
                if (Intrinsics.areEqual(it5.next(), ProfileManager.VERSION)) {
                    linkedHashMap.put("is_advanced_edit_new", ProfileManager.VERSION);
                    linkedHashMap.put("is_advanced_edit", ProfileManager.VERSION);
                    if (!z) {
                        getCreationData().getAdvanceEditorModel().setAdvancedEditNew(Boolean.TRUE);
                        getCreationData().getAdvanceEditorModel().setAdvancedEdit(true);
                    }
                }
            }
        }
        ArrayList arrayList8 = new ArrayList(linkedHashMap.size());
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append((String) entry.getKey());
            sb2.append(' ');
            sb2.append((String) entry.getValue());
            arrayList8.add(StringBuilderCache.release(sb2));
        }
        return linkedHashMap;
    }

    /* JADX WARN: Removed duplicated region for block: B:119:0x02ef  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0336  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0384  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x03b0  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x03cd  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x041f  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x0431  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x04f5  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x0525  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x057a  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x05d8  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x05e5  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x061e  */
    /* JADX WARN: Removed duplicated region for block: B:273:? A[RETURN, SYNTHETIC] */
    @Override // com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.logiccomponent.ADVEditorLegacyApi
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void dF0(com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.logiccomponent.ADVEditorLegacyApi.QuitFrom r21) {
        /*
            Method dump skipped, instructions count: 1576
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.logiccomponent.ADVEditorLegacyLogicComponent.dF0(com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.logiccomponent.ADVEditorLegacyApi$QuitFrom):void");
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.logiccomponent.ADVEditorLegacyApi
    public final void nu(FrameLayout dyPreviewContainer, C730180Sdp previewPanel) {
        Intrinsics.checkNotNullParameter(dyPreviewContainer, "dyPreviewContainer");
        Intrinsics.checkNotNullParameter(previewPanel, "previewPanel");
        this.L = new WeakReference<>(dyPreviewContainer);
        x0().LIZIZ = previewPanel;
        Qe0().LIZJ.LJIIIIZZ = Long.valueOf(SystemClock.elapsedRealtime());
        this.Z.onNext(Unit.INSTANCE);
    }

    @Override // X.InterfaceC429680GmJ
    public final boolean onActivityResult(int i, int i2, Intent intent) {
        EditorPlayground editorPlayground = this.Q;
        if ((editorPlayground instanceof InterfaceC724060SLp) && editorPlayground != null) {
            return editorPlayground.LLLLZIL(i, intent);
        }
        return false;
    }

    public final void T0(InterfaceC741680SwN interfaceC741680SwN, boolean z, boolean z2) {
        C0U8H c0u8h;
        InfiniSlideSlipBottomStickerComponent infiniSlideSlipBottomStickerComponent;
        InfiniClipOriginalData infiniClipOriginalData;
        if (z && !TextUtils.isEmpty(C721230SAs.LJIILJJIL)) {
            NLEModel nLEModelLJJJJ = NLEModel.LJJJJ(interfaceC741680SwN.getEditor().LIZ.LJIIIZ().getStage());
            interfaceC741680SwN.getEditor().LIZ.LJIIJ(C721230SAs.LJIILJJIL);
            NLEModel nLEModelLJJJJ2 = NLEModel.LJJJJ(interfaceC741680SwN.getEditor().LIZ.LJIIIZ().getStage());
            UndoRedoApi undoRedoApiE0 = E0();
            if (undoRedoApiE0 != null) {
                Intrinsics.checkNotNull(nLEModelLJJJJ);
                Intrinsics.checkNotNull(nLEModelLJJJJ2);
                undoRedoApiE0.Ew(nLEModelLJJJJ, nLEModelLJJJJ2);
            }
            I0();
            ArrayList arrayList = (ArrayList) C721230SAs.LJIIJJI;
            if (!arrayList.isEmpty()) {
                interfaceC741680SwN.getData().replaceOriginDataList(arrayList);
            }
        }
        if (!z2) {
            interfaceC741680SwN.getEditor().LJIJI();
        }
        ArrayList arrayList2 = new ArrayList();
        int i = 0;
        for (Object obj : interfaceC741680SwN.getEditor().LJIIJ().LLJ()) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            InterfaceC732090Sgu interfaceC732090Sgu = (InterfaceC732090Sgu) obj;
            Iterator<T> it = interfaceC741680SwN.getData().getOriginDataList().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (Intrinsics.areEqual(((InfiniClipOriginalData) next).getClipUUID(), interfaceC732090Sgu.LJJIJIIJI())) {
                    if (next != null) {
                        arrayList2.add(next);
                    }
                }
            }
            NLETrackSlot nLETrackSlotLJJJJZ = interfaceC741680SwN.getEditor().LIZ.LJIIIZ().LJJJLL().LJJJJZ(interfaceC732090Sgu.LJJIJIIJI());
            Intrinsics.checkNotNull(nLETrackSlotLJJJJZ);
            ClipComposer clipComposer = (ClipComposer) ((LinkedHashMap) C721230SAs.LJIIZILJ).get(nLETrackSlotLJJJJZ.getExtra("infini_composer_id"));
            if (clipComposer != null) {
                InfiniClipOriginalData infiniClipOriginalDataLJ = InfiniPackDataKt.LJ(clipComposer);
                infiniClipOriginalDataLJ.updateUUID(interfaceC732090Sgu.LJJIJIIJI());
                arrayList2.add(infiniClipOriginalDataLJ);
            } else {
                for (Object obj2 : interfaceC741680SwN.getData().getOriginDataList()) {
                    InfiniClipOriginalData infiniClipOriginalData2 = (InfiniClipOriginalData) obj2;
                    if (Intrinsics.areEqual(infiniClipOriginalData2.getOriginResourcePath(), interfaceC732090Sgu.LJIJJ()) || Intrinsics.areEqual(infiniClipOriginalData2.getDraftDirFilePath(), interfaceC732090Sgu.LJIJJ())) {
                        if (obj2 != null && (infiniClipOriginalData = (InfiniClipOriginalData) C2325508x8.LIZ(C2325508x8.LIZJ(obj2), InfiniClipOriginalData.class)) != null) {
                            infiniClipOriginalData.updateUUID(interfaceC732090Sgu.LJJIJIIJI());
                            arrayList2.add(infiniClipOriginalData);
                        }
                    }
                }
            }
            i = i2;
        }
        if (!arrayList2.isEmpty()) {
            interfaceC741680SwN.getData().replaceOriginDataList(arrayList2);
        }
        if (!z2) {
            NLEModel nLEModelLJIIIZ = interfaceC741680SwN.getEditor().LIZ.LJIIIZ();
            Intrinsics.checkNotNullExpressionValue(nLEModelLJIIIZ, "getModel(...)");
            if ((C712140Rpp.LJIIJ(nLEModelLJIIIZ) && (infiniSlideSlipBottomStickerComponent = (InfiniSlideSlipBottomStickerComponent) this.q.getValue(this, b1[13])) != null && infiniSlideSlipBottomStickerComponent.R4) || ((c0u8h = (C0U8H) this.s.getValue(this, b1[15])) != null && c0u8h.e2())) {
                C680160QfL c680160QfL = this.q;
                KProperty<?>[] kPropertyArr = b1;
                InfiniSlideSlipBottomStickerComponent infiniSlideSlipBottomStickerComponent2 = (InfiniSlideSlipBottomStickerComponent) c680160QfL.getValue(this, kPropertyArr[13]);
                if (infiniSlideSlipBottomStickerComponent2 != null) {
                    infiniSlideSlipBottomStickerComponent2.C0();
                }
                C0U8H c0u8h2 = (C0U8H) this.s.getValue(this, kPropertyArr[15]);
                if (c0u8h2 != null) {
                    c0u8h2.C0();
                }
            }
            interfaceC741680SwN.LIZ(false);
            A0().K81(InfiniWindowsPreviewApi.PackFrom.ADVANCE_EDITOR, true, true, new ALambdaS490S0200000_17(this, interfaceC741680SwN, 122));
            return;
        }
        A0().Ae().LJII(getCreationData().getEditorData().getPackData(), AFLambdaS373S0000000_17.get$arr$(108), false);
        C0GNE c0gne = (C0GNE) this.f13148t.getValue(this, b1[16]);
        if (c0gne == null) {
            return;
        }
        c0gne.UR(interfaceC741680SwN, "advance_editor_sync_draft");
    }

    public static void Q0(ADVEditorLegacyLogicComponent aDVEditorLegacyLogicComponent, InterfaceC741680SwN interfaceC741680SwN, boolean z, boolean z2, int i) {
        boolean z3;
        boolean z4;
        int i2;
        ArrayList<TimeSpeedModelExtension> arrayList;
        if ((i & 2) != 0) {
            z = false;
        }
        if ((i & 4) != 0) {
            z2 = false;
        }
        MultiEditVideoStatusRecordData multiEditVideoRecordData = aDVEditorLegacyLogicComponent.getCreationData().getShootModel().getMultiEditVideoRecordData();
        if (multiEditVideoRecordData != null) {
            multiEditVideoRecordData.curMultiEditVideoRecordData = C0S7W.LIZ;
            multiEditVideoRecordData.editSegments = C0S7W.LJII;
            multiEditVideoRecordData.setMultiEditRetake(false);
        }
        boolean z5 = true;
        if (ABManager.getInstance().getBooleanValue(true, "enable_sticker_anchor_black_production_fix", 31744, true) && (arrayList = C0S7W.LJII) != null) {
            ArrayList arrayList2 = new ArrayList();
            Iterator<TimeSpeedModelExtension> it = arrayList.iterator();
            while (it.hasNext()) {
                TimeSpeedModelExtension next = it.next();
                if (StringExtKt.isNotNullOrEmpty(next.getStickerId())) {
                    arrayList2.add(next);
                }
            }
            String strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(arrayList2, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, AFLambdaS362S0000000_9.get$arr$(472), 30, null);
            if (strJoinToString$default.length() == 0) {
                List<InfiniClipOriginalData> originDataList = interfaceC741680SwN.getData().getOriginDataList();
                ArrayList arrayList3 = new ArrayList();
                for (Object obj : originDataList) {
                    if (StringExtKt.isNotNullOrEmpty(((InfiniClipOriginalData) obj).getAigcEffectId())) {
                        arrayList3.add(obj);
                    }
                }
                strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(arrayList3, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, AFLambdaS373S0000000_17.get$arr$(107), 30, null);
            }
            aDVEditorLegacyLogicComponent.getCreationData().getRecordPropModel().setPropId(strJoinToString$default);
        }
        AdvanceEditorModel advanceEditorModel = aDVEditorLegacyLogicComponent.getCreationData().getAdvanceEditorModel();
        Intrinsics.checkNotNullParameter(interfaceC741680SwN, "<this>");
        ArrayList<NLETrackSlot> arrayListLJJLIIIJLLLLLLLZ = interfaceC741680SwN.getEditor().LIZ.LJIIIZ().LJJJLL().LJJLIIIJLLLLLLLZ();
        Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJLLLLLLLZ, "getSlots(...)");
        ArrayList arrayList4 = new ArrayList();
        Iterator<NLETrackSlot> it2 = arrayListLJJLIIIJLLLLLLLZ.iterator();
        while (it2.hasNext()) {
            NLETrackSlot next2 = it2.next();
            NLETrackSlot nLETrackSlot = next2;
            if (nLETrackSlot.hasExtra("slot_extra_is_import_from_album") && Boolean.parseBoolean(nLETrackSlot.getExtra("slot_extra_is_import_from_album"))) {
                arrayList4.add(next2);
            }
        }
        ArrayList arrayList5 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList4, 10));
        Iterator it3 = arrayList4.iterator();
        while (it3.hasNext()) {
            NLETrackSlot nLETrackSlot2 = (NLETrackSlot) it3.next();
            Intrinsics.checkNotNull(nLETrackSlot2);
            arrayList5.add(C0S73.LIZIZ(nLETrackSlot2));
        }
        advanceEditorModel.setAlbumUploadVideoSegments(CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList5));
        NLEModel nLEModelLJIIIZ = interfaceC741680SwN.getEditor().LIZ.LJIIIZ();
        ArrayList<NLETrack> arrayListLJJLIIIJL = nLEModelLJIIIZ.LJJLIIIJL();
        Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJL, "getTracks(...)");
        ArrayList arrayList6 = new ArrayList();
        Iterator<NLETrack> it4 = arrayListLJJLIIIJL.iterator();
        while (it4.hasNext()) {
            NLETrack next3 = it4.next();
            NLETrack nLETrack = next3;
            Intrinsics.checkNotNull(nLETrack);
            if (C721520SBv.LJIILIIL(nLETrack) || C721520SBv.LJIIL(nLETrack)) {
                arrayList6.add(next3);
            }
        }
        boolean z6 = !arrayList6.isEmpty();
        ArrayList<NLETrackSlot> arrayListLJJLIIIJLLLLLLLZ2 = nLEModelLJIIIZ.LJJJLL().LJJLIIIJLLLLLLLZ();
        Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJLLLLLLLZ2, "getSlots(...)");
        if ((arrayListLJJLIIIJLLLLLLLZ2 instanceof Collection) && arrayListLJJLIIIJLLLLLLLZ2.isEmpty()) {
            z3 = false;
        } else {
            Iterator<NLETrackSlot> it5 = arrayListLJJLIIIJLLLLLLLZ2.iterator();
            while (it5.hasNext()) {
                NLESegmentAudio nLESegmentAudioDynamicCast = NLESegmentAudio.dynamicCast((NLENode) it5.next().LJJLIIIJILLIZJL());
                if (nLESegmentAudioDynamicCast != null && nLESegmentAudioDynamicCast.getVolume() > 0.0f) {
                    z3 = true;
                    break;
                }
            }
            z3 = false;
        }
        if (z6 && z3) {
            z4 = true;
        } else {
            z4 = false;
        }
        advanceEditorModel.setNeedExtractAudioFrames(z4);
        ArrayList<NLETrackSlot> arrayListLJJLIIIJLLLLLLLZ3 = interfaceC741680SwN.getEditor().LIZ.LJIIIZ().LJJJLL().LJJLIIIJLLLLLLLZ();
        Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJLLLLLLLZ3, "getSlots(...)");
        ArrayList arrayList7 = new ArrayList();
        Iterator<NLETrackSlot> it6 = arrayListLJJLIIIJLLLLLLLZ3.iterator();
        while (it6.hasNext()) {
            NLETrackSlot next4 = it6.next();
            if (next4.hasExtra("slot_extra_transition_effect_id")) {
                arrayList7.add(next4);
            }
        }
        ArrayList arrayList8 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList7, 10));
        Iterator it7 = arrayList7.iterator();
        while (it7.hasNext()) {
            arrayList8.add(((NLENode) it7.next()).getExtra("slot_extra_transition_effect_id"));
        }
        advanceEditorModel.setTransitionEffectList(C505120Jkh.LIZIZ(CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList8)));
        NLEModel nLEModelLJIIIZ2 = interfaceC741680SwN.getEditor().LIZ.LJIIIZ();
        ArrayList arrayList9 = new ArrayList();
        ArrayList<NLETrack> arrayListLJJLIIIJL2 = nLEModelLJIIIZ2.LJJLIIIJL();
        Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJL2, "getTracks(...)");
        ArrayList arrayList10 = new ArrayList();
        Iterator<NLETrack> it8 = arrayListLJJLIIIJL2.iterator();
        while (it8.hasNext()) {
            NLETrack next5 = it8.next();
            NLETrack nLETrack2 = next5;
            Intrinsics.checkNotNull(nLETrack2);
            if (C721520SBv.LJIILIIL(nLETrack2)) {
                arrayList10.add(next5);
            }
        }
        Iterator it9 = arrayList10.iterator();
        while (it9.hasNext()) {
            ArrayList<NLETrackSlot> arrayListLJJLIIIJLLLLLLLZ4 = ((NLETrack) it9.next()).LJJLIIIJLLLLLLLZ();
            Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJLLLLLLLZ4, "getSlots(...)");
            Iterator<NLETrackSlot> it10 = arrayListLJJLIIIJLLLLLLLZ4.iterator();
            while (it10.hasNext()) {
                NLETrackSlot next6 = it10.next();
                if (next6.hasExtra("slot_extra_music_id")) {
                    String extra = next6.getExtra("slot_extra_music_id");
                    Intrinsics.checkNotNullExpressionValue(extra, "getExtra(...)");
                    arrayList9.add(extra);
                }
            }
        }
        advanceEditorModel.setMusicList(C722850SGy.LIZJ(arrayList9));
        NLEModel nLEModelLJIIIZ3 = interfaceC741680SwN.getEditor().LIZ.LJIIIZ();
        ArrayList arrayList11 = new ArrayList();
        ArrayList<NLETrack> arrayListLJJLIIIJL3 = nLEModelLJIIIZ3.LJJLIIIJL();
        Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJL3, "getTracks(...)");
        ArrayList arrayList12 = new ArrayList();
        Iterator<NLETrack> it11 = arrayListLJJLIIIJL3.iterator();
        while (it11.hasNext()) {
            NLETrack next7 = it11.next();
            NLETrack nLETrack3 = next7;
            Intrinsics.checkNotNull(nLETrack3);
            if (C721520SBv.LJIIL(nLETrack3)) {
                arrayList12.add(next7);
            }
        }
        Iterator it12 = arrayList12.iterator();
        while (it12.hasNext()) {
            ArrayList<NLETrackSlot> arrayListLJJLIIIJLLLLLLLZ5 = ((NLETrack) it12.next()).LJJLIIIJLLLLLLLZ();
            Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJLLLLLLLZ5, "getSlots(...)");
            Iterator<NLETrackSlot> it13 = arrayListLJJLIIIJLLLLLLLZ5.iterator();
            while (it13.hasNext()) {
                NLETrackSlot next8 = it13.next();
                if (next8.hasExtra("slot_extra_music_id")) {
                    String extra2 = next8.getExtra("slot_extra_music_id");
                    Intrinsics.checkNotNullExpressionValue(extra2, "getExtra(...)");
                    arrayList11.add(extra2);
                }
            }
        }
        advanceEditorModel.setAdvanceBgm((Music) CollectionsKt___CollectionsKt.firstOrNull(C722850SGy.LIZJ(arrayList11)));
        advanceEditorModel.setAdvanceMusicTrackJson(interfaceC741680SwN.getEditor().LJIIJJI().LLIIIJ(null, CollectionsKt__CollectionsKt.listOf((Object[]) new AudioParams.Type[]{AudioParams.Type.BGM, AudioParams.Type.EDITOR_MUSIC})));
        if (!z) {
            if (!advanceEditorModel.isAdvancedEdit()) {
                NLEModel nLEModelLJIIIZ4 = interfaceC741680SwN.getEditor().LIZ.LJIIIZ();
                Intrinsics.checkNotNullExpressionValue(nLEModelLJIIIZ4, "getModel(...)");
                if (!C712140Rpp.LJIIJ(nLEModelLJIIIZ4) && !z2) {
                    z5 = false;
                }
            }
            advanceEditorModel.setAdvancedEdit(z5);
        }
        NLEModel nLEModelLJIIIZ5 = interfaceC741680SwN.getEditor().LIZ.LJIIIZ();
        if (nLEModelLJIIIZ5.hasExtra("model_extra_advanced_edit_mode")) {
            String extra3 = nLEModelLJIIIZ5.getExtra("model_extra_advanced_edit_mode");
            Intrinsics.checkNotNullExpressionValue(extra3, "getExtra(...)");
            i2 = Integer.parseInt(extra3);
        } else {
            i2 = 0;
        }
        advanceEditorModel.setEditMode(i2);
        advanceEditorModel.setReshootIsFromAdvancedEdit(false);
        advanceEditorModel.setAdvancedEditCheckPointDraft(Boolean.TRUE);
        if (!z) {
            C721230SAs.LJIIIZ = null;
            ((ArrayList) C721230SAs.LJIIJJI).clear();
            CreationData creationData = C701690RXo.LJ().LJIILJJIL;
            if (creationData != null) {
                aDVEditorLegacyLogicComponent.getCreationData().setShootModel(creationData.getShootModel());
                aDVEditorLegacyLogicComponent.getCreationData().setRecordPropModel(creationData.getRecordPropModel());
                aDVEditorLegacyLogicComponent.getCreationData().setEditChallengeModel(creationData.getEditChallengeModel());
                aDVEditorLegacyLogicComponent.getCreationData().getEditContextModel().setContainbackgroundvideo(C701690RXo.LJ().LJIILJJIL.getEditContextModel().getContainbackgroundvideo());
                aDVEditorLegacyLogicComponent.getCreationData().setSafeData(C701690RXo.LJ().LJIILJJIL.getSafeData());
            }
            C701690RXo.LJ().LJIILJJIL = null;
        }
    }
}
