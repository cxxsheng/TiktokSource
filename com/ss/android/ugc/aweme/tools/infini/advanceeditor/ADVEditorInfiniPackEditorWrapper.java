package com.ss.android.ugc.aweme.tools.infini.advanceeditor;

import X.C0SHM;
import X.C0SHP;
import X.C0SHY;
import X.C0SHZ;
import X.C0SLF;
import X.C0SMM;
import X.C0SMR;
import X.C0SPE;
import X.C0SU7;
import X.C0SZ4;
import X.C680150QfK;
import X.C680170QfM;
import X.C714400RtT;
import X.C721120SAh;
import X.C721270SAw;
import X.C721520SBv;
import X.C722920SHf;
import X.C722960SHj;
import X.C723920SLb;
import X.C724860SOr;
import X.C733480Sj9;
import X.C733600SjL;
import X.InterfaceC680210QfQ;
import X.InterfaceC723850SKu;
import X.InterfaceC723870SKw;
import X.InterfaceC732090Sgu;
import X.InterfaceC732710Shu;
import X.InterfaceC732900SiD;
import X.InterfaceC732920SiF;
import X.InterfaceC734140SkD;
import X.InterfaceC741680SwN;
import Y.AComparatorS70S0000000_17;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLENode;
import com.bytedance.ies.nle.editor_jni.NLEResType;
import com.bytedance.ies.nle.editor_jni.NLESegmentAudio;
import com.bytedance.ies.nle.editor_jni.NLETimeSpaceNode;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.ies.nle.editor_jni.NLETrackType;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.adveditor.ADVEditorExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniClipOriginalData;
import com.ss.android.ugc.aweme.sticker.ADVEditorTextStickerAbilityApi;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.PackEditor;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.effect.INLEEffectEditorRuntime;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.maintrack.INLEMainTrackEditorRuntime;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.audio.EnableEditKitAudio;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.undo.DataBindingBizType;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.undo.IUndoEditor;
import com.ss.android.ugc.aweme.tools.infini.core.linkage.NLETrackSlotLinkageType;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.gamora.editor.v2.sticker.core.EditStickerAdaptApi;
import com.ss.android.ugc.tools.sticker.text.v2.TextStickerV2;
import com.ss.ugc.android.editor.core.NLEEditorContext;
import com.ss.ugc.android.editor.core.api.CommitLevel;
import com.ss.ugc.android.editor.core.api.impl.DefaultEditor;
import com.ss.ugc.android.editor.core.api.params.EditMedia;
import com.ss.ugc.android.editor.core.listener.ActionType;
import com.ss.ugc.android.editor.core.utils.GsonUtil;
import com.ss.ugc.android.editor.track.fuctiontrack.TrackPanelSlotType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS17S0202000_17;
import kotlin.jvm.internal.ALambdaS291S0300000_17;
import kotlin.jvm.internal.ALambdaS542S0200000_17;
import kotlin.jvm.internal.ALambdaS60S0200100_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes10.dex */
public final class ADVEditorInfiniPackEditorWrapper extends DefaultEditor implements InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] u;
    public final ObjectContainer l;

    /* renamed from: m, reason: collision with root package name */
    public final InterfaceC741680SwN f13131m;
    public final C0SHZ n;
    public final C680150QfK o;
    public final C680150QfK p;
    public final C680150QfK q;
    public final C680150QfK r;
    public final C680150QfK s;

    /* renamed from: t, reason: collision with root package name */
    public final C680150QfK f13132t;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.l;
    }

    public final EditStickerAdaptApi LJJLJLI() {
        return (EditStickerAdaptApi) this.o.getValue(this, u[0]);
    }

    public final InterfaceC723850SKu LJJLL() {
        return (InterfaceC723850SKu) this.p.getValue(this, u[1]);
    }

    public final InfiniWindowsPreviewApi LJJZ() {
        return (InfiniWindowsPreviewApi) this.s.getValue(this, u[4]);
    }

    public final C0SPE LJJZZIII() {
        return (C0SPE) this.q.getValue(this, u[2]);
    }

    @Override // com.ss.ugc.android.editor.core.api.impl.DefaultEditor, X.InterfaceC723080SHv
    public final void LJIIJJI() {
        super.LJIIJJI();
        C0SPE c0speLJJZZIII = LJJZZIII();
        NLEModel nLEModelLJIIIZ = this.f13131m.getEditor().LIZ.LJIIIZ();
        Intrinsics.checkNotNullExpressionValue(nLEModelLJIIIZ, "getModel(...)");
        c0speLJJZZIII.V70(false, nLEModelLJIIIZ, false, "resetHead");
    }

    public static Set LJLI() {
        return SetsKt__SetsKt.setOf((Object[]) new NLETrackSlotLinkageType[]{NLETrackSlotLinkageType.INFO_STICKER_FOLLOW_MAIN_TRACK, NLETrackSlotLinkageType.TEXT_STICKER_FOLLOW_MAIN_TRACK, NLETrackSlotLinkageType.SUBTITLE_FOLLOW_MAIN_TRACK, NLETrackSlotLinkageType.SUBTITLE_TEXT_TEMPLATE_FOLLOW_MAIN_TRACK, NLETrackSlotLinkageType.EFFECT_FOLLOW_MAIN_TRACK, NLETrackSlotLinkageType.SOUND_EFFECT_FOLLOW_MAIN_TRACK});
    }

    @Override // com.ss.ugc.android.editor.core.api.impl.DefaultEditor, X.InterfaceC723650SKa
    public final void LJJI() {
        ((C0SMM) this.f13132t.getValue(this, u[5])).vY(LJJZ().r5(), "refresh_volume", DataBindingBizType.TYPE_AUDIO);
    }

    @Override // com.ss.ugc.android.editor.core.api.impl.DefaultEditor, X.InterfaceC723080SHv
    public final void reload() {
        INLEMainTrackEditorRuntime iNLEMainTrackEditorRuntimeLJIIJ = LJJZ().r5().getEditor().LJIIJ();
        NLEModel nLEModelLJIIIZ = LJJZ().r5().getEditor().LIZ.LJIIIZ();
        Intrinsics.checkNotNullExpressionValue(nLEModelLJIIIZ, "getModel(...)");
        iNLEMainTrackEditorRuntimeLJIIJ.LJFF(nLEModelLJIIIZ);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(ADVEditorInfiniPackEditorWrapper.class, "editStickerAdaptApi", "getEditStickerAdaptApi()Lcom/ss/android/ugc/gamora/editor/v2/sticker/core/EditStickerAdaptApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(ADVEditorInfiniPackEditorWrapper.class, "mainTrackLinkageApi", "getMainTrackLinkageApi()Lcom/ss/android/ugc/aweme/tools/infini/core/linkage/InfiniNLEMainTrackLinkageApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(ADVEditorInfiniPackEditorWrapper.class, "trackPanelApiComponent", "getTrackPanelApiComponent()Lcom/ss/android/ugc/aweme/tools/infini/advanceeditor/v2/uicomponents/ADVEditorTrackPanelAPI;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(ADVEditorInfiniPackEditorWrapper.class, "scaleToFitApi", "getScaleToFitApi()Lcom/ss/android/ugc/aweme/tools/infini/advanceeditor/v2/logiccomponent/InfiniScaleToFitStrategyApi;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(ADVEditorInfiniPackEditorWrapper.class, "previewApi", "getPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(ADVEditorInfiniPackEditorWrapper.class, "infiniDataBindingApi", "getInfiniDataBindingApi()Lcom/ss/android/ugc/aweme/tools/infini/core/databinding/InfiniDataBindingApi;", 0);
        Reflection.property1(propertyReference1Impl6);
        u = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6};
    }

    public static void LJLIIIL(List list) {
        int i = 0;
        for (Object obj : list) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            ((NLETimeSpaceNode) obj).LJJIIJ(i);
            i = i2;
        }
    }

    @Override // com.ss.ugc.android.editor.core.api.impl.DefaultEditor, X.InterfaceC723080SHv
    public final void LJIILL(String str) {
        String str2;
        C0SMR c0smr = (C0SMR) GsonUtil.LIZ(str, C0SMR.class);
        IUndoEditor iUndoEditorLJIIZILJ = LJJZ().r5().getEditor().LJIIZILJ();
        if (c0smr == null || (str2 = c0smr.LIZ) == null) {
            if (str == null) {
                str = "";
            }
            str2 = str;
        }
        iUndoEditorLJIIZILJ.LJLZ(null, null, str2);
    }

    @Override // com.ss.ugc.android.editor.core.api.impl.DefaultEditor, X.InterfaceC723650SKa
    public final boolean LJIJJ(CommitLevel commitLevel) {
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        if (LJJZ().r5().getEditor().LIZ.LJIIIZ().LJJJLL().LJJLIIIJLLLLLLLZ().size() <= 1) {
            C0SU7.LIZJ("至少保留一段视频");
            return false;
        }
        LJL(ActionType.DELETE.getNameId(), commitLevel, new ALambdaS542S0200000_17(booleanRef, this, 44));
        return booleanRef.element;
    }

    @Override // com.ss.ugc.android.editor.core.api.impl.DefaultEditor, X.InterfaceC723650SKa
    public final boolean LJII(CommitLevel commitLevel) {
        NLETrackSlot selectedTrackSlot;
        Object next;
        PackEditor.LIZ(this.f13131m.getEditor());
        NLETrack selectedTrack = this.n.getSelectedTrack();
        if (selectedTrack == null || (selectedTrackSlot = this.n.getSelectedTrackSlot()) == null) {
            return false;
        }
        String uuid = selectedTrackSlot.getUUID();
        INLEMainTrackEditorRuntime iNLEMainTrackEditorRuntimeLJIIJ = this.f13131m.getEditor().LJIIJ();
        Intrinsics.checkNotNull(uuid);
        InterfaceC732090Sgu interfaceC732090SguLJJLIIJ = iNLEMainTrackEditorRuntimeLJIIJ.LJJLIIJ(uuid);
        if (interfaceC732090SguLJJLIIJ == null) {
            return false;
        }
        Iterator<T> it = this.f13131m.getData().getOriginDataList().iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(((InfiniClipOriginalData) next).getClipUUID(), interfaceC732090SguLJJLIIJ.LJJIJIIJI())) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        InfiniClipOriginalData infiniClipOriginalData = (InfiniClipOriginalData) next;
        if (infiniClipOriginalData == null) {
            return false;
        }
        float f = 360;
        int functionRotation = (int) ((interfaceC732090SguLJJLIIJ.LJIL().getFunctionRotation() - 90) % f);
        String strValueOf = String.valueOf((int) Math.abs(interfaceC732090SguLJJLIIJ.LJIL().getRotation()));
        String strValueOf2 = String.valueOf(Math.abs(functionRotation));
        interfaceC732090SguLJJLIIJ.LJJIIJZLJL(interfaceC732090SguLJJLIIJ.LJIL().getRotation(), Float.valueOf((functionRotation + f) % f));
        C722920SHf.LJIJI(this.n, "rotate_changed_event", Integer.valueOf(functionRotation));
        int i = -functionRotation;
        C722920SHf.LJIJI(this.n, "update_rotate_degree", new C723920SLb(true, String.valueOf(i)));
        C722920SHf.LJIJI(this.n, "current_rotate_degree", Integer.valueOf(i));
        if (!selectedTrack.hasExtra("track_extra_is_rotated")) {
            selectedTrack.setExtra("track_extra_is_rotated", "true");
        }
        C0SMR c0smr = new C0SMR(ActionType.ROTATE_FUNCTION.getNameId(), strValueOf, strValueOf2);
        ((InterfaceC723870SKw) this.r.getValue(this, u[3])).OW0(this.f13131m, uuid, infiniClipOriginalData);
        this.f13131m.getEditor().LIZIZ();
        String strLIZIZ = GsonUtil.LIZIZ(c0smr);
        if (commitLevel != null) {
            int i2 = C0SHY.LIZIZ[commitLevel.ordinal()];
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 != 3) {
                        throw new NoWhenBranchMatchedException();
                    }
                } else {
                    LJIILL(strLIZIZ);
                    return true;
                }
            } else {
                this.f13131m.getEditor().LIZ.LIZJ();
            }
        }
        return true;
    }

    @Override // com.ss.ugc.android.editor.core.api.impl.DefaultEditor, X.InterfaceC723650SKa
    public final void LJ(float f, CommitLevel commitLevel) {
        super.LJ(f, commitLevel);
        C0SPE c0speLJJZZIII = LJJZZIII();
        NLEModel nLEModelLJIIIZ = this.f13131m.getEditor().LIZ.LJIIIZ();
        Intrinsics.checkNotNullExpressionValue(nLEModelLJIIIZ, "getModel(...)");
        c0speLJJZZIII.V70(false, nLEModelLJIIIZ, false, "changeVolume");
    }

    @Override // com.ss.ugc.android.editor.core.api.impl.DefaultEditor, X.InterfaceC723050SHs
    public final void LJIILJJIL(C722960SHj param, CommitLevel commitLevel) {
        Intrinsics.checkNotNullParameter(param, "param");
        LJL(ActionType.TRANSITION.getNameId(), commitLevel, new ALambdaS291S0300000_17(this, param, commitLevel, 11));
    }

    @Override // com.ss.ugc.android.editor.core.api.impl.DefaultEditor, X.InterfaceC723650SKa
    public final void LJIIZILJ(C0SHM param, CommitLevel commitLevel) {
        Intrinsics.checkNotNullParameter(param, "param");
        LJL(ActionType.CHANGE_SPEED.getNameId(), commitLevel, new ALambdaS291S0300000_17(this, param, commitLevel, 12));
    }

    @Override // com.ss.ugc.android.editor.core.api.impl.DefaultEditor, X.InterfaceC723650SKa
    public final void LJIJI(float f, CommitLevel commitLevel) {
        super.LJIJI(f, commitLevel);
        C0SPE c0speLJJZZIII = LJJZZIII();
        NLEModel nLEModelLJIIIZ = this.f13131m.getEditor().LIZ.LJIIIZ();
        Intrinsics.checkNotNullExpressionValue(nLEModelLJIIIZ, "getModel(...)");
        c0speLJJZZIII.V70(false, nLEModelLJIIIZ, false, "applyVolumeToAll");
    }

    @Override // com.ss.ugc.android.editor.core.api.impl.DefaultEditor, X.InterfaceC723650SKa
    public final void LJJIJ(C0SHM param, CommitLevel commitLevel) {
        Intrinsics.checkNotNullParameter(param, "param");
        LJL(ActionType.CHANGE_SPEED.getNameId(), commitLevel, new ALambdaS542S0200000_17(this, param, 43));
    }

    @Override // com.ss.ugc.android.editor.core.api.impl.DefaultEditor, X.InterfaceC722990SHm
    public final void LJJIJL(C0SHM param, CommitLevel commitLevel) {
        Intrinsics.checkNotNullParameter(param, "param");
        LJL(ActionType.CHANGE_SPEED.getNameId(), commitLevel, new ALambdaS542S0200000_17(this, param, 42));
    }

    @Override // com.ss.ugc.android.editor.core.api.impl.DefaultEditor, X.InterfaceC722990SHm
    public final void LJJJ(C0SHM param, CommitLevel commitLevel) {
        Intrinsics.checkNotNullParameter(param, "param");
        LJL(ActionType.CHANGE_SPEED.getNameId(), commitLevel, new ALambdaS291S0300000_17(this, param, commitLevel, 9));
    }

    @Override // com.ss.ugc.android.editor.core.api.impl.DefaultEditor, X.InterfaceC723050SHs
    public final void LJJJJJL(C722960SHj param, CommitLevel commitLevel) {
        Intrinsics.checkNotNullParameter(param, "param");
        LJL(ActionType.TRANSITION.getNameId(), commitLevel, new ALambdaS291S0300000_17(this, param, commitLevel, 10));
    }

    @Override // com.ss.ugc.android.editor.core.api.impl.DefaultEditor, X.InterfaceC723050SHs
    public final void LJJJJLL(long j, CommitLevel commitLevel) {
        LJL(ActionType.TRANSITION.getNameId(), commitLevel, new ALambdaS60S0200100_17(this, j, commitLevel, 1));
    }

    public static List LJJZZI(NLEModel nLEModel, TrackPanelSlotType trackPanelSlotType) {
        ArrayList<NLETrack> arrayListLJJLIIIJL = nLEModel.LJJLIIIJL();
        Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJL, "getTracks(...)");
        ArrayList arrayList = new ArrayList();
        Iterator<NLETrack> it = arrayListLJJLIIIJL.iterator();
        while (it.hasNext()) {
            NLETrack next = it.next();
            NLETrack nLETrack = next;
            if (!nLETrack.LJJLIIIJ()) {
                Intrinsics.checkNotNull(nLETrack);
                if (ADVEditorExtKt.LIZJ(nLETrack) == trackPanelSlotType) {
                    arrayList.add(next);
                }
            }
        }
        return CollectionsKt___CollectionsKt.sortedWith(arrayList, new AComparatorS70S0000000_17(12));
    }

    @Override // com.ss.ugc.android.editor.core.api.impl.DefaultEditor, X.InterfaceC723650SKa
    public final void LJIILLIIL(List<EditMedia> selectedMedias, C0SHP param, CommitLevel commitLevel) {
        Intrinsics.checkNotNullParameter(selectedMedias, "selectedMedias");
        Intrinsics.checkNotNullParameter(param, "param");
        LJL(ActionType.ADD_VIDEO.getNameId(), commitLevel, new ALambdaS291S0300000_17(this, (ADVEditorInfiniPackEditorWrapper) selectedMedias, (List<EditMedia>) param, (C0SHP) 8));
    }

    @Override // com.ss.ugc.android.editor.core.api.impl.DefaultEditor, X.InterfaceC723650SKa
    public final void LJIILIIL(float f, List<? extends NLEResType> targetResTypes, CommitLevel commitLevel) {
        Intrinsics.checkNotNullParameter(targetResTypes, "targetResTypes");
        super.LJIILIIL(f, targetResTypes, commitLevel);
        C0SPE c0speLJJZZIII = LJJZZIII();
        NLEModel nLEModelLJIIIZ = this.f13131m.getEditor().LIZ.LJIIIZ();
        Intrinsics.checkNotNullExpressionValue(nLEModelLJIIIZ, "getModel(...)");
        c0speLJJZZIII.V70(false, nLEModelLJIIIZ, false, "applyVolumeToAllAudioSlots");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ADVEditorInfiniPackEditorWrapper(ObjectContainer diContainer, InterfaceC741680SwN infiniPack, NLEEditorContext editorContext) {
        super(editorContext);
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(infiniPack, "infiniPack");
        Intrinsics.checkNotNullParameter(editorContext, "editorContext");
        this.l = diContainer;
        this.f13131m = infiniPack;
        this.n = editorContext;
        this.o = C680170QfM.LIZ(diContainer, EditStickerAdaptApi.class);
        this.p = C680170QfM.LIZ(diContainer, InterfaceC723850SKu.class);
        this.q = C680170QfM.LIZ(diContainer, C0SPE.class);
        this.r = C680170QfM.LIZ(diContainer, InterfaceC723870SKw.class);
        this.s = C680170QfM.LIZ(diContainer, InfiniWindowsPreviewApi.class);
        this.f13132t = C680170QfM.LIZ(diContainer, C0SMM.class);
    }

    public final void LJL(String str, CommitLevel commitLevel, Function0<Unit> function0) {
        int i;
        if (commitLevel != null && (i = C0SHY.LIZIZ[commitLevel.ordinal()]) != -1) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        throw new NoWhenBranchMatchedException();
                    }
                } else {
                    this.f13131m.getEditor().LJIIZILJ().beginTransaction();
                    InterfaceC723850SKu interfaceC723850SKuLJJLL = LJJLL();
                    NLEModel nLEModelLJIIIZ = this.f13131m.getEditor().LIZ.LJIIIZ();
                    Intrinsics.checkNotNullExpressionValue(nLEModelLJIIIZ, "getModel(...)");
                    interfaceC723850SKuLJJLL.Pz(nLEModelLJIIIZ, LJLI());
                    function0.invoke();
                    this.f13131m.getEditor().LIZ.LIZJ();
                    InterfaceC723850SKu interfaceC723850SKuLJJLL2 = LJJLL();
                    NLEModel nLEModelLJIIIZ2 = this.f13131m.getEditor().LIZ.LJIIIZ();
                    Intrinsics.checkNotNullExpressionValue(nLEModelLJIIIZ2, "getModel(...)");
                    interfaceC723850SKuLJJLL2.wT(nLEModelLJIIIZ2, str);
                    this.f13131m.getEditor().LJIIZILJ().endTransaction();
                    this.f13131m.getEditor().LJIIZILJ().LJLZ(null, null, str);
                    return;
                }
            } else {
                this.f13131m.getEditor().LJIIZILJ().beginTransaction();
                InterfaceC723850SKu interfaceC723850SKuLJJLL3 = LJJLL();
                NLEModel nLEModelLJIIIZ3 = this.f13131m.getEditor().LIZ.LJIIIZ();
                Intrinsics.checkNotNullExpressionValue(nLEModelLJIIIZ3, "getModel(...)");
                interfaceC723850SKuLJJLL3.Pz(nLEModelLJIIIZ3, LJLI());
                function0.invoke();
                this.f13131m.getEditor().LIZ.LIZJ();
                InterfaceC723850SKu interfaceC723850SKuLJJLL4 = LJJLL();
                NLEModel nLEModelLJIIIZ4 = this.f13131m.getEditor().LIZ.LJIIIZ();
                Intrinsics.checkNotNullExpressionValue(nLEModelLJIIIZ4, "getModel(...)");
                interfaceC723850SKuLJJLL4.wT(nLEModelLJIIIZ4, str);
                this.f13131m.getEditor().LJIIZILJ().endTransaction();
                this.f13131m.getEditor().LIZ.LIZJ();
                C0SPE c0speLJJZZIII = LJJZZIII();
                NLEModel nLEModelLJIIIZ5 = this.f13131m.getEditor().LIZ.LJIIIZ();
                Intrinsics.checkNotNullExpressionValue(nLEModelLJIIIZ5, "getModel(...)");
                c0speLJJZZIII.V70(false, nLEModelLJIIIZ5, false, str);
                return;
            }
        }
        function0.invoke();
    }

    @Override // com.ss.ugc.android.editor.core.api.impl.DefaultEditor, X.InterfaceC723650SKa
    public final void LJIIIZ(NLETrackSlot nleTrackSlot, int i, int i2, CommitLevel commitLevel) {
        Intrinsics.checkNotNullParameter(nleTrackSlot, "nleTrackSlot");
        LJL(ActionType.VIDEO_ORDER.getNameId(), commitLevel, new ALambdaS17S0202000_17(this, nleTrackSlot, i, i2, 0));
    }

    @Override // com.ss.ugc.android.editor.core.api.impl.DefaultEditor, X.InterfaceC723650SKa
    public final void LJJIIJ(NLETrackSlot slot, long j, long j2, CommitLevel commitLevel) {
        int i;
        TextStickerV2 textStickerV2;
        List<C733600SjL> listTG;
        List<TextStickerV2> listBu0;
        Object next;
        List<C733480Sj9> listB60;
        TrackPanelSlotType trackPanelSlotTypeLIZJ;
        Intrinsics.checkNotNullParameter(slot, "slot");
        NLEModel nLEModelLJIIIZ = this.f13131m.getEditor().LIZ.LJIIIZ();
        Intrinsics.checkNotNullExpressionValue(nLEModelLJIIIZ, "getModel(...)");
        NLETrack nLETrackLIZ = C714400RtT.LIZ(nLEModelLJIIIZ, slot.getUUID());
        int iLIZ = C724860SOr.LIZ(slot.LJIIJJI() + j);
        int iLIZ2 = C724860SOr.LIZ(j2) + iLIZ;
        C733600SjL c733600SjL = null;
        Object obj = null;
        c733480Sj9 = null;
        C733480Sj9 c733480Sj9 = null;
        Object obj2 = null;
        c733600SjL = null;
        if (nLETrackLIZ != null && (trackPanelSlotTypeLIZJ = ADVEditorExtKt.LIZJ(nLETrackLIZ)) != null) {
            i = C0SHY.LIZ[trackPanelSlotTypeLIZJ.ordinal()];
        } else {
            i = -1;
        }
        switch (i) {
            case -1:
                return;
            case 0:
            default:
                throw new NoWhenBranchMatchedException();
            case 1:
                super.LJJIIJ(slot, j, j2, commitLevel);
                return;
            case 2:
                C0SZ4 infoStickerApi = LJJLJLI().hf0().getInfoStickerApi();
                if (infoStickerApi != null && (listB60 = infoStickerApi.b60()) != null) {
                    Iterator<T> it = listB60.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            Object next2 = it.next();
                            if (Intrinsics.areEqual(((C733480Sj9) next2).L.LIZIZ.getStickerUuid(), slot.getUUID())) {
                                obj = next2;
                            }
                        }
                    }
                    c733480Sj9 = (C733480Sj9) obj;
                }
                InterfaceC732920SiF infoStickerEditApi = LJJLJLI().hf0().getInfoStickerEditApi();
                if (infoStickerEditApi != null) {
                    Intrinsics.checkNotNull(c733480Sj9);
                    this.f13131m.getData().getUuid();
                    infoStickerEditApi.TZ0(c733480Sj9, iLIZ, iLIZ2);
                }
                LJIILL(GsonUtil.LIZIZ(new C0SMR(ActionType.EDIT_INFO_STICKER.getNameId())));
                return;
            case 3:
                InterfaceC734140SkD textStickerApi = LJJLJLI().hf0().getTextStickerApi();
                if (textStickerApi != null && (listBu0 = textStickerApi.Bu0(null)) != null) {
                    Iterator<T> it2 = listBu0.iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            next = it2.next();
                            if (Intrinsics.areEqual(((TextStickerV2) next).LLIILII().LIZIZ.getStickerNleUuid(), slot.getUUID())) {
                            }
                        } else {
                            next = null;
                        }
                    }
                    textStickerV2 = (TextStickerV2) next;
                } else {
                    textStickerV2 = null;
                }
                InterfaceC734140SkD textStickerApi2 = LJJLJLI().hf0().getTextStickerApi();
                if (textStickerApi2 != null && (listTG = textStickerApi2.TG()) != null) {
                    Iterator<T> it3 = listTG.iterator();
                    while (true) {
                        if (it3.hasNext()) {
                            Object next3 = it3.next();
                            if (Intrinsics.areEqual(((C733600SjL) next3).L.LIZIZ.getUuid(), slot.getUUID())) {
                                obj2 = next3;
                            }
                        }
                    }
                    c733600SjL = (C733600SjL) obj2;
                }
                if (textStickerV2 == null) {
                    if (c733600SjL == null) {
                        return;
                    }
                    ADVEditorTextStickerAbilityApi advEditorTextStickerAbilityApi = LJJLJLI().hf0().getAdvEditorTextStickerAbilityApi();
                    if (advEditorTextStickerAbilityApi != null) {
                        advEditorTextStickerAbilityApi.AV0(c733600SjL, iLIZ, iLIZ2, this.f13131m.getData().getUuid());
                    }
                } else {
                    ADVEditorTextStickerAbilityApi advEditorTextStickerAbilityApi2 = LJJLJLI().hf0().getAdvEditorTextStickerAbilityApi();
                    if (advEditorTextStickerAbilityApi2 != null) {
                        advEditorTextStickerAbilityApi2.Fb1(textStickerV2, iLIZ, iLIZ2, this.f13131m.getData().getUuid());
                    }
                }
                LJIILL(GsonUtil.LIZIZ(new C0SMR(ActionType.EDIT_TEXT_STICKER.getNameId())));
                return;
            case 4:
                InterfaceC732900SiD editor = LJJLJLI().jy().getEditor();
                String uuid = slot.getUUID();
                Intrinsics.checkNotNullExpressionValue(uuid, "getUUID(...)");
                editor.LJJZ(null, uuid);
                InterfaceC732920SiF infoStickerEditApi2 = LJJLJLI().hf0().getInfoStickerEditApi();
                if (infoStickerEditApi2 != null) {
                    String uuid2 = slot.getUUID();
                    Intrinsics.checkNotNullExpressionValue(uuid2, "getUUID(...)");
                    infoStickerEditApi2.Ai(iLIZ, iLIZ2, uuid2, this.f13131m.getData().getUuid());
                }
                LJIILL(GsonUtil.LIZIZ(new C0SMR(ActionType.UPDATE_SUB_TILE_STICKER.getNameId())));
                return;
            case 5:
                InterfaceC732710Shu interfaceC732710ShuLJIIIZ = LJJLJLI().jy().LJIIIZ();
                if (interfaceC732710ShuLJIIIZ != null) {
                    interfaceC732710ShuLJIIIZ.a9(iLIZ, iLIZ2, slot.getUUID(), this.f13131m.getData().getUuid());
                }
                LJIILL(GsonUtil.LIZIZ(new C0SMR(ActionType.UPDATE_SUB_TILE_STICKER.getNameId())));
                return;
            case 6:
                INLEEffectEditorRuntime iNLEEffectEditorRuntimeLJI = this.f13131m.getEditor().LJI();
                String uuid3 = slot.getUUID();
                Intrinsics.checkNotNullExpressionValue(uuid3, "getUUID(...)");
                iNLEEffectEditorRuntimeLJI.r5(iLIZ, iLIZ2, uuid3);
                LJIILL(GsonUtil.LIZIZ(new C0SMR(ActionType.EDIT_ADV_EFFECT.getNameId())));
                return;
        }
    }

    @Override // com.ss.ugc.android.editor.core.api.impl.DefaultEditor, X.InterfaceC723650SKa
    public final void LJIJ(final NLETrackSlot slot, final int i, final int i2, final int i3, CommitLevel commitLevel) {
        Intrinsics.checkNotNullParameter(slot, "slot");
        LJL(ActionType.CLIP.getNameId(), commitLevel, new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.tools.infini.advanceeditor.ADVEditorInfiniPackEditorWrapper$clipMainTrackSlot$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                super/*com.ss.ugc.android.editor.core.api.impl.DefaultEditor*/.LJIJ(slot, i, i2, i3, null);
                return Unit.INSTANCE;
            }
        });
    }

    @Override // com.ss.ugc.android.editor.core.api.impl.DefaultEditor, X.InterfaceC723650SKa
    public final void LJJII(int i, int i2, NLETrackSlot slot, long j, long j2, long j3, boolean z, CommitLevel commitLevel) {
        int i3;
        TextStickerV2 textStickerV2;
        C733600SjL c733600SjL;
        List<C733600SjL> listTG;
        Object next;
        List<TextStickerV2> listBu0;
        Object next2;
        C733480Sj9 c733480Sj9;
        List<C733480Sj9> listB60;
        Object next3;
        int i4;
        int i5;
        C0SMR c0smr;
        TrackPanelSlotType trackPanelSlotTypeLIZJ;
        Intrinsics.checkNotNullParameter(slot, "slot");
        NLEModel nLEModelLJIIIZ = this.f13131m.getEditor().LIZ.LJIIIZ();
        Intrinsics.checkNotNull(nLEModelLJIIIZ);
        NLETrack nLETrackLIZ = C714400RtT.LIZ(nLEModelLJIIIZ, slot.getUUID());
        int iLIZ = C724860SOr.LIZ(j);
        int iLIZ2 = C724860SOr.LIZ(j3) + iLIZ;
        if (nLETrackLIZ != null && (trackPanelSlotTypeLIZJ = ADVEditorExtKt.LIZJ(nLETrackLIZ)) != null) {
            i3 = C0SHY.LIZ[trackPanelSlotTypeLIZJ.ordinal()];
        } else {
            i3 = -1;
        }
        switch (i3) {
            case -1:
                return;
            case 0:
            default:
                throw new NoWhenBranchMatchedException();
            case 1:
                List<NLETrack> listLJJZZI = LJJZZI(nLEModelLJIIIZ, TrackPanelSlotType.MUSIC);
                LJLIIIL(listLJJZZI);
                slot.LJJIJLIJ(j);
                slot.LJJII(j3);
                NLESegmentAudio nLESegmentAudioDynamicCast = NLESegmentAudio.dynamicCast((NLENode) slot.LJJLIIIJILLIZJL());
                if (nLESegmentAudioDynamicCast != null) {
                    nLESegmentAudioDynamicCast.setTimeClipEnd(nLESegmentAudioDynamicCast.getTimeClipStart() + slot.getDuration());
                }
                if (z) {
                    NLETrack nLETrackLJJLIIIJJI = nLEModelLJIIIZ.LJJLIIIJJI(slot);
                    if (nLETrackLJJLIIIJJI == null) {
                        return;
                    }
                    nLETrackLJJLIIIJJI.LJL(slot);
                    if (Intrinsics.areEqual(nLETrackLJJLIIIJJI.getExtra("AudioTrackType"), "BGM")) {
                        nLETrackLJJLIIIJJI.setExtra("AudioTrackType", "EDITOR_MUSIC");
                    }
                    NLETrack nLETrack = new NLETrack();
                    nLETrack.LJLIL(false);
                    C721520SBv.LJIJJLI(nLETrack, "audio");
                    nLETrack.LJJIIJ(i2);
                    nLETrack.LJLIIL(NLETrackType.AUDIO);
                    nLETrack.LJJJJ(slot);
                    nLETrack.setExtra("track_layer", String.valueOf(i2));
                    nLETrack.setExtra("AudioTrackType", "EDITOR_MUSIC");
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : listLJJZZI) {
                        if (((NLETimeSpaceNode) obj).LIZJ() >= i2) {
                            arrayList.add(obj);
                        }
                    }
                    if (!arrayList.isEmpty()) {
                        Iterator it = arrayList.iterator();
                        while (it.hasNext()) {
                            NLETimeSpaceNode nLETimeSpaceNode = (NLETimeSpaceNode) it.next();
                            nLETimeSpaceNode.LJJIIJ(nLETimeSpaceNode.LIZJ() + 1);
                        }
                    }
                    if (nLETrackLJJLIIIJJI.hasExtra("AudioTrackType")) {
                        nLETrack.setExtra("AudioTrackType", nLETrackLJJLIIIJJI.getExtra("AudioTrackType"));
                    }
                    if (nLETrackLJJLIIIJJI.LJJLIIIJLLLLLLLZ().isEmpty()) {
                        nLEModelLJIIIZ.LJJLIIIJLLLLLLLZ(nLETrackLJJLIIIJJI);
                    }
                    C0SHZ c0shz = this.n;
                    C722920SHf.LJIJI(c0shz, "selected_track_slot_event", new C0SLF(nLETrack, slot, c0shz.getSelectedTrackSlot()));
                    nLEModelLJIIIZ.LJJJI(nLETrack);
                    LJLIIIL(LJJZZI(nLEModelLJIIIZ, TrackPanelSlotType.MUSIC));
                } else if (i != i2) {
                    NLETrack nLETrackLJJLIIIJJI2 = nLEModelLJIIIZ.LJJLIIIJJI(slot);
                    if (nLETrackLJJLIIIJJI2 == null) {
                        return;
                    }
                    nLETrackLJJLIIIJJI2.LJL(slot);
                    if (C722920SHf.LJIILJJIL(nLETrackLJJLIIIJJI2) == NLETrackType.AUDIO && Intrinsics.areEqual(nLETrackLJJLIIIJJI2.getExtra("AudioTrackType"), "BGM")) {
                        nLETrackLJJLIIIJJI2.setExtra("AudioTrackType", "EDITOR_MUSIC");
                    }
                    String extra = nLETrackLJJLIIIJJI2.getExtra("track_layer");
                    if (i < i2) {
                        i4 = i + 1;
                    } else {
                        i4 = i2;
                    }
                    if (i < i2) {
                        i5 = i2;
                    } else {
                        i5 = i - 1;
                    }
                    if (i4 <= i5) {
                        boolean z2 = false;
                        do {
                            if (!listLJJZZI.isEmpty()) {
                                for (NLETrack nLETrack2 : listLJJZZI) {
                                    if (i2 == nLETrack2.LIZJ()) {
                                        StringBuilder sb = StringBuilderCache.get();
                                        sb.append("onMove 存在layer为");
                                        sb.append(i4);
                                        sb.append("的track,并且是目标track---- 把此slot添加进此track");
                                        C721270SAw.LIZ(StringBuilderCache.release(sb));
                                        nLETrack2.LJJJJ(slot);
                                        if (C722920SHf.LJIILJJIL(nLETrack2) == NLETrackType.AUDIO && Intrinsics.areEqual(nLETrack2.getExtra("AudioTrackType"), "BGM")) {
                                            nLETrack2.setExtra("AudioTrackType", "EDITOR_MUSIC");
                                        }
                                        C0SHZ c0shz2 = this.n;
                                        C722920SHf.LJIJI(c0shz2, "selected_track_slot_event", new C0SLF(nLETrack2, slot, c0shz2.getSelectedTrackSlot()));
                                        z2 = true;
                                    } else {
                                        StringBuilder sb2 = StringBuilderCache.get();
                                        sb2.append("onMove 存在layer为");
                                        sb2.append(i4);
                                        sb2.append("的track,不是目标track---- 无需操作");
                                        C721270SAw.LIZ(StringBuilderCache.release(sb2));
                                    }
                                }
                            } else {
                                NLETrack nLETrack3 = new NLETrack();
                                nLETrack3.LJLIL(false);
                                C721520SBv.LJIJJLI(nLETrack3, "audio");
                                nLETrack3.LJJIIJ(i4);
                                nLETrack3.LJLIIL(NLETrackType.AUDIO);
                                if (nLETrackLJJLIIIJJI2.hasExtra("AudioTrackType")) {
                                    nLETrack3.setExtra("AudioTrackType", nLETrackLJJLIIIJJI2.getExtra("AudioTrackType"));
                                }
                                if (i2 == i4) {
                                    StringBuilder sb3 = StringBuilderCache.get();
                                    sb3.append("onMove 不存在layer为");
                                    sb3.append(i4);
                                    sb3.append("的track---- 新建track，并且是目标track 把此slot添加进此track");
                                    C721270SAw.LIZ(StringBuilderCache.release(sb3));
                                    nLETrack3.LJJJJ(slot);
                                    nLETrack3.setExtra("track_layer", extra);
                                    C0SHZ c0shz3 = this.n;
                                    C722920SHf.LJIJI(c0shz3, "selected_track_slot_event", new C0SLF(nLETrack3, slot, c0shz3.getSelectedTrackSlot()));
                                } else {
                                    StringBuilder sb4 = StringBuilderCache.get();
                                    sb4.append("onMove 不存在layer为");
                                    sb4.append(i4);
                                    sb4.append("的track---- 新建track，不是目标track---- 无需操作");
                                    C721270SAw.LIZ(StringBuilderCache.release(sb4));
                                }
                                nLEModelLJIIIZ.LJJJI(nLETrack3);
                                z2 = true;
                            }
                            if (i4 != i5) {
                                i4++;
                            }
                        } while (!z2);
                    }
                    ArrayList<NLETrackSlot> arrayListLJJLIIIJLLLLLLLZ = nLETrackLJJLIIIJJI2.LJJLIIIJLLLLLLLZ();
                    if (arrayListLJJLIIIJLLLLLLLZ == null || arrayListLJJLIIIJLLLLLLLZ.isEmpty()) {
                        nLEModelLJIIIZ.LJJLIIIJLLLLLLLZ(nLETrackLJJLIIIJJI2);
                        LJLIIIL(LJJZZI(nLEModelLJIIIZ, TrackPanelSlotType.MUSIC));
                    }
                }
                if (EnableEditKitAudio.LIZ()) {
                    NLETrack nLETrackLJJLIIIJJI3 = nLEModelLJIIIZ.LJJLIIIJJI(slot);
                    Intrinsics.checkNotNull(nLETrackLJJLIIIJJI3);
                    if (C722920SHf.LJIILJJIL(nLETrackLJJLIIIJJI3) == NLETrackType.AUDIO && Intrinsics.areEqual(nLETrackLJJLIIIJJI3.getExtra("AudioTrackType"), "BGM")) {
                        nLETrackLJJLIIIJJI3.setExtra("AudioTrackType", "EDITOR_MUSIC");
                    }
                }
                if (!nLEModelLJIIIZ.hasExtra("model_extra_is_audio_edit_location")) {
                    nLEModelLJIIIZ.setExtra("model_extra_is_audio_edit_location", "true");
                }
                C721120SAh.LIZIZ(nLEModelLJIIIZ);
                if (C721520SBv.LJIIZILJ(slot)) {
                    c0smr = new C0SMR(ActionType.EDIT_SOUND_EFFECT.getNameId());
                } else {
                    c0smr = new C0SMR(ActionType.AUDIO_ORDER.getNameId());
                }
                LJIILL(GsonUtil.LIZIZ(c0smr));
                return;
            case 2:
                C0SZ4 infoStickerApi = LJJLJLI().hf0().getInfoStickerApi();
                if (infoStickerApi != null && (listB60 = infoStickerApi.b60()) != null) {
                    Iterator<T> it2 = listB60.iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            next3 = it2.next();
                            if (Intrinsics.areEqual(((C733480Sj9) next3).L.LIZIZ.getStickerUuid(), slot.getUUID())) {
                            }
                        } else {
                            next3 = null;
                        }
                    }
                    c733480Sj9 = (C733480Sj9) next3;
                } else {
                    c733480Sj9 = null;
                }
                InterfaceC732920SiF infoStickerEditApi = LJJLJLI().hf0().getInfoStickerEditApi();
                if (infoStickerEditApi != null) {
                    Intrinsics.checkNotNull(c733480Sj9);
                    this.f13131m.getData().getUuid();
                    infoStickerEditApi.TZ0(c733480Sj9, iLIZ, iLIZ2);
                }
                this.f13131m.getEditor().LJIIZILJ().LJLZ(null, null, ActionType.EDIT_INFO_STICKER.getNameId());
                return;
            case 3:
                InterfaceC734140SkD textStickerApi = LJJLJLI().hf0().getTextStickerApi();
                if (textStickerApi != null && (listBu0 = textStickerApi.Bu0(null)) != null) {
                    Iterator<T> it3 = listBu0.iterator();
                    while (true) {
                        if (it3.hasNext()) {
                            next2 = it3.next();
                            if (Intrinsics.areEqual(((TextStickerV2) next2).LLIILII().LIZIZ.getStickerNleUuid(), slot.getUUID())) {
                            }
                        } else {
                            next2 = null;
                        }
                    }
                    textStickerV2 = (TextStickerV2) next2;
                } else {
                    textStickerV2 = null;
                }
                InterfaceC734140SkD textStickerApi2 = LJJLJLI().hf0().getTextStickerApi();
                if (textStickerApi2 != null && (listTG = textStickerApi2.TG()) != null) {
                    Iterator<T> it4 = listTG.iterator();
                    while (true) {
                        if (it4.hasNext()) {
                            next = it4.next();
                            if (Intrinsics.areEqual(((C733600SjL) next).L.LIZIZ.getUuid(), slot.getUUID())) {
                            }
                        } else {
                            next = null;
                        }
                    }
                    c733600SjL = (C733600SjL) next;
                } else {
                    c733600SjL = null;
                }
                if (textStickerV2 == null) {
                    if (c733600SjL == null) {
                        return;
                    }
                    ADVEditorTextStickerAbilityApi advEditorTextStickerAbilityApi = LJJLJLI().hf0().getAdvEditorTextStickerAbilityApi();
                    if (advEditorTextStickerAbilityApi != null) {
                        advEditorTextStickerAbilityApi.AV0(c733600SjL, iLIZ, iLIZ2, this.f13131m.getData().getUuid());
                    }
                } else {
                    ADVEditorTextStickerAbilityApi advEditorTextStickerAbilityApi2 = LJJLJLI().hf0().getAdvEditorTextStickerAbilityApi();
                    if (advEditorTextStickerAbilityApi2 != null) {
                        advEditorTextStickerAbilityApi2.Fb1(textStickerV2, iLIZ, iLIZ2, this.f13131m.getData().getUuid());
                    }
                }
                this.f13131m.getEditor().LJIIZILJ().LJLZ(null, null, ActionType.EDIT_TEXT_STICKER.getNameId());
                return;
            case 4:
                InterfaceC732920SiF infoStickerEditApi2 = LJJLJLI().hf0().getInfoStickerEditApi();
                if (infoStickerEditApi2 != null) {
                    String uuid = slot.getUUID();
                    Intrinsics.checkNotNullExpressionValue(uuid, "getUUID(...)");
                    infoStickerEditApi2.Ai(iLIZ, iLIZ2, uuid, this.f13131m.getData().getUuid());
                }
                InterfaceC732900SiD editor = LJJLJLI().jy().getEditor();
                String uuid2 = slot.getUUID();
                Intrinsics.checkNotNullExpressionValue(uuid2, "getUUID(...)");
                editor.LJJZ(null, uuid2);
                this.f13131m.getEditor().LJIIZILJ().LJLZ(null, null, ActionType.UPDATE_SUB_TILE_STICKER.getNameId());
                return;
            case 5:
                InterfaceC732710Shu interfaceC732710ShuLJIIIZ = LJJLJLI().jy().LJIIIZ();
                if (interfaceC732710ShuLJIIIZ != null) {
                    interfaceC732710ShuLJIIIZ.a9(iLIZ, iLIZ2, slot.getUUID(), this.f13131m.getData().getUuid());
                }
                this.f13131m.getEditor().LJIIZILJ().LJLZ(null, null, ActionType.UPDATE_SUB_TILE_STICKER.getNameId());
                return;
            case 6:
                INLEEffectEditorRuntime iNLEEffectEditorRuntimeLJI = this.f13131m.getEditor().LJI();
                String uuid3 = slot.getUUID();
                Intrinsics.checkNotNullExpressionValue(uuid3, "getUUID(...)");
                iNLEEffectEditorRuntimeLJI.r5(iLIZ, iLIZ2, uuid3);
                this.f13131m.getEditor().LJIIZILJ().LJLZ(null, null, ActionType.EDIT_ADV_EFFECT.getNameId());
                return;
        }
    }
}
