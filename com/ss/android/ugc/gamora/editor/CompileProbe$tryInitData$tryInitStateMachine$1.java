package com.ss.android.ugc.gamora.editor;

import X.C0TUH;
import Y.AConsumerS137S0100000_50;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.shortvideo.edit.CompileProbeConfig;
import com.ss.android.ugc.aweme.shortvideo.edit.CompileProbeResult;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.edit.model.EditPreviewInfo;
import com.ss.android.ugc.aweme.shortvideo.edit.model.EditVideoSegment;
import com.ss.android.ugc.aweme.shortvideo.publish.Resolution;
import com.ss.android.ugc.aweme.videoquality.processor2.EditStageAllSceneVideoSizeProcessor;
import com.ss.android.ugc.gamora.editor.CompileProbe;
import com.ss.android.vesdk.VEEditor;
import io.reactivex.Single;
import io.reactivex.SingleEmitter;
import io.reactivex.SingleOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS934S0100000_50;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes47.dex */
public final /* synthetic */ class CompileProbe$tryInitData$tryInitStateMachine$1 extends FunctionReferenceImpl implements Function0<Unit> {
    public final /* synthetic */ Ref.ObjectRef<Disposable> $startTask;
    public final /* synthetic */ VideoPublishEditModel $videoModel;
    public final /* synthetic */ CompileProbe this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CompileProbe$tryInitData$tryInitStateMachine$1(Ref.ObjectRef<Disposable> objectRef, VideoPublishEditModel videoPublishEditModel, CompileProbe compileProbe) {
        super(0, Intrinsics.Kotlin.class, "realStart", "tryInitData$realStart(Lkotlin/jvm/internal/Ref$ObjectRef;Lcom/ss/android/ugc/aweme/shortvideo/edit/VideoPublishEditModel;Lcom/ss/android/ugc/gamora/editor/CompileProbe;)V", 0);
        this.$startTask = objectRef;
        this.$videoModel = videoPublishEditModel;
        this.this$0 = compileProbe;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r0v9, types: [T, io.reactivex.disposables.Disposable] */
    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        Ref.ObjectRef<Disposable> objectRef = this.$startTask;
        final VideoPublishEditModel videoPublishEditModel = this.$videoModel;
        final CompileProbe compileProbe = this.this$0;
        C0TUH.LIZIZ("Start", true);
        final Ref.LongRef longRef = new Ref.LongRef();
        Single singleCreate = Single.create(new SingleOnSubscribe() { // from class: X.1FbO
            @Override // io.reactivex.SingleOnSubscribe
            public final void subscribe(final SingleEmitter<CompileProbeResult> it) {
                String videoPath;
                List<EditVideoSegment> videoList;
                EditVideoSegment editVideoSegment;
                Intrinsics.checkNotNullParameter(it, "it");
                VEEditor.cancelCompileProbe();
                longRef.element = System.currentTimeMillis();
                EditPreviewInfo previewInfo = videoPublishEditModel.getPreviewInfo();
                if (previewInfo == null || (videoList = previewInfo.getVideoList()) == null || (editVideoSegment = videoList.get(0)) == null || (videoPath = editVideoSegment.getVideoPath()) == null) {
                    videoPath = "";
                }
                EditStageAllSceneVideoSizeProcessor editStageAllSceneVideoSizeProcessorLIZ = C756530TfE.LIZ(videoPublishEditModel, false);
                Resolution resolution = new Resolution(editStageAllSceneVideoSizeProcessorLIZ.getCompileVideoWidth(), editStageAllSceneVideoSizeProcessorLIZ.getCompileVideoHeight());
                String strLIZ = C011W.LIZ();
                Resolution resolutionLIZ = resolution.LIZ(1080, 1920);
                Intrinsics.checkNotNull(strLIZ);
                C2314171FbQ c2314171FbQ = new C2314171FbQ(resolutionLIZ, strLIZ);
                Resolution resolution2 = c2314171FbQ.LIZ;
                String str = c2314171FbQ.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("videoPath:");
                sb.append(videoPath);
                sb.append(" outputWidth:");
                sb.append(resolution2.LIZ);
                sb.append(" outputHeight:");
                sb.append(resolution2.LIZIZ);
                C0TUH.LIZIZ(StringBuilderCache.release(sb), false);
                String strLIZIZ = C0R9P.LIZIZ();
                int i = resolution2.LIZ;
                int i2 = resolution2.LIZIZ;
                CompileProbeConfig compileProbeConfig = compileProbe.LIZ;
                Intrinsics.checkNotNull(compileProbeConfig);
                long startPointMs = compileProbeConfig.getStartPointMs();
                CompileProbeConfig compileProbeConfig2 = compileProbe.LIZ;
                Intrinsics.checkNotNull(compileProbeConfig2);
                long endPointMs = compileProbeConfig2.getEndPointMs();
                CompileProbeConfig compileProbeConfig3 = compileProbe.LIZ;
                Intrinsics.checkNotNull(compileProbeConfig3);
                int probeType = compileProbeConfig3.getProbeType();
                CompileProbeConfig compileProbeConfig4 = compileProbe.LIZ;
                Intrinsics.checkNotNull(compileProbeConfig4);
                int bitrateStrategy = compileProbeConfig4.getBitrateStrategy();
                final CompileProbe compileProbe2 = compileProbe;
                final VideoPublishEditModel videoPublishEditModel2 = videoPublishEditModel;
                final Ref.LongRef longRef2 = longRef;
                final int iCompileProbe = VEEditor.compileProbe(videoPath, strLIZIZ, i, i2, startPointMs, endPointMs, str, probeType, bitrateStrategy, new InterfaceC1755930vga() { // from class: X.1FbP
                    @Override // X.InterfaceC1755930vga
                    public final void LIZ(final int i3, int i4, float f, float f2, int i5, int i6, int i7, int i8, int i9, float f3, int i10, int i11, double d) {
                        if (i3 != -10000) {
                            if (i3 != 0) {
                                it.tryOnError(new CompileProbe.CompileException(new AbstractC2314241FbX(i3) { // from class: X.1Fbc
                                }));
                                return;
                            }
                            SingleEmitter<CompileProbeResult> singleEmitter = it;
                            CompileProbeResult.ResultStatus resultStatus = new CompileProbeResult.ResultStatus(CompileProbeResult.State.SUCCESS, i3, 0, "");
                            int iCurrentTimeMillis = (int) (System.currentTimeMillis() - longRef2.element);
                            CompileProbeConfig compileProbeConfig5 = compileProbe2.LIZ;
                            Intrinsics.checkNotNull(compileProbeConfig5);
                            int bitrateStrategy2 = compileProbeConfig5.getBitrateStrategy();
                            CompileProbeConfig compileProbeConfig6 = compileProbe2.LIZ;
                            Intrinsics.checkNotNull(compileProbeConfig6);
                            singleEmitter.onSuccess(new CompileProbeResult(resultStatus, new CompileProbeResult.ResultData(iCurrentTimeMillis, f2, f3, i5, i8, i9, i7, i6, i10, i11, d, i4, f, bitrateStrategy2, compileProbeConfig6.getBitrateRange(), -1.0f, -1.0f)));
                            return;
                        }
                        it.tryOnError(new CompileProbe.CompileException(new AbstractC2314251FbY(i3) { // from class: X.1Fba
                        }));
                        videoPublishEditModel2.setIsRemoteVideoHasEdit(true);
                    }
                });
                if (iCompileProbe != 0) {
                    it.tryOnError(new CompileProbe.CompileException(new AbstractC2314241FbX(iCompileProbe) { // from class: X.1Fbb
                    }));
                }
            }
        });
        Intrinsics.checkNotNullExpressionValue(singleCreate, "create(...)");
        objectRef.element = singleCreate.subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS137S0100000_50((Function1) new ALambdaS934S0100000_50(compileProbe, 265), 56), new AConsumerS137S0100000_50((Function1) new ALambdaS934S0100000_50(compileProbe, 266), 56));
    }
}
