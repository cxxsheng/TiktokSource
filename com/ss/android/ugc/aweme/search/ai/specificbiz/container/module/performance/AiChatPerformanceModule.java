package com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.performance;

import X.C0Z1J;
import X.C0Z1L;
import X.C0Z4H;
import X.C0Z7E;
import X.C0ZHL;
import X.C1176530gc4;
import X.C1178280get;
import X.C1205540hMr;
import X.C1205550hMs;
import X.C1205570hMu;
import X.C1205590hMw;
import X.C1205610hMy;
import X.C874120YAt;
import X.C898510Z6o;
import X.InterfaceC1178290geu;
import X.InterfaceC1197140h9J;
import X.InterfaceC1203780hK1;
import X.InterfaceC1204120hKZ;
import X.InterfaceC1208540hRh;
import X.InterfaceC891850Ys0;
import X.InterfaceC898280Z5r;
import Y.AObjectS82S0200000_26;
import android.view.View;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.discover.mixfeed.SearchMixFeed;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule;
import com.ss.android.ugc.aweme.search.ai.AiConversationSearchInfo;
import com.ss.android.ugc.aweme.search.ai.data.AiPerformanceMobTrigger;
import com.ss.android.ugc.aweme.search.ai.data.AiStatusRecordInfo;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.data.AiCardClientDataHolder;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.data.AiStreamCommand;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.data.AiStreamCommandArgs;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.data.monitor.AiCardRenderInfo;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.performance.AiChatPerformanceModule;
import com.ss.android.ugc.aweme.search.ai.specificbiz.utils.AnswerUtilsKt;
import com.ss.android.ugc.aweme.search.network.SearchLogIdListenInterceptor;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.android.cachalot.core.model.BusinessDataItem;
import com.ss.ugc.android.cachalot.core.model.FeedStructModel;
import com.ss.ugc.android.cachalot.core.model.RenderInfoItem;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS384S0000000_26;
import kotlin.jvm.internal.ALambdaS151S1100000_26;
import kotlin.jvm.internal.ALambdaS499S0200000_26;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes20.dex */
public final class AiChatPerformanceModule extends BaseModule implements InterfaceC1204120hKZ, InterfaceC1178290geu {
    public C1205610hMy i;
    public C1205570hMu j;
    public C1178280get k;
    public final Lazy d = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 752));
    public final Lazy e = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 756));
    public final Lazy f = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 755));
    public final Lazy g = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 753));
    public final Lazy h = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 754));
    public final C1205540hMr l = new InterfaceC1208540hRh(this) { // from class: X.0hMr
        @Override // X.InterfaceC1208540hRh
        public final void LJFF(final AiCardRenderInfo aiCardRenderInfo) {
            C1205550hMs.LJ(new Runnable() { // from class: X.0hN5
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    AiCardRenderInfo aiCardRenderInfo2 = aiCardRenderInfo;
                    if (aiCardRenderInfo2 != null) {
                        aiCardRenderInfo2.setTs_card_render_first_data(Long.valueOf(C1205550hMs.LJI(aiCardRenderInfo2.getTs_card_render_first_data())));
                    }
                    AiCardRenderInfo aiCardRenderInfo3 = aiCardRenderInfo;
                    if (aiCardRenderInfo3 != null) {
                        aiCardRenderInfo3.setTs_card_render_done(Long.valueOf(System.currentTimeMillis()));
                    }
                }
            });
        }

        @Override // X.InterfaceC1208540hRh
        public final void LJ(AiCardRenderInfo aiCardRenderInfo) {
            if (aiCardRenderInfo != null) {
                aiCardRenderInfo.setTs_card_bind_markdown_start(Long.valueOf(C1205550hMs.LJI(aiCardRenderInfo.getTs_card_bind_markdown_start())));
            }
        }

        @Override // X.InterfaceC1208540hRh
        public final void LJIIIIZZ(final AiStatusRecordInfo aiStatusRecordInfo) {
            if (aiStatusRecordInfo == null || aiStatusRecordInfo.getTs_card_attach_to_window() == null) {
                ThreadUtils.runOnUiThread(new Runnable() { // from class: X.0hN7
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        AiStatusRecordInfo aiStatusRecordInfo2 = aiStatusRecordInfo;
                        if (aiStatusRecordInfo2 != null) {
                            aiStatusRecordInfo2.setTs_card_attach_to_window(Long.valueOf(jCurrentTimeMillis));
                        }
                        AiStatusRecordInfo aiStatusRecordInfo3 = aiStatusRecordInfo;
                        if (aiStatusRecordInfo3 != null) {
                            aiStatusRecordInfo3.setTs_answer_attach_to_window(Long.valueOf(jCurrentTimeMillis));
                        }
                        AiStatusRecordInfo aiStatusRecordInfo4 = aiStatusRecordInfo;
                        if (aiStatusRecordInfo4 != null) {
                            aiStatusRecordInfo4.setTs_card_render_first_word_prepared(Long.valueOf(jCurrentTimeMillis));
                        }
                    }
                });
            }
        }

        @Override // X.InterfaceC1208540hRh
        public final void LJIIJ(AiCardRenderInfo aiCardRenderInfo) {
            if (aiCardRenderInfo != null) {
                aiCardRenderInfo.setTs_card_bind_markdown_done(Long.valueOf(C1205550hMs.LJI(aiCardRenderInfo.getTs_card_bind_markdown_done())));
            }
        }

        @Override // X.InterfaceC1208540hRh
        public final void LJIIJJI(AiCardRenderInfo aiCardRenderInfo) {
            if (aiCardRenderInfo != null) {
                aiCardRenderInfo.setTs_card_render_first_word_markdown_start(Long.valueOf(C1205550hMs.LJI(aiCardRenderInfo.getTs_card_render_first_word_markdown_start())));
            }
        }

        @Override // X.InterfaceC1208540hRh
        public final void LIZJ(AiStatusRecordInfo aiStatusRecordInfo, final AiCardRenderInfo aiCardRenderInfo) {
            Long ts_card_render_reference_done = null;
            if (aiCardRenderInfo != null) {
                ts_card_render_reference_done = aiCardRenderInfo.getTs_card_render_reference_done();
            }
            if (!C1205550hMs.LIZJ(ts_card_render_reference_done)) {
                C1205550hMs.LJ(new Runnable() { // from class: X.0hN6
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        AiCardRenderInfo aiCardRenderInfo2 = aiCardRenderInfo;
                        if (aiCardRenderInfo2 != null) {
                            aiCardRenderInfo2.setTs_card_render_reference_done(Long.valueOf(C1205550hMs.LJI(aiCardRenderInfo2.getTs_card_render_reference_done())));
                        }
                        AiCardRenderInfo aiCardRenderInfo3 = aiCardRenderInfo;
                        if (aiCardRenderInfo3 != null) {
                            aiCardRenderInfo3.setTs_card_render_done(Long.valueOf(System.currentTimeMillis()));
                        }
                    }
                });
            }
            if (aiStatusRecordInfo == null || aiStatusRecordInfo.getTs_card_render_reference() == null) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (aiStatusRecordInfo != null) {
                    aiStatusRecordInfo.setTs_card_render_reference(Long.valueOf(jCurrentTimeMillis));
                    aiStatusRecordInfo.setTs_card_render_reference_done(0L);
                    aiStatusRecordInfo.setTs_card_render_reference_done(Long.valueOf(jCurrentTimeMillis));
                }
            }
        }

        @Override // X.InterfaceC1208540hRh
        public final void LIZLLL(AiStatusRecordInfo aiStatusRecordInfo, AiCardRenderInfo aiCardRenderInfo) {
            if (aiCardRenderInfo != null) {
                aiCardRenderInfo.setTs_card_render_first_word_typing_start(Long.valueOf(C1205550hMs.LJI(aiCardRenderInfo.getTs_card_render_first_word_typing_start())));
            }
            if (aiStatusRecordInfo != null && aiStatusRecordInfo.getTs_card_render_first_word_typing() == null && aiStatusRecordInfo != null) {
                aiStatusRecordInfo.setTs_card_render_first_word_typing(Long.valueOf(System.currentTimeMillis()));
            }
        }

        @Override // X.InterfaceC1208540hRh
        public final void LIZIZ(AiStatusRecordInfo aiStatusRecordInfo, AiCardRenderInfo aiCardRenderInfo) {
            long jLongValue;
            long cards_typing_stuck_max_duration;
            Long ts_last_card_typing;
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (aiStatusRecordInfo != null && (ts_last_card_typing = aiStatusRecordInfo.getTs_last_card_typing()) != null) {
                jLongValue = ts_last_card_typing.longValue();
            } else {
                jLongValue = jCurrentTimeMillis;
            }
            long j = jCurrentTimeMillis - jLongValue;
            if (aiStatusRecordInfo != null) {
                cards_typing_stuck_max_duration = aiStatusRecordInfo.getCards_typing_stuck_max_duration();
            } else {
                cards_typing_stuck_max_duration = 0;
            }
            if (j > cards_typing_stuck_max_duration) {
                if (aiStatusRecordInfo != null) {
                    aiStatusRecordInfo.setCards_typing_stuck_max_duration(j);
                    aiStatusRecordInfo.setStuck_max_duration(j);
                }
                if (aiCardRenderInfo != null) {
                    aiCardRenderInfo.setStuck_max_duration(j);
                }
            }
            C962750b3G.LIZ.getClass();
            if (j > C962750b3G.LIZIZ.LIZIZ() && aiCardRenderInfo != null) {
                aiCardRenderInfo.setCnt_card_render_text_stuck_times(aiCardRenderInfo.getCnt_card_render_text_stuck_times() + 1);
            }
            if (aiStatusRecordInfo != null) {
                aiStatusRecordInfo.setTs_last_card_typing(Long.valueOf(jCurrentTimeMillis));
            }
            if (aiCardRenderInfo != null) {
                aiCardRenderInfo.setTs_card_render_first_word_typing_done(Long.valueOf(C1205550hMs.LJI(aiCardRenderInfo.getTs_card_render_first_word_typing_done())));
            }
        }

        @Override // X.InterfaceC1208540hRh
        public final void LJIIIZ(AiStatusRecordInfo aiStatusRecordInfo, int i, AiCardRenderInfo aiCardRenderInfo) {
            int i2;
            if (aiCardRenderInfo != null) {
                if (i != 0) {
                    i2 = 2;
                    if (i != 2) {
                        if (i != 3) {
                            i2 = 0;
                        } else {
                            i2 = 5;
                        }
                    }
                } else {
                    i2 = 1;
                }
                aiCardRenderInfo.setCard_render_status(i2);
            }
            if (aiStatusRecordInfo != null) {
                aiStatusRecordInfo.setAnswer_render_status(Integer.valueOf(i));
            }
        }

        @Override // X.InterfaceC1208540hRh
        public final void LIZ(AiStatusRecordInfo aiStatusRecordInfo, AiCardRenderInfo aiCardRenderInfo, C1205660hN3 data) {
            boolean zBooleanValue;
            Intrinsics.checkNotNullParameter(data, "data");
            if (aiStatusRecordInfo != null && aiStatusRecordInfo.getTs_card_bind() == null && aiStatusRecordInfo != null) {
                aiStatusRecordInfo.setTs_card_bind(data.LIZJ);
                aiStatusRecordInfo.setCard_has_default_content(data.LIZLLL);
                aiStatusRecordInfo.setCard_is_reuse(data.LJ);
            }
            if (aiCardRenderInfo != null) {
                Boolean bool = data.LIZLLL;
                if (bool != null) {
                    zBooleanValue = bool.booleanValue();
                } else {
                    zBooleanValue = false;
                }
                aiCardRenderInfo.setCard_has_default_content(zBooleanValue);
            }
            if (aiStatusRecordInfo != null) {
                aiStatusRecordInfo.setTs_last_card_typing(null);
                aiStatusRecordInfo.setTs_last_card_render(null);
            }
        }

        @Override // X.InterfaceC1208540hRh
        public final void LJII(AiStatusRecordInfo aiStatusRecordInfo, final AiCardRenderInfo aiCardRenderInfo, C0LUS c0lus) {
            boolean z;
            Integer numLIZ;
            if (aiCardRenderInfo != null) {
                aiCardRenderInfo.setTs_card_render_first_word_markdown_done(Long.valueOf(C1205550hMs.LJI(aiCardRenderInfo.getTs_card_render_first_word_markdown_done())));
            }
            boolean z2 = true;
            if (c0lus != null && (numLIZ = c0lus.LIZ()) != null && numLIZ.intValue() == 1 && aiCardRenderInfo != null) {
                aiCardRenderInfo.setTs_card_content_start(Long.valueOf(C1205550hMs.LJI(aiCardRenderInfo.getTs_card_content_start())));
            }
            C1205550hMs.LJ(new Runnable() { // from class: X.0hMz
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    long jLongValue;
                    long tc_card_render_max_stuck_time;
                    AiCardRenderInfo aiCardRenderInfo2;
                    AiCardRenderInfo aiCardRenderInfo3;
                    AiCardRenderInfo aiCardRenderInfo4;
                    Long ts_last_card_render;
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    AiCardRenderInfo aiCardRenderInfo5 = aiCardRenderInfo;
                    Long ts_card_render_first_word = null;
                    if (aiCardRenderInfo5 != null) {
                        ts_card_render_first_word = aiCardRenderInfo5.getTs_card_render_first_word();
                    }
                    if (!C1205550hMs.LIZJ(ts_card_render_first_word)) {
                        AiCardRenderInfo aiCardRenderInfo6 = aiCardRenderInfo;
                        if (aiCardRenderInfo6 != null) {
                            aiCardRenderInfo6.setTs_card_render_first_word(Long.valueOf(jCurrentTimeMillis));
                        }
                        AiCardRenderInfo aiCardRenderInfo7 = aiCardRenderInfo;
                        if (aiCardRenderInfo7 != null) {
                            aiCardRenderInfo7.setTs_card_render_first_data(Long.valueOf(C1205550hMs.LJI(aiCardRenderInfo7.getTs_card_render_first_data())));
                        }
                    }
                    AiCardRenderInfo aiCardRenderInfo8 = aiCardRenderInfo;
                    if (aiCardRenderInfo8 != null && (ts_last_card_render = aiCardRenderInfo8.getTs_last_card_render()) != null) {
                        jLongValue = ts_last_card_render.longValue();
                    } else {
                        jLongValue = jCurrentTimeMillis;
                    }
                    long j = jCurrentTimeMillis - jLongValue;
                    AiCardRenderInfo aiCardRenderInfo9 = aiCardRenderInfo;
                    if (aiCardRenderInfo9 != null) {
                        tc_card_render_max_stuck_time = aiCardRenderInfo9.getTc_card_render_max_stuck_time();
                    } else {
                        tc_card_render_max_stuck_time = 0;
                    }
                    if (j > tc_card_render_max_stuck_time && (aiCardRenderInfo4 = aiCardRenderInfo) != null) {
                        aiCardRenderInfo4.setTc_card_render_max_stuck_time(j);
                    }
                    C962750b3G c962750b3G = C962750b3G.LIZ;
                    c962750b3G.getClass();
                    C961220b0n c961220b0n = C962750b3G.LIZIZ;
                    if (j > c961220b0n.LIZ() && (aiCardRenderInfo3 = aiCardRenderInfo) != null) {
                        aiCardRenderInfo3.setCnt_card_render_stuck_times(aiCardRenderInfo3.getCnt_card_render_stuck_times() + 1);
                    }
                    c962750b3G.getClass();
                    if (j > c961220b0n.LIZLLL() && (aiCardRenderInfo2 = aiCardRenderInfo) != null) {
                        aiCardRenderInfo2.setStuck_duration(j + aiCardRenderInfo2.getStuck_duration());
                    }
                    AiCardRenderInfo aiCardRenderInfo10 = aiCardRenderInfo;
                    if (aiCardRenderInfo10 != null) {
                        aiCardRenderInfo10.setTs_last_card_render(Long.valueOf(jCurrentTimeMillis));
                    }
                }
            });
            Long ts_card_render_first_word = null;
            if (aiStatusRecordInfo != null) {
                ts_card_render_first_word = aiStatusRecordInfo.getTs_card_render_first_word();
            }
            if (ts_card_render_first_word == null) {
                if (aiStatusRecordInfo != null) {
                    aiStatusRecordInfo.setTs_card_render_first_word(0L);
                }
                z = true;
            } else {
                z = false;
            }
            if (aiStatusRecordInfo != null) {
                if (aiStatusRecordInfo.getTs_last_card_render_first_word() == null) {
                    if (aiStatusRecordInfo != null) {
                        aiStatusRecordInfo.setTs_last_card_render_first_word(0L);
                    }
                } else {
                    z2 = false;
                }
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (z2 && aiStatusRecordInfo != null) {
                aiStatusRecordInfo.setTs_answer_render_first_word(Long.valueOf(jCurrentTimeMillis));
                aiStatusRecordInfo.setTs_last_card_render_first_word(Long.valueOf(jCurrentTimeMillis));
            }
            if (z) {
                if (aiStatusRecordInfo != null) {
                    aiStatusRecordInfo.setTs_card_render_first_word(Long.valueOf(jCurrentTimeMillis));
                } else {
                    return;
                }
            } else if (aiStatusRecordInfo == null) {
                return;
            }
            aiStatusRecordInfo.setTs_last_card_render(Long.valueOf(jCurrentTimeMillis));
        }

        /* JADX WARN: Removed duplicated region for block: B:41:0x00ba  */
        /* JADX WARN: Removed duplicated region for block: B:57:0x00fa  */
        @Override // X.InterfaceC1208540hRh
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void LJI(com.ss.android.ugc.aweme.search.ai.data.AiStatusRecordInfo r8, java.lang.String r9, int r10, final com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.data.monitor.AiCardRenderInfo r11) {
            /*
                Method dump skipped, instructions count: 308
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: X.C1205540hMr.LJI(com.ss.android.ugc.aweme.search.ai.data.AiStatusRecordInfo, java.lang.String, int, com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.data.monitor.AiCardRenderInfo):void");
        }
    };

    /* renamed from: m, reason: collision with root package name */
    public final Map<String, AiCardRenderInfo> f12031m = new LinkedHashMap();

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, X.C0ZHJ
    public final void onDestroy() {
        boolean zPush = SceneContextTracker.push(this, "onDestroy", "business");
        super.onDestroy();
        SceneContextTracker.pop(zPush);
        LJJJLL(AiPerformanceMobTrigger.Destroy);
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
    public final void onDetach() {
        InterfaceC898280Z5r interfaceC898280Z5r;
        C0Z1L c0z1l;
        super.onDetach();
        C1205610hMy c1205610hMy = this.i;
        if (c1205610hMy != null && (c0z1l = (C0Z1L) this.g.getValue()) != null) {
            c0z1l.LIZ(c1205610hMy);
        }
        C1205570hMu c1205570hMu = this.j;
        if (c1205570hMu != null && (interfaceC898280Z5r = (InterfaceC898280Z5r) this.f.getValue()) != null) {
            interfaceC898280Z5r.S(c1205570hMu);
        }
        Lazy<SearchLogIdListenInterceptor> lazy = SearchLogIdListenInterceptor.c;
        SearchLogIdListenInterceptor searchLogIdListenInterceptorLIZ = C1176530gc4.LIZ();
        if (searchLogIdListenInterceptorLIZ != null) {
            searchLogIdListenInterceptorLIZ.b.remove("/aweme/v2/search/ai/stream/");
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, X.C0ZHJ
    public final void onPause() {
        List<AiCardClientDataHolder> listLLIILII;
        boolean zPush = SceneContextTracker.push(this, "onPause", "business");
        super.onPause();
        SceneContextTracker.pop(zPush);
        InterfaceC1203780hK1 interfaceC1203780hK1 = (InterfaceC1203780hK1) this.h.getValue();
        if (interfaceC1203780hK1 != null && (listLLIILII = interfaceC1203780hK1.LLIILII()) != null) {
            for (AiCardClientDataHolder aiCardClientDataHolder : listLLIILII) {
                Long ts_end = aiCardClientDataHolder.LIZIZ().LIZ.getTs_end();
                if (ts_end == null || ts_end.longValue() <= 0) {
                    aiCardClientDataHolder.LIZIZ().LIZ.setPaused(true);
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x001d A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0019 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.data.AiCardClientDataHolder I0(java.lang.String r4) {
        /*
            r3 = this;
            kotlin.Lazy r0 = r3.h
            java.lang.Object r0 = r0.getValue()
            X.0hK1 r0 = (X.InterfaceC1203780hK1) r0
            r2 = 0
            if (r0 == 0) goto L1a
            com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.data.AiCardClientDataHolder r1 = r0.LJLJLJ()
            if (r1 == 0) goto L1b
            java.lang.String r0 = r1.c
        L13:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r4)
            if (r0 == 0) goto L1d
            return r1
        L1a:
            r1 = r2
        L1b:
            r0 = r2
            goto L13
        L1d:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.performance.AiChatPerformanceModule.I0(java.lang.String):com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.data.AiCardClientDataHolder");
    }

    @Override // X.InterfaceC1204120hKZ
    public final void LJJJLL(AiPerformanceMobTrigger trigger) {
        C874120YAt c874120YAt;
        Object obj;
        Object next;
        Intrinsics.checkNotNullParameter(trigger, "trigger");
        C0ZHL c0zhlB0 = B0();
        if (c0zhlB0 != null && (c874120YAt = c0zhlB0.LIZLLL) != null) {
            Iterator<T> it = c874120YAt.LIZIZ().iterator();
            while (true) {
                obj = null;
                if (it.hasNext()) {
                    next = it.next();
                    if (next instanceof InterfaceC1203780hK1) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            if (next instanceof InterfaceC1203780hK1) {
                obj = next;
            }
            InterfaceC1203780hK1 interfaceC1203780hK1 = (InterfaceC1203780hK1) obj;
            if (interfaceC1203780hK1 != null) {
                interfaceC1203780hK1.LLLLIL(new ALambdaS499S0200000_26(this, trigger, 66));
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
    public final void u(C0ZHL moduleContext) {
        Object obj;
        Object next;
        Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
        super.u(moduleContext);
        Iterator<T> it = moduleContext.LIZLLL.LIZIZ().iterator();
        while (true) {
            obj = null;
            if (it.hasNext()) {
                next = it.next();
                if (next instanceof InterfaceC891850Ys0) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        if (next instanceof InterfaceC891850Ys0) {
            obj = next;
        }
        InterfaceC891850Ys0 interfaceC891850Ys0 = (InterfaceC891850Ys0) obj;
        if (interfaceC891850Ys0 != null) {
            interfaceC891850Ys0.f(InterfaceC1208540hRh.class, new ALambdaS857S0100000_26(this, 757));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v8, types: [X.0hMy] */
    /* JADX WARN: Type inference failed for: r1v4, types: [X.0Z7E, X.0hMu] */
    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
    public final void LLLLLLLZIL(C0ZHL moduleContext) {
        Object obj;
        Object next;
        C1178280get c1178280get;
        Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
        super.LLLLLLLZIL(moduleContext);
        Iterator<T> it = moduleContext.LIZLLL.LIZIZ().iterator();
        while (true) {
            obj = null;
            if (it.hasNext()) {
                next = it.next();
                if (next instanceof InterfaceC1197140h9J) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        if (next instanceof InterfaceC1197140h9J) {
            obj = next;
        }
        C0Z4H c0z4h = (C0Z4H) obj;
        if (c0z4h != null) {
            c0z4h.LJJIIZI(moduleContext.LIZIZ, new AObjectS82S0200000_26(moduleContext, this, 15));
        }
        this.k = new C1178280get(this);
        Lazy<SearchLogIdListenInterceptor> lazy = SearchLogIdListenInterceptor.c;
        SearchLogIdListenInterceptor searchLogIdListenInterceptorLIZ = C1176530gc4.LIZ();
        if (searchLogIdListenInterceptorLIZ != null && (c1178280get = this.k) != null) {
            searchLogIdListenInterceptorLIZ.b.put("/aweme/v2/search/ai/stream/", c1178280get);
        }
        final LinkedHashMap linkedHashMap = new LinkedHashMap();
        this.i = new C0Z1J() { // from class: X.0hMy
            @Override // X.C0Z1J
            public final void LLF(FeedStructModel feedStructModel, View view, Integer num) {
            }

            @Override // X.C0Z1J
            public final void LLJIJIL(FeedStructModel feedStructModel) {
            }

            @Override // X.C0Z1J
            public final void LLLLZI(FeedStructModel feedStructModel) {
                String strLIZIZ;
                C1205590hMw c1205590hMwLIZIZ;
                AiCardRenderInfo aiCardRenderInfoLIZ;
                AiChatPerformanceModule aiChatPerformanceModule = this.a;
                if (feedStructModel != null) {
                    strLIZIZ = C1205550hMs.LIZIZ(feedStructModel);
                } else {
                    strLIZIZ = null;
                }
                AiCardClientDataHolder aiCardClientDataHolderI0 = aiChatPerformanceModule.I0(strLIZIZ);
                if (aiCardClientDataHolderI0 != null && (c1205590hMwLIZIZ = aiCardClientDataHolderI0.LIZIZ()) != null && (aiCardRenderInfoLIZ = c1205590hMwLIZIZ.LIZ(feedStructModel)) != null) {
                    aiCardRenderInfoLIZ.setCard_render_status(5);
                }
            }

            @Override // X.C0Z1J
            public final void v(FeedStructModel feedStructModel) {
                String strLIZIZ;
                C1205590hMw c1205590hMwLIZIZ;
                AiCardRenderInfo aiCardRenderInfoLIZ;
                AiChatPerformanceModule aiChatPerformanceModule = this.a;
                if (feedStructModel != null) {
                    strLIZIZ = C1205550hMs.LIZIZ(feedStructModel);
                } else {
                    strLIZIZ = null;
                }
                AiCardClientDataHolder aiCardClientDataHolderI0 = aiChatPerformanceModule.I0(strLIZIZ);
                if (aiCardClientDataHolderI0 != null && (c1205590hMwLIZIZ = aiCardClientDataHolderI0.LIZIZ()) != null && (aiCardRenderInfoLIZ = c1205590hMwLIZIZ.LIZ(feedStructModel)) != null && !C1205550hMs.LIZJ(aiCardRenderInfoLIZ.getTs_card_attach_to_window_start())) {
                    aiCardRenderInfoLIZ.setTs_card_attach_to_window_start(Long.valueOf(System.currentTimeMillis()));
                }
            }

            @Override // X.C0Z1J
            public final void LLJLLIL(final FeedStructModel feedStructModel) {
                String strLIZIZ;
                final AiCardRenderInfo aiCardRenderInfoLIZ;
                AiChatPerformanceModule aiChatPerformanceModule = this.a;
                if (feedStructModel != null) {
                    strLIZIZ = C1205550hMs.LIZIZ(feedStructModel);
                } else {
                    strLIZIZ = null;
                }
                final AiCardClientDataHolder aiCardClientDataHolderI0 = aiChatPerformanceModule.I0(strLIZIZ);
                if (aiCardClientDataHolderI0 != null && (aiCardRenderInfoLIZ = aiCardClientDataHolderI0.LIZIZ().LIZ(feedStructModel)) != null) {
                    aiCardRenderInfoLIZ.setTs_card_attach_to_window_done(Long.valueOf(C1205550hMs.LJI(aiCardRenderInfoLIZ.getTs_card_attach_to_window_done())));
                    aiCardRenderInfoLIZ.setTs_card_render_start(Long.valueOf(C1205550hMs.LJI(aiCardRenderInfoLIZ.getTs_card_render_start())));
                    if (aiCardRenderInfoLIZ.getHasReplace() && !aiCardRenderInfoLIZ.getTsRenderStartReplace()) {
                        aiCardRenderInfoLIZ.setTsRenderStartReplace(true);
                        aiCardRenderInfoLIZ.setTs_card_render_start(Long.valueOf(System.currentTimeMillis()));
                    }
                    C1205550hMs.LJ(new Runnable() { // from class: X.0hMx
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            RenderInfoItem renderInfoItem;
                            String strLIZJ;
                            if (C1205550hMs.LIZJ(aiCardRenderInfoLIZ.getTs_card_receive_loading_data())) {
                                AiCardRenderInfo aiCardRenderInfo = aiCardRenderInfoLIZ;
                                aiCardRenderInfo.setTs_card_show_loading_time(Long.valueOf(C1205550hMs.LJI(aiCardRenderInfo.getTs_card_show_loading_time())));
                            }
                            if (!C1205550hMs.LIZJ(aiCardRenderInfoLIZ.getTsCardRenderDoneLocal()) || !aiCardRenderInfoLIZ.getTsCardRenderDoneByCommonCardRendered() || (aiCardRenderInfoLIZ.getHasReplace() && !aiCardRenderInfoLIZ.getTsRenderDoneReplace())) {
                                aiCardRenderInfoLIZ.setCard_render_status(1);
                                long jCurrentTimeMillis = System.currentTimeMillis();
                                aiCardRenderInfoLIZ.setTsCardRenderDoneLocal(Long.valueOf(jCurrentTimeMillis));
                                aiCardRenderInfoLIZ.setTsCardRenderDoneByCommonCardRendered(true);
                                FeedStructModel feedStructModel2 = feedStructModel;
                                if (feedStructModel2 != null && (renderInfoItem = feedStructModel2.getRenderInfoItem()) != null && (strLIZJ = renderInfoItem.LIZJ()) != null) {
                                    AiCardRenderInfo aiCardRenderInfo2 = aiCardRenderInfoLIZ;
                                    AiCardClientDataHolder aiCardClientDataHolder = aiCardClientDataHolderI0;
                                    if (Intrinsics.areEqual(strLIZJ, "0")) {
                                        aiCardRenderInfo2.setTs_card_render_done(Long.valueOf(jCurrentTimeMillis));
                                        if (aiCardRenderInfo2.getHasReplace()) {
                                            aiCardRenderInfo2.setTsRenderDoneReplace(true);
                                        }
                                        C1205550hMs.LJII(aiCardClientDataHolder.LIZIZ(), aiCardClientDataHolder, null, aiCardRenderInfo2, 2);
                                    }
                                }
                            }
                        }
                    });
                }
            }
        };
        C0Z1L c0z1l = (C0Z1L) this.g.getValue();
        if (c0z1l != null) {
            c0z1l.LIZJ(this.i);
        }
        ?? r1 = new C0Z7E() { // from class: X.0hMu
            @Override // X.C0Z7E
            public final void LIZ(long j, long j2) {
            }

            @Override // X.C0Z7E
            public final void LIZIZ() {
            }

            @Override // X.C0Z7E
            public final void LIZLLL(long j, long j2) {
            }

            @Override // X.C0Z7E
            public final void LJFF(long j, long j2) {
            }

            @Override // X.C0Z7E
            public final void LIZJ(C0Z8D record) {
                Intrinsics.checkNotNullParameter(record, "record");
                linkedHashMap.put(Integer.valueOf(record.LIZIZ), record);
            }

            @Override // X.C0Z7E
            public final void LJ(C0Z8D record) {
                String searchId;
                String dataId;
                long jLongValue;
                JsonObject log;
                InterfaceC1204960hLv interfaceC1204960hLv;
                AiConversationSearchInfo conversationInfo;
                JsonElement jsonElement;
                JsonElement jsonElement2;
                Intrinsics.checkNotNullParameter(record, "record");
                BusinessDataItem businessDataItem = record.LJI;
                AiChatPerformanceModule aiChatPerformanceModule = this;
                String dataId2 = null;
                if (businessDataItem != null) {
                    JsonObject log2 = businessDataItem.getLog();
                    if ((log2 == null || (jsonElement2 = log2.get("search_id")) == null || (searchId = jsonElement2.getAsString()) == null) && ((log = businessDataItem.getLog()) == null || (jsonElement = log.get("impr_id")) == null || (searchId = jsonElement.getAsString()) == null)) {
                        Object data = businessDataItem.getData();
                        if (!(data instanceof InterfaceC1204960hLv) || (interfaceC1204960hLv = (InterfaceC1204960hLv) data) == null || (conversationInfo = interfaceC1204960hLv.getConversationInfo()) == null || (searchId = conversationInfo.getSearchId()) == null) {
                            searchId = "";
                        }
                    }
                } else {
                    searchId = null;
                }
                AiCardClientDataHolder aiCardClientDataHolderI0 = aiChatPerformanceModule.I0(searchId);
                if (aiCardClientDataHolderI0 != null) {
                    Map<Integer, C0Z8D> map = linkedHashMap;
                    C1205590hMw c1205590hMwLIZIZ = aiCardClientDataHolderI0.LIZIZ();
                    if (c1205590hMwLIZIZ != null) {
                        if (businessDataItem != null) {
                            dataId = businessDataItem.getDataId();
                        } else {
                            dataId = null;
                        }
                        AiCardRenderInfo aiCardRenderInfoLIZIZ = c1205590hMwLIZIZ.LIZIZ(dataId);
                        if (aiCardRenderInfoLIZIZ != null) {
                            C0Z8D c0z8dRemove = map.remove(Integer.valueOf(record.LIZIZ));
                            long jLongValue2 = 0;
                            if (c0z8dRemove != null) {
                                aiCardRenderInfoLIZIZ.setTs_card_create_start(c0z8dRemove.LJIIIZ);
                                Long l = c0z8dRemove.LJIIIZ;
                                if (l != null) {
                                    jLongValue = l.longValue();
                                } else {
                                    jLongValue = 0;
                                }
                                aiCardRenderInfoLIZIZ.setTs_card_create_done(Long.valueOf(jLongValue + c0z8dRemove.LIZ));
                            } else {
                                aiCardRenderInfoLIZIZ.setCard_is_reuse(true);
                            }
                            if (!C1205550hMs.LIZJ(aiCardRenderInfoLIZIZ.getTs_card_bind_start())) {
                                aiCardRenderInfoLIZIZ.setTs_card_bind_start(record.LJIIIZ);
                                Long l2 = record.LJIIIZ;
                                if (l2 != null) {
                                    jLongValue2 = l2.longValue();
                                }
                                aiCardRenderInfoLIZIZ.setTs_card_bind_done(Long.valueOf(jLongValue2 + record.LIZ));
                            }
                            if (businessDataItem != null) {
                                dataId2 = businessDataItem.getDataId();
                            }
                            aiCardRenderInfoLIZIZ.setCard_id(dataId2);
                        }
                    }
                }
            }
        };
        this.j = r1;
        InterfaceC898280Z5r interfaceC898280Z5r = (InterfaceC898280Z5r) this.f.getValue();
        if (interfaceC898280Z5r != 0) {
            interfaceC898280Z5r.p(r1);
        }
    }

    @Override // X.InterfaceC1204120hKZ
    public final void LLLLILI(List<AiCardClientDataHolder> dataHolders, AiPerformanceMobTrigger aiPerformanceMobTrigger) {
        Intrinsics.checkNotNullParameter(dataHolders, "dataHolders");
        for (AiCardClientDataHolder aiCardClientDataHolder : dataHolders) {
            C1205550hMs.LJII(aiCardClientDataHolder.LIZIZ(), aiCardClientDataHolder, aiPerformanceMobTrigger, null, 4);
        }
    }

    @Override // X.InterfaceC1204120hKZ
    public final void LJLZ(AiCardClientDataHolder dataHolder, boolean z) {
        AiPerformanceMobTrigger aiPerformanceMobTrigger;
        Intrinsics.checkNotNullParameter(dataHolder, "dataHolder");
        if (!z) {
            AiStatusRecordInfo aiStatusRecordInfo = dataHolder.LIZIZ().LIZ;
            aiStatusRecordInfo.setTs_end(Long.valueOf(C1205550hMs.LJI(aiStatusRecordInfo.getTs_end())));
        }
        if (z) {
            aiPerformanceMobTrigger = AiPerformanceMobTrigger.newChat;
        } else {
            aiPerformanceMobTrigger = null;
        }
        C1205550hMs.LJII(dataHolder.LIZIZ(), dataHolder, aiPerformanceMobTrigger, null, 4);
    }

    @Override // X.InterfaceC1178290geu
    public final void onResponse(String str, String str2) {
        InterfaceC1203780hK1 interfaceC1203780hK1;
        AiCardClientDataHolder aiCardClientDataHolderLJLJLJ;
        C1205590hMw c1205590hMwLIZIZ;
        if (Intrinsics.areEqual(str, "/aweme/v2/search/ai/stream/") && (interfaceC1203780hK1 = (InterfaceC1203780hK1) this.h.getValue()) != null && (aiCardClientDataHolderLJLJLJ = interfaceC1203780hK1.LJLJLJ()) != null && (c1205590hMwLIZIZ = aiCardClientDataHolderLJLJLJ.LIZIZ()) != null && c1205590hMwLIZIZ.LJI == null) {
            c1205590hMwLIZIZ.LJI = str2;
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // X.InterfaceC1204120hKZ
    public final void LJJLIIIJLLLLLLLZ(List<AiStreamCommand> commands, AiCardClientDataHolder dataHolder) {
        JsonElement jsonElement;
        C898510Z6o containerInfo;
        List<FeedStructModel> flatList;
        String strReplace$default;
        String replaceId;
        FeedStructModel struct;
        Integer leafCount;
        C898510Z6o containerInfo2;
        List<FeedStructModel> flatList2;
        FeedStructModel feedStructModel;
        String cardTypeName;
        Integer rank;
        FeedStructModel struct2;
        FeedStructModel struct3;
        Integer leafCount2;
        C898510Z6o containerInfo3;
        List<FeedStructModel> flatList3;
        FeedStructModel feedStructModel2;
        String cardTypeName2;
        Integer rank2;
        String parentId;
        Object data;
        Integer numValueOf;
        boolean z;
        SearchMixFeed searchMixFeed;
        String id;
        FeedStructModel struct4;
        String id2;
        AiStreamCommandArgs args;
        Long ts_card_receive_first_word;
        Intrinsics.checkNotNullParameter(commands, "commands");
        Intrinsics.checkNotNullParameter(dataHolder, "dataHolder");
        for (AiStreamCommand aiStreamCommand : commands) {
            String cmd = aiStreamCommand.getCmd();
            String id3 = null;
            if (cmd != null) {
                switch (cmd.hashCode()) {
                    case -1850743644:
                        if (cmd.equals("Remove") && (containerInfo = aiStreamCommand.getContainerInfo()) != null && (flatList = containerInfo.getFlatList()) != null) {
                            for (FeedStructModel feedStructModel3 : flatList) {
                                C1205590hMw c1205590hMwLIZIZ = dataHolder.LIZIZ();
                                String id4 = feedStructModel3.getId();
                                if (id4 != null) {
                                    c1205590hMwLIZIZ.getClass();
                                    strReplace$default = StringsKt__StringsJVMKt.replace$default(id4, "_replace", "", false, 4, (Object) null);
                                } else {
                                    strReplace$default = null;
                                }
                                TypeIntrinsics.asMutableMap(c1205590hMwLIZIZ.LIZJ).remove(strReplace$default);
                            }
                            break;
                        }
                        break;
                    case -1535817068:
                        if (cmd.equals("Replace")) {
                            AiStreamCommandArgs args2 = aiStreamCommand.getArgs();
                            if (args2 != null) {
                                replaceId = args2.getReplaceId();
                            } else {
                                replaceId = null;
                            }
                            AiCardRenderInfo aiCardRenderInfo = (AiCardRenderInfo) ((LinkedHashMap) this.f12031m).get(replaceId);
                            if (aiCardRenderInfo != null) {
                                aiCardRenderInfo.getDisplayList().clear();
                                aiCardRenderInfo.setHasReplace(true);
                                C898510Z6o containerInfo4 = aiStreamCommand.getContainerInfo();
                                if (containerInfo4 != null && (struct2 = containerInfo4.getStruct()) != null) {
                                    struct2.traverseLeafNode(AFLambdaS384S0000000_26.get$arr$(86));
                                }
                                C898510Z6o containerInfo5 = aiStreamCommand.getContainerInfo();
                                if (containerInfo5 != null && (struct = containerInfo5.getStruct()) != null && (leafCount = struct.getLeafCount()) != null && leafCount.intValue() > 0 && (containerInfo2 = aiStreamCommand.getContainerInfo()) != null && (flatList2 = containerInfo2.getFlatList()) != null && (feedStructModel = (FeedStructModel) CollectionsKt___CollectionsKt.firstOrNull((List) flatList2)) != null) {
                                    aiCardRenderInfo.setCard_id(feedStructModel.getId());
                                    RenderInfoItem renderInfoItem = feedStructModel.getRenderInfoItem();
                                    if (renderInfoItem != null) {
                                        cardTypeName = renderInfoItem.getCardTypeName();
                                    } else {
                                        cardTypeName = null;
                                    }
                                    aiCardRenderInfo.setCard_type_name(cardTypeName);
                                    AiStreamCommandArgs args3 = aiStreamCommand.getArgs();
                                    if (args3 != null) {
                                        rank = args3.getRank();
                                    } else {
                                        rank = null;
                                    }
                                    aiCardRenderInfo.setCard_rank(rank);
                                    long jCurrentTimeMillis = System.currentTimeMillis();
                                    if (!aiCardRenderInfo.getHasReceiveFirstDataByServer()) {
                                        aiCardRenderInfo.setTs_card_receive_first_data(Long.valueOf(jCurrentTimeMillis));
                                    }
                                    AiStreamCommandArgs args4 = aiStreamCommand.getArgs();
                                    if (args4 != null && Intrinsics.areEqual(args4.isAiSearchLoadingCard(), Boolean.TRUE) && !C1205550hMs.LIZJ(aiCardRenderInfo.getTs_card_receive_loading_data())) {
                                        aiCardRenderInfo.setTs_card_receive_loading_data(Long.valueOf(jCurrentTimeMillis));
                                        break;
                                    }
                                }
                            } else {
                                FeedStructModel feedStructModel4 = dataHolder.h;
                                if (feedStructModel4 != null) {
                                    feedStructModel4.traverseNew(new ALambdaS151S1100000_26(replaceId, dataHolder, 9));
                                    break;
                                }
                            }
                        }
                        break;
                    case -785620816:
                        if (cmd.equals("NewCard")) {
                            C898510Z6o containerInfo6 = aiStreamCommand.getContainerInfo();
                            if (containerInfo6 != null && (struct4 = containerInfo6.getStruct()) != null) {
                                struct4.traverseLeafNode(AFLambdaS384S0000000_26.get$arr$(85));
                            }
                            C898510Z6o containerInfo7 = aiStreamCommand.getContainerInfo();
                            if (containerInfo7 != null && (struct3 = containerInfo7.getStruct()) != null && (leafCount2 = struct3.getLeafCount()) != null && leafCount2.intValue() > 0 && (containerInfo3 = aiStreamCommand.getContainerInfo()) != null && (flatList3 = containerInfo3.getFlatList()) != null && (feedStructModel2 = (FeedStructModel) CollectionsKt___CollectionsKt.firstOrNull((List) flatList3)) != null) {
                                C1205590hMw c1205590hMwLIZIZ2 = dataHolder.LIZIZ();
                                c1205590hMwLIZIZ2.getClass();
                                String id5 = feedStructModel2.getId();
                                if (id5 != null && id5.length() != 0) {
                                    String strReplace$default2 = StringsKt__StringsJVMKt.replace$default(id5, "_replace", "", false, 4, (Object) null);
                                    AiCardRenderInfo aiCardRenderInfo2 = c1205590hMwLIZIZ2.LIZJ.get(strReplace$default2);
                                    if (aiCardRenderInfo2 == null) {
                                        aiCardRenderInfo2 = new AiCardRenderInfo(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null, null, null, null, false, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, "unknown", 0L, 0L, 0, 0, null, null, null, 0L, false, new HashMap(), false, false, false, null, null, new CopyOnWriteArrayList(), null, false, false, true);
                                        c1205590hMwLIZIZ2.LIZJ.put(strReplace$default2, aiCardRenderInfo2);
                                        c1205590hMwLIZIZ2.LJIIJ = aiCardRenderInfo2;
                                    }
                                    AiStreamCommandArgs args5 = aiStreamCommand.getArgs();
                                    if (args5 != null && (id = args5.getId()) != null) {
                                        this.f12031m.put(id, aiCardRenderInfo2);
                                    }
                                    aiCardRenderInfo2.setCard_id(feedStructModel2.getId());
                                    RenderInfoItem renderInfoItem2 = feedStructModel2.getRenderInfoItem();
                                    if (renderInfoItem2 != null) {
                                        cardTypeName2 = renderInfoItem2.getCardTypeName();
                                    } else {
                                        cardTypeName2 = null;
                                    }
                                    aiCardRenderInfo2.setCard_type_name(cardTypeName2);
                                    AiStreamCommandArgs args6 = aiStreamCommand.getArgs();
                                    if (args6 != null) {
                                        rank2 = args6.getRank();
                                    } else {
                                        rank2 = null;
                                    }
                                    aiCardRenderInfo2.setCard_rank(rank2);
                                    AiStreamCommandArgs args7 = aiStreamCommand.getArgs();
                                    if (args7 != null) {
                                        parentId = args7.getParentId();
                                    } else {
                                        parentId = null;
                                    }
                                    aiCardRenderInfo2.setParent_id(parentId);
                                    BusinessDataItem businessDataItem = feedStructModel2.getBusinessDataItem();
                                    if (businessDataItem != null) {
                                        data = businessDataItem.getData();
                                    } else {
                                        data = null;
                                    }
                                    if ((data instanceof SearchMixFeed) && (searchMixFeed = (SearchMixFeed) data) != null) {
                                        numValueOf = Integer.valueOf(searchMixFeed.offset);
                                    } else {
                                        numValueOf = null;
                                    }
                                    aiCardRenderInfo2.setOffset(numValueOf);
                                    long jCurrentTimeMillis2 = System.currentTimeMillis();
                                    aiCardRenderInfo2.setTs_card_receive_first_data(Long.valueOf(jCurrentTimeMillis2));
                                    AiStreamCommandArgs args8 = aiStreamCommand.getArgs();
                                    if (args8 != null && Intrinsics.areEqual(args8.isAiSearchLoadingCard(), Boolean.TRUE)) {
                                        aiCardRenderInfo2.setTs_card_receive_loading_data(Long.valueOf(jCurrentTimeMillis2));
                                    }
                                    AiStreamCommandArgs args9 = aiStreamCommand.getArgs();
                                    if (args9 != null && args9.getNoMergeToAiSearchMonitor()) {
                                        z = true;
                                    } else {
                                        z = false;
                                    }
                                    aiCardRenderInfo2.setNeedMerge(!z);
                                    break;
                                }
                            }
                        }
                        break;
                    case 1967766330:
                        if (cmd.equals("Append")) {
                            Map<String, AiCardRenderInfo> map = this.f12031m;
                            AiStreamCommandArgs args10 = aiStreamCommand.getArgs();
                            if (args10 != null) {
                                id2 = args10.getId();
                            } else {
                                id2 = null;
                            }
                            AiCardRenderInfo aiCardRenderInfo3 = (AiCardRenderInfo) ((LinkedHashMap) map).get(id2);
                            if (aiCardRenderInfo3 != null && (((args = aiStreamCommand.getArgs()) == null || !Intrinsics.areEqual(args.isNotStatsTextCard(), Boolean.TRUE)) && AnswerUtilsKt.LIZ(aiStreamCommand.getDisplay(), true))) {
                                if (aiCardRenderInfo3.getTs_card_receive_first_word() == null || (ts_card_receive_first_word = aiCardRenderInfo3.getTs_card_receive_first_word()) == null || ts_card_receive_first_word.longValue() <= 0) {
                                    long jCurrentTimeMillis3 = System.currentTimeMillis();
                                    aiCardRenderInfo3.setTs_card_receive_first_word(Long.valueOf(jCurrentTimeMillis3));
                                    if (!aiCardRenderInfo3.getHasReceiveFirstDataByServer()) {
                                        aiCardRenderInfo3.setTs_card_receive_first_data(Long.valueOf(jCurrentTimeMillis3));
                                    }
                                }
                                aiCardRenderInfo3.setTs_card_receive_last_word(Long.valueOf(System.currentTimeMillis()));
                                break;
                            }
                        }
                        break;
                }
            }
            Map<String, AiCardRenderInfo> map2 = this.f12031m;
            AiStreamCommandArgs args11 = aiStreamCommand.getArgs();
            if (args11 != null) {
                id3 = args11.getId();
            }
            AiCardRenderInfo aiCardRenderInfo4 = (AiCardRenderInfo) ((LinkedHashMap) map2).get(id3);
            if (aiCardRenderInfo4 != null) {
                AiStreamCommandArgs args12 = aiStreamCommand.getArgs();
                if (args12 != null && Intrinsics.areEqual(args12.isFirstCardData(), Boolean.TRUE)) {
                    aiCardRenderInfo4.setTs_card_receive_first_data(Long.valueOf(System.currentTimeMillis()));
                    aiCardRenderInfo4.setHasReceiveFirstDataByServer(true);
                }
                aiCardRenderInfo4.setTs_card_receive_last_data(Long.valueOf(System.currentTimeMillis()));
                aiCardRenderInfo4.getDisplayList().add(aiStreamCommand.getDisplay());
            }
            JsonObject display = aiStreamCommand.getDisplay();
            if (display != null && (jsonElement = display.get("security_revoke")) != null && jsonElement.getAsBoolean()) {
                dataHolder.LIZIZ().LIZ.setTs_receive_security_card(Long.valueOf(System.currentTimeMillis()));
            }
        }
    }
}
