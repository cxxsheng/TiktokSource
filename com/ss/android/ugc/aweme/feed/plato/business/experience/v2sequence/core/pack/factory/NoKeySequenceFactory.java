package com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.pack.factory;

import X.AbstractC884703Ra;
import X.InterfaceC886103Ro;
import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.pack.SequenceConfig;
import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.util.ThreadSafeLinkedHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes12.dex */
public final class NoKeySequenceFactory extends AbstractC884703Ra {
    public final SequenceConfig LIZLLL;
    public final ThreadSafeLinkedHashMap<String, JSONObject> LJ;
    public final Lazy LJFF;
    public final boolean LJI;

    @Override // X.AbstractC884703Ra, X.InterfaceC8321036u
    public final Object LIZ() {
        if (this.LJ.isEmpty()) {
            return null;
        }
        JSONArray jSONArray = new JSONArray();
        for (Map.Entry<String, JSONObject> entry : this.LJ.entrySet()) {
            jSONArray.put(entry.getValue());
            ((ThreadSafeLinkedHashMap) this.LJFF.getValue()).put(entry.getKey(), entry.getValue());
        }
        return jSONArray;
    }

    @Override // X.InterfaceC8321036u
    public final Object LIZIZ() throws JSONException {
        if (this.LJ.isEmpty()) {
            return null;
        }
        if (this.LJI) {
            Iterator it = ((ThreadSafeLinkedHashMap) this.LJFF.getValue()).entrySet().iterator();
            while (it.hasNext()) {
                ((JSONObject) ((Map.Entry) it.next()).getValue()).put("is_dup", 1);
            }
        }
        JSONArray jSONArray = new JSONArray();
        for (Map.Entry<String, JSONObject> entry : this.LJ.entrySet()) {
            if (this.LJI && !entry.getValue().has("is_dup")) {
                entry.getValue().put("is_dup", 0);
            }
            jSONArray.put(entry.getValue());
            ((ThreadSafeLinkedHashMap) this.LJFF.getValue()).put(entry.getKey(), entry.getValue());
        }
        return jSONArray;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NoKeySequenceFactory(SequenceConfig config) {
        super(config);
        Intrinsics.checkNotNullParameter(config, "config");
        this.LIZLLL = config;
        this.LJ = new ThreadSafeLinkedHashMap<>(config.getItemSize());
        this.LJFF = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(this, 233));
        List<String> featureList = config.getItemConfig().getFeatureList();
        boolean z = false;
        if (featureList != null && featureList.contains("is_dup")) {
            z = true;
        }
        this.LJI = z;
    }

    @Override // X.AbstractC884703Ra
    public final void LJI(InterfaceC886103Ro scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        this.LJ.put(scene.LIZ(), AbstractC884703Ra.LJFF(scene, this.LJ.get(scene.LIZ()), this.LIZLLL));
    }
}
