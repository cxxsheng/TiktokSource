package com.ss.android.ugc.aweme.im.ui;

import X.C0FXG;
import X.C0XNL;
import X.C1736990vC2;
import X.C1743760vMx;
import X.C1849320y7D;
import X.C1866710yZG;
import X.C555440Ljf;
import X.C829940WaL;
import X.C855360XaF;
import X.InterfaceC1842900xwr;
import X.InterfaceC559030LpS;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.core.widget.NestedScrollView;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.panel.DuxBasicPanel;
import com.bytedance.dux.panel.header.BasicPanelDefaultHeader;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.ugc.aha.util.recyclerview.SimpleItemViewBinder;
import com.bytedance.ies.ugc.aha.util.recyclerview.SimpleListAdapter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.common.utils.UExKt;
import com.facebook.drawee.view.SimpleDraweeView;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.commonresource.CommonResourceManager;
import com.ss.android.ugc.aweme.im.incentive_chat.api.group.settings.IncentiveChatSelectGroupPanelSettings;
import com.ss.android.ugc.aweme.im.sdk.common.FrescoLoadParams;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.service.rips.NoticeSessionUtilsKt;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import com.ss.android.ugc.aweme.o.common.alphavideo.AlphaVideoView;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import com.ss.android.ugc.aweme.views.WrapLinearLayoutManager;
import defpackage.v2;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendFunction;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;
import kotlin.jvm.internal.ALambdaS349S0300000_34;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CancellableContinuationImpl;

/* loaded from: classes31.dex */
public final class IncentiveChatSelectGroupPanelTitleView extends FrameLayout implements InterfaceC1842900xwr {
    public SimpleDraweeView a;
    public TextView b;
    public DuxBasicPanel c;
    public AlphaVideoView d;
    public SimpleDraweeView e;
    public volatile boolean f;
    public final Lazy g;
    public final Lazy h;

    private final IncentiveChatSelectGroupPanelSettings getConfig() {
        return (IncentiveChatSelectGroupPanelSettings) this.g.getValue();
    }

    public final String getLottieResourceKey() {
        return (String) this.h.getValue();
    }

    @Override // X.InterfaceC1842900xwr
    public final void onDestroy() {
        AlphaVideoView alphaVideoView = this.d;
        if (alphaVideoView != null) {
            alphaVideoView.LIZJ();
        }
        DuxBasicPanel duxBasicPanel = this.c;
        if (duxBasicPanel != null) {
            duxBasicPanel.dismiss();
        }
        this.f = false;
    }

