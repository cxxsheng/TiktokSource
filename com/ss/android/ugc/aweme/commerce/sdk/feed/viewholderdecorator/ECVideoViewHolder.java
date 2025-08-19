package com.ss.android.ugc.aweme.commerce.sdk.feed.viewholderdecorator;

import X.C01B4;
import X.C0UZ6;
import X.C0YR2;
import X.C1026510ci6;
import X.C1026830cic;
import X.C1027180cjB;
import X.C1027220cjF;
import X.C1027270cjK;
import X.C1027390cjW;
import X.C1027860ckH;
import X.C1027870ckI;
import X.C1028230cks;
import X.C1028260ckv;
import X.C1994307ko;
import X.C2128408Fj;
import X.C539001wf;
import X.C562730LvQ;
import X.C930310aCw;
import X.InterfaceC773370UFg;
import Y.ACListenerS16S0200000_2;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.fragment.app.Fragment;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.BtmItemBuilder;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dataplatform.config.ExperimentEntityUtiilKt;
import com.bytedance.dataplatform.config.Setting;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import com.ss.android.ugc.aweme.commerce.model.SimplePromotion;
import com.ss.android.ugc.aweme.commerce.sdk.events.ProductEntranceShowEvent;
import com.ss.android.ugc.aweme.commerce.sdk.feed.viewholderdecorator.ECVideoViewHolder;
import com.ss.android.ugc.aweme.commerce.service.models.DetailPromotion;
import com.ss.android.ugc.aweme.commerce.service.models.PriceInfo;
import com.ss.android.ugc.aweme.commerce.service.models.ShopAnchorInfoExtra;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.feed.cleanmode.ICleanModeService;
import com.ss.android.ugc.aweme.feed.desc.utils.FeedDescExternalKt;
import com.ss.android.ugc.aweme.feed.model.AnchorInfo;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatus;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.setting.model.AwemeSettings;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.disposables.Disposable;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS322S0000000_24;
import kotlin.jvm.internal.AFLambdaS382S0000000_24;
import kotlin.jvm.internal.ALambdaS1010S0100000_24;
import kotlin.jvm.internal.ALambdaS342S0300000_24;
import kotlin.jvm.internal.ALambdaS497S0200000_24;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes18.dex */
public final class ECVideoViewHolder extends AbstractECVideoViewHolder {
    public final Context LIZIZ;
    public final Fragment LIZJ;
    public final FrameLayout LIZLLL;
    public final FeedParam LJ;
    public final String LJFF;
    public final Lazy LJI;
    public final Lazy LJII;
    public Aweme LJIIIIZZ;
    public final String LJIIIZ;
    public final Lazy LJIIJ;
    public boolean LJIIJJI;
    public boolean LJIIL;
    public View LJIILIIL;
    public InterfaceC773370UFg LJIILJJIL;

    @Override // com.ss.android.ugc.aweme.commerce.sdk.feed.viewholderdecorator.AbstractECVideoViewHolder, X.InterfaceC1668770tQ0
    public final void LJFF() {
    }

    @Override // com.ss.android.ugc.aweme.commerce.sdk.feed.viewholderdecorator.AbstractECVideoViewHolder, X.InterfaceC1668770tQ0
    public final void doAdaptation() {
        LIZ();
    }

    public final C1028260ckv LJIIJ() {
        return (C1028260ckv) this.LJIIJ.getValue();
    }

    public final String LJIIJJI() {
        BtmSDK btmSDK = BtmSDK.INSTANCE;
        BtmItemBuilder btmItemBuilder = new BtmItemBuilder("c70244.d89127", Boolean.FALSE);
        btmItemBuilder.withPageFinder(PageFinder.via(this.LIZJ));
        return btmSDK.createBtmId(btmItemBuilder.build());
    }

