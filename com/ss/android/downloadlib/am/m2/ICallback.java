package com.ss.android.downloadlib.am.m2;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.text.TextUtils;
import com.ss.android.download.api.runtime.IAdSDKSettingsProvider;
import com.ss.android.downloadlib.addownload.DownloadAdRuntimeProvider;
import com.ss.android.socialbase.appdownloader.util.DecryptUtils;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public interface ICallback extends IInterface {

    public static abstract class Stub extends Binder implements ICallback {
        public static String DESCRIPTOR = "";

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        public static class Proxy implements ICallback {
            public IBinder mRemote;

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return Stub.DESCRIPTOR;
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
                        strOptString2 = tTDownloaderAdSettings.optString("t");
                    }
                    Stub.DESCRIPTOR = DecryptUtils.decrypt(strOptString2, strOptString);
                }
                this.mRemote = iBinder;
            }

            @Override // com.ss.android.downloadlib.am.m2.ICallback
            public void onCallback(AidlMsg aidlMsg) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (aidlMsg == null) {
                        parcelObtain.writeInt(0);
                    } else {
                        parcelObtain.writeInt(1);
                        aidlMsg.writeToParcel(parcelObtain, 0);
                    }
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
            String strOptString;
            if (TextUtils.isEmpty(DESCRIPTOR)) {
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
                    strOptString2 = tTDownloaderAdSettings.optString("t");
                }
                DESCRIPTOR = DecryptUtils.decrypt(strOptString2, strOptString);
            }
            attachInterface(this, DESCRIPTOR);
        }

        public static ICallback asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(DESCRIPTOR);
            if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof ICallback)) {
                return (ICallback) iInterfaceQueryLocalInterface;
            }
            return new Proxy(iBinder);
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            AidlMsg aidlMsgCreateFromParcel;
            if (i == 1) {
                parcel.enforceInterface(DESCRIPTOR);
                if (parcel.readInt() != 0) {
                    aidlMsgCreateFromParcel = AidlMsg.CREATOR.createFromParcel(parcel);
                } else {
                    aidlMsgCreateFromParcel = null;
                }
                onCallback(aidlMsgCreateFromParcel);
                parcel2.writeNoException();
                return true;
            }
            if (i != 1598968902) {
                return super.onTransact(i, parcel, parcel2, i2);
            }
            parcel2.writeString(DESCRIPTOR);
            return true;
        }
    }

    void onCallback(AidlMsg aidlMsg);
}
