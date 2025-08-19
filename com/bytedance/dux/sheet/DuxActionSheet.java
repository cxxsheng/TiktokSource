package com.bytedance.dux.sheet;

import X.C0L1J;
import X.C1111104Gc;
import X.C1CMO;
import Y.ACListenerS16S0200000_2;
import Y.ACListenerS40S0100000_2;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.content.ContextCompat;
import androidx.core.widget.NestedScrollView;
import androidx.fragment.app.DialogFragment;
import com.GlobalProxyLancet;
import com.bytedance.dux.api.DuxComponent;
import com.bytedance.dux.common.DuxConfig;
import com.bytedance.dux.common.PadAdaptScene;
import com.bytedance.dux.panel.DuxBasePanelDialog;
import com.bytedance.dux.panel.DuxBasicPanelFragment;
import com.bytedance.dux.panel.pad.Location;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes43.dex */
public final class DuxActionSheet extends DuxBasicPanelFragment {
    public static final Companion Companion = new Companion(0);
    public static final DuxComponent LABEL = DuxComponent.ACTION_SHEET;
    public C1CMO actionSheetToken;
    public boolean limitLargeFontScale;
    public LinearLayout mActionContainer;
    public View.OnClickListener mCancelBtnClickListener;
    public CharSequence mCancelText;
    public CharSequence mSubTitle;
    public DuxTextView mSubTitleText;
    public CharSequence mTitle;
    public DuxTextView mTitleText;
    public ArrayList<C0L1J> mActions = new ArrayList<>();
    public final ArrayList<DialogInterface.OnDismissListener> onDismissListeners = new ArrayList<>();

    public final LinearLayout getMActionContainer() {
        return this.mActionContainer;
    }

    public final View.OnClickListener getMCancelBtnClickListener() {
        return this.mCancelBtnClickListener;
    }

    public final CharSequence getMCancelText() {
        return this.mCancelText;
    }

    public final CharSequence getMSubTitle() {
        return this.mSubTitle;
    }

    public final DuxTextView getMSubTitleText() {
        return this.mSubTitleText;
    }

    public final CharSequence getMTitle() {
        return this.mTitle;
    }

    public final DuxTextView getMTitleText() {
        return this.mTitleText;
    }

    /* loaded from: classes14.dex */
    public static final class Companion {
        public /* synthetic */ Companion(int i) {
            this();
        }

        public Companion() {
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        if (getDialog() instanceof DuxBasePanelDialog) {
            Dialog dialog = getDialog();
            Intrinsics.checkNotNull(dialog, "null cannot be cast to non-null type com.bytedance.dux.panel.DuxBasePanelDialog");
            ((DuxBasePanelDialog) dialog).hideHeader();
        }
    }

    public static final class DuxActionSheetBuilder {
        public CharSequence LIZ;
        public CharSequence LIZIZ;
        public CharSequence LIZJ;
        public View.OnClickListener LJ;
        public boolean LJFF;
        public boolean LJI;
        public boolean LJII;
        public final ArrayList<C0L1J> LIZLLL = new ArrayList<>();
        public final Location LJIIIIZZ = Location.CENTER;

        public final DuxActionSheet build() {
            DuxActionSheet duxActionSheet = new DuxActionSheet();
            duxActionSheet.mActions = this.LIZLLL;
            duxActionSheet.setMTitle(this.LIZ);
            duxActionSheet.setMSubTitle(this.LIZIZ);
            duxActionSheet.setMCancelText(this.LIZJ);
            duxActionSheet.setMCancelBtnClickListener(this.LJ);
            duxActionSheet.setAutoSwitchDayNight(this.LJI);
            duxActionSheet.setForceDark(this.LJFF);
            duxActionSheet.setDisableAutoAdaptHeight(false);
            boolean z = this.LJII;
            duxActionSheet.limitLargeFontScale = z;
            duxActionSheet.actionSheetToken = C1CMO.LJFF.LIZ(z);
            duxActionSheet.setLocation(this.LJIIIIZZ);
            return duxActionSheet;
        }

        public final DuxActionSheetBuilder autoSwitchDayNight(boolean z) {
            this.LJI = z;
            return this;
        }

