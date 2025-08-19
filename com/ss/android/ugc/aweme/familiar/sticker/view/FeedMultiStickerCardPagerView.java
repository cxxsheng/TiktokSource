package com.ss.android.ugc.aweme.familiar.sticker.view;

import X.AbstractC21647719h2;
import X.C0XNL;
import X.C1340170ks0;
import X.C1340200ks3;
import X.C1340210ks4;
import X.C1340250ks8;
import X.C1363940lUL;
import X.C503210Jhc;
import X.C565630M0g;
import X.InterfaceC1340260ks9;
import X.InterfaceC1676050tbk;
import Y.ACListenerS65S0100000_28;
import android.app.Activity;
import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.familiar.sticker.RecommendFeedStickerCardManager;
import com.ss.android.ugc.aweme.familiar.sticker.view.FeedMultiStickerCardPagerView;
import com.ss.android.ugc.aweme.feed.adapter.VideoViewHolderProducerParams;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.views.WrapLinearLayoutManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes22.dex */
public final class FeedMultiStickerCardPagerView extends FrameLayout implements InterfaceC1676050tbk {
    public final RecyclerView a;
    public final LinearLayout b;
    public final DmtTextView c;
    public final DmtTextView d;
    public final Function1<String, Unit> e;
    public final FrameLayout f;
    public final RecommendFeedStickerCardManager g;
    public AbstractC21647719h2 h;
    public int i;
    public int j;
    public final boolean k;
    public final C1340200ks3 l;

    @Override // X.InterfaceC1676050tbk
    public final void LIZJ() {
    }

    @Override // X.InterfaceC1676050tbk
    public final void LIZLLL() {
    }

    @Override // X.InterfaceC1676050tbk
    public String getUniqueKey() {
        this.g.getClass();
        return RecommendFeedStickerCardManager.LJFF;
    }

    @Override // X.InterfaceC1676050tbk
    public final void unBind() {
        RecommendFeedStickerCardManager recommendFeedStickerCardManager = RecommendFeedStickerCardManager.LIZ;
        RecommendFeedStickerCardManager.LJIIJJI = null;
    }

    private final int getA() {
        return (int) ((getScreenHeight() * 0.375d) / 7);
    }

    private final int getBottomTabHeight() {
        return (int) UIUtils.dip2Px(getContext(), 58.0f);
    }

    private final int getFooterHeight() {
        return (int) UIUtils.dip2Px(getContext(), 44.0f);
    }

    private final int getRecyclerViewTopMargin() {
        return (int) ((getA() * 2.5f) - getTopSpaceHeight());
    }

    private final int getScreenHeight() {
        return ScreenUtils.getFullScreenHeight(getContext());
    }

    public final int getDecorationOffset() {
        return (int) (getScreenHeight() * 0.025d);
    }

    private final int getRecyclerViewHeight() {
        return (int) ((getScreenHeight() - (getA() * 2.5f)) - (getA() * 4.5f));
    }

    private final int getTopSpaceHeight() {
        Context context = getContext();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
        View viewFindViewById = ((Activity) context).findViewById(R.id._00y_res_0x7f0aafb6);
        if (viewFindViewById != null) {
            return viewFindViewById.getMeasuredHeight();
        }
        return 0;
    }

