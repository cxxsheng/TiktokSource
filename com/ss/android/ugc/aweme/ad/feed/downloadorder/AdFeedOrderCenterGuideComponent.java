package com.ss.android.ugc.aweme.ad.feed.downloadorder;

import X.C146D;
import X.C1673740tY1;
import X.C1673830tYA;
import X.C19512111Fk;
import X.C929260aBF;
import X.C968610bCi;
import X.InterfaceC19266010It;
import X.InterfaceC944310aZW;
import Y.AObjectS177S0100000_40;
import android.text.TextUtils;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LiveData;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent;
import com.ss.android.ugc.aweme.commercialize.feed.AdFeedComponentEnum;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.profile.OrderType;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.xiaomi.mipush.sdk.Constants;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS871S0100000_40;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONObject;

/* loaded from: classes36.dex */
public final class AdFeedOrderCenterGuideComponent extends BaseAdFeedComponent {
    public volatile String A;
    public volatile boolean B;
    public boolean C;
    public final Lazy D;
    public final AObjectS177S0100000_40 E;
    public final AObjectS177S0100000_40 F;

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent
    public final InterfaceC944310aZW LJJL() {
        return AdFeedComponentEnum.AD_FEED_ORDER_CENTER_GUIDE;
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJJJJL() {
        C1673740tY1 c1673740tY1;
        C1673830tYA<C929260aBF> c1673830tYA;
        super.LJJJJJL();
        EventBusWrapper.register(this);
        Fragment fragment = this.a.getFragment();
        if (fragment != null && (c1673740tY1 = this.b) != null && (c1673830tYA = c1673740tY1.j) != null) {
            c1673830tYA.observe(fragment, this.F, false);
        }
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJJJLI() {
        C1673830tYA<C929260aBF> c1673830tYA;
        super.LJJJJLI();
        C1673740tY1 c1673740tY1 = this.b;
        if (c1673740tY1 != null && (c1673830tYA = c1673740tY1.j) != null) {
            c1673830tYA.removeObserver(this.F);
        }
        LiveData liveData = (LiveData) this.D.getValue();
        if (liveData != null) {
            liveData.removeObserver(this.E);
        }
        this.A = "";
        this.C = false;
        this.B = false;
        EventBusWrapper.unregister(this);
    }

    public final void LJJLIIIJLJLI() {
        Object value;
        C1673830tYA c1673830tYA;
        LiveData liveData = (LiveData) this.D.getValue();
        if (liveData != null) {
            value = liveData.getValue();
        } else {
            value = null;
        }
        if (!Intrinsics.areEqual(value, Boolean.FALSE) && value != null) {
            Fragment fragment = this.a.getFragment();
            if (fragment != null && (c1673830tYA = (C1673830tYA) this.D.getValue()) != null) {
                c1673830tYA.observe(fragment, this.E, false);
                return;
            }
            return;
        }
        LJJLIIIJL();
    }

    public final void LJJLIIIJL() {
        AwemeRawAd awemeRawAdLIZIZ;
        JSONObject jSONObject;
        if (TextUtils.equals(AccountProxyService.get().userService().getCurUserId(), "0")) {
            return;
        }
        Aweme aweme = this.a.getAweme();
        if (aweme != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null) {
            JSONObject logExtraJSONObject = awemeRawAdLIZIZ.getLogExtraJSONObject();
            String strOptString = null;
            if (logExtraJSONObject != null) {
                strOptString = logExtraJSONObject.optString("compliance_data");
            }
            if (AwemeRawAdExtensions.LJIIZILJ(strOptString)) {
                JSONObject jSONObject2 = new JSONObject(strOptString);
                if (jSONObject2.has("ad") && (jSONObject = JSONObjectProtectorUtils.getJSONObject(jSONObject2, "ad")) != null) {
                    String strOptString2 = jSONObject.optString(Constants.PACKAGE_NAME);
                    Integer numValueOf = Integer.valueOf(jSONObject.optInt("landing_type"));
                    if (numValueOf != null && numValueOf.intValue() == 3 && Intrinsics.areEqual(strOptString2, this.A)) {
                        LJJLIIIJJIZ(OrderType.APP_DOWNLOAD);
                    }
                }
            }
            this.A = "";
        }
        this.B = false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdFeedOrderCenterGuideComponent(C146D provider) {
        super(provider);
        Intrinsics.checkNotNullParameter(provider, "provider");
        this.A = "";
        this.D = LazyKt__LazyJVMKt.lazy(new ALambdaS871S0100000_40(provider, 55));
        this.E = new AObjectS177S0100000_40(this, 24);
        this.F = new AObjectS177S0100000_40(this, 25);
    }

    public final void LJJLIIIJJIZ(OrderType orderType) {
        String aid;
        InterfaceC19266010It orderCenterManager = C19512111Fk.LIZIZ.getOrderCenterManager();
        Pair[] pairArr = new Pair[2];
        pairArr[0] = TuplesKt.to("enter_from", String.valueOf(this.a.getEventType()));
        Aweme aweme = this.a.getAweme();
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        pairArr[1] = TuplesKt.to("group_id", String.valueOf(aid));
        orderCenterManager.LIZ(orderType, MapsKt__MapsKt.mutableMapOf(pairArr));
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onHandleDownload(C968610bCi orderEvent) {
        C1673830tYA<C929260aBF> c1673830tYA;
        C929260aBF value;
        Intrinsics.checkNotNullParameter(orderEvent, "orderEvent");
        String str = orderEvent.LIZ;
        if (Intrinsics.areEqual(str, "download")) {
            this.B = true;
            String str2 = orderEvent.LIZIZ;
            if (str2 == null) {
                str2 = "";
            }
            this.A = str2;
            C1673740tY1 c1673740tY1 = this.b;
            if (c1673740tY1 != null && (c1673830tYA = c1673740tY1.j) != null && (value = c1673830tYA.getValue()) != null && value.LIZ) {
                LJJLIIIJLJLI();
                return;
            }
            return;
        }
        if (!Intrinsics.areEqual(str, "clue")) {
            return;
        }
        this.C = true;
    }
}