        public final DuxActionSheetBuilder addHighlightAction(CharSequence title, Function2<? super View, ? super DialogFragment, Unit> function2) {
            Intrinsics.checkNotNullParameter(title, "title");
            this.LIZLLL.add(new C0L1J(title, null, true, false, function2));
            return this;
        }

        public final DuxActionSheetBuilder addAction(CharSequence charSequence, CharSequence charSequence2, Function2<? super View, ? super DialogFragment, Unit> function2) {
            this.LIZLLL.add(new C0L1J(charSequence, charSequence2, false, false, function2));
            return this;
        }
    }

    public final void setMActionContainer(LinearLayout linearLayout) {
        this.mActionContainer = linearLayout;
    }

    public final void setMCancelBtnClickListener(View.OnClickListener onClickListener) {
        this.mCancelBtnClickListener = onClickListener;
    }

    public final void setMCancelText(CharSequence charSequence) {
        this.mCancelText = charSequence;
    }

    public final void setMSubTitle(CharSequence charSequence) {
        this.mSubTitle = charSequence;
    }

    public final void setMSubTitleText(DuxTextView duxTextView) {
        this.mSubTitleText = duxTextView;
    }

    public final void setMTitle(CharSequence charSequence) {
        this.mTitle = charSequence;
    }

    public final void setMTitleText(DuxTextView duxTextView) {
        this.mTitleText = duxTextView;
    }

    public final void addOnDismissListener(DialogInterface.OnDismissListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.onDismissListeners.add(listener);
    }

    public final boolean removeOnDismissListener(DialogInterface.OnDismissListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        return this.onDismissListeners.remove(listener);
    }

    @Override // com.bytedance.dux.panel.DuxBasicPanelFragment, androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onDismiss(dialog);
        Iterator<DialogInterface.OnDismissListener> it = this.onDismissListeners.iterator();
        while (it.hasNext()) {
            it.next().onDismiss(dialog);
        }
    }

