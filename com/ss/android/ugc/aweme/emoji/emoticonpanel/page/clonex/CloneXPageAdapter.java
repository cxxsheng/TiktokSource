package com.ss.android.ugc.aweme.emoji.emoticonpanel.page.clonex;

import X.C1739790vGY;
import X.C1740300vHN;
import X.C2259681DPv;
import Y.AConsumerS121S0100000_34;
import Y.AFunctionS466S0100000_34;
import android.content.Context;
import android.view.View;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.emoji.base.BaseEmoji;
import com.ss.android.ugc.aweme.emoji.emojichoose.EmojiChooseParams;
import com.ss.android.ugc.aweme.emoji.emoticonpanel.page.base.view.BigEmoticonHolder;
import com.ss.android.ugc.aweme.emoji.experiment.IMDisableClonexChangeEmoji;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS377S0000000_19;
import kotlin.jvm.internal.ALambdaS507S0200000_34;
import kotlin.jvm.internal.ALambdaS83S0201000_34;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class CloneXPageAdapter extends C1739790vGY {
    public final AtomicInteger F;

    @Override // X.C1739790vGY
    public final int LLLLZLLIL() {
        EmojiChooseParams emojiChooseParams = this.y;
        if (!emojiChooseParams.isCommentChoosePanel && emojiChooseParams.getCallerType() != 0) {
            return super.LLLLZLLIL();
        }
        return (int) UIUtils.dip2Px(this.x, 80.0f);
    }

    @Override // X.AbstractC1334170kiK
    public final int LLLLIL(View view) {
        return LLLLZLLIL();
    }

    @Override // X.C1739790vGY
    public final C2259681DPv LLLZ(boolean z) {
        return new C2259681DPv(-1, 0, 0, -1, 0, 0, 0, 0, true, 192);
    }

    @Override // X.C1739790vGY, com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        if (this.mShowFooter && i == getBasicItemCount()) {
            return Integer.MIN_VALUE;
        }
        return super.getItemViewType(i);
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.BaseAdapter
    public final void setData(List<BaseEmoji> list) {
        int i;
        BaseEmoji baseEmoji;
        IMLog.LIZIZ("CloneXPageAdapter", "CloneXPageAdapter-setData");
        if (((Number) IMDisableClonexChangeEmoji.LIZ.getValue()).intValue() != 1) {
            if (this.y.lightDarkMode && TiktokSkinHelper.isNightMode()) {
                i = R.drawable.__res_0x7f081c06;
            } else {
                i = R.drawable.__res_0x7f081c05;
            }
            if (list != null && (!list.isEmpty()) && ((baseEmoji = (BaseEmoji) CollectionsKt___CollectionsKt.firstOrNull((List) list)) == null || baseEmoji.LIZ != i)) {
                BaseEmoji baseEmoji2 = new BaseEmoji();
                baseEmoji2.LIZ = i;
                baseEmoji2.LIZJ = this.x.getString(R.string.__res_0x7f112b1e);
                list.add(0, baseEmoji2);
            }
        }
        if (this.mItems != null && list != null) {
            if (list.isEmpty()) {
                super.setData(list);
                return;
            }
            Collection mItems = this.mItems;
            Intrinsics.checkNotNullExpressionValue(mItems, "mItems");
            Observable.just(list).observeOn(Schedulers.computation()).map(new AFunctionS466S0100000_34(new ALambdaS507S0200000_34(this, (CloneXPageAdapter) CollectionsKt___CollectionsKt.toMutableList(mItems), (List<BaseEmoji>) 6), 0)).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS121S0100000_34(new ALambdaS83S0201000_34(this.F.incrementAndGet(), (int) this, (CloneXPageAdapter) list, (List<BaseEmoji>) 0), 8), new AConsumerS121S0100000_34(AFLambdaS377S0000000_19.get$arr$(310), 8));
            return;
        }
        super.setData(list);
    }

    @Override // X.C1739790vGY
    public final int LLLLZLLLI(int i, int i2) {
        int itemViewType = getItemViewType(i);
        if (itemViewType != 6 && itemViewType != 7) {
            return 1;
        }
        return i2;
    }

    @Override // X.C1739790vGY
    public final void LLLZI(BigEmoticonHolder holder, BaseEmoji baseEmoji) {
        String str;
        String str2;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(baseEmoji, "baseEmoji");
        int i = baseEmoji.LIZ;
        holder.getClass();
        if (i != R.drawable.__res_0x7f081c05 && i != R.drawable.__res_0x7f081c06) {
            super.LLLZI(holder, baseEmoji);
            return;
        }
        Context context = this.x;
        if (1 == this.y.getCallerType()) {
            str = UGCMonitor.EVENT_COMMENT;
        } else {
            str = "chat";
        }
        if (1 == this.y.getCallerType()) {
            str2 = "comment_emoji";
        } else {
            str2 = "im_emoji";
        }
        Intrinsics.checkNotNullParameter(context, "context");
        PlatformAbility.LIZIZ.getInteraction().LJ(context, str, str2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CloneXPageAdapter(Context ctx, EmojiChooseParams params, C1740300vHN pageVM) {
        super(ctx, params, pageVM);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(pageVM, "pageVM");
        this.mShowFooter = true;
        this.F = new AtomicInteger(0);
    }
}
