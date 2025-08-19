package com.ss.android.ugc.aweme.tools.infini.unifyeditor;

import X.AbstractC2274651Dts;
import X.C08VT;
import X.C0SKJ;
import X.C0SM6;
import X.C0U8H;
import X.C0U93;
import X.C1373290ljQ;
import X.C2082407z1;
import X.C2274291DtI;
import X.C2402151Iu2;
import X.C425660Gfp;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C692300Qyv;
import X.C694510R5y;
import X.C706770RhA;
import X.C724850SOq;
import X.C725690SRw;
import X.C736770SoS;
import X.C759160TjT;
import X.C764210Trc;
import X.C764220Trd;
import X.C764230Tre;
import X.C764260Trh;
import X.C764350Trq;
import X.C767190TwQ;
import X.C767990Txi;
import X.C768780Tyz;
import X.InterfaceC1882870yzK;
import X.InterfaceC429780GmT;
import X.InterfaceC732090Sgu;
import X.InterfaceC741680SwN;
import X.InterfaceC756950Tfu;
import X.InterfaceC760660Tlt;
import X.InterfaceC761440Tn9;
import X.InterfaceC764340Trp;
import X.InterfaceC767530Twy;
import android.graphics.Rect;
import android.os.SystemClock;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import com.bytedance.als.ui.group.UIGroupLogicComponent;
import com.bytedance.ies.nle.editor_jni.NLESeekFlag;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.adaptation.AVScreenAdaptPresenter;
import com.ss.android.ugc.aweme.services.component.InfiniBusinessRootApi;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniClipOriginalData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.tools.infini.core.container.UIAreaManagerReason;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindow;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsDealerView;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.aweme.tools.infini.debugtool.InfiniSaveDraftApi;
import com.ss.android.ugc.aweme.tools.infini.effect.slide.InfiniSlideSlipBottomStickerComponent;
import com.ss.android.ugc.aweme.tools.infini.unifyeditor.UnifyEditorApi;
import com.ss.android.ugc.aweme.tools.infini.unifyeditor.panel.UnifyEditorPanelRootComponent;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import com.ss.ugc.aweme.extention.ChapterModelExtKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;
import kotlin.jvm.internal.AFLambdaS316S0000000_18;
import kotlin.jvm.internal.AFLambdaS373S0000000_17;
import kotlin.jvm.internal.ALambdaS491S0200000_18;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.ALambdaS849S0100000_18;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes11.dex */
public final class UnifyEditorRootComponent extends UIGroupLogicComponent<UnifyEditorApi> implements UnifyEditorApi, C0SKJ, InterfaceC1882870yzK {
    public static final /* synthetic */ KProperty<Object>[] V0;
    public C725690SRw A;
    public final C680150QfK B;
    public final C680150QfK C;
    public boolean D;
    public boolean E;
    public boolean F;
    public boolean G;
    public List<InfiniWindow> H;
    public final Lazy H0;
    public UnifyEditorApi.PausePreviewReason I;

    /* renamed from: J, reason: collision with root package name */
    public List<? extends Pair<? extends Pair<? extends InterfaceC741680SwN, InfiniPackData>, String>> f13572J;
    public InfiniWindowsPreviewApi.LoopMode K;
    public final Lazy L;
    public final MutableLiveData<C764220Trd> L0;
    public final Lazy M;
    public final Lazy N;

    /* renamed from: O, reason: collision with root package name */
    public final Lazy f13573O;
    public final Lazy P;
    public final MutableLiveData<Boolean> P0;
    public final Lazy Q;
    public final Lazy R;
    public C767190TwQ S;
    public UnifyEditorPanelRootComponent T;
    public final C2082407z1 U;
    public final String V;
    public final Lazy W;

    /* renamed from: X, reason: collision with root package name */
    public final Lazy f13574X;

    /* renamed from: Y, reason: collision with root package name */
    public final Lazy f13575Y;
    public final Lazy Z;
    public final C692300Qyv<Boolean> j;
    public final MutableLiveData<Integer> k;
    public final C694510R5y<C767990Txi> l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f13576m;
    public final MutableLiveData<Pair<Integer, Integer>> n;
    public final C694510R5y<C764260Trh> o;
    public final int p;
    public final C680150QfK q;
    public final C680150QfK r;
    public final C680150QfK s;

