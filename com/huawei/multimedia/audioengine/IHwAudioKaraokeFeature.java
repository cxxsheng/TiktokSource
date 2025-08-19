package com.huawei.multimedia.audioengine;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* loaded from: classes46.dex */
public interface IHwAudioKaraokeFeature extends IInterface {

    public static abstract class Stub extends Binder implements IHwAudioKaraokeFeature {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        public static class Proxy implements IHwAudioKaraokeFeature {
            public IBinder mRemote;

            public String getInterfaceDescriptor() {
                return "com.huawei.multimedia.audioengine.IHwAudioKaraokeFeature";
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            @Override // com.huawei.multimedia.audioengine.IHwAudioKaraokeFeature
            public int getKaraokeLatency() {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.huawei.multimedia.audioengine.IHwAudioKaraokeFeature");
                    this.mRemote.transact(3, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.huawei.multimedia.audioengine.IHwAudioKaraokeFeature
            public boolean isKaraokeFeatureSupport() {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.huawei.multimedia.audioengine.IHwAudioKaraokeFeature");
                    boolean z = false;
                    this.mRemote.transact(1, parcelObtain, parcelObtain2, 0);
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

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // com.huawei.multimedia.audioengine.IHwAudioKaraokeFeature
            public int enableKaraokeFeature(boolean z) {
                int i;
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.huawei.multimedia.audioengine.IHwAudioKaraokeFeature");
                    if (z) {
                        i = 1;
                    } else {
                        i = 0;
                    }
                    parcelObtain.writeInt(i);
                    this.mRemote.transact(2, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.huawei.multimedia.audioengine.IHwAudioKaraokeFeature
            public void init(String str) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.huawei.multimedia.audioengine.IHwAudioKaraokeFeature");
                    parcelObtain.writeString(str);
                    this.mRemote.transact(5, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.huawei.multimedia.audioengine.IHwAudioKaraokeFeature
            public int setParameter(String str, int i) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.huawei.multimedia.audioengine.IHwAudioKaraokeFeature");
                    parcelObtain.writeString(str);
                    parcelObtain.writeInt(i);
                    this.mRemote.transact(4, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, "com.huawei.multimedia.audioengine.IHwAudioKaraokeFeature");
        }

        public static IHwAudioKaraokeFeature asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.huawei.multimedia.audioengine.IHwAudioKaraokeFeature");
            if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof IHwAudioKaraokeFeature)) {
                return (IHwAudioKaraokeFeature) iInterfaceQueryLocalInterface;
            }
            return new Proxy(iBinder);
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            boolean z;
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            if (i != 5) {
                                if (i != 1598968902) {
                                    return super.onTransact(i, parcel, parcel2, i2);
                                }
                                parcel2.writeString("com.huawei.multimedia.audioengine.IHwAudioKaraokeFeature");
                                return true;
                            }
                            parcel.enforceInterface("com.huawei.multimedia.audioengine.IHwAudioKaraokeFeature");
                            init(parcel.readString());
                            parcel2.writeNoException();
                            return true;
                        }
                        parcel.enforceInterface("com.huawei.multimedia.audioengine.IHwAudioKaraokeFeature");
                        int parameter = setParameter(parcel.readString(), parcel.readInt());
                        parcel2.writeNoException();
                        parcel2.writeInt(parameter);
                        return true;
                    }
                    parcel.enforceInterface("com.huawei.multimedia.audioengine.IHwAudioKaraokeFeature");
                    int karaokeLatency = getKaraokeLatency();
                    parcel2.writeNoException();
                    parcel2.writeInt(karaokeLatency);
                    return true;
                }
                parcel.enforceInterface("com.huawei.multimedia.audioengine.IHwAudioKaraokeFeature");
                if (parcel.readInt() != 0) {
                    z = true;
                } else {
                    z = false;
                }
                int iEnableKaraokeFeature = enableKaraokeFeature(z);
                parcel2.writeNoException();
                parcel2.writeInt(iEnableKaraokeFeature);
                return true;
            }
            parcel.enforceInterface("com.huawei.multimedia.audioengine.IHwAudioKaraokeFeature");
            boolean zIsKaraokeFeatureSupport = isKaraokeFeatureSupport();
            parcel2.writeNoException();
            parcel2.writeInt(zIsKaraokeFeatureSupport ? 1 : 0);
            return true;
        }
    }

    int enableKaraokeFeature(boolean z);

    int getKaraokeLatency();

    void init(String str);

    boolean isKaraokeFeatureSupport();

    int setParameter(String str, int i);
}
