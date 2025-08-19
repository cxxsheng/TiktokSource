package com.ss.android.ugc.aweme.tools.infini.unifyeditor.panel.editpanel.trim;

import X.AbstractC2401761ItP;
import X.C08VT;
import X.C0SH7;
import X.C0SM6;
import X.C0SPM;
import X.C1EKF;
import X.C1EKL;
import X.C1G59;
import X.C680150QfK;
import X.C680170QfM;
import X.C694510R5y;
import X.C703530Rbw;
import X.C715450RvA;
import X.C724850SOq;
import X.C759160TjT;
import X.C764350Trq;
import X.C767990Txi;
import X.C768900TzB;
import X.C768910TzC;
import X.C769070TzS;
import X.InterfaceC680210QfQ;
import X.InterfaceC732090Sgu;
import X.InterfaceC741680SwN;
import X.InterfaceC756950Tfu;
import X.InterfaceC768890TzA;
import android.content.Intent;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import com.bytedance.als.ui.state.MutableStateContainer;
import com.bytedance.ies.nle.editor_jni.NLENode;
import com.bytedance.ies.nle.editor_jni.NLESeekFlag;
import com.bytedance.ies.nle.editor_jni.NLETimeSpaceNode;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.services.composer.editor.InfiniComposer;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.tools.biz.render.InfiniPackMode;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.decoration.clip.ClipTrimDecoration;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.aweme.tools.infini.unifyeditor.UnifyEditorApi;
import com.ss.android.ugc.aweme.tools.infini.unifyeditor.UnifyEditorMobHelper;
import com.ss.android.ugc.aweme.tools.infini.unifyeditor.panel.editpanel.trim.IUnifyEditorTrimLogicStrategy;
import com.ss.android.ugc.aweme.videoquality.watch.VideoQualityWatchDog;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS316S0000000_18;
import kotlin.jvm.internal.ALambdaS122S0101000_18;
import kotlin.jvm.internal.ALambdaS30S0102000_18;
import kotlin.jvm.internal.ALambdaS33S0001000_18;
import kotlin.jvm.internal.ALambdaS491S0200000_18;
import kotlin.jvm.internal.ALambdaS849S0100000_18;
import kotlin.jvm.internal.ALambdaS902S0100000_18;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes11.dex */
public final class UnifyEditorTrimMultiPackLogicStrategy implements IUnifyEditorTrimLogicStrategy, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] C;
    public final Lazy A;
    public final Lazy B;
    public final ObjectContainer a;
    public final FragmentActivity b;
    public final LifecycleOwner c;
    public final MutableStateContainer<C1EKF> d;
    public final C680150QfK e;
    public final C680150QfK f;
    public final C680150QfK g;
    public InterfaceC741680SwN h;
    public final C680150QfK i;
    public final C680150QfK j;
    public final C680150QfK k;
    public final C680150QfK l;

    /* renamed from: m, reason: collision with root package name */
    public String f13588m;
    public C768910TzC n;
    public final ArrayList<String> o;
    public boolean p;
    public final Lazy q;
    public final Lazy r;
    public final Lazy s;

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f13589t;
    public final Lazy u;
    public Function1<? super Integer, Unit> v;
    public final Lazy w;
    public final Lazy x;
    public final Lazy y;
    public final Lazy z;

    @Override // com.ss.android.ugc.aweme.tools.infini.unifyeditor.panel.editpanel.trim.IUnifyEditorTrimLogicStrategy
    public final void LIZJ() {
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.unifyeditor.panel.editpanel.trim.IUnifyEditorTrimLogicStrategy
    public final void LJIIJ(C764350Trq functionSwitch) {
        Intrinsics.checkNotNullParameter(functionSwitch, "functionSwitch");
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.unifyeditor.panel.editpanel.trim.IUnifyEditorTrimLogicStrategy
    public final MutableStateContainer<C1EKF> LJIIL() {
        return this.d;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    public final InterfaceC768890TzA LJIJJ() {
        return (InterfaceC768890TzA) this.j.getValue(this, C[4]);
    }

    public final CreationData LJIJJLI() {
        return (CreationData) this.g.getValue(this, C[2]);
    }

    public final InterfaceC756950Tfu LJIL() {
        return (InterfaceC756950Tfu) this.f.getValue(this, C[1]);
    }

    public final InfiniWindowsPreviewApi LJJIFFI() {
        return (InfiniWindowsPreviewApi) this.e.getValue(this, C[0]);
    }

    public final UnifyEditorApi LJJII() {
        return (UnifyEditorApi) this.k.getValue(this, C[5]);
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.unifyeditor.panel.editpanel.trim.IUnifyEditorTrimLogicStrategy
    public final void LJIIIIZZ() {
        LJIILIIL();
        IUnifyEditorTrimLogicStrategy.DefaultImpls.LIZ(this, new ALambdaS902S0100000_18(this, 868));
        IUnifyEditorTrimLogicStrategy.DefaultImpls.LIZ(this, new ALambdaS902S0100000_18(this, 869));
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.unifyeditor.panel.editpanel.trim.IUnifyEditorTrimLogicStrategy
    public final void LJIILL() {
        LIZIZ();
        IUnifyEditorTrimLogicStrategy.DefaultImpls.LIZ(this, new ALambdaS902S0100000_18(this, 866));
        IUnifyEditorTrimLogicStrategy.DefaultImpls.LIZ(this, new ALambdaS902S0100000_18(this, 867));
    }

    public final boolean LJIIZILJ() {
        return Intrinsics.areEqual(this.d.getState(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.unifyeditor.panel.editpanel.trim.UnifyEditorTrimMultiPackLogicStrategy$canShowBack$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C1EKF) obj).LIZ;
            }
        }).getValue(), "edit_clip");
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.unifyeditor.panel.editpanel.trim.IUnifyEditorTrimLogicStrategy
    public final void LIZIZ() {
        C1G59.LIZJ(C769070TzS.LIZIZ, "unLockCurPlayPack");
        LJJIFFI().rV("UNIFY_EDITOR_FOCUS", false);
        LJJIFFI().HT0(LJJIFFI().r5(), (C768900TzB) this.B.getValue());
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.unifyeditor.panel.editpanel.trim.IUnifyEditorTrimLogicStrategy
    public final void LJIILIIL() {
        C1G59.LIZJ(C769070TzS.LIZIZ, "lockCurPlayPack");
        LJJIFFI().rV("UNIFY_EDITOR_FOCUS", true);
        LJJIFFI().X4(LJJIFFI().r5(), (C768900TzB) this.B.getValue());
    }

    public final boolean LJIJ() {
        if (Intrinsics.areEqual(this.d.getState(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.unifyeditor.panel.editpanel.trim.UnifyEditorTrimMultiPackLogicStrategy$canShowEditTip$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C1EKF) obj).LIZ;
            }
        }).getValue(), "edit_multi_pack") && LJJIFFI().r5().getMode() == InfiniPackMode.SINGLE_VIDEO) {
            return true;
        }
        return false;
    }

    public final boolean LJIJI() {
        if (Intrinsics.areEqual(this.d.getState(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.unifyeditor.panel.editpanel.trim.UnifyEditorTrimMultiPackLogicStrategy$canShowTime$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C1EKF) obj).LIZ;
            }
        }).getValue(), "edit_clip") && LJJIFFI().r5().getMode() == InfiniPackMode.SINGLE_VIDEO) {
            return true;
        }
        return false;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(UnifyEditorTrimMultiPackLogicStrategy.class, "previewApi", "getPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(UnifyEditorTrimMultiPackLogicStrategy.class, "infProject", "getInfProject()Lcom/ss/android/ugc/aweme/tools/infini/core/InfiniProject;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(UnifyEditorTrimMultiPackLogicStrategy.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(UnifyEditorTrimMultiPackLogicStrategy.class, "infiniMusicBeatLogicApi", "getInfiniMusicBeatLogicApi()Lcom/ss/android/ugc/aweme/tools/infini/music/beat/InfiniMusicBeatLogicApi;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(UnifyEditorTrimMultiPackLogicStrategy.class, "adjustRangeApi", "getAdjustRangeApi()Lcom/ss/android/ugc/aweme/tools/infini/unifyeditor/panel/UnifyAdjustRangeApi;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(UnifyEditorTrimMultiPackLogicStrategy.class, "unifyEditorApi", "getUnifyEditorApi()Lcom/ss/android/ugc/aweme/tools/infini/unifyeditor/UnifyEditorApi;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(UnifyEditorTrimMultiPackLogicStrategy.class, "infiniAudioPlayApi", "getInfiniAudioPlayApi()Lcom/ss/android/ugc/aweme/tools/infini/music/InfiniAudioPlayApi;", 0);
        Reflection.property1(propertyReference1Impl7);
        C = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7};
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.unifyeditor.panel.editpanel.trim.IUnifyEditorTrimLogicStrategy
    public final void LJ() {
        boolean zBooleanValue;
        LJJII().SN0(null, UnifyEditorApi.PausePreviewReason.ADD_MEDIA);
        this.h = LJJIFFI().r5();
        InfiniWindowsPreviewApi infiniWindowsPreviewApiLJJIFFI = LJJIFFI();
        InterfaceC741680SwN interfaceC741680SwNR5 = LJJIFFI().r5();
        InfiniWindowsPreviewApi.PackFrom packFrom = InfiniWindowsPreviewApi.PackFrom.THUMB_ALBUM_START;
        Pair<AbstractC2401761ItP, Boolean> value = infiniWindowsPreviewApiLJJIFFI.R9().getValue();
        if (value != null) {
            zBooleanValue = value.getSecond().booleanValue();
        } else {
            zBooleanValue = true;
        }
        infiniWindowsPreviewApiLJJIFFI.j70(interfaceC741680SwNR5, true, false, zBooleanValue, false, false, null, packFrom);
        C703530Rbw.LIZ(this.b, LJJIFFI(), LJIJJLI(), 10102, "edit_clip_page");
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.unifyeditor.panel.editpanel.trim.IUnifyEditorTrimLogicStrategy
    public final void LJIILJJIL() {
        List<InterfaceC741680SwN> listLJJIJLIJ = LJIL().LJJIJLIJ();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLJJIJLIJ, 10));
        Iterator<T> it = listLJJIJLIJ.iterator();
        while (it.hasNext()) {
            arrayList.add(((InterfaceC741680SwN) it.next()).getEditor().LIZ.LJIIIZ().LJJJLL());
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            ArrayList<NLETrackSlot> arrayListLJJLIIJ = ((NLETrack) it2.next()).LJJLIIJ();
            Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIJ, "getSortedSlots(...)");
            CollectionsKt__MutableCollectionsKt.addAll(arrayList2, arrayListLJJLIIJ);
        }
        Iterator it3 = arrayList.iterator();
        int iLIZ = 0;
        while (it3.hasNext()) {
            iLIZ += C724850SOq.LIZ(((NLETrack) it3.next()).LJJLIIIJILLIZJL());
        }
        IUnifyEditorTrimLogicStrategy.DefaultImpls.LIZ(this, new ALambdaS122S0101000_18(iLIZ, (int) arrayList2, (List<? extends NLETrackSlot>) 13));
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.unifyeditor.panel.editpanel.trim.IUnifyEditorTrimLogicStrategy
    public final void LJI() {
        this.p = true;
        LJJIFFI().Ec().observe(this.c, (Observer) this.x.getValue());
        LJJII().eK().observe(this.c, (C08VT) this.y.getValue());
        LJJIFFI().uX().observe(this.c, (Observer) this.q.getValue());
        LJJIFFI().L40().observe(this.c, (Observer) this.r.getValue());
        ((C0SM6) this.i.getValue(this, C[3])).uA0().observe(this.c, (Observer) this.s.getValue());
        LJJII().bL0().observe(this.c, (Observer) this.f13589t.getValue());
        LJIJJ().yM0().observe(this.c, (Observer) this.z.getValue());
        LJJIFFI().R9().observe(this.c, (Observer) this.A.getValue());
        this.p = false;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.unifyeditor.panel.editpanel.trim.IUnifyEditorTrimLogicStrategy
    public final void LJIIIZ() {
        InterfaceC741680SwN interfaceC741680SwNR5 = LJJIFFI().r5();
        if (!LJJIFFI().isPlaying()) {
            UnifyEditorMobHelper.LJIIJ(LJIJJLI(), ((InterfaceC732090Sgu) CollectionsKt___CollectionsKt.first((List) interfaceC741680SwNR5.getEditor().LJIIJ().LLJ())).getResourceInfo().getSecond().intValue(), interfaceC741680SwNR5.getPlayDuration(), true, "general", "button");
            if (Intrinsics.areEqual(this.d.getState(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.unifyeditor.panel.editpanel.trim.UnifyEditorTrimMultiPackLogicStrategy$onPlayClick$1
                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj) {
                    return ((C1EKF) obj).LIZ;
                }
            }).getValue(), "edit_multi_pack")) {
                LJJII().HH0(Boolean.FALSE, "");
                return;
            } else {
                LJJII().HH0(null, "");
                return;
            }
        }
        UnifyEditorMobHelper.LJIIJ(LJIJJLI(), ((InterfaceC732090Sgu) CollectionsKt___CollectionsKt.first((List) interfaceC741680SwNR5.getEditor().LJIIJ().LLJ())).getResourceInfo().getSecond().intValue(), interfaceC741680SwNR5.getPlayDuration(), false, "general", "button");
        LJJII().SN0(null, UnifyEditorApi.PausePreviewReason.PAUSE_CLICK);
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.unifyeditor.panel.editpanel.trim.IUnifyEditorTrimLogicStrategy
    public final void LJIILLIIL() {
        LJJIFFI().Ec().removeObserver((Observer) this.x.getValue());
        LJJII().eK().LIZ((C08VT) this.y.getValue());
        LJJIFFI().uX().removeObserver((Observer) this.q.getValue());
        LJJIFFI().L40().removeObserver((Observer) this.r.getValue());
        ((C0SM6) this.i.getValue(this, C[3])).uA0().removeObserver((Observer) this.s.getValue());
        LJJII().bL0().removeObserver((Observer) this.f13589t.getValue());
        LJIJJ().yM0().removeObserver((Observer) this.z.getValue());
        LJJIFFI().R9().removeObserver((Observer) this.A.getValue());
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.unifyeditor.panel.editpanel.trim.IUnifyEditorTrimLogicStrategy
    public final void LIZ(Function1<? super Integer, Unit> onNewIndex) {
        Intrinsics.checkNotNullParameter(onNewIndex, "onNewIndex");
        this.v = onNewIndex;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.unifyeditor.panel.editpanel.trim.IUnifyEditorTrimLogicStrategy
    public final C1EKL LJII(final C694510R5y<C767990Txi> c694510R5y) {
        return new C1EKL() { // from class: com.ss.android.ugc.aweme.tools.infini.unifyeditor.panel.editpanel.trim.UnifyEditorTrimMultiPackLogicStrategy$getClipHandler$1
            @Override // X.C1EKL
            public final void LIZJ() {
                this.LIZ.LJJII().SN0(null, UnifyEditorApi.PausePreviewReason.TRIMMING);
                this.LIZ.LJJII().A11();
                Integer num = this.LIZ.d.getState().LJIIJJI;
                if (num != null) {
                    NLENode nLENode = (NLENode) CollectionsKt___CollectionsKt.getOrNull(this.LIZ.d.getState().LJIIL, num.intValue());
                    if (nLENode == null) {
                        return;
                    }
                    this.LIZ.LJJIFFI().r5().getEditor().LJIJJ.invoke().LJ().LJLILLLLZI(nLENode.getUUID());
                }
            }

            @Override // X.C1EKL
            public final void LIZIZ(int i) {
                this.LIZ.LJJIFFI().tt0(C724850SOq.LIZIZ(i), "trim onClipMove", NLESeekFlag.EDITOR_SEEK_FLAG_LastSeek, null, null, null);
                UnifyEditorTrimMultiPackLogicStrategy unifyEditorTrimMultiPackLogicStrategy = this.LIZ;
                ALambdaS33S0001000_18 aLambdaS33S0001000_18 = new ALambdaS33S0001000_18(i, 10);
                unifyEditorTrimMultiPackLogicStrategy.getClass();
                IUnifyEditorTrimLogicStrategy.DefaultImpls.LIZ(unifyEditorTrimMultiPackLogicStrategy, aLambdaS33S0001000_18);
            }

            @Override // X.C1EKL
            public final void LIZ(int i, int i2, boolean z) {
                NLETimeSpaceNode nLETimeSpaceNode;
                long jLIZIZ;
                NLETimeSpaceNode nLETimeSpaceNode2;
                UnifyEditorTrimMultiPackLogicStrategy unifyEditorTrimMultiPackLogicStrategy = this.LIZ;
                int i3 = i2 + 1;
                Integer num = unifyEditorTrimMultiPackLogicStrategy.d.getState().LJIIJJI;
                if (num != null && (nLETimeSpaceNode2 = (NLETimeSpaceNode) CollectionsKt___CollectionsKt.getOrNull(unifyEditorTrimMultiPackLogicStrategy.d.getState().LJIIL, num.intValue())) != null) {
                    float speedInTrack = ((InterfaceC732090Sgu) CollectionsKt___CollectionsKt.first((List) unifyEditorTrimMultiPackLogicStrategy.LJJIFFI().r5().getEditor().LJIIJ().LLJ())).LJJIJ().getSpeedInTrack();
                    for (InterfaceC732090Sgu interfaceC732090Sgu : unifyEditorTrimMultiPackLogicStrategy.LJJIFFI().r5().getEditor().LJIIJ().LLJ()) {
                        if (Intrinsics.areEqual(interfaceC732090Sgu.LJJIJIIJI(), nLETimeSpaceNode2.getUUID())) {
                            interfaceC732090Sgu.LJIIJJI(speedInTrack, i, i3, C724850SOq.LIZ(nLETimeSpaceNode2.LJIIJJI()), (long) ((C724850SOq.LIZ(nLETimeSpaceNode2.LJIIJJI()) + (i3 - i)) / speedInTrack), "UnifyTrimMultiPackOnClipTrack");
                            unifyEditorTrimMultiPackLogicStrategy.LJJIFFI().r5().getEditor().LJIIJ().LJJJJL(CollectionsKt__CollectionsKt.arrayListOf(ClipTrimDecoration.class));
                            unifyEditorTrimMultiPackLogicStrategy.LJJIFFI().r5().getEditor().LIZLLL().LJJZZI();
                            C715450RvA.LIZ(unifyEditorTrimMultiPackLogicStrategy.LJJIFFI().r5().getEditor());
                        }
                    }
                    throw new NoSuchElementException("Collection contains no element matching the predicate.");
                }
                Integer num2 = this.LIZ.d.getState().LJIIJJI;
                if (num2 == null || (nLETimeSpaceNode = (NLETimeSpaceNode) CollectionsKt___CollectionsKt.getOrNull(this.LIZ.d.getState().LJIIL, num2.intValue())) == null) {
                    return;
                }
                if (z) {
                    jLIZIZ = nLETimeSpaceNode.LJIIJJI();
                } else {
                    jLIZIZ = nLETimeSpaceNode.LIZIZ() - 1000;
                }
                this.LIZ.LJJIFFI().tt0(jLIZIZ, "trim onClipFinish", NLESeekFlag.EDITOR_SEEK_FLAG_LastSeek, null, null, null);
                this.LIZ.LJJIFFI().r5().getEditor().LJIJJ.invoke().LJ().LJJLIIIJ();
                C694510R5y<C767990Txi> c694510R5y2 = c694510R5y;
                if (c694510R5y2 != null) {
                    c694510R5y2.LJI(new C767990Txi(this.LIZ.LJJIFFI().r5(), ((int) nLETimeSpaceNode.LJIIJJI()) / 1000, ((int) nLETimeSpaceNode.LIZIZ()) / 1000));
                }
            }
        };
    }

    public static int LJJI(InterfaceC741680SwN interfaceC741680SwN) {
        return Math.max(C724850SOq.LIZ(interfaceC741680SwN.getEditor().LJIJJ.invoke().LJIIJ().getCurrentPosition()), 0);
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.unifyeditor.panel.editpanel.trim.IUnifyEditorTrimLogicStrategy
    public final void LIZLLL(Intent intent) {
        Integer albumReselectCode;
        Intrinsics.checkNotNullParameter(intent, "intent");
        InfiniComposer infiniComposer = (InfiniComposer) intent.getSerializableExtra("infini_composer");
        if (infiniComposer != null && (albumReselectCode = infiniComposer.getAlbumReselectCode()) != null && albumReselectCode.intValue() == 10102) {
            LJJIFFI().rV("UNIFY_EDITOR_FOCUS", false);
            LJJIFFI().K81(InfiniWindowsPreviewApi.PackFrom.UNIFY_EDITOR_ADD, true, false, new ALambdaS491S0200000_18(infiniComposer, this, 262));
            LJJIFFI().rV("UNIFY_EDITOR_FOCUS", true);
            ExecutorService executorService = VideoQualityWatchDog.LIZ;
            VideoQualityWatchDog.LJJIJIIJIL(intent, LJIJJLI());
        }
    }

    public final int LJJ(InterfaceC741680SwN interfaceC741680SwN) {
        List<InterfaceC741680SwN> listLJJIJLIJ = LJJIFFI().Ae().LJJIJLIJ();
        ArrayList arrayList = new ArrayList();
        int i = 0;
        for (Object obj : listLJJIJLIJ) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            if (i < LJJIFFI().Ae().LJJIJLIJ().indexOf(interfaceC741680SwN)) {
                arrayList.add(obj);
            }
            i = i2;
        }
        Iterator it = arrayList.iterator();
        int duration = 0;
        while (it.hasNext()) {
            duration += ((InterfaceC741680SwN) it.next()).getEditor().LJIIJ().getDuration();
        }
        return duration + Math.max(C724850SOq.LIZ(interfaceC741680SwN.getEditor().LJIJJ.invoke().LJIIJ().getCurrentPosition()), 0);
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.unifyeditor.panel.editpanel.trim.IUnifyEditorTrimLogicStrategy
    public final void LJIIJJI(int i, int i2) {
        UnifyEditorMobHelper.LJIILJJIL(LJIJJLI(), "", UGCMonitor.TYPE_PHOTO);
        LJJIFFI().K81(InfiniWindowsPreviewApi.PackFrom.UNIFY_EDITOR_SWAP, true, false, new ALambdaS30S0102000_18(this, i, i2, 3));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.tools.infini.unifyeditor.panel.editpanel.trim.IUnifyEditorTrimLogicStrategy
    public final void LJFF(int i, String from) {
        Boolean boolValueOf;
        Set<String> set;
        Intrinsics.checkNotNullParameter(from, "from");
        InterfaceC741680SwN interfaceC741680SwN = (InterfaceC741680SwN) CollectionsKt___CollectionsKt.getOrNull(LJJIFFI().Ae().LJJIJLIJ(), i);
        if (interfaceC741680SwN != null) {
            C0SPM c0spm = (C0SPM) LJJIFFI().WL().getValue();
            if (c0spm != null && (set = c0spm.LIZIZ) != null) {
                boolValueOf = Boolean.valueOf(set.contains("UNIFY_EDITOR_FOCUS"));
            } else {
                boolValueOf = null;
            }
            boolean zLIZLLL = C759160TjT.LIZLLL(boolValueOf);
            if (zLIZLLL) {
                LJJIFFI().rV("UNIFY_EDITOR_FOCUS", false);
            }
            LJJIFFI().j70(interfaceC741680SwN, true, true, false, false, zLIZLLL, "UNIFY_EDITOR_FOCUS", InfiniWindowsPreviewApi.PackFrom.TRIM_CLICK);
        }
    }

    public UnifyEditorTrimMultiPackLogicStrategy(ObjectContainer diContainer, FragmentActivity activity, UnifyEditorTrimPanelComponent lifecycleOwner, MutableStateContainer sceneStatesContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(sceneStatesContainer, "sceneStatesContainer");
        this.a = diContainer;
        this.b = activity;
        this.c = lifecycleOwner;
        this.d = sceneStatesContainer;
        this.e = C680170QfM.LIZ(diContainer, InfiniWindowsPreviewApi.class);
        this.f = C680170QfM.LIZ(diContainer, InterfaceC756950Tfu.class);
        this.g = C680170QfM.LIZ(diContainer, CreationData.class);
        this.i = C680170QfM.LIZ(diContainer, C0SM6.class);
        this.j = C680170QfM.LIZ(diContainer, InterfaceC768890TzA.class);
        this.k = C680170QfM.LIZ(diContainer, UnifyEditorApi.class);
        this.l = C680170QfM.LIZ(diContainer, C0SH7.class);
        this.f13588m = "edit_clip";
        this.o = new ArrayList<>();
        this.q = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 846));
        this.r = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 847));
        this.s = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 844));
        this.f13589t = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 840));
        this.u = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 849));
        this.w = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 848));
        this.x = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 842));
        this.y = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 850));
        this.z = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 841));
        this.A = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 845));
        this.B = LazyKt__LazyJVMKt.lazy(AFLambdaS316S0000000_18.get$arr$(678));
    }
}
