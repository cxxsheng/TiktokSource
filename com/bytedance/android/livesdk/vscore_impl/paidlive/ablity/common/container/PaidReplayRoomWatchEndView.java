package com.bytedance.android.livesdk.vscore_impl.paidlive.ablity.common.container;

import X.AbstractC1730806jP;
import X.C07PL;
import X.C07UP;
import X.C0XNL;
import X.C1730506jM;
import X.C1730606jN;
import X.C1730906jQ;
import X.C1750406mZ;
import X.C1756906nc;
import X.C18404072p;
import X.C1915807Vp;
import X.C1HTI;
import X.C442650HHg;
import X.InterfaceC1162704Zy;
import X.InterfaceC1753706n6;
import X.InterfaceC1910507To;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.monitor.SafetyGuard;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.livesdk.chatroom.view.BlurImageView;
import com.bytedance.android.livesdk.chatroom.vs_base.base.ReplayDataContext;
import com.bytedance.android.livesdk.chatroom.vs_base.base.ReplayFragmentScope;
import com.bytedance.android.livesdk.chatroom.vs_base.base.setting.VSSettingKeys;
import com.bytedance.android.livesdk.chatroom.vs_base.base.util.ReplayRoomFragmentScopeUtil;
import com.bytedance.android.livesdk.vscore_api.paid.PaidSceneEnum;
import com.bytedance.android.livesdk.vscore_api.paidlive.scope.IPaidSceneScope;
import com.bytedance.android.livesdk.vscore_impl.paidlive.ablity.common.container.PaidReplayRoomWatchEndView;
import com.bytedance.android.livesdkapi.util.InfraKotlinExtsKt;
import com.bytedance.android.livesdkapi.view.IRenderView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.videoshop.context.VideoContext;
import com.ss.android.videoshop.mediaview.SimpleMediaView;
import defpackage.v2;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__MutableCollectionsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS834S0100000_3;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes34.dex */
public class PaidReplayRoomWatchEndView extends ConstraintLayout implements C07PL, View.OnTouchListener {
    public final IPaidSceneScope a;
    public final String b;
    public final Lazy c;
    public final Lazy d;
    public final Lazy e;
    public final Lazy f;
    public final Lazy g;
    public final Lazy h;
    public final Lazy i;
    public C07UP j;
    public boolean k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f6929m;
    public View n;
    public Function0<Unit> o;
    public final C1730906jQ p;

    @Override // X.C07PL
    public final void bo0() {
    }

    public int getLayoutId() {
        return R.layout.__res_0x7f0d4014;
    }

    @Override // X.C07PL
    public final void logTempMaskShow() {
    }

    @Override // X.C07PL
    public final void onEnter() {
    }

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    public final boolean getHasInitRootView() {
        return this.f6929m;
    }

    public final boolean getHasRender() {
        return this.k;
    }

    public String getLogT() {
        return this.b;
    }

    public final IPaidSceneScope getScope() {
        return this.a;
    }

    public final C07UP getTempWatchEndViewUiInfo() {
        return this.j;
    }

    private final DataCenter getDataCenter() {
        return this.a.getPaidScopeDataProvider().getDataCenter();
    }

    private final View getMBuyBtn() {
        return (View) this.e.getValue();
    }

    private final TextView getMBuyBtnText() {
        return (TextView) this.f.getValue();
    }

    private final TextView getMDeliveryBtn() {
        return (TextView) this.g.getValue();
    }

    private final TextView getMPriceView() {
        return (TextView) this.h.getValue();
    }

    private final TextView getMSubTitle() {
        return (TextView) this.d.getValue();
    }

    private final TextView getMTitle() {
        return (TextView) this.c.getValue();
    }

    public final BlurImageView getMMask() {
        return (BlurImageView) this.i.getValue();
    }

    public final VideoContext getVideoContext() {
        return this.a.getPaidScopeDataProvider().getVideoContext();
    }

