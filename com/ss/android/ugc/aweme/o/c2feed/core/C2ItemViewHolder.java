package com.ss.android.ugc.aweme.o.c2feed.core;

import X.C09HB;
import Y.ACListenerS16S0200000_2;
import android.util.Range;
import android.util.SparseArray;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.o.c2feed.core.C2ItemViewHolder;
import com.ss.android.ugc.aweme.o.c2feed.core.callback.IC2ClickListener;
import com.ss.android.ugc.aweme.o.c2feed.core.callback.IC2CoverInfoListener;
import com.ss.android.ugc.aweme.o.c2feed.core.callback.IC2DisplayListener;
import com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model;
import com.ss.android.ugc.aweme.o.focusplay.common.CardContextState;
import com.ss.android.ugc.aweme.o.focusplay.display.OIDisplayListener;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public class C2ItemViewHolder extends RecyclerView.ViewHolder implements OIDisplayListener {
    public final IC2DisplayListener a;
    public C2Model b;
    public Integer c;
    public final SparseArray<View> d;
    public IC2ClickListener e;
    public IC2CoverInfoListener f;
    public long g;

    public void bind() {
    }

    @Override // com.ss.android.ugc.aweme.o.focusplay.display.OIDisplayListener
    public final float displayOffsetPercentB() {
        return this.a.displayOffsetPercentB();
    }

    @Override // com.ss.android.ugc.aweme.o.focusplay.display.OIDisplayListener
    public final float displayOffsetPercentL() {
        return this.a.displayOffsetPercentL();
    }

    @Override // com.ss.android.ugc.aweme.o.focusplay.display.OIDisplayListener
    public final float displayOffsetPercentR() {
        return this.a.displayOffsetPercentR();
    }

    @Override // com.ss.android.ugc.aweme.o.focusplay.display.OIDisplayListener
    public final float displayOffsetPercentT() {
        return this.a.displayOffsetPercentT();
    }

    public float getInvisiblePercentThrottle() {
        return this.a.getInvisiblePercentThrottle();
    }

    public float getVisiblePercentThrottle() {
        return this.a.getVisiblePercentThrottle();
    }

    public boolean h2() {
        return false;
    }

    public void i2() {
    }

    public final C2Model getMCurrentData() {
        return this.b;
    }

    @Override // com.ss.android.ugc.aweme.o.focusplay.display.OIDisplayListener
    public final View getDisplaySensitiveView() {
        View itemView = this.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        return itemView;
    }

    public String getDisplayItemKey() {
        return this.a.getDisplayItemKey(this.b);
    }

    public void onCardGone(CardContextState contextState) {
        Intrinsics.checkNotNullParameter(contextState, "contextState");
        this.a.onCardGone(contextState, this);
    }

    public final <T extends View> T getView(int i) {
        T t2 = (T) this.d.get(i);
        if (t2 == null && (t2 = (T) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, i)) != null) {
            this.d.put(i, t2);
        }
        if (t2 instanceof View) {
            return t2;
        }
        return null;
    }

    public void onCardDisplay(CardContextState contextState, C09HB cardCallback) {
        Intrinsics.checkNotNullParameter(contextState, "contextState");
        Intrinsics.checkNotNullParameter(cardCallback, "cardCallback");
        this.a.onCardDisplay(contextState, this);
    }

    public void onCardDisplayRange(CardContextState contextState, Range<Float> range) {
        Intrinsics.checkNotNullParameter(contextState, "contextState");
        Intrinsics.checkNotNullParameter(range, "range");
        this.a.onCardDisplayRange(range, this);
    }

    public void onCardInvisiblePercent(CardContextState contextState, float f) {
        Intrinsics.checkNotNullParameter(contextState, "contextState");
        this.a.onCardInvisiblePercent(f, this);
    }

    public void onCardVisiblePercent(CardContextState contextState, float f) {
        Intrinsics.checkNotNullParameter(contextState, "contextState");
        this.a.onCardVisiblePercent(f, this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2ItemViewHolder(View itemView, IC2DisplayListener mDisplayListener) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(mDisplayListener, "mDisplayListener");
        this.a = mDisplayListener;
        this.d = new SparseArray<>();
        this.g = -1L;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(itemView, new ACListenerS16S0200000_2(itemView, this, 842));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(itemView, new View.OnLongClickListener() { // from class: X.05po
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    return LIZ(this, view);
                }
                OperateMonitor.onLongClick(view, ViewOnLongClickListenerC1515705po.class.getName());
                return LIZ(this, view);
            }

            public static boolean LIZ(ViewOnLongClickListenerC1515705po viewOnLongClickListenerC1515705po, View view) {
                boolean zOnLongClick;
                String simpleName;
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",3,");
                        sb.append(viewOnLongClickListenerC1515705po.toString());
                        sb.append(',');
                        if (view == null) {
                            simpleName = null;
                        } else {
                            simpleName = view.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.o.c2.co.C2ItemViewHolder$2", "com_ss_android_ugc_aweme_o_c2feed_core_C2ItemViewHolder$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onLongClick", "java/lang/Exception", ProfileManager.VERSION);
                }
                C2ItemViewHolder c2ItemViewHolder = viewOnLongClickListenerC1515705po.a;
                IC2ClickListener iC2ClickListener = c2ItemViewHolder.e;
                if (iC2ClickListener != null) {
                    zOnLongClick = iC2ClickListener.onLongClick(c2ItemViewHolder.getMCurrentData(), viewOnLongClickListenerC1515705po.a);
                } else {
                    zOnLongClick = false;
                }
                Boolean boolValueOf = Boolean.valueOf(zOnLongClick);
                if (boolValueOf != null) {
                    return boolValueOf.booleanValue();
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }
        });
    }
}
