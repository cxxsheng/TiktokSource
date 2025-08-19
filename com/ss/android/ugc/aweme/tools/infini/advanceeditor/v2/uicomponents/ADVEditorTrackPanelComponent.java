package com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.uicomponents;

import X.AbstractC1827320xXj;
import X.AbstractC2274651Dts;
import X.AnonymousClass0111;
import X.C0K3N;
import X.C0SI7;
import X.C0SKQ;
import X.C0SKR;
import X.C0SM9;
import X.C0SOB;
import X.C0SP5;
import X.C0SP9;
import X.C0SPE;
import X.C0SPH;
import X.C0SPX;
import X.C0SQF;
import X.C0SQG;
import X.C0SQH;
import X.C0SQI;
import X.C0SQJ;
import X.C0SQK;
import X.C0SQL;
import X.C0SQQ;
import X.C0SQT;
import X.C0SSD;
import X.C0TM2;
import X.C1827300xXh;
import X.C1G59;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C692300Qyv;
import X.C694510R5y;
import X.C712910Rr4;
import X.C716190RwM;
import X.C718060RzN;
import X.C721520SBv;
import X.C722920SHf;
import X.C724450SNc;
import X.C724850SOq;
import X.C724940SOz;
import X.C759160TjT;
import X.C762070ToA;
import X.InterfaceC1369110lcg;
import X.InterfaceC1882870yzK;
import X.InterfaceC680210QfQ;
import X.InterfaceC724950SPa;
import X.InterfaceC725170SPw;
import X.InterfaceC725620SRp;
import X.InterfaceC732090Sgu;
import X.InterfaceC744940T3x;
import Y.AComparatorS70S0000000_17;
import Y.AObjectS287S0100000_17;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.als.ui.UISlotComponent;
import com.bytedance.ies.nle.editor_jni.NLEEditorListener;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLENode;
import com.bytedance.ies.nle.editor_jni.NLESeekFlag;
import com.bytedance.ies.nle.editor_jni.NLESegmentVideo;
import com.bytedance.ies.nle.editor_jni.NLETimeSpaceNode;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.adveditor.ADVEditorExtKt;
import com.ss.android.ugc.aweme.adveditor.ADVEditorSupportSoundEffect;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.EditMode;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniAdvanceEditorData;
import com.ss.android.ugc.aweme.shortvideo.infini.SimpleNLETrackSlotData;
import com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.logiccomponent.ADVEditorLegacyApi;
import com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.scenes.SetNleFrom;
import com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.scenes.TrackPanelScene;
import com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.textsticker.ADVEditorStickerApi;
import com.ss.android.ugc.aweme.tools.infini.core.undo.UndoRedoApi;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.aweme.tools.infini.filter.FilterPanelTab;
import com.ss.android.ugc.aweme.tools.infini.filter.InfiniFilterApi;
import com.ss.android.ugc.gamora.editor.v2.sticker.core.EditStickerAdaptApi;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import com.ss.ugc.android.editor.core.NLEEditorContext;
import com.ss.ugc.android.editor.track.MainTrackBottomRightIconType;
import com.ss.ugc.android.editor.track.fuctiontrack.TrackPanelSlotType;
import com.ss.ugc.android.editor.track.widget.TrackStyle;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS315S0000000_17;
import kotlin.jvm.internal.AFLambdaS373S0000000_17;
import kotlin.jvm.internal.ALambdaS490S0200000_17;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.ALambdaS87S0110000_17;
import kotlin.jvm.internal.ALambdaS8S0120000_17;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.reflect.KProperty;

