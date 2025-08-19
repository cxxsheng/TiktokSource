package com.ss.android.ugc.aweme.fund.redpacket.vh;

import X.C0FF8;
import X.C0MRZ;
import X.C1AY4;
import X.C1AZK;
import X.C2184571AUy;
import X.C2185271AXq;
import X.C23435090c;
import X.C568800MCl;
import X.InterfaceC1032500crl;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS61S0100000_24;
import Y.ACListenerS82S0100000_46;
import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.lighten.core.listener.DummyImageLoadListener;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.fund.redpacket.RedPacketReceiveActivity;
import com.ss.android.ugc.aweme.fund.redpacket.model.RedPacketDetailResponse;
import com.ss.android.ugc.aweme.fund.redpacket.model.RedPacketEmojiInfo;
import com.ss.android.ugc.aweme.fund.redpacket.model.RedPacketInfo;
import com.ss.android.ugc.aweme.fund.redpacket.utils.RedPacketUtils;
import com.ss.android.ugc.aweme.fund.redpacket.viewmodel.RedPacketDetailViewModel;
import com.ss.android.ugc.aweme.fund.redpacket.widget.DetailPasswordSendLayout;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS170S1100000_46;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.ALambdaS930S0100000_46;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public class RedPacketDetailHeaderViewHolder extends RecyclerView.ViewHolder {
    public static final /* synthetic */ int B = 0;
    public final Function1<View, Unit> A;
    public final String a;
    public final InterfaceC1032500crl b;
    public final String c;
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
    public final Lazy f10296m;
    public final Lazy n;
    public final Lazy o;
    public final Lazy p;
    public final Lazy q;
    public final Lazy r;
    public final Lazy s;

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f10297t;
    public C1AY4 u;
    public final Lazy v;
    public boolean w;
    public final Lazy x;
    public final Lazy y;
    public boolean z;

    public final RedPacketReceiveActivity p2() {
        Context context = this.itemView.getContext();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type com.ss.android.ugc.aweme.fund.redpacket.RedPacketReceiveActivity");
        return (RedPacketReceiveActivity) context;
    }

    public final LottieAnimationView q2() {
        return (LottieAnimationView) this.k.getValue();
    }

    public final LinearLayout r2() {
        return (LinearLayout) this.f10297t.getValue();
    }

    public final LinearLayout s2() {
        return (LinearLayout) this.r.getValue();
    }

    public final RedPacketDetailViewModel t2() {
        return (RedPacketDetailViewModel) this.v.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void j2() {
        RedPacketInfo redPacketInfo;
        C1AY4 c1ay4 = this.u;
        if (c1ay4 != null && (redPacketInfo = c1ay4.LIZ) != null) {
            ((TextView) this.l.getValue()).setText(redPacketInfo.getTitle());
            if (redPacketInfo.getCurUserReceivedAmount() > 0) {
                TextView textView = (TextView) this.n.getValue();
                RedPacketUtils redPacketUtils = RedPacketUtils.LIZ;
                Long lValueOf = Long.valueOf(redPacketInfo.getCurUserReceivedAmount());
                redPacketUtils.getClass();
                textView.setText(RedPacketUtils.LIZJ(lValueOf));
                for (AppCompatTextView appCompatTextView : CollectionsKt__CollectionsKt.listOf((Object[]) new DmtTextView[]{this.o.getValue(), this.n.getValue()})) {
                    RedPacketUtils.LIZ.getClass();
                    appCompatTextView.setTypeface(RedPacketUtils.LIZIZ, 0);
                    appCompatTextView.getPaint().setFakeBoldText(true);
                }
                ((View) this.f10296m.getValue()).setVisibility(0);
                ((View) this.p.getValue()).setVisibility(0);
                TextView textView2 = (TextView) this.q.getValue();
                String curUserResultText = redPacketInfo.getCurUserResultText();
                if (curUserResultText == null || curUserResultText.length() <= 0 || curUserResultText == null) {
                    curUserResultText = C23435090c.LIZ(R.string.__res_0x7f11482b);
                }
                textView2.setText(curUserResultText);
            } else {
                ((View) this.f10296m.getValue()).setVisibility(8);
                ((View) this.p.getValue()).setVisibility(8);
            }
            if (this.z) {
                C2184571AUy.LIZLLL((View) this.d.getValue());
                return;
            }
            return;
        }
        C0MRZ.LIZIZ(this.c, "bindRedPacketInfo redPacketInfo null");
    }

    public final <T extends View> T o2(int i) {
        T t2 = (T) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, i);
        Intrinsics.checkNotNullExpressionValue(t2, "findViewById(...)");
        return t2;
    }

    public final void m2(String str) {
        C0FF8 c0ff8 = new C0FF8();
        c0ff8.LIZ.LIZIZ = str;
        c0ff8.LIZIZ(UserRequestParam.Scene.CACHE_DB);
        UserRequestParam userRequestParam = c0ff8.LIZ;
        userRequestParam.LJ = "RedPacketDetailHeaderViewHolder-enterPersonDetail";
        IMUserRepository.LJIILJJIL(userRequestParam, new ALambdaS170S1100000_46(this, str, 13));
    }

    public void u2(C1AY4 headerModel) {
        RedPacketEmojiInfo redPacketEmojiInfoLJJLIIJ;
        Intrinsics.checkNotNullParameter(headerModel, "headerModel");
        this.u = headerModel;
        ((View) this.x.getValue()).setVisibility(0);
        RedPacketDetailResponse value = t2().ql1().getValue();
        if (value != null && (redPacketEmojiInfoLJJLIIJ = value.LJJLIIJ()) != null) {
            i2(redPacketEmojiInfoLJJLIIJ);
        }
    }

    public void h2(C1AY4 headerModel) {
        RedPacketEmojiInfo redPacketEmojiInfoLJJLIIJ;
        Intrinsics.checkNotNullParameter(headerModel, "headerModel");
        if (Intrinsics.areEqual(this.u, headerModel)) {
            return;
        }
        this.u = headerModel;
        if (Intrinsics.areEqual(headerModel.LIZLLL, Boolean.TRUE)) {
            ((View) this.x.getValue()).setVisibility(8);
            ((DetailPasswordSendLayout) this.y.getValue()).LJII(headerModel.LIZLLL, headerModel.LIZ, new C1AZK() { // from class: X.1AY0
                @Override // X.C1AZK
                public final void LIZ() {
                    this.LIZ.b.LIZJ(false);
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // X.C1AZK
                public final void animationEnd() {
                    this.LIZ.b.LIZJ(true);
                    C2184571AUy.LIZIZ(this.LIZ.r2(), CollectionsKt__CollectionsKt.listOf((Object[]) new View[]{this.LIZ.f10296m.getValue(), this.LIZ.p.getValue(), this.LIZ.s2()}), true);
                }
            });
        } else {
            ((View) this.x.getValue()).setVisibility(0);
        }
        C2185271AXq c2185271AXq = headerModel.LIZIZ;
        if (c2185271AXq != null) {
            k2(c2185271AXq);
        }
        j2();
        RedPacketDetailResponse value = t2().ql1().getValue();
        if (value != null && (redPacketEmojiInfoLJJLIIJ = value.LJJLIIJ()) != null) {
            i2(redPacketEmojiInfoLJJLIIJ);
        }
    }

    public final void i2(RedPacketEmojiInfo redPacketEmojiInfo) {
        C2185271AXq c2185271AXq;
        C1AY4 c1ay4 = this.u;
        String strLIZJ = null;
        if (c1ay4 != null && (c2185271AXq = c1ay4.LIZIZ) != null) {
            strLIZJ = c2185271AXq.LIZJ();
        }
        if (C568800MCl.LJIIIIZZ(strLIZJ)) {
            s2().setVisibility(8);
            return;
        }
        if (t2().e.LIZ.length() == 0) {
            s2().setVisibility(8);
        } else if (redPacketEmojiInfo.getCoverUrl() != null) {
            UrlModel urlModel = new UrlModel();
            urlModel.setUrlList(CollectionsKt__CollectionsJVMKt.listOf(redPacketEmojiInfo.getCoverUrl()));
            ImFrescoHelper.LJJIIZI(p2(), urlModel, new DummyImageLoadListener() { // from class: X.1AXz
                @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                public final void onFailed(Throwable th) {
                    this.a.s2().setVisibility(8);
                }

                @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                public final void onCompleted(Bitmap bitmap) {
                    if (bitmap != null) {
                        this.a.s2().setVisibility(0);
                        ((ImageView) this.a.s.getValue()).setImageBitmap(bitmap);
                    } else {
                        this.a.s2().setVisibility(8);
                    }
                }
            }, -1, -1, "ImFrescoHelper.loadBitmapLighten");
        }
    }

    public void k2(C2185271AXq userInfo) {
        String strLIZJ;
        C2185271AXq c2185271AXq;
        Intrinsics.checkNotNullParameter(userInfo, "userInfo");
        ImFrescoHelper.LIZIZ((SimpleDraweeView) this.f.getValue(), userInfo.LIZ(), "RedPacketDetailHeaderViewHolder");
        if (userInfo.LIZLLL() == 0) {
            C1AY4 c1ay4 = this.u;
            if (c1ay4 != null && (c2185271AXq = c1ay4.LIZIZ) != null) {
                strLIZJ = c2185271AXq.LIZJ();
            } else {
                strLIZJ = null;
            }
            if (!C568800MCl.LJIIIIZZ(strLIZJ)) {
                q2().setVisibility(0);
                ((View) this.f.getValue()).setElevation(11.0f);
                q2().setElevation(12.0f);
                q2().setBackgroundResource(R.drawable.im_bg_red_packet_follow_user);
                return;
            }
        }
        q2().setVisibility(4);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RedPacketDetailHeaderViewHolder(View itemView, String str, InterfaceC1032500crl listener) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.a = str;
        this.b = listener;
        this.c = "NewRedPacketDetailHeaderViewHolder";
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 590));
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 594));
        Lazy lazy = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 587));
        this.f = lazy;
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 601));
        Lazy lazy2 = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 598));
        this.h = lazy2;
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 599));
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 600));
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 593));
        this.l = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 588));
        this.f10296m = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 584));
        this.n = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 585));
        this.o = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 586));
        Lazy lazy3 = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 603));
        this.p = lazy3;
        this.q = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 604));
        this.r = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 597));
        this.s = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 592));
        this.f10297t = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 596));
        this.v = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 602));
        this.w = true;
        this.x = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 589));
        this.y = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 595));
        ALambdaS930S0100000_46 aLambdaS930S0100000_46 = new ALambdaS930S0100000_46(this, 439);
        this.A = aLambdaS930S0100000_46;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener((View) lazy3.getValue(), new ACListenerS61S0100000_24(this, 86));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener((View) lazy.getValue(), new ACListenerS40S0100000_2(aLambdaS930S0100000_46, (Function1<? super View, Unit>) 2273));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener((View) lazy2.getValue(), new ACListenerS40S0100000_2(aLambdaS930S0100000_46, (Function1<? super View, Unit>) 2273));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(q2(), new ACListenerS82S0100000_46(this, 30));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(s2(), new ACListenerS82S0100000_46(this, 31));
    }

    public final void l2(DmtTextView senderTv, String sendTipHead, String displayName, String sendTipTail, boolean z) {
        int iDip2Px;
        Intrinsics.checkNotNullParameter(senderTv, "senderTv");
        Intrinsics.checkNotNullParameter(sendTipHead, "sendTipHead");
        Intrinsics.checkNotNullParameter(displayName, "displayName");
        Intrinsics.checkNotNullParameter(sendTipTail, "sendTipTail");
        int screenWidth = UIUtils.getScreenWidth(p2()) - (((int) UIUtils.dip2Px(p2(), 24.0f)) * 2);
        float fMeasureText = senderTv.getPaint().measureText(sendTipHead);
        float fMeasureText2 = senderTv.getPaint().measureText(displayName);
        float fMeasureText3 = senderTv.getPaint().measureText(sendTipTail);
        if (z) {
            iDip2Px = (int) UIUtils.dip2Px(p2(), 22.0f);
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
