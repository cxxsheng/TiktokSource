package com.ss.android.ugc.aweme.feed.widget;

import X.C0ZO6;
import X.C0ZVG;
import X.C0ZVU;
import X.C14HE;
import X.C1641306Oa;
import X.C1EWD;
import X.C914630Zne;
import X.C915980Zpp;
import X.C916010Zps;
import X.C916570Zqm;
import X.C916640Zqt;
import X.C916660Zqv;
import X.C916790Zr8;
import X.C916910ZrK;
import X.C920003bv;
import X.C920120ZwV;
import X.C925080a4V;
import X.C925390a50;
import X.InterfaceC1162204Zt;
import X.InterfaceC1616790s4A;
import X.InterfaceC910080ZgJ;
import X.InterfaceC915200ZoZ;
import X.InterfaceC916960ZrP;
import X.InterfaceC921980ZzV;
import X.InterfaceC925600a5L;
import Y.AConsumerS109S0100000_22;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.FeedbackActionConfig;
import com.bytedance.android.live.base.model.feedback.Condition;
import com.bytedance.android.live.base.model.feedback.FeedbackCard;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.feedback.ILiveFeedbackService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.fastgjson.FastJSONObject;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.livesdk.experiment.LivePreviewDialogOpt;
import com.bytedance.livesdk.preview.base.PreviewDialogPriority;
import com.bytedance.livesdk.preview.base.VHWidget;
import com.bytedance.livesdk.preview.enter.EnterRoomManager;
import com.bytedance.livesdk.preview.viewmodel.VHPreviewContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.common.ServiceCache;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.widget.LivePreviewFeedbackWidget;
import com.ss.android.ugc.aweme.live.utils.AwemeUtilsKt;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.GsonProvider;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import io.reactivex.subjects.PublishSubject;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.ALambdaS906S0100000_22;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes16.dex */
public final class LivePreviewFeedbackWidget extends VHWidget implements InterfaceC916960ZrP {
    public boolean C;
    public Aweme o;
    public Room p;
    public C916010Zps r;
    public String s;

