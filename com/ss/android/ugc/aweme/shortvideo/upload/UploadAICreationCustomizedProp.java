package com.ss.android.ugc.aweme.shortvideo.upload;

import X.C0GHI;
import X.C0GU1;
import X.C0GU3;
import X.C1382910lyw;
import X.C1G59;
import X.C2268221DjV;
import X.C2316521FfD;
import X.C2316901Ffp;
import android.app.Application;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.effectplatform.AICreationCustomizedPropUploadExtKt;
import com.ss.android.ugc.aweme.effectplatform.EffectPlatformExtension;
import com.ss.android.ugc.aweme.shortvideo.STSAuthConfig;
import com.ss.android.ugc.aweme.shortvideo.UploadAuthKeyConfig;
import com.ss.android.ugc.aweme.shortvideo.UploadCustomizedPropConfig;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class UploadAICreationCustomizedProp {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(final CreationData creationData, final String customizedPropId, final String templatePropId, final String effectZipPath, final boolean z, final String str, final String[] strArr, final String[] strArr2, final Map map) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        Intrinsics.checkNotNullParameter(customizedPropId, "customizedPropId");
        Intrinsics.checkNotNullParameter(templatePropId, "templatePropId");
        Intrinsics.checkNotNullParameter(effectZipPath, "effectZipPath");
        final long jCurrentTimeMillis = System.currentTimeMillis();
        C1382910lyw.LJI(new Function1<UploadAuthKeyConfig, Unit>() { // from class: com.ss.android.ugc.aweme.shortvideo.upload.UploadAICreationCustomizedProp$upload$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(UploadAuthKeyConfig uploadAuthKeyConfig) throws NumberFormatException {
                STSAuthConfig sTSAuthConfigLJJLIIIJLJLI;
                UploadCustomizedPropConfig uploadCustomizedPropConfig;
                UploadAuthKeyConfig config = uploadAuthKeyConfig;
                Intrinsics.checkNotNullParameter(config, "config");
                UploadCustomizedPropConfig uploadCustomizedPropConfig2 = config.k;
                if (uploadCustomizedPropConfig2 != null && (sTSAuthConfigLJJLIIIJLJLI = uploadCustomizedPropConfig2.LJJLIIIJLJLI()) != null && sTSAuthConfigLJJLIIIJLJLI.getAccessKeyId() != null && sTSAuthConfigLJJLIIIJLJLI.getSecretAccessKey() != null && sTSAuthConfigLJJLIIIJLJLI.getSessionToken() != null && sTSAuthConfigLJJLIIIJLJLI.getSpaceName() != null && (uploadCustomizedPropConfig = config.k) != null && uploadCustomizedPropConfig.LJJLIIIJLLLLLLLZ() != null) {
                    AICreationCustomizedPropUploadExtKt.LIZ(0, 0, System.currentTimeMillis() - jCurrentTimeMillis, templatePropId, null, customizedPropId, strArr2, z);
                    String accessKeyId = sTSAuthConfigLJJLIIIJLJLI.getAccessKeyId();
                    Intrinsics.checkNotNull(accessKeyId);
                    String secretAccessKey = sTSAuthConfigLJJLIIIJLJLI.getSecretAccessKey();
                    Intrinsics.checkNotNull(secretAccessKey);
                    String sessionToken = sTSAuthConfigLJJLIIIJLJLI.getSessionToken();
                    Intrinsics.checkNotNull(sessionToken);
                    String spaceName = sTSAuthConfigLJJLIIIJLJLI.getSpaceName();
                    Intrinsics.checkNotNull(spaceName);
                    UploadCustomizedPropConfig uploadCustomizedPropConfig3 = config.k;
                    Intrinsics.checkNotNull(uploadCustomizedPropConfig3);
                    String strLJJLIIIJLLLLLLLZ = uploadCustomizedPropConfig3.LJJLIIIJLLLLLLLZ();
                    Intrinsics.checkNotNull(strLJJLIIIJLLLLLLLZ);
                    C2316901Ffp c2316901Ffp = new C2316901Ffp(accessKeyId, secretAccessKey, sessionToken, spaceName, strLJJLIIIJLLLLLLLZ);
                    Map<String, Object> map2 = map;
                    if (map2 != null) {
                        map2.put("startTime", Long.valueOf(jCurrentTimeMillis));
                    }
                    Application applicationLIZIZ = C2268221DjV.LIZIZ();
                    Intrinsics.checkNotNullExpressionValue(applicationLIZIZ, "getApplication(...)");
                    C0GU1 c0gu1LIZIZ = EffectPlatformExtension.LIZIZ(applicationLIZIZ, true, null);
                    String strLJJLIIIJJIZ = C2316521FfD.LJJLIIIJJIZ();
                    Intrinsics.checkNotNullExpressionValue(strLJJLIIIJJIZ, "getAppId(...)");
                    long j = Long.parseLong(strLJJLIIIJJIZ);
                    String str2 = customizedPropId;
                    String str3 = templatePropId;
                    String str4 = effectZipPath;
                    c0gu1LIZIZ.LJJJJL(j, str2, str3, str4, z, str, c2316901Ffp, map, strArr, strArr2, new C0GU3(creationData, str2, str3, str4));
                } else {
                    AICreationCustomizedPropUploadExtKt.LIZ(0, 1, System.currentTimeMillis() - jCurrentTimeMillis, templatePropId, -1001, customizedPropId, strArr2, z);
                }
                return Unit.INSTANCE;
            }
        }, new Function1<Throwable, Unit>() { // from class: com.ss.android.ugc.aweme.shortvideo.upload.UploadAICreationCustomizedProp$upload$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                Throwable it = th;
                Intrinsics.checkNotNullParameter(it, "it");
                C0GHI c0ghi = C0GHI.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("UploadAIGCCustomizedProp.upload onFail:errorMsg:");
                sb.append(it.getMessage());
                sb.append(";customizedPropId:");
                sb.append(customizedPropId);
                sb.append(";templatePropId:");
                sb.append(templatePropId);
                sb.append(";effectZipPath:");
                sb.append(effectZipPath);
                C1G59.LJI(c0ghi, StringBuilderCache.release(sb));
                AICreationCustomizedPropUploadExtKt.LIZ(0, 1, System.currentTimeMillis() - jCurrentTimeMillis, templatePropId, -1001, customizedPropId, strArr2, z);
                return Unit.INSTANCE;
            }
        }, false);
    }
}
