package ms.bd.c;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.GlobalProxyLancet;

/* loaded from: classes3.dex */
public final class p1 implements IInterface {
    public final IBinder a;

    public p1(IBinder iBinder) {
        this.a = iBinder;
    }

    public final String a() {
        String string;
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken((String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "b57d6b", new byte[]{112, 56, 73, 94, 26, 116, 108, 7, 115, 58, 116, 121, 69, 30, 13, 103, 110, 29, 98, 122, 119, 50, 82, 25, 10, 112, 104, 16, 117, 49, 97, 33, 77, 19, 12, 59, 72, 48, 99, 34, 122, 52, 65, 57, 13, 70, 100, 6, 112, 61, 112, 50}));
            try {
                this.a.transact(1, parcelObtain, parcelObtain2, 0);
                parcelObtain2.readException();
                string = parcelObtain2.readString();
            } catch (Throwable th) {
                th = th;
                parcelObtain2.recycle();
                parcelObtain.recycle();
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                string = null;
                parcelObtain2.recycle();
                parcelObtain.recycle();
                return string;
            }
        } catch (Throwable th2) {
            th = th2;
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
