package com.ss.android.ugc.aweme.commerce.sdk.mall.categotytab.channel.follow.component;

import X.C0N6F;
import X.C0N6H;
import X.C0N6J;
import X.C0N6L;
import X.C0O4K;
import X.C589700Mxp;
import X.C590460Mz3;
import android.content.Context;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.lifecycle.LifecycleOwnerKt;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.hybrid.card.api.ECLynxCardErrorType;
import com.bytedance.android.ec.hybrid.card.api.ECLynxLoadParam;
import com.bytedance.android.ec.hybrid.card.impl.ECLynxCard;
import com.bytedance.android.ec.hybrid.list.util.CommonUtilKt;
import com.bytedance.android.ec.hybrid.list.view.ECHybridListContainer;
import com.bytedance.android.shopping.mall.homepage.card.common.ECRoundedFrameLayout;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.android.material.appbar.AppBarLayout;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.commerce.sdk.mall.abs.MallBaseViewComponent;
import com.ss.android.ugc.aweme.commerce.sdk.mall.abs.MallPageState;
import com.ss.android.ugc.aweme.commerce.sdk.mall.categotytab.channel.follow.MallFollowContext;
import com.ss.android.ugc.aweme.commerce.sdk.mall.categotytab.channel.follow.component.MallFollowSkylightComponent;
import com.ss.android.ugc.aweme.commerce.sdk.mall.categotytab.channel.follow.data.SkylightCard;
import com.ss.android.ugc.aweme.commerce.sdk.mall.categotytab.channel.follow.view.FollowFeedListContainer;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.concurrent.CancellationException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Job;
import t.TimonTransmit;

/* loaded from: classes7.dex */
public final class MallFollowSkylightComponent extends MallBaseViewComponent<C0N6L, MallFollowContext> {

