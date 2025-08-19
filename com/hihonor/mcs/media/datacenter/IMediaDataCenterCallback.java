package com.hihonor.mcs.media.datacenter;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import com.hihonor.mcs.media.datacenter.thumbmanager.PortraitCropResult;
import com.hihonor.mcs.media.datacenter.thumbmanager.ThumbResultData;

/* loaded from: classes43.dex */
public interface IMediaDataCenterCallback extends IInterface {

    public static class Default implements IMediaDataCenterCallback {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.hihonor.mcs.media.datacenter.IMediaDataCenterCallback
        public void onPortraitThumbResult(int i, PortraitCropResult portraitCropResult) {
        }

        @Override // com.hihonor.mcs.media.datacenter.IMediaDataCenterCallback
        public void onThumbRequestResult(int i, ThumbResultData thumbResultData) {
        }
    }

    public static abstract class Stub extends Binder implements IMediaDataCenterCallback {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        public static class Proxy implements IMediaDataCenterCallback {
            public IBinder mRemote;

            public String getInterfaceDescriptor() {
                return "com.hihonor.mcs.media.datacenter.IMediaDataCenterCallback";
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // com.hihonor.mcs.media.datacenter.IMediaDataCenterCallback
            public void onPortraitThumbResult(int i, PortraitCropResult portraitCropResult) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.hihonor.mcs.media.datacenter.IMediaDataCenterCallback");
                    parcelObtain.writeInt(i);
                    _Parcel.writeTypedObject(parcelObtain, portraitCropResult, 0);
                    this.mRemote.transact(2, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.hihonor.mcs.media.datacenter.IMediaDataCenterCallback
            public void onThumbRequestResult(int i, ThumbResultData thumbResultData) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.hihonor.mcs.media.datacenter.IMediaDataCenterCallback");
                    parcelObtain.writeInt(i);
                    _Parcel.writeTypedObject(parcelObtain, thumbResultData, 0);
                    this.mRemote.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, "com.hihonor.mcs.media.datacenter.IMediaDataCenterCallback");
        }

        public static IMediaDataCenterCallback asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.hihonor.mcs.media.datacenter.IMediaDataCenterCallback");
            if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof IMediaDataCenterCallback)) {
                return (IMediaDataCenterCallback) iInterfaceQueryLocalInterface;
            }
            return new Proxy(iBinder);
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            if (i >= 1) {
                if (i <= 16777215) {
                    parcel.enforceInterface("com.hihonor.mcs.media.datacenter.IMediaDataCenterCallback");
                } else if (i == 1598968902) {
                    parcel2.writeString("com.hihonor.mcs.media.datacenter.IMediaDataCenterCallback");
                    return true;
                }
                if (i != 1) {
                    if (i == 2) {
                        onPortraitThumbResult(parcel.readInt(), (PortraitCropResult) _Parcel.readTypedObject(parcel, PortraitCropResult.CREATOR));
                        parcel2.writeNoException();
                        return true;
                    }
                } else {
                    onThumbRequestResult(parcel.readInt(), (ThumbResultData) _Parcel.readTypedObject(parcel, ThumbResultData.CREATOR));
                    parcel2.writeNoException();
                    return true;
                }
            }
            return super.onTransact(i, parcel, parcel2, i2);
        }
    }

    void onPortraitThumbResult(int i, PortraitCropResult portraitCropResult);

    void onThumbRequestResult(int i, ThumbResultData thumbResultData);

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
    }
}
