package com.ss.android.ugc.aweme.servicimpl.aicreation.queue;

import X.C0GE0;
import X.C0GID;
import X.C1G59;
import X.C416920GGh;
import X.C418540GMn;
import X.InterfaceC417670GJe;
import android.content.Context;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.aicreation.AICreationNoticeBannerInfo;
import com.ss.android.ugc.aweme.aicreation.AICreationQueryTaskShowInnerPushSwitchForFailedTask;
import com.ss.android.ugc.aweme.aicreation.AICreationTaskInfo;
import com.ss.android.ugc.aweme.aicreation.IAICreationQueueService;
import com.ss.android.ugc.aweme.aigc.exper.AIGCRetryConfig;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.port.in.common.AigcQuerySource;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.servicimpl.aicreation.queue.retry.AIGCRetryControllerImpl;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AICreationEditModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AICreationQueueInfo;
import com.ss.android.ugc.aweme.utils.LimitedSizeMap;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.ttm.player.MediaPlayer;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.ALambdaS103S0201000_9;
import kotlin.jvm.internal.ALambdaS361S0300000_9;
import kotlin.jvm.internal.ALambdaS63S0201000_9;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class AIGCPushManagerImpl implements InterfaceC417670GJe {
    public static final AIGCPushManagerImpl LIZ = new AIGCPushManagerImpl();
    public static final LimitedSizeMap<String, AICreationTaskInfo> LIZIZ = new LimitedSizeMap<>(10);

    @Override // X.InterfaceC417670GJe
    public final List<AICreationTaskInfo> LIZ(List<AICreationTaskInfo> taskList) {
        Intrinsics.checkNotNullParameter(taskList, "taskList");
        ArrayList arrayList = new ArrayList();
        for (Object obj : taskList) {
            AICreationTaskInfo aICreationTaskInfo = (AICreationTaskInfo) obj;
            if (AIGCRetryConfig.LIZ()) {
                if (LIZJ(aICreationTaskInfo)) {
                    arrayList.add(obj);
                }
            } else if (StringExtKt.isNotNullOrEmpty(aICreationTaskInfo.getTaskId()) && StringExtKt.isNotNullOrEmpty(aICreationTaskInfo.getDraftId()) && aICreationTaskInfo.getTaskStatus() == 3) {
                arrayList.add(obj);
            }
        }
        return CollectionsKt___CollectionsKt.toList(arrayList);
    }

    public static boolean LIZJ(AICreationTaskInfo aICreationTaskInfo) {
        String draftId;
        String savePath;
        String str;
        C0GID c0gid;
        String taskId = aICreationTaskInfo.getTaskId();
        if (taskId == null || taskId.length() == 0 || (draftId = aICreationTaskInfo.getDraftId()) == null || draftId.length() == 0 || Intrinsics.areEqual(aICreationTaskInfo.LJIILLIIL, "IM") || (((savePath = aICreationTaskInfo.getSavePath()) == null || savePath.length() == 0) && !aICreationTaskInfo.LJIJJLI)) {
            return false;
        }
        if (aICreationTaskInfo.getTaskStatus() == 3) {
            return true;
        }
        if (AIGCRetryConfig.LIZ() && ((Boolean) AICreationQueryTaskShowInnerPushSwitchForFailedTask.LIZ.getValue()).booleanValue() && aICreationTaskInfo.getTaskStatus() == -1 && (aICreationTaskInfo.LJIL & 1) != 0) {
            AICreationQueueServiceImpl.LIZ.getClass();
            C416920GGh c416920GGhLIZIZ = AIGCRetryControllerImpl.LIZJ.LIZIZ(aICreationTaskInfo.getTaskId());
            if (c416920GGhLIZIZ != null && (c0gid = c416920GGhLIZIZ.LIZJ) != null) {
                str = c0gid.LIZLLL;
            } else {
                str = null;
            }
            if (StringExtKt.isNotNullOrEmpty(str) && (aICreationTaskInfo.LJIL & 2) == 0) {
                return true;
            }
        }
        return false;
    }

    @Override // X.InterfaceC417670GJe
    public final void LIZIZ(int i, Context context) {
        AigcQuerySource aigcQuerySource;
        IAICreationQueueService iAICreationQueueServiceAiCreationQueueService;
        Intrinsics.checkNotNullParameter(context, "context");
        if (i != 0) {
            if (i != 1) {
                aigcQuerySource = AigcQuerySource.DEFAULT;
            } else {
                aigcQuerySource = AigcQuerySource.WARM_START;
            }
        } else {
            aigcQuerySource = AigcQuerySource.COLD_START;
        }
        IExternalService orNull = IExternalService.Companion.getOrNull();
        if (orNull != null && (iAICreationQueueServiceAiCreationQueueService = orNull.aiCreationQueueService()) != null) {
            iAICreationQueueServiceAiCreationQueueService.getSubmitTaskManager().LJ(aigcQuerySource.getValue());
            iAICreationQueueServiceAiCreationQueueService.queryTask(aigcQuerySource.getValue(), i, null, new ALambdaS63S0201000_9(iAICreationQueueServiceAiCreationQueueService, context, i, 5), AFLambdaS305S0000000_9.get$arr$(515));
        }
    }

    public static void LIZLLL(AwemeDraft awemeDraft, AICreationTaskInfo aICreationTaskInfo, String str, String str2, String str3, Context context, List list, AICreationTaskInfo aICreationTaskInfo2, int i) {
        AICreationQueueInfo aiCreationQueueInfo;
        boolean z;
        String savePath = str;
        AICreationQueueServiceImpl aICreationQueueServiceImpl = AICreationQueueServiceImpl.LIZ;
        AICreationEditModel aICreationModel = aICreationQueueServiceImpl.getAICreationModel(awemeDraft);
        Integer numValueOf = null;
        if (aICreationModel != null) {
            aiCreationQueueInfo = aICreationModel.getAiCreationQueueInfo();
        } else {
            aiCreationQueueInfo = null;
        }
        C0GE0 c0ge0 = C0GE0.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("showInnerPushFromPopView, draftId: ");
        sb.append(awemeDraft.LJJIIZI());
        sb.append(", status: ");
        if (aiCreationQueueInfo != null) {
            numValueOf = Integer.valueOf(aiCreationQueueInfo.getStatus());
        }
        sb.append(numValueOf);
        C1G59.LJIILJJIL(c0ge0, "ai_creation_async", StringBuilderCache.release(sb));
        String strLJJL = C418540GMn.LJJL(Integer.valueOf(aICreationTaskInfo.getAigcType()));
        if (savePath == null) {
            savePath = aICreationTaskInfo.getSavePath();
        }
        String string = context.getString(R.string.__res_0x7f111ee8);
        Boolean bool = Boolean.TRUE;
        ALambdaS361S0300000_9 aLambdaS361S0300000_9 = new ALambdaS361S0300000_9(awemeDraft, context, aICreationTaskInfo, 2);
        if (aICreationTaskInfo.getTaskStatus() == -1) {
            z = true;
        } else {
            z = false;
        }
        aICreationQueueServiceImpl.popTopNotice(new AICreationNoticeBannerInfo(strLJJL, savePath, str2, str3, string, bool, aLambdaS361S0300000_9, z, new ALambdaS103S0201000_9(list, (List<AICreationTaskInfo>) aICreationTaskInfo2, (AICreationTaskInfo) i, 0), AFLambdaS305S0000000_9.get$arr$(MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_EXPIRED_LICENSE)));
    }
}
