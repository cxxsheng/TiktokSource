package ms.bd.c;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import ms.bd.c.b0;

/* loaded from: classes3.dex */
public abstract class c0 extends Binder implements IInterface {
    public static final String a = (String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0, "24b211", new byte[]{32, 57, 28, 8, 6, 47, 57, 26, 61, 109, 49, 120, 18, 74, 1, 51, 53, 6, 54, 112, 53, 63, 18, 67, 64, 41, 48, 28, 55, 44, 10, 25, 48, 111, 42, 5, 48, 25, 63, 64, 34, 53, 26});

    public c0() {
        attachInterface(this, (String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "5402c1", new byte[]{39, 57, 78, 8, 84, 47, 62, 26, 111, 109, 54, 120, 64, 74, 83, 51, 50, 6, 100, 112, 50, 63, 64, 67, 18, 41, 55, 28, 101, 44, 13, 25, 98, 111, 120, 5, 55, 25, 109, 64, 37, 53, 72}));
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this;
    }

    @Override // android.os.Binder
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        String str = a;
        if (i == 1) {
            parcel.enforceInterface(str);
            parcel.readInt();
            parcel.readLong();
            parcel.readInt();
            parcel.readFloat();
            parcel.readDouble();
            parcel.readString();
        } else {
            if (i != 2) {
                if (i != 1598968902) {
                    return super.onTransact(i, parcel, parcel2, i2);
                }
                parcel2.writeString(str);
                return true;
            }
            parcel.enforceInterface(str);
            ((b0.b) this).a(parcel.readInt(), parcel.readInt() != 0 ? (Bundle) Bundle.CREATOR.createFromParcel(parcel) : null);
        }
        parcel2.writeNoException();
        return true;
    }
}