/* loaded from: classes10.dex */
public final class ADVEditorTrackPanelComponent extends UISlotComponent<C0SPE, TrackPanelScene, C0SSD, C0SP5> implements InterfaceC1882870yzK, C0SPE, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] D;
    public final C680160QfL A;
    public final Lazy B;
    public final String C;
    public final ObjectContainer a;
    public final C680150QfK b;
    public final C680150QfK c;
    public final C680150QfK d;
    public final C680150QfK e;
    public final C680150QfK f;
    public final C680150QfK g;
    public final C680160QfL h;
    public final C680160QfL i;
    public final C680150QfK j;
    public final C680160QfL k;
    public final C680160QfL l;

    /* renamed from: m, reason: collision with root package name */
    public final C680150QfK f13162m;
    public final C680150QfK n;
    public final C680150QfK o;
    public final C680160QfL p;
    public final C680160QfL q;
    public NLETrackSlot r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public int f13163t;
    public final Lazy u;
    public final Lazy v;
    public final Lazy w;
    public final C692300Qyv<C0SQK> x;
    public final C694510R5y<String> y;
    public EditMode z;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return this.C;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.ADV_EDITOR_PAGE;
    }

    @Override // com.bytedance.als.ui.UISlotComponent
    public final int getHideAnimationRes() {
        return R.anim.__res_0x7f01043e;
    }

    @Override // com.bytedance.als.ui.UISlotComponent
    public final int getShowAnimationRes() {
        return R.anim.__res_0x7f01043d;
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C0SSD> getDefaultStates() {
        return new ALambdaS848S0100000_17(this, 438);
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C0SP5> getSceneActions() {
        return new ALambdaS848S0100000_17(this, 442);
    }

    public final InfiniFilterApi B0() {
        return (InfiniFilterApi) this.h.getValue(this, D[6]);
    }

    public final C0SPH D0() {
        return (C0SPH) this.f13162m.getValue(this, D[11]);
    }

    public final InterfaceC724950SPa E0() {
        return (InterfaceC724950SPa) this.A.getValue(this, D[16]);
    }

    public final InfiniWindowsPreviewApi F0() {
        return (InfiniWindowsPreviewApi) this.b.getValue(this, D[0]);
    }

    public final ADVEditorLegacyApi I0() {
        return (ADVEditorLegacyApi) this.d.getValue(this, D[2]);
    }

    @Override // X.C0SPE
    public final EditMode Js0() {
        return getState().LIZIZ.LJ;
    }

    @Override // X.C0SPE
    public final EditMode OM0() {
        return getState().LIZIZ.LJ;
    }

    @Override // X.C0SPE
    public final C0SQF Yd1() {
        return getState().LIZIZ;
    }

    @Override // X.C0SPE
    public final void f0() {
        setState(AFLambdaS373S0000000_17.get$arr$(133));
    }

    public final CreationData getCreationData() {
        return (CreationData) this.f.getValue(this, D[4]);
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onPause() {
        C718060RzN tag = C718060RzN.LIZIZ;
        int i = C1G59.LIZ;
        Intrinsics.checkNotNullParameter(tag, "tag");
        super.onPause();
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onResume() {
        C718060RzN tag = C718060RzN.LIZIZ;
        int i = C1G59.LIZ;
        Intrinsics.checkNotNullParameter(tag, "tag");
        super.onResume();
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onStart() {
        C718060RzN tag = C718060RzN.LIZIZ;
        int i = C1G59.LIZ;
        Intrinsics.checkNotNullParameter(tag, "tag");
        super.onStart();
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onStop() {
        C718060RzN tag = C718060RzN.LIZIZ;
        int i = C1G59.LIZ;
        Intrinsics.checkNotNullParameter(tag, "tag");
        super.onStop();
    }

    @Override // X.C0SPE
    public final void p21() {
        if (!ADVEditorSupportSoundEffect.LIZ()) {
            return;
        }
        setState(new ALambdaS901S0100000_17(this, 388));
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onDestroy() {
        C718060RzN tag = C718060RzN.LIZIZ;
        int i = C1G59.LIZ;
        Intrinsics.checkNotNullParameter(tag, "tag");
        super.onDestroy();
        if (D0().lm0()) {
            D0().TW0((C0SP9) this.v.getValue());
            ((UndoRedoApi) this.o.getValue(this, D[13])).yX((C0SM9) this.w.getValue());
        } else {
            C722920SHf.LJIIIZ(I0().f40()).removeConsumer((NLEEditorListener) this.u.getValue());
        }
        C0SKQ.LIZ = null;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(ADVEditorTrackPanelComponent.class, "infiniPreviewApi", "getInfiniPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(ADVEditorTrackPanelComponent.class, "infiniPerfComponentApi", "getInfiniPerfComponentApi()Lcom/ss/android/ugc/aweme/tools/infini/perf/InfiniPerfComponentApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(ADVEditorTrackPanelComponent.class, "legacyLogicApi", "getLegacyLogicApi()Lcom/ss/android/ugc/aweme/tools/infini/advanceeditor/v2/logiccomponent/ADVEditorLegacyApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(ADVEditorTrackPanelComponent.class, "fragmentActivity", "getFragmentActivity()Landroidx/fragment/app/FragmentActivity;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(ADVEditorTrackPanelComponent.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(ADVEditorTrackPanelComponent.class, "musicPanelApi", "getMusicPanelApi()Lcom/ss/android/ugc/aweme/tools/infini/advanceeditor/v2/uicomponents/ADVEditorMusicPanelApi;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(ADVEditorTrackPanelComponent.class, "advFilterApi", "getAdvFilterApi()Lcom/ss/android/ugc/aweme/tools/infini/filter/InfiniFilterApi;", 0);
        Reflection.property1(propertyReference1Impl7);
        PropertyReference1Impl propertyReference1Impl8 = new PropertyReference1Impl(ADVEditorTrackPanelComponent.class, "adjustmentApi", "getAdjustmentApi()Lcom/ss/android/ugc/aweme/tools/infini/adjust/InfiniAdjustmentApi;", 0);
        Reflection.property1(propertyReference1Impl8);
        PropertyReference1Impl propertyReference1Impl9 = new PropertyReference1Impl(ADVEditorTrackPanelComponent.class, "editStickerApi", "getEditStickerApi()Lcom/ss/android/ugc/gamora/editor/v2/sticker/core/EditStickerAdaptApi;", 0);
        Reflection.property1(propertyReference1Impl9);
        PropertyReference1Impl propertyReference1Impl10 = new PropertyReference1Impl(ADVEditorTrackPanelComponent.class, "stickerAbilityApi", "getStickerAbilityApi()Lcom/ss/android/ugc/aweme/tools/infini/advanceeditor/v2/textsticker/ADVEditorStickerApi;", 0);
        Reflection.property1(propertyReference1Impl10);
        PropertyReference1Impl propertyReference1Impl11 = new PropertyReference1Impl(ADVEditorTrackPanelComponent.class, "stickerApi", "getStickerApi()Lcom/ss/android/ugc/aweme/tools/infini/advanceeditor/v2/textsticker/ADVEditorStickerApi;", 0);
        Reflection.property1(propertyReference1Impl11);
        PropertyReference1Impl propertyReference1Impl12 = new PropertyReference1Impl(ADVEditorTrackPanelComponent.class, "advanceEditorApi", "getAdvanceEditorApi()Lcom/ss/android/ugc/aweme/tools/infini/advanceeditor/InfiniAdvanceEditorApi;", 0);
        Reflection.property1(propertyReference1Impl12);
        PropertyReference1Impl propertyReference1Impl13 = new PropertyReference1Impl(ADVEditorTrackPanelComponent.class, "advEditorMobData", "getAdvEditorMobData()Lcom/ss/android/ugc/aweme/tools/infini/advanceeditor/v2/bean/AdvEditorMobData;", 0);
        Reflection.property1(propertyReference1Impl13);
        PropertyReference1Impl propertyReference1Impl14 = new PropertyReference1Impl(ADVEditorTrackPanelComponent.class, "undoRedoApi", "getUndoRedoApi()Lcom/ss/android/ugc/aweme/tools/infini/core/undo/UndoRedoApi;", 0);
        Reflection.property1(propertyReference1Impl14);
        PropertyReference1Impl propertyReference1Impl15 = new PropertyReference1Impl(ADVEditorTrackPanelComponent.class, "effectLogicApi", "getEffectLogicApi()Lcom/ss/android/ugc/aweme/tools/infini/advanceeditor/v2/logiccomponent/ADVEditorEffectLogicApi;", 0);
        Reflection.property1(propertyReference1Impl15);
        PropertyReference1Impl propertyReference1Impl16 = new PropertyReference1Impl(ADVEditorTrackPanelComponent.class, "audioPlayApi", "getAudioPlayApi()Lcom/ss/android/ugc/aweme/tools/infini/core/audio/AudioPlayApi;", 0);
        Reflection.property1(propertyReference1Impl16);
        PropertyReference1Impl propertyReference1Impl17 = new PropertyReference1Impl(ADVEditorTrackPanelComponent.class, "bottomBarApi", "getBottomBarApi()Lcom/ss/android/ugc/aweme/tools/infini/advanceeditor/v2/uicomponents/ADVEditorBottomBarAPIV2;", 0);
        Reflection.property1(propertyReference1Impl17);
        D = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7, propertyReference1Impl8, propertyReference1Impl9, propertyReference1Impl10, propertyReference1Impl11, propertyReference1Impl12, propertyReference1Impl13, propertyReference1Impl14, propertyReference1Impl15, propertyReference1Impl16, propertyReference1Impl17};
    }

    @Override // com.bytedance.als.ui.UISlotComponent, com.bytedance.als.LogicComponent
    public final void onCreate() {
        C762070ToA c762070ToAXB;
        MutableLiveData mutableLiveDataNh0;
        MutableLiveData mutableLiveDataSN;
        LiveData<FilterPanelTab> currentTab;
        LiveData<Unit> liveDataV8;
        LiveData<Boolean> liveDataLIZLLL;
        C718060RzN tag = C718060RzN.LIZIZ;
        int i = C1G59.LIZ;
        Intrinsics.checkNotNullParameter(tag, "tag");
        super.onCreate();
        NLEEditorContext nLEEditorContextF40 = I0().f40();
        if (!D0().lm0()) {
            C722920SHf.LJIIIZ(nLEEditorContextF40).addConsumer((NLEEditorListener) this.u.getValue());
        }
        C722920SHf.LIZIZ(nLEEditorContextF40, "delete_slot_event").observe(this, new AObjectS287S0100000_17(this, 83));
        C722920SHf.LIZIZ(nLEEditorContextF40, "video_position_event").observe(this, new C0K3N(new ALambdaS490S0200000_17(nLEEditorContextF40, this, 128)));
        C722920SHf.LIZIZ(nLEEditorContextF40, "panel_bounce_event").observe(this, new C0K3N(new ALambdaS901S0100000_17(this, 382)));
        I0().mC().observe(this, new AObjectS287S0100000_17(this, 84));
        C680150QfK c680150QfK = this.o;
        KProperty<?>[] kPropertyArr = D;
        ((UndoRedoApi) c680150QfK.getValue(this, kPropertyArr[13])).zb0((C0SM9) this.w.getValue());
        D0().o30((C0SP9) this.v.getValue());
        if (CreationReviewerExtKt.p(getCreationData())) {
            InfiniFilterApi infiniFilterApiB0 = B0();
            if (infiniFilterApiB0 != null && (liveDataLIZLLL = infiniFilterApiB0.LIZLLL()) != null) {
                liveDataLIZLLL.observe(this, new C0K3N(new ALambdaS901S0100000_17(this, 383)));
            }
            InfiniFilterApi infiniFilterApiB02 = B0();
            if (infiniFilterApiB02 != null && (liveDataV8 = infiniFilterApiB02.V8()) != null) {
                liveDataV8.observe(this, new C0K3N(new ALambdaS901S0100000_17(this, 384)));
            }
            InfiniFilterApi infiniFilterApiB03 = B0();
            if (infiniFilterApiB03 != null && (currentTab = infiniFilterApiB03.getCurrentTab()) != null) {
                currentTab.observe(this, new C0K3N(new ALambdaS901S0100000_17(this, 385)));
            }
            InterfaceC1369110lcg interfaceC1369110lcg = (InterfaceC1369110lcg) this.i.getValue(this, kPropertyArr[7]);
            if (interfaceC1369110lcg != null && (mutableLiveDataSN = interfaceC1369110lcg.SN()) != null) {
                mutableLiveDataSN.observe(this, new C0K3N(new ALambdaS901S0100000_17(this, 386)));
            }
            InterfaceC1369110lcg interfaceC1369110lcg2 = (InterfaceC1369110lcg) this.i.getValue(this, kPropertyArr[7]);
            if (interfaceC1369110lcg2 != null && (mutableLiveDataNh0 = interfaceC1369110lcg2.nh0()) != null) {
                mutableLiveDataNh0.observe(this, new C0K3N(new ALambdaS901S0100000_17(this, 387)));
            }
        }
        InterfaceC725620SRp interfaceC725620SRp = (InterfaceC725620SRp) this.q.getValue(this, kPropertyArr[15]);
        if (interfaceC725620SRp != null && (c762070ToAXB = interfaceC725620SRp.XB()) != null) {
            c762070ToAXB.observe(this, new C0K3N(new ALambdaS901S0100000_17(this, 379)));
        }
    }

    @Override // X.C0SPE
    public final void Dy0(TrackStyle style) {
        Intrinsics.checkNotNullParameter(style, "style");
        setState(new ALambdaS901S0100000_17(style, 376));
    }

    @Override // X.C0SPE
    public final void oh1(EditMode mode) {
        Intrinsics.checkNotNullParameter(mode, "mode");
        setState(new ALambdaS490S0200000_17(mode, this, 126));
    }

    public static void a1(List list) {
        int size = list.size();
        for (int i = 0; i < size; i++) {
            C0SKR c0skrLIZJ = C0SKR.LIZJ((C0SKR) list.get(i), i, null, 2);
            list.remove(i);
            list.add(i, c0skrLIZJ);
        }
    }

    public static List z0(NLEModel nLEModel) {
        ArrayList<NLETrack> arrayListLJJLIIIJL = nLEModel.LJJLIIIJL();
        Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJL, "getTracks(...)");
        ArrayList arrayList = new ArrayList();
        Iterator<NLETrack> it = arrayListLJJLIIIJL.iterator();
        while (it.hasNext()) {
            NLETrack next = it.next();
            NLETrack nLETrack = next;
            if (!nLETrack.LJJLIIIJ()) {
                Intrinsics.checkNotNull(nLETrack);
                if (ADVEditorExtKt.LIZJ(nLETrack) != null) {
                    arrayList.add(next);
                }
            }
        }
        return CollectionsKt___CollectionsKt.sortedWith(arrayList, new AComparatorS70S0000000_17(16));
    }

    public final boolean A0(EditMode editMode) {
        Boolean boolValueOf;
        InterfaceC744940T3x editModel = I0().getEditModel();
        if (editModel != null) {
            boolValueOf = Boolean.valueOf(editModel.tq());
        } else {
            boolValueOf = null;
        }
        if (C759160TjT.LIZLLL(boolValueOf) || ((editModel != null && C0TM2.LIZLLL(editModel)) || CreationReviewerExtKt.j(getCreationData()) || !CreationReviewerExtKt.LIZLLL(getCreationData()) || editMode == EditMode.SPLIT_EDIT)) {
            return false;
        }
        return true;
    }

    public final boolean O0(EditMode editMode) {
        if (!D0().lm0() || (I0().f40().getMainTrack().LJJLIIIJLLLLLLLZ().size() > 1 && editMode != EditMode.SPLIT_EDIT)) {
            return true;
        }
        return false;
    }

    public final void W0(boolean z) {
        if (z) {
            F0().r5().getEditor().LJIJJ.invoke().LJ().LJJLIIIJ();
        }
        this.x.LJFF(new C0SQK());
    }

    public final boolean P0(EditMode editMode) {
        InterfaceC744940T3x editModel = I0().getEditModel();
        if ((editModel != null && C0TM2.LIZLLL(editModel)) || CreationReviewerExtKt.j(getCreationData())) {
            return false;
        }
        if (editMode != EditMode.MUSIC && editMode != EditMode.MUSIC_SPLIT) {
            return false;
        }
        if (!((C0SQT) ADVEditorSupportSoundEffect.LIZ.getValue()).LIZJ()) {
            ArrayList<NLETrack> arrayListLJJLIIIJL = F0().r5().getEditor().LIZ.LJIIIZ().LJJLIIIJL();
            Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJL, "getTracks(...)");
            Iterator<NLETrack> it = arrayListLJJLIIIJL.iterator();
            while (it.hasNext()) {
                NLETrack next = it.next();
                ArrayList<NLETrackSlot> arrayListLJJLIIIJLLLLLLLZ = next.LJJLIIIJLLLLLLLZ();
                Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJLLLLLLLZ, "getSlots(...)");
                Iterator<NLETrackSlot> it2 = arrayListLJJLIIIJLLLLLLLZ.iterator();
                while (it2.hasNext()) {
                    NLETrackSlot next2 = it2.next();
                    Intrinsics.checkNotNull(next);
                    if (ADVEditorExtKt.LIZJ(next) == TrackPanelSlotType.MUSIC) {
                        Intrinsics.checkNotNull(next2);
                        if (!C721520SBv.LJIIZILJ(next2)) {
                            return false;
                        }
                    }
                }
            }
        }
        return true;
    }

    public final C0SQQ N0(EditMode editMode) {
        FilterPanelTab value;
        LiveData<Boolean> liveDataLIZLLL;
        boolean z;
        boolean z2;
        LiveData<FilterPanelTab> currentTab;
        if (editMode == EditMode.SPLIT_EDIT) {
            InfiniFilterApi infiniFilterApiB0 = B0();
            if (infiniFilterApiB0 == null || (currentTab = infiniFilterApiB0.getCurrentTab()) == null || (value = currentTab.getValue()) == null) {
                value = FilterPanelTab.FILTER;
            }
            InfiniFilterApi infiniFilterApiB02 = B0();
            if (infiniFilterApiB02 != null && (liveDataLIZLLL = infiniFilterApiB02.LIZLLL()) != null && Intrinsics.areEqual(liveDataLIZLLL.getValue(), Boolean.TRUE)) {
                if (value == FilterPanelTab.FILTER) {
                    MainTrackBottomRightIconType mainTrackBottomRightIconType = MainTrackBottomRightIconType.FILTER;
                    List<InterfaceC732090Sgu> listLLJ = F0().r5().getEditor().LJIIJ().LLJ();
                    LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLLJ, 10)), 16));
                    Iterator<T> it = listLLJ.iterator();
                    while (it.hasNext()) {
                        String strLJJIJIIJI = ((InterfaceC732090Sgu) it.next()).LJJIJIIJI();
                        Iterator<T> it2 = F0().r5().getEditor().LJIIIIZZ().LJJIIJZLJL().iterator();
                        while (true) {
                            if (!it2.hasNext()) {
                                break;
                            }
                            Object next = it2.next();
                            if (Intrinsics.areEqual(((C712910Rr4) next).LIZIZ, strLJJIJIIJI)) {
                                if (next != null) {
                                    z2 = true;
                                }
                            }
                        }
                        z2 = false;
                        Pair pair = TuplesKt.to(strLJJIJIIJI, Boolean.valueOf(z2));
                        linkedHashMap.put(pair.getFirst(), pair.getSecond());
                    }
                    return new C0SQQ(mainTrackBottomRightIconType, linkedHashMap);
                }
                MainTrackBottomRightIconType mainTrackBottomRightIconType2 = MainTrackBottomRightIconType.ADJUST;
                List<InterfaceC732090Sgu> listLLJ2 = F0().r5().getEditor().LJIIJ().LLJ();
                LinkedHashMap linkedHashMap2 = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLLJ2, 10)), 16));
                Iterator<T> it3 = listLLJ2.iterator();
                while (it3.hasNext()) {
                    String strLJJIJIIJI2 = ((InterfaceC732090Sgu) it3.next()).LJJIJIIJI();
                    List<C712910Rr4> listLJJLIL = F0().r5().getEditor().LIZJ().LJJLIL(strLJJIJIIJI2);
                    if ((listLJJLIL instanceof Collection) && listLJJLIL.isEmpty()) {
                        z = false;
                    } else {
                        Iterator<T> it4 = listLJJLIL.iterator();
                        while (it4.hasNext()) {
                            if (((C712910Rr4) it4.next()).LJIIIZ != 0.0f) {
                                z = true;
                                break;
                            }
                        }
                        z = false;
                    }
                    Pair pair2 = TuplesKt.to(strLJJIJIIJI2, Boolean.valueOf(z));
                    linkedHashMap2.put(pair2.getFirst(), pair2.getSecond());
                }
                return new C0SQQ(mainTrackBottomRightIconType2, linkedHashMap2);
            }
            return new C0SQQ(null, MapsKt__MapsKt.emptyMap());
        }
        return new C0SQQ(null, MapsKt__MapsKt.emptyMap());
    }

    public static void s0(List list, Map map) {
        if (map.isEmpty()) {
            return;
        }
        ArrayList arrayList = (ArrayList) list;
        arrayList.add(new C0SKR(arrayList.size(), map));
    }

    @Override // X.C0SPE
    public final void EG0(String slotUUID, TrackStyle style) {
        Intrinsics.checkNotNullParameter(slotUUID, "slotUUID");
        Intrinsics.checkNotNullParameter(style, "style");
        NLETrackSlot nLETrackSlotLJIIIIZZ = C721520SBv.LJIIIIZZ(getState().LIZ.LIZIZ, slotUUID);
        if (nLETrackSlotLJIIIIZZ != null) {
            setState(new ALambdaS490S0200000_17(nLETrackSlotLJIIIIZZ, style, NitaOptAB.OPEN_ALL));
        }
    }

    @Override // X.C0SPE
    public final void OO0(boolean z, C1827300xXh from) {
        Intrinsics.checkNotNullParameter(from, "from");
        if (from instanceof AbstractC1827320xXj) {
            C722920SHf.LJIJI(I0().f40(), "is_bottom_panel_showing", Boolean.valueOf(!z));
            return;
        }
        throw new NoWhenBranchMatchedException();
    }

    public final void X0(String str, boolean z) {
        this.x.LJFF(new C0SQK());
        if (z) {
            F0().r5().getEditor().LJIJJ.invoke().LJ().LJLILLLLZI(str);
        }
    }

    public static List U0(NLEModel nLEModel, EditMode editMode) {
        List listZ0 = z0(nLEModel);
        ArrayList arrayList = new ArrayList();
        int i = 0;
        for (Object obj : listZ0) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            NLETrack nLETrack = (NLETrack) obj;
            TrackPanelSlotType trackPanelSlotTypeLIZJ = ADVEditorExtKt.LIZJ(nLETrack);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            ArrayList<NLETrackSlot> arrayListLJJLIIJ = nLETrack.LJJLIIJ();
            Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIJ, "getSortedSlots(...)");
            Iterator<NLETrackSlot> it = arrayListLJJLIIJ.iterator();
            while (it.hasNext()) {
                NLETrackSlot next = it.next();
                if (trackPanelSlotTypeLIZJ != null && ArraysKt___ArraysKt.contains(editMode.getIncludeType(), trackPanelSlotTypeLIZJ)) {
                    linkedHashMap.put(next, trackPanelSlotTypeLIZJ);
                }
            }
            if (!linkedHashMap.isEmpty()) {
                arrayList.add(new C0SKR(arrayList.size(), linkedHashMap));
            }
            i = i2;
        }
        return arrayList;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ADVEditorTrackPanelComponent(ObjectContainer diContainer, AbstractC2274651Dts parentScene) {
        super(parentScene);
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        this.a = diContainer;
        this.b = C680170QfM.LIZ(diContainer, InfiniWindowsPreviewApi.class);
        this.c = C680170QfM.LIZ(diContainer, C0SOB.class);
        this.d = C680170QfM.LIZ(diContainer, ADVEditorLegacyApi.class);
        this.e = C680170QfM.LIZ(diContainer, FragmentActivity.class);
        this.f = C680170QfM.LIZ(diContainer, CreationData.class);
        this.g = C680170QfM.LIZ(diContainer, C0SI7.class);
        this.h = C680170QfM.LIZIZ(diContainer, InfiniFilterApi.class);
        this.i = C680170QfM.LIZIZ(diContainer, InterfaceC1369110lcg.class);
        this.j = C680170QfM.LIZ(diContainer, EditStickerAdaptApi.class);
        this.k = C680170QfM.LIZIZ(diContainer, ADVEditorStickerApi.class);
        this.l = C680170QfM.LIZIZ(diContainer, ADVEditorStickerApi.class);
        this.f13162m = C680170QfM.LIZ(diContainer, C0SPH.class);
        this.n = C680170QfM.LIZ(diContainer, C724940SOz.class);
        this.o = C680170QfM.LIZ(diContainer, UndoRedoApi.class);
        this.p = C680170QfM.LIZIZ(diContainer, InterfaceC725170SPw.class);
        this.q = C680170QfM.LIZIZ(diContainer, InterfaceC725620SRp.class);
        this.f13163t = -1;
        this.u = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 439));
        this.v = LazyKt__LazyJVMKt.lazy(AFLambdaS315S0000000_17.get$arr$(264));
        this.w = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 441));
        this.x = new C692300Qyv<>(new C0SQK(0));
        this.y = new C694510R5y<>();
        this.A = C680170QfM.LIZIZ(diContainer, InterfaceC724950SPa.class);
        this.B = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 440));
        this.C = "ADVEditorTrackPanelComponent";
    }

    public static Pair T0(NLEModel nLEModel, EditMode editMode) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        LinkedHashMap linkedHashMap4 = new LinkedHashMap();
        for (NLETrack nLETrack : z0(nLEModel)) {
            TrackPanelSlotType trackPanelSlotTypeLIZJ = ADVEditorExtKt.LIZJ(nLETrack);
            ArrayList<NLETrackSlot> arrayListLJJLIIIJLLLLLLLZ = nLETrack.LJJLIIIJLLLLLLLZ();
            Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJLLLLLLLZ, "getSlots(...)");
            Iterator<NLETrackSlot> it = arrayListLJJLIIIJLLLLLLLZ.iterator();
            while (it.hasNext()) {
                NLETrackSlot next = it.next();
                if (trackPanelSlotTypeLIZJ != null) {
                    switch (C0SPX.LIZ[trackPanelSlotTypeLIZJ.ordinal()]) {
                        case -1:
                            break;
                        case 0:
                        default:
                            throw new NoWhenBranchMatchedException();
                        case 1:
                            linkedHashMap3.put(next, trackPanelSlotTypeLIZJ);
                            break;
                        case 2:
                            linkedHashMap2.put(next, trackPanelSlotTypeLIZJ);
                            break;
                        case 3:
                        case 4:
                        case 5:
                            linkedHashMap.put(next, trackPanelSlotTypeLIZJ);
                            break;
                        case 6:
                            linkedHashMap4.put(next, trackPanelSlotTypeLIZJ);
                            break;
                    }
                }
            }
        }
        switch (C0SPX.LIZIZ[editMode.ordinal()]) {
            case 1:
            case 6:
                break;
            case 2:
            case 3:
                s0(arrayList, linkedHashMap);
                s0(arrayList, linkedHashMap2);
                s0(arrayList, linkedHashMap4);
                break;
            case 4:
                s0(arrayList, linkedHashMap4);
                s0(arrayList2, linkedHashMap3);
                break;
            case 5:
                s0(arrayList, linkedHashMap);
                s0(arrayList, linkedHashMap2);
                s0(arrayList2, linkedHashMap3);
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        return TuplesKt.to(arrayList, arrayList2);
    }

    public static boolean u0(List list, C0SKR c0skr) {
        if (list.isEmpty()) {
            return true;
        }
        Iterator it = list.iterator();
        if (it.hasNext()) {
            long jLJ = ((NLETimeSpaceNode) it.next()).LJ();
            while (it.hasNext()) {
                long jLJ2 = ((NLETimeSpaceNode) it.next()).LJ();
                if (jLJ > jLJ2) {
                    jLJ = jLJ2;
                }
            }
            Iterator it2 = list.iterator();
            if (it2.hasNext()) {
                long jLIZLLL = ((NLETimeSpaceNode) it2.next()).LIZLLL();
                while (it2.hasNext()) {
                    long jLIZLLL2 = ((NLETimeSpaceNode) it2.next()).LIZLLL();
                    if (jLIZLLL < jLIZLLL2) {
                        jLIZLLL = jLIZLLL2;
                    }
                }
                List<NLETrackSlot> listLIZ = c0skr.LIZ();
                boolean z = false;
                if (!(listLIZ instanceof Collection) || !listLIZ.isEmpty()) {
                    for (NLETimeSpaceNode nLETimeSpaceNode : listLIZ) {
                        long jLJ3 = nLETimeSpaceNode.LJ();
                        if (jLJ > jLJ3 || jLJ3 >= jLIZLLL) {
                            long j = jLJ + 1;
                            long jLIZLLL3 = nLETimeSpaceNode.LIZLLL();
                            if (j > jLIZLLL3 || jLIZLLL3 > jLIZLLL) {
                                long jLJ4 = nLETimeSpaceNode.LJ();
                                if (jLJ >= nLETimeSpaceNode.LIZLLL() || jLJ4 > jLJ) {
                                    long jLJ5 = nLETimeSpaceNode.LJ() + 1;
                                    if (jLIZLLL > nLETimeSpaceNode.LIZLLL() || jLJ5 > jLIZLLL) {
                                    }
                                }
                            }
                        }
                        z = true;
                    }
                }
                return !z;
            }
            throw new NoSuchElementException();
        }
        throw new NoSuchElementException();
    }

    public static InfiniAdvanceEditorData V0(Map map, InfiniAdvanceEditorData infiniAdvanceEditorData) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : map.entrySet()) {
            Object key = entry.getKey();
            Iterable iterable = (Iterable) entry.getValue();
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(iterable, 10));
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                Map<NLETrackSlot, TrackPanelSlotType> map2 = ((C0SKR) it.next()).LIZIZ;
                ArrayList arrayList2 = new ArrayList(map2.size());
                Iterator<Map.Entry<NLETrackSlot, TrackPanelSlotType>> it2 = map2.entrySet().iterator();
                while (it2.hasNext()) {
                    arrayList2.add(it2.next().getKey().getUUID());
                }
                arrayList.add(CollectionsKt___CollectionsKt.toSet(arrayList2));
            }
            linkedHashMap.put(key, arrayList);
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        for (Map.Entry entry2 : map.entrySet()) {
            Object key2 = entry2.getKey();
            Iterable iterable2 = (Iterable) entry2.getValue();
            ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(iterable2, 10));
            Iterator it3 = iterable2.iterator();
            while (it3.hasNext()) {
                Map<NLETrackSlot, TrackPanelSlotType> map3 = ((C0SKR) it3.next()).LIZIZ;
                ArrayList arrayList4 = new ArrayList(map3.size());
                for (Map.Entry<NLETrackSlot, TrackPanelSlotType> entry3 : map3.entrySet()) {
                    arrayList4.add(new SimpleNLETrackSlotData(entry3.getKey().getUUID(), Long.valueOf(entry3.getKey().LJ()), Long.valueOf(entry3.getKey().LIZLLL())));
                }
                arrayList3.add(CollectionsKt___CollectionsKt.toSet(arrayList4));
            }
            linkedHashMap2.put(key2, arrayList3);
        }
        return infiniAdvanceEditorData.copy(linkedHashMap, linkedHashMap2);
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x014c A[Catch: Exception -> 0x0188, TRY_LEAVE, TryCatch #3 {Exception -> 0x0188, blocks: (B:21:0x0091, B:25:0x00a7, B:26:0x00ae, B:28:0x00b4, B:30:0x00bc, B:31:0x00bf, B:32:0x00c5, B:34:0x00cb, B:35:0x00d5, B:37:0x00db, B:39:0x00f9, B:42:0x010a, B:44:0x011d, B:46:0x0130, B:48:0x013f, B:49:0x014b, B:50:0x014c), top: B:162:0x0091 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.Map Q0(com.ss.android.ugc.aweme.shortvideo.infini.InfiniAdvanceEditorData r27, com.bytedance.ies.nle.editor_jni.NLEModel r28) throws java.lang.Exception {
        /*
            Method dump skipped, instructions count: 1058
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.uicomponents.ADVEditorTrackPanelComponent.Q0(com.ss.android.ugc.aweme.shortvideo.infini.InfiniAdvanceEditorData, com.bytedance.ies.nle.editor_jni.NLEModel):java.util.Map");
    }

    @Override // X.C0SPE
    public final void K3(C724450SNc playState, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(playState, "playState");
        setState(new ALambdaS8S0120000_17(playState, z, z2, 4));
    }

    public static boolean t0(Map map, List list, C0SQI c0sqi) {
        Object next;
        boolean z = true;
        if (c0sqi instanceof C0SQL) {
            ArrayList arrayList = (ArrayList) list;
            arrayList.add(new C0SKR(arrayList.size(), map));
        } else if (c0sqi instanceof C0SQJ) {
            Iterator it = list.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (u0(CollectionsKt___CollectionsKt.toList(map.keySet()), (C0SKR) next)) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            C0SKR c0skr = (C0SKR) next;
            if (c0skr != null) {
                Map mutableMap = MapsKt__MapsKt.toMutableMap(c0skr.LIZIZ);
                mutableMap.putAll(map);
                C0SKR c0skrLIZJ = C0SKR.LIZJ(c0skr, 0, mutableMap, 1);
                ArrayList arrayList2 = (ArrayList) list;
                int iIndexOf = arrayList2.indexOf(c0skr);
                if (iIndexOf != -1) {
                    arrayList2.remove(iIndexOf);
                    arrayList2.add(iIndexOf, c0skrLIZJ);
                    return true;
                }
            }
            z = false;
            if (((C0SQJ) c0sqi).LIZ) {
                return t0(map, list, C0SQL.LIZ);
            }
        } else {
            if (c0sqi instanceof C0SQH) {
                C0SQH c0sqh = (C0SQH) c0sqi;
                int i = c0sqh.LIZ;
                C0SKR c0skr2 = (C0SKR) CollectionsKt___CollectionsKt.getOrNull(list, i);
                if (c0skr2 != null && u0(CollectionsKt___CollectionsKt.toList(map.keySet()), c0skr2)) {
                    Map mutableMap2 = MapsKt__MapsKt.toMutableMap(c0skr2.LIZIZ);
                    mutableMap2.putAll(map);
                    C0SKR c0skrLIZJ2 = C0SKR.LIZJ(c0skr2, 0, mutableMap2, 1);
                    ArrayList arrayList3 = (ArrayList) list;
                    int iIndexOf2 = arrayList3.indexOf(c0skr2);
                    if (iIndexOf2 != -1) {
                        arrayList3.remove(iIndexOf2);
                        arrayList3.add(iIndexOf2, c0skrLIZJ2);
                        return true;
                    }
                }
                if (!c0sqh.LIZIZ || i < 0) {
                    return false;
                }
                ArrayList arrayList4 = (ArrayList) list;
                if (i > arrayList4.size()) {
                    return false;
                }
                arrayList4.add(i, new C0SKR(i, map));
                return true;
            }
            throw new NoWhenBranchMatchedException();
        }
        return z;
    }

    @Override // X.C0SPE
    public final void V70(boolean z, NLEModel nleModel, boolean z2, String from) throws Exception {
        SetNleFrom setNleFrom;
        Intrinsics.checkNotNullParameter(nleModel, "nleModel");
        Intrinsics.checkNotNullParameter(from, "from");
        C716190RwM c716190RwM = C716190RwM.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateNLEModel from ");
        sb.append(from);
        c716190RwM.LJIIJJI("ADVEditorTrackPanelComponent", StringBuilderCache.release(sb));
        if (D0().lm0()) {
            InfiniAdvanceEditorData advanceEditorData = F0().r5().getData().getAdvanceEditorData();
            if (z) {
                setNleFrom = SetNleFrom.INIT;
            } else {
                setNleFrom = SetNleFrom.UPDATE;
            }
            x0(setNleFrom, nleModel, advanceEditorData, z2);
            return;
        }
        setState(new ALambdaS87S0110000_17(z, nleModel, 9));
    }

    public final void x0(final SetNleFrom setNleFrom, final NLEModel nLEModel, InfiniAdvanceEditorData infiniAdvanceEditorData, final boolean z) throws Exception {
        NLETrackSlot nLETrackSlot;
        final Map mapQ0 = Q0(infiniAdvanceEditorData, nLEModel);
        final C0SQF c0sqf = getState().LIZIZ;
        final Pair pairT0 = T0(nLEModel, c0sqf.LJ);
        final NLEModel nLEModelLJJJJ = NLEModel.LJJJJ(nLEModel.getStage());
        F0().r5().getData().setAdvanceEditorData(V0(mapQ0, F0().r5().getData().getAdvanceEditorData()));
        setState(new Function1<C0SSD, C0SSD>() { // from class: com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.uicomponents.ADVEditorTrackPanelComponent$dispatchNLEChangeV2$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ C0SSD invoke(C0SSD c0ssd) {
                C0SSD setState = c0ssd;
                Intrinsics.checkNotNullParameter(setState, "$this$setState");
                C0SQG c0sqg = new C0SQG(setNleFrom, nLEModel);
                NLEModel nLEModel2 = nLEModelLJJJJ;
                Intrinsics.checkNotNull(nLEModel2);
                return C0SSD.LIZ(setState, c0sqg, new C0SQF(setNleFrom, nLEModel, pairT0, mapQ0, c0sqf.LJ, z), nLEModel2, false, false, false, false, false, false, false, 0, false, null, null, null, null, null, null, null, null, null, null, null, this.N0(c0sqf.LJ), false, false, null, 528482296);
            }
        });
        if (!AnonymousClass0111.LIZ() && (nLETrackSlot = this.r) != null) {
            Intrinsics.checkNotNull(nLETrackSlot);
            TrackPanelSlotType trackPanelSlotTypeLIZIZ = ADVEditorExtKt.LIZIZ(nLEModel, nLETrackSlot);
            EditMode editMode = c0sqf.LJ;
            if (editMode == EditMode.STICKER && ArraysKt___ArraysKt.contains(editMode.getIncludeType(), trackPanelSlotTypeLIZIZ)) {
                long jFc1 = F0().fc1();
                NLETrackSlot nLETrackSlot2 = this.r;
                Intrinsics.checkNotNull(nLETrackSlot2);
                long jLJ = nLETrackSlot2.LJ();
                NLETrackSlot nLETrackSlot3 = this.r;
                Intrinsics.checkNotNull(nLETrackSlot3);
                long jLIZLLL = nLETrackSlot3.LIZLLL();
                if (jFc1 < jLJ) {
                    I0().f40().getPlayer().LJIIIZ(jLJ);
                } else {
                    if (jFc1 < jLIZLLL) {
                        return;
                    }
                    I0().f40().getPlayer().LJIIIZ(jLIZLLL - 1000);
                }
            }
        }
    }

    public final void Z0(int i, int i2, int i3, String str, boolean z) {
        int iLIZ;
        NLEModel nLEModelLJIIIZ = F0().r5().getEditor().LIZ.LJIIIZ();
        Intrinsics.checkNotNullExpressionValue(nLEModelLJIIIZ, "getModel(...)");
        NLETrackSlot nLETrackSlotLJIIIIZZ = C721520SBv.LJIIIIZZ(nLEModelLJIIIZ, str);
        if (nLETrackSlotLJIIIIZZ == null) {
            return;
        }
        if (z) {
            NLESegmentVideo nLESegmentVideoDynamicCast = NLESegmentVideo.dynamicCast((NLENode) nLETrackSlotLJIIIIZZ.LJJLIIIJILLIZJL());
            if (i3 == 0) {
                long j = 1000;
                iLIZ = (int) ((nLETrackSlotLJIIIIZZ.LJIIJJI() / j) + (i - (nLESegmentVideoDynamicCast.getTimeClipStart() / j)));
            } else {
                long j2 = 1000;
                iLIZ = (int) (((nLETrackSlotLJIIIIZZ.LJIIJJI() / j2) + ((i + i2) - (nLESegmentVideoDynamicCast.getTimeClipStart() / j2))) - 1);
            }
        } else {
            iLIZ = i + C724850SOq.LIZ(nLETrackSlotLJIIIIZZ.LJIIJJI());
            int i4 = i2 + iLIZ;
            if (i3 != 0) {
                iLIZ = i4 - 1;
            }
        }
        F0().tt0(C724850SOq.LIZIZ(iLIZ), "advance editor onClipping", NLESeekFlag.EDITOR_SEEK_FLAG_LastSeek, null, null, null);
    }
}
