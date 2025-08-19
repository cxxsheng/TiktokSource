package com.ss.android.ugc.closefriends.editor;

import X.C1114520f03;
import X.C1114530f04;
import X.C1114830f0Y;
import X.C1114900f0f;
import X.C1771850w6G;
import X.C1795780wir;
import X.C756850Tfk;
import Y.AOSubscribeS32S1000000_9;
import android.content.Context;
import android.graphics.Bitmap;
import android.view.SurfaceView;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.nle.editor_jni.INLEBrushRuntime;
import com.bytedance.ies.nle.editor_jni.INLEBrushSaveCallback;
import com.bytedance.ies.nle.editor_jni.INLEListenerCommon;
import com.bytedance.ies.nle.editor_jni.INLEListenerFirstFrame;
import com.bytedance.ies.nle.editor_jni.INLEPlayer;
import com.bytedance.ies.nle.editor_jni.LogLevel;
import com.bytedance.ies.nle.editor_jni.NLEBrushRuntimeController;
import com.bytedance.ies.nle.editor_jni.NLEBrushSaveCallbackWrapper;
import com.bytedance.ies.nle.editor_jni.NLEEditor;
import com.bytedance.ies.nle.editor_jni.NLEEditorListener;
import com.bytedance.ies.nle.editor_jni.NLELoggerListener;
import com.bytedance.ies.nle.editor_jni.NLEMediaConfig;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLEPlayerState;
import com.bytedance.ies.nle.editor_jni.NLEResType;
import com.bytedance.ies.nle.editor_jni.NLEResourceAV;
import com.bytedance.ies.nle.editor_jni.NLESegmentAudio;
import com.bytedance.ies.nle.editor_jni.NLESegmentVideo;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.ies.nle.mediapublic.NLEPlayerPublic;
import com.bytedance.ies.nle.mediapublic.nlesession.NLEMediaSessionPublic;
import com.bytedance.ies.nleeditor.NLE;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.services.camera.MomentShootInfo;
import com.ss.android.ugc.aweme.services.social.closefriends.IMomentEdit;
import com.ss.android.ugc.closefriends.editor.MomentEdit;
import com.ss.android.vesdk.VEUtils;
import io.reactivex.Observable;
import java.util.concurrent.TimeUnit;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;

/* loaded from: classes19.dex */
public final class MomentEdit implements IMomentEdit {
    public NLEMediaSessionPublic LIZ;
    public final NLEEditor LIZIZ;
    public C1114900f0f LIZJ;
    public Function1<? super Boolean, Unit> LIZLLL;

    public MomentEdit() {
        int i = C1114830f0Y.LIZ;
        NLEEditor nLEEditor = new NLEEditor();
        nLEEditor.LJIIIZ().LJJLIIJ(0.5625f);
        nLEEditor.LJIIIZ().LJJLIIJ(1.0f);
        this.LIZIZ = nLEEditor;
    }

    @Override // com.ss.android.ugc.aweme.services.social.closefriends.IMomentEdit
    public final void destroy() {
        NLEMediaSessionPublic nLEMediaSessionPublic = this.LIZ;
        if (nLEMediaSessionPublic != null) {
            C1771850w6G.LJI("Moment_Edit", "destroy");
            ((NLEPlayerPublic) nLEMediaSessionPublic.LJIIIIZZ()).destroy();
        }
    }

    @Override // com.ss.android.ugc.aweme.services.social.closefriends.IMomentEdit
    public final void pause() {
        NLEMediaSessionPublic nLEMediaSessionPublic = this.LIZ;
        if (nLEMediaSessionPublic != null) {
            C1771850w6G.LJI("Moment_Edit", "pause");
            ((NLEPlayerPublic) nLEMediaSessionPublic.LJIIIIZZ()).pause();
        }
    }

    @Override // com.ss.android.ugc.aweme.services.social.closefriends.IMomentEdit
    public final void stop() {
        NLEMediaSessionPublic nLEMediaSessionPublic = this.LIZ;
        if (nLEMediaSessionPublic != null) {
            C1771850w6G.LJI("Moment_Edit", "stop");
            ((NLEPlayerPublic) nLEMediaSessionPublic.LJIIIIZZ()).stop();
            ((NLEPlayerPublic) nLEMediaSessionPublic.LJIIIIZZ()).LLILZ();
        }
    }

