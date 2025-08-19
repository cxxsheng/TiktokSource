package com.bytedance.android.livesdk.widget;

import X.C1621630sBy;
import X.C957170auG;
import android.app.Dialog;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.utils.screen.FoldScreenUtils;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import com.bytedance.android.livesdk.utils.OrientationUtils;
import com.bytedance.android.livesdkapi.service.IMiddleWareWindowDegradeManager;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public class LiveBottomSheetDialogFragment extends DialogFragment implements SceneInterface {
    public String animationType;
    public boolean enableAdaptFold;
    public boolean enableAdjustWidth;
    public boolean isVertical = true;
    public boolean shouldUseNewPanel;

    public String getDegradeTag() {
        return "";
    }

    public String getSceneFullName() {
        return "com/bytedance/android/livesdk/widget/LiveBottomSheetDialogFragment";
    }

    public String getSceneSimpleName() {
        return "LiveBottomSheetDialogFragment";
    }

    public final String getAnimationType() {
        return this.animationType;
    }

    public boolean getEnableAdaptFold() {
        return this.enableAdaptFold;
    }

    public boolean getEnableAdjustWidth() {
        return this.enableAdjustWidth;
    }

    public boolean getShouldUseNewPanel() {
        return this.shouldUseNewPanel;
    }

    public boolean isVertical() {
        return this.isVertical;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        IMiddleWareWindowDegradeManager iMiddleWareWindowDegradeManager;
        super.onDestroyView();
        String degradeTag = getDegradeTag();
        if (degradeTag != null && degradeTag.length() != 0 && (iMiddleWareWindowDegradeManager = (IMiddleWareWindowDegradeManager) ServiceManager.getService(IMiddleWareWindowDegradeManager.class)) != null) {
            iMiddleWareWindowDegradeManager.checkRecoverForNative(degradeTag, "");
        }
    }

    public final void setAnimationType(String str) {
        this.animationType = str;
    }

    public void setEnableAdaptFold(boolean z) {
        this.enableAdaptFold = z;
    }

    public void setEnableAdjustWidth(boolean z) {
        this.enableAdjustWidth = z;
    }

    public void setShouldUseNewPanel(boolean z) {
        this.shouldUseNewPanel = z;
    }

    public void setVertical(boolean z) {
        this.isVertical = z;
    }

    @Override // androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Boolean boolValueOf;
        boolean z;
        boolean z2;
        Dialog dialogOnCreateDialog;
        Dialog dialogOnCreateDialog2;
        Bundle arguments = getArguments();
        if (arguments != null) {
            boolValueOf = Boolean.valueOf(arguments.getBoolean("abandon_coordinate", false));
        } else {
            boolValueOf = null;
        }
        Bundle arguments2 = getArguments();
        if (arguments2 != null && arguments2.getInt("close_type", 0) == 0) {
            z = true;
        } else {
            z = false;
        }
        boolean z3 = !z;
        if (!OrientationUtils.LJIIL() && !Intrinsics.areEqual("right", this.animationType)) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
            if (PadConfigUtils.LIZJ()) {
                PadConfigUtils.LIZJ();
                FragmentActivity activity = getActivity();
                Intrinsics.checkNotNull(activity);
                return new LiveStandardSheetDialog(activity, z2, false, false, false);
            }
            if (z3) {
                FragmentActivity activity2 = getActivity();
                Intrinsics.checkNotNull(activity2);
                return new InjectExitAnimatorDialog(activity2, getTheme());
            }
            Dialog dialogOnCreateDialog3 = super.onCreateDialog(bundle);
            Intrinsics.checkNotNull(dialogOnCreateDialog3);
            return dialogOnCreateDialog3;
        }
        if (C957170auG.LIZ.getValue().booleanValue() && getEnableAdaptFold()) {
            Configuration configuration = C1621630sBy.LJIJI().getConfiguration();
            if (FoldScreenUtils.LJFF() && FoldScreenUtils.LIZIZ(C1621630sBy.LJI(), configuration) == 0) {
                Context context = getContext();
                if (context != null) {
                    return new LiveStandardSheetDialog(context, z2, false, getEnableAdaptFold(), false);
                }
                if (z3) {
                    FragmentActivity activity3 = getActivity();
                    Intrinsics.checkNotNull(activity3);
                    dialogOnCreateDialog2 = new InjectExitAnimatorDialog(activity3, getTheme());
                } else {
                    dialogOnCreateDialog2 = super.onCreateDialog(bundle);
                }
                Intrinsics.checkNotNullExpressionValue(dialogOnCreateDialog2, "let(...)");
                return dialogOnCreateDialog2;
            }
        }
        Context context2 = getContext();
        if (context2 != null) {
            if (PadConfigUtils.LIZJ()) {
                PadConfigUtils.LIZJ();
            } else if (!getShouldUseNewPanel() || !new SettingKey<Boolean>() { // from class: X.0ZtF
                {
                    Boolean bool = Boolean.FALSE;
                }
            }.getValue().booleanValue()) {
                return new LiveBottomSheetDialog(context2, getTheme());
            }
            return new LiveStandardSheetDialog(context2, z2, false, getEnableAdaptFold(), getEnableAdjustWidth());
        }
        if (z3) {
            FragmentActivity activity4 = getActivity();
            Intrinsics.checkNotNull(activity4);
            dialogOnCreateDialog = new InjectExitAnimatorDialog(activity4, getTheme());
        } else {
            dialogOnCreateDialog = super.onCreateDialog(bundle);
        }
        Intrinsics.checkNotNullExpressionValue(dialogOnCreateDialog, "let(...)");
        return dialogOnCreateDialog;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        IMiddleWareWindowDegradeManager iMiddleWareWindowDegradeManager;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        String degradeTag = getDegradeTag();
        if (degradeTag != null && degradeTag.length() != 0 && (iMiddleWareWindowDegradeManager = (IMiddleWareWindowDegradeManager) ServiceManager.getService(IMiddleWareWindowDegradeManager.class)) != null) {
            iMiddleWareWindowDegradeManager.checkDegradeForNative(degradeTag);
        }
    }
}
