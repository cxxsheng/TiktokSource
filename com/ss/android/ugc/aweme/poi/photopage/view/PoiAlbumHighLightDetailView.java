package com.ss.android.ugc.aweme.poi.photopage.view;

import X.C0XNL;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.ScaleType;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.poi.photopage.model.HighLightStruct;
import com.ss.android.ugc.aweme.poi.photopage.model.PhotoData;
import defpackage.v2;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class PoiAlbumHighLightDetailView extends ConstraintLayout {
    public final SmartImageView a;
    public final DuxTextView b;
    public final DuxTextView c;

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.pho28.v.PoiAlbumHighLightDetailView", "com_ss_android_ugc_aweme_poi_photopage_view_PoiAlbumHighLightDetailView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PoiAlbumHighLightDetailView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void D1(PhotoData data, boolean z) {
        String subtitleColor;
        String subtitle;
        String title;
        String titleColor;
        HighLightStruct highlight;
        String tag;
        Intrinsics.checkNotNullParameter(data, "data");
        if (z && (highlight = data.getHighlight()) != null && (tag = highlight.getTag()) != null && tag.length() > 0) {
            SmartImageView smartImageView = this.a;
            if (smartImageView != null) {
                smartImageView.setVisibility(0);
            }
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load((Object) data.getHighlight().getTag());
            lightenImageRequestBuilderLoad.actualImageScaleType(ScaleType.FIT_CENTER);
            lightenImageRequestBuilderLoad.with(getContext());
            lightenImageRequestBuilderLoad.into(this.a);
            lightenImageRequestBuilderLoad.display();
        }
        DuxTextView duxTextView = this.b;
        String str = "";
        if (duxTextView != null) {
            HighLightStruct highlight2 = data.getHighlight();
            if (highlight2 == null || (title = highlight2.getTitle()) == null) {
                title = "";
            }
            duxTextView.setText(title);
            try {
                HighLightStruct highlight3 = data.getHighlight();
                if (highlight3 == null || (titleColor = highlight3.getTitleColor()) == null) {
                    titleColor = "#FFFFFF";
                }
                duxTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(titleColor));
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.p.pho28.v.PoiAlbumHighLightDetailView", "sed", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
        DuxTextView duxTextView2 = this.c;
        if (duxTextView2 != null) {
            HighLightStruct highlight4 = data.getHighlight();
            if (highlight4 != null && (subtitle = highlight4.getSubtitle()) != null) {
                str = subtitle;
            }
            duxTextView2.setText(str);
            try {
                HighLightStruct highlight5 = data.getHighlight();
                if (highlight5 == null || (subtitleColor = highlight5.getSubtitleColor()) == null) {
                    subtitleColor = "#FFC17A";
                }
                duxTextView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(subtitleColor));
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.p.pho28.v.PoiAlbumHighLightDetailView", "sed", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th2));
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PoiAlbumHighLightDetailView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d286f, this);
        this.a = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.tsh);
        this.b = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.tsi);
        this.c = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.tsg);
    }
}
