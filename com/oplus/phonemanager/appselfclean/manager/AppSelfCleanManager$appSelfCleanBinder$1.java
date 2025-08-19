package com.oplus.phonemanager.appselfclean.manager;

import android.os.Binder;
import android.os.Build;
import android.os.Parcel;
import com.bytedance.common.profilesdk.ProfileManager;
import com.oplus.phonemanager.appselfclean.VerifyUtilKt;
import com.oplus.phonemanager.appselfclean.aidl.IAppSelfClean;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class AppSelfCleanManager$appSelfCleanBinder$1 extends IAppSelfClean.Stub {
    public final /* synthetic */ AppSelfCleanManager a;

    public AppSelfCleanManager$appSelfCleanBinder$1(AppSelfCleanManager appSelfCleanManager) {
        this.a = appSelfCleanManager;
    }

    @Override // com.oplus.phonemanager.appselfclean.aidl.IAppSelfClean.Stub, android.os.Binder
    public final boolean onTransact(int i, Parcel data, Parcel parcel, int i2) {
        String nameForUid;
        Intrinsics.checkNotNullParameter(data, "data");
        if (!this.a.LIZJ()) {
            return false;
        }
        if (i != 1598968902) {
            AppSelfCleanManager appSelfCleanManager = this.a;
            appSelfCleanManager.getClass();
            try {
                nameForUid = appSelfCleanManager.LIZ.getPackageManager().getNameForUid(Binder.getCallingUid());
            } catch (Throwable unused) {
            }
            if (nameForUid != null && nameForUid.length() != 0) {
                if (Build.VERSION.SDK_INT < 28) {
                    appSelfCleanManager.LIZLLL(ProfileManager.VERSION);
                    return false;
                }
                if (!VerifyUtilKt.LIZIZ(appSelfCleanManager.LIZ, nameForUid)) {
                    appSelfCleanManager.LIZLLL("3");
                    return false;
                }
            } else {
                appSelfCleanManager.LIZLLL("2");
                return false;
            }
        }
        return super.onTransact(i, data, parcel, i2);
    }
}
