package com.vivo.vms.services;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* loaded from: classes46.dex */
public interface IDeviceCreditService extends IInterface {

    public static class Default implements IDeviceCreditService {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.vivo.vms.services.IDeviceCreditService
        public int getCredit() {
            return 0;
        }
    }

    public static abstract class Stub extends Binder implements IDeviceCreditService {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        public static class Proxy implements IDeviceCreditService {
            public static IDeviceCreditService sDefaultImpl;
            public IBinder mRemote;

            public String getInterfaceDescriptor() {
                return "com.vivo.vms.services.IDeviceCreditService";
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            @Override // com.vivo.vms.services.IDeviceCreditService
            public int getCredit() {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.vivo.vms.services.IDeviceCreditService");
                    if (!this.mRemote.transact(1, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().getCredit();
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }
        }

        public static IDeviceCreditService getDefaultImpl() {
            return Proxy.sDefaultImpl;
        }

        public Stub() {
            attachInterface(this, "com.vivo.vms.services.IDeviceCreditService");
        }

        public static boolean setDefaultImpl(IDeviceCreditService iDeviceCreditService) {
            if (Proxy.sDefaultImpl != null || iDeviceCreditService == null) {
                return false;
            }
            Proxy.sDefaultImpl = iDeviceCreditService;
            return true;
        }

        public static IDeviceCreditService asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.vivo.vms.services.IDeviceCreditService");
            if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof IDeviceCreditService)) {
                return (IDeviceCreditService) iInterfaceQueryLocalInterface;
            }
            return new Proxy(iBinder);
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            if (i != 1) {
                if (i != 1598968902) {
                    return super.onTransact(i, parcel, parcel2, i2);
                }
                parcel2.writeString("com.vivo.vms.services.IDeviceCreditService");
                return true;
            }
            parcel.enforceInterface("com.vivo.vms.services.IDeviceCreditService");
            int credit = getCredit();
            parcel2.writeNoException();
            parcel2.writeInt(credit);
            return true;
        }
    }

    int getCredit();
}
