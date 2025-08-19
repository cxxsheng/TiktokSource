package com.ss.android.ugc.aweme.audio_metrics_impl;

import com.ss.android.ugc.aweme.audio_metrics_api.FeedAudioMetricsHelper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.external.plugin.IToolsFeedAudioMetricsDouyinHelper;
import com.ss.android.ugc.aweme.services.external.plugin.IVEPluginService;
import java.nio.ByteBuffer;
import kotlin.Unit;
import kotlin.jvm.functions.Function9;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class FeedAudioMetricsDouyinHelper implements FeedAudioMetricsHelper {
    public static volatile FeedAudioMetricsDouyinHelper LIZJ;
    public final IToolsFeedAudioMetricsDouyinHelper LIZIZ;

    public static FeedAudioMetricsDouyinHelper LIZ() {
        if (LIZJ == null) {
            synchronized (FeedAudioMetricsDouyinHelper.class) {
                if (LIZJ == null) {
                    LIZJ = new FeedAudioMetricsDouyinHelper();
                }
            }
        }
        return LIZJ;
    }

    @Override // com.ss.android.ugc.aweme.audio_metrics_api.FeedAudioMetricsHelper
    public final void checkAudioClose() {
        IToolsFeedAudioMetricsDouyinHelper iToolsFeedAudioMetricsDouyinHelper = this.LIZIZ;
        if (iToolsFeedAudioMetricsDouyinHelper != null) {
            iToolsFeedAudioMetricsDouyinHelper.checkAudioClose();
        }
    }

    public FeedAudioMetricsDouyinHelper() {
        IToolsFeedAudioMetricsDouyinHelper toolsFeedAudioMetricsDouyinHelper;
        IVEPluginService iVEPluginServiceVePluginService;
        IExternalService orNull = IExternalService.Companion.getOrNull();
        if (orNull != null && (iVEPluginServiceVePluginService = orNull.vePluginService()) != null) {
            toolsFeedAudioMetricsDouyinHelper = iVEPluginServiceVePluginService.getToolsFeedAudioMetricsDouyinHelper((FeedAudioMetricsDouyinHelper$toolsFeedAudioMetricsDouyinHelper$1) new Function9<Aweme, String, Integer, Integer, Long, Integer, Integer, Float, String, Unit>() { // from class: com.ss.android.ugc.aweme.audio_metrics_impl.FeedAudioMetricsDouyinHelper$toolsFeedAudioMetricsDouyinHelper$1
                /* JADX WARN: Removed duplicated region for block: B:24:0x00be  */
                /* JADX WARN: Removed duplicated region for block: B:27:0x00d1 A[Catch: Exception -> 0x032f, TryCatch #0 {Exception -> 0x032f, blocks: (B:5:0x0050, B:8:0x006c, B:11:0x0074, B:13:0x0088, B:14:0x0090, B:25:0x00c0, B:27:0x00d1, B:28:0x00d5, B:34:0x00e1, B:36:0x00ec, B:38:0x00f2, B:39:0x00f6, B:41:0x011c, B:42:0x0121, B:44:0x0179, B:45:0x017d, B:47:0x0187, B:49:0x0190, B:50:0x019d, B:52:0x01a5, B:53:0x01b2, B:55:0x01b8, B:56:0x01c6, B:57:0x0215, B:58:0x022e, B:60:0x0234, B:62:0x0242, B:64:0x0252, B:66:0x025a, B:70:0x0274, B:71:0x0278, B:84:0x02b2, B:94:0x02d3, B:95:0x0302, B:97:0x0308, B:93:0x02ce, B:81:0x02a8, B:73:0x0289, B:22:0x00b6, B:85:0x02b6, B:87:0x02bc, B:89:0x02c4, B:75:0x0294, B:77:0x029a, B:79:0x02a2, B:16:0x00a2, B:18:0x00a8, B:20:0x00b0), top: B:102:0x0050, inners: #1, #2, #3 }] */
                /* JADX WARN: Removed duplicated region for block: B:30:0x00db  */
                /* JADX WARN: Removed duplicated region for block: B:31:0x00dc  */
                /* JADX WARN: Removed duplicated region for block: B:33:0x00e0  */
                /* JADX WARN: Removed duplicated region for block: B:41:0x011c A[Catch: Exception -> 0x032f, TryCatch #0 {Exception -> 0x032f, blocks: (B:5:0x0050, B:8:0x006c, B:11:0x0074, B:13:0x0088, B:14:0x0090, B:25:0x00c0, B:27:0x00d1, B:28:0x00d5, B:34:0x00e1, B:36:0x00ec, B:38:0x00f2, B:39:0x00f6, B:41:0x011c, B:42:0x0121, B:44:0x0179, B:45:0x017d, B:47:0x0187, B:49:0x0190, B:50:0x019d, B:52:0x01a5, B:53:0x01b2, B:55:0x01b8, B:56:0x01c6, B:57:0x0215, B:58:0x022e, B:60:0x0234, B:62:0x0242, B:64:0x0252, B:66:0x025a, B:70:0x0274, B:71:0x0278, B:84:0x02b2, B:94:0x02d3, B:95:0x0302, B:97:0x0308, B:93:0x02ce, B:81:0x02a8, B:73:0x0289, B:22:0x00b6, B:85:0x02b6, B:87:0x02bc, B:89:0x02c4, B:75:0x0294, B:77:0x029a, B:79:0x02a2, B:16:0x00a2, B:18:0x00a8, B:20:0x00b0), top: B:102:0x0050, inners: #1, #2, #3 }] */
                /* JADX WARN: Removed duplicated region for block: B:44:0x0179 A[Catch: Exception -> 0x032f, TryCatch #0 {Exception -> 0x032f, blocks: (B:5:0x0050, B:8:0x006c, B:11:0x0074, B:13:0x0088, B:14:0x0090, B:25:0x00c0, B:27:0x00d1, B:28:0x00d5, B:34:0x00e1, B:36:0x00ec, B:38:0x00f2, B:39:0x00f6, B:41:0x011c, B:42:0x0121, B:44:0x0179, B:45:0x017d, B:47:0x0187, B:49:0x0190, B:50:0x019d, B:52:0x01a5, B:53:0x01b2, B:55:0x01b8, B:56:0x01c6, B:57:0x0215, B:58:0x022e, B:60:0x0234, B:62:0x0242, B:64:0x0252, B:66:0x025a, B:70:0x0274, B:71:0x0278, B:84:0x02b2, B:94:0x02d3, B:95:0x0302, B:97:0x0308, B:93:0x02ce, B:81:0x02a8, B:73:0x0289, B:22:0x00b6, B:85:0x02b6, B:87:0x02bc, B:89:0x02c4, B:75:0x0294, B:77:0x029a, B:79:0x02a2, B:16:0x00a2, B:18:0x00a8, B:20:0x00b0), top: B:102:0x0050, inners: #1, #2, #3 }] */
                /* JADX WARN: Removed duplicated region for block: B:47:0x0187 A[Catch: Exception -> 0x032f, TryCatch #0 {Exception -> 0x032f, blocks: (B:5:0x0050, B:8:0x006c, B:11:0x0074, B:13:0x0088, B:14:0x0090, B:25:0x00c0, B:27:0x00d1, B:28:0x00d5, B:34:0x00e1, B:36:0x00ec, B:38:0x00f2, B:39:0x00f6, B:41:0x011c, B:42:0x0121, B:44:0x0179, B:45:0x017d, B:47:0x0187, B:49:0x0190, B:50:0x019d, B:52:0x01a5, B:53:0x01b2, B:55:0x01b8, B:56:0x01c6, B:57:0x0215, B:58:0x022e, B:60:0x0234, B:62:0x0242, B:64:0x0252, B:66:0x025a, B:70:0x0274, B:71:0x0278, B:84:0x02b2, B:94:0x02d3, B:95:0x0302, B:97:0x0308, B:93:0x02ce, B:81:0x02a8, B:73:0x0289, B:22:0x00b6, B:85:0x02b6, B:87:0x02bc, B:89:0x02c4, B:75:0x0294, B:77:0x029a, B:79:0x02a2, B:16:0x00a2, B:18:0x00a8, B:20:0x00b0), top: B:102:0x0050, inners: #1, #2, #3 }] */
                /* JADX WARN: Removed duplicated region for block: B:60:0x0234 A[Catch: Exception -> 0x032f, TryCatch #0 {Exception -> 0x032f, blocks: (B:5:0x0050, B:8:0x006c, B:11:0x0074, B:13:0x0088, B:14:0x0090, B:25:0x00c0, B:27:0x00d1, B:28:0x00d5, B:34:0x00e1, B:36:0x00ec, B:38:0x00f2, B:39:0x00f6, B:41:0x011c, B:42:0x0121, B:44:0x0179, B:45:0x017d, B:47:0x0187, B:49:0x0190, B:50:0x019d, B:52:0x01a5, B:53:0x01b2, B:55:0x01b8, B:56:0x01c6, B:57:0x0215, B:58:0x022e, B:60:0x0234, B:62:0x0242, B:64:0x0252, B:66:0x025a, B:70:0x0274, B:71:0x0278, B:84:0x02b2, B:94:0x02d3, B:95:0x0302, B:97:0x0308, B:93:0x02ce, B:81:0x02a8, B:73:0x0289, B:22:0x00b6, B:85:0x02b6, B:87:0x02bc, B:89:0x02c4, B:75:0x0294, B:77:0x029a, B:79:0x02a2, B:16:0x00a2, B:18:0x00a8, B:20:0x00b0), top: B:102:0x0050, inners: #1, #2, #3 }] */
                /* JADX WARN: Removed duplicated region for block: B:72:0x0286  */
                /* JADX WARN: Removed duplicated region for block: B:73:0x0289 A[Catch: Exception -> 0x032f, TryCatch #0 {Exception -> 0x032f, blocks: (B:5:0x0050, B:8:0x006c, B:11:0x0074, B:13:0x0088, B:14:0x0090, B:25:0x00c0, B:27:0x00d1, B:28:0x00d5, B:34:0x00e1, B:36:0x00ec, B:38:0x00f2, B:39:0x00f6, B:41:0x011c, B:42:0x0121, B:44:0x0179, B:45:0x017d, B:47:0x0187, B:49:0x0190, B:50:0x019d, B:52:0x01a5, B:53:0x01b2, B:55:0x01b8, B:56:0x01c6, B:57:0x0215, B:58:0x022e, B:60:0x0234, B:62:0x0242, B:64:0x0252, B:66:0x025a, B:70:0x0274, B:71:0x0278, B:84:0x02b2, B:94:0x02d3, B:95:0x0302, B:97:0x0308, B:93:0x02ce, B:81:0x02a8, B:73:0x0289, B:22:0x00b6, B:85:0x02b6, B:87:0x02bc, B:89:0x02c4, B:75:0x0294, B:77:0x029a, B:79:0x02a2, B:16:0x00a2, B:18:0x00a8, B:20:0x00b0), top: B:102:0x0050, inners: #1, #2, #3 }] */
                /* JADX WARN: Removed duplicated region for block: B:74:0x0290  */
                /* JADX WARN: Removed duplicated region for block: B:83:0x02b0  */
                /* JADX WARN: Removed duplicated region for block: B:87:0x02bc A[Catch: Exception -> 0x02cd, TryCatch #1 {Exception -> 0x02cd, blocks: (B:85:0x02b6, B:87:0x02bc, B:89:0x02c4), top: B:104:0x02b6, outer: #0 }] */
                /* JADX WARN: Removed duplicated region for block: B:91:0x02ca  */
                /* JADX WARN: Removed duplicated region for block: B:97:0x0308 A[Catch: Exception -> 0x032f, LOOP:1: B:95:0x0302->B:97:0x0308, LOOP_END, TRY_LEAVE, TryCatch #0 {Exception -> 0x032f, blocks: (B:5:0x0050, B:8:0x006c, B:11:0x0074, B:13:0x0088, B:14:0x0090, B:25:0x00c0, B:27:0x00d1, B:28:0x00d5, B:34:0x00e1, B:36:0x00ec, B:38:0x00f2, B:39:0x00f6, B:41:0x011c, B:42:0x0121, B:44:0x0179, B:45:0x017d, B:47:0x0187, B:49:0x0190, B:50:0x019d, B:52:0x01a5, B:53:0x01b2, B:55:0x01b8, B:56:0x01c6, B:57:0x0215, B:58:0x022e, B:60:0x0234, B:62:0x0242, B:64:0x0252, B:66:0x025a, B:70:0x0274, B:71:0x0278, B:84:0x02b2, B:94:0x02d3, B:95:0x0302, B:97:0x0308, B:93:0x02ce, B:81:0x02a8, B:73:0x0289, B:22:0x00b6, B:85:0x02b6, B:87:0x02bc, B:89:0x02c4, B:75:0x0294, B:77:0x029a, B:79:0x02a2, B:16:0x00a2, B:18:0x00a8, B:20:0x00b0), top: B:102:0x0050, inners: #1, #2, #3 }] */
                @Override // kotlin.jvm.functions.Function9
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public /* bridge */ /* synthetic */ kotlin.Unit invoke(com.ss.android.ugc.aweme.feed.model.Aweme r21, java.lang.String r22, java.lang.Integer r23, java.lang.Integer r24, java.lang.Long r25, java.lang.Integer r26, java.lang.Integer r27, java.lang.Float r28, java.lang.String r29) {
                    /*
                        Method dump skipped, instructions count: 826
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.audio_metrics_impl.FeedAudioMetricsDouyinHelper$toolsFeedAudioMetricsDouyinHelper$1.invoke(java.lang.Object, java.lang.Object, java.lang.Object, java.lang.Object, java.lang.Object, java.lang.Object, java.lang.Object, java.lang.Object, java.lang.Object):java.lang.Object");
                }
            });
        } else {
            toolsFeedAudioMetricsDouyinHelper = null;
        }
        this.LIZIZ = toolsFeedAudioMetricsDouyinHelper;
    }

    @Override // com.ss.android.ugc.aweme.audio_metrics_api.FeedAudioMetricsHelper
    public final void checkAudioCloseAndReport(String str) {
        IToolsFeedAudioMetricsDouyinHelper iToolsFeedAudioMetricsDouyinHelper = this.LIZIZ;
        if (iToolsFeedAudioMetricsDouyinHelper != null) {
            iToolsFeedAudioMetricsDouyinHelper.checkAudioCloseAndReport(str);
        }
    }

    @Override // com.ss.android.ugc.aweme.audio_metrics_api.FeedAudioMetricsHelper
    public final boolean checkSwitchOpenOnce(Aweme aweme) {
        IToolsFeedAudioMetricsDouyinHelper iToolsFeedAudioMetricsDouyinHelper = this.LIZIZ;
        if (iToolsFeedAudioMetricsDouyinHelper != null) {
            return iToolsFeedAudioMetricsDouyinHelper.checkSwitchOpenOnce(aweme);
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.audio_metrics_api.FeedAudioMetricsHelper
    public final void checkAudioProcess(String str, ByteBuffer[] inout, int i, long j) {
        Intrinsics.checkNotNullParameter(inout, "inout");
        IToolsFeedAudioMetricsDouyinHelper iToolsFeedAudioMetricsDouyinHelper = this.LIZIZ;
        if (iToolsFeedAudioMetricsDouyinHelper != null) {
            iToolsFeedAudioMetricsDouyinHelper.checkAudioProcess(str, inout, i, j);
        }
    }

    @Override // com.ss.android.ugc.aweme.audio_metrics_api.FeedAudioMetricsHelper
    public final void checkAudioOpen(int i, int i2, int i3, int i4, Aweme aweme, String str) {
        IToolsFeedAudioMetricsDouyinHelper iToolsFeedAudioMetricsDouyinHelper = this.LIZIZ;
        if (iToolsFeedAudioMetricsDouyinHelper != null) {
            iToolsFeedAudioMetricsDouyinHelper.checkAudioOpen(i, i2, i3, i4, aweme, str);
        }
    }
}
