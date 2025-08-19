package com.ss.android.ugc.aweme.refactor.clipboard;

import X.AbstractC2246591Cpi;
import X.C0XNL;
import Y.ATListenerS448S0200000_20;
import android.content.Context;
import android.graphics.Typeface;
import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.ug.expore.diafrequency.DialogFrequencyServiceImpl;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.example.ug.explore.api.DialogKey;
import com.example.ug.explore.api.IDialogFrequencyService;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.share.ShareProxyService;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS378S0000000_20;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes14.dex */
public final class TopClipboardPermissionDialog extends AbstractC2246591Cpi {
    public static Function1<? super Boolean, Unit> l = AFLambdaS378S0000000_20.get$arr$(182);
    public final Context i;
    public boolean j;
    public final Lazy k;

    @Override // X.AbstractC2246591Cpi
    public final View LIZIZ() {
        Object value = this.k.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (View) value;
    }

    @Override // X.AbstractC2246591Cpi
    public final void LJIIIZ() {
        super.LJIIIZ();
        if (!this.j) {
            l.invoke(Boolean.FALSE);
        }
    }

    @Override // X.AbstractC2246591Cpi
    public final void LJIIJ() {
        this.b = true;
        IDialogFrequencyService iDialogFrequencyServiceLIZLLL = DialogFrequencyServiceImpl.LIZLLL();
        if (iDialogFrequencyServiceLIZLLL != null) {
            iDialogFrequencyServiceLIZLLL.LIZJ(DialogKey.DIALOG_CLIPBOARD_READ_PERMISSION);
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("clipboard_permission_guide_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.refactor.clipboard.TopClipboardPermissionDialog", "com.ss.android.ugc.aweme.refactor.clipboard.TopClipboardPermissionDialog", "mobTopClipboardDialogShow", "()V", "0");
    }

    @Override // X.AbstractC2246591Cpi
    public final void LJIIIIZZ() {
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(LIZIZ(), new ATListenerS448S0200000_20(new Ref.FloatRef(), this, 0));
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LIZIZ(), R.id.nv2);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.refactor.clipboard.TopClipboardPermissionDialog$onBind$2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, TopClipboardPermissionDialog$onBind$2.class.getName());
                    LIZ(this, view);
                }
            }

            public static void LIZ(TopClipboardPermissionDialog$onBind$2 topClipboardPermissionDialog$onBind$2, View view) {
                String simpleName;
                topClipboardPermissionDialog$onBind$2.a.LIZ(true);
                topClipboardPermissionDialog$onBind$2.a.getClass();
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("enter_from", "");
                eventMapBuilderNewBuilder.appendParam("target", "open");
                TrackerAttributionWrapper.mobClickHelperOnEventV3("clipboard_permission_guide_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.refactor.clipboard.TopClipboardPermissionDialog", "com.ss.android.ugc.aweme.refactor.clipboard.TopClipboardPermissionDialog", "mobTopClipboardDialogClick", "()V", "0");
                topClipboardPermissionDialog$onBind$2.a.j = true;
                ShareProxyService.extService().LIZ(-1, "feed_popup", AFLambdaS378S0000000_20.get$arr$(183));
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(topClipboardPermissionDialog$onBind$2.toString());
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
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.re.cli7.TopClipboardPermissionDialog$onBind$2", "com_ss_android_ugc_aweme_refactor_clipboard_TopClipboardPermissionDialog$onBind$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.i.getResources(), R.color.__res_0x7f060941));
        textView.setTypeface(Typeface.DEFAULT_BOLD);
        TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LIZIZ(), R.id.v3u);
        if (textView2 != null) {
            textView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.i.getResources(), R.color.TextReverse));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TopClipboardPermissionDialog(Context context) {
        super("TopClipboardPermissionDialog");
        Intrinsics.checkNotNullParameter(context, "context");
        this.i = context;
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 642));
    }
}
