package com.hihonor.mcs.system.diagnosis.core;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* loaded from: classes36.dex */
public interface IDoQueryComplete extends IInterface {

    public static class Default implements IDoQueryComplete {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.hihonor.mcs.system.diagnosis.core.IDoQueryComplete
        public void doQueryComplete(IBinder iBinder) {
        }
    }

    public static abstract class Stub extends Binder implements IDoQueryComplete {

        public static class Proxy implements IDoQueryComplete {
            public static IDoQueryComplete sDefaultImpl;
            public IBinder mRemote;

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            @Override // com.hihonor.mcs.system.diagnosis.core.IDoQueryComplete
            public void doQueryComplete(IBinder iBinder) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.hihonor.mcs.system.diagnosis.core.IDoQueryComplete");
                    parcelObtain.writeStrongBinder(iBinder);
                    if (this.mRemote.transact(1, parcelObtain, null, 1) || Stub.getDefaultImpl() == null) {
                        return;
                    }
                    Stub.getDefaultImpl().doQueryComplete(iBinder);
                } finally {
                    parcelObtain.recycle();
                }
            }

            public String getInterfaceDescriptor() {
                return "com.hihonor.mcs.system.diagnosis.core.IDoQueryComplete";
            }
        }

        public Stub() {
            attachInterface(this, "com.hihonor.mcs.system.diagnosis.core.IDoQueryComplete");
        }

        public static IDoQueryComplete asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.hihonor.mcs.system.diagnosis.core.IDoQueryComplete");
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof IDoQueryComplete)) ? new Proxy(iBinder) : (IDoQueryComplete) iInterfaceQueryLocalInterface;
        }

        public static IDoQueryComplete getDefaultImpl() {
            return Proxy.sDefaultImpl;
        }

        public static boolean setDefaultImpl(IDoQueryComplete iDoQueryComplete) {
            if (Proxy.sDefaultImpl != null) {
                throw new IllegalStateException("setDefaultImpl() called twice");
            }
            if (iDoQueryComplete == null) {
                return false;
            }
            Proxy.sDefaultImpl = iDoQueryComplete;
            return true;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            if (i == 1598968902) {
                parcel2.writeString("com.hihonor.mcs.system.diagnosis.core.IDoQueryComplete");
                return true;
            }
            if (i != 1) {
                return super.onTransact(i, parcel, parcel2, i2);
            }
            parcel.enforceInterface("com.hihonor.mcs.system.diagnosis.core.IDoQueryComplete");
            doQueryComplete(parcel.readStrongBinder());
            return true;
        }
    }

    void doQueryComplete(IBinder iBinder);
}
