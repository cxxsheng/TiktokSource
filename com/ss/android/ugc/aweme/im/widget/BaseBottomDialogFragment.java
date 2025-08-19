package com.ss.android.ugc.aweme.im.widget;

import X.AbstractC1846960y3P;
import X.C1843260xxR;
import X.C1DEC;
import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.appcompat.app.AppCompatDialog;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.aweme.im.platform.host.model.pad.IMPadComponent;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.widget.BaseBottomDialogFragment;
import com.ss.android.ugc.aweme.im.zoom.ZoomUtils;
import com.ss.android.ugc.aweme.pad_api.common.custom_view.dialog.PadBubbleDialogAnchorConfig;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public abstract class BaseBottomDialogFragment extends BottomSheetDialogFragment implements IMPadComponent, SceneInterface {
    public final boolean canSetHeight;
    public final Integer fragmentHeight;
    public Object handle;
    public final boolean needLargeFontModeOpt;

    @Override // com.aweme.im.platform.host.model.pad.IMPadComponent
    public void executePadAdaptOperation() {
    }

    @Override // com.aweme.im.platform.host.model.pad.IMPadComponent
    public float getPadAdaptContentPaddingTop() {
        return 6.0f;
    }

    @Override // com.aweme.im.platform.host.model.pad.IMPadComponent
    public int getPadAdaptMaxHeight(float f, float f2) {
        return -1;
    }

    @Override // com.aweme.im.platform.host.model.pad.IMPadComponent
    public PadBubbleDialogAnchorConfig getPadBubbleAnchorConfig() {
        return null;
    }

    @Override // com.aweme.im.platform.host.model.pad.IMPadComponent
    public BaseBottomDialogFragment getPointer() {
        return this;
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/im/widget/BaseBottomDialogFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "BaseBottomDialogFragment";
    }

    public void initData() {
    }

    public abstract void initView(View view);

    @Override // com.aweme.im.platform.host.model.pad.IMPadComponent
    public boolean isNeedTopBar() {
        return true;
    }

    public abstract int layoutResource();

    public boolean getCanSetHeight() {
        return this.canSetHeight;
    }

    public Integer getFragmentHeight() {
        return this.fragmentHeight;
    }

    @Override // com.aweme.im.platform.host.model.pad.IMPadComponent
    public Object getHandle() {
        return this.handle;
    }

    public boolean getNeedLargeFontModeOpt() {
        return this.needLargeFontModeOpt;
    }

    public void onBackPress() {
        dismissAllowingStateLoss();
    }

    @Override // com.aweme.im.platform.host.model.pad.IMPadComponent
    public IMPadComponent.Type type() {
        return IMPadComponent.Type.IPadDialogAdapter;
    }

    @Override // com.aweme.im.platform.host.model.pad.IMPadComponent
    public C1DEC getPadAdaptDialogConfig() {
        return C1843260xxR.LIZ();
    }

    @Override // com.aweme.im.platform.host.model.pad.IMPadComponent
    public /* bridge */ /* synthetic */ Object getPointer() {
        getPointer();
        return this;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        PlatformAbility.LIZIZ.getPad().LJIILL(this);
    }

    @Override // com.aweme.im.platform.host.model.pad.IMPadComponent
    public void setHandle(Object obj) {
        this.handle = obj;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(1, R.style.__res_0x7f120894);
        PlatformAbility.LIZIZ.getPad().LJIIL(this);
    }

    public void setHeight(View bs) {
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(bs, "bs");
        if (SettingsManager.getInstance().getIntValue("im_group_aidouble_invite_list_height_setting", 1) == 1 && getFragmentHeight() != null) {
            numValueOf = getFragmentHeight();
        } else {
            numValueOf = Integer.valueOf(bs.getHeight());
        }
        BottomSheetBehavior bottomSheetBehaviorFrom = BottomSheetBehavior.from(bs);
        if (bottomSheetBehaviorFrom != null && numValueOf != null) {
            bottomSheetBehaviorFrom.setPeekHeight(numValueOf.intValue());
        }
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public final Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        Intrinsics.checkNotNullExpressionValue(dialogOnCreateDialog, "onCreateDialog(...)");
        if (getCanSetHeight()) {
            dialogOnCreateDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: X.0Lnm
                @Override // android.content.DialogInterface.OnShowListener
                public final void onShow(DialogInterface dialogInterface) {
                    AppCompatDialog appCompatDialog;
                    View viewFindViewById;
                    if ((dialogInterface instanceof BottomSheetDialog) && (appCompatDialog = (AppCompatDialog) dialogInterface) != null && (viewFindViewById = appCompatDialog.findViewById(R.id.ehu)) != null) {
                        BaseBottomDialogFragment baseBottomDialogFragment = this.a;
                        BottomSheetBehavior bottomSheetBehaviorFrom = BottomSheetBehavior.from(viewFindViewById);
                        if (bottomSheetBehaviorFrom != null) {
                            bottomSheetBehaviorFrom.setSkipCollapsed(true);
                            bottomSheetBehaviorFrom.setFitToContents(true);
                            baseBottomDialogFragment.setHeight(viewFindViewById);
                            bottomSheetBehaviorFrom.setState(3);
                        }
                    }
                }
            });
        }
        dialogOnCreateDialog.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: X.05cS
            @Override // android.content.DialogInterface.OnKeyListener
            public final boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
                if (keyEvent.getKeyCode() == 4) {
                    if (keyEvent.getAction() == 1) {
                        this.a.onBackPress();
                    }
                    return true;
                }
                return false;
            }
        });
        Window window = dialogOnCreateDialog.getWindow();
        if (window != null) {
            window.setLayout(-1, -2);
            window.setGravity(80);
            window.setSoftInputMode(48);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window, 201326592);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, Integer.MIN_VALUE);
            window.setStatusBarColor(0);
        }
        dialogOnCreateDialog.setCanceledOnTouchOutside(true);
        return dialogOnCreateDialog;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        initView(view);
        initData();
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        if (getNeedLargeFontModeOpt()) {
            FragmentActivity fragmentActivityRequireActivity = requireActivity();
            Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater.cloneInContext(ZoomUtils.LJIILJJIL(fragmentActivityRequireActivity, new AbstractC1846960y3P() { // from class: X.0y3S
                @Override // X.AbstractC1846960y3P
                public final boolean LIZIZ() {
                    return C1846950y3O.LIZ.LIZIZ();
                }

                @Override // X.AbstractC1846960y3P
                public final C1846730y32 LIZ(C1846740y33 fontMode) {
                    Intrinsics.checkNotNullParameter(fontMode, "fontMode");
                    return new C1846730y32(fontMode);
                }
            })), layoutResource(), viewGroup, false);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, layoutResource(), viewGroup, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2;
    }
}
