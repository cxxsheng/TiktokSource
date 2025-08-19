package com.ss.android.ugc.aweme.im.sdk.msgdetail.feed;

import X.C0FEA;
import X.C0FF8;
import X.C0KO3;
import X.C0MZI;
import X.C1707880uR5;
import X.C1723450uqC;
import X.C1726060uuP;
import X.C1728280uxz;
import X.C1754270vdu;
import X.C1776510wDm;
import X.C20456814uR;
import Y.ACListenerS16S0200000_2;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.drawee.drawable.ScalingUtils;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.facebook.drawee.generic.RoundingParams;
import com.facebook.drawee.view.SimpleDraweeView;
import com.facebook.imagepipeline.request.Postprocessor;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.AvatarImageView;
import com.ss.android.ugc.aweme.feed.adapter.VideoViewHolderProducerParams;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import com.ss.android.ugc.aweme.im.sdk.DefaultFlavorService;
import com.ss.android.ugc.aweme.im.sdk.abtest.ABIMExchangeLocationSetting;
import com.ss.android.ugc.aweme.im.sdk.abtest.ABIMReplyShootAnimSetting;
import com.ss.android.ugc.aweme.im.sdk.abtest.IMExcMediaShareExp;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImStoryChangeShowExperiment;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ExchangeMediaContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.StoryPictureContent;
import com.ss.android.ugc.aweme.im.sdk.chat.refactor.vh.story.changepicturre.GroupPFPHelper;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.sdk.widget.EllipsizeLayout;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS257S0300000_34;
import kotlin.jvm.internal.ALambdaS507S0200000_34;
import kotlin.jvm.internal.ALambdaS588S0200000_12;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes29.dex */
public final class IMChangeStoryImageFeedViewHolder extends IMStoryImageFeedViewHolder {
    public LinearLayout C;
    public DmtTextView D;
    public DmtTextView E;
    public LinearLayout F;
    public DmtTextView G;
    public AvatarImageView H;
    public Message H0;
    public DmtTextView I;

    /* renamed from: J, reason: collision with root package name */
    public LinearLayout f10777J;
    public boolean K;
    public boolean L;
    public final IMChangeStoryImageFeedViewHolder$groupPFPBatchInfoChangeListener$1 L0;
    public View M;
    public ViewStub N;

    /* renamed from: O, reason: collision with root package name */
    public View f10778O;
    public TextView P;
    public SimpleDraweeView Q;
    public LinearLayout R;
    public AvatarImageView S;
    public DuxTextView T;
    public DuxTextView U;
    public DuxTextView V;
    public DuxTextView W;

    /* renamed from: X, reason: collision with root package name */
    public EllipsizeLayout f10779X;

    /* renamed from: Y, reason: collision with root package name */
    public DuxTextView f10780Y;
    public DuxTextView Z;

