package com.ss.android.ugc.aweme.privacy.permissionpanel;

import X.AbstractC2255761DAt;
import X.C1300700jqL;
import X.C19362310iI;
import X.C2255741DAr;
import X.InterfaceC823830WDi;
import Y.ACListenerS75S0100000_38;
import android.graphics.Typeface;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.abmock.SettingsManager;
import com.im.infra.utils.DuxUnitExtensionKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.experiment.FriendsDailyPublishPageSupportPermissionDialogSubtitle;
import com.ss.android.ugc.aweme.privacy.experminent.PermissionPanelPCEntranceExperiment;
import com.ss.android.ugc.aweme.privacy.permissionpanel.module.ContentModule;
import com.ss.android.ugc.aweme.privacy.permissionpanel.module.PermissionGroupModule;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS879S0100000_48;
import kotlin.jvm.internal.ALambdaS932S0100000_48;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class PermissionPanel implements InterfaceC823830WDi {
    public static final /* synthetic */ int LJII = 0;
    public final PermissionPanelParams LIZ;
    public final Lazy LIZIZ;
    public final Lazy LIZJ;
    public final Lazy LIZLLL;
    public final Lazy LJ;
    public final Lazy LJFF;
    public final C2255741DAr LJI;

    @Override // X.C0WTE
    public final void onActivityCreated() {
    }

    @Override // X.C0WTE
    public final void onDestroyView() {
        onDestroyView();
    }

    @Override // X.C0WTE
    public final void onDismiss() {
        getClass();
    }

    @Override // X.C0WTE
    public final void onStart() {
        onStart();
    }

    @Override // X.C0WTE
    public final void onStop() {
        onStop();
    }

    public final C1300700jqL LIZJ() {
        return (C1300700jqL) this.LIZIZ.getValue();
    }

    @Override // X.C0WTE
    public final void onCreate() {
        C1300700jqL c1300700jqLLIZJ = LIZJ();
        if (c1300700jqLLIZJ != null) {
            c1300700jqLLIZJ.Yk1(this.LIZ.getInitPermission());
        }
        this.LIZ.getPanelContext().LIZIZ = new ALambdaS932S0100000_48(this, 345);
        onCreate();
        if (C19362310iI.LIZIZ.LJIIIIZZ()) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", this.LIZ.getScene().getValue());
            eventMapBuilderNewBuilder.appendParam("is_new_story", Boolean.valueOf(this.LIZ.isStory()));
            eventMapBuilderNewBuilder.appendParam("publish", Boolean.valueOf(this.LIZ.isPublishScene()));
            TrackerAttributionWrapper.mobClickHelperOnEventV3("privacy_panel_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.privacy.permissionpanel.PermissionPanel", "com.ss.android.ugc.aweme.privacy.permissionpanel.PermissionPanel", "mobShowEvent", "()V", "0");
        }
    }

    @Override // X.C0WTE
    public final void onViewCreated(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.root_view);
        C2255741DAr c2255741DAr = this.LJI;
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        c2255741DAr.onViewCreated(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
    }

    /* JADX WARN: Type inference failed for: r0v11, types: [X.1DAr] */
    public PermissionPanel(final PermissionPanelParams panelParams) {
        Intrinsics.checkNotNullParameter(panelParams, "panelParams");
        this.LIZ = panelParams;
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS879S0100000_48(this, 429));
        this.LIZJ = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS879S0100000_48(this, 426));
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS879S0100000_48(this, 428));
        this.LJ = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS879S0100000_48(this, 430));
        this.LJFF = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS879S0100000_48(this, 427));
        this.LJI = new AbstractC2255761DAt(panelParams) { // from class: X.1DAr
            @Override // X.AbstractC2255671DAk
            public final int LIZJ() {
                return R.layout.__res_0x7f0d29f2;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                new PermissionGroupModule(panelParams) { // from class: X.1DAt
                    public View LIZJ;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(panelParams);
                        Intrinsics.checkNotNullParameter(panelParams, "params");
                    }

                    @Override // X.AbstractC2255671DAk, X.C0WTE
                    public final void onViewCreated(View view) throws Throwable {
                        Intrinsics.checkNotNullParameter(view, "view");
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(view.getContext()), LIZJ(), (ViewGroup) view, true);
                        this.LIZJ = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
                        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null) {
                            LIZLLL(new ALambdaS932S0100000_48(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, 364));
                        }
                    }
                };
                Intrinsics.checkNotNullParameter(panelParams, "params");
                LJ(new AbstractC2255671DAk(panelParams) { // from class: X.1DAq
                    public View LIZIZ;

                    @Override // X.AbstractC2255671DAk
                    public final int LIZJ() {
                        throw null;
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(panelParams);
                        Intrinsics.checkNotNullParameter(panelParams, "params");
                    }

                    @Override // X.AbstractC2255671DAk, X.C0WTE
                    public final void onViewCreated(View view) {
                        TextView textView;
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
                        String stringValue;
                        TextView textView2;
                        TextView textView3;
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
                        View view2;
                        DuxTextView duxTextView;
                        LinearLayout.LayoutParams layoutParams;
                        Intrinsics.checkNotNullParameter(view, "view");
                        this.LIZIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(view.getContext()), R.layout.__res_0x7f0d29f0, (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.s_z), true);
                        if (this.LIZ.getNeedShowHeaderText() && (view2 = this.LIZIZ) != null && (duxTextView = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.s_o)) != null) {
                            duxTextView.setVisibility(0);
                            duxTextView.setText("谁可以看");
                            ViewGroup.LayoutParams layoutParams2 = duxTextView.getLayoutParams();
                            if ((layoutParams2 instanceof LinearLayout.LayoutParams) && (layoutParams = (LinearLayout.LayoutParams) layoutParams2) != null) {
                                layoutParams.gravity = 1;
                                layoutParams.leftMargin = 0;
                                layoutParams.topMargin = (int) DuxUnitExtensionKt.LJ(8);
                            }
                            duxTextView.setTextSize(17.0f);
                            duxTextView.setTypeface(Typeface.defaultFromStyle(1));
                            duxTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(duxTextView.getContext(), R.color.TextPrimary));
                        }
                        if (this.LIZ.getNeedShowPanelDescription()) {
                            View view3 = this.LIZIZ;
                            if (view3 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.s2c)) != null) {
                                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.setVisibility(0);
                            }
                            View view4 = this.LIZIZ;
                            if (view4 != null && (textView3 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id.s2b)) != null) {
                                textView3.setText((String) FriendsDailyPublishPageSupportPermissionDialogSubtitle.LIZ.getValue());
                            }
                        } else {
                            View view5 = this.LIZIZ;
                            if (view5 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view5, R.id.s2c)) != null) {
                                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
                            }
                            View view6 = this.LIZIZ;
                            if (view6 != null && (textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view6, R.id.s2b)) != null) {
                                textView.setText((CharSequence) null);
                            }
                        }
                        if (this.LIZ.getNeedShowPanelTitle()) {
                            if (this.LIZ.isStory()) {
                                stringValue = AnonymousClass1164.LIZIZ.replaceBrand(SettingsManager.getInstance().getStringValue("permission_dialog_title_story_aweme", "修改{social_brand}权限"), null);
                            } else if (this.LIZ.isMoment()) {
                                AnonymousClass1164 anonymousClass1164 = AnonymousClass1164.LIZIZ;
                                stringValue = anonymousClass1164.replaceBrand(SettingsManager.getInstance().getStringValue("permission_dialog_title_moment_aweme", "修改{social_brand}权限"), anonymousClass1164.getDefaultMapForMoment());
                            } else {
                                stringValue = SettingsManager.getInstance().getStringValue("permission_dialog_title_normal_aweme", "修改作品权限");
                                Intrinsics.checkNotNullExpressionValue(stringValue, "getStringValue(...)");
                            }
                            View view7 = this.LIZIZ;
                            if (view7 != null && (textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view7, R.id.s_p)) != null) {
                                textView2.setVisibility(0);
                                textView2.setText(stringValue);
                                return;
                            }
                            return;
                        }
                        View view8 = this.LIZIZ;
                        if (view8 == null || (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view8, R.id.s_p)) == null) {
                            return;
                        }
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(8);
                    }
                });
                LJ(new ContentModule(panelParams) { // from class: X.1DAu
                    @Override // X.AbstractC2255671DAk
                    public final int LIZJ() {
                        throw null;
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(panelParams);
                        Intrinsics.checkNotNullParameter(panelParams, "params");
                    }
                });
                LJ(new AbstractC2255671DAk(panelParams) { // from class: X.10JR
                    @Override // X.AbstractC2255671DAk
                    public final int LIZJ() {
                        throw null;
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(panelParams);
                        Intrinsics.checkNotNullParameter(panelParams, "params");
                    }

                    @Override // X.AbstractC2255671DAk, X.C0WTE
                    public final void onViewCreated(View view) throws Throwable {
                        Intrinsics.checkNotNullParameter(view, "view");
                        if (this.LIZ.isConsumerScene() && PermissionPanelPCEntranceExperiment.LIZ()) {
                            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(view.getContext()), R.layout.__res_0x7f0d29ef, (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.s_y), true);
                            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.a_x_res_0x7f0a0c61);
                            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
                            }
                            TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.b_q_res_0x7f0a12b8);
                            if (textView != null) {
                                String stringValue = SettingsManager.getInstance().getStringValue("modify_privacy_pc_guide_text", "批量修改作品权限，去");
                                Intrinsics.checkNotNullExpressionValue(stringValue, "getStringValue(...)");
                                textView.setText(stringValue);
                            }
                            TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.b_o_res_0x7f0a12b6);
                            if (textView2 != null) {
                                String stringValue2 = SettingsManager.getInstance().getStringValue("modify_privacy_pc_guide_link", "电脑端管理");
                                Intrinsics.checkNotNullExpressionValue(stringValue2, "getStringValue(...)");
                                textView2.setText(stringValue2);
                            }
                            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.b_o_res_0x7f0a12b6);
                            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, new ACListenerS75S0100000_38(this, 22));
                            }
                            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                            eventMapBuilderNewBuilder.appendParam("enter_from_merge", "post");
                            eventMapBuilderNewBuilder.appendParam("enter_method", "permission_setting");
                            TrackerAttributionWrapper.mobClickHelperOnEventV3("manage_on_pc_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.privacy.permissionpanel.module.FooterModule", "com.ss.android.ugc.aweme.privacy.permissionpanel.module.FooterModule", "mobGuideShow", "()V", "0");
                        }
                    }
                });
            }
        };
    }

    /* JADX WARN: Removed duplicated region for block: B:159:0x032f  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x01df  */
    @Override // X.InterfaceC823830WDi
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(com.ss.android.ugc.aweme.privacy.permissionpanel.PermissionDialogExitWay r9) {
        /*
            Method dump skipped, instructions count: 848
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.privacy.permissionpanel.PermissionPanel.LIZIZ(com.ss.android.ugc.aweme.privacy.permissionpanel.PermissionDialogExitWay):void");
    }
}
