package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.shareuser;

import X.C05I4;
import X.C0FF8;
import X.C0MFG;
import X.C0MFH;
import X.C0MN7;
import X.C0MYS;
import X.C0MZ8;
import X.C1740710vI2;
import X.C555440Ljf;
import X.C571310MMc;
import X.C571340MMf;
import X.C571770MNw;
import X.InterfaceC1702450uIK;
import X.InterfaceC1847830y4o;
import X.InterfaceC1849290y7A;
import X.InterfaceC581950MlK;
import Y.ACListenerS50S0100000_13;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.utils.MsgExtKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.drawee.drawable.ScalingUtils;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.facebook.drawee.generic.RoundingParams;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.im.abtest.ABIMExperienceOptPart1;
import com.ss.android.ugc.aweme.im.abtest.RealTimeUpdateSetting;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.AdapterController;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.business.chat.root.preload.realtimeupdate.RealTimeUpdateUtil;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareUserContent;
import com.ss.android.ugc.aweme.im.sdk.common.FrescoLoadParams;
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
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.ALambdaS897S0100000_13;
import kotlin.jvm.internal.ALambdaS950S0100000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class ShareUserCellUI extends AbsCellUI<ShareUserState> implements InterfaceC1702450uIK {
    public static final C0MN7 Companion = new C0MN7();
    public ShareUserContent content;
    public Message currentMessage;
    public DmtTextView descView;
    public RemoteImageView iconView;
    public RemoteImageView img1View;
    public RemoteImageView img2View;
    public RemoteImageView img3View;
    public boolean isSecret;
    public boolean isSelfMessage;
    public C571340MMf itemData;
    public TextView mContentFollowTv;
    public DmtTextView titleView;
    public final Lazy adapterController$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 378));
    public String uid = "";
    public final C0MZ8 alphaAnimTouchHandle = new C0MZ8();

    @JvmStatic
    public static final void clickContent(Message message, BaseContent baseContent, Bundle bundle) {
        Companion.getClass();
        C0MN7.LIZ(message, baseContent, bundle);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public int getContainerId() {
        return R.id.c_b_res_0x7f0a1945;
    }

    public final String getUid() {
        return this.uid;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI, X.InterfaceC1710620uVV
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void unBind() {
        super.unBind();
    }

    private final IMUser getMMine() {
        CellInteract cellInteractLIZ = getMHolderContext().LIZ();
        if (cellInteractLIZ != null) {
            return cellInteractLIZ.y;
        }
        return null;
    }

    public final AdapterController<Message> getAdapterController() {
        return (AdapterController) this.adapterController$delegate.getValue();
    }

    public final Message getCurrentMessage() {
        Message message = this.currentMessage;
        if (message != null) {
            return message;
        }
        Intrinsics.throwUninitializedPropertyAccessException("currentMessage");
        return null;
    }

    @Override // X.InterfaceC1702450uIK
    public C571770MNw provideBackgroundConfig() {
        return new C571770MNw(R.id.c_b_res_0x7f0a1945, false, false, 6);
    }

    public final SessionInfo getMSessionInfo() {
        CellInteract cellInteractLIZ = getMHolderContext().LIZ();
        if (cellInteractLIZ != null) {
            return cellInteractLIZ.LJJJJIZL(ShareUserCellLogic.class);
        }
        return null;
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
        InterfaceC581950MlK mHolderContext = getMHolderContext();
        C0MFG c0mfg = C0MFH.m1;
        ALambdaS950S0100000_13 aLambdaS950S0100000_13 = new ALambdaS950S0100000_13(this, 50);
        c0mfg.getClass();
        mHolderContext.LIZLLL(C0MFG.LIZ(aLambdaS950S0100000_13));
        TextView textView = this.mContentFollowTv;
        if (textView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ACListenerS50S0100000_13(this, 123));
        }
        getMHolderContext().LIZIZ(this.alphaAnimTouchHandle);
        this.alphaAnimTouchHandle.LJIIJ(this.mContentFollowTv);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI, X.InterfaceC1710620uVV
    public void onAttachedToWindow() {
        String str;
        String source;
        String str2;
        ShareUserContent shareUserContent;
        super.onAttachedToWindow();
        getCurrentMessage().getSender();
        C571340MMf c571340MMf = this.itemData;
        if (c571340MMf != null && (shareUserContent = (ShareUserContent) c571340MMf.LIZIZ) != null) {
            PlatformAbility platformAbility = PlatformAbility.LIZIZ;
            InterfaceC1849290y7A shopping = platformAbility.getShopping();
            String ecomShareTrackParams = shareUserContent.getEcomShareTrackParams();
            platformAbility.getShopping().LJJIFFI();
            int conversationType = getCurrentMessage().getConversationType();
            String conversationId = getCurrentMessage().getConversationId();
            Intrinsics.checkNotNullExpressionValue(conversationId, "getConversationId(...)");
            shopping.LJJIIZ(conversationType, ecomShareTrackParams, "personal_detail", conversationId);
        }
        ShareUserContent shareUserContent2 = this.content;
        if ((shareUserContent2 instanceof ShareUserContent) && shareUserContent2 != null) {
            if (getCurrentMessage().isSelf()) {
                str = "sender";
            } else {
                str = "receiver";
            }
            String source2 = shareUserContent2.getSource();
            if (source2 != null && source2.length() != 0) {
                source = shareUserContent2.getSource();
            } else {
                source = "others";
            }
            InterfaceC1847830y4o relation = PlatformAbility.LIZIZ.getRelation();
            ShareUserContent shareUserContent3 = this.content;
            if (shareUserContent3 != null && shareUserContent3.getType() == 2502) {
                str2 = "ai_role";
            } else {
                str2 = "page";
            }
            relation.LJIILL(str, source, MapsKt__MapsJVMKt.mapOf(TuplesKt.to(PushMessageHelper.MESSAGE_TYPE, str2)));
        }
    }

    public final void setCurrentMessage(Message message) {
        Intrinsics.checkNotNullParameter(message, "<set-?>");
        this.currentMessage = message;
    }

    public final void setUid(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.uid = str;
    }

    private final String getName(ShareUserContent shareUserContent) {
        String strLIZ = C571310MMc.LIZ(getCurrentMessage());
        if (strLIZ == null) {
            return shareUserContent.getName();
        }
        return strLIZ;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void onSetClickListener(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        super.onSetClickListener(parent);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void onViewCreated(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        super.onViewCreated(parent);
        View contentView = getMHolderContext().getContentView();
        if (contentView == null) {
            contentView = getItemView();
        }
        initViewRefs(contentView);
        setOnClickListener();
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
        }
    }

    private final void updateFollowState(ShareUserContent shareUserContent) {
        if (shareUserContent == null) {
            return;
        }
        if (MsgExtKt.LIZIZ(getCurrentMessage())) {
            TextView textView = this.mContentFollowTv;
            if (textView != null) {
                textView.setVisibility(8);
                return;
            }
            return;
        }
        C0FF8 c0ff8 = new C0FF8();
        c0ff8.LIZ.LIZ = shareUserContent.getUid();
        c0ff8.LIZ.LIZIZ = shareUserContent.getSecUid();
        c0ff8.LIZIZ(UserRequestParam.Scene.CACHE_DB);
        UserRequestParam userRequestParam = c0ff8.LIZ;
        userRequestParam.LJ = "ShareUserMultiReceiveViewHolder-bind";
        IMUserRepository.LJIILJJIL(userRequestParam, new ALambdaS897S0100000_13(this, 327));
    }

    private final void initViewRefs(View view) {
        GenericDraweeHierarchy hierarchy;
        GenericDraweeHierarchy hierarchy2;
        this.iconView = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.icon_iv);
        this.titleView = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.vz6);
        this.descView = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.fw7);
        this.img1View = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.li0);
        this.img2View = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.li1);
        this.img3View = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.li2);
        this.mContentFollowTv = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.jev);
        if (ABIMExperienceOptPart1.LJFF()) {
            RemoteImageView remoteImageView = this.img1View;
            if (remoteImageView != null && (hierarchy2 = remoteImageView.getHierarchy()) != null) {
                hierarchy2.setRoundingParams(RoundingParams.fromCornersRadii(0.0f, 0.0f, 0.0f, ABIMExperienceOptPart1.LJIIL()));
            }
            RemoteImageView remoteImageView2 = this.img3View;
            if (remoteImageView2 != null && (hierarchy = remoteImageView2.getHierarchy()) != null) {
                hierarchy.setRoundingParams(RoundingParams.fromCornersRadii(0.0f, 0.0f, ABIMExperienceOptPart1.LJIIL(), 0.0f));
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public View onCreateView(Context context, ViewGroup itemView) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d19bf, itemView, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    private final void tryUpdateUserInfo(ShareUserContent shareUserContent, IMUser iMUser) {
        String uniqueId;
        DmtTextView dmtTextView;
        DmtTextView dmtTextView2;
        if (!RealTimeUpdateSetting.LIZ() || shareUserContent == null) {
            return;
        }
        if (iMUser == null) {
            IMLog.i("tryUpdateUserInfo", "imUser == null");
            return;
        }
        if (getName(shareUserContent) != null && !Intrinsics.areEqual(getName(shareUserContent), iMUser.getNickName()) && (dmtTextView2 = this.titleView) != null) {
            dmtTextView2.setText(iMUser.getNickName());
        }
        C571310MMc.LIZIZ(getCurrentMessage(), shareUserContent, iMUser);
        if (iMUser.getAvatarThumb() == null) {
            C555440Ljf c555440Ljf = new C555440Ljf(this.iconView);
            c555440Ljf.LIZ("cause_ShareUserViewHolder6");
            FrescoLoadParams frescoLoadParams = c555440Ljf.LIZ;
            frescoLoadParams.LJ = R.drawable.__res_0x7f082893;
            ImFrescoHelper.loadFresco(frescoLoadParams);
        } else if (!RealTimeUpdateUtil.LJFF(shareUserContent.getAvatar(), iMUser.getAvatarThumb())) {
            RemoteImageView remoteImageView = this.iconView;
            UrlModel avatarThumb = iMUser.getAvatarThumb();
            if (avatarThumb == null) {
                avatarThumb = shareUserContent.getAvatar();
            }
            ImFrescoHelper.LIZ(remoteImageView, avatarThumb, "ShareUserViewHolder7");
        }
        if (TextUtils.isEmpty(iMUser.getUniqueId())) {
            uniqueId = iMUser.getShortId();
        } else {
            uniqueId = iMUser.getUniqueId();
        }
        if (uniqueId != null && !Intrinsics.areEqual(uniqueId, shareUserContent.getDesc()) && (dmtTextView = this.descView) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(C1740710vI2.LIZJ().getString(R.string.__res_0x7f113a77));
            sb.append(uniqueId);
            dmtTextView.setText(StringBuilderCache.release(sb));
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public /* bridge */ /* synthetic */ void onBindState(C05I4 c05i4, int i, List list) {
        onBindState((ShareUserState) c05i4, i, (List<? extends Object>) list);
    }

    private final void checkAwemeCoverAndUserValid(Message message, ShareUserContent shareUserContent, IMUser iMUser) {
        if (RealTimeUpdateSetting.LIZ() && shareUserContent != null) {
            List<String> awemeIdList = shareUserContent.getAwemeIdList();
            List<UrlModel> awemeCoverList = shareUserContent.getAwemeCoverList();
            if (awemeIdList != null && awemeIdList.size() == 3 && awemeCoverList != null && awemeCoverList.size() >= 3) {
                RemoteImageView remoteImageView = this.img1View;
                String str = awemeIdList.get(0);
                Intrinsics.checkNotNullExpressionValue(str, "get(...)");
                bindCoverView(remoteImageView, str, awemeCoverList.get(0), 0);
                RemoteImageView remoteImageView2 = this.img2View;
                String str2 = awemeIdList.get(1);
                Intrinsics.checkNotNullExpressionValue(str2, "get(...)");
                bindCoverView(remoteImageView2, str2, awemeCoverList.get(1), 1);
                RemoteImageView remoteImageView3 = this.img3View;
                String str3 = awemeIdList.get(2);
                Intrinsics.checkNotNullExpressionValue(str3, "get(...)");
                bindCoverView(remoteImageView3, str3, awemeCoverList.get(2), 2);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0159  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x015d  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x018c  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x01ae  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x01c5  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x01c7  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x01c9  */
    /* JADX WARN: Removed duplicated region for block: B:83:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onBindState(com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.shareuser.ShareUserState r15, int r16, java.util.List<? extends java.lang.Object> r17) {
        /*
            Method dump skipped, instructions count: 465
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.shareuser.ShareUserCellUI.onBindState(com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.shareuser.ShareUserState, int, java.util.List):void");
    }

    private final void bindCoverView(RemoteImageView remoteImageView, String str, UrlModel urlModel, int i) {
        if (remoteImageView == null) {
            return;
        }
        GenericDraweeHierarchy hierarchy = remoteImageView.getHierarchy();
        if (RealTimeUpdateUtil.LJ(getCurrentMessage(), str)) {
            C555440Ljf c555440Ljf = new C555440Ljf(remoteImageView);
            c555440Ljf.LIZ.setUrlModel(urlModel);
            c555440Ljf.LIZ("cause_ShareUserViewHolder5");
            ImFrescoHelper.loadFresco(c555440Ljf.LIZ);
            if (hierarchy != null) {
                hierarchy.setActualImageScaleType(ScalingUtils.ScaleType.CENTER_CROP);
                return;
            }
            return;
        }
        C555440Ljf c555440Ljf2 = new C555440Ljf(remoteImageView);
        c555440Ljf2.LIZ.LJ = R.drawable.im_ic_placeholder_attention;
        c555440Ljf2.LIZ("cause_ShareUserViewHolder4");
        ImFrescoHelper.loadFresco(c555440Ljf2.LIZ);
        if (hierarchy != null) {
            hierarchy.setActualImageScaleType(ScalingUtils.ScaleType.CENTER);
        }
        remoteImageView.setBackground(RealTimeUpdateUtil.LIZJ(i));
    }
}
