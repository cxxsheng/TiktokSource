package com.ss.android.ugc.aweme.template;

import Y.AConsumerS131S0100000_44;
import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.ui.anchor.BaseFeedsAnchor;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.tools.cutsamemv.model.NewMvItem;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.BehaviorSubject;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS928S0100000_44;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class MusicBeatTemplateAnchor extends BaseFeedsAnchor {
    public static final /* synthetic */ int I = 0;
    public Disposable A;
    public Disposable B;
    public int C;
    public int D;
    public int E;
    public long F;
    public String G;
    public long H;
    public final Activity x;
    public final String y;
    public BehaviorSubject<NewMvItem> z;

    @Override // com.ss.android.ugc.aweme.base.ui.anchor.BaseFeedsAnchor
    public final void LJJ() {
        CreativeMonitorExperiment.LJII("anchor_entrance_show", new ALambdaS928S0100000_44(this, CameraPositionSearchWaitTime.DEFAULT));
    }

    @Override // com.ss.android.ugc.aweme.base.ui.anchor.BaseFeedsAnchor, X.InterfaceC21598119Xs
    public final void onDestroyView() {
        super.onDestroyView();
        Disposable disposable = this.B;
        if (disposable != null && !disposable.isDisposed()) {
            disposable.dispose();
        }
        Disposable disposable2 = this.A;
        if (disposable2 != null && !disposable2.isDisposed()) {
            disposable2.dispose();
        }
    }

    public final Map<String, String> LJJI() {
        return MapsKt__MapsKt.mapOf(TuplesKt.to("anchor_type", "sync_video"), TuplesKt.to("sync_type", this.G), TuplesKt.to("sync_material_cnt", String.valueOf(this.E)));
    }

    @Override // com.ss.android.ugc.aweme.base.ui.anchor.BaseFeedsAnchor
    public final void mobAnchorClickRealImpl(Integer num) {
        CreativeMonitorExperiment.LJII("anchor_entrance_click", new ALambdaS928S0100000_44(this, 199));
    }

    @Override // com.ss.android.ugc.aweme.base.ui.anchor.BaseFeedsAnchor, X.InterfaceC21598119Xs
    public final void onClick(View view) {
        Disposable disposableSubscribe;
        Observable<NewMvItem> observableObserveOn;
        super.onClick(view);
        BehaviorSubject<NewMvItem> behaviorSubject = this.z;
        if (behaviorSubject != null && (observableObserveOn = behaviorSubject.observeOn(AndroidSchedulers.mainThread())) != null) {
            disposableSubscribe = observableObserveOn.subscribe(new AConsumerS131S0100000_44((Function1) new ALambdaS928S0100000_44(this, 201), 72), new AConsumerS131S0100000_44((Function1) new ALambdaS928S0100000_44(this, 202), 72));
        } else {
            disposableSubscribe = null;
        }
        this.A = disposableSubscribe;
    }

    /* JADX WARN: Removed duplicated region for block: B:71:0x019e  */
    @Override // com.ss.android.ugc.aweme.base.ui.anchor.BaseFeedsAnchor, X.InterfaceC21598119Xs
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIILLIIL(org.json.JSONObject r12, com.ss.android.ugc.aweme.feed.model.Aweme r13) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 423
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.template.MusicBeatTemplateAnchor.LJIILLIIL(org.json.JSONObject, com.ss.android.ugc.aweme.feed.model.Aweme):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MusicBeatTemplateAnchor(ViewGroup parent, Activity activity, String str) {
        super(parent);
        Intrinsics.checkNotNullParameter(parent, "parent");
        this.x = activity;
        this.y = str;
        this.G = "";
    }

    public static void LJJIFFI(final int i, final String str, final String str2, final String str3, final String str4, final boolean z) {
        CreativeMonitorExperiment.LJII("music_beat_template_fetch_detail_success", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.template.MusicBeatTemplateAnchor$mobFetchTemplateDetail$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                creativeMobEvent.appendParam("status", !z ? 1 : 0);
                creativeMobEvent.appendParam("aweme_id", str2);
                creativeMobEvent.appendParam("template_id", str);
                if (!z) {
                    creativeMobEvent.appendParam("error_code", i);
                    creativeMobEvent.appendParam("error_msg", str3);
                    creativeMobEvent.appendParam("log_id", str4);
                }
                return Unit.INSTANCE;
            }
        });
    }
}
