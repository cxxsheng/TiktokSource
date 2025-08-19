package com.ss.android.ugc.aweme.appointment.view;

import X.AbstractC981703ls;
import X.C0XNL;
import X.C940680aTf;
import X.C942780aX3;
import X.InterfaceC940690aTg;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.Appointment;
import com.bytedance.android.live.base.model.feed.FeedItem;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.appointment.AppointmentService;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.live.Live;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import io.reactivex.disposables.CompositeDisposable;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS853S0100000_22;
import kotlin.jvm.internal.ALambdaS906S0100000_22;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes16.dex */
public final class AppointmentItemViewHolder extends AbstractC981703ls<FeedItem> implements View.OnClickListener {
    public final LifecycleOwner a;
    public final Context b;
    public final String c;
    public final Function0<Unit> d;
    public final SmartImageView e;
    public final TextView f;
    public final TextView g;
    public final TextView h;
    public final ViewGroup i;
    public final TextView j;
    public final SimpleDraweeView k;
    public Appointment l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f8611m;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            h2(this, view);
        } else {
            OperateMonitor.onClick(view, AppointmentItemViewHolder.class.getName());
            h2(this, view);
        }
    }

    public final void i2(String str) {
        C942780aX3 c942780aX3 = new C942780aX3();
        String str2 = this.c;
        C940680aTf c940680aTf = InterfaceC940690aTg.LIZ;
        c942780aX3.LJ("enter_from_merge", str2, c940680aTf);
        c942780aX3.LJ("enter_method", "official_video_feed", c940680aTf);
        c942780aX3.LJ("click_type", str, c940680aTf);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("livesdk_live_program_reserve", c942780aX3.LIZ, "com.ss.android.ugc.aweme.appointment.view.AppointmentItemViewHolder", "com.ss.android.ugc.aweme.appointment.view.AppointmentItemViewHolder", "logReserveClick", "(Ljava/lang/String;)V", "0");
    }

    public static void h2(AppointmentItemViewHolder appointmentItemViewHolder, View view) throws JSONException {
        String simpleName;
        Map<Long, Appointment.LiveFragments> map;
        Appointment appointment = appointmentItemViewHolder.l;
        if (appointment != null) {
            int i = appointment.showStatus;
            if (i != 0) {
                if (i != 1) {
                    if (i == 4 && (map = appointment.liveExtractsMap) != null) {
                        Object value = appointmentItemViewHolder.f8611m.getValue();
                        Context context = appointmentItemViewHolder.b;
                        value.getClass();
                        AppointmentService.LIZ(context, map);
                        C942780aX3 c942780aX3 = new C942780aX3();
                        String str = appointmentItemViewHolder.c;
                        C940680aTf c940680aTf = InterfaceC940690aTg.LIZ;
                        c942780aX3.LJ("enter_from_merge", str, c940680aTf);
                        c942780aX3.LJ("enter_method", "official_video_feed", c940680aTf);
                        TrackerAttributionWrapper.mobClickHelperOnEventV3("livesdk_live_program_history_play", c942780aX3.LIZ, "com.ss.android.ugc.aweme.appointment.view.AppointmentItemViewHolder", "com.ss.android.ugc.aweme.appointment.view.AppointmentItemViewHolder", "logRecordClick", "()V", "0");
                    }
                } else {
                    Bundle bundle = new Bundle();
                    Bundle bundle2 = new Bundle();
                    bundle2.putBoolean("live.intent.extra.VS_SEND_SHOW_EVENT_INSIDE", true);
                    bundle.putBundle("live.intent.extra.ENTER_LIVE_EXTRA", bundle2);
                    bundle.putString("enter_method", "live_program_list");
                    Live.watchLive(appointmentItemViewHolder.b, appointment.roomId, null, bundle, appointmentItemViewHolder.c);
                    C942780aX3 c942780aX32 = new C942780aX3();
                    String str2 = appointmentItemViewHolder.c;
                    C940680aTf c940680aTf2 = InterfaceC940690aTg.LIZ;
                    c942780aX32.LJ("enter_from_merge", str2, c940680aTf2);
                    c942780aX32.LJ("enter_method", "official_video_feed", c940680aTf2);
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("livesdk_live_program_play", c942780aX32.LIZ, "com.ss.android.ugc.aweme.appointment.view.AppointmentItemViewHolder", "com.ss.android.ugc.aweme.appointment.view.AppointmentItemViewHolder", "logPlayClick", "()V", "0");
                }
            } else if (view != null && view.getId() == R.id.u16) {
                ((AppointmentService) appointmentItemViewHolder.f8611m.getValue()).LIZIZ(appointment, new ALambdaS906S0100000_22(appointmentItemViewHolder, 337));
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(appointmentItemViewHolder.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.app11.v.AppointmentItemViewHolder", "com_ss_android_ugc_aweme_appointment_view_AppointmentItemViewHolder_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppointmentItemViewHolder(LifecycleOwner lifecycleOwner, Context context, String source, final View itemView, Function0<Unit> closeAction) {
        new RecyclerView.ViewHolder(itemView) { // from class: X.03ls
            {
                new CompositeDisposable();
            }
        };
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(closeAction, "closeAction");
        this.a = lifecycleOwner;
        this.b = context;
        this.c = source;
        this.d = closeAction;
        this.e = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.u17);
        this.f = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.u1__res_0x7f0a89f5);
        this.g = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.u19);
        this.h = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.u1__res_0x7f0a89f3);
        this.i = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.u1_);
        this.j = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.u16);
        this.k = (SimpleDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.o03);
        new CompositeDisposable();
        this.f8611m = LazyKt__LazyJVMKt.lazy(new ALambdaS853S0100000_22(this, 624));
    }
}
