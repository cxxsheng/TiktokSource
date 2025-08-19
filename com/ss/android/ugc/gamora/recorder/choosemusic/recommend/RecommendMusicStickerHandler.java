package com.ss.android.ugc.gamora.recorder.choosemusic.recommend;

import X.C0R8K;
import X.C0RFV;
import X.C0RGI;
import X.C0RHL;
import X.C0RQX;
import X.C699860RQn;
import X.C700190RRu;
import X.C700320RSh;
import X.C700330RSi;
import X.C701690RXo;
import X.InterfaceC700170RRs;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.sticker.presenter.handler.session.StickerHandleResponse;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;
import kotlin.jvm.internal.ALambdaS541S0200000_16;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class RecommendMusicStickerHandler implements InterfaceC700170RRs {
    public final ShortVideoContext a;
    public final C0RHL b;
    public final Function1<C0RGI, Unit> c;
    public final Function0<Unit> d;
    public final Function0<Unit> e;
    public final Lazy f;
    public Effect g;
    public final Lazy h;

    @Override // X.InterfaceC700170RRs
    public final int getPriority() {
        return C700190RRu.LIZ();
    }

    @Override // X.InterfaceC700170RRs
    public final StickerHandleResponse LJJIJLIJ(C0RFV chain, C0R8K session) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(session, "session");
        Intrinsics.checkNotNullParameter(chain, "chain");
        StickerHandleResponse stickerHandleResponseLIZ = chain.LIZ(session);
        if (!Intrinsics.areEqual(this.g, session.LIZ())) {
            this.e.invoke();
            this.g = session.LIZ();
        }
        Effect effectLIZ = session.LIZ();
        if (effectLIZ != null) {
            if (!C699860RQn.LJIL(effectLIZ) && !C0RQX.LJJIIJZLJL(effectLIZ) && !C699860RQn.LJIILJJIL(effectLIZ.getExtra(), "have_music") && !C699860RQn.LJIIJJI(effectLIZ)) {
                try {
                    objCreateFailure = Boolean.valueOf(((JsonObject) GsonUtil.getGson().fromJson(C699860RQn.LJIIIIZZ(effectLIZ, "tool_music"), JsonObject.class)).get("not_recommend_music").getAsBoolean());
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sho.sho25", "not1rec2mu", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                Boolean bool = Boolean.FALSE;
                if (Result.m1872isFailureimpl(objCreateFailure)) {
                    objCreateFailure = bool;
                }
                if (!((Boolean) objCreateFailure).booleanValue()) {
                    if (session instanceof C700330RSi) {
                        if (!C701690RXo.LJ().LIZIZ && !this.a.LJLLLL() && !ABManager.getInstance().getBooleanValue(true, "disable_record_page_effect_auto_music_selection", 31744, false)) {
                            ThreadExtensionKt.LIZIZ(new ALambdaS541S0200000_16(this, effectLIZ, 129));
                        }
                    } else {
                        if (session instanceof C700320RSh) {
                            Function1<C0RGI, Unit> function1 = this.c;
                            this.f.getValue().getClass();
                            function1.invoke(RecommendMusicModule.LIZJ);
                            this.d.invoke();
                            return stickerHandleResponseLIZ;
                        }
                        throw new NoWhenBranchMatchedException();
                    }
                }
            }
            Function1<C0RGI, Unit> function12 = this.c;
            this.f.getValue().getClass();
            function12.invoke(RecommendMusicModule.LIZJ);
            return stickerHandleResponseLIZ;
        }
        return stickerHandleResponseLIZ;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public RecommendMusicStickerHandler(ShortVideoContext shortVideoContext, C0RHL stickerApiComponent, Function1<? super C0RGI, Unit> applyMusic, Function0<Unit> stopMusic, Function0<Unit> resumeBGM) {
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        Intrinsics.checkNotNullParameter(stickerApiComponent, "stickerApiComponent");
        Intrinsics.checkNotNullParameter(applyMusic, "applyMusic");
        Intrinsics.checkNotNullParameter(stopMusic, "stopMusic");
        Intrinsics.checkNotNullParameter(resumeBGM, "resumeBGM");
        this.a = shortVideoContext;
        this.b = stickerApiComponent;
        this.c = applyMusic;
        this.d = stopMusic;
        this.e = resumeBGM;
        this.f = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(847));
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 1211));
    }
}
