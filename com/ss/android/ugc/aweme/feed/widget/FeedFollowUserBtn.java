package com.ss.android.ugc.aweme.feed.widget;

import X.C08WD;
import X.C0XNL;
import X.C19388010mR;
import X.InterfaceC1105210el2;
import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.apm.util.ThreadUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.common.rebranding.NiceWidthTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.bizlogic.follow.greeting.FamiliarFollowBtnDowngradeSettings;
import com.ss.android.ugc.aweme.goldbooster_api.IGoldFamiliarFollowService;
import com.ss.android.ugc.aweme.profile.FunctoolsKt;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.service.RelationService;
import com.ss.android.ugc.aweme.views.RoundedFrameLayout;
import com.ss.android.ugc.campaign.api.coin.ICoinShareManagerService;
import com.ss.android.ugc.campaign.coin.task.service.CoinShareManagerServiceImpl;
import defpackage.v2;
import java.util.HashMap;
import java.util.concurrent.Callable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes33.dex */
public final class FeedFollowUserBtn extends C08WD {
    public final Lazy o;
    public User p;
    public float q;

    @Override // X.C08WD
    public float getDefaultWidth() {
        return this.q;
    }

    @Override // X.C08WD, com.ss.android.ugc.aweme.following.ui.view.FollowUserBtn
    public int getLayout() {
        return R.layout.__res_0x7f0d10d2;
    }

    private final IGoldFamiliarFollowService getGoldFamiliarService() {
        Object value = this.o.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (IGoldFamiliarFollowService) value;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        CoinShareManagerServiceImpl.LJJIJLIJ().LJJIIJ(null);
    }

    public final void LJIIIIZZ() {
        if (Intrinsics.areEqual(this.a.getText().toString(), "关注")) {
            setMainBtnText("关注一下");
        } else {
            if (!Intrinsics.areEqual(this.a.getText().toString(), "回关")) {
                return;
            }
            setMainBtnText("回关一下");
        }
    }

    @Override // X.C08WD
    public void setDefaultWidth(float f) {
        this.q = f;
    }

    private final void setMainBtnText(CharSequence charSequence) {
        String uid;
        ICoinShareManagerService iCoinShareManagerServiceLJJIJLIJ = CoinShareManagerServiceImpl.LJJIJLIJ();
        FunctoolsKt.LIZIZ(this);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setMainBtnText: mUser:");
        User user = this.p;
        if (user != null) {
            uid = user.getUid();
        } else {
            uid = null;
        }
        sb.append(uid);
        StringBuilderCache.release(sb);
        LJI(charSequence, iCoinShareManagerServiceLJJIJLIJ, true);
    }

