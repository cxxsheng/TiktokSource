package com.coloros.ocs.base;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.oplus.ocs.base.common.CapabilityInfo;

/* loaded from: classes46.dex */
public interface IAuthenticationListener extends IInterface {

    public static class Default implements IAuthenticationListener {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.coloros.ocs.base.IAuthenticationListener
        public void onFail(int i) {
        }

        @Override // com.coloros.ocs.base.IAuthenticationListener
        public void onSuccess(CapabilityInfo capabilityInfo) {
        }
    }

    public static abstract class Stub extends Binder implements IAuthenticationListener {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        public static class Proxy implements IAuthenticationListener {
            public static IAuthenticationListener sDefaultImpl;
            public IBinder mRemote;

            public String getInterfaceDescriptor() {
                return "com.coloros.ocs.base.IAuthenticationListener";
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // com.coloros.ocs.base.IAuthenticationListener
            public void onFail(int i) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.coloros.ocs.base.IAuthenticationListener");
                    parcelObtain.writeInt(i);
                    if (!this.mRemote.transact(2, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().onFail(i);
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.coloros.ocs.base.IAuthenticationListener
            public void onSuccess(CapabilityInfo capabilityInfo) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.coloros.ocs.base.IAuthenticationListener");
                    if (capabilityInfo == null) {
                        parcelObtain.writeInt(0);
                    } else {
                        parcelObtain.writeInt(1);
                        capabilityInfo.writeToParcel(parcelObtain, 0);
                    }
                    if (!this.mRemote.transact(1, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().onSuccess(capabilityInfo);
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }

        public static IAuthenticationListener getDefaultImpl() {
            return Proxy.sDefaultImpl;
        }

        public Stub() {
            attachInterface(this, "com.coloros.ocs.base.IAuthenticationListener");
        }

        public static IAuthenticationListener asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.coloros.ocs.base.IAuthenticationListener");
            if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof IAuthenticationListener)) {
                return (IAuthenticationListener) iInterfaceQueryLocalInterface;
            }
            return new Proxy(iBinder);
        }

        public static boolean setDefaultImpl(IAuthenticationListener iAuthenticationListener) {
            if (Proxy.sDefaultImpl == null) {
                if (iAuthenticationListener != null) {
                    Proxy.sDefaultImpl = iAuthenticationListener;
                    return true;
                }
                return false;
            }
            throw new IllegalStateException("setDefaultImpl() called twice");
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            CapabilityInfo capabilityInfoCreateFromParcel;
            if (i != 1598968902) {
                if (i != 1) {
                    if (i != 2) {
                        return super.onTransact(i, parcel, parcel2, i2);
                    }
                    parcel.enforceInterface("com.coloros.ocs.base.IAuthenticationListener");
                    onFail(parcel.readInt());
                    parcel2.writeNoException();
                    return true;
                }
                parcel.enforceInterface("com.coloros.ocs.base.IAuthenticationListener");
                if (parcel.readInt() != 0) {
                    capabilityInfoCreateFromParcel = CapabilityInfo.CREATOR.createFromParcel(parcel);
                } else {
                    capabilityInfoCreateFromParcel = null;
                }
                onSuccess(capabilityInfoCreateFromParcel);
                parcel2.writeNoException();
                return true;
            }
            parcel2.writeString("com.coloros.ocs.base.IAuthenticationListener");
            return true;
        }
    }

    void onFail(int i);

    void onSuccess(CapabilityInfo capabilityInfo);
}
