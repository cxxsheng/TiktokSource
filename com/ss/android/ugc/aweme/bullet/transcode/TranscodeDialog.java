package com.ss.android.ugc.aweme.bullet.transcode;

import X.C2218281Bl9;
import X.C2218641Blj;
import X.C850710XIs;
import X.InterfaceC2218821Bm1;
import X.InterfaceC2218901Bm9;
import Y.ACListenerS18S0200000_4;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.webkit.WebView;
import android.widget.PopupWindow;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.dux.dialog.alert.DuxAlertDialog;
import com.bytedance.dux.dialog.alert.DuxAlertDialogBuilder;
import com.bytedance.dux.popover.DuxPopover;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.dmt.ui.widget.AutoRTLImageView;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import com.ss.android.ugc.aweme.bullet.SearchSynthesisBulletActivity;
import com.ss.android.ugc.aweme.bullet.transcode.TranscodeDialog;
import com.ss.android.ugc.aweme.bullet.transcode.mob.TranscodeShowMobEvent;
import com.ss.android.ugc.aweme.discover.absettings.SearchTranscodeDialogSettings;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.WeakReference;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS345S0000000_47;
import kotlin.jvm.internal.ALambdaS622S0200000_47;
import kotlin.jvm.internal.ALambdaS76S0500000_47;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public final class TranscodeDialog {
    public static final TranscodeDialog LIZ = new TranscodeDialog();
    public static PopupWindow LIZIZ;
    public static final TransmitHandler LIZJ;
    public static final Lazy LIZLLL;
    public static boolean LJ;

    public static IAccountUserService LIZ() {
        Object value = LIZLLL.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (IAccountUserService) value;
    }

    static {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "TranscodeDialog_<clinit>_mainHandler");
        LIZJ = transmitHandler;
        LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS345S0000000_47.get$arr$(76));
    }

    public static void LIZLLL(SearchSynthesisBulletActivity context) {
        Intrinsics.checkNotNullParameter(context, "context");
        DuxToast.showText(context, "已退出阅读模式");
    }

    public static void LJ(SearchSynthesisBulletActivity activity, AutoRTLImageView autoRTLImageView, String curUserId) {
        int maxCountTranscodePopover;
        Intrinsics.checkNotNullParameter(curUserId, "curUserId");
        Intrinsics.checkNotNullParameter(activity, "activity");
        Keva repo = Keva.getRepo("keva_transcode");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("key_transcode_popover_show_count");
        sb.append(curUserId);
        int i = repo.getInt(StringBuilderCache.release(sb), 0);
        SearchTranscodeDialogSettings.TranscodeDialogConfig transcodeDialogConfigLIZ = SearchTranscodeDialogSettings.LIZ();
        if (transcodeDialogConfigLIZ != null) {
            maxCountTranscodePopover = transcodeDialogConfigLIZ.getMaxCountTranscodePopover();
        } else {
            maxCountTranscodePopover = 3;
        }
        if (i < maxCountTranscodePopover && autoRTLImageView != null) {
            DuxPopover.Builder builder = new DuxPopover.Builder(activity);
            builder.setAutoDismissDelayMillis(5000L);
            builder.getClass();
            builder.setUseDefaultView(true);
            builder.setNeedArrow(true);
            builder.setOutSideTouchable(true);
            builder.setBubbleText("在这里开启阅读模式，享受畅快阅读体验");
            DuxPopover duxPopoverBuild = builder.build();
            int bubbledWidth = duxPopoverBuild.getBubbledWidth() - ((int) C850710XIs.LIZIZ(20));
            duxPopoverBuild.show(autoRTLImageView, 80, false, bubbledWidth, -bubbledWidth, 0);
            Keva repo2 = Keva.getRepo("keva_transcode");
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("key_transcode_popover_show_count");
            sb2.append(curUserId);
            repo2.storeInt(StringBuilderCache.release(sb2), i + 1);
        }
    }

    public static void LIZJ(View rootView, WeakReference activityRef, C2218281Bl9 params, final Function0 onShowOriginPage) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(activityRef, "activityRef");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(onShowOriginPage, "onShowOriginPage");
        LJFF(rootView, activityRef, params, "已开启清爽阅读模式", new InterfaceC2218901Bm9() { // from class: X.1BlM
            @Override // X.InterfaceC2218901Bm9
            public final void LIZ() {
                onShowOriginPage.invoke();
            }

            @Override // X.InterfaceC2218901Bm9
            public final boolean shouldShow() {
                TranscodeDialog.LIZ.getClass();
                String curUserId = TranscodeDialog.LIZ().getCurUserId();
                Intrinsics.checkNotNullExpressionValue(curUserId, "getCurUserId(...)");
                return C2218311BlC.LIZLLL(curUserId);
            }

            @Override // X.InterfaceC2218901Bm9
            public final void LIZIZ(boolean z) {
                TranscodeDialog.LIZ.getClass();
                String curUserId = TranscodeDialog.LIZ().getCurUserId();
                Intrinsics.checkNotNullExpressionValue(curUserId, "getCurUserId(...)");
                Keva kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("keva_transcode", 1);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("key_novel_auto_show_transcode_dialog");
                sb.append(curUserId);
                kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo.storeBoolean(StringBuilderCache.release(sb), z);
            }
        });
    }

    public static void LIZIZ(final JSONObject jSONObject, FragmentActivity fragmentActivity, WebView webView, IAccountUserService userService, final InterfaceC2218821Bm1 interfaceC2218821Bm1) {
        String string;
        String string2;
        String string3;
        String string4;
        int maxDelayTranscodeDialog;
        Intrinsics.checkNotNullParameter(userService, "userService");
        ALog.d("search_bullet", "TranscodeDialogHelper.showTranscodeDialog: 38 ");
        if (fragmentActivity != null) {
            SearchTranscodeDialogSettings.TranscodeDialogConfig transcodeDialogConfigLIZ = SearchTranscodeDialogSettings.LIZ();
            if (transcodeDialogConfigLIZ == null || (string = transcodeDialogConfigLIZ.getTitle()) == null) {
                string = fragmentActivity.getString(R.string.__res_0x7f1179d7);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            }
            SearchTranscodeDialogSettings.TranscodeDialogConfig transcodeDialogConfigLIZ2 = SearchTranscodeDialogSettings.LIZ();
            if (transcodeDialogConfigLIZ2 == null || (string2 = transcodeDialogConfigLIZ2.getSubTitle()) == null) {
                string2 = fragmentActivity.getString(R.string.__res_0x7f1179d4);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            }
            SearchTranscodeDialogSettings.TranscodeDialogConfig transcodeDialogConfigLIZ3 = SearchTranscodeDialogSettings.LIZ();
            if (transcodeDialogConfigLIZ3 == null || (string3 = transcodeDialogConfigLIZ3.getPositiveText()) == null) {
                string3 = fragmentActivity.getString(R.string.__res_0x7f1179d6);
                Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            }
            SearchTranscodeDialogSettings.TranscodeDialogConfig transcodeDialogConfigLIZ4 = SearchTranscodeDialogSettings.LIZ();
            if (transcodeDialogConfigLIZ4 == null || (string4 = transcodeDialogConfigLIZ4.getNegativeText()) == null) {
                string4 = fragmentActivity.getString(R.string.__res_0x7f1179d5);
                Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
            }
            DuxAlertDialogBuilder duxAlertDialogBuilder = new DuxAlertDialogBuilder(fragmentActivity);
            Drawable drawable = AppCompatResources.getDrawable(duxAlertDialogBuilder.LJIIIZ, R.drawable.__res_0x7f0853d9);
            Intrinsics.checkNotNull(drawable);
            duxAlertDialogBuilder.banner(drawable);
            duxAlertDialogBuilder.positiveButton(string3, new ALambdaS76S0500000_47(jSONObject, fragmentActivity, webView, userService, interfaceC2218821Bm1, 3));
            duxAlertDialogBuilder.negativeButton(string4, new ALambdaS622S0200000_47(jSONObject, interfaceC2218821Bm1, 10));
            duxAlertDialogBuilder.title(string);
            duxAlertDialogBuilder.message(string2);
            duxAlertDialogBuilder.autoDismiss(false);
            ACListenerS18S0200000_4 aCListenerS18S0200000_4 = new ACListenerS18S0200000_4(jSONObject, interfaceC2218821Bm1, 92);
            duxAlertDialogBuilder.LJI = true;
            duxAlertDialogBuilder.LIZJ = aCListenerS18S0200000_4;
            final DuxAlertDialog duxAlertDialogBuild = duxAlertDialogBuilder.build();
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(duxAlertDialogBuild);
            LJ = true;
            String userId = userService.getCurUserId();
            Keva repo = Keva.getRepo("keva_transcode");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("key_transcode_dialog_show_count");
            sb.append(userId);
            int i = repo.getInt(StringBuilderCache.release(sb), 0);
            Intrinsics.checkNotNull(userId);
            int i2 = i + 1;
            Intrinsics.checkNotNullParameter(userId, "userId");
            Keva repo2 = Keva.getRepo("keva_transcode");
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("key_transcode_dialog_show_count");
            sb2.append(userId);
            repo2.storeInt(StringBuilderCache.release(sb2), i2);
            if (jSONObject != null) {
                TranscodeShowMobEvent transcodeShowMobEvent = new TranscodeShowMobEvent();
                transcodeShowMobEvent.LJIL(jSONObject.optString("search_id"));
                transcodeShowMobEvent.LJJ(jSONObject.optString("search_result_id"));
                transcodeShowMobEvent.LJJI(C2218641Blj.LIZ(jSONObject));
                transcodeShowMobEvent.appendCustomParams("token_type", C2218641Blj.LIZIZ(jSONObject));
                transcodeShowMobEvent.post();
            }
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "TranscodeDialog_showNormalTranscodeDialog");
            Runnable runnable = new Runnable() { // from class: X.1Bm2
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    if (duxAlertDialogBuild.isShowing()) {
                        DuxAlertDialog duxAlertDialog = duxAlertDialogBuild;
                        if (duxAlertDialog != null) {
                            duxAlertDialog.dismiss();
                        }
                        TranscodeDialog.LIZ.getClass();
                        TranscodeDialog.LJ = false;
                        InterfaceC2218821Bm1 interfaceC2218821Bm12 = interfaceC2218821Bm1;
                        if (interfaceC2218821Bm12 != null) {
                            interfaceC2218821Bm12.LIZIZ();
                        }
                        C2218641Blj.LIZJ("0", jSONObject);
                    }
                }
            };
            SearchTranscodeDialogSettings.TranscodeDialogConfig transcodeDialogConfigLIZ5 = SearchTranscodeDialogSettings.LIZ();
            if (transcodeDialogConfigLIZ5 != null) {
                maxDelayTranscodeDialog = transcodeDialogConfigLIZ5.getMaxDelayTranscodeDialog();
            } else {
                maxDelayTranscodeDialog = 5000;
            }
            transmitHandler.postDelayed(runnable, maxDelayTranscodeDialog);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0049  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJFF(android.view.View r20, java.lang.ref.WeakReference r21, final X.C2218281Bl9 r22, java.lang.String r23, final X.InterfaceC2218901Bm9 r24) {
        /*
            Method dump skipped, instructions count: 417
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.bullet.transcode.TranscodeDialog.LJFF(android.view.View, java.lang.ref.WeakReference, X.1Bl9, java.lang.String, X.1Bm9):void");
    }
}
