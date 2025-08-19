package kotlin.jvm.internal;

import X.AbstractC1718440ui7;
import X.C0UU4;
import X.C1718460ui9;
import X.C1732760v5D;
import X.C1742490vKu;
import X.C1742750vLK;
import X.C1753150vc6;
import X.C1753210vcC;
import androidx.core.content.ContextCompat;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.ConversationCoreInfo;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.emoji.store.author.AuthorEmojiListActivity;
import com.ss.android.ugc.aweme.emoji.store.store.search.ui.EmojiStoreSearchActivity;
import com.ss.android.ugc.aweme.im.business.chat.feature.aggregationbar.AggregationBarLogic;
import com.ss.android.ugc.aweme.im.business.chat.feature.title.component.UnreadCountLogical;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.AvatarCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.bullet.BlockStatusCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.bullet.BlockStatusState;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.plog.AIPlogCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.plog.AIPlogState;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.sharevideo.ShareAwemeCommerceCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.sharevideo.ShareAwemeCommerceState;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.sharevideo.ShareAwemeShootCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.sharevideo.ShareAwemeShootState;
import com.ss.android.ugc.aweme.im.business.chat.root.ChatRoomState;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.ChatRoomStateServiceLogic;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.AIPlogMsgContent;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.service.model.IMConversation;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;

