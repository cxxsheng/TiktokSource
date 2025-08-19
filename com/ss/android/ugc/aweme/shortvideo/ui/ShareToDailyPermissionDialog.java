package com.ss.android.ugc.aweme.shortvideo.ui;

import X.C05RM;
import X.C0GHI;
import X.C0TFA;
import X.C0TFD;
import X.C0TFF;
import X.C0TFI;
import X.C1D8O;
import X.C1G59;
import X.C2256591DDy;
import X.C2268221DjV;
import X.C427150GiE;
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
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.FragmentManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS955S0100000_18;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes11.dex */
public final class ShareToDailyPermissionDialog extends BottomSheetDialogFragment implements C1D8O {
    public static final C0TFF Companion = new C0TFF();
    public Function1<? super Boolean, Unit> closeBeforePanel;
    public List<C0TFA> dataList;
    public Function1<? super Boolean, Unit> dismissAction;
    public boolean mCallDismiss;
    public Function1<? super C0TFA, ? extends Object> onItemClick;
    public LinearLayout rootLayout;
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    public String topTitle = "";
    public int height = 800;
    public boolean dismissByScrollDown = true;
    public int dividerColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#000000");
    public int dividerHeight = 3;

    @JvmStatic
    public static final ShareToDailyPermissionDialog show(FragmentManager fragmentManager, String str, List<C0TFA> list, Function1<? super C0TFA, Unit> function1, int i, Function1<? super Boolean, Unit> function12, Function1<? super Boolean, Unit> function13) {
        Companion.getClass();
        return C0TFF.LIZ(fragmentManager, str, list, function1, i, function12, function13);
    }

    @Override // X.InterfaceC2256481DDn
    public void executePadAdaptOperation() {
    }

    @Override // X.C1D8O
    public float getPadAdaptContentPaddingTop() {
        return 6.0f;
    }

    public void _$_clearFindViewByIdCache() {
        this._$_findViewCache.clear();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // X.InterfaceC2256481DDn
    public C2256591DDy getPadAdaptDialogConfig() {
        return new C2256591DDy(R.color.__res_0x7f060123, false, null, null, false, false, false, false, false, false, 4094);
    }

    public final void dismissByVerticalAnimation() {
        Window window;
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            window.setWindowAnimations(R.style.bottom_dialog_anim);
        }
        TransmitHandler transmitHandler = new TransmitHandler();
        QmiHandler.setName2(transmitHandler, "ShareToDailyPermissionDialog_dismissByVerticalAnimation");
        transmitHandler.post(new Runnable() { // from class: X.0TFG
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.dismiss();
            }
        });
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStop() {
        Window window;
        super.onStop();
        if (!this.mCallDismiss) {
            try {
                Dialog dialog = getDialog();
                if (dialog != null && (window = dialog.getWindow()) != null) {
                    window.setWindowAnimations(0);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.ui.sha177", "osto", "java/lang/Exception", ProfileManager.VERSION);
                C1G59.LJIIIZ(C0GHI.LIZIZ, e);
            }
        }
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onDismiss(dialog);
        this.mCallDismiss = true;
        Function1<? super Boolean, Unit> function1 = this.dismissAction;
        if (function1 != null) {
            function1.invoke(Boolean.FALSE);
        }
    }

    public View _$_findCachedViewById(int i) {
        if (this._$_findViewCache == null) {
            this._$_findViewCache = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this._$_findViewCache.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
                this._$_findViewCache.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(1, R.style.__res_0x7f12051b);
        Context context = getContext();
        if (context != null) {
            this.dividerColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context.getResources(), R.color.__res_0x7f0600f2);
            this.dividerHeight = (int) UIUtils.dip2Px(getContext(), 0.5f);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        ((TextView) _$_findCachedViewById(R.id.tv_title)).setText(this.topTitle);
        DmtTextView dmtTextView = (DmtTextView) _$_findCachedViewById(R.id.tv_title);
        if (dmtTextView != null) {
            C0TFI.LIZ(dmtTextView, dmtTextView.getTextSize() * C2268221DjV.LIZ().LJJLIIIJLJLI().fontScale());
        }
        if (this.dataList == null) {
            this.dataList = new ArrayList();
        }
        List<C0TFA> list = this.dataList;
        if (list == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataList");
            list = null;
        }
        ((RecyclerView) _$_findCachedViewById(R.id.x6e)).setAdapter(new C0TFD(list, new ALambdaS955S0100000_18(this, 10)));
        ((RecyclerView) _$_findCachedViewById(R.id.x6e)).setLayoutManager(new LinearLayoutManager(getContext()));
        ((RecyclerView) _$_findCachedViewById(R.id.x6e)).addItemDecoration(new C05RM(C427150GiE.LIZ(16.0d), this.dividerColor, this.dividerHeight, 1));
        TimonTransmit.android_view_View_postDelayed(view, new Runnable() { // from class: X.04nk
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                View viewFindViewById;
                try {
                    Dialog dialog = this.a.getDialog();
                    if (dialog != null && (viewFindViewById = dialog.findViewById(R.id.v9__res_0x7f0a9185)) != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById, new ACListenerS40S0100000_2(this.a, 3959));
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.ui.ShareToDailyPermissionDialog$onViewCreated$2", "ru", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }
        }, 500L);
        Dialog dialog = getDialog();
        if (dialog != null) {
            dialog.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: X.0TFH
                @Override // android.content.DialogInterface.OnKeyListener
                public final boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
                    if (i == 4) {
                        this.a.dismissByScrollDown = false;
                    }
                    return false;
                }
            });
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d0bb7, viewGroup, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.widget.LinearLayout");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
