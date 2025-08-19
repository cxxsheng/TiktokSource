package com.minigame.merge.miniapp.cloudminigame.view;

import X.C0JF9;
import X.C0XNL;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;
import kotlin.jvm.internal.ALambdaS895S0100000_11;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class CloudNetworkLatencyView extends LinearLayout {
    public ImageView a;
    public TextView b;
    public final Lazy c;
    public final Lazy d;

    private final int getGreenColor() {
        return ((Number) this.d.getValue()).intValue();
    }

    private final int getRedColor() {
        return ((Number) this.c.getValue()).intValue();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        ((ArrayList) C0JF9.LIZ).remove(new AnonymousClass1(this));
        C0JF9.LIZIZ = null;
        super.onDetachedFromWindow();
    }

    public final void LIZ(BdpAppContext appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.a = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.dzt);
        this.b = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.dzu);
        if (!C0JF9.LIZ(appContext)) {
            setVisibility(8);
        }
        ((ArrayList) C0JF9.LIZ).add(new CloudNetworkLatencyView$initView$1(this));
        C0JF9.LIZIZ = new ALambdaS895S0100000_11(this, 66);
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
                CatcherTrace.reportThrowable(e, "c.mi.me.m.cloudminigame.v.CloudNetworkLatencyView", "com_minigame_merge_miniapp_cloudminigame_view_CloudNetworkLatencyView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* renamed from: com.minigame.merge.miniapp.cloudminigame.view.CloudNetworkLatencyView$onDetachedFromWindow$1, reason: invalid class name */
    public /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function2<Integer, Boolean, Unit> {
        public AnonymousClass1(Object obj) {
            super(2, obj, CloudNetworkLatencyView.class, "setNetworkLatency", "setNetworkLatency(IZ)V", 0);
        }

        public final void invoke(int i, boolean z) {
            ((CloudNetworkLatencyView) this.receiver).LIZIZ(i, z);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Integer num, Boolean bool) {
            invoke(num.intValue(), bool.booleanValue());
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CloudNetworkLatencyView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.c = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(323));
        this.d = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(322));
    }

    public final void LIZIZ(int i, boolean z) {
        if (this.a != null && this.b != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(i);
            sb.append("ms");
            String strRelease = StringBuilderCache.release(sb);
            TextView textView = this.b;
            if (textView != null) {
                textView.setText(strRelease);
            }
            if (z) {
                TextView textView2 = this.b;
                if (textView2 != null) {
                    textView2.setTextColor(getRedColor());
                }
                ImageView imageView = this.a;
                if (imageView != null) {
                    imageView.setImageResource(R.drawable.__res_0x7f0845bc);
                    return;
                }
                return;
            }
            TextView textView3 = this.b;
            if (textView3 != null) {
                textView3.setTextColor(getGreenColor());
            }
            ImageView imageView2 = this.a;
            if (imageView2 == null) {
                return;
            }
            imageView2.setImageResource(R.drawable.__res_0x7f0845bb);
            return;
        }
        BdpLogger.e("CloudNetworkLatencyView", "set networkLatency error, view is null");
    }
}
