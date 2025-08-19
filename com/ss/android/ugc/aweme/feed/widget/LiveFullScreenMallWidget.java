package com.ss.android.ugc.aweme.feed.widget;

import X.AbstractC925730a5Y;
import X.C920120ZwV;
import X.InterfaceC921980ZzV;
import Y.AConsumerS109S0100000_22;
import android.os.Bundle;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.livesdk.preview.viewmodel.VHPreviewContext;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.feed.adapter.VideoViewHolderProducerParams;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.BaseFeedPageParams;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.widget.LiveFullScreenMallWidget;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS906S0100000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class LiveFullScreenMallWidget extends AbstractC925730a5Y {
    public Aweme o;

    @Override // com.bytedance.livesdk.preview.merge.AbsMergeWidget
    public final String getMergeTag() {
        return "LiveFullScreenMallWidget";
    }

    @Override // X.AbstractC925730a5Y, com.bytedance.livesdk.preview.base.VHWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void ti() {
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void Wh() {
        super.Wh();
        Eh().cl1().onEvent().subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS906S0100000_22(this, 380), 150));
        Eh().q.LIZIZ(new InterfaceC921980ZzV() { // from class: X.0ZxW
            @Override // X.InterfaceC921980ZzV
            public final String tag() {
                return "LiveFullScreenMallWidget";
            }

            @Override // X.InterfaceC921980ZzV
            public final void LIZ(Bundle params) {
                C920120ZwV c920120ZwV;
                VideoViewHolderProducerParams videoViewHolderProducerParams;
                BaseFeedPageParams baseFeedPageParams;
                FeedParam feedParamLJ;
                Intrinsics.checkNotNullParameter(params, "params");
                LiveFullScreenMallWidget liveFullScreenMallWidget = this.LIZ;
                Aweme aweme = liveFullScreenMallWidget.o;
                if (aweme == null) {
                    return;
                }
                VHPreviewContext vHPreviewContextEh = liveFullScreenMallWidget.Eh();
                String str = null;
                if ((vHPreviewContextEh instanceof C920120ZwV) && (c920120ZwV = (C920120ZwV) vHPreviewContextEh) != null && (videoViewHolderProducerParams = c920120ZwV.u2) != null && (baseFeedPageParams = videoViewHolderProducerParams.LJI) != null && (feedParamLJ = baseFeedPageParams.LJ()) != null) {
                    C920760ZxX simplePromotionFromAweme = C1027220cjF.LIZIZ().getSimplePromotionFromAweme(aweme);
                    Bundle bundle = params.getBundle("live.intent.extra.ENTER_LIVE_EXTRA");
                    if (bundle == null) {
                        bundle = new Bundle();
                    }
                    String string = bundle.getString("ecom_live_params");
                    if (string == null || string.length() == 0) {
                        JsonObject jsonObject = new JsonObject();
                        JsonObject jsonObject2 = new JsonObject();
                        jsonObject2.addProperty("ecom_scene_id", C1027220cjF.LIZIZ().getFullScreenMallSceneId());
                        jsonObject.add("multi_room_data", jsonObject2);
                        JsonObject jsonObject3 = new JsonObject();
                        jsonObject3.addProperty("previous_page", feedParamLJ.getPreviousPage());
                        jsonObject.add("pass_through_log_data", jsonObject3);
                        String string2 = jsonObject.toString();
                        Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                        bundle.putString("ecom_live_params", string2);
                    }
                    params.putBundle("live.intent.extra.ENTER_LIVE_EXTRA", bundle);
                    try {
                        List<String> list = C909400ZfD.LIZ;
                        C909400ZfD.LIZJ(params, new Pair("EVENT_ORIGIN_FEATURE", "TEMAI"));
                        C909400ZfD.LIZJ(params, new Pair("page_name", feedParamLJ.getEcPageName()));
                        if (simplePromotionFromAweme != null) {
                            str = simplePromotionFromAweme.LIZ;
                        }
                        C909400ZfD.LIZJ(params, new Pair("product_id", str));
                        C909400ZfD.LIZJ(params, new Pair("recommend_info", aweme.recommendInfo));
                        C909400ZfD.LIZJ(params, new Pair("previous_page", feedParamLJ.getPreviousPage()));
                        C909400ZfD.LIZJ(params, new Pair("order", String.valueOf(this.LIZ.Eh().n)));
                        C909400ZfD.LIZJ(params, new Pair("request_id", aweme.getRequestId()));
                        JsonObject jsonObject4 = new JsonObject();
                        jsonObject4.addProperty("previous_page", feedParamLJ.getPreviousPage());
                        C909400ZfD.LIZJ(params, new Pair("pass_through_log_data", jsonObject4.toString()));
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.w.LiveFullScreenMallWidget$onLoad$2", "prp", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            }
        });
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void Qh(Room room) {
        C920120ZwV c920120ZwV;
        VHPreviewContext vHPreviewContextEh = Eh();
        Aweme aweme = null;
        if ((vHPreviewContextEh instanceof C920120ZwV) && (c920120ZwV = (C920120ZwV) vHPreviewContextEh) != null) {
            aweme = c920120ZwV.x2;
        }
        this.o = aweme;
    }

    @Override // X.InterfaceC925810a5g
    public final boolean r2(Room room, VHPreviewContext vHPreviewContext) {
        if (vHPreviewContext == null) {
            return false;
        }
        return Intrinsics.areEqual(vHPreviewContext.j, "xtab_homepage_allpage_single");
    }
}
