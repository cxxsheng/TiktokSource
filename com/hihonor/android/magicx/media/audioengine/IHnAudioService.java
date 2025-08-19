package com.hihonor.android.magicx.media.audioengine;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import java.util.List;

/* loaded from: classes46.dex */
public interface IHnAudioService extends IInterface {

    public static class Default implements IHnAudioService {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.hihonor.android.magicx.media.audioengine.IHnAudioService
        public List getSupportedServices() {
            return null;
        }

        @Override // com.hihonor.android.magicx.media.audioengine.IHnAudioService
        public void init(String str, String str2) {
        }

        @Override // com.hihonor.android.magicx.media.audioengine.IHnAudioService
        public boolean isServiceSupported(int i) {
            return false;
        }
    }

    public static abstract class Stub extends Binder implements IHnAudioService {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        public static class Proxy implements IHnAudioService {
            public static IHnAudioService sDefaultImpl;
            public IBinder mRemote;

            public String getInterfaceDescriptor() {
                return "com.hihonor.android.magicx.media.audioengine.IHnAudioService";
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            @Override // com.hihonor.android.magicx.media.audioengine.IHnAudioService
            public List getSupportedServices() {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.hihonor.android.magicx.media.audioengine.IHnAudioService");
                    if (!this.mRemote.transact(1, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().getSupportedServices();
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readArrayList(getClass().getClassLoader());
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // com.hihonor.android.magicx.media.audioengine.IHnAudioService
            public boolean isServiceSupported(int i) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.hihonor.android.magicx.media.audioengine.IHnAudioService");
                    parcelObtain.writeInt(i);
                    boolean z = false;
                    if (!this.mRemote.transact(2, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().isServiceSupported(i);
                    }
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

            @Override // com.hihonor.android.magicx.media.audioengine.IHnAudioService
            public void init(String str, String str2) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.hihonor.android.magicx.media.audioengine.IHnAudioService");
                    parcelObtain.writeString(str);
                    parcelObtain.writeString(str2);
                    if (!this.mRemote.transact(3, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().init(str, str2);
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }

        public static IHnAudioService getDefaultImpl() {
            return Proxy.sDefaultImpl;
        }

        public Stub() {
            attachInterface(this, "com.hihonor.android.magicx.media.audioengine.IHnAudioService");
        }

        public static IHnAudioService asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.hihonor.android.magicx.media.audioengine.IHnAudioService");
            if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof IHnAudioService)) {
                return (IHnAudioService) iInterfaceQueryLocalInterface;
            }
            return new Proxy(iBinder);
        }

        public static boolean setDefaultImpl(IHnAudioService iHnAudioService) {
            if (Proxy.sDefaultImpl == null) {
                if (iHnAudioService != null) {
                    Proxy.sDefaultImpl = iHnAudioService;
                    return true;
                }
                return false;
            }
            throw new IllegalStateException("setDefaultImpl() called twice");
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 1598968902) {
                            return super.onTransact(i, parcel, parcel2, i2);
                        }
                        parcel2.writeString("com.hihonor.android.magicx.media.audioengine.IHnAudioService");
                        return true;
                    }
                    parcel.enforceInterface("com.hihonor.android.magicx.media.audioengine.IHnAudioService");
                    init(parcel.readString(), parcel.readString());
                    parcel2.writeNoException();
                    return true;
                }
                parcel.enforceInterface("com.hihonor.android.magicx.media.audioengine.IHnAudioService");
                boolean zIsServiceSupported = isServiceSupported(parcel.readInt());
                parcel2.writeNoException();
                parcel2.writeInt(zIsServiceSupported ? 1 : 0);
                return true;
            }
            parcel.enforceInterface("com.hihonor.android.magicx.media.audioengine.IHnAudioService");
            List supportedServices = getSupportedServices();
            parcel2.writeNoException();
            parcel2.writeList(supportedServices);
            return true;
        }
    }

    List getSupportedServices();

    void init(String str, String str2);

    boolean isServiceSupported(int i);
}
