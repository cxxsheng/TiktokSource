package com.ss.android.ugc.aweme.xtab.skylight;

import X.AbstractC922680a0d;
import X.AbstractViewOnAttachStateChangeListenerC940390aTC;
import X.C0XNL;
import X.C1EWD;
import X.C2249061Cth;
import X.C620150ODy;
import X.C923160a1P;
import X.C940470aTK;
import Y.AConsumerS109S0100000_22;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.Appointment;
import com.bytedance.android.live.base.model.feed.FeedItem;
import com.bytedance.android.livesdkapi.browse.LiveSubscriberJsEvent;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodeExtraInfo;
import com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodeMod;
import com.bytedance.android.livesdkapi.depend.model.live.pay.PaidLiveData;
import com.bytedance.android.livesdkapi.depend.model.live.pay.TicketData;
import com.bytedance.android.livesdkapi.depend.model.live.pay.main.IMainPaidLiveData;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.live.ILiveOuterService;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS380S0000000_22;
import kotlin.jvm.internal.ALambdaS113S1300000_22;
import kotlin.jvm.internal.ALambdaS495S0200000_22;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes16.dex */
public final class LiveAnnouncementXtabViewHolder extends AbstractViewOnAttachStateChangeListenerC940390aTC {
    public final ArrayList<FeedItem> d;
    public final RemoteImageView e;
    public final TextView f;
    public final TextView g;
    public final TextView h;
    public final LiveXTabSkyLightAppointmentService i;
    public FeedItem j;
    public CompositeDisposable k;

    @Override // X.AbstractViewOnAttachStateChangeListenerC940390aTC
    public final void k2() {
    }

    @Override // X.AbstractViewOnAttachStateChangeListenerC940390aTC
    public final void l2() {
    }

    @Override // X.AbstractViewOnAttachStateChangeListenerC940390aTC
    public final void m2() {
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
    }

    @Override // X.AbstractViewOnAttachStateChangeListenerC940390aTC
    public final void onViewRecycled() {
    }

    @Override // X.AbstractViewOnAttachStateChangeListenerC940390aTC
    public final void i2() {
        FeedItem feedItem = this.j;
        if (feedItem != null) {
            u2(feedItem);
        }
    }

    @Override // X.AbstractViewOnAttachStateChangeListenerC940390aTC
    public final void j2() {
        if (this.j != null) {
            CompositeDisposable compositeDisposable = this.k;
            if (compositeDisposable != null) {
                compositeDisposable.dispose();
            }
            this.k = null;
        }
    }

    public static boolean w2(FeedItem feedItem) {
        PaidLiveData paidLiveData = feedItem.paidLiveCard;
        if (paidLiveData == null || paidLiveData.viewRight != 0) {
            return false;
        }
        return true;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        CompositeDisposable compositeDisposable = this.i.LIZLLL;
        if (compositeDisposable != null) {
            compositeDisposable.dispose();
        }
    }

    public static boolean r2(FeedItem feedItem) {
        Room room;
        EpisodeExtraInfo episodeExtraInfo;
        EpisodeMod episodeMod;
        Room room2 = feedItem.getRoom();
        if (room2 != null && room2.isMergeVSRoom() && (room = feedItem.getRoom()) != null && (episodeExtraInfo = room.episodeExtra) != null && (episodeMod = episodeExtraInfo.mod) != null && episodeMod.episodeStage == 2) {
            return true;
        }
        return false;
    }

    public static boolean s2(FeedItem feedItem) {
        Long lValueOf;
        PaidLiveData paidLiveData;
        IMainPaidLiveData iMainPaidLiveData;
        TicketData ticketSession;
        IMainPaidLiveData iMainPaidLiveData2;
        TicketData ticketSession2;
        PaidLiveData paidLiveData2 = feedItem.paidLiveCard;
        if (paidLiveData2 != null && (iMainPaidLiveData2 = (IMainPaidLiveData) paidLiveData2.castToOrNull(IMainPaidLiveData.class)) != null && (ticketSession2 = iMainPaidLiveData2.getTicketSession()) != null) {
            lValueOf = Long.valueOf(ticketSession2.ticketId);
        } else {
            lValueOf = null;
        }
        if (lValueOf == null || ((paidLiveData = feedItem.paidLiveCard) != null && (iMainPaidLiveData = (IMainPaidLiveData) paidLiveData.castToOrNull(IMainPaidLiveData.class)) != null && (ticketSession = iMainPaidLiveData.getTicketSession()) != null && ticketSession.ticketId == 0)) {
            return false;
        }
        return true;
    }

