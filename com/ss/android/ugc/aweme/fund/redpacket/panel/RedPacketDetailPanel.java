package com.ss.android.ugc.aweme.fund.redpacket.panel;

import X.AbstractC2184481AUp;
import X.C0MRZ;
import X.C14VC;
import X.C1723450uqC;
import X.C1754270vdu;
import X.C1AYC;
import X.C1AYH;
import X.C1AYN;
import X.C1AYX;
import X.C1AZ6;
import X.C2184441AUl;
import X.C2185271AXq;
import X.C2185381AYb;
import X.C2185541AYr;
import X.C2279208pf;
import X.C568800MCl;
import X.InterfaceC1829060xaX;
import Y.ACListenerS37S0200000_24;
import Y.AObjectS162S0100000_24;
import Y.AObjectS173S0100000_36;
import Y.AObjectS182S0100000_46;
import Y.AUListenerS208S0200000_1;
import android.animation.ValueAnimator;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.PathInterpolator;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.LiveData;
import androidx.recyclerview.widget.RecyclerView;
import bolts.Task;
import com.GlobalProxyLancet;
import com.android.ttcjpaysdk.base.ktextension.CJPayKotlinExtensionsKt;
import com.bytedance.caijing.sdk.biz.redpacket.CJRedPacketAPI;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.xbridge.XCollectionsKt;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.bytedance.im.core.client.callback.RedPacketSuccessEvent;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.bytedance.lighten.core.listener.DummyImageLoadListener;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.appbar.CollapsingToolbarLayout;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.fund.redpacket.RedPacketReceiveActivity;
import com.ss.android.ugc.aweme.fund.redpacket.adpter.BaseAdapter;
import com.ss.android.ugc.aweme.fund.redpacket.def.RedPacketBusinessCode;
import com.ss.android.ugc.aweme.fund.redpacket.def.RedPacketOpenStatus;
import com.ss.android.ugc.aweme.fund.redpacket.def.RedPacketType;
import com.ss.android.ugc.aweme.fund.redpacket.model.RedPacketCoverManageRequest;
import com.ss.android.ugc.aweme.fund.redpacket.model.RedPacketCoverManageResponse;
import com.ss.android.ugc.aweme.fund.redpacket.model.RedPacketDetailResponse;
import com.ss.android.ugc.aweme.fund.redpacket.model.RedPacketEnterMethod;
import com.ss.android.ugc.aweme.fund.redpacket.model.RedPacketInfo;
import com.ss.android.ugc.aweme.fund.redpacket.model.RedPacketInfoResponse;
import com.ss.android.ugc.aweme.fund.redpacket.model.RedPacketOpenResponse;
import com.ss.android.ugc.aweme.fund.redpacket.model.RedPacketPromotionInfo;
import com.ss.android.ugc.aweme.fund.redpacket.model.RedPacketSendParams;
import com.ss.android.ugc.aweme.fund.redpacket.settings.IMRedPacketCommonConfig;
import com.ss.android.ugc.aweme.fund.redpacket.settings.IMRedPacketCoverConfig;
import com.ss.android.ugc.aweme.fund.redpacket.utils.RedPacketUtils;
import com.ss.android.ugc.aweme.fund.redpacket.utils.VideoPlayHelper;
import com.ss.android.ugc.aweme.fund.redpacket.viewmodel.RedPacketCoverManageViewModel;
import com.ss.android.ugc.aweme.fund.redpacket.viewmodel.RedPacketDetailViewModel;
import com.ss.android.ugc.aweme.fund.redpacket.viewmodel.RedPacketFollowViewModel;
import com.ss.android.ugc.aweme.fund.redpacket.viewmodel.RedPacketOpenViewModel;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseRedPacketContent;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.ttm.player.MediaPlayer;
import com.vivo.push.BuildConfig;
import java.util.Map;
import java.util.concurrent.Callable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;
import kotlin.jvm.internal.ALambdaS571S0200000_46;
import kotlin.jvm.internal.ALambdaS850S0100000_19;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.ALambdaS930S0100000_46;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* loaded from: classes42.dex */
public final class RedPacketDetailPanel extends AbstractC2184481AUp implements InterfaceC1829060xaX, C14VC, JsEventSubscriber {
    public static final /* synthetic */ int L0 = 0;
    public final Lazy A;
    public final Lazy B;
    public final Lazy C;
    public final Lazy D;
    public final Lazy E;
    public final Lazy F;
    public final Lazy G;
    public final Lazy H;
    public final Lazy H0;
    public final Lazy I;

    /* renamed from: J, reason: collision with root package name */
    public final Lazy f10277J;
    public boolean K;
    public final Lazy L;
    public final Lazy M;
    public final AObjectS182S0100000_46 N;

    /* renamed from: O, reason: collision with root package name */
    public final AObjectS182S0100000_46 f10278O;
    public final AObjectS182S0100000_46 P;
    public final AObjectS173S0100000_36 Q;
    public boolean R;
    public boolean S;
    public boolean T;
    public boolean U;
    public boolean V;
    public boolean W;

    /* renamed from: X, reason: collision with root package name */
    public final int f10279X;

