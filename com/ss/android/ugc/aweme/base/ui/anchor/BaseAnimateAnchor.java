package com.ss.android.ugc.aweme.base.ui.anchor;

import Y.ACallableS411S0100000_24;
import Y.AUListenerS209S0100000_24;
import android.animation.ValueAnimator;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.view.ContextThemeWrapper;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.anchor.BaseAnimateAnchor;
import com.ss.android.ugc.aweme.common.MobClickHelper;
import com.ss.android.ugc.aweme.feed.model.AnchorInfo;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import org.json.JSONObject;

/* loaded from: classes18.dex */
public abstract class BaseAnimateAnchor extends BaseFeedsAnchor {
    public String A;
    public int B;
    public JSONObject C;
    public final Map<Integer, String> D;
    public JSONObject E;
    public final boolean x;
    public DmtTextView y;
    public int z;

    public int LJJIFFI() {
        return 0;
    }

    public abstract void LJJIII();

    public boolean LJJIIJ() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.base.ui.anchor.BaseFeedsAnchor, X.InterfaceC21598119Xs
    public void LJ() {
        super.LJ();
        DmtTextView dmtTextView = this.y;
        if (dmtTextView != null) {
            dmtTextView.setVisibility(8);
        }
        this.f.setVisibility(0);
        this.f.setAlpha(1.0f);
        if (this.B != 0) {
            this.b.getLayoutParams().width = this.B;
        }
    }

    public final void LJJII() {
        int iIndexOfChild = this.b.indexOfChild(this.f);
        if (iIndexOfChild >= 0) {
            DmtTextView dmtTextView = new DmtTextView(new ContextThemeWrapper(this.a.getContext(), R.style.__res_0x7f120602));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(dmtTextView, this.f.getLayoutParams());
            dmtTextView.setEllipsize(this.f.getEllipsize());
            dmtTextView.setMaxLines(1);
            dmtTextView.setText(this.A);
            dmtTextView.setTextColor(this.f.getTextColors());
            dmtTextView.setTypeface(Typeface.DEFAULT_BOLD);
            dmtTextView.setVisibility(8);
            this.y = dmtTextView;
            this.b.addView(dmtTextView, iIndexOfChild + 1);
        }
    }

