package com.ss.android.ugc.aweme.familiar.sticker.card.creation;

import X.AbstractC1674240tYp;
import X.InterfaceC1659530tB6;
import android.content.Context;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.common.base.Stopwatch;
import com.ss.android.ugc.aweme.familiar.service.FamiliarTabService;
import com.ss.android.ugc.aweme.familiar.sticker.card.creation.CreationFeedCardDebugToastExperiment;
import com.ss.android.ugc.aweme.familiar.sticker.card.creation.CreationFeedCardFrequencyManager;
import com.ss.android.ugc.aweme.familiar.sticker.card.creation.Negative;
import com.ss.android.ugc.aweme.feed.alien_card.template.BusinessIdModel;
import com.ss.android.ugc.aweme.feed.alien_card.template.type.lynxs.factory.AbsAlienCardFactory;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes12.dex */
public final class CreationFeedCardFactory extends AbsAlienCardFactory {
    public static CreationFeedCardFactory LJJ() {
        return new CreationFeedCardFactory();
    }

    @Override // com.ss.android.ugc.aweme.feed.alien_card.template.type.lynxs.factory.AbsAlienCardFactory
    public final void LJIIZILJ() {
    }

    @Override // X.InterfaceC1677240tdf
    public final BusinessIdModel getBusinessId() {
        return BusinessIdModel.CREATION;
    }

