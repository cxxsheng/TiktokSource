package com.bytedance.ies.ugc.aweme.learning.feed.card.viewholder;

import X.C1AIH;
import X.C1AII;
import X.C1AIX;
import X.C1AKZ;
import X.C1EH0;
import X.C2322551Fow;
import X.C414000G5b;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.view.View;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.hunter.base.HunterContainerView;
import com.bytedance.ies.hunter.data.HunterConfig;
import com.bytedance.ies.hunter.data.HunterDynamicData;
import com.bytedance.ies.ugc.aweme.learning.experiment.LearningFeedVideoCardExperiment;
import com.bytedance.ies.ugc.aweme.learning.feed.card.viewholder.LearningCommonLynxCardHolder;
import com.bytedance.ies.ugc.aweme.learning.feed.card.viewholder.base.LearningBaseCardHolder;
import com.bytedance.ies.ugc.aweme.learning.model.LearnFeedCommonCardStruct;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes42.dex */
public final class LearningCommonLynxCardHolder extends LearningBaseCardHolder {
    public final HunterContainerView n;
    public int o;
    public final Lazy p;
    public final C1AIH q;
    public final C1AII r;

    @Override // com.bytedance.ies.ugc.aweme.learning.feed.card.viewholder.base.LearningBaseCardHolder
    public final boolean l2() {
        return true;
    }

    @Override // com.bytedance.ies.ugc.aweme.learning.feed.card.viewholder.base.LearningBaseCardHolder
    public final boolean m2() {
        return true;
    }

    @Override // com.bytedance.ies.ugc.aweme.learning.feed.card.viewholder.base.LearningBaseCardHolder
    public final boolean o2() {
        return false;
    }

    @Override // com.bytedance.ies.ugc.aweme.learning.feed.card.viewholder.base.LearningBaseCardHolder
    public final void onCellShow() {
        this.n.LJIIZILJ("show_learn_card", null);
    }

    @Override // com.bytedance.ies.ugc.aweme.learning.feed.card.viewholder.base.LearningBaseCardHolder, X.AbstractC2180911AGw
    public final void onUnbind() {
        super.onUnbind();
        this.n.unregisterListener("close_learn_card", this.q);
        this.n.unregisterListener("learn_card_status_change", this.r);
        this.n.destroy();
    }

    public final void q2() {
        if (LearningFeedVideoCardExperiment.LIZ()) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.g, R.id.ol7);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
            ViewExtensionsKt.LJIIIIZZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        }
    }

    @Override // com.bytedance.ies.ugc.aweme.learning.feed.card.viewholder.base.LearningBaseCardHolder, X.AbstractC2180911AGw
    public final void h2() throws JSONException {
        super.h2();
        if (LearningFeedVideoCardExperiment.LIZ()) {
            View view = this.g;
            Context context = this.h.getFragment().getContext();
            Drawable drawable = null;
            Context context2 = null;
            if (context != null) {
                Context context3 = new C1AKZ(context).LIZ;
                if (context3 != null) {
                    context2 = context3;
                } else {
                    Intrinsics.throwUninitializedPropertyAccessException("whiteThemedContext");
                }
                drawable = ContextCompat.getDrawable(context2, R.drawable.__res_0x7f0841bd);
            }
            view.setBackground(drawable);
        } else {
            View view2 = this.g;
            view2.setBackground(ContextCompat.getDrawable(view2.getContext(), R.drawable.__res_0x7f0841bd));
        }
        if (LearningFeedVideoCardExperiment.LIZ()) {
            this.n.getLayoutParams().height = ((int) ((i2() * 4.0f) / 3.0f)) + DuxUnitExtensionKt.dp2px(87);
        } else {
            this.n.getLayoutParams().height = -2;
        }
        p2();
    }

    public final void p2() throws JSONException {
        C414000G5b c414000G5b;
        LearnFeedCommonCardStruct learnFeedCommonCardStructLIZLLL;
        String aid;
        Object objCreateFailure;
        Object otherParam;
        Aweme aweme = this.c;
        if (aweme != null && (c414000G5b = (C414000G5b) aweme.getOtherParam(aweme.getAid())) != null && (learnFeedCommonCardStructLIZLLL = c414000G5b.LIZLLL()) != null) {
            String lynxData = learnFeedCommonCardStructLIZLLL.getLynxData();
            JSONObject jSONObject = new JSONObject();
            String nickname = AccountProxyService.userService().getCurUser().getNickname();
            Object obj = "";
            if (nickname == null) {
                nickname = "";
            }
            jSONObject.put("user_name", nickname);
            jSONObject.put("position", this.d);
            jSONObject.put("border_radius", 8.0d);
            jSONObject.put("cardHeight", this.n.getLayoutParams().height);
            jSONObject.put("cardWidth", DuxUnitExtensionKt.LIZLLL(this.b, i2()));
            Aweme aweme2 = this.c;
            if (aweme2 == null || (aid = aweme2.getAid()) == null) {
                aid = "";
            }
            jSONObject.put("card_id", aid);
            Aweme aweme3 = this.c;
            if (aweme3 != null && (otherParam = aweme3.getOtherParam("card_status")) != null) {
                obj = otherParam;
            }
            jSONObject.put("card_status", obj);
            HunterDynamicData hunterDynamicData = new HunterDynamicData(lynxData, jSONObject, null, null, null, null, null, null, 1020);
            try {
                Uri uri = Uri.parse(learnFeedCommonCardStructLIZLLL.getSchema());
                HunterContainerView hunterContainerView = this.n;
                Intrinsics.checkNotNull(uri);
                hunterContainerView.LIZ(uri, hunterDynamicData, new HunterConfig(null, new C1EH0(uri), null, null, false, null, null, 117), (C2322551Fow) this.p.getValue());
                this.n.registerListener("close_learn_card", this.q);
                this.n.registerListener("learn_card_status_change", this.r);
                objCreateFailure = Unit.INSTANCE;
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.lea.f.car.vie.lea13", "lolycar", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
                k2().s.postValue(this.c);
                q2();
            }
            Result.m1865boximpl(objCreateFailure);
            return;
        }
        k2().s.postValue(this.c);
        q2();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v6, types: [X.1AIH] */
    /* JADX WARN: Type inference failed for: r0v7, types: [X.1AII] */
    public LearningCommonLynxCardHolder(View view, C1AIX vhContext) {
        super(view, vhContext);
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(vhContext, "vhContext");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ola);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.n = (HunterContainerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.p = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS877S0100000_46(this, 64));
        this.q = new JsEventSubscriber() { // from class: X.1AIH
            @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
            public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
                Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
                LearningCommonLynxCardHolder learningCommonLynxCardHolder = this.a;
                learningCommonLynxCardHolder.k2().s.postValue(learningCommonLynxCardHolder.c);
            }
        };
        this.r = new JsEventSubscriber() { // from class: X.1AII
            @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
            public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
                String string;
                String aid;
                Aweme aweme;
                String string2;
                Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
                XReadableMap params = jsEvent.getParams();
                String str = "";
                if (params == null || (string = params.getString("card_id")) == null) {
                    string = "";
                }
                XReadableMap params2 = jsEvent.getParams();
                if (params2 != null && (string2 = params2.getString("card_status")) != null) {
                    str = string2;
                }
                Aweme aweme2 = this.a.c;
                if (aweme2 != null) {
                    aid = aweme2.getAid();
                } else {
                    aid = null;
                }
                if (Intrinsics.areEqual(string, aid) && (aweme = this.a.c) != null) {
                    aweme.putOtherParams("card_status", str);
                }
            }
        };
    }
}
