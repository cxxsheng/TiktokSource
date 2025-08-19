package com.bytedance.bdp.bdpbase.ipc;

import X.InterfaceC2269841Dm7;
import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpTrace;
import com.bytedance.bdp.appbase.base.bdptask.TracePoint;
import com.bytedance.bdp.bdpbase.ipc.CallbackRequest;
import com.bytedance.bdp.bdpbase.ipc.Response;
import com.bytedance.bdp.bdpbase.util.ClassLoaderUtil;
import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.Constants;
import java.lang.reflect.Array;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.Callable;

/* loaded from: classes46.dex */
public interface ITransfer extends IInterface {

    public static abstract class Stub extends Binder implements ITransfer {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        public static class Proxy implements ITransfer {
            public IBinder mRemote;

            public String getInterfaceDescriptor() {
                return "com.bytedance.bdp.bdpbase.ipc.ITransfer";
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // com.bytedance.bdp.bdpbase.ipc.ITransfer
            public void register(InterfaceC2269841Dm7 interfaceC2269841Dm7) {
                IBinder iBinderAsBinder;
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.bytedance.bdp.bdpbase.ipc.ITransfer");
                    if (interfaceC2269841Dm7 == null) {
                        iBinderAsBinder = null;
                    } else {
                        iBinderAsBinder = interfaceC2269841Dm7.asBinder();
                    }
                    parcelObtain.writeStrongBinder(iBinderAsBinder);
                    this.mRemote.transact(2, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.bytedance.bdp.bdpbase.ipc.ITransfer
            public void unRegister(InterfaceC2269841Dm7 interfaceC2269841Dm7) {
                IBinder iBinderAsBinder;
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.bytedance.bdp.bdpbase.ipc.ITransfer");
                    if (interfaceC2269841Dm7 == null) {
                        iBinderAsBinder = null;
                    } else {
                        iBinderAsBinder = interfaceC2269841Dm7.asBinder();
                    }
                    parcelObtain.writeStrongBinder(iBinderAsBinder);
                    this.mRemote.transact(3, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            /* JADX WARN: Removed duplicated region for block: B:19:0x0079 A[Catch: all -> 0x0136, TryCatch #0 {all -> 0x0136, blocks: (B:3:0x0008, B:5:0x0011, B:7:0x0022, B:10:0x0029, B:17:0x0052, B:20:0x007d, B:22:0x0091, B:24:0x0097, B:27:0x00a3, B:29:0x00ac, B:32:0x00d5, B:34:0x00e7, B:35:0x00fe, B:37:0x0104, B:39:0x0110, B:42:0x011b, B:43:0x0124, B:45:0x0128, B:16:0x0037, B:19:0x0079, B:6:0x001f), top: B:51:0x0008 }] */
            @Override // com.bytedance.bdp.bdpbase.ipc.ITransfer
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public com.bytedance.bdp.bdpbase.ipc.Response<java.lang.Object> execute(com.bytedance.bdp.bdpbase.ipc.Request r14) {
                /*
                    Method dump skipped, instructions count: 318
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.bytedance.bdp.bdpbase.ipc.ITransfer.Stub.Proxy.execute(com.bytedance.bdp.bdpbase.ipc.Request):com.bytedance.bdp.bdpbase.ipc.Response");
            }
        }

        public Stub() {
            attachInterface(this, "com.bytedance.bdp.bdpbase.ipc.ITransfer");
        }

        public static ITransfer asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.bytedance.bdp.bdpbase.ipc.ITransfer");
            if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof ITransfer)) {
                return (ITransfer) iInterfaceQueryLocalInterface;
            }
            return new Proxy(iBinder);
        }

        @Override // android.os.Binder
        public boolean onTransact(final int i, final Parcel parcel, final Parcel parcel2, final int i2) {
            return ((Boolean) BdpPool.directRun("", new Callable<Boolean>() { // from class: com.bytedance.bdp.bdpbase.ipc.ITransfer.Stub.1
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // java.util.concurrent.Callable
                public Boolean call() {
                    return Boolean.valueOf(Stub.this.doTransact(i, parcel, parcel2, i2));
                }
            })).booleanValue();
        }

        public boolean doTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            Request requestCreateFromParcel;
            long requestId;
            String strRelease;
            Parcelable[] parcelableArr;
            LinkedList<TracePoint> linkedListCopyTraceList = null;
            InterfaceC2269841Dm7 interfaceC2269841Dm7 = null;
            InterfaceC2269841Dm7 interfaceC2269841Dm72 = null;
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 1598968902) {
                            return super.onTransact(i, parcel, parcel2, i2);
                        }
                        parcel2.writeString("com.bytedance.bdp.bdpbase.ipc.ITransfer");
                        return true;
                    }
                    parcel.enforceInterface("com.bytedance.bdp.bdpbase.ipc.ITransfer");
                    final IBinder strongBinder = parcel.readStrongBinder();
                    if (strongBinder != null) {
                        IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.bytedance.bdp.bdpbase.ipc.ICallback");
                        if (iInterfaceQueryLocalInterface instanceof InterfaceC2269841Dm7) {
                            interfaceC2269841Dm7 = (InterfaceC2269841Dm7) iInterfaceQueryLocalInterface;
                        } else {
                            interfaceC2269841Dm7 = new InterfaceC2269841Dm7(strongBinder) { // from class: X.1Dm6
                                public final IBinder a;

                                @Override // android.os.IInterface
                                public final IBinder asBinder() {
                                    return this.a;
                                }

                                {
                                    this.a = strongBinder;
                                }

                                @Override // X.InterfaceC2269841Dm7
                                public final void LJJLL(List<Long> list) {
                                    Parcel parcelObtain = Parcel.obtain();
                                    Parcel parcelObtain2 = Parcel.obtain();
                                    try {
                                        parcelObtain.writeInterfaceToken("com.bytedance.bdp.bdpbase.ipc.ICallback");
                                        parcelObtain.writeList(list);
                                        this.a.transact(4, parcelObtain, parcelObtain2, 0);
                                        parcelObtain2.readException();
                                    } finally {
                                        parcelObtain2.recycle();
                                        parcelObtain.recycle();
                                    }
                                }

                                @Override // X.InterfaceC2269841Dm7
                                public final Response LJJI(CallbackRequest callbackRequest) {
                                    Response<Object> responseCreateFromParcel;
                                    long j;
                                    Parcel parcelObtain = Parcel.obtain();
                                    Parcel parcelObtain2 = Parcel.obtain();
                                    try {
                                        parcelObtain.writeInterfaceToken("com.bytedance.bdp.bdpbase.ipc.ICallback");
                                        if (callbackRequest != null) {
                                            parcelObtain.writeInt(1);
                                            parcelObtain.writeLong(System.nanoTime());
                                            callbackRequest.writeToParcel(parcelObtain, 0);
                                        } else {
                                            parcelObtain.writeInt(0);
                                        }
                                        if (parcelObtain.dataSize() > 870400) {
                                            StringBuilder sb = StringBuilderCache.get();
                                            sb.append("Request data too large! size is: ");
                                            sb.append(parcelObtain.dataSize());
                                            sb.append(", callback request id: ");
                                            if (callbackRequest == null) {
                                                j = 0;
                                            } else {
                                                j = callbackRequest.d;
                                            }
                                            sb.append(j);
                                            throw new RemoteException(StringBuilderCache.release(sb));
                                        }
                                        this.a.transact(1, parcelObtain, parcelObtain2, 0);
                                        long j2 = parcelObtain2.readLong();
                                        parcelObtain2.readException();
                                        if (parcelObtain2.readInt() != 0) {
                                            long j3 = parcelObtain2.readLong();
                                            responseCreateFromParcel = Response.CREATOR.createFromParcel(parcelObtain2);
                                            responseCreateFromParcel.setTransactResponseCost(System.nanoTime() - j3);
                                            responseCreateFromParcel.setTransactRequestCost(j2);
                                        } else {
                                            responseCreateFromParcel = null;
                                        }
                                        return responseCreateFromParcel;
                                    } finally {
                                        parcelObtain2.recycle();
                                        parcelObtain.recycle();
                                    }
                                }
                            };
                        }
                    }
                    unRegister(interfaceC2269841Dm7);
                    parcel2.writeNoException();
                    return true;
                }
                parcel.enforceInterface("com.bytedance.bdp.bdpbase.ipc.ITransfer");
                final IBinder strongBinder2 = parcel.readStrongBinder();
                if (strongBinder2 != null) {
                    IInterface iInterfaceQueryLocalInterface2 = strongBinder2.queryLocalInterface("com.bytedance.bdp.bdpbase.ipc.ICallback");
                    if (iInterfaceQueryLocalInterface2 instanceof InterfaceC2269841Dm7) {
                        interfaceC2269841Dm72 = (InterfaceC2269841Dm7) iInterfaceQueryLocalInterface2;
                    } else {
                        interfaceC2269841Dm72 = new InterfaceC2269841Dm7(strongBinder2) { // from class: X.1Dm6
                            public final IBinder a;

                            @Override // android.os.IInterface
                            public final IBinder asBinder() {
                                return this.a;
                            }

                            {
                                this.a = strongBinder2;
                            }

                            @Override // X.InterfaceC2269841Dm7
                            public final void LJJLL(List<Long> list) {
                                Parcel parcelObtain = Parcel.obtain();
                                Parcel parcelObtain2 = Parcel.obtain();
                                try {
                                    parcelObtain.writeInterfaceToken("com.bytedance.bdp.bdpbase.ipc.ICallback");
                                    parcelObtain.writeList(list);
                                    this.a.transact(4, parcelObtain, parcelObtain2, 0);
                                    parcelObtain2.readException();
                                } finally {
                                    parcelObtain2.recycle();
                                    parcelObtain.recycle();
                                }
                            }

                            @Override // X.InterfaceC2269841Dm7
                            public final Response LJJI(CallbackRequest callbackRequest) {
                                Response<Object> responseCreateFromParcel;
                                long j;
                                Parcel parcelObtain = Parcel.obtain();
                                Parcel parcelObtain2 = Parcel.obtain();
                                try {
                                    parcelObtain.writeInterfaceToken("com.bytedance.bdp.bdpbase.ipc.ICallback");
                                    if (callbackRequest != null) {
                                        parcelObtain.writeInt(1);
                                        parcelObtain.writeLong(System.nanoTime());
                                        callbackRequest.writeToParcel(parcelObtain, 0);
                                    } else {
                                        parcelObtain.writeInt(0);
                                    }
                                    if (parcelObtain.dataSize() > 870400) {
                                        StringBuilder sb = StringBuilderCache.get();
                                        sb.append("Request data too large! size is: ");
                                        sb.append(parcelObtain.dataSize());
                                        sb.append(", callback request id: ");
                                        if (callbackRequest == null) {
                                            j = 0;
                                        } else {
                                            j = callbackRequest.d;
                                        }
                                        sb.append(j);
                                        throw new RemoteException(StringBuilderCache.release(sb));
                                    }
                                    this.a.transact(1, parcelObtain, parcelObtain2, 0);
                                    long j2 = parcelObtain2.readLong();
                                    parcelObtain2.readException();
                                    if (parcelObtain2.readInt() != 0) {
                                        long j3 = parcelObtain2.readLong();
                                        responseCreateFromParcel = Response.CREATOR.createFromParcel(parcelObtain2);
                                        responseCreateFromParcel.setTransactResponseCost(System.nanoTime() - j3);
                                        responseCreateFromParcel.setTransactRequestCost(j2);
                                    } else {
                                        responseCreateFromParcel = null;
                                    }
                                    return responseCreateFromParcel;
                                } finally {
                                    parcelObtain2.recycle();
                                    parcelObtain.recycle();
                                }
                            }
                        };
                    }
                }
                register(interfaceC2269841Dm72);
                parcel2.writeNoException();
                return true;
            }
            parcel.enforceInterface("com.bytedance.bdp.bdpbase.ipc.ITransfer");
            if (parcel.readInt() != 0) {
                long j = parcel.readLong();
                requestCreateFromParcel = Request.CREATOR.createFromParcel(parcel);
                parcel2.writeLong(System.nanoTime() - j);
            } else {
                requestCreateFromParcel = null;
            }
            LinkedList linkedList = new LinkedList();
            if (parcel.readInt() != 0) {
                ClassLoader applicationClassLoader = ClassLoaderUtil.getApplicationClassLoader();
                int i3 = parcel.readInt();
                if (i3 < 0) {
                    parcelableArr = null;
                } else {
                    parcelableArr = (Parcelable[]) Array.newInstance((Class<?>) TracePoint.class, i3);
                    for (int i4 = 0; i4 < i3; i4++) {
                        parcelableArr[i4] = parcel.readParcelable(applicationClassLoader);
                    }
                }
                TracePoint[] tracePointArr = (TracePoint[]) parcelableArr;
                if (tracePointArr != null) {
                    for (TracePoint tracePoint : tracePointArr) {
                        linkedList.addLast(tracePoint);
                    }
                }
            }
            boolean z = BdpTrace.ENABLE;
            if (z) {
                BdpTrace.insertTraceListLast(linkedList);
                if (requestCreateFromParcel != null) {
                    requestId = requestCreateFromParcel.getRequestId();
                } else {
                    requestId = 0;
                }
                String eventKey = "";
                if (requestCreateFromParcel == null) {
                    strRelease = "";
                } else {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(requestCreateFromParcel.getTargetClass());
                    sb.append(Constants.COLON_SEPARATOR);
                    sb.append(requestCreateFromParcel.getMethodName());
                    strRelease = StringBuilderCache.release(sb);
                }
                if (linkedList.size() > 0) {
                    TracePoint tracePoint2 = (TracePoint) linkedList.getFirst();
                    if (tracePoint2.event == 3) {
                        eventKey = tracePoint2.getEventKey();
                    }
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("IPC Server target=");
                sb2.append(strRelease);
                sb2.append(",reqId=");
                sb2.append(requestId);
                BdpTrace.appendTrace(new TracePoint(StringBuilderCache.release(sb2), eventKey, 1));
            }
            Response<Object> responseExecute = execute(requestCreateFromParcel);
            if (z) {
                linkedListCopyTraceList = BdpTrace.copyTraceList();
                while (!linkedList.isEmpty() && linkedListCopyTraceList != null && !linkedListCopyTraceList.isEmpty()) {
                    linkedListCopyTraceList.removeLastOccurrence(linkedList.removeLast());
                }
            }
            if ((i2 & 1) != 0) {
                return true;
            }
            parcel2.writeNoException();
            if (responseExecute != null) {
                parcel2.writeInt(1);
                parcel2.writeLong(System.nanoTime());
                responseExecute.writeToParcel(parcel2, 1);
            } else {
                parcel2.writeInt(0);
            }
            if (linkedListCopyTraceList != null) {
                parcel2.writeInt(1);
                parcel2.writeParcelableArray((TracePoint[]) linkedListCopyTraceList.toArray(new TracePoint[linkedListCopyTraceList.size()]), 1);
                return true;
            }
            parcel2.writeInt(0);
            return true;
        }
    }

    Response<Object> execute(Request request);

    void register(InterfaceC2269841Dm7 interfaceC2269841Dm7);

    void unRegister(InterfaceC2269841Dm7 interfaceC2269841Dm7);
}
