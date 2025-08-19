package com.ss.android.ugc.aweme.poi.ui.detail.component;

import X.C0XNL;
import X.C1002310c54;
import X.C1357305Cu;
import X.C167H;
import X.C2226408h9;
import X.C834160Wh9;
import Y.AConsumerS129S0100000_42;
import android.content.Context;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.feed.component.PoiRateEntryScoreIconView;
import com.ss.android.ugc.aweme.newdetail.widget.PoiRepeatTextureBgView;
import com.ss.android.ugc.aweme.poi.model.PoiBundle;
import com.ss.android.ugc.aweme.poi.model.PoiDetail;
import com.ss.android.ugc.aweme.poi.model.PoiExtension;
import com.ss.android.ugc.aweme.poi.model.PoiTagRateCardStruct;
import com.ss.android.ugc.aweme.poi.model.PoiTagRateGradeStruct;
import com.ss.android.ugc.aweme.poi.ui.detail.component.PoiCommentLayout;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import io.reactivex.Observable;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS35S0310000_42;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.ALambdaS926S0100000_42;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import t.TimonTransmit;

/* loaded from: classes38.dex */
public final class PoiCommentLayout extends C834160Wh9 {
    public Map<Integer, View> b;
    public PoiDetail c;
    public PoiBundle d;
    public int e;
    public final String f;
    public final Function1<Integer, Unit> g;
    public final Function1<Integer, Unit> h;
    public final Function1<Integer, Unit> i;
    public C1357305Cu j;
    public boolean k;
    public PoiRepeatTextureBgView l;

    /* renamed from: m, reason: collision with root package name */
    public ConstraintLayout f11762m;
    public RecyclerView n;
    public PoiRateEntryScoreIconView o;

    public final void setLight(boolean z) {
    }

    public final int getLayoutHeight() {
        return this.e;
    }

    public final PoiBundle getPoiBundle() {
        return this.d;
    }

    public final PoiDetail getPoiDetail() {
        return this.c;
    }

    public final void setLayoutHeight(int i) {
        this.e = i;
    }

    public final void setPoiBundle(PoiBundle poiBundle) {
        this.d = poiBundle;
    }

    public final void setPoiDetail(PoiDetail poiDetail) {
        this.c = poiDetail;
    }

