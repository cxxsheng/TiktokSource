package ms.bd.c;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.GlobalProxyLancet;

/* loaded from: classes3.dex */
public final class z implements IInterface {
    public final IBinder a;

    public z(IBinder iBinder) {
        this.a = iBinder;
    }

    public final String a() {
        String string;
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken((String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "350312", new byte[]{33, 56, 78, 9, 27, 42, 52, 29, 114, 45, 45, 39, 70, 73, 10, 32, 38, 29, 98, 102, 108, 54, 74, 67, 2, 107, 31, 4, 100, 109, 6, 50, 85, 78, 13, 32, 25, 16, 100, 109, 54, 62, 69, 78, 11, 55, 3, 17, 115, 117, 43, 52, 70}));
            try {
                this.a.transact(1, parcelObtain, parcelObtain2, 0);
                parcelObtain2.readException();
                string = parcelObtain2.readString();
            } catch (Throwable th) {
                th = th;
                parcelObtain.recycle();
                parcelObtain2.recycle();
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                string = null;
                parcelObtain.recycle();
                parcelObtain2.recycle();
                return string;
            }
        } catch (Throwable th2) {
            th = th2;
        }
        parcelObtain.recycle();
        parcelObtain2.recycle();
        return string;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.a;
    }
}
