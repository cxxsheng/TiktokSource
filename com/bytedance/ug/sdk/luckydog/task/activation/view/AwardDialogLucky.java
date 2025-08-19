package com.bytedance.ug.sdk.luckydog.task.activation.view;

import X.C05NM;
import X.C05NN;
import X.C1758220vkH;
import android.content.Context;
import android.graphics.Typeface;
import android.view.View;
import android.widget.TextView;
import com.bytedance.ug.sdk.luckydog.api.depend.ILuckyDogAppConfig;
import com.bytedance.ug.sdk.luckydog.api.manager.LuckyDogApiConfigManager;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class AwardDialogLucky extends BaseLuckyActivationDialog {
    public final C1758220vkH dialogModel;

    @Override // com.bytedance.ug.sdk.luckydog.task.activation.view.BaseLuckyActivationDialog
    public int getLayoutId() {
        return R.layout.__res_0x7f0d0353;
    }

    public final C1758220vkH getDialogModel() {
        return this.dialogModel;
    }

    @Override // com.bytedance.ug.sdk.luckydog.task.activation.view.BaseLuckyActivationDialog
    public View getContainerView() {
        View award_dialog_cl = findViewById(R.id.bgs);
        Intrinsics.checkExpressionValueIsNotNull(award_dialog_cl, "award_dialog_cl");
        return award_dialog_cl;
    }

    @Override // com.bytedance.ug.sdk.luckydog.task.activation.view.BaseLuckyActivationDialog
    public void initView() {
        Typeface typefaceLIZ;
        TextView award_coin_num_tv = (TextView) findViewById(R.id.bgq);
        Intrinsics.checkExpressionValueIsNotNull(award_coin_num_tv, "award_coin_num_tv");
        C1758220vkH c1758220vkH = this.dialogModel;
        String strValueOf = null;
        if (c1758220vkH != null) {
            strValueOf = String.valueOf(c1758220vkH.LIZIZ);
        }
        award_coin_num_tv.setText(strValueOf);
        TextView textView = (TextView) findViewById(R.id._2nj_res_0x7f0aba2e);
        if (textView != null) {
            LuckyDogApiConfigManager.INSTANCE.getClass();
            ILuckyDogAppConfig iLuckyDogAppConfig = LuckyDogApiConfigManager.LJFF;
            if (iLuckyDogAppConfig == null || (typefaceLIZ = iLuckyDogAppConfig.LIZ()) == null) {
                typefaceLIZ = Typeface.DEFAULT_BOLD;
            }
            textView.setTypeface(typefaceLIZ);
        }
    }

    public AwardDialogLucky(Context context, C1758220vkH c1758220vkH, C05NM c05nm, C05NN c05nn) {
        super(context, c05nm, c05nn);
        this.dialogModel = c1758220vkH;
    }
}
