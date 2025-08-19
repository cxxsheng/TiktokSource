package com.ss.android.ugc.aweme.videoanalyzeentrance.eventmanager.chapter.coveredit;

import X.C2264321DdD;
import X.InterfaceC1079990e6M;
import X.InterfaceC2264301DdB;
import X.InterfaceC550250LbI;
import android.content.Context;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.Hive;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.services.coverchoose.CoverChooseConfig;
import com.ss.android.ugc.aweme.services.coverchoose.ICoverChooseJumpResultListener;
import com.ss.android.ugc.aweme.services.coverchoose.ICoverChooseService;
import com.ss.android.ugc.aweme.videoanalyzeentrance.VideoAnalyzePopupData;
import kotlin.jvm.internal.AFLambdaS462S0000000_48;
import kotlin.jvm.internal.ALambdaS357S0300000_48;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class CoverEditJsManager implements InterfaceC2264301DdB {
    public static final /* synthetic */ int LJI = 0;
    public final InterfaceC550250LbI LIZ;
    public final Context LIZIZ;
    public final VideoAnalyzePopupData LIZJ;
    public InterfaceC1079990e6M LIZLLL;
    public final C2264321DdD LJ;
    public final CoverEditJsManager$goToOptimize$1 LJFF;

    @Override // X.InterfaceC2264301DdB
    public final void onDestroyView() {
        EventCenter.unregisterJsEventSubscriber("event_cover_go_opt", this.LJFF);
        Hive.INSTANCE.loadServiceByUser(ICoverChooseService.class, "homepage_bottom_bar", AFLambdaS462S0000000_48.get$arr$(11));
    }

    @Override // X.InterfaceC2264301DdB
    public final void LIZ(InterfaceC1079990e6M listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LIZLLL = listener;
        EventCenter.registerJsEventSubscriber("event_cover_go_opt", this.LJFF);
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.1DdD] */
    /* JADX WARN: Type inference failed for: r0v2, types: [com.ss.android.ugc.aweme.videoanalyzeentrance.eventmanager.chapter.coveredit.CoverEditJsManager$goToOptimize$1] */
    public CoverEditJsManager(InterfaceC550250LbI mManagerContext, Context context, VideoAnalyzePopupData videoAnalyzePopupData) {
        Intrinsics.checkNotNullParameter(mManagerContext, "mManagerContext");
        this.LIZ = mManagerContext;
        this.LIZIZ = context;
        this.LIZJ = videoAnalyzePopupData;
        this.LJ = new ICoverChooseJumpResultListener() { // from class: X.1DdD
            @Override // com.ss.android.ugc.aweme.services.coverchoose.ICoverChooseJumpResultListener
            public final void fail() {
            }

            @Override // com.ss.android.ugc.aweme.services.coverchoose.ICoverChooseJumpResultListener
            public final void success() {
                InterfaceC1079990e6M interfaceC1079990e6M = this.LIZ.LIZLLL;
                if (interfaceC1079990e6M != null) {
                    interfaceC1079990e6M.closePanel();
                }
            }
        };
        this.LJFF = new JsEventSubscriber() { // from class: com.ss.android.ugc.aweme.videoanalyzeentrance.eventmanager.chapter.coveredit.CoverEditJsManager$goToOptimize$1
            @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
            public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
                String string;
                Aweme aweme;
                String aid;
                String str;
                Integer popupType;
                Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
                XReadableMap params = jsEvent.getParams();
                String aid2 = null;
                if (params != null) {
                    string = params.getString("aid");
                } else {
                    string = null;
                }
                VideoItemParams value = this.a.LIZ.getViewModel().c.getValue();
                if (value != null) {
                    aweme = value.getAweme();
                } else {
                    aweme = null;
                }
                CoverEditJsManager coverEditJsManager = this.a;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("goToOptimize >>> target aid = ");
                sb.append(string);
                sb.append(" , current aid = ");
                if (aweme != null) {
                    aid = aweme.getAid();
                } else {
                    aid = null;
                }
                sb.append(aid);
                StringBuilderCache.release(sb);
                coverEditJsManager.getClass();
                if (string != null) {
                    if (aweme != null) {
                        aid2 = aweme.getAid();
                    }
                    if (Intrinsics.areEqual(string, aid2)) {
                        CoverEditJsManager coverEditJsManager2 = this.a;
                        if (coverEditJsManager2.LIZIZ != null) {
                            VideoAnalyzePopupData videoAnalyzePopupData2 = coverEditJsManager2.LIZJ;
                            if (videoAnalyzePopupData2 != null && (popupType = videoAnalyzePopupData2.getPopupType()) != null && popupType.intValue() > 0) {
                                str = "personal_homepage_covertag";
                            } else {
                                str = "personal_homepage";
                            }
                            Hive.INSTANCE.loadServiceByUser(ICoverChooseService.class, "homepage_bottom_bar", new ALambdaS357S0300000_48(coverEditJsManager2, aweme, new CoverChooseConfig(str, coverEditJsManager2.LJ), 3));
                        }
                    }
                }
            }
        };
    }
}
