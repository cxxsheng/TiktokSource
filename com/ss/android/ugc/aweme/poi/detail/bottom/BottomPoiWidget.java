package com.ss.android.ugc.aweme.poi.detail.bottom;

import X.C0XNL;
import X.C14HE;
import X.C20741615zH;
import X.C920003bv;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.net.Uri;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.android.flexbox.FlexboxLayout;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.poi.collect.view.PoiFeedBottomCollectView;
import com.ss.android.ugc.aweme.poi.collect.viewmodel.PoiFeedCollectViewModel;
import com.ss.android.ugc.aweme.poi.model.NearbyHotRankPoiStruct;
import com.ss.android.ugc.aweme.poi.model.PoiBizStruct;
import com.ss.android.ugc.aweme.poi.model.PoiStruct;
import defpackage.v2;
import io.reactivex.disposables.Disposable;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes38.dex */
public final class BottomPoiWidget extends LinearLayout {
    public final PoiFeedBottomCollectView A;
    public final FeedParam a;
    public Map<Integer, View> b;
    public PoiStruct c;
    public PoiStruct d;
    public PoiBizStruct e;
    public C20741615zH f;
    public PoiStruct g;
    public String h;
    public Aweme i;
    public PoiFeedCollectViewModel j;
    public boolean k;
    public Disposable l;

    /* renamed from: m, reason: collision with root package name */
    public final ConstraintLayout f11694m;
    public final FrameLayout n;
    public final RemoteImageView o;
    public final ConstraintLayout p;
    public final DmtTextView q;
    public final DmtTextView r;
    public final DmtTextView s;

    /* renamed from: t, reason: collision with root package name */
    public final DmtTextView f11695t;
    public final View u;
    public final DmtTextView v;
    public final FlexboxLayout w;
    public final DmtTextView x;
    public final LinearLayout y;
    public final DmtTextView z;

    public final FeedParam getParams() {
        return this.a;
    }