    /* renamed from: Y, reason: collision with root package name */
    public final int f10280Y;
    public final RedPacketReceiveActivity.PanelType Z;
    public final C1AYC c;
    public final Lazy d;
    public final Lazy e;
    public final Lazy f;
    public final Lazy g;
    public final Lazy h;
    public final Lazy i;
    public final Lazy j;
    public final Lazy k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f10281m;
    public final Lazy n;
    public final Lazy o;
    public final Lazy p;
    public final Lazy q;
    public final Lazy r;
    public VideoPlayHelper s;

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f10282t;
    public final Lazy u;
    public final Lazy v;
    public final Lazy w;
    public final Lazy x;
    public final Lazy y;
    public final Lazy z;

    @Override // X.C14VC
    public final void LJI() {
    }

    @Override // X.AbstractC2184481AUp
    public final void LJIIZILJ() {
        this.R = true;
    }

    @Override // X.AbstractC2184481AUp
    public final RedPacketReceiveActivity.PanelType LJIIJJI() {
        return this.Z;
    }

    @Override // X.AbstractC2184481AUp
    public final void LJIILJJIL() {
        VideoPlayHelper videoPlayHelper = this.s;
        if (videoPlayHelper != null) {
            videoPlayHelper.LIZLLL();
        }
    }

    @Override // X.AbstractC2184481AUp
    public final void LJIILL() {
        VideoPlayHelper videoPlayHelper = this.s;
        if (videoPlayHelper != null) {
            videoPlayHelper.LJ();
        }
    }

    @Override // X.AbstractC2184481AUp
    public final void LJIIIIZZ() {
        super.LJIIIIZZ();
        VideoPlayHelper videoPlayHelper = this.s;
        if (videoPlayHelper != null) {
            videoPlayHelper.LJFF();
        }
        EventCenter.unregisterJsEventSubscriber("AWEIMRedPacketClosePageEvent", this);
    }

    @Override // X.AbstractC2184481AUp
    public final View LJIIJ() {
        return (View) this.H0.getValue();
    }

    @Override // X.AbstractC2184481AUp
    public final void LJIILIIL() {
        if (LJJIJ().s) {
            RedPacketUtils.LJIIL();
        }
    }

    public final BaseAdapter<? extends RecyclerView.ViewHolder> LJIJJLI() {
        return (BaseAdapter) this.H.getValue();
    }

    public final RedPacketCoverManageViewModel LJIL() {
        return (RedPacketCoverManageViewModel) this.L.getValue();
    }

    public final RedPacketFollowViewModel LJJ() {
        return (RedPacketFollowViewModel) this.M.getValue();
    }

    public final AppBarLayout LJJI() {
        return (AppBarLayout) this.h.getValue();
    }

    public final ImageView LJJIFFI() {
        return (ImageView) this.k.getValue();
    }

    public final CollapsingToolbarLayout LJJII() {
        return (CollapsingToolbarLayout) this.i.getValue();
    }

    public final View LJJIII() {
        return (View) this.p.getValue();
    }

    public final LinearLayout LJJIIJ() {
        return (LinearLayout) this.u.getValue();
    }

    public final DmtTextView LJJIIJZLJL() {
        return (DmtTextView) this.v.getValue();
    }

    public final RecyclerView LJJIIZ() {
        return (RecyclerView) this.o.getValue();
    }

    public final RedPacketDetailViewModel LJJIJ() {
        return (RedPacketDetailViewModel) this.I.getValue();
    }

    public final boolean LJJJJIZL() {
        RedPacketPromotionInfo redPacketPromotionInfoLJJLIIIJLLLLLLLZ;
        RedPacketDetailResponse value = LJJIJ().ql1().getValue();
        if (value == null || (redPacketPromotionInfoLJJLIIIJLLLLLLLZ = value.LJJLIIIJLLLLLLLZ()) == null || !redPacketPromotionInfoLJJLIIIJLLLLLLLZ.isValid()) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC1829060xaX
    public final void LJII() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("requestLoadMore: ");
        sb.append(LJJIJ().isLoading());
        C0MRZ.LIZJ("RedPacketDetailPanel", StringBuilderCache.release(sb));
        if (!LJJIJ().isLoading()) {
            LJJIJ().tl1();
        }
    }

    @Override // X.AbstractC2184481AUp
    public final void LJIJI() {
        if (this.S) {
            LJJJJI();
        }
        if (this.V && ((View) this.D.getValue()).getVisibility() == 8) {
            CJRedPacketAPI.b.fadeInOrOutAnimation((View) this.D.getValue(), true, this.a, null, 300L);
        }
    }

    public final boolean LJJJ() {
        RedPacketPromotionInfo redPacketPromotionInfoLJJLIIIJLLLLLLLZ;
        RedPacketDetailResponse value = LJJIJ().ql1().getValue();
        if (value != null && (redPacketPromotionInfoLJJLIIIJLLLLLLLZ = value.LJJLIIIJLLLLLLLZ()) != null && redPacketPromotionInfoLJJLIIIJLLLLLLLZ.isNewPageValid()) {
            EventCenter.registerJsEventSubscriber("AWEIMRedPacketClosePageEvent", this);
            IMRedPacketCommonConfig.LIZ.getClass();
            CJPayKotlinExtensionsKt.postDelaySafely(this.a, new ALambdaS571S0200000_46(redPacketPromotionInfoLJJLIIIJLLLLLLLZ, this, 59), IMRedPacketCommonConfig.LIZ().getOpenPromotionDelayTime());
            return true;
        }
        return false;
    }

