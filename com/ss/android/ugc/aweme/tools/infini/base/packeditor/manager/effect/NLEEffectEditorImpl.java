package com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.effect;

import X.AbstractC711660Rp3;
import X.C709960RmJ;
import X.C711630Rp0;
import X.C711650Rp2;
import X.C711680Rp5;
import X.C712020Rpd;
import X.C712040Rpf;
import X.C712050Rpg;
import X.C712070Rpi;
import X.C712700Rqj;
import X.C714570Rtk;
import X.C714710Rty;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.creationkit.jni.NPPreset;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLENode;
import com.bytedance.ies.nle.editor_jni.NLESegmentAudio;
import com.bytedance.ies.nle.editor_jni.NLESegmentEffect;
import com.bytedance.ies.nle.editor_jni.NLESegmentTimeEffect;
import com.bytedance.ies.nle.editor_jni.NLESegmentVideo;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.ies.nle.editor_jni.NLETrackType;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.tools.biz.effect.VolumeAdjustmentOpt;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.BaseOperation;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.effect.RewindParams;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.effect.fetch.NormalEffectFetcherV2;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.effect.fetch.RewindFetcher;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.effect.fetch.TimeEffectFetcher;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.effect.operation.AddEffectFixedTimeOperation;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.effect.operation.AddEffectOperation;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.effect.operation.EffectMusicVolumeUpdateOperation;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.effect.operation.FitMainTrackOperation;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.effect.operation.GenericTemplateAddMusicOperation;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.effect.operation.GenericTemplateFitMainTrackOperation;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.effect.operation.GenericTemplateFullScreenOperation;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.effect.operation.GenericTemplateMuteTrackOperation;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.effect.operation.GenericTemplateVolumeUpdateOperation;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.effect.operation.RemoveEffectOperation;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.effect.operation.RemoveRewindOperation;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.effect.operation.UpdateEffectOperation;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.effect.operation.UpdateEffectRenderCacheOperation;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.effect.operation.VolumeMultipleUpdateOperation;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.effect.operation.VolumeUpdateOperation;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS315S0000000_17;
import kotlin.jvm.internal.AFLambdaS373S0000000_17;
import kotlin.jvm.internal.ALambdaS68S1000000_17;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public class NLEEffectEditorImpl implements INLEEffectEditor {
    public final NLEModel LIZ;
    public Function1<? super BaseOperation, Unit> LIZIZ;
    public final LinkedHashMap<String, C712040Rpf> LIZJ;
    public final Lazy LIZLLL;

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.effect.INLEEffectEditor
    public final void LJIJJ() {
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.effect.INLEEffectEditor
    public final void F5() {
        LLJILJIL().invoke(new GenericTemplateFitMainTrackOperation());
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.effect.INLEEffectEditor
    public final void LJII() {
        LLJILJIL().invoke(new RemoveRewindOperation());
    }

    public final Function1<BaseOperation, Unit> LLJILJIL() {
        Function1 function1 = this.LIZIZ;
        if (function1 != null) {
            return function1;
        }
        Intrinsics.throwUninitializedPropertyAccessException("handleOperation");
        return null;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.effect.INLEEffectEditor
    public final void Z4() {
        LLJILJIL().invoke(new FitMainTrackOperation());
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.effect.INLEEffectEditor
    public final C714710Rty a5() {
        return (C714710Rty) this.LIZLLL.getValue();
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.effect.INLEEffectEditor
    public final List<C712040Rpf> getEffectList() {
        Collection<C712040Rpf> collectionValues = this.LIZJ.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        return CollectionsKt___CollectionsKt.toMutableList((Collection) collectionValues);
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.effect.INLEEffectEditor
    public final void h5() {
        LLJILJIL().invoke(new GenericTemplateFullScreenOperation(true));
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.effect.INLEEffectEditor
    public final Float C5() {
        List<NLETrackSlot> listLIZ = C709960RmJ.LIZJ().LIZ(this.LIZ);
        if (listLIZ.isEmpty()) {
            return null;
        }
        float fFloatValue = 0.0f;
        for (NLETrackSlot nLETrackSlot : listLIZ) {
            NLESegmentAudio nLESegmentAudioDynamicCast = NLESegmentAudio.dynamicCast((NLENode) nLETrackSlot.LJJLIIIJILLIZJL());
            if (nLESegmentAudioDynamicCast != null) {
                Float fLJIIJJI = C712020Rpd.LJIIJJI(nLETrackSlot);
                if (fLJIIJJI == null) {
                    if (nLESegmentAudioDynamicCast.getInitialVolume() > 0.0f) {
                        fLJIIJJI = Float.valueOf(nLESegmentAudioDynamicCast.getVolume() / nLESegmentAudioDynamicCast.getInitialVolume());
                    } else {
                        fLJIIJJI = Float.valueOf(nLESegmentAudioDynamicCast.getVolume());
                    }
                }
                if (fLJIIJJI.floatValue() > fFloatValue) {
                    fFloatValue = fLJIIJJI.floatValue();
                }
            }
        }
        return Float.valueOf(fFloatValue);
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.effect.INLEEffectEditor
    public final float m5() {
        if (!VolumeAdjustmentOpt.LIZ()) {
            return Y4();
        }
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(C709960RmJ.LIZLLL().LIZ(this.LIZ));
        AFLambdaS373S0000000_17 filter = AFLambdaS373S0000000_17.get$arr$(141);
        Intrinsics.checkNotNullParameter(filter, "filter");
        arrayList.addAll(new C711630Rp0(filter).LIZ(this.LIZ));
        Iterator it = arrayList.iterator();
        float initialVolume = 0.0f;
        while (it.hasNext()) {
            NLESegmentAudio nLESegmentAudioDynamicCast = NLESegmentAudio.dynamicCast((NLENode) ((NLETrackSlot) it.next()).LJJLIIIJILLIZJL());
            if (nLESegmentAudioDynamicCast != null && nLESegmentAudioDynamicCast.getInitialVolume() > initialVolume) {
                initialVolume = nLESegmentAudioDynamicCast.getInitialVolume();
            }
        }
        return initialVolume;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.effect.INLEEffectEditor
    public final float Y4() {
        float volume = 0.0f;
        if (VolumeAdjustmentOpt.LIZ()) {
            Iterator<T> it = C709960RmJ.LIZLLL().LIZ(this.LIZ).iterator();
            while (it.hasNext()) {
                NLESegmentAudio nLESegmentAudioDynamicCast = NLESegmentAudio.dynamicCast((NLENode) ((NLETrackSlot) it.next()).LJJLIIIJILLIZJL());
                if (nLESegmentAudioDynamicCast != null && nLESegmentAudioDynamicCast.getVolume() > volume) {
                    volume = nLESegmentAudioDynamicCast.getVolume();
                }
            }
        } else {
            ArrayList<NLETrack> arrayListLJJLIIIJL = this.LIZ.LJJLIIIJL();
            Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJL, "getTracks(...)");
            ArrayList arrayList = new ArrayList();
            Iterator<NLETrack> it2 = arrayListLJJLIIIJL.iterator();
            while (it2.hasNext()) {
                NLETrack next = it2.next();
                NLETrack nLETrack = next;
                Intrinsics.checkNotNull(nLETrack);
                String strLJII = C712020Rpd.LJII(nLETrack);
                if (strLJII != null && strLJII.length() != 0 && !nLETrack.LJJLIIIJ() && nLETrack.LJJLJ() == NLETrackType.AUDIO) {
                    arrayList.add(next);
                }
            }
            ArrayList arrayList2 = new ArrayList();
            Iterator it3 = arrayList.iterator();
            while (it3.hasNext()) {
                ArrayList<NLETrackSlot> arrayListLJJLIIIJLLLLLLLZ = ((NLETrack) it3.next()).LJJLIIIJLLLLLLLZ();
                Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJLLLLLLLZ, "getSlots(...)");
                CollectionsKt__MutableCollectionsKt.addAll(arrayList2, arrayListLJJLIIIJLLLLLLLZ);
            }
            ArrayList arrayList3 = new ArrayList();
            Iterator it4 = arrayList2.iterator();
            while (it4.hasNext()) {
                Object next2 = it4.next();
                if (NLESegmentAudio.dynamicCast((NLENode) ((NLETrackSlot) next2).LJJLIIIJILLIZJL()) != null) {
                    arrayList3.add(next2);
                }
            }
            Iterator it5 = arrayList3.iterator();
            while (it5.hasNext()) {
                NLESegmentAudio nLESegmentAudioDynamicCast2 = NLESegmentAudio.dynamicCast((NLENode) ((NLETrackSlot) it5.next()).LJJLIIIJILLIZJL());
                if (nLESegmentAudioDynamicCast2.getVolume() > volume) {
                    volume = nLESegmentAudioDynamicCast2.getVolume();
                }
            }
        }
        return volume;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.effect.INLEEffectEditor
    public final Float s5() {
        ArrayList<NLETrack> arrayListLJJLIIIJL = this.LIZ.LJJLIIIJL();
        Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJL, "getTracks(...)");
        ArrayList arrayList = new ArrayList();
        Iterator<NLETrack> it = arrayListLJJLIIIJL.iterator();
        while (it.hasNext()) {
            NLETrack next = it.next();
            NLETrack nLETrack = next;
            Intrinsics.checkNotNull(nLETrack);
            String strLIZIZ = C712020Rpd.LIZIZ(nLETrack);
            if (Intrinsics.areEqual(strLIZIZ, "EFFECT_MUSIC_PGC") || Intrinsics.areEqual(strLIZIZ, "EFFECT_MUSIC_UGC")) {
                arrayList.add(next);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            ArrayList<NLETrackSlot> arrayListLJJLIIIJLLLLLLLZ = ((NLETrack) it2.next()).LJJLIIIJLLLLLLLZ();
            Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJLLLLLLLZ, "getSlots(...)");
            CollectionsKt__MutableCollectionsKt.addAll(arrayList2, arrayListLJJLIIIJLLLLLLLZ);
        }
        ArrayList arrayList3 = new ArrayList();
        Iterator it3 = arrayList2.iterator();
        while (it3.hasNext()) {
            NLESegmentAudio nLESegmentAudioDynamicCast = NLESegmentAudio.dynamicCast((NLENode) ((NLETrackSlot) it3.next()).LJJLIIIJILLIZJL());
            if (nLESegmentAudioDynamicCast != null) {
                arrayList3.add(nLESegmentAudioDynamicCast);
            }
        }
        Iterator it4 = arrayList3.iterator();
        float volume = -1.0f;
        while (it4.hasNext()) {
            NLESegmentAudio nLESegmentAudio = (NLESegmentAudio) it4.next();
            if (nLESegmentAudio.getVolume() > volume) {
                volume = nLESegmentAudio.getVolume();
            }
        }
        Float fValueOf = Float.valueOf(volume);
        if (fValueOf.floatValue() <= 0.0f) {
            return null;
        }
        return fValueOf;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.effect.INLEEffectEditor
    public final void B5(long j) {
        LLJILJIL().invoke(new AddEffectFixedTimeOperation(j));
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.effect.INLEEffectEditor
    public final C712040Rpf LJ(String uuid) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        return this.LIZJ.get(uuid);
    }

    public NLEEffectEditorImpl(NLEModel nleModel) {
        Intrinsics.checkNotNullParameter(nleModel, "nleModel");
        this.LIZ = nleModel;
        this.LIZJ = new LinkedHashMap<>();
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS315S0000000_17.get$arr$(268));
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.effect.INLEEffectEditor
    public final void G5(C712070Rpi params) {
        Intrinsics.checkNotNullParameter(params, "params");
        LLJILJIL().invoke(new UpdateEffectOperation(params));
        this.LIZJ.put(params.LIZIZ, params);
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.effect.INLEEffectEditor
    public final String b5(C712040Rpf params) {
        Intrinsics.checkNotNullParameter(params, "params");
        LLJILJIL().invoke(new AddEffectOperation(params));
        this.LIZJ.put(params.LIZIZ, params);
        return params.LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.effect.INLEEffectEditor
    public final void e5(C712070Rpi params) {
        Intrinsics.checkNotNullParameter(params, "params");
        LLJILJIL().invoke(new UpdateEffectRenderCacheOperation(params));
        this.LIZJ.put(params.LIZIZ, params);
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.effect.INLEEffectEditor
    public final void g5(C711680Rp5 status) {
        Intrinsics.checkNotNullParameter(status, "status");
        if (VolumeAdjustmentOpt.LIZ()) {
            LLJILJIL().invoke(new GenericTemplateMuteTrackOperation(status));
        }
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.effect.INLEEffectEditor
    public final void LJIILLIIL(String[] uuids) {
        Intrinsics.checkNotNullParameter(uuids, "uuids");
        LLJILJIL().invoke(new RemoveEffectOperation(uuids));
        for (String str : uuids) {
            if (this.LIZJ.keySet().contains(str)) {
                this.LIZJ.remove(str);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.effect.INLEEffectEditor
    public final void y5(String uuid) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        LLJILJIL().invoke(new RemoveEffectOperation(new String[]{uuid}));
        if (this.LIZJ.keySet().contains(uuid)) {
            this.LIZJ.remove(uuid);
        }
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.effect.INLEEffectEditor
    public final void f5(float f) {
        if (VolumeAdjustmentOpt.LIZ()) {
            Iterator<T> it = C709960RmJ.LIZLLL().LIZ(this.LIZ).iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (C712020Rpd.LJIIJJI((NLETrackSlot) next) != null) {
                    if (next == null) {
                        break;
                    }
                }
            }
            float fM5 = m5();
            if (fM5 > 0.0f && f == fM5) {
                return;
            }
            LLJILJIL().invoke(new VolumeUpdateOperation(f, C709960RmJ.LIZLLL(), C711650Rp2.LIZ));
            return;
        }
        LLJILJIL().invoke(new GenericTemplateVolumeUpdateOperation(f));
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.INLEEditor
    public final void LJFF(NLEModel nleModel) {
        Object objCreateFailure;
        Object objCreateFailure2;
        Intrinsics.checkNotNullParameter(nleModel, "nleModel");
        this.LIZJ.clear();
        new NormalEffectFetcherV2();
        ArrayList arrayList = new ArrayList();
        ArrayList<NLETrack> arrayListLJJLIIIJL = nleModel.LJJLIIIJL();
        Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJL, "getTracks(...)");
        ArrayList arrayList2 = new ArrayList();
        Iterator<NLETrack> it = arrayListLJJLIIIJL.iterator();
        while (it.hasNext()) {
            NLETrack next = it.next();
            NLETrack nLETrack = next;
            Intrinsics.checkNotNull(nLETrack);
            if (Intrinsics.areEqual(C712020Rpd.LJ(nLETrack), "NORMAL")) {
                arrayList2.add(next);
            }
        }
        ArrayList arrayList3 = new ArrayList();
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            ArrayList<NLETrackSlot> arrayListLJJLIIJ = ((NLETrack) it2.next()).LJJLIIJ();
            Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIJ, "getSortedSlots(...)");
            CollectionsKt__MutableCollectionsKt.addAll(arrayList3, arrayListLJJLIIJ);
        }
        Iterator it3 = arrayList3.iterator();
        while (it3.hasNext()) {
            NLETrackSlot nLETrackSlot = (NLETrackSlot) it3.next();
            NLESegmentEffect nLESegmentEffectLIZLLL = NLESegmentEffect.LIZLLL(nLETrackSlot.LJJLIIIJILLIZJL());
            if (nLESegmentEffectLIZLLL != null) {
                C712040Rpf c712040Rpf = new C712040Rpf();
                Intrinsics.checkNotNull(nLETrackSlot);
                NormalEffectFetcherV2.LIZIZ(c712040Rpf, nLESegmentEffectLIZLLL, nLETrackSlot);
                arrayList.add(c712040Rpf);
            }
        }
        ArrayList<NLETrack> arrayListLJJLIIIJL2 = nleModel.LJJLIIIJL();
        Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJL2, "getTracks(...)");
        ArrayList arrayList4 = new ArrayList();
        Iterator<NLETrack> it4 = arrayListLJJLIIIJL2.iterator();
        while (it4.hasNext()) {
            NLETrack next2 = it4.next();
            NLETrack nLETrack2 = next2;
            Intrinsics.checkNotNull(nLETrack2);
            if (Intrinsics.areEqual(C712020Rpd.LJ(nLETrack2), "NORMAL_ADV")) {
                arrayList4.add(next2);
            }
        }
        ArrayList arrayList5 = new ArrayList();
        Iterator it5 = arrayList4.iterator();
        while (it5.hasNext()) {
            ArrayList<NLETrackSlot> arrayListLJJLIIJ2 = ((NLETrack) it5.next()).LJJLIIJ();
            Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIJ2, "getSortedSlots(...)");
            CollectionsKt__MutableCollectionsKt.addAll(arrayList5, arrayListLJJLIIJ2);
        }
        Iterator it6 = arrayList5.iterator();
        while (it6.hasNext()) {
            NLETrackSlot nLETrackSlot2 = (NLETrackSlot) it6.next();
            NLESegmentEffect nLESegmentEffectLIZLLL2 = NLESegmentEffect.LIZLLL(nLETrackSlot2.LJJLIIIJILLIZJL());
            if (nLESegmentEffectLIZLLL2 != null) {
                C712050Rpg c712050Rpg = new C712050Rpg();
                Intrinsics.checkNotNull(nLETrackSlot2);
                NormalEffectFetcherV2.LIZIZ(c712050Rpg, nLESegmentEffectLIZLLL2, nLETrackSlot2);
                arrayList.add(c712050Rpg);
            }
        }
        Iterator it7 = arrayList.iterator();
        while (it7.hasNext()) {
            C712040Rpf c712040Rpf2 = (C712040Rpf) it7.next();
            this.LIZJ.put(c712040Rpf2.LIZIZ, c712040Rpf2);
        }
        new TimeEffectFetcher();
        new C714570Rtk(0);
        ArrayList<NLETrack> arrayListLJJLIIIJL3 = nleModel.LJJLIIIJL();
        Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJL3, "getTracks(...)");
        ArrayList arrayList6 = new ArrayList();
        Iterator<NLETrack> it8 = arrayListLJJLIIIJL3.iterator();
        while (it8.hasNext()) {
            NLETrack next3 = it8.next();
            NLETrack nLETrack3 = next3;
            Intrinsics.checkNotNull(nLETrack3);
            if (Intrinsics.areEqual(C712020Rpd.LJ(nLETrack3), "TIME")) {
                arrayList6.add(next3);
            }
        }
        ArrayList arrayList7 = new ArrayList();
        Iterator it9 = arrayList6.iterator();
        while (it9.hasNext()) {
            ArrayList<NLETrackSlot> arrayListLJJLIIIJLLLLLLLZ = ((NLETrack) it9.next()).LJJLIIIJLLLLLLLZ();
            Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJLLLLLLLZ, "getSlots(...)");
            CollectionsKt__MutableCollectionsKt.addAll(arrayList7, arrayListLJJLIIIJLLLLLLLZ);
        }
        Iterator it10 = arrayList7.iterator();
        while (it10.hasNext()) {
            NLETrackSlot nLETrackSlot3 = (NLETrackSlot) it10.next();
            NLESegmentTimeEffect nLESegmentTimeEffectLIZ = NLESegmentTimeEffect.LIZ(nLETrackSlot3.LJJLIIIJILLIZJL());
            if (nLESegmentTimeEffectLIZ != null) {
                if (nLESegmentTimeEffectLIZ.hasExtra("nleExtraEffectKey")) {
                    try {
                        objCreateFailure = nLESegmentTimeEffectLIZ.getExtra("nleExtraEffectKey");
                        if (objCreateFailure == null) {
                            objCreateFailure = null;
                        }
                        Result.m1866constructorimpl(objCreateFailure);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.inf.ba.pac.NLEExtensionsKt", "gefk", "java/lang/Throwable", ProfileManager.VERSION);
                        objCreateFailure = ResultKt.createFailure(th);
                        Result.m1866constructorimpl(objCreateFailure);
                    }
                    if (Result.m1872isFailureimpl(objCreateFailure)) {
                        objCreateFailure = null;
                    }
                }
                nLETrackSlot3.LJIIJJI();
                if (nLESegmentTimeEffectLIZ.hasExtra("nleUIEndTime")) {
                    try {
                        String extra = nLESegmentTimeEffectLIZ.getExtra("nleUIEndTime");
                        if (extra != null) {
                            objCreateFailure2 = Long.valueOf(Long.parseLong(extra));
                        } else {
                            objCreateFailure2 = null;
                        }
                        Result.m1866constructorimpl(objCreateFailure2);
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.t.inf.ba.pac.NLEExtensionsKt", "guiendti", "java/lang/Throwable", ProfileManager.VERSION);
                        objCreateFailure2 = ResultKt.createFailure(th2);
                        Result.m1866constructorimpl(objCreateFailure2);
                    }
                    if (Result.m1872isFailureimpl(objCreateFailure2)) {
                        objCreateFailure2 = null;
                    }
                    Long l = (Long) objCreateFailure2;
                    if (l != null) {
                        l.longValue();
                    }
                }
                nLETrackSlot3.LJIIJJI();
                nLETrackSlot3.LIZIZ();
            }
        }
        RewindFetcher rewindFetcher = new RewindFetcher();
        ArrayList<NLETrack> arrayListLJJLIIIJL4 = nleModel.LJJLIIIJL();
        Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJL4, "getTracks(...)");
        Iterator<NLETrack> it11 = arrayListLJJLIIIJL4.iterator();
        RewindParams rewindParams = null;
        RewindParams rewindParams2 = null;
        while (it11.hasNext()) {
            NLETrack next4 = it11.next();
            Intrinsics.checkNotNull(next4);
            if (!TextUtils.isEmpty(C712020Rpd.LJIIIIZZ(next4))) {
                if (Intrinsics.areEqual(C712020Rpd.LJIIIIZZ(next4), "VIDEO")) {
                    Intrinsics.checkNotNullExpressionValue(next4.LJJLIIJ(), "getSortedSlots(...)");
                    if (!r0.isEmpty()) {
                        ArrayList<NLETrackSlot> arrayListLJJLIIJ3 = next4.LJJLIIJ();
                        Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIJ3, "getSortedSlots(...)");
                        String strLJ = NLESegmentVideo.dynamicCast((NLENode) ((NLETrackSlot) CollectionsKt___CollectionsKt.first((List) arrayListLJJLIIJ3)).LJJLIIIJILLIZJL()).getAVFile().LJ();
                        RewindParams.Type type = RewindParams.Type.VIDEO;
                        Intrinsics.checkNotNull(strLJ);
                        rewindParams2 = new RewindParams(type, strLJ);
                    } else {
                        rewindFetcher.LIZ("rewind video empty");
                    }
                }
                if (Intrinsics.areEqual(C712020Rpd.LJIIIIZZ(next4), "AUDIO")) {
                    Intrinsics.checkNotNullExpressionValue(next4.LJJLIIJ(), "getSortedSlots(...)");
                    if (!r0.isEmpty()) {
                        ArrayList<NLETrackSlot> arrayListLJJLIIJ4 = next4.LJJLIIJ();
                        Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIJ4, "getSortedSlots(...)");
                        String strLJ2 = NLESegmentAudio.dynamicCast((NLENode) ((NLETrackSlot) CollectionsKt___CollectionsKt.first((List) arrayListLJJLIIJ4)).LJJLIIIJILLIZJL()).getAVFile().LJ();
                        RewindParams.Type type2 = RewindParams.Type.AUDIO;
                        Intrinsics.checkNotNull(strLJ2);
                        rewindParams = new RewindParams(type2, strLJ2);
                    } else {
                        rewindFetcher.LIZ("rewind audio empty");
                    }
                }
            }
        }
        Pair pair = new Pair(rewindParams2, rewindParams);
        pair.getFirst();
        pair.getSecond();
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.effect.INLEEffectEditor
    public final void q5(float f, boolean z) {
        LLJILJIL().invoke(new EffectMusicVolumeUpdateOperation(f, z));
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.effect.INLEEffectEditor
    public final void l5(float f, C711630Rp0 filter) {
        Intrinsics.checkNotNullParameter(filter, "filter");
        LLJILJIL().invoke(new VolumeMultipleUpdateOperation(f, filter));
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.effect.INLEEffectEditor
    public final void o5(float f, String slotId) {
        Intrinsics.checkNotNullParameter(slotId, "slotId");
        LLJILJIL().invoke(new VolumeUpdateOperation(f, new C711630Rp0(new ALambdaS68S1000000_17(slotId, 7)), new AbstractC711660Rp3() { // from class: X.0Rp4
        }));
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.effect.INLEEffectEditor
    public final void p5(C712700Rqj c712700Rqj, NPPreset nPPreset) {
        if (VolumeAdjustmentOpt.LIZ()) {
            LLJILJIL().invoke(new GenericTemplateAddMusicOperation(c712700Rqj, nPPreset));
        }
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.effect.INLEEffectEditor
    public final void r5(long j, long j2, String uuid) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        C712040Rpf c712040Rpf = this.LIZJ.get(uuid);
        if (c712040Rpf != null) {
            c712040Rpf.LIZJ = j;
            c712040Rpf.LIZLLL = j2;
            LLJILJIL().invoke(new UpdateEffectOperation(c712040Rpf));
        }
    }
}
