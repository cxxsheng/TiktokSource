package com.ss.android.ugc.aweme.im.security.detectors.skyeye.dialogs;

import X.C15K4;
import android.os.Bundle;
import android.view.View;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.security.detectors.skyeye.bean.ImSecurityButtonConfig;
import com.ss.android.ugc.aweme.im.security.detectors.skyeye.bean.ImSecurityInterventionConfig;
import com.ss.android.ugc.aweme.im.security.detectors.skyeye.dialogs.ImSSEyeOneButtonWaitDialog;
import com.ss.android.ugc.aweme.util.CountDownTimer;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import t.TimonTransmit;

/* loaded from: classes38.dex */
public final class ImSSEyeOneButtonWaitDialog extends ImSSEyeOneButtonDialog {
    public static final C15K4 Companion = new Object() { // from class: X.15K4
    };
    public CountDownTimer countDownTimer;
    public long remainingTime;

    public ImSSEyeOneButtonWaitDialog() {
        this(-1, -1, null, null);
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        CountDownTimer countDownTimer = this.countDownTimer;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
    }

    @Override // com.ss.android.ugc.aweme.im.security.detectors.skyeye.dialogs.ImSecuritySkyEyeDialog, androidx.fragment.app.Fragment
    public void onPause() throws NoSuchMethodException, SecurityException {
        super.onPause();
        CountDownTimer countDownTimer = this.countDownTimer;
        if (countDownTimer != null) {
            countDownTimer.pause();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() throws NoSuchMethodException, SecurityException {
        super.onResume();
        DuxTextView actionButton1 = getActionButton1();
        if (actionButton1 != null) {
            TimonTransmit.android_view_View_post(actionButton1, new Runnable() { // from class: X.15K0
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    CountDownTimer countDownTimer = this.a.countDownTimer;
                    if (countDownTimer != null) {
                        countDownTimer.resume();
                    }
                }
            });
        }
    }

    private final void initCountDownTimer() {
        boolean z;
        long jIntValue;
        CountDownTimer countDownTimer;
        ImSecurityInterventionConfig param;
        Integer numLJIILLIIL;
        Integer numLJIIJ;
        ImSecurityInterventionConfig param2 = getParam();
        if (param2 != null && (numLJIIJ = param2.LJIIJ()) != null && numLJIIJ.intValue() == 2) {
            z = true;
        } else {
            z = false;
        }
        if (z && (param = getParam()) != null && (numLJIILLIIL = param.LJIILLIIL()) != null) {
            jIntValue = numLJIILLIIL.intValue();
        } else {
            jIntValue = 0;
        }
        this.remainingTime = jIntValue;
        if (jIntValue > 0) {
            this.countDownTimer = new CountDownTimer(jIntValue * 1000, 1000L, new CountDownTimer.CountDownTimerListener() { // from class: X.15K1
                @Override // com.ss.android.ugc.aweme.util.CountDownTimer.CountDownTimerListener
                public final void onStart() {
                }

                @Override // com.ss.android.ugc.aweme.util.CountDownTimer.CountDownTimerListener
                public final void onFinish() {
                    ImSSEyeOneButtonWaitDialog imSSEyeOneButtonWaitDialog = this.a;
                    imSSEyeOneButtonWaitDialog.remainingTime = 0L;
                    imSSEyeOneButtonWaitDialog.updateOnButtonActionWord();
                }

                @Override // com.ss.android.ugc.aweme.util.CountDownTimer.CountDownTimerListener
                public final void onTick(long j) {
                    ImSSEyeOneButtonWaitDialog imSSEyeOneButtonWaitDialog = this.a;
                    imSSEyeOneButtonWaitDialog.remainingTime = j / 1000;
                    imSSEyeOneButtonWaitDialog.updateOnButtonActionWord();
                }
            });
            DuxTextView actionButton1 = getActionButton1();
            if (actionButton1 != null) {
                TimonTransmit.android_view_View_post(actionButton1, new Runnable() { // from class: X.15Jz
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        CountDownTimer countDownTimer2 = this.a.countDownTimer;
                        if (countDownTimer2 != null) {
                            countDownTimer2.start();
                        }
                    }
                });
                return;
            }
            return;
        }
        CountDownTimer countDownTimer2 = this.countDownTimer;
        if (countDownTimer2 != null && countDownTimer2.isRunning() && (countDownTimer = this.countDownTimer) != null) {
            countDownTimer.cancel();
        }
        this.countDownTimer = null;
    }

    @Override // com.ss.android.ugc.aweme.im.security.detectors.skyeye.dialogs.ImSSEyeOneButtonDialog
    public void updateOnButtonActionWord() {
        List<ImSecurityButtonConfig> listLIZIZ;
        ImSecurityInterventionConfig param;
        List<ImSecurityButtonConfig> listLIZIZ2;
        ImSecurityButtonConfig imSecurityButtonConfig;
        Integer numLIZIZ;
        String actionButtonText;
        super.updateOnButtonActionWord();
        DuxTextView actionButton1 = getActionButton1();
        if (actionButton1 != null) {
            if (this.remainingTime != 0) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(getActionButtonText());
                sb.append((char) 65288);
                sb.append(this.remainingTime);
                sb.append("s）");
                actionButtonText = StringBuilderCache.release(sb);
            } else {
                actionButtonText = getActionButtonText();
            }
            actionButton1.setText(actionButtonText);
        }
        DuxTextView actionButton12 = getActionButton1();
        if (actionButton12 != null) {
            ImSecurityInterventionConfig param2 = getParam();
            boolean z = false;
            if (param2 == null || (listLIZIZ = param2.LIZIZ()) == null || listLIZIZ.size() < 1 || (param = getParam()) == null || (listLIZIZ2 = param.LIZIZ()) == null || (imSecurityButtonConfig = listLIZIZ2.get(0)) == null || (numLIZIZ = imSecurityButtonConfig.LIZIZ()) == null || numLIZIZ.intValue() != 1 ? this.remainingTime == 0 : !(getLastCheckedBox() == null || this.remainingTime != 0)) {
                z = true;
            }
            actionButton12.setEnabled(z);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.security.detectors.skyeye.dialogs.ImSSEyeOneButtonDialog, com.ss.android.ugc.aweme.im.security.detectors.skyeye.dialogs.ImSecuritySkyEyeDialog, com.ss.android.ugc.aweme.im.security.detectors.skyeye.dialogs.ImBaseSecuritySkyEyeDialog, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) throws JSONException {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        ImSecurityInterventionConfig param = getParam();
        if (param != null) {
            initOneButtonType(param, view);
        }
        initCountDownTimer();
        updateOnButtonActionWord();
    }

    public ImSSEyeOneButtonWaitDialog(int i, int i2, ImSecurityInterventionConfig imSecurityInterventionConfig, Bundle bundle) {
        super(i, i2, imSecurityInterventionConfig, bundle);
    }
}
