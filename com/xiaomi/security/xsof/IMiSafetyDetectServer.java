package com.xiaomi.security.xsof;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.xiaomi.security.xsof.IMiSafetyDetectCallback;

/* loaded from: classes3.dex */
public interface IMiSafetyDetectServer extends IInterface {

    public static class Default implements IMiSafetyDetectServer {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.xiaomi.security.xsof.IMiSafetyDetectServer
        public void getRiskAppList(String str, IMiSafetyDetectCallback iMiSafetyDetectCallback) {
        }

        @Override // com.xiaomi.security.xsof.IMiSafetyDetectServer
        public void getSimulatedTouchResult(String str, long j, IMiSafetyDetectCallback iMiSafetyDetectCallback) {
        }

        @Override // com.xiaomi.security.xsof.IMiSafetyDetectServer
        public void getTrustDeviceStatusInfo(String str, String str2, int i, IMiSafetyDetectCallback iMiSafetyDetectCallback) {
        }
    }

    public static abstract class Stub extends Binder implements IMiSafetyDetectServer {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        public static class Proxy implements IMiSafetyDetectServer {
            public static IMiSafetyDetectServer sDefaultImpl;
            public IBinder mRemote;

            public String getInterfaceDescriptor() {
                return "com.xiaomi.security.xsof.IMiSafetyDetectServer";
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // com.xiaomi.security.xsof.IMiSafetyDetectServer
            public void getRiskAppList(String str, IMiSafetyDetectCallback iMiSafetyDetectCallback) {
                IBinder iBinderAsBinder;
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.xiaomi.security.xsof.IMiSafetyDetectServer");
                    parcelObtain.writeString(str);
                    if (iMiSafetyDetectCallback == null) {
                        iBinderAsBinder = null;
                    } else {
                        iBinderAsBinder = iMiSafetyDetectCallback.asBinder();
                    }
                    parcelObtain.writeStrongBinder(iBinderAsBinder);
                    if (!this.mRemote.transact(2, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().getRiskAppList(str, iMiSafetyDetectCallback);
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.xiaomi.security.xsof.IMiSafetyDetectServer
            public void getSimulatedTouchResult(String str, long j, IMiSafetyDetectCallback iMiSafetyDetectCallback) {
                IBinder iBinderAsBinder;
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.xiaomi.security.xsof.IMiSafetyDetectServer");
                    parcelObtain.writeString(str);
                    parcelObtain.writeLong(j);
                    if (iMiSafetyDetectCallback == null) {
                        iBinderAsBinder = null;
                    } else {
                        iBinderAsBinder = iMiSafetyDetectCallback.asBinder();
                    }
                    parcelObtain.writeStrongBinder(iBinderAsBinder);
                    if (!this.mRemote.transact(3, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().getSimulatedTouchResult(str, j, iMiSafetyDetectCallback);
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.xiaomi.security.xsof.IMiSafetyDetectServer
            public void getTrustDeviceStatusInfo(String str, String str2, int i, IMiSafetyDetectCallback iMiSafetyDetectCallback) {
                IBinder iBinderAsBinder;
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.xiaomi.security.xsof.IMiSafetyDetectServer");
                    parcelObtain.writeString(str);
                    parcelObtain.writeString(str2);
                    parcelObtain.writeInt(i);
                    if (iMiSafetyDetectCallback == null) {
                        iBinderAsBinder = null;
                    } else {
                        iBinderAsBinder = iMiSafetyDetectCallback.asBinder();
                    }
                    parcelObtain.writeStrongBinder(iBinderAsBinder);
                    if (!this.mRemote.transact(1, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().getTrustDeviceStatusInfo(str, str2, i, iMiSafetyDetectCallback);
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }

        public static IMiSafetyDetectServer getDefaultImpl() {
            return Proxy.sDefaultImpl;
        }

        public Stub() {
            attachInterface(this, "com.xiaomi.security.xsof.IMiSafetyDetectServer");
        }

        public static IMiSafetyDetectServer asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.xiaomi.security.xsof.IMiSafetyDetectServer");
            if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof IMiSafetyDetectServer)) {
                return (IMiSafetyDetectServer) iInterfaceQueryLocalInterface;
            }
            return new Proxy(iBinder);
        }

        public static boolean setDefaultImpl(IMiSafetyDetectServer iMiSafetyDetectServer) {
            if (Proxy.sDefaultImpl == null) {
                if (iMiSafetyDetectServer != null) {
                    Proxy.sDefaultImpl = iMiSafetyDetectServer;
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
                        parcel2.writeString("com.xiaomi.security.xsof.IMiSafetyDetectServer");
                        return true;
                    }
                    parcel.enforceInterface("com.xiaomi.security.xsof.IMiSafetyDetectServer");
                    getSimulatedTouchResult(parcel.readString(), parcel.readLong(), IMiSafetyDetectCallback.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                }
                parcel.enforceInterface("com.xiaomi.security.xsof.IMiSafetyDetectServer");
                getRiskAppList(parcel.readString(), IMiSafetyDetectCallback.Stub.asInterface(parcel.readStrongBinder()));
                parcel2.writeNoException();
                return true;
            }
            parcel.enforceInterface("com.xiaomi.security.xsof.IMiSafetyDetectServer");
            getTrustDeviceStatusInfo(parcel.readString(), parcel.readString(), parcel.readInt(), IMiSafetyDetectCallback.Stub.asInterface(parcel.readStrongBinder()));
            parcel2.writeNoException();
            return true;
        }
    }

    void getRiskAppList(String str, IMiSafetyDetectCallback iMiSafetyDetectCallback);

    void getSimulatedTouchResult(String str, long j, IMiSafetyDetectCallback iMiSafetyDetectCallback);

    void getTrustDeviceStatusInfo(String str, String str2, int i, IMiSafetyDetectCallback iMiSafetyDetectCallback);
}
