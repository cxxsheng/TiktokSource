package com.bytedance.android.window.shop.widget;

import X.C0XNL;
import X.C606970Nka;
import X.C611010Nr6;
import X.RunnableC610980Nr3;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.android.ttcjpaysdk.base.ktextension.SharedPrefExtKt;
import com.bytedance.android.ec.sdk.helper.ECUserService;
import com.bytedance.android.ec.window.base.common.bubble.ECWindowBubbleStrategy;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.ui.base.widget.tablayout.ECTabLayout;
import com.bytedance.android.window.shop.widget.ECWindowTabLayout;
import com.bytedance.android.window.shop.widget.SubCategoryTypes;
import com.bytedance.android.window.shop.widget.SubCategoryView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes7.dex */
public final class SubCategoryView extends FrameLayout {
    public ECWindowTabLayout a;
    public C606970Nka b;

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.hc0);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.a = (ECWindowTabLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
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
                CatcherTrace.reportThrowable(e, "c.b.a.wi.sho1.w.SubCategoryView", "com_bytedance_android_window_shop_widget_SubCategoryView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZ(final C606970Nka data) {
        Intrinsics.checkNotNullParameter(data, "data");
        if (Intrinsics.areEqual(this.b, data)) {
            return;
        }
        this.b = data;
        ECWindowTabLayout eCWindowTabLayout = this.a;
        ECWindowTabLayout eCWindowTabLayout2 = null;
        if (eCWindowTabLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("subCategoryTab");
            eCWindowTabLayout = null;
        }
        eCWindowTabLayout.removeAllTabs();
        ((ArrayList) eCWindowTabLayout.a).clear();
        ((LinkedHashMap) eCWindowTabLayout.b).clear();
        eCWindowTabLayout.clearOnTabSelectedListeners();
        TimonTransmit.android_view_View_post(eCWindowTabLayout, new RunnableC610980Nr3(eCWindowTabLayout));
        eCWindowTabLayout.setSelectedTabIndicator(R.drawable.__res_0x7f085b7e);
        eCWindowTabLayout.setTabRippleColor(null);
        eCWindowTabLayout.addOnTabSelectedListener(new C611010Nr6());
        ECWindowTabLayout eCWindowTabLayout3 = this.a;
        if (eCWindowTabLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("subCategoryTab");
            eCWindowTabLayout3 = null;
        }
        eCWindowTabLayout3.LIZJ(data);
        ECWindowTabLayout eCWindowTabLayout4 = this.a;
        if (eCWindowTabLayout4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("subCategoryTab");
        } else {
            eCWindowTabLayout2 = eCWindowTabLayout4;
        }
        TimonTransmit.android_view_View_post(eCWindowTabLayout2, new Runnable() { // from class: X.0Nqd
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                View customView;
                final SubCategoryView subCategoryView = this.a;
                C606970Nka c606970Nka = data;
                subCategoryView.getClass();
                if (Intrinsics.areEqual(c606970Nka.k, SubCategoryTypes.SUB_LIVE_APPOINT.getType())) {
                    Iterator<C611000Nr5> it = c606970Nka.j.j.iterator();
                    int i = 0;
                    while (it.hasNext()) {
                        if (Intrinsics.areEqual(it.next().LIZ, SubCategoryTypes.SUB_LIVE_HOT.getType())) {
                            if (i != -1) {
                                final String currentUserId = ECUserService.INSTANCE.getCurrentUserId();
                                ECWindowTabLayout eCWindowTabLayout5 = subCategoryView.a;
                                if (eCWindowTabLayout5 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("subCategoryTab");
                                    eCWindowTabLayout5 = null;
                                }
                                ECTabLayout.Tab tabAt = eCWindowTabLayout5.getTabAt(i);
                                if (tabAt != null && (customView = tabAt.getCustomView()) != null) {
                                    Context context = subCategoryView.getContext();
                                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                                    if (!SharedPrefExtKt.getSharePref(context, "ec_window_live_point").getBoolean(currentUserId, false)) {
                                        new C617270O2w(customView, "更多直播热卖商品", new C471050ISm(13.0f, 4294967295L), CollectionsKt__CollectionsJVMKt.listOf(new ECWindowBubbleStrategy() { // from class: X.0NrG
                                            {
                                                Integer.valueOf(R.drawable.__res_0x7f082660);
                                                C357840Dtj.LIZIZ(0);
                                                C357840Dtj.LIZIZ(5);
                                            }
                                        }), new InterfaceC615970Nz6() { // from class: X.0Nqe
                                            @Override // X.InterfaceC615970Nz6
                                            public final void onDismiss() {
                                            }

                                            @Override // X.InterfaceC615970Nz6
                                            public final void onShow() {
                                                Context context2 = subCategoryView.getContext();
                                                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                                                SharedPrefExtKt.putBoolean(SharedPrefExtKt.getSharePref(context2, "ec_window_live_point"), currentUserId, true);
                                            }
                                        }, 312).LIZJ();
                                        return;
                                    }
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        i++;
                    }
                }
            }
        });
    }

    public final void LIZIZ(String str) {
        Object tag;
        if (str == null) {
            return;
        }
        ECWindowTabLayout eCWindowTabLayout = this.a;
        if (eCWindowTabLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("subCategoryTab");
            eCWindowTabLayout = null;
        }
        int tabCount = eCWindowTabLayout.getTabCount();
        for (int i = 0; i < tabCount; i++) {
            ECWindowTabLayout eCWindowTabLayout2 = this.a;
            if (eCWindowTabLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("subCategoryTab");
                eCWindowTabLayout2 = null;
            }
            ECTabLayout.Tab tabAt = eCWindowTabLayout2.getTabAt(i);
            if (tabAt != null) {
                tag = tabAt.getTag();
            } else {
                tag = null;
            }
            if (Intrinsics.areEqual(tag, str)) {
                ECWindowTabLayout eCWindowTabLayout3 = this.a;
                if (eCWindowTabLayout3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("subCategoryTab");
                    eCWindowTabLayout3 = null;
                }
                ECTabLayout.Tab tabAt2 = eCWindowTabLayout3.getTabAt(i);
                if (tabAt2 != null) {
                    tabAt2.select();
                }
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SubCategoryView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
