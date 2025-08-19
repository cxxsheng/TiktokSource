package com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.biz.live;

import X.C1847130y3g;
import X.C1847620y4T;
import X.InterfaceC2397151Ily;
import android.text.TextUtils;
import com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.interfaces.SendRespSliceFactory;
import com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.tools.monitor.MonitorPipeLine;
import io.reactivex.Observable;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class VsLiveSendResp implements SendRespSliceFactory {
    public static volatile VsLiveSendResp LIZ;

    public static VsLiveSendResp LJ() {
        if (LIZ == null) {
            synchronized (VsLiveSendResp.class) {
                if (LIZ == null) {
                    LIZ = new VsLiveSendResp();
                }
            }
        }
        return LIZ;
    }

    @Override // X.InterfaceC1853810yES
    public final InterfaceC2397151Ily<C1847620y4T, C1847620y4T> LIZLLL() {
        return new MonitorPipeLine<C1847620y4T, C1847620y4T>() { // from class: X.0y4Q
            @Override // com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.tools.monitor.MonitorPipeLine
            public final String LIZIZ() {
                return "share_vs_live_mob_send_resp";
            }

            @Override // com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.tools.monitor.MonitorPipeLine
            public final Observable<C1847620y4T> LIZLLL(C1847620y4T c1847620y4T, C1847130y3g shareContext) {
                long jLJ;
                C1847620y4T state = c1847620y4T;
                Intrinsics.checkNotNullParameter(state, "state");
                Intrinsics.checkNotNullParameter(shareContext, "shareContext");
                C1724620us5 c1724620us5 = shareContext.LIZ;
                boolean z = state.LIZJ;
                Map<String, String> map = c1724620us5.LJIJI;
                if (map != null) {
                    if (z) {
                        jLJ = -1;
                    } else {
                        jLJ = C1754620veT.LJ(state.LIZLLL.getConversationId());
                    }
                    map.put("to_user_id", String.valueOf(jLJ));
                    String string = shareContext.LIZJ.getExtras().getString("vs_scene_source", null);
                    if (string != null) {
                        map.put("vs_scene_source", string);
                    }
                    String str = C1848800y6N.LIZ;
                    C1866710yZG.LJFF("vs_video_share_success", map);
                    C1866710yZG.LJFF("vs_livesdk_share_video_success", map);
                }
                Observable<C1847620y4T> observableJust = Observable.just(state);
                Intrinsics.checkNotNullExpressionValue(observableJust, "just(...)");
                return observableJust;
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.interfaces.SendRespSliceFactory
    public final boolean LIZIZ(C1847620y4T input, C1847130y3g shareContext) {
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(shareContext, "shareContext");
        return TextUtils.equals("live_episode", shareContext.LIZJ.getItemType());
    }
}