    public final View LIZ(int i) {
        if (this.b == null) {
            this.b = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.b.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, i);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                this.b.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // X.C834160Wh9, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.ui.de.com3.PoiCommentLayout", "com_ss_android_ugc_aweme_poi_ui_detail_component_PoiCommentLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setContentPadding(int[] padding) {
        Intrinsics.checkNotNullParameter(padding, "padding");
        ConstraintLayout constraintLayout = this.f11762m;
        if (constraintLayout != null) {
            constraintLayout.setPadding(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, padding[0], GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, padding[1], GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, padding[2], GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, padding[3], GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x004c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ(int r6) {
        /*
            r5 = this;
            com.ss.android.ugc.aweme.poi.model.PoiDetail r0 = r5.c
            r4 = 0
            if (r0 == 0) goto L5c
            com.ss.android.ugc.aweme.poi.model.PoiExtension r0 = r0.poiExtension
            if (r0 == 0) goto L5c
            com.ss.android.ugc.aweme.poi.model.PoiTagRateCardStruct r1 = r0.poiTagRateCardStruct
        Lb:
            if (r1 == 0) goto L5a
            java.util.List r0 = r1.getExpGroups()
        L11:
            boolean r0 = X.C2195808cD.LIZ(r0)
            java.lang.String r3 = "&creation_id="
            if (r0 == 0) goto L5e
            if (r1 == 0) goto L4c
            java.lang.String r0 = r1.getSchemaUrl()
            if (r0 == 0) goto L4c
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            r1.append(r0)
            java.lang.String r0 = "&rate_grade_type="
            r1.append(r0)
            r1.append(r6)
            java.lang.String r0 = "&enter_from=poi_page&poi_enter_id="
            r1.append(r0)
            com.ss.android.ugc.aweme.poi.model.PoiBundle r0 = r5.d
            if (r0 == 0) goto L3b
            java.lang.String r4 = r0.enterId
        L3b:
            r1.append(r4)
            r1.append(r3)
            java.lang.String r0 = r5.f
            r1.append(r0)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            if (r1 != 0) goto L4e
        L4c:
            java.lang.String r1 = ""
        L4e:
            android.content.Context r0 = r5.getContext()
            com.bytedance.router.SmartRoute r0 = com.bytedance.router.SmartRouter.buildRoute(r0, r1)
            r0.open()
            return
        L5a:
            r0 = r4
            goto L11
        L5c:
            r1 = r4
            goto Lb
        L5e:
            android.content.Context r2 = r5.getContext()
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "//poi/comment?is_modal=1&grade_type="
            r1.append(r0)
            r1.append(r6)
            java.lang.String r0 = "&poi_id="
            r1.append(r0)
            com.ss.android.ugc.aweme.poi.model.PoiDetail r0 = r5.c
            if (r0 == 0) goto Lce
            java.lang.String r0 = r0.getPoiId()
        L7b:
            r1.append(r0)
            java.lang.String r0 = "&poi_backend_type="
            r1.append(r0)
            com.ss.android.ugc.aweme.poi.model.PoiDetail r0 = r5.c
            if (r0 == 0) goto Lcc
            java.lang.String r0 = r0.getBackendType()
        L8b:
            r1.append(r0)
            java.lang.String r0 = "&enter_from=poi_page&source_type=0&source_id="
            r1.append(r0)
            com.ss.android.ugc.aweme.poi.model.PoiDetail r0 = r5.c
            if (r0 == 0) goto Lca
            java.lang.String r0 = r0.getPoiId()
        L9b:
            r1.append(r0)
            java.lang.String r0 = "&has_reward="
            r1.append(r0)
            boolean r0 = r5.k
            r1.append(r0)
            java.lang.String r0 = "&poi_enter_id="
            r1.append(r0)
            com.ss.android.ugc.aweme.poi.model.PoiBundle r0 = r5.d
            if (r0 == 0) goto Lb3
            java.lang.String r4 = r0.enterId
        Lb3:
            r1.append(r4)
            r1.append(r3)
            java.lang.String r0 = r5.f
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.bytedance.router.SmartRoute r0 = com.bytedance.router.SmartRouter.buildRoute(r2, r0)
            r0.open()
            return
        Lca:
            r0 = r4
            goto L9b
        Lcc:
            r0 = r4
            goto L8b
        Lce:
            r0 = r4
            goto L7b
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.poi.ui.detail.component.PoiCommentLayout.LIZJ(int):void");
    }

    public final void LJ(String str, Function1<? super EventMapBuilder, Unit> function1) {
        String str2;
        Integer numValueOf;
        PoiExtension poiExtension;
        PoiTagRateCardStruct poiTagRateCardStruct;
        List<PoiTagRateGradeStruct> rateGrade;
        PoiDetail poiDetail = this.c;
        if (poiDetail != null && poiDetail.actualSourceType == 1) {
            str2 = "publish_poi_bar";
        } else {
            str2 = "order_poi_bar";
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "poi_page");
        eventMapBuilderNewBuilder.appendParam("entrance_name", str2);
        PoiDetail poiDetail2 = this.c;
        Integer numValueOf2 = null;
        if (poiDetail2 != null) {
            numValueOf = Integer.valueOf(poiDetail2.actualSourceType);
        } else {
            numValueOf = null;
        }
        eventMapBuilderNewBuilder.appendParam("source_type", numValueOf);
        eventMapBuilderNewBuilder.appendParam("creation_id", this.f);
        PoiDetail poiDetail3 = this.c;
        if (poiDetail3 != null && (poiExtension = poiDetail3.poiExtension) != null && (poiTagRateCardStruct = poiExtension.poiTagRateCardStruct) != null && (rateGrade = poiTagRateCardStruct.getRateGrade()) != null) {
            numValueOf2 = Integer.valueOf(rateGrade.size());
        }
        eventMapBuilderNewBuilder.appendParam("attitude_grades_cnt", numValueOf2);
        if (function1 != null) {
            Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
            function1.invoke(eventMapBuilderNewBuilder);
        }
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        C1002310c54.LIZJ(str, mapBuilder);
    }

    public final void LIZLLL(String str, Function1<? super EventMapBuilder, Unit> function1) {
        String str2;
        String str3;
        String poiId;
        String backendType;
        String str4;
        PoiExtension poiExtension;
        PoiTagRateCardStruct poiTagRateCardStruct;
        List<PoiTagRateGradeStruct> rateGrade;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "poi_page");
        PoiBundle poiBundle = this.d;
        if (poiBundle == null || (str2 = poiBundle.sessionId) == null) {
            str2 = "";
        }
        eventMapBuilderNewBuilder.appendParam("poi_enter_id", str2);
        PoiBundle poiBundle2 = this.d;
        Integer numValueOf = null;
        if (poiBundle2 != null) {
            str3 = poiBundle2.from;
        } else {
            str3 = null;
        }
        eventMapBuilderNewBuilder.appendParam("poi_enter_page", str3);
        PoiDetail poiDetail = this.c;
        if (poiDetail != null) {
            poiId = poiDetail.getPoiId();
        } else {
            poiId = null;
        }
        eventMapBuilderNewBuilder.appendParam("poi_id", poiId);
        PoiDetail poiDetail2 = this.c;
        if (poiDetail2 != null) {
            backendType = poiDetail2.getBackendType();
        } else {
            backendType = null;
        }
        eventMapBuilderNewBuilder.appendParam("poi_backend_type", backendType);
        if (this.k) {
            str4 = ProfileManager.VERSION;
        } else {
            str4 = "0";
        }
        eventMapBuilderNewBuilder.appendParam("has_reward", str4);
        PoiDetail poiDetail3 = this.c;
        if (poiDetail3 != null && (poiExtension = poiDetail3.poiExtension) != null && (poiTagRateCardStruct = poiExtension.poiTagRateCardStruct) != null && (rateGrade = poiTagRateCardStruct.getRateGrade()) != null) {
            numValueOf = Integer.valueOf(rateGrade.size());
        }
        eventMapBuilderNewBuilder.appendParam("attitude_grades_cnt", numValueOf);
        if (function1 != null) {
            Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
            function1.invoke(eventMapBuilderNewBuilder);
        }
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        C1002310c54.LIZJ(str, mapBuilder);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PoiCommentLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = new LinkedHashMap();
        this.f = C167H.LIZJ();
        this.g = new ALambdaS926S0100000_42(this, 440);
        this.h = new ALambdaS926S0100000_42(this, 441);
        this.i = new ALambdaS926S0100000_42(this, 439);
    }

    public final void LIZIZ(PoiBundle poiBundle, PoiDetail poiDetail, int i, C2226408h9 c2226408h9) {
        this.d = poiBundle;
        TimonTransmit.android_view_View_post(this, new Runnable() { // from class: X.07if
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                PoiCommentLayout poiCommentLayout = this.a;
                poiCommentLayout.setLayoutHeight(poiCommentLayout.getHeight());
                this.a.getLayoutParams().height = 0;
                PoiCommentLayout poiCommentLayout2 = this.a;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(poiCommentLayout2, poiCommentLayout2.getLayoutParams());
            }
        });
        Intrinsics.checkNotNullExpressionValue(Observable.just("").delay(i, TimeUnit.SECONDS).subscribe(new AConsumerS129S0100000_42((Function1) new ALambdaS35S0310000_42(this, poiDetail, false, c2226408h9, 3), 85), new AConsumerS129S0100000_42((Function1) new ALambdaS888S0100000_4(this, 639), 85)), "subscribe(...)");
    }
}
