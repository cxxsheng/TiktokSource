package com.bytedance.aweme.feedback;

import X.C1281060jKf;
import X.C1281130jKm;
import X.InterfaceC1279020jHN;
import X.InterfaceC1292290jcm;
import android.util.Pair;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.timemanager.TimeManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Request;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* loaded from: classes21.dex */
public final class NetWorkProtocolFeedbackBystander implements InterfaceC1292290jcm {
    public static final NetWorkProtocolFeedbackBystander LIZ = new NetWorkProtocolFeedbackBystander();
    public static volatile boolean LIZIZ;
    public static Map<String, C1281060jKf> LIZJ;

    @Override // X.InterfaceC1292290jcm
    public final void LIZIZ(SsResponse<?> response) {
        Intrinsics.checkNotNullParameter(response, "response");
    }

    @Override // X.InterfaceC1292290jcm
    public final void LJII(Request request) {
        Intrinsics.checkNotNullParameter(request, "request");
    }

    @Override // X.InterfaceC1292290jcm
    public final void LJIIIZ(Request request) {
        Intrinsics.checkNotNullParameter(request, "request");
    }

    @Override // X.InterfaceC1292290jcm
    public final void onException(Throwable throwable) {
        Intrinsics.checkNotNullParameter(throwable, "throwable");
    }

    @Override // X.InterfaceC1292290jcm
    public final void LIZLLL(Request request, SsResponse<?> ssResponse, Throwable th) {
        String strEncode;
        Intrinsics.checkNotNullParameter(request, "request");
        if (!FeedbackEnvStore.LIZIZ().LIZJ || ssResponse == null) {
            return;
        }
        String path = request.getPath();
        Map<String, C1281060jKf> map = LIZJ;
        if (map == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interceptUri");
            map = null;
        }
        C1281060jKf c1281060jKf = map.get(path);
        if (c1281060jKf == null) {
            return;
        }
        FeedbackEnvStore feedbackEnvStoreLIZIZ = FeedbackEnvStore.LIZIZ();
        InterfaceC1279020jHN interfaceC1279020jHN = c1281060jKf.LIZIZ;
        if (feedbackEnvStoreLIZIZ.LIZJ) {
            try {
                String strMimeType = ssResponse.raw().getBody().mimeType();
                List<Pair> listLIZ = interfaceC1279020jHN.LIZ(ssResponse);
                while (!feedbackEnvStoreLIZIZ.LIZIZ.get()) {
                    Thread.yield();
                }
                try {
                    strEncode = URLEncoder.encode(path, "UTF-8");
                } catch (UnsupportedEncodingException e) {
                    CatcherTrace.reportThrowable(e, "c.b.aw.fee2.fee29", "encuri", "java/io/UnsupportedEncodingException", ProfileManager.VERSION);
                    strEncode = BgAudioManagerClient.API_CALLBACK_EXCEPTION;
                }
                C1281130jKm c1281130jKm = (C1281130jKm) ((HashMap) feedbackEnvStoreLIZIZ.LIZLLL).get(strEncode);
                if (c1281130jKm != null && listLIZ != null && !listLIZ.isEmpty()) {
                    TimeManager.INSTANCE.LIZ(AppContextManager.INSTANCE.getApplicationContext());
                    synchronized (c1281130jKm.LIZ) {
                        feedbackEnvStoreLIZIZ.LIZ(c1281130jKm, strEncode, listLIZ.size());
                        for (Pair pair : listLIZ) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append(TimeManager.INSTANCE.getCurrentTime());
                            sb.append("_");
                            sb.append((String) pair.first);
                            feedbackEnvStoreLIZIZ.LIZJ(c1281130jKm, path, strEncode, StringBuilderCache.release(sb), strMimeType, (ByteString) pair.second);
                        }
                    }
                }
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.b.aw.fee2.fee29", "saurid", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
    }
}
