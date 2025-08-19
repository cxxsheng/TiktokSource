package com.ss.android.ugc.aweme.pixelplastic.aigc.extension;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.log.ToolsLogBusiness;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes2.dex */
public final class AigcTemplateTosExtensionKt {
    public static final String LJ(String str) {
        int iLastIndexOf$default = StringsKt__StringsKt.lastIndexOf$default((CharSequence) str, '.', 0, false, 6, (Object) null);
        if (iLastIndexOf$default != -1 && iLastIndexOf$default < str.length() - 1) {
            String strSubstring = str.substring(iLastIndexOf$default + 1);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            return strSubstring;
        }
        return null;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    public static final Pair<Bitmap.CompressFormat, String> LIZ(String str) {
        if (str != null) {
            switch (str.hashCode()) {
                case 105441:
                    if (str.equals("jpg")) {
                        return new Pair<>(Bitmap.CompressFormat.JPEG, "jpg");
                    }
                    break;
                case 111145:
                    if (str.equals("png")) {
                        return new Pair<>(Bitmap.CompressFormat.PNG, "png");
                    }
                    break;
                case 3268712:
                    if (str.equals("jpeg")) {
                        return new Pair<>(Bitmap.CompressFormat.JPEG, "jpeg");
                    }
                    break;
                case 3645340:
                    if (str.equals(LiveAudienceAvatarConfig.V2)) {
                        return new Pair<>(Bitmap.CompressFormat.WEBP, LiveAudienceAvatarConfig.V2);
                    }
                    break;
            }
        }
        return new Pair<>(Bitmap.CompressFormat.JPEG, "jpeg");
    }

    public static final int LIZIZ(int i, int i2, BitmapFactory.Options options) {
        int i3;
        int i4 = options.outHeight;
        int i5 = options.outWidth;
        if (i4 > i5) {
            i3 = i4;
        } else {
            i3 = i5;
        }
        if (i4 > i5) {
            i4 = i5;
        }
        int i6 = 1;
        while (true) {
            if (i3 / i6 <= i2 && i4 / i6 <= i) {
                ToolsLogBusiness.AigcCore aigcCore = ToolsLogBusiness.AigcCore.INSTANCE;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("compressTos calculateInNon2PowerSampleSize originLong:");
                sb.append(i3);
                sb.append(" originShort:");
                sb.append(i4);
                sb.append(" sampleSize:");
                sb.append(i6);
                sb.append(" aim:");
                sb.append(i);
                sb.append(' ');
                sb.append(i2);
                ToolsLogUtil.i(aigcCore, StringBuilderCache.release(sb));
                return i6;
            }
            i6++;
        }
    }

    public static final int LIZJ(int i, int i2, BitmapFactory.Options options) {
        int i3;
        int i4 = options.outHeight;
        int i5 = options.outWidth;
        if (i4 > i5) {
            i3 = i4;
        } else {
            i3 = i5;
        }
        if (i4 > i5) {
            i4 = i5;
        }
        int i6 = 1;
        while (true) {
            if (i3 / i6 <= i2 && i4 / i6 <= i) {
                ToolsLogBusiness.AigcCore aigcCore = ToolsLogBusiness.AigcCore.INSTANCE;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("compressTos calculateInSampleSize originLong:");
                sb.append(i3);
                sb.append(" originShort:");
                sb.append(i4);
                sb.append(" sampleSize:");
                sb.append(i6);
                sb.append(" aim:");
                sb.append(i);
                sb.append(' ');
                sb.append(i2);
                ToolsLogUtil.i(aigcCore, StringBuilderCache.release(sb));
                return i6;
            }
            i6 *= 2;
        }
    }

    public static final void LIZLLL(Map<String, Object> map, int i, long j, boolean z, boolean z2, String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("compress_duration_");
        sb.append(i);
        map.put(StringBuilderCache.release(sb), Long.valueOf(System.currentTimeMillis() - j));
        Boolean boolValueOf = Boolean.valueOf(z);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("compress_need_");
        sb2.append(i);
        map.put(StringBuilderCache.release(sb2), boolValueOf);
        Boolean boolValueOf2 = Boolean.valueOf(z2);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("compress_success_");
        sb3.append(i);
        map.put(StringBuilderCache.release(sb3), boolValueOf2);
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("compress_error_");
        sb4.append(i);
        map.put(StringBuilderCache.release(sb4), str);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(13:22|(3:156|23|(4:160|24|144|25))|(11:34|(1:36)|51|52|53|148|54|(1:56)(1:57)|58|(6:164|67|154|68|112|180)(16:71|150|72|(1:74)(1:83)|75|(1:77)(1:82)|78|(1:80)|81|162|84|158|85|152|86|181)|113)(1:33)|(1:51)(10:140|39|(2:41|(1:43))(3:44|(1:46)(1:47)|48)|53|148|54|(0)(0)|58|(7:61|164|67|154|68|112|180)(7:61|164|67|154|68|112|180)|113)|52|53|148|54|(0)(0)|58|(0)(0)|113|20) */
    /* JADX WARN: Code restructure failed: missing block: B:102:0x0355, code lost:
    
        r7 = e;
     */
    /* JADX WARN: Removed duplicated region for block: B:19:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x01cc  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x01ce  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x01d9 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x01db A[Catch: Exception -> 0x0355, TryCatch #4 {Exception -> 0x0355, blocks: (B:54:0x01ba, B:58:0x01cf, B:61:0x01db, B:63:0x01e5), top: B:148:0x01ba }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LJFF(X.C0GHA r37, X.C0GFD r38, java.util.List<kotlin.Pair<java.lang.String, java.lang.Integer>> r39, X.C0GYJ r40, java.util.Map<java.lang.String, java.lang.Object> r41, final kotlin.jvm.functions.Function1<? super java.util.List<java.lang.String>, kotlin.Unit> r42, final kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r43) {
        /*
            Method dump skipped, instructions count: 1223
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.pixelplastic.aigc.extension.AigcTemplateTosExtensionKt.LJFF(X.0GHA, X.0GFD, java.util.List, X.0GYJ, java.util.Map, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1):void");
    }
}