    @Override // com.ss.android.ugc.aweme.feed.alien_card.template.type.lynxs.factory.AbsAlienCardFactory
    public final AbstractC1674240tYp LJIILLIIL() {
        return new AbstractC1674240tYp() { // from class: X.1Ca5
            public static Integer p;
            public final String l = "CreationFeedCardCallback";

            /* renamed from: m, reason: collision with root package name */
            public CreationFeedCardFrequencyManager f4644m;
            public boolean n;
            public Stopwatch o;

            @Override // X.AbstractC1674240tYp
            public final List<String> LJIIJ() {
                return CollectionsKt__CollectionsJVMKt.listOf("card_template_body_interacted");
            }

            @Override // X.AbstractC1674240tYp
            public final void LJIILL(JSONObject optJSONObject) {
                Intrinsics.checkNotNullParameter(optJSONObject, "optJSONObject");
                this.o = null;
                CreationFeedCardFrequencyManager creationFeedCardFrequencyManager = this.f4644m;
                if (creationFeedCardFrequencyManager != null) {
                    creationFeedCardFrequencyManager.LJIILIIL(false);
                }
            }

            @Override // X.AbstractC1674240tYp
            public final void LJIJJ(JSONObject optJSONObject) {
                Float fValueOf;
                Integer numLIZLLL;
                float fLJJI;
                Intrinsics.checkNotNullParameter(optJSONObject, "optJSONObject");
                CreationFeedCardFrequencyManager creationFeedCardFrequencyManager = this.f4644m;
                if (creationFeedCardFrequencyManager != null) {
                    AbstractC2236911Ca6 abstractC2236911Ca6 = creationFeedCardFrequencyManager.LIZJ;
                    abstractC2236911Ca6.getClass();
                    abstractC2236911Ca6.LJFF(false, Negative.AGGRESSIVE);
                }
                String strLIZJ = null;
                this.o = null;
                if (((Boolean) CreationFeedCardDebugToastExperiment.LIZJ.getValue()).booleanValue()) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("nextInsertInterval = ");
                    CreationFeedCardFrequencyManager creationFeedCardFrequencyManager2 = this.f4644m;
                    if (creationFeedCardFrequencyManager2 != null) {
                        Negative negative = Negative.AGGRESSIVE;
                        if (negative != null) {
                            fLJJI = creationFeedCardFrequencyManager2.LIZLLL.LJIJJLI(negative);
                        } else {
                            fLJJI = creationFeedCardFrequencyManager2.LIZLLL.LJJI();
                        }
                        fValueOf = Float.valueOf(fLJJI);
                    } else {
                        fValueOf = null;
                    }
                    sb.append(fValueOf);
                    sb.append("\nnextCardType = ");
                    CreationFeedCardFrequencyManager creationFeedCardFrequencyManager3 = this.f4644m;
                    if (creationFeedCardFrequencyManager3 != null) {
                        numLIZLLL = creationFeedCardFrequencyManager3.LIZLLL();
                    } else {
                        numLIZLLL = null;
                    }
                    sb.append(numLIZLLL);
                    sb.append('\n');
                    CreationFeedCardFrequencyManager creationFeedCardFrequencyManager4 = this.f4644m;
                    if (creationFeedCardFrequencyManager4 != null) {
                        strLIZJ = creationFeedCardFrequencyManager4.LIZJ();
                    }
                    sb.append(strLIZJ);
                    DuxToast.showText(AppContextManager.INSTANCE.getApplicationContext(), StringBuilderCache.release(sb));
                }
            }

            @Override // X.AbstractC1674240tYp
            public final void LJIJ(boolean z) {
                Stopwatch stopwatch;
                InterfaceC2236921Ca7 interfaceC2236921Ca7;
                Integer numLJIILIIL;
                boolean z2;
                if (!z && (stopwatch = this.o) != null) {
                    long jElapsed = stopwatch.elapsed(TimeUnit.MILLISECONDS);
                    String strRelease = null;
                    this.o = null;
                    CreationFeedCardFrequencyManager creationFeedCardFrequencyManager = this.f4644m;
                    if (creationFeedCardFrequencyManager != null && (interfaceC2236921Ca7 = creationFeedCardFrequencyManager.LIZLLL) != null) {
                        float fLJIL = interfaceC2236921Ca7.LJIL();
                        CreationFeedCardFrequencyManager creationFeedCardFrequencyManager2 = this.f4644m;
                        if (creationFeedCardFrequencyManager2 != null) {
                            if (jElapsed < fLJIL * TimeUnit.SECONDS.toMillis(1L)) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            numLJIILIIL = creationFeedCardFrequencyManager2.LJIILIIL(z2);
                        } else {
                            numLJIILIIL = null;
                        }
                        if (((Boolean) CreationFeedCardDebugToastExperiment.LIZJ.getValue()).booleanValue()) {
                            if (numLJIILIIL != null) {
                                if (numLJIILIIL.intValue() < 0) {
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("连续第 ");
                                    sb.append(-numLJIILIIL.intValue());
                                    sb.append(" 次，触发被动负反馈");
                                    strRelease = StringBuilderCache.release(sb);
                                } else if (numLJIILIIL.intValue() == 0) {
                                    strRelease = "连续次数清零";
                                } else {
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append("连续第 ");
                                    sb2.append(numLJIILIIL);
                                    sb2.append(" 次");
                                    strRelease = StringBuilderCache.release(sb2);
                                }
                            }
                            Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("卡片停留时长：");
                            sb3.append(jElapsed);
                            sb3.append("ms\n");
                            sb3.append(strRelease);
                            DuxToast.showText(applicationContext, StringBuilderCache.release(sb3));
                        }
                    }
                }
            }

            @Override // X.AbstractC1674240tYp
            public final void LJIJI(boolean z) {
                Float fValueOf;
                Integer numLIZLLL;
                String strLIZJ = null;
                if (!this.n) {
                    CreationFeedCardFrequencyManager creationFeedCardFrequencyManager = this.f4644m;
                    if (creationFeedCardFrequencyManager != null) {
                        AbstractC2236911Ca6 abstractC2236911Ca6 = creationFeedCardFrequencyManager.LIZJ;
                        if (System.currentTimeMillis() < abstractC2236911Ca6.LIZIZ().getLong("next_creation_card_insert_time", 0L)) {
                            if (abstractC2236911Ca6.LIZIZ && abstractC2236911Ca6.LIZJ) {
                                abstractC2236911Ca6.LJ();
                                abstractC2236911Ca6.LIZLLL();
                                abstractC2236911Ca6.LJFF(false, null);
                                abstractC2236911Ca6.LIZJ = false;
                            }
                        } else {
                            abstractC2236911Ca6.LJ();
                            abstractC2236911Ca6.LIZLLL();
                            abstractC2236911Ca6.LJFF(false, null);
                        }
                    }
                    if (this.f4644m instanceof C2236941Ca9) {
                        FamiliarTabService.INSTANCE.getFamiliarFeedNonVideoContentControlManager().LIZIZ(this.l);
                    }
                    this.o = Stopwatch.createStarted();
                    this.n = true;
                }
                if (((Boolean) CreationFeedCardDebugToastExperiment.LIZIZ.getValue()).booleanValue()) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("nextInsertInterval = ");
                    CreationFeedCardFrequencyManager creationFeedCardFrequencyManager2 = this.f4644m;
                    if (creationFeedCardFrequencyManager2 != null) {
                        fValueOf = Float.valueOf(creationFeedCardFrequencyManager2.LIZLLL.LJJI());
                    } else {
                        fValueOf = null;
                    }
                    sb.append(fValueOf);
                    sb.append("\nnextCardType = ");
                    CreationFeedCardFrequencyManager creationFeedCardFrequencyManager3 = this.f4644m;
                    if (creationFeedCardFrequencyManager3 != null) {
                        numLIZLLL = creationFeedCardFrequencyManager3.LIZLLL();
                    } else {
                        numLIZLLL = null;
                    }
                    sb.append(numLIZLLL);
                    sb.append('\n');
                    CreationFeedCardFrequencyManager creationFeedCardFrequencyManager4 = this.f4644m;
                    if (creationFeedCardFrequencyManager4 != null) {
                        strLIZJ = creationFeedCardFrequencyManager4.LIZJ();
                    }
                    sb.append(strLIZJ);
                    DuxToast.showText(AppContextManager.INSTANCE.getApplicationContext(), StringBuilderCache.release(sb));
                }
            }

