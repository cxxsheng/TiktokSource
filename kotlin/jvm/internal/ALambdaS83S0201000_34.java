package kotlin.jvm.internal;

import X.C1474605jB;
import X.C1710650uVY;
import X.C1729710v0I;
import X.C1742240vKV;
import X.C1742510vKw;
import X.C1742740vLJ;
import X.C1753230vcE;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.DiffUtil;
import com.bytedance.dux.text.DuxTextView;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.facebook.drawee.generic.RoundingParams;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.emoji.base.BaseEmoji;
import com.ss.android.ugc.aweme.emoji.emoticonpanel.page.clonex.CloneXPageAdapter;
import com.ss.android.ugc.aweme.emoji.store.mine.MineEmojiActivity;
import com.ss.android.ugc.aweme.emoji.store.store.EmojiStoreActivity;
import com.ss.android.ugc.aweme.emoji.store.view.EmojiBottomSheetDeleteDialog;
import com.ss.android.ugc.aweme.im.business.chat.foundation.chatsticktopbar.PriorityChatStickTopBarModel;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.sharevideo.FansGroupEmojiReplyCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.sharevideo.FansGroupEmojiReplyState;
import com.ss.android.ugc.aweme.im.sdk.chat.menu.InputMenuManagerNew;
import com.ss.android.ugc.aweme.im.sdk.chat.strategy.ServiceComponentSingleConf;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.exview.ImAvatarImageView;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.PriorityQueue;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;

