package com.iqoo.secure.antifraud.thirdpart;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* loaded from: classes46.dex */
public interface IAntiFraudDetectService extends IInterface {

    public static class Default implements IAntiFraudDetectService {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.iqoo.secure.antifraud.thirdpart.IAntiFraudDetectService
        public String checkRisk() {
            return null;
        }
    }

    public static abstract class Stub extends Binder implements IAntiFraudDetectService {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        public static class Proxy implements IAntiFraudDetectService {
            public static IAntiFraudDetectService sDefaultImpl;
            public IBinder mRemote;

            public String getInterfaceDescriptor() {
                return "com.iqoo.secure.antifraud.thirdpart.IAntiFraudDetectService";
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            @Override // com.iqoo.secure.antifraud.thirdpart.IAntiFraudDetectService
            public String checkRisk() {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.iqoo.secure.antifraud.thirdpart.IAntiFraudDetectService");
                    if (!this.mRemote.transact(1, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().checkRisk();
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }
        }

        public static IAntiFraudDetectService getDefaultImpl() {
            return Proxy.sDefaultImpl;
        }

        public Stub() {
            attachInterface(this, "com.iqoo.secure.antifraud.thirdpart.IAntiFraudDetectService");
        }

        public static boolean setDefaultImpl(IAntiFraudDetectService iAntiFraudDetectService) {
            if (Proxy.sDefaultImpl != null || iAntiFraudDetectService == null) {
                return false;
            }
            Proxy.sDefaultImpl = iAntiFraudDetectService;
            return true;
        }

        public static IAntiFraudDetectService asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.iqoo.secure.antifraud.thirdpart.IAntiFraudDetectService");
            if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof IAntiFraudDetectService)) {
                return (IAntiFraudDetectService) iInterfaceQueryLocalInterface;
            }
            return new Proxy(iBinder);
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            if (i != 1) {
                if (i != 1598968902) {
                    return super.onTransact(i, parcel, parcel2, i2);
                }
                parcel2.writeString("com.iqoo.secure.antifraud.thirdpart.IAntiFraudDetectService");
                return true;
            }
            parcel.enforceInterface("com.iqoo.secure.antifraud.thirdpart.IAntiFraudDetectService");
            String strCheckRisk = checkRisk();
            parcel2.writeNoException();
            parcel2.writeString(strCheckRisk);
            return true;
        }
    }

    String checkRisk();
}
