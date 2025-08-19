package com.huawei.hms.core.aidl;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* loaded from: classes3.dex */
public interface c extends IInterface {

    public static abstract class a extends Binder implements c {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        /* renamed from: com.huawei.hms.core.aidl.c$a$a, reason: collision with other inner class name */
        public static class C0149a implements c {
            public static c b;
            public IBinder a;

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.a;
            }

            public C0149a(IBinder iBinder) {
                this.a = iBinder;
            }
        }

        public static c getDefaultImpl() {
            return C0149a.b;
        }

        public a() {
            attachInterface(this, "com.huawei.hms.core.aidl.IAIDLCallback");
        }

        public static boolean setDefaultImpl(c cVar) {
            if (C0149a.b == null && cVar != null) {
                C0149a.b = cVar;
                return true;
            }
            return false;
        }

        public static c asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.huawei.hms.core.aidl.IAIDLCallback");
            if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof c)) {
                return (c) iInterfaceQueryLocalInterface;
            }
            return new C0149a(iBinder);
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            b bVarCreateFromParcel;
            if (i != 1) {
                if (i != 1598968902) {
                    return super.onTransact(i, parcel, parcel2, i2);
                }
                parcel2.writeString("com.huawei.hms.core.aidl.IAIDLCallback");
                return true;
            }
            parcel.enforceInterface("com.huawei.hms.core.aidl.IAIDLCallback");
            if (parcel.readInt() != 0) {
                bVarCreateFromParcel = b.CREATOR.createFromParcel(parcel);
            } else {
                bVarCreateFromParcel = null;
            }
            call(bVarCreateFromParcel);
            return true;
        }
    }

    void call(b bVar);
}
