package com.bytedance.android.ug.legacy.bargain;

import X.C1109040erD;
import X.C1109050erE;
import X.C1261570ipE;
import X.C818860VxZ;
import X.InterfaceC1109080erH;
import X.InterfaceC1109120erL;
import X.InterfaceC1361705Em;
import android.app.Dialog;
import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.method.LinkMovementMethod;
import android.view.MotionEvent;
import android.view.View;
import android.view.Window;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxH;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS414S0000000_1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.Delegates;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes19.dex */
public final class BargainStartupShowDialog {
    public static final /* synthetic */ KProperty<Object>[] LJJIII;
    public final Context LIZ;
    public final InnerDialog LIZIZ;
    public final C1109050erE LIZJ;
    public final ReadWriteProperty LIZLLL;
    public final ReadWriteProperty LJ;
    public final ReadWriteProperty LJFF;
    public final ReadWriteProperty LJI;
    public final ReadWriteProperty LJII;
    public final ReadWriteProperty LJIIIIZZ;
    public final ReadWriteProperty LJIIIZ;
    public final ReadWriteProperty LJIIJ;
    public final ReadWriteProperty LJIIJJI;
    public final String LJIIL;
    public final int LJIILIIL;
    public final String LJIILJJIL;
    public final int LJIILL;
    public final String LJIILLIIL;
    public final int LJIIZILJ;
    public final String LJIJ;
    public final int LJIJI;
    public final int LJIJJ;
    public final InterfaceC1361705Em LJIJJLI;
    public final InterfaceC1109080erH LJIL;
    public final int LJJ;
    public final String LJJI;
    public final InterfaceC1109120erL LJJIFFI;
    public final Function2<View, MotionEvent, Boolean> LJJII;

    public final View LIZIZ() {
        return (View) this.LIZLLL.getValue(this, LJJIII[0]);
    }

    public final TextView LIZJ() {
        return (TextView) this.LJIIIIZZ.getValue(this, LJJIII[5]);
    }

    public final TextView LIZLLL() {
        return (TextView) this.LJII.getValue(this, LJJIII[4]);
    }

    public final class InnerDialog extends Dialog {
        public final /* synthetic */ BargainStartupShowDialog this$0;

        public void com_bytedance_android_ug_legacy_bargain_BargainStartupShowDialog$InnerDialog__hide$___twin___() {
            super.hide();
        }

        public void com_bytedance_android_ug_legacy_bargain_BargainStartupShowDialog$InnerDialog__onStart$___twin___() {
            INVOKESPECIAL_com_bytedance_android_ug_legacy_bargain_BargainStartupShowDialog$InnerDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
        }

        public void com_bytedance_android_ug_legacy_bargain_BargainStartupShowDialog$InnerDialog__onStop$___twin___() {
            super.onStop();
        }

        @Override // android.app.Dialog
        public void hide() {
            com_bytedance_android_ug_legacy_bargain_BargainStartupShowDialog$InnerDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
        }

        @Override // android.app.Dialog
        public void onStart() {
            com_bytedance_android_ug_legacy_bargain_BargainStartupShowDialog$InnerDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
        }

        @Override // android.app.Dialog
        public void onStop() {
            com_bytedance_android_ug_legacy_bargain_BargainStartupShowDialog$InnerDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
        }

