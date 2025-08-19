package com.ss.android.ugc.gamora.editor.cutvideo;

import X.AbstractC2274651Dts;
import X.C0R1K;
import X.C0S1H;
import X.C0S2C;
import X.C0S6P;
import X.C0S6S;
import X.C0S6U;
import X.C0S71;
import X.C0S7X;
import X.C0SA6;
import X.C0TXL;
import X.C1879590yu2;
import X.C1900810zSG;
import X.C1AM7;
import X.C1AMG;
import X.C1AMN;
import X.C1G59;
import X.C2181751AKc;
import X.C2200071Aws;
import X.C2268221DjV;
import X.C429380Glp;
import X.C513450Jy8;
import X.C676810QZw;
import X.C680150QfK;
import X.C680170QfM;
import X.C680400Qfj;
import X.C692300Qyv;
import X.C693630R2o;
import X.C701690RXo;
import X.C715310Ruw;
import X.C720040S6d;
import X.C720050S6e;
import X.C720240S6x;
import X.C721060SAb;
import X.C738830Srm;
import X.InterfaceC680210QfQ;
import X.InterfaceC709170Rl2;
import X.InterfaceC716300RwX;
import X.InterfaceC720030S6c;
import X.InterfaceC720080S6h;
import X.InterfaceC730710Seg;
import X.InterfaceC730860Sev;
import Y.ACallableS404S0100000_17;
import Y.AObjectS287S0100000_17;
import android.app.Activity;
import android.text.TextUtils;
import android.util.Pair;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.GamoraAlsExtKt;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.jedi.arch.BaseJediView;
import com.bytedance.jedi.arch.JediViewModel;
import com.bytedance.jedi.arch.State;
import com.bytedance.jedi.arch.SubscriptionConfig;
import com.bytedance.jedi.arch.Tuple1;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.ui_component.UiComponent;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventJsonBuilder;
import com.ss.android.ugc.aweme.services.video.VEVolumeChangeOp;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.ImportVideoInfo;
import com.ss.android.ugc.aweme.shortvideo.VideoPublishEditModelExtKt;
import com.ss.android.ugc.aweme.shortvideo.cut.model.VideoSegment;
import com.ss.android.ugc.aweme.shortvideo.cut.stickingpoint.StickPointMonitorHelper;
import com.ss.android.ugc.aweme.shortvideo.cut.viewmodel.VEVideoCutterViewModel;
import com.ss.android.ugc.aweme.shortvideo.edit.MicroAppModel;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModelExt;
import com.ss.android.ugc.aweme.shortvideo.edit.multiedit.data.MultiEditVideoRecordData;
import com.ss.android.ugc.aweme.shortvideo.edit.multiedit.data.MultiEditVideoSegmentRecordData;
import com.ss.android.ugc.aweme.shortvideo.edit.multiedit.data.MultiEditVideoStatusRecordData;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.mvtemplate.videoimagemixed.VideoImageMixedPresenter;
import com.ss.android.ugc.aweme.shortvideo.ui.TimeSpeedModelExtension;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import com.ss.android.ugc.gamora.editor.EditRootScene;
import com.ss.android.ugc.gamora.editor.cutvideo.controller.EditCutVideoController;
import com.ss.android.ugc.gamora.editor.cutvideo.controller.EditCutVideoEditorPresenter;
import com.ss.android.ugc.gamora.editor.music.EditMusicState;
import com.ss.android.ugc.gamora.editor.music.EditMusicViewModel;
import com.ss.android.ugc.tools.utils.FileUtils;
import com.ss.android.vesdk.VECommonCallback;
import com.ss.android.vesdk.VEEditor;
import dmt.av.video.editorfactory.VEVideoEditor;
import io.reactivex.disposables.CompositeDisposable;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS373S0000000_17;
import kotlin.jvm.internal.ALambdaS542S0200000_17;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.ALambdaS87S0110000_17;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.ALambdaS954S0100000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.reflect.KProperty1;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes10.dex */
public final class AdvancedEditComponent extends UiComponent<AdvancedEditViewModel> implements InterfaceC680210QfQ, BaseJediView, InterfaceC720080S6h {
    public static final /* synthetic */ KProperty<Object>[] B;
    public final Lazy A;
    public final ObjectContainer g;
    public final AbstractC2274651Dts h;
    public boolean i;
    public int j;
    public boolean k;
    public final Function1<Lifecycle, AdvancedEditViewModel> l;

    /* renamed from: m, reason: collision with root package name */
    public final FragmentActivity f13820m;
    public final Lazy n;
    public final C692300Qyv<Boolean> o;
    public final Lazy p;
    public final Lazy q;
    public final Lazy r;
    public final C680150QfK s;

    /* renamed from: t, reason: collision with root package name */
    public final C720040S6d f13821t;
    public final EditCutVideoController u;
    public boolean v;
    public EditMusicViewModel w;
    public VEVideoCutterViewModel x;
    public final List<C0S6U> y;
    public final Lazy z;

