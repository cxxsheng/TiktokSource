package com.ss.android.ugc.aweme.feed.viewholder.generator;

import X.InterfaceC922420a0D;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.rxutils.StreamDataUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.livesdk.preview.viewmodel.VHPreviewContext;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.adapter.VideoViewHolderProducerParams;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS853S0100000_22;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes16.dex */
public final class DetailCommonInfoGenerator implements InterfaceC922420a0D {
    public VideoViewHolderProducerParams LIZ;
    public VHPreviewContext LIZIZ;
    public Context LIZJ;
    public int LIZLLL;
    public final Lazy LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS853S0100000_22(this, 678));

    public final Aweme LIZLLL() {
        return (Aweme) this.LJ.getValue();
    }

    public static String LIZJ(String str) {
        try {
            JSONObject jSONObjectOptJSONObject = StreamDataUtil.INSTANCE.getStreamDataObject(str).optJSONObject("data");
            if (jSONObjectOptJSONObject != null) {
                return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectOptJSONObject);
            }
            return null;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.vie.gen7.det18", "gdfstr1", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:160:0x02f8  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x0382  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x038a  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00f9  */
    /* JADX WARN: Type inference failed for: r4v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r4v7, types: [long] */
    @Override // X.InterfaceC922420a0D
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(android.os.Bundle r18, android.os.Bundle r19) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 1037
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.viewholder.generator.DetailCommonInfoGenerator.LIZIZ(android.os.Bundle, android.os.Bundle):void");
    }

    @Override // X.InterfaceC922420a0D
    public final InterfaceC922420a0D LIZ(VideoViewHolderProducerParams param, VHPreviewContext vhContext, Context context) {
        Intrinsics.checkNotNullParameter(param, "param");
        Intrinsics.checkNotNullParameter(vhContext, "vhContext");
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = param;
        this.LIZIZ = vhContext;
        this.LIZJ = context;
        return this;
    }
}
