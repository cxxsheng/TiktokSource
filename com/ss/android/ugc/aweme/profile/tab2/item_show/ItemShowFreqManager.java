package com.ss.android.ugc.aweme.profile.tab2.item_show;

import X.AnonymousClass0214;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.experiment.ProfileVisibleItemScrollSettings;
import com.ss.android.ugc.aweme.experiment.ProfileVisibleItemSettings;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class ItemShowFreqManager {
    public final TransmitHandler LIZ;
    public final Lazy LIZIZ;
    public final AnonymousClass0214 LIZJ;

    public ItemShowFreqManager() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "ItemShowFreqManager_<init>_handler");
        this.LIZ = transmitHandler;
        this.LIZIZ = LazyKt__LazyJVMKt.lazy((ItemShowFreqManager$period$2) new Function0<Long>() { // from class: com.ss.android.ugc.aweme.profile.tab2.item_show.ItemShowFreqManager$period$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Long invoke() {
                Lazy lazy = ProfileVisibleItemScrollSettings.LIZ;
                return Long.valueOf(((Number) ProfileVisibleItemScrollSettings.LIZ.getValue()).longValue());
            }
        });
        this.LIZJ = new AnonymousClass0214();
    }

    public final void LIZ(Function0<Unit> r) {
        Intrinsics.checkNotNullParameter(r, "r");
        if (ProfileVisibleItemSettings.LIZ() && ((Number) this.LIZIZ.getValue()).longValue() > 0) {
            QmiHandler.removeCallbacks2(this.LIZ, this.LIZJ);
            AnonymousClass0214 anonymousClass0214 = this.LIZJ;
            anonymousClass0214.a = r;
            this.LIZ.postDelayed(anonymousClass0214, ((Number) this.LIZIZ.getValue()).longValue());
            return;
        }
        r.invoke();
    }
}
