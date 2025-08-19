package com.ss.android.ugc.dynamic.network.api;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.retrofit2.http.Query;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.dynamic.network.BaseResponse;
import com.ss.android.ugc.dynamic.network.api.PreloadImageApi;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.Observable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;
import kotlin.jvm.internal.Intrinsics;
import retrofit2.http.GET;

/* loaded from: classes5.dex */
public final class PreloadImageApi {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(544));

    public interface Api {
        @GET("/aweme/commercial_shooter/preload")
        Observable<BaseResponse<PreloadInfo>> preload(@Query("activity_id") String str, @Query(Constants.EXTRA_KEY_APP_VERSION) String str2, @Query("effect_sdk_version") String str3, @Query("preload_type") int i);
    }

    public static final class PreloadInfo extends BaseResponse<PreloadInfo> implements Parcelable {
        public static final Parcelable.Creator<PreloadInfo> CREATOR = new Parcelable.Creator<PreloadInfo>() { // from class: X.0Krv
            @Override // android.os.Parcelable.Creator
            public final PreloadImageApi.PreloadInfo[] newArray(int i) {
                return new PreloadImageApi.PreloadInfo[i];
            }

            @Override // android.os.Parcelable.Creator
            public final PreloadImageApi.PreloadInfo createFromParcel(Parcel parcel) {
                PreloadImageApi.Resource resourceCreateFromParcel;
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                ArrayList<String> arrayListCreateStringArrayList = parcel.createStringArrayList();
                if (parcel.readInt() == 0) {
                    resourceCreateFromParcel = null;
                } else {
                    resourceCreateFromParcel = PreloadImageApi.Resource.CREATOR.createFromParcel(parcel);
                }
                return new PreloadImageApi.PreloadInfo(arrayListCreateStringArrayList, resourceCreateFromParcel, parcel.createStringArrayList());
            }
        };

        @SerializedName("resource_list")
        public final List<String> frontImageList;

        @SerializedName("resource_list_new")
        public final Resource resource;

        @SerializedName("url_prefix")
        public final List<String> urlPrefix;

        public final PreloadInfo copy(List<String> list, Resource resource, List<String> list2) {
            return new PreloadInfo(list, resource, list2);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof PreloadInfo)) {
                return false;
            }
            PreloadInfo preloadInfo = (PreloadInfo) obj;
            return Intrinsics.areEqual(this.frontImageList, preloadInfo.frontImageList) && Intrinsics.areEqual(this.resource, preloadInfo.resource) && Intrinsics.areEqual(this.urlPrefix, preloadInfo.urlPrefix);
        }

        public int hashCode() {
            List<String> list = this.frontImageList;
            int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
            Resource resource = this.resource;
            int iHashCode2 = (iHashCode + (resource == null ? 0 : resource.hashCode())) * 31;
            List<String> list2 = this.urlPrefix;
            return iHashCode2 + (list2 != null ? list2.hashCode() : 0);
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("PreloadInfo(frontImageList=");
            sb.append(this.frontImageList);
            sb.append(", resource=");
            sb.append(this.resource);
            sb.append(", urlPrefix=");
            sb.append(this.urlPrefix);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int i) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeStringList(this.frontImageList);
            Resource resource = this.resource;
            if (resource == null) {
                dest.writeInt(0);
            } else {
                dest.writeInt(1);
                resource.writeToParcel(dest, i);
            }
            dest.writeStringList(this.urlPrefix);
        }

        public final List<String> getFrontImageList() {
            return this.frontImageList;
        }

        public final Resource getResource() {
            return this.resource;
        }

        public final List<String> getUrlPrefix() {
            return this.urlPrefix;
        }

        public PreloadInfo() {
            this(CollectionsKt__CollectionsKt.emptyList(), null, CollectionsKt__CollectionsKt.emptyList());
        }

        public PreloadInfo(List<String> list, Resource resource, List<String> list2) {
            super(0, "", "", null);
            this.frontImageList = list;
            this.resource = resource;
            this.urlPrefix = list2;
        }
    }

    public static final class Resource implements Parcelable {
        public static final Parcelable.Creator<Resource> CREATOR = new Parcelable.Creator<Resource>() { // from class: X.0Kry
            @Override // android.os.Parcelable.Creator
            public final PreloadImageApi.Resource[] newArray(int i) {
                return new PreloadImageApi.Resource[i];
            }

            @Override // android.os.Parcelable.Creator
            public final PreloadImageApi.Resource createFromParcel(Parcel parcel) {
                ArrayList arrayList;
                ArrayList arrayList2;
                ArrayList arrayList3;
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                ArrayList arrayList4 = null;
                if (parcel.readInt() == 0) {
                    arrayList = null;
                } else {
                    int i = parcel.readInt();
                    arrayList = new ArrayList(i);
                    for (int i2 = 0; i2 != i; i2++) {
                        arrayList.add(PreloadImageApi.ResourceItem.CREATOR.createFromParcel(parcel));
                    }
                }
                if (parcel.readInt() == 0) {
                    arrayList2 = null;
                } else {
                    int i3 = parcel.readInt();
                    arrayList2 = new ArrayList(i3);
                    for (int i4 = 0; i4 != i3; i4++) {
                        arrayList2.add(PreloadImageApi.ResourceItem.CREATOR.createFromParcel(parcel));
                    }
                }
                if (parcel.readInt() == 0) {
                    arrayList3 = null;
                } else {
                    int i5 = parcel.readInt();
                    arrayList3 = new ArrayList(i5);
                    for (int i6 = 0; i6 != i5; i6++) {
                        arrayList3.add(PreloadImageApi.ResourceItem.CREATOR.createFromParcel(parcel));
                    }
                }
                if (parcel.readInt() != 0) {
                    int i7 = parcel.readInt();
                    arrayList4 = new ArrayList(i7);
                    for (int i8 = 0; i8 != i7; i8++) {
                        arrayList4.add(PreloadImageApi.ResourceItem.CREATOR.createFromParcel(parcel));
                    }
                }
                return new PreloadImageApi.Resource(arrayList, arrayList2, arrayList3, arrayList4);
            }
        };

        @SerializedName("audio")
        public final List<ResourceItem> audioList;

        @SerializedName("effect")
        public final List<ResourceItem> effectList;

        @SerializedName("image")
        public final List<ResourceItem> imageList;

        @SerializedName("template")
        public final List<ResourceItem> templateList;

        public final Resource copy(List<ResourceItem> list, List<ResourceItem> list2, List<ResourceItem> list3, List<ResourceItem> list4) {
            return new Resource(list, list2, list3, list4);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Resource)) {
                return false;
            }
            Resource resource = (Resource) obj;
            return Intrinsics.areEqual(this.imageList, resource.imageList) && Intrinsics.areEqual(this.audioList, resource.audioList) && Intrinsics.areEqual(this.effectList, resource.effectList) && Intrinsics.areEqual(this.templateList, resource.templateList);
        }

        public int hashCode() {
            List<ResourceItem> list = this.imageList;
            int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
            List<ResourceItem> list2 = this.audioList;
            int iHashCode2 = (iHashCode + (list2 == null ? 0 : list2.hashCode())) * 31;
            List<ResourceItem> list3 = this.effectList;
            int iHashCode3 = (iHashCode2 + (list3 == null ? 0 : list3.hashCode())) * 31;
            List<ResourceItem> list4 = this.templateList;
            return iHashCode3 + (list4 != null ? list4.hashCode() : 0);
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Resource(imageList=");
            sb.append(this.imageList);
            sb.append(", audioList=");
            sb.append(this.audioList);
            sb.append(", effectList=");
            sb.append(this.effectList);
            sb.append(", templateList=");
            sb.append(this.templateList);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int i) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            List<ResourceItem> list = this.imageList;
            if (list == null) {
                dest.writeInt(0);
            } else {
                dest.writeInt(1);
                dest.writeInt(list.size());
                Iterator<ResourceItem> it = list.iterator();
                while (it.hasNext()) {
                    it.next().writeToParcel(dest, i);
                }
            }
            List<ResourceItem> list2 = this.audioList;
            if (list2 == null) {
                dest.writeInt(0);
            } else {
                dest.writeInt(1);
                dest.writeInt(list2.size());
                Iterator<ResourceItem> it2 = list2.iterator();
                while (it2.hasNext()) {
                    it2.next().writeToParcel(dest, i);
                }
            }
            List<ResourceItem> list3 = this.effectList;
            if (list3 == null) {
                dest.writeInt(0);
            } else {
                dest.writeInt(1);
                dest.writeInt(list3.size());
                Iterator<ResourceItem> it3 = list3.iterator();
                while (it3.hasNext()) {
                    it3.next().writeToParcel(dest, i);
                }
            }
            List<ResourceItem> list4 = this.templateList;
            if (list4 == null) {
                dest.writeInt(0);
                return;
            }
            dest.writeInt(1);
            dest.writeInt(list4.size());
            Iterator<ResourceItem> it4 = list4.iterator();
            while (it4.hasNext()) {
                it4.next().writeToParcel(dest, i);
            }
        }

        public final List<ResourceItem> getAudioList() {
            return this.audioList;
        }

        public final List<ResourceItem> getEffectList() {
            return this.effectList;
        }

        public final List<ResourceItem> getImageList() {
            return this.imageList;
        }

        public final List<ResourceItem> getTemplateList() {
            return this.templateList;
        }

        public Resource() {
            this(CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList());
        }

        public Resource(List<ResourceItem> list, List<ResourceItem> list2, List<ResourceItem> list3, List<ResourceItem> list4) {
            this.imageList = list;
            this.audioList = list2;
            this.effectList = list3;
            this.templateList = list4;
        }
    }

    public static final class ResourceItem implements Parcelable {
        public static final Parcelable.Creator<ResourceItem> CREATOR = new Parcelable.Creator<ResourceItem>() { // from class: X.0Krz
            @Override // android.os.Parcelable.Creator
            public final PreloadImageApi.ResourceItem[] newArray(int i) {
                return new PreloadImageApi.ResourceItem[i];
            }

            @Override // android.os.Parcelable.Creator
            public final PreloadImageApi.ResourceItem createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new PreloadImageApi.ResourceItem(parcel.readString(), parcel.readInt(), parcel.readInt());
            }
        };

        @SerializedName("load_type")
        public final int loadType;

        @SerializedName("resource_id")
        public final String resourceId;

        @SerializedName("r_type")
        public final int resourceType;

        public final ResourceItem copy(String str, int i, int i2) {
            return new ResourceItem(str, i, i2);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ResourceItem)) {
                return false;
            }
            ResourceItem resourceItem = (ResourceItem) obj;
            return Intrinsics.areEqual(this.resourceId, resourceItem.resourceId) && this.resourceType == resourceItem.resourceType && this.loadType == resourceItem.loadType;
        }

        public int hashCode() {
            String str = this.resourceId;
            return ((((str == null ? 0 : str.hashCode()) * 31) + this.resourceType) * 31) + this.loadType;
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ResourceItem(resourceId=");
            sb.append(this.resourceId);
            sb.append(", resourceType=");
            sb.append(this.resourceType);
            sb.append(", loadType=");
            sb.append(this.loadType);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int i) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeString(this.resourceId);
            dest.writeInt(this.resourceType);
            dest.writeInt(this.loadType);
        }

        public final int getLoadType() {
            return this.loadType;
        }

        public final String getResourceId() {
            return this.resourceId;
        }

        public final int getResourceType() {
            return this.resourceType;
        }

        public ResourceItem() {
            this(null, 0, 0);
        }

        public ResourceItem(String str, int i, int i2) {
            this.resourceId = str;
            this.resourceType = i;
            this.loadType = i2;
        }
    }
}
