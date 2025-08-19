package com.ss.android.ugc.aweme.location.permission;

import X.AbstractC20540615Iz;
import X.C0X5I;
import X.C15JD;
import X.C15LY;
import X.C20545615Kx;
import Y.ACListenerS79S0100000_42;
import android.app.Activity;
import android.app.Dialog;
import android.content.DialogInterface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.location.permission.DialogFragment;
import com.ss.android.ugc.aweme.location.permission.PowerfulCardView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS926S0100000_42;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes38.dex */
public abstract class DialogFragment extends BottomSheetDialogFragment implements SceneInterface {
    public static final Companion Companion = new Companion();
    public final Activity activity;
    public boolean hasClickedBlank;
    public final C20545615Kx innerConfig;
    public boolean shouldDismiss;
    public final C0X5I usingViews;

    public abstract String getClickEventName();

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/location/permission/DialogFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "DialogFragment";
    }

    public abstract String getShowEventName();

    public abstract AbstractC20540615Iz getUiConfig();

    public abstract void onClose(CloseWay closeWay);

    @Override // androidx.fragment.app.Fragment
    public final Activity getActivity() {
        return this.activity;
    }

    public final C20545615Kx getInnerConfig() {
        return this.innerConfig;
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class CloseWay {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ CloseWay[] $VALUES;
        public static final CloseWay CLICK_BACK;
        public static final CloseWay CLICK_BLANK;
        public static final CloseWay CLICK_CLOSE;
        public static final CloseWay CLICK_LATER;
        public static final CloseWay CLICK_OPEN;
        public static final CloseWay SWIPE_CLOSE;
        public final String reportName;

        public static EnumEntries<CloseWay> getEntries() {
            return $ENTRIES;
        }

        public static CloseWay[] values() {
            return (CloseWay[]) $VALUES.clone();
        }

        static {
            CloseWay closeWay = new CloseWay("CLICK_OPEN", 0, "open");
            CLICK_OPEN = closeWay;
            CloseWay closeWay2 = new CloseWay("CLICK_LATER", 1, "later");
            CLICK_LATER = closeWay2;
            CloseWay closeWay3 = new CloseWay("CLICK_CLOSE", 2, "close");
            CLICK_CLOSE = closeWay3;
            CloseWay closeWay4 = new CloseWay("CLICK_BACK", 3, "back");
            CLICK_BACK = closeWay4;
            CloseWay closeWay5 = new CloseWay("CLICK_BLANK", 4, "blank");
            CLICK_BLANK = closeWay5;
            CloseWay closeWay6 = new CloseWay("SWIPE_CLOSE", 5, "slide_close");
            SWIPE_CLOSE = closeWay6;
            CloseWay[] closeWayArr = {closeWay, closeWay2, closeWay3, closeWay4, closeWay5, closeWay6};
            $VALUES = closeWayArr;
            $ENTRIES = EnumEntriesKt.enumEntries(closeWayArr);
        }

        public static CloseWay valueOf(String str) {
            return (CloseWay) Enum.valueOf(CloseWay.class, str);
        }

        public CloseWay(String str, int i, String str2) {
            this.reportName = str2;
        }
    }

    public static final class Companion {
        public static void LIZIZ(C20545615Kx innerConfig) {
            Intrinsics.checkNotNullParameter(innerConfig, "innerConfig");
            LIZ(innerConfig, new ALambdaS926S0100000_42(innerConfig, 307));
        }

        public static void LIZJ(C20545615Kx innerConfig) {
            Intrinsics.checkNotNullParameter(innerConfig, "innerConfig");
            LIZ(innerConfig, new ALambdaS926S0100000_42(innerConfig, 308));
        }

        public static void LIZ(C20545615Kx c20545615Kx, Function1 function1) {
            Activity activity = c20545615Kx.LJI;
            if (activity == null || !(activity instanceof FragmentActivity)) {
                return;
            }
            try {
                ((androidx.fragment.app.DialogFragment) function1.invoke(activity)).show(((FragmentActivity) activity).getSupportFragmentManager(), "LocationDialog");
            } catch (IllegalStateException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.loc2.per.dia32", "sinn", "java/lang/IllegalStateException", ProfileManager.VERSION);
            }
        }
    }

    public final C15JD createImageLoadCallback(final C0X5I usingViews) {
        Intrinsics.checkNotNullParameter(usingViews, "usingViews");
        return new C15JD() { // from class: X.0X5H
            @Override // X.C15JD
            public final SmartImageView LIZIZ() {
                return this.LIZ.LIZIZ;
            }

            @Override // X.C15JD
            public final void LIZ() {
                this.LIZ.LIZIZ.setActualImageResource(R.drawable.__res_0x7f0815f7);
            }

            {
                this.LIZ.LIZIZ.setBackground(new ColorDrawable(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#ffffffff")));
                PowerfulCardView powerfulCardView = this.LIZ.LIZJ;
                float fDp2px = DuxUnitExtensionKt.dp2px(12.0f);
                powerfulCardView.setTlRadius(fDp2px);
                powerfulCardView.setTrRadius(fDp2px);
            }
        };
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(0, R.style.__res_0x7f1209f8);
    }

    public final void registerBottomSheetCallback(View view) {
        BottomSheetBehavior.from(view).setBottomSheetCallback(new BottomSheetBehavior.BottomSheetCallback() { // from class: X.15Iw
            public long LIZ;

            @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
            public final void onSlide(View bottomSheet, float f) {
                Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
            }

            @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
            public final void onStateChanged(View bottomSheet, int i) {
                Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
                if (i != 1) {
                    if (i == 5) {
                        if (this.LIZ > 0) {
                            DialogFragment dialogFragment = this.LIZIZ;
                            dialogFragment.hasClickedBlank = false;
                            DialogFragment.CloseWay closeWay = DialogFragment.CloseWay.SWIPE_CLOSE;
                            dialogFragment.onClose(closeWay);
                            C15LY.LIZJ(this.LIZIZ.getClickEventName(), this.LIZIZ.getInnerConfig(), closeWay.reportName, null);
                        }
                        this.LIZIZ.dismissAllowingStateLoss();
                        return;
                    }
                    return;
                }
                this.LIZ = System.currentTimeMillis();
            }
        });
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onDismiss(dialog);
        if (this.hasClickedBlank) {
            CloseWay closeWay = CloseWay.CLICK_BLANK;
            onClose(closeWay);
            C15LY.LIZJ(getClickEventName(), this.innerConfig, closeWay.reportName, null);
        }
    }

    private final void initListeners(final C0X5I c0x5i) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c0x5i.LJI, new ACListenerS79S0100000_42(this, 45));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c0x5i.LJFF, new ACListenerS79S0100000_42(this, 46));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c0x5i.LJII, new ACListenerS79S0100000_42(this, 47));
        TimonTransmit.android_view_View_post(c0x5i.LIZ, new Runnable() { // from class: X.15Ix
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                View view;
                Object parent = c0x5i.LIZ.getParent();
                if ((parent instanceof View) && (view = (View) parent) != null) {
                    this.registerBottomSheetCallback(view);
                }
                Dialog dialog = this.getDialog();
                if (dialog != null) {
                    final DialogFragment dialogFragment = this;
                    dialog.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: X.15Iy
                        @Override // android.content.DialogInterface.OnKeyListener
                        public final boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
                            if (i == 4 && keyEvent != null && keyEvent.getAction() == 1) {
                                DialogFragment dialogFragment2 = dialogFragment;
                                dialogFragment2.hasClickedBlank = false;
                                DialogFragment.CloseWay closeWay = DialogFragment.CloseWay.CLICK_BACK;
                                dialogFragment2.onClose(closeWay);
                                C15LY.LIZJ(dialogFragment.getClickEventName(), dialogFragment.getInnerConfig(), closeWay.reportName, null);
                            }
                            return false;
                        }
                    });
                }
            }
        });
    }

    public void initViews(C0X5I views) {
        Intrinsics.checkNotNullParameter(views, "views");
        AbstractC20540615Iz uiConfig = getUiConfig();
        views.LIZLLL.setText(uiConfig.LIZLLL());
        views.LJ.setText(uiConfig.LIZJ());
        TextView textView = views.LJFF;
        textView.setText(uiConfig.LIZ());
        textView.setBackground(createRoundedDrawable(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(textView.getContext(), R.color.BGInputReverse), DuxUnitExtensionKt.dp2px(8)));
        TextView textView2 = views.LJI;
        textView2.setText(uiConfig.LIZIZ());
        textView2.setBackground(createRoundedDrawable(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(textView2.getContext(), R.color.__res_0x7f060156), DuxUnitExtensionKt.dp2px(8)));
    }

    private final GradientDrawable createRoundedDrawable(int i, int i2) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setCornerRadius(i2);
        gradientDrawable.setColor(i);
        return gradientDrawable;
    }

    public DialogFragment(Activity activity, C20545615Kx innerConfig) throws Throwable {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(innerConfig, "innerConfig");
        this.activity = activity;
        this.innerConfig = innerConfig;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(activity), R.layout.__res_0x7f0d297e, null, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        C0X5I c0x5i = new C0X5I(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        initViews(c0x5i);
        initListeners(c0x5i);
        this.usingViews = c0x5i;
        this.hasClickedBlank = true;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        if (viewGroup != null) {
            viewGroup.setBackgroundResource(android.R.color.transparent);
        }
        C15LY.LIZJ(getShowEventName(), this.innerConfig, null, null);
        return this.usingViews.LIZ;
    }
}
