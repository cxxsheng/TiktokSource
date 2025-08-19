package com.ss.android.ugc.aweme.sticker.handler;

import X.C0ROB;
import X.C0RQ2;
import X.C1DWA;
import X.C1G59;
import X.C418520GMl;
import X.C700330RSi;
import X.InterfaceC687550QrG;
import X.InterfaceC690560Qw7;
import Y.AActionS606S0100000_48;
import Y.AConsumerS135S0100000_48;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.asve.recorder.effect.IEffectController;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.service.RelationService;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.sticker.presenter.handler.session.StickerHandleResponse;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.io.File;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.ALambdaS932S0100000_48;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes44.dex */
public final class AigcQrCodeStickerHandler extends C0RQ2 implements C0ROB, ByteXGenericLifecycleObserver {
    public final IEffectController b;
    public final InterfaceC687550QrG c;
    public final ShortVideoContext d;
    public C700330RSi e;
    public final C1DWA f;
    public Pair<String, String> g;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
    }

    @Override // X.C0RQ2
    public final void LJ() {
        boolean z;
        this.e = null;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("cancelSticker, renderFileInfo=");
        if (this.g != null) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        C1G59.LJIILJJIL(C418520GMl.LIZIZ, "aigc_qr", StringBuilderCache.release(sb));
        Pair<String, String> pair = this.g;
        if (pair != null) {
            this.b.LJII(pair.getFirst(), "");
            this.g = null;
        }
    }

    @Override // X.C0RQ2
    public final boolean LIZLLL(C700330RSi session) {
        Intrinsics.checkNotNullParameter(session, "session");
        Effect effect = session.LIZ;
        boolean zHas = false;
        if (effect != null && effect.getSdk_extra().length() != 0 && !Intrinsics.areEqual(effect.getSdk_extra(), "{}")) {
            try {
                zHas = new JSONObject(effect.getSdk_extra()).has("qrCodeEffect");
                return zHas;
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.st.ha.aig16", "hasQrCodeField$tools_creative_camera_record_release", "org/json/JSONException", ProfileManager.VERSION);
            }
        }
        return zHas;
    }

    @Override // X.C0RQ2
    public final void LJFF(StickerHandleResponse result, C700330RSi session) {
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(session, "session");
        this.e = session;
        C1G59.LJIILJJIL(C418520GMl.LIZIZ, "aigc_qr", "useSticker");
    }

    public AigcQrCodeStickerHandler(IEffectController effectProcessor, InterfaceC690560Qw7 cameraApiComponent, ShortVideoContext shortVideoContext) {
        Intrinsics.checkNotNullParameter(effectProcessor, "effectProcessor");
        Intrinsics.checkNotNullParameter(cameraApiComponent, "cameraApiComponent");
        this.b = effectProcessor;
        this.c = cameraApiComponent;
        this.d = shortVideoContext;
        this.f = new C1DWA();
    }

    @Override // X.C0ROB
    public final void onMessageReceived(int i, int i2, int i3, String str) {
        boolean z = false;
        if (i == 17 && i2 == 9 && i3 == 3 && this.e != null) {
            C418520GMl c418520GMl = C418520GMl.LIZIZ;
            C1G59.LJIILJJIL(c418520GMl, "aigc_qr", "onStickerReady");
            C1DWA c1dwa = this.f;
            ALambdaS932S0100000_48 aLambdaS932S0100000_48 = new ALambdaS932S0100000_48(this, 455);
            c1dwa.getClass();
            File file = c1dwa.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("loadQrCode, isLoading=");
            sb.append(c1dwa.LIZIZ);
            sb.append(", hasCache=");
            if (file != null) {
                z = true;
            }
            sb.append(z);
            C1G59.LJIILJJIL(c418520GMl, "aigc_qr", StringBuilderCache.release(sb));
            if (file != null && file.exists()) {
                C1G59.LJIILJJIL(c418520GMl, "aigc_qr", "loadQrCode use cache file");
                aLambdaS932S0100000_48.invoke(file);
                return;
            }
            c1dwa.LIZJ.subscribe(new AConsumerS135S0100000_48((Function1) new ALambdaS888S0100000_4((Function1) aLambdaS932S0100000_48, 708), 98), new AConsumerS135S0100000_48((Function1) AFLambdaS383S0000000_25.get$arr$(544), 98));
            if (c1dwa.LIZIZ) {
                return;
            }
            C1G59.LJIILJJIL(c418520GMl, "aigc_qr", "start download");
            c1dwa.LIZIZ = true;
            RelationService.INSTANCE.qrService().getQrCodeForAIGC().doFinally(new AActionS606S0100000_48(c1dwa, 3)).subscribe(new AConsumerS135S0100000_48((Function1) new ALambdaS932S0100000_48(c1dwa, 453), 98), new AConsumerS135S0100000_48((Function1) new ALambdaS932S0100000_48(c1dwa, 454), 98));
        }
    }
}
