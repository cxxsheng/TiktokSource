package com.ss.android.ugc.aweme.profile.guide.flow.birthday;

import X.C1327310kXG;
import X.C1327350kXK;
import X.InterfaceC1327390kXO;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentManager;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.picker.DuxPicker;
import com.bytedance.dux.picker.OnWheelChangedListener;
import com.bytedance.dux.picker.WheelView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.profile.guide.flow.AbsProfileGuideFillFlowSinglePageDialog;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Arrays;
import java.util.Calendar;
import java.util.List;
import java.util.Locale;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes22.dex */
public final class ProfileGuideFillFlowBirthdayDialog extends AbsProfileGuideFillFlowSinglePageDialog implements InterfaceC1327390kXO {
    public static final C1327310kXG Companion = new C1327310kXG();
    public DuxPicker mDatePicker;
    public final List<Integer> mSelectedIndex = CollectionsKt__CollectionsKt.mutableListOf(104, 0, 0);
    public final String dialogType = "birthday";

    @JvmStatic
    public static final ProfileGuideFillFlowBirthdayDialog show(FragmentManager fragmentManager, Bundle bundle) {
        Companion.getClass();
        return C1327310kXG.LIZ(fragmentManager, bundle);
    }

    @Override // com.ss.android.ugc.aweme.profile.guide.flow.AbsProfileGuideFillFlowSinglePageDialog, com.ss.android.ugc.aweme.profile.guide.flow.AbsProfileGuideFillFlowDialog
    public boolean canPass() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.profile.guide.flow.AbsProfileGuideFillFlowSinglePageDialog, com.ss.android.ugc.aweme.profile.guide.flow.AbsProfileGuideFillFlowDialog, X.InterfaceC1327410kXQ
    public String getDialogTag() {
        return "ProfileGuideFillFlowBirthdayDialog";
    }

    @Override // com.ss.android.ugc.aweme.profile.guide.flow.AbsProfileGuideFillFlowSinglePageDialog
    public String getTitleText() {
        return "你的生日是哪一天？";
    }

    @Override // X.InterfaceC1327390kXO
    public void onSelected(int i, int i2, int i3) {
    }

    @Override // com.ss.android.ugc.aweme.profile.guide.flow.AbsProfileGuideFillFlowSinglePageDialog, com.ss.android.ugc.aweme.profile.guide.flow.AbsProfileGuideFillFlowDialog, X.InterfaceC1327410kXQ
    public String getDialogType() {
        return this.dialogType;
    }

    @Override // com.ss.android.ugc.aweme.profile.guide.flow.AbsProfileGuideFillFlowSinglePageDialog
    public void disableContentView() {
        DuxPicker duxPicker = this.mDatePicker;
        if (duxPicker == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mDatePicker");
            duxPicker = null;
        }
        duxPicker.setEnabled(false);
    }

