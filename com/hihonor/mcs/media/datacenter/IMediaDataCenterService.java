package com.hihonor.mcs.media.datacenter;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import com.hihonor.mcs.media.datacenter.IMediaDataCenterCallback;
import com.hihonor.mcs.media.datacenter.search.Recommendation;
import com.hihonor.mcs.media.datacenter.search.SearchRequest;
import com.hihonor.mcs.media.datacenter.search.SearchResult;
import com.hihonor.mcs.media.datacenter.thumbmanager.PortraitCropRequest;
import com.hihonor.mcs.media.datacenter.thumbmanager.ThumbRequest;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes43.dex */
public interface IMediaDataCenterService extends IInterface {

    public static class Default implements IMediaDataCenterService {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.hihonor.mcs.media.datacenter.IMediaDataCenterService
        public SearchResult getSearchLocalResultCount(int i, String str, List<Recommendation> list) {
            return null;
        }

        @Override // com.hihonor.mcs.media.datacenter.IMediaDataCenterService
        public List getSupportedFeatures() {
            return null;
        }

        @Override // com.hihonor.mcs.media.datacenter.IMediaDataCenterService
        public boolean initSearch() {
            return false;
        }

        @Override // com.hihonor.mcs.media.datacenter.IMediaDataCenterService
        public void registerDataCenterCallback(IMediaDataCenterCallback iMediaDataCenterCallback) {
        }

        @Override // com.hihonor.mcs.media.datacenter.IMediaDataCenterService
        public void releaseSearch() {
        }

        @Override // com.hihonor.mcs.media.datacenter.IMediaDataCenterService
        public void requestPortraitThumb(int i, PortraitCropRequest portraitCropRequest) {
        }

        @Override // com.hihonor.mcs.media.datacenter.IMediaDataCenterService
        public void requestThumbnail(int i, ThumbRequest thumbRequest) {
        }

        @Override // com.hihonor.mcs.media.datacenter.IMediaDataCenterService
        public SearchResult search(SearchRequest searchRequest) {
            return null;
        }

        @Override // com.hihonor.mcs.media.datacenter.IMediaDataCenterService
        public SearchResult searchLocal(int i, String str, List<Recommendation> list, int i2, int i3) {
            return null;
        }

        @Override // com.hihonor.mcs.media.datacenter.IMediaDataCenterService
        public SearchResult searchLocalRecommend(int i, String str, List<Recommendation> list, boolean z) {
            return null;
        }

        @Override // com.hihonor.mcs.media.datacenter.IMediaDataCenterService
        public void setClientInfo(Bundle bundle) {
        }
    }

    public static abstract class Stub extends Binder implements IMediaDataCenterService {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        public static class Proxy implements IMediaDataCenterService {
            public IBinder mRemote;

