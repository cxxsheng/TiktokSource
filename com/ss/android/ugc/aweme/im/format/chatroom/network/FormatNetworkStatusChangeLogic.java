package com.ss.android.ugc.aweme.im.format.chatroom.network;

import X.C438100Gzt;
import X.C453660Hjt;
import X.InterfaceC1728110uxi;
import X.InterfaceC438110Gzu;
import android.content.Context;
import android.content.IntentFilter;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.rips2.RipsServiceLogic;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class FormatNetworkStatusChangeLogic extends RipsServiceLogic implements InterfaceC438110Gzu {
    public final MutableLiveData<Integer> c;
    public final C438100Gzt d;

    @Override // com.ss.android.ugc.aweme.rips2.RipsServiceLogic, X.InterfaceC1738350vEE
    public final void onCreate() {
        super.onCreate();
        C438100Gzt c438100Gzt = this.d;
        Context context = (Context) getInjectionAware().get(Context.class, null);
        c438100Gzt.getClass();
        c438100Gzt.LIZ = new WeakReference<>(context);
        if (context != null) {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(context, c438100Gzt, intentFilter);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.for.ch.n.for23", "bi", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            }
        }
        c438100Gzt.LIZIZ = C453660Hjt.LIZ(context, "bpea-format_formatplayfragment_get_network_type");
        ((ArrayList) this.d.LIZJ).add(new WeakReference(this));
    }

    @Override // com.ss.android.ugc.aweme.rips2.RipsServiceLogic
    public final void onDestroy() {
        super.onDestroy();
        C438100Gzt c438100Gzt = this.d;
        Iterator it = ((ArrayList) c438100Gzt.LIZJ).iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Reference reference = (Reference) it.next();
            if (reference != null && reference.get() == this) {
                ((ArrayList) c438100Gzt.LIZJ).remove(reference);
                break;
            }
        }
        C438100Gzt c438100Gzt2 = this.d;
        WeakReference<Context> weakReference = c438100Gzt2.LIZ;
        if (weakReference != null && weakReference.get() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_unregisterReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_unregisterReceiver(c438100Gzt2.LIZ.get(), c438100Gzt2);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.for.ch.n.for23", "unbi", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FormatNetworkStatusChangeLogic(InterfaceC1728110uxi ripsContext) {
        super(ripsContext, ripsContext.LJI());
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        this.c = new MutableLiveData<>();
        this.d = new C438100Gzt();
    }

    @Override // X.InterfaceC438110Gzu
    public final void LJIILJJIL(int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onNetworkTypeChange networkType is ");
        sb.append(i);
        IMLog.i("FormatDeleteHistoryLogic", StringBuilderCache.release(sb));
        this.c.postValue(Integer.valueOf(i));
    }
}
