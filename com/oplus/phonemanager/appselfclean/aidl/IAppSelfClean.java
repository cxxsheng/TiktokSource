package com.oplus.phonemanager.appselfclean.aidl;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.GlobalProxyLancet;
import com.oplus.phonemanager.appselfclean.aidl.IAppSelfCleanCallback;
import com.oplus.phonemanager.appselfclean.manager.AppSelfCleanManager;
import com.oplus.phonemanager.appselfclean.manager.AppSelfCleanManager$appSelfCleanBinder$1;
import com.oplus.phonemanager.appselfclean.manager.AppSelfCleanManager$selfScanListener$1;
import com.oplus.phonemanager.appselfclean.manager.ServiceCallback;
import com.oplus.phonemanager.appselfclean.policy.SelfScanListener;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public interface IAppSelfClean extends IInterface {

    public static class Default implements IAppSelfClean {
        @Override // android.os.IInterface
        public final IBinder asBinder() {
            return null;
        }
    }

    public static abstract class Stub extends Binder implements IAppSelfClean {

        public static class Proxy implements IAppSelfClean {
            @Override // android.os.IInterface
            public final IBinder asBinder() {
                return null;
            }
        }

        @Override // android.os.IInterface
        public final IBinder asBinder() {
            return this;
        }

        public Stub() {
            attachInterface(this, "com.oplus.phonemanager.appselfclean.aidl.IAppSelfClean");
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            if (i != 1598968902) {
                IAppSelfCleanCallback callback = null;
                String str = null;
                switch (i) {
                    case 1:
                        parcel.enforceInterface("com.oplus.phonemanager.appselfclean.aidl.IAppSelfClean");
                        int i3 = parcel.readInt();
                        IBinder strongBinder = parcel.readStrongBinder();
                        if (strongBinder != null) {
                            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.oplus.phonemanager.appselfclean.aidl.IAppSelfCleanCallback");
                            if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof IAppSelfCleanCallback)) {
                                callback = (IAppSelfCleanCallback) iInterfaceQueryLocalInterface;
                            } else {
                                callback = new IAppSelfCleanCallback.Stub.Proxy(strongBinder);
                            }
                        }
                        Intrinsics.checkNotNullParameter(callback, "callback");
                        AppSelfCleanManager appSelfCleanManager = ((AppSelfCleanManager$appSelfCleanBinder$1) this).a;
                        appSelfCleanManager.LJ = callback;
                        AppSelfCleanManager$selfScanListener$1 appSelfCleanManager$selfScanListener$1 = appSelfCleanManager.LJI;
                        Class<?> clsLIZ = appSelfCleanManager.LIZ();
                        if (clsLIZ != null) {
                            try {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(clsLIZ.getMethod("scan", Integer.TYPE, SelfScanListener.class), appSelfCleanManager.LIZIZ(), new Object[]{Integer.valueOf(i3), appSelfCleanManager$selfScanListener$1});
                            } catch (Exception unused) {
                            }
                        }
                        parcel2.writeNoException();
                        return true;
                    case 2:
                        parcel.enforceInterface("com.oplus.phonemanager.appselfclean.aidl.IAppSelfClean");
                        int i4 = parcel.readInt();
                        AppSelfCleanManager appSelfCleanManager2 = ((AppSelfCleanManager$appSelfCleanBinder$1) this).a;
                        Class<?> clsLIZ2 = appSelfCleanManager2.LIZ();
                        if (clsLIZ2 != null) {
                            try {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(clsLIZ2.getMethod("cancelScan", Integer.TYPE), appSelfCleanManager2.LIZIZ(), new Object[]{Integer.valueOf(i4)});
                            } catch (Exception unused2) {
                            }
                        }
                        parcel2.writeNoException();
                        return true;
                    case 3:
                        parcel.enforceInterface("com.oplus.phonemanager.appselfclean.aidl.IAppSelfClean");
                        AppSelfCleanManager appSelfCleanManager3 = ((AppSelfCleanManager$appSelfCleanBinder$1) this).a;
                        Class<?> clsLIZ3 = appSelfCleanManager3.LIZ();
                        if (clsLIZ3 != null) {
                            try {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(clsLIZ3.getMethod("safeCleanUp", new Class[0]), appSelfCleanManager3.LIZIZ(), new Object[0]);
                            } catch (Exception unused3) {
                            }
                        }
                        parcel2.writeNoException();
                        return true;
                    case 4:
                        parcel.enforceInterface("com.oplus.phonemanager.appselfclean.aidl.IAppSelfClean");
                        AppSelfCleanManager appSelfCleanManager4 = ((AppSelfCleanManager$appSelfCleanBinder$1) this).a;
                        Class<?> clsLIZ4 = appSelfCleanManager4.LIZ();
                        if (clsLIZ4 != null) {
                            try {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(clsLIZ4.getMethod("cancelSafeCleanUp", new Class[0]), appSelfCleanManager4.LIZIZ(), new Object[0]);
                            } catch (Exception unused4) {
                            }
                        }
                        parcel2.writeNoException();
                        return true;
                    case 5:
                        parcel.enforceInterface("com.oplus.phonemanager.appselfclean.aidl.IAppSelfClean");
                        AppSelfCleanManager appSelfCleanManager5 = ((AppSelfCleanManager$appSelfCleanBinder$1) this).a;
                        Class<?> clsLIZ5 = appSelfCleanManager5.LIZ();
                        if (clsLIZ5 != null) {
                            try {
                                Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(clsLIZ5.getMethod("getAction", new Class[0]), appSelfCleanManager5.LIZIZ(), new Object[0]);
                                if (objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke instanceof String) {
                                    str = (String) objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke;
                                }
                            } catch (Exception unused5) {
                            }
                        } else {
                            str = "";
                        }
                        parcel2.writeNoException();
                        parcel2.writeString(str);
                        return true;
                    case 6:
                        parcel.enforceInterface("com.oplus.phonemanager.appselfclean.aidl.IAppSelfClean");
                        boolean zLIZJ = ((AppSelfCleanManager$appSelfCleanBinder$1) this).a.LIZJ();
                        parcel2.writeNoException();
                        parcel2.writeInt(zLIZJ ? 1 : 0);
                        return true;
                    case 7:
                        parcel.enforceInterface("com.oplus.phonemanager.appselfclean.aidl.IAppSelfClean");
                        ServiceCallback serviceCallback = ((AppSelfCleanManager$appSelfCleanBinder$1) this).a.LJFF;
                        if (serviceCallback != null) {
                            serviceCallback.onRelease();
                        }
                        parcel2.writeNoException();
                        return true;
                    default:
                        return super.onTransact(i, parcel, parcel2, i2);
                }
            }
            parcel2.writeString("com.oplus.phonemanager.appselfclean.aidl.IAppSelfClean");
            return true;
        }
    }
}
