package com.ss.android.ugc.aweme.minigame_impl.merge.share;

import com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishModel;
import com.ss.android.ugc.aweme.shortvideo.publish.State;
import kotlin.Deprecated;

/* loaded from: classes11.dex */
public class MiniGameMergePublishCallback implements PublishCallback {
    @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
    public String getTag() {
        return "MiniGameShortVideoPublishCallback";
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
    public void onNoClickProgress(int i, PublishModel publishModel) {
        PublishCallback.DefaultImpls.onNoClickProgress(this, i, publishModel);
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
    public void onProgress(int i, PublishModel publishModel) {
        PublishCallback.DefaultImpls.onProgress(this, i, publishModel);
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
    public void onStageUpdateV2(String str, float f) {
        PublishCallback.DefaultImpls.onStageUpdateV2(this, str, f);
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0068  */
    @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onFinish(com.ss.android.ugc.aweme.shortvideo.publish.EndResult r7, com.ss.android.ugc.aweme.shortvideo.publish.PublishModel r8) {
        /*
            r6 = this;
            java.lang.String r0 = "result"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.lang.String r0 = "model"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback.DefaultImpls.onFinish(r6, r7, r8)
            java.lang.Class<com.ss.android.ugc.aweme.services.video.IMiniGameMergePublishService> r0 = com.ss.android.ugc.aweme.services.video.IMiniGameMergePublishService.class
            r4 = 0
            java.lang.Object r2 = com.ss.android.ugc.MonsterSingleTon.getServiceFromMap(r0, r4)
            if (r2 == 0) goto L6a
            com.ss.android.ugc.aweme.services.video.IMiniGamePublishCallback r2 = (com.ss.android.ugc.aweme.services.video.IMiniGamePublishCallback) r2
        L18:
            boolean r0 = r7 instanceof X.C502410JgK
            if (r0 == 0) goto L6f
            X.0JgK r7 = (X.C502410JgK) r7
            com.ss.android.ugc.aweme.shortvideo.CreateBaseAwemeResponse r5 = r7.LIZ
            java.lang.String r0 = "null cannot be cast to non-null type com.ss.android.ugc.aweme.shortvideo.CreateAwemeResponse"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r5, r0)
            com.ss.android.ugc.aweme.shortvideo.CreateAwemeResponse r5 = (com.ss.android.ugc.aweme.shortvideo.CreateAwemeResponse) r5
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r5.aweme
            if (r0 == 0) goto L31
            java.lang.String r3 = r0.getAid()
            if (r3 != 0) goto L33
        L31:
            java.lang.String r3 = ""
        L33:
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r5.aweme
            if (r0 == 0) goto L68
            com.ss.android.ugc.aweme.feed.model.AwemeStatus r0 = r0.getStatus()
            if (r0 == 0) goto L68
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r5.aweme
            com.ss.android.ugc.aweme.feed.model.AwemeStatus r0 = r0.getStatus()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            java.lang.Boolean r0 = r0.isPrivate
            if (r0 == 0) goto L68
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r5.aweme
            com.ss.android.ugc.aweme.feed.model.AwemeStatus r0 = r0.getStatus()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            java.lang.Boolean r0 = r0.isPrivate
            boolean r0 = X.C0G0D.LIZLLL(r0)
            if (r0 == 0) goto L68
            r1 = 1
        L5c:
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r5.aweme
            if (r0 == 0) goto L64
            boolean r4 = r0.isStory()
        L64:
            r2.onSuccess(r3, r1, r4)
            return
        L68:
            r1 = 0
            goto L5c
        L6a:
            com.ss.android.ugc.aweme.minigame_impl.merge.MiniGamePublishServiceImpl r2 = com.ss.android.ugc.aweme.minigame_impl.merge.MiniGamePublishServiceImpl.LIZ()
            goto L18
        L6f:
            boolean r0 = r7 instanceof X.C520050KKy
            if (r0 == 0) goto L7d
            X.0KKy r7 = (X.C520050KKy) r7
            java.lang.String r0 = r7.toString()
            r2.onError(r0)
            return
        L7d:
            boolean r0 = r7 instanceof X.C519560KJb
            if (r0 == 0) goto L8a
            r7.getClass()
            java.lang.String r0 = "Cancel"
            r2.onCancel(r0)
            return
        L8a:
            kotlin.NoWhenBranchMatchedException r0 = new kotlin.NoWhenBranchMatchedException
            r0.<init>()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.minigame_impl.merge.share.MiniGameMergePublishCallback.onFinish(com.ss.android.ugc.aweme.shortvideo.publish.EndResult, com.ss.android.ugc.aweme.shortvideo.publish.PublishModel):void");
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
    @Deprecated(message = "请使用onStageUpdateV2")
    public void onStageUpdate(String str, State state, PublishModel publishModel, Object obj) {
        PublishCallback.DefaultImpls.onStageUpdate(this, str, state, publishModel, obj);
    }
}
