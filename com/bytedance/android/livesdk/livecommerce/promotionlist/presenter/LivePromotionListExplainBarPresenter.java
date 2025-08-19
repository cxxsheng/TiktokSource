package com.bytedance.android.livesdk.livecommerce.promotionlist.presenter;

import X.AbstractC2345521Gkt;
import X.C0OP6;
import X.C0OXX;
import X.C1365450lWm;
import X.C1G2J;
import X.C2330211G3c;
import X.C2344631GjS;
import X.C506090JmG;
import android.view.View;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.Fragment;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.android.bst.api.BstItemBuilder;
import com.bytedance.android.bst.api.BstSDK;
import com.bytedance.android.btm.api.model.BtmModel;
import com.bytedance.android.ec.common.api.jump.model.PromotionParams;
import com.bytedance.android.ec.core.utils.BtmUtilsKt;
import com.bytedance.android.ec.core.utils.ECQuickUtilKt;
import com.bytedance.android.ec.core.widget.ECHotAtmosphereView;
import com.bytedance.android.ec.core.widget.IHotAtmosphereViewCallback;
import com.bytedance.android.ec.core.widget.price.PriceView;
import com.bytedance.android.ec.model.promotion.ECUIPromotion;
import com.bytedance.android.ec.model.response.ECHotAtmosphere;
import com.bytedance.android.livesdk.livecommerce.room.controller.ControllerCenter;
import com.bytedance.android.livesdk.livecommerce.room.widgets.anim.BottomRightAnimController;
import com.bytedance.android.livesdk.livecommerce.utils.LiveBstReport;
import com.bytedance.android.livesdk.livecommerce.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.ui.ec.widget.button.ECButton;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS427S0000000_14;
import kotlin.jvm.internal.ALambdaS487S0200000_14;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.ALambdaS898S0100000_14;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes7.dex */
public final class LivePromotionListExplainBarPresenter extends AbstractC2345521Gkt {
    public static final /* synthetic */ int j = 0;
    public final ECUIPromotion.HotAtmosphereState e;
    public String f;
    public final BottomRightAnimController g;
    public final Lazy h;
    public final Lazy i;

