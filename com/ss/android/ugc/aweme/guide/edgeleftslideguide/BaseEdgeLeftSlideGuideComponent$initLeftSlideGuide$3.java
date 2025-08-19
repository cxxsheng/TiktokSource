package com.ss.android.ugc.aweme.guide.edgeleftslideguide;

import X.C1399870mQI;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final /* synthetic */ class BaseEdgeLeftSlideGuideComponent$initLeftSlideGuide$3 extends FunctionReferenceImpl implements Function1<Boolean, Unit> {
    public BaseEdgeLeftSlideGuideComponent$initLeftSlideGuide$3(Object obj) {
        super(1, obj, BaseEdgeLeftSlideGuideComponent.class, "actionAfterShowGuide", "actionAfterShowGuide(Z)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
        invoke(bool.booleanValue());
        return Unit.INSTANCE;
    }

    public final void invoke(boolean z) {
        AbsFeedComponent absFeedComponent = (AbsFeedComponent) this.receiver;
        absFeedComponent.getClass();
        if (z) {
            String str = C1399870mQI.LIZ;
            String eventType = absFeedComponent.getEventType();
            Intrinsics.checkNotNullParameter(eventType, "eventType");
            Keva keva = C1399870mQI.LJ;
            int i = C1399870mQI.LIZJ + 1;
            C1399870mQI.LIZJ = i;
            keva.storeInt("show_guide_times", i);
            String str2 = new SimpleDateFormat("yyyy-MM-dd").format(Calendar.getInstance().getTime());
            Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
            C1399870mQI.LIZIZ = str2;
            C1399870mQI.LIZ = str2;
            keva.storeString("record_date", str2);
            C1399870mQI.LIZLLL.put(eventType, Boolean.TRUE);
            keva.storeBoolean(eventType, true);
        }
    }
}
