package com.ss.android.ugc.aweme.feedliveshare.screen.widget;

import X.AbstractC1334170kiK;
import X.C08P9;
import X.C10IE;
import X.C1334180kiL;
import X.C2193308bo;
import X.C414110G5m;
import X.C817760Vvn;
import X.InterfaceC830090Waa;
import Y.AConsumerS125S0100000_38;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feedliveshare.screen.api.IFeedLiveShareProfileApi;
import com.ss.android.ugc.aweme.feedliveshare.screen.bean.FlsFollowStatusResponse;
import com.ss.android.ugc.aweme.profile.model.User;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class FlsSearchUserAdapter extends AbstractC1334170kiK {
    public final C10IE A;
    public final Context v;
    public final InterfaceC830090Waa w;
    public List<User> x;
    public final CompositeDisposable y;
    public C1334180kiL z;

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final int getBasicItemCount() {
        List<User> list = this.x;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onDetachedFromRecyclerView(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onDetachedFromRecyclerView(recyclerView);
        this.y.dispose();
    }

    public final User LLLLLZ(int i) {
        List<User> list;
        if (this.x == null || i < 0 || i >= getItemCount() || (list = this.x) == null) {
            return null;
        }
        return (User) ((ArrayList) list).get(i);
    }

    @Override // X.AbstractC1334170kiK, com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final RecyclerView.ViewHolder onCreateFooterViewHolder(ViewGroup viewGroup) {
        RecyclerView.ViewHolder viewHolderOnCreateFooterViewHolder = super.onCreateFooterViewHolder(viewGroup);
        Intrinsics.checkNotNullExpressionValue(viewHolderOnCreateFooterViewHolder, "onCreateFooterViewHolder(...)");
        this.z = (C1334180kiL) viewHolderOnCreateFooterViewHolder;
        String strLJFF = C817760Vvn.LJFF(R.string.__res_0x7f113111);
        Intrinsics.checkNotNullExpressionValue(strLJFF, "getString(...)");
        LLLLLIL(strLJFF);
        C1334180kiL c1334180kiL = this.z;
        if (c1334180kiL == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mLoadMoreViewHolder");
            c1334180kiL = null;
        }
        View view = c1334180kiL.itemView;
        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type com.bytedance.ies.dmt.ui.widget.DmtStatusView");
        View statusView = ((DmtStatusView) view).getStatusView(1);
        Intrinsics.checkNotNull(statusView, "null cannot be cast to non-null type android.widget.TextView");
        TextView textView = (TextView) statusView;
        textView.setTextColor(C817760Vvn.LIZIZ(R.color.__res_0x7f060098));
        textView.setText(strLJFF);
        C1334180kiL c1334180kiL2 = this.z;
        if (c1334180kiL2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mLoadMoreViewHolder");
            return null;
        }
        return c1334180kiL2;
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [X.10IE] */
    public FlsSearchUserAdapter(Context context, InterfaceC830090Waa listener) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.v = context;
        this.w = listener;
        this.y = new CompositeDisposable();
        this.A = new C08P9() { // from class: X.10IE
            @Override // X.C08P9
            public final void LIZ(User user) {
                this.LIZ.w.LIZ(user);
            }

            @Override // X.C08P9
            public final void LIZIZ(int i) {
                this.LIZ.LLLLLZIL(1, i);
            }

            @Override // X.C08P9
            public final void LIZJ(int i) {
                this.LIZ.LLLLLZIL(0, i);
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final void onBindBasicViewHolder(RecyclerView.ViewHolder holder, int i) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        User userLLLLLZ = LLLLLZ(i);
        if (holder instanceof C2193308bo) {
            ((C2193308bo) holder).h2(i, userLLLLLZ);
        }
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final RecyclerView.ViewHolder onCreateBasicViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d11ae, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new C2193308bo(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this.A);
    }

    public final void LLLLLZIL(int i, final int i2) {
        User userLLLLLZ = LLLLLZ(i2);
        if (userLLLLLZ == null) {
            return;
        }
        IFeedLiveShareProfileApi iFeedLiveShareProfileApi = C414110G5m.LIZ;
        String uid = userLLLLLZ.getUid();
        String str = "";
        if (uid == null) {
            uid = "";
        }
        String secUid = userLLLLLZ.getSecUid();
        if (secUid != null) {
            str = secUid;
        }
        this.y.add(C414110G5m.LIZ.followUserAction(uid, str, i, 71, 14, 0).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS125S0100000_38((Function1) new Function1<FlsFollowStatusResponse, Unit>() { // from class: com.ss.android.ugc.aweme.feedliveshare.screen.widget.FlsSearchUserAdapter$operateFollowAction$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(FlsFollowStatusResponse flsFollowStatusResponse) {
                List<User> list;
                FlsFollowStatusResponse flsFollowStatusResponse2 = flsFollowStatusResponse;
                FlsSearchUserAdapter flsSearchUserAdapter = this.this$0;
                int i3 = i2;
                Intrinsics.checkNotNull(flsFollowStatusResponse2);
                if (i3 >= 0) {
                    if (i3 < flsSearchUserAdapter.getItemCount() && (list = flsSearchUserAdapter.x) != null) {
                        ((User) ((ArrayList) list).get(i3)).setFollowStatus(flsFollowStatusResponse2.getFollowStatus());
                        flsSearchUserAdapter.notifyItemChanged(i3);
                    }
                } else {
                    flsSearchUserAdapter.getClass();
                }
                return Unit.INSTANCE;
            }
        }, 68), new AConsumerS125S0100000_38((Function1) new ALambdaS922S0100000_38(this, 356), 68)));
    }
}
