package com.ss.android.ugc.aweme.feed.detail_page_panel.pause.view;

import X.C0XNL;
import X.C857410XdY;
import X.C857420XdZ;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.detail_page_panel.config.DppPauseBottomWordExp;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.widget.CenterImageSpan;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.PauseModalInfo;
import com.xiaomi.mipush.sdk.Constants;
import defpackage.v2;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS294S0300000_20;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.text.StringsKt__StringsKt;
import t.TimonTransmit;

/* loaded from: classes14.dex */
public final class DPPPauseModeWordsLayout extends FrameLayout {
    public final RecyclerView a;
    public final C857410XdY b;

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        boolean zDispatchTouchEvent = super.dispatchTouchEvent(ev);
        if (!DppPauseBottomWordExp.LIZIZ() || (!this.a.canScrollHorizontally(-1) && !this.a.canScrollHorizontally(1))) {
            return zDispatchTouchEvent;
        }
        int actionMasked = ev.getActionMasked();
        if (actionMasked != 0) {
            if (actionMasked != 1 && actionMasked != 3) {
                return zDispatchTouchEvent;
            }
            requestDisallowInterceptTouchEvent(false);
            return zDispatchTouchEvent;
        }
        requestDisallowInterceptTouchEvent(true);
        return zDispatchTouchEvent;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.det4.pau1.v.DPPPauseModeWordsLayout", "com_ss_android_ugc_aweme_feed_detail_page_panel_pause_view_DPPPauseModeWordsLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZ(VideoItemParams params) {
        List<String> list;
        C857420XdZ c857420XdZ;
        PauseModalInfo pauseModalInfo;
        Intrinsics.checkNotNullParameter(params, "params");
        Aweme aweme = params.getAweme();
        if (aweme != null && (pauseModalInfo = aweme.pauseModalInfo) != null) {
            list = pauseModalInfo.relatedKeyPhrases;
        } else {
            list = null;
        }
        ArrayList arrayList = new ArrayList();
        int iLIZLLL = DppPauseBottomWordExp.LIZLLL();
        if (iLIZLLL != 0) {
            int i = 0;
            if (iLIZLLL != 1) {
                if (iLIZLLL == 2) {
                    if (list != null && !list.isEmpty()) {
                        if (list.size() == 1) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("看更多：");
                            sb.append(CollectionsKt___CollectionsKt.first((List) list));
                            arrayList.add(new C857420XdZ(StringBuilderCache.release(sb), CollectionsKt___CollectionsKt.first((List) list).toString()));
                        } else {
                            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                            for (CharSequence charSequence : list) {
                                arrayList2.add(new C857420XdZ(charSequence, charSequence.toString()));
                            }
                            arrayList.addAll(arrayList2);
                        }
                    } else {
                        arrayList.add(new C857420XdZ("看更多相关推荐", null));
                    }
                }
            } else {
                Drawable drawable = ContextCompat.getDrawable(getContext(), R.drawable.__res_0x7f0813bc);
                if (list != null && !list.isEmpty() && drawable != null) {
                    drawable.setBounds(0, 0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 13, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 10, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("看更多：");
                    StringBuilder sb2 = new StringBuilder();
                    for (Object obj : list) {
                        int i2 = i + 1;
                        if (i < 0) {
                            CollectionsKt__CollectionsKt.throwIndexOverflow();
                        }
                        CharSequence charSequence2 = (CharSequence) obj;
                        spannableStringBuilder.append(charSequence2);
                        sb2.append(charSequence2);
                        if (i < list.size() - 1) {
                            sb2.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                            spannableStringBuilder.append('|');
                            spannableStringBuilder.setSpan(new CenterImageSpan(drawable), StringsKt__StringsKt.getLastIndex(spannableStringBuilder), spannableStringBuilder.length(), 17);
                        }
                        i = i2;
                    }
                    c857420XdZ = new C857420XdZ(spannableStringBuilder, sb2.toString());
                } else {
                    c857420XdZ = new C857420XdZ("看更多相关推荐", null);
                }
                arrayList.add(c857420XdZ);
            }
        } else {
            arrayList.add(new C857420XdZ("看更多相关推荐", null));
        }
        final ALambdaS294S0300000_20 aLambdaS294S0300000_20 = new ALambdaS294S0300000_20(this, (DPPPauseModeWordsLayout) arrayList, (ArrayList<C857420XdZ>) params, (VideoItemParams) 13);
        if (this.a.getWidth() > 0) {
            aLambdaS294S0300000_20.invoke();
        } else {
            TimonTransmit.android_view_View_post(this.a, new Runnable() { // from class: X.0Jbu
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    aLambdaS294S0300000_20.invoke();
                }
            });
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DPPPauseModeWordsLayout(final Context context, String btnType, boolean z, int i) {
        super(context, null, 0);
        z = (i & 4) != 0 ? false : z;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(btnType, "btnType");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(View.inflate(context, R.layout.__res_0x7f0d085d, this), R.id.gg_);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        RecyclerView recyclerView = (RecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.a = recyclerView;
        recyclerView.setLayoutManager(new LinearLayoutManager(context) { // from class: com.ss.android.ugc.aweme.feed.detail_page_panel.pause.view.DPPPauseModeWordsLayout$2$1
            @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
            public final boolean canScrollHorizontally() {
                return DppPauseBottomWordExp.LIZIZ();
            }
        });
        C857410XdY c857410XdY = new C857410XdY(btnType, recyclerView, z);
        this.b = c857410XdY;
        recyclerView.setAdapter(c857410XdY);
        recyclerView.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: X.0XdW
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
                C857410XdY c857410XdY2 = this.a.b;
                c857410XdY2.g = true;
                c857410XdY2.notifyDataSetChanged();
            }
        });
    }
}
