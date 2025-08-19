package com.huawei.nb.searchmanager.callback;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.SharedMemory;
import com.huawei.nb.searchmanager.client.model.ChangedIndexContent;

/* loaded from: classes46.dex */
public interface IIndexChangeCallback extends IInterface {

    public static class Default implements IIndexChangeCallback {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.huawei.nb.searchmanager.callback.IIndexChangeCallback
        public void onDataChanged(String str, ChangedIndexContent changedIndexContent) {
        }

        @Override // com.huawei.nb.searchmanager.callback.IIndexChangeCallback
        public void onDataChangedLarge(String str, SharedMemory sharedMemory, int i) {
        }
    }

    public static abstract class Stub extends Binder implements IIndexChangeCallback {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        public static class Proxy implements IIndexChangeCallback {
            public static IIndexChangeCallback sDefaultImpl;
            public IBinder mRemote;

            public String getInterfaceDescriptor() {
                return "com.huawei.nb.searchmanager.callback.IIndexChangeCallback";
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // com.huawei.nb.searchmanager.callback.IIndexChangeCallback
            public void onDataChanged(String str, ChangedIndexContent changedIndexContent) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.huawei.nb.searchmanager.callback.IIndexChangeCallback");
                    parcelObtain.writeString(str);
                    if (changedIndexContent == null) {
                        parcelObtain.writeInt(0);
                    } else {
                        parcelObtain.writeInt(1);
                        changedIndexContent.writeToParcel(parcelObtain, 0);
                    }
                    if (!this.mRemote.transact(1, parcelObtain, null, 1) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().onDataChanged(str, changedIndexContent);
                    }
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.huawei.nb.searchmanager.callback.IIndexChangeCallback
            public void onDataChangedLarge(String str, SharedMemory sharedMemory, int i) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.huawei.nb.searchmanager.callback.IIndexChangeCallback");
                    parcelObtain.writeString(str);
                    if (sharedMemory == null) {
                        parcelObtain.writeInt(0);
                    } else {
                        parcelObtain.writeInt(1);
                        sharedMemory.writeToParcel(parcelObtain, 0);
                    }
                    parcelObtain.writeInt(i);
                    if (!this.mRemote.transact(2, parcelObtain, null, 1) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().onDataChangedLarge(str, sharedMemory, i);
                    }
                } finally {
                    parcelObtain.recycle();
                }
            }
        }

        public static IIndexChangeCallback getDefaultImpl() {
            return Proxy.sDefaultImpl;
        }

        public Stub() {
            attachInterface(this, "com.huawei.nb.searchmanager.callback.IIndexChangeCallback");
        }

        public static IIndexChangeCallback asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.huawei.nb.searchmanager.callback.IIndexChangeCallback");
            if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof IIndexChangeCallback)) {
                return (IIndexChangeCallback) iInterfaceQueryLocalInterface;
            }
            return new Proxy(iBinder);
        }

        public static boolean setDefaultImpl(IIndexChangeCallback iIndexChangeCallback) {
            if (Proxy.sDefaultImpl == null) {
                if (iIndexChangeCallback != null) {
                    Proxy.sDefaultImpl = iIndexChangeCallback;
                    return true;
                }
                return false;
            }
            throw new IllegalStateException("setDefaultImpl() called twice");
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            ChangedIndexContent changedIndexContentCreateFromParcel = null;
            SharedMemory sharedMemory = null;
            if (i != 1) {
                if (i != 2) {
                    if (i != 1598968902) {
                        return super.onTransact(i, parcel, parcel2, i2);
                    }
                    parcel2.writeString("com.huawei.nb.searchmanager.callback.IIndexChangeCallback");
                    return true;
                }
                parcel.enforceInterface("com.huawei.nb.searchmanager.callback.IIndexChangeCallback");
                String string = parcel.readString();
                if (parcel.readInt() != 0) {
                    sharedMemory = (SharedMemory) SharedMemory.CREATOR.createFromParcel(parcel);
                }
                onDataChangedLarge(string, sharedMemory, parcel.readInt());
                return true;
            }
            parcel.enforceInterface("com.huawei.nb.searchmanager.callback.IIndexChangeCallback");
            String string2 = parcel.readString();
            if (parcel.readInt() != 0) {
                changedIndexContentCreateFromParcel = ChangedIndexContent.CREATOR.createFromParcel(parcel);
            }
            onDataChanged(string2, changedIndexContentCreateFromParcel);
            return true;
        }
    }

    void onDataChanged(String str, ChangedIndexContent changedIndexContent);

    void onDataChangedLarge(String str, SharedMemory sharedMemory, int i);
}
