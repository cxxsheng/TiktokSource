package com.hihonor.mcs.system.diagnosis.core.resource;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.hihonor.mcs.system.diagnosis.core.IDoQueryComplete;

/* loaded from: classes36.dex */
public interface IPowerUsageCallback extends IInterface {

    public static class Default implements IPowerUsageCallback {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.hihonor.mcs.system.diagnosis.core.resource.IPowerUsageCallback
        public void receiveQueryData(PowerUsageStats powerUsageStats, IDoQueryComplete iDoQueryComplete) {
        }
    }

    public static abstract class Stub extends Binder implements IPowerUsageCallback {

        public static class Proxy implements IPowerUsageCallback {
            public static IPowerUsageCallback sDefaultImpl;
            public IBinder mRemote;

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return "com.hihonor.mcs.system.diagnosis.core.resource.IPowerUsageCallback";
            }

            @Override // com.hihonor.mcs.system.diagnosis.core.resource.IPowerUsageCallback
            public void receiveQueryData(PowerUsageStats powerUsageStats, IDoQueryComplete iDoQueryComplete) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.hihonor.mcs.system.diagnosis.core.resource.IPowerUsageCallback");
                    if (powerUsageStats != null) {
                        parcelObtain.writeInt(1);
                        powerUsageStats.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    parcelObtain.writeStrongBinder(iDoQueryComplete != null ? iDoQueryComplete.asBinder() : null);
                    if (this.mRemote.transact(1, parcelObtain, null, 1) || Stub.getDefaultImpl() == null) {
                        return;
                    }
                    Stub.getDefaultImpl().receiveQueryData(powerUsageStats, iDoQueryComplete);
                } finally {
                    parcelObtain.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, "com.hihonor.mcs.system.diagnosis.core.resource.IPowerUsageCallback");
        }

        public static IPowerUsageCallback asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.hihonor.mcs.system.diagnosis.core.resource.IPowerUsageCallback");
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof IPowerUsageCallback)) ? new Proxy(iBinder) : (IPowerUsageCallback) iInterfaceQueryLocalInterface;
        }

        public static IPowerUsageCallback getDefaultImpl() {
            return Proxy.sDefaultImpl;
        }

        public static boolean setDefaultImpl(IPowerUsageCallback iPowerUsageCallback) {
            if (Proxy.sDefaultImpl != null) {
                throw new IllegalStateException("setDefaultImpl() called twice");
            }
            if (iPowerUsageCallback == null) {
                return false;
            }
            Proxy.sDefaultImpl = iPowerUsageCallback;
            return true;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            if (i == 1598968902) {
                parcel2.writeString("com.hihonor.mcs.system.diagnosis.core.resource.IPowerUsageCallback");
                return true;
            }
            if (i != 1) {
                return super.onTransact(i, parcel, parcel2, i2);
            }
            parcel.enforceInterface("com.hihonor.mcs.system.diagnosis.core.resource.IPowerUsageCallback");
            receiveQueryData(parcel.readInt() != 0 ? PowerUsageStats.CREATOR.createFromParcel(parcel) : null, IDoQueryComplete.Stub.asInterface(parcel.readStrongBinder()));
            return true;
        }
    }

    void receiveQueryData(PowerUsageStats powerUsageStats, IDoQueryComplete iDoQueryComplete);
}
