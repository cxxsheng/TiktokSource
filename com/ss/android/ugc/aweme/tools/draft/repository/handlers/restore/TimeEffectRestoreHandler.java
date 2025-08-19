package com.ss.android.ugc.aweme.tools.draft.repository.handlers.restore;

import X.C1893500zGT;
import X.C426490GhA;
import X.C429090GlM;
import X.C727880Sa7;
import X.InterfaceC426510GhC;
import X.InterfaceC752300TWf;
import bolts.Continuation;
import bolts.Task;
import bolts.TaskCompletionSource;
import com.ss.android.ugc.aweme.draft.model.AwemeDraftExtension;
import com.ss.android.ugc.aweme.draft.repository.DraftResourceType;
import com.ss.android.ugc.aweme.shortvideo.edit.model.EditPreviewInfo;
import com.ss.android.ugc.aweme.shortvideo.edit.model.EditVideoSegment;
import com.ss.android.ugc.aweme.shortvideo.edit.model.VideoCutInfo;
import com.ss.android.ugc.aweme.shortvideo.edit.multiedit.data.MultiEditVideoRecordData;
import com.ss.android.ugc.aweme.tools.draft.repository.DraftPathService;
import com.ss.android.ugc.aweme.tools.draft.repository.DraftRepositoryUtilsKt;
import com.ss.android.ugc.aweme.tools.draft.utils.DraftMobUtils;
import com.ss.android.vesdk.VERecordData;
import com.ss.android.vesdk.VESize;
import com.ss.android.vesdk.VEUtils;
import com.ss.android.vesdk.runtime.VEEditorResManager;
import io.reactivex.Single;
import io.reactivex.SingleEmitter;
import io.reactivex.SingleOnSubscribe;
import io.reactivex.disposables.Disposable;
import java.io.File;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS534S0200000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes11.dex */
public final class TimeEffectRestoreHandler implements InterfaceC426510GhC {
    public static final /* synthetic */ int LIZ = 0;

    @Override // X.InterfaceC426510GhC
    public final void LIZJ() {
    }

    @Override // X.InterfaceC426510GhC
    public final void LIZLLL(C426490GhA params) {
        Intrinsics.checkNotNullParameter(params, "params");
    }

    @Override // X.InterfaceC426510GhC
    public final C429090GlM LIZ(C426490GhA params) {
        String[] reverseVideoArray;
        Intrinsics.checkNotNullParameter(params, "params");
        EditPreviewInfo editPreviewInfoLJIIIZ = AwemeDraftExtension.LJIIIZ(params.LIZ);
        if (editPreviewInfoLJIIIZ != null && (reverseVideoArray = editPreviewInfoLJIIIZ.getReverseVideoArray()) != null && reverseVideoArray.length != 0) {
            for (String str : reverseVideoArray) {
                if (!(!C1893500zGT.LIZIZ(new File(str)))) {
                }
            }
            return C429090GlM.LJI;
        }
        return C429090GlM.LJII;
    }