        private final void setTranslucentStatus() {
            Window window = getWindow();
            if (window != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window), OpenOptimizeTakePhotoMaxH.OPTION_H);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, Integer.MIN_VALUE);
                window.setType(1000);
                window.setStatusBarColor(0);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setNavigationBarColor(window, 0);
            }
        }

        public static void INVOKESPECIAL_com_bytedance_android_ug_legacy_bargain_BargainStartupShowDialog$InnerDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog) {
            if (EnableUIActionAddFeMsgSetting.enable) {
                UIActionUtil.INSTANCE.callStartDialog(dialog);
            }
            super.onStart();
        }

        public static void com_bytedance_android_ug_legacy_bargain_BargainStartupShowDialog$InnerDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(InnerDialog innerDialog) {
            if (C1261570ipE.LIZIZ()) {
                C818860VxZ.LIZ.LIZ(innerDialog, false);
            }
            innerDialog.com_bytedance_android_ug_legacy_bargain_BargainStartupShowDialog$InnerDialog__hide$___twin___();
        }

        public static void com_bytedance_android_ug_legacy_bargain_BargainStartupShowDialog$InnerDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(InnerDialog innerDialog) {
            if (C1261570ipE.LIZIZ()) {
                C818860VxZ.LIZ.LIZ(innerDialog, true);
            }
            innerDialog.com_bytedance_android_ug_legacy_bargain_BargainStartupShowDialog$InnerDialog__onStart$___twin___();
        }

        public static void com_bytedance_android_ug_legacy_bargain_BargainStartupShowDialog$InnerDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(InnerDialog innerDialog) {
            if (C1261570ipE.LIZIZ()) {
                C818860VxZ.LIZ.LIZ(innerDialog, false);
            }
            innerDialog.com_bytedance_android_ug_legacy_bargain_BargainStartupShowDialog$InnerDialog__onStop$___twin___();
        }

        /* JADX WARN: Removed duplicated region for block: B:29:0x029e  */
        @Override // android.app.Dialog
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void onCreate(android.os.Bundle r12) {
            /*
                Method dump skipped, instructions count: 688
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ug.legacy.bargain.BargainStartupShowDialog.InnerDialog.onCreate(android.os.Bundle):void");
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public InnerDialog(BargainStartupShowDialog bargainStartupShowDialog, Context context) {
            super(context, R.style.__res_0x7f120676);
            Intrinsics.checkNotNullParameter(context, "context");
            this.this$0 = bargainStartupShowDialog;
        }
    }

    static {
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(BargainStartupShowDialog.class, "contentView", "getContentView()Landroid/view/View;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl);
        MutablePropertyReference1Impl mutablePropertyReference1Impl2 = new MutablePropertyReference1Impl(BargainStartupShowDialog.class, "rlMask", "getRlMask()Landroid/widget/FrameLayout;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl2);
        MutablePropertyReference1Impl mutablePropertyReference1Impl3 = new MutablePropertyReference1Impl(BargainStartupShowDialog.class, "ivBackground", "getIvBackground()Landroid/widget/RelativeLayout;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl3);
        MutablePropertyReference1Impl mutablePropertyReference1Impl4 = new MutablePropertyReference1Impl(BargainStartupShowDialog.class, "ivClose", "getIvClose()Landroid/widget/ImageView;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl4);
        MutablePropertyReference1Impl mutablePropertyReference1Impl5 = new MutablePropertyReference1Impl(BargainStartupShowDialog.class, "tvTitle", "getTvTitle()Landroid/widget/TextView;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl5);
        MutablePropertyReference1Impl mutablePropertyReference1Impl6 = new MutablePropertyReference1Impl(BargainStartupShowDialog.class, "tvSubTitle", "getTvSubTitle()Landroid/widget/TextView;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl6);
        MutablePropertyReference1Impl mutablePropertyReference1Impl7 = new MutablePropertyReference1Impl(BargainStartupShowDialog.class, "rlMajorLayout", "getRlMajorLayout()Landroid/widget/RelativeLayout;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl7);
        MutablePropertyReference1Impl mutablePropertyReference1Impl8 = new MutablePropertyReference1Impl(BargainStartupShowDialog.class, "tvMajorButton", "getTvMajorButton()Landroid/widget/TextView;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl8);
        MutablePropertyReference1Impl mutablePropertyReference1Impl9 = new MutablePropertyReference1Impl(BargainStartupShowDialog.class, "ivCommodity", "getIvCommodity()Lcom/ss/android/ugc/aweme/base/ui/RemoteImageView;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl9);
        LJJIII = new KProperty[]{mutablePropertyReference1Impl, mutablePropertyReference1Impl2, mutablePropertyReference1Impl3, mutablePropertyReference1Impl4, mutablePropertyReference1Impl5, mutablePropertyReference1Impl6, mutablePropertyReference1Impl7, mutablePropertyReference1Impl8, mutablePropertyReference1Impl9};
    }

    public BargainStartupShowDialog(C1109040erD c1109040erD) {
        Delegates delegates = Delegates.INSTANCE;
        this.LIZLLL = delegates.notNull();
        this.LJ = delegates.notNull();
        this.LJFF = delegates.notNull();
        this.LJI = delegates.notNull();
        this.LJII = delegates.notNull();
        this.LJIIIIZZ = delegates.notNull();
        this.LJIIIZ = delegates.notNull();
        this.LJIIJ = delegates.notNull();
        this.LJIIJJI = delegates.notNull();
        this.LJJII = AFLambdaS414S0000000_1.get$arr$(4);
        this.LIZJ = c1109040erD.LIZIZ;
        Context context = c1109040erD.LIZ;
        this.LIZ = context;
        this.LJIIL = c1109040erD.LIZLLL;
        this.LJIILIIL = c1109040erD.LJ;
        this.LJIILJJIL = c1109040erD.LJI;
        this.LJIILL = c1109040erD.LJFF;
        this.LJIILLIIL = c1109040erD.LJIIIIZZ;
        this.LJIIZILJ = c1109040erD.LJII;
        this.LJIJ = c1109040erD.LJIIIZ;
        this.LJIJI = c1109040erD.LJIIJ;
        this.LJIJJ = c1109040erD.LJIIL;
        this.LJIJJLI = c1109040erD.LJIILIIL;
        this.LJIL = c1109040erD.LJIILLIIL;
        this.LJJI = c1109040erD.LIZJ;
        this.LJJ = c1109040erD.LJIIJJI;
        this.LJJIFFI = c1109040erD.LJIIZILJ;
        InnerDialog innerDialog = new InnerDialog(this, context);
        this.LIZIZ = innerDialog;
        Intrinsics.checkNotNull(innerDialog);
        innerDialog.setOnCancelListener(c1109040erD.LJIILJJIL);
        Intrinsics.checkNotNull(innerDialog);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener(innerDialog, c1109040erD.LJIILL);
    }

    public static void LIZ(TextView textView, CharSequence charSequence) {
        CharSequence charSequenceSubSequence;
        int lineCount = textView.getLayout().getLineCount();
        if (lineCount > 1) {
            String str = (String) charSequence;
            charSequenceSubSequence = str.subSequence(0, str.length() / lineCount);
            textView.setText(charSequenceSubSequence);
        } else {
            charSequenceSubSequence = charSequence;
        }
        String str2 = "...";
        if (lineCount >= 1) {
            String string = charSequence.toString();
            int length = string.length();
            int i = 0;
            while (i <= length) {
                int i2 = ((length - i) / 2) + i;
                StringBuilder sb = StringBuilderCache.get();
                sb.append((Object) string.subSequence(0, i2));
                sb.append("...");
                textView.setText(StringBuilderCache.release(sb));
                int lineCount2 = textView.getLayout().getLineCount();
                if (lineCount2 < 1) {
                    i = i2 + 1;
                } else if (lineCount2 > 1) {
                    length = i2 - 1;
                } else {
                    i = i2 + 1;
                    if (i <= string.length()) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append((Object) string.subSequence(0, i));
                        sb2.append("...");
                        textView.setText(StringBuilderCache.release(sb2));
                        if (textView.getLayout().getLineCount() <= 1) {
                        }
                    }
                    if (i2 > 0) {
                        charSequenceSubSequence = ((String) charSequence).subSequence(0, i2);
                    }
                }
            }
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequenceSubSequence);
        if (Intrinsics.areEqual(charSequence, charSequenceSubSequence)) {
            str2 = "";
        }
        spannableStringBuilder.append((CharSequence) str2);
        textView.setText(spannableStringBuilder);
        textView.setMovementMethod(LinkMovementMethod.getInstance());
    }
}
