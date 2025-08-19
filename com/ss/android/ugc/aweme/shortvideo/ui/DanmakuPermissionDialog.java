package com.ss.android.ugc.aweme.shortvideo.ui;

import X.C05RM;
import X.C0GHI;
import X.C0TF7;
import X.C0TF8;
import X.C0TFA;
import X.C0TFI;
import X.C1D8O;
import X.C1G59;
import X.C2256591DDy;
import X.C2268221DjV;
import X.C2317371Fga;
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
import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ALambdaS955S0100000_18;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes11.dex */
public final class DanmakuPermissionDialog extends BottomSheetDialogFragment implements C1D8O {
    public static final C0TF7 Companion = new C0TF7();
    public Function1<? super Boolean, Unit> closeBeforePanel;
    public Function1<? super Boolean, Unit> dismissAction;
    public int fromIndex;
    public boolean mCallDismiss;
    public Function3<? super C0TFA, ? super String, ? super String, ? extends Object> onItemClick;
    public BaseShortVideoContext shortVideoContext;
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    public String topTitle = "";
    public String enterFrom = "";
    public int height = 800;
    public boolean dismissByScrollDown = true;
    public int dividerColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#000000");
    public int dividerHeight = 3;

    @JvmStatic
    public static final DanmakuPermissionDialog show(FragmentManager fragmentManager, BaseShortVideoContext baseShortVideoContext, String str, Function3<? super C0TFA, ? super String, ? super String, Unit> function3, int i, String str2, Function1<? super Boolean, Unit> function1, Function1<? super Boolean, Unit> function12) {
        Companion.getClass();
        return C0TF7.LIZ(fragmentManager, baseShortVideoContext, str, function3, i, str2, function1, function12);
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
        QmiHandler.setName2(transmitHandler, "DanmakuPermissionDialog_dismissByVerticalAnimation");
        transmitHandler.post(new Runnable() { // from class: X.0TFB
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.ui.dan38", "osto", "java/lang/Exception", ProfileManager.VERSION);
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
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        DmtTextView dmtTextView = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.tv_title);
        if (dmtTextView != null) {
            dmtTextView.setText(this.topTitle);
            C0TFI.LIZ(dmtTextView, dmtTextView.getTextSize() * C2268221DjV.LIZ().LJJLIIIJLJLI().fontScale());
        }
        BaseShortVideoContext baseShortVideoContext = this.shortVideoContext;
        if (baseShortVideoContext != null) {
            C0TF7 c0tf7 = Companion;
            int danType = baseShortVideoContext.getEditPermissionModel().getDanType();
            c0tf7.getClass();
            ArrayList arrayList = new ArrayList(4);
            String string = C2317371Fga.LIZ.getString(R.string.open_dan_all_permission);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            int i = 0;
            if (danType == 0) {
                z = true;
            } else {
                z = false;
            }
            arrayList.add(new C0TFA(0, string, z, false));
            String string2 = C2317371Fga.LIZ.getString(R.string.__res_0x7f1164ab);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            if (danType == 1) {
                z2 = true;
            } else {
                z2 = false;
            }
            arrayList.add(new C0TFA(1, string2, z2, false));
            String string3 = C2317371Fga.LIZ.getString(R.string.__res_0x7f1164ac);
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            if (danType == 2) {
                z3 = true;
            } else {
                z3 = false;
            }
            arrayList.add(new C0TFA(2, string3, z3, false));
            String string4 = C2317371Fga.LIZ.getString(R.string.__res_0x7f1164ad);
            Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
            if (danType == 3) {
                z4 = true;
            } else {
                z4 = false;
            }
            arrayList.add(new C0TFA(3, string4, z4, false));
            ArrayList arrayList2 = new ArrayList();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                Object next = it.next();
                if (((C0TFA) next).LIZJ) {
                    arrayList2.add(next);
                }
            }
            C0TFA c0tfa = (C0TFA) CollectionsKt___CollectionsKt.firstOrNull((List) arrayList2);
            if (c0tfa != null) {
                i = c0tfa.LIZ;
            }
            this.fromIndex = i;
            ((RecyclerView) _$_findCachedViewById(R.id.fmc)).setAdapter(new C0TF8(arrayList, new ALambdaS955S0100000_18(this, 9)));
            ((RecyclerView) _$_findCachedViewById(R.id.fmc)).setLayoutManager(new LinearLayoutManager(getContext()));
            ((RecyclerView) _$_findCachedViewById(R.id.fmc)).addItemDecoration(new C05RM(0.0f, this.dividerColor, this.dividerHeight, 1));
            TimonTransmit.android_view_View_postDelayed(view, new Runnable() { // from class: X.04nl
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    View viewFindViewById;
                    try {
                        Dialog dialog = this.a.getDialog();
                        if (dialog != null && (viewFindViewById = dialog.findViewById(R.id.v9__res_0x7f0a9185)) != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById, new ACListenerS40S0100000_2(this.a, 3946));
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.ui.DanmakuPermissionDialog$onViewCreated$3", "ru", "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                }
            }, 500L);
            Dialog dialog = getDialog();
            if (dialog != null) {
                dialog.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: X.0TFC
                    @Override // android.content.DialogInterface.OnKeyListener
                    public final boolean onKey(DialogInterface dialogInterface, int i2, KeyEvent keyEvent) {
                        if (i2 == 4) {
                            this.a.dismissByScrollDown = false;
                        }
                        return false;
                    }
                });
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d0bb6, viewGroup, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.widget.LinearLayout");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
