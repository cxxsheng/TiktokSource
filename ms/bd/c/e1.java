package ms.bd.c;

import android.os.IBinder;
import android.os.IInterface;

/* loaded from: classes3.dex */
public final class e1 implements IInterface {
    public IBinder a;

    public e1(IBinder iBinder) {
        this.a = iBinder;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.a;
    }
}
