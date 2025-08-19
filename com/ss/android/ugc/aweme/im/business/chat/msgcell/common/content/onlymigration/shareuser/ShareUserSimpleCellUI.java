package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.shareuser;

import X.C05I4;
import X.C0FF8;
import X.C0MFH;
import X.C0MYS;
import X.C0MZ8;
import X.C2234501CQz;
import X.C555440Ljf;
import X.C571310MMc;
import X.C571770MNw;
import X.InterfaceC1702450uIK;
import X.InterfaceC1847830y4o;
import X.InterfaceC1849290y7A;
import Y.ACListenerS50S0100000_13;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.facebook.drawee.generic.RoundingParams;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.im.abtest.RealTimeUpdateSetting;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.AdapterController;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.shareuser.ShareUserSimpleCellUI;
import com.ss.android.ugc.aweme.im.business.chat.root.preload.realtimeupdate.RealTimeUpdateUtil;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareUserContent;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.utils.MessageCellStyleHelper;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.ALambdaS897S0100000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class ShareUserSimpleCellUI extends AbsCellUI<ShareUserSimpleState> implements InterfaceC1702450uIK {
    public ShareUserContent content;
    public Message currentMessage;
    public DmtTextView descView;
    public View divider;
    public DmtTextView followTv;
    public RemoteImageView iconView;
    public SessionInfo mSessionInfo;
    public DmtTextView tagView;
    public DmtTextView titleView;
    public final C0MZ8 alphaAnimTouchHandle = new C0MZ8();
    public String uid = "";
    public final Lazy adapterController$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 379));

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public int getContainerId() {
        return R.id.c_b_res_0x7f0a1945;
    }

    public final String getUid() {
        return this.uid;
    }

    public final AdapterController<Message> getAdapterController() {
        return (AdapterController) this.adapterController$delegate.getValue();
    }

    @Override // X.InterfaceC1702450uIK
    public C571770MNw provideBackgroundConfig() {
        return new C571770MNw(R.id.c_b_res_0x7f0a1945, false, false, 6);
    }

    public final String getToUserIdIfSingleChat() {
        Conversation conversationLJJIJLIJ;
        CellInteract cellInteractLIZ = getMHolderContext().LIZ();
        if (cellInteractLIZ != null && (conversationLJJIJLIJ = cellInteractLIZ.LJJIJLIJ()) != null) {
            long jLJJ = ConversationExtKt.LJJ(conversationLJJIJLIJ);
            if (jLJJ > 0) {
                return String.valueOf(jLJJ);
            }
            return "";
        }
        return "";
    }

    public final void setOnClickListener() {
        getMHolderContext().LIZLLL(new C0MFH() { // from class: X.0LrJ
            @Override // X.C0MFH
            public final void LJI(View view, SessionInfo sessionInfo) {
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
                ShareUserSimpleCellUI shareUserSimpleCellUI = this.a;
                Message message = shareUserSimpleCellUI.currentMessage;
                if (message != null) {
                    int i = C571300MMb.U4;
                    C0MN8.LIZ(message, shareUserSimpleCellUI.content, null);
                }
            }
        });
        DmtTextView dmtTextView = this.followTv;
        if (dmtTextView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextView, new ACListenerS50S0100000_13(this, 124));
        }
        getMHolderContext().LIZIZ(this.alphaAnimTouchHandle);
        this.alphaAnimTouchHandle.LJIIJ(this.followTv);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI, X.InterfaceC1710620uVV
    public void onAttachedToWindow() {
        Message message;
        String str;
        String source;
        String str2;
        super.onAttachedToWindow();
        ShareUserContent shareUserContent = this.content;
        if (shareUserContent != null && (message = this.currentMessage) != null) {
            PlatformAbility platformAbility = PlatformAbility.LIZIZ;
            InterfaceC1849290y7A shopping = platformAbility.getShopping();
            String ecomShareTrackParams = shareUserContent.getEcomShareTrackParams();
            platformAbility.getShopping().LJJIFFI();
            int conversationType = message.getConversationType();
            String conversationId = message.getConversationId();
            Intrinsics.checkNotNullExpressionValue(conversationId, "getConversationId(...)");
            shopping.LJJIIZ(conversationType, ecomShareTrackParams, "personal_detail", conversationId);
            if (message.isSelf()) {
                str = "sender";
            } else {
                str = "receiver";
            }
            String source2 = shareUserContent.getSource();
            if (source2 != null && source2.length() != 0) {
                source = shareUserContent.getSource();
            } else {
                source = "others";
            }
            InterfaceC1847830y4o relation = platformAbility.getRelation();
            if (shareUserContent.getType() == 2502) {
                str2 = "ai_role";
            } else {
                str2 = "page";
            }
            relation.LJIILL(str, source, MapsKt__MapsJVMKt.mapOf(TuplesKt.to(PushMessageHelper.MESSAGE_TYPE, str2)));
        }
    }

    public final void setUid(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.uid = str;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void onViewCreated(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        initViewRefs(parent);
        setOnClickListener();
    }

    private final String getName(ShareUserContent shareUserContent) {
        String strLIZ;
        Message message = this.currentMessage;
        if (message == null || (strLIZ = C571310MMc.LIZ(message)) == null) {
            if (shareUserContent != null) {
                return shareUserContent.getName();
            }
            return null;
        }
        return strLIZ;
    }

    private final void initViewRefs(View view) {
        this.iconView = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.icon_iv);
        this.titleView = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.vz6);
        this.descView = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.fw7);
        this.tagView = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.vj3);
        this.divider = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.c5w);
        this.followTv = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.jev);
    }

    private final void updateContentBg(Message message) {
        C0MYS c0mysLIZ = MessageCellStyleHelper.LIZ(message.isSelf());
        if (c0mysLIZ != null) {
            View contentView = getMHolderContext().getContentView();
            if (contentView != null) {
                contentView.setBackgroundResource(c0mysLIZ.LJIIJ);
            }
            DmtTextView dmtTextView = this.titleView;
            if (dmtTextView != null) {
                dmtTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(dmtTextView.getContext(), c0mysLIZ.LJIIJJI));
            }
            DmtTextView dmtTextView2 = this.descView;
            if (dmtTextView2 != null) {
                dmtTextView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(dmtTextView2.getContext(), c0mysLIZ.LJIIL));
            }
            DmtTextView dmtTextView3 = this.tagView;
            if (dmtTextView3 != null) {
                dmtTextView3.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(dmtTextView3.getContext(), c0mysLIZ.LJIILIIL));
            }
            View view = this.divider;
            if (view != null) {
                view.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(view.getContext(), c0mysLIZ.LJIILJJIL));
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public View onCreateView(Context context, ViewGroup itemView) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        View viewLIZIZ = C2234501CQz.LIZIZ(context, R.layout.__res_0x7f0d19c8, itemView, false, -1);
        Intrinsics.checkNotNullExpressionValue(viewLIZIZ, "getView(...)");
        return viewLIZIZ;
    }

    private final void tryUpdateUserInfo(ShareUserContent shareUserContent, IMUser iMUser) {
        DmtTextView dmtTextView;
        if (!RealTimeUpdateSetting.LIZ() || shareUserContent == null) {
            return;
        }
        if (iMUser == null) {
            IMLog.i("tryUpdateUserInfo2", "imUser == null");
            return;
        }
        if (getName(shareUserContent) != null && iMUser.getNickName() != null && !Intrinsics.areEqual(getName(shareUserContent), iMUser.getNickName()) && (dmtTextView = this.titleView) != null) {
            dmtTextView.setText(iMUser.getNickName());
        }
        Message message = this.currentMessage;
        if (message != null) {
            C571310MMc.LIZIZ(message, shareUserContent, iMUser);
        }
        if (iMUser.getAvatarThumb() == null && shareUserContent.getType() != 2502) {
            C555440Ljf c555440Ljf = new C555440Ljf(this.iconView);
            c555440Ljf.LIZ.LJ = R.drawable.__res_0x7f082893;
            c555440Ljf.LIZ("cause_ShareUserSimpleViewHolder2");
            ImFrescoHelper.loadFresco(c555440Ljf.LIZ);
            return;
        }
        if (RealTimeUpdateUtil.LJFF(shareUserContent.getAvatar(), iMUser.getAvatarThumb())) {
            return;
        }
        RemoteImageView remoteImageView = this.iconView;
        UrlModel avatarThumb = iMUser.getAvatarThumb();
        if (avatarThumb == null) {
            avatarThumb = shareUserContent.getAvatar();
        }
        ImFrescoHelper.LIZ(remoteImageView, avatarThumb, "ShareUserSimpleViewHolder3");
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public /* bridge */ /* synthetic */ void onBindState(C05I4 c05i4, int i, List list) {
        onBindState((ShareUserSimpleState) c05i4, i, (List<? extends Object>) list);
    }

    public void onBindState(ShareUserSimpleState state, int i, List<? extends Object> payloads) {
        Long lValueOf;
        RoundingParams roundingParams;
        UrlModel avatar;
        String uid;
        IMUser iMUser;
        String signature;
        ShareUserContent content;
        GenericDraweeHierarchy hierarchy;
        GenericDraweeHierarchy hierarchy2;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        this.currentMessage = state.getMessage();
        this.content = state.getContent();
        this.mSessionInfo = state.getSessionInfo();
        Message message = this.currentMessage;
        String signature2 = null;
        if (message != null) {
            lValueOf = Long.valueOf(message.getSender());
        } else {
            lValueOf = null;
        }
        this.uid = String.valueOf(lValueOf);
        DmtTextView dmtTextView = this.titleView;
        if (dmtTextView != null) {
            dmtTextView.setText(getName(state.getContent()));
        }
        DmtTextView dmtTextView2 = this.tagView;
        if (dmtTextView2 != null) {
            dmtTextView2.setText(R.string.__res_0x7f114ca6);
        }
        RemoteImageView remoteImageView = this.iconView;
        if (remoteImageView != null && (hierarchy2 = remoteImageView.getHierarchy()) != null) {
            roundingParams = hierarchy2.getRoundingParams();
        } else {
            roundingParams = null;
        }
        if (roundingParams != null) {
            roundingParams.setRoundAsCircle(true);
        }
        RemoteImageView remoteImageView2 = this.iconView;
        if (remoteImageView2 != null && (hierarchy = remoteImageView2.getHierarchy()) != null) {
            hierarchy.setRoundingParams(roundingParams);
        }
        C555440Ljf c555440Ljf = new C555440Ljf(this.iconView);
        ShareUserContent content2 = state.getContent();
        if (content2 != null) {
            avatar = content2.getAvatar();
        } else {
            avatar = null;
        }
        c555440Ljf.LIZ.setUrlModel(avatar);
        c555440Ljf.LIZ("cause_ShareUserSimpleViewHolder");
        ImFrescoHelper.loadFresco(c555440Ljf.LIZ);
        ShareUserContent content3 = state.getContent();
        Lazy lazy = RealTimeUpdateUtil.LIZ;
        ShareUserContent content4 = state.getContent();
        if (content4 != null) {
            uid = content4.getUid();
        } else {
            uid = null;
        }
        Object objLIZIZ = RealTimeUpdateUtil.LIZIZ(uid);
        if (objLIZIZ instanceof IMUser) {
            iMUser = (IMUser) objLIZIZ;
        } else {
            iMUser = null;
        }
        tryUpdateUserInfo(content3, iMUser);
        if (this.followTv == null || ((content = state.getContent()) != null && content.getType() == 2502)) {
            DmtTextView dmtTextView3 = this.followTv;
            if (dmtTextView3 != null) {
                dmtTextView3.setVisibility(8);
            }
        } else {
            ShareUserContent content5 = state.getContent();
            if (content5 != null) {
                C0FF8 c0ff8 = new C0FF8();
                c0ff8.LIZ.LIZ = content5.getUid();
                c0ff8.LIZ.LIZIZ = content5.getSecUid();
                c0ff8.LIZIZ(UserRequestParam.Scene.CACHE_DB);
                UserRequestParam userRequestParam = c0ff8.LIZ;
                userRequestParam.LJ = "ShareUserMultiReceiveViewHolder-bind2";
                IMUserRepository.LJIILJJIL(userRequestParam, new ALambdaS897S0100000_13(this, 329));
            }
        }
        ShareUserContent content6 = state.getContent();
        if (content6 != null && (signature = content6.getSignature()) != null && signature.length() != 0) {
            DmtTextView dmtTextView4 = this.descView;
            if (dmtTextView4 != null) {
                ShareUserContent content7 = state.getContent();
                if (content7 != null) {
                    signature2 = content7.getSignature();
                }
                dmtTextView4.setText(signature2);
            }
            DmtTextView dmtTextView5 = this.descView;
            if (dmtTextView5 != null) {
                dmtTextView5.setVisibility(0);
            }
        } else {
            DmtTextView dmtTextView6 = this.descView;
            if (dmtTextView6 != null) {
                dmtTextView6.setVisibility(8);
            }
        }
        Message message2 = state.getMessage();
        if (message2 != null) {
            updateContentBg(message2);
        }
    }
}