    /* renamed from: t, reason: collision with root package name */
    public final C680160QfL f13577t;
    public final C680160QfL u;
    public final C680150QfK v;
    public final C680160QfL w;
    public final C680160QfL x;
    public final C680160QfL y;
    public final C680160QfL z;

    @Override // com.ss.android.ugc.aweme.tools.infini.unifyeditor.UnifyEditorApi
    public final void A11() {
        this.F = true;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.unifyeditor.UnifyEditorApi
    public final void Zo() {
        this.G = true;
    }

    @Override // com.bytedance.als.ui.group.UIGroupLogicComponent
    public final int A0() {
        return this.p;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.unifyeditor.UnifyEditorApi
    public final C692300Qyv Y6() {
        return this.j;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.unifyeditor.UnifyEditorApi
    public final MutableLiveData aV() {
        return this.L0;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.unifyeditor.UnifyEditorApi
    public final MutableLiveData bL0() {
        return this.P0;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.unifyeditor.UnifyEditorApi
    public final C694510R5y eK() {
        return this.o;
    }

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return this.V;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.EDIT_PAGE;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.unifyeditor.UnifyEditorApi
    public final MutableLiveData tc0() {
        return this.n;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.unifyeditor.UnifyEditorApi
    public final MutableLiveData vc() {
        return this.k;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.unifyeditor.UnifyEditorApi
    /* renamed from: D0, reason: merged with bridge method [inline-methods] */
    public final C692300Qyv<C764350Trq> yf0() {
        return (C692300Qyv) this.f13576m.getValue();
    }

    public final C0SM6 E0() {
        return (C0SM6) this.v.getValue(this, V0[6]);
    }

    public final InfiniWindowsPreviewApi F0() {
        return (InfiniWindowsPreviewApi) this.q.getValue(this, V0[0]);
    }

    public final CreationData getCreationData() {
        return (CreationData) this.C.getValue(this, V0[12]);
    }

    public final InterfaceC756950Tfu vd0() {
        return (InterfaceC756950Tfu) this.B.getValue(this, V0[11]);
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.unifyeditor.UnifyEditorApi
    public final void Pq() {
        this.P0.setValue(Boolean.valueOf(!C759160TjT.LIZLLL(r1.getValue())));
    }

    @Override // com.bytedance.als.ui.group.UIGroupLogicComponent, com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
        this.H = F0().Ky();
        F0().nT(this);
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onResume() {
        super.onResume();
        if (this.I == null && C759160TjT.LIZLLL(this.j.getValue())) {
            HH0(null, "");
        }
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.unifyeditor.UnifyEditorApi
    public final String w61() {
        C764220Trd value = this.L0.getValue();
        if (value != null) {
            return value.LIZ;
        }
        throw new IllegalStateException("no curClip");
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.unifyeditor.UnifyEditorApi
    public final boolean hasNext() {
        String str;
        List<InterfaceC741680SwN> listLJJIJLIJ = F0().Ae().LJJIJLIJ();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = listLJJIJLIJ.iterator();
        while (it.hasNext()) {
            CollectionsKt__MutableCollectionsKt.addAll(arrayList, ((InterfaceC741680SwN) it.next()).getEditor().LJIIJ().LLJ());
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            arrayList2.add(((InterfaceC732090Sgu) it2.next()).LJJIJIIJI());
        }
        C764220Trd value = this.L0.getValue();
        if (value != null) {
            str = value.LIZ;
        } else {
            str = null;
        }
        int iIndexOf = CollectionsKt___CollectionsKt.indexOf((List<? extends String>) arrayList2, str);
        if (iIndexOf == -1 || iIndexOf >= arrayList2.size() - 1) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.unifyeditor.UnifyEditorApi
    public final boolean hasPrevious() {
        String str;
        List<InterfaceC741680SwN> listLJJIJLIJ = F0().Ae().LJJIJLIJ();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = listLJJIJLIJ.iterator();
        while (it.hasNext()) {
            CollectionsKt__MutableCollectionsKt.addAll(arrayList, ((InterfaceC741680SwN) it.next()).getEditor().LJIIJ().LLJ());
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            arrayList2.add(((InterfaceC732090Sgu) it2.next()).LJJIJIIJI());
        }
        C764220Trd value = this.L0.getValue();
        if (value != null) {
            str = value.LIZ;
        } else {
            str = null;
        }
        int iIndexOf = CollectionsKt___CollectionsKt.indexOf((List<? extends String>) arrayList2, str);
        if (iIndexOf == -1 || iIndexOf <= 0) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.unifyeditor.UnifyEditorApi
    public final void ns0() {
        String str;
        if (hasNext()) {
            List<InterfaceC741680SwN> listLJJIJLIJ = F0().Ae().LJJIJLIJ();
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = listLJJIJLIJ.iterator();
            while (it.hasNext()) {
                CollectionsKt__MutableCollectionsKt.addAll(arrayList, ((InterfaceC741680SwN) it.next()).getEditor().LJIIJ().LLJ());
            }
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                arrayList2.add(((InterfaceC732090Sgu) it2.next()).LJJIJIIJI());
            }
            C764220Trd value = this.L0.getValue();
            if (value != null) {
                str = value.LIZ;
            } else {
                str = null;
            }
            kq((String) arrayList2.get(CollectionsKt___CollectionsKt.indexOf((List<? extends String>) arrayList2, str) + 1));
        }
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.unifyeditor.UnifyEditorApi
    public final void oi1() {
        String str;
        if (hasPrevious()) {
            List<InterfaceC741680SwN> listLJJIJLIJ = F0().Ae().LJJIJLIJ();
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = listLJJIJLIJ.iterator();
            while (it.hasNext()) {
                CollectionsKt__MutableCollectionsKt.addAll(arrayList, ((InterfaceC741680SwN) it.next()).getEditor().LJIIJ().LLJ());
            }
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                arrayList2.add(((InterfaceC732090Sgu) it2.next()).LJJIJIIJI());
            }
            C764220Trd value = this.L0.getValue();
            if (value != null) {
                str = value.LIZ;
            } else {
                str = null;
            }
            kq((String) arrayList2.get(CollectionsKt___CollectionsKt.indexOf((List<? extends String>) arrayList2, str) - 1));
        }
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(UnifyEditorRootComponent.class, "previewApi", "getPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(UnifyEditorRootComponent.class, "activityEventApi", "getActivityEventApi()Lcom/ss/android/ugc/aweme/tools/infini/core/eventdispatch/ActivityEventApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(UnifyEditorRootComponent.class, "rootApi", "getRootApi()Lcom/ss/android/ugc/aweme/services/component/InfiniBusinessRootApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(UnifyEditorRootComponent.class, "globalGesture", "getGlobalGesture()Lcom/ss/android/ugc/aweme/tools/infini/core/root/GlobalGestureApi;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(UnifyEditorRootComponent.class, "slideSlipBottomStickerComponent", "getSlideSlipBottomStickerComponent()Lcom/ss/android/ugc/aweme/tools/infini/effect/slide/InfiniSlideSlipBottomStickerComponent;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(UnifyEditorRootComponent.class, "infiniSlideGroupApi", "getInfiniSlideGroupApi()Lcom/ss/android/ugc/gamora/editor/effectsticker/InfiniSlideGroupApi;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(UnifyEditorRootComponent.class, "musicBeatLogicApi", "getMusicBeatLogicApi()Lcom/ss/android/ugc/aweme/tools/infini/music/beat/InfiniMusicBeatLogicApi;", 0);
        Reflection.property1(propertyReference1Impl7);
        PropertyReference1Impl propertyReference1Impl8 = new PropertyReference1Impl(UnifyEditorRootComponent.class, "uiAreaManager", "getUiAreaManager()Lcom/ss/android/ugc/aweme/tools/infini/core/container/UIAreaManagerApi;", 0);
        Reflection.property1(propertyReference1Impl8);
        PropertyReference1Impl propertyReference1Impl9 = new PropertyReference1Impl(UnifyEditorRootComponent.class, "saveDraftApi", "getSaveDraftApi()Lcom/ss/android/ugc/aweme/tools/infini/debugtool/InfiniSaveDraftApi;", 0);
        Reflection.property1(propertyReference1Impl9);
        PropertyReference1Impl propertyReference1Impl10 = new PropertyReference1Impl(UnifyEditorRootComponent.class, "cropSupportDataApi", "getCropSupportDataApi()Lcom/ss/android/ugc/aweme/tools/infini/aienhance/utils/CropSupportDataApi;", 0);
        Reflection.property1(propertyReference1Impl10);
        PropertyReference1Impl propertyReference1Impl11 = new PropertyReference1Impl(UnifyEditorRootComponent.class, "infiniAiEditConflictApi", "getInfiniAiEditConflictApi()Lcom/ss/android/ugc/aweme/tools/infini/aiediting/InfiniAIEditConflictApi;", 0);
        Reflection.property1(propertyReference1Impl11);
        PropertyReference1Impl propertyReference1Impl12 = new PropertyReference1Impl(UnifyEditorRootComponent.class, "infProject", "getInfProject()Lcom/ss/android/ugc/aweme/tools/infini/core/InfiniProject;", 0);
        Reflection.property1(propertyReference1Impl12);
        PropertyReference1Impl propertyReference1Impl13 = new PropertyReference1Impl(UnifyEditorRootComponent.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl13);
        V0 = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7, propertyReference1Impl8, propertyReference1Impl9, propertyReference1Impl10, propertyReference1Impl11, propertyReference1Impl12, propertyReference1Impl13};
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.unifyeditor.UnifyEditorApi
    public final void Gf1(C764350Trq functionSwitch) {
        Intrinsics.checkNotNullParameter(functionSwitch, "functionSwitch");
        yf0().LJFF(functionSwitch);
    }

    @Override // com.bytedance.als.ui.group.UIGroupLogicComponent
    public final void u0(AbstractC2274651Dts childComponentsContainer) {
        Intrinsics.checkNotNullParameter(childComponentsContainer, "childComponentsContainer");
        UIGroupLogicComponent.x0(this, AFLambdaS373S0000000_17.get$arr$(266));
        UIGroupLogicComponent.t0(this, new ALambdaS491S0200000_18(childComponentsContainer, this, 254));
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.unifyeditor.UnifyEditorApi
    public final void kq(String clipId) {
        Intrinsics.checkNotNullParameter(clipId, "clipId");
        for (InterfaceC741680SwN interfaceC741680SwN : F0().Ae().LJJIJLIJ()) {
            for (InterfaceC732090Sgu interfaceC732090Sgu : interfaceC741680SwN.getEditor().LJIIJ().LLJ()) {
                if (Intrinsics.areEqual(interfaceC732090Sgu.LJJIJIIJI(), clipId)) {
                    if (!Intrinsics.areEqual(F0().r5(), interfaceC741680SwN)) {
                        F0().rV("UNIFY_EDITOR_FOCUS", false);
                        F0().j70(interfaceC741680SwN, true, true, false, false, true, "UNIFY_EDITOR_FOCUS", InfiniWindowsPreviewApi.PackFrom.UNIFY_EDITOR_SWITCH);
                    }
                    F0().tt0(C724850SOq.LIZJ(interfaceC732090Sgu.LJJIJ().getStartTimeInTrack()), "seekTime", NLESeekFlag.EDITOR_SEEK_FLAG_LastSeek, null, null, null);
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0093  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void I0(java.lang.String r6) {
        /*
            Method dump skipped, instructions count: 533
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.unifyeditor.UnifyEditorRootComponent.I0(java.lang.String):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.tools.infini.unifyeditor.UnifyEditorApi
    public final void Ld0(UnifyEditorApi.Function function) {
        boolean z;
        InfiniWindowsPreviewApi.LoopMode loopMode;
        float fIntValue;
        int iIntValue;
        int iIntValue2;
        float f;
        boolean z2;
        C0U93 c0u93LIZLLL;
        UnifyEditorApi.Function function2 = function;
        this.U.LIZ = Long.valueOf(SystemClock.elapsedRealtime());
        if (function2 == null) {
            int i = C764210Trc.LIZ[((InfiniClipOriginalData) CollectionsKt___CollectionsKt.first((List) F0().r5().getData().getOriginDataList())).getType().ordinal()];
            if (i != 1 && i != 2) {
                if (i == 3) {
                    function2 = UnifyEditorApi.Function.CROP;
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            } else {
                function2 = UnifyEditorApi.Function.TRIM;
            }
        }
        Gf1(new C764350Trq(function2, "show"));
        List<InterfaceC741680SwN> listLJJIJLIJ = F0().Ae().LJJIJLIJ();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLJJIJLIJ, 10));
        Iterator<T> it = listLJJIJLIJ.iterator();
        while (true) {
            z = false;
            if (!it.hasNext()) {
                break;
            }
            InterfaceC741680SwN interfaceC741680SwN = (InterfaceC741680SwN) it.next();
            interfaceC741680SwN.getEditor().LIZ.LIZJ();
            interfaceC741680SwN.getEditor().LIZ.LJFF();
            InfiniPackData infiniPackDataLIZ = interfaceC741680SwN.LIZ(false);
            arrayList.add(new Pair(new Pair(interfaceC741680SwN, infiniPackDataLIZ.copy(infiniPackDataLIZ.uuid, infiniPackDataLIZ.originalData, CollectionsKt___CollectionsKt.toMutableList((Collection) infiniPackDataLIZ.getOriginDataList()), infiniPackDataLIZ.externalTracks, infiniPackDataLIZ._nleString, infiniPackDataLIZ.coverUrl, infiniPackDataLIZ.coverOriginUrl, infiniPackDataLIZ.coverModel, infiniPackDataLIZ.filterModel, infiniPackDataLIZ.filterList, infiniPackDataLIZ.filterData, infiniPackDataLIZ.advanceEditEffectData, infiniPackDataLIZ.isUseAdvancedEditAudio, infiniPackDataLIZ.slotAdjustment, infiniPackDataLIZ.syntheticData, infiniPackDataLIZ.resourceMode, infiniPackDataLIZ.packMode, infiniPackDataLIZ.packFrameMode, infiniPackDataLIZ.stickerData, infiniPackDataLIZ.advanceEditorData, infiniPackDataLIZ.nativeTextData, infiniPackDataLIZ.transcodingData, infiniPackDataLIZ.adjustData, infiniPackDataLIZ.gestureSupport, infiniPackDataLIZ.editedData, infiniPackDataLIZ.audioEffectData, infiniPackDataLIZ.editPageEffectData, infiniPackDataLIZ.infiniBeautyData, infiniPackDataLIZ.subtitleData, infiniPackDataLIZ.subtitlesTemplate, infiniPackDataLIZ.packComposerId, infiniPackDataLIZ.canvasBgData, infiniPackDataLIZ.securityData, infiniPackDataLIZ.brushData, infiniPackDataLIZ.smartBeautyData, infiniPackDataLIZ.aiImageExpandData, infiniPackDataLIZ.packType, infiniPackDataLIZ.mobCutSameData, infiniPackDataLIZ.livePhotoData, infiniPackDataLIZ.eraseData, infiniPackDataLIZ.aiEnhanceData, infiniPackDataLIZ.aiCommonData, infiniPackDataLIZ.videoTransNoteData, infiniPackDataLIZ.aigcSetCoverBySelf, infiniPackDataLIZ.isBlackFrame)), interfaceC741680SwN.getEditor().LIZ.LJII().LIZLLL().getUUID()));
        }
        this.f13572J = arrayList;
        Pair pair = (Pair) F0().Nm().getValue();
        UnifyEditorPanelRootComponent unifyEditorPanelRootComponent = null;
        if (pair != null) {
            loopMode = (InfiniWindowsPreviewApi.LoopMode) pair.getFirst();
        } else {
            loopMode = null;
        }
        this.K = loopMode;
        F0().isPlaying();
        show();
        Rect rectK20 = F0().k20();
        int iLJIIIZ = C706770RhA.LJIIIZ(C2274291DtI.LJ(this));
        if (iLJIIIZ - (((Number) this.W.getValue()).intValue() * 2) > rectK20.width()) {
            fIntValue = rectK20.width();
        } else {
            fIntValue = iLJIIIZ - (((Number) this.W.getValue()).intValue() * 2.0f);
        }
        float f2 = (fIntValue / 9) * 16;
        C680150QfK c680150QfK = this.s;
        KProperty<?>[] kPropertyArr = V0;
        float fIntValue2 = ((InfiniBusinessRootApi) c680150QfK.getValue(this, kPropertyArr[2])).getRootSize().getSecond().intValue();
        Intrinsics.checkNotNull(F0().f9().getValue());
        float f3 = fIntValue2 - ((C736770SoS) r1).LIZLLL;
        UnifyEditorApi.Function function3 = yf0().getValue().LIZ;
        UnifyEditorApi.Function function4 = UnifyEditorApi.Function.CROP;
        if (function3 == function4) {
            iIntValue = ((Number) this.Z.getValue()).intValue();
        } else {
            iIntValue = ((Number) this.f13574X.getValue()).intValue();
        }
        if (yf0().getValue().LIZ == function4) {
            iIntValue2 = ((Number) this.H0.getValue()).intValue();
        } else {
            iIntValue2 = ((Number) this.f13575Y.getValue()).intValue();
        }
        float f4 = iIntValue;
        float f5 = iIntValue2;
        float f6 = (f3 - f4) - f5;
        if (f6 > f2) {
            f = 1.0f;
        } else {
            f = f6 / f2;
        }
        float f7 = (f6 - (f2 * f)) / 2.0f;
        Pair<Integer, Integer> pair2 = TuplesKt.to(Integer.valueOf((int) (f5 + f7)), Integer.valueOf((int) (f7 + f4)));
        float f8 = 0.0f;
        this.S = new C767190TwQ(z, pair2.getFirst().intValue(), pair2.getSecond().intValue(), 0L, null == true ? 1 : 0, null == true ? 1 : 0, f8, null == true ? 1 : 0, f8, null == true ? 1 : 0, null == true ? 1 : 0, null == true ? 1 : 0, null == true ? 1 : 0, null == true ? 1 : 0, null == true ? 1 : 0, null == true ? 1 : 0, 262128);
        ((InterfaceC429780GmT) this.r.getValue(this, kPropertyArr[1])).zo0().LIZIZ((C764230Tre) this.R.getValue());
        F0().L40().observe(this, (Observer) this.L.getValue());
        F0().C5().observe(this, (C08VT) this.M.getValue());
        F0().Ec().observe(this, (Observer) this.N.getValue());
        if (function2 != function4) {
            F0().kP().observe(this, (Observer) this.f13573O.getValue());
        }
        F0().Ph().observe(this, (C08VT) this.P.getValue());
        F0().Y2().observe(this, (C08VT) this.Q.getValue());
        F0().xd("unify_editor", true, false);
        F0().n60(InfiniWindowsPreviewApi.InterceptPlayReason.UNIFY_EDITOR);
        if (function2 == function4) {
            z2 = true;
        } else {
            z2 = false;
        }
        SN0(Boolean.valueOf(z2), UnifyEditorApi.PausePreviewReason.ENTER_EDITOR);
        int i2 = C764210Trc.LIZIZ[function2.ordinal()];
        if (i2 != 1) {
            if (i2 == 2) {
                UnifyEditorPanelRootComponent unifyEditorPanelRootComponent2 = this.T;
                if (unifyEditorPanelRootComponent2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("panelApi");
                } else {
                    unifyEditorPanelRootComponent = unifyEditorPanelRootComponent2;
                }
                unifyEditorPanelRootComponent.x0(0);
                InterfaceC767530Twy interfaceC767530Twy = (InterfaceC767530Twy) this.w.getValue(this, kPropertyArr[7]);
                if (interfaceC767530Twy != null && (c0u93LIZLLL = C768780Tyz.LIZLLL(interfaceC767530Twy)) != null) {
                    c0u93LIZLLL.LJFF(C1373290ljQ.LIZ, UIAreaManagerReason.CROP);
                }
            } else {
                throw new NoWhenBranchMatchedException();
            }
        } else {
            UnifyEditorPanelRootComponent unifyEditorPanelRootComponent3 = this.T;
            if (unifyEditorPanelRootComponent3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("panelApi");
                unifyEditorPanelRootComponent3 = null;
            }
            unifyEditorPanelRootComponent3.x0(null);
            InfiniWindowsPreviewApi infiniWindowsPreviewApiF0 = F0();
            C767190TwQ c767190TwQ = this.S;
            if (c767190TwQ == null) {
                Intrinsics.throwUninitializedPropertyAccessException("allPackScaleParams");
                c767190TwQ = null;
            }
            infiniWindowsPreviewApiF0.rL(null, C767190TwQ.LIZ(c767190TwQ, false, 0.0f, 300L, 262135), true, null);
            List<InfiniWindow> list = this.H;
            if (list != null) {
                for (InfiniWindow infiniWindow : list) {
                    C767190TwQ c767190TwQ2 = this.S;
                    if (c767190TwQ2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("allPackScaleParams");
                        c767190TwQ2 = null;
                    }
                    C767190TwQ c767190TwQ3 = this.S;
                    if (c767190TwQ3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("allPackScaleParams");
                        c767190TwQ3 = null;
                    }
                    infiniWindow.LJIL(C767190TwQ.LIZ(c767190TwQ2, false, c767190TwQ3.LIZJ - AVScreenAdaptPresenter.LIZ.LJIILJJIL(null), 0L, 262139));
                    if (!Intrinsics.areEqual(infiniWindow.k, F0().r5())) {
                        infiniWindow.LJIIL();
                    }
                }
            }
            if (ChapterModelExtKt.isNotEmptyChapter(F0().Ae().getCreationData().getPublishModel().getChapter())) {
                CreativeStyleToastFactory.LIZIZ(R.string.__res_0x7f118d60, C2274291DtI.LJ(this));
            }
        }
        this.n.setValue(pair2);
        this.j.LJFF(Boolean.TRUE);
        this.A = E0().so();
        InfiniSaveDraftApi infiniSaveDraftApi = (InfiniSaveDraftApi) this.x.getValue(this, V0[8]);
        if (infiniSaveDraftApi != null) {
            infiniSaveDraftApi.xi0(InfiniSaveDraftApi.SaveDraftThrottleModule.CROP, "show_unify_editor", null, null, C425660Gfp.LIZ(getCreationData()));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:111:0x03fa  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0522  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x052e  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x053d  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x058d  */
    /* JADX WARN: Type inference failed for: r10v3, types: [T, X.0SwN] */
    @Override // com.ss.android.ugc.aweme.tools.infini.unifyeditor.UnifyEditorApi
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m70(boolean r34) {
        /*
            Method dump skipped, instructions count: 1913
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.unifyeditor.UnifyEditorRootComponent.m70(boolean):void");
    }

    @Override // X.C0SKJ
    public final void LJLJLLL(InfiniWindowsDealerView dealerView, List<InfiniWindow> windows) {
        Intrinsics.checkNotNullParameter(dealerView, "dealerView");
        Intrinsics.checkNotNullParameter(windows, "windows");
        this.H = windows;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.unifyeditor.UnifyEditorApi
    public final void SN0(Boolean bool, UnifyEditorApi.PausePreviewReason reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        if (bool != null) {
            F0().rV("UNIFY_EDITOR_FOCUS", bool.booleanValue());
        }
        F0().mj(C2402151Iu2.LIZIZ);
        this.I = reason;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.tools.infini.unifyeditor.UnifyEditorApi
    public final void HH0(Boolean bool, String from) {
        Object first;
        Intrinsics.checkNotNullParameter(from, "from");
        if (C724850SOq.LIZ(F0().fc1()) + 3 >= F0().r5().getEditor().LJIIJ().getDuration()) {
            F0().tt0(1000L, "seekTime", NLESeekFlag.EDITOR_SEEK_FLAG_LastSeek, null, null, null);
        }
        if (F0().Ae().LJJIJLIJ().size() > 1) {
            Pair pair = (Pair) F0().Nm().getValue();
            if (pair != null) {
                first = pair.getFirst();
            } else {
                first = null;
            }
            if (first == InfiniWindowsPreviewApi.LoopMode.SINGLE) {
                if (E0().Th() && E0().isClickable()) {
                    F0().Mc0(InfiniWindowsPreviewApi.LoopMode.BEATS, "unify_editor_multi_pack_resume");
                } else {
                    InfiniWindowsPreviewApi infiniWindowsPreviewApiF0 = F0();
                    InfiniWindowsPreviewApi.LoopMode loopModeYT = this.K;
                    if (loopModeYT == null) {
                        loopModeYT = F0().YT();
                    }
                    infiniWindowsPreviewApiF0.Mc0(loopModeYT, "unify_editor_multi_pack_resume");
                }
            }
        }
        if (bool != null) {
            F0().rV("UNIFY_EDITOR_FOCUS", bool.booleanValue());
        }
        F0().tt0(0L, "seekTime", NLESeekFlag.EDITOR_SEEK_FLAG_LastSeek, null, null, null);
        F0().rW(C2402151Iu2.LIZIZ);
        this.I = null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UnifyEditorRootComponent(AbstractC2274651Dts parentGroupScene, ObjectContainer diContainer) {
        super(parentGroupScene, diContainer);
        Intrinsics.checkNotNullParameter(parentGroupScene, "parentGroupScene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.j = new C692300Qyv<>(null);
        this.k = new MutableLiveData<>();
        this.l = new C694510R5y<>();
        this.f13576m = LazyKt__LazyJVMKt.lazy(AFLambdaS316S0000000_18.get$arr$(676));
        this.n = new MutableLiveData<>();
        this.o = new C694510R5y<>();
        this.p = R.layout.__res_0x7f0d2eb9;
        this.q = C680170QfM.LIZ(this.b, InfiniWindowsPreviewApi.class);
        this.r = C680170QfM.LIZ(this.b, InterfaceC429780GmT.class);
        this.s = C680170QfM.LIZ(this.b, InfiniBusinessRootApi.class);
        C680170QfM.LIZIZ(this.b, InterfaceC760660Tlt.class);
        this.f13577t = C680170QfM.LIZIZ(this.b, InfiniSlideSlipBottomStickerComponent.class);
        this.u = C680170QfM.LIZIZ(this.b, C0U8H.class);
        this.v = C680170QfM.LIZ(this.b, C0SM6.class);
        this.w = C680170QfM.LIZIZ(this.b, InterfaceC767530Twy.class);
        this.x = C680170QfM.LIZIZ(this.b, InfiniSaveDraftApi.class);
        this.y = C680170QfM.LIZIZ(this.b, InterfaceC764340Trp.class);
        this.z = C680170QfM.LIZIZ(this.b, InterfaceC761440Tn9.class);
        this.B = C680170QfM.LIZ(this.b, InterfaceC756950Tfu.class);
        this.C = C680170QfM.LIZ(this.b, CreationData.class);
        this.L = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 815));
        this.M = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 816));
        this.N = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 812));
        this.f13573O = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 817));
        this.P = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 814));
        this.Q = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 811));
        this.R = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 810));
        this.U = new C2082407z1();
        this.V = "UnifyEditorRootComponent";
        this.W = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(793));
        this.f13574X = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(this, 698));
        this.f13575Y = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(this, 700));
        this.Z = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(this, 699));
        this.H0 = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(this, 701));
        this.L0 = new MutableLiveData<>();
        this.P0 = new MutableLiveData<>();
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.unifyeditor.UnifyEditorApi
    public final void tq(UnifyEditorApi.UIVisibilityEventScene scene, boolean z, long j) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        this.o.LJI(new C764260Trh(scene, z, j));
    }
}
