package com.ss.android.ugc.aweme.im.business.chat.feature.actionbar.debug;

import X.C1095030eUc;
import X.C1754050vdY;
import Y.ACListenerS18S0200000_4;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatDialogFragment;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.chat.feature.actionbar.debug.ActionbarDebugDialogFragment;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes19.dex */
public final class ActionbarDebugDialogFragment extends AppCompatDialogFragment implements SceneInterface {
    public String searchName = C1754050vdY.LJ().LIZIZ.getString("acb_search_name", "");

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/im/business/chat/feature/actionbar/debug/ActionbarDebugDialogFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "ActionbarDebugDialogFragment";
    }

    public final StringBuilder getLogText(String searchName) {
        Intrinsics.checkNotNullParameter(searchName, "searchName");
        StringBuilder sb = new StringBuilder();
        for (String str : C1095030eUc.LIZJ) {
            if (StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) searchName, false, 2, (Object) null)) {
                sb.append(str);
                sb.append('\n');
            }
        }
        for (String str2 : C1095030eUc.LIZ) {
            if (StringsKt__StringsKt.contains$default((CharSequence) str2, (CharSequence) searchName, false, 2, (Object) null)) {
                sb.append(str2);
                sb.append('\n');
            }
        }
        for (String str3 : C1095030eUc.LIZIZ) {
            if (StringsKt__StringsKt.contains$default((CharSequence) str3, (CharSequence) searchName, false, 2, (Object) null)) {
                sb.append(str3);
                sb.append('\n');
            }
        }
        return sb;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d162b, viewGroup, false);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.xtb), new ACListenerS18S0200000_4(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this, 178));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.du2), new View.OnClickListener() { // from class: X.0Eur
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, ViewOnClickListenerC384020Eur.class.getName());
                    LIZ(this, view);
                }
            }

            public static void LIZ(ViewOnClickListenerC384020Eur viewOnClickListenerC384020Eur, View view) {
                String simpleName;
                viewOnClickListenerC384020Eur.getClass();
                Map<String, ?> all = C1754050vdY.LJ().LIZ.getAll();
                Intrinsics.checkNotNullExpressionValue(all, "getAll(...)");
                Iterator<Map.Entry<String, ?>> it = all.entrySet().iterator();
                while (true) {
                    simpleName = null;
                    if (!it.hasNext()) {
                        break;
                    }
                    Map.Entry<String, ?> next = it.next();
                    String key = next.getKey();
                    Intrinsics.checkNotNullExpressionValue(key, "<get-key>(...)");
                    if (StringsKt__StringsJVMKt.startsWith$default(key, "common_exit_", false, 2, null)) {
                        C1754050vdY.LJ().LJLLI(next.getKey(), "");
                    }
                }
                Map<String, ?> all2 = C1754050vdY.LJ().LIZIZ.getAll();
                Intrinsics.checkNotNullExpressionValue(all2, "getAll(...)");
                for (Map.Entry<String, ?> entry : all2.entrySet()) {
                    String key2 = entry.getKey();
                    Intrinsics.checkNotNullExpressionValue(key2, "<get-key>(...)");
                    if (StringsKt__StringsJVMKt.startsWith$default(key2, "common_exit_", false, 2, null)) {
                        C1754050vdY c1754050vdYLJ = C1754050vdY.LJ();
                        c1754050vdYLJ.LIZIZ.storeString(entry.getKey(), "");
                    }
                }
                C1754050vdY.LJ().LJLLI("key_task_finish_data", "");
                C1729980v0j.LIZ = null;
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(viewOnClickListenerC384020Eur.toString());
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
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.fea.act2.deb.ActionbarDebugDialogFragment$onCreateView$mContentView$1$2", "com_ss_android_ugc_aweme_im_business_chat_feature_actionbar_debug_ActionbarDebugDialogFragment$onCreateView$mContentView$1$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        final DmtTextView dmtTextView = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.fqh);
        String searchName = this.searchName;
        Intrinsics.checkNotNullExpressionValue(searchName, "searchName");
        dmtTextView.setText(getLogText(searchName));
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.fqb);
        textView.setText(this.searchName);
        textView.addTextChangedListener(new TextWatcher() { // from class: X.0f22
            @Override // android.text.TextWatcher
            public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public final void afterTextChanged(Editable editable) {
                this.a.searchName = String.valueOf(editable);
                C1754050vdY c1754050vdYLJ = C1754050vdY.LJ();
                c1754050vdYLJ.LIZIZ.storeString("acb_search_name", this.a.searchName);
                DmtTextView dmtTextView2 = dmtTextView;
                ActionbarDebugDialogFragment actionbarDebugDialogFragment = this.a;
                String str = actionbarDebugDialogFragment.searchName;
                Intrinsics.checkNotNullExpressionValue(str, "access$getSearchName$p(...)");
                dmtTextView2.setText(actionbarDebugDialogFragment.getLogText(str));
            }
        });
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
