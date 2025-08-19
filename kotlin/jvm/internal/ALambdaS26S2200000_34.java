package kotlin.jvm.internal;

import X.C1744330vNs;
import X.C1745020vOz;
import X.C1748150vU2;
import X.C1752000vaF;
import X.InterfaceC1748220vU9;
import android.content.Context;
import com.bytedance.android.live.browser.jsbridge.newmethods.FetchV3Method;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.panel.channel.StateableShareChannel;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.story.downloader.VideoDownloader;
import com.ss.android.ugc.aweme.im.sdk.videofileplay.model.EncryptModel;
import com.ss.android.ugc.aweme.utils.ObjectExtKt;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes29.dex */
public class ALambdaS26S2200000_34 extends Lambda implements Function1 {
    public final int $t;
    public Object l2;
    public Object l3;
    public String s0;
    public String s1;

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

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS26S2200000_34 aLambdaS26S2200000_34, Object it) {
        String playUrl;
        Intrinsics.checkNotNullParameter(it, "it");
        VideoDownloader videoDownloader = (VideoDownloader) aLambdaS26S2200000_34.l3;
        EncryptModel encryptModelLIZIZ = ((C1752000vaF) aLambdaS26S2200000_34.l2).LIZIZ();
        if (encryptModelLIZIZ != null) {
            playUrl = encryptModelLIZIZ.getPlayUrl();
        } else {
            playUrl = null;
        }
        videoDownloader.LIZIZ(playUrl, aLambdaS26S2200000_34.s0, aLambdaS26S2200000_34.s1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS26S2200000_34 aLambdaS26S2200000_34, Object obj) {
        Boolean bool = (Boolean) obj;
        if (bool == null) {
            C1745020vOz.LJII((Context) aLambdaS26S2200000_34.l2, R.string.__res_0x7f113f37, 0, 12);
        } else if (bool.booleanValue()) {
            StateableShareChannel stateableShareChannel = (StateableShareChannel) aLambdaS26S2200000_34.l3;
            Context context = (Context) aLambdaS26S2200000_34.l2;
            String str = aLambdaS26S2200000_34.s0;
            String str2 = aLambdaS26S2200000_34.s1;
            stateableShareChannel.LJIILL();
            stateableShareChannel.LJIILLIIL(context, str, str2);
        } else {
            StateableShareChannel stateableShareChannel2 = (StateableShareChannel) aLambdaS26S2200000_34.l3;
            stateableShareChannel2.LJIIZILJ((Context) aLambdaS26S2200000_34.l2, stateableShareChannel2.LJIILL(), aLambdaS26S2200000_34.s0, aLambdaS26S2200000_34.s1);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS26S2200000_34 aLambdaS26S2200000_34, Object obj) {
        Throwable th = (Throwable) obj;
        C1744330vNs c1744330vNs = (C1744330vNs) aLambdaS26S2200000_34.l2;
        c1744330vNs.getClass();
        c1744330vNs.LIZJ = System.currentTimeMillis();
        InterfaceC1748220vU9 interfaceC1748220vU9 = ((C1748150vU2) aLambdaS26S2200000_34.l3).LIZ;
        if (interfaceC1748220vU9 != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("request error,source:");
            sb.append(aLambdaS26S2200000_34.s1);
            interfaceC1748220vU9.LIZ(StringBuilderCache.release(sb));
        }
        C1744330vNs c1744330vNs2 = (C1744330vNs) aLambdaS26S2200000_34.l2;
        String str = aLambdaS26S2200000_34.s0;
        HashMap map = new HashMap();
        map.put("error_code", String.valueOf(ObjectExtKt.getErrorCode(-1, th)));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("onError:");
        sb2.append(th.getClass().getSimpleName());
        map.put("source", StringBuilderCache.release(sb2));
        c1744330vNs2.LIZ(str, FetchV3Method.METHOD_GET, th.getMessage(), map, false);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS26S2200000_34(Context context, StateableShareChannel stateableShareChannel, String str, String str2, int i) {
        super(1);
        this.$t = i;
        this.l2 = context;
        this.l3 = stateableShareChannel;
        this.s0 = str;
        this.s1 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS26S2200000_34(VideoDownloader videoDownloader, C1752000vaF c1752000vaF, String str, String str2, int i) {
        super(1);
        this.$t = i;
        this.l3 = videoDownloader;
        this.l2 = c1752000vaF;
        this.s0 = str;
        this.s1 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS26S2200000_34(C1744330vNs c1744330vNs, C1748150vU2 c1748150vU2, String str, String str2, int i) {
        super(1);
        this.$t = i;
        this.l2 = c1744330vNs;
        this.l3 = c1748150vU2;
        this.s1 = str;
        this.s0 = str2;
    }
}
