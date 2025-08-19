package com.hihonor.mcs.system.diagnosis.core;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.hihonor.mcs.system.diagnosis.core.ICallbackPayload;
import com.hihonor.mcs.system.diagnosis.core.IPressureCallbackPayload;
import com.hihonor.mcs.system.diagnosis.core.resource.IPowerUsageCallback;
import java.util.List;

/* loaded from: classes36.dex */
public interface IDiagKitInterface extends IInterface {

    public static class Default implements IDiagKitInterface {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.hihonor.mcs.system.diagnosis.core.IDiagKitInterface
        public String getServiceVersion() {
            return null;
        }

        @Override // com.hihonor.mcs.system.diagnosis.core.IDiagKitInterface
        public void pushAarVersionToService(String str) {
        }

        @Override // com.hihonor.mcs.system.diagnosis.core.IDiagKitInterface
        public void queryPowerUsage(long j, long j2, IPowerUsageCallback iPowerUsageCallback) {
        }

        @Override // com.hihonor.mcs.system.diagnosis.core.IDiagKitInterface
        public void registerPerformancePayload(List<String> list, ICallbackPayload iCallbackPayload) {
        }

        @Override // com.hihonor.mcs.system.diagnosis.core.IDiagKitInterface
        public void registerPowerThermalPayload(List<String> list, ICallbackPayload iCallbackPayload) {
        }

        @Override // com.hihonor.mcs.system.diagnosis.core.IDiagKitInterface
        public void registerPressurePayload(List<String> list, IPressureCallbackPayload iPressureCallbackPayload) {
        }

        @Override // com.hihonor.mcs.system.diagnosis.core.IDiagKitInterface
        public void registerStabilityPayload(List<String> list, ICallbackPayload iCallbackPayload) {
        }

        @Override // com.hihonor.mcs.system.diagnosis.core.IDiagKitInterface
        public void unregisterPerformancePayload(ICallbackPayload iCallbackPayload) {
        }

        @Override // com.hihonor.mcs.system.diagnosis.core.IDiagKitInterface
        public void unregisterPowerThermalPayload(ICallbackPayload iCallbackPayload) {
        }

        @Override // com.hihonor.mcs.system.diagnosis.core.IDiagKitInterface
        public void unregisterPressurePayload(IPressureCallbackPayload iPressureCallbackPayload) {
        }

        @Override // com.hihonor.mcs.system.diagnosis.core.IDiagKitInterface
        public void unregisterStabilityPayload(ICallbackPayload iCallbackPayload) {
        }
    }

    public static abstract class Stub extends Binder implements IDiagKitInterface {

        public static class Proxy implements IDiagKitInterface {
            public static IDiagKitInterface sDefaultImpl;
            public IBinder mRemote;

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return "com.hihonor.mcs.system.diagnosis.core.IDiagKitInterface";
            }

