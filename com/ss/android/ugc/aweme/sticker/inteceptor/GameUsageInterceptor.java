package com.ss.android.ugc.aweme.sticker.inteceptor;

import X.C0RVK;
import X.C1DRD;
import X.C699860RQn;
import X.C700680RTr;
import X.C739390Ssg;
import X.InterfaceC692370Qz2;
import android.content.Context;
import android.content.DialogInterface;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleDialogFactory;
import com.ss.android.ugc.aweme.sticker.dispatcher.inteceptor.InterceptResult;
import com.ss.android.ugc.aweme.sticker.dispatcher.request.RequestSource;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.HashMap;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class GameUsageInterceptor implements InterfaceC692370Qz2 {
    public final Context LIZ;
    public final ShortVideoContext LIZIZ;
    public final Function1<C0RVK<?>, Unit> LIZJ;
    public C0RVK LIZLLL;

    @Override // X.InterfaceC692370Qz2
    public final <T> InterceptResult LIZ(final C0RVK<T> request) {
        C700680RTr c700680RTr;
        RequestSource requestSource;
        Intrinsics.checkNotNullParameter(request, "request");
        if (!Intrinsics.areEqual(this.LIZLLL, request) && (request instanceof C700680RTr) && ((requestSource = (c700680RTr = (C700680RTr) request).LIZJ) == RequestSource.UI_CLICK || requestSource == RequestSource.UI_GALLERY)) {
            Effect effect = c700680RTr.LIZ;
            if (C699860RQn.LJIIJJI(effect) && !this.LIZIZ.b.g.isEmpty()) {
                Pair[] pairArr = new Pair[3];
                pairArr[0] = TuplesKt.to("prop_id", effect.getEffectId());
                pairArr[1] = TuplesKt.to("creation_id", this.LIZIZ.F);
                String shootWay = this.LIZIZ.getEditReportModel().getShootWay();
                if (shootWay == null) {
                    shootWay = "";
                }
                pairArr[2] = TuplesKt.to("shoot_way", shootWay);
                final HashMap mapHashMapOf = MapsKt__MapsKt.hashMapOf(pairArr);
                Context context = this.LIZ;
                C1DRD c1drd = new C1DRD();
                c1drd.LIZ.LIZIZ = C739390Ssg.LIZJ(R.string.__res_0x7f11b5c7);
                c1drd.LIZ.LIZ = C739390Ssg.LIZJ(R.string.__res_0x7f11b5c6);
                c1drd.LIZ(C739390Ssg.LIZJ(R.string.__res_0x7f110cca), new DialogInterface.OnClickListener() { // from class: com.ss.android.ugc.aweme.sticker.inteceptor.GameUsageInterceptor$intercept$1$1
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i) {
                        mapHashMapOf.put("to_status", "cancel");
                        final HashMap<String, String> map = mapHashMapOf;
                        CreativeMonitorExperiment.LJII("shoot_video_delete_confirm", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.sticker.inteceptor.GameUsageInterceptor$intercept$1$1.1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                                EventMapBuilder creativeMobEvent = eventMapBuilder;
                                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                                creativeMobEvent.appendParam((HashMap<? extends String, ? extends String>) map);
                                return Unit.INSTANCE;
                            }
                        });
                    }
                });
                c1drd.LIZIZ(C739390Ssg.LIZJ(R.string.__res_0x7f111e87), new DialogInterface.OnClickListener() { // from class: com.ss.android.ugc.aweme.sticker.inteceptor.GameUsageInterceptor$intercept$1$2
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i) {
                        mapHashMapOf.put("to_status", "confirm");
                        final HashMap<String, String> map = mapHashMapOf;
                        CreativeMonitorExperiment.LJII("shoot_video_delete_confirm", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.sticker.inteceptor.GameUsageInterceptor$intercept$1$2.1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                                EventMapBuilder creativeMobEvent = eventMapBuilder;
                                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                                creativeMobEvent.appendParam((HashMap<? extends String, ? extends String>) map);
                                return Unit.INSTANCE;
                            }
                        });
                        GameUsageInterceptor gameUsageInterceptor = this;
                        C0RVK<T> c0rvk = request;
                        gameUsageInterceptor.LIZLLL = c0rvk;
                        gameUsageInterceptor.LIZJ.invoke(c0rvk);
                    }
                });
                CreativeStyleDialogFactory.LIZ(context, 1411, c1drd).show();
                return new InterceptResult(true, null);
            }
            return new InterceptResult(false, null);
        }
        return new InterceptResult(false, null);
    }

    public GameUsageInterceptor(FragmentActivity context, ShortVideoContext shortVideoContext, Function1 onUseGameEffect) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        Intrinsics.checkNotNullParameter(onUseGameEffect, "onUseGameEffect");
        this.LIZ = context;
        this.LIZIZ = shortVideoContext;
        this.LIZJ = onUseGameEffect;
    }
}
