package com.ss.android.ugc.aweme.feed.widget;

import X.AbstractC925730a5Y;
import X.C1EWD;
import X.C2399611Ipw;
import X.C2399621Ipx;
import X.C915890Zpg;
import X.C916570Zqm;
import X.C920120ZwV;
import X.C925390a50;
import X.InterfaceC916060Zpx;
import X.InterfaceC916960ZrP;
import Y.ACListenerS40S0100000_2;
import Y.AConsumerS106S0100000_19;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.livesdk.experiment.LivePreviewDialogOpt;
import com.bytedance.livesdk.preview.base.PreviewDialogPriority;
import com.bytedance.livesdk.preview.viewmodel.VHPreviewContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.widget.previewtip.PreviewOptimizeRecommendTipHelper;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.live.Live;
import com.ss.android.ugc.aweme.live.utils.AwemeUtilsKt;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS903S0100000_19;
import kotlin.jvm.internal.ALambdaS906S0100000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class LivePreviewTipWidget extends AbstractC925730a5Y implements InterfaceC916960ZrP {
    public Aweme o;
    public View p;
    public TextView q;
    public ViewGroup r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public Disposable f10166t;

    @Override // com.bytedance.livesdk.preview.base.VHWidget, com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d221e;
    }

    @Override // com.bytedance.livesdk.preview.merge.AbsMergeWidget
    public final String getMergeTag() {
        return "LivePreviewTipWidget";
    }

    @Override // X.AbstractC925730a5Y, com.bytedance.livesdk.preview.base.VHWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final int zh() {
        return R.id.o4v;
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes13.dex */
    public static final class CloseAction {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ CloseAction[] $VALUES;
        public static final CloseAction AUTOMATIC;
        public static final CloseAction DEFAULT;
        public static final CloseAction MANUAL;

        public static EnumEntries<CloseAction> getEntries() {
            return $ENTRIES;
        }

        public static CloseAction[] values() {
            return (CloseAction[]) $VALUES.clone();
        }

        static {
            CloseAction closeAction = new CloseAction("AUTOMATIC", 0);
            AUTOMATIC = closeAction;
            CloseAction closeAction2 = new CloseAction("MANUAL", 1);
            MANUAL = closeAction2;
            CloseAction closeAction3 = new CloseAction("DEFAULT", 2);
            DEFAULT = closeAction3;
            CloseAction[] closeActionArr = {closeAction, closeAction2, closeAction3};
            $VALUES = closeActionArr;
            $ENTRIES = EnumEntriesKt.enumEntries(closeActionArr);
        }

        public static CloseAction valueOf(String str) {
            return (CloseAction) Enum.valueOf(CloseAction.class, str);
        }

        public CloseAction(String str, int i) {
        }
    }

    @Override // X.InterfaceC916960ZrP
    public final C916570Zqm Y4() {
        return new C916570Zqm(PreviewDialogPriority.DISLIKE_TIP, CollectionsKt__CollectionsKt.emptyList(), null, null);
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void ti() {
        this.o = null;
        Disposable disposable = this.f10166t;
        if (disposable != null) {
            disposable.dispose();
        }
        this.f10166t = null;
    }

    @Override // X.InterfaceC916960ZrP
    public final void P2() {
        this.s = true;
        ViewGroup viewGroup = this.r;
        if (viewGroup != null) {
            C915890Zpg.LJFF(viewGroup);
        }
        TextView textView = this.q;
        if (textView != null) {
            Lazy lazy = PreviewOptimizeRecommendTipHelper.LIZ;
            textView.setText(PreviewOptimizeRecommendTipHelper.LIZ(this.context));
        }
    }

    @Override // X.InterfaceC916960ZrP
    public final void c0() {
        ViewGroup viewGroup = this.r;
        if (viewGroup != null) {
            C915890Zpg.LIZLLL(viewGroup);
        }
        this.s = false;
        C1EWD.LIZJ(4, "LivePreviewTipWidget", "close tip by manual");
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void Wh() {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        ViewGroup viewGroup;
        super.Wh();
        ViewGroup viewGroup2 = this.containerView;
        TextView textView = null;
        if (viewGroup2 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup2, R.id.o4u);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        this.p = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        ViewGroup viewGroup3 = this.containerView;
        if (viewGroup3 != null) {
            viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup3, R.id.o4v);
        } else {
            viewGroup = null;
        }
        this.r = viewGroup;
        ViewGroup viewGroup4 = this.containerView;
        if (viewGroup4 != null) {
            textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup4, R.id.o4x);
        }
        this.q = textView;
        View view = this.p;
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS40S0100000_2(this, 2168));
        }
        Disposable disposableSubscribe = Eh().il1().onEvent().subscribe(new AConsumerS106S0100000_19((Function1) new ALambdaS906S0100000_22(this, 435), 138));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        autoDispose(disposableSubscribe);
        ViewGroup viewGroup5 = this.r;
        if (viewGroup5 != null) {
            C915890Zpg.LIZLLL(viewGroup5);
        }
        ViewGroup viewGroup6 = this.r;
        if (viewGroup6 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewGroup6, new ACListenerS40S0100000_2(this, 2169));
        }
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void hi() {
        Room roomLIZ;
        super.hi();
        Disposable disposable = this.f10166t;
        if (disposable != null) {
            disposable.dispose();
        }
        Long lValueOf = null;
        this.f10166t = null;
        vi(CloseAction.DEFAULT);
        if (!Eh().l) {
            Lazy lazy = PreviewOptimizeRecommendTipHelper.LIZ;
            VHPreviewContext previewContext = Eh();
            Aweme aweme = this.o;
            if (aweme != null && (roomLIZ = AwemeUtilsKt.LIZ(aweme)) != null) {
                lValueOf = Long.valueOf(roomLIZ.getRoomId());
            }
            Intrinsics.checkNotNullParameter(previewContext, "previewContext");
            if (TextUtils.equals(previewContext.j, "homepage_hot")) {
                long j = previewContext.U;
                long j2 = previewContext.T;
                if (j > 0 && j2 > 0) {
                    long jCurrentTimeMillis = System.currentTimeMillis() - Math.max(j, j2);
                    if (jCurrentTimeMillis > 0 && jCurrentTimeMillis < PageSessionHandleDelay.DEFAULT && lValueOf != null) {
                        long jLongValue = lValueOf.longValue();
                        InterfaceC916060Zpx interfaceC916060Zpx = (InterfaceC916060Zpx) PreviewOptimizeRecommendTipHelper.LIZ.getValue();
                        if (interfaceC916060Zpx != null) {
                            interfaceC916060Zpx.LIZLLL(jLongValue);
                        }
                    }
                }
            }
        }
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void gi() {
        super.gi();
        if (this.s) {
            Lazy lazy = PreviewOptimizeRecommendTipHelper.LIZ;
            InterfaceC916060Zpx interfaceC916060Zpx = (InterfaceC916060Zpx) lazy.getValue();
            if (interfaceC916060Zpx != null && interfaceC916060Zpx.LIZJ()) {
                C1EWD.LIZJ(4, "LivePreviewTipWidget", "show tip");
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                Intrinsics.checkNotNullExpressionValue(eventMapBuilderNewBuilder, "newBuilder(...)");
                ui(eventMapBuilderNewBuilder);
                eventMapBuilderNewBuilder.appendParam("event_page", "live");
                TrackerAttributionWrapper.mobClickHelperOnEventV3("livesdk_function_tip_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.widget.LivePreviewTipWidget", "com.ss.android.ugc.aweme.feed.widget.LivePreviewTipWidget", "logTipShow", "()V", "0");
                InterfaceC916060Zpx interfaceC916060Zpx2 = (InterfaceC916060Zpx) lazy.getValue();
                if (interfaceC916060Zpx2 != null) {
                    interfaceC916060Zpx2.LIZIZ();
                }
                this.f10166t = Observable.just(this).delay(5000L, TimeUnit.MILLISECONDS).subscribeOn(AndroidSchedulers.mainThread()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS106S0100000_19((Function1) new ALambdaS903S0100000_19(this, 465), 138));
                return;
            }
            if (!LivePreviewDialogOpt.LIZ()) {
                ViewGroup viewGroup = this.r;
                if (viewGroup != null) {
                    C915890Zpg.LIZLLL(viewGroup);
                }
                this.s = false;
                return;
            }
            C925390a50.LIZ(this);
        }
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void Sh(int i) {
        super.Sh(i);
        vi(CloseAction.DEFAULT);
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void Qh(Room room) {
        InterfaceC916060Zpx interfaceC916060Zpx;
        Aweme aweme;
        C920120ZwV c920120ZwV;
        VHPreviewContext vHPreviewContextEh = Eh();
        Aweme aweme2 = null;
        if ((vHPreviewContextEh instanceof C920120ZwV) && (c920120ZwV = (C920120ZwV) vHPreviewContextEh) != null) {
            aweme2 = c920120ZwV.x2;
        }
        this.o = aweme2;
        if (!AccountProxyService.userService().isLogin() || !TextUtils.equals(Eh().j, "homepage_hot") || (interfaceC916060Zpx = (InterfaceC916060Zpx) PreviewOptimizeRecommendTipHelper.LIZ.getValue()) == null || !interfaceC916060Zpx.LIZJ() || room == null) {
            return;
        }
        Aweme aweme3 = this.o;
        if ((aweme3 != null && aweme3.getFeedbackStatus() == 3) || ((aweme = this.o) != null && aweme.getFeedbackStatus() == 0)) {
            if (!LivePreviewDialogOpt.LIZ()) {
                this.s = true;
                ViewGroup viewGroup = this.r;
                if (viewGroup != null) {
                    C915890Zpg.LJFF(viewGroup);
                }
                TextView textView = this.q;
                if (textView != null) {
                    textView.setText(PreviewOptimizeRecommendTipHelper.LIZ(this.context));
                    return;
                }
                return;
            }
            C925390a50.LIZJ(this);
        }
    }

    public final EventMapBuilder ui(EventMapBuilder eventMapBuilder) {
        String ownerUserIdString;
        long id;
        String log_pb;
        Room roomLIZ;
        String requestId;
        Room roomLIZ2;
        Room roomLIZ3;
        String str = Eh().j;
        String str2 = "";
        if (str == null) {
            str = "";
        }
        eventMapBuilder.appendParam("enter_from_merge", str);
        eventMapBuilder.appendParam("action_type", "click");
        Aweme aweme = this.o;
        if (aweme == null || (roomLIZ3 = AwemeUtilsKt.LIZ(aweme)) == null || (ownerUserIdString = roomLIZ3.getOwnerUserIdString()) == null) {
            ownerUserIdString = "0";
        }
        eventMapBuilder.appendParam("anchor_id", ownerUserIdString);
        Aweme aweme2 = this.o;
        if (aweme2 != null && (roomLIZ2 = AwemeUtilsKt.LIZ(aweme2)) != null) {
            id = roomLIZ2.getId();
        } else {
            id = 0;
        }
        eventMapBuilder.appendParam("room_id", id);
        Aweme aweme3 = this.o;
        if (aweme3 != null && (requestId = aweme3.getRequestId()) != null) {
            str2 = requestId;
        }
        eventMapBuilder.appendParam("request_id", str2);
        eventMapBuilder.appendParam("enter_method", "live_cell");
        Aweme aweme4 = this.o;
        if (aweme4 != null && (roomLIZ = AwemeUtilsKt.LIZ(aweme4)) != null) {
            log_pb = roomLIZ.getLog_pb();
        } else {
            log_pb = null;
        }
        eventMapBuilder.appendParam("log_pb", log_pb);
        eventMapBuilder.appendParam("tip_function_type", "optimize recommendation");
        return eventMapBuilder;
    }

    public final void vi(CloseAction closeAction) {
        boolean z = true;
        if (this.s) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            Intrinsics.checkNotNullExpressionValue(eventMapBuilderNewBuilder, "newBuilder(...)");
            ui(eventMapBuilderNewBuilder);
            if (closeAction != CloseAction.MANUAL) {
                eventMapBuilderNewBuilder.appendParam("is_automatic", 1);
            } else {
                eventMapBuilderNewBuilder.appendParam("is_automatic", 0);
            }
            TrackerAttributionWrapper.mobClickHelperOnEventV3("livesdk_function_tip_cancel", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.widget.LivePreviewTipWidget", "com.ss.android.ugc.aweme.feed.widget.LivePreviewTipWidget", "logTipClose", "(Lcom/ss/android/ugc/aweme/feed/widget/LivePreviewTipWidget$CloseAction;)V", "0");
        }
        if (!LivePreviewDialogOpt.LIZ()) {
            ViewGroup viewGroup = this.r;
            if (viewGroup != null) {
                C915890Zpg.LIZLLL(viewGroup);
            }
            this.s = false;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("close tip by manual ");
            if (closeAction != CloseAction.MANUAL) {
                z = false;
            }
            sb.append(z);
            C1EWD.LIZJ(4, "LivePreviewTipWidget", StringBuilderCache.release(sb));
            return;
        }
        C925390a50.LIZ(this);
    }

    @Override // X.InterfaceC925810a5g
    public final boolean r2(Room room, VHPreviewContext vHPreviewContext) {
        C2399621Ipx c2399621Ipx = C2399611Ipw.LIZ;
        if (!C2399611Ipw.LIZ.LJIIIIZZ()) {
            return true;
        }
        Boolean liveInitStatus = Live.getLiveInitStatus();
        Intrinsics.checkNotNullExpressionValue(liveInitStatus, "getLiveInitStatus(...)");
        return liveInitStatus.booleanValue();
    }
}
