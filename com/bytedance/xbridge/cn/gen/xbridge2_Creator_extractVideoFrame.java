package com.bytedance.xbridge.cn.gen;

import X.AbstractC532700Ko5;
import android.graphics.Bitmap;
import com.GlobalProxyLancet;
import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseModel;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;
import com.bytedance.ies.xbridge.utils.XBridgeKTXKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.tools.utils.FileUtils;
import com.ss.android.vesdk.VEUtils;
import java.io.File;
import java.nio.ByteBuffer;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;

/* loaded from: classes5.dex */
public class xbridge2_Creator_extractVideoFrame {
    public static IDLXBridgeMethod create() {
        return new AbstractC532700Ko5() { // from class: X.0Ko4
            @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(XBaseParamModel xBaseParamModel, CompletionBlock callback, XBridgePlatformType type) throws JSONException {
                InterfaceC532710Ko6 params = (InterfaceC532710Ko6) xBaseParamModel;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Intrinsics.checkNotNullParameter(type, "type");
                String strLJ = C2268221DjV.LIZ().LIZ().getFileProvider().LJ("dynamic_extract_frame");
                if (!FileUtils.ensureDirExists(new File(strLJ))) {
                    CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "mkdir failed", null, 4, null);
                    return;
                }
                SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd-HHmmssSSS", Locale.US);
                Date time = Calendar.getInstance(TimeZone.getTimeZone("GMT+8")).getTime();
                StringBuilder sb = StringBuilderCache.get();
                sb.append(simpleDateFormat.format(time));
                sb.append('-');
                sb.append("frame");
                final File file = new File(strLJ, StringBuilderCache.release(sb));
                int videoFrames = VEUtils.getVideoFrames(StringsKt__StringsKt.removePrefix(params.getVideoPath(), (CharSequence) "file:///"), new int[]{params.getExtractTime().intValue()}, new InterfaceC1760420vnp() { // from class: X.0GjZ
                    @Override // X.InterfaceC1760420vnp
                    public final boolean processFrame(ByteBuffer byteBuffer, int i, int i2, int i3) {
                        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(i, i2, Bitmap.Config.ARGB_8888);
                        bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.copyPixelsFromBuffer(byteBuffer.position(0));
                        C540660L2f.LJII(70, Bitmap.CompressFormat.PNG, bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, file);
                        return false;
                    }
                });
                if (videoFrames == 0) {
                    XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((Class<XBaseModel>) InterfaceC532720Ko7.class);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("file:///");
                    sb2.append(file.getAbsolutePath());
                    ((InterfaceC532720Ko7) xBaseModelCreateXModel).setImagePath(StringBuilderCache.release(sb2));
                    CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) xBaseModelCreateXModel, null, 2, null);
                    return;
                }
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("result:");
                sb3.append(videoFrames);
                CompletionBlock.DefaultImpls.onFailure$default(callback, 0, StringBuilderCache.release(sb3), null, 4, null);
            }
        };
    }
}
