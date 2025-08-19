package com.ss.android.ugc.aweme.shortvideo.cocreate.search;

import X.C13350054f;
import X.C1HGI;
import X.InterfaceC2244531CmO;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.service.AccountVerifyInfo;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.common.adapter.BaseAdapter;
import com.ss.android.ugc.aweme.profile.model.UserCertInfo;
import com.ss.android.ugc.aweme.shortvideo.cocreate.model.CoSearchUser;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS391S0000000_33;
import kotlin.jvm.internal.ALambdaS144S0101000_48;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class CoCreateUserSearchAdapter extends BaseAdapter<Object> {
    public final Function2<CoSearchUser, Integer, Unit> A;
    public final Fragment x;
    public final String y;
    public final InterfaceC2244531CmO z;

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final int getBasicItemViewType(int i) {
        InterfaceC2244531CmO interfaceC2244531CmO;
        Object obj = this.mItems.get(i);
        if (!(obj instanceof CoSearchUser) || (interfaceC2244531CmO = this.z) == null) {
            return 99;
        }
        return interfaceC2244531CmO.LIZ((CoSearchUser) obj);
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final RecyclerView.ViewHolder onCreateBasicViewHolder(ViewGroup viewGroup, int i) {
        switch (i) {
            case 100:
                return new C13350054f(this.x, viewGroup, false, (Function1) new ALambdaS144S0101000_48(this, i, 7), 12);
            case 101:
                return new C13350054f(this.x, viewGroup, false, true, (Function1<? super CoSearchUser, Unit>) new ALambdaS144S0101000_48(this, i, 8));
            case 102:
                return new C13350054f(this.x, viewGroup, false, false, (Function1<? super CoSearchUser, Unit>) new ALambdaS144S0101000_48(this, i, 9));
            default:
                return new C13350054f(this.x, viewGroup, true, (Function1) new ALambdaS144S0101000_48(this, i, 10), 8);
        }
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final void onBindBasicViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        AccountVerifyInfo accountVerifyInfoFromCertInfo;
        Object obj = this.mItems.get(i);
        if ((obj instanceof CoSearchUser) && (viewHolder instanceof C13350054f)) {
            C13350054f c13350054f = (C13350054f) viewHolder;
            CoSearchUser coSearchUser = (CoSearchUser) obj;
            String enterFrom = this.y;
            c13350054f.getClass();
            Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
            if (coSearchUser != null) {
                c13350054f.c = coSearchUser;
                FrescoHelper.LIZJ((SimpleDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c13350054f.itemView, R.id.iv_avatar), coSearchUser.LIZIZ());
                TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c13350054f.itemView, R.id.tv_title);
                String strLJFF = coSearchUser.LJFF();
                if (strLJFF == null) {
                    strLJFF = "";
                }
                textView.setText(strLJFF);
                ViewExtensionsKt.LJIIJJI(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c13350054f.itemView, R.id.mmv), true);
                UserCertInfo userCertInfoFromJsonString = UserCertInfo.Companion.fromJsonString(coSearchUser.LIZ());
                Integer numValueOf = null;
                if (userCertInfoFromJsonString != null) {
                    accountVerifyInfoFromCertInfo = AccountProxyService.accountPrivilegesService().getAccountVerifyInfoFromCertInfo(userCertInfoFromJsonString, AFLambdaS391S0000000_33.get$arr$(239));
                    if (accountVerifyInfoFromCertInfo != null) {
                        numValueOf = Integer.valueOf(accountVerifyInfoFromCertInfo.getIcon());
                    }
                } else {
                    accountVerifyInfoFromCertInfo = null;
                }
                if (numValueOf != null) {
                    ViewExtensionsKt.LJIIJJI(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c13350054f.itemView, R.id._3ja_res_0x7f0abfd2), true);
                    ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c13350054f.itemView, R.id._3ja_res_0x7f0abfd2)).setText(accountVerifyInfoFromCertInfo.getVerifyText());
                    ((AppCompatImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c13350054f.itemView, R.id.mmv)).setImageResource(accountVerifyInfoFromCertInfo.getIcon());
                } else {
                    ViewExtensionsKt.LJIIJJI(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c13350054f.itemView, R.id.mmv), false);
                    ViewExtensionsKt.LJIIJJI(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c13350054f.itemView, R.id._3ja_res_0x7f0abfd2), false);
                }
                TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c13350054f.itemView, R.id._1_k_res_0x7f0ab7a8);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("粉丝:");
                sb.append(C1HGI.LIZIZ(coSearchUser.LJ()));
                textView2.setText(StringBuilderCache.release(sb));
                if (c13350054f.a) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c13350054f.itemView, R.id._1mk_res_0x7f0ab3bb).setVisibility(0);
                } else {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c13350054f.itemView, R.id._1mk_res_0x7f0ab3bb).setVisibility(8);
                }
            }
        }
    }

    public CoCreateUserSearchAdapter(CoCreateSearchFragment mFragment, InterfaceC2244531CmO interfaceC2244531CmO, Function2 function2) {
        Intrinsics.checkNotNullParameter(mFragment, "mFragment");
        this.x = mFragment;
        this.y = "";
        this.z = interfaceC2244531CmO;
        this.A = function2;
    }
}
