package kotlin.jvm.internal;

import X.C0C3W;
import X.C0P0K;
import X.C0P30;
import X.C0P4Q;
import X.C0P4R;
import X.C0PVV;
import X.C642660P2n;
import X.C669990Q9q;
import X.InterfaceC642130P0m;
import android.content.Context;
import android.graphics.Bitmap;
import com.bytedance.android.livesdk.ktvimpl.ktvcomponent.musicreportinfo.KtvComponentMusicReportInfoManager;
import com.bytedance.android.livesdk.ktvimpl.ktvcomponent.ui.KtvComponentUIWidget;
import com.bytedance.android.livesdk.message.model.KtvMusic;
import com.bytedance.android.livesdk.message.model.MusicPanel;
import com.bytedance.live.livelink.kmp.api.base.interceptor.InterceptModule;
import com.bytedance.live.livelink.kmp.impl.core.video.pipeline.subscribe.output.VideoSubscribeMixerPushNode;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import org.json.JSONException;

/* loaded from: classes8.dex */
public class ALambdaS134S0400000_15 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS134S0400000_15 aLambdaS134S0400000_15) {
        ((C669990Q9q) aLambdaS134S0400000_15.l3).LIZIZ((Context) aLambdaS134S0400000_15.l2, (Bitmap) aLambdaS134S0400000_15.l0, (C0C3W) aLambdaS134S0400000_15.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS134S0400000_15 aLambdaS134S0400000_15) {
        C0P30 c0p30 = ((C0P4R) aLambdaS134S0400000_15.l3).LIZJ().LJII;
        if (c0p30 != null) {
            c0p30.LIZJ((InterceptModule) aLambdaS134S0400000_15.l0, (C0P4Q) aLambdaS134S0400000_15.l1, (C642660P2n) aLambdaS134S0400000_15.l2);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS134S0400000_15 aLambdaS134S0400000_15) throws JSONException {
        KtvComponentUIWidget ktvComponentUIWidget = (KtvComponentUIWidget) aLambdaS134S0400000_15.l3;
        ktvComponentUIWidget.g = true;
        ktvComponentUIWidget.Vh();
        KtvComponentUIWidget ktvComponentUIWidget2 = (KtvComponentUIWidget) aLambdaS134S0400000_15.l3;
        MusicPanel musicPanel = (MusicPanel) aLambdaS134S0400000_15.l2;
        if (musicPanel == null) {
            musicPanel = ((C0PVV) aLambdaS134S0400000_15.l0).LIZ;
        }
        ktvComponentUIWidget2.Rh(musicPanel);
        KtvComponentMusicReportInfoManager.LJFF(((KtvComponentUIWidget) aLambdaS134S0400000_15.l3).V, (KtvMusic) aLambdaS134S0400000_15.l1, PageSessionHandleDelay.DEFAULT);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0111  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$2(kotlin.jvm.internal.ALambdaS134S0400000_15 r15) {
        /*
            Method dump skipped, instructions count: 370
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS134S0400000_15.invoke$2(kotlin.jvm.internal.ALambdaS134S0400000_15):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS134S0400000_15(C0P4R c0p4r, InterceptModule interceptModule, C0P4Q c0p4q, C642660P2n c642660P2n, int i) {
        super(0);
        this.$t = i;
        this.l3 = c0p4r;
        this.l0 = interceptModule;
        this.l1 = c0p4q;
        this.l2 = c642660P2n;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS134S0400000_15(VideoSubscribeMixerPushNode videoSubscribeMixerPushNode, InterfaceC642130P0m interfaceC642130P0m, Runnable runnable, C0P0K c0p0k, int i) {
        super(0);
        this.$t = i;
        this.l3 = videoSubscribeMixerPushNode;
        this.l2 = interfaceC642130P0m;
        this.l1 = runnable;
        this.l0 = c0p0k;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS134S0400000_15(KtvComponentUIWidget ktvComponentUIWidget, MusicPanel musicPanel, C0PVV c0pvv, KtvMusic ktvMusic, int i) {
        super(0);
        this.$t = i;
        this.l3 = ktvComponentUIWidget;
        this.l2 = musicPanel;
        this.l0 = c0pvv;
        this.l1 = ktvMusic;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS134S0400000_15(C669990Q9q c669990Q9q, Context context, Bitmap bitmap, C0C3W c0c3w, int i) {
        super(0);
        this.$t = i;
        this.l3 = c669990Q9q;
        this.l2 = context;
        this.l0 = bitmap;
        this.l1 = c0c3w;
    }
}
