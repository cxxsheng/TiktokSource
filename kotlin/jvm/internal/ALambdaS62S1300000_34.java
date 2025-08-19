package kotlin.jvm.internal;

import X.C03WO;
import X.C1720840ulz;
import X.C1724890usW;
import X.C1733150v5q;
import X.C1733170v5s;
import X.C1745660vQ1;
import X.C1AYN;
import X.C568800MCl;
import X.InterfaceC1712690uYq;
import android.graphics.Bitmap;
import com.bd.im.model.group.tag.UserTagModel;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.fund.redpacket.card.ShareRedPacketViewHolder;
import com.ss.android.ugc.aweme.fund.redpacket.model.PromotionStatus;
import com.ss.android.ugc.aweme.im.business.chat.feature.at.SingleChatAtLogic;
import com.ss.android.ugc.aweme.im.business.chat.feature.refmsg.RefMessageWidgetUI;
import com.ss.android.ugc.aweme.im.business.chat.feature.safetywarning.danger.StrongDangerTopBarLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.TagsCellLogic2;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.TagsState2;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.gif.PkCellLogic;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.group.model.IMMember;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseRedPacketContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.SystemContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.plog.KeyModel;
import com.ss.android.ugc.aweme.im.sdk.relations.core.active.CommonListUserActiveViewModel;
import com.ss.android.ugc.aweme.im.sdk.relations.core.active.UserActiveStatusManager;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.profile.model.User;
import io.reactivex.subjects.PublishSubject;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;

