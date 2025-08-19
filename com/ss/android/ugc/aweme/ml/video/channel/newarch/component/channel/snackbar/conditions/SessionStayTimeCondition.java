package com.ss.android.ugc.aweme.ml.video.channel.newarch.component.channel.snackbar.conditions;

import X.C0ME3;
import X.C1FRN;
import X.C1FRO;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.ml.video.channel.newarch.component.channel.snackbar.conditions.SessionStayTimeCondition;
import com.ss.android.ugc.aweme.util.CountDownTimer;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS327S0000000_29;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class SessionStayTimeCondition extends C1FRO {
    public CountDownTimer b;
    public List<String> c;
    public final int d;
    public final Lazy e;

    @Override // X.C1FRO
    public final void LIZIZ() {
        CountDownTimer countDownTimer = this.b;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
        this.b = null;
    }

    @Override // X.C1FRO
    public final void LIZJ() {
        LJFF();
        CountDownTimer countDownTimer = new CountDownTimer(PageSessionHandleDelay.DEFAULT, 1000L, new CountDownTimer.CountDownTimerListener() { // from class: X.1FRL
            @Override // com.ss.android.ugc.aweme.util.CountDownTimer.CountDownTimerListener
            public final void onStart() {
            }

            @Override // com.ss.android.ugc.aweme.util.CountDownTimer.CountDownTimerListener
            public final void onTick(long j) {
            }

            @Override // com.ss.android.ugc.aweme.util.CountDownTimer.CountDownTimerListener
            public final void onFinish() {
                this.a.c.add(String.valueOf(System.currentTimeMillis()));
                this.a.LJFF();
                Object value = this.a.e.getValue();
                Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                SessionStayTimeCondition sessionStayTimeCondition = this.a;
                ((Keva) value).storeStringArray("access_records", (String[]) CollectionsKt___CollectionsKt.takeLast(sessionStayTimeCondition.c, sessionStayTimeCondition.d).toArray(new String[0]));
                CountDownTimer countDownTimer2 = this.a.b;
                if (countDownTimer2 != null) {
                    countDownTimer2.cancel();
                }
                this.a.b = null;
            }
        });
        this.b = countDownTimer;
        countDownTimer.start();
    }

    public final void LJFF() {
        long jCurrentTimeMillis = System.currentTimeMillis() - 604800000;
        List<String> list = this.c;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (Long.parseLong((String) obj) > jCurrentTimeMillis) {
                arrayList.add(obj);
            }
        }
        List<String> mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList);
        this.c = mutableList;
        Iterator<T> it = mutableList.iterator();
        while (it.hasNext()) {
            it.next();
        }
        if (this.c.size() >= this.d) {
            LIZ();
        } else {
            this.a.LJIIL(this);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SessionStayTimeCondition(C1FRN container) {
        super(container);
        Intrinsics.checkNotNullParameter(container, "container");
        this.c = new ArrayList();
        this.d = 3;
        this.e = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(427));
    }

    @Override // X.C1FRO
    public final void LJ(C0ME3 archContext) {
        Intrinsics.checkNotNullParameter(archContext, "archContext");
        this.c.clear();
        Object value = this.e.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        String[] stringArray = ((Keva) value).getStringArray("access_records", new String[0]);
        Intrinsics.checkNotNullExpressionValue(stringArray, "getStringArray(...)");
        this.c = ArraysKt___ArraysKt.toMutableList(stringArray);
    }
}