    private final View getPickerView() {
        Context context = getContext();
        if (context == null) {
            return null;
        }
        int i = Calendar.getInstance().get(1);
        final boolean z = false;
        DuxPicker duxPicker = new DuxPicker(context, null, false, 14);
        final int i2 = 1900;
        final List<WheelView> entries = duxPicker.setEntries(C1327350kXK.LIZ(1900, i, "年"), C1327350kXK.LIZ(1, 12, "月"), C1327350kXK.LIZIZ(1, true, false));
        entries.get(0).setOnWheelChangedListener(new OnWheelChangedListener() { // from class: X.0kXL
            public final /* synthetic */ boolean LIZLLL = true;

            @Override // com.bytedance.dux.picker.OnWheelChangedListener
            public final void onChanged(int i3, int i4) {
            }

            @Override // com.bytedance.dux.picker.OnWheelChangedListener
            public final void onStopped(int i3) throws NumberFormatException {
                int i4;
                String currentItem = entries.get(0).getCurrentItem();
                if (currentItem != null) {
                    String strSubstring = currentItem.substring(0, 4);
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                    i4 = Integer.parseInt(strSubstring);
                } else {
                    i4 = 0;
                }
                int currentIndex = entries.get(1).getCurrentIndex() + 1;
                int currentIndex2 = entries.get(2).getCurrentIndex() + 1;
                if (!z && C1327350kXK.LJ(i4, currentIndex, currentIndex2)) {
                    C1327350kXK.LJFF(entries, i4, currentIndex, currentIndex2, i2, this.LIZLLL);
                    return;
                }
                if (currentIndex == 2) {
                    entries.get(2).setEntries(C1327350kXK.LIZIZ(currentIndex, this.LIZLLL, C1327350kXK.LIZLLL(i4)));
                }
                InterfaceC1327390kXO interfaceC1327390kXO = this;
                if (interfaceC1327390kXO == null) {
                    return;
                }
                interfaceC1327390kXO.onSelected(entries.get(0).getCurrentIndex() + i2, entries.get(1).getCurrentIndex() + 1, entries.get(2).getCurrentIndex() + 1);
            }
        });
        entries.get(1).setOnWheelChangedListener(new OnWheelChangedListener() { // from class: X.0kXJ
            public final /* synthetic */ boolean LIZLLL = true;

            @Override // com.bytedance.dux.picker.OnWheelChangedListener
            public final void onChanged(int i3, int i4) {
            }

            @Override // com.bytedance.dux.picker.OnWheelChangedListener
            public final void onStopped(int i3) throws NumberFormatException {
                int i4;
                String currentItem = entries.get(0).getCurrentItem();
                if (currentItem != null) {
                    String strSubstring = currentItem.substring(0, 4);
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                    i4 = Integer.parseInt(strSubstring);
                } else {
                    i4 = 0;
                }
                int currentIndex = entries.get(1).getCurrentIndex() + 1;
                int currentIndex2 = entries.get(2).getCurrentIndex() + 1;
                if (!z && C1327350kXK.LJ(i4, currentIndex, currentIndex2)) {
                    C1327350kXK.LJFF(entries, i4, currentIndex, currentIndex2, i2, this.LIZLLL);
                    return;
                }
                int currentIndex3 = entries.get(2).getCurrentIndex();
                entries.get(2).setEntries(C1327350kXK.LIZIZ(currentIndex, this.LIZLLL, C1327350kXK.LIZLLL(i4)));
                if (currentIndex3 >= entries.get(2).getItemSize()) {
                    entries.get(2).setStartIndex(entries.get(2).getItemSize() - 1);
                } else {
                    entries.get(2).setStartIndex(currentIndex3);
                }
                InterfaceC1327390kXO interfaceC1327390kXO = this;
                if (interfaceC1327390kXO == null) {
                    return;
                }
                interfaceC1327390kXO.onSelected(entries.get(0).getCurrentIndex() + i2, entries.get(1).getCurrentIndex() + 1, entries.get(2).getCurrentIndex() + 1);
            }
        });
        entries.get(2).setOnWheelChangedListener(new OnWheelChangedListener() { // from class: X.0kXM
            public final /* synthetic */ boolean LIZLLL = true;

            @Override // com.bytedance.dux.picker.OnWheelChangedListener
            public final void onChanged(int i3, int i4) {
            }

            @Override // com.bytedance.dux.picker.OnWheelChangedListener
            public final void onStopped(int i3) throws NumberFormatException {
                int i4;
                String currentItem = entries.get(0).getCurrentItem();
                if (currentItem != null) {
                    String strSubstring = currentItem.substring(0, 4);
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                    i4 = Integer.parseInt(strSubstring);
                } else {
                    i4 = 0;
                }
                int currentIndex = entries.get(1).getCurrentIndex() + 1;
                int currentIndex2 = entries.get(2).getCurrentIndex() + 1;
                if (!z && C1327350kXK.LJ(i4, currentIndex, currentIndex2)) {
                    C1327350kXK.LJFF(entries, i4, currentIndex, currentIndex2, i2, this.LIZLLL);
                    return;
                }
                InterfaceC1327390kXO interfaceC1327390kXO = this;
                if (interfaceC1327390kXO == null) {
                    return;
                }
                interfaceC1327390kXO.onSelected(entries.get(0).getCurrentIndex() + i2, entries.get(1).getCurrentIndex() + 1, entries.get(2).getCurrentIndex() + 1);
            }
        });
        duxPicker.getWheelViews().get(2).setEntries(C1327350kXK.LIZIZ(entries.get(1).getCurrentIndex() + 1, true, C1327350kXK.LIZLLL(entries.get(0).getCurrentIndex() + 1900)));
        List<WheelView> wheelViews = duxPicker.getWheelViews();
        if (wheelViews.size() == 3) {
            wheelViews.get(0).setCurrentIndex(this.mSelectedIndex.get(0).intValue(), false);
            wheelViews.get(1).setCurrentIndex(this.mSelectedIndex.get(1).intValue(), false);
            wheelViews.get(2).setCurrentIndex(this.mSelectedIndex.get(2).intValue(), false);
        }
        this.mDatePicker = duxPicker;
        return duxPicker;
    }

