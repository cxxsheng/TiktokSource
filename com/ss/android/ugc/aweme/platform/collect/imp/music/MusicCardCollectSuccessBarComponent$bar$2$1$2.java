package com.ss.android.ugc.aweme.platform.collect.imp.music;

import X.C03BK;
import X.C0G0A;
import X.C10OM;
import X.InterfaceC1340110kru;
import android.content.Context;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public /* synthetic */ class MusicCardCollectSuccessBarComponent$bar$2$1$2 extends FunctionReferenceImpl implements Function1<Context, Unit> {
    public MusicCardCollectSuccessBarComponent$bar$2$1$2(Object obj) {
        super(1, obj, MusicCardCollectSuccessBarComponent.class, "onClickBar", "onClickBar(Landroid/content/Context;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Context context) {
        invoke2(context);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(Context p0) {
        C0G0A c0g0a;
        Map<String, String> mapInvoke;
        Intrinsics.checkNotNullParameter(p0, "p0");
        MusicCardCollectSuccessBarComponent musicCardCollectSuccessBarComponent = (MusicCardCollectSuccessBarComponent) this.receiver;
        InterfaceC1340110kru interfaceC1340110kru = musicCardCollectSuccessBarComponent.a;
        if (interfaceC1340110kru != null && (c0g0a = (C0G0A) musicCardCollectSuccessBarComponent.b) != null) {
            Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("enter_from", interfaceC1340110kru.LJI()));
            Function0<Map<String, String>> function0 = musicCardCollectSuccessBarComponent.d;
            if (function0 != null && (mapInvoke = function0.invoke()) != null) {
                mapMutableMapOf.putAll(mapInvoke);
                mapMutableMapOf.putAll(C03BK.LIZIZ(c0g0a.LIZ));
            }
            TrackerAttributionWrapper.mobClickHelperOnEventV3("favorite_notice_click", (Map<String, String>) mapMutableMapOf, "com.ss.android.ugc.aweme.platform.collect.imp.music.MusicCardCollectSuccessBarComponent", "com.ss.android.ugc.aweme.platform.collect.imp.music.MusicCardCollectSuccessBarComponent", "onClickBar", "(Landroid/content/Context;)V", "0");
            C10OM.LIZ(p0, c0g0a, interfaceC1340110kru.LJI());
        }
    }
}
