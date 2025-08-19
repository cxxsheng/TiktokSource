package com.ss.android.ugc.aweme.im.security.detectors.skyeye.dialogs;

import X.C15K3;
import Y.ACListenerS79S0100000_42;
import android.os.Bundle;
import android.view.View;
import android.widget.CompoundButton;
import androidx.appcompat.widget.AppCompatCheckBox;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.ss.android.ugc.aweme.im.security.detectors.skyeye.bean.ImSecurityButtonConfig;
import com.ss.android.ugc.aweme.im.security.detectors.skyeye.bean.ImSecurityCheckboxConfig;
import com.ss.android.ugc.aweme.im.security.detectors.skyeye.bean.ImSecurityInterventionConfig;
import com.ss.android.ugc.aweme.im.security.detectors.skyeye.dialogs.ImSSEyeOneButtonDialog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes38.dex */
public class ImSSEyeOneButtonDialog extends ImSecuritySkyEyeDialog {
    public static final C15K3 Companion = new Object() { // from class: X.15K3
    };

    public ImSSEyeOneButtonDialog() {
        this(-1, -1, null, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x004d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void updateOnButtonActionWord() {
        /*
            r4 = this;
            com.bytedance.dux.text.DuxTextView r1 = r4.getActionButton1()
            if (r1 == 0) goto Ld
            java.lang.String r0 = r4.getActionButtonText()
            r1.setText(r0)
        Ld:
            com.bytedance.dux.text.DuxTextView r3 = r4.getActionButton1()
            if (r3 == 0) goto L51
            com.ss.android.ugc.aweme.im.security.detectors.skyeye.bean.ImSecurityInterventionConfig r0 = r4.getParam()
            if (r0 == 0) goto L4d
            java.util.List r0 = r0.LIZIZ()
            r2 = 0
            r1 = 1
            if (r0 == 0) goto L4d
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L4d
            com.ss.android.ugc.aweme.im.security.detectors.skyeye.bean.ImSecurityInterventionConfig r0 = r4.getParam()
            if (r0 == 0) goto L4d
            java.util.List r0 = r0.LIZIZ()
            if (r0 == 0) goto L4d
            java.lang.Object r0 = r0.get(r2)
            com.ss.android.ugc.aweme.im.security.detectors.skyeye.bean.ImSecurityButtonConfig r0 = (com.ss.android.ugc.aweme.im.security.detectors.skyeye.bean.ImSecurityButtonConfig) r0
            if (r0 == 0) goto L4d
            java.lang.Integer r0 = r0.LIZIZ()
            if (r0 == 0) goto L4d
            int r0 = r0.intValue()
            if (r0 != r1) goto L4d
            androidx.appcompat.widget.AppCompatCheckBox r0 = r4.getLastCheckedBox()
            if (r0 == 0) goto L4e
        L4d:
            r2 = 1
        L4e:
            r3.setEnabled(r2)
        L51:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.security.detectors.skyeye.dialogs.ImSSEyeOneButtonDialog.updateOnButtonActionWord():void");
    }

    @Override // com.ss.android.ugc.aweme.im.security.detectors.skyeye.dialogs.ImSecuritySkyEyeDialog, com.ss.android.ugc.aweme.im.security.detectors.skyeye.dialogs.ImBaseSecuritySkyEyeDialog, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) throws JSONException {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        ImSecurityInterventionConfig param = getParam();
        if (param != null) {
            initOneButtonType(param, view);
        }
        updateOnButtonActionWord();
    }

    public final void initOneButtonType(ImSecurityInterventionConfig realParam, View view) {
        ImSecurityButtonConfig imSecurityButtonConfig;
        String strLJII;
        int size;
        String strLIZJ;
        ImSecurityCheckboxConfig imSecurityCheckboxConfig;
        List<ImSecurityCheckboxConfig> listLIZJ;
        List<ImSecurityCheckboxConfig> listLIZJ2;
        ImSecurityCheckboxConfig imSecurityCheckboxConfig2;
        List<ImSecurityCheckboxConfig> listLIZJ3;
        Intrinsics.checkNotNullParameter(realParam, "realParam");
        Intrinsics.checkNotNullParameter(view, "view");
        DuxTextView actionButton1 = getActionButton1();
        if (actionButton1 != null) {
            actionButton1.setVisibility(0);
        }
        DuxTextView actionButton2 = getActionButton2();
        if (actionButton2 != null) {
            actionButton2.setVisibility(8);
        }
        List<ImSecurityButtonConfig> listLIZIZ = realParam.LIZIZ();
        if (listLIZIZ != null && listLIZIZ.size() >= 1) {
            List<ImSecurityButtonConfig> listLIZIZ2 = realParam.LIZIZ();
            if (listLIZIZ2 != null) {
                imSecurityButtonConfig = listLIZIZ2.get(0);
                if (imSecurityButtonConfig != null) {
                    Integer numLIZIZ = imSecurityButtonConfig.LIZIZ();
                    if (numLIZIZ != null && numLIZIZ.intValue() == 1) {
                        IMLog.i("button has checkbox!");
                    } else {
                        Integer numLIZIZ2 = imSecurityButtonConfig.LIZIZ();
                        if (numLIZIZ2 != null && numLIZIZ2.intValue() == 2) {
                            IMLog.i("button has no checkbox!");
                        }
                    }
                }
            } else {
                imSecurityButtonConfig = null;
            }
            Iterator<T> it = getCheckboxResIds().iterator();
            int i = 0;
            while (it.hasNext()) {
                int i2 = i + 1;
                final AppCompatCheckBox appCompatCheckBox = (AppCompatCheckBox) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, ((Number) it.next()).intValue());
                if (imSecurityButtonConfig != null && (listLIZJ3 = imSecurityButtonConfig.LIZJ()) != null) {
                    size = listLIZJ3.size();
                } else {
                    size = 0;
                }
                if (size > i) {
                    appCompatCheckBox.setVisibility(0);
                    if (imSecurityButtonConfig != null && (listLIZJ2 = imSecurityButtonConfig.LIZJ()) != null && (imSecurityCheckboxConfig2 = listLIZJ2.get(i)) != null) {
                        strLIZJ = imSecurityCheckboxConfig2.LIZJ();
                    } else {
                        strLIZJ = null;
                    }
                    appCompatCheckBox.setText(strLIZJ);
                    if (imSecurityButtonConfig != null && (listLIZJ = imSecurityButtonConfig.LIZJ()) != null) {
                        imSecurityCheckboxConfig = listLIZJ.get(i);
                    } else {
                        imSecurityCheckboxConfig = null;
                    }
                    appCompatCheckBox.setTag(imSecurityCheckboxConfig);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnCheckedChangeListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnCheckedChangeListener(appCompatCheckBox, new CompoundButton.OnCheckedChangeListener() { // from class: X.15Jy
                        @Override // android.widget.CompoundButton.OnCheckedChangeListener
                        public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                            int iIntValue;
                            AppCompatCheckBox lastCheckedBox;
                            Integer numLIZ;
                            ImSecurityCheckboxConfig imSecurityCheckboxConfig3 = null;
                            if (z) {
                                ImSSEyeOneButtonDialog imSSEyeOneButtonDialog = this.a;
                                Object tag = compoundButton.getTag();
                                if (tag instanceof ImSecurityCheckboxConfig) {
                                    imSecurityCheckboxConfig3 = (ImSecurityCheckboxConfig) tag;
                                }
                                if (imSecurityCheckboxConfig3 != null && (numLIZ = imSecurityCheckboxConfig3.LIZ()) != null) {
                                    iIntValue = numLIZ.intValue();
                                } else {
                                    iIntValue = 0;
                                }
                                imSSEyeOneButtonDialog.setCurSelectedNextDialogId(iIntValue);
                                if (!Intrinsics.areEqual(this.a.getLastCheckedBox(), compoundButton) && (lastCheckedBox = this.a.getLastCheckedBox()) != null) {
                                    lastCheckedBox.setChecked(false);
                                }
                                this.a.setLastCheckedBox(appCompatCheckBox);
                                this.a.updateOnButtonActionWord();
                                return;
                            }
                            if (!Intrinsics.areEqual(this.a.getLastCheckedBox(), compoundButton)) {
                                return;
                            }
                            this.a.setLastCheckedBox(null);
                            this.a.updateOnButtonActionWord();
                        }
                    });
                } else {
                    appCompatCheckBox.setVisibility(8);
                    appCompatCheckBox.setTag(null);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnCheckedChangeListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnCheckedChangeListener(appCompatCheckBox, null);
                }
                i = i2;
            }
            if (imSecurityButtonConfig == null || (strLJII = imSecurityButtonConfig.LJII()) == null) {
                strLJII = "";
            }
            setActionButtonText(strLJII);
            DuxTextView actionButton12 = getActionButton1();
            if (actionButton12 != null) {
                actionButton12.setText(getActionButtonText());
            }
            DuxTextView actionButton13 = getActionButton1();
            if (actionButton13 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(actionButton13, new ACListenerS79S0100000_42(this, 37));
                return;
            }
            return;
        }
        dismiss();
    }

    public ImSSEyeOneButtonDialog(int i, int i2, ImSecurityInterventionConfig imSecurityInterventionConfig, Bundle bundle) {
        super(i, i2, imSecurityInterventionConfig, bundle);
    }
}
