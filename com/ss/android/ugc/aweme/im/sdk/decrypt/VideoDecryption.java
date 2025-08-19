package com.ss.android.ugc.aweme.im.sdk.decrypt;

import X.C0HQ8;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.utils.ToolsServiceHelper;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.io.File;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class VideoDecryption {
    public static final String LIZ;
    public static final String LIZIZ;

    static {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(AppContextManager.INSTANCE.getApplicationContext()).getAbsolutePath());
        String str = File.separator;
        sb.append(str);
        sb.append("im_save_picture_temp");
        sb.append(str);
        LIZ = StringBuilderCache.release(sb);
        LIZIZ = ".mp4";
    }

    public static void LIZ(Context context, final String inputPath, final String outputPath, final String decryptKey, final Function1 onComplete) {
        Intrinsics.checkNotNullParameter(inputPath, "inputPath");
        Intrinsics.checkNotNullParameter(outputPath, "outputPath");
        Intrinsics.checkNotNullParameter(decryptKey, "decryptKey");
        Intrinsics.checkNotNullParameter(onComplete, "onComplete");
        IExternalService iExternalServiceLIZ = ToolsServiceHelper.LIZ();
        if (iExternalServiceLIZ != null) {
            iExternalServiceLIZ.imService().decryptVideo(inputPath, outputPath, decryptKey, new VideoDecryption$decryptVideo$decryptVideo$1(onComplete), new VideoDecryption$decryptVideo$decryptVideo$2(onComplete));
        } else {
            ToolsServiceHelper.LJFF(true, context, new Function1<IExternalService, Unit>() { // from class: com.ss.android.ugc.aweme.im.sdk.decrypt.VideoDecryption$decryptVideo$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(IExternalService iExternalService) {
                    IExternalService it = iExternalService;
                    Intrinsics.checkNotNullParameter(it, "it");
                    Function1<Pair<Boolean, String>, Unit> function1 = onComplete;
                    String str = inputPath;
                    String str2 = outputPath;
                    String str3 = decryptKey;
                    String str4 = VideoDecryption.LIZ;
                    it.imService().decryptVideo(str, str2, str3, new VideoDecryption$decryptVideo$decryptVideo$1(function1), new VideoDecryption$decryptVideo$decryptVideo$2(function1));
                    return Unit.INSTANCE;
                }
            }, new ALambdaS832S0100000_1(onComplete, (Function1<? super Boolean, Unit>) 317));
        }
    }

    public static void LIZJ(Context context, final String inputPath, final String outputPath, final String decryptKey, final Function0 onComplete, final Function1 onError) {
        Intrinsics.checkNotNullParameter(inputPath, "inputPath");
        Intrinsics.checkNotNullParameter(outputPath, "outputPath");
        Intrinsics.checkNotNullParameter(decryptKey, "decryptKey");
        Intrinsics.checkNotNullParameter(onComplete, "onComplete");
        Intrinsics.checkNotNullParameter(onError, "onError");
        IExternalService iExternalServiceLIZ = ToolsServiceHelper.LIZ();
        if (iExternalServiceLIZ != null) {
            LIZIZ(iExternalServiceLIZ, inputPath, outputPath, decryptKey, onComplete, onError);
        } else {
            ToolsServiceHelper.LJFF(true, context, new Function1<IExternalService, Unit>() { // from class: com.ss.android.ugc.aweme.im.sdk.decrypt.VideoDecryption$decryptVideoNew$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(IExternalService iExternalService) {
                    IExternalService it = iExternalService;
                    Intrinsics.checkNotNullParameter(it, "it");
                    String str = VideoDecryption.LIZ;
                    VideoDecryption.LIZIZ(it, inputPath, outputPath, decryptKey, onComplete, onError);
                    return Unit.INSTANCE;
                }
            }, new ALambdaS832S0100000_1(onError, (Function1<? super Boolean, Unit>) 318));
        }
    }

    public static void LIZIZ(IExternalService iExternalService, String str, final String str2, String str3, final Function0 function0, final Function1 function1) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam(MiPushCommandMessage.KEY_REASON, 1);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("im_save_video_path_opt", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.im.sdk.decrypt.VideoDecryption", "com.ss.android.ugc.aweme.im.sdk.decrypt.VideoDecryption", "decryptVideoInternal", "(Lcom/ss/android/ugc/aweme/services/IExternalService;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;)V", "0");
        String parent = new File(str2).getParent();
        boolean zLJ = C0HQ8.LJ(new File(parent));
        IMModuleTag iMModuleTag = IMModuleTag.SAVE_VIDEO;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("输出路径上的文件夹是否存在 = ");
        sb.append(zLJ);
        sb.append(" outputPath = ");
        sb.append(str2);
        sb.append(" outputPathDirectory = ");
        sb.append(parent);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        String strValueOf = String.valueOf(System.currentTimeMillis());
        String str4 = LIZ;
        boolean zLJ2 = C0HQ8.LJ(new File(str4));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("decryptVideoInternalNew 创建临时目录结果为 result = ");
        sb2.append(zLJ2);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb2), null);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(str4);
        sb3.append(strValueOf);
        sb3.append(LIZIZ);
        final String strRelease = StringBuilderCache.release(sb3);
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("decryptVideoInternalNew 临时文件目录 result = ");
        sb4.append(strRelease);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb4), null);
        iExternalService.imService().decryptVideo(str, strRelease, str3, new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.im.sdk.decrypt.VideoDecryption$decryptVideoInternalNew$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(0);
            }

            /* JADX WARN: Removed duplicated region for block: B:11:0x007d  */
            /* JADX WARN: Removed duplicated region for block: B:14:0x00af  */
            /* JADX WARN: Removed duplicated region for block: B:17:0x00b5  */
            /* JADX WARN: Removed duplicated region for block: B:25:0x00d4  */
            @Override // kotlin.jvm.functions.Function0
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public /* bridge */ /* synthetic */ kotlin.Unit invoke() {
                /*
                    r16 = this;
                    java.lang.String r7 = "im_save_video_path_opt"
                    com.ss.android.ugc.aweme.app.event.EventMapBuilder r1 = com.ss.android.ugc.aweme.app.event.EventMapBuilder.newBuilder()
                    java.lang.String r6 = "reason"
                    r0 = 2
                    r1.appendParam(r6, r0)
                    java.util.Map r8 = r1.builder()
                    java.lang.String r9 = "com.ss.android.ugc.aweme.im.sdk.decrypt.VideoDecryption"
                    java.lang.String r10 = "com.ss.android.ugc.aweme.im.sdk.decrypt.VideoDecryption$decryptVideoInternalNew$2"
                    java.lang.String r11 = "invoke"
                    java.lang.String r12 = "()V"
                    java.lang.String r13 = "0"
                    com.ss.android.ugc.aweme.common.TrackerAttributionWrapper.mobClickHelperOnEventV3(r7, r8, r9, r10, r11, r12, r13)
                    java.io.File r1 = new java.io.File
                    r2 = r16
                    java.lang.String r0 = r2
                    r1.<init>(r0)
                    java.lang.String r0 = com.ss.android.ugc.aweme.im.sdk.decrypt.VideoDecryption.LIZ
                    java.lang.String r7 = r2
                    java.lang.String r9 = r3
                    kotlin.jvm.functions.Function0<kotlin.Unit> r5 = r4
                    kotlin.jvm.functions.Function1<java.lang.String, kotlin.Unit> r4 = r5
                    boolean r0 = r1.exists()
                    if (r0 == 0) goto Ld8
                    com.ss.android.ugc.aweme.im.service.utils.IMModuleTag r3 = com.ss.android.ugc.aweme.im.service.utils.IMModuleTag.SAVE_VIDEO
                    java.lang.StringBuilder r8 = new java.lang.StringBuilder
                    java.lang.String r0 = "decryptVideoInternalNew 临时文件大小 fileSize = "
                    r8.<init>(r0)
                    boolean r0 = r1.isDirectory()
                    r10 = -1
                    if (r0 == 0) goto Lbb
                    long r1 = X.C0HQ8.LJIIL(r1)
                    int r0 = (r1 > r10 ? 1 : (r1 == r10 ? 0 : -1))
                    if (r0 == 0) goto Ld4
                    java.lang.String r0 = X.C587502As.LIZ(r1)
                L53:
                    r8.append(r0)
                    java.lang.String r0 = r8.toString()
                    r2 = 0
                    com.ss.android.ugc.aweme.im.service.utils.IMLog2.LJIIJ(r3, r0, r2)
                    boolean r1 = X.C0HQ8.LIZ(r7, r9)
                    java.lang.StringBuilder r8 = new java.lang.StringBuilder
                    java.lang.String r0 = "decryptVideoInternalNew 复制临时文件结果 result = "
                    r8.<init>(r0)
                    r8.append(r1)
                    java.lang.String r0 = " outputPath = "
                    r8.append(r0)
                    r8.append(r9)
                    java.lang.String r0 = r8.toString()
                    com.ss.android.ugc.aweme.im.service.utils.IMLog2.LJIIJ(r3, r0, r2)
                    if (r1 == 0) goto L98
                    java.lang.String r9 = "im_save_video_path_opt"
                    com.ss.android.ugc.aweme.app.event.EventMapBuilder r8 = com.ss.android.ugc.aweme.app.event.EventMapBuilder.newBuilder()
                    r0 = 3
                    r8.appendParam(r6, r0)
                    java.util.Map r10 = r8.builder()
                    java.lang.String r11 = "com.ss.android.ugc.aweme.im.sdk.decrypt.VideoDecryption"
                    java.lang.String r12 = "com.ss.android.ugc.aweme.im.sdk.decrypt.VideoDecryption"
                    java.lang.String r13 = "saveToAlbum"
                    java.lang.String r14 = "(Ljava/io/File;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;)V"
                    java.lang.String r15 = "0"
                    com.ss.android.ugc.aweme.common.TrackerAttributionWrapper.mobClickHelperOnEventV3(r9, r10, r11, r12, r13, r14, r15)
                L98:
                    boolean r7 = X.C0HQ8.LJII(r7)
                    java.lang.StringBuilder r6 = new java.lang.StringBuilder
                    java.lang.String r0 = "decryptVideoInternalNew 删除临时文件结果 result = "
                    r6.<init>(r0)
                    r6.append(r7)
                    java.lang.String r0 = r6.toString()
                    com.ss.android.ugc.aweme.im.service.utils.IMLog2.LJIIJ(r3, r0, r2)
                    if (r1 == 0) goto Lb5
                    r5.invoke()
                Lb2:
                    kotlin.Unit r0 = kotlin.Unit.INSTANCE
                    return r0
                Lb5:
                    java.lang.String r0 = "copy file failed"
                    r4.invoke(r0)
                    goto Lb2
                Lbb:
                    boolean r0 = r1.exists()
                    if (r0 == 0) goto Ld4
                    boolean r0 = r1.isFile()
                    if (r0 == 0) goto Ld4
                    long r1 = r1.length()
                    int r0 = (r1 > r10 ? 1 : (r1 == r10 ? 0 : -1))
                    if (r0 == 0) goto Ld4
                    java.lang.String r0 = X.C587502As.LIZ(r1)
                    goto L53
                Ld4:
                    java.lang.String r0 = ""
                    goto L53
                Ld8:
                    java.lang.String r0 = "cache file not exist"
                    r4.invoke(r0)
                    goto Lb2
                */
                throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.decrypt.VideoDecryption$decryptVideoInternalNew$2.invoke():java.lang.Object");
            }
        }, new Function1<String, Unit>() { // from class: com.ss.android.ugc.aweme.im.sdk.decrypt.VideoDecryption$decryptVideoInternalNew$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(String str5) {
                String it = str5;
                Intrinsics.checkNotNullParameter(it, "it");
                IMModuleTag iMModuleTag2 = IMModuleTag.SAVE_VIDEO;
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("decryptVideoInternalNew 视频解密失败原因 result = ");
                sb5.append(it);
                IMLog2.LJIIJ(iMModuleTag2, StringBuilderCache.release(sb5), null);
                function1.invoke(it);
                return Unit.INSTANCE;
            }
        });
    }
}
