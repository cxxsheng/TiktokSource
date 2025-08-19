package com.bytedance.android.livesdk.popup.manager;

import X.C1E2P;
import X.C1FXW;
import X.C1FXX;
import X.InterfaceC2312521FXb;
import Y.AComparatorS72S0000000_19;
import Y.AConsumerS137S0100000_50;
import android.content.Context;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.livesdk.popup.manager.LivePopupInfo;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import io.reactivex.disposables.CompositeDisposable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.PriorityQueue;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS348S0000000_50;
import kotlin.jvm.internal.ALambdaS522S0200000_50;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class LivePopupWindowManager {
    public static final Lazy<LivePopupWindowManager> LIZLLL = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) AFLambdaS348S0000000_50.get$arr$(ReportExperiment.MASK_REPORT));
    public final CompositeDisposable LIZ = new CompositeDisposable();
    public final PriorityQueue<LivePopupInfo> LIZIZ = new PriorityQueue<>(11, new AComparatorS72S0000000_19(9));
    public final List<C1FXW> LIZJ = new ArrayList();

    public final void LIZJ() {
        this.LIZ.clear();
        Iterator<LivePopupInfo> it = this.LIZIZ.iterator();
        while (it.hasNext()) {
            it.next().LIZ(LivePopupInfo.State.DISMISSED);
        }
        this.LIZIZ.clear();
        Iterator it2 = ((ArrayList) this.LIZJ).iterator();
        while (it2.hasNext()) {
            ((C1FXW) it2.next()).LIZJ(this);
        }
        ((ArrayList) this.LIZJ).clear();
    }

    public final void LIZLLL() {
        LivePopupInfo livePopupInfoPeek = this.LIZIZ.peek();
        if (livePopupInfoPeek != null && livePopupInfoPeek.LJ.c == LivePopupInfo.State.WAITING) {
            List<C1FXW> list = this.LIZJ;
            if (!(list instanceof Collection) || !((ArrayList) list).isEmpty()) {
                Iterator it = ((ArrayList) list).iterator();
                while (it.hasNext()) {
                    if (!((C1FXW) it.next()).LIZ(livePopupInfoPeek)) {
                        return;
                    }
                }
            }
            livePopupInfoPeek.LIZ(LivePopupInfo.State.SHOWING);
        }
    }

    public final void LIZIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZIZ.clear();
        List<C1FXW> list = this.LIZJ;
        if (new SettingKey<Boolean>() { // from class: X.12Bd
            {
                Boolean bool = Boolean.TRUE;
                String[] strArr = {"true:开启", "false:关闭"};
            }
        }.getValue().booleanValue()) {
            ((ArrayList) list).add(new C1E2P(context));
        }
        ((ArrayList) list).add(DialogAndTipManagerStrategy.a);
        Iterator<C1FXW> it = this.LIZJ.iterator();
        while (it.hasNext()) {
            it.next().LIZIZ(this);
        }
    }

    public final LivePopupInfo LIZ(LivePopupWindow popup, InterfaceC2312521FXb showParams, C1FXX c1fxx) {
        Intrinsics.checkNotNullParameter(popup, "popup");
        Intrinsics.checkNotNullParameter(showParams, "showParams");
        LivePopupInfo livePopupInfo = new LivePopupInfo(popup, showParams, c1fxx);
        if (popup.LIZIZ == 10) {
            LivePopupInfo livePopupInfoPeek = this.LIZIZ.peek();
            if (livePopupInfoPeek != null) {
                livePopupInfoPeek.LIZ(LivePopupInfo.State.DISMISSED);
            }
            RxUtilKt.LIZIZ(livePopupInfo.LJ.subscribe(new AConsumerS137S0100000_50((Function1) new ALambdaS522S0200000_50(livePopupInfo, this, 14), 11)), this.LIZ);
            livePopupInfo.LIZ(LivePopupInfo.State.SHOWING);
            return livePopupInfo;
        }
        this.LIZIZ.add(livePopupInfo);
        RxUtilKt.LIZIZ(livePopupInfo.LJ.subscribe(new AConsumerS137S0100000_50((Function1) new ALambdaS522S0200000_50(livePopupInfo, this, 14), 11)), this.LIZ);
        LIZLLL();
        return livePopupInfo;
    }
}
