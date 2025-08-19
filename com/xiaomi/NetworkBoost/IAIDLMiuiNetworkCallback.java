package com.xiaomi.NetworkBoost;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import java.util.List;

/* loaded from: classes46.dex */
public interface IAIDLMiuiNetworkCallback extends IInterface {

    public static abstract class Stub extends Binder implements IAIDLMiuiNetworkCallback {

        public static class a implements IAIDLMiuiNetworkCallback {
            public static IAIDLMiuiNetworkCallback b;
            public IBinder a;

            public a(IBinder iBinder) {
                this.a = iBinder;
            }

            @Override // android.os.IInterface
            public final IBinder asBinder() {
                return this.a;
            }

            @Override // com.xiaomi.NetworkBoost.IAIDLMiuiNetworkCallback
            public final void dsdaStateChanged(boolean z) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.xiaomi.NetworkBoost.IAIDLMiuiNetworkCallback");
                    parcelObtain.writeInt(z ? 1 : 0);
                    if (this.a.transact(8, parcelObtain, null, 1) || Stub.getDefaultImpl() == null) {
                        return;
                    }
                    Stub.getDefaultImpl().dsdaStateChanged(z);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.xiaomi.NetworkBoost.IAIDLMiuiNetworkCallback
            public final void ifaceAdded(List<String> list) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.xiaomi.NetworkBoost.IAIDLMiuiNetworkCallback");
                    parcelObtain.writeStringList(list);
                    if (this.a.transact(5, parcelObtain, null, 1) || Stub.getDefaultImpl() == null) {
                        return;
                    }
                    Stub.getDefaultImpl().ifaceAdded(list);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.xiaomi.NetworkBoost.IAIDLMiuiNetworkCallback
            public final void ifaceRemoved(List<String> list) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.xiaomi.NetworkBoost.IAIDLMiuiNetworkCallback");
                    parcelObtain.writeStringList(list);
                    if (this.a.transact(6, parcelObtain, null, 1) || Stub.getDefaultImpl() == null) {
                        return;
                    }
                    Stub.getDefaultImpl().ifaceRemoved(list);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.xiaomi.NetworkBoost.IAIDLMiuiNetworkCallback
            public final void mediaPlayerPolicyNotify(int i, int i2, int i3) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.xiaomi.NetworkBoost.IAIDLMiuiNetworkCallback");
                    parcelObtain.writeInt(i);
                    parcelObtain.writeInt(i2);
                    parcelObtain.writeInt(i3);
                    if (this.a.transact(9, parcelObtain, null, 1) || Stub.getDefaultImpl() == null) {
                        return;
                    }
                    Stub.getDefaultImpl().mediaPlayerPolicyNotify(i, i2, i3);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.xiaomi.NetworkBoost.IAIDLMiuiNetworkCallback
            public final void onNetworkPriorityChanged(int i, int i2, int i3) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.xiaomi.NetworkBoost.IAIDLMiuiNetworkCallback");
                    parcelObtain.writeInt(i);
                    parcelObtain.writeInt(i2);
                    parcelObtain.writeInt(i3);
                    if (this.a.transact(10, parcelObtain, null, 1) || Stub.getDefaultImpl() == null) {
                        return;
                    }
                    Stub.getDefaultImpl().onNetworkPriorityChanged(i, i2, i3);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.xiaomi.NetworkBoost.IAIDLMiuiNetworkCallback
            public final void onScanSuccussed(int i) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.xiaomi.NetworkBoost.IAIDLMiuiNetworkCallback");
                    parcelObtain.writeInt(i);
                    if (this.a.transact(1, parcelObtain, null, 1) || Stub.getDefaultImpl() == null) {
                        return;
                    }
                    Stub.getDefaultImpl().onScanSuccussed(i);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.xiaomi.NetworkBoost.IAIDLMiuiNetworkCallback
            public final void onSetSlaveWifiResult(boolean z) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.xiaomi.NetworkBoost.IAIDLMiuiNetworkCallback");
                    parcelObtain.writeInt(z ? 1 : 0);
                    if (this.a.transact(2, parcelObtain, null, 1) || Stub.getDefaultImpl() == null) {
                        return;
                    }
                    Stub.getDefaultImpl().onSetSlaveWifiResult(z);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.xiaomi.NetworkBoost.IAIDLMiuiNetworkCallback
            public final void onSlaveWifiConnected(boolean z) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.xiaomi.NetworkBoost.IAIDLMiuiNetworkCallback");
                    parcelObtain.writeInt(z ? 1 : 0);
                    if (this.a.transact(3, parcelObtain, null, 1) || Stub.getDefaultImpl() == null) {
                        return;
                    }
                    Stub.getDefaultImpl().onSlaveWifiConnected(z);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.xiaomi.NetworkBoost.IAIDLMiuiNetworkCallback
            public final void onSlaveWifiDisconnected(boolean z) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.xiaomi.NetworkBoost.IAIDLMiuiNetworkCallback");
                    parcelObtain.writeInt(z ? 1 : 0);
                    if (this.a.transact(4, parcelObtain, null, 1) || Stub.getDefaultImpl() == null) {
                        return;
                    }
                    Stub.getDefaultImpl().onSlaveWifiDisconnected(z);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.xiaomi.NetworkBoost.IAIDLMiuiNetworkCallback
            public final void onSlaveWifiEnable(boolean z) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.xiaomi.NetworkBoost.IAIDLMiuiNetworkCallback");
                    parcelObtain.writeInt(z ? 1 : 0);
                    if (this.a.transact(7, parcelObtain, null, 1) || Stub.getDefaultImpl() == null) {
                        return;
                    }
                    Stub.getDefaultImpl().onSlaveWifiEnable(z);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.xiaomi.NetworkBoost.IAIDLMiuiNetworkCallback
            public final void onSlaveWifiEnableV1(int i) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.xiaomi.NetworkBoost.IAIDLMiuiNetworkCallback");
                    parcelObtain.writeInt(i);
                    if (this.a.transact(11, parcelObtain, null, 1) || Stub.getDefaultImpl() == null) {
                        return;
                    }
                    Stub.getDefaultImpl().onSlaveWifiEnableV1(i);
                } finally {
                    parcelObtain.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, "com.xiaomi.NetworkBoost.IAIDLMiuiNetworkCallback");
        }

