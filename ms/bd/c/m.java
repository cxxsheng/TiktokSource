package ms.bd.c;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* loaded from: classes3.dex */
public final class m implements IInterface {
    public final IBinder a;

    public m(IBinder iBinder) {
        this.a = iBinder;
    }

    public final String a() {
        String string;
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken((String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "80464a", new byte[]{42, 61, 74, 12, 9, 99, 53, 95, 105, 111, 43, 124, 106, 81, 10, 95, 63, 56, 107, 114, 44, 32, 65, 67, 8, 115}));
            this.a.transact(3, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
            string = parcelObtain2.readString();
        } catch (Throwable unused) {
            parcelObtain2.recycle();
            parcelObtain.recycle();
            string = null;
        }
        parcelObtain2.recycle();
        parcelObtain.recycle();
        return string;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.a;
    }
}
