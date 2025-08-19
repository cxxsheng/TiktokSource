package com.ss.android.ugc.aweme.feed.cache.offlinemode.download_center;

import X.C1384405Nf;
import X.C1500005nH;
import X.C793202wZ;
import X.InterfaceC2285111EPq;
import Y.ACListenerS40S0100000_2;
import Y.ACallableS390S0100000_2;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.view.View;
import android.widget.TextView;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.dux.dialog.alert.DuxAlertDialog;
import com.bytedance.dux.dialog.alert.DuxAlertDialogBuilder;
import com.bytedance.dux.popupNotice.DuxPopupNotice;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.base.utils.NetworkStateManager;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.feed.cache.experiment.OfflineModeThresholdSetting;
import com.ss.android.ugc.aweme.feed.cache.offlinemode.OfflineKevaUtils;
import com.ss.android.ugc.aweme.feed.cache.offlinemode.download_center.manager.OfflineActiveDownloadManager;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.snackbar_control.NoticeBiz;
import com.ss.android.ugc.aweme.utils.DeviceInfo;
import com.xiaomi.camera.sdk.BuildConfig;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS298S0000000_2;
import kotlin.jvm.internal.AFLambdaS354S0000000_2;
import kotlin.jvm.internal.ALambdaS885S0100000_1;
import kotlin.jvm.internal.ALambdaS886S0100000_2;
import kotlin.jvm.internal.ALambdaS939S0100000_2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class DownLoadUtils {
    public static final DownLoadUtils LIZ = new DownLoadUtils();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS298S0000000_2.get$arr$(116));

    public static ConcurrentHashMap LIZJ() {
        return (ConcurrentHashMap) LIZIZ.getValue();
    }

    public static boolean LIZ(Aweme aweme) {
        if (!C793202wZ.LIZ || aweme == null || !aweme.canCacheToLocal || aweme.isOfflineCacheFromDisk() || !AccountProxyService.userService().isLogin()) {
            return false;
        }
        return true;
    }

    public static long LJIIJJI(List awemeList) {
        Intrinsics.checkNotNullParameter(awemeList, "awemeList");
        Iterator it = awemeList.iterator();
        long jLJIILIIL = 0;
        while (it.hasNext()) {
            Aweme aweme = (Aweme) it.next();
            OfflineActiveDownloadManager offlineActiveDownloadManager = OfflineActiveDownloadManager.LIZ;
            jLJIILIIL += OfflineActiveDownloadManager.LJIILIIL(aweme);
        }
        return jLJIILIIL;
    }

    public static void LJFF(String aid) {
        Intrinsics.checkNotNullParameter(aid, "aid");
        Lazy lazy = OfflineKevaUtils.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("offline_authorize_");
        sb.append(AccountProxyService.userService().getCurUserId());
        sb.append(aid);
        String aid2 = StringBuilderCache.release(sb);
        Intrinsics.checkNotNullParameter(aid2, "aid");
        Keva.getRepo("offline_mode_keva").storeBoolean(aid2, true);
        LIZJ().put(aid, Boolean.TRUE);
    }

    public static void LJI(List awemeList) {
        Intrinsics.checkNotNullParameter(awemeList, "awemeList");
        Iterator it = awemeList.iterator();
        while (it.hasNext()) {
            String aid = ((Aweme) it.next()).getAid();
            if (aid != null) {
                LIZ.getClass();
                LJFF(aid);
            }
        }
    }

    public static boolean LJ(List awemeList) {
        Intrinsics.checkNotNullParameter(awemeList, "awemeList");
        if (OfflineKevaUtils.LJIIJ()) {
            return true;
        }
        Iterator it = awemeList.iterator();
        while (it.hasNext()) {
            String aid = ((Aweme) it.next()).getAid();
            if (aid != null) {
                LIZ.getClass();
                if (!LIZJ().containsKey(aid) || Intrinsics.areEqual(LIZJ().get(aid), Boolean.FALSE)) {
                    return false;
                }
            }
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x0066, code lost:
    
        r0 = com.ss.android.ugc.aweme.feed.cache.offlinemode.download_center.manager.OfflineActiveDownloadManager.LIZ;
        r3 = com.ss.android.ugc.aweme.feed.cache.offlinemode.download_center.manager.OfflineActiveDownloadManager.LJIJ().iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0074, code lost:
    
        if (r3.hasNext() == false) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0076, code lost:
    
        r2 = r3.next();
        r1 = ((com.ss.android.ugc.aweme.feed.model.Aweme) r2).getAid();
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0081, code lost:
    
        if (r6 == null) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0083, code lost:
    
        r0 = r6.getAid();
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x008b, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r1, r0) == false) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x008d, code lost:
    
        if (r2 == null) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0090, code lost:
    
        r0 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0094, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:?, code lost:
    
        return false;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LIZLLL(com.ss.android.ugc.aweme.feed.model.Aweme r6) {
        /*
            boolean r0 = X.C1499605nD.LIZ
            r5 = 1
            r4 = 0
            if (r0 == 0) goto L3b
            com.ss.android.ugc.aweme.account.service.IAccountUserService r0 = com.ss.android.ugc.aweme.account.AccountProxyService.userService()
            java.lang.String r1 = r0.getCurUserId()
            java.util.Map r0 = com.ss.android.ugc.aweme.feed.cache.offlinemode.OfflineKevaUtils.LIZ()
            java.lang.Object r0 = r0.get(r1)
            java.util.Set r0 = (java.util.Set) r0
            if (r0 == 0) goto L39
            java.util.Iterator r2 = r0.iterator()
        L1e:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L39
            java.lang.Object r1 = r2.next()
            if (r6 == 0) goto L37
            java.lang.String r0 = r6.getAid()
        L2e:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L1e
            if (r1 == 0) goto L39
            return r5
        L37:
            r0 = r4
            goto L2e
        L39:
            r5 = 0
            return r5
        L3b:
            com.ss.android.ugc.aweme.feed.cache.offlinemode.download_center.manager.OfflineActiveDownloadManager r0 = com.ss.android.ugc.aweme.feed.cache.offlinemode.download_center.manager.OfflineActiveDownloadManager.LIZ
            java.util.List r0 = com.ss.android.ugc.aweme.feed.cache.offlinemode.download_center.manager.OfflineActiveDownloadManager.LJIIZILJ()
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            java.util.Iterator r3 = r0.iterator()
        L47:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L66
            java.lang.Object r2 = r3.next()
            r0 = r2
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = (com.ss.android.ugc.aweme.feed.model.Aweme) r0
            java.lang.String r1 = r0.getAid()
            if (r6 == 0) goto L92
            java.lang.String r0 = r6.getAid()
        L5e:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L47
            if (r2 != 0) goto L8f
        L66:
            com.ss.android.ugc.aweme.feed.cache.offlinemode.download_center.manager.OfflineActiveDownloadManager r0 = com.ss.android.ugc.aweme.feed.cache.offlinemode.download_center.manager.OfflineActiveDownloadManager.LIZ
            java.util.List r0 = com.ss.android.ugc.aweme.feed.cache.offlinemode.download_center.manager.OfflineActiveDownloadManager.LJIJ()
            java.util.Iterator r3 = r0.iterator()
        L70:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L94
            java.lang.Object r2 = r3.next()
            r0 = r2
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = (com.ss.android.ugc.aweme.feed.model.Aweme) r0
            java.lang.String r1 = r0.getAid()
            if (r6 == 0) goto L90
            java.lang.String r0 = r6.getAid()
        L87:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L70
            if (r2 == 0) goto L94
        L8f:
            return r5
        L90:
            r0 = r4
            goto L87
        L92:
            r0 = r4
            goto L5e
        L94:
            r5 = 0
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.cache.offlinemode.download_center.DownLoadUtils.LIZLLL(com.ss.android.ugc.aweme.feed.model.Aweme):boolean");
    }

    public final void LIZIZ(Context context, List<? extends Aweme> awemeList, Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(awemeList, "awemeList");
        if (awemeList.isEmpty()) {
            return;
        }
        if (!NetworkStateManager.getInstance().LIZ()) {
            DuxToastV2.makeShowSystemToast$default(DuxToastV2.INSTANCE, AppContextManager.INSTANCE.getApplicationContext(), "网络不佳，缓存失败", null, null, 0, true, null, false, 220, null);
            return;
        }
        long jLJIILIIL = 0;
        for (Aweme aweme : awemeList) {
            OfflineActiveDownloadManager offlineActiveDownloadManager = OfflineActiveDownloadManager.LIZ;
            jLJIILIIL += OfflineActiveDownloadManager.LJIILIIL(aweme);
        }
        if (jLJIILIIL > DeviceInfo.getAvailableInternalStorageSize()) {
            DuxToastV2.makeShowSystemToast$default(DuxToastV2.INSTANCE, AppContextManager.INSTANCE.getApplicationContext(), "内存不足，缓存失败", null, null, 0, true, null, false, 220, null);
            return;
        }
        if (NetworkStateManager.getInstance().LIZJ()) {
            function0.invoke();
            return;
        }
        long jLJIIJJI = LJIIJJI(awemeList);
        float f = 1024;
        if ((jLJIIJJI / f) / f > f * ((Number) OfflineModeThresholdSetting.LIZ.getValue()).floatValue()) {
            LJIIIIZZ(this, context, awemeList, jLJIIJJI, function0, null, null, 48);
        } else if (OfflineKevaUtils.LJIIJ()) {
            function0.invoke();
        } else {
            LJII(this, context, awemeList, jLJIIJJI, function0, null, null, 48);
        }
    }

    public static void LJIIJ(DownLoadUtils downLoadUtils, Context context, List awemeList, long j, Function0 function0) {
        downLoadUtils.getClass();
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(awemeList, "awemeList");
        float f = 1024;
        float f2 = (j / f) / f;
        Lazy lazy = OfflineModeThresholdSetting.LIZ;
        if (f2 < ((Number) lazy.getValue()).floatValue() * f && !LJ(awemeList)) {
            LJII(downLoadUtils, context, awemeList, j, null, null, function0, 8);
        } else if (f2 >= f * ((Number) lazy.getValue()).floatValue()) {
            LJIIIIZZ(downLoadUtils, context, awemeList, j, null, null, function0, 8);
        } else {
            function0.invoke();
        }
    }

    public static void LJIIIZ(DownLoadUtils downLoadUtils, Context context, String enterFrom, View view, int i) {
        long j;
        if ((i & 4) != 0) {
            j = PageSessionHandleDelay.DEFAULT;
        } else {
            j = 0;
        }
        final Function0 function0 = null;
        if ((i & 32) != 0) {
            view = null;
        }
        downLoadUtils.getClass();
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Activity activity = ViewUtils.getActivity(context);
        if (activity != null) {
            DuxPopupNotice.Companion companion = DuxPopupNotice.Companion;
            DuxPopupNotice.Builder builder = new DuxPopupNotice.Builder(activity, new NoticeBiz() { // from class: X.18k4
            });
            if (view != null) {
                builder.setParentView(view);
            }
            builder.setUseDefaultAnchorView(false);
            builder.setLeftTextAttrs(AFLambdaS354S0000000_2.get$arr$(120));
            builder.setLeftIconAttrs(AFLambdaS354S0000000_2.get$arr$(BuildConfig.VERSION_CODE));
            builder.setRightIconAttrs(new ALambdaS885S0100000_1(activity, 151));
            builder.setRightTextAttrs(new ALambdaS886S0100000_2(activity, 210));
            builder.setPopViewClickAction(new ALambdaS886S0100000_2(activity, 211));
            builder.setCallback(new InterfaceC2285111EPq() { // from class: X.05ne
                @Override // X.InterfaceC2285111EPq
                public final void LIZ(DuxPopupNotice obj) {
                    Intrinsics.checkNotNullParameter(obj, "obj");
                }

                @Override // X.InterfaceC2285111EPq
                public final void LIZIZ(DuxPopupNotice obj) {
                    Intrinsics.checkNotNullParameter(obj, "obj");
                }

                @Override // X.InterfaceC2285111EPq
                public final void LIZJ(DuxPopupNotice obj) {
                    Intrinsics.checkNotNullParameter(obj, "obj");
                    Function0<Unit> function02 = function0;
                    if (function02 != null) {
                        function02.invoke();
                    }
                }

                @Override // X.InterfaceC2285111EPq
                public final void LIZLLL(DuxPopupNotice obj) {
                    Intrinsics.checkNotNullParameter(obj, "obj");
                    Function0<Unit> function02 = function0;
                    if (function02 != null) {
                        function02.invoke();
                    }
                }
            });
            builder.setOutsideTouchable(true);
            builder.setCloseLastNotice(true);
            builder.setDuration(j);
            builder.build().show();
        }
    }

    public static void LJIIIIZZ(DownLoadUtils downLoadUtils, Context context, final List list, long j, final Function0 function0, Function0 function02, final Function0 function03, int i) {
        if ((i & 8) != 0) {
            function0 = null;
        }
        if ((i & 16) != 0) {
            function02 = null;
        }
        if ((i & 32) != 0) {
            function03 = null;
        }
        downLoadUtils.getClass();
        DuxAlertDialogBuilder duxAlertDialogBuilder = new DuxAlertDialogBuilder(context);
        duxAlertDialogBuilder.title("流量使用提醒");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("本次下载内容");
        sb.append(C1500005nH.LIZ(j));
        sb.append("，处于移动数据网络，确定继续缓存?");
        duxAlertDialogBuilder.message(StringBuilderCache.release(sb));
        duxAlertDialogBuilder.negativeButton("取消", new ALambdaS939S0100000_2(function02, (Function0<Unit>) 36));
        duxAlertDialogBuilder.positiveButton("继续缓存", new Function2<DialogInterface, Integer, Unit>() { // from class: com.ss.android.ugc.aweme.feed.cache.offlinemode.download_center.DownLoadUtils$showForceDataFlowRemindDialog$dialog$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(DialogInterface dialogInterface, Integer num) {
                DialogInterface dialog = dialogInterface;
                num.intValue();
                Intrinsics.checkNotNullParameter(dialog, "dialog");
                dialog.dismiss();
                Function0<Unit> function04 = function03;
                if (function04 == null) {
                    Function0<Unit> function05 = function0;
                    if (function05 != null) {
                        function05.invoke();
                    }
                } else {
                    function04.invoke();
                }
                Task.call(new ACallableS390S0100000_2(list, 1));
                return Unit.INSTANCE;
            }
        });
        DuxAlertDialog duxAlertDialogLIZ = duxAlertDialogBuilder.LIZ();
        duxAlertDialogLIZ.setCancelable(true);
        duxAlertDialogLIZ.setCanceledOnTouchOutside(false);
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(duxAlertDialogLIZ);
    }

    public static void LJII(DownLoadUtils downLoadUtils, Context context, final List list, long j, final Function0 function0, Function0 function02, final Function0 function03, int i) {
        if ((i & 8) != 0) {
            function0 = null;
        }
        if ((i & 16) != 0) {
            function02 = null;
        }
        if ((i & 32) != 0) {
            function03 = null;
        }
        downLoadUtils.getClass();
        final C1384405Nf c1384405Nf = new C1384405Nf(context);
        c1384405Nf.LIZ.setChecked(false);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c1384405Nf.LIZJ, new ACListenerS40S0100000_2(c1384405Nf, 2046));
        c1384405Nf.LIZIZ.setText("不再提示");
        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1384405Nf.LIZJ, R.id.dh__res_0x7f0a1b1f)).setTextSize(1, 13.0f);
        DuxAlertDialogBuilder duxAlertDialogBuilder = new DuxAlertDialogBuilder(context);
        duxAlertDialogBuilder.title("流量使用提醒");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("本次下载内容");
        sb.append(C1500005nH.LIZ(j));
        sb.append("，处于移动数据网络，确定继续缓存?");
        duxAlertDialogBuilder.message(StringBuilderCache.release(sb));
        duxAlertDialogBuilder.body(c1384405Nf);
        duxAlertDialogBuilder.negativeButton("取消", new ALambdaS939S0100000_2(function02, (Function0<Unit>) 35));
        duxAlertDialogBuilder.positiveButton("继续缓存", new Function2<DialogInterface, Integer, Unit>() { // from class: com.ss.android.ugc.aweme.feed.cache.offlinemode.download_center.DownLoadUtils$showDataFlowRemindDialog$dialog$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(DialogInterface dialogInterface, Integer num) {
                DialogInterface dialog = dialogInterface;
                num.intValue();
                Intrinsics.checkNotNullParameter(dialog, "dialog");
                dialog.dismiss();
                Function0<Unit> function04 = function03;
                if (function04 != null) {
                    function04.invoke();
                } else {
                    Function0<Unit> function05 = function0;
                    if (function05 != null) {
                        function05.invoke();
                    }
                }
                Lazy lazy = OfflineKevaUtils.LIZ;
                boolean zIsChecked = c1384405Nf.LIZ.isChecked();
                Keva repo = Keva.getRepo("offline_mode_keva");
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("offline_use_data_dialog_checkbox");
                sb2.append(AccountProxyService.userService().getCurUserId());
                repo.storeBoolean(StringBuilderCache.release(sb2), zIsChecked);
                Task.call(new ACallableS390S0100000_2(list, 0));
                return Unit.INSTANCE;
            }
        });
        DuxAlertDialog duxAlertDialogLIZ = duxAlertDialogBuilder.LIZ();
        duxAlertDialogLIZ.setCancelable(true);
        duxAlertDialogLIZ.setCanceledOnTouchOutside(false);
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(duxAlertDialogLIZ);
    }
}
