package com.ss.android.ugc.gamora.recorder.dockbar.v3;

import X.C0RHL;
import X.C0RHT;
import X.C0RHU;
import X.C0RHV;
import X.C0RHW;
import X.C700060RRh;
import X.InterfaceC700130RRo;
import android.content.Context;
import android.view.View;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.ss.android.ugc.aweme.effectplatform.EffectPlatformExtension;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.property.EffectPreloadConfig;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.sticker.slideslip.refactor.EnterRecordPreloadModel;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.gamora.recorder.recommendsticker.MusicRecommendStickerViewModel;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.ALambdaS482S0200000_9;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class RecordDockBarEffectSlotItem$bindView$1 implements View.OnClickListener {
    public final /* synthetic */ RecordDockBarEffectSlotItem a;

    public RecordDockBarEffectSlotItem$bindView$1(RecordDockBarEffectSlotItem recordDockBarEffectSlotItem) {
        this.a = recordDockBarEffectSlotItem;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ(this, view);
        } else {
            OperateMonitor.onClick(view, RecordDockBarEffectSlotItem$bindView$1.class.getName());
            LIZ(this, view);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0066  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ(com.ss.android.ugc.gamora.recorder.dockbar.v3.RecordDockBarEffectSlotItem$bindView$1 r6, android.view.View r7) {
        /*
            com.ss.android.ugc.gamora.recorder.dockbar.v3.RecordDockBarEffectSlotItem r0 = r6.a
            kotlin.jvm.functions.Function0<java.lang.Boolean> r0 = r0.a
            r2 = 1
            if (r0 == 0) goto L2c
            java.lang.Object r0 = r0.invoke()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 != r2) goto L2c
            r0 = 1
        L14:
            r4 = 0
            if (r0 != 0) goto L73
            com.ss.android.ugc.gamora.recorder.dockbar.v3.RecordDockBarEffectSlotItem r0 = r6.a
            com.bytedance.objectcontainer.ObjectContainer r1 = r0.d
            java.lang.Class<X.0QzY> r0 = X.InterfaceC692690QzY.class
            java.lang.Object r0 = r1.LJIILIIL(r4, r0)
            X.0QzY r0 = (X.InterfaceC692690QzY) r0
            if (r0 == 0) goto L2e
            boolean r0 = r0.UY0()
            if (r0 != r2) goto L2e
            goto L73
        L2c:
            r0 = 0
            goto L14
        L2e:
            com.ss.android.ugc.gamora.recorder.dockbar.v3.RecordDockBarEffectSlotItem r0 = r6.a
            com.bytedance.objectcontainer.ObjectContainer r1 = r0.d
            java.lang.Class<X.0RHL> r0 = X.C0RHL.class
            java.lang.Object r5 = r1.LJIILIIL(r4, r0)
            X.0RHL r5 = (X.C0RHL) r5
            com.ss.android.ugc.gamora.recorder.dockbar.v3.RecordDockBarEffectSlotItem r0 = r6.a
            com.bytedance.objectcontainer.ObjectContainer r1 = r0.d
            java.lang.Class<X.0RHT> r0 = X.C0RHT.class
            java.lang.Object r3 = r1.LJIILIIL(r4, r0)
            X.0RHT r3 = (X.C0RHT) r3
            if (r5 == 0) goto L66
            X.0RRo r2 = r5.B()
            if (r2 == 0) goto L55
            long r0 = java.lang.System.currentTimeMillis()
            r2.setEffectIconClickTime(r0)
        L55:
            X.0RRo r2 = r5.B()
            if (r2 == 0) goto L60
            r0 = -1
            r2.setEffectTabClickTime(r0)
        L60:
            java.util.List r0 = r5.oM0()
            if (r0 != 0) goto L6a
        L66:
            java.util.List r0 = kotlin.collections.CollectionsKt.emptyList()
        L6a:
            java.util.List r1 = kotlin.collections.CollectionsKt.toMutableList(r0)
            com.ss.android.ugc.gamora.recorder.dockbar.v3.RecordDockBarEffectSlotItem r0 = r6.a
            LIZIZ(r1, r0, r7, r5, r3)
        L73:
            X.0XNM r0 = com.bytedance.android.replay.ReplayContext.LJFF     // Catch: java.lang.Exception -> Lbf
            boolean r0 = r0.LIZIZ     // Catch: java.lang.Exception -> Lbf
            if (r0 == 0) goto Lcb
            X.0XNL r0 = X.C0XNL.LIZLLL     // Catch: java.lang.Exception -> Lbf
            boolean r0 = r0.LIZIZ()     // Catch: java.lang.Exception -> Lbf
            if (r0 == 0) goto Lcb
            java.lang.String r3 = defpackage.v2.LIZ()     // Catch: java.lang.Exception -> Lbf
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> Lbf
            r2.<init>()     // Catch: java.lang.Exception -> Lbf
            long r0 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Exception -> Lbf
            r2.append(r0)     // Catch: java.lang.Exception -> Lbf
            java.lang.String r0 = ",2,"
            r2.append(r0)     // Catch: java.lang.Exception -> Lbf
            java.lang.String r0 = r6.toString()     // Catch: java.lang.Exception -> Lbf
            r2.append(r0)     // Catch: java.lang.Exception -> Lbf
            r1 = 44
            r2.append(r1)     // Catch: java.lang.Exception -> Lbf
            if (r7 == 0) goto Lac
            java.lang.Class r0 = r7.getClass()     // Catch: java.lang.Exception -> Lbf
            java.lang.String r4 = r0.getSimpleName()     // Catch: java.lang.Exception -> Lbf
        Lac:
            r2.append(r4)     // Catch: java.lang.Exception -> Lbf
            r2.append(r1)     // Catch: java.lang.Exception -> Lbf
            r2.append(r3)     // Catch: java.lang.Exception -> Lbf
            java.lang.String r1 = r2.toString()     // Catch: java.lang.Exception -> Lbf
            X.0PsT<java.lang.String> r0 = X.C0XNL.LIZJ     // Catch: java.lang.Exception -> Lbf
            r0.LIZ(r1)     // Catch: java.lang.Exception -> Lbf
            return
        Lbf:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.ga.rec1.doc1.v3.RecordDockBarEffectSlotItem$bindView$1"
            java.lang.String r2 = "com_ss_android_ugc_gamora_recorder_dockbar_v3_RecordDockBarEffectSlotItem$bindView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
        Lcb:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.gamora.recorder.dockbar.v3.RecordDockBarEffectSlotItem$bindView$1.LIZ(com.ss.android.ugc.gamora.recorder.dockbar.v3.RecordDockBarEffectSlotItem$bindView$1, android.view.View):void");
    }

    public static final void LIZIZ(List<C0RHU> list, RecordDockBarEffectSlotItem recordDockBarEffectSlotItem, View view, C0RHL c0rhl, C0RHT c0rht) {
        Effect currentEffect;
        C0RHV c0rhv;
        Effect currentEffect2;
        Effect effectKE0;
        InterfaceC700130RRo interfaceC700130RRoB;
        InterfaceC700130RRo interfaceC700130RRoB2;
        RecordDockBarEffectSlotItem$bindView$1$continuation$interceptResult$1 recordDockBarEffectSlotItem$bindView$1$continuation$interceptResult$1 = new RecordDockBarEffectSlotItem$bindView$1$continuation$interceptResult$1(list, recordDockBarEffectSlotItem, view, c0rhl, c0rht);
        Iterator<C0RHU> it = list.iterator();
        while (true) {
            currentEffect = null;
            if (it.hasNext()) {
                C0RHW c0rhwLIZ = it.next().LIZ(recordDockBarEffectSlotItem$bindView$1$continuation$interceptResult$1);
                it.remove();
                if (c0rhwLIZ instanceof C0RHV) {
                    c0rhv = (C0RHV) c0rhwLIZ;
                    break;
                }
            } else {
                c0rhv = null;
                break;
            }
        }
        EffectPlatformExtension.LJ("sliding_effect_panel");
        EnterRecordPreloadModel.Companion companion = EnterRecordPreloadModel.Companion;
        EnterRecordPreloadModel enterRecordPreloadModel = EffectPreloadConfig.LIZ().getEnterRecordPreloadModel();
        companion.getClass();
        EnterRecordPreloadModel.Companion.LIZ(enterRecordPreloadModel);
        if (c0rhv != null) {
            if (c0rhv.LIZ) {
                Intrinsics.checkNotNull(view);
                if (c0rhl != null && (interfaceC700130RRoB2 = c0rhl.B()) != null) {
                    currentEffect = interfaceC700130RRoB2.getCurrentEffect();
                }
                recordDockBarEffectSlotItem.LJIJ("rec_normal", view, currentEffect);
                return;
            }
            return;
        }
        Intrinsics.checkNotNull(view);
        if (c0rhl != null && (interfaceC700130RRoB = c0rhl.B()) != null) {
            currentEffect2 = interfaceC700130RRoB.getCurrentEffect();
        } else {
            currentEffect2 = null;
        }
        recordDockBarEffectSlotItem.LJIJ(LiveAudienceAvatarConfig.DEFAULT, view, currentEffect2);
        if (c0rht != null) {
            c0rht.t70();
        }
        Object objLJIILIIL = recordDockBarEffectSlotItem.d.LJIILIIL(null, MusicRecommendStickerViewModel.class);
        if (c0rht != null) {
            effectKE0 = c0rht.kE0();
        } else {
            effectKE0 = null;
        }
        if (effectKE0 != null) {
            if (c0rhl != null) {
                c0rhl.Jc("", true);
                C700060RRh.LJFF(c0rhl, CollectionsKt__CollectionsJVMKt.listOf(effectKE0), false, true, null, 0, null, null, false, null, null, 16376);
            }
            if (c0rht != null) {
                c0rht.bP0();
            }
            ShortVideoContext shortVideoContextLJIILLIIL = recordDockBarEffectSlotItem.LJIILLIIL();
            if (shortVideoContextLJIILLIIL != null) {
                CreativeMonitorExperiment.LJII("music_prop_recommend_pop_up_click", new ALambdaS482S0200000_9(shortVideoContextLJIILLIIL, effectKE0, 271));
            }
            Context contextRequireSceneContext = recordDockBarEffectSlotItem.c.requireSceneContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireSceneContext, "requireSceneContext(...)");
            RecordDockBarEffectSlotItem.LJIJJLI(contextRequireSceneContext, c0rhl);
            return;
        }
        if (c0rhl != null) {
            c0rhl.Jc("", true);
            if (objLJIILIIL != null) {
                throw null;
            }
        }
        if (c0rht != null) {
            c0rht.bP0();
        }
        Context contextRequireSceneContext2 = recordDockBarEffectSlotItem.c.requireSceneContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireSceneContext2, "requireSceneContext(...)");
        RecordDockBarEffectSlotItem.LJIJJLI(contextRequireSceneContext2, c0rhl);
    }
}
