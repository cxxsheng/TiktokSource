package com.ss.android.ugc.aweme.link.settings;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes41.dex */
public final class TokePrefixBean {

    @SerializedName("dd.email")
    public final int email;

    @SerializedName("dd.event")
    public final int event;

    @SerializedName("dd.flight")
    public final int flight;

    @SerializedName("dd.money")
    public final int money;

    @SerializedName("target_types")
    public final List<Integer> targetTypes;

    public final TokePrefixBean copy(int i, int i2, int i3, int i4, List<Integer> list) {
        return new TokePrefixBean(i, i2, i3, i4, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TokePrefixBean)) {
            return false;
        }
        TokePrefixBean tokePrefixBean = (TokePrefixBean) obj;
        return this.email == tokePrefixBean.email && this.event == tokePrefixBean.event && this.flight == tokePrefixBean.flight && this.money == tokePrefixBean.money && Intrinsics.areEqual(this.targetTypes, tokePrefixBean.targetTypes);
    }

    public int hashCode() {
        int i = ((((((this.email * 31) + this.event) * 31) + this.flight) * 31) + this.money) * 31;
        List<Integer> list = this.targetTypes;
        return i + (list == null ? 0 : list.hashCode());
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TokePrefixBean(email=");
        sb.append(this.email);
        sb.append(", event=");
        sb.append(this.event);
        sb.append(", flight=");
        sb.append(this.flight);
        sb.append(", money=");
        sb.append(this.money);
        sb.append(", targetTypes=");
        sb.append(this.targetTypes);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int getEmail() {
        return this.email;
    }

    public final int getEvent() {
        return this.event;
    }

    public final int getFlight() {
        return this.flight;
    }

    public final int getMoney() {
        return this.money;
    }

    public final List<Integer> getTargetTypes() {
        return this.targetTypes;
    }

    public TokePrefixBean() {
        this(0, 0, 0, 0, null);
    }

    public TokePrefixBean(int i, int i2, int i3, int i4, List<Integer> list) {
        this.email = i;
        this.event = i2;
        this.flight = i3;
        this.money = i4;
        this.targetTypes = list;
    }
}
