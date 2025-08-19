package com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.pip;

import X.C714020Rsr;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.BaseOperation;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.pip.PipFetcher;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.pip.PipUpdateOperation;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS373S0000000_17;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public class NLEPipEditorImpl implements INLEPipEditor {
    public final NLEModel LIZ;
    public Function1<? super BaseOperation, Unit> LIZIZ;
    public final HashMap<String, C714020Rsr> LIZJ;

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.pip.INLEPipEditor
    public final Set<String> LJJIFFI() {
        Set<String> setKeySet = this.LIZJ.keySet();
        Intrinsics.checkNotNullExpressionValue(setKeySet, "<get-keys>(...)");
        ArrayList arrayList = new ArrayList();
        for (Object obj : setKeySet) {
            C714020Rsr c714020Rsr = this.LIZJ.get(obj);
            if (c714020Rsr != null && c714020Rsr.q) {
                arrayList.add(obj);
            }
        }
        return CollectionsKt___CollectionsKt.toSet(arrayList);
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.pip.INLEPipEditor
    public final boolean LJZI() {
        Collection<C714020Rsr> collectionValues = this.LIZJ.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        if (collectionValues.isEmpty()) {
            return false;
        }
        Iterator<T> it = collectionValues.iterator();
        while (it.hasNext()) {
            if (((C714020Rsr) it.next()).q) {
                return true;
            }
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.pip.INLEPipEditor
    public final C714020Rsr LLILZLL(String uuid) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        return this.LIZJ.get(uuid);
    }

    public NLEPipEditorImpl(NLEModel nleModel) {
        Intrinsics.checkNotNullParameter(nleModel, "nleModel");
        this.LIZ = nleModel;
        this.LIZJ = new HashMap<>();
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.pip.INLEPipEditor
    public final void LJJIZ(String uuid) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        C714020Rsr c714020Rsr = this.LIZJ.get(uuid);
        if (c714020Rsr != null) {
            Function1<? super BaseOperation, Unit> function1 = this.LIZIZ;
            if (function1 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("handleOperation");
                function1 = null;
            }
            function1.invoke(new PipUpdateOperation(c714020Rsr, uuid));
        }
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.INLEEditor
    public final void LJFF(NLEModel nleModel) {
        Intrinsics.checkNotNullParameter(nleModel, "nleModel");
        LinkedList<C714020Rsr> linkedListLIZIZ = new PipFetcher(AFLambdaS373S0000000_17.get$arr$(145)).LIZIZ(nleModel);
        this.LIZJ.clear();
        Iterator<C714020Rsr> it = linkedListLIZIZ.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            C714020Rsr next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            C714020Rsr c714020Rsr = next;
            HashMap<String, C714020Rsr> map = this.LIZJ;
            String uuid = c714020Rsr.getUuid();
            Intrinsics.checkNotNull(uuid);
            map.put(uuid, c714020Rsr);
        }
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.pip.INLEPipEditor
    public final float[] LJJJZ(String uuid) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        C714020Rsr c714020Rsr = this.LIZJ.get(uuid);
        if (c714020Rsr == null) {
            return new float[]{0.5f, 0.5f, 0.5f, 0.5f};
        }
        float f = c714020Rsr.d;
        float f2 = 2;
        float f3 = c714020Rsr.c / f2;
        float f4 = f / f2;
        return new float[]{c714020Rsr.getX() - f3, c714020Rsr.getY() + f4, c714020Rsr.getX() + f3, c714020Rsr.getY() - f4};
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.pip.INLEPipEditor
    public final float[] LLFFF(String uuid) {
        boolean z;
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        C714020Rsr c714020Rsr = this.LIZJ.get(uuid);
        if (c714020Rsr == null) {
            return new float[]{0.5f, 0.5f, 0.5f, 0.5f};
        }
        float f = c714020Rsr.n;
        float f2 = c714020Rsr.o;
        if (f < f2) {
            z = true;
        } else {
            z = false;
        }
        float[] fArrLJJJZ = LJJJZ(uuid);
        try {
            if (z) {
                float f3 = ((c714020Rsr.d * (f2 / (f / c714020Rsr.a))) / c714020Rsr.b) * c714020Rsr.k;
                float fAbs = Math.abs(fArrLJJJZ[0] - fArrLJJJZ[2]) * c714020Rsr.k;
                float f4 = c714020Rsr.l;
                float f5 = 2;
                float f6 = fAbs / f5;
                float f7 = c714020Rsr.f2097m;
                float f8 = f3 / f5;
                return new float[]{f4 - f6, f7 + f8, f4 + f6, f7 - f8};
            }
            float f9 = c714020Rsr.c * ((f / (f2 / c714020Rsr.b)) / c714020Rsr.a) * c714020Rsr.k;
            float fAbs2 = Math.abs(fArrLJJJZ[1] - fArrLJJJZ[3]) * c714020Rsr.k;
            float f10 = c714020Rsr.l;
            float f11 = 2;
            float f12 = f9 / f11;
            float f13 = c714020Rsr.f2097m;
            float f14 = fAbs2 / f11;
            return new float[]{f10 - f12, f13 + f14, f10 + f12, f13 - f14};
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.ba.pac.man.pip.nle18", "gpip2res2bou1box", "java/lang/Exception", ProfileManager.VERSION);
            return new float[]{0.5f, 0.5f, 0.5f, 0.5f};
        }
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.pip.INLEPipEditor
    public final void LJJZZIII(String uuid, float f, float f2, float f3, float f4) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        C714020Rsr c714020Rsr = this.LIZJ.get(uuid);
        if (c714020Rsr != null) {
            c714020Rsr.l = f;
            c714020Rsr.f2097m = f2;
            c714020Rsr.j = f3;
            c714020Rsr.k = f4;
            Function1<? super BaseOperation, Unit> function1 = this.LIZIZ;
            if (function1 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("handleOperation");
                function1 = null;
            }
            function1.invoke(new PipUpdateOperation(c714020Rsr, uuid));
        }
    }
}
