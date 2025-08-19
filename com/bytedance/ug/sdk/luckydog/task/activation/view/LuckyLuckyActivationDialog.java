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
public final class LuckyLuckyActivationDialog extends BaseLuckyActivationDialog {
    public final C1758220vkH dialogModel;

    @Override // com.bytedance.ug.sdk.luckydog.task.activation.view.BaseLuckyActivationDialog
    public int getLayoutId() {
        return R.layout.__res_0x7f0d00c2;
    }

    @Override // com.bytedance.ug.sdk.luckydog.task.activation.view.BaseLuckyActivationDialog
    public View getContainerView() {
        View activation_dialog_fl = findViewById(R.id.va);
        Intrinsics.checkExpressionValueIsNotNull(activation_dialog_fl, "activation_dialog_fl");
        return activation_dialog_fl;
    }

    @Override // com.bytedance.ug.sdk.luckydog.task.activation.view.BaseLuckyActivationDialog
    public void initView() {
        Typeface typefaceLIZ;
        String strValueOf;
        TextView textView = (TextView) findViewById(R.id.u__res_0x7f0a03b1);
        String str = null;
        if (textView != null) {
            C1758220vkH c1758220vkH = this.dialogModel;
            if (c1758220vkH != null) {
                strValueOf = String.valueOf(c1758220vkH.LIZIZ);
            } else {
                strValueOf = null;
            }
            textView.setText(strValueOf);
        }
        TextView textView2 = (TextView) findViewById(R.id.vc);
        if (textView2 != null) {
            C1758220vkH c1758220vkH2 = this.dialogModel;
            if (c1758220vkH2 != null) {
                str = c1758220vkH2.LIZ;
            }
            textView2.setText(str);
        }
        TextView textView3 = (TextView) findViewById(R.id.vc);
        if (textView3 != null) {
            LuckyDogApiConfigManager.INSTANCE.getClass();
            ILuckyDogAppConfig iLuckyDogAppConfig = LuckyDogApiConfigManager.LJFF;
            if (iLuckyDogAppConfig == null || (typefaceLIZ = iLuckyDogAppConfig.LIZ()) == null) {
                typefaceLIZ = Typeface.DEFAULT_BOLD;
            }
            textView3.setTypeface(typefaceLIZ);
        }
    }

    public LuckyLuckyActivationDialog(Context context, C1758220vkH c1758220vkH, C05NM c05nm, C05NN c05nn) {
        super(context, c05nm, c05nn);
        this.dialogModel = c1758220vkH;
    }
}
