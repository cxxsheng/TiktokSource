package com.ss.android.downloadlib.addownload;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.database.SQLException;
import android.net.Uri;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.downloadad.api.download.AdDownloadController;
import com.ss.android.downloadad.api.download.AdDownloadModel;
import com.ss.android.downloadad.api.model.NativeDownloadModel;
import com.ss.android.downloadlib.DownloadComponentManager;
import com.ss.android.downloadlib.addownload.model.SharedPrefsManager;
import com.ss.android.downloadlib.event.AdEventHandler;
import com.ss.android.downloadlib.exception.TTDownloaderMonitor;
import com.ss.android.downloadlib.utils.DownloadSettingUtils;
import com.ss.android.downloadlib.utils.EncryptionTools;
import com.ss.android.downloadlib.utils.TTDownloaderLogger;
import com.ss.android.downloadlib.utils.ToolUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public class DownloadClickIdManager {
    public static final String TAG = "DownloadClickIdManager";
    public static ContentResolver mResolver;
    public volatile boolean mInit;

    public static class SingleTonHolder {
        public static DownloadClickIdManager INSTANCE = new DownloadClickIdManager();
    }

    public static DownloadClickIdManager getInstance() {
        return SingleTonHolder.INSTANCE;
    }

    public DownloadClickIdManager() {
        if (!this.mInit) {
            mResolver = GlobalInfo.getContext().getContentResolver();
            this.mInit = true;
        }
    }

    public long getTodayMillis() {
        Calendar calendar = Calendar.getInstance();
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.set(14, 0);
        return calendar.getTimeInMillis();
    }

    private void clearContentProviderBeforeCheck(final IDownloadContentProviderClearCallback iDownloadContentProviderClearCallback) {
        DownloadComponentManager.getInstance().submitIOTask(new Runnable() { // from class: com.ss.android.downloadlib.addownload.DownloadClickIdManager.4
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                SharedPreferences spByName = SharedPrefsManager.getSpByName("sp_content_provider_clear", 0);
                if (spByName != null) {
                    String strValueOf = String.valueOf(DownloadClickIdManager.this.getTodayMillis());
                    if (!TextUtils.equals(strValueOf, spByName.getString("content_provider_clear_time", "0"))) {
                        SharedPreferences.Editor editorEdit = spByName.edit();
                        editorEdit.putString("content_provider_clear_time", strValueOf);
                        editorEdit.apply();
                        iDownloadContentProviderClearCallback.needClear();
                    }
                }
            }
        });
    }

    public void clearExpiredContentProvider(final IDownloadContentProviderCallback iDownloadContentProviderCallback) {
        clearContentProviderBeforeCheck(new IDownloadContentProviderClearCallback() { // from class: com.ss.android.downloadlib.addownload.DownloadClickIdManager.3
            @Override // com.ss.android.downloadlib.addownload.IDownloadContentProviderClearCallback
            public void needClear() throws JSONException {
                DownloadClickIdManager.this.realClearExpiredContentProvider(iDownloadContentProviderCallback);
            }
        });
    }

    private Uri generateContentUri(String str) {
        return new Uri.Builder().scheme(MiPushMessage.KEY_CONTENT).authority(str).appendPath("download_click_id").build();
    }

    public String generatePackageNameListString(ArrayList<String> arrayList) {
        StringBuilder sb = new StringBuilder();
        if (arrayList.size() > 0) {
            Iterator<String> it = arrayList.iterator();
            while (it.hasNext()) {
                sb.append(it.next());
                sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            }
        }
        if (sb.length() > 0) {
            return sb.substring(0, sb.length() - 1);
        }
        return null;
    }

    public void realClearExpiredContentProvider(final IDownloadContentProviderCallback iDownloadContentProviderCallback) throws JSONException {
        final JSONObject jSONObject = new JSONObject();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(GlobalInfo.getContext().getPackageName());
        sb.append(".downloadlib.addownload.TTDownloaderProvider");
        final Uri uriGenerateContentUri = generateContentUri(StringBuilderCache.release(sb));
        final String[] strArr = {"timestamp", "downloadUrl", "packageName"};
        ToolUtils.safePut(jSONObject, "content_provider_record_expired_time", 7200000L);
        ToolUtils.safePut(jSONObject, "query_content_uri", uriGenerateContentUri);
        DownloadComponentManager.getInstance().submitCPUTask(new Runnable() { // from class: com.ss.android.downloadlib.addownload.DownloadClickIdManager.5
            public CallbackRunnable _d_p;

            public static int com_ss_android_downloadlib_addownload_DownloadClickIdManager$5_457879828_android_content_ContentResolver_delete(ContentResolver contentResolver, Uri uri, String str, String[] strArr2) {
                if (HeliosOptimize.shouldSkip(240019, contentResolver)) {
                    return contentResolver.delete(uri, str, strArr2);
                }
                Object[] objArr = {uri, str, strArr2};
                if (HeliosOptimize.shouldSkip(240019, contentResolver, objArr)) {
                    return contentResolver.delete(uri, str, strArr2);
                }
                HeliosApiHook heliosApiHook = new HeliosApiHook();
                ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/net/Uri;Ljava/lang/String;[Ljava/lang/String;)I");
                extraInfo.setHashTokenValue(457879828);
                extraInfo.psm = 0;
                Result resultPreInvoke = heliosApiHook.preInvoke(240019, "android/content/ContentResolver", "delete", contentResolver, objArr, "int", extraInfo);
                return resultPreInvoke.isIntercept() ? ((Integer) resultPreInvoke.getReturnValue()).intValue() : contentResolver.delete(uri, str, strArr2);
            }

            public static int com_ss_android_downloadlib_addownload_DownloadClickIdManager$5_457879828_android_database_Cursor_getColumnIndex(Cursor cursor, String str) {
                if (HeliosOptimize.shouldSkip(104503, cursor)) {
                    return cursor.getColumnIndex(str);
                }
                Object[] objArr = {str};
                if (HeliosOptimize.shouldSkip(104503, cursor, objArr)) {
                    return cursor.getColumnIndex(str);
                }
                HeliosApiHook heliosApiHook = new HeliosApiHook();
                ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;)I");
                extraInfo.setHashTokenValue(457879828);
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

            @Override // java.lang.Runnable
            public void run() throws JSONException, NumberFormatException {
                Cursor cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query;
                long jCurrentTimeMillis = System.currentTimeMillis();
                try {
                    try {
                        cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query(DownloadClickIdManager.mResolver, uriGenerateContentUri, strArr, null, null, null);
                    } catch (Exception e) {
                        e = e;
                    }
                    try {
                        if (cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query != null && cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.moveToFirst()) {
                            ArrayList arrayList = new ArrayList();
                            ArrayList<String> arrayList2 = new ArrayList<>();
                            ArrayList<String> arrayList3 = new ArrayList<>();
                            do {
                                String string = cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getString(com_ss_android_downloadlib_addownload_DownloadClickIdManager$5_457879828_android_database_Cursor_getColumnIndex(cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query, "downloadUrl"));
                                try {
                                    String string2 = cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getString(com_ss_android_downloadlib_addownload_DownloadClickIdManager$5_457879828_android_database_Cursor_getColumnIndex(cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query, "packageName"));
                                    arrayList3.add(string2);
                                    if (System.currentTimeMillis() - Long.parseLong(cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getString(com_ss_android_downloadlib_addownload_DownloadClickIdManager$5_457879828_android_database_Cursor_getColumnIndex(cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query, "timestamp"))) >= 7200000) {
                                        arrayList.add(string);
                                        arrayList2.add(string2);
                                    }
                                } catch (SQLException e2) {
                                    e = e2;
                                    CatcherTrace.reportThrowable(e, "c.s.a.dow1.add1.DownloadClickIdManager$5", "ru", "android/database/SQLException", ProfileManager.VERSION);
                                    TTDownloaderMonitor tTDownloaderMonitorInst = TTDownloaderMonitor.inst();
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append("throw sqlite exception ");
                                    sb2.append(e.getMessage());
                                    tTDownloaderMonitorInst.monitorException(false, e, StringBuilderCache.release(sb2));
                                    ToolUtils.safePut(jSONObject, "whether_throw_sqlite_exception", 1);
                                    ToolUtils.safePut(jSONObject, "content_provider_record_clear_time", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
                                    ToolUtils.safePut(jSONObject, "content_provider_delete_result_code", 4);
                                    ToolUtils.safePut(jSONObject, "content_provider_exception_info", e.getMessage());
                                    iDownloadContentProviderCallback.onFail(jSONObject);
                                    return;
                                } catch (SecurityException e3) {
                                    e = e3;
                                    CatcherTrace.reportThrowable(e, "c.s.a.dow1.add1.DownloadClickIdManager$5", "ru", "java/lang/SecurityException", ProfileManager.VERSION);
                                    TTDownloaderMonitor tTDownloaderMonitorInst2 = TTDownloaderMonitor.inst();
                                    StringBuilder sb3 = StringBuilderCache.get();
                                    sb3.append("throw sqlite exception ");
                                    sb3.append(e.getMessage());
                                    tTDownloaderMonitorInst2.monitorException(false, e, StringBuilderCache.release(sb3));
                                    ToolUtils.safePut(jSONObject, "content_provider_record_clear_time", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
                                    ToolUtils.safePut(jSONObject, "content_provider_delete_result_code", 4);
                                    ToolUtils.safePut(jSONObject, "content_provider_exception_info", e.getMessage());
                                    iDownloadContentProviderCallback.onFail(jSONObject);
                                    return;
                                }
                            } while (cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.moveToNext());
                            if (arrayList3.size() > 0) {
                                ToolUtils.safePut(jSONObject, "content_provider_all_package_name", DownloadClickIdManager.this.generatePackageNameListString(arrayList3));
                            } else {
                                ToolUtils.safePut(jSONObject, "no_record_in_content_provider", 1);
                            }
                            if (arrayList.size() <= 0) {
                                TTDownloaderLogger.INSTANCE.innerLogD(DownloadClickIdManager.TAG, "realClearExpiredContentProvider", "没查到需要删除的数据");
                                ToolUtils.safePut(jSONObject, "content_provider_record_clear_time", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
                                ToolUtils.safePut(jSONObject, "content_provider_delete_result_code", 2);
                                iDownloadContentProviderCallback.onFail(jSONObject);
                            } else {
                                int iCom_ss_android_downloadlib_addownload_DownloadClickIdManager$5_457879828_android_content_ContentResolver_delete = com_ss_android_downloadlib_addownload_DownloadClickIdManager$5_457879828_android_content_ContentResolver_delete(DownloadClickIdManager.mResolver, uriGenerateContentUri, "downloadUrl = ?", (String[]) arrayList.toArray(new String[arrayList.size()]));
                                if (iCom_ss_android_downloadlib_addownload_DownloadClickIdManager$5_457879828_android_content_ContentResolver_delete > 0) {
                                    TTDownloaderLogger tTDownloaderLogger = TTDownloaderLogger.INSTANCE;
                                    String str = DownloadClickIdManager.TAG;
                                    StringBuilder sb4 = StringBuilderCache.get();
                                    sb4.append("进行了删除操作，被删的行数为: ");
                                    sb4.append(iCom_ss_android_downloadlib_addownload_DownloadClickIdManager$5_457879828_android_content_ContentResolver_delete);
                                    tTDownloaderLogger.innerLogD(str, "realClearExpiredContentProvider", StringBuilderCache.release(sb4));
                                    ToolUtils.safePut(jSONObject, "content_provider_record_clear_row_quantity", Integer.valueOf(iCom_ss_android_downloadlib_addownload_DownloadClickIdManager$5_457879828_android_content_ContentResolver_delete));
                                    ToolUtils.safePut(jSONObject, "content_provider_record_clear_time", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
                                    ToolUtils.safePut(jSONObject, "content_provider_delete_package_name", DownloadClickIdManager.this.generatePackageNameListString(arrayList2));
                                    ToolUtils.safePut(jSONObject, "content_provider_delete_result_code", 0);
                                    iDownloadContentProviderCallback.onSuccess(jSONObject);
                                } else {
                                    TTDownloaderLogger.INSTANCE.innerLogD(DownloadClickIdManager.TAG, "realClearExpiredContentProvider", "执行了删除操作但是一行没被删掉");
                                    ToolUtils.safePut(jSONObject, "content_provider_delete_result_code", 3);
                                    iDownloadContentProviderCallback.onFail(jSONObject);
                                }
                            }
                            cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.close();
                            return;
                        }
                        ToolUtils.safePut(jSONObject, "no_record_in_content_provider", 1);
                        ToolUtils.safePut(jSONObject, "content_provider_record_clear_time", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
                        ToolUtils.safePut(jSONObject, "content_provider_delete_result_code", 1);
                        iDownloadContentProviderCallback.onFail(jSONObject);
                    } catch (SQLException e4) {
                        e = e4;
                    } catch (SecurityException e5) {
                        e = e5;
                    } catch (Exception e6) {
                        e = e6;
                        CatcherTrace.reportThrowable(e, "c.s.a.dow1.add1.DownloadClickIdManager$5", "ru", "java/lang/Exception", ProfileManager.VERSION);
                        TTDownloaderMonitor tTDownloaderMonitorInst3 = TTDownloaderMonitor.inst();
                        StringBuilder sb5 = StringBuilderCache.get();
                        sb5.append("throw other exception ");
                        sb5.append(e.getMessage());
                        tTDownloaderMonitorInst3.monitorException(false, e, StringBuilderCache.release(sb5));
                        ToolUtils.safePut(jSONObject, "content_provider_record_clear_time", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
                        ToolUtils.safePut(jSONObject, "content_provider_delete_result_code", 4);
                        ToolUtils.safePut(jSONObject, "content_provider_exception_info", e.getMessage());
                        iDownloadContentProviderCallback.onFail(jSONObject);
                    }
                } catch (SQLException e7) {
                    e = e7;
                } catch (SecurityException e8) {
                    e = e8;
                }
            }
        });
    }

    public boolean sendStickyBroadcast(AdDownloadModel adDownloadModel) {
        if (DownloadSettingUtils.getSetting(adDownloadModel).optInt("insert_click_id_by_sticky_broadcast", 0) == 0) {
            TTDownloaderLogger.INSTANCE.innerLogD(TAG, "sendStickyBroadcast", "粘性广播开关未开启");
            return false;
        }
        Context context = GlobalInfo.getContext();
        Intent intent = new Intent(EncryptionTools.encryptionAction(adDownloadModel.getPackageName()));
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("click_id", DownloadInsideHelper.getClickIdHeaderFromLogExtra(adDownloadModel.getLogExtra()));
            intent.putExtra("data", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
            context.sendStickyBroadcast(intent);
            return true;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.dow1.add1.DownloadClickIdManager", "sendStickyBroadcast", "org/json/JSONException", ProfileManager.VERSION);
            TTDownloaderLogger tTDownloaderLogger = TTDownloaderLogger.INSTANCE;
            String str = TAG;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("sendStickyBroadcast: ");
            sb.append(e.getMessage());
            tTDownloaderLogger.innerLogE(str, "sendStickyBroadcast", StringBuilderCache.release(sb));
            return true;
        }
    }

    public void insertByContentProvider(final AdDownloadModel adDownloadModel, final AdDownloadController adDownloadController, final IDownloadContentProviderCallback iDownloadContentProviderCallback, final NativeDownloadModel nativeDownloadModel) {
        final JSONObject jSONObject = new JSONObject();
        if (adDownloadModel == null) {
            ToolUtils.safePut(jSONObject, "content_provider_click_id_event_result", 1);
            AdEventHandler.getInstance().sendContentProviderClickIdEvent(jSONObject, nativeDownloadModel);
            return;
        }
        if (DownloadSettingUtils.getSetting(adDownloadModel).optInt("insert_click_id_by_content_provider", 0) == 0) {
            ToolUtils.safePut(jSONObject, "content_provider_click_id_event_result", 2);
            AdEventHandler.getInstance().sendContentProviderClickIdEvent(jSONObject, nativeDownloadModel);
            return;
        }
        final String clickIdHeaderFromLogExtra = DownloadInsideHelper.getClickIdHeaderFromLogExtra(adDownloadModel.getLogExtra());
        if (TextUtils.isEmpty(clickIdHeaderFromLogExtra)) {
            ToolUtils.safePut(jSONObject, "content_provider_click_id_event_result", 3);
            AdEventHandler.getInstance().sendContentProviderClickIdEvent(jSONObject, nativeDownloadModel);
            iDownloadContentProviderCallback.onFail(jSONObject);
            return;
        }
        ToolUtils.safePut(jSONObject, "click_id", clickIdHeaderFromLogExtra);
        if (TextUtils.isEmpty(adDownloadModel.getPackageName())) {
            ToolUtils.safePut(jSONObject, "content_provider_click_id_event_result", 4);
            AdEventHandler.getInstance().sendContentProviderClickIdEvent(jSONObject, nativeDownloadModel);
            iDownloadContentProviderCallback.onFail(jSONObject);
            return;
        }
        if (adDownloadModel.hasSendClickIdByContentProvider()) {
            ToolUtils.safePut(jSONObject, "content_provider_click_id_event_result", 6);
            AdEventHandler.getInstance().sendContentProviderClickIdEvent(jSONObject, nativeDownloadModel);
            iDownloadContentProviderCallback.onFail(jSONObject);
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(GlobalInfo.getContext().getPackageName());
        sb.append(".downloadlib.addownload.TTDownloaderProvider");
        final String strRelease = StringBuilderCache.release(sb);
        TTDownloaderLogger tTDownloaderLogger = TTDownloaderLogger.INSTANCE;
        String str = TAG;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("注入的authority信息为: ");
        sb2.append(strRelease);
        tTDownloaderLogger.innerLogD(str, "insertByContentProvider", StringBuilderCache.release(sb2));
        needInsertContentProvider(adDownloadModel, adDownloadController, strRelease, new IDownloadContentProviderCallback() { // from class: com.ss.android.downloadlib.addownload.DownloadClickIdManager.1
            @Override // com.ss.android.downloadlib.addownload.IDownloadContentProviderCallback
            public void onFail(JSONObject jSONObject2) throws JSONException {
                ToolUtils.safePut(jSONObject, "real_do_insert_sign", 1);
                DownloadClickIdManager.this.doInsertByContentProvider(adDownloadModel, adDownloadController, strRelease, clickIdHeaderFromLogExtra, iDownloadContentProviderCallback, jSONObject);
            }

            @Override // com.ss.android.downloadlib.addownload.IDownloadContentProviderCallback
            public void onSuccess(JSONObject jSONObject2) throws JSONException {
                if (!adDownloadModel.hasSendClickIdByContentProvider()) {
                    adDownloadModel.setHasSendClickIdByContentProvider(false);
                }
                TTDownloaderLogger.INSTANCE.innerLogD(DownloadClickIdManager.TAG, "insertByContentProvider", "注入过了，不做注入");
                ToolUtils.safePut(jSONObject, "content_provider_click_id_event_result", 6);
                AdEventHandler.getInstance().sendContentProviderClickIdEvent(jSONObject, nativeDownloadModel);
                iDownloadContentProviderCallback.onFail(jSONObject);
            }
        }, jSONObject);
    }

    private void needInsertContentProvider(AdDownloadModel adDownloadModel, AdDownloadController adDownloadController, String str, final IDownloadContentProviderCallback iDownloadContentProviderCallback, final JSONObject jSONObject) throws JSONException {
        String downloadUrl;
        if (adDownloadController.isEnableDownloadHandlerTaskKey() && !TextUtils.isEmpty(adDownloadModel.getDownloadHandlerTaskKey())) {
            downloadUrl = adDownloadModel.getDownloadHandlerTaskKey();
        } else {
            downloadUrl = adDownloadModel.getDownloadUrl();
        }
        final Uri uriGenerateContentUri = generateContentUri(str);
        ToolUtils.safePut(jSONObject, "query_content_uri", uriGenerateContentUri.toString());
        final String[] strArr = {"packageName", "clickId"};
        final String[] strArr2 = {downloadUrl};
        DownloadComponentManager.getInstance().submitCPUTask(new Runnable() { // from class: com.ss.android.downloadlib.addownload.DownloadClickIdManager.2
            public CallbackRunnable _d_p;

            public static int com_ss_android_downloadlib_addownload_DownloadClickIdManager$2_457879825_android_database_Cursor_getColumnIndex(Cursor cursor, String str2) {
                if (HeliosOptimize.shouldSkip(104503, cursor)) {
                    return cursor.getColumnIndex(str2);
                }
                Object[] objArr = {str2};
                if (HeliosOptimize.shouldSkip(104503, cursor, objArr)) {
                    return cursor.getColumnIndex(str2);
                }
                HeliosApiHook heliosApiHook = new HeliosApiHook();
                ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;)I");
                extraInfo.setHashTokenValue(457879825);
                extraInfo.psm = 0;
                Result resultPreInvoke = heliosApiHook.preInvoke(104503, "android/database/Cursor", "getColumnIndex", cursor, objArr, "int", extraInfo);
                if (resultPreInvoke.isIntercept()) {
                    heliosApiHook.postInvoke(104503, "android/database/Cursor", "getColumnIndex", cursor, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
                    return ((Integer) resultPreInvoke.getReturnValue()).intValue();
                }
                int columnIndex = cursor.getColumnIndex(str2);
                heliosApiHook.postInvoke(104503, "android/database/Cursor", "getColumnIndex", cursor, objArr, Integer.valueOf(columnIndex), extraInfo, true);
                return columnIndex;
            }

            /* JADX WARN: Not initialized variable reg: 3, insn: 0x00c8: IGET (r1 I:org.json.JSONObject) = (r3 I:com.ss.android.downloadlib.addownload.DownloadClickIdManager$2) (LINE:458952) com.ss.android.downloadlib.addownload.DownloadClickIdManager.2.val$extJson org.json.JSONObject, block:B:19:0x00a8 */
            /* JADX WARN: Not initialized variable reg: 3, insn: 0x0101: IGET (r2 I:org.json.JSONObject) = (r3 I:com.ss.android.downloadlib.addownload.DownloadClickIdManager$2) (LINE:459009) com.ss.android.downloadlib.addownload.DownloadClickIdManager.2.val$extJson org.json.JSONObject, block:B:22:0x00e3 */
            /* JADX WARN: Not initialized variable reg: 3, insn: 0x0145: IGET (r1 I:org.json.JSONObject) = (r3 I:com.ss.android.downloadlib.addownload.DownloadClickIdManager$2) (LINE:459077) com.ss.android.downloadlib.addownload.DownloadClickIdManager.2.val$extJson org.json.JSONObject, block:B:25:0x0127 */
            /* JADX WARN: Type inference failed for: r3v0, types: [com.ss.android.downloadlib.addownload.DownloadClickIdManager$2] */
            /* JADX WARN: Type inference failed for: r3v1, types: [com.ss.android.downloadlib.addownload.DownloadClickIdManager$2] */
            /* JADX WARN: Type inference failed for: r3v2, types: [com.ss.android.downloadlib.addownload.DownloadClickIdManager$2] */
            @Override // java.lang.Runnable
            public void run() throws JSONException {
                ?? r3;
                ?? r32;
                ?? r33;
                try {
                    Cursor cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query(DownloadClickIdManager.mResolver, uriGenerateContentUri, strArr, "downloadUrl = ?", strArr2, null);
                    if (cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query != null && cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.moveToFirst()) {
                        TTDownloaderLogger tTDownloaderLogger = TTDownloaderLogger.INSTANCE;
                        String str2 = DownloadClickIdManager.TAG;
                        tTDownloaderLogger.innerLogD(str2, "needInsertContentProvider", "查询到当前id对应的数据存在");
                        String string = cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getString(com_ss_android_downloadlib_addownload_DownloadClickIdManager$2_457879825_android_database_Cursor_getColumnIndex(cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query, "packageName"));
                        String string2 = cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getString(com_ss_android_downloadlib_addownload_DownloadClickIdManager$2_457879825_android_database_Cursor_getColumnIndex(cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query, "clickId"));
                        cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.close();
                        if (!TextUtils.isEmpty(string) && !TextUtils.isEmpty(string2)) {
                            tTDownloaderLogger.innerLogD(str2, "needInsertContentProvider", "查询到的clickId和packageName都不为空，不需要再做注入操作了");
                            iDownloadContentProviderCallback.onSuccess(jSONObject);
                            return;
                        } else {
                            tTDownloaderLogger.innerLogD(str2, "needInsertContentProvider", "有查询到当前id对应的数据，但是clickId或packageName为空，需要做注入操作");
                            ToolUtils.safePut(jSONObject, "get_query_invalid_data", 1);
                            ToolUtils.safePut(jSONObject, "whether_throw_exception_in_query", 0);
                            iDownloadContentProviderCallback.onFail(jSONObject);
                            return;
                        }
                    }
                    TTDownloaderLogger.INSTANCE.innerLogD(DownloadClickIdManager.TAG, "needInsertContentProvider", "没查询到当前id对应的数据，需要做注入操作");
                    ToolUtils.safePut(jSONObject, "get_query_invalid_data", 0);
                    ToolUtils.safePut(jSONObject, "whether_throw_exception_in_query", 0);
                    iDownloadContentProviderCallback.onFail(jSONObject);
                } catch (SQLException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.dow1.add1.DownloadClickIdManager$2", "ru", "android/database/SQLException", ProfileManager.VERSION);
                    TTDownloaderMonitor tTDownloaderMonitorInst = TTDownloaderMonitor.inst();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("throw sqlite exception ");
                    sb.append(e.getMessage());
                    tTDownloaderMonitorInst.monitorException(false, e, StringBuilderCache.release(sb));
                    ToolUtils.safePut(jSONObject, "whether_throw_sqlite_exception", 1);
                    ToolUtils.safePut(jSONObject, "whether_throw_exception_in_query", 1);
                    ToolUtils.safePut(jSONObject, "content_provider_exception_info", e.getMessage());
                    iDownloadContentProviderCallback.onFail(jSONObject);
                } catch (SecurityException e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.a.dow1.add1.DownloadClickIdManager$2", "ru", "java/lang/SecurityException", ProfileManager.VERSION);
                    TTDownloaderMonitor tTDownloaderMonitorInst2 = TTDownloaderMonitor.inst();
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("throw sqlite exception ");
                    sb2.append(e2.getMessage());
                    tTDownloaderMonitorInst2.monitorException(false, e2, StringBuilderCache.release(sb2));
                    ToolUtils.safePut(jSONObject, "whether_throw_exception_in_query", 1);
                    ToolUtils.safePut(jSONObject, "content_provider_exception_info", e2.getMessage());
                    iDownloadContentProviderCallback.onFail(jSONObject);
                } catch (Exception e3) {
                    CatcherTrace.reportThrowable(e3, "c.s.a.dow1.add1.DownloadClickIdManager$2", "ru", "java/lang/Exception", ProfileManager.VERSION);
                    TTDownloaderMonitor tTDownloaderMonitorInst3 = TTDownloaderMonitor.inst();
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("throw other exception ");
                    sb3.append(e3.getMessage());
                    tTDownloaderMonitorInst3.monitorException(false, e3, StringBuilderCache.release(sb3));
                    ToolUtils.safePut(jSONObject, "whether_throw_exception_in_query", 1);
                    ToolUtils.safePut(jSONObject, "content_provider_exception_info", e3.getMessage());
                    iDownloadContentProviderCallback.onFail(jSONObject);
                }
            }
        });
    }

    /* JADX WARN: Type inference failed for: r6v5, types: [com.ss.android.downloadlib.addownload.IDownloadContentProviderCallback, java.lang.Object, java.lang.String] */
    public void doInsertByContentProvider(AdDownloadModel adDownloadModel, AdDownloadController adDownloadController, String str, String str2, IDownloadContentProviderCallback iDownloadContentProviderCallback, JSONObject jSONObject) throws JSONException {
        TTDownloaderLogger tTDownloaderLogger = TTDownloaderLogger.INSTANCE;
        String str3 = TAG;
        tTDownloaderLogger.innerLogD(str3, "doInsertByContentProvider", "开始尝试注入");
        ContentValues contentValues = new ContentValues();
        contentValues.put("clickId", str2);
        contentValues.put("packageName", adDownloadModel.getPackageName());
        if (adDownloadController.isEnableDownloadHandlerTaskKey() && !TextUtils.isEmpty(adDownloadModel.getDownloadHandlerTaskKey())) {
            contentValues.put("downloadUrl", adDownloadModel.getDownloadHandlerTaskKey());
            ToolUtils.safePut(jSONObject, "whether_id_is_taskkey", 1);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("注入的taskkey版的downloadUrl为:");
            sb.append(adDownloadModel.getDownloadHandlerTaskKey());
            tTDownloaderLogger.innerLogD(str3, "doInsertByContentProvider", StringBuilderCache.release(sb));
        } else {
            contentValues.put("downloadUrl", adDownloadModel.getDownloadUrl());
            ToolUtils.safePut(jSONObject, "whether_id_is_taskkey", 0);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("注入的正常的downloadUrl为:");
            sb2.append(adDownloadModel.getDownloadUrl());
            tTDownloaderLogger.innerLogD(str3, "doInsertByContentProvider", StringBuilderCache.release(sb2));
        }
        contentValues.put("timestamp", Long.valueOf(System.currentTimeMillis()));
        long jCurrentTimeMillis = System.currentTimeMillis();
        ToolUtils.safePut(jSONObject, "do_insert_timestamp", Long.valueOf(jCurrentTimeMillis));
        Uri uriGenerateContentUri = generateContentUri(str);
        ?? string = uriGenerateContentUri.toString();
        ToolUtils.safePut(jSONObject, "insert_content_uri", string);
        try {
            Uri uriCom_ss_android_ugc_aweme_lancet_FileLancet_insert_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_insert = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_insert_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_insert(mResolver, uriGenerateContentUri, contentValues);
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("注入返回的结果为: ");
            sb3.append(uriCom_ss_android_ugc_aweme_lancet_FileLancet_insert_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_insert);
            tTDownloaderLogger.innerLogD(str3, "doInsertByContentProvider", StringBuilderCache.release(sb3));
            ToolUtils.safePut(jSONObject, "content_provider_insert_time", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
            if (uriCom_ss_android_ugc_aweme_lancet_FileLancet_insert_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_insert != null) {
                iDownloadContentProviderCallback.onSuccess(jSONObject);
            } else {
                ToolUtils.safePut(jSONObject, "whether_throw_exception_in_insert", 0);
                iDownloadContentProviderCallback.onFail(jSONObject);
            }
        } catch (SQLException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.dow1.add1.DownloadClickIdManager", "doInsertByContentProvider", "android/database/SQLException", ProfileManager.VERSION);
            TTDownloaderMonitor tTDownloaderMonitorInst = TTDownloaderMonitor.inst();
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("throw sqlite excrption ");
            sb4.append(e.getMessage());
            tTDownloaderMonitorInst.monitorException(false, e, StringBuilderCache.release(sb4));
            ToolUtils.safePut(jSONObject, "whether_throw_sqlite_exception", 1);
            ToolUtils.safePut(jSONObject, "whether_throw_exception_in_insert", 1);
            ToolUtils.safePut(jSONObject, "content_provider_exception_info", e.getMessage());
            string.onFail(jSONObject);
        } catch (SecurityException e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.dow1.add1.DownloadClickIdManager", "doInsertByContentProvider", "java/lang/SecurityException", ProfileManager.VERSION);
            TTDownloaderMonitor tTDownloaderMonitorInst2 = TTDownloaderMonitor.inst();
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("throw security excrption ");
            sb5.append(e2.getMessage());
            tTDownloaderMonitorInst2.monitorException(false, e2, StringBuilderCache.release(sb5));
            ToolUtils.safePut(jSONObject, "whether_throw_exception_in_insert", 1);
            ToolUtils.safePut(jSONObject, "content_provider_exception_info", e2.getMessage());
            string.onFail(jSONObject);
        } catch (Exception e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.dow1.add1.DownloadClickIdManager", "doInsertByContentProvider", "java/lang/Exception", ProfileManager.VERSION);
            TTDownloaderMonitor tTDownloaderMonitorInst3 = TTDownloaderMonitor.inst();
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append("throw other excrption ");
            sb6.append(e3.getMessage());
            tTDownloaderMonitorInst3.monitorException(false, e3, StringBuilderCache.release(sb6));
            ToolUtils.safePut(jSONObject, "whether_throw_exception_in_insert", 1);
            ToolUtils.safePut(jSONObject, "content_provider_exception_info", e3.getMessage());
            string.onFail(jSONObject);
        }
    }
}