    @Override // X.InterfaceC1668770tQ0
    public final boolean isVisible() {
        FrameLayout frameLayout = this.LIZLLL;
        if (frameLayout != null && frameLayout.getVisibility() == 0 && LJIIJ().getVisibility() == 0) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.commerce.sdk.feed.viewholderdecorator.AbstractECVideoViewHolder, X.InterfaceC1668770tQ0
    public final void LJI() {
        if (ComplianceServiceProvider.businessService().isGuestMode()) {
            return;
        }
        Fragment fragment = this.LIZJ;
        String str = this.LJFF;
        if (fragment != null && str != null && ((ICleanModeService) this.LJI.getValue()).isCleanModeOn(fragment, str)) {
            return;
        }
        this.LJIIL = true;
        if (this.LJIIJJI) {
            return;
        }
        final C1028260ckv c1028260ckvLJIIJ = LJIIJ();
        if (c1028260ckvLJIIJ.f2822m) {
            TerminalMonitor.monitorStatusRate("aweme_commerce_card_display_error_rate", 0, c1028260ckvLJIIJ.q);
        } else if (c1028260ckvLJIIJ.n) {
            TerminalMonitor.monitorStatusRate("aweme_commerce_card_display_error_rate", 1, c1028260ckvLJIIJ.q);
        }
        if (c1028260ckvLJIIJ.f2822m) {
            this.LJIIJJI = true;
            final View view = this.LJIILIIL;
            if (view != null) {
                C2128408Fj.LIZIZ(view, 150L, 1.0f, 0.0f);
                TimonTransmit.android_view_View_postDelayed(view, new Runnable() { // from class: X.0ckn
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        view.setVisibility(4);
                    }
                }, 150L);
            }
            TimonTransmit.android_view_View_postDelayed(c1028260ckvLJIIJ, new Runnable() { // from class: X.0ckp
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    String promotionId;
                    Integer numValueOf;
                    String productId;
                    C1028260ckv c1028260ckv = c1028260ckvLJIIJ;
                    if (!c1028260ckv.b) {
                        c1028260ckv.setVisibility(0);
                    }
                    this.LIZ();
                    C1028260ckv c1028260ckv2 = c1028260ckvLJIIJ;
                    c1028260ckv2.a = true;
                    LinearLayout linearLayout = c1028260ckv2.d;
                    if (linearLayout != null) {
                        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(linearLayout, "alpha", 0.0f, 1.0f);
                        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(linearLayout, "translationY", 36.0f, 0.0f);
                        AnimatorSet animatorSet = new AnimatorSet();
                        animatorSet.setDuration(200L);
                        animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2);
                        animatorSet.start();
                    }
                    ViewPager viewPager = c1028260ckv2.e;
                    if (viewPager != null) {
                        c1028260ckv2.s = Integer.valueOf(viewPager.getCurrentItem());
                    }
                    this.LJIILL(true);
                    ECVideoViewHolder eCVideoViewHolder = this;
                    C1028260ckv c1028260ckv3 = c1028260ckvLJIIJ;
                    Aweme aweme = eCVideoViewHolder.LJIIIIZZ;
                    if (aweme != null && C1028230cks.LIZ(aweme)) {
                        SimplePromotion promotion = aweme.getPromotion();
                        String productId2 = null;
                        if (promotion != null && (productId = promotion.getProductId()) != null) {
                            List<DetailPromotion> list = c1028260ckv3.l;
                            if (list != null) {
                                for (DetailPromotion detailPromotion : list) {
                                    if (Intrinsics.areEqual(detailPromotion.getProductId(), productId)) {
                                        break;
                                    }
                                }
                            }
                        } else {
                            c1028260ckv3.getClass();
                        }
                        detailPromotion = null;
                        Context context = c1028260ckv3.getContext();
                        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                        if (promotion != null) {
                            promotionId = promotion.getPromotionId();
                            numValueOf = Integer.valueOf(promotion.getPromotionSource());
                            productId2 = promotion.getProductId();
                        } else {
                            promotionId = null;
                            numValueOf = null;
                        }
                        eCVideoViewHolder.LJIIL(context, promotionId, numValueOf, productId2, 1, detailPromotion);
                        Context context2 = c1028260ckv3.getContext();
                        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                        eCVideoViewHolder.LJIILIIL(context2, detailPromotion);
                        Intrinsics.checkNotNullExpressionValue(c1028260ckv3.getContext(), "getContext(...)");
                        if (promotion != null) {
                            promotion.getPromotionId();
                            promotion.getPromotionSource();
                            promotion.getProductId();
                        }
                        eCVideoViewHolder.LJIILJJIL(detailPromotion);
                    }
                    this.LIZ.invoke(Boolean.TRUE);
                }
            }, 180L);
        }
    }

    @Override // com.ss.android.ugc.aweme.commerce.sdk.feed.viewholderdecorator.AbstractECVideoViewHolder, X.InterfaceC1668770tQ0
    public final void onViewHolderUnSelected() {
        View view = this.LJIILIIL;
        if (view != null) {
            view.setVisibility(0);
        }
        View view2 = this.LJIILIIL;
        if (view2 != null) {
            view2.setAlpha(1.0f);
        }
        C1028260ckv c1028260ckvLJIIJ = LJIIJ();
        Disposable disposable = c1028260ckvLJIIJ.g;
        if (disposable != null && !disposable.isDisposed()) {
            disposable.dispose();
        }
        if (c1028260ckvLJIIJ.getChildCount() != 0) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(c1028260ckvLJIIJ);
        }
        EventBusWrapper.unregister(c1028260ckvLJIIJ);
        AFLambdaS382S0000000_24 aFLambdaS382S0000000_24 = AFLambdaS382S0000000_24.get$arr$(69);
        Intrinsics.checkNotNullParameter(aFLambdaS382S0000000_24, "<set-?>");
        this.LIZ = aFLambdaS382S0000000_24;
        LJIILL(false);
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0063 A[EDGE_INSN: B:33:0x0063->B:34:0x006c BREAK  A[LOOP:1: B:58:0x00be->B:72:?]] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00b6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ() {
        /*
            r9 = this;
            com.ss.android.ugc.aweme.feed.model.Aweme r7 = r9.LJIIIIZZ
            if (r7 != 0) goto L5
            return
        L5:
            android.widget.FrameLayout r6 = r9.LIZLLL
            if (r6 == 0) goto L88
            android.view.ViewGroup$LayoutParams r5 = r6.getLayoutParams()
            boolean r0 = r5 instanceof android.view.ViewGroup.MarginLayoutParams
            r2 = 0
            if (r0 == 0) goto L88
            android.view.ViewGroup$MarginLayoutParams r5 = (android.view.ViewGroup.MarginLayoutParams) r5
            if (r5 == 0) goto L88
            int r0 = X.C14HE.LJIIL
            X.14HE r0 = X.C920003bv.LIZ
            boolean r0 = r0.LJIIIIZZ
            if (r0 == 0) goto Ld8
            androidx.fragment.app.Fragment r0 = r9.LIZJ
            if (r0 == 0) goto Ld5
            androidx.fragment.app.FragmentActivity r0 = r0.getActivity()
        L26:
            int r1 = X.C14HE.LJ(r0)
        L2a:
            android.content.Context r0 = r6.getContext()
            r4 = 1109393408(0x42200000, float:40.0)
            int r3 = X.C1102804Cx.LIZ(r0, r4)
            int r3 = r3 - r1
            boolean r0 = X.C14HE.LJIILIIL
            if (r0 == 0) goto L46
            androidx.fragment.app.Fragment r0 = r9.LIZJ
            if (r0 == 0) goto L41
            androidx.fragment.app.FragmentActivity r2 = r0.getActivity()
        L41:
            int r0 = X.C14HE.LJII(r2)
            int r3 = r3 + r0
        L46:
            boolean r0 = r7.isHotSearchAweme()
            if (r0 != 0) goto L63
            boolean r0 = r7.isHotVideoAweme()
            if (r0 != 0) goto L63
            boolean r0 = r7.isMixAweme()
            if (r0 != 0) goto L63
            X.0UFg r0 = r9.LJIILJJIL
            r1 = 1
            if (r0 == 0) goto L89
            boolean r0 = r0.LIZ()
            if (r0 != r1) goto L89
        L63:
            android.content.Context r0 = r6.getContext()
            int r0 = X.C1102804Cx.LIZ(r0, r4)
            int r3 = r3 + r0
        L6c:
            boolean r0 = X.C21629519e6.LJJJIL(r7)
            if (r0 != 0) goto L78
            boolean r0 = X.C21629519e6.LJJIJ(r7)
            if (r0 == 0) goto L83
        L78:
            android.content.Context r1 = r6.getContext()
            r0 = 1092616192(0x41200000, float:10.0)
            int r0 = X.C1102804Cx.LIZ(r1, r0)
            int r3 = r3 + r0
        L83:
            r5.bottomMargin = r3
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(r6, r5)
        L88:
            return
        L89:
            com.ss.ugc.aweme.SuggestWords r0 = r7.getSuggestWords()
            if (r0 == 0) goto Lb6
            java.util.List<com.ss.ugc.aweme.SuggestWord> r0 = r0.suggestWords
            if (r0 == 0) goto Lb6
            java.util.Iterator r8 = r0.iterator()
            r2 = 0
        L98:
            boolean r0 = r8.hasNext()
            if (r0 == 0) goto Lb4
            java.lang.Object r0 = r8.next()
            com.ss.ugc.aweme.SuggestWord r0 = (com.ss.ugc.aweme.SuggestWord) r0
            java.lang.String r1 = r0.scene
            if (r1 != 0) goto Laa
            java.lang.String r1 = ""
        Laa:
            java.lang.String r0 = "feed_bottom_rec"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L98
            r2 = 1
            goto L98
        Lb4:
            if (r2 != 0) goto L63
        Lb6:
            java.util.List<com.ss.android.ugc.aweme.feed.model.BottomBarInfo> r0 = r7.commonBarInfo
            if (r0 == 0) goto L6c
            java.util.Iterator r2 = r0.iterator()
        Lbe:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L6c
            java.lang.Object r0 = r2.next()
            com.ss.android.ugc.aweme.feed.model.BottomBarInfo r0 = (com.ss.android.ugc.aweme.feed.model.BottomBarInfo) r0
            java.lang.String r1 = r0.id
            java.lang.String r0 = "related_search_anchor"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto Lbe
            goto L63
        Ld5:
            r0 = r2
            goto L26
        Ld8:
            r1 = 0
            goto L2a
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commerce.sdk.feed.viewholderdecorator.ECVideoViewHolder.LIZ():void");
    }

    @Override // com.ss.android.ugc.aweme.commerce.sdk.feed.viewholderdecorator.AbstractECVideoViewHolder, X.InterfaceC1668770tQ0
    public final void enterDislikeMode(boolean z) {
        LJIIJ().setInCleanMode(z);
    }

    @Override // com.ss.android.ugc.aweme.commerce.sdk.feed.viewholderdecorator.AbstractECVideoViewHolder, X.InterfaceC1668770tQ0
    public final void openCleanMode(boolean z) {
        LJIIJ().setInCleanMode(z);
    }

    public static Map LJIILLIIL(JSONObject jSONObject) {
        Iterator<String> itKeys = jSONObject.keys();
        HashMap map = new HashMap();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            map.put(next, jSONObject.optString(next));
        }
        return map;
    }

    @Override // X.InterfaceC1668770tQ0
    public final void LJII(Aweme aweme) {
        Integer type;
        Boolean boolValueOf;
        if (aweme != null) {
            this.LJIIIIZZ = aweme;
            boolean zLIZ = C1028230cks.LIZ(aweme);
            AnchorInfo anchorInfo = aweme.getAnchorInfo();
            if (anchorInfo != null && (type = anchorInfo.getType()) != null && type.intValue() == 3) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("【feed_multi_product_show】isShow = ");
                sb.append(zLIZ);
                sb.append(", productCardContainer=");
                sb.append(this.LIZLLL);
                sb.append(", aweme.status=");
                sb.append(aweme.getStatus());
                sb.append(",aweme.status.isWithGood=");
                AwemeStatus status = aweme.getStatus();
                if (status != null) {
                    boolValueOf = Boolean.valueOf(status.isWithGoods());
                } else {
                    boolValueOf = null;
                }
                sb.append(boolValueOf);
                sb.append("aweme.getSimplePromotions.size=");
                sb.append(aweme.getSimplePromotions().size());
                CrashlyticsWrapper.log(4, "feed_anchor_ec", StringBuilderCache.release(sb));
            }
            FrameLayout frameLayout = this.LIZLLL;
            if (frameLayout != null && zLIZ) {
                frameLayout.setVisibility(0);
            }
        }
    }

    public final JSONObject LJIIIZ(Context context) throws JSONException {
        C1994307ko.b.getClass();
        HashMap map = (HashMap) C0YR2.LIZLLL(this.LJIIIIZZ, "product_entrance_show", C562730LvQ.LIZ(context).getEventType());
        if (!TextUtils.isEmpty((CharSequence) map.get("search_id"))) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("search_id", map.get("search_id"));
            jSONObject.put("search_result_id", map.get("search_result_id"));
            jSONObject.put("search_method", "video_anchor");
            return jSONObject;
        }
        return null;
    }

    public final void LJIILJJIL(DetailPromotion detailPromotion) {
        String anchorContent;
        Aweme aweme = this.LJIIIIZZ;
        if (aweme == null) {
            return;
        }
        Gson gson = new Gson();
        SimplePromotion simplePromotion = (SimplePromotion) GsonProtectorUtils.fromJson(gson, GsonProtectorUtils.toJson(gson, detailPromotion), SimplePromotion.class);
        String strOptString = null;
        if (detailPromotion != null) {
            anchorContent = detailPromotion.getAnchorContent();
        } else {
            anchorContent = null;
        }
        JSONObject jSONObjectLJ = C1027390cjW.LJ(anchorContent);
        if (jSONObjectLJ != null) {
            strOptString = jSONObjectLJ.optString("tag_extra_list");
        }
        List<String> list = C1027180cjB.LIZIZ(strOptString).LIZJ;
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                C1027220cjF.LIZ().LIZ(aweme, simplePromotion, (String) it.next(), "transform_card", "product_card", this.LJFF, LJIIJJI(), null);
            }
        }
    }

    public final void LJIILL(boolean z) {
        C539001wf c539001wf;
        Object obj = Boolean.TRUE;
        try {
            Object obj2 = ExperimentEntityUtiilKt.setting("ec_multi_pro_card_disable_expend_seek_bar", Boolean.class, obj, Setting.INSTANCE.isSticky());
            if (obj2 == null) {
                Intrinsics.throwNpe();
            }
            obj = obj2;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.f.vie11.set1.ecm31", "gva", "java/lang/Exception", ProfileManager.VERSION);
        }
        if (((Boolean) obj).booleanValue() && C1028230cks.LIZ(this.LJIIIIZZ) && (c539001wf = (C539001wf) this.LJII.getValue()) != null) {
            c539001wf.a = z;
        }
    }

    @Override // com.ss.android.ugc.aweme.commerce.sdk.feed.viewholderdecorator.AbstractECVideoViewHolder, X.InterfaceC1668770tQ0
    public final void LJ(int i) {
        int i2;
        int i3;
        LinearLayout linearLayout;
        ViewPager viewPager;
        int i4;
        int i5;
        Aweme aweme = this.LJIIIIZZ;
        if (aweme == null || aweme.getAuthor() == null || !aweme.hasPromotion()) {
            return;
        }
        C1028260ckv c1028260ckvLJIIJ = LJIIJ();
        if (c1028260ckvLJIIJ.getChildCount() != 0) {
            return;
        }
        C1027860ckH c1027860ckH = new C1027860ckH();
        c1027860ckH.LJJJJLL = aweme.getAid();
        c1027860ckH.LJI = aweme.getAuthorUid();
        c1027860ckH.LJJJJZ = C1026830cic.LIZ(aweme);
        c1027860ckH.LJJJJZI = c1027860ckH.LJ;
        if (aweme.isAd()) {
            i2 = 1;
        } else {
            i2 = 0;
        }
        c1027860ckH.LJJJLIIL = i2;
        if (aweme.getStarAtlasInfo() != null) {
            i3 = 1;
        } else {
            i3 = 0;
        }
        c1027860ckH.LJJJLL = i3;
        c1028260ckvLJIIJ.setOnClickGoodDetailListener(new ALambdaS342S0300000_24(aweme, this, c1028260ckvLJIIJ, 2));
        c1028260ckvLJIIJ.setOnClickCloseListener(new ALambdaS497S0200000_24(this, aweme, 71));
        c1028260ckvLJIIJ.setOnPageSelectedListener(new ALambdaS1010S0100000_24(this, 13));
        c1028260ckvLJIIJ.setOnGotPromotionsListener(new ALambdaS342S0300000_24(this, c1027860ckH, c1028260ckvLJIIJ, 3));
        C1027220cjF.LIZIZ().logCommerceEvents("load_multi_product_video_card_api", c1027860ckH);
        c1028260ckvLJIIJ.a = false;
        c1028260ckvLJIIJ.o = aweme;
        c1028260ckvLJIIJ.f2822m = false;
        c1028260ckvLJIIJ.n = false;
        DuxImageView duxImageView = null;
        c1028260ckvLJIIJ.q = null;
        c1028260ckvLJIIJ.l = null;
        View viewInflate = View.inflate(c1028260ckvLJIIJ.getContext(), R.layout.__res_0x7f0d0762, null);
        c1028260ckvLJIIJ.c = viewInflate;
        if (viewInflate != null) {
            linearLayout = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.roq);
        } else {
            linearLayout = null;
        }
        c1028260ckvLJIIJ.d = linearLayout;
        View view = c1028260ckvLJIIJ.c;
        if (view != null) {
            viewPager = (ViewPager) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._41u_res_0x7f0ac909);
        } else {
            viewPager = null;
        }
        c1028260ckvLJIIJ.e = viewPager;
        View view2 = c1028260ckvLJIIJ.c;
        if (view2 != null) {
            duxImageView = (DuxImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.dx_);
        }
        c1028260ckvLJIIJ.f = duxImageView;
        if (duxImageView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxImageView, new ACListenerS16S0200000_2(duxImageView, c1028260ckvLJIIJ, 386));
        }
        AwemeSettings.LIZ().getClass();
        AwemeSettings.ShoppingConfig shoppingConfigLIZJ = AwemeSettings.LIZJ();
        if (shoppingConfigLIZJ != null) {
            i4 = shoppingConfigLIZJ.preloadDataWaitDuration;
        } else {
            i4 = 3;
        }
        c1028260ckvLJIIJ.p = i4;
        if (i4 < 0) {
            c1028260ckvLJIIJ.p = i;
        } else if (i4 > 0) {
            int i6 = i4 * 1000;
            c1028260ckvLJIIJ.p = i6;
            if (i > i6) {
                i5 = i - i6;
            } else {
                i5 = 0;
            }
            c1028260ckvLJIIJ.p = i5;
        }
        EventBusWrapper.register(c1028260ckvLJIIJ);
        c1028260ckvLJIIJ.LIZ(c1028260ckvLJIIJ.p, aweme);
        c1028260ckvLJIIJ.addView(c1028260ckvLJIIJ.c);
        c1028260ckvLJIIJ.setVisibility(8);
        this.LJIIJJI = false;
        this.LJIIL = false;
    }

    @Override // com.ss.android.ugc.aweme.commerce.sdk.feed.viewholderdecorator.AbstractECVideoViewHolder, X.InterfaceC1668770tQ0
    public final void LJIIIIZZ(View view, C0UZ6 feedStarAtlasVisible) {
        Intrinsics.checkNotNullParameter(feedStarAtlasVisible, "feedStarAtlasVisible");
        this.LJIILIIL = view;
        this.LJIILJJIL = feedStarAtlasVisible;
    }

    public final void LJIILIIL(Context context, DetailPromotion detailPromotion) {
        String anchorContent;
        String strOptString;
        String strOptString2;
        Aweme aweme = this.LJIIIIZZ;
        if (aweme != null && detailPromotion != null) {
            C1027870ckI c1027870ckI = new C1027870ckI();
            c1027870ckI.LJIILIIL = this.LJFF;
            c1027870ckI.LJIJI = "video_detail_card";
            c1027870ckI.LJFF = aweme.getAuthorUid();
            c1027870ckI.LJ = aweme.getAid();
            c1027870ckI.LJIILJJIL = Integer.valueOf(aweme.getFollowStatus());
            c1027870ckI.LJI = detailPromotion.getPromotionId();
            c1027870ckI.LJII = Integer.valueOf((int) detailPromotion.getCommodityType());
            c1027870ckI.LJIJ = detailPromotion.getProductId();
            C1994307ko.b.getClass();
            JSONObject jSONObjectLJ = C1027390cjW.LJ(C562730LvQ.LIZ(context).getEcParams());
            if (jSONObjectLJ != null) {
                HashMap map = new HashMap();
                Iterator<String> itKeys = jSONObjectLJ.keys();
                Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    map.put(next, jSONObjectLJ.optString(next));
                }
                c1027870ckI.LJJIIJZLJL = map;
            }
            c1027870ckI.LIZIZ("btm_id", LJIIJJI());
            SimplePromotion promotion = aweme.getPromotion();
            String strOptString3 = null;
            if (promotion != null) {
                anchorContent = promotion.getAnchorContent();
            } else {
                anchorContent = null;
            }
            JSONObject jSONObjectLJ2 = C1027390cjW.LJ(anchorContent);
            if (jSONObjectLJ2 != null) {
                strOptString = jSONObjectLJ2.optString("tag_extra_list");
            } else {
                strOptString = null;
            }
            c1027870ckI.LIZLLL(C1027270cjK.LIZ(C1027180cjB.LIZIZ(strOptString)));
            String trackParam = detailPromotion.getTrackParam();
            if (trackParam != null) {
                strOptString2 = C1027390cjW.LIZLLL(trackParam).optString("standard_track_param");
            } else {
                strOptString2 = null;
            }
            c1027870ckI.LJJIJ = strOptString2;
            String trackParam2 = detailPromotion.getTrackParam();
            if (trackParam2 != null) {
                strOptString3 = C1027390cjW.LIZLLL(trackParam2).optString("standard_product_marketing_param");
            }
            c1027870ckI.LJJIJIIJI = strOptString3;
            c1027870ckI.LJI();
        }
    }

    public ECVideoViewHolder(Context context, Fragment fragment, FrameLayout frameLayout, FeedParam feedParam, String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZIZ = context;
        this.LIZJ = fragment;
        this.LIZLLL = frameLayout;
        this.LJ = feedParam;
        this.LJFF = str;
        this.LJI = FeedDescExternalKt.LIZLLL(AFLambdaS322S0000000_24.get$arr$(252));
        this.LJII = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(this, 135));
        this.LJIIIZ = (str == null || str.length() == 0) ? "INVALID_ENTER_FROM" : str;
        this.LJIIJ = LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(this, 428));
    }

    public final void LJIIL(Context context, String str, Integer num, String str2, int i, DetailPromotion detailPromotion) {
        String priceTrackingInfo;
        Long lValueOf;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        String anchorContent;
        String strOptString;
        String strOptString2;
        String trackParam;
        String trackParam2;
        String anchorContent2;
        JSONObject jSONObjectLJ;
        String strOptString3;
        JSONObject jSONObjectLJ2;
        PriceInfo priceInfoLJFF;
        String anchorContent3;
        JSONObject jSONObjectLJ3;
        String strOptString4;
        JSONObject jSONObjectLJ4;
        Aweme aweme = this.LJIIIIZZ;
        if (aweme == null) {
            return;
        }
        if (C01B4.LIZ()) {
            Gson gson = new Gson();
            SimplePromotion simplePromotion = (SimplePromotion) GsonProtectorUtils.fromJson(gson, GsonProtectorUtils.toJson(gson, detailPromotion), SimplePromotion.class);
            HashMap map = new HashMap();
            C1994307ko.b.getClass();
            map.put("previous_page", C562730LvQ.LIZ(context).getPreviousPage());
            map.put("display_rank", String.valueOf(i));
            if (detailPromotion != null && (anchorContent3 = detailPromotion.getAnchorContent()) != null && (jSONObjectLJ3 = C1027390cjW.LJ(anchorContent3)) != null && (strOptString4 = jSONObjectLJ3.optString("extra_log")) != null && (jSONObjectLJ4 = C1027390cjW.LJ(strOptString4)) != null) {
                map.putAll(LJIILLIIL(jSONObjectLJ4));
            }
            C1027220cjF.LIZ().LIZJ(context, aweme, simplePromotion, null, "transform_card", "product_card", this.LJFF, LJIIJJI(), map);
            return;
        }
        ProductEntranceShowEvent productEntranceShowEvent = new ProductEntranceShowEvent(0);
        C1994307ko.b.getClass();
        String previousPage = C562730LvQ.LIZ(context).getPreviousPage();
        ShopAnchorInfoExtra shopAnchorInfoExtraLIZ = C930310aCw.LIZ(aweme);
        String strOptString5 = null;
        if (shopAnchorInfoExtraLIZ != null && (priceInfoLJFF = shopAnchorInfoExtraLIZ.LJFF()) != null) {
            priceTrackingInfo = priceInfoLJFF.getPriceTrackingInfo();
        } else {
            priceTrackingInfo = null;
        }
        productEntranceShowEvent.LJJLIIIIJ = priceTrackingInfo;
        productEntranceShowEvent.LJFF = aweme.getAuthorUid();
        productEntranceShowEvent.LJI = str;
        if (num != null) {
            lValueOf = Long.valueOf(num.intValue());
        } else {
            lValueOf = null;
        }
        productEntranceShowEvent.LJII = lValueOf;
        productEntranceShowEvent.LJIIIIZZ = this.LJFF;
        productEntranceShowEvent.LJIIIZ = Integer.valueOf(aweme.getFollowStatus());
        productEntranceShowEvent.LJ = aweme.getAid();
        productEntranceShowEvent.LJIILLIIL = previousPage;
        productEntranceShowEvent.LJIIZILJ = str2;
        productEntranceShowEvent.LJIILL = "transform_card";
        productEntranceShowEvent.LJJII = String.valueOf(i);
        JSONObject jSONObjectLJIIIZ = LJIIIZ(context);
        if (jSONObjectLJIIIZ != null) {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectLJIIIZ);
        } else {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
        }
        productEntranceShowEvent.LJJIFFI = strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        productEntranceShowEvent.LJJJJ = aweme.getRequestId();
        productEntranceShowEvent.LJJJJJ = C1026510ci6.LIZ(aweme);
        JSONObject jSONObjectLJ5 = C1027390cjW.LJ(C562730LvQ.LIZ(context).getEcParams());
        if (jSONObjectLJ5 != null) {
            HashMap map2 = new HashMap();
            Iterator<String> itKeys = jSONObjectLJ5.keys();
            Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                map2.put(next, jSONObjectLJ5.optString(next));
            }
            productEntranceShowEvent.LJJJJLI = map2;
        }
        C1994307ko.b.getClass();
        JSONObject jSONObjectLJ6 = C1027390cjW.LJ(C562730LvQ.LIZ(context).getTracker());
        if (jSONObjectLJ6 != null) {
            if (jSONObjectLJ6.has("outflow_order")) {
                productEntranceShowEvent.LJJIJIIJIL = jSONObjectLJ6.optString("outflow_order");
            }
            if (jSONObjectLJ6.has("inflow_order")) {
                productEntranceShowEvent.LJJIJIL = jSONObjectLJ6.optString("inflow_order");
            }
            if (jSONObjectLJ6.has("tab_id")) {
                productEntranceShowEvent.LJJIJL = jSONObjectLJ6.optString("tab_id");
            }
            if (jSONObjectLJ6.has("click_order")) {
                productEntranceShowEvent.LJJIL = jSONObjectLJ6.optString("click_order");
            }
            if (jSONObjectLJ6.has("draw_order")) {
                productEntranceShowEvent.LJJIZ = jSONObjectLJ6.optString("draw_order");
            }
            if (jSONObjectLJ6.has("entrance_type")) {
                productEntranceShowEvent.LJJIJLIJ = jSONObjectLJ6.optString("entrance_type");
            }
            if (jSONObjectLJ6.has("resource_id")) {
                productEntranceShowEvent.LJJJIL = jSONObjectLJ6.optString("resource_id");
            }
        }
        if (detailPromotion != null) {
            anchorContent = detailPromotion.getAnchorContent();
        } else {
            anchorContent = null;
        }
        JSONObject jSONObjectLJ7 = C1027390cjW.LJ(anchorContent);
        if (jSONObjectLJ7 != null) {
            strOptString = jSONObjectLJ7.optString("tag_extra_list");
        } else {
            strOptString = null;
        }
        productEntranceShowEvent.LIZLLL(C1027270cjK.LIZ(C1027180cjB.LIZIZ(strOptString)));
        productEntranceShowEvent.LJJJJI = UGCMonitor.TYPE_VIDEO;
        if (detailPromotion != null && (anchorContent2 = detailPromotion.getAnchorContent()) != null && (jSONObjectLJ = C1027390cjW.LJ(anchorContent2)) != null && (strOptString3 = jSONObjectLJ.optString("extra_log")) != null && (jSONObjectLJ2 = C1027390cjW.LJ(strOptString3)) != null) {
            productEntranceShowEvent.LIZLLL(LJIILLIIL(jSONObjectLJ2));
        }
        productEntranceShowEvent.LIZIZ("btm_id", LJIIJJI());
        if (detailPromotion != null && (trackParam2 = detailPromotion.getTrackParam()) != null) {
            strOptString2 = C1027390cjW.LIZLLL(trackParam2).optString("standard_track_param");
        } else {
            strOptString2 = null;
        }
        productEntranceShowEvent.LJJLIIIJILLIZJL = strOptString2;
        if (detailPromotion != null && (trackParam = detailPromotion.getTrackParam()) != null) {
            strOptString5 = C1027390cjW.LIZLLL(trackParam).optString("standard_product_marketing_param");
        }
        productEntranceShowEvent.LJJLIIIJJI = strOptString5;
        productEntranceShowEvent.LJI();
    }
}
