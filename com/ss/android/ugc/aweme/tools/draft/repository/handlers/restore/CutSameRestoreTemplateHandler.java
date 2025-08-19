package com.ss.android.ugc.aweme.tools.draft.repository.handlers.restore;

import X.C0GFS;
import X.C1787100wUr;
import X.C1787160wUx;
import X.C1G59;
import X.C2268221DjV;
import X.C2325508x8;
import X.C424470Gdu;
import X.C426490GhA;
import X.C429090GlM;
import X.C762270ToU;
import X.InterfaceC426510GhC;
import X.InterfaceC770570U4m;
import android.app.Application;
import android.content.Context;
import android.text.TextUtils;
import cn.everphoto.model.EpTemplate;
import cn.everphoto.model.MergedTemplateItem;
import cn.everphoto.model.TemplateResponseItem;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.cutsame.cut_android.NLETemplateSource;
import com.bytedance.ies.cutsame.cut_android.PrepareListener;
import com.bytedance.ies.cutsame.cut_android.TemplateFilesManager;
import com.bytedance.ies.cutsame.cut_android.TemplateSource;
import com.bytedance.ies.cutsame.effectfetcher.DavinciManagerSingleton;
import com.bytedance.ies.cutsameconsumer.templatemodel.TemplateModel;
import com.bytedance.ies.nle.editor_jni.NLETemplateModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.tools.draft.repository.DraftRepositoryUtilsKt;
import com.ss.android.ugc.aweme.tools.draft.repository.handlers.restore.CutSameRestoreTemplateHandler;
import com.ss.android.ugc.aweme.tools.draft.utils.DraftMobUtils;
import com.ss.android.ugc.cut_ui.CutSource;
import com.ss.android.ugc.cut_ui.CutSourceType;
import com.ss.android.ugc.tools.utils.FileUtils;
import com.ss.ugc.aweme.creative.SmartVideoModel;
import io.reactivex.Single;
import io.reactivex.SingleEmitter;
import io.reactivex.SingleOnSubscribe;
import io.reactivex.disposables.Disposable;
import java.security.NoSuchAlgorithmException;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;
import kotlin.jvm.internal.ALambdaS184S1200000_18;
import kotlin.jvm.internal.ALambdaS534S0200000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* loaded from: classes11.dex */
public final class CutSameRestoreTemplateHandler implements InterfaceC426510GhC {
    public Disposable LIZ;
    public NLETemplateSource LIZIZ;
    public TemplateSource LIZJ;
    public TemplateResponseItem LIZLLL;
    public boolean LJ;
    public final Lazy LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(481));

    @Override // X.InterfaceC426510GhC
    public final void LIZJ() {
        TemplateSource templateSource = this.LIZJ;
        if (templateSource != null) {
            templateSource.LLJJJIL();
        }
        NLETemplateSource nLETemplateSource = this.LIZIZ;
        if (nLETemplateSource != null) {
            nLETemplateSource.LJFF();
        }
    }

    public final void LJ() {
        Disposable disposable;
        Disposable disposable2 = this.LIZ;
        if (disposable2 != null && !disposable2.isDisposed() && (disposable = this.LIZ) != null) {
            disposable.dispose();
        }
    }

    @Override // X.InterfaceC426510GhC
    public final void LIZLLL(C426490GhA params) {
        Intrinsics.checkNotNullParameter(params, "params");
    }

    @Override // X.InterfaceC426510GhC
    public final C429090GlM LIZ(C426490GhA params) {
        TemplateResponseItem cutSameInfo;
        MergedTemplateItem mergedTemplateItem;
        Intrinsics.checkNotNullParameter(params, "params");
        if (params.LIZ.LJJIJ().getSmartVideo() == null) {
            return C429090GlM.LJI;
        }
        try {
            EpTemplate epTemplate = (EpTemplate) C2325508x8.LIZIZ().fromJson(params.LIZ.LLFZ(), EpTemplate.class);
            if (epTemplate != null && (mergedTemplateItem = epTemplate.getMergedTemplateItem()) != null) {
                cutSameInfo = mergedTemplateItem.getCutSameInfo();
            } else {
                cutSameInfo = null;
            }
            this.LIZLLL = cutSameInfo;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.dr.rep.han1.res3.cut10", "chres2val3", "java/lang/Throwable", ProfileManager.VERSION);
        }
        if (this.LIZLLL != null && !this.LJ) {
            return C429090GlM.LJII;
        }
        return C429090GlM.LJI;
    }

    @Override // X.InterfaceC426510GhC
    public final C429090GlM LIZIZ(final C426490GhA params, final Function1<? super Integer, Unit> progressCallback) {
        Object objCreateFailure;
        String message;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(progressCallback, "progressCallback");
        LJ();
        Object obj = null;
        DraftMobUtils.LJIILIIL(params.LIZ, false, "CutSameRestoreTemplateHandler", null);
        try {
            objCreateFailure = (C429090GlM) Single.create(new SingleOnSubscribe() { // from class: com.ss.android.ugc.aweme.tools.draft.repository.handlers.restore.CutSameRestoreTemplateHandler$downloadResource$result$1$1
                @Override // io.reactivex.SingleOnSubscribe
                public final void subscribe(final SingleEmitter<C429090GlM> emitter) throws NoSuchAlgorithmException {
                    boolean z;
                    int iIntValue;
                    Integer intOrNull;
                    Intrinsics.checkNotNullParameter(emitter, "emitter");
                    this.LIZ.LIZ = DraftRepositoryUtilsKt.LJ(progressCallback, 60L, 1.5d, new ALambdaS534S0200000_9((SingleEmitter) emitter, (SingleEmitter<C429090GlM>) params, (C426490GhA) 46));
                    SmartVideoModel smartVideo = params.LIZ.LJJIJ().getSmartVideo();
                    if (this.LIZ.LIZLLL != null && smartVideo != null && C2268221DjV.LIZIZ() != null) {
                        final CutSameRestoreTemplateHandler cutSameRestoreTemplateHandler = this.LIZ;
                        Function3<Integer, String, String, Unit> function3 = new Function3<Integer, String, String, Unit>() { // from class: com.ss.android.ugc.aweme.tools.draft.repository.handlers.restore.CutSameRestoreTemplateHandler$downloadResource$result$1$1$failCallback$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(3);
                            }

                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Unit invoke(Integer num, String str, String str2) {
                                int iIntValue2 = num.intValue();
                                String message2 = str;
                                String logId = str2;
                                Intrinsics.checkNotNullParameter(message2, "message");
                                Intrinsics.checkNotNullParameter(logId, "logId");
                                cutSameRestoreTemplateHandler.LJ();
                                C1G59.LJI(C0GFS.LIZIZ, "template source load failed!");
                                SingleEmitter<C429090GlM> singleEmitter = emitter;
                                String str3 = (String) cutSameRestoreTemplateHandler.LJFF.getValue();
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("code : ");
                                sb.append(iIntValue2);
                                sb.append(" message: ");
                                sb.append(message2);
                                singleEmitter.onSuccess(new C429090GlM(-700, str3, StringBuilderCache.release(sb), false, 5, null, 16));
                                return Unit.INSTANCE;
                            }
                        };
                        String str = smartVideo.getSvExtra().get("template_type");
                        boolean z2 = false;
                        int iIntValue2 = 1;
                        if (!C424470Gdu.LIZ() && !TextUtils.equals(str, "NLE")) {
                            z = false;
                        } else {
                            z = true;
                        }
                        if (params.LIZ.LJJIJIL() == 1028) {
                            z2 = true;
                        }
                        String str2 = smartVideo.getSvExtra().get("lv_template_source");
                        if (str2 != null && (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(str2)) != null) {
                            iIntValue = intOrNull.intValue();
                        } else {
                            iIntValue = 1;
                        }
                        Application applicationLIZIZ = C2268221DjV.LIZIZ();
                        Intrinsics.checkNotNullExpressionValue(applicationLIZIZ, "getApplication(...)");
                        String strLIZIZ = TemplateFilesManager.LIZIZ(applicationLIZIZ, TemplateFilesManager.Directory.TEMPLATE_CACHE);
                        if (z) {
                            TemplateResponseItem templateResponseItem = this.LIZ.LIZLLL;
                            Intrinsics.checkNotNull(templateResponseItem);
                            String nleTemplateUrl = templateResponseItem.getNleTemplateUrl();
                            String strLIZ = TemplateFilesManager.LIZ(nleTemplateUrl);
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append(strLIZIZ);
                            sb.append('/');
                            sb.append(strLIZ);
                            if (FileUtils.LIZJ(StringBuilderCache.release(sb))) {
                                CutSameRestoreTemplateHandler cutSameRestoreTemplateHandler2 = this.LIZ;
                                Application applicationLIZIZ2 = C2268221DjV.LIZIZ();
                                Intrinsics.checkNotNullExpressionValue(applicationLIZIZ2, "getApplication(...)");
                                TemplateResponseItem templateResponseItem2 = this.LIZ.LIZLLL;
                                Intrinsics.checkNotNull(templateResponseItem2);
                                cutSameRestoreTemplateHandler2.LJFF(applicationLIZIZ2, nleTemplateUrl, templateResponseItem2.getNleTemplateMd5(), null, emitter);
                                return;
                            }
                            ALambdaS184S1200000_18 aLambdaS184S1200000_18 = new ALambdaS184S1200000_18(this.LIZ, strLIZ, emitter, 0);
                            if (Boolean.parseBoolean(smartVideo.getSvExtra().get("is_imuse_template"))) {
                                String str3 = smartVideo.getSvExtra().get("imuse_template_type");
                                if (str3 != null) {
                                    try {
                                        Integer intOrNull2 = StringsKt__StringNumberConversionsKt.toIntOrNull(str3);
                                        if (intOrNull2 != null) {
                                            iIntValue2 = intOrNull2.intValue();
                                        }
                                    } catch (Throwable th) {
                                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.dr.rep.han1.res3.CutSameRestoreTemplateHandler$downloadResource$result$1$1", "sub1", "java/lang/Throwable", ProfileManager.VERSION);
                                        Result.m1866constructorimpl(ResultKt.createFailure(th));
                                    }
                                }
                                Result.m1866constructorimpl(Unit.INSTANCE);
                                InterfaceC770570U4m interfaceC770570U4mLJLJJL = C2268221DjV.LIZ().LJLJJL();
                                TemplateResponseItem templateResponseItem3 = this.LIZ.LIZLLL;
                                Intrinsics.checkNotNull(templateResponseItem3);
                                interfaceC770570U4mLJLJJL.LJI(templateResponseItem3.getId(), iIntValue2, aLambdaS184S1200000_18, function3);
                                return;
                            }
                            InterfaceC770570U4m interfaceC770570U4mLJLJJL2 = C2268221DjV.LIZ().LJLJJL();
                            TemplateResponseItem templateResponseItem4 = this.LIZ.LIZLLL;
                            Intrinsics.checkNotNull(templateResponseItem4);
                            interfaceC770570U4mLJLJJL2.LJIIL(z2, templateResponseItem4.getId(), iIntValue, true, aLambdaS184S1200000_18, function3);
                            return;
                        }
                        TemplateResponseItem templateResponseItem5 = this.LIZ.LIZLLL;
                        Intrinsics.checkNotNull(templateResponseItem5);
                        String templateUrl = templateResponseItem5.getTemplateUrl();
                        String strLIZ2 = TemplateFilesManager.LIZ(templateUrl);
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append(strLIZIZ);
                        sb2.append('/');
                        sb2.append(strLIZ2);
                        if (FileUtils.LIZJ(StringBuilderCache.release(sb2))) {
                            CutSameRestoreTemplateHandler cutSameRestoreTemplateHandler3 = this.LIZ;
                            Application applicationLIZIZ3 = C2268221DjV.LIZIZ();
                            Intrinsics.checkNotNullExpressionValue(applicationLIZIZ3, "getApplication(...)");
                            TemplateResponseItem templateResponseItem6 = this.LIZ.LIZLLL;
                            Intrinsics.checkNotNull(templateResponseItem6);
                            cutSameRestoreTemplateHandler3.LJI(applicationLIZIZ3, templateUrl, templateResponseItem6.getMd5(), null, emitter);
                            return;
                        }
                        ALambdaS184S1200000_18 aLambdaS184S1200000_182 = new ALambdaS184S1200000_18(this.LIZ, strLIZ2, emitter, 1);
                        InterfaceC770570U4m interfaceC770570U4mLJLJJL3 = C2268221DjV.LIZ().LJLJJL();
                        TemplateResponseItem templateResponseItem7 = this.LIZ.LIZLLL;
                        Intrinsics.checkNotNull(templateResponseItem7);
                        interfaceC770570U4mLJLJJL3.LJIIL(z2, templateResponseItem7.getId(), iIntValue, false, aLambdaS184S1200000_182, function3);
                        return;
                    }
                    this.LIZ.LJ();
                    emitter.onSuccess(C429090GlM.LJI);
                }
            }).blockingGet();
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.dr.rep.han1.res3.cut10", "dowres2", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1873isSuccessimpl(objCreateFailure)) {
            DraftMobUtils.LJIILIIL(params.LIZ, true, "CutSameRestoreTemplateHandler", null);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            message = thM1869exceptionOrNullimpl.getMessage();
            if (message == null) {
                message = "unknown";
            }
            DraftMobUtils.LJIILIIL(params.LIZ, true, "CutSameRestoreTemplateHandler", thM1869exceptionOrNullimpl);
        } else {
            message = "";
        }
        if (!Result.m1872isFailureimpl(objCreateFailure)) {
            obj = objCreateFailure;
        }
        C429090GlM c429090GlM = (C429090GlM) obj;
        if (c429090GlM == null) {
            return new C429090GlM(-700, (String) this.LJFF.getValue(), "message: ".concat(message), false, 5, null, 16);
        }
        return c429090GlM;
    }

    public final void LJI(Context context, String str, String str2, String str3, final SingleEmitter<C429090GlM> singleEmitter) {
        TemplateSource templateSource = new TemplateSource(context, new CutSource(str, CutSourceType.URL), null, str2, str3);
        this.LIZJ = templateSource;
        Intrinsics.checkNotNull(templateSource);
        templateSource.LLJJJJJIL(new C1787100wUr(new C1787160wUx(context, null)));
        TemplateSource templateSource2 = this.LIZJ;
        Intrinsics.checkNotNull(templateSource2);
        templateSource2.LLJJ(new PrepareListener() { // from class: X.0ToT
            @Override // com.bytedance.ies.cutsame.cut_android.PrepareListener
            public final void onPreSuccess(TemplateModel templateModel) {
            }

            @Override // com.bytedance.ies.cutsame.cut_android.PrepareListener
            public final void onProgress(float f, String str4) {
            }

            @Override // com.bytedance.ies.cutsame.cut_android.PrepareListener
            public final void onSuccess(TemplateModel templateModel) {
                CutSameRestoreTemplateHandler cutSameRestoreTemplateHandler = this.LIZ;
                cutSameRestoreTemplateHandler.LJ = true;
                cutSameRestoreTemplateHandler.LJ();
                singleEmitter.onSuccess(C429090GlM.LJI);
            }

            @Override // com.bytedance.ies.cutsame.cut_android.PrepareListener
            public final void onError(int i, String str4) {
                this.LIZ.LJ();
                C1G59.LJI(C0GFS.LIZIZ, "template source load failed!");
                SingleEmitter<C429090GlM> singleEmitter2 = singleEmitter;
                String str5 = (String) this.LIZ.LJFF.getValue();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("code : ");
                sb.append(i);
                sb.append(" message: ");
                sb.append(str4);
                singleEmitter2.onSuccess(new C429090GlM(-700, str5, StringBuilderCache.release(sb), false, 5, null, 16));
            }
        });
        TemplateSource templateSource3 = this.LIZJ;
        Intrinsics.checkNotNull(templateSource3);
        templateSource3.LLJJJ();
    }

    public final void LJFF(Context context, String str, String str2, String str3, final SingleEmitter<C429090GlM> singleEmitter) {
        if (str.length() == 0) {
            singleEmitter.onSuccess(new C429090GlM(-700, (String) this.LJFF.getValue(), "code : -999 message: url empty", false, 5, null, 16));
            return;
        }
        NLETemplateSource nLETemplateSource = new NLETemplateSource(context, new CutSource(str, CutSourceType.URL), str2, str3);
        this.LIZIZ = nLETemplateSource;
        Intrinsics.checkNotNull(nLETemplateSource);
        nLETemplateSource.LJIIIIZZ(new C1787100wUr(new C1787160wUx(context, null)));
        NLETemplateSource nLETemplateSource2 = this.LIZIZ;
        Intrinsics.checkNotNull(nLETemplateSource2);
        nLETemplateSource2.LJIIJ(DavinciManagerSingleton.LIZ.LIZIZ(context));
        NLETemplateSource nLETemplateSource3 = this.LIZIZ;
        Intrinsics.checkNotNull(nLETemplateSource3);
        nLETemplateSource3.LIZ(new C762270ToU() { // from class: X.0ToS
            @Override // com.bytedance.ies.cutsame.cut_android.NLEPrepareListener
            public final void onSuccess(NLETemplateModel nLETemplateModel) {
                CutSameRestoreTemplateHandler cutSameRestoreTemplateHandler = this.LIZ;
                cutSameRestoreTemplateHandler.LJ = true;
                cutSameRestoreTemplateHandler.LJ();
                singleEmitter.onSuccess(C429090GlM.LJI);
            }

            @Override // com.bytedance.ies.cutsame.cut_android.NLEPrepareListener, com.bytedance.ies.cutsame.cut_android.PrepareListener
            public final void onError(int i, String str4) {
                this.LIZ.LJ();
                C1G59.LJI(C0GFS.LIZIZ, "template source load failed!");
                SingleEmitter<C429090GlM> singleEmitter2 = singleEmitter;
                String str5 = (String) this.LIZ.LJFF.getValue();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("code : ");
                sb.append(i);
                sb.append(" message: ");
                sb.append(str4);
                singleEmitter2.onSuccess(new C429090GlM(-700, str5, StringBuilderCache.release(sb), false, 5, null, 16));
            }
        });
        NLETemplateSource nLETemplateSource4 = this.LIZIZ;
        Intrinsics.checkNotNull(nLETemplateSource4);
        nLETemplateSource4.LJ();
    }
}
