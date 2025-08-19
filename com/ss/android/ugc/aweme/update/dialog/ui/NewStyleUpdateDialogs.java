package com.ss.android.ugc.aweme.update.dialog.ui;

import X.C19816712Yo;
import X.C19816912Yq;
import X.C1EDE;
import X.InterfaceC1790950wb4;
import Y.ACListenerS16S0200000_2;
import Y.ADListenerS720S0100000_39;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.dux.dialog.alert.DuxAlertDialog;
import com.bytedance.dux.dialog.alert.DuxAlertDialogBuilder;
import com.bytedance.dux.dialog.base.AbstractDialogBuilder;
import com.bytedance.dux.infopanel.DuxInfoPanelView;
import com.bytedance.dux.infopanel.action.DuxInfoPanelDoubleBtnActionView;
import com.bytedance.dux.panel.BottomSheetBehavior;
import com.bytedance.dux.panel.DuxBasicPanel;
import com.bytedance.dux.panel.header.BasicPanelDefaultHeader;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.api.IHomepageService;
import com.ss.android.ugc.aweme.feed.panel.video_intercept.InterceptVideoPlayImpl;
import com.ss.android.ugc.aweme.service.HomepageCommonService;
import com.ss.android.ugc.aweme.update.UpdateLogKt;
import com.ss.android.ugc.aweme.update.UpdateManager;
import com.ss.android.ugc.aweme.update.dialog.UpdateDialogActionHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.ALambdaS939S0100000_2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes35.dex */
public final class NewStyleUpdateDialogs {
    public static void LIZ(final C19816912Yq c19816912Yq, int i) {
        TextView messageView;
        DuxAlertDialogBuilder duxAlertDialogBuilder = new DuxAlertDialogBuilder(c19816912Yq.LIZ);
        duxAlertDialogBuilder.LJFF(c19816912Yq.LJI);
        duxAlertDialogBuilder.imageSize(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 180, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 90, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        duxAlertDialogBuilder.title(c19816912Yq.LIZIZ);
        duxAlertDialogBuilder.LJI(c19816912Yq.LIZJ);
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    duxAlertDialogBuilder.primaryButton();
                }
            } else {
                duxAlertDialogBuilder.verticalButton();
            }
        } else {
            duxAlertDialogBuilder.horizontalButton();
        }
        duxAlertDialogBuilder.forceHideCloseIcon(true);
        duxAlertDialogBuilder.positiveButton(c19816912Yq.LJ, new ALambdaS939S0100000_2(c19816912Yq, 75));
        duxAlertDialogBuilder.negativeButton(c19816912Yq.LJFF, new ALambdaS939S0100000_2(c19816912Yq, 76));
        DialogInterface.OnShowListener onShowListener = new DialogInterface.OnShowListener() { // from class: X.12Ys
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                Runnable runnable = c19816912Yq.LJII;
                if (runnable != null) {
                    runnable.run();
                }
            }
        };
        duxAlertDialogBuilder.getClass();
        duxAlertDialogBuilder.LIZIZ = onShowListener;
        duxAlertDialogBuilder.onDismiss(new ADListenerS720S0100000_39(c19816912Yq, 8));
        duxAlertDialogBuilder.cancelable(false);
        AbstractDialogBuilder.LIZJ(duxAlertDialogBuilder, false);
        DuxAlertDialog duxAlertDialogBuild = duxAlertDialogBuilder.build();
        if (c19816912Yq.LIZLLL == 1 && (messageView = duxAlertDialogBuild.getMessageView()) != null) {
            messageView.setGravity(8388611);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(duxAlertDialogBuild);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0, types: [X.12FM] */
    /* JADX WARN: Type inference failed for: r2v0, types: [X.12FH] */
    /* JADX WARN: Type inference failed for: r4v0, types: [X.12GQ] */
    /* JADX WARN: Type inference failed for: r4v6, types: [T, androidx.fragment.app.DialogFragment, com.bytedance.dux.panel.DuxBasicPanel, com.bytedance.dux.panel.DuxBasicPanelFragment, com.ss.android.ugc.aweme.update.dialog.ui.BottomUpdateDialogPanel, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v0, types: [X.12FR] */
    /* JADX WARN: Type inference failed for: r6v0, types: [X.12FQ] */
    public static void LIZIZ(final Context context, final int i, String enterFrom, final C19816712Yo config, Bitmap bitmap, final InterfaceC1790950wb4 interfaceC1790950wb4, final Runnable runnable, final Runnable runnable2, Runnable runnable3) throws Resources.NotFoundException {
        Drawable bitmapDrawable;
        String str;
        int i2;
        String str2;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        TextView textView;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(config, "config");
        if (bitmap == null) {
            bitmapDrawable = context.getResources().getDrawable(R.drawable.__res_0x7f084aa7, context.getTheme());
        } else {
            bitmapDrawable = new BitmapDrawable(context.getResources(), bitmap);
        }
        final UpdateDialogActionHandler updateDialogActionHandler = new UpdateDialogActionHandler(context, i, false, enterFrom, null);
        boolean z = updateDialogActionHandler.LJII;
        if (z) {
            str = config.LJFF;
        } else {
            str = config.LIZLLL;
        }
        if (z) {
            i2 = config.LJI;
        } else {
            i2 = config.LJ;
        }
        if (z) {
            str2 = config.LJIIIIZZ;
        } else {
            str2 = config.LJII;
        }
        ?? r6 = new Runnable() { // from class: X.12FQ
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Runnable runnable4 = runnable;
                if (runnable4 != null) {
                    runnable4.run();
                }
                if (config.LIZIZ) {
                    Context context2 = context;
                    if (context2 instanceof FragmentActivity) {
                        InterceptVideoPlayImpl.LIZJ().LIZIZ(true, "", "NewStyleUpdateDialog", (FragmentActivity) context2, false, false, null);
                    }
                }
                UpdateDialogActionHandler updateDialogActionHandler2 = updateDialogActionHandler;
                updateDialogActionHandler2.getClass();
                updateDialogActionHandler2.LIZJ(new C12FP().LIZ(updateDialogActionHandler2.LIZJ, updateDialogActionHandler2.LJII));
                updateDialogActionHandler2.LIZLLL(1);
                UpdateLogKt.LJFF("dialog onShow");
            }
        };
        ?? r5 = new Runnable() { // from class: X.12FR
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (config.LIZIZ) {
                    Context context2 = context;
                    if (context2 instanceof FragmentActivity) {
                        InterceptVideoPlayImpl.LIZJ().LIZIZ(false, "", "NewStyleUpdateDialog", (FragmentActivity) context2, false, false, null);
                    }
                }
                Runnable runnable4 = runnable2;
                if (runnable4 != null) {
                    runnable4.run();
                }
            }
        };
        ?? r4 = new Runnable() { // from class: X.12GQ
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                IHomepageService iHomepageServiceLJII;
                C12GR c12grLJFF;
                updateDialogActionHandler.LIZIZ();
                UpdateManager updateManager = UpdateManager.LIZ;
                int i3 = i;
                updateManager.getClass();
                if (UpdateManager.LIZIZ(i3, false) && (iHomepageServiceLJII = HomepageCommonService.LJII()) != null && (c12grLJFF = iHomepageServiceLJII.LJFF()) != null) {
                    c12grLJFF.LIZJ(interfaceC1790950wb4);
                }
            }
        };
        ?? r12 = new Runnable() { // from class: X.12FM
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                updateDialogActionHandler.LIZ();
            }
        };
        ?? r2 = new Runnable() { // from class: X.12FH
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                UpdateDialogActionHandler updateDialogActionHandler2 = updateDialogActionHandler;
                updateDialogActionHandler2.LIZLLL(3);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("press close forceUpdate:");
                sb.append(updateDialogActionHandler2.LIZJ);
                sb.append(" downloaded:");
                sb.append(updateDialogActionHandler2.LJII);
                UpdateLogKt.LJFF(StringBuilderCache.release(sb));
                updateDialogActionHandler2.LIZJ(new C12FU() { // from class: X.12FN
                }.LIZ(updateDialogActionHandler2.LIZJ, updateDialogActionHandler2.LJII));
                UpdateLogKt.LJFF("dialog dismiss");
                UpdateManager updateManager = UpdateManager.LIZ;
                int i3 = updateDialogActionHandler2.LIZIZ;
                updateManager.getClass();
                UpdateManager.LJIILLIIL(i3, "close", null);
            }
        };
        String str3 = config.LIZJ;
        String str4 = config.LJIIIZ;
        Intrinsics.checkNotNull(bitmapDrawable);
        final C19816912Yq c19816912Yq = new C19816912Yq(context, str3, str, i2, str2, str4, bitmapDrawable, r6, r5, r4, r12, r2);
        int i3 = config.LIZ;
        if (i3 != 1) {
            if (i3 != 2) {
                if (i3 == 3) {
                    if (!(c19816912Yq.LIZ instanceof FragmentActivity)) {
                        if (runnable3 != null) {
                            runnable3.run();
                            return;
                        }
                        return;
                    }
                    Ref.ObjectRef objectRef = new Ref.ObjectRef();
                    DuxInfoPanelView duxInfoPanelView = new DuxInfoPanelView(c19816912Yq.LIZ, 0);
                    duxInfoPanelView.getTopBannerView().setImageDrawable(c19816912Yq.LJI);
                    duxInfoPanelView.H1(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 180, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 90, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                    duxInfoPanelView.setTitle(c19816912Yq.LIZIZ);
                    duxInfoPanelView.setDesc(c19816912Yq.LIZJ);
                    if (c19816912Yq.LIZLLL == 1 && (textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(duxInfoPanelView, R.id.tv_desc)) != null) {
                        textView.setGravity(8388611);
                    }
                    DuxInfoPanelDoubleBtnActionView duxInfoPanelDoubleBtnActionView = new DuxInfoPanelDoubleBtnActionView(c19816912Yq.LIZ, DuxInfoPanelDoubleBtnActionView.Style.PRIMARY_SECONDARY, false, 12);
                    duxInfoPanelDoubleBtnActionView.configLeftBtn(c19816912Yq.LJFF, new ACListenerS16S0200000_2(c19816912Yq, objectRef, 1183));
                    duxInfoPanelDoubleBtnActionView.configRightBtn(c19816912Yq.LJ, new ACListenerS16S0200000_2(c19816912Yq, objectRef, 1184));
                    duxInfoPanelView.setBottomActionView(duxInfoPanelDoubleBtnActionView, true);
                    ViewGroup.LayoutParams layoutParams = duxInfoPanelDoubleBtnActionView.getLayoutParams();
                    if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                        marginLayoutParams.bottomMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 18, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    }
                    duxInfoPanelView.setMinHeight(0);
                    duxInfoPanelView.setMinimumHeight(0);
                    DuxBasicPanel.Builder builder = new DuxBasicPanel.Builder(0, false, false, null, null, false, false, false, null, false, null, null, false, false, null, false, false, null, false, 524287, null);
                    builder.content(duxInfoPanelView);
                    ?? bottomUpdateDialogPanel = new BottomUpdateDialogPanel();
                    bottomUpdateDialogPanel.setPanelConfig(builder);
                    bottomUpdateDialogPanel.setPanelHeader(new BasicPanelDefaultHeader(c19816912Yq.LIZ, new ACListenerS16S0200000_2((Object) bottomUpdateDialogPanel, c19816912Yq, 1182), null, false, false, 28, null));
                    bottomUpdateDialogPanel.setShowListener(new Runnable() { // from class: X.12Yt
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            Runnable runnable4 = c19816912Yq.LJII;
                            if (runnable4 != null) {
                                runnable4.run();
                            }
                        }
                    });
                    bottomUpdateDialogPanel.setOnDismissListener(new ADListenerS720S0100000_39(c19816912Yq, 9));
                    bottomUpdateDialogPanel.setBottomSheetCallbacks(CollectionsKt__CollectionsJVMKt.listOf(new C1EDE() { // from class: X.0hXE
                        @Override // X.C1EDE
                        public final void LIZJ(View bottomSheet, float f) {
                            Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
                        }

                        @Override // X.C1EDE
                        public final void LIZLLL(View bottomSheet, int i4) {
                            Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
                            if (i4 == 1) {
                                BottomSheetBehavior.LJI(bottomSheet).setState(3);
                            }
                        }
                    }));
                    objectRef.element = bottomUpdateDialogPanel;
                    bottomUpdateDialogPanel.setCancelable(false);
                    DialogFragment dialogFragment = (DialogFragment) objectRef.element;
                    Context context2 = c19816912Yq.LIZ;
                    Intrinsics.checkNotNull(context2, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
                    dialogFragment.show(((FragmentActivity) context2).getSupportFragmentManager(), "");
                    return;
                }
                return;
            }
            LIZ(c19816912Yq, 2);
            return;
        }
        LIZ(c19816912Yq, 0);
    }
}
