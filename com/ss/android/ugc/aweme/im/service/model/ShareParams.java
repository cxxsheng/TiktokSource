package com.ss.android.ugc.aweme.im.service.model;

import X.C1842360xvz;
import android.os.Parcel;
import android.os.Parcelable;
import com.ss.android.ugc.aweme.im.service.model.ShareParams;
import com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback;
import com.ss.android.ugc.aweme.sharer.ui.ITipParams;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class ShareParams implements Parcelable {
    public static final C1842360xvz CREATOR = new Parcelable.Creator<ShareParams>() { // from class: X.0xvz
        @Override // android.os.Parcelable.Creator
        public final ShareParams[] newArray(int i) {
            return new ShareParams[i];
        }

        @Override // android.os.Parcelable.Creator
        public final ShareParams createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            ShareParams shareParams = new ShareParams();
            shareParams.a = parcel.readString();
            ArrayList arrayList = new ArrayList();
            parcel.readList(arrayList, ShareParams.class.getClassLoader());
            shareParams.b = arrayList;
            shareParams.c = (SharePackage) parcel.readParcelable(ShareParams.class.getClassLoader());
            shareParams.d = parcel.readSerializable();
            shareParams.e = parcel.readString();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            parcel.readMap(linkedHashMap, ShareParams.class.getClassLoader());
            shareParams.g = linkedHashMap;
            boolean z = true;
            if (parcel.readInt() != 1) {
                z = false;
            }
            shareParams.h = Boolean.valueOf(z);
            return shareParams;
        }
    };
    public String a;
    public List<IMContact> b;
    public SharePackage c;
    public Serializable d;
    public String e;
    public IImShareCallback f;
    public Map<String, String> g;
    public Boolean h;
    public ITipParams i;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.a);
        dest.writeList(this.b);
        dest.writeParcelable(this.c, i);
        dest.writeValue(this.d);
        dest.writeString(this.e);
        dest.writeMap(this.g);
        dest.writeInt(Intrinsics.areEqual(this.h, Boolean.TRUE) ? 1 : 0);
    }
}
