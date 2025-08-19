package com.bytedance.ies.ugc.aweme.classroom.lesson.viewholder.outline;

import X.C842420WuT;
import X.C844330WxY;
import Y.ACListenerS21S0200000_8;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aweme.classroom.bean.ServiceEntrance;
import com.ss.android.ugc.aweme.R;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS839S0100000_8;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class TrialCourseServiceViewHolder extends C842420WuT<C844330WxY> {
    public final Lazy c;
    public C844330WxY d;

    @Override // com.bytedance.ies.ezlist.adapter.multi.holder.EzViewHolder
    public final void onResume() {
        super.onResume();
        h2(false);
    }

    public TrialCourseServiceViewHolder() {
        super(R.layout.__res_0x7f0d06b0);
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS839S0100000_8(this, 73));
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0030  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void h2(boolean r6) {
        /*
            r5 = this;
            X.0WxY r0 = r5.d
            if (r0 == 0) goto L90
            java.util.List<com.bytedance.ies.ugc.aweme.classroom.bean.ServiceEntrance> r0 = r0.LIZ
            if (r0 == 0) goto L90
            java.lang.Object r0 = kotlin.collections.CollectionsKt.firstOrNull(r0)
            com.bytedance.ies.ugc.aweme.classroom.bean.ServiceEntrance r0 = (com.bytedance.ies.ugc.aweme.classroom.bean.ServiceEntrance) r0
            if (r0 == 0) goto L90
            java.lang.String r2 = r0.getServiceType()
            if (r2 == 0) goto L30
            int r1 = r2.hashCode()
            r0 = 3364(0xd24, float:4.714E-42)
            if (r1 == r0) goto L4f
            r0 = 106434956(0x658118c, float:4.0637976E-35)
            if (r1 == r0) goto L44
            r0 = 299066663(0x11d36527, float:3.335227E-28)
            if (r1 != r0) goto L30
            java.lang.String r3 = "material"
            boolean r0 = r2.equals(r3)
            if (r0 != 0) goto L32
        L30:
            java.lang.String r3 = ""
        L32:
            if (r6 == 0) goto L41
            java.lang.String r2 = "click"
        L36:
            X.0WwY r0 = r5.getRootViewModel()
            java.util.HashMap r0 = r0.Zk1()
            if (r0 == 0) goto L60
            goto L5a
        L41:
            java.lang.String r2 = "show"
            goto L36
        L44:
            java.lang.String r0 = "paper"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L30
            java.lang.String r3 = "homework"
            goto L32
        L4f:
            java.lang.String r0 = "im"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L30
            java.lang.String r3 = "group_chat"
            goto L32
        L5a:
            org.json.JSONObject r1 = new org.json.JSONObject     // Catch: org.json.JSONException -> L75
            r1.<init>(r0)     // Catch: org.json.JSONException -> L75
            goto L65
        L60:
            org.json.JSONObject r1 = new org.json.JSONObject     // Catch: org.json.JSONException -> L75
            r1.<init>()     // Catch: org.json.JSONException -> L75
        L65:
            java.lang.String r0 = "event_type"
            r1.put(r0, r2)     // Catch: org.json.JSONException -> L75
            java.lang.String r0 = "service_type"
            r1.put(r0, r3)     // Catch: org.json.JSONException -> L75
            java.lang.String r0 = "ep_trial_service_popup"
            X.C843850Wwm.LIZIZ(r0, r1)     // Catch: org.json.JSONException -> L75
            return
        L75:
            r4 = move-exception
            java.lang.String r3 = "org/json/JSONException"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.b.ie.u.aw.cla.mob.h.ept"
            java.lang.String r0 = "leptri2serpop"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            java.lang.String r1 = "error in logEpTrialServicePopup "
            java.lang.String r0 = r4.getLocalizedMessage()
            java.lang.String r1 = O.O.C(r1, r0)
            java.lang.String r0 = "ClassroomMob"
            X.C844080Wx9.LIZIZ(r0, r1)
        L90:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.ugc.aweme.classroom.lesson.viewholder.outline.TrialCourseServiceViewHolder.h2(boolean):void");
    }

    @Override // com.bytedance.ies.ezlist.adapter.multi.holder.EzViewHolder
    public final void onBind(Object obj, int i, List list) {
        C844330WxY item = (C844330WxY) obj;
        Intrinsics.checkNotNullParameter(item, "item");
        this.d = item;
        super.onBind(item, i, list);
        ServiceEntrance serviceEntrance = (ServiceEntrance) CollectionsKt___CollectionsKt.firstOrNull((List) item.LIZ);
        if (serviceEntrance != null) {
            ((TextView) this.c.getValue()).setText(serviceEntrance.getTitle());
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.itemView, new ACListenerS21S0200000_8(serviceEntrance, this, 3));
        }
    }
}
