package com.ss.android.ugc.aweme.socialnotice.view.delegate;

import X.C0G9R;
import X.C1066820dl7;
import X.C1071060drx;
import X.C1071070dry;
import X.C1149180ftx;
import X.C1406180maT;
import X.C19853212fH;
import X.C207520162h;
import X.C2242211Cie;
import X.C2242321Cip;
import X.C2242541CjB;
import X.C2242551CjC;
import X.C2242631CjK;
import X.C2242671CjO;
import X.C2242891Cjk;
import X.C2242951Cjq;
import X.C2243011Cjw;
import X.C3053010e;
import X.C861070XjS;
import X.InterfaceC2242851Cjg;
import X.InterfaceC2242861Cjh;
import X.ViewOnClickListenerC2242151CiY;
import android.content.Context;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.view.View;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.AvatarImageWithVerify;
import com.ss.android.ugc.aweme.closefriends.service.MomentService;
import com.ss.android.ugc.aweme.comment.DetailTailServiceImpl;
import com.ss.android.ugc.aweme.comment.IDetailTailService;
import com.ss.android.ugc.aweme.comment.constants.CommentColorMode;
import com.ss.android.ugc.aweme.comment.model.CommentImageStruct;
import com.ss.android.ugc.aweme.emoji.model.Emoji;
import com.ss.android.ugc.aweme.emoji.utils.EmojiViewHelper;
import com.ss.android.ugc.aweme.familiar.feed.api.FamiliarFeedService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.notice.api.utils.NoticeAbTestManager;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.socialnotice.bean.AtMe;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.socialnotice.listener.INoticeMobParams;
import com.ss.android.ugc.aweme.socialnotice.utils.NoticeMobParams;
import com.ss.android.ugc.aweme.socialnotice.utils.NotificationColorRingUtil;
import com.ss.android.ugc.aweme.socialnotice.utils.emoji.NoticeEmojiImageController;
import com.ss.android.ugc.aweme.socialnotice.view.transmit.LightInteractionType;
import com.ss.android.ugc.aweme.socialnotice.view.transmit.NoticeDelegateActionTransmitType;
import com.ss.android.ugc.aweme.utils.UserVerify;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS322S0000000_24;
import kotlin.jvm.internal.ALambdaS70S0210000_48;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes44.dex */
public final class AtNoticeTypeDelegate implements InterfaceC2242861Cjh {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS322S0000000_24.get$arr$(626));

    @Override // X.InterfaceC2242861Cjh
    public final boolean LIZIZ(BaseNotice baseNotice) {
        if (baseNotice != null && baseNotice.getAtMe() != null) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC2242861Cjh
    public final void LIZJ(View view, C2242671CjO holder) {
        boolean z;
        AtMe atMe;
        Aweme aweme;
        Aweme aweme2;
        String content;
        String content2;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(holder, "holder");
        view.getId();
        int adapterPosition = holder.getAdapterPosition();
        if (holder.L.getVisibility() == 8) {
            z = true;
        } else {
            z = false;
        }
        C19853212fH c19853212fH = NoticeMobParams.Companion;
        INoticeMobParams iNoticeMobParams = holder.H2;
        c19853212fH.getClass();
        holder.u2(adapterPosition, z, "", false, C19853212fH.LIZ(iNoticeMobParams).setActionType("click").setAccountType("at").setContainGraph(holder.P2.LIZ()), false);
        User user = holder.D.getUser();
        holder.G2 = "at";
        Map<NoticeDelegateActionTransmitType, C2242541CjB> map = C2242551CjC.LIZ;
        C2242541CjB c2242541CjBLIZ = C2242551CjC.LIZ(NoticeDelegateActionTransmitType.AT);
        int id = view.getId();
        String str = "";
        if (id == R.id.iv_avatar) {
            User user2 = holder.D.getUser();
            String accountType = holder.G2;
            Intrinsics.checkNotNullExpressionValue(accountType, "accountType");
            c2242541CjBLIZ.LIZIZ(holder, user2, accountType, "click_head");
        } else if (id == R.id.seb) {
            User user3 = holder.D.getUser();
            String accountType2 = holder.G2;
            Intrinsics.checkNotNullExpressionValue(accountType2, "accountType");
            c2242541CjBLIZ.LIZIZ(holder, user3, accountType2, "click_name");
        } else if (id != R.id.sef && id != R.id.sev) {
            if (id == R.id._25h_res_0x7f0abd02) {
                c2242541CjBLIZ.LIZJ(holder);
            } else if (id == R.id.u_o_res_0x7f0a8bbf) {
                LightInteractionType lightInteractionType = LightInteractionType.LIGHT;
                String content3 = holder.D.getContent();
                if (content3 == null) {
                    content3 = "";
                }
                c2242541CjBLIZ.LIZLLL(holder, lightInteractionType, user, "normal_notice_at", content3);
            } else if (id == R.id.vab) {
                LightInteractionType lightInteractionType2 = LightInteractionType.REPLY;
                String content4 = holder.D.getContent();
                if (content4 == null) {
                    content4 = "";
                }
                c2242541CjBLIZ.LIZLLL(holder, lightInteractionType2, user, "normal_notice_at", content4);
            }
        } else if (FamiliarFeedService.INSTANCE.getFamiliar24StoryService().LJIL() && (atMe = holder.D) != null && (aweme = atMe.getAweme()) != null && aweme.getAwemeType() == 122) {
            boolean zLJIJJLI = MomentService.INSTANCE.LJIJJLI();
            AtMe atMe2 = holder.Q.getAtMe();
            if (atMe2 != null) {
                aweme2 = atMe2.getAweme();
            } else {
                aweme2 = null;
            }
            C1406180maT c1406180maT = C1406180maT.LIZIZ;
            Context context = holder.z.getContext();
            if (context == null) {
                context = AppContextManager.INSTANCE.getApplicationContext();
            }
            c1406180maT.LJFF(context, C1149180ftx.LIZ(new ALambdaS70S0210000_48(aweme2, holder, zLJIJJLI, 3)));
        } else {
            c2242541CjBLIZ.LIZ(view, holder);
        }
        if (holder.H3 > 0) {
            AtMe atMe3 = holder.D;
            int id2 = view.getId();
            if ((id2 == R.id.om8 && view.getTag() == "light_interaction_tag") || (id2 == R.id.orh && view.getTag() == "light_interaction_tag")) {
                LightInteractionType lightInteractionType3 = LightInteractionType.LIGHT;
                if (atMe3 != null && (content2 = atMe3.getContent()) != null) {
                    str = content2;
                }
                c2242541CjBLIZ.LIZLLL(holder, lightInteractionType3, user, "normal_notice_at", str);
                return;
            }
            if (id2 == R.id.om8) {
                if (view.getTag() != "chat_tag") {
                    return;
                }
            } else if (id2 != R.id.orh || view.getTag() != "chat_tag") {
                return;
            }
            LightInteractionType lightInteractionType4 = LightInteractionType.REPLY;
            if (atMe3 != null && (content = atMe3.getContent()) != null) {
                str = content;
            }
            c2242541CjBLIZ.LIZLLL(holder, lightInteractionType4, user, "normal_notice_at", str);
        }
    }

    @Override // X.InterfaceC2242861Cjh
    public final void LIZ(BaseNotice baseNotice, C2242671CjO holder, boolean z) {
        boolean z2;
        List<CommentImageStruct> imageList;
        Object next;
        String strLIZ;
        boolean z3;
        String string;
        Emoji emoji;
        boolean z4;
        Intrinsics.checkNotNullParameter(holder, "holder");
        C2242951Cjq c2242951Cjq = holder.C2;
        AtMe atMe = holder.D;
        c2242951Cjq.getClass();
        if (atMe != null && c2242951Cjq.LJFF(atMe.getAweme())) {
            c2242951Cjq.LJIIJJI = new C2243011Cjw(0);
        }
        User user = holder.D.getUser();
        if (user != null) {
            UrlModel avatarThumb = user.avatar168x168;
            if (avatarThumb == null) {
                avatarThumb = user.getAvatarThumb();
            }
            UserVerify userVerify = new UserVerify(avatarThumb, user.getCustomVerify(), user.getEnterpriseVerifyReason(), Integer.valueOf(user.getVerificationType()), user.getWeiboVerify(), user.getAccountCertInfoStruct());
            AvatarImageWithVerify mAiHead = holder.f4662m;
            Intrinsics.checkNotNullExpressionValue(mAiHead, "mAiHead");
            ViewExtensionsKt.LJIIIIZZ(mAiHead);
            holder.f4662m.setUserData(userVerify);
            String uid = user.getUid();
            user.getSecUid();
            holder.G2(uid);
            NotificationColorRingUtil.LIZIZ(holder.y2, user);
        }
        if (holder.D.getSubType() == 11) {
            holder.U2(R.drawable.__res_0x7f080950);
        } else {
            holder.U2(R.drawable.__res_0x7f080942);
        }
        if (holder.D.getItemStatus() == 1) {
            holder.V = true;
            FrescoHelper.bindDrawableResource(holder.f4663t, C2242891Cjk.LIZ());
        } else {
            holder.V = false;
            FrescoHelper.LJIIJJI(holder.D.getImageUrl(), holder.f4663t);
        }
        if (holder.D.getImageUrl() == null || ViewOnClickListenerC2242151CiY.D2(holder.D.getAweme(), holder.Q)) {
            FrescoHelper.bindDrawableResource(holder.f4663t, C2242891Cjk.LIZ());
        }
        if (!holder.V && !holder.f4661Y && holder.D.getImageUrl() != null && !ViewOnClickListenerC2242151CiY.D2(holder.D.getAweme(), holder.Q)) {
            z2 = false;
        } else {
            z2 = true;
        }
        holder.T2(z2);
        holder.W2(user);
        holder.A.setVisibility(8);
        holder.f4663t.setVisibility(0);
        Iterator<T> it = new C2242631CjK().LIZ.iterator();
        while (true) {
            imageList = null;
            if (it.hasNext()) {
                next = it.next();
                if (((InterfaceC2242851Cjg) next).LIZIZ(baseNotice)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        InterfaceC2242851Cjg interfaceC2242851Cjg = (InterfaceC2242851Cjg) next;
        if (interfaceC2242851Cjg != null) {
            strLIZ = interfaceC2242851Cjg.LIZ(holder, baseNotice, z, user);
        } else {
            strLIZ = null;
        }
        boolean z5 = holder.V;
        if (!z5 && !holder.W && !holder.f4660X) {
            z3 = false;
        } else {
            z3 = true;
            if (z5) {
                string = holder.k.getString(R.string.__res_0x7f1163f6);
                Intrinsics.checkNotNull(string);
            } else if (holder.f4660X) {
                string = C3053010e.LIZ;
            } else {
                string = holder.k.getString(R.string.__res_0x7f1163ae);
                Intrinsics.checkNotNull(string);
            }
            strLIZ = holder.k.getString(R.string.__res_0x7f11444a) + "  " + string + ' ';
        }
        AtMe atMe2 = holder.D;
        if (atMe2 != null) {
            emoji = atMe2.getEmoji();
        } else {
            emoji = null;
        }
        AtMe atMe3 = holder.D;
        if (atMe3 != null) {
            imageList = atMe3.getImageList();
        }
        holder.P2.LJ(emoji, imageList, z3, holder.H2);
        if (!TextUtils.isEmpty(strLIZ)) {
            NoticeEmojiImageController.LJIIJ.getClass();
            Pair pairLIZIZ = C1066820dl7.LIZIZ(emoji, imageList);
            Emoji emoji2 = (Emoji) pairLIZIZ.getFirst();
            List list = (List) pairLIZIZ.getSecond();
            String strV2 = holder.V2(strLIZ, C207520162h.LJ(baseNotice.getCreateTime() * 1000, holder.k), holder.z, emoji2, list, z3);
            Intrinsics.checkNotNullExpressionValue(strV2, "showNoticeNewStyle(...)");
            if (!z3) {
                ArrayList arrayList = new ArrayList();
                String strLIZ2 = C2242321Cip.LIZ(holder.D);
                if (strLIZ2 == null) {
                    strLIZ2 = "";
                }
                if (!TextUtils.isEmpty(strLIZ2)) {
                    int iLastIndexOf$default = StringsKt__StringsKt.lastIndexOf$default((CharSequence) strV2, strLIZ2, 0, false, 6, (Object) null);
                    int length = iLastIndexOf$default + strLIZ2.length();
                    IDetailTailService iDetailTailServiceLIZJ = DetailTailServiceImpl.LIZJ();
                    Context context = holder.z.getContext();
                    boolean zLIZJ = C2242321Cip.LIZJ(holder.D);
                    CommentColorMode commentColorMode = CommentColorMode.MODE_LIGHT_OR_DARK;
                    C1071070dry c1071070dry = new C1071070dry();
                    c1071070dry.LIZ = C0G9R.LIZ();
                    c1071070dry.LIZJ = R.drawable.__res_0x7f080858;
                    AtMe atMe4 = holder.D;
                    if (atMe4 != null && atMe4.getCommentAudioStruct() != null) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    c1071070dry.LIZLLL = Boolean.valueOf(z4);
                    arrayList.addAll(iDetailTailServiceLIZJ.LIZ(new C1071060drx(context, emoji2, list, zLIZJ, false, iLastIndexOf$default, length, "message", commentColorMode, c1071070dry, false, (Function0) null, 7168)));
                }
                holder.z.LJJIFFI(arrayList, new C861070XjS(NoticeAbTestManager.LIZ.isChallengeToHashTag()));
                if (arrayList.isEmpty()) {
                    holder.z.setImportantForAccessibility(2);
                } else {
                    holder.z.setImportantForAccessibility(1);
                }
            }
            holder.z.setMovementMethod(LinkMovementMethod.getInstance());
            holder.z.setVisibility(0);
        }
        EmojiViewHelper.checkEmoji(holder.z);
        if (user != null && user.needShowContactName) {
            ViewOnClickListenerC2242151CiY.i2(holder.N, holder.M, holder.f4659O);
        } else {
            holder.M.LJIL(holder.D.getRelationLabel());
            List<C2242211Cie> labelList = holder.D.getLabelList();
            if (labelList != null && !labelList.isEmpty()) {
                List<C2242211Cie> labelList2 = holder.D.getLabelList();
                if (labelList2 != null) {
                    holder.P = holder.j2(labelList2, holder.N, holder.M, holder.f4659O);
                }
            } else {
                holder.C2.LIZLLL(holder.D.getLabelText());
            }
        }
        holder.C2.LIZJ(user);
        if (ViewOnClickListenerC2242151CiY.C2(holder.D.getLabelType())) {
            holder.N2(user);
            if (user != null && (user.getFollowStatus() == 1 || user.getFollowStatus() == 2)) {
                holder.J2();
            }
        }
        int adapterPosition = holder.getAdapterPosition();
        C19853212fH c19853212fH = NoticeMobParams.Companion;
        INoticeMobParams iNoticeMobParams = holder.H2;
        c19853212fH.getClass();
        holder.u2(adapterPosition, z, "", false, C19853212fH.LIZ(iNoticeMobParams).setActionType("show").setAccountType("at").setContainGraph(holder.P2.LIZ()), false);
    }
}
