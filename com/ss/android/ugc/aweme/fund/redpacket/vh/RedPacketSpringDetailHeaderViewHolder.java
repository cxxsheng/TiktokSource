package com.ss.android.ugc.aweme.fund.redpacket.vh;

import X.AbstractC1829010xaS;
import X.C0FF8;
import X.C0FXG;
import X.C0MRZ;
import X.C1440650nU4;
import X.C1AY4;
import X.C1AYN;
import X.C1AZK;
import X.C2184571AUy;
import X.C2185271AXq;
import X.C2185541AYr;
import X.C2323441FqN;
import X.C23435090c;
import X.C2348771Gq8;
import X.C555440Ljf;
import X.C559630LqQ;
import X.C568800MCl;
import X.InterfaceC1032500crl;
import X.InterfaceC1829040xaV;
import X.InterfaceC2348781Gq9;
import Y.ACListenerS1S0400000_2;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS61S0100000_24;
import Y.ACListenerS82S0100000_46;
import Y.AObjectS165S0100000_28;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.android.ttcjpaysdk.base.ktextension.CJPayViewExtensionsKt;
import com.bytedance.android.anniex.api.AnnieXApiKt;
import com.bytedance.android.anniex.api.AnnieXLynxModelBuilder;
import com.bytedance.android.anniex.assemble.AnnieX;
import com.bytedance.android.anniex.model.AnnieXLynxModel;
import com.bytedance.android.anniex.model.LynxViewBuilderParams;
import com.bytedance.android.anniex.ui.AnnieXLynxView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.im.core.client.callback.EmojiTipsTitleScence;
import com.bytedance.im.core.model.Message;
import com.bytedance.lighten.core.listener.DummyImageLoadListener;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.controller.BaseControllerListener;
import com.facebook.imagepipeline.image.ImageInfo;
import com.lynx.tasm.ThreadStrategyForRendering;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.AvatarImageView;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.emoji.base.BaseEmoji;
import com.ss.android.ugc.aweme.emoji.model.Emoji;
import com.ss.android.ugc.aweme.emoji.view.ImEmojiImageView;
import com.ss.android.ugc.aweme.fund.base.view.CenterImageSpan;
import com.ss.android.ugc.aweme.fund.redpacket.RedPacketReceiveActivity;
import com.ss.android.ugc.aweme.fund.redpacket.experiment.ABRedPacketReplyEmojiShowTitle;
import com.ss.android.ugc.aweme.fund.redpacket.experiment.IMRedPacketDetailRewardConfig;
import com.ss.android.ugc.aweme.fund.redpacket.experiment.IMRedPacketDetailRewardSettings;
import com.ss.android.ugc.aweme.fund.redpacket.model.QueryLotteryResult;
import com.ss.android.ugc.aweme.fund.redpacket.model.RedPacketDetailResponse;
import com.ss.android.ugc.aweme.fund.redpacket.model.RedPacketEmojiInfo;
import com.ss.android.ugc.aweme.fund.redpacket.model.RedPacketInfo;
import com.ss.android.ugc.aweme.fund.redpacket.model.RedPacketPromotionInfo;
import com.ss.android.ugc.aweme.fund.redpacket.utils.RedPacketUtils;
import com.ss.android.ugc.aweme.fund.redpacket.vh.RedPacketSpringDetailHeaderViewHolder;
import com.ss.android.ugc.aweme.fund.redpacket.viewmodel.RedPacketDetailViewModel;
import com.ss.android.ugc.aweme.fund.redpacket.widget.DetailPasswordSendLayout;
import com.ss.android.ugc.aweme.im.sdk.chat.group.model.IMMember;
import com.ss.android.ugc.aweme.im.sdk.chat.model.EmojiContent;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.ttm.player.MediaPlayer;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.ALambdaS170S1100000_46;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.ALambdaS912S0100000_28;
import kotlin.jvm.internal.ALambdaS930S0100000_46;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes42.dex */
public class RedPacketSpringDetailHeaderViewHolder extends AbstractC1829010xaS {
    public static final /* synthetic */ int P = 0;
    public boolean A;
    public final Lazy B;
    public final Lazy C;
    public final Lazy D;
    public boolean E;
    public final Lazy F;
    public boolean G;
    public final Lazy H;
    public final Lazy I;

    /* renamed from: J, reason: collision with root package name */
    public final Lazy f10299J;
    public final Lazy K;
    public final Lazy L;
    public final Lazy M;
    public final Function1<View, Unit> N;

    /* renamed from: O, reason: collision with root package name */
    public final Lazy f10300O;
    public String a;
    public InterfaceC1032500crl b;
    public final Lazy c;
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
    public final Lazy f10301m;
    public final Lazy n;
    public final Lazy o;
    public final Lazy p;
    public final Lazy q;
    public final Lazy r;
    public final Lazy s;

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f10302t;
    public final Lazy u;
    public final Lazy v;
    public final Lazy w;
    public AnnieXLynxView x;
    public C1AY4 y;
    public final Lazy z;

    public final LinearLayout C2() {
        return (LinearLayout) this.s.getValue();
    }

    public final DuxTextView D2() {
        return (DuxTextView) this.e.getValue();
    }

    public final MutableLiveData<Boolean> F2() {
        return (MutableLiveData) this.F.getValue();
    }

    public final RedPacketDetailViewModel G2() {
        return (RedPacketDetailViewModel) this.z.getValue();
    }

    public final View H2() {
        return (View) this.n.getValue();
    }

    @Override // X.AbstractC1829010xaS
    public final void release() {
        AnnieXLynxView annieXLynxView = this.x;
        if (annieXLynxView != null) {
            annieXLynxView.destroy();
        }
        C0MRZ.LIZJ("RedPacketSpringDetailHeaderViewHolder", "release annieXLynxView");
    }

    public final AvatarImageView v2() {
        return (AvatarImageView) this.d.getValue();
    }

    public final RedPacketReceiveActivity w2() {
        Context context = this.itemView.getContext();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type com.ss.android.ugc.aweme.fund.redpacket.RedPacketReceiveActivity");
        return (RedPacketReceiveActivity) context;
    }

    public final LottieAnimationView z2() {
        return (LottieAnimationView) this.i.getValue();
    }

