package com.ss.android.ugc.push.permission_dialog.pushnotification;

import X.C1105140ekv;
import X.C1105170eky;
import X.C962840b3P;
import X.C970070bF4;
import android.content.Context;
import android.widget.Toast;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.innerpush.api.handler.IInnerPushHandler;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS107S1200000_25;
import kotlin.jvm.internal.ALambdaS153S1200000_25;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes19.dex */
public final class RewardPushNotification extends BasePushNotification<C1105170eky> implements IInnerPushHandler {
    public final String TAG;
    public final Function1<String, Unit> dismissCallback;

    private final float getRewardAmount(C1105170eky c1105170eky) {
        int iIntValue;
        List<C1105140ekv> listLIZJ;
        C1105140ekv c1105140ekv;
        Integer numLIZ;
        if (c1105170eky != null && (listLIZJ = c1105170eky.LIZJ()) != null && (c1105140ekv = listLIZJ.get(0)) != null && (numLIZ = c1105140ekv.LIZ()) != null) {
            iIntValue = numLIZ.intValue();
        } else {
            iIntValue = -1;
        }
        return iIntValue / 100;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public RewardPushNotification(Context context, Function1<? super String, Unit> function1) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.dismissCallback = function1;
        this.TAG = "RewardPushNotification";
    }

