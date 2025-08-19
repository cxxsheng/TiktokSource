package com.bytedance.android.livesdk.player.game;

import X.C0ZPO;
import X.C903140ZOj;
import X.C903470ZPq;
import com.bytedance.android.livesdk.player.LivePlayerService;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.ALambdaS853S0100000_22;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference0Impl;
import org.json.JSONObject;

/* loaded from: classes16.dex */
public final class MultiRenderSeiFrame {
    public static final Lazy<MultiRenderSeiFrame$Companion$frameFifoCache$2$1> LJII = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(25));
    public static final Lazy<MultiRenderSeiFrame> LJIIIIZZ = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(538));
    public final String LIZ;
    public List<Integer> LIZIZ = CollectionsKt__CollectionsKt.emptyList();
    public final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(new MultiRenderSeiFrame$multiViewDataJSONObject$2(this));
    public final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(new MultiRenderSeiFrame$multiViewDataStr$2(this));
    public final Lazy LJ = LazyKt__LazyJVMKt.lazy(new MultiRenderSeiFrame$multiViewDataTs$2(this));
    public final Lazy LJFF = LazyKt__LazyJVMKt.lazy(new ALambdaS853S0100000_22(this, 431));
    public final Lazy LJI;

    public final C903140ZOj LIZIZ() {
        List<C903140ZOj> listLJ = LJ();
        C903140ZOj c903140ZOj = null;
        if (listLJ == null) {
            return null;
        }
        Iterator<C903140ZOj> it = listLJ.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            C903140ZOj next = it.next();
            if ((next.LIZ / 100) % 10 == 0) {
                c903140ZOj = next;
                break;
            }
        }
        return c903140ZOj;
    }

    public final C903140ZOj LIZLLL() {
        C903140ZOj next;
        List<C903140ZOj> listLJ = LJ();
        if (listLJ != null) {
            Iterator<C903140ZOj> it = listLJ.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if ((next.LIZ / 100) % 10 == 2) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            C903140ZOj c903140ZOj = next;
            if (c903140ZOj != null) {
                return c903140ZOj;
            }
        }
        return LIZIZ();
    }

    public final List<C903140ZOj> LJ() {
        List list = (List) this.LJFF.getValue();
        if (list != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (this.LIZIZ.contains(Integer.valueOf(((C903140ZOj) obj).LIZ))) {
                    arrayList.add(obj);
                }
            }
            return arrayList;
        }
        return null;
    }

    public final C903140ZOj LIZJ(boolean z) {
        C903140ZOj next;
        if (z) {
            List<C903140ZOj> listLJ = LJ();
            if (listLJ != null) {
                Iterator<C903140ZOj> it = listLJ.iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        if ((next.LIZ / 100) % 10 == 1) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                C903140ZOj c903140ZOj = next;
                if (c903140ZOj != null) {
                    return c903140ZOj;
                }
            }
            return LIZIZ();
        }
        return LIZLLL();
    }

    public MultiRenderSeiFrame(String str) {
        this.LIZ = str;
        final Object config = LivePlayerService.INSTANCE.getConfig(C903470ZPq.class);
        this.LJI = LazyKt__LazyJVMKt.lazy(new PropertyReference0Impl(config) { // from class: com.bytedance.android.livesdk.player.game.MultiRenderSeiFrame$decimalOpt$2
            @Override // kotlin.jvm.internal.PropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                return Boolean.valueOf(((C903470ZPq) this.receiver).LIZIZ());
            }
        });
    }

    public final float LJFF(String str, JSONObject jSONObject) {
        double dOptDouble = jSONObject.optDouble(str);
        if (((Boolean) this.LJI.getValue()).booleanValue()) {
            return new BigDecimal(String.valueOf(dOptDouble)).setScale(7, RoundingMode.DOWN).floatValue();
        }
        return (float) dOptDouble;
    }

    public final C0ZPO LIZ(JSONObject jSONObject, boolean z) {
        if (jSONObject == null) {
            return null;
        }
        float fLJFF = LJFF("x", jSONObject);
        float fLJFF2 = LJFF("y", jSONObject);
        float fLJFF3 = LJFF("w", jSONObject);
        float fLJFF4 = LJFF("h", jSONObject);
        if (SetsKt__SetsKt.setOf((Object[]) new Float[]{Float.valueOf(fLJFF), Float.valueOf(fLJFF2), Float.valueOf(fLJFF3), Float.valueOf(fLJFF4)}).contains(Float.valueOf(Float.NaN))) {
            return null;
        }
        if (z) {
            if (((Boolean) this.LJI.getValue()).booleanValue()) {
                if (new BigDecimal(String.valueOf(fLJFF)).add(new BigDecimal(String.valueOf(fLJFF3))).compareTo(BigDecimal.ONE) > 0) {
                    BigDecimal bigDecimalSubtract = BigDecimal.ONE.subtract(new BigDecimal(String.valueOf(fLJFF)));
                    Intrinsics.checkNotNullExpressionValue(bigDecimalSubtract, "subtract(...)");
                    fLJFF3 = bigDecimalSubtract.setScale(7, RoundingMode.DOWN).floatValue();
                }
                if (new BigDecimal(String.valueOf(fLJFF2)).add(new BigDecimal(String.valueOf(fLJFF4))).compareTo(BigDecimal.ONE) > 0) {
                    BigDecimal bigDecimalSubtract2 = BigDecimal.ONE.subtract(new BigDecimal(String.valueOf(fLJFF2)));
                    Intrinsics.checkNotNullExpressionValue(bigDecimalSubtract2, "subtract(...)");
                    fLJFF4 = bigDecimalSubtract2.setScale(7, RoundingMode.DOWN).floatValue();
                }
            } else {
                if (fLJFF + fLJFF3 >= 1.0f) {
                    fLJFF3 = 1.0f - fLJFF;
                }
                if (fLJFF2 + fLJFF4 >= 1.0f) {
                    fLJFF4 = 1.0f - fLJFF2;
                }
            }
        }
        return new C0ZPO(fLJFF, fLJFF2, fLJFF3, fLJFF4);
    }
}
