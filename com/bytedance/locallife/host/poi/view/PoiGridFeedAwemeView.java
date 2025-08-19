package com.bytedance.locallife.host.poi.view;

import X.C0HHR;
import X.C0T9N;
import X.C0XNL;
import X.C1015710cQg;
import X.C1015810cQq;
import X.C160M;
import X.C16KA;
import X.C1906080zal;
import X.C305480BrT;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.commerce.base.res.ResUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.locallife.biz.mob.EventType;
import com.bytedance.locallife.dito.core.BaseDitoView;
import com.bytedance.locallife.model.poi.resp.PoiDetail;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.ui.ViewHolderCommonTagTextView;
import com.ss.android.ugc.aweme.poi.model.PoiBundle;
import com.ss.android.ugc.aweme.poi.model.PoiStruct;
import com.ss.android.ugc.aweme.views.RoundedRelativeLayout;
import defpackage.v2;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS921S0100000_37;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class PoiGridFeedAwemeView extends BaseDitoView<C16KA> {
    public TextView A;
    public ViewGroup B;
    public LinearLayout C;
    public SmartImageView D;
    public DuxTextView E;
    public DuxTextView F;
    public final int G;
    public PoiBundle H;
    public PoiDetail I;

    /* renamed from: J, reason: collision with root package name */
    public String f7996J;
    public View K;
    public ImageView v;
    public ViewHolderCommonTagTextView w;
    public View x;
    public SmartImageView y;
    public ViewGroup z;

    @Override // com.bytedance.locallife.dito.core.BaseDitoView
    public final void LJJIJ() {
        Aweme awemeLIZJ;
        HashSet hashSet;
        PoiStruct poiStruct;
        String str;
        String backendTypeCode;
        String str2;
        String poiId;
        String backendType;
        String str3;
        Aweme awemeLIZJ2;
        super.LJJIJ();
        C16KA model = getModel();
        if (model != null && (awemeLIZJ = model.LIZJ()) != null) {
            Object obj = getDitoViewModel().A.get("grid_mob_set");
            String str4 = null;
            if ((obj instanceof HashSet) && (hashSet = (HashSet) obj) != null && !CollectionsKt___CollectionsKt.contains(hashSet, awemeLIZJ.getAid())) {
                String aid = awemeLIZJ.getAid();
                if (aid == null) {
                    aid = "";
                }
                hashSet.add(aid);
                C16KA model2 = getModel();
                if (model2 != null && (awemeLIZJ2 = model2.LIZJ()) != null) {
                    poiStruct = awemeLIZJ2.getPoiStruct();
                } else {
                    poiStruct = null;
                }
                C1015810cQq c1015810cQqLIZIZ = new C1015710cQg(null).LIZ().LIZIZ(new ALambdaS921S0100000_37(this, 252));
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                if (poiStruct != null) {
                    str = poiStruct.poiId;
                } else {
                    str = null;
                }
                eventMapBuilderNewBuilder.appendParam("poi_id", str);
                if (poiStruct != null) {
                    backendTypeCode = poiStruct.getBackendTypeCode();
                } else {
                    backendTypeCode = null;
                }
                eventMapBuilderNewBuilder.appendParam("poi_backend_type", backendTypeCode);
                PoiBundle poiBundle = this.H;
                if (poiBundle != null) {
                    str2 = poiBundle.enterId;
                } else {
                    str2 = null;
                }
                eventMapBuilderNewBuilder.appendParam("poi_enter_id", str2);
                PoiDetail poiDetail = this.I;
                if (poiDetail != null) {
                    poiId = poiDetail.getPoiId();
                } else {
                    poiId = null;
                }
                eventMapBuilderNewBuilder.appendParam("page_poi_id", poiId);
                PoiDetail poiDetail2 = this.I;
                if (poiDetail2 != null) {
                    backendType = poiDetail2.getBackendType();
                } else {
                    backendType = null;
                }
                eventMapBuilderNewBuilder.appendParam("page_poi_backend_type", backendType);
                if (C160M.LIZIZ(awemeLIZJ.getPoiStruct())) {
                    str3 = ProfileManager.VERSION;
                } else {
                    str3 = "0";
                }
                eventMapBuilderNewBuilder.appendParam("poi_device_samecity", str3);
                HashMap<String, String> mobParams = awemeLIZJ.getMobParams();
                if (mobParams != null) {
                    str4 = mobParams.get("tt_log_id");
                }
                eventMapBuilderNewBuilder.appendParam("tt_log_id", str4);
                eventMapBuilderNewBuilder.appendParam("group_id", awemeLIZJ.getAid());
                eventMapBuilderNewBuilder.appendParam("order", String.valueOf(getPosition() + 1));
                eventMapBuilderNewBuilder.appendParam("author_id", awemeLIZJ.getAuthorUid());
                Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
                Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
                c1015810cQqLIZIZ.LIZIZ(EventType.VIEW);
                c1015810cQqLIZIZ.LIZLLL("poi_video_show", mapBuilder);
            }
        }
    }

    @Override // com.bytedance.locallife.dito.core.BaseDitoView
    public final void onCreate() throws Throwable {
        PoiBundle poiBundle;
        PoiDetail poiDetail;
        String str;
        super.onCreate();
        Object obj = getDitoViewModel().A.get("poi_bundle");
        View view = null;
        if (obj instanceof PoiBundle) {
            poiBundle = (PoiBundle) obj;
        } else {
            poiBundle = null;
        }
        this.H = poiBundle;
        Object obj2 = getDitoViewModel().A.get("poi_detail");
        if (obj2 instanceof PoiDetail) {
            poiDetail = (PoiDetail) obj2;
        } else {
            poiDetail = null;
        }
        this.I = poiDetail;
        Object obj3 = getDitoViewModel().A.get("poi_detail_str");
        if (obj3 instanceof String) {
            str = (String) obj3;
        } else {
            str = null;
        }
        this.f7996J = str;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d2988, this, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        this.K = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate instanceof RoundedRelativeLayout) {
            View view2 = this.K;
            if (view2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("itemView");
                view2 = null;
            }
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            ((RoundedRelativeLayout) view2).setBorderRadius(C1906080zal.LIZ(context, 4.0f));
        }
        setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFFFFF"));
        View view3 = this.K;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("itemView");
            view3 = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.k___res_0x7f0a4c63);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.v = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View view4 = this.K;
        if (view4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("itemView");
            view4 = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id._0y7_res_0x7f0aaf6f);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.w = (ViewHolderCommonTagTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View view5 = this.K;
        if (view5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("itemView");
            view5 = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view5, R.id.fb8);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.x = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View view6 = this.K;
        if (view6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("itemView");
            view6 = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view6, R.id.cover);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.y = (SmartImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View view7 = this.K;
        if (view7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("itemView");
            view7 = null;
        }
        addView(view7);
        View view8 = this.K;
        if (view8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("itemView");
            view8 = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view8, R.id.a_x_res_0x7f0a0c61);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.z = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(getContext());
        ViewGroup viewGroup = this.z;
        if (viewGroup == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBottomContainer");
            viewGroup = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflaterFrom, R.layout.__res_0x7f0d2989, viewGroup, false);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 != null) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, R.id.count);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
            this.A = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, R.id.comment_container);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "findViewById(...)");
            this.B = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, R.id.ee6);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8, "findViewById(...)");
            this.C = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, R.id.d_v);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9, "findViewById(...)");
            this.D = (SmartImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, R.id.ead);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10, "findViewById(...)");
            this.E = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, R.id.edq);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11, "findViewById(...)");
            this.F = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11;
        }
        ViewGroup viewGroup2 = this.z;
        if (viewGroup2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBottomContainer");
            viewGroup2 = null;
        }
        viewGroup2.addView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
        View view9 = this.K;
        if (view9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("itemView");
        } else {
            view = view9;
        }
        C0HHR.LJ(view, new C0T9N() { // from class: X.05KE
            @Override // X.C0T9N
            public final void LIZ(View view10, AccessibilityNodeInfoCompat info) {
                Intrinsics.checkNotNullParameter(info, "info");
                info.setClassName(Button.class.getName());
                info.setContentDescription(ResUtilKt.getString(R.string.__res_0x7f11b696));
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:131:0x0237  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x025b  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x025d  */
    @Override // com.bytedance.locallife.dito.core.BaseDitoView
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJIL() throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 1325
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.locallife.host.poi.view.PoiGridFeedAwemeView.LJJIL():void");
    }

    @Override // com.bytedance.locallife.dito.core.BaseDitoView, com.bytedance.locallife.dito.baseview.RoundFrameLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.lo.hos.p.v.poi110", "com_bytedance_locallife_host_poi_view_PoiGridFeedAwemeView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PoiGridFeedAwemeView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.G = (C305480BrT.LIZJ() - C1906080zal.LIZ(context, 20.0f)) / 2;
    }
}