    @Override // com.ss.android.ugc.aweme.im.sdk.msgdetail.feed.IMStoryImageFeedViewHolder, com.ss.android.ugc.aweme.im.sdk.msgdetail.feed.AbsIMStoryTypeViewHolder
    public final int LJI() {
        return R.layout.__res_0x7f0d17dd;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.msgdetail.feed.IMStoryImageFeedViewHolder, com.ss.android.ugc.aweme.im.sdk.msgdetail.feed.AbsIMStoryTypeViewHolder
    public final boolean LJIIZILJ() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.msgdetail.feed.IMStoryImageFeedViewHolder
    public final boolean LJIJJ() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.msgdetail.feed.AbsIMStoryTypeViewHolder
    public final void unBind() {
        GroupPFPHelper groupPFPHelper = GroupPFPHelper.a;
        GroupPFPHelper.LJIJI(this.L0);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.msgdetail.feed.IMStoryImageFeedViewHolder, com.ss.android.ugc.aweme.im.sdk.msgdetail.feed.AbsIMStoryTypeViewHolder
    public final boolean LIZIZ() {
        if (IMExcMediaShareExp.LIZ() && LJJIJIIJI()) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.msgdetail.feed.IMStoryImageFeedViewHolder, com.ss.android.ugc.aweme.im.sdk.msgdetail.feed.AbsIMStoryTypeViewHolder
    public final void onDestroy() {
        super.onDestroy();
        GroupPFPHelper groupPFPHelper = GroupPFPHelper.a;
        GroupPFPHelper.LJIJI(this.L0);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.msgdetail.feed.IMStoryImageFeedViewHolder
    public final boolean LJJIIJ() {
        StoryPictureContent storyPictureContent;
        if (ABIMExchangeLocationSetting.LIZ() && (this.L || this.K)) {
            BaseContent baseContent = this.e;
            if ((baseContent instanceof StoryPictureContent) && (storyPictureContent = (StoryPictureContent) baseContent) != null && storyPictureContent.isExchangeLocation()) {
                Context context = this.d;
                BaseContent baseContent2 = this.e;
                Intrinsics.checkNotNull(baseContent2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.sdk.chat.model.StoryPictureContent");
                C1728280uxz.LJFF(context, (StoryPictureContent) baseContent2);
                return true;
            }
        }
        return false;
    }

    public final boolean LJJIJIIJI() {
        StoryPictureContent storyPictureContent;
        if (!this.L && !this.K) {
            return false;
        }
        if (ABIMExchangeLocationSetting.LIZ()) {
            BaseContent baseContent = this.e;
            if (!(baseContent instanceof StoryPictureContent) || (storyPictureContent = (StoryPictureContent) baseContent) == null || storyPictureContent.isExchangeLocation()) {
                return false;
            }
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.msgdetail.feed.IMStoryImageFeedViewHolder, com.ss.android.ugc.aweme.im.sdk.msgdetail.feed.AbsIMStoryTypeViewHolder
    public final void LJIIIIZZ() {
        super.LJIIIIZZ();
        this.C = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.q, R.id.zot);
        DmtTextView dmtTextView = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.q, R.id._0lh_res_0x7f0aad35);
        String string = null;
        if (dmtTextView != null) {
            PlatformAbility platformAbility = PlatformAbility.LIZIZ;
            dmtTextView.setText(platformAbility.getBrand().getString(R.string.__res_0x7f113c40, platformAbility.getBrand().getDefaultMapForMoment()));
        } else {
            dmtTextView = null;
        }
        this.D = dmtTextView;
        this.E = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.q, R.id._0li_res_0x7f0aad36);
        this.F = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.q, R.id.kah);
        this.G = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.q, R.id.dat);
        this.I = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.q, R.id._0lf_res_0x7f0aad33);
        this.H = (AvatarImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.q, R.id.iv_avatar);
        this.f10777J = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.q, R.id.da0);
        this.M = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.q, R.id.tc__res_0x7f0a7f9c);
        this.N = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.q, R.id.pz2);
        DmtTextView dmtTextView2 = this.I;
        if (dmtTextView2 != null) {
            Context context = dmtTextView2.getContext();
            if (context != null) {
                string = context.getString(R.string.__res_0x7f113c5a);
            }
            dmtTextView2.setText(string);
        }
        this.R = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.q, R.id.j_9);
        this.S = (AvatarImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.q, R.id.j_6);
        this.T = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.q, R.id.j___res_0x7f0a45cf);
        this.U = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.q, R.id.j__);
        DefaultFlavorService.LIZIZ().LJJJ();
        this.V = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.q, R.id.j_7);
        this.W = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.q, R.id.j_8);
        this.f10779X = (EllipsizeLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.q, R.id.j___res_0x7f0a45d1);
        this.f10780Y = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.q, R.id.j___res_0x7f0a45d2);
        this.Z = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.q, R.id.j_a_res_0x7f0a45d3);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.msgdetail.feed.IMStoryImageFeedViewHolder
    public final Postprocessor LJIL(SimpleDraweeView pictureIv) {
        Intrinsics.checkNotNullParameter(pictureIv, "pictureIv");
        if (!this.L && !this.K) {
            return new C1776510wDm(Bitmap.Config.RGB_565);
        }
        return null;
    }

    public final void LJJIJ(Message message) {
        String string;
        View view = this.f10778O;
        if (view != null) {
            view.setVisibility(8);
        }
        Object contentObj = message.getContentObj();
        if (contentObj == null) {
            contentObj = C1754270vdu.LIZIZ().LJLIL(message, true);
        }
        String string2 = null;
        if (!(contentObj instanceof StoryPictureContent)) {
            contentObj = null;
        }
        StoryPictureContent storyPictureContent = (StoryPictureContent) contentObj;
        if (storyPictureContent == null || !storyPictureContent.isExchangeLocation()) {
            return;
        }
        LinearLayout linearLayout = this.f10777J;
        if (linearLayout != null) {
            linearLayout.setVisibility(8);
        }
        if (message.isSelf()) {
            LJJIJIL(message, storyPictureContent);
            return;
        }
        if (!this.K) {
            DmtTextView dmtTextView = this.I;
            if (dmtTextView != null) {
                Context context = dmtTextView.getContext();
                if (context != null) {
                    string = context.getString(R.string.__res_0x7f113c59);
                } else {
                    string = null;
                }
                dmtTextView.setText(string);
            }
            DmtTextView dmtTextView2 = this.G;
            if (dmtTextView2 != null) {
                Context context2 = dmtTextView2.getContext();
                if (context2 != null) {
                    string2 = context2.getString(R.string.__res_0x7f113c3e);
                }
                dmtTextView2.setText(string2);
            }
            View view2 = this.f10778O;
            if (view2 == null) {
                return;
            }
            view2.setVisibility(8);
            return;
        }
        LJJIJIL(message, storyPictureContent);
    }

    public final void LJJIJIIJIL(Message message) {
        String conversationId = message.getConversationId();
        long msgId = message.getMsgId();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("aweme://im/pic4pic?conversation_id=");
        sb.append(conversationId);
        sb.append("&msg_id=");
        sb.append(msgId);
        sb.append("&enter_from=");
        sb.append("chat");
        sb.append("&entrance=exchange_photo_detail&from_class=change_story_guest_button");
        String strRelease = StringBuilderCache.release(sb);
        if (ABIMExchangeLocationSetting.LIZ()) {
            strRelease = C1728280uxz.LIZ(this.e, strRelease);
        }
        if (ABIMReplyShootAnimSetting.LIZ() || C20456814uR.LIZIZ(message)) {
            strRelease = C1728280uxz.LIZJ(strRelease);
        }
        C1726060uuP.LIZJ(C1728280uxz.LIZIZ(strRelease, message), "top_window", "smart_router");
    }

    public final void LJJIIZI(Message message) {
        String strLIZ;
        LinearLayout linearLayout = this.F;
        if (linearLayout != null) {
            C1707880uR5.LIZLLL(linearLayout);
        }
        LinearLayout linearLayout2 = this.f10777J;
        if (linearLayout2 != null) {
            C1707880uR5.LIZLLL(linearLayout2);
        }
        LinearLayout linearLayout3 = this.C;
        if (linearLayout3 != null) {
            C1707880uR5.LIZLLL(linearLayout3);
        }
        Object contentObj = message.getContentObj();
        if (contentObj == null) {
            contentObj = C1754270vdu.LIZIZ().LJLIL(message, true);
        }
        if (!(contentObj instanceof StoryPictureContent)) {
            contentObj = null;
        }
        StoryPictureContent storyPictureContent = (StoryPictureContent) contentObj;
        if (message.isSelf()) {
            LinearLayout linearLayout4 = this.R;
            if (linearLayout4 != null) {
                C1707880uR5.LIZLLL(linearLayout4);
            }
            EllipsizeLayout ellipsizeLayout = this.f10779X;
            if (ellipsizeLayout != null) {
                C1707880uR5.LJFF(ellipsizeLayout);
            }
            DuxTextView duxTextView = this.f10780Y;
            if (duxTextView != null) {
                if (C1728280uxz.LJIIIIZZ(storyPictureContent)) {
                    strLIZ = C0FEA.LIZ(R.string.__res_0x7f11463e);
                } else {
                    strLIZ = C0FEA.LIZ(R.string.__res_0x7f11463d);
                }
                duxTextView.setText(strLIZ);
            }
            DuxTextView duxTextView2 = this.Z;
            if (duxTextView2 != null) {
                C1707880uR5.LIZLLL(duxTextView2);
                return;
            }
            return;
        }
        C0FF8 c0ff8 = new C0FF8();
        c0ff8.LIZ.LIZIZ = message.getSecSender();
        UserRequestParam userRequestParam = c0ff8.LIZ;
        userRequestParam.LJ = "changestoryiamge-bindUser";
        IMUserRepository.LJIILJJIL(userRequestParam, new ALambdaS257S0300000_34(message, this, storyPictureContent, 29));
        if (!this.K) {
            EllipsizeLayout ellipsizeLayout2 = this.f10779X;
            if (ellipsizeLayout2 != null) {
                C1707880uR5.LIZLLL(ellipsizeLayout2);
            }
            LinearLayout linearLayout5 = this.R;
            if (linearLayout5 != null) {
                C1707880uR5.LJFF(linearLayout5);
            }
            GroupPFPHelper groupPFPHelper = GroupPFPHelper.a;
            int iLJI = GroupPFPHelper.LJI(message);
            if (iLJI >= 2) {
                DuxTextView duxTextView3 = this.T;
                if (duxTextView3 != null) {
                    C1707880uR5.LJFF(duxTextView3);
                }
                DuxTextView duxTextView4 = this.T;
                if (duxTextView4 != null) {
                    duxTextView4.setText(C0FEA.LIZIZ(R.string.__res_0x7f114629, Integer.valueOf(iLJI)));
                }
            } else {
                DuxTextView duxTextView5 = this.T;
                if (duxTextView5 != null) {
                    C1707880uR5.LIZLLL(duxTextView5);
                }
            }
            if (storyPictureContent != null && storyPictureContent.isExchangeLocation()) {
                DuxTextView duxTextView6 = this.U;
                if (duxTextView6 == null) {
                    return;
                }
                duxTextView6.setText(C0FEA.LIZ(R.string.__res_0x7f113c38));
                return;
            }
            DuxTextView duxTextView7 = this.U;
            if (duxTextView7 == null) {
                return;
            }
            duxTextView7.setText(C0FEA.LIZ(R.string.__res_0x7f113c53));
            return;
        }
        EllipsizeLayout ellipsizeLayout3 = this.f10779X;
        if (ellipsizeLayout3 != null) {
            C1707880uR5.LJFF(ellipsizeLayout3);
        }
        LinearLayout linearLayout6 = this.R;
        if (linearLayout6 != null) {
            C1707880uR5.LIZLLL(linearLayout6);
        }
        DuxTextView duxTextView8 = this.T;
        if (duxTextView8 == null) {
            return;
        }
        C1707880uR5.LIZLLL(duxTextView8);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.msgdetail.feed.AbsIMStoryTypeViewHolder
    public final void LJ(float f, float f2) {
        if (LJJIJIIJI()) {
            super.LJ(f, f2);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v4, types: [com.ss.android.ugc.aweme.im.sdk.msgdetail.feed.IMChangeStoryImageFeedViewHolder$groupPFPBatchInfoChangeListener$1] */
    public IMChangeStoryImageFeedViewHolder(final View view, VideoViewHolderProducerParams params) throws Resources.NotFoundException {
        super(view, params);
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(params, "params");
        view.getContext().getResources().getDimensionPixelSize(R.dimen.__res_0x7f07064a);
        this.L0 = new C0KO3() { // from class: com.ss.android.ugc.aweme.im.sdk.msgdetail.feed.IMChangeStoryImageFeedViewHolder$groupPFPBatchInfoChangeListener$1
            @Override // X.C0KO3
            public final void LIZ(final long j) {
                IMModuleTag iMModuleTag = IMModuleTag.GROUP_PFP;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("notifyGroupPFPInfoChange 轮次信息更新 IMChangeStoryImageFeedViewHolder batchId = ");
                sb.append(j);
                IMLog2.LIZ(iMModuleTag, StringBuilderCache.release(sb), null);
                View view2 = view;
                final IMChangeStoryImageFeedViewHolder iMChangeStoryImageFeedViewHolder = this;
                TimonTransmit.android_view_View_post(view2, new Runnable() { // from class: com.ss.android.ugc.aweme.im.sdk.msgdetail.feed.IMChangeStoryImageFeedViewHolder$groupPFPBatchInfoChangeListener$1$onBatchInfoChange$1
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        Message message = iMChangeStoryImageFeedViewHolder.H0;
                        if (message != null) {
                            GroupPFPHelper groupPFPHelper = GroupPFPHelper.a;
                            if (GroupPFPHelper.LIZLLL(message) == j) {
                                GroupPFPHelper.LIZIZ(message, new ALambdaS588S0200000_12(message, iMChangeStoryImageFeedViewHolder, 13));
                            }
                        }
                    }
                });
            }
        };
    }

    public final void LJJIJIL(Message message, StoryPictureContent storyPictureContent) {
        View viewInflate;
        ViewStub viewStub = this.N;
        View view = null;
        if (viewStub != null && viewStub.getParent() != null) {
            ViewStub viewStub2 = this.N;
            if (viewStub2 != null && (viewInflate = viewStub2.inflate()) != null) {
                this.Q = (SimpleDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.a8z);
                this.P = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.xz9);
                view = viewInflate;
            }
            this.f10778O = view;
        }
        View view2 = this.f10778O;
        if (view2 != null) {
            view2.setVisibility(0);
        }
        C0FF8 c0ff8 = new C0FF8();
        c0ff8.LIZ.LIZ = String.valueOf(message.getSender());
        c0ff8.LIZ.LIZIZ = message.getSecSender();
        UserRequestParam userRequestParam = c0ff8.LIZ;
        userRequestParam.LJ = "showLocationContainer-bindUser";
        IMUserRepository.LJIILJJIL(userRequestParam, new ALambdaS507S0200000_34(message, this, 113));
        TextView textView = this.P;
        if (textView != null) {
            textView.setText(storyPictureContent.getPoiName());
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.msgdetail.feed.IMStoryImageFeedViewHolder, com.ss.android.ugc.aweme.im.sdk.msgdetail.feed.AbsIMStoryTypeViewHolder
    public final void LIZ(Message msg, BaseContent baseContent) {
        ExchangeMediaContent exchangeMediaContent;
        float f;
        ViewGroup.LayoutParams layoutParams;
        StoryPictureContent storyPictureContent;
        Message message;
        LinearLayout linearLayout;
        Intrinsics.checkNotNullParameter(msg, "msg");
        this.K = CommonExtKt.LJIILIIL(msg);
        this.L = msg.isSelf();
        this.H0 = msg;
        GroupPFPHelper groupPFPHelper = GroupPFPHelper.a;
        GroupPFPHelper.LJIILJJIL(this.L0);
        GroupPFPHelper.LJIJ(msg);
        super.LIZ(msg, baseContent);
        BaseContent baseContent2 = this.e;
        String string = null;
        if (baseContent2 instanceof ExchangeMediaContent) {
            exchangeMediaContent = (ExchangeMediaContent) baseContent2;
        } else {
            exchangeMediaContent = null;
        }
        int i = C0MZI.LIZ;
        Pair pairLIZIZ = C0MZI.LIZIZ(exchangeMediaContent);
        boolean zLIZLLL = C0MZI.LIZLLL(((Number) pairLIZIZ.getFirst()).intValue(), ((Number) pairLIZIZ.getSecond()).intValue(), C0MZI.LIZJ);
        if (zLIZLLL) {
            f = C0MZI.LIZLLL;
        } else {
            f = 0.0f;
        }
        RoundingParams roundingParamsFromCornersRadius = RoundingParams.fromCornersRadius(f);
        roundingParamsFromCornersRadius.setCornersRadius(f);
        roundingParamsFromCornersRadius.setRoundingMethod(RoundingParams.RoundingMethod.OVERLAY_COLOR);
        roundingParamsFromCornersRadius.setOverlayColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.d, R.color.__res_0x7f0603d9));
        GenericDraweeHierarchy hierarchy = LJIJJLI().getHierarchy();
        if (hierarchy != null) {
            hierarchy.setRoundingParams(roundingParamsFromCornersRadius);
        }
        if (zLIZLLL) {
            GenericDraweeHierarchy hierarchy2 = LJIJJLI().getHierarchy();
            if (hierarchy2 != null) {
                hierarchy2.setActualImageScaleType(ScalingUtils.ScaleType.CENTER_CROP);
            }
            C0MZI.LJFF(this.M, ((Number) pairLIZIZ.getFirst()).intValue(), ((Number) pairLIZIZ.getSecond()).intValue(), C0MZI.LIZIZ);
        } else {
            GenericDraweeHierarchy hierarchy3 = LJIJJLI().getHierarchy();
            if (hierarchy3 != null) {
                hierarchy3.setActualImageScaleType(ScalingUtils.ScaleType.CENTER_INSIDE);
            }
            View view = this.M;
            if (view != null && (layoutParams = view.getLayoutParams()) != null) {
                layoutParams.width = -1;
                layoutParams.height = -1;
                View view2 = this.M;
                if (view2 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view2, layoutParams);
                }
            }
        }
        LinearLayout linearLayout2 = this.f10777J;
        if (linearLayout2 != null) {
            linearLayout2.setVisibility(8);
        }
        if (C20456814uR.LIZIZ(msg)) {
            LJJIIZI(msg);
        } else {
            EllipsizeLayout ellipsizeLayout = this.f10779X;
            if (ellipsizeLayout != null) {
                C1707880uR5.LIZLLL(ellipsizeLayout);
            }
            LinearLayout linearLayout3 = this.R;
            if (linearLayout3 != null) {
                C1707880uR5.LIZLLL(linearLayout3);
            }
            if (msg.isSelf()) {
                LinearLayout linearLayout4 = this.F;
                if (linearLayout4 != null) {
                    linearLayout4.setVisibility(8);
                }
                boolean z = true;
                if (!this.K) {
                    Conversation conversationLJII = C1723450uqC.LIZ().LJII(msg.getConversationId());
                    if (conversationLJII == null || !conversationLJII.isGroupChat()) {
                        z = false;
                    }
                    DmtTextView dmtTextView = this.D;
                    if (dmtTextView != null) {
                        Context context = dmtTextView.getContext();
                        if (context != null) {
                            string = context.getString(C1728280uxz.LJ(this.e, z));
                        }
                        dmtTextView.setText(string);
                    }
                    DmtTextView dmtTextView2 = this.D;
                    if (dmtTextView2 != null) {
                        dmtTextView2.setVisibility(0);
                    }
                    DmtTextView dmtTextView3 = this.E;
                    if (dmtTextView3 != null) {
                        dmtTextView3.setVisibility(8);
                    }
                } else {
                    DmtTextView dmtTextView4 = this.D;
                    if (dmtTextView4 != null) {
                        dmtTextView4.setText(C1728280uxz.LIZLLL(this.e));
                    }
                    BaseContent baseContent3 = this.e;
                    if ((baseContent3 instanceof StoryPictureContent) && (storyPictureContent = (StoryPictureContent) baseContent3) != null && storyPictureContent.isExchangeLocation()) {
                        DmtTextView dmtTextView5 = this.E;
                        if (dmtTextView5 != null) {
                            Context context2 = dmtTextView5.getContext();
                            if (context2 != null) {
                                string = context2.getString(R.string.__res_0x7f113c37);
                            }
                            dmtTextView5.setText(string);
                        }
                    } else {
                        DmtTextView dmtTextView6 = this.E;
                        if (dmtTextView6 != null) {
                            Context context3 = dmtTextView6.getContext();
                            if (context3 != null) {
                                string = context3.getString(R.string.__res_0x7f113c36);
                            }
                            dmtTextView6.setText(string);
                        }
                    }
                    DmtTextView dmtTextView7 = this.D;
                    if (dmtTextView7 != null) {
                        dmtTextView7.setVisibility(0);
                    }
                    DmtTextView dmtTextView8 = this.E;
                    if (dmtTextView8 != null) {
                        dmtTextView8.setVisibility(0);
                    }
                    LinearLayout linearLayout5 = this.f10777J;
                    if (linearLayout5 != null) {
                        linearLayout5.setVisibility(0);
                    }
                }
            } else if (!this.K) {
                LinearLayout linearLayout6 = this.F;
                if (linearLayout6 != null) {
                    linearLayout6.setVisibility(0);
                }
                DmtTextView dmtTextView9 = this.E;
                if (dmtTextView9 != null) {
                    dmtTextView9.setVisibility(8);
                }
                DmtTextView dmtTextView10 = this.D;
                if (dmtTextView10 != null) {
                    dmtTextView10.setVisibility(8);
                }
                C0FF8 c0ff8 = new C0FF8();
                c0ff8.LIZ.LIZ = String.valueOf(msg.getSender());
                c0ff8.LIZ.LIZIZ = msg.getSecSender();
                UserRequestParam userRequestParam = c0ff8.LIZ;
                userRequestParam.LJ = "changestoryiamge-bindUser";
                IMUserRepository.LJIILJJIL(userRequestParam, new ALambdaS918S0100000_34(this, 850));
            } else {
                LinearLayout linearLayout7 = this.F;
                if (linearLayout7 != null) {
                    linearLayout7.setVisibility(8);
                }
                DmtTextView dmtTextView11 = this.D;
                if (dmtTextView11 != null) {
                    dmtTextView11.setText(C1728280uxz.LIZLLL(this.e));
                }
                DmtTextView dmtTextView12 = this.E;
                if (dmtTextView12 != null) {
                    Context context4 = dmtTextView12.getContext();
                    if (context4 != null) {
                        string = context4.getString(R.string.__res_0x7f113c35);
                    }
                    dmtTextView12.setText(string);
                }
                DmtTextView dmtTextView13 = this.D;
                if (dmtTextView13 != null) {
                    dmtTextView13.setVisibility(0);
                }
                DmtTextView dmtTextView14 = this.E;
                if (dmtTextView14 != null) {
                    dmtTextView14.setVisibility(0);
                }
                LinearLayout linearLayout8 = this.f10777J;
                if (linearLayout8 != null) {
                    linearLayout8.setVisibility(0);
                }
            }
        }
        DmtTextView dmtTextView15 = this.G;
        if (dmtTextView15 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextView15, new ACListenerS16S0200000_2(this, msg, 713));
        }
        DuxTextView duxTextView = this.U;
        if (duxTextView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView, new ACListenerS16S0200000_2(this, msg, 714));
        }
        LinearLayout linearLayout9 = this.f10777J;
        if (linearLayout9 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linearLayout9, new ACListenerS40S0100000_2(msg, 2825));
        }
        Lazy lazy = ImStoryChangeShowExperiment.LIZ;
        if (!ImStoryChangeShowExperiment.LIZ(msg.getConversationId(), 2) && (linearLayout = this.f10777J) != null) {
            linearLayout.setVisibility(8);
        }
        if (ABIMExchangeLocationSetting.LIZ()) {
            Object localCache = msg.getLocalCache(10005);
            if ((localCache instanceof Message) && (message = (Message) localCache) != null) {
                LJJIJ(message);
            } else {
                LJJIJ(msg);
            }
        }
    }
}
