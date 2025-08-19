package com.ss.android.ugc.aweme.im.sdk.group.viewholder;

import X.C0FQE;
import X.C397250Fb6;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.drawee.controller.BaseControllerListener;
import com.facebook.imagepipeline.image.ImageInfo;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.chat.group.model.IMMember;
import com.ss.android.ugc.aweme.im.sdk.common.FrescoLoadParams;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.tags.GroupMemberClubTagModel;
import com.ss.android.ugc.aweme.im.sdk.group.viewmodel.GroupMemberListViewModel;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.profile.model.User;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public /* synthetic */ class GroupMemberSelectViewHolder$tagMethodList$2$3 extends FunctionReferenceImpl implements Function1<IMMember, Boolean> {
    public GroupMemberSelectViewHolder$tagMethodList$2$3(Object obj) {
        super(1, obj, GroupMemberSelectViewHolder.class, "bindFansClubTag", "bindFansClubTag(Lcom/ss/android/ugc/aweme/im/sdk/chat/group/model/IMMember;)Z", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Boolean invoke(final IMMember iMMember) {
        Conversation conversation;
        GroupMemberSelectViewHolder groupMemberSelectViewHolder = (GroupMemberSelectViewHolder) this.receiver;
        groupMemberSelectViewHolder.getClass();
        GroupMemberListViewModel groupMemberListViewModel = groupMemberSelectViewHolder.r;
        String uid = null;
        if (groupMemberListViewModel != null) {
            conversation = groupMemberListViewModel.B;
        } else {
            conversation = null;
        }
        ConstraintLayout constraintLayout = groupMemberSelectViewHolder.C;
        boolean z = false;
        if (conversation != null && iMMember != null && constraintLayout != null) {
            GroupMemberClubTagModel clubInfo = iMMember.getClubInfo();
            if (ConversationExtKt.LLJJJJJIL(conversation)) {
                User userLIZIZ = C0FQE.LIZIZ();
                if (userLIZIZ != null) {
                    uid = userLIZIZ.getUid();
                }
                if (C397250Fb6.LJ(conversation, uid) && clubInfo != null && Intrinsics.areEqual(clubInfo.getEnable(), Boolean.TRUE)) {
                    FrescoLoadParams frescoLoadParams = new FrescoLoadParams((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(constraintLayout, R.id.dz6));
                    frescoLoadParams.LIZLLL = clubInfo.getIconUrl();
                    frescoLoadParams.setCallerId("cause_GroupMemberTagHelper2");
                    frescoLoadParams.setFrescoDisplayListener(new BaseControllerListener<ImageInfo>() { // from class: X.0urs
                        @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
                        public final void onFailure(String str, Throwable th) {
                            String iconUrl;
                            super.onFailure(str, th);
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("load clubIcon fail: icon is : ");
                            GroupMemberClubTagModel clubInfo2 = iMMember.getClubInfo();
                            String message = null;
                            if (clubInfo2 != null) {
                                iconUrl = clubInfo2.getIconUrl();
                            } else {
                                iconUrl = null;
                            }
                            sb.append(iconUrl);
                            sb.append("excep: ");
                            if (th != null) {
                                message = th.getMessage();
                            }
                            sb.append(message);
                            IMLog.LIZJ(StringBuilderCache.release(sb));
                        }
                    });
                    frescoLoadParams.LJ = R.drawable.im_icon_club_tag_default;
                    ImFrescoHelper.loadFresco(frescoLoadParams);
                    ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(constraintLayout, R.id.dz7)).setText(String.valueOf(clubInfo.getLevel()));
                    constraintLayout.setVisibility(0);
                    z = true;
                } else {
                    constraintLayout.setVisibility(8);
                }
            } else {
                constraintLayout.setVisibility(8);
            }
        }
        return Boolean.valueOf(z);
    }
}
