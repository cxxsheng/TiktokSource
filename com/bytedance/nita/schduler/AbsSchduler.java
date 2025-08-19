package com.bytedance.nita.schduler;

import X.C12ZZ;
import X.C1F6S;
import X.C2305501F6b;
import X.C947860afF;
import android.content.Context;
import android.os.Handler;
import com.bytedance.nita.api.INitaView;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS134S0201000_50;
import kotlin.jvm.internal.ALambdaS853S0100000_22;
import kotlin.jvm.internal.ALambdaS881S0100000_50;

/* loaded from: classes47.dex */
public abstract class AbsSchduler implements C1F6S, Handler.Callback {
    public final TransmitHandler a;
    public final ConcurrentHashMap<String, ArrayList<Function0<Unit>>> b;
    public final ArrayList<String> c;

    @Override // X.C1F6S
    public void LIZIZ(Context context) {
    }

    @Override // X.C1F6S
    public void LIZJ(String str) {
    }

    public void LJFF(INitaView iNitaView) {
    }

    public AbsSchduler() {
        TransmitHandler transmitHandler = new TransmitHandler(C2305501F6b.LIZIZ(), this);
        QmiHandler.setName2(transmitHandler, "AbsSchduler_<init>_handler");
        this.a = transmitHandler;
        this.b = new ConcurrentHashMap<>();
        this.c = new ArrayList<>();
    }

    @Override // X.C1F6S
    public void LIZLLL(String str) {
        synchronized (this.b) {
            ArrayList<Function0<Unit>> arrayListRemove = this.b.remove(str);
            if (arrayListRemove != null) {
                arrayListRemove.clear();
            }
        }
    }

    public final Function0<Unit> LJ(INitaView iNitaView, int i, Context context, Function0<Boolean> function0) {
        Function0 aLambdaS853S0100000_22;
        if (context instanceof C12ZZ) {
            aLambdaS853S0100000_22 = new ALambdaS881S0100000_50(context, 114);
        } else {
            aLambdaS853S0100000_22 = new ALambdaS853S0100000_22(new WeakReference(context), (WeakReference<C947860afF>) 492);
        }
        return new AbsSchduler$getInflateFunc$func$1(this, aLambdaS853S0100000_22, iNitaView, function0, new ALambdaS134S0201000_50(aLambdaS853S0100000_22, iNitaView, i, 0), i, context);
    }
}
