package com.ss.android.downloadlib.am.m2;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.text.TextUtils;
import com.ss.android.download.api.runtime.IAdSDKSettingsProvider;
import com.ss.android.downloadlib.addownload.DownloadAdRuntimeProvider;
import com.ss.android.downloadlib.am.m2.ICallback;
import com.ss.android.socialbase.appdownloader.util.DecryptUtils;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public interface IAidlService extends IInterface {

    public static abstract class Stub extends Binder implements IAidlService {
        public static String DESCRIPTOR = "";

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        public static class Proxy implements IAidlService {
            public IBinder mRemote;

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public Proxy(IBinder iBinder) {
                JSONObject tTDownloaderAdSettings;
                String strOptString;
                if (TextUtils.isEmpty(Stub.DESCRIPTOR)) {
                    IAdSDKSettingsProvider iAdSDKSettingsProvider = (IAdSDKSettingsProvider) DownloadAdRuntimeProvider.getInnerService(IAdSDKSettingsProvider.class);
                    if (iAdSDKSettingsProvider != null) {
                        tTDownloaderAdSettings = iAdSDKSettingsProvider.getTTDownloaderAdSettings();
                    } else {
                        tTDownloaderAdSettings = null;
                    }
                    String strOptString2 = "";
                    if (tTDownloaderAdSettings == null) {
                        strOptString = "";
                    } else {
                        strOptString = tTDownloaderAdSettings.optString("s");
                        strOptString2 = tTDownloaderAdSettings.optString("r");
                    }
                    Stub.DESCRIPTOR = DecryptUtils.decrypt(strOptString2, strOptString);
                }
                this.mRemote = iBinder;
            }

            @Override // com.ss.android.downloadlib.am.m2.IAidlService
            public void doAction(AidlMsg aidlMsg, ICallback iCallback) {
                IBinder iBinderAsBinder;
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (aidlMsg != null) {
                        parcelObtain.writeInt(1);
                        aidlMsg.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    if (iCallback == null) {
                        iBinderAsBinder = null;
                    } else {
                        iBinderAsBinder = iCallback.asBinder();
                    }
                    parcelObtain.writeStrongBinder(iBinderAsBinder);
                    this.mRemote.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }

        public Stub() {
            JSONObject tTDownloaderAdSettings;
            if (TextUtils.isEmpty(DESCRIPTOR)) {
                IAdSDKSettingsProvider iAdSDKSettingsProvider = (IAdSDKSettingsProvider) DownloadAdRuntimeProvider.getInnerService(IAdSDKSettingsProvider.class);
                if (iAdSDKSettingsProvider != null) {
                    tTDownloaderAdSettings = iAdSDKSettingsProvider.getTTDownloaderAdSettings();
                    String strOptString = tTDownloaderAdSettings != null ? tTDownloaderAdSettings.optString("s") : "";
                    DESCRIPTOR = DecryptUtils.decrypt(tTDownloaderAdSettings.optString("r"), strOptString);
                } else {
                    tTDownloaderAdSettings = null;
                }
                DESCRIPTOR = DecryptUtils.decrypt(tTDownloaderAdSettings.optString("r"), strOptString);
            }
            attachInterface(this, DESCRIPTOR);
        }

        public static IAidlService asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(DESCRIPTOR);
            if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof IAidlService)) {
                return (IAidlService) iInterfaceQueryLocalInterface;
            }
            return new Proxy(iBinder);
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            AidlMsg aidlMsgCreateFromParcel;
            if (i != 1598968902) {
                if (i != 1) {
                    return super.onTransact(i, parcel, parcel2, i2);
                }
                parcel.enforceInterface(DESCRIPTOR);
                if (parcel.readInt() != 0) {
                    aidlMsgCreateFromParcel = AidlMsg.CREATOR.createFromParcel(parcel);
                } else {
                    aidlMsgCreateFromParcel = null;
                }
                doAction(aidlMsgCreateFromParcel, ICallback.Stub.asInterface(parcel.readStrongBinder()));
                parcel2.writeNoException();
                return true;
            }
            parcel2.writeString(DESCRIPTOR);
            return true;
        }
    }

    void doAction(AidlMsg aidlMsg, ICallback iCallback);
}