    /* renamed from: t, reason: collision with root package name */
    public String f10158t;
    public C1641306Oa u;
    public long v;
    public Disposable w;
    public View x;
    public ViewGroup y;
    public InterfaceC915200ZoZ z;
    public String q = "";
    public final Lazy A = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(847));
    public final C915980Zpp B = new InterfaceC910080ZgJ() { // from class: X.0Zpp
        @Override // X.InterfaceC910080ZgJ
        public final void onClose() {
            this.LIZ.ui(true);
        }

        @Override // X.InterfaceC910080ZgJ
        public final void LIZ() {
            C916010Zps c916010Zps;
            LivePreviewFeedbackWidget livePreviewFeedbackWidget = this.LIZ;
            ViewGroup viewGroup = livePreviewFeedbackWidget.y;
            if (viewGroup != null && (c916010Zps = livePreviewFeedbackWidget.r) != null) {
                c916010Zps.LIZLLL(viewGroup, livePreviewFeedbackWidget.x);
            }
        }

        @Override // X.InterfaceC910080ZgJ
        public final void onLoadSucceed() {
            Integer numValueOf;
            boolean z;
            VHPreviewContext vHPreviewContextEh;
            InterfaceC1162204Zt<Boolean> interfaceC1162204ZtQl1;
            InterfaceC1162304Zu interfaceC1162304Zu;
            C1641306Oa c1641306Oa;
            C922050Zzc unRecyclableData;
            InterfaceC1162304Zu interfaceC1162304Zu2;
            LivePreviewFeedbackWidget livePreviewFeedbackWidget = this.LIZ;
            livePreviewFeedbackWidget.getClass();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("tryShowFeedbackView status: ");
            Aweme aweme = livePreviewFeedbackWidget.o;
            if (aweme != null) {
                numValueOf = Integer.valueOf(aweme.getFeedbackStatus());
            } else {
                numValueOf = null;
            }
            sb.append(numValueOf);
            C1EWD.LIZJ(3, "LiveFeedbackBarWidget", StringBuilderCache.release(sb));
            if (!LivePreviewDialogOpt.LIZ() && (((c1641306Oa = livePreviewFeedbackWidget.u) != null && (interfaceC1162304Zu2 = (InterfaceC1162304Zu) c1641306Oa.b.LIZ(c1641306Oa, C1641306Oa.c[0])) != null && ((Boolean) interfaceC1162304Zu2.getValue()).booleanValue()) || ((unRecyclableData = livePreviewFeedbackWidget.getUnRecyclableData()) != null && Intrinsics.areEqual(unRecyclableData.LJIIL, Boolean.TRUE)))) {
                z = true;
            } else {
                z = false;
            }
            Aweme aweme2 = livePreviewFeedbackWidget.o;
            if (aweme2 != null && aweme2.getFeedbackStatus() == 1) {
                return;
            }
            Aweme aweme3 = livePreviewFeedbackWidget.o;
            if ((aweme3 != null && aweme3.getFeedbackStatus() == 3) || (vHPreviewContextEh = livePreviewFeedbackWidget.Eh()) == null || (interfaceC1162204ZtQl1 = vHPreviewContextEh.ql1()) == null || !interfaceC1162204ZtQl1.getValue().booleanValue() || z || livePreviewFeedbackWidget.y == null) {
                return;
            }
            if (!LivePreviewDialogOpt.LIZ()) {
                if (livePreviewFeedbackWidget.x == null) {
                    return;
                }
                livePreviewFeedbackWidget.P2();
                C1641306Oa c1641306Oa2 = livePreviewFeedbackWidget.u;
                if (c1641306Oa2 != null && (interfaceC1162304Zu = (InterfaceC1162304Zu) c1641306Oa2.b.LIZ(c1641306Oa2, C1641306Oa.c[0])) != null) {
                    interfaceC1162304Zu.setValue(Boolean.TRUE);
                }
                C922050Zzc unRecyclableData2 = livePreviewFeedbackWidget.getUnRecyclableData();
                if (unRecyclableData2 == null) {
                    return;
                }
                unRecyclableData2.LJIIL = Boolean.TRUE;
                return;
            }
            C925390a50.LIZJ(livePreviewFeedbackWidget);
        }

        @Override // X.InterfaceC910080ZgJ
        public final void LIZIZ(String str, boolean z) {
            FeedbackActionConfig feedbackActionConfig;
            Object obj;
            long jLongValue;
            C916010Zps c916010Zps;
            Long l;
            Integer num;
            C0ZVU liveSettingService;
            this.LIZ.ui(true);
            this.LIZ.getClass();
            Lazy lazy = ServiceCache.LIZ;
            InterfaceC925600a5L interfaceC925600a5L = (InterfaceC925600a5L) ServiceCache.LIZIZ(InterfaceC925600a5L.class);
            if (interfaceC925600a5L == null || (liveSettingService = interfaceC925600a5L.getLiveSettingService()) == null || (feedbackActionConfig = (FeedbackActionConfig) liveSettingService.LIZ(new C914630Zne("feedback_positvie_negative_config", new FeedbackActionConfig(), new FeedbackActionConfig(), FeedbackActionConfig.class))) == null) {
                feedbackActionConfig = new FeedbackActionConfig();
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("feedback_card:id = ");
            FeedbackCard feedbackCardWi = this.LIZ.wi();
            Object obj2 = GeckoXAdapter.INVALID_BUCKET_ID;
            if (feedbackCardWi == null || (obj = feedbackCardWi.feedbackId) == null) {
                obj = GeckoXAdapter.INVALID_BUCKET_ID;
            }
            sb.append(obj);
            sb.append(", type=");
            FeedbackCard feedbackCardWi2 = this.LIZ.wi();
            if (feedbackCardWi2 != null && (num = feedbackCardWi2.feedbackType) != null) {
                obj2 = num;
            }
            sb.append(obj2);
            C1EWD.LIZJ(4, "LiveFeedbackBarWidget", StringBuilderCache.release(sb));
            FeedbackCard feedbackCardWi3 = this.LIZ.wi();
            if (feedbackCardWi3 != null && (l = feedbackCardWi3.feedbackId) != null) {
                jLongValue = l.longValue();
            } else {
                jLongValue = -1;
            }
            if (!feedbackActionConfig.isOk(jLongValue)) {
                if (!z && (c916010Zps = this.LIZ.r) != null && c916010Zps.LIZ() == 5) {
                    LivePreviewFeedbackWidget livePreviewFeedbackWidget = this.LIZ;
                    EventBusWrapper.post(new C0LNJ(livePreviewFeedbackWidget.Eh().j, 0, livePreviewFeedbackWidget.o, "draw"));
                }
            } else if (!z) {
                C1EWD.LIZJ(4, "LiveFeedbackBarWidget", "InPositive jump and delete .");
                if (feedbackActionConfig.getEnableDelete()) {
                    LivePreviewFeedbackWidget livePreviewFeedbackWidget2 = this.LIZ;
                    EventBusWrapper.post(new C0LNJ(livePreviewFeedbackWidget2.Eh().j, 0, livePreviewFeedbackWidget2.o, "draw"));
                }
            } else {
                C1EWD.LIZJ(4, "LiveFeedbackBarWidget", "Positive auto enter room.");
                if (feedbackActionConfig.LIZ()) {
                    EnterRoomManager enterRoomManager = this.LIZ.Eh().q;
                    enterRoomManager.getClass();
                    EnterRoomManager.ExecuteManager executeManager = new EnterRoomManager.ExecuteManager(enterRoomManager);
                    final LivePreviewFeedbackWidget livePreviewFeedbackWidget3 = this.LIZ;
                    executeManager.LIZIZ(new InterfaceC921980ZzV() { // from class: X.0Zpo
                        @Override // X.InterfaceC921980ZzV
                        public final String tag() {
                            return "LiveFeedbackBarWidget";
                        }

                        @Override // X.InterfaceC921980ZzV
                        public final void LIZ(Bundle params) {
                            long jLongValue2;
                            Long l2;
                            Intrinsics.checkNotNullParameter(params, "params");
                            List<String> list = C909400ZfD.LIZ;
                            Bundle bundle = new Bundle();
                            FeedbackCard feedbackCardWi4 = livePreviewFeedbackWidget3.wi();
                            if (feedbackCardWi4 != null && (l2 = feedbackCardWi4.feedbackId) != null) {
                                jLongValue2 = l2.longValue();
                            } else {
                                jLongValue2 = -1;
                            }
                            bundle.putString("from_feedback_id", String.valueOf(jLongValue2));
                            C909400ZfD.LIZ(params, bundle);
                        }
                    });
                    executeManager.LIZ(null);
                }
            }
            if (str != null && str.length() > 0) {
                DuxToast.showToast(this.LIZ.context, str, R.drawable.__res_0x7f084332);
            }
        }
    };

    @Override // com.bytedance.livesdk.preview.merge.AbsMergeWidget
    public final String getMergeTag() {
        return "LiveFeedbackBarWidget";
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final View Ih() {
        return this.y;
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void gi() throws JSONException {
        if (this.C) {
            Ci();
        }
        super.gi();
    }

    public final FeedbackCard wi() {
        Room room = this.p;
        if (room != null) {
            return room.mFeedbackCard;
        }
        return null;
    }

    public final ILiveFeedbackService xi() {
        return (ILiveFeedbackService) this.A.getValue();
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final int zh() {
        if (LivePreviewDialogOpt.LIZ()) {
            return R.id.o58;
        }
        return R.id.root_view;
    }

    @Override // X.InterfaceC916960ZrP
    public final C916570Zqm Y4() {
        PreviewDialogPriority previewDialogPriority = PreviewDialogPriority.FEED_BACK_WIDGET;
        List listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new Class[]{C916660Zqv.class, C916640Zqt.class});
        C916790Zr8 c916790Zr8 = C925080a4V.LIZ;
        return new C916570Zqm(previewDialogPriority, listListOf, C925080a4V.LIZIZ, C925080a4V.LIZ);
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void Zh() {
        super.Zh();
        ui(false);
        Disposable disposable = this.w;
        if (disposable != null) {
            disposable.dispose();
        }
        this.C = false;
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void hi() {
        super.hi();
        ui(false);
        Disposable disposable = this.w;
        if (disposable != null) {
            disposable.dispose();
        }
        this.C = false;
    }

    public static boolean vi() {
        C0ZVU liveSettingService;
        Lazy lazy = ServiceCache.LIZ;
        InterfaceC925600a5L interfaceC925600a5L = (InterfaceC925600a5L) ServiceCache.LIZIZ(InterfaceC925600a5L.class);
        if (interfaceC925600a5L != null && (liveSettingService = interfaceC925600a5L.getLiveSettingService()) != null) {
            Boolean bool = Boolean.FALSE;
            Boolean bool2 = (Boolean) liveSettingService.LIZ(new C914630Zne("live_feedback_enable", bool, bool, Boolean.TYPE));
            if (bool2 != null) {
                return bool2.booleanValue();
            }
            return false;
        }
        return false;
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void ti() {
        ui(false);
        this.o = null;
        this.p = null;
        this.q = "";
        this.r = null;
        this.s = null;
        this.f10158t = null;
        this.v = 0L;
        InterfaceC915200ZoZ interfaceC915200ZoZ = this.z;
        if (interfaceC915200ZoZ != null) {
            interfaceC915200ZoZ.destroy();
        }
        this.z = null;
        this.C = false;
    }

    public final String yi() {
        Integer num;
        FeedbackCard feedbackCard;
        Room room = this.p;
        if (room != null && (feedbackCard = room.mFeedbackCard) != null) {
            num = feedbackCard.feedbackType;
        } else {
            num = null;
        }
        if (num == null || num.intValue() == 1) {
            return "single";
        }
        if (num.intValue() == 2) {
            return "whole";
        }
        if (num.intValue() != 4 && num.intValue() != 3) {
            return "single";
        }
        return "multiple";
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void Wh() throws Resources.NotFoundException {
        ViewGroup viewGroup;
        int dimensionPixelSize;
        Object layoutParams;
        InterfaceC1616790s4A<C0ZO6> interfaceC1616790s4ABl1;
        PublishSubject publishSubjectOnEvent;
        Disposable disposableSubscribe;
        Context context;
        Resources resources;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtQl1;
        Observable<Boolean> observableOnValueChanged;
        Disposable disposableSubscribe2;
        EnterRoomManager enterRoomManager;
        super.Wh();
        ViewGroup.MarginLayoutParams marginLayoutParams = null;
        if (LivePreviewDialogOpt.LIZ()) {
            ViewGroup viewGroup2 = this.containerView;
            if (!(viewGroup2 instanceof ViewGroup)) {
                viewGroup2 = null;
            }
            this.y = viewGroup2;
        } else {
            ViewGroup viewGroup3 = this.containerView;
            this.x = viewGroup3;
            if (viewGroup3 != null) {
                viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup3, R.id.o58);
            } else {
                viewGroup = null;
            }
            this.y = viewGroup;
        }
        this.u = (C1641306Oa) Nh(C1641306Oa.class);
        VHPreviewContext vHPreviewContextEh = Eh();
        if (vHPreviewContextEh != null && (enterRoomManager = vHPreviewContextEh.q) != null) {
            enterRoomManager.LIZIZ(new InterfaceC921980ZzV() { // from class: X.0Zpq
                @Override // X.InterfaceC921980ZzV
                public final String tag() {
                    return "LiveFeedbackBarWidget";
                }

                @Override // X.InterfaceC921980ZzV
                public final void LIZ(Bundle params) {
                    Aweme aweme;
                    Intrinsics.checkNotNullParameter(params, "params");
                    LivePreviewFeedbackWidget livePreviewFeedbackWidget = this.LIZ;
                    String str = livePreviewFeedbackWidget.f10158t;
                    if (str != null && (aweme = livePreviewFeedbackWidget.o) != null && aweme.getFeedbackStatus() == 0) {
                        params.putString("live_preview_feedback_data", str);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("enter room with feedBackInfo ");
                        sb.append(str);
                        C1EWD.LIZJ(3, "LiveFeedbackBarWidget", StringBuilderCache.release(sb));
                    }
                    this.LIZ.ui(true);
                    Disposable disposable = this.LIZ.w;
                    if (disposable != null) {
                        disposable.dispose();
                    }
                }
            });
        }
        VHPreviewContext vHPreviewContextEh2 = Eh();
        if (vHPreviewContextEh2 != null && (interfaceC1162204ZtQl1 = vHPreviewContextEh2.ql1()) != null && (observableOnValueChanged = interfaceC1162204ZtQl1.onValueChanged()) != null && (disposableSubscribe2 = observableOnValueChanged.subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS906S0100000_22(this, 416), 157))) != null) {
            autoDispose(disposableSubscribe2);
        }
        int i = C14HE.LJIIL;
        if (!C920003bv.LIZ.LJIIIIZZ && (context = this.context) != null && (resources = context.getResources()) != null) {
            dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.__res_0x7f07072c);
        } else {
            dimensionPixelSize = 0;
        }
        ViewGroup viewGroup4 = this.y;
        if (viewGroup4 != null) {
            layoutParams = viewGroup4.getLayoutParams();
        } else {
            layoutParams = null;
        }
        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
            marginLayoutParams.bottomMargin = dimensionPixelSize;
        }
        ViewGroup viewGroup5 = this.y;
        if (viewGroup5 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewGroup5, marginLayoutParams);
        }
        C0ZVG c0zvg = (C0ZVG) Nh(C0ZVG.class);
        if (c0zvg != null && (interfaceC1616790s4ABl1 = c0zvg.bl1()) != null && (publishSubjectOnEvent = interfaceC1616790s4ABl1.onEvent()) != null && (disposableSubscribe = publishSubjectOnEvent.subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS906S0100000_22(this, 417), 157))) != null) {
            autoDispose(disposableSubscribe);
        }
    }

    @Override // X.InterfaceC916960ZrP
    public final void c0() {
        String str;
        String ownerUserIdString;
        long id;
        String requestId;
        long jLongValue;
        int awemePosition;
        String logInfo;
        FeedbackCard feedbackCard;
        Integer num;
        Long l;
        Room roomLIZ;
        Room roomLIZ2;
        if (this.v > 0) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            VHPreviewContext vHPreviewContextEh = Eh();
            String str2 = "";
            if (vHPreviewContextEh == null || (str = vHPreviewContextEh.j) == null) {
                str = "";
            }
            eventMapBuilderNewBuilder.appendParam("enter_from_merge", str);
            eventMapBuilderNewBuilder.appendParam("action_type", "click");
            Aweme aweme = this.o;
            if (aweme == null || (roomLIZ2 = AwemeUtilsKt.LIZ(aweme)) == null || (ownerUserIdString = roomLIZ2.getOwnerUserIdString()) == null) {
                ownerUserIdString = "0";
            }
            eventMapBuilderNewBuilder.appendParam("anchor_id", ownerUserIdString);
            Aweme aweme2 = this.o;
            if (aweme2 != null && (roomLIZ = AwemeUtilsKt.LIZ(aweme2)) != null) {
                id = roomLIZ.getId();
            } else {
                id = 0;
            }
            eventMapBuilderNewBuilder.appendParam("room_id", id);
            Aweme aweme3 = this.o;
            if (aweme3 == null || (requestId = aweme3.getRequestId()) == null) {
                requestId = "";
            }
            eventMapBuilderNewBuilder.appendParam("request_id", requestId);
            eventMapBuilderNewBuilder.appendParam("enter_method", "live_cell");
            FeedbackCard feedbackCardWi = wi();
            if (feedbackCardWi != null && (l = feedbackCardWi.feedbackId) != null) {
                jLongValue = l.longValue();
            } else {
                jLongValue = 0;
            }
            eventMapBuilderNewBuilder.appendParam("feedback_id", jLongValue);
            eventMapBuilderNewBuilder.appendParam("duration", System.currentTimeMillis() - this.v);
            Aweme aweme4 = this.o;
            if (aweme4 != null) {
                awemePosition = aweme4.getAwemePosition();
            } else {
                awemePosition = -1;
            }
            eventMapBuilderNewBuilder.appendParam("draw_order", awemePosition);
            eventMapBuilderNewBuilder.appendParam("flow_type", this.q);
            FeedbackCard feedbackCardWi2 = wi();
            if (feedbackCardWi2 == null || (logInfo = feedbackCardWi2.getLogInfo()) == null) {
                logInfo = "";
            }
            eventMapBuilderNewBuilder.appendParam("question_text", logInfo);
            eventMapBuilderNewBuilder.appendParam("question_type", yi());
            Room room = this.p;
            if (room != null && (feedbackCard = room.mFeedbackCard) != null && (num = feedbackCard.feedbackType) != null) {
                str2 = num.intValue() == 5 ? "bottom_bar" : "live_banner_horizontal";
            }
            eventMapBuilderNewBuilder.appendParam("card_type", str2);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("livesdk_live_feedback_card_duration", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.widget.LivePreviewFeedbackWidget", "com.ss.android.ugc.aweme.feed.widget.LivePreviewFeedbackWidget", "logFeedbackDuration", "()V", "0");
        }
        this.v = 0L;
        C916010Zps c916010Zps = this.r;
        if (c916010Zps != null) {
            c916010Zps.LIZIZ(this.y, this.x);
        }
    }

    public final void zi() throws JSONException {
        boolean z;
        Integer num;
        Integer num2;
        FeedbackCard feedbackCard;
        Long lValueOf;
        Room room = this.p;
        C916010Zps c916010Zps = null;
        if (room != null && (feedbackCard = room.mFeedbackCard) != null) {
            try {
                this.s = GsonProvider.CC.get().getGson().toJson(feedbackCard);
                JSONObject jSONObjectAnyToJSONObject = FastJSONObject.anyToJSONObject(GsonProvider.CC.get().getGson(), this.p);
                JSONObject jSONObject = new JSONObject(this.s);
                jSONObject.put("feedback_type", feedbackCard.inflowFeedbackType);
                Room room2 = this.p;
                if (room2 != null) {
                    lValueOf = Long.valueOf(room2.getId());
                } else {
                    lValueOf = null;
                }
                jSONObject.put("room_id", lValueOf);
                jSONObject.put("room_data", jSONObjectAnyToJSONObject);
                this.f10158t = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.w.liv695", "infeecon", "java/lang/Exception", ProfileManager.VERSION);
                C1EWD.LIZJ(3, "LiveFeedbackBarWidget", "parse feedbackInfo error");
            }
        }
        StringBuilder sb = new StringBuilder("room: ");
        boolean z2 = false;
        if (this.p == null) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        sb.append(" --- feedbackcard: ");
        if (wi() == null) {
            z2 = true;
        }
        sb.append(z2);
        sb.append(" --- cardType: ");
        FeedbackCard feedbackCardWi = wi();
        if (feedbackCardWi != null) {
            num = feedbackCardWi.feedbackType;
        } else {
            num = null;
        }
        sb.append(num);
        C1EWD.LIZJ(3, "LiveFeedbackBarWidget", sb.toString());
        FeedbackCard feedbackCardWi2 = wi();
        if (feedbackCardWi2 != null && (num2 = feedbackCardWi2.feedbackType) != null) {
            if (num2.intValue() == 6) {
                c916010Zps = new C916010Zps(this.y);
            } else if (ABManager.getInstance().getBooleanValue(true, "live_preview_feedback_opt_combo", 31744, true)) {
                final ViewGroup viewGroup = this.y;
                c916010Zps = new C916010Zps(viewGroup) { // from class: X.0Zpr
                    @Override // X.C916010Zps, X.InterfaceC916050Zpw
                    public final int LIZ() {
                        return 5;
                    }
                };
            }
        }
        this.r = c916010Zps;
    }

    /* JADX WARN: Removed duplicated region for block: B:66:0x013a  */
    @Override // X.InterfaceC916960ZrP
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void P2() {
        /*
            Method dump skipped, instructions count: 327
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.widget.LivePreviewFeedbackWidget.P2():void");
    }

    public final void Ci() throws JSONException {
        boolean z;
        int feedbackStatus;
        long feedbackShowTime;
        long jLongValue;
        long j;
        Long lValueOf;
        Room roomLIZ;
        Room roomLIZ2;
        Long lValueOf2;
        Long l;
        Room roomLIZ3;
        Room roomLIZ4;
        Condition condition;
        C0ZVU liveSettingService;
        Long l2;
        ILiveFeedbackService iLiveFeedbackServiceXi;
        FeedbackCard cacheInnerFeedbackCard;
        Integer num;
        ILiveFeedbackService iLiveFeedbackServiceXi2 = xi();
        if (iLiveFeedbackServiceXi2 != null && iLiveFeedbackServiceXi2.enableFeedbackCardPay()) {
            z = true;
        } else {
            z = false;
        }
        Integer num2 = null;
        lValueOf = null;
        Long lValueOf3 = null;
        lValueOf = null;
        Long lValueOf4 = null;
        if (z && (iLiveFeedbackServiceXi = xi()) != null && iLiveFeedbackServiceXi.isFeedbackCardCanShowInPreview()) {
            ILiveFeedbackService iLiveFeedbackServiceXi3 = xi();
            if (iLiveFeedbackServiceXi3 != null) {
                cacheInnerFeedbackCard = iLiveFeedbackServiceXi3.getCacheInnerFeedbackCard();
                if (cacheInnerFeedbackCard != null) {
                    Room room = this.p;
                    if (room != null) {
                        room.mFeedbackCard = cacheInnerFeedbackCard;
                    }
                    FeedbackCard feedbackCardWi = wi();
                    if (feedbackCardWi != null) {
                        FeedbackCard feedbackCardWi2 = wi();
                        if (feedbackCardWi2 != null) {
                            num = feedbackCardWi2.inflowFeedbackType;
                        } else {
                            num = null;
                        }
                        feedbackCardWi.feedbackType = num;
                    }
                }
            } else {
                cacheInnerFeedbackCard = null;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("use inflow data: ");
            sb.append(cacheInnerFeedbackCard);
            C1EWD.LIZJ(3, "LiveFeedbackBarWidget", StringBuilderCache.release(sb));
            zi();
            Aweme aweme = this.o;
            if (aweme != null) {
                aweme.setFeedbackStatus(0);
            }
            ILiveFeedbackService iLiveFeedbackServiceXi4 = xi();
            if (iLiveFeedbackServiceXi4 != null) {
                iLiveFeedbackServiceXi4.resetFeedbackCardCanShowInPreview();
            }
        }
        if (this.r != null && vi()) {
            Aweme aweme2 = this.o;
            if (aweme2 != null) {
                feedbackStatus = aweme2.getFeedbackStatus();
            } else {
                feedbackStatus = -1;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("handleFeedbackInfo feedbackInfo: ");
            sb2.append(this.s);
            sb2.append(" feedbackStatus: ");
            sb2.append(feedbackStatus);
            C1EWD.LIZJ(3, "LiveFeedbackBarWidget", StringBuilderCache.release(sb2));
            if (feedbackStatus != 0) {
                if (feedbackStatus == 2) {
                    Ai(this.q);
                    return;
                }
                return;
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            ILiveFeedbackService iLiveFeedbackServiceXi5 = xi();
            if (iLiveFeedbackServiceXi5 != null) {
                feedbackShowTime = iLiveFeedbackServiceXi5.getFeedbackShowTime();
            } else {
                feedbackShowTime = 0;
            }
            long j2 = jCurrentTimeMillis - feedbackShowTime;
            Lazy lazy = ServiceCache.LIZ;
            InterfaceC925600a5L interfaceC925600a5L = (InterfaceC925600a5L) ServiceCache.LIZIZ(InterfaceC925600a5L.class);
            if (interfaceC925600a5L != null && (liveSettingService = interfaceC925600a5L.getLiveSettingService()) != null && (l2 = (Long) liveSettingService.LIZ(new C914630Zne("feedback_show_interval_length", 3600L, 3600L, Long.TYPE))) != null) {
                jLongValue = l2.longValue();
            } else {
                jLongValue = 3600000;
            }
            if (j2 < jLongValue) {
                return;
            }
            C916910ZrK c916910ZrK = (C916910ZrK) Nh(C916910ZrK.class);
            if (c916910ZrK != null && c916910ZrK.e) {
                return;
            }
            FeedbackCard feedbackCardWi3 = wi();
            if (feedbackCardWi3 != null && (condition = feedbackCardWi3.condition) != null) {
                j = condition.previewTime;
            } else {
                j = 0;
            }
            ILiveFeedbackService iLiveFeedbackServiceXi6 = xi();
            if (iLiveFeedbackServiceXi6 != null) {
                Aweme aweme3 = this.o;
                if (aweme3 != null && (roomLIZ4 = AwemeUtilsKt.LIZ(aweme3)) != null) {
                    lValueOf2 = Long.valueOf(roomLIZ4.getId());
                } else {
                    lValueOf2 = null;
                }
                FeedbackCard feedbackCardWi4 = wi();
                if (feedbackCardWi4 != null) {
                    l = feedbackCardWi4.feedbackId;
                } else {
                    l = null;
                }
                if (iLiveFeedbackServiceXi6.hitPreviewRoomShowCache(lValueOf2, l)) {
                    C925390a50.LIZIZ(this, false);
                    Aweme aweme4 = this.o;
                    if (aweme4 != null) {
                        aweme4.setFeedbackStatus(3);
                    }
                    ILiveFeedbackService iLiveFeedbackServiceXi7 = xi();
                    if (iLiveFeedbackServiceXi7 != null) {
                        Aweme aweme5 = this.o;
                        if (aweme5 != null && (roomLIZ3 = AwemeUtilsKt.LIZ(aweme5)) != null) {
                            lValueOf3 = Long.valueOf(roomLIZ3.getId());
                        }
                        iLiveFeedbackServiceXi7.clearPreviewRoomShowCache(lValueOf3);
                    }
                    C1EWD.LIZJ(3, "LiveFeedbackBarWidget", "tryLoadFeedback show in room");
                    return;
                }
            }
            ILiveFeedbackService iLiveFeedbackServiceXi8 = xi();
            if (iLiveFeedbackServiceXi8 != null) {
                Aweme aweme6 = this.o;
                if (aweme6 != null && (roomLIZ2 = AwemeUtilsKt.LIZ(aweme6)) != null) {
                    lValueOf = Long.valueOf(roomLIZ2.getId());
                } else {
                    lValueOf = null;
                }
                if (iLiveFeedbackServiceXi8.roomEnableFeedbackView(lValueOf)) {
                    C925390a50.LIZIZ(this, true);
                    ILiveFeedbackService iLiveFeedbackServiceXi9 = xi();
                    if (iLiveFeedbackServiceXi9 != null) {
                        Aweme aweme7 = this.o;
                        if (aweme7 != null && (roomLIZ = AwemeUtilsKt.LIZ(aweme7)) != null) {
                            lValueOf4 = Long.valueOf(roomLIZ.getId());
                        }
                        iLiveFeedbackServiceXi9.clearRoomFeedbackInfo(lValueOf4);
                    }
                    Ai("outflow_back");
                    C1EWD.LIZJ(3, "LiveFeedbackBarWidget", "tryLoadFeedback from room");
                    return;
                }
            }
            if (j <= 0) {
                return;
            }
            C925390a50.LIZIZ(this, true);
            Disposable disposable = this.w;
            if (disposable != null) {
                disposable.dispose();
            }
            this.w = Observable.just(this).delay(j, TimeUnit.SECONDS).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS906S0100000_22(this, 418), 157));
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("tryLoadFeedback from preview delay ");
            sb3.append(j);
            C1EWD.LIZJ(3, "LiveFeedbackBarWidget", StringBuilderCache.release(sb3));
            return;
        }
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("feedbackType error feedbackType: ");
        FeedbackCard feedbackCardWi5 = wi();
        if (feedbackCardWi5 != null) {
            num2 = feedbackCardWi5.feedbackType;
        }
        sb4.append(num2);
        sb4.append(" enableFeedback: ");
        sb4.append(vi());
        C1EWD.LIZJ(3, "LiveFeedbackBarWidgetError", StringBuilderCache.release(sb4));
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void Qh(Room room) throws JSONException {
        C920120ZwV c920120ZwV;
        if (!vi()) {
            return;
        }
        VHPreviewContext vHPreviewContextEh = Eh();
        Aweme aweme = null;
        if ((vHPreviewContextEh instanceof C920120ZwV) && (c920120ZwV = (C920120ZwV) vHPreviewContextEh) != null) {
            aweme = c920120ZwV.x2;
        }
        this.o = aweme;
        this.p = room;
        zi();
        ViewGroup viewGroup = this.y;
        if (viewGroup != null) {
            viewGroup.setVisibility(4);
        }
    }

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final void onConfigurationChanged(Configuration newConfig) {
        ViewGroup viewGroup;
        ViewTreeObserver viewTreeObserver;
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        Aweme aweme = this.o;
        if (aweme != null && aweme.getFeedbackStatus() == 1 && (viewGroup = this.containerView) != null && (viewTreeObserver = viewGroup.getViewTreeObserver()) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(viewTreeObserver, new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.0ZpA
                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                public final void onGlobalLayout() {
                    InterfaceC915200ZoZ interfaceC915200ZoZ;
                    ViewTreeObserver viewTreeObserver2;
                    ViewGroup viewGroup2 = this.a.containerView;
                    if (viewGroup2 != null && (viewTreeObserver2 = viewGroup2.getViewTreeObserver()) != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(viewTreeObserver2, this);
                    }
                    LivePreviewFeedbackWidget livePreviewFeedbackWidget = this.a;
                    ViewGroup viewGroup3 = livePreviewFeedbackWidget.containerView;
                    if (viewGroup3 != null && (interfaceC915200ZoZ = livePreviewFeedbackWidget.z) != null) {
                        viewGroup3.getWidth();
                        viewGroup3.getHeight();
                        interfaceC915200ZoZ.LIZ();
                    }
                }
            });
        }
    }

    public final void ui(boolean z) {
        Integer numValueOf;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("dismissFeedbackView status: ");
        Aweme aweme = this.o;
        if (aweme != null) {
            numValueOf = Integer.valueOf(aweme.getFeedbackStatus());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        int i = 3;
        C1EWD.LIZJ(3, "LiveFeedbackBarWidget", StringBuilderCache.release(sb));
        Aweme aweme2 = this.o;
        if (aweme2 != null && aweme2.getFeedbackStatus() == 1 && this.r != null && this.y != null) {
            if (!z) {
                i = 2;
            }
            Aweme aweme3 = this.o;
            if (aweme3 != null) {
                aweme3.setFeedbackStatus(i);
            }
            C925390a50.LIZ(this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:81:0x015a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void Ai(java.lang.String r9) {
        /*
            Method dump skipped, instructions count: 348
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.widget.LivePreviewFeedbackWidget.Ai(java.lang.String):void");
    }
}
