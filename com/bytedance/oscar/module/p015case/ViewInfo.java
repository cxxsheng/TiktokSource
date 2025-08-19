package com.bytedance.oscar.module.p015case;

import X.C858430XfC;
import android.os.Parcel;
import android.os.Parcelable;
import com.tt.miniapp.activity.AbsOpenSchemaRelayActivity;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes14.dex */
public final class ViewInfo implements Parcelable {
    public static final C858430XfC CREATOR = new C858430XfC();
    public final String a;
    public final String b;
    public final ViewInfo c;
    public final List<ViewInfo> d;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.b;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        ViewInfo viewInfo = this.c;
        int iHashCode3 = (iHashCode2 + (viewInfo != null ? viewInfo.hashCode() : 0)) * 31;
        List<ViewInfo> list = this.d;
        return iHashCode3 + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ViewInfo(className=");
        sb.append(this.a);
        if (this.c != null) {
            sb.append(", parent=");
            sb.append(this.c);
        }
        if (!this.d.isEmpty()) {
            sb.append(", children=");
            sb.append(this.d);
        }
        String string = sb.toString();
        Intrinsics.checkExpressionValueIsNotNull(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }

    public final JSONObject toJson() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(AbsOpenSchemaRelayActivity.PARAMS_CLASS_NAME, this.a);
        jSONObject.put("text", this.b);
        ViewInfo viewInfo = this.c;
        if (viewInfo != null) {
            jSONObject.put("parent", viewInfo.toJson());
        }
        if (!this.d.isEmpty()) {
            JSONArray jSONArray = new JSONArray();
            Iterator<T> it = this.d.iterator();
            while (it.hasNext()) {
                jSONArray.put(((ViewInfo) it.next()).toJson());
            }
            jSONObject.put("children", jSONArray);
        }
        return jSONObject;
    }

    public final boolean equals(Object obj) {
        if (obj == null || !(obj instanceof ViewInfo)) {
            return false;
        }
        ViewInfo viewInfo = (ViewInfo) obj;
        if (!StringsKt__StringsKt.contains$default((CharSequence) this.a, (CharSequence) viewInfo.a, false, 2, (Object) null) || !Intrinsics.areEqual(this.c, viewInfo.c) || !Intrinsics.areEqual(this.d, viewInfo.d)) {
            return false;
        }
        return true;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        if (parcel != null) {
            parcel.writeString(this.a);
            parcel.writeParcelable(this.c, i);
            parcel.writeTypedList(this.d);
        }
    }

    public ViewInfo(String str, String str2, ViewInfo viewInfo, List<ViewInfo> list) {
        this.a = str;
        this.b = str2;
        this.c = viewInfo;
        this.d = list;
    }
}
