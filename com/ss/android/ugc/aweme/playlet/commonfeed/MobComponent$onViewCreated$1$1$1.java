package com.ss.android.ugc.aweme.playlet.commonfeed;

import X.C1697090u9g;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes12.dex */
public /* synthetic */ class MobComponent$onViewCreated$1$1$1 extends FunctionReferenceImpl implements Function1<Integer, Unit> {
    public MobComponent$onViewCreated$1$1$1(Object obj) {
        super(1, obj, MobComponent.class, "mobCeAdPageBlockToast", "mobCeAdPageBlockToast(I)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
        invoke(num.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(int i) {
        String previousPage;
        MobComponent mobComponent = (MobComponent) this.receiver;
        Aweme currentAweme = mobComponent.getCurrentAweme();
        if (currentAweme != null && currentAweme.isAd()) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            HashMap<String, String> mobParams = currentAweme.getMobParams();
            if (mobParams != null) {
                MobComponent.LJZ(linkedHashMap, true, mobParams);
            }
            mobComponent.LJJZ(currentAweme, linkedHashMap);
            String eventType = mobComponent.getEventType();
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", mobComponent.getEventType());
            FeedParam paramP = mobComponent.a.getParamP();
            if (paramP != null) {
                previousPage = paramP.getPreviousPage();
            } else {
                previousPage = null;
            }
            eventMapBuilderNewBuilder.appendParam("previous_page", previousPage);
            eventMapBuilderNewBuilder.appendParam((Map<? extends String, ? extends String>) linkedHashMap);
            C1697090u9g.LJIILJJIL(eventType, "ce_adpage_block_toast", eventMapBuilderNewBuilder.builder(), currentAweme, null);
        }
    }
}
