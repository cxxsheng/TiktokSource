package com.ss.android.ugc.aweme.qrcode.aigc.ui;

import X.C10W6;
import X.C1141670fhq;
import X.C548750LXi;
import X.C550120Lb5;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.utils.ScreenUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.qrcode.aigc.vm.QRPreviewFragmentVM;
import com.ss.android.ugc.aweme.qrcode.data.QRStyleItemBean;
import com.ss.android.ugc.aweme.qrcode.experiments.QRCodeTemplateConfig;
import com.ss.android.ugc.aweme.utils.StatusBarUtil;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import java.io.Serializable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS493S0200000_20;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.ALambdaS897S0100000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class QRPreviewDialogFragment extends BottomSheetDialogFragment implements SceneInterface {
    public static final C548750LXi Companion = new Object() { // from class: X.0LXi
    };
    public QRStyleItemBean styleData;
    public final Lazy previewCard$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 668));
    public final Lazy vm$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 669));

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/qrcode/aigc/ui/QRPreviewDialogFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "QRPreviewDialogFragment";
    }

    private final QRCodePreviewCardView getPreviewCard() {
        return (QRCodePreviewCardView) this.previewCard$delegate.getValue();
    }

    public final QRPreviewFragmentVM getVm() {
        return (QRPreviewFragmentVM) this.vm$delegate.getValue();
    }

    private final void initData() {
        QRStyleItemBean qRStyleItemBean = this.styleData;
        if (qRStyleItemBean == null) {
            return;
        }
        QRCodePreviewCardView previewCard = getPreviewCard();
        if (previewCard != null) {
            QRCodeTemplateConfig template = qRStyleItemBean.getStyleModel().getTemplate();
            UrlModel qRUrl = qRStyleItemBean.getQRUrl();
            C550120Lb5 c550120Lb5 = previewCard.c;
            if (c550120Lb5 != null) {
                c550120Lb5.LIZ(template, qRUrl);
            }
        }
        bindDouyinId();
    }

    private final void initView() {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View view = getView();
        if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.btn_cancel)) != null) {
            ViewExtensionFunctionsKt.onDebounceClick(500L, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, new ALambdaS897S0100000_13(this, 620));
        }
        View view2 = getView();
        if (view2 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.be9)) != null) {
            ViewExtensionFunctionsKt.onDebounceClick(500L, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ALambdaS897S0100000_13(this, 621));
        }
    }

    private final void bindDouyinId() {
        TextView textView;
        User curUser;
        String strLIZLLL;
        View view = getView();
        if (view != null && (textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._16j_res_0x7f0ab6de)) != null && (curUser = AccountProxyService.userService().getCurUser()) != null && (strLIZLLL = C10W6.LIZLLL(curUser)) != null && strLIZLLL.length() > 0) {
            textView.setVisibility(0);
            StringBuilder sb = StringBuilderCache.get();
            sb.append(C1141670fhq.LIZ.LJIIIZ());
            sb.append(": ");
            sb.append(strLIZLLL);
            textView.setText(StringBuilderCache.release(sb));
            ViewExtensionFunctionsKt.onDebounceClick(500L, textView, new ALambdaS493S0200000_20(this, curUser, 79));
        }
    }

    private final void changeHeight() {
        Object parent;
        ViewGroup.LayoutParams layoutParams;
        CoordinatorLayout.LayoutParams layoutParams2;
        BottomSheetBehavior bottomSheetBehavior;
        View view;
        if (getDialog() != null) {
            int screenHeight = ScreenUtils.getScreenHeight(AppContextManager.INSTANCE.getApplicationContext()) - StatusBarUtil.getStatusBarHeight();
            View view2 = getView();
            CoordinatorLayout.Behavior behavior = null;
            if (view2 != null) {
                parent = view2.getParent();
            } else {
                parent = null;
            }
            if ((parent instanceof View) && (view = (View) parent) != null) {
                layoutParams = view.getLayoutParams();
            } else {
                layoutParams = null;
            }
            if (layoutParams instanceof CoordinatorLayout.LayoutParams) {
                layoutParams2 = (CoordinatorLayout.LayoutParams) layoutParams;
                if (layoutParams2 != null) {
                    behavior = layoutParams2.getBehavior();
                }
            } else {
                layoutParams2 = null;
            }
            if ((behavior instanceof BottomSheetBehavior) && (bottomSheetBehavior = (BottomSheetBehavior) behavior) != null) {
                bottomSheetBehavior.setPeekHeight(screenHeight);
                bottomSheetBehavior.setHideable(true);
            }
            if (layoutParams2 != null) {
                ((ViewGroup.MarginLayoutParams) layoutParams2).height = screenHeight;
            }
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(1, R.style.__res_0x7f120a73);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Serializable serializable;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        Bundle arguments = getArguments();
        QRStyleItemBean qRStyleItemBean = null;
        if (arguments != null) {
            serializable = arguments.getSerializable("style_data");
        } else {
            serializable = null;
        }
        if (serializable instanceof QRStyleItemBean) {
            qRStyleItemBean = (QRStyleItemBean) serializable;
        }
        this.styleData = qRStyleItemBean;
        changeHeight();
        initView();
        initData();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2c33, viewGroup, false);
    }
}
