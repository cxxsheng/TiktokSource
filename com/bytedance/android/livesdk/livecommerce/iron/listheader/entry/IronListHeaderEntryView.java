package com.bytedance.android.livesdk.livecommerce.iron.listheader.entry;

import X.C0OAI;
import X.C0OJ6;
import X.C0XNL;
import X.C1886380z4z;
import X.C321390Cc2;
import X.InterfaceC624230OTq;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.imagex.ImageHelper;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.bytedance.android.ec.core.utils.ECColorUtils;
import com.bytedance.android.livesdk.livecommerce.largemode.LargeModeConfigHelper;
import com.bytedance.android.livesdk.livecommerce.largemode.model.ComponentLargeModeConfig;
import com.bytedance.android.livesdk.livecommerce.network.response.ECPromotionEntry;
import com.bytedance.android.livesdk.livecommerce.view.ECLottieAnimationView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.ui.ec.widget.ecdraweeview.ECDraweeView;
import com.bytedance.android.ui.ec.widget.photodraweeview.ExtensionsKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS27S0500000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class IronListHeaderEntryView extends FrameLayout {
    public final TextView a;
    public final ECDraweeView b;
    public final ECLottieAnimationView c;
    public Map<String, String> d;
    public C0OAI e;
    public Function0<? extends C0OAI> f;

    public final Function0<C0OAI> getGetBubblePopupWindow() {
        return this.f;
    }

    public final ECLottieAnimationView getLottieImageView() {
        return this.c;
    }

    public final C0OAI getMoreActionPop() {
        return this.e;
    }

    public final C0OAI getPopupWindow() {
        C0OAI c0oaiInvoke;
        if (this.e == null) {
            Function0<? extends C0OAI> function0 = this.f;
            if (function0 != null) {
                c0oaiInvoke = function0.invoke();
            } else {
                c0oaiInvoke = null;
            }
            this.e = c0oaiInvoke;
        }
        return this.e;
    }

    public final void setGetBubblePopupWindow(Function0<? extends C0OAI> function0) {
        this.f = function0;
    }

    public final void setMoreActionPop(C0OAI c0oai) {
        this.e = c0oai;
    }

    public final void setPopupWindow(Function0<? extends C0OAI> getPopupWindow) {
        Intrinsics.checkNotNullParameter(getPopupWindow, "getPopupWindow");
        this.f = getPopupWindow;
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.liv.ir.lis7.ent53.IronListHeaderEntryView", "com_bytedance_android_livesdk_livecommerce_iron_listheader_entry_IronListHeaderEntryView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IronListHeaderEntryView(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        PluginResourcesKt.inflate(context, R.layout.__res_0x7f0d0dfb, this, true);
        setClipChildren(false);
        setClipToPadding(false);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.fc5);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.a = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ht3);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.b = (ECDraweeView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ht4);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.c = (ECLottieAnimationView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
    }

    private final void setEntryInfo(ECPromotionEntry eCPromotionEntry) {
        if (eCPromotionEntry != null) {
            this.a.setText(eCPromotionEntry.getTitle());
            ECColorUtils eCColorUtils = ECColorUtils.INSTANCE;
            String color = eCPromotionEntry.getColor();
            eCColorUtils.getClass();
            Integer numLIZIZ = ECColorUtils.LIZIZ(color);
            if (numLIZIZ != null) {
                this.a.setTextColor(numLIZIZ.intValue());
            }
            if (eCPromotionEntry.getType() == 3) {
                ExtensionsKt.gone(this.b);
                ExtensionsKt.visible(this.c);
            } else {
                ExtensionsKt.visible(this.b);
                ExtensionsKt.gone(this.c);
                ImageHelper.LJ(this.b, eCPromotionEntry.getIcon(), new C1886380z4z("ec_live", "promotion_list_promotion_list_top_image"), null, null, 120);
            }
        }
    }

    public final void LIZ(ECPromotionEntry eCPromotionEntry, C0OJ6 c0oj6, Map<String, String> map) {
        String str;
        InterfaceC624230OTq interfaceC624230OTq;
        this.d = map;
        if (c0oj6 != null && (interfaceC624230OTq = c0oj6.d) != null) {
            ComponentLargeModeConfig componentLargeModeConfigLIZIZ = interfaceC624230OTq.LIZIZ("List", "List.Header.Entry.Icon");
            if (componentLargeModeConfigLIZIZ != null) {
                LargeModeConfigHelper.LIZ(this.b, componentLargeModeConfigLIZIZ);
            }
            ComponentLargeModeConfig componentLargeModeConfigLIZIZ2 = interfaceC624230OTq.LIZIZ("List", "List.Header.Entry.CartIcon");
            if (componentLargeModeConfigLIZIZ2 != null) {
                LargeModeConfigHelper.LIZ(this.c, componentLargeModeConfigLIZIZ2);
            }
            ComponentLargeModeConfig componentLargeModeConfigLIZIZ3 = interfaceC624230OTq.LIZIZ("List", "List.Header.Entry.Title");
            if (componentLargeModeConfigLIZIZ3 != null) {
                LargeModeConfigHelper.LIZ(this.a, componentLargeModeConfigLIZIZ3);
            }
        }
        if (eCPromotionEntry != null) {
            setEntryInfo(eCPromotionEntry);
            if (eCPromotionEntry.getType() != 7) {
                str = "bind_key_live_promotion_list";
            } else {
                str = null;
            }
            C321390Cc2.LIZIZ(this, null, str, new ALambdaS27S0500000_14(this, (IronListHeaderEntryView) eCPromotionEntry, (ECPromotionEntry) c0oj6, (C0OJ6) eCPromotionEntry, (ECPromotionEntry) map, (Map<String, String>) 0));
        }
    }
}