    public final void LIZ() {
        FrameLayout frameLayout = this.f;
        ViewGroup.LayoutParams layoutParams = frameLayout.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        marginLayoutParams.topMargin = getRecyclerViewTopMargin();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, marginLayoutParams);
        RecyclerView recyclerView = this.a;
        ViewGroup.LayoutParams layoutParams2 = recyclerView.getLayoutParams();
        layoutParams2.height = getRecyclerViewHeight();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(recyclerView, layoutParams2);
        recyclerView.setVisibility(0);
    }

    @Override // X.InterfaceC1676050tbk
    public final void LIZIZ() {
        String strLIZIZ;
        Collection collection = this.l.mItems;
        boolean z = false;
        if (collection != null && !collection.isEmpty()) {
            C1340200ks3 c1340200ks3 = this.l;
            List<T> list = c1340200ks3.mItems;
            if (list != 0) {
                String strLLLLZIL = C1340200ks3.LLLLZIL(list);
                C1340210ks4 c1340210ks4 = c1340200ks3.A;
                if (c1340210ks4 == null || (strLIZIZ = c1340210ks4.LIZIZ()) == null || strLIZIZ.length() == 0) {
                    z = true;
                }
                C1340170ks0.LIZ("show", strLLLLZIL, !z);
                return;
            }
            return;
        }
        RecommendFeedStickerCardManager recommendFeedStickerCardManager = RecommendFeedStickerCardManager.LIZ;
        InterfaceC1340260ks9 interfaceC1340260ks9 = RecommendFeedStickerCardManager.LIZLLL;
        if (interfaceC1340260ks9 == null) {
            return;
        }
        interfaceC1340260ks9.LIZ();
    }

    public final void LJFF() {
        C1340200ks3 c1340200ks3 = this.l;
        this.g.getClass();
        c1340200ks3.A = RecommendFeedStickerCardManager.LIZJ;
        C1340200ks3 c1340200ks32 = this.l;
        RecommendFeedStickerCardManager recommendFeedStickerCardManager = this.g;
        int i = this.i;
        recommendFeedStickerCardManager.getClass();
        c1340200ks32.setData(RecommendFeedStickerCardManager.LIZ(i, false));
        RecommendFeedStickerCardManager.LJIIJJI = new ALambdaS859S0100000_28(this, 222);
    }

    public final void LJI() {
        DmtTextView dmtTextView = this.c;
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(dmtTextView, new View.OnTouchListener() { // from class: X.07j2
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                int action = motionEvent.getAction();
                if (action != 0) {
                    if (action != 1 && action != 3) {
                        return false;
                    }
                    view.setAlpha(1.0f);
                    return false;
                }
                view.setAlpha(0.75f);
                return false;
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextView, new ACListenerS65S0100000_28(this, 30));
        if (this.k) {
            dmtTextView.setTextSize(18.0f);
        }
        DmtTextView dmtTextView2 = this.d;
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(dmtTextView2, new View.OnTouchListener() { // from class: X.07j3
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                int action = motionEvent.getAction();
                if (action != 0) {
                    if (action != 1 && action != 3) {
                        return false;
                    }
                    view.setAlpha(1.0f);
                    return false;
                }
                view.setAlpha(0.75f);
                return false;
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextView2, new ACListenerS65S0100000_28(this, 31));
        if (this.k) {
            dmtTextView2.setTextSize(18.0f);
        }
    }

    public final int getFooterTopMargin() {
        return (int) (((((getA() * 4.5d) - getBottomTabHeight()) - ScreenUtils.getNavigationBarHeight(getContext())) - getFooterHeight()) / 2);
    }

    @Override // X.InterfaceC1676050tbk
    public final void LJ(VideoViewHolderProducerParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        LJFF();
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        AbstractC21647719h2 abstractC21647719h2 = this.h;
        if (abstractC21647719h2 != null) {
            abstractC21647719h2.Ol1("FeedMultiStickerCardPagerView#onInterceptTouchEvent", false);
        }
        Boolean boolValueOf = Boolean.valueOf(super.onInterceptTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZIZ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fa.st.v.FeedMultiStickerCardPagerView", "com_ss_android_ugc_aweme_familiar_sticker_view_FeedMultiStickerCardPagerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fa.st.v.FeedMultiStickerCardPagerView", "com_ss_android_ugc_aweme_familiar_sticker_view_FeedMultiStickerCardPagerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FeedMultiStickerCardPagerView(Context context, AttributeSet attributeSet) {
        FragmentActivity fragmentActivity;
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d10c9, this);
        RecyclerView recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.y27);
        this.a = recyclerView;
        LinearLayout linearLayout = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.hjn);
        this.b = linearLayout;
        DmtTextView dmtTextView = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.zlk);
        this.c = dmtTextView;
        DmtTextView dmtTextView2 = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.sar);
        this.d = dmtTextView2;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.p23);
        Function1<String, Unit> function1 = new Function1<String, Unit>() { // from class: com.ss.android.ugc.aweme.familiar.sticker.view.FeedMultiStickerCardPagerView$mDislikeSwapListener$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(String str) {
                Object obj;
                List<T> list;
                String str2 = str;
                FeedMultiStickerCardPagerView feedMultiStickerCardPagerView = this.this$0;
                if (str2 == null) {
                    feedMultiStickerCardPagerView.getClass();
                } else {
                    feedMultiStickerCardPagerView.g.getClass();
                    ArrayList arrayList = (ArrayList) RecommendFeedStickerCardManager.LIZ(1, true);
                    if (arrayList.isEmpty()) {
                        obj = null;
                    } else {
                        obj = arrayList.get(0);
                    }
                    C1340200ks3 c1340200ks3 = feedMultiStickerCardPagerView.l;
                    List<T> list2 = c1340200ks3.mItems;
                    if (list2 != 0) {
                        Iterator it = list2.iterator();
                        int i = 0;
                        while (true) {
                            if (!it.hasNext()) {
                                break;
                            }
                            if (Intrinsics.areEqual(str2, ((C503210Jhc) it.next()).LIZ.id)) {
                                if (i != -1 && (list = c1340200ks3.mItems) != 0) {
                                    try {
                                        if (obj != null) {
                                            list.remove(i);
                                            c1340200ks3.notifyItemRemoved(i);
                                            list.add(i, obj);
                                            c1340200ks3.notifyItemInserted(i);
                                        } else {
                                            list.remove(i);
                                            if (list.size() != 0) {
                                                c1340200ks3.notifyItemRemoved(i);
                                            } else {
                                                DmtToast.makeNeutralToast(AppContextManager.INSTANCE.getApplicationContext(), R.string.__res_0x7f112ec8, 0).show();
                                                InterfaceC1340260ks9 interfaceC1340260ks9 = RecommendFeedStickerCardManager.LIZLLL;
                                                if (interfaceC1340260ks9 != null) {
                                                    interfaceC1340260ks9.LIZ();
                                                }
                                                RecommendFeedStickerCardManager.LIZIZ();
                                            }
                                        }
                                    } catch (Exception e) {
                                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fa.st.ada.fee272", "swasti", "java/lang/Exception", ProfileManager.VERSION);
                                        CrashlyticsWrapper.log("FeedMultiStickerCardAdapter", e.getStackTrace().toString());
                                    }
                                }
                            } else {
                                i++;
                            }
                        }
                    }
                }
                return Unit.INSTANCE;
            }
        };
        this.e = function1;
        this.f = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.p2z);
        RemoteImageView remoteImageView = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.apg);
        this.g = RecommendFeedStickerCardManager.LIZ;
        this.i = 3;
        C1340200ks3 c1340200ks3 = new C1340200ks3(context, function1);
        c1340200ks3.setShowFooter(false);
        this.l = c1340200ks3;
        this.k = LargeFontModeService.LIZ().isLargeFontMode();
        UrlModel urlModel = new UrlModel();
        String strLIZIZ = C1340250ks8.LIZIZ.LIZIZ();
        urlModel.setUrlList(CollectionsKt__CollectionsJVMKt.listOf(strLIZIZ == null ? "https://p3.douyinpic.com/aweme-client-static-resource/feed-multi-sticker-card-bg.webp~tplv-obj.image" : strLIZIZ));
        FrescoHelper.LJIIJJI(urlModel, remoteImageView);
        if (getScreenHeight() <= 780) {
            if (this.i != 2) {
                this.i = 2;
                LJFF();
            }
        } else if (this.i != 3) {
            this.i = 3;
            LJFF();
        }
        int recyclerViewHeight = (int) ((getRecyclerViewHeight() - (getDecorationOffset() * 2)) / this.i);
        this.j = recyclerViewHeight;
        c1340200ks3.z = recyclerViewHeight;
        final Context context2 = recyclerView.getContext();
        recyclerView.setLayoutManager(new WrapLinearLayoutManager(context2) { // from class: com.ss.android.ugc.aweme.familiar.sticker.view.FeedMultiStickerCardPagerView$initRecyclerView$1$1
            @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
            public final boolean canScrollHorizontally() {
                return false;
            }

            @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
            public final boolean canScrollVertically() {
                return false;
            }
        });
        recyclerView.setAdapter(c1340200ks3);
        recyclerView.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: X.0ksE
            @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
            public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
                Intrinsics.checkNotNullParameter(outRect, "outRect");
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(parent, "parent");
                Intrinsics.checkNotNullParameter(state, "state");
                outRect.set(0, 0, 0, this.a.getDecorationOffset());
            }
        });
        recyclerView.setItemAnimator(new C1363940lUL());
        recyclerView.setNestedScrollingEnabled(false);
        linearLayout.setVisibility(0);
        dmtTextView.setVisibility(0);
        dmtTextView2.setVisibility(0);
        LJI();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(getViewTreeObserver(), new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.0ksB
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                if (this.a.getMeasuredHeight() <= 0.0f) {
                    return;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(this.a.getViewTreeObserver(), this);
                this.a.LIZ();
                final FeedMultiStickerCardPagerView feedMultiStickerCardPagerView = this.a;
                TimonTransmit.android_view_View_post(feedMultiStickerCardPagerView.b, new Runnable() { // from class: X.0ksD
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        ViewGroup.LayoutParams layoutParams = feedMultiStickerCardPagerView.b.getLayoutParams();
                        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                        marginLayoutParams.topMargin = feedMultiStickerCardPagerView.getFooterTopMargin();
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(feedMultiStickerCardPagerView.b, marginLayoutParams);
                    }
                });
                FeedMultiStickerCardPagerView feedMultiStickerCardPagerView2 = this.a;
                float fDip2Px = (((int) (feedMultiStickerCardPagerView2.j * 1.9407895f)) - UIUtils.dip2Px(feedMultiStickerCardPagerView2.getContext(), 8.5f)) / 2.0f;
                DmtTextView dmtTextView3 = feedMultiStickerCardPagerView2.d;
                ViewGroup.LayoutParams layoutParams = dmtTextView3.getLayoutParams();
                int i = (int) fDip2Px;
                layoutParams.width = i;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(dmtTextView3, layoutParams);
                DmtTextView dmtTextView4 = feedMultiStickerCardPagerView2.c;
                ViewGroup.LayoutParams layoutParams2 = dmtTextView4.getLayoutParams();
                layoutParams2.width = i;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(dmtTextView4, layoutParams2);
            }
        });
        LJI();
        if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null) {
            AbstractC21647719h2.w.getClass();
            this.h = C565630M0g.LIZ(fragmentActivity);
        }
    }
}