/* loaded from: classes29.dex */
public class ALambdaS134S0101000_34 extends Lambda implements Function1 {
    public final int $t;
    public int i1;
    public Object l0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS134S0101000_34(int i, AggregationBarLogic aggregationBarLogic, int i2) {
        super(1);
        this.$t = i2;
        this.i1 = i;
        this.l0 = aggregationBarLogic;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS134S0101000_34(int i, ShareAwemeCommerceCellLogic shareAwemeCommerceCellLogic, int i2) {
        super(1);
        this.$t = i2;
        this.i1 = i;
        this.l0 = shareAwemeCommerceCellLogic;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS134S0101000_34(int i, int i2, Function1<? super List<? extends IMConversation>, Unit> function1) {
        super(1);
        this.$t = function1;
        this.i1 = i;
        this.l0 = i2;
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
            case 13:
                return invoke$13(this, obj);
            case 14:
                return invoke$14(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS134S0101000_34 aLambdaS134S0101000_34, Object obj) {
        C1742490vKu c1742490vKu;
        if (((Boolean) obj).booleanValue() && (c1742490vKu = ((AuthorEmojiListActivity) aLambdaS134S0101000_34.l0).j) != null) {
            c1742490vKu.notifyItemChanged(aLambdaS134S0101000_34.i1);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS134S0101000_34 aLambdaS134S0101000_34, Object obj) {
        C1742490vKu c1742490vKu;
        if (((Boolean) obj).booleanValue() && (c1742490vKu = ((AuthorEmojiListActivity) aLambdaS134S0101000_34.l0).j) != null) {
            c1742490vKu.notifyItemChanged(aLambdaS134S0101000_34.i1);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS134S0101000_34 aLambdaS134S0101000_34, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            C1742750vLK c1742750vLK = ((EmojiStoreSearchActivity) aLambdaS134S0101000_34.l0).d;
            if (c1742750vLK == null) {
                Intrinsics.throwUninitializedPropertyAccessException("searchResultAdapter");
                c1742750vLK = null;
            }
            c1742750vLK.notifyItemChanged(aLambdaS134S0101000_34.i1);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS134S0101000_34 aLambdaS134S0101000_34, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            C1742750vLK c1742750vLK = ((EmojiStoreSearchActivity) aLambdaS134S0101000_34.l0).d;
            if (c1742750vLK == null) {
                Intrinsics.throwUninitializedPropertyAccessException("searchResultAdapter");
                c1742750vLK = null;
            }
            c1742750vLK.notifyItemChanged(aLambdaS134S0101000_34.i1);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS134S0101000_34 aLambdaS134S0101000_34, Object obj) {
        C1753210vcC setState = (C1753210vcC) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1753210vcC.LIZIZ(setState, false, new C1753150vc6(aLambdaS134S0101000_34.i1, ((AggregationBarLogic) aLambdaS134S0101000_34.l0).getFirstShowingChildType()), 1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS134S0101000_34 aLambdaS134S0101000_34, Object obj) {
        int i;
        C0UU4 postState = (C0UU4) obj;
        Intrinsics.checkNotNullParameter(postState, "$this$postState");
        if (((UnreadCountLogical) aLambdaS134S0101000_34.l0).sessionInfo.getEnterFrom() == 2) {
            i = 0;
        } else {
            i = aLambdaS134S0101000_34.i1;
        }
        return new C0UU4(i);
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS134S0101000_34 aLambdaS134S0101000_34, Object obj) {
        BlockStatusState setState = (BlockStatusState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return new BlockStatusState(Integer.valueOf(aLambdaS134S0101000_34.i1), ((BlockStatusCellLogic) aLambdaS134S0101000_34.l0).getContext().getString(R.string.__res_0x7f114258), ContextCompat.getDrawable(((BlockStatusCellLogic) aLambdaS134S0101000_34.l0).getContext(), R.drawable.im_ic_has_block_message), true, ((BlockStatusCellLogic) aLambdaS134S0101000_34.l0).blockClickListener);
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS134S0101000_34 aLambdaS134S0101000_34, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            ((C1718460ui9) ((AbstractC1718440ui7) aLambdaS134S0101000_34.l0)).LJIILLIIL(aLambdaS134S0101000_34.i1);
            C1718460ui9.LJIIJJI++;
            ((C1718460ui9) ((AbstractC1718440ui7) aLambdaS134S0101000_34.l0)).LJIIJ = false;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS134S0101000_34 aLambdaS134S0101000_34, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            ((C1718460ui9) ((AbstractC1718440ui7) aLambdaS134S0101000_34.l0)).LJIILLIIL(aLambdaS134S0101000_34.i1);
            C1718460ui9.LJIIJJI++;
            ((C1718460ui9) ((AbstractC1718440ui7) aLambdaS134S0101000_34.l0)).LJIIJ = false;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS134S0101000_34 aLambdaS134S0101000_34, Object obj) {
        BlockStatusState setState = (BlockStatusState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return new BlockStatusState(Integer.valueOf(aLambdaS134S0101000_34.i1), ((BlockStatusCellLogic) aLambdaS134S0101000_34.l0).getContext().getString(R.string.__res_0x7f113d0b), ContextCompat.getDrawable(((BlockStatusCellLogic) aLambdaS134S0101000_34.l0).getContext(), R.drawable.im_ic_click_to_block_shop_card), true, ((BlockStatusCellLogic) aLambdaS134S0101000_34.l0).blockClickListener);
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS134S0101000_34 aLambdaS134S0101000_34, Object obj) {
        ShareAwemeCommerceState setState = (ShareAwemeCommerceState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        if (aLambdaS134S0101000_34.i1 == 3 && C1732760v5D.LIZ(((ShareAwemeCommerceCellLogic) aLambdaS134S0101000_34.l0).getCurrentMessage(), ((ShareAwemeCommerceCellLogic) aLambdaS134S0101000_34.l0).content)) {
            return new ShareAwemeCommerceState(((ShareAwemeCommerceCellLogic) aLambdaS134S0101000_34.l0).getCurrentMessage(), ((ShareAwemeCommerceCellLogic) aLambdaS134S0101000_34.l0).content);
        }
        return new ShareAwemeCommerceState(((ShareAwemeCommerceCellLogic) aLambdaS134S0101000_34.l0).getCurrentMessage(), null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS134S0101000_34 aLambdaS134S0101000_34, Object obj) {
        ShareAwemeShootState setState = (ShareAwemeShootState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        if (aLambdaS134S0101000_34.i1 == 1002) {
            ShareAwemeShootCellLogic shareAwemeShootCellLogic = (ShareAwemeShootCellLogic) aLambdaS134S0101000_34.l0;
            if (shareAwemeShootCellLogic.needShowTag(shareAwemeShootCellLogic.content)) {
                ShareAwemeShootCellLogic shareAwemeShootCellLogic2 = (ShareAwemeShootCellLogic) aLambdaS134S0101000_34.l0;
                if (!shareAwemeShootCellLogic2.isAuthorSelf(shareAwemeShootCellLogic2.content)) {
                    return new ShareAwemeShootState(((ShareAwemeShootCellLogic) aLambdaS134S0101000_34.l0).getCurrentMessage(), ((ShareAwemeShootCellLogic) aLambdaS134S0101000_34.l0).content);
                }
            }
        }
        return new ShareAwemeShootState(((ShareAwemeShootCellLogic) aLambdaS134S0101000_34.l0).getCurrentMessage(), null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:20:0x006d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$8(kotlin.jvm.internal.ALambdaS134S0101000_34 r15, java.lang.Object r16) {
        /*
            r3 = r16
            com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.AvatarState r3 = (com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.AvatarState) r3
            java.lang.String r0 = "$this$setState"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            int r10 = r15.i1
            java.lang.Object r0 = r15.l0
            com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.AvatarCellLogic r0 = (com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.AvatarCellLogic) r0
            kotlin.jvm.functions.Function1<kotlin.Unit, kotlin.Unit> r11 = r0.listener
            kotlin.jvm.functions.Function1<kotlin.Unit, kotlin.Unit> r12 = r0.longClick
            kotlin.jvm.functions.Function1<android.view.View, kotlin.Unit> r13 = r0.doubleClick
            com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract r0 = r0.getCellInteract()
            X.0MkE r0 = r0.styleConfigOverlay()
            if (r0 == 0) goto L6d
            X.0uIL r2 = r0.LIZIZ
            if (r2 == 0) goto L6d
            java.lang.Object r1 = r15.l0
            com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.AvatarCellLogic r1 = (com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.AvatarCellLogic) r1
            X.0MXR r0 = r1.getSplitData()
            T r0 = r0.LIZIZ
            com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent r0 = (com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent) r0
            if (r0 == 0) goto L6b
            int r0 = r0.getType()
        L35:
            com.bytedance.im.core.model.Message r1 = r1.getCurrentMessage()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            boolean r0 = X.C1709910uUM.LIZJ(r1, r2, r0)
            r14 = 1
            if (r0 != r14) goto L6d
        L44:
            java.lang.Object r0 = r15.l0
            com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.AvatarCellLogic r0 = (com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.AvatarCellLogic) r0
            com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract r0 = r0.getCellInteract()
            X.0MkE r0 = r0.styleConfigOverlay()
            if (r0 == 0) goto L69
            X.0uIL r0 = r0.LIZIZ
            if (r0 == 0) goto L69
            int r15 = r0.LIZIZ
        L58:
            boolean r4 = r3.isSender
            com.ss.android.ugc.aweme.base.model.UrlModel r5 = r3.uri
            java.lang.Integer r6 = r3.resId
            boolean r7 = r3.showAiIcon
            boolean r8 = r3.uiEnable
            java.lang.String r9 = r3.contentDesc
            com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.AvatarState r0 = r3.copy(r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15)
            return r0
        L69:
            r15 = 0
            goto L58
        L6b:
            r0 = 0
            goto L35
        L6d:
            r14 = 0
            goto L44
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS134S0101000_34.invoke$8(kotlin.jvm.internal.ALambdaS134S0101000_34, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS134S0101000_34 aLambdaS134S0101000_34, Object obj) {
        String uuid;
        AIPlogState setState = (AIPlogState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        Message currentMessage = ((AIPlogCellLogic) aLambdaS134S0101000_34.l0).getCurrentMessage();
        AIPlogMsgContent aIPlogMsgContent = (AIPlogMsgContent) ((AIPlogCellLogic) aLambdaS134S0101000_34.l0).getSplitData().LIZIZ;
        boolean zIsSelf = ((AIPlogCellLogic) aLambdaS134S0101000_34.l0).getCurrentMessage().isSelf();
        Message message = (Message) CollectionsKt___CollectionsKt.firstOrNull((List) ((AIPlogCellLogic) aLambdaS134S0101000_34.l0).getListLogic().getMessageList());
        if (message != null) {
            uuid = message.getUuid();
        } else {
            uuid = null;
        }
        boolean zAreEqual = Intrinsics.areEqual(uuid, ((AIPlogCellLogic) aLambdaS134S0101000_34.l0).getCurrentMessage().getUuid());
        SessionInfo sessionInfo = ((AIPlogCellLogic) aLambdaS134S0101000_34.l0).getSessionInfo();
        ChatRoomStateServiceLogic chatRoomStateService = ((AIPlogCellLogic) aLambdaS134S0101000_34.l0).getChatRoomStateService();
        boolean z = false;
        if (chatRoomStateService != null && chatRoomStateService.LJIJI(ChatRoomState.NORMAL)) {
            z = true;
        }
        return new AIPlogState(currentMessage, aIPlogMsgContent, zIsSelf, zAreEqual, sessionInfo, z, Integer.valueOf(aLambdaS134S0101000_34.i1), new ALambdaS865S0100000_34((AIPlogCellLogic) aLambdaS134S0101000_34.l0, 485), new ALambdaS865S0100000_34((AIPlogCellLogic) aLambdaS134S0101000_34.l0, 486), null, new ALambdaS865S0100000_34((AIPlogCellLogic) aLambdaS134S0101000_34.l0, 487));
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS134S0101000_34 aLambdaS134S0101000_34, Object obj) {
        UrlModel urlModel;
        long owner;
        Map<String, String> ext;
        String str;
        List<Conversation> listSubList = (List) obj;
        int size = listSubList.size();
        int i = aLambdaS134S0101000_34.i1;
        if (size > i) {
            listSubList = listSubList.subList(0, i);
        }
        Function1 function1 = (Function1) aLambdaS134S0101000_34.l0;
        Intrinsics.checkNotNull(listSubList);
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listSubList, 10));
        for (Conversation conversation : listSubList) {
            Intrinsics.checkNotNull(conversation);
            IMConversation iMConversation = new IMConversation();
            iMConversation.setConversationType(conversation.getConversationType());
            iMConversation.setConversationId(conversation.getConversationId());
            iMConversation.setConversationShortId(conversation.getConversationShortId());
            iMConversation.setConversationMemberCount(conversation.getMemberCount());
            iMConversation.setStickTop(conversation.isStickTop());
            iMConversation.setMember(conversation.isMember());
            ConversationCoreInfo coreInfo = conversation.getCoreInfo();
            String name = null;
            if (coreInfo != null && (ext = coreInfo.getExt()) != null && (str = ext.get("a:ab_avatar")) != null && str.length() != 0) {
                urlModel = new UrlModel();
                urlModel.setUrlList(CollectionsKt__CollectionsKt.mutableListOf(str));
            } else {
                urlModel = null;
            }
            iMConversation.setConversationAvatar(urlModel);
            ConversationCoreInfo coreInfo2 = conversation.getCoreInfo();
            if (coreInfo2 != null) {
                name = coreInfo2.getName();
            }
            iMConversation.setConversationName(name);
            ConversationCoreInfo coreInfo3 = conversation.getCoreInfo();
            if (coreInfo3 != null) {
                owner = coreInfo3.getOwner();
            } else {
                owner = 0;
            }
            iMConversation.setOwner(owner);
            iMConversation.setGroupType(Integer.parseInt(ConversationExtKt.LJJJJ(conversation)));
            iMConversation.setNewGroupType(ConversationExtKt.LJJLIIIJLLLLLLLZ(conversation));
            arrayList.add(iMConversation);
        }
        function1.invoke(arrayList);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS134S0101000_34(AbstractC1718440ui7 abstractC1718440ui7, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = abstractC1718440ui7;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS134S0101000_34(BlockStatusCellLogic blockStatusCellLogic, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = blockStatusCellLogic;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS134S0101000_34(UnreadCountLogical unreadCountLogical, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = unreadCountLogical;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS134S0101000_34(EmojiStoreSearchActivity emojiStoreSearchActivity, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = emojiStoreSearchActivity;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS134S0101000_34(AIPlogCellLogic aIPlogCellLogic, AIPlogCellLogic<H> aIPlogCellLogic2, int i) {
        super(1);
        this.$t = i;
        this.l0 = aIPlogCellLogic;
        this.i1 = aIPlogCellLogic2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS134S0101000_34(AuthorEmojiListActivity authorEmojiListActivity, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = authorEmojiListActivity;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS134S0101000_34(int i, ShareAwemeShootCellLogic shareAwemeShootCellLogic, int i2) {
        super(1);
        this.$t = i2;
        this.i1 = i;
        this.l0 = shareAwemeShootCellLogic;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS134S0101000_34(int i, AvatarCellLogic avatarCellLogic, int i2) {
        super(1);
        this.$t = i2;
        this.i1 = i;
        this.l0 = avatarCellLogic;
    }
}
