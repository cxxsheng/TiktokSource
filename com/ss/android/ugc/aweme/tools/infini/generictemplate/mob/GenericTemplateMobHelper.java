package com.ss.android.ugc.aweme.tools.infini.generictemplate.mob;

import X.AbstractC2274651Dts;
import X.C0UCT;
import X.C0UCW;
import X.C0UCX;
import X.C425320GfH;
import X.C432460Gqn;
import X.C757910ThS;
import X.C772660UCn;
import X.C772700UCr;
import X.InterfaceC1373650lk0;
import X.InterfaceC1826950xX8;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateModel;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.shortvideo.editmodel.MvMobModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.sticker.mob.InfiniPageMobParamsDelegate;
import com.ss.android.ugc.aweme.sticker.util.GenericTemplateExtKt;
import com.ss.android.ugc.aweme.tools.infini.generictemplate.mob.GenericTemplateMobHelper;
import com.ss.android.ugc.aweme.utils.MobMvTypeUnifiedSwitch;
import java.util.Map;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS104S0110000_36;
import kotlin.jvm.internal.ALambdaS161S1100000_36;
import kotlin.jvm.internal.ALambdaS20S1110000_36;
import kotlin.jvm.internal.ALambdaS23S2000000_16;
import kotlin.jvm.internal.ALambdaS509S0200000_36;
import kotlin.jvm.internal.ALambdaS84S0201000_36;
import kotlin.jvm.internal.ALambdaS920S0100000_36;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes31.dex */
public final class GenericTemplateMobHelper implements C0UCX {
    public final InterfaceC1826950xX8 LIZ;
    public final LifecycleOwner LIZIZ;
    public final CreationData LIZJ;
    public int LIZLLL;
    public InterfaceC1373650lk0 LJ;
    public Long LJFF;
    public boolean LJI;
    public boolean LJII;
    public int LJIIIIZZ;

    @Override // X.C0UCX
    public final void LJIIJJI() {
        this.LJ = null;
    }

    @Override // X.C0UCX
    public final void LJIILJJIL() {
        this.LIZLLL = 0;
    }

    @Override // X.C0UCX
    public final void LJIIZILJ() {
        this.LJIIIIZZ = 0;
    }

    @Override // X.C0UCX
    public final InterfaceC1373650lk0 LIZLLL() {
        return this.LJ;
    }

    @Override // X.C0UCX
    public final void LIZJ() {
        CreativeMonitorExperiment.LJII("video_edit_mv_exit_toast_show", new ALambdaS920S0100000_36(this, 561));
    }

    @Override // X.C0UCX
    public final void LJIILIIL() {
        CreativeMonitorExperiment.LJII("click_back_video_edit_mv", new ALambdaS920S0100000_36(this, 559));
    }

    @Override // X.C0UCX
    public final void LJFF() {
        InterfaceC1373650lk0 interfaceC1373650lk0 = this.LJ;
        if (interfaceC1373650lk0 == null || !this.LJII) {
            return;
        }
        CreativeMonitorExperiment.LJII("mv_template_play_finish", new ALambdaS509S0200000_36(this, interfaceC1373650lk0, 98));
    }

    @Override // X.C0UCX
    public final void LJIIIIZZ() {
        CreativeMonitorExperiment.LJII("save_mv_edit", new ALambdaS920S0100000_36(this, 558));
        LIZ(null, "");
    }

    @Override // X.C0UCX
    public final void LJIILLIIL() {
        CreativeMonitorExperiment.LJII("click_video_edit_mv_exit", new ALambdaS920S0100000_36(this, 560));
        LIZ(null, "");
    }

    @Override // X.C0UCX
    public final void LJIIJ(Long l) {
        this.LJFF = l;
    }

    @Override // X.C0UCX
    public final void LJIJ(boolean z) {
        this.LJII = z;
    }

    @Override // X.C0UCX
    public final void LJII(boolean z) {
        CreativeMonitorExperiment.LJII("cancel_mv_edit", new ALambdaS104S0110000_36(this, z, 13));
    }

    @Override // X.C0UCX
    public final void LJIJI(String enterMethod) {
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        CreativeMonitorExperiment.LJII("click_ai_upload_entrance", new ALambdaS161S1100000_36(this, enterMethod, 24));
    }