    @Override // X.InterfaceC426510GhC
    public final C429090GlM LIZIZ(final C426490GhA params, final Function1<? super Integer, Unit> progressCallback) {
        final InterfaceC752300TWf c727880Sa7;
        long start;
        long end;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(progressCallback, "progressCallback");
        final EditPreviewInfo editPreviewInfoLJIIIZ = AwemeDraftExtension.LJIIIZ(params.LIZ);
        if (editPreviewInfoLJIIIZ == null) {
            return C429090GlM.LJI;
        }
        final VEEditorResManager vEEditorResManager = new VEEditorResManager(DraftPathService.Companion.LIZ(params.LIZ).LIZLLL(DraftResourceType.ROOT).getAbsolutePath());
        if (params.LIZ.LLJJIJIIJIL()) {
            final MultiEditVideoRecordData curMultiEditVideoRecordData = params.LIZ.LJJLJLI().curMultiEditVideoRecordData;
            Intrinsics.checkNotNullExpressionValue(curMultiEditVideoRecordData, "curMultiEditVideoRecordData");
            c727880Sa7 = new InterfaceC752300TWf(vEEditorResManager, curMultiEditVideoRecordData, editPreviewInfoLJIIIZ) { // from class: X.0Sa8
                public final VEEditorResManager LIZ;
                public final MultiEditVideoRecordData LIZIZ;
                public final EditPreviewInfo LIZJ;

                @Override // X.InterfaceC752300TWf
                public final String[] LIZ() {
                    return this.LIZ.mReverseVideoPath;
                }

                @Override // X.InterfaceC752300TWf
                public final String[] LIZJ() {
                    return this.LIZ.mVideoPaths;
                }

                @Override // X.InterfaceC752300TWf
                public final String[] LIZLLL() {
                    return this.LIZ.mReverseAudioPaths;
                }

                @Override // X.InterfaceC752300TWf
                public final boolean LIZIZ() {
                    if (this.LIZ.mReverseVideoPath != null) {
                        return true;
                    }
                    return false;
                }

                @Override // X.InterfaceC752300TWf
                public final Task<Boolean> prepare() {
                    final TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
                    if (this.LIZ.mReverseVideoPath != null) {
                        taskCompletionSource.trySetResult(Boolean.TRUE);
                    } else {
                        VERecordData vERecordDataLIZJ = C0S71.LIZJ(this.LIZIZ);
                        EditPreviewInfo editPreviewInfo = this.LIZJ;
                        VESize vESizeCalcTargetRes = VEUtils.calcTargetRes(editPreviewInfo.getTotalVideoWidth(), editPreviewInfo.getTotalVideoHeight(), C717310RyA.LIZ(editPreviewInfo), editPreviewInfo.getPreviewWidth());
                        C727900Sa9.LIZ(this.LIZ, vERecordDataLIZJ, vESizeCalcTargetRes.width, vESizeCalcTargetRes.height, new InterfaceC1755670vgA() { // from class: X.0SaA
                            @Override // X.InterfaceC1755670vgA
                            public final void LIZ(double d) {
                            }

                            @Override // X.InterfaceC1755670vgA
                            public final void LIZIZ(int i) {
                                boolean z;
                                C727890Sa8 c727890Sa8 = this.LIZ;
                                if (i == 0) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                c727890Sa8.getClass();
                                taskCompletionSource.trySetResult(Boolean.valueOf(z));
                            }
                        });
                    }
                    Task<Boolean> task = taskCompletionSource.getTask();
                    Intrinsics.checkNotNullExpressionValue(task, "getTask(...)");
                    return task;
                }

                {
                    Intrinsics.checkNotNullParameter(vEEditorResManager, "resManager");
                    Intrinsics.checkNotNullParameter(curMultiEditVideoRecordData, "recordData");
                    Intrinsics.checkNotNullParameter(editPreviewInfoLJIIIZ, "previewInfo");
                    this.LIZ = vEEditorResManager;
                    this.LIZIZ = curMultiEditVideoRecordData;
                    this.LIZJ = editPreviewInfoLJIIIZ;
                }
            };
        } else {
            if (!params.LIZ.LLJILJIL() && AwemeDraftExtension.LJII(params.LIZ) == null) {
                return C429090GlM.LJI;
            }
            int i = 0;
            for (EditVideoSegment editVideoSegment : editPreviewInfoLJIIIZ.getVideoList()) {
                VideoCutInfo videoCutInfo = editVideoSegment.getVideoCutInfo();
                if (videoCutInfo != null) {
                    end = videoCutInfo.getEnd();
                } else {
                    VideoCutInfo videoCutInfo2 = editVideoSegment.getVideoCutInfo();
                    if (videoCutInfo2 != null) {
                        start = videoCutInfo2.getStart();
                    } else {
                        start = 0;
                    }
                    end = 0 - start;
                }
                i += (int) end;
            }
            c727880Sa7 = new C727880Sa7(vEEditorResManager, i, editPreviewInfoLJIIIZ);
        }
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        DraftMobUtils.LJIILIIL(params.LIZ, false, "TimeEffect", null);
        C429090GlM c429090GlM = (C429090GlM) Single.create(new SingleOnSubscribe() { // from class: com.ss.android.ugc.aweme.tools.draft.repository.handlers.restore.TimeEffectRestoreHandler$downloadResource$result$1
            @Override // io.reactivex.SingleOnSubscribe
            public final void subscribe(final SingleEmitter<C429090GlM> it) {
                Intrinsics.checkNotNullParameter(it, "it");
                objectRef.element = (T) DraftRepositoryUtilsKt.LJ(progressCallback, 60L, 1.5d, new ALambdaS534S0200000_9((SingleEmitter) it, (SingleEmitter<C429090GlM>) params, (C426490GhA) 49));
                Task<Boolean> taskPrepare = c727880Sa7.prepare();
                final EditPreviewInfo editPreviewInfo = editPreviewInfoLJIIIZ;
                final C426490GhA c426490GhA = params;
                final VEEditorResManager vEEditorResManager2 = vEEditorResManager;
                final InterfaceC752300TWf interfaceC752300TWf = c727880Sa7;
                final Ref.ObjectRef<Disposable> objectRef2 = objectRef;
                taskPrepare.continueWith(new Continuation() { // from class: X.0TWH
                    @Override // bolts.Continuation
                    public final Object then(Task task) {
                        Disposable disposable;
                        Disposable disposable2;
                        Intrinsics.checkNotNullParameter(task, "task");
                        if (task.isCompleted() && ((Boolean) task.getResult()).booleanValue()) {
                            EditPreviewInfo editPreviewInfo2 = editPreviewInfo;
                            VEEditorResManager vEEditorResManager3 = vEEditorResManager2;
                            InterfaceC752300TWf interfaceC752300TWf2 = interfaceC752300TWf;
                            editPreviewInfo2.setReverseVideoArray(vEEditorResManager3.mReverseVideoPath);
                            editPreviewInfo2.setReverseAudioArray(vEEditorResManager3.mReverseAudioPaths);
                            editPreviewInfo2.setTempVideoArray(interfaceC752300TWf2.LIZJ());
                            Ref.ObjectRef<Disposable> objectRef3 = objectRef2;
                            Disposable disposable3 = objectRef3.element;
                            if (disposable3 != null && !disposable3.isDisposed() && (disposable2 = objectRef3.element) != null) {
                                disposable2.dispose();
                            }
                            it.onSuccess(C429090GlM.LJI);
                            return null;
                        }
                        Ref.ObjectRef<Disposable> objectRef4 = objectRef2;
                        Disposable disposable4 = objectRef4.element;
                        if (disposable4 != null && !disposable4.isDisposed() && (disposable = objectRef4.element) != null) {
                            disposable.dispose();
                        }
                        C0GYN.LIZ(-403, c426490GhA.LIZJ.get());
                        return null;
                    }
                }, Task.UI_THREAD_EXECUTOR);
            }
        }).blockingGet();
        DraftMobUtils.LJIILIIL(params.LIZ, true, "TimeEffect", null);
        Intrinsics.checkNotNull(c429090GlM);
        return c429090GlM;
    }
}
