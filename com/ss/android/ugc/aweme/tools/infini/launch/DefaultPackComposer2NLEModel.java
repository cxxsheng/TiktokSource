package com.ss.android.ugc.aweme.tools.infini.launch;

import X.C2268221DjV;
import X.C712020Rpd;
import X.C754690TcG;
import X.C760440TlX;
import X.C761160Tmh;
import X.C762390Tog;
import X.C762450Tom;
import X.C762460Ton;
import X.C766790Tvm;
import X.InterfaceC718340Rzp;
import X.InterfaceC762500Tor;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLEResType;
import com.bytedance.ies.nle.editor_jni.NLEResourceAV;
import com.bytedance.ies.nle.editor_jni.NLESegmentAudio;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.ss.android.ugc.aweme.services.composer.editor.ClipComposer;
import com.ss.android.ugc.aweme.services.composer.editor.ExternalTrackComposer;
import com.ss.android.ugc.aweme.services.composer.editor.PackComposer;
import com.ss.android.ugc.aweme.setting.CoverFusionExperiment;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.audio.AudioParams;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.audio.AudioUpdateOperation;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.model.CanvasClip;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.model.InfiniTrackModel;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.model.MainTrackMode;
import com.ss.android.ugc.aweme.tools.infini.cover.CoverExtKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS292S0300000_18;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public class DefaultPackComposer2NLEModel implements InterfaceC718340Rzp {
    public MainTrackMode LIZIZ(PackComposer composer) {
        Intrinsics.checkNotNullParameter(composer, "composer");
        return MainTrackMode.NORMAL;
    }

    public C766790Tvm LIZJ(InfiniTrackModel mainTrackModel) {
        Intrinsics.checkNotNullParameter(mainTrackModel, "mainTrackModel");
        return new C766790Tvm(mainTrackModel);
    }

    @Override // X.InterfaceC718340Rzp
    public final NLEModel LIZ(PackComposer composer, Pair<Integer, Integer> surfaceSize, CreationData creationData, InfiniPackData data) {
        InterfaceC762500Tor c762450Tom;
        NLETrack nLETrack;
        Intrinsics.checkNotNullParameter(composer, "composer");
        Intrinsics.checkNotNullParameter(surfaceSize, "surfaceSize");
        Intrinsics.checkNotNullParameter(data, "data");
        if (CoverExtKt.LJIJJ(creationData)) {
            if (CoverFusionExperiment.INSTANCE.coverEditEnable()) {
                c762450Tom = C762390Tog.LIZIZ;
            } else {
                c762450Tom = C762460Ton.LIZIZ;
            }
        } else if (CreationReviewerExtKt.LLLZ(creationData)) {
            c762450Tom = new C762450Tom();
        } else {
            c762450Tom = null;
        }
        List<ClipComposer> clips = composer.getClips();
        ArrayList arrayList = new ArrayList();
        for (Object obj : clips) {
            String voicePath = ((ClipComposer) obj).getVoicePath();
            if (voicePath != null && voicePath.length() != 0) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
        Iterator it = arrayList.iterator();
        long duration = 0;
        while (it.hasNext()) {
            ClipComposer clipComposer = (ClipComposer) it.next();
            AudioParams audioParams = new AudioParams(AudioParams.Type.ORIGIN);
            String string = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            audioParams.LIZLLL = string;
            audioParams.LIZJ = clipComposer.getVoicePath();
            audioParams.LJFF = 0L;
            audioParams.LJI = clipComposer.getDuration();
            audioParams.LJII = duration;
            audioParams.LJIIIIZZ = clipComposer.getDuration() + duration;
            if (C2268221DjV.LIZ().LJJIIJ().LJJ()) {
                audioParams.LJIIIZ = clipComposer.getInitVolume();
            }
            duration += clipComposer.getDuration();
            arrayList2.add(audioParams);
        }
        InfiniTrackModel infiniTrackModelLIZIZ = C760440TlX.LIZ.LIZIZ(composer, surfaceSize, c762450Tom, CreationReviewerExtKt.LLLZ(creationData), false);
        infiniTrackModelLIZIZ.updateMode(LIZIZ(composer));
        C754690TcG.LIZIZ(new ALambdaS292S0300000_18(creationData, data, infiniTrackModelLIZIZ, 62));
        if (!arrayList2.isEmpty()) {
            Iterator it2 = arrayList2.iterator();
            int i = 0;
            while (it2.hasNext()) {
                Object next = it2.next();
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                AudioParams audioParams2 = (AudioParams) next;
                CanvasClip canvasClip = (CanvasClip) CollectionsKt___CollectionsKt.getOrNull(infiniTrackModelLIZIZ.getTrack().mo982getClipList(), i);
                if (canvasClip != null) {
                    canvasClip.setOriginAudioBusinessId(audioParams2.LIZLLL);
                }
                i = i2;
            }
        }
        C766790Tvm c766790TvmLIZJ = LIZJ(infiniTrackModelLIZIZ);
        c766790TvmLIZJ.getClass();
        if (arrayList2.isEmpty()) {
            nLETrack = null;
        } else {
            nLETrack = new NLETrack();
            C712020Rpd.LJIIZILJ(nLETrack, "ORIGIN");
            nLETrack.LJJIJLIJ(0L);
            nLETrack.LJJIII(-2L);
            Iterator it3 = arrayList2.iterator();
            while (it3.hasNext()) {
                AudioParams audioParams3 = (AudioParams) it3.next();
                NLETrackSlot nLETrackSlot = new NLETrackSlot();
                NLESegmentAudio nLESegmentAudio = new NLESegmentAudio();
                NLEResourceAV nLEResourceAV = new NLEResourceAV();
                nLEResourceAV.LJIJ(NLEResType.AUDIO);
                nLEResourceAV.LJIILJJIL(audioParams3.LIZJ);
                nLEResourceAV.LJIILL(audioParams3.LIZJ);
                nLEResourceAV.setExtra("BusinessId", audioParams3.LIZLLL);
                nLESegmentAudio.setAVFile(nLEResourceAV);
                nLETrackSlot.LJLIIL(nLESegmentAudio);
                new AudioUpdateOperation(audioParams3);
                AudioUpdateOperation.LJIIIIZZ(nLETrackSlot, audioParams3);
                nLETrack.LJJJJ(nLETrackSlot);
            }
        }
        c766790TvmLIZJ.LIZIZ = nLETrack;
        CreationReviewerExtKt.LLLZ(creationData);
        boolean zLJFF = C760440TlX.LJFF(composer);
        List<ExternalTrackComposer> externalTracks = composer.getExternalTracks();
        ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(externalTracks, 10));
        for (ExternalTrackComposer externalTrackComposer : externalTracks) {
            arrayList3.add(C760440TlX.LIZLLL(C760440TlX.LIZ, C760440TlX.LIZ(externalTrackComposer.getTrackClips(), surfaceSize, zLJFF, new C761160Tmh()), surfaceSize, zLJFF, Intrinsics.areEqual(composer.isCanvasEqualRenderCanvas(), Boolean.TRUE), externalTrackComposer.getTrackName(), c762450Tom, false, 512));
        }
        c766790TvmLIZJ.LIZJ = arrayList3;
        return c766790TvmLIZJ.LIZ();
    }
}
