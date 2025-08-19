package com.ss.android.ugc.aweme.im.service.model;

import androidx.fragment.app.FragmentActivity;
import java.io.Serializable;
import java.util.HashSet;

/* loaded from: classes31.dex */
public final class EnterGroupLimitParams implements Serializable {
    public transient int a;
    public transient FragmentActivity b;
    public int groupCreateType;
    public int marginTop;
    public int groupType = 1900;
    public final HashSet<MenuItem> selectItemSet = new HashSet<>();
    public boolean fetchDataWhenEnter = true;

    public final FragmentActivity getActivity() {
        return this.b;
    }

    public final int getContainerId() {
        return this.a;
    }

    public final boolean getFetchDataWhenEnter() {
        return this.fetchDataWhenEnter;
    }

    public final int getGroupCreateType() {
        return this.groupCreateType;
    }

    public final int getGroupType() {
        return this.groupType;
    }

    public final int getMarginTop() {
        return this.marginTop;
    }

    public final HashSet<MenuItem> getSelectItemSet() {
        return this.selectItemSet;
    }

    public final void setActivity(FragmentActivity fragmentActivity) {
        this.b = fragmentActivity;
    }

    public final void setContainerId(int i) {
        this.a = i;
    }

    public final void setFetchDataWhenEnter(boolean z) {
        this.fetchDataWhenEnter = z;
    }

    public final void setGroupCreateType(int i) {
        this.groupCreateType = i;
    }

    public final void setGroupType(int i) {
        this.groupType = i;
    }

    public final void setMarginTop(int i) {
        this.marginTop = i;
    }
}
