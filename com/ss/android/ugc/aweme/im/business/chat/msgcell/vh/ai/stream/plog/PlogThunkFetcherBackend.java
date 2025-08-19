package com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.ai.stream.plog;

import X.C1746610vRY;
import X.C1746690vRg;
import X.C1746710vRi;
import X.C1G2P;
import X.C1G2Q;
import X.InterfaceC1746810vRs;
import Y.AConsumerS121S0100000_34;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.business.chat.root.roomapi.ChatRoomApiUtil;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class PlogThunkFetcherBackend implements C1G2Q {
    public final String LIZ;
    public final InterfaceC1746810vRs LIZIZ;
    public Disposable LIZJ;
    public C1G2P LIZLLL;
    public int LJ;

    @Override // X.C1G2Q
    public final void onComplete() {
        this.LIZIZ.onComplete();
    }

    @Override // X.C1G2Q
    public final void LIZ(Throwable tr) {
        Intrinsics.checkNotNullParameter(tr, "tr");
        this.LIZIZ.onFailed(tr);
    }

    public PlogThunkFetcherBackend(String taskId, C1746710vRi observer) {
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        Intrinsics.checkNotNullParameter(observer, "observer");
        this.LIZ = taskId;
        this.LIZIZ = observer;
    }

    @Override // X.C1G2Q
    public final void LIZIZ(String field, String str) {
        Intrinsics.checkNotNullParameter(field, "field");
        if (Intrinsics.areEqual(field, "data") && this.LIZJ != null) {
            try {
                this.LJ++;
                C1746690vRg c1746690vRg = (C1746690vRg) GsonUtil.LIZ(str, C1746690vRg.class);
                List<C1746610vRY> listLJFF = c1746690vRg.LJFF();
                if (listLJFF != null) {
                    Iterator<T> it = listLJFF.iterator();
                    while (it.hasNext()) {
                        ((C1746610vRY) it.next()).LIZLLL();
                    }
                }
                this.LIZIZ.LIZ(c1746690vRg, this.LJ);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.msgcell.vh.ai.str7.plog.PlogThunkFetcherBackend", "onex", "java/lang/Exception", ProfileManager.VERSION);
                this.LIZIZ.onFailed(e);
            }
        }
    }

    public final void LIZJ(int i, int i2, int i3, boolean z) {
        this.LIZJ = ChatRoomApiUtil.LIZ.fetchPlogMessageStream(this.LIZ, i2, i3, i, z).subscribeOn(Schedulers.io()).doOnError(new AConsumerS121S0100000_34(new ALambdaS918S0100000_34(this, 637), 59)).onErrorResumeNext(Observable.empty()).subscribe(new AConsumerS121S0100000_34(new ALambdaS918S0100000_34(this, 638), 59));
    }
}
