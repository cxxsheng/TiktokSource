package com.ss.android.ugc.gamora.editor;

import X.C0TUH;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.shortvideo.edit.CompileProbeResult;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final /* synthetic */ class CompileProbe$tryInitData$tryInitStateMachine$3 extends FunctionReferenceImpl implements Function1<CompileProbeResult, Unit> {
    public final /* synthetic */ VideoPublishEditModel $videoModel;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CompileProbe$tryInitData$tryInitStateMachine$3(VideoPublishEditModel videoPublishEditModel) {
        super(1, Intrinsics.Kotlin.class, "onResult", "tryInitData$onResult(Lcom/ss/android/ugc/aweme/shortvideo/edit/VideoPublishEditModel;Lcom/ss/android/ugc/aweme/shortvideo/edit/CompileProbeResult;)V", 0);
        this.$videoModel = videoPublishEditModel;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(CompileProbeResult compileProbeResult) {
        invoke2(compileProbeResult);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(CompileProbeResult p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        VideoPublishEditModel videoPublishEditModel = this.$videoModel;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onResult: ");
        sb.append(p0);
        C0TUH.LIZIZ(StringBuilderCache.release(sb), true);
        videoPublishEditModel.compileProbeResult = p0;
    }
}
