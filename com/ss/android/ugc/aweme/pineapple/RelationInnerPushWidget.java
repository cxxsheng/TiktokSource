package com.ss.android.ugc.aweme.pineapple;

import X.C0XNL;
import Y.ACListenerS42S0100000_4;
import android.net.Uri;
import android.view.MotionEvent;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.CircleImageView;
import com.ss.android.ugc.aweme.innerpush.api.IInnerPushService;
import com.ss.android.ugc.aweme.innerpush.api.banner.BannerInfo;
import com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView;
import com.ss.android.ugc.aweme.innerpush.api.model.InnerPushMobParams;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import com.ss.android.ugc.aweme.utils.ViewExtentionKt;
import defpackage.v2;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS323S0000000_25;
import kotlin.jvm.internal.ALambdaS856S0100000_25;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class RelationInnerPushWidget extends BaseBannerView {
    public final Map<String, String> a;
    public final Function1<View, Unit> b;
    public final Lazy c;
    public final Lazy d;
    public final Lazy e;
    public final Lazy f;
    public final Lazy g;
    public final Lazy h;
    public final Lazy i;
    public final Lazy j;

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView
    public void setActionListener(Function1<? super Integer, Unit> function1) {
    }

    public static final class InnerPushContent extends BannerInfo {
        public final String btnText;
        public final String iconUrl;
        public final String subtitle;
        public final String title;
        public final String titlePrefix;
        public final String titleSuffix;

        public final String getBtnText() {
            return this.btnText;
        }

        public final String getIconUrl() {
            return this.iconUrl;
        }

        public final String getSubtitle() {
            return this.subtitle;
        }

        public final String getTitle() {
            return this.title;
        }

        public final String getTitlePrefix() {
            return this.titlePrefix;
        }

        public final String getTitleSuffix() {
            return this.titleSuffix;
        }

        public InnerPushContent(String iconUrl, String titlePrefix, String title, String titleSuffix, String subtitle, String btnText) {
            Intrinsics.checkNotNullParameter(iconUrl, "iconUrl");
            Intrinsics.checkNotNullParameter(titlePrefix, "titlePrefix");
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(titleSuffix, "titleSuffix");
            Intrinsics.checkNotNullParameter(subtitle, "subtitle");
            Intrinsics.checkNotNullParameter(btnText, "btnText");
            this.iconUrl = iconUrl;
            this.titlePrefix = titlePrefix;
            this.title = title;
            this.titleSuffix = titleSuffix;
            this.subtitle = subtitle;
            this.btnText = btnText;
        }
    }

    public final Map<String, String> getExtraMob() {
        return this.a;
    }

    private final DmtTextView getBtnRight() {
        return (DmtTextView) this.i.getValue();
    }

    private final IInnerPushService getInnerPushService() {
        return (IInnerPushService) this.j.getValue();
    }

    private final CircleImageView getIvIcon() {
        return (CircleImageView) this.h.getValue();
    }

    private final DmtTextView getTvSubtitle() {
        return (DmtTextView) this.g.getValue();
    }

    private final DmtTextView getTvTitle() {
        return (DmtTextView) this.c.getValue();
    }

    private final DmtTextView getTvTitlePrefix() {
        return (DmtTextView) this.d.getValue();
    }

    private final DmtTextView getTvTitleSuffix() {
        return (DmtTextView) this.e.getValue();
    }

    private final DmtTextView getTvTitleSuffixFake() {
        return (DmtTextView) this.f.getValue();
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView
    public final void onWindowShow() {
        LIZ(new InnerPushMobParams("show", MapsKt__MapsKt.toMutableMap(this.a), ""));
    }

    private final void setTitleSuffix(String str) {
        getTvTitleSuffix().setText(str);
        getTvTitleSuffixFake().setText(str);
    }

    public final void LIZ(InnerPushMobParams innerPushMobParams) {
        IInnerPushService innerPushService = getInnerPushService();
        if (innerPushService != null) {
            innerPushService.logInnerPush(innerPushMobParams, null);
        }
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView
    public final void onWindowDismiss(boolean z) {
        if (z) {
            LIZ(new InnerPushMobParams("slide_up", MapsKt__MapsKt.toMutableMap(this.a), ""));
        }
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pin1.rel40", "com_ss_android_ugc_aweme_pineapple_RelationInnerPushWidget_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView
    public final void showBannerContent(BannerInfo content) {
        boolean z;
        Intrinsics.checkNotNullParameter(content, "content");
        if (!(content instanceof InnerPushContent)) {
            return;
        }
        InnerPushContent innerPushContent = (InnerPushContent) content;
        getTvTitlePrefix().setText(innerPushContent.getTitlePrefix());
        DmtTextView tvTitlePrefix = getTvTitlePrefix();
        Intrinsics.checkNotNullExpressionValue(tvTitlePrefix, "<get-tvTitlePrefix>(...)");
        if (innerPushContent.getTitlePrefix().length() > 0) {
            z = true;
        } else {
            z = false;
        }
        ViewExtentionKt.LIZIZ(tvTitlePrefix, z);
        getTvTitle().setText(innerPushContent.getTitle());
        getTvSubtitle().setText(innerPushContent.getSubtitle());
        setTitleSuffix(innerPushContent.getTitleSuffix());
        getBtnRight().setText(innerPushContent.getBtnText());
        if (innerPushContent.getIconUrl().length() > 0) {
            try {
                getIvIcon().setImageURI(Uri.parse(((InnerPushContent) content).getIconUrl()), (Object) null);
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pin1.rel40", "sbancon2", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(getRootView(), new ACListenerS42S0100000_4(this, 453));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public RelationInnerPushWidget(Map<String, String> extraMob, Function1<? super View, Unit> clickCallback) {
        Intrinsics.checkNotNullParameter(extraMob, "extraMob");
        Intrinsics.checkNotNullParameter(clickCallback, "clickCallback");
        this.a = extraMob;
        this.b = clickCallback;
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS856S0100000_25(this, 260));
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS856S0100000_25(this, 261));
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS856S0100000_25(this, 262));
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS856S0100000_25(this, 263));
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS856S0100000_25(this, 259));
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS856S0100000_25(this, 258));
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS856S0100000_25(this, 257));
        this.j = LazyKt__LazyJVMKt.lazy(AFLambdaS323S0000000_25.get$arr$(389));
        View viewInflate = View.inflate(getContext(), R.layout.__res_0x7f0d2cba, this);
        Intrinsics.checkNotNull(viewInflate);
        ViewExtensionFunctionsKt.onDebounceClick(500L, viewInflate, new ALambdaS888S0100000_4(this, 627));
    }
}
