package com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.comment;

import X.C0FF8;
import X.C0FQE;
import X.C0MIN;
import X.C0MK5;
import X.C0MYS;
import X.C1732790v5G;
import X.C1740710vI2;
import X.C1746200vQt;
import X.C1754620veT;
import X.C555440Ljf;
import X.C575070MaE;
import X.C577040MdP;
import X.C579200Mgt;
import X.C817760Vvn;
import X.InterfaceC1709500uTh;
import X.InterfaceC1747250vSa;
import Y.ACListenerS50S0100000_13;
import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.im.core.client.IMEnum;
import com.bytedance.im.core.model.Message;
import com.bytedance.lighten.core.CircleOptions;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.common.util.UriUtil;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.SplitDataEx;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.CommentContent;
import com.ss.android.ugc.aweme.im.sdk.common.FrescoLoadParams;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.sdk.widget.EnableEndEllipsizeTextView;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.utils.MessageCellStyleHelper;
import com.ss.android.ugc.aweme.im.utils.message.MessageViewHelper;
import com.ss.android.ugc.aweme.im.widget.ContentViewContainer;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS897S0100000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class CommentViewHolder extends BasicViewHolder<C0MK5> {
    public final int M4;
    public RemoteImageView N4;
    public EnableEndEllipsizeTextView O4;
    public C0MIN P4;
    public CircleOptions Q4;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final boolean v3() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final void F2() {
        super.F2();
        o4(Z2());
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final void s3() {
        super.s3();
        View itemView = this.y;
        if (itemView == null) {
            itemView = this.itemView;
            Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        }
        this.N4 = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.tc8);
        this.O4 = (EnableEndEllipsizeTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.vz6);
        CircleOptions.Builder builderNewBuilder = CircleOptions.newBuilder();
        builderNewBuilder.cornersRadius(C1740710vI2.LIZJ().getResources().getDimensionPixelOffset(R.dimen.__res_0x7f07063f));
        this.Q4 = builderNewBuilder.build();
        ContentViewContainer contentViewContainer = this.x;
        if (contentViewContainer != null) {
            contentViewContainer.LIZLLL(new ACListenerS50S0100000_13(this, 131));
        }
        this.V1.LJIIL(this.x);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommentViewHolder(View itemView) {
        int i;
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.M4 = 4;
        Context context = itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        if (this.P4 == null) {
            C0MYS c0mysLIZ = MessageCellStyleHelper.LIZ(this.g2);
            if (c0mysLIZ != null) {
                i = c0mysLIZ.LJIIJJI;
            } else {
                i = R.color.__res_0x7f0601c4;
            }
            this.P4 = new C0MIN(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, i));
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final void i4(Message msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        C0MYS c0mysLIZ = MessageCellStyleHelper.LIZ(this.u2);
        ContentViewContainer contentViewContainer = this.x;
        if (contentViewContainer != null) {
            contentViewContainer.LIZIZ(c0mysLIZ.LJIIJ);
        }
        EnableEndEllipsizeTextView enableEndEllipsizeTextView = this.O4;
        if (enableEndEllipsizeTextView != null) {
            enableEndEllipsizeTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(enableEndEllipsizeTextView.getContext(), c0mysLIZ.LJIIJJI));
        }
    }

    public final void o4(Message message) {
        if (!C1732790v5G.LJIIIIZZ(Z2())) {
            EnableEndEllipsizeTextView enableEndEllipsizeTextView = this.O4;
            if (enableEndEllipsizeTextView != null) {
                enableEndEllipsizeTextView.setText(C817760Vvn.LJFF(R.string.__res_0x7f11443f));
                return;
            }
            return;
        }
        if (this.u2) {
            long jLJ = C1754620veT.LJ(message.getConversationId());
            String strLJIJI = ConversationExtKt.LJIJI(message.getConversationId());
            C0FF8 c0ff8 = new C0FF8();
            String strValueOf = String.valueOf(jLJ);
            UserRequestParam userRequestParam = c0ff8.LIZ;
            userRequestParam.LIZ = strValueOf;
            userRequestParam.LIZIZ = strLJIJI;
            UserRequestParam userRequestParam2 = c0ff8.LIZ;
            userRequestParam2.LJ = "CommentViewHolder-bindUser";
            IMUserRepository.LJIILJJIL(userRequestParam2, new ALambdaS897S0100000_13(this, 379));
            return;
        }
        User userLIZIZ = C0FQE.LIZIZ();
        IMUser.Companion companion = IMUser.Companion;
        if (userLIZIZ == null) {
            userLIZIZ = new User();
        }
        p4(companion.fromUser(userLIZIZ));
    }

    public final void p4(IMUser iMUser) {
        if (iMUser == null) {
            iMUser = new IMUser();
        }
        String strLJII = C579200Mgt.LJII("message.content.comment_reply", iMUser, W2());
        if (strLJII == null) {
            strLJII = "";
        } else if (strLJII.length() > this.M4) {
            StringBuilder sb = StringBuilderCache.get();
            String strSubstring = strLJII.substring(0, this.M4);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            sb.append(strSubstring);
            sb.append("...");
            strLJII = StringBuilderCache.release(sb);
        }
        C0MIN c0min = this.P4;
        if (c0min != null) {
            c0min.b = iMUser.getUid();
        }
        Resources resources = C1740710vI2.LIZJ().getResources();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(resources.getString(R.string.__res_0x7f113b46));
        sb2.append(strLJII);
        String strRelease = StringBuilderCache.release(sb2);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(resources.getString(R.string.__res_0x7f1144c2, strRelease));
        BaseContent baseContent = this.C1;
        Intrinsics.checkNotNull(baseContent, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.sdk.chat.model.CommentContent");
        sb3.append(((CommentContent) baseContent).getComment());
        MessageViewHelper.LJIILLIIL(this.O4, StringBuilderCache.release(sb3), strRelease, this.P4, new InterfaceC1747250vSa() { // from class: X.0MIM
            @Override // X.InterfaceC1747250vSa
            public final void LIZIZ() {
                String str;
                if (!C1732790v5G.LJIIIIZZ(this.LIZ.Z2())) {
                    return;
                }
                if (this.LIZ.Z2().getConversationType() == IMEnum.ConversationType.GROUP_CHAT) {
                    str = "group";
                } else {
                    str = "private";
                }
                PlatformAbility platformAbility = PlatformAbility.LIZIZ;
                InterfaceC1754250vds legacy = platformAbility.getLegacy();
                Context context = this.LIZ.itemView.getContext();
                Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
                InterfaceC1754250vds legacy2 = platformAbility.getLegacy();
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("aweme://aweme/detail/");
                BaseContent baseContent2 = this.LIZ.C1;
                Intrinsics.checkNotNull(baseContent2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.sdk.chat.model.CommentContent");
                sb4.append(((CommentContent) baseContent2).getAwemeId());
                C0MIK c0mikLJJIJIIJIL = legacy2.LJJIJIIJIL(StringBuilderCache.release(sb4));
                c0mikLJJIJIIJIL.LIZ.LIZIZ("refer", "chat");
                c0mikLJJIJIIJIL.LIZ.LIZIZ("video_from", "from_chat");
                BaseContent baseContent3 = this.LIZ.C1;
                Intrinsics.checkNotNull(baseContent3, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.sdk.chat.model.CommentContent");
                c0mikLJJIJIIJIL.LIZ.LIZIZ("cid", ((CommentContent) baseContent3).getCommentId());
                c0mikLJJIJIIJIL.LIZ.LIZIZ("extra_key_im_chat_type", str);
                legacy.LJJIL((Activity) context, c0mikLJJIJIIJIL.LIZIZ());
            }

            @Override // X.InterfaceC1747250vSa
            public final void LIZ(View widget) {
                String str;
                Intrinsics.checkNotNullParameter(widget, "widget");
                C1748700vUv c1748700vUv = C1748700vUv.LIZ;
                C0MIN c0min2 = this.LIZ.P4;
                if (c0min2 != null) {
                    str = c0min2.b;
                } else {
                    str = null;
                }
                C1748700vUv.LJ(c1748700vUv, str);
            }

            @Override // X.InterfaceC1747250vSa
            public final void onLongClick(View widget) {
                Intrinsics.checkNotNullParameter(widget, "widget");
                ContentViewContainer contentViewContainer = this.LIZ.x;
                if (contentViewContainer != null) {
                    contentViewContainer.LIZ.performLongClick();
                }
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final InterfaceC1709500uTh P3(final Message message, final BaseContent baseContent) {
        Intrinsics.checkNotNullParameter(message, "message");
        final Context context = this.itemView.getContext();
        final boolean z = this.u2;
        return new C575070MaE(context, message, baseContent, z) { // from class: X.0MIO
            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJIIL() {
                return false;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(context, message, baseContent, z);
                Intrinsics.checkNotNull(context);
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final void A2(IMUser iMUser, Message msg, int i) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        super.A2(iMUser, msg, i);
        o4(msg);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final void r2(SplitDataEx item, int i, List payloads) {
        List<C1746200vQt> listLJIIJJI;
        C1746200vQt c1746200vQt;
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        super.r2(item, i, payloads);
        if (!C1732790v5G.LJIIIIZZ(Z2())) {
            ImFrescoHelper.LJJJJ(this.N4, this.Q4);
            RemoteImageView remoteImageView = this.N4;
            if (remoteImageView != null) {
                remoteImageView.setImageURI(UriUtil.getUriForResourceId(R.drawable.im_ic_rip_media_card));
                return;
            }
            return;
        }
        C577040MdP c577040MdP = (C577040MdP) this.v2;
        UrlModel coverUrl = null;
        if (c577040MdP != null && (listLJIIJJI = c577040MdP.LJIIJJI()) != null && (c1746200vQt = (C1746200vQt) CollectionsKt___CollectionsKt.firstOrNull((List) listLJIIJJI)) != null) {
            ImFrescoHelper.LJJJJ(this.N4, this.Q4);
            ImFrescoHelper.LJIIIZ(c1746200vQt, this.N4, null, null, null, false);
            return;
        }
        C555440Ljf c555440Ljf = new C555440Ljf(this.N4);
        CommentContent commentContent = (CommentContent) item.LIZIZ;
        if (commentContent != null) {
            coverUrl = commentContent.getCoverUrl();
        }
        c555440Ljf.LIZ.setUrlModel(coverUrl);
        c555440Ljf.LIZ("cause_CommentViewHolder");
        CircleOptions circleOptions = this.Q4;
        FrescoLoadParams frescoLoadParams = c555440Ljf.LIZ;
        frescoLoadParams.LJJ = circleOptions;
        ImFrescoHelper.LJJIJIIJI(frescoLoadParams);
    }
}
