package com.bytedance.ug.sdk.luckydog.api.depend.container.model;

import X.C1780400wK3;
import X.C1780410wK4;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class ActionCheckModel {

    @SerializedName("check_timestamp")
    public Long LIZ;

    @SerializedName("has_action")
    public final boolean LIZIZ;

    @SerializedName("has_action_by_type")
    public final List<C1780410wK4> LIZJ;

    @SerializedName("action_records")
    public final List<C1780400wK3> LIZLLL;

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ActionCheckModel) {
                ActionCheckModel actionCheckModel = (ActionCheckModel) obj;
                if (!Intrinsics.areEqual(this.LIZ, actionCheckModel.LIZ) || this.LIZIZ != actionCheckModel.LIZIZ || !Intrinsics.areEqual(this.LIZJ, actionCheckModel.LIZJ) || !Intrinsics.areEqual(this.LIZLLL, actionCheckModel.LIZLLL)) {
                }
            }
            return false;
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final int hashCode() {
        Long l = this.LIZ;
        int iHashCode = (l != null ? l.hashCode() : 0) * 31;
        boolean z = this.LIZIZ;
        int i = z;
        if (z != 0) {
            i = 1;
        }
        int i2 = (iHashCode + i) * 31;
        List<C1780410wK4> list = this.LIZJ;
        int iHashCode2 = (i2 + (list != null ? list.hashCode() : 0)) * 31;
        List<C1780400wK3> list2 = this.LIZLLL;
        return iHashCode2 + (list2 != null ? list2.hashCode() : 0);
    }

    public final boolean LIZ() {
        return this.LIZIZ;
    }

    public String toString() {
        try {
            StringBuilder sb = new StringBuilder();
            StringBuilder sb2 = new StringBuilder();
            List<C1780410wK4> list = this.LIZJ;
            if (list != null) {
                int size = list.size();
                for (int i = 0; i < size; i++) {
                    sb.append(this.LIZJ.get(i).toString());
                    if (i != this.LIZJ.size() - 1) {
                        sb.append("\t");
                    }
                }
            } else {
                sb.append("has_action_by_type is null");
            }
            List<C1780400wK3> list2 = this.LIZLLL;
            if (list2 != null) {
                int size2 = list2.size();
                for (int i2 = 0; i2 < size2; i2++) {
                    sb2.append(this.LIZLLL.get(i2).toString());
                    if (i2 != this.LIZLLL.size() - 1) {
                        sb2.append("<=records分割=>");
                    }
                }
            } else {
                sb2.append("action_records is null\t");
            }
            StringBuilder sb3 = new StringBuilder();
            sb3.append("checkTimestamp: ");
            Object obj = this.LIZ;
            if (obj == null) {
                obj = "null";
            }
            sb3.append(obj);
            sb3.append(" hasAction: ");
            sb3.append(this.LIZIZ);
            sb3.append(" <===分割===> has_action_by_type: ");
            sb3.append((Object) sb);
            sb3.append(" <===分割===> action_records: ");
            sb3.append((Object) sb2);
            return sb3.toString();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ug.sd.luc.api.dep.con.mo.ActionCheckModel", "tstr", "java/lang/Throwable", ProfileManager.VERSION);
            return "exception caught: " + th.getLocalizedMessage();
        }
    }

    public final void LIZIZ(Long l) {
        this.LIZ = l;
    }

    public ActionCheckModel(Long l, boolean z, List<C1780410wK4> list, List<C1780400wK3> list2) {
        this.LIZ = l;
        this.LIZIZ = z;
        this.LIZJ = list;
        this.LIZLLL = list2;
    }
}
