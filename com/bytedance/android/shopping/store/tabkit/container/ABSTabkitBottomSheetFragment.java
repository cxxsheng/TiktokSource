package com.bytedance.android.shopping.store.tabkit.container;

import X.C617150O2k;
import X.InterfaceC617120O2h;
import Y.ACListenerS40S0100000_2;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.bytedance.android.ec.core.utils.SharedUtils;
import com.bytedance.android.shopping.store.tabkit.container.ABSTabkitBottomSheetFragment;
import com.bytedance.android.shopping.store.tabkit.container.TabKitBottomSheetBehavior;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Iterator;
import java.util.LinkedList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes7.dex */
public abstract class ABSTabkitBottomSheetFragment extends BottomSheetDialogFragment implements SceneInterface {
    public static final C617150O2k Companion = new Object() { // from class: X.0O2k
    };
    public TabKitBottomSheetBehavior<View> behavior;
    public View designBottomSheet;
    public Function0<Boolean> onBackClickListener;
    public final LinkedList<InterfaceC617120O2h> onExpandStateChangedListeners = new LinkedList<>();
    public int screenStatus = 1;
    public boolean enablePullDownClose = true;
    public boolean enablePullUpExpand = true;

    public abstract int getDialogLayoutId();

    public abstract int getLayoutId();

    public String getSceneFullName() {
        return "com/bytedance/android/shopping/store/tabkit/container/ABSTabkitBottomSheetFragment";
    }

    public String getSceneSimpleName() {
        return "ABSTabkitBottomSheetFragment";
    }

    public void onClickBlank(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
    }

    public void onExpandStateChanged(boolean z) {
    }

    public void onOffset(float f) {
    }

    public void onStateChanged(int i) {
    }

    public final boolean getEnablePullDownClose() {
        return this.enablePullDownClose;
    }

    public final boolean getEnablePullUpExpand() {
        return this.enablePullUpExpand;
    }

    public final Function0<Boolean> getOnBackClickListener() {
        return this.onBackClickListener;
    }

    public final int getScreenStatus() {
        return this.screenStatus;
    }

