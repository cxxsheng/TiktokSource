package com.ss.videoarch.strategy.dataCenter.strategyData;

import android.content.Context;
import android.content.SharedPreferences;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;

/* loaded from: classes3.dex */
public class DataWarehouse {
    public static SharedPreferences sharedPreferences;
    public Context mContext;

    public static class DataWarehouseInstance {
        public static final DataWarehouse mInstance = new DataWarehouse();
    }

    public native String nativeGetDataFromeDisk(String str);

    public static DataWarehouse getInstance() {
        return DataWarehouseInstance.mInstance;
    }

    public static String getOfflineFeatures() {
        return DataWarehouseInstance.mInstance.nativeGetDataFromeDisk("CategoriesTable");
    }

    public static void init(Context context) {
        getInstance().mContext = context;
    }

    public String ReadFromDB(String str, String str2) {
        Context context = this.mContext;
        if (context == null) {
            return "";
        }
        if (sharedPreferences == null) {
            sharedPreferences = KevaSpAopHook.getSharedPreferences(context, str, 0);
        }
        return sharedPreferences.getString(str2, "");
    }

    public void WriteToDB(String str, String str2, String str3) {
        Context context = this.mContext;
        if (context == null) {
            return;
        }
        if (sharedPreferences == null) {
            sharedPreferences = KevaSpAopHook.getSharedPreferences(context, str, 0);
        }
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        editorEdit.putString(str2, str3);
        editorEdit.apply();
    }
}
