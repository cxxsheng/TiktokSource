package com.oplus.phonemanager.appselfclean.aidl;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* loaded from: classes3.dex */
public interface IAppSelfCleanCallback extends IInterface {

    public static class Default implements IAppSelfCleanCallback {
        @Override // android.os.IInterface
        public final IBinder asBinder() {
            return null;
        }

        @Override // com.oplus.phonemanager.appselfclean.aidl.IAppSelfCleanCallback
        public final void onSafeCleanUpCancel() {
        }

        @Override // com.oplus.phonemanager.appselfclean.aidl.IAppSelfCleanCallback
        public final void onSafeCleanUpFinish(long j) {
        }

        @Override // com.oplus.phonemanager.appselfclean.aidl.IAppSelfCleanCallback
        public final void onSafeCleanUpStart() {
        }

        @Override // com.oplus.phonemanager.appselfclean.aidl.IAppSelfCleanCallback
        public final void onScanCancel(int i) {
        }

        @Override // com.oplus.phonemanager.appselfclean.aidl.IAppSelfCleanCallback
        public final void onScanFinish(int i, long j) {
        }

        @Override // com.oplus.phonemanager.appselfclean.aidl.IAppSelfCleanCallback
        public final void onScanProgress(String str, long j, int i) {
        }

        @Override // com.oplus.phonemanager.appselfclean.aidl.IAppSelfCleanCallback
        public final void onScanStart(int i) {
        }
    }

    public static abstract class Stub extends Binder implements IAppSelfCleanCallback {
        public static final /* synthetic */ int a = 0;

        @Override // android.os.IInterface
        public final IBinder asBinder() {
            return this;
        }

        public static class Proxy implements IAppSelfCleanCallback {
            public final IBinder a;

            @Override // android.os.IInterface
            public final IBinder asBinder() {
                return this.a;
            }

            @Override // com.oplus.phonemanager.appselfclean.aidl.IAppSelfCleanCallback
            public final void onSafeCleanUpCancel() {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.oplus.phonemanager.appselfclean.aidl.IAppSelfCleanCallback");
                    this.a.transact(6, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.oplus.phonemanager.appselfclean.aidl.IAppSelfCleanCallback
            public final void onSafeCleanUpStart() {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.oplus.phonemanager.appselfclean.aidl.IAppSelfCleanCallback");
                    this.a.transact(5, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            public Proxy(IBinder iBinder) {
                this.a = iBinder;
            }

            @Override // com.oplus.phonemanager.appselfclean.aidl.IAppSelfCleanCallback
            public final void onSafeCleanUpFinish(long j) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.oplus.phonemanager.appselfclean.aidl.IAppSelfCleanCallback");
                    parcelObtain.writeLong(j);
                    this.a.transact(7, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.oplus.phonemanager.appselfclean.aidl.IAppSelfCleanCallback
            public final void onScanCancel(int i) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.oplus.phonemanager.appselfclean.aidl.IAppSelfCleanCallback");
                    parcelObtain.writeInt(i);
                    this.a.transact(3, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.oplus.phonemanager.appselfclean.aidl.IAppSelfCleanCallback
            public final void onScanStart(int i) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.oplus.phonemanager.appselfclean.aidl.IAppSelfCleanCallback");
                    parcelObtain.writeInt(i);
                    this.a.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.oplus.phonemanager.appselfclean.aidl.IAppSelfCleanCallback
            public final void onScanFinish(int i, long j) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.oplus.phonemanager.appselfclean.aidl.IAppSelfCleanCallback");
                    parcelObtain.writeInt(i);
                    parcelObtain.writeLong(j);
                    this.a.transact(4, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.oplus.phonemanager.appselfclean.aidl.IAppSelfCleanCallback
            public final void onScanProgress(String str, long j, int i) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.oplus.phonemanager.appselfclean.aidl.IAppSelfCleanCallback");
                    parcelObtain.writeString(str);
                    parcelObtain.writeLong(j);
                    parcelObtain.writeInt(i);
                    this.a.transact(2, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, "com.oplus.phonemanager.appselfclean.aidl.IAppSelfCleanCallback");
        }

        @Override // android.os.Binder
        public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            if (i != 1598968902) {
                switch (i) {
                    case 1:
                        parcel.enforceInterface("com.oplus.phonemanager.appselfclean.aidl.IAppSelfCleanCallback");
                        onScanStart(parcel.readInt());
                        parcel2.writeNoException();
                        return true;
                    case 2:
                        parcel.enforceInterface("com.oplus.phonemanager.appselfclean.aidl.IAppSelfCleanCallback");
                        onScanProgress(parcel.readString(), parcel.readLong(), parcel.readInt());
                        parcel2.writeNoException();
                        return true;
                    case 3:
                        parcel.enforceInterface("com.oplus.phonemanager.appselfclean.aidl.IAppSelfCleanCallback");
                        onScanCancel(parcel.readInt());
                        parcel2.writeNoException();
                        return true;
                    case 4:
                        parcel.enforceInterface("com.oplus.phonemanager.appselfclean.aidl.IAppSelfCleanCallback");
                        onScanFinish(parcel.readInt(), parcel.readLong());
                        parcel2.writeNoException();
                        return true;
                    case 5:
                        parcel.enforceInterface("com.oplus.phonemanager.appselfclean.aidl.IAppSelfCleanCallback");
                        onSafeCleanUpStart();
                        parcel2.writeNoException();
                        return true;
                    case 6:
                        parcel.enforceInterface("com.oplus.phonemanager.appselfclean.aidl.IAppSelfCleanCallback");
                        onSafeCleanUpCancel();
                        parcel2.writeNoException();
                        return true;
                    case 7:
                        parcel.enforceInterface("com.oplus.phonemanager.appselfclean.aidl.IAppSelfCleanCallback");
                        onSafeCleanUpFinish(parcel.readLong());
                        parcel2.writeNoException();
                        return true;
                    default:
                        return super.onTransact(i, parcel, parcel2, i2);
                }
            }
            parcel2.writeString("com.oplus.phonemanager.appselfclean.aidl.IAppSelfCleanCallback");
            return true;
        }
    }

    void onSafeCleanUpCancel();

    void onSafeCleanUpFinish(long j);

    void onSafeCleanUpStart();

    void onScanCancel(int i);

    void onScanFinish(int i, long j);

    void onScanProgress(String str, long j, int i);

    void onScanStart(int i);
}
