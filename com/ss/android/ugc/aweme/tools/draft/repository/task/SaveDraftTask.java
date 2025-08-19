package com.ss.android.ugc.aweme.tools.draft.repository.task;

import X.C0SA3;
import X.C1628920sNj;
import X.C426320Ggt;
import X.C426380Ggz;
import X.C426470Gh8;
import X.C426560GhH;
import X.InterfaceC426440Gh5;
import Y.AActionS575S0100000_9;
import Y.AConsumerS97S0100000_9;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.nleeditor.NLE;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.draft.model.DraftSaveFrom;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.tools.draft.repository.DraftPathService;
import com.ss.android.ugc.aweme.tools.draft.repository.DraftRepositoryUtilsKt;
import com.ss.android.ugc.aweme.tools.draft.repository.HandlerCenter;
import io.reactivex.Completable;
import io.reactivex.Single;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.BiConsumer;
import io.reactivex.schedulers.Schedulers;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.AFLambdaS362S0000000_9;
import kotlin.jvm.internal.ALambdaS232S0300000_9;
import kotlin.jvm.internal.ALambdaS26S0200100_9;
import kotlin.jvm.internal.ALambdaS482S0200000_9;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.ALambdaS946S0100000_9;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class SaveDraftTask {
    public final C426320Ggt<VideoPublishEditModel> LIZ;
    public final AwemeDraft LIZIZ;
    public final boolean LIZJ;
    public final DraftPathService LIZLLL;
    public final Lazy LJ;
    public final Lazy LJFF;

    public final C426560GhH LIZ() {
        return (C426560GhH) this.LJ.getValue();
    }

    static {
        NLE.LIZ.LIZIZ(false);
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_ExcludeSoLoadLancet_loadLibrary("CutSameConsumerJni");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_ExcludeSoLoadLancet_loadLibrary("CutSameJni");
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.dr.rep.ta.SaveDraftTask", "<clinit>", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    public final Completable LIZIZ() {
        Single<List<C426470Gh8<InterfaceC426440Gh5>>> singleJust;
        DraftSaveFrom draftSaveFrom = this.LIZ.LIZ;
        C426560GhH c426560GhHLIZ = LIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(draftSaveFrom);
        sb.append(" start save: creation id = ");
        sb.append(this.LIZIZ.LJJIII());
        c426560GhHLIZ.LIZJ(StringBuilderCache.release(sb));
        C426380Ggz.LIZIZ(draftSaveFrom, this.LIZIZ);
        long jCurrentTimeMillis = System.currentTimeMillis();
        C426320Ggt<VideoPublishEditModel> c426320Ggt = this.LIZ;
        AFLambdaS362S0000000_9 aFLambdaS362S0000000_9 = AFLambdaS362S0000000_9.get$arr$(456);
        if (c426320Ggt != null) {
            C426560GhH c426560GhHLIZ2 = LIZ();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("start copy: creation id = ");
            sb2.append(this.LIZIZ.LJJIII());
            c426560GhHLIZ2.LIZJ(StringBuilderCache.release(sb2));
            Single singleAndThen = Completable.fromAction(new AActionS575S0100000_9(this, 7)).andThen(new C1628920sNj(HandlerCenter.LIZLLL(c426320Ggt)));
            Intrinsics.checkNotNullExpressionValue(singleAndThen, "andThen(...)");
            singleJust = DraftRepositoryUtilsKt.LIZIZ(singleAndThen, c426320Ggt).doOnSuccess(new AConsumerS97S0100000_9((Function1) new ALambdaS482S0200000_9(this, (SaveDraftTask) c426320Ggt, (C426320Ggt<VideoPublishEditModel>) 163), 85));
            Intrinsics.checkNotNullExpressionValue(singleJust, "doOnSuccess(...)");
        } else {
            singleJust = Single.just(CollectionsKt__CollectionsKt.emptyList());
            Intrinsics.checkNotNullExpressionValue(singleJust, "just(...)");
        }
        Single<List<C426470Gh8<InterfaceC426440Gh5>>> singleDoOnSuccess = singleJust.subscribeOn(Schedulers.io()).doOnSuccess(new AConsumerS97S0100000_9((Function1) new ALambdaS232S0300000_9((C426320Ggt) c426320Ggt, (C426320Ggt<VideoPublishEditModel>) this, (SaveDraftTask) aFLambdaS362S0000000_9, (Function1<? super String, Unit>) 61), 85));
        Intrinsics.checkNotNullExpressionValue(singleDoOnSuccess, "doOnSuccess(...)");
        Single<List<C426470Gh8<InterfaceC426440Gh5>>> singleDoOnSuccess2 = singleDoOnSuccess.doOnSuccess(new AConsumerS97S0100000_9((Function1) new ALambdaS893S0100000_9(this, 729), 85)).doOnSuccess(new AConsumerS97S0100000_9((Function1) new ALambdaS482S0200000_9(draftSaveFrom, this, 164), 85)).doOnSuccess(new AConsumerS97S0100000_9((Function1) new ALambdaS482S0200000_9(this, draftSaveFrom, 165), 85));
        final ALambdaS946S0100000_9 aLambdaS946S0100000_9 = new ALambdaS946S0100000_9(this, 60);
        Completable completableIgnoreElement = singleDoOnSuccess2.doOnEvent(new BiConsumer(aLambdaS946S0100000_9) { // from class: X.0Ghj
            public final /* synthetic */ Function2 a;

            {
                Intrinsics.checkNotNullParameter(aLambdaS946S0100000_9, "function");
                this.a = aLambdaS946S0100000_9;
            }

            @Override // io.reactivex.functions.BiConsumer
            public final /* synthetic */ void accept(Object obj, Object obj2) {
                this.a.invoke(obj, obj2);
            }
        }).observeOn(AndroidSchedulers.mainThread()).doOnError(new AConsumerS97S0100000_9((Function1) new ALambdaS26S0200100_9(this, draftSaveFrom, jCurrentTimeMillis, 7), 85)).doOnSuccess(new AConsumerS97S0100000_9((Function1) new ALambdaS26S0200100_9(this, draftSaveFrom, jCurrentTimeMillis, 8), 85)).ignoreElement();
        Intrinsics.checkNotNullExpressionValue(completableIgnoreElement, "ignoreElement(...)");
        return completableIgnoreElement;
    }

    public SaveDraftTask(C426320Ggt<VideoPublishEditModel> params) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.LIZ = params;
        AwemeDraft awemeDraftLIZ = params.LIZIZ;
        awemeDraftLIZ = awemeDraftLIZ == null ? C0SA3.LIZ(params.LIZJ) : awemeDraftLIZ;
        this.LIZIZ = awemeDraftLIZ;
        this.LIZJ = true;
        this.LIZLLL = DraftPathService.Companion.LIZ(awemeDraftLIZ);
        this.LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(673));
        this.LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(672));
    }
}
