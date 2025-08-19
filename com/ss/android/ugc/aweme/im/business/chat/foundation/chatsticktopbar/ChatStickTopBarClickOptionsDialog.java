package com.ss.android.ugc.aweme.im.business.chat.foundation.chatsticktopbar;

import X.C0XNL;
import X.InterfaceC1264604qP;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.service.model.GeneralFloatingBar;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class ChatStickTopBarClickOptionsDialog extends BottomSheetDialog implements View.OnClickListener {
    public final GeneralFloatingBar generalFloatingBar;
    public final InterfaceC1264604qP optionServiceLogic;
    public final boolean withTitle;

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        com_ss_android_ugc_aweme_im_business_chat_foundation_chatsticktopbar_ChatStickTopBarClickOptionsDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
    }

    private final void addDevider() {
        ViewGroup viewGroup = (ViewGroup) findViewById(R.id.sod);
        if (viewGroup != null) {
            View view = new View(getContext());
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, new LinearLayout.LayoutParams(-1, (int) DuxUnitExtensionKt.dp2px(0.5f)));
            view.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(view.getContext().getResources(), R.color.LineReverse2));
            viewGroup.addView(view);
        }
    }

    private final void initView() {
        int i;
        View viewFindViewById = findViewById(R.id.vz6);
        int i2 = 0;
        if (viewFindViewById != null) {
            if (this.withTitle) {
                i = 0;
            } else {
                i = 8;
            }
            viewFindViewById.setVisibility(i);
        }
        List<Pair<String, Integer>> listLIZIZ = this.optionServiceLogic.LIZIZ(this.generalFloatingBar);
        if (listLIZIZ != null) {
            for (Object obj : listLIZIZ) {
                int i3 = i2 + 1;
                if (i2 < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                Pair pair = (Pair) obj;
                String str = (String) pair.getFirst();
                int iIntValue = ((Number) pair.getSecond()).intValue();
                Context context = getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                generateItem(context, str, iIntValue, this.generalFloatingBar);
                if (i2 < listLIZIZ.size() - 1) {
                    addDevider();
                }
                i2 = i3;
            }
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.bz6), new ACListenerS40S0100000_2(this, 2391));
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        setContentView(R.layout.__res_0x7f0d1b62);
        super.onCreate(bundle);
        Window window = getWindow();
        if (window != null) {
            window.setBackgroundDrawable(new ColorDrawable(0));
        }
        initView();
    }

    public void com_ss_android_ugc_aweme_im_business_chat_foundation_chatsticktopbar_ChatStickTopBarClickOptionsDialog__onClick$___twin___(View view) {
        TextView textView;
        GeneralFloatingBar generalFloatingBar;
        if ((view instanceof TextView) && (textView = (TextView) view) != null) {
            Object tag = textView.getTag();
            if ((tag instanceof GeneralFloatingBar) && (generalFloatingBar = (GeneralFloatingBar) tag) != null) {
                this.optionServiceLogic.LIZ(generalFloatingBar, textView.getText().toString());
                dismiss();
            }
        }
    }

    public static void com_ss_android_ugc_aweme_im_business_chat_foundation_chatsticktopbar_ChatStickTopBarClickOptionsDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(ChatStickTopBarClickOptionsDialog chatStickTopBarClickOptionsDialog, View view) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            com_ss_android_ugc_aweme_im_business_chat_foundation_chatsticktopbar_ChatStickTopBarClickOptionsDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(chatStickTopBarClickOptionsDialog, view);
        } else {
            OperateMonitor.onClick(view, chatStickTopBarClickOptionsDialog.getClass().getName());
            com_ss_android_ugc_aweme_im_business_chat_foundation_chatsticktopbar_ChatStickTopBarClickOptionsDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(chatStickTopBarClickOptionsDialog, view);
        }
    }

    public static void com_ss_android_ugc_aweme_im_business_chat_foundation_chatsticktopbar_ChatStickTopBarClickOptionsDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(ChatStickTopBarClickOptionsDialog chatStickTopBarClickOptionsDialog, View view) {
        String simpleName;
        chatStickTopBarClickOptionsDialog.com_ss_android_ugc_aweme_im_business_chat_foundation_chatsticktopbar_ChatStickTopBarClickOptionsDialog__onClick$___twin___(view);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(chatStickTopBarClickOptionsDialog.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.fou.chatsticktopbar.ChatStickTopBarClickOptionsDialog", "com_ss_android_ugc_aweme_im_business_chat_foundation_chatsticktopbar_ChatStickTopBarClickOptionsDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChatStickTopBarClickOptionsDialog(Context context, GeneralFloatingBar generalFloatingBar, InterfaceC1264604qP optionServiceLogic, boolean z) {
        super(context, R.style.__res_0x7f1208a2);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(generalFloatingBar, "generalFloatingBar");
        Intrinsics.checkNotNullParameter(optionServiceLogic, "optionServiceLogic");
        this.generalFloatingBar = generalFloatingBar;
        this.optionServiceLogic = optionServiceLogic;
        this.withTitle = z;
    }

    private final void generateItem(Context context, String str, int i, GeneralFloatingBar generalFloatingBar) {
        ViewGroup viewGroup = (ViewGroup) findViewById(R.id.sod);
        if (viewGroup != null) {
            TextView textView = new TextView(context);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView, new LinearLayout.LayoutParams(-1, DuxUnitExtensionKt.dp2px(56)));
            textView.setTextSize(1, 17.0f);
            textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context.getResources(), i));
            textView.setGravity(17);
            textView.setText(str);
            textView.setTag(generalFloatingBar);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, this);
            viewGroup.addView(textView);
        }
    }
}
