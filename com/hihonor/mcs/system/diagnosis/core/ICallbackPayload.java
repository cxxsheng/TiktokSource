package com.hihonor.mcs.system.diagnosis.core;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.hihonor.mcs.system.diagnosis.core.IDoPlayloadComplete;

/* loaded from: classes36.dex */
public interface ICallbackPayload extends IInterface {

    public static class Default implements ICallbackPayload {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.hihonor.mcs.system.diagnosis.core.ICallbackPayload
        public void receivePayloadData(CallbackPayload callbackPayload, IDoPlayloadComplete iDoPlayloadComplete) {
        }
    }

    public static abstract class Stub extends Binder implements ICallbackPayload {

        public static class Proxy implements ICallbackPayload {
            public static ICallbackPayload sDefaultImpl;
            public IBinder mRemote;

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return "com.hihonor.mcs.system.diagnosis.core.ICallbackPayload";
            }

            @Override // com.hihonor.mcs.system.diagnosis.core.ICallbackPayload
            public void receivePayloadData(CallbackPayload callbackPayload, IDoPlayloadComplete iDoPlayloadComplete) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.hihonor.mcs.system.diagnosis.core.ICallbackPayload");
                    if (callbackPayload != null) {
                        parcelObtain.writeInt(1);
                        callbackPayload.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    parcelObtain.writeStrongBinder(iDoPlayloadComplete != null ? iDoPlayloadComplete.asBinder() : null);
                    if (this.mRemote.transact(1, parcelObtain, parcelObtain2, 0) || Stub.getDefaultImpl() == null) {
                        parcelObtain2.readException();
                    } else {
                        Stub.getDefaultImpl().receivePayloadData(callbackPayload, iDoPlayloadComplete);
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, "com.hihonor.mcs.system.diagnosis.core.ICallbackPayload");
        }

        public static ICallbackPayload asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.hihonor.mcs.system.diagnosis.core.ICallbackPayload");
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof ICallbackPayload)) ? new Proxy(iBinder) : (ICallbackPayload) iInterfaceQueryLocalInterface;
        }

        public static ICallbackPayload getDefaultImpl() {
            return Proxy.sDefaultImpl;
        }

        public static boolean setDefaultImpl(ICallbackPayload iCallbackPayload) {
            if (Proxy.sDefaultImpl != null) {
                throw new IllegalStateException("setDefaultImpl() called twice");
            }
            if (iCallbackPayload == null) {
                return false;
            }
            Proxy.sDefaultImpl = iCallbackPayload;
            return true;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            if (i == 1598968902) {
                parcel2.writeString("com.hihonor.mcs.system.diagnosis.core.ICallbackPayload");
                return true;
            }
            if (i != 1) {
                return super.onTransact(i, parcel, parcel2, i2);
            }
            parcel.enforceInterface("com.hihonor.mcs.system.diagnosis.core.ICallbackPayload");
            receivePayloadData(parcel.readInt() != 0 ? CallbackPayload.CREATOR.createFromParcel(parcel) : null, IDoPlayloadComplete.Stub.asInterface(parcel.readStrongBinder()));
            parcel2.writeNoException();
            return true;
        }
    }

    void receivePayloadData(CallbackPayload callbackPayload, IDoPlayloadComplete iDoPlayloadComplete);
}
