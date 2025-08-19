package com.tt.miniapp.msg.onUserCaptureScreen;

import android.database.ContentObserver;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.bdp.app.miniapp.core.AppContextManager;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.appbase.service.protocol.forebackground.ForeBackgroundService;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.util.DevicesUtil;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpContextService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import com.tt.miniapp.msg.onUserCaptureScreen.TakeScreenshotManager;
import java.util.Iterator;

/* loaded from: classes3.dex */
public class MediaContentObserver extends ContentObserver {
    public AsyncContext _async_context;
    public String lastScreenShotPath;
    public Uri mContentUri;
    public TakeScreenshotManager.TakeScreenshotObserver mObserver;

    /* renamed from: com_tt_miniapp_msg_onUserCaptureScreen_MediaContentObserver_-1198212283_android_database_Cursor_getColumnIndex, reason: not valid java name */
    public static int m1062xb3a4ba1d(Cursor cursor, String str) {
        if (HeliosOptimize.shouldSkip(104503, cursor)) {
            return cursor.getColumnIndex(str);
        }
        Object[] objArr = {str};
        if (HeliosOptimize.shouldSkip(104503, cursor, objArr)) {
            return cursor.getColumnIndex(str);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;)I");
        extraInfo.setHashTokenValue(-1198212283);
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

    @Override // android.database.ContentObserver
    public void onChange(boolean z) {
        boolean zReplay = CallbackContextCarrier.replay(this._async_context);
        try {
            com_tt_miniapp_msg_onUserCaptureScreen_MediaContentObserver_fork_by_transmit_onChange(z);
        } finally {
            CallbackContextCarrier.restore(zReplay);
        }
    }

    public void com_tt_miniapp_msg_onUserCaptureScreen_MediaContentObserver_fork_by_transmit_onChange(boolean z) {
        super.onChange(z);
        if (DebugUtil.DEBUGLOG) {
            BdpLogger.d("MediaContentObserver", "onChange mContentUri:", this.mContentUri, "selfChange:", Boolean.valueOf(z));
        }
        handleMediaContentChange(this.mContentUri);
    }

    private void handleMediaContentChange(Uri uri) {
        Iterator<BdpAppContext> it = AppContextManager.getAllAppContext().iterator();
        boolean z = false;
        while (it.hasNext()) {
            if (!((ForeBackgroundService) it.next().getService(ForeBackgroundService.class)).isBackground()) {
                z = true;
            }
        }
        if (!z) {
            BdpLogger.i("MediaContentObserver", "current not miniapp foreground,should not query album");
            return;
        }
        Cursor cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query = null;
        try {
            try {
                if (Build.VERSION.SDK_INT >= 26) {
                    Bundle bundle = new Bundle();
                    bundle.putInt("android:query-arg-limit", 1);
                    bundle.putString("android:query-arg-sql-sort-order", "date_added desc");
                    cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_query(((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication().getContentResolver(), uri, TakeScreenshotManager.MEDIA_PROJECTIONS, bundle, null);
                } else {
                    cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query(((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication().getContentResolver(), uri, TakeScreenshotManager.MEDIA_PROJECTIONS, null, null, "date_added desc limit 1");
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.tt.m.ms.onu.med18", "hmedcon2cha", "java/lang/Exception", ProfileManager.VERSION);
                BdpLogger.e("MediaContentObserver", "handleMediaContentChange fail", e);
                if (0 == 0 || cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.isClosed()) {
                    return;
                }
            }
            if (cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query == null) {
                BdpLogger.i("MediaContentObserver", "handleMediaContentChange cursor == null");
                if (cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query != null && !cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.isClosed()) {
                    cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.close();
                    return;
                }
                return;
            }
            if (!cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.moveToFirst()) {
                BdpLogger.i("MediaContentObserver", "handleMediaContentChange !cursor.moveToFirst()");
                if (!cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.isClosed()) {
                    cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.close();
                    return;
                }
                return;
            }
            handleMediaRowData(cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getString(m1062xb3a4ba1d(cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query, "_data")), cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getLong(m1062xb3a4ba1d(cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query, "datetaken")));
            if (cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.isClosed()) {
                return;
            }
            cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.close();
        } catch (Throwable th) {
            if (0 != 0 && !cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.isClosed()) {
                cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.close();
            }
            throw th;
        }
    }

    public MediaContentObserver(Uri uri, TakeScreenshotManager.TakeScreenshotObserver takeScreenshotObserver) {
        super(null);
        this.mContentUri = uri;
        this.mObserver = takeScreenshotObserver;
    }

    private boolean checkScreenShot(String str, long j) {
        String lowerCase = str.toLowerCase();
        for (String str2 : TakeScreenshotManager.KEYWORDS) {
            if (lowerCase.contains(str2)) {
                return true;
            }
        }
        if (DevicesUtil.isHuawei() && lowerCase.contains("/dcim/camera/")) {
            for (String str3 : TakeScreenshotManager.CAMERA_SNAPSHOT_KEYWORDS) {
                if (lowerCase.contains(str3)) {
                    return true;
                }
            }
        }
        return false;
    }

    private void handleMediaRowData(String str, long j) {
        if (TextUtils.equals(str, this.lastScreenShotPath)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("same screen shot file, ignore!!!  path = ");
            sb.append(str);
            BdpLogger.i("MediaContentObserver", StringBuilderCache.release(sb));
            return;
        }
        if (checkScreenShot(str, j)) {
            this.lastScreenShotPath = str;
            TakeScreenshotManager.TakeScreenshotObserver takeScreenshotObserver = this.mObserver;
            if (takeScreenshotObserver != null) {
                takeScreenshotObserver.onUserCaptureScreen(str, j);
                if (DebugUtil.DEBUGLOG) {
                    BdpLogger.d("MediaContentObserver", "handleMediaRowData data:", str, "dateTaken:", Long.valueOf(j));
                    return;
                }
                return;
            }
            return;
        }
        if (!DebugUtil.DEBUGLOG) {
            return;
        }
        BdpLogger.d("MediaContentObserver", "Not screenshot event data:", str);
    }
}
