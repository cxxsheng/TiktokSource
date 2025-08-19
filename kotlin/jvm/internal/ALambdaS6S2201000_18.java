package kotlin.jvm.internal;

import X.C0SRG;
import X.C0TWM;
import X.C0TWN;
import X.C0TWO;
import X.C0TWP;
import X.C0TWQ;
import X.C0TWR;
import X.C0TWV;
import X.C2268221DjV;
import X.C712030Rpe;
import X.InterfaceC429180GlV;
import android.text.TextUtils;
import com.bytedance.ies.nle.editor_jni.NLEEditor;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLENode;
import com.bytedance.ies.nle.editor_jni.NLEResType;
import com.bytedance.ies.nle.editor_jni.NLEResourceAV;
import com.bytedance.ies.nle.editor_jni.NLESegment;
import com.bytedance.ies.nle.editor_jni.NLESegmentAudio;
import com.bytedance.ies.nle.editor_jni.NLESegmentVideo;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.draft.DraftMonitorLog;
import com.ss.android.ugc.aweme.draft.repository.DraftCopyException;
import com.ss.android.ugc.aweme.draft.repository.DraftResourceType;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniProjectData;
import com.ss.android.ugc.aweme.tools.draft.infini.InfiniDraftSaveCheck;
import com.ss.android.ugc.aweme.xray.feature.CreativeNPInjectParams;
import com.ss.android.ugc.gamora.editor.effectsticker.utils.AppGenericTemplateService;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes11.dex */
public class ALambdaS6S2201000_18 extends Lambda implements Function0 {
    public final int $t;
    public int i4;
    public Object l2;
    public Object l3;
    public String s0;
    public String s1;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS6S2201000_18 aLambdaS6S2201000_18) throws DraftCopyException {
        ArrayList<NLETrack> arrayListLJJLIIIJL;
        ArrayList<NLETrackSlot> arrayListLJJLIIIJLLLLLLLZ;
        NLESegmentVideo nLESegmentVideoDynamicCast;
        NLEResourceAV nLEResourceAVLJIJJ;
        ArrayList<NLETrackSlot> arrayListLJJLIIIJLLLLLLLZ2;
        NLESegmentAudio nLESegmentAudioDynamicCast;
        NLEResourceAV nLEResourceAVLJIJJ2;
        NLEEditor nLEEditorLIZ = C0SRG.LIZ();
        nLEEditorLIZ.LJIILIIL(aLambdaS6S2201000_18.s1);
        NLEModel nLEModelLJIIIZ = nLEEditorLIZ.LJIIIZ();
        if (nLEModelLJIIIZ != null && (arrayListLJJLIIIJL = nLEModelLJIIIZ.LJJLIIIJL()) != null) {
            ArrayList arrayList = new ArrayList();
            Iterator<NLETrack> it = arrayListLJJLIIIJL.iterator();
            while (it.hasNext()) {
                NLETrack next = it.next();
                NLETrack nLETrack = next;
                Intrinsics.checkNotNull(nLETrack);
                if (Intrinsics.areEqual(C712030Rpe.LIZJ(nLETrack), "cutsame")) {
                    arrayList.add(next);
                }
            }
            InterfaceC429180GlV interfaceC429180GlV = (InterfaceC429180GlV) aLambdaS6S2201000_18.l2;
            String str = aLambdaS6S2201000_18.s0;
            int i = aLambdaS6S2201000_18.i4;
            Iterator it2 = arrayList.iterator();
            boolean z = false;
            while (it2.hasNext()) {
                NLETrack nLETrack2 = (NLETrack) it2.next();
                if (nLETrack2 != null && (arrayListLJJLIIIJLLLLLLLZ2 = nLETrack2.LJJLIIIJLLLLLLLZ()) != null) {
                    Iterator<NLETrackSlot> it3 = arrayListLJJLIIIJLLLLLLLZ2.iterator();
                    while (it3.hasNext()) {
                        NLESegment nLESegmentLJJLIIIJILLIZJL = it3.next().LJJLIIIJILLIZJL();
                        if (nLESegmentLJJLIIIJILLIZJL != null && (nLESegmentAudioDynamicCast = NLESegmentAudio.dynamicCast((NLENode) nLESegmentLJJLIIIJILLIZJL)) != null && (nLEResourceAVLJIJJ2 = NLEResourceAV.LJIJJ(nLESegmentAudioDynamicCast.getAVFile())) != null && nLEResourceAVLJIJJ2.LJIIIIZZ() == NLEResType.AUDIO && !TextUtils.isEmpty(nLEResourceAVLJIJJ2.LJ())) {
                            File file = new File(nLEResourceAVLJIJJ2.LJ());
                            String name = file.getName();
                            String absolutePath = file.getAbsolutePath();
                            Intrinsics.checkNotNull(name);
                            String absolutePath2 = interfaceC429180GlV.LJII(name, DraftResourceType.IMPORT).getAbsolutePath();
                            if (!absolutePath.equals(absolutePath2) || !new File(absolutePath2).exists()) {
                                Intrinsics.checkNotNull(absolutePath);
                                Intrinsics.checkNotNull(absolutePath2);
                                C0TWM c0twmLIZIZ = InfiniDraftSaveCheck.LIZIZ(i, absolutePath, absolutePath2, str);
                                if (Intrinsics.areEqual(c0twmLIZIZ.LIZ, C0TWQ.LIZ)) {
                                    nLEResourceAVLJIJJ2.LJIILJJIL(c0twmLIZIZ.LIZIZ.LIZJ);
                                    nLEResourceAVLJIJJ2.LJIILL(c0twmLIZIZ.LIZIZ.LIZJ);
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("InfiniDraftService [replaceModel]: 更新草稿目录 nle resourceFile: ");
                                    sb.append(nLEResourceAVLJIJJ2.LJ());
                                    DraftMonitorLog.LIZIZ(StringBuilderCache.release(sb));
                                    z = true;
                                } else {
                                    C0TWP c0twp = c0twmLIZIZ.LIZ;
                                    if (c0twp instanceof C0TWO) {
                                        Intrinsics.checkNotNull(c0twp, "null cannot be cast to non-null type com.ss.android.ugc.aweme.arrow.model.ArrowStatus.Failed");
                                        throw ((C0TWO) c0twp).LIZ;
                                    }
                                }
                            }
                        }
                    }
                }
                if (nLETrack2.LJJLIIIJ() && (arrayListLJJLIIIJLLLLLLLZ = nLETrack2.LJJLIIIJLLLLLLLZ()) != null) {
                    Iterator<NLETrackSlot> it4 = arrayListLJJLIIIJLLLLLLLZ.iterator();
                    while (it4.hasNext()) {
                        NLESegment nLESegmentLJJLIIIJILLIZJL2 = it4.next().LJJLIIIJILLIZJL();
                        if (nLESegmentLJJLIIIJILLIZJL2 != null && (nLESegmentVideoDynamicCast = NLESegmentVideo.dynamicCast((NLENode) nLESegmentLJJLIIIJILLIZJL2)) != null && (nLEResourceAVLJIJJ = NLEResourceAV.LJIJJ(nLESegmentVideoDynamicCast.getAVFile())) != null && !TextUtils.isEmpty(nLEResourceAVLJIJJ.LJ())) {
                            String strLJ = nLEResourceAVLJIJJ.LJ();
                            Intrinsics.checkNotNullExpressionValue(strLJ, "getResourceFile(...)");
                            if (StringsKt__StringsKt.contains$default((CharSequence) strLJ, (CharSequence) "cutsame", false, 2, (Object) null)) {
                                File file2 = new File(nLEResourceAVLJIJJ.LJ());
                                String name2 = file2.getName();
                                String absolutePath3 = file2.getAbsolutePath();
                                Intrinsics.checkNotNull(name2);
                                String absolutePath4 = interfaceC429180GlV.LJII(name2, DraftResourceType.IMPORT).getAbsolutePath();
                                if (!absolutePath3.equals(absolutePath4) || !new File(absolutePath4).exists()) {
                                    Intrinsics.checkNotNull(absolutePath3);
                                    Intrinsics.checkNotNull(absolutePath4);
                                    C0TWM c0twmLIZIZ2 = InfiniDraftSaveCheck.LIZIZ(i, absolutePath3, absolutePath4, str);
                                    if (Intrinsics.areEqual(c0twmLIZIZ2.LIZ, C0TWQ.LIZ)) {
                                        nLEResourceAVLJIJJ.LJIILJJIL(c0twmLIZIZ2.LIZIZ.LIZJ);
                                        nLEResourceAVLJIJJ.LJIILL(c0twmLIZIZ2.LIZIZ.LIZJ);
                                        StringBuilder sb2 = StringBuilderCache.get();
                                        sb2.append("InfiniDraftService [replaceModel]: 更新草稿目录 nle resourceFile: ");
                                        sb2.append(nLEResourceAVLJIJJ.LJ());
                                        DraftMonitorLog.LIZIZ(StringBuilderCache.release(sb2));
                                        z = true;
                                    } else {
                                        C0TWP c0twp2 = c0twmLIZIZ2.LIZ;
                                        if (c0twp2 instanceof C0TWO) {
                                            Intrinsics.checkNotNull(c0twp2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.arrow.model.ArrowStatus.Failed");
                                            throw ((C0TWO) c0twp2).LIZ;
                                        }
                                    }
                                }
                            } else {
                                continue;
                            }
                        }
                    }
                }
            }
            if (z) {
                nLEEditorLIZ.LIZJ();
                nLEEditorLIZ.LJFF();
                nLEEditorLIZ.LJIJ(0L, 0L);
            }
        }
        ((InfiniPackData) CollectionsKt___CollectionsKt.first((List) ((InfiniProjectData) aLambdaS6S2201000_18.l3).getPackData())).setNleString(nLEEditorLIZ.LJIIZILJ());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS6S2201000_18 aLambdaS6S2201000_18) throws DraftCopyException {
        ArrayList<NLETrack> arrayListLJJLIIIJL;
        ArrayList<NLETrackSlot> arrayListLJJLIIIJLLLLLLLZ;
        NLESegmentVideo nLESegmentVideoDynamicCast;
        NLEResourceAV nLEResourceAVLJIJJ;
        NLEEditor nLEEditorLIZ = C0SRG.LIZ();
        nLEEditorLIZ.LJIILIIL(aLambdaS6S2201000_18.s1);
        NLEModel nLEModelLJIIIZ = nLEEditorLIZ.LJIIIZ();
        if (nLEModelLJIIIZ != null && (arrayListLJJLIIIJL = nLEModelLJIIIZ.LJJLIIIJL()) != null) {
            ArrayList arrayList = new ArrayList();
            Iterator<NLETrack> it = arrayListLJJLIIIJL.iterator();
            while (it.hasNext()) {
                NLETrack next = it.next();
                if (next.LJJLIIIJ()) {
                    arrayList.add(next);
                }
            }
            InterfaceC429180GlV interfaceC429180GlV = (InterfaceC429180GlV) aLambdaS6S2201000_18.l2;
            String str = aLambdaS6S2201000_18.s0;
            int i = aLambdaS6S2201000_18.i4;
            Iterator it2 = arrayList.iterator();
            boolean z = false;
            while (it2.hasNext()) {
                NLETrack nLETrack = (NLETrack) it2.next();
                if (nLETrack != null && (arrayListLJJLIIIJLLLLLLLZ = nLETrack.LJJLIIIJLLLLLLLZ()) != null) {
                    Iterator<NLETrackSlot> it3 = arrayListLJJLIIIJLLLLLLLZ.iterator();
                    while (it3.hasNext()) {
                        NLESegment nLESegmentLJJLIIIJILLIZJL = it3.next().LJJLIIIJILLIZJL();
                        if (nLESegmentLJJLIIIJILLIZJL != null && (nLESegmentVideoDynamicCast = NLESegmentVideo.dynamicCast((NLENode) nLESegmentLJJLIIIJILLIZJL)) != null && (nLEResourceAVLJIJJ = NLEResourceAV.LJIJJ(nLESegmentVideoDynamicCast.getAVFile())) != null && !TextUtils.isEmpty(nLEResourceAVLJIJJ.LJ())) {
                            String strLJ = nLEResourceAVLJIJJ.LJ();
                            Intrinsics.checkNotNullExpressionValue(strLJ, "getResourceFile(...)");
                            C2268221DjV.LIZ().LJJJLZIJ();
                            AppGenericTemplateService appGenericTemplateService = AppGenericTemplateService.LIZ;
                            if (StringsKt__StringsJVMKt.startsWith$default(strLJ, CreativeNPInjectParams.LJIIIZ, false, 2, null)) {
                                File file = new File(nLEResourceAVLJIJJ.LJ());
                                String name = file.getName();
                                String absolutePath = file.getAbsolutePath();
                                Intrinsics.checkNotNull(name);
                                String absolutePath2 = interfaceC429180GlV.LJII(name, DraftResourceType.IMPORT).getAbsolutePath();
                                if (!absolutePath.equals(absolutePath2) || !new File(absolutePath2).exists()) {
                                    Intrinsics.checkNotNull(absolutePath);
                                    Intrinsics.checkNotNull(absolutePath2);
                                    C0TWM c0twm = new C0TWM(C0TWV.LIZ, new C0TWN(absolutePath, absolutePath2, null, 12));
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("InfiniDraftSaveCheck [copyCutSameAudio]: origin ");
                                    sb.append(absolutePath);
                                    sb.append("  draft: ");
                                    sb.append(absolutePath2);
                                    DraftMonitorLog.LIZIZ(StringBuilderCache.release(sb));
                                    C0TWR.LJ(str, c0twm, i);
                                    if (Intrinsics.areEqual(c0twm.LIZ, C0TWQ.LIZ)) {
                                        nLEResourceAVLJIJJ.LJIILJJIL(c0twm.LIZIZ.LIZJ);
                                        nLEResourceAVLJIJJ.LJIILL(c0twm.LIZIZ.LIZJ);
                                        StringBuilder sb2 = StringBuilderCache.get();
                                        sb2.append("InfiniDraftService [replaceModel]: 更新草稿目录 nle resourceFile: ");
                                        sb2.append(nLEResourceAVLJIJJ.LJ());
                                        DraftMonitorLog.LIZIZ(StringBuilderCache.release(sb2));
                                        z = true;
                                    } else {
                                        C0TWP c0twp = c0twm.LIZ;
                                        if (c0twp instanceof C0TWO) {
                                            Intrinsics.checkNotNull(c0twp, "null cannot be cast to non-null type com.ss.android.ugc.aweme.arrow.model.ArrowStatus.Failed");
                                            throw ((C0TWO) c0twp).LIZ;
                                        }
                                    }
                                }
                            } else {
                                continue;
                            }
                        }
                    }
                }
            }
            if (z) {
                nLEEditorLIZ.LIZJ();
                nLEEditorLIZ.LJFF();
                nLEEditorLIZ.LJIJ(0L, 0L);
            }
        }
        ((InfiniPackData) aLambdaS6S2201000_18.l3).setNleString(nLEEditorLIZ.LJIIZILJ());
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS6S2201000_18(String str, InfiniPackData infiniPackData, InterfaceC429180GlV interfaceC429180GlV, String str2, int i, int i2) {
        super(0);
        this.$t = i2;
        this.s1 = str;
        this.l3 = infiniPackData;
        this.l2 = interfaceC429180GlV;
        this.s0 = str2;
        this.i4 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS6S2201000_18(String str, InfiniProjectData infiniProjectData, InterfaceC429180GlV interfaceC429180GlV, String str2, int i, int i2) {
        super(0);
        this.$t = i2;
        this.s1 = str;
        this.l3 = infiniProjectData;
        this.l2 = interfaceC429180GlV;
        this.s0 = str2;
        this.i4 = i;
    }
}