/* loaded from: classes29.dex */
public class ALambdaS83S0201000_34 extends Lambda implements Function1 {
    public final int $t;
    public int i2;
    public Object l0;
    public Object l1;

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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS83S0201000_34 aLambdaS83S0201000_34, Object obj) {
        FansGroupEmojiReplyState setState = (FansGroupEmojiReplyState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return new FansGroupEmojiReplyState(true, aLambdaS83S0201000_34.i2, (List) aLambdaS83S0201000_34.l0, ((FansGroupEmojiReplyCellLogic) aLambdaS83S0201000_34.l1).clickListener);
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [T, androidx.constraintlayout.widget.ConstraintLayout] */
    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS83S0201000_34 aLambdaS83S0201000_34, Object obj) {
        Context it = (Context) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((Ref.ObjectRef) aLambdaS83S0201000_34.l1).element = new C1710650uVY(aLambdaS83S0201000_34.i2).LIZ(it, (ViewGroup) aLambdaS83S0201000_34.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS83S0201000_34 aLambdaS83S0201000_34, Object obj) {
        DiffUtil.DiffResult diffResult = (DiffUtil.DiffResult) obj;
        if (aLambdaS83S0201000_34.i2 == ((CloneXPageAdapter) aLambdaS83S0201000_34.l1).F.get()) {
            ((CloneXPageAdapter) aLambdaS83S0201000_34.l1).mItems = new ArrayList((List) aLambdaS83S0201000_34.l0);
            diffResult.dispatchUpdatesTo((CloneXPageAdapter) aLambdaS83S0201000_34.l1);
        } else {
            IMLog.i("CloneXPageAdapter", "CloneXPageAdapter oldVersion drop");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS83S0201000_34 aLambdaS83S0201000_34, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            C1742740vLJ c1742740vLJ = ((EmojiStoreActivity) aLambdaS83S0201000_34.l1).f;
            if (c1742740vLJ != null) {
                c1742740vLJ.notifyItemChanged(aLambdaS83S0201000_34.i2);
            }
            C1474605jB.LIZ((View) aLambdaS83S0201000_34.l0, "已移除");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS83S0201000_34 aLambdaS83S0201000_34, Object obj) {
        C1753230vcE setState = (C1753230vcE) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1753230vcE.LIZIZ(setState, false, 0, false, TuplesKt.to(1, (PriorityChatStickTopBarModel) aLambdaS83S0201000_34.l1), aLambdaS83S0201000_34.i2, (PriorityQueue) aLambdaS83S0201000_34.l0, 7);
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS83S0201000_34 aLambdaS83S0201000_34, Object obj) {
        C1753230vcE setState = (C1753230vcE) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1753230vcE.LIZIZ(setState, false, 0, false, TuplesKt.to(1, (PriorityChatStickTopBarModel) aLambdaS83S0201000_34.l1), aLambdaS83S0201000_34.i2, (PriorityQueue) aLambdaS83S0201000_34.l0, 7);
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS83S0201000_34 aLambdaS83S0201000_34, Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        if (zBooleanValue) {
            ((InputMenuManagerNew) aLambdaS83S0201000_34.l1).LIZJ((List) aLambdaS83S0201000_34.l0, aLambdaS83S0201000_34.i2);
            ((InputMenuManagerNew) aLambdaS83S0201000_34.l1).LIZ.LIZ().setBackground(ContextCompat.getDrawable(((InputMenuManagerNew) aLambdaS83S0201000_34.l1).LIZ.LIZ().getContext(), R.color.__res_0x7f06001d));
        } else {
            ((InputMenuManagerNew) aLambdaS83S0201000_34.l1).LIZ.LIZ().setBackground(null);
        }
        Function1<? super Boolean, Unit> function1 = ((InputMenuManagerNew) aLambdaS83S0201000_34.l1).LJFF;
        if (function1 != null) {
            function1.invoke(Boolean.valueOf(zBooleanValue));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS83S0201000_34 aLambdaS83S0201000_34, Object obj) {
        Collection collection;
        int size;
        C1742510vKw c1742510vKw;
        List<T> list;
        List<T> list2;
        EmojiBottomSheetDeleteDialog emojiBottomSheetDeleteDialog = ((MineEmojiActivity) aLambdaS83S0201000_34.l1).f9699m;
        if (emojiBottomSheetDeleteDialog != null) {
            emojiBottomSheetDeleteDialog.dismiss();
        }
        C1742510vKw c1742510vKw2 = ((MineEmojiActivity) aLambdaS83S0201000_34.l1).h;
        if (c1742510vKw2 != null && (list2 = c1742510vKw2.mItems) != 0) {
            list2.remove((C1742240vKV) aLambdaS83S0201000_34.l0);
        }
        int i = aLambdaS83S0201000_34.i2;
        if (i >= 0) {
            C1742510vKw c1742510vKw3 = ((MineEmojiActivity) aLambdaS83S0201000_34.l1).h;
            if (c1742510vKw3 != null) {
                c1742510vKw3.notifyItemRemoved(i);
            }
            C1742510vKw c1742510vKw4 = ((MineEmojiActivity) aLambdaS83S0201000_34.l1).h;
            if (c1742510vKw4 != null && (list = c1742510vKw4.mItems) != 0) {
                size = list.size();
            } else {
                size = 0;
            }
            int i2 = aLambdaS83S0201000_34.i2;
            if (size - i2 >= 0 && (c1742510vKw = ((MineEmojiActivity) aLambdaS83S0201000_34.l1).h) != null) {
                c1742510vKw.notifyItemRangeChanged(i2, size - i2);
            }
        } else {
            C1742510vKw c1742510vKw5 = ((MineEmojiActivity) aLambdaS83S0201000_34.l1).h;
            if (c1742510vKw5 != null) {
                c1742510vKw5.notifyDataSetChanged();
            }
        }
        C1742510vKw c1742510vKw6 = ((MineEmojiActivity) aLambdaS83S0201000_34.l1).h;
        if (c1742510vKw6 != null && (collection = c1742510vKw6.mItems) != null && collection.isEmpty()) {
            ((MineEmojiActivity) aLambdaS83S0201000_34.l1).c4();
            ((MineEmojiActivity) aLambdaS83S0201000_34.l1).X3();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS83S0201000_34 aLambdaS83S0201000_34, Object obj) {
        Object tag;
        Integer num;
        UrlModel avatarThumb;
        String userName;
        GenericDraweeHierarchy hierarchy;
        IMUser iMUser = (IMUser) obj;
        DuxTextView duxTextView = (DuxTextView) aLambdaS83S0201000_34.l1;
        String nickName = null;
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
        int i = aLambdaS83S0201000_34.i2;
        if (num != null && i == num.intValue()) {
            ImAvatarImageView imAvatarImageView = (ImAvatarImageView) aLambdaS83S0201000_34.l0;
            if (iMUser != null) {
                avatarThumb = iMUser.getAvatarThumb();
            } else {
                avatarThumb = null;
            }
            ImFrescoHelper.LIZ(imAvatarImageView, avatarThumb, "CleanStorageAdapter");
            if (iMUser != null) {
                userName = iMUser.getUserName();
            } else {
                userName = null;
            }
            if (!TextUtils.isEmpty(userName)) {
                C1729710v0I.LIZ.getClass();
                if ((C1729710v0I.LIZ("session.name") & 2) != 0) {
                    DuxTextView duxTextView2 = (DuxTextView) aLambdaS83S0201000_34.l1;
                    if (iMUser != null) {
                        nickName = iMUser.getUserName();
                    }
                    duxTextView2.setText(nickName);
                } else {
                    DuxTextView duxTextView3 = (DuxTextView) aLambdaS83S0201000_34.l1;
                    if (iMUser != null) {
                        nickName = iMUser.getNickName();
                    }
                    duxTextView3.setText(nickName);
                }
            } else {
                ((DuxTextView) aLambdaS83S0201000_34.l1).setText("聊天记录");
            }
            ImAvatarImageView imAvatarImageView2 = (ImAvatarImageView) aLambdaS83S0201000_34.l0;
            if (imAvatarImageView2 != null && (hierarchy = imAvatarImageView2.getHierarchy()) != null) {
                RoundingParams roundingParams = new RoundingParams();
                roundingParams.setRoundAsCircle(true);
                hierarchy.setRoundingParams(roundingParams);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS83S0201000_34(Ref.ObjectRef objectRef, Ref.ObjectRef<ConstraintLayout> objectRef2, int i, ViewGroup viewGroup) {
        super(1);
        this.$t = viewGroup;
        this.l1 = objectRef;
        this.i2 = objectRef2;
        this.l0 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS83S0201000_34(InputMenuManagerNew inputMenuManagerNew, InputMenuManagerNew inputMenuManagerNew2, List<ServiceComponentSingleConf> list, int i) {
        super(1);
        this.$t = i;
        this.l1 = inputMenuManagerNew;
        this.l0 = inputMenuManagerNew2;
        this.i2 = list;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS83S0201000_34(PriorityChatStickTopBarModel priorityChatStickTopBarModel, PriorityChatStickTopBarModel priorityChatStickTopBarModel2, int i, PriorityQueue<PriorityChatStickTopBarModel> priorityQueue) {
        super(1);
        this.$t = priorityQueue;
        this.l1 = priorityChatStickTopBarModel;
        this.i2 = priorityChatStickTopBarModel2;
        this.l0 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS83S0201000_34(DuxTextView duxTextView, int i, ImAvatarImageView imAvatarImageView, int i2) {
        super(1);
        this.$t = i2;
        this.l1 = duxTextView;
        this.i2 = i;
        this.l0 = imAvatarImageView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS83S0201000_34(MineEmojiActivity mineEmojiActivity, C1742240vKV c1742240vKV, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l1 = mineEmojiActivity;
        this.l0 = c1742240vKV;
        this.i2 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS83S0201000_34(EmojiStoreActivity emojiStoreActivity, int i, View view, int i2) {
        super(1);
        this.$t = i2;
        this.l1 = emojiStoreActivity;
        this.i2 = i;
        this.l0 = view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS83S0201000_34(int i, int i2, CloneXPageAdapter cloneXPageAdapter, List<BaseEmoji> list) {
        super(1);
        this.$t = list;
        this.i2 = i;
        this.l1 = i2;
        this.l0 = cloneXPageAdapter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS83S0201000_34(int i, int i2, List<? extends BaseEmoji> list, FansGroupEmojiReplyCellLogic fansGroupEmojiReplyCellLogic) {
        super(1);
        this.$t = fansGroupEmojiReplyCellLogic;
        this.i2 = i;
        this.l0 = i2;
        this.l1 = list;
    }
}
