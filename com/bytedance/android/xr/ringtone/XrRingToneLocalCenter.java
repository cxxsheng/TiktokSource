package com.bytedance.android.xr.ringtone;

import X.C1822620xQ9;
import X.C2259771DQe;
import X.InterfaceC20148213ll;
import android.os.Build;
import com.GlobalProxyLancet;
import com.bytedance.android.xferrari.context.XQContext;
import com.bytedance.android.xr.business.ab.XrEnableToneRingLocalPlayExp;
import com.bytedance.android.xr.log.XrRtcLogger;
import com.bytedance.android.xr.xrsdk_api.model.RingToneInfoData;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.Hive;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.music.new_model.MusicBuzModel;
import com.ss.android.ugc.aweme.music.service.IMusicServiceV2;
import com.ss.android.ugc.aweme.shortvideo.model.MusicWaveBean;
import com.ss.android.ugc.music_legacy.DownloadException;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.io.File;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.attribute.BasicFileAttributes;
import java.util.Comparator;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class XrRingToneLocalCenter {
    public static final int LIZ = ((Number) XrEnableToneRingLocalPlayExp.LIZ.getValue()).intValue();
    public static final String LIZIZ;
    public static final String LIZJ;

    static {
        StringBuilder sb = StringBuilderCache.get();
        XQContext xQContext = XQContext.INSTANCE;
        sb.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(xQContext.getContextSecurity()).getPath());
        sb.append("/XrRinging/outerRing/my");
        LIZIZ = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(xQContext.getContextSecurity()).getPath());
        sb2.append("/XrRinging/outerRing/other");
        LIZJ = StringBuilderCache.release(sb2);
    }

    public static void LIZLLL(long j) {
        File[] fileArrListFiles;
        if (((Number) XrEnableToneRingLocalPlayExp.LIZ.getValue()).intValue() > 0 && (fileArrListFiles = new File(LIZIZ).listFiles()) != null) {
            for (File file : fileArrListFiles) {
                if (!Intrinsics.areEqual(file.getName(), String.valueOf(j))) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
                }
            }
        }
    }

    public static void LIZJ(File file) {
        int length;
        int i;
        try {
            File[] fileArrListFiles = file.listFiles();
            if (fileArrListFiles == null || (length = fileArrListFiles.length) <= (i = LIZ)) {
                return;
            }
            int i2 = length - i;
            if (Build.VERSION.SDK_INT >= 26 && fileArrListFiles.length > 1) {
                ArraysKt___ArraysJvmKt.sortWith(fileArrListFiles, new Comparator() { // from class: X.0HtB
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // java.util.Comparator
                    public final int compare(T t2, T t3) {
                        return ComparisonsKt__ComparisonsKt.compareValues(Long.valueOf(Files.readAttributes(((File) t2).toPath(), BasicFileAttributes.class, new LinkOption[0]).lastAccessTime().toMillis()), Long.valueOf(Files.readAttributes(((File) t3).toPath(), BasicFileAttributes.class, new LinkOption[0]).lastAccessTime().toMillis()));
                    }
                });
            }
            Iterator it = ArraysKt___ArraysKt.take(fileArrListFiles, i2).iterator();
            while (it.hasNext()) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete((File) it.next());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.x.ringtone.XrRingToneLocalCenter", "tryClearMoreFile", "java/lang/Exception", ProfileManager.VERSION);
            XrRtcLogger.LIZ.LJFF("XrRingToneLocalCenter", "tryClearMoreFile: ", e);
        }
    }

    public static void LJ(final RingToneInfoData ringToneInfoData) {
        Music music;
        if (((Number) XrEnableToneRingLocalPlayExp.LIZ.getValue()).intValue() <= 0 || ringToneInfoData == null || (music = ringToneInfoData.getMusic()) == null) {
            return;
        }
        final long musicId = ringToneInfoData.getMusicId();
        if (musicId <= 0) {
            return;
        }
        final boolean zIsMy = ringToneInfoData.isMy();
        MusicBuzModel.Companion.getClass();
        MusicBuzModel musicBuzModelLIZ = C2259771DQe.LIZ(music);
        Hive.INSTANCE.getClass();
        IMusicServiceV2 iMusicServiceV2 = (IMusicServiceV2) Hive.LIZIZ(IMusicServiceV2.class);
        if (iMusicServiceV2 == null) {
            return;
        }
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("tryDownloadRingTone: musicId->");
        sb.append(musicId);
        xrRtcLogger.LJI("XrRingToneLocalCenter", StringBuilderCache.release(sb));
        iMusicServiceV2.LJJII(musicBuzModelLIZ, false, new InterfaceC20148213ll() { // from class: com.bytedance.android.xr.ringtone.XrRingToneLocalCenter$tryDownloadRingTone$1
            @Override // X.InterfaceC20148213ll
            public final void onCancel() {
            }

            @Override // X.InterfaceC20148213ll
            public final void onProgress(int i) {
            }

            @Override // X.InterfaceC20148213ll
            public final void onStart() {
                XrRtcLogger xrRtcLogger2 = XrRtcLogger.LIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("tryDownloadRingTone onStart: ");
                sb2.append(musicId);
                xrRtcLogger2.LJI("XrRingToneLocalCenter", StringBuilderCache.release(sb2));
            }

            @Override // X.InterfaceC20148213ll
            public final void LIZIZ(DownloadException error) {
                Intrinsics.checkNotNullParameter(error, "error");
                XrRtcLogger xrRtcLogger2 = XrRtcLogger.LIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("tryDownloadRingTone onFailed:  musicId->");
                sb2.append(musicId);
                sb2.append(" ,reason->");
                sb2.append(error.getMessage());
                xrRtcLogger2.LJI("XrRingToneLocalCenter", StringBuilderCache.release(sb2));
                int i = XrRingToneLocalCenter.LIZ;
                long j = musicId;
                boolean z = zIsMy;
                String errorMsg = error.getErrorMsg();
                if (errorMsg == null) {
                    errorMsg = "";
                }
                XrRingToneLocalCenter.LIZIZ(j, errorMsg, false, z);
            }

            @Override // X.InterfaceC20148213ll
            public final void LIZ(final String musicFile, MusicWaveBean musicWaveBean) {
                Intrinsics.checkNotNullParameter(musicFile, "musicFile");
                final boolean z = zIsMy;
                final RingToneInfoData ringToneInfoData2 = ringToneInfoData;
                final long j = musicId;
                C1822620xQ9.LIZJ(new Function0<Unit>() { // from class: com.bytedance.android.xr.ringtone.XrRingToneLocalCenter$tryDownloadRingTone$1$onSuccess$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Unit invoke() {
                        String str;
                        String str2 = "";
                        try {
                            if (z) {
                                str = XrRingToneLocalCenter.LIZIZ;
                            } else {
                                str = XrRingToneLocalCenter.LIZJ;
                            }
                            File file = new File(str);
                            file.mkdirs();
                            FilesKt.copyTo$default(new File(musicFile), new File(XrRingToneLocalCenter.LIZ(j, ringToneInfoData2.isMy())), true, 0, 4, null);
                            XrRtcLogger xrRtcLogger2 = XrRtcLogger.LIZ;
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("tryDownloadRingTone onSuccess:  musicId->");
                            sb2.append(j);
                            sb2.append(" ,");
                            sb2.append(musicFile);
                            xrRtcLogger2.LJI("XrRingToneLocalCenter", StringBuilderCache.release(sb2));
                            XrRingToneLocalCenter.LIZIZ(j, "", true, z);
                            XrRingToneLocalCenter.LIZJ(file);
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.a.x.ringtone.XrRingToneLocalCenter$tryDownloadRingTone$1$onSuccess$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                            int i = XrRingToneLocalCenter.LIZ;
                            long j2 = j;
                            boolean z2 = z;
                            String message = e.getMessage();
                            if (message != null) {
                                str2 = message;
                            }
                            XrRingToneLocalCenter.LIZIZ(j2, str2, false, z2);
                        }
                        return Unit.INSTANCE;
                    }
                });
            }
        });
    }

    public static String LIZ(long j, boolean z) {
        StringBuilder sb;
        String str;
        if (z) {
            sb = StringBuilderCache.get();
            str = LIZIZ;
        } else {
            sb = StringBuilderCache.get();
            str = LIZJ;
        }
        sb.append(str);
        sb.append('/');
        sb.append(j);
        return StringBuilderCache.release(sb);
    }

    public static void LIZIZ(long j, String str, boolean z, boolean z2) {
        String str2;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        String str3 = ProfileManager.VERSION;
        if (!z) {
            str2 = "0";
        } else {
            str2 = ProfileManager.VERSION;
        }
        eventMapBuilderNewBuilder.appendParam("is_success", str2);
        eventMapBuilderNewBuilder.appendParam(MiPushCommandMessage.KEY_REASON, str);
        eventMapBuilderNewBuilder.appendParam("music_id", String.valueOf(j));
        if (!z2) {
            str3 = "0";
        }
        eventMapBuilderNewBuilder.appendParam("is_my", str3);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("xr_ringtone_download_event", eventMapBuilderNewBuilder.builder(), "com.bytedance.android.xr.ringtone.XrRingToneLocalCenter", "com.bytedance.android.xr.ringtone.XrRingToneLocalCenter", "logDownloadEvent", "(JZZLjava/lang/String;)V", "0");
    }
}
