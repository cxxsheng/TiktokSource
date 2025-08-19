package com.ss.android.ugc.aweme.ml.video.channel.card.playable.live;

import X.AbstractViewOnClickListenerC945310ab8;
import X.C09HB;
import X.C0BI2;
import X.C0M4N;
import X.C0XNL;
import X.C1B9A;
import X.C1BG0;
import X.C2203401B5j;
import X.C2249061Cth;
import X.C941030aUE;
import X.C942340aWL;
import X.C945420abJ;
import X.InterfaceC945330abA;
import Y.ACListenerS19S0200000_6;
import Y.AConsumerS109S0100000_22;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdkapi.browse.LiveSubscriberJsEvent;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.live.ILiveOuterService;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.live.model.LiveShareTicketResponse;
import com.ss.android.ugc.aweme.ml.video.channel.extensions.MLVideoCommonMobExtentionsKt;
import com.ss.android.ugc.aweme.o.c2feed.core.callback.IC2DisplayListener;
import com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model;
import com.ss.android.ugc.aweme.o.focusplay.common.CardContextState;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.services.RetrofitService;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.ugc.aweme.ChanFeedLiveStruct;
import defpackage.v2;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.BiFunction;
import io.reactivex.functions.Predicate;
import io.reactivex.schedulers.Schedulers;
import java.net.URLDecoder;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS380S0000000_22;
import kotlin.jvm.internal.AFLambdaS435S0000000_22;
import kotlin.jvm.internal.ALambdaS495S0200000_22;
import kotlin.jvm.internal.ALambdaS906S0100000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class LiveAppointmentFullSpanCardHolder extends AbstractViewOnClickListenerC945310ab8 {
    public final C0M4N i;
    public Disposable j;
    public CompositeDisposable k;

    @Override // X.C1B93
    public final void LLZZLLIL(CardContextState contextState, C1B9A actionCallback) {
        Intrinsics.checkNotNullParameter(contextState, "contextState");
        Intrinsics.checkNotNullParameter(actionCallback, "actionCallback");
    }

    @Override // X.AbstractViewOnClickListenerC945310ab8
    public final DuxTextView k2() {
        return null;
    }

    @Override // X.AbstractViewOnClickListenerC945310ab8
    public final SmartImageView l2() {
        return null;
    }

    @Override // X.AbstractViewOnClickListenerC945310ab8
    public final DuxImageView m2() {
        return null;
    }

    @Override // X.AbstractViewOnClickListenerC945310ab8
    public final SmartImageView getCoverView() {
        return (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.o0__res_0x7f0a6410);
    }

    @Override // X.AbstractViewOnClickListenerC945310ab8
    public final DuxTextView o2() {
        return (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.o0_);
    }

    @Override // com.ss.android.ugc.aweme.o.c2feed.core.C2ItemViewHolder
    public final void i2() {
        CompositeDisposable compositeDisposable = this.k;
        if (compositeDisposable != null) {
            compositeDisposable.dispose();
        }
        this.k = null;
        Disposable disposable = this.j;
        if (disposable != null) {
            disposable.dispose();
        }
        this.j = null;
    }

    @Override // X.C1B93
    public final void LJJZZI(CardContextState contextState) {
        Intrinsics.checkNotNullParameter(contextState, "contextState");
        Disposable disposable = this.j;
        if (disposable != null) {
            disposable.dispose();
        }
        this.j = null;
    }

    @Override // com.ss.android.ugc.aweme.o.c2feed.core.C2ItemViewHolder, com.ss.android.ugc.aweme.o.focusplay.display.OIDisplayListener
    public final void onCardGone(CardContextState contextState) {
        Intrinsics.checkNotNullParameter(contextState, "contextState");
        super.onCardGone(contextState);
        CompositeDisposable compositeDisposable = this.k;
        if (compositeDisposable != null) {
            compositeDisposable.dispose();
        }
        this.k = null;
    }

    @Override // X.AbstractViewOnClickListenerC945310ab8, android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            v2(this, view);
        } else {
            OperateMonitor.onClick(view, LiveAppointmentFullSpanCardHolder.class.getName());
            v2(this, view);
        }
    }

    public final void u2(ChanFeedLiveStruct chanFeedLiveStruct) {
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.o1b);
        if (textView == null) {
            return;
        }
        if (C0BI2.LIZ(chanFeedLiveStruct)) {
            Intrinsics.checkNotNullParameter(chanFeedLiveStruct, "<this>");
            if (chanFeedLiveStruct.paidRight == 1) {
                textView.setText("已购票");
                textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(textView.getContext(), R.color.__res_0x7f060198));
            } else {
                textView.setText("购买门票");
                textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(textView.getContext(), R.color.TextPrimary));
            }
        } else if (chanFeedLiveStruct.hasSubscribed) {
            textView.setText("已预约");
            textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(textView.getContext(), R.color.__res_0x7f060198));
        } else {
            textView.setText("预约直播");
            textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(textView.getContext(), R.color.TextPrimary));
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ACListenerS19S0200000_6(chanFeedLiveStruct, this, 104));
    }

    public final void t2(Uri.Builder builder) {
        long j;
        String str;
        Aweme aweme;
        ChanFeedLiveStruct chanFeedLiveStruct;
        Aweme aweme2;
        ChanFeedLiveStruct chanFeedLiveStruct2;
        Aweme aweme3;
        ChanFeedLiveStruct chanFeedLiveStruct3;
        C945420abJ c945420abJLIZ = C942340aWL.LIZ(getMCurrentData());
        long j2 = 0;
        if (c945420abJLIZ != null && (aweme3 = c945420abJLIZ.a) != null && (chanFeedLiveStruct3 = aweme3.chanFeedLive) != null) {
            j = chanFeedLiveStruct3.ticketId;
        } else {
            j = 0;
        }
        C945420abJ c945420abJLIZ2 = C942340aWL.LIZ(getMCurrentData());
        if (c945420abJLIZ2 != null && (aweme2 = c945420abJLIZ2.a) != null && (chanFeedLiveStruct2 = aweme2.chanFeedLive) != null) {
            j2 = chanFeedLiveStruct2.userId;
        }
        C945420abJ c945420abJLIZ3 = C942340aWL.LIZ(getMCurrentData());
        boolean z = false;
        if (c945420abJLIZ3 != null && (aweme = c945420abJLIZ3.a) != null && (chanFeedLiveStruct = aweme.chanFeedLive) != null && chanFeedLiveStruct.isVs) {
            z = true;
        }
        if (z) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        HashMap map = new HashMap();
        map.put("is_medium_video_page", ProfileManager.VERSION);
        map.put("data_type", "live");
        map.put("show_order", String.valueOf(getAdapterPosition()));
        map.put("card_type", "large");
        map.put("id", String.valueOf(j));
        builder.appendQueryParameter("enter_from_merge", "homepage_mediumvideo").appendQueryParameter("enter_method", "live_cover").appendQueryParameter("ticket_entrance", "homepage_mediumvideo_buyticket_card").appendQueryParameter("action_type", "click").appendQueryParameter("from_content_type", "pre_show_live").appendQueryParameter("from_content_id", String.valueOf(j)).appendQueryParameter("from_author_id", String.valueOf(j2)).appendQueryParameter("paidcontent_id", String.valueOf(j)).appendQueryParameter("paidcontent_author_id", String.valueOf(j2)).appendQueryParameter("is_vs", str).appendQueryParameter("extra_log", URLDecoder.decode(GsonUtil.toJson(map)));
    }

    public final void w2(final ChanFeedLiveStruct chanFeedLiveStruct) {
        Aweme aweme;
        long j;
        Long lValueOf;
        Long lValueOf2;
        Long lValueOf3;
        ChanFeedLiveStruct chanFeedLiveStruct2;
        ChanFeedLiveStruct chanFeedLiveStruct3;
        ChanFeedLiveStruct chanFeedLiveStruct4;
        ChanFeedLiveStruct chanFeedLiveStruct5;
        C945420abJ c945420abJLIZ;
        C2Model mCurrentData = getMCurrentData();
        if (mCurrentData != null && (c945420abJLIZ = C942340aWL.LIZ(mCurrentData)) != null) {
            aweme = c945420abJLIZ.a;
        } else {
            aweme = null;
        }
        int adapterPosition = getAdapterPosition();
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        if (aweme != null && (chanFeedLiveStruct5 = aweme.chanFeedLive) != null) {
            j = chanFeedLiveStruct5.ticketId;
        } else {
            j = 0;
        }
        MLVideoCommonMobExtentionsKt.LIZJ(eventMapBuilderNewBuilder, adapterPosition, j, "live_cell", "large");
        eventMapBuilderNewBuilder.appendParam("is_paidlive", ProfileManager.VERSION);
        if (aweme != null && (chanFeedLiveStruct4 = aweme.chanFeedLive) != null) {
            lValueOf = Long.valueOf(chanFeedLiveStruct4.ticketId);
        } else {
            lValueOf = null;
        }
        eventMapBuilderNewBuilder.appendParam("ticket_id", String.valueOf(lValueOf));
        eventMapBuilderNewBuilder.appendParam("ticket_entrance", "homepage_mediumvideo_buyticket_card");
        eventMapBuilderNewBuilder.appendParam("from_content_type", "mediumvideo");
        if (aweme != null && (chanFeedLiveStruct3 = aweme.chanFeedLive) != null) {
            lValueOf2 = Long.valueOf(chanFeedLiveStruct3.ticketId);
        } else {
            lValueOf2 = null;
        }
        eventMapBuilderNewBuilder.appendParam("from_content_id", String.valueOf(lValueOf2));
        if (aweme != null && (chanFeedLiveStruct2 = aweme.chanFeedLive) != null) {
            lValueOf3 = Long.valueOf(chanFeedLiveStruct2.userId);
        } else {
            lValueOf3 = null;
        }
        eventMapBuilderNewBuilder.appendParam("from_author_id", String.valueOf(lValueOf3));
        TrackerAttributionWrapper.mobClickHelperOnEventV3("livesdk_paidlive_mediumvideo_buyticket_icon_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.ml.video.channel.mob.business.MLChannelCardMobKt", "com.ss.android.ugc.aweme.ml.video.channel.mob.business.MLChannelCardMobKt", "mobLiveAppointmentPaidClick", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;I)V", ProfileManager.VERSION);
        if (this.itemView.getContext() == null) {
            return;
        }
        if (!AccountProxyService.userService().isLogin()) {
            AccountProxyService.showLogin(this.itemView.getContext(), "homepage_mediumvideo", "live_cell", null, new AccountProxyService.OnLoginCallback() { // from class: X.0aWI
                @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                public final void onResultCancelled(Bundle bundle) {
                }

                @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                public final void onResultOK() {
                    this.a.z2(chanFeedLiveStruct);
                }
            });
        } else {
            z2(chanFeedLiveStruct);
        }
    }

    public final void z2(ChanFeedLiveStruct chanFeedLiveStruct) {
        String queryParameter;
        Uri uriBuild;
        String str = chanFeedLiveStruct.ticketSchema;
        if (str == null) {
            return;
        }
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
            t2(builderBuildUpon);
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
            t2(builderBuildUpon2);
            uriBuild = builderBuildUpon2.build();
            Intrinsics.checkNotNullExpressionValue(uriBuild, "build(...)");
        }
        C2249061Cth.LIZLLL();
        C2249061Cth.LJFF.LJIIIZ(uriBuild.toString());
    }

    @Override // X.AbstractViewOnClickListenerC945310ab8
    public final void j2(InterfaceC945330abA model) {
        C945420abJ c945420abJ;
        ChanFeedLiveStruct chanFeedLiveStructLIZ;
        int i;
        int i2;
        int i3;
        int i4;
        Object obj;
        String strValueOf;
        String strValueOf2;
        String strValueOf3;
        String strRelease;
        Intrinsics.checkNotNullParameter(model, "model");
        super.j2(model);
        if ((model instanceof C945420abJ) && (c945420abJ = (C945420abJ) model) != null && (chanFeedLiveStructLIZ = c945420abJ.LIZ()) != null) {
            q2();
            TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.o1a);
            long j = chanFeedLiveStructLIZ.liveStartTime * 1000;
            if (j <= 0) {
                if (textView != null) {
                    textView.setVisibility(8);
                }
                i = 0;
            } else {
                if (textView != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    Map mapMapOf = MapsKt__MapsKt.mapOf(TuplesKt.to(0, "本周一"), TuplesKt.to(1, "本周二"), TuplesKt.to(2, "本周三"), TuplesKt.to(3, "本周四"), TuplesKt.to(4, "本周五"), TuplesKt.to(5, "本周六"), TuplesKt.to(6, "本周日"));
                    Calendar calendar = Calendar.getInstance();
                    Calendar calendar2 = Calendar.getInstance();
                    calendar2.setTime(new Date(j));
                    int i5 = calendar2.get(1);
                    if (i5 % 400 == 0 || (i5 % 4 == 0 && i5 % 100 != 0)) {
                        i2 = 366;
                    } else {
                        i2 = 365;
                    }
                    int i6 = calendar.get(7);
                    if (i6 == 1) {
                        i3 = 7;
                    } else {
                        i3 = i6 - 1;
                    }
                    if (calendar2.get(6) < calendar.get(6)) {
                        i4 = (calendar2.get(6) - calendar.get(6)) + i3 + i2;
                    } else {
                        i4 = (calendar2.get(6) - calendar.get(6)) + i3;
                    }
                    int i7 = i4 - i3;
                    if (i7 == 0) {
                        strValueOf = "今日";
                    } else {
                        if (i7 == 1) {
                            obj = "明日";
                        } else if (i7 <= 7 - i3) {
                            obj = mapMapOf.get(Integer.valueOf(i4 - 1));
                        } else {
                            obj = new SimpleDateFormat("M月d日", Locale.CHINA).format(new Date(j));
                        }
                        strValueOf = String.valueOf(obj);
                    }
                    sb.append(strValueOf);
                    sb.append(' ');
                    Long lValueOf = Long.valueOf(j);
                    if (lValueOf == null) {
                        strRelease = "";
                    } else {
                        GregorianCalendar gregorianCalendar = new GregorianCalendar();
                        gregorianCalendar.setTime(new Date(lValueOf.longValue()));
                        StringBuilder sb2 = StringBuilderCache.get();
                        int i8 = gregorianCalendar.get(11);
                        if (i8 <= 9) {
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append('0');
                            sb3.append(i8);
                            strValueOf2 = StringBuilderCache.release(sb3);
                        } else {
                            strValueOf2 = String.valueOf(i8);
                        }
                        sb2.append(strValueOf2);
                        sb2.append(':');
                        int i9 = gregorianCalendar.get(12);
                        if (i9 <= 9) {
                            StringBuilder sb4 = StringBuilderCache.get();
                            sb4.append('0');
                            sb4.append(i9);
                            strValueOf3 = StringBuilderCache.release(sb4);
                        } else {
                            strValueOf3 = String.valueOf(i9);
                        }
                        sb2.append(strValueOf3);
                        strRelease = StringBuilderCache.release(sb2);
                    }
                    sb.append(strRelease);
                    textView.setText(StringBuilderCache.release(sb));
                }
                i = 0;
                if (textView != null) {
                    textView.setVisibility(0);
                }
            }
            u2(chanFeedLiveStructLIZ);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.o0__res_0x7f0a6412);
            if (C0BI2.LIZ(chanFeedLiveStructLIZ)) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(i);
            } else {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
            }
            if (C1BG0.LIZ()) {
                View[] viewArr = new View[2];
                viewArr[i] = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.o1b);
                viewArr[1] = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.o0__res_0x7f0a6412);
                Iterator it = CollectionsKt__CollectionsKt.listOf((Object[]) viewArr).iterator();
                while (it.hasNext()) {
                    C1BG0.LIZIZ((View) it.next());
                }
            }
        }
    }

    public final void x2(final ChanFeedLiveStruct chanFeedLiveStruct) {
        C945420abJ c945420abJLIZ;
        C945420abJ c945420abJLIZ2;
        Aweme aweme = null;
        if (!AccountProxyService.userService().isLogin()) {
            AccountProxyService.showLogin(this.itemView.getContext(), "homepage_mediumvideo", "live_cell", null, new AccountProxyService.OnLoginCallback() { // from class: X.0Bgn
                @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                public final void onResultCancelled(Bundle bundle) {
                }

                @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                public final void onResultOK() {
                    this.a.x2(chanFeedLiveStruct);
                }
            });
            return;
        }
        Disposable disposable = this.j;
        if (disposable != null) {
            disposable.dispose();
        }
        this.j = null;
        if (chanFeedLiveStruct.hasSubscribed) {
            C2Model mCurrentData = getMCurrentData();
            if (mCurrentData != null && (c945420abJLIZ2 = C942340aWL.LIZ(mCurrentData)) != null) {
                aweme = c945420abJLIZ2.a;
            }
            C2203401B5j.LJIIIZ("cancel", aweme, getAdapterPosition());
            LiveAppointmentApi.LIZ.getClass();
            Object objCreate = RetrofitService.createIRetrofitServicebyMonsterPlugin(false).createNewRetrofit("https://webcast.amemv.com").create(LiveAppointmentApi.class);
            Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
            this.j = ((LiveAppointmentApi) objCreate).cancelOneAppointment(chanFeedLiveStruct.appointmentId, 1, null, null, "", "").subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS495S0200000_22(this, chanFeedLiveStruct, 118), 241), new AConsumerS109S0100000_22((Function1) new ALambdaS906S0100000_22(this, 627), 241));
            return;
        }
        C2Model mCurrentData2 = getMCurrentData();
        if (mCurrentData2 != null && (c945420abJLIZ = C942340aWL.LIZ(mCurrentData2)) != null) {
            aweme = c945420abJLIZ.a;
        }
        C2203401B5j.LJIIIZ("booking", aweme, getAdapterPosition());
        LiveAppointmentApi.LIZ.getClass();
        Object objCreate2 = RetrofitService.createIRetrofitServicebyMonsterPlugin(false).createNewRetrofit("https://webcast.amemv.com").create(LiveAppointmentApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate2, "create(...)");
        Observable<C941030aUE<Object>> observableMakeOneAppointment = ((LiveAppointmentApi) objCreate2).makeOneAppointment(chanFeedLiveStruct.appointmentId, 1, null, null, "", "");
        Observable<LiveShareTicketResponse> observableLLJJIII = LiveOuterService.LLLLLLIL().LLJJIII(0L, chanFeedLiveStruct.appointmentId);
        final AFLambdaS435S0000000_22 aFLambdaS435S0000000_22 = AFLambdaS435S0000000_22.get$arr$(88);
        this.j = Observable.zip(observableMakeOneAppointment, observableLLJJIII, new BiFunction(aFLambdaS435S0000000_22) { // from class: X.0aWJ
            public final /* synthetic */ Function2 LIZ;

            {
                Intrinsics.checkNotNullParameter(aFLambdaS435S0000000_22, "function");
                this.LIZ = aFLambdaS435S0000000_22;
            }

            @Override // io.reactivex.functions.BiFunction
            public final /* synthetic */ Object apply(Object obj, Object obj2) {
                return this.LIZ.invoke(obj, obj2);
            }
        }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS495S0200000_22(this, chanFeedLiveStruct, 119), 241), new AConsumerS109S0100000_22((Function1) new ALambdaS906S0100000_22(this, 628), 241));
    }

    public static void v2(LiveAppointmentFullSpanCardHolder liveAppointmentFullSpanCardHolder, View view) {
        Long lValueOf;
        Aweme aweme;
        C945420abJ c945420abJLIZ;
        C945420abJ c945420abJLIZ2;
        ChanFeedLiveStruct chanFeedLiveStructLIZ;
        C945420abJ c945420abJLIZ3;
        ChanFeedLiveStruct chanFeedLiveStructLIZ2;
        super.onClick(view);
        C2Model mCurrentData = liveAppointmentFullSpanCardHolder.getMCurrentData();
        String simpleName = null;
        if (mCurrentData != null && (c945420abJLIZ3 = C942340aWL.LIZ(mCurrentData)) != null && (chanFeedLiveStructLIZ2 = c945420abJLIZ3.LIZ()) != null && C0BI2.LIZ(chanFeedLiveStructLIZ2)) {
            liveAppointmentFullSpanCardHolder.w2(chanFeedLiveStructLIZ2);
        } else {
            SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(liveAppointmentFullSpanCardHolder.itemView.getContext(), "//user/profile");
            smartRouteBuildRoute.withParam("enter_from", "homepage_mediumvideo");
            smartRouteBuildRoute.withParam("enter_method", "live_cell");
            C2Model mCurrentData2 = liveAppointmentFullSpanCardHolder.getMCurrentData();
            if (mCurrentData2 != null && (c945420abJLIZ2 = C942340aWL.LIZ(mCurrentData2)) != null && (chanFeedLiveStructLIZ = c945420abJLIZ2.LIZ()) != null) {
                lValueOf = Long.valueOf(chanFeedLiveStructLIZ.userId);
            } else {
                lValueOf = null;
            }
            smartRouteBuildRoute.withParam("uid", String.valueOf(lValueOf));
            smartRouteBuildRoute.open();
            C2Model mCurrentData3 = liveAppointmentFullSpanCardHolder.getMCurrentData();
            if (mCurrentData3 != null && (c945420abJLIZ = C942340aWL.LIZ(mCurrentData3)) != null) {
                aweme = c945420abJLIZ.a;
            } else {
                aweme = null;
            }
            C2203401B5j.LJ(aweme);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(liveAppointmentFullSpanCardHolder.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ml.vi.cha1.car.pla5.l.liv372", "com_ss_android_ugc_aweme_ml_video_channel_card_playable_live_LiveAppointmentFullSpanCardHolder_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // com.ss.android.ugc.aweme.o.c2feed.core.C2ItemViewHolder, com.ss.android.ugc.aweme.o.focusplay.display.OIDisplayListener
    public final void onCardDisplay(CardContextState contextState, C09HB cardCallback) {
        ChanFeedLiveStruct chanFeedLiveStructLIZ;
        boolean z;
        Aweme aweme;
        ChanFeedLiveStruct chanFeedLiveStruct;
        C945420abJ c945420abJLIZ;
        Aweme aweme2;
        Long lValueOf;
        Long lValueOf2;
        String str;
        ChanFeedLiveStruct chanFeedLiveStruct2;
        ChanFeedLiveStruct chanFeedLiveStruct3;
        ChanFeedLiveStruct chanFeedLiveStruct4;
        ChanFeedLiveStruct chanFeedLiveStruct5;
        ChanFeedLiveStruct chanFeedLiveStruct6;
        C945420abJ c945420abJLIZ2;
        C945420abJ c945420abJLIZ3;
        Observable<LiveSubscriberJsEvent> observableRegisterJsEventSubscriber;
        Observable<LiveSubscriberJsEvent> observableObserveOn;
        Disposable disposableSubscribe;
        CompositeDisposable compositeDisposable;
        Observable<LiveSubscriberJsEvent> observableRegisterJsEventSubscriber2;
        Observable<LiveSubscriberJsEvent> observableObserveOn2;
        Disposable disposableSubscribe2;
        CompositeDisposable compositeDisposable2;
        Intrinsics.checkNotNullParameter(contextState, "contextState");
        Intrinsics.checkNotNullParameter(cardCallback, "cardCallback");
        super.onCardDisplay(contextState, cardCallback);
        CompositeDisposable compositeDisposable3 = this.k;
        if (compositeDisposable3 != null) {
            compositeDisposable3.dispose();
        }
        this.k = new CompositeDisposable();
        ILiveOuterService iLiveOuterServiceLLLLLLIL = LiveOuterService.LLLLLLIL();
        if (iLiveOuterServiceLLLLLLIL != null && (observableRegisterJsEventSubscriber2 = iLiveOuterServiceLLLLLLIL.registerJsEventSubscriber("ticket_buy_success")) != null && (observableObserveOn2 = observableRegisterJsEventSubscriber2.observeOn(AndroidSchedulers.mainThread())) != null) {
            final AFLambdaS380S0000000_22 aFLambdaS380S0000000_22 = AFLambdaS380S0000000_22.get$arr$(241);
            Observable<LiveSubscriberJsEvent> observableFilter = observableObserveOn2.filter(new Predicate(aFLambdaS380S0000000_22) { // from class: X.0aWK
                public final /* synthetic */ Function1 a;

                {
                    Intrinsics.checkNotNullParameter(aFLambdaS380S0000000_22, "function");
                    this.a = aFLambdaS380S0000000_22;
                }

                @Override // io.reactivex.functions.Predicate
                public final /* synthetic */ boolean test(Object obj) {
                    return ((Boolean) this.a.invoke(obj)).booleanValue();
                }
            });
            if (observableFilter != null && (disposableSubscribe2 = observableFilter.subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS906S0100000_22(this, 629), 241), new AConsumerS109S0100000_22((Function1) AFLambdaS380S0000000_22.get$arr$(242), 241))) != null && (compositeDisposable2 = this.k) != null) {
                compositeDisposable2.add(disposableSubscribe2);
            }
        }
        ILiveOuterService iLiveOuterServiceLLLLLLIL2 = LiveOuterService.LLLLLLIL();
        if (iLiveOuterServiceLLLLLLIL2 != null && (observableRegisterJsEventSubscriber = iLiveOuterServiceLLLLLLIL2.registerJsEventSubscriber("paidLiveTransferBtnToGrabed")) != null && (observableObserveOn = observableRegisterJsEventSubscriber.observeOn(AndroidSchedulers.mainThread())) != null) {
            final AFLambdaS380S0000000_22 aFLambdaS380S0000000_222 = AFLambdaS380S0000000_22.get$arr$(243);
            Observable<LiveSubscriberJsEvent> observableFilter2 = observableObserveOn.filter(new Predicate(aFLambdaS380S0000000_222) { // from class: X.0aWK
                public final /* synthetic */ Function1 a;

                {
                    Intrinsics.checkNotNullParameter(aFLambdaS380S0000000_222, "function");
                    this.a = aFLambdaS380S0000000_222;
                }

                @Override // io.reactivex.functions.Predicate
                public final /* synthetic */ boolean test(Object obj) {
                    return ((Boolean) this.a.invoke(obj)).booleanValue();
                }
            });
            if (observableFilter2 != null && (disposableSubscribe = observableFilter2.subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS906S0100000_22(this, 630), 241), new AConsumerS109S0100000_22((Function1) AFLambdaS380S0000000_22.get$arr$(244), 241))) != null && (compositeDisposable = this.k) != null) {
                compositeDisposable.add(disposableSubscribe);
            }
        }
        C2Model mCurrentData = getMCurrentData();
        Long lValueOf3 = null;
        if (mCurrentData != null && (c945420abJLIZ3 = C942340aWL.LIZ(mCurrentData)) != null) {
            chanFeedLiveStructLIZ = c945420abJLIZ3.LIZ();
        } else {
            chanFeedLiveStructLIZ = null;
        }
        if (chanFeedLiveStructLIZ != null && C0BI2.LIZ(chanFeedLiveStructLIZ)) {
            z = true;
        } else {
            z = false;
        }
        long j = 0;
        if (z) {
            C2Model mCurrentData2 = getMCurrentData();
            if (mCurrentData2 != null && (c945420abJLIZ2 = C942340aWL.LIZ(mCurrentData2)) != null) {
                aweme2 = c945420abJLIZ2.a;
            } else {
                aweme2 = null;
            }
            int adapterPosition = getAdapterPosition();
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            if (aweme2 != null && (chanFeedLiveStruct6 = aweme2.chanFeedLive) != null) {
                j = chanFeedLiveStruct6.ticketId;
            }
            MLVideoCommonMobExtentionsKt.LIZJ(eventMapBuilderNewBuilder, adapterPosition, j, "live_cell", "large");
            eventMapBuilderNewBuilder.appendParam("is_paidlive", ProfileManager.VERSION);
            if (aweme2 != null && (chanFeedLiveStruct5 = aweme2.chanFeedLive) != null) {
                lValueOf = Long.valueOf(chanFeedLiveStruct5.ticketId);
            } else {
                lValueOf = null;
            }
            eventMapBuilderNewBuilder.appendParam("ticket_id", String.valueOf(lValueOf));
            eventMapBuilderNewBuilder.appendParam("ticket_entrance", "homepage_mediumvideo_buyticket_card");
            eventMapBuilderNewBuilder.appendParam("from_content_type", "mediumvideo");
            if (aweme2 != null && (chanFeedLiveStruct4 = aweme2.chanFeedLive) != null) {
                lValueOf2 = Long.valueOf(chanFeedLiveStruct4.ticketId);
            } else {
                lValueOf2 = null;
            }
            eventMapBuilderNewBuilder.appendParam("from_content_id", String.valueOf(lValueOf2));
            if (aweme2 != null && (chanFeedLiveStruct3 = aweme2.chanFeedLive) != null) {
                lValueOf3 = Long.valueOf(chanFeedLiveStruct3.userId);
            }
            eventMapBuilderNewBuilder.appendParam("from_author_id", String.valueOf(lValueOf3));
            if (aweme2 != null && (chanFeedLiveStruct2 = aweme2.chanFeedLive) != null && chanFeedLiveStruct2.paidRight == 1) {
                str = "regular";
            } else {
                str = "try";
            }
            eventMapBuilderNewBuilder.appendParam("watch_paidlive_status", str);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("livesdk_paidlive_mediumvideo_buyticket_icon_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.ml.video.channel.mob.business.MLChannelCardMobKt", "com.ss.android.ugc.aweme.ml.video.channel.mob.business.MLChannelCardMobKt", "mobLiveAppointmentPaidShow", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;I)V", ProfileManager.VERSION);
            return;
        }
        C2Model mCurrentData3 = getMCurrentData();
        if (mCurrentData3 != null && (c945420abJLIZ = C942340aWL.LIZ(mCurrentData3)) != null) {
            aweme = c945420abJLIZ.a;
        } else {
            aweme = null;
        }
        int adapterPosition2 = getAdapterPosition();
        EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
        if (aweme != null && (chanFeedLiveStruct = aweme.chanFeedLive) != null) {
            j = chanFeedLiveStruct.appointmentId;
        }
        MLVideoCommonMobExtentionsKt.LIZJ(eventMapBuilderNewBuilder2, adapterPosition2, j, "live_cell", "large");
        MLVideoCommonMobExtentionsKt.LIZIZ(aweme, null, eventMapBuilderNewBuilder2);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("livesdk_live_announce_card_show", eventMapBuilderNewBuilder2.builder(), "com.ss.android.ugc.aweme.ml.video.channel.mob.business.MLChannelCardMobKt", "com.ss.android.ugc.aweme.ml.video.channel.mob.business.MLChannelCardMobKt", "mobLiveAppointmentShow", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;I)V", ProfileManager.VERSION);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LiveAppointmentFullSpanCardHolder(View itemView, IC2DisplayListener displayListener, C0M4N c0m4n) {
        super(itemView, displayListener, c0m4n);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(displayListener, "displayListener");
        this.i = c0m4n;
    }
}
