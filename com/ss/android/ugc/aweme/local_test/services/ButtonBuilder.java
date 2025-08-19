package com.ss.android.ugc.aweme.local_test.services;

import X.C0XNL;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public abstract class ButtonBuilder implements IPanelViewBuilder<Companion.ButtonInfo> {
    public static final Companion Companion = new Companion();

    public static final class Companion {

        public static final class ButtonInfo extends PanelItemInfo {
            public final Function0<Unit> onClick;

            public final Function0<Unit> getOnClick() {
                return this.onClick;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public ButtonInfo(Function0<Unit> onClick, String panelTitle, String desc, String author) {
                super(panelTitle, desc, author);
                Intrinsics.checkNotNullParameter(onClick, "onClick");
                Intrinsics.checkNotNullParameter(panelTitle, "panelTitle");
                Intrinsics.checkNotNullParameter(desc, "desc");
                Intrinsics.checkNotNullParameter(author, "author");
                this.onClick = onClick;
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.local_test.services.IPanelViewBuilder
    public View buildView(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        final Companion.ButtonInfo buttonInfoInitPanelInfo = initPanelInfo();
        TextView textView = new TextView(context);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView, new ViewGroup.LayoutParams(-1, -2));
        textView.setText(buttonInfoInitPanelInfo.getItemTitle());
        textView.setTextSize(14.0f);
        textView.setTextColor(ViewCompat.MEASURED_STATE_MASK);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.local_test.services.ButtonBuilder.buildView.1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                com_ss_android_ugc_aweme_local_test_services_ButtonBuilder$buildView$1_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
            }

            public final void com_ss_android_ugc_aweme_local_test_services_ButtonBuilder$buildView$1__onClick$___twin___(View view) {
                buttonInfoInitPanelInfo.getOnClick().invoke();
            }

            public static void com_ss_android_ugc_aweme_local_test_services_ButtonBuilder$buildView$1_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(AnonymousClass1 anonymousClass1, View view) {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    com_ss_android_ugc_aweme_local_test_services_ButtonBuilder$buildView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass1, view);
                } else {
                    OperateMonitor.onClick(view, anonymousClass1.getClass().getName());
                    com_ss_android_ugc_aweme_local_test_services_ButtonBuilder$buildView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass1, view);
                }
            }

            public static void com_ss_android_ugc_aweme_local_test_services_ButtonBuilder$buildView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(AnonymousClass1 anonymousClass1, View view) {
                String simpleName;
                anonymousClass1.com_ss_android_ugc_aweme_local_test_services_ButtonBuilder$buildView$1__onClick$___twin___(view);
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(anonymousClass1.toString());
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
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.loc.ser.ButtonBuilder$buildView$1", "com_ss_android_ugc_aweme_local_test_services_ButtonBuilder$buildView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        return textView;
    }
}
