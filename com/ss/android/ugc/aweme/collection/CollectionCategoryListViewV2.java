package com.ss.android.ugc.aweme.collection;

import X.C0XNL;
import X.C562860Lvd;
import X.C562900Lvh;
import X.C566220M2n;
import X.InterfaceC567690M8e;
import Y.ACListenerS26S0200000_13;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.familiar.feed.api.PropReplaceService;
import defpackage.v2;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class CollectionCategoryListViewV2 extends LinearLayout implements InterfaceC567690M8e {
    public final CollectCategorySortPresenter a;
    public String b;
    public String c;

    public final String getMSecUid() {
        return this.c;
    }

    public final String getMUid() {
        return this.b;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.a.LJJ(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.a.unBindView();
    }

    @Override // X.InterfaceC567690M8e
    public final void rn() throws Throwable {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this);
        int i = 0;
        do {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d2a40, this, false);
            C566220M2n.LIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            addView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            i++;
        } while (i < 7);
    }

    public final void setMSecUid(String str) {
        this.c = str;
    }

    public final void setMUid(String str) {
        this.b = str;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.col1.CollectionCategoryListViewV2", "com_ss_android_ugc_aweme_collection_CollectionCategoryListViewV2_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [X.0Lve, android.view.View] */
    @Override // X.InterfaceC567690M8e
    public final void ih0(List<C562860Lvd> data) {
        Intrinsics.checkNotNullParameter(data, "data");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this);
        if (data.isEmpty()) {
            View view = new View(getContext());
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, new LinearLayout.LayoutParams(1, 1));
            view.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(view.getContext().getResources(), R.color.Transparent));
            addView(view);
        }
        for (C562860Lvd c562860Lvd : data) {
            if (c562860Lvd != null) {
                final Context context = getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                ?? r2 = new FrameLayout(context) { // from class: X.0Lve
                    public final Lazy a;
                    public final Lazy b;
                    public final Lazy c;

                    private final ImageView getMIvCategoryIcon() {
                        return (ImageView) this.b.getValue();
                    }

                    private final LinearLayout getMLLCollectionCategoryItem() {
                        return (LinearLayout) this.a.getValue();
                    }

                    private final DmtTextView getMTvCategoryName() {
                        return (DmtTextView) this.c.getValue();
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
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.ada.CollectionCategoryItemView", "com_ss_android_ugc_aweme_profile_adapter_CollectionCategoryItemView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                            }
                            return zBooleanValue;
                        }
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                    }

                    public final void setData(C562860Lvd data2) {
                        Intrinsics.checkNotNullParameter(data2, "data");
                        getMIvCategoryIcon().setImageResource(data2.LIZ);
                        getMTvCategoryName().setText(data2.LIZIZ);
                        PropReplaceService.INSTANCE.replace(getMTvCategoryName(), data2.LIZIZ);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this, new ACListenerS26S0200000_13(data2, this, 77));
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(context, null, 0);
                        Intrinsics.checkNotNullParameter(context, "context");
                        this.a = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 658));
                        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 657));
                        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 659));
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d2a3e, this, true);
                        C566220M2n.LIZ(getMLLCollectionCategoryItem());
                    }
                };
                r2.setData(c562860Lvd);
                addView(r2);
                C562900Lvh.LIZ(null, c562860Lvd.LIZIZ);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CollectionCategoryListViewV2(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new CollectCategorySortPresenter();
        setOrientation(0);
        setPadding((int) UIUtils.dip2Px(AppContextManager.INSTANCE.getApplicationContext(), 16), 0, 0, 0);
    }
}