    @Override // com.ss.android.ugc.aweme.base.ui.anchor.BaseFeedsAnchor, X.InterfaceC21598119Xs
    public void LIZLLL() {
        Video video;
        Video video2;
        super.LIZLLL();
        if (this.z != 0 && this.A.length() > 0) {
            if (!LJJIIJ()) {
                return;
            }
            LJJII();
            Aweme aweme = this.l;
            if (aweme != null && (video2 = aweme.getVideo()) != null) {
                int duration = video2.getDuration();
                if (this.x || duration >= this.z * 1000) {
                    registerTask(duration, new Runnable() { // from class: X.0ctb
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            final BaseAnimateAnchor baseAnimateAnchor = this.a;
                            DmtTextView dmtTextView = baseAnimateAnchor.y;
                            if (dmtTextView != null) {
                                baseAnimateAnchor.B = baseAnimateAnchor.b.getWidth();
                                dmtTextView.setVisibility(0);
                                dmtTextView.setAlpha(0.0f);
                                ViewPropertyAnimator viewPropertyAnimatorAlpha = dmtTextView.animate().alpha(1.0f);
                                viewPropertyAnimatorAlpha.setDuration(300L);
                                viewPropertyAnimatorAlpha.setStartDelay(150L);
                                dmtTextView.measure(0, 0);
                                int width = (baseAnimateAnchor.B - baseAnimateAnchor.f.getWidth()) + dmtTextView.getMeasuredWidth();
                                Integer numValueOf = Integer.valueOf(baseAnimateAnchor.LJJIFFI());
                                if (numValueOf.intValue() > 0) {
                                    width = Math.min(width, numValueOf.intValue());
                                }
                                ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(baseAnimateAnchor.B, width);
                                valueAnimatorOfInt.setDuration(300L);
                                valueAnimatorOfInt.addUpdateListener(new AUListenerS209S0100000_24(baseAnimateAnchor, 8));
                                valueAnimatorOfInt.start();
                                ViewPropertyAnimator viewPropertyAnimatorAlpha2 = baseAnimateAnchor.f.animate().alpha(0.0f);
                                viewPropertyAnimatorAlpha2.setDuration(200L);
                                viewPropertyAnimatorAlpha2.withEndAction(new Runnable() { // from class: X.0ctc
                                    public CallbackRunnable _d_p;

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        baseAnimateAnchor.f.setVisibility(8);
                                    }
                                });
                            }
                            BaseAnimateAnchor baseAnimateAnchor2 = this.a;
                            baseAnimateAnchor2.getClass();
                            Task.call(new ACallableS411S0100000_24(baseAnimateAnchor2, 1), MobClickHelper.getExecutorService());
                        }
                    }, Integer.valueOf(this.z * 1000), Boolean.FALSE);
                    return;
                }
                return;
            }
            return;
        }
        if (this.C.length() != 0) {
            LJJII();
            Iterator<String> itKeys = this.C.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                String strOptString = this.C.optString(next);
                Intrinsics.checkNotNull(next);
                Integer intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(next);
                if (intOrNull != null) {
                    Intrinsics.checkNotNull(strOptString);
                    if (strOptString.length() > 0) {
                        ((HashMap) this.D).put(intOrNull, strOptString);
                    }
                }
            }
            Aweme aweme2 = this.l;
            if (aweme2 != null && (video = aweme2.getVideo()) != null) {
                int duration2 = video.getDuration();
                for (final Map.Entry entry : ((HashMap) this.D).entrySet()) {
                    if (((Number) entry.getKey()).intValue() == -1) {
                        registerTask(duration2, new Runnable() { // from class: X.0ctd
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                this.a.LJJI(entry.getValue());
                            }
                        }, Integer.valueOf(duration2), Boolean.FALSE);
                    } else if (duration2 >= ((Number) entry.getKey()).intValue() * 1000) {
                        registerTask(duration2, new Runnable() { // from class: X.0cte
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                this.a.LJJI(entry.getValue());
                            }
                        }, Integer.valueOf(((Number) entry.getKey()).intValue() * 1000), Boolean.FALSE);
                    }
                }
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseAnimateAnchor(ViewGroup parent) {
        super(parent);
        Intrinsics.checkNotNullParameter(parent, "parent");
        this.x = false;
        this.A = "";
        this.C = new JSONObject();
        this.D = new HashMap();
        this.E = new JSONObject();
    }

    public final void LJJI(String str) {
        int width;
        int measuredWidth;
        DmtTextView dmtTextView = this.y;
        if (dmtTextView != null) {
            int measuredWidth2 = dmtTextView.getMeasuredWidth();
            if (this.B == 0) {
                this.B = this.b.getWidth();
            }
            int width2 = this.b.getWidth();
            dmtTextView.setVisibility(0);
            dmtTextView.setAlpha(0.0f);
            dmtTextView.setText(str);
            ViewPropertyAnimator viewPropertyAnimatorAlpha = dmtTextView.animate().alpha(1.0f);
            viewPropertyAnimatorAlpha.setDuration(300L);
            viewPropertyAnimatorAlpha.setStartDelay(150L);
            dmtTextView.measure(0, 0);
            if (this.f.getVisibility() == 8) {
                width = width2 - measuredWidth2;
                measuredWidth = dmtTextView.getMeasuredWidth();
            } else {
                ViewPropertyAnimator viewPropertyAnimatorAlpha2 = this.f.animate().alpha(0.0f);
                viewPropertyAnimatorAlpha2.setDuration(200L);
                viewPropertyAnimatorAlpha2.withEndAction(new Runnable() { // from class: X.0ctf
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.f.setVisibility(8);
                    }
                });
                width = width2 - this.f.getWidth();
                measuredWidth = dmtTextView.getMeasuredWidth();
            }
            ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(width2, width + measuredWidth);
            valueAnimatorOfInt.setDuration(300L);
            valueAnimatorOfInt.addUpdateListener(new AUListenerS209S0100000_24(this, 7));
            valueAnimatorOfInt.start();
        }
    }

    @Override // com.ss.android.ugc.aweme.base.ui.anchor.BaseFeedsAnchor, X.InterfaceC21598119Xs
    public void LJIILLIIL(JSONObject jSONObject, Aweme aweme) {
        String extra;
        String str = "0";
        super.LJIILLIIL(jSONObject, aweme);
        if (aweme != null) {
            try {
                AnchorInfo anchorInfo = aweme.getAnchorInfo();
                if (anchorInfo != null && (extra = anchorInfo.getExtra()) != null) {
                    JSONObject jSONObject2 = new JSONObject(extra);
                    this.E = jSONObject2;
                    String strOptString = jSONObject2.optString("title_change_time", "0");
                    if (!TextUtils.isEmpty(strOptString)) {
                        str = strOptString;
                    }
                    Intrinsics.checkNotNull(str);
                    this.z = Integer.parseInt(str);
                    String strOptString2 = this.E.optString("animation_title");
                    Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
                    this.A = strOptString2;
                    JSONObject jSONObject3 = JSONObjectProtectorUtils.getJSONObject(new JSONObject(this.E.optString("extra_info", "{}")), "anchor_roll_text");
                    Intrinsics.checkNotNullExpressionValue(jSONObject3, "getJSONObject(...)");
                    this.C = jSONObject3;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ba.ui.an.bas123", "bi", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
    }
}
