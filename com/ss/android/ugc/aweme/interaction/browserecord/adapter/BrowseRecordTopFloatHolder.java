package com.ss.android.ugc.aweme.interaction.browserecord.adapter;

import X.C0XNL;
import X.C431301fI;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.io.Serializable;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class BrowseRecordTopFloatHolder extends RecyclerView.ViewHolder implements View.OnClickListener {
    public static final /* synthetic */ int g = 0;
    public final View a;
    public final Function0<Unit> b;
    public final TextView c;
    public final ImageView d;
    public boolean e;
    public Params f;

    public static final class Params implements Serializable {
        public final String awemeId;
        public final int count;
        public final String enterFrom;

        public final Params copy(String str, int i, String str2) {
            return new Params(str, i, str2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Params)) {
                return false;
            }
            Params params = (Params) obj;
            return Intrinsics.areEqual(this.awemeId, params.awemeId) && this.count == params.count && Intrinsics.areEqual(this.enterFrom, params.enterFrom);
        }

        public int hashCode() {
            String str = this.awemeId;
            int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + this.count) * 31;
            String str2 = this.enterFrom;
            return iHashCode + (str2 != null ? str2.hashCode() : 0);
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Params(awemeId=");
            sb.append(this.awemeId);
            sb.append(", count=");
            sb.append(this.count);
            sb.append(", enterFrom=");
            sb.append(this.enterFrom);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public final String getAwemeId() {
            return this.awemeId;
        }

        public final int getCount() {
            return this.count;
        }

        public final String getEnterFrom() {
            return this.enterFrom;
        }

        public Params(String str, int i, String str2) {
            this.awemeId = str;
            this.count = i;
            this.enterFrom = str2;
        }
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            h2(this, view);
        } else {
            OperateMonitor.onClick(view, BrowseRecordTopFloatHolder.class.getName());
            h2(this, view);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BrowseRecordTopFloatHolder(View rootView, Function0<Unit> function0) {
        super(rootView);
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        this.a = rootView;
        this.b = function0;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.glw);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.c = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.f_s_res_0x7f0a2c7a);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.d = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
    }

    public static void h2(BrowseRecordTopFloatHolder browseRecordTopFloatHolder, View view) {
        String simpleName;
        String awemeId;
        int count;
        String enterFrom;
        browseRecordTopFloatHolder.getClass();
        if (view != null && view.getId() == R.id.f_s_res_0x7f0a2c7a) {
            Function0<Unit> function0 = browseRecordTopFloatHolder.b;
            if (function0 != null) {
                function0.invoke();
            }
            Params params = browseRecordTopFloatHolder.f;
            String str = "";
            if (params == null || (awemeId = params.getAwemeId()) == null) {
                awemeId = "";
            }
            Set<String> stringSet = C431301fI.LIZ().getStringSet("brose_record_has_shown_aid", SetsKt__SetsKt.emptySet());
            stringSet.add(awemeId);
            C431301fI.LIZ().storeStringSet("brose_record_has_shown_aid", stringSet);
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            Params params2 = browseRecordTopFloatHolder.f;
            if (params2 != null && (enterFrom = params2.getEnterFrom()) != null) {
                str = enterFrom;
            }
            eventMapBuilderNewBuilder.appendParam("enter_from", str);
            Params params3 = browseRecordTopFloatHolder.f;
            if (params3 != null) {
                count = params3.getCount();
            } else {
                count = 0;
            }
            eventMapBuilderNewBuilder.appendParam("cold_start_play_cnt", count);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("click_videoplay_list_coldstart_delete", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.interaction.browserecord.adapter.BrowseRecordTopFloatHolder", "com.ss.android.ugc.aweme.interaction.browserecord.adapter.BrowseRecordTopFloatHolder", "com_ss_android_ugc_aweme_interaction_browserecord_adapter_BrowseRecordTopFloatHolder__onClick$___twin___", "(Landroid/view/View;)V", "0");
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(browseRecordTopFloatHolder.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.int1.bro3.ada.BrowseRecordTopFloatHolder", "com_ss_android_ugc_aweme_interaction_browserecord_adapter_BrowseRecordTopFloatHolder_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
