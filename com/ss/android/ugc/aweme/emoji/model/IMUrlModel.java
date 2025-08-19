package com.ss.android.ugc.aweme.emoji.model;

import X.C445510HSg;
import X.C558660Lor;
import android.os.Parcel;
import android.os.Parcelable;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.emoji.model.IMUrlModel;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class IMUrlModel extends UrlModel {

    /* renamed from: CREATOR, reason: collision with other field name */
    public static final Parcelable.Creator<IMUrlModel> f32CREATOR = new C445510HSg(IMUrlModel.class);
    public static final C558660Lor CREATOR = new Parcelable.Creator<IMUrlModel>() { // from class: X.0Lor
        @Override // android.os.Parcelable.Creator
        public final IMUrlModel[] newArray(int i) {
            return new IMUrlModel[i];
        }

        @Override // android.os.Parcelable.Creator
        public final IMUrlModel createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new IMUrlModel(parcel);
        }
    };

    @Override // com.ss.android.ugc.aweme.base.model.UrlModel, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public IMUrlModel() {
        this((UrlModel) null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IMUrlModel(Parcel parcel) {
        this((UrlModel) null);
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        this.uri = parcel.readString();
        this.urlList = parcel.createStringArrayList();
        setWidth(Integer.valueOf(parcel.readInt()));
        setHeight(Integer.valueOf(parcel.readInt()));
        setUrlKey(parcel.readString());
        setSize(parcel.readLong());
        setFileHash(parcel.readString());
        this.aK = parcel.readString();
        this.fileCheckSum = parcel.readString();
        this.downUrlList = parcel.createStringArrayList();
        this.bgimgUrl = parcel.readString();
    }

    public IMUrlModel(UrlModel urlModel) {
        String uri;
        List<String> urlList;
        String urlKey;
        long size;
        String fileHash;
        String aKVar;
        String fileCheckSum;
        List<String> downUrlList;
        int height;
        int width;
        if (urlModel != null) {
            uri = urlModel.getUri();
        } else {
            uri = null;
        }
        this.uri = uri;
        if (urlModel != null) {
            urlList = urlModel.getUrlList();
        } else {
            urlList = null;
        }
        this.urlList = urlList;
        setWidth((urlModel == null || (width = urlModel.getWidth()) == null) ? 0 : width);
        setHeight((urlModel == null || (height = urlModel.getHeight()) == null) ? 0 : height);
        if (urlModel != null) {
            urlKey = urlModel.getUrlKey();
        } else {
            urlKey = null;
        }
        setUrlKey(urlKey);
        if (urlModel != null) {
            size = urlModel.getSize();
        } else {
            size = 0;
        }
        setSize(size);
        if (urlModel != null) {
            fileHash = urlModel.getFileHash();
        } else {
            fileHash = null;
        }
        setFileHash(fileHash);
        if (urlModel != null) {
            aKVar = urlModel.getaK();
        } else {
            aKVar = null;
        }
        this.aK = aKVar;
        if (urlModel != null) {
            fileCheckSum = urlModel.getFileCheckSum();
        } else {
            fileCheckSum = null;
        }
        this.fileCheckSum = fileCheckSum;
        if (urlModel != null) {
            downUrlList = urlModel.getDownUrlList();
        } else {
            downUrlList = null;
        }
        this.downUrlList = downUrlList;
        this.bgimgUrl = urlModel != null ? urlModel.bgimgUrl : null;
    }

    @Override // com.ss.android.ugc.aweme.base.model.UrlModel, android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.uri);
        dest.writeStringList(this.urlList);
        Integer width = getWidth();
        Intrinsics.checkNotNullExpressionValue(width, "getWidth(...)");
        dest.writeInt(width.intValue());
        Integer height = getHeight();
        Intrinsics.checkNotNullExpressionValue(height, "getHeight(...)");
        dest.writeInt(height.intValue());
        dest.writeString(getUrlKey());
        dest.writeLong(getSize());
        dest.writeString(getFileHash());
        dest.writeString(this.aK);
        dest.writeString(this.fileCheckSum);
        dest.writeStringList(this.downUrlList);
        dest.writeString(this.bgimgUrl);
    }
}
