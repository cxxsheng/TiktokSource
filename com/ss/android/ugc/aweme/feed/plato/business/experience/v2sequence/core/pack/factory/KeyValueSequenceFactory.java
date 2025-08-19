package com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.pack.factory;

import X.AbstractC884703Ra;
import X.C03RQ;
import X.C03RR;
import X.InterfaceC886103Ro;
import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.SequenceWorkThread;
import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.pack.SequenceConfig;
import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.util.ThreadSafeLinkedHashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS133S1200000_1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes12.dex */
public final class KeyValueSequenceFactory extends AbstractC884703Ra {
    public final SequenceConfig LIZLLL;
    public final ThreadSafeLinkedHashMap<String, JSONObject> LJ;
    public final C03RQ LJFF;
    public final Lazy LJI;
    public final boolean LJII;

    @Override // X.AbstractC884703Ra, X.InterfaceC8321036u
    public final Object LIZ() throws JSONException {
        if (this.LJ.isEmpty()) {
            return null;
        }
        JSONArray jSONArray = new JSONArray();
        for (Map.Entry<String, JSONObject> entry : this.LJ.entrySet()) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(entry.getKey(), entry.getValue());
            jSONArray.put(jSONObject);
            ((ThreadSafeLinkedHashMap) this.LJI.getValue()).put(entry.getKey(), entry.getValue());
        }
        return jSONArray;
    }

    @Override // X.InterfaceC8321036u
    public final Object LIZIZ() throws JSONException {
        if (this.LJ.isEmpty()) {
            return null;
        }
        if (this.LJII) {
            Iterator it = ((ThreadSafeLinkedHashMap) this.LJI.getValue()).entrySet().iterator();
            while (it.hasNext()) {
                ((JSONObject) ((Map.Entry) it.next()).getValue()).put("is_dup", 1);
            }
        }
        JSONArray jSONArray = new JSONArray();
        for (Map.Entry<String, JSONObject> entry : this.LJ.entrySet()) {
            if (this.LJII && !entry.getValue().has("is_dup")) {
                entry.getValue().put("is_dup", 0);
            }
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(entry.getKey(), entry.getValue());
            jSONArray.put(jSONObject);
            ((ThreadSafeLinkedHashMap) this.LJI.getValue()).put(entry.getKey(), entry.getValue());
        }
        C03RQ c03rq = this.LJFF;
        if (c03rq.LIZLLL.getCrossSession()) {
            ThreadSafeLinkedHashMap<String, JSONObject> data = c03rq.LJ;
            Intrinsics.checkNotNullParameter(data, "data");
            SequenceWorkThread.LIZ(new C03RR(c03rq, data));
        }
        return jSONArray;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0052  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public KeyValueSequenceFactory(com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.pack.SequenceConfig r4) {
        /*
            r3 = this;
            java.lang.String r0 = "config"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            r3.<init>(r4)
            r3.LIZLLL = r4
            com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.util.ThreadSafeLinkedHashMap r1 = new com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.util.ThreadSafeLinkedHashMap
            int r0 = r4.getItemSize()
            r1.<init>(r0)
            r3.LJ = r1
            X.03RQ r2 = new X.03RQ
            r2.<init>(r4, r1)
            r3.LJFF = r2
            kotlin.jvm.internal.ALambdaS832S0100000_1 r1 = new kotlin.jvm.internal.ALambdaS832S0100000_1
            r0 = 232(0xe8, float:3.25E-43)
            r1.<init>(r3, r0)
            kotlin.Lazy r0 = kotlin.LazyKt__LazyJVMKt.lazy(r1)
            r3.LJI = r0
            com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.pack.SequenceItemConfig r0 = r4.getItemConfig()
            java.util.List r1 = r0.getFeatureList()
            if (r1 == 0) goto L52
            java.lang.String r0 = "is_dup"
            boolean r1 = r1.contains(r0)
            r0 = 1
            if (r1 != r0) goto L52
        L3c:
            r3.LJII = r0
            com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.pack.SequenceConfig r0 = r2.LIZLLL
            boolean r0 = r0.getCrossSession()
            if (r0 == 0) goto L51
            com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.pack.SequenceConfig r0 = r2.LIZLLL
            boolean r0 = r0.getSyncLoadData()
            if (r0 == 0) goto L54
            r2.LIZJ()
        L51:
            return
        L52:
            r0 = 0
            goto L3c
        L54:
            X.03RS r0 = new X.03RS
            r0.<init>()
            com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.SequenceWorkThread.LIZ(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.pack.factory.KeyValueSequenceFactory.<init>(com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.pack.SequenceConfig):void");
    }

    @Override // X.AbstractC884703Ra
    public final void LJI(InterfaceC886103Ro scene) throws JSONException {
        Intrinsics.checkNotNullParameter(scene, "scene");
        JSONObject value = AbstractC884703Ra.LJFF(scene, this.LJ.get(scene.LIZ()), this.LIZLLL);
        C03RQ c03rq = this.LJFF;
        String key = scene.LIZ();
        c03rq.getClass();
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        if (c03rq.LIZLLL.getCrossSession()) {
            SequenceWorkThread.LIZ(new C03RR(c03rq, new Pair(key, value)));
            if (!c03rq.LIZ) {
                c03rq.LJFF.add(new ALambdaS133S1200000_1(c03rq, key, value, 6));
                return;
            }
        }
        this.LJ.put(scene.LIZ(), value);
    }
}
