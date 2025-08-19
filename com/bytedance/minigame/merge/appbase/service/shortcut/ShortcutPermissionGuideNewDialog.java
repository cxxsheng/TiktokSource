package com.bytedance.minigame.merge.appbase.service.shortcut;

import X.C0XNL;
import X.C492840JEh;
import X.C496360JRv;
import android.app.Dialog;
import android.graphics.ImageDecoder;
import android.graphics.drawable.AnimatedImageDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.byted.mgl.merge.service.api.shortcut.BdpShortcutService;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.minigame.merge.appbase.ui.image.RoundedImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.minigame.merge.miniapp.dialog.BdpDialogFragment;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.io.IOException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class ShortcutPermissionGuideNewDialog extends BdpDialogFragment {
    public OnShortcutDialogEventListener listener;

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        Window window;
        Window window2;
        super.onStart();
        if (getDialog() != null) {
            Dialog dialog = getDialog();
            Intrinsics.checkNotNull(dialog);
            if (dialog.getWindow() != null) {
                Dialog dialog2 = getDialog();
                WindowManager.LayoutParams attributes = null;
                if (dialog2 != null && (window2 = dialog2.getWindow()) != null && (attributes = window2.getAttributes()) != null) {
                    getContext();
                    attributes.width = (int) C496360JRv.LIZIZ(280.0f);
                    getContext();
                    attributes.height = (int) C496360JRv.LIZIZ(326.0f);
                    attributes.gravity = 17;
                }
                Dialog dialog3 = getDialog();
                if (dialog3 != null && (window = dialog3.getWindow()) != null) {
                    window.setAttributes(attributes);
                }
                Dialog dialog4 = getDialog();
                if (dialog4 != null) {
                    dialog4.setCanceledOnTouchOutside(false);
                }
            }
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(2, R.style.mgl_i_full_screen_dialog);
    }

    public final void showDialog(FragmentActivity activity, OnShortcutDialogEventListener listener) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.listener = listener;
        show(activity.getSupportFragmentManager(), (String) null);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        final RoundedImageView roundedImageView = (RoundedImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._4w_res_0x7f0a0527);
        int iLIZ = C492840JEh.LIZ(getContext(), 16.0f);
        roundedImageView.setCornerRadius(iLIZ, iLIZ, 0, 0);
        if (Build.VERSION.SDK_INT >= 28) {
            BdpPool.postIOQuickly(new Function0<Unit>() { // from class: com.bytedance.minigame.merge.appbase.service.shortcut.ShortcutPermissionGuideNewDialog.onViewCreated.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() throws IOException {
                    ImageDecoder.Source sourceCreateSource = ImageDecoder.createSource(ShortcutPermissionGuideNewDialog.this.getResources(), R.drawable.__res_0x7f0845a2);
                    Intrinsics.checkNotNullExpressionValue(sourceCreateSource, "createSource(resources, …desktop_permission_guide)");
                    Drawable drawableDecodeDrawable = ImageDecoder.decodeDrawable(sourceCreateSource);
                    Intrinsics.checkNotNull(drawableDecodeDrawable, "null cannot be cast to non-null type android.graphics.drawable.AnimatedImageDrawable");
                    AnimatedImageDrawable animatedImageDrawable = (AnimatedImageDrawable) drawableDecodeDrawable;
                    roundedImageView.setImageDrawable(animatedImageDrawable);
                    animatedImageDrawable.start();
                    return Unit.INSTANCE;
                }
            });
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._4x_res_0x7f0a0528), new View.OnClickListener() { // from class: com.bytedance.minigame.merge.appbase.service.shortcut.ShortcutPermissionGuideNewDialog.onViewCreated.2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ViewEventTracker.onViewClick(view2);
                com_bytedance_minigame_merge_appbase_service_shortcut_ShortcutPermissionGuideNewDialog$onViewCreated$2_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view2);
            }

            public final void com_bytedance_minigame_merge_appbase_service_shortcut_ShortcutPermissionGuideNewDialog$onViewCreated$2__onClick$___twin___(View view2) {
                OnShortcutDialogEventListener onShortcutDialogEventListener = ShortcutPermissionGuideNewDialog.this.listener;
                if (onShortcutDialogEventListener != null) {
                    onShortcutDialogEventListener.onClickEvent(99);
                }
                ShortcutPermissionGuideNewDialog.this.dismissAllowingStateLoss();
            }

            public static void com_bytedance_minigame_merge_appbase_service_shortcut_ShortcutPermissionGuideNewDialog$onViewCreated$2_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(AnonymousClass2 anonymousClass2, View view2) {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    com_bytedance_minigame_merge_appbase_service_shortcut_ShortcutPermissionGuideNewDialog$onViewCreated$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass2, view2);
                } else {
                    OperateMonitor.onClick(view2, anonymousClass2.getClass().getName());
                    com_bytedance_minigame_merge_appbase_service_shortcut_ShortcutPermissionGuideNewDialog$onViewCreated$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass2, view2);
                }
            }

            public static void com_bytedance_minigame_merge_appbase_service_shortcut_ShortcutPermissionGuideNewDialog$onViewCreated$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(AnonymousClass2 anonymousClass2, View view2) {
                String simpleName;
                anonymousClass2.com_bytedance_minigame_merge_appbase_service_shortcut_ShortcutPermissionGuideNewDialog$onViewCreated$2__onClick$___twin___(view2);
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(anonymousClass2.toString());
                        sb.append(',');
                        if (view2 == null) {
                            simpleName = null;
                        } else {
                            simpleName = view2.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.mi.me.app.se.sho2.ShortcutPermissionGuideNewDialog$onViewCreated$2", "com_bytedance_minigame_merge_appbase_service_shortcut_ShortcutPermissionGuideNewDialog$onViewCreated$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._4z_res_0x7f0a052a), new View.OnClickListener() { // from class: com.bytedance.minigame.merge.appbase.service.shortcut.ShortcutPermissionGuideNewDialog.onViewCreated.3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ViewEventTracker.onViewClick(view2);
                com_bytedance_minigame_merge_appbase_service_shortcut_ShortcutPermissionGuideNewDialog$onViewCreated$3_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view2);
            }

            public final void com_bytedance_minigame_merge_appbase_service_shortcut_ShortcutPermissionGuideNewDialog$onViewCreated$3__onClick$___twin___(View view2) {
                OnShortcutDialogEventListener onShortcutDialogEventListener = ShortcutPermissionGuideNewDialog.this.listener;
                if (onShortcutDialogEventListener != null) {
                    onShortcutDialogEventListener.onClickEvent(98);
                }
                ShortcutPermissionGuideNewDialog.this.dismissAllowingStateLoss();
            }

            public static void com_bytedance_minigame_merge_appbase_service_shortcut_ShortcutPermissionGuideNewDialog$onViewCreated$3_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(AnonymousClass3 anonymousClass3, View view2) {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    com_bytedance_minigame_merge_appbase_service_shortcut_ShortcutPermissionGuideNewDialog$onViewCreated$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass3, view2);
                } else {
                    OperateMonitor.onClick(view2, anonymousClass3.getClass().getName());
                    com_bytedance_minigame_merge_appbase_service_shortcut_ShortcutPermissionGuideNewDialog$onViewCreated$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass3, view2);
                }
            }

            public static void com_bytedance_minigame_merge_appbase_service_shortcut_ShortcutPermissionGuideNewDialog$onViewCreated$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(AnonymousClass3 anonymousClass3, View view2) {
                String simpleName;
                anonymousClass3.com_bytedance_minigame_merge_appbase_service_shortcut_ShortcutPermissionGuideNewDialog$onViewCreated$3__onClick$___twin___(view2);
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(anonymousClass3.toString());
                        sb.append(',');
                        if (view2 == null) {
                            simpleName = null;
                        } else {
                            simpleName = view2.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.mi.me.app.se.sho2.ShortcutPermissionGuideNewDialog$onViewCreated$3", "com_bytedance_minigame_merge_appbase_service_shortcut_ShortcutPermissionGuideNewDialog$onViewCreated$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._4y_res_0x7f0a0529), new View.OnClickListener() { // from class: com.bytedance.minigame.merge.appbase.service.shortcut.ShortcutPermissionGuideNewDialog.onViewCreated.4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ViewEventTracker.onViewClick(view2);
                com_bytedance_minigame_merge_appbase_service_shortcut_ShortcutPermissionGuideNewDialog$onViewCreated$4_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view2);
            }

            public final void com_bytedance_minigame_merge_appbase_service_shortcut_ShortcutPermissionGuideNewDialog$onViewCreated$4__onClick$___twin___(View view2) {
                BdpShortcutService bdpShortcutService = (BdpShortcutService) BdpManager.getInst().getService(BdpShortcutService.class);
                FragmentActivity activity = ShortcutPermissionGuideNewDialog.this.getActivity();
                Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type android.app.Activity");
                bdpShortcutService.goAddDesktopPermissionSettingsPage(activity);
                OnShortcutDialogEventListener onShortcutDialogEventListener = ShortcutPermissionGuideNewDialog.this.listener;
                if (onShortcutDialogEventListener != null) {
                    onShortcutDialogEventListener.onClickEvent(1);
                }
                ShortcutPermissionGuideNewDialog.this.dismissAllowingStateLoss();
            }

            public static void com_bytedance_minigame_merge_appbase_service_shortcut_ShortcutPermissionGuideNewDialog$onViewCreated$4_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(AnonymousClass4 anonymousClass4, View view2) {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    com_bytedance_minigame_merge_appbase_service_shortcut_ShortcutPermissionGuideNewDialog$onViewCreated$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass4, view2);
                } else {
                    OperateMonitor.onClick(view2, anonymousClass4.getClass().getName());
                    com_bytedance_minigame_merge_appbase_service_shortcut_ShortcutPermissionGuideNewDialog$onViewCreated$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass4, view2);
                }
            }

            public static void com_bytedance_minigame_merge_appbase_service_shortcut_ShortcutPermissionGuideNewDialog$onViewCreated$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(AnonymousClass4 anonymousClass4, View view2) {
                String simpleName;
                anonymousClass4.com_bytedance_minigame_merge_appbase_service_shortcut_ShortcutPermissionGuideNewDialog$onViewCreated$4__onClick$___twin___(view2);
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(anonymousClass4.toString());
                        sb.append(',');
                        if (view2 == null) {
                            simpleName = null;
                        } else {
                            simpleName = view2.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.mi.me.app.se.sho2.ShortcutPermissionGuideNewDialog$onViewCreated$4", "com_bytedance_minigame_merge_appbase_service_shortcut_ShortcutPermissionGuideNewDialog$onViewCreated$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        OnShortcutDialogEventListener onShortcutDialogEventListener = this.listener;
        if (onShortcutDialogEventListener != null) {
            onShortcutDialogEventListener.onDialogShow();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d247e, viewGroup, false);
    }
}
