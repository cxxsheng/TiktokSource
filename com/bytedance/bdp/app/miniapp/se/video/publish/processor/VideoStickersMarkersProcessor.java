package com.bytedance.bdp.app.miniapp.se.video.publish.processor;

import X.AbstractC1808180x2r;
import android.app.Activity;
import android.text.TextUtils;
import com.bytedance.bdp.app.miniapp.se.video.model.VideoExtraInfo;
import com.bytedance.bdp.app.miniapp.se.video.publish.model.VideoPublishCallbackData;
import com.bytedance.bdp.app.miniapp.se.video.publish.model.VideoPublishInfo;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bdp.appbase.chain.PuppetValue;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.hostimpl.aweme.BdpAwemeService;
import com.bytedance.bdp.serviceapi.hostimpl.aweme.model.AwemeAccountInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.tt.miniapp.util.UserInfoUtil;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS611S0200000_35;
import kotlin.jvm.internal.ALambdaS972S0100000_35;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class VideoStickersMarkersProcessor extends AbstractC1808180x2r<VideoPublishInfo, VideoPublishCallbackData> {
    public String LIZIZ;

    @Override // X.AbstractC1808180x2r
    public final String LIZ() {
        return "miniapp_video_process_VideoStickersMarkersProcessor";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoStickersMarkersProcessor(BdpAppContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZIZ = "";
    }

    @Override // X.AbstractC1808180x2r
    public final Chain<VideoPublishInfo> LIZJ(VideoPublishInfo videoPublishInfo) {
        VideoPublishInfo params = videoPublishInfo;
        Intrinsics.checkNotNullParameter(params, "params");
        return Chain.Companion.create().map(new ALambdaS611S0200000_35(params, this, 21));
    }

    @Override // X.AbstractC1808180x2r
    public final Chain<VideoPublishInfo> LIZLLL(VideoPublishInfo videoPublishInfo) {
        VideoPublishInfo params = videoPublishInfo;
        Intrinsics.checkNotNullParameter(params, "params");
        this.LIZIZ = VideoExtraInfo.optString$default(params.getExtraInfo(), "sticker_id", null, 2, null);
        return Chain.Companion.create().map(new ALambdaS611S0200000_35(params, this, 22)).map(new ALambdaS972S0100000_35(this, 13)).map(new ALambdaS972S0100000_35(this, 14)).join(new ALambdaS972S0100000_35(this, 15)).join(new ALambdaS972S0100000_35(this, 16)).join(new ALambdaS972S0100000_35(this, 17));
    }

    public final Chain<AwemeAccountInfo> LJI(final String str, final String str2) {
        if (TextUtils.isEmpty(str2)) {
            return Chain.Companion.simple(null);
        }
        return Chain.Companion.create().map(new Function2<Flow, Object, AwemeAccountInfo>() { // from class: com.bytedance.bdp.app.miniapp.se.video.publish.processor.VideoStickersMarkersProcessor$getAwemeAccountInfo$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ AwemeAccountInfo invoke(Flow flow, Object obj) {
                Flow map = flow;
                Intrinsics.checkNotNullParameter(map, "$this$map");
                final PuppetValue puppetValueSuspendChain = map.suspendChain();
                Activity currentActivity = this.this$0.LIZ.getCurrentActivity();
                Intrinsics.checkNotNull(currentActivity);
                UserInfoUtil.getUid(currentActivity, str, str2, new UserInfoUtil.GetUidListener() { // from class: X.0x1v
                    @Override // com.tt.miniapp.util.UserInfoUtil.GetUidListener
                    public final void onSuccess(String openId, String uid) {
                        Intrinsics.checkNotNullParameter(openId, "openId");
                        Intrinsics.checkNotNullParameter(uid, "uid");
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("get uid success: ");
                        sb.append(uid);
                        BdpLogger.i("miniapp_video_process_VideoStickersMarkersProcessor", StringBuilderCache.release(sb));
                        if (!TextUtils.isEmpty(openId) && !TextUtils.isEmpty(uid)) {
                            BdpAwemeService bdpAwemeService = (BdpAwemeService) BdpManager.getInst().getService(BdpAwemeService.class);
                            final PuppetValue<AwemeAccountInfo> puppetValue = puppetValueSuspendChain;
                            bdpAwemeService.getAwemeAccountInfo(uid, "", new BdpAwemeService.GetAwemeAccountInfoListener() { // from class: X.0x1w
                                @Override // com.bytedance.bdp.serviceapi.hostimpl.aweme.BdpAwemeService.GetAwemeAccountInfoListener
                                public final void onResponse(AwemeAccountInfo awemeAccountInfo) {
                                    if (awemeAccountInfo != null && !TextUtils.isEmpty(awemeAccountInfo.getUid()) && !TextUtils.isEmpty(awemeAccountInfo.getNickname())) {
                                        StringBuilder sb2 = StringBuilderCache.get();
                                        sb2.append("get aweme account info success: ");
                                        sb2.append(awemeAccountInfo);
                                        BdpLogger.i("miniapp_video_process_VideoStickersMarkersProcessor", StringBuilderCache.release(sb2));
                                        puppetValue.resume(awemeAccountInfo);
                                        return;
                                    }
                                    BdpLogger.e("miniapp_video_process_VideoStickersMarkersProcessor", "get aweme account info fail");
                                    puppetValue.resume(null);
                                }
                            });
                            return;
                        }
                        puppetValueSuspendChain.resume(null);
                    }

                    @Override // com.tt.miniapp.util.UserInfoUtil.GetUidListener
                    public final void onFail(String str3, int i, String str4) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("get uid fail: ");
                        sb.append(str4);
                        BdpLogger.e("miniapp_video_process_VideoStickersMarkersProcessor", StringBuilderCache.release(sb));
                        puppetValueSuspendChain.resume(null);
                    }
                });
                return (AwemeAccountInfo) puppetValueSuspendChain.suspend();
            }
        });
    }

    @Override // X.AbstractC1808180x2r
    public final VideoPublishCallbackData LJ(VideoPublishInfo params, VideoPublishCallbackData videoPublishCallbackData) {
        VideoPublishCallbackData callbackData = videoPublishCallbackData;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callbackData, "callbackData");
        if (TextUtils.isEmpty(this.LIZIZ)) {
            return callbackData.copy(callbackData.reportExtra, null, callbackData.anchorAttach, callbackData.publishMpId, callbackData.type, callbackData.taskResult);
        }
        return callbackData;
    }
}