    @Override // com.ss.android.ugc.aweme.services.social.closefriends.IMomentEdit
    public final void replay() {
        NLEMediaSessionPublic nLEMediaSessionPublic = this.LIZ;
        if (nLEMediaSessionPublic != null && ((NLEPlayerPublic) nLEMediaSessionPublic.LJIIIIZZ()).state() == NLEPlayerState.PAUSED) {
            C1771850w6G.LJI("Moment_Edit", "replay");
            ((NLEPlayerPublic) nLEMediaSessionPublic.LJIIIIZZ()).play();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x004e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.bytedance.ies.nle.editor_jni.NLETrackSlot LIZ() {
        /*
            r5 = this;
            com.bytedance.ies.nle.editor_jni.NLEEditor r0 = r5.LIZIZ
            com.bytedance.ies.nle.editor_jni.NLEModel r0 = r0.LJIIIZ()
            r4 = 0
            if (r0 == 0) goto L4e
            java.util.ArrayList r0 = r0.LJJLIIIJL()
            if (r0 == 0) goto L4e
            java.util.Iterator r3 = r0.iterator()
        L13:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L4c
            java.lang.Object r2 = r3.next()
            r1 = r2
            com.bytedance.ies.nle.editor_jni.NLENode r1 = (com.bytedance.ies.nle.editor_jni.NLENode) r1
            java.lang.String r0 = "brush_track_key"
            java.lang.String r1 = r1.getExtra(r0)
            java.lang.String r0 = "brush_track"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L13
        L2e:
            com.bytedance.ies.nle.editor_jni.NLETrack r2 = (com.bytedance.ies.nle.editor_jni.NLETrack) r2
            if (r2 == 0) goto L4e
            java.util.ArrayList r1 = r2.LJJLIIIJLLLLLLLZ()
            if (r1 == 0) goto L4e
            r0 = 0
            java.lang.Object r1 = kotlin.collections.CollectionsKt.getOrNull(r1, r0)
            com.bytedance.ies.nle.editor_jni.NLETrackSlot r1 = (com.bytedance.ies.nle.editor_jni.NLETrackSlot) r1
            if (r1 == 0) goto L4f
            com.bytedance.ies.nle.editor_jni.NLESegment r0 = r1.LJJLIIIJILLIZJL()
        L45:
            com.bytedance.ies.nle.editor_jni.NLESegmentBrushSticker r0 = com.bytedance.ies.nle.editor_jni.NLESegmentBrushSticker.LJIIIZ(r0)
            if (r0 == 0) goto L51
            return r1
        L4c:
            r2 = r4
            goto L2e
        L4e:
            r1 = r4
        L4f:
            r0 = r4
            goto L45
        L51:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.closefriends.editor.MomentEdit.LIZ():com.bytedance.ies.nle.editor_jni.NLETrackSlot");
    }

    public final Object LIZIZ(Continuation<? super NLEMediaSessionPublic> continuation) {
        return BuildersKt.withContext(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault(), new MomentEdit$getNewNLEExportSession$2(this, null), continuation);
    }

    @Override // com.ss.android.ugc.aweme.services.social.closefriends.IMomentEdit
    public final Observable<Bitmap> getVideoCoverBitmap(String videoFilePath) {
        Intrinsics.checkNotNullParameter(videoFilePath, "videoFilePath");
        Observable<Bitmap> observableCreate = Observable.create(new AOSubscribeS32S1000000_9(videoFilePath, 4));
        Intrinsics.checkNotNullExpressionValue(observableCreate, "create(...)");
        return observableCreate;
    }

    /* JADX WARN: Type inference failed for: r0v7, types: [X.0f0f] */
    @Override // com.ss.android.ugc.aweme.services.social.closefriends.IMomentEdit
    public final void init(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        C1771850w6G.LJI("Moment_Edit", "init");
        C1795780wir.LIZ().LJFF().initVESDK();
        NLE.LIZ.LIZIZ(false);
        NLE.LIZLLL(LogLevel.LEVEL_DEBUG);
        NLE.LJ(new NLELoggerListener() { // from class: X.0f0h
            @Override // com.bytedance.ies.nle.editor_jni.NLELoggerListener
            public final void onLog(LogLevel logLevel, String str) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("msg ");
                sb.append(str);
                C1771850w6G.LJI("Moment_Edit", StringBuilderCache.release(sb));
            }
        });
        this.LIZJ = new NLEEditorListener() { // from class: X.0f0f
            @Override // com.bytedance.ies.nle.editor_jni.NLEEditorListener
            public final void onChanged() {
                Float fValueOf;
                try {
                    MomentEdit momentEdit = this.LIZ;
                    NLEMediaSessionPublic nLEMediaSessionPublic = momentEdit.LIZ;
                    if (nLEMediaSessionPublic != null) {
                        nLEMediaSessionPublic.LJIIIZ(momentEdit.LIZIZ.LJIIIZ());
                        StringBuilder sb = new StringBuilder("onChanged:  ");
                        NLEModel nLEModelLJIIIZ = momentEdit.LIZIZ.LJIIIZ();
                        if (nLEModelLJIIIZ != null) {
                            fValueOf = Float.valueOf(nLEModelLJIIIZ.LJJJJLI());
                        } else {
                            fValueOf = null;
                        }
                        sb.append(fValueOf);
                        C1771850w6G.LJI("Moment_Edit", sb.toString());
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.clo.ed.MomentEdit$init$1", "ocha1", "java/lang/Throwable", ProfileManager.VERSION);
                    C1771850w6G.LJI("Moment_Edit", "NLEEditorListener exception: " + th);
                }
            }
        };
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [X.0eeW] */
    @Override // com.ss.android.ugc.aweme.services.social.closefriends.IMomentEdit
    public final Object saveBrushToPng(String str, Continuation<? super Boolean> continuation) {
        INLEPlayer iNLEPlayerLJIIIIZZ;
        INLEBrushRuntime iNLEBrushRuntimeLJIIL;
        int iLJIIJ;
        final SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation));
        NLETrackSlot nLETrackSlotLIZ = LIZ();
        if (nLETrackSlotLIZ == null) {
            Boolean boolBoxBoolean = Boxing.boxBoolean(false);
            Result.m1866constructorimpl(boolBoxBoolean);
            safeContinuation.resumeWith(boolBoxBoolean);
        } else {
            NLEMediaSessionPublic nLEMediaSessionPublic = this.LIZ;
            if (nLEMediaSessionPublic != null && (iNLEBrushRuntimeLJIIL = nLEMediaSessionPublic.LJIIL()) != null) {
                String uuid = nLETrackSlotLIZ.getUUID();
                final ?? r2 = new INLEBrushSaveCallback() { // from class: X.0eeW
                    @Override // com.bytedance.ies.nle.editor_jni.INLEBrushSaveCallback
                    public final void LIZ(boolean z) {
                        Boolean boolValueOf = Boolean.valueOf(z);
                        Continuation<Boolean> continuation2 = safeContinuation;
                        Result.m1866constructorimpl(boolValueOf);
                        continuation2.resumeWith(boolValueOf);
                    }
                };
                C1114530f04 c1114530f04 = (C1114530f04) iNLEBrushRuntimeLJIIL;
                NLEBrushRuntimeController nLEBrushRuntimeControllerLLD = c1114530f04.LLD();
                if (nLEBrushRuntimeControllerLLD == null) {
                    iLJIIJ = -1;
                } else {
                    NLEBrushSaveCallbackWrapper nLEBrushSaveCallbackWrapper = new NLEBrushSaveCallbackWrapper() { // from class: X.0f0N
                        @Override // com.bytedance.ies.nle.editor_jni.NLEBrushSaveCallbackWrapper
                        public final void onDone(String str2, boolean z) {
                            r2.LIZ(z);
                        }
                    };
                    c1114530f04.LJ = nLEBrushSaveCallbackWrapper;
                    iLJIIJ = nLEBrushRuntimeControllerLLD.LJIIJ(uuid, str, nLEBrushSaveCallbackWrapper);
                }
                Boxing.boxInt(iLJIIJ);
            } else {
                Boolean boolBoxBoolean2 = Boxing.boxBoolean(false);
                Result.m1866constructorimpl(boolBoxBoolean2);
                safeContinuation.resumeWith(boolBoxBoolean2);
            }
            NLEMediaSessionPublic nLEMediaSessionPublic2 = this.LIZ;
            if (nLEMediaSessionPublic2 != null && (iNLEPlayerLJIIIIZZ = nLEMediaSessionPublic2.LJIIIIZZ()) != null) {
                Boxing.boxInt(((NLEPlayerPublic) iNLEPlayerLJIIIIZZ).LLIL());
            }
        }
        Object orThrow = safeContinuation.getOrThrow();
        if (orThrow == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return orThrow;
    }

    @Override // com.ss.android.ugc.aweme.services.social.closefriends.IMomentEdit
    public final String saveToSystemAlbumFile(String str, String str2, boolean z) {
        return C1795780wir.LIZ().LIZJ().saveToSystemAlbumFile(str, str2, z);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x00ae  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZLLL(android.graphics.Bitmap r7, java.lang.String r8, kotlin.coroutines.Continuation<? super com.bytedance.ies.nle.editor_jni.NLETrack> r9) {
        /*
            r6 = this;
            boolean r0 = r9 instanceof com.ss.android.ugc.closefriends.editor.MomentEdit$saveTextToPngSticker$1
            if (r0 == 0) goto Lae
            r5 = r9
            com.ss.android.ugc.closefriends.editor.MomentEdit$saveTextToPngSticker$1 r5 = (com.ss.android.ugc.closefriends.editor.MomentEdit$saveTextToPngSticker$1) r5
            int r2 = r5.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto Lae
            int r2 = r2 - r1
            r5.label = r2
        L12:
            java.lang.Object r4 = r5.result
            java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r5.label
            r2 = 0
            r0 = 1
            if (r1 == 0) goto L8a
            if (r1 != r0) goto Lb5
            java.lang.Object r8 = r5.L$1
            java.lang.String r8 = (java.lang.String) r8
            java.lang.Object r5 = r5.L$0
            com.ss.android.ugc.closefriends.editor.MomentEdit r5 = (com.ss.android.ugc.closefriends.editor.MomentEdit) r5
            kotlin.ResultKt.throwOnFailure(r4)
        L2b:
            com.bytedance.ies.nle.editor_jni.NLEEditor r0 = r5.LIZIZ
            com.bytedance.ies.nle.editor_jni.NLEModel r4 = r0.LJIIIZ()
            if (r4 == 0) goto L89
            com.bytedance.ies.nle.editor_jni.NLETrackSlot r3 = new com.bytedance.ies.nle.editor_jni.NLETrackSlot
            r3.<init>()
            int r0 = r4.LJJJJZI()
            int r0 = r0 + 1
            r3.LJJIIJ(r0)
            r0 = 0
            r3.LJJIJLIJ(r0)
            long r0 = r4.LJJJLZIJ()
            r3.LJJIII(r0)
            com.bytedance.ies.nle.editor_jni.NLESegmentImageSticker r2 = new com.bytedance.ies.nle.editor_jni.NLESegmentImageSticker
            r2.<init>()
            com.bytedance.ies.nle.editor_jni.NLEResourceNode r1 = new com.bytedance.ies.nle.editor_jni.NLEResourceNode
            r1.<init>()
            r1.LJIILJJIL(r8)
            com.bytedance.ies.nle.editor_jni.NLEResType r0 = com.bytedance.ies.nle.editor_jni.NLEResType.IMAGE
            r1.LJIJ(r0)
            r2.LJIIJJI(r1)
            r3.LJLIIL(r2)
            r0 = 0
            r3.LJJIL(r0)
            r3.LJJIZ(r0)
            r0 = 1065353216(0x3f800000, float:1.0)
            r3.LJJIJIIJIL(r0)
            r3.LJJIJIIJI(r0)
            com.bytedance.ies.nle.editor_jni.NLETrack r2 = new com.bytedance.ies.nle.editor_jni.NLETrack
            r2.<init>()
            com.bytedance.ies.nle.editor_jni.NLETrackType r0 = com.bytedance.ies.nle.editor_jni.NLETrackType.STICKER
            r2.LJLIIL(r0)
            r2.LJJJJ(r3)
            r4.LJJJI(r2)
            com.bytedance.ies.nle.editor_jni.NLEEditor r0 = r5.LIZIZ
            r0.LIZJ()
        L89:
            return r2
        L8a:
            kotlin.ResultKt.throwOnFailure(r4)
            r5.L$0 = r6
            r5.L$1 = r8
            r5.label = r0
            kotlinx.coroutines.CoroutineDispatcher r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()
            com.ss.android.ugc.closefriends.editor.MomentEdit$saveTextToPng$2 r0 = new com.ss.android.ugc.closefriends.editor.MomentEdit$saveTextToPng$2
            r0.<init>(r7, r8, r2)
            java.lang.Object r1 = kotlinx.coroutines.BuildersKt.withContext(r1, r0, r5)
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r1 == r0) goto La8
            kotlin.Unit r1 = kotlin.Unit.INSTANCE
        La8:
            if (r1 != r3) goto Lab
            return r3
        Lab:
            r5 = r6
            goto L2b
        Lae:
            com.ss.android.ugc.closefriends.editor.MomentEdit$saveTextToPngSticker$1 r5 = new com.ss.android.ugc.closefriends.editor.MomentEdit$saveTextToPngSticker$1
            r5.<init>(r6, r9)
            goto L12
        Lb5:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.closefriends.editor.MomentEdit.LIZLLL(android.graphics.Bitmap, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x00f7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZJ(int r10, int r11, java.lang.String r12, kotlin.coroutines.Continuation r13) {
        /*
            Method dump skipped, instructions count: 264
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.closefriends.editor.MomentEdit.LIZJ(int, int, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // com.ss.android.ugc.aweme.services.social.closefriends.IMomentEdit
    public final void play(MomentShootInfo shootInfo, SurfaceView surfaceView, ViewGroup surfaceParent, ImageView imageView, Function1<? super Boolean, Unit> function1) {
        float fIntValue;
        VEUtils.VEVideoFileInfo videoFileInfo;
        int i;
        Intrinsics.checkNotNullParameter(shootInfo, "shootInfo");
        Intrinsics.checkNotNullParameter(surfaceView, "surfaceView");
        Intrinsics.checkNotNullParameter(surfaceParent, "surfaceParent");
        VEUtils.VEAudioFileInfo audioFileInfo = null;
        if (this.LIZ == null) {
            C1771850w6G.LJI("Moment_Edit", "new NLEMediaSessionPublic");
            NLEMediaConfig nLEMediaConfig = new NLEMediaConfig();
            nLEMediaConfig.LJIIZILJ("moment");
            this.LIZ = C756850Tfk.LIZ(nLEMediaConfig, surfaceView, null);
        }
        this.LIZLLL = function1;
        final NLEMediaSessionPublic nLEMediaSessionPublic = this.LIZ;
        if (nLEMediaSessionPublic != null) {
            NLEEditor nLEEditor = this.LIZIZ;
            ((NLEPlayerPublic) nLEMediaSessionPublic.LJIIIIZZ()).P0(new INLEListenerCommon() { // from class: X.0eaC
                @Override // com.bytedance.ies.nle.editor_jni.INLEListenerCommon
                public final void LLIIIL(int i2, long j, float f, String str) {
                    if (i2 == 4116) {
                        ((C1114540f05) nLEMediaSessionPublic.LJFF()).LJIIL(true);
                        ((NLEPlayerPublic) nLEMediaSessionPublic.LJIIIIZZ()).play();
                    }
                }
            });
            ((NLEPlayerPublic) nLEMediaSessionPublic.LJIIIIZZ()).X0(new INLEListenerFirstFrame() { // from class: X.0f0j
                @Override // com.bytedance.ies.nle.editor_jni.INLEListenerFirstFrame
                public final void LJIILLIIL() {
                    C1771850w6G.LJI("Moment_Edit", "first frame played");
                    Function1<? super Boolean, Unit> function12 = this.a.LIZLLL;
                    if (function12 != null) {
                        function12.invoke(Boolean.TRUE);
                    }
                }
            });
            nLEEditor.LJIIIZ().LJJLIIJ(1.0f);
            Integer canvasWidth = shootInfo.getCanvasWidth();
            float fIntValue2 = 1080.0f;
            if (canvasWidth != null) {
                fIntValue = canvasWidth.intValue();
            } else {
                fIntValue = 1080.0f;
            }
            Integer canvasHeight = shootInfo.getCanvasHeight();
            if (canvasHeight != null) {
                fIntValue2 = canvasHeight.intValue();
            }
            nLEEditor.LJIIIZ().LJJLIIJ(fIntValue / fIntValue2);
            nLEEditor.LJIIIZ().setExtra("Canvas_Width", String.valueOf((int) fIntValue));
            StringBuilder sb = StringBuilderCache.get();
            sb.append("play: ");
            sb.append(nLEEditor.LJIIIZ().LJJJJLI());
            sb.append(", surface width : ");
            sb.append(surfaceView.getWidth());
            sb.append(", surface height : ");
            sb.append(surfaceView.getHeight());
            C1771850w6G.LJI("Moment_Edit", StringBuilderCache.release(sb));
            C1114900f0f c1114900f0f = this.LIZJ;
            if (c1114900f0f != null) {
                nLEEditor.addConsumer(c1114900f0f);
            }
            String videoPath = shootInfo.getVideoPath();
            if (videoPath != null) {
                videoFileInfo = VEUtils.getVideoFileInfo(videoPath);
            } else {
                videoFileInfo = null;
            }
            NLETrackSlot nLETrackSlot = new NLETrackSlot();
            NLESegmentVideo nLESegmentVideo = new NLESegmentVideo();
            NLEResourceAV nLEResourceAV = new NLEResourceAV();
            nLEResourceAV.LJIJ(NLEResType.VIDEO);
            if (videoFileInfo != null) {
                nLEResourceAV.LJIIJJI(TimeUnit.MILLISECONDS.toMicros(videoFileInfo.duration));
                nLEResourceAV.LJIILIIL(videoFileInfo.height);
                nLEResourceAV.LJIJI(videoFileInfo.width);
                nLEResourceAV.LJIILJJIL(shootInfo.getVideoPath());
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("video height : ");
                sb2.append(videoFileInfo.height);
                sb2.append(" , width : ");
                sb2.append(videoFileInfo.width);
                sb2.append(", videoPath: ");
                sb2.append(nLEResourceAV.LJ());
                C1771850w6G.LJI("Moment_Edit", StringBuilderCache.release(sb2));
            }
            nLESegmentVideo.setAVFile(nLEResourceAV);
            nLESegmentVideo.setTimeClipStart(0L);
            if (videoFileInfo != null) {
                nLESegmentVideo.setTimeClipEnd(TimeUnit.MILLISECONDS.toMicros(videoFileInfo.duration));
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("video duration :");
                sb3.append(videoFileInfo.duration);
                C1771850w6G.LJI("Moment_Edit", StringBuilderCache.release(sb3));
            }
            nLESegmentVideo.setKeepTone(true);
            nLETrackSlot.LJLIIL(nLESegmentVideo);
            nLETrackSlot.LJJIJLIJ(0L);
            NLETrack nLETrack = new NLETrack();
            nLETrack.LJLIL(true);
            nLETrack.LJJJJ(nLETrackSlot);
            nLEEditor.LJIIIZ().LJJJIL();
            nLEEditor.LJIIIZ().LJJJI(nLETrack);
            NLEModel nLEModelLJIIIZ = nLEEditor.LJIIIZ();
            if (videoFileInfo != null) {
                i = videoFileInfo.width;
            } else {
                i = 1080;
            }
            nLEModelLJIIIZ.setExtra("Canvas_Width", String.valueOf(i));
            String audioPath = shootInfo.getAudioPath();
            if (audioPath != null) {
                audioFileInfo = VEUtils.getAudioFileInfo(audioPath);
            }
            NLETrackSlot nLETrackSlot2 = new NLETrackSlot();
            NLESegmentAudio nLESegmentAudio = new NLESegmentAudio();
            NLEResourceAV nLEResourceAV2 = new NLEResourceAV();
            nLEResourceAV2.LJIJ(NLEResType.AUDIO);
            if (audioFileInfo != null) {
                nLEResourceAV2.LJIIJJI(TimeUnit.MILLISECONDS.toMicros(audioFileInfo.duration));
                nLEResourceAV2.LJIILJJIL(shootInfo.getAudioPath());
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("audioPath: ");
                sb4.append(nLEResourceAV2.LJ());
                C1771850w6G.LJI("Moment_Edit", StringBuilderCache.release(sb4));
            }
            nLESegmentAudio.setAVFile(nLEResourceAV2);
            nLESegmentAudio.setTimeClipStart(0L);
            if (audioFileInfo != null) {
                nLESegmentAudio.setTimeClipEnd(TimeUnit.MILLISECONDS.toMicros(audioFileInfo.duration));
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("audio duration :");
                sb5.append(audioFileInfo.duration);
                C1771850w6G.LJI("Moment_Edit", StringBuilderCache.release(sb5));
            }
            nLESegmentAudio.setKeepTone(true);
            nLETrackSlot2.LJLIIL(nLESegmentAudio);
            nLETrackSlot2.LJJIJLIJ(0L);
            NLETrack nLETrack2 = new NLETrack();
            nLETrack2.LJLIL(false);
            nLETrack2.LJJJJ(nLETrackSlot2);
            nLEEditor.LJIIIZ().LJJJI(nLETrack2);
            nLEEditor.LIZJ();
            ((C1114520f03) nLEMediaSessionPublic.LJI()).LJJJLZIJ();
            ((NLEPlayerPublic) nLEMediaSessionPublic.LJIIIIZZ()).prepare();
        }
    }
}
