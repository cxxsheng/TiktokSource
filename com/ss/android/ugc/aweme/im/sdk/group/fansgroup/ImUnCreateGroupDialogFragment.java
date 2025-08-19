package com.ss.android.ugc.aweme.im.sdk.group.fansgroup;

import X.C1740710vI2;
import X.C1846880y3H;
import X.C557080LmJ;
import android.app.Dialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.im.sdk.chat.input.gifsearch.ImHintDialogFragment;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.model.GroupActionCheckFilterInfo;
import com.ss.android.ugc.aweme.im.sdk.view.MaxHeightNestedScrollView;
import com.ss.android.ugc.aweme.im.zoom.ZoomUtils;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes6.dex */
public final class ImUnCreateGroupDialogFragment extends ImHintDialogFragment {
    public static final C557080LmJ Companion = new Object() { // from class: X.0LmJ
    };
    public static final float DIALOG_HEIGHT_MAX = (ScreenUtils.getScreenHeight(C1740710vI2.LIZJ()) * 60) / 100.0f;
    public DuxTextView actionDescTv;
    public RecyclerView ruleRv;
    public DuxTextView subTitleTv;
    public RemoteImageView titleIcon;
    public DuxTextView titleTv;

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.input.gifsearch.ImHintDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/im/sdk/group/fansgroup/ImUnCreateGroupDialogFragment";
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.input.gifsearch.ImHintDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "ImUnCreateGroupDialogFragment";
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        Dialog dialog;
        View viewFindViewById;
        super.onStart();
        Dialog dialog2 = getDialog();
        if (dialog2 != null) {
            dialog2.setCancelable(true);
        }
        Dialog dialog3 = getDialog();
        if (dialog3 != null) {
            dialog3.setCanceledOnTouchOutside(true);
        }
        if ((getDialog() instanceof BottomSheetDialog) && (dialog = getDialog()) != null && (viewFindViewById = dialog.findViewById(R.id.ehu)) != null) {
            BottomSheetBehavior.from(viewFindViewById).setPeekHeight(ScreenUtils.getScreenHeight(getContext()));
        }
    }

    private final void adjustDialogForBigFontMode(MaxHeightNestedScrollView maxHeightNestedScrollView) {
        maxHeightNestedScrollView.setMaxHeight(MathKt__MathJVMKt.roundToInt(DIALOG_HEIGHT_MAX));
    }

    @JvmStatic
    public static final ImUnCreateGroupDialogFragment newInstance(GroupActionCheckFilterInfo groupActionCheckFilterInfo) {
        Companion.getClass();
        Bundle bundle = new Bundle();
        bundle.putParcelable("params", groupActionCheckFilterInfo);
        ImUnCreateGroupDialogFragment imUnCreateGroupDialogFragment = new ImUnCreateGroupDialogFragment();
        imUnCreateGroupDialogFragment.setArguments(bundle);
        return imUnCreateGroupDialogFragment;
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x00fe  */
    @Override // androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onViewCreated(android.view.View r8, android.os.Bundle r9) {
        /*
            Method dump skipped, instructions count: 294
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.group.fansgroup.ImUnCreateGroupDialogFragment.onViewCreated(android.view.View, android.os.Bundle):void");
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        MaxHeightNestedScrollView maxHeightNestedScrollView;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater.cloneInContext(ZoomUtils.LJIILJJIL(fragmentActivityRequireActivity, C1846880y3H.LIZ)), R.layout.__res_0x7f0d1c9e, viewGroup, false);
        this.titleIcon = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.z4u);
        this.titleTv = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.vz6);
        this.subTitleTv = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.uqu);
        this.actionDescTv = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.ec);
        this.ruleRv = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.la4);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.e4t);
        if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById instanceof MaxHeightNestedScrollView) && (maxHeightNestedScrollView = (MaxHeightNestedScrollView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById) != null) {
            adjustDialogForBigFontMode(maxHeightNestedScrollView);
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
