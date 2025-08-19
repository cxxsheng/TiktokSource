package com.ss.android.ugc.aweme.hotspot;

import X.C0XNL;
import X.RunnableC1313780kBR;
import android.content.Context;
import android.content.res.TypedArray;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AnimationUtils;
import android.widget.FrameLayout;
import android.widget.TextSwitcher;
import android.widget.TextView;
import android.widget.ViewSwitcher;
import androidx.lifecycle.Lifecycle;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.model.HotSearchItem;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.hotspot.HotSpotTextSwitcher;
import com.ss.android.ugc.aweme.hotspot.ab.HotSpotSwitchAdaptOlderAB;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.large_font_mode_api.service.ILargeFontModeService;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;
import defpackage.v2;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes22.dex */
public final class HotSpotTextSwitcher extends TextSwitcher {
    public final ScheduledExecutorService a;
    public ScheduledFuture<?> b;
    public Lifecycle c;
    public boolean d;
    public HotSearchItem e;
    public int f;
    public List<? extends HotSearchItem> g;
    public List<? extends Aweme> h;
    public List<String> i;
    public int j;
    public boolean k;
    public int l;

    public final int getCount() {
        return this.l;
    }

    public final HotSearchItem getCurrentItem() {
        return this.e;
    }

    public final int getIndex() {
        return this.f;
    }

    public final Lifecycle getLifecycle() {
        return this.c;
    }

    public final List<Aweme> getMAwemeList() {
        return this.h;
    }

    public final int getMCursor() {
        return this.j;
    }

    public final List<String> getMDetailTextList() {
        return this.i;
    }

    public final List<HotSearchItem> getMList() {
        return this.g;
    }

    public final boolean getNeedSwitch() {
        return this.d;
    }

    public final void LIZ() {
        if (this.d && this.b == null) {
            this.b = this.a.scheduleWithFixedDelay(new Runnable() { // from class: X.0kBS
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    HotSpotTextSwitcher hotSpotTextSwitcher = this.a;
                    hotSpotTextSwitcher.getClass();
                    TimonTransmit.android_view_View_post(hotSpotTextSwitcher, new RunnableC1313780kBR(hotSpotTextSwitcher));
                }
            }, 0L, 3400L, TimeUnit.MILLISECONDS);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ScheduledFuture<?> scheduledFuture = this.b;
        if (scheduledFuture != null) {
            if (!scheduledFuture.isCancelled()) {
                scheduledFuture.cancel(true);
            }
            this.b = null;
        }
    }

    public final List<HotSearchItem> getHeaderList() {
        int i;
        if (this.g.isEmpty()) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        List<? extends HotSearchItem> list = this.g;
        if (this.f < list.size()) {
            i = this.f;
        } else {
            i = 0;
        }
        HotSearchItem hotSearchItem = list.get(i);
        List listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(hotSearchItem);
        for (HotSearchItem hotSearchItem2 : this.g) {
            if (listMutableListOf.size() == 3) {
                break;
            }
            if (!Intrinsics.areEqual(hotSearchItem2.getWord(), hotSearchItem.getWord())) {
                listMutableListOf.add(hotSearchItem2);
            }
        }
        return CollectionsKt___CollectionsKt.toList(listMutableListOf);
    }

    public final void setCount(int i) {
        this.l = i;
    }

    public final void setCurrentItem(HotSearchItem hotSearchItem) {
        this.e = hotSearchItem;
    }

    public final void setDialogShowing(boolean z) {
        this.k = z;
    }

    public final void setIndex(int i) {
        this.f = i;
    }

    public final void setLifecycle(Lifecycle lifecycle) {
        this.c = lifecycle;
    }

    public final void setMCursor(int i) {
        this.j = i;
    }

    public final void setNeedSwitch(boolean z) {
        this.d = z;
    }

    public final void setList(List<? extends HotSearchItem> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        this.g = list;
    }

    public final void setMAwemeList(List<? extends Aweme> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.h = list;
    }

    public final void setMDetailTextList(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.i = list;
    }

    public final void setMList(List<? extends HotSearchItem> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.g = list;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.hot.HotSpotTextSwitcher", "com_ss_android_ugc_aweme_hotspot_HotSpotTextSwitcher_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setHotSearchWords(List<? extends HotSearchItem> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        if (this.g.isEmpty() && (!list.isEmpty())) {
            LIZ();
            TimonTransmit.android_view_View_post(this, new RunnableC1313780kBR(this));
        }
        this.g = list;
        this.j = 0;
        this.f = 0;
    }

    public final void setTextWords(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        if (this.i.isEmpty() && (!list.isEmpty())) {
            LIZ();
            TimonTransmit.android_view_View_post(this, new RunnableC1313780kBR(this));
        }
        this.i = list;
        this.j = 0;
        this.f = 0;
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public final void addView(View child, ViewGroup.LayoutParams params) {
        Intrinsics.checkNotNullParameter(child, "child");
        Intrinsics.checkNotNullParameter(params, "params");
        ((FrameLayout.LayoutParams) params).gravity = 17;
        super.addView(child, params);
    }

    public HotSpotTextSwitcher(final Context context, final AttributeSet attributeSet) {
        super(context, attributeSet);
        this.a = ThreadPoolHelper.getScheduledExecutor();
        setFactory(new ViewSwitcher.ViewFactory() { // from class: X.08fj
            @Override // android.widget.ViewSwitcher.ViewFactory
            public final View makeView() {
                TypedArray typedArrayObtainStyledAttributes;
                Context context2 = context;
                if (context2 != null) {
                    typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f040684, R.attr.__res_0x7f040687});
                } else {
                    typedArrayObtainStyledAttributes = null;
                }
                TextView textView = new TextView(this.getContext());
                textView.setSingleLine();
                textView.setEllipsize(TextUtils.TruncateAt.END);
                textView.setIncludeFontPadding(false);
                textView.setGravity(8388627);
                if (typedArrayObtainStyledAttributes != null) {
                    HotSpotTextSwitcher hotSpotTextSwitcher = this;
                    hotSpotTextSwitcher.getClass();
                    ILargeFontModeService iLargeFontModeServiceLIZ = LargeFontModeService.LIZ();
                    if (iLargeFontModeServiceLIZ != null && iLargeFontModeServiceLIZ.isLargeFontMode()) {
                        textView.setTextSize(1, Math.round(17.25f));
                    } else {
                        textView.setTextSize(1, 15.0f);
                    }
                    if (((Boolean) HotSpotSwitchAdaptOlderAB.LIZ.getValue()).booleanValue() && iLargeFontModeServiceLIZ.isElderModeEnable()) {
                        textView.setTextSize(1, Math.round(19.5f));
                    }
                    textView.setTextColor(typedArrayObtainStyledAttributes.getColor(0, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(hotSpotTextSwitcher.getResources(), R.color.__res_0x7f0606ba)));
                }
                return textView;
            }
        });
        setInAnimation(AnimationUtils.loadAnimation(getContext(), R.anim.__res_0x7f010196));
        setAnimateFirstView(false);
        setOutAnimation(AnimationUtils.loadAnimation(getContext(), R.anim.__res_0x7f010197));
        this.d = true;
        this.g = new ArrayList();
        this.h = new ArrayList();
        this.i = new ArrayList();
    }
}
