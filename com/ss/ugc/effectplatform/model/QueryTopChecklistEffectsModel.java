package com.ss.ugc.effectplatform.model;

import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public class QueryTopChecklistEffectsModel implements Serializable {
    public List<? extends Effect> bind_effects;
    public List<? extends Effect> collection;
    public int cursor;
    public List<? extends Effect> effects;
    public Long last_updated_at;

    public List<Effect> getBind_effects() {
        return this.bind_effects;
    }

    public List<Effect> getCollection() {
        return this.collection;
    }

    public int getCursor() {
        return this.cursor;
    }

    public List<Effect> getEffects() {
        return this.effects;
    }

    public Long getLast_updated_at() {
        return this.last_updated_at;
    }

    public QueryTopChecklistEffectsModel() {
        this(0, new ArrayList(), new ArrayList(), new ArrayList(), null);
    }

    public void setCursor(int i) {
        this.cursor = i;
    }

    public void setLast_updated_at(Long l) {
        this.last_updated_at = l;
    }

    public void setBind_effects(List<? extends Effect> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.bind_effects = list;
    }

    public void setCollection(List<? extends Effect> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.collection = list;
    }

    public void setEffects(List<? extends Effect> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.effects = list;
    }

    public QueryTopChecklistEffectsModel(int i, List<? extends Effect> collection, List<? extends Effect> effects, List<? extends Effect> bind_effects, Long l) {
        Intrinsics.checkNotNullParameter(collection, "collection");
        Intrinsics.checkNotNullParameter(effects, "effects");
        Intrinsics.checkNotNullParameter(bind_effects, "bind_effects");
        this.cursor = i;
        this.collection = collection;
        this.effects = effects;
        this.bind_effects = bind_effects;
        this.last_updated_at = l;
    }
}
