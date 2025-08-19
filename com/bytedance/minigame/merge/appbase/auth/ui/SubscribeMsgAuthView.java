package com.bytedance.minigame.merge.appbase.auth.ui;

import X.C0JM9;
import X.C0XNL;
import X.C680070QfC;
import android.app.Activity;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bdp.appbase.auth.ui.entity.AuthViewProperty;
import com.bytedance.bdp.appbase.auth.ui.entity.PermissionInfoEntity;
import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.minigame.merge.appbase.auth.ui.view.CheckItemView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes9.dex */
public final class SubscribeMsgAuthView extends BaseAuthView {
    public LinearLayout mLlTemplateLayout;
    public TextView mTvPermissionDesc;
    public TextView mTvPermissionName;

    /* JADX WARN: Type inference failed for: r1v2, types: [T, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v3, types: [T, X.0JM9, java.lang.Object] */
    private final void initView() {
        if (!this.property.permissionInfo.isEmpty()) {
            final PermissionInfoEntity permissionInfoEntity = this.property.permissionInfo.get(0);
            SandboxJsonObject sandboxJsonObject = permissionInfoEntity.extraData;
            if (sandboxJsonObject == null) {
                return;
            }
            final Ref.ObjectRef objectRef = new Ref.ObjectRef();
            ?? r1 = sandboxJsonObject.get("subscribe_entity");
            objectRef.element = r1;
            if (r1 != 0 && (r1 instanceof C0JM9)) {
                Intrinsics.checkNotNull(r1, "null cannot be cast to non-null type com.minigame.merge.miniapp.subscribe.data.MiniGameSubscribeMessageEntity.Request");
                ?? r12 = (C0JM9) r1;
                objectRef.element = r12;
                r12.getClass();
                LinearLayout linearLayout = null;
                boolean zAreEqual = Intrinsics.areEqual((Object) null, "permanent");
                objectRef.element.getClass();
                objectRef.element.getClass();
                objectRef.element.getClass();
                TextView textView = this.mTvPermissionName;
                if (textView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mTvPermissionName");
                    textView = null;
                }
                textView.setText("");
                if (TextUtils.isEmpty(null)) {
                    TextView textView2 = this.mTvPermissionDesc;
                    if (textView2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mTvPermissionDesc");
                        textView2 = null;
                    }
                    textView2.setVisibility(8);
                } else {
                    TextView textView3 = this.mTvPermissionDesc;
                    if (textView3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mTvPermissionDesc");
                        textView3 = null;
                    }
                    textView3.setText((CharSequence) null);
                    TextView textView4 = this.mTvPermissionDesc;
                    if (textView4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mTvPermissionDesc");
                        textView4 = null;
                    }
                    UIUtils.setTopMargin(textView4, com.bytedance.bdp.bdpbase.util.UIUtils.dip2Px(this.activity, 4.0f));
                }
                getMRememberChoiceCb().setChecked(false);
                final ArrayList arrayList = new ArrayList();
                final SandboxJsonObject sandboxJsonObject2 = new SandboxJsonObject();
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(getMAllowButton(), new View.OnClickListener() { // from class: com.bytedance.minigame.merge.appbase.auth.ui.SubscribeMsgAuthView.initView.1
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        ViewEventTracker.onViewClick(view);
                        com_bytedance_minigame_merge_appbase_auth_ui_SubscribeMsgAuthView$initView$1_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
                    }

                    public final void com_bytedance_minigame_merge_appbase_auth_ui_SubscribeMsgAuthView$initView$1__onClick$___twin___(View view) {
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        Iterator<CheckItemView> it = arrayList.iterator();
                        while (it.hasNext()) {
                            CheckItemView next = it.next();
                            Object tag = next.getTag();
                            Intrinsics.checkNotNull(tag, "null cannot be cast to non-null type kotlin.String");
                            linkedHashMap.put(tag, Boolean.valueOf(next.isChecked()));
                        }
                        this.getMRememberChoiceCb().isChecked();
                        objectRef.element.getClass();
                        new C680070QfC(linkedHashMap);
                        throw null;
                    }

                    public static void com_bytedance_minigame_merge_appbase_auth_ui_SubscribeMsgAuthView$initView$1_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(AnonymousClass1 anonymousClass1, View view) {
                        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                            com_bytedance_minigame_merge_appbase_auth_ui_SubscribeMsgAuthView$initView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass1, view);
                        } else {
                            OperateMonitor.onClick(view, anonymousClass1.getClass().getName());
                            com_bytedance_minigame_merge_appbase_auth_ui_SubscribeMsgAuthView$initView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass1, view);
                        }
                    }

                    public static void com_bytedance_minigame_merge_appbase_auth_ui_SubscribeMsgAuthView$initView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(AnonymousClass1 anonymousClass1, View view) {
                        String simpleName;
                        anonymousClass1.com_bytedance_minigame_merge_appbase_auth_ui_SubscribeMsgAuthView$initView$1__onClick$___twin___(view);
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
                            CatcherTrace.reportThrowable(e, "c.b.mi.me.app.aut.ui.SubscribeMsgAuthView$initView$1", "com_bytedance_minigame_merge_appbase_auth_ui_SubscribeMsgAuthView$initView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    }
                });
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(getMCancelButton(), new View.OnClickListener() { // from class: com.bytedance.minigame.merge.appbase.auth.ui.SubscribeMsgAuthView.initView.2
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        ViewEventTracker.onViewClick(view);
                        com_bytedance_minigame_merge_appbase_auth_ui_SubscribeMsgAuthView$initView$2_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
                    }

                    public final void com_bytedance_minigame_merge_appbase_auth_ui_SubscribeMsgAuthView$initView$2__onClick$___twin___(View view) {
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        Iterator<CheckItemView> it = arrayList.iterator();
                        while (it.hasNext()) {
                            CheckItemView next = it.next();
                            Object tag = next.getTag();
                            Intrinsics.checkNotNull(tag, "null cannot be cast to non-null type kotlin.String");
                            linkedHashMap.put(tag, Boolean.valueOf(next.isChecked()));
                        }
                        this.getMRememberChoiceCb().isChecked();
                        objectRef.element.getClass();
                        new C680070QfC(linkedHashMap);
                        throw null;
                    }

                    public static void com_bytedance_minigame_merge_appbase_auth_ui_SubscribeMsgAuthView$initView$2_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(AnonymousClass2 anonymousClass2, View view) {
                        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                            com_bytedance_minigame_merge_appbase_auth_ui_SubscribeMsgAuthView$initView$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass2, view);
                        } else {
                            OperateMonitor.onClick(view, anonymousClass2.getClass().getName());
                            com_bytedance_minigame_merge_appbase_auth_ui_SubscribeMsgAuthView$initView$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass2, view);
                        }
                    }

                    public static void com_bytedance_minigame_merge_appbase_auth_ui_SubscribeMsgAuthView$initView$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(AnonymousClass2 anonymousClass2, View view) {
                        String simpleName;
                        anonymousClass2.com_bytedance_minigame_merge_appbase_auth_ui_SubscribeMsgAuthView$initView$2__onClick$___twin___(view);
                        try {
                            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                String strLIZ = v2.LIZ();
                                StringBuilder sb = new StringBuilder();
                                sb.append(System.currentTimeMillis());
                                sb.append(",2,");
                                sb.append(anonymousClass2.toString());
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
                            CatcherTrace.reportThrowable(e, "c.b.mi.me.app.aut.ui.SubscribeMsgAuthView$initView$2", "com_bytedance_minigame_merge_appbase_auth_ui_SubscribeMsgAuthView$initView$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    }
                });
                if (zAreEqual) {
                    getMRememberChoiceCb().setCheckBoxVisible(false);
                    getMRememberChoiceCb().setItemName(R.string.__res_0x7f115c57);
                    getMRememberChoiceCb().setTextClickListener(new View.OnClickListener() { // from class: com.bytedance.minigame.merge.appbase.auth.ui.SubscribeMsgAuthView.initView.3
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            ViewEventTracker.onViewClick(view);
                            com_bytedance_minigame_merge_appbase_auth_ui_SubscribeMsgAuthView$initView$3_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
                        }

                        public final void com_bytedance_minigame_merge_appbase_auth_ui_SubscribeMsgAuthView$initView$3__onClick$___twin___(View view) {
                            LinkedHashMap linkedHashMap = new LinkedHashMap();
                            Iterator<CheckItemView> it = arrayList.iterator();
                            while (it.hasNext()) {
                                CheckItemView next = it.next();
                                Object tag = next.getTag();
                                Intrinsics.checkNotNull(tag, "null cannot be cast to non-null type kotlin.String");
                                linkedHashMap.put(tag, Boolean.valueOf(next.isChecked()));
                            }
                            objectRef.element.getClass();
                            new C680070QfC(linkedHashMap);
                            throw null;
                        }

                        public static void com_bytedance_minigame_merge_appbase_auth_ui_SubscribeMsgAuthView$initView$3_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(AnonymousClass3 anonymousClass3, View view) {
                            if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                                com_bytedance_minigame_merge_appbase_auth_ui_SubscribeMsgAuthView$initView$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass3, view);
                            } else {
                                OperateMonitor.onClick(view, anonymousClass3.getClass().getName());
                                com_bytedance_minigame_merge_appbase_auth_ui_SubscribeMsgAuthView$initView$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass3, view);
                            }
                        }

                        public static void com_bytedance_minigame_merge_appbase_auth_ui_SubscribeMsgAuthView$initView$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(AnonymousClass3 anonymousClass3, View view) {
                            String simpleName;
                            anonymousClass3.com_bytedance_minigame_merge_appbase_auth_ui_SubscribeMsgAuthView$initView$3__onClick$___twin___(view);
                            try {
                                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                    String strLIZ = v2.LIZ();
                                    StringBuilder sb = new StringBuilder();
                                    sb.append(System.currentTimeMillis());
                                    sb.append(",2,");
                                    sb.append(anonymousClass3.toString());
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
                                CatcherTrace.reportThrowable(e, "c.b.mi.me.app.aut.ui.SubscribeMsgAuthView$initView$3", "com_bytedance_minigame_merge_appbase_auth_ui_SubscribeMsgAuthView$initView$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                            }
                        }
                    });
                } else {
                    getMRememberChoiceCb().setTextClickCheckable(true);
                    getMRememberChoiceCb().setItemName(com.bytedance.bdp.bdpbase.util.UIUtils.getString(this.activity, R.string.__res_0x7f115c32));
                }
                new CheckItemView.OnCheckedChangedListener() { // from class: com.bytedance.minigame.merge.appbase.auth.ui.SubscribeMsgAuthView$initView$onCheckedChangeListener$1
                    private final int getCheckedItemViewCount() {
                        Iterator<CheckItemView> it = arrayList.iterator();
                        int i = 0;
                        while (it.hasNext()) {
                            if (it.next().isChecked()) {
                                i++;
                            }
                        }
                        return i;
                    }

                    @Override // com.bytedance.minigame.merge.appbase.auth.ui.view.CheckItemView.OnCheckedChangedListener
                    public void onCheckedChanged(CheckItemView checkItemView, boolean z) {
                        boolean z2;
                        TextView mAllowButton = this.this$0.getMAllowButton();
                        if (getCheckedItemViewCount() > 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        mAllowButton.setEnabled(z2);
                    }
                };
                LinearLayout linearLayout2 = this.mLlTemplateLayout;
                if (linearLayout2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mLlTemplateLayout");
                } else {
                    linearLayout = linearLayout2;
                }
                Intrinsics.checkNotNullExpressionValue(linearLayout.getContext(), "mLlTemplateLayout.context");
                objectRef.element.getClass();
                return;
            }
            return;
        }
        throw new RuntimeException("permission info is null");
    }

    @Override // com.bytedance.minigame.merge.appbase.auth.ui.BaseAuthView
    public View renderSub(LayoutInflater layoutInflater) {
        Intrinsics.checkNotNullParameter(layoutInflater, "layoutInflater");
        View view = layoutInflater.inflate(R.layout.__res_0x7f0d254d, (ViewGroup) null);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.rby);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "view.findViewById<TextVi…ame_auth_subscribe_title)");
        this.mTvPermissionName = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.rbx);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "view.findViewById<TextVi…game_auth_subscribe_desc)");
        this.mTvPermissionDesc = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.rbw);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "view.findViewById<Linear…ibe_check_item_container)");
        this.mLlTemplateLayout = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        initView();
        Intrinsics.checkNotNullExpressionValue(view, "view");
        return view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SubscribeMsgAuthView(Activity activity, AuthViewProperty property) {
        super(activity, property);
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(property, "property");
    }
}
