package com.ss.android.ugc.aweme.comment.ui;

import X.C1036370cy0;
import X.C1044620dBJ;
import X.C1052020dNF;
import X.C1054680dRX;
import X.C1055130dSG;
import X.C1055450dSm;
import X.C1055590dT0;
import X.C1055690dTA;
import X.C1056400dUJ;
import X.C1061010dbk;
import X.C1061020dbl;
import X.C1061260dc9;
import X.C1061280dcB;
import X.C10W6;
import X.C241100pi;
import X.InterfaceC1036410cy4;
import X.InterfaceC1049550dJG;
import Y.ACListenerS74S1100000_24;
import android.content.Context;
import android.content.DialogInterface;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.view.View;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.dialog.alert.ButtonStyleController;
import com.bytedance.dux.dialog.alert.DuxAlertDialog;
import com.bytedance.dux.dialog.alert.DuxAlertDialogBuilder;
import com.bytedance.dux.dialog.alert.StyleController;
import com.bytedance.dux.dialog.base.AbstractDialog;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.comment.experiment.CommentLivePhotoPublishExp;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.comment.ui.CommentDuxComponent;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.keyboard.KeyboardFragment;
import com.ss.android.ugc.aweme.keyboard.KeyboardFragmentPanel;
import com.ss.android.ugc.aweme.keyboard.KeyboardTag;
import com.ss.android.ugc.aweme.profile.model.User;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS417S0000000_4;
import kotlin.jvm.internal.ALambdaS164S0110000_20;
import kotlin.jvm.internal.ALambdaS187S1200000_24;
import kotlin.jvm.internal.ALambdaS71S2100000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class CommentDuxComponent {
    public static final CommentDuxComponent LIZ = new CommentDuxComponent();
    public static final String LIZIZ;

    static {
        String commentInputGuide;
        User userLIZJ = C10W6.LIZJ();
        if (userLIZJ == null || (commentInputGuide = userLIZJ.getCommentInputGuide()) == null) {
            commentInputGuide = "";
        }
        LIZIZ = commentInputGuide;
    }

    public static void LIZJ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("超过");
        sb.append(CommentLivePhotoPublishExp.LIZ() / 1000);
        sb.append("秒的动图不支持编辑");
        String strRelease = StringBuilderCache.release(sb);
        DuxAlertDialogBuilder duxAlertDialogBuilder = new DuxAlertDialogBuilder(context);
        duxAlertDialogBuilder.message(strRelease);
        String string = context.getString(R.string.__res_0x7f1109bf);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        duxAlertDialogBuilder.negativeButton(string, AFLambdaS417S0000000_4.get$arr$(47));
        String string2 = context.getString(R.string.__res_0x7f110a6d);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        duxAlertDialogBuilder.positiveButton(string2, AFLambdaS417S0000000_4.get$arr$(48));
        duxAlertDialogBuilder.onCancel(new DialogInterface.OnCancelListener() { // from class: X.0dTG
            @Override // android.content.DialogInterface.OnCancelListener
            public final void onCancel(DialogInterface dialogInterface) {
            }
        });
        duxAlertDialogBuilder.cancelable(true);
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(duxAlertDialogBuilder.build());
    }

    public static AbstractDialog LIZ(final C1055690dTA inputContext, final Function0 onPositiveListener) {
        Intrinsics.checkNotNullParameter(inputContext, "inputContext");
        Intrinsics.checkNotNullParameter(onPositiveListener, "onPositiveListener");
        final boolean zLJII = inputContext.LJII();
        inputContext.LJIIL(true);
        DuxAlertDialogBuilder duxAlertDialogBuilder = new DuxAlertDialogBuilder(inputContext.b);
        duxAlertDialogBuilder.message(C241100pi.LIZ);
        String string = inputContext.b.getString(R.string.__res_0x7f1109bf);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        duxAlertDialogBuilder.negativeButton(string, new ALambdaS164S0110000_20(inputContext, zLJII, 1));
        String string2 = inputContext.b.getString(R.string.__res_0x7f110a6d);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        duxAlertDialogBuilder.positiveButton(string2, new Function2<DialogInterface, Integer, Unit>() { // from class: com.ss.android.ugc.aweme.comment.ui.CommentDuxComponent$clearImageWhenEditDialog$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(DialogInterface dialogInterface, Integer num) {
                DialogInterface dialog = dialogInterface;
                num.intValue();
                Intrinsics.checkNotNullParameter(dialog, "dialog");
                onPositiveListener.invoke();
                CommentDuxComponent commentDuxComponent = CommentDuxComponent.LIZ;
                C1055690dTA c1055690dTA = inputContext;
                boolean z = zLJII;
                commentDuxComponent.getClass();
                CommentDuxComponent.LJI(c1055690dTA, z, "confirm");
                return Unit.INSTANCE;
            }
        });
        duxAlertDialogBuilder.onCancel(new DialogInterface.OnCancelListener() { // from class: X.0X5x
            @Override // android.content.DialogInterface.OnCancelListener
            public final void onCancel(DialogInterface dialogInterface) {
                CommentDuxComponent commentDuxComponent = CommentDuxComponent.LIZ;
                C1055690dTA c1055690dTA = inputContext;
                boolean z = zLJII;
                commentDuxComponent.getClass();
                CommentDuxComponent.LJI(c1055690dTA, z, "blank");
            }
        });
        duxAlertDialogBuilder.cancelable(true);
        return duxAlertDialogBuilder.build();
    }

    public static void LIZLLL(final C1055130dSG managerContext, Function0 onPositiveListener) {
        final boolean zBooleanValue;
        Fragment fragmentFindFragmentByTag;
        final KeyboardFragment keyboardFragment;
        final boolean z;
        KeyboardFragmentPanel keyboardFragmentPanel;
        FragmentActivity fragmentActivity;
        FragmentManager supportFragmentManager;
        Intrinsics.checkNotNullParameter(managerContext, "managerContext");
        Intrinsics.checkNotNullParameter(onPositiveListener, "onPositiveListener");
        Boolean bool = managerContext.s;
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = false;
        }
        managerContext.s = Boolean.TRUE;
        Context context = managerContext.getContext();
        if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null && (supportFragmentManager = fragmentActivity.getSupportFragmentManager()) != null) {
            fragmentFindFragmentByTag = supportFragmentManager.findFragmentByTag(KeyboardTag.COMMENT.toString());
        } else {
            fragmentFindFragmentByTag = null;
        }
        if (fragmentFindFragmentByTag instanceof KeyboardFragment) {
            keyboardFragment = (KeyboardFragment) fragmentFindFragmentByTag;
            if (keyboardFragment != null && (keyboardFragmentPanel = keyboardFragment.k) != null && keyboardFragmentPanel.isFragmentShowing()) {
                z = true;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("超过");
            sb.append(CommentLivePhotoPublishExp.LIZ() / 1000);
            sb.append("秒的动图目前仅支持发布为静态图片，确认继续发布吗？");
            final String strRelease = StringBuilderCache.release(sb);
            DuxAlertDialogBuilder duxAlertDialogBuilder = new DuxAlertDialogBuilder(managerContext.getContext());
            duxAlertDialogBuilder.message(strRelease);
            String string = managerContext.getContext().getString(R.string.__res_0x7f1109bf);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            duxAlertDialogBuilder.negativeButton(string, new Function2<DialogInterface, Integer, Unit>() { // from class: com.ss.android.ugc.aweme.comment.ui.CommentDuxComponent$showLivePhotoLimitDialog$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(DialogInterface dialogInterface, Integer num) {
                    DialogInterface dialog = dialogInterface;
                    num.intValue();
                    Intrinsics.checkNotNullParameter(dialog, "dialog");
                    CommentDuxComponent commentDuxComponent = CommentDuxComponent.LIZ;
                    C1055130dSG c1055130dSG = managerContext;
                    boolean z2 = zBooleanValue;
                    KeyboardFragment keyboardFragment2 = keyboardFragment;
                    boolean z3 = z;
                    commentDuxComponent.getClass();
                    CommentDuxComponent.LIZIZ(c1055130dSG, z2, keyboardFragment2, z3);
                    CommentDuxComponent.LJ(managerContext, strRelease, "cancel");
                    return Unit.INSTANCE;
                }
            });
            String string2 = managerContext.getContext().getString(R.string.__res_0x7f110a6d);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            duxAlertDialogBuilder.positiveButton(string2, new ALambdaS187S1200000_24(onPositiveListener, (Function0<Unit>) managerContext, (C1055130dSG) strRelease, (String) 0));
            duxAlertDialogBuilder.onCancel(new DialogInterface.OnCancelListener() { // from class: X.0dSs
                @Override // android.content.DialogInterface.OnCancelListener
                public final void onCancel(DialogInterface dialogInterface) {
                    CommentDuxComponent commentDuxComponent = CommentDuxComponent.LIZ;
                    C1055130dSG c1055130dSG = managerContext;
                    boolean z2 = zBooleanValue;
                    KeyboardFragment keyboardFragment2 = keyboardFragment;
                    boolean z3 = z;
                    commentDuxComponent.getClass();
                    CommentDuxComponent.LIZIZ(c1055130dSG, z2, keyboardFragment2, z3);
                    CommentDuxComponent.LJ(managerContext, strRelease, "close");
                }
            });
            duxAlertDialogBuilder.cancelable(true);
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(duxAlertDialogBuilder.build());
            LJ(managerContext, strRelease, "show");
        }
        keyboardFragment = null;
        z = false;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("超过");
        sb2.append(CommentLivePhotoPublishExp.LIZ() / 1000);
        sb2.append("秒的动图目前仅支持发布为静态图片，确认继续发布吗？");
        final String strRelease2 = StringBuilderCache.release(sb2);
        DuxAlertDialogBuilder duxAlertDialogBuilder2 = new DuxAlertDialogBuilder(managerContext.getContext());
        duxAlertDialogBuilder2.message(strRelease2);
        String string3 = managerContext.getContext().getString(R.string.__res_0x7f1109bf);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        duxAlertDialogBuilder2.negativeButton(string3, new Function2<DialogInterface, Integer, Unit>() { // from class: com.ss.android.ugc.aweme.comment.ui.CommentDuxComponent$showLivePhotoLimitDialog$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(DialogInterface dialogInterface, Integer num) {
                DialogInterface dialog = dialogInterface;
                num.intValue();
                Intrinsics.checkNotNullParameter(dialog, "dialog");
                CommentDuxComponent commentDuxComponent = CommentDuxComponent.LIZ;
                C1055130dSG c1055130dSG = managerContext;
                boolean z2 = zBooleanValue;
                KeyboardFragment keyboardFragment2 = keyboardFragment;
                boolean z3 = z;
                commentDuxComponent.getClass();
                CommentDuxComponent.LIZIZ(c1055130dSG, z2, keyboardFragment2, z3);
                CommentDuxComponent.LJ(managerContext, strRelease2, "cancel");
                return Unit.INSTANCE;
            }
        });
        String string22 = managerContext.getContext().getString(R.string.__res_0x7f110a6d);
        Intrinsics.checkNotNullExpressionValue(string22, "getString(...)");
        duxAlertDialogBuilder2.positiveButton(string22, new ALambdaS187S1200000_24(onPositiveListener, (Function0<Unit>) managerContext, (C1055130dSG) strRelease2, (String) 0));
        duxAlertDialogBuilder2.onCancel(new DialogInterface.OnCancelListener() { // from class: X.0dSs
            @Override // android.content.DialogInterface.OnCancelListener
            public final void onCancel(DialogInterface dialogInterface) {
                CommentDuxComponent commentDuxComponent = CommentDuxComponent.LIZ;
                C1055130dSG c1055130dSG = managerContext;
                boolean z2 = zBooleanValue;
                KeyboardFragment keyboardFragment2 = keyboardFragment;
                boolean z3 = z;
                commentDuxComponent.getClass();
                CommentDuxComponent.LIZIZ(c1055130dSG, z2, keyboardFragment2, z3);
                CommentDuxComponent.LJ(managerContext, strRelease2, "close");
            }
        });
        duxAlertDialogBuilder2.cancelable(true);
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(duxAlertDialogBuilder2.build());
        LJ(managerContext, strRelease2, "show");
    }

    public static final void LJ(C1055130dSG c1055130dSG, String str, String str2) {
        String strLIZ;
        String eventType = c1055130dSG.getEventType();
        String strLJII = c1055130dSG.LJII();
        CommentRoot<?> commentRootLJIIJJI = c1055130dSG.LJIIJJI();
        if (commentRootLJIIJJI != null) {
            strLIZ = C1052020dNF.LIZ(commentRootLJIIJJI);
        } else {
            strLIZ = null;
        }
        C1054680dRX.LIZ(eventType, strLJII, strLIZ, str2, null, "dialog", "non_native_livephoto_warning", str);
    }

    public static void LJI(C1055690dTA c1055690dTA, boolean z, String action) {
        User author;
        c1055690dTA.LJIIL(z);
        InterfaceC1049550dJG.LLZLLIL.getClass();
        InterfaceC1049550dJG interfaceC1049550dJGLIZ = C1036370cy0.LIZ(c1055690dTA);
        if (interfaceC1049550dJGLIZ != null) {
            interfaceC1049550dJGLIZ.openKeyboard(true, 500L, true);
        }
        Aweme awemeLIZIZ = C1052020dNF.LIZIZ(c1055690dTA.d);
        if (awemeLIZIZ != null) {
            author = awemeLIZIZ.getAuthor();
        } else {
            author = null;
        }
        boolean zLJIL = C10W6.LJIL(author);
        Intrinsics.checkNotNullParameter(action, "action");
        String str = c1055690dTA.q;
        if (str == null) {
            str = "";
        }
        C1061260dc9.LIZIZ(new C1061280dcB(str, c1055690dTA.LJFF(), c1055690dTA.LJ(), zLJIL, action));
    }

    @JvmStatic
    public static final boolean LJFF(Context context, final CommentRoot<?> commentRoot, final String str) {
        User userLIZJ;
        User userLIZIZ;
        if (context == null || commentRoot == null || !C1052020dNF.LJIILJJIL(commentRoot) || (userLIZJ = C10W6.LIZJ()) == null || !userLIZJ.isRiskCommentUser()) {
            return false;
        }
        final C1055450dSm c1055450dSm = C1055590dT0.LIZ;
        C1061010dbk c1061010dbk = new C1061010dbk();
        c1061010dbk.LIZ = "CommentRiskUserKeva";
        c1061010dbk.LIZIZ = true;
        c1061010dbk.LIZ(c1055450dSm.LIZLLL(), c1055450dSm.LIZJ());
        c1061010dbk.LIZ(1, 1);
        C1061020dbl.LIZ(c1061010dbk.LIZIZ());
        if (!C1061020dbl.LJII("CommentRiskUserKeva")) {
            return false;
        }
        C1061020dbl.LIZIZ("CommentRiskUserKeva");
        DuxAlertDialogBuilder duxAlertDialogBuilder = new DuxAlertDialogBuilder(context);
        duxAlertDialogBuilder.title(c1055450dSm.LJII());
        String strLIZ = c1055450dSm.LIZ();
        if (strLIZ == null) {
            strLIZ = "";
        }
        String str2 = null;
        DuxAlertDialogBuilder.positiveButton$default(duxAlertDialogBuilder, strLIZ, new ACListenerS74S1100000_24(commentRoot, str, 1), (ButtonStyleController.TextColorType) null, 4, (Object) null);
        duxAlertDialogBuilder.body(new StyleController() { // from class: com.ss.android.ugc.aweme.comment.ui.CommentDuxComponent$showRiskUserDialog$2
            @Override // com.bytedance.dux.dialog.alert.StyleController
            public final void attachToDialog(DuxAlertDialog dialog) {
                Intrinsics.checkNotNullParameter(dialog, "dialog");
            }

            @Override // com.bytedance.dux.dialog.alert.StyleController
            public final void attachToParent(Context context2, FrameLayout parent) {
                boolean z;
                Intrinsics.checkNotNullParameter(context2, "context");
                Intrinsics.checkNotNullParameter(parent, "parent");
                DuxTextView duxTextView = new DuxTextView(context2, null, 0);
                CommentDuxComponent commentDuxComponent = CommentDuxComponent.LIZ;
                String strLIZIZ = c1055450dSm.LIZIZ();
                Integer numValueOf = Integer.valueOf(c1055450dSm.LJ());
                Integer numValueOf2 = Integer.valueOf(c1055450dSm.LJFF());
                String strLJI = c1055450dSm.LJI();
                ALambdaS71S2100000_24 aLambdaS71S2100000_24 = new ALambdaS71S2100000_24((CommentRoot) commentRoot, (CommentRoot<?>) str, "risk_comment_user", (String) 0);
                commentDuxComponent.getClass();
                duxTextView.setTextColor(C1044620dBJ.LJJJJLL(R.color.TextReverse2));
                if (strLIZIZ != null && strLIZIZ.length() != 0) {
                    z = false;
                } else {
                    z = true;
                }
                if (!z && strLJI != null && strLJI.length() != 0 && numValueOf != null && numValueOf2 != null && numValueOf.intValue() >= 0 && numValueOf2.intValue() >= 0 && numValueOf.intValue() + numValueOf2.intValue() <= strLIZIZ.length()) {
                    SpannableString spannableString = new SpannableString(strLIZIZ);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new ClickableSpan(C1044620dBJ.LJJJJLL(R.color.__res_0x7f0601f4), strLJI, aLambdaS71S2100000_24) { // from class: X.056o
                        public final int a;
                        public final String b;
                        public final Function0<Unit> c;

                        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
                        public final void updateDrawState(TextPaint ds) {
                            Intrinsics.checkNotNullParameter(ds, "ds");
                            super.updateDrawState(ds);
                            ds.setColor(this.a);
                            ds.setUnderlineText(false);
                        }

                        @Override // android.text.style.ClickableSpan
                        public final void onClick(View widget) {
                            Intrinsics.checkNotNullParameter(widget, "widget");
                            SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(widget.getContext(), "//webview/");
                            smartRouteBuildRoute.withParam("url", this.b);
                            smartRouteBuildRoute.withParam("hide_nav_bar", true);
                            smartRouteBuildRoute.open();
                            Function0<Unit> function0 = this.c;
                            if (function0 != null) {
                                function0.invoke();
                            }
                        }

                        {
                            this.a = i;
                            this.b = strLJI;
                            this.c = aLambdaS71S2100000_24;
                        }
                    }, numValueOf.intValue(), numValueOf.intValue() + numValueOf2.intValue(), 17);
                    duxTextView.setHighlightColor(C1044620dBJ.LJJJJLL(R.color.transparent));
                    duxTextView.setText(spannableString);
                    duxTextView.setMovementMethod(LinkMovementMethod.getInstance());
                } else {
                    duxTextView.setText(strLIZIZ);
                }
                duxTextView.setGravity(17);
                parent.addView(duxTextView, new FrameLayout.LayoutParams(-1, -2));
            }
        });
        duxAlertDialogBuilder.cancelable(true);
        duxAlertDialogBuilder.onCancel(new DialogInterface.OnCancelListener() { // from class: X.0dSw
            @Override // android.content.DialogInterface.OnCancelListener
            public final void onCancel(DialogInterface dialogInterface) {
                C1054680dRX.LIZLLL(commentRoot, str, "risk_comment_user", "other_space");
            }
        });
        duxAlertDialogBuilder.show();
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", str);
        String uid = null;
        if (commentRoot != null) {
            str2 = commentRoot.LIZ;
        }
        eventMapBuilderNewBuilder.appendParam("group_id", str2);
        if (commentRoot != null && (userLIZIZ = commentRoot.LIZIZ()) != null) {
            uid = userLIZIZ.getUid();
        }
        eventMapBuilderNewBuilder.appendParam("author_id", uid);
        if (commentRoot != null) {
            commentRoot.LIZIZ();
        }
        eventMapBuilderNewBuilder.appendParam("is_author", C1044620dBJ.LJIILJJIL(commentRoot));
        eventMapBuilderNewBuilder.appendParam("notification_type", "risk_comment_user");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("comment_notification_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.comment.statistics.CommentBizStatistics", "com.ss.android.ugc.aweme.comment.statistics.CommentBizStatistics", "mobCommentNotificationShow", "(Lcom/ss/android/ugc/aweme/comment/root/CommentRoot;Ljava/lang/String;Ljava/lang/String;)V", ProfileManager.VERSION);
        return true;
    }

    public static void LIZIZ(C1055130dSG c1055130dSG, boolean z, KeyboardFragment keyboardFragment, boolean z2) {
        c1055130dSG.s = Boolean.valueOf(z);
        if (z2 && keyboardFragment != null) {
            InterfaceC1049550dJG.LLZLLIL.getClass();
            InterfaceC1036410cy4 interfaceC1036410cy4 = (InterfaceC1036410cy4) C1056400dUJ.LIZ(InterfaceC1049550dJG.class, keyboardFragment);
            if (interfaceC1036410cy4 != null) {
                interfaceC1036410cy4.openKeyboard(true, 500L, true);
            }
        }
    }
}
