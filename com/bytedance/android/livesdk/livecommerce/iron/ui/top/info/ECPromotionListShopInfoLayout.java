package com.bytedance.android.livesdk.livecommerce.iron.ui.top.info;

import X.C0OIQ;
import X.C0OJ6;
import X.C0OJ7;
import X.C0OJ8;
import X.C0OJ9;
import X.C0XNL;
import X.C2219541BnB;
import X.C2344881Gjr;
import X.C621410OIu;
import X.C622090OLk;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Space;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.BtmItemBuilder;
import com.bytedance.android.btm.api.model.BtmModel;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.core.utils.BtmUtilsKt;
import com.bytedance.android.ec.model.response.ECRitTag;
import com.bytedance.android.livesdk.livecommerce.iron.listheader.IronListHeaderInfoLayout;
import com.bytedance.android.livesdk.livecommerce.iron.listheader.IronListHeaderReputationLayout;
import com.bytedance.android.livesdk.livecommerce.iron.listheader.IronListHeaderTagLayout;
import com.bytedance.android.livesdk.livecommerce.iron.listheader.ListHeaderJumpDispatcher;
import com.bytedance.android.livesdk.livecommerce.iron.ui.top.avatar.ECPromotionListShopAvatarView;
import com.bytedance.android.livesdk.livecommerce.network.response.PromotionHeaderStoreEntranceType;
import com.bytedance.android.livesdk.livecommerce.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.ligo.container.event.LiveLigoListJumpToOtherPageEventData;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS288S0300000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ECPromotionListShopInfoLayout extends ConstraintLayout {
    public final ECPromotionListShopAvatarView a;
    public final IronListHeaderInfoLayout b;
    public final IronListHeaderReputationLayout c;
    public final IronListHeaderTagLayout d;
    public final TextView e;
    public final Space f;
    public final View g;

    public final void L1(C0OJ6 c0oj6) {
        C0OIQ c0oiq;
        if (c0oj6.LJI()) {
            this.c.setVisibility(0);
            C0OJ7 c0oj7LJ = c0oj6.LJ();
            if (c0oj7LJ != null) {
                IronListHeaderReputationLayout ironListHeaderReputationLayout = this.c;
                C0OJ7 value = c0oj6.a.getValue();
                if (value != null) {
                    C0OJ8 c0oj8 = value.LJ;
                    if (c0oj8 == null || (c0oiq = c0oj8.LIZLLL) == null) {
                        c0oiq = value.LIZJ;
                    }
                } else {
                    c0oiq = null;
                }
                ironListHeaderReputationLayout.LIZ(c0oiq, c0oj7LJ.LJI, c0oj6.f);
                return;
            }
            return;
        }
        this.c.setVisibility(8);
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.liv.ir.ui.top5.inf7.ECPromotionListShopInfoLayout", "com_bytedance_android_livesdk_livecommerce_iron_ui_top_info_ECPromotionListShopInfoLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ECPromotionListShopInfoLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void I1(C0OJ6 c0oj6, int i) {
        String str;
        List<ECRitTag> list;
        IronListHeaderInfoLayout ironListHeaderInfoLayout = this.b;
        if (c0oj6.LJI()) {
            ironListHeaderInfoLayout.setVisibility(8);
            return;
        }
        C0OJ9 c0oj9LJFF = c0oj6.LJFF();
        String str2 = c0oj9LJFF.LIZ;
        if ((str2 == null || str2.length() == 0) && (((str = c0oj9LJFF.LIZIZ) == null || str.length() == 0) && ((list = c0oj9LJFF.LIZLLL) == null || list.isEmpty()))) {
            ironListHeaderInfoLayout.setVisibility(8);
            return;
        }
        ironListHeaderInfoLayout.setVisibility(0);
        C0OJ7 c0oj7LJ = c0oj6.LJ();
        if (c0oj7LJ != null) {
            ironListHeaderInfoLayout.LIZ(c0oj6.LJFF(), c0oj7LJ.LJI, c0oj6.LJII(), i, PromotionHeaderStoreEntranceType.DEFAULT, c0oj6.f, c0oj6.g);
        }
        ironListHeaderInfoLayout.LIZIZ(new ALambdaS288S0300000_14(this, ironListHeaderInfoLayout, c0oj6, 7));
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x01bc  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00e6 A[PHI: r1
      0x00e6: PHI (r1v3 boolean) = (r1v2 boolean), (r1v4 boolean), (r1v4 boolean), (r1v4 boolean) binds: [B:40:0x00d4, B:43:0x00da, B:46:0x00e0, B:48:0x00e4] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x018f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void D1(X.C0OJ7 r10, final X.C0OJ6 r11) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 466
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.livecommerce.iron.ui.top.info.ECPromotionListShopInfoLayout.D1(X.0OJ7, X.0OJ6):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:176:0x033b  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x0389  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x03a4  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0110  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void H1(X.C0OJ6 r27, int r28) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 968
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.livecommerce.iron.ui.top.info.ECPromotionListShopInfoLayout.H1(X.0OJ6, int):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ECPromotionListShopInfoLayout(Context context, AttributeSet attributeSet, int i) throws Throwable {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d0e03, this, true);
        getLayoutParams();
        setPadding(UtilityKotlinExtentionsKt.LIZJ(12), UtilityKotlinExtentionsKt.LIZJ(11), UtilityKotlinExtentionsKt.LIZJ(12), UtilityKotlinExtentionsKt.LIZJ(9));
        setClipChildren(false);
        setClipToPadding(false);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.nl5);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.a = (ECPromotionListShopAvatarView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.iwy);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.b = (IronListHeaderInfoLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.v3g);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.c = (IronListHeaderReputationLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.u7x);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.d = (IronListHeaderTagLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ftx);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.e = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.yq0);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        this.f = (Space) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.y6u);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "findViewById(...)");
        this.g = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
    }

    public static void E1(View view, C0OJ6 c0oj6, String str) {
        C2219541BnB<?> c2219541BnB;
        Object obj;
        C0OJ7 c0oj7LJ = c0oj6.LJ();
        if (c0oj7LJ != null) {
            String str2 = c0oj6.LJFF().LJ;
            List<Integer> list = c0oj6.LJFF().LJFF;
            boolean z = false;
            if (str2 != null && str2.length() != 0) {
                BtmSDK btmSDK = BtmSDK.INSTANCE;
                BtmItemBuilder btmItemBuilder = new BtmItemBuilder("a1.b0715.c9204.d7082", Boolean.FALSE);
                btmItemBuilder.withView(view);
                String strCreateBtmId = btmSDK.createBtmId(btmItemBuilder.build());
                BtmModel btmModelLIZLLL = BtmUtilsKt.LIZLLL(PageFinder.via(view), "a1.b0715.c9204.d7082");
                if (btmModelLIZLLL.getBtm().length() == 0 && btmModelLIZLLL.getPageFinder().isEmpty()) {
                    z = true;
                }
                if (z) {
                    btmModelLIZLLL = null;
                }
                String strLJII = c0oj6.LJII();
                if (Intrinsics.areEqual(strLJII, "shop")) {
                    Context context = view.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    ListHeaderJumpDispatcher.LIZIZ(context, c0oj7LJ.LJI, view, str2, list, btmModelLIZLLL);
                } else if (Intrinsics.areEqual(strLJII, "window")) {
                    Context context2 = view.getContext();
                    Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                    ListHeaderJumpDispatcher.LIZJ(str2, context2, btmModelLIZLLL, c0oj7LJ.LJI);
                }
                if (strCreateBtmId == null) {
                    BtmItemBuilder btmItemBuilder2 = new BtmItemBuilder("a1.b0715.c9204.d7082", Boolean.TRUE);
                    btmItemBuilder2.withView(view);
                    strCreateBtmId = btmSDK.createBtmId(btmItemBuilder2.build());
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                Pair<Boolean, Boolean> pair = c0oj6.g;
                String str3 = "0";
                if (pair != null) {
                    boolean zBooleanValue = pair.getFirst().booleanValue();
                    boolean zBooleanValue2 = pair.getSecond().booleanValue();
                    if (!zBooleanValue) {
                        obj = "0";
                    } else {
                        obj = ProfileManager.VERSION;
                    }
                    linkedHashMap.put("is_eta_show", obj);
                    if (zBooleanValue2) {
                        str3 = ProfileManager.VERSION;
                    }
                    linkedHashMap.put("is_distance_show", str3);
                } else {
                    linkedHashMap.put("is_eta_show", "0");
                    linkedHashMap.put("is_distance_show", "0");
                }
                Map<String, String> map = c0oj6.LJFF().LJII;
                if (map != null) {
                    for (Map.Entry<String, String> entry : map.entrySet()) {
                        linkedHashMap.put(entry.getKey(), entry.getValue());
                    }
                }
                C0OJ7 c0oj7LJ2 = c0oj6.LJ();
                if (c0oj7LJ2 != null) {
                    String str4 = c0oj7LJ2.LJI.get("anchor_id");
                    if (str4 == null) {
                        str4 = "";
                    }
                    C621410OIu.LIZJ(c0oj6.f, str4, strCreateBtmId, c0oj6.LJII(), "top_avatar", str, c0oj6.LJFF().LJ, linkedHashMap, true);
                }
                C622090OLk c622090OLk = c0oj6.f;
                if (c622090OLk != null && (c2219541BnB = c622090OLk.h) != null) {
                    c2219541BnB.sendEvent(new C2344881Gjr(new LiveLigoListJumpToOtherPageEventData("store", null)));
                }
            }
        }
    }
}
