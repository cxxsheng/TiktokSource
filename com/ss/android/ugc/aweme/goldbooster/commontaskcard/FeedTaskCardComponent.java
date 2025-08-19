package com.ss.android.ugc.aweme.goldbooster.commontaskcard;

import O.O;
import X.C1022180cb7;
import X.C1144030fle;
import X.C1D5G;
import X.C853103Ew;
import X.InterfaceC1005100c9Z;
import X.InterfaceC1140790fgQ;
import X.InterfaceC1659530tB6;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LiveData;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.pitaya.api.PTYMessageHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.downgradeimpl.DowngradeFeedTaskGuideService;
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import com.ss.android.ugc.aweme.goldbooster.taskguidecard.TabBubbleManager;
import com.ss.android.ugc.aweme.homepage.land.router.HomePageTouteBundleKey;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS311S0000000_14;
import kotlin.jvm.internal.AFLambdaS323S0000000_25;
import kotlin.jvm.internal.AFLambdaS357S0000000_5;
import kotlin.jvm.internal.ALambdaS909S0100000_25;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public final class FeedTaskCardComponent extends AbsFeedComponent {
    public long j;
    public final Lazy k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f10321m;
    public final Lazy n;

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "FeedTaskCardComponent";
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onDestroyView() {
        super.onDestroyView();
        EventBusWrapper.unregister(this);
    }

    public final void LJJZ() {
        if (TabBubbleManager.LIZ()) {
            C1022180cb7 c1022180cb7 = new C1022180cb7("homepage_novel_lite", "看过的书在这里哦", 5);
            c1022180cb7.LIZJ = 4;
            c1022180cb7.LIZLLL = true;
            C1D5G c1d5g = (C1D5G) this.n.getValue();
            if (c1d5g != null) {
                c1d5g.Cb0(c1022180cb7, new InterfaceC1005100c9Z() { // from class: X.0fq4
                    public final /* synthetic */ String LIZIZ = "homepage_novel_lite";

                    @Override // X.InterfaceC1005100c9Z
                    public final void onDismiss() {
                    }

                    @Override // X.InterfaceC1005100c9Z
                    public final void onShow() {
                        C1146630fpq.LJI();
                    }

                    @Override // X.InterfaceC1005100c9Z
                    public final void LIZ() {
                        String strBa0;
                        C788130Up6 c788130Up6 = C788130Up6.LIZ;
                        FragmentActivity fragmentActivityLJJLIIJ = this.LIZ.LJJLIIJ();
                        c788130Up6.getClass();
                        InterfaceC1146810fq8 interfaceC1146810fq8 = (InterfaceC1146810fq8) C788130Up6.LJFF(InterfaceC1146810fq8.class, fragmentActivityLJJLIIJ);
                        Bundle bundle = new Bundle();
                        if (interfaceC1146810fq8 != null) {
                            strBa0 = interfaceC1146810fq8.ba0(HomePageTouteBundleKey.TabId);
                        } else {
                            strBa0 = null;
                        }
                        bundle.putString(strBa0, this.LIZIZ);
                        bundle.putString("route_cid", "FeedTaskCardComponent_showBubble");
                        if (interfaceC1146810fq8 != null) {
                            interfaceC1146810fq8.z81(bundle, this.LIZ.LJJLIIJ());
                        }
                        C1146630fpq.LJFF();
                    }

                    @Override // X.InterfaceC1005100c9Z
                    public final void onFail(String failMessage) {
                        Intrinsics.checkNotNullParameter(failMessage, "failMessage");
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("bubble show onFail, message:");
                        sb.append(failMessage);
                        ALog.i("FeedTaskCardComponent", StringBuilderCache.release(sb));
                    }
                });
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FeedTaskCardComponent(InterfaceC1659530tB6 feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        this.k = LazyKt__LazyJVMKt.lazy(AFLambdaS323S0000000_25.get$arr$(282));
        this.l = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(604));
        this.f10321m = LazyKt__LazyJVMKt.lazy(AFLambdaS323S0000000_25.get$arr$(281));
        new PTYMessageHandler() { // from class: com.ss.android.ugc.aweme.goldbooster.commontaskcard.FeedTaskCardComponent$ptyMessageHandler$1
            @Override // com.bytedance.pitaya.api.PTYMessageHandler
            public JSONObject onMessage(JSONObject message) {
                Intrinsics.checkNotNullParameter(message, "message");
                try {
                    ALog.i("FeedTaskGuideCardComponent_Pitaya", "doOnPtyMessage is called, UGTaskCardPitayaExperiment is not open.");
                    return null;
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.go.com90.FeedTaskCardComponent$ptyMessageHandler$1", "ome", "java/lang/Throwable", ProfileManager.VERSION);
                    ALog.e("FeedTaskGuideCardComponent_Pitaya", O.C("ptyMessageHandler onMessage error msg = ", th.getMessage()));
                    return null;
                }
            }
        };
        this.n = LazyKt__LazyJVMKt.lazy(AFLambdaS323S0000000_25.get$arr$(280));
    }

    /* JADX WARN: Removed duplicated region for block: B:83:0x0221  */
    @org.greenrobot.eventbus.Subscribe
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onFeedTaskGuideCardInsertEvent(X.C2008107n2 r30) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 711
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.goldbooster.commontaskcard.FeedTaskCardComponent.onFeedTaskGuideCardInsertEvent(X.07n2):void");
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onViewCreated(View view, Bundle bundle) {
        ((LiveData) ((FeedTaskCardModel) this.k.getValue()).LIZ.getValue()).observe(LJJLIIJ(), new C853103Ew(new ALambdaS909S0100000_25(this, 94)));
        if (((Boolean) this.f10321m.getValue()).booleanValue()) {
            C1144030fle.LIZ.initUGTaskCardPitayaTollCallBack(new InterfaceC1140790fgQ() { // from class: X.0fpz
                @Override // X.InterfaceC1140790fgQ
                public final void LIZ(JSONObject message) {
                    Intrinsics.checkNotNullParameter(message, "message");
                    this.LIZ.getClass();
                    ALog.i("FeedTaskGuideCardComponent_Pitaya", "doOnPtyMessage is called, UGTaskCardPitayaExperiment is not open.");
                }
            });
        }
        EventBusWrapper.register(this);
        DowngradeFeedTaskGuideService.LIZ().registerFeedTaskCardScene("novel_more_content", new ALambdaS909S0100000_25(this, 95));
        DowngradeFeedTaskGuideService.LIZ().registerFeedTaskCardScene("novel_multi_book_info", new ALambdaS909S0100000_25(this, 96));
        DowngradeFeedTaskGuideService.LIZ().registerFeedTaskCardScene("novel_book_update_info", new ALambdaS909S0100000_25(this, 97));
        DowngradeFeedTaskGuideService.LIZ().registerFeedTaskCardScene("novel_book_continue_read_info", new ALambdaS909S0100000_25(this, 98));
        DowngradeFeedTaskGuideService.LIZ().registerFeedTaskCardScene("luckycat_tv_live_card", AFLambdaS357S0000000_5.get$arr$(NitaOptAB.OPEN_ALL));
    }
}