    private final String updateTitle(String str, float f) {
        StringBuilder sb = new StringBuilder();
        if (str.length() > 0 && f > 0.0f) {
            jointAmount(sb, str, f);
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    @Override // com.ss.android.ugc.push.permission_dialog.pushnotification.BasePushNotification
    public void preShowNotification(C1105170eky c1105170eky, String taskName) {
        C970070bF4 c970070bF4LIZIZ;
        String strLIZIZ;
        Intrinsics.checkNotNullParameter(taskName, "taskName");
        if (c1105170eky != null && (c970070bF4LIZIZ = c1105170eky.LIZIZ()) != null && (strLIZIZ = c970070bF4LIZIZ.LIZIZ()) != null) {
            BasePushNotification.setDownloadTimeout$default(this, 0L, new ALambdaS153S1200000_25(this, c1105170eky, taskName, 15), 1, null);
            downloadIconAndShow(strLIZIZ, new ALambdaS107S1200000_25(this, c1105170eky, taskName, 17));
        }
    }

    @Override // com.ss.android.ugc.push.permission_dialog.pushnotification.BasePushNotification
    public boolean analysisParams(final C1105170eky c1105170eky, final String taskName) {
        String strLIZIZ;
        String strLIZLLL;
        String strLIZJ;
        String strLIZ;
        boolean zIsEmpty;
        String strLIZIZ2;
        C962840b3P c962840b3PLIZ;
        C962840b3P c962840b3PLIZ2;
        Intrinsics.checkNotNullParameter(taskName, "taskName");
        if (c1105170eky == null) {
            return false;
        }
        if (StringUtilsKt.isNonNullOrEmpty(c1105170eky.LIZLLL())) {
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "RewardPushNotification_analysisParams");
            transmitHandler.post(new Runnable() { // from class: X.0elZ
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    int iIntValue;
                    C1105140ekv c1105140ekv;
                    Integer numLIZ;
                    C1105140ekv c1105140ekv2;
                    Integer numLIZIZ;
                    int iIntValue2 = 0;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(this.a.getContext(), c1105170eky.LIZLLL(), 0));
                    List<C1105140ekv> listLIZJ = c1105170eky.LIZJ();
                    if (listLIZJ != null && (c1105140ekv2 = listLIZJ.get(0)) != null && (numLIZIZ = c1105140ekv2.LIZIZ()) != null) {
                        iIntValue = numLIZIZ.intValue();
                    } else {
                        iIntValue = 0;
                    }
                    List<C1105140ekv> listLIZJ2 = c1105170eky.LIZJ();
                    if (listLIZJ2 != null && (c1105140ekv = listLIZJ2.get(0)) != null && (numLIZ = c1105140ekv.LIZ()) != null) {
                        iIntValue2 = numLIZ.intValue();
                    }
                    C1105530elY.LIZIZ(iIntValue, iIntValue2, "toast", taskName, "");
                }
            });
            ALog.i(this.TAG, "analysisParams return toast");
            return false;
        }
        C970070bF4 c970070bF4LIZIZ = c1105170eky.LIZIZ();
        String str = "";
        if (c970070bF4LIZIZ == null || (c962840b3PLIZ2 = c970070bF4LIZIZ.LIZ()) == null || (strLIZIZ = c962840b3PLIZ2.LIZIZ()) == null) {
            strLIZIZ = "";
        }
        C970070bF4 c970070bF4LIZIZ2 = c1105170eky.LIZIZ();
        if (c970070bF4LIZIZ2 == null || (strLIZLLL = c970070bF4LIZIZ2.LIZLLL()) == null) {
            strLIZLLL = "";
        }
        String strUpdateTitle = updateTitle(strLIZLLL, getRewardAmount(c1105170eky));
        C970070bF4 c970070bF4LIZIZ3 = c1105170eky.LIZIZ();
        if (c970070bF4LIZIZ3 == null || (strLIZJ = c970070bF4LIZIZ3.LIZJ()) == null) {
            strLIZJ = "";
        }
        String strUpdateTitle2 = updateTitle(strLIZJ, getRewardAmount(c1105170eky));
        C970070bF4 c970070bF4LIZIZ4 = c1105170eky.LIZIZ();
        if (c970070bF4LIZIZ4 == null || (c962840b3PLIZ = c970070bF4LIZIZ4.LIZ()) == null || (strLIZ = c962840b3PLIZ.LIZ()) == null) {
            strLIZ = "";
        }
        C970070bF4 c970070bF4LIZIZ5 = c1105170eky.LIZIZ();
        if (c970070bF4LIZIZ5 != null && (strLIZIZ2 = c970070bF4LIZIZ5.LIZIZ()) != null) {
            str = strLIZIZ2;
        }
        List<C1105140ekv> listLIZJ = c1105170eky.LIZJ();
        if (listLIZJ != null) {
            zIsEmpty = listLIZJ.isEmpty();
        } else {
            zIsEmpty = true;
        }
        if (strLIZIZ.length() != 0 && strUpdateTitle.length() != 0 && strUpdateTitle2.length() != 0 && strLIZ.length() != 0 && str.length() != 0 && !zIsEmpty) {
            ALog.i(this.TAG, "can show is true");
            return true;
        }
        ALog.i(this.TAG, "can show is false");
        return false;
    }

    private final void jointAmount(StringBuilder sb, String str, float f) {
        int iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) str, '{', 0, false, 6, (Object) null);
        int iIndexOf$default2 = StringsKt__StringsKt.indexOf$default((CharSequence) str, '}', 0, false, 6, (Object) null);
        if (iIndexOf$default != -1 && iIndexOf$default2 != -1 && iIndexOf$default < iIndexOf$default2) {
            String strSubstring = str.substring(0, iIndexOf$default);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            sb.append(strSubstring);
            sb.append(f);
            String strSubstring2 = str.substring(iIndexOf$default2 + 1, str.length());
            Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
            sb.append(strSubstring2);
            return;
        }
        sb.append(str);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0022 A[PHI: r12
      0x0022: PHI (r12v5 java.lang.String) = (r12v0 java.lang.String), (r12v6 java.lang.String) binds: [B:11:0x0020, B:9:0x001d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x002e A[PHI: r12
      0x002e: PHI (r12v1 java.lang.String) = (r12v0 java.lang.String), (r12v5 java.lang.String), (r12v5 java.lang.String) binds: [B:11:0x0020, B:13:0x0026, B:15:0x002c] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.ss.android.ugc.push.permission_dialog.pushnotification.BasePushNotification
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void showNotification(X.C1105170eky r23, android.graphics.drawable.BitmapDrawable r24, java.lang.String r25) {
        /*
            r22 = this;
            java.lang.String r0 = "taskName"
            r7 = r25
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.lang.String r4 = ""
            r0 = r23
            if (r0 == 0) goto L1f
            X.0bF4 r1 = r0.LIZIZ()
            if (r1 == 0) goto L1f
            X.0b3P r1 = r1.LIZ()
            if (r1 == 0) goto L1f
            java.lang.String r12 = r1.LIZIZ()
            if (r12 != 0) goto L22
        L1f:
            r12 = r4
            if (r0 == 0) goto L2e
        L22:
            X.0bF4 r1 = r0.LIZIZ()
            if (r1 == 0) goto L2e
            java.lang.String r3 = r1.LIZLLL()
            if (r3 != 0) goto L2f
        L2e:
            r3 = r4
        L2f:
            r1 = r22
            float r2 = r1.getRewardAmount(r0)
            java.lang.String r9 = r1.updateTitle(r3, r2)
            if (r0 == 0) goto L47
            X.0bF4 r2 = r0.LIZIZ()
            if (r2 == 0) goto L47
            java.lang.String r3 = r2.LIZJ()
            if (r3 != 0) goto L48
        L47:
            r3 = r4
        L48:
            float r2 = r1.getRewardAmount(r0)
            java.lang.String r10 = r1.updateTitle(r3, r2)
            if (r0 == 0) goto L64
            X.0bF4 r2 = r0.LIZIZ()
            if (r2 == 0) goto L64
            X.0b3P r2 = r2.LIZ()
            if (r2 == 0) goto L64
            java.lang.String r11 = r2.LIZ()
            if (r11 != 0) goto L65
        L64:
            r11 = r4
        L65:
            java.util.concurrent.atomic.AtomicBoolean r2 = r1.isFirstShow()
            r15 = 0
            boolean r2 = r2.getAndSet(r15)
            if (r2 != 0) goto L78
            java.lang.String r1 = r1.TAG
            java.lang.String r0 = "showNotification is not first"
            com.ss.android.agilelogger.ALog.i(r1, r0)
            return
        L78:
            r13 = r24
            r8 = r1
            X.0X1P r6 = r8.buildDuxPush(r9, r10, r11, r12, r13)
            com.ss.android.ugc.push.permission_dialog.pushnotification.CommonPushContent r8 = new com.ss.android.ugc.push.permission_dialog.pushnotification.CommonPushContent
            kotlin.jvm.internal.ALambdaS201S1100000_25 r5 = new kotlin.jvm.internal.ALambdaS201S1100000_25
            r2 = 24
            r5.<init>(r0, r7, r2)
            kotlin.jvm.internal.ALambdaS42S2200000_25 r4 = new kotlin.jvm.internal.ALambdaS42S2200000_25
            r14 = 4
            r9 = r4
            r10 = r12
            r11 = r1
            r12 = r0
            r13 = r7
            r9.<init>(r10, r11, r12, r13, r14)
            kotlin.jvm.internal.ALambdaS107S1200000_25 r3 = new kotlin.jvm.internal.ALambdaS107S1200000_25
            r2 = 18
            r3.<init>(r0, r7, r1, r2)
            r8.<init>(r5, r4, r3, r6)
            com.ss.android.ugc.aweme.innerpush.api.model.InnerPushConfig r7 = new com.ss.android.ugc.aweme.innerpush.api.model.InnerPushConfig
            com.ss.android.ugc.push.permission_dialog.pushnotification.CommonPushWidget r9 = new com.ss.android.ugc.push.permission_dialog.pushnotification.CommonPushWidget
            android.content.Context r2 = r1.getContext()
            r9.<init>(r2)
            java.lang.String r10 = "ug_push_reward"
            com.ss.android.ugc.aweme.innerpush.api.request.InnerPushPriority r11 = com.ss.android.ugc.aweme.innerpush.api.request.InnerPushPriority.Priority60
            r12 = 5000(0x1388, float:7.006E-42)
            r13 = 1
            com.ss.android.ugc.aweme.innerpush.api.request.KickInnerPushPolicy r14 = com.ss.android.ugc.aweme.innerpush.api.request.KickInnerPushPolicy.None
            r16 = 1
            r18 = 180000(0x2bf20, float:2.52234E-40)
            r19 = 30
            r2 = 359(0x167, float:5.03E-43)
            kotlin.jvm.internal.AFLambdaS346S0000000_48 r2 = kotlin.jvm.internal.AFLambdaS346S0000000_48.get$arr$(r2)
            kotlin.jvm.internal.AFLambdaS346S0000000_48 r2 = (kotlin.jvm.internal.AFLambdaS346S0000000_48) r2
            r17 = r15
            r20 = r15
            r21 = r2
            r7.<init>(r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21)
            java.lang.String r4 = r1.TAG
            java.lang.StringBuilder r3 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r2 = "im show LocalInnerPushinfo is "
            r3.append(r2)
            java.lang.String r0 = com.ss.android.ugc.aweme.utils.FormatExtensionKtKt.toJSONString(r0)
            r3.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r3)
            com.ss.android.agilelogger.ALog.i(r4, r0)
            com.ss.android.ugc.aweme.innerpush.api.IInnerPushService r0 = com.ss.android.ugc.aweme.innerpush.services.InnerPushService.createIInnerPushServicebyMonsterPlugin(r15)
            r0.showLocalInnerPush(r7, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.push.permission_dialog.pushnotification.RewardPushNotification.showNotification(X.0eky, android.graphics.drawable.BitmapDrawable, java.lang.String):void");
    }
}