    public final String LJIJJLI(InterfaceC1373650lk0 interfaceC1373650lk0) {
        String id;
        String fromMvSource;
        MvMobModel mvMobModelLJIILL = this.LIZ.LJIILL();
        if (mvMobModelLJIILL != null) {
            if (interfaceC1373650lk0 != null) {
                id = interfaceC1373650lk0.getId();
            } else {
                id = null;
            }
            if (mvMobModelLJIILL.isInsertMV(id)) {
                MvMobModel mvMobModelLJIILL2 = this.LIZ.LJIILL();
                if (mvMobModelLJIILL2 == null || (fromMvSource = mvMobModelLJIILL2.getFromMvSource()) == null) {
                    return "default";
                }
                return fromMvSource;
            }
        }
        if (CreationReviewerExtKt.LJJJJJ(this.LIZJ, null).length() > 0) {
            return CreationReviewerExtKt.LJJJJJ(this.LIZJ, null);
        }
        if (CreationReviewerExtKt.L(this.LIZJ)) {
            return "edit_ai_video_upload";
        }
        return "edit_ai_upload";
    }

    public final EventMapBuilder LJIJJ(String str) {
        Object objValueOf;
        Object objValueOf2;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        String strShootWay = this.LIZ.shootWay();
        if (strShootWay == null) {
            strShootWay = "direct_shoot";
        }
        eventMapBuilderNewBuilder.appendParam("shoot_way", strShootWay);
        String strLJI = this.LIZ.LJI();
        if (strLJI == null) {
            strLJI = "video_edit_page";
        }
        eventMapBuilderNewBuilder.appendParam("enter_from", strLJI);
        String strLIZLLL = this.LIZ.LIZLLL();
        Object objValueOf3 = "";
        if (strLIZLLL == null) {
            strLIZLLL = "";
        }
        eventMapBuilderNewBuilder.appendParam("creation_id", strLIZLLL);
        if (str == null && (str = this.LIZ.LJII()) == null) {
            str = "";
        }
        eventMapBuilderNewBuilder.appendParam("enter_method", str);
        eventMapBuilderNewBuilder.appendParam("is_multi_content", 1);
        String strLIZIZ = this.LIZ.LIZIZ();
        if (strLIZIZ == null) {
            strLIZIZ = "";
        }
        eventMapBuilderNewBuilder.appendParam("content_source", strLIZIZ);
        String strContentType = this.LIZ.contentType();
        if (strContentType == null) {
            strContentType = "multi_photo";
        }
        eventMapBuilderNewBuilder.appendParam("content_type", strContentType);
        Pair<Integer, Integer> pairLIZJ = this.LIZ.LIZJ();
        if (pairLIZJ == null) {
            objValueOf = "";
        } else {
            objValueOf = Integer.valueOf(pairLIZJ.getSecond().intValue());
        }
        eventMapBuilderNewBuilder.appendParam("pic_cnt", objValueOf);
        Pair<Integer, Integer> pairLIZJ2 = this.LIZ.LIZJ();
        if (pairLIZJ2 == null) {
            objValueOf2 = "";
        } else {
            objValueOf2 = Integer.valueOf(pairLIZJ2.getFirst().intValue());
        }
        eventMapBuilderNewBuilder.appendParam("video_cnt", objValueOf2);
        Triple<Integer, Integer, Integer> tripleLJJIIJZLJL = this.LIZ.LJJIIJZLJL();
        if (tripleLJJIIJZLJL != null) {
            objValueOf3 = Integer.valueOf(tripleLJJIIJZLJL.getThird().intValue());
        }
        eventMapBuilderNewBuilder.appendParam("live_cnt", objValueOf3);
        return eventMapBuilderNewBuilder;
    }

