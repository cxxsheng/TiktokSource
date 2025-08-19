package com.ss.android.ugc.aweme.newdetail.component.feed.coi;

import X.C0XNL;
import X.C0Y1C;
import X.C2227308hI;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lighten.core.ImagePiplinePriority;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.ScaleType;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.poi.SimplePoiInfoStruct;
import com.ss.android.ugc.aweme.flowfeed.utils.p;
import com.ss.android.ugc.aweme.flowfeed.utils.q;
import com.ss.android.ugc.aweme.lancet.ImageStopLossLanect;
import com.ss.android.ugc.aweme.poi.coi.model.RelationPoiCommonItem;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class PoiCoiImageView extends SmartImageView {
    public String a;
    public Aweme b;
    public final String c;
    public final ColorDrawable d;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PoiCoiImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.facebook.drawee.view.DraweeView, android.widget.ImageView, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ImageStopLossLanect.clearImage(this);
    }

    public final void LJIIL() {
        p shareInfo = getShareInfo();
        if (shareInfo != null) {
            shareInfo.LJIIIIZZ("");
        }
    }

    private final p getShareInfo() {
        Aweme aweme = this.b;
        if (aweme != null) {
            p pVarLIZJ = q.a.LIZ.LIZJ(p.LIZ(this.c, aweme.getAid()));
            if (pVarLIZJ != null) {
                return pVarLIZJ;
            }
        }
        Aweme aweme2 = this.b;
        if (aweme2 == null) {
            return null;
        }
        String str = this.c;
        Intrinsics.checkNotNull(aweme2);
        String strLIZ = p.LIZ(str, aweme2.getAid());
        Aweme aweme3 = this.b;
        Intrinsics.checkNotNull(aweme3);
        p pVar = new p(aweme3, new C0Y1C(1), strLIZ);
        q.a.LIZ.LIZLLL(pVar, strLIZ);
        return pVar;
    }

    @Override // com.bytedance.lighten.loader.SmartImageView, com.facebook.drawee.view.SimpleDraweeView, com.facebook.drawee.view.GenericDraweeView, com.facebook.drawee.view.DraweeView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.new1.com3.f.coi2.PoiCoiImageView", "com_ss_android_ugc_aweme_newdetail_component_feed_coi_PoiCoiImageView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LJI(RelationPoiCommonItem relationPoiCommonItem, String callerId) {
        Intrinsics.checkNotNullParameter(callerId, "callerId");
        if (relationPoiCommonItem == null) {
            return;
        }
        this.b = relationPoiCommonItem.getAweme();
        this.a = callerId;
        SimplePoiInfoStruct poiInfo = relationPoiCommonItem.getPoiInfo();
        if (poiInfo != null) {
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(poiInfo.getCover()));
            ColorDrawable colorDrawable = this.d;
            lightenImageRequestBuilderLoad.LJIIZILJ = colorDrawable;
            lightenImageRequestBuilderLoad.LJIJJ = colorDrawable;
            lightenImageRequestBuilderLoad.with(getContext());
            lightenImageRequestBuilderLoad.callerId(this.a);
            lightenImageRequestBuilderLoad.into(this);
            lightenImageRequestBuilderLoad.LJJIIJZLJL = ImagePiplinePriority.HIGH;
            lightenImageRequestBuilderLoad.LJII = true;
            lightenImageRequestBuilderLoad.actualImageScaleType(ScaleType.CENTER_CROP);
            lightenImageRequestBuilderLoad.autoPlayAnimations(true);
            lightenImageRequestBuilderLoad.display();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PoiCoiImageView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.c = "poi_coi_page";
        this.d = new ColorDrawable(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context.getResources(), R.color.__res_0x7f060040));
    }

    public /* synthetic */ PoiCoiImageView(Context context, AttributeSet attributeSet, int i, int i2) {
        this(context, (i & 2) != 0 ? null : attributeSet, 0);
    }
}
