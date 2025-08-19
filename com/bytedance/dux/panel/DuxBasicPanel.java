package com.bytedance.dux.panel;

import X.C1052103xE;
import X.C1CU8;
import X.C1EDE;
import X.C1EDQ;
import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.core.widget.NestedScrollView;
import com.GlobalProxyLancet;
import com.bytedance.dux.common.DuxConfig;
import com.bytedance.dux.common.PadAdaptScene;
import com.bytedance.dux.panel.header.BasicPanelHeader;
import com.bytedance.dux.panel.pad.Location;
import com.bytedance.dux.picker.DuxPicker;
import com.bytedance.dux.selection.DuxSelectionPanelView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public class DuxBasicPanel extends DuxBasicPanelFragment {
    public static final C1CU8 Companion = new Object() { // from class: X.1CU8
    };
    public Builder config;
    public Function0<Unit> panelOnResumeLister;

    public final boolean configIsInitialized() {
        if (this.config != null) {
            return true;
        }
        return false;
    }

    /* loaded from: classes33.dex */
    public static final class PadCompatConfig {
        public final boolean LIZ;
        public final boolean LIZIZ;
        public final CloseIconStyle LIZJ;
        public final boolean LIZLLL;

        public PadCompatConfig() {
            this(false, false, null, false, 15, null);
        }

        public final Object[] LIZ() {
            return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ), this.LIZJ, Boolean.valueOf(this.LIZLLL)};
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof PadCompatConfig) {
                return CheckNpe.checkEqual(((PadCompatConfig) obj).LIZ(), LIZ());
            }
            return false;
        }

        public final int hashCode() {
            return Objects.hash(LIZ());
        }

        public final String toString() {
            return CheckNpe.toStringFormat("DuxBasicPanel$PadCompatConfig:%s,%s,%s,%s", LIZ());
        }

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        public static final class CloseIconStyle {
            public static final /* synthetic */ EnumEntries $ENTRIES;
            public static final /* synthetic */ CloseIconStyle[] $VALUES;
            public static final CloseIconStyle AUTO_SWITCH_DAY_NIGHT;
            public static final CloseIconStyle BLACK_NO_BG;
            public static final CloseIconStyle BLACK_WITH_BG;
            public static final CloseIconStyle WHITE_WITH_BG;

            public static EnumEntries<CloseIconStyle> getEntries() {
                return $ENTRIES;
            }

            public static CloseIconStyle[] values() {
                return (CloseIconStyle[]) $VALUES.clone();
            }

            static {
                CloseIconStyle closeIconStyle = new CloseIconStyle("BLACK_NO_BG", 0);
                BLACK_NO_BG = closeIconStyle;
                CloseIconStyle closeIconStyle2 = new CloseIconStyle("WHITE_WITH_BG", 1);
                WHITE_WITH_BG = closeIconStyle2;
                CloseIconStyle closeIconStyle3 = new CloseIconStyle("BLACK_WITH_BG", 2);
                BLACK_WITH_BG = closeIconStyle3;
                CloseIconStyle closeIconStyle4 = new CloseIconStyle("AUTO_SWITCH_DAY_NIGHT", 3);
                AUTO_SWITCH_DAY_NIGHT = closeIconStyle4;
                CloseIconStyle[] closeIconStyleArr = {closeIconStyle, closeIconStyle2, closeIconStyle3, closeIconStyle4};
                $VALUES = closeIconStyleArr;
                $ENTRIES = EnumEntriesKt.enumEntries(closeIconStyleArr);
            }

            public static CloseIconStyle valueOf(String str) {
                return (CloseIconStyle) Enum.valueOf(CloseIconStyle.class, str);
            }

            public CloseIconStyle(String str, int i) {
            }
        }

        public PadCompatConfig(boolean z, boolean z2, CloseIconStyle closeIconStyle, boolean z3, int i, DefaultConstructorMarker defaultConstructorMarker) {
            z = (i & 1) != 0 ? true : z;
            z2 = (i & 2) != 0 ? false : z2;
            closeIconStyle = (i & 4) != 0 ? CloseIconStyle.BLACK_WITH_BG : closeIconStyle;
            z3 = (i & 8) != 0 ? false : z3;
            Intrinsics.checkNotNullParameter(closeIconStyle, "closeIconStyle");
            this.LIZ = z;
            this.LIZIZ = z2;
            this.LIZJ = closeIconStyle;
            this.LIZLLL = z3;
        }
    }

    public final Builder getConfig() {
        Builder builder = this.config;
        if (builder != null) {
            return builder;
        }
        Intrinsics.throwUninitializedPropertyAccessException("config");
        return null;
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        Function0<Unit> function0 = this.panelOnResumeLister;
        if (function0 != null) {
            function0.invoke();
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        DialogInterface.OnShowListener onShowListener;
        Dialog dialog;
        Dialog dialog2;
        super.onStart();
        if (this.config == null && (dialog = getDialog()) != null && dialog.isShowing() && (dialog2 = getDialog()) != null) {
            dialog2.cancel();
        }
        Dialog dialog3 = getDialog();
        if (dialog3 != null && (onShowListener = getOnShowListener()) != null) {
            onShowListener.onShow(dialog3);
        }
    }

    /* loaded from: classes33.dex */
    public static final class Builder {
        public int LIZ;
        public boolean LIZIZ;
        public boolean LIZJ;
        public BasicPanelHeader LIZLLL;
        public View LJ;
        public boolean LJFF;
        public boolean LJI;
        public boolean LJII;
        public Integer LJIIIIZZ;
        public boolean LJIIIZ;
        public Function0<Boolean> LJIIJ;
        public DialogInterface.OnDismissListener LJIIJJI;
        public boolean LJIIL;
        public boolean LJIILIIL;
        public DialogInterface.OnCancelListener LJIILJJIL;
        public boolean LJIILL;
        public final boolean LJIILLIIL;
        public DialogInterface.OnShowListener LJIIZILJ;
        public boolean LJIJ;
        public PadCompatConfig LJIJI;
        public List<C1EDE> LJIJJ;
        public boolean LJIJJLI;
        public Integer LJIL;
        public Integer LJJ;
        public boolean LJJI;
        public C1EDQ LJJIFFI;
        public int LJJII;
        public boolean LJJIII;
        public final Location LJJIIJ;
        public Integer LJJIIJZLJL;
        public View.OnClickListener LJJIIZ;

        public Builder() {
            this(0, false, false, null, null, false, false, false, null, false, null, null, false, false, null, false, false, null, false, 524287, null);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Builder)) {
                return false;
            }
            Builder builder = (Builder) obj;
            return this.LIZ == builder.LIZ && this.LIZIZ == builder.LIZIZ && this.LIZJ == builder.LIZJ && Intrinsics.areEqual(this.LIZLLL, builder.LIZLLL) && Intrinsics.areEqual(this.LJ, builder.LJ) && this.LJFF == builder.LJFF && this.LJI == builder.LJI && this.LJII == builder.LJII && Intrinsics.areEqual(this.LJIIIIZZ, builder.LJIIIIZZ) && this.LJIIIZ == builder.LJIIIZ && Intrinsics.areEqual(this.LJIIJ, builder.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, builder.LJIIJJI) && this.LJIIL == builder.LJIIL && this.LJIILIIL == builder.LJIILIIL && Intrinsics.areEqual(this.LJIILJJIL, builder.LJIILJJIL) && this.LJIILL == builder.LJIILL && this.LJIILLIIL == builder.LJIILLIIL && Intrinsics.areEqual(this.LJIIZILJ, builder.LJIIZILJ) && this.LJIJ == builder.LJIJ;
        }

        public final int hashCode() {
            int i = ((((this.LIZ * 31) + (this.LIZIZ ? 1231 : 1237)) * 31) + (this.LIZJ ? 1231 : 1237)) * 31;
            BasicPanelHeader basicPanelHeader = this.LIZLLL;
            int iHashCode = (i + (basicPanelHeader == null ? 0 : basicPanelHeader.hashCode())) * 31;
            View view = this.LJ;
            int iHashCode2 = (((((((iHashCode + (view == null ? 0 : view.hashCode())) * 31) + (this.LJFF ? 1231 : 1237)) * 31) + (this.LJI ? 1231 : 1237)) * 31) + (this.LJII ? 1231 : 1237)) * 31;
            Integer num = this.LJIIIIZZ;
            int iHashCode3 = (((iHashCode2 + (num == null ? 0 : num.hashCode())) * 31) + (this.LJIIIZ ? 1231 : 1237)) * 31;
            Function0<Boolean> function0 = this.LJIIJ;
            int iHashCode4 = (iHashCode3 + (function0 == null ? 0 : function0.hashCode())) * 31;
            DialogInterface.OnDismissListener onDismissListener = this.LJIIJJI;
            int iHashCode5 = (((((iHashCode4 + (onDismissListener == null ? 0 : onDismissListener.hashCode())) * 31) + (this.LJIIL ? 1231 : 1237)) * 31) + (this.LJIILIIL ? 1231 : 1237)) * 31;
            DialogInterface.OnCancelListener onCancelListener = this.LJIILJJIL;
            int iHashCode6 = (((((iHashCode5 + (onCancelListener == null ? 0 : onCancelListener.hashCode())) * 31) + (this.LJIILL ? 1231 : 1237)) * 31) + (this.LJIILLIIL ? 1231 : 1237)) * 31;
            DialogInterface.OnShowListener onShowListener = this.LJIIZILJ;
            return ((iHashCode6 + (onShowListener != null ? onShowListener.hashCode() : 0)) * 31) + (this.LJIJ ? 1231 : 1237);
        }

        public final String toString() {
            return "Builder(maxPanelHeight=" + this.LIZ + ", useToneBg=" + this.LIZIZ + ", isExpandable=" + this.LIZJ + ", header=" + this.LIZLLL + ", content=" + this.LJ + ", floatHeader=" + this.LJFF + ", backgroundDimEnable=" + this.LJI + ", adaptNavBarColor=" + this.LJII + ", navBarColor=" + this.LJIIIIZZ + ", clipTopCorner=" + this.LJIIIZ + ", onDialogBackPressCallback=" + this.LJIIJ + ", dismissListener=" + this.LJIIJJI + ", retainInstance=" + this.LJIIL + ", autoSwitchDayNight=" + this.LJIILIIL + ", onCancelListener=" + this.LJIILJJIL + ", removeMinHeight=" + this.LJIILL + ", adaptFoldBlackEnable=" + this.LJIILLIIL + ", showListener=" + this.LJIIZILJ + ", disableAutoScrollable=" + this.LJIJ + ')';
        }

        public final DuxBasicPanel build() {
            DuxBasicPanel duxBasicPanel = new DuxBasicPanel();
            duxBasicPanel.setPanelConfig(this);
            duxBasicPanel.setMaxPanelHeight(this.LIZ);
            duxBasicPanel.setUseToneBg(this.LIZIZ);
            duxBasicPanel.setExpandable(this.LIZJ);
            duxBasicPanel.setFloatHeader(this.LJFF);
            duxBasicPanel.setBackgroundDimEnable(this.LJI);
            duxBasicPanel.setAdaptNavBarColor(this.LJII);
            duxBasicPanel.setPanelHeader(this.LIZLLL);
            duxBasicPanel.setNavBarColor(this.LJIIIIZZ);
            duxBasicPanel.setOutsideViewColor(this.LJJIIJZLJL);
            duxBasicPanel.setOnDismissListener(this.LJIIJJI);
            duxBasicPanel.setOnDialogBackPressCallback(this.LJIIJ);
            duxBasicPanel.setOnShowListener(this.LJIIZILJ);
            duxBasicPanel.setClipTopCorner(this.LJIIIZ);
            duxBasicPanel.setRetainInstance(this.LJIIL);
            duxBasicPanel.setAutoSwitchDayNight(this.LJIILIIL);
            duxBasicPanel.setOnCancelListener(this.LJIILJJIL);
            duxBasicPanel.setRemoveMinHeight(this.LJIILL);
            duxBasicPanel.setBottomSheetCallbacks(this.LJIJJ);
            duxBasicPanel.setFixedPanelHeight(this.LJIJJLI);
            duxBasicPanel.setAnimConfig(this.LJJIFFI);
            duxBasicPanel.setStyleId(this.LJJII);
            duxBasicPanel.setOutsideClickListener(this.LJJIIZ);
            duxBasicPanel.setPadCompatConfig(this.LJIJI);
            duxBasicPanel.setCollapsedHeight(this.LJIL);
            duxBasicPanel.setExpandedHeight(this.LJJ);
            duxBasicPanel.setFitsSystemWindows(this.LJJI);
            duxBasicPanel.setAdaptRLSlide(false);
            duxBasicPanel.setDisableAutoAdaptHeight(this.LJJIII);
            duxBasicPanel.setLocation(this.LJJIIJ);
            duxBasicPanel.setAdaptFoldBlackEnable(this.LJIILLIIL);
            duxBasicPanel.setDisableAutoScrollable(this.LJIJ);
            return duxBasicPanel;
        }

        public final Builder allowHeaderFloating(boolean z) {
            this.LJFF = z;
            return this;
        }

        public final Builder autoSwitchDayNight(boolean z) {
            this.LJIILIIL = z;
            return this;
        }

        public final Builder backgroundDimEnable(boolean z) {
            this.LJI = z;
            return this;
        }

        public final Builder useToneBg(boolean z) {
            this.LIZIZ = z;
            return this;
        }

        public final Builder content(View content) {
            Intrinsics.checkNotNullParameter(content, "content");
            this.LJ = content;
            return this;
        }

        public final Builder header(BasicPanelHeader header) {
            Intrinsics.checkNotNullParameter(header, "header");
            this.LIZLLL = header;
            return this;
        }

        public final Builder isExpandable(boolean z) {
            this.LIZJ = z;
            this.LIZ = -1;
            return this;
        }

        public final Builder maxPanelHeight(int i) {
            if (i > 0) {
                this.LIZJ = false;
            }
            this.LIZ = i;
            return this;
        }

        public final Builder onCancelListener(DialogInterface.OnCancelListener listener) {
            Intrinsics.checkNotNullParameter(listener, "listener");
            this.LJIILJJIL = listener;
            return this;
        }

        public final Builder padCompatConfig(PadCompatConfig config) {
            Intrinsics.checkNotNullParameter(config, "config");
            this.LJIJI = config;
            return this;
        }

        public final void LIZ(C1EDE callback) {
            Intrinsics.checkNotNullParameter(callback, "callback");
            if (this.LJIJJ == null) {
                this.LJIJJ = new ArrayList();
            }
            List<C1EDE> list = this.LJIJJ;
            if (list != null) {
                ((ArrayList) list).add(callback);
            }
        }

        public final Builder adaptNavBarColor(boolean z, Integer num) {
            this.LJII = z;
            this.LJIIIIZZ = num;
            return this;
        }

        public final Builder maxPanelHeight(int i, boolean z) {
            maxPanelHeight(i);
            this.LJIJJLI = z;
            return this;
        }

        public static Builder isExpandable$default(Builder builder, boolean z, int i, int i2, boolean z2, int i3, Object obj) {
            if ((i3 & 8) != 0) {
                z2 = true;
            }
            builder.LIZJ = z;
            builder.LIZ = -1;
            builder.LJIL = Integer.valueOf(i);
            builder.LJJ = Integer.valueOf(i2);
            builder.LJJI = z2;
            return builder;
        }

        public Builder(int i, boolean z, boolean z2, BasicPanelHeader basicPanelHeader, View view, boolean z3, boolean z4, boolean z5, Integer num, boolean z6, Function0 function0, DialogInterface.OnDismissListener onDismissListener, boolean z7, boolean z8, DialogInterface.OnCancelListener onCancelListener, boolean z9, boolean z10, DialogInterface.OnShowListener onShowListener, boolean z11, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            boolean z12 = z;
            boolean z13 = z5;
            boolean z14 = z4;
            boolean z15 = z3;
            View view2 = view;
            BasicPanelHeader basicPanelHeader2 = basicPanelHeader;
            boolean z16 = z2;
            boolean z17 = z8;
            boolean z18 = z7;
            DialogInterface.OnDismissListener onDismissListener2 = onDismissListener;
            Function0 function02 = function0;
            boolean z19 = z6;
            Integer num2 = num;
            boolean z20 = z11;
            DialogInterface.OnShowListener onShowListener2 = onShowListener;
            boolean z21 = z10;
            boolean z22 = z9;
            DialogInterface.OnCancelListener onCancelListener2 = onCancelListener;
            int i3 = (i2 & 1) != 0 ? -1 : i;
            z12 = (i2 & 2) != 0 ? false : z12;
            z16 = (i2 & 4) != 0 ? false : z16;
            basicPanelHeader2 = (i2 & 8) != 0 ? null : basicPanelHeader2;
            view2 = (i2 & 16) != 0 ? null : view2;
            z15 = (i2 & 32) != 0 ? false : z15;
            z14 = (i2 & 64) != 0 ? true : z14;
            z13 = (i2 & 128) != 0 ? false : z13;
            num2 = (i2 & 256) != 0 ? null : num2;
            z19 = (i2 & 512) != 0 ? true : z19;
            function02 = (i2 & 1024) != 0 ? null : function02;
            onDismissListener2 = (i2 & 2048) != 0 ? null : onDismissListener2;
            z18 = (i2 & 4096) != 0 ? false : z18;
            z17 = (i2 & 8192) != 0 ? false : z17;
            onCancelListener2 = (i2 & 16384) != 0 ? null : onCancelListener2;
            z22 = (32768 & i2) != 0 ? false : z22;
            z21 = (65536 & i2) != 0 ? false : z21;
            onShowListener2 = (131072 & i2) != 0 ? null : onShowListener2;
            z20 = (i2 & 262144) != 0 ? false : z20;
            this.LIZ = i3;
            this.LIZIZ = z12;
            this.LIZJ = z16;
            this.LIZLLL = basicPanelHeader2;
            this.LJ = view2;
            this.LJFF = z15;
            this.LJI = z14;
            this.LJII = z13;
            this.LJIIIIZZ = num2;
            this.LJIIIZ = z19;
            this.LJIIJ = function02;
            this.LJIIJJI = onDismissListener2;
            this.LJIIL = z18;
            this.LJIILIIL = z17;
            this.LJIILJJIL = onCancelListener2;
            this.LJIILL = z22;
            this.LJIILLIIL = z21;
            this.LJIIZILJ = onShowListener2;
            this.LJIJ = z20;
            this.LJJI = true;
            this.LJJII = R.style.__res_0x7f12033a;
            this.LJJIIJ = Location.CENTER;
        }
    }

    public final void doOnResume(Function0<Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        this.panelOnResumeLister = block;
    }

    public final void setConfig(Builder builder) {
        Intrinsics.checkNotNullParameter(builder, "<set-?>");
        this.config = builder;
    }

    public final void setPanelConfig(Builder builder) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        setConfig(builder);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        if (this.config == null) {
            return null;
        }
        if (getConfig().LJ != null) {
            View view = getConfig().LJ;
            Intrinsics.checkNotNull(view);
            if (view.getParent() != null) {
                View view2 = getConfig().LJ;
                Intrinsics.checkNotNull(view2);
                ViewParent parent = view2.getParent();
                Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.ViewGroup");
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView((ViewGroup) parent, getConfig().LJ);
            }
        }
        boolean z = DuxConfig.LIZ;
        if (DuxConfig.LIZIZ(PadAdaptScene.BASIC_PANEL) && !getDisableAutoScrollable() && !(getConfig().LJ instanceof C1052103xE) && !(getConfig().LJ instanceof DuxSelectionPanelView) && !(getConfig().LJ instanceof DuxPicker)) {
            NestedScrollView nestedScrollView = new NestedScrollView(requireContext());
            View view3 = getConfig().LJ;
            if (view3 != null) {
                nestedScrollView.addView(view3);
            }
            return nestedScrollView;
        }
        return getConfig().LJ;
    }
}
