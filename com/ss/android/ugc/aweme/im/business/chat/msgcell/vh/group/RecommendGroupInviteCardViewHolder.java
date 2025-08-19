package com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.group;

import X.C0FF8;
import X.C0MTR;
import X.C1729700v0H;
import X.C1866710yZG;
import X.C1GP6;
import X.C398540FdB;
import X.C825280WIx;
import X.C825290WIy;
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
import com.im.infra.utils.DuxUnitExtensionKt;
import com.im.infra.utils.IMExtKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.AvatarImageView;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.SplitDataEx;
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
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes29.dex */
public final class RecommendGroupInviteCardViewHolder extends BasicViewHolder<C0MTR> {
    public final Lazy M4;
    public final Lazy N4;
    public final Lazy O4;
    public final Lazy P4;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final void s3() {
        super.s3();
    }

    public final View o4() {
        return (View) this.N4.getValue();
    }

    public final RecommendGroupInviteViewModel p4() {
        return (RecommendGroupInviteViewModel) this.P4.getValue();
    }

    public final void q4() {
        List<String> listAl1;
        RecommendGroupInviteViewModel recommendGroupInviteViewModelP4 = p4();
        if (recommendGroupInviteViewModelP4 != null && (listAl1 = recommendGroupInviteViewModelP4.al1()) != null) {
            int size = listAl1.size();
            String strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(listAl1, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("select_cnt", String.valueOf(size));
            linkedHashMap.put("select_user_id", strJoinToString$default);
            C1866710yZG.LJFF("group_member_invitation_card_click", linkedHashMap);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final void B3() {
        C0MTR c0mtr;
        RecommendGroupInviteCardContent recommendGroupInviteCardContent;
        List<RecommendGroupInviteCardContent.MentionUser> recommendUsers;
        super.B3();
        RecommendGroupInviteViewModel recommendGroupInviteViewModelP4 = p4();
        if (recommendGroupInviteViewModelP4 != null && (c0mtr = recommendGroupInviteViewModelP4.c) != null && (recommendGroupInviteCardContent = (RecommendGroupInviteCardContent) c0mtr.LIZIZ) != null && (recommendUsers = recommendGroupInviteCardContent.getRecommendUsers()) != null) {
            int size = recommendUsers.size();
            String strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(recommendUsers, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, AFLambdaS392S0000000_34.get$arr$(189), 30, null);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("show_cnt", String.valueOf(size));
            linkedHashMap.put("show_user_id", strJoinToString$default);
            C1866710yZG.LJFF("group_member_invitation_card_show", linkedHashMap);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecommendGroupInviteCardViewHolder(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.M4 = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(itemView, 376));
        this.N4 = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(itemView, 534));
        this.O4 = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 535));
        this.P4 = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 536));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final void r2(SplitDataEx item, int i, List payloads) {
        RecommendGroupInviteCardContent recommendGroupInviteCardContent;
        List<RecommendGroupInviteCardContent.MentionUser> recommendUsers;
        RecommendGroupInviteCardContent.MentionUser mentionUser;
        String userId;
        boolean z;
        RecommendGroupInviteCardContent recommendGroupInviteCardContent2;
        List<RecommendGroupInviteCardContent.MentionUser> recommendUsers2;
        int size;
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        super.r2(item, i, payloads);
        RecommendGroupInviteViewModel recommendGroupInviteViewModelP4 = p4();
        if (recommendGroupInviteViewModelP4 != null) {
            C0MTR c0mtr = (C0MTR) this.v2;
            SessionInfo sessionInfo = this.n4;
            recommendGroupInviteViewModelP4.c = c0mtr;
            recommendGroupInviteViewModelP4.d = sessionInfo;
        }
        RecommendGroupInviteViewModel recommendGroupInviteViewModelP42 = p4();
        if (recommendGroupInviteViewModelP42 != null && recommendGroupInviteViewModelP42.Yk1()) {
            if (((ViewGroup) this.M4.getValue()).getChildCount() == 0 && (recommendGroupInviteCardContent2 = (RecommendGroupInviteCardContent) item.LIZIZ) != null && (recommendUsers2 = recommendGroupInviteCardContent2.getRecommendUsers()) != null) {
                Iterator<T> it = recommendUsers2.iterator();
                int i2 = 0;
                while (it.hasNext()) {
                    it.next();
                    int i3 = i2 + 1;
                    if (i2 < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    ViewGroup viewGroup = (ViewGroup) this.M4.getValue();
                    List list = (List) this.O4.getValue();
                    if (list != null) {
                        size = list.size();
                    } else {
                        size = 0;
                    }
                    LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams((int) DuxUnitExtensionKt.LJFF(64), (int) DuxUnitExtensionKt.LJFF(74));
                    int iCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(0, (5 - size) * 8);
                    if (i2 != 0) {
                        layoutParams.setMarginStart(iCoerceAtLeast);
                    }
                    View viewInflate = LayoutInflater.from(this.itemView.getContext()).inflate(R.layout.__res_0x7f0d1b9c, (ViewGroup) null);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewInflate, layoutParams);
                    Intrinsics.checkNotNull(viewInflate);
                    viewGroup.addView(viewInflate);
                    i2 = i3;
                }
            }
            ViewGroup viewGroup2 = (ViewGroup) this.M4.getValue();
            if (viewGroup2 != null) {
                Iterator<View> it2 = new C825290WIy(viewGroup2).iterator();
                int i4 = 0;
                while (true) {
                    C825280WIx c825280WIx = (C825280WIx) it2;
                    if (!c825280WIx.hasNext()) {
                        break;
                    }
                    Object next = c825280WIx.next();
                    int i5 = i4 + 1;
                    if (i4 < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    View view = (View) next;
                    T t2 = this.v2;
                    if (t2 != 0 && (recommendGroupInviteCardContent = (RecommendGroupInviteCardContent) t2.LIZIZ) != null && (recommendUsers = recommendGroupInviteCardContent.getRecommendUsers()) != null && (mentionUser = (RecommendGroupInviteCardContent.MentionUser) CollectionsKt___CollectionsKt.getOrNull(recommendUsers, i4)) != null && (userId = mentionUser.getUserId()) != null) {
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
                        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setClickable(false);
                        }
                        RecommendGroupInviteViewModel recommendGroupInviteViewModelP43 = p4();
                        if (recommendGroupInviteViewModelP43 != null && recommendGroupInviteViewModelP43.gl1(userId)) {
                            z = true;
                        } else {
                            z = false;
                        }
                        DuxCheckBox duxCheckBox = (DuxCheckBox) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.l8f);
                        if (duxCheckBox != null) {
                            duxCheckBox.setChecked(z);
                        }
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS0S1200000_2(this, view, userId, 20));
                        if (iMUserLJJ != null) {
                            ImFrescoHelper.LIZ(avatarImageView, iMUserLJJ.getDisplayAvatar(), "RecommendGroupInviteCardViewHolder");
                            dmtTextView.setText(C1729700v0H.LJIILL(iMUserLJJ, true, "contact.name", null));
                        } else {
                            String nickName = mentionUser.getNickName();
                            ImFrescoHelper.LIZIZ(avatarImageView, mentionUser.getAvatarLarge(), "RecommendGroupInviteCardViewHolder1");
                            dmtTextView.setText(nickName);
                            C0FF8 c0ff82 = new C0FF8();
                            c0ff82.LIZ.LIZIZ = mentionUser.getSecUid();
                            c0ff82.LIZ.LIZ = mentionUser.getUserId();
                            UserRequestParam userRequestParam3 = c0ff82.LIZ;
                            userRequestParam3.LJ = "RecommendMentionGroupInviteCardViewHolder-bindInvitee";
                            IMUserRepository.LJIILJJIL(userRequestParam3, new ALambdaS481S0200000_8(dmtTextView, avatarImageView, 57));
                        }
                    }
                    i4 = i5;
                }
            }
            RecommendGroupInviteViewModel recommendGroupInviteViewModelP44 = p4();
            if (recommendGroupInviteViewModelP44 != null) {
                Context context = this.itemView.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                LifecycleOwner lifecycleOwner = ContextExtKt.getLifecycleOwner(context);
                AObjectS142S0100000_2 aObjectS142S0100000_2 = new AObjectS142S0100000_2(this, 80);
                if (lifecycleOwner != null) {
                    recommendGroupInviteViewModelP44.Zk1().observe(lifecycleOwner, aObjectS142S0100000_2);
                    C1GP6.LIZ(new C398540FdB(recommendGroupInviteViewModelP44));
                    return;
                }
                return;
            }
            return;
        }
        IMExtKt.setHeight(this.itemView, 0);
    }
}