/* loaded from: classes29.dex */
public class ALambdaS62S1300000_34 extends Lambda implements Function1 {
    public final int $t;
    public Object l1;
    public Object l2;
    public Object l3;
    public String s0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS62S1300000_34(RefMessageWidgetUI refMessageWidgetUI, RefMessageWidgetUI refMessageWidgetUI2, Message message, String str, Map<String, String> map) {
        super(1);
        this.$t = map;
        this.l3 = refMessageWidgetUI;
        this.l1 = refMessageWidgetUI2;
        this.s0 = message;
        this.l2 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS62S1300000_34(TagsCellLogic2 tagsCellLogic2, TagsCellLogic2 tagsCellLogic22, String str, List<UserTagModel> list, IMMember iMMember) {
        super(1);
        this.$t = iMMember;
        this.l3 = tagsCellLogic2;
        this.s0 = tagsCellLogic22;
        this.l1 = str;
        this.l2 = list;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            case 5:
                return invoke$5(this, obj);
            case 6:
                return invoke$6(this, obj);
            case 7:
                return invoke$7(this, obj);
            case 8:
                return invoke$8(this, obj);
            case 9:
                return invoke$9(this, obj);
            case 10:
                return invoke$10(this, obj);
            case 11:
                return invoke$11(this, obj);
            case 12:
                return invoke$12(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS62S1300000_34 aLambdaS62S1300000_34, Object obj) {
        ((Ref.BooleanRef) aLambdaS62S1300000_34.l3).element = true;
        if (((Ref.BooleanRef) aLambdaS62S1300000_34.l2).element) {
            ((InterfaceC1712690uYq) aLambdaS62S1300000_34.l1).LIZJ(aLambdaS62S1300000_34.s0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS62S1300000_34 aLambdaS62S1300000_34, Object obj) {
        ((Ref.BooleanRef) aLambdaS62S1300000_34.l3).element = true;
        if (((Ref.BooleanRef) aLambdaS62S1300000_34.l2).element) {
            ((InterfaceC1712690uYq) aLambdaS62S1300000_34.l1).LIZLLL(aLambdaS62S1300000_34.s0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS62S1300000_34 aLambdaS62S1300000_34, Object obj) {
        IMLog2.LJIIJ(IMModuleTag.PETAI, "get at pet ai bot success", null);
        ((RefMessageWidgetUI) aLambdaS62S1300000_34.l3).doRefMsg((Message) aLambdaS62S1300000_34.l1, aLambdaS62S1300000_34.s0, (Map) aLambdaS62S1300000_34.l2, (IMMember) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS62S1300000_34 aLambdaS62S1300000_34, Object obj) {
        if (((Number) obj).intValue() == PromotionStatus.PROMOTION_UNRECV.getValue()) {
            EventCenter.registerJsEventSubscriber("updatePromotionRPMessage", ((ShareRedPacketViewHolder) aLambdaS62S1300000_34.l3).U4);
        }
        C1AYN.LJIILL((Message) aLambdaS62S1300000_34.l1, (BaseRedPacketContent) aLambdaS62S1300000_34.l2, true, aLambdaS62S1300000_34.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS62S1300000_34 aLambdaS62S1300000_34, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        EventCenter.unregisterJsEventSubscriber("updatePromotionRPMessage", ((ShareRedPacketViewHolder) aLambdaS62S1300000_34.l3).U4);
        C1AYN.LJIIL((Message) aLambdaS62S1300000_34.l1, Integer.valueOf(((BaseRedPacketContent) aLambdaS62S1300000_34.l2).getRedPacketType()), it);
        C1AYN.LJIILL((Message) aLambdaS62S1300000_34.l1, (BaseRedPacketContent) aLambdaS62S1300000_34.l2, true, aLambdaS62S1300000_34.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS62S1300000_34 aLambdaS62S1300000_34, Object obj) {
        IMModuleTag iMModuleTag = IMModuleTag.PETAI;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("get at single ai bot failed ");
        sb.append((Throwable) obj);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        ((RefMessageWidgetUI) aLambdaS62S1300000_34.l3).doRefMsg((Message) aLambdaS62S1300000_34.l1, aLambdaS62S1300000_34.s0, (Map) aLambdaS62S1300000_34.l2, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS62S1300000_34 aLambdaS62S1300000_34, Object obj) {
        C1720840ulz setState = (C1720840ulz) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        SystemContent systemContent = (SystemContent) aLambdaS62S1300000_34.l1;
        Message message = (Message) aLambdaS62S1300000_34.l2;
        String str = ((StrongDangerTopBarLogic) aLambdaS62S1300000_34.l3).uid;
        String str2 = "";
        if (str == null) {
            str = "";
        }
        String str3 = aLambdaS62S1300000_34.s0;
        if (str3 != null) {
            str2 = str3;
        }
        return C1720840ulz.LIZIZ(setState, false, systemContent, message, str, str2, 1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS62S1300000_34 aLambdaS62S1300000_34, Object obj) {
        boolean z;
        TagsState2 setState = (TagsState2) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        TagsCellLogic2 tagsCellLogic2 = (TagsCellLogic2) aLambdaS62S1300000_34.l3;
        if (tagsCellLogic2.originalShow && !tagsCellLogic2.hideAvatar) {
            z = true;
        } else {
            z = false;
        }
        return new TagsState2(z, aLambdaS62S1300000_34.s0, (List) aLambdaS62S1300000_34.l1, tagsCellLogic2.getConversationId(), (IMMember) aLambdaS62S1300000_34.l2);
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS62S1300000_34 aLambdaS62S1300000_34, Object obj) {
        HashMap map = (HashMap) aLambdaS62S1300000_34.l1;
        if (map != null && !map.isEmpty()) {
            ((C1745660vQ1) aLambdaS62S1300000_34.l3).LJII(aLambdaS62S1300000_34.s0, (List) aLambdaS62S1300000_34.l2, (HashMap) aLambdaS62S1300000_34.l1);
        } else {
            IMLog2.LIZJ(IMModuleTag.FORMAT_PLOG, "bitmapList is Null");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS62S1300000_34 aLambdaS62S1300000_34, Object obj) {
        String secUid;
        IMUser iMUser = (IMUser) obj;
        if (iMUser != null) {
            User user = (User) aLambdaS62S1300000_34.l2;
            Set set = (Set) aLambdaS62S1300000_34.l1;
            if (user != null && PlatformAbility.LIZIZ.getFamiliar().LJIIL()) {
                if (iMUser.getFollowStatus() != user.getFollowStatus()) {
                    iMUser.setFollowStatus(user.getFollowStatus());
                }
                if (iMUser.getFollowerStatus() != user.getFollowerStatus()) {
                    iMUser.setFollowerStatus(user.getFollowerStatus());
                }
            }
            if (iMUser.getFollowStatus() == 2 && (secUid = iMUser.getSecUid()) != null && secUid.length() != 0 && !C568800MCl.LJII(iMUser.getUid())) {
                UserActiveStatusManager userActiveStatusManager = UserActiveStatusManager.LIZ;
                UserActiveStatusManager.LIZ(set, iMUser);
            }
        } else {
            String str = aLambdaS62S1300000_34.s0;
            CommonListUserActiveViewModel commonListUserActiveViewModel = (CommonListUserActiveViewModel) aLambdaS62S1300000_34.l3;
            if (str != null) {
                commonListUserActiveViewModel.d.add(str);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS62S1300000_34 aLambdaS62S1300000_34, Object obj) {
        List list = (List) obj;
        Intrinsics.checkNotNull(list);
        Message message = (Message) aLambdaS62S1300000_34.l1;
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (((IMMember) next).getUid() == message.getSender()) {
                if (next != null) {
                    PublishSubject publishSubject = (PublishSubject) aLambdaS62S1300000_34.l2;
                    String str = aLambdaS62S1300000_34.s0;
                    SingleChatAtLogic singleChatAtLogic = (SingleChatAtLogic) aLambdaS62S1300000_34.l3;
                    publishSubject.onNext(next);
                    if (str != null) {
                        singleChatAtLogic.mobAtPetAI(str);
                    }
                }
            }
        }
        ((PublishSubject) aLambdaS62S1300000_34.l2).onError(new Exception("no valid pet elf"));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:12:0x005a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$7(kotlin.jvm.internal.ALambdaS62S1300000_34 r11, java.lang.Object r12) {
        /*
            r5 = r12
            com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.gif.PkState r5 = (com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.gif.PkState) r5
            java.lang.String r0 = "$this$setState"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            java.lang.Object r0 = r11.l3
            com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.gif.PkCellLogic r0 = (com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.gif.PkCellLogic) r0
            com.ss.android.ugc.aweme.im.sdk.chat.model.EmojiContent r6 = r0.content
            com.bytedance.im.core.model.Message r7 = r0.getCurrentMessage()
            java.lang.Object r0 = r11.l3
            com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.gif.PkCellLogic r0 = (com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.gif.PkCellLogic) r0
            boolean r0 = r0.isSelfMessage()
            java.lang.Boolean r8 = java.lang.Boolean.valueOf(r0)
            X.0uN3 r1 = com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.gif.PkCellLogic.Companion
            java.lang.Object r0 = r11.l3
            com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.gif.PkCellLogic r0 = (com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.gif.PkCellLogic) r0
            com.ss.android.ugc.aweme.im.sdk.chat.model.EmojiContent r4 = r0.content
            java.lang.Object r3 = r11.l2
            com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo r3 = (com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo) r3
            r1.getClass()
            r2 = 1
            if (r4 == 0) goto L5a
            int r1 = r4.getType()
            r0 = 507(0x1fb, float:7.1E-43)
            if (r1 != r0) goto L5a
            int r1 = r4.getSpecialResourceType()
            r0 = 5
            if (r1 != r0) goto L5a
            com.ss.android.ugc.aweme.im.sdk.group.config.GroupConfigsManager r0 = com.ss.android.ugc.aweme.im.sdk.group.config.GroupConfigsManager.LIZ
            boolean r0 = com.ss.android.ugc.aweme.im.sdk.group.config.GroupConfigsManager.LJLL(r3)
            if (r0 == 0) goto L5a
        L47:
            java.lang.Boolean r9 = java.lang.Boolean.valueOf(r2)
            java.lang.Object r0 = r11.l1
            kotlin.jvm.internal.Ref$ObjectRef r0 = (kotlin.jvm.internal.Ref.ObjectRef) r0
            T r10 = r0.element
            java.lang.String r10 = (java.lang.String) r10
            java.lang.String r11 = r11.s0
            com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.gif.PkState r0 = r5.copy(r6, r7, r8, r9, r10, r11)
            return r0
        L5a:
            r2 = 0
            goto L47
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS62S1300000_34.invoke$7(kotlin.jvm.internal.ALambdaS62S1300000_34, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS62S1300000_34 aLambdaS62S1300000_34, Object obj) {
        String uid;
        IMUser iMUser = (IMUser) obj;
        List<C1733170v5s> listListOf = CollectionsKt__CollectionsJVMKt.listOf((C1733170v5s) aLambdaS62S1300000_34.l1);
        if (iMUser != null && (uid = iMUser.getUid()) != null && uid.length() != 0) {
            ((C1733150v5q) aLambdaS62S1300000_34.l3).getClass();
            if (iMUser != null) {
                C03WO.LIZ(iMUser, iMUser.getUid());
            }
            C1733150v5q c1733150v5q = (C1733150v5q) aLambdaS62S1300000_34.l3;
            List<C1733170v5s> list = (List) aLambdaS62S1300000_34.l2;
            if (list == null) {
                list = listListOf;
            }
            c1733150v5q.LJI(list);
            ((C1733150v5q) aLambdaS62S1300000_34.l3).LJFF(listListOf);
        } else {
            ((C1733150v5q) aLambdaS62S1300000_34.l3).LJFF(listListOf);
            C1733150v5q c1733150v5q2 = (C1733150v5q) aLambdaS62S1300000_34.l3;
            IMUser iMUser2 = new IMUser();
            iMUser2.setUid(aLambdaS62S1300000_34.s0);
            c1733150v5q2.getClass();
            C03WO.LIZ(iMUser2, iMUser2.getUid());
            C1733150v5q c1733150v5q3 = (C1733150v5q) aLambdaS62S1300000_34.l3;
            List<C1733170v5s> list2 = (List) aLambdaS62S1300000_34.l2;
            if (list2 != null) {
                listListOf = list2;
            }
            c1733150v5q3.LJI(listListOf);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("update_userinfo with null result:");
            sb.append(aLambdaS62S1300000_34.s0);
            IMLog.LIZJ(StringBuilderCache.release(sb));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS62S1300000_34(User user, User user2, Set<C1724890usW> set, String str, CommonListUserActiveViewModel commonListUserActiveViewModel) {
        super(1);
        this.$t = commonListUserActiveViewModel;
        this.l2 = user;
        this.l1 = user2;
        this.s0 = set;
        this.l3 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS62S1300000_34(HashMap map, HashMap<KeyModel, Bitmap> map2, C1745660vQ1 c1745660vQ1, String str, List<KeyModel> list) {
        super(1);
        this.$t = list;
        this.l1 = map;
        this.l3 = map2;
        this.s0 = c1745660vQ1;
        this.l2 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS62S1300000_34(C1733170v5s c1733170v5s, C1733170v5s c1733170v5s2, C1733150v5q c1733150v5q, List<C1733170v5s> list, String str) {
        super(1);
        this.$t = str;
        this.l1 = c1733170v5s;
        this.l3 = c1733170v5s2;
        this.l2 = c1733150v5q;
        this.s0 = list;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS62S1300000_34(SystemContent systemContent, Message message, StrongDangerTopBarLogic strongDangerTopBarLogic, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = systemContent;
        this.l2 = message;
        this.l3 = strongDangerTopBarLogic;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS62S1300000_34(Ref.BooleanRef booleanRef, Ref.BooleanRef booleanRef2, InterfaceC1712690uYq interfaceC1712690uYq, String str, int i) {
        super(1);
        this.$t = i;
        this.l3 = booleanRef;
        this.l2 = booleanRef2;
        this.l1 = interfaceC1712690uYq;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS62S1300000_34(SingleChatAtLogic singleChatAtLogic, SingleChatAtLogic singleChatAtLogic2, Message message, PublishSubject<IMMember> publishSubject, String str) {
        super(1);
        this.$t = str;
        this.l3 = singleChatAtLogic;
        this.l1 = singleChatAtLogic2;
        this.l2 = message;
        this.s0 = publishSubject;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS62S1300000_34(ShareRedPacketViewHolder shareRedPacketViewHolder, Message message, BaseRedPacketContent baseRedPacketContent, String str, int i) {
        super(1);
        this.$t = i;
        this.l3 = shareRedPacketViewHolder;
        this.l1 = message;
        this.l2 = baseRedPacketContent;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS62S1300000_34(PkCellLogic pkCellLogic, PkCellLogic pkCellLogic2, SessionInfo sessionInfo, Ref.ObjectRef<String> objectRef, String str) {
        super(1);
        this.$t = str;
        this.l3 = pkCellLogic;
        this.l2 = pkCellLogic2;
        this.l1 = sessionInfo;
        this.s0 = objectRef;
    }
}
