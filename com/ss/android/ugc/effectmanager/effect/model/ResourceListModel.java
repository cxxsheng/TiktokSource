package com.ss.android.ugc.effectmanager.effect.model;

import android.os.Parcel;
import android.os.Parcelable;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public class ResourceListModel implements Serializable, Parcelable {
    public static final Parcelable.Creator<ResourceListModel> CREATOR = new Creator();
    public String icon_uri;
    public String params;
    public List<? extends ResourceListBean> resource_list;
    public List<String> url_prefix;

    public static final class Creator implements Parcelable.Creator<ResourceListModel> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final ResourceListModel createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            int i = parcel.readInt();
            ArrayList arrayList = new ArrayList(i);
            for (int i2 = 0; i2 != i; i2++) {
                arrayList.add(parcel.readParcelable(ResourceListModel.class.getClassLoader()));
            }
            return new ResourceListModel(arrayList, parcel.createStringArrayList(), parcel.readString(), parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final ResourceListModel[] newArray(int i) {
            return new ResourceListModel[i];
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int i) {
        Intrinsics.checkNotNullParameter(out, "out");
        List<? extends ResourceListBean> list = this.resource_list;
        out.writeInt(list.size());
        Iterator<? extends ResourceListBean> it = list.iterator();
        while (it.hasNext()) {
            out.writeParcelable(it.next(), i);
        }
        out.writeStringList(this.url_prefix);
        out.writeString(this.icon_uri);
        out.writeString(this.params);
    }

    public static class ResourceListBean implements Serializable, Parcelable {
        public static final Parcelable.Creator<ResourceListBean> CREATOR = new Creator();
        public String name;
        public String resource_uri;
        public String value;

        public static final class Creator implements Parcelable.Creator<ResourceListBean> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final ResourceListBean createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new ResourceListBean(parcel.readString(), parcel.readString(), parcel.readString());
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final ResourceListBean[] newArray(int i) {
                return new ResourceListBean[i];
            }
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel out, int i) {
            Intrinsics.checkNotNullParameter(out, "out");
            out.writeString(this.name);
            out.writeString(this.value);
            out.writeString(this.resource_uri);
        }

        public String getName() {
            return this.name;
        }

        public String getResource_uri() {
            return this.resource_uri;
        }

        public String getValue() {
            return this.value;
        }

        public ResourceListBean() {
            this(null, null, null);
        }

        public String getResourceUrl() {
            return getResource_uri();
        }

        public void setName(String str) {
            this.name = str;
        }

        public void setResourceUrl(String str) {
            setResource_uri(str);
        }

        public void setResource_uri(String str) {
            this.resource_uri = str;
        }

        public void setValue(String str) {
            this.value = str;
        }

        public ResourceListBean(String str, String str2, String str3) {
            this.name = str;
            this.value = str2;
            this.resource_uri = str3;
        }
    }

    public String getIcon_uri() {
        return this.icon_uri;
    }

    public String getParams() {
        return this.params;
    }

    public List<ResourceListBean> getResource_list() {
        return this.resource_list;
    }

    public List<String> getUrl_prefix() {
        return this.url_prefix;
    }

    public String getIconUri() {
        return getIcon_uri();
    }

    public String getParam() {
        return getParams();
    }

    public List<ResourceListBean> getResourceList() {
        return getResource_list();
    }

    public List<String> getUrlPrefix() {
        return getUrl_prefix();
    }

    public ResourceListModel() {
        this(new ArrayList(), new ArrayList(), null, null);
    }

    public void setIconUri(String str) {
        setIcon_uri(str);
    }

    public void setIcon_uri(String str) {
        this.icon_uri = str;
    }

    public void setParam(String str) {
        setParams(str);
    }

    public void setParams(String str) {
        this.params = str;
    }

    public void setResource_list(List<? extends ResourceListBean> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.resource_list = list;
    }

    public void setUrl_prefix(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.url_prefix = list;
    }

    public void setResourceList(List<? extends ResourceListBean> value) {
        Intrinsics.checkNotNullParameter(value, "value");
        setResource_list(value);
    }

    public void setUrlPrefix(List<String> value) {
        Intrinsics.checkNotNullParameter(value, "value");
        setUrl_prefix(value);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ResourceListModel(ResourceListModel origin) {
        this(origin.getResource_list(), origin.getUrl_prefix(), origin.getIcon_uri(), origin.getParams());
        Intrinsics.checkNotNullParameter(origin, "origin");
    }

    public ResourceListModel(List<? extends ResourceListBean> resource_list, List<String> url_prefix, String str, String str2) {
        Intrinsics.checkNotNullParameter(resource_list, "resource_list");
        Intrinsics.checkNotNullParameter(url_prefix, "url_prefix");
        this.resource_list = resource_list;
        this.url_prefix = url_prefix;
        this.icon_uri = str;
        this.params = str2;
    }
}
