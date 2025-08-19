package com.ss.android.ugc.aweme.search.common.result.viewholder;

import X.AbstractC875590YGk;
import X.C0YNF;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity;
import com.ss.android.ugc.aweme.discover.model.SearchUser;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.search.common.ICommonSearchViewHolder;
import com.ss.android.ugc.aweme.search.common.bean.ECSearchMobParam;
import com.ss.android.ugc.aweme.search.common.bean.ECSearchParam;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS905S0100000_21;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class ECSearchShopViewHolderOld extends AbstractC875590YGk implements ICommonSearchViewHolder {
    public static final /* synthetic */ int w = 0;

    @Override // com.ss.android.ugc.aweme.search.common.ICommonSearchViewHolder
    public boolean LLLLLLZZ(String layoutType) {
        Intrinsics.checkNotNullParameter(layoutType, "layoutType");
        return true;
    }

    @Override // com.ss.android.ugc.aweme.search.common.ICommonSearchViewHolder
    public void onAdapterViewRecycled() {
        ICommonSearchViewHolder.DefaultImpls.onAdapterViewRecycled(this);
    }

    @Override // X.InterfaceC891790Yru
    public void onViewAttachedToWindow() {
        View itemView = this.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        onViewAttachedToWindow(itemView);
    }

    @Override // X.InterfaceC891790Yru
    public void onViewDetachedFromWindow() {
        View itemView = this.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        onViewDetachedFromWindow(itemView);
    }

    @Override // com.ss.android.ugc.aweme.discover.adapter.AbsSearchViewHolder, X.InterfaceC869950Xxm
    public final void LJJII(ItemMobParam param) {
        Intrinsics.checkNotNullParameter(param, "param");
        super.LJJII(param);
        throw null;
    }

    @Override // X.C0YJO
    public void s2(SearchAggregateCommodity searchAggregateCommodity, int i) {
        SearchUser searchUser;
        String nickname;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        User author;
        Intrinsics.checkNotNullParameter(searchAggregateCommodity, "searchAggregateCommodity");
        List<SearchUser> users = searchAggregateCommodity.getUsers();
        if (users != null) {
            searchUser = (SearchUser) CollectionsKt___CollectionsKt.getOrNull(users, 0);
        } else {
            searchUser = null;
        }
        if (searchUser != null) {
            this.itemView.setVisibility(0);
            StringBuilder sb = StringBuilderCache.get();
            sb.append(" position ");
            sb.append(i);
            sb.append(" tilte ");
            Aweme liveInfo = searchUser.getLiveInfo();
            if (liveInfo != null && (author = liveInfo.getAuthor()) != null) {
                nickname = author.getNickname();
            } else {
                nickname = null;
            }
            sb.append(nickname);
            StringBuilderCache.release(sb);
            ViewGroup.LayoutParams layoutParams = this.itemView.getLayoutParams();
            if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                marginLayoutParams.setMargins(DuxUnitExtensionKt.dp2px(8), 0, DuxUnitExtensionKt.dp2px(8), DuxUnitExtensionKt.dp2px(8));
                throw null;
            }
            throw null;
        }
        this.itemView.setVisibility(8);
    }

    @Override // com.ss.android.ugc.aweme.search.common.ICommonSearchViewHolder, X.InterfaceC890150YpG
    public void setMobParam(ECSearchMobParam param, ECSearchParam eCSearchParam) {
        String authorId;
        String enterFromSecond;
        Intrinsics.checkNotNullParameter(param, "param");
        ItemMobParam.LJLIL.getClass();
        ItemMobParam itemMobParam = new ItemMobParam();
        String enterFrom = C0YNF.LJIIJJI(getContext());
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        itemMobParam.LJII = enterFrom;
        itemMobParam.LJIIZILJ(param.LIZLLL);
        itemMobParam.LJIIJ(param.LJ);
        String json = GsonProtectorUtils.toJson(new Gson(), param.LJFF);
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        itemMobParam.LJIILL(json);
        itemMobParam.LJIILJJIL(param.LJFF);
        itemMobParam.LJIIZILJ = param.LJII;
        itemMobParam.LJIJ(param.LIZ);
        itemMobParam.LJJJJJ = param.LJIILIIL;
        String str = param.LJIIL;
        if (str == null) {
            str = "";
        }
        itemMobParam.LJJJJIZL = str;
        itemMobParam.LJIL = new ALambdaS905S0100000_21(param, 174);
        itemMobParam.LJJI(param.LJI);
        itemMobParam.LJJLIIIIJ = param.LJIIJJI;
        if (eCSearchParam != null) {
            authorId = eCSearchParam.getAuthorId();
        } else {
            authorId = null;
        }
        itemMobParam.LJJLIIIJILLIZJL = authorId;
        if (eCSearchParam != null) {
            enterFromSecond = eCSearchParam.getEnterFromSecond();
        } else {
            enterFromSecond = null;
        }
        itemMobParam.LJJLIIIJJI = enterFromSecond;
        String enterFrom2 = C0YNF.LJIIJJI(getContext());
        Intrinsics.checkNotNullParameter(enterFrom2, "enterFrom");
        itemMobParam.LJII = enterFrom2;
        LJJII(itemMobParam);
        throw null;
    }
}