    @Override // X.AbstractC2345521Gkt, com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public final void onUnBind() {
        super.onUnBind();
        LLJZIJLIL();
        this.g.onDestroy();
    }

    public final void LLJZIJLIL() {
        this.e.reset();
        ECHotAtmosphereView eCHotAtmosphereView = (ECHotAtmosphereView) getQuery().find(R.id.te1).view();
        if (eCHotAtmosphereView != null) {
            eCHotAtmosphereView.resetState();
        }
    }

    public final void LLJZ() {
        View view = getQuery().view();
        if (view != null) {
            Object tag = view.getTag(R.id.gza);
            Boolean bool = Boolean.FALSE;
            if (Intrinsics.areEqual(tag, bool)) {
                return;
            }
            view.setTag(R.id.gza, bool);
            C1365450lWm.LJ(view, new ALambdaS487S0200000_14(this, view, 36));
        }
    }

    @Override // X.AbstractC2345521Gkt
    public final void LLJL() {
        LottieAnimationView lottieAnimationView = (LottieAnimationView) getQuery().find(R.id.p___res_0x7f0a6bed).view();
        if (lottieAnimationView != null) {
            lottieAnimationView.setAnimation("live_music_wave_icon_normal.json");
            lottieAnimationView.playAnimation();
            lottieAnimationView.loop(true);
        }
        final ECHotAtmosphereView eCHotAtmosphereView = (ECHotAtmosphereView) getQuery().find(R.id.te1).view();
        if (eCHotAtmosphereView != null) {
            eCHotAtmosphereView.LJ(false, false, new C1G2J(16.0f, 16.0f, 8, 12, 8, true, new float[]{0.0f, 0.6f, 0.8f}, new float[]{8.0f, 8.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f}, 0.0f, null, false, false));
            eCHotAtmosphereView.setCallback(new IHotAtmosphereViewCallback() { // from class: X.0ORH
                @Override // com.bytedance.android.ec.core.widget.IHotAtmosphereViewCallback
                public final void LIZ(ECHotAtmosphere eCHotAtmosphere) {
                }

                @Override // com.bytedance.android.ec.core.widget.IHotAtmosphereViewCallback
                public final void onSwitchType(ECHotAtmosphere eCHotAtmosphere) {
                }

                @Override // com.bytedance.android.ec.core.widget.IHotAtmosphereViewCallback
                public final void onAtmosphereStartHide() {
                    IHotAtmosphereViewCallback.DefaultImpls.onAtmosphereStartHide(this);
                }

                @Override // com.bytedance.android.ec.core.widget.IHotAtmosphereViewCallback
                public final void onDetachedFromWindow() {
                    eCHotAtmosphereView.cancelAnimation();
                }

                @Override // com.bytedance.android.ec.core.widget.IHotAtmosphereViewCallback
                public final void onAttachedToWindow() {
                    IHotAtmosphereViewCallback.DefaultImpls.onAttachedToWindow(this);
                    eCHotAtmosphereView.setVisibleToUser(true, true);
                }

                @Override // com.bytedance.android.ec.core.widget.IHotAtmosphereViewCallback
                public final void onFold() {
                    if (ViewCompat.isAttachedToWindow(eCHotAtmosphereView)) {
                        this.e.isFold = true;
                    }
                }
            });
        }
        PriceView priceView = (PriceView) getQuery().find(R.id.u_a_res_0x7f0a8b38).view();
        if (priceView != null) {
            priceView.setMaxWidth(UtilityKotlinExtentionsKt.LIZIZ(100));
        }
        C2330211G3c.LIZJ(LLJJL(), ECQuickUtilKt.lifecycleOwnerSafe(getQContext()), Reflection.getOrCreateKotlinClass(C2344631GjS.class), new ALambdaS898S0100000_14(this, 151));
        LLJJL().R.g.observe(ECQuickUtilKt.lifecycleOwnerSafe(getQContext()), new C506090JmG(new ALambdaS898S0100000_14(this, 152)));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LivePromotionListExplainBarPresenter(Fragment fragment, String str) {
        super(fragment, str);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.e = new ECUIPromotion.HotAtmosphereState();
        this.g = new BottomRightAnimController(ControllerCenter.LIZLLL(null, null));
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 177));
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 178));
    }

    public final void LLJLILLLLZIIL(PromotionParams promotionParams, final Map<String, ? extends Object> map) {
        String str;
        String str2;
        Intrinsics.checkNotNullParameter(promotionParams, "promotionParams");
        View view = getQuery().view();
        if (view == null) {
            return;
        }
        C0OP6 c0op6 = promotionParams.a;
        BstItemBuilder bstItemBuilder = new BstItemBuilder(view);
        bstItemBuilder.setBtm("a1.b0715.c9204.d10885");
        if (c0op6.isLottery()) {
            str = "livesdk_unrec_show_product";
        } else {
            str = "livesdk_show_product";
        }
        bstItemBuilder.setEvent(str);
        if (c0op6.isLottery()) {
            str2 = "live_shopping_lottery";
        } else {
            str2 = "live_shopping";
        }
        bstItemBuilder.setRuleKey(str2);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(c0op6.getUniTag());
        sb.append("explain_bar");
        bstItemBuilder.setUniqueKey(StringBuilderCache.release(sb));
        bstItemBuilder.setBusinessTagId(R.id.grq);
        bstItemBuilder.setReporter(new LiveBstReport(new Function0<Map<String, ? extends String>>() { // from class: com.bytedance.android.livesdk.livecommerce.promotionlist.presenter.LivePromotionListExplainBarPresenter$bindNewBst$builder$1$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Map<String, ? extends String> invoke() {
                String string;
                Map<String, Object> map2 = map;
                if (map2 != null) {
                    LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt__MapsJVMKt.mapCapacity(map2.size()));
                    Iterator<T> it = map2.entrySet().iterator();
                    while (it.hasNext()) {
                        Map.Entry entry = (Map.Entry) it.next();
                        Object key = entry.getKey();
                        Object value = entry.getValue();
                        if (value == null || (string = value.toString()) == null) {
                            string = "";
                        }
                        linkedHashMap.put(key, string);
                    }
                    return linkedHashMap;
                }
                return MapsKt__MapsKt.emptyMap();
            }
        }, AFLambdaS427S0000000_14.get$arr$(3)));
        BstSDK.INSTANCE.autoShowTrack(BtmUtilsKt.LJII(bstItemBuilder));
    }

    public final C0OXX LLJLLL(String str, BtmModel btmModel) {
        C0OXX c0oxxLIZ = LLJJL().o.LJJIIJ().LJJIIJZLJL().LJJJJ().LIZ("livesdk_live_room", btmModel);
        if (c0oxxLIZ != null) {
            c0oxxLIZ.LIZIZ("click_explain_bar", null, true, MapsKt__MapsKt.mapOf(TuplesKt.to("module_name", "explain_bar"), TuplesKt.to("click_area", str)), null, null);
            return c0oxxLIZ;
        }
        return null;
    }

    public static final void LLJLIL(ECButton eCButton, ECUIPromotion eCUIPromotion, String str) {
        String str2;
        if (str == null) {
            str2 = "";
        } else {
            str2 = str;
        }
        eCUIPromotion.setCurrentLabel(str2);
        eCButton.setText(str);
    }
}
