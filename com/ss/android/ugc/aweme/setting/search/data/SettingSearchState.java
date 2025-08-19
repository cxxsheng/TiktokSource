package com.ss.android.ugc.aweme.setting.search.data;

import com.bytedance.jedi.arch.State;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes44.dex */
public final class SettingSearchState implements State {
    public final int searchState;

    private Object[] getObjects() {
        return new Object[]{Integer.valueOf(this.searchState)};
    }

    public final SettingSearchState copy(int i) {
        return new SettingSearchState(i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof SettingSearchState) {
            return CheckNpe.checkEqual(((SettingSearchState) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("SettingSearchState:%s", getObjects());
    }

    public final int getSearchState() {
        return this.searchState;
    }

    public SettingSearchState() {
        this(0);
    }

    public SettingSearchState(int i) {
        this.searchState = i;
    }
}