            @Override // X.AbstractC1674240tYp
            public final void LJIIZILJ(Aweme aweme, InterfaceC1659530tB6 feedContext) {
                Integer numValueOf;
                Intrinsics.checkNotNullParameter(feedContext, "feedContext");
                Integer num = p;
                if (aweme != null) {
                    numValueOf = Integer.valueOf(aweme.hashCode());
                } else {
                    numValueOf = null;
                }
                p = numValueOf;
                this.n = Intrinsics.areEqual(num, numValueOf);
                InterfaceC1677010tdI.LIZ.getClass();
                this.f4644m = C1677020tdJ.LIZ(feedContext);
            }

            @Override // X.AbstractC1674240tYp
            public final void LJIJJLI(String eventName, JSONObject optJSONObject) {
                Intrinsics.checkNotNullParameter(eventName, "eventName");
                Intrinsics.checkNotNullParameter(optJSONObject, "optJSONObject");
                super.LJIJJLI(eventName, optJSONObject);
                if (Intrinsics.areEqual(eventName, "card_template_body_interacted")) {
                    this.o = null;
                    if (Intrinsics.areEqual(optJSONObject.optString("type"), "close")) {
                        LJIJJ(optJSONObject);
                        return;
                    }
                    CreationFeedCardFrequencyManager creationFeedCardFrequencyManager = this.f4644m;
                    if (creationFeedCardFrequencyManager == null) {
                        return;
                    }
                    creationFeedCardFrequencyManager.LJIILIIL(false);
                }
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.feed.alien_card.template.type.lynxs.factory.AbsAlienCardFactory
    public final Map LJIJI(Aweme aweme, InterfaceC1659530tB6 interfaceC1659530tB6) {
        String eventType;
        FeedParam feedParamP;
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        Integer numValueOf = null;
        if (interfaceC1659530tB6 == null || (feedParamP = interfaceC1659530tB6.getFeedParamP()) == null || (eventType = feedParamP.getEventType()) == null) {
            eventType = "";
        }
        map2.put("enter_from", eventType);
        if (aweme != null) {
            numValueOf = Integer.valueOf(aweme.getFeedFetchCount());
        }
        map2.put("current_feed_count", String.valueOf(numValueOf));
        map.put("creation_card_context", map2);
        return map;
    }
}
