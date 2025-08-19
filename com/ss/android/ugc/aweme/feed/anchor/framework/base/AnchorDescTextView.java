package com.ss.android.ugc.aweme.feed.anchor.framework.base;

import X.C0XNL;
import X.InterfaceC807190Vek;
import android.content.Context;
import android.text.Layout;
import android.util.AttributeSet;
import android.view.MotionEvent;
import bolts.Task;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.common.MobClickHelper;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.anchor.framework.base.AnchorDescTextView;
import com.ss.android.ugc.aweme.feed.anchor.framework.exp.FeedAnchorFrameworkDescOpt;
import com.ss.android.ugc.aweme.feed.anchor.framework.exp.FeedAnchorFrameworkDescOptV2;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import java.util.concurrent.Callable;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes13.dex */
public final class AnchorDescTextView extends DuxTextView {
    public InterfaceC807190Vek i;
    public boolean j;
    public boolean k;

    public AnchorDescTextView() {
        throw null;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AnchorDescTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final boolean getHasEllipsisListener() {
        return this.j;
    }

    public final void LJIJJLI() {
        Layout layout;
        Layout layout2;
        Lazy lazy = FeedAnchorFrameworkDescOpt.LIZ;
        if (((Boolean) FeedAnchorFrameworkDescOpt.LIZ.getValue()).booleanValue() && !this.k && (layout = getLayout()) != null) {
            final int ellipsisStart = layout.getEllipsisStart(0);
            if (ellipsisStart != -1 && ellipsisStart != 0) {
                TimonTransmit.android_view_View_post(this, new Runnable() { // from class: X.0Vei
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        CharSequence text = this.a.getText();
                        if (text != null && ellipsisStart < text.length()) {
                            InterfaceC807190Vek interfaceC807190Vek = this.a.i;
                            if (interfaceC807190Vek != null) {
                                interfaceC807190Vek.start();
                                this.a.setHasEllipsisListener(true);
                                return;
                            }
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append((Object) text.subSequence(0, ellipsisStart));
                            sb.append("...");
                            final String beforeStr = StringBuilderCache.release(sb);
                            this.a.setText(beforeStr);
                            this.a.requestLayout();
                            Lazy lazy2 = FeedAnchorFrameworkDescOptV2.LIZIZ;
                            if (((FeedAnchorFrameworkDescOptV2.Config) lazy2.getValue()).getEnable() && !Intrinsics.areEqual(this.a.getText(), beforeStr)) {
                                if (((FeedAnchorFrameworkDescOptV2.Config) lazy2.getValue()).getEnable() && ((FeedAnchorFrameworkDescOptV2.Config) lazy2.getValue()).getLog()) {
                                    final String afterStr = this.a.getText().toString();
                                    Intrinsics.checkNotNullParameter(beforeStr, "beforeStr");
                                    Intrinsics.checkNotNullParameter(afterStr, "afterStr");
                                    Task.call(new Callable() { // from class: X.0aPu
                                        @Override // java.util.concurrent.Callable
                                        public final Object call() {
                                            C1007470cDO c1007470cDO = new C1007470cDO();
                                            String str = beforeStr;
                                            String str2 = afterStr;
                                            c1007470cDO.LIZLLL("anchor_desc_before", str);
                                            c1007470cDO.LIZLLL("anchor_desc_after", str2);
                                            TrackerAttributionWrapper.mobClickHelperOnEventV3("anchor_desc_diff", c1007470cDO.LIZ, "com.ss.android.ugc.aweme.feed.anchor.framework.util.AnchorFrameworkMobUtil", "com.ss.android.ugc.aweme.feed.anchor.framework.util.AnchorFrameworkMobUtil$mobAnchorDescDiff$1", "call", "()Ljava/lang/Void;", "0");
                                            return null;
                                        }
                                    }, MobClickHelper.getExecutorService());
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append("before=");
                                    sb2.append(beforeStr);
                                    sb2.append(" after=");
                                    sb2.append((Object) this.a.getText());
                                    C21641219fz.LIZIZ("AnchorDescTextView diff", StringBuilderCache.release(sb2));
                                }
                                if (((FeedAnchorFrameworkDescOptV2.Config) lazy2.getValue()).getEnable() && ((FeedAnchorFrameworkDescOptV2.Config) lazy2.getValue()).getFix()) {
                                    StringBuilder sb3 = StringBuilderCache.get();
                                    sb3.append((Object) text.subSequence(0, ellipsisStart - 1));
                                    sb3.append("...");
                                    this.a.setText(StringBuilderCache.release(sb3));
                                    this.a.requestLayout();
                                }
                            }
                            StringBuilder sb4 = StringBuilderCache.get();
                            sb4.append("reSizeDescWidth after text = ");
                            sb4.append((Object) this.a.getText());
                            sb4.append(" index = ");
                            sb4.append(ellipsisStart);
                            C21641219fz.LIZIZ("AnchorDescTextView", StringBuilderCache.release(sb4));
                        }
                    }
                });
                return;
            }
            final InterfaceC807190Vek interfaceC807190Vek = this.i;
            if (interfaceC807190Vek == null || getText() == null) {
                return;
            }
            CharSequence text = getText();
            Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
            if (text.length() <= 0 || (layout2 = getLayout()) == null || layout2.getEllipsisCount(0) != getText().length()) {
                return;
            }
            TimonTransmit.android_view_View_post(this, new Runnable(ellipsisStart, this) { // from class: X.0Vej
                public CallbackRunnable _d_p;
                public final /* synthetic */ AnchorDescTextView b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.start();
                    this.b.setHasEllipsisListener(true);
                }
            });
        }
    }

    public final void setEllipsisListener(InterfaceC807190Vek interfaceC807190Vek) {
        this.i = interfaceC807190Vek;
    }

    public final void setHasEllipsisListener(boolean z) {
        this.j = z;
    }

    public final void setProhibited(boolean z) {
        this.k = z;
    }

    @Override // com.bytedance.dux.text.DuxTextView, androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.an.fra1.ba.AnchorDescTextView", "com_ss_android_ugc_aweme_feed_anchor_framework_base_AnchorDescTextView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AnchorDescTextView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        try {
            LJIJJLI();
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.an.fra1.ba.AnchorDescTextView", "olay", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }
}
