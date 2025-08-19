package com.ss.android.ugc.aweme.closefriends;

import X.C1226904kK;
import X.C1373670lk2;
import X.C19382910lc;
import X.C19383010ld;
import X.C19383310lg;
import X.C19383710lk;
import X.C19383910lm;
import X.C19424710sM;
import X.InterfaceC19383210lf;
import Y.ACListenerS40S0100000_2;
import Y.AConsumerS125S0100000_38;
import Y.AFunctionS470S0100000_38;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.common.adapter.BaseAdapter;
import com.ss.android.ugc.aweme.friends.adapter.FriendList;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.aweme.utils.UserVerify;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS362S0000000_9;
import kotlin.jvm.internal.ALambdaS511S0200000_38;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class CloseFriendsInviteAdapter extends BaseAdapter<Object> {
    public boolean A;
    public Disposable B;
    public C19383910lm C;
    public String D;
    public final LifecycleOwner x;
    public final InterfaceC19383210lf y;
    public final C19383310lg z;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewRecycled(RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewRecycled(holder);
        if (holder instanceof C19383010ld) {
            ((C19383010ld) holder).k.setOnCheckedChangeListener(null);
        }
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        int itemViewType = super.getItemViewType(i);
        if (itemViewType == Integer.MIN_VALUE) {
            return itemViewType;
        }
        if (this.z.LIZIZ == 1) {
            return 3;
        }
        Object obj = this.mItems.get(i);
        if (obj instanceof FriendList) {
            return 1;
        }
        if (!(obj instanceof C1226904kK)) {
            return itemViewType;
        }
        return 2;
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final RecyclerView.ViewHolder onCreateBasicViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    RecyclerView.ViewHolder viewHolderOnCreateViewHolder = onCreateViewHolder(parent, i);
                    Intrinsics.checkNotNullExpressionValue(viewHolderOnCreateViewHolder, "onCreateViewHolder(...)");
                    return viewHolderOnCreateViewHolder;
                }
                return new C19383010ld(this.y, this.x, parent, this.z, this.A);
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d12e5, parent, false);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
            return new C19383710lk(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        }
        return new C19382910lc(this.y, this.x, parent, this.z, this.A, new ALambdaS922S0100000_38(this, 136));
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final void onBindBasicViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        C1226904kK c1226904kK;
        if (viewHolder instanceof BaseCloseFriendsViewHolder) {
            Object obj = this.mItems.get(i);
            Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
            ((BaseCloseFriendsViewHolder) viewHolder).h2(obj, this.C);
            return;
        }
        if (!(viewHolder instanceof C19383710lk)) {
            return;
        }
        C19383710lk c19383710lk = (C19383710lk) viewHolder;
        Object obj2 = this.mItems.get(i);
        C19383910lm range = this.C;
        c19383710lk.getClass();
        Intrinsics.checkNotNullParameter(range, "range");
        if (!(obj2 instanceof C1226904kK) || (c1226904kK = (C1226904kK) obj2) == null) {
            return;
        }
        c19383710lk.b.setContentDescription(null);
        c19383710lk.itemView.setContentDescription(null);
        c19383710lk.e.setText((CharSequence) null);
        c19383710lk.f.setText((CharSequence) null);
        c19383710lk.f.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(c19383710lk.a, R.color.ConstTextInverse));
        c19383710lk.f.setBackground(ContextCompat.getDrawable(c19383710lk.a, R.drawable.__res_0x7f0820b3));
        UrlModel urlModel = new UrlModel();
        urlModel.setUrlList(CollectionsKt__CollectionsJVMKt.listOf(null));
        c19383710lk.b.setUserData(new UserVerify(urlModel, null, null, -1, null, null));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c19383710lk.g, new ACListenerS40S0100000_2(c1226904kK, 1589));
        FrameLayout frameLayout = c19383710lk.g;
        StringBuilder sb = StringBuilderCache.get();
        sb.append((Object) c19383710lk.f.getText());
        sb.append("，按钮");
        frameLayout.setContentDescription(StringBuilderCache.release(sb));
        boolean z = false;
        if (range.LIZ == 0) {
            z = true;
        }
        if (z) {
            View view = c19383710lk.c;
            if (view != null) {
                view.setVisibility(8);
            }
            c19383710lk.d.setBackground(ContextCompat.getDrawable(c19383710lk.a, R.drawable.__res_0x7f0820b9));
            return;
        }
        if (c19383710lk.getAdapterPosition() == range.LIZ) {
            View view2 = c19383710lk.c;
            if (view2 != null) {
                view2.setVisibility(8);
            }
            c19383710lk.d.setBackground(ContextCompat.getDrawable(c19383710lk.a, R.drawable.__res_0x7f0820be));
            return;
        }
        if (c19383710lk.getAdapterPosition() == 0) {
            View divider = c19383710lk.c;
            Intrinsics.checkNotNullExpressionValue(divider, "divider");
            C1373670lk2.LJI(divider);
            c19383710lk.d.setBackground(ContextCompat.getDrawable(c19383710lk.a, R.drawable.__res_0x7f0820c0));
            return;
        }
        c19383710lk.d.setBackground(ContextCompat.getDrawable(c19383710lk.a, R.drawable.__res_0x7f0873b0));
        View divider2 = c19383710lk.c;
        Intrinsics.checkNotNullExpressionValue(divider2, "divider");
        C1373670lk2.LJI(divider2);
    }

    public CloseFriendsInviteAdapter(LifecycleOwner lifecycleOwner, CloseFriendsManageViewModel closeFriendsManageViewModel, C19383310lg displayConfig) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(displayConfig, "displayConfig");
        this.x = lifecycleOwner;
        this.y = closeFriendsManageViewModel;
        this.z = displayConfig;
        this.A = true;
        this.C = new C19383910lm(UserPublishActiveness.INVALID_VALUE);
        this.D = "";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LLLLZIL(List<Object> list, C19383910lm friendListRange, boolean z) {
        Intrinsics.checkNotNullParameter(friendListRange, "friendListRange");
        if (z) {
            setData(list);
            if (list != 0 && !list.isEmpty()) {
                List listEmptyList = this.mItems;
                if ((listEmptyList != null || (listEmptyList = CollectionsKt__CollectionsKt.emptyList()) != null) && !listEmptyList.isEmpty()) {
                    Disposable disposable = this.B;
                    if (disposable != null) {
                        disposable.dispose();
                    }
                    this.B = Observable.just(list).map(new AFunctionS470S0100000_38(new ALambdaS896S0100000_12(new C19424710sM(listEmptyList, list), 163), 4)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS125S0100000_38((Function1) new ALambdaS511S0200000_38(this, (CloseFriendsInviteAdapter) list, (List<Object>) 10), 23), new AConsumerS125S0100000_38((Function1) AFLambdaS362S0000000_9.get$arr$(80), 23));
                } else {
                    this.mItems = list;
                    notifyDataSetChanged();
                }
            } else {
                List<T> list2 = this.mItems;
                if (list2 != 0) {
                    list2.clear();
                }
                notifyDataSetChanged();
            }
        } else {
            setData(list);
        }
        this.C = friendListRange;
    }
}
