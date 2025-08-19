package com.bytedance.locallife.aweme.groupon.bizmodule.common.elementbubble;

import X.AbstractC983650bay;
import X.C983630baw;
import X.C984700bcf;
import X.C990460blx;
import X.InterfaceC973680bKt;
import X.InterfaceC980900bWX;
import X.InterfaceC983990bbW;
import Y.ACallableS410S0100000_23;
import android.view.View;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.locallife.aweme.groupon.bizmodule.common.bubble.model.ElementGuideBubbleStruct;
import com.bytedance.locallife.aweme.groupon.bizmodule.common.elementbubble.FeedTabElementBubbleProcessor;
import com.bytedance.locallife.aweme.groupon.struct.FrequencyInfo;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.nearby.ImpressionData;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.schedulers.Schedulers;
import java.util.Iterator;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import org.json.JSONObject;

/* loaded from: classes17.dex */
public final class FeedTabElementBubbleProcessor extends AbstractC983650bay {
    public static volatile FeedTabElementBubbleProcessor LIZIZ;

    public static FeedTabElementBubbleProcessor LIZLLL() {
        if (LIZIZ == null) {
            synchronized (FeedTabElementBubbleProcessor.class) {
                if (LIZIZ == null) {
                    LIZIZ = new FeedTabElementBubbleProcessor();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.bytedance.locallife.aweme.groupon.bizmodule.common.elementbubble.IElementBubbleProcessor
    public final boolean LIZ(String str) {
        return Intrinsics.areEqual(str, "feed_tab");
    }

    @Override // X.AbstractC983650bay, com.bytedance.locallife.aweme.groupon.bizmodule.common.elementbubble.IElementBubbleProcessor
    public final void LIZIZ(final InterfaceC973680bKt nearbyC2Context, ElementGuideBubbleStruct bubble) {
        Integer intOrNull;
        View viewRe;
        Intrinsics.checkNotNullParameter(nearbyC2Context, "nearbyC2Context");
        Intrinsics.checkNotNullParameter(bubble, "bubble");
        super.LIZIZ(nearbyC2Context, bubble);
        String target = bubble.getTarget();
        C990460blx lifecycleOwner = nearbyC2Context.getLifecycleOwner();
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        if (target != null && (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(target)) != null) {
            int iIntValue = intOrNull.intValue();
            InterfaceC980900bWX interfaceC980900bWXLIZIZ = C984700bcf.LIZIZ.LIZIZ(lifecycleOwner);
            if (interfaceC980900bWXLIZIZ != null && (viewRe = interfaceC980900bWXLIZIZ.Re(iIntValue)) != null) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewRe, R.id.rz_);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                    viewRe = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                }
                if (Intrinsics.areEqual(bubble.getStyle(), "dux")) {
                    C983630baw.LIZ(nearbyC2Context, bubble, viewRe, new InterfaceC983990bbW() { // from class: X.0bax
                        @Override // X.InterfaceC983990bbW
                        public final void LIZIZ(ElementGuideBubbleStruct bubble2) {
                            Intrinsics.checkNotNullParameter(bubble2, "bubble");
                        }

                        @Override // X.InterfaceC983990bbW
                        public final void LJ(ElementGuideBubbleStruct bubble2) {
                            Intrinsics.checkNotNullParameter(bubble2, "bubble");
                        }

                        @Override // X.InterfaceC983990bbW
                        public final void LIZLLL(ElementGuideBubbleStruct bubble2) {
                            Intrinsics.checkNotNullParameter(bubble2, "bubble");
                            FeedTabElementBubbleProcessor feedTabElementBubbleProcessor = this.LIZ;
                            InterfaceC973680bKt nearbyC2Context2 = nearbyC2Context;
                            feedTabElementBubbleProcessor.getClass();
                            Intrinsics.checkNotNullParameter(nearbyC2Context2, "nearbyC2Context");
                            Task.call(new ACallableS410S0100000_23(nearbyC2Context2, 27), Task.UI_THREAD_EXECUTOR);
                        }

                        @Override // X.InterfaceC983990bbW
                        public final void LIZ(ElementGuideBubbleStruct bubble2) {
                            Map<String, String> mapJe;
                            Map<String, Object> trackParams;
                            JSONObject jSONObject;
                            FrequencyInfo frequencyData;
                            Intrinsics.checkNotNullParameter(bubble2, "bubble");
                            FeedTabElementBubbleProcessor feedTabElementBubbleProcessor = this.LIZ;
                            InterfaceC973680bKt nearbyC2Context2 = nearbyC2Context;
                            feedTabElementBubbleProcessor.getClass();
                            Intrinsics.checkNotNullParameter(nearbyC2Context2, "nearbyC2Context");
                            ElementGuideBubbleStruct elementGuideBubbleStruct = feedTabElementBubbleProcessor.LIZ;
                            if (elementGuideBubbleStruct != null && (frequencyData = elementGuideBubbleStruct.getFrequencyData()) != null) {
                                C984050bbc.LIZ(frequencyData, ImpressionData.Type.EXPOSE);
                            }
                            NearbyPageType pageType = nearbyC2Context2.getPageType();
                            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                            Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
                            C998170byO.LIZ(eventMapBuilderNewBuilder, "nearby_enter_id");
                            C998170byO.LIZ(eventMapBuilderNewBuilder, "nearby_homepage_track_param");
                            C993790brK c993790brKLJIIL = C989900bl3.LJIIL(pageType);
                            if (c993790brKLJIIL != null && (jSONObject = c993790brKLJIIL.LJJJI) != null) {
                                Iterator<String> itKeys = jSONObject.keys();
                                Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
                                while (itKeys.hasNext()) {
                                    String next = itKeys.next();
                                    Object objOpt = jSONObject.opt(next);
                                    if ((objOpt instanceof Object) && objOpt != null) {
                                        Intrinsics.checkNotNull(next);
                                        eventMapBuilderNewBuilder.appendParam(next, objOpt.toString());
                                    }
                                }
                            }
                            eventMapBuilderNewBuilder.appendParam("notice_type", "bubble");
                            ElementGuideBubbleStruct elementGuideBubbleStruct2 = feedTabElementBubbleProcessor.LIZ;
                            if (elementGuideBubbleStruct2 != null && (trackParams = elementGuideBubbleStruct2.getTrackParams()) != null) {
                                for (Map.Entry<String, Object> entry : trackParams.entrySet()) {
                                    eventMapBuilderNewBuilder.appendParam(entry.getKey(), entry.getValue());
                                }
                            }
                            InterfaceC980900bWX interfaceC980900bWXLIZ = C984700bcf.LIZIZ.LIZ(nearbyC2Context2);
                            if (interfaceC980900bWXLIZ != null && (mapJe = interfaceC980900bWXLIZ.Je()) != null) {
                                for (Map.Entry<String, String> entry2 : mapJe.entrySet()) {
                                    eventMapBuilderNewBuilder.appendParam(entry2.getKey(), entry2.getValue());
                                }
                            }
                            final Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
                            Schedulers.io().scheduleDirect(new Runnable() { // from class: X.0Fwv
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    Map<String, String> map = mapBuilder;
                                    Intrinsics.checkNotNull(map);
                                    C1002310c54.LIZJ("homepage_life_tab_bubble", map);
                                }
                            });
                            C1B2O fragment = nearbyC2Context2.getFragment();
                            if (fragment != null) {
                                C635702Tg.LIZ(C983510bak.LIZ(fragment).a, new Pair(Boolean.TRUE, feedTabElementBubbleProcessor.LIZ));
                            }
                        }

                        @Override // X.InterfaceC983990bbW
                        public final void LIZJ(ElementGuideBubbleStruct elementGuideBubbleStruct, String reason) {
                            Intrinsics.checkNotNullParameter(reason, "reason");
                            this.LIZ.LIZJ(nearbyC2Context, reason);
                        }
                    }, 0);
                    return;
                } else {
                    LIZJ(nearbyC2Context, "err_style");
                    return;
                }
            }
        }
        LIZJ(nearbyC2Context, "null_view");
    }
}
