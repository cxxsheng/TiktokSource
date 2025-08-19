package com.ss.android.ugc.aweme.widget.livetag;

import X.C0XNL;
import X.C2227308hI;
import X.C841690WtI;
import android.content.Context;
import android.os.Build;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class SearchLiveTagView extends FrameLayout {
    public C841690WtI a;
    public View b;
    public TextView c;

    public final TextView getTagTitle() {
        return this.c;
    }

    public final void setTagTitle(TextView textView) {
        this.c = textView;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.w.livetag.SearchLiveTagView", "com_ss_android_ugc_aweme_widget_livetag_SearchLiveTagView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZ(C841690WtI c841690WtI) throws Throwable {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        TextView textView;
        final CharSequence contentDescription;
        CharSequence charSequence;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this);
        if (c841690WtI == null) {
            return;
        }
        C841690WtI c841690WtI2 = this.a;
        if (c841690WtI2 == null || c841690WtI2.LIZLLL != c841690WtI.LIZLLL || (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = this.b) == null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), c841690WtI.LJ, this, false);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        }
        addView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        this.a = c841690WtI;
        this.b = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null) {
            TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.zzq);
            this.c = textView2;
            C841690WtI c841690WtI3 = this.a;
            if (c841690WtI3 != null) {
                CharSequence charSequence2 = c841690WtI3.LIZJ;
                if (textView2 != null) {
                    textView2.setText(charSequence2);
                }
                TextView textView3 = this.c;
                if (textView3 != null) {
                    C841690WtI c841690WtI4 = this.a;
                    if (c841690WtI4 != null) {
                        charSequence = c841690WtI4.LIZ;
                    } else {
                        charSequence = null;
                    }
                    textView3.setContentDescription(charSequence);
                }
                View view = this.b;
                if (view != null) {
                    SmartImageView smartImageView = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.lk2);
                    if (smartImageView != null) {
                        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(c841690WtI.LIZIZ));
                        lightenImageRequestBuilderLoad.into(smartImageView);
                        lightenImageRequestBuilderLoad.display();
                    }
                    TextView textView4 = this.c;
                    if (textView4 != null && textView4.getText() != null && (textView = this.c) != null && (contentDescription = textView.getContentDescription()) != null) {
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.setAccessibilityDelegate(new View.AccessibilityDelegate() { // from class: X.0WtH
                            @Override // android.view.View.AccessibilityDelegate
                            public final void onInitializeAccessibilityNodeInfo(View host, AccessibilityNodeInfo info) {
                                Intrinsics.checkNotNullParameter(host, "host");
                                Intrinsics.checkNotNullParameter(info, "info");
                                host.setFocusable(true);
                                host.setFocusableInTouchMode(false);
                                super.onInitializeAccessibilityNodeInfo(host, info);
                                info.setClassName(TextView.class.getName());
                                if (Build.VERSION.SDK_INT >= 28) {
                                    info.setTooltipText(null);
                                }
                                info.setContentDescription(contentDescription);
                            }
                        });
                        return;
                    }
                    return;
                }
                "Required value was null.".toString();
                throw new IllegalStateException("Required value was null.");
            }
            "Required value was null.".toString();
            throw new IllegalStateException("Required value was null.");
        }
        "Required value was null.".toString();
        throw new IllegalStateException("Required value was null.");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchLiveTagView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
