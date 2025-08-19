package com.bytedance.ies.ugc.aweme.learning.page;

import X.C1109150erO;
import X.C1359780lNd;
import X.C1360010lO0;
import X.C1362860lSb;
import Y.ACListenerS40S0100000_2;
import android.app.Dialog;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatDelegate;
import androidx.appcompat.app.AppCompatDialog;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.graphics.ColorUtils;
import androidx.lifecycle.ViewModelProvider;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aweme.learning.page.quickaction.InterestLabelPresenter;
import com.bytedance.ies.ugc.aweme.learning.setting.InterestSelectionDialogConfigFetcher;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModelOwner;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class XTabInterestSelectionDialogFragment extends BottomSheetDialogFragment implements QViewModelOwner, SceneInterface {
    public InterestLabelPresenter mInterestLabelPresenter;
    public static final C1359780lNd Companion = new Object() { // from class: X.0lNd
    };
    public static final List<Integer> COLORS = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#AB4CF4")), Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#20D5EC")), Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#30EEC0")), Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FACE15")), Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FF851D")), Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#ED3495"))});
    public static final List<Integer> ALPHAS = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{38, 51, 64, 102, 51, 38});
    public static final int LABEL_BG_DEFAULT_COLOR = ColorUtils.setAlphaComponent(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#161823"), 13);
    public static final int DEFAULT_SKIP_TEXT = R.string.__res_0x7f11506b;
    public static final int DEFAULT_CONFIRM_TEXT = R.string.__res_0x7f11506a;
    public static final int DEFAULT_DIALOG_TITLE = R.string.__res_0x7f115077;
    public static final int DEFAULT_DIALOG_DESCRIPTION = R.string.__res_0x7f11505b;

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/bytedance/ies/ugc/aweme/learning/page/XTabInterestSelectionDialogFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "XTabInterestSelectionDialogFragment";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModelOwner
    public ViewModelProvider.Factory getFactory() {
        return new ViewModelProvider.NewInstanceFactory();
    }

    private final int getPeekHeight() {
        return (getResources().getDisplayMetrics().heightPixels * 7) / 10;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        InterestLabelPresenter interestLabelPresenter = this.mInterestLabelPresenter;
        if (interestLabelPresenter != null) {
            interestLabelPresenter.unbind();
        }
        this.mInterestLabelPresenter = null;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        AppCompatDialog appCompatDialog;
        AppCompatDelegate delegate;
        View viewFindViewById;
        super.onStart();
        Dialog dialog = getDialog();
        if ((dialog instanceof BottomSheetDialog) && (appCompatDialog = (AppCompatDialog) dialog) != null && (delegate = appCompatDialog.getDelegate()) != null && (viewFindViewById = delegate.findViewById(R.id.ehu)) != null) {
            BottomSheetBehavior.from(viewFindViewById).setPeekHeight(getPeekHeight());
        }
    }

    public final void setInterestLabelPresenter(InterestLabelPresenter presenter) {
        Intrinsics.checkNotNullParameter(presenter, "presenter");
        this.mInterestLabelPresenter = presenter;
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        return new BottomSheetDialog(requireContext(), R.style.__res_0x7f120d03);
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onDismiss(dialog);
    }

    private final void initViewForLowPanel(View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.xkn);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
        }
        AppCompatTextView appCompatTextView = (AppCompatTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ir__res_0x7f0a3c62);
        if (appCompatTextView != null) {
            appCompatTextView.setTextSize(1, 18.0f);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.n6l);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
            ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.getLayoutParams();
            if ((layoutParams instanceof FrameLayout.LayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                marginLayoutParams.setMarginEnd(0);
                marginLayoutParams.setMarginStart(0);
            }
        }
    }

    private final void initViewForHighPanel(View view) throws Resources.NotFoundException {
        CharSequence text;
        CharSequence text2;
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.xkn);
        if (textView != null) {
            C1109150erO c1109150erOLIZ = InterestSelectionDialogConfigFetcher.LIZ();
            if (c1109150erOLIZ == null || (text2 = c1109150erOLIZ.LIZLLL()) == null) {
                text2 = textView.getResources().getText(DEFAULT_DIALOG_DESCRIPTION);
                Intrinsics.checkNotNullExpressionValue(text2, "getText(...)");
            }
            textView.setText(text2);
        }
        TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ir__res_0x7f0a3c62);
        if (textView2 != null) {
            C1109150erO c1109150erOLIZ2 = InterestSelectionDialogConfigFetcher.LIZ();
            if (c1109150erOLIZ2 == null || (text = c1109150erOLIZ2.LJ()) == null) {
                text = textView2.getResources().getText(DEFAULT_DIALOG_TITLE);
                Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
            }
            textView2.setText(text);
        }
    }

    private final void initView(View view) throws Resources.NotFoundException {
        CharSequence text;
        CharSequence text2;
        if (C1360010lO0.LIZ() == 2) {
            initViewForHighPanel(view);
        } else {
            initViewForLowPanel(view);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.iv_close);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS40S0100000_2(this, 1120));
        }
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.xo9);
        if (textView != null) {
            C1109150erO c1109150erOLIZ = InterestSelectionDialogConfigFetcher.LIZ();
            if (c1109150erOLIZ == null || (text2 = c1109150erOLIZ.LIZ()) == null) {
                text2 = textView.getResources().getText(DEFAULT_SKIP_TEXT);
                Intrinsics.checkNotNullExpressionValue(text2, "getText(...)");
            }
            textView.setText(text2);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ACListenerS40S0100000_2(this, 1121));
            C1362860lSb.LJ(0.75f, textView);
        }
        TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ir__res_0x7f0a3c62);
        if (textView2 != null) {
            C1109150erO c1109150erOLIZ2 = InterestSelectionDialogConfigFetcher.LIZ();
            if (c1109150erOLIZ2 == null || (text = c1109150erOLIZ2.LJ()) == null) {
                text = textView2.getResources().getText(DEFAULT_DIALOG_TITLE);
                Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
            }
            textView2.setText(text);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        InterestLabelPresenter interestLabelPresenter = this.mInterestLabelPresenter;
        if (interestLabelPresenter != null) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ogd);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
            interestLabelPresenter.bind(null, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, null);
        }
        initView(view);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2161, viewGroup, false);
    }
}