    @Override // X.C08WD, com.ss.android.ugc.aweme.following.ui.view.FollowUserBtn, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.w.FeedFollowUserBtn", "com_ss_android_ugc_aweme_feed_widget_FeedFollowUserBtn_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final CharSequence LJFF(int i) throws Resources.NotFoundException {
        String uid;
        int i2;
        RelationService relationService = RelationService.INSTANCE;
        relationService.promoteService().LIZLLL();
        C19388010mR c19388010mR = C19388010mR.LIZ;
        Context context = getContext();
        User user = this.p;
        if (user != null) {
            uid = user.getUid();
        } else {
            uid = null;
        }
        int lineHeight = this.a.getLineHeight();
        Resources resources = getResources();
        if (i != 1) {
            if (i != 2) {
                i2 = R.string.__res_0x7f113291;
            } else {
                i2 = R.string.__res_0x7f1125b7;
            }
        } else {
            i2 = R.string.__res_0x7f1132a2;
        }
        CharSequence text = resources.getText(i2);
        Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
        relationService.promoteService().LIZIZ();
        return c19388010mR.LIZIZ(context, i, uid, lineHeight, text, !FamiliarFollowBtnDowngradeSettings.LIZ.LIZIZ(), 0);
    }

    @Override // com.ss.android.ugc.aweme.following.ui.view.FollowUserBtn
    public void setFollowButtonTextAndIcon(int i) throws Resources.NotFoundException {
        CharSequence text = getResources().getText(R.string.__res_0x7f11314f);
        Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
        setMainBtnText(text);
        if (i == 1) {
            setMainBtnText("回关");
        } else {
            setMainBtnText("关注");
        }
        setFollowButtonStyle(-1);
        NiceWidthTextView niceWidthTextView = this.a;
        if (niceWidthTextView != null && niceWidthTextView.getText() != null) {
            NiceWidthTextView niceWidthTextView2 = this.a;
            StringBuilder sb = StringBuilderCache.get();
            sb.append((Object) this.a.getText());
            sb.append("，按钮");
            niceWidthTextView2.setContentDescription(StringBuilderCache.release(sb));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FeedFollowUserBtn(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.o = LazyKt__LazyJVMKt.lazy(AFLambdaS336S0000000_38.get$arr$(309));
        new HashMap();
        this.q = 126.5f;
    }

    @Override // X.C08WD, com.ss.android.ugc.aweme.following.ui.view.FollowUserBtn, X.InterfaceC1382030lxW
    public final void LJIIIZ(int i, int i2) throws Resources.NotFoundException {
        setVisibility(0);
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i == 4) {
                            setFollowButtonStyle(-1);
                            setMainBtnText(LJFF(i));
                            this.a.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f060095));
                            this.a.setBackground(getResources().getDrawable(R.drawable.__res_0x7f081d34));
                        }
                    } else {
                        setVisibility(8);
                    }
                } else {
                    setFollowButtonStyle(-1);
                    setMainBtnText(LJFF(i));
                    this.a.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f060095));
                    this.a.setBackground(getResources().getDrawable(R.drawable.__res_0x7f081d34));
                }
            } else {
                setMainBtnText(LJFF(i));
                setFollowButtonStyle(-1);
                this.a.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f060095));
                this.a.setBackground(getResources().getDrawable(R.drawable.__res_0x7f081d34));
            }
        } else {
            setFollowButtonTextAndIcon(i2);
            this.a.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.ConstTextInverse));
            this.a.setBackground(getResources().getDrawable(R.drawable.__res_0x7f0841e6));
        }
        this.b = i;
        if (i == 0) {
            IGoldFamiliarFollowService goldFamiliarService = getGoldFamiliarService();
            User user = this.p;
            if (user != null) {
                user.getUid();
            }
            goldFamiliarService.LJIIZILJ();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [X.0enE] */
    @Override // X.C08WD, com.ss.android.ugc.aweme.following.ui.view.FollowUserBtn
    public final void LIZJ(Context context, AttributeSet attributeSet, int i) {
        super.LIZJ(context, attributeSet, i);
        CoinShareManagerServiceImpl.LJJIJLIJ().LJJIIJ(new InterfaceC1105210el2() { // from class: X.0enE
            @Override // X.InterfaceC1104470ejq
            public final void LJFF() {
                this.a.LJI("#{invalid_string}", null, true);
            }

            @Override // X.InterfaceC1104470ejq
            public final void LJIIZILJ(String feedUrl) {
                Intrinsics.checkNotNullParameter(feedUrl, "feedUrl");
                this.a.LJI("#{invalid_string}", null, false);
            }
        });
        RoundedFrameLayout roundedFrameLayout = (RoundedFrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._37n_res_0x7f0ac3a9);
        if (roundedFrameLayout != null) {
            roundedFrameLayout.setRadius(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        }
    }

    public final void LJI(final CharSequence charSequence, final ICoinShareManagerService iCoinShareManagerService, final boolean z) {
        if (!ThreadUtils.isMainThread()) {
            Task.call(new Callable() { // from class: X.0enF
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    this.a.LJI(charSequence, iCoinShareManagerService, z);
                    return Unit.INSTANCE;
                }
            }, Task.UI_THREAD_EXECUTOR);
            return;
        }
        if (Intrinsics.areEqual(String.valueOf(charSequence), "#{invalid_string}")) {
            charSequence = this.a.getText();
        }
        if (z) {
            this.a.setText(charSequence);
            NiceWidthTextView niceWidthTextView = this.a;
            StringBuilder sb = StringBuilderCache.get();
            sb.append((Object) charSequence);
            sb.append("，按钮");
            niceWidthTextView.setContentDescription(StringBuilderCache.release(sb));
        }
    }
}
