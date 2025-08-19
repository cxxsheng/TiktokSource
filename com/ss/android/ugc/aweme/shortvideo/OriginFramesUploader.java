package com.ss.android.ugc.aweme.shortvideo;

import X.C0TU4;
import X.C2317371Fga;
import Y.ACallableS53S0300000_18;
import Y.AContinuationS304S0200000_18;
import Y.AObjectS330S0200000_18;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import androidx.core.app.JobIntentService;
import bolts.Continuation;
import bolts.Task;
import bolts.TaskCompletionSource;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.performanceopti.asynccompile.AsyncCompileController;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.model.ExtractFramesModel;
import com.ss.android.ugc.aweme.shortvideo.model.FrameItem;
import com.ss.android.ugc.aweme.tools.extract.UploadFrameExtractorHelper;
import com.ss.android.ugc.aweme.tools.extract.UploadFrameMonitorHelper;
import com.ss.android.ugc.aweme.tools.extract.upload.VideoFramesUploadService;
import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.Objects;

/* loaded from: classes11.dex */
public final class OriginFramesUploader {
    public final void LIZ(final Context context, final AwemeDraft awemeDraft, final Object obj, final String str, final String str2) {
        Task task;
        UploadFrameMonitorHelper.LIZJ("PublishOpt OriginFramesUploader uploadFrames", false);
        if (!UploadFrameExtractorHelper.LJIIIIZZ(obj)) {
            if (!AsyncCompileController.LIZIZ(awemeDraft, obj)) {
                AObjectS330S0200000_18 aObjectS330S0200000_18 = new AObjectS330S0200000_18(awemeDraft, obj, 2);
                TransmitHandler transmitHandler = ThreadExtensionKt.LIZ;
                ThreadExtensionKt.LIZIZ(aObjectS330S0200000_18);
            }
            UploadFrameMonitorHelper.LIZJ("PublishOpt OriginFramesUploader uploadFrames no need upload", false);
            return;
        }
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        C0TU4 c0tu4LIZ = UploadFrameExtractorHelper.LIZ(C2317371Fga.LIZ, obj);
        if (c0tu4LIZ == null) {
            taskCompletionSource.LIZJ(null);
            UploadFrameMonitorHelper.LIZJ("PublishOpt OriginFramesUploader createExtractFrameTask avBaseExtractor == null", false);
            task = Task.cancelled();
        } else {
            Task.call(new ACallableS53S0300000_18(taskCompletionSource, c0tu4LIZ, obj, 1));
            task = taskCompletionSource.getTask();
        }
        Objects.requireNonNull(task);
        task.continueWithTask(new AContinuationS304S0200000_18(this, obj, 0)).continueWithTask(new AContinuationS304S0200000_18(this, obj, 5)).continueWithTask(new AContinuationS304S0200000_18(this, obj, 6)).continueWith(new Continuation() { // from class: X.0TV6
            @Override // bolts.Continuation
            public final Object then(Task task2) {
                ExtractFramesModel extractFramesModel;
                String strLJJIII;
                Object obj2 = obj;
                Context context2 = context;
                AwemeDraft awemeDraft2 = awemeDraft;
                String str3 = str;
                String str4 = str2;
                UploadFrameMonitorHelper.LJI(obj2, new C0TV7(context2));
                if (!task2.isCancelled() && !task2.isFaulted()) {
                    boolean z = obj2 instanceof VideoPublishEditModel;
                    if (z) {
                        extractFramesModel = ((VideoPublishEditModel) obj2).extractFramesModel;
                    } else {
                        extractFramesModel = null;
                    }
                    boolean z2 = obj2 instanceof CreationData;
                    if (z2) {
                        extractFramesModel = ((CreationData) obj2).getSafeData().getExtractFramesModel();
                    }
                    String strLJJIJIIJI = "";
                    if (extractFramesModel != null) {
                        if (awemeDraft2 == null) {
                            strLJJIII = "";
                        } else {
                            strLJJIII = awemeDraft2.LJJIII();
                        }
                        if (z) {
                            extractFramesModel.setStickerIds(((VideoPublishEditModel) obj2).getStickers());
                        }
                        if (z2) {
                            CreationData creationData = (CreationData) obj2;
                            extractFramesModel.setStickerIds(CreationReviewerExtKt.LJJIJIIJI(creationData));
                            if (creationData.getLivePhotoModel() != null && creationData.getLivePhotoModel().getMode() == 1 && creationData.getSafeData() != null && creationData.getSafeData().getCreationParamsConfig() != null && !TextUtils.isEmpty(creationData.getSafeData().getCreationParamsConfig().getPhotoExtractOriginFramePath())) {
                                extractFramesModel.addFrameAtLastSegment(new FrameItem(creationData.getSafeData().getCreationParamsConfig().getPhotoExtractOriginFramePath()));
                            }
                        }
                        C0TVZ c0tvz = new C0TVZ(str3, str4, "", "", extractFramesModel, System.currentTimeMillis(), strLJJIII);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("PublishOpt OriginFramesUploader add UpdateModel=");
                        sb.append(c0tvz.toString());
                        UploadFrameMonitorHelper.LIZJ(StringBuilderCache.release(sb), false);
                        C0TVY.LIZJ(context2).LIZ(c0tvz);
                    }
                    Intent intent = new Intent();
                    String sdkV4AuthKey = C2268221DjV.LIZ().LJIJJLI().getSdkV4AuthKey("");
                    if (TextUtils.isEmpty(sdkV4AuthKey)) {
                        sdkV4AuthKey = C1382910lyw.LIZ();
                    }
                    intent.putExtra("authkey", sdkV4AuthKey);
                    if (awemeDraft2 != null) {
                        if (awemeDraft2.LJJIJIIJI() == null) {
                            strLJJIJIIJI = awemeDraft2.LJJIII();
                        } else {
                            strLJJIJIIJI = awemeDraft2.LJJIJIIJI();
                        }
                    }
                    intent.putExtra("aweme_draft_key", strLJJIJIIJI);
                    if (z2) {
                        intent.putExtra("aweme_edit_type_key", ((CreationData) obj2).getPassThroughData().getReeditFromDraft() ? 1 : 0);
                        intent.putExtra("aweme_id_key", str3);
                    }
                    JobIntentService.LIZIZ(context2.getApplicationContext(), VideoFramesUploadService.class, 3009, intent);
                    return null;
                }
                UploadFrameMonitorHelper.LIZJ("PublishOpt OriginFramesUploader uploadFrames task.isCancelled() || task.isFaulted()", false);
                return null;
            }
        });
    }
}
