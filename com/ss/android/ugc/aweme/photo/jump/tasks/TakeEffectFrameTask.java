package com.ss.android.ugc.aweme.photo.jump.tasks;

import X.AbstractC753930Tb2;
import X.C0R8G;
import X.C0R93;
import X.C0R9E;
import X.C0T42;
import X.C418540GMn;
import X.C697930RJc;
import X.C698080RJr;
import X.InterfaceC1759540vmP;
import X.InterfaceC688630Qt0;
import X.InterfaceC692890Qzs;
import android.graphics.Bitmap;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.asve.recorder.media.IMediaController;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.property.ToolShootPhotoFixPreviewStop;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.performance.ipm.IPM;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS371S0000000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes9.dex */
public final class TakeEffectFrameTask extends AbstractC753930Tb2 {
    public final IMediaController a;
    public final Function0<InterfaceC692890Qzs> b;
    public final Function0<InterfaceC688630Qt0> c;

    @Override // X.AbstractC753930Tb2
    public final void LIZJ(C0T42 args, final C0R93 nodeCallback) {
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(nodeCallback, "nodeCallback");
        Iterator<T> it = args.LIZ.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (next instanceof ShortVideoContext) {
                if (next != null) {
                    final ShortVideoContext shortVideoContext = (ShortVideoContext) next;
                    Iterator<T> it2 = args.LIZ.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            break;
                        }
                        Object next2 = it2.next();
                        if (next2 instanceof C697930RJc) {
                            if (next2 != null) {
                                final C697930RJc c697930RJc = (C697930RJc) next2;
                                final Ref.ObjectRef objectRef = new Ref.ObjectRef();
                                IMediaController iMediaController = this.a;
                                if (iMediaController != null) {
                                    iMediaController.LJJ(c697930RJc.LJI, c697930RJc.LIZJ, c697930RJc.LIZLLL, c697930RJc.LIZIZ, null, new Function2<Bitmap, Integer, Unit>() { // from class: com.ss.android.ugc.aweme.photo.jump.tasks.TakeEffectFrameTask$run$1
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        {
                                            super(2);
                                        }

                                        /* JADX WARN: Type inference failed for: r3v1, types: [T, X.0R8G] */
                                        @Override // kotlin.jvm.functions.Function2
                                        public /* bridge */ /* synthetic */ Unit invoke(Bitmap bitmap, Integer num) {
                                            boolean z;
                                            int iIntValue;
                                            String effectId;
                                            String strLJIIJ;
                                            int i;
                                            int i2;
                                            IMediaController iMediaController2;
                                            Effect currentEffect;
                                            Effect currentEffect2;
                                            Bitmap bitmap2 = bitmap;
                                            Integer num2 = num;
                                            if (bitmap2 != null && num2 != null && num2.intValue() == 0) {
                                                z = true;
                                            } else {
                                                z = false;
                                            }
                                            Boolean boolValueOf = Boolean.valueOf(z);
                                            if (num2 != null) {
                                                iIntValue = num2.intValue();
                                            } else {
                                                iIntValue = -1;
                                            }
                                            Integer numValueOf = Integer.valueOf(iIntValue);
                                            InterfaceC688630Qt0 interfaceC688630Qt0Invoke = this.this$0.c.invoke();
                                            if (interfaceC688630Qt0Invoke != null && (currentEffect2 = interfaceC688630Qt0Invoke.getCurrentEffect()) != null) {
                                                effectId = currentEffect2.getEffectId();
                                            } else {
                                                effectId = null;
                                            }
                                            InterfaceC688630Qt0 interfaceC688630Qt0Invoke2 = this.this$0.c.invoke();
                                            if (interfaceC688630Qt0Invoke2 != null && (currentEffect = interfaceC688630Qt0Invoke2.getCurrentEffect()) != null) {
                                                strLJIIJ = C418540GMn.LJIIJ(currentEffect);
                                            } else {
                                                strLJIIJ = null;
                                            }
                                            C698080RJr.LIZIZ(LiveAudienceAvatarConfig.DEFAULT, boolValueOf, numValueOf, effectId, strLJIIJ, true, true, false, "infini_single_normal_effect");
                                            if (bitmap2 != null && num2 != null && num2.intValue() == 0) {
                                                IPM.LIZ.LIZLLL("tool_perf_start_record", "ve_callback", null, AFLambdaS371S0000000_16.get$arr$(131));
                                            } else {
                                                IPM ipm = IPM.LIZ;
                                                StringBuilder sb = StringBuilderCache.get();
                                                sb.append("client_ve_callback_error: ");
                                                sb.append(num2);
                                                ipm.LIZJ(1L, null, "tool_perf_start_record", StringBuilderCache.release(sb), null);
                                            }
                                            if (shortVideoContext.LJJJI()) {
                                                i = c697930RJc.LIZLLL;
                                            } else {
                                                i = c697930RJc.LIZJ;
                                            }
                                            if (shortVideoContext.LJJJI()) {
                                                i2 = c697930RJc.LIZJ;
                                            } else {
                                                i2 = c697930RJc.LIZLLL;
                                            }
                                            objectRef.element = new C0R8G(i, i2, c697930RJc.LJI, bitmap2, null, 0, false, null, null, null, 1008);
                                            if (((Boolean) ToolShootPhotoFixPreviewStop.LIZ.getValue()).booleanValue() && (iMediaController2 = this.this$0.a) != null) {
                                                iMediaController2.LJJJLZIJ(null);
                                            }
                                            nodeCallback.LIZIZ(new C0R9E(objectRef.element, null), false);
                                            return Unit.INSTANCE;
                                        }
                                    }, new InterfaceC1759540vmP() { // from class: X.0RJl
                                        @Override // X.InterfaceC1759540vmP
                                        public final void LIZ(HashMap<String, String> infoMap) {
                                            Intrinsics.checkNotNullParameter(infoMap, "infoMap");
                                            InterfaceC692890Qzs interfaceC692890QzsInvoke = this.LIZ.b.invoke();
                                            if (interfaceC692890QzsInvoke != null) {
                                                interfaceC692890QzsInvoke.xR0(infoMap);
                                            }
                                        }
                                    }, c697930RJc.LJ, shortVideoContext.N6);
                                    return;
                                }
                                return;
                            }
                        }
                    }
                    throw new NullPointerException("null cannot be cast to non-null type com.ss.android.ugc.aweme.photo.jump.ShootPhotoParams");
                }
            }
        }
        throw new NullPointerException("null cannot be cast to non-null type com.ss.android.ugc.aweme.shortvideo.ShortVideoContext");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public TakeEffectFrameTask(IMediaController iMediaController, Function0<? extends InterfaceC692890Qzs> recordControlApi, Function0<? extends InterfaceC688630Qt0> stickerApi) {
        Intrinsics.checkNotNullParameter(recordControlApi, "recordControlApi");
        Intrinsics.checkNotNullParameter(stickerApi, "stickerApi");
        this.a = iMediaController;
        this.b = recordControlApi;
        this.c = stickerApi;
    }
}