    @Override // com.ss.android.ugc.aweme.profile.guide.flow.AbsProfileGuideFillFlowSinglePageDialog
    public void onNextBtnClick() {
        DuxPicker duxPicker = this.mDatePicker;
        if (duxPicker == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mDatePicker");
            duxPicker = null;
        }
        List<WheelView> wheelViews = duxPicker.getWheelViews();
        if (wheelViews.size() == 3) {
            Locale locale = Locale.CHINA;
            Object[] objArr = new Object[3];
            String currentItem = wheelViews.get(0).getCurrentItem();
            String str = "";
            if (currentItem == null) {
                currentItem = "";
            }
            objArr[0] = Integer.valueOf(getNumber(currentItem));
            String currentItem2 = wheelViews.get(1).getCurrentItem();
            if (currentItem2 == null) {
                currentItem2 = "";
            }
            objArr[1] = Integer.valueOf(getNumber(currentItem2));
            String currentItem3 = wheelViews.get(2).getCurrentItem();
            if (currentItem3 != null) {
                str = currentItem3;
            }
            objArr[2] = Integer.valueOf(getNumber(str));
            String str2 = String.format(locale, "%04d-%02d-%02d", Arrays.copyOf(objArr, 3));
            Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
            saveSelectedIndex(str2);
            if (Intrinsics.areEqual(str2, getCurrentUser().getBirthday())) {
                dismiss("click_next");
            } else {
                onLoading();
                getUserPresenter().updateBirthday(str2, getCurrentUser().getBirthdayHideLevel());
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.profile.guide.flow.AbsProfileGuideFillFlowSinglePageDialog
    public void enableContentView(boolean z) {
        if (!z) {
            DuxPicker duxPicker = this.mDatePicker;
            if (duxPicker == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mDatePicker");
                duxPicker = null;
            }
            duxPicker.setEnabled(true);
        }
    }

    private final int getNumber(String str) {
        try {
            int length = str.length();
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                }
                if (!(!Character.isDigit(str.charAt(i)))) {
                    i++;
                } else if (i != -1) {
                    String strSubstring = str.substring(0, i);
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                    return Integer.parseInt(strSubstring);
                }
            }
            return Integer.parseInt(str);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.gu.flo.bir2.pro120", "gnum", "java/lang/Exception", ProfileManager.VERSION);
            return 0;
        }
    }

    private final void saveSelectedIndex(String str) {
        try {
            List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SERVER}, false, 0, 6, (Object) null);
            this.mSelectedIndex.set(0, Integer.valueOf(Integer.parseInt((String) listSplit$default.get(0)) - 1900));
            this.mSelectedIndex.set(1, Integer.valueOf(Integer.parseInt((String) listSplit$default.get(1)) - 1));
            this.mSelectedIndex.set(2, Integer.valueOf(Integer.parseInt((String) listSplit$default.get(2)) - 1));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.gu.flo.bir2.pro120", "sasel1ind", "java/lang/Exception", ProfileManager.VERSION);
            CrashlyticsWrapper.log("ProfileGuideFillFlowBirthdayDialog", "parse number error!");
        }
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
