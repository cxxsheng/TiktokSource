package com.ss.android.ugc.aweme.account.business.bindmobile;

import X.C0VYZ;
import X.C800460VLl;
import android.app.Activity;
import android.content.DialogInterface;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.dux.dialog.alert.DuxAlertDialog;
import com.bytedance.dux.dialog.alert.DuxAlertDialogBuilder;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.business.bindmobile.GuideBindPhoneManager;
import com.ss.android.ugc.aweme.account.business.experiment.GuideBindPhoneExperiment;
import com.ss.android.ugc.aweme.account.log.AccountLog;
import com.ss.android.ugc.aweme.account.model.AccountListenerParam;
import com.ss.android.ugc.aweme.account.service.IAccountService;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.AFLambdaS417S0000000_4;
import kotlin.jvm.internal.ALambdaS87S2100000_19;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class GuideBindPhoneManager {
    public static long LIZIZ;
    public static boolean LJFF;
    public static volatile boolean LJI;
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(178));
    public static final long LIZJ = 86400000;
    public static final long LIZLLL = 60000;
    public static final C0VYZ LJ = (C0VYZ) GuideBindPhoneExperiment.LIZIZ.getValue();

    public static Keva LJ() {
        return (Keva) LIZ.getValue();
    }

    public static String LIZJ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("need_bind_phone_");
        String strLIZLLL = C800460VLl.LIZLLL();
        Intrinsics.checkNotNullExpressionValue(strLIZLLL, "getCurUserId(...)");
        sb.append(strLIZLLL);
        return StringBuilderCache.release(sb);
    }

    public static String LIZLLL() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("key_store_days_");
        String strLIZLLL = C800460VLl.LIZLLL();
        Intrinsics.checkNotNullExpressionValue(strLIZLLL, "getCurUserId(...)");
        sb.append(strLIZLLL);
        return StringBuilderCache.release(sb);
    }

    static {
        AccountProxyService.get().addLoginOrLogoutListener(new IAccountService.ILoginOrLogoutListener() { // from class: X.0VMK
            @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
            public final /* synthetic */ AccountListenerParam getListenerParam() {
                return IAccountService.ILoginOrLogoutListener.CC.$default$getListenerParam(this);
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
            public final String getListenerTag() {
                return "GuideBindPhoneManager";
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
            public final void onAccountResult(int i, boolean z, int i2, User user) {
                Lazy lazy = GuideBindPhoneManager.LIZ;
                GuideBindPhoneManager.LJFF = false;
                GuideBindPhoneManager.LIZIZ = 0L;
            }
        });
    }

    public static void LJII(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(LIZJ());
        sb.append(" storeNeedBindPhone = ");
        sb.append(z);
        AccountLog.LIZJ("GuideBindPhoneManager", StringBuilderCache.release(sb));
        if (!LJ().getBoolean(LIZJ(), true)) {
            AccountLog.LIZJ("GuideBindPhoneManager", "storeNeedBindPhone saved value is false, don't need store again");
        } else {
            LJ().storeBoolean(LIZJ(), z);
        }
    }

    public static boolean LIZ(String str) {
        boolean z;
        boolean z2 = LJ().getBoolean(LIZJ(), false);
        if (!LJFF && TextUtils.isEmpty(C800460VLl.LIZJ().getBindPhone())) {
            z = false;
        } else {
            z = true;
            LJFF = true;
        }
        C0VYZ c0vyz = LJ;
        int iLIZ = c0vyz.LIZ();
        if (iLIZ != 0) {
            if (iLIZ != 1 || LJI || z || !StringUtilsKt.isNonNullOrEmpty(str) || !C800460VLl.LJI() || !GuideBindPhoneExperiment.LIZ(str) || !z2) {
                return false;
            }
        } else {
            if (LJI || z || !StringUtilsKt.isNonNullOrEmpty(str) || !C800460VLl.LJI() || !GuideBindPhoneExperiment.LIZ(str) || !z2) {
                return false;
            }
            Intrinsics.checkNotNull(str);
            if (c0vyz.LIZ() != 0) {
                return false;
            }
            String[] stringArray = LJ().getStringArray(LIZLLL(), new String[0]);
            Intrinsics.checkNotNullExpressionValue(stringArray, "getStringArray(...)");
            ArrayList arrayList = new ArrayList(stringArray.length);
            for (String str2 : stringArray) {
                Intrinsics.checkNotNull(str2);
                arrayList.add(Long.valueOf(Long.parseLong(str2)));
            }
            ArrayList arrayList2 = new ArrayList();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                Object next = it.next();
                if (!LIZIZ(((Number) next).longValue(), LJ.LIZIZ() * LIZJ)) {
                    arrayList2.add(next);
                }
            }
            List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList2);
            Keva kevaLJ = LJ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append('_');
            String strLIZLLL = C800460VLl.LIZLLL();
            Intrinsics.checkNotNullExpressionValue(strLIZLLL, "getCurUserId(...)");
            sb.append(strLIZLLL);
            long j = kevaLJ.getLong(StringBuilderCache.release(sb), 0L);
            Keva kevaLJ2 = LJ();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("key_last_show_time_");
            String strLIZLLL2 = C800460VLl.LIZLLL();
            Intrinsics.checkNotNullExpressionValue(strLIZLLL2, "getCurUserId(...)");
            sb2.append(strLIZLLL2);
            long j2 = kevaLJ2.getLong(StringBuilderCache.release(sb2), 0L);
            long size = mutableList.size();
            C0VYZ c0vyz2 = LJ;
            if (size >= c0vyz2.LIZLLL()) {
                return false;
            }
            if (j != 0 && !LIZIZ(j, LIZJ)) {
                return false;
            }
            if (j2 != 0 && !LIZIZ(j2, c0vyz2.LIZJ() * LIZLLL)) {
                return false;
            }
        }
        return true;
    }

    public static boolean LIZIZ(long j, long j2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("inputTime = ");
        sb.append(j);
        sb.append(", timeGap = ");
        sb.append(j2);
        AccountLog.LIZJ("GuideBindPhoneManager", StringBuilderCache.release(sb));
        long jCurrentTimeMillis = System.currentTimeMillis() - j;
        if (jCurrentTimeMillis > 0 && jCurrentTimeMillis > j2) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0049, code lost:
    
        r2 = "";
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJFF(java.lang.String r13, java.lang.String r14) {
        /*
            X.0VYZ r0 = com.ss.android.ugc.aweme.account.business.bindmobile.GuideBindPhoneManager.LJ
            int r0 = r0.LIZ()
            if (r0 != 0) goto L6a
            java.lang.String r1 = "guide"
        La:
            java.lang.String r8 = "guide_to_bind_phone_number_pop_ups"
            X.0Uy0 r5 = new X.0Uy0
            r5.<init>()
            java.lang.String r0 = "guide_number_user_behavior"
            r5.LJFF(r0, r14)
            java.lang.String r0 = "guide_number_popups"
            r5.LJFF(r0, r1)
            X.0VYZ r0 = com.ss.android.ugc.aweme.account.business.experiment.GuideBindPhoneExperiment.LIZ
            java.lang.String r6 = ""
            if (r13 == 0) goto L55
            int r0 = r13.length()
            r7 = 0
            if (r0 == 0) goto L55
            java.util.Map<java.lang.String, java.lang.String> r0 = X.C3133013g.LIZIZ
            java.util.Set r0 = r0.keySet()
            java.util.Iterator r4 = r0.iterator()
        L32:
            boolean r0 = r4.hasNext()
            r3 = 0
            if (r0 == 0) goto L49
            java.lang.Object r2 = r4.next()
            r1 = r2
            java.lang.String r1 = (java.lang.String) r1
            r0 = 2
            boolean r0 = kotlin.text.StringsKt.contains$default(r13, r1, r7, r0, r3)
            if (r0 == 0) goto L32
            if (r2 != 0) goto L4a
        L49:
            r2 = r6
        L4a:
            java.util.Map<java.lang.String, java.lang.String> r0 = X.C3133013g.LIZIZ
            java.lang.Object r0 = r0.get(r2)
            java.lang.String r0 = (java.lang.String) r0
            if (r0 == 0) goto L55
            r6 = r0
        L55:
            java.lang.String r0 = "guide_number_show_scenes"
            r5.LJFF(r0, r6)
            java.util.Map<java.lang.String, java.lang.String> r9 = r5.LIZ
            java.lang.String r10 = "com.ss.android.ugc.aweme.account.business.bindmobile.GuideBindPhoneManager"
            java.lang.String r11 = "com.ss.android.ugc.aweme.account.business.bindmobile.GuideBindPhoneManager"
            java.lang.String r12 = "mobBindPhoneGuideShow"
            java.lang.String r13 = "(Ljava/lang/String;Ljava/lang/String;)V"
            java.lang.String r14 = "0"
            com.ss.android.ugc.aweme.common.TrackerAttributionWrapper.mobClickHelperOnEventV3(r8, r9, r10, r11, r12, r13, r14)
            return
        L6a:
            java.lang.String r1 = "intercept"
            goto La
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.account.business.bindmobile.GuideBindPhoneManager.LJFF(java.lang.String, java.lang.String):void");
    }

    public static void LJI(final Activity activity, final String msg, final String scene) {
        final String str = "interceptor";
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(scene, "scene");
        final int iLIZ = LJ.LIZ();
        new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.account.business.bindmobile.GuideBindPhoneManager$showDialog$showDialog$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                final Activity activity2 = activity;
                final String str2 = msg;
                final String str3 = scene;
                final String str4 = str;
                final int i = iLIZ;
                ThreadUtils.runOnUiThread(new Runnable() { // from class: com.ss.android.ugc.aweme.account.business.bindmobile.GuideBindPhoneManager$showDialog$showDialog$1.1
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        if (GuideBindPhoneManager.LJI) {
                            AccountLog.LIZJ("GuideBindPhoneManager", "show dialog isDialog showing");
                            return;
                        }
                        Lazy lazy = GuideBindPhoneManager.LIZ;
                        GuideBindPhoneManager.LJI = true;
                        DuxAlertDialogBuilder duxAlertDialogBuilder = new DuxAlertDialogBuilder(activity2);
                        duxAlertDialogBuilder.title("请绑定手机号码");
                        duxAlertDialogBuilder.message(str2);
                        duxAlertDialogBuilder.LJIILIIL(R.string.__res_0x7f110dd2, new ALambdaS87S2100000_19(str3, activity2, str4, 1));
                        if (i == 0) {
                            duxAlertDialogBuilder.LJIIIIZZ(R.string.__res_0x7f110865, AFLambdaS417S0000000_4.get$arr$(42));
                        }
                        duxAlertDialogBuilder.cancelable(false);
                        final String str5 = str3;
                        DialogInterface.OnShowListener onShowListener = new DialogInterface.OnShowListener() { // from class: X.0VML
                            @Override // android.content.DialogInterface.OnShowListener
                            public final void onShow(DialogInterface dialogInterface) {
                                Lazy lazy2 = GuideBindPhoneManager.LIZ;
                                GuideBindPhoneManager.LJFF(str5, "show");
                                String scene2 = str5;
                                Intrinsics.checkNotNullParameter(scene2, "scene");
                                String[] stringArray = GuideBindPhoneManager.LJ().getStringArray(GuideBindPhoneManager.LIZLLL(), new String[0]);
                                Intrinsics.checkNotNullExpressionValue(stringArray, "getStringArray(...)");
                                ArrayList arrayList = new ArrayList(stringArray.length);
                                for (String str6 : stringArray) {
                                    Intrinsics.checkNotNull(str6);
                                    arrayList.add(Long.valueOf(Long.parseLong(str6)));
                                }
                                List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList);
                                mutableList.add(Long.valueOf(System.currentTimeMillis()));
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("current scene = ");
                                sb.append(scene2);
                                sb.append(" show arrays ");
                                sb.append(mutableList);
                                AccountLog.LIZJ("GuideBindPhoneManager", StringBuilderCache.release(sb));
                                Keva kevaLJ = GuideBindPhoneManager.LJ();
                                String strLIZLLL = GuideBindPhoneManager.LIZLLL();
                                ArrayList arrayList2 = new ArrayList();
                                for (Object obj : mutableList) {
                                    if (!GuideBindPhoneManager.LIZIZ(((Number) obj).longValue(), GuideBindPhoneManager.LJ.LIZIZ() * GuideBindPhoneManager.LIZJ)) {
                                        arrayList2.add(obj);
                                    }
                                }
                                ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10));
                                Iterator it = arrayList2.iterator();
                                while (it.hasNext()) {
                                    arrayList3.add(String.valueOf(((Number) it.next()).longValue()));
                                }
                                kevaLJ.storeStringArray(strLIZLLL, (String[]) arrayList3.toArray(new String[0]));
                                Keva kevaLJ2 = GuideBindPhoneManager.LJ();
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("key_last_show_time_");
                                String strLIZLLL2 = C800460VLl.LIZLLL();
                                Intrinsics.checkNotNullExpressionValue(strLIZLLL2, "getCurUserId(...)");
                                sb2.append(strLIZLLL2);
                                kevaLJ2.storeLong(StringBuilderCache.release(sb2), System.currentTimeMillis());
                                Keva kevaLJ3 = GuideBindPhoneManager.LJ();
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append(scene2);
                                sb3.append('_');
                                String strLIZLLL3 = C800460VLl.LIZLLL();
                                Intrinsics.checkNotNullExpressionValue(strLIZLLL3, "getCurUserId(...)");
                                sb3.append(strLIZLLL3);
                                kevaLJ3.storeLong(StringBuilderCache.release(sb3), System.currentTimeMillis());
                            }
                        };
                        duxAlertDialogBuilder.getClass();
                        duxAlertDialogBuilder.LIZIZ = onShowListener;
                        duxAlertDialogBuilder.onDismiss(new DialogInterface.OnDismissListener() { // from class: X.0VMM
                            @Override // android.content.DialogInterface.OnDismissListener
                            public final void onDismiss(DialogInterface dialogInterface) {
                                Lazy lazy2 = GuideBindPhoneManager.LIZ;
                                GuideBindPhoneManager.LJI = false;
                            }
                        });
                        DuxAlertDialog duxAlertDialogBuild = duxAlertDialogBuilder.build();
                        duxAlertDialogBuild.setCanceledOnTouchOutside(false);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(duxAlertDialogBuild);
                    }
                });
                return Unit.INSTANCE;
            }
        }.invoke();
    }
}
