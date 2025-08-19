package com.ss.android.ugc.aweme.feed.quick.uimodule;

import X.C16DV;
import X.C21577819Px;
import Y.ACListenerS32S0200000_19;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.commerce.base.json.JsonUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.constants.BottomBarName;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.util.AsyncQuery;
import com.ss.android.ugc.aweme.lego.Lego;
import com.ss.android.ugc.aweme.legoImp.inflate.X2CBaseInflate;
import com.ss.android.ugc.aweme.legoImp.inflate.X2CItemFeed;
import com.ss.ugc.aweme.RelevantLive;
import kotlin.jvm.internal.ALambdaS52S1000000_1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes13.dex */
public final class FeedBottomRelevantLiveModule extends FeedBottomBaseModule {
    public Context d;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "FeedBottomRelevantLiveModule";
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.FeedBottomBaseModule, com.ss.android.ugc.aweme.feed.quick.uimodule.entry.FeedEntryModule
    public final DisplayStatus LJIL() {
        return DisplayStatus.GUEST_STATE;
    }

    public FeedBottomRelevantLiveModule() {
        super((Object) null);
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.FeedBottomBaseModule, com.ss.android.ugc.aweme.feed.quick.uimodule.entry.FeedEntryModule
    public final String LJJII() {
        return BottomBarName.MANY_PEOPLE_LIVE.getNameValue();
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return new FeedKtAsyncPresenter() { // from class: X.0Vz5
            @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
            public final void LJJJJJL(QModel qModel) {
                this.g = LJJIZ().getAweme();
            }

            @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
            public final void LJJJIL(View view, QModel qModel) {
                RelevantLive relevantLive;
                String str;
                String aid;
                RelevantLive relevantLive2;
                String str2;
                JSONObject jsonObject;
                JSONObject jSONObjectOptJSONObject;
                String strOptString;
                RelevantLive relevantLive3;
                String str3;
                JSONObject jsonObject2;
                JSONObject jSONObjectOptJSONObject2;
                RelevantLive relevantLive4;
                RelevantLive relevantLive5;
                String str4;
                JSONObject jsonObject3;
                JSONObject jSONObjectOptJSONObject3;
                String strOptString2;
                Intrinsics.checkNotNullParameter(view, "view");
                Aweme awemeLJJIJLIJ = LJJIJLIJ();
                Long lValueOf = null;
                if (awemeLJJIJLIJ != null) {
                    relevantLive = awemeLJJIJLIJ.relevantLive;
                } else {
                    relevantLive = null;
                }
                AsyncQuery asyncQueryLJIIJ = getQuery().LJIIJ(R.id.title);
                if (relevantLive == null || (str = relevantLive.title) == null) {
                    str = "";
                }
                asyncQueryLJIIJ.LJJIII(str);
                try {
                    Aweme awemeLJJIJLIJ2 = LJJIJLIJ();
                    if (awemeLJJIJLIJ2 != null && (relevantLive5 = awemeLJJIJLIJ2.relevantLive) != null && (str4 = relevantLive5.extra) != null && (jsonObject3 = JsonUtilKt.toJsonObject(str4)) != null && (jSONObjectOptJSONObject3 = jsonObject3.optJSONObject("bottom_bar_params")) != null && (strOptString2 = jSONObjectOptJSONObject3.optString("icon")) != null) {
                        getQuery().LJIL(R.id._4vk_res_0x7f0ac80f, new ALambdaS52S1000000_1(strOptString2, 10));
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.q.pre.fee72", "oasbi", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("enter_from_merge", "homepage_hot");
                eventMapBuilderNewBuilder.appendParam("enter_method", "video_bar");
                Aweme awemeLJJIJLIJ3 = LJJIJLIJ();
                if (awemeLJJIJLIJ3 != null) {
                    aid = awemeLJJIJLIJ3.getAid();
                } else {
                    aid = null;
                }
                eventMapBuilderNewBuilder.appendParam("video_id", aid);
                Aweme awemeLJJIJLIJ4 = LJJIJLIJ();
                if (awemeLJJIJLIJ4 != null && (relevantLive4 = awemeLJJIJLIJ4.relevantLive) != null) {
                    lValueOf = Long.valueOf(relevantLive4.videoRelevantCategory);
                }
                eventMapBuilderNewBuilder.appendParam("video_live_label", lValueOf);
                try {
                    Aweme awemeLJJIJLIJ5 = LJJIJLIJ();
                    if (awemeLJJIJLIJ5 != null && (relevantLive3 = awemeLJJIJLIJ5.relevantLive) != null && (str3 = relevantLive3.extra) != null && (jsonObject2 = JsonUtilKt.toJsonObject(str3)) != null && (jSONObjectOptJSONObject2 = jsonObject2.optJSONObject("inroom_params")) != null) {
                        long jOptLong = jSONObjectOptJSONObject2.optLong("linkmic_ktv_song_id");
                        if (jOptLong != 0) {
                            eventMapBuilderNewBuilder.appendParam("song_id", jOptLong);
                        }
                    }
                    Aweme awemeLJJIJLIJ6 = LJJIJLIJ();
                    if (awemeLJJIJLIJ6 != null && (relevantLive2 = awemeLJJIJLIJ6.relevantLive) != null && (str2 = relevantLive2.extra) != null && (jsonObject = JsonUtilKt.toJsonObject(str2)) != null && (jSONObjectOptJSONObject = jsonObject.optJSONObject("inroom_params")) != null && (strOptString = jSONObjectOptJSONObject.optString("linkmic_ktv_song_name")) != null && strOptString.length() > 0) {
                        eventMapBuilderNewBuilder.appendParam("song_name", strOptString);
                    }
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.f.q.pre.fee72", "lsent", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                }
                TrackerAttributionWrapper.mobClickHelperOnEventV3("livesdk_video_bottom_bar_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomRelevantLivePresenter", "com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomRelevantLivePresenter", "logShowEntrance", "()V", "0");
                getQuery().LJFF(new ACListenerS32S0200000_19(view, this, 28));
            }
        };
    }

    @Override // X.InterfaceC792730UwW
    public final int priority() {
        C21577819Px.LIZ.getClass();
        return C21577819Px.LJIIIZ;
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.FeedBottomBaseModule, com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final void init(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = context;
        this.d = context;
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.FeedBottomBaseModule, com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        View view = ((X2CBaseInflate) Lego.INSTANCE.getInflate(X2CItemFeed.class)).getView(context, R.layout.__res_0x7f0d08eb);
        Intrinsics.checkNotNullExpressionValue(view, "getView(...)");
        return view;
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.FeedBottomBaseModule
    public final int LJJIJIIJIL(Aweme aweme, VideoItemParams params, String eventType) {
        RelevantLive relevantLive;
        String str;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(params, "params");
        C16DV c16dv = C16DV.LIZ;
        Context context = this.d;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        c16dv.getClass();
        Intrinsics.checkNotNullParameter(context, "context");
        if (Intrinsics.areEqual(eventType, "homepage_hot") && (relevantLive = aweme.relevantLive) != null && (str = relevantLive.title) != null && str.length() > 0) {
            return 0;
        }
        return 8;
    }
}
