package com.ss.android.mannor_data.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes33.dex */
public final class ComponentRelation implements Serializable, Parcelable {
    public static final Parcelable.Creator<ComponentRelation> CREATOR = new C445510HSg(ComponentRelation.class);

    @SerializedName("to_hide_to_show")
    public ContainerInfo hide2showContainers;

    @SerializedName("priority")
    public int priority;

    @SerializedName("to_show_to_hide")
    public ContainerInfo show2hideContainers;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.priority);
        parcel.writeParcelable(this.show2hideContainers, i);
        parcel.writeParcelable(this.hide2showContainers, i);
    }

    public static final class ContainerInfo implements Serializable, Parcelable {
        public static final Parcelable.Creator<ContainerInfo> CREATOR = new C445510HSg(ContainerInfo.class);

        @SerializedName("animation_type")
        public int animationType;

        @SerializedName("name_list")
        public List<String> nameList;

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeInt(this.animationType);
            parcel.writeStringList(this.nameList);
        }

        public ContainerInfo() {
        }

        public final int getAnimationType() {
            return this.animationType;
        }

        public final List<String> getNameList() {
            return this.nameList;
        }

        public final void setAnimationType(int i) {
            this.animationType = i;
        }

        public final void setNameList(List<String> list) {
            this.nameList = list;
        }

        public ContainerInfo(Parcel parcel) {
            this.animationType = parcel.readInt();
            this.nameList = parcel.createStringArrayList();
        }
    }

    public ComponentRelation() {
    }

    public final ContainerInfo getHide2showContainers() {
        return this.hide2showContainers;
    }

    public final int getPriority() {
        return this.priority;
    }

    public final ContainerInfo getShow2hideContainers() {
        return this.show2hideContainers;
    }

    public final void setHide2showContainers(ContainerInfo containerInfo) {
        this.hide2showContainers = containerInfo;
    }

    public final void setPriority(int i) {
        this.priority = i;
    }

    public final void setShow2hideContainers(ContainerInfo containerInfo) {
        this.show2hideContainers = containerInfo;
    }

    public ComponentRelation(Parcel parcel) {
        this.priority = parcel.readInt();
        this.show2hideContainers = (ContainerInfo) parcel.readParcelable(ContainerInfo.class.getClassLoader());
        this.hide2showContainers = (ContainerInfo) parcel.readParcelable(ContainerInfo.class.getClassLoader());
    }
}
