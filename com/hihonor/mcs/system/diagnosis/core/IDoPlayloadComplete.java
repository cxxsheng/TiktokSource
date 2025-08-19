package com.hihonor.mcs.system.diagnosis.core;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* loaded from: classes36.dex */
public interface IDoPlayloadComplete extends IInterface {

    public static class Default implements IDoPlayloadComplete {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.hihonor.mcs.system.diagnosis.core.IDoPlayloadComplete
        public void doPayloadComplete(IBinder iBinder) {
        }
    }

    public static abstract class Stub extends Binder implements IDoPlayloadComplete {

        public static class Proxy implements IDoPlayloadComplete {
            public static IDoPlayloadComplete sDefaultImpl;
            public IBinder mRemote;

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            @Override // com.hihonor.mcs.system.diagnosis.core.IDoPlayloadComplete
            public void doPayloadComplete(IBinder iBinder) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.hihonor.mcs.system.diagnosis.core.IDoPlayloadComplete");
                    parcelObtain.writeStrongBinder(iBinder);
                    if (this.mRemote.transact(1, parcelObtain, parcelObtain2, 0) || Stub.getDefaultImpl() == null) {
                        parcelObtain2.readException();
                    } else {
                        Stub.getDefaultImpl().doPayloadComplete(iBinder);
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            public String getInterfaceDescriptor() {
                return "com.hihonor.mcs.system.diagnosis.core.IDoPlayloadComplete";
            }
        }

        public Stub() {
            attachInterface(this, "com.hihonor.mcs.system.diagnosis.core.IDoPlayloadComplete");
        }

        public static IDoPlayloadComplete asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.hihonor.mcs.system.diagnosis.core.IDoPlayloadComplete");
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof IDoPlayloadComplete)) ? new Proxy(iBinder) : (IDoPlayloadComplete) iInterfaceQueryLocalInterface;
        }

        public static IDoPlayloadComplete getDefaultImpl() {
            return Proxy.sDefaultImpl;
        }

        public static boolean setDefaultImpl(IDoPlayloadComplete iDoPlayloadComplete) {
            if (Proxy.sDefaultImpl != null) {
                throw new IllegalStateException("setDefaultImpl() called twice");
            }
            if (iDoPlayloadComplete == null) {
                return false;
            }
            Proxy.sDefaultImpl = iDoPlayloadComplete;
            return true;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            if (i == 1598968902) {
                parcel2.writeString("com.hihonor.mcs.system.diagnosis.core.IDoPlayloadComplete");
                return true;
            }
            if (i != 1) {
                return super.onTransact(i, parcel, parcel2, i2);
            }
            parcel.enforceInterface("com.hihonor.mcs.system.diagnosis.core.IDoPlayloadComplete");
            doPayloadComplete(parcel.readStrongBinder());
            parcel2.writeNoException();
            return true;
        }
    }

    void doPayloadComplete(IBinder iBinder);
}
