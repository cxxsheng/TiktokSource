package com.bytedance.bdp.app.miniapp.reader.ui.page.v2.content;

import X.AbstractC2222311Bre;
import X.AbstractC2222411Bro;
import X.C0XNL;
import X.C2222501Brx;
import X.C2222511Bry;
import X.C2223141Bsz;
import X.InterfaceC2222531Bs0;
import X.InterfaceC2222611Bs8;
import android.content.Context;
import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bdp.app.miniapp.reader.ReaderEventListener;
import com.bytedance.bdp.app.miniapp.reader.host.ReaderSettingsHelper;
import com.bytedance.bdp.app.miniapp.reader.ui.util.CommonAttachmentUtil;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.bdpbase.util.UIUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapp.ad.model.AbsFlowAdResult;
import com.tt.miniapp.ad.model.AdType;
import com.tt.miniapp.reader.model.custom_view.page.PageElement;
import defpackage.v2;
import java.util.UUID;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS878S0100000_47;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public final class AdContentReaderPage extends AbstractC2222411Bro implements InterfaceC2222611Bs8 {
    public static final /* synthetic */ int s = 0;
    public final UUID k;
    public final AbsFlowAdResult l;

    /* renamed from: m, reason: collision with root package name */
    public final PageElement f7421m;
    public final Rect n;
    public Boolean o;
    public boolean p;
    public boolean q;
    public final Lazy r;

    @Override // X.AbstractC2222311Bre
    public boolean LJIIJ() {
        return true;
    }

    @Override // X.AbstractC2222311Bre
    public boolean LJIIJJI() {
        return false;
    }

    public boolean LJIJI(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // X.AbstractC2222311Bre
    public String getViewType() {
        return "flowAd";
    }

    @Override // X.AbstractC2222411Bro, X.AbstractC2222311Bre, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return LJIJJ(this, motionEvent);
    }

    public final AbsFlowAdResult getAdResult() {
        return this.l;
    }

    public final Rect getCapsuleRect() {
        return this.n;
    }

    @Override // X.InterfaceC2222611Bs8
    public PageElement getPageElement() {
        return this.f7421m;
    }

    @Override // X.InterfaceC2222611Bs8
    public UUID getUuid() {
        return this.k;
    }

    private final Pair<Integer, Integer> getRealAdSize() {
        return (Pair) this.r.getValue();
    }

    @Override // X.AbstractC2222311Bre
    public boolean LJIIIZ() {
        if (this.l != null) {
            BdpPool.runOnMain(new ALambdaS878S0100000_47(this, 47));
            return true;
        }
        return false;
    }

    @Override // X.AbstractC2222411Bro
    public void LJIJ() {
        this.l.onDismiss();
        Boolean bool = this.o;
        Boolean bool2 = Boolean.FALSE;
        if (!Intrinsics.areEqual(bool, bool2)) {
            this.o = bool2;
        }
    }

    @Override // X.AbstractC2222411Bro
    public void LJIIZILJ() {
        Boolean bool = this.o;
        Boolean bool2 = Boolean.TRUE;
        if (!Intrinsics.areEqual(bool, bool2)) {
            this.o = bool2;
            this.l.onShow();
        }
        if (this.l.getType() == AdType.APP_FLOW_AD_FORCE && !this.p) {
            getListener().LJII(getContentId(), getViewType(), ReaderEventListener.ViewState.Block, "flowAd", getPageElement(), null, false, null, null, null);
            if (!this.q) {
                this.q = true;
                BdpPool.postLogic(((Number) ReaderSettingsHelper.LJFF.getValue()).longValue(), new ALambdaS878S0100000_47(this, 45));
            }
        }
    }

    @Override // X.AbstractC2222311Bre
    public boolean LIZLLL(AbstractC2222311Bre abstractC2222311Bre, boolean z) {
        if (abstractC2222311Bre == null) {
            return true;
        }
        if (this.l.getType() == AdType.APP_FLOW_AD_FORCE && !this.p) {
            return true;
        }
        return false;
    }

    public static boolean LJIJJ(AdContentReaderPage adContentReaderPage, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(adContentReaderPage.LJIJI(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, adContentReaderPage);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.rea1.ui.pag.v2.con4.AdContentReaderPage", "com_bytedance_bdp_app_miniapp_reader_ui_page_v2_content_AdContentReaderPage_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // X.AbstractC2222311Bre
    public void LJIIIIZZ(Integer num, Integer num2) {
        Lazy lazy = ReaderSettingsHelper.LJIILIIL;
        if (((Boolean) lazy.getValue()).booleanValue() && num2 != null && Math.abs(num2.intValue()) < (getHeight() - getRealAdSize().getSecond().intValue()) / 2) {
            Boolean bool = this.o;
            Boolean bool2 = Boolean.TRUE;
            if (!Intrinsics.areEqual(bool, bool2)) {
                this.o = bool2;
                this.l.onShow();
            }
        }
        if (((Boolean) lazy.getValue()).booleanValue() && num != null && Math.abs(num.intValue()) < (getWidth() - getRealAdSize().getFirst().intValue()) / 2) {
            Boolean bool3 = this.o;
            Boolean bool4 = Boolean.TRUE;
            if (!Intrinsics.areEqual(bool3, bool4)) {
                this.o = bool4;
                this.l.onShow();
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // X.InterfaceC2222611Bs8
    public boolean LIZ(String event, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(event, "event");
        switch (event.hashCode()) {
            case -1620420242:
                if (event.equals("triggerRender")) {
                    this.l.onDismiss();
                    return true;
                }
                return false;
            case -54879945:
                if (event.equals("on_force_watch_finish")) {
                    BdpLogger.d("AdContentReaderPage", "on_force_watch_finish");
                    if (!this.p) {
                        this.p = true;
                        getListener().LJII(getContentId(), getViewType(), ReaderEventListener.ViewState.Resume, "flowAd", getPageElement(), null, false, null, null, null);
                    }
                    return true;
                }
                return false;
            case 290328283:
                if (!event.equals("onPageResume") || !Intrinsics.areEqual(this.o, Boolean.TRUE)) {
                    return false;
                }
                this.l.onShow();
                return true;
            case 838685064:
                if (event.equals("onPagePause")) {
                    this.l.onDismiss();
                    return true;
                }
                return false;
            default:
                return false;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdContentReaderPage(Context context, String contentId, C2223141Bsz layoutConfig, C2222501Brx composedChapter, C2222511Bry composedPage, boolean z, InterfaceC2222531Bs0 listener, UUID uuid, AbsFlowAdResult adResult, PageElement pageElement, Rect capsuleRect) {
        float f;
        super(context, contentId, layoutConfig, composedChapter, composedPage, z, listener);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(contentId, "contentId");
        Intrinsics.checkNotNullParameter(layoutConfig, "layoutConfig");
        Intrinsics.checkNotNullParameter(composedChapter, "composedChapter");
        Intrinsics.checkNotNullParameter(composedPage, "composedPage");
        Intrinsics.checkNotNullParameter(listener, "listener");
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        Intrinsics.checkNotNullParameter(adResult, "adResult");
        Intrinsics.checkNotNullParameter(pageElement, "pageElement");
        Intrinsics.checkNotNullParameter(capsuleRect, "capsuleRect");
        this.k = uuid;
        this.l = adResult;
        this.f7421m = pageElement;
        this.n = capsuleRect;
        this.r = LazyKt__LazyJVMKt.lazy(new ALambdaS878S0100000_47(this, 46));
        if (z) {
            f = layoutConfig.LJJIZ;
        } else {
            f = layoutConfig.LIZIZ;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, new FrameLayout.LayoutParams(-1, (int) f));
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1, 17);
        layoutParams.setMargins(getPageElement().getPaddingLeft(), getPageElement().getPaddingTop(), getPageElement().getPaddingRight(), getPageElement().getPaddingBottom());
        addView(adResult.getView(), layoutParams);
        if (layoutConfig.LJJIJL && !z) {
            View viewLJ = CommonAttachmentUtil.LJ((int) (layoutConfig.LIZ - UIUtils.dip2Px(context, ((capsuleRect.width() + 12.0f) + 8.0f) + 52.0f)), context, composedChapter.LIZ.LIZLLL.LJFF, new ALambdaS878S0100000_47(listener, 44), LJFF());
            FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-2, -2, 51);
            layoutParams2.setMargins((int) UIUtils.dip2Px(context, 12.0f), (int) UIUtils.dip2Px(context, capsuleRect.top), 0, 0);
            addView(viewLJ, layoutParams2);
        }
    }
}
