package com.ss.android.ugc.aweme.notification.general.view.rips;

import X.C0UUI;
import X.C1034140cuP;
import X.C15AJ;
import X.C510420JtF;
import X.InterfaceC1728110uxi;
import Y.ACListenerS25S0300000_24;
import android.app.Activity;
import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.im.sugar.input.IMViewExtKt;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.GeneralNoticeCompactStyleExperiment;
import com.ss.android.ugc.aweme.notification.adapter.general.GeneralNoticeTypeAdapter;
import com.ss.android.ugc.aweme.notification.adapter.general.UIType;
import com.ss.android.ugc.aweme.notification.general.view.LinearGradientLeftToRightDraweeView;
import com.ss.android.ugc.aweme.notification.general.view.NoticeTypeFilterListPopupWindow;
import com.ss.android.ugc.aweme.notification.general.view.rips.api.IGeneralNoticeContentApi;
import com.ss.android.ugc.aweme.notification.general.view.rips.api.IGeneralNoticeTypeListApi;
import com.ss.android.ugc.aweme.notification.general.view.rips.logic.GeneralNoticeTypeListLogic;
import com.ss.android.ugc.aweme.rips.DisplayTiming;
import com.ss.android.ugc.aweme.rips.NestedRipsUI;
import com.ss.android.ugc.aweme.rips.RipsLiveDataDslKt;
import com.ss.android.ugc.aweme.rips.TaskPriority;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS339S0000000_41;
import kotlin.jvm.internal.ALambdaS1010S0100000_24;
import kotlin.jvm.internal.ALambdaS566S0200000_41;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes37.dex */
public final class GeneralNoticeTypeListUI extends NestedRipsUI<GeneralNoticeTypeListLogic, C0UUI> implements IGeneralNoticeTypeListApi {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public GeneralNoticeTypeAdapter adapter;
    public long currentTs;
    public NoticeTypeFilterListPopupWindow filterPopupWindow;
    public final ReadOnlyProperty iGeneralNoticeContentApi$delegate;
    public View linearGradient;
    public RecyclerView noticeTypeListRv;
    public final Lazy scaleRatio$delegate;
    public ImageView showAllTypeIv;
    public final int showAllTypeIvCount;

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public int layoutResource() {
        return R.layout.__res_0x7f0d04f9;
    }

