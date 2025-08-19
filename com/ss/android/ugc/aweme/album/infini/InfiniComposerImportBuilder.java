package com.ss.android.ugc.aweme.album.infini;

import X.C1879630yu6;
import X.C1G59;
import X.C2268221DjV;
import X.C418110GKw;
import X.C421990GZu;
import X.C429830GmY;
import X.C703410Rbk;
import X.C703430Rbm;
import X.C756160Ted;
import X.C761010TmS;
import X.InterfaceC2273981Dsn;
import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.bytedance.creationkit.domainservice.model.FeatureInfo;
import com.bytedance.creationkit.domainservice.model.MaterialFeatureBean;
import com.bytedance.creationkit.domainservice.model.VEFeatureInfoWrapper;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.services.composer.editor.ClipComposer;
import com.ss.android.ugc.aweme.services.composer.editor.InfiniComposer;
import com.ss.android.ugc.aweme.services.composer.editor.PackComposer;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.performance.AVPerformance;
import com.ss.android.ugc.aweme.tools.biz.render.InfiniResourceFrom;
import com.ss.android.ugc.aweme.tools.biz.render.InfiniResourceMode;
import com.ss.ugc.aweme.canvas.CanvasBackground;
import io.reactivex.disposables.CompositeDisposable;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.ALambdaS902S0100000_18;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class InfiniComposerImportBuilder {
    public final Activity LIZ;
    public final InfiniComposer LIZIZ;
    public final CompositeDisposable LIZJ;

    public final void LIZLLL(ShortVideoContext shortVideoContext) {
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        PackComposer packComposer = (PackComposer) CollectionsKt___CollectionsKt.firstOrNull((List) this.LIZIZ.getPacks());
        if (packComposer != null) {
            packComposer.genericTemplate(new ALambdaS902S0100000_18(shortVideoContext, 3));
        }
    }

    public final void LJ(ShortVideoContext shortVideoContext) {
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        PackComposer packComposer = (PackComposer) CollectionsKt___CollectionsKt.firstOrNull((List) this.LIZIZ.getPacks());
        if (packComposer != null) {
            packComposer.imageTemplate(new ALambdaS902S0100000_18(shortVideoContext, 4));
        }
    }

    public final void LIZ(Intent intent, ShortVideoContext shortVideoContext) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        PackComposer packComposer = (PackComposer) CollectionsKt___CollectionsKt.firstOrNull((List) this.LIZIZ.getPacks());
        if (packComposer != null) {
            packComposer.advancedEditor(new ALambdaS901S0100000_17(intent, 15));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public InfiniComposerImportBuilder(long j, Activity activity, LifecycleOwner lifecycleOwner) {
        Lifecycle lifecycle;
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.LIZ = activity;
        InfiniComposer infiniComposer = new InfiniComposer();
        this.LIZIZ = infiniComposer;
        this.LIZJ = new CompositeDisposable();
        infiniComposer.setFirstFrameStartTime(j);
        AVPerformance.a.step("av_video_infini_edit_first_frame", "Entrance_build_data");
        boolean z = lifecycleOwner instanceof Activity;
        LifecycleOwner lifecycleOwnerCompatV1 = lifecycleOwner;
        if (z) {
            Activity activity2 = (Activity) lifecycleOwner;
            lifecycleOwnerCompatV1 = lifecycleOwner;
            if (activity2 != null) {
                InterfaceC2273981Dsn interfaceC2273981DsnLIZ = C429830GmY.LIZ(activity2);
                lifecycleOwnerCompatV1 = lifecycleOwner;
                if (interfaceC2273981DsnLIZ != null) {
                    lifecycleOwnerCompatV1 = lifecycleOwner;
                    if (interfaceC2273981DsnLIZ.LJJJJZI()) {
                        lifecycleOwnerCompatV1 = C2268221DjV.LIZ().LJJLJLI().getLifecycleOwnerCompatV1(lifecycleOwner);
                    }
                }
            }
        }
        if (lifecycleOwnerCompatV1 != null && (lifecycle = lifecycleOwnerCompatV1.getLifecycle()) != null) {
            lifecycle.addObserver(new ByteXGenericLifecycleObserver() { // from class: X.0TmL
                @Override // androidx.lifecycle.LifecycleEventObserver
                public final void onStateChanged(LifecycleOwner lifecycleOwner2, Lifecycle.Event event) {
                    if (event == Lifecycle.Event.ON_DESTROY) {
                        onDestroy();
                    }
                }

                @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
                public final void onDestroy() {
                    this.a.LIZJ.dispose();
                }
            });
        }
    }

    public static void LIZIZ(ClipComposer clipComposer, C1879630yu6 c1879630yu6, boolean z) {
        String strLIZ;
        boolean z2;
        int iLIZ;
        VEFeatureInfoWrapper veFeatureInfoWrapper;
        FeatureInfo featureInfo;
        String string;
        String string2;
        clipComposer.setFrom(InfiniResourceFrom.UPLOAD);
        clipComposer.setFileUri(c1879630yu6.LIZ.toString());
        String string3 = c1879630yu6.LJI().LIZ;
        if (string3 == null) {
            string3 = c1879630yu6.LIZ.toString();
        }
        clipComposer.setFileUrl(string3);
        clipComposer.setAlbumId(c1879630yu6.LIZ.LIZLLL);
        C703430Rbm.LIZIZ(clipComposer, c1879630yu6);
        clipComposer.setFileAbsolutePath(c1879630yu6.LIZIZ.LJIILLIIL);
        clipComposer.setOriginWidth(c1879630yu6.LIZIZ.LIZ);
        clipComposer.setOriginHeight(c1879630yu6.LIZIZ.LIZIZ);
        clipComposer.setOriginFileSize(c1879630yu6.LIZIZ.LIZJ);
        clipComposer.setOriginMimeType(c1879630yu6.LIZIZ.LJIILIIL);
        clipComposer.setOriginColorSpace(c1879630yu6.LIZIZ.LJIIZILJ);
        Uri uri = c1879630yu6.LIZLLL().LIZLLL;
        String str = null;
        if (uri != null) {
            strLIZ = C421990GZu.LIZ(uri);
        } else {
            strLIZ = null;
        }
        clipComposer.setRgbaBufferPath(strLIZ);
        clipComposer.setRgbaWidth(c1879630yu6.LIZLLL().LJ);
        clipComposer.setRgbaHeight(c1879630yu6.LIZLLL().LJFF);
        clipComposer.setOriginOrientation(c1879630yu6.LIZIZ.LJ);
        clipComposer.setOriginRotation(c1879630yu6.LIZIZ.LIZLLL);
        C418110GKw c418110GKw = C418110GKw.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("stage:[album->edit] originWidth:");
        sb.append(clipComposer.getOriginWidth());
        sb.append(" originHeight:");
        sb.append(clipComposer.getOriginHeight());
        sb.append(" Orientation:");
        sb.append(clipComposer.getOriginOrientation());
        sb.append(" Rotation:");
        sb.append(clipComposer.getOriginRotation());
        C1G59.LIZJ(c418110GKw, StringBuilderCache.release(sb));
        C756160Ted c756160Ted = c1879630yu6.LJI().LIZIZ;
        clipComposer.setOriginBitrate(c756160Ted.LJI);
        clipComposer.setOriginFps(c756160Ted.LJII);
        clipComposer.setOriginCodeId(c756160Ted.LJIIIIZZ);
        clipComposer.setHDR(c756160Ted.LJIIJJI);
        clipComposer.setFastImport(c1879630yu6.LIZIZ.LIZ());
        clipComposer.setFastImportErrorCode(c1879630yu6.LIZIZ.LJIILL);
        if (!clipComposer.isFastImport() && !c1879630yu6.LIZIZ.LJIIL) {
            z2 = true;
        } else {
            z2 = false;
        }
        clipComposer.setNeedTranscode(z2);
        Uri uri2 = c1879630yu6.LIZLLL().LIZJ;
        if (uri2 != null) {
            clipComposer.setFileUrl(C421990GZu.LIZ(uri2));
        }
        if (!c1879630yu6.LIZIZ.LJIIL && !c1879630yu6.LJI().LIZIZ.LJIIL) {
            clipComposer.setType(InfiniResourceMode.VIDEO);
            clipComposer.setDuration(c1879630yu6.LIZIZ.LJFF);
        } else {
            clipComposer.setType(InfiniResourceMode.IMAGE);
            if (z) {
                iLIZ = (int) (C703410Rbk.LIZ() * 1000);
            } else {
                iLIZ = 5000;
            }
            clipComposer.setDuration(iLIZ);
        }
        clipComposer.setEndTime(clipComposer.getDuration());
        Pair<Integer, Integer> pairLJFF = c1879630yu6.LJFF();
        if (pairLJFF != null) {
            clipComposer.setPickColor(pairLJFF);
        }
        Integer numLIZIZ = C761010TmS.LIZIZ();
        if (numLIZIZ != null) {
            int iIntValue = numLIZIZ.intValue();
            if (iIntValue == -1 && c1879630yu6.LJFF() != null) {
                CanvasBackground canvasBackground = new CanvasBackground(null, null, null);
                Pair<Integer, Integer> pairLJFF2 = c1879630yu6.LJFF();
                if (pairLJFF2 != null) {
                    string = Integer.valueOf(pairLJFF2.getFirst().intValue()).toString();
                } else {
                    string = null;
                }
                canvasBackground.setTopColor(string);
                Pair<Integer, Integer> pairLJFF3 = c1879630yu6.LJFF();
                if (pairLJFF3 != null) {
                    string2 = Integer.valueOf(pairLJFF3.getSecond().intValue()).toString();
                } else {
                    string2 = null;
                }
                canvasBackground.setBottomColor(string2);
                clipComposer.setBackground(canvasBackground);
            } else {
                CanvasBackground canvasBackground2 = new CanvasBackground(null, null, null);
                canvasBackground2.setTopColor(String.valueOf(iIntValue));
                clipComposer.setBackground(canvasBackground2);
            }
        }
        MaterialFeatureBean materialFeatureBeanLIZIZ = c1879630yu6.LIZIZ();
        if (materialFeatureBeanLIZIZ != null && (veFeatureInfoWrapper = materialFeatureBeanLIZIZ.getVeFeatureInfoWrapper()) != null && (featureInfo = veFeatureInfoWrapper.getFeatureInfo()) != null) {
            str = featureInfo.assetId;
        }
        clipComposer.setAssetId(str);
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x010e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZJ(android.content.Intent r19, com.ss.android.ugc.aweme.services.composer.common.Creation r20, java.lang.String r21, kotlin.coroutines.Continuation<? super com.ss.android.ugc.aweme.album.infini.InfiniComposerImportBuilder> r22) {
        /*
            Method dump skipped, instructions count: 286
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.album.infini.InfiniComposerImportBuilder.LIZJ(android.content.Intent, com.ss.android.ugc.aweme.services.composer.common.Creation, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x01cf  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x01d7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.ss.android.ugc.aweme.album.infini.InfiniComposerImportBuilder LJFF(final java.util.List<? extends X.C1879630yu6> r16, final X.C424860GeX r17, final boolean r18, android.content.Intent r19, com.ss.android.ugc.aweme.shortvideo.ShortVideoContext r20, final java.util.List<? extends com.ss.android.ugc.aweme.shortvideo.edit.model.LivePhotoMode> r21) {
        /*
            Method dump skipped, instructions count: 535
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.album.infini.InfiniComposerImportBuilder.LJFF(java.util.List, X.0GeX, boolean, android.content.Intent, com.ss.android.ugc.aweme.shortvideo.ShortVideoContext, java.util.List):com.ss.android.ugc.aweme.album.infini.InfiniComposerImportBuilder");
    }
}
