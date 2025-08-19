package kotlin.jvm.internal;

import X.C1474605jB;
import X.C1725920uuB;
import X.C1725960uuF;
import X.C1740230vHG;
import X.C1740800vIB;
import X.C1741140vIj;
import X.C1742740vLJ;
import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.facebook.drawee.generic.RoundingParams;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.emoji.base.BaseEmoji;
import com.ss.android.ugc.aweme.emoji.emojichoose.EmojiChooseParams;
import com.ss.android.ugc.aweme.emoji.emojichoose.EmojiExtParams;
import com.ss.android.ugc.aweme.emoji.emojichoose.model.Resources;
import com.ss.android.ugc.aweme.emoji.emoticonpanel.page.base.AbsEmoticonPage;
import com.ss.android.ugc.aweme.emoji.emoticonpanel.page.base.view.BigEmoticonHolder;
import com.ss.android.ugc.aweme.emoji.emoticonpanel.panel.EmoticonPanelImpl;
import com.ss.android.ugc.aweme.emoji.experiment.ABIMEmojiOrderSetting;
import com.ss.android.ugc.aweme.emoji.model.Emoji;
import com.ss.android.ugc.aweme.emoji.store.store.EmojiStoreActivity;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.SplitDataEx;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.exview.ImAvatarImageView;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public class ALambdaS48S0301000_34 extends Lambda implements Function1 {
    public final int $t;
    public int i3;
    public Object l0;
    public Object l1;
    public Object l2;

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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS48S0301000_34 aLambdaS48S0301000_34, Object obj) {
        if (Intrinsics.areEqual((Boolean) obj, Boolean.TRUE)) {
            List list = (List) aLambdaS48S0301000_34.l1;
            EmoticonPanelImpl.PageManager pageManager = (EmoticonPanelImpl.PageManager) aLambdaS48S0301000_34.l2;
            AbsEmoticonPage<C1740230vHG> absEmoticonPage = new AbsEmoticonPage<C1740230vHG>(pageManager.LIZ, pageManager.LJ("STORE")) { // from class: X.0vHK
                @Override // com.ss.android.ugc.aweme.emoji.emoticonpanel.page.base.AbsEmoticonPage
                public final int LJIIJJI() {
                    return R.layout.__res_0x7f0d0f88;
                }

                @Override // com.ss.android.ugc.aweme.emoji.emoticonpanel.page.base.AbsEmoticonPage
                public final int LJIIL() {
                    return R.layout.__res_0x7f0d0f8a;
                }

                @Override // X.InterfaceC1741420vJB
                public final int getSortType() {
                    return 10;
                }

                @Override // com.ss.android.ugc.aweme.emoji.emoticonpanel.page.base.AbsEmoticonPage
                public final int LJIIZILJ() {
                    return ((C1740230vHG) this.LIZIZ).LJIIL + 100;
                }

                @Override // X.InterfaceC1741420vJB
                public final C1741720vJf LJI() {
                    String displayName;
                    String showIconUrl;
                    Resources resources = ((C1740230vHG) this.LIZIZ).LJIILIIL;
                    if (resources != null) {
                        displayName = resources.getDisplayName();
                    } else {
                        displayName = null;
                    }
                    Resources resources2 = ((C1740230vHG) this.LIZIZ).LJIILIIL;
                    if (resources2 != null) {
                        showIconUrl = resources2.getShowIconUrl();
                    } else {
                        showIconUrl = null;
                    }
                    return new C1741720vJf(displayName, R.drawable.__res_0x7f081c2c, showIconUrl, null);
                }

                @Override // com.ss.android.ugc.aweme.emoji.emoticonpanel.page.base.AbsEmoticonPage
                public final InterfaceC1740400vHX LJIIIZ(final Context context) {
                    Intrinsics.checkNotNullParameter(context, "context");
                    final EmojiChooseParams emojiChooseParams = this.LIZJ;
                    final C1740230vHG c1740230vHG = (C1740230vHG) this.LIZIZ;
                    return new C1739790vGY(context, emojiChooseParams, c1740230vHG) { // from class: X.0vGR
                        @Override // X.C1739790vGY
                        public final boolean LLLZLZ() {
                            return true;
                        }

                        @Override // X.C1739790vGY
                        public final C2259681DPv LLLZ(boolean z) {
                            return new C2259681DPv(0, 0, C1739790vGY.D, -1, 0, 0, 0, 0, false, 448);
                        }

                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // X.C1739790vGY, X.InterfaceC1740400vHX
                        public final void updateData(List<? extends BaseEmoji> showData) {
                            Intrinsics.checkNotNullParameter(showData, "showData");
                            if (C1748690vUu.LIZIZ(this.mItems)) {
                                List<T> list2 = this.mItems;
                                Intrinsics.checkNotNullExpressionValue(list2, "getData(...)");
                                DiffUtil.DiffResult diffResultCalculateDiff = DiffUtil.calculateDiff(new DiffUtil.Callback(list2, showData) { // from class: X.0dow
                                    public final List<BaseEmoji> a;
                                    public final List<BaseEmoji> b;

                                    @Override // androidx.recyclerview.widget.DiffUtil.Callback
                                    public final int getNewListSize() {
                                        return this.b.size();
                                    }

                                    @Override // androidx.recyclerview.widget.DiffUtil.Callback
                                    public final int getOldListSize() {
                                        return this.a.size();
                                    }

                                    /* JADX WARN: Multi-variable type inference failed */
                                    {
                                        Intrinsics.checkNotNullParameter(list2, "oldList");
                                        Intrinsics.checkNotNullParameter(showData, "newList");
                                        this.a = list2;
                                        this.b = showData;
                                    }

                                    @Override // androidx.recyclerview.widget.DiffUtil.Callback
                                    public final boolean areItemsTheSame(int i, int i2) {
                                        Long lValueOf;
                                        Emoji detailEmoji = this.a.get(i).getDetailEmoji();
                                        Long lValueOf2 = null;
                                        if (detailEmoji != null) {
                                            lValueOf = Long.valueOf(detailEmoji.getId());
                                        } else {
                                            lValueOf = null;
                                        }
                                        Emoji detailEmoji2 = this.b.get(i2).getDetailEmoji();
                                        if (detailEmoji2 != null) {
                                            lValueOf2 = Long.valueOf(detailEmoji2.getId());
                                        }
                                        return Intrinsics.areEqual(lValueOf, lValueOf2);
                                    }

                                    @Override // androidx.recyclerview.widget.DiffUtil.Callback
                                    public final boolean areContentsTheSame(int i, int i2) {
                                        Emoji detailEmoji = this.a.get(i).getDetailEmoji();
                                        Emoji detailEmoji2 = this.b.get(i2).getDetailEmoji();
                                        if (detailEmoji == null) {
                                            if (detailEmoji2 == null) {
                                                return true;
                                            }
                                            return false;
                                        }
                                        if (detailEmoji2 != null && detailEmoji.getId() == detailEmoji2.getId() && detailEmoji.getAnimateUrl() != null && detailEmoji2.getAnimateUrl() != null && Intrinsics.areEqual(detailEmoji.getAnimateUrl(), detailEmoji2.getAnimateUrl())) {
                                            return true;
                                        }
                                        return false;
                                    }
                                });
                                Intrinsics.checkNotNullExpressionValue(diffResultCalculateDiff, "calculateDiff(...)");
                                this.mItems.clear();
                                this.mItems = showData;
                                diffResultCalculateDiff.dispatchUpdatesTo(this);
                                return;
                            }
                            setData(showData);
                        }

                        @Override // X.C1739790vGY
                        public final int LLLLZLLLI(int i, int i2) {
                            if (getItemViewType(i) == 13) {
                                return i2;
                            }
                            return super.LLLLZLLLI(i, i2);
                        }

                        @Override // X.C1739790vGY
                        public final void LLLZI(BigEmoticonHolder holder, BaseEmoji baseEmoji) {
                            Emoji detailEmoji;
                            Intrinsics.checkNotNullParameter(holder, "holder");
                            Intrinsics.checkNotNullParameter(baseEmoji, "baseEmoji");
                            if (baseEmoji.LIZ() && (detailEmoji = baseEmoji.getDetailEmoji()) != null && detailEmoji.getAnimateUrl() != null) {
                                super.LLLZI(holder, baseEmoji);
                            }
                        }

                        @Override // X.C1739790vGY
                        public final void LLLZL(int i, RecyclerView.ViewHolder viewHolder) {
                            if (viewHolder instanceof C1737330vCa) {
                                C1737330vCa c1737330vCa = (C1737330vCa) viewHolder;
                                View view = c1737330vCa.b;
                                if (view != null) {
                                    view.setVisibility(8);
                                }
                                View view2 = c1737330vCa.b;
                                if (view2 != null) {
                                    view2.setVisibility(0);
                                    return;
                                }
                                return;
                            }
                            super.LLLZL(i, viewHolder);
                        }

                        @Override // X.C1739790vGY
                        public final boolean LLLZIIL(BigEmoticonHolder holder, BaseEmoji baseEmoji) {
                            Emoji detailEmoji;
                            Intrinsics.checkNotNullParameter(holder, "holder");
                            Intrinsics.checkNotNullParameter(baseEmoji, "baseEmoji");
                            if (baseEmoji.LIZ() && (detailEmoji = baseEmoji.getDetailEmoji()) != null && detailEmoji.getAnimateUrl() != null) {
                                return super.LLLZIIL(holder, baseEmoji);
                            }
                            return false;
                        }

                        @Override // X.C1739790vGY
                        public final RecyclerView.ViewHolder LLLZLL(int i, ViewGroup viewGroup) throws Throwable {
                            if (i == 13) {
                                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.x), R.layout.__res_0x7f0d0f75, viewGroup, false);
                                Context context2 = this.x;
                                EmojiChooseParams emojiChooseParams2 = this.y;
                                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                                return new C1737330vCa(context2, emojiChooseParams2, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                            }
                            return super.LLLZLL(i, viewGroup);
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(context, emojiChooseParams, c1740230vHG);
                            Intrinsics.checkNotNullParameter(context, "ctx");
                            Intrinsics.checkNotNullParameter(emojiChooseParams, "params");
                            Intrinsics.checkNotNullParameter(c1740230vHG, "pageVM");
                        }
                    };
                }

                @Override // com.ss.android.ugc.aweme.emoji.emoticonpanel.page.base.AbsEmoticonPage, X.InterfaceC1741420vJB
                public final int LJ(int i) {
                    int iLJIIZILJ;
                    if (i == 0 && ABIMEmojiOrderSetting.LIZLLL()) {
                        Integer num = (Integer) ABIMEmojiOrderSetting.LIZIZ().get(10);
                        if (num != null) {
                            iLJIIZILJ = num.intValue();
                        } else {
                            iLJIIZILJ = LJIIZILJ();
                        }
                        return iLJIIZILJ + ((C1740230vHG) this.LIZIZ).LJIIL;
                    }
                    return LJIIZILJ();
                }

                @Override // com.ss.android.ugc.aweme.emoji.emoticonpanel.page.base.AbsEmoticonPage
                public final void LJJIIJ(String source) {
                    Intrinsics.checkNotNullParameter(source, "source");
                    if (Intrinsics.areEqual(this.LIZIZ.LJFF.getValue().LIZ, C1740540vHl.LIZ)) {
                        C1739970vGq value = this.LIZIZ.LJFF.getValue();
                        InterfaceC1740400vHX interfaceC1740400vHX = this.LJII;
                        if (interfaceC1740400vHX != null) {
                            interfaceC1740400vHX.updateData(value.LIZIZ);
                            RecyclerView recyclerView = this.LJI;
                            Intrinsics.checkNotNull(recyclerView);
                            interfaceC1740400vHX.LLILZ(recyclerView, false, false, LJIILL());
                            return;
                        }
                        return;
                    }
                    super.LJJIIJ(source);
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(panelVM, new C1740230vHG(panelVM, abstractC1740950vIQ));
                    Intrinsics.checkNotNullParameter(panelVM, "panelVM");
                }
            };
            ((C1740230vHG) absEmoticonPage.LIZIZ).LJIJI(Integer.valueOf(aLambdaS48S0301000_34.i3), (Resources) aLambdaS48S0301000_34.l0);
            list.add(new C1741140vIj(1, absEmoticonPage));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS48S0301000_34 aLambdaS48S0301000_34, Object obj) {
        int callerType;
        EmojiExtParams emojiExtParams;
        if (((Boolean) obj).booleanValue()) {
            C1742740vLJ c1742740vLJ = ((EmojiStoreActivity) aLambdaS48S0301000_34.l2).f;
            if (c1742740vLJ != null) {
                c1742740vLJ.notifyItemChanged(aLambdaS48S0301000_34.i3);
            }
            if (((Resources) aLambdaS48S0301000_34.l0).getStickerType() == 19) {
                List<Emoji> stickerList = ((Resources) aLambdaS48S0301000_34.l0).getStickerList();
                EmojiChooseParams emojiChooseParams = ((EmojiStoreActivity) aLambdaS48S0301000_34.l2).h;
                boolean zAreEqual = false;
                if (emojiChooseParams != null) {
                    callerType = emojiChooseParams.getCallerType();
                } else {
                    callerType = 0;
                }
                EmojiChooseParams emojiChooseParams2 = ((EmojiStoreActivity) aLambdaS48S0301000_34.l2).h;
                if (emojiChooseParams2 != null && (emojiExtParams = emojiChooseParams2.extParams) != null) {
                    zAreEqual = Intrinsics.areEqual(emojiExtParams.isGroupChat(), Boolean.TRUE);
                }
                C1740800vIB.LIZ("emoji_store_list", callerType, zAreEqual, stickerList);
            }
            C1474605jB.LIZ((View) aLambdaS48S0301000_34.l1, "已添加");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS48S0301000_34 aLambdaS48S0301000_34, Object obj) {
        String displayName;
        UrlModel urlModelLJJLL;
        IMUser iMUser = (IMUser) obj;
        if (Intrinsics.areEqual(((BasicViewHolder) aLambdaS48S0301000_34.l2).Z2().getUuid(), ((Message) aLambdaS48S0301000_34.l1).getUuid())) {
            Conversation conversation = (Conversation) aLambdaS48S0301000_34.l0;
            UrlModel displayAvatar = null;
            if ((conversation == null || (displayName = ConversationExtKt.LJJZZI(conversation)) == null) && (iMUser == null || (displayName = iMUser.getDisplayName()) == null)) {
                displayName = "";
            }
            Conversation conversation2 = (Conversation) aLambdaS48S0301000_34.l0;
            if (conversation2 != null && (urlModelLJJLL = ConversationExtKt.LJJLL(conversation2)) != null) {
                displayAvatar = urlModelLJJLL;
            } else if (iMUser != null) {
                displayAvatar = iMUser.getDisplayAvatar();
            }
            BasicViewHolder basicViewHolder = (BasicViewHolder) aLambdaS48S0301000_34.l2;
            Message message = (Message) aLambdaS48S0301000_34.l1;
            basicViewHolder.m2(message, displayAvatar, displayName, "avatar-bindPetAIUser");
            basicViewHolder.G2(message, displayName, false);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS48S0301000_34 aLambdaS48S0301000_34, Object obj) {
        Object tag;
        Integer num;
        String displayName;
        GenericDraweeHierarchy hierarchy;
        IMUser iMUser = (IMUser) obj;
        DuxTextView duxTextView = (DuxTextView) aLambdaS48S0301000_34.l2;
        UrlModel avatarThumb = null;
        if (duxTextView != null) {
            tag = duxTextView.getTag();
        } else {
            tag = null;
        }
        if (tag instanceof Integer) {
            num = (Integer) tag;
        } else {
            num = null;
        }
        int i = aLambdaS48S0301000_34.i3;
        if (num != null && i == num.intValue()) {
            ImAvatarImageView imAvatarImageView = (ImAvatarImageView) aLambdaS48S0301000_34.l0;
            if (iMUser != null) {
                avatarThumb = iMUser.getAvatarThumb();
            }
            ImFrescoHelper.LIZ(imAvatarImageView, avatarThumb, "CleanStorageAdapter");
            String strLIZ = C1725960uuF.LIZ(((C1725920uuB) aLambdaS48S0301000_34.l1).LIZ, iMUser);
            if (!TextUtils.isEmpty(strLIZ)) {
                ((DuxTextView) aLambdaS48S0301000_34.l2).setText(strLIZ);
            } else {
                DuxTextView duxTextView2 = (DuxTextView) aLambdaS48S0301000_34.l2;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("咨询会话: ");
                if (iMUser == null || (displayName = iMUser.getDisplayName()) == null) {
                    displayName = "聊天记录";
                }
                sb.append(displayName);
                duxTextView2.setText(StringBuilderCache.release(sb));
            }
            ImAvatarImageView imAvatarImageView2 = (ImAvatarImageView) aLambdaS48S0301000_34.l0;
            if (imAvatarImageView2 != null && (hierarchy = imAvatarImageView2.getHierarchy()) != null) {
                RoundingParams roundingParams = new RoundingParams();
                roundingParams.setRoundAsCircle(true);
                hierarchy.setRoundingParams(roundingParams);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS48S0301000_34(EmojiStoreActivity emojiStoreActivity, int i, Resources resources, View view, int i2) {
        super(1);
        this.$t = i2;
        this.l2 = emojiStoreActivity;
        this.i3 = i;
        this.l0 = resources;
        this.l1 = view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS48S0301000_34(BasicViewHolder basicViewHolder, BasicViewHolder<SplitDataEx<? extends BaseContent>> basicViewHolder2, Message message, Conversation conversation, int i) {
        super(1);
        this.$t = i;
        this.l2 = basicViewHolder;
        this.l1 = basicViewHolder2;
        this.l0 = message;
        this.i3 = conversation;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS48S0301000_34(List list, List<C1741140vIj> list2, EmoticonPanelImpl.PageManager pageManager, Resources resources, int i) {
        super(1);
        this.$t = i;
        this.l1 = list;
        this.l2 = list2;
        this.l0 = pageManager;
        this.i3 = resources;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS48S0301000_34(DuxTextView duxTextView, int i, ImAvatarImageView imAvatarImageView, C1725920uuB c1725920uuB, int i2) {
        super(1);
        this.$t = i2;
        this.l2 = duxTextView;
        this.i3 = i;
        this.l0 = imAvatarImageView;
        this.l1 = c1725920uuB;
    }
}