    @Override // com.bytedance.ui_component.UiComponent
    public final void B0() {
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.g;
    }

    @Override // com.bytedance.ui_component.UiComponent
    public final AbstractC2274651Dts t0() {
        return this.h;
    }

    @Override // com.bytedance.ui_component.UiComponent
    public final Function1<Lifecycle, AdvancedEditViewModel> x0() {
        return this.l;
    }

    @Override // X.InterfaceC720080S6h
    public final List<VideoSegment> LJIJJLI() {
        return this.u.LJ();
    }

    public final EventJsonBuilder E0() {
        return C0SA6.LIZIZ(new AdvancedEditComponent$baseCountEvent$1(this));
    }

    public final EventJsonBuilder F0() {
        return C0SA6.LIZLLL(T0(), new AdvancedEditComponent$baseEvent$1(this));
    }

    public final InterfaceC716300RwX P0() {
        return (InterfaceC716300RwX) this.p.getValue();
    }

    public final C0S1H Q0() {
        return (C0S1H) P0().Ll().getValue();
    }

    public final VideoPublishEditModel T0() {
        return (VideoPublishEditModel) this.s.getValue(this, B[0]);
    }

    @Override // com.bytedance.ui_component.UiComponent, com.bytedance.als.LogicComponent
    public final void onDestroy() {
        super.onDestroy();
        C720040S6d c720040S6d = this.f13821t;
        c720040S6d.getClass();
        CompositeDisposable compositeDisposable = C1879590yu2.LIZ;
        C1879590yu2.LJI(c720040S6d.LIZ);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(AdvancedEditComponent.class, "videoPublishEditModel", "getVideoPublishEditModel()Lcom/ss/android/ugc/aweme/shortvideo/edit/VideoPublishEditModel;", 0);
        Reflection.property1(propertyReference1Impl);
        B = new KProperty[]{propertyReference1Impl};
    }

    @Override // X.InterfaceC720080S6h
    public final void H() {
        Task.callInBackground(new ACallableS404S0100000_17(this, 15));
        if (this.v) {
            this.u.LIZ();
            this.v = false;
        }
    }

    public final EventJsonBuilder I0() {
        VideoPublishEditModel videoPublishEditModel = T0();
        AdvancedEditComponent$baseTypeEvent$1 advancedEditComponent$baseTypeEvent$1 = new AdvancedEditComponent$baseTypeEvent$1(this);
        Intrinsics.checkNotNullParameter(videoPublishEditModel, "videoPublishEditModel");
        return C0SA6.LJ((String) advancedEditComponent$baseTypeEvent$1.invoke(), VideoPublishEditModelExtKt.LJJJI(videoPublishEditModel));
    }

    @Override // X.InterfaceC720080S6h
    public final void LLI() {
        C2200071Aws c2200071Aws;
        VEVideoEditor vEVideoEditorSA = P0().sA();
        if (vEVideoEditorSA != null && (c2200071Aws = vEVideoEditorSA.LJI) != null) {
            c2200071Aws.d = true;
        }
    }

    public final void U0() {
        VEVideoCutterViewModel vEVideoCutterViewModel = this.x;
        if (vEVideoCutterViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("veVideoCutterViewModel");
            vEVideoCutterViewModel = null;
        }
        vEVideoCutterViewModel.Yk1(new C2181751AKc(0L, VEEditor.SEEK_MODE.EDITOR_SEEK_FLAG_LastSeek, new InterfaceC730860Sev() { // from class: com.ss.android.ugc.gamora.editor.cutvideo.AdvancedEditComponent$seekToAndAutoPlay$1
            public final /* synthetic */ boolean LIZ = true;

            @Override // X.InterfaceC730860Sev
            public final void LIZ(int i) {
                if (this.LIZ) {
                    ThreadExtensionKt.LIZLLL(0L, new ALambdaS848S0100000_17(this.LIZIZ, 901));
                }
            }
        }));
    }

    @Override // X.InterfaceC720080S6h
    public final void k0() {
        C2268221DjV.LIZ().getPublishService().LIZIZ(T0(), P0().Ll().getValue());
    }

