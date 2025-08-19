package com.ss.android.ugc.aweme.socialnotice.view.viewholder;

import X.C1362860lSb;
import X.C564520LyJ;
import android.content.Context;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class FansStatusHolder extends RecyclerView.ViewHolder implements View.OnClickListener {
    public final View a;
    public final Function0<Unit> b;
    public final Context c;
    public final Lazy d;
    public final Lazy e;
    public final Lazy f;
    public NoticeListType g;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes13.dex */
    public static final class NoticeListType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ NoticeListType[] $VALUES;
        public static final NoticeListType FANS;
        public static final NoticeListType NOTIFICATION;

        public static EnumEntries<NoticeListType> getEntries() {
            return $ENTRIES;
        }

        public static NoticeListType[] values() {
            return (NoticeListType[]) $VALUES.clone();
        }

        static {
            NoticeListType noticeListType = new NoticeListType("FANS", 0);
            FANS = noticeListType;
            NoticeListType noticeListType2 = new NoticeListType("NOTIFICATION", 1);
            NOTIFICATION = noticeListType2;
            NoticeListType[] noticeListTypeArr = {noticeListType, noticeListType2};
            $VALUES = noticeListTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(noticeListTypeArr);
        }

        public static NoticeListType valueOf(String str) {
            return (NoticeListType) Enum.valueOf(NoticeListType.class, str);
        }

        public NoticeListType(String str, int i) {
        }
    }

    public final TextView i2() {
        return (TextView) this.d.getValue();
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            h2(this, view);
        } else {
            OperateMonitor.onClick(view, FansStatusHolder.class.getName());
            h2(this, view);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FansStatusHolder(View view) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
        this.a = view;
        this.b = null;
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 847));
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 846));
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 845));
        C1362860lSb.LIZJ(i2());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(i2(), this);
        C564520LyJ.LIZ(i2());
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        this.c = context;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x008f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void h2(com.ss.android.ugc.aweme.socialnotice.view.viewholder.FansStatusHolder r13, android.view.View r14) {
        /*
            r13.getClass()
            r2 = 0
            if (r14 == 0) goto L94
            int r1 = r14.getId()
            r0 = 2131398066(0x7f0a8db2, float:1.8416919E38)
            if (r1 != r0) goto L94
            com.ss.android.ugc.aweme.socialnotice.view.viewholder.FansStatusHolder$NoticeListType r1 = r13.g
            com.ss.android.ugc.aweme.socialnotice.view.viewholder.FansStatusHolder$NoticeListType r0 = com.ss.android.ugc.aweme.socialnotice.view.viewholder.FansStatusHolder.NoticeListType.NOTIFICATION
            if (r1 != r0) goto L87
            android.content.Context r1 = X.C1740710vI2.LIZJ()
            java.lang.String r0 = "accessibility"
            java.lang.Object r9 = r1.getSystemService(r0)
            boolean r0 = r9 instanceof android.view.accessibility.AccessibilityManager
            if (r0 == 0) goto L87
            android.view.accessibility.AccessibilityManager r9 = (android.view.accessibility.AccessibilityManager) r9
            r4 = 0
            if (r9 == 0) goto L87
            r1 = 101307(0x18bbb, float:1.41961E-40)
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r1, r9)
            r3 = 1
            if (r0 != 0) goto L8f
            java.lang.Object[] r10 = new java.lang.Object[r3]
            java.lang.Integer r0 = java.lang.Integer.valueOf(r3)
            r10[r4] = r0
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r1, r9, r10)
            if (r0 != 0) goto L8f
            com.bytedance.helios.statichook.api.HeliosApiHook r5 = new com.bytedance.helios.statichook.api.HeliosApiHook
            r5.<init>()
            com.bytedance.helios.statichook.api.ExtraInfo r12 = new com.bytedance.helios.statichook.api.ExtraInfo
            java.lang.String r0 = "(I)Ljava/util/List;"
            r12.<init>(r4, r0)
            r0 = 671134863(0x2800b48f, float:7.14458E-15)
            r12.setHashTokenValue(r0)
            r12.psm = r4
            r6 = 101307(0x18bbb, float:1.41961E-40)
            java.lang.String r7 = "android/view/accessibility/AccessibilityManager"
            java.lang.String r8 = "getEnabledAccessibilityServiceList"
            java.lang.String r11 = "java.util.List"
            com.bytedance.helios.statichook.api.Result r1 = r5.preInvoke(r6, r7, r8, r9, r10, r11, r12)
            boolean r0 = r1.isIntercept()
            if (r0 == 0) goto L8f
            java.lang.Object r0 = r1.getReturnValue()
            java.util.List r0 = (java.util.List) r0
        L6d:
            if (r0 == 0) goto L87
            boolean r0 = r0.isEmpty()
            r0 = r0 ^ 1
            if (r0 != r3) goto L87
            android.content.Context r1 = r13.c
            r0 = 2131823516(0x7f110b9c, float:1.9279834E38)
            java.lang.String r0 = r1.getString(r0)
            com.bytedance.ies.dmt.ui.toast.DmtToast r0 = com.bytedance.ies.dmt.ui.toast.DmtToast.makeNeutralToast(r1, r0)
            r0.show()
        L87:
            kotlin.jvm.functions.Function0<kotlin.Unit> r0 = r13.b
            if (r0 == 0) goto L94
            r0.invoke()
            goto L94
        L8f:
            java.util.List r0 = r9.getEnabledAccessibilityServiceList(r3)
            goto L6d
        L94:
            X.0XNM r0 = com.bytedance.android.replay.ReplayContext.LJFF     // Catch: java.lang.Exception -> Le0
            boolean r0 = r0.LIZIZ     // Catch: java.lang.Exception -> Le0
            if (r0 == 0) goto Lec
            X.0XNL r0 = X.C0XNL.LIZLLL     // Catch: java.lang.Exception -> Le0
            boolean r0 = r0.LIZIZ()     // Catch: java.lang.Exception -> Le0
            if (r0 == 0) goto Lec
            java.lang.String r4 = defpackage.v2.LIZ()     // Catch: java.lang.Exception -> Le0
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> Le0
            r3.<init>()     // Catch: java.lang.Exception -> Le0
            long r0 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Exception -> Le0
            r3.append(r0)     // Catch: java.lang.Exception -> Le0
            java.lang.String r0 = ",2,"
            r3.append(r0)     // Catch: java.lang.Exception -> Le0
            java.lang.String r0 = r13.toString()     // Catch: java.lang.Exception -> Le0
            r3.append(r0)     // Catch: java.lang.Exception -> Le0
            r1 = 44
            r3.append(r1)     // Catch: java.lang.Exception -> Le0
            if (r14 == 0) goto Lcd
            java.lang.Class r0 = r14.getClass()     // Catch: java.lang.Exception -> Le0
            java.lang.String r2 = r0.getSimpleName()     // Catch: java.lang.Exception -> Le0
        Lcd:
            r3.append(r2)     // Catch: java.lang.Exception -> Le0
            r3.append(r1)     // Catch: java.lang.Exception -> Le0
            r3.append(r4)     // Catch: java.lang.Exception -> Le0
            java.lang.String r1 = r3.toString()     // Catch: java.lang.Exception -> Le0
            X.0PsT<java.lang.String> r0 = X.C0XNL.LIZJ     // Catch: java.lang.Exception -> Le0
            r0.LIZ(r1)     // Catch: java.lang.Exception -> Le0
            return
        Le0:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.soc.v.vie.FansStatusHolder"
            java.lang.String r2 = "com_ss_android_ugc_aweme_socialnotice_view_viewholder_FansStatusHolder_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
        Lec:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.socialnotice.view.viewholder.FansStatusHolder.h2(com.ss.android.ugc.aweme.socialnotice.view.viewholder.FansStatusHolder, android.view.View):void");
    }
}