    public int getPeekHeight() {
        if (this.screenStatus == 3) {
            return 0;
        }
        return SharedUtils.Companion.getPREFERRED_DIALOG_HEIGHT();
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() throws NoSuchMethodException, SecurityException {
        super.onResume();
        try {
            View view = getView();
            if (view != null) {
                TimonTransmit.android_view_View_postDelayed(view, new Runnable() { // from class: X.0O2f
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        Window window;
                        Dialog dialog = this.a.getDialog();
                        if (dialog != null && (window = dialog.getWindow()) != null) {
                            window.setWindowAnimations(R.style.__res_0x7f120523);
                        }
                    }
                }, 300L);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.sh.sto.tab1.con.abs63", "ores3", "java/lang/Exception", ProfileManager.VERSION);
            ECExceptionMonitor.ensureNotReachHere(e);
        }
    }

    private final void initDialog() {
        View viewFindViewById;
        Window window;
        View viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById;
        CoordinatorLayout.LayoutParams layoutParams;
        Window window2;
        if (this.screenStatus != 3 && this.designBottomSheet == null) {
            Dialog dialog = getDialog();
            ViewGroup.LayoutParams layoutParams2 = null;
            if (dialog != null && (window2 = dialog.getWindow()) != null) {
                viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById(window2, R.id.g_8_res_0x7f0a3321);
            } else {
                viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById = null;
            }
            this.designBottomSheet = viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById;
            this.behavior = new TabKitBottomSheetBehavior<>();
            View view = this.designBottomSheet;
            if (view != null) {
                layoutParams2 = view.getLayoutParams();
            }
            if ((layoutParams2 instanceof CoordinatorLayout.LayoutParams) && (layoutParams = (CoordinatorLayout.LayoutParams) layoutParams2) != null) {
                layoutParams.setBehavior(this.behavior);
            }
        }
        Dialog dialog2 = getDialog();
        if (dialog2 != null && (window = dialog2.getWindow()) != null) {
            window.setBackgroundDrawableResource(R.color.__res_0x7f060803);
        }
        Dialog dialog3 = getDialog();
        if (dialog3 != null) {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener(dialog3, this);
        }
        Dialog dialog4 = getDialog();
        if (dialog4 != null) {
            dialog4.setOnShowListener(new DialogInterface.OnShowListener() { // from class: X.0O2i
                @Override // android.content.DialogInterface.OnShowListener
                public final void onShow(DialogInterface dialogInterface) {
                    int i;
                    final ABSTabkitBottomSheetFragment aBSTabkitBottomSheetFragment = this.a;
                    View view2 = aBSTabkitBottomSheetFragment.designBottomSheet;
                    if (view2 != null) {
                        if (aBSTabkitBottomSheetFragment.getEnablePullUpExpand()) {
                            ViewGroup.LayoutParams layoutParams3 = view2.getLayoutParams();
                            layoutParams3.width = -1;
                            layoutParams3.height = -1;
                        } else {
                            ViewGroup.LayoutParams layoutParams4 = view2.getLayoutParams();
                            layoutParams4.width = -1;
                            layoutParams4.height = aBSTabkitBottomSheetFragment.getPeekHeight();
                        }
                        TabKitBottomSheetBehavior<View> tabKitBottomSheetBehavior = aBSTabkitBottomSheetFragment.behavior;
                        if (tabKitBottomSheetBehavior != null) {
                            tabKitBottomSheetBehavior.D.add(new InterfaceC618860O8z() { // from class: X.0O2g
                                @Override // X.InterfaceC618860O8z
                                public final void LIZ(View bottomSheet, float f) {
                                    Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
                                    aBSTabkitBottomSheetFragment.onOffset(f);
                                }

                                @Override // X.InterfaceC618860O8z
                                public final void onStateChanged(View bottomSheet, int i2) {
                                    Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
                                    aBSTabkitBottomSheetFragment.onStateChanged(i2);
                                    if (i2 == 5) {
                                        Dialog dialog5 = aBSTabkitBottomSheetFragment.getDialog();
                                        if (dialog5 != null) {
                                            dialog5.dismiss();
                                            return;
                                        }
                                        return;
                                    }
                                    if (i2 == 3) {
                                        aBSTabkitBottomSheetFragment.onExpandStateChanged(true);
                                        Iterator<InterfaceC617120O2h> it = aBSTabkitBottomSheetFragment.onExpandStateChangedListeners.iterator();
                                        while (it.hasNext()) {
                                            it.next().LIZ();
                                        }
                                        return;
                                    }
                                    if (i2 != 4) {
                                        return;
                                    }
                                    aBSTabkitBottomSheetFragment.onExpandStateChanged(false);
                                    Iterator<InterfaceC617120O2h> it2 = aBSTabkitBottomSheetFragment.onExpandStateChangedListeners.iterator();
                                    while (it2.hasNext()) {
                                        it2.next().LIZ();
                                    }
                                }

                                @Override // X.InterfaceC618860O8z
                                public final void LIZIZ(float f, int i2, int i3, int i4, View bottomSheet) {
                                    Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
                                }
                            });
                        }
                        TabKitBottomSheetBehavior<View> tabKitBottomSheetBehavior2 = aBSTabkitBottomSheetFragment.behavior;
                        if (tabKitBottomSheetBehavior2 != null) {
                            tabKitBottomSheetBehavior2.setHideable(aBSTabkitBottomSheetFragment.getEnablePullDownClose());
                        }
                        TabKitBottomSheetBehavior<View> tabKitBottomSheetBehavior3 = aBSTabkitBottomSheetFragment.behavior;
                        if (tabKitBottomSheetBehavior3 != null) {
                            tabKitBottomSheetBehavior3.setPeekHeight(aBSTabkitBottomSheetFragment.getPeekHeight());
                        }
                        TabKitBottomSheetBehavior<View> tabKitBottomSheetBehavior4 = aBSTabkitBottomSheetFragment.behavior;
                        if (tabKitBottomSheetBehavior4 != null) {
                            tabKitBottomSheetBehavior4.e = aBSTabkitBottomSheetFragment.getEnablePullUpExpand();
                        }
                        TabKitBottomSheetBehavior<View> tabKitBottomSheetBehavior5 = aBSTabkitBottomSheetFragment.behavior;
                        if (tabKitBottomSheetBehavior5 != null) {
                            if (aBSTabkitBottomSheetFragment.getScreenStatus() == 1) {
                                i = 4;
                            } else {
                                i = 3;
                            }
                            tabKitBottomSheetBehavior5.setState(i);
                        }
                    }
                }
            });
        }
        Dialog dialog5 = getDialog();
        if (dialog5 != null) {
            dialog5.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: X.0O2j
                @Override // android.content.DialogInterface.OnKeyListener
                public final boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
                    Function0<Boolean> onBackClickListener;
                    if (i != 4 || keyEvent.getAction() != 1 || (onBackClickListener = this.a.getOnBackClickListener()) == null) {
                        return false;
                    }
                    return onBackClickListener.invoke().booleanValue();
                }
            });
        }
        Dialog dialog6 = getDialog();
        if (dialog6 != null && (viewFindViewById = dialog6.findViewById(R.id.v9__res_0x7f0a9185)) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById, new ACListenerS40S0100000_2(this, 930));
        }
    }

    public final void setOnBackClickListener(Function0<Boolean> function0) {
        this.onBackClickListener = function0;
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        initDialog();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        Dialog dialog = getDialog();
        if (dialog != null) {
            dialog.requestWindowFeature(1);
        }
        super.onCreate(bundle);
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        return new TabKitToggleBottomSheetDialog(requireContext(), getDialogLayoutId());
    }

    public final void setEnablePullDownClose(boolean z) {
        this.enablePullDownClose = z;
        TabKitBottomSheetBehavior<View> tabKitBottomSheetBehavior = this.behavior;
        if (tabKitBottomSheetBehavior != null) {
            tabKitBottomSheetBehavior.setHideable(z);
        }
    }

    public final void setEnablePullUpExpand(boolean z) {
        this.enablePullUpExpand = z;
        TabKitBottomSheetBehavior<View> tabKitBottomSheetBehavior = this.behavior;
        if (tabKitBottomSheetBehavior != null) {
            tabKitBottomSheetBehavior.e = z;
        }
    }

    public final void setScreenStatus(int i) {
        TabKitBottomSheetBehavior<View> tabKitBottomSheetBehavior;
        TabKitBottomSheetBehavior<View> tabKitBottomSheetBehavior2;
        this.screenStatus = i;
        if (i != 1) {
            if (i == 2) {
                if (!this.enablePullUpExpand && (tabKitBottomSheetBehavior2 = this.behavior) != null) {
                    tabKitBottomSheetBehavior2.e = true;
                    tabKitBottomSheetBehavior2.i = true;
                }
                TabKitBottomSheetBehavior<View> tabKitBottomSheetBehavior3 = this.behavior;
                if (tabKitBottomSheetBehavior3 != null) {
                    tabKitBottomSheetBehavior3.setState(3);
                    return;
                }
                return;
            }
            return;
        }
        if (!this.enablePullUpExpand && (tabKitBottomSheetBehavior = this.behavior) != null) {
            tabKitBottomSheetBehavior.e = false;
            tabKitBottomSheetBehavior.i = false;
        }
        TabKitBottomSheetBehavior<View> tabKitBottomSheetBehavior4 = this.behavior;
        if (tabKitBottomSheetBehavior4 == null) {
            return;
        }
        tabKitBottomSheetBehavior4.setState(4);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Context context = getContext();
        if (context != null) {
            return PluginResourcesKt.inflate(context, getLayoutId(), viewGroup, false);
        }
        return null;
    }
}