    @Override // com.ss.android.ugc.aweme.rips.NestedRipsUI, com.ss.android.ugc.aweme.rips.RipsUI, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    private final float getScaleRatio() {
        return ((Number) this.scaleRatio$delegate.getValue()).floatValue();
    }

    public final IGeneralNoticeContentApi getIGeneralNoticeContentApi() {
        return (IGeneralNoticeContentApi) this.iGeneralNoticeContentApi$delegate.getValue(this, $$delegatedProperties[0]);
    }

    @Override // com.ss.android.ugc.aweme.notification.general.view.rips.api.IGeneralNoticeTypeListApi
    public int getSelectedNoticeType() {
        C1034140cuP c1034140cuP;
        GeneralNoticeTypeAdapter generalNoticeTypeAdapter = this.adapter;
        if (generalNoticeTypeAdapter == null || (c1034140cuP = generalNoticeTypeAdapter.d) == null) {
            return -1;
        }
        return c1034140cuP.LIZJ();
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public C0UUI initialState() {
        return new C0UUI(new ArrayList());
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(GeneralNoticeTypeListUI.class, "iGeneralNoticeContentApi", "getIGeneralNoticeContentApi()Lcom/ss/android/ugc/aweme/notification/general/view/rips/api/IGeneralNoticeContentApi;", 0);
        Reflection.property1(propertyReference1Impl);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl};
    }

    private final void observeUIState() {
        RipsLiveDataDslKt.LIZIZ(getUiState(), new MutablePropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.notification.general.view.rips.GeneralNoticeTypeListUI.observeUIState.1
            @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C0UUI) obj).a;
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KMutableProperty1
            public void set(Object obj, Object obj2) {
                ((C0UUI) obj).a = (List) obj2;
            }
        }).observe(getLifecycleOwner(), new C510420JtF(new ALambdaS908S0100000_24(this, 570)));
    }

    public final void adaptUI() {
        int size;
        List<C1034140cuP> list;
        GeneralNoticeTypeAdapter generalNoticeTypeAdapter = this.adapter;
        if (generalNoticeTypeAdapter != null && (list = generalNoticeTypeAdapter.c) != null) {
            size = ((ArrayList) list).size();
        } else {
            size = 0;
        }
        if (size > this.showAllTypeIvCount) {
            ImageView imageView = this.showAllTypeIv;
            if (imageView != null) {
                imageView.setVisibility(0);
            }
            View view = this.linearGradient;
            if (view != null) {
                view.setVisibility(0);
                return;
            }
            return;
        }
        RecyclerView recyclerView = this.noticeTypeListRv;
        Intrinsics.checkNotNull(recyclerView);
        ViewGroup.LayoutParams layoutParams = recyclerView.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        ((FrameLayout.LayoutParams) layoutParams).rightMargin = 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0056 A[PHI: r0
      0x0056: PHI (r0v2 java.lang.String) = (r0v3 java.lang.String), (r0v13 java.lang.String) binds: [B:17:0x0041, B:24:0x0053] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    @Override // com.ss.android.ugc.aweme.notification.general.view.rips.api.IGeneralNoticeTypeListApi
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.String getSelectedNoticeTypeName() {
        /*
            r6 = this;
            com.ss.android.ugc.aweme.notification.adapter.general.GeneralNoticeTypeAdapter r5 = r6.adapter
            java.lang.String r4 = ""
            if (r5 == 0) goto L43
            X.0cuP r0 = r5.d
            r3 = 2131838357(0x7f114595, float:1.9309935E38)
            if (r0 == 0) goto L46
            java.util.List<X.0cuP> r0 = r5.c
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            int r0 = r0.size()
            if (r0 == 0) goto L46
            java.util.List<X.0cuP> r1 = r5.c
            r0 = 0
            java.lang.Object r0 = kotlin.collections.CollectionsKt.getOrNull(r1, r0)
            X.0cuP r0 = (X.C1034140cuP) r0
            r2 = 0
            if (r0 == 0) goto L44
            int r0 = r0.LIZJ()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
        L2b:
            X.0cuP r0 = r5.d
            if (r0 == 0) goto L37
            int r0 = r0.LIZJ()
            java.lang.Integer r2 = java.lang.Integer.valueOf(r0)
        L37:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r2)
            if (r0 == 0) goto L4b
            java.lang.String r0 = X.C0FEA.LIZ(r3)
        L41:
            if (r0 != 0) goto L56
        L43:
            return r4
        L44:
            r1 = r2
            goto L2b
        L46:
            java.lang.String r0 = X.C0FEA.LIZ(r3)
            goto L41
        L4b:
            X.0cuP r0 = r5.d
            if (r0 == 0) goto L55
            java.lang.String r0 = r0.LIZ()
            if (r0 != 0) goto L56
        L55:
            return r4
        L56:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.notification.general.view.rips.GeneralNoticeTypeListUI.getSelectedNoticeTypeName():java.lang.String");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public GeneralNoticeTypeListUI(InterfaceC1728110uxi ripsContext) {
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        DisplayTiming displayTiming = DisplayTiming.WithFirstFrame;
        super(ripsContext, false, false, TaskPriority.Low, TaskPriority.High, displayTiming);
        this.iGeneralNoticeContentApi$delegate = getInjectionAware().LJI(this, IGeneralNoticeContentApi.class, null);
        this.scaleRatio$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS339S0000000_41.get$arr$(528));
        this.currentTs = System.currentTimeMillis();
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public View onCreateView(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Object obj = getInjectionAware().get(Context.class, null);
        if (!(obj instanceof FragmentActivity)) {
            obj = null;
        }
        Context context = (Context) obj;
        if (context != null) {
            boolean z = C15AJ.LIZ;
            View viewLIZ = C15AJ.LIZ((Activity) context, layoutResource(), new ALambdaS566S0200000_41(parent, this, 79));
            if (viewLIZ != null) {
                return viewLIZ;
            }
        }
        return super.onCreateView(parent);
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onViewCreated(View myView) {
        LinearGradientLeftToRightDraweeView linearGradientLeftToRightDraweeView;
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.LayoutParams layoutParams2;
        ViewGroup.LayoutParams layoutParams3;
        ViewGroup.LayoutParams layoutParams4;
        Intrinsics.checkNotNullParameter(myView, "myView");
        super.onViewCreated(myView);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(myView, R.id.sdj);
        this.showAllTypeIv = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(myView, R.id.x_b_res_0x7f0a9eab);
        this.linearGradient = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(myView, R.id.oum);
        RecyclerView recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(myView, R.id.sdk);
        this.noticeTypeListRv = recyclerView;
        if (recyclerView != null) {
            CenterLayoutManager centerLayoutManager = new CenterLayoutManager(myView.getContext());
            centerLayoutManager.setOrientation(0);
            recyclerView.setLayoutManager(centerLayoutManager);
        }
        if (GeneralNoticeCompactStyleExperiment.LIZ(null)) {
            RecyclerView recyclerView2 = this.noticeTypeListRv;
            if (recyclerView2 != null && (layoutParams4 = recyclerView2.getLayoutParams()) != null) {
                layoutParams4.height = IMViewExtKt.LIZ(56.0f);
            }
            View view = this.linearGradient;
            if (view != null && (layoutParams3 = view.getLayoutParams()) != null) {
                layoutParams3.height = IMViewExtKt.LIZ(56.0f);
            }
            ImageView imageView = this.showAllTypeIv;
            if (imageView != null && (layoutParams2 = imageView.getLayoutParams()) != null) {
                layoutParams2.height = IMViewExtKt.LIZ(56.0f);
            }
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null && (layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams()) != null) {
                layoutParams.height = IMViewExtKt.LIZ(56.0f);
            }
            if (PlatformAbility.LIZIZ.getApplication().isNightMode()) {
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(myView.getContext(), R.color.__res_0x7f060004));
                }
                View view2 = this.linearGradient;
                if ((view2 instanceof LinearGradientLeftToRightDraweeView) && (linearGradientLeftToRightDraweeView = (LinearGradientLeftToRightDraweeView) view2) != null) {
                    linearGradientLeftToRightDraweeView.setEndColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(myView.getContext(), R.color.__res_0x7f060004));
                }
            }
        }
        this.adapter = new GeneralNoticeTypeAdapter(UIType.CAPSULE, new ALambdaS1010S0100000_24(this, 17));
        ImageView imageView2 = this.showAllTypeIv;
        if (imageView2 != null) {
            imageView2.setScaleX(getScaleRatio());
            imageView2.setScaleY(getScaleRatio());
        }
        RecyclerView recyclerView3 = this.noticeTypeListRv;
        if (recyclerView3 != null) {
            final int iLIZ = IMViewExtKt.LIZ(16.0f);
            recyclerView3.addItemDecoration(new RecyclerView.ItemDecoration(iLIZ) { // from class: X.05Sw
                public final int a;

                {
                    this.a = iLIZ;
                }

                @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
                public final void getItemOffsets(Rect outRect, View view3, RecyclerView parent, RecyclerView.State state) {
                    Intrinsics.checkNotNullParameter(outRect, "outRect");
                    Intrinsics.checkNotNullParameter(view3, "view");
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    Intrinsics.checkNotNullParameter(state, "state");
                    if (parent.getChildLayoutPosition(view3) == 0) {
                        int i = this.a;
                        outRect.left = i;
                        outRect.right = i / 4;
                        return;
                    }
                    int childLayoutPosition = parent.getChildLayoutPosition(view3);
                    Intrinsics.checkNotNull(parent.getAdapter());
                    if (childLayoutPosition == r0.getItemCount() - 1) {
                        int i2 = this.a;
                        outRect.left = i2 / 4;
                        outRect.right = i2;
                    } else {
                        int i3 = this.a;
                        outRect.left = i3 / 4;
                        outRect.right = i3 / 4;
                    }
                }
            });
        }
        RecyclerView recyclerView4 = this.noticeTypeListRv;
        if (recyclerView4 != null) {
            recyclerView4.setAdapter(this.adapter);
        }
        ImageView imageView3 = this.showAllTypeIv;
        if (imageView3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView3, new ACListenerS25S0300000_24(imageView3, this, myView, 25));
        }
        observeUIState();
    }
}
