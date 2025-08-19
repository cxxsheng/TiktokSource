package com.ss.android.ugc.aweme.comment.keyboard.fragment;

import X.InterfaceC1048240dH9;
import X.InterfaceC1052210dNY;
import X.InterfaceC1055730dTE;
import android.app.Dialog;
import android.content.DialogInterface;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.view.WindowManager;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.DeviceUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.comment.keyboard.refactor.LandscapeInputPanel;
import com.ss.android.ugc.aweme.common.keyboard.KeyBoardObservable;
import com.ss.android.ugc.aweme.common.keyboard.MeasureLinearLayout;
import com.ss.android.ugc.aweme.common.ui.BaseDialogFragment;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.utils.imm.RomUtils;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class LandscapeKeyboardFragment extends BaseDialogFragment implements DialogInterface.OnShowListener, InterfaceC1055730dTE, InterfaceC1048240dH9 {
    public LandscapeInputPanel panel = new LandscapeInputPanel(this, this);

    @Override // X.InterfaceC1048240dH9
    public LifecycleOwner getPageLifecycleOwner() {
        return this;
    }

    @Override // com.ss.android.ugc.aweme.common.ui.BaseDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/comment/keyboard/fragment/LandscapeKeyboardFragment";
    }

    @Override // com.ss.android.ugc.aweme.common.ui.BaseDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "LandscapeKeyboardFragment";
    }

    @Override // X.InterfaceC1055730dTE
    public final LandscapeInputPanel getPanel() {
        return this.panel;
    }

    @Override // X.InterfaceC1055730dTE
    public InterfaceC1052210dNY getPanel() {
        LandscapeInputPanel landscapeInputPanel = this.panel;
        Intrinsics.checkNotNull(landscapeInputPanel);
        return landscapeInputPanel;
    }

    @Override // androidx.fragment.app.DialogFragment
    public void dismiss() {
        super.dismiss();
        LandscapeInputPanel landscapeInputPanel = this.panel;
        if (landscapeInputPanel != null) {
            landscapeInputPanel.hide(null);
        }
    }

    @Override // X.InterfaceC1055730dTE
    public void hideFragment() {
        try {
            super.dismiss();
        } catch (IllegalStateException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com4.ke.fra.lan12", "hifr", "java/lang/IllegalStateException", ProfileManager.VERSION);
            super.dismissAllowingStateLoss();
        }
    }

    @Override // com.ss.android.ugc.aweme.common.ui.BaseDialogFragment, androidx.fragment.app.Fragment
    public void onPause() {
        Window window;
        MeasureLinearLayout mOutWrapper;
        KeyBoardObservable keyBoardObservable;
        super.onPause();
        LandscapeInputPanel landscapeInputPanel = this.panel;
        if (landscapeInputPanel != null && (mOutWrapper = landscapeInputPanel.getMOutWrapper()) != null && (keyBoardObservable = mOutWrapper.getKeyBoardObservable()) != null) {
            LandscapeInputPanel landscapeInputPanel2 = this.panel;
            Intrinsics.checkNotNull(landscapeInputPanel2);
            keyBoardObservable.unRegister(landscapeInputPanel2);
        }
        try {
            Dialog dialog = getDialog();
            if (dialog != null && (window = dialog.getWindow()) != null) {
                window.setSoftInputMode(19);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com4.ke.fra.lan12", "opau", "java/lang/Exception", ProfileManager.VERSION);
            CrashlyticsWrapper.catchException(e);
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        Window window;
        super.onStart();
        try {
            Dialog dialog = getDialog();
            if (dialog != null && (window = dialog.getWindow()) != null) {
                WindowManager.LayoutParams attributes = window.getAttributes();
                if (attributes != null) {
                    attributes.dimAmount = 0.15f;
                }
                if (window != null) {
                    window.setAttributes(attributes);
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com4.ke.fra.lan12", "ost", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0041  */
    @Override // com.ss.android.ugc.aweme.common.ui.BaseDialogFragment, androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onResume() {
        /*
            r3 = this;
            super.onResume()
            com.ss.android.ugc.aweme.comment.keyboard.refactor.LandscapeInputPanel r0 = r3.panel
            if (r0 == 0) goto L1b
            com.ss.android.ugc.aweme.common.keyboard.MeasureLinearLayout r0 = r0.getMOutWrapper()
            if (r0 == 0) goto L1b
            com.ss.android.ugc.aweme.common.keyboard.KeyBoardObservable r1 = r0.getKeyBoardObservable()
            if (r1 == 0) goto L1b
            com.ss.android.ugc.aweme.comment.keyboard.refactor.LandscapeInputPanel r0 = r3.panel
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            r1.register(r0)
        L1b:
            X.0Wrl r1 = X.InterfaceC1058160dX9.LLZLLLL
            com.ss.android.ugc.aweme.comment.keyboard.refactor.LandscapeInputPanel r0 = r3.panel
            if (r0 == 0) goto L43
            X.0dTA r0 = r0.getInputContext()
        L25:
            r1.getClass()
            X.0dX9 r2 = X.C840740Wrl.LIZ(r0)
            if (r2 == 0) goto L40
            com.ss.android.ugc.aweme.comment.keyboard.refactor.LandscapeInputPanel r0 = r3.panel
            if (r0 == 0) goto L41
            X.0dTA r0 = r0.getInputContext()
            if (r0 == 0) goto L41
            boolean r1 = r0.i
            r0 = 1
            if (r1 != r0) goto L41
        L3d:
            r2.aH0(r0)
        L40:
            return
        L41:
            r0 = 0
            goto L3d
        L43:
            r0 = 0
            goto L25
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.comment.keyboard.fragment.LandscapeKeyboardFragment.onResume():void");
    }

    public final void setPanel(LandscapeInputPanel landscapeInputPanel) {
        this.panel = landscapeInputPanel;
    }

    @Override // android.content.DialogInterface.OnShowListener
    public void onShow(DialogInterface dialogInterface) {
        LandscapeInputPanel landscapeInputPanel = this.panel;
        if (landscapeInputPanel != null) {
            landscapeInputPanel.onShow();
        }
    }

    @Override // com.ss.android.ugc.aweme.common.ui.BaseDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(1, R.style.__res_0x7f12064c);
    }

    private final void observeGlobalLayoutListener(final View view) {
        ViewTreeObserver viewTreeObserver;
        if (view != null && (viewTreeObserver = view.getViewTreeObserver()) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(viewTreeObserver, new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.0dXo
                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                public final void onGlobalLayout() {
                    C1055040dS7.LIZ(true, 1, Long.valueOf(System.currentTimeMillis()));
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(view.getViewTreeObserver(), this);
                }
            });
        }
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration newConfig) {
        MeasureLinearLayout mOutWrapper;
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        LandscapeInputPanel landscapeInputPanel = this.panel;
        if (landscapeInputPanel != null && (mOutWrapper = landscapeInputPanel.getMOutWrapper()) != null && RomUtils.isVivoRom()) {
            mOutWrapper.b++;
        }
    }

    @Override // com.ss.android.ugc.aweme.common.ui.BaseDialogFragment, androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        Window window;
        super.onActivityCreated(bundle);
        if (bundle != null) {
            try {
                super.dismiss();
            } catch (IllegalStateException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com4.ke.fra.lan12", "oaccr", "java/lang/IllegalStateException", ProfileManager.VERSION);
                super.dismissAllowingStateLoss();
            }
        }
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            window.setLayout(-1, -1);
        }
        Dialog dialog2 = getDialog();
        if (dialog2 != null) {
            dialog2.setOnShowListener(this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x003f  */
    @Override // androidx.fragment.app.DialogFragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public android.app.Dialog onCreateDialog(android.os.Bundle r8) {
        /*
            r7 = this;
            android.app.Dialog r6 = super.onCreateDialog(r8)
            java.lang.String r0 = "onCreateDialog(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r6, r0)
            android.view.Window r5 = r6.getWindow()
            android.os.Bundle r4 = r7.getArguments()
            r3 = 1
            r2 = 0
            if (r4 == 0) goto L3f
            java.lang.String r0 = "showEmojiPanel"
            boolean r0 = r4.getBoolean(r0)
            if (r0 != r3) goto L3d
            r0 = 1
        L1e:
            r1 = 19
            if (r0 != 0) goto L2c
            if (r4 == 0) goto L3f
            java.lang.String r0 = "showFastComment"
            boolean r0 = r4.getBoolean(r0)
            if (r0 != r3) goto L3f
        L2c:
            if (r5 == 0) goto L36
            r5.setSoftInputMode(r1)
            r0 = 80
            r5.setGravity(r0)
        L36:
            r6.setCanceledOnTouchOutside(r2)
            r6.setCancelable(r3)
            return r6
        L3d:
            r0 = 0
            goto L1e
        L3f:
            r1 = 20
            goto L2c
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.comment.keyboard.fragment.LandscapeKeyboardFragment.onCreateDialog(android.os.Bundle):android.app.Dialog");
    }

    @Override // X.InterfaceC1055730dTE
    public void showFragment(String tag, FragmentManager fm) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(fm, "fm");
        super.show(fm, tag);
    }

    @Override // com.ss.android.ugc.aweme.common.ui.BaseDialogFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        LandscapeInputPanel landscapeInputPanel;
        MeasureLinearLayout mOutWrapper;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        LandscapeInputPanel landscapeInputPanel2 = this.panel;
        if (landscapeInputPanel2 != null) {
            landscapeInputPanel2.onViewCreated(view);
        }
        if (DeviceUtils.isOppo() && (landscapeInputPanel = this.panel) != null && (mOutWrapper = landscapeInputPanel.getMOutWrapper()) != null) {
            mOutWrapper.setKeyboardThreshold(150);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0032  */
    @Override // androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public android.view.View onCreateView(android.view.LayoutInflater r5, android.view.ViewGroup r6, android.os.Bundle r7) throws java.lang.Throwable {
        /*
            r4 = this;
            java.lang.String r0 = "inflater"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            r3 = 0
            r2 = 2131559500(0x7f0d044c, float:1.8744346E38)
            if (r6 != 0) goto L32
            com.bytedance.ies.ugc.appcontext.AppMonitor r1 = com.bytedance.ies.ugc.appcontext.AppMonitor.INSTANCE
            android.app.Activity r0 = r1.getCurrentActivity()
            if (r0 == 0) goto L32
            android.app.Activity r0 = r1.getCurrentActivity()
            android.view.LayoutInflater r0 = android.view.LayoutInflater.from(r0)
            android.view.View r2 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(r0, r2, r6, r3)
        L1f:
            r4.observeGlobalLayoutListener(r2)
            if (r2 == 0) goto L31
            r0 = 2131393515(0x7f0a7beb, float:1.8407688E38)
            android.view.View r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r2, r0)
            if (r1 == 0) goto L31
            r0 = 1
            r1.setFitsSystemWindows(r0)
        L31:
            return r2
        L32:
            android.view.View r2 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(r5, r2, r6, r3)
            goto L1f
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.comment.keyboard.fragment.LandscapeKeyboardFragment.onCreateView(android.view.LayoutInflater, android.view.ViewGroup, android.os.Bundle):android.view.View");
    }
}