    public final PoiFeedCollectViewModel getCollectViewModel() {
        PoiFeedCollectViewModel poiFeedCollectViewModel = this.j;
        if (poiFeedCollectViewModel != null) {
            return poiFeedCollectViewModel;
        }
        Intrinsics.throwUninitializedPropertyAccessException("collectViewModel");
        return null;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(39:104|(4:106|(1:108)(1:123)|109|(1:111)(1:124))(0)|112|(1:114)(40:117|(1:119)(2:120|(1:122))|116|246|125|(1:150)|147|(2:149|151)|152|155|(1:157)(1:217)|158|(1:160)(1:216)|161|(1:163)(1:215)|164|(1:166)|167|(1:169)|170|(1:214)|174|(1:178)|179|(1:181)|182|(1:184)(1:213)|185|(1:187)(1:212)|188|(1:210)(4:192|(1:194)|195|(7:218|(1:242)(4:228|(1:230)|231|(2:244|245)(4:236|(1:238)(1:241)|239|240))|243|231|(0)|244|245)(4:204|(1:206)(1:209)|207|208))|211|195|(0)|218|(3:220|242|243)(0)|231|(0)|244|245)|115|116|246|125|(11:133|135|137|139|141|143|145|150|147|(0)|152)(7:127|129|131|150|147|(0)|152)|155|(0)(0)|158|(0)(0)|161|(0)(0)|164|(0)|167|(0)|170|(2:172|214)(0)|174|(2:176|178)|179|(0)|182|(0)(0)|185|(0)(0)|188|(3:190|210|211)(0)|195|(0)|218|(0)(0)|231|(0)|244|245) */
    /* JADX WARN: Code restructure failed: missing block: B:153:0x0324, code lost:
    
        r2 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:154:0x0325, code lost:
    
        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r2, "c.s.a.u.aw.p.de.bot.bot11", "enpoidet", "java/lang/Throwable", com.bytedance.common.profilesdk.ProfileManager.VERSION);
        kotlin.Result.m1866constructorimpl(kotlin.ResultKt.createFailure(r2));
     */
    /* JADX WARN: Removed duplicated region for block: B:100:0x0234  */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0237  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x02c6  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x0311  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x033a  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x0347  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x0376  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x03b6  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x03dd  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x040c  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x0422  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x042e  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x0474 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:210:0x049e  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x04a1  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x04a6  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x04a8  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x04ab  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x04ae  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x04b1  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x04b8  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x04de A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:242:0x04fe  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0172  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x01a1  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x01b7  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x01c3  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x01f3  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0227  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x022c  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x022e  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0231  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ() {
        /*
            Method dump skipped, instructions count: 1310
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.poi.detail.bottom.BottomPoiWidget.LIZIZ():void");
    }

    public final void setBackupPoiStruct(PoiStruct poiStruct) {
        this.g = poiStruct;
    }

    public final void setCurAweme(Aweme aweme) {
        this.i = aweme;
    }

    public final void setAwemeId(String awemeId) {
        Intrinsics.checkNotNullParameter(awemeId, "awemeId");
        this.h = awemeId;
    }

    public final void setCollectViewModel(PoiFeedCollectViewModel poiFeedCollectViewModel) {
        Intrinsics.checkNotNullParameter(poiFeedCollectViewModel, "<set-?>");
        this.j = poiFeedCollectViewModel;
    }

    public static BottomBarScene LIZLLL(PoiBizStruct poiBizStruct) {
        NearbyHotRankPoiStruct nearbyHotRankInfo;
        if (poiBizStruct != null && (nearbyHotRankInfo = poiBizStruct.getNearbyHotRankInfo()) != null && nearbyHotRankInfo.isValid()) {
            return BottomBarScene.NEARBY_RANK;
        }
        return BottomBarScene.NORMAL;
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

    @Override // android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.de.bot.bot11", "com_ss_android_ugc_aweme_poi_detail_bottom_BottomPoiWidget_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final String LIZJ(Map map) throws JSONException {
        boolean z;
        String str;
        String aid;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (map != null) {
            linkedHashMap.putAll(map);
        }
        Aweme aweme = this.i;
        if (aweme != null && aweme.isMultiImage()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            str = "0";
        } else {
            str = ProfileManager.VERSION;
        }
        linkedHashMap.put("is_video", str);
        Aweme aweme2 = this.i;
        if (aweme2 == null || (aid = aweme2.getAid()) == null) {
            aid = "";
        }
        linkedHashMap.put("from_group_id", aid);
        Uri.Builder builderBuildUpon = Uri.parse("//poi/detail").buildUpon();
        builderBuildUpon.appendQueryParameter("track_enter_detail", ProfileManager.VERSION);
        if (true ^ linkedHashMap.isEmpty()) {
            JSONObject jSONObject = new JSONObject();
            try {
                for (Map.Entry entry : linkedHashMap.entrySet()) {
                    if (entry.getValue() != null) {
                        jSONObject.put((String) entry.getKey(), entry.getValue());
                    }
                }
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.de.bot.bot11", "map1jstr2", "org/json/JSONException", ProfileManager.VERSION);
            }
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        } else {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = "{}";
        }
        builderBuildUpon.appendQueryParameter("track_enter_detail_extra_param", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        String string = builderBuildUpon.build().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BottomPoiWidget(Context context, FeedParam params) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
        this.a = params;
        this.b = new LinkedHashMap();
        this.h = "";
        LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d28a4, this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this, new ACListenerS40S0100000_2(this, 3370));
        ConstraintLayout constraintLayout = (ConstraintLayout) LIZ(R.id.tst);
        this.f11694m = constraintLayout;
        this.n = (FrameLayout) LIZ(R.id.i4q);
        this.o = (RemoteImageView) LIZ(R.id.ncg);
        this.p = (ConstraintLayout) LIZ(R.id.dri);
        this.q = (DmtTextView) LIZ(R.id.xz9);
        this.r = (DmtTextView) LIZ(R.id._227_res_0x7f0abca3);
        this.s = (DmtTextView) LIZ(R.id._229_res_0x7f0abca5);
        this.f11695t = (DmtTextView) LIZ(R.id._2yg_res_0x7f0abbe5);
        this.u = LIZ(R.id.f9n);
        this.v = (DmtTextView) LIZ(R.id._2x4_res_0x7f0abbd5);
        this.w = (FlexboxLayout) LIZ(R.id.i4w);
        this.x = (DmtTextView) LIZ(R.id._2yw_res_0x7f0abbf5);
        this.y = (LinearLayout) LIZ(R.id.po4);
        this.z = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LIZ(R.id.po4), R.id._2x3_res_0x7f0abbd4);
        this.A = (PoiFeedBottomCollectView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LIZ(R.id.po4), R.id.ts6);
        int i = C14HE.LJIIL;
        C920003bv.LIZ.getClass();
        constraintLayout.setMinHeight(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, C14HE.LJIIJ(context), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
    }

    /* JADX WARN: Code restructure failed: missing block: B:119:0x0171, code lost:
    
        if (r9.f11694m.getVisibility() == 0) goto L95;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x011d, code lost:
    
        if (r1.lightEquals(r0) == true) goto L95;
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x011f, code lost:
    
        r9.e = r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x0121, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJ(final com.ss.android.ugc.aweme.poi.model.PoiStruct r10, final com.ss.android.ugc.aweme.poi.model.PoiBizStruct r11, final kotlin.jvm.functions.Function1<? super com.ss.android.ugc.aweme.poi.model.PoiStruct, X.C20739615yx> r12, boolean r13) {
        /*
            Method dump skipped, instructions count: 628
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.poi.detail.bottom.BottomPoiWidget.LJ(com.ss.android.ugc.aweme.poi.model.PoiStruct, com.ss.android.ugc.aweme.poi.model.PoiBizStruct, kotlin.jvm.functions.Function1, boolean):void");
    }
}
