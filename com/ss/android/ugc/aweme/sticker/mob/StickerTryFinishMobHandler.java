package com.ss.android.ugc.aweme.sticker.mob;

import X.C0RQ2;
import X.C0RVB;
import X.C0RYS;
import X.C700330RSi;
import X.C771660U8r;
import X.InterfaceC1826950xX8;
import X.InterfaceC700130RRo;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateModel;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.sticker.image.ImageEffect;
import com.ss.android.ugc.aweme.sticker.image.TemplateItem;
import com.ss.android.ugc.aweme.sticker.presenter.handler.session.StickerHandleResponse;
import com.ss.android.ugc.aweme.sticker.template.GenericTemplate;
import com.ss.android.ugc.aweme.sticker.util.GenericTemplateExtKt;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS316S0000000_18;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public class StickerTryFinishMobHandler extends C0RQ2 {
    public static C700330RSi d;
    public static Long e;
    public static final Lazy<C0RYS> f;
    public final InterfaceC1826950xX8 b;
    public final InterfaceC700130RRo c;

    @Override // X.C0RQ2
    public final boolean LIZLLL(C700330RSi session) {
        Intrinsics.checkNotNullParameter(session, "session");
        return true;
    }

    public void LJIIIIZZ(EventMapBuilder param) {
        Intrinsics.checkNotNullParameter(param, "param");
    }

    static {
        new Companion();
        f = LazyKt__LazyJVMKt.lazy(AFLambdaS316S0000000_18.get$arr$(485));
    }

    @Override // X.C0RQ2
    public void LJ() {
        C0RVB c0rvbStickerChanges;
        Companion.LIZ(this.b, true, new StickerTryFinishMobHandler$cancelSticker$1(this));
        e = null;
        InterfaceC700130RRo interfaceC700130RRo = this.c;
        if (interfaceC700130RRo != null && (c0rvbStickerChanges = interfaceC700130RRo.stickerChanges()) != null) {
            c0rvbStickerChanges.LJ();
        }
    }

    @Override // X.C0RQ2
    public final void LJFF(StickerHandleResponse result, C700330RSi session) {
        TemplateItem templateItem;
        Long lLIZJ;
        CKGenericTemplateModel genericTemplateModel;
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(session, "session");
        if (Intrinsics.areEqual(session, d)) {
            return;
        }
        String effectId = session.LIZ.getEffectId();
        if (GenericTemplateExtKt.isGenericTemplate(session.LIZ)) {
            GenericTemplate genericTemplate = GenericTemplateExtKt.toGenericTemplate(session.LIZ);
            if (genericTemplate != null && (genericTemplateModel = genericTemplate.getGenericTemplateModel()) != null) {
                effectId = genericTemplateModel.getTemplate_id();
            } else {
                effectId = null;
            }
        }
        Effect effect = session.LIZ;
        if (effect instanceof ImageEffect) {
            ImageEffect imageEffectLIZ = C771660U8r.LIZ(effect);
            if (imageEffectLIZ != null && (templateItem = imageEffectLIZ.getTemplateItem()) != null && (lLIZJ = templateItem.LIZJ()) != null) {
                effectId = lLIZJ.toString();
            } else {
                return;
            }
        }
        if (effectId != null && effectId.length() != 0) {
            Companion.LIZ(this.b, false, new StickerTryFinishMobHandler$useSticker$1(this));
            d = session;
            e = Long.valueOf(System.currentTimeMillis());
        }
    }

    public StickerTryFinishMobHandler(InterfaceC1826950xX8 baseMobParamsDelegate, InterfaceC700130RRo interfaceC700130RRo, LifecycleOwner lifecycleOwner) {
        Lifecycle lifecycle;
        Intrinsics.checkNotNullParameter(baseMobParamsDelegate, "baseMobParamsDelegate");
        this.b = baseMobParamsDelegate;
        this.c = interfaceC700130RRo;
        if (lifecycleOwner != null && (lifecycle = lifecycleOwner.getLifecycle()) != null) {
            lifecycle.addObserver(new ByteXGenericLifecycleObserver() { // from class: com.ss.android.ugc.aweme.sticker.mob.StickerTryFinishMobHandler.1
                @Override // androidx.lifecycle.LifecycleEventObserver
                public final void onStateChanged(LifecycleOwner lifecycleOwner2, Lifecycle.Event event) {
                    if (event == Lifecycle.Event.ON_STOP) {
                        onStop();
                    }
                }

                @OnLifecycleEvent(Lifecycle.Event.ON_STOP)
                public final void onStop() {
                    C700330RSi c700330RSi = StickerTryFinishMobHandler.d;
                    Companion.LIZ(StickerTryFinishMobHandler.this.b, true, new StickerTryFinishMobHandler$1$onStop$1(StickerTryFinishMobHandler.this));
                }
            });
        }
    }

    public static final class Companion {
        /* JADX WARN: Removed duplicated region for block: B:24:0x0054  */
        /* JADX WARN: Removed duplicated region for block: B:46:0x00b9  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public static void LIZ(final X.InterfaceC1826950xX8 r26, boolean r27, final kotlin.jvm.functions.Function1 r28) {
            /*
                Method dump skipped, instructions count: 274
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.sticker.mob.StickerTryFinishMobHandler.Companion.LIZ(X.0xX8, boolean, kotlin.jvm.functions.Function1):void");
        }
    }
}