    public final void LIZIZ() {
        FragmentManager supportFragmentManager;
        int iIntValue;
        int iIntValue2;
        int iIntValue3;
        int iIntValue4;
        if (!getConfig().getEnablePanelTips()) {
            return;
        }
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        FragmentActivity fragmentActivityLIZJ = IMExtensionsKt.LIZJ(context);
        if (fragmentActivityLIZJ != null && (supportFragmentManager = fragmentActivityLIZJ.getSupportFragmentManager()) != null) {
            DuxBasicPanel.Builder builder = new DuxBasicPanel.Builder(0, false, false, null, null, false, false, false, null, false, null, null, false, false, null, false, false, null, false, 524287, null);
            Context context2 = getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            BasicPanelDefaultHeader basicPanelDefaultHeader = new BasicPanelDefaultHeader(context2, null, null, false, false, 30, null);
            IncentiveChatSelectGroupPanelSettings incentiveChatSelectGroupPanelSettings = IncentiveChatSelectGroupPanelSettings.INSTANCE;
            String panelTipsDialogTitle = incentiveChatSelectGroupPanelSettings.getPanelTipsDialogTitle();
            if (panelTipsDialogTitle == null) {
                panelTipsDialogTitle = "";
            }
            basicPanelDefaultHeader.setTitle(panelTipsDialogTitle, 17);
            ViewExtensionsKt.LJII(basicPanelDefaultHeader.LJIIIZ);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(basicPanelDefaultHeader.LJIIIZ, null);
            basicPanelDefaultHeader.setOnCloseClickListener(new ACListenerS40S0100000_2(this, 2976));
            builder.header(basicPanelDefaultHeader);
            NestedScrollView nestedScrollView = new NestedScrollView(getContext());
            nestedScrollView.setNestedScrollingEnabled(false);
            LinearLayout linearLayout = new LinearLayout(nestedScrollView.getContext());
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout, new ViewGroup.MarginLayoutParams(-1, -2));
            RecyclerView recyclerView = new RecyclerView(linearLayout.getContext());
            recyclerView.setLayoutManager(new WrapLinearLayoutManager(recyclerView.getContext(), 1));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(recyclerView, new ViewGroup.MarginLayoutParams(-1, -1));
            Integer numValueOf = Integer.valueOf(UExKt.LIZIZ(24));
            Integer num = 0;
            Integer numValueOf2 = Integer.valueOf(UExKt.LIZIZ(24));
            Integer numValueOf3 = Integer.valueOf(UExKt.LIZIZ(34));
            ViewGroup.LayoutParams layoutParams = recyclerView.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            if (numValueOf != null) {
                iIntValue = numValueOf.intValue();
            } else {
                iIntValue = marginLayoutParams.leftMargin;
            }
            marginLayoutParams.leftMargin = iIntValue;
            if (num != null) {
                iIntValue2 = num.intValue();
            } else {
                iIntValue2 = marginLayoutParams.topMargin;
            }
            marginLayoutParams.topMargin = iIntValue2;
            if (numValueOf2 != null) {
                iIntValue3 = numValueOf2.intValue();
            } else {
                iIntValue3 = marginLayoutParams.rightMargin;
            }
            marginLayoutParams.rightMargin = iIntValue3;
            if (numValueOf3 != null) {
                iIntValue4 = numValueOf3.intValue();
            } else {
                iIntValue4 = marginLayoutParams.bottomMargin;
            }
            marginLayoutParams.bottomMargin = iIntValue4;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(recyclerView, marginLayoutParams);
            SimpleListAdapter simpleListAdapter = new SimpleListAdapter(MapsKt__MapsJVMKt.mapOf(new Pair(String.class, new SimpleItemViewBinder<String, C855360XaF>() { // from class: X.0XaE
                public static final /* synthetic */ int LIZIZ = 0;

                @Override // com.bytedance.ies.ugc.aha.util.recyclerview.SimpleItemViewBinder
                public final RecyclerView.ViewHolder createViewHolder(ViewGroup parent) throws Throwable {
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d14a4, parent, false);
                    Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                    return new C855360XaF(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                }

                @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
                public final boolean areContentsTheSame(Object oldItem, Object newItem) {
                    Intrinsics.checkNotNullParameter(oldItem, "oldItem");
                    Intrinsics.checkNotNullParameter(newItem, "newItem");
                    return Intrinsics.areEqual(oldItem, newItem);
                }

                @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
                public final boolean areItemsTheSame(Object oldItem, Object newItem) {
                    Intrinsics.checkNotNullParameter(oldItem, "oldItem");
                    Intrinsics.checkNotNullParameter(newItem, "newItem");
                    return Intrinsics.areEqual(oldItem, newItem);
                }

                @Override // com.bytedance.ies.ugc.aha.util.recyclerview.SimpleItemViewBinder
                public final void bindViewHolder(String str, RecyclerView.ViewHolder viewHolder) {
                    String model = str;
                    C855360XaF viewHolder2 = (C855360XaF) viewHolder;
                    Intrinsics.checkNotNullParameter(model, "model");
                    Intrinsics.checkNotNullParameter(viewHolder2, "viewHolder");
                    View view = viewHolder2.a;
                    TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._2s6_res_0x7f0abb0e);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(viewHolder2.getPosition() + 1);
                    sb.append(". ");
                    textView.setText(StringBuilderCache.release(sb));
                    ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.tv_text)).setText(model);
                }
            })));
            recyclerView.setAdapter(simpleListAdapter);
            recyclerView.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: X.05Sk
                @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
                public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
                    int itemCount;
                    Intrinsics.checkNotNullParameter(outRect, "outRect");
                    Intrinsics.checkNotNullParameter(view, "view");
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    Intrinsics.checkNotNullParameter(state, "state");
                    int childAdapterPosition = parent.getChildAdapterPosition(view);
                    RecyclerView.Adapter adapter = parent.getAdapter();
                    if (adapter != null) {
                        itemCount = adapter.getItemCount();
                    } else {
                        itemCount = 0;
                    }
                    if (childAdapterPosition == itemCount - 1) {
                        return;
                    }
                    outRect.bottom = UExKt.LIZIZ(16);
                }
            });
            List<String> panelTipsDialogContent = incentiveChatSelectGroupPanelSettings.getPanelTipsDialogContent();
            if (panelTipsDialogContent != null) {
                simpleListAdapter.submitList(panelTipsDialogContent);
            }
            linearLayout.addView(recyclerView);
            nestedScrollView.addView(linearLayout);
            builder.content(nestedScrollView);
            builder.LJIILL = true;
            DuxBasicPanel duxBasicPanelBuild = builder.build();
            this.c = duxBasicPanelBuild;
            duxBasicPanelBuild.show(supportFragmentManager, "IncentiveChatCircleGroupPanelTitleView");
        }
    }

    public final void LIZ(boolean z) {
        String str;
        if (!z) {
            NoticeSessionUtilsKt.runOnMain(this, new ALambdaS867S0100000_36(this, 820));
        }
        InterfaceC559030LpS interfaceC559030LpSLIZLLL = C1866710yZG.LIZLLL();
        if (z) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        C1849320y7D c1849320y7D = (C1849320y7D) interfaceC559030LpSLIZLLL;
        c1849320y7D.LJJIFFI("is_success", str);
        c1849320y7D.LJJIFFI("resource_key", getLottieResourceKey());
        C1866710yZG.LJFF("incentive_chat_group_panel_alpha_video", c1849320y7D.builder());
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.ui.IncentiveChatSelectGroupPanelTitleView", "com_ss_android_ugc_aweme_im_ui_IncentiveChatSelectGroupPanelTitleView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* renamed from: com.ss.android.ugc.aweme.im.ui.IncentiveChatSelectGroupPanelTitleView$1, reason: invalid class name */
    /* loaded from: classes29.dex */
    public final /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1<Continuation<? super C1743760vMx>, Object>, SuspendFunction {
        public AnonymousClass1(Object obj) {
            super(1, obj, IncentiveChatSelectGroupPanelTitleView.class, "alphaVideoCommonLoader", "alphaVideoCommonLoader(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super C1743760vMx> continuation) {
            IncentiveChatSelectGroupPanelTitleView incentiveChatSelectGroupPanelTitleView = (IncentiveChatSelectGroupPanelTitleView) this.receiver;
            incentiveChatSelectGroupPanelTitleView.getClass();
            CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation), 1);
            cancellableContinuationImpl.initCancellability();
            IncentiveChatSelectGroupPanelTitleView$alphaVideoCommonLoader$2$1 incentiveChatSelectGroupPanelTitleView$alphaVideoCommonLoader$2$1 = new IncentiveChatSelectGroupPanelTitleView$alphaVideoCommonLoader$2$1(cancellableContinuationImpl);
            IncentiveChatSelectGroupPanelTitleView$alphaVideoCommonLoader$2$2 incentiveChatSelectGroupPanelTitleView$alphaVideoCommonLoader$2$2 = new IncentiveChatSelectGroupPanelTitleView$alphaVideoCommonLoader$2$2(cancellableContinuationImpl);
            C1736990vC2 c1736990vC2 = CommonResourceManager.LIZ;
            CommonResourceManager.LIZIZ(incentiveChatSelectGroupPanelTitleView.getLottieResourceKey(), CommonResourceManager.SceneFrom.SCENE_STRATEGY.getValue(), new ALambdaS349S0300000_34(incentiveChatSelectGroupPanelTitleView, (IncentiveChatSelectGroupPanelTitleView) incentiveChatSelectGroupPanelTitleView$alphaVideoCommonLoader$2$2, (Function1<? super Throwable, Unit>) incentiveChatSelectGroupPanelTitleView$alphaVideoCommonLoader$2$1, (Function1<? super C1743760vMx, Unit>) 8));
            Object result = cancellableContinuationImpl.getResult();
            if (result == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                DebugProbesKt.probeCoroutineSuspended(continuation);
            }
            return result;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IncentiveChatSelectGroupPanelTitleView(Context context) throws Throwable {
        LifecycleCoroutineScope lifecycleScope;
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.g = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(774));
        this.h = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(775));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d1d21, this, true);
        this.a = (SimpleDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.title);
        this.b = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.uvg);
        this.d = (AlphaVideoView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.xou);
        this.e = (SimpleDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.xot);
        SimpleDraweeView simpleDraweeView = this.a;
        if (simpleDraweeView != null) {
            ViewExtensionFunctionsKt.updateLayoutSize(UExKt.LIZIZ(getConfig().getTitleViewWidth()), UExKt.LIZIZ(getConfig().getTitleViewHeight()), simpleDraweeView);
        }
        SimpleDraweeView simpleDraweeView2 = this.a;
        if (simpleDraweeView2 != null) {
            simpleDraweeView2.setTranslationX(UExKt.LIZ(getConfig().getTitleViewOffset()));
        }
        C555440Ljf c555440Ljf = new C555440Ljf(this.a);
        c555440Ljf.LIZ.LIZLLL = IncentiveChatSelectGroupPanelSettings.INSTANCE.getTitleViewUrl();
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        c555440Ljf.LIZ.LJJIIZ = ContextCompat.getDrawable(platformAbility.getApplication().getApplicationContext(), R.drawable.__res_0x7f082349);
        Drawable drawable = ContextCompat.getDrawable(platformAbility.getApplication().getApplicationContext(), R.drawable.__res_0x7f082349);
        FrescoLoadParams frescoLoadParams = c555440Ljf.LIZ;
        frescoLoadParams.LJJIIJ = drawable;
        ImFrescoHelper.loadFresco(frescoLoadParams);
        TextView textView = this.b;
        if (textView != null) {
            String subTitleText = getConfig().getSubTitleText();
            if (subTitleText == null) {
                subTitleText = getContext().getString(R.string.__res_0x7f1136ac);
                Intrinsics.checkNotNullExpressionValue(subTitleText, "getString(...)");
            }
            textView.setText(subTitleText);
        }
        String subTitleTintColor = getConfig().getSubTitleTintColor();
        if (subTitleTintColor != null) {
            int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(subTitleTintColor);
            TextView textView2 = this.b;
            if (textView2 != null) {
                textView2.setTextColor(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor);
            }
            if (getConfig().getEnablePanelTips()) {
                Context context2 = getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                Drawable drawableLIZIZ = C829940WaL.LIZIZ(context2, R.drawable.__res_0x7f08234c);
                if (drawableLIZIZ != null) {
                    DrawableCompat.setTint(drawableLIZIZ, iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor);
                    TextView textView3 = this.b;
                    if (textView3 != null) {
                        textView3.setCompoundDrawablePadding(UExKt.LIZIZ(2));
                    }
                    TextView textView4 = this.b;
                    if (textView4 != null) {
                        textView4.setGravity(16);
                    }
                    TextView textView5 = this.b;
                    if (textView5 != null) {
                        textView5.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, drawableLIZIZ, (Drawable) null);
                    }
                }
            }
        }
        TextView textView6 = this.b;
        if (textView6 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView6, new ACListenerS40S0100000_2(this, 2977));
        }
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(this);
        Context context3 = getContext();
        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
        LifecycleOwner lifecycleOwnerLIZJ = C0FXG.LIZJ(context3);
        if (lifecycleOwnerLIZJ == null || (lifecycleScope = LifecycleOwnerKt.getLifecycleScope(lifecycleOwnerLIZJ)) == null) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(lifecycleScope, null, null, new IncentiveChatSelectGroupPanelTitleView$playAlphaVideo$1(anonymousClass1, this, null), 3, null);
    }
}
