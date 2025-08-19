package kotlin.jvm.internal;

import X.C1776250wDM;
import X.C1882630yyw;
import X.C1894240zHf;
import X.C1G59;
import X.C331001Ab;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import com.facebook.imagepipeline.listener.RequestListener;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.gamora.editor.sticker.read.FetchTextAudioResponse;
import com.ss.android.ugc.gamora.editor.sticker.read.TextAudioExtra;
import java.io.File;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes32.dex */
public class ALambdaS7S3000000_37 extends Lambda implements Function1 {
    public final int $t;
    public String s0;
    public String s1;
    public String s2;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS7S3000000_37 aLambdaS7S3000000_37, Object obj) {
        RequestListener withEach = (RequestListener) obj;
        Intrinsics.checkNotNullParameter(withEach, "$this$withEach");
        withEach.onProducerEvent(aLambdaS7S3000000_37.s2, aLambdaS7S3000000_37.s1, aLambdaS7S3000000_37.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS7S3000000_37 aLambdaS7S3000000_37, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("mob_type", "failed");
        creativeMobEvent.appendParam("error_msg", aLambdaS7S3000000_37.s1);
        creativeMobEvent.appendParam("error_info", aLambdaS7S3000000_37.s0);
        creativeMobEvent.appendParam(Scene.SCENE_SERVICE, aLambdaS7S3000000_37.s2);
        int i = C331001Ab.LIZ;
        creativeMobEvent.appendParam("save_type", C331001Ab.LIZ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS7S3000000_37 aLambdaS7S3000000_37, Object obj) {
        String audio;
        String absolutePath;
        FetchTextAudioResponse response = (FetchTextAudioResponse) obj;
        Intrinsics.checkNotNullParameter(response, "response");
        C1776250wDM c1776250wDM = C1776250wDM.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[ReadText] fetchAudioTrack: response = ");
        sb.append(response);
        C1G59.LJIILIIL(c1776250wDM, StringBuilderCache.release(sb));
        String logId = null;
        String str = "";
        if (response.getStatus_code() == 0 && response.getData() != null && (audio = response.getData().getAudio()) != null) {
            String str2 = aLambdaS7S3000000_37.s0;
            String str3 = aLambdaS7S3000000_37.s2;
            String str4 = aLambdaS7S3000000_37.s1;
            if (audio.length() > 0) {
                File fileLIZ = C1894240zHf.LIZ(audio, str2);
                C1882630yyw c1882630yyw = new C1882630yyw();
                if (fileLIZ == null || (absolutePath = fileLIZ.getAbsolutePath()) == null) {
                    absolutePath = "";
                }
                c1882630yyw.LIZ = absolutePath;
                Intrinsics.checkNotNullParameter(str3, "<set-?>");
                TextAudioExtra extra = response.getExtra();
                if (extra != null) {
                    logId = extra.getLogId();
                }
                c1882630yyw.LIZLLL = logId;
                return c1882630yyw;
            }
        }
        C1882630yyw c1882630yyw2 = new C1882630yyw();
        String str5 = aLambdaS7S3000000_37.s2;
        String str6 = aLambdaS7S3000000_37.s1;
        c1882630yyw2.LIZ = "";
        Intrinsics.checkNotNullParameter(str5, "<set-?>");
        c1882630yyw2.LIZIZ = response.getStatus_code();
        String status_msg = response.getStatus_msg();
        if (status_msg != null) {
            str = status_msg;
        }
        c1882630yyw2.LIZJ = str;
        TextAudioExtra extra2 = response.getExtra();
        if (extra2 != null) {
            logId = extra2.getLogId();
        }
        c1882630yyw2.LIZLLL = logId;
        return c1882630yyw2;
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public ALambdaS7S3000000_37(java.lang.String r3, java.lang.String r4, java.lang.String r5, int r6) {
        /*
            r2 = this;
            r2.$t = r6
            switch(r6) {
                case 0: goto L1a;
                case 1: goto L11;
                default: goto L5;
            }
        L5:
            r1 = r2
            r1.s0 = r3
            r1.s2 = r4
            r1.s1 = r5
            r0 = 1
        Ld:
            r1.<init>(r0)
            return
        L11:
            r1 = r2
            r1.s1 = r3
            r1.s0 = r4
            r1.s2 = r5
            r0 = 1
            goto Ld
        L1a:
            r1 = r2
            r1.s2 = r3
            r1.s1 = r4
            r1.s0 = r5
            r0 = 1
            goto Ld
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS7S3000000_37.<init>(java.lang.String, java.lang.String, java.lang.String, int):void");
    }
}
