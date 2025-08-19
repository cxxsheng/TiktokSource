package com.ss.ugc.effectplatform.model.net;

import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes2.dex */
public final class QueryCustomizedEffectsData implements Serializable {
    public Integer cursor;
    public List<? extends Effect> effects;
    public Boolean has_more;
    public final int sorting_position;
    public List<String> url_prefix;
    public List<String> url_prefix2;

    public final Integer getCursor() {
        return this.cursor;
    }

    public final List<Effect> getEffects() {
        return this.effects;
    }

    public final Boolean getHas_more() {
        return this.has_more;
    }

    public final int getSorting_position() {
        return this.sorting_position;
    }

    public final List<String> getUrl_prefix() {
        return this.url_prefix;
    }

    public final List<String> getUrl_prefix2() {
        return this.url_prefix2;
    }

    public final void setCursor(Integer num) {
        this.cursor = num;
    }

    public final void setEffects(List<? extends Effect> list) {
        this.effects = list;
    }

    public final void setHas_more(Boolean bool) {
        this.has_more = bool;
    }

    public final void setUrl_prefix(List<String> list) {
        this.url_prefix = list;
    }

    public final void setUrl_prefix2(List<String> list) {
        this.url_prefix2 = list;
    }

    public QueryCustomizedEffectsData(List<String> list, List<String> list2, List<? extends Effect> list3, Boolean bool, Integer num, int i) {
        this.url_prefix = list;
        this.url_prefix2 = list2;
        this.effects = list3;
        this.has_more = bool;
        this.cursor = num;
        this.sorting_position = i;
    }
}