            @Override // com.hihonor.mcs.system.diagnosis.core.IDiagKitInterface
            public String getServiceVersion() {
                String string;
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.hihonor.mcs.system.diagnosis.core.IDiagKitInterface");
                    if (this.mRemote.transact(9, parcelObtain, parcelObtain2, 0) || Stub.getDefaultImpl() == null) {
                        parcelObtain2.readException();
                        string = parcelObtain2.readString();
                    } else {
                        string = Stub.getDefaultImpl().getServiceVersion();
                    }
                    return string;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.hihonor.mcs.system.diagnosis.core.IDiagKitInterface
            public void pushAarVersionToService(String str) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.hihonor.mcs.system.diagnosis.core.IDiagKitInterface");
                    parcelObtain.writeString(str);
                    if (this.mRemote.transact(10, parcelObtain, parcelObtain2, 0) || Stub.getDefaultImpl() == null) {
                        parcelObtain2.readException();
                    } else {
                        Stub.getDefaultImpl().pushAarVersionToService(str);
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.hihonor.mcs.system.diagnosis.core.IDiagKitInterface
            public void queryPowerUsage(long j, long j2, IPowerUsageCallback iPowerUsageCallback) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.hihonor.mcs.system.diagnosis.core.IDiagKitInterface");
                    parcelObtain.writeLong(j);
                    parcelObtain.writeLong(j2);
                    parcelObtain.writeStrongBinder(iPowerUsageCallback != null ? iPowerUsageCallback.asBinder() : null);
                    if (this.mRemote.transact(11, parcelObtain, parcelObtain2, 0) || Stub.getDefaultImpl() == null) {
                        parcelObtain2.readException();
                    } else {
                        Stub.getDefaultImpl().queryPowerUsage(j, j2, iPowerUsageCallback);
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.hihonor.mcs.system.diagnosis.core.IDiagKitInterface
            public void registerPerformancePayload(List<String> list, ICallbackPayload iCallbackPayload) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.hihonor.mcs.system.diagnosis.core.IDiagKitInterface");
                    parcelObtain.writeStringList(list);
                    parcelObtain.writeStrongBinder(iCallbackPayload != null ? iCallbackPayload.asBinder() : null);
                    if (this.mRemote.transact(3, parcelObtain, parcelObtain2, 0) || Stub.getDefaultImpl() == null) {
                        parcelObtain2.readException();
                    } else {
                        Stub.getDefaultImpl().registerPerformancePayload(list, iCallbackPayload);
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.hihonor.mcs.system.diagnosis.core.IDiagKitInterface
            public void registerPowerThermalPayload(List<String> list, ICallbackPayload iCallbackPayload) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.hihonor.mcs.system.diagnosis.core.IDiagKitInterface");
                    parcelObtain.writeStringList(list);
                    parcelObtain.writeStrongBinder(iCallbackPayload != null ? iCallbackPayload.asBinder() : null);
                    if (this.mRemote.transact(5, parcelObtain, parcelObtain2, 0) || Stub.getDefaultImpl() == null) {
                        parcelObtain2.readException();
                    } else {
                        Stub.getDefaultImpl().registerPowerThermalPayload(list, iCallbackPayload);
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.hihonor.mcs.system.diagnosis.core.IDiagKitInterface
            public void registerPressurePayload(List<String> list, IPressureCallbackPayload iPressureCallbackPayload) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.hihonor.mcs.system.diagnosis.core.IDiagKitInterface");
                    parcelObtain.writeStringList(list);
                    parcelObtain.writeStrongBinder(iPressureCallbackPayload != null ? iPressureCallbackPayload.asBinder() : null);
                    if (this.mRemote.transact(7, parcelObtain, parcelObtain2, 0) || Stub.getDefaultImpl() == null) {
                        parcelObtain2.readException();
                    } else {
                        Stub.getDefaultImpl().registerPressurePayload(list, iPressureCallbackPayload);
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.hihonor.mcs.system.diagnosis.core.IDiagKitInterface
            public void registerStabilityPayload(List<String> list, ICallbackPayload iCallbackPayload) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.hihonor.mcs.system.diagnosis.core.IDiagKitInterface");
                    parcelObtain.writeStringList(list);
                    parcelObtain.writeStrongBinder(iCallbackPayload != null ? iCallbackPayload.asBinder() : null);
                    if (this.mRemote.transact(1, parcelObtain, parcelObtain2, 0) || Stub.getDefaultImpl() == null) {
                        parcelObtain2.readException();
                    } else {
                        Stub.getDefaultImpl().registerStabilityPayload(list, iCallbackPayload);
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.hihonor.mcs.system.diagnosis.core.IDiagKitInterface
            public void unregisterPerformancePayload(ICallbackPayload iCallbackPayload) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.hihonor.mcs.system.diagnosis.core.IDiagKitInterface");
                    parcelObtain.writeStrongBinder(iCallbackPayload != null ? iCallbackPayload.asBinder() : null);
                    if (this.mRemote.transact(4, parcelObtain, parcelObtain2, 0) || Stub.getDefaultImpl() == null) {
                        parcelObtain2.readException();
                    } else {
                        Stub.getDefaultImpl().unregisterPerformancePayload(iCallbackPayload);
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.hihonor.mcs.system.diagnosis.core.IDiagKitInterface
            public void unregisterPowerThermalPayload(ICallbackPayload iCallbackPayload) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.hihonor.mcs.system.diagnosis.core.IDiagKitInterface");
                    parcelObtain.writeStrongBinder(iCallbackPayload != null ? iCallbackPayload.asBinder() : null);
                    if (this.mRemote.transact(6, parcelObtain, parcelObtain2, 0) || Stub.getDefaultImpl() == null) {
                        parcelObtain2.readException();
                    } else {
                        Stub.getDefaultImpl().unregisterPowerThermalPayload(iCallbackPayload);
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.hihonor.mcs.system.diagnosis.core.IDiagKitInterface
            public void unregisterPressurePayload(IPressureCallbackPayload iPressureCallbackPayload) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.hihonor.mcs.system.diagnosis.core.IDiagKitInterface");
                    parcelObtain.writeStrongBinder(iPressureCallbackPayload != null ? iPressureCallbackPayload.asBinder() : null);
                    if (this.mRemote.transact(8, parcelObtain, parcelObtain2, 0) || Stub.getDefaultImpl() == null) {
                        parcelObtain2.readException();
                    } else {
                        Stub.getDefaultImpl().unregisterPressurePayload(iPressureCallbackPayload);
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.hihonor.mcs.system.diagnosis.core.IDiagKitInterface
            public void unregisterStabilityPayload(ICallbackPayload iCallbackPayload) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.hihonor.mcs.system.diagnosis.core.IDiagKitInterface");
                    parcelObtain.writeStrongBinder(iCallbackPayload != null ? iCallbackPayload.asBinder() : null);
                    if (this.mRemote.transact(2, parcelObtain, parcelObtain2, 0) || Stub.getDefaultImpl() == null) {
                        parcelObtain2.readException();
                    } else {
                        Stub.getDefaultImpl().unregisterStabilityPayload(iCallbackPayload);
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, "com.hihonor.mcs.system.diagnosis.core.IDiagKitInterface");
        }

        public static IDiagKitInterface asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.hihonor.mcs.system.diagnosis.core.IDiagKitInterface");
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof IDiagKitInterface)) ? new Proxy(iBinder) : (IDiagKitInterface) iInterfaceQueryLocalInterface;
        }

        public static IDiagKitInterface getDefaultImpl() {
            return Proxy.sDefaultImpl;
        }

        public static boolean setDefaultImpl(IDiagKitInterface iDiagKitInterface) {
            if (Proxy.sDefaultImpl != null) {
                throw new IllegalStateException("setDefaultImpl() called twice");
            }
            if (iDiagKitInterface == null) {
                return false;
            }
            Proxy.sDefaultImpl = iDiagKitInterface;
            return true;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            if (i == 1598968902) {
                parcel2.writeString("com.hihonor.mcs.system.diagnosis.core.IDiagKitInterface");
                return true;
            }
            switch (i) {
                case 1:
                    parcel.enforceInterface("com.hihonor.mcs.system.diagnosis.core.IDiagKitInterface");
                    registerStabilityPayload(parcel.createStringArrayList(), ICallbackPayload.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 2:
                    parcel.enforceInterface("com.hihonor.mcs.system.diagnosis.core.IDiagKitInterface");
                    unregisterStabilityPayload(ICallbackPayload.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 3:
                    parcel.enforceInterface("com.hihonor.mcs.system.diagnosis.core.IDiagKitInterface");
                    registerPerformancePayload(parcel.createStringArrayList(), ICallbackPayload.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 4:
                    parcel.enforceInterface("com.hihonor.mcs.system.diagnosis.core.IDiagKitInterface");
                    unregisterPerformancePayload(ICallbackPayload.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 5:
                    parcel.enforceInterface("com.hihonor.mcs.system.diagnosis.core.IDiagKitInterface");
                    registerPowerThermalPayload(parcel.createStringArrayList(), ICallbackPayload.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 6:
                    parcel.enforceInterface("com.hihonor.mcs.system.diagnosis.core.IDiagKitInterface");
                    unregisterPowerThermalPayload(ICallbackPayload.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 7:
                    parcel.enforceInterface("com.hihonor.mcs.system.diagnosis.core.IDiagKitInterface");
                    registerPressurePayload(parcel.createStringArrayList(), IPressureCallbackPayload.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 8:
                    parcel.enforceInterface("com.hihonor.mcs.system.diagnosis.core.IDiagKitInterface");
                    unregisterPressurePayload(IPressureCallbackPayload.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 9:
                    parcel.enforceInterface("com.hihonor.mcs.system.diagnosis.core.IDiagKitInterface");
                    String serviceVersion = getServiceVersion();
                    parcel2.writeNoException();
                    parcel2.writeString(serviceVersion);
                    return true;
                case 10:
                    parcel.enforceInterface("com.hihonor.mcs.system.diagnosis.core.IDiagKitInterface");
                    pushAarVersionToService(parcel.readString());
                    parcel2.writeNoException();
                    return true;
                case 11:
                    parcel.enforceInterface("com.hihonor.mcs.system.diagnosis.core.IDiagKitInterface");
                    queryPowerUsage(parcel.readLong(), parcel.readLong(), IPowerUsageCallback.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                default:
                    return super.onTransact(i, parcel, parcel2, i2);
            }
        }
    }

    String getServiceVersion();

    void pushAarVersionToService(String str);

    void queryPowerUsage(long j, long j2, IPowerUsageCallback iPowerUsageCallback);

    void registerPerformancePayload(List<String> list, ICallbackPayload iCallbackPayload);

    void registerPowerThermalPayload(List<String> list, ICallbackPayload iCallbackPayload);

    void registerPressurePayload(List<String> list, IPressureCallbackPayload iPressureCallbackPayload);

    void registerStabilityPayload(List<String> list, ICallbackPayload iCallbackPayload);

    void unregisterPerformancePayload(ICallbackPayload iCallbackPayload);

    void unregisterPowerThermalPayload(ICallbackPayload iCallbackPayload);

    void unregisterPressurePayload(IPressureCallbackPayload iPressureCallbackPayload);

    void unregisterStabilityPayload(ICallbackPayload iCallbackPayload);
}