            public String getInterfaceDescriptor() {
                return "com.hihonor.mcs.media.datacenter.IMediaDataCenterService";
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            @Override // com.hihonor.mcs.media.datacenter.IMediaDataCenterService
            public List getSupportedFeatures() {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.hihonor.mcs.media.datacenter.IMediaDataCenterService");
                    this.mRemote.transact(4, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readArrayList(getClass().getClassLoader());
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.hihonor.mcs.media.datacenter.IMediaDataCenterService
            public boolean initSearch() {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.hihonor.mcs.media.datacenter.IMediaDataCenterService");
                    boolean z = false;
                    this.mRemote.transact(8, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    if (parcelObtain2.readInt() != 0) {
                        z = true;
                    }
                    return z;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.hihonor.mcs.media.datacenter.IMediaDataCenterService
            public void releaseSearch() {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.hihonor.mcs.media.datacenter.IMediaDataCenterService");
                    this.mRemote.transact(9, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // com.hihonor.mcs.media.datacenter.IMediaDataCenterService
            public void registerDataCenterCallback(IMediaDataCenterCallback iMediaDataCenterCallback) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.hihonor.mcs.media.datacenter.IMediaDataCenterService");
                    parcelObtain.writeStrongInterface(iMediaDataCenterCallback);
                    this.mRemote.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.hihonor.mcs.media.datacenter.IMediaDataCenterService
            public SearchResult search(SearchRequest searchRequest) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.hihonor.mcs.media.datacenter.IMediaDataCenterService");
                    _Parcel.writeTypedObject(parcelObtain, searchRequest, 0);
                    this.mRemote.transact(11, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return (SearchResult) _Parcel.readTypedObject(parcelObtain2, SearchResult.CREATOR);
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.hihonor.mcs.media.datacenter.IMediaDataCenterService
            public void setClientInfo(Bundle bundle) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.hihonor.mcs.media.datacenter.IMediaDataCenterService");
                    _Parcel.writeTypedObject(parcelObtain, bundle, 0);
                    this.mRemote.transact(10, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.hihonor.mcs.media.datacenter.IMediaDataCenterService
            public void requestPortraitThumb(int i, PortraitCropRequest portraitCropRequest) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.hihonor.mcs.media.datacenter.IMediaDataCenterService");
                    parcelObtain.writeInt(i);
                    _Parcel.writeTypedObject(parcelObtain, portraitCropRequest, 0);
                    this.mRemote.transact(3, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.hihonor.mcs.media.datacenter.IMediaDataCenterService
            public void requestThumbnail(int i, ThumbRequest thumbRequest) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.hihonor.mcs.media.datacenter.IMediaDataCenterService");
                    parcelObtain.writeInt(i);
                    _Parcel.writeTypedObject(parcelObtain, thumbRequest, 0);
                    this.mRemote.transact(2, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.hihonor.mcs.media.datacenter.IMediaDataCenterService
            public SearchResult getSearchLocalResultCount(int i, String str, List<Recommendation> list) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.hihonor.mcs.media.datacenter.IMediaDataCenterService");
                    parcelObtain.writeInt(i);
                    parcelObtain.writeString(str);
                    _Parcel.writeTypedList(parcelObtain, list, 0);
                    this.mRemote.transact(5, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return (SearchResult) _Parcel.readTypedObject(parcelObtain2, SearchResult.CREATOR);
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.hihonor.mcs.media.datacenter.IMediaDataCenterService
            public SearchResult searchLocalRecommend(int i, String str, List<Recommendation> list, boolean z) {
                int i2;
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.hihonor.mcs.media.datacenter.IMediaDataCenterService");
                    parcelObtain.writeInt(i);
                    parcelObtain.writeString(str);
                    _Parcel.writeTypedList(parcelObtain, list, 0);
                    if (z) {
                        i2 = 1;
                    } else {
                        i2 = 0;
                    }
                    parcelObtain.writeInt(i2);
                    this.mRemote.transact(6, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return (SearchResult) _Parcel.readTypedObject(parcelObtain2, SearchResult.CREATOR);
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.hihonor.mcs.media.datacenter.IMediaDataCenterService
            public SearchResult searchLocal(int i, String str, List<Recommendation> list, int i2, int i3) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.hihonor.mcs.media.datacenter.IMediaDataCenterService");
                    parcelObtain.writeInt(i);
                    parcelObtain.writeString(str);
                    _Parcel.writeTypedList(parcelObtain, list, 0);
                    parcelObtain.writeInt(i2);
                    parcelObtain.writeInt(i3);
                    this.mRemote.transact(7, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return (SearchResult) _Parcel.readTypedObject(parcelObtain2, SearchResult.CREATOR);
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, "com.hihonor.mcs.media.datacenter.IMediaDataCenterService");
        }

        public static IMediaDataCenterService asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.hihonor.mcs.media.datacenter.IMediaDataCenterService");
            if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof IMediaDataCenterService)) {
                return (IMediaDataCenterService) iInterfaceQueryLocalInterface;
            }
            return new Proxy(iBinder);
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            boolean z;
            if (i >= 1) {
                if (i <= 16777215) {
                    parcel.enforceInterface("com.hihonor.mcs.media.datacenter.IMediaDataCenterService");
                } else if (i == 1598968902) {
                    parcel2.writeString("com.hihonor.mcs.media.datacenter.IMediaDataCenterService");
                    return true;
                }
                switch (i) {
                    case 1:
                        registerDataCenterCallback(IMediaDataCenterCallback.Stub.asInterface(parcel.readStrongBinder()));
                        parcel2.writeNoException();
                        return true;
                    case 2:
                        requestThumbnail(parcel.readInt(), (ThumbRequest) _Parcel.readTypedObject(parcel, ThumbRequest.CREATOR));
                        parcel2.writeNoException();
                        return true;
                    case 3:
                        requestPortraitThumb(parcel.readInt(), (PortraitCropRequest) _Parcel.readTypedObject(parcel, PortraitCropRequest.CREATOR));
                        parcel2.writeNoException();
                        return true;
                    case 4:
                        List supportedFeatures = getSupportedFeatures();
                        parcel2.writeNoException();
                        parcel2.writeList(supportedFeatures);
                        return true;
                    case 5:
                        SearchResult searchLocalResultCount = getSearchLocalResultCount(parcel.readInt(), parcel.readString(), parcel.createTypedArrayList(Recommendation.CREATOR));
                        parcel2.writeNoException();
                        _Parcel.writeTypedObject(parcel2, searchLocalResultCount, 1);
                        return true;
                    case 6:
                        int i3 = parcel.readInt();
                        String string = parcel.readString();
                        ArrayList arrayListCreateTypedArrayList = parcel.createTypedArrayList(Recommendation.CREATOR);
                        if (parcel.readInt() != 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        SearchResult searchResultSearchLocalRecommend = searchLocalRecommend(i3, string, arrayListCreateTypedArrayList, z);
                        parcel2.writeNoException();
                        _Parcel.writeTypedObject(parcel2, searchResultSearchLocalRecommend, 1);
                        return true;
                    case 7:
                        SearchResult searchResultSearchLocal = searchLocal(parcel.readInt(), parcel.readString(), parcel.createTypedArrayList(Recommendation.CREATOR), parcel.readInt(), parcel.readInt());
                        parcel2.writeNoException();
                        _Parcel.writeTypedObject(parcel2, searchResultSearchLocal, 1);
                        return true;
                    case 8:
                        boolean zInitSearch = initSearch();
                        parcel2.writeNoException();
                        parcel2.writeInt(zInitSearch ? 1 : 0);
                        return true;
                    case 9:
                        releaseSearch();
                        parcel2.writeNoException();
                        return true;
                    case 10:
                        setClientInfo((Bundle) _Parcel.readTypedObject(parcel, Bundle.CREATOR));
                        parcel2.writeNoException();
                        return true;
                    case 11:
                        SearchResult searchResultSearch = search((SearchRequest) _Parcel.readTypedObject(parcel, SearchRequest.CREATOR));
                        parcel2.writeNoException();
                        _Parcel.writeTypedObject(parcel2, searchResultSearch, 1);
                        return true;
                }
            }
            return super.onTransact(i, parcel, parcel2, i2);
        }
    }

    SearchResult getSearchLocalResultCount(int i, String str, List<Recommendation> list);

    List getSupportedFeatures();

    boolean initSearch();

    void registerDataCenterCallback(IMediaDataCenterCallback iMediaDataCenterCallback);

    void releaseSearch();

    void requestPortraitThumb(int i, PortraitCropRequest portraitCropRequest);

    void requestThumbnail(int i, ThumbRequest thumbRequest);

    SearchResult search(SearchRequest searchRequest);

    SearchResult searchLocal(int i, String str, List<Recommendation> list, int i2, int i3);

    SearchResult searchLocalRecommend(int i, String str, List<Recommendation> list, boolean z);

    void setClientInfo(Bundle bundle);

    public static class _Parcel {
        public static <T> T readTypedObject(Parcel parcel, Parcelable.Creator<T> creator) {
            if (parcel.readInt() != 0) {
                return creator.createFromParcel(parcel);
            }
            return null;
        }

        public static <T extends Parcelable> void writeTypedObject(Parcel parcel, T t2, int i) {
            if (t2 != null) {
                parcel.writeInt(1);
                t2.writeToParcel(parcel, i);
            } else {
                parcel.writeInt(0);
            }
        }

        public static <T extends Parcelable> void writeTypedList(Parcel parcel, List<T> list, int i) {
            if (list == null) {
                parcel.writeInt(-1);
                return;
            }
            int size = list.size();
            parcel.writeInt(size);
            for (int i2 = 0; i2 < size; i2++) {
                writeTypedObject(parcel, list.get(i2), i);
            }
        }
    }
}
