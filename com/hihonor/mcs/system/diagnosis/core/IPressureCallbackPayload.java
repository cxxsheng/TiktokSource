package com.hihonor.mcs.system.diagnosis.core;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.hihonor.mcs.system.diagnosis.core.IDoPlayloadComplete;

/* loaded from: classes36.dex */
public interface IPressureCallbackPayload extends IInterface {

    public static class Default implements IPressureCallbackPayload {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.hihonor.mcs.system.diagnosis.core.IPressureCallbackPayload
        public void receivePayloadData(PressureCallbackPayload pressureCallbackPayload, IDoPlayloadComplete iDoPlayloadComplete) {
        }
    }

    public static abstract class Stub extends Binder implements IPressureCallbackPayload {

        public static class Proxy implements IPressureCallbackPayload {
            public static IPressureCallbackPayload sDefaultImpl;
            public IBinder mRemote;

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return "com.hihonor.mcs.system.diagnosis.core.IPressureCallbackPayload";
            }

            @Override // com.hihonor.mcs.system.diagnosis.core.IPressureCallbackPayload
            public void receivePayloadData(PressureCallbackPayload pressureCallbackPayload, IDoPlayloadComplete iDoPlayloadComplete) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.hihonor.mcs.system.diagnosis.core.IPressureCallbackPayload");
                    if (pressureCallbackPayload != null) {
                        parcelObtain.writeInt(1);
                        pressureCallbackPayload.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    parcelObtain.writeStrongBinder(iDoPlayloadComplete != null ? iDoPlayloadComplete.asBinder() : null);
                    if (this.mRemote.transact(1, parcelObtain, parcelObtain2, 0) || Stub.getDefaultImpl() == null) {
                        parcelObtain2.readException();
                    } else {
                        Stub.getDefaultImpl().receivePayloadData(pressureCallbackPayload, iDoPlayloadComplete);
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, "com.hihonor.mcs.system.diagnosis.core.IPressureCallbackPayload");
        }

        public static IPressureCallbackPayload asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.hihonor.mcs.system.diagnosis.core.IPressureCallbackPayload");
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof IPressureCallbackPayload)) ? new Proxy(iBinder) : (IPressureCallbackPayload) iInterfaceQueryLocalInterface;
        }

        public static IPressureCallbackPayload getDefaultImpl() {
            return Proxy.sDefaultImpl;
        }

        public static boolean setDefaultImpl(IPressureCallbackPayload iPressureCallbackPayload) {
            if (Proxy.sDefaultImpl != null) {
                throw new IllegalStateException("setDefaultImpl() called twice");
            }
            if (iPressureCallbackPayload == null) {
                return false;
            }
            Proxy.sDefaultImpl = iPressureCallbackPayload;
            return true;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            if (i == 1598968902) {
                parcel2.writeString("com.hihonor.mcs.system.diagnosis.core.IPressureCallbackPayload");
                return true;
            }
            if (i != 1) {
                return super.onTransact(i, parcel, parcel2, i2);
            }
            parcel.enforceInterface("com.hihonor.mcs.system.diagnosis.core.IPressureCallbackPayload");
            receivePayloadData(parcel.readInt() != 0 ? PressureCallbackPayload.CREATOR.createFromParcel(parcel) : null, IDoPlayloadComplete.Stub.asInterface(parcel.readStrongBinder()));
            parcel2.writeNoException();
            return true;
        }
    }

    void receivePayloadData(PressureCallbackPayload pressureCallbackPayload, IDoPlayloadComplete iDoPlayloadComplete);
}
