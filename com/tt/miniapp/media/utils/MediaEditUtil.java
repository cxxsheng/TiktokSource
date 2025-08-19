package com.tt.miniapp.media.utils;

import android.media.MediaMetadataRetriever;
import android.text.TextUtils;
import android.util.Size;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.bdpbase.util.CharacterUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapp.media.MediaSupport;
import com.tt.miniapp.media.base.MediaEditListener;
import com.tt.miniapp.media.base.MediaEditParams;
import com.tt.miniapphost.monitor.AppBrandMonitor;
import com.xiaomi.mipush.sdk.Constants;
import java.io.File;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public class MediaEditUtil {
    public static boolean cancelEdit(int i) {
        return MediaSupport.getInstance().cancel(i);
    }

    public static int getMediaDuration(String str) {
        if (TextUtils.isEmpty(str)) {
            return 0;
        }
        try {
            MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
            mediaMetadataRetriever.setDataSource(str);
            return Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata(mediaMetadataRetriever, 9)).intValue();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.med.ut.med13", "gmeddu", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e("MediaEditUtil", "", e);
            return 0;
        }
    }

    public static String createDefaultOutput(String str) {
        String strRelease;
        if (TextUtils.isEmpty(str)) {
            return CharacterUtils.empty();
        }
        File file = new File(str);
        String name = file.getName();
        int iLastIndexOf = name.lastIndexOf(".");
        if (iLastIndexOf > 0) {
            name = name.substring(0, iLastIndexOf);
        }
        if (name.indexOf("-edited") > 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(name);
            sb.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
            sb.append(System.currentTimeMillis());
            sb.append(".mp4");
            strRelease = StringBuilderCache.release(sb);
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(name);
            sb2.append("-edited");
            sb2.append(".mp4");
            strRelease = StringBuilderCache.release(sb2);
        }
        return new File(file.getParentFile(), strRelease).getAbsolutePath();
    }

    public static Size getVideoSize(String str) throws IllegalArgumentException {
        try {
            MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
            mediaMetadataRetriever.setDataSource(str);
            String strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata(mediaMetadataRetriever, 18);
            String strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata(mediaMetadataRetriever, 19);
            if (Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata(mediaMetadataRetriever, 24)).intValue() == 90) {
                return new Size(Integer.valueOf(strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata2).intValue(), Integer.valueOf(strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata).intValue());
            }
            return new Size(Integer.valueOf(strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata).intValue(), Integer.valueOf(strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata2).intValue());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.med.ut.med13", "gvisi", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e("MediaEditUtil", "", e);
            return null;
        }
    }

    public static void monitorEditStatus(BdpAppContext bdpAppContext, int i, long j) throws JSONException {
        int i2;
        if (i != -1007) {
            if (i != -1005) {
                if (i != 0) {
                    if (i != -1001) {
                        if (i != -1000) {
                            i2 = -2001;
                        } else {
                            i2 = -2003;
                        }
                    } else {
                        i2 = -2000;
                    }
                } else {
                    i2 = 0;
                }
            } else {
                i2 = -2002;
            }
        } else {
            i2 = -2004;
        }
        JSONObject jSONObject = new JSONObject();
        if (j > 0) {
            try {
                jSONObject.put("duration", j);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.tt.m.med.ut.med13", "moedsta", "org/json/JSONException", ProfileManager.VERSION);
                BdpLogger.e("MediaEditUtil", "", e);
            }
        }
        AppBrandMonitor.statusRate(bdpAppContext, null, null, "mp_vesdk_edit", i2, jSONObject);
    }

    public static int addAudioTrack(String str, String str2, MediaEditParams.AudioElement[] audioElementArr, MediaEditListener mediaEditListener) {
        if (TextUtils.isEmpty(str)) {
            if (mediaEditListener != null) {
                mediaEditListener.onFail(-1001, "empty videoPath");
            }
            return -1001;
        }
        if (audioElementArr != null && audioElementArr.length > 0) {
            if (TextUtils.isEmpty(str2)) {
                str2 = createDefaultOutput(str);
            }
            MediaEditParams.Builder builder = new MediaEditParams.Builder();
            builder.addVideoElement(new MediaEditParams.VideoElement(str, 0, -1, 1.0f));
            builder.outputPath(str2);
            Size videoSize = getVideoSize(str);
            if (videoSize != null) {
                builder.outputSize(videoSize);
            }
            for (MediaEditParams.AudioElement audioElement : audioElementArr) {
                if (audioElement != null) {
                    builder.addAudioElement(audioElement);
                }
            }
            return MediaSupport.getInstance().edit(builder.build(), mediaEditListener);
        }
        if (mediaEditListener != null) {
            mediaEditListener.onFail(-1001, "audioParams is invalid");
        }
        return -1001;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x004a A[PHI: r2
      0x004a: PHI (r2v1 int) = (r2v0 int), (r2v2 int) binds: [B:25:0x0047, B:23:0x0042] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int preEdit(java.lang.String r8, java.lang.String r9, int[] r10, float r11, java.lang.String r12, com.tt.miniapp.media.base.MediaEditListener r13) throws java.lang.IllegalArgumentException {
        /*
            boolean r0 = android.text.TextUtils.isEmpty(r8)
            if (r0 == 0) goto L10
            r1 = -1001(0xfffffffffffffc17, float:NaN)
            if (r13 == 0) goto Lf
            java.lang.String r0 = "empty source videoPath"
            r13.onFail(r1, r0)
        Lf:
            return r1
        L10:
            boolean r0 = android.text.TextUtils.isEmpty(r9)
            if (r0 == 0) goto L1a
            java.lang.String r9 = createDefaultOutput(r8)
        L1a:
            if (r10 == 0) goto L1f
            int r0 = r10.length
            if (r0 != 0) goto L25
        L1f:
            r0 = 2
            int[] r10 = new int[r0]
            r10 = {x0076: FILL_ARRAY_DATA , data: [0, -1} // fill-array
        L25:
            com.tt.miniapp.media.base.MediaEditParams$Builder r6 = new com.tt.miniapp.media.base.MediaEditParams$Builder
            r6.<init>()
            r6.outputPath(r9)
            int r7 = r10.length
            r0 = r7 & 1
            if (r0 == 0) goto L34
            int r7 = r7 + (-1)
        L34:
            r5 = 0
            r4 = 0
            r3 = 0
        L37:
            if (r4 >= r7) goto L55
            r2 = r10[r4]
            int r0 = r4 + 1
            r1 = r10[r0]
            if (r2 >= 0) goto L47
            r2 = 0
        L42:
            if (r1 != 0) goto L4a
        L44:
            int r4 = r4 + 2
            goto L37
        L47:
            if (r2 != 0) goto L4a
            goto L42
        L4a:
            int r3 = r3 + 1
            com.tt.miniapp.media.base.MediaEditParams$VideoElement r0 = new com.tt.miniapp.media.base.MediaEditParams$VideoElement
            r0.<init>(r8, r2, r1, r11)
            r6.addVideoElement(r0)
            goto L44
        L55:
            int r0 = r3 + (-1)
            if (r5 >= r0) goto L5f
            r6.addTransition(r12)
            int r5 = r5 + 1
            goto L55
        L5f:
            android.util.Size r0 = getVideoSize(r8)
            if (r0 == 0) goto L68
            r6.outputSize(r0)
        L68:
            com.tt.miniapp.media.base.MediaEditParams r1 = r6.build()
            com.tt.miniapp.media.MediaSupport r0 = com.tt.miniapp.media.MediaSupport.getInstance()
            int r0 = r0.edit(r1, r13)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tt.miniapp.media.utils.MediaEditUtil.preEdit(java.lang.String, java.lang.String, int[], float, java.lang.String, com.tt.miniapp.media.base.MediaEditListener):int");
    }
}
