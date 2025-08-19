package com.ss.android.ugc.aweme.draft.model;

import X.C0GFS;
import X.C1G59;
import X.C427880GjP;
import X.C750150TNy;
import Y.AConsumerS97S0100000_9;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniClipOriginalData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.infini.draft.CreationDataDraftExtKt;
import com.ss.android.ugc.aweme.tools.biz.render.InfiniResourceMode;
import com.ss.android.ugc.aweme.utils.FileUtils;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS232S0300000_9;
import kotlin.jvm.internal.ALambdaS482S0200000_9;
import kotlin.jvm.internal.ALambdaS91S1200000_9;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class AwemeDraftExtension$loadInfiniCover$1<T> implements ObservableOnSubscribe {
    public final /* synthetic */ AwemeDraft LIZ;

    public AwemeDraftExtension$loadInfiniCover$1(AwemeDraft awemeDraft) {
        this.LIZ = awemeDraft;
    }

    @Override // io.reactivex.ObservableOnSubscribe
    public final void subscribe(ObservableEmitter<C427880GjP> emit) {
        String strLJJLJLI;
        Intrinsics.checkNotNullParameter(emit, "emit");
        C750150TNy c750150TNyLJJJJI = this.LIZ.LJJJJI();
        String strLJJLJLI2 = null;
        if (c750150TNyLJJJJI != null) {
            strLJJLJLI = c750150TNyLJJJJI.LJJLJLI();
        } else {
            strLJJLJLI = null;
        }
        if (FileUtils.LIZ(strLJJLJLI)) {
            AwemeDraft awemeDraft = this.LIZ;
            C750150TNy c750150TNyLJJJJI2 = awemeDraft.LJJJJI();
            if (c750150TNyLJJJJI2 != null) {
                strLJJLJLI2 = c750150TNyLJJJJI2.LJJLJLI();
            }
            AwemeDraftExtension.LJIL(awemeDraft, strLJJLJLI2).subscribe(new AConsumerS97S0100000_9((Function1) new ALambdaS482S0200000_9((ObservableEmitter) emit, (ObservableEmitter<C427880GjP>) this.LIZ, (AwemeDraft) 21), 15), new AConsumerS97S0100000_9((Function1) new ALambdaS482S0200000_9(this.LIZ, (AwemeDraft) emit, (ObservableEmitter<C427880GjP>) 22), 15));
            return;
        }
        LIZ(this.LIZ, emit);
    }

    public static final void LIZ(AwemeDraft awemeDraft, ObservableEmitter<C427880GjP> observableEmitter) {
        Object objCreateFailure;
        List<InfiniClipOriginalData> originDataList;
        InfiniClipOriginalData infiniClipOriginalData;
        String coverUrl;
        try {
            String draftDirFilePath = null;
            CreationData creationDataLIZJ = CreationDataDraftExtKt.LIZJ(awemeDraft, "load_cover", null, null);
            if (creationDataLIZJ != null) {
                InfiniPackData infiniPackData = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) creationDataLIZJ.getEditorData().getPackData());
                if (infiniPackData != null && (coverUrl = infiniPackData.getCoverUrl()) != null) {
                    draftDirFilePath = coverUrl;
                } else {
                    InfiniPackData infiniPackData2 = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) creationDataLIZJ.getEditorData().getPackData());
                    if (infiniPackData2 != null && (originDataList = infiniPackData2.getOriginDataList()) != null && (infiniClipOriginalData = (InfiniClipOriginalData) CollectionsKt___CollectionsKt.firstOrNull((List) originDataList)) != null && infiniClipOriginalData.getType() == InfiniResourceMode.IMAGE) {
                        draftDirFilePath = infiniClipOriginalData.getDraftDirFilePath();
                    }
                }
                objCreateFailure = AwemeDraftExtension.LJIL(awemeDraft, draftDirFilePath).subscribe(new AConsumerS97S0100000_9((Function1) new ALambdaS91S1200000_9(awemeDraft, (AwemeDraft) draftDirFilePath, (String) observableEmitter, (ObservableEmitter<C427880GjP>) 2), 15), new AConsumerS97S0100000_9((Function1) new ALambdaS232S0300000_9(awemeDraft, (AwemeDraft) creationDataLIZJ, (CreationData) observableEmitter, (ObservableEmitter<C427880GjP>) 0), 15));
            } else {
                observableEmitter.onError(new Exception("CreationData is null"));
                objCreateFailure = Unit.INSTANCE;
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.dr.mo.AwemeDraftExtension$loadInfiniCover$1", "subscribe$getBitmapFromInfProject", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
            C1G59.LJI(C0GFS.LIZIZ, "loadInfiniCover loadCoverFile failed, recover draft async");
            observableEmitter.onError(new Exception("recover draft async fail"));
        }
    }
}