    @Override // X.C0UCX
    public final void LIZ(final InterfaceC1373650lk0 interfaceC1373650lk0, final String tabName) {
        Intrinsics.checkNotNullParameter(tabName, "tabName");
        Long l = this.LJFF;
        if (l != null) {
            final long jLongValue = l.longValue();
            final InterfaceC1373650lk0 interfaceC1373650lk02 = this.LJ;
            if (interfaceC1373650lk02 == null) {
                return;
            }
            CreativeMonitorExperiment.LJII("mv_template_play_time", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.tools.infini.generictemplate.mob.GenericTemplateMobHelper$mobTemplatePlayFinish$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                /* JADX WARN: Removed duplicated region for block: B:14:0x0066  */
                @Override // kotlin.jvm.functions.Function1
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public /* bridge */ /* synthetic */ kotlin.Unit invoke(com.ss.android.ugc.aweme.app.event.EventMapBuilder r5) {
                    /*
                        r4 = this;
                        com.ss.android.ugc.aweme.app.event.EventMapBuilder r5 = (com.ss.android.ugc.aweme.app.event.EventMapBuilder) r5
                        java.lang.String r0 = "$this$creativeMobEvent"
                        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
                        com.ss.android.ugc.aweme.tools.infini.generictemplate.mob.GenericTemplateMobHelper r1 = r4.this$0
                        java.lang.String r0 = "edit_template_preview_page"
                        com.ss.android.ugc.aweme.app.event.EventMapBuilder r0 = r1.LJIJJ(r0)
                        java.util.Map r0 = r0.builder()
                        r5.appendParam(r0)
                        com.ss.android.ugc.aweme.tools.infini.generictemplate.mob.GenericTemplateMobHelper r2 = r4.this$0
                        X.0lk0 r1 = r3
                        int r0 = r2.LIZLLL
                        com.ss.android.ugc.aweme.app.event.EventMapBuilder r0 = r2.LJIL(r1, r0)
                        java.util.Map r0 = r0.builder()
                        r5.appendParam(r0)
                        long r2 = java.lang.System.currentTimeMillis()
                        long r0 = r4
                        long r2 = r2 - r0
                        java.lang.String r1 = java.lang.String.valueOf(r2)
                        java.lang.String r0 = "duration"
                        r5.appendParam(r0, r1)
                        com.ss.android.ugc.aweme.tools.infini.generictemplate.mob.GenericTemplateMobHelper r0 = r4.this$0
                        int r1 = r0.LJIIIIZZ
                        java.lang.String r0 = "all_duration"
                        r5.appendParam(r0, r1)
                        java.lang.String r0 = r6
                        int r0 = r0.length()
                        r2 = 1
                        if (r0 <= 0) goto L61
                        com.ss.android.ugc.aweme.tools.infini.generictemplate.mob.GenericTemplateMobHelper r0 = r4.this$0
                        X.0xX8 r0 = r0.LIZ
                        com.ss.android.ugc.aweme.shortvideo.editmodel.MvMobModel r1 = r0.LJIILL()
                        if (r1 == 0) goto L66
                        X.0lk0 r0 = r7
                        if (r0 == 0) goto L64
                        java.lang.String r0 = r0.getId()
                    L5b:
                        boolean r0 = r1.isInsertMV(r0)
                        if (r0 != r2) goto L66
                    L61:
                        kotlin.Unit r0 = kotlin.Unit.INSTANCE
                        return r0
                    L64:
                        r0 = 0
                        goto L5b
                    L66:
                        com.ss.android.ugc.aweme.tools.infini.generictemplate.mob.GenericTemplateMobHelper r0 = r4.this$0
                        com.ss.android.ugc.aweme.shortvideo.infini.CreationData r1 = r0.LIZJ
                        java.lang.String r0 = r6
                        java.lang.String r1 = X.C0UCW.LIZIZ(r1, r0)
                        java.lang.String r0 = "mv_source"
                        r5.appendParam(r0, r1)
                        goto L61
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.generictemplate.mob.GenericTemplateMobHelper$mobTemplatePlayFinish$1.invoke(java.lang.Object):java.lang.Object");
                }
            });
        }
    }

    @Override // X.C0UCX
    public final void LIZIZ(String musicId, String shootWay) {
        Intrinsics.checkNotNullParameter(musicId, "musicId");
        Intrinsics.checkNotNullParameter(shootWay, "shootWay");
        CreativeMonitorExperiment.LJII("music_ai_sync_select", new ALambdaS23S2000000_16(shootWay, musicId, 13));
    }

    @Override // X.C0UCX
    public final void LJI(InterfaceC1373650lk0 model, int i) {
        Intrinsics.checkNotNullParameter(model, "model");
        CreativeMonitorExperiment.LJII("show_mv_template", new ALambdaS84S0201000_36(this, model, i, 5));
    }

    @Override // X.C0UCX
    public final void LJIIIZ(String enterMethod, boolean z) {
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        CreativeMonitorExperiment.LJII("enter_template_preview_page", new ALambdaS20S1110000_36(this, enterMethod, z, 3));
        if (this.LJI) {
            this.LJI = false;
        }
    }

    @Override // X.C0UCX
    public final void LJIIL(String musicId, String shootWay) {
        Intrinsics.checkNotNullParameter(musicId, "musicId");
        Intrinsics.checkNotNullParameter(shootWay, "shootWay");
        CreativeMonitorExperiment.LJII("music_ai_sync_show", new ALambdaS23S2000000_16(shootWay, musicId, 14));
    }

    public final EventMapBuilder LJIL(InterfaceC1373650lk0 interfaceC1373650lk0, int i) {
        String id;
        String strLJI;
        C0UCT c0uct;
        int i2;
        C0UCT c0uct2;
        CKGenericTemplateModel cKGenericTemplateModel;
        Map<String, Object> business_data;
        Object obj;
        String id2;
        long sub_type;
        C0UCT c0uct3;
        CKGenericTemplateModel cKGenericTemplateModel2;
        CKGenericTemplateModel cKGenericTemplateModel3;
        String requestId;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        String str = "";
        if (interfaceC1373650lk0 == null || (id = interfaceC1373650lk0.getId()) == null) {
            id = "";
        }
        eventMapBuilderNewBuilder.appendParam("mv_id", id);
        eventMapBuilderNewBuilder.appendParam("mv_index", i);
        if (interfaceC1373650lk0 != null && (requestId = interfaceC1373650lk0.getRequestId()) != null) {
            str = requestId;
        }
        eventMapBuilderNewBuilder.appendParam("mv_request_id", str);
        eventMapBuilderNewBuilder.appendParam("mv_source", LJIJJLI(interfaceC1373650lk0));
        if (interfaceC1373650lk0 == null || (strLJI = interfaceC1373650lk0.LJI()) == null) {
            strLJI = "null-3";
        }
        eventMapBuilderNewBuilder.appendParam("mv_ability", strLJI);
        boolean z = interfaceC1373650lk0 instanceof C0UCT;
        String id3 = null;
        if (z) {
            c0uct = (C0UCT) interfaceC1373650lk0;
        } else {
            c0uct = null;
        }
        if (c0uct != null && (cKGenericTemplateModel3 = c0uct.LIZ) != null && C432460Gqn.LIZ(cKGenericTemplateModel3)) {
            i2 = 1;
        } else {
            i2 = 0;
        }
        eventMapBuilderNewBuilder.appendParam("is_same_music", i2);
        eventMapBuilderNewBuilder.appendParam("is_same_music_mv", interfaceC1373650lk0 instanceof C772660UCn ? 1 : 0);
        MvMobModel mvMobModelLJIILL = this.LIZ.LJIILL();
        if (interfaceC1373650lk0 != null) {
            id3 = interfaceC1373650lk0.getId();
        }
        C757910ThS.LIZJ(eventMapBuilderNewBuilder, mvMobModelLJIILL, id3);
        eventMapBuilderNewBuilder.appendParam("mv_use_method", this.LIZ.LJJI());
        if (interfaceC1373650lk0 != null && (id2 = interfaceC1373650lk0.getId()) != null && !Intrinsics.areEqual(id2, "none")) {
            int type = (int) interfaceC1373650lk0.getType();
            boolean zLIZ = MobMvTypeUnifiedSwitch.LIZ();
            if ((interfaceC1373650lk0 instanceof C0UCT) && (c0uct3 = (C0UCT) interfaceC1373650lk0) != null && (cKGenericTemplateModel2 = c0uct3.LIZ) != null) {
                sub_type = cKGenericTemplateModel2.getSub_type();
            } else {
                sub_type = 0;
            }
            eventMapBuilderNewBuilder.appendParam("mv_type", GenericTemplateExtKt.LJ(zLIZ, type, Long.valueOf(sub_type)));
        }
        String strLJIJJ = this.LIZ.LJIJJ();
        if (strLJIJJ != null && (true ^ StringsKt__StringsKt.isBlank(strLJIJJ))) {
            eventMapBuilderNewBuilder.appendParam("is_posterior_upload_type", strLJIJJ);
        }
        String strLJJIII = this.LIZ.LJJIII();
        if (strLJJIII != null) {
            eventMapBuilderNewBuilder.appendParam("plus_icon_type", strLJJIII);
        }
        if (z && (c0uct2 = (C0UCT) interfaceC1373650lk0) != null && (cKGenericTemplateModel = c0uct2.LIZ) != null && (business_data = cKGenericTemplateModel.getBusiness_data()) != null && (obj = business_data.get("provider")) != null) {
            eventMapBuilderNewBuilder.appendParam("mv_provider", obj);
        }
        return eventMapBuilderNewBuilder;
    }

    public GenericTemplateMobHelper(InfiniPageMobParamsDelegate baseMobParams, AbstractC2274651Dts lifecycleOwner, CreationData creationData) {
        Intrinsics.checkNotNullParameter(baseMobParams, "baseMobParams");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        this.LIZ = baseMobParams;
        this.LIZIZ = lifecycleOwner;
        this.LIZJ = creationData;
        lifecycleOwner.getLifecycle().addObserver(new ByteXGenericLifecycleObserver() { // from class: X.0xXD
            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner2, Lifecycle.Event event) {
                if (event == Lifecycle.Event.ON_STOP) {
                    onStop();
                } else if (event == Lifecycle.Event.ON_RESUME) {
                    onResume();
                }
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_STOP)
            public final void onStop() {
                GenericTemplateMobHelper genericTemplateMobHelper = this.a;
                if (genericTemplateMobHelper.LJII) {
                    genericTemplateMobHelper.LIZ(null, "");
                }
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
            public final void onResume() {
                GenericTemplateMobHelper genericTemplateMobHelper = this.a;
                if (genericTemplateMobHelper.LJII) {
                    genericTemplateMobHelper.LJFF = Long.valueOf(System.currentTimeMillis());
                    GenericTemplateMobHelper genericTemplateMobHelper2 = this.a;
                    InterfaceC1373650lk0 interfaceC1373650lk0 = genericTemplateMobHelper2.LJ;
                    if (interfaceC1373650lk0 != null) {
                        genericTemplateMobHelper2.LJ(interfaceC1373650lk0, genericTemplateMobHelper2.LIZLLL, genericTemplateMobHelper2.LJIIIIZZ, "");
                    }
                }
            }
        });
        this.LJI = true;
    }

    @Override // X.C0UCX
    public final void LJIILL(final int i, final InterfaceC1373650lk0 model, final boolean z, final String tabName) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(tabName, "tabName");
        CreativeMonitorExperiment.LJII("select_mv_template", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.tools.infini.generictemplate.mob.GenericTemplateMobHelper$mobTemplateClick$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                String str;
                C0UCT c0uct;
                CKGenericTemplateModel cKGenericTemplateModel;
                MvMobModel mvMobModelLJIILL;
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                creativeMobEvent.appendParam(this.this$0.LJIJJ("edit_template_preview_page").builder());
                creativeMobEvent.appendParam(this.this$0.LJIL(model, i).builder());
                if (z) {
                    str = "auto";
                } else {
                    str = "click";
                }
                creativeMobEvent.appendParam("click_type", str);
                if (tabName.length() > 0 && ((mvMobModelLJIILL = this.this$0.LIZ.LJIILL()) == null || !mvMobModelLJIILL.isInsertMV(model.getId()))) {
                    creativeMobEvent.appendParam("mv_source", C0UCW.LIZIZ(this.this$0.LIZJ, tabName));
                }
                InterfaceC1373650lk0 interfaceC1373650lk0 = model;
                String bizExtra = null;
                if ((interfaceC1373650lk0 instanceof C0UCT) && (c0uct = (C0UCT) interfaceC1373650lk0) != null && (cKGenericTemplateModel = c0uct.LIZ) != null) {
                    bizExtra = cKGenericTemplateModel.getBizExtra();
                }
                C425320GfH.LIZJ("select_mv_template", bizExtra, creativeMobEvent);
                return Unit.INSTANCE;
            }
        });
    }

    @Override // X.C0UCX
    public final void LJ(final InterfaceC1373650lk0 interfaceC1373650lk0, final int i, int i2, final String tabName) {
        final InterfaceC1373650lk0 interfaceC1373650lk02;
        Intrinsics.checkNotNullParameter(tabName, "tabName");
        if (interfaceC1373650lk0 == null) {
            interfaceC1373650lk02 = this.LJ;
            if (interfaceC1373650lk02 == null) {
                return;
            }
        } else {
            interfaceC1373650lk02 = interfaceC1373650lk0;
        }
        if (interfaceC1373650lk0 instanceof C772700UCr) {
            return;
        }
        this.LJFF = Long.valueOf(System.currentTimeMillis());
        CreativeMonitorExperiment.LJII("mv_template_play", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.tools.infini.generictemplate.mob.GenericTemplateMobHelper$mobTemplatePlay$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX WARN: Removed duplicated region for block: B:14:0x004d  */
            @Override // kotlin.jvm.functions.Function1
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public /* bridge */ /* synthetic */ kotlin.Unit invoke(com.ss.android.ugc.aweme.app.event.EventMapBuilder r4) {
                /*
                    r3 = this;
                    com.ss.android.ugc.aweme.app.event.EventMapBuilder r4 = (com.ss.android.ugc.aweme.app.event.EventMapBuilder) r4
                    java.lang.String r0 = "$this$creativeMobEvent"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
                    com.ss.android.ugc.aweme.tools.infini.generictemplate.mob.GenericTemplateMobHelper r1 = r3.this$0
                    java.lang.String r0 = "edit_template_preview_page"
                    com.ss.android.ugc.aweme.app.event.EventMapBuilder r0 = r1.LJIJJ(r0)
                    java.util.Map r0 = r0.builder()
                    r4.appendParam(r0)
                    com.ss.android.ugc.aweme.tools.infini.generictemplate.mob.GenericTemplateMobHelper r2 = r3.this$0
                    X.0lk0 r1 = r3
                    int r0 = r4
                    com.ss.android.ugc.aweme.app.event.EventMapBuilder r0 = r2.LJIL(r1, r0)
                    java.util.Map r0 = r0.builder()
                    r4.appendParam(r0)
                    java.lang.String r0 = r5
                    int r0 = r0.length()
                    r2 = 1
                    if (r0 <= 0) goto L48
                    com.ss.android.ugc.aweme.tools.infini.generictemplate.mob.GenericTemplateMobHelper r0 = r3.this$0
                    X.0xX8 r0 = r0.LIZ
                    com.ss.android.ugc.aweme.shortvideo.editmodel.MvMobModel r1 = r0.LJIILL()
                    if (r1 == 0) goto L4d
                    X.0lk0 r0 = r6
                    if (r0 == 0) goto L4b
                    java.lang.String r0 = r0.getId()
                L42:
                    boolean r0 = r1.isInsertMV(r0)
                    if (r0 != r2) goto L4d
                L48:
                    kotlin.Unit r0 = kotlin.Unit.INSTANCE
                    return r0
                L4b:
                    r0 = 0
                    goto L42
                L4d:
                    com.ss.android.ugc.aweme.tools.infini.generictemplate.mob.GenericTemplateMobHelper r0 = r3.this$0
                    com.ss.android.ugc.aweme.shortvideo.infini.CreationData r1 = r0.LIZJ
                    java.lang.String r0 = r5
                    java.lang.String r1 = X.C0UCW.LIZIZ(r1, r0)
                    java.lang.String r0 = "mv_source"
                    r4.appendParam(r0, r1)
                    goto L48
                */
                throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.generictemplate.mob.GenericTemplateMobHelper$mobTemplatePlay$1.invoke(java.lang.Object):java.lang.Object");
            }
        });
        this.LJ = interfaceC1373650lk02;
        this.LIZLLL = i;
        this.LJIIIIZZ = i2;
    }
}
