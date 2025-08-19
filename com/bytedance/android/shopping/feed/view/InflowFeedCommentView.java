package com.bytedance.android.shopping.feed.view;

import X.C0DE8;
import X.C0DE9;
import X.C0XNL;
import X.C333640Cvn;
import X.InterfaceC339800DDr;
import Y.ACListenerS44S0100000_7;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.ui.base.widget.viewflipper.ECViewFlipper;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class InflowFeedCommentView extends FrameLayout implements InterfaceC339800DDr {
    public TextView a;
    public ECViewFlipper b;
    public final C0DE9 c;
    public C0DE8 d;
    public Integer e;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public InflowFeedCommentView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // X.InterfaceC339800DDr
    public final void onRecycled() {
    }

    public final Integer getStyle() {
        return this.e;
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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.f.v.InflowFeedCommentView", "com_bytedance_android_shopping_feed_view_InflowFeedCommentView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setStyle(Integer num) {
        if (!Intrinsics.areEqual(this.e, num)) {
            this.e = num;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this);
            int i = R.layout.__res_0x7f0d0de0;
            if (num != null && num.intValue() != 0 && num.intValue() == 1) {
                i = R.layout.__res_0x7f0d0ddf;
            }
            LayoutInflater.from(getContext()).inflate(i, this);
            this.a = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.lss);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.lst);
            ECViewFlipper eCViewFlipper = (ECViewFlipper) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.lsr);
            this.b = eCViewFlipper;
            if (eCViewFlipper != null) {
                eCViewFlipper.setViewFlipperAdapter(this.c);
            }
        }
    }

    private final void setCommentCount(long j) {
        boolean z;
        String strRelease;
        if (1 <= j && j < 100) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(j);
            sb.append((char) 26465);
            strRelease = StringBuilderCache.release(sb);
        } else {
            if (100 <= j && j < 1000) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                StringBuilder sb2 = StringBuilderCache.get();
                long j2 = 100;
                sb2.append((j / j2) * j2);
                sb2.append('+');
                strRelease = StringBuilderCache.release(sb2);
            } else if (1000 <= j && j < ImSdkSlowDbOpCostLimitSettings.DEFAULT) {
                StringBuilder sb3 = StringBuilderCache.get();
                long j3 = 1000;
                sb3.append((j / j3) * j3);
                sb3.append('+');
                strRelease = StringBuilderCache.release(sb3);
            } else if (j >= ImSdkSlowDbOpCostLimitSettings.DEFAULT) {
                strRelease = String.format("%.1f万+", Arrays.copyOf(new Object[]{Double.valueOf(j / 10000.0d)}, 1));
                Intrinsics.checkNotNullExpressionValue(strRelease, "format(...)");
            } else {
                strRelease = "";
            }
        }
        Integer num = this.e;
        if (num != null && num.intValue() == 0) {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append(C333640Cvn.LIZJ(R.string.__res_0x7f118286));
            sb4.append(strRelease);
            strRelease = StringBuilderCache.release(sb4);
        }
        TextView textView = this.a;
        if (textView != null) {
            textView.setText(strRelease);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x0081  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(X.C0DE8 r10) {
        /*
            r9 = this;
            java.lang.String r0 = "anchorInflowFeedItem"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            r9.d = r10
            com.bytedance.android.shopping.feed.viewmodel.ProductFeedViewModel r0 = r10.LJIJ
            r5 = 0
            if (r0 == 0) goto L9b
            com.bytedance.android.shopping.anchorv3.repository.dto.InnerFlowPageStyleDTO r0 = r0.z
            if (r0 == 0) goto L9b
            com.bytedance.android.shopping.anchorv3.repository.dto.PageStyle r0 = r0.getPageStyle()
            if (r0 == 0) goto L9b
            java.lang.Integer r0 = r0.getCommentStyle()
        L1a:
            r3 = 1
            r2 = 0
            if (r0 == 0) goto L93
            int r1 = r0.intValue()
            r0 = 2
            if (r1 != r0) goto L93
            java.lang.Integer r0 = java.lang.Integer.valueOf(r3)
            r9.setStyle(r0)
        L2c:
            com.bytedance.android.ui.base.widget.viewflipper.ECViewFlipper r0 = r9.b
            if (r0 == 0) goto L33
            r0.scrollToPosition(r2)
        L33:
            com.bytedance.android.ec.model.inflowfeed.Promotion r0 = r10.LJFF()
            if (r0 == 0) goto L8f
            com.bytedance.android.ec.model.response.anchorv3.PromotionProductStruct r0 = r0.getPromotionInfo()
            if (r0 == 0) goto L8f
            com.bytedance.android.ec.model.response.anchorv3.PromotionProductCommentsStruct r8 = r0.getCommentInfo()
            if (r8 == 0) goto L90
            java.util.List r0 = r8.getStats()
            if (r0 == 0) goto L90
            java.util.Iterator r7 = r0.iterator()
        L4f:
            boolean r0 = r7.hasNext()
            if (r0 == 0) goto L8d
            java.lang.Object r6 = r7.next()
            r0 = r6
            com.bytedance.android.ec.model.response.anchorv3.PromotionProductCommentStatStruct r0 = (com.bytedance.android.ec.model.response.anchorv3.PromotionProductCommentStatStruct) r0
            java.lang.Long r0 = r0.getId()
            if (r0 == 0) goto L4f
            long r3 = r0.longValue()
            r1 = 3
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 != 0) goto L4f
        L6c:
            com.bytedance.android.ec.model.response.anchorv3.PromotionProductCommentStatStruct r6 = (com.bytedance.android.ec.model.response.anchorv3.PromotionProductCommentStatStruct) r6
            if (r6 == 0) goto L90
            java.lang.Long r0 = r6.getCount()
            if (r0 == 0) goto L90
            long r0 = r0.longValue()
        L7a:
            r9.setCommentCount(r0)
            X.0DE9 r0 = r9.c
            if (r8 == 0) goto L85
            java.util.List r5 = r8.getComments()
        L85:
            r0.a = r5
            X.0DE9 r0 = r9.c
            r0.notifyDataSetChanged()
            return
        L8d:
            r6 = r5
            goto L6c
        L8f:
            r8 = r5
        L90:
            r0 = 0
            goto L7a
        L93:
            java.lang.Integer r0 = java.lang.Integer.valueOf(r2)
            r9.setStyle(r0)
            goto L2c
        L9b:
            r0 = r5
            goto L1a
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.feed.view.InflowFeedCommentView.LIZ(X.0DE8):void");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public InflowFeedCommentView(Context context, AttributeSet attributeSet, int i) {
        attributeSet = (i & 2) != 0 ? null : attributeSet;
        Intrinsics.checkNotNullParameter(context, "context");
        super(context, attributeSet, 0);
        this.c = new C0DE9(this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this, new ACListenerS44S0100000_7(this, 32));
    }
}
