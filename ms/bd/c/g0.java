package ms.bd.c;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.GlobalProxyLancet;

/* loaded from: classes3.dex */
public final class g0 implements IInterface {
    public final IBinder a;

    public g0(IBinder iBinder) {
        this.a = iBinder;
    }

    public final String a() throws Throwable {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            try {
                parcelObtain.writeInterfaceToken((String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "914843", new byte[]{43, 60, 74, 2, 17, 49, 51, 94, 97, 109, 62, 58, 68, 73, 2, 32, 41, 21, 119, 126, 33, 48, 66, 2, 34, 0, 63, 6, 108, 107, 45, 58, 67, 101, 5, 48, 63, 2, 99, 105, 43, 54}));
                try {
                    this.a.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    String string = parcelObtain2.readString();
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    return string;
                } catch (Exception e) {
                    e = e;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    return null;
                }
            } catch (Throwable th) {
                th = th;
                parcelObtain2.recycle();
                parcelObtain.recycle();
                throw th;
            }
        } catch (Exception e2) {
            e = e2;
        } catch (Throwable th2) {
            th = th2;
            parcelObtain2.recycle();
            parcelObtain.recycle();
            throw th;
        }
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return null;
    }
}
