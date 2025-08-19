package com.hihonor.android.magicx.media.audioengine;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* loaded from: classes46.dex */
public interface IHnEarReturnService extends IInterface {

    public static class Default implements IHnEarReturnService {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.hihonor.android.magicx.media.audioengine.IHnEarReturnService
        public void destroy() {
        }

        @Override // com.hihonor.android.magicx.media.audioengine.IHnEarReturnService
        public int enableEarReturn(boolean z) {
            return 0;
        }

        @Override // com.hihonor.android.magicx.media.audioengine.IHnEarReturnService
        public int getEarReturnLatency() {
            return 0;
        }

        @Override // com.hihonor.android.magicx.media.audioengine.IHnEarReturnService
        public void init(String str) {
        }

        @Override // com.hihonor.android.magicx.media.audioengine.IHnEarReturnService
        public boolean isSupported(int i) {
            return false;
        }

        @Override // com.hihonor.android.magicx.media.audioengine.IHnEarReturnService
        public int setParameter(String str, int i) {
            return 0;
        }
    }

    public static abstract class Stub extends Binder implements IHnEarReturnService {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        public static class Proxy implements IHnEarReturnService {
            public static IHnEarReturnService sDefaultImpl;
            public IBinder mRemote;

            public String getInterfaceDescriptor() {
                return "com.hihonor.android.magicx.media.audioengine.IHnEarReturnService";
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            @Override // com.hihonor.android.magicx.media.audioengine.IHnEarReturnService
            public void destroy() {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.hihonor.android.magicx.media.audioengine.IHnEarReturnService");
                    if (!this.mRemote.transact(6, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().destroy();
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.hihonor.android.magicx.media.audioengine.IHnEarReturnService
            public int getEarReturnLatency() {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.hihonor.android.magicx.media.audioengine.IHnEarReturnService");
                    if (!this.mRemote.transact(3, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().getEarReturnLatency();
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

            @Override // com.hihonor.android.magicx.media.audioengine.IHnEarReturnService
            public void init(String str) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.hihonor.android.magicx.media.audioengine.IHnEarReturnService");
                    parcelObtain.writeString(str);
                    if (!this.mRemote.transact(5, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().init(str);
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.hihonor.android.magicx.media.audioengine.IHnEarReturnService
            public int enableEarReturn(boolean z) {
                int i;
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.hihonor.android.magicx.media.audioengine.IHnEarReturnService");
                    if (z) {
                        i = 1;
                    } else {
                        i = 0;
                    }
                    parcelObtain.writeInt(i);
                    if (!this.mRemote.transact(2, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().enableEarReturn(z);
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.hihonor.android.magicx.media.audioengine.IHnEarReturnService
            public boolean isSupported(int i) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.hihonor.android.magicx.media.audioengine.IHnEarReturnService");
                    parcelObtain.writeInt(i);
                    boolean z = false;
                    if (!this.mRemote.transact(1, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().isSupported(i);
                    }
                    parcelObtain2.readException();
                    if (parcelObtain2.readInt() != 0) {
                        z = true;
                    }
                    return z;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.hihonor.android.magicx.media.audioengine.IHnEarReturnService
            public int setParameter(String str, int i) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.hihonor.android.magicx.media.audioengine.IHnEarReturnService");
                    parcelObtain.writeString(str);
                    parcelObtain.writeInt(i);
                    if (!this.mRemote.transact(4, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().setParameter(str, i);
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }

        public static IHnEarReturnService getDefaultImpl() {
            return Proxy.sDefaultImpl;
        }

        public Stub() {
            attachInterface(this, "com.hihonor.android.magicx.media.audioengine.IHnEarReturnService");
        }

        public static IHnEarReturnService asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.hihonor.android.magicx.media.audioengine.IHnEarReturnService");
            if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof IHnEarReturnService)) {
                return (IHnEarReturnService) iInterfaceQueryLocalInterface;
            }
            return new Proxy(iBinder);
        }

        public static boolean setDefaultImpl(IHnEarReturnService iHnEarReturnService) {
            if (Proxy.sDefaultImpl == null) {
                if (iHnEarReturnService != null) {
                    Proxy.sDefaultImpl = iHnEarReturnService;
                    return true;
                }
                return false;
            }
            throw new IllegalStateException("setDefaultImpl() called twice");
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            boolean z;
            if (i != 1598968902) {
                switch (i) {
                    case 1:
                        parcel.enforceInterface("com.hihonor.android.magicx.media.audioengine.IHnEarReturnService");
                        boolean zIsSupported = isSupported(parcel.readInt());
                        parcel2.writeNoException();
                        parcel2.writeInt(zIsSupported ? 1 : 0);
                        return true;
                    case 2:
                        parcel.enforceInterface("com.hihonor.android.magicx.media.audioengine.IHnEarReturnService");
                        if (parcel.readInt() != 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        int iEnableEarReturn = enableEarReturn(z);
                        parcel2.writeNoException();
                        parcel2.writeInt(iEnableEarReturn);
                        return true;
                    case 3:
                        parcel.enforceInterface("com.hihonor.android.magicx.media.audioengine.IHnEarReturnService");
                        int earReturnLatency = getEarReturnLatency();
                        parcel2.writeNoException();
                        parcel2.writeInt(earReturnLatency);
                        return true;
                    case 4:
                        parcel.enforceInterface("com.hihonor.android.magicx.media.audioengine.IHnEarReturnService");
                        int parameter = setParameter(parcel.readString(), parcel.readInt());
                        parcel2.writeNoException();
                        parcel2.writeInt(parameter);
                        return true;
                    case 5:
                        parcel.enforceInterface("com.hihonor.android.magicx.media.audioengine.IHnEarReturnService");
                        init(parcel.readString());
                        parcel2.writeNoException();
                        return true;
                    case 6:
                        parcel.enforceInterface("com.hihonor.android.magicx.media.audioengine.IHnEarReturnService");
                        destroy();
                        parcel2.writeNoException();
                        return true;
                    default:
                        return super.onTransact(i, parcel, parcel2, i2);
                }
            }
            parcel2.writeString("com.hihonor.android.magicx.media.audioengine.IHnEarReturnService");
            return true;
        }
    }

    void destroy();

    int enableEarReturn(boolean z);

    int getEarReturnLatency();

    void init(String str);

    boolean isSupported(int i);

    int setParameter(String str, int i);
}