    private final Rect getBtnRect() {
        int width;
        View view = this.n;
        if (view == null) {
            return new Rect();
        }
        int[] iArr = new int[2];
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view, iArr);
        int height = 0;
        int i = iArr[0];
        int i2 = iArr[1];
        View view2 = this.n;
        if (view2 != null) {
            width = view2.getWidth();
        } else {
            width = 0;
        }
        int i3 = width + i;
        int i4 = iArr[1];
        View view3 = this.n;
        if (view3 != null) {
            height = view3.getHeight();
        }
        return new Rect(i, i2, i3, i4 + height);
    }

    @Override // X.C07PL
    public View getView() {
        if (!this.f6929m) {
            try {
                LayoutInflater.from(this.a.getPaidScopeDataProvider().getActivityContext()).inflate(getLayoutId(), this);
            } catch (Resources.NotFoundException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.vsc.pai.abl.com.con.pai6", "inroov", "android/content/res/Resources$NotFoundException", ProfileManager.VERSION);
                LayoutInflater.from(C442650HHg.LIZ()).inflate(getLayoutId(), this);
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.b.a.li.vsc.pai.abl.com.con.pai6", "inroov", "java/lang/Exception", ProfileManager.VERSION);
                SafetyGuard.ensureNotReachHereOrThrow("PaidRoomTempWatchEndView_load_error", null, e2);
            }
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
            layoutParams.gravity = 1;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, layoutParams);
            setVisibility(8);
            TextView mSubTitle = getMSubTitle();
            if (mSubTitle != null) {
                mSubTitle.setVisibility(8);
            }
            this.f6929m = true;
            D1("init root view complete");
        }
        return this;
    }

    @Override // X.C07PL
    public final void uM() {
        VideoContext videoContext;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onRemoveFromPlayerContainer  type : ");
        sb.append(this.j.LIZ);
        D1(StringBuilderCache.release(sb));
        C1750406mZ c1750406mZ = new C1750406mZ(this.a.getSceneEnum(), false, null);
        this.k = false;
        this.l = false;
        this.a.getSceneContext().gl1().setValue(c1750406mZ);
        BlurImageView mMask = getMMask();
        if (mMask != null) {
            mMask.setBackground((Drawable) null);
        }
        TextView mSubTitle = getMSubTitle();
        if (mSubTitle != null) {
            mSubTitle.setVisibility(8);
        }
        UtilityKotlinExtentionsKt.LJIJI(this);
        C1730606jN c1730606jNLIZ = C1730506jM.LIZ(getDataCenter());
        C1730906jQ listener = this.p;
        Intrinsics.checkNotNullParameter(listener, "listener");
        ((ArrayList) c1730606jNLIZ.b).remove(listener);
        VideoContext videoContext2 = getVideoContext();
        if ((videoContext2 != null && videoContext2.isPlaying()) || (videoContext = getVideoContext()) == null) {
            return;
        }
        videoContext.play();
    }

    public final void setHasInitRootView(boolean z) {
        this.f6929m = z;
    }

    public final void setHasRender(boolean z) {
        this.k = z;
    }

    public final void setTempWatchEndViewUiInfo(C07UP c07up) {
        Intrinsics.checkNotNullParameter(c07up, "<set-?>");
        this.j = c07up;
    }

    public final void D1(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        ALogger.d(getLogT(), msg);
    }

    @Override // X.C07PL
    public void setUIInfo(C07UP uiInfo) {
        Intrinsics.checkNotNullParameter(uiInfo, "uiInfo");
        if (!Intrinsics.areEqual(this.j, uiInfo)) {
            this.k = false;
            D1("setUIInfo differrent ,set hasRender = false");
        }
        this.j = uiInfo;
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.vsc.pai.abl.com.con.pai6", "com_bytedance_android_livesdk_vscore_impl_paidlive_ablity_common_container_PaidReplayRoomWatchEndView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v22, types: [X.06jQ] */
    public PaidReplayRoomWatchEndView(IPaidSceneScope scope) {
        super(scope.getPaidScopeDataProvider().getActivityContext());
        Intrinsics.checkNotNullParameter(scope, "scope");
        this.a = scope;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PaidReplayRoomWatchEndView[");
        sb.append(hashCode());
        sb.append(']');
        this.b = StringBuilderCache.release(sb);
        this.c = InfraKotlinExtsKt.mainThreadLazy(new ALambdaS834S0100000_3(this, 412));
        this.d = InfraKotlinExtsKt.mainThreadLazy(new ALambdaS834S0100000_3(this, 411));
        this.e = InfraKotlinExtsKt.mainThreadLazy(new ALambdaS834S0100000_3(this, 406));
        this.f = InfraKotlinExtsKt.mainThreadLazy(new ALambdaS834S0100000_3(this, 407));
        this.g = InfraKotlinExtsKt.mainThreadLazy(new ALambdaS834S0100000_3(this, 408));
        this.h = InfraKotlinExtsKt.mainThreadLazy(new ALambdaS834S0100000_3(this, 410));
        this.i = InfraKotlinExtsKt.mainThreadLazy(new ALambdaS834S0100000_3(this, 409));
        this.j = new C07UP();
        this.p = new AbstractC1730806jP(this) { // from class: X.06jQ
            @Override // X.AbstractC1730806jP
            public final int LIZ() {
                return 10;
            }

            {
                super(this);
            }
        };
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        float x;
        Function0<Unit> function0;
        if (getVisibility() != 0) {
            return false;
        }
        int[] iArr = new int[2];
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view, iArr);
        }
        float y = -1.0f;
        if (motionEvent != null) {
            x = motionEvent.getX();
        } else {
            x = -1.0f;
        }
        float f = x + iArr[0];
        if (motionEvent != null) {
            y = motionEvent.getY();
        }
        float f2 = y + iArr[1];
        if (f >= 0.0f && f2 >= 0.0f) {
            Rect btnRect = getBtnRect();
            float f3 = btnRect.left;
            if (f <= btnRect.right && f3 <= f) {
                float f4 = btnRect.top;
                if (f2 <= btnRect.bottom && f4 <= f2) {
                    if (motionEvent != null && motionEvent.getAction() == 1 && (function0 = this.o) != null) {
                        function0.invoke();
                    }
                    return true;
                }
            }
        }
        return false;
    }

    @Override // X.C07PL
    public final void aL0(IRenderView iRenderView, boolean z) {
        VideoContext videoContext;
        SimpleMediaView simpleMediaView;
        if (this.k) {
            if (getVisibility() != 0) {
                setVisibility(0);
            }
            D1("render has rendered, skip");
            return;
        }
        if (!this.l && (videoContext = getVideoContext()) != null && (simpleMediaView = videoContext.getSimpleMediaView()) != null) {
            simpleMediaView.getVideoFrame(new C1HTI() { // from class: X.07UB
                @Override // X.C1HTI
                public final void LIZ(Bitmap bitmap) {
                    VideoContext videoContext2;
                    PaidReplayRoomWatchEndView paidReplayRoomWatchEndView;
                    BlurImageView mMask;
                    if (bitmap != null && (mMask = (paidReplayRoomWatchEndView = this.LIZ).getMMask()) != null) {
                        TimonTransmit.android_view_View_post(mMask, new C07UA(paidReplayRoomWatchEndView, bitmap, 0));
                    }
                    VideoContext videoContext3 = this.LIZ.getVideoContext();
                    if ((videoContext3 != null && !videoContext3.isPlaying()) || (videoContext2 = this.LIZ.getVideoContext()) == null) {
                        return;
                    }
                    videoContext2.pause();
                }
            });
        }
        C1730606jN c1730606jNLIZ = C1730506jM.LIZ(getDataCenter());
        C1730906jQ listener = this.p;
        Intrinsics.checkNotNullParameter(listener, "listener");
        ((ArrayList) c1730606jNLIZ.b).add(listener);
        CollectionsKt__MutableCollectionsJVMKt.sortWith(c1730606jNLIZ.b, c1730606jNLIZ.c);
        UtilityKotlinExtentionsKt.LJIL(this);
        TextView mTitle = getMTitle();
        if (mTitle != null) {
            mTitle.setText(this.j.LJ);
        }
        SettingKey<Boolean> settingKey = VSSettingKeys.LIVE_PAID_WEAKEN_ENABLE;
        Boolean value = settingKey.getValue();
        Boolean bool = Boolean.TRUE;
        if (Intrinsics.areEqual(value, bool) && this.a.getSceneEnum().getPaidLiveTypeInt() != PaidSceneEnum.SUBSCRIBE_ROOM.getPaidLiveTypeInt()) {
            TextView mSubTitle = getMSubTitle();
            if (mSubTitle != null) {
                mSubTitle.setText("解锁后可观看整场回放");
            }
        } else {
            TextView mSubTitle2 = getMSubTitle();
            if (mSubTitle2 != null) {
                mSubTitle2.setText(this.j.LJFF);
            }
        }
        TextView mSubTitle3 = getMSubTitle();
        if (mSubTitle3 != null) {
            UtilityKotlinExtentionsKt.LJJIFFI(mSubTitle3, this.j.LJI);
        }
        if (this.j.LJIIIIZZ) {
            if (Intrinsics.areEqual(settingKey.getValue(), bool) && this.a.getSceneEnum().getPaidLiveTypeInt() != PaidSceneEnum.SUBSCRIBE_ROOM.getPaidLiveTypeInt()) {
                TextView mBuyBtnText = getMBuyBtnText();
                if (mBuyBtnText != null) {
                    mBuyBtnText.setText("解锁继续看");
                }
            } else {
                TextView mBuyBtnText2 = getMBuyBtnText();
                if (mBuyBtnText2 != null) {
                    mBuyBtnText2.setText(this.j.LJII);
                }
            }
            View mBuyBtn = getMBuyBtn();
            if (mBuyBtn != null) {
                UtilityKotlinExtentionsKt.LJIL(mBuyBtn);
            }
            TextView mDeliveryBtn = getMDeliveryBtn();
            if (mDeliveryBtn != null) {
                UtilityKotlinExtentionsKt.LJIJI(mDeliveryBtn);
            }
            TextView mPriceView = getMPriceView();
            if (mPriceView != null) {
                UtilityKotlinExtentionsKt.LJIJI(mPriceView);
            }
            this.n = getMBuyBtn();
            this.o = new ALambdaS834S0100000_3(this, 413);
        } else {
            View mBuyBtn2 = getMBuyBtn();
            if (mBuyBtn2 != null) {
                UtilityKotlinExtentionsKt.LJIJI(mBuyBtn2);
            }
            TextView mDeliveryBtn2 = getMDeliveryBtn();
            if (mDeliveryBtn2 != null) {
                UtilityKotlinExtentionsKt.LJIL(mDeliveryBtn2);
            }
            this.n = getMDeliveryBtn();
            this.o = this.j.LJIIJ;
        }
        InterfaceC1910507To interfaceC1910507ToLJI = C1915807Vp.LJI(this.a);
        if (interfaceC1910507ToLJI != null) {
            interfaceC1910507ToLJI.Pk1();
        }
        D1("onAddedToPlayerContainer, render complete");
        this.k = true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v4, types: [android.view.ViewGroup$LayoutParams] */
    @Override // X.C07PL
    public final void ya(int i, int i2, int i3) {
        ViewGroup.MarginLayoutParams value;
        FrameLayout.LayoutParams layoutParams;
        int i4;
        int i5;
        int i6;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        ReplayDataContext replayDataContextLJFF;
        InterfaceC1162704Zy<ViewGroup.LayoutParams> interfaceC1162704ZyOl1;
        InterfaceC1753706n6 interfaceC1753706n6LIZJ = C1756906nc.LIZJ();
        ViewGroup.MarginLayoutParams marginLayoutParams2 = null;
        if (interfaceC1753706n6LIZJ != null && (replayDataContextLJFF = interfaceC1753706n6LIZJ.LJFF(getDataCenter())) != null && (interfaceC1162704ZyOl1 = replayDataContextLJFF.ol1()) != null) {
            value = interfaceC1162704ZyOl1.getValue();
        } else {
            value = null;
        }
        ReplayFragmentScope replayFragmentScope = ReplayRoomFragmentScopeUtil.LIZ;
        if (ReplayRoomFragmentScopeUtil.LIZ(C18404072p.class).LJIIL()) {
            int i7 = -1;
            if (value != null) {
                i4 = ((ViewGroup.LayoutParams) value).width;
                i7 = ((ViewGroup.LayoutParams) value).height;
            } else {
                i4 = -1;
            }
            layoutParams = new FrameLayout.LayoutParams(i4, i7);
            boolean z = value instanceof ViewGroup.MarginLayoutParams;
            if (z) {
                marginLayoutParams2 = value;
            }
            if (marginLayoutParams2 != null) {
                i5 = marginLayoutParams2.topMargin;
            } else {
                i5 = 0;
            }
            layoutParams.topMargin = i5;
            if (z && (marginLayoutParams = value) != null) {
                i6 = marginLayoutParams.bottomMargin;
            } else {
                i6 = 0;
            }
            layoutParams.bottomMargin = i6;
            layoutParams.gravity = 0;
        } else {
            layoutParams = new FrameLayout.LayoutParams(i, i2);
            layoutParams.topMargin = i3;
            layoutParams.gravity = 1;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, layoutParams);
    }
}
