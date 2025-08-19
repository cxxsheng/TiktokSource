package com.ss.android.ugc.aweme.compliance.protection.teenmode.ui.dialog.opt;

import X.AbstractC1004080c7v;
import X.C922503cK;
import X.C971990bIA;
import X.C972000bIB;
import android.content.Context;
import android.view.View;
import android.widget.TextView;
import com.facebook.drawee.view.DraweeView;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class ElderModeDialog extends AbsOptTeenGuideDialog {
    public final AbstractC1004080c7v baseElderModeGuideDialogConfig;
    public final int buttonType;
    public final int contentResId;
    public final String enterButtonText;
    public final String exitButtonText;

    @Override // com.ss.android.ugc.aweme.compliance.protection.teenmode.ui.dialog.opt.AbsOptTeenGuideDialog
    public boolean needAdjustFontStyle() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.compliance.protection.teenmode.ui.dialog.opt.AbsOptTeenGuideDialog
    public int getButtonType() {
        return this.buttonType;
    }

    @Override // com.ss.android.ugc.aweme.compliance.protection.teenmode.ui.dialog.opt.AbsOptTeenGuideDialog
    public int getContentResId() {
        return this.contentResId;
    }

    @Override // com.ss.android.ugc.aweme.compliance.protection.teenmode.ui.dialog.opt.AbsOptTeenGuideDialog
    public String getEnterButtonText() {
        return this.enterButtonText;
    }

    @Override // com.ss.android.ugc.aweme.compliance.protection.teenmode.ui.dialog.opt.AbsOptTeenGuideDialog
    public String getExitButtonText() {
        return this.exitButtonText;
    }

    @Override // com.ss.android.ugc.aweme.compliance.protection.teenmode.ui.dialog.AbsNewUpdatedTeenGuideDialog
    public void adjustSmallDeviceSizeGearFirst() {
        super.adjustSmallDeviceSizeGearFirst();
        View viewFindViewById = findViewById(R.id.snz);
        if (viewFindViewById != null) {
            C922503cK.LIZ(viewFindViewById, 0.0f, 8.0f, 0.0f, 13);
        }
        View viewFindViewById2 = findViewById(R.id.sn0);
        if (viewFindViewById2 != null) {
            C922503cK.LIZ(viewFindViewById2, 8.0f, 0.0f, 0.0f, 14);
        }
    }

    @Override // com.ss.android.ugc.aweme.compliance.protection.teenmode.ui.dialog.AbsNewUpdatedTeenGuideDialog
    public void adjustSmallDeviceSizeGearSecond() {
        super.adjustSmallDeviceSizeGearSecond();
        View viewFindViewById = findViewById(R.id.snz);
        if (viewFindViewById != null) {
            C922503cK.LIZ(viewFindViewById, 0.0f, 6.0f, 0.0f, 13);
        }
        View viewFindViewById2 = findViewById(R.id.sn0);
        if (viewFindViewById2 != null) {
            C922503cK.LIZ(viewFindViewById2, 6.0f, 0.0f, 0.0f, 14);
        }
    }

    @Override // com.ss.android.ugc.aweme.compliance.protection.teenmode.ui.dialog.opt.AbsOptTeenGuideDialog
    public void initContent() {
        TextView textView = (TextView) findViewById(R.id.sn1);
        if (textView != null) {
            textView.setText(this.baseElderModeGuideDialogConfig.LIZLLL);
        }
        TextView textView2 = (TextView) findViewById(R.id.snr);
        if (textView2 != null) {
            textView2.setText(this.baseElderModeGuideDialogConfig.LIZ(0));
        }
        TextView textView3 = (TextView) findViewById(R.id.sns);
        if (textView3 != null) {
            textView3.setText(this.baseElderModeGuideDialogConfig.LIZ(1));
        }
        TextView textView4 = (TextView) findViewById(R.id.snt);
        if (textView4 != null) {
            textView4.setText(this.baseElderModeGuideDialogConfig.LIZ(2));
        }
        TextView textView5 = (TextView) findViewById(R.id.snu);
        if (textView5 != null) {
            textView5.setText(this.baseElderModeGuideDialogConfig.LIZ(3));
        }
        AbstractC1004080c7v abstractC1004080c7v = this.baseElderModeGuideDialogConfig;
        if (abstractC1004080c7v instanceof C971990bIA) {
            DraweeView draweeView = (DraweeView) findViewById(R.id.snv);
            if (draweeView != null) {
                draweeView.setImageBitmap(((C971990bIA) this.baseElderModeGuideDialogConfig).LJ.get(0).getSecond());
            }
            DraweeView draweeView2 = (DraweeView) findViewById(R.id.snw);
            if (draweeView2 != null) {
                draweeView2.setImageBitmap(((C971990bIA) this.baseElderModeGuideDialogConfig).LJ.get(1).getSecond());
            }
            DraweeView draweeView3 = (DraweeView) findViewById(R.id.snx);
            if (draweeView3 != null) {
                draweeView3.setImageBitmap(((C971990bIA) this.baseElderModeGuideDialogConfig).LJ.get(2).getSecond());
            }
            DraweeView draweeView4 = (DraweeView) findViewById(R.id.sny);
            if (draweeView4 != null) {
                draweeView4.setImageBitmap(((C971990bIA) this.baseElderModeGuideDialogConfig).LJ.get(3).getSecond());
                return;
            }
            return;
        }
        if (abstractC1004080c7v instanceof C972000bIB) {
            SimpleDraweeView simpleDraweeView = (SimpleDraweeView) findViewById(R.id.snv);
            if (simpleDraweeView != null) {
                simpleDraweeView.setActualImageResource(((C972000bIB) this.baseElderModeGuideDialogConfig).LJ.get(0).getSecond().intValue());
            }
            SimpleDraweeView simpleDraweeView2 = (SimpleDraweeView) findViewById(R.id.snw);
            if (simpleDraweeView2 != null) {
                simpleDraweeView2.setActualImageResource(((C972000bIB) this.baseElderModeGuideDialogConfig).LJ.get(1).getSecond().intValue());
            }
            SimpleDraweeView simpleDraweeView3 = (SimpleDraweeView) findViewById(R.id.snx);
            if (simpleDraweeView3 != null) {
                simpleDraweeView3.setActualImageResource(((C972000bIB) this.baseElderModeGuideDialogConfig).LJ.get(2).getSecond().intValue());
            }
            SimpleDraweeView simpleDraweeView4 = (SimpleDraweeView) findViewById(R.id.sny);
            if (simpleDraweeView4 == null) {
                return;
            }
            simpleDraweeView4.setActualImageResource(((C972000bIB) this.baseElderModeGuideDialogConfig).LJ.get(3).getSecond().intValue());
            return;
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ElderModeDialog(Context context, AbstractC1004080c7v baseElderModeGuideDialogConfig) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(baseElderModeGuideDialogConfig, "baseElderModeGuideDialogConfig");
        this.baseElderModeGuideDialogConfig = baseElderModeGuideDialogConfig;
        this.contentResId = R.layout.__res_0x7f0d0a52;
        this.enterButtonText = baseElderModeGuideDialogConfig.LIZ;
        this.exitButtonText = baseElderModeGuideDialogConfig.LIZIZ;
        this.buttonType = baseElderModeGuideDialogConfig.LIZJ;
    }
}