    public final QueryLotteryResult x2() {
        QueryLotteryResult queryLotteryResult = new QueryLotteryResult(null, null, 0L);
        queryLotteryResult.setResult("FAIL");
        queryLotteryResult.setMessage(w2().getResources().getString(R.string.__res_0x7f11476d));
        return queryLotteryResult;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public List<View> A2() {
        return CollectionsKt__CollectionsKt.mutableListOf(this.k.getValue(), H2(), this.p.getValue());
    }

    public final void K2() throws Resources.NotFoundException {
        this.G = false;
        ((View) this.H.getValue()).setVisibility(0);
        ((View) this.I.getValue()).setVisibility(8);
        o2();
        ((LiveData) G2().q.getValue()).setValue(Boolean.FALSE);
    }

    public void l2() throws Resources.NotFoundException {
        final RedPacketPromotionInfo redPacketPromotionInfoLJJLIIIJLLLLLLLZ;
        o2();
        if (this.G) {
            ((View) this.H.getValue()).setVisibility(8);
            RedPacketDetailResponse value = G2().ql1().getValue();
            Long lValueOf = null;
            if (value != null && (redPacketPromotionInfoLJJLIIIJLLLLLLLZ = value.LJJLIIIJLLLLLLLZ()) != null && redPacketPromotionInfoLJJLIIIJLLLLLLLZ.isValid()) {
                if (redPacketPromotionInfoLJJLIIIJLLLLLLLZ.getPromotionIcon() != null && (!StringsKt__StringsKt.isBlank(r0))) {
                    RedPacketReceiveActivity redPacketReceiveActivityW2 = w2();
                    UrlModel urlModel = new UrlModel();
                    urlModel.setUrlList(CollectionsKt__CollectionsJVMKt.listOf(redPacketPromotionInfoLJJLIIIJLLLLLLLZ.getPromotionIcon()));
                    C2185541AYr.LIZJ(redPacketReceiveActivityW2, urlModel, new DummyImageLoadListener() { // from class: X.1AV8
                        @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                        public final void onFailed(Throwable th) throws Resources.NotFoundException {
                            this.a.m2(redPacketPromotionInfoLJJLIIIJLLLLLLLZ, null);
                        }

                        @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                        public final void onCompleted(Bitmap bitmap) throws Resources.NotFoundException {
                            if (bitmap != null) {
                                RedPacketSpringDetailHeaderViewHolder redPacketSpringDetailHeaderViewHolder = this.a;
                                RedPacketPromotionInfo redPacketPromotionInfo = redPacketPromotionInfoLJJLIIIJLLLLLLLZ;
                                try {
                                    redPacketSpringDetailHeaderViewHolder.m2(redPacketPromotionInfo, new BitmapDrawable(bitmap));
                                    return;
                                } catch (Throwable th) {
                                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.fun.red.vh.RedPacketSpringDetailHeaderViewHolder$bindBCVoucherEntrance$2$2", "ocom21", "java/lang/Throwable", ProfileManager.VERSION);
                                    redPacketSpringDetailHeaderViewHolder.m2(redPacketPromotionInfo, null);
                                    return;
                                }
                            }
                            this.a.m2(redPacketPromotionInfoLJJLIIIJLLLLLLLZ, null);
                        }
                    }, (int) UIUtils.dip2Px(w2(), 14.5f), (int) UIUtils.dip2Px(w2(), 14.0f));
                } else {
                    m2(redPacketPromotionInfoLJJLIIIJLLLLLLLZ, null);
                }
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(((View) this.I.getValue()).getViewTreeObserver(), new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.1AXl
                /* JADX WARN: Removed duplicated region for block: B:33:0x008c  */
                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void onGlobalLayout() {
                    /*
                        r6 = this;
                        com.ss.android.ugc.aweme.fund.redpacket.vh.RedPacketSpringDetailHeaderViewHolder r4 = r6.a
                        android.view.View r0 = r4.H2()
                        if (r0 == 0) goto L8b
                        boolean r0 = r4.G
                        if (r0 == 0) goto L8b
                        r0 = 2
                        int[] r3 = new int[r0]
                        android.view.View r0 = r4.H2()
                        com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationInWindow(r0, r3)
                        android.view.View r0 = r4.H2()
                        int r1 = r0.getHeight()
                        r2 = 1
                        r0 = r3[r2]
                        int r1 = r1 + r0
                        com.ss.android.ugc.aweme.fund.redpacket.RedPacketReceiveActivity r0 = r4.w2()
                        int r5 = com.bytedance.dux.tools.DuxUnitExtensionKt.LIZIZ(r0)
                        int r5 = r5 - r1
                        com.ss.android.ugc.aweme.fund.redpacket.RedPacketReceiveActivity r1 = r4.w2()
                        r0 = 1125646336(0x43180000, float:152.0)
                        float r0 = com.bytedance.common.utility.UIUtils.dip2Px(r1, r0)
                        int r0 = (int) r0
                        int r5 = r5 - r0
                        X.1AY4 r0 = r4.y
                        r3 = 0
                        if (r0 == 0) goto La9
                        com.ss.android.ugc.aweme.fund.redpacket.model.RedPacketInfo r0 = r0.LIZ
                        if (r0 == 0) goto La9
                        java.lang.String r0 = r0.getCoverId()
                        if (r0 == 0) goto La9
                        boolean r0 = kotlin.text.StringsKt.isBlank(r0)
                        r0 = r0 ^ 1
                        if (r0 != r2) goto La9
                        r0 = 1
                    L4f:
                        r1 = 0
                        if (r0 == 0) goto L8c
                        X.1AY4 r0 = r4.y
                        if (r0 == 0) goto L5e
                        com.ss.android.ugc.aweme.fund.redpacket.model.RedPacketInfo r0 = r0.LIZ
                        if (r0 == 0) goto L5e
                        java.lang.String r1 = r0.getCoverId()
                    L5e:
                        java.lang.String r0 = "cover_default"
                        boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
                        if (r0 != 0) goto L8c
                        com.ss.android.ugc.aweme.fund.redpacket.RedPacketReceiveActivity r1 = r4.w2()
                        r0 = 1113587712(0x42600000, float:56.0)
                        float r0 = com.bytedance.common.utility.UIUtils.dip2Px(r1, r0)
                    L70:
                        int r5 = (int) r0
                    L71:
                        kotlin.Lazy r0 = r4.I
                        java.lang.Object r2 = r0.getValue()
                        android.view.View r2 = (android.view.View) r2
                        android.view.ViewGroup$LayoutParams r1 = r2.getLayoutParams()
                        boolean r0 = r1 instanceof android.widget.LinearLayout.LayoutParams
                        if (r0 == 0) goto L88
                        android.view.ViewGroup$MarginLayoutParams r1 = (android.view.ViewGroup.MarginLayoutParams) r1
                        if (r1 == 0) goto L88
                        r1.setMargins(r3, r5, r3, r3)
                    L88:
                        r2.setVisibility(r3)
                    L8b:
                        return
                    L8c:
                        if (r5 <= 0) goto L9e
                        float r2 = (float) r5
                        com.ss.android.ugc.aweme.fund.redpacket.RedPacketReceiveActivity r1 = r4.w2()
                        r0 = 1135542272(0x43af0000, float:350.0)
                        float r0 = com.bytedance.common.utility.UIUtils.dip2Px(r1, r0)
                        int r0 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
                        if (r0 >= 0) goto L9e
                        goto L71
                    L9e:
                        com.ss.android.ugc.aweme.fund.redpacket.RedPacketReceiveActivity r1 = r4.w2()
                        r0 = 1127481344(0x43340000, float:180.0)
                        float r0 = com.bytedance.common.utility.UIUtils.dip2Px(r1, r0)
                        goto L70
                    La9:
                        r0 = 0
                        goto L4f
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.ViewTreeObserverOnGlobalLayoutListenerC2185221AXl.onGlobalLayout():void");
                }
            });
            RedPacketDetailViewModel redPacketDetailViewModelG2 = G2();
            Message message = G2().e.LIZLLL;
            if (message != null) {
                lValueOf = Long.valueOf(message.getSender());
            }
            C1AYN.LJIIZILJ("wallet_im_redpacket_detail_bind_show", redPacketDetailViewModelG2, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("from_user_id", String.valueOf(lValueOf))));
            return;
        }
        this.G = false;
        ((View) this.H.getValue()).setVisibility(0);
        ((View) this.I.getValue()).setVisibility(8);
    }

    public final void o2() throws Resources.NotFoundException {
        QueryLotteryResult queryLotteryResultLJJLL;
        RedPacketDetailResponse value;
        QueryLotteryResult queryLotteryResultLJJLL2;
        String message;
        RedPacketDetailResponse value2 = G2().ql1().getValue();
        if (value2 != null && (queryLotteryResultLJJLL = value2.LJJLL()) != null && queryLotteryResultLJJLL.isFailed() && 1 != 0 && (value = G2().ql1().getValue()) != null && (queryLotteryResultLJJLL2 = value.LJJLL()) != null && (message = queryLotteryResultLJJLL2.getMessage()) != null && (!StringsKt__StringsKt.isBlank(message))) {
            Drawable drawable = w2().getResources().getDrawable(R.drawable.__res_0x7f082868);
            StringBuilder sb = StringBuilderCache.get();
            sb.append(' ');
            sb.append(message);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(StringBuilderCache.release(sb));
            int iDip2Px = (int) UIUtils.dip2Px(w2(), 16.5f);
            int iDip2Px2 = (int) UIUtils.dip2Px(w2(), 16.0f);
            drawable.setBounds(0, 0, iDip2Px, iDip2Px2);
            Intrinsics.checkNotNull(drawable);
            CenterImageSpan centerImageSpan = new CenterImageSpan(drawable);
            centerImageSpan.a = iDip2Px;
            centerImageSpan.b = iDip2Px2;
            WeakReference<Drawable> weakReference = centerImageSpan.e;
            if (weakReference != null) {
                weakReference.clear();
            }
            int iDip2Px3 = (int) UIUtils.dip2Px(w2(), 4.0f);
            centerImageSpan.c = 0;
            centerImageSpan.d = iDip2Px3;
            WeakReference<Drawable> weakReference2 = centerImageSpan.e;
            if (weakReference2 != null) {
                weakReference2.clear();
            }
            spannableStringBuilder.setSpan(centerImageSpan, 0, 1, 17);
            ((TextView) this.M.getValue()).setText(spannableStringBuilder);
            ((TextView) this.M.getValue()).setMovementMethod(LinkMovementMethod.getInstance());
            ((TextView) this.M.getValue()).setHighlightColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#00000000"));
            ((View) this.L.getValue()).setVisibility(0);
            return;
        }
        ((View) this.L.getValue()).setVisibility(8);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void q2() throws Resources.NotFoundException {
        RedPacketInfo redPacketInfo;
        boolean z;
        String strRelease;
        C1AY4 c1ay4 = this.y;
        if (c1ay4 != null && (redPacketInfo = c1ay4.LIZ) != null) {
            if (redPacketInfo.getCurUserReceivedAmount() > 0) {
                if (redPacketInfo.getCurUserRewardAmount() > 0) {
                    String detailRewardDesc = ((IMRedPacketDetailRewardConfig) IMRedPacketDetailRewardSettings.LIZIZ.getValue()).getDetailRewardDesc();
                    RedPacketUtils redPacketUtils = RedPacketUtils.LIZ;
                    Long lValueOf = Long.valueOf(redPacketInfo.getCurUserRewardAmount());
                    redPacketUtils.getClass();
                    String strLIZJ = RedPacketUtils.LIZJ(lValueOf);
                    if (detailRewardDesc != null && detailRewardDesc.length() != 0) {
                        z = false;
                    } else {
                        z = true;
                    }
                    if (!z) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(detailRewardDesc);
                        sb.append(' ');
                        String str = String.format(C23435090c.LIZ(R.string.__res_0x7f1147aa), Arrays.copyOf(new Object[]{strLIZJ}, 1));
                        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                        sb.append(str);
                        strRelease = StringBuilderCache.release(sb);
                    } else {
                        strRelease = String.format(C23435090c.LIZ(R.string.__res_0x7f114792), Arrays.copyOf(new Object[]{strLIZJ}, 1));
                        Intrinsics.checkNotNullExpressionValue(strRelease, "format(...)");
                    }
                    ((View) this.D.getValue()).setVisibility(0);
                    ((TextView) this.D.getValue()).setText(strRelease);
                    RedPacketUtils.LJFF((DuxTextView) this.D.getValue());
                }
                TextView textView = (TextView) this.l.getValue();
                RedPacketUtils redPacketUtils2 = RedPacketUtils.LIZ;
                Long lValueOf2 = Long.valueOf(redPacketInfo.getCurUserReceivedAmount() + redPacketInfo.getCurUserRewardAmount());
                redPacketUtils2.getClass();
                textView.setText(RedPacketUtils.LIZJ(lValueOf2));
                TextView textView2 = (TextView) this.o.getValue();
                String curUserResultText = redPacketInfo.getCurUserResultText();
                if (curUserResultText == null || curUserResultText.length() <= 0 || curUserResultText == null) {
                    curUserResultText = C23435090c.LIZ(R.string.__res_0x7f11482b);
                }
                textView2.setText(curUserResultText);
                for (AppCompatTextView appCompatTextView : CollectionsKt__CollectionsKt.listOf((Object[]) new DuxTextView[]{this.f10301m.getValue(), this.l.getValue()})) {
                    RedPacketUtils.LIZ.getClass();
                    appCompatTextView.setTypeface(RedPacketUtils.LIZIZ, 0);
                }
                ((View) this.k.getValue()).setVisibility(0);
                H2().setVisibility(0);
            } else {
                ((View) this.k.getValue()).setVisibility(8);
                H2().setVisibility(8);
            }
            if (this.E) {
                C2184571AUy.LIZLLL((View) this.c.getValue());
            }
            C0FXG.LIZLLL((LiveData) G2().r.getValue(), w2(), new AObjectS165S0100000_28((Function1) new ALambdaS930S0100000_46(this, 441), 57));
            return;
        }
        C0MRZ.LIZIZ("RedPacketSpringDetailHeaderViewHolder", "bindRedPacketInfo redPacketInfo null");
    }

    public final <T extends View> T u2(int i) {
        T t2 = (T) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, i);
        Intrinsics.checkNotNullExpressionValue(t2, "findViewById(...)");
        return t2;
    }

    public void I2(C1AY4 headerModel) {
        Intrinsics.checkNotNullParameter(headerModel, "headerModel");
        this.y = headerModel;
        ((View) this.B.getValue()).setVisibility(0);
    }

    public final void t2(String str) {
        C0FF8 c0ff8 = new C0FF8();
        c0ff8.LIZ.LIZIZ = str;
        c0ff8.LIZIZ(UserRequestParam.Scene.CACHE_DB);
        UserRequestParam userRequestParam = c0ff8.LIZ;
        userRequestParam.LJ = "RedPacketSpringDetailHeaderViewHolder-enterPersonDetail";
        IMUserRepository.LJIILJJIL(userRequestParam, new ALambdaS170S1100000_46(this, str, 16));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RedPacketSpringDetailHeaderViewHolder(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 633));
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 625));
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 650));
        Lazy lazy = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 647));
        this.f = lazy;
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 648));
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 649));
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 636));
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 631));
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 621));
        this.l = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 622));
        this.f10301m = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 623));
        this.n = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 652));
        this.o = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 653));
        this.p = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 641));
        this.q = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 642));
        this.r = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 646));
        this.s = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 639));
        this.f10302t = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 643));
        this.u = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 645));
        this.v = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 644));
        this.w = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 637));
        this.z = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 651));
        this.A = true;
        this.B = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 632));
        this.C = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 638));
        this.D = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 640));
        this.F = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(443));
        this.H = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 635));
        this.I = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 628));
        this.f10299J = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 627));
        this.K = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 626));
        this.L = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 630));
        this.M = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 629));
        ALambdaS930S0100000_46 aLambdaS930S0100000_46 = new ALambdaS930S0100000_46(this, 444);
        this.N = aLambdaS930S0100000_46;
        this.f10300O = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 624));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(H2(), new ACListenerS61S0100000_24(this, 88));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener((View) lazy.getValue(), new ACListenerS40S0100000_2(aLambdaS930S0100000_46, (Function1<? super View, Unit>) 2275));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(z2(), new ACListenerS82S0100000_46(this, 32));
    }

    public void k2(C1AY4 headerModel) throws Resources.NotFoundException {
        RedPacketInfo redPacketInfo;
        int i;
        Intrinsics.checkNotNullParameter(headerModel, "headerModel");
        if (Intrinsics.areEqual(this.y, headerModel)) {
            return;
        }
        this.y = headerModel;
        if (Intrinsics.areEqual(headerModel.LIZLLL, Boolean.TRUE)) {
            ((View) this.B.getValue()).setVisibility(8);
            ((DetailPasswordSendLayout) this.C.getValue()).LJII(headerModel.LIZLLL, headerModel.LIZ, new C1AZK() { // from class: X.1AY2
                @Override // X.C1AZK
                public final void LIZ() {
                    InterfaceC1032500crl interfaceC1032500crl = this.LIZ.b;
                    if (interfaceC1032500crl != null) {
                        interfaceC1032500crl.LIZJ(false);
                    }
                }

                @Override // X.C1AZK
                public final void animationEnd() {
                    InterfaceC1032500crl interfaceC1032500crl = this.LIZ.b;
                    if (interfaceC1032500crl != null) {
                        interfaceC1032500crl.LIZJ(true);
                    }
                    C2184571AUy.LIZIZ(this.LIZ.C2(), this.LIZ.A2(), false);
                }
            });
            DetailPasswordSendLayout detailPasswordSendLayout = (DetailPasswordSendLayout) this.C.getValue();
            String text = C23435090c.LIZ(R.string.__res_0x7f11479f);
            detailPasswordSendLayout.getClass();
            Intrinsics.checkNotNullParameter(text, "text");
            ((TextView) detailPasswordSendLayout.LJII.getValue()).setText(text);
        } else {
            ((View) this.B.getValue()).setVisibility(0);
        }
        C2185271AXq c2185271AXq = headerModel.LIZIZ;
        if (c2185271AXq != null) {
            r2(c2185271AXq);
        }
        q2();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("fid", "send_packet_detail");
        C1AY4 c1ay4 = this.y;
        if (c1ay4 != null && (redPacketInfo = c1ay4.LIZ) != null) {
            if (redPacketInfo.isAllReceived()) {
                i = 2;
            } else {
                i = 1;
            }
            linkedHashMap.put("packet_status", Integer.valueOf(i));
            String orderNumber = redPacketInfo.getOrderNumber();
            if (orderNumber == null) {
                orderNumber = "";
            }
            linkedHashMap.put("envelope_order_no", orderNumber);
            linkedHashMap.put("main_amount_str", ((AppCompatTextView) this.l.getValue()).getText());
            linkedHashMap.put("cur_user_rect_amount", Long.valueOf(redPacketInfo.getCurUserReceivedAmount()));
            RedPacketUtils redPacketUtils = RedPacketUtils.LIZ;
            Long lValueOf = Long.valueOf(redPacketInfo.getCurUserRewardAmount());
            redPacketUtils.getClass();
            linkedHashMap.put("award_amount_str", RedPacketUtils.LIZJ(lValueOf));
            linkedHashMap.put("cur_user_reward_amount", Long.valueOf(redPacketInfo.getCurUserRewardAmount()));
            linkedHashMap.put("user_total_amount_str", RedPacketUtils.LIZJ(Long.valueOf(redPacketInfo.getAmount())));
            linkedHashMap.put("server_user_total_amount", Long.valueOf(redPacketInfo.getAmount()));
        }
        EventMapBuilder eventMapBuilderLIZJ = C1AYN.LIZJ("");
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            eventMapBuilderLIZJ.appendParam((String) entry.getKey(), entry.getValue());
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("redpacket_consistency_fund_value", eventMapBuilderLIZJ.builder(), "com.ss.android.ugc.aweme.fund.redpacket.utils.RedPacketLogger", "com.ss.android.ugc.aweme.fund.redpacket.utils.RedPacketLogger", "logRedPacketFundConsistencyEvent", "(Ljava/util/Map;)V", "0");
        F2().setValue(Boolean.TRUE);
        C0FXG.LIZLLL((LiveData) G2().o.getValue(), w2(), new AObjectS165S0100000_28((Function1) new ALambdaS930S0100000_46(this, 443), 57));
        C0FXG.LIZLLL((LiveData) G2().p.getValue(), w2(), new AObjectS165S0100000_28((Function1) new ALambdaS912S0100000_28(this, 145), 57));
    }

    /* JADX WARN: Type inference failed for: r0v15, types: [T, com.ss.android.ugc.aweme.im.sdk.chat.group.model.IMMember] */
    public final void p2(RedPacketDetailResponse redPacketDetailResponse) {
        String strLIZJ;
        RedPacketInfo redPacketInfoLJJZZI;
        String strLIZJ2;
        String strLIZJ3;
        String coverUrl;
        C2185271AXq c2185271AXq;
        C2185271AXq c2185271AXq2;
        C2185271AXq c2185271AXq3;
        if (redPacketDetailResponse != null) {
            C1AY4 c1ay4 = this.y;
            if (c1ay4 != null && (c2185271AXq3 = c1ay4.LIZIZ) != null) {
                strLIZJ = c2185271AXq3.LIZJ();
            } else {
                strLIZJ = null;
            }
            if (!C568800MCl.LJIIIIZZ(strLIZJ) && G2().e.LIZ.length() != 0 && (redPacketInfoLJJZZI = redPacketDetailResponse.LJJZZI()) != null && redPacketInfoLJJZZI.getCurUserReceivedAmount() > 0) {
                final Ref.ObjectRef objectRef = new Ref.ObjectRef();
                objectRef.element = "";
                RedPacketUtils redPacketUtils = RedPacketUtils.LIZ;
                C1AY4 c1ay42 = this.y;
                if (c1ay42 != null && (c2185271AXq2 = c1ay42.LIZIZ) != null) {
                    strLIZJ2 = c2185271AXq2.LIZJ();
                } else {
                    strLIZJ2 = null;
                }
                Function1<IMUser, Unit> function1 = new Function1<IMUser, Unit>() { // from class: com.ss.android.ugc.aweme.fund.redpacket.vh.RedPacketSpringDetailHeaderViewHolder$bindEmoji$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Removed duplicated region for block: B:6:0x000c  */
                    @Override // kotlin.jvm.functions.Function1
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(com.ss.android.ugc.aweme.im.service.model.IMUser r3) {
                        /*
                            r2 = this;
                            com.ss.android.ugc.aweme.im.service.model.IMUser r3 = (com.ss.android.ugc.aweme.im.service.model.IMUser) r3
                            kotlin.jvm.internal.Ref$ObjectRef<java.lang.String> r1 = r2
                            if (r3 == 0) goto Lc
                            java.lang.String r0 = r3.getUid()
                            if (r0 != 0) goto Le
                        Lc:
                            java.lang.String r0 = ""
                        Le:
                            r1.element = r0
                            kotlin.Unit r0 = kotlin.Unit.INSTANCE
                            return r0
                        */
                        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.fund.redpacket.vh.RedPacketSpringDetailHeaderViewHolder$bindEmoji$1.invoke(java.lang.Object):java.lang.Object");
                    }
                };
                redPacketUtils.getClass();
                RedPacketUtils.LJIIIZ(strLIZJ2, function1);
                Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
                String str = this.a;
                C1AY4 c1ay43 = this.y;
                if (c1ay43 != null && (c2185271AXq = c1ay43.LIZIZ) != null) {
                    strLIZJ3 = c2185271AXq.LIZJ();
                } else {
                    strLIZJ3 = null;
                }
                objectRef2.element = RedPacketUtils.LJIIIIZZ(str, strLIZJ3, new ALambdaS888S0100000_4(objectRef2, (Ref.ObjectRef<CharSequence>) 245));
                if (redPacketDetailResponse.LJJLJ() != null) {
                    List<RedPacketEmojiInfo> listLJJLJ = redPacketDetailResponse.LJJLJ();
                    Intrinsics.checkNotNull(listLJJLJ);
                    if (listLJJLJ.size() > 0) {
                        List<RedPacketEmojiInfo> listLJJLJ2 = redPacketDetailResponse.LJJLJ();
                        Intrinsics.checkNotNull(listLJJLJ2);
                        RedPacketInfo redPacketInfoLJJZZI2 = redPacketDetailResponse.LJJZZI();
                        if (redPacketInfoLJJZZI2 != null && redPacketInfoLJJZZI2.getCurUserReceivedAmount() > 0) {
                            ((TextView) this.r.getValue()).setText(C23435090c.LIZ(R.string.__res_0x7f114802));
                        } else {
                            ((TextView) this.r.getValue()).setText(C23435090c.LIZ(R.string.__res_0x7f114803));
                        }
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews((ViewGroup) this.f10302t.getValue());
                        int i = 0;
                        while (i < listLJJLJ2.size()) {
                            RedPacketEmojiInfo redPacketEmojiInfo = listLJJLJ2.get(i);
                            if (redPacketEmojiInfo.getCoverUrl() == null) {
                                redPacketEmojiInfo = null;
                            }
                            RedPacketEmojiInfo redPacketEmojiInfo2 = redPacketEmojiInfo;
                            if (redPacketEmojiInfo2 != null) {
                                final ImEmojiImageView imEmojiImageView = new ImEmojiImageView(w2());
                                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
                                RedPacketUtils.LIZ.getClass();
                                layoutParams.width = RedPacketUtils.LJ(68.0f);
                                layoutParams.height = RedPacketUtils.LJ(68.0f);
                                if (((ViewGroup) this.f10302t.getValue()).getChildCount() > 0) {
                                    layoutParams.leftMargin = RedPacketUtils.LJ(32.0f);
                                }
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imEmojiImageView, new ACListenerS1S0400000_2(this, objectRef, objectRef2, redPacketEmojiInfo2, 18));
                                ((ViewGroup) this.f10302t.getValue()).addView(imEmojiImageView, layoutParams);
                                ((View) this.q.getValue()).setVisibility(0);
                                ((View) this.p.getValue()).setVisibility(0);
                                C555440Ljf c555440Ljf = new C555440Ljf(imEmojiImageView);
                                c555440Ljf.LIZ("cause_RedPacketSpringDetailHeaderViewHolder");
                                c555440Ljf.LIZ.LIZLLL = redPacketEmojiInfo2.getCoverUrl();
                                c555440Ljf.LIZ.setFrescoDisplayListener(new BaseControllerListener<ImageInfo>() { // from class: X.0XN8
                                    @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
                                    public final void onFailure(String str2, Throwable th) {
                                        imEmojiImageView.setVisibility(8);
                                    }
                                });
                                ImFrescoHelper.loadFresco(c555440Ljf.LIZ);
                            }
                            i++;
                            if (i >= 3) {
                                return;
                            }
                        }
                        return;
                    }
                }
                RedPacketEmojiInfo redPacketEmojiInfoLJJLIIJ = redPacketDetailResponse.LJJLIIJ();
                if (redPacketEmojiInfoLJJLIIJ != null && (coverUrl = redPacketEmojiInfoLJJLIIJ.getCoverUrl()) != null && coverUrl.length() != 0) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener((View) this.u.getValue(), new ACListenerS1S0400000_2(this, objectRef, objectRef2, redPacketEmojiInfoLJJLIIJ, 19));
                    ((View) this.u.getValue()).setVisibility(0);
                    ((View) this.p.getValue()).setVisibility(0);
                    C555440Ljf c555440Ljf2 = new C555440Ljf((ImageView) this.v.getValue());
                    c555440Ljf2.LIZ("cause_RedPacketSpringDetailHeaderViewHolder");
                    c555440Ljf2.LIZ.LIZLLL = redPacketEmojiInfoLJJLIIJ.getCoverUrl();
                    c555440Ljf2.LIZ.setFrescoDisplayListener(new BaseControllerListener<ImageInfo>() { // from class: X.1AY8
                        @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
                        public final void onFailure(String str2, Throwable th) {
                            ((View) this.LIZ.u.getValue()).setVisibility(8);
                            ((View) this.LIZ.p.getValue()).setVisibility(8);
                        }
                    });
                    ImFrescoHelper.loadFresco(c555440Ljf2.LIZ);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:35:0x014e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void r2(X.C2185271AXq r8) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 353
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.fund.redpacket.vh.RedPacketSpringDetailHeaderViewHolder.r2(X.1AXq):void");
    }

    @Override // X.AbstractC1829010xaS
    public final void i2(InterfaceC1829040xaV data, Integer num) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(data, "data");
        k2((C1AY4) data);
    }

    /* JADX WARN: Not initialized variable reg: 7, insn: 0x015b: INVOKE (r1v1 ?? I:java.lang.StringBuilder), (r7 I:java.lang.String) VIRTUAL call: java.lang.StringBuilder.append(java.lang.String):java.lang.StringBuilder A[MD:(java.lang.String):java.lang.StringBuilder (c)] (LINE:34013531), block:B:42:0x0147 */
    public final void L2(String str, String str2) {
        String strAppend;
        String secSender;
        int i;
        long sender;
        String orderNumber;
        ViewGroup viewGroup;
        RedPacketInfo redPacketInfo;
        try {
            C1440650nU4 c1440650nU4 = new C1440650nU4(str);
            Message message = G2().e.LIZLLL;
            if (message != null) {
                secSender = message.getSecSender();
            } else {
                secSender = null;
            }
            if (C568800MCl.LJIIIIZZ(secSender)) {
                i = 1;
            } else {
                i = 0;
            }
            c1440650nU4.LIZIZ("is_owner", i);
            Message message2 = G2().e.LIZLLL;
            long msgId = 0;
            if (message2 != null) {
                sender = message2.getSender();
            } else {
                sender = 0;
            }
            c1440650nU4.LIZJ("from_user_id", sender);
            Message message3 = G2().e.LIZLLL;
            if (message3 != null) {
                msgId = message3.getMsgId();
            }
            c1440650nU4.LIZJ("message_id", msgId);
            c1440650nU4.LIZLLL("conversation_id", G2().e.LIZ);
            C1AY4 c1ay4 = this.y;
            String str3 = "";
            if (c1ay4 == null || (redPacketInfo = c1ay4.LIZ) == null || (orderNumber = redPacketInfo.getOrderNumber()) == null) {
                orderNumber = "";
            }
            c1440650nU4.LIZLLL("order_no", orderNumber);
            String strLJ = c1440650nU4.LJ();
            AnnieXLynxModelBuilder annieXLynxModelBuilder = new AnnieXLynxModelBuilder("default_bid", MapsKt__MapsKt.emptyMap(), new LynxViewBuilderParams(false, ThreadStrategyForRendering.ALL_ON_UI, null, null, 0, 0, 1.0f, false, false, null, true, -1, -1, CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList(), MapsKt__MapsKt.emptyMap(), null, false, true, false, false, null, false, 1.0f), false);
            Uri uri = Uri.parse(strLJ);
            Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
            AnnieXLynxModel annieXLynxModelBuild = annieXLynxModelBuilder.build(uri, true, null, null, "annieXCard");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews((FrameLayout) this.w.getValue());
            this.x = AnnieXApiKt.createLynxView(AnnieX.INSTANCE, w2(), annieXLynxModelBuild);
            AnnieXLynxView annieXLynxView = this.x;
            if (annieXLynxView != null) {
                Pair[] pairArr = new Pair[1];
                if (str2 != null) {
                    str3 = str2;
                }
                pairArr[0] = TuplesKt.to("awepay_dynamic_data", str3);
                annieXLynxView.updateGlobalProps(MapsKt__MapsKt.mutableMapOf(pairArr));
                ViewParent parent = annieXLynxView.getParent();
                if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, annieXLynxView);
                }
                annieXLynxView.load(annieXLynxModelBuild, null, (C2323441FqN) this.f10300O.getValue());
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
                layoutParams.gravity = 17;
                ((FrameLayout) this.w.getValue()).setVisibility(0);
                ((FrameLayout) this.w.getValue()).addView(annieXLynxView, layoutParams);
                return;
            }
            C0MRZ.LIZIZ("RedPacketSpringDetailHeaderViewHolder", "fail createLynxView");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fun.red.vh.red10", "slycar", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("fail url: ");
            sb.append(strAppend);
            C0MRZ.LIZIZ("RedPacketSpringDetailHeaderViewHolder", StringBuilderCache.release(sb));
            C559630LqQ.LJI(e, false, false, 14);
        }
    }

    public final void m2(RedPacketPromotionInfo redPacketPromotionInfo, Drawable drawable) throws Resources.NotFoundException {
        String strSubstring;
        String strSubstring2;
        Drawable drawable2 = drawable;
        int[] highLightPos = redPacketPromotionInfo.getHighLightPos();
        String promotionDesc = redPacketPromotionInfo.getPromotionDesc();
        String buttonText = redPacketPromotionInfo.getButtonText();
        String buttonUrl = redPacketPromotionInfo.getButtonUrl();
        if (drawable2 == null) {
            drawable2 = w2().getResources().getDrawable(R.drawable.__res_0x7f082866);
        }
        int iDip2Px = (int) UIUtils.dip2Px(w2(), 14.5f);
        int iDip2Px2 = (int) UIUtils.dip2Px(w2(), 14.0f);
        drawable2.setBounds(0, 0, iDip2Px, iDip2Px2);
        Intrinsics.checkNotNull(drawable2);
        CenterImageSpan centerImageSpan = new CenterImageSpan(drawable2);
        centerImageSpan.a = iDip2Px;
        centerImageSpan.b = iDip2Px2;
        WeakReference<Drawable> weakReference = centerImageSpan.e;
        if (weakReference != null) {
            weakReference.clear();
        }
        int iDip2Px3 = (int) UIUtils.dip2Px(w2(), 2.0f);
        centerImageSpan.c = 0;
        centerImageSpan.d = iDip2Px3;
        WeakReference<Drawable> weakReference2 = centerImageSpan.e;
        if (weakReference2 != null) {
            weakReference2.clear();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(' ');
        sb.append(promotionDesc);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(StringBuilderCache.release(sb));
        String strSubstring3 = null;
        if (highLightPos != null) {
            if (promotionDesc != null) {
                strSubstring3 = promotionDesc.substring(0, highLightPos[0]);
                Intrinsics.checkNotNullExpressionValue(strSubstring3, "substring(...)");
                strSubstring = promotionDesc.substring(highLightPos[0] + 1, highLightPos[1]);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                strSubstring2 = promotionDesc.substring(highLightPos[1] + 1, promotionDesc.length());
                Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
            } else {
                strSubstring = null;
                strSubstring2 = null;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(' ');
            sb2.append(strSubstring3);
            sb2.append(strSubstring);
            sb2.append(strSubstring2);
            spannableStringBuilder = new SpannableStringBuilder(StringBuilderCache.release(sb2));
            spannableStringBuilder.setSpan(new ForegroundColorSpan(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FE2C55")), highLightPos[0] + 1, highLightPos[1], 17);
        }
        spannableStringBuilder.setSpan(centerImageSpan, 0, 1, 17);
        ((TextView) this.f10299J.getValue()).setText(spannableStringBuilder);
        ((TextView) this.f10299J.getValue()).setMovementMethod(LinkMovementMethod.getInstance());
        ((TextView) this.f10299J.getValue()).setHighlightColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#00000000"));
        if (buttonText != null && (!StringsKt__StringsKt.isBlank(buttonText))) {
            ((TextView) this.K.getValue()).setText(buttonText);
        }
        CJPayViewExtensionsKt.setDebouncingOnClickListener((View) this.K.getValue(), new ALambdaS170S1100000_46(buttonUrl, this, 15));
    }

    public final void J2(RedPacketEmojiInfo redPacketEmojiInfo, final String str, final IMMember iMMember) {
        String strReplace$default;
        int iIntValue;
        int iIntValue2;
        String queryParameter;
        final BaseEmoji baseEmoji = new BaseEmoji();
        try {
            queryParameter = Uri.parse(redPacketEmojiInfo.getUrl()).getQueryParameter("format");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fun.red.vh.red10", "senem", "java/lang/Exception", ProfileManager.VERSION);
        }
        if (queryParameter != null) {
            strReplace$default = StringsKt__StringsJVMKt.replace$default(queryParameter, ".", "", false, 4, (Object) null);
            if (strReplace$default == null) {
                strReplace$default = "";
            }
        } else {
            strReplace$default = "";
        }
        Emoji emoji = new Emoji();
        Integer intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(redPacketEmojiInfo.getWidth());
        if (intOrNull != null) {
            iIntValue = intOrNull.intValue();
        } else {
            iIntValue = 0;
        }
        emoji.setWidth(iIntValue);
        Integer intOrNull2 = StringsKt__StringNumberConversionsKt.toIntOrNull(redPacketEmojiInfo.getHeight());
        if (intOrNull2 != null) {
            iIntValue2 = intOrNull2.intValue();
        } else {
            iIntValue2 = 0;
        }
        emoji.setHeight(iIntValue2);
        emoji.setStickerType(1);
        UrlModel urlModel = new UrlModel();
        urlModel.setUrlList(CollectionsKt__CollectionsJVMKt.listOf(redPacketEmojiInfo.getUrl()));
        emoji.setStaticUrl(urlModel);
        emoji.setAnimateUrl(urlModel);
        if (strReplace$default.length() > 0) {
            emoji.setAnimateType(strReplace$default);
        }
        emoji.setId(C23435090c.LJI(redPacketEmojiInfo.getId()));
        baseEmoji.LIZLLL = emoji;
        new C2348771Gq8(w2(), new InterfaceC2348781Gq9() { // from class: X.0v8p
            @Override // X.InterfaceC2348781Gq9
            public final void sendMsg() {
                Integer numValueOf;
                String nickName;
                Emoji detailEmoji = baseEmoji.getDetailEmoji();
                if (detailEmoji == null) {
                    return;
                }
                Emoji detailEmoji2 = baseEmoji.getDetailEmoji();
                if (detailEmoji2 != null) {
                    numValueOf = Integer.valueOf(detailEmoji2.getStickerType());
                } else {
                    numValueOf = null;
                }
                EmojiContent emojiContentObtain = EmojiContent.obtain(detailEmoji);
                Intrinsics.checkNotNullExpressionValue(emojiContentObtain, "obtain(...)");
                if (((Boolean) ABRedPacketReplyEmojiShowTitle.LIZ.getValue()).booleanValue()) {
                    C1723450uqC.LIZ().LJII(this.a);
                    IMMember iMMember2 = iMMember;
                    String str2 = "";
                    if (iMMember2 == null || (nickName = iMMember2.getNickName()) == null) {
                        nickName = "";
                    }
                    if (nickName.length() > 0) {
                        str2 = String.format(C23435090c.LIZ(R.string.__res_0x7f1147ab), Arrays.copyOf(new Object[]{nickName}, 1));
                        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
                    }
                    emojiContentObtain.topDescSender = str2;
                    emojiContentObtain.topDescReceiver = str2;
                    emojiContentObtain.topDescUidMatch = C23435090c.LIZ(R.string.__res_0x7f1147ac);
                    emojiContentObtain.matchUid = str;
                    emojiContentObtain.topDescSenderV3 = C23435090c.LIZ(R.string.__res_0x7f1147ad);
                    emojiContentObtain.topDescReceiverV3 = C23435090c.LIZ(R.string.__res_0x7f1147ad);
                    emojiContentObtain.replaceNickUserId = str;
                    emojiContentObtain.topDescSceneType = EmojiTipsTitleScence.SPRING_TIPS.getType();
                    emojiContentObtain.setType(MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_DIR);
                }
                if (numValueOf != null) {
                    C1743650vMm c1743650vMmLIZIZ = C1743660vMn.LIZIZ(null);
                    c1743650vMmLIZIZ.LIZ.LIZIZ = this.G2().e.LIZ;
                    c1743650vMmLIZIZ.LJIIJ(emojiContentObtain);
                    c1743650vMmLIZIZ.LJII();
                }
            }
        }).sendMsg();
        RedPacketUtils redPacketUtils = RedPacketUtils.LIZ;
        RedPacketReceiveActivity redPacketReceiveActivityW2 = w2();
        String strLIZ = C23435090c.LIZ(R.string.__res_0x7f114801);
        redPacketUtils.getClass();
        RedPacketUtils.LJIILJJIL(redPacketReceiveActivityW2, strLIZ, 0);
        C1AYN.LJIJI("wallet_im_redpacket_detail_reply_expression_click", G2().pl1(null), MapsKt__MapsJVMKt.mapOf(TuplesKt.to("id", redPacketEmojiInfo.getId())));
    }

    @Override // X.AbstractC1829010xaS
    public final void h2(String str, boolean z, boolean z2, InterfaceC1032500crl interfaceC1032500crl) {
        this.a = str;
        this.E = z;
        this.G = z2;
        this.b = interfaceC1032500crl;
    }

    public final void s2(DuxTextView senderTv, String sendTipHead, String displayName, String sendTipTail, boolean z) {
        int iDip2Px;
        Intrinsics.checkNotNullParameter(senderTv, "senderTv");
        Intrinsics.checkNotNullParameter(sendTipHead, "sendTipHead");
        Intrinsics.checkNotNullParameter(displayName, "displayName");
        Intrinsics.checkNotNullParameter(sendTipTail, "sendTipTail");
        int screenWidth = UIUtils.getScreenWidth(w2()) - (((int) UIUtils.dip2Px(w2(), 24.0f)) * 2);
        float fMeasureText = senderTv.getPaint().measureText(sendTipHead);
        float fMeasureText2 = senderTv.getPaint().measureText(displayName);
        float fMeasureText3 = senderTv.getPaint().measureText(sendTipTail);
        if (z) {
            iDip2Px = (int) UIUtils.dip2Px(w2(), 22.0f);
        } else {
            iDip2Px = 0;
        }
        float f = screenWidth - fMeasureText;
        float f2 = iDip2Px;
        if (((f - fMeasureText2) - fMeasureText3) - f2 < 0.0f) {
            senderTv.setWidth((int) ((f - fMeasureText3) - f2));
            senderTv.setSingleLine(true);
            senderTv.setEllipsize(TextUtils.TruncateAt.END);
        }
        senderTv.setText(displayName);
    }
}
