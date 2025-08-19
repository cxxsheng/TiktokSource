package com.ss.android.ugc.aweme.sticker.handler;

import X.C0GE0;
import X.C0R66;
import X.C0ROB;
import X.C0RQ2;
import X.C0RQX;
import X.C0RVB;
import X.C0RW2;
import X.C1G59;
import X.C700330RSi;
import X.HandlerC285110Azi;
import X.InterfaceC700130RRo;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.asve.recorder.effect.IEffectController;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.android.ugc.aweme.shortvideo.sticker.AsyncAIEffectUtils;
import com.ss.android.ugc.aweme.sticker.handler.EffectPicTaskHandler;
import com.ss.android.ugc.aweme.sticker.handler.EffectPicTaskHandler$handlePhotoCaptured$1;
import com.ss.android.ugc.aweme.sticker.presenter.handler.session.StickerHandleResponse;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes5.dex */
public final class EffectPicTaskHandler extends C0RQ2 implements C0ROB, ByteXGenericLifecycleObserver {
    public final ObjectContainer b;
    public final AppCompatActivity c;
    public final IEffectController d;
    public final InterfaceC700130RRo e;
    public final ShortVideoContext f;
    public final HandlerC285110Azi g;
    public Effect h;
    public String i;
    public volatile boolean j;
    public final Lazy k;

    @Override // X.C0RQ2
    public final void LJ() {
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
    }

    public final void LJIIIIZZ() {
        if (this.b != null) {
            IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).aigcStickerService().getLoadingActivityService().y7(this.b);
        }
    }

    @Override // X.C0RQ2
    public final boolean LIZLLL(C700330RSi session) {
        Intrinsics.checkNotNullParameter(session, "session");
        return C0RQX.LJIILL(session.LIZ);
    }

    @Override // X.C0RQ2
    public final void LJFF(StickerHandleResponse result, C700330RSi session) {
        String string;
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(session, "session");
        Effect effect = session.LIZ;
        this.h = effect;
        if (C0RQX.LJIILL(effect)) {
            Bundle bundle = session.LJ;
            if (bundle != null) {
                string = bundle.getString("prop_tab_name");
            } else {
                string = null;
            }
            this.i = string;
            AsyncAIEffectUtils asyncAIEffectUtils = AsyncAIEffectUtils.LIZ;
            AsyncAIEffectUtils.LJII = string;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C0ROB
    public final void onMessageReceived(int i, int i2, int i3, final String str) {
        C0RW2 c0rw2;
        int i4;
        MutableLiveData mutableLiveDataLJIIJJI;
        if (C0RQX.LJIILL(this.h) && i == 69 && i3 == 1) {
            if (this.j) {
                C1G59.LJIILIIL(C0GE0.LIZIZ, "onMessageReceived taskReady return");
                return;
            }
            String str2 = this.i;
            if (str2 != null) {
                EditReportModel editReportModel = this.f.getEditReportModel();
                C0RVB c0rvbStickerChanges = this.e.stickerChanges();
                if (c0rvbStickerChanges != null && (mutableLiveDataLJIIJJI = c0rvbStickerChanges.LJIIJJI()) != null) {
                    c0rw2 = (C0RW2) mutableLiveDataLJIIJJI.getValue();
                } else {
                    c0rw2 = null;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("prop_panel_");
                sb.append(str2);
                editReportModel.setPropSelectedFrom(StringBuilderCache.release(sb));
                if (c0rw2 != null) {
                    i4 = c0rw2.LIZJ;
                } else {
                    i4 = 1;
                }
                editReportModel.setPropImprPosition(String.valueOf(i4));
            }
            this.j = true;
            C1G59.LJIILIIL(C0GE0.LIZIZ, "onMessageReceived receive photo");
            this.g.post(new Runnable() { // from class: X.0KoG
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    String effect_id;
                    EffectPicTaskHandler effectPicTaskHandler = this.a;
                    String str3 = str;
                    effectPicTaskHandler.getClass();
                    String str4 = C420520GUd.LIZ;
                    Effect effect = effectPicTaskHandler.h;
                    if (effect != null) {
                        effect_id = effect.getEffect_id();
                    } else {
                        effect_id = null;
                    }
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(System.currentTimeMillis());
                    sb2.append('_');
                    sb2.append(str3);
                    BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new EffectPicTaskHandler$handlePhotoCaptured$1(effectPicTaskHandler, str3, new C522300KTp(str4, effect_id, StringBuilderCache.release(sb2)).LIZIZ(), null), 2, null);
                }
            });
        }
    }

    public EffectPicTaskHandler(ObjectContainer objectContainer, AppCompatActivity activity, IEffectController effectProcessor, InterfaceC700130RRo stickerDataManager, ShortVideoContext shortVideoContext) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(effectProcessor, "effectProcessor");
        Intrinsics.checkNotNullParameter(stickerDataManager, "stickerDataManager");
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        this.b = objectContainer;
        this.c = activity;
        this.d = effectProcessor;
        this.e = stickerDataManager;
        this.f = shortVideoContext;
        HandlerC285110Azi handlerC285110Azi = new HandlerC285110Azi(C0R66.LJIIIIZZ(objectContainer, activity));
        QmiHandler.setName2(handlerC285110Azi, "EffectPicTaskHandler_<init>_safeHandler");
        this.g = handlerC285110Azi;
        this.k = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(465));
    }
}
