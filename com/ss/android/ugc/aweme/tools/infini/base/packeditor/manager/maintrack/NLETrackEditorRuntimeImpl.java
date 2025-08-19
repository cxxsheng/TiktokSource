package com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.maintrack;

import X.AbstractC729910SdO;
import X.C417520GIp;
import X.C503050JhM;
import X.C714040Rst;
import X.C725320SQl;
import X.C766840Tvr;
import X.C766860Tvt;
import X.C766910Tvy;
import X.C766990Tw6;
import X.InterfaceC732090Sgu;
import android.content.Context;
import android.graphics.Bitmap;
import com.bytedance.ies.nle.editor_jni.INLEMediaRuntime;
import com.bytedance.ies.nle.editor_jni.INLEMediaSettings;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLEPlayerPreviewMode;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.databinding.DataBindingOperation;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.template.TemplateBindOperation;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.NLECanvasClip;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.decoration.clip.ClipPreMvpDecoration;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.decoration.clip.ClipTrimDecoration;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.model.CanvasClip;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.model.PreviewFrameConfig;
import io.reactivex.Observable;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS194S1100000_18;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class NLETrackEditorRuntimeImpl extends NLETrackEditorImpl implements INLEMainTrackEditorRuntime {
    public final Function0<C725320SQl> LJII;
    public C766860Tvt LJIIIIZZ;
    public final List<Function2<Long, AbstractC729910SdO, Boolean>> LJIIIZ;

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.maintrack.INLEMainTrackEditorRuntime
    public final InterfaceC732090Sgu LJJLIIIIJ() {
        return LLII(this.LJII.invoke().LJIIJ().getCurrentPosition() / 1000);
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.maintrack.INLEMainTrackEditorRuntime
    public final boolean LLIFFJFJJ() {
        boolean z;
        Boolean boolValueOf;
        Number numberValueOf;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isPreviewFrameCacheValid: nlePreviewBitmap is null: ");
        if (this.LJIIIIZZ.LIZ == null) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        sb.append(", isRecycled: ");
        Bitmap bitmap = this.LJIIIIZZ.LIZ;
        if (bitmap != null) {
            boolValueOf = Boolean.valueOf(bitmap.isRecycled());
        } else {
            boolValueOf = null;
        }
        sb.append(boolValueOf);
        sb.append(", ptsMS: ");
        sb.append(this.LJIIIIZZ.LIZJ);
        LLJJ(StringBuilderCache.release(sb));
        Bitmap bitmap2 = this.LJIIIIZZ.LIZ;
        if (bitmap2 != null) {
            Intrinsics.checkNotNull(bitmap2);
            if (!bitmap2.isRecycled()) {
                long j = this.LJIIIIZZ.LIZJ;
                ClipTrimDecoration clipTrimDecoration = (ClipTrimDecoration) LLJILLL().getTrack().mo982getClipList().get(0).getDecoration(ClipTrimDecoration.class);
                if (clipTrimDecoration != null) {
                    numberValueOf = Long.valueOf(clipTrimDecoration.getResourceStartTime());
                } else {
                    numberValueOf = 0;
                }
                if ((numberValueOf instanceof Long) && j == numberValueOf.longValue()) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.maintrack.INLEMainTrackEditorRuntime
    public final void LJJJLL(String enterFrom) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        C417520GIp.LIZ(new ALambdaS194S1100000_18(this, enterFrom, 10));
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.maintrack.INLEMainTrackEditorRuntime
    public final void LJLJJI(Function2<? super Long, ? super AbstractC729910SdO, Boolean> interceptor) {
        Intrinsics.checkNotNullParameter(interceptor, "interceptor");
        ((ArrayList) this.LJIIIZ).add(interceptor);
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.maintrack.INLEMainTrackEditorRuntime
    public final void LLI(Function2<? super Long, ? super AbstractC729910SdO, Boolean> interceptor) {
        Intrinsics.checkNotNullParameter(interceptor, "interceptor");
        ((ArrayList) this.LJIIIZ).remove(interceptor);
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.maintrack.INLEMainTrackEditorRuntime
    public final String LJIIJ(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        String strLJIIJ = this.LJII.invoke().LJ().LJIIJ(key);
        Intrinsics.checkNotNullExpressionValue(strLJIIJ, "getMetadata(...)");
        return strLJIIJ;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.maintrack.INLEMainTrackEditorRuntime
    public final void LJIILIIL(int i) {
        INLEMediaSettings iNLEMediaSettingsLJII = this.LJII.invoke().LJII();
        if (iNLEMediaSettingsLJII != null) {
            iNLEMediaSettingsLJII.LJIILIIL(i);
        }
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.maintrack.INLEMainTrackEditorRuntime
    public final void LJJLIIIJJIZ(String scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        LLJILJILJ().invoke(new DataBindingOperation(scene));
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.maintrack.INLEMainTrackEditorRuntime
    public final void LJLJLLL(String scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        LLJILJILJ().invoke(new TemplateBindOperation(scene, null));
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.maintrack.INLEMainTrackEditorRuntime
    public final void LJJIJIIJIL(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.LJII.invoke().LJ().LJJZ(NLEPlayerPreviewMode.FILL);
        this.LJII.invoke().LJ().LJJIJIIJIL(key);
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.maintrack.INLEMainTrackEditorRuntime
    public final void LLIIIILZ(String scene, String templateId) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(templateId, "templateId");
        LLJILJILJ().invoke(new TemplateBindOperation(scene, templateId));
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.maintrack.NLETrackEditorImpl, com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.maintrack.INLETrackEditor
    public final Observable<C503050JhM> LLIIII(final Context context, final PreviewFrameConfig config) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(config, "config");
        if (config.LIZIZ == 3) {
            Observable<C503050JhM> observableSubscribeOn = super.LLIIII(context, config).subscribeOn(Schedulers.io());
            Intrinsics.checkNotNullExpressionValue(observableSubscribeOn, "subscribeOn(...)");
            return observableSubscribeOn;
        }
        Observable observableCreate = Observable.create(new ObservableOnSubscribe() { // from class: com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.maintrack.NLETrackEditorRuntimeImpl$getPreviewFrameBitmap$nleFrame$1
            /* JADX WARN: Removed duplicated region for block: B:107:0x0417  */
            @Override // io.reactivex.ObservableOnSubscribe
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void subscribe(final io.reactivex.ObservableEmitter<X.C503050JhM> r28) {
                /*
                    Method dump skipped, instructions count: 1206
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.maintrack.NLETrackEditorRuntimeImpl$getPreviewFrameBitmap$nleFrame$1.subscribe(io.reactivex.ObservableEmitter):void");
            }
        });
        Intrinsics.checkNotNullExpressionValue(observableCreate, "create(...)");
        Observable<C503050JhM> observableSubscribeOn2 = observableCreate.switchIfEmpty(super.LLIIII(context, config)).subscribeOn(Schedulers.io());
        Intrinsics.checkNotNullExpressionValue(observableSubscribeOn2, "subscribeOn(...)");
        return observableSubscribeOn2;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.maintrack.INLEMainTrackEditorRuntime
    public final void LLIIJLIL(long j, AbstractC729910SdO from) {
        Intrinsics.checkNotNullParameter(from, "from");
        List<Function2<Long, AbstractC729910SdO, Boolean>> list = this.LJIIIZ;
        if (!(list instanceof Collection) || !((ArrayList) list).isEmpty()) {
            Iterator it = ((ArrayList) list).iterator();
            while (it.hasNext()) {
                if (((Boolean) ((Function2) it.next()).invoke(Long.valueOf(j), from)).booleanValue()) {
                    return;
                }
            }
        }
        LJJLIIIIJ().LJJIJIIJIL(j, from.LIZ);
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.maintrack.INLEMainTrackEditorRuntime
    public final Bitmap LLFZ(int i, PreviewFrameConfig.TaskFrom from) {
        long resourceStartTime;
        Intrinsics.checkNotNullParameter(from, "from");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("InfiniPreviewBitmap : upDateCacheFrameBitMap, id(");
        sb.append(i);
        sb.append(") taskFrom(");
        sb.append(from);
        sb.append("):");
        LLJJ(StringBuilderCache.release(sb));
        Bitmap bitmapLJJIFFI = null;
        if (LLIFFJFJJ()) {
            return null;
        }
        PreviewFrameConfig previewFrameConfigLIZ = C766840Tvr.LIZ(i, 0.8f, 0, null, from, false, 44);
        boolean z = false;
        ClipTrimDecoration clipTrimDecoration = (ClipTrimDecoration) LLJILLL().getTrack().mo982getClipList().get(0).getDecoration(ClipTrimDecoration.class);
        if (clipTrimDecoration != null) {
            resourceStartTime = clipTrimDecoration.getResourceStartTime();
        } else {
            resourceStartTime = 0;
        }
        Pair<Integer, Integer> pairLIZ = C766910Tvy.LIZ(LLJILLL(), previewFrameConfigLIZ);
        long jCurrentTimeMillis = System.currentTimeMillis();
        INLEMediaRuntime iNLEMediaRuntimeLJI = this.LJII.invoke().LJI();
        if (iNLEMediaRuntimeLJI != null) {
            bitmapLJJIFFI = iNLEMediaRuntimeLJI.LJJIFFI(pairLIZ.getFirst().intValue());
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("InfiniPreviewBitmap : getCurrDisplayImage, from ");
        sb2.append(from);
        sb2.append(" time: ");
        sb2.append(System.currentTimeMillis() - jCurrentTimeMillis);
        sb2.append(" imgae is null ");
        if (bitmapLJJIFFI == null) {
            z = true;
        }
        sb2.append(z);
        LLJJ(StringBuilderCache.release(sb2));
        if (bitmapLJJIFFI != null && !bitmapLJJIFFI.isRecycled()) {
            C766860Tvt c766860Tvt = this.LJIIIIZZ;
            Pair pair = TuplesKt.to(pairLIZ.getFirst(), pairLIZ.getSecond());
            c766860Tvt.getClass();
            this.LJIIIIZZ = new C766860Tvt(bitmapLJJIFFI, pair, resourceStartTime);
        }
        return this.LJIIIIZZ.LIZ;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public NLETrackEditorRuntimeImpl(NLEModel nleModel, Function0<? extends C725320SQl> nleSession, C766990Tw6 nleTrackMsg) {
        super(nleModel, nleTrackMsg);
        Intrinsics.checkNotNullParameter(nleModel, "nleModel");
        Intrinsics.checkNotNullParameter(nleSession, "nleSession");
        Intrinsics.checkNotNullParameter(nleTrackMsg, "nleTrackMsg");
        this.LJII = nleSession;
        this.LJIIIIZZ = new C766860Tvt(0);
        this.LJIIIZ = new ArrayList();
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.maintrack.INLEMainTrackEditorRuntime
    public final void LLIZ(String clipId, float f, float f2, float f3, float f4) {
        Object next;
        CanvasClip canvasClip;
        Intrinsics.checkNotNullParameter(clipId, "clipId");
        InterfaceC732090Sgu interfaceC732090SguLJJLIIJ = LJJLIIJ(clipId);
        if (interfaceC732090SguLJJLIIJ == null) {
            return;
        }
        Iterator<T> it = LLJILLL().getTrack().mo982getClipList().iterator();
        do {
            next = null;
            if (!it.hasNext()) {
                break;
            } else {
                next = it.next();
            }
        } while (!Intrinsics.areEqual(((CanvasClip) next).getUuid(), clipId));
        if ((next instanceof NLECanvasClip) && (canvasClip = (CanvasClip) next) != null) {
            ClipPreMvpDecoration clipPreMvpDecorationLJII = interfaceC732090SguLJJLIIJ.LJII();
            ClipPreMvpDecoration clipPreMvpDecorationCopy = clipPreMvpDecorationLJII.copy(clipPreMvpDecorationLJII.pipWidth, clipPreMvpDecorationLJII.pipHeight, clipPreMvpDecorationLJII.pipRelativeWidth, clipPreMvpDecorationLJII.pipRelativeHeight, clipPreMvpDecorationLJII.pipResourceRatio, f4, f3, f, f2, clipPreMvpDecorationLJII.hasPipResource);
            this.LJII.invoke().LIZLLL().LJLJJL(clipId, C714040Rst.LIZ(clipPreMvpDecorationCopy.getPipResourceTransX()) / 2.0f, -(C714040Rst.LIZIZ(clipPreMvpDecorationCopy.getPipResourceTransY()) / 2.0f), clipPreMvpDecorationCopy.getPipResourceRotation(), clipPreMvpDecorationCopy.getPipResourceScale(), clipPreMvpDecorationCopy.getPipResourceRatio());
            canvasClip.addDecoration(clipPreMvpDecorationCopy);
            this.LJII.invoke().LJIIJ().LLIL();
        }
    }
}