    @Override // com.bytedance.dux.panel.DuxBasicPanelFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        DuxBasePanelDialog duxBasePanelDialog = new DuxBasePanelDialog(contextRequireContext, R.style.__res_0x7f12033a);
        duxBasePanelDialog.setExpandable(false);
        duxBasePanelDialog.setRemoveMinHeight(true);
        duxBasePanelDialog.setDisableAutoAdaptHeight(true);
        duxBasePanelDialog.setLocation(getLocation());
        return duxBasePanelDialog;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:4:0x000a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final int getSpecColor(java.lang.String r3) {
        /*
            r2 = this;
            int r0 = r3.hashCode()
            r1 = 2131100056(0x7f060198, float:1.7812483E38)
            switch(r0) {
                case -1951390164: goto L9e;
                case -1672427580: goto L7e;
                case -1210163878: goto L5e;
                case -1209866229: goto L3e;
                case 1704015448: goto L29;
                case 1915336728: goto L14;
                default: goto La;
            }
        La:
            r1 = 0
        Lb:
            android.content.Context r0 = r2.requireContext()
            int r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(r0, r1)
            return r0
        L14:
            java.lang.String r0 = "extension_subtitle"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto La
            boolean r0 = r2.getForceDark()
            if (r0 != 0) goto L99
            boolean r0 = r2.getAutoSwitchDayNight()
            if (r0 == 0) goto L94
            goto Lb
        L29:
            java.lang.String r0 = "extension_title"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto La
            boolean r0 = r2.getForceDark()
            if (r0 != 0) goto L99
            boolean r0 = r2.getAutoSwitchDayNight()
            if (r0 == 0) goto L94
            goto Lb
        L3e:
            java.lang.String r0 = "divider_view"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto La
            boolean r0 = r2.getForceDark()
            if (r0 == 0) goto L50
            r1 = 2131099793(0x7f060091, float:1.781195E38)
            goto Lb
        L50:
            boolean r0 = r2.getAutoSwitchDayNight()
            if (r0 == 0) goto L5a
            r1 = 2131099712(0x7f060040, float:1.7811785E38)
            goto Lb
        L5a:
            r1 = 2131099708(0x7f06003c, float:1.7811777E38)
            goto Lb
        L5e:
            java.lang.String r0 = "divider_line"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto La
            boolean r0 = r2.getForceDark()
            if (r0 == 0) goto L70
            r1 = 2131099776(0x7f060080, float:1.7811915E38)
            goto Lb
        L70:
            boolean r0 = r2.getAutoSwitchDayNight()
            if (r0 == 0) goto L7a
            r1 = 2131099890(0x7f0600f2, float:1.7812146E38)
            goto Lb
        L7a:
            r1 = 2131099893(0x7f0600f5, float:1.7812152E38)
            goto Lb
        L7e:
            java.lang.String r0 = "item_subtitle"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto La
            boolean r0 = r2.getForceDark()
            if (r0 != 0) goto L99
            boolean r0 = r2.getAutoSwitchDayNight()
            if (r0 == 0) goto L94
            goto Lb
        L94:
            r1 = 2131100049(0x7f060191, float:1.7812468E38)
            goto Lb
        L99:
            r1 = 2131099799(0x7f060097, float:1.7811961E38)
            goto Lb
        L9e:
            java.lang.String r0 = "item_title"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto La
            boolean r0 = r2.getForceDark()
            if (r0 == 0) goto Lb1
            r1 = 2131099797(0x7f060095, float:1.7811957E38)
            goto Lb
        Lb1:
            boolean r0 = r2.getAutoSwitchDayNight()
            if (r0 == 0) goto Lbc
            r1 = 2131100034(0x7f060182, float:1.7812438E38)
            goto Lb
        Lbc:
            r1 = 2131100047(0x7f06018f, float:1.7812464E38)
            goto Lb
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.dux.sheet.DuxActionSheet.getSpecColor(java.lang.String):int");
    }

    @Override // com.bytedance.dux.panel.DuxBasicPanelFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) throws Throwable {
        Drawable drawable;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        Float fLIZJ;
        Float fLIZLLL;
        ViewGroup.MarginLayoutParams marginLayoutParams2;
        ViewGroup.MarginLayoutParams marginLayoutParams3;
        ViewGroup.MarginLayoutParams marginLayoutParams4;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.uv);
        if (getForceDark()) {
            drawable = ContextCompat.getDrawable(requireContext(), R.drawable.__res_0x7f0817ec);
        } else if (getAutoSwitchDayNight()) {
            drawable = ContextCompat.getDrawable(requireContext(), R.drawable.__res_0x7f0817ed);
        } else {
            drawable = ContextCompat.getDrawable(requireContext(), R.drawable.__res_0x7f0817eb);
        }
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackground(drawable);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.f_f_res_0x7f0a2cea).setBackgroundColor(getSpecColor("divider_view"));
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.vx1);
        int i = R.id.uz;
        DuxTextView duxTextView = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, R.id.uz);
        this.mTitleText = duxTextView;
        if (duxTextView != null) {
            duxTextView.setTextColor(getSpecColor("extension_title"));
        }
        int i2 = R.id.ux;
        DuxTextView duxTextView2 = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, R.id.ux);
        this.mSubTitleText = duxTextView2;
        if (duxTextView2 != null) {
            duxTextView2.setTextColor(getSpecColor("extension_subtitle"));
        }
        int i3 = R.id.vag;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, R.id.vag);
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.setBackgroundColor(getSpecColor("divider_line"));
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.setVisibility(4);
        CharSequence charSequence = this.mTitle;
        if (charSequence != null) {
            DuxTextView duxTextView3 = this.mTitleText;
            if (duxTextView3 != null) {
                duxTextView3.setText(charSequence);
            }
            DuxTextView duxTextView4 = this.mTitleText;
            if (duxTextView4 != null) {
                duxTextView4.setVisibility(0);
            }
            DuxTextView duxTextView5 = this.mSubTitleText;
            if (duxTextView5 != null) {
                duxTextView5.setMaxLines(1);
            }
            DuxTextView duxTextView6 = this.mSubTitleText;
            if (duxTextView6 != null) {
                ViewGroup.LayoutParams layoutParams = duxTextView6.getLayoutParams();
                if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams4 = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                    marginLayoutParams4.topMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                } else {
                    marginLayoutParams4 = null;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxTextView6, marginLayoutParams4);
            }
        } else {
            DuxTextView duxTextView7 = this.mTitleText;
            if (duxTextView7 != null) {
                duxTextView7.setVisibility(8);
            }
            DuxTextView duxTextView8 = this.mSubTitleText;
            if (duxTextView8 != null) {
                duxTextView8.setMaxLines(2);
            }
            DuxTextView duxTextView9 = this.mSubTitleText;
            if (duxTextView9 != null) {
                ViewGroup.LayoutParams layoutParams2 = duxTextView9.getLayoutParams();
                if ((layoutParams2 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams2) != null) {
                    marginLayoutParams.topMargin = 0;
                } else {
                    marginLayoutParams = null;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxTextView9, marginLayoutParams);
            }
        }
        CharSequence charSequence2 = this.mSubTitle;
        if (charSequence2 != null) {
            DuxTextView duxTextView10 = this.mSubTitleText;
            if (duxTextView10 != null) {
                duxTextView10.setText(charSequence2);
            }
            DuxTextView duxTextView11 = this.mSubTitleText;
            if (duxTextView11 != null) {
                duxTextView11.setVisibility(0);
            }
        } else {
            DuxTextView duxTextView12 = this.mSubTitleText;
            if (duxTextView12 != null) {
                duxTextView12.setVisibility(8);
            }
        }
        if (this.mTitle == null && this.mSubTitle == null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(8);
        }
        AppCompatTextView appCompatTextView = (AppCompatTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.c1r);
        if (appCompatTextView != null) {
            appCompatTextView.setTextColor(getSpecColor("item_title"));
        }
        CharSequence charSequence3 = this.mCancelText;
        if (charSequence3 != null && appCompatTextView != null) {
            appCompatTextView.setText(charSequence3);
        }
        appCompatTextView.setAccessibilityDelegate(new View.AccessibilityDelegate() { // from class: X.1CMV
            @Override // android.view.View.AccessibilityDelegate
            public final void onInitializeAccessibilityNodeInfo(View host, AccessibilityNodeInfo info) {
                Intrinsics.checkNotNullParameter(host, "host");
                Intrinsics.checkNotNullParameter(info, "info");
                super.onInitializeAccessibilityNodeInfo(host, info);
                info.setClassName("android.widget.ImageButton");
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(appCompatTextView, new ACListenerS40S0100000_2(this, 1053));
        C1CMO c1cmo = this.actionSheetToken;
        if (c1cmo == null) {
            if (this.limitLargeFontScale) {
                Intrinsics.checkNotNull(appCompatTextView);
                C1111104Gc.LIZJ(appCompatTextView, 17.0f);
                DuxTextView duxTextView13 = this.mTitleText;
                if (duxTextView13 != null) {
                    C1111104Gc.LIZJ(duxTextView13, 15.0f);
                }
                DuxTextView duxTextView14 = this.mSubTitleText;
                if (duxTextView14 != null) {
                    C1111104Gc.LIZJ(duxTextView14, 13.0f);
                }
            }
        } else {
            Float fLJFF = c1cmo.LJFF();
            if (fLJFF != null) {
                appCompatTextView.setTextSize(1, fLJFF.floatValue());
            }
            C1CMO c1cmo2 = this.actionSheetToken;
            if (c1cmo2 != null && (fLIZLLL = c1cmo2.LIZLLL()) != null) {
                float fFloatValue = fLIZLLL.floatValue();
                DuxTextView duxTextView15 = this.mTitleText;
                if (duxTextView15 != null) {
                    duxTextView15.setTextSize(1, fFloatValue);
                }
            }
            C1CMO c1cmo3 = this.actionSheetToken;
            if (c1cmo3 != null && (fLIZJ = c1cmo3.LIZJ()) != null) {
                float fFloatValue2 = fLIZJ.floatValue();
                DuxTextView duxTextView16 = this.mSubTitleText;
                if (duxTextView16 != null) {
                    duxTextView16.setTextSize(1, fFloatValue2);
                }
            }
        }
        this.mActionContainer = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ej);
        Iterator<C0L1J> it = this.mActions.iterator();
        while (it.hasNext()) {
            final C0L1J next = it.next();
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d0c0b, this.mActionContainer, false);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, new ACListenerS16S0200000_2(next, this, 202));
            AppCompatTextView appCompatTextView2 = (AppCompatTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, i);
            AppCompatTextView appCompatTextView3 = (AppCompatTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, i2);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, i3);
            if (appCompatTextView2 != null) {
                appCompatTextView2.setTextColor(getSpecColor("item_title"));
            }
            if (appCompatTextView3 != null) {
                appCompatTextView3.setTextColor(getSpecColor("item_subtitle"));
            }
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4.setBackgroundColor(getSpecColor("divider_line"));
            }
            if (this.mActions.indexOf(next) == 0 && viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.getVisibility() == 8) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4.setVisibility(4);
            } else {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4.setVisibility(0);
            }
            CharSequence charSequence4 = next.LIZ;
            if (charSequence4 != null) {
                appCompatTextView2.setText(charSequence4);
                appCompatTextView2.setVisibility(0);
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.setContentDescription(next.LIZ);
                appCompatTextView3.setMaxLines(1);
                ViewGroup.LayoutParams layoutParams3 = appCompatTextView3.getLayoutParams();
                if ((layoutParams3 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams3 = (ViewGroup.MarginLayoutParams) layoutParams3) != null) {
                    marginLayoutParams3.topMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                } else {
                    marginLayoutParams3 = null;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(appCompatTextView3, marginLayoutParams3);
            } else {
                appCompatTextView2.setVisibility(8);
                appCompatTextView3.setMaxLines(2);
                ViewGroup.LayoutParams layoutParams4 = appCompatTextView3.getLayoutParams();
                if ((layoutParams4 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams4) != null) {
                    marginLayoutParams2.topMargin = 0;
                } else {
                    marginLayoutParams2 = null;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(appCompatTextView3, marginLayoutParams2);
            }
            CharSequence charSequence5 = next.LIZIZ;
            if (charSequence5 != null) {
                appCompatTextView3.setText(charSequence5);
                appCompatTextView3.setVisibility(0);
                StringBuilder sb = StringBuilderCache.get();
                sb.append((Object) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.getContentDescription());
                sb.append(", ");
                sb.append((Object) next.LIZIZ);
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.setContentDescription(StringBuilderCache.release(sb));
            } else {
                appCompatTextView3.setVisibility(8);
            }
            if (next.LIZJ) {
                appCompatTextView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(requireContext(), R.color.__res_0x7f0601e7));
            }
            if (next.LIZLLL) {
                appCompatTextView2.setTypeface(null, 1);
            }
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.setAccessibilityDelegate(new View.AccessibilityDelegate() { // from class: X.1CMU
                @Override // android.view.View.AccessibilityDelegate
                public final void onInitializeAccessibilityNodeInfo(View host, AccessibilityNodeInfo info) {
                    Intrinsics.checkNotNullParameter(host, "host");
                    Intrinsics.checkNotNullParameter(info, "info");
                    super.onInitializeAccessibilityNodeInfo(host, info);
                    info.setClassName("android.widget.ImageButton");
                    if (next.LIZJ) {
                        host.setSelected(true);
                    }
                }
            });
            LinearLayout linearLayout = this.mActionContainer;
            if (linearLayout != null) {
                linearLayout.addView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            }
            C1CMO c1cmo4 = this.actionSheetToken;
            if (c1cmo4 == null) {
                if (this.limitLargeFontScale) {
                    Intrinsics.checkNotNull(appCompatTextView2);
                    C1111104Gc.LIZJ(appCompatTextView2, 17.0f);
                    Intrinsics.checkNotNull(appCompatTextView3);
                    C1111104Gc.LIZJ(appCompatTextView3, 13.0f);
                }
            } else {
                Intrinsics.checkNotNull(c1cmo4);
                Float fLJFF2 = c1cmo4.LJFF();
                if (fLJFF2 != null) {
                    appCompatTextView2.setTextSize(1, fLJFF2.floatValue());
                }
                Float fLJ = c1cmo4.LJ();
                if (fLJ != null) {
                    appCompatTextView3.setTextSize(1, fLJ.floatValue());
                }
            }
            i = R.id.uz;
            i2 = R.id.ux;
            i3 = R.id.vag;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        boolean z = DuxConfig.LIZ;
        if (DuxConfig.LIZIZ(PadAdaptScene.ACTION_PANEL) && !getDisableAutoScrollable()) {
            NestedScrollView nestedScrollView = new NestedScrollView(requireContext());
            nestedScrollView.addView(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d0c2b, null, false));
            return nestedScrollView;
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d0c2b, viewGroup, false);
    }
}