        public static IAIDLMiuiNetworkCallback asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.xiaomi.NetworkBoost.IAIDLMiuiNetworkCallback");
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof IAIDLMiuiNetworkCallback)) ? new a(iBinder) : (IAIDLMiuiNetworkCallback) iInterfaceQueryLocalInterface;
        }

        public static IAIDLMiuiNetworkCallback getDefaultImpl() {
            return a.b;
        }

        public static boolean setDefaultImpl(IAIDLMiuiNetworkCallback iAIDLMiuiNetworkCallback) {
            if (a.b != null) {
                throw new IllegalStateException("setDefaultImpl() called twice");
            }
            if (iAIDLMiuiNetworkCallback == null) {
                return false;
            }
            a.b = iAIDLMiuiNetworkCallback;
            return true;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            if (i == 1598968902) {
                parcel2.writeString("com.xiaomi.NetworkBoost.IAIDLMiuiNetworkCallback");
                return true;
            }
            switch (i) {
                case 1:
                    parcel.enforceInterface("com.xiaomi.NetworkBoost.IAIDLMiuiNetworkCallback");
                    onScanSuccussed(parcel.readInt());
                    return true;
                case 2:
                    parcel.enforceInterface("com.xiaomi.NetworkBoost.IAIDLMiuiNetworkCallback");
                    onSetSlaveWifiResult(parcel.readInt() != 0);
                    return true;
                case 3:
                    parcel.enforceInterface("com.xiaomi.NetworkBoost.IAIDLMiuiNetworkCallback");
                    onSlaveWifiConnected(parcel.readInt() != 0);
                    return true;
                case 4:
                    parcel.enforceInterface("com.xiaomi.NetworkBoost.IAIDLMiuiNetworkCallback");
                    onSlaveWifiDisconnected(parcel.readInt() != 0);
                    return true;
                case 5:
                    parcel.enforceInterface("com.xiaomi.NetworkBoost.IAIDLMiuiNetworkCallback");
                    ifaceAdded(parcel.createStringArrayList());
                    return true;
                case 6:
                    parcel.enforceInterface("com.xiaomi.NetworkBoost.IAIDLMiuiNetworkCallback");
                    ifaceRemoved(parcel.createStringArrayList());
                    return true;
                case 7:
                    parcel.enforceInterface("com.xiaomi.NetworkBoost.IAIDLMiuiNetworkCallback");
                    onSlaveWifiEnable(parcel.readInt() != 0);
                    return true;
                case 8:
                    parcel.enforceInterface("com.xiaomi.NetworkBoost.IAIDLMiuiNetworkCallback");
                    dsdaStateChanged(parcel.readInt() != 0);
                    return true;
                case 9:
                    parcel.enforceInterface("com.xiaomi.NetworkBoost.IAIDLMiuiNetworkCallback");
                    mediaPlayerPolicyNotify(parcel.readInt(), parcel.readInt(), parcel.readInt());
                    return true;
                case 10:
                    parcel.enforceInterface("com.xiaomi.NetworkBoost.IAIDLMiuiNetworkCallback");
                    onNetworkPriorityChanged(parcel.readInt(), parcel.readInt(), parcel.readInt());
                    return true;
                case 11:
                    parcel.enforceInterface("com.xiaomi.NetworkBoost.IAIDLMiuiNetworkCallback");
                    onSlaveWifiEnableV1(parcel.readInt());
                    return true;
                default:
                    return super.onTransact(i, parcel, parcel2, i2);
            }
        }
    }

    void dsdaStateChanged(boolean z);

    void ifaceAdded(List<String> list);

    void ifaceRemoved(List<String> list);

    void mediaPlayerPolicyNotify(int i, int i2, int i3);

    void onNetworkPriorityChanged(int i, int i2, int i3);

    void onScanSuccussed(int i);

    void onSetSlaveWifiResult(boolean z);

    void onSlaveWifiConnected(boolean z);

    void onSlaveWifiDisconnected(boolean z);

    void onSlaveWifiEnable(boolean z);

    void onSlaveWifiEnableV1(int i);
}
