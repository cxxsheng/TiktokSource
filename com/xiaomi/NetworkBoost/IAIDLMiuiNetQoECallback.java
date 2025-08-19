package com.xiaomi.NetworkBoost;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* loaded from: classes46.dex */
public interface IAIDLMiuiNetQoECallback extends IInterface {

    public static abstract class Stub extends Binder implements IAIDLMiuiNetQoECallback {

        public static class a implements IAIDLMiuiNetQoECallback {
            public static IAIDLMiuiNetQoECallback b;
            public IBinder a;

            public a(IBinder iBinder) {
                this.a = iBinder;
            }

            @Override // android.os.IInterface
            public final IBinder asBinder() {
                return this.a;
            }

            @Override // com.xiaomi.NetworkBoost.IAIDLMiuiNetQoECallback
            public final void masterQoECallBack(NetLinkLayerQoE netLinkLayerQoE) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.xiaomi.NetworkBoost.IAIDLMiuiNetQoECallback");
                    if (netLinkLayerQoE != null) {
                        parcelObtain.writeInt(1);
                        netLinkLayerQoE.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    if (this.a.transact(1, parcelObtain, null, 1) || Stub.getDefaultImpl() == null) {
                        return;
                    }
                    Stub.getDefaultImpl().masterQoECallBack(netLinkLayerQoE);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.xiaomi.NetworkBoost.IAIDLMiuiNetQoECallback
            public final void slaveQoECallBack(NetLinkLayerQoE netLinkLayerQoE) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.xiaomi.NetworkBoost.IAIDLMiuiNetQoECallback");
                    if (netLinkLayerQoE != null) {
                        parcelObtain.writeInt(1);
                        netLinkLayerQoE.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    if (this.a.transact(2, parcelObtain, null, 1) || Stub.getDefaultImpl() == null) {
                        return;
                    }
                    Stub.getDefaultImpl().slaveQoECallBack(netLinkLayerQoE);
                } finally {
                    parcelObtain.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, "com.xiaomi.NetworkBoost.IAIDLMiuiNetQoECallback");
        }

        public static IAIDLMiuiNetQoECallback asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.xiaomi.NetworkBoost.IAIDLMiuiNetQoECallback");
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof IAIDLMiuiNetQoECallback)) ? new a(iBinder) : (IAIDLMiuiNetQoECallback) iInterfaceQueryLocalInterface;
        }

        public static IAIDLMiuiNetQoECallback getDefaultImpl() {
            return a.b;
        }

        public static boolean setDefaultImpl(IAIDLMiuiNetQoECallback iAIDLMiuiNetQoECallback) {
            if (a.b != null) {
                throw new IllegalStateException("setDefaultImpl() called twice");
            }
            if (iAIDLMiuiNetQoECallback == null) {
                return false;
            }
            a.b = iAIDLMiuiNetQoECallback;
            return true;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            if (i == 1) {
                parcel.enforceInterface("com.xiaomi.NetworkBoost.IAIDLMiuiNetQoECallback");
                masterQoECallBack(parcel.readInt() != 0 ? NetLinkLayerQoE.CREATOR.createFromParcel(parcel) : null);
                return true;
            }
            if (i == 2) {
                parcel.enforceInterface("com.xiaomi.NetworkBoost.IAIDLMiuiNetQoECallback");
                slaveQoECallBack(parcel.readInt() != 0 ? NetLinkLayerQoE.CREATOR.createFromParcel(parcel) : null);
                return true;
            }
            if (i != 1598968902) {
                return super.onTransact(i, parcel, parcel2, i2);
            }
            parcel2.writeString("com.xiaomi.NetworkBoost.IAIDLMiuiNetQoECallback");
            return true;
        }
    }

    void masterQoECallBack(NetLinkLayerQoE netLinkLayerQoE);

    void slaveQoECallBack(NetLinkLayerQoE netLinkLayerQoE);
}
