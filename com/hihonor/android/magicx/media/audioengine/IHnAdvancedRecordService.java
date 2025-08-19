package com.hihonor.android.magicx.media.audioengine;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* loaded from: classes46.dex */
public interface IHnAdvancedRecordService extends IInterface {

    public static class Default implements IHnAdvancedRecordService {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.hihonor.android.magicx.media.audioengine.IHnAdvancedRecordService
        public void destroy() {
        }

        @Override // com.hihonor.android.magicx.media.audioengine.IHnAdvancedRecordService
        public boolean disableAdvancedRecord() {
            return false;
        }

        @Override // com.hihonor.android.magicx.media.audioengine.IHnAdvancedRecordService
        public boolean enableAdvancedRecord() {
            return false;
        }

        @Override // com.hihonor.android.magicx.media.audioengine.IHnAdvancedRecordService
        public void init(String str) {
        }

        @Override // com.hihonor.android.magicx.media.audioengine.IHnAdvancedRecordService
        public boolean isSupported(int i) {
            return false;
        }
    }

    public static abstract class Stub extends Binder implements IHnAdvancedRecordService {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        public static class Proxy implements IHnAdvancedRecordService {
            public static IHnAdvancedRecordService sDefaultImpl;
            public IBinder mRemote;

            public String getInterfaceDescriptor() {
                return "com.hihonor.android.magicx.media.audioengine.IHnAdvancedRecordService";
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            @Override // com.hihonor.android.magicx.media.audioengine.IHnAdvancedRecordService
            public void destroy() {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.hihonor.android.magicx.media.audioengine.IHnAdvancedRecordService");
                    if (!this.mRemote.transact(2, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().destroy();
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.hihonor.android.magicx.media.audioengine.IHnAdvancedRecordService
            public boolean disableAdvancedRecord() {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.hihonor.android.magicx.media.audioengine.IHnAdvancedRecordService");
                    boolean z = false;
                    if (!this.mRemote.transact(4, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().disableAdvancedRecord();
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

            @Override // com.hihonor.android.magicx.media.audioengine.IHnAdvancedRecordService
            public boolean enableAdvancedRecord() {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.hihonor.android.magicx.media.audioengine.IHnAdvancedRecordService");
                    boolean z = false;
                    if (!this.mRemote.transact(3, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().enableAdvancedRecord();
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

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // com.hihonor.android.magicx.media.audioengine.IHnAdvancedRecordService
            public void init(String str) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.hihonor.android.magicx.media.audioengine.IHnAdvancedRecordService");
                    parcelObtain.writeString(str);
                    if (!this.mRemote.transact(1, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().init(str);
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.hihonor.android.magicx.media.audioengine.IHnAdvancedRecordService
            public boolean isSupported(int i) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.hihonor.android.magicx.media.audioengine.IHnAdvancedRecordService");
                    parcelObtain.writeInt(i);
                    boolean z = false;
                    if (!this.mRemote.transact(5, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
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
        }

        public static IHnAdvancedRecordService getDefaultImpl() {
            return Proxy.sDefaultImpl;
        }

        public Stub() {
            attachInterface(this, "com.hihonor.android.magicx.media.audioengine.IHnAdvancedRecordService");
        }

        public static IHnAdvancedRecordService asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.hihonor.android.magicx.media.audioengine.IHnAdvancedRecordService");
            if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof IHnAdvancedRecordService)) {
                return (IHnAdvancedRecordService) iInterfaceQueryLocalInterface;
            }
            return new Proxy(iBinder);
        }

        public static boolean setDefaultImpl(IHnAdvancedRecordService iHnAdvancedRecordService) {
            if (Proxy.sDefaultImpl == null) {
                if (iHnAdvancedRecordService != null) {
                    Proxy.sDefaultImpl = iHnAdvancedRecordService;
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
                        if (i != 4) {
                            if (i != 5) {
                                if (i != 1598968902) {
                                    return super.onTransact(i, parcel, parcel2, i2);
                                }
                                parcel2.writeString("com.hihonor.android.magicx.media.audioengine.IHnAdvancedRecordService");
                                return true;
                            }
                            parcel.enforceInterface("com.hihonor.android.magicx.media.audioengine.IHnAdvancedRecordService");
                            boolean zIsSupported = isSupported(parcel.readInt());
                            parcel2.writeNoException();
                            parcel2.writeInt(zIsSupported ? 1 : 0);
                            return true;
                        }
                        parcel.enforceInterface("com.hihonor.android.magicx.media.audioengine.IHnAdvancedRecordService");
                        boolean zDisableAdvancedRecord = disableAdvancedRecord();
                        parcel2.writeNoException();
                        parcel2.writeInt(zDisableAdvancedRecord ? 1 : 0);
                        return true;
                    }
                    parcel.enforceInterface("com.hihonor.android.magicx.media.audioengine.IHnAdvancedRecordService");
                    boolean zEnableAdvancedRecord = enableAdvancedRecord();
                    parcel2.writeNoException();
                    parcel2.writeInt(zEnableAdvancedRecord ? 1 : 0);
                    return true;
                }
                parcel.enforceInterface("com.hihonor.android.magicx.media.audioengine.IHnAdvancedRecordService");
                destroy();
                parcel2.writeNoException();
                return true;
            }
            parcel.enforceInterface("com.hihonor.android.magicx.media.audioengine.IHnAdvancedRecordService");
            init(parcel.readString());
            parcel2.writeNoException();
            return true;
        }
    }

    void destroy();

    boolean disableAdvancedRecord();

    boolean enableAdvancedRecord();

    void init(String str);

    boolean isSupported(int i);
}
