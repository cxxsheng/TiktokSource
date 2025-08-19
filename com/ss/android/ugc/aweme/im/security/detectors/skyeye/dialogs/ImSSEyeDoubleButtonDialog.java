package com.ss.android.ugc.aweme.im.security.detectors.skyeye.dialogs;

import X.C0XNL;
import X.C1098060eZV;
import X.C15K2;
import X.C1866710yZG;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwnerKt;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.commerce.base.res.ResUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.security.detectors.skyeye.bean.ImSecurityButtonConfig;
import com.ss.android.ugc.aweme.im.security.detectors.skyeye.bean.ImSecurityInterventionConfig;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.ArrayList;
import java.util.List;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes38.dex */
public final class ImSSEyeDoubleButtonDialog extends ImSecuritySkyEyeDialog {
    public static final C15K2 Companion = new Object() { // from class: X.15K2
    };

    public ImSSEyeDoubleButtonDialog() {
        this(-1, -1, null, null);
    }

    private final void doubleButtonEventLog() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("");
        sb.append(getCurId());
        C1866710yZG.LJFF("teen_safety_attract_show", MapsKt__MapsJVMKt.mapOf(TuplesKt.to(Scene.SCENE_SERVICE, StringBuilderCache.release(sb))));
    }

    @Override // com.ss.android.ugc.aweme.im.security.detectors.skyeye.dialogs.ImBaseSecuritySkyEyeDialog, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        doubleButtonEventLog();
    }

    private final void updateDoubleButtonClick(final TextView textView) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.im.security.detectors.skyeye.dialogs.ImSSEyeDoubleButtonDialog.updateDoubleButtonClick.1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) throws JSONException {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, AnonymousClass1.class.getName());
                    LIZ(this, view);
                }
            }

            public static void LIZ(AnonymousClass1 anonymousClass1, View view) throws JSONException {
                ImSecurityButtonConfig imSecurityButtonConfig;
                int iIntValue;
                String str;
                String str2;
                anonymousClass1.getClass();
                String simpleName = null;
                if (!PlatformAbility.LIZIZ.getInnerPush().LJII()) {
                    Object tag = textView.getTag();
                    if ((tag instanceof ImSecurityButtonConfig) && (imSecurityButtonConfig = (ImSecurityButtonConfig) tag) != null) {
                        Integer numLJ = imSecurityButtonConfig.LJ();
                        if (numLJ != null) {
                            iIntValue = numLJ.intValue();
                        } else {
                            iIntValue = 0;
                        }
                        FragmentActivity activity = this.getActivity();
                        String str3 = "";
                        if (activity != null) {
                            ImSSEyeDoubleButtonDialog imSSEyeDoubleButtonDialog = this;
                            String strLJFF = imSecurityButtonConfig.LJFF();
                            if (strLJFF != null || (strLJFF = imSecurityButtonConfig.LJII()) != null) {
                                str3 = strLJFF;
                            }
                            imSSEyeDoubleButtonDialog.addActionsPath(activity, iIntValue, new C1098060eZV(Integer.valueOf(imSSEyeDoubleButtonDialog.getCurId()), Integer.valueOf(imSSEyeDoubleButtonDialog.getLevel()), str3, null));
                            ArrayList arrayList = new ArrayList();
                            List<String> listLIZ = imSecurityButtonConfig.LIZ();
                            if (listLIZ != null) {
                                for (String str4 : listLIZ) {
                                    if (str4 != null && str4.length() != 0) {
                                        arrayList.add(str4);
                                    }
                                }
                            }
                            if (arrayList.isEmpty()) {
                                imSSEyeDoubleButtonDialog.goNextDialog(activity, imSSEyeDoubleButtonDialog.getCurId(), iIntValue);
                            } else {
                                BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(activity), null, null, new ImSSEyeDoubleButtonDialog$updateDoubleButtonClick$1$1$2(arrayList, imSSEyeDoubleButtonDialog, activity, iIntValue, null), 3, null);
                            }
                        }
                        JSONObject jSONObject = new JSONObject();
                        ImSSEyeDoubleButtonDialog imSSEyeDoubleButtonDialog2 = this;
                        jSONObject.put("toast_id", imSSEyeDoubleButtonDialog2.getToastId());
                        jSONObject.put("window_type", imSSEyeDoubleButtonDialog2.getMobWindowType());
                        if (imSSEyeDoubleButtonDialog2.isGroupChat()) {
                            str = "group";
                        } else {
                            str = "private";
                        }
                        jSONObject.put("chat_type", str);
                        jSONObject.put("conversation_id", imSSEyeDoubleButtonDialog2.getConversationId());
                        jSONObject.put("action_type", "click_button");
                        jSONObject.put("report_value", str3);
                        jSONObject.put("skyeye_extra", imSSEyeDoubleButtonDialog2.getExtra());
                        C1866710yZG.LJI("im_warning_window", jSONObject);
                        ImSSEyeDoubleButtonDialog imSSEyeDoubleButtonDialog3 = this;
                        if (view.getId() == R.id.s__res_0x7f0a0363) {
                            str2 = "0";
                        } else {
                            str2 = ProfileManager.VERSION;
                        }
                        imSSEyeDoubleButtonDialog3.doubleButtonClickEventLog(str2);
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
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sec.det3.sky1.dia14.ImSSEyeDoubleButtonDialog$updateDoubleButtonClick$1", "com_ss_android_ugc_aweme_im_security_detectors_skyeye_dialogs_ImSSEyeDoubleButtonDialog$updateDoubleButtonClick$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
    }

    public final void doubleButtonClickEventLog(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("");
        sb.append(getCurId());
        C1866710yZG.LJFF("teen_safety_attract_click", MapsKt__MapsKt.mapOf(TuplesKt.to(Scene.SCENE_SERVICE, StringBuilderCache.release(sb)), TuplesKt.to("report_value", str)));
    }

    private final void updateDoubleButtonStyle(TextView textView) {
        ImSecurityButtonConfig imSecurityButtonConfig;
        Object tag = textView.getTag();
        if ((tag instanceof ImSecurityButtonConfig) && (imSecurityButtonConfig = (ImSecurityButtonConfig) tag) != null) {
            textView.setEnabled(true);
            textView.setVisibility(0);
            textView.setText(imSecurityButtonConfig.LJII());
            Integer numLIZIZ = imSecurityButtonConfig.LIZIZ();
            if (numLIZIZ != null) {
                if (numLIZIZ.intValue() == 31) {
                    textView.setBackgroundResource(R.drawable.im_btn_security_sky_eye_dialog_normal_background);
                    textView.setTextColor(ResUtilKt.getColor(R.color.__res_0x7f060f05));
                    return;
                } else if (numLIZIZ.intValue() == 32) {
                    textView.setBackgroundResource(R.drawable.im_btn_security_sky_eye_dialog_background);
                    textView.setTextColor(ResUtilKt.getColor(R.color.__res_0x7f060f06));
                    return;
                }
            }
            IMLog.LIZJ("not double button!");
        }
    }

    @Override // com.ss.android.ugc.aweme.im.security.detectors.skyeye.dialogs.ImSecuritySkyEyeDialog, com.ss.android.ugc.aweme.im.security.detectors.skyeye.dialogs.ImBaseSecuritySkyEyeDialog, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) throws JSONException {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        setLayoutMarinTop(getButtonContainer(), R.dimen.__res_0x7f0706d6);
        initDoubleButton(getParam(), view);
    }

    private final void initDoubleButton(ImSecurityInterventionConfig imSecurityInterventionConfig, View view) {
        List<ImSecurityButtonConfig> listLIZIZ;
        if (imSecurityInterventionConfig == null || (listLIZIZ = imSecurityInterventionConfig.LIZIZ()) == null || listLIZIZ.size() < 2) {
            return;
        }
        DuxTextView actionButton1 = getActionButton1();
        if (actionButton1 != null) {
            actionButton1.setTag(listLIZIZ.get(0));
            updateDoubleButtonStyle(actionButton1);
            updateDoubleButtonClick(actionButton1);
        }
        DuxTextView actionButton2 = getActionButton2();
        if (actionButton2 != null) {
            actionButton2.setTag(listLIZIZ.get(1));
            updateDoubleButtonStyle(actionButton2);
            updateDoubleButtonClick(actionButton2);
        }
    }

    public ImSSEyeDoubleButtonDialog(int i, int i2, ImSecurityInterventionConfig imSecurityInterventionConfig, Bundle bundle) {
        super(i, i2, imSecurityInterventionConfig, bundle);
    }
}
