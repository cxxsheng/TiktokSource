package com.ss.android.ugc.aweme.trade.goods.container.view.lynx;

import X.C1906300zb7;
import android.content.Context;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.LynxProp;
import com.lynx.tasm.behavior.ui.UIGroup;
import com.lynx.tasm.behavior.ui.view.AndroidView;
import com.lynx.tasm.event.EventsListener;
import com.lynx.tasm.event.LynxDetailEvent;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONObject;

/* loaded from: classes32.dex */
public final class PoiGoodsDetailScrollForLynx extends UIGroup<AndroidView> {
    public boolean isFirstRegister;
    public String pageSessionId;

    @Override // com.lynx.tasm.behavior.ui.UIGroup, com.lynx.tasm.behavior.ui.LynxUI, com.lynx.tasm.behavior.ui.LynxBaseUI
    public void destroy() {
        super.destroy();
        EventBusWrapper.unregister(this);
    }

    @LynxProp(name = "pagesessionid")
    public final void setSessionid(String sessionId) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        this.pageSessionId = sessionId;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PoiGoodsDetailScrollForLynx(LynxContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onMessageEvent(C1906300zb7 c1906300zb7) {
        Map<String, EventsListener> map;
        JSONObject jSONObject;
        String strOptString;
        if (c1906300zb7 != null && Intrinsics.areEqual(c1906300zb7.LIZ, "dialog_top_event") && (map = this.mEvents) != null && map.containsKey("scrolldistancefromtop") && (jSONObject = c1906300zb7.LIZIZ) != null && (strOptString = jSONObject.optString("trace_session_id")) != null && Intrinsics.areEqual(strOptString, this.pageSessionId)) {
            LynxDetailEvent lynxDetailEvent = new LynxDetailEvent(getSign(), "scrolldistancefromtop");
            lynxDetailEvent.addDetail(MiPushMessage.KEY_CONTENT, c1906300zb7.LIZIZ);
            getLynxContext().getEventEmitter().sendCustomEvent(lynxDetailEvent);
        }
    }

    @Override // com.lynx.tasm.behavior.ui.LynxUI
    public AndroidView createView(Context c, Object obj) {
        Intrinsics.checkNotNullParameter(c, "c");
        AndroidView androidView = new AndroidView(c);
        if (!this.isFirstRegister) {
            EventBusWrapper.register(this);
            this.isFirstRegister = true;
        }
        return androidView;
    }
}
