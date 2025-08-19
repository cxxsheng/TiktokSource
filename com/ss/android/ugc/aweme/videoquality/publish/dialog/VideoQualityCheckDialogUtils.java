package com.ss.android.ugc.aweme.videoquality.publish.dialog;

import X.C2268221DjV;
import X.C2317371Fga;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.common.applog.AppLog;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS113S1000000_18;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class VideoQualityCheckDialogUtils {
    public static final /* synthetic */ int LIZ = 0;

    public static void LJ(String content) {
        Intrinsics.checkNotNullParameter(content, "content");
        ALambdaS113S1000000_18 aLambdaS113S1000000_18 = new ALambdaS113S1000000_18(content, 8);
        StringBuilder sb = StringBuilderCache.get();
        sb.append((char) 12304);
        sb.append("图集");
        sb.append("场景】发布作品画质异常");
        String strRelease = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("uid: ");
        sb2.append(C2317371Fga.LJIJI.getCurrentUserID());
        sb2.append("\ndid: ");
        sb2.append(AppLog.getServerDeviceId());
        sb2.append('\n');
        sb2.append((String) aLambdaS113S1000000_18.invoke());
        sb2.append('\n');
        C2268221DjV.LIZ().LJLIIL().LIZ(AppContextManager.INSTANCE.getApplicationContext(), strRelease, StringBuilderCache.release(sb2));
    }

    public static void LIZLLL(final String str, final String str2, final String str3, final String str4, final boolean z) {
        new Function0<String>() { // from class: com.ss.android.ugc.aweme.videoquality.publish.dialog.VideoQualityCheckDialogUtils$showFallbackDialog$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ String invoke() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("视频Id: ");
                sb.append(str);
                sb.append("\n是否开启高清按钮: ");
                sb.append(z);
                sb.append("\n合成基准分辨率: ");
                sb.append(str2);
                sb.append("\n合成预期分辨率: ");
                sb.append(str3);
                sb.append("\n合成文件实际分辨率: ");
                sb.append(str4);
                return StringBuilderCache.release(sb);
            }
        };
    }

    public static void LIZIZ(final String str, final String str2, final String str3, final String str4, final String str5, final boolean z) {
        new Function0<String>() { // from class: com.ss.android.ugc.aweme.videoquality.publish.dialog.VideoQualityCheckDialogUtils$showClassicDialog$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ String invoke() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("视频Id: ");
                sb.append(str);
                sb.append("\n是否开启高清按钮: ");
                sb.append(z);
                sb.append("\n预览分辨率: ");
                sb.append(str2);
                sb.append("\n合成基准分辨率: ");
                sb.append(str3);
                sb.append("\n合成预期分辨率: ");
                sb.append(str4);
                sb.append("\n合成文件实际分辨率: ");
                sb.append(str5);
                return StringBuilderCache.release(sb);
            }
        };
    }

    public static void LIZJ(final String str, final String str2, final String str3, final String str4, final String str5, final String str6, final boolean z) {
        new Function0<String>() { // from class: com.ss.android.ugc.aweme.videoquality.publish.dialog.VideoQualityCheckDialogUtils$showCutsameDialog$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ String invoke() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("视频Id: ");
                sb.append(str);
                sb.append("\n是否开启高清按钮: ");
                sb.append(z);
                sb.append("\n模板分辨率: ");
                sb.append(str2);
                sb.append("\n预览分辨率: ");
                sb.append(str3);
                sb.append("\n合成基准分辨率: ");
                sb.append(str4);
                sb.append("\n合成预期分辨率: ");
                sb.append(str5);
                sb.append("\n合成文件实际分辨率: ");
                sb.append(str6);
                return StringBuilderCache.release(sb);
            }
        };
    }

    public static void LJFF(final String str, final boolean z, final boolean z2, final boolean z3, final String str2, final String str3, final String str4, final String str5) {
        new Function0<String>() { // from class: com.ss.android.ugc.aweme.videoquality.publish.dialog.VideoQualityCheckDialogUtils$showRecordDialog$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ String invoke() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("视频Id: ");
                sb.append(str);
                sb.append("\n是否省略二次编码: ");
                sb.append(z);
                sb.append("\n是否开启高清按钮: ");
                sb.append(z2);
                sb.append("\n是否为多段视频: ");
                sb.append(z3);
                sb.append("\n原始素材分辨率: ");
                sb.append(str2);
                sb.append("\n合成基准分辨率: ");
                sb.append(str3);
                sb.append("\n合成预期分辨率: ");
                sb.append(str4);
                sb.append("\n合成文件实际分辨率: ");
                sb.append(str5);
                return StringBuilderCache.release(sb);
            }
        };
    }

    public static void LIZ(final String str, final boolean z, final boolean z2, final String str2, final String str3, final String str4, final String str5, final String str6, final String str7) {
        new Function0<String>() { // from class: com.ss.android.ugc.aweme.videoquality.publish.dialog.VideoQualityCheckDialogUtils$showCanvasDialog$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ String invoke() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("视频Id: ");
                sb.append(str);
                sb.append("\n是否开启高清按钮: ");
                sb.append(z);
                sb.append("\n是否来自拍摄: ");
                sb.append(z2);
                sb.append("\n原始素材分辨率: ");
                sb.append(str2);
                sb.append("\n压缩后素材分辨率: ");
                sb.append(str3);
                sb.append("\n最终选中的素材分辨率: ");
                sb.append(str4);
                sb.append("\n合成基准分辨率: ");
                sb.append(str5);
                sb.append("\n合成预期分辨率: ");
                sb.append(str6);
                sb.append("\n合成文件实际分辨率: ");
                sb.append(str7);
                return StringBuilderCache.release(sb);
            }
        };
    }

    public static void LJI(final String str, final boolean z, final boolean z2, final boolean z3, final boolean z4, final String str2, final String str3, final String str4, final String str5, final String str6) {
        new Function0<String>() { // from class: com.ss.android.ugc.aweme.videoquality.publish.dialog.VideoQualityCheckDialogUtils$showUploadDialog$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ String invoke() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("视频Id: ");
                sb.append(str);
                sb.append("\n是否为快速导入: ");
                sb.append(z);
                sb.append("\n是否省略二次编码: ");
                sb.append(z2);
                sb.append("\n是否开启高清按钮: ");
                sb.append(z3);
                sb.append("\n是否为多段视频: ");
                sb.append(z4);
                sb.append("\n原始素材分辨率: ");
                sb.append(str2);
                sb.append("\n原始素材导入压缩后分辨率: ");
                sb.append(str3);
                sb.append("\n合成基准分辨率: ");
                sb.append(str4);
                sb.append("\n合成预期分辨率: ");
                sb.append(str5);
                sb.append("\n合成文件实际分辨率: ");
                sb.append(str6);
                return StringBuilderCache.release(sb);
            }
        };
    }
}
