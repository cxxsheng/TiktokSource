package kotlin.jvm.internal;

import X.AbstractC339060DAv;
import X.C0D93;
import X.C0DAP;
import X.C0DE8;
import X.C0DEN;
import X.C0DF7;
import X.C0DFR;
import X.C0DHV;
import X.C0DKJ;
import X.C0DN1;
import X.C327960Cmd;
import X.C328710Cnq;
import X.C328960CoF;
import X.C340250DFk;
import X.InterfaceC327630Cm6;
import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.ec.core.utils.ResourceHelper;
import com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod;
import com.bytedance.android.ec.model.order.ILogClickBuyButtonCallback;
import com.bytedance.android.shopping.anchorv3.dualstream.AnchorV3DualStreamActivity;
import com.bytedance.android.shopping.anchorv3.dualstream.AnchorV3DualStreamFragment;
import com.bytedance.android.shopping.anchorv3.dualstream.adapter.DualStreamAdapter;
import com.bytedance.android.shopping.anchorv4.bottom.AddCartMeta;
import com.bytedance.android.shopping.anchorv4.bottom.SkuComponentComponent;
import com.bytedance.android.shopping.anchorv4.containers.AnchorV4Activity;
import com.bytedance.android.shopping.anchorv4.containers.AnchorV4Fragment;
import com.bytedance.android.shopping.anchorv4.containers.page.BaseProductDetailPage;
import com.bytedance.android.shopping.anchorv4.containers.page.FullScreenProductDetailPage;
import com.bytedance.android.shopping.anchorv4.containers.page.HalfScreenProductDetailPage;
import com.bytedance.android.shopping.anchorv4.dto.elements.ToastElement;
import com.bytedance.android.shopping.anchorv4.nav.controls.TopRightControlsVO;
import com.bytedance.android.shopping.anchorv4.topbanner.TopBannerVO;
import com.bytedance.android.shopping.anchorv4.topnav.TopNavVO;
import com.bytedance.android.shopping.anchorv4.vm.AnchorV4VM;
import com.bytedance.android.shopping.feed.adapter.ProductFeedAdapter;
import com.bytedance.android.shopping.feed.event.FeedProductEventTracker;
import com.bytedance.android.shopping.feed.fragment.ProductFeedContentFragment;
import com.bytedance.android.shopping.feed.resourcecard.frequency.ResourceCardFreqController;
import com.bytedance.android.shopping.inflow.product.ProductFeedFragment;
import com.bytedance.android.shopping.inflow.theme.ThemeFeedFragment;
import com.bytedance.android.shopping.inflow.theme.ui.ThemeFeedCardAdapter;
import com.bytedance.android.shopping.sameproduct.SameProductListFragment;
import com.bytedance.android.shopping.sameproduct.adapter.SameProductListAdapter;
import com.bytedance.android.shopping.searchsimilar.SimilarProductFragment;
import com.bytedance.android.shopping.utils.AnchorV4ToastUtil;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.jedi.arch.IdentitySubscriber;
import com.ss.android.ugc.aweme.R;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.EventBus;
import org.json.JSONObject;

