package com.ss.android.ugc.aweme.dsp.luna;

import X.C12P2;
import X.C12Y5;
import X.C1766660vxt;
import X.C2196311Aqo;
import android.content.Context;
import android.os.Bundle;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil;
import com.ss.android.ugc.aweme.dsp.download.DownloadCancelClickArea;
import com.ss.android.ugc.aweme.dsp.download.LunaDownloadUtils;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class LunaDownloadPauseDialog extends LunaDownloadPauseBaseDialog {
    public static final C12Y5 Companion = new Object() { // from class: X.12Y5
    };
    public String cachedMsg;
    public String displayProgress;
    public C2196311Aqo logParams;

    private final int getMaxTime() {
        return C1766660vxt.LIZ().LJII().LIZJ();
    }

    private final int getTextThreshold() {
        return C1766660vxt.LIZ().LJII().LIZLLL();
    }

    private final boolean isDialogTextOpt() {
        return C1766660vxt.LIZ().LJII().LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.dsp.luna.LunaDownloadPauseBaseDialog
    public void onCancel() {
        MusicLoggerUtil.LJIJJ(this.logParams, DownloadCancelClickArea.CONTINUE.getValue(), this.displayProgress);
        String str = C12P2.LIZ;
        C12P2.LJI();
    }

    @Override // com.ss.android.ugc.aweme.dsp.luna.LunaDownloadPauseBaseDialog
    public void onContinueClick() {
        String str = C12P2.LIZ;
        C12P2.LJI();
        MusicLoggerUtil.LJIJJ(this.logParams, DownloadCancelClickArea.CONTINUE.getValue(), this.displayProgress);
        dismiss();
    }

    @Override // com.ss.android.ugc.aweme.dsp.luna.LunaDownloadPauseBaseDialog
    public void onDownloadManagerClick() {
        LunaDownloadUtils.LJIILL();
        MusicLoggerUtil.LJIJJ(this.logParams, DownloadCancelClickArea.MANAGER.getValue(), this.displayProgress);
        dismiss();
    }

    @Override // com.ss.android.ugc.aweme.dsp.luna.LunaDownloadPauseBaseDialog
    public void onPauseClick() {
        C12P2.LJFF(true);
        MusicLoggerUtil.LJIJJ(this.logParams, DownloadCancelClickArea.PAUSE.getValue(), this.displayProgress);
        dismiss();
    }

    @Override // android.app.Dialog
    public Bundle onSaveInstanceState() {
        Bundle bundleOnSaveInstanceState = super.onSaveInstanceState();
        Intrinsics.checkNotNullExpressionValue(bundleOnSaveInstanceState, "onSaveInstanceState(...)");
        String str = this.cachedMsg;
        if (str != null && str.length() > 0) {
            bundleOnSaveInstanceState.putString("md_luna_download_pause_dialog_message", this.cachedMsg);
            bundleOnSaveInstanceState.putString("md_luna_download_pause_dialog_progress", this.displayProgress);
        }
        return bundleOnSaveInstanceState;
    }

    public final void setLogParams(C2196311Aqo c2196311Aqo) {
        this.logParams = c2196311Aqo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LunaDownloadPauseDialog(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.displayProgress = "";
    }

    @Override // com.ss.android.ugc.aweme.dsp.luna.LunaDownloadPauseBaseDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        initView(bundle);
        C12P2.LIZIZ++;
        MusicLoggerUtil.LJIJJLI(this.logParams, this.displayProgress);
    }

    private final void initView(Bundle bundle) {
        String string;
        String string2;
        if (bundle == null || (string = bundle.getString("md_luna_download_pause_dialog_progress")) == null) {
            string = "";
        }
        this.displayProgress = string;
        if (bundle != null && (string2 = bundle.getString("md_luna_download_pause_dialog_message")) != null) {
            this.cachedMsg = string2;
        }
        String str = this.cachedMsg;
        if (str != null) {
            TextView tvMessage = getTvMessage();
            if (tvMessage != null) {
                tvMessage.setText(str);
            }
            TextView tvMessage2 = getTvMessage();
            if (tvMessage2 != null) {
                tvMessage2.setVisibility(0);
                return;
            }
            return;
        }
        TextView tvMessage3 = getTvMessage();
        if (tvMessage3 == null) {
            return;
        }
        tvMessage3.setVisibility(8);
    }

    public final void show(float f, Integer num) {
        int iIntValue;
        float fMin = Math.min(Math.max(0.0f, f), 100.0f);
        this.displayProgress = String.valueOf(fMin);
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = -1;
        }
        this.cachedMsg = generateMessage(fMin, iIntValue);
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(this);
    }

    public final void updateProgress(float f, Integer num) {
        int iIntValue;
        this.displayProgress = String.valueOf(f);
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = -1;
        }
        String strGenerateMessage = generateMessage(f, iIntValue);
        this.cachedMsg = strGenerateMessage;
        if (strGenerateMessage != null) {
            TextView tvMessage = getTvMessage();
            if (tvMessage != null) {
                tvMessage.setText(strGenerateMessage);
            }
            TextView tvMessage2 = getTvMessage();
            if (tvMessage2 != null) {
                tvMessage2.setVisibility(0);
                return;
            }
            return;
        }
        TextView tvMessage3 = getTvMessage();
        if (tvMessage3 == null) {
            return;
        }
        tvMessage3.setVisibility(8);
    }

    private final String generateMessage(float f, int i) {
        if (f == 100.0f) {
            i = 0;
        } else if (i >= getMaxTime() || i < 0) {
            i = getMaxTime();
        }
        if (isDialogTextOpt()) {
            return C1766660vxt.LIZ().LJII().LIZ();
        }
        if (f >= getTextThreshold()) {
            String string = getContext().getString(R.string.__res_0x7f1155e2);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            String str = String.format(string, Arrays.copyOf(new Object[]{String.valueOf(i)}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            return str;
        }
        String string2 = getContext().getString(R.string.__res_0x7f115610);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        String str2 = String.format(string2, Arrays.copyOf(new Object[]{FakeProgressHandler.LIZ(f), String.valueOf(i)}, 2));
        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        return str2;
    }
}
