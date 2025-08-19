package com.ss.android.ugc.aweme.search.widget;

import X.C15J6;
import X.C15J7;
import X.C15J9;
import X.C15JA;
import Y.ACListenerS42S0100000_4;
import android.app.Dialog;
import android.content.DialogInterface;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.search.widget.SearchWidgetPermissionDialogFragment;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes38.dex */
public abstract class SearchWidgetPermissionDialogFragment extends BottomSheetDialogFragment implements SceneInterface {
    public static final C15J9 Companion = new Object() { // from class: X.15J9
    };
    public static C15JA innerConfig;
    public boolean hasClickedBlank = true;

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/search/widget/SearchWidgetPermissionDialogFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "SearchWidgetPermissionDialogFragment";
    }

    public abstract C15J7 getUiConfig();

    public abstract void onClose(CloseWay closeWay);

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

        public static EnumEntries<CloseWay> getEntries() {
            return $ENTRIES;
        }

        public static CloseWay[] values() {
            return (CloseWay[]) $VALUES.clone();
        }

        static {
            CloseWay closeWay = new CloseWay("CLICK_OPEN", 0);
            CLICK_OPEN = closeWay;
            CloseWay closeWay2 = new CloseWay("CLICK_LATER", 1);
            CLICK_LATER = closeWay2;
            CloseWay closeWay3 = new CloseWay("CLICK_CLOSE", 2);
            CLICK_CLOSE = closeWay3;
            CloseWay closeWay4 = new CloseWay("CLICK_BACK", 3);
            CLICK_BACK = closeWay4;
            CloseWay closeWay5 = new CloseWay("CLICK_BLANK", 4);
            CLICK_BLANK = closeWay5;
            CloseWay closeWay6 = new CloseWay("SWIPE_CLOSE", 5);
            SWIPE_CLOSE = closeWay6;
            CloseWay[] closeWayArr = {closeWay, closeWay2, closeWay3, closeWay4, closeWay5, closeWay6};
            $VALUES = closeWayArr;
            $ENTRIES = EnumEntriesKt.enumEntries(closeWayArr);
        }

        public static CloseWay valueOf(String str) {
            return (CloseWay) Enum.valueOf(CloseWay.class, str);
        }

        public CloseWay(String str, int i) {
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(0, R.style.__res_0x7f120aaf);
    }

    public final void registerBottomSheetCallback(View view) {
        BottomSheetBehavior.from(view).setBottomSheetCallback(new BottomSheetBehavior.BottomSheetCallback() { // from class: X.15J3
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
                            SearchWidgetPermissionDialogFragment searchWidgetPermissionDialogFragment = this.LIZIZ;
                            searchWidgetPermissionDialogFragment.hasClickedBlank = false;
                            searchWidgetPermissionDialogFragment.onClose(SearchWidgetPermissionDialogFragment.CloseWay.SWIPE_CLOSE);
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
            onClose(CloseWay.CLICK_BLANK);
        }
    }

    private final void initListeners(final C15J6 c15j6) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c15j6.LJI, new ACListenerS42S0100000_4(this, 518));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c15j6.LJFF, new ACListenerS42S0100000_4(this, 519));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c15j6.LJII, new ACListenerS42S0100000_4(this, 520));
        TimonTransmit.android_view_View_post(c15j6.LIZ, new Runnable() { // from class: X.15J5
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                View view;
                Object parent = c15j6.LIZ.getParent();
                if ((parent instanceof View) && (view = (View) parent) != null) {
                    this.registerBottomSheetCallback(view);
                }
                Dialog dialog = this.getDialog();
                if (dialog != null) {
                    final SearchWidgetPermissionDialogFragment searchWidgetPermissionDialogFragment = this;
                    dialog.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: X.15J4
                        @Override // android.content.DialogInterface.OnKeyListener
                        public final boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
                            if (i == 4 && keyEvent != null && keyEvent.getAction() == 1) {
                                SearchWidgetPermissionDialogFragment searchWidgetPermissionDialogFragment2 = searchWidgetPermissionDialogFragment;
                                searchWidgetPermissionDialogFragment2.hasClickedBlank = false;
                                searchWidgetPermissionDialogFragment2.onClose(SearchWidgetPermissionDialogFragment.CloseWay.CLICK_BACK);
                            }
                            return false;
                        }
                    });
                }
            }
        });
    }

    public void initViews(C15J6 views) {
        Intrinsics.checkNotNullParameter(views, "views");
        C15J7 uiConfig = getUiConfig();
        views.LIZLLL.setText(uiConfig.LIZLLL());
        views.LJ.setText(uiConfig.LIZJ());
        DuxTextView duxTextView = views.LJFF;
        duxTextView.setText(uiConfig.LIZ());
        duxTextView.setBackground(createRoundedDrawable(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(duxTextView.getContext(), R.color.BGInput), DuxUnitExtensionKt.dp2px(8)));
        DuxTextView duxTextView2 = views.LJI;
        duxTextView2.setText(uiConfig.LIZIZ());
        duxTextView2.setBackground(createRoundedDrawable(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(duxTextView2.getContext(), R.color.__res_0x7f060156), DuxUnitExtensionKt.dp2px(8)));
        PowerfulCardView powerfulCardView = views.LIZJ;
        float fDp2px = DuxUnitExtensionKt.dp2px(12.0f);
        powerfulCardView.setTlRadius(fDp2px);
        powerfulCardView.setTrRadius(fDp2px);
    }

    private final GradientDrawable createRoundedDrawable(int i, int i2) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setCornerRadius(i2);
        gradientDrawable.setColor(i);
        return gradientDrawable;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d323f, null, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        C15J6 c15j6 = new C15J6(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        initViews(c15j6);
        initListeners(c15j6);
        if (viewGroup != null) {
            viewGroup.setBackgroundResource(android.R.color.transparent);
        }
        return c15j6.LIZ;
    }
}
