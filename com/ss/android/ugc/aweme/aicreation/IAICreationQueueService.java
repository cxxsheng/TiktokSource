package com.ss.android.ugc.aweme.aicreation;

import X.C0GD1;
import X.C0GIE;
import X.C0GIS;
import X.C0GIT;
import X.C0GJ3;
import X.C0GNG;
import X.InterfaceC417670GJe;
import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import com.ss.android.ugc.aweme.aigc.model.AIGenerationLivePhotoInfo;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AICreationEditModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AigcInfoModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditPageSlideEffectMobModel;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.Job;

/* loaded from: classes2.dex */
public interface IAICreationQueueService {
    void cancelRunningTasks(Map<String, Integer> map, Map<String, String> map2);

    boolean changeToClientRenderAIGCDraftAndOpen(Activity activity, String str, String str2);

    boolean changeToImagesDraftAndOpen(Activity activity, AICreationTaskInfo aICreationTaskInfo, String str, List<String> list, String str2, String str3, int i, Effect effect, String str4);

    boolean changeToMultiImagesDraftAndOpen(Activity activity, String str, List<String> list, String str2, String str3, int i, Effect effect, String str4);

    boolean changeToNormalLivePhotoDraftAndOpen(Activity activity, String str, List<AIGenerationLivePhotoInfo> list, String str2, String str3, String str4);

    boolean changeToNormalVideoDraftAndOpen(Activity activity, String str, String str2, String str3, String str4, String str5);

    void clearTaskInfo(List<String> list);

    void clearTaskInfoForDraft(List<String> list);

    @Deprecated(message = "use aigc-core download please")
    Object downloadImage(String str, int i, String str2, int i2, Long l, List<String> list, String str3, String str4, C0GNG c0gng, Continuation<? super Boolean> continuation);

    AICreationEditModel getAICreationModel(AwemeDraft awemeDraft);

    AwemeDraft getAICreationTaskDraft(String str);

    List<AwemeDraft> getAICreationTaskDrafts(List<String> list);

    AICreationTaskInfo getAICreationTaskInfo(String str);

    AICreationTaskInfo getAICreationTaskInfoByDraftId(String str);

    AigcInfoModel getAIGCModelInfo(AwemeDraft awemeDraft);

    C0GIT getCoverOverlayManager();

    EditPageSlideEffectMobModel getEditEffectModel(AwemeDraft awemeDraft);

    List<String> getPreloadImageList(List<String> list, String str, String str2);

    InterfaceC417670GJe getPushManager();

    C0GIE getRetryController();

    C0GIS getSubmitTaskManager();

    void goToAICreationQueueActivity(Context context, Bundle bundle);

    void gotoAILoraUgcCustomKeywordsPage(Context context, Bundle bundle);

    boolean hasPublishFinish(AwemeDraft awemeDraft);

    boolean isPrePublishDraft(AwemeDraft awemeDraft);

    void mobDeleteTask(int i, int i2, List<Integer> list, List<String> list2);

    boolean noticeEnterEditPage(Context context, String str, Uri uri, C0GNG c0gng);

    boolean openDraft(Context context, Long l, String str, List<String> list, String str2);

    void popTopNotice(AICreationNoticeBannerInfo aICreationNoticeBannerInfo);

    Object preloadLoraTaskData(String str, String str2, String str3, String str4, String str5, List<String> list, List<String> list2, String str6, String str7, String str8, Continuation<? super Job> continuation);

    void queryTask(String str, int i, C0GNG c0gng, Function1<? super Map<String, AICreationTaskInfo>, Unit> function1, Function0<Unit> function0);

    void queryTask(String str, List<String> list, int i, boolean z, boolean z2, C0GNG c0gng, Function1<? super Map<String, AICreationTaskInfo>, Unit> function1, Function0<Unit> function0);

    boolean restoreEffectEnvAndOpenAIGCDraft(Activity activity, String str, boolean z);

    void saveDraft(BaseShortVideoContext baseShortVideoContext, Function1<? super AwemeDraft, Unit> function1, Function1<? super Throwable, Unit> function12);

    void showInnerPushFromPopView(Context context, int i, List<AICreationTaskInfo> list);

    void startTask(AICreationTaskInfo aICreationTaskInfo);

    boolean tryEnterEditPageOld(Context context, AICreationTaskInfo aICreationTaskInfo, String str, List<String> list, List<String> list2, String str2, C0GNG c0gng, boolean z);

    boolean tryEnterEditPageWithDraftNew(Context context, AICreationTaskInfo aICreationTaskInfo, C0GNG c0gng, boolean z);

    boolean tryEnterEditPageWithoutDraft(Context context, String str, String str2, String str3, String str4, String str5, List<String> list, List<String> list2, String str6, String str7, String str8, boolean z, String str9, String str10, String str11, String str12, String str13, String str14, int i, Integer num, String str15, Map<String, String> map, boolean z2, C0GNG c0gng, boolean z3, boolean z4);

    boolean tryEnterPortraitManagePage(Context context, String str, String str2);

    boolean tryEnterPortraitManagePageForMultiPortrait(Context context, String str, String str2);

    Object updateDraft(AICreationTaskInfo aICreationTaskInfo, String str, int i, String str2, List<String> list, Long l, String str3, Function1<? super AwemeDraft, Unit> function1, Function1<? super Throwable, Unit> function12, C0GJ3 c0gj3, AigcInfoModel aigcInfoModel, Continuation<? super AwemeDraft> continuation);

    void updateDraftForMultiPostProcess(String str, C0GD1 c0gd1, Function1<? super AwemeDraft, Unit> function1, Function1<? super Throwable, Unit> function12);

    Object updateDraftForPostProcess(String str, String str2, String str3, String str4, Effect effect, Function1<? super AwemeDraft, Unit> function1, Function1<? super Throwable, Unit> function12, Continuation<? super AwemeDraft> continuation);

    Object updateTask(String str, List<String> list, int i, boolean z, boolean z2, boolean z3, C0GNG c0gng, Continuation<? super Boolean> continuation);

    void updateTaskInfo(Function1<? super AICreationTaskInfo, AICreationTaskInfo> function1);

    void updateTaskInfoStatus(List<AICreationTaskInfo> list);

    public static final class DefaultImpls {
        public static /* synthetic */ boolean openDraft$default(IAICreationQueueService iAICreationQueueService, Context context, Long l, String str, List list, String str2, int i, Object obj) {
            Long l2 = l;
            if (obj == null) {
                List list2 = null;
                if ((i & 2) != 0) {
                    l2 = null;
                }
                if ((i & 8) == 0) {
                    list2 = list;
                }
                return iAICreationQueueService.openDraft(context, l2, str, list2, str2);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: openDraft");
        }
    }
}
