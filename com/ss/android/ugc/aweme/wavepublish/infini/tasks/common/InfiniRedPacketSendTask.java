package com.ss.android.ugc.aweme.wavepublish.infini.tasks.common;

import X.AbstractC753930Tb2;
import X.C0GHI;
import X.C0GUT;
import X.C0R93;
import X.C0T42;
import X.C0T50;
import X.C1G59;
import X.C744950T3y;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.wave.core.WaveNode;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.redpacket.RedPacketSettings;
import com.ss.android.ugc.aweme.shortvideo.tc21.RedPacketInfo;
import com.ss.android.ugc.aweme.shortvideo.tc21.api.RedPacketApi;
import com.ss.android.ugc.aweme.shortvideo.tc21.def.RedPacketType;
import com.ss.ugc.aweme.creative.RedPacketModel;
import java.util.Iterator;
import kotlin.jvm.internal.ALambdaS2S0400100_9;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class InfiniRedPacketSendTask extends AbstractC753930Tb2 {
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
            if (next instanceof C0T50) {
                if (next != null) {
                    Iterator<T> it2 = args.LIZ.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            break;
                        }
                        Object next2 = it2.next();
                        if (next2 instanceof C744950T3y) {
                            if (next2 != null) {
                                CreationData creationData = ((C744950T3y) next2).LIZ;
                                RedPacketModel redPacketModel = creationData.getRedPacketModel();
                                if (!CreationReviewerExtKt.LLZZJLIL(creationData)) {
                                    ((WaveNode.StartNodeCallback) handler).LIZIZ(null, true);
                                    return;
                                }
                                RedPacketInfo redPacketInfo = redPacketModel.getRedPacketInfo();
                                Intrinsics.checkNotNull(redPacketInfo);
                                String couponId = redPacketInfo.getCouponId();
                                if (couponId != null && couponId.length() != 0) {
                                    String redPacketId = redPacketInfo.getRedPacketId();
                                    if (redPacketId != null && redPacketId.length() != 0) {
                                        C0GHI c0ghi = C0GHI.LIZIZ;
                                        StringBuilder sb = StringBuilderCache.get();
                                        sb.append("InfiniRedPacketSendTask coupon rp id = ");
                                        sb.append(redPacketInfo.getRedPacketId());
                                        C1G59.LIZJ(c0ghi, StringBuilderCache.release(sb));
                                        ((WaveNode.StartNodeCallback) handler).LIZIZ(null, true);
                                        return;
                                    }
                                    String redPacketOrderId = redPacketInfo.getRedPacketOrderId();
                                    if (redPacketOrderId == null || redPacketOrderId.length() == 0) {
                                        C1G59.LIZJ(C0GHI.LIZIZ, "InfiniRedPacketSendTask coupon rp out order id = null");
                                        StringBuilder sb2 = StringBuilderCache.get();
                                        sb2.append(creationData.getEditContextModel().getCreationId());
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
                                    String creationId = creationData.getEditContextModel().getCreationId();
                                    if (creationId == null) {
                                        creationId = "";
                                    }
                                    C0GUT c0gut = new C0GUT(couponRpDefaultCnt, redPacketOrderId2, creationId);
                                    ALambdaS2S0400100_9 aLambdaS2S0400100_9 = new ALambdaS2S0400100_9(redPacketInfo, this, creationData, jCurrentTimeMillis, handler, 1);
                                    ALambdaS893S0100000_9 aLambdaS893S0100000_9 = new ALambdaS893S0100000_9(handler, 1028);
                                    companion.getClass();
                                    RedPacketApi.Companion.LIZIZ(zIsMicroGameSwitchOn, mgAppId, couponId2, c0gut, redPacketType, aLambdaS2S0400100_9, aLambdaS893S0100000_9);
                                    return;
                                }
                                ((WaveNode.StartNodeCallback) handler).LIZIZ(null, true);
                                return;
                            }
                        }
                    }
                    throw new NullPointerException("null cannot be cast to non-null type com.ss.android.ugc.aweme.wavepublish.CreationDataContainer");
                }
            }
        }
        throw new NullPointerException("null cannot be cast to non-null type com.ss.android.ugc.aweme.wavepublish.PublishModelContainer");
    }
}
