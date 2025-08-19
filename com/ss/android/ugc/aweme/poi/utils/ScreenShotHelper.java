package com.ss.android.ugc.aweme.poi.utils;

import X.C0H3U;
import X.C1002310c54;
import X.C441760HDv;
import X.C441790HDy;
import X.InterfaceC1490310omA;
import android.content.ContentResolver;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.provider.MediaStore;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.DeviceUtils;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.ALambdaS894S0100000_10;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes3.dex */
public final class ScreenShotHelper {
    public static final String[] LIZ = {"tmp.png"};
    public static final String[] LIZIZ = {"screenshot", "screen_shot", "screen-shot", "screen shot", "screencapture", "screen_capture", "screen-capture", "screen capture", "screencap", "screen_cap", "screen-cap", "screen cap", "截屏", "截屏录屏"};
    public static final C0H3U LIZJ;
    public static final C441790HDy LIZLLL;
    public static final AtomicBoolean LJ;
    public static final CopyOnWriteArrayList<WeakReference<InterfaceC1490310omA>> LJFF;

    public static void LIZLLL(ContentResolver contentResolver, C441790HDy c441790HDy) {
        if (HeliosOptimize.shouldSkip(100601, contentResolver)) {
            contentResolver.unregisterContentObserver(c441790HDy);
            return;
        }
        Object[] objArr = {c441790HDy};
        if (HeliosOptimize.shouldSkip(100601, contentResolver, objArr)) {
            contentResolver.unregisterContentObserver(c441790HDy);
            return;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/database/ContentObserver;)V");
        extraInfo.setHashTokenValue(-1091986041);
        extraInfo.psm = 0;
        if (heliosApiHook.preInvoke(100601, "android/content/ContentResolver", "unregisterContentObserver", contentResolver, objArr, "void", extraInfo).isIntercept()) {
            return;
        }
        contentResolver.unregisterContentObserver(c441790HDy);
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [X.0H3U] */
    static {
        final Uri INTERNAL_CONTENT_URI = MediaStore.Images.Media.INTERNAL_CONTENT_URI;
        Intrinsics.checkNotNullExpressionValue(INTERNAL_CONTENT_URI, "INTERNAL_CONTENT_URI");
        LIZJ = new C441790HDy(INTERNAL_CONTENT_URI) { // from class: X.0H3U
            public AsyncContext _async_context;

            public static int LJ(Cursor cursor, String str) {
                if (HeliosOptimize.shouldSkip(104503, cursor)) {
                    return cursor.getColumnIndex(str);
                }
                Object[] objArr = {str};
                if (HeliosOptimize.shouldSkip(104503, cursor, objArr)) {
                    return cursor.getColumnIndex(str);
                }
                HeliosApiHook heliosApiHook = new HeliosApiHook();
                ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;)I");
                extraInfo.setHashTokenValue(-933778177);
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

            @Override // X.C441790HDy
            public final void LIZLLL() {
                boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                try {
                    LJFF();
                } finally {
                    CallbackContextCarrier.restore(zReplay);
                }
            }

            public final void LJFF() throws Throwable {
                this.LIZIZ = System.currentTimeMillis();
                Cursor cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query(AppContextManager.INSTANCE.getApplicationContext().getContentResolver(), this.LIZ, new String[]{"_data", "date_added"}, null, null, "date_modified desc");
                if (cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query != null) {
                    Throwable th = null;
                    try {
                        int count = cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getCount();
                        if (this.LIZJ >= count) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("onChange: modify or delete. lastCount=");
                            sb.append(this.LIZJ);
                            sb.append(" curCount=");
                            sb.append(count);
                            CrashlyticsWrapper.log(4, "ScreenShotObserver", StringBuilderCache.release(sb));
                            this.LIZJ = count;
                        } else {
                            this.LIZJ = count;
                            if (!cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.moveToFirst()) {
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("onChange: move2first failed! lastCount=");
                                sb2.append(this.LIZJ);
                                sb2.append(" curCount=");
                                sb2.append(count);
                                CrashlyticsWrapper.log(5, "ScreenShotObserver", StringBuilderCache.release(sb2));
                            } else {
                                int iLJ = LJ(cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query, "date_added");
                                int iLJ2 = LJ(cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query, "_data");
                                long j = cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getLong(iLJ);
                                String string = cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getString(iLJ2);
                                Intrinsics.checkNotNull(string);
                                LIZJ(j, string, string);
                            }
                        }
                        CloseableKt.closeFinally(cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query, null);
                    } catch (Throwable th2) {
                        try {
                            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.p.ut.int121", "com_ss_android_ugc_aweme_poi_utils_InternalScreenShotObserver_fork_by_transmit_onChange", "java/lang/Throwable", ProfileManager.VERSION);
                        } catch (Throwable th3) {
                            th = th3;
                        }
                        try {
                            throw th2;
                        } catch (Throwable th4) {
                            th = th4;
                            th = th2;
                            CloseableKt.closeFinally(cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query, th);
                            throw th;
                        }
                    }
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(INTERNAL_CONTENT_URI);
                Intrinsics.checkNotNullParameter(INTERNAL_CONTENT_URI, "uri");
            }
        };
        Uri EXTERNAL_CONTENT_URI = MediaStore.Images.Media.EXTERNAL_CONTENT_URI;
        Intrinsics.checkNotNullExpressionValue(EXTERNAL_CONTENT_URI, "EXTERNAL_CONTENT_URI");
        LIZLLL = new C441790HDy(EXTERNAL_CONTENT_URI);
        LJ = new AtomicBoolean(false);
        LJFF = new CopyOnWriteArrayList<>();
    }

    public static boolean LIZJ(String filePath) {
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        Locale ROOT = Locale.ROOT;
        Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
        String lowerCase = filePath.toLowerCase(ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        for (String str : LIZIZ) {
            if (StringsKt__StringsKt.contains$default((CharSequence) lowerCase, (CharSequence) str, false, 2, (Object) null)) {
                return true;
            }
        }
        if (DeviceUtils.isHuawei() && StringsKt__StringsKt.contains$default((CharSequence) filePath, (CharSequence) "/dcim/camera/", false, 2, (Object) null)) {
            for (String str2 : LIZ) {
                if (StringsKt__StringsKt.contains$default((CharSequence) lowerCase, (CharSequence) str2, false, 2, (Object) null)) {
                    return true;
                }
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onChange: match path failed! path=");
        sb.append(filePath);
        CrashlyticsWrapper.log(5, "ScreenShotObserver", StringBuilderCache.release(sb));
        return false;
    }

    public static void LJ(InterfaceC1490310omA listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        CopyOnWriteArrayList<WeakReference<InterfaceC1490310omA>> copyOnWriteArrayList = LJFF;
        ALambdaS894S0100000_10 aLambdaS894S0100000_10 = new ALambdaS894S0100000_10(listener, 24);
        Intrinsics.checkNotNullParameter(copyOnWriteArrayList, "<this>");
        Iterator<WeakReference<InterfaceC1490310omA>> it = copyOnWriteArrayList.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            WeakReference<InterfaceC1490310omA> next = it.next();
            if (((Boolean) aLambdaS894S0100000_10.invoke(next)).booleanValue()) {
                copyOnWriteArrayList.remove(next);
            }
        }
        if (LJFF.size() == 0 && LJ.get()) {
            Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
            try {
                LIZLLL(applicationContext.getContentResolver(), LIZJ);
                LIZLLL(applicationContext.getContentResolver(), LIZLLL);
                kotlin.Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.p.ut.scr32", "unregscrcapobs1", "java/lang/Throwable", ProfileManager.VERSION);
                kotlin.Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
            LJ.set(false);
        }
    }

    public static void LIZ(InterfaceC1490310omA listener) {
        boolean z;
        Object objCreateFailure;
        InterfaceC1490310omA interfaceC1490310omA;
        Intrinsics.checkNotNullParameter(listener, "listener");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("addScreenCaptureObserver = ");
        sb.append(listener.getClass().getName());
        CrashlyticsWrapper.log(5, "ScreenShotHelper", StringBuilderCache.release(sb));
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("listener", listener.getClass().getName());
        eventMapBuilderNewBuilder.appendParam("local_life", "0");
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        C1002310c54.LIZJ("poi_screenshot_add_observer", mapBuilder);
        SettingsManager settingsManager = SettingsManager.getInstance();
        ScreenShotModel screenShotModel = C441760HDv.LIZ;
        ScreenShotModel screenShotModel2 = (ScreenShotModel) settingsManager.getValueSafely("poi_screenshot_share_settings", ScreenShotModel.class, screenShotModel);
        if (screenShotModel2 != null) {
            screenShotModel = screenShotModel2;
        }
        if (screenShotModel.getDisableScreenshotObserver()) {
            CrashlyticsWrapper.log(4, "ScreenShotHelper", "register content observer failed! Disable by poi_screenshot_share_settings");
        } else if (!LJ.get()) {
            if (Build.VERSION.SDK_INT > 28) {
                z = true;
            } else {
                z = false;
            }
            Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
            try {
                LIZIZ(applicationContext.getContentResolver(), MediaStore.Images.Media.INTERNAL_CONTENT_URI, z, LIZJ);
                LIZIZ(applicationContext.getContentResolver(), MediaStore.Images.Media.EXTERNAL_CONTENT_URI, z, LIZLLL);
                objCreateFailure = Unit.INSTANCE;
                kotlin.Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.p.ut.scr32", "regscrcapobs1", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                kotlin.Result.m1866constructorimpl(objCreateFailure);
            }
            Throwable thM1869exceptionOrNullimpl = kotlin.Result.m1869exceptionOrNullimpl(objCreateFailure);
            if (thM1869exceptionOrNullimpl != null) {
                CrashlyticsWrapper.log(6, "ScreenShotHelper", "register content observer failed! " + thM1869exceptionOrNullimpl.getMessage());
            }
            LJ.set(true);
        }
        Iterator<WeakReference<InterfaceC1490310omA>> it = LJFF.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            WeakReference<InterfaceC1490310omA> next = it.next();
            if (next != null) {
                interfaceC1490310omA = next.get();
            } else {
                interfaceC1490310omA = null;
            }
            if (Intrinsics.areEqual(interfaceC1490310omA, listener)) {
                return;
            }
        }
        LJFF.add(new WeakReference<>(listener));
    }

    public static void LIZIZ(ContentResolver contentResolver, Uri uri, boolean z, C441790HDy c441790HDy) {
        if (c441790HDy != null) {
            CallbackContextCarrier.captureAndSet(c441790HDy);
        }
        if (!HeliosOptimize.shouldSkip(100600, contentResolver)) {
            Object[] objArr = {uri, Boolean.valueOf(z), c441790HDy};
            if (!HeliosOptimize.shouldSkip(100600, contentResolver, objArr)) {
                HeliosApiHook heliosApiHook = new HeliosApiHook();
                ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/net/Uri;ZLandroid/database/ContentObserver;)V");
                extraInfo.setHashTokenValue(1047778432);
                extraInfo.psm = 0;
                if (heliosApiHook.preInvoke(100600, "android/content/ContentResolver", "registerContentObserver", contentResolver, objArr, "void", extraInfo).isIntercept()) {
                    return;
                }
            }
        }
        contentResolver.registerContentObserver(uri, z, c441790HDy);
    }
}
