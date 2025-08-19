package com.ss.android.ugc.aweme.enterprise.bridge.bullet;

import X.C0XNL;
import X.C1271104rS;
import X.C1282804tL;
import X.InterfaceC537170KvI;
import Y.ACListenerS40S0100000_2;
import Y.ADListenerS696S0100000_2;
import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.text.Editable;
import android.view.View;
import androidx.appcompat.app.AppCompatDialog;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.enterprise.ui.EnterpriseRequestPhoneAuthDialog;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.Arrays;
import kotlin.jvm.internal.ALambdaS886S0100000_2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes23.dex */
public final class IMLeaveInfoDialog extends AppCompatDialog {
    public static final C1282804tL Companion = new Object() { // from class: X.04tL
    };
    public final InterfaceC537170KvI iReturn;
    public boolean needName;
    public boolean needPhone;

    public final boolean sendMsgToFe() throws JSONException, Resources.NotFoundException {
        String string;
        String string2;
        String string3;
        Editable text = ((AppCompatEditText) findViewById(R.id.hr7)).getText();
        String string4 = null;
        if (text != null && (string3 = text.toString()) != null) {
            string = StringsKt__StringsKt.trim((CharSequence) string3).toString();
        } else {
            string = null;
        }
        Editable text2 = ((AppCompatEditText) findViewById(R.id.hr8)).getText();
        if (text2 != null && (string2 = text2.toString()) != null) {
            string4 = StringsKt__StringsKt.trim((CharSequence) string2).toString();
        }
        if (this.needName && (string == null || string.length() == 0)) {
            Context context = getContext();
            String string5 = getContext().getResources().getString(R.string.__res_0x7f112bbf);
            Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
            DmtToast.makeNeutralToast(context, getEmptyTip(string5)).show();
            return false;
        }
        if (this.needPhone && (string4 == null || string4.length() == 0 || string4.length() != 11)) {
            Context context2 = getContext();
            String string6 = getContext().getResources().getString(R.string.__res_0x7f112bf3);
            Intrinsics.checkNotNullExpressionValue(string6, "getString(...)");
            DmtToast.makeNeutralToast(context2, getEmptyTip(string6)).show();
            return false;
        }
        InterfaceC537170KvI interfaceC537170KvI = this.iReturn;
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("remark", string);
        jSONObject.put("params_map", jSONObject2);
        jSONObject.put("contact", string4);
        interfaceC537170KvI.onSuccess(jSONObject);
        return true;
    }

    private final String getEmptyTip(String str) throws Resources.NotFoundException {
        String string = getContext().getResources().getString(R.string.__res_0x7f112bd3);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String str2 = String.format(string, Arrays.copyOf(new Object[]{str}, 1));
        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        return str2;
    }

    @Override // androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        int i;
        int i2;
        int i3;
        super.onCreate(bundle);
        setContentView(R.layout.__res_0x7f0d0fae);
        View viewFindViewById = findViewById(R.id.hr7);
        int i4 = 0;
        if (this.needName) {
            i = 0;
        } else {
            i = 8;
        }
        viewFindViewById.setVisibility(i);
        View viewFindViewById2 = findViewById(R.id.hr8);
        if (this.needPhone) {
            i2 = 0;
        } else {
            i2 = 8;
        }
        viewFindViewById2.setVisibility(i2);
        View viewFindViewById3 = findViewById(R.id.hsi);
        if (this.needPhone) {
            i3 = 0;
        } else {
            i3 = 8;
        }
        viewFindViewById3.setVisibility(i3);
        View viewFindViewById4 = findViewById(R.id.hsh);
        if (!this.needPhone) {
            i4 = 8;
        }
        viewFindViewById4.setVisibility(i4);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.hsh), new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.enterprise.bridge.bullet.IMLeaveInfoDialog.onCreate.1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, AnonymousClass1.class.getName());
                    LIZ(this, view);
                }
            }

            public static void LIZ(AnonymousClass1 anonymousClass1, View view) {
                EnterpriseRequestPhoneAuthDialog enterpriseRequestPhoneAuthDialog;
                Activity activity = ViewUtils.getActivity(IMLeaveInfoDialog.this.getContext());
                String simpleName = null;
                if (activity != null && (activity instanceof FragmentActivity)) {
                    C1271104rS c1271104rS = EnterpriseRequestPhoneAuthDialog.Companion;
                    FragmentManager supportFragmentManager = ((FragmentActivity) activity).getSupportFragmentManager();
                    Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
                    ALambdaS886S0100000_2 aLambdaS886S0100000_2 = new ALambdaS886S0100000_2(IMLeaveInfoDialog.this, 203);
                    c1271104rS.getClass();
                    Fragment fragmentFindFragmentByTag = supportFragmentManager.findFragmentByTag("EnterpriseRequestPhoneAuthDialog");
                    if (!(fragmentFindFragmentByTag instanceof EnterpriseRequestPhoneAuthDialog) || (enterpriseRequestPhoneAuthDialog = (EnterpriseRequestPhoneAuthDialog) fragmentFindFragmentByTag) == null) {
                        enterpriseRequestPhoneAuthDialog = new EnterpriseRequestPhoneAuthDialog();
                    }
                    enterpriseRequestPhoneAuthDialog.getPhoneNumberCallback = aLambdaS886S0100000_2;
                    if (!enterpriseRequestPhoneAuthDialog.isAdded()) {
                        FragmentTransaction fragmentTransactionBeginTransaction = supportFragmentManager.beginTransaction();
                        fragmentTransactionBeginTransaction.add(enterpriseRequestPhoneAuthDialog, "EnterpriseRequestPhoneAuthDialog");
                        fragmentTransactionBeginTransaction.commitAllowingStateLoss();
                    }
                }
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(anonymousClass1.toString());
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
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.en.br.bul.IMLeaveInfoDialog$onCreate$1", "com_ss_android_ugc_aweme_enterprise_bridge_bullet_IMLeaveInfoDialog$onCreate$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.hs2), new ACListenerS40S0100000_2(this, 1968));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.hs3), new ACListenerS40S0100000_2(this, 1969));
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnDismissListener(this, new ADListenerS696S0100000_2(this, 9));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IMLeaveInfoDialog(Context context, JSONObject params, InterfaceC537170KvI iReturn) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        this.iReturn = iReturn;
        this.needName = params.optBoolean("need_name", true);
        this.needPhone = params.optBoolean("need_phone", true);
    }
}
