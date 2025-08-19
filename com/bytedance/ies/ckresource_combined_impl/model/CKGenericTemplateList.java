package com.bytedance.ies.ckresource_combined_impl.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateList;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateModel;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;

/* loaded from: classes2.dex */
public final class CKGenericTemplateList implements Parcelable, Serializable {
    public static final Parcelable.Creator CREATOR = new Parcelable.Creator() { // from class: X.0Fgo
        @Override // android.os.Parcelable.Creator
        public final Object createFromParcel(Parcel parcel) {
            ArrayList arrayList;
            if (parcel.readInt() != 0) {
                int i = parcel.readInt();
                arrayList = new ArrayList(i);
                while (i != 0) {
                    arrayList.add(CKGenericTemplateModel.CREATOR.createFromParcel(parcel));
                    i--;
                }
            } else {
                arrayList = null;
            }
            return new CKGenericTemplateList(arrayList);
        }

        @Override // android.os.Parcelable.Creator
        public final Object[] newArray(int i) {
            return new CKGenericTemplateList[i];
        }
    };
    public List<CKGenericTemplateModel> template_list;

    private Object[] getObjects() {
        return new Object[]{this.template_list};
    }

    public final CKGenericTemplateList copy(List<CKGenericTemplateModel> list) {
        return new CKGenericTemplateList(list);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof CKGenericTemplateList) {
            return CheckNpe.checkEqual(((CKGenericTemplateList) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("CKGenericTemplateList:%s", getObjects());
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        List<CKGenericTemplateModel> list = this.template_list;
        if (list == null) {
            parcel.writeInt(0);
            return;
        }
        parcel.writeInt(1);
        parcel.writeInt(list.size());
        Iterator<CKGenericTemplateModel> it = list.iterator();
        while (it.hasNext()) {
            it.next().writeToParcel(parcel, 0);
        }
    }

    public final List<CKGenericTemplateModel> getTemplate_list() {
        return this.template_list;
    }

    public CKGenericTemplateList() {
        this(null);
    }

    public final void setTemplate_list(List<CKGenericTemplateModel> list) {
        this.template_list = list;
    }

    public CKGenericTemplateList(List<CKGenericTemplateModel> list) {
        this.template_list = list;
    }
}