    @Override // X.AbstractViewOnAttachStateChangeListenerC940390aTC
    public final void h2(FeedItem feedItem) {
        Intrinsics.checkNotNullParameter(feedItem, "feedItem");
        this.j = feedItem;
        if (feedItem.getRoom() != null) {
            TrackerAttributionWrapper.mobClickHelperOnEventV3("livesdk_live_show", C940470aTK.LIZ(feedItem, this.b, this.c), "com.ss.android.ugc.aweme.xtab.skylight.LiveAnnouncementXtabViewHolder", "com.ss.android.ugc.aweme.xtab.skylight.LiveAnnouncementXtabViewHolder", "firstDisplay", "(Lcom/bytedance/android/live/base/model/feed/FeedItem;)V", "0");
        } else {
            if (s2(feedItem)) {
                v2(feedItem, "livesdk_paidlive_content_window_show");
                return;
            }
            Context context = this.itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            TrackerAttributionWrapper.mobClickHelperOnEventV3("livesdk_live_announce_card_show", C940470aTK.LIZIZ(feedItem, context, this.b, this.c), "com.ss.android.ugc.aweme.xtab.skylight.LiveAnnouncementXtabViewHolder", "com.ss.android.ugc.aweme.xtab.skylight.LiveAnnouncementXtabViewHolder", "firstDisplay", "(Lcom/bytedance/android/live/base/model/feed/FeedItem;)V", "0");
        }
    }

