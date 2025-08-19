package com.xiaomi.security.xsof;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* loaded from: classes3.dex */
public interface IMiSafetyDetectCallback extends IInterface {

    public static class Default implements IMiSafetyDetectCallback {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.xiaomi.security.xsof.IMiSafetyDetectCallback
        public void onResult(String str, int i) {
        }
    }

    public static abstract class Stub extends Binder implements IMiSafetyDetectCallback {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        public static class Proxy implements IMiSafetyDetectCallback {
            public static IMiSafetyDetectCallback sDefaultImpl;
            public IBinder mRemote;

            public String getInterfaceDescriptor() {
                return "com.xiaomi.security.xsof.IMiSafetyDetectCallback";
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // com.xiaomi.security.xsof.IMiSafetyDetectCallback
            public void onResult(String str, int i) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.xiaomi.security.xsof.IMiSafetyDetectCallback");
                    parcelObtain.writeString(str);
                    parcelObtain.writeInt(i);
                    if (!this.mRemote.transact(1, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().onResult(str, i);
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }

        public static IMiSafetyDetectCallback getDefaultImpl() {
            return Proxy.sDefaultImpl;
        }

        public Stub() {
            attachInterface(this, "com.xiaomi.security.xsof.IMiSafetyDetectCallback");
        }

        public static IMiSafetyDetectCallback asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.xiaomi.security.xsof.IMiSafetyDetectCallback");
            if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof IMiSafetyDetectCallback)) {
                return (IMiSafetyDetectCallback) iInterfaceQueryLocalInterface;
            }
            return new Proxy(iBinder);
        }

        public static boolean setDefaultImpl(IMiSafetyDetectCallback iMiSafetyDetectCallback) {
            if (Proxy.sDefaultImpl == null) {
                if (iMiSafetyDetectCallback != null) {
                    Proxy.sDefaultImpl = iMiSafetyDetectCallback;
                    return true;
                }
                return false;
            }
            throw new IllegalStateException("setDefaultImpl() called twice");
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            if (i != 1) {
                if (i != 1598968902) {
                    return super.onTransact(i, parcel, parcel2, i2);
                }
                parcel2.writeString("com.xiaomi.security.xsof.IMiSafetyDetectCallback");
                return true;
            }
            parcel.enforceInterface("com.xiaomi.security.xsof.IMiSafetyDetectCallback");
            onResult(parcel.readString(), parcel.readInt());
            parcel2.writeNoException();
            return true;
        }
    }

    void onResult(String str, int i);
}
