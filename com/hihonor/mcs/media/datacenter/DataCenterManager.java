package com.hihonor.mcs.media.datacenter;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.PackageManager;
import android.database.Cursor;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Process;
import android.os.RemoteException;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.hihonor.mcs.media.datacenter.IMediaDataCenterCallback;
import com.hihonor.mcs.media.datacenter.IMediaDataCenterService;
import com.hihonor.mcs.media.datacenter.search.Recommendation;
import com.hihonor.mcs.media.datacenter.search.SearchRequest;
import com.hihonor.mcs.media.datacenter.search.SearchResult;
import com.hihonor.mcs.media.datacenter.thumbmanager.LocalPortraitCropCallback;
import com.hihonor.mcs.media.datacenter.thumbmanager.PortraitCropRequest;
import com.hihonor.mcs.media.datacenter.thumbmanager.PortraitCropResult;
import com.hihonor.mcs.media.datacenter.thumbmanager.ThumbRequest;
import com.hihonor.mcs.media.datacenter.thumbmanager.ThumbResultCallback;
import com.hihonor.mcs.media.datacenter.thumbmanager.ThumbResultData;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import java.util.Arrays;
import java.util.List;

/* loaded from: classes43.dex */
public class DataCenterManager {
    public ClientCallback mClientCallback;
    public Context mContext;
    public boolean mIsServiceConnected;
    public IMediaDataCenterService mMediaDataCenterService;
    public static final String TAG = "DataCenterManager";
    public static List<Integer> DEFAULT_FEATURE_LIST = Arrays.asList(1, 2, 3, 4);
    public final IMediaDataCenterCallback.Stub mMediaDataCenterCallback = new IMediaDataCenterCallback.Stub() { // from class: com.hihonor.mcs.media.datacenter.DataCenterManager.1
        @Override // com.hihonor.mcs.media.datacenter.IMediaDataCenterCallback
        public void onPortraitThumbResult(int i, PortraitCropResult portraitCropResult) {
            PortraitCropManager.getInstance().onRequestResult(i, portraitCropResult);
        }

        @Override // com.hihonor.mcs.media.datacenter.IMediaDataCenterCallback
        public void onThumbRequestResult(int i, ThumbResultData thumbResultData) {
            ThumbnailManager.getInstance().onRequestResult(i, thumbResultData);
        }
    };
    public ServiceConnection mServiceConnection = new ServiceConnection() { // from class: com.hihonor.mcs.media.datacenter.DataCenterManager.2
        public AsyncContext _async_context;

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            boolean zReplay = CallbackContextCarrier.replay(this._async_context);
            try {
                com_hihonor_mcs_media_datacenter_DataCenterManager$2_fork_by_transmit_onServiceConnected(componentName, iBinder);
            } finally {
                CallbackContextCarrier.restore(zReplay);
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            DataCenterManager dataCenterManager = DataCenterManager.this;
            dataCenterManager.mMediaDataCenterService = null;
            dataCenterManager.mIsServiceConnected = false;
            ClientCallback clientCallback = dataCenterManager.mClientCallback;
            if (clientCallback != null) {
                clientCallback.onServiceDisconnected();
            }
        }

        public void com_hihonor_mcs_media_datacenter_DataCenterManager$2_fork_by_transmit_onServiceConnected(ComponentName componentName, IBinder iBinder) {
            DataCenterManager.this.mMediaDataCenterService = IMediaDataCenterService.Stub.asInterface(iBinder);
            DataCenterManager dataCenterManager = DataCenterManager.this;
            IMediaDataCenterService iMediaDataCenterService = dataCenterManager.mMediaDataCenterService;
            if (iMediaDataCenterService == null) {
                return;
            }
            try {
                iMediaDataCenterService.registerDataCenterCallback(dataCenterManager.mMediaDataCenterCallback);
                Context context = DataCenterManager.this.mContext;
                if (context != null) {
                    String packageName = context.getPackageName();
                    String str = "";
                    try {
                        str = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(DataCenterManager.this.mContext.getPackageManager(), packageName, 0).versionName;
                    } catch (PackageManager.NameNotFoundException unused) {
                    }
                    Bundle bundle = new Bundle();
                    bundle.putString("callingAppPkg", packageName);
                    bundle.putString("callingAppVerName", str);
                    bundle.putString("sdkVerName", "1.0.2.300");
                    bundle.putLong("sdkVerCode", 1000002300L);
                    DataCenterManager.this.mMediaDataCenterService.setClientInfo(bundle);
                }
            } catch (RemoteException | SecurityException unused2) {
            }
            DataCenterManager dataCenterManager2 = DataCenterManager.this;
            dataCenterManager2.mIsServiceConnected = true;
            ClientCallback clientCallback = dataCenterManager2.mClientCallback;
            if (clientCallback != null) {
                clientCallback.onServiceConnected();
            }
        }
    };

