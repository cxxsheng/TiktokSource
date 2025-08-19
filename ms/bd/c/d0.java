package ms.bd.c;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import ms.bd.c.b0;

/* loaded from: classes3.dex */
public interface d0 extends IInterface {

    public static abstract class a extends Binder implements d0 {
        public static final String a = (String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0, "2331ea", new byte[]{32, 62, 77, 11, 82, Byte.MAX_VALUE, 57, 29, 108, 110, 49, Byte.MAX_VALUE, 67, 73, 85, 99, 53, 1, 103, 115, 53, 56, 67, 64, 20, 121, 48, 27, 102, 47, 10, 30, 97, 108, 126, 69, 52, 0, 116, 104, 32, 52});
        public static final /* synthetic */ int b = 0;

        /* renamed from: ms.bd.c.d0$a$a, reason: collision with other inner class name */
        public static class C0488a implements d0 {
            public IBinder a;

            public C0488a(IBinder iBinder) {
                this.a = iBinder;
            }

            @Override // ms.bd.c.d0
            public final void a(b0.b bVar) throws Throwable {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken((String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "ee6aa3", new byte[]{119, 104, 72, 91, 86, 45, 110, 75, 105, 62, 102, 41, 70, 25, 81, 49, 98, 87, 98, 35, 98, 110, 70, 16, 16, 43, 103, 77, 99, Byte.MAX_VALUE, 93, 72, 100, 60, 122, 23, 99, 86, 113, 56, 119, 98}));
                    parcelObtain.writeStrongBinder(bVar);
                } catch (Throwable th) {
                    th = th;
                }
                try {
                    if (!this.a.transact(2, parcelObtain, parcelObtain2, 0)) {
                        int i = a.b;
                    }
                    parcelObtain2.readException();
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                } catch (Throwable th2) {
                    th = th2;
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    throw th;
                }
            }

            @Override // android.os.IInterface
            public final IBinder asBinder() {
                return this.a;
            }
        }

        public static d0 a(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(a);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof d0)) ? new C0488a(iBinder) : (d0) iInterfaceQueryLocalInterface;
        }
    }

    void a(b0.b bVar);
}
