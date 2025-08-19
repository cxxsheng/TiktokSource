package com.ss.android.ugc.aweme.bizmodule.common.innerpush.model;

import X.C984200bbr;
import com.bytedance.locallife.aweme.groupon.basicmodule.task.parser.AtomicTaskStruct;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class Action {
    public static final C984200bbr Companion = new Object() { // from class: X.0bbr
    };

    @SerializedName("data")
    public final String data;

    @SerializedName("task_list")
    public final List<AtomicTaskStruct> taskList;

    @SerializedName("type")
    public final String type;

    public final Action copy(String str, List<AtomicTaskStruct> list, String str2) {
        return new Action(str, list, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Action)) {
            return false;
        }
        Action action = (Action) obj;
        return Intrinsics.areEqual(this.type, action.type) && Intrinsics.areEqual(this.taskList, action.taskList) && Intrinsics.areEqual(this.data, action.data);
    }

    public int hashCode() {
        String str = this.type;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<AtomicTaskStruct> list = this.taskList;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        String str2 = this.data;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Action(type=");
        sb.append(this.type);
        sb.append(", taskList=");
        sb.append(this.taskList);
        sb.append(", data=");
        sb.append(this.data);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getData() {
        return this.data;
    }

    public final List<AtomicTaskStruct> getTaskList() {
        return this.taskList;
    }

    public final String getType() {
        return this.type;
    }

    public Action() {
        this(null, null, null);
    }

    public Action(String str, List<AtomicTaskStruct> list, String str2) {
        this.type = str;
        this.taskList = list;
        this.data = str2;
    }
}
