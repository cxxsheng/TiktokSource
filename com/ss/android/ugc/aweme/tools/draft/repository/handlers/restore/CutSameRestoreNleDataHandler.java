package com.ss.android.ugc.aweme.tools.draft.repository.handlers.restore;

import X.C426490GhA;
import X.C429090GlM;
import X.InterfaceC426510GhC;
import Y.AOSubscribeS48S0201000_18;
import android.content.Context;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.ies.nle.editor_jni.INLETemplateMattingServiceCallback;
import com.bytedance.ies.nle.editor_jni.NLEEditor;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLETemplateMattingService;
import com.bytedance.ies.nle.editor_jni.NLETemplateModel;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.edit.smartmovie.CutsameResourceHelper;
import com.ss.android.ugc.aweme.tools.draft.utils.DraftMobUtils;
import com.ss.ugc.effectplatform.algorithm.AlgorithmResourceManager;
import com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener;
import com.ss.ugc.effectplatform.model.ExceptionResult;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes11.dex */
public final class CutSameRestoreNleDataHandler implements InterfaceC426510GhC {
    public final NLEEditor LIZ;

    @Override // X.InterfaceC426510GhC
    public final void LIZJ() {
    }

    public final NLEModel LJ() {
        CutsameResourceHelper.LIZ();
        NLEModel nLEModelLJIIIZ = this.LIZ.LJIIIZ();
        Intrinsics.checkNotNullExpressionValue(nLEModelLJIIIZ, "getModel(...)");
        return nLEModelLJIIIZ;
    }

    @Override // X.InterfaceC426510GhC
    public final void LIZLLL(C426490GhA params) {
        Intrinsics.checkNotNullParameter(params, "params");
    }

    public CutSameRestoreNleDataHandler(NLEEditor nleEditor) {
        Intrinsics.checkNotNullParameter(nleEditor, "nleEditor");
        this.LIZ = nleEditor;
    }

    @Override // X.InterfaceC426510GhC
    public final C429090GlM LIZ(C426490GhA params) {
        Intrinsics.checkNotNullParameter(params, "params");
        Ref.IntRef intRef = new Ref.IntRef();
        DraftMobUtils.LJIILIIL(params.LIZ, false, "CutSameRestoreNleDataHandler-check", null);
        try {
            Lazy lazy = CutsameResourceHelper.LIZ;
            Observable observableCreate = Observable.create(new AOSubscribeS48S0201000_18(LJ(), 0, new ALambdaS888S0100000_4(intRef, 749), 0));
            Intrinsics.checkNotNullExpressionValue(observableCreate, "create(...)");
            Result.m1866constructorimpl((Pair) observableCreate.blockingFirst());
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.dr.rep.han1.res3.cut8", "chres2val3", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        DraftMobUtils.LJIILIIL(params.LIZ, true, "CutSameRestoreNleDataHandler-check", null);
        if (intRef.element == 0) {
            return C429090GlM.LJI;
        }
        return C429090GlM.LJII;
    }

    @Override // X.InterfaceC426510GhC
    public final C429090GlM LIZIZ(C426490GhA params, Function1<? super Integer, Unit> progressCallback) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(progressCallback, "progressCallback");
        Context context = params.LIZJ.get();
        if (context != null && !NetworkUtils.isNetworkAvailable(context)) {
            return new C429090GlM(-400, context.getString(R.string.__res_0x7f112683), null, true, 3, null, 48);
        }
        DraftMobUtils.LJIILIIL(params.LIZ, false, "CutSameRestoreNleDataHandler-download", null);
        try {
            Lazy lazy = CutsameResourceHelper.LIZ;
            Observable observableCreate = Observable.create(new AOSubscribeS48S0201000_18(LJ(), 3, null, 0));
            Intrinsics.checkNotNullExpressionValue(observableCreate, "create(...)");
            Result.m1866constructorimpl((Pair) observableCreate.blockingFirst());
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.dr.rep.han1.res3.cut8", "dowres2", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        try {
            Lazy lazy2 = CutsameResourceHelper.LIZ;
            final NLETemplateModel nLETemplateModelLJJZZI = NLETemplateModel.LJJZZI(LJ());
            Observable observableCreate2 = Observable.create(new ObservableOnSubscribe() { // from class: X.0TgT
                @Override // io.reactivex.ObservableOnSubscribe
                public final void subscribe(final ObservableEmitter<NLETemplateModel> it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    if (nLETemplateModelLJJZZI == null) {
                        it.tryOnError(new IllegalArgumentException("nleTemplateModel is null"));
                        return;
                    }
                    Map<String, ? extends List<String>> mapMapOf = MapsKt__MapsJVMKt.mapOf(new Pair("models", CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"tt_matting_video", "ge_seg_lv_script", "tt_pet_matting_for_jianying"})));
                    final NLETemplateModel nLETemplateModel = nLETemplateModelLJJZZI;
                    AlgorithmResourceManager.Companion.getInstance().LIZ(new String[]{""}, mapMapOf, new IEffectPlatformBaseListener<Long>() { // from class: X.0Tgb
                        @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener
                        public final void onSuccess(Long l) {
                            l.longValue();
                            Lazy lazy3 = CutsameResourceHelper.LIZ;
                            final NLETemplateModel nLETemplateModel2 = nLETemplateModel;
                            final ObservableEmitter<NLETemplateModel> observableEmitter = it;
                            NLETemplateMattingService nLETemplateMattingService = new NLETemplateMattingService(nLETemplateModel2, new INLETemplateMattingServiceCallback() { // from class: X.0Tgc
                                @Override // com.bytedance.ies.nle.editor_jni.INLETemplateMattingServiceCallback
                                public final void onSuccess() {
                                    super.onSuccess();
                                    observableEmitter.onNext(nLETemplateModel2);
                                    observableEmitter.onComplete();
                                }

                                @Override // com.bytedance.ies.nle.editor_jni.INLETemplateMattingServiceCallback
                                public final void onProgress(float f) {
                                    super.onProgress(f);
                                }

                                @Override // com.bytedance.ies.nle.editor_jni.INLETemplateMattingServiceCallback
                                public final void onError(NLETrackSlot nLETrackSlot, int i, String str) {
                                    super.onError(nLETrackSlot, i, str);
                                    observableEmitter.tryOnError(new IllegalArgumentException("nleTemplateModel is null"));
                                }
                            });
                            CutsameResourceHelper.LJFF = nLETemplateMattingService;
                            nLETemplateMattingService.LIZJ();
                            C1G59.LJIILJJIL(C433190Gry.LIZIZ, "CutsameResourceHelper", "preDownloadEffectModel fetchResourcesNeed success");
                        }

                        @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener
                        public final void onFail(Long l, ExceptionResult exception) {
                            Intrinsics.checkNotNullParameter(exception, "exception");
                            C1G59.LJIILJJIL(C433190Gry.LIZIZ, "CutsameResourceHelper", "preDownloadEffectModel fetchResourcesNeed failed");
                            it.tryOnError(new IllegalArgumentException("nleTemplateModel is null"));
                        }
                    });
                }
            });
            Intrinsics.checkNotNullExpressionValue(observableCreate2, "create(...)");
            Result.m1866constructorimpl((NLETemplateModel) observableCreate2.blockingFirst());
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.t.dr.rep.han1.res3.cut8", "dowres2", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th2));
        }
        DraftMobUtils.LJIILIIL(params.LIZ, true, "CutSameRestoreNleDataHandler-download", null);
        return C429090GlM.LJI;
    }
}
