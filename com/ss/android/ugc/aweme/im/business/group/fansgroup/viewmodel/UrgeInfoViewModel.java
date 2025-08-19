package com.ss.android.ugc.aweme.im.business.group.fansgroup.viewmodel;

import X.C02I8;
import X.C1716280ued;
import X.C1716290uee;
import X.C1719490ujo;
import X.C1849320y7D;
import X.C1866710yZG;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.lifecycle.ViewModel;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.model.InfoOtherResponse;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class UrgeInfoViewModel extends ViewModel implements Observer<InfoOtherResponse>, ByteXGenericLifecycleObserver {
    public static final /* synthetic */ int r = 0;
    public C1719490ujo b;
    public C1716290uee q;
    public long a = -1;
    public final Lazy c = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(254));
    public final Lazy d = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(537));
    public final Lazy e = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(539));
    public final Lazy f = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(536));
    public final Lazy g = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(538));
    public final Lazy h = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(535));
    public final Lazy i = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(534));
    public final Lazy j = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(533));
    public final Lazy k = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(681));
    public final Lazy l = LazyKt__LazyJVMKt.lazy((UrgeInfoViewModel$expValue$2) new Function0<MutableLiveData<Integer>>() { // from class: com.ss.android.ugc.aweme.im.business.group.fansgroup.viewmodel.UrgeInfoViewModel$expValue$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ MutableLiveData<Integer> invoke() {
            MutableLiveData<Integer> mutableLiveData = new MutableLiveData<>();
            mutableLiveData.setValue(0);
            return mutableLiveData;
        }
    });

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f10528m = LazyKt__LazyJVMKt.lazy((UrgeInfoViewModel$styleValue4GroupOwner$2) new Function0<MutableLiveData<Integer>>() { // from class: com.ss.android.ugc.aweme.im.business.group.fansgroup.viewmodel.UrgeInfoViewModel$styleValue4GroupOwner$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ MutableLiveData<Integer> invoke() {
            MutableLiveData<Integer> mutableLiveData = new MutableLiveData<>();
            mutableLiveData.setValue(1);
            return mutableLiveData;
        }
    });
    public final Lazy n = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 694));
    public final Lazy o = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 348));
    public final String p = "";

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        }
    }

    public final MutableLiveData<Long> Yk1() {
        return (MutableLiveData) this.h.getValue();
    }

    public final MutableLiveData<Boolean> Zk1() {
        return (MutableLiveData) this.f.getValue();
    }

    public final MutableLiveData<Integer> al1() {
        return (MutableLiveData) this.d.getValue();
    }

    public final MutableLiveData<String> bl1() {
        return (MutableLiveData) this.g.getValue();
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    private final void onDestroy() {
        ((LiveData) this.e.getValue()).postValue(0);
        Zk1().postValue(Boolean.FALSE);
        ((LiveData) this.k.getValue()).postValue(null);
        ((LiveData) this.l.getValue()).postValue(-1);
        al1().postValue(-1);
        ((Set) this.c.getValue()).clear();
    }

    public final boolean cl1(String str) {
        Integer value;
        if (str == null) {
            return false;
        }
        String value2 = bl1().getValue();
        if (value2 == null) {
            value2 = "";
        }
        if (value2.length() == 0 || !Intrinsics.areEqual(str, value2) || (value = al1().getValue()) == null || value.intValue() != 2) {
            return false;
        }
        return true;
    }

    public final void el1(Message message) {
        long jLongValue;
        Intrinsics.checkNotNullParameter(message, "message");
        if (message.isSelf() || Yk1().getValue() == null) {
            return;
        }
        Long value = Yk1().getValue();
        if (value != null) {
            jLongValue = value.longValue();
        } else {
            jLongValue = 0;
        }
        if (message.getCreatedAt() == jLongValue) {
            Yk1().postValue(0L);
            this.a = message.getMsgId();
        }
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        InfoOtherResponse rsp = (InfoOtherResponse) obj;
        Intrinsics.checkNotNullParameter(rsp, "rsp");
        int i = rsp.status_code;
        C1716280ued c1716280uedLJLLLLLL = rsp.LJLLLLLL();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("urge response ");
        sb.append(c1716280uedLJLLLLLL);
        sb.append(" groupId ");
        sb.append(this.p);
        IMLog.i("UrgeInfoViewModel", StringBuilderCache.release(sb));
        if (i == 0 && c1716280uedLJLLLLLL != null && c1716280uedLJLLLLLL.LIZLLL() != 0) {
            C1716290uee c1716290uee = this.q;
            if (c1716290uee != null) {
                c1716290uee.LIZ = c1716280uedLJLLLLLL.LJIIIZ();
                String strLJIIIIZZ = c1716280uedLJLLLLLL.LJIIIIZZ();
                String str = "";
                if (strLJIIIIZZ == null) {
                    strLJIIIIZZ = "";
                }
                c1716290uee.LIZJ = strLJIIIIZZ;
                String strLIZJ = c1716280uedLJLLLLLL.LIZJ();
                if (strLIZJ == null) {
                    strLIZJ = "";
                }
                c1716290uee.LIZLLL = strLIZJ;
                String strLJFF = c1716280uedLJLLLLLL.LJFF();
                if (strLJFF != null) {
                    str = strLJFF;
                }
                c1716290uee.LJ = str;
            }
            ((LiveData) this.e.getValue()).postValue(c1716280uedLJLLLLLL.LIZIZ());
            Zk1().postValue(Boolean.valueOf(c1716280uedLJLLLLLL.LJ()));
            C02I8 c02i8LIZ = c1716280uedLJLLLLLL.LIZ();
            if (c02i8LIZ != null) {
                ((LiveData) this.k.getValue()).postValue(c02i8LIZ);
            }
            ((LiveData) this.l.getValue()).postValue(Integer.valueOf(c1716280uedLJLLLLLL.LIZLLL()));
            ((LiveData) this.f10528m.getValue()).postValue(Integer.valueOf(c1716280uedLJLLLLLL.LJII()));
            al1().postValue(c1716280uedLJLLLLLL.LJI());
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("statusCode ");
        sb2.append(i);
        sb2.append(" urgeInfoResponse ");
        sb2.append(c1716280uedLJLLLLLL);
        IMLog.e("UrgeInfoViewModel", StringBuilderCache.release(sb2));
        al1().postValue(-1);
    }

    public final void dl1(long j, boolean z) {
        if (!((Set) this.c.getValue()).contains(Long.valueOf(j))) {
            String str = this.p;
            C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
            c1849320y7D.LJJIFFI("conversation_id", str);
            c1849320y7D.LJIL(z ? 1 : 0, "is_host");
            C1866710yZG.LJFF("urge_card_show", c1849320y7D.builder());
            ((Set) this.c.getValue()).add(Long.valueOf(j));
        }
    }
}
