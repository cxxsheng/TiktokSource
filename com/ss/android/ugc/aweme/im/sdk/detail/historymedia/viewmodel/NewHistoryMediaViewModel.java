package com.ss.android.ugc.aweme.im.sdk.detail.historymedia.viewmodel;

import X.AbstractC1714740uc9;
import X.C0IRJ;
import X.C1748690vUu;
import X.C575280MaZ;
import X.InterfaceC1731510v3C;
import X.InterfaceC1731560v3H;
import X.RunnableC1731490v3A;
import X.RunnableC1731500v3B;
import Y.ACallableS63S0300000_34;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import bolts.Task;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.abtest.IMWeakNetWorkOptExp;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class NewHistoryMediaViewModel extends BaseHistoryMediaViewModel implements InterfaceC1731560v3H, InterfaceC1731510v3C {
    public static final /* synthetic */ int B = 0;

    /* renamed from: t, reason: collision with root package name */
    public long f10680t;
    public int u;
    public Message w;
    public final Lazy r = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 903));
    public final Set<Message> s = new LinkedHashSet();
    public String v = "";
    public boolean x = true;
    public final Function1<String, Unit> y = new ALambdaS918S0100000_34(this, 842);
    public final RunnableC1731500v3B z = new RunnableC1731500v3B(this);
    public final RunnableC1731490v3A A = new RunnableC1731490v3A(this);

    @Override // com.ss.android.ugc.aweme.im.sdk.detail.historymedia.viewmodel.BaseHistoryMediaViewModel, com.ss.android.ugc.aweme.im.sdk.chatprofile.viewmodel.BaseMediaViewModel, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chatprofile.viewmodel.BaseMediaViewModel
    public final AbstractC1714740uc9 Yk1() {
        return ((OriginMsgViewModel) this.r.getValue()).Yk1();
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.detail.historymedia.viewmodel.BaseHistoryMediaViewModel
    public final void fl1() {
        IMLog.i("start loadOlder");
        this.f10680t = System.currentTimeMillis();
        this.u = 0;
        this.o = 0;
        this.d.postValue("loading");
        OriginMsgViewModel originMsgViewModel = (OriginMsgViewModel) this.r.getValue();
        Message message = this.w;
        originMsgViewModel.getClass();
        IMLog.i("start load");
        Task.call(new ACallableS63S0300000_34(originMsgViewModel, this, message, 1), ImThreadManager.LJFF());
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chatprofile.viewmodel.BaseMediaViewModel
    public final void init() {
        super.init();
        IMLog.i("start init");
        this.f10680t = System.currentTimeMillis();
        this.d.postValue("refresh");
        OriginMsgViewModel originMsgViewModel = (OriginMsgViewModel) this.r.getValue();
        originMsgViewModel.getClass();
        IMLog.i("start load");
        Task.call(new ACallableS63S0300000_34(originMsgViewModel, this, null, 1), ImThreadManager.LJFF());
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chatprofile.viewmodel.BaseMediaViewModel
    public final void onActivityStart() {
        super.onActivityStart();
        if (!this.x && C0IRJ.LIZIZ) {
            List<Integer> list = C575280MaZ.LIZ;
            List listLIZ = C575280MaZ.LIZ(new ArrayList(this.c), C575280MaZ.LIZJ, null);
            if (listLIZ.size() != this.c.size()) {
                this.c.clear();
                this.c.addAll(listLIZ);
                this.d.postValue("fresh_finish");
            }
        }
        this.x = false;
    }

    @Override // X.InterfaceC1731560v3H
    public final void rc1(String loadFrom, List list, boolean z) {
        Integer numValueOf;
        long msgId;
        boolean z2;
        Intrinsics.checkNotNullParameter(loadFrom, "loadFrom");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onLoadOlder ");
        Message message = null;
        if (list != null) {
            numValueOf = Integer.valueOf(list.size());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append(' ');
        sb.append(loadFrom);
        sb.append(' ');
        sb.append(z);
        IMLog.i(StringBuilderCache.release(sb));
        this.v = loadFrom;
        if (C1748690vUu.LIZIZ(list)) {
            if (list != null) {
                message = (Message) CollectionsKt___CollectionsKt.last(list);
            }
            this.w = message;
        }
        if (z && ((OriginMsgViewModel) this.r.getValue()).l != null) {
            Message message2 = this.w;
            if (message2 != null) {
                msgId = message2.getMsgId();
            } else {
                msgId = 0;
            }
            Long l = ((OriginMsgViewModel) this.r.getValue()).l;
            if (l != null && msgId == l.longValue()) {
                z2 = false;
            } else {
                z2 = true;
            }
            this.p = z2;
            if (!z2) {
                IMLog.i("no more data");
            }
        }
        List<Integer> list2 = C575280MaZ.LIZ;
        List listLIZ = C575280MaZ.LIZ(list, this.i, null);
        this.s.addAll(listLIZ);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("checkData current get media:");
        sb2.append(listLIZ.size());
        IMLog.i(StringBuilderCache.release(sb2));
        if (!z) {
            this.A.run();
            return;
        }
        if (C1748690vUu.LIZIZ(list) && this.s.size() < 20) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("isAutoLoadData ");
            sb3.append(this.s.size());
            sb3.append(' ');
            sb3.append(this.u);
            IMLog.i(StringBuilderCache.release(sb3));
            if ((this.c.size() == 0 && this.s.size() < 13) || this.u < 8) {
                IMLog.i("start  autoLoadRunnable");
                if (Intrinsics.areEqual(this.v, "from_net")) {
                    this.u++;
                }
                if (IMWeakNetWorkOptExp.LIZ(5) && this.c.size() == 0 && this.s.size() > 0) {
                    this.y.invoke("load_data_first");
                }
                IMLog.i("autoLoadOlder");
                OriginMsgViewModel originMsgViewModel = (OriginMsgViewModel) this.r.getValue();
                Message message3 = this.w;
                originMsgViewModel.getClass();
                IMLog.i("start load");
                Task.call(new ACallableS63S0300000_34(originMsgViewModel, this, message3, 1), ImThreadManager.LJFF());
                return;
            }
        }
        IMLog.i("post delay loadingFinishRunnable");
        this.y.invoke("load_finish");
    }
}
