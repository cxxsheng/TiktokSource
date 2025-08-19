package com.ss.android.ugc.aweme.tools.ktv.edit.tuning;

import X.C693740R2z;
import X.C714780Ru5;
import com.bytedance.jedi.arch.JediUnitEvent;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ui_component.UI;
import com.bytedance.ui_component.UiState;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class KtvTuningState extends UiState {
    public final JediUnitEvent fetchError;
    public final JediUnitEvent onLoad;
    public final List<C714780Ru5> reverberations;
    public final UI ui;

    public final KtvTuningState copy(UI ui, List<C714780Ru5> list, JediUnitEvent jediUnitEvent, JediUnitEvent jediUnitEvent2) {
        Intrinsics.checkNotNullParameter(ui, "ui");
        return new KtvTuningState(ui, list, jediUnitEvent, jediUnitEvent2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof KtvTuningState)) {
            return false;
        }
        KtvTuningState ktvTuningState = (KtvTuningState) obj;
        return Intrinsics.areEqual(this.ui, ktvTuningState.ui) && Intrinsics.areEqual(this.reverberations, ktvTuningState.reverberations) && Intrinsics.areEqual(this.fetchError, ktvTuningState.fetchError) && Intrinsics.areEqual(this.onLoad, ktvTuningState.onLoad);
    }

    public int hashCode() {
        int iHashCode = this.ui.hashCode() * 31;
        List<C714780Ru5> list = this.reverberations;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        JediUnitEvent jediUnitEvent = this.fetchError;
        int iHashCode3 = (iHashCode2 + (jediUnitEvent == null ? 0 : jediUnitEvent.hashCode())) * 31;
        JediUnitEvent jediUnitEvent2 = this.onLoad;
        return iHashCode3 + (jediUnitEvent2 != null ? jediUnitEvent2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("KtvTuningState(ui=");
        sb.append(this.ui);
        sb.append(", reverberations=");
        sb.append(this.reverberations);
        sb.append(", fetchError=");
        sb.append(this.fetchError);
        sb.append(", onLoad=");
        sb.append(this.onLoad);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final JediUnitEvent getFetchError() {
        return this.fetchError;
    }

    public final JediUnitEvent getOnLoad() {
        return this.onLoad;
    }

    public final List<C714780Ru5> getReverberations() {
        return this.reverberations;
    }

    @Override // com.bytedance.ui_component.UiState
    public UI getUi() {
        return this.ui;
    }

    public KtvTuningState() {
        this(new C693740R2z(), null, null, null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KtvTuningState(UI ui, List<C714780Ru5> list, JediUnitEvent jediUnitEvent, JediUnitEvent jediUnitEvent2) {
        super(ui);
        Intrinsics.checkNotNullParameter(ui, "ui");
        this.ui = ui;
        this.reverberations = list;
        this.fetchError = jediUnitEvent;
        this.onLoad = jediUnitEvent2;
    }
}