    public interface ClientCallback {

        /* renamed from: com.hihonor.mcs.media.datacenter.DataCenterManager$ClientCallback$-CC, reason: invalid class name */
        public final /* synthetic */ class CC {
            public static void $default$onServiceConnected(ClientCallback clientCallback) {
            }

            public static void $default$onServiceDisconnected(ClientCallback clientCallback) {
            }
        }

        void onServiceConnected();

        void onServiceDisconnected();
    }

    public static int com_hihonor_mcs_media_datacenter_DataCenterManager_148495530_android_database_Cursor_getColumnIndex(Cursor cursor, String str) {
        if (HeliosOptimize.shouldSkip(104503, cursor)) {
            return cursor.getColumnIndex(str);
        }
        Object[] objArr = {str};
        if (HeliosOptimize.shouldSkip(104503, cursor, objArr)) {
            return cursor.getColumnIndex(str);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;)I");
        extraInfo.setHashTokenValue(148495530);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(104503, "android/database/Cursor", "getColumnIndex", cursor, objArr, "int", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(104503, "android/database/Cursor", "getColumnIndex", cursor, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return ((Integer) resultPreInvoke.getReturnValue()).intValue();
        }
        int columnIndex = cursor.getColumnIndex(str);
        heliosApiHook.postInvoke(104503, "android/database/Cursor", "getColumnIndex", cursor, objArr, Integer.valueOf(columnIndex), extraInfo, true);
        return columnIndex;
    }

    public boolean initSearch() {
        IMediaDataCenterService iMediaDataCenterService = this.mMediaDataCenterService;
        boolean zInitSearch = false;
        if (iMediaDataCenterService == null) {
            return false;
        }
        try {
            zInitSearch = iMediaDataCenterService.initSearch();
            return zInitSearch;
        } catch (RemoteException | SecurityException unused) {
            return zInitSearch;
        }
    }

    public void releaseSearch() {
        IMediaDataCenterService iMediaDataCenterService = this.mMediaDataCenterService;
        if (iMediaDataCenterService == null) {
            return;
        }
        try {
            iMediaDataCenterService.releaseSearch();
        } catch (RemoteException | SecurityException unused) {
        }
    }

    public void unbindService() {
        Context context = this.mContext;
        if (context != null) {
            try {
                context.unbindService(this.mServiceConnection);
            } catch (IllegalArgumentException unused) {
            }
        }
        this.mIsServiceConnected = false;
        this.mMediaDataCenterService = null;
    }

    public List<Integer> getSupportedFeatures() {
        IMediaDataCenterService iMediaDataCenterService;
        if (!isMediaDataCenterAvailable(this.mContext) || (iMediaDataCenterService = this.mMediaDataCenterService) == null || !this.mIsServiceConnected) {
            return null;
        }
        List<Integer> supportedFeatures = iMediaDataCenterService.getSupportedFeatures();
        if (supportedFeatures != null) {
            if (supportedFeatures.size() > 0) {
                return supportedFeatures;
            }
        }
        return DEFAULT_FEATURE_LIST;
    }

    public void bindService() {
        String str;
        if (this.mContext == null) {
            return;
        }
        Intent intent = new Intent();
        intent.setPackage("com.hihonor.mediadatacenter");
        intent.setAction("com.hihonor.mediadatacenter.ACTION_BIND_SERVICE");
        String packageName = this.mContext.getPackageName();
        try {
            str = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(this.mContext.getPackageManager(), packageName, 0).versionName;
        } catch (PackageManager.NameNotFoundException unused) {
            str = "";
        }
        Bundle bundle = new Bundle();
        bundle.putString("callingAppPkg", packageName);
        bundle.putString("callingAppVerName", str);
        bundle.putString("sdkVerName", "1.0.2.300");
        bundle.putLong("sdkVerCode", 1000002300L);
        bundle.putInt("clientUid", Process.myUid());
        bundle.putInt("clientPid", Process.myPid());
        intent.putExtras(bundle);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_StartServiceLancet_bindService(this.mContext, intent, this.mServiceConnection, 1);
    }

    public static boolean isMediaDataCenterAvailable(Context context) {
        if (context == null) {
            return false;
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(context.getPackageManager(), "com.hihonor.mediadatacenter", 1);
            return true;
        } catch (PackageManager.NameNotFoundException unused) {
            return false;
        }
    }

    public SearchResult search(SearchRequest searchRequest) {
        if (searchRequest == null) {
            return new SearchResult(-104);
        }
        IMediaDataCenterService iMediaDataCenterService = this.mMediaDataCenterService;
        if (iMediaDataCenterService == null) {
            return new SearchResult(-100);
        }
        try {
            return iMediaDataCenterService.search(searchRequest);
        } catch (RemoteException | SecurityException unused) {
            return new SearchResult(-101);
        }
    }

    public SearchResult getSearchLocalResultCount(int i, String str) {
        return getSearchLocalResultCount(i, str, null);
    }

    public SearchResult searchLocalRecommend(int i, String str) {
        return searchLocalRecommend(i, str, null, false);
    }

    public DataCenterManager(Context context, ClientCallback clientCallback) {
        if (context != null && clientCallback != null) {
            this.mContext = context.getApplicationContext();
            this.mClientCallback = clientCallback;
            return;
        }
        throw new IllegalArgumentException("context or callback is null");
    }

    public void requestThumbnail(ThumbRequest thumbRequest, ThumbResultCallback thumbResultCallback) {
        if (thumbRequest != null && thumbResultCallback != null) {
            if (this.mMediaDataCenterService == null) {
                ThumbnailManager.getInstance().dispatchRequestFailed(thumbRequest, thumbResultCallback, -100);
                return;
            }
            int iHashCode = thumbResultCallback.hashCode();
            ThumbnailManager.getInstance().saveThumbRequest(iHashCode, thumbResultCallback);
            try {
                this.mMediaDataCenterService.requestThumbnail(iHashCode, thumbRequest);
                return;
            } catch (RemoteException | SecurityException unused) {
                ThumbnailManager.getInstance().dispatchRequestFailed(thumbRequest, thumbResultCallback, -101);
                return;
            }
        }
        throw new IllegalArgumentException("invalid callback. should be non-null");
    }

    public void requestLocalCroppedPortrait(String str, LocalPortraitCropCallback localPortraitCropCallback) {
        if (localPortraitCropCallback != null && !TextUtils.isEmpty(str)) {
            if (this.mMediaDataCenterService == null) {
                PortraitCropManager.getInstance().dispatchRequestFailed(str, localPortraitCropCallback, -100);
                return;
            }
            int iHashCode = localPortraitCropCallback.hashCode();
            PortraitCropRequest.Builder builder = new PortraitCropRequest.Builder();
            builder.setGroupTag(str);
            PortraitCropRequest portraitCropRequestBuild = builder.build();
            PortraitCropManager.getInstance().saveThumbRequest(iHashCode, localPortraitCropCallback);
            try {
                this.mMediaDataCenterService.requestPortraitThumb(iHashCode, portraitCropRequestBuild);
                return;
            } catch (RemoteException | SecurityException unused) {
                PortraitCropManager.getInstance().dispatchRequestFailed(str, localPortraitCropCallback, -101);
                return;
            }
        }
        throw new IllegalArgumentException("invalid param, should be non-null");
    }

    public void requestLocalCroppedPortrait(Cursor cursor, LocalPortraitCropCallback localPortraitCropCallback) {
        if (localPortraitCropCallback != null && cursor != null) {
            if (com_hihonor_mcs_media_datacenter_DataCenterManager_148495530_android_database_Cursor_getColumnIndex(cursor, "group_tag") != -1 && com_hihonor_mcs_media_datacenter_DataCenterManager_148495530_android_database_Cursor_getColumnIndex(cursor, "scale_x") != -1 && com_hihonor_mcs_media_datacenter_DataCenterManager_148495530_android_database_Cursor_getColumnIndex(cursor, "scale_y") != -1 && com_hihonor_mcs_media_datacenter_DataCenterManager_148495530_android_database_Cursor_getColumnIndex(cursor, "scale_width") != -1 && com_hihonor_mcs_media_datacenter_DataCenterManager_148495530_android_database_Cursor_getColumnIndex(cursor, "scale_height") != -1 && com_hihonor_mcs_media_datacenter_DataCenterManager_148495530_android_database_Cursor_getColumnIndex(cursor, "beauty_bounder") != -1 && com_hihonor_mcs_media_datacenter_DataCenterManager_148495530_android_database_Cursor_getColumnIndex(cursor, "mime_type") != -1 && com_hihonor_mcs_media_datacenter_DataCenterManager_148495530_android_database_Cursor_getColumnIndex(cursor, "orientation") != -1) {
                String string = cursor.getString(com_hihonor_mcs_media_datacenter_DataCenterManager_148495530_android_database_Cursor_getColumnIndex(cursor, "group_tag"));
                PortraitCropRequest.Builder builder = new PortraitCropRequest.Builder();
                builder.setGroupTag(string);
                builder.setScaleX(cursor.getFloat(com_hihonor_mcs_media_datacenter_DataCenterManager_148495530_android_database_Cursor_getColumnIndex(cursor, "scale_x")));
                builder.setScaleY(cursor.getFloat(com_hihonor_mcs_media_datacenter_DataCenterManager_148495530_android_database_Cursor_getColumnIndex(cursor, "scale_y")));
                builder.setScaleWidth(cursor.getFloat(com_hihonor_mcs_media_datacenter_DataCenterManager_148495530_android_database_Cursor_getColumnIndex(cursor, "scale_width")));
                builder.setScaleHeight(cursor.getFloat(com_hihonor_mcs_media_datacenter_DataCenterManager_148495530_android_database_Cursor_getColumnIndex(cursor, "scale_height")));
                builder.setFaceBounder(cursor.getString(com_hihonor_mcs_media_datacenter_DataCenterManager_148495530_android_database_Cursor_getColumnIndex(cursor, "beauty_bounder")));
                builder.setMime(cursor.getString(com_hihonor_mcs_media_datacenter_DataCenterManager_148495530_android_database_Cursor_getColumnIndex(cursor, "mime_type")));
                builder.setOrientation(cursor.getInt(com_hihonor_mcs_media_datacenter_DataCenterManager_148495530_android_database_Cursor_getColumnIndex(cursor, "orientation")));
                PortraitCropRequest portraitCropRequestBuild = builder.build();
                if (this.mMediaDataCenterService == null) {
                    PortraitCropManager.getInstance().dispatchRequestFailed(string, localPortraitCropCallback, -100);
                    return;
                }
                int iHashCode = localPortraitCropCallback.hashCode();
                PortraitCropManager.getInstance().saveThumbRequest(iHashCode, localPortraitCropCallback);
                try {
                    this.mMediaDataCenterService.requestPortraitThumb(iHashCode, portraitCropRequestBuild);
                    return;
                } catch (RemoteException | SecurityException unused) {
                    PortraitCropManager.getInstance().dispatchRequestFailed(string, localPortraitCropCallback, -101);
                    return;
                }
            }
            throw new IllegalArgumentException("invalid param, should set available portrait cursor");
        }
        throw new IllegalArgumentException("invalid param, should be non-null");
    }

    public SearchResult getSearchLocalResultCount(int i, String str, List<Recommendation> list) {
        if ((i != 1 && i != 3 && i != 10) || (TextUtils.isEmpty(str) && (list == null || list.isEmpty()))) {
            return new SearchResult(-104);
        }
        IMediaDataCenterService iMediaDataCenterService = this.mMediaDataCenterService;
        if (iMediaDataCenterService == null) {
            return new SearchResult(-100);
        }
        try {
            return iMediaDataCenterService.getSearchLocalResultCount(i, str, list);
        } catch (RemoteException | SecurityException unused) {
            return new SearchResult(-101);
        }
    }

    public SearchResult searchLocal(int i, String str, int i2, int i3) {
        return searchLocal(i, str, null, i2, i3);
    }

    public SearchResult searchLocalRecommend(int i, String str, List<Recommendation> list, boolean z) {
        if ((i != 1 && i != 3 && i != 10) || (TextUtils.isEmpty(str) && (list == null || list.isEmpty()))) {
            return new SearchResult(-104);
        }
        IMediaDataCenterService iMediaDataCenterService = this.mMediaDataCenterService;
        if (iMediaDataCenterService == null) {
            return new SearchResult(-100);
        }
        try {
            return iMediaDataCenterService.searchLocalRecommend(i, str, list, z);
        } catch (RemoteException | SecurityException unused) {
            return new SearchResult(-101);
        }
    }

    public SearchResult searchLocal(int i, String str, List<Recommendation> list, int i2, int i3) {
        if ((i != 1 && i != 3 && i != 10) || (TextUtils.isEmpty(str) && (list == null || list.isEmpty()))) {
            return new SearchResult(-104);
        }
        IMediaDataCenterService iMediaDataCenterService = this.mMediaDataCenterService;
        if (iMediaDataCenterService == null) {
            return new SearchResult(-100);
        }
        try {
            return iMediaDataCenterService.searchLocal(i, str, list, i2, i3);
        } catch (RemoteException | SecurityException unused) {
            return new SearchResult(-101);
        }
    }
}
