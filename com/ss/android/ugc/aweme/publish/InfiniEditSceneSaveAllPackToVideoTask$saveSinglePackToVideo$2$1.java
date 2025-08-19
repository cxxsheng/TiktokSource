package com.ss.android.ugc.aweme.publish;

import X.AbstractC752550TXe;
import X.C0GE6;
import X.C0T5T;
import X.C0TEQ;
import X.C0TMS;
import X.C0TXV;
import X.C0TYY;
import X.C1G59;
import X.C20726415wp;
import X.C2268221DjV;
import X.C531260Kll;
import X.C752540TXd;
import X.C752560TXf;
import X.C756590TfK;
import android.text.TextUtils;
import androidx.core.util.Pair;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.nle.editor_jni.INLEListenerCommon;
import com.bytedance.ies.nle.editor_jni.INLEListenerCompile;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.property.VideoQualityScoreVideoEnable;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.edit.multiedit.data.MultiEditVideoStatusRecordData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackDataReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackSyntheticData;
import com.ss.android.ugc.aweme.shortvideo.util.UploadInfoHelper;
import com.ss.android.ugc.aweme.tools.biz.render.InfiniPackMode;
import com.ss.android.ugc.aweme.tools.infini.livephoto.utils.InfiniEditLiveUtilsKt;
import com.ss.android.ugc.aweme.wavepublish.infini.compile.VideoVqscoreNLEListener;
import com.ss.ugc.aweme.creative.SaveLocalModel;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.UUID;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS292S0300000_18;
import kotlin.jvm.internal.ALambdaS902S0100000_18;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CoroutineScope;
import org.json.JSONObject;

