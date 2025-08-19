package com.ss.android.ugc.aweme.compliance.protection.antiaddiction.ui.fasttimemanager.dialog.v2;

import X.C1322650kPk;
import X.C1322700kPp;
import Y.ACListenerS18S0400000_28;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.ALambdaS553S0200000_28;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public abstract class BaseHalfPopupStyle23DialogFragment extends BaseHalfPopupDialogFragment {
    public int currentSelectedIndex;

    public abstract C1322650kPk getDayStyleModel();

    public abstract C1322650kPk getNightStyleModel();

    @Override // com.ss.android.ugc.aweme.compliance.protection.antiaddiction.ui.fasttimemanager.dialog.v2.BaseHalfPopupDialogFragment, com.ss.android.ugc.aweme.compliance.protection.antiaddiction.ui.fasttimemanager.dialog.BaseTimeManagerDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/compliance/protection/antiaddiction/ui/fasttimemanager/dialog/v2/BaseHalfPopupStyle23DialogFragment";
    }

    @Override // com.ss.android.ugc.aweme.compliance.protection.antiaddiction.ui.fasttimemanager.dialog.v2.BaseHalfPopupDialogFragment, com.ss.android.ugc.aweme.compliance.protection.antiaddiction.ui.fasttimemanager.dialog.BaseTimeManagerDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "BaseHalfPopupStyle23DialogFragment";
    }

    @Override // com.ss.android.ugc.aweme.compliance.protection.antiaddiction.ui.fasttimemanager.dialog.v2.BaseHalfPopupDialogFragment
    public void initView(View root) {
        C1322650kPk dayStyleModel;
        Intrinsics.checkNotNullParameter(root, "root");
        if (isNight()) {
            dayStyleModel = getNightStyleModel();
        } else {
            dayStyleModel = getDayStyleModel();
        }
        if (dayStyleModel == null) {
            dismiss();
            return;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(root, R.id.kg__res_0x7f0a4737).setBackground(dayStyleModel.LIZ);
        updateIconView(root, dayStyleModel.LIZIZ);
        updateSelection(dayStyleModel.LIZLLL.LIZIZ, dayStyleModel, initOption(root, dayStyleModel));
        updateTitle(root, dayStyleModel.LIZJ, dayStyleModel.LIZLLL.LIZ.get(this.currentSelectedIndex).intValue());
        updateButton(root, dayStyleModel.LJ, new ALambdaS553S0200000_28(dayStyleModel, this, 24));
        updateLink(root, dayStyleModel.LJFF);
    }

    private final View initOption(View view, C1322650kPk c1322650kPk) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.soh);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.soi);
        if (isNight()) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(0);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2);
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(8);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, R.id.soe), new ACListenerS18S0400000_28(this, c1322650kPk, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, view, 0));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, R.id.sof), new ACListenerS18S0400000_28(this, c1322650kPk, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, view, 1));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, R.id.sog), new ACListenerS18S0400000_28(this, c1322650kPk, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, view, 2));
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    public final void updateSelection(int i, C1322650kPk c1322650kPk, View view) {
        this.currentSelectedIndex = i;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.soe);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        updateSelection$setOptionView(this, c1322650kPk, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, 0);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.sof);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        updateSelection$setOptionView(this, c1322650kPk, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, 1);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.sog);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        updateSelection$setOptionView(this, c1322650kPk, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, 2);
    }

    public static final void updateSelection$setOptionView(BaseHalfPopupStyle23DialogFragment baseHalfPopupStyle23DialogFragment, C1322650kPk c1322650kPk, View view, int i) {
        int i2;
        Drawable drawable;
        int i3 = baseHalfPopupStyle23DialogFragment.currentSelectedIndex;
        if (i3 == i) {
            i2 = c1322650kPk.LIZLLL.LIZJ;
        } else {
            i2 = c1322650kPk.LIZLLL.LIZLLL;
        }
        if (i3 == i) {
            drawable = c1322650kPk.LIZLLL.LJ;
        } else {
            drawable = c1322650kPk.LIZLLL.LJFF;
        }
        float[] fArr = HalfPopupStyleModelUtils.LIZ;
        C1322700kPp c1322700kPpLIZIZ = HalfPopupStyleModelUtils.LIZIZ(c1322650kPk.LIZLLL.LIZ.get(i).intValue(), baseHalfPopupStyle23DialogFragment.isNight());
        view.setBackground(drawable);
        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.sok)).setTextColor(i2);
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.soq);
        textView.setText(c1322700kPpLIZIZ.LIZIZ);
        textView.setTextColor(i2);
        TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.sop);
        if (textView2 != null) {
            textView2.setText(c1322700kPpLIZIZ.LIZJ);
            textView2.setTextColor(i2);
        }
    }
}
