package com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.subtabs;

import X.C0FTY;
import X.C1740710vI2;
import X.C1748690vUu;
import X.C1861530yQu;
import X.C514950K1i;
import X.InterfaceC1728110uxi;
import X.InterfaceC1857730yKm;
import X.InterfaceC2276871DxS;
import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.button.DuxButton;
import com.bytedance.dux.popupNotice.DuxPopupNotice;
import com.bytedance.dux.tools.ContextExtKt;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultStatus;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.im.core.model.metrics.TraceLog;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.BaseSessionListLogic;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.SessionListState;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.SessionListUI;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.rips.BasicRipsLogic;
import com.ss.android.ugc.aweme.rips.RipsLiveDataDslKt;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS378S0000000_20;
import kotlin.jvm.internal.ALambdaS920S0100000_36;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;

/* loaded from: classes31.dex */
public final class HighIntentionLabelTabListUI extends SessionListUI implements InterfaceC2276871DxS {
    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.SessionListUI, com.ss.android.ugc.aweme.rips.RipsUI, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.SessionListUI, X.InterfaceC2276871DxS
    public String scopeName() {
        return "110";
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.SessionListUI, com.ss.android.ugc.aweme.rips.RipsUI
    public /* bridge */ /* synthetic */ BasicRipsLogic provideLogic() {
        return provideLogic();
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.SessionListUI, com.ss.android.ugc.aweme.rips.RipsUI
    public BaseSessionListLogic provideLogic() {
        return new HighIntentionTabSessionListLogic(getInjectionAware());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HighIntentionLabelTabListUI(InterfaceC1728110uxi ripsContext) {
        super(ripsContext, null);
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.SessionListUI
    public void injectAfterSessionItems(List<? extends InterfaceC1857730yKm> items) {
        Intrinsics.checkNotNullParameter(items, "items");
        super.injectAfterSessionItems(items);
        if (C1861530yQu.LIZ() && !getLogic().checkHasData(C1748690vUu.LIZIZ(items))) {
            ((ArrayList) getMAdapter().I).clear();
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.SessionListUI
    public void injectEmptyViewParams(DmtDefaultStatus.Builder emptyBuilder) {
        Intrinsics.checkNotNullParameter(emptyBuilder, "emptyBuilder");
        super.injectEmptyViewParams(emptyBuilder);
        emptyBuilder.LJFF(C1740710vI2.LIZJ().getString(R.string.__res_0x7f114263));
        emptyBuilder.LIZJ(C1740710vI2.LIZJ().getString(R.string.__res_0x7f114264));
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.SessionListUI, com.ss.android.ugc.aweme.rips.RipsUI
    public void onViewCreated(View myView) {
        Intrinsics.checkNotNullParameter(myView, "myView");
        super.onViewCreated(myView);
        myView.setPadding(0, UnitUtils.dp2px(8.0d), 0, 0);
        ((ViewGroup) myView).setClipToPadding(false);
        if (C1861530yQu.LIZ()) {
            RipsLiveDataDslKt.LJ(getUiState(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.subtabs.HighIntentionLabelTabListUI.onViewCreated.1
                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj) {
                    return ((SessionListState) obj).f;
                }
            }, new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.subtabs.HighIntentionLabelTabListUI.onViewCreated.2
                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj) {
                    return ((SessionListState) obj).g;
                }
            }).observe(getLifecycleOwner(), new C514950K1i(new ALambdaS920S0100000_36(this, 295)));
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.SessionListUI
    public void setEmptyViewStatus(String from, TraceLog traceLog) {
        Intrinsics.checkNotNullParameter(from, "from");
        if (C1861530yQu.LIZ()) {
            if (getLogic().checkHasData(C1748690vUu.LIZIZ(getMAdapter().f10752O))) {
                DmtStatusView mStatusView = getMStatusView();
                if (mStatusView != null) {
                    mStatusView.setVisibility(8);
                    return;
                }
                return;
            }
            DmtStatusView mStatusView2 = getMStatusView();
            if (mStatusView2 == null) {
                return;
            }
            mStatusView2.showEmpty();
            return;
        }
        super.setEmptyViewStatus("", traceLog);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.SessionListUI, com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.SessionListUIApi
    public void showRemoveTips(final int i, final C0FTY data) {
        Intrinsics.checkNotNullParameter(data, "data");
        super.showRemoveTips(i, data);
        final Activity activityLIZ = ContextExtKt.LIZ(getContext());
        if (activityLIZ != null) {
            DuxPopupNotice.Companion companion = DuxPopupNotice.Companion;
            final DuxPopupNotice.Builder builder = new DuxPopupNotice.Builder(activityLIZ, PlatformAbility.LIZIZ.getCommonFeed().LJIILJJIL());
            builder.setLeftIconAttrs(AFLambdaS378S0000000_20.get$arr$(156));
            builder.setLeftTitle(activityLIZ.getString(R.string.__res_0x7f113ee7));
            builder.setOutsideTouchable(true);
            builder.setRightTextAttrs(new Function1<DuxButton, Unit>() { // from class: com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.subtabs.HighIntentionLabelTabListUI$showRemoveTips$1$1$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(DuxButton duxButton) {
                    DuxButton duxButton2 = duxButton;
                    Intrinsics.checkNotNullParameter(duxButton2, "<this>");
                    duxButton2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(duxButton2.getContext(), R.color.__res_0x7f0601d7));
                    duxButton2.setText(activityLIZ.getString(R.string.__res_0x7f1148a6));
                    final DuxPopupNotice.Builder builder2 = builder;
                    final HighIntentionLabelTabListUI highIntentionLabelTabListUI = this;
                    final int i2 = i;
                    final C0FTY c0fty = data;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxButton2, new View.OnClickListener() { // from class: X.0M0p
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            ViewEventTracker.onViewClick(view);
                            if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                                LIZ(this, view);
                            } else {
                                OperateMonitor.onClick(view, ViewOnClickListenerC565720M0p.class.getName());
                                LIZ(this, view);
                            }
                        }

                        public static void LIZ(ViewOnClickListenerC565720M0p viewOnClickListenerC565720M0p, View view) {
                            DuxPopupNotice popupNoticeDelegate = builder2.getPopupNoticeDelegate();
                            String simpleName = null;
                            if (popupNoticeDelegate != null) {
                                popupNoticeDelegate.hide(DuxPopupNotice.HideReason.HIDE_MANUAL);
                            }
                            highIntentionLabelTabListUI.getLogic().recallRemove(i2, c0fty);
                            try {
                                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                    String strLIZ = v2.LIZ();
                                    StringBuilder sb = new StringBuilder();
                                    sb.append(System.currentTimeMillis());
                                    sb.append(",2,");
                                    sb.append(viewOnClickListenerC565720M0p.toString());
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
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.mod.ses.ri.lis.subtabs.HighIntentionLabelTabListUI$showRemoveTips$1$1$2$1", "com_ss_android_ugc_aweme_im_sdk_module_session_rips_list_subtabs_HighIntentionLabelTabListUI$showRemoveTips$1$1$2$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                            }
                        }
                    });
                    return Unit.INSTANCE;
                }
            });
            builder.build().show();
        }
    }
}
