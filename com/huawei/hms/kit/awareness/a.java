package com.huawei.hms.kit.awareness;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import androidx.core.view.MotionEventCompat;
import com.huawei.hms.kit.awareness.a.a.f;
import com.huawei.hms.kit.awareness.a.a.k;
import com.huawei.hms.kit.awareness.a.a.m;
import com.huawei.hms.kit.awareness.a.a.p;
import com.huawei.hms.kit.awareness.b;
import com.huawei.hms.kit.awareness.b.i;
import com.huawei.hms.kit.awareness.barrier.BarrierQueryRequest;
import com.huawei.hms.kit.awareness.barrier.BarrierUpdateRequest;
import com.huawei.hms.kit.awareness.donate.DonateRequest;

/* loaded from: classes49.dex */
public interface a extends IInterface {

    /* renamed from: com.huawei.hms.kit.awareness.a$a, reason: collision with other inner class name */
    public static abstract class AbstractBinderC0153a extends Binder implements a {

        /* renamed from: com.huawei.hms.kit.awareness.a$a$a, reason: collision with other inner class name */
        public static class C0154a implements a {
            public static a b;
            public IBinder a;

            public C0154a(IBinder iBinder) {
                this.a = iBinder;
            }

            @Override // com.huawei.hms.kit.awareness.a
            public f a(k kVar, com.huawei.hms.kit.awareness.b bVar) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.huawei.hms.kit.awareness.AwarenessBinder");
                    if (kVar != null) {
                        parcelObtain.writeInt(1);
                        kVar.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    parcelObtain.writeStrongBinder(bVar != null ? bVar.asBinder() : null);
                    if (!this.a.transact(3, parcelObtain, parcelObtain2, 0) && AbstractBinderC0153a.a() != null) {
                        return AbstractBinderC0153a.a().a(kVar, bVar);
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0 ? f.CREATOR.createFromParcel(parcelObtain2) : null;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.huawei.hms.kit.awareness.a
            public f a(m mVar, com.huawei.hms.kit.awareness.b bVar) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.huawei.hms.kit.awareness.AwarenessBinder");
                    if (mVar != null) {
                        parcelObtain.writeInt(1);
                        mVar.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    parcelObtain.writeStrongBinder(bVar != null ? bVar.asBinder() : null);
                    if (!this.a.transact(12, parcelObtain, parcelObtain2, 0) && AbstractBinderC0153a.a() != null) {
                        return AbstractBinderC0153a.a().a(mVar, bVar);
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0 ? f.CREATOR.createFromParcel(parcelObtain2) : null;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.huawei.hms.kit.awareness.a
            public f a(p pVar, com.huawei.hms.kit.awareness.b bVar) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.huawei.hms.kit.awareness.AwarenessBinder");
                    if (pVar != null) {
                        parcelObtain.writeInt(1);
                        pVar.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    parcelObtain.writeStrongBinder(bVar != null ? bVar.asBinder() : null);
                    if (!this.a.transact(18, parcelObtain, parcelObtain2, 0) && AbstractBinderC0153a.a() != null) {
                        return AbstractBinderC0153a.a().a(pVar, bVar);
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0 ? f.CREATOR.createFromParcel(parcelObtain2) : null;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.huawei.hms.kit.awareness.a
            public f a(com.huawei.hms.kit.awareness.b.c cVar, com.huawei.hms.kit.awareness.b bVar) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.huawei.hms.kit.awareness.AwarenessBinder");
                    if (cVar != null) {
                        parcelObtain.writeInt(1);
                        cVar.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    parcelObtain.writeStrongBinder(bVar != null ? bVar.asBinder() : null);
                    if (!this.a.transact(4, parcelObtain, parcelObtain2, 0) && AbstractBinderC0153a.a() != null) {
                        return AbstractBinderC0153a.a().a(cVar, bVar);
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0 ? f.CREATOR.createFromParcel(parcelObtain2) : null;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.huawei.hms.kit.awareness.a
            public f a(i iVar, com.huawei.hms.kit.awareness.b bVar) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.huawei.hms.kit.awareness.AwarenessBinder");
                    if (iVar != null) {
                        parcelObtain.writeInt(1);
                        iVar.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    parcelObtain.writeStrongBinder(bVar != null ? bVar.asBinder() : null);
                    if (!this.a.transact(11, parcelObtain, parcelObtain2, 0) && AbstractBinderC0153a.a() != null) {
                        return AbstractBinderC0153a.a().a(iVar, bVar);
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0 ? f.CREATOR.createFromParcel(parcelObtain2) : null;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.huawei.hms.kit.awareness.a
            public f a(com.huawei.hms.kit.awareness.b bVar) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.huawei.hms.kit.awareness.AwarenessBinder");
                    parcelObtain.writeStrongBinder(bVar != null ? bVar.asBinder() : null);
                    if (!this.a.transact(5, parcelObtain, parcelObtain2, 0) && AbstractBinderC0153a.a() != null) {
                        return AbstractBinderC0153a.a().a(bVar);
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0 ? f.CREATOR.createFromParcel(parcelObtain2) : null;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.huawei.hms.kit.awareness.a
            public f a(BarrierUpdateRequest barrierUpdateRequest, com.huawei.hms.kit.awareness.b bVar) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.huawei.hms.kit.awareness.AwarenessBinder");
                    if (barrierUpdateRequest != null) {
                        parcelObtain.writeInt(1);
                        barrierUpdateRequest.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    parcelObtain.writeStrongBinder(bVar != null ? bVar.asBinder() : null);
                    if (!this.a.transact(2, parcelObtain, parcelObtain2, 0) && AbstractBinderC0153a.a() != null) {
                        return AbstractBinderC0153a.a().a(barrierUpdateRequest, bVar);
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0 ? f.CREATOR.createFromParcel(parcelObtain2) : null;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.huawei.hms.kit.awareness.a
            public f a(DonateRequest donateRequest) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.huawei.hms.kit.awareness.AwarenessBinder");
                    if (donateRequest != null) {
                        parcelObtain.writeInt(1);
                        donateRequest.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    if (!this.a.transact(20, parcelObtain, parcelObtain2, 0) && AbstractBinderC0153a.a() != null) {
                        return AbstractBinderC0153a.a().a(donateRequest);
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0 ? f.CREATOR.createFromParcel(parcelObtain2) : null;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.huawei.hms.kit.awareness.a
            public com.huawei.hms.kit.awareness.barrier.internal.b a(BarrierQueryRequest barrierQueryRequest) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.huawei.hms.kit.awareness.AwarenessBinder");
                    if (barrierQueryRequest != null) {
                        parcelObtain.writeInt(1);
                        barrierQueryRequest.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    if (!this.a.transact(1, parcelObtain, parcelObtain2, 0) && AbstractBinderC0153a.a() != null) {
                        return AbstractBinderC0153a.a().a(barrierQueryRequest);
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0 ? com.huawei.hms.kit.awareness.barrier.internal.b.CREATOR.createFromParcel(parcelObtain2) : null;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            public String a() {
                return "com.huawei.hms.kit.awareness.AwarenessBinder";
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.a;
            }

            @Override // com.huawei.hms.kit.awareness.a
            public f b(com.huawei.hms.kit.awareness.b bVar) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.huawei.hms.kit.awareness.AwarenessBinder");
                    parcelObtain.writeStrongBinder(bVar != null ? bVar.asBinder() : null);
                    if (!this.a.transact(6, parcelObtain, parcelObtain2, 0) && AbstractBinderC0153a.a() != null) {
                        return AbstractBinderC0153a.a().b(bVar);
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0 ? f.CREATOR.createFromParcel(parcelObtain2) : null;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.huawei.hms.kit.awareness.a
            public f b(BarrierUpdateRequest barrierUpdateRequest, com.huawei.hms.kit.awareness.b bVar) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.huawei.hms.kit.awareness.AwarenessBinder");
                    if (barrierUpdateRequest != null) {
                        parcelObtain.writeInt(1);
                        barrierUpdateRequest.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    parcelObtain.writeStrongBinder(bVar != null ? bVar.asBinder() : null);
                    if (!this.a.transact(15, parcelObtain, parcelObtain2, 0) && AbstractBinderC0153a.a() != null) {
                        return AbstractBinderC0153a.a().b(barrierUpdateRequest, bVar);
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0 ? f.CREATOR.createFromParcel(parcelObtain2) : null;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.huawei.hms.kit.awareness.a
            public f c(com.huawei.hms.kit.awareness.b bVar) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.huawei.hms.kit.awareness.AwarenessBinder");
                    parcelObtain.writeStrongBinder(bVar != null ? bVar.asBinder() : null);
                    if (!this.a.transact(7, parcelObtain, parcelObtain2, 0) && AbstractBinderC0153a.a() != null) {
                        return AbstractBinderC0153a.a().c(bVar);
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0 ? f.CREATOR.createFromParcel(parcelObtain2) : null;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.huawei.hms.kit.awareness.a
            public f d(com.huawei.hms.kit.awareness.b bVar) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.huawei.hms.kit.awareness.AwarenessBinder");
                    parcelObtain.writeStrongBinder(bVar != null ? bVar.asBinder() : null);
                    if (!this.a.transact(8, parcelObtain, parcelObtain2, 0) && AbstractBinderC0153a.a() != null) {
                        return AbstractBinderC0153a.a().d(bVar);
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0 ? f.CREATOR.createFromParcel(parcelObtain2) : null;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.huawei.hms.kit.awareness.a
            public f e(com.huawei.hms.kit.awareness.b bVar) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.huawei.hms.kit.awareness.AwarenessBinder");
                    parcelObtain.writeStrongBinder(bVar != null ? bVar.asBinder() : null);
                    if (!this.a.transact(9, parcelObtain, parcelObtain2, 0) && AbstractBinderC0153a.a() != null) {
                        return AbstractBinderC0153a.a().e(bVar);
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0 ? f.CREATOR.createFromParcel(parcelObtain2) : null;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.huawei.hms.kit.awareness.a
            public f f(com.huawei.hms.kit.awareness.b bVar) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.huawei.hms.kit.awareness.AwarenessBinder");
                    parcelObtain.writeStrongBinder(bVar != null ? bVar.asBinder() : null);
                    if (!this.a.transact(10, parcelObtain, parcelObtain2, 0) && AbstractBinderC0153a.a() != null) {
                        return AbstractBinderC0153a.a().f(bVar);
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0 ? f.CREATOR.createFromParcel(parcelObtain2) : null;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.huawei.hms.kit.awareness.a
            public f g(com.huawei.hms.kit.awareness.b bVar) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.huawei.hms.kit.awareness.AwarenessBinder");
                    parcelObtain.writeStrongBinder(bVar != null ? bVar.asBinder() : null);
                    if (!this.a.transact(13, parcelObtain, parcelObtain2, 0) && AbstractBinderC0153a.a() != null) {
                        return AbstractBinderC0153a.a().g(bVar);
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0 ? f.CREATOR.createFromParcel(parcelObtain2) : null;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.huawei.hms.kit.awareness.a
            public f h(com.huawei.hms.kit.awareness.b bVar) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.huawei.hms.kit.awareness.AwarenessBinder");
                    parcelObtain.writeStrongBinder(bVar != null ? bVar.asBinder() : null);
                    if (!this.a.transact(14, parcelObtain, parcelObtain2, 0) && AbstractBinderC0153a.a() != null) {
                        return AbstractBinderC0153a.a().h(bVar);
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0 ? f.CREATOR.createFromParcel(parcelObtain2) : null;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.huawei.hms.kit.awareness.a
            public f i(com.huawei.hms.kit.awareness.b bVar) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.huawei.hms.kit.awareness.AwarenessBinder");
                    parcelObtain.writeStrongBinder(bVar != null ? bVar.asBinder() : null);
                    if (!this.a.transact(16, parcelObtain, parcelObtain2, 0) && AbstractBinderC0153a.a() != null) {
                        return AbstractBinderC0153a.a().i(bVar);
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0 ? f.CREATOR.createFromParcel(parcelObtain2) : null;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.huawei.hms.kit.awareness.a
            public f j(com.huawei.hms.kit.awareness.b bVar) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.huawei.hms.kit.awareness.AwarenessBinder");
                    parcelObtain.writeStrongBinder(bVar != null ? bVar.asBinder() : null);
                    if (!this.a.transact(17, parcelObtain, parcelObtain2, 0) && AbstractBinderC0153a.a() != null) {
                        return AbstractBinderC0153a.a().j(bVar);
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0 ? f.CREATOR.createFromParcel(parcelObtain2) : null;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.huawei.hms.kit.awareness.a
            public f k(com.huawei.hms.kit.awareness.b bVar) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.huawei.hms.kit.awareness.AwarenessBinder");
                    parcelObtain.writeStrongBinder(bVar != null ? bVar.asBinder() : null);
                    if (!this.a.transact(19, parcelObtain, parcelObtain2, 0) && AbstractBinderC0153a.a() != null) {
                        return AbstractBinderC0153a.a().k(bVar);
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0 ? f.CREATOR.createFromParcel(parcelObtain2) : null;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }

        public AbstractBinderC0153a() {
            attachInterface(this, "com.huawei.hms.kit.awareness.AwarenessBinder");
        }

        public static a a() {
            return C0154a.b;
        }

        public static a a(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.huawei.hms.kit.awareness.AwarenessBinder");
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof a)) ? new C0154a(iBinder) : (a) iInterfaceQueryLocalInterface;
        }

        public static boolean a(a aVar) {
            if (C0154a.b != null) {
                throw new IllegalStateException("setDefaultImpl() called twice");
            }
            if (aVar == null) {
                return false;
            }
            C0154a.b = aVar;
            return true;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            if (i == 1598968902) {
                parcel2.writeString("com.huawei.hms.kit.awareness.AwarenessBinder");
                return true;
            }
            switch (i) {
                case 1:
                    parcel.enforceInterface("com.huawei.hms.kit.awareness.AwarenessBinder");
                    com.huawei.hms.kit.awareness.barrier.internal.b bVarA = a(parcel.readInt() != 0 ? BarrierQueryRequest.CREATOR.createFromParcel(parcel) : null);
                    parcel2.writeNoException();
                    if (bVarA == null) {
                        parcel2.writeInt(0);
                        return true;
                    }
                    parcel2.writeInt(1);
                    bVarA.writeToParcel(parcel2, 1);
                    return true;
                case 2:
                    parcel.enforceInterface("com.huawei.hms.kit.awareness.AwarenessBinder");
                    f fVarA = a(parcel.readInt() != 0 ? BarrierUpdateRequest.CREATOR.createFromParcel(parcel) : null, b.a.a(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    if (fVarA == null) {
                        parcel2.writeInt(0);
                        return true;
                    }
                    parcel2.writeInt(1);
                    fVarA.writeToParcel(parcel2, 1);
                    return true;
                case 3:
                    parcel.enforceInterface("com.huawei.hms.kit.awareness.AwarenessBinder");
                    f fVarA2 = a(parcel.readInt() != 0 ? k.CREATOR.createFromParcel(parcel) : null, b.a.a(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    if (fVarA2 == null) {
                        parcel2.writeInt(0);
                        return true;
                    }
                    parcel2.writeInt(1);
                    fVarA2.writeToParcel(parcel2, 1);
                    return true;
                case 4:
                    parcel.enforceInterface("com.huawei.hms.kit.awareness.AwarenessBinder");
                    f fVarA3 = a(parcel.readInt() != 0 ? com.huawei.hms.kit.awareness.b.c.CREATOR.createFromParcel(parcel) : null, b.a.a(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    if (fVarA3 == null) {
                        parcel2.writeInt(0);
                        return true;
                    }
                    parcel2.writeInt(1);
                    fVarA3.writeToParcel(parcel2, 1);
                    return true;
                case 5:
                    parcel.enforceInterface("com.huawei.hms.kit.awareness.AwarenessBinder");
                    f fVarA4 = a(b.a.a(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    if (fVarA4 == null) {
                        parcel2.writeInt(0);
                        return true;
                    }
                    parcel2.writeInt(1);
                    fVarA4.writeToParcel(parcel2, 1);
                    return true;
                case 6:
                    parcel.enforceInterface("com.huawei.hms.kit.awareness.AwarenessBinder");
                    f fVarB = b(b.a.a(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    if (fVarB == null) {
                        parcel2.writeInt(0);
                        return true;
                    }
                    parcel2.writeInt(1);
                    fVarB.writeToParcel(parcel2, 1);
                    return true;
                case 7:
                    parcel.enforceInterface("com.huawei.hms.kit.awareness.AwarenessBinder");
                    f fVarC = c(b.a.a(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    if (fVarC == null) {
                        parcel2.writeInt(0);
                        return true;
                    }
                    parcel2.writeInt(1);
                    fVarC.writeToParcel(parcel2, 1);
                    return true;
                case 8:
                    parcel.enforceInterface("com.huawei.hms.kit.awareness.AwarenessBinder");
                    f fVarD = d(b.a.a(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    if (fVarD == null) {
                        parcel2.writeInt(0);
                        return true;
                    }
                    parcel2.writeInt(1);
                    fVarD.writeToParcel(parcel2, 1);
                    return true;
                case 9:
                    parcel.enforceInterface("com.huawei.hms.kit.awareness.AwarenessBinder");
                    f fVarE = e(b.a.a(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    if (fVarE == null) {
                        parcel2.writeInt(0);
                        return true;
                    }
                    parcel2.writeInt(1);
                    fVarE.writeToParcel(parcel2, 1);
                    return true;
                case 10:
                    parcel.enforceInterface("com.huawei.hms.kit.awareness.AwarenessBinder");
                    f fVarF = f(b.a.a(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    if (fVarF == null) {
                        parcel2.writeInt(0);
                        return true;
                    }
                    parcel2.writeInt(1);
                    fVarF.writeToParcel(parcel2, 1);
                    return true;
                case 11:
                    parcel.enforceInterface("com.huawei.hms.kit.awareness.AwarenessBinder");
                    f fVarA5 = a(parcel.readInt() != 0 ? i.CREATOR.createFromParcel(parcel) : null, b.a.a(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    if (fVarA5 == null) {
                        parcel2.writeInt(0);
                        return true;
                    }
                    parcel2.writeInt(1);
                    fVarA5.writeToParcel(parcel2, 1);
                    return true;
                case 12:
                    parcel.enforceInterface("com.huawei.hms.kit.awareness.AwarenessBinder");
                    f fVarA6 = a(parcel.readInt() != 0 ? m.CREATOR.createFromParcel(parcel) : null, b.a.a(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    if (fVarA6 == null) {
                        parcel2.writeInt(0);
                        return true;
                    }
                    parcel2.writeInt(1);
                    fVarA6.writeToParcel(parcel2, 1);
                    return true;
                case 13:
                    parcel.enforceInterface("com.huawei.hms.kit.awareness.AwarenessBinder");
                    f fVarG = g(b.a.a(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    if (fVarG == null) {
                        parcel2.writeInt(0);
                        return true;
                    }
                    parcel2.writeInt(1);
                    fVarG.writeToParcel(parcel2, 1);
                    return true;
                case 14:
                    parcel.enforceInterface("com.huawei.hms.kit.awareness.AwarenessBinder");
                    f fVarH = h(b.a.a(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    if (fVarH == null) {
                        parcel2.writeInt(0);
                        return true;
                    }
                    parcel2.writeInt(1);
                    fVarH.writeToParcel(parcel2, 1);
                    return true;
                case 15:
                    parcel.enforceInterface("com.huawei.hms.kit.awareness.AwarenessBinder");
                    f fVarB2 = b(parcel.readInt() != 0 ? BarrierUpdateRequest.CREATOR.createFromParcel(parcel) : null, b.a.a(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    if (fVarB2 == null) {
                        parcel2.writeInt(0);
                        return true;
                    }
                    parcel2.writeInt(1);
                    fVarB2.writeToParcel(parcel2, 1);
                    return true;
                case 16:
                    parcel.enforceInterface("com.huawei.hms.kit.awareness.AwarenessBinder");
                    f fVarI = i(b.a.a(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    if (fVarI == null) {
                        parcel2.writeInt(0);
                        return true;
                    }
                    parcel2.writeInt(1);
                    fVarI.writeToParcel(parcel2, 1);
                    return true;
                case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                    parcel.enforceInterface("com.huawei.hms.kit.awareness.AwarenessBinder");
                    f fVarJ = j(b.a.a(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    if (fVarJ == null) {
                        parcel2.writeInt(0);
                        return true;
                    }
                    parcel2.writeInt(1);
                    fVarJ.writeToParcel(parcel2, 1);
                    return true;
                case 18:
                    parcel.enforceInterface("com.huawei.hms.kit.awareness.AwarenessBinder");
                    f fVarA7 = a(parcel.readInt() != 0 ? p.CREATOR.createFromParcel(parcel) : null, b.a.a(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    if (fVarA7 == null) {
                        parcel2.writeInt(0);
                        return true;
                    }
                    parcel2.writeInt(1);
                    fVarA7.writeToParcel(parcel2, 1);
                    return true;
                case 19:
                    parcel.enforceInterface("com.huawei.hms.kit.awareness.AwarenessBinder");
                    f fVarK = k(b.a.a(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    if (fVarK == null) {
                        parcel2.writeInt(0);
                        return true;
                    }
                    parcel2.writeInt(1);
                    fVarK.writeToParcel(parcel2, 1);
                    return true;
                case 20:
                    parcel.enforceInterface("com.huawei.hms.kit.awareness.AwarenessBinder");
                    f fVarA8 = a(parcel.readInt() != 0 ? DonateRequest.CREATOR.createFromParcel(parcel) : null);
                    parcel2.writeNoException();
                    if (fVarA8 == null) {
                        parcel2.writeInt(0);
                        return true;
                    }
                    parcel2.writeInt(1);
                    fVarA8.writeToParcel(parcel2, 1);
                    return true;
                default:
                    return super.onTransact(i, parcel, parcel2, i2);
            }
        }
    }

    public static class b implements a {
        @Override // com.huawei.hms.kit.awareness.a
        public f a(k kVar, com.huawei.hms.kit.awareness.b bVar) {
            return null;
        }

        @Override // com.huawei.hms.kit.awareness.a
        public f a(m mVar, com.huawei.hms.kit.awareness.b bVar) {
            return null;
        }

        @Override // com.huawei.hms.kit.awareness.a
        public f a(p pVar, com.huawei.hms.kit.awareness.b bVar) {
            return null;
        }

        @Override // com.huawei.hms.kit.awareness.a
        public f a(com.huawei.hms.kit.awareness.b.c cVar, com.huawei.hms.kit.awareness.b bVar) {
            return null;
        }

        @Override // com.huawei.hms.kit.awareness.a
        public f a(i iVar, com.huawei.hms.kit.awareness.b bVar) {
            return null;
        }

        @Override // com.huawei.hms.kit.awareness.a
        public f a(com.huawei.hms.kit.awareness.b bVar) {
            return null;
        }

        @Override // com.huawei.hms.kit.awareness.a
        public f a(BarrierUpdateRequest barrierUpdateRequest, com.huawei.hms.kit.awareness.b bVar) {
            return null;
        }

        @Override // com.huawei.hms.kit.awareness.a
        public f a(DonateRequest donateRequest) {
            return null;
        }

        @Override // com.huawei.hms.kit.awareness.a
        public com.huawei.hms.kit.awareness.barrier.internal.b a(BarrierQueryRequest barrierQueryRequest) {
            return null;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.huawei.hms.kit.awareness.a
        public f b(com.huawei.hms.kit.awareness.b bVar) {
            return null;
        }

        @Override // com.huawei.hms.kit.awareness.a
        public f b(BarrierUpdateRequest barrierUpdateRequest, com.huawei.hms.kit.awareness.b bVar) {
            return null;
        }

        @Override // com.huawei.hms.kit.awareness.a
        public f c(com.huawei.hms.kit.awareness.b bVar) {
            return null;
        }

        @Override // com.huawei.hms.kit.awareness.a
        public f d(com.huawei.hms.kit.awareness.b bVar) {
            return null;
        }

        @Override // com.huawei.hms.kit.awareness.a
        public f e(com.huawei.hms.kit.awareness.b bVar) {
            return null;
        }

        @Override // com.huawei.hms.kit.awareness.a
        public f f(com.huawei.hms.kit.awareness.b bVar) {
            return null;
        }

        @Override // com.huawei.hms.kit.awareness.a
        public f g(com.huawei.hms.kit.awareness.b bVar) {
            return null;
        }

        @Override // com.huawei.hms.kit.awareness.a
        public f h(com.huawei.hms.kit.awareness.b bVar) {
            return null;
        }

        @Override // com.huawei.hms.kit.awareness.a
        public f i(com.huawei.hms.kit.awareness.b bVar) {
            return null;
        }

        @Override // com.huawei.hms.kit.awareness.a
        public f j(com.huawei.hms.kit.awareness.b bVar) {
            return null;
        }

        @Override // com.huawei.hms.kit.awareness.a
        public f k(com.huawei.hms.kit.awareness.b bVar) {
            return null;
        }
    }

    f a(k kVar, com.huawei.hms.kit.awareness.b bVar);

    f a(m mVar, com.huawei.hms.kit.awareness.b bVar);

    f a(p pVar, com.huawei.hms.kit.awareness.b bVar);

    f a(com.huawei.hms.kit.awareness.b.c cVar, com.huawei.hms.kit.awareness.b bVar);

    f a(i iVar, com.huawei.hms.kit.awareness.b bVar);

    f a(com.huawei.hms.kit.awareness.b bVar);

    f a(BarrierUpdateRequest barrierUpdateRequest, com.huawei.hms.kit.awareness.b bVar);

    f a(DonateRequest donateRequest);

    com.huawei.hms.kit.awareness.barrier.internal.b a(BarrierQueryRequest barrierQueryRequest);

    f b(com.huawei.hms.kit.awareness.b bVar);

    f b(BarrierUpdateRequest barrierUpdateRequest, com.huawei.hms.kit.awareness.b bVar);

    f c(com.huawei.hms.kit.awareness.b bVar);

    f d(com.huawei.hms.kit.awareness.b bVar);

    f e(com.huawei.hms.kit.awareness.b bVar);

    f f(com.huawei.hms.kit.awareness.b bVar);

    f g(com.huawei.hms.kit.awareness.b bVar);

    f h(com.huawei.hms.kit.awareness.b bVar);

    f i(com.huawei.hms.kit.awareness.b bVar);

    f j(com.huawei.hms.kit.awareness.b bVar);

    f k(com.huawei.hms.kit.awareness.b bVar);
}
