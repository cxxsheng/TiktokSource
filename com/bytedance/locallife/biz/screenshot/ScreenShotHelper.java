package com.bytedance.locallife.biz.screenshot;

import X.C0H4H;
import X.C1015280cPz;
import X.C1909230zfq;
import X.C441770HDw;
import X.C441800HDz;
import X.InterfaceC1490310omA;
import X.InterfaceC1918020zu1;
import X.InterfaceC2160508Rs;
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
import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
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
    public static final C0H4H LIZJ;
    public static final C441800HDz LIZLLL;
    public static final AtomicBoolean LJ;
    public static final CopyOnWriteArrayList<WeakReference<InterfaceC1490310omA>> LJFF;

    public static void LIZLLL(ContentResolver contentResolver, C441800HDz c441800HDz) {
        if (HeliosOptimize.shouldSkip(100601, contentResolver)) {
            contentResolver.unregisterContentObserver(c441800HDz);
            return;
        }
        Object[] objArr = {c441800HDz};
        if (HeliosOptimize.shouldSkip(100601, contentResolver, objArr)) {
            contentResolver.unregisterContentObserver(c441800HDz);
            return;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/database/ContentObserver;)V");
        extraInfo.setHashTokenValue(1984833040);
        extraInfo.psm = 0;
        if (heliosApiHook.preInvoke(100601, "android/content/ContentResolver", "unregisterContentObserver", contentResolver, objArr, "void", extraInfo).isIntercept()) {
            return;
        }
        contentResolver.unregisterContentObserver(c441800HDz);
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [X.0H4H] */
    static {
        final Uri INTERNAL_CONTENT_URI = MediaStore.Images.Media.INTERNAL_CONTENT_URI;
        Intrinsics.checkNotNullExpressionValue(INTERNAL_CONTENT_URI, "INTERNAL_CONTENT_URI");
        LIZJ = new C441800HDz(INTERNAL_CONTENT_URI) { // from class: X.0H4H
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
                extraInfo.setHashTokenValue(1973616337);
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

            @Override // X.C441800HDz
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
                Cursor cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query(HostServiceUtilsKt.LJJII().getApplicationContext().getContentResolver(), this.LIZ, new String[]{"_data", "date_added"}, null, null, "date_modified desc");
                if (cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query != null) {
                    Throwable th = null;
                    try {
                        int count = cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getCount();
                        if (this.LIZJ >= count) {
                            InterfaceC1918020zu1 interfaceC1918020zu1LIZ = HostServiceUtilsKt.LIZ();
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("onChange: modify or delete. lastCount=");
                            sb.append(this.LIZJ);
                            sb.append(" curCount=");
                            sb.append(count);
                            interfaceC1918020zu1LIZ.log(4, "ScreenShotObserver", StringBuilderCache.release(sb));
                            this.LIZJ = count;
                        } else {
                            this.LIZJ = count;
                            if (!cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.moveToFirst()) {
                                InterfaceC1918020zu1 interfaceC1918020zu1LIZ2 = HostServiceUtilsKt.LIZ();
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("onChange: move2first failed! lastCount=");
                                sb2.append(this.LIZJ);
                                sb2.append(" curCount=");
                                sb2.append(count);
                                interfaceC1918020zu1LIZ2.log(5, "ScreenShotObserver", StringBuilderCache.release(sb2));
                            } else {
                                int iLJ = LJ(cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query, "date_added");
                                int iLJ2 = LJ(cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query, "_data");
                                long j = cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getLong(iLJ);
                                String relativePath = cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getString(iLJ2);
                                Intrinsics.checkNotNullExpressionValue(relativePath, "relativePath");
                                LIZJ(j, relativePath, relativePath);
                            }
                        }
                        CloseableKt.closeFinally(cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query, null);
                    } catch (Throwable th2) {
                        try {
                            CatcherTrace.reportThrowable(th2, "c.b.lo.biz.scr.int121", "com_bytedance_locallife_biz_screenshot_InternalScreenShotObserver_fork_by_transmit_onChange", "java/lang/Throwable", ProfileManager.VERSION);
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
        LIZLLL = new C441800HDz(EXTERNAL_CONTENT_URI);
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
        InterfaceC1918020zu1 interfaceC1918020zu1LIZ = HostServiceUtilsKt.LIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onChange: match path failed! path=");
        sb.append(filePath);
        interfaceC1918020zu1LIZ.log(5, "ScreenShotObserver", StringBuilderCache.release(sb));
        return false;
    }

    public static void LJ(InterfaceC1490310omA listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        CopyOnWriteArrayList<WeakReference<InterfaceC1490310omA>> copyOnWriteArrayList = LJFF;
        ALambdaS894S0100000_10 aLambdaS894S0100000_10 = new ALambdaS894S0100000_10(listener, 15);
        Intrinsics.checkNotNullParameter(copyOnWriteArrayList, "<this>");
        Iterator<WeakReference<InterfaceC1490310omA>> it = copyOnWriteArrayList.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "this.iterator()");
        while (it.hasNext()) {
            WeakReference<InterfaceC1490310omA> next = it.next();
            if (((Boolean) aLambdaS894S0100000_10.invoke(next)).booleanValue()) {
                copyOnWriteArrayList.remove(next);
            }
        }
        if (LJFF.size() == 0 && LJ.get()) {
            Context applicationContext = HostServiceUtilsKt.LJJII().getApplicationContext();
            try {
                LIZLLL(applicationContext.getContentResolver(), LIZJ);
                LIZLLL(applicationContext.getContentResolver(), LIZLLL);
                kotlin.Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.lo.biz.scr.scr32", "unregscrcapobs1", "java/lang/Throwable", ProfileManager.VERSION);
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
        InterfaceC1918020zu1 interfaceC1918020zu1LIZ = HostServiceUtilsKt.LIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("local life addScreenCaptureObserver = ");
        sb.append(listener.getClass().getName());
        interfaceC1918020zu1LIZ.log(5, "ScreenShotObserver", StringBuilderCache.release(sb));
        C1909230zfq c1909230zfq = new C1909230zfq();
        c1909230zfq.LJ("listener", listener.getClass().getName());
        c1909230zfq.LJ("local_life", ProfileManager.VERSION);
        Map<String, String> map = c1909230zfq.LIZ;
        Intrinsics.checkNotNullExpressionValue(map, "newBuilder()\n           …               .builder()");
        C1015280cPz.LIZJ("poi_screenshot_add_observer", map);
        InterfaceC2160508Rs interfaceC2160508RsLJJJJLI = HostServiceUtilsKt.LJJJJLI();
        ScreenShotModel screenShotModel = C441770HDw.LIZ;
        ScreenShotModel screenShotModel2 = (ScreenShotModel) interfaceC2160508RsLJJJJLI.LIZ(ScreenShotModel.class, screenShotModel, "poi_screenshot_share_settings");
        if (screenShotModel2 != null) {
            screenShotModel = screenShotModel2;
        }
        if (screenShotModel.getDisableScreenshotObserver()) {
            HostServiceUtilsKt.LIZ().log(4, "ScreenShotHelper", "register content observer failed! Disable by poi_screenshot_share_settings");
        } else if (!LJ.get()) {
            if (Build.VERSION.SDK_INT > 28) {
                z = true;
            } else {
                z = false;
            }
            Context applicationContext = HostServiceUtilsKt.LJJII().getApplicationContext();
            try {
                LIZIZ(applicationContext.getContentResolver(), MediaStore.Images.Media.INTERNAL_CONTENT_URI, z, LIZJ);
                LIZIZ(applicationContext.getContentResolver(), MediaStore.Images.Media.EXTERNAL_CONTENT_URI, z, LIZLLL);
                objCreateFailure = Unit.INSTANCE;
                kotlin.Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.lo.biz.scr.scr32", "regscrcapobs1", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                kotlin.Result.m1866constructorimpl(objCreateFailure);
            }
            Throwable thM1869exceptionOrNullimpl = kotlin.Result.m1869exceptionOrNullimpl(objCreateFailure);
            if (thM1869exceptionOrNullimpl != null) {
                InterfaceC1918020zu1 interfaceC1918020zu1LIZ2 = HostServiceUtilsKt.LIZ();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("register content observer failed! ");
                sb2.append(thM1869exceptionOrNullimpl.getMessage());
                interfaceC1918020zu1LIZ2.log(6, "ScreenShotHelper", StringBuilderCache.release(sb2));
            }
            LJ.set(true);
        }
        Iterator<WeakReference<InterfaceC1490310omA>> it = LJFF.iterator();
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

    public static void LIZIZ(ContentResolver contentResolver, Uri uri, boolean z, C441800HDz c441800HDz) {
        if (c441800HDz != null) {
            CallbackContextCarrier.captureAndSet(c441800HDz);
        }
        if (!HeliosOptimize.shouldSkip(100600, contentResolver)) {
            Object[] objArr = {uri, Boolean.valueOf(z), c441800HDz};
            if (!HeliosOptimize.shouldSkip(100600, contentResolver, objArr)) {
                HeliosApiHook heliosApiHook = new HeliosApiHook();
                ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/net/Uri;ZLandroid/database/ContentObserver;)V");
                extraInfo.setHashTokenValue(-170369783);
                extraInfo.psm = 0;
                if (heliosApiHook.preInvoke(100600, "android/content/ContentResolver", "registerContentObserver", contentResolver, objArr, "void", extraInfo).isIntercept()) {
                    return;
                }
            }
        }
        contentResolver.registerContentObserver(uri, z, c441800HDz);
    }
}
