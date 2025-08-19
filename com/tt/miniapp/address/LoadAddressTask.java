package com.tt.miniapp.address;

import android.content.Context;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.serviceapi.defaults.ui.model.AddressInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadAsyncTask;
import com.tt.miniapp.offlinezip.OfflineZipFileHelper;
import com.tt.miniapphost.util.StorageUtil;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public class LoadAddressTask extends PthreadAsyncTask<String, Void, List<AddressInfo>> {
    public LoadCallBack mCallBack;
    public String mDefaultDistrict;
    public WeakReference<Context> mWeakContext;
    public static Map<String, List<AddressInfo>> mCache = new ConcurrentHashMap();
    public static Map<String, Integer> mDepthCache = new ConcurrentHashMap();
    public static AtomicBoolean isLoadFinished = new AtomicBoolean(false);
    public String mKey = "province";
    public int mDepth = 2;

    public interface LoadCallBack {
        void onLoaded(String str, List<AddressInfo> list, int i);
    }

    public int getLastDepth() {
        return this.mDepth;
    }

    @Override // android.os.AsyncTask
    public List<AddressInfo> doInBackground(String... strArr) {
        if (DebugUtil.DEBUGLOG) {
            BdpLogger.d("LoadAddressTask", "start load :", strArr[0]);
        }
        try {
            return loadDivisionFromJson(strArr[0]);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.add.loa3", "doinba", "org/json/JSONException", ProfileManager.VERSION);
            BdpLogger.e("LoadAddressTask", e);
            return null;
        }
    }

    public List<AddressInfo> loadDivisionFromCache(String str) {
        BdpLogger.e("LoadAddressTask", "queryKey ", str);
        if (mCache.containsKey(str)) {
            this.mDepth = mDepthCache.get(str).intValue();
            return mCache.get(str);
        }
        return null;
    }

    @Override // android.os.AsyncTask
    public void onPostExecute(List<AddressInfo> list) {
        if (list == null) {
            return;
        }
        if (DebugUtil.DEBUGLOG) {
            BdpLogger.d("LoadAddressTask", "load finished:", Integer.valueOf(list.size()), ",depth:", Integer.valueOf(this.mDepth));
        }
        LoadCallBack loadCallBack = this.mCallBack;
        if (loadCallBack != null) {
            loadCallBack.onLoaded(this.mKey, list, this.mDepth);
        }
    }

    public static InputStream initializeDivisionFile(Context context) {
        File file = new File(OfflineZipFileHelper.INSTANCE.getModuleDir(context, "address"), "address.json");
        if (file.exists() && file.length() > 1) {
            return new FileInputStream(file);
        }
        StringBuffer stringBuffer = new StringBuffer(StorageUtil.getExternalFilesDir(context).getPath());
        stringBuffer.append("/address.json");
        File file2 = new File(stringBuffer.toString());
        if (file2.exists() && file2.length() > 1) {
            return new FileInputStream(file2);
        }
        return null;
    }

    private List<AddressInfo> loadProvince(JSONArray jSONArray) {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < jSONArray.length(); i++) {
            JSONObject jSONObject = JSONArrayProtectorUtils.getJSONObject(jSONArray, i);
            String string = JSONObjectProtectorUtils.getString(jSONObject, "region");
            String string2 = JSONObjectProtectorUtils.getString(jSONObject, "code");
            loadCityFromProvince(jSONObject);
            if (!containProvince(arrayList, string)) {
                arrayList.add(new AddressInfo(string, string2, "province"));
            }
        }
        mCache.put("province", arrayList);
        mDepthCache.put("province", 0);
        return arrayList;
    }

    private void loadCityFromProvince(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        JSONArray jSONArray = JSONObjectProtectorUtils.getJSONArray(jSONObject, "regionEntitys");
        for (int i = 0; i < jSONArray.length(); i++) {
            ArrayList arrayList = new ArrayList();
            for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                arrayList.add(new AddressInfo(JSONObjectProtectorUtils.getString(JSONArrayProtectorUtils.getJSONObject(jSONArray, i2), "region"), JSONObjectProtectorUtils.getString(JSONArrayProtectorUtils.getJSONObject(jSONArray, i2), "code"), "city"));
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append(JSONObjectProtectorUtils.getString(jSONObject, "region"));
            sb.append(JSONObjectProtectorUtils.getString(jSONObject, "code"));
            sb.append("province");
            String strRelease = StringBuilderCache.release(sb);
            if (DebugUtil.DEBUGLOG) {
                BdpLogger.d("LoadAddressTask", "city name ", strRelease);
            }
            mCache.put(strRelease, arrayList);
            mDepthCache.put(strRelease, 1);
            loadDistrictFromCity(JSONArrayProtectorUtils.getJSONObject(jSONArray, i));
        }
    }

    private void loadDistrictFromCity(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        JSONArray jSONArray = JSONObjectProtectorUtils.getJSONArray(jSONObject, "regionEntitys");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(JSONObjectProtectorUtils.getString(jSONObject, "region"));
        sb.append(JSONObjectProtectorUtils.getString(jSONObject, "code"));
        sb.append("city");
        String strRelease = StringBuilderCache.release(sb);
        for (int i = 0; i < jSONArray.length(); i++) {
            arrayList.add(new AddressInfo(JSONObjectProtectorUtils.getString(JSONArrayProtectorUtils.getJSONObject(jSONArray, i), "region"), JSONObjectProtectorUtils.getString(JSONArrayProtectorUtils.getJSONObject(jSONArray, i), "code"), "district"));
        }
        if (arrayList.size() < 1) {
            arrayList.add(new AddressInfo(this.mDefaultDistrict, "", "district"));
            mCache.put(strRelease, arrayList);
            mDepthCache.put(strRelease, 2);
        } else {
            mCache.put(strRelease, arrayList);
            mDepthCache.put(strRelease, 2);
        }
    }

    public List<AddressInfo> loadDivisionFromJson(String str) {
        JSONArray jSONArray;
        InputStream inputStreamInitializeDivisionFile;
        List<AddressInfo> listLoadDivisionFromCache = loadDivisionFromCache(str);
        if (listLoadDivisionFromCache != null) {
            return listLoadDivisionFromCache;
        }
        try {
            try {
                inputStreamInitializeDivisionFile = initializeDivisionFile(this.mWeakContext.get());
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.tt.m.add.loa3", "lodiv2fj", "java/lang/Exception", ProfileManager.VERSION);
                BdpLogger.e("LoadAddressTask", "load error:", e);
                try {
                    isLoadFinished.set(true);
                    if (DebugUtil.DEBUGLOG) {
                        throw null;
                    }
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.tt.m.add.loa3", "lodiv2fj", "java/lang/Exception", ProfileManager.VERSION);
                    BdpLogger.printStacktrace(e2);
                }
                jSONArray = null;
            }
            if (inputStreamInitializeDivisionFile == null) {
                BdpLogger.e("LoadAddressTask", "address.json does not exist!");
                try {
                    isLoadFinished.set(true);
                    if (DebugUtil.DEBUGLOG) {
                        throw null;
                    }
                } catch (Exception e3) {
                    CatcherTrace.reportThrowable(e3, "c.tt.m.add.loa3", "lodiv2fj", "java/lang/Exception", ProfileManager.VERSION);
                    BdpLogger.printStacktrace(e3);
                }
                return null;
            }
            byte[] bArr = new byte[inputStreamInitializeDivisionFile.available()];
            inputStreamInitializeDivisionFile.read(bArr);
            inputStreamInitializeDivisionFile.close();
            jSONArray = new JSONArray(new String(bArr, "UTF-8"));
            try {
                isLoadFinished.set(true);
                if (DebugUtil.DEBUGLOG) {
                    BdpLogger.d("LoadAddressTask", "load asset file finished:", Integer.valueOf(jSONArray.length()));
                }
            } catch (Exception e4) {
                CatcherTrace.reportThrowable(e4, "c.tt.m.add.loa3", "lodiv2fj", "java/lang/Exception", ProfileManager.VERSION);
                BdpLogger.printStacktrace(e4);
            }
            if (jSONArray != null && jSONArray.length() > 0) {
                if (mCache.size() <= 1) {
                    BdpLogger.e("LoadAddressTask", "Json parse exception ", str);
                    loadProvince(jSONArray);
                }
                this.mDepth = mDepthCache.get(str).intValue();
                return mCache.get(str);
            }
            BdpLogger.e("LoadAddressTask", "empty list found!");
            return null;
        } finally {
        }
    }

    public LoadAddressTask(Context context, LoadCallBack loadCallBack) {
        this.mCallBack = loadCallBack;
        this.mWeakContext = new WeakReference<>(context);
        this.mDefaultDistrict = context.getString(R.string.__res_0x7f115979);
    }

    private boolean containProvince(List<AddressInfo> list, String str) {
        if (list != null && str != null) {
            for (AddressInfo addressInfo : list) {
                if (addressInfo != null && str.equals(addressInfo.getName())) {
                    return true;
                }
            }
        }
        return false;
    }
}
