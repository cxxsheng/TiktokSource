package com.ss.android.ugc.aweme.im.sdk.chat.banner;

import X.C1754270vdu;
import X.C1754620veT;
import X.C1849320y7D;
import X.C1866710yZG;
import X.InterfaceC1726140uuX;
import com.bytedance.ies.im.core.client.ConversationModelImpl;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.im.service.IIMMainProxy;
import com.ss.android.ugc.aweme.im.service.IIMXRtcProxy;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class IMGroupVoipRoomInfoManager {
    public static final /* synthetic */ int LJIIIIZZ = 0;
    public final String LIZ;
    public final ConversationModelImpl LIZIZ;
    public InterfaceC1726140uuX LIZJ;
    public Long LIZLLL;
    public boolean LJ;
    public boolean LJFF;
    public int LJI;
    public int LJII;

    public final void LIZIZ() {
        IIMXRtcProxy xrtcProxy;
        if (this.LJFF) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("unObserveRoomInfo hasRegisteredRoomInfo: ");
            sb.append(this.LJFF);
            sb.append(", roomId: ");
            sb.append(this.LIZLLL);
            IMLog.LIZIZ("IMGroupVoipRoomInfoManager", StringBuilderCache.release(sb));
            Long l = this.LIZLLL;
            if (l != null) {
                long jLongValue = l.longValue();
                InterfaceC1726140uuX interfaceC1726140uuX = this.LIZJ;
                if (interfaceC1726140uuX != null) {
                    interfaceC1726140uuX.LJFF();
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("unObserveSimpleRoomInfo: roomId: ");
                sb2.append(jLongValue);
                IMLog.i("RtcChatCallHelper", StringBuilderCache.release(sb2));
                IIMMainProxy proxy = C1754270vdu.LIZ().getProxy();
                if (proxy != null && (xrtcProxy = proxy.getXrtcProxy()) != null) {
                    xrtcProxy.LJJIZ(jLongValue);
                }
            }
            this.LJFF = false;
        }
    }

    public IMGroupVoipRoomInfoManager(String conversationId) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        this.LIZ = conversationId;
        this.LJII = 6;
        this.LIZIZ = C1754620veT.LIZ(conversationId);
    }

    public final void LIZ(final Long l, final boolean z) {
        IIMXRtcProxy xrtcProxy;
        if (!this.LJFF && l != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("observeRoomInfo hasRegisteredRoomInfo: ");
            sb.append(this.LJFF);
            sb.append(", roomId: ");
            sb.append(l);
            IMLog.LIZIZ("IMGroupVoipRoomInfoManager", StringBuilderCache.release(sb));
            long jLongValue = l.longValue();
            Function6<Long, Integer, String, List<? extends Long>, List<? extends String>, Integer, Unit> function6 = new Function6<Long, Integer, String, List<? extends Long>, List<? extends String>, Integer, Unit>() { // from class: com.ss.android.ugc.aweme.im.sdk.chat.banner.IMGroupVoipRoomInfoManager$observeRoomInfo$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(6);
                }

                @Override // kotlin.jvm.functions.Function6
                public /* bridge */ /* synthetic */ Unit invoke(Long l2, Integer num, String str, List<? extends Long> list, List<? extends String> list2, Integer num2) {
                    boolean z2;
                    String str2;
                    l2.longValue();
                    Integer num3 = num;
                    List<? extends Long> list3 = list;
                    List<? extends String> list4 = list2;
                    Integer num4 = num2;
                    if (list3 != null && !list3.isEmpty()) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    if (!z2 && list4 != null && !list4.isEmpty()) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("roomId: ");
                        sb2.append(l);
                        sb2.append(", isUidList: ");
                        sb2.append(list3.size());
                        sb2.append(" > 0 and IMGroupTopBannerManager canShow");
                        IMLog.LIZIZ("IMGroupVoipRoomInfoManager", StringBuilderCache.release(sb2));
                        InterfaceC1726140uuX interfaceC1726140uuX = this.LIZJ;
                        if (interfaceC1726140uuX != null) {
                            interfaceC1726140uuX.LIZJ(list3, list4);
                        }
                        if (num4 != null) {
                            this.LJII = num4.intValue();
                        }
                        this.LJI = list3.size();
                        if (z) {
                            if (num3 != null && num3.intValue() == 0) {
                                str2 = UGCMonitor.TYPE_VIDEO;
                            } else {
                                str2 = "audio";
                            }
                            C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
                            c1849320y7D.LJJIFFI("media_type", str2);
                            C1866710yZG.LJFF("video_call_join_banner_show", c1849320y7D.builder());
                        }
                    } else {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("roomId: ");
                        sb3.append(l);
                        sb3.append(", IMGroupTopBannerManager dismiss");
                        IMLog.LIZIZ("IMGroupVoipRoomInfoManager", StringBuilderCache.release(sb3));
                        InterfaceC1726140uuX interfaceC1726140uuX2 = this.LIZJ;
                        if (interfaceC1726140uuX2 != null) {
                            interfaceC1726140uuX2.LJFF();
                        }
                        this.LIZIZ();
                    }
                    return Unit.INSTANCE;
                }
            };
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("observeSimpleRoomInfo: roomId: ");
            sb2.append(jLongValue);
            IMLog.i("RtcChatCallHelper", StringBuilderCache.release(sb2));
            IIMMainProxy proxy = C1754270vdu.LIZ().getProxy();
            if (proxy != null && (xrtcProxy = proxy.getXrtcProxy()) != null) {
                xrtcProxy.LJIJI(jLongValue, function6);
            }
            this.LJFF = true;
        }
    }
}
