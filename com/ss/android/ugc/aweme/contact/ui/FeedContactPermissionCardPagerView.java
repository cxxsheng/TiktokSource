package com.ss.android.ugc.aweme.contact.ui;

import X.AbstractC21647719h2;
import X.C0XNL;
import X.C105T;
import X.C1146250fpE;
import X.C19343610fH;
import X.C19351510gY;
import X.C19351710ga;
import X.C19351810gb;
import X.C19352310gg;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.bigcard.AbsFeedCardPagerView;
import com.ss.android.ugc.aweme.contact.experiment.FeedContactPermissionCardUIConfigExp;
import com.ss.android.ugc.aweme.contact.manager.FeedContactPermissionCardExitActionType;
import com.ss.android.ugc.aweme.familiar.service.FamiliarTabService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class FeedContactPermissionCardPagerView extends AbsFeedCardPagerView {
    public static final Set<String> q = new LinkedHashSet();

    /* renamed from: m, reason: collision with root package name */
    public final String f9265m;
    public final FeedContactPermissionCardView n;
    public boolean o;
    public final Lazy p;

    @Override // X.InterfaceC1675930tbY
    public final void LIZIZ() {
    }

    @Override // X.InterfaceC1675930tbY
    public final void W0(int i) {
    }

    @Override // X.InterfaceC1675930tbY
    public final void X0() {
    }

    @Override // X.InterfaceC1675930tbY
    public final void Y0() {
    }

    @Override // com.ss.android.ugc.aweme.bigcard.AbsFeedCardPagerView, X.InterfaceC1675930tbY
    public int getViewHolderType() {
        return 41;
    }

    @Override // com.ss.android.ugc.aweme.bigcard.AbsFeedCardPagerView
    public FeedContactPermissionCardView getMCardView() {
        return this.n;
    }

    @Override // com.ss.android.ugc.aweme.bigcard.AbsFeedCardPagerView, android.view.View, X.InterfaceC1675930tbY
    public String getTag() {
        return this.f9265m;
    }

    private final AbstractC21647719h2 getMStateManager() {
        return (AbstractC21647719h2) this.p.getValue();
    }

    @Override // com.ss.android.ugc.aweme.bigcard.AbsFeedCardPagerView
    public String getDefaultBgUrl() {
        String strLIZ = FeedContactPermissionCardUIConfigExp.LIZ().LIZ();
        if (strLIZ == null) {
            return "https://p3.douyinpic.com/aweme-client-static-resource/feed-contact-permission-card-background.png~tplv-obj.image";
        }
        return strLIZ;
    }

    @Override // com.ss.android.ugc.aweme.bigcard.AbsFeedCardPagerView, X.InterfaceC1675930tbY
    public int getAwemeType() {
        if (Intrinsics.areEqual(getEventType(), "homepage_hot")) {
            return 145;
        }
        return 4010;
    }

    @Override // X.InterfaceC19352610gj
    public final void LIZJ() {
        this.o = true;
        Set<String> set = C19351810gb.LIZ;
        String cardId = getAwemeUniqueKey();
        Intrinsics.checkNotNullParameter(cardId, "cardId");
        Set<String> set2 = C19351810gb.LIZIZ.get("directly_pass");
        if (set2 != null && set2.contains(cardId)) {
            C19351810gb.LIZIZ().storeInt(C19351810gb.LIZLLL("directly_pass"), Math.max(C19351810gb.LIZIZ().getInt(r3, 0) - 1, 0));
        }
    }

    @Override // com.ss.android.ugc.aweme.bigcard.AbsFeedCardPagerView
    public final void LJFF(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        C19351510gY.LIZ(msg);
    }

    @Override // X.InterfaceC1675930tbY
    public final void Z0(Boolean bool) {
        if (!this.o) {
            Set<String> set = C19351810gb.LIZ;
            C19351810gb.LJ("directly_pass", getAwemeUniqueKey());
        }
    }

    @Override // com.ss.android.ugc.aweme.bigcard.AbsFeedCardPagerView, X.InterfaceC1675930tbY
    public final void bind(Aweme aweme) {
        this.h = aweme;
        getMCardView().k = aweme;
        LIZLLL();
    }

    @Override // com.ss.android.ugc.aweme.bigcard.AbsFeedCardPagerView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.con21.ui.FeedContactPermissionCardPagerView", "com_ss_android_ugc_aweme_contact_ui_FeedContactPermissionCardPagerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        AbstractC21647719h2 mStateManager = getMStateManager();
        if (mStateManager != null) {
            mStateManager.Ol1("FeedContactPermissionCardPagerView#onInterceptTouchEvent", false);
        }
        Boolean boolValueOf = Boolean.valueOf(super.onInterceptTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZIZ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.con21.ui.FeedContactPermissionCardPagerView", "com_ss_android_ugc_aweme_contact_ui_FeedContactPermissionCardPagerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // com.ss.android.ugc.aweme.bigcard.AbsFeedCardPagerView, X.InterfaceC1675930tbY
    public final void onViewHolderSelected(int i) {
        super.onViewHolderSelected(i);
        this.o = false;
        Set<String> set = C19351810gb.LIZ;
        String cardId = getAwemeUniqueKey();
        Intrinsics.checkNotNullParameter(cardId, "cardId");
        if (C19351810gb.LIZ.add(cardId)) {
            C19351810gb.LIZIZ().storeLong("key_long_last_show_timestamp", System.currentTimeMillis());
            String string = C19351810gb.LIZIZ().getString("key_erased_exit_type", null);
            if (string != null && string.length() != 0) {
                C19351810gb.LIZIZ().erase("key_erased_exit_type");
                FeedContactPermissionCardExitActionType.Companion.getClass();
                Set<String> set2 = C19351710ga.LIZIZ;
                ArrayList arrayList = new ArrayList();
                for (Object obj : set2) {
                    if (!Intrinsics.areEqual(obj, string)) {
                        arrayList.add(obj);
                    }
                }
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    String str = (String) it.next();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("eraseExitActionIfNeeded: erasedType=");
                    sb.append(string);
                    sb.append(", will erase=");
                    sb.append(str);
                    C19351510gY.LIZ(StringBuilderCache.release(sb));
                    C19351810gb.LIZ(str);
                }
            }
        }
        if (q.add(getAwemeUniqueKey())) {
            C105T mobService = C19343610fH.LIZIZ.getMobService();
            C1146250fpE c1146250fpE = new C1146250fpE();
            c1146250fpE.LIZJ(getEventType());
            c1146250fpE.LIZIZ("show");
            c1146250fpE.LJ("big_card");
            mobService.LIZIZ(c1146250fpE.LIZ());
            if (Intrinsics.areEqual(getEventType(), "homepage_familiar")) {
                FamiliarTabService.INSTANCE.getFamiliarFeedNonVideoContentControlManager().LIZIZ(getAwemeUniqueKey());
            }
        }
        EventBusWrapper.post(new C19352310gg(2, getMEventType(), 4));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FeedContactPermissionCardPagerView(Context context, String eventType) {
        super(context, eventType);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        this.f9265m = "FeedContactPermissionCardPagerView";
        LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d0a9c, this);
        ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.container);
        FeedContactPermissionCardView feedContactPermissionCardView = new FeedContactPermissionCardView(context, this);
        feedContactPermissionCardView.setId(R.id.eyb);
        SceneContextHookUtil.setViewInvokePoint(feedContactPermissionCardView, "com.ss.android.ugc.aweme.contact.ui.FeedContactPermissionCardPagerView.<init>()");
        viewGroup.addView(feedContactPermissionCardView, new FrameLayout.LayoutParams(-1, -1));
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.eyb);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.n = (FeedContactPermissionCardView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.p = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS859S0100000_28(context, 193));
        super.LJ();
        getMCardView().LJIIIZ();
    }
}