/* loaded from: classes53.dex */
public class ALambdaS995S0100000_7 extends Lambda implements Function3 {
    public final int $t;
    public Object l0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS995S0100000_7(C0DEN c0den, C0DEN<Object> c0den2) {
        super(3);
        this.$t = c0den2;
        this.l0 = c0den;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS995S0100000_7(SkuComponentComponent skuComponentComponent, int i) {
        super(3);
        this.$t = i;
        this.l0 = skuComponentComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS995S0100000_7(AnchorV4Activity anchorV4Activity, int i) {
        super(3);
        this.$t = i;
        this.l0 = anchorV4Activity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS995S0100000_7(AnchorV4Fragment anchorV4Fragment, int i) {
        super(3);
        this.$t = i;
        this.l0 = anchorV4Fragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS995S0100000_7(FullScreenProductDetailPage fullScreenProductDetailPage, int i) {
        super(3);
        this.$t = i;
        this.l0 = fullScreenProductDetailPage;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS995S0100000_7(ProductFeedFragment productFeedFragment, int i) {
        super(3);
        this.$t = i;
        this.l0 = productFeedFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS995S0100000_7(SameProductListFragment sameProductListFragment, int i) {
        super(3);
        this.$t = i;
        this.l0 = sameProductListFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS995S0100000_7(SimilarProductFragment similarProductFragment, int i) {
        super(3);
        this.$t = i;
        this.l0 = similarProductFragment;
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2, obj3);
            case 1:
                return invoke$1(this, obj, obj2, obj3);
            case 2:
                return invoke$2(this, obj, obj2, obj3);
            case 3:
                return invoke$3(this, obj, obj2, obj3);
            case 4:
                return invoke$4(this, obj, obj2, obj3);
            case 5:
                return invoke$5(this, obj, obj2, obj3);
            case 6:
                return invoke$6(this, obj, obj2, obj3);
            case 7:
                return invoke$7(this, obj, obj2, obj3);
            case 8:
                return invoke$8(this, obj, obj2, obj3);
            case 9:
                return invoke$9(this, obj, obj2, obj3);
            case 10:
                return invoke$10(this, obj, obj2, obj3);
            case 11:
                return invoke$11(this, obj, obj2, obj3);
            case 12:
                return invoke$12(this, obj, obj2, obj3);
            case 13:
                return invoke$13(this, obj, obj2, obj3);
            case 14:
                return invoke$14(this, obj, obj2, obj3);
            case 15:
                return invoke$15(this, obj, obj2, obj3);
            case 16:
                return invoke$16(this, obj, obj2, obj3);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return invoke$17(this, obj, obj2, obj3);
            case 18:
                return invoke$18(this, obj, obj2, obj3);
            case 19:
                return invoke$19(this, obj, obj2, obj3);
            case 20:
                return invoke$20(this, obj, obj2, obj3);
            case 21:
                return invoke$21(this, obj, obj2, obj3);
            case MotionEventCompat.AXIS_GAS /* 22 */:
                return invoke$22(this, obj, obj2, obj3);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS995S0100000_7(BaseProductDetailPage baseProductDetailPage, int i) {
        super(3);
        this.$t = i;
        this.l0 = baseProductDetailPage;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS995S0100000_7(AnchorV3DualStreamFragment anchorV3DualStreamFragment, int i) {
        super(3);
        this.$t = i;
        this.l0 = anchorV3DualStreamFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS995S0100000_7(ECBaseBridgeMethod.IReturn iReturn, int i) {
        super(3);
        this.$t = i;
        this.l0 = iReturn;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS995S0100000_7(AbstractC339060DAv abstractC339060DAv, AbstractC339060DAv<Object> abstractC339060DAv2) {
        super(3);
        this.$t = abstractC339060DAv2;
        this.l0 = abstractC339060DAv;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS995S0100000_7(HalfScreenProductDetailPage halfScreenProductDetailPage, int i) {
        super(3);
        this.$t = i;
        this.l0 = halfScreenProductDetailPage;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS995S0100000_7(AnchorV3DualStreamActivity anchorV3DualStreamActivity, int i) {
        super(3);
        this.$t = i;
        this.l0 = anchorV3DualStreamActivity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS995S0100000_7(ThemeFeedFragment themeFeedFragment, int i) {
        super(3);
        this.$t = i;
        this.l0 = themeFeedFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS995S0100000_7(ProductFeedContentFragment productFeedContentFragment, int i) {
        super(3);
        this.$t = i;
        this.l0 = productFeedContentFragment;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS995S0100000_7 aLambdaS995S0100000_7, Object obj, Object obj2, Object obj3) {
        IdentitySubscriber selectSubscribe = (IdentitySubscriber) obj;
        ((Boolean) obj3).booleanValue();
        Intrinsics.checkNotNullParameter(selectSubscribe, "$this$selectSubscribe");
        Intrinsics.checkNotNullParameter((List) obj2, "<unused var>");
        ((SameProductListFragment) aLambdaS995S0100000_7.l0).notifyListChanged();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS995S0100000_7 aLambdaS995S0100000_7, Object obj, Object obj2, Object obj3) {
        IdentitySubscriber selectSubscribe = (IdentitySubscriber) obj;
        Intrinsics.checkNotNullParameter(selectSubscribe, "$this$selectSubscribe");
        ((AnchorV4Fragment) aLambdaS995S0100000_7.l0).getTabBindAndScrollReactComponent().LJJ((TopRightControlsVO) obj2, (TopNavVO) obj3);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS995S0100000_7 aLambdaS995S0100000_7, Object obj, Object obj2, Object obj3) {
        IdentitySubscriber selectSubscribe = (IdentitySubscriber) obj;
        TopBannerVO topBannerVO = (TopBannerVO) obj2;
        C327960Cmd c327960Cmd = (C327960Cmd) obj3;
        Intrinsics.checkNotNullParameter(selectSubscribe, "$this$selectSubscribe");
        if (c327960Cmd != null || topBannerVO != null) {
            ((AnchorV4Fragment) aLambdaS995S0100000_7.l0).getHalfTopBannerComponent().LJJIZ(c327960Cmd, topBannerVO);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS995S0100000_7 aLambdaS995S0100000_7, Object obj, Object obj2, Object obj3) {
        IdentitySubscriber selectSubscribe = (IdentitySubscriber) obj;
        TopRightControlsVO topRightControlsVO = (TopRightControlsVO) obj2;
        TopNavVO topNavVO = (TopNavVO) obj3;
        Intrinsics.checkNotNullParameter(selectSubscribe, "$this$selectSubscribe");
        InterfaceC327630Cm6 interfaceC327630Cm6LJFF = ((BaseProductDetailPage) aLambdaS995S0100000_7.l0).r.LJFF();
        if (interfaceC327630Cm6LJFF != null) {
            interfaceC327630Cm6LJFF.LJJ(topRightControlsVO, topNavVO);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS995S0100000_7 aLambdaS995S0100000_7, Object obj, Object obj2, Object obj3) {
        int iIntValue = ((Number) obj).intValue();
        String str = (String) obj2;
        JSONObject jSONObject = (JSONObject) obj3;
        if (iIntValue == 1) {
            ECBaseBridgeMethod.IReturn iReturn = (ECBaseBridgeMethod.IReturn) aLambdaS995S0100000_7.l0;
            if (jSONObject == null) {
                jSONObject = new JSONObject();
            }
            iReturn.onSuccess(jSONObject);
        } else {
            ((ECBaseBridgeMethod.IReturn) aLambdaS995S0100000_7.l0).onFailed(iIntValue, str);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS995S0100000_7 aLambdaS995S0100000_7, Object obj, Object obj2, Object obj3) {
        DualStreamAdapter dualStreamAdapter;
        IdentitySubscriber selectSubscribe = (IdentitySubscriber) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        boolean zBooleanValue2 = ((Boolean) obj3).booleanValue();
        Intrinsics.checkNotNullParameter(selectSubscribe, "$this$selectSubscribe");
        if (zBooleanValue) {
            DualStreamAdapter dualStreamAdapter2 = ((AnchorV3DualStreamActivity) aLambdaS995S0100000_7.l0).k;
            if (dualStreamAdapter2 != null) {
                dualStreamAdapter2.showLoadMoreLoading();
            }
        } else {
            DualStreamAdapter dualStreamAdapter3 = ((AnchorV3DualStreamActivity) aLambdaS995S0100000_7.l0).k;
            if (dualStreamAdapter3 != null) {
                dualStreamAdapter3.resetLoadMoreState();
            }
            if (!zBooleanValue2 && (dualStreamAdapter = ((AnchorV3DualStreamActivity) aLambdaS995S0100000_7.l0).k) != null) {
                dualStreamAdapter.LLLLLILLIL();
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS995S0100000_7 aLambdaS995S0100000_7, Object obj, Object obj2, Object obj3) {
        IdentitySubscriber selectSubscribe = (IdentitySubscriber) obj;
        Intrinsics.checkNotNullParameter(selectSubscribe, "$this$selectSubscribe");
        C328960CoF.LIZ(((HalfScreenProductDetailPage) aLambdaS995S0100000_7.l0).LJIIIIZZ(), (List) obj2, ((HalfScreenProductDetailPage) aLambdaS995S0100000_7.l0).LJIIIIZZ().pl1().LJFF, (C328710Cnq) obj3, new ALambdaS838S0100000_7((HalfScreenProductDetailPage) aLambdaS995S0100000_7.l0, 336), new ALambdaS838S0100000_7((HalfScreenProductDetailPage) aLambdaS995S0100000_7.l0, 337));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS995S0100000_7 aLambdaS995S0100000_7, Object obj, Object obj2, Object obj3) {
        View view = (View) obj;
        Intrinsics.checkNotNullParameter(view, "view");
        EventBus.getDefault().post(new C340250DFk("forward"));
        C0DEN c0den = (C0DEN) aLambdaS995S0100000_7.l0;
        int i = C0DEN.h;
        c0den.i2(view, (String) obj2, (String) obj3, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS995S0100000_7 aLambdaS995S0100000_7, Object obj, Object obj2, Object obj3) {
        C0DN1 c0dn1;
        IdentitySubscriber selectSubscribe = (IdentitySubscriber) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        boolean zBooleanValue2 = ((Boolean) obj3).booleanValue();
        Intrinsics.checkNotNullParameter(selectSubscribe, "$this$selectSubscribe");
        if (zBooleanValue) {
            C0DN1 c0dn12 = ((ProductFeedFragment) aLambdaS995S0100000_7.l0).f;
            if (c0dn12 != null) {
                c0dn12.showLoadMoreLoading();
            }
        } else {
            C0DN1 c0dn13 = ((ProductFeedFragment) aLambdaS995S0100000_7.l0).f;
            if (c0dn13 != null) {
                c0dn13.resetLoadMoreState();
            }
            if (!zBooleanValue2 && (c0dn1 = ((ProductFeedFragment) aLambdaS995S0100000_7.l0).f) != null) {
                c0dn1.LLLLLILLIL();
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS995S0100000_7 aLambdaS995S0100000_7, Object obj, Object obj2, Object obj3) {
        ThemeFeedCardAdapter themeFeedCardAdapter;
        IdentitySubscriber selectSubscribe = (IdentitySubscriber) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        boolean zBooleanValue2 = ((Boolean) obj3).booleanValue();
        Intrinsics.checkNotNullParameter(selectSubscribe, "$this$selectSubscribe");
        if (zBooleanValue) {
            ThemeFeedCardAdapter themeFeedCardAdapter2 = ((ThemeFeedFragment) aLambdaS995S0100000_7.l0).n;
            if (themeFeedCardAdapter2 != null) {
                themeFeedCardAdapter2.showLoadMoreLoading();
            }
        } else {
            ThemeFeedCardAdapter themeFeedCardAdapter3 = ((ThemeFeedFragment) aLambdaS995S0100000_7.l0).n;
            if (themeFeedCardAdapter3 != null) {
                themeFeedCardAdapter3.resetLoadMoreState();
            }
            if (!zBooleanValue2 && (themeFeedCardAdapter = ((ThemeFeedFragment) aLambdaS995S0100000_7.l0).n) != null) {
                themeFeedCardAdapter.LLLLLILLIL();
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS995S0100000_7 aLambdaS995S0100000_7, Object obj, Object obj2, Object obj3) {
        IdentitySubscriber selectSubscribe = (IdentitySubscriber) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        boolean zBooleanValue2 = ((Boolean) obj3).booleanValue();
        Intrinsics.checkNotNullParameter(selectSubscribe, "$this$selectSubscribe");
        if (zBooleanValue || zBooleanValue2) {
            ((SameProductListFragment) aLambdaS995S0100000_7.l0).notifyListChanged();
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [X.0DAw] */
    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS995S0100000_7 aLambdaS995S0100000_7, Object obj, Object obj2, Object obj3) {
        C0DE8 c0de8 = (C0DE8) obj;
        final int iIntValue = ((Number) obj2).intValue();
        final View view = (View) obj3;
        Intrinsics.checkNotNullParameter(view, "view");
        FragmentActivity activity = ((AbstractC339060DAv) aLambdaS995S0100000_7.l0).a.getActivity();
        if (activity != null) {
            final AbstractC339060DAv abstractC339060DAv = (AbstractC339060DAv) aLambdaS995S0100000_7.l0;
            C0DAP.LIZ(activity, abstractC339060DAv.i2(), view, c0de8, new ILogClickBuyButtonCallback(abstractC339060DAv, view, iIntValue) { // from class: X.0DAw
                public final /* synthetic */ AbstractC339060DAv<Object> a;
                public final /* synthetic */ View b;

                @Override // com.bytedance.android.ec.model.order.ILogClickBuyButtonCallback
                public final void logWhenClickBuyButton(String enterPageType, boolean z, Map<String, String> map) {
                    Intrinsics.checkNotNullParameter(enterPageType, "enterPageType");
                    this.a.k2(this.b);
                }
            });
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS995S0100000_7 aLambdaS995S0100000_7, Object obj, Object obj2, Object obj3) {
        DualStreamAdapter dualStreamAdapter;
        IdentitySubscriber selectSubscribe = (IdentitySubscriber) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        boolean zBooleanValue2 = ((Boolean) obj3).booleanValue();
        Intrinsics.checkNotNullParameter(selectSubscribe, "$this$selectSubscribe");
        if (zBooleanValue) {
            DualStreamAdapter dualStreamAdapter2 = ((AnchorV3DualStreamFragment) aLambdaS995S0100000_7.l0).f7028m;
            if (dualStreamAdapter2 != null) {
                dualStreamAdapter2.showLoadMoreLoading();
            }
        } else {
            DualStreamAdapter dualStreamAdapter3 = ((AnchorV3DualStreamFragment) aLambdaS995S0100000_7.l0).f7028m;
            if (dualStreamAdapter3 != null) {
                dualStreamAdapter3.resetLoadMoreState();
            }
            if (!zBooleanValue2 && (dualStreamAdapter = ((AnchorV3DualStreamFragment) aLambdaS995S0100000_7.l0).f7028m) != null) {
                dualStreamAdapter.LLLLLILLIL();
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS995S0100000_7 aLambdaS995S0100000_7, Object obj, Object obj2, Object obj3) {
        IdentitySubscriber selectSubscribe = (IdentitySubscriber) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        boolean zBooleanValue2 = ((Boolean) obj3).booleanValue();
        Intrinsics.checkNotNullParameter(selectSubscribe, "$this$selectSubscribe");
        if (zBooleanValue && zBooleanValue2) {
            LinearLayout linearLayout = ((SimilarProductFragment) aLambdaS995S0100000_7.l0).initializeLoadingContainer;
            if (linearLayout != null) {
                linearLayout.setVisibility(8);
            }
            RelativeLayout relativeLayout = ((SimilarProductFragment) aLambdaS995S0100000_7.l0).similarProductContainer;
            if (relativeLayout != null) {
                relativeLayout.setVisibility(8);
            }
            LinearLayout linearLayout2 = ((SimilarProductFragment) aLambdaS995S0100000_7.l0).noResultContainer;
            if (linearLayout2 != null) {
                linearLayout2.setVisibility(0);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS995S0100000_7 aLambdaS995S0100000_7, Object obj, Object obj2, Object obj3) {
        C0DKJ c0dkj;
        IdentitySubscriber selectSubscribe = (IdentitySubscriber) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        boolean zBooleanValue2 = ((Boolean) obj3).booleanValue();
        Intrinsics.checkNotNullParameter(selectSubscribe, "$this$selectSubscribe");
        if (zBooleanValue) {
            C0DKJ c0dkj2 = ((SimilarProductFragment) aLambdaS995S0100000_7.l0).productCardAdapter;
            if (c0dkj2 != null) {
                c0dkj2.showLoadMoreLoading();
            }
        } else {
            C0DKJ c0dkj3 = ((SimilarProductFragment) aLambdaS995S0100000_7.l0).productCardAdapter;
            if (c0dkj3 != null) {
                c0dkj3.resetLoadMoreState();
            }
            if (!zBooleanValue2 && (c0dkj = ((SimilarProductFragment) aLambdaS995S0100000_7.l0).productCardAdapter) != null) {
                c0dkj.LLLLLILLIL();
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS995S0100000_7 aLambdaS995S0100000_7, Object obj, Object obj2, Object obj3) {
        IdentitySubscriber selectSubscribe = (IdentitySubscriber) obj;
        List list = (List) obj2;
        Intrinsics.checkNotNullParameter(selectSubscribe, "$this$selectSubscribe");
        C328960CoF.LIZ(((AnchorV4Activity) aLambdaS995S0100000_7.l0).h4(), list, true, (C328710Cnq) obj3, null, new ALambdaS838S0100000_7((AnchorV4Activity) aLambdaS995S0100000_7.l0, 295));
        C328960CoF c328960CoF = C328960CoF.LIZ;
        AnchorV4VM anchorV4VMH4 = ((AnchorV4Activity) aLambdaS995S0100000_7.l0).h4();
        AnchorV4Activity anchorV4Activity = (AnchorV4Activity) aLambdaS995S0100000_7.l0;
        AnchorV4VM anchorV4VMH42 = anchorV4Activity.h4();
        c328960CoF.getClass();
        C328960CoF.LIZIZ(anchorV4VMH4, list, anchorV4Activity, anchorV4VMH42);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS995S0100000_7 aLambdaS995S0100000_7, Object obj, Object obj2, Object obj3) {
        IdentitySubscriber selectSubscribe = (IdentitySubscriber) obj;
        Intrinsics.checkNotNullParameter(selectSubscribe, "$this$selectSubscribe");
        C328960CoF.LIZ(((AnchorV4Fragment) aLambdaS995S0100000_7.l0).getViewModel(), (List) obj2, ((AnchorV4Fragment) aLambdaS995S0100000_7.l0).getViewModel().pl1().LJFF, (C328710Cnq) obj3, new ALambdaS838S0100000_7((AnchorV4Fragment) aLambdaS995S0100000_7.l0, 306), new ALambdaS838S0100000_7((AnchorV4Fragment) aLambdaS995S0100000_7.l0, 307));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS995S0100000_7 aLambdaS995S0100000_7, Object obj, Object obj2, Object obj3) {
        List<C0DE8> list;
        ProductFeedAdapter productFeedAdapter;
        IdentitySubscriber selectSubscribe = (IdentitySubscriber) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        boolean zBooleanValue2 = ((Boolean) obj3).booleanValue();
        Intrinsics.checkNotNullParameter(selectSubscribe, "$this$selectSubscribe");
        if (zBooleanValue) {
            ProductFeedAdapter productFeedAdapter2 = ((ProductFeedContentFragment) aLambdaS995S0100000_7.l0).f7116m;
            if (productFeedAdapter2 != null) {
                productFeedAdapter2.showLoadMoreLoading();
            }
        } else {
            ProductFeedAdapter productFeedAdapter3 = ((ProductFeedContentFragment) aLambdaS995S0100000_7.l0).f7116m;
            if (productFeedAdapter3 != null) {
                productFeedAdapter3.resetLoadMoreState();
            }
            if (!zBooleanValue2) {
                ProductFeedAdapter productFeedAdapter4 = ((ProductFeedContentFragment) aLambdaS995S0100000_7.l0).f7116m;
                if (productFeedAdapter4 != null) {
                    productFeedAdapter4.LLLLIL();
                }
                C0DF7 c0df7 = ((ProductFeedContentFragment) aLambdaS995S0100000_7.l0).r;
                if (c0df7 != null && (list = c0df7.LJFF) != null && list.isEmpty() && (productFeedAdapter = ((ProductFeedContentFragment) aLambdaS995S0100000_7.l0).f7116m) != null) {
                    productFeedAdapter.setShowFooter(false);
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS995S0100000_7 aLambdaS995S0100000_7, Object obj, Object obj2, Object obj3) {
        IdentitySubscriber selectSubscribe = (IdentitySubscriber) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        boolean zBooleanValue2 = ((Boolean) obj3).booleanValue();
        Intrinsics.checkNotNullParameter(selectSubscribe, "$this$selectSubscribe");
        if (zBooleanValue) {
            SameProductListAdapter sameProductListAdapter = ((SameProductListFragment) aLambdaS995S0100000_7.l0).sameProductAdapter;
            if (sameProductListAdapter != null) {
                sameProductListAdapter.showLoadMoreLoading();
            }
        } else {
            SameProductListAdapter sameProductListAdapter2 = ((SameProductListFragment) aLambdaS995S0100000_7.l0).sameProductAdapter;
            if (sameProductListAdapter2 != null) {
                sameProductListAdapter2.resetLoadMoreState();
            }
        }
        selectSubscribe.withState(((SameProductListFragment) aLambdaS995S0100000_7.l0).getViewModel(), new ALambdaS78S0110000_7(zBooleanValue2, (SameProductListFragment) aLambdaS995S0100000_7.l0, 8));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS995S0100000_7 aLambdaS995S0100000_7, Object obj, Object obj2, Object obj3) {
        IdentitySubscriber selectSubscribe = (IdentitySubscriber) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        boolean zBooleanValue2 = ((Boolean) obj3).booleanValue();
        Intrinsics.checkNotNullParameter(selectSubscribe, "$this$selectSubscribe");
        if (zBooleanValue) {
            if (zBooleanValue2) {
                RelativeLayout relativeLayout = ((SimilarProductFragment) aLambdaS995S0100000_7.l0).similarProductContainer;
                if (relativeLayout != null) {
                    relativeLayout.setVisibility(8);
                }
                LinearLayout linearLayout = ((SimilarProductFragment) aLambdaS995S0100000_7.l0).initializeLoadingContainer;
                if (linearLayout != null) {
                    linearLayout.setVisibility(8);
                }
                LinearLayout linearLayout2 = ((SimilarProductFragment) aLambdaS995S0100000_7.l0).netErrorContainer;
                if (linearLayout2 != null) {
                    linearLayout2.setVisibility(0);
                }
            } else {
                Context context = ((SimilarProductFragment) aLambdaS995S0100000_7.l0).getContext();
                if (context != null) {
                    UIUtils.displayToast(context, ResourceHelper.Companion.getString(context, R.string.__res_0x7f1118ab, new Object[0]));
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS995S0100000_7 aLambdaS995S0100000_7, Object obj, Object obj2, Object obj3) {
        ToastElement addCartToast;
        ((Number) obj3).longValue();
        Intrinsics.checkNotNullParameter((String) obj, "<unused var>");
        Intrinsics.checkNotNullParameter((String) obj2, "<unused var>");
        AddCartMeta addCartMeta = ((SkuComponentComponent) aLambdaS995S0100000_7.l0).LIZLLL.getAddCartMeta();
        if (addCartMeta != null && addCartMeta.getAddCartAnimationStyle() == 0) {
            AnchorV4ToastUtil anchorV4ToastUtil = AnchorV4ToastUtil.LIZ;
            SkuComponentComponent skuComponentComponent = (SkuComponentComponent) aLambdaS995S0100000_7.l0;
            Activity activity = skuComponentComponent.LIZ;
            AddCartMeta addCartMeta2 = skuComponentComponent.LIZLLL.getAddCartMeta();
            if (addCartMeta2 != null) {
                addCartToast = addCartMeta2.getAddCartToast();
            } else {
                addCartToast = null;
            }
            SkuComponentComponent skuComponentComponent2 = (SkuComponentComponent) aLambdaS995S0100000_7.l0;
            AnchorV4ToastUtil.LIZ(anchorV4ToastUtil, activity, addCartToast, skuComponentComponent2.LJ, new ALambdaS838S0100000_7(skuComponentComponent2, 229), 8);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS995S0100000_7 aLambdaS995S0100000_7, Object obj, Object obj2, Object obj3) {
        IdentitySubscriber selectSubscribe = (IdentitySubscriber) obj;
        List list = (List) obj2;
        Intrinsics.checkNotNullParameter(selectSubscribe, "$this$selectSubscribe");
        C328960CoF.LIZ(((FullScreenProductDetailPage) aLambdaS995S0100000_7.l0).LJIIIIZZ(), list, true, (C328710Cnq) obj3, null, new ALambdaS838S0100000_7((FullScreenProductDetailPage) aLambdaS995S0100000_7.l0, 334));
        C328960CoF c328960CoF = C328960CoF.LIZ;
        AnchorV4VM anchorV4VMLJIIIIZZ = ((FullScreenProductDetailPage) aLambdaS995S0100000_7.l0).LJIIIIZZ();
        FullScreenProductDetailPage fullScreenProductDetailPage = (FullScreenProductDetailPage) aLambdaS995S0100000_7.l0;
        FragmentActivity fragmentActivity = fullScreenProductDetailPage.b;
        AnchorV4VM anchorV4VMLJIIIIZZ2 = fullScreenProductDetailPage.LJIIIIZZ();
        c328960CoF.getClass();
        C328960CoF.LIZIZ(anchorV4VMLJIIIIZZ, list, fragmentActivity, anchorV4VMLJIIIIZZ2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS995S0100000_7 aLambdaS995S0100000_7, Object obj, Object obj2, Object obj3) {
        int iLJIIL;
        C0DHV c0dhvLJIIIIZZ;
        IdentitySubscriber selectSubscribe = (IdentitySubscriber) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        int iIntValue = ((Number) obj3).intValue();
        Intrinsics.checkNotNullParameter(selectSubscribe, "$this$selectSubscribe");
        if (zBooleanValue) {
            C0DF7 c0df7 = ((ProductFeedContentFragment) aLambdaS995S0100000_7.l0).r;
            if (c0df7 != null) {
                for (C0DE8 c0de8 : c0df7.LIZIZ.f7121J) {
                    Lazy lazy = ResourceCardFreqController.LIZ;
                    if (ResourceCardFreqController.LIZ(c0de8.LJIIIIZZ())) {
                        C0DHV c0dhvLJIIIIZZ2 = c0de8.LJIIIIZZ();
                        int iLJIIZILJ = -1;
                        if (c0dhvLJIIIIZZ2 != null) {
                            iLJIIL = c0dhvLJIIIIZZ2.LJIIL();
                        } else {
                            iLJIIL = -1;
                        }
                        if (iLJIIL > c0df7.LIZLLL && iLJIIL < c0df7.LJFF.size()) {
                            C0DE8 c0de82 = (C0DE8) CollectionsKt___CollectionsKt.getOrNull(c0df7.LJFF, iLJIIL);
                            if (c0de82 != null && (c0dhvLJIIIIZZ = c0de82.LJIIIIZZ()) != null && c0dhvLJIIIIZZ.LIZIZ == 1001) {
                                int i = iLJIIL + 1;
                                if (i < c0df7.LJFF.size()) {
                                    c0df7.LJFF.add(i, c0de8);
                                }
                            } else {
                                c0df7.LJFF.add(iLJIIL, c0de8);
                            }
                        } else {
                            FeedProductEventTracker feedProductEventTracker = FeedProductEventTracker.LIZ;
                            Context context = c0df7.LIZ;
                            C0DHV c0dhvLJIIIIZZ3 = c0de8.LJIIIIZZ();
                            if (c0dhvLJIIIIZZ3 != null) {
                                iLJIIZILJ = c0dhvLJIIIIZZ3.LJIIZILJ();
                            }
                            feedProductEventTracker.getClass();
                            C0DFR c0dfr = new C0DFR();
                            c0dfr.a = Integer.valueOf(iLJIIL);
                            c0dfr.b = Integer.valueOf(iLJIIZILJ);
                            C0D93.LIZJ(c0dfr, context, null);
                        }
                    }
                }
            }
            ((ProductFeedContentFragment) aLambdaS995S0100000_7.l0).notifyListChanged();
            if (iIntValue > 0) {
                ((ProductFeedContentFragment) aLambdaS995S0100000_7.l0).z.LIZ(iIntValue + 1);
            }
        }
        return Unit.INSTANCE;
    }
}
