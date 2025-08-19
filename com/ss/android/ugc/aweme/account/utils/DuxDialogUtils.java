package com.ss.android.ugc.aweme.account.utils;

import X.AbstractC841160WsR;
import X.C0VEN;
import X.C675920QWl;
import X.C806930VeK;
import Y.ACListenerS16S0200000_2;
import Y.ACListenerS40S0100000_2;
import Y.ADListenerS707S0100000_19;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.text.Spannable;
import android.text.method.LinkMovementMethod;
import android.util.TypedValue;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.GlobalProxyLancet;
import com.bytedance.dux.button.DuxButton;
import com.bytedance.dux.panel.DuxBasicPanel;
import com.bytedance.dux.panel.header.BasicPanelDefaultHeader;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.business.ui.DuxAccountActionButton;
import com.ss.android.ugc.aweme.base.ui.MaxHeightScrollView;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS277S0300000_2;
import kotlin.jvm.internal.ALambdaS531S0200000_6;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes13.dex */
public final class DuxDialogUtils {
    public static void LIZ(Context context, String bodyContent, FrameLayout parent) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(bodyContent, "bodyContent");
        MaxHeightScrollView maxHeightScrollView = new MaxHeightScrollView(context, null, 6);
        maxHeightScrollView.setVerticalScrollBarEnabled(true);
        maxHeightScrollView.setMaxHeight(UnitUtils.dp2px(284.0d));
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
        TextView textView = new TextView(context);
        textView.setTextSize(14.0f);
        textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.TextReverse2));
        textView.setGravity(17);
        textView.setText(bodyContent);
        maxHeightScrollView.addView(textView, layoutParams);
        parent.addView(maxHeightScrollView, new FrameLayout.LayoutParams(-1, -2));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v16, types: [T, androidx.fragment.app.DialogFragment, com.bytedance.dux.panel.DuxBasicPanel] */
    public static DuxBasicPanel LIZIZ(final Context context, final C806930VeK dialogConfig, String dialogTag) throws Resources.NotFoundException {
        FragmentManager supportFragmentManager;
        AbstractC841160WsR abstractC841160WsR;
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2;
        DuxButton duxButton;
        int iIntValue;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dialogConfig, "dialogConfig");
        Intrinsics.checkNotNullParameter(dialogTag, "dialogTag");
        FragmentActivity fragmentActivityAsFragmentActivity = IMExtensionsKt.asFragmentActivity(context);
        if (fragmentActivityAsFragmentActivity == null || (supportFragmentManager = fragmentActivityAsFragmentActivity.getSupportFragmentManager()) == null) {
            return null;
        }
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        DuxBasicPanel.Builder builder = new DuxBasicPanel.Builder(0, false, false, null, null, false, false, false, null, false, null, null, false, false, null, false, false, null, false, 524287, null);
        builder.LJIILL = true;
        builder.allowHeaderFloating(true);
        ADListenerS707S0100000_19 aDListenerS707S0100000_19 = new ADListenerS707S0100000_19(dialogConfig, 10);
        builder.getClass();
        builder.LJIIJJI = aDListenerS707S0100000_19;
        builder.onCancelListener(new DialogInterface.OnCancelListener() { // from class: X.0VUs
            @Override // android.content.DialogInterface.OnCancelListener
            public final void onCancel(DialogInterface dialogInterface) {
                Function0<Unit> function0 = dialogConfig.LJIIJJI;
                if (function0 != null) {
                    function0.invoke();
                }
            }
        });
        if (dialogConfig.LJIILIIL) {
            BasicPanelDefaultHeader basicPanelDefaultHeader = basicPanelDefaultHeader;
            BasicPanelDefaultHeader basicPanelDefaultHeader2 = new BasicPanelDefaultHeader(context, null, null, false, false, 30, null);
            BasicPanelDefaultHeader.setTitle$default(basicPanelDefaultHeader2, "", null, null, 6, null);
            basicPanelDefaultHeader.setOnCloseClickListener(new ACListenerS16S0200000_2(dialogConfig, objectRef, 287));
            abstractC841160WsR = basicPanelDefaultHeader;
        } else {
            abstractC841160WsR = new AbstractC841160WsR(context) { // from class: X.04uC
                @Override // com.bytedance.dux.panel.header.BasicPanelHeader
                public final View LIZLLL() {
                    FrameLayout frameLayout = new FrameLayout(this.LIZ);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, new FrameLayout.LayoutParams(-1, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 0, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))));
                    return frameLayout;
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(context, false, 6, 0);
                    Intrinsics.checkNotNullParameter(context, "context");
                }
            };
        }
        Function0<Unit> function0 = dialogConfig.LJ;
        Function0<Unit> function02 = dialogConfig.LJII;
        builder.header(abstractC841160WsR);
        int i = dialogConfig.LIZLLL;
        String str = dialogConfig.LIZJ;
        ALambdaS277S0300000_2 aLambdaS277S0300000_2 = new ALambdaS277S0300000_2(dialogConfig, (C806930VeK) objectRef, (Ref.ObjectRef<DuxBasicPanel>) function0, (Function0<Unit>) 1);
        dialogConfig.LIZJ = str;
        dialogConfig.LIZLLL = i;
        dialogConfig.LJ = aLambdaS277S0300000_2;
        String str2 = dialogConfig.LJFF;
        Integer num = dialogConfig.LJI;
        ALambdaS531S0200000_6 aLambdaS531S0200000_6 = new ALambdaS531S0200000_6(objectRef, (Ref.ObjectRef<DuxBasicPanel>) function02, (Function0<Unit>) 58);
        dialogConfig.LJFF = str2;
        dialogConfig.LJI = num;
        dialogConfig.LJII = aLambdaS531S0200000_6;
        C675920QWl c675920QWl = new C675920QWl(context, null, 0);
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c675920QWl, R.id.title);
        String str3 = "";
        if (textView != null) {
            String str4 = dialogConfig.LIZ;
            if (str4 == null) {
                str4 = "";
            }
            textView.setText(str4);
        }
        TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c675920QWl, R.id.desc);
        if (textView2 != null) {
            CharSequence charSequence = dialogConfig.LIZIZ;
            if (charSequence == null) {
                charSequence = "";
            }
            textView2.setText(charSequence);
            if (dialogConfig.LIZIZ instanceof Spannable) {
                textView2.setMovementMethod(LinkMovementMethod.getInstance());
                textView2.setHighlightColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(c675920QWl.getContext(), android.R.color.transparent));
            }
            Integer num2 = dialogConfig.LJIILL;
            if (num2 != null) {
                iIntValue = num2.intValue();
            } else {
                iIntValue = 8388611;
            }
            textView2.setGravity(iIntValue);
        }
        DuxAccountActionButton duxAccountActionButton = (DuxAccountActionButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c675920QWl, R.id.button);
        if (duxAccountActionButton != null) {
            String str5 = dialogConfig.LIZJ;
            if (str5 != null) {
                str3 = str5;
            }
            duxAccountActionButton.setText(str3);
            Function0<Unit> function03 = dialogConfig.LJ;
            if (function03 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxAccountActionButton, new ACListenerS40S0100000_2(function03, 1339));
            }
            int i2 = dialogConfig.LIZLLL;
            C0VEN c0ven = C0VEN.LIZIZ;
            Context context2 = duxAccountActionButton.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            if (!c0ven.LJIIIZ(context2).LIZJ && (duxButton = duxAccountActionButton.k) != null) {
                duxButton.LIZ(i2);
            }
            c675920QWl.a = duxAccountActionButton;
        }
        DuxTextView duxTextView = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c675920QWl, R.id.b9c);
        if (duxTextView != null) {
            if (IMExtensionsKt.isNonNullOrEmpty(dialogConfig.LJFF)) {
                ViewExtensionsKt.LJIIIIZZ(duxTextView);
                duxTextView.setText(dialogConfig.LJFF);
                Integer num3 = dialogConfig.LJI;
                if (num3 != null) {
                    iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = num3.intValue();
                } else {
                    iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(c675920QWl.getContext(), R.color.__res_0x7f0601f4);
                }
                duxTextView.setTextColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
                Function0<Unit> function04 = dialogConfig.LJII;
                if (function04 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView, new ACListenerS40S0100000_2(function04, 1340));
                }
            }
            c675920QWl.b = duxTextView;
        }
        Function1<? super C675920QWl, Unit> function1 = dialogConfig.LJIILLIIL;
        if (function1 != null) {
            function1.invoke(c675920QWl);
        }
        builder.content(c675920QWl);
        builder.LJJIIZ = new ACListenerS16S0200000_2(dialogConfig, objectRef, 286);
        ?? Build = builder.build();
        objectRef.element = Build;
        Build.show(supportFragmentManager, dialogTag);
        return (DuxBasicPanel) objectRef.element;
    }
}