    public final void V0() {
        String appId;
        MicroAppModel microAppModel = T0().microAppModel;
        if (microAppModel != null) {
            appId = microAppModel.getAppId();
        } else {
            appId = null;
        }
        String creationId = T0().getEditContextModel().getCreationId();
        C0S1H c0s1hQ0 = Q0();
        if (c0s1hQ0 != null) {
            BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, null, null, new AdvancedEditComponent$uploadExtractFrame$1$1(creationId, appId, c0s1hQ0.getDuration(), null), 3, null);
        }
    }

    public final long W0() {
        if (T0().canvasSupportCut() && !T0().canvasCanExceedMaxCutTime()) {
            return T0().getCanvasCutSuggestTime();
        }
        return 3600000L;
    }

    public final void jF0() {
        int i;
        String str;
        T0().copyMultiEditMusicInfo();
        MultiEditVideoRecordData multiEditVideoRecordData = T0().multiEditVideoRecordData.curMultiEditVideoRecordData;
        if (this.i) {
            if (multiEditVideoRecordData.musicPath == null) {
                AVMusic aVMusic = this.f13821t.LJFF;
                if (aVMusic != null) {
                    str = aVMusic.path;
                } else {
                    str = null;
                }
                multiEditVideoRecordData.musicPath = str;
            }
            i = this.j;
        } else {
            VEVideoEditor vEVideoEditorSA = P0().sA();
            Intrinsics.checkNotNull(vEVideoEditorSA);
            vEVideoEditorSA.getClass();
            i = -1;
        }
        multiEditVideoRecordData.musicIndex = i;
        multiEditVideoRecordData.musicDuration = C721060SAb.LIZ(T0().multiEditVideoRecordData.recordMusic, multiEditVideoRecordData.musicPath);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r4v3 */
    public final void O0() {
        ?? r4;
        List<VideoSegment> listLJIJJLI = LJIJJLI();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = listLJIJJLI.iterator();
        while (true) {
            r4 = 1;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (true ^ ((VideoSegment) next).j) {
                arrayList.add(next);
            }
        }
        C0TXL.LIZ((C0S1H) P0().Ll().getValue(), arrayList);
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            VideoSegment videoSegment = (VideoSegment) it2.next();
            int[] iArrLIZLLL = videoSegment.LIZLLL();
            arrayList2.add(new ImportVideoInfo(iArrLIZLLL[0], iArrLIZLLL[r4], videoSegment.LIZIZ(), videoSegment.LIZJ(), videoSegment.LJI(r4), videoSegment.c, videoSegment.LJ() - videoSegment.LJIIIIZZ(), videoSegment.x, videoSegment.y, videoSegment.z, videoSegment.A, videoSegment.LJFF(), videoSegment.LJII(), videoSegment.LJI(false), videoSegment.C, false));
            r4 = 1;
        }
        if (T0().importInfoList == null) {
            T0().importInfoList = new ArrayList<>();
        }
        ArrayList<ImportVideoInfo> arrayList3 = T0().importInfoList;
        Intrinsics.checkNotNull(arrayList3);
        arrayList3.clear();
        ArrayList<ImportVideoInfo> arrayList4 = T0().importInfoList;
        Intrinsics.checkNotNull(arrayList4);
        arrayList4.addAll(arrayList2);
    }

    @Override // X.InterfaceC720080S6h
    public final void t() {
        this.i = false;
        T0().getEditImportModel().setMusicSyncMode(false);
        EditCutVideoController editCutVideoController = this.u;
        editCutVideoController.LIZIZ = false;
        MultiEditVideoRecordData multiEditVideoRecordData = editCutVideoController.LJ;
        MultiEditVideoRecordData multiEditVideoRecordData2 = null;
        if (multiEditVideoRecordData == null) {
            Intrinsics.throwUninitializedPropertyAccessException("curRecordData");
            multiEditVideoRecordData = null;
        }
        List<MultiEditVideoSegmentRecordData> list = multiEditVideoRecordData.segmentDataList;
        if (list != null) {
            for (MultiEditVideoSegmentRecordData multiEditVideoSegmentRecordData : list) {
                if (C429380Glp.LIZIZ(C429380Glp.LIZ, multiEditVideoSegmentRecordData.videoPath)) {
                    multiEditVideoSegmentRecordData.videoLength = 3000000L;
                }
                multiEditVideoSegmentRecordData.startTime = 0L;
                multiEditVideoSegmentRecordData.endTime = multiEditVideoSegmentRecordData.videoLength / 1000;
            }
        }
        MultiEditVideoRecordData multiEditVideoRecordData3 = editCutVideoController.LJ;
        if (multiEditVideoRecordData3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("curRecordData");
            multiEditVideoRecordData3 = null;
        }
        editCutVideoController.LJFF(multiEditVideoRecordData3);
        EditCutVideoEditorPresenter editCutVideoEditorPresenter = editCutVideoController.LIZ;
        MultiEditVideoRecordData multiEditVideoRecordData4 = editCutVideoController.LJ;
        if (multiEditVideoRecordData4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("curRecordData");
        } else {
            multiEditVideoRecordData2 = multiEditVideoRecordData4;
        }
        editCutVideoEditorPresenter.LIZIZ(multiEditVideoRecordData2, 0, editCutVideoController.LIZIZ());
        T0().voiceVolume = 1.0f;
        if (VideoPublishEditModelExt.LJJIJIL(T0()) && this.k) {
            N0(false);
        } else {
            N0(true);
        }
        C0S1H c0s1h = this.u.LIZ.LIZ;
        if (c0s1h != null) {
            c0s1h.LJFF();
        }
        C0S1H c0s1hQ0 = Q0();
        Intrinsics.checkNotNull(c0s1hQ0);
        C715310Ruw.LIZLLL("setOriginVolume", c0s1hQ0, new ALambdaS901S0100000_17(this, 796));
        C0S1H c0s1hQ02 = Q0();
        if (c0s1hQ02 != null) {
            ((InterfaceC709170Rl2) this.q.getValue()).of(c0s1hQ02.getDuration());
        }
        U0();
        C0SA6.LJI(T0(), new AdvancedEditComponent$mobChangeSyncMode$1(this), new AdvancedEditComponent$mobChangeSyncMode$2(this));
        D0(LJIJJLI(), false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v46, types: [X.0S6O] */
    @Override // com.bytedance.ui_component.UiComponent, com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
        JediViewModel jediViewModelLIZ = C680400Qfj.LIZ(this.g, this.f13820m).LIZ(EditMusicViewModel.class);
        Intrinsics.checkNotNullExpressionValue(jediViewModelLIZ, "get(...)");
        this.w = (EditMusicViewModel) jediViewModelLIZ;
        this.x = (VEVideoCutterViewModel) C738830Srm.LIZJ(this.f13820m, this.h).get(VEVideoCutterViewModel.class);
        EditCutVideoController editCutVideoController = this.u;
        VideoPublishEditModel model = T0();
        editCutVideoController.getClass();
        Intrinsics.checkNotNullParameter(model, "model");
        AVMusic aVMusic = null;
        MultiEditVideoRecordData multiEditVideoRecordData = null;
        aVMusic = null;
        aVMusic = null;
        if (!editCutVideoController.LIZLLL) {
            editCutVideoController.LIZJ = model;
            editCutVideoController.LJIIIZ = model.getEditImportModel().getFromCut();
            MultiEditVideoStatusRecordData multiEditVideoStatusRecordData = model.multiEditVideoRecordData;
            if (multiEditVideoStatusRecordData != null && multiEditVideoStatusRecordData.curMultiEditVideoRecordData != null && !C676810QZw.LIZ(multiEditVideoStatusRecordData.curMultiEditVideoRecordData.segmentDataList)) {
                multiEditVideoStatusRecordData.isMultiEditRetake();
                ArrayList<TimeSpeedModelExtension> arrayList = multiEditVideoStatusRecordData.originalSegments;
                if (arrayList != null) {
                    editCutVideoController.LJFF = arrayList;
                    ArrayList<TimeSpeedModelExtension> arrayList2 = multiEditVideoStatusRecordData.editSegments;
                    if (arrayList2 == null) {
                        arrayList2 = new ArrayList<>(arrayList);
                    }
                    editCutVideoController.LJII = arrayList2;
                    ArrayList<TimeSpeedModelExtension> arrayList3 = multiEditVideoStatusRecordData.restoreSegments;
                    if (arrayList3 == null) {
                        arrayList3 = new ArrayList<>(editCutVideoController.LJII);
                    }
                    editCutVideoController.LJI = arrayList3;
                }
                MultiEditVideoRecordData curMultiEditVideoRecordData = multiEditVideoStatusRecordData.curMultiEditVideoRecordData;
                Intrinsics.checkNotNullExpressionValue(curMultiEditVideoRecordData, "curMultiEditVideoRecordData");
                editCutVideoController.LJ = curMultiEditVideoRecordData;
                if (multiEditVideoStatusRecordData.restoreMultiEditVideoRecordData == null) {
                    String str = C0S7X.LIZ;
                    C0S7X.LIZIZ(multiEditVideoStatusRecordData.curMultiEditVideoRecordData, null);
                }
                String str2 = C0S7X.LIZ;
                MultiEditVideoRecordData multiEditVideoRecordData2 = editCutVideoController.LJ;
                if (multiEditVideoRecordData2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("curRecordData");
                    multiEditVideoRecordData2 = null;
                }
                C0S7X.LIZIZ(multiEditVideoRecordData2, null);
                editCutVideoController.LIZLLL = true;
            }
        }
        EditCutVideoController editCutVideoController2 = this.u;
        C0S1H c0s1hQ0 = Q0();
        if (!editCutVideoController2.LIZLLL) {
            C1G59.LJIILIIL(C0S6S.LIZIZ, "initVEEditorPresenter isInit is false");
        } else {
            final EditCutVideoEditorPresenter editCutVideoEditorPresenter = editCutVideoController2.LIZ;
            editCutVideoEditorPresenter.LIZ = c0s1hQ0;
            if (c0s1hQ0 != null) {
                c0s1hQ0.LJJJI(new VECommonCallback() { // from class: X.0Ruj
                    @Override // com.ss.android.vesdk.VECommonCallback
                    public final /* synthetic */ void onCallBackForTrack(int i, int i2, float f, long j) {
                        VECommonCallback.CC.$default$onCallBackForTrack(this, i, i2, f, j);
                    }

                    @Override // com.ss.android.vesdk.VECommonCallback
                    public final void onCallback(int i, int i2, float f, String str3) {
                        if (i == 4101) {
                            editCutVideoEditorPresenter.getClass();
                        } else {
                            if (i != 4098) {
                                return;
                            }
                            editCutVideoEditorPresenter.getClass();
                        }
                    }
                });
            }
            editCutVideoController2.LJIIIIZZ = c0s1hQ0;
            if (c0s1hQ0 != null) {
                MultiEditVideoRecordData multiEditVideoRecordData3 = editCutVideoController2.LJ;
                if (multiEditVideoRecordData3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("curRecordData");
                    multiEditVideoRecordData3 = null;
                }
                editCutVideoController2.LIZ.LIZIZ = new C720240S6x(c0s1hQ0, C0S71.LIZLLL(multiEditVideoRecordData3));
            }
            MultiEditVideoRecordData multiEditVideoRecordData4 = editCutVideoController2.LJ;
            if (multiEditVideoRecordData4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("curRecordData");
                multiEditVideoRecordData4 = null;
            }
            List<MultiEditVideoSegmentRecordData> segmentDataList = multiEditVideoRecordData4.segmentDataList;
            Intrinsics.checkNotNullExpressionValue(segmentDataList, "segmentDataList");
            int i = 0;
            for (Object obj : segmentDataList) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                MultiEditVideoSegmentRecordData multiEditVideoSegmentRecordData = (MultiEditVideoSegmentRecordData) obj;
                EditCutVideoEditorPresenter editCutVideoEditorPresenter2 = editCutVideoController2.LIZ;
                String videoPath = multiEditVideoSegmentRecordData.videoPath;
                Intrinsics.checkNotNullExpressionValue(videoPath, "videoPath");
                editCutVideoController2.LJIIJ.put(multiEditVideoSegmentRecordData.videoPath, editCutVideoEditorPresenter2.LIZ(0, i, videoPath, null));
                if (!TextUtils.isEmpty(multiEditVideoSegmentRecordData.audioPath)) {
                    EditCutVideoEditorPresenter editCutVideoEditorPresenter3 = editCutVideoController2.LIZ;
                    String audioPath = multiEditVideoSegmentRecordData.audioPath;
                    Intrinsics.checkNotNullExpressionValue(audioPath, "audioPath");
                    editCutVideoController2.LJIIJJI.put(multiEditVideoSegmentRecordData.audioPath, editCutVideoEditorPresenter3.LIZ(1, i, audioPath, "ORIGIN"));
                }
                i = i2;
            }
            MultiEditVideoRecordData multiEditVideoRecordData5 = editCutVideoController2.LJ;
            if (multiEditVideoRecordData5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("curRecordData");
                multiEditVideoRecordData5 = null;
            }
            multiEditVideoRecordData5.segmentDataList.size();
        }
        selectNonNullSubscribe((JediViewModel) this.n.getValue(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.gamora.editor.cutvideo.AdvancedEditComponent$initObserver$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj2) {
                return ((EditCutVideoState) obj2).isMusicSyncOn();
            }
        }, new SubscriptionConfig(), new ALambdaS954S0100000_17(this, 99));
        if (C0S6P.LIZ(T0())) {
            selectNonNullSubscribe((JediViewModel) this.n.getValue(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.gamora.editor.cutvideo.AdvancedEditComponent$initObserver$3
                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj2) {
                    return ((EditCutVideoState) obj2).getRestoreMusicSync();
                }
            }, new SubscriptionConfig(), new ALambdaS954S0100000_17(this, 100));
            EditMusicViewModel editMusicViewModel = this.w;
            if (editMusicViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("musicViewModel");
                editMusicViewModel = null;
            }
            subscribeMultiEvent(editMusicViewModel, new PropertyReference1Impl() { // from class: com.ss.android.ugc.gamora.editor.cutvideo.AdvancedEditComponent$initObserver$5
                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj2) {
                    return ((EditMusicState) obj2).getSelectMusic();
                }
            }, new SubscriptionConfig(), new ALambdaS954S0100000_17(this, 101));
            EditMusicViewModel editMusicViewModel2 = this.w;
            if (editMusicViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("musicViewModel");
                editMusicViewModel2 = null;
            }
            subscribeEvent(editMusicViewModel2, new PropertyReference1Impl() { // from class: com.ss.android.ugc.gamora.editor.cutvideo.AdvancedEditComponent$initObserver$7
                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj2) {
                    return ((EditMusicState) obj2).getStartSelectMusic();
                }
            }, new SubscriptionConfig(), new ALambdaS954S0100000_17(this, 102));
            P0().xs0().observe(this, new AObjectS287S0100000_17(this, 155));
        }
        P0().e5().observe(this, new AObjectS287S0100000_17(this, 154));
        if (C0S6P.LIZ(T0())) {
            final C720040S6d c720040S6d = this.f13821t;
            c720040S6d.LIZLLL.LIZIZ(c720040S6d.LIZ);
            C1AM7 c1am7 = c720040S6d.LIZLLL;
            C1AMN c1amn = new C1AMN() { // from class: X.0S6f
                @Override // X.C1AMN
                public final void LIZ() {
                }

                @Override // X.C1AMN
                public final void onStart() {
                    c720040S6d.LIZIZ.LLI();
                    c720040S6d.LIZIZ.LLJJJIL(false);
                    c720040S6d.LJI = System.currentTimeMillis();
                }

                @Override // X.C1AMN
                public final void LIZIZ(boolean z, boolean z2, boolean z3) throws IOException {
                    if (z) {
                        LJIIJ();
                        FragmentActivity fragmentActivity = c720040S6d.LIZ;
                        CreativeStyleToastFactory.LIZJ(fragmentActivity, fragmentActivity.getResources().getString(R.string.__res_0x7f118634));
                        c720040S6d.getClass();
                        c720040S6d.LIZIZ.k0();
                    }
                    if (z3) {
                        String str3 = C1900810zSG.LIZ;
                        C1900810zSG.LJIIIZ(c720040S6d.LIZJ.LIZ, new InterfaceC1900860zSL() { // from class: X.0S6q
                            @Override // X.InterfaceC1900860zSL
                            public final void LIZ(Throwable th) {
                                String str4 = C1900810zSG.LIZ;
                                FileUtils.LJIJI(new File(C1900810zSG.LIZIZ).getPath());
                            }

                            @Override // X.InterfaceC1900860zSL
                            public final void onSuccess(String tokenKey) {
                                Intrinsics.checkNotNullParameter(tokenKey, "tokenKey");
                                String str4 = C1900810zSG.LIZ;
                                C1900810zSG.LIZ = tokenKey;
                                FileUtils.LJIJI(new File(C1900810zSG.LIZIZ).getPath());
                            }
                        });
                    }
                    StickPointMonitorHelper.LJFF(System.currentTimeMillis() - c720040S6d.LJI, z, z2);
                }
            };
            c1am7.getClass();
            c1am7.LJFF = c1amn;
            final C720040S6d c720040S6d2 = this.f13821t;
            C0S1H c0s1hQ02 = Q0();
            c720040S6d2.LIZLLL.LIZ = c0s1hQ02;
            List<VideoSegment> listLJIJJLI = c720040S6d2.LIZIZ.LJIJJLI();
            if (!C676810QZw.LIZ(listLJIJJLI)) {
                ArrayList arrayList4 = new ArrayList();
                int i3 = 0;
                for (Object obj2 : listLJIJJLI) {
                    int i4 = i3 + 1;
                    if (i3 < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    VideoSegment videoSegment = (VideoSegment) obj2;
                    if (!videoSegment.j && !videoSegment.r && !c720040S6d2.LIZLLL.LJIIJJI.contains(videoSegment.LJI(false)) && !C429380Glp.LIZIZ(C429380Glp.LIZ, videoSegment.LJI(false))) {
                        arrayList4.add(videoSegment);
                    }
                    i3 = i4;
                }
            }
            String str3 = C1900810zSG.LIZ;
            C720050S6e c720050S6e = c720040S6d2.LIZJ;
            c720050S6e.LIZ = c0s1hQ02;
            c720050S6e.LIZLLL = new InterfaceC720030S6c() { // from class: X.0S6N
                @Override // X.InterfaceC720030S6c
                public final boolean LIZ() {
                    return true;
                }

                @Override // X.InterfaceC720030S6c
                public final void LIZIZ(long j) {
                }

                @Override // X.InterfaceC720030S6c
                public final List<VideoSegment> LIZJ() {
                    return c720040S6d2.LIZIZ.LJIJJLI();
                }

                @Override // X.InterfaceC720030S6c
                public final Object LIZLLL(int i5, List<? extends VideoSegment> list, Continuation<? super Unit> continuation) {
                    getClass();
                    if (i5 != 6 && i5 != 7) {
                        Object objQ = c720040S6d2.LIZIZ.Q(list, continuation);
                        if (objQ == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                            return objQ;
                        }
                        return Unit.INSTANCE;
                    }
                    return Unit.INSTANCE;
                }
            };
            if (T0().fromDraft()) {
                boolean zMusicSyncMode = T0().musicSyncMode();
                this.i = zMusicSyncMode;
                if (zMusicSyncMode) {
                    C1G59.LJIILIIL(C0S6S.LIZIZ, "draft music sync");
                    AVMusic aVMusic2 = C701690RXo.LJ().LIZ;
                    if (aVMusic2 != null) {
                        C720040S6d c720040S6d3 = this.f13821t;
                        C720050S6e c720050S6e2 = c720040S6d3.LIZJ;
                        c720050S6e2.LJ = 0;
                        c720040S6d3.LJFF = aVMusic2;
                        c720050S6e2.LIZIZ = aVMusic2;
                        C1900810zSG.LJIIIIZZ(aVMusic2);
                        C720040S6d c720040S6d4 = this.f13821t;
                        int i5 = T0().mMusicStart;
                        int i6 = aVMusic2.duration;
                        int i7 = T0().mMusicStart;
                        MultiEditVideoRecordData multiEditVideoRecordData6 = this.u.LJ;
                        if (multiEditVideoRecordData6 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("curRecordData");
                        } else {
                            multiEditVideoRecordData = multiEditVideoRecordData6;
                        }
                        Pair<Integer, Integer> playInOutTime = multiEditVideoRecordData.getPlayInOutTime();
                        int iIntValue = ((Number) playInOutTime.second).intValue();
                        Object first = playInOutTime.first;
                        Intrinsics.checkNotNullExpressionValue(first, "first");
                        c720040S6d4.LIZ(i5, Math.min(i6, i7 + (iIntValue - ((Number) first).intValue())));
                    }
                    D0(LJIJJLI(), true);
                } else {
                    InterfaceC716300RwX interfaceC716300RwXP0 = P0();
                    VEVolumeChangeOp vEVolumeChangeOpOfVoice = VEVolumeChangeOp.ofVoice(T0().voiceVolume);
                    Intrinsics.checkNotNullExpressionValue(vEVolumeChangeOpOfVoice, "ofVoice(...)");
                    interfaceC716300RwXP0.XL0(vEVolumeChangeOpOfVoice);
                }
            } else {
                C1G59.LJIILIIL(C0S6S.LIZIZ, "edit music sync");
                List<AVMusic> list = T0().musicSyncMusicList;
                if (list != null && !list.isEmpty() && list.size() > 0) {
                    aVMusic = list.get(0);
                }
                C715310Ruw.LJ("", new ALambdaS848S0100000_17(aVMusic, 898));
                jF0();
                C720040S6d.LIZLLL(this.f13821t, aVMusic, T0().mMusicStart, 4);
                C701690RXo.LJ().LJI(aVMusic, false);
            }
        } else {
            N0(true);
        }
        this.k = this.f13820m.getIntent().getBooleanExtra("shop_is_all_image", false);
        if (VideoPublishEditModelExt.LJJIJIL(T0()) && this.k) {
            N0(false);
        }
        P0().tA0(new C0S2C() { // from class: X.0S6O
            @Override // X.C0S2C
            public final boolean LIZ() {
                return this.LIZ.i;
            }

            @Override // X.C0S2C
            public final boolean LIZIZ() {
                return C0S6P.LIZ(this.LIZ.T0());
            }
        });
        if (ABManager.getInstance().getIntValue(true, "enable_hd_strategy", 31744, 0) == 2) {
            O0();
        }
        CreativeMonitorExperiment.LJII("music_sync_init", new ALambdaS901S0100000_17(this, 795));
    }

    @Override // X.InterfaceC720080S6h
    public final void LJJJJLL(boolean z) {
        CreativeMonitorExperiment.LJII("music_sync_downloadAlgorithm", new ALambdaS87S0110000_17(this, z, 22));
    }

    @Override // X.InterfaceC720080S6h
    public final void LLJILJIL(boolean z) {
        CreativeMonitorExperiment.LJII("music_sync_result", new ALambdaS87S0110000_17(this, z, 24));
    }

    @Override // X.InterfaceC720080S6h
    public final void LLLLLILLIL(boolean z) {
        CreativeMonitorExperiment.LJII("music_sync_downloadMusic", new ALambdaS87S0110000_17(this, z, 23));
    }

    @Override // X.InterfaceC720080S6h
    public final void LLLZI(boolean z) {
        CreativeMonitorExperiment.LJII("music_sync_updateAlgorithmFromNormal", new ALambdaS87S0110000_17(this, z, 25));
    }

    @Override // X.InterfaceC720080S6h
    public final void LLJJJIL(boolean z) {
        if (z) {
            C0S1H c0s1hQ0 = Q0();
            if (c0s1hQ0 != null) {
                c0s1hQ0.play();
                return;
            }
            return;
        }
        C0S1H c0s1hQ02 = Q0();
        if (c0s1hQ02 == null) {
            return;
        }
        c0s1hQ02.pause();
    }

    @Override // X.InterfaceC720080S6h
    public final void showLoading(boolean z) {
        if (z) {
            ((C1AMG) this.A.getValue()).LIZJ();
        } else {
            ((C1AMG) this.A.getValue()).LIZ();
        }
    }

    @Override // X.InterfaceC720080S6h
    public final void F(int i) {
        String str;
        this.j = i;
        EditCutVideoController editCutVideoController = this.u;
        AVMusic aVMusic = this.f13821t.LJFF;
        MultiEditVideoRecordData multiEditVideoRecordData = editCutVideoController.LJ;
        MultiEditVideoRecordData multiEditVideoRecordData2 = null;
        if (multiEditVideoRecordData == null) {
            Intrinsics.throwUninitializedPropertyAccessException("curRecordData");
            multiEditVideoRecordData = null;
        }
        multiEditVideoRecordData.musicIndex = i;
        MultiEditVideoRecordData multiEditVideoRecordData3 = editCutVideoController.LJ;
        if (multiEditVideoRecordData3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("curRecordData");
            multiEditVideoRecordData3 = null;
        }
        if (aVMusic == null || (str = aVMusic.path) == null) {
            str = "";
        }
        multiEditVideoRecordData3.musicDuration = C721060SAb.LIZ(aVMusic, str);
        EditCutVideoEditorPresenter editCutVideoEditorPresenter = editCutVideoController.LIZ;
        MultiEditVideoRecordData multiEditVideoRecordData4 = editCutVideoController.LJ;
        if (multiEditVideoRecordData4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("curRecordData");
        } else {
            multiEditVideoRecordData2 = multiEditVideoRecordData4;
        }
        editCutVideoEditorPresenter.LIZIZ(multiEditVideoRecordData2, 0, editCutVideoController.LIZIZ());
    }

    public final void N0(boolean z) {
        EditMusicViewModel editMusicViewModel = this.w;
        EditMusicViewModel editMusicViewModel2 = null;
        if (editMusicViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("musicViewModel");
            editMusicViewModel = null;
        }
        editMusicViewModel.Yk1(z);
        EditMusicViewModel editMusicViewModel3 = this.w;
        if (editMusicViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("musicViewModel");
        } else {
            editMusicViewModel2 = editMusicViewModel3;
        }
        editMusicViewModel2.Yf1();
        if (T0().getEditImportModel().getFromCut()) {
            String uploadPath = T0().getEditMusicModel().getUploadPath();
            if (uploadPath == null || uploadPath.length() == 0) {
                P0().ve0().observe(this, new C513450Jy8(new ALambdaS901S0100000_17(this, 794)));
            }
        }
    }

    public final void D0(List list, boolean z) {
        if (T0().isVideoImageMixFastImport()) {
            ((VideoImageMixedPresenter) this.z.getValue()).LIZIZ = z;
            ((VideoImageMixedPresenter) this.z.getValue()).LIZIZ(list);
        } else {
            ((VideoImageMixedPresenter) this.z.getValue()).LIZIZ = false;
            ((VideoImageMixedPresenter) this.z.getValue()).LIZIZ(list);
        }
    }

    @Override // X.InterfaceC720080S6h
    public final Object Q(List<? extends VideoSegment> list, Continuation<? super Unit> continuation) {
        SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation));
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new AdvancedEditComponent$updateAllVideoSceneTime$2$1(this, list, safeContinuation, null), 3, null);
        Object orThrow = safeContinuation.getOrThrow();
        if (orThrow == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        if (orThrow == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return orThrow;
        }
        return Unit.INSTANCE;
    }

    public AdvancedEditComponent(ObjectContainer diContainer, EditRootScene parentScene) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        this.g = diContainer;
        this.h = parentScene;
        this.j = -1;
        this.l = AFLambdaS373S0000000_17.get$arr$(283);
        Activity activity = parentScene.getActivity();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        FragmentActivity fragmentActivity = (FragmentActivity) activity;
        this.f13820m = fragmentActivity;
        this.n = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS542S0200000_17(parentScene, this, 107));
        this.o = new C692300Qyv<>(null);
        this.p = GamoraAlsExtKt.LIZ(this, InterfaceC716300RwX.class);
        this.q = GamoraAlsExtKt.LIZ(this, InterfaceC709170Rl2.class);
        this.r = GamoraAlsExtKt.LIZIZ(this, InterfaceC730710Seg.class);
        this.s = C680170QfM.LIZ(diContainer, VideoPublishEditModel.class);
        this.f13821t = new C720040S6d(fragmentActivity, this);
        this.u = new EditCutVideoController(fragmentActivity);
        new ArrayList();
        this.y = new ArrayList();
        this.z = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 900));
        this.A = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 897));
    }

    @Override // com.bytedance.jedi.arch.BaseJediView
    public final <S extends State, A> void selectNonNullSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, SubscriptionConfig<Tuple1<A>> subscriptionConfig, Function2<? super BaseJediView, ? super A, Unit> function2) {
        BaseJediView.DefaultImpls.LIZJ(this, jediViewModel, kProperty1, subscriptionConfig, function2);
    }

    @Override // com.bytedance.jedi.arch.BaseJediView
    public final <S extends State, A> void subscribeEvent(JediViewModel<S> jediViewModel, KProperty1<S, ? extends C693630R2o<? extends A>> kProperty1, SubscriptionConfig<Tuple1<C693630R2o<A>>> subscriptionConfig, Function2<? super BaseJediView, ? super A, Unit> function2) {
        BaseJediView.DefaultImpls.LJIIJ(this, jediViewModel, kProperty1, subscriptionConfig, function2);
    }

    @Override // com.bytedance.jedi.arch.BaseJediView
    public final <S extends State, A> void subscribeMultiEvent(JediViewModel<S> jediViewModel, KProperty1<S, ? extends C0R1K<? extends A>> kProperty1, SubscriptionConfig<Tuple1<C0R1K<A>>> subscriptionConfig, Function2<? super BaseJediView, ? super A, Unit> function2) {
        BaseJediView.DefaultImpls.LJIIL(this, jediViewModel, kProperty1, subscriptionConfig, function2);
    }
}