    public final void u2(FeedItem feedItem) {
        Observable<LiveSubscriberJsEvent> observableRegisterJsEventSubscriber;
        Observable<LiveSubscriberJsEvent> observableObserveOn;
        Disposable disposableSubscribe;
        CompositeDisposable compositeDisposable;
        C1EWD.LIZJ(3, "LiveAnnouncementXtabViewHolder", "start registerJsEvent");
        if (s2(feedItem) && w2(feedItem) && this.k == null) {
            CompositeDisposable compositeDisposable2 = new CompositeDisposable();
            this.k = compositeDisposable2;
            compositeDisposable2.dispose();
            this.k = new CompositeDisposable();
            ILiveOuterService iLiveOuterServiceLLLLLLIL = LiveOuterService.LLLLLLIL();
            if (iLiveOuterServiceLLLLLLIL != null && (observableRegisterJsEventSubscriber = iLiveOuterServiceLLLLLLIL.registerJsEventSubscriber("ticket_buy_success")) != null && (observableObserveOn = observableRegisterJsEventSubscriber.observeOn(AndroidSchedulers.mainThread())) != null && (disposableSubscribe = observableObserveOn.subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS495S0200000_22(feedItem, this, 130), 255), new AConsumerS109S0100000_22((Function1) AFLambdaS380S0000000_22.get$arr$(257), 255))) != null && (compositeDisposable = this.k) != null) {
                compositeDisposable.add(disposableSubscribe);
            }
        }
    }

    public final void p2(final FeedItem feedItem) {
        boolean z;
        if (feedItem.getRoom() != null) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            this.h.setText("进入观看");
            this.h.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFFFFF"));
            this.h.setBackgroundResource(R.drawable.__res_0x7f08430f);
        } else if (s2(feedItem)) {
            if (w2(feedItem)) {
                this.h.setText("购买门票");
                this.h.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFFFFF"));
                this.h.setBackgroundResource(R.drawable.__res_0x7f084312);
            } else {
                this.h.setText("已购票");
                this.h.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#80FFFFFF"));
                this.h.setBackgroundResource(R.drawable.__res_0x7f084313);
            }
        } else {
            Appointment appointment = feedItem.appointment;
            if (appointment != null && Intrinsics.areEqual(appointment.isReserved, Boolean.TRUE)) {
                this.h.setText("已预约");
                this.h.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#80FFFFFF"));
                this.h.setBackgroundResource(R.drawable.__res_0x7f084313);
            } else {
                this.h.setText("预约");
                this.h.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFFFFF"));
                this.h.setBackgroundResource(R.drawable.__res_0x7f084312);
            }
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.h, new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.xtab.skylight.LiveAnnouncementXtabViewHolder$bindAction$1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, LiveAnnouncementXtabViewHolder$bindAction$1.class.getName());
                    LIZ(this, view);
                }
            }

            public static void LIZ(LiveAnnouncementXtabViewHolder$bindAction$1 liveAnnouncementXtabViewHolder$bindAction$1, View view) {
                boolean z2;
                String str;
                LiveAnnouncementXtabViewHolder liveAnnouncementXtabViewHolder = this;
                FeedItem feedItem2 = feedItem;
                liveAnnouncementXtabViewHolder.getClass();
                if (feedItem2.getRoom() != null) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                String simpleName = null;
                if (z2) {
                    FeedItem feedItem3 = feedItem;
                    LiveAnnouncementXtabViewHolder liveAnnouncementXtabViewHolder2 = this;
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("livesdk_rec_live_play", C940470aTK.LIZ(feedItem3, liveAnnouncementXtabViewHolder2.b, liveAnnouncementXtabViewHolder2.c), "com.ss.android.ugc.aweme.xtab.skylight.LiveAnnouncementXtabViewHolder", "com.ss.android.ugc.aweme.xtab.skylight.LiveAnnouncementXtabViewHolder$bindAction$1", "com_ss_android_ugc_aweme_xtab_skylight_LiveAnnouncementXtabViewHolder$bindAction$1__onClick$___twin___", "(Landroid/view/View;)V", "0");
                    this.q2(feedItem);
                } else {
                    LiveAnnouncementXtabViewHolder liveAnnouncementXtabViewHolder3 = this;
                    FeedItem feedItem4 = feedItem;
                    liveAnnouncementXtabViewHolder3.getClass();
                    if (LiveAnnouncementXtabViewHolder.s2(feedItem4)) {
                        final LiveAnnouncementXtabViewHolder liveAnnouncementXtabViewHolder4 = this;
                        final FeedItem feedItem5 = feedItem;
                        if (liveAnnouncementXtabViewHolder4.itemView.getContext() != null) {
                            if (!AccountProxyService.userService().isLogin()) {
                                AccountProxyService.showLogin(liveAnnouncementXtabViewHolder4.itemView.getContext(), liveAnnouncementXtabViewHolder4.b, liveAnnouncementXtabViewHolder4.c, null, new AccountProxyService.OnLoginCallback() { // from class: X.0aTB
                                    @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                                    public final void onResultCancelled(Bundle bundle) {
                                    }

                                    @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                                    public final void onResultOK() {
                                        liveAnnouncementXtabViewHolder4.t2(feedItem5);
                                    }
                                });
                            } else {
                                liveAnnouncementXtabViewHolder4.t2(feedItem5);
                            }
                        }
                    } else {
                        FeedItem feedItem6 = feedItem;
                        Context context = this.itemView.getContext();
                        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                        LiveAnnouncementXtabViewHolder liveAnnouncementXtabViewHolder5 = this;
                        HashMap mapLIZIZ = C940470aTK.LIZIZ(feedItem6, context, liveAnnouncementXtabViewHolder5.b, liveAnnouncementXtabViewHolder5.c);
                        Appointment appointment2 = feedItem.appointment;
                        if (appointment2 != null && Intrinsics.areEqual(appointment2.isReserved, Boolean.TRUE)) {
                            str = "cancel";
                        } else {
                            str = "booking";
                        }
                        mapLIZIZ.put("click_type", str);
                        String strValueOf = String.valueOf(mapLIZIZ.get("click_type"));
                        TrackerAttributionWrapper.mobClickHelperOnEventV3("livesdk_live_announce_card_click", mapLIZIZ, "com.ss.android.ugc.aweme.xtab.skylight.LiveAnnouncementXtabViewHolder", "com.ss.android.ugc.aweme.xtab.skylight.LiveAnnouncementXtabViewHolder$bindAction$1", "com_ss_android_ugc_aweme_xtab_skylight_LiveAnnouncementXtabViewHolder$bindAction$1__onClick$___twin___", "(Landroid/view/View;)V", "0");
                        FeedItem feedItem7 = feedItem;
                        Appointment appointment3 = feedItem7.appointment;
                        if (appointment3 != null) {
                            LiveAnnouncementXtabViewHolder liveAnnouncementXtabViewHolder6 = this;
                            CompositeDisposable compositeDisposable = liveAnnouncementXtabViewHolder6.i.LIZLLL;
                            if (compositeDisposable != null) {
                                compositeDisposable.dispose();
                            }
                            liveAnnouncementXtabViewHolder6.i.LIZ(appointment3, new ALambdaS113S1300000_22(appointment3, feedItem7, liveAnnouncementXtabViewHolder6, strValueOf, 3));
                        }
                    }
                }
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(liveAnnouncementXtabViewHolder$bindAction$1.toString());
                        sb.append(',');
                        if (view != null) {
                            simpleName = view.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.xt.sky.LiveAnnouncementXtabViewHolder$bindAction$1", "com_ss_android_ugc_aweme_xtab_skylight_LiveAnnouncementXtabViewHolder$bindAction$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
    }

    public final void q2(FeedItem feedItem) {
        C923160a1P c923160a1P;
        long j;
        Room room;
        ArrayList arrayList = new ArrayList();
        Iterator<FeedItem> it = this.d.iterator();
        while (it.hasNext()) {
            FeedItem next = it.next();
            if (next.getRoom() != null && (room = next.getRoom()) != null && Long.valueOf(room.getId()) != null) {
                arrayList.add(Long.valueOf(next.getRoom().getId()));
            }
        }
        if (feedItem.getRoom() != null) {
            Context context = this.itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            Room room2 = feedItem.getRoom();
            Intrinsics.checkNotNullExpressionValue(room2, "getRoom(...)");
            c923160a1P = new C923160a1P(context, room2);
        } else {
            Context context2 = this.itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            Appointment appointment = feedItem.appointment;
            if (appointment != null) {
                j = appointment.roomId;
            } else {
                j = 0;
            }
            c923160a1P = new C923160a1P(context2, j);
        }
        String str = this.b;
        AbstractC922680a0d abstractC922680a0d = c923160a1P.LIZIZ;
        abstractC922680a0d.LJ = str;
        abstractC922680a0d.LJFF = this.c;
        Bundle bundle = new Bundle();
        String str2 = feedItem.resId;
        String str3 = "";
        if (str2 == null) {
            str2 = "";
        }
        bundle.putString("live.intent.extra.REQUEST_ID", str2);
        String str4 = feedItem.logPb;
        if (str4 != null) {
            str3 = str4;
        }
        bundle.putString("live.intent.extra.LOG_PB", str3);
        if (!arrayList.isEmpty()) {
            bundle.putLongArray("live.intent.extra.ENTER_ROOM_IDS", CollectionsKt___CollectionsKt.toLongArray(arrayList));
        }
        c923160a1P.LIZIZ.LJII = bundle;
        LiveOuterService.LLLLLLIL().LJJLIL();
        C620150ODy.LIZ.LIZJ(c923160a1P);
    }

    public final void t2(FeedItem feedItem) {
        IMainPaidLiveData iMainPaidLiveData;
        TicketData ticketSession;
        String str;
        String queryParameter;
        Uri uriBuild;
        PaidLiveData paidLiveData = feedItem.paidLiveCard;
        if (paidLiveData != null && (iMainPaidLiveData = (IMainPaidLiveData) paidLiveData.castToOrNull(IMainPaidLiveData.class)) != null && (ticketSession = iMainPaidLiveData.getTicketSession()) != null && (str = ticketSession.ticketPanelJumpUrlV2) != null) {
            v2(feedItem, "livesdk_paidlive_content_window_click");
            Uri uri = Uri.parse(str);
            if (uri != null) {
                queryParameter = uri.getQueryParameter("url");
            } else {
                queryParameter = null;
            }
            boolean z = false;
            if (queryParameter != null && queryParameter.length() > 0) {
                z = true;
            }
            if (z) {
                Uri.Builder builderBuildUpon = Uri.parse(queryParameter).buildUpon();
                Intrinsics.checkNotNull(builderBuildUpon);
                o2(feedItem, builderBuildUpon);
                String string = builderBuildUpon.toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                uriBuild = new Uri.Builder().scheme(uri.getScheme()).authority(uri.getAuthority()).appendQueryParameter("url", string).build();
                Intrinsics.checkNotNullExpressionValue(uriBuild, "build(...)");
                for (String str2 : uri.getQueryParameterNames()) {
                    if (!TextUtils.equals(str2, "url")) {
                        uriBuild = Uri.parse(uriBuild.toString()).buildUpon().appendQueryParameter(str2, uri.getQueryParameter(str2)).build();
                        Intrinsics.checkNotNullExpressionValue(uriBuild, "build(...)");
                    }
                }
            } else {
                Uri.Builder builderBuildUpon2 = uri.buildUpon();
                Intrinsics.checkNotNull(builderBuildUpon2);
                o2(feedItem, builderBuildUpon2);
                uriBuild = builderBuildUpon2.build();
                Intrinsics.checkNotNullExpressionValue(uriBuild, "build(...)");
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("openRealPaidDialog for schema : ");
            sb.append(uriBuild);
            C1EWD.LIZJ(4, "LiveAnnouncementXtabViewHolder", StringBuilderCache.release(sb));
            C2249061Cth.LIZLLL();
            C2249061Cth.LJFF.LJIIIZ(uriBuild.toString());
        }
    }

    public static void o2(FeedItem feedItem, Uri.Builder builder) {
        String string;
        IMainPaidLiveData iMainPaidLiveData;
        TicketData ticketSession;
        Uri.Builder builderAppendQueryParameter = builder.appendQueryParameter("enter_from_merge", "homepage_xlive").appendQueryParameter("enter_method", "card_cover").appendQueryParameter("ticket_entrance", "paidlive_window_reserve_card").appendQueryParameter("action_type", "click").appendQueryParameter("room_id", feedItem.appointment.roomIdStr).appendQueryParameter("anchor_id", feedItem.appointment.getAnchorIdStr()).appendQueryParameter("from_content_type", "others");
        PaidLiveData paidLiveData = feedItem.paidLiveCard;
        if (paidLiveData == null || (iMainPaidLiveData = (IMainPaidLiveData) paidLiveData.castToOrNull(IMainPaidLiveData.class)) == null || (ticketSession = iMainPaidLiveData.getTicketSession()) == null || (string = Long.valueOf(ticketSession.ticketId).toString()) == null) {
            string = "";
        }
        builderAppendQueryParameter.appendQueryParameter("from_content_id", string).appendQueryParameter("from_author_id", feedItem.appointment.getAnchorIdStr());
    }

    public final void v2(FeedItem feedItem, String str) {
        String string;
        IMainPaidLiveData iMainPaidLiveData;
        TicketData ticketSession;
        String str2;
        IMainPaidLiveData iMainPaidLiveData2;
        TicketData ticketSession2;
        HashMap mapLIZ = C940470aTK.LIZ(feedItem, this.b, this.c);
        PaidLiveData paidLiveData = feedItem.paidLiveCard;
        String str3 = "";
        if (paidLiveData == null || (iMainPaidLiveData2 = (IMainPaidLiveData) paidLiveData.castToOrNull(IMainPaidLiveData.class)) == null || (ticketSession2 = iMainPaidLiveData2.getTicketSession()) == null || (string = Long.valueOf(ticketSession2.ticketId).toString()) == null) {
            string = "";
        }
        mapLIZ.put("ticket_id", string);
        PaidLiveData paidLiveData2 = feedItem.paidLiveCard;
        String str4 = ProfileManager.VERSION;
        if (paidLiveData2 != null && (iMainPaidLiveData = (IMainPaidLiveData) paidLiveData2.castToOrNull(IMainPaidLiveData.class)) != null && (ticketSession = iMainPaidLiveData.getTicketSession()) != null && (str2 = ticketSession.extra) != null) {
            try {
                String strOptString = new JSONObject(str2).optString("ticket_title");
                Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                str3 = strOptString;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.xt.sky.liv233", "senpai1livl", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        mapLIZ.put("ticket_name", str3);
        if (!w2(feedItem)) {
            str4 = "0";
        }
        mapLIZ.put("is_able_click", str4);
        TrackerAttributionWrapper.mobClickHelperOnEventV3(str, mapLIZ, "com.ss.android.ugc.aweme.xtab.skylight.LiveAnnouncementXtabViewHolder", "com.ss.android.ugc.aweme.xtab.skylight.LiveAnnouncementXtabViewHolder", "sendPaidLiveLog", "(Ljava/lang/String;Lcom/bytedance/android/live/base/model/feed/FeedItem;)V", "0");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LiveAnnouncementXtabViewHolder(View mItemView, String mEnterFromMerge, String mEnterMethod, ArrayList<FeedItem> mFeedItemList) {
        super(mItemView, mEnterFromMerge, mEnterMethod);
        Intrinsics.checkNotNullParameter(mItemView, "mItemView");
        Intrinsics.checkNotNullParameter(mEnterFromMerge, "mEnterFromMerge");
        Intrinsics.checkNotNullParameter(mEnterMethod, "mEnterMethod");
        Intrinsics.checkNotNullParameter(mFeedItemList, "mFeedItemList");
        this.d = mFeedItemList;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(mItemView, R.id.b3);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.e = (RemoteImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(mItemView, R.id.yui);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.f = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(mItemView, R.id.tv_title);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.g = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(mItemView, R.id._1lv_res_0x7f0ab39c);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.h = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        Context context = mItemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        this.i = new LiveXTabSkyLightAppointmentService(context, mEnterFromMerge, mEnterMethod);
    }
}