    @Override // X.AbstractC2184481AUp
    public final boolean LJIILLIIL() {
        LJJIL("chat_redpacket_detail_exit", null);
        RedPacketCoverManageViewModel redPacketCoverManageViewModelLJIL = LJIL();
        redPacketCoverManageViewModelLJIL.Yk1().removeObserver(this.N);
        ((LiveData) redPacketCoverManageViewModelLJIL.c.getValue()).removeObserver(this.f10278O);
        ((LiveData) LJJ().c.getValue()).removeObserver(this.P);
        ((LiveData) LJJIJ().q.getValue()).removeObserver(this.Q);
        VideoPlayHelper videoPlayHelper = this.s;
        if (videoPlayHelper != null) {
            videoPlayHelper.LJFF();
            return false;
        }
        return false;
    }

    public final void LJJJIL() {
        ((View) this.A.getValue()).setVisibility(8);
        ((ImageView) this.B.getValue()).setVisibility(0);
        CJPayKotlinExtensionsKt.postDelaySafely(this.a, new ALambdaS877S0100000_46(this, 523), 500L);
        ((LiveData) LJJIJ().r.getValue()).postValue(((LiveData) LJJ().c.getValue()).getValue());
    }

    @Override // X.AbstractC2184481AUp
    public final void LJIJ() {
        if (this.S && this.T) {
            int i = 8;
            if (Intrinsics.areEqual(LJJIIJZLJL().getText().toString(), this.a.getString(R.string.__res_0x7f11476f))) {
                LJJIIJ().setVisibility(8);
            }
            this.T = false;
            LJJIIZ().setAlpha(1.0f);
            View view = (View) this.q.getValue();
            if (view != null) {
                view.setVisibility(8);
            }
            View view2 = (View) this.f.getValue();
            if (this.U) {
                i = 0;
            }
            view2.setVisibility(i);
            BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this.a), null, null, new RedPacketDetailPanel$showPartCover$1(this, null), 3, null);
        }
        if (this.V && ((View) this.D.getValue()).getVisibility() == 0) {
            CJRedPacketAPI.b.fadeInOrOutAnimation((View) this.D.getValue(), false, this.a, null, 300L);
        }
    }

    public final void LJJIZ() throws Resources.NotFoundException {
        String strLJJLIIIJLJLI;
        RedPacketOpenResponse redPacketOpenResponse = (RedPacketOpenResponse) ((LiveData) LJJIJ().j.getValue()).getValue();
        if (redPacketOpenResponse == null) {
            C0MRZ.LIZIZ("RedPacketDetailPanel", "onRedPacketOpenResult response invalid");
            return;
        }
        if (redPacketOpenResponse.LJJLIIIJLLLLLLLZ() != RedPacketBusinessCode.SUCCESS.getValue()) {
            RedPacketDetailViewModel redPacketDetailViewModelLJJIJ = LJJIJ();
            boolean z = false;
            if (redPacketOpenResponse.LJJLIIIJLLLLLLLZ() == RedPacketBusinessCode.OPEN_AUTH_VERIFY.getValue() && (strLJJLIIIJLJLI = redPacketOpenResponse.LJJLIIIJLJLI()) != null && strLJJLIIIJLJLI.length() != 0 && redPacketOpenResponse.LJJZZI() == RedPacketOpenStatus.SUCCESS.getValue()) {
                z = true;
            }
            redPacketDetailViewModelLJJIJ.s = z;
            RedPacketUtils redPacketUtils = RedPacketUtils.LIZ;
            FragmentActivity fragmentActivity = this.a;
            int iLJJLIIIJLLLLLLLZ = redPacketOpenResponse.LJJLIIIJLLLLLLLZ();
            String bizMsg = redPacketOpenResponse.getBizMsg();
            String strLJJLIIIJLJLI2 = redPacketOpenResponse.LJJLIIIJLJLI();
            boolean z2 = LJJIJ().s;
            redPacketUtils.getClass();
            RedPacketUtils.LJIILLIIL(fragmentActivity, iLJJLIIIJLLLLLLLZ, bizMsg, strLJJLIIIJLJLI2, this, z2);
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("openStatus: ");
        sb.append(redPacketOpenResponse.LJJZZI());
        C0MRZ.LIZJ("RedPacketDetailPanel", StringBuilderCache.release(sb));
        int iLJJZZI = redPacketOpenResponse.LJJZZI();
        if (iLJJZZI == RedPacketOpenStatus.SUCCESS.getValue()) {
            EventBusWrapper.post(new RedPacketSuccessEvent("open"));
            LJJJI(redPacketOpenResponse);
        } else if (iLJJZZI == RedPacketOpenStatus.ALREADY_RECEIVED.getValue()) {
            LJJJI(redPacketOpenResponse);
        } else if (iLJJZZI != RedPacketOpenStatus.OVER.getValue() && iLJJZZI != RedPacketOpenStatus.DUE.getValue()) {
            LJJJJJ(redPacketOpenResponse.getBizMsg());
        } else {
            this.c.p0(redPacketOpenResponse, new C2184441AUl(this, LJIIJ()), null);
        }
    }

    public final void LJJIJIIJIL() throws Throwable {
        RedPacketInfo redPacketInfoLJJLIIIJLLLLLLLZ;
        String coverId;
        BaseRedPacketContent baseRedPacketContent;
        RedPacketDetailResponse value;
        RedPacketInfo redPacketInfoLJJZZI;
        RedPacketInfo redPacketInfoLJJZZI2;
        String coverId2;
        String coverUrl;
        RedPacketInfo redPacketInfoLJJZZI3;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.a), R.layout.__res_0x7f0d1b1d, this.b, true);
        RedPacketInfoResponse redPacketInfoResponse = LJJIJ().e.LIZJ;
        if (redPacketInfoResponse != null) {
            redPacketInfoLJJLIIIJLLLLLLLZ = redPacketInfoResponse.LJJLIIIJLLLLLLLZ();
        } else {
            redPacketInfoLJJLIIIJLLLLLLLZ = null;
        }
        LJIIJ().setBackgroundResource(R.color.__res_0x7f061780);
        ((View) this.l.getValue()).setBackgroundResource(R.color.__res_0x7f061780);
        RedPacketCoverManageViewModel redPacketCoverManageViewModelLJIL = LJIL();
        RedPacketDetailResponse value2 = LJJIJ().ql1().getValue();
        if (value2 != null && (redPacketInfoLJJZZI3 = value2.LJJZZI()) != null) {
            coverId = redPacketInfoLJJZZI3.getCoverId();
        } else {
            coverId = null;
        }
        redPacketCoverManageViewModelLJIL.Zk1(RedPacketCoverManageRequest.OptType.DETAILS.getStatus(), coverId, false);
        BaseContent baseContentLJLIL = C1754270vdu.LIZIZ().LJLIL(LJJIJ().e.LIZLLL, true);
        if (baseContentLJLIL instanceof BaseRedPacketContent) {
            baseRedPacketContent = (BaseRedPacketContent) baseContentLJLIL;
        } else {
            baseRedPacketContent = null;
        }
        if (LJJIJ().e.LIZLLL != null && baseRedPacketContent != null && (coverUrl = baseRedPacketContent.getCoverUrl()) != null && StringExtKt.isNotNullOrEmpty(coverUrl)) {
            String coverUrl2 = baseRedPacketContent.getCoverUrl();
            Intrinsics.checkNotNull(coverUrl2);
            LJJIJIIJI(coverUrl2);
            return;
        }
        if (redPacketInfoLJJLIIIJLLLLLLLZ != null && redPacketInfoLJJLIIIJLLLLLLLZ.isVideoOrPictureCover()) {
            LJJIJIIJI(redPacketInfoLJJLIIIJLLLLLLLZ.getCoverUrl());
            return;
        }
        RedPacketDetailResponse value3 = LJJIJ().ql1().getValue();
        if ((value3 != null && (redPacketInfoLJJZZI2 = value3.LJJZZI()) != null && (coverId2 = redPacketInfoLJJZZI2.getCoverId()) != null && StringsKt__StringsJVMKt.startsWith(coverId2, "RPC-", true)) || (value = LJJIJ().ql1().getValue()) == null || (redPacketInfoLJJZZI = value.LJJZZI()) == null) {
            return;
        }
        C1AYX c1ayx = RedPacketType.Companion;
        Integer numValueOf = Integer.valueOf(redPacketInfoLJJZZI.getRedPacketType());
        c1ayx.getClass();
        if (C1AYX.LJFF(numValueOf) || C1AYX.LIZIZ(Integer.valueOf(redPacketInfoLJJZZI.getRedPacketType()))) {
            return;
        }
        C2185541AYr.LIZ.LJFF(this.a, redPacketInfoLJJZZI.getCoverId(), new ALambdaS930S0100000_46(this, 432));
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x0171  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJJJ() {
        /*
            Method dump skipped, instructions count: 411
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.fund.redpacket.panel.RedPacketDetailPanel.LJJJJ():void");
    }

    public final void LJJJJI() {
        boolean z;
        Integer numLJJLIIJ;
        Integer numLJJLIIJ2;
        Integer numLJJLIIJ3;
        if (!this.T) {
            int[] iArr = new int[2];
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationInWindow(LJJI(), iArr);
            if (iArr[1] <= 0) {
                if (Intrinsics.areEqual(LJJIIJZLJL().getText().toString(), this.a.getString(R.string.__res_0x7f1147f6))) {
                    LJJIIJZLJL().setText(this.a.getString(R.string.__res_0x7f1147f8));
                } else {
                    RedPacketCoverManageResponse value = LJIL().Yk1().getValue();
                    if (value != null && (numLJJLIIJ3 = value.LJJLIIJ()) != null && numLJJLIIJ3.intValue() == 2) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z && Intrinsics.areEqual(LJJIIJZLJL().getText().toString(), this.a.getString(R.string.__res_0x7f11476f))) {
                        LJJIIJ().setBackgroundColor(0);
                        LJJIIJZLJL().setText(this.a.getString(R.string.__res_0x7f11475b));
                    } else {
                        RedPacketCoverManageResponse value2 = LJIL().Yk1().getValue();
                        if (value2 != null && (numLJJLIIJ2 = value2.LJJLIIJ()) != null && numLJJLIIJ2.intValue() == 3 && Intrinsics.areEqual(LJJIIJZLJL().getText().toString(), this.a.getString(R.string.__res_0x7f11476f))) {
                            LJJIIJ().setBackgroundColor(0);
                            LJJIIJZLJL().setText(this.a.getString(R.string.__res_0x7f11476e));
                        } else {
                            RedPacketCoverManageResponse value3 = LJIL().Yk1().getValue();
                            if (value3 != null && (numLJJLIIJ = value3.LJJLIIJ()) != null && numLJJLIIJ.intValue() == 4 && Intrinsics.areEqual(LJJIIJZLJL().getText().toString(), this.a.getString(R.string.__res_0x7f11476f))) {
                                LJJIIJ().setVisibility(8);
                            }
                        }
                    }
                }
                this.T = true;
                ((ImageView) this.w.getValue()).setVisibility(8);
                LJJIIZ().setAlpha(0.15f);
                View view = (View) this.q.getValue();
                if (view != null) {
                    view.setVisibility(0);
                }
                ((View) this.f.getValue()).setVisibility(8);
                LJJIL("chat_redpacket_recv_page_fullcover_show", null);
                BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this.a), null, null, new RedPacketDetailPanel$showAllCover$1(this, null), 3, null);
            }
        }
    }

    public final void LJJJJJL() {
        RedPacketInfo redPacketInfoLJJZZI;
        RedPacketDetailResponse value = LJJIJ().ql1().getValue();
        C2185271AXq c2185271AXqLJJZZIII = null;
        if (value != null) {
            redPacketInfoLJJZZI = value.LJJZZI();
        } else {
            redPacketInfoLJJZZI = null;
        }
        RedPacketDetailResponse value2 = LJJIJ().ql1().getValue();
        if (value2 != null) {
            c2185271AXqLJJZZIII = value2.LJJZZIII();
        }
        if (c2185271AXqLJJZZIII != null && redPacketInfoLJJZZI != null) {
            if (!C568800MCl.LJIIIIZZ(c2185271AXqLJJZZIII.LIZJ())) {
                LJJIII().setVisibility(8);
                return;
            }
            if (redPacketInfoLJJZZI.isAllReceived()) {
                LJJIII().setVisibility(8);
                return;
            }
            if (redPacketInfoLJJZZI.isOverDue()) {
                ((TextView) this.f10281m.getValue()).setText(R.string.__res_0x7f1147b2);
                ((TextView) this.f10281m.getValue()).setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#161823"));
                ((View) this.n.getValue()).setVisibility(0);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener((View) this.n.getValue(), new ACListenerS37S0200000_24(redPacketInfoLJJZZI, this, 45));
                LJJIII().setVisibility(0);
                return;
            }
            if (StringExtKt.isNotNullOrEmpty(redPacketInfoLJJZZI.getRefundDesc())) {
                ((TextView) this.f10281m.getValue()).setText(redPacketInfoLJJZZI.getRefundDesc());
            } else if (redPacketInfoLJJZZI.getRedPacketType() == RedPacketType.SINGLE_F2F_PITAYA.getValue()) {
                ((TextView) this.f10281m.getValue()).setText(R.string.__res_0x7f11477f);
            } else {
                ((TextView) this.f10281m.getValue()).setText(R.string.__res_0x7f11477e);
            }
            LJJIII().setVisibility(0);
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateBottomDescNotice invalid: ");
        sb.append(redPacketInfoLJJZZI);
        sb.append(", ");
        sb.append(c2185271AXqLJJZZIII);
        C0MRZ.LIZIZ("RedPacketDetailPanel", StringBuilderCache.release(sb));
        LJJIII().setVisibility(8);
    }

    public final <T extends View> T LJIJJ(int i) {
        T t2 = (T) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.b, i);
        Intrinsics.checkNotNullExpressionValue(t2, "findViewById(...)");
        return t2;
    }

    public static void LJJIJLIJ(RedPacketInfo redPacketInfo) {
        String orderNumber;
        int redPacketType;
        if (redPacketInfo != null) {
            orderNumber = redPacketInfo.getOrderNumber();
        } else {
            orderNumber = null;
        }
        Pair[] pairArr = new Pair[2];
        if (redPacketInfo != null) {
            redPacketType = redPacketInfo.getRedPacketType();
        } else {
            redPacketType = 0;
        }
        pairArr[0] = TuplesKt.to("redpacket_type", String.valueOf(redPacketType));
        pairArr[1] = TuplesKt.to("status", "已领取");
        C1AZ6.LIZ("chat_red_envelope_recipient_feel_good", orderNumber, MapsKt__MapsKt.mapOf(pairArr), 8);
    }

    @Override // X.InterfaceC1829060xaX
    public final void LIZJ(boolean z) throws Resources.NotFoundException {
        if (((LiveData) LJJIJ().j.getValue()).getValue() == null) {
            C0MRZ.LIZIZ("RedPacketDetailPanel", "onRedPacketOpenResult response invalid");
            return;
        }
        if (z) {
            this.K = true;
        }
        LJJIZ();
    }

    public final void LJJJJJ(String str) throws Resources.NotFoundException {
        FragmentActivity fragmentActivity = this.a;
        if (str == null || str.length() == 0) {
            str = this.a.getResources().getString(R.string.__res_0x7f1147e7);
        }
        DuxToast.showText(fragmentActivity, str);
        C1AYN.LJIIZILJ("chat_redpacket_window_show", LJJIJ(), MapsKt__MapsJVMKt.mapOf(TuplesKt.to("status", "failed")));
    }

    @Override // X.AbstractC2184481AUp
    public final void LJIIL(C2185381AYb params) throws Throwable {
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(params, "params");
        if (params.LJ != null && this.b != null) {
            this.a.overridePendingTransition(R.anim.__res_0x7f0101b7, 0);
            RedPacketDetailResponse redPacketDetailResponse = params.LJ;
            RedPacketDetailViewModel redPacketDetailViewModelLJJIJ = LJJIJ();
            Intrinsics.checkNotNull(redPacketDetailResponse);
            redPacketDetailViewModelLJJIJ.sl1(redPacketDetailResponse, params, false);
            LJJIJIIJIL();
            LJJJ();
            LJJJJ();
            BaseAdapter<? extends RecyclerView.ViewHolder> baseAdapterLJIJJLI = LJIJJLI();
            String str = params.LIZ;
            RedPacketInfo redPacketInfoLJJZZI = redPacketDetailResponse.LJJZZI();
            String orderNumber = null;
            if (redPacketInfoLJJZZI != null) {
                numValueOf = Integer.valueOf(redPacketInfoLJJZZI.getRedPacketType());
            } else {
                numValueOf = null;
            }
            baseAdapterLJIJJLI.LLLLIL(numValueOf, false, str, LJJJJIZL());
            RedPacketDetailViewModel redPacketDetailViewModelLJJIJ2 = LJJIJ();
            RedPacketInfo redPacketInfoLJJZZI2 = redPacketDetailResponse.LJJZZI();
            if (redPacketInfoLJJZZI2 != null) {
                orderNumber = redPacketInfoLJJZZI2.getOrderNumber();
            }
            redPacketDetailViewModelLJJIJ2.rl1(orderNumber);
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("open fail: ");
        sb.append(params);
        C0MRZ.LIZIZ("RedPacketDetailPanel", StringBuilderCache.release(sb));
        this.a.finish();
    }

    public final void LJJJI(RedPacketOpenResponse redPacketOpenResponse) {
        String orderNumber;
        ((LiveData) LJJIJ().f10306m.getValue()).setValue(Boolean.FALSE);
        LJJIJ().ql1().setValue(C1AYH.LIZ(redPacketOpenResponse));
        LJJIJ().yl1();
        LJJJJJL();
        RedPacketDetailViewModel redPacketDetailViewModelLJJIJ = LJJIJ();
        RedPacketInfo redPacketInfoLJLIL = redPacketOpenResponse.LJLIL();
        if (redPacketInfoLJLIL != null) {
            orderNumber = redPacketInfoLJLIL.getOrderNumber();
        } else {
            orderNumber = null;
        }
        redPacketDetailViewModelLJJIJ.rl1(orderNumber);
        LJJIJLIJ(redPacketOpenResponse.LJLIL());
    }

    @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
    public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
        Object objCreateFailure;
        String strOptString;
        Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
        try {
            XReadableMap params = jsEvent.getParams();
            if (params != null) {
                strOptString = XCollectionsKt.optString(params, "page_tag", "");
            } else {
                strOptString = null;
            }
            if (Intrinsics.areEqual(strOptString, "detail")) {
                LJJIL("chat_redpacket_detail_exit", null);
                this.c.B2();
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("receive js event: ");
            sb.append(jsEvent.getEventName());
            sb.append(", pageTag: ");
            sb.append(strOptString);
            C0MRZ.LIZ("RedPacketDetailPanel", StringBuilderCache.release(sb));
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.fun.red.pa.RedPacketDetailPanel", "orec1jse", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("receive js event error: ");
            sb2.append(thM1869exceptionOrNullimpl.getMessage());
            C0MRZ.LIZIZ("RedPacketDetailPanel", StringBuilderCache.release(sb2));
        }
    }

    @Override // X.InterfaceC1829060xaX
    public final void LIZIZ(String source) {
        RedPacketInfo redPacketInfoLJJZZI;
        Intrinsics.checkNotNullParameter(source, "source");
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(LJJIJ().e.LIZ);
        if (conversationLJII != null && conversationLJII.getConversationShortId() > 0 && conversationLJII.getMemberCount() > 0) {
            FragmentActivity fragmentActivity = this.a;
            String str = LJJIJ().e.LIZ;
            RedPacketEnterMethod redPacketEnterMethod = RedPacketEnterMethod.CLICK_LUCKY_KING_GUIDE;
            if (RedPacketUtils.LIZIZ(fragmentActivity, str, redPacketEnterMethod.getValue(), source, null).getFirst().booleanValue()) {
                String conversationId = conversationLJII.getConversationId();
                Intrinsics.checkNotNullExpressionValue(conversationId, "getConversationId(...)");
                RedPacketSendParams redPacketSendParams = new RedPacketSendParams(conversationId, String.valueOf(conversationLJII.getConversationShortId()), true);
                redPacketSendParams.setGroupMemberCount(conversationLJII.getMemberCount());
                redPacketSendParams.setTeaSource(source);
                redPacketSendParams.setEnterMethod(redPacketEnterMethod.getValue());
                redPacketSendParams.setConfigId(IMRedPacketCoverConfig.LIZJ());
                RedPacketDetailResponse value = LJJIJ().ql1().getValue();
                if (value != null && (redPacketInfoLJJZZI = value.LJJZZI()) != null) {
                    redPacketSendParams.setRedPacketType(String.valueOf(redPacketInfoLJJZZI.getRedPacketType()));
                    redPacketSendParams.setOpenMode(redPacketInfoLJJZZI.getOpenMode());
                }
                this.c.LLLIIII(redPacketSendParams);
                return;
            }
            return;
        }
        DmtToast.makeNeutralToast(this.a, R.string.__res_0x7f1147b9).show();
    }

    public final void LJJIJIIJI(String str) {
        Map<String, String> localExt;
        boolean z;
        String str2;
        RedPacketOpenResponse value;
        if (this.S) {
            return;
        }
        this.S = true;
        ViewGroup.LayoutParams layoutParams = LJJI().getLayoutParams();
        RedPacketUtils redPacketUtils = RedPacketUtils.LIZ;
        float f = this.f10279X;
        redPacketUtils.getClass();
        layoutParams.height = RedPacketUtils.LJ(f);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(LJJI(), layoutParams);
        View view = (View) this.g.getValue();
        int iDip2Px = (int) UIUtils.dip2Px(this.a, 24.0f);
        Intrinsics.checkNotNullParameter(view, "<this>");
        ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
        if (layoutParams2 != null) {
            layoutParams2.height = iDip2Px;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams2);
        }
        LJJIFFI().setImageDrawable(ContextCompat.getDrawable(AppContextManager.INSTANCE.getApplicationContext(), R.drawable.im_red_packet_cover_default));
        LJJIFFI().setScaleType(ImageView.ScaleType.CENTER_CROP);
        if (str.length() != 0) {
            UrlModel urlModel = new UrlModel();
            urlModel.setUrlList(CollectionsKt__CollectionsJVMKt.listOf(str));
            C2185541AYr.LIZJ(this.a, urlModel, new DummyImageLoadListener() { // from class: X.1AV2
                @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                public final void onFailed(Throwable th) {
                }

                @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                public final void onCompleted(Bitmap bitmap) {
                    if (bitmap != null) {
                        this.a.LJJIFFI().setImageBitmap(bitmap);
                        return;
                    }
                    ViewGroup.LayoutParams layoutParams3 = this.a.LJJI().getLayoutParams();
                    RedPacketUtils redPacketUtils2 = RedPacketUtils.LIZ;
                    float f2 = this.a.f10280Y;
                    redPacketUtils2.getClass();
                    layoutParams3.height = RedPacketUtils.LJ(f2);
                    this.a.LJJIFFI().setScaleType(ImageView.ScaleType.FIT_XY);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.a.LJJI(), layoutParams3);
                }
            }, -1, -1);
        }
        ((View) this.r.getValue()).setVisibility(8);
        Message message = LJJIJ().e.LIZLLL;
        if (message != null) {
            localExt = message.getLocalExt();
        } else {
            localExt = null;
        }
        if (localExt != null && localExt.containsKey("a:s_awe_red_packet_state")) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            str2 = "unopened";
        } else {
            str2 = localExt.get("a:s_awe_red_packet_state");
        }
        if (Intrinsics.areEqual(str2, "unopened") || ((value = ((RedPacketOpenViewModel) this.f10277J.getValue()).tl1().getValue()) != null && value.LJJZZI() == RedPacketOpenStatus.SUCCESS.getValue())) {
            CJPayKotlinExtensionsKt.postDelaySafely(this.a, new ALambdaS877S0100000_46(this, 517), PageSessionHandleDelay.DEFAULT);
        }
    }

    public final void LJJIL(String str, Map<String, String> map) {
        C1AYN.LJIIZILJ(str, LJJIJ(), map);
    }

    public static ValueAnimator LJJIIZI(int i, View view) {
        if (view != null) {
            int height = view.getHeight();
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(height, UnitUtils.dp2px(i));
            valueAnimatorOfInt.setInterpolator(new PathInterpolator(0.25f, 0.1f, 0.25f, 1.0f));
            valueAnimatorOfInt.addUpdateListener(new AUListenerS208S0200000_1(layoutParams, view, 27));
            valueAnimatorOfInt.setDuration(300L);
            return valueAnimatorOfInt;
        }
        return null;
    }

    public final void LJJIJIL(RedPacketOpenResponse openResponse, C2185381AYb params) {
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(openResponse, "openResponse");
        Intrinsics.checkNotNullParameter(params, "params");
        RedPacketDetailViewModel redPacketDetailViewModelLJJIJ = LJJIJ();
        redPacketDetailViewModelLJJIJ.getClass();
        redPacketDetailViewModelLJJIJ.e = params;
        redPacketDetailViewModelLJJIJ.ql1().setValue(C1AYH.LIZ(openResponse));
        redPacketDetailViewModelLJJIJ.ol1(openResponse.LJLIL());
        LJJIJIIJIL();
        LJJJJ();
        BaseAdapter<? extends RecyclerView.ViewHolder> baseAdapterLJIJJLI = LJIJJLI();
        String str = params.LIZ;
        RedPacketInfo redPacketInfoLJLIL = openResponse.LJLIL();
        String orderNumber = null;
        if (redPacketInfoLJLIL != null) {
            numValueOf = Integer.valueOf(redPacketInfoLJLIL.getRedPacketType());
        } else {
            numValueOf = null;
        }
        baseAdapterLJIJJLI.LLLLIL(numValueOf, true, str, LJJJJIZL());
        RedPacketDetailViewModel redPacketDetailViewModelLJJIJ2 = LJJIJ();
        RedPacketInfo redPacketInfoLJLIL2 = openResponse.LJLIL();
        if (redPacketInfoLJLIL2 != null) {
            orderNumber = redPacketInfoLJLIL2.getOrderNumber();
        }
        redPacketDetailViewModelLJJIJ2.rl1(orderNumber);
        if (!LJJJ()) {
            LJJIJLIJ(openResponse.LJLIL());
        }
    }

    public final void LJJIJL(RedPacketDetailResponse detailResponse, C2185381AYb params) {
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(detailResponse, "detailResponse");
        Intrinsics.checkNotNullParameter(params, "params");
        LJJIJ().sl1(detailResponse, params, true);
        LJJIJIIJIL();
        LJJJJ();
        BaseAdapter<? extends RecyclerView.ViewHolder> baseAdapterLJIJJLI = LJIJJLI();
        String str = params.LIZ;
        RedPacketInfo redPacketInfoLJJZZI = detailResponse.LJJZZI();
        if (redPacketInfoLJJZZI != null) {
            numValueOf = Integer.valueOf(redPacketInfoLJJZZI.getRedPacketType());
        } else {
            numValueOf = null;
        }
        baseAdapterLJIJJLI.LLLLIL(numValueOf, true, str, LJJJJIZL());
        LJJIII().setVisibility(8);
        ((View) this.f.getValue()).setVisibility(8);
        this.U = false;
        ((LiveData) LJJIJ().f10306m.getValue()).observe(this.a, new C2279208pf(new ALambdaS930S0100000_46(this, 428)));
        ((LiveData) LJJIJ().j.getValue()).observe(this.a, new AObjectS162S0100000_24(this, 76));
        ((LiveData) LJJIJ().k.getValue()).observe(this.a, new C2279208pf(new ALambdaS930S0100000_46(this, 429)));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RedPacketDetailPanel(RedPacketReceiveActivity ctx, ViewGroup container, C1AYC panelHost) {
        super(container, ctx);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(panelHost, "panelHost");
        this.c = panelHost;
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 530));
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 499));
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 527));
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 519));
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, MediaPlayer.MEDIA_PLAYER_OPTION_MODULE_ID));
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 516));
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 515));
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_EXPIRED_LICENSE));
        this.l = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, LivePhotoEditExperiments.DEFAULT));
        this.f10281m = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 501));
        this.n = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 529));
        this.o = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 528));
        this.p = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 518));
        this.q = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(container, 489));
        this.r = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 531));
        this.f10282t = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 521));
        this.u = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 525));
        this.v = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 526));
        this.w = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 524));
        this.x = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(container, 367));
        this.y = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_DIR));
        this.z = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 508));
        this.A = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 506));
        this.B = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 507));
        this.C = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 509));
        this.D = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 505));
        this.E = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 502));
        this.F = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, BuildConfig.VERSION_CODE));
        this.G = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 503));
        this.H = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(261));
        this.I = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(ctx, 532));
        this.f10277J = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(ctx, 520));
        this.L = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(ctx, MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_FILENAME));
        this.M = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(ctx, 512));
        AObjectS182S0100000_46 aObjectS182S0100000_46 = new AObjectS182S0100000_46(this, 130);
        this.N = aObjectS182S0100000_46;
        AObjectS182S0100000_46 aObjectS182S0100000_462 = new AObjectS182S0100000_46(this, 129);
        this.f10278O = aObjectS182S0100000_462;
        AObjectS182S0100000_46 aObjectS182S0100000_463 = new AObjectS182S0100000_46(this, 131);
        this.P = aObjectS182S0100000_463;
        AObjectS173S0100000_36 aObjectS173S0100000_36 = new AObjectS173S0100000_36(this, 13);
        this.Q = aObjectS173S0100000_36;
        this.U = true;
        this.f10279X = 320;
        this.f10280Y = 124;
        this.Z = RedPacketReceiveActivity.PanelType.DETAIL;
        this.H0 = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 522));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(container);
        ImmersionBar immersionBarWith = ImmersionBar.with(ctx);
        immersionBarWith.statusBarDarkFont(false);
        immersionBarWith.init();
        RedPacketCoverManageViewModel redPacketCoverManageViewModelLJIL = LJIL();
        redPacketCoverManageViewModelLJIL.Yk1().observe(this.a, aObjectS182S0100000_46);
        ((LiveData) redPacketCoverManageViewModelLJIL.c.getValue()).observe(this.a, aObjectS182S0100000_462);
        ((LiveData) LJJ().c.getValue()).observe(this.a, aObjectS182S0100000_463);
        ((LiveData) LJJIJ().q.getValue()).observe(this.a, aObjectS173S0100000_36);
    }

    @Override // X.C14VC
    public final void LJFF(final String str, final boolean z, final boolean z2, final boolean z3) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onRedPacketVerifyEnd: ");
        sb.append(str);
        C0MRZ.LIZJ("RedPacketDetailPanel", StringBuilderCache.release(sb));
        Task.call(new Callable() { // from class: X.1AXd
            @Override // java.util.concurrent.Callable
            public final Object call() {
                String strLIZ;
                String str2 = str;
                if (str2 != null && str2.length() != 0) {
                    strLIZ = str;
                } else if (z) {
                    strLIZ = C23435090c.LIZ(R.string.__res_0x7f1147ba);
                } else {
                    strLIZ = "";
                }
                if (z3) {
                    return Boolean.valueOf(((View) this.e.getValue()).performClick());
                }
                if (this.LJJIJ().s) {
                    ((LiveData) this.LJJIJ().n.getValue()).setValue(Boolean.TRUE);
                    this.LJJIJ().s = false;
                    return Unit.INSTANCE;
                }
                if (z2) {
                    ((LiveData) this.LJJIJ().n.getValue()).setValue(Boolean.TRUE);
                    return Unit.INSTANCE;
                }
                if (strLIZ.length() > 0) {
                    RedPacketUtils redPacketUtils = RedPacketUtils.LIZ;
                    FragmentActivity fragmentActivity = this.a;
                    redPacketUtils.getClass();
                    RedPacketUtils.LJIILJJIL(fragmentActivity, strLIZ, 0);
                }
                return Unit.INSTANCE;
            }
        }, Task.UI_THREAD_EXECUTOR);
    }
}
