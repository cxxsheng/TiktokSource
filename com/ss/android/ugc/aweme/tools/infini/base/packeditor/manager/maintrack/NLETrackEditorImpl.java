package com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.maintrack;

import X.C434050GtM;
import X.C503050JhM;
import X.C712020Rpd;
import X.C725400SQt;
import X.C760190Tl8;
import X.C766910Tvy;
import X.C766920Tvz;
import X.C766930Tw0;
import X.C766960Tw3;
import X.C766970Tw4;
import X.C766990Tw6;
import X.C767700TxF;
import X.InterfaceC716880RxT;
import X.InterfaceC732090Sgu;
import X.InterfaceC762350Toc;
import X.InterfaceC767070TwE;
import Y.AComparatorS70S0000000_17;
import android.content.Context;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.creationkit.jni.NPCalUtil;
import com.bytedance.ies.nle.editor_jni.NLEEditor;
import com.bytedance.ies.nle.editor_jni.NLELivePhotoType;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLENode;
import com.bytedance.ies.nle.editor_jni.NLEPlayerPreviewMode;
import com.bytedance.ies.nle.editor_jni.NLERenderSetting;
import com.bytedance.ies.nle.editor_jni.NLEResFillMode;
import com.bytedance.ies.nle.editor_jni.NLEResType;
import com.bytedance.ies.nle.editor_jni.NLEResizeAlgorithm;
import com.bytedance.ies.nle.editor_jni.NLESegmentMV;
import com.bytedance.ies.nle.editor_jni.NLESegmentVideo;
import com.bytedance.ies.nle.editor_jni.NLEStyCanvas;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.log.ToolsLogger;
import com.ss.android.ugc.aweme.tools.biz.render.RenderBuz;
import com.ss.android.ugc.aweme.tools.biz.render.RenderChangeFrom;
import com.ss.android.ugc.aweme.tools.biz.render.RenderOp;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.ab.BackupTrackDurationOperationSwitch;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.BaseOperation;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.maintrack.AddClipOperation;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.maintrack.BackGroundColorOperation;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.maintrack.ClipAnimatorOperation;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.maintrack.MoveClipOperation;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.maintrack.RefreshTrackPlayTimeOperation;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.maintrack.RemoveClipOperation;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.maintrack.ReplaceClipOperation;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.maintrack.ReplaceClipsOperation;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.maintrack.ResourceReplaceOperation;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.maintrack.SetTrackModeOperation;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.maintrack.TrackFetcher;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.maintrack.clip.ClipCommonOperation;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.maintrack.clip.ClipCropOperation;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.maintrack.clip.ClipEnableOperation;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.maintrack.clip.ClipGenericTemplateRecommendMaterialIdOperation;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.maintrack.clip.ClipLivePhotoUpdateOperation;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.maintrack.clip.ClipMirrorOperation;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.maintrack.clip.ClipPreMvpUpdateOperation;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.maintrack.clip.ClipReplaceMainSegmentOperation;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.maintrack.clip.ClipRotateOperation;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.maintrack.clip.ClipScaleOperation;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.maintrack.clip.ClipTransformAndScaleOperation;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.maintrack.clip.ClipTransformOperation;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.maintrack.clip.ClipTrimOperation;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.NLECanvasClip;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.NLECanvasTrack;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.decoration.INLEDecoration;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.decoration.canvas.CanvasBackgroundDecoration;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.decoration.canvas.ICanvasDecoration;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.decoration.clip.ClipCropDecoration;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.decoration.clip.ClipEnableDecoration;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.decoration.clip.ClipEndTransitionDecoration;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.decoration.clip.ClipGenericTemplateDecoration;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.decoration.clip.ClipLivePhotoDecoration;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.decoration.clip.ClipPreMvpDecoration;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.decoration.clip.ClipSpeedDecoration;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.decoration.clip.ClipTransformDecoration;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.decoration.clip.ClipTrimDecoration;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.decoration.clip.IClipDecoration;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.model.CanvasClip;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.model.ImageFillMode;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.model.ImageResizeAlgorithm;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.model.InfiniPreviewMode;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.model.InfiniTrackModel;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.model.LivePhotoRuntimeMode;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.model.MainTrackMode;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.model.PreviewFrameConfig;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.model.PreviewRenderInfo;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.model.TrackModel;
import io.reactivex.Observable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS902S0100000_18;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes11.dex */
public class NLETrackEditorImpl implements INLETrackEditor {
    public final NLEModel LIZ;
    public final C766990Tw6 LIZIZ;
    public Function1<? super BaseOperation, Unit> LIZJ;
    public TrackModel LIZLLL;
    public final TrackFetcher LJ;
    public final HashMap<String, InterfaceC732090Sgu> LJFF;
    public C766960Tw3 LJI;

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.maintrack.INLETrackEditor
    public final void LLD() {
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.maintrack.INLETrackEditor
    public final String LJJIIJ() {
        return this.LIZIZ.LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.maintrack.INLETrackEditor
    public final String LLILZ() {
        return LLJILLL().getTrack().getUUid();
    }

    public final Function1<BaseOperation, Unit> LLJILJILJ() {
        Function1 function1 = this.LIZJ;
        if (function1 != null) {
            return function1;
        }
        Intrinsics.throwUninitializedPropertyAccessException("handleOperation");
        return null;
    }

    public final TrackModel LLJILLL() {
        TrackModel trackModel = this.LIZLLL;
        if (trackModel != null) {
            return trackModel;
        }
        Intrinsics.throwUninitializedPropertyAccessException("myTrackModel");
        return null;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.maintrack.INLETrackEditor
    public final int getDuration() {
        return LLJILLL().getTrack().getDuration();
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.maintrack.INLETrackEditor
    public final InterfaceC762350Toc LJJIII() {
        if (this.LJI == null) {
            this.LJI = new C766960Tw3(LLJILLL(), LLJILJILJ());
        }
        C766960Tw3 c766960Tw3 = this.LJI;
        Intrinsics.checkNotNull(c766960Tw3);
        return c766960Tw3;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.maintrack.INLETrackEditor
    public final int getClipCount() {
        return LLJILLL().getTrack().mo982getClipList().size();
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.maintrack.INLETrackEditor
    public final float LJLLJ() {
        PreviewRenderInfo previewInfo = ((C766960Tw3) LJJIII()).getPreviewInfo();
        InterfaceC732090Sgu interfaceC732090SguLLII = LLII(0L);
        Pair<Integer, Integer> pairLJFF = interfaceC732090SguLLII.LJFF(false);
        return NPCalUtil.calAreaRatio(previewInfo.getRenderCanvasWidth(), previewInfo.getRenderCanvasHeight(), pairLJFF.getFirst().intValue(), pairLJFF.getSecond().intValue(), C767700TxF.LIZ(interfaceC732090SguLLII.LJIL(), interfaceC732090SguLLII.LJJJ()));
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.maintrack.INLETrackEditor
    public final List<InterfaceC732090Sgu> LLJ() {
        List<CanvasClip> listMo982getClipList = LLJILLL().getTrack().mo982getClipList();
        ArrayList arrayList = new ArrayList();
        for (CanvasClip canvasClip : listMo982getClipList) {
            if ((canvasClip instanceof NLECanvasClip) && canvasClip != null) {
                arrayList.add(canvasClip);
            }
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(LLJILJIL((NLECanvasClip) it.next()));
        }
        return arrayList2;
    }

    public final void LLJJI() {
        NLETrack next;
        ArrayList arrayList;
        Long lValueOf;
        Long lValueOf2;
        ClipTrimDecoration clipTrimDecorationLJJIJ;
        ClipTrimDecoration clipTrimDecorationLJJIJ2;
        ArrayList<NLETrackSlot> arrayListLJJLIIJ;
        LJJJJL(CollectionsKt__CollectionsKt.arrayListOf(ClipTrimDecoration.class));
        LLJILLL().getTrack().sortByTime();
        ArrayList<NLETrack> arrayListLJJLIIIJL = this.LIZ.LJJLIIIJL();
        Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJL, "getTracks(...)");
        Iterator<NLETrack> it = arrayListLJJLIIIJL.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                NLETrack nLETrack = next;
                Intrinsics.checkNotNull(nLETrack);
                if (C766930Tw0.LIZIZ(nLETrack, this.LIZIZ)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        NLETrack nLETrack2 = next;
        if (nLETrack2 != null && (arrayListLJJLIIJ = nLETrack2.LJJLIIJ()) != null) {
            arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayListLJJLIIJ, 10));
            Iterator<NLETrackSlot> it2 = arrayListLJJLIIJ.iterator();
            while (it2.hasNext()) {
                NLETrackSlot next2 = it2.next();
                long j = 1000;
                arrayList.add(TuplesKt.to(Long.valueOf(next2.LJIIJJI() / j), Long.valueOf(next2.LIZIZ() / j)));
            }
        } else {
            arrayList = null;
        }
        List<CanvasClip> listMo982getClipList = LLJILLL().getTrack().mo982getClipList();
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listMo982getClipList, 10));
        for (CanvasClip canvasClip : listMo982getClipList) {
            InterfaceC732090Sgu interfaceC732090SguLJJLIIJ = LJJLIIJ(canvasClip.getUuid());
            if (interfaceC732090SguLJJLIIJ != null && (clipTrimDecorationLJJIJ2 = interfaceC732090SguLJJLIIJ.LJJIJ()) != null) {
                lValueOf = Long.valueOf(clipTrimDecorationLJJIJ2.getStartTimeInTrack());
            } else {
                lValueOf = null;
            }
            InterfaceC732090Sgu interfaceC732090SguLJJLIIJ2 = LJJLIIJ(canvasClip.getUuid());
            if (interfaceC732090SguLJJLIIJ2 != null && (clipTrimDecorationLJJIJ = interfaceC732090SguLJJLIIJ2.LJJIJ()) != null) {
                lValueOf2 = Long.valueOf(clipTrimDecorationLJJIJ.getEndTimeInTrack());
            } else {
                lValueOf2 = null;
            }
            arrayList2.add(TuplesKt.to(lValueOf, lValueOf2));
        }
        if (((Boolean) BackupTrackDurationOperationSwitch.LIZ.getValue()).booleanValue()) {
            LLJILJILJ().invoke(new RefreshTrackPlayTimeOperation(getDuration()));
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("refreshTime: \n NLE : ");
        sb.append(arrayList);
        sb.append("\n Main: ");
        sb.append(arrayList2);
        LLJJ(StringBuilderCache.release(sb));
    }

    public final void LLJJ(String debug) {
        Intrinsics.checkNotNullParameter(debug, "debug");
        C725400SQt.LIZ(this, debug);
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.maintrack.INLETrackEditor
    public final void LLF(MainTrackMode mode) {
        Intrinsics.checkNotNullParameter(mode, "mode");
        LLJILJILJ().invoke(new SetTrackModeOperation(mode, LLJILLL()));
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.maintrack.INLETrackEditor
    public final void LJJJJL(List<? extends Class<? extends INLEDecoration>> decorations) {
        Intrinsics.checkNotNullParameter(decorations, "decorations");
        Iterator it = ((ArrayList) LLJ()).iterator();
        while (it.hasNext()) {
            ((InterfaceC732090Sgu) it.next()).LJJIJLIJ(this.LIZ, decorations);
        }
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.maintrack.INLETrackEditor
    public final InterfaceC732090Sgu LJJLIIJ(String clipId) {
        Object next;
        NLECanvasClip nLECanvasClip;
        Intrinsics.checkNotNullParameter(clipId, "clipId");
        Iterator<T> it = LLJILLL().getTrack().mo982getClipList().iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(((CanvasClip) next).getUuid(), clipId)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        if (!(next instanceof NLECanvasClip) || (nLECanvasClip = (NLECanvasClip) next) == null) {
            return null;
        }
        return LLJILJIL(nLECanvasClip);
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.maintrack.INLETrackEditor
    public final void LJLIIIL(int i) {
        if (i >= getClipCount()) {
            return;
        }
        LJIILL(LLJILLL().getTrack().mo982getClipList().get(i).getUuid());
    }

    public final InterfaceC732090Sgu LLJILJIL(final NLECanvasClip nLECanvasClip) {
        InterfaceC732090Sgu interfaceC732090Sgu = this.LJFF.get(nLECanvasClip.getUuid());
        if (interfaceC732090Sgu == null) {
            final TrackModel trackModelLLJILLL = LLJILLL();
            final Function1<BaseOperation, Unit> function1LLJILJILJ = LLJILJILJ();
            final NLETrackEditorImpl$getClipEditor$1 nLETrackEditorImpl$getClipEditor$1 = new NLETrackEditorImpl$getClipEditor$1(this);
            InterfaceC732090Sgu interfaceC732090Sgu2 = new InterfaceC732090Sgu(trackModelLLJILLL, nLECanvasClip, function1LLJILJILJ, nLETrackEditorImpl$getClipEditor$1) { // from class: X.0Tvx
                public final TrackModel LIZ;
                public NLECanvasClip LIZIZ;
                public final Function1<BaseOperation, Unit> LIZJ;
                public final Function0<Unit> LIZLLL;

                @Override // X.InterfaceC732090Sgu
                public final String LJ() {
                    return this.LIZIZ.getOriginAudioBusinessId();
                }

                @Override // X.InterfaceC732090Sgu
                public final Map<String, INLEDecoration> LJIIL() {
                    return this.LIZIZ.getDecorationMap();
                }

                @Override // X.InterfaceC732090Sgu
                public final float LJIJ() {
                    return this.LIZIZ.getVolume();
                }

                @Override // X.InterfaceC732090Sgu
                public final String LJIJJ() {
                    return this.LIZIZ.getOriginalPath();
                }

                @Override // X.InterfaceC732090Sgu
                public final String LJJIJIIJI() {
                    return this.LIZIZ.getUuid();
                }

                @Override // X.InterfaceC732090Sgu
                public final String LJJIJIL() {
                    return this.LIZIZ.getBusinessId();
                }

                @Override // X.InterfaceC732090Sgu
                public final long LJJIL() {
                    return this.LIZIZ.getDuration();
                }

                @Override // X.InterfaceC732090Sgu
                public final ClipGenericTemplateDecoration LJIILIIL() {
                    return (ClipGenericTemplateDecoration) this.LIZIZ.getDecoration(ClipGenericTemplateDecoration.class);
                }

                @Override // X.InterfaceC732090Sgu
                public final long getPlayDuration() {
                    return LJJIJ().getTrimDuration();
                }

                @Override // X.InterfaceC732090Sgu
                public final ClipPreMvpDecoration LJII() {
                    ClipPreMvpDecoration clipPreMvpDecoration = (ClipPreMvpDecoration) this.LIZIZ.getDecoration(ClipPreMvpDecoration.class);
                    if (clipPreMvpDecoration == null) {
                        return new ClipPreMvpDecoration(0L, 0L, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, false);
                    }
                    return clipPreMvpDecoration;
                }

                @Override // X.InterfaceC732090Sgu
                public final CanvasBackgroundDecoration LJIIJ() {
                    CanvasBackgroundDecoration canvasBackgroundDecoration = (CanvasBackgroundDecoration) this.LIZIZ.getDecoration(CanvasBackgroundDecoration.class);
                    if (canvasBackgroundDecoration == null) {
                        return new CanvasBackgroundDecoration(0);
                    }
                    return canvasBackgroundDecoration;
                }

                @Override // X.InterfaceC732090Sgu
                public final ClipEndTransitionDecoration LJIILL() {
                    ClipEndTransitionDecoration clipEndTransitionDecoration = (ClipEndTransitionDecoration) this.LIZIZ.getDecoration(ClipEndTransitionDecoration.class);
                    if (clipEndTransitionDecoration == null) {
                        return new ClipEndTransitionDecoration(0L, false, null);
                    }
                    return clipEndTransitionDecoration;
                }

                @Override // X.InterfaceC732090Sgu
                public final ClipSpeedDecoration LJIILLIIL() {
                    ClipSpeedDecoration clipSpeedDecoration = (ClipSpeedDecoration) this.LIZIZ.getDecoration(ClipSpeedDecoration.class);
                    if (clipSpeedDecoration == null) {
                        return new ClipSpeedDecoration(1.0f);
                    }
                    return clipSpeedDecoration;
                }

                @Override // X.InterfaceC732090Sgu
                public final ClipTransformDecoration LJIL() {
                    ClipTransformDecoration clipTransformDecoration = (ClipTransformDecoration) this.LIZIZ.getDecoration(ClipTransformDecoration.class);
                    if (clipTransformDecoration == null) {
                        return new ClipTransformDecoration(0.0f, 0.0f, 1.0f, 1.0f, false, false, 0.0f, 0.0f);
                    }
                    return clipTransformDecoration;
                }

                @Override // X.InterfaceC732090Sgu
                public final boolean getEnable() {
                    ClipEnableDecoration clipEnableDecoration = (ClipEnableDecoration) this.LIZIZ.getDecoration(ClipEnableDecoration.class);
                    if (clipEnableDecoration != null) {
                        return clipEnableDecoration.getEnableValue();
                    }
                    return true;
                }

                @Override // X.InterfaceC732090Sgu
                public final Pair<String, Integer> getResourceInfo() {
                    return TuplesKt.to(this.LIZIZ.getResourcePath(), Integer.valueOf(this.LIZIZ.getResourceType()));
                }

                @Override // X.InterfaceC732090Sgu
                public final void LIZIZ() {
                    this.LIZJ.invoke(new ClipMirrorOperation(this.LIZIZ, this.LIZ, LJIL().isMirrorX(), !LJIL().isMirrorY()));
                }

                @Override // X.InterfaceC732090Sgu
                public final ClipTrimDecoration LJJIJ() {
                    ClipTrimDecoration clipTrimDecoration = (ClipTrimDecoration) this.LIZIZ.getDecoration(ClipTrimDecoration.class);
                    if (clipTrimDecoration == null) {
                        return new ClipTrimDecoration(1.0f, 0L, this.LIZIZ.getDuration(), 0L, (long) ((r7 - 0) / 1.0f), "getTrimDecoration");
                    }
                    return clipTrimDecoration;
                }

                @Override // X.InterfaceC732090Sgu
                public final ClipCropDecoration LJJJ() {
                    ClipCropDecoration clipCropDecoration = (ClipCropDecoration) this.LIZIZ.getDecoration(ClipCropDecoration.class);
                    if (clipCropDecoration == null) {
                        return new ClipCropDecoration(TuplesKt.to(Float.valueOf(0.0f), Float.valueOf(0.0f)), TuplesKt.to(Float.valueOf(1.0f), Float.valueOf(1.0f)));
                    }
                    return clipCropDecoration;
                }

                @Override // X.InterfaceC732090Sgu
                public final void LLLFZ() {
                    this.LIZJ.invoke(new ClipMirrorOperation(this.LIZIZ, this.LIZ, !LJIL().isMirrorX(), LJIL().isMirrorY()));
                }

                @Override // X.InterfaceC732090Sgu
                public final float[] LJIIZILJ() {
                    boolean z;
                    ClipPreMvpDecoration clipPreMvpDecoration = (ClipPreMvpDecoration) this.LIZIZ.getDecoration(ClipPreMvpDecoration.class);
                    if (clipPreMvpDecoration == null) {
                        return new float[]{0.5f, 0.5f, 0.5f, 0.5f};
                    }
                    if (this.LIZIZ.getResourceWidth() < this.LIZIZ.getResourceHeight()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    float[] fArrLJJIFFI = LJJIFFI();
                    try {
                        if (z) {
                            float pipRelativeHeight = ((clipPreMvpDecoration.getPipRelativeHeight() * (r6 / (r7 / clipPreMvpDecoration.getPipWidth()))) / clipPreMvpDecoration.getPipHeight()) * clipPreMvpDecoration.getPipResourceScale();
                            float f = 2;
                            float fAbs = (Math.abs(fArrLJJIFFI[0] - fArrLJJIFFI[2]) * clipPreMvpDecoration.getPipResourceScale()) / f;
                            float f2 = pipRelativeHeight / f;
                            return new float[]{clipPreMvpDecoration.getPipResourceTransX() - fAbs, clipPreMvpDecoration.getPipResourceTransY() + f2, clipPreMvpDecoration.getPipResourceTransX() + fAbs, clipPreMvpDecoration.getPipResourceTransY() - f2};
                        }
                        float f3 = 2;
                        float pipRelativeWidth = ((clipPreMvpDecoration.getPipRelativeWidth() * ((r7 / (r6 / clipPreMvpDecoration.getPipHeight())) / clipPreMvpDecoration.getPipWidth())) * clipPreMvpDecoration.getPipResourceScale()) / f3;
                        float fAbs2 = (Math.abs(fArrLJJIFFI[1] - fArrLJJIFFI[3]) * clipPreMvpDecoration.getPipResourceScale()) / f3;
                        return new float[]{clipPreMvpDecoration.getPipResourceTransX() - pipRelativeWidth, clipPreMvpDecoration.getPipResourceTransY() + fAbs2, clipPreMvpDecoration.getPipResourceTransX() + pipRelativeWidth, clipPreMvpDecoration.getPipResourceTransY() - fAbs2};
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.ba.pac.man.mai10.nle6", "gcli1pre1mvpbou1box", "java/lang/Exception", ProfileManager.VERSION);
                        return new float[]{0.5f, 0.5f, 0.5f, 0.5f};
                    }
                }

                @Override // X.InterfaceC732090Sgu
                public final float[] LJJIFFI() {
                    ClipPreMvpDecoration clipPreMvpDecoration = (ClipPreMvpDecoration) this.LIZIZ.getDecoration(ClipPreMvpDecoration.class);
                    if (clipPreMvpDecoration == null) {
                        return new float[]{0.5f, 0.5f, 0.5f, 0.5f};
                    }
                    ClipTransformDecoration clipTransformDecoration = (ClipTransformDecoration) this.LIZIZ.getDecoration(ClipTransformDecoration.class);
                    if (clipTransformDecoration == null) {
                        return new float[]{0.5f, 0.5f, 0.5f, 0.5f};
                    }
                    float pipRelativeHeight = clipPreMvpDecoration.getPipRelativeHeight();
                    float f = 2;
                    float pipRelativeWidth = clipPreMvpDecoration.getPipRelativeWidth() / f;
                    float f2 = pipRelativeHeight / f;
                    return new float[]{C713950Rsk.LIZJ(clipTransformDecoration.getTransX() * 2.0f) - pipRelativeWidth, C713950Rsk.LIZLLL(-(clipTransformDecoration.getTransY() * 2.0f)) + f2, C713950Rsk.LIZJ(clipTransformDecoration.getTransX() * 2.0f) + pipRelativeWidth, C713950Rsk.LIZLLL(-(clipTransformDecoration.getTransY() * 2.0f)) - f2};
                }

                @Override // X.InterfaceC732090Sgu
                public final void setEnable(boolean z) {
                    this.LIZJ.invoke(new ClipEnableOperation(this.LIZIZ, this.LIZ, z));
                }

                @Override // X.InterfaceC732090Sgu
                public final void LJIJJLI(String newResource) {
                    Intrinsics.checkNotNullParameter(newResource, "newResource");
                    if (newResource.length() == 0) {
                        return;
                    }
                    this.LIZJ.invoke(new ClipReplaceMainSegmentOperation(this.LIZIZ, this.LIZ, newResource));
                }

                @Override // X.InterfaceC732090Sgu
                public final void LJJIIZ(IClipDecoration clipDecoration) {
                    Intrinsics.checkNotNullParameter(clipDecoration, "clipDecoration");
                    this.LIZJ.invoke(new ClipCommonOperation(clipDecoration, this.LIZIZ, this.LIZ));
                }

                @Override // X.InterfaceC732090Sgu
                public final void LJJIJL(float f) {
                    this.LIZJ.invoke(new ClipScaleOperation(this.LIZIZ, this.LIZ, Float.valueOf(f), null));
                }

                @Override // X.InterfaceC732090Sgu
                public final Pair<Integer, Integer> LJFF(boolean z) {
                    boolean z2;
                    float croppedHeightRatio;
                    float croppedWidthRatio;
                    if (z) {
                        ClipCropDecoration clipCropDecoration = (ClipCropDecoration) this.LIZIZ.getDecoration(ClipCropDecoration.class);
                        ClipTransformDecoration clipTransformDecoration = (ClipTransformDecoration) this.LIZIZ.getDecoration(ClipTransformDecoration.class);
                        if (clipTransformDecoration != null) {
                            float functionRotation = (clipTransformDecoration.getFunctionRotation() + 360.0f) % 360.0f;
                            if (functionRotation == 270.0f) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            float croppedWidthRatio2 = 1.0f;
                            if (!z2 && functionRotation != 90.0f) {
                                try {
                                    float resourceWidth = this.LIZIZ.getResourceWidth();
                                    if (clipCropDecoration != null) {
                                        croppedWidthRatio = clipCropDecoration.getCroppedWidthRatio();
                                    } else {
                                        croppedWidthRatio = 1.0f;
                                    }
                                    Integer numValueOf = Integer.valueOf(MathKt__MathJVMKt.roundToInt(resourceWidth * croppedWidthRatio));
                                    float resourceHeight = this.LIZIZ.getResourceHeight();
                                    if (clipCropDecoration != null) {
                                        croppedWidthRatio2 = clipCropDecoration.getCroppedHeightRatio();
                                    }
                                    return TuplesKt.to(numValueOf, Integer.valueOf(MathKt__MathJVMKt.roundToInt(resourceHeight * croppedWidthRatio2)));
                                } catch (Throwable th) {
                                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.inf.ba.pac.man.mai10.nle6", "gres2si", "java/lang/Throwable", ProfileManager.VERSION);
                                    ToolsLogger.LIZ.LJIIIZ(C761940Tnx.LIZIZ, th);
                                    return TuplesKt.to(Integer.valueOf(this.LIZIZ.getResourceWidth()), Integer.valueOf(this.LIZIZ.getResourceHeight()));
                                }
                            }
                            try {
                                float resourceHeight2 = this.LIZIZ.getResourceHeight();
                                if (clipCropDecoration != null) {
                                    croppedHeightRatio = clipCropDecoration.getCroppedHeightRatio();
                                } else {
                                    croppedHeightRatio = 1.0f;
                                }
                                Integer numValueOf2 = Integer.valueOf(MathKt__MathJVMKt.roundToInt(resourceHeight2 * croppedHeightRatio));
                                float resourceWidth2 = this.LIZIZ.getResourceWidth();
                                if (clipCropDecoration != null) {
                                    croppedWidthRatio2 = clipCropDecoration.getCroppedWidthRatio();
                                }
                                return TuplesKt.to(numValueOf2, Integer.valueOf(MathKt__MathJVMKt.roundToInt(resourceWidth2 * croppedWidthRatio2)));
                            } catch (Throwable th2) {
                                CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.t.inf.ba.pac.man.mai10.nle6", "gres2si", "java/lang/Throwable", ProfileManager.VERSION);
                                ToolsLogger.LIZ.LJIIIZ(C761940Tnx.LIZIZ, th2);
                                return TuplesKt.to(Integer.valueOf(this.LIZIZ.getResourceHeight()), Integer.valueOf(this.LIZIZ.getResourceWidth()));
                            }
                        }
                    }
                    return TuplesKt.to(Integer.valueOf(this.LIZIZ.getResourceWidth()), Integer.valueOf(this.LIZIZ.getResourceHeight()));
                }

                @Override // X.InterfaceC732090Sgu
                public final void LIZJ(float f, float f2) {
                    this.LIZJ.invoke(new ClipTransformOperation(this.LIZIZ, this.LIZ, f, f2));
                }

                @Override // X.InterfaceC732090Sgu
                public final void LIZLLL(boolean z, boolean z2) {
                    this.LIZJ.invoke(new ClipMirrorOperation(this.LIZIZ, this.LIZ, z, z2));
                }

                @Override // X.InterfaceC732090Sgu
                public final void LJI(String str, String str2) {
                    this.LIZJ.invoke(new ClipAnimatorOperation(this.LIZIZ, this.LIZ, str, str2));
                }

                @Override // X.InterfaceC732090Sgu
                public final void LJJ(int i, Integer num) {
                    this.LIZJ.invoke(new BackGroundColorOperation(this.LIZIZ, this.LIZ, i, num));
                }

                @Override // X.InterfaceC732090Sgu
                public final void LJJIII(NLELivePhotoType nLELivePhotoType, String str) {
                    this.LIZJ.invoke(new ClipLivePhotoUpdateOperation(this.LIZIZ, this.LIZ, nLELivePhotoType, str));
                }

                @Override // X.InterfaceC732090Sgu
                public final void LIZ(float f, float f2) {
                    this.LIZJ.invoke(new ClipScaleOperation(this.LIZIZ, this.LIZ, Float.valueOf(f), Float.valueOf(f2)));
                }

                @Override // X.InterfaceC732090Sgu
                public final void LJIIIIZZ(Pair<Float, Float> leftTopPoint, Pair<Float, Float> rightBottomPoint) {
                    Intrinsics.checkNotNullParameter(leftTopPoint, "leftTopPoint");
                    Intrinsics.checkNotNullParameter(rightBottomPoint, "rightBottomPoint");
                    this.LIZJ.invoke(new ClipCropOperation(this.LIZIZ, this.LIZ, leftTopPoint, rightBottomPoint));
                }

                @Override // X.InterfaceC732090Sgu
                public final void LJJI(String resourcePath, RenderBuz buz) {
                    Intrinsics.checkNotNullParameter(resourcePath, "resourcePath");
                    Intrinsics.checkNotNullParameter(buz, "buz");
                    if (resourcePath.length() == 0) {
                        return;
                    }
                    this.LIZIZ = this.LIZIZ.newClipCopy(resourcePath);
                    this.LIZJ.invoke(new ResourceReplaceOperation(this.LIZ, this.LIZIZ, buz));
                }

                @Override // X.InterfaceC732090Sgu
                public final void LJJIIJZLJL(float f, Float f2) {
                    if (f2 != null) {
                        float fFloatValue = f2.floatValue();
                        if (fFloatValue != 0.0f && fFloatValue != 90.0f && fFloatValue != 180.0f && fFloatValue != 270.0f) {
                            throw new IllegalArgumentException("functionRotation top 0f left 90f bottom180f right270f");
                        }
                    }
                    this.LIZJ.invoke(new ClipRotateOperation(this.LIZIZ, this.LIZ, f, f2));
                }

                @Override // X.InterfaceC732090Sgu
                public final void LJJIJIIJIL(long j, String from) {
                    Intrinsics.checkNotNullParameter(from, "from");
                    this.LIZJ.invoke(new ClipTrimOperation(this.LIZIZ, this.LIZ, 1.0f, 0L, j, 0L, (long) ((j - 0) / 1.0f), from));
                }

                @Override // X.InterfaceC732090Sgu
                public final void LJIJI(String recommendMaterialId, String from) {
                    Intrinsics.checkNotNullParameter(recommendMaterialId, "recommendMaterialId");
                    Intrinsics.checkNotNullParameter(from, "from");
                    ToolsLogger toolsLogger = ToolsLogger.LIZ;
                    C1098190eZi c1098190eZi = C1098190eZi.LIZIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("GenericTemplateRepo setGenericTemplateRecommendMaterialId ");
                    sb.append(this.LIZIZ.getUuid());
                    sb.append(" bind ");
                    sb.append(recommendMaterialId);
                    sb.append(" from:");
                    sb.append(from);
                    toolsLogger.LIZ(c1098190eZi, StringBuilderCache.release(sb));
                    this.LIZJ.invoke(new ClipGenericTemplateRecommendMaterialIdOperation(this.LIZIZ, this.LIZ, recommendMaterialId));
                }

                @Override // X.InterfaceC732090Sgu
                public final void LJJIIJ(NLEModel nleModel, float f) {
                    NLETrack next;
                    NLETrackSlot nLETrackSlotLJJJJZ;
                    ClipTransformDecoration clipTransformDecoration;
                    ClipTransformDecoration clipTransformDecorationCopy;
                    Intrinsics.checkNotNullParameter(nleModel, "nleModel");
                    ArrayList<NLETrack> arrayListLJJLIIIJL = nleModel.LJJLIIIJL();
                    Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJL, "getTracks(...)");
                    Iterator<NLETrack> it = arrayListLJJLIIIJL.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            next = it.next();
                            NLETrack nLETrack = next;
                            Intrinsics.checkNotNull(nLETrack);
                            if (C766980Tw5.LIZ(nLETrack, this.LIZ)) {
                                break;
                            }
                        } else {
                            next = null;
                            break;
                        }
                    }
                    NLETrack nLETrack2 = next;
                    if (nLETrack2 != null && (nLETrackSlotLJJJJZ = nLETrack2.LJJJJZ(this.LIZIZ.getUuid())) != null && (clipTransformDecoration = (ClipTransformDecoration) this.LIZIZ.getDecoration(ClipTransformDecoration.class)) != null && (clipTransformDecorationCopy = clipTransformDecoration.copy(clipTransformDecoration.transX, clipTransformDecoration.transY, clipTransformDecoration.scale, clipTransformDecoration.fitScale, clipTransformDecoration.isMirrorX, clipTransformDecoration.isMirrorY, 0.0f, f)) != null) {
                        clipTransformDecorationCopy.applyToClip(nLETrackSlotLJJJJZ);
                    }
                }

                @Override // X.InterfaceC732090Sgu
                public final void LJJIJLIJ(NLEModel nleModel, List<? extends Class<? extends INLEDecoration>> decorations) {
                    NLETrack next;
                    NLETrackSlot nLETrackSlotLJJJJZ;
                    NLETrack nLETrack;
                    Intrinsics.checkNotNullParameter(nleModel, "nleModel");
                    Intrinsics.checkNotNullParameter(decorations, "decorations");
                    ArrayList<NLETrack> arrayListLJJLIIIJL = nleModel.LJJLIIIJL();
                    Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJL, "getTracks(...)");
                    Iterator<NLETrack> it = arrayListLJJLIIIJL.iterator();
                    do {
                        next = null;
                        if (!it.hasNext()) {
                            break;
                        }
                        next = it.next();
                        nLETrack = next;
                        Intrinsics.checkNotNull(nLETrack);
                    } while (!C766980Tw5.LIZ(nLETrack, this.LIZ));
                    NLETrack nLETrack2 = next;
                    if (nLETrack2 != null && (nLETrackSlotLJJJJZ = nLETrack2.LJJJJZ(this.LIZIZ.getUuid())) != null) {
                        for (Class<? extends INLEDecoration> cls : decorations) {
                            if (Intrinsics.areEqual(cls, ClipTrimDecoration.class)) {
                                ClipTrimDecoration clipTrimDecorationLIZIZ = C714600Rtn.LIZIZ(nLETrackSlotLJJJJZ);
                                NLECanvasClip nLECanvasClip2 = this.LIZIZ;
                                if (clipTrimDecorationLIZIZ.getResourceEndTime() == 0) {
                                    clipTrimDecorationLIZIZ = new ClipTrimDecoration(clipTrimDecorationLIZIZ.getSpeedInTrack(), clipTrimDecorationLIZIZ.getResourceStartTime(), this.LIZIZ.getDuration(), clipTrimDecorationLIZIZ.getStartTimeInTrack(), clipTrimDecorationLIZIZ.getEndTimeInTrack(), "refreshDecoration");
                                }
                                nLECanvasClip2.addDecoration(clipTrimDecorationLIZIZ);
                            } else if (Intrinsics.areEqual(cls, ClipTransformDecoration.class)) {
                                this.LIZIZ.addDecoration(C717010Rxg.LIZIZ(nLETrackSlotLJJJJZ));
                            } else if (Intrinsics.areEqual(cls, ClipCropDecoration.class)) {
                                NLECanvasClip nLECanvasClip3 = this.LIZIZ;
                                ClipCropDecoration clipCropDecorationLIZIZ = C730310Se2.LIZIZ(nLETrackSlotLJJJJZ);
                                if (clipCropDecorationLIZIZ == null) {
                                    clipCropDecorationLIZIZ = new ClipCropDecoration(TuplesKt.to(Float.valueOf(0.0f), Float.valueOf(0.0f)), TuplesKt.to(Float.valueOf(1.0f), Float.valueOf(1.0f)));
                                }
                                nLECanvasClip3.addDecoration(clipCropDecorationLIZIZ);
                            } else if (Intrinsics.areEqual(cls, ClipEndTransitionDecoration.class)) {
                                ClipEndTransitionDecoration clipEndTransitionDecorationLIZIZ = C716980Rxd.LIZIZ(nLETrackSlotLJJJJZ);
                                if (clipEndTransitionDecorationLIZIZ != null) {
                                    this.LIZIZ.addDecoration(clipEndTransitionDecorationLIZIZ);
                                }
                            } else if (Intrinsics.areEqual(cls, ClipGenericTemplateDecoration.class)) {
                                ClipGenericTemplateDecoration clipGenericTemplateDecorationLIZIZ = C717000Rxf.LIZIZ(nLETrackSlotLJJJJZ);
                                if (clipGenericTemplateDecorationLIZIZ != null) {
                                    this.LIZIZ.addDecoration(clipGenericTemplateDecorationLIZIZ);
                                }
                            } else if (Intrinsics.areEqual(cls, ClipPreMvpDecoration.class)) {
                                this.LIZIZ.addDecoration(C714030Rss.LIZIZ(nLETrackSlotLJJJJZ));
                            } else if (Intrinsics.areEqual(cls, ClipSpeedDecoration.class)) {
                                this.LIZIZ.addDecoration(new ClipSpeedDecoration(NLESegmentVideo.dynamicCast((NLENode) nLETrackSlotLJJJJZ.LJJLIIIJILLIZJL()).getAbsSpeed()));
                            } else if (Intrinsics.areEqual(cls, ClipLivePhotoDecoration.class)) {
                                this.LIZIZ.addDecoration(new ClipLivePhotoDecoration(nLETrackSlotLJJJJZ.LJJLIIIJ(), nLETrackSlotLJJJJZ.LJJLIIIIJ()));
                            } else if (Intrinsics.areEqual(cls, ClipEnableDecoration.class)) {
                                this.LIZIZ.addDecoration(new ClipEnableDecoration(nLETrackSlotLJJJJZ.getEnable()));
                            } else {
                                throw new IllegalArgumentException("not yet impl for this INLEDecoration");
                            }
                        }
                    }
                }

                @Override // X.InterfaceC732090Sgu
                public final void LJJII(NLEModel nleModel, Pair<Float, Float> leftTopPoint, Pair<Float, Float> rightBottomPoint) {
                    NLETrack next;
                    NLETrackSlot nLETrackSlotLJJJJZ;
                    Intrinsics.checkNotNullParameter(nleModel, "nleModel");
                    Intrinsics.checkNotNullParameter(leftTopPoint, "leftTopPoint");
                    Intrinsics.checkNotNullParameter(rightBottomPoint, "rightBottomPoint");
                    ArrayList<NLETrack> arrayListLJJLIIIJL = nleModel.LJJLIIIJL();
                    Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJL, "getTracks(...)");
                    Iterator<NLETrack> it = arrayListLJJLIIIJL.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            next = it.next();
                            NLETrack nLETrack = next;
                            Intrinsics.checkNotNull(nLETrack);
                            if (C766980Tw5.LIZ(nLETrack, this.LIZ)) {
                                break;
                            }
                        } else {
                            next = null;
                            break;
                        }
                    }
                    NLETrack nLETrack2 = next;
                    if (nLETrack2 != null && (nLETrackSlotLJJJJZ = nLETrack2.LJJJJZ(this.LIZIZ.getUuid())) != null) {
                        new ClipCropDecoration(leftTopPoint, rightBottomPoint).applyToClip(nLETrackSlotLJJJJZ);
                    }
                }

                @Override // X.InterfaceC732090Sgu
                public final void LJJIIZI(NLEModel nleModel, float f, float f2) {
                    NLETrack next;
                    NLETrackSlot nLETrackSlotLJJJJZ;
                    ClipTransformDecoration clipTransformDecoration;
                    ClipTransformDecoration clipTransformDecorationCopy;
                    Intrinsics.checkNotNullParameter(nleModel, "nleModel");
                    ArrayList<NLETrack> arrayListLJJLIIIJL = nleModel.LJJLIIIJL();
                    Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJL, "getTracks(...)");
                    Iterator<NLETrack> it = arrayListLJJLIIIJL.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            next = it.next();
                            NLETrack nLETrack = next;
                            Intrinsics.checkNotNull(nLETrack);
                            if (C766980Tw5.LIZ(nLETrack, this.LIZ)) {
                                break;
                            }
                        } else {
                            next = null;
                            break;
                        }
                    }
                    NLETrack nLETrack2 = next;
                    if (nLETrack2 != null && (nLETrackSlotLJJJJZ = nLETrack2.LJJJJZ(this.LIZIZ.getUuid())) != null && (clipTransformDecoration = (ClipTransformDecoration) this.LIZIZ.getDecoration(ClipTransformDecoration.class)) != null && (clipTransformDecorationCopy = clipTransformDecoration.copy(clipTransformDecoration.transX, clipTransformDecoration.transY, f, f2, clipTransformDecoration.isMirrorX, clipTransformDecoration.isMirrorY, clipTransformDecoration.rotation, clipTransformDecoration.functionRotation)) != null) {
                        clipTransformDecorationCopy.applyToClip(nLETrackSlotLJJJJZ);
                    }
                }

                @Override // X.InterfaceC732090Sgu
                public final void LJJIZ(NLEModel nleModel, boolean z, boolean z2) {
                    NLETrack next;
                    NLETrackSlot nLETrackSlotLJJJJZ;
                    ClipTransformDecoration clipTransformDecoration;
                    ClipTransformDecoration clipTransformDecorationCopy;
                    Intrinsics.checkNotNullParameter(nleModel, "nleModel");
                    ArrayList<NLETrack> arrayListLJJLIIIJL = nleModel.LJJLIIIJL();
                    Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJL, "getTracks(...)");
                    Iterator<NLETrack> it = arrayListLJJLIIIJL.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            next = it.next();
                            NLETrack nLETrack = next;
                            Intrinsics.checkNotNull(nLETrack);
                            if (C766980Tw5.LIZ(nLETrack, this.LIZ)) {
                                break;
                            }
                        } else {
                            next = null;
                            break;
                        }
                    }
                    NLETrack nLETrack2 = next;
                    if (nLETrack2 != null && (nLETrackSlotLJJJJZ = nLETrack2.LJJJJZ(this.LIZIZ.getUuid())) != null && (clipTransformDecoration = (ClipTransformDecoration) this.LIZIZ.getDecoration(ClipTransformDecoration.class)) != null && (clipTransformDecorationCopy = clipTransformDecoration.copy(clipTransformDecoration.transX, clipTransformDecoration.transY, clipTransformDecoration.scale, clipTransformDecoration.fitScale, z, z2, clipTransformDecoration.rotation, clipTransformDecoration.functionRotation)) != null) {
                        clipTransformDecorationCopy.applyToClip(nLETrackSlotLJJJJZ);
                    }
                }

                /* JADX WARN: Multi-variable type inference failed */
                {
                    Intrinsics.checkNotNullParameter(trackModelLLJILLL, "myTrackModel");
                    Intrinsics.checkNotNullParameter(nLECanvasClip, "clip");
                    Intrinsics.checkNotNullParameter(function1LLJILJILJ, "handleOperation");
                    Intrinsics.checkNotNullParameter(nLETrackEditorImpl$getClipEditor$1, "refreshTrackTime");
                    this.LIZ = trackModelLLJILLL;
                    this.LIZIZ = nLECanvasClip;
                    this.LIZJ = function1LLJILJILJ;
                    this.LIZLLL = nLETrackEditorImpl$getClipEditor$1;
                }

                @Override // X.InterfaceC732090Sgu
                public final void LJIIIZ(float f, float f2, float f3, float f4) {
                    this.LIZJ.invoke(new ClipPreMvpUpdateOperation(this.LIZIZ, this.LIZ, f, f2, f3, f4));
                }

                @Override // X.InterfaceC732090Sgu
                public final void LJIILJJIL(float f, float f2, float f3, float f4, float f5) {
                    this.LIZJ.invoke(new ClipTransformAndScaleOperation(this.LIZIZ, this.LIZ, f, f2, f3, f4, f5));
                }

                @Override // X.InterfaceC732090Sgu
                public final void LJIIJJI(float f, long j, long j2, long j3, long j4, String from) {
                    Intrinsics.checkNotNullParameter(from, "from");
                    this.LIZJ.invoke(new ClipTrimOperation(this.LIZIZ, this.LIZ, f, j, j2, j3, j4, from));
                    this.LIZLLL.invoke();
                }
            };
            this.LJFF.put(nLECanvasClip.getUuid(), interfaceC732090Sgu2);
            return interfaceC732090Sgu2;
        }
        return interfaceC732090Sgu;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.maintrack.INLETrackEditor
    public final void LJIILL(String clipId) {
        Object next;
        Intrinsics.checkNotNullParameter(clipId, "clipId");
        Iterator<T> it = LLJILLL().getTrack().mo982getClipList().iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(((CanvasClip) next).getUuid(), clipId)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        CanvasClip canvasClip = (CanvasClip) next;
        if (canvasClip != null) {
            LLJILJILJ().invoke(new RemoveClipOperation(LLJILLL(), canvasClip));
            this.LJFF.remove(canvasClip.getUuid());
        }
        LLJJI();
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.maintrack.INLETrackEditor
    public final String LJLIIL(List initDecorationList) {
        Intrinsics.checkNotNullParameter(initDecorationList, "initDecorationList");
        NLEModel nLEModelLJJJJ = NLEModel.LJJJJ(this.LIZ.deepClone());
        NLEEditor nLEEditor = new NLEEditor();
        nLEEditor.LJIILLIIL(nLEModelLJJJJ);
        ArrayList<NLETrack> arrayListLJJLIIIJL = nLEModelLJJJJ.LJJLIIIJL();
        Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJL, "getTracks(...)");
        Iterator<NLETrack> it = arrayListLJJLIIIJL.iterator();
        while (it.hasNext()) {
            NLETrack next = it.next();
            if (!next.LJJLIIIJ()) {
                next.setEnable(false);
            }
        }
        nLEEditor.LIZJ();
        Iterator it2 = initDecorationList.iterator();
        while (it2.hasNext()) {
            INLEDecoration iNLEDecoration = (INLEDecoration) it2.next();
            if (iNLEDecoration instanceof IClipDecoration) {
                ArrayList<NLETrack> arrayListLJJLIIIJL2 = nLEModelLJJJJ.LJJLIIIJL();
                Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJL2, "getTracks(...)");
                Iterator<NLETrack> it3 = arrayListLJJLIIIJL2.iterator();
                while (it3.hasNext()) {
                    NLETrack next2 = it3.next();
                    if (next2.LJJLIIIJ()) {
                        ArrayList<NLETrackSlot> arrayListLJJLIIJ = next2.LJJLIIJ();
                        if (arrayListLJJLIIJ != null) {
                            Iterator<NLETrackSlot> it4 = arrayListLJJLIIJ.iterator();
                            while (it4.hasNext()) {
                                NLETrackSlot next3 = it4.next();
                                Intrinsics.checkNotNull(next3);
                                ((IClipDecoration) iNLEDecoration).applyToClip(next3);
                            }
                        }
                    }
                }
                throw new NoSuchElementException("Collection contains no element matching the predicate.");
            }
            if (iNLEDecoration instanceof ICanvasDecoration) {
                ArrayList<NLETrack> arrayListLJJLIIIJL3 = nLEModelLJJJJ.LJJLIIIJL();
                Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJL3, "getTracks(...)");
                Iterator<NLETrack> it5 = arrayListLJJLIIIJL3.iterator();
                while (it5.hasNext()) {
                    NLETrack next4 = it5.next();
                    if (next4.LJJLIIIJ()) {
                        ArrayList<NLETrackSlot> arrayListLJJLIIJ2 = next4.LJJLIIJ();
                        if (arrayListLJJLIIJ2 != null) {
                            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayListLJJLIIJ2, 10));
                            Iterator<NLETrackSlot> it6 = arrayListLJJLIIJ2.iterator();
                            while (it6.hasNext()) {
                                arrayList.add(C712020Rpd.LIZ(it6.next()));
                            }
                            List listFilterNotNull = CollectionsKt___CollectionsKt.filterNotNull(arrayList);
                            if (listFilterNotNull != null) {
                                Iterator it7 = listFilterNotNull.iterator();
                                while (it7.hasNext()) {
                                    NLEStyCanvas canvasStyle = ((NLESegmentVideo) it7.next()).getCanvasStyle();
                                    Intrinsics.checkNotNullExpressionValue(canvasStyle, "getCanvasStyle(...)");
                                    ((ICanvasDecoration) iNLEDecoration).applyToCanvas(canvasStyle);
                                }
                            }
                        }
                    }
                }
                throw new NoSuchElementException("Collection contains no element matching the predicate.");
            }
            continue;
        }
        nLEEditor.LIZJ();
        nLEEditor.LJFF();
        String strLJIIZILJ = nLEEditor.LJIIZILJ();
        Intrinsics.checkNotNullExpressionValue(strLJIIZILJ, "store(...)");
        return strLJIIZILJ;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.maintrack.INLETrackEditor
    public final InterfaceC732090Sgu LLII(long j) {
        Pair<Long, Long> playTimeInTrack;
        if (getClipCount() != 1) {
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = LLJILLL().getTrack().mo982getClipList().iterator();
            long transDuration = 0;
            long jLongValue = 0;
            while (true) {
                boolean z = false;
                if (!it.hasNext()) {
                    break;
                }
                CanvasClip canvasClip = (CanvasClip) it.next();
                ClipTrimDecoration clipTrimDecoration = (ClipTrimDecoration) canvasClip.getDecoration(ClipTrimDecoration.class);
                Boolean boolValueOf = null;
                if (clipTrimDecoration != null) {
                    playTimeInTrack = clipTrimDecoration.getPlayTimeInTrack();
                } else {
                    playTimeInTrack = null;
                }
                ClipEnableDecoration clipEnableDecoration = (ClipEnableDecoration) canvasClip.getDecoration(ClipEnableDecoration.class);
                if (clipEnableDecoration != null) {
                    boolValueOf = Boolean.valueOf(clipEnableDecoration.getEnableValue());
                }
                Boolean bool = Boolean.FALSE;
                if (!Intrinsics.areEqual(boolValueOf, bool) && playTimeInTrack != null && j >= playTimeInTrack.getFirst().longValue() - jLongValue && j <= playTimeInTrack.getSecond().longValue() - jLongValue) {
                    z = true;
                }
                if (Intrinsics.areEqual(boolValueOf, bool) && playTimeInTrack != null) {
                    jLongValue += playTimeInTrack.getSecond().longValue() - playTimeInTrack.getFirst().longValue();
                }
                if (z) {
                    Intrinsics.checkNotNull(canvasClip, "null cannot be cast to non-null type com.ss.android.ugc.aweme.tools.infini.base.scenario.NLECanvasClip");
                    arrayList.add(LLJILJIL((NLECanvasClip) canvasClip));
                }
                arrayList.size();
            }
            if (arrayList.size() == 1) {
                return (InterfaceC732090Sgu) CollectionsKt___CollectionsKt.first((List) arrayList);
            }
            if (arrayList.size() == 2) {
                CollectionsKt___CollectionsKt.sortedWith(arrayList, new AComparatorS70S0000000_17(18));
                InterfaceC732090Sgu interfaceC732090Sgu = (InterfaceC732090Sgu) arrayList.get(0);
                InterfaceC732090Sgu interfaceC732090Sgu2 = (InterfaceC732090Sgu) arrayList.get(1);
                ClipEndTransitionDecoration clipEndTransitionDecorationLJIILL = interfaceC732090Sgu.LJIILL();
                if (clipEndTransitionDecorationLJIILL.getOverlap()) {
                    transDuration = clipEndTransitionDecorationLJIILL.getTransDuration();
                }
                if (j >= (interfaceC732090Sgu.LJJIJ().getEndTimeInTrack() - jLongValue) - (transDuration * 0.5d)) {
                    return interfaceC732090Sgu2;
                }
                return interfaceC732090Sgu;
            }
        }
        Object objFirst = CollectionsKt___CollectionsKt.first((List<? extends Object>) LLJILLL().getTrack().mo982getClipList());
        Intrinsics.checkNotNull(objFirst, "null cannot be cast to non-null type com.ss.android.ugc.aweme.tools.infini.base.scenario.NLECanvasClip");
        return LLJILJIL((NLECanvasClip) objFirst);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v3, types: [T, com.ss.android.ugc.aweme.tools.infini.base.scenario.model.InfiniTrackModel, com.ss.android.ugc.aweme.tools.infini.base.scenario.model.TrackModel] */
    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.INLEEditor
    public final void LJFF(NLEModel nleModel) {
        NLETrack next;
        RenderChangeFrom renderChangeFrom;
        ImageFillMode imageFillMode;
        InfiniPreviewMode infiniPreviewMode;
        ImageResizeAlgorithm imageResizeAlgorithm;
        boolean zLJ;
        MainTrackMode mainTrackModeLIZ;
        boolean z;
        NLECanvasClip nLECanvasClip;
        NLESegmentMV nLESegmentMVLIZ;
        Intrinsics.checkNotNullParameter(nleModel, "nleModel");
        TrackFetcher trackFetcher = this.LJ;
        trackFetcher.getClass();
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        ArrayList<NLETrack> arrayListLJJLIIIJL = nleModel.LJJLIIIJL();
        Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJL, "getTracks(...)");
        Iterator<NLETrack> it = arrayListLJJLIIIJL.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                NLETrack nLETrack = next;
                Intrinsics.checkNotNull(nLETrack);
                if (C766930Tw0.LIZIZ(nLETrack, trackFetcher.LIZ)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        NLETrack nLETrack2 = next;
        if (nLETrack2 != null) {
            ArrayList arrayList = new ArrayList();
            ArrayList<NLETrackSlot> arrayListLJJLIIJ = nLETrack2.LJJLIIJ();
            Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIJ, "getSortedSlots(...)");
            Iterator<NLETrackSlot> it2 = arrayListLJJLIIJ.iterator();
            while (it2.hasNext()) {
                NLETrackSlot next2 = it2.next();
                Intrinsics.checkNotNull(next2);
                if (next2 != null && NLESegmentMV.LIZ(next2.LJJLIIIJILLIZJL()) != null) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    if (next2 != null && (nLESegmentMVLIZ = NLESegmentMV.LIZ(next2.LJJLIIIJILLIZJL())) != null) {
                        String strLJ = nLESegmentMVLIZ.LIZJ().LJ();
                        NLEResType nLEResTypeLJIIIIZZ = nLESegmentMVLIZ.LIZJ().LJIIIIZZ();
                        Intrinsics.checkNotNullExpressionValue(nLEResTypeLJIIIIZZ, "getResourceType(...)");
                        int iLIZJ = C766910Tvy.LIZJ(nLEResTypeLJIIIIZZ);
                        int iLJIIIZ = (int) nLESegmentMVLIZ.LIZJ().LJIIIZ();
                        int iLIZJ2 = (int) nLESegmentMVLIZ.LIZJ().LIZJ();
                        long duration = nLESegmentMVLIZ.LIZJ().getDuration() / 1000;
                        float volume = nLESegmentMVLIZ.getVolume();
                        String uuid = next2.getUUID();
                        int iLIZLLL = C766910Tvy.LIZLLL(nLESegmentMVLIZ.LIZJ().getExtra("originRotation"));
                        String extra = nLESegmentMVLIZ.LIZJ().getExtra("original_path");
                        String extra2 = nLESegmentMVLIZ.LIZJ().getExtra("clip_business_id");
                        String extra3 = nLESegmentMVLIZ.LIZJ().getExtra("origin_audio_business_id");
                        Intrinsics.checkNotNull(extra);
                        if (extra.length() == 0) {
                            extra = strLJ;
                        }
                        Intrinsics.checkNotNull(extra2);
                        Intrinsics.checkNotNull(strLJ);
                        Intrinsics.checkNotNull(extra);
                        Intrinsics.checkNotNull(uuid);
                        nLECanvasClip = new NLECanvasClip(extra2, strLJ, extra, iLIZJ, iLIZLLL, iLJIIIZ, iLIZJ2, (int) duration, uuid, volume, null);
                        Intrinsics.checkNotNull(extra3);
                        nLECanvasClip.setOriginAudioBusinessId(extra3);
                        List list = (List) trackFetcher.LIZIZ.getValue();
                        ArrayList arrayList2 = new ArrayList();
                        Iterator it3 = list.iterator();
                        while (it3.hasNext()) {
                            IClipDecoration iClipDecorationLIZ = ((InterfaceC716880RxT) it3.next()).LIZ(next2);
                            if (iClipDecorationLIZ != null) {
                                arrayList2.add(iClipDecorationLIZ);
                            }
                        }
                        Iterator it4 = arrayList2.iterator();
                        while (it4.hasNext()) {
                            nLECanvasClip.addDecoration((INLEDecoration) it4.next());
                        }
                    } else {
                        nLECanvasClip = null;
                    }
                    if (nLECanvasClip != null) {
                        arrayList.add(nLECanvasClip);
                    }
                } else if (C712020Rpd.LJIILL(next2)) {
                    NLESegmentVideo nLESegmentVideoLIZ = C712020Rpd.LIZ(next2);
                    Intrinsics.checkNotNull(nLESegmentVideoLIZ);
                    if (nLESegmentVideoLIZ.getAVFile() != null) {
                        String strLJ2 = nLESegmentVideoLIZ.getAVFile().LJ();
                        NLEResType nLEResTypeLJIIIIZZ2 = nLESegmentVideoLIZ.getAVFile().LJIIIIZZ();
                        Intrinsics.checkNotNullExpressionValue(nLEResTypeLJIIIIZZ2, "getResourceType(...)");
                        int iLIZJ3 = C766910Tvy.LIZJ(nLEResTypeLJIIIIZZ2);
                        int iLJIIIZ2 = (int) nLESegmentVideoLIZ.getAVFile().LJIIIZ();
                        int iLIZJ4 = (int) nLESegmentVideoLIZ.getAVFile().LIZJ();
                        long duration2 = nLESegmentVideoLIZ.getAVFile().getDuration() / 1000;
                        float volume2 = nLESegmentVideoLIZ.getVolume();
                        String uuid2 = next2.getUUID();
                        int iLIZLLL2 = C766910Tvy.LIZLLL(nLESegmentVideoLIZ.getAVFile().getExtra("originRotation"));
                        String extra4 = nLESegmentVideoLIZ.getAVFile().getExtra("original_path");
                        String extra5 = nLESegmentVideoLIZ.getAVFile().getExtra("clip_business_id");
                        String extra6 = nLESegmentVideoLIZ.getAVFile().getExtra("origin_audio_business_id");
                        Intrinsics.checkNotNull(extra4);
                        if (extra4.length() == 0) {
                            extra4 = strLJ2;
                        }
                        Intrinsics.checkNotNull(extra5);
                        Intrinsics.checkNotNull(strLJ2);
                        Intrinsics.checkNotNull(extra4);
                        Intrinsics.checkNotNull(uuid2);
                        nLECanvasClip = new NLECanvasClip(extra5, strLJ2, extra4, iLIZJ3, iLIZLLL2, iLJIIIZ2, iLIZJ4, (int) duration2, uuid2, volume2, null);
                        Intrinsics.checkNotNull(extra6);
                        nLECanvasClip.setOriginAudioBusinessId(extra6);
                        List list2 = (List) trackFetcher.LIZIZ.getValue();
                        ArrayList arrayList3 = new ArrayList();
                        Iterator it5 = list2.iterator();
                        while (it5.hasNext()) {
                            IClipDecoration iClipDecorationLIZ2 = ((InterfaceC716880RxT) it5.next()).LIZ(next2);
                            if (iClipDecorationLIZ2 != null) {
                                arrayList3.add(iClipDecorationLIZ2);
                            }
                        }
                        Iterator it6 = arrayList3.iterator();
                        while (it6.hasNext()) {
                            nLECanvasClip.addDecoration((INLEDecoration) it6.next());
                        }
                        List<InterfaceC767070TwE> list3 = (List) trackFetcher.LIZJ.getValue();
                        ArrayList arrayList4 = new ArrayList();
                        for (InterfaceC767070TwE interfaceC767070TwE : list3) {
                            NLEStyCanvas canvasStyle = nLESegmentVideoLIZ.getCanvasStyle();
                            if (canvasStyle == null) {
                                canvasStyle = new NLEStyCanvas();
                            }
                            ICanvasDecoration iCanvasDecorationLIZ = interfaceC767070TwE.LIZ(canvasStyle);
                            if (iCanvasDecorationLIZ != null) {
                                arrayList4.add(iCanvasDecorationLIZ);
                            }
                        }
                        Iterator it7 = arrayList4.iterator();
                        while (it7.hasNext()) {
                            nLECanvasClip.addDecoration((INLEDecoration) it7.next());
                        }
                        arrayList.add(nLECanvasClip);
                    }
                }
            }
            String uuid3 = nLETrack2.getUUID();
            Intrinsics.checkNotNullExpressionValue(uuid3, "getUUID(...)");
            NLECanvasTrack nLECanvasTrack = new NLECanvasTrack(arrayList, uuid3);
            NLERenderSetting nLERenderSettingLJJLI = nleModel.LJJLI();
            Intrinsics.checkNotNullExpressionValue(nLERenderSettingLJJLI, "getRenderSetting(...)");
            String extra7 = nLERenderSettingLJJLI.getExtra("saveFrom");
            if (TextUtils.isEmpty(extra7)) {
                extra7 = "TrackFetcher.fetchPreview";
            }
            try {
                renderChangeFrom = (RenderChangeFrom) C434050GtM.LIZ().fromJson(nLERenderSettingLJJLI.getExtra("saveBuzFrom"), RenderChangeFrom.class);
                if (renderChangeFrom == null) {
                    renderChangeFrom = new RenderChangeFrom(RenderBuz.UNKNOWN, RenderOp.UNKNOWN);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.ba.pac.man.ope19.mai10.TrackFetcher", "fetchPreview", "java/lang/Exception", ProfileManager.VERSION);
                renderChangeFrom = new RenderChangeFrom(RenderBuz.UNKNOWN, RenderOp.UNKNOWN);
            }
            String extra8 = nLERenderSettingLJJLI.getExtra("saveStyle");
            if (TextUtils.isEmpty(extra7)) {
                extra8 = "NEL";
            }
            Intrinsics.checkNotNull(extra7);
            Intrinsics.checkNotNull(extra8);
            int iLJIIIIZZ = nLERenderSettingLJJLI.LJIIIIZZ();
            int iLJII = nLERenderSettingLJJLI.LJII();
            int iLIZJ5 = nLERenderSettingLJJLI.LIZJ();
            int iLIZIZ = nLERenderSettingLJJLI.LIZIZ();
            int iLIZLLL3 = C766910Tvy.LIZLLL(nLERenderSettingLJJLI.getExtra("saveWidth"));
            int iLIZLLL4 = C766910Tvy.LIZLLL(nLERenderSettingLJJLI.getExtra("saveHeight"));
            boolean zLJFF = nLERenderSettingLJJLI.LJFF();
            NLEResFillMode nLEResFillModeLIZJ = nLERenderSettingLJJLI.LJI().LIZJ();
            Intrinsics.checkNotNullExpressionValue(nLEResFillModeLIZJ, "getResFillMode(...)");
            switch (C766920Tvz.LIZ[nLEResFillModeLIZJ.ordinal()]) {
                case 1:
                    imageFillMode = ImageFillMode.NONE.INSTANCE;
                    break;
                case 2:
                    imageFillMode = ImageFillMode.ASPECT_FILL.INSTANCE;
                    break;
                case 3:
                    imageFillMode = ImageFillMode.ASPECT_WIDTH.INSTANCE;
                    break;
                case 4:
                    imageFillMode = ImageFillMode.ASPECT_FIT.INSTANCE;
                    break;
                case 5:
                    imageFillMode = ImageFillMode.FREE_MODE.INSTANCE;
                    break;
                case 6:
                    imageFillMode = ImageFillMode.FREE_MODE_ROT.INSTANCE;
                    break;
                case 7:
                    imageFillMode = ImageFillMode.CENTER_ZOOM.INSTANCE;
                    break;
                case 8:
                    imageFillMode = ImageFillMode.CENTER_ZOOM_AND_ASPECT_WIDTH.INSTANCE;
                    break;
                default:
                    throw new NoWhenBranchMatchedException();
            }
            NLEPlayerPreviewMode nLEPlayerPreviewModeLJIIIZ = nLERenderSettingLJJLI.LJIIIZ();
            Intrinsics.checkNotNullExpressionValue(nLEPlayerPreviewModeLJIIIZ, "getPreviewFillMode(...)");
            int i = C766920Tvz.LIZIZ[nLEPlayerPreviewModeLJIIIZ.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        infiniPreviewMode = InfiniPreviewMode.STRETCH.INSTANCE;
                    } else {
                        throw new NoWhenBranchMatchedException();
                    }
                } else {
                    infiniPreviewMode = InfiniPreviewMode.FIT.INSTANCE;
                }
            } else {
                infiniPreviewMode = InfiniPreviewMode.FILL.INSTANCE;
            }
            NLEResizeAlgorithm nLEResizeAlgorithmLIZIZ = nLERenderSettingLJJLI.LJI().LIZIZ();
            Intrinsics.checkNotNullExpressionValue(nLEResizeAlgorithmLIZIZ, "getResAlgorithm(...)");
            int i2 = C766920Tvz.LIZJ[nLEResizeAlgorithmLIZIZ.ordinal()];
            if (i2 != 1) {
                if (i2 == 2) {
                    imageResizeAlgorithm = ImageResizeAlgorithm.BILINEAR.INSTANCE;
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            } else {
                imageResizeAlgorithm = ImageResizeAlgorithm.LANCZOS.INSTANCE;
            }
            if (nLERenderSettingLJJLI.LJIIJ()) {
                zLJ = nLERenderSettingLJJLI.LJ();
            } else {
                zLJ = false;
            }
            PreviewRenderInfo previewRenderInfo = new PreviewRenderInfo(extra7, renderChangeFrom, extra8, iLJIIIIZZ, iLJII, iLIZLLL3, iLIZLLL4, iLIZJ5, iLIZIZ, zLJFF, imageFillMode, infiniPreviewMode, imageResizeAlgorithm, zLJ);
            C766990Tw6 c766990Tw6 = trackFetcher.LIZ;
            ?? infiniTrackModel = new InfiniTrackModel(nLECanvasTrack, previewRenderInfo, c766990Tw6.LIZ, c766990Tw6.LIZIZ, MainTrackMode.NORMAL);
            if (nLETrack2.hasExtra("dy_live_photo_mode")) {
                C760190Tl8 c760190Tl8 = LivePhotoRuntimeMode.Companion;
                Integer numValueOf = Integer.valueOf(C766970Tw4.LIZ(nLETrack2));
                c760190Tl8.getClass();
                mainTrackModeLIZ = C760190Tl8.LIZ(numValueOf);
            } else {
                mainTrackModeLIZ = MainTrackMode.NORMAL;
            }
            infiniTrackModel.updateMode(mainTrackModeLIZ);
            objectRef.element = infiniTrackModel;
        }
        TrackModel trackModel = (TrackModel) objectRef.element;
        Intrinsics.checkNotNull(trackModel);
        Intrinsics.checkNotNullParameter(trackModel, "<set-?>");
        this.LIZLLL = trackModel;
        this.LJI = null;
        this.LJFF.clear();
        if (((Boolean) BackupTrackDurationOperationSwitch.LIZ.getValue()).booleanValue()) {
            LLJILJILJ().invoke(new RefreshTrackPlayTimeOperation(getDuration()));
        }
    }

    public NLETrackEditorImpl(NLEModel nleModel, C766990Tw6 nleTrackMsg) {
        Intrinsics.checkNotNullParameter(nleModel, "nleModel");
        Intrinsics.checkNotNullParameter(nleTrackMsg, "nleTrackMsg");
        this.LIZ = nleModel;
        this.LIZIZ = nleTrackMsg;
        this.LJ = new TrackFetcher(nleTrackMsg);
        this.LJFF = new HashMap<>();
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.maintrack.INLETrackEditor
    public Observable<C503050JhM> LLIIII(Context context, PreviewFrameConfig config) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(config, "config");
        return LLJILLL().getFirstFrame(context, config, new ALambdaS902S0100000_18(this, 452));
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.maintrack.INLETrackEditor
    public final void LJJIIZI(int i, int i2) {
        int clipCount = getClipCount();
        if (i < clipCount && i2 < clipCount && i != i2) {
            LLJILLL().getTrack().mo982getClipList().get(i).getUuid();
            LLJILJILJ().invoke(new MoveClipOperation(LLJILLL(), i, i2));
            LLJJI();
        }
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.maintrack.INLETrackEditor
    public final String LJJJJZ(int i, CanvasClip canvasClip) {
        Intrinsics.checkNotNullParameter(canvasClip, "canvasClip");
        int i2 = 0;
        long duration = 0;
        for (Object obj : LLJILLL().getTrack().mo982getClipList()) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            CanvasClip canvasClip2 = (CanvasClip) obj;
            if (i2 < i) {
                duration += canvasClip2.getDuration();
            }
            i2 = i3;
        }
        canvasClip.addDecoration(new ClipTrimDecoration(1.0f, 0L, canvasClip.getDuration(), duration, duration + canvasClip.getDuration(), "addClipAtIndex"));
        LLJILJILJ().invoke(new AddClipOperation(LLJILLL(), canvasClip, i));
        LLJJI();
        return canvasClip.getUuid();
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.maintrack.INLETrackEditor
    public final List LJJJJLL(int i, List canvasClips) {
        int duration;
        ClipTrimDecoration clipTrimDecorationLJJIJ;
        Intrinsics.checkNotNullParameter(canvasClips, "canvasClips");
        long duration2 = 0;
        int i2 = 0;
        int i3 = 0;
        for (Object obj : LLJILLL().getTrack().mo982getClipList()) {
            int i4 = i3 + 1;
            if (i3 < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            CanvasClip canvasClip = (CanvasClip) obj;
            if (i3 < i) {
                InterfaceC732090Sgu interfaceC732090SguLJJLIIJ = LJJLIIJ(canvasClip.getUuid());
                if (interfaceC732090SguLJJLIIJ != null && (clipTrimDecorationLJJIJ = interfaceC732090SguLJJLIIJ.LJJIJ()) != null) {
                    duration = (int) clipTrimDecorationLJJIJ.getTrimDuration();
                } else {
                    duration = canvasClip.getDuration();
                }
                duration2 += duration;
            }
            i3 = i4;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : canvasClips) {
            int i5 = i2 + 1;
            if (i2 < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            CanvasClip canvasClip2 = (CanvasClip) obj2;
            if (canvasClip2.getDecoration(ClipTrimDecoration.class) == null) {
                canvasClip2.addDecoration(new ClipTrimDecoration(1.0f, 0L, canvasClip2.getDuration(), duration2, duration2 + canvasClip2.getDuration(), "addClipsAtIndex"));
            }
            LLJILJILJ().invoke(new AddClipOperation(LLJILLL(), canvasClip2, i2 + i));
            duration2 += canvasClip2.getDuration();
            arrayList.add(canvasClip2.getUuid());
            i2 = i5;
        }
        LLJJI();
        return arrayList;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.maintrack.INLETrackEditor
    public final String LJJJJI(CanvasClip canvasClip, int i, RenderBuz buz) {
        Intrinsics.checkNotNullParameter(canvasClip, "canvasClip");
        Intrinsics.checkNotNullParameter(buz, "buz");
        LLJILJILJ().invoke(new ReplaceClipOperation(LLJILLL(), canvasClip, i, buz));
        LLJJI();
        return canvasClip.getUuid();
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.maintrack.INLETrackEditor
    public final void LJLILLLLZI(List<? extends CanvasClip> newCanvasClips, List<String> list, RenderBuz buz) {
        Intrinsics.checkNotNullParameter(newCanvasClips, "newCanvasClips");
        Intrinsics.checkNotNullParameter(buz, "buz");
        if (newCanvasClips.isEmpty()) {
            return;
        }
        LLJILJILJ().invoke(new ReplaceClipsOperation(LLJILLL(), newCanvasClips, list, buz));
        LLJJI();
    }
}
