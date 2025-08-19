package com.ss.android.ugc.aweme.aigc_kmp.server.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcProcessRequest;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcRequestMeta;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcResource;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.SceneParam;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class AigcProcessRequest implements Parcelable, Serializable {
    public static final Parcelable.Creator<AigcProcessRequest> CREATOR = new Parcelable.Creator<AigcProcessRequest>() { // from class: X.0GFG
        @Override // android.os.Parcelable.Creator
        public final AigcProcessRequest[] newArray(int i) {
            return new AigcProcessRequest[i];
        }

        @Override // android.os.Parcelable.Creator
        public final AigcProcessRequest createFromParcel(Parcel parcel) {
            SceneParam sceneParamCreateFromParcel;
            boolean z;
            Boolean boolValueOf;
            ArrayList arrayList;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            AigcRequestMeta aigcRequestMetaCreateFromParcel = null;
            if (parcel.readInt() == 0) {
                sceneParamCreateFromParcel = null;
            } else {
                sceneParamCreateFromParcel = SceneParam.CREATOR.createFromParcel(parcel);
            }
            SceneParam sceneParam = sceneParamCreateFromParcel;
            if (parcel.readInt() == 0) {
                boolValueOf = null;
            } else {
                if (parcel.readInt() != 0) {
                    z = true;
                } else {
                    z = false;
                }
                boolValueOf = Boolean.valueOf(z);
            }
            String string = parcel.readString();
            if (parcel.readInt() == 0) {
                arrayList = null;
            } else {
                int i = parcel.readInt();
                arrayList = new ArrayList(i);
                for (int i2 = 0; i2 != i; i2++) {
                    arrayList.add(AigcResource.CREATOR.createFromParcel(parcel));
                }
            }
            if (parcel.readInt() != 0) {
                aigcRequestMetaCreateFromParcel = AigcRequestMeta.CREATOR.createFromParcel(parcel);
            }
            return new AigcProcessRequest(sceneParam, boolValueOf, string, arrayList, aigcRequestMetaCreateFromParcel);
        }
    };

    @SerializedName("aigc_request_meta")
    public final AigcRequestMeta aigcRequestMeta;

    @SerializedName("is_async")
    public final Boolean isAsync;

    @SerializedName("req_json")
    public final String reqJson;

    @SerializedName("resource_list")
    public final List<AigcResource> resourceList;

    @SerializedName(Scene.SCENE_SERVICE)
    public final SceneParam scene;

    public final AigcProcessRequest copy(SceneParam sceneParam, Boolean bool, String str, List<AigcResource> list, AigcRequestMeta aigcRequestMeta) {
        return new AigcProcessRequest(sceneParam, bool, str, list, aigcRequestMeta);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AigcProcessRequest)) {
            return false;
        }
        AigcProcessRequest aigcProcessRequest = (AigcProcessRequest) obj;
        return Intrinsics.areEqual(this.scene, aigcProcessRequest.scene) && Intrinsics.areEqual(this.isAsync, aigcProcessRequest.isAsync) && Intrinsics.areEqual(this.reqJson, aigcProcessRequest.reqJson) && Intrinsics.areEqual(this.resourceList, aigcProcessRequest.resourceList) && Intrinsics.areEqual(this.aigcRequestMeta, aigcProcessRequest.aigcRequestMeta);
    }

    public final String getModelId() {
        return "";
    }

    public int hashCode() {
        SceneParam sceneParam = this.scene;
        int iHashCode = (sceneParam == null ? 0 : sceneParam.hashCode()) * 31;
        Boolean bool = this.isAsync;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        String str = this.reqJson;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        List<AigcResource> list = this.resourceList;
        int iHashCode4 = (iHashCode3 + (list == null ? 0 : list.hashCode())) * 31;
        AigcRequestMeta aigcRequestMeta = this.aigcRequestMeta;
        return iHashCode4 + (aigcRequestMeta != null ? aigcRequestMeta.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AigcProcessRequest(scene=");
        sb.append(this.scene);
        sb.append(", isAsync=");
        sb.append(this.isAsync);
        sb.append(", reqJson=");
        sb.append(this.reqJson);
        sb.append(", resourceList=");
        sb.append(this.resourceList);
        sb.append(", aigcRequestMeta=");
        sb.append(this.aigcRequestMeta);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        SceneParam sceneParam = this.scene;
        if (sceneParam == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            sceneParam.writeToParcel(dest, i);
        }
        Boolean bool = this.isAsync;
        if (bool == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool.booleanValue() ? 1 : 0);
        }
        dest.writeString(this.reqJson);
        List<AigcResource> list = this.resourceList;
        if (list == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(list.size());
            Iterator<AigcResource> it = list.iterator();
            while (it.hasNext()) {
                it.next().writeToParcel(dest, i);
            }
        }
        AigcRequestMeta aigcRequestMeta = this.aigcRequestMeta;
        if (aigcRequestMeta == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            aigcRequestMeta.writeToParcel(dest, i);
        }
    }

    public final AigcRequestMeta getAigcRequestMeta() {
        return this.aigcRequestMeta;
    }

    public final AigcRequestMeta getAigcRequestMetaImpl() {
        return this.aigcRequestMeta;
    }

    public final Boolean getIsAsync() {
        return this.isAsync;
    }

    public final Boolean getIsAsyncImpl() {
        return this.isAsync;
    }

    public final String getReqJson() {
        return this.reqJson;
    }

    public final String getReqJsonImpl() {
        return this.reqJson;
    }

    public final List<AigcResource> getResourceList() {
        return this.resourceList;
    }

    public final List<AigcResource> getResourceListImpl() {
        return this.resourceList;
    }

    public final SceneParam getScene() {
        return this.scene;
    }

    public final SceneParam getSceneImpl() {
        return this.scene;
    }

    public AigcProcessRequest() {
        this(null, Boolean.FALSE, null, null, null);
    }

    public AigcProcessRequest(SceneParam sceneParam, Boolean bool, String str, List<AigcResource> list, AigcRequestMeta aigcRequestMeta) {
        this.scene = sceneParam;
        this.isAsync = bool;
        this.reqJson = str;
        this.resourceList = list;
        this.aigcRequestMeta = aigcRequestMeta;
    }

    public AigcProcessRequest(SceneParam sceneParam, Boolean bool, String str, List<AigcResource> list, String str2, AigcRequestMeta aigcRequestMeta) {
        this(sceneParam == null ? new SceneParam("", "", (CustomParams) null) : sceneParam, bool, str, list, aigcRequestMeta);
    }
}
