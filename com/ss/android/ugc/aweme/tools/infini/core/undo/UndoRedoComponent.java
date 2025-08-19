package com.ss.android.ugc.aweme.tools.infini.core.undo;

import X.C0SM0;
import X.C0SM3;
import X.C0SM4;
import X.C0SM7;
import X.C0SM9;
import X.C0SMC;
import X.C0SMD;
import X.C0SME;
import X.C0SMF;
import X.C0SMG;
import X.C0SMM;
import X.C0SMR;
import X.C1G59;
import X.C414570G7g;
import X.C434050GtM;
import X.C680150QfK;
import X.C680170QfM;
import X.C713860Rsb;
import X.InterfaceC1882870yzK;
import X.InterfaceC383470Ety;
import X.InterfaceC680210QfQ;
import X.InterfaceC741680SwN;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.lifecycle.ViewModelStore;
import com.bytedance.als.LogicComponent;
import com.bytedance.ies.nle.editor_jni.NLEEditor;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLENode;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.ies.nle.editor_jni.NLETrackType;
import com.bytedance.ies.nle.editor_jni.NodeChangeInfo;
import com.bytedance.ies.nle.editor_jni.NodeChangeType;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.note.NoteMobUtils;
import com.ss.android.ugc.aweme.publish.settingsmanager.bean.RequestToken;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.audio.INLEMusicEditorRuntime;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.filter.IAdjustmentEditor;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.filter.IFilterEditor;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.sticker.bean.BaseStickerParams;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.undo.DataBindingBizType;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.undo.DiffType;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.undo.Operation;
import com.ss.android.ugc.aweme.tools.infini.core.legacy.LegacyWindowPreviewApi;
import com.ss.android.ugc.aweme.tools.infini.core.undo.UndoRedoApi;
import com.ss.android.ugc.aweme.tools.infini.core.undo.UndoRedoComponent;
import com.ss.android.ugc.aweme.utils.VeDiffInfo;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import com.ss.ugc.android.editor.core.listener.ActionType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS0S0810100_17;
import kotlin.jvm.internal.ALambdaS490S0200000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes10.dex */
public final class UndoRedoComponent extends LogicComponent<UndoRedoApi> implements InterfaceC1882870yzK, UndoRedoApi, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] i;
    public final ObjectContainer a;
    public final C680150QfK b;
    public final C680150QfK c;
    public final ViewModelStore d;
    public final C680150QfK e;
    public final CopyOnWriteArrayList<C0SM9> f;
    public final CopyOnWriteArrayList<C0SME> g;
    public final CopyOnWriteArrayList<C0SMF> h;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this;
    }

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return "UndoRedoComponent";
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.EDIT_PAGE;
    }

    @Override // androidx.lifecycle.ViewModelStoreOwner
    public final ViewModelStore getViewModelStore() {
        return this.d;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.core.undo.UndoRedoApi
    public final void clear() {
        C1G59.LJIILIIL(C0SMG.LIZIZ, "clear");
    }

    public final LegacyWindowPreviewApi A0() {
        return (LegacyWindowPreviewApi) this.b.getValue(this, i[0]);
    }

    public final CreationData getCreationData() {
        return (CreationData) this.e.getValue(this, i[2]);
    }

    public final C0SMM z0() {
        return (C0SMM) this.c.getValue(this, i[1]);
    }

    public final boolean D0() {
        Integer requestCode = getCreationData().getEditReportModel().getRequestCode();
        int uniqueCode = RequestToken.MIDDLE_VIDEO_CHOOSE_COVER_NEW.getUniqueCode();
        if (requestCode != null && requestCode.intValue() == uniqueCode) {
            return true;
        }
        return false;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(UndoRedoComponent.class, "previewApi", "getPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/legacy/LegacyWindowPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(UndoRedoComponent.class, "bindingApi", "getBindingApi()Lcom/ss/android/ugc/aweme/tools/infini/core/databinding/InfiniDataBindingApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(UndoRedoComponent.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl3);
        i = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3};
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v4, types: [X.0SMA] */
    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
        C1G59.LJIILIIL(C0SMG.LIZIZ, "onCreate");
        A0().r5().getEditor().LJIIZILJ().LLJIJIL(new C0SMC() { // from class: X.0SMA
            @Override // X.C0SMC
            public final void removeAll() {
                Iterator<C0SM9> it = this.LIZ.f.iterator();
                Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                while (it.hasNext()) {
                    it.next().LIZ(UndoRedoApi.OperationType.REMOVE, "");
                }
            }

            @Override // X.C0SMC
            public final void LIZ(C0SMB params) {
                Intrinsics.checkNotNullParameter(params, "params");
                UndoRedoComponent undoRedoComponent = this.LIZ;
                undoRedoComponent.getClass();
                CreativeMonitorExperiment.LJII("adv_editor_undo_redo_done", new ALambdaS490S0200000_17(undoRedoComponent, params, 275));
                Iterator<C0SM9> it = this.LIZ.f.iterator();
                Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                while (it.hasNext()) {
                    it.next().LIZ(UndoRedoApi.OperationType.DONE, params.LIZIZ);
                }
            }

            @Override // X.C0SMC
            public final void LIZIZ(String action, Map<String, String> map) {
                Intrinsics.checkNotNullParameter(action, "action");
                Intrinsics.checkNotNullParameter(map, "map");
                Iterator<C0SM9> it = this.LIZ.f.iterator();
                while (it.hasNext()) {
                    it.next().LIZIZ(action, map);
                }
            }
        });
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onDestroy() {
        C1G59.LJIILIIL(C0SMG.LIZIZ, "onDestroy");
        super.onDestroy();
        A0().r5().getEditor().LJIIZILJ().LLJIJIL(null);
        this.f.clear();
        this.g.clear();
        this.h.clear();
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x0232 A[LOOP:2: B:45:0x022c->B:47:0x0232, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0279  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0283  */
    @Override // com.ss.android.ugc.aweme.tools.infini.core.undo.UndoRedoApi
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean Qx0() {
        /*
            Method dump skipped, instructions count: 674
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.core.undo.UndoRedoComponent.Qx0():boolean");
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.core.undo.UndoRedoApi
    public final boolean mi0() {
        boolean z;
        String str;
        C0SMR c0smr;
        C0SMG c0smg = C0SMG.LIZIZ;
        C1G59.LJIILIIL(c0smg, "redo | start");
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        Ref.LongRef longRef = new Ref.LongRef();
        Ref.LongRef longRef2 = new Ref.LongRef();
        Ref.LongRef longRef3 = new Ref.LongRef();
        Ref.LongRef longRef4 = new Ref.LongRef();
        Ref.LongRef longRef5 = new Ref.LongRef();
        Ref.LongRef longRef6 = new Ref.LongRef();
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        NLEEditor nLEEditor = A0().r5().getEditor().LIZ;
        NLEModel nLEModelLJIIIZ = nLEEditor.LJIIIZ();
        if (nLEEditor.LIZ()) {
            C1G59.LJIILIIL(c0smg, "redo | middle | can_redo");
            long jElapsedRealtime2 = SystemClock.elapsedRealtime();
            Iterator<C0SMF> it = this.h.iterator();
            while (it.hasNext()) {
                C0SMF next = it.next();
                C0SMG c0smg2 = C0SMG.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("redo | middle | (");
                sb.append(next.LJLL());
                sb.append(").beforeAction()");
                C1G59.LJIILIIL(c0smg2, StringBuilderCache.release(sb));
                next.LIZ();
            }
            Pair pair = TuplesKt.to(Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime2), Unit.INSTANCE);
            longRef.element = ((Number) pair.getFirst()).longValue();
            pair.getSecond();
            long jElapsedRealtime3 = SystemClock.elapsedRealtime();
            Iterator<C0SME> it2 = this.g.iterator();
            while (it2.hasNext()) {
                C0SME next2 = it2.next();
                C0SMG c0smg3 = C0SMG.LIZIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("redo | middle | (");
                sb2.append(next2.LJLL());
                sb2.append(").beforeCallback(");
                Operation operation = Operation.REDO;
                sb2.append(operation);
                sb2.append(')');
                C1G59.LJIILIIL(c0smg3, StringBuilderCache.release(sb2));
                next2.LIZIZ(operation);
            }
            longRef2.element = SystemClock.elapsedRealtime() - jElapsedRealtime3;
            long jElapsedRealtime4 = SystemClock.elapsedRealtime();
            NLEModel nLEModelLJJJJ = NLEModel.LJJJJ(nLEModelLJIIIZ.getStage());
            booleanRef.element = nLEEditor.LJIIJJI();
            NLEModel nLEModelLJJJJ2 = NLEModel.LJJJJ(nLEModelLJIIIZ.getStage());
            if (booleanRef.element) {
                Intrinsics.checkNotNull(nLEModelLJJJJ);
                Intrinsics.checkNotNull(nLEModelLJJJJ2);
                Ew(nLEModelLJJJJ, nLEModelLJJJJ2);
            }
            longRef3.element = SystemClock.elapsedRealtime() - jElapsedRealtime4;
            if (booleanRef.element) {
                long jElapsedRealtime5 = SystemClock.elapsedRealtime();
                Iterator<C0SME> it3 = this.g.iterator();
                while (it3.hasNext()) {
                    C0SME next3 = it3.next();
                    C0SMG c0smg4 = C0SMG.LIZIZ;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("redo | middle | (");
                    sb3.append(next3.LJLL());
                    sb3.append(").afterCallback(");
                    Operation operation2 = Operation.REDO;
                    sb3.append(operation2);
                    sb3.append(", true)");
                    C1G59.LJIILIIL(c0smg4, StringBuilderCache.release(sb3));
                    next3.LIZ(operation2, true);
                }
                longRef4.element = SystemClock.elapsedRealtime() - jElapsedRealtime5;
                long jElapsedRealtime6 = SystemClock.elapsedRealtime();
                Iterator<C0SMF> it4 = this.h.iterator();
                while (it4.hasNext()) {
                    C0SMF next4 = it4.next();
                    C0SMG c0smg5 = C0SMG.LIZIZ;
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("redo | middle | (");
                    sb4.append(next4.LJLL());
                    sb4.append(").afterAction()");
                    C1G59.LJIILIIL(c0smg5, StringBuilderCache.release(sb4));
                    next4.LIZIZ();
                }
                longRef6.element = SystemClock.elapsedRealtime() - jElapsedRealtime6;
                String strLIZIZ = nLEEditor.LJII().LIZLLL().LIZIZ();
                if (!TextUtils.isEmpty(strLIZIZ) && (c0smr = (C0SMR) GsonProtectorUtils.fromJson(C434050GtM.LIZ(), strLIZIZ, C0SMR.class)) != null) {
                    str = c0smr.LIZ;
                } else {
                    str = null;
                }
                long jElapsedRealtime7 = SystemClock.elapsedRealtime();
                Iterator<C0SM9> it5 = this.f.iterator();
                Intrinsics.checkNotNullExpressionValue(it5, "iterator(...)");
                while (it5.hasNext()) {
                    C0SM9 next5 = it5.next();
                    C0SMG c0smg6 = C0SMG.LIZIZ;
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("redo | middle | (");
                    sb5.append(next5.LJLL());
                    sb5.append(").onOperateProcessed(");
                    UndoRedoApi.OperationType operationType = UndoRedoApi.OperationType.REDO;
                    sb5.append(operationType);
                    sb5.append(", ");
                    sb5.append(str);
                    sb5.append(')');
                    C1G59.LJIILIIL(c0smg6, StringBuilderCache.release(sb5));
                    next5.LIZ(operationType, str);
                }
                longRef5.element = SystemClock.elapsedRealtime() - jElapsedRealtime7;
            } else {
                C1G59.LJI(C0SMG.LIZIZ, "redo | middle | redo failed");
            }
            z = true;
        } else {
            C1G59.LJIILIIL(c0smg, "redo | middle | can_not_redo");
            z = false;
        }
        if (D0()) {
            NoteMobUtils.LJJIJIIJIL(getCreationData(), "front");
            return z;
        }
        CreativeMonitorExperiment.LJII("adv_editor_undo_redo_redo", new ALambdaS0S0810100_17(this, jElapsedRealtime, z, booleanRef, longRef, longRef2, longRef4, longRef3, longRef5, longRef6, 0));
        return z;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.core.undo.UndoRedoApi
    public final boolean EL(List<C0SM7> list) {
        if (list == null) {
            return false;
        }
        return u0(list);
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.core.undo.UndoRedoApi
    public final boolean MV0(List<C0SM7> list) {
        if (list == null) {
            return false;
        }
        return x0(list);
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.core.undo.UndoRedoApi
    public final boolean gc0(List<C0SM7> list) {
        if (list == null) {
            return false;
        }
        return t0(list);
    }

    public UndoRedoComponent(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = C680170QfM.LIZ(diContainer, LegacyWindowPreviewApi.class);
        this.c = C680170QfM.LIZ(diContainer, C0SMM.class);
        this.d = new ViewModelStore();
        this.e = C680170QfM.LIZ(diContainer, CreationData.class);
        this.f = new CopyOnWriteArrayList<>();
        this.g = new CopyOnWriteArrayList<>();
        this.h = new CopyOnWriteArrayList<>();
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.core.undo.UndoRedoApi
    public final void Rn0(C0SM3 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        C0SMG c0smg = C0SMG.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("registerLegacyAdvCallbackListener(");
        sb.append(listener.LJLL());
        sb.append("))");
        C1G59.LJIILIIL(c0smg, StringBuilderCache.release(sb));
        this.g.add(listener);
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.core.undo.UndoRedoApi
    public final void pT(C0SM4 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        C0SMG c0smg = C0SMG.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("registerLegacyAdvActionListener(");
        sb.append(listener.LJLL());
        sb.append("))");
        C1G59.LJIILIIL(c0smg, StringBuilderCache.release(sb));
        this.h.add(listener);
    }

    public final void s0(EventMapBuilder eventMapBuilder) {
        eventMapBuilder.appendParam("content_type", CreationReviewerExtKt.LJJIL(getCreationData()));
        eventMapBuilder.appendParam("content_source", CreationReviewerExtKt.LJJIJLIJ(getCreationData()));
        eventMapBuilder.appendParam("shoot_way", getCreationData().getEditReportModel().getShootWay());
    }

    public final boolean x0(List<C0SM7> list) {
        boolean zLLIILII = false;
        for (C0SM7 c0sm7 : list) {
            zLLIILII = A0().r5().getEditor().LJIIZILJ().LLIILII(c0sm7.LJ, c0sm7.LIZLLL);
        }
        return zLLIILII;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.core.undo.UndoRedoApi
    public final void yX(C0SM9 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        C0SMG c0smg = C0SMG.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("unRegisterOperateListener(");
        sb.append(listener.LJLL());
        sb.append("))");
        C1G59.LJIILIIL(c0smg, StringBuilderCache.release(sb));
        this.f.remove(listener);
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.core.undo.UndoRedoApi
    public final void zb0(C0SM9 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        C0SMG c0smg = C0SMG.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("registerOperateListener(");
        sb.append(listener.LJLL());
        sb.append("))");
        C1G59.LJIILIIL(c0smg, StringBuilderCache.release(sb));
        this.f.add(listener);
    }

    public final boolean t0(List<C0SM7> list) {
        boolean z = false;
        for (C0SM7 c0sm7 : list) {
            NLETrack nLETrack = c0sm7.LJ;
            NLETrack nLETrack2 = c0sm7.LIZLLL;
            int iMin = Math.min(nLETrack.LJJLIIIJLLLLLLLZ().size(), nLETrack2.LJJLIIIJLLLLLLLZ().size());
            for (int i2 = 0; i2 < iMin; i2++) {
                IAdjustmentEditor iAdjustmentEditorLIZJ = A0().r5().getEditor().LIZJ();
                NLETrackSlot nLETrackSlot = nLETrack.LJJLIIIJLLLLLLLZ().get(i2);
                Intrinsics.checkNotNullExpressionValue(nLETrackSlot, "get(...)");
                NLETrackSlot nLETrackSlot2 = nLETrack2.LJJLIIIJLLLLLLLZ().get(i2);
                Intrinsics.checkNotNullExpressionValue(nLETrackSlot2, "get(...)");
                if (iAdjustmentEditorLIZJ.LLILZIL(nLETrackSlot, nLETrackSlot2)) {
                    z = true;
                }
            }
        }
        return z;
    }

    public final boolean u0(List<C0SM7> list) {
        boolean z = false;
        for (C0SM7 c0sm7 : list) {
            NLETrack nLETrack = c0sm7.LJ;
            NLETrack nLETrack2 = c0sm7.LIZLLL;
            int iMin = Math.min(nLETrack.LJJLIIIJLLLLLLLZ().size(), nLETrack2.LJJLIIIJLLLLLLLZ().size());
            for (int i2 = 0; i2 < iMin; i2++) {
                IFilterEditor iFilterEditorLJIIIIZZ = A0().r5().getEditor().LJIIIIZZ();
                NLETrackSlot nLETrackSlot = nLETrack.LJJLIIIJLLLLLLLZ().get(i2);
                Intrinsics.checkNotNullExpressionValue(nLETrackSlot, "get(...)");
                NLETrackSlot nLETrackSlot2 = nLETrack2.LJJLIIIJLLLLLLLZ().get(i2);
                Intrinsics.checkNotNullExpressionValue(nLETrackSlot2, "get(...)");
                if (iFilterEditorLJIIIIZZ.LJJL(nLETrackSlot, nLETrackSlot2)) {
                    z = true;
                }
            }
        }
        return z;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0036  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.undo.DataBindingBizType B0(com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.sticker.bean.BaseStickerParams.Type r2, com.bytedance.ies.nle.editor_jni.NLETrack r3) {
        /*
            int[] r1 = X.C713860Rsb.LIZIZ
            int r0 = r2.ordinal()
            r2 = r1[r0]
            r0 = 1
            if (r2 == r0) goto L5a
            r0 = 2
            if (r2 == r0) goto L57
            r0 = 3
            if (r2 == r0) goto L54
            r0 = 4
            if (r2 == r0) goto L51
            r1 = 5
            r0 = 0
            if (r2 != r1) goto L4a
            boolean r1 = r3 instanceof com.bytedance.ies.nle.editor_jni.NLETrack
            if (r1 == 0) goto L4e
            if (r3 == 0) goto L4e
            java.util.ArrayList r1 = r3.LJJLIIIJLLLLLLLZ()
            if (r1 == 0) goto L4e
            java.lang.Object r2 = kotlin.collections.CollectionsKt.firstOrNull(r1)
            com.bytedance.ies.nle.editor_jni.NLETrackSlot r2 = (com.bytedance.ies.nle.editor_jni.NLETrackSlot) r2
            if (r2 == 0) goto L4f
            com.bytedance.ies.nle.editor_jni.NLESegment r1 = r2.LJJLIIIJILLIZJL()
        L30:
            com.bytedance.ies.nle.editor_jni.NLESegmentNewTextTemplate r1 = com.bytedance.ies.nle.editor_jni.NLESegmentNewTextTemplate.LIZ(r1)
            if (r1 == 0) goto L48
            if (r2 == 0) goto L3e
            java.lang.String r0 = "subtitlesId"
            java.lang.String r0 = r2.getExtra(r0)
        L3e:
            boolean r0 = X.C414570G7g.LIZ(r0)
            if (r0 == 0) goto L4b
            com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.undo.DataBindingBizType r0 = com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.undo.DataBindingBizType.TYPE_TEXT_TEMPLATE
        L46:
            if (r0 != 0) goto L4a
        L48:
            com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.undo.DataBindingBizType r0 = com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.undo.DataBindingBizType.TYPE_TEXT_TEMPLATE
        L4a:
            return r0
        L4b:
            com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.undo.DataBindingBizType r0 = com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.undo.DataBindingBizType.TYPE_NEW_TEXT_TEMPLATE
            goto L46
        L4e:
            r2 = r0
        L4f:
            r1 = r0
            goto L30
        L51:
            com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.undo.DataBindingBizType r0 = com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.undo.DataBindingBizType.TYPE_INFO_IMAGE
            return r0
        L54:
            com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.undo.DataBindingBizType r0 = com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.undo.DataBindingBizType.TYPE_NATIVE_TEXT_STICKER
            return r0
        L57:
            com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.undo.DataBindingBizType r0 = com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.undo.DataBindingBizType.TYPE_SUB_TITLE_STICKER
            return r0
        L5a:
            com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.undo.DataBindingBizType r0 = com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.undo.DataBindingBizType.TYPE_INFO_STICKER
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.core.undo.UndoRedoComponent.B0(com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.sticker.bean.BaseStickerParams$Type, com.bytedance.ies.nle.editor_jni.NLETrack):com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.undo.DataBindingBizType");
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.core.undo.UndoRedoApi
    public final void Ew(NLEModel pre, NLEModel cur) {
        List list;
        int i2;
        char c;
        Intrinsics.checkNotNullParameter(pre, "pre");
        Intrinsics.checkNotNullParameter(cur, "cur");
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        final Ref.LongRef longRef = new Ref.LongRef();
        final Ref.LongRef longRef2 = new Ref.LongRef();
        final Ref.LongRef longRef3 = new Ref.LongRef();
        final Ref.LongRef longRef4 = new Ref.LongRef();
        final Ref.LongRef longRef5 = new Ref.LongRef();
        Pair pair = TuplesKt.to(Long.valueOf(SystemClock.elapsedRealtime() - SystemClock.elapsedRealtime()), C0SM0.LIZ(C0SMD.LIZ(pre, cur)));
        longRef.element = ((Number) pair.getFirst()).longValue();
        List<C0SM7> list2 = (List) pair.getSecond();
        C0SMG c0smg = C0SMG.LIZIZ;
        StringBuilder sb = new StringBuilder("restoreFromNLEDiff | ");
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
        for (C0SM7 c0sm7 : list2) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(c0sm7.LIZ.name());
            sb2.append(' ');
            sb2.append(c0sm7.LIZJ.name());
            arrayList.add(StringBuilderCache.release(sb2));
        }
        sb.append(arrayList);
        C1G59.LJIILIIL(c0smg, sb.toString());
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj : list2) {
            NLETrackType nLETrackType = ((C0SM7) obj).LIZJ;
            Object arrayList2 = linkedHashMap.get(nLETrackType);
            if (arrayList2 == null) {
                arrayList2 = new ArrayList();
                linkedHashMap.put(nLETrackType, arrayList2);
            }
            ((List) arrayList2).add(obj);
        }
        A0().r5().getEditor().LJIIZILJ().beginTransaction();
        for (NLETrackType nLETrackType2 : linkedHashMap.keySet()) {
            int i3 = C713860Rsb.LIZ[nLETrackType2.ordinal()];
            if (i3 != 1) {
                if (i3 != 2) {
                    if (i3 != 3) {
                        if (i3 == 4 && (list = (List) linkedHashMap.get(nLETrackType2)) != null) {
                            long jElapsedRealtime2 = SystemClock.elapsedRealtime();
                            ArrayList arrayList3 = new ArrayList();
                            ArrayList arrayList4 = new ArrayList();
                            for (Object obj2 : list) {
                                if (C414570G7g.LIZ(((C0SM7) obj2).LJII)) {
                                    arrayList4.add(obj2);
                                }
                            }
                            Iterator it = arrayList4.iterator();
                            while (it.hasNext()) {
                                C0SM7 c0sm72 = (C0SM7) it.next();
                                if (c0sm72.LIZ == DiffType.UPDATE) {
                                    ArrayList<NLETrackSlot> arrayListLJJLIIIJLLLLLLLZ = c0sm72.LJ.LJJLIIIJLLLLLLLZ();
                                    ArrayList<NLETrackSlot> arrayListLJJLIIIJLLLLLLLZ2 = c0sm72.LIZLLL.LJJLIIIJLLLLLLLZ();
                                    Intrinsics.checkNotNull(arrayListLJJLIIIJLLLLLLLZ);
                                    Intrinsics.checkNotNull(arrayListLJJLIIIJLLLLLLLZ2);
                                    ArrayList arrayListLIZIZ = C0SMD.LIZIZ(arrayListLJJLIIIJLLLLLLLZ, arrayListLJJLIIIJLLLLLLLZ2);
                                    if (!arrayListLIZIZ.isEmpty()) {
                                        Iterator it2 = arrayListLIZIZ.iterator();
                                        while (it2.hasNext()) {
                                            NodeChangeInfo nodeChangeInfo = (NodeChangeInfo) it2.next();
                                            String str = c0sm72.LIZIZ;
                                            String uuid = nodeChangeInfo.LIZIZ().getUUID();
                                            Intrinsics.checkNotNullExpressionValue(uuid, "getUUID(...)");
                                            DataBindingBizType dataBindingBizType = DataBindingBizType.TYPE_EFFECT;
                                            NodeChangeType nodeChangeTypeLIZ = nodeChangeInfo.LIZ();
                                            Intrinsics.checkNotNullExpressionValue(nodeChangeTypeLIZ, "getChangeType(...)");
                                            arrayList3.add(new VeDiffInfo(str, uuid, dataBindingBizType, C0SM0.LIZIZ(nodeChangeTypeLIZ), null, null));
                                        }
                                    } else {
                                        String str2 = c0sm72.LIZIZ;
                                        ArrayList<NLETrackSlot> arrayListLJJLIIIJLLLLLLLZ3 = c0sm72.LIZLLL.LJJLIIIJLLLLLLLZ();
                                        Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJLLLLLLLZ3, "getSlots(...)");
                                        String uuid2 = ((NLENode) CollectionsKt___CollectionsKt.first((List) arrayListLJJLIIIJLLLLLLLZ3)).getUUID();
                                        Intrinsics.checkNotNullExpressionValue(uuid2, "getUUID(...)");
                                        arrayList3.add(new VeDiffInfo(str2, uuid2, DataBindingBizType.TYPE_EFFECT, c0sm72.LIZ, null, null));
                                    }
                                } else {
                                    String str3 = c0sm72.LIZIZ;
                                    ArrayList<NLETrackSlot> arrayListLJJLIIIJLLLLLLLZ4 = c0sm72.LIZLLL.LJJLIIIJLLLLLLLZ();
                                    Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJLLLLLLLZ4, "getSlots(...)");
                                    String uuid3 = ((NLENode) CollectionsKt___CollectionsKt.first((List) arrayListLJJLIIIJLLLLLLLZ4)).getUUID();
                                    Intrinsics.checkNotNullExpressionValue(uuid3, "getUUID(...)");
                                    arrayList3.add(new VeDiffInfo(str3, uuid3, DataBindingBizType.TYPE_EFFECT, c0sm72.LIZ, null, null));
                                }
                            }
                            z0().GZ(A0().r5(), "undo", arrayList3);
                            longRef5.element = SystemClock.elapsedRealtime() - jElapsedRealtime2;
                        }
                    } else {
                        List<C0SM7> list3 = (List) linkedHashMap.get(nLETrackType2);
                        if (list3 != null) {
                            x0(list3);
                            boolean z = false;
                            for (C0SM7 c0sm73 : list3) {
                                NLETrack nLETrack = c0sm73.LJ;
                                NLETrack nLETrack2 = c0sm73.LIZLLL;
                                int iMin = Math.min(nLETrack.LJJLIIIJLLLLLLLZ().size(), nLETrack2.LJJLIIIJLLLLLLLZ().size());
                                for (int i4 = 0; i4 < iMin; i4++) {
                                    INLEMusicEditorRuntime iNLEMusicEditorRuntimeLJIIJJI = A0().r5().getEditor().LJIIJJI();
                                    NLETrackSlot nLETrackSlot = nLETrack.LJJLIIIJLLLLLLLZ().get(i4);
                                    Intrinsics.checkNotNullExpressionValue(nLETrackSlot, "get(...)");
                                    NLETrackSlot nLETrackSlot2 = nLETrack2.LJJLIIIJLLLLLLLZ().get(i4);
                                    Intrinsics.checkNotNullExpressionValue(nLETrackSlot2, "get(...)");
                                    if (iNLEMusicEditorRuntimeLJIIJJI.LJJLL(nLETrackSlot, nLETrackSlot2)) {
                                        z = true;
                                    }
                                }
                            }
                            if (z) {
                                i2 = 1;
                                c = 0;
                                z0().vY(A0().r5(), "undo", DataBindingBizType.TYPE_AUDIO);
                            } else {
                                i2 = 1;
                                c = 0;
                            }
                            if (u0(list3)) {
                                C0SMM c0smmZ0 = z0();
                                InterfaceC741680SwN interfaceC741680SwNR5 = A0().r5();
                                DataBindingBizType[] dataBindingBizTypeArr = new DataBindingBizType[i2];
                                dataBindingBizTypeArr[c] = DataBindingBizType.TYPE_FILTER;
                                c0smmZ0.vY(interfaceC741680SwNR5, "undo", dataBindingBizTypeArr);
                            }
                            if (t0(list3)) {
                                C0SMM c0smmZ02 = z0();
                                InterfaceC741680SwN interfaceC741680SwNR52 = A0().r5();
                                DataBindingBizType[] dataBindingBizTypeArr2 = new DataBindingBizType[i2];
                                dataBindingBizTypeArr2[c] = DataBindingBizType.TYPE_ADJUSTMENT;
                                c0smmZ02.vY(interfaceC741680SwNR52, "undo", dataBindingBizTypeArr2);
                            }
                        }
                    }
                } else {
                    List list4 = (List) linkedHashMap.get(nLETrackType2);
                    if (list4 != null) {
                        long jElapsedRealtime3 = SystemClock.elapsedRealtime();
                        ArrayList arrayList5 = new ArrayList();
                        ArrayList arrayList6 = new ArrayList();
                        for (Object obj3 : list4) {
                            if (C414570G7g.LIZ(((C0SM7) obj3).LJI)) {
                                arrayList6.add(obj3);
                            }
                        }
                        Iterator it3 = arrayList6.iterator();
                        while (it3.hasNext()) {
                            C0SM7 c0sm74 = (C0SM7) it3.next();
                            if (c0sm74.LIZ == DiffType.UPDATE) {
                                ArrayList<NLETrackSlot> arrayListLJJLIIIJLLLLLLLZ5 = c0sm74.LJ.LJJLIIIJLLLLLLLZ();
                                ArrayList<NLETrackSlot> arrayListLJJLIIIJLLLLLLLZ6 = c0sm74.LIZLLL.LJJLIIIJLLLLLLLZ();
                                Intrinsics.checkNotNull(arrayListLJJLIIIJLLLLLLLZ5);
                                Intrinsics.checkNotNull(arrayListLJJLIIIJLLLLLLLZ6);
                                Iterator it4 = C0SMD.LIZIZ(arrayListLJJLIIIJLLLLLLLZ5, arrayListLJJLIIIJLLLLLLLZ6).iterator();
                                while (it4.hasNext()) {
                                    NodeChangeInfo nodeChangeInfo2 = (NodeChangeInfo) it4.next();
                                    String str4 = c0sm74.LIZIZ;
                                    String uuid4 = nodeChangeInfo2.LIZIZ().getUUID();
                                    Intrinsics.checkNotNullExpressionValue(uuid4, "getUUID(...)");
                                    DataBindingBizType dataBindingBizType2 = DataBindingBizType.TYPE_AUDIO;
                                    NodeChangeType nodeChangeTypeLIZ2 = nodeChangeInfo2.LIZ();
                                    Intrinsics.checkNotNullExpressionValue(nodeChangeTypeLIZ2, "getChangeType(...)");
                                    arrayList5.add(new VeDiffInfo(str4, uuid4, dataBindingBizType2, C0SM0.LIZIZ(nodeChangeTypeLIZ2), null, c0sm74.LJI));
                                }
                            } else {
                                String str5 = c0sm74.LIZIZ;
                                ArrayList<NLETrackSlot> arrayListLJJLIIIJLLLLLLLZ7 = c0sm74.LIZLLL.LJJLIIIJLLLLLLLZ();
                                Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJLLLLLLLZ7, "getSlots(...)");
                                String uuid5 = ((NLENode) CollectionsKt___CollectionsKt.first((List) arrayListLJJLIIIJLLLLLLLZ7)).getUUID();
                                Intrinsics.checkNotNullExpressionValue(uuid5, "getUUID(...)");
                                arrayList5.add(new VeDiffInfo(str5, uuid5, DataBindingBizType.TYPE_AUDIO, c0sm74.LIZ, null, c0sm74.LJI));
                            }
                        }
                        z0().GZ(A0().r5(), "undo", arrayList5);
                        longRef3.element = SystemClock.elapsedRealtime() - jElapsedRealtime3;
                    }
                }
            } else {
                List list5 = (List) linkedHashMap.get(nLETrackType2);
                if (list5 != null) {
                    long jElapsedRealtime4 = SystemClock.elapsedRealtime();
                    ArrayList arrayList7 = new ArrayList();
                    ArrayList arrayList8 = new ArrayList();
                    for (Object obj4 : list5) {
                        if (C414570G7g.LIZ(((C0SM7) obj4).LJFF)) {
                            arrayList8.add(obj4);
                        }
                    }
                    Iterator it5 = arrayList8.iterator();
                    while (it5.hasNext()) {
                        C0SM7 c0sm75 = (C0SM7) it5.next();
                        if (c0sm75.LIZ == DiffType.UPDATE) {
                            ArrayList<NLETrackSlot> arrayListLJJLIIIJLLLLLLLZ8 = c0sm75.LJ.LJJLIIIJLLLLLLLZ();
                            ArrayList<NLETrackSlot> arrayListLJJLIIIJLLLLLLLZ9 = c0sm75.LIZLLL.LJJLIIIJLLLLLLLZ();
                            Intrinsics.checkNotNull(arrayListLJJLIIIJLLLLLLLZ8);
                            Intrinsics.checkNotNull(arrayListLJJLIIIJLLLLLLLZ9);
                            ArrayList arrayListLIZIZ2 = C0SMD.LIZIZ(arrayListLJJLIIIJLLLLLLLZ8, arrayListLJJLIIIJLLLLLLLZ9);
                            if (!arrayListLIZIZ2.isEmpty()) {
                                Iterator it6 = arrayListLIZIZ2.iterator();
                                while (it6.hasNext()) {
                                    NodeChangeInfo nodeChangeInfo3 = (NodeChangeInfo) it6.next();
                                    String str6 = c0sm75.LJFF;
                                    Intrinsics.checkNotNull(str6);
                                    DataBindingBizType dataBindingBizTypeB0 = B0(BaseStickerParams.Type.valueOf(str6), c0sm75.LIZLLL);
                                    if (dataBindingBizTypeB0 != null) {
                                        String str7 = c0sm75.LIZIZ;
                                        String uuid6 = nodeChangeInfo3.LIZIZ().getUUID();
                                        Intrinsics.checkNotNullExpressionValue(uuid6, "getUUID(...)");
                                        NodeChangeType nodeChangeTypeLIZ3 = nodeChangeInfo3.LIZ();
                                        Intrinsics.checkNotNullExpressionValue(nodeChangeTypeLIZ3, "getChangeType(...)");
                                        arrayList7.add(new VeDiffInfo(str7, uuid6, dataBindingBizTypeB0, C0SM0.LIZIZ(nodeChangeTypeLIZ3), null, null));
                                    }
                                }
                            } else {
                                String str8 = c0sm75.LJFF;
                                Intrinsics.checkNotNull(str8);
                                DataBindingBizType dataBindingBizTypeB02 = B0(BaseStickerParams.Type.valueOf(str8), c0sm75.LIZLLL);
                                if (dataBindingBizTypeB02 != null) {
                                    String str9 = c0sm75.LIZIZ;
                                    ArrayList<NLETrackSlot> arrayListLJJLIIIJLLLLLLLZ10 = c0sm75.LIZLLL.LJJLIIIJLLLLLLLZ();
                                    Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJLLLLLLLZ10, "getSlots(...)");
                                    String uuid7 = ((NLENode) CollectionsKt___CollectionsKt.first((List) arrayListLJJLIIIJLLLLLLLZ10)).getUUID();
                                    Intrinsics.checkNotNullExpressionValue(uuid7, "getUUID(...)");
                                    arrayList7.add(new VeDiffInfo(str9, uuid7, dataBindingBizTypeB02, c0sm75.LIZ, null, null));
                                }
                            }
                        } else {
                            String str10 = c0sm75.LJFF;
                            Intrinsics.checkNotNull(str10);
                            DataBindingBizType dataBindingBizTypeB03 = B0(BaseStickerParams.Type.valueOf(str10), c0sm75.LIZLLL);
                            if (dataBindingBizTypeB03 != null) {
                                ArrayList<NLETrackSlot> arrayListLJJLIIIJLLLLLLLZ11 = c0sm75.LIZLLL.LJJLIIIJLLLLLLLZ();
                                Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJLLLLLLLZ11, "getSlots(...)");
                                Iterator<NLETrackSlot> it7 = arrayListLJJLIIIJLLLLLLLZ11.iterator();
                                while (it7.hasNext()) {
                                    NLETrackSlot next = it7.next();
                                    String str11 = c0sm75.LIZIZ;
                                    String uuid8 = next.getUUID();
                                    Intrinsics.checkNotNullExpressionValue(uuid8, "getUUID(...)");
                                    arrayList7.add(new VeDiffInfo(str11, uuid8, dataBindingBizTypeB03, c0sm75.LIZ, null, null));
                                }
                            }
                        }
                    }
                    z0().GZ(A0().r5(), "undo", arrayList7);
                    longRef2.element = SystemClock.elapsedRealtime() - jElapsedRealtime4;
                }
            }
        }
        long jElapsedRealtime5 = SystemClock.elapsedRealtime();
        ArrayList arrayList9 = new ArrayList();
        ArrayList<String> extraKeys = pre.getExtraKeys();
        ArrayList<String> extraKeys2 = cur.getExtraKeys();
        Intrinsics.checkNotNull(extraKeys2);
        Intrinsics.checkNotNull(extraKeys);
        List listMinus = CollectionsKt___CollectionsKt.minus((Iterable) extraKeys2, (Iterable) extraKeys);
        List listMinus2 = CollectionsKt___CollectionsKt.minus((Iterable) extraKeys, (Iterable) extraKeys2);
        Set<String> setIntersect = CollectionsKt___CollectionsKt.intersect(extraKeys2, extraKeys);
        Iterator it8 = listMinus.iterator();
        while (it8.hasNext()) {
            arrayList9.add(new VeDiffInfo("", "", DataBindingBizType.TYPE_BIZ_DATA, DiffType.ADD, (String) it8.next(), null));
        }
        Iterator it9 = listMinus2.iterator();
        while (it9.hasNext()) {
            arrayList9.add(new VeDiffInfo("", "", DataBindingBizType.TYPE_BIZ_DATA, DiffType.DELETE, (String) it9.next(), null));
        }
        for (String str12 : setIntersect) {
            String extra = pre.getExtra(str12);
            String extra2 = cur.getExtra(str12);
            if (extra == null || !extra.equals(extra2)) {
                arrayList9.add(new VeDiffInfo("", "", DataBindingBizType.TYPE_BIZ_DATA, DiffType.UPDATE, str12, null));
            }
        }
        z0().GZ(A0().r5(), "undo", arrayList9);
        longRef4.element = SystemClock.elapsedRealtime() - jElapsedRealtime5;
        A0().r5().getEditor().LJIIZILJ().endTransaction();
        CreativeMonitorExperiment.LJII("adv_editor_undo_redo_restore", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.tools.infini.core.undo.UndoRedoComponent$restoreFromNLEDiff$4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                this.this$0.s0(creativeMobEvent);
                long jElapsedRealtime6 = SystemClock.elapsedRealtime();
                creativeMobEvent.appendParam("duration", jElapsedRealtime6 - jElapsedRealtime);
                creativeMobEvent.appendParam("t_touch_start", jElapsedRealtime);
                creativeMobEvent.appendParam("t_touch_end", jElapsedRealtime6);
                creativeMobEvent.appendParam("diff_tracks_duration", longRef.element);
                creativeMobEvent.appendParam("diff_stickers_duration", longRef2.element);
                creativeMobEvent.appendParam("diff_audios_duration", longRef3.element);
                creativeMobEvent.appendParam("diff_data_duration", longRef4.element);
                creativeMobEvent.appendParam("diff_effect_duration", longRef5.element);
                return Unit.INSTANCE;
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.core.undo.UndoRedoApi
    public final void Ez(String str, Object obj, ActionType action) {
        Intrinsics.checkNotNullParameter(action, "action");
        C0SMG c0smg = C0SMG.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("done(action(");
        sb.append(action);
        sb.append("), key(");
        sb.append(str);
        sb.append("), data(");
        sb.append(obj);
        sb.append("))");
        C1G59.LJIILIIL(c0smg, StringBuilderCache.release(sb));
        A0().r5().getEditor().LJIIZILJ().LJLZ(obj, str, action.nameId());
    }
}
