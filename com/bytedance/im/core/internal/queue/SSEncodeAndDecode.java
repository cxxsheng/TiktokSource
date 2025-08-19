package com.bytedance.im.core.internal.queue;

import android.util.Pair;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.ab_settings.ABSettingsManager;
import com.bytedance.im.core.client.IMOptions;
import com.bytedance.im.core.internal.utils.IMLogInternal;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.proto.IMCMD;
import com.bytedance.im.core.proto.Request;
import com.bytedance.im.core.proto.Response;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.sender.abtest.IMPicInlineSdkPayload;
import net.jpountz.lz4.LZ4Exception;
import net.jpountz.lz4.LZ4Factory;

/* loaded from: classes37.dex */
public class SSEncodeAndDecode {
    public static byte[] LIZJ(IMSdkContext iMSdkContext, byte[] bArr) {
        if (bArr != null && bArr.length != 0) {
            try {
                return LZ4Factory.fastestInstance().safeDecompressor().decompress(bArr, bArr.length * 3);
            } catch (LZ4Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.i.co.in.qu.sse1", "lzdec3", "net/jpountz/lz4/LZ4Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                iMSdkContext.getIMLogInternal().e("SSEncodeAndDecode lz4Decompress", e);
                return LZ4Factory.fastestInstance().safeDecompressor().decompress(bArr, 51200);
            }
        }
        return null;
    }

    public static Pair<String, byte[]> LIZIZ(IMSdkContext iMSdkContext, Request request) throws CoderException {
        if (request != null && request.cmd.intValue() > IMCMD.IMCMD_NOT_USED.getValue()) {
            IMOptions options = iMSdkContext.LJIIIZ.getOptions();
            byte[] bArrEncode = request.encode();
            float length = bArrEncode.length;
            if (bArrEncode.length <= options.payloadCompressStartPoint) {
                return new Pair<>("pb", bArrEncode);
            }
            byte[] bArrCompress = LZ4Factory.fastestInstance().fastCompressor().compress(bArrEncode);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("compress rate = ");
            sb.append(bArrCompress.length / length);
            IMLogInternal.LJ(iMSdkContext, StringBuilderCache.release(sb));
            int length2 = bArrCompress.length;
            ABSettingsManager aBSettingsManager = ABSettingsManager.LIZ;
            Integer numValueOf = Integer.valueOf(IMPicInlineSdkPayload.DEFAULT);
            aBSettingsManager.getClass();
            if (length2 <= ((Number) ABSettingsManager.LIZLLL(iMSdkContext, "im_inline_sdk_payload_limit", numValueOf, false)).intValue()) {
                return new Pair<>("__lz4", bArrCompress);
            }
            throw new CoderException(-2004);
        }
        throw new CoderException(-2002);
    }

    public static Response LIZ(IMSdkContext iMSdkContext, String str, byte[] bArr) throws CoderException {
        if (bArr != null && bArr.length != 0) {
            try {
                if ("__lz4".equals(str)) {
                    bArr = LIZJ(iMSdkContext, bArr);
                }
                return Response.ADAPTER.decode(bArr);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.i.co.in.qu.sse1", "dec", "java/lang/Exception", ProfileManager.VERSION);
                iMSdkContext.getIIMUtilService().getIMPerfMonitor().H3(-1, e, true);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                IMLogInternal.LJ(iMSdkContext, "SSEncodeAndDecode decode" + e);
                CoderException coderException = new CoderException(-2003);
                coderException.setStackTrace(e.getStackTrace());
                throw coderException;
            }
        }
        return null;
    }
}
