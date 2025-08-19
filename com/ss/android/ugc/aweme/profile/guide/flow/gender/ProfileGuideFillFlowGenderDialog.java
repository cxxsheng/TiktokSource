package com.ss.android.ugc.aweme.profile.guide.flow.gender;

import X.C1327220kX7;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentManager;
import com.GlobalProxyLancet;
import com.bytedance.dux.picker.DuxPicker;
import com.bytedance.dux.picker.WheelView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.profile.guide.flow.AbsProfileGuideFillFlowSinglePageDialog;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class ProfileGuideFillFlowGenderDialog extends AbsProfileGuideFillFlowSinglePageDialog {
    public static final C1327220kX7 Companion = new C1327220kX7();
    public WheelView mGenderView;
    public DuxPicker mPicker;
    public String mSelectedGender = "";
    public final Map<String, Integer> mMap = MapsKt__MapsKt.mapOf(TuplesKt.to("", 0), TuplesKt.to("男", 1), TuplesKt.to("女", 2), TuplesKt.to("不展示", 3));
    public final String dialogType = "gender";

    @JvmStatic
    public static final ProfileGuideFillFlowGenderDialog show(FragmentManager fragmentManager, Bundle bundle) {
        Companion.getClass();
        return C1327220kX7.LIZ(fragmentManager, bundle);
    }

    @Override // com.ss.android.ugc.aweme.profile.guide.flow.AbsProfileGuideFillFlowSinglePageDialog, com.ss.android.ugc.aweme.profile.guide.flow.AbsProfileGuideFillFlowDialog
    public boolean canPass() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.profile.guide.flow.AbsProfileGuideFillFlowSinglePageDialog, com.ss.android.ugc.aweme.profile.guide.flow.AbsProfileGuideFillFlowDialog, X.InterfaceC1327410kXQ
    public String getDialogTag() {
        return "ProfileGuideFillFlowGenderDialog";
    }

    @Override // com.ss.android.ugc.aweme.profile.guide.flow.AbsProfileGuideFillFlowSinglePageDialog
    public String getTitleText() {
        return "你的性别是？";
    }

    @Override // com.ss.android.ugc.aweme.profile.guide.flow.AbsProfileGuideFillFlowSinglePageDialog, com.ss.android.ugc.aweme.profile.guide.flow.AbsProfileGuideFillFlowDialog, X.InterfaceC1327410kXQ
    public String getDialogType() {
        return this.dialogType;
    }

    @Override // com.ss.android.ugc.aweme.profile.guide.flow.AbsProfileGuideFillFlowSinglePageDialog
    public void disableContentView() {
        DuxPicker duxPicker = this.mPicker;
        if (duxPicker == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPicker");
            duxPicker = null;
        }
        duxPicker.setEnabled(false);
    }

    private final View getPickerView() {
        Context context = getContext();
        if (context == null) {
            return null;
        }
        DuxPicker duxPicker = new DuxPicker(context, null, false, 30);
        this.mPicker = duxPicker;
        List<WheelView> entries = duxPicker.setEntries(CollectionsKt___CollectionsKt.toList(this.mMap.keySet()));
        if (entries.size() == 1) {
            WheelView wheelView = entries.get(0);
            this.mGenderView = wheelView;
            if (wheelView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mGenderView");
                wheelView = null;
            }
            Integer num = this.mMap.get(this.mSelectedGender);
            if (num != null) {
                wheelView.setCurrentIndex(num.intValue(), false);
            }
        }
        DuxPicker duxPicker2 = this.mPicker;
        if (duxPicker2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPicker");
            return null;
        }
        return duxPicker2;
    }

    @Override // com.ss.android.ugc.aweme.profile.guide.flow.AbsProfileGuideFillFlowSinglePageDialog
    public void onNextBtnClick() {
        WheelView wheelView = this.mGenderView;
        if (wheelView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mGenderView");
            wheelView = null;
        }
        String currentItem = wheelView.getCurrentItem();
        if (currentItem == null) {
            return;
        }
        if (!Intrinsics.areEqual(currentItem, "") && !isEqualsCurrentSetting(currentItem)) {
            this.mSelectedGender = currentItem;
            onLoading();
            int iHashCode = currentItem.hashCode();
            if (iHashCode != 22899) {
                if (iHashCode != 30007) {
                    if (iHashCode == 19965522 && currentItem.equals("不展示")) {
                        getUserPresenter().updateGender(getCurrentUser().getGender(), 1);
                        return;
                    }
                    return;
                }
                if (!currentItem.equals("男")) {
                    return;
                }
                getUserPresenter().updateGender(1, 0);
                return;
            }
            if (!currentItem.equals("女")) {
                return;
            }
            getUserPresenter().updateGender(2, 0);
            return;
        }
        dismiss("click_next");
    }

    @Override // com.ss.android.ugc.aweme.profile.guide.flow.AbsProfileGuideFillFlowSinglePageDialog
    public void enableContentView(boolean z) {
        if (!z) {
            DuxPicker duxPicker = this.mPicker;
            if (duxPicker == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mPicker");
                duxPicker = null;
            }
            duxPicker.setEnabled(true);
        }
    }

    private final boolean isEqualsCurrentSetting(String str) {
        int iHashCode = str.hashCode();
        if (iHashCode != 22899) {
            if (iHashCode != 30007) {
                if (iHashCode == 19965522 && str.equals("不展示") && getCurrentUser().getShowGenderStrategy() != 1) {
                    return false;
                }
            } else if (str.equals("男") && (getCurrentUser().getShowGenderStrategy() != 0 || getCurrentUser().getGender() != 1)) {
                return false;
            }
        } else if (str.equals("女") && (getCurrentUser().getShowGenderStrategy() != 0 || getCurrentUser().getGender() != 2)) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.profile.guide.flow.AbsProfileGuideFillFlowDialog
    public View getContentView(LayoutInflater inflater, ViewGroup container) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2ad2, container, false);
        View pickerView = getPickerView();
        if (pickerView != null) {
            ((ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.content_container)).addView(pickerView);
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
