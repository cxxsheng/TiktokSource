package com.ss.android.ugc.aweme.im.sdk.notification.legacy.friendactive;

import X.C855400XaJ;
import X.InterfaceC855380XaH;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class FriendOnlineAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public final InterfaceC855380XaH a;
    public final Lazy b;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return ((List) this.b.getValue()).size();
    }

    public FriendOnlineAdapter(InterfaceC855380XaH onClickGoToSeeListener) {
        Intrinsics.checkNotNullParameter(onClickGoToSeeListener, "onClickGoToSeeListener");
        this.a = onClickGoToSeeListener;
        this.b = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(605));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        if (viewHolder instanceof C855400XaJ) {
            C855400XaJ c855400XaJ = (C855400XaJ) viewHolder;
            IMContact contact = (IMContact) ((List) this.b.getValue()).get(i);
            c855400XaJ.getClass();
            Intrinsics.checkNotNullParameter(contact, "contact");
            c855400XaJ.e = contact;
            if (contact instanceof IMUser) {
                c855400XaJ.a.setText(contact.getDisplayName());
                ImFrescoHelper.LIZ(c855400XaJ.c, contact.getDisplayAvatar(), "FriendOnlinePanelViewHolder");
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        int i2 = C855400XaJ.f;
        InterfaceC855380XaH onClickGoToSeeListener = this.a;
        Intrinsics.checkNotNullParameter(onClickGoToSeeListener, "onClickGoToSeeListener");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1869, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new C855400XaJ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }
}
