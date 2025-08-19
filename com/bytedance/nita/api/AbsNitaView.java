package com.bytedance.nita.api;

import X.C1300930jqi;
import X.C1680320tid;
import X.C1HNQ;
import X.C2305571F6i;
import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.bytedance.nita.view.NitaViewFactory;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public abstract class AbsNitaView implements INitaView {
    public final Lazy lockMap$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(287));

    private final ConcurrentHashMap<Integer, Object> getLockMap() {
        return (ConcurrentHashMap) this.lockMap$delegate.getValue();
    }

    @Override // com.bytedance.nita.api.INitaView
    public void onAllContextReplaced(View view, Activity activity, int i) {
    }

    @Override // com.bytedance.nita.api.INitaView
    public NitaThreadMode threadMode() {
        return NitaThreadMode.SINGLE;
    }

    @Override // com.bytedance.nita.api.INitaView
    public TtlType ttlType() {
        return TtlType.LONG;
    }

    @Override // com.bytedance.nita.api.INitaView
    public NitaViewFactory viewFactory() {
        return C1300930jqi.LIZ;
    }

    @Override // com.bytedance.nita.api.INitaView
    public String viewTag() {
        String string = getClass().toString();
        Intrinsics.checkExpressionValueIsNotNull(string, "this::class.java.toString()");
        return string;
    }

    @Override // com.bytedance.nita.api.INitaView
    public ViewGroup parent(Context context) {
        return new FrameLayout(context);
    }

    @Override // com.bytedance.nita.api.INitaView
    public Object acquireLock(int i) {
        Object objPutIfAbsent;
        if ((C2305571F6i.LIZ() & 32) != 0 && C1HNQ.LJ) {
            objPutIfAbsent = new Object();
        } else if ((C2305571F6i.LIZ() & 4) != 0) {
            ConcurrentHashMap<Integer, Object> lockMap = getLockMap();
            Integer numValueOf = Integer.valueOf(i);
            Object obj = lockMap.get(numValueOf);
            if (obj != null || (objPutIfAbsent = lockMap.putIfAbsent(numValueOf, (obj = new Object()))) == null) {
                objPutIfAbsent = obj;
            }
        } else {
            objPutIfAbsent = this;
        }
        Intrinsics.checkExpressionValueIsNotNull(objPutIfAbsent, "if ((DefaultConfigProvid…           this\n        }");
        return objPutIfAbsent;
    }

    @Override // com.bytedance.nita.api.INitaView
    public View getView(int i, Activity activity, boolean z) {
        return C1680320tid.LIZ(this, i, activity, z);
    }
}
