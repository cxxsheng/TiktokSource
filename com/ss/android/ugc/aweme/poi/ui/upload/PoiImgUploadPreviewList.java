package com.ss.android.ugc.aweme.poi.ui.upload;

import X.C0XNL;
import X.C207613165w;
import X.C2250008kx;
import Y.ACListenerS4S0300000_2;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.SimpleItemAnimator;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.commerce.base.string.StringUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.poi.model.PoiBundle;
import defpackage.v2;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class PoiImgUploadPreviewList extends LinearLayout {
    public Map<Integer, View> a;
    public final String b;
    public final View c;
    public final DmtTextView d;
    public String e;
    public final PoiUploadImgPreviewAdapter f;

    public final List<String> getFinalPhotos() {
        return this.f.c;
    }

    public final void setEnterMethod(String str) {
        this.e = str;
    }

    public final View LIZ(int i) {
        if (this.a == null) {
            this.a = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.a.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, i);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                this.a.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.ui.up.PoiImgUploadPreviewList", "com_ss_android_ugc_aweme_poi_ui_upload_PoiImgUploadPreviewList_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZIZ(String str) {
        PoiBundle poiBundle = this.f.a;
        if (poiBundle != null) {
            String str2 = poiBundle.fromAlbum;
            if (str2 == null) {
                str2 = "poi_page";
            }
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", str2);
            eventMapBuilderNewBuilder.appendParam("poi_id", poiBundle.poiId);
            eventMapBuilderNewBuilder.appendParam("poi_backend_type", poiBundle.backendType);
            eventMapBuilderNewBuilder.appendParam("poi_device_samecity", poiBundle.poiDeviceSameCity);
            eventMapBuilderNewBuilder.appendParam("poi_enter_id", poiBundle.enterId);
            eventMapBuilderNewBuilder.appendParam("poi_pic_status", poiBundle.poiPicStatus);
            eventMapBuilderNewBuilder.appendParam("option", str);
            if (Intrinsics.areEqual("poi_page", str2) && StringUtilKt.isNotNullOrEmpty(this.e)) {
                eventMapBuilderNewBuilder.appendParamIfNotNull("enter_method", this.e);
            }
            C207613165w.LIZLLL(poiBundle, "click_upload_image_popover", eventMapBuilderNewBuilder);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PoiImgUploadPreviewList(Context context, AttributeSet attributeSet) {
        SimpleItemAnimator simpleItemAnimator;
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new LinkedHashMap();
        this.b = "PoiImgUploadPreviewList";
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d2911, this);
        this.c = viewInflate;
        RecyclerView recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.t3o);
        ConstraintLayout uploadBtn = (ConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.t2__res_0x7f0a83ac);
        DmtTextView dmtTextView = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(uploadBtn, R.id.t2__res_0x7f0a83ae);
        this.d = dmtTextView;
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(uploadBtn, R.id.t3a);
        PoiUploadImgPreviewAdapter poiUploadImgPreviewAdapter = new PoiUploadImgPreviewAdapter();
        poiUploadImgPreviewAdapter.d = new ALambdaS888S0100000_4(this, 642);
        this.f = poiUploadImgPreviewAdapter;
        setOrientation(1);
        RecyclerView.ItemAnimator itemAnimator = recyclerView.getItemAnimator();
        if ((itemAnimator instanceof SimpleItemAnimator) && (simpleItemAnimator = (SimpleItemAnimator) itemAnimator) != null) {
            simpleItemAnimator.setSupportsChangeAnimations(false);
        }
        recyclerView.addItemDecoration(new C2250008kx((int) UIUtils.dip2Px(context, 16.0f), (int) UIUtils.dip2Px(context, 8.0f)));
        recyclerView.setAdapter(poiUploadImgPreviewAdapter);
        Intrinsics.checkNotNullExpressionValue(uploadBtn, "uploadBtn");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(uploadBtn, new ACListenerS4S0300000_2(uploadBtn, context, this, 141));
        dmtTextView.setText("0");
        textView.setText(String.valueOf(poiUploadImgPreviewAdapter.f));
    }
}
