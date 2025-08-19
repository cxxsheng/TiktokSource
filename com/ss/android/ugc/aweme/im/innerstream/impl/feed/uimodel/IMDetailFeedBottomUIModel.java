package com.ss.android.ugc.aweme.im.innerstream.impl.feed.uimodel;

import android.content.Context;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.ies.im.core.client.MessageOperatorImpl;
import com.bytedance.ies.im.core.core.GlobalMsgObserver;
import com.bytedance.im.core.model.Message;
import com.bytedance.mt.dataguard.cacheinvalidate.BusinessType;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.detail.extensions.IDetailFeedContext;
import com.ss.android.ugc.aweme.detail.extensions.ui.DetailFeedQPresenter;
import com.ss.android.ugc.aweme.detail.extensions.ui.DetailFeedQUIModule;
import com.ss.android.ugc.aweme.feed.model.AnchorInfo;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.quick.uimodule.DefaultFeedBottomModuleWrapper;
import com.ss.android.ugc.aweme.im.business.awemereplypage.view.ShowImCameraAnimHelper;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import com.ss.android.ugc.aweme.im.innerstream.impl.feed.DiggObserver;
import com.ss.android.ugc.aweme.im.innerstream.impl.feed.IMDetailFeedContextImpl;
import com.ss.android.ugc.aweme.im.innerstream.impl.feed.ImDetailFeedParam;
import com.ss.android.ugc.aweme.im.innerstream.impl.feed.component.LikeAwemeComponent;
import com.ss.android.ugc.aweme.im.innerstream.impl.feed.component.SmallEmojiReplyComponent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShootTogetherContent;
import com.ss.android.ugc.aweme.im.widget.SearchableEditText;
import com.ss.android.ugc.aweme.jingxuan.core.experiment.JxIMBottomAdaptExp;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.exview.ImImageView;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes6.dex */
public final class IMDetailFeedBottomUIModel extends DetailFeedQUIModule<ImDetailFeedParam> {
    public final Lazy d;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "IMDetailFeedBottomUIModel";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        final IMDetailFeedContextImpl iMDetailFeedContextImpl = new IMDetailFeedContextImpl(this.a);
        return new DetailFeedQPresenter<FeedParam>(iMDetailFeedContextImpl) { // from class: X.0Lq2
            public final IMDetailFeedContextImpl a;
            public final List<? extends AbstractC559270Lpq> b;

            @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
            public final void onUnBind() {
                super.onUnBind();
                IMDetailFeedContextImpl iMDetailFeedContextImpl2 = this.a;
                iMDetailFeedContextImpl2.getClass();
                C1056660dUj.LIZJ(BusinessType.FEED_VIDEO, iMDetailFeedContextImpl2);
                MessageOperatorImpl messageOperatorImplLIZ = C1745320vPT.LIZ();
                DiggObserver observer = (DiggObserver) iMDetailFeedContextImpl2.n.getValue();
                messageOperatorImplLIZ.getClass();
                Intrinsics.checkNotNullParameter(observer, "observer");
                GlobalMsgObserver.a.removeObserver(observer);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(iMDetailFeedContextImpl);
                Intrinsics.checkNotNullParameter(iMDetailFeedContextImpl, "imContext");
                this.a = iMDetailFeedContextImpl;
                this.b = CollectionsKt__CollectionsKt.listOf((Object[]) new AbstractC559270Lpq[]{new AbstractC559270Lpq(iMDetailFeedContextImpl) { // from class: X.0Lpp
                    public final IMDetailFeedContextImpl LIZIZ;
                    public View LIZJ;

                    {
                        Intrinsics.checkNotNullParameter(iMDetailFeedContextImpl, "imContext");
                        this.LIZIZ = iMDetailFeedContextImpl;
                    }

                    @Override // X.AbstractC559270Lpq
                    public final void LIZ(List<InterfaceC559400Lq3> validComponents) {
                        Intrinsics.checkNotNullParameter(validComponents, "validComponents");
                        View view = this.LIZJ;
                        if (view != null) {
                            validComponents.add(new C559440Lq7(view, this.LIZIZ));
                        }
                    }

                    @Override // X.AbstractC559270Lpq
                    public final boolean LIZJ(Message message, Aweme aweme) {
                        BaseContent baseContentLIZ = C576640Mcl.LIZ(message);
                        if (baseContentLIZ instanceof ShootTogetherContent) {
                            return ((ShootTogetherContent) baseContentLIZ).shouldShowPublishInFeedDetail();
                        }
                        return false;
                    }

                    @Override // X.AbstractC559270Lpq
                    public final void LIZIZ(Message message, LinearLayout rootLayout) {
                        Intrinsics.checkNotNullParameter(rootLayout, "rootLayout");
                        View viewInflate = LayoutInflater.from(this.LIZIZ.LJIIIZ()).inflate(R.layout.__res_0x7f0d176f, (ViewGroup) null);
                        rootLayout.addView(viewInflate, -1, -1);
                        this.LIZJ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._4h8_res_0x7f0ac5f3);
                    }
                }, new AbstractC559270Lpq(iMDetailFeedContextImpl) { // from class: X.0LqD
                    public final IMDetailFeedContextImpl LIZIZ;
                    public SearchableEditText LIZJ;
                    public View LIZLLL;

                    {
                        Intrinsics.checkNotNullParameter(iMDetailFeedContextImpl, "imContext");
                        this.LIZIZ = iMDetailFeedContextImpl;
                    }

                    @Override // X.AbstractC559270Lpq
                    public final void LIZ(List<InterfaceC559400Lq3> validComponents) {
                        Intrinsics.checkNotNullParameter(validComponents, "validComponents");
                        SearchableEditText searchableEditText = this.LIZJ;
                        if (searchableEditText != null) {
                            ((ArrayList) validComponents).add(new C559560LqJ(searchableEditText, this.LIZIZ));
                        }
                        View view = this.LIZLLL;
                        if (view != null) {
                            ((ArrayList) validComponents).add(new C559520LqF(view, this.LIZIZ));
                        }
                    }

                    @Override // X.AbstractC559270Lpq
                    public final void LIZIZ(Message message, LinearLayout rootLayout) {
                        Intrinsics.checkNotNullParameter(rootLayout, "rootLayout");
                        rootLayout.addView(LayoutInflater.from(this.LIZIZ.LJIIIZ()).inflate(R.layout.__res_0x7f0d176e, (ViewGroup) null), -1, -1);
                        this.LIZJ = (SearchableEditText) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootLayout, R.id.msg_et);
                        this.LIZLLL = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootLayout, R.id.x7n);
                    }

                    @Override // X.AbstractC559270Lpq
                    public final boolean LIZJ(Message message, Aweme aweme) {
                        AnchorInfo anchorInfo;
                        int iIntValue;
                        String id;
                        Integer type;
                        Context context = this.LIZIZ.LJIIIZ();
                        Intrinsics.checkNotNullParameter(context, "context");
                        if (message != null && message.isSelf()) {
                            return false;
                        }
                        boolean zLIZ = C1748690vUu.LIZ(C1731290v2q.LIZ(context, message, C559510LqE.LIZ(aweme)));
                        Aweme awemeLIZ = C559510LqE.LIZ(aweme);
                        if (awemeLIZ != null) {
                            anchorInfo = awemeLIZ.getAnchorInfo();
                        } else {
                            anchorInfo = null;
                        }
                        Set<Integer> set = ShowImCameraAnimHelper.LJJIIZI;
                        if (anchorInfo != null && (type = anchorInfo.getType()) != null) {
                            iIntValue = type.intValue();
                        } else {
                            iIntValue = -1;
                        }
                        if (set.contains(Integer.valueOf(iIntValue)) || zLIZ) {
                            if (anchorInfo != null) {
                                id = anchorInfo.getId();
                            } else {
                                id = null;
                            }
                            if (!C1731300v2r.LIZ(message, id) && message != null && C0MZZ.LIZLLL(message, null, false)) {
                                return true;
                            }
                            return false;
                        }
                        return false;
                    }
                }, new AbstractC559270Lpq(iMDetailFeedContextImpl) { // from class: X.0Lpl
                    public final IMDetailFeedContextImpl LIZIZ;
                    public DuxImageView LIZJ;
                    public SearchableEditText LIZLLL;
                    public View LJ;
                    public ImImageView LJFF;

                    {
                        Intrinsics.checkNotNullParameter(iMDetailFeedContextImpl, "imContext");
                        this.LIZIZ = iMDetailFeedContextImpl;
                    }

                    @Override // X.AbstractC559270Lpq
                    public final void LIZ(List<InterfaceC559400Lq3> validComponents) {
                        Intrinsics.checkNotNullParameter(validComponents, "validComponents");
                        DuxImageView duxImageView = this.LIZJ;
                        if (duxImageView != null) {
                            ((ArrayList) validComponents).add(new C559250Lpo(duxImageView, this.LIZIZ));
                        }
                        SearchableEditText searchableEditText = this.LIZLLL;
                        if (searchableEditText != null) {
                            ((ArrayList) validComponents).add(new C559560LqJ(searchableEditText, this.LIZIZ));
                        }
                        View view = this.LJ;
                        if (view != null) {
                            ((ArrayList) validComponents).add(new C559140Lpd(view, this.LIZIZ));
                        }
                        ImImageView imImageView = this.LJFF;
                        if (imImageView != null) {
                            ((ArrayList) validComponents).add(new LikeAwemeComponent(imImageView, this.LIZIZ));
                        }
                    }

                    @Override // X.AbstractC559270Lpq
                    public final boolean LIZJ(Message message, Aweme aweme) {
                        if (C559290Lps.LIZIZ((FragmentActivity) this.LIZIZ.LJIIIZ(), message)) {
                            C1838840xqJ c1838840xqJ = C1838840xqJ.LIZIZ;
                            if (!c1838840xqJ.LIZ().LIZJ(message, this.LIZIZ.LJIIJ()) && !c1838840xqJ.LIZ().LJIIIZ(message, this.LIZIZ.LJIIJ())) {
                                return true;
                            }
                            return false;
                        }
                        return false;
                    }

                    @Override // X.AbstractC559270Lpq
                    public final void LIZIZ(Message message, LinearLayout rootLayout) {
                        Intrinsics.checkNotNullParameter(rootLayout, "rootLayout");
                        if (message != null && ((message.getMsgType() == 111 || message.getMsgType() == 116) && !message.isSelf() && !CommonExtKt.LJIILIIL(message) && this.LIZIZ.LJIIIIZZ() != 3)) {
                            return;
                        }
                        rootLayout.addView(LayoutInflater.from(this.LIZIZ.LJIIIZ()).inflate(R.layout.__res_0x7f0d1770, (ViewGroup) null), -1, -1);
                        this.LIZJ = (DuxImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootLayout, R.id.c00);
                        this.LIZLLL = (SearchableEditText) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootLayout, R.id.msg_et);
                        this.LJ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootLayout, R.id.hma);
                        this.LJFF = (ImImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootLayout, R.id.or3);
                    }
                }, new AbstractC559270Lpq(iMDetailFeedContextImpl) { // from class: X.0Lpk
                    public final IMDetailFeedContextImpl LIZIZ;
                    public DuxImageView LIZJ;
                    public SearchableEditText LIZLLL;
                    public View LJ;
                    public ImImageView LJFF;

                    {
                        Intrinsics.checkNotNullParameter(iMDetailFeedContextImpl, "imContext");
                        this.LIZIZ = iMDetailFeedContextImpl;
                    }

                    @Override // X.AbstractC559270Lpq
                    public final void LIZ(List<InterfaceC559400Lq3> validComponents) {
                        Intrinsics.checkNotNullParameter(validComponents, "validComponents");
                        DuxImageView duxImageView = this.LIZJ;
                        if (duxImageView != null) {
                            ((ArrayList) validComponents).add(new C559250Lpo(duxImageView, this.LIZIZ));
                        }
                        SearchableEditText searchableEditText = this.LIZLLL;
                        if (searchableEditText != null) {
                            ((ArrayList) validComponents).add(new C559560LqJ(searchableEditText, this.LIZIZ));
                        }
                        View view = this.LJ;
                        if (view != null) {
                            ((ArrayList) validComponents).add(new C559140Lpd(view, this.LIZIZ));
                        }
                        ImImageView imImageView = this.LJFF;
                        if (imImageView != null) {
                            ((ArrayList) validComponents).add(new C559160Lpf(imImageView, this.LIZIZ));
                        }
                    }

                    @Override // X.AbstractC559270Lpq
                    public final boolean LIZJ(Message message, Aweme aweme) {
                        if (C559290Lps.LIZIZ((FragmentActivity) this.LIZIZ.LJIIIZ(), message) && C1838840xqJ.LIZIZ.LIZ().LIZJ(message, this.LIZIZ.LJIIJ())) {
                            return true;
                        }
                        return false;
                    }

                    @Override // X.AbstractC559270Lpq
                    public final void LIZIZ(Message message, LinearLayout rootLayout) {
                        Intrinsics.checkNotNullParameter(rootLayout, "rootLayout");
                        if (message != null && ((message.getMsgType() == 111 || message.getMsgType() == 116) && !message.isSelf() && !CommonExtKt.LJIILIIL(message) && this.LIZIZ.LJIIIIZZ() != 3)) {
                            return;
                        }
                        rootLayout.addView(LayoutInflater.from(this.LIZIZ.LJIIIZ()).inflate(R.layout.__res_0x7f0d176a, (ViewGroup) null), -1, -1);
                        this.LIZJ = (DuxImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootLayout, R.id.c00);
                        this.LIZLLL = (SearchableEditText) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootLayout, R.id.msg_et);
                        this.LJ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootLayout, R.id.hma);
                        this.LJFF = (ImImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootLayout, R.id.ude);
                    }
                }, new AbstractC559270Lpq(iMDetailFeedContextImpl) { // from class: X.0Lpj
                    public final IMDetailFeedContextImpl LIZIZ;
                    public ImImageView LIZJ;
                    public ImImageView LIZLLL;
                    public ImImageView LJ;
                    public ImImageView LJFF;

                    {
                        Intrinsics.checkNotNullParameter(iMDetailFeedContextImpl, "imContext");
                        this.LIZIZ = iMDetailFeedContextImpl;
                    }

                    @Override // X.AbstractC559270Lpq
                    public final void LIZ(List<InterfaceC559400Lq3> validComponents) {
                        Intrinsics.checkNotNullParameter(validComponents, "validComponents");
                        ImImageView imImageView = this.LIZJ;
                        if (imImageView != null) {
                            ((ArrayList) validComponents).add(new C559540LqH(imImageView, this.LIZIZ));
                        }
                        ImImageView imImageView2 = this.LIZLLL;
                        if (imImageView2 != null) {
                            ((ArrayList) validComponents).add(new C559150Lpe(imImageView2, this.LIZIZ));
                        }
                        ImImageView imImageView3 = this.LJ;
                        if (imImageView3 != null) {
                            ((ArrayList) validComponents).add(new C559190Lpi(imImageView3, this.LIZIZ));
                        }
                        if (C1838840xqJ.LIZIZ.LIZ().LJII(this.LIZIZ.LJIIJ())) {
                            ImImageView imImageView4 = this.LJFF;
                            if (imImageView4 != null) {
                                imImageView4.setVisibility(0);
                            }
                            ImImageView imImageView5 = this.LJFF;
                            if (imImageView5 != null) {
                                ((ArrayList) validComponents).add(new C559160Lpf(imImageView5, this.LIZIZ));
                                return;
                            }
                            return;
                        }
                        ImImageView imImageView6 = this.LJFF;
                        if (imImageView6 == null) {
                            return;
                        }
                        imImageView6.setVisibility(8);
                    }

                    @Override // X.AbstractC559270Lpq
                    public final boolean LIZJ(Message message, Aweme aweme) {
                        if (C559290Lps.LIZIZ((FragmentActivity) this.LIZIZ.LJIIIZ(), message) && C1838840xqJ.LIZIZ.LIZ().LJIIIZ(message, this.LIZIZ.LJIIJ())) {
                            return true;
                        }
                        return false;
                    }

                    @Override // X.AbstractC559270Lpq
                    public final void LIZIZ(Message message, LinearLayout rootLayout) {
                        Intrinsics.checkNotNullParameter(rootLayout, "rootLayout");
                        if (message != null && ((message.getMsgType() == 111 || message.getMsgType() == 116) && !message.isSelf() && !CommonExtKt.LJIILIIL(message) && this.LIZIZ.LJIIIIZZ() != 3)) {
                            return;
                        }
                        rootLayout.addView(LayoutInflater.from(this.LIZIZ.LJIIIZ()).inflate(R.layout.__res_0x7f0d1768, (ViewGroup) null), -1, -1);
                        this.LIZJ = (ImImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootLayout, R.id.jo2);
                        this.LIZLLL = (ImImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootLayout, R.id.jo3);
                        this.LJ = (ImImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootLayout, R.id.jo0);
                        this.LJFF = (ImImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootLayout, R.id.jo1);
                    }
                }, new AbstractC559270Lpq(iMDetailFeedContextImpl) { // from class: X.0Lpn
                    public final IMDetailFeedContextImpl LIZIZ;
                    public DuxImageView LIZJ;
                    public SearchableEditText LIZLLL;
                    public ViewGroup LJ;

                    {
                        Intrinsics.checkNotNullParameter(iMDetailFeedContextImpl, "imContext");
                        this.LIZIZ = iMDetailFeedContextImpl;
                    }

                    @Override // X.AbstractC559270Lpq
                    public final void LIZ(List<InterfaceC559400Lq3> validComponents) {
                        Intrinsics.checkNotNullParameter(validComponents, "validComponents");
                        DuxImageView duxImageView = this.LIZJ;
                        if (duxImageView != null) {
                            ((ArrayList) validComponents).add(new C559250Lpo(duxImageView, this.LIZIZ));
                        }
                        SearchableEditText searchableEditText = this.LIZLLL;
                        if (searchableEditText != null) {
                            ((ArrayList) validComponents).add(new C559560LqJ(searchableEditText, this.LIZIZ));
                        }
                        ViewGroup viewGroup = this.LJ;
                        if (viewGroup != null) {
                            ((ArrayList) validComponents).add(new SmallEmojiReplyComponent(viewGroup, this.LIZIZ));
                        }
                    }

                    @Override // X.AbstractC559270Lpq
                    public final void LIZIZ(Message message, LinearLayout rootLayout) {
                        Intrinsics.checkNotNullParameter(rootLayout, "rootLayout");
                        rootLayout.addView(LayoutInflater.from(this.LIZIZ.LJIIIZ()).inflate(R.layout.__res_0x7f0d176d, (ViewGroup) null), -1, -1);
                        this.LIZJ = (DuxImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootLayout, R.id.c00);
                        this.LIZLLL = (SearchableEditText) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootLayout, R.id.rmb);
                        this.LJ = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootLayout, R.id.v1w);
                    }

                    @Override // X.AbstractC559270Lpq
                    public final boolean LIZJ(Message message, Aweme aweme) {
                        C1838840xqJ c1838840xqJ = C1838840xqJ.LIZIZ;
                        if (c1838840xqJ.LIZ().LJII(this.LIZIZ.LJIIJ())) {
                            if (!c1838840xqJ.LIZ().LIZJ(message, this.LIZIZ.LJIIJ()) && !c1838840xqJ.LIZ().LJIIIZ(message, this.LIZIZ.LJIIJ())) {
                                return true;
                            }
                            return false;
                        }
                        return true;
                    }
                }, new AbstractC559270Lpq(iMDetailFeedContextImpl) { // from class: X.0Lpm
                    public final IMDetailFeedContextImpl LIZIZ;
                    public DuxImageView LIZJ;
                    public SearchableEditText LIZLLL;
                    public ViewGroup LJ;
                    public ImImageView LJFF;

                    {
                        Intrinsics.checkNotNullParameter(iMDetailFeedContextImpl, "imContext");
                        this.LIZIZ = iMDetailFeedContextImpl;
                    }

                    @Override // X.AbstractC559270Lpq
                    public final void LIZ(List<InterfaceC559400Lq3> validComponents) {
                        Intrinsics.checkNotNullParameter(validComponents, "validComponents");
                        DuxImageView duxImageView = this.LIZJ;
                        if (duxImageView != null) {
                            ((ArrayList) validComponents).add(new C559250Lpo(duxImageView, this.LIZIZ));
                        }
                        SearchableEditText searchableEditText = this.LIZLLL;
                        if (searchableEditText != null) {
                            ((ArrayList) validComponents).add(new C559560LqJ(searchableEditText, this.LIZIZ));
                        }
                        ViewGroup viewGroup = this.LJ;
                        if (viewGroup != null) {
                            ((ArrayList) validComponents).add(new SmallEmojiReplyComponent(viewGroup, this.LIZIZ));
                        }
                        ImImageView imImageView = this.LJFF;
                        if (imImageView != null) {
                            ((ArrayList) validComponents).add(new C559160Lpf(imImageView, this.LIZIZ));
                        }
                    }

                    @Override // X.AbstractC559270Lpq
                    public final boolean LIZJ(Message message, Aweme aweme) {
                        C1838840xqJ c1838840xqJ = C1838840xqJ.LIZIZ;
                        if (c1838840xqJ.LIZ().LJII(this.LIZIZ.LJIIJ())) {
                            if (c1838840xqJ.LIZ().LIZJ(message, this.LIZIZ.LJIIJ()) || c1838840xqJ.LIZ().LJIIIZ(message, this.LIZIZ.LJIIJ())) {
                                return true;
                            }
                            return false;
                        }
                        return false;
                    }

                    @Override // X.AbstractC559270Lpq
                    public final void LIZIZ(Message message, LinearLayout rootLayout) {
                        Intrinsics.checkNotNullParameter(rootLayout, "rootLayout");
                        rootLayout.addView(LayoutInflater.from(this.LIZIZ.LJIIIZ()).inflate(R.layout.__res_0x7f0d1769, (ViewGroup) null), -1, -1);
                        this.LIZJ = (DuxImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootLayout, R.id.c00);
                        this.LIZLLL = (SearchableEditText) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootLayout, R.id.rmb);
                        this.LJ = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootLayout, R.id.v1w);
                        this.LJFF = (ImImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootLayout, R.id.ude);
                    }
                }});
            }

            /* JADX WARN: Removed duplicated region for block: B:13:0x003e  */
            /* JADX WARN: Removed duplicated region for block: B:55:0x0149  */
            @Override // com.ss.android.ugc.aweme.detail.extensions.ui.DetailFeedQPresenter, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void onBind(com.ss.android.ugc.aweme.kiwi.model.QModel r10) {
                /*
                    Method dump skipped, instructions count: 413
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C559390Lq2.onBind(com.ss.android.ugc.aweme.kiwi.model.QModel):void");
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final List<QUIModule> subModules() {
        if (JxIMBottomAdaptExp.LIZ() && ((Boolean) this.d.getValue()).booleanValue()) {
            return CollectionsKt__CollectionsJVMKt.listOf(DefaultFeedBottomModuleWrapper.LJIIIIZZ().LJFF());
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final void onViewCreated(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view);
        if (JxIMBottomAdaptExp.LIZ() && GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.right_layout) != null) {
            if (((Boolean) this.d.getValue()).booleanValue()) {
                view.setPadding(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0, 0, 0);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.right_layout).setVisibility(0);
            } else {
                view.setPadding(0, 0, 0, 0);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.right_layout).setVisibility(8);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IMDetailFeedBottomUIModel(int i, IDetailFeedContext<ImDetailFeedParam> detailFeedContext) {
        super(i, detailFeedContext);
        Intrinsics.checkNotNullParameter(detailFeedContext, "detailFeedContext");
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(this, 315));
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        if (JxIMBottomAdaptExp.LIZ()) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d176c, viewGroup, false);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d176b, viewGroup, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2;
    }
}
