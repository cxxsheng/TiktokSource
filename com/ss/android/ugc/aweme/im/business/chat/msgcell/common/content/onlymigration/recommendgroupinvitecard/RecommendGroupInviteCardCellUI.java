package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.recommendgroupinvitecard;

import X.C05I4;
import X.C0FF8;
import X.C0MTR;
import X.C1729700v0H;
import X.C1866710yZG;
import X.C1GP6;
import X.C398540FdB;
import X.C825260WIv;
import X.C825270WIw;
import Y.ACListenerS0S1200000_2;
import Y.AObjectS142S0100000_2;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.dux.tools.ContextExtKt;
import com.bytedance.dux.widget.DuxCheckBox;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.im.core.model.Message;
import com.im.infra.utils.DuxUnitExtensionKt;
import com.im.infra.utils.IMExtKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.AvatarImageView;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.business.group.viewmodel.RecommendGroupInviteViewModel;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.RecommendGroupInviteCardContent;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS392S0000000_34;
import kotlin.jvm.internal.ALambdaS481S0200000_8;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes29.dex */
public final class RecommendGroupInviteCardCellUI extends AbsCellUI<RecommendGroupInviteCardState> {
    public RecommendGroupInviteCardContent content;
    public Message currentMessage;
    public boolean isSelfMessage;
    public C0MTR itemData;
    public final String TAG = "MentionInviteCardViewHolder";
    public final Lazy userContainer$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 447));
    public final Lazy inviteBtn$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 445));
    public final Lazy recommendUsers$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 446));
    public final Lazy viewModel$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 448));

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public int getContainerId() {
        return R.id.hng;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI, X.InterfaceC1710620uVV
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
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

    private final List<RecommendGroupInviteCardContent.MentionUser> getRecommendUsers() {
        return (List) this.recommendUsers$delegate.getValue();
    }

    private final LinearLayout getUserContainer() {
        return (LinearLayout) this.userContainer$delegate.getValue();
    }

    public final Message getCurrentMessage() {
        Message message = this.currentMessage;
        if (message != null) {
            return message;
        }
        Intrinsics.throwUninitializedPropertyAccessException("currentMessage");
        return null;
    }

    public final View getInviteBtn() {
        return (View) this.inviteBtn$delegate.getValue();
    }

    public final RecommendGroupInviteViewModel getViewModel() {
        return (RecommendGroupInviteViewModel) this.viewModel$delegate.getValue();
    }

    public final void logClickInvite() {
        List<String> listAl1;
        RecommendGroupInviteViewModel viewModel = getViewModel();
        if (viewModel != null) {
            listAl1 = viewModel.al1();
        } else {
            listAl1 = null;
        }
        logRecommendGroupInviteClick(listAl1);
    }

    public final SessionInfo getMSessionInfo() {
        CellInteract cellInteractLIZ = getMHolderContext().LIZ();
        if (cellInteractLIZ != null) {
            return cellInteractLIZ.LJJJJIZL(RecommendGroupInviteCardCellLogic.class);
        }
        return null;
    }

    public final void setCurrentMessage(Message message) {
        Intrinsics.checkNotNullParameter(message, "<set-?>");
        this.currentMessage = message;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void onViewCreated(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        super.onViewCreated(parent);
    }

    private final void logRecommendGroupInviteCardShow(List<RecommendGroupInviteCardContent.MentionUser> list) {
        if (list == null) {
            return;
        }
        int size = list.size();
        String strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(list, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, AFLambdaS392S0000000_34.get$arr$(163), 30, null);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("show_cnt", String.valueOf(size));
        linkedHashMap.put("show_user_id", strJoinToString$default);
        C1866710yZG.LJFF("group_member_invitation_card_show", linkedHashMap);
    }

    private final void logRecommendGroupInviteClick(List<String> list) {
        if (list == null) {
            return;
        }
        int size = list.size();
        String strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(list, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("select_cnt", String.valueOf(size));
        linkedHashMap.put("select_user_id", strJoinToString$default);
        C1866710yZG.LJFF("group_member_invitation_card_click", linkedHashMap);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void logOnlyOnceWhenAttachToWindow(Message message) {
        List<RecommendGroupInviteCardContent.MentionUser> recommendUsers;
        C0MTR c0mtr;
        RecommendGroupInviteCardContent recommendGroupInviteCardContent;
        Intrinsics.checkNotNullParameter(message, "message");
        super.logOnlyOnceWhenAttachToWindow(message);
        RecommendGroupInviteViewModel viewModel = getViewModel();
        if (viewModel != null && (c0mtr = viewModel.c) != null && (recommendGroupInviteCardContent = (RecommendGroupInviteCardContent) c0mtr.LIZIZ) != null) {
            recommendUsers = recommendGroupInviteCardContent.getRecommendUsers();
        } else {
            recommendUsers = null;
        }
        logRecommendGroupInviteCardShow(recommendUsers);
    }

    private final View createItemView(int i) {
        int size;
        List<RecommendGroupInviteCardContent.MentionUser> recommendUsers = getRecommendUsers();
        if (recommendUsers != null) {
            size = recommendUsers.size();
        } else {
            size = 0;
        }
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams((int) DuxUnitExtensionKt.LJFF(64), (int) DuxUnitExtensionKt.LJFF(74));
        int iCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(0, (5 - size) * 8);
        if (i != 0) {
            layoutParams.setMarginStart(iCoerceAtLeast);
        }
        View viewInflate = LayoutInflater.from(getItemView().getContext()).inflate(R.layout.__res_0x7f0d1b9c, (ViewGroup) null);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewInflate, layoutParams);
        Intrinsics.checkNotNull(viewInflate);
        return viewInflate;
    }

    public final void setCheck(View view, boolean z) {
        DuxCheckBox duxCheckBox = (DuxCheckBox) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.l8f);
        if (duxCheckBox != null) {
            duxCheckBox.setChecked(z);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public View onCreateView(Context context, ViewGroup itemView) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d1a0a, itemView, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    private final void bindInvitee(RecommendGroupInviteCardContent.MentionUser mentionUser, View view) {
        String userId = mentionUser.getUserId();
        if (userId == null) {
            return;
        }
        C0FF8 c0ff8 = new C0FF8();
        c0ff8.LIZIZ(UserRequestParam.Scene.CACHE);
        UserRequestParam userRequestParam = c0ff8.LIZ;
        userRequestParam.LJ = "RecommendGroupInviteCardViewHolder-bindInvitee";
        userRequestParam.LIZ = userId;
        String secUid = mentionUser.getSecUid();
        UserRequestParam userRequestParam2 = c0ff8.LIZ;
        userRequestParam2.LIZIZ = secUid;
        IMUser iMUserLJJ = IMUserRepository.LJJ(userRequestParam2);
        AvatarImageView avatarImageView = (AvatarImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.l8e);
        DmtTextView dmtTextView = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.l8g);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.l8f);
        boolean z = false;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setClickable(false);
        }
        RecommendGroupInviteViewModel viewModel = getViewModel();
        if (viewModel != null && viewModel.gl1(userId)) {
            z = true;
        }
        setCheck(view, z);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS0S1200000_2(this, view, userId, 18));
        if (iMUserLJJ != null) {
            ImFrescoHelper.LIZ(avatarImageView, iMUserLJJ.getDisplayAvatar(), "RecommendGroupInviteCardViewHolder");
            dmtTextView.setText(C1729700v0H.LJIILL(iMUserLJJ, true, "contact.name", null));
            return;
        }
        String nickName = mentionUser.getNickName();
        ImFrescoHelper.LIZIZ(avatarImageView, mentionUser.getAvatarLarge(), "RecommendGroupInviteCardViewHolder1");
        dmtTextView.setText(nickName);
        C0FF8 c0ff82 = new C0FF8();
        c0ff82.LIZ.LIZIZ = mentionUser.getSecUid();
        c0ff82.LIZ.LIZ = mentionUser.getUserId();
        UserRequestParam userRequestParam3 = c0ff82.LIZ;
        userRequestParam3.LJ = "RecommendMentionGroupInviteCardViewHolder-bindInvitee";
        IMUserRepository.LJIILJJIL(userRequestParam3, new ALambdaS481S0200000_8(dmtTextView, avatarImageView, 56));
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public /* bridge */ /* synthetic */ void onBindState(C05I4 c05i4, int i, List list) {
        onBindState((RecommendGroupInviteCardState) c05i4, i, (List<? extends Object>) list);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onBindState(RecommendGroupInviteCardState state, int i, List<? extends Object> payloads) {
        Object obj;
        RecommendGroupInviteCardContent recommendGroupInviteCardContent;
        List<RecommendGroupInviteCardContent.MentionUser> recommendUsers;
        RecommendGroupInviteCardContent.MentionUser mentionUser;
        RecommendGroupInviteCardContent recommendGroupInviteCardContent2;
        List<RecommendGroupInviteCardContent.MentionUser> recommendUsers2;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        CellInteract cellInteractLIZ = getMHolderContext().LIZ();
        C0MTR c0mtr = null;
        if (cellInteractLIZ != null) {
            obj = cellInteractLIZ.b;
        } else {
            obj = null;
        }
        if (obj instanceof C0MTR) {
            c0mtr = (C0MTR) obj;
        }
        this.itemData = c0mtr;
        Message msg$im_chatroom_base_release = state.getMsg$im_chatroom_base_release();
        Intrinsics.checkNotNull(msg$im_chatroom_base_release);
        setCurrentMessage(msg$im_chatroom_base_release);
        this.content = state.getContent$im_chatroom_base_release();
        this.isSelfMessage = getCurrentMessage().isSelf();
        getMHolderContext().LIZ();
        RecommendGroupInviteViewModel viewModel = getViewModel();
        if (viewModel != null) {
            C0MTR c0mtr2 = this.itemData;
            SessionInfo mSessionInfo = getMSessionInfo();
            viewModel.c = c0mtr2;
            viewModel.d = mSessionInfo;
        }
        RecommendGroupInviteViewModel viewModel2 = getViewModel();
        int i2 = 0;
        if (viewModel2 != null && viewModel2.Yk1()) {
            if (getUserContainer().getChildCount() == 0 && (recommendGroupInviteCardContent2 = this.content) != null && (recommendUsers2 = recommendGroupInviteCardContent2.getRecommendUsers()) != null) {
                Iterator<T> it = recommendUsers2.iterator();
                int i3 = 0;
                while (it.hasNext()) {
                    it.next();
                    int i4 = i3 + 1;
                    if (i3 < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    getUserContainer().addView(createItemView(i3));
                    i3 = i4;
                }
            }
            LinearLayout userContainer = getUserContainer();
            if (userContainer != null) {
                Iterator<View> it2 = new C825270WIw(userContainer).iterator();
                while (true) {
                    C825260WIv c825260WIv = (C825260WIv) it2;
                    if (!c825260WIv.hasNext()) {
                        break;
                    }
                    Object next = c825260WIv.next();
                    int i5 = i2 + 1;
                    if (i2 < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    View view = (View) next;
                    C0MTR c0mtr3 = this.itemData;
                    if (c0mtr3 != null && (recommendGroupInviteCardContent = (RecommendGroupInviteCardContent) c0mtr3.LIZIZ) != null && (recommendUsers = recommendGroupInviteCardContent.getRecommendUsers()) != null && (mentionUser = (RecommendGroupInviteCardContent.MentionUser) CollectionsKt___CollectionsKt.getOrNull(recommendUsers, i2)) != null) {
                        bindInvitee(mentionUser, view);
                    }
                    i2 = i5;
                }
            }
            RecommendGroupInviteViewModel viewModel3 = getViewModel();
            if (viewModel3 != null) {
                Context context = getItemView().getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                LifecycleOwner lifecycleOwner = ContextExtKt.getLifecycleOwner(context);
                AObjectS142S0100000_2 aObjectS142S0100000_2 = new AObjectS142S0100000_2(this, 79);
                if (lifecycleOwner != null) {
                    viewModel3.Zk1().observe(lifecycleOwner, aObjectS142S0100000_2);
                    C1GP6.LIZ(new C398540FdB(viewModel3));
                    return;
                }
                return;
            }
            return;
        }
        IMExtKt.setHeight(getItemView(), 0);
    }
}
