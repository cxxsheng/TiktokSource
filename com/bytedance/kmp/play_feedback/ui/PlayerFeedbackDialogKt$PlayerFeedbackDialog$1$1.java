package com.bytedance.kmp.play_feedback.ui;

import androidx.compose.runtime.snapshots.SnapshotStateList;
import com.bytedance.kmp.play_feedback.model.IssueGroup;
import java.util.ArrayList;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.bytedance.kmp.play_feedback.ui.PlayerFeedbackDialogKt$PlayerFeedbackDialog$1$1", f = "PlayerFeedbackDialog.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class PlayerFeedbackDialogKt$PlayerFeedbackDialog$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ SnapshotStateList<IssueGroup> $issueGroups;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlayerFeedbackDialogKt$PlayerFeedbackDialog$1$1(SnapshotStateList<IssueGroup> snapshotStateList, Continuation<? super PlayerFeedbackDialogKt$PlayerFeedbackDialog$1$1> continuation) {
        super(2, continuation);
        this.$issueGroups = snapshotStateList;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PlayerFeedbackDialogKt$PlayerFeedbackDialog$1$1(this.$issueGroups, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            SnapshotStateList<IssueGroup> snapshotStateList = this.$issueGroups;
            ArrayList arrayList = new ArrayList();
            arrayList.add("无法正常播放，提示播放失败");
            arrayList.add("头像框正常展示，视频页面黑屏");
            arrayList.add("头像框未展示，视频页面黑屏");
            arrayList.add("视频一直在加载，无法播放");
            snapshotStateList.add(new IssueGroup("无法播放视频", "237612", CollectionsKt___CollectionsKt.toList(arrayList)));
            arrayList.clear();
            arrayList.add("播放过程中画面展示不全");
            arrayList.add("画面展示色彩异常(例如:红色、黑色、白色等)");
            arrayList.add("画面不清晰");
            arrayList.add("画面有马赛克");
            arrayList.add("画面有条纹遮挡物");
            arrayList.add("串其他视频画面");
            snapshotStateList.add(new IssueGroup("视频画面展示异常", "237615", CollectionsKt___CollectionsKt.toList(arrayList)));
            arrayList.clear();
            arrayList.add("视频画面不能动，但上下滑动视频正常");
            arrayList.add("视频播放正常，但无法上下滑动视频");
            arrayList.add("刚发布的视频，播放时不流畅");
            arrayList.add("播放过程中，视频卡一会然后播放");
            snapshotStateList.add(new IssueGroup("播放过程卡顿", "237614", CollectionsKt___CollectionsKt.toList(arrayList)));
            arrayList.clear();
            arrayList.add("画面正常播放，但没有声音");
            arrayList.add("播放过程有声音、但没有画面");
            arrayList.add("声音与视频播放不同步");
            arrayList.add("播放音量忽大忽小");
            snapshotStateList.add(new IssueGroup("声音或音量异常", "237613", CollectionsKt___CollectionsKt.toList(arrayList)));
            arrayList.clear();
            snapshotStateList.add(new IssueGroup("播放过程中闪退", "237616", CollectionsKt__CollectionsKt.emptyList()));
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
