package com.ss.android.ugc.aweme.notification.general;

import X.C15A9;
import X.InterfaceC205156159j;
import android.text.method.LinkMovementMethod;
import android.view.View;
import android.view.ViewStub;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.notification.ab.GeneralNoticeMigrationConfigExperiment;
import com.ss.android.ugc.aweme.notification.ab.GeneralNoticeOrderMigrationExperiment;
import com.ss.android.ugc.aweme.notification.adapter.general.GeneralNotificationFoldAdapter;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.exview.ExViewStub;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS872S0100000_41;
import kotlin.jvm.internal.ALambdaS925S0100000_41;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class FoldNoticeViewHolder extends RecyclerView.ViewHolder {
    public final Lazy a;
    public InterfaceC205156159j b;
    public final C15A9 c;
    public final GeneralNotificationFoldAdapter d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r2v1, types: [X.15A9] */
    public FoldNoticeViewHolder(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Lazy lazy = LazyKt__LazyJVMKt.lazy(new ALambdaS872S0100000_41(itemView, 196));
        this.a = lazy;
        GeneralNotificationFoldAdapter generalNotificationFoldAdapter = new GeneralNotificationFoldAdapter();
        this.d = generalNotificationFoldAdapter;
        Object value = lazy.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        RecyclerView recyclerView = (RecyclerView) value;
        recyclerView.setLayoutManager(new LinearLayoutManager(itemView.getContext(), 0, false));
        generalNotificationFoldAdapter.c = new ALambdaS925S0100000_41(this, 64);
        recyclerView.setAdapter(generalNotificationFoldAdapter);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._4r0_res_0x7f0ac77c);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.c = new ExViewStub((ViewStub) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById) { // from class: X.15A9
            public ImageView a;
            public DmtTextView b;

            @Override // com.ss.android.ugc.exview.ExViewStub
            public final int layoutDesc() {
                return R.layout.__res_0x7f0d053d;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(viewStub);
                Intrinsics.checkNotNullParameter(viewStub, "viewStub");
            }

            @Override // com.ss.android.ugc.exview.ExViewStub
            public final void init(View parentView) {
                final String strLIZLLL;
                int iIntValue;
                Integer numLJ;
                Intrinsics.checkNotNullParameter(parentView, "parentView");
                C1920130zxQ c1920130zxQLIZIZ = ((C1920140zxR) GeneralNoticeMigrationConfigExperiment.LIZIZ.getValue()).LIZIZ();
                final String strRelease = "general_notice_migration_order";
                if (!GeneralNoticeOrderMigrationExperiment.LIZ()) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("general_notice_migration_order");
                    if (c1920130zxQLIZIZ != null && (numLJ = c1920130zxQLIZIZ.LJ()) != null) {
                        iIntValue = numLJ.intValue();
                    } else {
                        iIntValue = 0;
                    }
                    sb.append(iIntValue);
                    strRelease = StringBuilderCache.release(sb);
                }
                String strLIZJ = null;
                if (GeneralNoticeOrderMigrationExperiment.LIZ()) {
                    AhaUtil.Companion.getClass();
                    strLIZLLL = C817760Vvn.LJFF(R.string.__res_0x7f110b80);
                } else if (c1920130zxQLIZIZ != null) {
                    strLIZLLL = c1920130zxQLIZIZ.LIZLLL();
                } else {
                    strLIZLLL = null;
                }
                if (GeneralNoticeOrderMigrationExperiment.LIZ()) {
                    AhaUtil.Companion.getClass();
                    strLIZJ = C817760Vvn.LJFF(R.string.__res_0x7f110b7d);
                } else if (c1920130zxQLIZIZ != null) {
                    strLIZJ = c1920130zxQLIZIZ.LIZJ();
                }
                TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parentView, R.id.tv_title);
                if (textView != null) {
                    textView.setText(strLIZLLL);
                }
                DmtTextView dmtTextView = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parentView, R.id.tv_content);
                this.b = dmtTextView;
                if (dmtTextView != null) {
                    dmtTextView.setMovementMethod(LinkMovementMethod.getInstance());
                }
                DmtTextView dmtTextView2 = this.b;
                if (dmtTextView2 != null) {
                    dmtTextView2.setText(strLIZJ);
                }
                this.a = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parentView, R.id.iv_close);
                int iDip2Px = (int) UIUtils.dip2Px(C1740710vI2.LIZJ(), 6.0f);
                AhaUtil.Companion.getClass();
                ImageView view = this.a;
                Intrinsics.checkNotNull(view);
                int i = -iDip2Px;
                Intrinsics.checkNotNullParameter(view, "view");
                UIUtils.expandClickRegion(view, i, i, iDip2Px, iDip2Px);
                ImageView imageView = this.a;
                if (imageView != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new View.OnClickListener() { // from class: X.0crk
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            ViewEventTracker.onViewClick(view2);
                            if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                                LIZ(this, view2);
                            } else {
                                OperateMonitor.onClick(view2, ViewOnClickListenerC1032490crk.class.getName());
                                LIZ(this, view2);
                            }
                        }

                        public static void LIZ(ViewOnClickListenerC1032490crk viewOnClickListenerC1032490crk, View view2) {
                            String simpleName;
                            viewOnClickListenerC1032490crk.a.setVisibility(8);
                            int i2 = C1070400dqt.LIZ;
                            C1070400dqt.LIZIZ(strRelease);
                            C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
                            c1849320y7D.LJJIFFI("card_name", strLIZLLL);
                            c1849320y7D.LJJIFFI("delete_method", "click_cross");
                            C1866710yZG.LJFF("message_move_notice_delete", c1849320y7D.builder());
                            try {
                                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                    String strLIZ = v2.LIZ();
                                    StringBuilder sb2 = new StringBuilder();
                                    sb2.append(System.currentTimeMillis());
                                    sb2.append(",2,");
                                    sb2.append(viewOnClickListenerC1032490crk.toString());
                                    sb2.append(',');
                                    if (view2 == null) {
                                        simpleName = null;
                                    } else {
                                        simpleName = view2.getClass().getSimpleName();
                                    }
                                    sb2.append(simpleName);
                                    sb2.append(',');
                                    sb2.append(strLIZ);
                                    C0XNL.LIZJ.LIZ(sb2.toString());
                                }
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.no.fra.GeneralNoticeMigrationViewStub$init$1", "com_ss_android_ugc_aweme_notification_fragment_GeneralNoticeMigrationViewStub$init$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                            }
                        }
                    });
                }
                C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
                c1849320y7D.LJJIFFI("card_name", strLIZLLL);
                C1866710yZG.LJFF("message_move_notice_show", c1849320y7D.builder());
            }
        };
    }
}