    /* renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ Collection f9095m;
    public AppBarLayout d;
    public ECHybridListContainer e;
    public FrameLayout f;
    public ECLynxCard g;
    public SkylightCard h;
    public Job i;
    public Boolean j;
    public final C0N6F k = new C0N6F(this);
    public final C0N6H l = new C0N6J() { // from class: X.0N6H
        @Override // X.C0N6J
        public final void LIZ() {
            ECRoundedFrameLayout eCRoundedFrameLayout;
            FollowFeedListContainer followFeedListContainer;
            MallFollowSkylightComponent mallFollowSkylightComponent = this.LIZ;
            FrameLayout frameLayout = mallFollowSkylightComponent.f;
            if (frameLayout instanceof ECRoundedFrameLayout) {
                eCRoundedFrameLayout = (ECRoundedFrameLayout) frameLayout;
            } else {
                eCRoundedFrameLayout = null;
            }
            ECHybridListContainer eCHybridListContainer = mallFollowSkylightComponent.e;
            if (eCHybridListContainer instanceof FollowFeedListContainer) {
                followFeedListContainer = (FollowFeedListContainer) eCHybridListContainer;
            } else {
                followFeedListContainer = null;
            }
            mallFollowSkylightComponent.LJII(eCRoundedFrameLayout, followFeedListContainer, null);
        }
    };

    static {
        ArrayList arrayList = new ArrayList(4);
        f9095m = arrayList;
        arrayList.add(new C0O4K(201, 0, MallPageState.ON_CREATE, false, "onCreate"));
        arrayList.add(new C0O4K(202, 0, MallPageState.ON_VIEW_CREATED, false, "onViewCreated"));
        arrayList.add(new C0O4K(203, 0, MallPageState.VISIBILITY_CHANGED, false, "onPageVisibilityChanged"));
        arrayList.add(new C0O4K(204, 0, MallPageState.ON_DESTROY, false, "onDestroy"));
    }

    @Override // com.ss.android.ugc.aweme.commerce.sdk.mall.abs.MallBaseComponent, X.C0O4J
    public final Collection<C0O4K<MallPageState>> getComponentMessages() {
        return f9095m;
    }

    @Override // com.ss.android.ugc.aweme.commerce.sdk.mall.abs.MallBaseComponent, X.C0O4J
    public final String key() {
        return "MallFollowSkylightComponent";
    }

    public final void LJFF() {
        Job job = this.i;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.i = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(LIZJ()), null, null, new MallFollowSkylightComponent$launchRefreshJob$1(this, null), 3, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.commerce.sdk.mall.abs.MallBaseViewComponent, X.InterfaceC202376140l
    public final View LJJJIL(ViewGroup parent) {
        String lynxSchema;
        Intrinsics.checkNotNullParameter(parent, "parent");
        this.d = (AppBarLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.pv);
        this.f = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.i1p);
        this.e = (ECHybridListContainer) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.wom);
        SkylightCard value = ((C0N6L) getViewModel()).f.getValue();
        String lynxData = null;
        if (value != null) {
            lynxSchema = value.getLynxSchema();
        } else {
            lynxSchema = null;
        }
        SkylightCard value2 = ((C0N6L) getViewModel()).f.getValue();
        if (value2 != null) {
            lynxData = value2.getLynxData();
        }
        LJI(lynxSchema, lynxData, this.f);
        return parent;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0070  */
    @Override // com.ss.android.ugc.aweme.commerce.sdk.mall.abs.MallBaseComponent
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJ(int r14, android.os.Bundle r15, X.C039G r16) {
        /*
            Method dump skipped, instructions count: 228
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commerce.sdk.mall.categotytab.channel.follow.component.MallFollowSkylightComponent.LJ(int, android.os.Bundle, X.039G):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJI(String str, String str2, FrameLayout frameLayout) {
        if (this.g == null && str != null && str.length() != 0 && str2 != null && str2.length() != 0 && frameLayout != null) {
            this.g = new ECLynxCard();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            if (((C0N6L) getViewModel()).b) {
                linkedHashMap.put("isCacheData", 1);
            }
            Context context = frameLayout.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            ECLynxLoadParam.Builder builder = new ECLynxLoadParam.Builder(context, LIZJ().getLifecycle(), frameLayout, str);
            builder.initData(str2);
            builder.appendInitData(linkedHashMap);
            builder.pageName(((C0N6L) getViewModel()).a);
            builder.timeoutThreshold(ImSdkSlowDbOpCostLimitSettings.DEFAULT);
            builder.addConsumerBehavior(CommonUtilKt.behaviorBySchema(str));
            builder.rootGlobalProps(((MallFollowContext) LIZLLL()).LJIIJ);
            builder.LJIJI = C589700Mxp.LJII();
            final ECLynxCard eCLynxCard = this.g;
            builder.lifecycle(new C590460Mz3(eCLynxCard) { // from class: X.0N6E
                @Override // X.C590460Mz3, com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
                public final void onFirstScreen() {
                    super.onFirstScreen();
                    C02GW.LIZIZ("MallFollowSkylightComponent", "mallFollowSkylight onFirstScreen");
                }

                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Removed duplicated region for block: B:14:0x0049  */
                @Override // X.C590460Mz3, com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void onTimingSetup(java.util.Map<java.lang.String, ? extends java.lang.Object> r12) {
                    /*
                        r11 = this;
                        super.onTimingSetup(r12)
                        java.lang.String r1 = "MallFollowSkylightComponent"
                        java.lang.String r0 = "mallFollowSkylight onTimingSetup"
                        X.C02GW.LIZIZ(r1, r0)
                        com.ss.android.ugc.aweme.commerce.sdk.mall.categotytab.channel.follow.component.MallFollowSkylightComponent r0 = r11.d
                        X.0Mmt r0 = r0.LIZLLL()
                        com.ss.android.ugc.aweme.commerce.sdk.mall.categotytab.channel.follow.MallFollowContext r0 = (com.ss.android.ugc.aweme.commerce.sdk.mall.categotytab.channel.follow.MallFollowContext) r0
                        boolean r2 = r0.LIZIZ()
                        com.ss.android.ugc.aweme.commerce.sdk.mall.categotytab.channel.follow.component.MallFollowSkylightComponent r0 = r11.d
                        com.bytedance.android.ec.hybrid.card.impl.ECLynxCard r1 = r0.g
                        r6 = 0
                        if (r1 == 0) goto L3d
                        java.lang.String r3 = "page"
                        java.lang.String r4 = "other"
                        com.ss.android.ugc.aweme.commerce.sdk.mall.categotytab.channel.follow.data.SkylightCard r0 = r0.h
                        if (r0 == 0) goto L49
                        boolean r0 = r0.isFirstShow()
                        r5 = 1
                        if (r0 != r5) goto L49
                    L2c:
                        com.ss.android.ugc.aweme.commerce.sdk.mall.categotytab.channel.follow.component.MallFollowSkylightComponent r0 = r11.d
                        androidx.lifecycle.ViewModel r0 = r0.getViewModel()
                        X.0N6L r0 = (X.C0N6L) r0
                        boolean r7 = r0.b
                        r10 = 208(0xd0, float:2.91E-43)
                        r8 = r6
                        r9 = r6
                        com.bytedance.android.ec.hybrid.card.impl.ECLynxCard.LJII(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
                    L3d:
                        if (r2 == 0) goto L48
                        com.ss.android.ugc.aweme.commerce.sdk.mall.categotytab.channel.follow.component.MallFollowSkylightComponent r0 = r11.d
                        com.ss.android.ugc.aweme.commerce.sdk.mall.categotytab.channel.follow.data.SkylightCard r0 = r0.h
                        if (r0 == 0) goto L48
                        r0.setFirstShow(r6)
                    L48:
                        return
                    L49:
                        r5 = 0
                        goto L2c
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C0N6E.onTimingSetup(java.util.Map):void");
                }

                @Override // X.C590460Mz3, com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
                public final void onLoadFailed(ECLynxCardErrorType type, Integer num, String str3) {
                    Intrinsics.checkNotNullParameter(type, "type");
                    super.onLoadFailed(type, num, str3);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("mallFollowSkylight onLoadFailed, type:");
                    sb.append(type);
                    sb.append(" code:");
                    sb.append(num);
                    sb.append(" msg:");
                    sb.append(str3);
                    C02GW.LIZ("MallFollowSkylightComponent", StringBuilderCache.release(sb));
                }
            });
            builder.sceneID(((MallFollowContext) LIZLLL()).LIZLLL);
            builder.LJJI = 51004;
            ECLynxCard eCLynxCard2 = this.g;
            if (eCLynxCard2 != null) {
                eCLynxCard2.load(builder.build());
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJII(final ECRoundedFrameLayout eCRoundedFrameLayout, FollowFeedListContainer followFeedListContainer, Integer num) {
        int height;
        boolean z;
        if (eCRoundedFrameLayout != null && followFeedListContainer != null) {
            boolean zLIZ = ((MallFollowContext) LIZLLL()).LIZ();
            if (num != null) {
                height = num.intValue();
            } else {
                height = eCRoundedFrameLayout.getHeight();
            }
            if (height > 0 && zLIZ) {
                z = false;
            } else {
                z = true;
            }
            if (Intrinsics.areEqual(this.j, Boolean.valueOf(z))) {
                return;
            }
            Boolean boolValueOf = Boolean.valueOf(z);
            this.j = boolValueOf;
            if (Intrinsics.areEqual(boolValueOf, Boolean.FALSE)) {
                followFeedListContainer.setRadius(0.0f);
                float fRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                eCRoundedFrameLayout.LIZ(fRoundToInt, fRoundToInt, 0.0f, 0.0f);
                eCRoundedFrameLayout.setBackgroundColor(-1);
                TimonTransmit.android_view_View_post(eCRoundedFrameLayout, new Runnable() { // from class: X.085C
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        LinearLayout.LayoutParams layoutParams;
                        ViewGroup.LayoutParams layoutParams2 = eCRoundedFrameLayout.getLayoutParams();
                        if ((layoutParams2 instanceof AppBarLayout.LayoutParams) && (layoutParams = (LinearLayout.LayoutParams) layoutParams2) != null) {
                            layoutParams.topMargin = 0;
                        }
                        ECRoundedFrameLayout eCRoundedFrameLayout2 = eCRoundedFrameLayout;
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(eCRoundedFrameLayout2, eCRoundedFrameLayout2.getLayoutParams());
                    }
                });
                return;
            }
            float fRoundToInt2 = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            followFeedListContainer.e = fRoundToInt2;
            followFeedListContainer.f = fRoundToInt2;
            followFeedListContainer.g = 0.0f;
            followFeedListContainer.h = 0.0f;
            followFeedListContainer.LIZIZ();
            followFeedListContainer.invalidate();
            eCRoundedFrameLayout.LIZ(0.0f, 0.0f, 0.0f, 0.0f);
            eCRoundedFrameLayout.setBackground(null);
            TimonTransmit.android_view_View_post(eCRoundedFrameLayout, new Runnable() { // from class: X.085B
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    LinearLayout.LayoutParams layoutParams;
                    ViewGroup.LayoutParams layoutParams2 = eCRoundedFrameLayout.getLayoutParams();
                    if ((layoutParams2 instanceof AppBarLayout.LayoutParams) && (layoutParams = (LinearLayout.LayoutParams) layoutParams2) != null) {
                        layoutParams.topMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, -5, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    }
                    ECRoundedFrameLayout eCRoundedFrameLayout2 = eCRoundedFrameLayout;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(eCRoundedFrameLayout2, eCRoundedFrameLayout2.getLayoutParams());
                }
            });
        }
    }
}
