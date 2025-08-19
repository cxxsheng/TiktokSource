package com.ss.android.ugc.aweme.interaction.mention.list.adapter;

import X.C1331580ke9;
import X.C1331690keK;
import X.C1331910keg;
import X.C407620Frp;
import X.C5619020w;
import X.InterfaceC498110JYo;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.challenge.ui.DetailAwemeListFragment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.userservice.api.UserNameUtils;
import java.util.List;
import kotlin.jvm.internal.ALambdaS302S0300000_28;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class MentionListAdapter extends C1331690keK {
    public final Context I;

    /* renamed from: J, reason: collision with root package name */
    public final String f10950J;
    public final C1331910keg K;

    @Override // X.C1331690keK, X.AbstractC1331840keZ, com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final RecyclerView.ViewHolder onCreateBasicViewHolder(ViewGroup viewGroup, int i) {
        Context context;
        if (viewGroup != null) {
            context = viewGroup.getContext();
        } else {
            context = null;
        }
        return new C1331580ke9(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d4591, viewGroup, false), this.f10950J, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C1331690keK, X.AbstractC1331840keZ, com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final void onBindBasicViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        Aweme awemeLIZ;
        User userLIZIZ;
        String str;
        List<C407620Frp> list;
        C407620Frp c407620Frp;
        List<C407620Frp> list2;
        C407620Frp c407620Frp2;
        if (i == 0 && LLLLZIL()) {
            return;
        }
        if (LLLLZIL()) {
            i--;
        }
        C1331910keg c1331910keg = this.K;
        String strLIZIZ = null;
        if (c1331910keg != null && (list2 = c1331910keg.a) != null && (c407620Frp2 = list2.get(i)) != null) {
            awemeLIZ = c407620Frp2.LIZ();
        } else {
            awemeLIZ = null;
        }
        C1331910keg c1331910keg2 = this.K;
        if (c1331910keg2 != null && (list = c1331910keg2.a) != null && (c407620Frp = list.get(i)) != null) {
            userLIZIZ = c407620Frp.LIZIZ();
        } else {
            userLIZIZ = null;
        }
        String str2 = "";
        if (userLIZIZ != null) {
            strLIZIZ = UserNameUtils.LIZIZ(userLIZIZ, "");
        }
        if ((viewHolder instanceof InterfaceC498110JYo) && awemeLIZ != null && strLIZIZ != null) {
            InterfaceC498110JYo interfaceC498110JYo = (InterfaceC498110JYo) viewHolder;
            interfaceC498110JYo.LLLZL(strLIZIZ, awemeLIZ, i);
            Context context = this.I;
            if (context != null) {
                String aid = awemeLIZ.getAid();
                if (aid != null) {
                    str2 = aid;
                }
                interfaceC498110JYo.LLLLLLLLL(context, str2, userLIZIZ, new ALambdaS302S0300000_28(awemeLIZ, userLIZIZ, this, 3));
            }
            C1331910keg c1331910keg3 = this.K;
            if (c1331910keg3 != null && c1331910keg3.b) {
                str = "mention_video";
            } else {
                str = "inner_message_mention";
            }
            C5619020w.LIZ(awemeLIZ, userLIZIZ, str, "show");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MentionListAdapter(FragmentActivity fragmentActivity, String eventLabel, DetailAwemeListFragment.DetailAwemeListProvider provider, C1331910keg c1331910keg, RecyclerView recyclerView) {
        super(eventLabel, null, null, provider, recyclerView);
        Intrinsics.checkNotNullParameter(eventLabel, "eventLabel");
        Intrinsics.checkNotNullParameter(provider, "provider");
        this.I = fragmentActivity;
        this.f10950J = eventLabel;
        this.K = c1331910keg;
    }
}
