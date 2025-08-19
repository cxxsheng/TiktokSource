package com.bytedance.android.shopping.verify;

import X.C0DRL;
import X.C0E3N;
import X.C15WX;
import X.C15WY;
import X.C20574615Wb;
import android.app.Dialog;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.text.SpannableString;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.CheckBox;
import android.widget.TextView;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentManager;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.abtest.ECSettingKeys;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.bytedance.android.ec.core.utils.ResourceHelper;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.R;
import io.reactivex.disposables.CompositeDisposable;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS873S0100000_42;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes38.dex */
public final class LawHintDialogFragment extends DialogFragment implements SceneInterface {
    public static final C20574615Wb Companion = new Object() { // from class: X.15Wb
    };
    public Function2<? super Boolean, ? super Boolean, Unit> callback;
    public CompositeDisposable compositeDisposable;
    public boolean confirmResult;
    public TextView lawHintAgreeDesc;
    public CheckBox lawHintCheckBox;
    public TextView lawHintConfirm;
    public TextView lawHintDesc;
    public TextView lawHintLater;
    public TextView lawHintTitle;
    public long promotionSource;
    public View rootView;
    public boolean urlSpanClicked;

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/bytedance/android/shopping/verify/LawHintDialogFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "LawHintDialogFragment";
    }

    public final Function2<Boolean, Boolean, Unit> getCallback() {
        return this.callback;
    }

    public final CompositeDisposable getCompositeDisposable() {
        return this.compositeDisposable;
    }

    public final long getPromotionSource() {
        return this.promotionSource;
    }

    private final C15WX getLawConfigs() {
        try {
            return (C15WX) new Gson().fromJson(ECSettingKeys.getLAW_HINT_DIALOG_DESC(), C15WX.class);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.sh.set.v2.com133", "gnesho9des1", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() throws NoSuchMethodException, SecurityException {
        Function2<? super Boolean, ? super Boolean, Unit> function2;
        super.onPause();
        if (!this.urlSpanClicked && (function2 = this.callback) != null) {
            function2.invoke(Boolean.valueOf(this.confirmResult), Boolean.FALSE);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() throws NoSuchMethodException, Resources.NotFoundException, SecurityException {
        Window window;
        super.onResume();
        this.urlSpanClicked = false;
        bindLawHintContent();
        logShowCommerceToastEvent("show");
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.gravity = 17;
            attributes.width = (int) UIUtils.dip2Px(getContext(), 280.0f);
            attributes.height = -2;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window).setPadding(0, 0, 0, 0);
            window.setAttributes(attributes);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0069  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void bindLawHintContent() throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 309
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.verify.LawHintDialogFragment.bindLawHintContent():void");
    }

    public final void setCallback(Function2<? super Boolean, ? super Boolean, Unit> function2) {
        this.callback = function2;
    }

    public final void setCompositeDisposable(CompositeDisposable compositeDisposable) {
        this.compositeDisposable = compositeDisposable;
    }

    public final void setPromotionSource(long j) {
        this.promotionSource = j;
    }

    public final void logShowCommerceToastEvent(String str) {
        int i;
        C0DRL c0drl = new C0DRL();
        c0drl.a = str;
        if (this.promotionSource == 10) {
            i = 1;
        } else {
            i = 0;
        }
        c0drl.b = i;
        c0drl.post(null, null);
    }

    @Override // androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        Intrinsics.checkNotNullExpressionValue(dialogOnCreateDialog, "onCreateDialog(...)");
        Window window = dialogOnCreateDialog.getWindow();
        if (window != null) {
            window.requestFeature(1);
        }
        dialogOnCreateDialog.setCanceledOnTouchOutside(false);
        return dialogOnCreateDialog;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x000d A[PHI: r4
      0x000d: PHI (r4v2 java.lang.String) = (r4v0 java.lang.String), (r4v5 java.lang.String) binds: [B:7:0x000b, B:5:0x0008] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.lang.String getNormalDesc(X.C15WX r7) {
        /*
            r6 = this;
            java.lang.String r5 = ""
            if (r7 == 0) goto La
            java.lang.String r4 = r7.LIZ()
            if (r4 != 0) goto Ld
        La:
            r4 = r5
            if (r7 == 0) goto L32
        Ld:
            java.util.List r0 = r7.LJ()
            if (r0 == 0) goto L32
            java.util.Iterator r3 = r0.iterator()
        L17:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L32
            java.lang.Object r0 = r3.next()
            X.15WY r0 = (X.C15WY) r0
            java.lang.String r2 = r0.LIZIZ()
            if (r2 != 0) goto L2a
            r2 = r5
        L2a:
            r1 = 0
            java.lang.String r0 = "%laws_placeholder"
            java.lang.String r4 = kotlin.text.StringsKt.replaceFirst(r4, r0, r2, r1)
            goto L17
        L32:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.verify.LawHintDialogFragment.getNormalDesc(X.15WX):java.lang.String");
    }

    @Override // androidx.fragment.app.DialogFragment
    public void show(FragmentManager manager, String str) {
        Intrinsics.checkNotNullParameter(manager, "manager");
        try {
            super.show(manager, str);
        } catch (IllegalStateException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.sh.ver.law", "s", "java/lang/IllegalStateException", ProfileManager.VERSION);
            ECExceptionMonitor.ensureNotReachHere("LawHintDialogFragment show exception");
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        this.lawHintTitle = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.n_a);
        this.lawHintDesc = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.n___res_0x7f0a5f52);
        this.lawHintCheckBox = (CheckBox) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.n_9_res_0x7f0a5f50);
        this.lawHintAgreeDesc = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.n_8_res_0x7f0a5f4f);
        this.lawHintConfirm = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.n___res_0x7f0a5f51);
        this.lawHintLater = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.n___res_0x7f0a5f54);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate;
        Window window;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            window.setBackgroundDrawable(new ColorDrawable(0));
        }
        Context context = getContext();
        if (context != null) {
            viewInflate = PluginResourcesKt.inflate(context, R.layout.__res_0x7f0d0d90, viewGroup, false);
        } else {
            viewInflate = null;
        }
        this.rootView = viewInflate;
        return viewInflate;
    }

    private final void setClickableSpan(Context context, SpannableString spannableString, C15WY c15wy) {
        String strLIZIZ;
        final String strLIZ;
        if (c15wy == null || (strLIZIZ = c15wy.LIZIZ()) == null || (strLIZ = c15wy.LIZ()) == null) {
            return;
        }
        try {
            final int color = ResourceHelper.Companion.getColor(context, R.color.__res_0x7f0608a3);
            final ALambdaS873S0100000_42 aLambdaS873S0100000_42 = new ALambdaS873S0100000_42(this, 71);
            C0E3N c0e3n = new C0E3N(color, strLIZ, aLambdaS873S0100000_42) { // from class: X.0E3O
                public final Function0<Unit> c;

                @Override // X.C0E3N, android.text.style.ClickableSpan
                public final void onClick(View widget) {
                    Intrinsics.checkNotNullParameter(widget, "widget");
                    this.c.invoke();
                    super.onClick(widget);
                }

                {
                    Intrinsics.checkNotNullParameter(strLIZ, "mUrl");
                    Intrinsics.checkNotNullParameter(aLambdaS873S0100000_42, "spanClickListener");
                    this.c = aLambdaS873S0100000_42;
                }
            };
            int iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) spannableString, strLIZIZ, 0, false, 6, (Object) null);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, c0e3n, iIndexOf$default, strLIZIZ.length() + iIndexOf$default, 34);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.sh.ver.law", "secli10spa", "java/lang/Exception", ProfileManager.VERSION);
            ECExceptionMonitor.ensureNotReachHere(e);
        }
    }
}
