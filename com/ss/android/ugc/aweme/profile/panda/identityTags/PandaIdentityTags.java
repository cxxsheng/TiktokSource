package com.ss.android.ugc.aweme.profile.panda.identityTags;

import X.C10TV;
import X.C19279910Oc;
import X.C19283210Pj;
import X.C19293810Tl;
import X.C19348710g6;
import X.C1975907hq;
import X.C410370FwG;
import Y.AObjectS175S0100000_38;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.im.extension.UnitExtensionKt;
import com.ss.android.ugc.aweme.profile.model.IdentityTagInfo;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.panda.core.ObserveUserType;
import com.ss.android.ugc.aweme.profile.panda.network.IPandaNetUrl;
import com.ss.android.ugc.aweme.profile.panda.network.PandaLongConnectionApi;
import com.ss.android.ugc.aweme.profile.panda.network.PandaNetworkRetrofitMaker;
import com.ss.android.ugc.aweme.profile.panda.utils.PandaViewUtils;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class PandaIdentityTags extends C10TV {
    public User d;
    public View e;
    public IdentityTagsLayout f;

    @Override // X.C10TV
    public final String LJJIJIL() {
        return "PandaIdentityTags";
    }

    @Override // X.C10TV
    public final View LJJJJZ() {
        return this.e;
    }

    @Override // X.C10TV
    public final void LJJIIZI() {
        IdentityTagsLayout identityTagsLayout = this.f;
        if (identityTagsLayout != null) {
            C19293810Tl enterpriseTagComponent = identityTagsLayout.getEnterpriseTagComponent();
            ((ArrayList) enterpriseTagComponent.LJII).clear();
            ((ArrayList) enterpriseTagComponent.LJIIIIZZ).clear();
            enterpriseTagComponent.LJIIIZ.clear();
        }
        C1975907hq.LIZ(false, this.f);
    }

    @Override // X.C10TV
    public final void LJJJZ(User user) {
        Intrinsics.checkNotNullParameter(user, "user");
        this.d = user;
        LJJLJ(user);
    }

    @Override // X.C10TV
    public final void LJJLI(User user) {
        Intrinsics.checkNotNullParameter(user, "user");
        this.d = user;
        LJJLJ(user);
    }

    public final void LJJLJ(User user) {
        List<IdentityTagInfo> identityTagList;
        C19348710g6 c19348710g6LJJJJLL;
        String string;
        Bundle arguments;
        Aweme aweme = null;
        if (user != null) {
            identityTagList = user.getIdentityTagList();
        } else {
            identityTagList = null;
        }
        if (C410370FwG.LIZ(identityTagList)) {
            C1975907hq.LIZ(false, this.f);
            return;
        }
        IdentityTagsLayout identityTagsLayout = this.f;
        if (identityTagsLayout != null) {
            C1975907hq.LIZ(true, identityTagsLayout);
        }
        C19348710g6 c19348710g6LJJJJLL2 = LJJJJLL();
        if (c19348710g6LJJJJLL2 != null) {
            aweme = c19348710g6LJJJJLL2.LIZIZ;
        }
        if (user != null) {
            PandaLongConnectionApi pandaLongConnectionApi = PandaLongConnectionApi.ClueCallEvaluation;
            Class<IPandaNetUrl> cls = PandaNetworkRetrofitMaker.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("PandaNet长链接注册 source=");
            sb.append(pandaLongConnectionApi);
            PandaNetworkRetrofitMaker.LIZ(StringBuilderCache.release(sb));
            pandaLongConnectionApi.setResultType(C19279910Oc.class);
            pandaLongConnectionApi.setBlock(new ALambdaS922S0100000_38(pandaLongConnectionApi, 712));
            C19283210Pj.LJ(pandaLongConnectionApi);
            IdentityTagsLayout identityTagsLayout2 = this.f;
            if (identityTagsLayout2 != null) {
                C19348710g6 c19348710g6LJJJJLL3 = LJJJJLL();
                String str = "";
                if (!LJJJLIIL() ? !((c19348710g6LJJJJLL = LJJJJLL()) == null || (string = c19348710g6LJJJJLL.LJI) == null) : !((arguments = LJJJIL().getArguments()) == null || (string = arguments.getString("from", "")) == null)) {
                    str = string;
                }
                identityTagsLayout2.LJI(user, c19348710g6LJJJJLL3, aweme, str, LJJIL().LJIIIZ);
            }
        }
    }

    @Override // X.C10TV
    public final View LJJJJZI(ViewGroup viewGroup, FragmentActivity activity) {
        IdentityTagsLayout identityTagsLayout;
        Intrinsics.checkNotNullParameter(activity, "activity");
        View viewLJII = PandaViewUtils.LJII(activity, R.layout.__res_0x7f0d2b8d, LJJJLIIL());
        this.e = viewLJII;
        if (viewGroup != null) {
            viewGroup.addView(viewLJII);
            identityTagsLayout = (IdentityTagsLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.pj8);
        } else {
            identityTagsLayout = null;
        }
        this.f = identityTagsLayout;
        if (identityTagsLayout != null) {
            UnitExtensionKt.setMargins(identityTagsLayout, UnitUtils.dp2px(16.0d), UnitUtils.dp2px(6.0d), UnitUtils.dp2px(16.0d), 0);
        }
        LJJLIIIJLJLI(ObserveUserType.FULL_USER, new AObjectS175S0100000_38(this, 136));
        return this.e;
    }
}
