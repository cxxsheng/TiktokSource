package com.ss.android.ugc.flow.impl.feed;

import X.C815390Vry;
import android.os.Bundle;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.ServiceManagerExt;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.flow.api.IFlowBizService;
import com.ss.android.ugc.flow.api.IFlowPluginService;
import com.ss.android.ugc.flow.api.VideoDataParam;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.flow.impl.feed.FeedFlowPresenter$showFragmentWithSg$1$1", f = "FeedFlowPresenter.kt", i = {}, l = {134}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class FeedFlowPresenter$showFragmentWithSg$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ long $enterSession;
    public final /* synthetic */ Bundle $extraBundle;
    public final /* synthetic */ IFlowBizService $this_apply;
    public final /* synthetic */ VideoItemParams $videoItemParams;
    public int label;
    public final /* synthetic */ C815390Vry this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FeedFlowPresenter$showFragmentWithSg$1$1(VideoItemParams videoItemParams, long j, IFlowBizService iFlowBizService, C815390Vry c815390Vry, Bundle bundle, Continuation<? super FeedFlowPresenter$showFragmentWithSg$1$1> continuation) {
        super(2, continuation);
        this.$videoItemParams = videoItemParams;
        this.$enterSession = j;
        this.$this_apply = iFlowBizService;
        this.this$0 = c815390Vry;
        this.$extraBundle = bundle;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FeedFlowPresenter$showFragmentWithSg$1$1(this.$videoItemParams, this.$enterSession, this.$this_apply, this.this$0, this.$extraBundle, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean z;
        String str;
        String str2;
        String uid;
        String nickname;
        UrlModel urlModel;
        List<String> urlList;
        UrlModel cover;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            Video video = this.$videoItemParams.getAweme().getVideo();
            List<String> urlList2 = null;
            if (video != null && (cover = video.getCover()) != null) {
                urlList2 = cover.getUrlList();
            }
            int duration = 0;
            if (urlList2 != null && !urlList2.isEmpty()) {
                z = false;
            } else {
                z = true;
            }
            String str3 = "";
            if (z) {
                str = "";
            } else {
                str = (String) CollectionsKt___CollectionsKt.first((List) urlList2);
            }
            User author = this.$videoItemParams.getAweme().getAuthor();
            if (author == null || (urlModel = author.avatar168x168) == null || (urlList = urlModel.getUrlList()) == null || urlList.isEmpty()) {
                str2 = "";
            } else {
                str2 = (String) CollectionsKt___CollectionsKt.first((List) urlList);
            }
            IFlowPluginService iFlowPluginService = (IFlowPluginService) ServiceManagerExt.getOrNull(Reflection.getOrCreateKotlinClass(IFlowPluginService.class));
            if (iFlowPluginService != null) {
                String aid = this.$videoItemParams.getAweme().getAid();
                User author2 = this.$videoItemParams.getAweme().getAuthor();
                if (author2 == null || (uid = author2.getUid()) == null) {
                    uid = "";
                }
                Intrinsics.checkNotNull(str2);
                Intrinsics.checkNotNull(str);
                String desc = this.$videoItemParams.getAweme().getDesc();
                if (desc == null) {
                    desc = "";
                }
                User author3 = this.$videoItemParams.getAweme().getAuthor();
                if (author3 != null && (nickname = author3.getNickname()) != null) {
                    str3 = nickname;
                }
                Video video2 = this.$videoItemParams.getAweme().getVideo();
                if (video2 != null) {
                    duration = video2.getDuration();
                }
                VideoDataParam videoDataParam = new VideoDataParam(duration, this.$enterSession, aid, str, str3, desc, uid, str2);
                this.label = 1;
                if (iFlowPluginService.saveMessageSuspend(videoDataParam, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        }
        this.$this_apply.LJI(this.this$0.getQContext().context(), this.$extraBundle);
        return Unit.INSTANCE;
    }
}
