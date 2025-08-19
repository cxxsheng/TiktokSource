package com.ss.android.ugc.aweme.account.business.prefetchphone;

import X.C0VEJ;
import X.C0VIV;
import X.C797780VBd;
import X.InterfaceC799770VIu;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.bean.OneLoginPhoneBean;
import com.ss.android.ugc.aweme.account.business.prefetchphone.PrefetchPhoneService;
import com.ss.android.ugc.aweme.account.business.prefetchphone.SimStateChangedReceiver;
import com.ss.android.ugc.aweme.account.log.AccountLog;
import com.ss.android.ugc.aweme.account.utils.AccountIntegratedLoginUtils;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class SimStateChangedReceiver extends BroadcastReceiver {
    public static final Object LIZIZ = new Object();
    public static final AtomicBoolean LIZJ = new AtomicBoolean(false);
    public static final AtomicBoolean LIZLLL = new AtomicBoolean(false);
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(244));
    public AsyncContext _async_context;

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        boolean zReplay = CallbackContextCarrier.replay(this._async_context);
        try {
            LIZ(context, intent);
        } finally {
            CallbackContextCarrier.restore(zReplay);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x00a4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(android.content.Context r12, android.content.Intent r13) {
        /*
            r11 = this;
            com.ss.android.ugc.aweme.simradar.lancet.AudioManagerLancet.dealWithVolumeChangedActionReceive(r13)
            com.ss.android.ugc.aweme.simradar.lancet.LocationManagerLancet.dealWithLocationEnableChanged(r13)
            com.bytedance.ies.ugc.appcontext.AppMonitor r0 = com.bytedance.ies.ugc.appcontext.AppMonitor.INSTANCE
            boolean r0 = r0.isAppBackground()
            if (r0 != 0) goto La9
            if (r13 == 0) goto La3
            java.util.List<java.lang.String> r1 = com.ss.android.ugc.aweme.lancet.JatoBoostLancet.ignoreActionList
            java.lang.String r0 = r13.getAction()
            boolean r0 = r1.contains(r0)
            if (r0 != 0) goto L27
            java.lang.String r0 = "onBroadcastReceiverReceive"
            boolean r0 = com.ss.android.ugc.aweme.lancet.JatoBoostLancet.isEnable(r0)
            if (r0 == 0) goto L27
            com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper.onReceiverReceive()
        L27:
            java.lang.String r1 = r13.getAction()
            java.lang.String r0 = "android.intent.action.SIM_STATE_CHANGED"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto La3
            if (r12 == 0) goto La3
            java.lang.String r0 = "phone"
            java.lang.Object r7 = r12.getSystemService(r0)
            java.lang.String r0 = "null cannot be cast to non-null type android.telephony.TelephonyManager"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r7, r0)
            android.telephony.TelephonyManager r7 = (android.telephony.TelephonyManager) r7
            r1 = 102048(0x18ea0, float:1.43E-40)
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r1, r7)
            r2 = 0
            if (r0 != 0) goto La4
            java.lang.Object[] r8 = new java.lang.Object[r2]
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r1, r7, r8)
            if (r0 != 0) goto La4
            com.bytedance.helios.statichook.api.HeliosApiHook r3 = new com.bytedance.helios.statichook.api.HeliosApiHook
            r3.<init>()
            com.bytedance.helios.statichook.api.ExtraInfo r10 = new com.bytedance.helios.statichook.api.ExtraInfo
            java.lang.String r0 = "()I"
            r10.<init>(r2, r0)
            r0 = -284455522(0xffffffffef0b8d9e, float:-4.318962E28)
            r10.setHashTokenValue(r0)
            r10.psm = r2
            r4 = 102048(0x18ea0, float:1.43E-40)
            java.lang.String r5 = "android/telephony/TelephonyManager"
            java.lang.String r6 = "getSimState"
            java.lang.String r9 = "int"
            com.bytedance.helios.statichook.api.Result r1 = r3.preInvoke(r4, r5, r6, r7, r8, r9, r10)
            boolean r0 = r1.isIntercept()
            if (r0 == 0) goto La4
            java.lang.Object r0 = r1.getReturnValue()
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r1 = r0.intValue()
        L85:
            r0 = 5
            if (r1 != r0) goto Lad
            java.util.concurrent.atomic.AtomicBoolean r1 = com.ss.android.ugc.aweme.account.business.prefetchphone.SimStateChangedReceiver.LIZLLL
            boolean r0 = r1.get()
            if (r0 == 0) goto La3
            r1.set(r2)
            r0 = 6000(0x1770, double:2.9644E-320)
            bolts.Task r2 = bolts.Task.delay(r0)
            Y.AContinuationS668S0100000_19 r1 = new Y.AContinuationS668S0100000_19
            r0 = 12
            r1.<init>(r11, r0)
            r2.continueWith(r1)
        La3:
            return
        La4:
            int r1 = r7.getSimState()
            goto L85
        La9:
            if (r13 == 0) goto La3
            goto L27
        Lad:
            java.util.concurrent.atomic.AtomicBoolean r1 = com.ss.android.ugc.aweme.account.business.prefetchphone.SimStateChangedReceiver.LIZLLL
            r0 = 1
            r1.set(r0)
            kotlin.Lazy<com.ss.android.ugc.aweme.account.business.prefetchphone.PrefetchPhoneService> r0 = com.ss.android.ugc.aweme.account.business.prefetchphone.PrefetchPhoneService.LJII
            com.ss.android.ugc.aweme.account.business.prefetchphone.PrefetchPhoneService r3 = X.C0VEJ.LIZ()
            r3.getClass()
            java.lang.String r1 = "PrefetchPhone"
            java.lang.String r0 = "PrefetchPhoneService invalidateMaskPhoneInfo"
            com.ss.android.ugc.aweme.account.log.AccountLog.LIZJ(r1, r0)
            X.0VBd r0 = r3.LIZLLL
            r0.LIZIZ = r2
            com.ss.android.ugc.aweme.account.business.login.OneKeyLoginPhoneInfoKeva.LIZ()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.account.business.prefetchphone.SimStateChangedReceiver.LIZ(android.content.Context, android.content.Intent):void");
    }

    public final void LIZIZ(final String successFrom, final Function1<? super C797780VBd, Unit> function1, boolean z) {
        Intrinsics.checkNotNullParameter(successFrom, "successFrom");
        if (z) {
            synchronized (LIZIZ) {
            }
        }
        AtomicBoolean atomicBoolean = LIZJ;
        if (!atomicBoolean.get()) {
            Lazy<PrefetchPhoneService> lazy = PrefetchPhoneService.LJII;
            if (!C0VEJ.LIZ().LJ()) {
                InterfaceC799770VIu interfaceC799770VIu = (InterfaceC799770VIu) this.LIZ.getValue();
                if (interfaceC799770VIu != null) {
                    atomicBoolean.set(true);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("SimStateChangedReceiver prefetchPhoneInfo Start: from = ");
                    sb.append(successFrom);
                    sb.append(" alreadyRetryTime = ");
                    sb.append(0);
                    AccountLog.LIZJ("PrefetchPhone", StringBuilderCache.release(sb));
                    interfaceC799770VIu.LIZJ(successFrom, new C0VIV() { // from class: X.0VBt
                        @Override // X.C0VIV
                        public final void LIZ(Bundle bundle) {
                            String string;
                            SimStateChangedReceiver.LIZJ.set(false);
                            String string2 = null;
                            if (bundle != null) {
                                string = bundle.getString("security_phone");
                            } else {
                                string = null;
                            }
                            if (StringUtilsKt.isNonNullOrEmpty(string)) {
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("SimStateChangedReceiver prefetchPhoneInfo onSuccess: from = ");
                                sb2.append(successFrom);
                                sb2.append(", alreadyRetryTimes = ");
                                sb2.append(0);
                                AccountLog.LIZJ("PrefetchPhone", StringBuilderCache.release(sb2));
                                if (bundle != null) {
                                    string2 = bundle.getString("carrier_from");
                                }
                                OneLoginPhoneBean oneLoginPhoneBean = new OneLoginPhoneBean(string, string2, C0V8Q.LIZIZ(string2));
                                Lazy<PrefetchPhoneService> lazy2 = PrefetchPhoneService.LJII;
                                C0VEJ.LIZ().LJFF(oneLoginPhoneBean, successFrom, 0);
                                Function1<C797780VBd, Unit> function12 = function1;
                                if (function12 != null) {
                                    function12.invoke(C0VEJ.LIZ().LIZLLL);
                                }
                                PrefetchPhoneService prefetchPhoneServiceLIZ = C0VEJ.LIZ();
                                String strLIZIZ = C0VEJ.LIZIZ(successFrom);
                                prefetchPhoneServiceLIZ.getClass();
                                PrefetchPhoneService.LJI(0, 0, strLIZIZ, "");
                            }
                        }

                        @Override // X.C0VIV
                        public final void LJ(C0V1C c0v1c) {
                            String str;
                            String str2;
                            SimStateChangedReceiver.LIZJ.set(false);
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("SimStateChangedReceiver prefetchPhoneInfo onError: \n\t from = ");
                            sb2.append(successFrom);
                            sb2.append(" errCode = ");
                            String str3 = null;
                            if (c0v1c != null) {
                                str = c0v1c.LIZJ;
                            } else {
                                str = null;
                            }
                            sb2.append(str);
                            sb2.append(" rawResult = ");
                            if (c0v1c != null) {
                                str2 = c0v1c.LIZLLL;
                            } else {
                                str2 = null;
                            }
                            sb2.append(str2);
                            sb2.append(" alreadyRetryTime = ");
                            sb2.append(0);
                            sb2.append(" platformErrorCode = ");
                            if (c0v1c != null) {
                                str3 = c0v1c.LIZJ;
                            }
                            sb2.append(str3);
                            AccountLog.LIZJ("PrefetchPhone", StringBuilderCache.release(sb2));
                        }
                    });
                    AccountIntegratedLoginUtils.LJI("cold_start");
                    return;
                }
                return;
            }
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("SimStateChangedReceiver prefetchPhoneInfo from = ");
        sb2.append(successFrom);
        sb2.append(" : Do not prefetch phone because : isValidate = ");
        Lazy<PrefetchPhoneService> lazy2 = PrefetchPhoneService.LJII;
        sb2.append(C0VEJ.LIZ().LJ());
        sb2.append(" or isPrefetching = ");
        sb2.append(atomicBoolean);
        sb2.append(" or alreadyRetryTime = ");
        sb2.append(0);
        AccountLog.LIZJ("PrefetchPhone", StringBuilderCache.release(sb2));
    }
}
