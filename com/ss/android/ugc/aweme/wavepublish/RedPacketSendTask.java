package com.ss.android.ugc.aweme.wavepublish;

import X.AbstractC753930Tb2;
import X.C0GHI;
import X.C0GUT;
import X.C0R93;
import X.C0T41;
import X.C0T42;
import X.C0T50;
import X.C1G59;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.wave.core.WaveNode;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishModel;
import com.ss.android.ugc.aweme.shortvideo.redpacket.RedPacketSettings;
import com.ss.android.ugc.aweme.shortvideo.tc21.RedPacketInfo;
import com.ss.android.ugc.aweme.shortvideo.tc21.api.RedPacketApi;
import com.ss.android.ugc.aweme.shortvideo.tc21.def.RedPacketType;
import java.util.Iterator;
import kotlin.jvm.internal.ALambdaS2S0400100_9;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class RedPacketSendTask extends AbstractC753930Tb2 {
    @Override // X.AbstractC753930Tb2
    public final void LIZJ(C0T42 args, C0R93 handler) {
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(handler, "handler");
        Iterator<T> it = args.LIZ.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (next instanceof C0T41) {
                if (next != null) {
                    C0T41 c0t41 = (C0T41) next;
                    Iterator<T> it2 = args.LIZ.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            break;
                        }
                        Object next2 = it2.next();
                        if (next2 instanceof C0T50) {
                            if (next2 != null) {
                                VideoPublishEditModel videoPublishEditModel = c0t41.LIZ;
                                PublishModel publishModel = ((C0T50) next2).LIZ;
                                if (!videoPublishEditModel.isSimpleRedPacketVideo()) {
                                    ((WaveNode.StartNodeCallback) handler).LIZIZ(null, true);
                                    return;
                                }
                                RedPacketInfo redPacketInfo = videoPublishEditModel.redPacketInfo;
                                Intrinsics.checkNotNull(redPacketInfo);
                                String couponId = redPacketInfo.getCouponId();
                                if (couponId != null && couponId.length() != 0) {
                                    String redPacketId = redPacketInfo.getRedPacketId();
                                    if (redPacketId != null && redPacketId.length() != 0) {
                                        C0GHI c0ghi = C0GHI.LIZIZ;
                                        StringBuilder sb = StringBuilderCache.get();
                                        sb.append("RedPacketSendTask coupon rp id = ");
                                        sb.append(redPacketInfo.getRedPacketId());
                                        C1G59.LJIILIIL(c0ghi, StringBuilderCache.release(sb));
                                        ((WaveNode.StartNodeCallback) handler).LIZIZ(null, true);
                                        return;
                                    }
                                    String redPacketOrderId = redPacketInfo.getRedPacketOrderId();
                                    if (redPacketOrderId == null || redPacketOrderId.length() == 0) {
                                        C1G59.LJIILIIL(C0GHI.LIZIZ, "RedPacketSendTask coupon rp out order id = null");
                                        StringBuilder sb2 = StringBuilderCache.get();
                                        sb2.append(videoPublishEditModel.getEditContextModel().getCreationId());
                                        sb2.append('_');
                                        sb2.append(System.currentTimeMillis());
                                        redPacketInfo.setRedPacketOrderId(StringBuilderCache.release(sb2));
                                    }
                                    int couponRpDefaultCnt = RedPacketSettings.LIZ().getCouponRpDefaultCnt();
                                    RedPacketType redPacketType = RedPacketType.FRIEND;
                                    long jCurrentTimeMillis = System.currentTimeMillis();
                                    RedPacketApi.Companion companion = RedPacketApi.LIZ;
                                    boolean zIsMicroGameSwitchOn = redPacketInfo.isMicroGameSwitchOn();
                                    String mgAppId = redPacketInfo.getMgAppId();
                                    String couponId2 = redPacketInfo.getCouponId();
                                    Intrinsics.checkNotNull(couponId2);
                                    Integer redPacketNum = redPacketInfo.getRedPacketNum();
                                    if (redPacketNum != null) {
                                        couponRpDefaultCnt = redPacketNum.intValue();
                                    }
                                    String redPacketOrderId2 = redPacketInfo.getRedPacketOrderId();
                                    Intrinsics.checkNotNull(redPacketOrderId2);
                                    String creationId = videoPublishEditModel.getEditContextModel().getCreationId();
                                    if (creationId == null) {
                                        creationId = "";
                                    }
                                    C0GUT c0gut = new C0GUT(couponRpDefaultCnt, redPacketOrderId2, creationId);
                                    ALambdaS2S0400100_9 aLambdaS2S0400100_9 = new ALambdaS2S0400100_9(redPacketInfo, this, publishModel, jCurrentTimeMillis, handler, 0);
                                    ALambdaS893S0100000_9 aLambdaS893S0100000_9 = new ALambdaS893S0100000_9(handler, 1026);
                                    companion.getClass();
                                    RedPacketApi.Companion.LIZIZ(zIsMicroGameSwitchOn, mgAppId, couponId2, c0gut, redPacketType, aLambdaS2S0400100_9, aLambdaS893S0100000_9);
                                    return;
                                }
                                ((WaveNode.StartNodeCallback) handler).LIZIZ(null, true);
                                return;
                            }
                        }
                    }
                    throw new NullPointerException("null cannot be cast to non-null type com.ss.android.ugc.aweme.wavepublish.PublishModelContainer");
                }
            }
        }
        throw new NullPointerException("null cannot be cast to non-null type com.ss.android.ugc.aweme.wavepublish.EditModelContainer");
    }
}
