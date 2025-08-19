package com.ss.android.ugc.aweme.interaction.mention.unreadmention;

import X.C03B7;
import X.C1053310dPK;
import X.C1060860dbV;
import X.C1060870dbW;
import X.C1073060dvB;
import X.C14F4;
import X.C1740940vIP;
import X.C784120Uid;
import X.InterfaceC1051180dLt;
import X.InterfaceC1051350dMA;
import com.bytedance.ies.ugc.aweme.track.chain.ITrackContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.param.CommentListScene;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.comment.statistics.CommentMobParameters;
import com.ss.android.ugc.aweme.comment.statistics.SupportedCmtTrackChainEvents;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.compliance_protection_business.teen_mode.service.TeenModeBusinessServiceImpl;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.RelationDynamicLabel;
import com.ss.android.ugc.aweme.feed.model.RelationLabelUser;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.tag.TagReverseType;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.tag.ab.TagReverseConfig;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.interaction.api.mention.unreadmention.IUnreadMentionService;
import com.ss.android.ugc.aweme.util.FeedCommentDialogParam;
import com.ss.ugc.aweme.FastReplyComment;
import com.ss.ugc.aweme.FastReplyData;
import com.ss.ugc.aweme.LabelCommentStruct;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS298S0300000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class UnreadMentionServiceImpl implements IUnreadMentionService {
    public static volatile UnreadMentionServiceImpl LIZ;

    public static UnreadMentionServiceImpl LJ() {
        if (LIZ == null) {
            synchronized (UnreadMentionServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new UnreadMentionServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.interaction.api.mention.unreadmention.IUnreadMentionService
    public final FastReplyComment LIZIZ(Aweme aweme) {
        FastReplyData fastReplyData;
        if (aweme == null || (fastReplyData = aweme.fastReplyData) == null) {
            return null;
        }
        return fastReplyData.comment;
    }

    @Override // com.ss.android.ugc.aweme.interaction.api.mention.unreadmention.IUnreadMentionService
    public final RelationLabelUser LIZLLL(Aweme aweme) {
        FastReplyData fastReplyData;
        if (aweme == null || (fastReplyData = aweme.fastReplyData) == null) {
            return null;
        }
        return fastReplyData.user;
    }

    @Override // com.ss.android.ugc.aweme.interaction.api.mention.unreadmention.IUnreadMentionService
    public final void LIZJ(final C1073060dvB param) {
        String aid;
        int iIntValue;
        boolean z;
        Intrinsics.checkNotNullParameter(param, "param");
        String str = param.LJ;
        Aweme aweme = param.LIZ;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        String str2 = param.LIZJ;
        Integer num = param.LIZLLL;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = -1;
        }
        final VideoCommentPageParam videoCommentPageParam = new VideoCommentPageParam(aid, str2, iIntValue, CommentListScene.MENTION_FEED);
        if (param.LJFF == 1) {
            z = true;
        } else {
            z = false;
        }
        videoCommentPageParam.setInsertCids(str, z, z);
        videoCommentPageParam.setHintCids(str);
        videoCommentPageParam.forceRefresh(true);
        videoCommentPageParam.setExternalAbility(new InterfaceC1051180dLt() { // from class: X.0dvA
            @Override // X.InterfaceC1051180dLt
            public final Function1<Boolean, Unit> LJJJJL() {
                return null;
            }

            @Override // X.InterfaceC1051180dLt
            public final Function1<C2082707z4, Unit> LL() {
                return null;
            }

            @Override // X.InterfaceC1051180dLt
            public final Function0<Unit> LLIIZ() {
                return null;
            }

            @Override // X.InterfaceC1051180dLt
            public final Function0<Unit> LLLJIL() {
                return null;
            }

            @Override // X.InterfaceC1051180dLt
            public final Function1<C0CVR, Unit> LLLLJ() {
                return null;
            }

            @Override // X.InterfaceC1051180dLt
            public final Function0<Unit> LLLZZIL() {
                return null;
            }

            @Override // X.InterfaceC1051180dLt
            public final Function0<Unit> LLZL() {
                return null;
            }

            @Override // X.InterfaceC1051180dLt
            public final Function0<Unit> f() {
                return null;
            }

            @Override // X.InterfaceC1051180dLt
            public final Function1<C1051150dLq, Unit> LLFZ() {
                return param.LJI;
            }
        });
        Map<String, Object> extra = videoCommentPageParam.getExtra();
        C1053310dPK c1053310dPK = new C1053310dPK();
        c1053310dPK.LIZ = "mention_fast_reply";
        c1053310dPK.LJII = "at";
        extra.put("comment_mob_by_out", new CommentMobParameters(c1053310dPK));
        videoCommentPageParam.getExtra().put("account_type", "at");
        videoCommentPageParam.getExtra().put("enter_method", "mention_fast_reply");
        videoCommentPageParam.setEnterMethod("mention_fast_reply");
        videoCommentPageParam.setCommentTrackNode(new InterfaceC1051350dMA() { // from class: com.ss.android.ugc.aweme.interaction.mention.unreadmention.UnreadMentionUtils$showCommentList$params$1$2
            @Override // X.InterfaceC1051350dMA
            public final InterfaceC1051350dMA SE() {
                return null;
            }

            @Override // X.InterfaceC1051350dMA
            public final ITrackContext mh() {
                return null;
            }

            @Override // X.InterfaceC1051350dMA
            public final InterfaceC1051350dMA referrerTrackNode() {
                return null;
            }

            @Override // X.InterfaceC1051350dMA
            public final void nh(C03B7 params, String eventName) {
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(eventName, "eventName");
                C1060860dbV c1060860dbVLIZ = C1060870dbW.LIZ(new ALambdaS298S0300000_24(params, videoCommentPageParam, param, 27));
                c1060860dbVLIZ.LIZIZ = eventName;
                c1060860dbVLIZ.LIZ(SupportedCmtTrackChainEvents.ENTER_TEXT, SupportedCmtTrackChainEvents.POST_COMMENT);
            }
        });
        FeedCommentDialogParam.LJI(param.LIZ, videoCommentPageParam);
        CommentService.LIZ.getClass();
        CommentServiceImpl.LLLL().LJJJJ(param.LIZIZ, param.LIZ, videoCommentPageParam);
    }

    @Override // com.ss.android.ugc.aweme.interaction.api.mention.unreadmention.IUnreadMentionService
    public final boolean LIZ(Aweme aweme, String str) {
        boolean z;
        Integer numValueOf;
        UrlModel avatarThumb;
        String remarkName;
        String str2;
        String str3;
        LabelCommentStruct labelCommentStruct;
        List<RelationLabelUser> userList;
        RelationLabelUser relationLabelUser;
        if (!C1740940vIP.LJ() || TeenModeBusinessServiceImpl.LIZLLL().isTeenModeOn() || ComplianceServiceProvider.businessService().isGuestMode() || !Intrinsics.areEqual(str, "homepage_hot") || aweme == null) {
            return false;
        }
        if (C14F4.LJI(aweme, "unread_mention")) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            if (aweme == null) {
                return false;
            }
            RelationDynamicLabel relationLabel = aweme.getRelationLabel();
            String uri = null;
            if (relationLabel != null) {
                numValueOf = Integer.valueOf(relationLabel.getType());
            } else {
                numValueOf = null;
            }
            RelationDynamicLabel relationLabel2 = aweme.getRelationLabel();
            if (relationLabel2 != null && (userList = relationLabel2.getUserList()) != null && (relationLabelUser = (RelationLabelUser) CollectionsKt___CollectionsKt.firstOrNull((List) userList)) != null) {
                avatarThumb = relationLabelUser.getAvatarThumb();
                if (avatarThumb == null) {
                    avatarThumb = relationLabelUser.getAvatarLarger();
                }
                remarkName = relationLabelUser.getRemarkName();
                if (remarkName == null) {
                    remarkName = relationLabelUser.getNickName();
                }
            } else {
                avatarThumb = null;
                remarkName = null;
            }
            RelationDynamicLabel relationLabel3 = aweme.getRelationLabel();
            if (relationLabel3 != null && (labelCommentStruct = relationLabel3.comment) != null) {
                str2 = labelCommentStruct.cid;
                str3 = labelCommentStruct.text;
            } else {
                str2 = null;
                str3 = null;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("labelType: ");
            sb.append(numValueOf);
            sb.append(", avatar: ");
            if (avatarThumb != null) {
                uri = avatarThumb.getUri();
            }
            sb.append(uri);
            sb.append(", nickname: ");
            sb.append(remarkName);
            sb.append(", cid: ");
            sb.append(str2);
            sb.append(", commentText: ");
            sb.append(str3);
            CrashlyticsWrapper.log(4, "UnreadMentionUtils", StringBuilderCache.release(sb));
            if (numValueOf == null || numValueOf.intValue() != 102 || avatarThumb == null || remarkName == null || str2 == null || str3 == null) {
                return false;
            }
        }
        C784120Uid c784120Uid = TagReverseConfig.LIZ;
        if (TagReverseConfig.LIZ(TagReverseType.RELATION_LABEL_HELPER, 102, str, aweme)) {
            return false;
        }
        return true;
    }
}