@DebugMetadata(c = "com.ss.android.ugc.aweme.publish.InfiniEditSceneSaveAllPackToVideoTask$saveSinglePackToVideo$2$1", f = "InfiniEditSceneSaveAllPackToVideoTask.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes11.dex */
public final class InfiniEditSceneSaveAllPackToVideoTask$saveSinglePackToVideo$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ CancellableContinuation<AbstractC752550TXe> $cont;
    public final /* synthetic */ CreationData $creationData;
    public int label;
    public final /* synthetic */ InfiniEditSceneSaveAllPackToVideoTask this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public InfiniEditSceneSaveAllPackToVideoTask$saveSinglePackToVideo$2$1(CreationData creationData, CancellableContinuation<? super AbstractC752550TXe> cancellableContinuation, InfiniEditSceneSaveAllPackToVideoTask infiniEditSceneSaveAllPackToVideoTask, Continuation<? super InfiniEditSceneSaveAllPackToVideoTask$saveSinglePackToVideo$2$1> continuation) {
        super(2, continuation);
        this.$creationData = creationData;
        this.$cont = cancellableContinuation;
        this.this$0 = infiniEditSceneSaveAllPackToVideoTask;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new InfiniEditSceneSaveAllPackToVideoTask$saveSinglePackToVideo$2$1(this.$creationData, this.$cont, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objCreateFailure;
        String str;
        String str2;
        Object objCreateFailure2;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            String creationId = this.$creationData.getEditContextModel().getCreationId();
            Intrinsics.checkNotNull(creationId);
            final Ref.LongRef longRef = new Ref.LongRef();
            longRef.element = System.currentTimeMillis();
            final InfiniPackData infiniPackData = this.$creationData.getEditorData().getPackData().get(0);
            AVMusic music = this.$creationData.getEditorData().getAudioData().getMusic();
            String str3 = ProfileManager.VERSION;
            String str4 = null;
            if (music != null && (str2 = music.path) != null) {
                try {
                    objCreateFailure2 = C2268221DjV.LIZ().LJJIIJ().LJJIJL(infiniPackData, str2, this.this$0.LJJI(), this.$creationData);
                    Result.m1866constructorimpl(objCreateFailure2);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pu.InfiniEditSceneSaveAllPackToVideoTask$saveSinglePackToVideo$2$1", "invokeSuspend", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure2 = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure2);
                }
                if (Result.m1872isFailureimpl(objCreateFailure2)) {
                    objCreateFailure2 = null;
                }
                String str5 = (String) objCreateFailure2;
                if (!TextUtils.isEmpty(str5)) {
                    infiniPackData.setNleString(str5);
                }
            }
            if (InfiniPackDataReviewerExtKt.LJJJLZIJ(infiniPackData)) {
                try {
                    objCreateFailure = InfiniEditLiveUtilsKt.LIZ(infiniPackData);
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th2) {
                    CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.pu.InfiniEditSceneSaveAllPackToVideoTask$saveSinglePackToVideo$2$1", "invokeSuspend", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th2);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                if (thM1869exceptionOrNullimpl != null) {
                    C1G59.LJIIIZ(C20726415wp.LIZIZ, thM1869exceptionOrNullimpl);
                }
                if (Result.m1872isFailureimpl(objCreateFailure)) {
                    objCreateFailure = null;
                }
                String str6 = (String) objCreateFailure;
                if (!TextUtils.isEmpty(str6)) {
                    infiniPackData.setNleString(str6);
                }
            }
            infiniPackData.setMode(InfiniPackMode.SINGLE_VIDEO);
            if (infiniPackData.getNleString() == null) {
                if (this.$cont.isActive()) {
                    CancellableContinuation<AbstractC752550TXe> cancellableContinuation = this.$cont;
                    C0GE6 c0ge6 = new C0GE6("nle_string_is_null");
                    Result.m1866constructorimpl(c0ge6);
                    cancellableContinuation.resumeWith(c0ge6);
                }
                return Unit.INSTANCE;
            }
            InfiniEditSceneSaveAllPackToVideoTask infiniEditSceneSaveAllPackToVideoTask = this.this$0;
            final C0TYY c0tyy = new C0TYY(creationId, infiniPackData, this.$creationData, InfiniPackDataReviewerExtKt.LJJIL(infiniPackData), true, 32);
            infiniEditSceneSaveAllPackToVideoTask.LJIIJ(c0tyy);
            c0tyy.LJIIL(10);
            Pair<String, JSONObject> pairLJII = C0TMS.LJII(this.$creationData.getMainBusinessContext());
            if (pairLJII != null && pairLJII.second != null) {
                String first = pairLJII.first;
                Intrinsics.checkNotNullExpressionValue(first, "first");
                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(pairLJII.second);
                Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
                c0tyy.LIZJ(first, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
            }
            CreationData creationData = this.$creationData;
            if (!CreationReviewerExtKt.LJJJZ(creationData).isFastImportForLog()) {
                str3 = "0";
            }
            c0tyy.LIZJ("te_is_fast_import", str3);
            c0tyy.LIZJ("com.apple.quicktime.artwork", UploadInfoHelper.LJ(new C0TEQ(creationData).LIZIZ(0)));
            if (CreationReviewerExtKt.LLLLLL(creationData)) {
                MultiEditVideoStatusRecordData multiEditVideoRecordData = creationData.getShootModel().getMultiEditVideoRecordData();
                if (multiEditVideoRecordData != null) {
                    str = multiEditVideoRecordData.videoMetaData;
                } else {
                    str = null;
                }
                if (!TextUtils.isEmpty(str)) {
                    MultiEditVideoStatusRecordData multiEditVideoRecordData2 = creationData.getShootModel().getMultiEditVideoRecordData();
                    if (multiEditVideoRecordData2 != null) {
                        str4 = multiEditVideoRecordData2.videoMetaData;
                    }
                    Intrinsics.checkNotNull(str4);
                    c0tyy.LIZJ(MiPushMessage.KEY_DESC, str4);
                }
            }
            if (C0TXV.LIZ()) {
                c0tyy.LJII();
            }
            c0tyy.LIZLLL(new INLEListenerCommon() { // from class: X.0TXc
                @Override // com.bytedance.ies.nle.editor_jni.INLEListenerCommon
                public final void LLIIIL(int i, long j, float f, String str7) {
                    if (i == 4116) {
                        c0tyy.LJIILJJIL();
                    }
                }
            });
            c0tyy.LJIIIZ = new ALambdaS902S0100000_18(this.this$0, 74);
            InfiniPackSyntheticData syntheticData = infiniPackData.getSyntheticData();
            StringBuilder sb = StringBuilderCache.get();
            sb.append(C2268221DjV.LIZ().LJJIIJ().LIZJ(creationId));
            sb.append(UUID.randomUUID());
            syntheticData.setSaveLocalOutputPath(StringBuilderCache.release(sb));
            if (VideoQualityScoreVideoEnable.LIZ()) {
                c0tyy.LJ(new C756590TfK(infiniPackData.getSyntheticData().getSaveLocalOutputPath()));
                c0tyy.LIZLLL(new VideoVqscoreNLEListener());
            }
            String saveLocalOutputPath = infiniPackData.getSyntheticData().getSaveLocalOutputPath();
            final InfiniEditSceneSaveAllPackToVideoTask infiniEditSceneSaveAllPackToVideoTask2 = this.this$0;
            final CancellableContinuation<AbstractC752550TXe> cancellableContinuation2 = this.$cont;
            final CreationData creationData2 = this.$creationData;
            c0tyy.LIZ(saveLocalOutputPath, new INLEListenerCompile() { // from class: com.ss.android.ugc.aweme.publish.InfiniEditSceneSaveAllPackToVideoTask$saveSinglePackToVideo$2$1.6
                @Override // com.bytedance.ies.nle.editor_jni.INLEListenerCompile
                public final void onCompileDone() {
                    Object objCreateFailure3;
                    C20726415wp c20726415wp = C20726415wp.LIZIZ;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("infini onCompileDone, pack = ");
                    sb2.append(infiniPackData.getUuid());
                    sb2.append(", cost = ");
                    sb2.append(System.currentTimeMillis() - longRef.element);
                    C1G59.LIZLLL(c20726415wp, "saveSinglePackToVideo", StringBuilderCache.release(sb2));
                    infiniEditSceneSaveAllPackToVideoTask2.getClass();
                    SaveLocalModel saveLocalModel = creationData2.getSaveLocalModel();
                    if (saveLocalModel != null) {
                        saveLocalModel.setCompileDuration(String.valueOf(System.currentTimeMillis() - longRef.element));
                        saveLocalModel.setStartCopyFileTime(Long.valueOf(System.currentTimeMillis()));
                    }
                    longRef.element = System.currentTimeMillis();
                    C0T5T.LJ(new ALambdaS292S0300000_18(creationData2, infiniPackData, infiniEditSceneSaveAllPackToVideoTask2, 0));
                    InfiniEditSceneSaveAllPackToVideoTask infiniEditSceneSaveAllPackToVideoTask3 = infiniEditSceneSaveAllPackToVideoTask2;
                    InfiniPackData infiniPackData2 = infiniPackData;
                    Ref.LongRef longRef2 = longRef;
                    CancellableContinuation<AbstractC752550TXe> cancellableContinuation3 = cancellableContinuation2;
                    try {
                        if (infiniEditSceneSaveAllPackToVideoTask3.LJIILIIL(CollectionsKt__CollectionsJVMKt.listOf(new C531260Kll(infiniPackData2, infiniPackData2.getSyntheticData().getSaveLocalOutputPath())))) {
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("save local album success, pack = ");
                            sb3.append(infiniPackData2.getUuid());
                            sb3.append(", cost = ");
                            sb3.append(System.currentTimeMillis() - longRef2.element);
                            C1G59.LIZLLL(c20726415wp, "saveSinglePackToVideo", StringBuilderCache.release(sb3));
                            if (cancellableContinuation3.isActive()) {
                                C752540TXd c752540TXd = new C752540TXd(infiniPackData2.getSyntheticData().getSaveLocalOutputPath());
                                Result.m1866constructorimpl(c752540TXd);
                                cancellableContinuation3.resumeWith(c752540TXd);
                            }
                        } else {
                            StringBuilder sb4 = StringBuilderCache.get();
                            sb4.append("save local album failed, pack = ");
                            sb4.append(infiniPackData2.getUuid());
                            sb4.append(", cost = ");
                            sb4.append(System.currentTimeMillis() - longRef2.element);
                            C1G59.LIZLLL(c20726415wp, "saveSinglePackToVideo", StringBuilderCache.release(sb4));
                            if (cancellableContinuation3.isActive()) {
                                C752560TXf c752560TXf = new C752560TXf("save_to_album_failed");
                                Result.m1866constructorimpl(c752560TXf);
                                cancellableContinuation3.resumeWith(c752560TXf);
                            }
                        }
                        objCreateFailure3 = Unit.INSTANCE;
                        Result.m1866constructorimpl(objCreateFailure3);
                    } catch (Throwable th3) {
                        CatcherTrace.reportThrowable(th3, "c.s.a.u.aw.pu.InfiniEditSceneSaveAllPackToVideoTask$saveSinglePackToVideo$2$1$6", "onCompileDone", "java/lang/Throwable", ProfileManager.VERSION);
                        objCreateFailure3 = ResultKt.createFailure(th3);
                        Result.m1866constructorimpl(objCreateFailure3);
                    }
                    InfiniPackData infiniPackData3 = infiniPackData;
                    Ref.LongRef longRef3 = longRef;
                    CancellableContinuation<AbstractC752550TXe> cancellableContinuation4 = cancellableContinuation2;
                    Throwable thM1869exceptionOrNullimpl2 = Result.m1869exceptionOrNullimpl(objCreateFailure3);
                    if (thM1869exceptionOrNullimpl2 != null) {
                        C20726415wp c20726415wp2 = C20726415wp.LIZIZ;
                        StringBuilder sb5 = StringBuilderCache.get();
                        sb5.append("save local album failed, pack = ");
                        sb5.append(infiniPackData3.getUuid());
                        sb5.append(", cost = ");
                        sb5.append(System.currentTimeMillis() - longRef3.element);
                        C1G59.LIZLLL(c20726415wp2, "saveSinglePackToVideo", StringBuilderCache.release(sb5));
                        if (cancellableContinuation4.isActive()) {
                            C752560TXf c752560TXf2 = new C752560TXf(String.valueOf(thM1869exceptionOrNullimpl2.getMessage()));
                            Result.m1866constructorimpl(c752560TXf2);
                            cancellableContinuation4.resumeWith(c752560TXf2);
                        }
                    }
                    infiniEditSceneSaveAllPackToVideoTask2.LJIIL(c0tyy);
                }

                @Override // com.bytedance.ies.nle.editor_jni.INLEListenerCompile
                public final void onCompileProgress(float f) {
                    C20726415wp c20726415wp = C20726415wp.LIZIZ;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("onCompileProgress, pack = ");
                    sb2.append(infiniPackData.getUuid());
                    sb2.append(", progress = ");
                    sb2.append(f);
                    StringBuilderCache.release(sb2);
                    C1G59.LJFF(c20726415wp, "saveSinglePackToVideo");
                }

                @Override // com.bytedance.ies.nle.editor_jni.INLEListenerCompile
                public final void onCompileError(int i, int i2, float f, String str7) {
                    C20726415wp c20726415wp = C20726415wp.LIZIZ;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("infini onCompileError, pack = ");
                    sb2.append(infiniPackData.getUuid());
                    sb2.append(", cost = ");
                    sb2.append(System.currentTimeMillis() - longRef.element);
                    C1G59.LIZLLL(c20726415wp, "saveSinglePackToVideo", StringBuilderCache.release(sb2));
                    InfiniEditSceneSaveAllPackToVideoTask infiniEditSceneSaveAllPackToVideoTask3 = infiniEditSceneSaveAllPackToVideoTask2;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("infini onCompileError, error: ");
                    sb3.append(i);
                    sb3.append(", ext: ");
                    sb3.append(i2);
                    sb3.append(", f: ");
                    sb3.append(f);
                    sb3.append(", msg: ");
                    sb3.append(str7);
                    String strRelease = StringBuilderCache.release(sb3);
                    infiniEditSceneSaveAllPackToVideoTask3.getClass();
                    AbsTask.LIZJ(strRelease);
                    if (cancellableContinuation2.isActive()) {
                        CancellableContinuation<AbstractC752550TXe> cancellableContinuation3 = cancellableContinuation2;
                        C0GE6 c0ge62 = new C0GE6("single_compile_failed");
                        Result.m1866constructorimpl(c0ge62);
                        cancellableContinuation3.resumeWith(c0ge62);
                    }
                    infiniEditSceneSaveAllPackToVideoTask2.LJIIJJI(c0tyy, infiniPackData.getSyntheticData().getSaveLocalOutputPath());
                }
            });
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
