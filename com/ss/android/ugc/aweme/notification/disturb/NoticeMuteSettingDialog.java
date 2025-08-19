package com.ss.android.ugc.aweme.notification.disturb;

import X.C0XNL;
import X.C1350505Ae;
import X.C2227308hI;
import Y.ACListenerS40S0100000_2;
import Y.AConsumerS90S0100000_2;
import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.common.views.CommonItemView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.dmt.ui.widget.setting.checkable.DmtSettingSwitch;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartCircleImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS57S0201000_2;
import kotlin.jvm.internal.ALambdaS886S0100000_2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class NoticeMuteSettingDialog extends BottomSheetDialogFragment {
    public Map<Integer, View> _$_findViewCache;
    public ImageView closeIV;
    public boolean doNotDisturb;
    public final int group;
    public SmartCircleImageView iconIv;
    public boolean isDndLoading;
    public CommonItemView muteSwitch;
    public final String name;
    public DmtTextView nameTv;
    public final UrlModel senderImageUrl;
    public final String sessionId;

    private final String toStatus(boolean z) {
        return z ? "on" : "off";
    }

    public NoticeMuteSettingDialog() {
        this(0, "", false, null);
    }

    public void _$_clearFindViewByIdCache() {
        this._$_findViewCache.clear();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    private final void initEvent() {
        ImageView imageView = this.closeIV;
        if (imageView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS40S0100000_2(this, 3256));
        }
    }

    private final void initData() {
        DmtTextView dmtTextView = this.nameTv;
        if (dmtTextView != null) {
            dmtTextView.setText(this.name);
        }
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(this.senderImageUrl));
        lightenImageRequestBuilderLoad.callerId("NoticeMuteSettingDialog Header");
        lightenImageRequestBuilderLoad.into(this.iconIv);
        lightenImageRequestBuilderLoad.display();
        final CommonItemView commonItemView = this.muteSwitch;
        if (commonItemView != null) {
            commonItemView.setChecked(this.doNotDisturb);
            setDoNotDisturbAccessibility(this.doNotDisturb);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(commonItemView, new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.notification.disturb.NoticeMuteSettingDialog$initData$1$1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewEventTracker.onViewClick(view);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view);
                    } else {
                        OperateMonitor.onClick(view, NoticeMuteSettingDialog$initData$1$1.class.getName());
                        LIZ(this, view);
                    }
                }

                public static void LIZ(NoticeMuteSettingDialog$initData$1$1 noticeMuteSettingDialog$initData$1$1, View view) {
                    String simpleName;
                    NoticeMuteSettingDialog noticeMuteSettingDialog = noticeMuteSettingDialog$initData$1$1.a;
                    if (!noticeMuteSettingDialog.isDndLoading) {
                        boolean z = true;
                        noticeMuteSettingDialog.isDndLoading = true;
                        int i = !commonItemView.LJIIIZ() ? 1 : 0;
                        NoticeMuteSettingDialog noticeMuteSettingDialog2 = noticeMuteSettingDialog$initData$1$1.a;
                        if (i != 1) {
                            z = false;
                        }
                        noticeMuteSettingDialog2.setDoNotDisturbAccessibility(z);
                        NoticeMuteSettingDialog noticeMuteSettingDialog3 = noticeMuteSettingDialog$initData$1$1.a;
                        NoticeConfigModel.LIZJ(noticeMuteSettingDialog3.group, i, noticeMuteSettingDialog3.sessionId).subscribe(new AConsumerS90S0100000_2((Function1) new ALambdaS57S0201000_2(noticeMuteSettingDialog$initData$1$1.a, i, commonItemView, 3), 90), new AConsumerS90S0100000_2((Function1) new ALambdaS886S0100000_2(noticeMuteSettingDialog$initData$1$1.a, 298), 90));
                    }
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(noticeMuteSettingDialog$initData$1$1.toString());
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
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.no.dis38.NoticeMuteSettingDialog$initData$1$1", "com_ss_android_ugc_aweme_notification_disturb_NoticeMuteSettingDialog$initData$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        }
    }

    public final void onDialogShow() {
        Object parent;
        View view;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View view2;
        View view3 = getView();
        Object parent2 = null;
        if (view3 != null) {
            parent = view3.getParent();
        } else {
            parent = null;
        }
        if ((parent instanceof View) && (view2 = (View) parent) != null) {
            parent2 = view2.getParent();
        }
        if ((parent2 instanceof View) && (view = (View) parent2) != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.v9__res_0x7f0a9185)) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS40S0100000_2(this, 3257));
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(1, R.style.__res_0x7f120662);
    }

    public View _$_findCachedViewById(int i) {
        if (this._$_findViewCache == null) {
            this._$_findViewCache = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this._$_findViewCache.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
                this._$_findViewCache.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        Intrinsics.checkNotNullExpressionValue(dialogOnCreateDialog, "onCreateDialog(...)");
        dialogOnCreateDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: X.059A
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                this.a.onDialogShow();
            }
        });
        Window window = dialogOnCreateDialog.getWindow();
        if (window != null) {
            window.setLayout(-1, -2);
            window.setGravity(80);
            window.setSoftInputMode(16);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window, 201326592);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, Integer.MIN_VALUE);
            window.setStatusBarColor(0);
        }
        dialogOnCreateDialog.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: X.0599
            @Override // android.content.DialogInterface.OnKeyListener
            public final boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
                if (keyEvent.getKeyCode() == 4) {
                    if (keyEvent.getAction() == 1) {
                        this.a.dismiss();
                    }
                    return true;
                }
                return false;
            }
        });
        dialogOnCreateDialog.setCanceledOnTouchOutside(true);
        return dialogOnCreateDialog;
    }

    public final void setDoNotDisturbAccessibility(boolean z) {
        String str;
        StringBuilder sb = StringBuilderCache.get();
        if (z) {
            str = "已开启";
        } else {
            str = "未开启";
        }
        sb.append(str);
        sb.append(", ");
        sb.append(getString(R.string.__res_0x7f110b32));
        sb.append(", ");
        sb.append(getString(R.string.__res_0x7f11016b));
        sb.append(", ");
        sb.append(getString(R.string.__res_0x7f110b33));
        C1350505Ae.LIZ(_$_findCachedViewById(R.id.l_n), StringBuilderCache.release(sb));
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        initEvent();
        initData();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        DmtSettingSwitch switchRight;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d053b, viewGroup, false);
        this.closeIV = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.iv_close);
        this.iconIv = (SmartCircleImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.iv_icon);
        this.nameTv = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.tv_name);
        CommonItemView commonItemView = (CommonItemView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.rvz);
        this.muteSwitch = commonItemView;
        if (commonItemView != null && (switchRight = commonItemView.getSwitchRight()) != null) {
            switchRight.setTrackTintList(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.getContext().getResources().getColorStateList(R.color.__res_0x7f0607ee));
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    public NoticeMuteSettingDialog(int i, String str, boolean z, UrlModel urlModel) {
        this.group = i;
        this.name = str;
        this.doNotDisturb = z;
        this.senderImageUrl = urlModel;
        this._$_findViewCache = new LinkedHashMap();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("general_notice_");
        sb.append(i);
        this.sessionId = StringBuilderCache.release(sb);
    }
}
